package com.abhinav.ridanai.theme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

object RidanColors {
    val Black = Color(0xFF000000)
    val Ink = Color(0xFF0B1220)
    val DarkSurface = Color(0xFF151B2A)
    val White = Color(0xFFFFFFFF)
    val SurfaceSubtle = Color(0xFFF9FAFB)
    val KeyboardKeyNeutral = Color(0xFFD1D5DB)
    val MutedSlate = Color(0xFFE9EBEF)
    val InkSecondaryText = Color(0xFF4B5563)
    val InkCoolMuted = Color(0xFF64748B)
    val InkMutedLight = Color(0xFFA4ABBE)

    val WarmSand = Color(0xFFF3EEE6)
    val MintSage = Color(0xFFDDF3E6)
    val SoftPeach = Color(0xFFFCE9E1)
    val SoftSky = Color(0xFFE6EFF6)
    val SoftButter = Color(0xFFFBF1D9)
    val SoftMeadow = Color(0xFFE8F1E6)
    val SoftMintGlow = Color(0xFFE1F2E5)

    val Emerald = Color(0xFF2E9E6B)
    val EmeraldDark = Color(0xFF006C44)
    val EmeraldBright = Color(0xFF71DBA2)
    val PenaltyRed = Color(0xFFDC2626)
    val PenaltyRedDark = Color(0xFF93000B)
    val StreakAmber = Color(0xFFD99A00)
    val StreakAmberDark = Color(0xFF5F4100)

    const val GlowHighAlpha = 0.90f
    const val GlowDefaultAlpha = 0.85f
    const val GlowSubtleAlpha = 0.70f

    val Ink75 = Ink.copy(alpha = 0.75f)
    val Ink72 = Ink.copy(alpha = 0.72f)
    val Ink70 = Ink.copy(alpha = 0.70f)
    val Ink65 = Ink.copy(alpha = 0.65f)
    val Ink60 = Ink.copy(alpha = 0.60f)
    val Ink45 = Ink.copy(alpha = 0.45f)
    val Ink40 = Ink.copy(alpha = 0.40f)
    val Ink24 = Ink.copy(alpha = 0.24f)
    val Ink22 = Ink.copy(alpha = 0.22f)
    val Ink20 = Ink.copy(alpha = 0.20f)
    val Ink15 = Ink.copy(alpha = 0.15f)
    val Ink12 = Ink.copy(alpha = 0.12f)
    val Ink10 = Ink.copy(alpha = 0.10f)
    val Ink08 = Ink.copy(alpha = 0.08f)
    val Ink06 = Ink.copy(alpha = 0.06f)

    val White95 = White.copy(alpha = 0.95f)
    val White88 = White.copy(alpha = 0.88f)
    val White85 = White.copy(alpha = 0.85f)
    val White72 = White.copy(alpha = 0.72f)
    val White66 = White.copy(alpha = 0.66f)
    val White45 = White.copy(alpha = 0.45f)

    val MintSage35 = MintSage.copy(alpha = 0.35f)
    val Emerald30 = Emerald.copy(alpha = 0.30f)
    val Emerald28 = Emerald.copy(alpha = 0.28f)
    val StreakAmber35 = StreakAmber.copy(alpha = 0.35f)
    val StreakAmber24 = StreakAmber.copy(alpha = 0.24f)
    val PenaltyRed16 = PenaltyRed.copy(alpha = 0.16f)
    val InkCoolMuted24 = InkCoolMuted.copy(alpha = 0.24f)

    val DarkCardBorder = White.copy(alpha = 0.12f)
    val DarkCardSurfaceElevated = White.copy(alpha = 0.06f)
    val DarkScrim = Black.copy(alpha = 0.65f)
    val DarkTextSecondary = White.copy(alpha = 0.72f)
    val DarkTextMuted = White.copy(alpha = 0.56f)
    val DarkGlowEmerald = Emerald.copy(alpha = 0.16f)
    val DarkGlowEmeraldSoft = Emerald.copy(alpha = 0.14f)
    val DarkGlowAmber = StreakAmber.copy(alpha = 0.16f)
    val DarkGlowAmberSoft = StreakAmber.copy(alpha = 0.14f)
    val DarkGlowSky = SoftSky.copy(alpha = 0.12f)
}

@Immutable
data class RidanExtendedColors(
    val canvasIntroAutoplay: Color,
    val canvasIntroFeedLock: Color,
    val canvasIntroPause: Color,
    val canvasIntroProgress: Color,
    val canvasIntroPenalty: Color,
    val canvasIntroWelcome: Color,
    val canvasFeedSelection: Color,
    val canvasReasonLimits: Color,
    val canvasCommitment: Color,
    val canvasGuardSetup: Color,
    val glowIntroAutoplay: Color,
    val glowIntroPause: Color,
    val glowIntroProgress: Color,
    val glowFeedSelection: Color,
    val glowReasonLimits: Color,
    val glowCommitment: Color,
    val glowGuardSetup: Color,
    val ink: Color,
    val inkSecondary: Color,
    val inkMuted: Color,
    val inkSubtle: Color,
    val inkDisabled: Color,
    val inkMutedLight: Color,
    val cardSurface: Color,
    val cardSurfaceSelected: Color,
    val cardSurfaceSubtle: Color,
    val cardBorder: Color,
    val cardBorderSelected: Color,
    val cardBorderActive: Color,
    val sheetSurface: Color,
    val sheetScrim: Color,
    val sheetHandle: Color,
    val inputSurface: Color,
    val divider: Color,
    val pillNeutralSurface: Color,
    val pillNeutralText: Color,
    val pillActiveSurface: Color,
    val pillActiveText: Color,
    val pillSuccessSurface: Color,
    val pillSuccessText: Color,
    val buttonPrimarySurface: Color,
    val buttonPrimaryContent: Color,
    val buttonDisabledSurface: Color,
    val buttonDisabledContent: Color,
    val buttonSecondarySurface: Color,
    val buttonSecondaryBorder: Color,
    val toggleTrackActive: Color,
    val toggleTrackInactive: Color,
    val toggleThumb: Color,
    val progressActive: Color,
    val progressInactive: Color,
    val emerald: Color,
    val emeraldDark: Color,
    val emeraldBright: Color,
    val penaltyRed: Color,
    val penaltyRedDark: Color,
    val streakAmber: Color,
    val streakAmberDark: Color,
    val badgeSand: Color,
    val badgePeach: Color,
    val badgeSky: Color,
    val badgeButter: Color,
    val badgeMint: Color,
    val shadowTint: Color
)

val RidanLightExtendedColors = RidanExtendedColors(
    canvasIntroAutoplay = RidanColors.WarmSand,
    canvasIntroFeedLock = RidanColors.MintSage,
    canvasIntroPause = RidanColors.SoftPeach,
    canvasIntroProgress = RidanColors.SoftSky,
    canvasIntroPenalty = RidanColors.SoftButter,
    canvasIntroWelcome = RidanColors.SoftMeadow,
    canvasFeedSelection = RidanColors.WarmSand,
    canvasReasonLimits = RidanColors.SoftPeach,
    canvasCommitment = RidanColors.SoftSky,
    canvasGuardSetup = RidanColors.SoftButter,
    glowIntroAutoplay = RidanColors.MintSage.copy(alpha = RidanColors.GlowDefaultAlpha),
    glowIntroPause = RidanColors.SoftButter.copy(alpha = RidanColors.GlowHighAlpha),
    glowIntroProgress = RidanColors.MintSage.copy(alpha = RidanColors.GlowHighAlpha),
    glowFeedSelection = RidanColors.SoftMintGlow.copy(alpha = RidanColors.GlowDefaultAlpha),
    glowReasonLimits = RidanColors.SoftSky.copy(alpha = RidanColors.GlowDefaultAlpha),
    glowCommitment = RidanColors.SoftButter.copy(alpha = RidanColors.GlowDefaultAlpha),
    glowGuardSetup = RidanColors.SoftMeadow.copy(alpha = RidanColors.GlowDefaultAlpha),
    ink = RidanColors.Ink,
    inkSecondary = RidanColors.Ink72,
    inkMuted = RidanColors.InkSecondaryText,
    inkSubtle = RidanColors.Ink65,
    inkDisabled = RidanColors.Ink40,
    inkMutedLight = RidanColors.InkMutedLight,
    cardSurface = RidanColors.White72,
    cardSurfaceSelected = RidanColors.White88,
    cardSurfaceSubtle = RidanColors.White66,
    cardBorder = RidanColors.Ink08,
    cardBorderSelected = RidanColors.Ink22,
    cardBorderActive = RidanColors.Emerald,
    sheetSurface = RidanColors.White95,
    sheetScrim = RidanColors.Ink40,
    sheetHandle = RidanColors.Ink20,
    inputSurface = RidanColors.SurfaceSubtle,
    divider = RidanColors.Ink10,
    pillNeutralSurface = RidanColors.Ink06,
    pillNeutralText = RidanColors.Ink75,
    pillActiveSurface = RidanColors.Ink,
    pillActiveText = RidanColors.White,
    pillSuccessSurface = RidanColors.MintSage,
    pillSuccessText = RidanColors.EmeraldDark,
    buttonPrimarySurface = RidanColors.Ink,
    buttonPrimaryContent = RidanColors.White,
    buttonDisabledSurface = RidanColors.Ink24,
    buttonDisabledContent = RidanColors.White85,
    buttonSecondarySurface = RidanColors.White,
    buttonSecondaryBorder = RidanColors.Ink15,
    toggleTrackActive = RidanColors.Ink,
    toggleTrackInactive = RidanColors.Ink12,
    toggleThumb = RidanColors.White,
    progressActive = RidanColors.Ink,
    progressInactive = RidanColors.Ink12,
    emerald = RidanColors.Emerald,
    emeraldDark = RidanColors.EmeraldDark,
    emeraldBright = RidanColors.EmeraldBright,
    penaltyRed = RidanColors.PenaltyRed,
    penaltyRedDark = RidanColors.PenaltyRedDark,
    streakAmber = RidanColors.StreakAmber,
    streakAmberDark = RidanColors.StreakAmberDark,
    badgeSand = RidanColors.WarmSand,
    badgePeach = RidanColors.SoftPeach,
    badgeSky = RidanColors.SoftSky,
    badgeButter = RidanColors.SoftButter,
    badgeMint = RidanColors.MintSage,
    shadowTint = RidanColors.Ink08
)

val RidanDarkExtendedColors = RidanExtendedColors(
    canvasIntroAutoplay = RidanColors.Ink,
    canvasIntroFeedLock = RidanColors.Ink,
    canvasIntroPause = RidanColors.Ink,
    canvasIntroProgress = RidanColors.Ink,
    canvasIntroPenalty = RidanColors.Ink,
    canvasIntroWelcome = RidanColors.Ink,
    canvasFeedSelection = RidanColors.Ink,
    canvasReasonLimits = RidanColors.Ink,
    canvasCommitment = RidanColors.Ink,
    canvasGuardSetup = RidanColors.Ink,
    glowIntroAutoplay = RidanColors.DarkGlowEmerald,
    glowIntroPause = RidanColors.DarkGlowAmber,
    glowIntroProgress = RidanColors.DarkGlowEmerald,
    glowFeedSelection = RidanColors.DarkGlowEmerald,
    glowReasonLimits = RidanColors.DarkGlowSky,
    glowCommitment = RidanColors.DarkGlowAmberSoft,
    glowGuardSetup = RidanColors.DarkGlowEmeraldSoft,
    ink = RidanColors.White,
    inkSecondary = RidanColors.DarkTextSecondary,
    inkMuted = RidanColors.InkMutedLight,
    inkSubtle = RidanColors.DarkTextMuted,
    inkDisabled = RidanColors.White45,
    inkMutedLight = RidanColors.InkMutedLight,
    cardSurface = RidanColors.DarkSurface,
    cardSurfaceSelected = RidanColors.DarkCardSurfaceElevated,
    cardSurfaceSubtle = RidanColors.DarkSurface,
    cardBorder = RidanColors.DarkCardBorder,
    cardBorderSelected = RidanColors.White45,
    cardBorderActive = RidanColors.EmeraldBright,
    sheetSurface = RidanColors.DarkSurface,
    sheetScrim = RidanColors.DarkScrim,
    sheetHandle = RidanColors.White45,
    inputSurface = RidanColors.DarkCardSurfaceElevated,
    divider = RidanColors.DarkCardBorder,
    pillNeutralSurface = RidanColors.DarkCardSurfaceElevated,
    pillNeutralText = RidanColors.DarkTextSecondary,
    pillActiveSurface = RidanColors.White,
    pillActiveText = RidanColors.Ink,
    pillSuccessSurface = RidanColors.EmeraldDark,
    pillSuccessText = RidanColors.EmeraldBright,
    buttonPrimarySurface = RidanColors.White,
    buttonPrimaryContent = RidanColors.Ink,
    buttonDisabledSurface = RidanColors.DarkCardSurfaceElevated,
    buttonDisabledContent = RidanColors.DarkTextMuted,
    buttonSecondarySurface = RidanColors.DarkSurface,
    buttonSecondaryBorder = RidanColors.DarkCardBorder,
    toggleTrackActive = RidanColors.EmeraldBright,
    toggleTrackInactive = RidanColors.DarkCardBorder,
    toggleThumb = RidanColors.Ink,
    progressActive = RidanColors.White,
    progressInactive = RidanColors.DarkCardBorder,
    emerald = RidanColors.EmeraldBright,
    emeraldDark = RidanColors.Emerald,
    emeraldBright = RidanColors.EmeraldBright,
    penaltyRed = RidanColors.PenaltyRed,
    penaltyRedDark = RidanColors.PenaltyRedDark,
    streakAmber = RidanColors.StreakAmber,
    streakAmberDark = RidanColors.StreakAmberDark,
    badgeSand = RidanColors.WarmSand,
    badgePeach = RidanColors.SoftPeach,
    badgeSky = RidanColors.SoftSky,
    badgeButter = RidanColors.SoftButter,
    badgeMint = RidanColors.MintSage,
    shadowTint = RidanColors.DarkScrim
)

val RidanLightColorScheme = lightColorScheme(
    primary = RidanColors.Ink,
    onPrimary = RidanColors.White,
    primaryContainer = RidanColors.MintSage,
    onPrimaryContainer = RidanColors.EmeraldDark,
    secondary = RidanColors.Emerald,
    onSecondary = RidanColors.White,
    secondaryContainer = RidanColors.SoftMintGlow,
    onSecondaryContainer = RidanColors.EmeraldDark,
    tertiary = RidanColors.StreakAmber,
    onTertiary = RidanColors.White,
    tertiaryContainer = RidanColors.SoftButter,
    onTertiaryContainer = RidanColors.StreakAmberDark,
    background = RidanColors.WarmSand,
    onBackground = RidanColors.Ink,
    surface = RidanColors.White,
    onSurface = RidanColors.Ink,
    surfaceVariant = RidanColors.SurfaceSubtle,
    onSurfaceVariant = RidanColors.InkSecondaryText,
    outline = RidanColors.Ink15,
    outlineVariant = RidanColors.Ink08,
    error = RidanColors.PenaltyRed,
    onError = RidanColors.White,
    errorContainer = RidanColors.SoftPeach,
    onErrorContainer = RidanColors.PenaltyRedDark,
    scrim = RidanColors.Ink40
)

val RidanDarkColorScheme = darkColorScheme(
    primary = RidanColors.White,
    onPrimary = RidanColors.Ink,
    primaryContainer = RidanColors.EmeraldDark,
    onPrimaryContainer = RidanColors.EmeraldBright,
    secondary = RidanColors.EmeraldBright,
    onSecondary = RidanColors.Ink,
    secondaryContainer = RidanColors.DarkSurface,
    onSecondaryContainer = RidanColors.EmeraldBright,
    tertiary = RidanColors.StreakAmber,
    onTertiary = RidanColors.Ink,
    tertiaryContainer = RidanColors.DarkSurface,
    onTertiaryContainer = RidanColors.SoftButter,
    background = RidanColors.Ink,
    onBackground = RidanColors.White,
    surface = RidanColors.DarkSurface,
    onSurface = RidanColors.White,
    surfaceVariant = RidanColors.DarkSurface,
    onSurfaceVariant = RidanColors.InkMutedLight,
    outline = RidanColors.DarkCardBorder,
    outlineVariant = RidanColors.DarkCardSurfaceElevated,
    error = RidanColors.PenaltyRed,
    onError = RidanColors.White,
    errorContainer = RidanColors.PenaltyRedDark,
    onErrorContainer = RidanColors.SoftPeach,
    scrim = RidanColors.DarkScrim
)

val LocalRidanColors = staticCompositionLocalOf { RidanLightExtendedColors }
