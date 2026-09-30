package com.project.network_data_practice.data

import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import java.util.concurrent.TimeUnit

/**
 * Retrofit
 * → HTTP client framework for Android/Kotlin
 *
 * Retrofit instance
 * → configured with base URL + converter
 *
 * API interface
 * → defines endpoints
 *
 * @GET / @POST / @PUT / @DELETE
 * → HTTP operations
 *
 * DTO
 * → represents API response/request
 *
 * Converter
 * → JSON ↔ Kotlin objects
 *
 * suspend
 * → coroutine-friendly API call
 * --------------------------------------------------------------
 * interceptor sits in the HTTP pipeline:
 *
 * Your API call
 *      ↓
 * Interceptor
 *      ↓
 * HTTP request
 *      ↓
 * Server
 *      ↓
 * Response
 *      ↓
 * Interceptor
 *      ↓
 * Your code
 *
 * Common uses:
 * Authentication headers
 * Logging
 * Request modification
 * Common headers
 * -----------------------------------------------------------------------------------------------
 * Request
 *   ↓
 *  ┌───────────────────┐
 *  │                   │
 * Server responds   No response/Network
 *  │                   │
 * HTTP error       IOException
 * 401/404/500      timeout/network
 *
 * client timeouts:
 *
 * connectTimeout
 * → establishing connection
 *
 * readTimeout
 * → waiting to receive data
 *
 * writeTimeout
 * → sending request data
 */
object RetrofitInstance {

    // add common headers
    val client = OkHttpClient.Builder().addInterceptor { chain ->
        val request = chain.request().newBuilder().addHeader("Authorization","Bearer TOKEN")
            .build()

        chain.proceed(request)

    }.build()
    private val retrofit = Retrofit.Builder().
                            baseUrl("https://jsonplaceholder.typicode.com/")
                                 .client(client)
                                .addConverterFactory(GsonConverterFactory.create()) //When JSON comesback convert it into Kotlin objects.
                                .build()

//    Retrofit creates a runtime implementation/proxy for the interface.
//    It reads the annotations such as @GET("users") and uses them to construct and execute HTTP requests.
    val api: UserApi = retrofit.create(UserApi::class.java)
}