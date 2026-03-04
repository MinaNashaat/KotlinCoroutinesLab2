package com.example.architechturestartercode.presentation.allmovies.presenter

import android.app.Application
import android.content.Context
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.architechturestartercode.data.movie.MoviesRepository
import com.example.architechturestartercode.data.movie.model.Movie
import com.example.architechturestartercode.presentation.allmovies.AllMoviesUIEvent
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class AllMoviesViewModel(app: Application) : AndroidViewModel(app) {

    private val moviesRepository = MoviesRepository(app)
    private val _isLoading = mutableStateOf<Boolean>(false)
    val isLoading: State<Boolean>
        get() = _isLoading

    private val _allMovies = mutableStateOf<List<Movie>>(emptyList())
    val allMovies: State<List<Movie>>
        get() = _allMovies

    private val _error = mutableStateOf<String>("")
    val error: State<String>
        get() = _error

    private val _addedToFav = MutableLiveData<Boolean>()
    val addedToFav: LiveData<Boolean>
        get() = _addedToFav

    private val _uiState = MutableStateFlow<AllMoviesUIEvent>(AllMoviesUIEvent.Loading)
    val uiState: StateFlow<AllMoviesUIEvent> = _uiState.asStateFlow()

    init {
        getAllMovies()
    }

    fun getAllMovies() {
        viewModelScope.launch {
            moviesRepository.getAllMovies().collect {
                _uiState.value = it
            }
        }
    }

//    fun getAllMovies() {
//        _isLoading.value = true
//        viewModelScope.launch {
//            val result = moviesRepository.getAllMovies()
//            result.onSuccess {
//                _isLoading.value = false
//                _allMovies.value = it.results
//            }.onFailure {
//                _isLoading.value = false
//                _error.value = it.message.toString()
//            }
//        }
//    }

    fun addToFav(movie: Movie) {
        viewModelScope.launch {
            try {
                moviesRepository.insertMovieToFav(movie)
                _addedToFav.value = true
            } catch (e: Exception) {
                _error.value = e.message.toString()
                _addedToFav.value = false
            }
        }

//        allMoviesView.onAddToFavSuccess()
    }

//    fun openMovieDetails(movie: Movie) {
//        allMoviesView.navigateToDetails(movie)
//    }


}


@Suppress("UNCHECKED_CAST")
class AllMoviesViewModelFactory(private val application: Application) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return AllMoviesViewModel(application) as T
    }
}