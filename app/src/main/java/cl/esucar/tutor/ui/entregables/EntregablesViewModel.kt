package cl.esucar.tutor.ui.entregables

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import cl.esucar.tutor.TutorApp
import cl.esucar.tutor.data.remote.ResultadoSync
import cl.esucar.tutor.data.repository.EntregableRepository
import cl.esucar.tutor.domain.model.Entregable
import cl.esucar.tutor.domain.model.EstadoEntregable
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class EntregablesUiState(
    val todos: List<Entregable> = emptyList(),
    val filtrados: List<Entregable> = emptyList(),
    val filtro: EstadoEntregable? = null,
    val cargando: Boolean = true
)

/** Estado del envio de entregables al servidor ("Enviar al profesor"). */
data class EntregableSyncState(
    val enviando: Set<Long> = emptySet(),
    val mensaje: String? = null,
    val esError: Boolean = false
)

class EntregablesViewModel(
    private val entregableRepository: EntregableRepository
) : ViewModel() {

    private val _sync = MutableStateFlow(EntregableSyncState())
    val sync: StateFlow<EntregableSyncState> = _sync.asStateFlow()

    private val filtro = MutableStateFlow<EstadoEntregable?>(null)

    val uiState: StateFlow<EntregablesUiState> = combine(
        entregableRepository.entregables,
        filtro
    ) { entregables, filtroActual ->
        EntregablesUiState(
            todos = entregables,
            filtrados = if (filtroActual == null) entregables
            else entregables.filter { it.estado == filtroActual },
            filtro = filtroActual,
            cargando = false
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = EntregablesUiState()
    )

    fun filtrarPor(estado: EstadoEntregable?) {
        filtro.value = estado
    }

    fun avanzarEstado(entregable: Entregable) {
        val siguiente = when (entregable.estado) {
            EstadoEntregable.POR_INICIAR -> EstadoEntregable.EN_DESARROLLO
            EstadoEntregable.EN_DESARROLLO -> EstadoEntregable.ENVIADO
            EstadoEntregable.ENVIADO -> EstadoEntregable.APROBADO
            EstadoEntregable.APROBADO -> EstadoEntregable.APROBADO
        }
        if (siguiente != entregable.estado) {
            viewModelScope.launch {
                entregableRepository.actualizar(entregable.copy(estado = siguiente))
            }
        }
    }

    fun eliminar(entregable: Entregable) {
        viewModelScope.launch {
            entregableRepository.eliminar(entregable)
        }
    }

    /**
     * POST /api/entregables. Si el servidor confirma, la tarjeta queda
     * marcada como enviada; si falla (sin red o HTTP), se muestra el mensaje.
     */
    fun enviarAlServidor(entregable: Entregable) {
        if (entregable.sincronizado || entregable.id in _sync.value.enviando) return
        viewModelScope.launch {
            _sync.update { it.copy(enviando = it.enviando + entregable.id, mensaje = null) }
            val resultado = entregableRepository.enviarAlServidor(entregable)
            _sync.update { estado ->
                val limpio = estado.copy(enviando = estado.enviando - entregable.id)
                when (resultado) {
                    is ResultadoSync.Exito ->
                        limpio.copy(mensaje = "Entregable enviado al profesor (registro ${resultado.dato})", esError = false)
                    is ResultadoSync.Error ->
                        limpio.copy(mensaje = resultado.mensaje, esError = true)
                }
            }
        }
    }

    fun limpiarMensaje() {
        _sync.update { it.copy(mensaje = null) }
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val app = this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as TutorApp
                EntregablesViewModel(app.entregableRepository)
            }
        }
    }
}
