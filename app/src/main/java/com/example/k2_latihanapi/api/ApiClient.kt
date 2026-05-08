package com.example.k2_latihanapi.api

import com.example.k2_latihanapi.session.SessionManager
import okhttp3.Interceptor
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object ApiClient {
    private const val BASE_URL = "https://ppb-api.harokidz.my.id/api/"

    fun getApiService(sessionManager: SessionManager): ApiService {
        val loggingInterceptor = HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }

        val authInterceptor = Interceptor{ chain ->
            val req = chain.request()
            val reqHeader = req.newBuilder()

            val token = sessionManager.getAuthToken()
            if (token != null) {
                reqHeader.addHeader("Authorization", "Bearer $token")
            }
            reqHeader.addHeader("Accept", "application/json")
            chain.proceed(reqHeader.build())
        }

        val client = OkHttpClient.Builder()
            .addInterceptor(loggingInterceptor)
            .addInterceptor(authInterceptor)
            .build()

        val retrofit = Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .client(client)
            .build()

        return retrofit.create(ApiService::class.java)

    }

}