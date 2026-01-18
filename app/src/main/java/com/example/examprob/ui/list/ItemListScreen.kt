package com.example.examprob.ui.list

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.examprob.data.repository.MovieRepositoryImpl
import com.example.examprob.domain.model.Movie
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import com.example.examprob.R

// Экран отображения списка фильмов из PocketBase

@Composable
fun ItemListScreen() {
    val repository = remember { MovieRepositoryImpl() }

    var movies by remember { mutableStateOf<List<Movie>>(emptyList()) }
    var isLoading by remember { mutableStateOf(true) }
    var error by remember { mutableStateOf<String?>(null) }
    var searchQuery by remember { mutableStateOf("") }

    LaunchedEffect(Unit) {
        try {
            movies = withContext(Dispatchers.IO) {
                repository.getMovies()
            }
        } catch (e: Exception) {
            error = "Ошибка загрузки данных"
        } finally {
            isLoading = false
        }
    }

    // Фильтрация списка по поисковому запросу
    val filteredList = movies.filter {
        it.title.contains(searchQuery, ignoreCase = true) ||
                it.genre.contains(searchQuery, ignoreCase = true) ||
                it.director.contains(searchQuery, ignoreCase = true) ||
                it.country.contains(searchQuery, ignoreCase = true)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Box(
            modifier = Modifier.fillMaxWidth(),
            contentAlignment = Alignment.Center
        ) {
            Text(text = "Каталог фильмов:")
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Поле поиска
        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            label = { Text("Поиск фильмов") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        when {
            isLoading -> {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(text = "Загрузка...")
                }
            }

            error != null -> {
                Text(text = error!!)
            }

            else -> {
                LazyColumn {
                    items(filteredList) { movie ->

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 8.dp),
                        ) {
                            // Постер небольшого размера
                            Image(
                                painter = painterResource(R.drawable.cf3640fd1b8573a15cc06e54e0095460),
                                contentDescription = null,
                                modifier = Modifier
                                    .width(44.dp)  // Уменьшенная ширина
                                    .height(44.dp),     // Уменьшенная высота
                                    contentScale = ContentScale.Crop, // Обрезаем, чтобы сохранить пропорции
                            )

                            Column(modifier = Modifier.weight(1f)) {
                                Text(text = "Название: ${movie.title}")
                                Text(text = "Жанр: ${movie.genre}")
                                Text(text = "Страны: ${movie.country}")
                                Text(text = "Режиссер: ${movie.director}")
                                Text(text = "Рейтинг КиноПоиск: ${movie.ratingKinoPoisk}")
                                Text(text = "Рейтинг IMDB: ${movie.ratingIMDB}")
                                Text(text = "Описание: ${movie.description}")
                            }
                        }

                        Divider(
                            color = Color(0xFF4CBBBF),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 8.dp)
                        )
                    }
                }
            }
        }
    }
}