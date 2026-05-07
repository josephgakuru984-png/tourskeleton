package com.josejt.tourtravelagency.screens.splash

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Explore
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.josejt.tourtravel.Navigation.Routes


@Composable
fun Splash(navController: NavController){

    val darkGreen = Color(0xFF063D31)
    val midGreen = Color(0xFF0E6B55)
    val gold = Color(0xFFFFC857)

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        darkGreen,
                        midGreen
                    )
                )
            )
    ){

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            // Logo Box
            Box(
                modifier = Modifier
                    .size(120.dp)
                    .clip(RoundedCornerShape(30.dp))
                    .background(gold),
                contentAlignment = Alignment.Center
            ){

                Icon(
                    imageVector = Icons.Outlined.Explore,
                    contentDescription = null,
                    tint = darkGreen,
                    modifier = Modifier.size(60.dp)
                )

            }

            Spacer(modifier = Modifier.height(30.dp))

            Text(
                text = "TourTravelAgency",
                color = Color.White,
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "Discover African Safaris,\nWildlife & Adventure",
                color = Color.White.copy(alpha = 0.85f),
                fontSize = 16.sp,
                textAlign = TextAlign.Center,
                lineHeight = 24.sp
            )

            Spacer(modifier = Modifier.height(50.dp))

            Button(
                onClick = {
                    navController.navigate(Routes.LOGIN)
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(55.dp),
                shape = RoundedCornerShape(18.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = gold
                )
            ) {

                Text(
                    text = "Get Started",
                    color = darkGreen,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )

            }

        }

    }

}

@Composable
@Preview(
    showBackground = true,
    showSystemUi = true
)
fun SplashPreview(){
    Splash(rememberNavController())
}