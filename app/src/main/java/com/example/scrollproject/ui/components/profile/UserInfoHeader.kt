package com.example.scrollproject.ui.components.profile

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun UserProfileInfo() {
    // Placeholder for user info: avatar, counters, buttons
    Spacer(modifier = Modifier.height(16.dp))
    // Avatar
    Box(
        modifier = Modifier
            .size(80.dp)
            .background(MaterialTheme.colorScheme.primary)
    )
    Spacer(modifier = Modifier.height(8.dp))
    // Counters
    Row {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text("100")
            Text("Posts")
        }
        Spacer(modifier = Modifier.width(16.dp))
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text("1k")
            Text("Followers")
        }
        Spacer(modifier = Modifier.width(16.dp))
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text("500")
            Text("Following")
        }
    }
    Spacer(modifier = Modifier.height(8.dp))
    // Action buttons
    Row {
        Button(onClick = { /* Follow */ }) { Text("Follow") }
        Spacer(modifier = Modifier.width(8.dp))
        Button(onClick = { /* Message */ }) { Text("Message") }
    }
    Spacer(modifier = Modifier.height(16.dp))
}