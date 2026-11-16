---
asignatura: Optativa
tema: 22
tipo: tema
estado: completo
fecha: 2026-11-04
tags:
  - DAM/tema
  - DAM/optativa/android-corutinas
---

# 22 · Corutinas

> [!info] Asignatura
> **Optativa** · [[DAM/Programacion_Multimedia_y_Dispositivos_Moviles/Indice|temario en Programación Multimedia y Dispositivos Móviles]] · Tema 22 · Android (vistas)
> Tema anterior: [[21 - Listas desplegables]]

> [!info] Material de referencia
> [Corutinas](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/244507/mod_resource/content/1/a22%20-%20Corutinas/)

## Índice del tema

- [[#1. ¿Qué es una corrutina?]]
- [[#2. ¿Para qué podemos usar las corrutinas?]]
- [[#3. Hacer que una función sea suspendible]]
- [[#4. Coroutine builder]]
- [[#5. Coroutine scope]]
- [[#6. Subámbitos]]
- [[#7. Coroutine dispatcher]]
- [[#8. Cambio de contexto]]
- [[#9. Las corrutinas son por defecto secuenciales]]
- [[#10. async()]]
- [[#11. Flujos asíncronos con Flow]]
- [[#12. Constructores de flows]]
- [[#13. Operadores intermedios en flows]]
- [[#14. Manejo de errores en Flow con el operador catch]]
- [[#15. Cambiando el contexto del flow con flowOn]]
- [[#16. Combinación de flows]]
- [[#17. Flujos calientes (hot flows)]]
- [[#18. StateFlow]]
- [[#19. Convertir un Flow en un StateFlow]]
- [[#20. Emisión de eventos con SharedFlow y MutableSharedFlow]]
- [[#21. Recolección de flujos desde actividad (o fragmento)]]

---

## 1. ¿Qué es una corrutina?

El enfoque de Kotlin para trabajar con código asíncrono es el uso de corrutinas (*coroutines*), que corresponde a la idea de que una función puede suspender su ejecución en algún momento y reanudarla más tarde. Este tipo de funciones reciben el nombre de ***suspending function*** (función que se puede suspender).

Cuando una corrutina se suspende, el hilo en el que se estaba ejecutando es liberado y se puede utilizar para ejecutar otra corrutina o reanudar otra que había sido suspendida.

Gracias al uso de corrutinas, el desarrollador puede escribir código asíncrono no bloqueante de una forma muy similar a como escribiría código síncrono bloqueante, por lo que no necesita cambiar de modelo de programación ni aprender una nueva API.

La única palabra reservada que ha sido incorporada al propio lenguaje de programación Kotlin para el trabajo con corrutinas ha sido `suspend`. Todo el resto de funcionalidad de las corrutinas se ha creado en forma de librería.

Para poder trabajar con corrutinas en nuestros proyectos es necesario que creemos un proyecto Gradle de Kotlin y en el archivo `build.gradle.kts` del módulo correspondiente incluyamos las siguientes dependencias:

**`build.gradle.kts` del módulo**

```kotlin
dependencies {
    // ...
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:X.X.X")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:X.X.X")
}
```

---

## 2. ¿Para qué podemos usar las corrutinas?

Por ejemplo, supongamos que queremos eliminar un estudiante y reconsultar la lista de estudiantes actualizada después de la eliminación, para finalmente publicar a la UI la lista de estudiantes actualizada, por ejemplo a través de un `MutableStateFlow`.

Estas operaciones presentan varios problemas:

- La operación de eliminación del estudiante no es inmediata, por ejemplo porque se esté llevando a cabo en una base de datos, por lo que no se debe realizar en el hilo principal, sino que deberíamos realizarla de forma asíncrona, de manera que cuando estuviera disponible el resultado «se nos avisara».
- La operación de obtener la lista de estudiantes actualizada solo debe comenzar una vez que se haya completado la eliminación del estudiante. Además, esta operación tampoco es inmediata, por ejemplo porque se esté llevando a cabo en una base de datos, por lo que se debe realizar fuera del hilo principal y de forma asíncrona.
- La operación de publicar la lista actualizada de estudiantes solo debe comenzar una vez que se haya completado la obtención de la lista actualizada. Además, queremos que se realice en el hilo principal, dado que corresponde a datos que serán mostrados por la UI.
- Si se produce un error en la eliminación del estudiante, queremos capturar el error, para por ejemplo mostrar un mensaje informativo al usuario.

Como vemos, para que las corrutinas sean efectivas para llevar a cabo esta tarea, será necesario que nos permitan:

- Indicar que una función es suspendible, como por ejemplo la función de eliminar el estudiante, o la de consultar los estudiantes.
- Indicar en qué hilo de ejecución se debe ejecutar una determinada operación, cambiando dinámicamente de hilo cuando sea necesario.
- Que las operaciones se ejecuten secuencialmente, una detrás de la otra, a pesar de que sean operaciones asíncronas.

El empleo de corrutinas nos va a permitir solucionar estos problemas de forma sencilla y elegante. Veamos cómo quedaría el código, que después analizaremos poco a poco:

**Eliminación de alumno con corrutinas**

```kotlin
class MainViewModel(private val repository: Repository) : ViewModel() {

    private val _students: MutableStateFlow<List<Student>> = MutableStateFlow(emptyList())
    val students: StateFlow<List<Student>>
        get() = _students

    init {
        viewModelScope.launch {
            _students.value = repository.queryStudents()
        }
    }

    fun deleteStudent(student: Student) {
        viewModelScope.launch {
            try {
                repository.deleteStudent(student)
                _students.value = repository.queryStudents()
            } catch (e: Exception) {
                // ...
            }
        }
    }
}

interface Repository {
    suspend fun queryStudents(): List<Student>
    suspend fun deleteStudent(student: Student)
}

object DefaultRepository : Repository {
    private var students: List<Student> = listOf(
        Student(1, "Baldomero", 18),
        Student(2, "Germán Ginés", 21),
        Student(3, "Rodolfo", 22)
    )

    override suspend fun queryStudents(): List<Student> = withContext(Dispatchers.IO) {
        delay(100)
        students.sortedBy { it.name }
    }

    override suspend fun deleteStudent(student: Student) = withContext(Dispatchers.IO) {
        delay(100)
        students = students - student
    }
}
```

Este código lanzará una operación de larga duración sin bloquear el hilo principal. Los métodos `queryStudents()` y `deleteStudent()` son lo que se conoce como funciones suspendibles, de ahí la palabra clave `suspend` en su definición. Con esta palabra reservada estamos indicando al compilador que haga lo necesario para que la función sea suspendible.

Las funciones suspendibles solo pueden ser llamadas desde dentro de una corrutina o desde otra función suspendible. No podemos llamar a una función suspendible desde fuera de una corrutina. En el *viewmodel*, cada vez que llamamos a `viewModelScope.launch { ... }` estamos creando una corrutina.

Por defecto, el código de una corrutina es secuencial. Esto quiere decir en la práctica que, si la corrutina llama a una función suspendible y después a otra función, hasta que no termina de ejecutarse la primera (incluso si se ha suspendido y reanudado) no comienza a ejecutarse la segunda.

En nuestro ejemplo, hasta que no termina de ejecutarse `repository.deleteStudent()` no empieza a ejecutarse `repository.queryStudents()`, y hasta que no termina de ejecutarse `repository.queryStudents()` no se establece la asignación `_students.value = ...`.

La función `delay()` usada en el código anterior suspende la ejecución de la corrutina los milisegundos indicados. Digamos que es parecido a `Thread.sleep()`, pero en vez de bloquear el hilo, simplemente suspende la corrutina.

Como podemos apreciar, el uso de las corrutinas ofrece numerosas ventajas frente a otros enfoques asíncronos:

- La firma de la función sigue siendo exactamente la misma. La única diferencia es que se le añade la palabra reservada `suspend`.
- El tipo de retorno de la función es el tipo real que queremos retornar, y no necesita ser envuelto en ningún otro tipo.
- El código sigue escribiéndose como si estuviéramos escribiendo código síncrono, de arriba a abajo, sin necesidad de ninguna sintaxis especial, más allá del uso de una función llamada `launch()`, que se ejecuta sobre un ámbito (*scope*) y que esencialmente pone en marcha la corrutina, como estudiaremos con detenimiento más adelante.
- El modelo de programación y las APIs siguen siendo las mismas. Podemos seguir usando bucles, manejo de excepciones, estructuras condicionales, etc., y no hay necesidad de aprender un conjunto completo de nuevas APIs.

---

## 3. Hacer que una función sea suspendible

Para hacer que una función sea suspendible, y por tanto llamable desde una corrutina, simplemente debemos usar la palabra reservada `suspend` antes de `fun` a la hora de definirla. Por ejemplo, las siguientes funciones del repositorio se definen como suspendibles:

**Funciones suspendibles**

```kotlin
interface Repository {
    suspend fun queryStudents(): List<Student>
    suspend fun deleteStudent(student: Student)
}
```

Un aspecto importantísimo es que **una función suspendible solo puede ser llamada desde otra función suspendible o desde una corrutina**, luego deberemos aprender cómo construir una corrutina, algo que haremos a través de lo que se conoce como *coroutine builder* (constructor de corrutina).

---

## 4. Coroutine builder

Para lanzar una corrutina debemos usar lo que se conoce como ***coroutine builder*** (constructor de corrutina). Para iniciar una corrutina de la que **no** esperamos obtener un valor usaremos el *coroutine builder* `launch()`. Más adelante veremos otro *coroutine builder* llamado `async()`.

Todos los *coroutine builders* reciben como argumento una *lambda with receiver*, que corresponde al código que queremos que se ejecute en la corrutina, que dispondrá de un receptor correspondiente al *coroutine scope* (ámbito de corrutinas) en el que se está ejecutando. Como veremos más adelante, esto permite lanzar desde una corrutina, corrutinas hijas.

En Android se nos proporcionan varios *coroutine scopes* predefinidos desde los que podemos lanzar corrutinas, pero el que utilizaremos habitualmente corresponde a la propiedad `viewModelScope` de todos los `ViewModel`, que nos permite lanzar corrutinas desde nuestro `ViewModel`. Por ejemplo:

**Coroutine builder**

```kotlin
scope.launch {
    // Aquí this hace referencia al ámbito scope.
    // ...
}
```

Debemos tener en cuenta que la llamada a un *coroutine builder*, como `launch()`, retornará inmediatamente, al representar tareas asíncronas. El valor retornado por `launch()` es un objeto de la clase `Job`, que representa un manejador de la corrutina. Podemos usar este `Job` para gestionar el ciclo de vida de la corrutina que acabamos de crear.

Así, podremos usar su método `join()`, que es una *suspend function* que hace que la corrutina actual se suspenda hasta que el `Job` al que se refiere haya completado su ejecución (ya sea que termine normalmente o que sea cancelado).

También podemos usar su método `cancel()`, para indicar que el `Job` debe ser cancelado. Es importante entender que la cancelación es cooperativa. El `Job` no se detiene mágicamente; la corrutina que se está ejecutando debe verificar si ha sido cancelada para detenerse, como estudiaremos más adelante.

---

## 5. Coroutine scope

Como acabamos de ver, podemos gestionar nuestras corrutinas usando el objeto `Job` que obtenemos al lanzarlas. Sin embargo, esto no será lo habitual, ya que es mucho más recomendable usar técnicas de **concurrencia estructurada**.

La concurrencia estructurada es el pilar de las corrutinas en Kotlin. Se basa en la idea de que las corrutinas se lanzan dentro de un ámbito (*scope*), creando una jerarquía.

Esto define reglas claras para el ciclo de vida, la cancelación y el manejo de errores:

- Cuando una corrutina (padre) lanza otra (hija), se establece una relación jerárquica.
- **Espera automática**: una corrutina padre no se completa hasta que todas sus hijas se hayan completado.
- **Cancelación recursiva**: si se cancela una corrutina padre, todas sus hijas se cancelan automáticamente.
- **Propagación de fallos**: si una corrutina hija falla (lanza una excepción), cancela a su padre y a todas sus hermanas.

Para obligarnos a utilizar esta técnica de concurrencia estructurada, los *coroutine builders* solo pueden ser llamados desde lo que se conoce como un ***coroutine scope*** (ámbito de ejecución de corrutinas). De hecho, `launch()` y `async()` son *extension functions* de `CoroutineScope`, que es la interfaz que representa un *coroutine scope*.

El *coroutine scope* determina el tiempo de vida que debe tener una corrutina que sea lanzada en dicho ámbito, ya que al cancelar el ámbito serán canceladas todas las corrutinas lanzadas en él.

Un `CoroutineScope` (ámbito de corrutinas) es fundamental en la concurrencia estructurada. Define el **ciclo de vida** y el **contexto** (como el `Job` padre y el `Dispatcher`) para cualquier corrutina que lancemos dentro de él. Si el ámbito se cancela, todas las corrutinas que se ejecutan en él también se cancelan.

Existen distintas formas de crear un ámbito:

- **`runBlocking` (el constructor bloqueador)**: es la forma más simple de crear un ámbito y es la «puerta de entrada» al mundo de las corrutinas desde el código normal (no suspendido). Crea un nuevo `CoroutineScope` y **bloquea el hilo actual** hasta que todas las corrutinas lanzadas dentro de él hayan completado su ejecución. Lo usaremos principalmente para ejecutar funciones `main` en aplicaciones de consola o para pruebas unitarias (`@Test`). Debemos **evitar su uso en Android** (hilo principal), servidores (hilos de peticiones) o cualquier lugar donde bloquear un hilo sea problemático.

**runBlocking**

```kotlin
fun main() {
    println("Antes de runBlocking")
    // 'this' dentro de la lambda es un CoroutineScope
    runBlocking {
        launch {
            delay(500L)
            println("Hola desde runBlocking")
        }
        println("Dentro de runBlocking")
    }
    println("Después de runBlocking") // Esto solo se imprime cuando el 'launch' termina
}
```

- **`GlobalScope` (el ámbito global)**: se trata de un ámbito predefinido que vive mientras dure toda nuestra aplicación. Lanza corrutinas en un ámbito «global». No están atadas a ningún `Job` específico de nuestro código, por lo que no se adhieren a la concurrencia estructurada. **Su uso está muy desaconsejado**, porque es fácil crear «fugas» de trabajo (*work leaks*), al no tener un `Job` para controlarla o cancelarla fácilmente. La tarea se ejecutará hasta que termine o la aplicación muera.

**GlobalScope**

```kotlin
fun main() = runBlocking {
    // GlobalScope.launch es "fire and forget"
    GlobalScope.launch {
        delay(1000L)
        println("Hola desde GlobalScope (¡uso desaconsejado!)")
    }
    println("GlobalScope lanzado")
    delay(2000L) // Necesitamos esperar o el main terminaría antes
}
```

- **`CoroutineScope()` (creación manual)**: es la forma totalmente manual. Creamos nuestra propia implementación de `CoroutineScope` combinando un `CoroutineContext`. Usamos el constructor `CoroutineScope()` y le pasamos el contexto que queremos que gestione. Normalmente, dicho contexto corresponde a un `Dispatcher` (dónde se ejecuta) y a un `Job` (cómo se gestiona su vida). Lo usaremos en clases personalizadas que necesitan gestionar su propio ciclo de vida de corrutinas y no están cubiertas por los ámbitos de *frameworks* (ej. en un componente de *backend*). Debemos ser conscientes de que en este caso **somos responsables de cancelar** el ámbito manualmente cuando ya no se necesite, para evitar fugas.

**CoroutineScope()**

```kotlin
// Una clase que gestiona su propio ciclo de vida
class MyComponent {
    // Creamos un Job (preferiblemente SupervisorJob para que un fallo en una corrutina no cancele todo el ámbito)
    private val job = SupervisorJob()
    // Creamos el ámbito combinando el Job y un Dispatcher
    val scope = CoroutineScope(Dispatchers.Default + job)

    fun startDoingWork() {
        scope.launch {
            // ... hacer trabajo en segundo plano ...
            println("Trabajo en MyComponent en progreso...")
            delay(1000L)
            println("Trabajo en MyComponent terminado.")
        }
    }

    // ¡DEBEMOS CANCELARLO!
    fun destroy() {
        println("Cancelando el ámbito de MyComponent")
        job.cancel() // Cancela el Job, y por tanto el ámbito
    }
}

fun main() = runBlocking {
    val component = MyComponent()
    component.startDoingWork()
    delay(1500L)
    component.destroy()
    delay(1000L) // Para dar tiempo a que la cancelación se complete
}
```

Aunque podemos crear nuestros propios ámbitos de corrutinas, en Android tenemos disponibles varios *coroutine scopes* predefinidos:

- **`viewModelScope`**: cada `ViewModel` de Android tiene su propio `viewModelScope`, en forma de propiedad. Este ámbito se **cancela automáticamente** cuando el `ViewModel` es destruido (en el método `onCleared()`). Es la forma recomendada de lanzar corrutinas relacionadas con la UI en Android desde nuestro `ViewModel`.
- **`lifecycleScope`**: las `Activity` y `Fragment` tienen un `lifecycleScope`. Este ámbito está asociado al ciclo de vida del componente de UI y se cancela automáticamente en el evento `onDestroy()`. Nos permite lanzar corrutinas de forma segura (ej. `lifecycleScope.launchWhenStarted { ... }`). Se recomienda usar preferentemente `viewModelScope`.

Veamos un ejemplo de uso de la propiedad `viewModelScope` como ámbito de ejecución de corrutinas, para lanzar una operación asíncrona desde nuestro `ViewModel`:

**viewModelScope coroutine scope**

```kotlin
class MainViewModel(private val repository: Repository) : ViewModel() {

    private val _students: MutableStateFlow<List<Student>> = MutableStateFlow(emptyList())
    val students: StateFlow<List<Student>>
        get() = _students

    init {
        viewModelScope.launch {
            _students.update { repository.queryStudents() }
        }
    }

    // ...
}
```

---

## 6. Subámbitos

Un **subámbito** (o ámbito hijo) es un `CoroutineScope` que se crea *dentro* de otro `CoroutineScope` (el ámbito padre). Es el concepto fundamental que hace funcionar la **concurrencia estructurada** en Kotlin.

Cuando creamos un subámbito, este hereda el contexto de su padre (como el `Dispatcher` en el que se ejecuta), pero obtiene su propio `Job` (un `Job` hijo). Esto crea una jerarquía de «padres» e «hijos» con reglas muy importantes:

- **Cancelación en cascada**: si el `Job` del padre se cancela, todos sus hijos (todos los subámbitos y corrutinas lanzadas dentro de él) se cancelan automáticamente.
- **Espera de finalización**: un `Job` padre no se considera «completado» hasta que *todos* sus `Jobs` hijos hayan terminado su ejecución.

Existen dos *suspend functions* principales para crear un subámbito de forma explícita. La diferencia clave entre ellas es cómo manejan las excepciones:

- **`coroutineScope { ... }`**: es la forma estándar de crear un subámbito. Se usa cuando queremos agrupar varias tareas que dependen unas de otras, y si una falla, todo el grupo debe fallar. Se suspende hasta que todas las corrutinas lanzadas dentro de su bloque terminen. Si *cualquier* corrutina hija falla (lanza una excepción), este ámbito **cancela inmediatamente a todos los demás hijos** y luego se cancela a sí mismo, propagando la excepción hacia arriba (al padre). Es un mecanismo de «fallo rápido»: si una parte del trabajo falla, el trabajo agrupado se detiene por completo.

**coroutineScope**

```kotlin
fun main() = runBlocking {
    println("Padre: Iniciando...")
    try {
        coroutineScope { // Inicia un subámbito
            launch {
                delay(500)
                println("Hijo 1: Terminé (¡pero seré cancelado!)")
            }
            launch {
                delay(100)
                println("Hijo 2: Voy a fallar...")
                throw RuntimeException("¡Fallo del Hijo 2!")
            }
        }
    } catch (e: Exception) {
        println("Padre: Capturé la excepción -> ${e.message}")
    }
    println("Padre: Terminado.")
}
```

- **`supervisorScope { ... }`**: se usa cuando queremos lanzar varias tareas independientes, y el fallo de una **no** debe afectar a las demás. Se suspende hasta que todos sus hijos terminen. Si un hijo falla, el `supervisorScope` **no cancela a sus otros hijos**. La excepción «muere» en el hijo que falló (y debe ser manejada individualmente, por ejemplo, con un `try-catch` dentro de ese `launch` o con un `CoroutineExceptionHandler`). Es ideal para tareas de «disparar y olvidar» (*fire-and-forget*) que no dependen unas de otras.

**supervisorScope**

```kotlin
import kotlinx.coroutines.*

fun main() = runBlocking {
    println("Padre: Iniciando...")
    try {
        supervisorScope { // Inicia un subámbito SUPERVISOR
            launch {
                delay(500)
                // Este hijo NO será cancelado y terminará su trabajo
                println("Hijo 1: Terminé exitosamente.")
            }
            launch {
                delay(100)
                println("Hijo 2: Voy a fallar...")
                throw RuntimeException("¡Fallo del Hijo 2!")
            }
        }
    } catch (e: Exception) {
        // Ojo: La excepción del Hijo 2 se propaga A MENOS que se maneje
        // en el 'launch' o con un CoroutineExceptionHandler.
        // Pero NO cancela al Hijo 1.
        println("Padre: Capturé la excepción -> ${e.message}")
    }

    // Esperamos un poco más para ver que el Hijo 1 termina
    delay(1000)
    println("Padre: Terminado.")
}
```

Es importante entender que `launch { ... }` y `async { ... }` **no** son funciones para crear *subámbitos*, sino «constructores de corrutinas» (*coroutine builders*). Ellos **crean un `Job` hijo dentro del ámbito actual**, pero no crean un *nuevo* ámbito de espera. La diferencia es sutil:

- `scope.launch { ... }` lanza una corrutina y **retorna inmediatamente** (nos da el `Job`).
- `coroutineScope { ... }` crea un subámbito y **se suspende** hasta que todo dentro de él termine.

---

## 7. Coroutine dispatcher

Toda corrutina tiene asociado un ***coroutine dispatcher*** (despachador de corrutinas) en el que debe ejecutarse, que viene a ser algo parecido a un *executor* de Java. Un *coroutine dispatcher* dispone de uno o más hilos de ejecución, a lo que se conoce como su *thread pool*, en los que va ejecutando las corrutinas asociadas a dicho *dispatcher*.

Un mismo hilo puede ser usado en distintos momentos para ejecutar distintas corrutinas, por lo que no es necesario que el *thread pool* del *dispatcher* tenga un número muy elevado de hilos.

Al llamar al *coroutine builder* `launch()` podemos especificar explícitamente el *dispatcher* que queremos usar para ejecutar su *lambda*.

**Especificar coroutine dispatcher al crear corrutina**

```kotlin
scope.launch(Dispatchers.IO) {
    // Se ejecutará en algún hilo del dispatcher IO.
    // ...
}
```

Sin embargo, el ámbito desde el que se llama a `launch()` tiene asociado un *dispatcher* por defecto, que es usado por la corrutina si no se especifica explícitamente un *dispatcher* al llamar a `launch()`.

**Usar dispatcher del ámbito al lanzar una corrutina**

```kotlin
scope.launch() {
    // Se ejecutará en algún hilo del dispatcher asociado al ámbito.
    // ...
}
```

Cuando una corrutina se suspende, el hilo en el que se estaba ejecutando es liberado y se puede utilizar para ejecutar otra corrutina distinta asociada al mismo *dispatcher*. Cuando la corrutina original es reanudada, la corrutina sigue ejecutándose en alguno de los hilos disponibles del *thread pool* del *dispatcher* asociado a la corrutina.

Veamos cuáles son los *dispatchers* definidos por defecto en la librería de corrutinas:

- `Dispatchers.IO`: este *dispatcher* está optimizado para realizar operaciones de E/S de disco o de red fuera del subproceso principal. Es el que debemos usar para acceder a una base de datos o a Internet.
- `Dispatchers.Default`: este despachador está optimizado para realizar trabajo que usa la CPU de manera intensiva fuera del subproceso principal. Debemos usarlo con procesos intensivos de procesamiento, como por ejemplo clasificar una lista, parsear una cadena JSON o hacer complejos cálculos matemáticos.
- `Dispatchers.Main`: disponible a través de una librería externa y dependiente del *framework* en el que estemos usando las corrutinas. En Android se utiliza este despachador para ejecutar una corrutina en el hilo principal de la interfaz de usuario, en una especie de bucle de eventos. Este es el *dispatcher* por defecto del ámbito representado por la propiedad `viewModelScope` de la clase `ViewModel`.

Por tanto, en el código del ejemplo inicial, ambas corrutinas lanzadas en el ámbito representado por `viewModelScope` se están ejecutando en un bucle de eventos del hilo principal.

---

## 8. Cambio de contexto

En muchas ocasiones deseamos que una corrutina comience su ejecución en un determinado *dispatcher*, pero que determinadas operaciones de la corrutina se realicen en un *dispatcher* diferente.

Por ejemplo, las operaciones de obtención de la lista de estudiantes y de eliminación de estudiantes son operaciones de larga duración, y por tanto deseamos que sean realizadas en un hilo secundario, en concreto en alguno de los hilos disponibles en `Dispatchers.IO`. Sin embargo, la actualización del valor del `MutableStateFlow` una vez obtenida la lista de estudiantes nos interesa que se realice en el hilo principal.

Debemos tener en cuenta que el ámbito representado por `viewModelScope` tiene asociado el *dispatcher* `Dispatchers.Main`, es decir, el hilo principal. Por tanto, a la hora de realizar las operaciones de obtención de la lista de estudiantes y de eliminación de estudiantes realizaremos una operación de cambio de contexto, para que dichas operaciones se realicen en el *dispatcher* `Dispatchers.IO`.

Para conseguirlo utilizaremos la operación conocida como cambio de contexto de corrutina. Usando la función suspendible `withContext(context) { ... }` podemos cambiar el contexto en el que se ejecuta el código indicado en su bloque. De esta manera, cuando hacemos `withContext(Dispatchers.IO) { ... }` estamos indicando que el bloque de código indicado se ejecute en alguno de los hilos del *dispatcher* `Dispatchers.IO`.

La función `withContext()` crea lo que se conoce como un subámbito, por lo que quedará suspendida hasta que termine de ejecutarse su bloque de código (*lambda*), incluso si dentro de dicho código se han lanzado corrutinas hijas. Sin embargo, esta función suspendible **no está pensada para crear subámbitos ni lanzar corrutinas desde él, sino para cambiar el contexto de ejecución de una corrutina**. Si queremos crear un subámbito se recomienda usar la función `coroutineScope { ... }` o `supervisorScope { ... }`.

La función `withContext()` retornará lo que retorne la propia lambda. Por ejemplo:

**Eliminación de alumno con corrutinas**

```kotlin
class MainViewModel(private val repository: Repository) : ViewModel() {

    private val _students: MutableStateFlow<List<Student>> = MutableStateFlow(emptyList())
    val students: StateFlow<List<Student>>
        get() = _students

    init {
        viewModelScope.launch {
            _students.value = repository.queryStudents()
        }
    }

    fun deleteStudent(student: Student) {
        viewModelScope.launch {
            try {
                repository.deleteStudent(student)
                _students.update { repository.queryStudents() }
            } catch (e: Exception) {
                // ...
            }
        }
    }
}

interface Repository {
    suspend fun queryStudents(): List<Student>
    suspend fun deleteStudent(student: Student)
}

object DefaultRepository : Repository {
    // Simulamos la base de datos con una simple lista
    private var students: List<Student> = listOf(
        Student(1, "Baldomero", 18),
        Student(2, "Germán Ginés", 21),
        Student(3, "Rodolfo", 22)
    )

    override suspend fun queryStudents(): List<Student> = withContext(Dispatchers.IO) {
        // Simulamos el tiempo de consulta a la base de datos
        delay(100)
        students.sortedBy { it.name }
    }

    override suspend fun deleteStudent(student: Student) = withContext(Dispatchers.IO) {
        // Simulamos el tiempo de eliminación en la base de datos
        delay(100)
        students = students - student
    }
}
```

De esta manera, aunque en nuestro ejemplo se llama a la función suspendible `repository.queryStudents()` desde el hilo principal, dentro de dicha función se cambia la ejecución hacia un hilo de `Dispatchers.IO`, y la corrutina, que se estaba ejecutando en el hilo principal, queda suspendida hasta que se termine de ejecutar `withContext()`, de manera que el hilo principal es liberado. Cuando se termina de ejecutar `withContext()` en algún hilo de `Dispatchers.IO`, el valor retornado por `withContext()` es entregado a la corrutina original, que es reanudada para seguir siendo ejecutada en el hilo principal, por lo que la operación `_students.update { }` se realiza en el hilo principal.

Si se produce una excepción en el bloque de la función `withContext()`, dicha excepción será propagada hacia la corrutina, que será reanudada en el hilo principal y que podrá capturar la excepción con un bloque `try-catch`.

Debe quedar claro que la función `withContext()` no crea una nueva corrutina, no es un *coroutine builder*, sino que simplemente permite ejecutar un determinado código de la corrutina en un contexto diferente al que se venía ejecutando.

---

## 9. Las corrutinas son por defecto secuenciales

El código de una corrutina es, por defecto, secuencial. Esto quiere decir en la práctica que **si la corrutina llama a una función suspendible y después a otra función, hasta que no termina de ejecutarse la primera (incluso si se ha suspendido y reanudado) no comienza a ejecutarse la segunda**.

Así, en el ejemplo anterior:

**Las corrutinas son por defecto secuenciales**

```kotlin
class MainViewModel(private val repository: Repository) : ViewModel() {

    private val _students: MutableStateFlow<List<Student>> = MutableStateFlow(emptyList())
    val students: StateFlow<List<Student>>
        get() = _students

    // ...

    fun deleteStudent(student: Student) {
        viewModelScope.launch {
            try {
                repository.deleteStudent(student)
                _students.update { repository.queryStudents() }
            } catch (e: Exception) {
                // ...
            }
        }
    }
}
```

La instrucción `_students.update { repository.queryStudents() }` solo será ejecutada cuando haya terminado de ejecutarse `repository.deleteStudent(student)`.

---

## 10. async()

Como acabamos de ver, por defecto el código de una corrutina es secuencial. Esto quiere decir en la práctica que, si la corrutina llama a una función suspendible y después a otra función, hasta que no termina de ejecutarse la primera (incluso si se ha suspendido y reanudado) no comienza a ejecutarse la segunda.

Sin embargo, en algunas ocasiones querremos que varias operaciones independientes de una corrutina se realicen de manera concurrente en vez de secuencialmente.

Para ello, lo único que tenemos que hacer es ejecutar cada una de dichas operaciones en su propia corrutina hija. El problema es que, si dichas operaciones retornan datos, no debemos usar `launch()` para lanzar las corrutinas hijas, ya que dicho *coroutine builder* está pensado para operaciones que no retornan datos.

En lugar de `launch()` deberemos usar otro *coroutine builder* que ya mencionamos con anterioridad, llamado `async()`. Conceptualmente, `async()` es muy parecido a `launch()`, ya que también comienza una nueva corrutina y también debe ejecutarse sobre un determinado *coroutine scope*.

Sin embargo, a diferencia de `launch()`, `async()` retorna un objeto de la clase `Deferred<T>`, que es una especie de *future* no bloqueante ligero que representa una promesa de que más adelante se le va a proporcionar el valor retornado por la corrutina. `T` corresponde al tipo de retorno de la *lambda* correspondiente a la corrutina lanzada, y por tanto al valor que albergará en un futuro el objeto `Deferred<T>`.

Cuando necesitemos usar el valor contenido en el `Deferred<T>` llamaremos a su método `await()`, que suspenderá la corrutina desde la que se esté llamando hasta que el valor esté disponible, y retornará dicho valor.

Dado que ambas operaciones son independientes pero forman parte de una única operación mayor, correspondiente a obtener la lista de todos los estudiantes, lo lógico es que creemos un subámbito desde el que se lancen, para lo que usaremos la *suspend function* `coroutineScope(bloque)`.

Al ejecutar las corrutinas hijas en su propio subámbito, si una de ellas lanza una excepción, la otra corrutina será marcada para cancelación, el código del propio subámbito será cancelado y la función `coroutineScope(bloque)` relanzará la excepción a la corrutina padre.

El subámbito heredará el *dispatcher* del ámbito desde el que se llama, por lo que si queremos que las corrutinas hijas se ejecuten en un *dispatcher* diferente deberemos especificarlo al llamar a `async()`.

Por ejemplo, supongamos que en nuestro ejemplo base, en la función `queryStudents()` de `DefaultRepository`, no solo queremos obtener los estudiantes actuales, sino también los antiguos alumnos, que los tenemos en otra «tabla», para después retornar la concatenación de ambas listas. Ambas operaciones se pueden realizar de forma concurrente al no depender una de la otra.

**Ejemplo de async**

```kotlin
object DefaultRepository : Repository {
    private var students: List<Student> = listOf(
        Student(1, "Baldomero", 18),
        Student(2, "Germán Ginés", 21),
        Student(3, "Rodolfo", 22)
    )

    private val oldStudents: List<Student> = listOf(
        Student(2001, "Atanasio", 24),
        Student(2002, "Godolfredo", 17),
        Student(2003, "Fulgencio", 20)
    )

    override suspend fun queryStudents(): List<Student> = coroutineScope {
        val studentsDeferred = async(Dispatchers.IO) {
            delay(100)
            students
        }
        val oldStudentsDeferred: Deferred<List<Student>> = async(Dispatchers.IO) {
            delay(100)
            oldStudents
        }
        val allStudents: List<Student> = studentsDeferred.await() + oldStudentsDeferred.await()
        allStudents.sortedBy { it.name }
    }

    // ...
}
```

---

## 11. Flujos asíncronos con Flow

Como sabemos, en Kotlin una función solo puede retornar un único valor. Esto también se cumple con las funciones suspendibles (*suspend functions*), que, aunque sea asíncronamente, solo pueden devolver un único valor.

En algunas ocasiones deseamos recibir múltiples valores a lo largo del tiempo, es decir, que nuestra función retorne un flujo de valores, que puedan ser procesados de forma asíncrona sin que el hilo llamador de la función sea bloqueado hasta que se reciba el siguiente valor, sino que sea suspendido. Por ejemplo, cuando queramos recibir actualizaciones de una base de datos en tiempo real, descargar un archivo y emitir el progreso (10 %, 20 %, 30 %…), o escuchar clics de un botón.

Para ello, la librería de corrutinas de Kotlin nos proporciona los llamados flujos, representados por el tipo `Flow<T>`, y que usaremos como tipo de retorno de nuestra función. Un `Flow` es un flujo de datos asíncrono que emite valores secuencialmente.

El constructor más básico de un `Flow` es `flow { ... }`. La lambda recibida por `flow` es una lambda suspendible, por lo que puede llamar a otras *suspend fun* como `delay`. Dentro de la lambda usaremos la función `emit(value)` para enviar un valor al flujo.

**Creando un `Flow` (productor)**

```kotlin
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.delay

// Esta función devuelve un Flow
// Nota: La función en sí NO es 'suspend'
fun simpleFlow(): Flow<Int> = flow {
    println("Flow: Iniciando la emisión...")
    for (i in 1..3) {
        delay(500) // Simula trabajo asíncrono
        println("Flow: Emitiendo $i")
        emit(i) // Emite el valor
    }
}
```

Un `Flow` no hace nada por sí solo. Este comportamiento se denomina *cold flow* (flujo frío). Frío significa que el `Flow` es perezoso (*lazy*): el código del productor del `Flow` no se ejecuta hasta que un consumidor comienza a recolectarlo.

El operador más común para recolectar un `Flow` es `collect { ... }`, que es una *suspend function* que actúa como «operador terminal», activando la ejecución del flujo. Dado que es una función suspendible, forzosamente debe ser llamada desde una corrutina. La función `collect()` recibe la *lambda* que queramos que sea ejecutada cada vez que se reciba un valor emitido desde el flujo. Una vez recolectado un valor, la corrutina de recolección queda suspendida hasta que se reciba el siguiente valor cuando sea emitido por el `Flow`.

**Recolección de un Flow con collect**

```kotlin
import kotlinx.coroutines.*
import kotlinx.coroutines.flow.*

fun simpleFlow(): Flow<Int> = flow {
    println("Flow: Iniciando la emisión...")
    for (i in 1..3) {
        delay(500)
        emit(i)
    }
}

fun main() = runBlocking {
    println("Llamando a simpleFlow()... (aún no se ejecuta)")
    val myFlow = simpleFlow()

    println("Llamando a collect()... (ahora se ejecuta el flow)")
    // 'collect' es una suspend fun, dispara la ejecución del flow
    myFlow.collect { value ->
        println("Colector: Recibido $value")
    }
    println("Flow completado.")
}
```

Además, por defecto los `Flow` son *unicast*: cada vez que se recolecta un *cold flow*, el código del productor del `Flow` se ejecuta de nuevo desde el principio. Esto es ideal para operaciones de un solo uso (como una petición a una API), pero ineficiente si múltiples consumidores quieren compartir la misma fuente de datos (por ejemplo, escuchar el estado de la UI).

**Demostración de que un cold flow es unicast**

```kotlin
import kotlinx.coroutines.*
import kotlinx.coroutines.flow.*

fun simpleFlow(): Flow<Int> = flow {
    println("Flow: Iniciando la emisión...")
    for (i in 1..3) {
        delay(500)
        emit(i)
    }
}

fun main() = runBlocking {
    val myFlow = simpleFlow()
    println("Aquí aún no se ha ejecutado el código del Flow");

    println("--- Primer colector ---")
    myFlow.collect { println("Colector 1: $it") }

    println("\n--- Segundo colector ---")
    // El flow se ejecuta OTRA VEZ desde el principio
    myFlow.collect { println("Colector 2: $it") }
}
```

Por defecto, la recolección de un flujo se ejecuta en el *coroutine context* de la corrutina desde la que se llama a `collect`, y es secuencial, es decir, que hasta que no se acabe de procesar el primer valor recolectado no se continúa con la recolección del siguiente valor.

Normalmente, nosotros no tendremos que construir *flows*, sino que consumiremos *flows* producidos por las librerías que trabajan con fuentes de datos, como por ejemplo la librería Room para trabajar con bases de datos.

Por ejemplo, como veremos en el tema de Room, podemos hacer que la función `queryStudents()`, en vez de ser una *suspend function*, retorne un `Flow<List<Student>>`, es decir, un flujo de listas de estudiantes. Room se encargará internamente de que cada vez que se produzca un cambio en la tabla de estudiantes, se reejecute la consulta, y la nueva lista de estudiantes resultante se envíe a través del flujo, de manera que pueda ser recolectada.

De esta manera conseguimos crear una consulta reactiva, en el sentido de que cada vez que se realiza una inserción, eliminación o actualización en la tabla, se nos entrega a través del flujo la nueva lista de estudiantes, sin que nosotros tengamos que pedirla explícitamente.

Veamos cómo quedaría la definición de la función:

**Función de consulta a la base de datos que retorna un Flow**

```kotlin
interface Repository {
    fun queryStudents(): Flow<List<Student>>
    // ...
}
```

---

## 12. Constructores de flows

La librería de corrutinas proporciona distintos constructores de `Flow` (*Flow builders*):

- `flow { ... }`: es el constructor más común y flexible. Se utiliza para crear un `Flow` «frío» (*cold stream*) desde cero, donde puedes emitir valores mediante programación. Es útil para lógica de emisión personalizada, llamadas a APIs, acceso a bases de datos, etc. Dentro de la lambda podemos llamar a la función `emit()` para emitir valores.
- `flowOf(...)`: es un constructor de conveniencia para crear un `Flow` a partir de un número fijo de valores que ya conoces. Es útil para emitir una lista predefinida de elementos secuencialmente.

**flowOf()**

```kotlin
import kotlinx.coroutines.flow.flowOf

val numbersFlow = flowOf(10, 20, 30)
val mixedFlow = flowOf("Hola", 100, true)
```

- `.asFlow()`: se trata de una *extension function* que convierte varias colecciones y secuencias en un `Flow`. Permite convertir estructuras de datos existentes (como `List`, `Set`, `Range`, `Sequence`) en un `Flow` que emite cada uno de sus elementos.

**asFlow()**

```kotlin
import kotlinx.coroutines.flow.asFlow

// Convertir una Lista
val listFlow = listOf(1, 2, 3).asFlow()

// Convertir un Rango
val rangeFlow = (1..5).asFlow()

// Convertir una Función (que se suspende)
val functionFlow = (::mySuspendFunction).asFlow()

suspend fun mySuspendFunction(): String {
    delay(100)
    return "Resultado"
}
```

- `emptyFlow()`: crea un `Flow` que se completa inmediatamente sin emitir ningún valor. Es útil para pruebas, o cuando una condición devuelve un resultado vacío.

**emptyFlow()**

```kotlin
import kotlinx.coroutines.flow.emptyFlow
import kotlinx.coroutines.flow.Flow

fun getUpdates(user: User?): Flow<String> {
    return if (user != null) {
        flowOf("Update 1", "Update 2")
    } else {
        emptyFlow() // No emite nada y se completa
    }
}
```

- `callbackFlow { ... }`: constructor avanzado y extremadamente útil. Está diseñado específicamente para «envolver» APIs que no son de corrutinas y que funcionan con *callbacks* o *listeners* (como Firebase, *listeners* de clics de Android, sensores, etc.). Convierte APIs de «escucha» (*event listeners*) en un `Flow`. Dentro de la lambda podemos usar `send()` (o `trySend()`) para enviar valores desde dentro del *callback*. Dentro de la lambda debemos usar `awaitClose { ... }` para, en su lambda, especificar el código de limpieza (por ejemplo, eliminar el *listener*) que se ejecutará cuando el `Flow` sea cancelado.

**callbackFlow()**

```kotlin
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.flow.Flow

// Ejemplo conceptual para un listener de clics de un botón (Android)
fun View.clicks(): Flow<Unit> = callbackFlow {
    // Define el listener que enviará datos al flow
    val listener = View.OnClickListener {
        trySend(Unit) // Emite 'Unit' (una señal) en cada clic
    }
    // Registra el listener en la API de callbacks
    setOnClickListener(listener)

    // Define la limpieza en awaitClose
    awaitClose {
        println("Flow cancelado, eliminando listener")
        setOnClickListener(null) // Limpia el listener
    }
}
```

---

## 13. Operadores intermedios en flows

Al igual que sucede con las colecciones, los *flows* pueden ser transformados haciendo uso de operadores intermedios. Así, podemos crear una cadena de operaciones (*pipeline*) con las siguientes características:

- Debe comenzar con una función constructora de *flows* que cree el flujo original.
- Puede contener una serie de operadores intermedios. Cada operador intermedio se ejecuta sobre el flujo resultante del paso anterior del *pipeline*, y genera un nuevo flujo.
- Debe finalizar con un operador terminal, que es el que desencadena la ejecución de todo el *pipeline*. Por ejemplo, el método `collect()`.

Cada operador intermedio se aplica al flujo sobre el que se ejecuta y retorna un nuevo flujo. Estos operadores son llamados perezosos o fríos (*lazy* o *cold*), en el sentido de que simplemente sirven para describir el conjunto de operaciones que se quieren llevar a cabo a partir de un flujo original. De hecho, no se tratan de funciones suspendibles.

Un aspecto muy importante de estos operadores intermedios es que la *lambda* que reciben puede llamar a *suspending functions*, al estar ejecutándose dentro de una corrutina.

Veamos los operadores intermedios para *flows* más importantes:

- `map(function: (T) -> R)`: produce un nuevo *flow* donde cada elemento del flujo original es transformado aplicándole la función recibida.
- `onStart { ... }`: produce un nuevo *flow* que tiene la instrucción adicional de ejecutar la lambda recibida justo antes de que comience la emisión de los elementos del flujo original. En dicha lambda podemos llamar a `emit(value)` para emitir un valor en el flujo resultante. Dicho valor será emitido antes que los elementos del flujo original.
- `distinctUntilChanged()`: produce un nuevo *flow* que solo emite el elemento si es distinto del emitido justo anteriormente.
- `debounce(timeMillis: Long)`: produce un nuevo *flow* que filtra los elementos emitidos en el flujo original en un intervalo de tiempo respecto al anterior elemento emitido inferior a `timeMillis`. De esta manera, si en el flujo original se producen dos elementos muy seguidos, el segundo no será emitido por el flujo resultante.
- `filter(predicate: (T) -> Boolean)`: produce un nuevo *flow* que solo emite los elementos del flujo original que cumplan con el predicado (*predicate*) recibido. El predicado es una lambda que recibe el elemento y retorna un valor booleano indicando si debe ser emitido o no en el *flow* resultante. También tenemos operadores intermedios similares, como `filterNot(predicate)`, `filterNotNull()` o `<T> filterIsInstance()`.
- `onEach { ... }`: permite «espiar» (*peek*) cada valor para realizar una acción secundaria (como *logging* o guardar en caché). Retorna un nuevo *flow* que emite los mismos elementos que el flujo original, pero que ejecuta la lambda para cada elemento, pasándole a esta el elemento.
- `transform { valor -> ... }`: produce un nuevo *flow* donde para cada elemento del flujo original se ejecuta la lambda suministrada pasándole dicho elemento. Dentro de la lambda podemos llamar a `emit()` para emitir el valor transformado, decidir no emitirlo o incluso llamar tantas veces a `emit()` como queramos. Podemos pensarlo como una versión «avanzada» de `map()` y `filter()` combinados.
- `take(count: Int)`: produce un nuevo *flow* que solo emitirá el número indicado de elementos del flujo original. Llegado a dicho límite, el flujo será cancelado. Si queremos incluir en el flujo resultante valores emitidos mientras estos cumplan una determinada condición, de manera que en cuanto uno no lo cumpla se dejen de incluir valores, podemos usar `takeWhile(predicate: (T) -> Boolean)`.
- `flatMapLatest(lambda: (T) -> Flow<R>)`: produce un nuevo *flow*, en el que para cada elemento emitido en el flujo original se ejecuta la lambda indicada, que recibe el elemento y retorna un *flow*, que es recolectado internamente y cuyos elementos serán emitidos por el *flow* resultante. Si en el flujo original se emite un nuevo elemento antes de que se haya terminado de procesar el anterior, la recolección del *flow* producido por la lambda ejecutada sobre el elemento anterior es cancelada.
- `onCompletion { cause -> ... }`: produce un nuevo *flow*, que tiene la instrucción adicional de ejecutar la lambda recibida justo después de que termine la emisión de los elementos del flujo original. En dicha lambda podemos llamar a `emit(value)` para emitir un valor en el flujo resultante. Si el *flow* original termina exitosamente, `cause` es `null`, y si termina por una excepción, `cause` es la excepción. Este operador es el lugar perfecto para hacer limpieza, como por ejemplo hacer `emit(UiState.Loading(false))` o `_isLoading.value = false` en una operación de carga de datos, independientemente de si la operación tuvo éxito o falló.

Veamos un ejemplo donde se hace uso de varios de esos operadores intermedios:

**Operadores intermedios en flows**

```kotlin
import kotlinx.coroutines.*
import kotlinx.coroutines.flow.*

// Estado de la UI: Representa lo que la pantalla debe mostrar
sealed class SearchUiState {
    object Idle : SearchUiState() // Estado inicial
    object Buscando : SearchUiState()
    data class Resultados(val data: List<String>) : SearchUiState()
    data class Error(val msg: String) : SearchUiState()
}

// Simula una llamada de red que tarda 1 segundo
suspend fun fakeApiSearch(query: String): List<String> {
    println("   [API] Buscando '$query' en el servidor...")
    delay(1000)
    // Simulamos un error si la búsqueda es "error"
    if (query.equals("error", ignoreCase = true)) {
        throw RuntimeException("Error de red simulado")
    }
    return listOf("Resultado 1 para '$query'", "Resultado 2 para '$query'")
}

fun main() = runBlocking {

    // Simula la entrada de texto del usuario en la barra de búsqueda
    val userQueryFlow = MutableStateFlow("")

    println("Iniciando colector de búsqueda. (Solo tomará 3 búsquedas exitosas)")

    val job = launch {
        userQueryFlow
            // Emitimos un estado inicial 'Idle'
            // Solo se llama una vez, cuando el colector se suscribe.
            .onStart {
                emit(SearchUiState.Idle)
            }
            // Espera 400ms. Si el usuario sigue tecleando,
            // reinicia la espera. Solo deja pasar el valor si hay una pausa.
            .debounce(400)
            // Ignora búsquedas muy cortas (menos de 3 letras)
            // (Usamos filterIsInstance para filtrar el 'Idle' inicial si quisiéramos)
            .filter { query ->
                query.length > 2 || query.isEmpty() // Dejamos pasar las vacías para "limpiar"
            }
            // Si el usuario busca "Kotlin" y luego
            // teclea y borra volviendo a "Kotlin", no vuelve a buscar.
            .distinctUntilChanged()
            // El operador clave para búsquedas.
            // Cancela la búsqueda anterior si llega una nueva consulta.
            .flatMapLatest { query ->
                // Si la consulta está vacía, volvemos a 'Idle'
                if (query.isEmpty()) {
                    return@flatMapLatest flowOf(SearchUiState.Idle)
                }
                // Creamos un NUEVO flow para esta búsqueda específica
                flow {
                    // Se llama CADA VEZ que flatMapLatest inicia una NUEVA búsqueda
                    // (no solo una vez). Aquí es donde emitimos el estado 'Buscando'
                    emit(SearchUiState.Buscando)
                    // Llamamos a la API (suspend function)
                    val resultados = fakeApiSearch(query)
                    emit(SearchUiState.Resultados(resultados))
                }
                .catch { e -> // Capturamos errores de la API (ej. red)
                    emit(SearchUiState.Error(e.message ?: "Error desconocido"))
                }
            }
            // "Espía" el flujo. Usado para logging, caché, etc.
            // No modifica el elemento, solo ejecuta una acción.
            .onEach { state ->
                println("[LOG] Estado procesado: ${state.javaClass.simpleName}")
            }
            // Transforma los resultados
            .transform { state ->
                emit(state) // Emitimos el estado original
                if (state is SearchUiState.Resultados) {
                    // Y además emitimos un estado temporal de "Logrado"
                    emit(SearchUiState.Idle)
                }
            }
            // Solo nos interesan las primeras 3 búsquedas que
            // devuelvan resultados. Después, el flow se cancelará.
            .filterIsInstance<SearchUiState.Resultados>()
            .take(3)
            // Recolectamos
            .collect { state ->
                // En una app real, aquí es donde actualizamos la UI
                println(">>> UI: Mostrando ${state.data.size} resultados para ${state.data.firstOrNull()?.substringAfter("'")?.substringBefore("'")}\n")
            }
    }

    // Simulación de la entrada del usuario ---
    delay(100)
    userQueryFlow.value = "k"        // (Filtrado por 'filter')
    delay(100)
    userQueryFlow.value = "ko"       // (Filtrado por 'filter')
    delay(500) // Pasa 'debounce'
    userQueryFlow.value = "kotlin"   // Búsqueda 1

    delay(200)
    userQueryFlow.value = "kotlin-j" // (Cancelará 'kotlin' gracias a flatMapLatest)
    delay(500) // Pasa 'debounce'
    userQueryFlow.value = "kotlin-jvm" // Búsqueda 2

    delay(100)
    userQueryFlow.value = "kotlin-jvm" // (Filtrado por 'distinctUntilChanged')

    delay(500)
    userQueryFlow.value = "error"    // (Causará una emisión de Error)

    delay(2000)
    userQueryFlow.value = "java"     // Búsqueda 3

    delay(2000)
    userQueryFlow.value = "rust"     // (Esta búsqueda se ejecutará, pero el colector ya no la recibirá porque 'take(3)' se completó)

    job.join()
    println("Colector terminado (límite de 'take(3)' alcanzado).")
}
```

---

## 14. Manejo de errores en Flow con el operador catch

El operador `catch { e -> ... }` intercepta excepciones anteriores a él en la cadena del *flow* (es decir, del productor o de operadores intermedios previos). Permite manejar errores de forma limpia sin romper el `collect`. Dentro del `catch` podemos usar `emit()` para emitir por un *flow* un estado de error (ej. `emit(UiState.Error(e.message))`), permitiendo que el flujo continúe.

La diferencia clave respecto a usar un `try-catch` alrededor de `collect` es que este es imperativo y captura todos los errores (incluyendo los del recolector), mientras que el operador `catch()` es declarativo y solo captura errores del *upstream* (flujos anteriores en la cadena).

---

## 15. Cambiando el contexto del flow con flowOn

Por defecto, un `Flow` preserva el contexto. Esto significa que el código del productor (el `flow { ... }`) y los operadores (`map`, `filter`, etc.) se ejecutan en el `CoroutineContext` de la corrutina de recolección. Si el recolector se ejecuta en el *dispatcher* `Dispatchers.Main` (como en Android), el productor también se ejecutará en el hilo principal, ¡bloqueando la UI!

La solución es el operador intermedio `flowOn(Dispatcher)`. Este operador «divide» el flujo: todo el código anterior a `flowOn` (el productor, `map`, etc.) se ejecutará en el `Dispatcher` especificado (ej. `Dispatchers.IO`), mientras que todo el código posterior a `flowOn` (incluyendo `collect`) se ejecutará en el contexto original del recolector (ej. `Dispatchers.Main`). Este es el patrón de *main-safety* para `Flow`.

**Usando `flowOn` para *main-safety* en `Flow`**

```kotlin
import kotlinx.coroutines.*
import kotlinx.coroutines.flow.*

fun dataFlow(): Flow<Int> = flow {
    // Este bloque se ejecutará en Dispatchers.IO
    println("Productor: Hilo -> ${Thread.currentThread().name}")
    delay(500)
    emit(1)
    delay(500)
    emit(2)
}.flowOn(Dispatchers.IO) // Todo lo anterior se ejecuta en Dispatchers.IO

fun main() = runBlocking {
    // 'collect' se ejecuta en el hilo 'main' (del runBlocking)
    dataFlow().collect {
        println("Colector: Recibido $it. Hilo -> ${Thread.currentThread().name}")
    }
}
```

---

## 16. Combinación de flows

En algunas ocasiones tenemos varios *flows* que queremos combinar en uno solo, para después poder recolectarlo. El objetivo es que cada vez que uno de los *flows* fuente emita un valor, en el *flow* resultado se emita un elemento proveniente de la transformación de los últimos valores emitidos por los *flows* fuente.

Los operadores de combinación más relevantes son:

- `combine(Flow<T1>, flow2: Flow<T2>, transform: suspend (a: T1, b: T2) -> R): Flow<R>`: recibe los dos *flows* que debe combinar, y una lambda de transformación, que recibe como argumento el último elemento emitido por cada uno de los dos *flows*, para que puedan combinarse. La función `combine()` retornará un `Flow<R>` por el que se emitirá el valor retornado por la lambda de transformación, que será ejecutada cada vez que se emita un valor por alguno de los dos *flows*, recibiendo el último elemento emitido por cada *flow* fuente.

En el desarrollo Android, el operador de combinación más utilizado, debido a que es la herramienta perfecta para crear un `UiState` (estado de la interfaz de usuario) reactivo a partir de múltiples fuentes de datos en un `ViewModel`.

**Combinación de flows**

```kotlin
import kotlinx.coroutines.flow.*

// Término de búsqueda que introduce el usuario
val filtroDeBusquedaFlow = MutableStateFlow("")

// Flow que viene de la base de datos
val tareasFlow: Flow<List<Tarea>> = repository.getTareas()

// El UiState combinado para la vista
val uiStateFlow: Flow<UiState> = combine(
    filtroDeBusquedaFlow,
    tareasFlow
) { filtro, tareas ->
    // Este bloque se ejecuta si 'filtro' cambia o si 'tareas' cambia
    val tareasFiltradas = if (filtro.isEmpty()) {
        tareas
    } else {
        tareas.filter { it.titulo.contains(filtro, ignoreCase = true) }
    }
    // Emitimos el nuevo estado combinado
    UiState(tareas = tareasFiltradas, cargando = false)
}
```

Si queremos combinar más de dos *flows*, hay versiones de la función que reciben tres, cuatro y hasta cinco *flows* fuente.

- `zip`: «comprime» dos *flows*. Toma el primer elemento del `Flow` A y el primer elemento del `Flow` B y los empareja. Luego espera a que ambos emitan su *segundo* elemento y los empareja, y así sucesivamente. Si un *flow* es más rápido que el otro, **`zip` espera**. Si un *flow* termina, el `zip` termina (ignorando los elementos restantes del otro *flow*). Es útil para cargas de datos iniciales donde necesitamos dos piezas de información *específicas* y *correspondientes* antes de poder continuar.

**Combinación de flows con zip**

```kotlin
val flowUsuario: Flow<Usuario> = ...
val flowPermisos: Flow<Permisos> = ...

// Queremos emparejar Usuario[0] con Permisos[0], Usuario[1] con Permisos[1], etc.
flowUsuario.zip(flowPermisos) { usuario, permisos ->
    // Solo se emite cuando ambos flows han proporcionado un nuevo elemento
    DatosDeSesion(usuario, permisos)
}

// Si flowUsuario emite 3 usuarios pero flowPermisos solo 1,
// 'zip' solo emitirá 1 vez.
```

- `merge`: toma dos o más *flows* (del mismo tipo) y los fusiona en un solo *flow* de salida. Simplemente intercala los elementos a medida que llegan. No los «combina», solo los pasa todos por el mismo canal. No se usa para combinar *estados*, sino para combinar *eventos*. Por ejemplo, si tenemos dos botones («Guardar» y «Archivar») y ambos deben mostrar un `Snackbar`, podemos fusionar sus *flows* de clics en uno solo.

**Combinación de flows con merge**

```kotlin
// Clics en el botón de "Me Gusta"
val meGustaClicks: Flow<Unit> = ...

// Clics en el botón de "Compartir"
val compartirClicks: Flow<Unit> = ...

// Fusionamos ambos para que cualquiera de los dos muestre un 'Toast'
val eventosDeAnalyticsFlow = merge(meGustaClicks, compartirClicks)

eventosDeAnalyticsFlow.collect {
    // Esto se llama si se hace clic en 'Me Gusta' O en 'Compartir'
    analytics.log("Interacción del usuario")
}
```

---

## 17. Flujos calientes (hot flows)

Un *hot flow* (flujo caliente) es lo opuesto a un flujo frío (*cold flow*). Se caracteriza porque:

- Es *eager* (ansioso): emite valores incluso si no hay recolectores, a diferencia de los *cold flows*, que son *lazy* (perezosos).
- Es *shared* (compartido): múltiples colectores reciben los mismos valores de una única ejecución, y solo los valores emitidos desde el momento en el que comienzan a recolectar, a diferencia de los *cold flows*, que son *unicast* (se hace una nueva ejecución por recolector y, por tanto, se reciben todos los valores emitidos).

| Característica | ❄️ Cold Flow (`flow`) | 🔥 Hot Flow (`StateFlow`, `SharedFlow`) |
| --- | --- | --- |
| **Inicio** | «Perezoso» (en `collect`) | «Eager» (inmediato o al activarse) |
| **Ejecución** | Nueva ejecución por colector (*Unicast*) | Una ejecución compartida (*Shared*) |
| **Recolectores** | Reciben todos los valores desde el inicio | Reciben valores desde la suscripción (o el último estado) |
| **Caso de uso** | Operaciones de una sola vez (API, DB) | Estado de UI, eventos de UI |

Los dos tipos principales de *hot flow* en Kotlin son `StateFlow` y `SharedFlow`.

---

## 18. StateFlow

La librería de corrutinas de Kotlin proporciona la clase `StateFlow<T>`, que corresponde a un tipo especial de `Flow<T>` que se caracteriza porque almacena internamente un valor. Corresponde a lo que se conoce como un contenedor de estado (*state-holder*).

Se dice que los `Flow<T>` son tradicionalmente «fríos» (*cold*), es decir, que se ejecutan únicamente cuando alguien los recolecta. Digamos que corresponden a una cadena de operaciones que comienza a ejecutarse cada vez que alguien los recolecta.

Sin embargo, un `StateFlow<T>` es caliente (*hot*), en el sentido de que está en funcionamiento y en memoria desde el momento en el que se crea, incluso si nadie lo está recolectando.

Un `StateFlow<T>` es un contenedor de un valor observable, pero con la ventaja de que, al ser un *flow*, podremos usar con él todos los operadores intermedios disponibles para los *flows*.

Así, podremos obtener el valor actual del `StateFlow<T>` a través de su propiedad `value`, pero además podremos recolectarlo como a cualquier *flow*, de manera que se nos entregue su valor actual y el nuevo valor cada vez que este cambie.

Un `StateFlow` siempre tiene un valor. De hecho, requiere un estado inicial al construirlo. Solo almacena el valor más reciente (se dice que es *conflated*). Si se emiten 3 valores muy rápido, los recolectores solo recibirán el último.

Además, tienen una característica muy importante, la reemisión del último valor: los nuevos colectores reciben inmediatamente el último valor almacenado al recolectar.

Por defecto no podemos cambiar el valor de un `StateFlow<T>`. Para poder hacerlo, deberemos definirlo como `MutableStateFlow<T>`, que hereda de `StateFlow<T>` y que corresponde a su versión mutable.

Al crear un `MutableStateFlow<T>` deberemos proporcionar forzosamente a su constructor un valor de tipo `T`. Esto resulta especialmente útil si el tipo `T` no es *nullable*, ya que, en ese caso, el valor del `MutableStateFlow<T>` nunca podrá ser `null`, lo que nos evita tener que usar el operador `!!` o el operador `?` al acceder a su valor.

El patrón de uso común, especialmente en `ViewModel` de Android, es exponer una versión pública e inmutable (`StateFlow`), aunque internamente se esté usando de forma privada un `MutableStateFlow`. Para ello usaremos el método `asStateFlow()` del `MutableStateFlow`, que crea un objeto *wrapper* (envoltorio) de solo lectura. Este objeto no es un `MutableStateFlow`, por lo que cualquier intento de hacer un *cast* a `MutableStateFlow` fallará con una `ClassCastException`. Es la forma robusta de garantizar la inmutabilidad de cara al exterior. Esta opción es mejor que simplemente retornar el `MutableStateFlow` como `StateFlow`, ya que en ese caso desde fuera se podría hacer *cast* hacia `MutableStateFlow` de nuevo.

Para actualizar el valor de un `MutableStateFlow<T>` podemos directamente cambiar el valor de su propiedad `value`, o podemos usar su método `update(lambda: (T) -> T)`, que actualiza de forma atómica el valor del `MutableStateFlow<T>` con el valor retornado por la lambda, que además recibe el valor actual.

Veamos un ejemplo:

**Creando y actualizando un `MutableStateFlow`**

```kotlin
import kotlinx.coroutines.*
import kotlinx.coroutines.flow.*

fun main() = runBlocking {
    // Requiere un valor inicial
    val _state = MutableStateFlow(0)
    val state: StateFlow<Int> = _state.asStateFlow() // Versión pública inmutable

    // Corutina del recolector 1
    launch {
        state.collect {
            println("Colector 1: $it")
            delay(100)
        }
    }

    delay(50)
    _state.value = 1 // Actualiza el valor
    _state.value = 2 // Actualiza de nuevo

    delay(500)

    // Corutina del recolector 2. Recibe INMEDIATAMENTE el último valor (2)
    launch {
        println("Recolector 2 (iniciando):")
        state.collect {
            println("Colector 2: $it")
        }
    }
}
```

Debemos usar `StateFlow` para estado (ej. `isLoading`, `userData`). El estado debe «sobrevivir». Si el usuario rota la pantalla, la UI se vuelve a crear. El nuevo recolector debe recibir inmediatamente el estado actual (ej. «cargando») para redibujar la pantalla. `StateFlow` es perfecto para esto porque siempre reemite el último valor.

> [!warning] Aviso
> La recolección de los `StateFlow` no se para automáticamente cuando la recolección la está realizando la actividad y pasamos nuestra aplicación a *background*, por lo que seguiremos recolectando del flujo, que seguirá produciendo elementos, lo que lleva a malgastar recursos y puede producir *memory leaks*. Recolectando desde la actividad nuestros *flows* de la forma que indicamos cuando hablamos de los `ViewModel` no tendremos problemas.

---

## 19. Convertir un Flow en un StateFlow

En algunas ocasiones tenemos un *flow* frío y queremos convertirlo en un `StateFlow`. El ejemplo más característico es cuando en nuestro *viewmodel* tenemos una combinación de *flows*, provenientes de la capa de datos de la aplicación, y queremos convertir el *flow* resultante en un `StateFlow`, para que siempre contenga el último valor cacheado, de manera que si la actividad es recreada, por ejemplo por un cambio de orientación, se recolecte el último valor del `StateFlow` contenido en el *viewmodel*, sin que sea necesario volver a ejecutar los *flows* provenientes de la capa de datos, que sería lo que sucedería si recolectáramos directamente el *flow* resultante de la combinación sin convertirlo en un `StateFlow`.

Para convertir un `Flow<T>` en un `StateFlow<T>` podemos usar la *extension function* `Flow<T>.stateIn(scope: CoroutineScope, started: SharingStarted, initialValue: T): StateFlow<T>`, a la que pasaremos:

- `scope`: `CoroutineScope` en el que se realizará el cacheado del valor. Si nos encontramos en un *viewmodel*, normalmente será `viewModelScope`.
- `started`: estrategia a seguir respecto a cuándo iniciar y parar el cacheo. Normalmente usaremos el valor `SharingStarted.WhileSubscribed(5000)` para indicar que se inicie el cacheo cuando haya al menos un recolector, y que se pare cuando hayan transcurrido 5 segundos desde que haya dejado de ser recolectado por ningún recolector. De esta manera, si se produce un cambio de configuración, como un cambio de orientación, como la nueva instancia de la actividad será creada en menos tiempo y comenzará a recolectar el `StateFlow`, no se parará el cacheo en ese caso.
- `initialValue`: valor inicial del `StateFlow` mientras no se haya emitido ningún elemento desde el flujo original, o se haya reseteado el cacheo.

`stateIn()` es un operador terminal (técnicamente, un «operador de compartición») que convierte un *cold flow* en un `StateFlow` (*hot flow*).

Veamos un ejemplo:

**Convertir un Flow en un StateFlow**

```kotlin
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.map
import androidx.lifecycle.ViewModel

sealed class UiState {
    object Loading : UiState()
    data class Success(val data: List<String>) : UiState()
    data class Error(val message: String) : UiState()
}

class MyViewModel(repository: MyRepository) : ViewModel() {

    // "flujo base" (frío) desde tu repositorio
    private val dataFlow: Flow<List<String>> = repository.getAllData()

    // Convierte el Flow frío en un StateFlow caliente
    val uiState: StateFlow<UiState> = dataFlow
        .map { list -> UiState.Success(list) } // Transforma los datos en un estado
        .catch { e -> emit(UiState.Error(e.message)) } // Manejo de errores
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000L),
            initialValue = UiState.Loading // El estado inicial
        )

    // La UI (Activity/Fragment) simplemente recolectará 'viewModel.uiState'
}
```

---

## 20. Emisión de eventos con SharedFlow y MutableSharedFlow

`SharedFlow` es un *hot flow* más genérico y configurable. `StateFlow` es, de hecho, una implementación especializada de `SharedFlow`.

Un `SharedFlow` se puede configurar con `replay` (cuántos valores pasados se envían a los nuevos colectores) y `onBufferOverflow` (qué hacer si el productor es más rápido que el consumidor).

En Android podemos usar `SharedFlow` para enviar «eventos» desde un `ViewModel` a la actividad (ej. «mostrar Toast», «navegar a otra pantalla»). Los eventos son de «un solo uso» (*one-shot*). Si se muestra un `Toast` y el usuario rota la pantalla, no queremos que el `Toast` se muestre de nuevo. Si usáramos `StateFlow` para el evento, la rotación haría que el nuevo colector reciba el «último estado» (el evento del `Toast`) y lo muestre de nuevo. Para ello, `SharedFlow` se configura con `replay=0` para que los nuevos recolectores no reciban valores pasados.

Para emitir un evento en el `SharedFlow` podemos usar la *suspend function* `emit(evento)` o la función `tryEmit(evento)`, que **no** es una función suspendible. En Android normalmente se recomienda usar `tryEmit()` porque, si no hay recolectores y el búfer de `SharedFlow` está lleno (por ejemplo, `extraBufferCapacity = 0`), `emit()` suspenderá la corrutina hasta que haya espacio, lo cual raramente es deseable para un evento de UI. `tryEmit()` simplemente fallará (retornará `false`) y continuará, lo cual suele ser el comportamiento esperado («disparar y olvidar»).

**Uso de SharedFlow**

```kotlin
class MyViewModel : ViewModel() {

    private val _eventFlow = MutableSharedFlow<UiEvent>()
    val eventFlow: SharedFlow<UiEvent> = _eventFlow.asSharedFlow()

    fun saveUser() {
        // ... lógica para guardar ...
        if (success) {
            viewModelScope.launch {
                // Emitir el evento
                _eventFlow.tryEmit(UiEvent.NavigateToSuccess)
            }
        } else {
            viewModelScope.launch {
                _eventFlow.tryEmit(UiEvent.ShowToast("Error al guardar"))
            }
        }
    }
}

// Define tus eventos
sealed class UiEvent {
    object NavigateToSuccess : UiEvent()
    data class ShowToast(val message: String) : UiEvent()
}
```

---

## 21. Recolección de flujos desde actividad (o fragmento)

Para recolectar un flujo de forma segura desde una actividad (o fragmento) deberemos hacer uso de funciones disponibles en la siguiente librería, cuya dependencia deberemos agregar al archivo `build.gradle.kts` de nuestro módulo:

**`build.gradle.kts` del módulo**

```kotlin
dependencies {
    // ...
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:X.X.X")
}
```

Así, debemos hacer uso de la *suspend function* especial llamada `repeatOnLifecycle(lifecycleState, lambda)`. Dado que se trata de una *suspend function*, deberemos lanzarla en una corrutina, haciendo uso del *coroutine scope* proporcionado por la propiedad `lifecycleScope` de la actividad:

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

Al ejecutar `repeatOnLifecycle(lifecycleState, lambda)` la corrutina en la que se ha lanzado es suspendida hasta que el ciclo de vida alcance el estado `DESTROYED`.

Internamente, `repeatOnLifecycle(lifecycleState, lambda)` ejecutará en una nueva corrutina la lambda recibida cuando el ciclo de vida alcance el estado indicado, y la cancelará cuando abandone dicho estado. Por ejemplo, si hemos pasado como argumento para el estado el valor `Lifecycle.State.STARTED`, la corrutina para ejecutar la lambda será lanzada cuando la actividad esté en estado `STARTED`, y la corrutina será cancelada cuando pase al estado `STOPPED`. Dentro de la lambda realizaremos la operación de recolección del flujo, que será cancelada cuando se cancele la corrutina.

**Clase MainActivity**

```kotlin
class MainActivity : AppCompatActivity() {
    // ...

    override fun onCreate(savedInstanceState: Bundle?) {
        // ...
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.myFlow.collect {
                    // ...
                }
            }
        }
    }
}
```

De esta manera, podríamos decir que, gracias a este uso de `repeatOnLifecycle(lifecycleState, lambda)`, cada vez que la actividad pase al estado `STARTED`, ya sea porque se acaba de iniciar o porque la actividad ha dejado de estar en *background*, se realiza la recolección del flujo; y cada vez que la actividad pasa al estado `STOPPED`, por ejemplo cuando pasamos nuestra aplicación a *background*, la recolección del flujo será cancelada.

Debemos tener en cuenta que, por la naturaleza secuencial por defecto de las corrutinas, si dentro de la lambda de `repeatOnLifecycle(lifecycleState, lambda)` recolectamos de varios flujos distintos, para que dicha recolección se pueda realizar en paralelo es necesario que lancemos una corrutina hija independiente para cada recolección, mediante el *coroutine builder* `launch()`. Por ejemplo:

**Clase MainActivity**

```kotlin
class MainActivity : AppCompatActivity() {
    // ...

    override fun onCreate(savedInstanceState: Bundle?) {
        // ...
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                launch {
                    viewModel.myFlow.collect {
                        // ...
                    }
                }
                launch {
                    viewModel.myFlow2.collect {
                        // ...
                    }
                }
            }
        }
    }
}
```

---

## Esquema resumen de conceptos clave

| Concepto | Sintaxis | Idea clave |
| --- | --- | --- |
| Corrutina | `suspend`, `launch()`, `async()` | Código asíncrono no bloqueante; el hilo se libera al suspenderse. |
| Dependencias | `kotlinx-coroutines-core` · `kotlinx-coroutines-android` | Necesarias para usar corrutinas. |
| Función suspendible | `suspend fun` | Solo se llama desde otra `suspend` o desde una corrutina. |
| `launch()` | `scope.launch { }` | Lanza una corrutina sin valor de retorno; retorna un `Job`. |
| `Job` | `join()` · `cancel()` | La cancelación es cooperativa. |
| Coroutine scope | `CoroutineScope` | Define el ciclo de vida y el contexto de las corrutinas. |
| Concurrencia estructurada | Jerarquía padre-hijo | Espera a los hijos, cancelación en cascada, propagación de fallos. |
| `runBlocking` | `runBlocking { }` | Bloquea el hilo; solo para consola/tests. |
| `GlobalScope` | `GlobalScope.launch { }` | Desaconsejado: fugas de trabajo. |
| Ámbitos Android | `viewModelScope` · `lifecycleScope` | Se cancelan con el `ViewModel` o en `onDestroy()`. |
| Subámbito | `coroutineScope { }` | Espera a los hijos; un fallo cancela el grupo. |
| Subámbito supervisor | `supervisorScope { }` | Un fallo no cancela a los demás hijos. |
| Dispatchers | `IO` · `Default` · `Main` | E/S, CPU intensiva y hilo principal. |
| Cambio de contexto | `withContext(Dispatchers.IO) { }` | Ejecuta un bloque en otro *dispatcher*; retorna su valor. |
| `async()` | `async { }` → `Deferred<T>` | Corrutina con valor de retorno; se recoge con `await()`. |
| `Flow<T>` | `flow { emit(v) }` · `collect { }` | Flujo asíncrono de valores; *cold* y *unicast*. |
| Constructores de `Flow` | `flowOf()` · `asFlow()` · `emptyFlow()` · `callbackFlow()` | Distintas formas de crear flujos. |
| Operadores intermedios | `map` · `filter` · `debounce` · `flatMapLatest` · `onEach` · `take`… | Transforman el flujo; perezosos. |
| `catch` | `.catch { e -> }` | Captura errores del *upstream* y permite emitir un estado de error. |
| `flowOn` | `.flowOn(Dispatchers.IO)` | Cambia el contexto del productor y operadores anteriores. |
| Combinación | `combine` · `zip` · `merge` | Combinar estados (`combine`/`zip`) o eventos (`merge`). |
| `StateFlow` | `MutableStateFlow(v)` · `asStateFlow()` | Contenedor de estado *hot*; reemite el último valor. |
| `stateIn` | `.stateIn(scope, started, initialValue)` | Convierte un `Flow` frío en un `StateFlow`. |
| `SharedFlow` | `MutableSharedFlow<T>()` · `tryEmit()` | Eventos de un solo uso; `replay = 0`. |
| Recolección segura | `repeatOnLifecycle(Lifecycle.State.STARTED) { }` | Recolecta entre `STARTED` y `STOPPED`. |

## Relaciones

- Tema anterior: [[21 - Listas desplegables]]
- [[18 - ViewModel]] — el `viewModelScope` y el estado con `StateFlow`.
- [[19 - ViewModel-SavedState]] — el estado que sobrevive a la muerte del proceso.
- [[17 - Cambio de configuración]] — la recreación de la actividad y la recolección segura.
- [[20 - Listas]] — la carga asíncrona de la lista de una base de datos.
- Índice: [[DAM/Programacion_Multimedia_y_Dispositivos_Moviles/Indice|Índice de PMDM]]

## Para repasar

- [ ] Explicar qué es una corrutina y una función suspendible.
- [ ] Lanzar corrutinas con `launch()` y `async()` y distinguir `Job` y `Deferred`.
- [ ] Explicar la concurrencia estructurada y los subámbitos.
- [ ] Crear y usar ámbitos (`viewModelScope`, `lifecycleScope`, `coroutineScope`…).
- [ ] Elegir el *dispatcher* adecuado y cambiar de contexto con `withContext`.
- [ ] Crear y recolectar un `Flow` y usar sus operadores intermedios.
- [ ] Combinar *flows* con `combine`, `zip` y `merge`.
- [ ] Distinguir *cold flow* de *hot flow* y usar `StateFlow` y `SharedFlow`.
- [ ] Recolectar de forma segura con `repeatOnLifecycle`.
