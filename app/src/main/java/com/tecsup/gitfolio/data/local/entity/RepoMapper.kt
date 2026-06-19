package com.tecsup.gitfolio.data.local.entity

import com.tecsup.gitfolio.data.model.RepoGuardado

fun RepoEntity.toDomain(): RepoGuardado = RepoGuardado(
    id             = id,
    firestoreId    = firestoreId,
    nombre         = nombre,
    owner          = owner,
    descripcion    = descripcion,
    avatarUrl      = avatarUrl,
    lenguaje       = lenguaje,
    estrellas      = estrellas,
    estado         = estado,
    notas          = notas,
    ultimaActividad= ultimaActividad,
    uid            = uid
)

fun RepoGuardado.toEntity(): RepoEntity = RepoEntity(
    id             = id,
    firestoreId    = firestoreId,
    nombre         = nombre,
    owner          = owner,
    descripcion    = descripcion,
    avatarUrl      = avatarUrl,
    lenguaje       = lenguaje,
    estrellas      = estrellas,
    estado         = estado,
    notas          = notas,
    ultimaActividad= ultimaActividad,
    uid            = uid
)
