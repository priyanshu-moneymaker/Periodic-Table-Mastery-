package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.TrendingDown
import androidx.compose.material.icons.automirrored.filled.TrendingUp
import androidx.compose.material.icons.filled.CompareArrows
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.dataset.ElementDatabase
import com.example.data.dataset.PeriodicTrendsData
import com.example.data.model.LearningLevel
import com.example.data.model.PeriodicTrendInfo
import com.example.data.model.QuizComboType
import com.example.data.model.QuizDifficulty
import com.example.domain.QuizConfig
import com.example.ui.components.LevelQuickSwitcherRow
import com.example.ui.components.SectionHeader
import com.example.ui.components.TagPill
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.LocalPeriodicColors

@Composable
fun LearnAndTrendsScreen(
    currentLevel: LearningLevel,
    onSwitchLevel: (LearningLevel) -> Unit,
    onOpenElement: (Int) -> Unit,
    onOpenCompare: (List<Int>) -> Unit,
    onStartLevelQuiz: (QuizConfig) -> Unit,
    modifier: Modifier = Modifier
) {
    var activeTab by remember { mutableIntStateOf(0) } // 0 = 5-Level Path, 1 = Periodic Trends
    var selectedTrendId by remember { mutableStateOf(PeriodicTrendsData.allTrends.first().id) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        SectionHeader(
            title = "Chemistry Learning Hub",
            subtitle = "Structured 5-level syllabus & interactive periodic trends"
        )

        SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
            SegmentedButton(
                selected = activeTab == 0,
                onClick = { activeTab = 0 },
                shape = SegmentedButtonDefaults.itemShape(0, 2),
                modifier = Modifier.testTag("learn_tab_syllabus")
            ) { Text("5-Level Syllabus") }
            SegmentedButton(
                selected = activeTab == 1,
                onClick = { activeTab = 1 },
                shape = SegmentedButtonDefaults.itemShape(1, 2),
                modifier = Modifier.testTag("learn_tab_trends")
            ) { Text("9 Periodic Trends") }
        }

        if (activeTab == 0) {
            LevelQuickSwitcherRow(
                currentLevel = currentLevel,
                onSelectLevel = onSwitchLevel
            )

            // Selected Level Curriculum Card
            Surface(
                shape = MaterialTheme.shapes.large,
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.5f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        TagPill("Level ${currentLevel.levelNumber}", MaterialTheme.colorScheme.primary)
                        Text(
                            currentLevel.targetAudience,
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Text(currentLevel.title, style = MaterialTheme.typography.headlineSmall)
                    Text(
                        currentLevel.description,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    val topics = getLevelTopics(currentLevel)
                    topics.forEachIndexed { idx, (topicTitle, detail) ->
                        Surface(
                            shape = MaterialTheme.shapes.small,
                            color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Text(
                                    "${idx + 1}. $topicTitle",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                Text(detail, style = MaterialTheme.typography.bodySmall)
                            }
                        }
                    }

                    Button(
                        onClick = {
                            onStartLevelQuiz(
                                QuizConfig(
                                    title = "${currentLevel.shortTitle} Practice",
                                    level = currentLevel,
                                    difficulty = when (currentLevel) {
                                        LearningLevel.FOUNDATION -> QuizDifficulty.BEGINNER
                                        LearningLevel.BOARD -> QuizDifficulty.MEDIUM
                                        LearningLevel.NEET, LearningLevel.JEE_MAIN -> QuizDifficulty.HARD
                                        LearningLevel.JEE_ADVANCED -> QuizDifficulty.JEE_ADVANCED
                                    },
                                    questionCount = 8,
                                    comboType = QuizComboType.MIXED_ALL,
                                    includeCuratedExamQuestions = true
                                )
                            )
                        },
                        modifier = Modifier.fillMaxWidth().testTag("start_level_practice_btn")
                    ) {
                        Icon(Icons.Filled.PlayArrow, contentDescription = null)
                        Spacer(Modifier.width(6.dp))
                        Text("Practice ${currentLevel.shortTitle} Questions")
                    }
                }
            }

            // First 20 Elements Quick Strip for Beginners + Key Exception Elements for Advanced
            val spotlightTitle = if (currentLevel == LearningLevel.FOUNDATION) {
                "First 20 Elements Quick Explorer"
            } else {
                "Must-Know Electronic Exception Elements"
            }
            val spotlightElements = remember(currentLevel) {
                if (currentLevel == LearningLevel.FOUNDATION) ElementDatabase.getFirst20()
                else ElementDatabase.allElements.filter { it.isConfigException }
            }
            SectionHeader(title = spotlightTitle, subtitle = "Tap any element to open its verified datasheet")
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                spotlightElements.forEach { el ->
                    Surface(
                        onClick = { onOpenElement(el.atomicNumber) },
                        shape = MaterialTheme.shapes.medium,
                        color = el.category.color.copy(alpha = 0.14f),
                        border = BorderStroke(1.dp, el.category.color.copy(alpha = 0.5f)),
                        modifier = Modifier.width(104.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(10.dp),
                            verticalArrangement = Arrangement.spacedBy(2.dp)
                        ) {
                            Text(
                                "Z=${el.atomicNumber}",
                                style = MaterialTheme.typography.labelSmall,
                                color = el.category.color
                            )
                            Text(
                                el.symbol,
                                style = MaterialTheme.typography.headlineSmall,
                                color = el.category.color
                            )
                            Text(el.name, style = MaterialTheme.typography.labelMedium, maxLines = 1)
                        }
                    }
                }
            }
        } else {
            // INTERACTIVE PERIODIC TRENDS EXPLORER (All 9 Trends)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                PeriodicTrendsData.allTrends.forEach { trend ->
                    FilterChip(
                        selected = trend.id == selectedTrendId,
                        onClick = { selectedTrendId = trend.id },
                        label = { Text(trend.title) },
                        modifier = Modifier.testTag("trend_chip_${trend.id}")
                    )
                }
            }

            val trend = PeriodicTrendsData.allTrends.first { it.id == selectedTrendId }
            TrendDetailCard(
                trend = trend,
                onCompareClassicPair = {
                    val pair = when (trend.id) {
                        "atomic_radius" -> listOf(13, 31, 40, 72) // Al, Ga, Zr, Hf
                        "ionisation_enthalpy" -> listOf(4, 5, 7, 8) // Be, B, N, O
                        "electron_gain_enthalpy" -> listOf(9, 17, 8, 16) // F, Cl, O, S
                        else -> listOf(3, 6, 9, 11)
                    }
                    onOpenCompare(pair)
                }
            )
        }
        Spacer(Modifier.height(16.dp))
    }
}

@Composable
private fun TrendDetailCard(
    trend: PeriodicTrendInfo,
    onCompareClassicPair: () -> Unit
) {
    val sem = LocalPeriodicColors.current
    Surface(
        shape = MaterialTheme.shapes.large,
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.45f)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(trend.title, style = MaterialTheme.typography.headlineSmall, modifier = Modifier.weight(1f))
                TagPill(trend.unit, MaterialTheme.colorScheme.primary)
            }
            Text(trend.definition, style = MaterialTheme.typography.bodyMedium)

            // Period 2 / Sample Quantitative Visual Bar Chart
            Text(
                text = "Period-2 / Reference Profile (${trend.unit})",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.primary
            )
            TrendBarChartCanvas(values = trend.samplePeriod2Values)

            // Across Period & Down Group
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                TrendDirectionBox(
                    heading = "Across Period (→)",
                    body = trend.acrossPeriodTrend,
                    isUp = trend.periodDirectionUp,
                    modifier = Modifier.weight(1f)
                )
                TrendDirectionBox(
                    heading = "Down Group (↓)",
                    body = trend.downGroupTrend,
                    isUp = trend.groupDirectionUp,
                    modifier = Modifier.weight(1f)
                )
            }

            // Key Exceptions
            Text("Important Exceptions & Reasons", style = MaterialTheme.typography.titleMedium)
            trend.keyExceptions.forEach { (exTitle, exReason) ->
                Surface(
                    shape = MaterialTheme.shapes.small,
                    color = sem.xpGoldContainer.copy(alpha = 0.65f),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(10.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            Icons.Filled.Lightbulb,
                            contentDescription = null,
                            tint = sem.xpGold,
                            modifier = Modifier.size(18.dp)
                        )
                        Column {
                            Text(exTitle, style = MaterialTheme.typography.titleSmall)
                            Text(exReason, style = MaterialTheme.typography.bodySmall)
                        }
                    }
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    trend.examRelevance,
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.weight(1f)
                )
                FilledTonalButton(onClick = onCompareClassicPair) {
                    Icon(Icons.Filled.CompareArrows, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(4.dp))
                    Text("Compare Pair")
                }
            }
        }
    }
}

@Composable
private fun TrendDirectionBox(
    heading: String,
    body: String,
    isUp: Boolean,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = MaterialTheme.shapes.medium,
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f)
    ) {
        Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                Icon(
                    imageVector = if (isUp) Icons.AutoMirrored.Filled.TrendingUp else Icons.AutoMirrored.Filled.TrendingDown,
                    contentDescription = null,
                    tint = if (isUp) LocalPeriodicColors.current.success else MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(16.dp)
                )
                Text(heading, style = MaterialTheme.typography.labelLarge)
            }
            Text(body, style = MaterialTheme.typography.bodySmall)
        }
    }
}

@Composable
private fun TrendBarChartCanvas(values: List<Pair<String, Float>>) {
    val primary = MaterialTheme.colorScheme.primary
    val accent = LocalPeriodicColors.current.xpGold
    val maxAbs = (values.maxOfOrNull { kotlin.math.abs(it.second) } ?: 1f).coerceAtLeast(1f)

    Column(modifier = Modifier.fillMaxWidth()) {
        Canvas(
            modifier = Modifier
                .fillMaxWidth()
                .height(110.dp)
                .padding(horizontal = 4.dp)
        ) {
            val count = values.size.coerceAtLeast(1)
            val slotW = size.width / count
            val barW = (slotW * 0.56f).coerceAtLeast(12f)
            val baseY = size.height - 8f

            values.forEachIndexed { idx, (_, rawVal) ->
                val normalized = (kotlin.math.abs(rawVal) / maxAbs).coerceIn(0.08f, 1f)
                val barH = normalized * (size.height - 20f)
                val x = idx * slotW + (slotW - barW) / 2f
                drawRoundRect(
                    color = if (rawVal < 0f) accent else primary,
                    topLeft = Offset(x, baseY - barH),
                    size = Size(barW, barH),
                    cornerRadius = CornerRadius(8f, 8f)
                )
            }
        }
        Row(modifier = Modifier.fillMaxWidth()) {
            values.forEach { (label, v) ->
                Column(
                    modifier = Modifier.weight(1f),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(label, style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold)
                    Text(
                        if (v % 1f == 0f) "${v.toInt()}" else "%.1f".format(v),
                        style = MaterialTheme.typography.labelSmall,
                        fontFamily = JetBrainsMonoFontFamily,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}

private fun getLevelTopics(level: LearningLevel): List<Pair<String, String>> = when (level) {
    LearningLevel.FOUNDATION -> listOf(
        "Modern Periodic Law & Table Layout" to "7 horizontal periods and 18 vertical groups arranged by increasing atomic number Z.",
        "First 20 Elements (H to Ca)" to "Master symbols, atomic numbers 1–20, K/L/M/N shell distribution (2, 8, 8, 2), and basic valency.",
        "Metals, Non-Metals & Metalloids" to "Left/center metals, right non-metals, and the zig-zag metalloid staircase (B, Si, Ge, As, Sb, Te).",
        "Introductory Periodic Trends" to "Atomic size decreases across a period & increases down a group; metallic character increases down a group."
    )
    LearningLevel.BOARD -> listOf(
        "NCERT Classification & Z > 100 Naming" to "Systematic IUPAC temporary roots (nil, un, bi, tri...) and modern official names up to Oganesson (Z=118).",
        "Aufbau, Hund & Pauli Configurations" to "s, p, d, f block identification plus Cr (3d⁵4s¹) and Cu (3d¹⁰4s¹) board exceptions.",
        "Periodic Properties & Isoelectronic Series" to "Atomic/ionic radii, IE₁, ΔegH, electronegativity, valency, and diagonal relationships.",
        "Board Short & Descriptive Rubric" to "Practice 2-mark & 3-mark CBSE/State Board descriptive justifications with marking schemes."
    )
    LearningLevel.NEET -> listOf(
        "NCERT Line-by-Line High-Yield Exceptions" to "IE₁(Be>B, N>O), ΔegH(Cl>F, S>O), r(Ga<Al), K density < Na, Solvay KHCO₃ solubility.",
        "Assertion-Reason & Statement Drills" to "Master NCERT causality traps with authentic +4 / -1 NEET scoring.",
        "s, p, d, f Block NCERT Tables" to "Flame colors, oxyacid structures, interhalogens, KMnO₄/K₂Cr₂O₇ media, and lanthanoid hydroxides."
    )
    LearningLevel.JEE_MAIN -> listOf(
        "Quantitative Trends & Anomalies" to "Group 13 IE₁ (B > Tl > Ga > Al > In), IE₁(Pb > Sn), W (5d⁴6s²) vs Cr/Mo.",
        "Magnetic Moments & Coordination Basics" to "Spin-only μ = √(n(n+2)) BM, LMCT colors of MnO₄⁻/Cr₂O₇²⁻, and d-block electrode potentials.",
        "Timed Numerical & Comparison Drills" to "Speed accuracy under +4 / -1 MCQ & integer numerical patterns."
    )
    LearningLevel.JEE_ADVANCED -> listOf(
        "Multi-Concept & Partial Marking Mastery" to "Multiple-correct (+4/+3/+2/+1/-2) integrating periodic trends, VSEPR, redox, and Fajans' rules.",
        "Matrix Match & Integer Counting" to "Amphoteric oxide counting, lone-pair geometry matching (XeF₄, XeOF₄, ClF₃, I₃⁻), and 5d¹ lanthanoid counts.",
        "Deep Relativistic & f-Block Anomalies" to "Th (6d²7s²), Lr (7p¹), Pd (4d¹⁰5s⁰), No²⁺ stability, and Eu/Yb metallic radius peaks."
    )
}
