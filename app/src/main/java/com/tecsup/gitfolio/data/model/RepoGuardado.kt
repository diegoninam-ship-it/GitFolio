package com.tecsup.gitfolio.data.model

data class RepoGuardado(
    val id: Int = 0,
    val firestoreId: String = "",
    val nombre: String,
    val owner: String,
    val descripcion: String,
    val avatarUrl: String? = null,
    val lenguaje: String? = null,
    val estrellas: Int = 0,
    val estado: String = Estado.POR_EXPLORAR,
    val notas: String = "",
    val ultimaActividad: Long = System.currentTimeMillis(),
    val uid: String = ""
)  {
    object Estado {
        const val POR_EXPLORAR = "Por explorar"
        const val ESTUDIANDO   = "Estudiando"
        const val IMPLEMENTADO = "Implementado"

        val todos = listOf(POR_EXPLORAR, ESTUDIANDO, IMPLEMENTADO)
    }
}
