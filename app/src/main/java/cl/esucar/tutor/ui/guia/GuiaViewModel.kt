package cl.esucar.tutor.ui.guia

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import cl.esucar.tutor.TutorApp
import cl.esucar.tutor.data.remote.ResultadoSync
import cl.esucar.tutor.data.repository.GuiaRepository
import cl.esucar.tutor.domain.model.Etapa
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

/** Estado de la sincronizacion con la API Spring Boot. */
data class GuiaSyncState(
    val sincronizando: Boolean = false,
    val mensaje: String? = null,
    val esError: Boolean = false
)

class GuiaViewModel(private val guiaRepository: GuiaRepository) : ViewModel() {

    /** Hitos leidos desde Room (cache). La pantalla nunca consulta la API directamente. */
    val etapas: StateFlow<List<Etapa>> = guiaRepository.etapas.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = emptyList()
    )

    private val _sync = MutableStateFlow(GuiaSyncState())
    val sync: StateFlow<GuiaSyncState> = _sync.asStateFlow()

    init {
        viewModelScope.launch { guiaRepository.asegurarSemilla() }
    }

    /** Descarga los hitos desde el servidor y refresca la cache. */
    fun sincronizar() {
        if (_sync.value.sincronizando) return
        viewModelScope.launch {
            _sync.value = GuiaSyncState(sincronizando = true)
            _sync.value = when (val resultado = guiaRepository.sincronizar()) {
                is ResultadoSync.Exito ->
                    GuiaSyncState(mensaje = "${resultado.dato} hitos actualizados desde el servidor")
                is ResultadoSync.Error ->
                    GuiaSyncState(mensaje = resultado.mensaje, esError = true)
            }
        }
    }

    fun etapa(id: Int): Etapa =
        guiaRepository.etapaPorId(id) ?: guiaRepository.etapasSemilla().first()

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val app = this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as TutorApp
                GuiaViewModel(app.guiaRepository)
            }
        }
    }
}
