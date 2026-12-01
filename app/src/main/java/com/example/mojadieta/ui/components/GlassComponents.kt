package com.example.mojadieta.ui.components

import android.os.Build
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.SheetState
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.mojadieta.ui.theme.LocalDarkTheme

/**
 * Palety poświaty tła przypisane do poszczególnych zakładek i ekranów aplikacji,
 * aby każdy ekran miał własny, rozpoznawalny klimat pod kartami glassmorphism.
 */
enum class AuroraPalette {
    DIARY,
    RECIPES,
    PLANNER,
    ACTIVITY,
    NOTES,
    WEIGHT,
    SHOPPING,
    SETTINGS
}

private data class AuroraColors(
    val baseTop: Color,
    val baseMid: Color,
    val baseBottom: Color,
    val orb1: Color,
    val orb2: Color,
    val orb3: Color,
    val orb4: Color,
    val rimTint: Color
)

private fun auroraColorsFor(palette: AuroraPalette, isDark: Boolean): AuroraColors = when (palette) {
    AuroraPalette.DIARY -> if (isDark) {
        AuroraColors(
            baseTop = Color(0xFF071712), baseMid = Color(0xFF091720), baseBottom = Color(0xFF0A1412),
            orb1 = Color(0xFF14A373), orb2 = Color(0xFF0D8ECF), orb3 = Color(0xFFB3583B), orb4 = Color(0xFF1B8A6B),
            rimTint = Color(0xFF5FD3A8)
        )
    } else {
        AuroraColors(
            baseTop = Color(0xFFD6F2E7), baseMid = Color(0xFFD9ECFA), baseBottom = Color(0xFFE7F3EE),
            orb1 = Color(0xFF16B883), orb2 = Color(0xFF1CA7EC), orb3 = Color(0xFFFF8F66), orb4 = Color(0xFF2CD49E),
            rimTint = Color(0xFF8CD7BE)
        )
    }

    AuroraPalette.RECIPES -> if (isDark) {
        AuroraColors(
            baseTop = Color(0xFF1B100A), baseMid = Color(0xFF1B0E17), baseBottom = Color(0xFF0E1513),
            orb1 = Color(0xFFD97724), orb2 = Color(0xFFC94A6A), orb3 = Color(0xFF1E9B74), orb4 = Color(0xFFE69F3E),
            rimTint = Color(0xFFF2B27A)
        )
    } else {
        AuroraColors(
            baseTop = Color(0xFFFFEAD6), baseMid = Color(0xFFFCE2EB), baseBottom = Color(0xFFE9F5EE),
            orb1 = Color(0xFFFF9642), orb2 = Color(0xFFFF6B8B), orb3 = Color(0xFF26C28F), orb4 = Color(0xFFFFBE55),
            rimTint = Color(0xFFF6B688)
        )
    }

    AuroraPalette.PLANNER -> if (isDark) {
        AuroraColors(
            baseTop = Color(0xFF120F24), baseMid = Color(0xFF190E26), baseBottom = Color(0xFF0B1718),
            orb1 = Color(0xFF7048E8), orb2 = Color(0xFFAE3EC9), orb3 = Color(0xFF18A689), orb4 = Color(0xFF5C7CFA),
            rimTint = Color(0xFFB197FC)
        )
    } else {
        AuroraColors(
            baseTop = Color(0xFFE6E0FF), baseMid = Color(0xFFF3E2FA), baseBottom = Color(0xFFE2F4F1),
            orb1 = Color(0xFF7950F2), orb2 = Color(0xFFCC5DE8), orb3 = Color(0xFF20C997), orb4 = Color(0xFF5C7CFA),
            rimTint = Color(0xFFB8A3FA)
        )
    }

    AuroraPalette.ACTIVITY -> if (isDark) {
        AuroraColors(
            baseTop = Color(0xFF0A1426), baseMid = Color(0xFF1A1014), baseBottom = Color(0xFF0A191D),
            orb1 = Color(0xFF3366FF), orb2 = Color(0xFFE6533C), orb3 = Color(0xFF15AABF), orb4 = Color(0xFF228BE6),
            rimTint = Color(0xFF74C0FC)
        )
    } else {
        AuroraColors(
            baseTop = Color(0xFFD9E9FF), baseMid = Color(0xFFFFE4DC), baseBottom = Color(0xFFDDF3F7),
            orb1 = Color(0xFF3B7BFF), orb2 = Color(0xFFFF6B4A), orb3 = Color(0xFF15AABF), orb4 = Color(0xFF4DABF7),
            rimTint = Color(0xFF8CC4FF)
        )
    }

    AuroraPalette.NOTES -> if (isDark) {
        AuroraColors(
            baseTop = Color(0xFF1D0E19), baseMid = Color(0xFF141124), baseBottom = Color(0xFF151712),
            orb1 = Color(0xFFD6336C), orb2 = Color(0xFF845EF7), orb3 = Color(0xFFD99B26), orb4 = Color(0xFFE64980),
            rimTint = Color(0xFFF08CA8)
        )
    } else {
        AuroraColors(
            baseTop = Color(0xFFFCE2EC), baseMid = Color(0xFFEBE4FF), baseBottom = Color(0xFFFFF3DC),
            orb1 = Color(0xFFF06595), orb2 = Color(0xFF9775FA), orb3 = Color(0xFFFCC419), orb4 = Color(0xFFFF8787),
            rimTint = Color(0xFFF7A1BE)
        )
    }

    AuroraPalette.WEIGHT -> if (isDark) {
        AuroraColors(
            baseTop = Color(0xFF071A1C), baseMid = Color(0xFF0E1428), baseBottom = Color(0xFF091815),
            orb1 = Color(0xFF0CA678), orb2 = Color(0xFF4C6EF5), orb3 = Color(0xFF15AABF), orb4 = Color(0xFF38D9A9),
            rimTint = Color(0xFF66D9E8)
        )
    } else {
        AuroraColors(
            baseTop = Color(0xFFD5F4F1), baseMid = Color(0xFFE0E7FF), baseBottom = Color(0xFFE2F5EE),
            orb1 = Color(0xFF12B886), orb2 = Color(0xFF5C7CFA), orb3 = Color(0xFF22B8CF), orb4 = Color(0xFF63E6BE),
            rimTint = Color(0xFF8BE2DF)
        )
    }

    AuroraPalette.SHOPPING -> if (isDark) {
        AuroraColors(
            baseTop = Color(0xFF0B1C10), baseMid = Color(0xFF0B1822), baseBottom = Color(0xFF17160C),
            orb1 = Color(0xFF2F9E44), orb2 = Color(0xFF1C7ED6), orb3 = Color(0xFFE67700), orb4 = Color(0xFF20C997),
            rimTint = Color(0xFF8CE99A)
        )
    } else {
        AuroraColors(
            baseTop = Color(0xFFDDF6E2), baseMid = Color(0xFFDCF0FF), baseBottom = Color(0xFFFFF1DB),
            orb1 = Color(0xFF40C057), orb2 = Color(0xFF339AF0), orb3 = Color(0xFFFFA94D), orb4 = Color(0xFF38D9A9),
            rimTint = Color(0xFF96E6A9)
        )
    }

    AuroraPalette.SETTINGS -> if (isDark) {
        AuroraColors(
            baseTop = Color(0xFF0C1422), baseMid = Color(0xFF151226), baseBottom = Color(0xFF0A191A),
            orb1 = Color(0xFF4C6EF5), orb2 = Color(0xFF15AABF), orb3 = Color(0xFF9C36B5), orb4 = Color(0xFF20C997),
            rimTint = Color(0xFF91A7FF)
        )
    } else {
        AuroraColors(
            baseTop = Color(0xFFDEE7FA), baseMid = Color(0xFFD9F1F6), baseBottom = Color(0xFFEDE2F8),
            orb1 = Color(0xFF4C6EF5), orb2 = Color(0xFF15AABF), orb3 = Color(0xFFBE4BDB), orb4 = Color(0xFF20C997),
            rimTint = Color(0xFFA0B8FA)
        )
    }
}

/**
 * Wyraziste, wielobarwne tło „aurora mesh” pod karty w stylu glassmorphism,
 * z indywidualną paletą poświaty dla każdej zakładki i ekranu.
 */
@Composable
fun AuroraBackdrop(
    modifier: Modifier = Modifier,
    palette: AuroraPalette = AuroraPalette.DIARY
) {
    val isDark = LocalDarkTheme.current
    val c = auroraColorsFor(palette, isDark)

    val baseBrush = Brush.verticalGradient(
        colors = listOf(c.baseTop, c.baseMid, c.baseBottom)
    )

    val blurModifier = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
        Modifier.blur(46.dp)
    } else {
        Modifier
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(baseBrush)
    ) {
        Canvas(
            modifier = Modifier
                .fillMaxSize()
                .then(blurModifier)
        ) {
            val w = size.width
            val h = size.height

            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(c.orb1.copy(alpha = if (isDark) 0.48f else 0.50f), Color.Transparent),
                    center = Offset(w * 0.14f, h * 0.14f),
                    radius = w * 0.68f
                ),
                center = Offset(w * 0.14f, h * 0.14f),
                radius = w * 0.68f
            )

            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(c.orb2.copy(alpha = if (isDark) 0.42f else 0.46f), Color.Transparent),
                    center = Offset(w * 0.88f, h * 0.28f),
                    radius = w * 0.64f
                ),
                center = Offset(w * 0.88f, h * 0.28f),
                radius = w * 0.64f
            )

            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(c.orb3.copy(alpha = if (isDark) 0.26f else 0.34f), Color.Transparent),
                    center = Offset(w * 0.18f, h * 0.56f),
                    radius = w * 0.56f
                ),
                center = Offset(w * 0.18f, h * 0.56f),
                radius = w * 0.56f
            )

            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(c.orb4.copy(alpha = if (isDark) 0.34f else 0.42f), Color.Transparent),
                    center = Offset(w * 0.84f, h * 0.68f),
                    radius = w * 0.62f
                ),
                center = Offset(w * 0.84f, h * 0.68f),
                radius = w * 0.62f
            )

            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(c.orb2.copy(alpha = if (isDark) 0.40f else 0.42f), Color.Transparent),
                    center = Offset(w * 0.48f, h * 0.94f),
                    radius = w * 0.72f
                ),
                center = Offset(w * 0.48f, h * 0.94f),
                radius = w * 0.72f
            )
        }
    }
}

/**
 * Wyraźna karta frosted glassmorphism bez cienia (shadowElevation = 0), co zapobiega artefaktom
 * prześwitującego prostokąta cienia pod półprzezroczystą powierzchnią w Compose.
 */
@Composable
fun GlassCard(
    modifier: Modifier = Modifier,
    shape: Shape = RoundedCornerShape(26.dp),
    tint: Color? = null,
    topAlpha: Float = 0.56f,
    bottomAlpha: Float = 0.34f,
    borderWidth: Dp = 1.4.dp,
    accentBorderColor: Color? = null,
    onClick: (() -> Unit)? = null,
    content: @Composable BoxScope.() -> Unit
) {
    val isDark = LocalDarkTheme.current
    val baseFill = tint ?: if (isDark) {
        Color(0xFF172722)
    } else {
        Color.White
    }

    val fillBrush = Brush.linearGradient(
        colors = listOf(
            baseFill.copy(alpha = topAlpha),
            baseFill.copy(alpha = (topAlpha + bottomAlpha) / 2f),
            baseFill.copy(alpha = bottomAlpha)
        )
    )

    val borderBrush = if (accentBorderColor != null) {
        Brush.linearGradient(
            colors = listOf(
                accentBorderColor.copy(alpha = 0.90f),
                if (isDark) Color.White.copy(alpha = 0.32f) else Color.White.copy(alpha = 0.95f),
                accentBorderColor.copy(alpha = 0.65f)
            )
        )
    } else if (isDark) {
        Brush.linearGradient(
            colors = listOf(
                Color.White.copy(alpha = 0.38f),
                Color.White.copy(alpha = 0.08f),
                Color(0xFF5FD3A8).copy(alpha = 0.24f)
            )
        )
    } else {
        Brush.linearGradient(
            colors = listOf(
                Color.White.copy(alpha = 0.98f),
                Color.White.copy(alpha = 0.42f),
                Color(0xFF8CD7BE).copy(alpha = 0.52f)
            )
        )
    }

    val sheenColor = if (isDark) Color.White.copy(alpha = 0.10f) else Color.White.copy(alpha = 0.42f)
    val clickableMod = if (onClick != null) Modifier.clickable(onClick = onClick) else Modifier

    Box(
        modifier = modifier
            .clip(shape)
            .background(fillBrush)
            .drawBehind {
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(sheenColor, Color.Transparent),
                        center = Offset(size.width * 0.12f, 0f),
                        radius = size.width * 0.75f
                    ),
                    center = Offset(size.width * 0.12f, 0f),
                    radius = size.width * 0.75f
                )
            }
            .border(BorderStroke(borderWidth, borderBrush), shape)
            .then(clickableMod),
        content = content
    )
}

/**
 * Arkusz dolny w stylu frosted glassmorphism z miękką poświatą aurora u góry i szklaną krawędzią.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GlassModalBottomSheet(
    onDismissRequest: () -> Unit,
    modifier: Modifier = Modifier,
    sheetState: SheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
    palette: AuroraPalette = AuroraPalette.DIARY,
    content: @Composable ColumnScope.() -> Unit
) {
    val isDark = LocalDarkTheme.current
    val c = auroraColorsFor(palette, isDark)
    val shape = RoundedCornerShape(topStart = 30.dp, topEnd = 30.dp)

    val fillBrush = if (isDark) {
        Brush.verticalGradient(
            colors = listOf(
                Color(0xFF182422).copy(alpha = 0.88f),
                Color(0xFF101917).copy(alpha = 0.94f)
            )
        )
    } else {
        Brush.verticalGradient(
            colors = listOf(
                Color.White.copy(alpha = 0.78f),
                c.baseMid.copy(alpha = 0.84f),
                Color.White.copy(alpha = 0.88f)
            )
        )
    }

    val borderBrush = Brush.linearGradient(
        colors = if (isDark) {
            listOf(Color.White.copy(alpha = 0.36f), c.rimTint.copy(alpha = 0.25f), Color.White.copy(alpha = 0.10f))
        } else {
            listOf(Color.White.copy(alpha = 0.98f), c.rimTint.copy(alpha = 0.60f), Color.White.copy(alpha = 0.75f))
        }
    )

    ModalBottomSheet(
        onDismissRequest = onDismissRequest,
        sheetState = sheetState,
        modifier = modifier,
        shape = shape,
        containerColor = Color.Transparent,
        scrimColor = Color.Black.copy(alpha = 0.42f),
        dragHandle = null
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(shape)
                .background(fillBrush)
                .drawBehind {
                    val w = size.width
                    drawCircle(
                        brush = Brush.radialGradient(
                            colors = listOf(
                                c.orb1.copy(alpha = if (isDark) 0.26f else 0.32f),
                                Color.Transparent
                            ),
                            center = Offset(w * 0.15f, 0f),
                            radius = w * 0.65f
                        ),
                        center = Offset(w * 0.15f, 0f),
                        radius = w * 0.65f
                    )
                    drawCircle(
                        brush = Brush.radialGradient(
                            colors = listOf(
                                c.orb2.copy(alpha = if (isDark) 0.24f else 0.28f),
                                Color.Transparent
                            ),
                            center = Offset(w * 0.88f, 40f),
                            radius = w * 0.60f
                        ),
                        center = Offset(w * 0.88f, 40f),
                        radius = w * 0.60f
                    )
                }
                .border(BorderStroke(1.4.dp, borderBrush), shape)
        ) {
            Column(modifier = Modifier.fillMaxWidth()) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 10.dp, bottom = 10.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Box(
                        modifier = Modifier
                            .width(42.dp)
                            .height(4.dp)
                            .clip(CircleShape)
                            .background(
                                if (isDark) Color.White.copy(alpha = 0.38f)
                                else Color.Black.copy(alpha = 0.22f)
                            )
                    )
                }
                content()
            }
        }
    }
}

/**
 * Półprzezroczysty kafelek szklany umieszczany wewnątrz kart Hero (z białą ramką spekularną).
 */
@Composable
fun GlassTile(
    modifier: Modifier = Modifier,
    shape: Shape = RoundedCornerShape(16.dp),
    topAlpha: Float = 0.30f,
    bottomAlpha: Float = 0.14f,
    onClick: (() -> Unit)? = null,
    content: @Composable BoxScope.() -> Unit
) {
    val fillBrush = Brush.linearGradient(
        colors = listOf(
            Color.White.copy(alpha = topAlpha),
            Color.White.copy(alpha = bottomAlpha)
        )
    )
    val borderBrush = Brush.linearGradient(
        colors = listOf(
            Color.White.copy(alpha = 0.78f),
            Color.White.copy(alpha = 0.18f),
            Color.White.copy(alpha = 0.48f)
        )
    )
    val clickableMod = if (onClick != null) Modifier.clickable(onClick = onClick) else Modifier

    Box(
        modifier = modifier
            .clip(shape)
            .background(fillBrush)
            .border(BorderStroke(1.1.dp, borderBrush), shape)
            .then(clickableMod),
        content = content
    )
}

/**
 * Okrągły przycisk akcji w stylu matowego szkła (do TopAppBar i nawigatorów).
 */
@Composable
fun GlassIconButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    size: Dp = 40.dp,
    content: @Composable BoxScope.() -> Unit
) {
    val isDark = LocalDarkTheme.current
    val fillBrush = Brush.linearGradient(
        colors = if (isDark) {
            listOf(
                Color(0xFF233730).copy(alpha = 0.65f),
                Color(0xFF15221E).copy(alpha = 0.42f)
            )
        } else {
            listOf(
                Color.White.copy(alpha = 0.70f),
                Color.White.copy(alpha = 0.36f)
            )
        }
    )
    val borderBrush = Brush.linearGradient(
        colors = if (isDark) {
            listOf(Color.White.copy(alpha = 0.36f), Color.White.copy(alpha = 0.10f))
        } else {
            listOf(Color.White.copy(alpha = 0.98f), Color(0xFF9ED4C0).copy(alpha = 0.60f))
        }
    )

    Box(
        modifier = modifier
            .size(size)
            .clip(CircleShape)
            .background(fillBrush)
            .border(BorderStroke(1.2.dp, borderBrush), CircleShape)
            .clickable(role = Role.Button, onClick = onClick),
        contentAlignment = Alignment.Center,
        content = content
    )
}

/**
 * Miękkie świetliste kręgi w tle gradientowej karty Hero (dają efekt głębi pod GlassTile).
 */
@Composable
fun HeroGlassOrbs(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier.fillMaxSize()) {
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(Color.White.copy(alpha = 0.28f), Color.Transparent),
                center = Offset(size.width * 0.90f, size.height * 0.10f),
                radius = size.width * 0.56f
            ),
            center = Offset(size.width * 0.90f, size.height * 0.10f),
            radius = size.width * 0.56f
        )
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(Color.White.copy(alpha = 0.18f), Color.Transparent),
                center = Offset(size.width * 0.08f, size.height * 0.95f),
                radius = size.width * 0.46f
            ),
            center = Offset(size.width * 0.08f, size.height * 0.95f),
            radius = size.width * 0.46f
        )
    }
}

/**
 * Zestaw kolorów akcentowych dla wybranej palety poświaty (używany przez dock i przyciski glass).
 */
data class AuroraAccent(
    val primary: Color,
    val secondary: Color,
    val rim: Color,
    val baseMid: Color,
    val dockTint: Color,
    val pillStart: Color,
    val pillEnd: Color,
    val labelOnGlass: Color
)

@Composable
fun rememberAuroraAccent(palette: AuroraPalette): AuroraAccent {
    val isDark = LocalDarkTheme.current
    val c = auroraColorsFor(palette, isDark)
    val labelOnGlass = if (isDark) {
        c.rimTint
    } else {
        lerp(c.orb1, Color(0xFF0A1416), 0.36f)
    }
    val dockTint = if (isDark) {
        lerp(Color(0xFF131E1C), c.orb1, 0.18f)
    } else {
        lerp(Color.White, c.orb1, 0.14f)
    }
    val pillStart = lerp(c.orb1, Color(0xFF071110), if (isDark) 0.18f else 0.28f)
    val pillEnd = lerp(c.orb2, Color(0xFF071110), if (isDark) 0.22f else 0.30f)

    return AuroraAccent(
        primary = c.orb1,
        secondary = c.orb2,
        rim = c.rimTint,
        baseMid = c.baseMid,
        dockTint = dockTint,
        pillStart = pillStart,
        pillEnd = pillEnd,
        labelOnGlass = labelOnGlass
    )
}

/**
 * Rozszerzony przycisk akcji (FAB) w stylu barwionego szkła dopasowanego do palety zakładki,
 * bez ciężkiego szarego cienia Material 3.
 */
@Composable
fun GlassExtendedFab(
    text: String,
    icon: ImageVector,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    palette: AuroraPalette = AuroraPalette.DIARY
) {
    val isDark = LocalDarkTheme.current
    val c = auroraColorsFor(palette, isDark)
    val shape = RoundedCornerShape(22.dp)
    val deep1 = lerp(c.orb1, Color(0xFF071110), if (isDark) 0.18f else 0.28f)
    val deep2 = lerp(c.orb2, Color(0xFF071110), if (isDark) 0.22f else 0.30f)

    val fillBrush = Brush.linearGradient(
        colors = listOf(
            deep1.copy(alpha = 0.94f),
            deep2.copy(alpha = 0.88f)
        )
    )
    val borderBrush = Brush.linearGradient(
        colors = listOf(
            Color.White.copy(alpha = if (isDark) 0.58f else 0.94f),
            Color.White.copy(alpha = 0.28f),
            c.rimTint.copy(alpha = 0.82f)
        )
    )

    Row(
        modifier = modifier
            .defaultMinSize(minHeight = 54.dp)
            .clip(shape)
            .background(fillBrush)
            .drawBehind {
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(Color.White.copy(alpha = 0.32f), Color.Transparent),
                        center = Offset(size.width * 0.16f, 0f),
                        radius = size.width * 0.65f
                    ),
                    center = Offset(size.width * 0.16f, 0f),
                    radius = size.width * 0.65f
                )
            }
            .border(BorderStroke(1.4.dp, borderBrush), shape)
            .clickable(role = Role.Button, onClick = onClick)
            .padding(horizontal = 20.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = Color.White,
            modifier = Modifier.size(21.dp)
        )
        Text(
            text = text,
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.SemiBold,
            color = Color.White
        )
    }
}

/**
 * Kompaktowy przycisk akcji (FAB z samą ikoną) w stylu barwionego szkła.
 */
@Composable
fun GlassFab(
    icon: ImageVector,
    contentDescription: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    palette: AuroraPalette = AuroraPalette.DIARY
) {
    val isDark = LocalDarkTheme.current
    val c = auroraColorsFor(palette, isDark)
    val shape = RoundedCornerShape(20.dp)
    val deep1 = lerp(c.orb1, Color(0xFF071110), if (isDark) 0.18f else 0.28f)
    val deep2 = lerp(c.orb2, Color(0xFF071110), if (isDark) 0.22f else 0.30f)

    val fillBrush = Brush.linearGradient(
        colors = listOf(
            deep1.copy(alpha = 0.94f),
            deep2.copy(alpha = 0.88f)
        )
    )
    val borderBrush = Brush.linearGradient(
        colors = listOf(
            Color.White.copy(alpha = if (isDark) 0.58f else 0.94f),
            Color.White.copy(alpha = 0.28f),
            c.rimTint.copy(alpha = 0.82f)
        )
    )

    Box(
        modifier = modifier
            .size(56.dp)
            .clip(shape)
            .background(fillBrush)
            .drawBehind {
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(Color.White.copy(alpha = 0.32f), Color.Transparent),
                        center = Offset(size.width * 0.22f, 0f),
                        radius = size.width * 0.75f
                    ),
                    center = Offset(size.width * 0.22f, 0f),
                    radius = size.width * 0.75f
                )
            }
            .border(BorderStroke(1.4.dp, borderBrush), shape)
            .clickable(role = Role.Button, onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = icon,
            contentDescription = contentDescription,
            tint = Color.White,
            modifier = Modifier.size(24.dp)
        )
    }
}
