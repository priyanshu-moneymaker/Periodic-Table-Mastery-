package com.example.data.dataset

import com.example.data.model.ChemicalElement
import com.example.data.model.DatasetValidationReport
import com.example.data.model.ElementBlock
import com.example.data.model.LearningLevel

/**
 * Single verified source of truth for all 118 chemical elements.
 * Combines ElementDatabasePart1 (1..60) and ElementDatabasePart2 (61..118) with lookup indexes,
 * level-adapted explanations, electron shell calculations, and automated scientific validation.
 */
object ElementDatabase {
    val allElements: List<ChemicalElement> by lazy {
        (ElementDatabasePart1.elements + ElementDatabasePart2.elements).sortedBy { it.atomicNumber }
    }

    val byAtomicNumber: Map<Int, ChemicalElement> by lazy {
        allElements.associateBy { it.atomicNumber }
    }

    val bySymbol: Map<String, ChemicalElement> by lazy {
        allElements.associateBy { it.symbol.lowercase() }
    }

    fun getByZ(z: Int): ChemicalElement? = byAtomicNumber[z]

    fun getByBlock(block: ElementBlock): List<ChemicalElement> =
        allElements.filter { it.block == block }

    fun getByPeriod(period: Int): List<ChemicalElement> =
        allElements.filter { it.period == period }

    fun getByGroup(group: Int): List<ChemicalElement> =
        allElements.filter { it.group == group }

    fun getFirst20(): List<ChemicalElement> = allElements.take(20)

    /**
     * Generates a level-adapted educational explanation for any element without distorting scientific facts.
     */
    fun getLevelSpecificExplanation(element: ChemicalElement, level: LearningLevel): String {
        val groupDesc = element.group?.let { "Group $it" } ?: "f-block (${element.category.displayName})"
        return when (level) {
            LearningLevel.FOUNDATION -> buildString {
                append("${element.name} (${element.symbol}) has atomic number ${element.atomicNumber}, meaning every neutral atom has ${element.atomicNumber} protons and ${element.atomicNumber} electrons. ")
                append("It sits in Period ${element.period}, $groupDesc, and is classified as a ${element.category.displayName.lowercase()}. ")
                append("Key physical note: ${element.physicalProperties}")
            }
            LearningLevel.BOARD -> buildString {
                append("Electronic configuration: ${element.electronicConfiguration} (${element.block.code}-block, Period ${element.period}, $groupDesc). ")
                append("Common oxidation states: ${element.oxidationStates}. ")
                if (element.isConfigException) {
                    append("NCERT Exception: ${element.exceptionNote} ")
                }
                append("Chemical behavior: ${element.chemicalProperties}")
            }
            LearningLevel.NEET -> buildString {
                append("NCERT High-Yield (${element.symbol}, Z=${element.atomicNumber}): Config ${element.electronicConfiguration}. ")
                append("Oxidation states: ${element.oxidationStates}. ")
                append("Exam focus: ${element.jeeRelevantFacts} ")
                if (element.exceptionNote.isNotBlank()) append("Watch-out: ${element.exceptionNote}")
            }
            LearningLevel.JEE_MAIN -> buildString {
                append("JEE Main Focus — ${element.name} (${element.symbol}, ${element.block.code}-block): ")
                append("Config ${element.electronicConfiguration}; ")
                element.firstIonizationKjMol?.let { append("IE₁ = $it kJ/mol; ") }
                element.electronegativityPauling?.let { append("EN = $it (Pauling); ") }
                element.atomicRadiusPm?.let { append("Radius ≈ $it pm. ") }
                append(element.jeeRelevantFacts)
            }
            LearningLevel.JEE_ADVANCED -> buildString {
                append("JEE Advanced Analysis — ${element.symbol} (Z=${element.atomicNumber}, ${element.electronicConfiguration}): ")
                append("${element.jeeRelevantFacts} ")
                if (element.keyReactions.isNotBlank()) append("Key Reactions: ${element.keyReactions}. ")
                if (element.exceptionNote.isNotBlank()) append("Deep Exception: ${element.exceptionNote}")
            }
        }
    }

    /**
     * Computes K, L, M, N, O, P, Q shell electron counts for visual Bohr/shell rendering.
     */
    fun getShellDistribution(z: Int): List<Int> {
        val capacities = intArrayOf(2, 8, 18, 32, 32, 18, 8)
        // Standard Aufbau shell totals for accurate Bohr display
        val exact = when (z) {
            in 1..2 -> listOf(z)
            in 3..10 -> listOf(2, z - 2)
            in 11..18 -> listOf(2, 8, z - 10)
            19 -> listOf(2, 8, 8, 1)
            20 -> listOf(2, 8, 8, 2)
            24 -> listOf(2, 8, 13, 1)
            29 -> listOf(2, 8, 18, 1)
            in 21..30 -> listOf(2, 8, z - 12, 2)
            in 31..36 -> listOf(2, 8, 18, z - 28)
            37 -> listOf(2, 8, 18, 8, 1)
            38 -> listOf(2, 8, 18, 8, 2)
            41 -> listOf(2, 8, 18, 12, 1)
            42 -> listOf(2, 8, 18, 13, 1)
            44 -> listOf(2, 8, 18, 15, 1)
            45 -> listOf(2, 8, 18, 16, 1)
            46 -> listOf(2, 8, 18, 18)
            47 -> listOf(2, 8, 18, 18, 1)
            in 39..48 -> listOf(2, 8, 18, z - 30, 2)
            in 49..54 -> listOf(2, 8, 18, 18, z - 46)
            else -> null
        }
        if (exact != null) return exact

        // General Period 6 & 7 shell approximations matching IUPAC totals
        val shells = mutableListOf<Int>()
        var rem = z
        for (i in capacities.indices) {
            if (rem <= 0) break
            val take = if (i == 0) minOf(rem, 2)
            else if (i == 1) minOf(rem, 8)
            else if (i == 2) minOf(rem, 18)
            else if (i == 3 && z >= 71) minOf(rem, 32)
            else if (i == 3 && z in 55..70) {
                val nShell = when {
                    z <= 56 -> 18
                    z == 57 -> 18
                    z == 58 -> 19
                    z <= 63 -> 18 + (z - 57)
                    z == 64 -> 25
                    else -> 18 + (z - 56)
                }
                minOf(rem, nShell)
            } else if (i == 4 && z >= 103) minOf(rem, 32)
            else if (i == 4 && z in 55..86) {
                val oShell = when {
                    z in 55..56 -> 8
                    z == 57 || z == 58 || z == 64 || z == 71 -> 9
                    z in 59..70 -> 8
                    z == 78 -> 17
                    z in 79..86 -> 18
                    else -> minOf(18, rem - 2)
                }
                minOf(rem, maxOf(1, oShell))
            } else if (i == 4 && z in 87..102) {
                val oShell = when {
                    z <= 90 -> 18
                    z == 91 -> 20
                    z == 92 -> 21
                    z == 93 -> 22
                    z == 94 -> 24
                    z == 95 -> 25
                    z == 96 -> 25
                    else -> minOf(32, 18 + (z - 88))
                }
                minOf(rem, oShell)
            } else if (i == 5 && z >= 87) {
                val pShell = when {
                    z in 87..88 -> 8
                    z in 89..93 -> if (z == 90) 10 else 9
                    z in 94..95 -> 8
                    z == 96 -> 9
                    z in 97..103 -> 8
                    z in 104..112 -> minOf(18, 8 + (z - 102))
                    else -> 18
                }
                minOf(rem, pShell)
            } else {
                minOf(rem, capacities[i])
            }
            shells.add(take)
            rem -= take
        }
        if (rem > 0) shells.add(rem)
        return shells
    }

    /**
     * Programmatic scientific integrity audit required by Module 16.
     */
    fun validateDataset(): DatasetValidationReport {
        val issues = mutableListOf<String>()
        val list = allElements

        val atomicNumbersValid = list.map { it.atomicNumber } == (1..118).toList()
        if (!atomicNumbersValid) issues.add("Atomic numbers are not strictly 1..118.")

        val uniqueSymbolsValid = list.map { it.symbol }.toSet().size == 118
        if (!uniqueSymbolsValid) issues.add("Duplicate chemical symbols detected.")

        val uniqueNamesValid = list.map { it.name }.toSet().size == 118
        if (!uniqueNamesValid) issues.add("Duplicate element names detected.")

        val positions = list.map { it.tableRow to it.tableColumn }
        val positionsUniqueValid = positions.toSet().size == 118
        if (!positionsUniqueValid) issues.add("Overlapping periodic table coordinates detected.")

        var blockValid = true
        for (e in list) {
            val expectedBlock = when {
                e.atomicNumber == 2 -> ElementBlock.S
                e.group in 1..2 -> ElementBlock.S
                e.group in 13..18 -> ElementBlock.P
                e.group in 3..12 -> ElementBlock.D
                e.group == null && (e.atomicNumber in 57..71 || e.atomicNumber in 89..103) -> ElementBlock.F
                else -> null
            }
            if (expectedBlock != e.block) {
                blockValid = false
                issues.add("Block mismatch for ${e.symbol} (Z=${e.atomicNumber}).")
            }
            if (e.electronicConfiguration.isBlank()) {
                issues.add("Missing electronic configuration for ${e.symbol}.")
            }
            if (!e.isStandardAtomicWeight && (!e.atomicMassDisplay.startsWith("[") || !e.atomicMassDisplay.endsWith("]"))) {
                issues.add("Non-standard atomic weight for ${e.symbol} missing bracketed mass number.")
            }
        }

        return DatasetValidationReport(
            totalElements = list.size,
            atomicNumbersValid = atomicNumbersValid,
            uniqueSymbolsValid = uniqueSymbolsValid,
            uniqueNamesValid = uniqueNamesValid,
            positionsUniqueValid = positionsUniqueValid,
            blockClassificationValid = blockValid,
            exceptionCount = list.count { it.isConfigException },
            standardWeightCount = list.count { it.isStandardAtomicWeight },
            massNumberCount = list.count { !it.isStandardAtomicWeight },
            issues = issues
        )
    }
}
