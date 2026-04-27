package com.nordstore.app.ui

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.nordstore.app.ui.screens.*

object Routes {
    const val HOME = "home"
    const val PRODUCTS = "products?category={category}"
    const val PRODUCT_DETAIL = "product/{productId}"
    const val CART = "cart"
    const val CHECKOUT = "checkout"
    const val ORDER_CONFIRMATION = "confirmation/{orderId}/{email}"
    const val SEARCH = "search"

    fun products(category: String? = null) = if (category != null) "products?category=$category" else "products"
    fun productDetail(id: String) = "product/$id"
    fun orderConfirmation(orderId: String, email: String) = "confirmation/$orderId/${java.net.URLEncoder.encode(email, "UTF-8")}"
}

@Composable
fun NordStoreNavGraph() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = Routes.HOME) {

        composable(Routes.HOME) {
            HomeScreen(
                onNavigateToProducts = { category -> navController.navigate(Routes.products(category)) },
                onNavigateToProduct = { id -> navController.navigate(Routes.productDetail(id)) },
                onNavigateToCart = { navController.navigate(Routes.CART) },
                onNavigateToSearch = { navController.navigate(Routes.SEARCH) }
            )
        }

        composable(
            route = "products?category={category}",
            arguments = listOf(navArgument("category") { type = NavType.StringType; defaultValue = "all"; nullable = true })
        ) { backStackEntry ->
            val category = backStackEntry.arguments?.getString("category")
            ProductListScreen(
                initialCategory = category,
                onNavigateToProduct = { id -> navController.navigate(Routes.productDetail(id)) },
                onNavigateToCart = { navController.navigate(Routes.CART) },
                onBack = { navController.popBackStack() }
            )
        }

        composable(
            route = "product/{productId}",
            arguments = listOf(navArgument("productId") { type = NavType.StringType })
        ) { backStackEntry ->
            val productId = backStackEntry.arguments?.getString("productId") ?: ""
            ProductDetailScreen(
                productId = productId,
                onNavigateToProduct = { id ->
                    navController.navigate(Routes.productDetail(id)) {
                        popUpTo(Routes.productDetail(id)) { inclusive = true }
                    }
                },
                onNavigateToCart = { navController.navigate(Routes.CART) },
                onBack = { navController.popBackStack() }
            )
        }

        composable(Routes.CART) {
            CartScreen(
                onNavigateToProduct = { id -> navController.navigate(Routes.productDetail(id)) },
                onNavigateToCheckout = { navController.navigate("checkout") },
                onBack = { navController.popBackStack() }
            )
        }

        composable("checkout") {
            CheckoutScreen(
                onOrderPlaced = { orderId, email ->
                    navController.navigate(Routes.orderConfirmation(orderId, email)) {
                        popUpTo(Routes.HOME) { inclusive = false }
                    }
                },
                onBack = { navController.popBackStack() }
            )
        }

        composable(
            route = "confirmation/{orderId}/{email}",
            arguments = listOf(
                navArgument("orderId") { type = NavType.StringType },
                navArgument("email") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val orderId = backStackEntry.arguments?.getString("orderId") ?: ""
            val email = java.net.URLDecoder.decode(backStackEntry.arguments?.getString("email") ?: "", "UTF-8")
            OrderConfirmationScreen(
                orderId = orderId,
                email = email,
                onContinueShopping = {
                    navController.navigate(Routes.products()) { popUpTo(Routes.HOME) { inclusive = false } }
                },
                onBackToHome = {
                    navController.navigate(Routes.HOME) { popUpTo(Routes.HOME) { inclusive = true } }
                }
            )
        }

        composable(Routes.SEARCH) {
            SearchScreen(
                onNavigateToProduct = { id -> navController.navigate(Routes.productDetail(id)) },
                onBack = { navController.popBackStack() }
            )
        }
    }
}
