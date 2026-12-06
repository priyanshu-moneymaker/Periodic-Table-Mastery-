package com.example.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.local.*
import com.example.data.model.*
import com.example.domain.BossBattleConfig
import com.example.domain.ElementQuizGenerator
import com.example.domain.GamificationEngine
import com.example.domain.QuizConfig
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

data class ActiveQuizState(
    val config: QuizConfig,
    val questions: List<QuizQuestion>,
    val currentIndex: Int = 0,
    val selectedOptionIndices: Set<Int> = emptySet(),
    val numericInput: String = "",
    val revealedSelfAssessment: Boolean = false,
    val answerSubmitted: Boolean = false,
    val lastAnswerCorrect: Boolean? = null,
    val showWrongPopup: Boolean = false,
    val lastXpGained: Int = 0,
    val totalXpEarned: Int = 0,
    val correctCount: Int = 0,
    val examScore: Int = 0,
    val maxExamScore: Int = 0,
    val currentStreak: Int = 0,
    val secondsRemaining: Int? = null,
    val elapsedSeconds: Int = 0,
    val isFinished: Boolean = false,
    val diagnosticSuggestedLevel: LearningLevel? = null
) {
    val currentQuestion: QuizQuestion?
        get() = questions.getOrNull(currentIndex)
}

class MainViewModel(application: Application) : AndroidViewModel(application) {

    private val database = AppDatabase.getInstance(application)
    val repository = MasteryRepository(database.dao())

    val profile: StateFlow<StudentProfileEntity> = repository.profileFlow
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), StudentProfileEntity())

    val elementProgress: StateFlow<Map<Int, ElementProgressEntity>> = repository.elementProgressFlow
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyMap())

    val mistakes: StateFlow<List<MistakeEntryEntity>> = repository.mistakesFlow
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val quizSessions: StateFlow<List<QuizSessionEntity>> = repository.quizSessionsFlow
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val unlockedAchievements: StateFlow<Set<String>> = repository.achievementsFlow
        .map { list -> list.map { it.achievementId }.toSet() }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptySet())

    val blockTheoryRead: StateFlow<Set<String>> = repository.blockTheoryReadFlow
        .map { list -> list.map { it.sectionId }.toSet() }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptySet())

    private val _currentSection = MutableStateFlow(AppSection.HOME)
    val currentSection: StateFlow<AppSection> = _currentSection.asStateFlow()

    private val _navHistory = MutableStateFlow<List<AppSection>>(emptyList())

    private val _selectedElementZ = MutableStateFlow<Int?>(null)
    val selectedElementZ: StateFlow<Int?> = _selectedElementZ.asStateFlow()

    private val _compareElementZs = MutableStateFlow<List<Int>>(listOf(11, 17)) // Default Na vs Cl
    val compareElementZs: StateFlow<List<Int>> = _compareElementZs.asStateFlow()

    private val _showCompareSheet = MutableStateFlow(false)
    val showCompareSheet: StateFlow<Boolean> = _showCompareSheet.asStateFlow()

    private val _activeQuiz = MutableStateFlow<ActiveQuizState?>(null)
    val activeQuiz: StateFlow<ActiveQuizState?> = _activeQuiz.asStateFlow()

    private val _snackbarMessage = MutableStateFlow<String?>(null)
    val snackbarMessage: StateFlow<String?> = _snackbarMessage.asStateFlow()

    private var quizTimerJob: Job? = null

    init {
        viewModelScope.launch {
            repository.ensureInitialProfile()
        }
    }

    fun showMessage(msg: String) {
        _snackbarMessage.value = msg
    }

    fun clearMessage() {
        _snackbarMessage.value = null
    }

    fun navigateTo(section: AppSection) {
        if (_currentSection.value != section) {
            _navHistory.value = (_navHistory.value + _currentSection.value).takeLast(12)
            _currentSection.value = section
        }
    }

    fun navigateBack(): Boolean {
        if (_showCompareSheet.value) {
            _showCompareSheet.value = false
            return true
        }
        if (_selectedElementZ.value != null) {
            _selectedElementZ.value = null
            return true
        }
        if (_activeQuiz.value != null) {
            exitQuiz()
            return true
        }
        val hist = _navHistory.value
        if (hist.isNotEmpty()) {
            _currentSection.value = hist.last()
            _navHistory.value = hist.dropLast(1)
            return true
        }
        if (_currentSection.value != AppSection.HOME) {
            _currentSection.value = AppSection.HOME
            return true
        }
        return false
    }

    fun openElementDetail(z: Int) {
        _selectedElementZ.value = z
        viewModelScope.launch {
            repository.markElementStudied(z)
        }
    }

    fun closeElementDetail() {
        _selectedElementZ.value = null
    }

    fun toggleElementMastered(z: Int) {
        viewModelScope.launch {
            val current = elementProgress.value[z]?.mastered ?: false
            repository.markElementStudied(z, mastered = !current)
            showMessage(if (!current) "Marked mastered (+XP)!" else "Unmarked mastered")
        }
    }

    fun toggleElementInComparison(z: Int) {
        val current = _compareElementZs.value
        _compareElementZs.value = if (z in current) {
            current - z
        } else {
            (current + z).takeLast(4)
        }
    }

    fun openCompareSheet(initialZs: List<Int>? = null) {
        if (initialZs != null && initialZs.isNotEmpty()) {
            _compareElementZs.value = initialZs.take(4)
        }
        _showCompareSheet.value = true
    }

    fun closeCompareSheet() {
        _showCompareSheet.value = false
    }

    // ==================== PROFILE & ONBOARDING ====================
    fun completeOnboarding(
        name: String,
        currentClass: String,
        targetExam: TargetExam,
        level: LearningLevel,
        preferredMode: PreferredLearningMode,
        boardCurriculum: String,
        startDiagnostic: Boolean
    ) {
        viewModelScope.launch {
            repository.updateProfile { p ->
                p.copy(
                    studentName = name.ifBlank { "Chemistry Scholar" },
                    currentClass = currentClass,
                    targetExam = targetExam.name,
                    learningLevel = level.name,
                    preferredMode = preferredMode.name,
                    boardCurriculum = boardCurriculum,
                    onboardingCompleted = true
                )
            }
            if (startDiagnostic) {
                startDiagnosticQuiz()
            }
        }
    }

    fun switchLearningLevel(level: LearningLevel) {
        viewModelScope.launch {
            repository.updateProfile { it.copy(learningLevel = level.name) }
            showMessage("Switched to ${level.shortTitle}")
        }
    }

    fun updateThemeDarkMode(dark: Boolean) {
        viewModelScope.launch {
            repository.updateProfile { it.copy(darkMode = dark) }
        }
    }

    fun updateProfileSettings(
        name: String,
        currentClass: String,
        targetExam: TargetExam,
        level: LearningLevel,
        boardCurriculum: String,
        dailyTarget: Int
    ) {
        viewModelScope.launch {
            repository.updateProfile { p ->
                p.copy(
                    studentName = name.ifBlank { "Chemistry Scholar" },
                    currentClass = currentClass,
                    targetExam = targetExam.name,
                    learningLevel = level.name,
                    boardCurriculum = boardCurriculum,
                    dailyTargetQuestions = dailyTarget.coerceIn(5, 60)
                )
            }
            showMessage("Profile saved offline!")
        }
    }

    // ==================== QUIZ ENGINE ====================
    fun startQuiz(config: QuizConfig) {
        val qs = ElementQuizGenerator.generateQuiz(config)
        if (qs.isEmpty()) {
            showMessage("No questions matched those filters. Try broadening selection.")
            return
        }
        launchQuizSession(config, qs)
    }

    fun startDiagnosticQuiz() {
        val qs = ElementQuizGenerator.generateDiagnosticQuiz()
        val cfg = QuizConfig(
            title = "Diagnostic Level Assessment",
            level = currentLearningLevel(),
            exam = currentTargetExam(),
            questionCount = qs.size,
            isDiagnostic = true
        )
        launchQuizSession(cfg, qs)
    }

    fun startBossBattle(boss: BossBattleConfig) {
        val cfg = QuizConfig(
            title = "Boss Battle: ${boss.title}",
            level = if (boss.difficulty == QuizDifficulty.JEE_ADVANCED) LearningLevel.JEE_ADVANCED else LearningLevel.JEE_MAIN,
            exam = if (boss.difficulty == QuizDifficulty.JEE_ADVANCED) TargetExam.JEE_ADVANCED else TargetExam.JEE_MAIN,
            blockFilter = boss.blockFilter,
            difficulty = boss.difficulty,
            questionCount = boss.questionCount,
            timedMode = true,
            timeLimitSeconds = boss.timeLimitSeconds,
            includeCuratedExamQuestions = true
        )
        startQuiz(cfg)
    }

    fun startSmartRevisionQuiz() {
        val weakZs = elementProgress.value.values
            .filter { it.timesWrong > it.timesCorrect || it.flashcardStatus == FlashcardStatus.DIFFICULT.name || it.flashcardStatus == FlashcardStatus.NEEDS_REVISION.name }
            .map { it.atomicNumber }
        val qs = ElementQuizGenerator.generateRevisionQuizFromMistakes(
            mistakes = mistakes.value,
            weakElementZs = weakZs,
            level = currentLearningLevel(),
            exam = currentTargetExam()
        )
        val cfg = QuizConfig(
            title = "Smart Revision Quiz",
            level = currentLearningLevel(),
            exam = currentTargetExam(),
            questionCount = qs.size
        )
        launchQuizSession(cfg, qs)
    }

    fun startDailyOrWeeklyChallenge(isWeekly: Boolean) {
        val cfg = QuizConfig(
            title = if (isWeekly) "Weekly Mastery Challenge" else "Daily Chemistry Challenge",
            level = currentLearningLevel(),
            exam = currentTargetExam(),
            difficulty = if (isWeekly) QuizDifficulty.HARD else QuizDifficulty.MEDIUM,
            questionCount = if (isWeekly) 12 else 6,
            timedMode = true,
            timeLimitSeconds = if (isWeekly) 300 else 150,
            includeCuratedExamQuestions = true,
            isDailyChallenge = !isWeekly,
            isWeeklyChallenge = isWeekly
        )
        startQuiz(cfg)
    }

    private fun launchQuizSession(config: QuizConfig, questions: List<QuizQuestion>) {
        quizTimerJob?.cancel()
        val pointsPerQ = when (config.exam) {
            TargetExam.NEET, TargetExam.JEE_MAIN, TargetExam.JEE_ADVANCED -> 4
            else -> 1
        }
        _activeQuiz.value = ActiveQuizState(
            config = config,
            questions = questions,
            maxExamScore = questions.size * pointsPerQ,
            secondsRemaining = if (config.timedMode) config.timeLimitSeconds else null
        )
        startTimerLoop()
    }

    private fun startTimerLoop() {
        quizTimerJob?.cancel()
        quizTimerJob = viewModelScope.launch {
            while (true) {
                delay(1000L)
                val state = _activeQuiz.value ?: break
                if (state.isFinished) break
                val nextRem = state.secondsRemaining?.let { (it - 1).coerceAtLeast(0) }
                _activeQuiz.value = state.copy(
                    elapsedSeconds = state.elapsedSeconds + 1,
                    secondsRemaining = nextRem
                )
                if (nextRem == 0) {
                    finishQuiz()
                    break
                }
            }
        }
    }

    fun toggleOptionSelection(index: Int) {
        val state = _activeQuiz.value ?: return
        if (state.answerSubmitted) return // Prevent multiple answers to same question!
        val q = state.currentQuestion ?: return
        if (q.format == QuestionFormat.MULTIPLE_CORRECT) {
            val updated = if (index in state.selectedOptionIndices) {
                state.selectedOptionIndices - index
            } else {
                state.selectedOptionIndices + index
            }
            _activeQuiz.value = state.copy(selectedOptionIndices = updated)
        } else {
            // Single-select auto-submits immediately for snappy Duolingo-like feel
            _activeQuiz.value = state.copy(selectedOptionIndices = setOf(index))
            submitCurrentAnswer()
        }
    }

    fun updateNumericInput(text: String) {
        val state = _activeQuiz.value ?: return
        if (state.answerSubmitted) return
        _activeQuiz.value = state.copy(numericInput = text)
    }

    fun revealSelfAssessment() {
        val state = _activeQuiz.value ?: return
        _activeQuiz.value = state.copy(revealedSelfAssessment = true)
    }

    fun submitSelfAssessment(knewIt: Boolean) {
        val state = _activeQuiz.value ?: return
        if (state.answerSubmitted) return
        val q = state.currentQuestion ?: return
        applyEvaluation(state, q, isCorrect = knewIt, scoreDelta = if (knewIt) 1 else 0, userAnsStr = if (knewIt) "Self-assessed Correct" else "Needs Review")
    }

    fun submitCurrentAnswer() {
        val state = _activeQuiz.value ?: return
        if (state.answerSubmitted) return
        val q = state.currentQuestion ?: return

        val isCorrect: Boolean
        val scoreDelta: Int
        val userAnsStr: String

        when (q.format) {
            QuestionFormat.INTEGER_NUMERICAL -> {
                val cleaned = state.numericInput.trim()
                isCorrect = cleaned.equals(q.correctNumericAnswer.trim(), ignoreCase = true)
                userAnsStr = cleaned.ifBlank { "(blank)" }
                scoreDelta = if (isCorrect) 4 else 0
            }
            QuestionFormat.MULTIPLE_CORRECT -> {
                val sel = state.selectedOptionIndices
                val cor = q.correctIndices
                isCorrect = sel == cor && sel.isNotEmpty()
                userAnsStr = sel.sorted().mapNotNull { q.options.getOrNull(it) }.joinToString("; ")
                scoreDelta = when {
                    sel.isEmpty() -> 0
                    sel.any { it !in cor } -> -2 // JEE Advanced negative marking
                    sel == cor -> 4
                    else -> sel.size.coerceAtMost(3) // JEE Advanced partial marking (+1/+2/+3)
                }
            }
            else -> {
                val sel = state.selectedOptionIndices.firstOrNull()
                isCorrect = sel != null && sel in q.correctIndices
                userAnsStr = sel?.let { q.options.getOrNull(it) } ?: "(none)"
                scoreDelta = when (state.config.exam) {
                    TargetExam.NEET, TargetExam.JEE_MAIN, TargetExam.JEE_ADVANCED -> if (isCorrect) 4 else -1
                    else -> if (isCorrect) 1 else 0
                }
            }
        }
        applyEvaluation(state, q, isCorrect, scoreDelta, userAnsStr)
    }

    private fun applyEvaluation(
        state: ActiveQuizState,
        q: QuizQuestion,
        isCorrect: Boolean,
        scoreDelta: Int,
        userAnsStr: String
    ) {
        val nextStreak = if (isCorrect) state.currentStreak + 1 else 0
        val xpGain = GamificationEngine.calculateQuestionXp(q.difficulty, nextStreak, isCorrect)

        _activeQuiz.value = state.copy(
            answerSubmitted = true,
            lastAnswerCorrect = isCorrect,
            showWrongPopup = !isCorrect,
            lastXpGained = xpGain,
            totalXpEarned = state.totalXpEarned + xpGain,
            correctCount = state.correctCount + if (isCorrect) 1 else 0,
            examScore = state.examScore + scoreDelta,
            currentStreak = nextStreak
        )

        viewModelScope.launch {
            q.elementZ?.let { z ->
                repository.recordElementAnswer(z, isCorrect)
            }
            if (!isCorrect) {
                val correctLabel = when (q.format) {
                    QuestionFormat.INTEGER_NUMERICAL, QuestionFormat.SHORT_ANSWER, QuestionFormat.DESCRIPTIVE_BOARD ->
                        q.correctNumericAnswer
                    else -> q.correctIndices.sorted().mapNotNull { q.options.getOrNull(it) }.joinToString(" | ")
                }
                repository.saveMistake(
                    questionKey = q.id,
                    prompt = q.prompt,
                    correctAnswer = correctLabel,
                    userAnswer = userAnsStr,
                    explanation = q.explanation,
                    topicTag = q.topicTag,
                    blockCode = q.block?.name,
                    elementZ = q.elementZ,
                    examTag = q.exam.name
                )
            } else {
                // If this question was in Mistake Notebook, advance its spaced repetition interval!
                repository.advanceMistakeSpacedRepetition(q.id, answeredCorrectly = true)
            }
        }
    }

    fun dismissWrongPopup() {
        _activeQuiz.value = _activeQuiz.value?.copy(showWrongPopup = false)
    }

    fun nextQuestion() {
        val state = _activeQuiz.value ?: return
        if (state.currentIndex + 1 >= state.questions.size) {
            finishQuiz()
        } else {
            _activeQuiz.value = state.copy(
                currentIndex = state.currentIndex + 1,
                selectedOptionIndices = emptySet(),
                numericInput = "",
                revealedSelfAssessment = false,
                answerSubmitted = false,
                lastAnswerCorrect = null,
                showWrongPopup = false,
                lastXpGained = 0
            )
        }
    }

    private fun finishQuiz() {
        quizTimerJob?.cancel()
        val state = _activeQuiz.value ?: return
        if (state.isFinished) return

        val accuracy = if (state.questions.isNotEmpty()) state.correctCount.toFloat() / state.questions.size else 0f
        val completionBonus = if (accuracy >= 0.8f) 40 else if (accuracy >= 0.5f) 20 else 10
        val finalXp = state.totalXpEarned + completionBonus

        val suggested = if (state.config.isDiagnostic) {
            when {
                accuracy >= 0.85f -> LearningLevel.JEE_ADVANCED
                accuracy >= 0.70f -> LearningLevel.JEE_MAIN
                accuracy >= 0.55f -> LearningLevel.NEET
                accuracy >= 0.35f -> LearningLevel.BOARD
                else -> LearningLevel.FOUNDATION
            }
        } else null

        _activeQuiz.value = state.copy(
            isFinished = true,
            totalXpEarned = finalXp,
            showWrongPopup = false,
            diagnosticSuggestedLevel = suggested
        )

        viewModelScope.launch {
            repository.recordQuizSession(
                modeTitle = state.config.title,
                topicLabel = state.config.comboType.label,
                blockCode = state.config.blockFilter?.name,
                examTag = state.config.exam.name,
                levelTag = state.config.level.name,
                score = state.examScore,
                maxScore = state.maxExamScore,
                correctCount = state.correctCount,
                totalCount = state.questions.size,
                xpEarned = finalXp,
                durationSeconds = state.elapsedSeconds,
                markDailyChallenge = state.config.isDailyChallenge,
                markWeeklyChallenge = state.config.isWeeklyChallenge
            )
        }
    }

    fun exitQuiz() {
        quizTimerJob?.cancel()
        _activeQuiz.value = null
    }

    // ==================== FLASHCARDS, BLOCKS, REVISION, DATA ====================
    fun markFlashcard(z: Int, status: FlashcardStatus) {
        viewModelScope.launch {
            repository.updateFlashcardStatus(z, status)
        }
    }

    fun markBlockSectionCompleted(sectionId: String, blockCode: String) {
        viewModelScope.launch {
            repository.markBlockTheoryCompleted(sectionId, blockCode)
            showMessage("Section completed! +25 XP")
        }
    }

    fun markMistakeMastered(key: String, mastered: Boolean) {
        viewModelScope.launch {
            repository.markMistakeMastered(key, mastered)
        }
    }

    fun advanceSpacedRepetition(key: String, correct: Boolean) {
        viewModelScope.launch {
            repository.advanceMistakeSpacedRepetition(key, correct)
            showMessage(if (correct) "Interval upgraded! +15 XP" else "Scheduled for 1-day review")
        }
    }

    fun deleteMistake(key: String) {
        viewModelScope.launch {
            repository.deleteMistake(key)
        }
    }

    fun exportProgressJson(onReady: (String) -> Unit) {
        viewModelScope.launch {
            val json = repository.exportAllDataToJson()
            onReady(json)
        }
    }

    fun importProgressJson(jsonText: String) {
        viewModelScope.launch {
            val result = repository.importAllDataFromJson(jsonText)
            result.onSuccess { showMessage(it) }
                .onFailure { showMessage("Import failed: invalid backup JSON") }
        }
    }

    fun resetAllProgress() {
        viewModelScope.launch {
            repository.resetAllProgress()
            showMessage("All local progress has been reset.")
        }
    }

    fun currentLearningLevel(): LearningLevel =
        LearningLevel.entries.firstOrNull { it.name == profile.value.learningLevel } ?: LearningLevel.BOARD

    fun currentTargetExam(): TargetExam =
        TargetExam.entries.firstOrNull { it.name == profile.value.targetExam } ?: TargetExam.JEE_MAIN
}
