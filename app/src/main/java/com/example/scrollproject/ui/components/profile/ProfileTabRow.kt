package com.example.scrollproject.ui.components.profile

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.PagerState
import androidx.compose.material3.ShapeDefaults
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch

@Composable
fun ProfileTabRow(pagerState: PagerState) {
    var tabs = listOf("Posts", "Products", "Saves", "About")
    var selectedTabIndex = pagerState.currentPage
    var scope = rememberCoroutineScope()

    TabRow(
        selectedTabIndex = selectedTabIndex,
        indicator = {  tabPositions ->
            Box(
                Modifier
                    .tabIndicatorOffset(tabPositions[selectedTabIndex])
                    .height(2.dp)
                    .padding(horizontal = 20.dp)
                    .background(Color.Black, shape = ShapeDefaults.Large)
            )
        },
    ) {
        tabs.forEachIndexed { index, tab ->
            val isSelected = pagerState.settledPage == index

            Tab(
                modifier = Modifier.padding(vertical = 10.dp),
                selected = isSelected,
                onClick = { scope.launch {
                    pagerState.animateScrollToPage(index)
                } },
            ) {
                Text(tab)
            }
        }
    }
}