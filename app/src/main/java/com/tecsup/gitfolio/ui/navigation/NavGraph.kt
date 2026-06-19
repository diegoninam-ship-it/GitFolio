package com.tecsup.gitfolio.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.tecsup.gitfolio.ui.screens.detalle.DetalleScreen
import com.tecsup.gitfolio.ui.screens.estadisticas.EstadisticasScreen
import com.tecsup.gitfolio.ui.screens.formulario.FormularioScreen
import com.tecsup.gitfolio.ui.screens.lista.ListaScreen

@Composable
fun NavGraph(navController: NavHostController) {
    NavHost(
        navController  = navController,
        startDestination = Screen.Lista.route
    ) {
        // Pantalla 1 — Lista
        composable(Screen.Lista.route) {
            ListaScreen(
                onNuevoRepo   = { navController.navigate(Screen.Formulario.createRoute()) },
                onVerDetalle  = { repoId -> navController.navigate(Screen.Detalle.createRoute(repoId)) },
                onEstadisticas = { navController.navigate(Screen.Estadisticas.route) }
            )
        }

        // Pantalla 2 — Detalle (recibe repoId como argumento)
        composable(
            route     = Screen.Detalle.route,
            arguments = listOf(navArgument("repoId") { type = NavType.IntType })
        ) { backStackEntry ->
            val repoId = backStackEntry.arguments?.getInt("repoId") ?: return@composable
            DetalleScreen(
                repoId   = repoId,
                onEditar = { navController.navigate(Screen.Formulario.createRoute(repoId)) },
                onVolver = { navController.popBackStack() }
            )
        }

        // Pantalla 3 — Formulario (repoId opcional: null = crear, Int = editar)
        composable(
            route     = Screen.Formulario.route,
            arguments = listOf(navArgument("repoId") {
                type     = NavType.IntType
                defaultValue = -1
            })
        ) { backStackEntry ->
            val repoId = backStackEntry.arguments?.getInt("repoId")
                .takeIf { it != -1 }
            FormularioScreen(
                repoId   = repoId,
                onVolver = { navController.popBackStack() }
            )
        }

        // Pantalla 4 — Estadísticas
        composable(Screen.Estadisticas.route) {
            EstadisticasScreen(
                onVolver = { navController.popBackStack() }
            )
        }
    }
}