package com.liqiang.feature.discovery.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid
import androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells
import androidx.compose.foundation.lazy.staggeredgrid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.liqiang.core.ui.component.ListingCard
import com.liqiang.core.ui.component.ListingCardData
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/** 骨架期 UI 状态（M2 换 Paging 数据流，见技术方案 §6.1）。 */
data class HomeUiState(
    val loading: Boolean = true,
    val cards: List<ListingCardData> = emptyList(),
)

@HiltViewModel
class HomeViewModel @Inject constructor() : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    init {
        // 骨架演示假数据；接入 :core:data 后由 ListingRepository.feed() 驱动
        _uiState.value = HomeUiState(
            loading = false,
            cards = listOf(
                ListingCardData(
                    id = "demo-1",
                    title = "九成新机械键盘 87 键青轴",
                    priceYuan = "129",
                    coverUrl = null,
                    sellerAvatarUrl = null,
                    distanceText = "1.2km",
                ),
                ListingCardData(
                    id = "demo-2",
                    title = "北欧风实木小边桌，搬家急出",
                    priceYuan = "45",
                    coverUrl = null,
                    sellerAvatarUrl = null,
                    distanceText = "850m",
                ),
            ),
        )
    }
}

/**
 * 首页 · 方案 A（PSD 4.1）：顶部搜索栏（M2 接扫码/拍照搜图）+ 非对称瀑布流。
 */
@Composable
fun HomeDiscoveryScreen(
    onListingClick: (String) -> Unit,
    onSearchClick: () -> Unit,
    viewModel: HomeViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LazyVerticalStaggeredGrid(
        columns = StaggeredGridCells.Fixed(2),
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(12.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        verticalItemSpacing = 10.dp,
    ) {
        item(key = "search_bar") {
            FakeSearchBar(onClick = onSearchClick)
        }
        items(
            items = uiState.cards,
            key = { it.id },
        ) { card ->
            ListingCard(data = card, onClick = { onListingClick(card.id) })
        }
    }
}

@Composable
private fun FakeSearchBar(onClick: () -> Unit) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(24.dp),
        color = MaterialTheme.colorScheme.surfaceVariant,
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Icon(
                imageVector = Icons.Default.Search,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "搜你想要的好物",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}
