package com.example.lab3_diary_app.data

import androidx.compose.ui.graphics.Color.Companion.Blue
import androidx.compose.ui.graphics.Color.Companion.Green
import androidx.compose.ui.graphics.Color.Companion.Yellow
import com.example.lab3_diary_app.model.DiaryEntry

val diaryEntries = listOf(
    DiaryEntry(1, "Навчання Kotlin", "Сьогодні вивчав Compose", "Happy", "26-03-2026"),
    DiaryEntry(2,"Складний день","Було багато завдань","Sad","25-03-2026"),
    DiaryEntry(3,"Прогулянка","Гуляв з друзями","Happy","24-03-2026"),
    DiaryEntry(4,"Спокій","Дивився фільм","Calm","23-03-2026")
)

val tags = setOf(
    "Навчання",
    "Друзі",
    "Фільми",
    "Спорт"
)

val emotionColors = mapOf(
    "Happy" to Yellow,
    "Sad" to Blue,
    "Calm" to Green
)

val happyEntries = diaryEntries.filter { it.emotion == "Happy" }

val sortedEntries = diaryEntries.sortedBy { it.date }