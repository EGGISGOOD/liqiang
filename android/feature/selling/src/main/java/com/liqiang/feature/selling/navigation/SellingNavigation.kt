package com.liqiang.feature.selling.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import com.liqiang.feature.selling.ui.CreateListingForm
import com.liqiang.feature.selling.ui.SetPriceDetails
import kotlinx.serialization.Serializable

// 技术方案 §5：发布入口弹窗为底部导航内嵌 Dialog，无独立路由

/** PSD 4.6 创建商品表单 */
@Serializable
data object CreateListingRoute

/** PSD 4.7 价格设置页 */
@Serializable
data class SetPriceRoute(val draftId: String)

fun NavGraphBuilder.sellingGraph() {
    composable<CreateListingRoute> { CreateListingForm() }
    composable<SetPriceRoute> { entry ->
        SetPriceDetails(draftId = entry.toRoute<SetPriceRoute>().draftId)
    }
}
