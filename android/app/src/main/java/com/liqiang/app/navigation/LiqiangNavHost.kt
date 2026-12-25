package com.liqiang.app.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import com.liqiang.feature.auth.navigation.authGraph
import com.liqiang.feature.discovery.navigation.ListingRoute
import com.liqiang.feature.discovery.navigation.SearchRoute
import com.liqiang.feature.discovery.navigation.HomeRoute
import com.liqiang.feature.discovery.navigation.discoveryGraph
import com.liqiang.feature.messaging.navigation.ChatRoute
import com.liqiang.feature.messaging.navigation.messagingGraph
import com.liqiang.feature.payment.navigation.paymentGraph
import com.liqiang.feature.profile.navigation.profileGraph
import com.liqiang.feature.review.navigation.reviewGraph
import com.liqiang.feature.seller.navigation.sellerGraph
import com.liqiang.feature.selling.navigation.sellingGraph
import com.liqiang.feature.transaction.navigation.transactionGraph

@Composable
fun LiqiangNavHost(
    navController: NavHostController,
    modifier: Modifier = Modifier,
) {
    NavHost(
        navController = navController,
        startDestination = HomeRoute,
        modifier = modifier,
    ) {
        discoveryGraph(
            onListingClick = { id -> navController.navigate(ListingRoute(id)) },
            onSearchClick = { navController.navigate(SearchRoute(query = "")) },
        )
        sellingGraph()
        messagingGraph(
            onChatClick = { peerId -> navController.navigate(ChatRoute(peerId)) },
        )
        transactionGraph()
        reviewGraph()
        sellerGraph()
        profileGraph()
        authGraph()
        paymentGraph()
    }
}
