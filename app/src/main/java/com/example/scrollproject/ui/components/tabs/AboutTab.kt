package com.example.scrollproject.ui.components.tabs

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp

@Composable
fun AboutTab(paddingTop: Dp) {
    LazyColumn(modifier = Modifier
        .padding(top = paddingTop)
    ) {
        items(1000) {
            Text(
                modifier = Modifier.fillMaxWidth(),
                text = "About tab"
            )
        }
    }
}