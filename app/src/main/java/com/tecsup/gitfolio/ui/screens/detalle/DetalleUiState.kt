package com.tecsup.gitfolio.ui.screens.detalle

import com.tecsup.gitfolio.data.model.RepoGuardado

data class DetalleUiState(
    val repo:     RepoGuardado? = null,
    val cargando: Boolean       = true,
    val error:    String        = ""
)
