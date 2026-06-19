package com.tecsup.gitfolio.ui.screens.formulario

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.tecsup.gitfolio.data.local.AppDatabase
import com.tecsup.gitfolio.data.model.RepoGuardado
import com.tecsup.gitfolio.data.remote.dto.GitHubRepoDto
import com.tecsup.gitfolio.data.repository.RepoRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class FormularioViewModel(app: Application) : AndroidViewModel(app) {

    private val repository = RepoRepository(
        AppDatabase.getInstance(app).repoDao()
    )

    private val _uiState = MutableStateFlow(FormularioUiState())
    val uiState: StateFlow<FormularioUiState> = _uiState

    // Carga datos si es modo edición
    fun cargarParaEditar(repoId: Int) {
        viewModelScope.launch {
            val repo = repository.obtenerPorId(repoId) ?: return@launch
            _uiState.value = _uiState.value.copy(
                nombre      = repo.nombre,
                owner       = repo.owner,
                descripcion = repo.descripcion,
                avatarUrl   = repo.avatarUrl ?: "",
                lenguaje    = repo.lenguaje ?: "",
                estrellas   = repo.estrellas,
                estado      = repo.estado,
                notas       = repo.notas
            )
        }
    }

    // Actualiza campos del formulario
    fun onNombreChange(v: String)      { _uiState.value = _uiState.value.copy(nombre = v) }
    fun onDescripcionChange(v: String) { _uiState.value = _uiState.value.copy(descripcion = v) }
    fun onEstadoChange(v: String)      { _uiState.value = _uiState.value.copy(estado = v) }
    fun onNotasChange(v: String)       { _uiState.value = _uiState.value.copy(notas = v) }

    // Búsqueda en GitHub API
    fun onQueryChange(query: String) {
        _uiState.value = _uiState.value.copy(queryBusqueda = query)
        if (query.length < 3) {
            _uiState.value = _uiState.value.copy(sugerencias = emptyList())
            return
        }
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(buscando = true, errorBusqueda = "")
            val result = repository.buscarEnGitHub(query)
            _uiState.value = if (result.isSuccess) {
                _uiState.value.copy(
                    sugerencias = result.getOrDefault(emptyList()),
                    buscando    = false
                )
            } else {
                _uiState.value.copy(
                    buscando     = false,
                    errorBusqueda = "Sin conexión. Puedes ingresar los datos manualmente."
                )
            }
        }
    }

    // Autocompletado al seleccionar sugerencia de la API
    fun seleccionarSugerencia(dto: GitHubRepoDto) {
        _uiState.value = _uiState.value.copy(
            nombre       = dto.fullName,
            owner        = dto.owner.login,
            descripcion  = dto.description ?: "",
            avatarUrl    = dto.owner.avatarUrl,
            lenguaje     = dto.language ?: "",
            estrellas    = dto.stars,
            sugerencias  = emptyList(),
            queryBusqueda = dto.fullName
        )
    }

    // Guardar (crear o actualizar)
    fun guardar(repoId: Int?, onExito: () -> Unit) {
        val s = _uiState.value
        if (s.nombre.isBlank()) {
            _uiState.value = s.copy(error = "El nombre del repositorio es obligatorio")
            return
        }
        viewModelScope.launch {
            _uiState.value = s.copy(guardando = true, error = "")
            val repo = RepoGuardado(
                id          = repoId ?: 0,
                nombre      = s.nombre.trim(),
                owner       = s.owner.trim(),
                descripcion = s.descripcion.trim(),
                avatarUrl   = s.avatarUrl.ifBlank { null },
                lenguaje    = s.lenguaje.ifBlank { null },
                estrellas   = s.estrellas,
                estado      = s.estado,
                notas       = s.notas.trim()
            )
            if (repoId != null) {
                repository.actualizar(repo)
            } else {
                repository.guardar(repo)
            }
            _uiState.value = _uiState.value.copy(guardando = false, guardadoOk = true)
            onExito()
        }
    }
}