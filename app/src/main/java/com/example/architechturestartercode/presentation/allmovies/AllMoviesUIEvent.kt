package com.example.architechturestartercode.presentation.allmovies

import com.example.architechturestartercode.data.movie.model.Movie

sealed class AllMoviesUIEvent {
    data object Loading : AllMoviesUIEvent()
    data class Success(val movies: List<Movie>) : AllMoviesUIEvent()
    data class Error(val message: String) : AllMoviesUIEvent()
}