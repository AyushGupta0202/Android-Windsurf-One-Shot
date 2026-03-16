package spog.krsna.repforge.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import spog.krsna.repforge.domain.model.Exercise
import spog.krsna.repforge.ui.theme.BackgroundCard
import spog.krsna.repforge.ui.theme.BackgroundSurface
import spog.krsna.repforge.ui.theme.BodyStyle
import spog.krsna.repforge.ui.theme.CardTitleStyle
import spog.krsna.repforge.ui.theme.LabelStyle
import spog.krsna.repforge.ui.theme.ShapeCard
import spog.krsna.repforge.ui.theme.ShapeChip
import spog.krsna.repforge.ui.theme.ShapeListThumb
import spog.krsna.repforge.ui.theme.TextSecondary
import spog.krsna.repforge.ui.theme.TextTertiary

@Composable
fun ExerciseCard(
    exercise: Exercise,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    trailingContent: @Composable (() -> Unit)? = null,
) {
    Card(
        shape    = ShapeCard,
        colors   = CardDefaults.cardColors(containerColor = BackgroundCard),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier  = modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
    ) {
        Row(
            modifier          = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            AsyncImage(
                model             = exercise.gifUrl,
                contentDescription = exercise.name,
                contentScale      = ContentScale.Crop,
                modifier          = Modifier
                    .size(72.dp)
                    .clip(ShapeListThumb)
                    .background(BackgroundSurface),
            )
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text     = exercise.name.lowercase().replaceFirstChar { it.uppercase() },
                    style    = CardTitleStyle,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )
                Spacer(modifier = Modifier.height(4.dp))
                if (exercise.bodyParts.isNotEmpty()) {
                    Text(
                        text  = exercise.bodyParts.joinToString(" · ") {
                            it.lowercase().replaceFirstChar { c -> c.uppercase() }
                        },
                        style = LabelStyle,
                        color = TextSecondary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
                if (exercise.equipments.isNotEmpty()) {
                    Text(
                        text  = exercise.equipments.first()
                            .lowercase().replaceFirstChar { it.uppercase() },
                        style = BodyStyle,
                        color = TextTertiary,
                        maxLines = 1,
                    )
                }
            }
            trailingContent?.invoke()
        }
    }
}
