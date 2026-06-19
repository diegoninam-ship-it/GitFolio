package com.tecsup.gitfolio.data.remote.dto

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class GitHubSearchResponse(
    @Json(name = "items") val items: List<GitHubRepoDto>
)

@JsonClass(generateAdapter = true)
data class GitHubRepoDto(
    @Json(name = "id")               val id: Int,
    @Json(name = "full_name")        val fullName: String,
    @Json(name = "name")             val name: String,
    @Json(name = "description")      val description: String?,
    @Json(name = "stargazers_count") val stars: Int,
    @Json(name = "language")         val language: String?,
    @Json(name = "owner")            val owner: OwnerDto
)

@JsonClass(generateAdapter = true)
data class OwnerDto(
    @Json(name = "login")      val login: String,
    @Json(name = "avatar_url") val avatarUrl: String
)