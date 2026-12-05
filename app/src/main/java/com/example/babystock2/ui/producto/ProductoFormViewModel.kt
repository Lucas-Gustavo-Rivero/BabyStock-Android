package com.example.babystock2.ui.producto

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.babystock2.data.repository.CategoriaRepository
import com.example.babystock2.data.repository.ProductoRepository
import com.example.babystock2.domain.Producto
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class ProductoFormViewModel(
    private val productoRepository: ProductoRepository,
    private val categoriaRepository: CategoriaRepository
): ViewModel() {

    sealed interface UiEvent{
        data object VolverAtras: UiEvent
    }

    private val _uiEvent = Channel<UiEvent>()
    val uiEvent = _uiEvent.receiveAsFlow()
    private val _userInputState = MutableStateFlow(ProductoFormUiState())
    private val categoriasFlow = categoriaRepository.getCategorias()

    val uiState: StateFlow<ProductoFormUiState> = combine(
        _userInputState,
        categoriasFlow
    ){
        userInput, categorias ->
        userInput.copy(categoriasDisponibles = categorias)
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = ProductoFormUiState()
    )

    fun cargarProducto(id: Int){
        viewModelScope.launch {
            _userInputState.update { it.copy(isLoading = true)  }

            val result = productoRepository.getProductoById(id)

            result.onSuccess { producto ->
                if(producto != null){
                    _userInputState.update {
                        it.copy(
                            id = producto.id,
                            Nombre = producto.Nombre,
                            Descripcion = producto.Descripcion ?: "",
                            Cantidad = producto.Cantidad,
                            Unidad = producto.Unidad,
                            StockMinimo = producto.StockMinimo,
                            Seguimiento = producto.Seguimiento,
                            CategoriaId = producto.categoria?.id,
                            isLoading = false,
                            errorMessage = null
                        )
                    }
                }else{
                    _userInputState.update { it.copy(isLoading = false, errorMessage = "Producto no encontrado") }
                }
            }.onFailure {
                _userInputState.update { it.copy(isLoading = false, errorMessage = "Error al cargar el producto") }
            }
        }
    }

    fun onNombreChanged(nuevoNombre: String){
        if(nuevoNombre.length <= 100){
            _userInputState.update { it.copy(Nombre = nuevoNombre) }
        }
    }

    fun onDescripcionChanged(nuevaDescripcion: String){
        if(nuevaDescripcion.length <= 500){
            _userInputState.update { it.copy(Descripcion = nuevaDescripcion) }
        }
    }

    fun onCantidadChanged(nuevaCantidad: Int){
        if(nuevaCantidad >= 0){
            _userInputState.update { it.copy(Cantidad = nuevaCantidad) }
        }
    }

    fun onStockMinimoChanged(nuevoStockMinimo: Int){
        if(nuevoStockMinimo >= 0){
            _userInputState.update { it.copy(StockMinimo = nuevoStockMinimo) }
        }
    }

    fun onUnidadChanged(nuevaUnidad: com.example.babystock2.data.entity.UnidadMedida){
        _userInputState.update { it.copy(Unidad = nuevaUnidad) }
    }

    fun onSeguimientoChanged(nuevoSeguimiento: Boolean){
        _userInputState.update { it.copy(Seguimiento = nuevoSeguimiento) }
    }

    fun onCategoriaIdChanged(nuevoCategoriaId: Int){
        _userInputState.update { it.copy(CategoriaId = nuevoCategoriaId) }
    }


    fun guardarProducto(){
        val estadoInput = _userInputState.value
        val estadoActual = uiState.value

        viewModelScope.launch {

            if(estadoInput.Nombre.isBlank()){
                _userInputState.update { it.copy(errorMessage = "El nombre del producto es requerido") }
                return@launch
            }

            if(estadoInput.CategoriaId == null || estadoInput.CategoriaId == 0){
                _userInputState.update { it.copy(errorMessage = "La categoria del producto es requerida") }
                return@launch
            }
            _userInputState.update { it.copy(isLoading = true, errorMessage = null) }

            val categoriaListaMatch = estadoActual.categoriasDisponibles.find { it.id == estadoActual.CategoriaId }
            val categoriaDomain = categoriaListaMatch?.let {
                com.example.babystock2.domain.Categoria(
                    id = it.id,
                    Nombre = it.Nombre,
                    ColorIcon = it.ColorIcon,
                    Icon = it.Icon
                )
            }

            val productoGuardar = Producto(
                id = estadoInput.id ?:0,
                Nombre = estadoInput.Nombre,
                Descripcion = estadoInput.Descripcion,
                Cantidad = estadoInput.Cantidad,
                Unidad = estadoInput.Unidad,
                StockMinimo = estadoInput.StockMinimo,
                Seguimiento = estadoInput.Seguimiento,
                categoria = categoriaDomain
            )

            val result = if(estadoInput.id == null || estadoInput.id == 0){
                productoRepository.insertProducto(productoGuardar, estadoInput.CategoriaId)
            }else{
                productoRepository.updateProducto(productoGuardar)
            }

            result.onSuccess {
                _userInputState.update { it.copy(isLoading = false) }
                _uiEvent.send(UiEvent.VolverAtras)
            }.onFailure {
                _userInputState.update { it.copy(isLoading = false, errorMessage = "Error al guardar el producto") }
            }
        }
    }


}