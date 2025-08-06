package com.sujanix.teams.screens

import android.widget.Space
import androidx.compose.foundation.Image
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sujanix.teams.R

@Composable
fun ProfileScreen() {
    Box(modifier = Modifier.fillMaxSize()) {
        // Background Image
        Image(
            painter = painterResource(R.drawable.wave),
            contentDescription = "Wave Background",
            modifier = Modifier
                .fillMaxSize()
                .alpha(0.5f),
            contentScale = ContentScale.Crop
        )

        Column(
            modifier = Modifier
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            ProfilePhoto()
            Headings()
            Cards()
        }
    }
}

@Composable
fun ProfilePhoto() {
    Spacer(modifier = Modifier.height(70.dp))
    Image(
        imageVector = Icons.Default.Person,
        contentDescription = "Profile Image",
        modifier = Modifier
            .size(130.dp)
    )
}

@Composable
fun Headings() {
    Text(text = "John Doe", fontSize = 25.sp, textAlign = TextAlign.Center)
    Text(text = "Software Engineer", fontSize = 16.sp, textAlign = TextAlign.Center)
}

@Composable
fun Cards() {
    Spacer(modifier = Modifier.height(16.dp))
    Card(
        modifier = Modifier
            .padding(start = 16.dp, end = 16.dp)
            .fillMaxWidth(),
        elevation = CardDefaults.cardElevation(4.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column (modifier = Modifier
            .padding(16.dp)){
            Text(text = "Email Address", fontSize = 13.sp)
            Row {
                Image(imageVector = Icons.Default.Email, contentDescription = "Email")
                Spacer(modifier = Modifier.height(0.dp).width(10.dp))
                Text(text = "john.doe@example.com")
            }
        }
    }
    Spacer(modifier = Modifier.height(12.dp))
    Card(
        modifier = Modifier
            .padding(start = 16.dp, end = 16.dp)
            .fillMaxWidth(),
        elevation = CardDefaults.cardElevation(4.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column (modifier = Modifier
            .padding(16.dp)){
            Text(text = "Employee ID", fontSize = 13.sp)
            Row {
                Image(imageVector = Icons.Default.Info, contentDescription = "Email")
                Spacer(modifier = Modifier.height(0.dp).width(10.dp))
                Text(text = "EMP1234567890")
            }
        }
    }
    Spacer(modifier = Modifier.height(12.dp))
    Card(
        modifier = Modifier
            .padding(start = 16.dp, end = 16.dp)
            .fillMaxWidth(),
        elevation = CardDefaults.cardElevation(4.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column (modifier = Modifier
            .padding(16.dp)){
            Text(text = "Phone Number", fontSize = 13.sp)
            Row {
                Image(imageVector = Icons.Default.Phone, contentDescription = "Email")
                Spacer(modifier = Modifier.height(0.dp).width(10.dp))
                Text(text = "9876543210")
            }
        }
    }
}
