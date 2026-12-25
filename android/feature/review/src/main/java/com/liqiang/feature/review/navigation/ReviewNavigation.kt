package com.liqiang.feature.review.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import com.liqiang.feature.review.ui.PostReviewScreen
import com.liqiang.feature.review.ui.ReviewSuccessScreen
import kotlinx.serialization.Serializable

/** PSD 4.15 发表评价页 */
@Serializable
data class PostReviewRoute(val orderId: String)

/** PSD 4.16 评价成功反馈页 */
@Serializable
data class ReviewSuccessRoute(val orderId: String)

fun NavGraphBuilder.reviewGraph() {
    composable<PostReviewRoute> { entry ->
        PostReviewScreen(orderId = entry.toRoute<PostReviewRoute>().orderId)
    }
    composable<ReviewSuccessRoute> { entry ->
        ReviewSuccessScreen(orderId = entry.toRoute<ReviewSuccessRoute>().orderId)
    }
}
