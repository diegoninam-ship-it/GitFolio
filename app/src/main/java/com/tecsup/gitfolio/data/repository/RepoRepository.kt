package com.tecsup.gitfolio.data.repository

import com.tecsup.gitfolio.data.local.dao.RepoDao
import com.tecsup.gitfolio.data.local.entity.toDomain
import com.tecsup.gitfolio.data.local.entity.toEntity
import com.tecsup.gitfolio.data.model.RepoGuardado
import com.tecsup.gitfolio.data.remote.RetrofitInstance
import com.tecsup.gitfolio.data.remote.dto.GitHubRepoDto
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class RepoRepository(private val dao: RepoDao) {

    // ── CRUD LOCAL (Room) ─────────────────────────────────────────────

    fun obtenerTodos(): Flow<List<RepoGuardado>> =
        dao.obtenerTodos().map { lista -> lista.map { it.toDomain() } }

    fun obtenerPorEstado(estado: String): Flow<List<RepoGuardado>> =
        dao.obtenerPorEstado(estado).map { lista -> lista.map { it.toDomain() } }

    suspend fun obtenerPorId(id: Int): RepoGuardado? =
        dao.obtenerPorId(id)?.toDomain()

    suspend fun guardar(repo: RepoGuardado) =
        dao.insertar(repo.toEntity())

    suspend fun actualizar(repo: RepoGuardado) =
        dao.actualizar(repo.toEntity())

    suspend fun eliminar(id: Int) =
        dao.eliminarPorId(id)

    // ── API GITHUB (Retrofit) ─────────────────────────────────────────

    suspend fun buscarEnGitHub(query: String): Result<List<GitHubRepoDto>> {
        return try {
            val response = RetrofitInstance.api.buscarRepositorios(query)
            Result.success(response.items)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}