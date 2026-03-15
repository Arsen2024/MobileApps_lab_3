package com.example.lab3_diary_app.ui.list

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.lab3_diary_app.model.DiaryEntry

@Composable
fun DiaryListItem(entry: DiaryEntry, emotionColor: Color){
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(12.dp)
            .background(Color.LightGray)
    ){
        Column{
            Text(entry.title, fontWeight = FontWeight.Bold, color = emotionColor)
            Text(entry.content)
            Text(entry.emotion, color = emotionColor)
        }
    }
}