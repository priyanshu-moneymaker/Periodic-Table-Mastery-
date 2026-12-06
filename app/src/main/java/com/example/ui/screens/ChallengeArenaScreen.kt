package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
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
import com.example.data.local.StudentProfileEntity
import com.example.data.model.LearningLevel
import com.example.data.model.QuizComboType
import com.example.data.model.QuizDifficulty
import com.example.domain.BossBattleConfig
import com.example.domain.GamificationEngine
import com.example.domain.QuizConfig
import com.example.ui.components.SectionHeader
import com.example.ui.components.TagPill
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.LocalPeriodicColors

@Composable
fun ChallengeArenaScreen(
    profile: StudentProfileEntity,
    currentLevel: LearningLevel,
    unlockedAchievementIds: Set<String>,
    onStartDailyOrWeekly: (Boolean) -> Unit,
    onStartQuiz: (QuizConfig) -> Unit,
    onStartBossBattle: (BossBattleConfig) -> Unit,
    modifier: Modifier = Modifier
) {
    val sem = LocalPeriodicColors.current
    val todayEpochDay = remember { System.currentTimeMillis() / 86_400_000L }
    val currentWeek = todayEpochDay / 7L
    val dailyDone = profile.dailyChallengeCompletedDay == todayEpochDay
    val weeklyDone = profile.weeklyChallengeCompletedWeek == currentWeek
    val leaderboard = remember(profile.studentName, profile.xp, profile.streakDays) {
        GamificationEngine.buildHonestDemoLeaderboard(profile.studentName, profile.xp, profile.streakDays)
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        SectionHeader(
            title = "Challenge Arena",
            subtitle = "Daily/Weekly Challenges, Rapid Fire, Boss Battles & Badges"
        )

        // Daily & Weekly Challenges
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            ArenaChallengeCard(
                title = "Daily Challenge",
                subtitle = if (dailyDone) "Completed today ✓" else "6 Qs • 2m 30s • Bonus XP",
                buttonLabel = if (dailyDone) "Replay" else "Play Now",
                accent = sem.sBlock,
                onClick = { onStartDailyOrWeekly(false) },
                modifier = Modifier.weight(1f).testTag("arena_daily_btn")
            )
            ArenaChallengeCard(
                title = "Weekly Challenge",
                subtitle = if (weeklyDone) "Cleared this week ✓" else "12 Hard Qs • 5 min",
                buttonLabel = if (weeklyDone) "Replay" else "Play Now",
                accent = MaterialTheme.colorScheme.secondary,
                onClick = { onStartDailyOrWeekly(true) },
                modifier = Modifier.weight(1f).testTag("arena_weekly_btn")
            )
        }

        // Rapid Fire & Timed Sprint
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            ArenaChallengeCard(
                title = "Rapid Fire 60s",
                subtitle = "10 Symbol/Z blitz in 60s!",
                buttonLabel = "Blitz",
                accent = MaterialTheme.colorScheme.error,
                onClick = {
                    onStartQuiz(
                        QuizConfig(
                            title = "Rapid Fire 60s Blitz",
                            level = currentLevel,
                            difficulty = QuizDifficulty.EASY,
                            comboType = QuizComboType.SYMBOL_TO_NAME,
                            questionCount = 10,
                            timedMode = true,
                            timeLimitSeconds = 60
                        )
                    )
                },
                modifier = Modifier.weight(1f)
            )
            ArenaChallengeCard(
                title = "Timed Sprint",
                subtitle = "15 Mixed Qs • 3 minutes",
                buttonLabel = "Sprint",
                accent = MaterialTheme.colorScheme.primary,
                onClick = {
                    onStartQuiz(
                        QuizConfig(
                            title = "Timed Chemistry Sprint",
                            level = currentLevel,
                            difficulty = QuizDifficulty.MEDIUM,
                            comboType = QuizComboType.MIXED_ALL,
                            questionCount = 15,
                            timedMode = true,
                            timeLimitSeconds = 180
                        )
                    )
                },
                modifier = Modifier.weight(1f)
            )
        }

        // Boss Battles
        SectionHeader(title = "Boss Battles", subtitle = "Defeat each periodic boss with 70%+ accuracy")
        GamificationEngine.bossBattles.forEach { boss ->
            Surface(
                shape = MaterialTheme.shapes.large,
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.error.copy(alpha = 0.45f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Icon(
                        Icons.Filled.Shield,
                        contentDescription = null,
                        tint = sem.xpGold,
                        modifier = Modifier.size(34.dp)
                    )
                    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                        Text(boss.title, style = MaterialTheme.typography.titleMedium)
                        Text(boss.subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        Text(
                            "${boss.questionCount} Qs • ${boss.timeLimitSeconds}s • +${boss.rewardXp} Bonus XP",
                            style = MaterialTheme.typography.labelSmall,
                            color = sem.xpGold
                        )
                    }
                    Button(
                        onClick = { onStartBossBattle(boss) },
                        modifier = Modifier.testTag("boss_btn_${boss.id}")
                    ) { Text("Fight") }
                }
            }
        }

        // Achievement Badges Gallery (All 9 Mandated Achievements)
        SectionHeader(
            title = "Achievement Badges (${unlockedAchievementIds.size}/${GamificationEngine.allAchievements.size})",
            subtitle = "Unlock badges as you study blocks and conquer exams"
        )
        GamificationEngine.allAchievements.forEach { ach ->
            val unlocked = ach.id in unlockedAchievementIds
            Surface(
                shape = MaterialTheme.shapes.medium,
                color = if (unlocked) sem.xpGoldContainer.copy(alpha = 0.45f) else MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, if (unlocked) sem.xpGold else MaterialTheme.colorScheme.outline.copy(alpha = 0.35f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Icon(
                        imageVector = if (unlocked) Icons.Filled.WorkspacePremium else Icons.Filled.Lock,
                        contentDescription = ach.title,
                        tint = if (unlocked) sem.xpGold else MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(28.dp)
                    )
                    Column(modifier = Modifier.weight(1f)) {
                        Text(ach.title, style = MaterialTheme.typography.titleSmall)
                        Text(ach.description, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    TagPill(if (unlocked) "Unlocked" else "+${ach.xpReward} XP", if (unlocked) sem.success else sem.xpGold)
                }
            }
        }

        // Honest Local Demo Leaderboard
        SectionHeader(
            title = "Progress Leaderboard (Local Demo Mode)",
            subtitle = "Honest offline demo milestones — not simulated online players"
        )
        Surface(
            shape = MaterialTheme.shapes.large,
            color = MaterialTheme.colorScheme.surface,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.45f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                leaderboard.forEach { entry ->
                    Surface(
                        shape = MaterialTheme.shapes.small,
                        color = if (entry.isCurrentUser) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.weight(1f)) {
                                Text("#${entry.rank}", style = MaterialTheme.typography.titleSmall, fontFamily = JetBrainsMonoFontFamily, fontWeight = FontWeight.Bold)
                                Column {
                                    Text(entry.name, style = MaterialTheme.typography.titleSmall)
                                    Text(entry.badge, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                            }
                            Text(
                                "${entry.xp} XP • 🔥${entry.streakDays}d",
                                style = MaterialTheme.typography.labelLarge,
                                fontFamily = JetBrainsMonoFontFamily,
                                color = sem.xpGold
                            )
                        }
                    }
                }
            }
        }
        Spacer(Modifier.height(16.dp))
    }
}

@Composable
private fun ArenaChallengeCard(
    title: String,
    subtitle: String,
    buttonLabel: String,
    accent: androidx.compose.ui.graphics.Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = MaterialTheme.shapes.large,
        color = accent.copy(alpha = 0.14f),
        border = BorderStroke(1.dp, accent.copy(alpha = 0.5f))
    ) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(title, style = MaterialTheme.typography.titleMedium, color = accent)
            Text(subtitle, style = MaterialTheme.typography.bodySmall)
            Button(
                onClick = onClick,
                colors = ButtonDefaults.buttonColors(containerColor = accent),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(buttonLabel, color = MaterialTheme.colorScheme.onPrimary)
            }
        }
    }
}
