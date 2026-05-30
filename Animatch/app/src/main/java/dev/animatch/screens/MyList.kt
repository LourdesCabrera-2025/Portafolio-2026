package dev.animatch.screens


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Movie
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import dev.animatch.R
import dev.animatch.core.components.CardInformation
import dev.animatch.core.components.CarouselMatch
import dev.animatch.core.components.UserInterface
import dev.animatch.ui.theme.Outfit


@Composable
fun MyList() {

    Scaffold(
        containerColor = Color(0xFFFAF7FF)
    ) { innerPadding ->

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 24.dp)
                    .verticalScroll(rememberScrollState())
            ) {

                Row(
                    modifier = Modifier.padding(top = 10.dp)
                ) {
                    Text(
                        modifier = Modifier.padding(top = 10.5.dp),
                        text = buildAnnotatedString {
                            withStyle(SpanStyle(Color(0xFF1E1833))) {
                                append("ANI")
                            }
                            withStyle(SpanStyle(Color(0xFFFF6B9D))) {
                                append("MATCH")
                            }
                        },
                        fontFamily = Outfit,
                        fontWeight = FontWeight.Bold,
                        fontSize = 24.sp
                    )

                    Spacer(modifier = Modifier.weight(1f))

                    UserInterface()

                }

                Row(
                    modifier = Modifier.padding(top = 10.dp),
                ) {
                    Text(
                        text = "Buenas tardes, Kira",
                        fontSize = 16.sp,
                        fontFamily = Outfit,
                        fontWeight = FontWeight.Thin,
                        color = Color.DarkGray
                    )
                }

                Row {

                    Text(
                        text = buildAnnotatedString {
                            withStyle(SpanStyle(Color(0xFF1E1833))) {
                                append("Tu ")
                            }
                            withStyle(
                                SpanStyle(
                                    brush = Brush.linearGradient(
                                        colors = listOf(
                                            Color(0xFFEA67B0),
                                            Color(0xFFA15AF0)
                                        ),
                                        start = Offset(0f, 0f),
                                        end = Offset(450f, 0f)
                                    )
                                )
                            ) {
                                append("Coleción ")
                            }
                            withStyle(SpanStyle(Color(0xFF1E1833))) {
                                append("de animes")
                            }
                        },
                        fontFamily = Outfit,
                        fontSize = 30.sp,
                        fontWeight = FontWeight.ExtraBold
                    )
                }
                Spacer(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color(0xFFF1EEED))
                        .height(1.5.dp)
                        .padding(top = 18.dp)
                )

                Row(
                    modifier = Modifier
                        .padding(top = 20.dp)
                        .fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    CardInformation(
                        modifier = Modifier.weight(1f),
                        text_data = "3",
                        text_information = "VIENDO",
                        color = Color(0xFFFF6B9D),
                        containerColor = Color(0xFFFFE0ED)
                    )

                    CardInformation(
                        modifier = Modifier.weight(1f),
                        text_data = "2",
                        text_information = "PENDIENTE",
                        color = Color(0xFFA15AF0),
                        containerColor = Color(0xFFEDE0FF),
                    )

                    CardInformation(
                        modifier = Modifier.weight(1f),
                        text_data = "2",
                        text_information = "VISTO",
                        color = Color(0xFF5DDBB4),
                        containerColor = Color(0xFFD6F7EE),
                    )
                }
                Row(
                    modifier = Modifier.padding(top = 20.dp)
                        .fillMaxWidth()
                ) {
                    CarouselMatch()
                }
                Row(
                    modifier = Modifier.padding(top = 20.dp)
                        .fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically

                ) {
                    Icon(
                        imageVector = Icons.Filled.Movie,
                        contentDescription = "movie",
                        Modifier.size(40.dp)
                    )
                    Text(
                        modifier = Modifier.padding(start = 5.dp),
                        text = "Viendo ahora",
                        fontSize = 18.sp,
                        fontFamily = Outfit,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF1E1833)
                    )

                    Spacer(modifier = Modifier.width(160.dp))
                    Text(
                        modifier = Modifier.padding(top = 4.dp),
                        text = "Ver todo",
                        fontSize =  12.sp,
                        fontFamily = Outfit,
                        fontWeight = FontWeight.Medium,
                        color = Color(0xFF9B59F5)
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth()
                    ) {

                    }
                }
            }
        }
    }

}