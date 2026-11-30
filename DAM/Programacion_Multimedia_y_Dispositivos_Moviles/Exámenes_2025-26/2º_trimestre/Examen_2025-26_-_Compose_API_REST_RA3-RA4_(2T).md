---
asignatura: PMDM
tema: 
convocatoria: 2025-26 · 2.º trimestre
tipo: examen
fecha: 2026-02-02
tags:
  - DAM/examen
  - DAM/pmdm/compose
---

# Examen 2025-26 · Jetpack Compose · RA3 y RA4 · API REST

> [!info] Origen
> [[DAM/Programacion_Multimedia_y_Dispositivos_Moviles/Indice|PMDM]] · Examen real del curso **2025-26** · **2.º trimestre** · RA3 y RA4
> **Módulo del año pasado:** Optativa
> **Fecha:** hacia el 02/02/2026 (fecha de los archivos)
> **Archivos:** `Exámenes_2025-26/2º_trimestre/Examen_RA3_y_RA4_-_API_REST/`

> [!warning] Solución de un compañero, sin corregir
> El código es lo que entregó un compañero del curso pasado, **no** la corrección del profesor: puede tener fallos o estar incompleto. Se guarda tal cual, sin retocar.

## Enunciado

**No hay enunciado**: solo el proyecto. App con Jetpack Compose que consume con Retrofit una API REST de personajes de Juego de Tronos (pantallas de personajes y de familia, con `ViewModel`).

## Código entregado

### `app/src/main/java/com/example/examen_apirest/Characters.kt`

```kotlin
package com.example.examen_apirest

data class Character(
    val id: Int,
    val fullName: String,
    val title: String,
    val family: String,
)
```

### `app/src/main/java/com/example/examen_apirest/CharactersScreen.kt`

```kotlin
package com.example.examen_apirest

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CharactersScreen(
    family: String,
    navController: NavController,
    viewModel: ThronesViewModel
) {
    val characters = viewModel.getCharactersByFamily(family)

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = family,
                        fontWeight = FontWeight.Bold,
                    )
                },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            painter = painterResource(R.drawable.ic_arrow_back),
                            contentDescription = ""
                        )
                    }
                })
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .padding(padding)
        ) {
            items(characters) { character ->
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .padding(8.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .padding(start = 16.dp)
                    ) {
                        Text(
                            text = character.fullName,
                            fontWeight = FontWeight.Bold
                        )
                        Text(text = character.title)
                    }
                }
                HorizontalDivider()
            }
        }
    }
}
```

### `app/src/main/java/com/example/examen_apirest/FamilyScreen.kt`

```kotlin
package com.example.examen_apirest

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FamiliesScreen(
    viewModel: ThronesViewModel,
    onFamilyClick: (String) -> Unit
) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        text = "Familias de \"Game of Thrones\"",
                        fontWeight = FontWeight.Bold,
                    )
                })
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .padding(padding)
        ) {
            items(viewModel.getFamilies()) { family ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp)
                        .clickable { onFamilyClick(family) }
                ) {
                    Text(
                        text = family,
                        color = Color.Black,
                        modifier = Modifier
                            .padding(16.dp)
                    )
                }
            }
        }
    }
}
```

### `app/src/main/java/com/example/examen_apirest/MainActivity.kt`

```kotlin
package com.example.examen_apirest

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.examen_apirest.ui.theme.ExamenAPIRestTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ExamenAPIRestTheme {
                GoTNavigation()
            }
        }
    }
}

@Composable
fun GoTNavigation() {
    val navController = rememberNavController()
    val viewModel: ThronesViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = "families"
    ) {
        composable("families") {
            FamiliesScreen(viewModel) { familyName ->
                navController.navigate("characters/$familyName")
            }
        }
        composable("characters/{family}") { backStackEntry ->
            val family = backStackEntry.arguments?.getString("family") ?: ""
            CharactersScreen(family, navController, viewModel)
        }
    }
}
```

### `app/src/main/java/com/example/examen_apirest/ThronesApiService.kt`

```kotlin
package com.example.examen_apirest

import retrofit2.http.GET

interface ThronesApiService {
    @GET("Characters")
    suspend fun getCharacters(): List<Character>
}
```

### `app/src/main/java/com/example/examen_apirest/ThronesViewModel.kt`

```kotlin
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
```

### `app/src/main/res/values/strings.xml`

```xml
<resources>
    <string name="app_name">Examen - API Rest</string>
</resources>
```

### `app/src/main/AndroidManifest.xml`

```xml
<?xml version="1.0" encoding="utf-8"?>
<manifest xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:tools="http://schemas.android.com/tools">
    <uses-permission android:name="android.permission.INTERNET" />

    <application
        android:allowBackup="true"
        android:dataExtractionRules="@xml/data_extraction_rules"
        android:fullBackupContent="@xml/backup_rules"
        android:icon="@mipmap/ic_launcher"
        android:label="@string/app_name"
        android:roundIcon="@mipmap/ic_launcher_round"
        android:supportsRtl="true"
        android:theme="@style/Theme.ExamenAPIRest">
        <activity
            android:name=".MainActivity"
            android:exported="true"
            android:label="@string/app_name"
            android:theme="@style/Theme.ExamenAPIRest">
            <intent-filter>
                <action android:name="android.intent.action.MAIN" />

                <category android:name="android.intent.category.LAUNCHER" />
            </intent-filter>
        </activity>
    </application>

</manifest>
```

## Relaciones

- Otros exámenes de 2025-26: [[Examen_2025-26_-_Kotlin_RA1_(1T)]] · [[Examen_2025-26_-_Android_StockKeeper_RA1-RA2_(1T)]] · [[Examen_2025-26_-_Compose_CallApp_RA3_(2T)]]
