package com.example.domain

import com.example.data.dataset.ElementDatabase
import com.example.data.dataset.ExamQuestionBank
import com.example.data.local.MistakeEntryEntity
import com.example.data.model.*
import kotlin.math.abs
import kotlin.random.Random

data class QuizConfig(
    val title: String = "Element Mastery Quiz",
    val level: LearningLevel = LearningLevel.BOARD,
    val exam: TargetExam = TargetExam.JEE_MAIN,
    val blockFilter: ElementBlock? = null,
    val groupFilter: Int? = null,
    val periodFilter: Int? = null,
    val selectedElementZs: Set<Int> = emptySet(),
    val difficulty: QuizDifficulty = QuizDifficulty.MEDIUM,
    val comboType: QuizComboType = QuizComboType.MIXED_ALL,
    val formatFilter: QuestionFormat? = null,
    val questionCount: Int = 10,
    val timedMode: Boolean = false,
    val timeLimitSeconds: Int = 180,
    val includeCuratedExamQuestions: Boolean = false,
    val isDailyChallenge: Boolean = false,
    val isWeeklyChallenge: Boolean = false,
    val isDiagnostic: Boolean = false
)

/**
 * Flexible Element Memorization & Exam Quiz Engine.
 * Supports all 21 element property combinations (12 Basic + 9 Advanced + Mixed) plus curated
 * Board/NEET/JEE Main/JEE Advanced exam formats, with strict scientific precision for atomic masses.
 */
object ElementQuizGenerator {

    fun generateQuiz(config: QuizConfig, seed: Long = System.currentTimeMillis()): List<QuizQuestion> {
        val rng = Random(seed)
        val result = mutableListOf<QuizQuestion>()

        // 1. Add curated exam-format questions if requested or if a non-Single-MCQ format is selected
        if (config.includeCuratedExamQuestions || (config.formatFilter != null && config.formatFilter != QuestionFormat.SINGLE_MCQ)) {
            val matchingCurated = ExamQuestionBank.curatedQuestions.filter { q ->
                val blockOk = config.blockFilter == null || q.block == config.blockFilter
                val formatOk = config.formatFilter == null || q.format == config.formatFilter
                val levelOk = config.includeCuratedExamQuestions && (q.level == config.level || q.exam == config.exam)
                blockOk && formatOk && (config.formatFilter != null || levelOk || config.blockFilter != null)
            }.shuffled(rng)
            result.addAll(matchingCurated.take(config.questionCount))
        }

        if (result.size >= config.questionCount) {
            return result.take(config.questionCount)
        }

        // 2. Filter candidate element pool based on config
        val pool = selectElementPool(config)
        val remaining = config.questionCount - result.size

        val availableCombos: List<QuizComboType> = when (config.comboType) {
            QuizComboType.MIXED_ALL -> {
                if (config.level == LearningLevel.FOUNDATION) {
                    listOf(
                        QuizComboType.Z_TO_NAME,
                        QuizComboType.Z_TO_SYMBOL,
                        QuizComboType.NAME_TO_Z,
                        QuizComboType.NAME_TO_SYMBOL,
                        QuizComboType.SYMBOL_TO_NAME,
                        QuizComboType.SYMBOL_TO_Z,
                        QuizComboType.Z_TO_MASS,
                        QuizComboType.ELEMENT_TO_GROUP,
                        QuizComboType.ELEMENT_TO_PERIOD
                    )
                } else {
                    QuizComboType.entries.filter { it != QuizComboType.MIXED_ALL }
                }
            }
            else -> listOf(config.comboType)
        }

        val shuffledPool = pool.shuffled(rng)
        var attempts = 0
        var idx = 0
        while (result.size < config.questionCount && attempts < remaining * 8) {
            attempts++
            val target = shuffledPool[idx % shuffledPool.size]
            idx++
            val combo = availableCombos[rng.nextInt(availableCombos.size)]
            val generated = buildElementQuestion(
                target = target,
                combo = combo,
                fullPool = if (pool.size >= 6) pool else ElementDatabase.allElements,
                config = config,
                rng = rng,
                seqIndex = result.size
            )
            if (generated != null && result.none { it.prompt == generated.prompt }) {
                result.add(generated)
            }
        }
        return result.take(config.questionCount)
    }

    fun generateDiagnosticQuiz(): List<QuizQuestion> {
        val diagnosticSet = mutableListOf<QuizQuestion>()
        // 2 Foundation, 2 Board, 2 NEET, 2 JEE Main, 2 JEE Advanced
        val byLevel = LearningLevel.entries.flatMap { lvl ->
            ExamQuestionBank.curatedQuestions
                .filter { it.level == lvl && it.format != QuestionFormat.SHORT_ANSWER && it.format != QuestionFormat.DESCRIPTIVE_BOARD }
                .take(2)
        }
        diagnosticSet.addAll(byLevel)
        if (diagnosticSet.size < 10) {
            diagnosticSet.addAll(
                generateQuiz(
                    QuizConfig(
                        title = "Diagnostic Assessment",
                        level = LearningLevel.BOARD,
                        questionCount = 10 - diagnosticSet.size
                    ),
                    seed = 42L
                )
            )
        }
        return diagnosticSet.take(10)
    }

    fun generateRevisionQuizFromMistakes(
        mistakes: List<MistakeEntryEntity>,
        weakElementZs: List<Int>,
        level: LearningLevel,
        exam: TargetExam
    ): List<QuizQuestion> {
        val qs = mutableListOf<QuizQuestion>()
        val activeMistakes = mistakes.filter { !it.mastered }.take(6)
        for ((i, m) in activeMistakes.withIndex()) {
            val matchedCurated = ExamQuestionBank.curatedQuestions.find { it.id == m.questionKey }
            if (matchedCurated != null) {
                qs.add(matchedCurated)
            } else if (m.elementZ != null) {
                val el = ElementDatabase.getByZ(m.elementZ)
                if (el != null) {
                    buildElementQuestion(
                        target = el,
                        combo = QuizComboType.SYMBOL_TO_NAME,
                        fullPool = ElementDatabase.allElements,
                        config = QuizConfig(level = level, exam = exam),
                        rng = Random(System.currentTimeMillis() + i),
                        seqIndex = i
                    )?.let { qs.add(it.copy(id = m.questionKey)) }
                }
            }
        }
        if (qs.size < 8) {
            val extra = generateQuiz(
                QuizConfig(
                    title = "Smart Revision Quiz",
                    level = level,
                    exam = exam,
                    selectedElementZs = weakElementZs.toSet(),
                    questionCount = 8 - qs.size
                )
            )
            qs.addAll(extra)
        }
        return qs.take(8)
    }

    private fun selectElementPool(config: QuizConfig): List<ChemicalElement> {
        if (config.selectedElementZs.isNotEmpty()) {
            val chosen = ElementDatabase.allElements.filter { it.atomicNumber in config.selectedElementZs }
            if (chosen.isNotEmpty()) return chosen
        }
        var pool = ElementDatabase.allElements
        if (config.blockFilter != null) pool = pool.filter { it.block == config.blockFilter }
        if (config.groupFilter != null) pool = pool.filter { it.group == config.groupFilter }
        if (config.periodFilter != null) pool = pool.filter { it.period == config.periodFilter }

        if (config.blockFilter == null && config.groupFilter == null && config.periodFilter == null) {
            pool = when (config.difficulty) {
                QuizDifficulty.BEGINNER -> ElementDatabase.allElements.take(20)
                QuizDifficulty.EASY -> ElementDatabase.allElements.take(36)
                QuizDifficulty.MEDIUM -> ElementDatabase.allElements.take(56)
                QuizDifficulty.HARD -> ElementDatabase.allElements.take(86)
                QuizDifficulty.JEE_ADVANCED -> ElementDatabase.allElements
            }
            if (config.level == LearningLevel.FOUNDATION && config.difficulty == QuizDifficulty.BEGINNER) {
                pool = ElementDatabase.getFirst20()
            }
        }
        return pool.ifEmpty { ElementDatabase.getFirst20() }
    }

    /**
     * Generates a single scientifically unambiguous 4-option question for any of the 20 specific
     * property combinations. Enforces atomic-mass spacing (> 1.8 u) so distractors never collide!
     */
    fun buildElementQuestion(
        target: ChemicalElement,
        combo: QuizComboType,
        fullPool: List<ChemicalElement>,
        config: QuizConfig,
        rng: Random = Random.Default,
        seqIndex: Int = 0
    ): QuizQuestion? {
        val candidates = fullPool.filter { it.atomicNumber != target.atomicNumber }.ifEmpty {
            ElementDatabase.allElements.filter { it.atomicNumber != target.atomicNumber }
        }

        fun pickDistinctDistractors(
            selector: (ChemicalElement) -> String
        ): List<String>? {
            val correctVal = selector(target)
            val chosen = mutableListOf<String>()
            for (c in candidates.shuffled(rng)) {
                val v = selector(c)
                if (v != correctVal && v !in chosen) {
                    chosen.add(v)
                    if (chosen.size == 3) break
                }
            }
            return if (chosen.size == 3) chosen else null
        }

        fun pickMassSafeDistractors(selector: (ChemicalElement) -> String): List<String>? {
            val chosenEls = mutableListOf<ChemicalElement>()
            for (c in candidates.shuffled(rng)) {
                val farFromTarget = abs(c.atomicMassValue - target.atomicMassValue) >= 1.8
                val farFromChosen = chosenEls.all { abs(c.atomicMassValue - it.atomicMassValue) >= 1.8 }
                val distinctDisplay = selector(c) != selector(target) && chosenEls.none { selector(it) == selector(c) }
                if (farFromTarget && farFromChosen && distinctDisplay) {
                    chosenEls.add(c)
                    if (chosenEls.size == 3) break
                }
            }
            return if (chosenEls.size == 3) chosenEls.map(selector) else null
        }

        val prompt: String
        val correctText: String
        val distractors: List<String>
        val explanation: String

        when (combo) {
            QuizComboType.Z_TO_NAME -> {
                prompt = "Which element has atomic number Z = ${target.atomicNumber}?"
                correctText = target.name
                distractors = pickDistinctDistractors { it.name } ?: return null
                explanation = "${target.name} (${target.symbol}) has atomic number ${target.atomicNumber}, Period ${target.period}, ${target.block.code}-block."
            }
            QuizComboType.Z_TO_SYMBOL -> {
                prompt = "What is the chemical symbol of the element with atomic number Z = ${target.atomicNumber}?"
                correctText = target.symbol
                distractors = pickDistinctDistractors { it.symbol } ?: return null
                explanation = "Z = ${target.atomicNumber} corresponds to ${target.name}, symbol ${target.symbol}."
            }
            QuizComboType.Z_TO_MASS -> {
                val label = if (target.isStandardAtomicWeight) "standard atomic weight" else "mass number (longest-lived isotope)"
                prompt = "What is the IUPAC $label of the element with atomic number Z = ${target.atomicNumber} (${target.symbol})?"
                correctText = target.massWithUnit
                distractors = pickMassSafeDistractors { it.massWithUnit } ?: return null
                explanation = "${target.name} (Z=${target.atomicNumber}) has IUPAC mass ${target.massWithUnit}."
            }
            QuizComboType.NAME_TO_Z -> {
                prompt = "What is the atomic number (Z) of ${target.name}?"
                correctText = "${target.atomicNumber}"
                distractors = pickDistinctDistractors { "${it.atomicNumber}" } ?: return null
                explanation = "${target.name} (${target.symbol}) has ${target.atomicNumber} protons (Z = ${target.atomicNumber})."
            }
            QuizComboType.NAME_TO_SYMBOL -> {
                prompt = "Select the correct chemical symbol for ${target.name}:"
                correctText = target.symbol
                distractors = pickDistinctDistractors { it.symbol } ?: return null
                explanation = "The IUPAC symbol for ${target.name} is ${target.symbol} (Z = ${target.atomicNumber})."
            }
            QuizComboType.NAME_TO_MASS -> {
                val label = if (target.isStandardAtomicWeight) "standard atomic weight" else "isotope mass number"
                prompt = "Identify the IUPAC $label of ${target.name}:"
                correctText = target.massWithUnit
                distractors = pickMassSafeDistractors { it.massWithUnit } ?: return null
                explanation = "${target.name} (${target.symbol}) has mass ${target.massWithUnit}."
            }
            QuizComboType.SYMBOL_TO_NAME -> {
                prompt = "Which element is represented by the chemical symbol '${target.symbol}'?"
                correctText = target.name
                distractors = pickDistinctDistractors { it.name } ?: return null
                explanation = "'${target.symbol}' is the symbol of ${target.name} (Z = ${target.atomicNumber})."
            }
            QuizComboType.SYMBOL_TO_Z -> {
                prompt = "What is the atomic number of the element with symbol '${target.symbol}'?"
                correctText = "${target.atomicNumber}"
                distractors = pickDistinctDistractors { "${it.atomicNumber}" } ?: return null
                explanation = "${target.symbol} (${target.name}) has atomic number Z = ${target.atomicNumber}."
            }
            QuizComboType.SYMBOL_TO_MASS -> {
                prompt = "Choose the accurate IUPAC atomic mass / mass number for '${target.symbol}':"
                correctText = target.massWithUnit
                distractors = pickMassSafeDistractors { it.massWithUnit } ?: return null
                explanation = "${target.symbol} (${target.name}) has mass ${target.massWithUnit}."
            }
            QuizComboType.MASS_TO_NAME -> {
                // Only use elements with unambiguously distinct atomic weights (avoiding duplicate [247], [294])
                val massConflicts = ElementDatabase.allElements.count { abs(it.atomicMassValue - target.atomicMassValue) < 0.8 }
                if (massConflicts > 1) return null
                prompt = "Which element has an IUPAC mass of ${target.massWithUnit}?"
                correctText = target.name
                distractors = pickMassSafeDistractors { it.name } ?: return null
                explanation = "${target.massWithUnit} corresponds to ${target.name} (${target.symbol}, Z = ${target.atomicNumber})."
            }
            QuizComboType.MASS_TO_SYMBOL -> {
                val massConflicts = ElementDatabase.allElements.count { abs(it.atomicMassValue - target.atomicMassValue) < 0.8 }
                if (massConflicts > 1) return null
                prompt = "Which element symbol corresponds to an IUPAC mass of ${target.massWithUnit}?"
                correctText = target.symbol
                distractors = pickMassSafeDistractors { it.symbol } ?: return null
                explanation = "${target.symbol} (${target.name}) has IUPAC mass ${target.massWithUnit}."
            }
            QuizComboType.MASS_TO_Z -> {
                val massConflicts = ElementDatabase.allElements.count { abs(it.atomicMassValue - target.atomicMassValue) < 0.8 }
                if (massConflicts > 1) return null
                prompt = "An element has an IUPAC atomic mass of ${target.massWithUnit}. What is its atomic number (Z)?"
                correctText = "${target.atomicNumber}"
                distractors = pickMassSafeDistractors { "${it.atomicNumber}" } ?: return null
                explanation = "${target.name} (Z = ${target.atomicNumber}) has mass ${target.massWithUnit}."
            }
            QuizComboType.CONFIG_TO_NAME -> {
                prompt = "Identify the element with ground-state electronic configuration:\n${target.electronicConfiguration}"
                correctText = target.name
                distractors = pickDistinctDistractors { it.name } ?: return null
                explanation = "${target.electronicConfiguration} has total ${target.atomicNumber} electrons → ${target.name} (${target.symbol}). ${target.exceptionNote}"
            }
            QuizComboType.NAME_TO_CONFIG -> {
                prompt = "Select the verified ground-state electronic configuration of ${target.name} (Z = ${target.atomicNumber}):"
                correctText = target.electronicConfiguration
                distractors = pickDistinctDistractors { it.electronicConfiguration } ?: return null
                explanation = "${target.name} has configuration ${target.electronicConfiguration}. ${target.exceptionNote}"
            }
            QuizComboType.Z_TO_CONFIG -> {
                prompt = "Which ground-state electronic configuration belongs to the element with Z = ${target.atomicNumber}?"
                correctText = target.electronicConfiguration
                distractors = pickDistinctDistractors { it.electronicConfiguration } ?: return null
                explanation = "Z = ${target.atomicNumber} (${target.name}) has configuration ${target.electronicConfiguration}. ${target.exceptionNote}"
            }
            QuizComboType.CONFIG_TO_Z -> {
                prompt = "What is the atomic number (Z) of the element with configuration ${target.electronicConfiguration}?"
                correctText = "${target.atomicNumber}"
                distractors = pickDistinctDistractors { "${it.atomicNumber}" } ?: return null
                explanation = "Summing noble-gas core + valence electrons in ${target.electronicConfiguration} gives Z = ${target.atomicNumber} (${target.name})."
            }
            QuizComboType.ELEMENT_TO_BLOCK -> {
                prompt = "Which block of the periodic table does ${target.name} (${target.symbol}, Z = ${target.atomicNumber}) belong to?"
                correctText = target.block.title
                distractors = ElementBlock.entries.filter { it != target.block }.map { it.title }
                explanation = "${target.name} has configuration ${target.electronicConfiguration}, placing its differentiating electron in the ${target.block.title}."
            }
            QuizComboType.ELEMENT_TO_GROUP -> {
                val g = target.group ?: return null
                prompt = "Which IUPAC group (1–18) does ${target.name} (${target.symbol}, Z = ${target.atomicNumber}) belong to?"
                correctText = "Group $g"
                val otherGroups = (1..18).filter { it != g }.shuffled(rng).take(3).map { "Group $it" }
                distractors = otherGroups
                explanation = "${target.name} (${target.symbol}) lies in Period ${target.period}, Group $g (${target.category.displayName})."
            }
            QuizComboType.ELEMENT_TO_PERIOD -> {
                prompt = "In which Period (1–7) is ${target.name} (${target.symbol}, Z = ${target.atomicNumber}) located?"
                correctText = "Period ${target.period}"
                distractors = (1..7).filter { it != target.period }.shuffled(rng).take(3).map { "Period $it" }
                explanation = "The highest principal quantum number n in ${target.electronicConfiguration} is ${target.period}, so ${target.name} is in Period ${target.period}."
            }
            QuizComboType.OXIDATION_TO_ELEMENT -> {
                val signatureMap = listOf(
                    Triple("+8 (e.g. MO₄)", "Osmium (Os)", 76),
                    Triple("ONLY -1 in all compounds", "Fluorine (F)", 9),
                    Triple("+7 max in 3d series (KMnO₄)", "Manganese (Mn)", 25),
                    Triple("ONLY +3 in 3d series (colorless M³⁺)", "Scandium (Sc)", 21),
                    Triple("+4 in Ce⁴⁺ (noble gas 4f⁰ oxidant)", "Cerium (Ce)", 58),
                    Triple("Dominant +1 in Group 13 (inert pair effect)", "Thallium (Tl)", 81),
                    Triple("Stable +2 over +3 among actinoids (5f¹⁴)", "Nobelium (No)", 102),
                    Triple("+1/+2 with positive E°(M²⁺/M) in 3d", "Copper (Cu)", 29)
                )
                val pick = signatureMap[rng.nextInt(signatureMap.size)]
                prompt = "Which element is classically characterized by oxidation state behavior: ${pick.first}?"
                correctText = pick.second
                distractors = signatureMap.filter { it.second != pick.second }.shuffled(rng).take(3).map { it.second }
                val el = ElementDatabase.getByZ(pick.third)
                explanation = "${pick.second}: ${el?.chemicalProperties ?: pick.first}"
            }
            QuizComboType.MIXED_ALL -> return null
        }

        val allOptions = (distractors + correctText).shuffled(rng)
        val correctIndex = allOptions.indexOf(correctText)

        return QuizQuestion(
            id = "gen_${combo.name}_${target.atomicNumber}_$seqIndex",
            prompt = prompt,
            format = QuestionFormat.SINGLE_MCQ,
            options = allOptions,
            correctIndices = setOf(correctIndex),
            explanation = explanation,
            level = config.level,
            exam = config.exam,
            sourceType = QuestionSourceType.ORIGINAL_PRACTICE,
            topicTag = combo.label,
            block = target.block,
            elementZ = target.atomicNumber,
            difficulty = config.difficulty,
            comboType = combo
        )
    }
}
