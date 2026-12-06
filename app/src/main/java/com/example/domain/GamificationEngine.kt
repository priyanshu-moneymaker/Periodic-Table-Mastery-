package com.example.domain

import com.example.data.model.AchievementDefinition
import com.example.data.model.ElementBlock
import com.example.data.model.QuizDifficulty

data class StudentRank(
    val level: Int,
    val title: String,
    val currentXp: Int,
    val levelStartXp: Int,
    val nextLevelXp: Int
) {
    val progressFraction: Float
        get() {
            val span = (nextLevelXp - levelStartXp).coerceAtLeast(1)
            return ((currentXp - levelStartXp).toFloat() / span).coerceIn(0f, 1f)
        }
}

data class BossBattleConfig(
    val id: String,
    val title: String,
    val subtitle: String,
    val blockFilter: ElementBlock?,
    val difficulty: QuizDifficulty,
    val questionCount: Int,
    val timeLimitSeconds: Int,
    val rewardXp: Int
)

data class DemoLeaderboardEntry(
    val rank: Int,
    val name: String,
    val badge: String,
    val xp: Int,
    val streakDays: Int,
    val isCurrentUser: Boolean = false
)

object GamificationEngine {

    private val levelThresholds = listOf(
        0 to "Novice Alchemist",
        150 to "Element Seeker",
        400 to "Valence Apprentice",
        800 to "Orbital Scholar",
        1350 to "Periodic Navigator",
        2100 to "Block Specialist",
        3100 to "Trend Tactician",
        4500 to "NCERT Virtuoso",
        6500 to "JEE Contender",
        9000 to "Periodic Grandmaster"
    )

    fun computeRank(xp: Int): StudentRank {
        val safeXp = xp.coerceAtLeast(0)
        var currentIndex = 0
        for (i in levelThresholds.indices) {
            if (safeXp >= levelThresholds[i].first) {
                currentIndex = i
            }
        }
        val levelStart = levelThresholds[currentIndex].first
        val nextXp = if (currentIndex + 1 < levelThresholds.size) {
            levelThresholds[currentIndex + 1].first
        } else {
            levelStart + 2500
        }
        return StudentRank(
            level = currentIndex + 1,
            title = levelThresholds[currentIndex].second,
            currentXp = safeXp,
            levelStartXp = levelStart,
            nextLevelXp = nextXp
        )
    }

    fun calculateQuestionXp(
        difficulty: QuizDifficulty,
        streakCount: Int,
        isCorrect: Boolean
    ): Int {
        if (!isCorrect) return 0
        val streakBonus = (streakCount.coerceAtMost(10)) * 2
        return difficulty.xpPerCorrect + streakBonus
    }

    val allAchievements: List<AchievementDefinition> = listOf(
        AchievementDefinition(
            "element_explorer",
            "Element Explorer",
            "Study at least 10 elements in the Interactive Periodic Table.",
            100,
            "explore"
        ),
        AchievementDefinition(
            "periodic_master",
            "Periodic Master",
            "Master 30 or more elements across quizzes and flashcards.",
            300,
            "trophy"
        ),
        AchievementDefinition(
            "s_block_champion",
            "s-Block Champion",
            "Complete an s-Block quiz with 80%+ accuracy or finish s-Block theory.",
            150,
            "s_block"
        ),
        AchievementDefinition(
            "p_block_expert",
            "p-Block Expert",
            "Complete a p-Block quiz with 80%+ accuracy or finish p-Block theory.",
            180,
            "p_block"
        ),
        AchievementDefinition(
            "d_block_specialist",
            "d-Block Specialist",
            "Complete a d-Block quiz with 80%+ accuracy or finish d-Block theory.",
            200,
            "d_block"
        ),
        AchievementDefinition(
            "f_block_master",
            "f-Block Master",
            "Complete an f-Block quiz with 80%+ accuracy or finish f-Block theory.",
            220,
            "f_block"
        ),
        AchievementDefinition(
            "neet_warrior",
            "NEET Warrior",
            "Complete 2 NEET-level practice sessions with 70%+ accuracy.",
            250,
            "neet"
        ),
        AchievementDefinition(
            "jee_main_champion",
            "JEE Main Champion",
            "Complete 2 JEE Main practice sessions with 70%+ accuracy.",
            280,
            "jee_main"
        ),
        AchievementDefinition(
            "jee_advanced_legend",
            "JEE Advanced Legend",
            "Score 70%+ on a JEE Advanced multi-concept quiz or Boss Battle.",
            350,
            "jee_adv"
        )
    )

    val bossBattles: List<BossBattleConfig> = listOf(
        BossBattleConfig(
            "boss_alkali",
            "Alkali Titan",
            "s-Block flame colors, hydration anomalies & diagonal relationships",
            ElementBlock.S,
            QuizDifficulty.MEDIUM,
            8,
            180,
            150
        ),
        BossBattleConfig(
            "boss_halogen",
            "p-Block Sovereign",
            "Inert pair effect, Group 13–18 oxides, hydrides & noble gas compounds",
            ElementBlock.P,
            QuizDifficulty.HARD,
            10,
            240,
            220
        ),
        BossBattleConfig(
            "boss_transition",
            "Transition Dragon",
            "3d–5d electronic exceptions, magnetic moments, KMnO₄ & K₂Cr₂O₇",
            ElementBlock.D,
            QuizDifficulty.HARD,
            10,
            240,
            250
        ),
        BossBattleConfig(
            "boss_lanthanoid",
            "f-Block Architect",
            "Lanthanoid contraction, Ce⁴⁺/Eu²⁺/Yb²⁺ stability & actinoid configs",
            ElementBlock.F,
            QuizDifficulty.JEE_ADVANCED,
            8,
            240,
            280
        ),
        BossBattleConfig(
            "boss_grandmaster",
            "Periodic Grandmaster",
            "All 118 elements, cross-block trends & JEE Advanced exceptions",
            null,
            QuizDifficulty.JEE_ADVANCED,
            12,
            300,
            400
        )
    )

    /**
     * Honest local demo benchmark scores (explicitly labeled as Offline Local Demo Benchmarks,
     * never disguised as fake online competitors).
     */
    fun buildHonestDemoLeaderboard(
        userName: String,
        userXp: Int,
        userStreak: Int
    ): List<DemoLeaderboardEntry> {
        val demos = listOf(
            DemoLeaderboardEntry(0, "Demo Benchmark: Grandmaster", "Local Demo • JEE Adv", 4800, 30, false),
            DemoLeaderboardEntry(0, "Demo Benchmark: Olympiad Pace", "Local Demo • JEE Main", 2650, 18, false),
            DemoLeaderboardEntry(0, "Demo Benchmark: NCERT Pro", "Local Demo • NEET", 1450, 12, false),
            DemoLeaderboardEntry(0, "Demo Benchmark: Board Topper", "Local Demo • Class 12", 720, 7, false),
            DemoLeaderboardEntry(0, "Demo Benchmark: Starter", "Local Demo • Class 10", 240, 3, false),
            DemoLeaderboardEntry(0, userName.ifBlank { "You" }, "Your Local Profile", userXp, userStreak, true)
        ).sortedByDescending { it.xp }

        return demos.mapIndexed { idx, entry -> entry.copy(rank = idx + 1) }
    }
}
