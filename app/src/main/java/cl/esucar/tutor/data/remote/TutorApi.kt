package cl.esucar.tutor.data.remote

import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path
import retrofit2.http.Query

/**
 * Contrato REST del backend Spring Boot (Tutor ESUCAR API).
 * Mismos endpoints que expone el servidor en /api/...
 */
interface TutorApi {

    @GET("api/hitos")
    suspend fun hitos(): Response<List<HitoDto>>

    @GET("api/hitos/{id}")
    suspend fun hito(@Path("id") id: Int): Response<HitoDto>

    @GET("api/faq")
    suspend fun faq(@Query("categoria") categoria: String? = null): Response<List<FaqDto>>

    @GET("api/entregables")
    suspend fun entregables(): Response<List<EntregableDto>>

    @POST("api/entregables")
    suspend fun enviarEntregable(@Body solicitud: EntregableRequestDto): Response<EntregableDto>
}
