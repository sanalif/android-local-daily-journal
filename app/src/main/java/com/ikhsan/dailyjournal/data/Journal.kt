package com.ikhsan.dailyjournal.data

data class Journal(
    val fileName: String,
    val title: String = fileName
)