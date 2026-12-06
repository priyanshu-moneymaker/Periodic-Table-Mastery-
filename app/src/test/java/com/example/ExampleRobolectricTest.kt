package com.example

import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import com.example.data.local.AppDatabase
import com.example.data.local.MasteryRepository
import com.example.data.model.FlashcardStatus
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [35])
class ExampleRobolectricTest {

    private lateinit var db: AppDatabase
    private lateinit var repo: MasteryRepository

    @Before
    fun setup() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        db = Room.inMemoryDatabaseBuilder(context, AppDatabase::class.java)
            .allowMainThreadQueries()
            .build()
        repo = MasteryRepository(db.dao())
    }

    @After
    fun teardown() {
        db.close()
    }

    @Test
    fun appNameMatchesPeriodicTableMastery() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        assertEquals("Periodic Table Mastery", context.getString(R.string.app_name))
    }

    @Test
    fun persistenceSpacedRepetitionAndJsonExportImportRoundtrip() = runTest {
        repo.ensureInitialProfile()
        repo.updateProfile { it.copy(studentName = "Aarav", onboardingCompleted = true) }
        repo.markElementStudied(24, mastered = true)
        repo.updateFlashcardStatus(29, FlashcardStatus.DIFFICULT)
        repo.saveMistake(
            questionKey = "jm_01",
            prompt = "Group 13 IE1 order?",
            correctAnswer = "B > Tl > Ga > Al > In",
            userAnswer = "B > Al > Ga > In > Tl",
            explanation = "3d and 4f contractions",
            topicTag = "Group 13 IE1",
            blockCode = "P",
            elementZ = 81,
            examTag = "JEE_MAIN"
        )

        // Advance spaced repetition from stage 0 (1d) -> stage 1 (3d)
        repo.advanceMistakeSpacedRepetition("jm_01", answeredCorrectly = true)
        val mistakesAfterAdvance = repo.mistakesFlow.first()
        assertEquals(1, mistakesAfterAdvance.first().repetitionStage)

        // Export JSON backup
        val json = repo.exportAllDataToJson()
        assertTrue(json.contains("Aarav"))
        assertTrue(json.contains("jm_01"))

        // Reset progress and verify cleared
        repo.resetAllProgress()
        assertEquals(0, repo.profileFlow.first().xp)
        assertTrue(repo.elementProgressFlow.first().isEmpty())

        // Import JSON backup and verify full restoration
        val importRes = repo.importAllDataFromJson(json)
        assertTrue(importRes.isSuccess)
        assertEquals("Aarav", repo.profileFlow.first().studentName)
        assertTrue(repo.elementProgressFlow.first()[24]?.mastered == true)
        assertEquals(1, repo.mistakesFlow.first().size)
    }
}
