package cl.esucar.tutor.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import cl.esucar.tutor.domain.model.PreguntaFaq

/** Cache local del banco de preguntas frecuentes (viene de la API Spring Boot). */
@Entity(tableName = "faq")
data class FaqEntity(
    @PrimaryKey val id: Int,
    val pregunta: String,
    val categoria: String,
    val respuesta: String
) {
    fun aDominio(): PreguntaFaq = PreguntaFaq(id, pregunta, categoria, respuesta)

    companion object {
        fun desdeDominio(pregunta: PreguntaFaq): FaqEntity =
            FaqEntity(pregunta.id, pregunta.pregunta, pregunta.categoria, pregunta.respuesta)
    }
}
