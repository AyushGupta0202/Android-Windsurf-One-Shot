package spog.krsna.repforge.ui.theme

import android.app.Activity
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val RepForgeColorScheme = lightColorScheme(
    primary              = Amber,
    onPrimary            = TextPrimary,
    primaryContainer     = AmberLight,
    onPrimaryContainer   = TextPrimary,
    secondary            = SageGreen,
    onSecondary          = TextPrimary,
    secondaryContainer   = SageLight,
    onSecondaryContainer = TextPrimary,
    tertiary             = Lavender,
    onTertiary           = TextPrimary,
    tertiaryContainer    = LavenderLight,
    onTertiaryContainer  = TextPrimary,
    background           = BackgroundBase,
    onBackground         = TextPrimary,
    surface              = BackgroundCard,
    onSurface            = TextPrimary,
    surfaceVariant       = BackgroundSurface,
    onSurfaceVariant     = TextSecondary,
    outline              = TextTertiary,
    error                = LevelAdvanced,
    onError              = TextOnDark,
)

@Composable
fun RepForgeTheme(
    content: @Composable () -> Unit
) {
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = BackgroundBase.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = true
        }
    }

    MaterialTheme(
        colorScheme = RepForgeColorScheme,
        typography  = RepForgeTypography,
        shapes      = RepForgeShapes,
        content     = content,
    )
}