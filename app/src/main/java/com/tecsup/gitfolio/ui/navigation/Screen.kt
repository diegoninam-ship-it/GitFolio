package com.tecsup.gitfolio.ui.navigation

sealed class Screen(val route: String) {
    data object Lista : Screen("lista")
    data object Estadisticas : Screen("estadisticas")

    // Pantallas que reciben argumentos
    data object Detalle : Screen("detalle/{repoId}") {
        fun createRoute(repoId: Int) = "detalle/$repoId"
    }

    data object Formulario : Screen("formulario?repoId={repoId}") {
        fun createRoute(repoId: Int? = null) =
            if (repoId != null) "formulario?repoId=$repoId" else "formulario"
    }
}