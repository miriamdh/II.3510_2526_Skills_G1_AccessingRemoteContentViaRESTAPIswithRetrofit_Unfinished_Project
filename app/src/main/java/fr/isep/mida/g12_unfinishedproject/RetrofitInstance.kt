package fr.isep.mida.g12_unfinishedproject

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitInstance {
    // TODO: Mettre l'URL JSONPlaceholder
    private const val BASE_URL: String = ""

    // TODO: Créer Retrofit et exposer ApiService
    val api: ApiService by lazy {
        throw UnsupportedOperationException("TODO: implémenter Retrofit + ApiService")
    }
}
