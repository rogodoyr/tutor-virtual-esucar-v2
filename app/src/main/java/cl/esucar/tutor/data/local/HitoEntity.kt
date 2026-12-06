package cl.esucar.tutor.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import cl.esucar.tutor.domain.model.Etapa

/**
 * Cache local de los hitos de la guia metodologica (vienen de la API Spring Boot).
 * Las listas se guardan como texto separado por el caracter de registro (0x1E).
 */
@Entity(tableName = "hitos")
data class HitoEntity(
    @PrimaryKey val id: Int,
    val titulo: String,
    val objetivo: String,
    val descripcion: String,
    val formatoRequerido: String,
    val criterios: String,
    val consejos: String
) {
    fun aDominio(): Etapa = Etapa(
        id = id,
        titulo = titulo,
        objetivo = objetivo,
        descripcion = descripcion,
        formatoRequerido = formatoRequerido,
        criterios = criterios.split(SEPARADOR).filter { it.isNotBlank() },
        consejos = consejos.split(SEPARADOR).filter { it.isNotBlank() }
    )

    companion object {
        const val SEPARADOR = "\u001E"

        fun desdeDominio(etapa: Etapa): HitoEntity = HitoEntity(
            id = etapa.id,
            titulo = etapa.titulo,
            objetivo = etapa.objetivo,
            descripcion = etapa.descripcion,
            formatoRequerido = etapa.formatoRequerido,
            criterios = etapa.criterios.joinToString(SEPARADOR),
            consejos = etapa.consejos.joinToString(SEPARADOR)
        )
    }
}
