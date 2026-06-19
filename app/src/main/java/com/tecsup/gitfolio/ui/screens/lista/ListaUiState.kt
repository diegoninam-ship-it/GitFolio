package com.tecsup.gitfolio.ui.screens.lista

import com.tecsup.gitfolio.data.model.RepoGuardado

data class ListaUiState(
    val repos: List<RepoGuardado> = emptyList(),
    val filtroEstado: String?     = null,   // null = todos
    val cargando: Boolean         = false
)