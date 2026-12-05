package com.example.babystock2.ui.categoria

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.babystock2.data.repository.CategoriaRepository
import com.example.babystock2.domain.Categoria
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class CategoriaFormViewModel(
    private val repository: CategoriaRepository
): ViewModel() {

    sealed interface CategoriaFormEvent{
        data object VolverAtras: CategoriaFormEvent
    }

    private val _uiEvent = Channel<CategoriaFormEvent>()
    val uiEvent = _uiEvent.receiveAsFlow()
    private val _uiState = MutableStateFlow(CategoriaFormUiState())
    val uiState: StateFlow<CategoriaFormUiState> = _uiState.asStateFlow()


    fun cargarCategoria(id: Int){
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            val result = repository.getCategoriaById(id)
            result.onSuccess { categoriaDetail ->
                if(categoriaDetail != null){
                    _uiState.update { it.copy(
                        id = categoriaDetail.categoria.id,
                        Nombre = categoriaDetail.categoria.Nombre,
                        ColorIcon = categoriaDetail.categoria.ColorIcon,
                        Icon = categoriaDetail.categoria.Icon,
                        isLoading = false
                    ) }
                }else{
                    _uiState.update { it.copy(isLoading = false, errorMessage = "Categoria no encontrada") }
                }
            }.onFailure {
                _uiState.update { it.copy(isLoading = false, errorMessage = "Error al cargar la categoria") }
            }
        }
    }

    fun onNombreChanged(nuevoNombre: String){
        if(nuevoNombre.length <= 30)
        {
            _uiState.update { it.copy(Nombre = nuevoNombre) }
        }
    }

    fun onColorIconChanged(nuevoColorIcon: String){
        _uiState.update { it.copy(ColorIcon = nuevoColorIcon) }
    }

    fun onIconChanged(nuevoIcon: String){
        _uiState.update { it.copy(Icon = nuevoIcon) }
    }

    fun guardarCategoria(){
        val estadoActual = _uiState.value
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }

            val categoriaGuarar = Categoria(
                id = estadoActual.id ?: 0,
                Nombre = estadoActual.Nombre,
                ColorIcon = estadoActual.ColorIcon,
                Icon = estadoActual.Icon
            )

            val result = if(estadoActual.id == null || estadoActual.id == 0){
                repository.insertCategoria(categoriaGuarar)
            }else{
                repository.updateCategoria(categoriaGuarar)
            }

            result.onSuccess {
                _uiState.update { it.copy(isLoading = false)}
                _uiEvent.send(CategoriaFormEvent.VolverAtras)
            }.onFailure {
                _uiState.update { it.copy(isLoading = false, errorMessage = "Error al guardar la categoria") }
            }
        }
    }


}