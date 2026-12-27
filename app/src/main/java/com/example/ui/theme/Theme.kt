package com.example.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

@Immutable
data class BenzyExtendedColors(
    val bg: Color,
    val surface: Color,
    val card: Color,
    val ink: Color,
    val muted: Color,
    val line: Color,
    val glass: Color,
    val glassBorder: Color,
    val bannerBg: Color,
    val bannerInk: Color,
    val khqr: Color = KhqrRed,
    val khqrDark: Color = KhqrRedDark,
    val success: Color = SuccessGreen,
    val live: Color = LiveEmerald,
    val star: Color = StarAmber
)

val LocalBenzyColors = staticCompositionLocalOf {
    BenzyExtendedColors(
        bg = BgLight,
        surface = SurfaceLight,
        card = CardLight,
        ink = InkLight,
        muted = MutedLight,
        line = LineLight,
        glass = GlassLight,
        glassBorder = GlassBorderLight,
        bannerBg = BannerBgLight,
        bannerInk = BannerInkLight
    )
}

private val LightColorScheme = lightColorScheme(
    primary = InkLight,
    onPrimary = BgLight,
    secondary = KhqrRed,
    onSecondary = Color.White,
    tertiary = MutedLight,
    background = BgLight,
    onBackground = InkLight,
    surface = SurfaceLight,
    onSurface = InkLight,
    surfaceVariant = CardLight,
    onSurfaceVariant = MutedLight,
    outline = LineLight,
    error = KhqrRed
)

private val DarkColorScheme = darkColorScheme(
    primary = InkDark,
    onPrimary = BgDark,
    secondary = KhqrRed,
    onSecondary = Color.White,
    tertiary = MutedDark,
    background = BgDark,
    onBackground = InkDark,
    surface = SurfaceDark,
    onSurface = InkDark,
    surfaceVariant = CardDark,
    onSurfaceVariant = MutedDark,
    outline = LineDark,
    error = KhqrRed
)

@Composable
fun BenzyShopTheme(
    darkTheme: Boolean,
    isKhmer: Boolean,
    content: @Composable () -> Unit
) {
    val extended = if (darkTheme) {
        BenzyExtendedColors(
            bg = BgDark,
            surface = SurfaceDark,
            card = CardDark,
            ink = InkDark,
            muted = MutedDark,
            line = LineDark,
            glass = GlassDark,
            glassBorder = GlassBorderDark,
            bannerBg = BannerBgDark,
            bannerInk = BannerInkDark
        )
    } else {
        BenzyExtendedColors(
            bg = BgLight,
            surface = SurfaceLight,
            card = CardLight,
            ink = InkLight,
            muted = MutedLight,
            line = LineLight,
            glass = GlassLight,
            glassBorder = GlassBorderLight,
            bannerBg = BannerBgLight,
            bannerInk = BannerInkLight
        )
    }

    CompositionLocalProvider(LocalBenzyColors provides extended) {
        MaterialTheme(
            colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme,
            typography = benzyTypography(isKhmer),
            content = content
        )
    }
}
