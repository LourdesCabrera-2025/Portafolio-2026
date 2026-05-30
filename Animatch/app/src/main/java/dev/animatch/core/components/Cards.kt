package dev.animatch.core.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import dev.animatch.ui.theme.Outfit

@Composable
fun CardInformation(
    text_data: String,
    text_information: String,
    color: Color,
    containerColor: Color,
    modifier: Modifier = Modifier
) {


    ElevatedCard(
        elevation = CardDefaults.cardElevation(
            defaultElevation = 5.dp
        ),
        modifier = modifier.height(100.dp),
        colors = CardDefaults.cardColors(
            containerColor
        ),


    ) {
        Column(
            modifier = Modifier.fillMaxSize() .padding(15.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            Text(
                text = text_data,
                textAlign = TextAlign.Center,
                color = color,
                fontFamily = Outfit,
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = text_information,
                textAlign = TextAlign.Center,
                color = Color.DarkGray,
                fontFamily = Outfit,
                fontSize = 13.sp,
                fontWeight = FontWeight.Normal
            )
        }
    }
}