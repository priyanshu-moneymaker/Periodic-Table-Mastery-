package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface PeriodicMasteryDao {

    // Profile
    @Query("SELECT * FROM student_profile WHERE id = 1")
    fun observeProfile(): Flow<StudentProfileEntity?>

    @Query("SELECT * FROM student_profile WHERE id = 1")
    suspend fun getProfileOnce(): StudentProfileEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertProfile(profile: StudentProfileEntity)

    // Element Progress
    @Query("SELECT * FROM element_progress ORDER BY atomicNumber ASC")
    fun observeAllElementProgress(): Flow<List<ElementProgressEntity>>

    @Query("SELECT * FROM element_progress")
    suspend fun getAllElementProgressOnce(): List<ElementProgressEntity>

    @Query("SELECT * FROM element_progress WHERE atomicNumber = :z")
    suspend fun getElementProgressOnce(z: Int): ElementProgressEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertElementProgress(progress: ElementProgressEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertAllElementProgress(list: List<ElementProgressEntity>)

    // Mistake Notebook & Spaced Repetition
    @Query("SELECT * FROM mistake_notebook ORDER BY mastered ASC, nextReviewEpochDay ASC, updatedAt DESC")
    fun observeMistakes(): Flow<List<MistakeEntryEntity>>

    @Query("SELECT * FROM mistake_notebook")
    suspend fun getAllMistakesOnce(): List<MistakeEntryEntity>

    @Query("SELECT * FROM mistake_notebook WHERE questionKey = :key")
    suspend fun getMistakeOnce(key: String): MistakeEntryEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertMistake(entry: MistakeEntryEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertAllMistakes(list: List<MistakeEntryEntity>)

    @Query("DELETE FROM mistake_notebook WHERE questionKey = :key")
    suspend fun deleteMistake(key: String)

    // Quiz Sessions
    @Query("SELECT * FROM quiz_sessions ORDER BY completedAt DESC")
    fun observeQuizSessions(): Flow<List<QuizSessionEntity>>

    @Query("SELECT * FROM quiz_sessions ORDER BY completedAt DESC")
    suspend fun getAllQuizSessionsOnce(): List<QuizSessionEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertQuizSession(session: QuizSessionEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAllQuizSessions(list: List<QuizSessionEntity>)

    // Achievements
    @Query("SELECT * FROM unlocked_achievements ORDER BY unlockedAt DESC")
    fun observeAchievements(): Flow<List<AchievementUnlockEntity>>

    @Query("SELECT * FROM unlocked_achievements")
    suspend fun getAllAchievementsOnce(): List<AchievementUnlockEntity>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertAchievement(item: AchievementUnlockEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAllAchievements(list: List<AchievementUnlockEntity>)

    // Block Theory Progress
    @Query("SELECT * FROM block_theory_read")
    fun observeBlockTheoryRead(): Flow<List<BlockTheoryReadEntity>>

    @Query("SELECT * FROM block_theory_read")
    suspend fun getAllBlockTheoryReadOnce(): List<BlockTheoryReadEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertBlockTheoryRead(entry: BlockTheoryReadEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertAllBlockTheoryRead(list: List<BlockTheoryReadEntity>)

    // Full Reset
    @Query("DELETE FROM element_progress")
    suspend fun clearElementProgress()

    @Query("DELETE FROM mistake_notebook")
    suspend fun clearMistakes()

    @Query("DELETE FROM quiz_sessions")
    suspend fun clearQuizSessions()

    @Query("DELETE FROM unlocked_achievements")
    suspend fun clearAchievements()

    @Query("DELETE FROM block_theory_read")
    suspend fun clearBlockTheoryRead()
}
