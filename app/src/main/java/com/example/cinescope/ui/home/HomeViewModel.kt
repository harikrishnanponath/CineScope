package com.example.cinescope.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cinescope.movie.domain.model.Movie
import com.example.cinescope.movie.domain.repository.MovieRepository
import com.example.cinescope.utils.collectAndHandle
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val movieRepository: MovieRepository
) : ViewModel() {

    private val _homeState = MutableStateFlow(HomeState())
    val homeState = _homeState.asStateFlow()

    init{
        loadHomeData()
    }

    private fun loadHomeData(){
        fetchDiscoverMovies()
        fetchTrendingMovies()
    }

    private fun fetchDiscoverMovies() = viewModelScope.launch {
        movieRepository.fetchDiscoverMovies().collectAndHandle(
            onError = {error->
                _homeState.update {
                    it.copy(isLoading = false, error = error?.message)
                }
            },
            onLoading = {
                _homeState.update {
                    it.copy(isLoading = true, error = null)
                }
            }

        ) { movie ->

            _homeState.update {
                it.copy(isLoading = false, error = null, discoverMovies = movie)
            }
        }
    }

    private fun fetchTrendingMovies() = viewModelScope.launch {
        movieRepository.fetchTrendingMovies().collectAndHandle(
            onError = {error->
                _homeState.update {
                    it.copy(isLoading = false, error = error?.message)
                }
            },
            onLoading = {
                _homeState.update {
                    it.copy(isLoading = true, error = null)
                }
            }

        ) { movie ->

            _homeState.update {
                it.copy(isLoading = false, error = null, trendingMovies = movie)
            }
        }
    }
}

data class HomeState(
    val discoverMovies : List<Movie> = emptyList(),
    val trendingMovies : List<Movie> = emptyList(),
    val error : String? = null,
    val isLoading : Boolean = false
)
