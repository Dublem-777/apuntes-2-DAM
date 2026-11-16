---
asignatura: Optativa
tema: 19
tipo: tema
estado: completo
fecha: 2026-11-04
tags:
  - DAM/tema
  - DAM/optativa/android-viewmodel-savedstate
---

# 19 · ViewModel-SavedState

> [!info] Asignatura
> **Optativa** · [[DAM/Programacion_Multimedia_y_Dispositivos_Moviles/Indice|temario en Programación Multimedia y Dispositivos Móviles]] · Tema 19 · Android (vistas)
> Tema anterior: [[18 - ViewModel]]

> [!info] Material de referencia
> [ViewModel-SavedState](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/244507/mod_resource/content/1/a19%20-%20ViewModel-SavedState/)

## Índice del tema

- [[#1. ViewModel vs. onSaveInstanceState(bundle)]]
- [[#2. Escenario 6: Actividad en la back stack y el proceso de la aplicación es matado]]
- [[#3. ViewModel-SavedState]]
- [[#4. Ejercicio]]

---

## 1. ViewModel vs. onSaveInstanceState(bundle)

Aunque lo pueda parecer en un primer momento, `ViewModel` no es exactamente un reemplazo de `onSaveInstanceState(bundle)`. Debemos tener en cuenta que si el sistema finaliza la actividad por falta de recursos, su `ViewModel` será destruido. Sin embargo, en estas condiciones el sistema, antes de finalizar la actividad, sí que llama a `onSaveInstanceState(bundle)` para que almacene la información necesaria para preservar el estado, de manera que dicho *bundle* es entregado al método `onCreate(bundle)` cuando se abra de nuevo la actividad.

Por ejemplo, en el Proyecto ViewModel, si estando en la aplicación pulsamos la tecla Home y luego paramos la ejecución desde la ventana de *Logcat* para simular que el sistema la destruye (pulsando con el botón derecho del ratón sobre una línea del *logcat* correspondiente a la aplicación y pulsando el menú «Kill process»), cuando volvamos a lanzar la aplicación desde el *launcher*, la aplicación no iniciará con el marcador que tenía antes de ser destruida, sino que comenzará con un marcador de 0 a 0.

El motivo es que el objeto `MainUiState` no ha sido preservado, dado que el *ViewModel* es destruido al destruir la actividad. Lo óptimo sería que el usuario de la aplicación pudiera continuar como si nada hubiera sucedido.

Por tanto, lo que se recomienda es utilizar `ViewModel` para almacenar todos los datos del estado de la interfaz de usuario (por ejemplo, el objeto que representa el usuario que se esté mostrando en pantalla) y, adicionalmente, usar algún mecanismo, como el método `onSaveInstanceState(bundle)`, para **preservar en el *bundle* la mínima información necesaria para poder recargar la información mostrada en la actividad en caso de que el *viewmodel* haya sido destruido**.

---

## 2. Escenario 6: Actividad en la back stack y el proceso de la aplicación es matado

Este escenario ocurre cuando el proceso de una aplicación que tiene varias actividades en la *back stack* es matado por el sistema por falta de recursos y después el usuario vuelve a lanzar la aplicación.

> [!note]- 🖼️ Imagen: Escenario 6
> En los apuntes del aula hay aquí una imagen; solo se ve con la sesión iniciada: [abrir imagen](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/244507/mod_resource/content/1/files/lifecycle-scene6.png)

Como vemos en el diagrama, cuando el usuario vuelve a lanzar la aplicación después de haber sido destruida por el sistema por falta de recursos, el sistema muestra la actividad que estuviera en la cima de la *back stack* cuando se destruyó la aplicación y mantiene una referencia a qué actividades estaban en la *back stack* en ese momento. Si el usuario pulsa la tecla Back, se vuelve a crear la actividad cuya referencia se mantenía en la *back stack*.

---

## 3. ViewModel-SavedState

Lo más sencillo sería que el *ViewModel* pudiera preservar y recuperar directamente datos que se quiera que sean preservados incluso si el *ViewModel* es destruido.

Para asistirnos en dicha tarea, la librería de soporte nos proporciona el artefacto conocido como *viewmodel-savedstate*. Para poder usarlo deberemos añadir la siguiente dependencia en el archivo `build.gradle.kts` del módulo correspondiente:

**`app/build.gradle.kts`**

```kotlin
dependencies {
    // ...
    implementation("androidx.lifecycle:lifecycle-viewmodel-savedstate:X.X.X")
}
```

Para que nuestro *viewmodel* pueda preservar el estado usando esta librería, es necesario que su constructor reciba un objeto de la clase `SavedStateHandle`.

Con objeto de facilitarnos la tarea de obtener un objeto `SavedStateHandle` asociado a la actividad, el objeto de tipo `CreationExtras` recibido por el método `create()` del `ViewModel.Factory` posee el método `createSavedStateHandle()`, que nos devolverá un objeto `SavedStateHandle` del objeto `extras`.

La clase `SavedStateHandle` representa una especie de mapa de entradas clave-valor, que serán automáticamente preservadas cuando la actividad sea destruida. De esta manera, el *viewmodel* puede almacenar en el objeto `SavedStateHandle` la información mínima que queremos que sea preservada incluso si el sistema destruye la aplicación por falta de recursos.

La clase `SavedStateHandle` proporciona los métodos `get(key)` y `set(key, value)` para, respectivamente, recuperar y almacenar un valor del mapa.

Además, si nuestro *viewmodel* va a trabajar con dicha información en forma de objeto `StateFlow`, la clase `SavedStateHandle` nos permite, mediante el método `getStateFlow(key, initialValue)`, obtener un `StateFlow` asociado al elemento correspondiente a la clave indicada, de manera que su valor corresponderá al de dicho elemento. Además, si se actualiza el valor asociado a la clave en el `SavedStateHandle`, el `StateFlow` recibirá el nuevo valor.

Así, en el siguiente ejemplo, cada vez que desde la actividad se llama al método `setQuery()` del *viewmodel*, se actualiza automáticamente el `StateFlow` asociado a la clave `STATE_QUERY` y, gracias al operador de *flows* `flatMapLatest()`, se actualiza automáticamente el flujo `filteredData` con el flujo resultante de llamar al método `getFilteredData()` del repositorio:

**ViewModel con SavedStateHandle**

```kotlin
private const val STATE_QUERY = "STATE_QUERY"

class MainViewModel(
    private val repository: Repository,
    private val application: Application,
    private val savedStateHandle: SavedStateHandle
) : ViewModel() {

    val filteredData: StateFlow<List<String>> =
        savedStateHandle.getStateFlow<String>(STATE_QUERY)
            .flatMapLatest { query ->
                repository.getFilteredData(query)
            }

    fun setQuery(query: String) {
        savedStateHandle[STATE_QUERY] = query
    }

    // ...

    class Factory(val repository: Repository) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(
            modelClass: Class<T>,
            extras: CreationExtras
        ): T = when (modelClass) {
            MainViewModel::class.java -> {
                val application =
                    checkNotNull(
                        extras[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY]
                    )
                val savedStateHandle = extras.createSavedStateHandle()
                MainViewModel(repository, application, savedStateHandle)
            }
            else -> throw IllegalArgumentException("Unknown class $modelClass")
        } as T
    }

}
```

---

## 4. Ejercicio

> [!question] Ejercicio
> Modifica el Proyecto ViewModel de una entrada anterior para que las puntuaciones de los equipos de casa y visitante se conserven incluso si se mata el proceso asociado a la aplicación.

---

## Esquema resumen de conceptos clave

| Concepto | Sintaxis | Idea clave |
| --- | --- | --- |
| `ViewModel` vs `onSaveInstanceState` | — | Si el proceso muere, el `ViewModel` se destruye; `onSaveInstanceState` guarda el estado mínimo. |
| Qué guardar | `ViewModel` = estado completo · `Bundle` = lo mínimo | El *bundle* permite recargar tras la muerte del proceso. |
| Escenario 6 | Proceso matado con actividades en la *back stack* | El sistema recrea la cima y mantiene las referencias de la pila. |
| Dependencia | `androidx.lifecycle:lifecycle-viewmodel-savedstate` | Artefacto *viewmodel-savedstate*. |
| `SavedStateHandle` | `get(key)` · `set(key, value)` | Mapa clave-valor preservado ante la muerte del proceso. |
| Construir el *handle* | `extras.createSavedStateHandle()` | En el `create()` de la factoría. |
| `StateFlow` asociado | `getStateFlow(key, initialValue)` | Emite el valor de la clave y se actualiza al cambiarla. |
| Factoría | `Factory(repository) : ViewModelProvider.Factory` | Recibe el repositorio y construye el *viewmodel* con `Application` y `SavedStateHandle`. |

## Relaciones

- Tema anterior: [[18 - ViewModel]]
- [[17 - Cambio de configuración]] — `onSaveInstanceState` y `onRestoreInstanceState`.
- [[14 - Actividades y tareas]] — el ciclo de vida y la *back stack*.
- [[16 - Resultado de una actividad]] — la Activity Result API y el resultado entre actividades.
- Índice: [[DAM/Programacion_Multimedia_y_Dispositivos_Moviles/Indice|Índice de PMDM]]

## Para repasar

- [ ] Explicar en qué se diferencia `ViewModel` de `onSaveInstanceState`.
- [ ] Describir el escenario 6.
- [ ] Añadir `SavedStateHandle` al `ViewModel` y construirlo en la factoría.
- [ ] Guardar y recuperar valores con `SavedStateHandle`.
- [ ] Obtener un `StateFlow` con `getStateFlow(key, initialValue)`.
