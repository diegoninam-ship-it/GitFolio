package com.tecsup.gitfolio.data.remote.api

import com.tecsup.gitfolio.data.remote.dto.GitHubSearchResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface GitHubApiService {

    @GET("search/repositories")
    suspend fun buscarRepositorios(
        @Query("q")       query: String,
        @Query("per_page") perPage: Int = 10,
        @Query("sort")    sort: String = "stars"
    ): GitHubSearchResponse
}