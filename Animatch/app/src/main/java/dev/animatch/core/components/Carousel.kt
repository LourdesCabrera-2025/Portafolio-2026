package dev.animatch.core.components


import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import dev.animatch.R

@Composable
fun CarouselMatch(
    modifier: Modifier = Modifier
) {

    var selectedChip by remember { mutableStateOf("") }

    val chips = listOf<Pair<String, Int>>(
        Pair("Todos", R.drawable.ic_icon_stars),
        Pair("Viendo", R.drawable.ic_icon_view),
        Pair("Pendiente" , R.drawable.ic_icon_timer ),
        Pair("Visto", R.drawable.ic_icon_checked),
        Pair("Top", R.drawable.ic_icon_top)

    )
    Column(
        modifier = modifier.fillMaxWidth()
            .padding(horizontal = 5.dp)
    ) {
        LazyRow(
            contentPadding = PaddingValues(horizontal = 5.dp),
            horizontalArrangement = Arrangement.spacedBy(5.dp)
        ) {
            items (chips){ (text, iconRes) ->
                ChipAssets(
                    text = text,
                    icon = iconRes,
                    description = text,
                    selected = selectedChip == text,
                    onSelected = {selectedChip = text}
                )
            }
        }
    }
}