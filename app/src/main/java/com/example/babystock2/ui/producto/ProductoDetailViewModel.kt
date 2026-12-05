package com.example.babystock2.ui.producto

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.babystock2.data.repository.ProductoRepository
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class ProductoDetailViewModel(
    private val repository: ProductoRepository
): ViewModel() {

    sealed interface UiEvent{
        data object VolverAtras: UiEvent
    }

    private val _uiEvent = Channel<UiEvent>()
    val uiEvent = _uiEvent.receiveAsFlow()

    private val _uiState = MutableStateFlow(ProductoDetailUiState())
    val uiState: StateFlow<ProductoDetailUiState> = _uiState.asStateFlow()

    fun cargarProducto(id: Int){

        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }

            val result = repository.getProductoById(id)

            result.onSuccess { producto ->
                if(producto != null){
                    _uiState.update { it.copy(isLoading = false, producto = producto) }
                }else{
                    _uiState.update { it.copy(isLoading = false, errorMessage = "Producto no encontrado") }
                }
            }.onFailure {
                _uiState.update { it.copy(isLoading = false, errorMessage = "Error al cargar el producto") }
            }
        }
    }

    fun eliminarProducto(id: Int){
        val productoActual = _uiState.value.producto

        productoActual?.let { productoValido ->
            viewModelScope.launch {
                _uiState.update { it.copy(isLoading = true) }
                val result = repository.deleteProducto(productoValido)
                result.onSuccess {
                    _uiState.update { it.copy(isLoading = false) }
                    _uiEvent.send(UiEvent.VolverAtras)
                }.onFailure {
                    _uiState.update { it.copy(isLoading = false, errorMessage = "Error al eliminar el producto") }
                }
            }
        }
    }

}