package com.tecsup.gitfolio.ui.screens.formulario

import com.tecsup.gitfolio.data.remote.dto.GitHubRepoDto

data class FormularioUiState(
    // Campos del formulario
    val nombre:      String  = "",
    val owner:       String  = "",
    val descripcion: String  = "",
    val avatarUrl:   String  = "",
    val lenguaje:    String  = "",
    val estrellas:   Int     = 0,
    val estado:      String  = "Por explorar",
    val notas:       String  = "",

    // Búsqueda en la API
    val queryBusqueda:    String              = "",
    val sugerencias:      List<GitHubRepoDto> = emptyList(),
    val buscando:         Boolean             = false,
    val errorBusqueda:    String              = "",

    // Estado general
    val guardando:    Boolean = false,
    val guardadoOk:   Boolean = false,
    val error:        String  = ""
)