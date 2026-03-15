package com.example.lab3_diary_app.model

data class DiaryEntry(
    val id: Int,
    val title: String,
    val content: String,
    val emotion: String,
    val date: String
)
