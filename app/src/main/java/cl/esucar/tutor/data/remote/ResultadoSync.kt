package cl.esucar.tutor.data.remote

import com.google.gson.JsonParseException
import retrofit2.HttpException
import java.io.IOException

/** Resultado de una operacion contra la API (exito o error con mensaje para el usuario). */
sealed class ResultadoSync<out T> {
    data class Exito<T>(val dato: T) : ResultadoSync<T>()
    data class Error(val mensaje: String) : ResultadoSync<Nothing>()
}

/**
 * Traduce las excepciones de red a mensajes comprensibles para la pantalla.
 * Distingue HTTP (el servidor respondio con error) de IOException (no hubo conexion).
 */
fun Throwable.mensajeParaUsuario(): String = when (this) {
    is HttpException -> "El servidor respondio HTTP ${code()}. Intenta nuevamente."
    is JsonParseException -> "La respuesta no coincide con el formato JSON esperado."
    is IOException -> "No se pudo conectar. Revisa tu conexion e intenta nuevamente."
    else -> "No se pudo completar la consulta (${javaClass.simpleName})."
}
