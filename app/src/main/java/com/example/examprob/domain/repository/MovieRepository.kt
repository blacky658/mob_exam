package com.example.examprob.domain.repository

import com.example.examprob.domain.model.Movie

interface MovieRepository {
    suspend fun getMovies(): List<Movie>  // возвращает List<Movie>
}