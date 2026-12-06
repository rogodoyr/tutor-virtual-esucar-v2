package cl.esucar.tutor.data.remote

import cl.esucar.tutor.domain.model.Etapa
import cl.esucar.tutor.domain.model.PreguntaFaq
import com.google.gson.annotations.SerializedName

/**
 * Contratos JSON que devuelve la API Spring Boot (Tutor ESUCAR API).
 * Se mantienen separados del dominio: la app no depende del formato de red.
 */

data class HitoDto(
    val id: Int,
    val titulo: String,
    val objetivo: String,
    val descripcion: String,
    val formatoRequerido: String,
    val criterios: List<String> = emptyList(),
    val consejos: List<String> = emptyList()
) {
    fun aDominio(): Etapa = Etapa(
        id = id,
        titulo = titulo,
        objetivo = objetivo,
        descripcion = descripcion,
        formatoRequerido = formatoRequerido,
        criterios = criterios,
        consejos = consejos
    )
}

data class FaqDto(
    val id: Int,
    val pregunta: String,
    val categoria: String,
    val respuesta: String
) {
    fun aDominio(): PreguntaFaq = PreguntaFaq(id, pregunta, categoria, respuesta)
}

data class EntregableDto(
    val id: Long? = null,
    val titulo: String,
    val etapa: String,
    val descripcion: String,
    val fechaLimite: Long,
    val estado: String,
    @SerializedName("creadoEn") val creadoEn: String? = null
)

/** Cuerpo del POST /api/entregables. */
data class EntregableRequestDto(
    val titulo: String,
    val etapa: String,
    val descripcion: String,
    val fechaLimite: Long,
    val estado: String
)

/** Respuesta de error JSON de la API: {"status":404,"detail":"..."} */
data class ErrorApiDto(
    val status: Int? = null,
    val detail: String? = null
)
