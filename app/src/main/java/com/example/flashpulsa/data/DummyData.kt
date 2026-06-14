package com.example.flashpulsa.data

import androidx.compose.runtime.mutableStateListOf

object DummyData {

    // Balik ke kosongan biar natural sesuai alur aplikasi nyata
    val transactionList = mutableStateListOf<TransaksiBaru>()
}

data class TransaksiBaru(
    val phone: String,
    val operator: String,
    val nominal: String,
    val tanggal: String,
    var status: String
)