package com.example.camisasapp.ui.camisas

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.camisasapp.data.CamisaResponseDto
import com.example.camisasapp.repositories.CamisasRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CamisasViewModel @Inject constructor(
    private val repository: CamisasRepository
) : ViewModel() {

    private val _camisas = MutableStateFlow<List<CamisaResponseDto>>(emptyList())
    val camisas: StateFlow<List<CamisaResponseDto>> = _camisas

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    init {
        loadCamisas()
    }

    fun loadCamisas() {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            try {
                // La primera vez puede tardar si el servidor de Render está "dormido"
                _camisas.value = repository.getAllCamisas()
            } catch (e: Exception) {
                _error.value = "Error al cargar las camisas: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    // Aquí irían las funciones para crear, editar y eliminar,
    // que después de ejecutarse llamarían a loadCamisas() para refrescar.
}
