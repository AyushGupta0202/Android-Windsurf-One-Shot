package spog.krsna.repforge.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import spog.krsna.repforge.R

val PoppinsFontFamily = FontFamily(
    Font(R.font.poppins_regular, FontWeight.Normal),
    Font(R.font.poppins_medium, FontWeight.Medium),
    Font(R.font.poppins_semibold, FontWeight.SemiBold),
    Font(R.font.poppins_bold, FontWeight.Bold),
    Font(R.font.poppins_extrabold, FontWeight.ExtraBold),
    Font(R.font.poppins_black, FontWeight.Black),
)

// ── Custom TextStyles (named by design.json scale) ───────────────────────────
val DisplayStyle = TextStyle(
    fontFamily = PoppinsFontFamily,
    fontWeight = FontWeight.ExtraBold,
    fontSize = 36.sp,
    lineHeight = (36 * 1.2).sp,
    letterSpacing = (-0.5).sp,
)

val HeroTitleStyle = TextStyle(
    fontFamily = PoppinsFontFamily,
    fontWeight = FontWeight.Bold,
    fontSize = 28.sp,
    lineHeight = (28 * 1.25).sp,
    letterSpacing = (-0.3).sp,
)

val SectionTitleStyle = TextStyle(
    fontFamily = PoppinsFontFamily,
    fontWeight = FontWeight.Bold,
    fontSize = 20.sp,
    lineHeight = (20 * 1.3).sp,
    letterSpacing = 0.sp,
)

val CardTitleStyle = TextStyle(
    fontFamily = PoppinsFontFamily,
    fontWeight = FontWeight.SemiBold,
    fontSize = 17.sp,
    lineHeight = (17 * 1.35).sp,
    letterSpacing = 0.sp,
)

val BodyStyle = TextStyle(
    fontFamily = PoppinsFontFamily,
    fontWeight = FontWeight.Normal,
    fontSize = 14.sp,
    lineHeight = (14 * 1.5).sp,
    letterSpacing = 0.sp,
)

val LabelStyle = TextStyle(
    fontFamily = PoppinsFontFamily,
    fontWeight = FontWeight.Medium,
    fontSize = 12.sp,
    lineHeight = (12 * 1.4).sp,
    letterSpacing = 0.3.sp,
)

val MicroStyle = TextStyle(
    fontFamily = PoppinsFontFamily,
    fontWeight = FontWeight.Normal,
    fontSize = 11.sp,
    lineHeight = (11 * 1.3).sp,
    letterSpacing = 0.2.sp,
)

val CtaButtonStyle = TextStyle(
    fontFamily = PoppinsFontFamily,
    fontWeight = FontWeight.SemiBold,
    fontSize = 15.sp,
    lineHeight = 15.sp,
    letterSpacing = 0.2.sp,
)

val BadgeStyle = TextStyle(
    fontFamily = PoppinsFontFamily,
    fontWeight = FontWeight.Bold,
    fontSize = 11.sp,
    lineHeight = 11.sp,
    letterSpacing = 0.5.sp,
)

// ── Material 3 Typography mapping ────────────────────────────────────────────
val RepForgeTypography = Typography(
    displayLarge = DisplayStyle,
    displayMedium = DisplayStyle.copy(fontSize = 32.sp),
    displaySmall = DisplayStyle.copy(fontSize = 28.sp),
    headlineLarge = HeroTitleStyle,
    headlineMedium = SectionTitleStyle,
    headlineSmall = SectionTitleStyle.copy(fontSize = 18.sp),
    titleLarge = CardTitleStyle,
    titleMedium = CardTitleStyle.copy(fontSize = 15.sp),
    titleSmall = LabelStyle.copy(fontSize = 13.sp, fontWeight = FontWeight.SemiBold),
    bodyLarge = BodyStyle.copy(fontSize = 16.sp),
    bodyMedium = BodyStyle,
    bodySmall = MicroStyle,
    labelLarge = CtaButtonStyle,
    labelMedium = LabelStyle,
    labelSmall = MicroStyle,
)