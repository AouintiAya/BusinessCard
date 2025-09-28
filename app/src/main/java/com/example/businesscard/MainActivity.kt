package com.example.businesscard

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.businesscard.ui.theme.BusinessCardTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            BusinessCardTheme {
                BusinessCard()
            }
        }
    }
}

@Composable
fun BusinessCard() {
    val image = painterResource(R.drawable.android)
    val image1 = painterResource(R.drawable.telephone)
    val image2 = painterResource(R.drawable.partager)
    val image3 = painterResource(R.drawable.cercle__1_)
    Surface(color = Color(0xFFC8E6C9)) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,

        ) {

            Image(
                painter = image,
                contentDescription = null,
                modifier = Modifier.size(200.dp)
            )

            // Nom et titre
            Text(text = "Aya Aouinti", fontSize = 35.sp, modifier = Modifier.padding(bottom = 20.dp))
            Text(text = "Beginner Android Developer", fontSize = 20.sp,    color = Color(0xFF4B5320),
                fontWeight = FontWeight.Bold,modifier = Modifier.padding(bottom = 80.dp))

            // Contacts
            Row(verticalAlignment = Alignment.CenterVertically,modifier = Modifier.padding(bottom = 20.dp)) {
                Image(
                    painter = image1,
                    contentDescription = null,
                    modifier = Modifier.size(30.dp)
                )
                Text(text = "  +216 21 689 315",    color = Color(0xFF4B5320),
                    fontWeight = FontWeight.Bold)
            }

            Row(verticalAlignment = Alignment.CenterVertically,modifier = Modifier.padding(bottom = 20.dp)) {
                Image(
                    painter = image2,
                    contentDescription = null,
                    modifier = Modifier.size(30.dp)
                )
                Text(text = "  @AndroidStudio",color = Color(0xFF4B5320),
                    fontWeight = FontWeight.Bold)
            }

            Row(verticalAlignment = Alignment.CenterVertically) {
                Image(
                    painter = image3,
                    contentDescription = null,
                    modifier = Modifier.size(30.dp)
                )
                Text(text = "  aouintiaya25@gmail.com",color = Color(0xFF4B5320),
                    fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewBusinessCard() {
    BusinessCardTheme {
        BusinessCard()
    }
}






