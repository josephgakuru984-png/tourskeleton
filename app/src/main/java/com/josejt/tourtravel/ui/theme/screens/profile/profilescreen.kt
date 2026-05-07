package com.josejt.tourtravelagency.screens.profile

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController

@Composable
fun ProfileScreen(navController: NavController){

    val darkGreen = Color(0xFF063D31)
    val midGreen = Color(0xFF0E6B55)
    val lightBg = Color(0xFFF4F7F5)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(lightBg)
    ) {

        // Header
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(darkGreen)
                .padding(vertical = 40.dp),
            contentAlignment = Alignment.Center
        ) {

            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Box(
                    modifier = Modifier
                        .size(100.dp)
                        .clip(CircleShape)
                        .background(midGreen),
                    contentAlignment = Alignment.Center
                ) {

                    Icon(
                        imageVector = Icons.Outlined.Person,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(50.dp)
                    )

                }

                Spacer(modifier = Modifier.height(14.dp))

                Text(
                    text = "Joseph Gakuru",
                    color = Color.White,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = "Safari Explorer",
                    color = Color.White.copy(alpha = 0.8f)
                )

            }

        }

        Spacer(modifier = Modifier.height(20.dp))

        Column(
            modifier = Modifier.padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            ProfileItem(
                icon = Icons.Outlined.Person,
                title = "Edit Profile"
            )

            ProfileItem(
                icon = Icons.Outlined.BookmarkBorder,
                title = "My Bookings"
            )

            ProfileItem(
                icon = Icons.Outlined.FavoriteBorder,
                title = "Saved Tours"
            )

            ProfileItem(
                icon = Icons.Outlined.Settings,
                title = "Settings"
            )

            ProfileItem(
                icon = Icons.Outlined.Info,
                title = "About App"
            )

            ProfileItem(
                icon = Icons.Outlined.Logout,
                title = "Logout"
            )

        }

    }

}

@Composable
fun ProfileItem(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String
){

    Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        modifier = Modifier
            .fillMaxWidth()
            .clickable { }
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = Color(0xFF0E6B55)
            )

            Spacer(modifier = Modifier.width(16.dp))

            Text(
                text = title,
                fontSize = 16.sp,
                modifier = Modifier.weight(1f)
            )

            Icon(
                imageVector = Icons.Outlined.KeyboardArrowRight,
                contentDescription = null
            )

        }

    }

}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun ProfilePreview(){
    ProfileScreen(rememberNavController())
}