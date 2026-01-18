package com.example.examprob.data.repository

import com.example.examprob.data.api.RetrofitClient
import com.example.examprob.domain.model.Movie
import com.example.examprob.domain.repository.MovieRepository

class MovieRepositoryImpl : MovieRepository {
    override suspend fun getMovies(): List<Movie> {
        return RetrofitClient.api.getMovies().items
    }
}