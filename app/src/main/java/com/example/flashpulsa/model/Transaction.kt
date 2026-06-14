package com.example.flashpulsa.model

data class Transaction(

    val id: Int,

    val phone: String,

    val operator: String,

    val nominal: String,

    val tanggal: String,

    var status: String

)