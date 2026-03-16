package spog.krsna.repforge.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import spog.krsna.repforge.domain.model.ProgramExercise
import spog.krsna.repforge.ui.theme.BackgroundSurface
import spog.krsna.repforge.ui.theme.BodyStyle
import spog.krsna.repforge.ui.theme.CardTitleStyle
import spog.krsna.repforge.ui.theme.LabelStyle
import spog.krsna.repforge.ui.theme.ShapeListThumb
import spog.krsna.repforge.ui.theme.StatChipLevel
import spog.krsna.repforge.ui.theme.TextSecondary

@Composable
fun ExerciseListItem(
    programExercise: ProgramExercise,
    exerciseName: String,
    gifUrl: String,
    modifier: Modifier = Modifier,
    trailingContent: @Composable (() -> Unit)? = null,
) {
    Row(
        modifier          = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        AsyncImage(
            model              = gifUrl,
            contentDescription = exerciseName,
            contentScale       = ContentScale.Crop,
            modifier           = Modifier
                .size(56.dp)
                .clip(ShapeListThumb)
                .background(BackgroundSurface),
        )
        Spacer(modifier = Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text     = exerciseName.lowercase().replaceFirstChar { it.uppercase() },
                style    = CardTitleStyle,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
            Spacer(modifier = Modifier.height(4.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                StatChip(
                    label           = "${programExercise.sets}×${programExercise.reps}",
                    backgroundColor = StatChipLevel,
                )
                StatChip(
                    label = "${programExercise.restSeconds}s rest",
                    textColor = TextSecondary,
                )
            }
        }
        trailingContent?.invoke()
    }
}
