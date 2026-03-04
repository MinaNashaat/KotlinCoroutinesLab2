package com.example.architechturestartercode.presentation.favmovies

import com.example.architechturestartercode.data.movie.model.Movie

public sealed class FavouriteUIEvent {
    data object Loading : FavouriteUIEvent()
    data class Success(val movies: List<Movie>) : FavouriteUIEvent()

}