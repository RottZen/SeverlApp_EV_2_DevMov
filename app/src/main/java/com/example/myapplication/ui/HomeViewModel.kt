package com.example.severlapp_cenamad.ui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.severlapp_cenamad.models.LineaInvestigacion
import com.example.severlapp_cenamad.models.Proyecto
import com.example.severlapp_cenamad.repository.Repository
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class HomeViewModel : ViewModel() {

    var texto by mutableStateOf("")
        private set
    var lineas by mutableStateOf<List<LineaInvestigacion>>(emptyList())
        private set
    var proyectos by mutableStateOf<List<Proyecto>>(emptyList())
        private set
    var cargando by mutableStateOf(false)
        private set
    var error by mutableStateOf<String?>(null)
        private set

    private var todasLasLineas: List<LineaInvestigacion> = emptyList()
    private var busquedaJob: Job? = null

    init { cargar() }

    fun cargar() {
        viewModelScope.launch {
            cargando = true
            error = null
            Repository.getLineas()
                .onSuccess { todasLasLineas = it; lineas = it }
                .onFailure { error = "No se pudo conectar con el servidor" }
            Repository.buscarProyectos("")
                .onSuccess { proyectos = it }
                .onFailure { error = "No se pudo conectar con el servidor" }
            cargando = false
        }
    }

    fun onTextoChange(nuevo: String) {
        texto = nuevo
        lineas = if (nuevo.isBlank()) todasLasLineas else todasLasLineas.filter {
            it.titulo.contains(nuevo, ignoreCase = true) ||
                it.descripcion.contains(nuevo, ignoreCase = true)
        }
        // Debounce: espera 300 ms antes de llamar a la API mientras se escribe
        busquedaJob?.cancel()
        busquedaJob = viewModelScope.launch {
            delay(300)
            Repository.buscarProyectos(nuevo)
                .onSuccess { proyectos = it; error = null }
                .onFailure { error = "No se pudo conectar con el servidor" }
        }
    }
}
