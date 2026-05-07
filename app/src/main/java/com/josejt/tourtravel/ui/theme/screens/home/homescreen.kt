package com.josejt.tourtravelagency.screens.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Place
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.josejt.tourtravel.Navigation.Routes


@Composable
fun HomeScreen(navController: NavController){

    val darkGreen = Color(0xFF063D31)
    val midGreen = Color(0xFF0E6B55)
    val gold = Color(0xFFFFC857)

    val places = listOf(
        "Maasai Mara Safari",
        "Serengeti Adventure",
        "Diani Beach Tour",
        "Mt Kenya Hiking",
        "Amboseli Wildlife"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF4F7F5))
    ) {

        // Header
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.verticalGradient(
                        listOf(darkGreen, midGreen)
                    )
                )
                .padding(24.dp)
        ) {

            Column {

                Text(
                    text = "Explore Africa",
                    fontSize = 30.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Discover beautiful safaris & adventures",
                    color = Color.White.copy(alpha = 0.85f)
                )

                Spacer(modifier = Modifier.height(20.dp))

                Row(
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {

                    Button(
                        onClick = {
                            navController.navigate(Routes.PROFILE)
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = gold
                        )
                    ) {

                        Text(
                            text = "Profile",
                            color = darkGreen
                        )

                    }

                    OutlinedButton(
                        onClick = {
                            navController.navigate(Routes.ABOUT)
                        }
                    ) {

                        Text(
                            text = "About",
                            color = Color.White
                        )

                    }

                }

            }

        }

        // Tours List
        LazyColumn(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            items(places){ place ->

                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = Color.White
                    ),
                    shape = RoundedCornerShape(20.dp),
                    elevation = CardDefaults.cardElevation(
                        defaultElevation = 4.dp
                    )
                ) {

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        Box(
                            modifier = Modifier
                                .size(55.dp)
                                .background(
                                    Color(0xFFE7F6F0),
                                    RoundedCornerShape(14.dp)
                                ),
                            contentAlignment = Alignment.Center
                        ) {

                            Icon(
                                imageVector = Icons.Outlined.Place,
                                contentDescription = null,
                                tint = midGreen
                            )

                        }

                        Spacer(modifier = Modifier.width(16.dp))

                        Column(
                            modifier = Modifier.weight(1f)
                        ) {

                            Text(
                                text = place,
                                fontWeight = FontWeight.Bold,
                                fontSize = 18.sp,
                                color = darkGreen
                            )

                            Spacer(modifier = Modifier.height(6.dp))

                            Text(
                                text = "Amazing safari experience in Africa",
                                color = Color.Gray
                            )

                        }

                    }

                }

            }

            item {

                Spacer(modifier = Modifier.height(30.dp))

            }

        }

    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun HomePreview(){
    HomeScreen(rememberNavController())
}