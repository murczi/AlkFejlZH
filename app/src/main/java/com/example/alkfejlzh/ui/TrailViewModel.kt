package com.example.alkfejlzh.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.alkfejlzh.model.Trail
import com.example.alkfejlzh.repository.TrailRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class TrailViewModel(private val repository: TrailRepository) : ViewModel() {

    private val _trails = MutableStateFlow<List<Trail>>(emptyList())
    val trails: StateFlow<List<Trail>> = _trails.asStateFlow()

    private val _favoriteTrails = MutableStateFlow<List<Trail>>(emptyList())
    val favoriteTrails: StateFlow<List<Trail>> = _favoriteTrails.asStateFlow()

    init {
        viewModelScope.launch {
            _trails.value = repository.getTrails()
        }

        viewModelScope.launch {
            repository.getFavoriteTrails().collectLatest { 
                _favoriteTrails.value = it
            }
        }
    }

    fun isFavorite(trail: Trail): Boolean {
        return favoriteTrails.value.any { it.id == trail.id }
    }

    suspend fun getTrailById(id: Long): Trail? {
        return repository.getTrailById(id)
    }

    fun toggleFavorite(trail: Trail) {
        viewModelScope.launch {
            if (isFavorite(trail)) {
                repository.deleteTrail(trail)
            } else {
                repository.saveTrail(trail)
            }
        }
    }
}

class TrailViewModelFactory(private val repository: TrailRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(TrailViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return TrailViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}