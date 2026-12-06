package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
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
import com.example.data.dataset.BlockCurriculumData
import com.example.data.dataset.ElementDatabase
import com.example.data.dataset.ExamQuestionBank
import com.example.data.local.ElementProgressEntity
import com.example.data.local.QuizSessionEntity
import com.example.data.model.*
import com.example.domain.QuizConfig
import com.example.ui.components.SectionHeader
import com.example.ui.components.TagPill
import com.example.ui.components.blockAccentColor
import com.example.ui.theme.LocalPeriodicColors

@Composable
fun BlockLearningScreen(
    currentLevel: LearningLevel,
    elementProgress: Map<Int, ElementProgressEntity>,
    quizSessions: List<QuizSessionEntity>,
    completedSections: Set<String>,
    onSelectElement: (Int) -> Unit,
    onMarkSectionCompleted: (String, String) -> Unit,
    onStartQuiz: (QuizConfig) -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedBlockKey by remember { mutableStateOf("S") }
    var selectedSubTab by remember { mutableIntStateOf(0) } // 0=Theory, 1=Properties, 2=Exceptions, 3=Elements, 4=Revision Cards, 5=Practice & Report

    val module = BlockCurriculumData.getModule(selectedBlockKey)
    val accent = module.blockEnum?.let { blockAccentColor(it) } ?: MaterialTheme.colorScheme.primary
    val blockElements = remember(selectedBlockKey) {
        when (selectedBlockKey) {
            "S" -> ElementDatabase.getByBlock(ElementBlock.S)
            "P" -> ElementDatabase.getByBlock(ElementBlock.P)
            "D" -> ElementDatabase.getByBlock(ElementBlock.D)
            "F" -> ElementDatabase.getByBlock(ElementBlock.F)
            else -> listOfNotNull(ElementDatabase.getByZ(1), ElementDatabase.getByZ(2))
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        SectionHeader(
            title = "Block-Wise Mastery",
            subtitle = "s, p, d, f Blocks + Hydrogen & Helium special study"
        )

        // Block Selector Pills
        Row(
            modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            BlockCurriculumData.allModules.forEach { mod ->
                FilterChip(
                    selected = mod.key == selectedBlockKey,
                    onClick = { selectedBlockKey = mod.key },
                    label = { Text(if (mod.key == "H_HE") "H & He Special" else "${mod.key.lowercase()}-Block") },
                    modifier = Modifier.testTag("block_tab_${mod.key}")
                )
            }
        }

        // Block Banner Card
        Surface(
            shape = MaterialTheme.shapes.large,
            color = accent.copy(alpha = 0.14f),
            border = BorderStroke(1.5.dp, accent.copy(alpha = 0.55f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(module.title, style = MaterialTheme.typography.headlineSmall, color = accent)
                Text(module.subtitle, style = MaterialTheme.typography.bodySmall)
                val studied = blockElements.count { elementProgress[it.atomicNumber]?.studied == true }
                val mastered = blockElements.count { elementProgress[it.atomicNumber]?.mastered == true }
                Text(
                    "${blockElements.size} Elements • $studied Studied • $mastered Mastered",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        // Sub-section Tabs covering all 9 mandated features per block
        val subTabs = listOf("Theory", "Properties", "Exceptions", "Elements", "Cards & Tricks", "Practice & Report")
        Row(
            modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            subTabs.forEachIndexed { idx, label ->
                FilterChip(
                    selected = selectedSubTab == idx,
                    onClick = { selectedSubTab = idx },
                    label = { Text(label) }
                )
            }
        }

        when (selectedSubTab) {
            0 -> {
                // Multi-level Theory + Key Topics + Mark Read
                var theoryTier by remember(currentLevel) {
                    mutableIntStateOf(
                        when (currentLevel) {
                            LearningLevel.FOUNDATION -> 0
                            LearningLevel.BOARD -> 1
                            else -> 2
                        }
                    )
                }
                SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
                    listOf("Class 9–10", "Board NCERT", "NEET / JEE").forEachIndexed { idx, l ->
                        SegmentedButton(
                            selected = theoryTier == idx,
                            onClick = { theoryTier = idx },
                            shape = SegmentedButtonDefaults.itemShape(idx, 3)
                        ) { Text(l) }
                    }
                }
                BlockInfoCard(
                    title = "Core Theory",
                    body = when (theoryTier) {
                        0 -> module.overviewFoundation
                        1 -> module.overviewBoard
                        else -> module.overviewCompetitive
                    }
                )
                module.keyTopics.forEach { (k, v) -> BlockInfoCard(k, v) }
                module.importantCompoundsAndReactions.forEach { (k, v) -> BlockInfoCard("Compound / Reaction: $k", v) }

                val secId = "${module.key}_THEORY"
                val done = secId in completedSections
                Button(
                    onClick = { onMarkSectionCompleted(secId, module.key) },
                    enabled = !done,
                    modifier = Modifier.fillMaxWidth().testTag("complete_block_theory_btn")
                ) {
                    Icon(if (done) Icons.Filled.CheckCircle else Icons.Filled.MenuBook, contentDescription = null)
                    Spacer(Modifier.width(6.dp))
                    Text(if (done) "Theory Completed (+25 XP Awarded)" else "Mark ${module.title} Theory Complete (+25 XP)")
                }
            }
            1 -> {
                module.generalProperties.forEach { (prop, desc) -> BlockInfoCard(prop, desc) }
            }
            2 -> {
                module.importantExceptions.forEach { (ex, reason) ->
                    Surface(
                        shape = MaterialTheme.shapes.medium,
                        color = LocalPeriodicColors.current.xpGoldContainer.copy(alpha = 0.5f),
                        border = BorderStroke(1.dp, LocalPeriodicColors.current.xpGold.copy(alpha = 0.5f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text("⚡ $ex", style = MaterialTheme.typography.titleSmall, color = LocalPeriodicColors.current.xpGold)
                            Text(reason, style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                }
            }
            3 -> {
                // Element-wise quick grid
                Text("Tap any element for its full IUPAC profile", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                blockElements.chunked(3).forEach { rowEls ->
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        rowEls.forEach { el ->
                            val isMastered = elementProgress[el.atomicNumber]?.mastered == true
                            Surface(
                                onClick = { onSelectElement(el.atomicNumber) },
                                shape = MaterialTheme.shapes.medium,
                                color = MaterialTheme.colorScheme.surface,
                                border = BorderStroke(1.dp, if (isMastered) LocalPeriodicColors.current.success else accent.copy(alpha = 0.45f)),
                                modifier = Modifier.weight(1f)
                            ) {
                                Column(modifier = Modifier.padding(10.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                                    Text("${el.atomicNumber}", style = MaterialTheme.typography.labelSmall)
                                    Text(el.symbol, style = MaterialTheme.typography.titleLarge, color = accent, fontWeight = FontWeight.Bold)
                                    Text(el.name, style = MaterialTheme.typography.labelSmall, maxLines = 1)
                                }
                            }
                        }
                        repeat(3 - rowEls.size) { Spacer(Modifier.weight(1f)) }
                    }
                }
            }
            4 -> {
                // Revision Cards (flip on tap) + Mnemonics
                Text("Memory Mnemonics", style = MaterialTheme.typography.titleMedium)
                module.mnemonics.forEach { (grp, phrase) -> BlockInfoCard(grp, phrase) }
                Text("Tap Revision Cards to Reveal Answer", style = MaterialTheme.typography.titleMedium)
                module.revisionCards.forEach { card ->
                    var flipped by remember(card.title) { mutableStateOf(false) }
                    Surface(
                        shape = MaterialTheme.shapes.medium,
                        color = if (flipped) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.dp, accent.copy(alpha = 0.55f)),
                        modifier = Modifier.fillMaxWidth().clickable { flipped = !flipped }
                    ) {
                        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                TagPill(card.title, accent)
                                Text(if (flipped) "Answer" else "Tap to Flip", style = MaterialTheme.typography.labelSmall)
                            }
                            Text(if (flipped) card.back else card.front, style = MaterialTheme.typography.titleMedium)
                            if (flipped) {
                                Text("Exam Tip: ${card.examTip}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onPrimaryContainer)
                            }
                        }
                    }
                }
            }
            5 -> {
                // Conceptual Questions, Quiz Practice, JEE-Level Practice & Block Performance Report
                val blockSessions = quizSessions.filter { it.blockCode.equals(module.key, ignoreCase = true) }
                val totalAttempted = blockSessions.sumOf { it.totalCount }
                val totalCorrect = blockSessions.sumOf { it.correctCount }
                val accPct = if (totalAttempted > 0) (totalCorrect * 100) / totalAttempted else 0

                Surface(
                    shape = MaterialTheme.shapes.medium,
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.45f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text("${module.title} Performance Report", style = MaterialTheme.typography.titleMedium)
                        Text("Quizzes Completed: ${blockSessions.size} • Questions Solved: $totalAttempted • Accuracy: $accPct%", style = MaterialTheme.typography.bodySmall)
                        LinearProgressIndicator(
                            progress = { (accPct / 100f).coerceIn(0f, 1f) },
                            modifier = Modifier.fillMaxWidth().height(8.dp)
                        )
                    }
                }

                val curatedForBlock = ExamQuestionBank.curatedQuestions.filter {
                    module.blockEnum != null && it.block == module.blockEnum
                }
                if (curatedForBlock.isNotEmpty()) {
                    Text("Conceptual Checkpoint Preview (${curatedForBlock.size} curated)", style = MaterialTheme.typography.titleMedium)
                    curatedForBlock.take(2).forEach { q ->
                        BlockInfoCard("${q.topicTag} (${q.level.shortTitle})", q.prompt)
                    }
                }

                Button(
                    onClick = {
                        onStartQuiz(
                            QuizConfig(
                                title = "${module.title} Quiz Practice",
                                level = currentLevel,
                                blockFilter = module.blockEnum,
                                selectedElementZs = if (module.blockEnum == null) setOf(1, 2) else emptySet(),
                                difficulty = QuizDifficulty.MEDIUM,
                                questionCount = 8,
                                includeCuratedExamQuestions = true
                            )
                        )
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Icon(Icons.Filled.Quiz, contentDescription = null)
                    Spacer(Modifier.width(6.dp))
                    Text("Start ${module.title} Practice Quiz")
                }

                OutlinedButton(
                    onClick = {
                        onStartQuiz(
                            QuizConfig(
                                title = "${module.title} JEE-Level Drill",
                                level = LearningLevel.JEE_ADVANCED,
                                exam = TargetExam.JEE_ADVANCED,
                                blockFilter = module.blockEnum,
                                selectedElementZs = if (module.blockEnum == null) setOf(1, 2) else emptySet(),
                                difficulty = QuizDifficulty.JEE_ADVANCED,
                                questionCount = 8,
                                timedMode = true,
                                timeLimitSeconds = 200,
                                includeCuratedExamQuestions = true
                            )
                        )
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Icon(Icons.Filled.Whatshot, contentDescription = null)
                    Spacer(Modifier.width(6.dp))
                    Text("Launch JEE-Level ${module.title} Practice")
                }
            }
        }
        Spacer(Modifier.height(16.dp))
    }
}

@Composable
private fun BlockInfoCard(title: String, body: String) {
    Surface(
        shape = MaterialTheme.shapes.medium,
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.4f)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(title, style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.primary)
            Text(body, style = MaterialTheme.typography.bodyMedium)
        }
    }
}
