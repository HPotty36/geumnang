package com.geumnang.app.ui.theme

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color

// Day Mode: Unbleached Hanji Paper & Sumi Ink (inspired by Daygram & Korean stationery)
val PaperGround = Color(0xFFF4F2EC)
val PaperSurface = Color(0xFFFAF9F5)
val PaperMuted = Color(0xFFEBE7DD)
val InkPrimary = Color(0xFF1C1B18)
val InkSecondary = Color(0xFF57544C)
val InkTertiary = Color(0xFF888378)
val PaperHairline = Color(0xFFDCD6C9)
val SealVermilion = Color(0xFFA42B24)
val SealVermilionSoft = Color(0x1AA42B24)

// Night Mode: Sumi Paper for 2 AM Quiet Reading (zero neon, low-glare contrast)
val NightGround = Color(0xFF141413)
val NightSurface = Color(0xFF1C1B19)
val NightMuted = Color(0xFF252420)
val NightInkPrimary = Color(0xFFECE8DF)
val NightInkSecondary = Color(0xFFA8A397)
val NightInkTertiary = Color(0xFF767166)
val NightHairline = Color(0xFF2F2D28)
val NightSealVermilion = Color(0xFFC84A3F)
val NightSealVermilionSoft = Color(0x26C84A3F)

@Immutable
data class GeumnangPalette(
    val isDark: Boolean,
    val ground: Color,
    val surface: Color,
    val muted: Color,
    val inkPrimary: Color,
    val inkSecondary: Color,
    val inkTertiary: Color,
    val hairline: Color,
    val seal: Color,
    val sealSoft: Color,
)

val DayPalette = GeumnangPalette(
    isDark = false,
    ground = PaperGround,
    surface = PaperSurface,
    muted = PaperMuted,
    inkPrimary = InkPrimary,
    inkSecondary = InkSecondary,
    inkTertiary = InkTertiary,
    hairline = PaperHairline,
    seal = SealVermilion,
    sealSoft = SealVermilionSoft,
)

val NightPalette = GeumnangPalette(
    isDark = true,
    ground = NightGround,
    surface = NightSurface,
    muted = NightMuted,
    inkPrimary = NightInkPrimary,
    inkSecondary = NightInkSecondary,
    inkTertiary = NightInkTertiary,
    hairline = NightHairline,
    seal = NightSealVermilion,
    sealSoft = NightSealVermilionSoft,
)

/**
 * Five traditional Korean natural-dyed silk colors for the pouches.
 * Each dye owns a distinct fabric ground, woven sheen highlight, cord tone, and paper label band.
 */
enum class SilkDye(
    val displayName: String,
    val fabric: Color,
    val fabricDeep: Color,
    val weaveSheen: Color,
    val cord: Color,
    val bandPaper: Color,
    val bandInk: Color,
    val bandSubInk: Color,
) {
    INDIGO(
        displayName = "쪽빛",
        fabric = Color(0xFF233443),
        fabricDeep = Color(0xFF1A2835),
        weaveSheen = Color(0xFF344B60),
        cord = Color(0xFFD0C9BA),
        bandPaper = Color(0xFFF5F2EA),
        bandInk = Color(0xFF1B1C1E),
        bandSubInk = Color(0xFF5A5D62),
    ),
    PINE(
        displayName = "송엽",
        fabric = Color(0xFF2B3E34),
        fabricDeep = Color(0xFF203028),
        weaveSheen = Color(0xFF3C5548),
        cord = Color(0xFFD0CCB9),
        bandPaper = Color(0xFFF4F3EC),
        bandInk = Color(0xFF1B1E1C),
        bandSubInk = Color(0xFF58605B),
    ),
    OCHRE(
        displayName = "황토",
        fabric = Color(0xFF6B4F34),
        fabricDeep = Color(0xFF553D27),
        weaveSheen = Color(0xFF836343),
        cord = Color(0xFFE0D6C4),
        bandPaper = Color(0xFFF7F3EA),
        bandInk = Color(0xFF211C17),
        bandSubInk = Color(0xFF665C50),
    ),
    PLUM(
        displayName = "자단",
        fabric = Color(0xFF4D2B33),
        fabricDeep = Color(0xFF3B1F26),
        weaveSheen = Color(0xFF643943),
        cord = Color(0xFFD9CCC8),
        bandPaper = Color(0xFFF6F1EC),
        bandInk = Color(0xFF201A1B),
        bandSubInk = Color(0xFF635558),
    ),
    CHARCOAL(
        displayName = "먹빛",
        fabric = Color(0xFF282725),
        fabricDeep = Color(0xFF1E1D1B),
        weaveSheen = Color(0xFF3A3835),
        cord = Color(0xFFC9C4B8),
        bandPaper = Color(0xFFF3F0E8),
        bandInk = Color(0xFF1C1B18),
        bandSubInk = Color(0xFF5D5A52),
    );
}
