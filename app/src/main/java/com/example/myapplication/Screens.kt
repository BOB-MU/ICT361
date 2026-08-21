package com.example.myapplication

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun HomeScreen() {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text(text = "Welcome to Campus Companion", style = MaterialTheme.typography.headlineMedium)
    }
}

@Composable
fun TimetableScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Weekly Timetable", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(16.dp))
        Text(text = "Monday: Mobile App Dev (09:00 - 12:00)")
        Text(text = "Tuesday: Software Engineering (14:00 - 16:00)")
        Text(text = "Wednesday: Database Systems (10:00 - 12:00)")
    }
}

data class Announcement(val title: String, val content: String)

@Composable
fun NoticesScreen() {
    val announcements = listOf(
        Announcement("Lab 1 Deadline", "Submit your Campus Companion Skeleton by Friday."),
        Announcement("Guest Lecture", "Expert talk on Android XR this Thursday at 14:00."),
        Announcement("Library Hours", "The library will be open 24/7 during exam week."),
        Announcement("New Cafeteria Menu", "Healthy options now available!")
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Notices & Announcements",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 16.dp)
        )
        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(announcements) { notice ->
                Card(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(text = notice.title, style = MaterialTheme.typography.titleMedium)
                        Text(text = notice.content, style = MaterialTheme.typography.bodyMedium)
                    }
                }
            }
        }
    }
}
