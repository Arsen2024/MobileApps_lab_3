package com.example.lab3_diary_app.ui.list

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import com.example.lab3_diary_app.data.diaryEntries
import com.example.lab3_diary_app.data.emotionColors
import com.example.lab3_diary_app.model.DiaryEntry

@Composable
fun DiaryListScreen(
    diaryEntries: List<DiaryEntry>,
    emotionColors: Map<String, Color>
){
    LazyColumn{
        items(diaryEntries) { entry ->
            val color = emotionColors[entry.emotion] ?: Color.LightGray

            DiaryListItem(entry = entry, emotionColor = color)
        }
    }
}