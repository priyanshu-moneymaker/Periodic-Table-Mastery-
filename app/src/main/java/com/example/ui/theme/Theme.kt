package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Immutable
data class PeriodicSemanticColors(
    val sBlock: Color,
    val pBlock: Color,
    val dBlock: Color,
    val fBlock: Color,
    val success: Color,
    val successContainer: Color,
    val xpGold: Color,
    val xpGoldContainer: Color,
    val cardElevated: Color,
    val subtleBorder: Color
)

val LocalPeriodicColors = staticCompositionLocalOf {
    PeriodicSemanticColors(
        sBlock = SBlockAccent,
        pBlock = PBlockAccent,
        dBlock = DBlockAccent,
        fBlock = FBlockAccent,
        success = EmeraldSuccess,
        successContainer = EmeraldSuccessContainerDark,
        xpGold = AmberGold,
        xpGoldContainer = AmberContainerDark,
        cardElevated = SurfaceCardDark,
        subtleBorder = BorderSlateDark
    )
}

private val DarkColorScheme = darkColorScheme(
    primary = CyanBright,
    onPrimary = DeepObsidian,
    primaryContainer = CyanContainerDark,
    onPrimaryContainer = Color(0xFFBAE6FD),
    secondary = IndigoVivid,
    onSecondary = Color.White,
    secondaryContainer = IndigoContainerDark,
    onSecondaryContainer = Color(0xFFC7D2FE),
    tertiary = AmberGold,
    onTertiary = DeepObsidian,
    tertiaryContainer = AmberContainerDark,
    onTertiaryContainer = Color(0xFFFDE68A),
    background = DeepObsidian,
    onBackground = Color(0xFFF1F5F9),
    surface = MidnightSlate,
    onSurface = Color(0xFFF1F5F9),
    surfaceVariant = SurfaceCardDark,
    onSurfaceVariant = Color(0xFF94A3B8),
    outline = BorderSlateDark,
    outlineVariant = Color(0xFF1E293B),
    error = RoseError,
    onError = Color.White,
    errorContainer = RoseErrorContainerDark,
    onErrorContainer = Color(0xFFFECDD3)
)

private val LightColorScheme = lightColorScheme(
    primary = CyanDeep,
    onPrimary = Color.White,
    primaryContainer = CyanContainerLight,
    onPrimaryContainer = Color(0xFF0C4A6E),
    secondary = IndigoDeep,
    onSecondary = Color.White,
    secondaryContainer = IndigoContainerLight,
    onSecondaryContainer = Color(0xFF312E81),
    tertiary = AmberDeep,
    onTertiary = Color.White,
    tertiaryContainer = AmberContainerLight,
    onTertiaryContainer = Color(0xFF78350F),
    background = LabAlabaster,
    onBackground = DeepInk,
    surface = CrispSurfaceLight,
    onSurface = DeepInk,
    surfaceVariant = SoftTintLight,
    onSurfaceVariant = MutedInk,
    outline = BorderLight,
    outlineVariant = Color(0xFFE2E8F0),
    error = Color(0xFFE11D48),
    onError = Color.White,
    errorContainer = RoseErrorContainerLight,
    onErrorContainer = Color(0xFF881337)
)

private val AppShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun PeriodicMasteryTheme(
    darkTheme: Boolean = true,
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    val semanticColors = if (darkTheme) {
        PeriodicSemanticColors(
            sBlock = SBlockAccent,
            pBlock = PBlockAccent,
            dBlock = DBlockAccent,
            fBlock = FBlockAccent,
            success = EmeraldSuccess,
            successContainer = EmeraldSuccessContainerDark,
            xpGold = AmberGold,
            xpGoldContainer = AmberContainerDark,
            cardElevated = SurfaceCardDark,
            subtleBorder = BorderSlateDark
        )
    } else {
        PeriodicSemanticColors(
            sBlock = AmberDeep,
            pBlock = CyanDeep,
            dBlock = IndigoDeep,
            fBlock = Color(0xFFDB2777),
            success = Color(0xFF059669),
            successContainer = EmeraldSuccessContainerLight,
            xpGold = AmberDeep,
            xpGoldContainer = AmberContainerLight,
            cardElevated = CrispSurfaceLight,
            subtleBorder = BorderLight
        )
    }

    CompositionLocalProvider(LocalPeriodicColors provides semanticColors) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = AppTypography,
            shapes = AppShapes,
            content = content
        )
    }
}
