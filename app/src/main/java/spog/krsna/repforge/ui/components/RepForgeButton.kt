package spog.krsna.repforge.ui.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import spog.krsna.repforge.ui.theme.CtaPrimary
import spog.krsna.repforge.ui.theme.CtaPrimaryLabel
import spog.krsna.repforge.ui.theme.CtaSecondary
import spog.krsna.repforge.ui.theme.CtaSecondaryLabel
import spog.krsna.repforge.ui.theme.CtaButtonStyle
import spog.krsna.repforge.ui.theme.ShapePill
import spog.krsna.repforge.ui.theme.TextSecondary

@Composable
fun RepForgePrimaryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    isLoading: Boolean = false,
) {
    Button(
        onClick    = onClick,
        enabled    = enabled && !isLoading,
        shape      = ShapePill,
        colors     = ButtonDefaults.buttonColors(
            containerColor = CtaPrimary,
            contentColor   = CtaPrimaryLabel,
        ),
        modifier = modifier
            .fillMaxWidth()
            .height(52.dp),
    ) {
        if (isLoading) {
            CircularProgressIndicator(
                modifier = Modifier.size(20.dp),
                color    = CtaPrimaryLabel,
                strokeWidth = 2.dp,
            )
        } else {
            Text(text = text, style = CtaButtonStyle)
        }
    }
}

@Composable
fun RepForgeSecondaryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
) {
    Button(
        onClick    = onClick,
        enabled    = enabled,
        shape      = ShapePill,
        colors     = ButtonDefaults.buttonColors(
            containerColor = CtaSecondary,
            contentColor   = CtaSecondaryLabel,
        ),
        modifier = modifier
            .fillMaxWidth()
            .height(52.dp),
    ) {
        Text(text = text, style = CtaButtonStyle)
    }
}

@Composable
fun RepForgeOutlinedButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
) {
    OutlinedButton(
        onClick  = onClick,
        enabled  = enabled,
        shape    = ShapePill,
        colors   = ButtonDefaults.outlinedButtonColors(contentColor = TextSecondary),
        modifier = modifier
            .fillMaxWidth()
            .height(52.dp),
    ) {
        Text(text = text, style = CtaButtonStyle)
    }
}
