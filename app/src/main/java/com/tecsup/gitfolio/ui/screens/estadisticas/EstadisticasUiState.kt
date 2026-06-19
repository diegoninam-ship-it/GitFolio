package com.tecsup.gitfolio.ui.screens.estadisticas

data class EstadisticasUiState(
    val total:       Int = 0,
    val porExplorar: Int = 0,
    val estudiando:  Int = 0,
    val implementado:Int = 0,
    val lenguajeTop: String = "—",
    val cargando:    Boolean = true
)