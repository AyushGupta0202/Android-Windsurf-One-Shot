package spog.krsna.repforge.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import androidx.compose.material3.Text
import spog.krsna.repforge.ui.theme.Amber
import spog.krsna.repforge.ui.theme.AmberLight
import spog.krsna.repforge.ui.theme.BackgroundSurface
import spog.krsna.repforge.ui.theme.LabelStyle
import spog.krsna.repforge.ui.theme.ShapeChip
import spog.krsna.repforge.ui.theme.TextPrimary
import spog.krsna.repforge.ui.theme.TextSecondary

@Composable
fun RepForgeChip(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val bg     = if (selected) AmberLight else BackgroundSurface
    val text   = if (selected) TextPrimary else TextSecondary
    val border = if (selected) Amber else BackgroundSurface

    Box(
        modifier = modifier
            .clip(ShapeChip)
            .background(bg, ShapeChip)
            .border(1.dp, border, ShapeChip)
            .clickable(onClick = onClick)
            .padding(horizontal = 14.dp, vertical = 8.dp),
    ) {
        Text(text = label, style = LabelStyle, color = text)
    }
}
