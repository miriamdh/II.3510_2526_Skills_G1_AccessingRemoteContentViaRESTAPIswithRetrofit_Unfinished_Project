package fr.isep.mida.g12_unfinishedproject

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

sealed class UiState {
    object Idle : UiState()
    object Loading : UiState()
    data class Success(val data: List<Post>) : UiState()
    data class Error(val message: String) : UiState()
}

class PostViewModel(private val repo: PostRepository) : ViewModel() {
    private val _state = MutableStateFlow<UiState>(UiState.Idle)
    val state: StateFlow<UiState> = _state

    fun load() {
        // TODO:
        throw UnsupportedOperationException("TODO: implémenter load()")
    }
}
