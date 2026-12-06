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
import androidx.compose.ui.unit.dp
import com.example.data.dataset.ExamQuestionBank
import com.example.data.model.*
import com.example.domain.QuizConfig
import com.example.ui.components.SectionHeader
import com.example.ui.components.TagPill
import com.example.ui.theme.LocalPeriodicColors

@Composable
fun ExamPrepScreen(
    boardCurriculum: String,
    onStartQuiz: (QuizConfig) -> Unit,
    onStartDiagnostic: () -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedTrack by remember { mutableStateOf(LearningLevel.NEET) }
    var selectedBoardVariant by remember(boardCurriculum) { mutableStateOf(boardCurriculum) }

    val matchingBank = remember(selectedTrack) {
        ExamQuestionBank.curatedQuestions.filter { it.level == selectedTrack }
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
            title = "Exam Preparation Command",
            subtitle = "Authentic scoring patterns for Boards, NEET, JEE Main & JEE Advanced"
        )

        // 5 Exam Tracks
        Row(
            modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            LearningLevel.entries.forEach { lvl ->
                FilterChip(
                    selected = selectedTrack == lvl,
                    onClick = { selectedTrack = lvl },
                    label = { Text(lvl.shortTitle) },
                    modifier = Modifier.testTag("exam_track_${lvl.name}")
                )
            }
        }

        val targetExam = when (selectedTrack) {
            LearningLevel.FOUNDATION, LearningLevel.BOARD -> if (selectedBoardVariant.contains("CBSE")) TargetExam.CBSE_BOARD else TargetExam.STATE_BOARD
            LearningLevel.NEET -> TargetExam.NEET
            LearningLevel.JEE_MAIN -> TargetExam.JEE_MAIN
            LearningLevel.JEE_ADVANCED -> TargetExam.JEE_ADVANCED
        }

        // Exam Pattern Overview Card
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
                    Text(selectedTrack.title, style = MaterialTheme.typography.titleLarge, modifier = Modifier.weight(1f))
                    TagPill("${matchingBank.size} Curated", MaterialTheme.colorScheme.primary)
                }
                Text(selectedTrack.description, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Surface(
                    shape = MaterialTheme.shapes.small,
                    color = MaterialTheme.colorScheme.secondaryContainer,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        "Scoring Pattern (${targetExam.label}): ${targetExam.markingScheme}",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.onSecondaryContainer,
                        modifier = Modifier.padding(10.dp)
                    )
                }

                if (selectedTrack == LearningLevel.BOARD || selectedTrack == LearningLevel.FOUNDATION) {
                    Text("Board Syllabus Variation:", style = MaterialTheme.typography.labelMedium)
                    Row(modifier = Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        listOf("CBSE (NCERT)", "Maharashtra State", "UP / Bihar Board", "Tamil Nadu State", "ICSE / ISC").forEach { b ->
                            FilterChip(selected = selectedBoardVariant == b, onClick = { selectedBoardVariant = b }, label = { Text(b) })
                        }
                    }
                }

                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Button(
                        onClick = {
                            onStartQuiz(
                                QuizConfig(
                                    title = "${selectedTrack.shortTitle} Full Drill",
                                    level = selectedTrack,
                                    exam = targetExam,
                                    difficulty = when (selectedTrack) {
                                        LearningLevel.FOUNDATION -> QuizDifficulty.BEGINNER
                                        LearningLevel.BOARD -> QuizDifficulty.MEDIUM
                                        LearningLevel.NEET, LearningLevel.JEE_MAIN -> QuizDifficulty.HARD
                                        LearningLevel.JEE_ADVANCED -> QuizDifficulty.JEE_ADVANCED
                                    },
                                    questionCount = 8,
                                    includeCuratedExamQuestions = true
                                )
                            )
                        },
                        modifier = Modifier.weight(1f).testTag("start_exam_drill_btn")
                    ) {
                        Icon(Icons.Filled.PlayArrow, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(4.dp))
                        Text("Practice Set")
                    }
                    OutlinedButton(
                        onClick = {
                            onStartQuiz(
                                QuizConfig(
                                    title = "${selectedTrack.shortTitle} Timed Mock",
                                    level = selectedTrack,
                                    exam = targetExam,
                                    difficulty = if (selectedTrack == LearningLevel.JEE_ADVANCED) QuizDifficulty.JEE_ADVANCED else QuizDifficulty.HARD,
                                    questionCount = 10,
                                    timedMode = true,
                                    timeLimitSeconds = 240,
                                    includeCuratedExamQuestions = true
                                )
                            )
                        },
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(Icons.Filled.Timer, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(4.dp))
                        Text("Timed Mock")
                    }
                }
            }
        }

        // Format-Specific Drills
        Text("Practice by Exam Question Format", style = MaterialTheme.typography.titleMedium)
        val recommendedFormats = when (selectedTrack) {
            LearningLevel.FOUNDATION -> listOf(QuestionFormat.SINGLE_MCQ)
            LearningLevel.BOARD -> listOf(QuestionFormat.SINGLE_MCQ, QuestionFormat.ORDER_ARRANGEMENT, QuestionFormat.SHORT_ANSWER, QuestionFormat.DESCRIPTIVE_BOARD)
            LearningLevel.NEET -> listOf(QuestionFormat.ASSERTION_REASON, QuestionFormat.STATEMENT_BASED, QuestionFormat.IDENTIFY_INCORRECT, QuestionFormat.MATCH_FOLLOWING)
            LearningLevel.JEE_MAIN -> listOf(QuestionFormat.PERIODIC_TREND, QuestionFormat.INTEGER_NUMERICAL, QuestionFormat.ELECTRONIC_CONFIG, QuestionFormat.CONCEPTUAL_APP)
            LearningLevel.JEE_ADVANCED -> listOf(QuestionFormat.MULTIPLE_CORRECT, QuestionFormat.MATRIX_MATCH, QuestionFormat.INTEGER_NUMERICAL)
        }
        Row(modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            recommendedFormats.forEach { fmt ->
                ElevatedAssistChip(
                    onClick = {
                        onStartQuiz(
                            QuizConfig(
                                title = "${fmt.label} Drill",
                                level = selectedTrack,
                                exam = targetExam,
                                formatFilter = fmt,
                                questionCount = 5,
                                includeCuratedExamQuestions = true
                            )
                        )
                    },
                    label = { Text(fmt.label) },
                    leadingIcon = { Icon(Icons.Filled.Assignment, contentDescription = null, modifier = Modifier.size(16.dp)) }
                )
            }
        }

        // Honest Question Provenance Notice
        Surface(
            shape = MaterialTheme.shapes.medium,
            color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text("Question Provenance Transparency", style = MaterialTheme.typography.titleSmall)
                Row(modifier = Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    QuestionSourceType.entries.forEach { src ->
                        TagPill(src.badgeLabel, MaterialTheme.colorScheme.secondary)
                    }
                }
                Text(
                    "Every question is labeled by source (NCERT-Based, Board-Style, Original Practice, or Verified Concept PYQ style). Generated element drills are never mislabeled as past exam papers.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        // Diagnostic Assessment Banner
        Surface(
            shape = MaterialTheme.shapes.large,
            color = sem.xpGoldContainer.copy(alpha = 0.45f),
            border = BorderStroke(1.dp, sem.xpGold.copy(alpha = 0.5f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier.padding(14.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text("Not sure which level fits you?", style = MaterialTheme.typography.titleSmall)
                    Text("Take the 10-question multi-level diagnostic to calibrate your track.", style = MaterialTheme.typography.bodySmall)
                }
                Button(onClick = onStartDiagnostic) { Text("Diagnose") }
            }
        }
        Spacer(Modifier.height(16.dp))
    }
}
