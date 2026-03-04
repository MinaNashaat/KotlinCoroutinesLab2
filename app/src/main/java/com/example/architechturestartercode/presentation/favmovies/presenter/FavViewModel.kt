package com.example.architechturestartercode.presentation.favmovies.presenter

import android.app.Application
import android.content.Context
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.room.util.copy
import com.example.architechturestartercode.data.movie.MoviesRepository
import com.example.architechturestartercode.data.movie.model.Movie
import com.example.architechturestartercode.presentation.allmovies.presenter.AllMoviesViewModel
import com.example.architechturestartercode.presentation.favmovies.FavouriteUIEvent
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.update
//import com.example.architechturestartercode.presentation.favmovies.view.FavView
import kotlinx.coroutines.launch

class FavViewModel(app: Application) : AndroidViewModel(app) {

    private val moviesRepository = MoviesRepository(app)

    private val _isDeleted = MutableLiveData<Boolean>()
    val isDeleted: LiveData<Boolean>
        get() = _isDeleted

    init{
        getFavMovies()
    }

    private val _uiState = MutableStateFlow<FavouriteUIEvent>(FavouriteUIEvent.Loading)
    val uiState: StateFlow<FavouriteUIEvent> = _uiState.asStateFlow()

    fun getFavMovies() {
        viewModelScope.launch {
            moviesRepository.getAllFavMovies().collect { items ->
                _uiState.value = FavouriteUIEvent.Success(items)
            }
        }
    }

//    private val _uiState = MutableStateFlow<List<Movie>>(emptyList())
//    val uiState: StateFlow<List<Movie>> = _uiState
//
//
//    fun getFavMovies() {
//        viewModelScope.launch {
//            moviesRepository.getAllFavMovies().collect { items ->
//                _uiState.update {items}
//            }
//        }
//    }

    fun deleteFavMovie(movie: Movie) {
        viewModelScope.launch {
            try {
                moviesRepository.deleteMovieFromFav(movie)
                _isDeleted.value = true
            } catch (e: Exception) {
                _isDeleted.value = false
            }
        }
//        moviesRepository.deleteMovieFromFav(movie)
//        favView.onDeleteFromFavSuccess()
    }


    @Suppress("UNCHECKED_CAST")
    class FavMoviesViewModelFactory(private val application: Application) :
        ViewModelProvider.Factory {
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return FavViewModel(application) as T
        }
    }
}

