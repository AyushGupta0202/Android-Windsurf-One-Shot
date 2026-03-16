package spog.krsna.repforge.ui.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.ImeAction
import spog.krsna.repforge.ui.theme.Amber
import spog.krsna.repforge.ui.theme.BackgroundCard
import spog.krsna.repforge.ui.theme.BodyStyle
import spog.krsna.repforge.ui.theme.ShapeCard
import spog.krsna.repforge.ui.theme.TextPrimary
import spog.krsna.repforge.ui.theme.TextSecondary
import spog.krsna.repforge.ui.theme.TextTertiary

@Composable
fun RepForgeTextField(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    placeholder: String = "",
    label: String? = null,
    singleLine: Boolean = true,
    imeAction: ImeAction = ImeAction.Done,
    onImeAction: () -> Unit = {},
    leadingIcon: @Composable (() -> Unit)? = null,
    trailingIcon: @Composable (() -> Unit)? = null,
) {
    OutlinedTextField(
        value         = value,
        onValueChange = onValueChange,
        singleLine    = singleLine,
        textStyle     = BodyStyle,
        shape         = ShapeCard,
        placeholder   = { Text(text = placeholder, style = BodyStyle, color = TextTertiary) },
        label         = label?.let { { Text(it, style = BodyStyle) } },
        leadingIcon   = leadingIcon,
        trailingIcon  = trailingIcon,
        keyboardOptions = KeyboardOptions(imeAction = imeAction),
        keyboardActions = KeyboardActions(
            onDone   = { onImeAction() },
            onSearch = { onImeAction() },
            onGo     = { onImeAction() },
        ),
        colors = OutlinedTextFieldDefaults.colors(
            focusedTextColor      = TextPrimary,
            unfocusedTextColor    = TextPrimary,
            focusedContainerColor = BackgroundCard,
            unfocusedContainerColor = BackgroundCard,
            focusedBorderColor    = Amber,
            unfocusedBorderColor  = TextTertiary,
            cursorColor           = Amber,
            focusedLabelColor     = TextSecondary,
        ),
        modifier = modifier.fillMaxWidth(),
    )
}
