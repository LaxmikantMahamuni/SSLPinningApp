package com.example.sslpinningapp

import retrofit2.http.GET

interface ApiService {
    @GET("hello")
    suspend fun getHello(): HelloResponse
}
