package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.fadeIn
import androidx.compose.animation.scaleIn
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.dataset.ElementDatabase
import com.example.data.model.*
import com.example.domain.QuizConfig
import com.example.ui.components.SectionHeader
import com.example.ui.components.TagPill
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.LocalPeriodicColors
import com.example.viewmodel.ActiveQuizState

@Composable
fun QuizCustomizerScreen(
    currentLevel: LearningLevel,
    currentExam: TargetExam,
    onStartQuiz: (QuizConfig) -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedLevel by remember(currentLevel) { mutableStateOf(currentLevel) }
    var selectedExam by remember(currentExam) { mutableStateOf(currentExam) }
    var selectedBlock by remember { mutableStateOf<ElementBlock?>(null) }
    var selectedPeriod by remember { mutableStateOf<Int?>(null) }
    var selectedGroup by remember { mutableStateOf<Int?>(null) }
    var selectedDifficulty by remember { mutableStateOf(QuizDifficulty.MEDIUM) }
    var selectedCombo by remember { mutableStateOf(QuizComboType.MIXED_ALL) }
    var selectedFormat by remember { mutableStateOf<QuestionFormat?>(null) }
    var questionCount by remember { mutableIntStateOf(10) }
    var timedMode by remember { mutableStateOf(false) }
    var includeCurated by remember { mutableStateOf(true) }
    var comboFilterTab by remember { mutableIntStateOf(0) } // 0=All/Mixed, 1=Basic(12), 2=Advanced(9)
    var customElementsText by remember { mutableStateOf("") }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        SectionHeader(
            title = "Element Memorization & Custom Quiz Studio",
            subtitle = "All 21 property combinations + Board/NEET/JEE question formats"
        )

        // Quick Preset Launchers
        Row(
            modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            AssistChip(
                onClick = {
                    onStartQuiz(
                        QuizConfig(
                            title = "First 20 Foundation Drill",
                            level = LearningLevel.FOUNDATION,
                            exam = TargetExam.CBSE_BOARD,
                            difficulty = QuizDifficulty.BEGINNER,
                            comboType = QuizComboType.MIXED_ALL,
                            questionCount = 10
                        )
                    )
                },
                label = { Text("First 20 Drill") },
                leadingIcon = { Icon(Icons.Filled.Bolt, contentDescription = null, modifier = Modifier.size(16.dp)) }
            )
            AssistChip(
                onClick = {
                    onStartQuiz(
                        QuizConfig(
                            title = "Atomic Mass Precision Quiz",
                            level = selectedLevel,
                            exam = selectedExam,
                            difficulty = QuizDifficulty.MEDIUM,
                            comboType = QuizComboType.NAME_TO_MASS,
                            questionCount = 8
                        )
                    )
                },
                label = { Text("Mass Precision") },
                leadingIcon = { Icon(Icons.Filled.Scale, contentDescription = null, modifier = Modifier.size(16.dp)) }
            )
            AssistChip(
                onClick = {
                    onStartQuiz(
                        QuizConfig(
                            title = "Electronic Config Exceptions",
                            level = LearningLevel.JEE_MAIN,
                            exam = TargetExam.JEE_MAIN,
                            selectedElementZs = ElementDatabase.allElements.filter { it.isConfigException }.map { it.atomicNumber }.toSet(),
                            difficulty = QuizDifficulty.HARD,
                            comboType = QuizComboType.NAME_TO_CONFIG,
                            questionCount = 10
                        )
                    )
                },
                label = { Text("Config Exceptions") },
                leadingIcon = { Icon(Icons.Filled.Star, contentDescription = null, modifier = Modifier.size(16.dp)) }
            )
        }

        // 1. Property Combination Selector (All 21 Combinations)
        Surface(
            shape = MaterialTheme.shapes.large,
            color = MaterialTheme.colorScheme.surface,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.45f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text("1. Memorization Combination (21 Modes)", style = MaterialTheme.typography.titleMedium)
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    listOf("Mixed", "Basic (12)", "Advanced (9)").forEachIndexed { idx, label ->
                        FilterChip(
                            selected = comboFilterTab == idx,
                            onClick = { comboFilterTab = idx },
                            label = { Text(label) }
                        )
                    }
                }
                val visibleCombos = remember(comboFilterTab) {
                    when (comboFilterTab) {
                        1 -> QuizComboType.entries.filter { it.category == "Basic" }
                        2 -> QuizComboType.entries.filter { it.category == "Advanced" }
                        else -> listOf(QuizComboType.MIXED_ALL) + QuizComboType.entries.filter { it != QuizComboType.MIXED_ALL }
                    }
                }
                Row(
                    modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    visibleCombos.forEach { combo ->
                        FilterChip(
                            selected = selectedCombo == combo,
                            onClick = { selectedCombo = combo },
                            label = { Text(combo.label) },
                            modifier = Modifier.testTag("combo_chip_${combo.name}")
                        )
                    }
                }
            }
        }

        // 2. Scope Filters (Level, Exam, Block, Period, Group, Difficulty)
        Surface(
            shape = MaterialTheme.shapes.large,
            color = MaterialTheme.colorScheme.surface,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.45f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text("2. Syllabus, Block & Difficulty Scope", style = MaterialTheme.typography.titleMedium)

                Text("Learning Level", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Row(modifier = Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    LearningLevel.entries.forEach { lvl ->
                        FilterChip(selected = selectedLevel == lvl, onClick = { selectedLevel = lvl }, label = { Text(lvl.shortTitle) })
                    }
                }

                Text("Target Exam Pattern", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Row(modifier = Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    TargetExam.entries.forEach { ex ->
                        FilterChip(selected = selectedExam == ex, onClick = { selectedExam = ex }, label = { Text(ex.label) })
                    }
                }

                Text("Block Filter", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Row(modifier = Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    FilterChip(selected = selectedBlock == null, onClick = { selectedBlock = null }, label = { Text("All Blocks") })
                    ElementBlock.entries.forEach { b ->
                        FilterChip(selected = selectedBlock == b, onClick = { selectedBlock = b }, label = { Text(b.title) })
                    }
                }

                Text("Period / Group Filter", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Row(modifier = Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    FilterChip(selected = selectedPeriod == null && selectedGroup == null, onClick = { selectedPeriod = null; selectedGroup = null }, label = { Text("Any") })
                    (1..7).forEach { p ->
                        FilterChip(selected = selectedPeriod == p, onClick = { selectedPeriod = if (selectedPeriod == p) null else p }, label = { Text("Period $p") })
                    }
                    listOf(1, 2, 13, 14, 15, 16, 17, 18).forEach { g ->
                        FilterChip(selected = selectedGroup == g, onClick = { selectedGroup = if (selectedGroup == g) null else g }, label = { Text("Grp $g") })
                    }
                }

                Text("Difficulty", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Row(modifier = Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    QuizDifficulty.entries.forEach { d ->
                        FilterChip(selected = selectedDifficulty == d, onClick = { selectedDifficulty = d }, label = { Text("${d.label} (+${d.xpPerCorrect} XP)") })
                    }
                }

                Text("Question Format", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Row(modifier = Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    FilterChip(selected = selectedFormat == null, onClick = { selectedFormat = null }, label = { Text("Mixed Formats") })
                    QuestionFormat.entries.forEach { fmt ->
                        FilterChip(selected = selectedFormat == fmt, onClick = { selectedFormat = fmt }, label = { Text(fmt.label) })
                    }
                }

                OutlinedTextField(
                    value = customElementsText,
                    onValueChange = { customElementsText = it },
                    label = { Text("Optional: Specific Atomic Numbers (e.g. 1,6,7,8,24,29)") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }

        // 3. Question Count & Timer
        Surface(
            shape = MaterialTheme.shapes.large,
            color = MaterialTheme.colorScheme.surface,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.45f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text("3. Session Controls", style = MaterialTheme.typography.titleMedium)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf(5, 8, 10, 15, 20).forEach { count ->
                        FilterChip(
                            selected = questionCount == count,
                            onClick = { questionCount = count },
                            label = { Text("$count Qs") }
                        )
                    }
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text("Timed Exam Mode", style = MaterialTheme.typography.titleSmall)
                        Text("${questionCount * 20}s countdown clock", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    Switch(checked = timedMode, onCheckedChange = { timedMode = it })
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text("Blend Exam-Style Conceptual Questions", style = MaterialTheme.typography.titleSmall)
                        Text("Include NCERT/NEET/JEE curated items", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    Switch(checked = includeCurated, onCheckedChange = { includeCurated = it })
                }
            }
        }

        Button(
            onClick = {
                val parsedZs = customElementsText
                    .split(",", " ", ";")
                    .mapNotNull { it.trim().toIntOrNull() }
                    .filter { it in 1..118 }
                    .toSet()
                onStartQuiz(
                    QuizConfig(
                        title = if (selectedBlock != null) "${selectedBlock!!.title} Custom Quiz" else "${selectedCombo.label} Quiz",
                        level = selectedLevel,
                        exam = selectedExam,
                        blockFilter = selectedBlock,
                        groupFilter = selectedGroup,
                        periodFilter = selectedPeriod,
                        selectedElementZs = parsedZs,
                        difficulty = selectedDifficulty,
                        comboType = selectedCombo,
                        formatFilter = selectedFormat,
                        questionCount = questionCount,
                        timedMode = timedMode,
                        timeLimitSeconds = questionCount * 20,
                        includeCuratedExamQuestions = includeCurated
                    )
                )
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp)
                .testTag("launch_custom_quiz_btn")
        ) {
            Icon(Icons.Filled.PlayArrow, contentDescription = null)
            Spacer(Modifier.width(8.dp))
            Text("Start Custom Quiz ($questionCount Questions)", style = MaterialTheme.typography.titleMedium)
        }
        Spacer(Modifier.height(16.dp))
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ActiveQuizOverlay(
    state: ActiveQuizState,
    onToggleOption: (Int) -> Unit,
    onUpdateNumeric: (String) -> Unit,
    onSubmitAnswer: () -> Unit,
    onRevealSelfAssessment: () -> Unit,
    onSubmitSelfAssessment: (Boolean) -> Unit,
    onDismissWrongPopup: () -> Unit,
    onNextQuestion: () -> Unit,
    onExitQuiz: () -> Unit,
    onApplySuggestedLevel: (LearningLevel) -> Unit
) {
    BackHandler(onBack = onExitQuiz)
    val sem = LocalPeriodicColors.current

    if (state.isFinished) {
        QuizSummaryView(
            state = state,
            onDone = onExitQuiz,
            onApplySuggestedLevel = onApplySuggestedLevel
        )
        return
    }

    val q = state.currentQuestion ?: return

    // Friendly Wrong-Answer Popup mandated by Module 4
    if (state.showWrongPopup) {
        val correctText = when (q.format) {
            QuestionFormat.INTEGER_NUMERICAL, QuestionFormat.SHORT_ANSWER, QuestionFormat.DESCRIPTIVE_BOARD -> q.correctNumericAnswer
            else -> q.correctIndices.sorted().mapNotNull { q.options.getOrNull(it) }.joinToString("\n• ", prefix = "• ")
        }
        AlertDialog(
            onDismissRequest = onDismissWrongPopup,
            icon = {
                Icon(
                    Icons.Filled.Psychology,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary
                )
            },
            title = {
                Text(
                    text = stringResource(R.string.wrong_answer_encouragement),
                    style = MaterialTheme.typography.titleLarge
                )
            },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Surface(
                        shape = MaterialTheme.shapes.small,
                        color = sem.successContainer,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(10.dp)) {
                            Text("Correct Answer:", style = MaterialTheme.typography.labelMedium, color = sem.success)
                            Text(correctText, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold)
                        }
                    }
                    Text(q.explanation, style = MaterialTheme.typography.bodySmall)
                    TagPill("Saved to Mistake Notebook (1-day review)", sem.xpGold)
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        onDismissWrongPopup()
                        onNextQuestion()
                    },
                    modifier = Modifier.testTag("wrong_popup_next_btn")
                ) {
                    Text(if (state.currentIndex + 1 < state.questions.size) "Next Question" else "View Summary")
                }
            },
            dismissButton = {
                TextButton(onClick = onDismissWrongPopup) {
                    Text("Review Question")
                }
            }
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(state.config.title, style = MaterialTheme.typography.titleMedium, maxLines = 1)
                        Text(
                            "Q${state.currentIndex + 1}/${state.questions.size} • ${state.config.exam.label} (${state.examScore} pts)",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onExitQuiz, modifier = Modifier.testTag("exit_quiz_btn")) {
                        Icon(Icons.Filled.Close, contentDescription = "Exit Quiz")
                    }
                },
                actions = {
                    state.secondsRemaining?.let { secs ->
                        TagPill(
                            text = "%02d:%02d".format(secs / 60, secs % 60),
                            accent = if (secs <= 20) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.primary
                        )
                        Spacer(Modifier.width(8.dp))
                    }
                    TagPill("+${state.totalXpEarned} XP", sem.xpGold)
                    Spacer(Modifier.width(8.dp))
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            LinearProgressIndicator(
                progress = { (state.currentIndex + 1).toFloat() / state.questions.size.coerceAtLeast(1) },
                modifier = Modifier.fillMaxWidth().height(8.dp)
            )

            // Provenance & Format Badges
            Row(
                modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                TagPill(q.format.label, MaterialTheme.colorScheme.primary)
                TagPill(q.sourceType.badgeLabel, MaterialTheme.colorScheme.secondary)
                TagPill(q.difficulty.label, sem.xpGold)
                if (state.currentStreak >= 2) {
                    TagPill("🔥 ${state.currentStreak} Streak", sem.sBlock)
                }
            }

            // Question Card
            Surface(
                shape = MaterialTheme.shapes.large,
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.45f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(q.prompt, style = MaterialTheme.typography.titleLarge)
                    if (q.subPrompt.isNotBlank()) {
                        Text(
                            q.subPrompt,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            // Format-Specific Input Area
            when (q.format) {
                QuestionFormat.INTEGER_NUMERICAL -> {
                    OutlinedTextField(
                        value = state.numericInput,
                        onValueChange = onUpdateNumeric,
                        enabled = !state.answerSubmitted,
                        label = { Text("Enter Numerical / Integer Answer") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth().testTag("numeric_answer_input")
                    )
                    if (!state.answerSubmitted) {
                        Button(
                            onClick = onSubmitAnswer,
                            enabled = state.numericInput.isNotBlank(),
                            modifier = Modifier.fillMaxWidth().testTag("submit_numeric_btn")
                        ) { Text("Submit Answer") }
                    }
                }
                QuestionFormat.SHORT_ANSWER, QuestionFormat.DESCRIPTIVE_BOARD -> {
                    if (!state.revealedSelfAssessment) {
                        Button(
                            onClick = onRevealSelfAssessment,
                            modifier = Modifier.fillMaxWidth().testTag("reveal_model_answer_btn")
                        ) {
                            Text("Reveal Official Board Model Answer")
                        }
                    } else {
                        Surface(
                            shape = MaterialTheme.shapes.medium,
                            color = MaterialTheme.colorScheme.secondaryContainer,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                Text("Board Model Answer:", style = MaterialTheme.typography.titleSmall)
                                Text(q.correctNumericAnswer, style = MaterialTheme.typography.bodyMedium)
                            }
                        }
                        if (!state.answerSubmitted) {
                            Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                                OutlinedButton(
                                    onClick = { onSubmitSelfAssessment(false) },
                                    modifier = Modifier.weight(1f)
                                ) { Text("Needs Revision") }
                                Button(
                                    onClick = { onSubmitSelfAssessment(true) },
                                    modifier = Modifier.weight(1f)
                                ) { Text("I Covered Key Points") }
                            }
                        }
                    }
                }
                else -> {
                    // 4-Option MCQ (Single or Multiple Correct)
                    q.options.forEachIndexed { idx, optionText ->
                        val isSelected = idx in state.selectedOptionIndices
                        val isCorrectOption = idx in q.correctIndices

                        val targetBg = when {
                            !state.answerSubmitted && isSelected -> MaterialTheme.colorScheme.primaryContainer
                            state.answerSubmitted && isCorrectOption -> sem.successContainer
                            state.answerSubmitted && isSelected && !isCorrectOption -> MaterialTheme.colorScheme.errorContainer
                            else -> MaterialTheme.colorScheme.surface
                        }
                        val targetBorder = when {
                            state.answerSubmitted && isCorrectOption -> sem.success
                            state.answerSubmitted && isSelected && !isCorrectOption -> MaterialTheme.colorScheme.error
                            isSelected -> MaterialTheme.colorScheme.primary
                            else -> MaterialTheme.colorScheme.outline.copy(alpha = 0.45f)
                        }
                        val bgColor by animateColorAsState(targetBg, label = "opt_bg")
                        val borderColor by animateColorAsState(targetBorder, label = "opt_border")

                        Surface(
                            onClick = { onToggleOption(idx) },
                            enabled = !state.answerSubmitted,
                            shape = MaterialTheme.shapes.medium,
                            color = bgColor,
                            border = BorderStroke(if (isSelected || (state.answerSubmitted && isCorrectOption)) 2.dp else 1.dp, borderColor),
                            modifier = Modifier
                                .fillMaxWidth()
                                .defaultMinSize(minHeight = 54.dp)
                                .testTag("quiz_option_$idx")
                        ) {
                            Row(
                                modifier = Modifier.padding(14.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                val letter = ('A' + idx).toString()
                                Surface(
                                    shape = MaterialTheme.shapes.small,
                                    color = borderColor.copy(alpha = 0.2f),
                                    modifier = Modifier.size(30.dp)
                                ) {
                                    Box(contentAlignment = Alignment.Center) {
                                        Text(letter, fontWeight = FontWeight.Bold, fontFamily = JetBrainsMonoFontFamily)
                                    }
                                }
                                Text(
                                    text = optionText,
                                    style = MaterialTheme.typography.bodyLarge,
                                    modifier = Modifier.weight(1f)
                                )
                                if (state.answerSubmitted && isCorrectOption) {
                                    Icon(Icons.Filled.CheckCircle, contentDescription = "Correct", tint = sem.success)
                                } else if (state.answerSubmitted && isSelected && !isCorrectOption) {
                                    Icon(Icons.Filled.Cancel, contentDescription = "Incorrect", tint = MaterialTheme.colorScheme.error)
                                }
                            }
                        }
                    }

                    if (q.format == QuestionFormat.MULTIPLE_CORRECT && !state.answerSubmitted) {
                        Button(
                            onClick = onSubmitAnswer,
                            enabled = state.selectedOptionIndices.isNotEmpty(),
                            modifier = Modifier.fillMaxWidth().testTag("submit_multi_btn")
                        ) {
                            Text("Lock Selected Options (${state.selectedOptionIndices.size})")
                        }
                    }
                }
            }

            // Correct Answer Animation Banner & Explanation
            AnimatedVisibility(
                visible = state.answerSubmitted,
                enter = fadeIn() + scaleIn(spring())
            ) {
                val isCorrect = state.lastAnswerCorrect == true
                Surface(
                    shape = MaterialTheme.shapes.large,
                    color = if (isCorrect) sem.successContainer else MaterialTheme.colorScheme.errorContainer,
                    border = BorderStroke(1.5.dp, if (isCorrect) sem.success else MaterialTheme.colorScheme.error),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = if (isCorrect) "Brilliant! Correct Answer" else stringResource(R.string.wrong_answer_encouragement),
                                style = MaterialTheme.typography.titleMedium,
                                color = if (isCorrect) sem.success else MaterialTheme.colorScheme.error
                            )
                            if (state.lastXpGained > 0) {
                                TagPill("+${state.lastXpGained} XP", sem.xpGold)
                            }
                        }
                        Text(q.explanation, style = MaterialTheme.typography.bodySmall)
                    }
                }
            }

            // Bottom Next & Exit Controls
            if (state.answerSubmitted) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    OutlinedButton(
                        onClick = onExitQuiz,
                        modifier = Modifier.weight(0.4f)
                    ) { Text("Exit") }
                    Button(
                        onClick = onNextQuestion,
                        modifier = Modifier.weight(0.6f).testTag("quiz_next_btn")
                    ) {
                        Text(if (state.currentIndex + 1 < state.questions.size) "Next Question" else "Finish Quiz")
                    }
                }
            }
        }
    }
}

@Composable
private fun QuizSummaryView(
    state: ActiveQuizState,
    onDone: () -> Unit,
    onApplySuggestedLevel: (LearningLevel) -> Unit
) {
    val sem = LocalPeriodicColors.current
    val pct = if (state.questions.isNotEmpty()) (state.correctCount * 100) / state.questions.size else 0
    Scaffold { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Spacer(Modifier.height(16.dp))
            Icon(
                imageVector = if (pct >= 70) Icons.Filled.EmojiEvents else Icons.Filled.AutoGraph,
                contentDescription = null,
                tint = sem.xpGold,
                modifier = Modifier.size(64.dp)
            )
            Text("Quiz Complete!", style = MaterialTheme.typography.displayMedium)
            Text(
                state.config.title,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Surface(
                shape = MaterialTheme.shapes.large,
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.5f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    SummaryRow("Accuracy", "$pct% (${state.correctCount}/${state.questions.size})")
                    SummaryRow("Exam Marking Score", "${state.examScore} / ${state.maxExamScore} (${state.config.exam.label})")
                    SummaryRow("XP Earned", "+${state.totalXpEarned} XP")
                    SummaryRow("Time Taken", "${state.elapsedSeconds}s")
                }
            }

            state.diagnosticSuggestedLevel?.let { suggested ->
                Surface(
                    shape = MaterialTheme.shapes.medium,
                    color = MaterialTheme.colorScheme.primaryContainer,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("Diagnostic Recommendation", style = MaterialTheme.typography.titleMedium)
                        Text(
                            "Based on your performance ($pct%), we recommend starting at ${suggested.title}.",
                            style = MaterialTheme.typography.bodySmall
                        )
                        Button(
                            onClick = {
                                onApplySuggestedLevel(suggested)
                                onDone()
                            },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("Switch to ${suggested.shortTitle}")
                        }
                    }
                }
            }

            Button(
                onClick = onDone,
                modifier = Modifier.fillMaxWidth().height(50.dp).testTag("quiz_summary_done_btn")
            ) {
                Text("Back to Platform")
            }
        }
    }
}

@Composable
private fun SummaryRow(label: String, value: String) {
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
        Text(label, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Text(value, style = MaterialTheme.typography.titleSmall, fontFamily = JetBrainsMonoFontFamily)
    }
}
