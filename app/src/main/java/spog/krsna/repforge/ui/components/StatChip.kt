package spog.krsna.repforge.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import spog.krsna.repforge.ui.theme.BackgroundSurface
import spog.krsna.repforge.ui.theme.LabelStyle
import spog.krsna.repforge.ui.theme.ShapeChip
import spog.krsna.repforge.ui.theme.TextSecondary

@Composable
fun StatChip(
    label: String,
    modifier: Modifier = Modifier,
    backgroundColor: Color = BackgroundSurface,
    textColor: Color = TextSecondary,
) {
    Box(
        modifier = modifier
            .background(color = backgroundColor, shape = ShapeChip)
            .padding(horizontal = 10.dp, vertical = 4.dp),
    ) {
        Text(text = label, style = LabelStyle, color = textColor)
    }
}
