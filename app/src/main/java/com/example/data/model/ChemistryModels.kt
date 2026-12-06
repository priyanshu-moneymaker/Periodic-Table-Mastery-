package com.example.data.model

import androidx.compose.ui.graphics.Color
import com.example.ui.theme.*

enum class AppSection(val label: String, val shortLabel: String) {
    HOME("Home", "Home"),
    LEARN("Learn & Trends", "Learn"),
    PERIODIC_TABLE("Periodic Table", "Table"),
    ELEMENT_QUIZ("Element Quiz", "Quiz"),
    BLOCK_LEARNING("Block-wise Learning", "Blocks"),
    EXAM_PREP("Exam Preparation", "Exams"),
    FLASHCARDS("Flashcards", "Cards"),
    CHALLENGE_ARENA("Challenge Arena", "Arena"),
    REVISION_NOTEBOOK("Revision Notebook", "Revision"),
    ANALYTICS("Progress & Analytics", "Analytics"),
    SETTINGS("Settings", "Settings")
}

enum class LearningLevel(
    val levelNumber: Int,
    val title: String,
    val shortTitle: String,
    val targetAudience: String,
    val description: String
) {
    FOUNDATION(
        1,
        "Level 1: Class 9–10 Foundation",
        "Class 9–10",
        "Class 9 & 10 Students",
        "First 20 elements, symbols, atomic numbers, groups, periods, metals/non-metals/metalloids & basic trends."
    ),
    BOARD(
        2,
        "Level 2: Class 11–12 Board",
        "Class 11–12 Board",
        "CBSE & State Board",
        "NCERT theory, electronic configuration, periodic properties, exceptions, board MCQs, short & descriptive answers."
    ),
    NEET(
        3,
        "Level 3: NEET Medical",
        "NEET",
        "NEET-UG Aspirants",
        "NCERT line-by-line mastery, Assertion-Reason, statement-based MCQs, high-yield exceptions (+4 / -1 marking)."
    ),
    JEE_MAIN(
        4,
        "Level 4: JEE Main",
        "JEE Main",
        "JEE Main Aspirants",
        "Application MCQs, numerical problems, orbital configurations, trend comparisons & timed drills (+4 / -1)."
    ),
    JEE_ADVANCED(
        5,
        "Level 5: JEE Advanced",
        "JEE Advanced",
        "JEE Advanced Aspirants",
        "Multiple correct MCQs, matrix match, integer type, multi-concept ordering & deep inorganic applications."
    )
}

enum class TargetExam(val label: String, val markingScheme: String) {
    CBSE_BOARD("CBSE Board", "+1 per MCQ • No negative marking"),
    STATE_BOARD("State Board", "+1 per MCQ • Board descriptive rubric"),
    NEET("NEET-UG", "+4 Correct • -1 Incorrect • 0 Unattempted"),
    JEE_MAIN("JEE Main", "+4 Correct • -1 Incorrect (MCQ) • 0 Unattempted"),
    JEE_ADVANCED("JEE Advanced", "+4 All Correct • Partial (+3/+2/+1) • -2 Wrong")
}

enum class PreferredLearningMode(val label: String, val subtitle: String) {
    INTERACTIVE_EXPLORER("Interactive Explorer", "Explore periodic table & visual trends first"),
    GAMIFIED_DRILLS("Gamified Quizzes", "Fast XP drills, streaks & boss battles"),
    CONCEPT_THEORY("Deep Theory & NCERT", "Structured block-wise theory & revision cards"),
    EXAM_SPRINT("Exam Sprint", "Timed exam papers & error notebook mastery")
}

enum class ElementBlock(val code: String, val title: String, val groupsSummary: String) {
    S("s", "s-Block", "Groups 1–2 (+ He)"),
    P("p", "p-Block", "Groups 13–18"),
    D("d", "d-Block", "Groups 3–12"),
    F("f", "f-Block", "Lanthanoids & Actinoids")
}

enum class ElementCategory(val displayName: String, val color: Color) {
    ALKALI_METAL("Alkali Metal", CatAlkaliMetal),
    ALKALINE_EARTH_METAL("Alkaline Earth Metal", CatAlkalineEarth),
    TRANSITION_METAL("Transition Metal", CatTransitionMetal),
    POST_TRANSITION_METAL("Post-Transition Metal", CatPostTransition),
    METALLOID("Metalloid", CatMetalloid),
    REACTIVE_NONMETAL("Reactive Nonmetal", CatReactiveNonmetal),
    HALOGEN("Halogen", CatHalogen),
    NOBLE_GAS("Noble Gas", CatNobleGas),
    LANTHANOID("Lanthanoid", CatLanthanoid),
    ACTINOID("Actinoid", CatActinoid)
}

/**
 * Scientifically verified IUPAC element record.
 * Distinguishes standard atomic weight (e.g. 12.011 u) from longest-lived isotope mass number
 * (e.g. [226] for Ra) via [isStandardAtomicWeight].
 */
data class ChemicalElement(
    val atomicNumber: Int,
    val symbol: String,
    val name: String,
    val atomicMassValue: Double,
    val atomicMassDisplay: String,
    val isStandardAtomicWeight: Boolean,
    val electronicConfiguration: String,
    val period: Int,
    val group: Int?, // 1..18; null for lanthanoids (57..71) & actinoids (89..103) placed in f-block rows
    val tableRow: Int, // 1..7 main table, 9 lanthanoids, 10 actinoids
    val tableColumn: Int, // 1..18
    val block: ElementBlock,
    val category: ElementCategory,
    val oxidationStates: String,
    val standardState: String,
    val atomicRadiusPm: Int?,
    val firstIonizationKjMol: Double?,
    val electronegativityPauling: Double?,
    val meltingPointK: Double?,
    val boilingPointK: Double?,
    val physicalProperties: String,
    val chemicalProperties: String,
    val jeeRelevantFacts: String,
    val isConfigException: Boolean = false,
    val exceptionNote: String = "",
    val keyReactions: String = "",
    val provenance: String = "IUPAC CIAAW 2021 / NIST Atomic Spectra / NCERT Class XI-XII"
) {
    val massWithUnit: String
        get() = if (isStandardAtomicWeight) "$atomicMassDisplay u" else "$atomicMassDisplay (mass no.)"
}

enum class QuizComboType(val label: String, val category: String, val minLevel: LearningLevel) {
    Z_TO_NAME("Atomic Number → Name", "Basic", LearningLevel.FOUNDATION),
    Z_TO_SYMBOL("Atomic Number → Symbol", "Basic", LearningLevel.FOUNDATION),
    Z_TO_MASS("Atomic Number → Atomic Mass", "Basic", LearningLevel.FOUNDATION),
    NAME_TO_Z("Element Name → Atomic Number", "Basic", LearningLevel.FOUNDATION),
    NAME_TO_SYMBOL("Element Name → Symbol", "Basic", LearningLevel.FOUNDATION),
    NAME_TO_MASS("Element Name → Atomic Mass", "Basic", LearningLevel.FOUNDATION),
    SYMBOL_TO_NAME("Chemical Symbol → Name", "Basic", LearningLevel.FOUNDATION),
    SYMBOL_TO_Z("Chemical Symbol → Atomic Number", "Basic", LearningLevel.FOUNDATION),
    SYMBOL_TO_MASS("Chemical Symbol → Atomic Mass", "Basic", LearningLevel.FOUNDATION),
    MASS_TO_NAME("Atomic Mass → Name", "Basic", LearningLevel.BOARD),
    MASS_TO_SYMBOL("Atomic Mass → Symbol", "Basic", LearningLevel.BOARD),
    MASS_TO_Z("Atomic Mass → Atomic Number", "Basic", LearningLevel.BOARD),
    CONFIG_TO_NAME("Electronic Config → Name", "Advanced", LearningLevel.BOARD),
    NAME_TO_CONFIG("Element Name → Electronic Config", "Advanced", LearningLevel.BOARD),
    Z_TO_CONFIG("Atomic Number → Electronic Config", "Advanced", LearningLevel.BOARD),
    CONFIG_TO_Z("Electronic Config → Atomic Number", "Advanced", LearningLevel.NEET),
    ELEMENT_TO_BLOCK("Element → Identify Block", "Advanced", LearningLevel.BOARD),
    ELEMENT_TO_GROUP("Element → Identify Group", "Advanced", LearningLevel.FOUNDATION),
    ELEMENT_TO_PERIOD("Element → Identify Period", "Advanced", LearningLevel.FOUNDATION),
    OXIDATION_TO_ELEMENT("Oxidation State → Identify Element", "Advanced", LearningLevel.JEE_MAIN),
    MIXED_ALL("Mixed Multi-Property Mastery", "Mixed", LearningLevel.FOUNDATION)
}

enum class QuizDifficulty(val label: String, val xpPerCorrect: Int) {
    BEGINNER("Beginner", 10),
    EASY("Easy", 15),
    MEDIUM("Medium", 20),
    HARD("Hard", 30),
    JEE_ADVANCED("JEE Advanced", 45)
}

enum class QuestionFormat(val label: String) {
    SINGLE_MCQ("Single Correct MCQ"),
    MULTIPLE_CORRECT("Multiple Correct MCQ"),
    ASSERTION_REASON("Assertion & Reason"),
    STATEMENT_BASED("Statement-Based"),
    MATCH_FOLLOWING("Match the Following"),
    MATRIX_MATCH("Matrix Match"),
    INTEGER_NUMERICAL("Integer / Numerical"),
    ORDER_ARRANGEMENT("Increasing / Decreasing Order"),
    IDENTIFY_INCORRECT("Identify Incorrect Statement"),
    ELECTRONIC_CONFIG("Electronic Configuration"),
    PERIODIC_TREND("Periodic Trend Comparison"),
    CONCEPTUAL_APP("Conceptual Application"),
    SHORT_ANSWER("Short Answer (Board)"),
    DESCRIPTIVE_BOARD("Descriptive Board Question")
}

enum class QuestionSourceType(val badgeLabel: String) {
    ORIGINAL_PRACTICE("Original Practice"),
    NCERT_BASED("NCERT-Based"),
    BOARD_STYLE("Board-Style"),
    VERIFIED_PYQ_STYLE("Verified Concept PYQ")
}

data class QuizQuestion(
    val id: String,
    val prompt: String,
    val subPrompt: String = "",
    val format: QuestionFormat,
    val options: List<String> = emptyList(),
    val correctIndices: Set<Int> = emptySet(), // 1 index for Single MCQ, multiple for Multi-Correct
    val correctNumericAnswer: String = "", // For Integer/Numerical or Short/Descriptive model answer
    val explanation: String,
    val level: LearningLevel,
    val exam: TargetExam,
    val sourceType: QuestionSourceType,
    val topicTag: String,
    val block: ElementBlock? = null,
    val elementZ: Int? = null,
    val difficulty: QuizDifficulty = QuizDifficulty.MEDIUM,
    val comboType: QuizComboType? = null
)

enum class FlashcardStatus(val label: String) {
    UNSEEN("Unseen"),
    KNOWN("Known"),
    NEEDS_REVISION("Needs Revision"),
    DIFFICULT("Difficult")
}

data class BlockRevisionCard(
    val title: String,
    val front: String,
    val back: String,
    val examTip: String
)

data class BlockCurriculum(
    val key: String, // "S", "P", "D", "F", "H_HE"
    val title: String,
    val subtitle: String,
    val blockEnum: ElementBlock?,
    val overviewFoundation: String,
    val overviewBoard: String,
    val overviewCompetitive: String,
    val generalProperties: List<Pair<String, String>>,
    val keyTopics: List<Pair<String, String>>,
    val importantExceptions: List<Pair<String, String>>,
    val importantCompoundsAndReactions: List<Pair<String, String>>,
    val mnemonics: List<Pair<String, String>>,
    val revisionCards: List<BlockRevisionCard>
)

data class PeriodicTrendInfo(
    val id: String,
    val title: String,
    val definition: String,
    val acrossPeriodTrend: String,
    val downGroupTrend: String,
    val periodDirectionUp: Boolean, // true = generally increases left to right
    val groupDirectionUp: Boolean,  // true = generally increases top to bottom
    val samplePeriod2Values: List<Pair<String, Float>>, // Element symbol -> visual numeric value
    val unit: String,
    val keyExceptions: List<Pair<String, String>>,
    val examRelevance: String
)

data class AchievementDefinition(
    val id: String,
    val title: String,
    val description: String,
    val xpReward: Int,
    val badgeIconKey: String
)

data class DatasetValidationReport(
    val totalElements: Int,
    val atomicNumbersValid: Boolean,
    val uniqueSymbolsValid: Boolean,
    val uniqueNamesValid: Boolean,
    val positionsUniqueValid: Boolean,
    val blockClassificationValid: Boolean,
    val exceptionCount: Int,
    val standardWeightCount: Int,
    val massNumberCount: Int,
    val issues: List<String>
) {
    val isCompletelyValid: Boolean
        get() = totalElements == 118 &&
            atomicNumbersValid &&
            uniqueSymbolsValid &&
            uniqueNamesValid &&
            positionsUniqueValid &&
            blockClassificationValid &&
            issues.isEmpty()
}
