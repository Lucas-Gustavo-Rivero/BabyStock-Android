package com.example.babystock2.ui.categoria

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.babystock2.data.repository.CategoriaRepository
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class CategoriaDetailViewModel(
    private val repository: CategoriaRepository
): ViewModel() {

    sealed interface UiEvent{
        data object VolverAtras: UiEvent
    }

    private val _uiEvent = Channel<UiEvent>()
    val uiEvent = _uiEvent.receiveAsFlow()

    private val _uiState = MutableStateFlow(CategoriaDetailUiState())
    val uiState: StateFlow<CategoriaDetailUiState> = _uiState.asStateFlow()

    fun cargarCategoria(id: Int){

        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }

            val result = repository.getCategoriaById(id)

            result.onSuccess { categoria ->
                if(categoria != null){
                    _uiState.update { it.copy(categoria = categoria, isLoading = false) }
                }else{
                    _uiState.update { it.copy(isLoading = false, errorMessage = "Categoria no encontrada") }
                }
            }.onFailure {
                _uiState.update { it.copy(isLoading = false, errorMessage = "Error al cargar la categoria") }
            }
        }
    }


    fun eliminarCategoria(id: Int){

        val categoriaActual = _uiState.value.categoria

        categoriaActual?.let { categoriaValida ->
            viewModelScope.launch {
                _uiState.update { it.copy(isLoading = true) }

                val result = repository.deleteCategoria(categoriaValida.categoria)

                result.onSuccess {
                    _uiState.update { it.copy(isLoading = false) }
                    _uiEvent.send(UiEvent.VolverAtras)
                }.onFailure {
                    _uiState.update { it.copy(isLoading = false, errorMessage = "Error al eliminar la categoria") }
                }
            }
        }
    }
}