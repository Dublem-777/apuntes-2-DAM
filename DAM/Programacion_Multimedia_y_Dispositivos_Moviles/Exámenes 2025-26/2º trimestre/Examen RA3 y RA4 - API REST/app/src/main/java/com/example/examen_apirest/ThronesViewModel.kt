package com.example.examen_apirest

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class ThronesViewModel : ViewModel() {
    private val api = Retrofit.Builder()
        .baseUrl("https://thronesapi.com/api/v2/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()
        .create(ThronesApiService::class.java)

    var allCharacters by mutableStateOf<List<Character>>(emptyList())

    init {
        fetchCharacters()
    }

    private fun fetchCharacters() {
        viewModelScope.launch {
            try {
                allCharacters = api.getCharacters()
            } catch (e: Exception) {
                println("Error: ${e.message}")
            }
        }
    }

    fun getFamilies(): List<String> {
        return allCharacters.map { it.family }
            .filter { family ->
                family.isNotBlank() && !family.equals("Unknown", ignoreCase = true)
            }
            .distinct()
            .sorted()
    }

    fun getCharactersByFamily(family: String): List<Character> {
        return allCharacters
            .filter { it.family == family }
            .sortedBy { it.fullName }
    }
}