package com.example.examprob.data.api

import retrofit2.http.GET

interface PocketBaseApi {
    @GET("api/collections/movies/records")  // поменял items на movies
    suspend fun getMovies(): MovieResponse  // без параметров, как у тебя было
}

