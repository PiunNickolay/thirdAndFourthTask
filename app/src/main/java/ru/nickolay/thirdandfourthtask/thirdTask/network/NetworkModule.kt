package ru.nickolay.thirdandfourthtask.thirdTask.network

import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object NetworkModule {
    val okHttpClient: OkHttpClient by lazy {
        OkHttpClient.Builder()
            .addInterceptor(ResponseCodeLoggingInterceptor())
            .build()
    }
}

object RetrofitProvider {
    val retrofit: Retrofit by lazy {
        Retrofit.Builder()
            .baseUrl("https://example.com")
            .client(NetworkModule.okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }
}