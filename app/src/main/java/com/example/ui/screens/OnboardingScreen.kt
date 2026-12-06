package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.RocketLaunch
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.model.LearningLevel
import com.example.data.model.PreferredLearningMode
import com.example.data.model.TargetExam
import com.example.ui.components.TagPill

@Composable
fun OnboardingScreen(
    onComplete: (
        name: String,
        currentClass: String,
        targetExam: TargetExam,
        level: LearningLevel,
        preferredMode: PreferredLearningMode,
        boardCurriculum: String,
        startDiagnostic: Boolean
    ) -> Unit
) {
    var name by remember { mutableStateOf("") }
    var currentClass by remember { mutableStateOf("Class 11") }
    var targetExam by remember { mutableStateOf(TargetExam.JEE_MAIN) }
    var learningLevel by remember { mutableStateOf(LearningLevel.BOARD) }
    var preferredMode by remember { mutableStateOf(PreferredLearningMode.INTERACTIVE_EXPLORER) }
    var boardCurriculum by remember { mutableStateOf("CBSE (NCERT)") }

    val classes = listOf("Class 9", "Class 10", "Class 11", "Class 12", "Dropper / Repeater")
    val boards = listOf("CBSE (NCERT)", "Maharashtra State", "UP / Bihar Board", "Tamil Nadu State", "ICSE / ISC", "Other State Board")

    Scaffold { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Hero Banner
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(175.dp)
                    .clip(MaterialTheme.shapes.extraLarge)
            ) {
                Image(
                    painter = painterResource(id = R.drawable.img_hero_chemistry_1796491243670),
                    contentDescription = "Periodic Table Mastery Banner",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.horizontalGradient(
                                listOf(Color(0xE609111F), Color(0x9909111F), Color.Transparent)
                            )
                        )
                        .padding(18.dp)
                ) {
                    Column(
                        modifier = Modifier.align(Alignment.CenterStart),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        TagPill("118 Elements • IUPAC Verified", MaterialTheme.colorScheme.primary)
                        Text(
                            text = stringResource(R.string.app_name),
                            style = MaterialTheme.typography.headlineLarge,
                            color = Color.White
                        )
                        Text(
                            text = stringResource(R.string.app_tagline),
                            style = MaterialTheme.typography.bodySmall,
                            color = Color(0xFFCBD5E1)
                        )
                    }
                }
            }

            Text("Personalize Your Learning Path", style = MaterialTheme.typography.headlineSmall)
            Text(
                "You can switch levels anytime — from Class 9 basics to JEE Advanced multi-concept problems.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text("Your Name") },
                placeholder = { Text("e.g., Aarav Sharma") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth().testTag("onboarding_name_input")
            )

            // Current Class
            Text("Current Class", style = MaterialTheme.typography.titleSmall)
            Row(modifier = Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                classes.forEach { cls ->
                    FilterChip(
                        selected = currentClass == cls,
                        onClick = {
                            currentClass = cls
                            if (cls == "Class 9" || cls == "Class 10") learningLevel = LearningLevel.FOUNDATION
                        },
                        label = { Text(cls) }
                    )
                }
            }

            // Target Exam
            Text("Target Examination", style = MaterialTheme.typography.titleSmall)
            Row(modifier = Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                TargetExam.entries.forEach { ex ->
                    FilterChip(
                        selected = targetExam == ex,
                        onClick = {
                            targetExam = ex
                            learningLevel = when (ex) {
                                TargetExam.NEET -> LearningLevel.NEET
                                TargetExam.JEE_MAIN -> LearningLevel.JEE_MAIN
                                TargetExam.JEE_ADVANCED -> LearningLevel.JEE_ADVANCED
                                else -> if (currentClass in listOf("Class 9", "Class 10")) LearningLevel.FOUNDATION else LearningLevel.BOARD
                            }
                        },
                        label = { Text(ex.label) }
                    )
                }
            }

            // Board Curriculum
            Text("Board Curriculum", style = MaterialTheme.typography.titleSmall)
            Row(modifier = Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                boards.forEach { b ->
                    FilterChip(selected = boardCurriculum == b, onClick = { boardCurriculum = b }, label = { Text(b) })
                }
            }

            // Preparation Level (5 Levels)
            Text("Starting Preparation Level", style = MaterialTheme.typography.titleSmall)
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                LearningLevel.entries.forEach { lvl ->
                    val selected = learningLevel == lvl
                    Surface(
                        onClick = { learningLevel = lvl },
                        shape = MaterialTheme.shapes.medium,
                        color = if (selected) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surface,
                        border = BorderStroke(if (selected) 1.8.dp else 1.dp, if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline.copy(alpha = 0.45f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                            Text(lvl.title, style = MaterialTheme.typography.titleSmall)
                            Text(lvl.description, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                }
            }

            // Preferred Learning Mode
            Text("Preferred Learning Mode", style = MaterialTheme.typography.titleSmall)
            Row(modifier = Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                PreferredLearningMode.entries.forEach { mode ->
                    FilterChip(
                        selected = preferredMode == mode,
                        onClick = { preferredMode = mode },
                        label = { Text(mode.label) }
                    )
                }
            }

            // CTA Buttons
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Button(
                    onClick = {
                        onComplete(name, currentClass, targetExam, learningLevel, preferredMode, boardCurriculum, false)
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp)
                        .testTag("onboarding_start_btn")
                ) {
                    Icon(Icons.Filled.RocketLaunch, contentDescription = null)
                    Spacer(Modifier.width(8.dp))
                    Text("Launch My Chemistry Dashboard", style = MaterialTheme.typography.titleMedium)
                }
                OutlinedButton(
                    onClick = {
                        onComplete(name, currentClass, targetExam, learningLevel, preferredMode, boardCurriculum, true)
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .testTag("onboarding_diagnostic_btn")
                ) {
                    Icon(Icons.Filled.AutoAwesome, contentDescription = null)
                    Spacer(Modifier.width(8.dp))
                    Text("Take 10-Q Diagnostic Quiz First")
                }
            }
            Spacer(Modifier.height(16.dp))
        }
    }
}
