package com.example.flashpulsa.ui.admin

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.flashpulsa.data.DummyData
import com.example.flashpulsa.data.PaymentData

class AdminApprovalActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme { AdminScreen() }
        }
    }
}

@Composable
fun AdminScreen() {
    val context = LocalContext.current
    val transactionList = DummyData.transactionList
    val pendingTransaction = transactionList.lastOrNull { it.status.equals("Pending", ignoreCase = true) }

    Column(
        modifier = Modifier.fillMaxSize().background(Color(0xFFF5F7FF)).padding(20.dp)
    ) {
        Text(text = "Halaman Admin", fontSize = 28.sp, fontWeight = FontWeight.Bold, color = Color(0xFF1565C0))
        Spacer(modifier = Modifier.height(20.dp))
        Text(text = "Persetujuan Pembayaran", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Color.Black)
        Spacer(modifier = Modifier.height(16.dp))

        if (pendingTransaction == null) {
            Box(
                modifier = Modifier.fillMaxWidth().height(100.dp).background(Color(0xFFF0EAEF), shape = RoundedCornerShape(12.dp)).padding(16.dp),
                // KODE YANG BENAR:
                contentAlignment = Alignment.CenterStart
            ) {
                Text(text = "Saat ini tidak ada antrean pembayaran.", color = Color.Gray, fontSize = 15.sp)
            }
        } else {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text(text = "Detail Permintaan", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = Color.DarkGray)
                    Spacer(modifier = Modifier.height(16.dp))
                    HorizontalDivider()
                    Spacer(modifier = Modifier.height(16.dp))

                    Text(text = "Nomor HP: ${pendingTransaction.phone}", fontSize = 16.sp)
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(text = "Operator: ${pendingTransaction.operator}", fontSize = 16.sp)
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(text = "Nominal : Rp ${pendingTransaction.nominal}", fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
                    Spacer(modifier = Modifier.height(24.dp))

                    Button(
                        onClick = {
                            PaymentData.status = "approved"
                            val index = transactionList.indexOf(pendingTransaction)
                            if (index != -1) {
                                transactionList[index] = pendingTransaction.copy(status = "Approved")
                            }
                            Toast.makeText(context, "Pembayaran Berhasil Disetujui!", Toast.LENGTH_SHORT).show()
                        },
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2E7D32)),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text(text = "Setujui Pembayaran", fontSize = 16.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}