package com.josejt.tourtravelagency.screens.about

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController

@Composable
fun About(navController: NavController){

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "TourTravelAgency",
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF063D31)
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "We help travelers discover Africa through wildlife safaris, beach tours and unforgettable adventures.",
            fontSize = 18.sp
        )

    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun AboutPreview(){
    About(rememberNavController())
}