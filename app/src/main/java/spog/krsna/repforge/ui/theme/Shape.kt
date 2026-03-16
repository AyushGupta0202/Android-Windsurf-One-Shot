package spog.krsna.repforge.ui.theme

import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.ui.unit.dp

// ── Corner radius tokens from design.json ────────────────────────────────────
val RadiusScreen      = 40.dp
val RadiusCard        = 20.dp
val RadiusCardLarge   = 24.dp
val RadiusButton      = 999.dp
val RadiusChip        = 10.dp
val RadiusBadge       = 6.dp
val RadiusListThumb   = 12.dp
val RadiusMinimum     = 8.dp

val ShapeCard         = RoundedCornerShape(RadiusCard)
val ShapeCardLarge    = RoundedCornerShape(RadiusCardLarge)
val ShapePill         = RoundedCornerShape(RadiusButton)
val ShapeChip         = RoundedCornerShape(RadiusChip)
val ShapeBadge        = RoundedCornerShape(RadiusBadge)
val ShapeListThumb    = RoundedCornerShape(RadiusListThumb)
val ShapeMinimum      = RoundedCornerShape(RadiusMinimum)
val ShapeCircle       = CircleShape

// ── Material 3 Shapes mapping ────────────────────────────────────────────────
val RepForgeShapes = Shapes(
    extraSmall = ShapeBadge,
    small      = ShapeChip,
    medium     = ShapeCard,
    large      = ShapeCardLarge,
    extraLarge = RoundedCornerShape(RadiusScreen),
)
