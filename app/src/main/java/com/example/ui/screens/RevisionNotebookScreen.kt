package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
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
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.dataset.ElementDatabase
import com.example.data.local.ElementProgressEntity
import com.example.data.local.MistakeEntryEntity
import com.example.data.model.FlashcardStatus
import com.example.ui.components.SectionHeader
import com.example.ui.components.TagPill
import com.example.ui.theme.LocalPeriodicColors

@Composable
fun RevisionNotebookScreen(
    mistakes: List<MistakeEntryEntity>,
    elementProgress: Map<Int, ElementProgressEntity>,
    onAdvanceSpacedRepetition: (String, Boolean) -> Unit,
    onMarkMastered: (String, Boolean) -> Unit,
    onDeleteMistake: (String) -> Unit,
    onOpenElement: (Int) -> Unit,
    onStartSmartRevisionQuiz: () -> Unit,
    modifier: Modifier = Modifier
) {
    val todayEpochDay = remember { System.currentTimeMillis() / 86_400_000L }
    var filterTab by remember { mutableIntStateOf(0) } // 0=Due/Active, 1=All Mistakes, 2=Mastered

    val intervalLabels = listOf("1d", "3d", "7d", "14d", "30d")
    val activeMistakes = mistakes.filter { !it.mastered }
    val dueNowCount = activeMistakes.count { it.nextReviewEpochDay <= todayEpochDay }
    val weakElements = remember(elementProgress) {
        elementProgress.values
            .filter { it.timesWrong > it.timesCorrect || it.flashcardStatus == FlashcardStatus.DIFFICULT.name || it.flashcardStatus == FlashcardStatus.NEEDS_REVISION.name }
            .sortedByDescending { it.timesWrong }
            .take(12)
    }
    val weakTopics = remember(activeMistakes) {
        activeMistakes.groupingBy { it.topicTag }.eachCount().entries.sortedByDescending { it.value }.take(5)
    }

    val displayed = when (filterTab) {
        0 -> activeMistakes
        2 -> mistakes.filter { it.mastered }
        else -> mistakes
    }
    val sem = LocalPeriodicColors.current

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        SectionHeader(
            title = "Smart Revision & Mistake Notebook",
            subtitle = "Spaced repetition intervals: 1d → 3d → 7d → 14d → 30d"
        )

        // Hero Revision Action Banner
        Surface(
            shape = MaterialTheme.shapes.large,
            color = MaterialTheme.colorScheme.primaryContainer,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.5f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    TagPill("Active Mistakes: ${activeMistakes.size}", MaterialTheme.colorScheme.primary)
                    TagPill("Due Today: $dueNowCount", sem.xpGold)
                    TagPill("Weak Elements: ${weakElements.size}", MaterialTheme.colorScheme.error)
                }
                Text(
                    "Wrong quiz answers are automatically captured here and scheduled with adaptive spaced repetition.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
                Button(
                    onClick = onStartSmartRevisionQuiz,
                    modifier = Modifier.fillMaxWidth().testTag("start_smart_revision_btn")
                ) {
                    Icon(Icons.Filled.AutoAwesome, contentDescription = null)
                    Spacer(Modifier.width(8.dp))
                    Text("Launch Personalized Revision Quiz")
                }
            }
        }

        // Weak Elements Strip
        if (weakElements.isNotEmpty()) {
            Text("Weak Elements to Reinforce", style = MaterialTheme.typography.titleMedium)
            Row(
                modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                weakElements.forEach { prog ->
                    val el = ElementDatabase.getByZ(prog.atomicNumber) ?: return@forEach
                    Surface(
                        onClick = { onOpenElement(el.atomicNumber) },
                        shape = MaterialTheme.shapes.medium,
                        color = MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.55f),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.error.copy(alpha = 0.45f))
                    ) {
                        Column(modifier = Modifier.padding(10.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(el.symbol, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                            Text(el.name, style = MaterialTheme.typography.labelSmall)
                            Text("${prog.timesWrong} missed", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.error)
                        }
                    }
                }
            }
        }

        // Weak Concepts Summary
        if (weakTopics.isNotEmpty()) {
            Text("Weak Concepts Tracker", style = MaterialTheme.typography.titleMedium)
            Row(
                modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                weakTopics.forEach { (topic, count) ->
                    TagPill("$topic ($count)", sem.xpGold)
                }
            }
        }

        // Filter Tabs
        SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
            listOf("Needs Review (${activeMistakes.size})", "All (${mistakes.size})", "Mastered (${mistakes.count { it.mastered }})").forEachIndexed { idx, l ->
                SegmentedButton(
                    selected = filterTab == idx,
                    onClick = { filterTab = idx },
                    shape = SegmentedButtonDefaults.itemShape(idx, 3)
                ) { Text(l, maxLines = 1) }
            }
        }

        if (displayed.isEmpty()) {
            Surface(
                shape = MaterialTheme.shapes.large,
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.4f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(Icons.Filled.CheckCircleOutline, contentDescription = null, tint = sem.success, modifier = Modifier.size(44.dp))
                    Text("Mistake Notebook is Clean!", style = MaterialTheme.typography.titleMedium)
                    Text(
                        "Any question you miss in quizzes or exam drills will appear here automatically with 1d / 3d / 7d / 14d / 30d spaced repetition.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        } else {
            displayed.forEach { entry ->
                val stageLabel = intervalLabels.getOrElse(entry.repetitionStage) { "30d" }
                val daysUntil = (entry.nextReviewEpochDay - todayEpochDay).coerceAtLeast(0L)
                Surface(
                    shape = MaterialTheme.shapes.medium,
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, if (entry.mastered) sem.success.copy(alpha = 0.5f) else MaterialTheme.colorScheme.outline.copy(alpha = 0.45f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                TagPill(entry.topicTag, MaterialTheme.colorScheme.primary)
                                TagPill(
                                    if (entry.mastered) "Mastered" else "SR: $stageLabel • ${if (daysUntil == 0L) "Due Now" else "in ${daysUntil}d"}",
                                    if (entry.mastered) sem.success else sem.xpGold
                                )
                            }
                            IconButton(onClick = { onDeleteMistake(entry.questionKey) }) {
                                Icon(Icons.Filled.DeleteOutline, contentDescription = "Delete mistake", modifier = Modifier.size(18.dp))
                            }
                        }
                        Text(entry.prompt, style = MaterialTheme.typography.titleSmall)
                        Text(
                            "Your Answer: ${entry.userAnswer}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.error
                        )
                        Text(
                            "Correct Answer: ${entry.correctAnswer}",
                            style = MaterialTheme.typography.bodySmall,
                            color = sem.success,
                            fontWeight = FontWeight.SemiBold
                        )
                        Text(entry.explanation, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)

                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            if (!entry.mastered) {
                                FilledTonalButton(
                                    onClick = { onAdvanceSpacedRepetition(entry.questionKey, true) },
                                    modifier = Modifier.weight(1f)
                                ) {
                                    Text("Recalled ✓ (Next Interval)")
                                }
                            }
                            OutlinedButton(
                                onClick = { onMarkMastered(entry.questionKey, !entry.mastered) },
                                modifier = Modifier.weight(1f)
                            ) {
                                Text(if (entry.mastered) "Reopen" else "Mark Mastered")
                            }
                        }
                    }
                }
            }
        }
        Spacer(Modifier.height(16.dp))
    }
}
