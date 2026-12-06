package cl.esucar.tutor.ui.faq

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import cl.esucar.tutor.TutorApp
import cl.esucar.tutor.data.repository.FaqRepository
import cl.esucar.tutor.domain.model.PreguntaFaq
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class FaqUiState(
    val consulta: String = "",
    val categoria: String = FaqRepository.CATEGORIA_TODAS,
    val categorias: List<String> = emptyList(),
    val resultados: List<PreguntaFaq> = emptyList()
)

/**
 * Buscador de preguntas frecuentes sobre la cache Room (offline-first).
 * El filtrado se calcula en la logica, no en la interfaz.
 */
class FaqViewModel(private val faqRepository: FaqRepository) : ViewModel() {

    private val consulta = MutableStateFlow("")
    private val categoria = MutableStateFlow(FaqRepository.CATEGORIA_TODAS)

    private val base: StateFlow<List<PreguntaFaq>> = faqRepository.preguntas.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = emptyList()
    )

    val uiState: StateFlow<FaqUiState> = combine(base, consulta, categoria) { lista, texto, cat ->
        FaqUiState(
            consulta = texto,
            categoria = cat,
            categorias = faqRepository.categorias(),
            resultados = faqRepository.filtrar(lista, texto, cat)
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = FaqUiState(categorias = faqRepository.categorias())
    )

    init {
        viewModelScope.launch { faqRepository.asegurarSemilla() }
    }

    fun onConsultaChange(texto: String) { consulta.value = texto }

    fun onCategoriaChange(categoriaNueva: String) { categoria.value = categoriaNueva }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val app = this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as TutorApp
                FaqViewModel(app.faqRepository)
            }
        }
    }
}
