package cl.esucar.tutor.data.repository

import cl.esucar.tutor.data.local.EntregableDao
import cl.esucar.tutor.data.local.EntregableEntity
import cl.esucar.tutor.data.remote.EntregableRequestDto
import cl.esucar.tutor.data.remote.ResultadoSync
import cl.esucar.tutor.data.remote.TutorApi
import cl.esucar.tutor.data.remote.mensajeParaUsuario
import cl.esucar.tutor.domain.model.Entregable
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

/**
 * Repositorio de entregables: Room como fuente local (offline) y
 * envio al servidor Spring Boot bajo demanda ("Enviar al profesor").
 */
class EntregableRepository(
    private val dao: EntregableDao,
    private val api: TutorApi
) {

    val entregables: Flow<List<Entregable>> =
        dao.observarTodos().map { lista -> lista.map { it.aDominio() } }

    suspend fun guardar(entregable: Entregable): Long =
        dao.insertar(EntregableEntity.desdeDominio(entregable))

    suspend fun actualizar(entregable: Entregable) =
        dao.actualizar(EntregableEntity.desdeDominio(entregable))

    suspend fun eliminar(entregable: Entregable) =
        dao.eliminar(EntregableEntity.desdeDominio(entregable))

    /**
     * POST /api/entregables. Si el servidor confirma, marca el entregable
     * local como sincronizado y guarda el id remoto.
     */
    suspend fun enviarAlServidor(entregable: Entregable): ResultadoSync<Long> = try {
        val respuesta = api.enviarEntregable(
            EntregableRequestDto(
                titulo = entregable.titulo,
                etapa = entregable.etapa,
                descripcion = entregable.descripcion,
                fechaLimite = entregable.fechaLimite,
                estado = entregable.estado.name
            )
        )
        if (!respuesta.isSuccessful) {
            ResultadoSync.Error("El servidor respondio HTTP ${respuesta.code()}.")
        } else {
            val remoto = respuesta.body()
                ?: return ResultadoSync.Error("El servidor no devolvio el entregable creado.")
            dao.actualizarSincronizacion(entregable.id, true, remoto.id)
            ResultadoSync.Exito(remoto.id ?: 0L)
        }
    } catch (e: CancellationException) {
        throw e
    } catch (e: Exception) {
        android.util.Log.e("TutorApi", "Error al enviar entregable", e)
        ResultadoSync.Error(e.mensajeParaUsuario())
    }
}
