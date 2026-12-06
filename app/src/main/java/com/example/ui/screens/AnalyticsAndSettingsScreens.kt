package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.dataset.ElementDatabase
import com.example.data.local.*
import com.example.data.model.ElementBlock
import com.example.data.model.LearningLevel
import com.example.data.model.TargetExam
import com.example.domain.GamificationEngine
import com.example.ui.components.MetricStatCard
import com.example.ui.components.SectionHeader
import com.example.ui.components.TagPill
import com.example.ui.components.blockAccentColor
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.LocalPeriodicColors

@Composable
fun AnalyticsScreen(
    profile: StudentProfileEntity,
    elementProgress: Map<Int, ElementProgressEntity>,
    mistakes: List<MistakeEntryEntity>,
    quizSessions: List<QuizSessionEntity>,
    modifier: Modifier = Modifier
) {
    val sem = LocalPeriodicColors.current
    val rank = GamificationEngine.computeRank(profile.xp)
    val studiedCount = elementProgress.values.count { it.studied }
    val masteredCount = elementProgress.values.count { it.mastered }
    val overallPct = (masteredCount * 100) / 118
    val totalQs = quizSessions.sumOf { it.totalCount }
    val totalCorrect = quizSessions.sumOf { it.correctCount }
    val accuracyPct = if (totalQs > 0) (totalCorrect * 100) / totalQs else 0

    // Weakest & Strongest topics from real session & mistake data
    val weakestTopics = remember(mistakes) {
        mistakes.filter { !it.mastered }.groupingBy { it.topicTag }.eachCount().entries.sortedByDescending { it.value }.take(3)
    }
    val strongestTopics = remember(quizSessions) {
        quizSessions.filter { it.totalCount > 0 && (it.correctCount.toFloat() / it.totalCount) >= 0.75f }
            .groupingBy { it.topicLabel }.eachCount().entries.sortedByDescending { it.value }.take(3)
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        SectionHeader(
            title = "Progress & Analytics",
            subtitle = "Real local telemetry across all 118 elements, blocks & exams"
        )

        // Core KPIs
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            MetricStatCard("Total Elements", "118", "$studiedCount studied • $masteredCount mastered", Icons.Filled.Science, MaterialTheme.colorScheme.primary, Modifier.weight(1f))
            MetricStatCard("Overall Mastery", "$overallPct%", "Rank L${rank.level} • ${profile.xp} XP", Icons.Filled.AutoGraph, sem.xpGold, Modifier.weight(1f))
        }
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            MetricStatCard("Quiz Accuracy", "$accuracyPct%", "${quizSessions.size} quizzes • $totalQs Qs", Icons.Filled.CheckCircle, sem.success, Modifier.weight(1f))
            MetricStatCard("Daily Streak", "${profile.streakDays}d", "Best: ${profile.highestStreak}d • Target: ${profile.dailyTargetQuestions}/d", Icons.Filled.LocalFireDepartment, sem.sBlock, Modifier.weight(1f))
        }

        // Block-wise Mastery Visual Bar Chart
        Surface(
            shape = MaterialTheme.shapes.large,
            color = MaterialTheme.colorScheme.surface,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.45f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text("Block-Wise Mastery Breakdown", style = MaterialTheme.typography.titleMedium)
                ElementBlock.entries.forEach { block ->
                    val els = ElementDatabase.getByBlock(block)
                    val mCount = els.count { elementProgress[it.atomicNumber]?.mastered == true }
                    val sCount = els.count { elementProgress[it.atomicNumber]?.studied == true }
                    val ratio = if (els.isNotEmpty()) mCount.toFloat() / els.size else 0f
                    val color = blockAccentColor(block)
                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("${block.title} (${els.size} elements)", style = MaterialTheme.typography.labelLarge, color = color)
                            Text("$mCount mastered • $sCount studied", style = MaterialTheme.typography.labelSmall, fontFamily = JetBrainsMonoFontFamily)
                        }
                        LinearProgressIndicator(
                            progress = { ratio.coerceIn(0f, 1f) },
                            color = color,
                            modifier = Modifier.fillMaxWidth().height(8.dp)
                        )
                    }
                }
            }
        }

        // 118-Element Visual Mastery Heatmap Canvas
        Surface(
            shape = MaterialTheme.shapes.large,
            color = MaterialTheme.colorScheme.surface,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.45f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("118-Element Mastery Heatmap", style = MaterialTheme.typography.titleMedium)
                Text("Green = Mastered • Cyan = Studied • Slate = Unexplored", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                val primary = MaterialTheme.colorScheme.primary
                val emptyCell = MaterialTheme.colorScheme.surfaceVariant
                Canvas(
                    modifier = Modifier.fillMaxWidth().height(110.dp)
                ) {
                    val cols = 18
                    val rows = 7
                    val gap = 4f
                    val cellW = (size.width - gap * (cols - 1)) / cols
                    val cellH = (size.height - gap * (rows - 1)) / rows
                    for (z in 1..118) {
                        val idx = z - 1
                        val r = idx / cols
                        val c = idx % cols
                        val prog = elementProgress[z]
                        val fill = when {
                            prog?.mastered == true -> sem.success
                            prog?.studied == true -> primary
                            else -> emptyCell
                        }
                        drawRoundRect(
                            color = fill,
                            topLeft = Offset(c * (cellW + gap), r * (cellH + gap)),
                            size = Size(cellW, cellH),
                            cornerRadius = CornerRadius(4f, 4f)
                        )
                    }
                }
            }
        }

        // Exam-Specific Analytics Breakdown
        Surface(
            shape = MaterialTheme.shapes.large,
            color = MaterialTheme.colorScheme.surface,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.45f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text("Exam Track Analytics", style = MaterialTheme.typography.titleMedium)
                val tracks = listOf(
                    "Board Level (CBSE/State)" to listOf("CBSE_BOARD", "STATE_BOARD"),
                    "NEET-UG" to listOf("NEET"),
                    "JEE Main" to listOf("JEE_MAIN"),
                    "JEE Advanced" to listOf("JEE_ADVANCED")
                )
                tracks.forEach { (label, tags) ->
                    val matching = quizSessions.filter { it.examTag in tags }
                    val qSum = matching.sumOf { it.totalCount }
                    val cSum = matching.sumOf { it.correctCount }
                    val acc = if (qSum > 0) (cSum * 100) / qSum else 0
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text(label, style = MaterialTheme.typography.bodyMedium)
                        Text(
                            if (matching.isEmpty()) "No sessions yet" else "${matching.size} runs • $acc% ($cSum/$qSum)",
                            style = MaterialTheme.typography.labelMedium,
                            fontFamily = JetBrainsMonoFontFamily,
                            color = if (matching.isEmpty()) MaterialTheme.colorScheme.onSurfaceVariant else sem.success
                        )
                    }
                }
            }
        }

        // Weakest vs Strongest Topics
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            Surface(
                shape = MaterialTheme.shapes.medium,
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.4f)),
                modifier = Modifier.weight(1f)
            ) {
                Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text("Weakest Topics", style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.error)
                    if (weakestTopics.isEmpty()) {
                        Text("No weak topics logged yet!", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    } else {
                        weakestTopics.forEach { (topic, cnt) ->
                            Text("• $topic ($cnt)", style = MaterialTheme.typography.bodySmall)
                        }
                    }
                }
            }
            Surface(
                shape = MaterialTheme.shapes.medium,
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.4f)),
                modifier = Modifier.weight(1f)
            ) {
                Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text("Strongest Topics", style = MaterialTheme.typography.titleSmall, color = sem.success)
                    if (strongestTopics.isEmpty()) {
                        Text("Complete quizzes to detect strengths", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    } else {
                        strongestTopics.forEach { (topic, cnt) ->
                            Text("• $topic ($cnt×)", style = MaterialTheme.typography.bodySmall)
                        }
                    }
                }
            }
        }
        Spacer(Modifier.height(16.dp))
    }
}

@Composable
fun SettingsScreen(
    profile: StudentProfileEntity,
    onToggleDarkMode: (Boolean) -> Unit,
    onSaveProfile: (String, String, TargetExam, LearningLevel, String, Int) -> Unit,
    onExportJson: ((String) -> Unit) -> Unit,
    onImportJson: (String) -> Unit,
    onResetProgress: () -> Unit,
    modifier: Modifier = Modifier
) {
    val clipboardManager = LocalClipboardManager.current
    var name by remember(profile.studentName) { mutableStateOf(profile.studentName) }
    var currentClass by remember(profile.currentClass) { mutableStateOf(profile.currentClass) }
    var targetExam by remember(profile.targetExam) {
        mutableStateOf(TargetExam.entries.firstOrNull { it.name == profile.targetExam } ?: TargetExam.JEE_MAIN)
    }
    var learningLevel by remember(profile.learningLevel) {
        mutableStateOf(LearningLevel.entries.firstOrNull { it.name == profile.learningLevel } ?: LearningLevel.BOARD)
    }
    var boardCurriculum by remember(profile.boardCurriculum) { mutableStateOf(profile.boardCurriculum) }
    var dailyTarget by remember(profile.dailyTargetQuestions) { mutableFloatStateOf(profile.dailyTargetQuestions.toFloat()) }

    var exportedJson by remember { mutableStateOf<String?>(null) }
    var showImportDialog by remember { mutableStateOf(false) }
    var importText by remember { mutableStateOf("") }
    var showResetConfirm by remember { mutableStateOf(false) }

    val validationReport = remember { ElementDatabase.validateDataset() }
    val sem = LocalPeriodicColors.current

    if (showImportDialog) {
        AlertDialog(
            onDismissRequest = { showImportDialog = false },
            title = { Text("Import Progress JSON Backup") },
            text = {
                OutlinedTextField(
                    value = importText,
                    onValueChange = { importText = it },
                    label = { Text("Paste exported JSON here") },
                    minLines = 5,
                    maxLines = 8,
                    modifier = Modifier.fillMaxWidth()
                )
            },
            confirmButton = {
                Button(onClick = {
                    onImportJson(importText)
                    showImportDialog = false
                    importText = ""
                }) { Text("Restore Backup") }
            },
            dismissButton = {
                TextButton(onClick = { showImportDialog = false }) { Text("Cancel") }
            }
        )
    }

    if (showResetConfirm) {
        AlertDialog(
            onDismissRequest = { showResetConfirm = false },
            title = { Text("Reset All Local Progress?") },
            text = { Text("This clears your XP, streaks, mastered elements, mistake notebook, and quiz history from this device. Export a JSON backup first if you want to keep a copy.") },
            confirmButton = {
                Button(
                    onClick = {
                        onResetProgress()
                        showResetConfirm = false
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error)
                ) { Text("Reset Everything") }
            },
            dismissButton = {
                TextButton(onClick = { showResetConfirm = false }) { Text("Cancel") }
            }
        )
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        SectionHeader(
            title = "Settings & Offline Data",
            subtitle = "100% offline Room storage • Export, import & scientific validation"
        )

        // Appearance Toggle
        Surface(
            shape = MaterialTheme.shapes.large,
            color = MaterialTheme.colorScheme.surface,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.45f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier.padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text("Dark Mode (Observatory Theme)", style = MaterialTheme.typography.titleMedium)
                    Text("Switch between Dark Observatory & Light Alabaster", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                Switch(
                    checked = profile.darkMode,
                    onCheckedChange = onToggleDarkMode,
                    modifier = Modifier.testTag("dark_mode_switch")
                )
            }
        }

        // Student Profile Editor
        Surface(
            shape = MaterialTheme.shapes.large,
            color = MaterialTheme.colorScheme.surface,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.45f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text("Student Profile & Target", style = MaterialTheme.typography.titleMedium)
                OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Student Name") }, singleLine = true, modifier = Modifier.fillMaxWidth())

                Text("Learning Level", style = MaterialTheme.typography.labelMedium)
                Row(modifier = Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    LearningLevel.entries.forEach { lvl ->
                        FilterChip(selected = learningLevel == lvl, onClick = { learningLevel = lvl }, label = { Text(lvl.shortTitle) })
                    }
                }

                Text("Target Exam", style = MaterialTheme.typography.labelMedium)
                Row(modifier = Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    TargetExam.entries.forEach { ex ->
                        FilterChip(selected = targetExam == ex, onClick = { targetExam = ex }, label = { Text(ex.label) })
                    }
                }

                Text("Daily Target: ${dailyTarget.toInt()} Questions / Day", style = MaterialTheme.typography.labelLarge)
                Slider(value = dailyTarget, onValueChange = { dailyTarget = it }, valueRange = 5f..60f, steps = 10)

                Button(
                    onClick = { onSaveProfile(name, currentClass, targetExam, learningLevel, boardCurriculum, dailyTarget.toInt()) },
                    modifier = Modifier.fillMaxWidth().testTag("save_profile_btn")
                ) { Text("Save Profile Changes") }
            }
        }

        // Offline Backup: Export, Import, Reset
        Surface(
            shape = MaterialTheme.shapes.large,
            color = MaterialTheme.colorScheme.surface,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.45f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text("Offline Storage & Backup", style = MaterialTheme.typography.titleMedium)
                Text(
                    "All progress, XP, streaks, flashcards, and mistake notebook items persist locally without requiring API keys or internet access.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    FilledTonalButton(
                        onClick = {
                            onExportJson { json ->
                                exportedJson = json
                                clipboardManager.setText(AnnotatedString(json))
                            }
                        },
                        modifier = Modifier.weight(1f).testTag("export_data_btn")
                    ) {
                        Icon(Icons.Filled.Upload, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(4.dp))
                        Text("Export JSON")
                    }
                    FilledTonalButton(
                        onClick = { showImportDialog = true },
                        modifier = Modifier.weight(1f).testTag("import_data_btn")
                    ) {
                        Icon(Icons.Filled.Download, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(4.dp))
                        Text("Import JSON")
                    }
                }

                exportedJson?.let { json ->
                    Surface(
                        shape = MaterialTheme.shapes.small,
                        color = MaterialTheme.colorScheme.surfaceVariant,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text("Backup copied to clipboard (${json.length} chars):", style = MaterialTheme.typography.labelMedium, color = sem.success)
                            Text(json.take(260) + if (json.length > 260) "..." else "", style = MaterialTheme.typography.labelSmall, fontFamily = JetBrainsMonoFontFamily)
                        }
                    }
                }

                OutlinedButton(
                    onClick = { showResetConfirm = true },
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = MaterialTheme.colorScheme.error),
                    modifier = Modifier.fillMaxWidth().testTag("reset_progress_btn")
                ) {
                    Icon(Icons.Filled.DeleteForever, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(6.dp))
                    Text("Reset All Progress")
                }
            }
        }

        // Module 16: Live Scientific Accuracy & 118-Element Validation Inspector
        Surface(
            shape = MaterialTheme.shapes.large,
            color = sem.successContainer.copy(alpha = 0.45f),
            border = BorderStroke(1.dp, sem.success.copy(alpha = 0.55f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Filled.Verified, contentDescription = null, tint = sem.success)
                    Text("IUPAC Scientific Dataset Audit", style = MaterialTheme.typography.titleMedium)
                }
                Text("Elements Verified: ${validationReport.totalElements}/118 (Z = 1..118)", style = MaterialTheme.typography.bodySmall, fontFamily = JetBrainsMonoFontFamily)
                Text("Standard Atomic Weights: ${validationReport.standardWeightCount} • Bracketed Isotope Mass Numbers: ${validationReport.massNumberCount}", style = MaterialTheme.typography.bodySmall)
                Text("Aufbau Configuration Exceptions Documented: ${validationReport.exceptionCount}", style = MaterialTheme.typography.bodySmall)
                TagPill(
                    if (validationReport.isCompletelyValid) "PASS • 0 Integrity Issues" else "${validationReport.issues.size} Issues",
                    if (validationReport.isCompletelyValid) sem.success else MaterialTheme.colorScheme.error
                )
            }
        }
        Spacer(Modifier.height(16.dp))
    }
}
