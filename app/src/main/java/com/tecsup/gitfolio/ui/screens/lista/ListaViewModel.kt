package com.tecsup.gitfolio.ui.screens.lista

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.tecsup.gitfolio.data.local.AppDatabase
import com.tecsup.gitfolio.data.repository.RepoRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch

class ListaViewModel(app: Application) : AndroidViewModel(app) {

    private val repository = RepoRepository(
        AppDatabase.getInstance(app).repoDao()
    )

    private val _uiState = MutableStateFlow(ListaUiState())
    val uiState: StateFlow<ListaUiState> = _uiState

    init {
        cargarTodos()
    }

    fun cargarTodos() {
        repository.obtenerTodos()
            .onEach { repos ->
                _uiState.value = _uiState.value.copy(repos = repos, cargando = false)
            }
            .launchIn(viewModelScope)
    }

    fun filtrarPorEstado(estado: String?) {
        _uiState.value = _uiState.value.copy(filtroEstado = estado)
        if (estado == null) {
            cargarTodos()
        } else {
            repository.obtenerPorEstado(estado)
                .onEach { repos ->
                    _uiState.value = _uiState.value.copy(repos = repos)
                }
                .launchIn(viewModelScope)
        }
    }

    fun eliminar(repoId: Int) {
        viewModelScope.launch {
            repository.eliminar(repoId)
        }
    }
}