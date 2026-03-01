package ru.nickolay.thirdandfourthtask.thirdTask.network

import android.util.Log
import okhttp3.Interceptor
import okhttp3.Response

class ResponseCodeLoggingInterceptor: Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        val request = chain.request()

        val response = chain.proceed(request)

        val statusCode = response.code

        Log.d("ResponseLogger", "HTTP response code = $statusCode")

        return response
    }
}