package com.tecsup.gitfolio.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "repos")
data class RepoEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val firestoreId: String = "",
    val nombre: String,
    val owner: String,
    val descripcion: String,
    val avatarUrl: String?,
    val lenguaje: String?,
    val estrellas: Int,
    val estado: String,
    val notas: String,
    val ultimaActividad: Long,
    val uid: String = "",
    val sincronizado: Boolean = false
)
