package com.tecsup.gitfolio.ui.screens.estadisticas

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.tecsup.gitfolio.data.local.AppDatabase
import com.tecsup.gitfolio.data.model.RepoGuardado
import com.tecsup.gitfolio.data.repository.RepoRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach

class EstadisticasViewModel(app: Application) : AndroidViewModel(app) {

    private val repository = RepoRepository(
        AppDatabase.getInstance(app).repoDao()
    )

    private val _uiState = MutableStateFlow(EstadisticasUiState())
    val uiState: StateFlow<EstadisticasUiState> = _uiState

    init {
        repository.obtenerTodos()
            .onEach { repos ->
                _uiState.value = EstadisticasUiState(
                    total        = repos.size,
                    porExplorar  = repos.count { it.estado == RepoGuardado.Estado.POR_EXPLORAR },
                    estudiando   = repos.count { it.estado == RepoGuardado.Estado.ESTUDIANDO },
                    implementado = repos.count { it.estado == RepoGuardado.Estado.IMPLEMENTADO },
                    lenguajeTop  = repos.groupBy { it.lenguaje }
                        .filterKeys { !it.isNullOrBlank() }
                        .maxByOrNull { it.value.size }
                        ?.key ?: "—",
                    cargando     = false
                )
            }
            .launchIn(viewModelScope)
    }
}