package com.example.data.local

import com.example.data.model.FlashcardStatus
import com.example.domain.GamificationEngine
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import org.json.JSONArray
import org.json.JSONObject

class MasteryRepository(private val dao: PeriodicMasteryDao) {

    val profileFlow: Flow<StudentProfileEntity> = dao.observeProfile().map {
        it ?: StudentProfileEntity()
    }

    val elementProgressFlow: Flow<Map<Int, ElementProgressEntity>> =
        dao.observeAllElementProgress().map { list -> list.associateBy { it.atomicNumber } }

    val mistakesFlow: Flow<List<MistakeEntryEntity>> = dao.observeMistakes()

    val quizSessionsFlow: Flow<List<QuizSessionEntity>> = dao.observeQuizSessions()

    val achievementsFlow: Flow<List<AchievementUnlockEntity>> = dao.observeAchievements()

    val blockTheoryReadFlow: Flow<List<BlockTheoryReadEntity>> = dao.observeBlockTheoryRead()

    private fun currentEpochDay(): Long = System.currentTimeMillis() / 86_400_000L

    private fun currentEpochWeek(): Long = currentEpochDay() / 7L

    suspend fun ensureInitialProfile(): StudentProfileEntity {
        val existing = dao.getProfileOnce()
        if (existing != null) return existing
        val initial = StudentProfileEntity(lastActiveEpochDay = currentEpochDay())
        dao.upsertProfile(initial)
        return initial
    }

    suspend fun updateProfile(transform: (StudentProfileEntity) -> StudentProfileEntity) {
        val current = ensureInitialProfile()
        dao.upsertProfile(transform(current))
    }

    suspend fun recordDailyActivityAndAddXp(xpDelta: Int, questionsAnsweredDelta: Int = 0) {
        val today = currentEpochDay()
        val current = ensureInitialProfile()
        val newStreak: Int
        val newTodayCount: Int
        when {
            current.lastActiveEpochDay == today -> {
                newStreak = current.streakDays.coerceAtLeast(1)
                newTodayCount = current.todayQuestionsAnswered + questionsAnsweredDelta
            }
            current.lastActiveEpochDay == today - 1L -> {
                newStreak = current.streakDays + 1
                newTodayCount = questionsAnsweredDelta
            }
            else -> {
                newStreak = 1
                newTodayCount = questionsAnsweredDelta
            }
        }
        val updated = current.copy(
            xp = (current.xp + xpDelta).coerceAtLeast(0),
            streakDays = newStreak,
            highestStreak = maxOf(current.highestStreak, newStreak),
            lastActiveEpochDay = today,
            todayQuestionsAnswered = newTodayCount
        )
        dao.upsertProfile(updated)
    }

    suspend fun markElementStudied(z: Int, mastered: Boolean? = null) {
        val existing = dao.getElementProgressOnce(z) ?: ElementProgressEntity(atomicNumber = z)
        val updated = existing.copy(
            studied = true,
            mastered = mastered ?: existing.mastered,
            lastStudiedAt = System.currentTimeMillis()
        )
        dao.upsertElementProgress(updated)
        if (!existing.studied) {
            recordDailyActivityAndAddXp(xpDelta = 10)
        }
        evaluateAndUnlockAchievements()
    }

    suspend fun updateFlashcardStatus(z: Int, status: FlashcardStatus) {
        val existing = dao.getElementProgressOnce(z) ?: ElementProgressEntity(atomicNumber = z)
        val updated = existing.copy(
            studied = true,
            mastered = if (status == FlashcardStatus.KNOWN) true else existing.mastered,
            flashcardStatus = status.name,
            lastStudiedAt = System.currentTimeMillis()
        )
        dao.upsertElementProgress(updated)
        recordDailyActivityAndAddXp(xpDelta = if (status == FlashcardStatus.KNOWN) 8 else 4)
        evaluateAndUnlockAchievements()
    }

    suspend fun recordElementAnswer(z: Int, isCorrect: Boolean) {
        val existing = dao.getElementProgressOnce(z) ?: ElementProgressEntity(atomicNumber = z)
        val newCorrect = existing.timesCorrect + if (isCorrect) 1 else 0
        val newWrong = existing.timesWrong + if (isCorrect) 0 else 1
        val autoMastered = existing.mastered || (newCorrect >= 3 && newCorrect >= newWrong * 2)
        dao.upsertElementProgress(
            existing.copy(
                studied = true,
                mastered = autoMastered,
                timesCorrect = newCorrect,
                timesWrong = newWrong,
                lastStudiedAt = System.currentTimeMillis()
            )
        )
    }

    /**
     * Spaced repetition intervals: 1, 3, 7, 14, 30 days.
     */
    private val srIntervalsDays = listOf(1L, 3L, 7L, 14L, 30L)

    suspend fun saveMistake(
        questionKey: String,
        prompt: String,
        correctAnswer: String,
        userAnswer: String,
        explanation: String,
        topicTag: String,
        blockCode: String?,
        elementZ: Int?,
        examTag: String
    ) {
        val existing = dao.getMistakeOnce(questionKey)
        val today = currentEpochDay()
        val entry = MistakeEntryEntity(
            questionKey = questionKey,
            prompt = prompt,
            correctAnswer = correctAnswer,
            userAnswer = userAnswer,
            explanation = explanation,
            topicTag = topicTag,
            blockCode = blockCode,
            elementZ = elementZ,
            examTag = examTag,
            repetitionStage = 0, // Reset to 1-day interval on mistake
            nextReviewEpochDay = today + srIntervalsDays[0],
            mastered = false,
            wrongCount = (existing?.wrongCount ?: 0) + 1,
            updatedAt = System.currentTimeMillis()
        )
        dao.upsertMistake(entry)
    }

    suspend fun advanceMistakeSpacedRepetition(questionKey: String, answeredCorrectly: Boolean) {
        val existing = dao.getMistakeOnce(questionKey) ?: return
        val today = currentEpochDay()
        if (answeredCorrectly) {
            val nextStage = (existing.repetitionStage + 1).coerceAtMost(srIntervalsDays.lastIndex)
            val isMastered = existing.repetitionStage >= srIntervalsDays.lastIndex
            dao.upsertMistake(
                existing.copy(
                    repetitionStage = nextStage,
                    nextReviewEpochDay = today + srIntervalsDays[nextStage],
                    mastered = isMastered,
                    updatedAt = System.currentTimeMillis()
                )
            )
            recordDailyActivityAndAddXp(xpDelta = 15, questionsAnsweredDelta = 1)
        } else {
            dao.upsertMistake(
                existing.copy(
                    repetitionStage = 0,
                    nextReviewEpochDay = today + srIntervalsDays[0],
                    mastered = false,
                    wrongCount = existing.wrongCount + 1,
                    updatedAt = System.currentTimeMillis()
                )
            )
        }
    }

    suspend fun markMistakeMastered(questionKey: String, mastered: Boolean) {
        val existing = dao.getMistakeOnce(questionKey) ?: return
        dao.upsertMistake(existing.copy(mastered = mastered, updatedAt = System.currentTimeMillis()))
        if (mastered) recordDailyActivityAndAddXp(xpDelta = 15)
    }

    suspend fun deleteMistake(questionKey: String) {
        dao.deleteMistake(questionKey)
    }

    suspend fun markBlockTheoryCompleted(sectionId: String, blockCode: String) {
        dao.upsertBlockTheoryRead(BlockTheoryReadEntity(sectionId = sectionId, blockCode = blockCode))
        recordDailyActivityAndAddXp(xpDelta = 25)
        evaluateAndUnlockAchievements()
    }

    suspend fun recordQuizSession(
        modeTitle: String,
        topicLabel: String,
        blockCode: String?,
        examTag: String,
        levelTag: String,
        score: Int,
        maxScore: Int,
        correctCount: Int,
        totalCount: Int,
        xpEarned: Int,
        durationSeconds: Int,
        markDailyChallenge: Boolean = false,
        markWeeklyChallenge: Boolean = false
    ) {
        dao.insertQuizSession(
            QuizSessionEntity(
                modeTitle = modeTitle,
                topicLabel = topicLabel,
                blockCode = blockCode,
                examTag = examTag,
                levelTag = levelTag,
                score = score,
                maxScore = maxScore,
                correctCount = correctCount,
                totalCount = totalCount,
                xpEarned = xpEarned,
                durationSeconds = durationSeconds
            )
        )
        recordDailyActivityAndAddXp(xpDelta = xpEarned, questionsAnsweredDelta = totalCount)
        if (markDailyChallenge || markWeeklyChallenge) {
            updateProfile { p ->
                p.copy(
                    dailyChallengeCompletedDay = if (markDailyChallenge) currentEpochDay() else p.dailyChallengeCompletedDay,
                    weeklyChallengeCompletedWeek = if (markWeeklyChallenge) currentEpochWeek() else p.weeklyChallengeCompletedWeek
                )
            }
        }
        evaluateAndUnlockAchievements()
    }

    suspend fun evaluateAndUnlockAchievements(): List<String> {
        val elements = dao.getAllElementProgressOnce()
        val sessions = dao.getAllQuizSessionsOnce()
        val theory = dao.getAllBlockTheoryReadOnce()
        val already = dao.getAllAchievementsOnce().map { it.achievementId }.toSet()

        val newlyUnlocked = mutableListOf<String>()
        suspend fun unlockIf(id: String, condition: Boolean) {
            if (condition && id !in already) {
                dao.insertAchievement(AchievementUnlockEntity(id))
                val reward = GamificationEngine.allAchievements.find { it.id == id }?.xpReward ?: 50
                recordDailyActivityAndAddXp(xpDelta = reward)
                newlyUnlocked.add(id)
            }
        }

        val studiedCount = elements.count { it.studied }
        val masteredCount = elements.count { it.mastered }

        fun blockQualified(code: String): Boolean {
            val highQuiz = sessions.any {
                it.blockCode.equals(code, ignoreCase = true) &&
                    it.totalCount > 0 && (it.correctCount.toFloat() / it.totalCount) >= 0.8f
            }
            val readTheory = theory.any { it.blockCode.equals(code, ignoreCase = true) }
            return highQuiz || readTheory
        }

        unlockIf("element_explorer", studiedCount >= 10)
        unlockIf("periodic_master", masteredCount >= 30)
        unlockIf("s_block_champion", blockQualified("S"))
        unlockIf("p_block_expert", blockQualified("P"))
        unlockIf("d_block_specialist", blockQualified("D"))
        unlockIf("f_block_master", blockQualified("F"))

        val neetGood = sessions.count {
            it.examTag == "NEET" && it.totalCount > 0 && (it.correctCount.toFloat() / it.totalCount) >= 0.7f
        }
        val jeeMainGood = sessions.count {
            it.examTag == "JEE_MAIN" && it.totalCount > 0 && (it.correctCount.toFloat() / it.totalCount) >= 0.7f
        }
        val jeeAdvGood = sessions.any {
            (it.examTag == "JEE_ADVANCED" || it.modeTitle.contains("Boss", ignoreCase = true)) &&
                it.totalCount > 0 && (it.correctCount.toFloat() / it.totalCount) >= 0.7f
        }

        unlockIf("neet_warrior", neetGood >= 2)
        unlockIf("jee_main_champion", jeeMainGood >= 2)
        unlockIf("jee_advanced_legend", jeeAdvGood)

        return newlyUnlocked
    }

    suspend fun exportAllDataToJson(): String {
        val profile = ensureInitialProfile()
        val elements = dao.getAllElementProgressOnce()
        val mistakes = dao.getAllMistakesOnce()
        val sessions = dao.getAllQuizSessionsOnce()
        val achievements = dao.getAllAchievementsOnce()
        val theory = dao.getAllBlockTheoryReadOnce()

        val root = JSONObject()
        root.put("schemaVersion", 1)
        root.put("exportedAt", System.currentTimeMillis())

        val pObj = JSONObject().apply {
            put("studentName", profile.studentName)
            put("currentClass", profile.currentClass)
            put("targetExam", profile.targetExam)
            put("learningLevel", profile.learningLevel)
            put("preferredMode", profile.preferredMode)
            put("boardCurriculum", profile.boardCurriculum)
            put("dailyTargetQuestions", profile.dailyTargetQuestions)
            put("darkMode", profile.darkMode)
            put("onboardingCompleted", profile.onboardingCompleted)
            put("xp", profile.xp)
            put("streakDays", profile.streakDays)
            put("highestStreak", profile.highestStreak)
            put("lastActiveEpochDay", profile.lastActiveEpochDay)
        }
        root.put("profile", pObj)

        val elArr = JSONArray()
        elements.forEach { e ->
            elArr.put(JSONObject().apply {
                put("z", e.atomicNumber)
                put("studied", e.studied)
                put("mastered", e.mastered)
                put("flashcardStatus", e.flashcardStatus)
                put("timesCorrect", e.timesCorrect)
                put("timesWrong", e.timesWrong)
            })
        }
        root.put("elementProgress", elArr)

        val mArr = JSONArray()
        mistakes.forEach { m ->
            mArr.put(JSONObject().apply {
                put("key", m.questionKey)
                put("prompt", m.prompt)
                put("correctAnswer", m.correctAnswer)
                put("userAnswer", m.userAnswer)
                put("explanation", m.explanation)
                put("topicTag", m.topicTag)
                put("blockCode", m.blockCode ?: JSONObject.NULL)
                put("elementZ", m.elementZ ?: JSONObject.NULL)
                put("examTag", m.examTag)
                put("repetitionStage", m.repetitionStage)
                put("nextReviewEpochDay", m.nextReviewEpochDay)
                put("mastered", m.mastered)
                put("wrongCount", m.wrongCount)
            })
        }
        root.put("mistakes", mArr)

        val sArr = JSONArray()
        sessions.forEach { s ->
            sArr.put(JSONObject().apply {
                put("modeTitle", s.modeTitle)
                put("topicLabel", s.topicLabel)
                put("blockCode", s.blockCode ?: JSONObject.NULL)
                put("examTag", s.examTag)
                put("levelTag", s.levelTag)
                put("score", s.score)
                put("maxScore", s.maxScore)
                put("correctCount", s.correctCount)
                put("totalCount", s.totalCount)
                put("xpEarned", s.xpEarned)
                put("durationSeconds", s.durationSeconds)
                put("completedAt", s.completedAt)
            })
        }
        root.put("quizSessions", sArr)

        val aArr = JSONArray()
        achievements.forEach { aArr.put(it.achievementId) }
        root.put("achievements", aArr)

        val tArr = JSONArray()
        theory.forEach { t ->
            tArr.put(JSONObject().apply {
                put("sectionId", t.sectionId)
                put("blockCode", t.blockCode)
            })
        }
        root.put("blockTheory", tArr)

        return root.toString(2)
    }

    suspend fun importAllDataFromJson(jsonText: String): Result<String> = runCatching {
        val root = JSONObject(jsonText.trim())
        val pObj = root.getJSONObject("profile")
        val importedProfile = StudentProfileEntity(
            id = 1,
            studentName = pObj.optString("studentName", "Chemistry Scholar"),
            currentClass = pObj.optString("currentClass", "Class 11"),
            targetExam = pObj.optString("targetExam", "JEE_MAIN"),
            learningLevel = pObj.optString("learningLevel", "BOARD"),
            preferredMode = pObj.optString("preferredMode", "INTERACTIVE_EXPLORER"),
            boardCurriculum = pObj.optString("boardCurriculum", "CBSE (NCERT)"),
            dailyTargetQuestions = pObj.optInt("dailyTargetQuestions", 15).coerceIn(5, 100),
            darkMode = pObj.optBoolean("darkMode", true),
            onboardingCompleted = pObj.optBoolean("onboardingCompleted", true),
            xp = pObj.optInt("xp", 0).coerceAtLeast(0),
            streakDays = pObj.optInt("streakDays", 1).coerceAtLeast(1),
            highestStreak = pObj.optInt("highestStreak", 1).coerceAtLeast(1),
            lastActiveEpochDay = pObj.optLong("lastActiveEpochDay", currentEpochDay())
        )
        dao.upsertProfile(importedProfile)

        val elList = mutableListOf<ElementProgressEntity>()
        val elArr = root.optJSONArray("elementProgress") ?: JSONArray()
        for (i in 0 until elArr.length()) {
            val o = elArr.getJSONObject(i)
            val z = o.getInt("z")
            if (z in 1..118) {
                elList.add(
                    ElementProgressEntity(
                        atomicNumber = z,
                        studied = o.optBoolean("studied", false),
                        mastered = o.optBoolean("mastered", false),
                        flashcardStatus = o.optString("flashcardStatus", "UNSEEN"),
                        timesCorrect = o.optInt("timesCorrect", 0),
                        timesWrong = o.optInt("timesWrong", 0)
                    )
                )
            }
        }
        dao.clearElementProgress()
        dao.upsertAllElementProgress(elList)

        val mList = mutableListOf<MistakeEntryEntity>()
        val mArr = root.optJSONArray("mistakes") ?: JSONArray()
        for (i in 0 until mArr.length()) {
            val o = mArr.getJSONObject(i)
            mList.add(
                MistakeEntryEntity(
                    questionKey = o.getString("key"),
                    prompt = o.getString("prompt"),
                    correctAnswer = o.getString("correctAnswer"),
                    userAnswer = o.optString("userAnswer", ""),
                    explanation = o.optString("explanation", ""),
                    topicTag = o.optString("topicTag", "General"),
                    blockCode = if (o.isNull("blockCode")) null else o.optString("blockCode"),
                    elementZ = if (o.isNull("elementZ")) null else o.optInt("elementZ"),
                    examTag = o.optString("examTag", "JEE_MAIN"),
                    repetitionStage = o.optInt("repetitionStage", 0),
                    nextReviewEpochDay = o.optLong("nextReviewEpochDay", currentEpochDay() + 1L),
                    mastered = o.optBoolean("mastered", false),
                    wrongCount = o.optInt("wrongCount", 1)
                )
            )
        }
        dao.clearMistakes()
        dao.upsertAllMistakes(mList)

        val sList = mutableListOf<QuizSessionEntity>()
        val sArr = root.optJSONArray("quizSessions") ?: JSONArray()
        for (i in 0 until sArr.length()) {
            val o = sArr.getJSONObject(i)
            sList.add(
                QuizSessionEntity(
                    modeTitle = o.optString("modeTitle", "Quiz"),
                    topicLabel = o.optString("topicLabel", "Periodic Table"),
                    blockCode = if (o.isNull("blockCode")) null else o.optString("blockCode"),
                    examTag = o.optString("examTag", "JEE_MAIN"),
                    levelTag = o.optString("levelTag", "BOARD"),
                    score = o.optInt("score", 0),
                    maxScore = o.optInt("maxScore", 10),
                    correctCount = o.optInt("correctCount", 0),
                    totalCount = o.optInt("totalCount", 1),
                    xpEarned = o.optInt("xpEarned", 0),
                    durationSeconds = o.optInt("durationSeconds", 0),
                    completedAt = o.optLong("completedAt", System.currentTimeMillis())
                )
            )
        }
        dao.clearQuizSessions()
        dao.insertAllQuizSessions(sList)

        val aList = mutableListOf<AchievementUnlockEntity>()
        val aArr = root.optJSONArray("achievements") ?: JSONArray()
        for (i in 0 until aArr.length()) {
            aList.add(AchievementUnlockEntity(aArr.getString(i)))
        }
        dao.clearAchievements()
        dao.insertAllAchievements(aList)

        val tList = mutableListOf<BlockTheoryReadEntity>()
        val tArr = root.optJSONArray("blockTheory") ?: JSONArray()
        for (i in 0 until tArr.length()) {
            val o = tArr.getJSONObject(i)
            tList.add(BlockTheoryReadEntity(o.getString("sectionId"), o.getString("blockCode")))
        }
        dao.clearBlockTheoryRead()
        dao.upsertAllBlockTheoryRead(tList)

        "Imported ${elList.size} elements, ${sList.size} quizzes & ${mList.size} revision items!"
    }

    suspend fun resetAllProgress() {
        val current = ensureInitialProfile()
        dao.clearElementProgress()
        dao.clearMistakes()
        dao.clearQuizSessions()
        dao.clearAchievements()
        dao.clearBlockTheoryRead()
        dao.upsertProfile(
            current.copy(
                xp = 0,
                streakDays = 1,
                highestStreak = 1,
                todayQuestionsAnswered = 0,
                dailyChallengeCompletedDay = -1L,
                weeklyChallengeCompletedWeek = -1L
            )
        )
    }
}
