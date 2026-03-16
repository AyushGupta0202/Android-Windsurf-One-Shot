package spog.krsna.repforge.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import spog.krsna.repforge.ui.theme.Amber
import spog.krsna.repforge.ui.theme.LabelStyle
import spog.krsna.repforge.ui.theme.SectionTitleStyle
import spog.krsna.repforge.ui.theme.TextPrimary

@Composable
fun SectionHeader(
    title: String,
    modifier: Modifier = Modifier,
    actionLabel: String? = null,
    onAction: (() -> Unit)? = null,
) {
    Row(
        modifier              = modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment     = Alignment.CenterVertically,
    ) {
        Text(text = title, style = SectionTitleStyle, color = TextPrimary)
        if (actionLabel != null && onAction != null) {
            Text(
                text     = actionLabel,
                style    = LabelStyle,
                color    = Amber,
                modifier = Modifier.clickable(onClick = onAction),
            )
        }
    }
}
