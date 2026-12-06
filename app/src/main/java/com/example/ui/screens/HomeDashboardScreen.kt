package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.local.ElementProgressEntity
import com.example.data.local.MistakeEntryEntity
import com.example.data.local.QuizSessionEntity
import com.example.data.local.StudentProfileEntity
import com.example.data.model.AppSection
import com.example.data.model.LearningLevel
import com.example.domain.GamificationEngine
import com.example.ui.components.LevelQuickSwitcherRow
import com.example.ui.components.MetricStatCard
import com.example.ui.components.SectionHeader
import com.example.ui.components.TagPill
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.LocalPeriodicColors

@Composable
fun HomeDashboardScreen(
    profile: StudentProfileEntity,
    currentLevel: LearningLevel,
    elementProgress: Map<Int, ElementProgressEntity>,
    mistakes: List<MistakeEntryEntity>,
    quizSessions: List<QuizSessionEntity>,
    onSwitchLevel: (LearningLevel) -> Unit,
    onNavigate: (AppSection) -> Unit,
    onStartDailyChallenge: () -> Unit,
    onStartDiagnostic: () -> Unit,
    onStartSmartRevision: () -> Unit,
    modifier: Modifier = Modifier
) {
    val rank = GamificationEngine.computeRank(profile.xp)
    val sem = LocalPeriodicColors.current
    val studiedCount = elementProgress.values.count { it.studied }
    val masteredCount = elementProgress.values.count { it.mastered }
    val activeMistakes = mistakes.count { !it.mastered }
    val totalQ = quizSessions.sumOf { it.totalCount }
    val totalCorrect = quizSessions.sumOf { it.correctCount }
    val overallAcc = if (totalQ > 0) (totalCorrect * 100) / totalQ else 0
    val dailyProgress = (profile.todayQuestionsAnswered.toFloat() / profile.dailyTargetQuestions.coerceAtLeast(1)).coerceIn(0f, 1f)

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Hero Observatory Banner
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(182.dp)
                .clip(MaterialTheme.shapes.extraLarge)
        ) {
            Image(
                painter = painterResource(id = R.drawable.img_hero_chemistry_1796491243670),
                contentDescription = "Chemistry Mastery Dashboard Hero",
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.horizontalGradient(
                            listOf(Color(0xEB09111F), Color(0xB309111F), Color(0x3309111F))
                        )
                    )
                    .padding(18.dp)
            ) {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        TagPill("Level ${rank.level} • ${rank.title}", sem.xpGold)
                        TagPill("🔥 ${profile.streakDays}d Streak", sem.sBlock)
                    }

                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(
                            text = "Welcome back, ${profile.studentName}",
                            style = MaterialTheme.typography.headlineSmall,
                            color = Color.White
                        )
                        Text(
                            text = "${profile.currentClass} • ${profile.boardCurriculum} • ${currentLevel.shortTitle}",
                            style = MaterialTheme.typography.bodySmall,
                            color = Color(0xFFCBD5E1)
                        )
                    }

                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                "${rank.currentXp} XP",
                                style = MaterialTheme.typography.labelLarge,
                                fontFamily = JetBrainsMonoFontFamily,
                                color = sem.xpGold
                            )
                            Text(
                                "Next Rank: ${rank.nextLevelXp} XP",
                                style = MaterialTheme.typography.labelSmall,
                                color = Color(0xFFCBD5E1)
                            )
                        }
                        LinearProgressIndicator(
                            progress = { rank.progressFraction },
                            color = sem.xpGold,
                            trackColor = Color.White.copy(alpha = 0.2f),
                            modifier = Modifier.fillMaxWidth().height(7.dp).clip(MaterialTheme.shapes.small)
                        )
                    }
                }
            }
        }

        // Instant 5-Level Switcher
        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Text(
                "Active Study Track (Switch Anytime)",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            LevelQuickSwitcherRow(
                currentLevel = currentLevel,
                onSelectLevel = onSwitchLevel
            )
        }

        // Core KPIs (2x2 Grid)
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            MetricStatCard(
                title = "Elements Mastered",
                value = "$masteredCount/118",
                subtitle = "$studiedCount studied so far",
                icon = Icons.Filled.GridOn,
                accent = MaterialTheme.colorScheme.primary,
                modifier = Modifier.weight(1f)
            )
            MetricStatCard(
                title = "Quiz Accuracy",
                value = "$overallAcc%",
                subtitle = "${quizSessions.size} quizzes completed",
                icon = Icons.Filled.TrackChanges,
                accent = sem.success,
                modifier = Modifier.weight(1f)
            )
        }

        // Daily Target & Challenge Row
        Surface(
            shape = MaterialTheme.shapes.large,
            color = MaterialTheme.colorScheme.surface,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.45f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text("Daily Learning Target", style = MaterialTheme.typography.titleMedium)
                        Text(
                            "${profile.todayQuestionsAnswered} / ${profile.dailyTargetQuestions} questions answered today",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Text(
                        "${(dailyProgress * 100).toInt()}%",
                        style = MaterialTheme.typography.titleLarge,
                        fontFamily = JetBrainsMonoFontFamily,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
                LinearProgressIndicator(
                    progress = { dailyProgress },
                    modifier = Modifier.fillMaxWidth().height(8.dp).clip(MaterialTheme.shapes.small)
                )
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Button(
                        onClick = onStartDailyChallenge,
                        modifier = Modifier.weight(1f).testTag("home_daily_challenge_btn")
                    ) {
                        Icon(Icons.Filled.LocalFireDepartment, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(6.dp))
                        Text("Daily Challenge")
                    }
                    OutlinedButton(
                        onClick = onStartDiagnostic,
                        modifier = Modifier.weight(1f).testTag("home_diagnostic_btn")
                    ) {
                        Icon(Icons.Filled.Psychology, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(6.dp))
                        Text("Diagnostic")
                    }
                }
            }
        }

        // Quick Platform Hub (Every Requested Module One Tap Away)
        SectionHeader(
            title = "Learning Modules",
            subtitle = "All 11 integrated chemistry tools"
        )
        val hubItems = listOf(
            Triple(AppSection.PERIODIC_TABLE, "118 Elements + Compare", Icons.Filled.Apps),
            Triple(AppSection.ELEMENT_QUIZ, "21 Quiz Combinations", Icons.Filled.Quiz),
            Triple(AppSection.BLOCK_LEARNING, "s, p, d, f + H & He", Icons.Filled.ViewModule),
            Triple(AppSection.EXAM_PREP, "Board, NEET & JEE", Icons.Filled.School),
            Triple(AppSection.LEARN, "5 Levels & 9 Trends", Icons.Filled.AutoGraph),
            Triple(AppSection.FLASHCARDS, "11 Memory Decks", Icons.Filled.Style),
            Triple(AppSection.CHALLENGE_ARENA, "Boss Battles & Badges", Icons.Filled.EmojiEvents),
            Triple(AppSection.REVISION_NOTEBOOK, "$activeMistakes Active Mistakes", Icons.Filled.BookmarkAdded),
            Triple(AppSection.ANALYTICS, "Charts & Heatmaps", Icons.Filled.Insights),
            Triple(AppSection.SETTINGS, "Offline Backup & Theme", Icons.Filled.Settings)
        )
        hubItems.chunked(2).forEach { pair ->
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                pair.forEach { (section, desc, icon) ->
                    HubQuickCard(
                        title = section.label,
                        subtitle = desc,
                        icon = icon,
                        onClick = { onNavigate(section) },
                        modifier = Modifier.weight(1f).testTag("hub_card_${section.name}")
                    )
                }
            }
        }

        // Upcoming Smart Revision Card
        if (activeMistakes > 0) {
            Surface(
                shape = MaterialTheme.shapes.large,
                color = sem.xpGoldContainer.copy(alpha = 0.45f),
                border = BorderStroke(1.dp, sem.xpGold.copy(alpha = 0.55f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Smart Revision Ready", style = MaterialTheme.typography.titleSmall)
                        Text("$activeMistakes concepts in your Mistake Notebook", style = MaterialTheme.typography.bodySmall)
                    }
                    Button(onClick = onStartSmartRevision) { Text("Revise") }
                }
            }
        }

        // Recent Activity
        if (quizSessions.isNotEmpty()) {
            SectionHeader(
                title = "Recent Activity",
                actionLabel = "Full Analytics",
                onAction = { onNavigate(AppSection.ANALYTICS) }
            )
            quizSessions.take(3).forEach { s ->
                val acc = if (s.totalCount > 0) (s.correctCount * 100) / s.totalCount else 0
                Surface(
                    shape = MaterialTheme.shapes.medium,
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.4f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(s.modeTitle, style = MaterialTheme.typography.titleSmall)
                            Text("${s.correctCount}/${s.totalCount} correct ($acc%) • ${s.examTag}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        TagPill("+${s.xpEarned} XP", sem.xpGold)
                    }
                }
            }
        }
        Spacer(Modifier.height(16.dp))
    }
}

@Composable
private fun HubQuickCard(
    title: String,
    subtitle: String,
    icon: ImageVector,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .defaultMinSize(minHeight = 82.dp)
            .clickable(onClick = onClick),
        shape = MaterialTheme.shapes.medium,
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.45f)),
        tonalElevation = 1.dp
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = title,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(22.dp)
            )
            Text(title, style = MaterialTheme.typography.titleSmall, maxLines = 1)
            Text(subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 1)
        }
    }
}
