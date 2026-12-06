package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "student_profile")
data class StudentProfileEntity(
    @PrimaryKey val id: Int = 1,
    val studentName: String = "Chemistry Scholar",
    val currentClass: String = "Class 11",
    val targetExam: String = "JEE_MAIN",
    val learningLevel: String = "BOARD",
    val preferredMode: String = "INTERACTIVE_EXPLORER",
    val boardCurriculum: String = "CBSE (NCERT)",
    val dailyTargetQuestions: Int = 15,
    val darkMode: Boolean = true,
    val onboardingCompleted: Boolean = false,
    val xp: Int = 0,
    val streakDays: Int = 1,
    val highestStreak: Int = 1,
    val lastActiveEpochDay: Long = 0L,
    val todayQuestionsAnswered: Int = 0,
    val dailyChallengeCompletedDay: Long = -1L,
    val weeklyChallengeCompletedWeek: Long = -1L
)

@Entity(tableName = "element_progress")
data class ElementProgressEntity(
    @PrimaryKey val atomicNumber: Int,
    val studied: Boolean = false,
    val mastered: Boolean = false,
    val flashcardStatus: String = "UNSEEN", // UNSEEN, KNOWN, NEEDS_REVISION, DIFFICULT
    val timesCorrect: Int = 0,
    val timesWrong: Int = 0,
    val lastStudiedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "mistake_notebook")
data class MistakeEntryEntity(
    @PrimaryKey val questionKey: String,
    val prompt: String,
    val correctAnswer: String,
    val userAnswer: String,
    val explanation: String,
    val topicTag: String,
    val blockCode: String?, // "S", "P", "D", "F" or null
    val elementZ: Int?,
    val examTag: String,
    val repetitionStage: Int = 0, // 0->1d, 1->3d, 2->7d, 3->14d, 4->30d
    val nextReviewEpochDay: Long,
    val mastered: Boolean = false,
    val wrongCount: Int = 1,
    val updatedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "quiz_sessions")
data class QuizSessionEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val modeTitle: String,
    val topicLabel: String,
    val blockCode: String?,
    val examTag: String,
    val levelTag: String,
    val score: Int,
    val maxScore: Int,
    val correctCount: Int,
    val totalCount: Int,
    val xpEarned: Int,
    val durationSeconds: Int,
    val completedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "unlocked_achievements")
data class AchievementUnlockEntity(
    @PrimaryKey val achievementId: String,
    val unlockedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "block_theory_read")
data class BlockTheoryReadEntity(
    @PrimaryKey val sectionId: String, // e.g. "S_THEORY", "P_EXCEPTIONS"
    val blockCode: String,
    val completedAt: Long = System.currentTimeMillis()
)
