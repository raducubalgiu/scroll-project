package com.example.scrollproject.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun ScrollableBox() {
    val verticalScroll = rememberScrollState()
    LaunchedEffect(Unit) {
        verticalScroll.animateScrollTo(200)
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.LightGray)
            .height(500.dp)
            .verticalScroll(verticalScroll)
    ) {
        repeat(100) {
            Text("Item $it", modifier = Modifier.padding(2.dp))
        }
    }
}