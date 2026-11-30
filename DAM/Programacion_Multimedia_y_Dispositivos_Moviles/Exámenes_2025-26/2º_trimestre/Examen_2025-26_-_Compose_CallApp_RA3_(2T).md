---
asignatura: PMDM
tema: 
convocatoria: 2025-26 · 2.º trimestre
tipo: examen
fecha: 2026-01-30
tags:
  - DAM/examen
  - DAM/pmdm/compose
---

# Examen 2025-26 · Jetpack Compose · RA3 · CallApp

> [!info] Origen
> [[DAM/Programacion_Multimedia_y_Dispositivos_Moviles/Indice|PMDM]] · Examen real del curso **2025-26** · **2.º trimestre** · RA3
> **Módulo del año pasado:** PMDMO
> **Fecha:** 30/01/2026 (impresa en el enunciado)
> **Archivos:** `Exámenes_2025-26/2º_trimestre/Examen_RA3_-_CallApp/`

> [!warning] Solución de un compañero, sin corregir
> El código es lo que entregó un compañero del curso pasado, **no** la corrección del profesor: puede tener fallos o estar incompleto. Se guarda tal cual, sin retocar.

## Enunciado

Enunciado completo (2 páginas). App con Jetpack Compose, navegación entre tres pantallas y Room.

![[examen-2025-26-compose-callapp-enunciado-1.jpeg]]

![[examen-2025-26-compose-callapp-enunciado-2.jpeg]]

## Código entregado

### `app/src/main/java/com/example/callapp/AppDatabase.kt`

```kotlin
package com.example.callapp

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [Call::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun callDao(): CallDao
}
```

### `app/src/main/java/com/example/callapp/Call.kt`

```kotlin
package com.example.callapp

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "calls")
data class Call(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val phoneNumber: String,
    val dateTime: String,
    val type: CallType
)
```

### `app/src/main/java/com/example/callapp/CallApp.kt`

```kotlin
package com.example.callapp

import android.app.Application
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch

class CallApp : Application() {

    private val applicationScope = CoroutineScope(SupervisorJob())

    val database: AppDatabase by lazy {
        Room.databaseBuilder(
            this, AppDatabase::class.java, "call_history_db"
        ).addCallback(object : RoomDatabase.Callback() {
            override fun onCreate(db: SupportSQLiteDatabase) {
                super.onCreate(db)
                applicationScope.launch(Dispatchers.IO) {
                    val dao = database.callDao()
                    dao.insertCall(
                        Call(
                            phoneNumber = "666666666",
                            dateTime = "30/01/2026 10:00",
                            type = CallType.INCOMING
                        )
                    )
                    dao.insertCall(
                        Call(
                            phoneNumber = "612345678",
                            dateTime = "30/01/2026 11:30",
                            type = CallType.OUTGOING
                        )
                    )
                    dao.insertCall(
                        Call(
                            phoneNumber = "678678678",
                            dateTime = "30/01/2026 12:15",
                            type = CallType.MISSED
                        )
                    )
                }
            }
        }).build()
    }

    val callDao: CallDao by lazy { database.callDao() }

    override fun onCreate() {
        super.onCreate()
        applicationScope.launch(Dispatchers.IO) {
            callDao.countCalls()
        }
    }
}
```

### `app/src/main/java/com/example/callapp/CallDao.kt`

```kotlin
package com.example.callapp

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface CallDao {
    @Insert
    suspend fun insertCall(call: Call)

    @Query("SELECT * FROM calls ORDER BY dateTime DESC")
    fun getAllCalls(): Flow<List<Call>>

    @Query("SELECT COUNT(*) FROM calls")
    suspend fun countCalls(): Int
}
```

### `app/src/main/java/com/example/callapp/CallType.kt`

```kotlin
package com.example.callapp

enum class CallType {
    INCOMING, OUTGOING, MISSED
}
```

### `app/src/main/java/com/example/callapp/CallViewModel.kt`

```kotlin
package com.example.callapp

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class CallViewModel(private val dao: CallDao) : ViewModel() {

    private val _phoneNumber = MutableStateFlow("")
    val phoneNumber: StateFlow<String> = _phoneNumber.asStateFlow()
    val callHistory = dao.getAllCalls().stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    fun onDigitClick(digit: String) {
        _phoneNumber.value += digit
    }

    fun onDeleteClick() {
        if (_phoneNumber.value.isNotEmpty()) {
            _phoneNumber.value = _phoneNumber.value.dropLast(1)
        }
    }

    fun onClearClick() {
        _phoneNumber.value = ""
    }

    fun saveCall(number: String, type: CallType) {
        if (number.isBlank()) return

        viewModelScope.launch {
            val currentDate =
                SimpleDateFormat("dd/MM HH:mm", Locale.getDefault()).format(Date())
            val call = Call(phoneNumber = number, dateTime = currentDate, type = type)
            dao.insertCall(call)
            _phoneNumber.value = ""
        }
    }
}
```

### `app/src/main/java/com/example/callapp/MainActivity.kt`

```kotlin
package com.example.callapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val dao = (application as CallApp).database.callDao()
        val viewModel = CallViewModel(dao)

        setContent {
            val navController = rememberNavController()
            NavHost(navController = navController, startDestination = "main") {

                composable("main") {
                    MainScreen(navController, viewModel)
                }

                composable("history") {
                    HistoryScreen(navController, viewModel)
                }

                composable(
                    route = "calling/{number}",
                    arguments = listOf(navArgument("number") { type = NavType.StringType })
                ) { backStackEntry ->
                    val number = backStackEntry.arguments?.getString("number") ?: ""
                    CallingScreen(navController, number, viewModel)
                }
            }
        }
    }
}
```

### `app/src/main/java/com/example/callapp/screens.kt`

```kotlin
package com.example.callapp

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import kotlinx.coroutines.launch

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun MainScreen(
    navController: NavController, viewModel: CallViewModel
) {
    val number by viewModel.phoneNumber.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) }) { padding ->

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 200.dp)
        ) {
            Row(
                horizontalArrangement = Arrangement.SpaceEvenly, modifier = Modifier
            ) {
                Text(
                    text = number, modifier = Modifier.padding(vertical = 32.dp)
                )

                IconButton(
                    onClick = {
                        if (number.isNotEmpty()) {
                            scope.launch {
                                snackbarHostState.showSnackbar("Contact $number created")
                            }
                        }
                    },
                ) {
                    Icon(
                        painter = painterResource(R.drawable.ic_person_add),
                        contentDescription = "person add"
                    )
                }
            }


            val buttons = listOf("1", "2", "3", "4", "5", "6", "7", "8", "9", "*", "0", "#")
            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                for (fila in 0 until 4) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly
                    ) {
                        for (columna in 0 until 3) {
                            val index = (fila * 3) + columna
                            val digit = buttons[index]

                            Button(
                                onClick = { viewModel.onDigitClick(digit) },
                                colors = ButtonDefaults.buttonColors(Color.LightGray),
                                modifier = Modifier
                                    .size(80.dp)
                                    .padding(4.dp)
                            ) {
                                Text(digit, fontSize = 24.sp)
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Box(
                    modifier = Modifier.combinedClickable(
                            onClick = { viewModel.onDeleteClick() },
                        onLongClick = { viewModel.onClearClick() }),
                    contentAlignment = Alignment.Center) {
                    Icon(
                        painter = painterResource(R.drawable.ic_backspace),
                        contentDescription = "Delete"
                    )
                }

                Button(
                    onClick = {
                        if (number.isNotEmpty()) {
                            navController.navigate("calling/$number")
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Green),
                    modifier = Modifier
                        .size(80.dp)
                        .padding(4.dp)
                ) {
                    Icon(
                        painter = painterResource(R.drawable.ic_call),

                        contentDescription = "call"
                    )
                }

                IconButton(
                    onClick = { navController.navigate("history") }, modifier = Modifier
                ) {
                    Icon(
                        painter = painterResource(R.drawable.ic_menu_book),
                        contentDescription = "History"
                    )
                }


            }
        }
    }
}

@Composable
fun CallingScreen(
    navController: NavController, numberCall: String, viewModel: CallViewModel
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = Modifier
            .fillMaxSize()
            .background(color = Color.Cyan)
    ) {
        Icon(
            painter = painterResource(R.drawable.ic_person),
            contentDescription = "Person",
            modifier = Modifier
                .size(100.dp)
                .background(Color.Gray)

        )

        Spacer(
            modifier = Modifier.height(16.dp)
        )

        Text(text = "Calling...")
        Spacer(modifier = Modifier.height(8.dp))
        Text(text = numberCall)

        Spacer(
            modifier = Modifier.height(64.dp)
        )

        Button(
            onClick = {
                viewModel.saveCall(numberCall, CallType.OUTGOING)
                navController.popBackStack()
            },
            colors = ButtonDefaults.buttonColors(containerColor = Color.Red),
            modifier = Modifier
                .size(80.dp)
                .padding(4.dp)
        ) {
            Icon(
                painter = painterResource(R.drawable.ic_call_end),
                tint = Color.White,
                contentDescription = "end call"
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HistoryScreen(
    navController: NavController, viewModel: CallViewModel
) {
    val history by viewModel.callHistory.collectAsState()

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(title = {
                Text(
                    text = "Call History",
                )
            }, navigationIcon = {
                IconButton(onClick = { navController.popBackStack() }) {
                    Icon(
                        painter = painterResource(R.drawable.ic_arrow_back),
                        contentDescription = "Back"
                    )
                }
            })
        }) { padding ->
        LazyColumn(modifier = Modifier.padding(padding)) {
            items(history) { call ->
                HistoryItem(call) {
                    navController.navigate("calling/${call.phoneNumber}")
                }
                HorizontalDivider()
            }
        }
    }
}

@Composable
fun HistoryItem(call: Call, onClick: () -> Unit) {

    val (icon, iconTint) = when (call.type) {
        CallType.INCOMING -> Pair(painterResource(R.drawable.ic_call_received), Color.Green)
        CallType.OUTGOING -> Pair(painterResource(R.drawable.ic_call_made), Color.Blue)
        CallType.MISSED -> Pair(painterResource(R.drawable.ic_call_missed), Color.Red)
    }

    ListItem(modifier = Modifier.clickable { onClick() }, headlineContent = {
        Text(
            text = call.phoneNumber,
        )
    }, supportingContent = { Text(text = call.dateTime) }, leadingContent = {
        Icon(
            painter = icon,
            contentDescription = "",
            tint = iconTint,
        )
    })
}
```

### `app/src/main/res/values/strings.xml`

```xml
<resources>
    <string name="app_name">callApp</string>
</resources>
```

### `app/src/main/AndroidManifest.xml`

```xml
<manifest xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:tools="http://schemas.android.com/tools">

    <application
        android:name=".CallApp"
        android:allowBackup="true"
        android:dataExtractionRules="@xml/data_extraction_rules"
        android:fullBackupContent="@xml/backup_rules"
        android:icon="@mipmap/ic_launcher"
        android:label="@string/app_name"
        android:theme="@style/Theme.CallApp"
        tools:targetApi="31">

        <activity
            android:name=".MainActivity"
            android:exported="true"
            android:theme="@style/Theme.CallApp">
            <intent-filter>
                <action android:name="android.intent.action.MAIN" />
                <category android:name="android.intent.category.LAUNCHER" />
            </intent-filter>
        </activity>
    </application>

</manifest>
```

## Relaciones

- Otros exámenes de 2025-26: [[Examen_2025-26_-_Kotlin_RA1_(1T)]] · [[Examen_2025-26_-_Android_StockKeeper_RA1-RA2_(1T)]] · [[Examen_2025-26_-_Compose_API_REST_RA3-RA4_(2T)]]
