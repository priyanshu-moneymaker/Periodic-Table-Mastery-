package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.data.dataset.ElementDatabase
import com.example.data.model.ElementBlock
import com.example.data.model.LearningLevel
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.LocalPeriodicColors
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun blockAccentColor(block: ElementBlock): Color {
    val sem = LocalPeriodicColors.current
    return when (block) {
        ElementBlock.S -> sem.sBlock
        ElementBlock.P -> sem.pBlock
        ElementBlock.D -> sem.dBlock
        ElementBlock.F -> sem.fBlock
    }
}

@Composable
fun LevelQuickSwitcherRow(
    currentLevel: LearningLevel,
    onSelectLevel: (LearningLevel) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .horizontalScroll(rememberScrollState()),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        LearningLevel.entries.forEach { lvl ->
            val selected = lvl == currentLevel
            FilterChip(
                selected = selected,
                onClick = { onSelectLevel(lvl) },
                label = {
                    Text(
                        text = "L${lvl.levelNumber} • ${lvl.shortTitle}",
                        style = MaterialTheme.typography.labelLarge
                    )
                },
                modifier = Modifier.testTag("level_chip_${lvl.levelNumber}")
            )
        }
    }
}

@Composable
fun SectionHeader(
    title: String,
    subtitle: String? = null,
    actionLabel: String? = null,
    onAction: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.onBackground
            )
            if (!subtitle.isNullOrBlank()) {
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
        if (actionLabel != null && onAction != null) {
            TextButton(onClick = onAction) {
                Text(actionLabel, style = MaterialTheme.typography.labelLarge)
            }
        }
    }
}

@Composable
fun MetricStatCard(
    title: String,
    value: String,
    subtitle: String,
    icon: ImageVector,
    accent: Color,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = MaterialTheme.shapes.medium,
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.45f)),
        tonalElevation = 2.dp
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(30.dp)
                        .clip(CircleShape)
                        .background(accent.copy(alpha = 0.16f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = title,
                        tint = accent,
                        modifier = Modifier.size(16.dp)
                    )
                }
                Text(
                    text = title,
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
            Text(
                text = value,
                style = MaterialTheme.typography.headlineMedium,
                fontFamily = JetBrainsMonoFontFamily,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
fun TagPill(
    text: String,
    accent: Color,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(50),
        color = accent.copy(alpha = 0.16f),
        border = BorderStroke(1.dp, accent.copy(alpha = 0.45f))
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelMedium,
            color = accent,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
        )
    }
}

/**
 * Interactive Bohr Electron Shell Visualizer using Jetpack Compose Canvas.
 */
@Composable
fun BohrAtomVisualizer(
    atomicNumber: Int,
    symbol: String,
    accentColor: Color,
    size: Dp = 156.dp,
    modifier: Modifier = Modifier
) {
    val shells = ElementDatabase.getShellDistribution(atomicNumber)
    val ringColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.55f)
    Box(
        modifier = modifier.size(size),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val center = Offset(this.size.width / 2f, this.size.height / 2f)
            val maxR = this.size.minDimension / 2f - 10f
            val nucleusR = 20f
            val shellCount = shells.size.coerceAtLeast(1)
            val step = (maxR - nucleusR - 8f) / shellCount

            // Draw nucleus glow
            drawCircle(
                color = accentColor.copy(alpha = 0.25f),
                radius = nucleusR + 5f,
                center = center
            )
            drawCircle(
                color = accentColor,
                radius = nucleusR,
                center = center
            )

            // Draw electron shells and electrons
            shells.forEachIndexed { idx, electronCount ->
                val r = nucleusR + 10f + step * (idx + 1)
                drawCircle(
                    color = ringColor,
                    radius = r,
                    center = center,
                    style = Stroke(width = 1.6f)
                )
                val visualCount = electronCount.coerceAtMost(18)
                for (e in 0 until visualCount) {
                    val angle = (2.0 * PI * e / visualCount) - (PI / 2.0) + (idx * 0.4)
                    val ex = center.x + (r * cos(angle)).toFloat()
                    val ey = center.y + (r * sin(angle)).toFloat()
                    drawCircle(
                        color = accentColor,
                        radius = 3.8f,
                        center = Offset(ex, ey)
                    )
                }
            }
        }
        Text(
            text = symbol,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onPrimary
        )
    }
}
