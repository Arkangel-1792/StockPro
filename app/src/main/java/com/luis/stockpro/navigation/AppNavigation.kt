package com.luis.stockpro.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.luis.stockpro.screens.CatalogoScreen
import com.luis.stockpro.screens.EditarScreen
import com.luis.stockpro.screens.LoginScreen
import com.luis.stockpro.screens.ReporteScreen
import com.luis.stockpro.viewmodel.StockViewModel

// Navegación principal de la aplicación
@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val stockViewModel: StockViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = "login"
    ) {
        composable("login") {
            LoginScreen(
                onIngresar = { nombre ->
                    navController.navigate("catalogo/$nombre")
                }
            )
        }

        composable(
            route = "catalogo/{nombre}",
            arguments = listOf(
                navArgument("nombre") {
                    type = NavType.StringType
                }
            )
        ) { backStackEntry ->

            val nombre = backStackEntry.arguments?.getString("nombre") ?: "Operario"

            CatalogoScreen(
                nombreOperario = nombre,
                viewModel = stockViewModel,
                onProductoClick = { productoId ->
                    navController.navigate("editar/$productoId")
                },
                onReporteClick = {
                    navController.navigate("reporte")
                }
            )
        }

        composable(
            route = "editar/{productoId}",
            arguments = listOf(
                navArgument("productoId") {
                    type = NavType.IntType
                }
            )
        ) { backStackEntry ->

            val productoId = backStackEntry.arguments?.getInt("productoId") ?: 0

            EditarScreen(
                productoId = productoId,
                viewModel = stockViewModel,
                onGuardarVolver = {
                    navController.popBackStack()
                }
            )
        }

        composable("reporte") {
            ReporteScreen(
                viewModel = stockViewModel,
                onVolver = {
                    navController.popBackStack()
                }
            )
        }
    }
}
