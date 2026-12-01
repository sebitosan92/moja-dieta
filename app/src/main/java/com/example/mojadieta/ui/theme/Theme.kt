package com.example.mojadieta.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Typography
import androidx.compose.material3.lightColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

val Mint700 = Color(0xFF15805D)
val Mint600 = Color(0xFF1F9D74)
val Mint100 = Color(0xFFCDF3E3)
val Mint50 = Color(0xFFE9F8F1)
val AppBackground = Color(0xFFF3F7F5)

val ProteinColor = Color(0xFF4F7FE0)
val CarbsColor = Color(0xFFF0A232)
val FatColor = Color(0xFFE0645F)
val WaterColor = Color(0xFF2196D3)
val WaterContainer = Color(0xFFE2F3FC)

private val LightColors = lightColorScheme(
    primary = Mint600,
    onPrimary = Color.White,
    primaryContainer = Mint100,
    onPrimaryContainer = Color(0xFF00382A),
    secondary = Color(0xFF4A8C7A),
    onSecondary = Color.White,
    secondaryContainer = Mint50,
    onSecondaryContainer = Color(0xFF0C3A2E),
    tertiary = Color(0xFFE08A3C),
    onTertiary = Color.White,
    tertiaryContainer = Color(0xFFFFE6CF),
    onTertiaryContainer = Color(0xFF4A2600),
    background = AppBackground,
    onBackground = Color(0xFF131C18),
    surface = AppBackground,
    onSurface = Color(0xFF131C18),
    surfaceVariant = Color(0xFFE3EFE9),
    onSurfaceVariant = Color(0xFF55635D),
    surfaceContainerLowest = Color.White,
    surfaceContainerLow = Color(0xFFFAFCFB),
    surfaceContainer = Color(0xFFEEF5F1),
    surfaceContainerHigh = Color(0xFFE5EFEA),
    surfaceContainerHighest = Color(0xFFDDE9E3),
    outline = Color(0xFF8A9A93),
    outlineVariant = Color(0xFFD3E1DA),
    error = Color(0xFFC62828),
    onError = Color.White
)

private val DarkColors = darkColorScheme(
    primary = Color(0xFF5FD3A8),
    onPrimary = Color(0xFF00382A),
    primaryContainer = Color(0xFF0F513D),
    onPrimaryContainer = Color(0xFFBDF3DD),
    secondary = Color(0xFF9CCFBF),
    onSecondary = Color(0xFF07372B),
    secondaryContainer = Color(0xFF1C3A31),
    onSecondaryContainer = Color(0xFFCDEDE2),
    tertiary = Color(0xFFF2B27A),
    onTertiary = Color(0xFF4A2600),
    tertiaryContainer = Color(0xFF5E3A16),
    onTertiaryContainer = Color(0xFFFFDCC0),
    background = Color(0xFF0E1412),
    onBackground = Color(0xFFE3ECE7),
    surface = Color(0xFF0E1412),
    onSurface = Color(0xFFE3ECE7),
    surfaceVariant = Color(0xFF28342F),
    onSurfaceVariant = Color(0xFFB4C3BC),
    surfaceContainerLowest = Color(0xFF161F1B),
    surfaceContainerLow = Color(0xFF1A2420),
    surfaceContainer = Color(0xFF1E2925),
    surfaceContainerHigh = Color(0xFF26322D),
    surfaceContainerHighest = Color(0xFF2E3B35),
    outline = Color(0xFF7D8D86),
    outlineVariant = Color(0xFF2C3A34),
    error = Color(0xFFFF8A80),
    onError = Color(0xFF5F1412)
)

/** true, gdy aktywny jest ciemny motyw aplikacji. */
val LocalDarkTheme = staticCompositionLocalOf { false }

/** Dolny odstęp rezerwowany na pływający pasek nawigacji na głównych ekranach. */
val LocalBottomBarPadding = staticCompositionLocalOf { 0.dp }

/** Kolory zależne od motywu, których nie ma w ColorScheme (wszystkie w 100% kryjące dla kart). */
object AppColors {
    val cardBorder: Color
        @Composable @ReadOnlyComposable get() = if (LocalDarkTheme.current) Color(0xFF293731) else Color(0xFFDEE9E3)
    val todayCardContainer: Color
        @Composable @ReadOnlyComposable get() = if (LocalDarkTheme.current) Color(0xFF152B22) else Color(0xFFECF9F2)
    val heroGradientStart: Color
        @Composable @ReadOnlyComposable get() = if (LocalDarkTheme.current) Color(0xFF0E4A36) else Color(0xFF137D5A)
    val heroGradientEnd: Color
        @Composable @ReadOnlyComposable get() = if (LocalDarkTheme.current) Color(0xFF166B4E) else Color(0xFF24B485)
    val aiGradientStart: Color
        @Composable @ReadOnlyComposable get() = if (LocalDarkTheme.current) Color(0xFF123F3D) else Color(0xFF0F6B60)
    val aiGradientEnd: Color
        @Composable @ReadOnlyComposable get() = if (LocalDarkTheme.current) Color(0xFF1B5D4A) else Color(0xFF1AA37A)
    val waterGradientStart: Color
        @Composable @ReadOnlyComposable get() = if (LocalDarkTheme.current) Color(0xFF112936) else Color(0xFFE7F5FD)
    val waterGradientEnd: Color
        @Composable @ReadOnlyComposable get() = if (LocalDarkTheme.current) Color(0xFF163647) else Color(0xFFD3EEFC)
    val waterContainer: Color
        @Composable @ReadOnlyComposable get() = if (LocalDarkTheme.current) Color(0xFF14303F) else WaterContainer
    val waterTrack: Color
        @Composable @ReadOnlyComposable get() = if (LocalDarkTheme.current) Color(0xFF0D212D) else Color.White
    val inGoalContainer: Color
        @Composable @ReadOnlyComposable get() = if (LocalDarkTheme.current) Color(0xFF163D2B) else Color(0xFFE3F5EC)
    val inGoalContent: Color
        @Composable @ReadOnlyComposable get() = if (LocalDarkTheme.current) Color(0xFF7BE0AD) else Color(0xFF176B43)
    val overGoalContainer: Color
        @Composable @ReadOnlyComposable get() = if (LocalDarkTheme.current) Color(0xFF4B2120) else Color(0xFFFCE8E7)
    val overGoalContent: Color
        @Composable @ReadOnlyComposable get() = if (LocalDarkTheme.current) Color(0xFFFF9B96) else Color(0xFFB73A35)
    val inGoalDot: Color
        @Composable @ReadOnlyComposable get() = if (LocalDarkTheme.current) Color(0xFF5CE0A0) else Color(0xFF2FA36B)
    val overGoalDot: Color
        @Composable @ReadOnlyComposable get() = if (LocalDarkTheme.current) Color(0xFFFF8680) else Color(0xFFE0645F)

    /** Kontrastowy kolor tekstu na okrągłej ikonce makro (WCAG AA). */
    fun macroBadgeText(badgeColor: Color): Color =
        if (badgeColor == CarbsColor) Color(0xFF241800) else Color.White
}

private val AppTypography = Typography(
    headlineMedium = TextStyle(fontWeight = FontWeight.Bold, fontSize = 28.sp, lineHeight = 34.sp, fontFeatureSettings = "tnum"),
    headlineSmall = TextStyle(fontWeight = FontWeight.Bold, fontSize = 24.sp, lineHeight = 30.sp, fontFeatureSettings = "tnum"),
    titleLarge = TextStyle(fontWeight = FontWeight.SemiBold, fontSize = 22.sp, lineHeight = 28.sp, fontFeatureSettings = "tnum"),
    titleMedium = TextStyle(fontWeight = FontWeight.SemiBold, fontSize = 16.sp, lineHeight = 22.sp, fontFeatureSettings = "tnum"),
    titleSmall = TextStyle(fontWeight = FontWeight.SemiBold, fontSize = 14.sp, lineHeight = 20.sp, fontFeatureSettings = "tnum"),
    bodyLarge = TextStyle(fontWeight = FontWeight.Normal, fontSize = 16.sp, lineHeight = 24.sp),
    bodyMedium = TextStyle(fontWeight = FontWeight.Normal, fontSize = 14.sp, lineHeight = 20.sp, fontFeatureSettings = "tnum"),
    bodySmall = TextStyle(fontWeight = FontWeight.Normal, fontSize = 12.sp, lineHeight = 16.sp, fontFeatureSettings = "tnum"),
    labelLarge = TextStyle(fontWeight = FontWeight.Medium, fontSize = 14.sp, lineHeight = 20.sp, fontFeatureSettings = "tnum"),
    labelMedium = TextStyle(fontWeight = FontWeight.Medium, fontSize = 12.sp, lineHeight = 16.sp, fontFeatureSettings = "tnum"),
    labelSmall = TextStyle(fontWeight = FontWeight.Medium, fontSize = 11.sp, lineHeight = 14.sp, fontFeatureSettings = "tnum")
)

private val AppShapes = Shapes(
    extraSmall = RoundedCornerShape(8.dp),
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(18.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(32.dp)
)

@Composable
fun MojaDietaTheme(darkTheme: Boolean = isSystemInDarkTheme(), content: @Composable () -> Unit) {
    CompositionLocalProvider(LocalDarkTheme provides darkTheme) {
        MaterialTheme(
            colorScheme = if (darkTheme) DarkColors else LightColors,
            typography = AppTypography,
            shapes = AppShapes,
            content = content
        )
    }
}
