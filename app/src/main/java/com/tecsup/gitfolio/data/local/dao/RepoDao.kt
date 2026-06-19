package com.tecsup.gitfolio.data.local.dao

import androidx.room.*
import com.tecsup.gitfolio.data.local.entity.RepoEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface RepoDao {

    // CREATE
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertar(repo: RepoEntity)

    // READ — Flow para que la UI reaccione automáticamente a cambios
    @Query("SELECT * FROM repos ORDER BY ultimaActividad DESC")
    fun obtenerTodos(): Flow<List<RepoEntity>>

    @Query("SELECT * FROM repos WHERE id = :id")
    suspend fun obtenerPorId(id: Int): RepoEntity?

    @Query("SELECT * FROM repos WHERE estado = :estado ORDER BY ultimaActividad DESC")
    fun obtenerPorEstado(estado: String): Flow<List<RepoEntity>>

    // UPDATE
    @Update
    suspend fun actualizar(repo: RepoEntity)

    // DELETE
    @Delete
    suspend fun eliminar(repo: RepoEntity)

    @Query("DELETE FROM repos WHERE id = :id")
    suspend fun eliminarPorId(id: Int)
}