import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.gestures.detectVerticalDragGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection
import androidx.compose.ui.input.nestedscroll.NestedScrollSource
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.IntOffset
import com.example.scrollproject.ui.components.profile.UserProfileInfo
import com.example.scrollproject.ui.components.tabs.AboutTab
import com.example.scrollproject.ui.components.tabs.PostsTab
import com.example.scrollproject.ui.components.tabs.ProductsTab
import com.example.scrollproject.ui.components.tabs.SavesTab
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class, ExperimentalFoundationApi::class)
@Composable
fun UserProfileScreen() {
    val tabs = listOf("Posts", "Products", "Saves", "About")
    val pagerState = rememberPagerState { tabs.size }
    val coroutineScope = rememberCoroutineScope()

    val density = LocalDensity.current

    var collapsibleHeightPx by remember { mutableIntStateOf(0) }
    var tabRowHeightPx by remember { mutableIntStateOf(0) }
    var headerOffsetPx by remember { mutableIntStateOf(0) }

    val currentHeaderHeightDp = with(density) { (collapsibleHeightPx + tabRowHeightPx + headerOffsetPx).toDp() }

    val nestedScrollConnection = remember {
        object : NestedScrollConnection {
            override fun onPreScroll(available: Offset, source: NestedScrollSource): Offset {
                val delta = available.y
                if (delta < 0 && headerOffsetPx > -collapsibleHeightPx) {
                    val oldOffset = headerOffsetPx.toFloat()
                    val newOffset = (oldOffset + delta).coerceAtLeast(-collapsibleHeightPx.toFloat())
                    headerOffsetPx = newOffset.toInt()
                    return Offset(0f, newOffset - oldOffset)
                }
                return Offset.Zero
            }

            override fun onPostScroll(
                consumed: Offset,
                available: Offset,
                source: NestedScrollSource
            ): Offset {
                val delta = available.y
                if (delta > 0 && headerOffsetPx < 0) {
                    val oldOffset = headerOffsetPx.toFloat()
                    val newOffset = (oldOffset + delta).coerceAtMost(0f)
                    headerOffsetPx = newOffset.toInt()
                    return Offset(0f, newOffset - oldOffset)
                }
                return Offset.Zero
            }
        }
    }

    Box(
        modifier =  Modifier
            .fillMaxSize()
            .nestedScroll(nestedScrollConnection),
    ) {
        // Tab content
        HorizontalPager(
            state = pagerState,
            modifier = Modifier.fillMaxSize()
        ) { page ->
            when (page) {
                0 -> { PostsTab(paddingTop = currentHeaderHeightDp) }
                1 -> { ProductsTab(paddingTop = currentHeaderHeightDp) }
                2 -> { SavesTab(paddingTop = currentHeaderHeightDp) }
                3 -> { AboutTab(paddingTop = currentHeaderHeightDp) }
            }
        }

        // Header overlay
        Column(
            modifier = Modifier
                .align(Alignment.TopStart)
                .offset { IntOffset(0, headerOffsetPx) }
                .pointerInput(Unit) {
                    detectVerticalDragGestures { change, dragAmount ->
                        val oldOffset = headerOffsetPx.toFloat()
                        val newOffset = (oldOffset + dragAmount).coerceIn(
                            -collapsibleHeightPx.toFloat(),
                            0f
                        )
                        headerOffsetPx = newOffset.toInt()
                        if (newOffset != oldOffset) {
                            change.consume()
                        }
                    }
                }
        ) {
            // User info header
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .onSizeChanged { size ->
                        collapsibleHeightPx = size.height
                    },
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                UserProfileInfo()
            }

            // TabRow
            TabRow(
                selectedTabIndex = pagerState.currentPage,
                modifier = Modifier
                    .fillMaxWidth()
                    .onSizeChanged { size ->
                        tabRowHeightPx = size.height
                    }
            ) {
                tabs.forEachIndexed { index, title ->
                    Tab(
                        selected = pagerState.currentPage == index,
                        onClick = {
                            coroutineScope.launch {
                                pagerState.animateScrollToPage(index)
                            }
                        },
                        text = { Text(title) }
                    )
                }
            }
        }
    }
}