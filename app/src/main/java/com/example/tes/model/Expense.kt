package com.example.tes.model

import java.util.*

data class Expense(
    val id: String = UUID.randomUUID().toString(),
    val nama: String,
    val jumlah: Double,
    val kategori: String,
    val tanggal: Date
)