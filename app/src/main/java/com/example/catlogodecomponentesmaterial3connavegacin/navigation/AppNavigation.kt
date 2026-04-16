package com.example.catlogodecomponentesmaterial3connavegacin.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.catlogodecomponentesmaterial3connavegacin.screens.ComponentDetailScreen
import com.example.catlogodecomponentesmaterial3connavegacin.screens.ComponentListScreen

/**
 * Configuración de la navegación de la aplicación.
 */
@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "list") {
        // Pantalla de la lista de componentes
        composable("list") {
            ComponentListScreen(onItemClick = { item ->
                navController.navigate("detail/${item.id}")
            })
        }
        
        // Pantalla de detalle del componente
        composable(
            route = "detail/{componentId}",
            arguments = listOf(navArgument("componentId") { type = NavType.StringType })
        ) { backStackEntry ->
            val componentId = backStackEntry.arguments?.getString("componentId")
            ComponentDetailScreen(
                componentId = componentId,
                onBack = { navController.popBackStack() }
            )
        }
    }
}
