package com.example

import com.example.data.dataset.BlockCurriculumData
import com.example.data.dataset.ElementDatabase
import com.example.data.dataset.ExamQuestionBank
import com.example.data.dataset.PeriodicTrendsData
import com.example.data.model.ElementBlock
import com.example.data.model.QuestionFormat
import com.example.data.model.QuizComboType
import com.example.data.model.QuizDifficulty
import com.example.domain.ElementQuizGenerator
import com.example.domain.GamificationEngine
import com.example.domain.QuizConfig
import org.junit.Assert.*
import org.junit.Test

class PeriodicMasteryUnitTest {

    @Test
    fun validateAll118ElementsIupacIntegrity() {
        val report = ElementDatabase.validateDataset()
        assertEquals("Must contain exactly 118 elements", 118, report.totalElements)
        assertTrue("Validation issues: ${report.issues}", report.isCompletelyValid)
        assertTrue(report.atomicNumbersValid)
        assertTrue(report.uniqueSymbolsValid)
        assertTrue(report.uniqueNamesValid)
        assertTrue(report.positionsUniqueValid)
        assertTrue(report.blockClassificationValid)

        // Verify classic electronic configuration exceptions
        assertEquals("[Ar] 3d⁵ 4s¹", ElementDatabase.getByZ(24)?.electronicConfiguration) // Cr
        assertEquals("[Ar] 3d¹⁰ 4s¹", ElementDatabase.getByZ(29)?.electronicConfiguration) // Cu
        assertEquals("[Kr] 4d¹⁰", ElementDatabase.getByZ(46)?.electronicConfiguration) // Pd
        assertEquals("[Xe] 4f⁷ 5d¹ 6s²", ElementDatabase.getByZ(64)?.electronicConfiguration) // Gd
        assertEquals("[Xe] 4f¹⁴ 5d⁴ 6s²", ElementDatabase.getByZ(74)?.electronicConfiguration) // W (NOT 5d5 6s1)
        assertEquals("[Rn] 6d² 7s²", ElementDatabase.getByZ(90)?.electronicConfiguration) // Th (zero 5f)
        assertEquals("[Rn] 5f¹⁴ 7s² 7p¹", ElementDatabase.getByZ(103)?.electronicConfiguration) // Lr

        // Verify standard atomic weight vs mass number distinction
        assertTrue(ElementDatabase.getByZ(92)!!.isStandardAtomicWeight) // Uranium has standard weight 238.03
        assertFalse(ElementDatabase.getByZ(43)!!.isStandardAtomicWeight) // Technetium [98]
        assertEquals("[98]", ElementDatabase.getByZ(43)?.atomicMassDisplay)
        assertFalse(ElementDatabase.getByZ(118)!!.isStandardAtomicWeight) // Oganesson [294]
        assertEquals(ElementBlock.S, ElementDatabase.getByZ(2)?.block) // Helium is s-block
    }

    @Test
    fun all21QuizCombinationsGenerateValidQuestions() {
        for (combo in QuizComboType.entries) {
            val qs = ElementQuizGenerator.generateQuiz(
                QuizConfig(
                    comboType = combo,
                    difficulty = QuizDifficulty.MEDIUM,
                    questionCount = 5
                ),
                seed = 12345L
            )
            assertTrue("Combo ${combo.name} should generate questions", qs.isNotEmpty())
            qs.forEach { q ->
                assertEquals("4 distinct options for ${combo.name}", 4, q.options.toSet().size)
                assertEquals(1, q.correctIndices.size)
                assertTrue(q.correctIndices.first() in 0..3)
            }
        }
    }

    @Test
    fun verifyTrendsCurriculaAndGamificationEngine() {
        assertEquals(9, PeriodicTrendsData.allTrends.size)
        assertEquals(5, BlockCurriculumData.allModules.size) // S, P, D, F, H_HE
        assertEquals(9, GamificationEngine.allAchievements.size)

        // Verify major exam question formats exist in curated bank
        val formats = ExamQuestionBank.curatedQuestions.map { it.format }.toSet()
        assertTrue(QuestionFormat.SINGLE_MCQ in formats)
        assertTrue(QuestionFormat.MULTIPLE_CORRECT in formats)
        assertTrue(QuestionFormat.ASSERTION_REASON in formats)
        assertTrue(QuestionFormat.STATEMENT_BASED in formats)
        assertTrue(QuestionFormat.MATRIX_MATCH in formats)
        assertTrue(QuestionFormat.INTEGER_NUMERICAL in formats)
        assertTrue(QuestionFormat.SHORT_ANSWER in formats)
        assertTrue(QuestionFormat.DESCRIPTIVE_BOARD in formats)

        // XP and rank progression
        val rankStart = GamificationEngine.computeRank(0)
        val rankMid = GamificationEngine.computeRank(1500)
        assertEquals(1, rankStart.level)
        assertTrue(rankMid.level > rankStart.level)
        val xpWithStreak = GamificationEngine.calculateQuestionXp(QuizDifficulty.HARD, streakCount = 5, isCorrect = true)
        assertEquals(40, xpWithStreak)
        assertEquals(0, GamificationEngine.calculateQuestionXp(QuizDifficulty.HARD, streakCount = 5, isCorrect = false))

        // Honest demo leaderboard includes current user
        val board = GamificationEngine.buildHonestDemoLeaderboard("Priyanshu", 500, 4)
        assertTrue(board.any { it.isCurrentUser && it.name == "Priyanshu" })
        assertTrue(board.filter { !it.isCurrentUser }.all { it.name.contains("Demo") })
    }
}
