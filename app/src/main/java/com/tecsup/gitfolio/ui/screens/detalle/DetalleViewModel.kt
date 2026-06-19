package com.tecsup.gitfolio.ui.screens.detalle

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.tecsup.gitfolio.data.local.AppDatabase
import com.tecsup.gitfolio.data.repository.RepoRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class DetalleViewModel(app: Application) : AndroidViewModel(app) {

    private val repository = RepoRepository(
        AppDatabase.getInstance(app).repoDao()
    )

    private val _uiState = MutableStateFlow(DetalleUiState())
    val uiState: StateFlow<DetalleUiState> = _uiState

    fun cargar(repoId: Int) {
        viewModelScope.launch {
            _uiState.value = DetalleUiState(cargando = true)
            val repo = repository.obtenerPorId(repoId)
            _uiState.value = if (repo != null) {
                DetalleUiState(repo = repo, cargando = false)
            } else {
                DetalleUiState(cargando = false, error = "Repositorio no encontrado")
            }
        }
    }
}