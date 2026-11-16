---
asignatura: Optativa
tema: 18
tipo: tema
estado: completo
fecha: 2026-11-04
tags:
  - DAM/tema
  - DAM/optativa/android-viewmodel
---

# 18 · ViewModel

> [!info] Asignatura
> **Optativa** · [[DAM/Programacion_Multimedia_y_Dispositivos_Moviles/Indice|temario en Programación Multimedia y Dispositivos Móviles]] · Tema 18 · Android (vistas)
> Tema anterior: [[17 - Cambio de configuración]]

> [!info] Material de referencia
> [ViewModel](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/244507/mod_resource/content/1/a18%20-%20ViewModel/)

## Índice del tema

- [[#1. La clase ViewModel]]
- [[#2. Factoría de viewmodels]]
- [[#3. Escenario 5: Actividad en la back stack y cambio de configuración]]
- [[#4. Uso de StateFlow para contener el estado de la actividad en el ViewModel]]
- [[#5. Recolección del estado desde la actividad]]
- [[#6. Envío de mensajes desde el ViewModel a la UI]]
- [[#7. Ejercicio]]

---

## 1. La clase ViewModel

La clase `ViewModel` ha sido diseñada con el objetivo de almacenar y gestionar datos relacionados con el estado de la interfaz de usuario y de ser el destinatario de los datos resultantes de operaciones en segundo plano.

Un *viewmodel* tiene un ciclo de vida distinto al de la actividad, en el sentido de que **no** es destruido si se produce un cambio de configuración, como por ejemplo un cambio de orientación de la pantalla, sino que es retenido en memoria. De esta manera, los datos contenidos en él serán preservados durante un cambio de configuración, y puestos a disposición de la nueva instancia de la actividad cuando esta sea recreada a consecuencia de este. Esta característica hace del *viewmodel* un candidato ideal para albergar el estado de la actividad.

> [!note]- 🖼️ Imagen: Ciclo de vida de ViewModel
> En los apuntes del aula hay aquí una imagen; solo se ve con la sesión iniciada: [abrir imagen](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/244507/mod_resource/content/1/files/viewmodel-lifecycle.png)

Como vemos en el diagrama anterior, cuando la actividad propietaria del objeto *viewmodel* es finalizada, ya sea implícita o explícitamente, el sistema llama al método `onCleared()` del objeto *viewmodel*, que podemos sobrescribir para liberar los recursos que hubiera obtenido. Posteriormente el *viewmodel* en sí es destruido.

Para poder trabajar con *viewmodels* deberemos añadir las siguientes dependencias al archivo `build.gradle.kts` del módulo correspondiente:

**`app/build.gradle.kts`**

```kotlin
dependencies {
    // ...
    implementation("androidx.lifecycle:lifecycle-viewmodel-ktx:X.X.X")
}
```

El hecho de que el *viewmodel* sobreviva a los cambios de configuración lo convierte en el candidato ideal para cumplir una doble función:

- Almacenar el estado de la actividad.
- Servir de enlace de la capa de la interfaz de usuario con la capa de dominio o con la capa de datos de la aplicación, proporcionando los métodos adecuados para que puedan ser llamados desde la actividad.

Así, para la actividad deberemos crear nuestra propia clase que extienda `ViewModel` y definir dentro de ella las propiedades que vayan a almacenar los valores que deseamos que se preserven durante el cambio de configuración. Por ejemplo:

**`app/src/main/java/[paquete]/MainViewModel.kt`**

```kotlin
class MainViewModel : ViewModel {

    // Estado de la actividad a preservar durante cambios de configuración.
    // ...

    // Métodos que serán llamados por la actividad para acceder a
    // las otras capas de la aplicación.
    // ...
}
```

Para crear el objeto *viewmodel* en la actividad lo haremos de forma perezosa mediante el objeto delegado retornado por la función `viewModels(factoryInstanceLambda)`, que opcionalmente puede recibir una lambda que retorne el objeto factoría que debe usarse:

**`app/src/main/java/[paquete]/MainActivity.kt`**

```kotlin
class MainActivity : AppCompatActivity() {

    private val viewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // The viewModel will be obtained the first time we use it.
        // ...
    }

    // ...
}
```

Un aspecto muy importante es que, dado que el *viewmodel* sobrevive a las instancias de la actividad creadas en los cambios de configuración, **nuestro *viewmodel* nunca debe contener una referencia a la propia actividad o a cualquiera de sus vistas**, o de lo contrario se producirán *memory leaks* (no se liberará la memoria de estas). Si nuestro *viewmodel* necesita tener acceso al contexto, deberá recibir un objeto `Application`, que podremos usar como contexto de aplicación, sin producir *memory leaks*.

Por este motivo, el estado a almacenar por el *viewmodel* debe estar contenido en algún tipo de contenedor observable por parte de la actividad, de manera que sea la propia actividad la que, usando la referencia al *viewmodel*, observe el estado, sin que el *viewmodel* tenga ninguna referencia a la actividad.

Uno de estos contenedores observables son los `StateFlow` de la librería de corutinas de Kotlin, que son ideales para este uso.

---

## 2. Factoría de viewmodels

Como hemos indicado anteriormente, la función `viewModels(factoryInstanceLambda)` recibe una lambda en la que podemos construir el objeto factoría `ViewModelProvider.Factory` que debe usarse para crear el objeto *viewmodel*. `ViewModelProvider.Factory` es una interfaz cuyo método `create()` debe retornar el objeto *viewmodel* correspondiente.

Si el constructor de nuestra clase que extiende de `ViewModel` ha sido definido de manera que reciba algún parámetro distinto al de la factoría por defecto, estaremos obligados a proporcionar un objeto factoría que construya el *viewmodel*.

De hecho, será muy habitual que nuestro *viewmodel* reciba como parámetro el objeto `Application`, con el objetivo de tener acceso a un contexto que no esté asociado a la actividad, de manera que podamos acceder a los recursos desde el *viewmodel*.

Para facilitarnos la tarea de pasar a la factoría ciertos elementos del sistema, como por ejemplo el objeto `Application`, el método `create()` de la interfaz recibe como argumento un objeto `CreationExtras` con determinados objetos del sistema, que serán accesibles a través del método `get()` pasándole una clave predeterminada. En el caso del objeto `Application`, dicha clave será `APPLICATION_KEY`.

También será normal que tengamos que proporcionar al constructor del *viewmodel* objetos de comunicación con la capa inmediatamente superior a la capa de la interfaz de usuario. Por ejemplo, si no existe una capa de dominio y la capa superior es directamente la capa de datos, normalmente deberemos pasar a nuestro *viewmodel* un objeto que implemente una interfaz `Repository` que represente un repositorio de la capa de datos.

En el siguiente ejemplo se crea un objeto factoría en el `companion object` de la clase `MainViewModel`, que permite crear un objeto de dicha clase `MainViewModel` pasándole el objeto `DefaultRepository` como repositorio y el objeto `Application`. En la construcción perezosa del *viewmodel* se indica el objeto factoría a usar:

**`app/src/main/java/[paquete]/MainViewModel.kt`**

```kotlin
class MainViewModel(
    private val repository: Repository,
    private val application: Application,
) : ViewModel() {

    // ...

    companion object {
        val Factory : object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel?> create(modelClass: Class<T>, extras: CreationExtras): T {
                val application = extras[APPLICATION_KEY]
                if (modelClass.isAssignableFrom(MainViewModel::class.java)) {
                    return MainViewModel(DefaultRepository, application) as T
                }
                throw IllegalArgumentException("Must provide MainViewModel class")
            }
        }
    }
}
```

**`app/src/main/java/[paquete]/MainActivity.kt`**

```kotlin
class MainActivity : AppCompatActivity() {

    private val viewModel: MainViewModel by viewModels { MainViewModel.Factory }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // The viewModel will be obtained the first time we use it.
        // ...
    }

    // ...
}
```

> [!warning] Ojo con el ejemplo
> En los apuntes del aula el ejemplo mezcla en una misma clase el `MainViewModel` y el código de la actividad (`by viewModels`, `onCreate`). Aquí se han separado las dos piezas: la clase `MainViewModel` con su factoría y la actividad que la construye.

---

## 3. Escenario 5: Actividad en la back stack y cambio de configuración

Este escenario ocurre cuando una actividad llama a otra y, estando esta última en primer plano, se produce un cambio de configuración.

> [!note]- 🖼️ Imagen: Escenario 5
> En los apuntes del aula hay aquí una imagen; solo se ve con la sesión iniciada: [abrir imagen](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/244507/mod_resource/content/1/files/lifecycle-scene5.png)

Como vemos, todas las actividades en la *back stack* son destruidas si se produce un cambio de configuración y se vuelven a crear cuando ocupan la cima de la pila. El *viewmodel* de dichas actividades será preservado. Por tanto, es importante preservar el estado no solo de la actividad que se encuentre en primer plano, sino de todas las actividades de nuestra aplicación.

---

## 4. Uso de StateFlow para contener el estado de la actividad en el ViewModel

En nuestro *viewmodel* definiremos el contenedor de nuestro estado usando `MutableStateFlow<MainState>`, siendo `MainState` una clase con distintas propiedades que forman parte del estado.

Para actualizar el estado usaremos el método `update(lambda: (T) -> T)` del `MutableStateFlow<T>`. En el siguiente ejemplo suponemos que `MainState` dispone de una propiedad `val points: Int`, que inicialmente vale 0. Cuando la actividad llame al método `onIncrement()` del *viewmodel*, se actualizará el objeto `MainState` contenido en el `MutableStateFlow`, proporcionando uno nuevo creado a partir del anterior, pero en el que la propiedad `points` está incrementada respecto al valor correspondiente en el objeto `MainState` anterior.

**MainViewModel**

```kotlin
class MainViewModel(
    private val repository: Repository,
    private val application: Application,
) : ViewModel() {

    private val _state: MutableStateFlow<MainState> =
        MutableStateFlow(MainState())
    val state: StateFlow<MainState> = _state

    fun onIncrement() {
        _state.update { it.copy(points = it.points + 1) }
    }

    // ...
}
```

---

## 5. Recolección del estado desde la actividad

Para recolectar un *flow* de forma segura desde una actividad deberemos hacer uso de funciones disponibles en la siguiente librería, cuya dependencia deberemos agregar al archivo `build.gradle.kts` de nuestro módulo:

**`build.gradle.kts` del módulo**

```kotlin
dependencies {
    // ...
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:X.X.X")
}
```

Así, debemos hacer uso de la *suspend function* especial llamada `repeatOnLifecycle(lifecycleState, lambda)`. Dado que se trata de una *suspend function*, deberemos lanzarla en una corutina, haciendo uso del *coroutine scope* proporcionado por la propiedad `lifecycleScope` de la actividad:

**Clase MainActivity**

```kotlin
class MainActivity : AppCompatActivity() {
    // ...

    override fun onCreate(savedInstanceState: Bundle?) {
        // ...
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                // ...
            }
        }
    }
}
```

Al ejecutar `repeatOnLifecycle(lifecycleState, lambda)` la corutina en la que se ha lanzado es suspendida hasta que el ciclo de vida alcance el estado `DESTROYED`.

Internamente, `repeatOnLifecycle(lifecycleState, lambda)` ejecutará en una nueva corutina la lambda recibida cuando el ciclo de vida alcance el estado indicado, y la cancelará cuando abandone dicho estado. Por ejemplo, si hemos pasado como argumento para el estado el valor `Lifecycle.State.STARTED`, la corutina para ejecutar la lambda será lanzada cuando la actividad esté en estado `STARTED`, y la corutina será cancelada cuando pase al estado `STOPPED`. Dentro de la lambda realizaremos la operación de recolección del flujo, que será cancelada cuando se cancele la corutina.

**Clase MainActivity**

```kotlin
class MainActivity : AppCompatActivity() {
    // ...

    override fun onCreate(savedInstanceState: Bundle?) {
        // ...
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.state.collect {
                    // ...
                }
            }
        }
    }
}
```

De esta manera, podríamos decir que, gracias a este uso de `repeatOnLifecycle(lifecycleState, lambda)`, cada vez que la actividad pase al estado `STARTED`, ya sea porque se acaba de iniciar o porque la actividad ha dejado de estar en *background*, se realiza la recolección del flujo; y cada vez que la actividad pasa al estado `STOPPED`, por ejemplo cuando pasamos nuestra aplicación a *background*, la recolección del flujo será cancelada.

Debemos tener en cuenta que, por la naturaleza secuencial por defecto de las corutinas, si dentro de la lambda de `repeatOnLifecycle(lifecycleState, lambda)` recolectamos de varios flujos distintos, para que dicha recolección se pueda realizar en paralelo es necesario que lancemos una corutina hija independiente para cada recolección, mediante el *coroutine builder* `launch()`.

Así, en el siguiente ejemplo, con el objetivo de observar de forma independiente los cambios en cada propiedad, creamos flujos independientes para cada propiedad usando el operador `map()` del `StateFlow` correspondiente al estado, y lanzamos una corutina de recolección para cada una de las propiedades.

**Clase MainActivity**

```kotlin
class MainActivity : AppCompatActivity() {
    // ...

    override fun onCreate(savedInstanceState: Bundle?) {
        // ...
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                launch {
                    viewModel.state.map(it.points).collect {
                        // ...
                    }
                }
                launch {
                    viewModel.state.map(it.otherProperty).collect {
                        // ...
                    }
                }
            }
        }
    }
}
```

---

## 6. Envío de mensajes desde el ViewModel a la UI

Como ya hemos comentado, nuestro `ViewModel` va a contener prácticamente toda la «lógica» de la interfaz de usuario de una pantalla, mientras que la actividad simplemente se encargará de detectar la interacción del usuario y de actualizar la interfaz de usuario atendiendo al estado establecido en el `ViewModel`.

Sin embargo, no todo lo que produce el `ViewModel` es estado. Algunos eventos son «de un solo uso», en el sentido de que, una vez que se «consumen», no se pueden volver a consumir. Por ejemplo, un evento para mostrar un mensaje o un evento para navegar a otra pantalla.

Modelar este tipo de eventos como estado no parece ser la mejor opción, ya que esto requeriría volver a cambiar el estado una vez consumido el evento. Por este motivo, parece más apropiado usar un enfoque diferente, como el de establecer un canal de comunicación entre el *viewmodel* y la actividad, de manera que los eventos puedan ser enviados desde el *viewmodel* y recolectados desde la actividad para su consumo una única vez. Para este cometido utilizaremos la clase `Channel` que nos ofrece la librería de corutinas de Kotlin.

Un `Channel` se define como una primitiva de comunicación que permite transferir un flujo de valores entre corutinas. Conceptualmente es muy similar a una `BlockingQueue`, con la diferencia clave de que, en lugar de bloquear el hilo, suspende la corutina.

Para enviar elementos al canal utilizamos la función suspendible `send()` (o su variante no suspendible `trySend()`). Por otro lado, para recibir los elementos, aunque podríamos usar `receive()`, lo más habitual cuando trabajamos con la UI es exponer el canal como un flujo (`Flow`) mediante la función `receiveAsFlow()`. Esto permite a la actividad recolectar los eventos de la misma forma que recolectamos el estado en un `StateFlow`.

Debemos optar por crear un `Channel` con *buffer*, lo que nos permitirá almacenar mensajes en cola para ser mostrados en el momento en que la actividad esté lista para ello.

Además, el `Channel` se expondrá públicamente desde el `ViewModel` en forma de `Flow`, para que la actividad pueda recolectar los mensajes y mostrarlos en la UI de manera similar a como lo hacemos con `StateFlow`. Para obtener un `Flow` a partir de un `Channel`, usaremos el método `receiveAsFlow()`, que devolverá un `Flow` inmutable que emitirá los elementos del `Channel` en el orden en que se envían.

Pero antes es necesario modelar los eventos «de un solo uso» que se pueden comunicar desde el `ViewModel` hacia la actividad. Para ello definiremos una *sealed interface* similar a la siguiente, en la que incluiremos como implementaciones las diferentes variantes de eventos que podamos tener.

**Interfaz MainUiEvent**

```kotlin
sealed interface MainUiEvent {
    // Para mensajes
    data class ShowMessage(
        val message: String,
        val actionText: String? = null,
        val action: (() -> Unit)? = null
    ) : MainUiEvent

    // Ejemplos de otros posibles eventos...

    // Navegación a la pantalla de Detail
    data class NavigateToDetail(val id: Long) : MainUiEvent

    // Navegar hacia atrás
    object NavigateBack : MainUiEvent
}
```

En el `ViewModel` deberemos definir un `Channel<MainUiEvent>` con *buffer*. Dicho canal será privado, para que no pueda ser modificado desde fuera del `ViewModel`, pero expondremos un `Flow<MainUiEvent>` público que permita recolectar los eventos desde la actividad.

**Clase MainViewModel**

```kotlin
class MainViewModel(
    // ...
) : ViewModel() {

    // Usamos Channel.BUFFERED para que guarde eventos si la UI no está lista.
    private val _events = Channel<MainUiEvent>(Channel.BUFFERED)

    // Se expone como Flow inmutable al exterior, para que se pueda recolectar.
    val events = _events.receiveAsFlow()

    private fun sendEvent(event: MainUiEvent) {
        viewModelScope.launch {
            _events.send(event)
        }
    }

    // ...
}
```

Nuestra actividad estará a la escucha de los eventos emitidos por dicho `Flow<MainUiEvent>`, realizando la acción correspondiente atendiendo al evento recibido.

**Clase MainActivity**

```kotlin
class MainActivity : AppCompatActivity() {
    // ...

    private fun observeViewModel() {
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                // ...
                launch {
                    viewModel.events.collect { event ->
                        handleEvent(event)
                    }
                }
            }
        }
    }

    private fun handleEvent(event: MainUiEvent) {
        when (event) {
            is MainUiEvent.ShowMessage -> showUiMessage(event)
            is MainUiEvent.NavigateToDetail -> navigateToDetail(event.id)
            is MainUiEvent.NavigateBack -> navigateBack()
        }
    }

    private fun showUiMessage(event: MainUiEvent.ShowMessage) {
        Snackbar.make(
            binding.root,
            event.message,
            Snackbar.LENGTH_LONG
        ).apply {
            if (event.actionText != null && event.action != null) {
                setAction(event.actionText) { event.action.invoke() }
            }
        }.show()
    }

    // Métodos para la navegación
    private fun navigateToDetail(id: Long) {
        // ...
    }

    private fun navigateBack() {
        // ...
    }
}
```

---

## 7. Ejercicio

> [!question] Ejercicio · Proyecto ViewModel
> En este proyecto debes desarrollar una aplicación cuya actividad `MainActivity` permite controlar el marcador de un partido de baloncesto. La actividad mostrará el marcador del equipo local y del equipo visitante y unos botones para cuando cada equipo marque un tiro libre, una canasta de dos puntos o un triple. Además, mostrará un botón para salvar el resultado de forma permanente, de manera que se llame a un método del repositorio de la capa de datos, que tan solo mostrará un log a través del método `Log.d(mensaje)`.

> [!note]- 🖼️ Imagen: Proyecto ViewModel
> En los apuntes del aula hay aquí una imagen; solo se ve con la sesión iniciada: [abrir imagen](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/244507/mod_resource/content/1/files/prViewModel.gif)

---

## Esquema resumen de conceptos clave

| Concepto | Sintaxis | Idea clave |
| --- | --- | --- |
| `ViewModel` | `androidx.lifecycle:lifecycle-viewmodel-ktx` | Sobrevive a los cambios de configuración. |
| Ciclo de vida | `onCleared()` | Se llama al finalizar la actividad; libera recursos. |
| Creación | `by viewModels()` · `by viewModels { Factory }` | Se obtiene la primera vez que se usa. |
| Sin referencias a la actividad | Usar `Application` como contexto | Evita *memory leaks*. |
| Factoría | `ViewModelProvider.Factory.create(modelClass, extras)` | Necesaria si el constructor recibe parámetros. |
| `CreationExtras` | `extras[APPLICATION_KEY]` | Da acceso al objeto `Application`. |
| Estado | `MutableStateFlow<MainState>` + `update { }` · `StateFlow` público | El *viewmodel* expone el estado; la actividad lo observa. |
| Recolección | `lifecycleScope.launch { repeatOnLifecycle(STARTED) { collect { } } }` | Recolecta solo entre `STARTED` y `STOPPED`. |
| Varios flujos | `launch { state.map { }.collect { } }` | Cada recolección en su propia corutina. |
| Eventos de un solo uso | `Channel<MainUiEvent>(Channel.BUFFERED)` + `receiveAsFlow()` | Canal privado y `Flow` público. |
| Modelo de eventos | `sealed interface MainUiEvent` | `ShowMessage`, `NavigateToDetail`, `NavigateBack`… |

## Relaciones

- Tema anterior: [[17 - Cambio de configuración]]
- [[14 - Actividades y tareas]] — el ciclo de vida y la *back stack*.
- [[16 - Resultado de una actividad]] — la Activity Result API.
- [[11 - Cards y FABs]] — el `Snackbar` con acción del ejemplo de eventos.
- Índice: [[DAM/Programacion_Multimedia_y_Dispositivos_Moviles/Indice|Índice de PMDM]]

## Para repasar

- [ ] Explicar qué es un `ViewModel` y por qué sobrevive al cambio de configuración.
- [ ] Crear el *viewmodel* en la actividad con `by viewModels`.
- [ ] Crear una factoría cuando el constructor recibe parámetros.
- [ ] Explicar por qué el `ViewModel` no puede referenciar la actividad.
- [ ] Exponer el estado con `StateFlow` y recolectarlo con `repeatOnLifecycle`.
- [ ] Enviar eventos de un solo uso con `Channel` + `receiveAsFlow`.
