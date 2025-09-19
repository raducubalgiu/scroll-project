package com.example.scrollproject.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarDefaults
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.navigation.NavHostController

@Composable
fun BottomBar(navController: NavHostController) {
    var selectedDestination by rememberSaveable { mutableIntStateOf(0) }

    NavigationBar(windowInsets = NavigationBarDefaults.windowInsets) {
        listOf("feed", "inbox", "search", "appointments", "profile").forEachIndexed { index, destination ->
            NavigationBarItem(
                selected = selectedDestination == index,
                onClick = {
                    navController.navigate(route = destination)
                    selectedDestination = index
                },
                icon = {
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = destination
                    )
                },
                label = { Text(destination) }
            )
        }
    }
}