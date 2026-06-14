package com.example.flashpulsa.ui.user

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.QrCode
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class QrisPaymentActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val phone = intent.getStringExtra("phone") ?: ""
        val nominal = intent.getStringExtra("nominal") ?: ""

        setContent {

            QrisPaymentScreen(

                nominal = nominal,

                onSuccess = {

                    val intent = Intent(
                        this,
                        PaymentSuccessActivity::class.java
                    )

                    intent.putExtra(
                        "phone",
                        phone
                    )

                    intent.putExtra(
                        "nominal",
                        nominal
                    )

                    startActivity(intent)

                    finish()
                }
            )
        }
    }
}

@Composable
fun QrisPaymentScreen(
    nominal: String,
    onSuccess: () -> Unit
) {

    Box(

        modifier = Modifier
            .fillMaxSize()
            .background(

                brush = Brush.verticalGradient(

                    listOf(
                        Color(0xFF4A90E2),
                        Color(0xFF1E88E5)
                    )
                )
            )

    ) {

        Column(

            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),

            horizontalAlignment =
                Alignment.CenterHorizontally,

            verticalArrangement =
                Arrangement.Center

        ) {

            Text(

                text = "Pembayaran QRIS",

                color = Color.White,

                fontSize = 30.sp,

                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(

                text = "Scan QR Code di bawah ini",

                color = Color.White.copy(alpha = 0.9f),

                fontSize = 16.sp
            )

            Spacer(modifier = Modifier.height(30.dp))

            Card(

                modifier = Modifier
                    .fillMaxWidth()
                    .height(350.dp),

                shape = RoundedCornerShape(28.dp),

                colors = CardDefaults.cardColors(
                    containerColor = Color.White
                )

            ) {

                Column(

                    modifier = Modifier
                        .fillMaxSize()
                        .padding(24.dp),

                    horizontalAlignment =
                        Alignment.CenterHorizontally,

                    verticalArrangement =
                        Arrangement.Center

                ) {

                    Icon(

                        Icons.Default.QrCode,

                        contentDescription = "",

                        modifier = Modifier.size(180.dp),

                        tint = Color.Black
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    Text(
                        text = "Total Pembayaran",
                        color = Color.Gray
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(

                        text = "Rp $nominal",

                        fontSize = 28.sp,

                        fontWeight = FontWeight.Bold,

                        color = Color(0xFF1E88E5)
                    )
                }
            }

            Spacer(modifier = Modifier.height(40.dp))

            Button(

                onClick = {
                    onSuccess()
                },

                modifier = Modifier
                    .fillMaxWidth()
                    .height(58.dp),

                shape = RoundedCornerShape(20.dp),

                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.White
                )

            ) {

                Text(

                    text = "Saya Sudah Bayar",

                    color = Color(0xFF1E88E5),

                    fontWeight = FontWeight.Bold,

                    fontSize = 16.sp
                )
            }
        }
    }
}