package com.example.examen_apirest

import retrofit2.http.GET

interface ThronesApiService {
    @GET("Characters")
    suspend fun getCharacters(): List<Character>
}