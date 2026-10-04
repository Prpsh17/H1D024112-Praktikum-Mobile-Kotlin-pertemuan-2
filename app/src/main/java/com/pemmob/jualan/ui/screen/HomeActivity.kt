package com.pemmob.jualan.ui.screen

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel // Import untuk fungsi viewModel()
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.pemmob.jualan.ui.screen.DaftarProductScreen
import com.pemmob.jualan.ui.screen.ui.DetailProductScreen // Perbaikan jalur import (tanpa .ui ganda)
import com.pemmob.jualan.ui.screen.HubungiKamiScreen
import com.pemmob.jualan.ui.theme.JualanTheme
import com.pemmob.jualan.ui.viewmodel.ProductViewModel // Import class ProductViewModel

class HomeActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            JualanTheme {
                val navController = rememberNavController()

                // Mendeklarasikan ViewModel pada tingkat aktivitas (Activity level)
                val productViewModel: ProductViewModel = viewModel()

                NavHost(navController = navController, startDestination = "daftar_produk") {
                    composable(route = "daftar_produk") {
                        DaftarProdukScreen(
                            navController = navController,
                            viewModel = productViewModel // Menambahkan parameter viewModel
                        )
                    }
                    composable (
                        route = "detail/{productId}",
                        arguments = listOf(navArgument(name = "productId") {
                            type = NavType.IntType
                        })
                    ) { backStackEntry ->
                        val productId = backStackEntry.arguments?.getInt("productId") ?: 0
                        DetailProductScreen(
                            productId = productId,
                            navController = navController,
                            viewModel = productViewModel // Menambahkan parameter viewModel[cite: 31]
                        )
                    }
                    composable(route = "hubungi_kami") {
                        HubungiKamiScreen(navController = navController)
                    }
                }
            }
        }
    }
}