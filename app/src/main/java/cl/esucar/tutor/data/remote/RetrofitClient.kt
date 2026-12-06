package cl.esucar.tutor.data.remote

import cl.esucar.tutor.BuildConfig
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

/**
 * Cliente HTTP unico de la aplicacion (patron de la practica NORA):
 * una sola instancia, URL base con "/" final y tiempos maximos definidos.
 */
object RetrofitClient {

    /** Emulador -> http://10.0.2.2:8080/ ; telefono -> IP de la PC (buildConfigField apiUrl). */
    private val BASE_URL: String = BuildConfig.API_URL

    private val httpClient = OkHttpClient.Builder()
        .connectTimeout(10, TimeUnit.SECONDS)
        .readTimeout(15, TimeUnit.SECONDS)
        .callTimeout(20, TimeUnit.SECONDS)
        .build()

    val api: TutorApi by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(httpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(TutorApi::class.java)
    }
}
