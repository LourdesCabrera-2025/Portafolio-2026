package dev.animatch.core.components


import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalRippleConfiguration
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import dev.animatch.ui.theme.Outfit

@Composable

fun ChipAssets(
    text: String,
    icon: Int,
    description: String,
    selected : Boolean,
    onSelected: () -> Unit
) {



    val gradient = Brush.linearGradient(
        colors = listOf(Color(0xFFEA67B0), Color(0xFFA15AF0)),
        start = Offset(0f, 0f),
        end = Offset(450f, 0f)
    )

    val backgroundAlpha by animateFloatAsState(
        targetValue = if (selected) 1f else 0f,
        animationSpec = tween (durationMillis = 300),
        label = "chipAlpha"
    )
    val  textColor by animateColorAsState(
        targetValue = if (selected) Color.White  else Color(0xFF1E1833),
        animationSpec = tween(durationMillis = 300),
        label = "chipTextColor"
    )


    CompositionLocalProvider(LocalRippleConfiguration provides null) {
        Box(

            contentAlignment = Alignment.Center,
            modifier = if (selected) {
                Modifier
                    .width(120.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .graphicsLayer(alpha = backgroundAlpha)
                    .background(gradient)

            } else {
                Modifier
                    .width(120.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .border(
                        width = 1.dp,
                        color = Color(0xFFD0C8E0),
                        shape = RoundedCornerShape(10.dp)
                    )
                    .background(Color.White)
            }
        ) {
            FilterChip(
                modifier = Modifier.fillMaxWidth()
                    .align(alignment = Alignment.Center),
                onClick = onSelected,
                label = {
                    Text(
                        text = text,
                        fontFamily = Outfit,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        color = textColor
                    )
                },
                selected = selected,
                leadingIcon = if (selected) {
                    {
                        Icon(
                            painter = painterResource(icon),
                            contentDescription = description,
                            modifier = Modifier.size(FilterChipDefaults.IconSize)
                        )
                    }
                } else {
                    {
                        Icon(
                            painter = painterResource(icon),
                            contentDescription = description,
                            modifier = Modifier.size(FilterChipDefaults.IconSize),
                            tint = Color(0xFF1E1833)
                        )
                    }
                },
                colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = Color.Transparent,
                    containerColor = Color.Transparent,
                    selectedLabelColor = Color.White,
                    labelColor = Color(0xFF1E1833),
                    disabledContainerColor = Color.Transparent,
                    selectedLeadingIconColor = Color.White
                ),
                elevation = FilterChipDefaults.filterChipElevation(
                    elevation = 0.dp,
                    pressedElevation = 0.dp,
                    focusedElevation = 0.dp,
                    hoveredElevation = 0.dp,
                    draggedElevation = 0.dp,
                    disabledElevation = 0.dp
                ),
                border = null
            )
        }
    }
}