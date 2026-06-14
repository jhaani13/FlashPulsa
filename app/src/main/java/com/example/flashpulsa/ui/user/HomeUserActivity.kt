package com.example.flashpulsa.ui.user

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class HomeUserActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {

            HomeUserScreen(

                onTopUpClick = {
                    startActivity(
                        Intent(this, TopUpActivity::class.java)
                    )
                },

                onHistoryClick = {
                    startActivity(
                        Intent(this, HistoryActivity::class.java)
                    )
                }
            )
        }
    }
}

@Composable
fun HomeUserScreen(
    onTopUpClick: () -> Unit,
    onHistoryClick: () -> Unit
) {

    val context = LocalContext.current

    // 🔥 AMBIL USER YANG SEDANG LOGIN
    val session = context.getSharedPreferences(
        "user_session",
        Context.MODE_PRIVATE
    )

    val currentUsername = session.getString(
        "current_user",
        "Pengguna"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {

        Text(
            text = "FlashPulsa",
            fontSize = 26.sp
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Selamat datang 👋",
            fontSize = 16.sp
        )

        Spacer(modifier = Modifier.height(4.dp))

        // 🔥 USERNAME LOGIN
        Text(
            text = currentUsername ?: "Pengguna",
            fontSize = 22.sp
        )

        Spacer(modifier = Modifier.height(24.dp))

        // 🔥 CARD TOP UP
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .height(120.dp)
                .clickable {
                    onTopUpClick()
                }
        ) {

            Column(
                modifier = Modifier.padding(16.dp)
            ) {

                Text(
                    text = "📱 Top Up Pulsa",
                    fontSize = 18.sp
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Isi pulsa dengan cepat"
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // 🔥 CARD HISTORY
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .height(120.dp)
                .clickable {
                    onHistoryClick()
                }
        ) {

            Column(
                modifier = Modifier.padding(16.dp)
            ) {

                Text(
                    text = "📜 Riwayat",
                    fontSize = 18.sp
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Lihat transaksi kamu"
                )
            }
        }
    }
}