package com.example.architechturestartercode.data.movie

import android.content.Context
import androidx.lifecycle.LiveData
import com.example.architechturestartercode.data.movie.datasource.local.MoviesLocalDataSource
//import com.example.architechturestartercode.data.movie.datasource.remote.MoviesNetworkResponse
import com.example.architechturestartercode.data.movie.datasource.remote.MoviesRemoteDataSource
import com.example.architechturestartercode.data.movie.model.Movie
import com.example.architechturestartercode.data.movie.model.MovieResponse
import com.example.architechturestartercode.presentation.allmovies.AllMoviesUIEvent
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import retrofit2.Response

class MoviesRepository(context: Context) {
    private val remoteDataSource = MoviesRemoteDataSource()
    private val localDataSource = MoviesLocalDataSource(context)

    fun getAllMovies(): Flow<AllMoviesUIEvent> {
        val moviesFlow = flow {
            emit(AllMoviesUIEvent.Loading)
            try {
                val result = remoteDataSource.getAllMovies()
                result
                    .onSuccess { emit(AllMoviesUIEvent.Success(it.results)) }
                    .onFailure { emit(AllMoviesUIEvent.Error(it.message.toString())) }
            } catch (e: Exception) {
                emit(AllMoviesUIEvent.Error(e.message.toString()))
            }
        }
        return moviesFlow
    }


    suspend fun insertMovieToFav(movie: Movie) {
        localDataSource.insertMovie(movie)
    }

    suspend fun deleteMovieFromFav(movie: Movie) {
        localDataSource.deleteMovie(movie)
    }

    fun getAllFavMovies(): Flow<List<Movie>> {
        return localDataSource.getAllMovies()
    }
}

