---
asignatura: PSyP
tema: 8
tipo: ejercicio
estado: en curso
fecha: 2026-11-22
tags:
  - DAM/ejercicio
  - DAM/psyp/executors
  - DAM/psyp/threadpoolexecutor
  - DAM/psyp/thread-pool
---

# 08 · Ejercicios del Tema 8: Executor framework

> [!info] Asignatura
> [[DAM/Programacion_de_Servicios_y_Procesos/Indice|Programación de Servicios y Procesos]] · Tema 8 · Executor framework · [[08 - Executor framework#8.1 Introducción al executor framework|Apuntes del Tema (8.1)]]
> Ejercicio anterior: [[05 - Ejercicios del Tema 5]] (los Temas 6 y 7 aún no tienen ejercicios)
> **Ruta fuente:** `/home/dublem/Documentos/Programas_clase/procesos/` (un proyecto IntelliJ por ejercicio: `Tema8_Ejercicio1/`, `Tema8_Ejercicio2/`, `Tema8_Ejercicio3/`)

> [!note] Soluciones propias
> Estos ejercicios no tenían proyecto en `Programas_clase/`: los proyectos se crearon para esta nota. El 8.1 parte del [[3.E - Ejercicios del Tema 3#Ejercicio 3.2 · Tablas de potencias con Runnable, nombres y prioridades|ejercicio 3.2]] (tablas de potencias) y el 8.2, del [[3.E - Ejercicios del Tema 3#Ejercicio 3.4 · Suma de una matriz con un hilo por fila|ejercicio 3.4]] (suma de una matriz), de los proyectos Callable e InvokeAll de los apuntes; el 8.3, del Proyecto InvokeAny.

## Índice de Ejercicios

- [[#Ejercicio 8.1 · Tablas de potencias con CachedThreadPool y FixedThreadPool]]
- [[#Ejercicio 8.2 · Suma de una matriz con Callable: submit e invokeAll]]
- [[#Ejercicio 8.3 · Buscar un número en una matriz con invokeAny]]

---

## Ejercicio 8.1 · Tablas de potencias con CachedThreadPool y FixedThreadPool

> [!question] Enunciado (Tarea 2026/11/13, copiado de Classroom)
> 1. Lee los apartados 8.1-8.6 (ambos inclusive)
> 2. Visualiza los vídeos del 70 al 75 de la lista de vídeos del Tema 8
> 3. Realiza una aplicación similar a la "Tarea Tablas de potencia", pero esta vez usando ejecutores en vez de hilos gestionados por ti. Tendrás que crear la aplicación de dos formas distintas (dos main distintos), por un lado una versión que use un CachedThreadPool executor, y por otro lado otra versión que use un FixedThreadPool executor con un número fijo de hilos igual al número de procesadores disponibles. Entre una potencia y la siguiente el hilo correspondiente debe esperar 0,2 segundos. Además al imprimir cada potencia, se debe mostrar el nombre del hilo y el instance de tiempo (mm:ss:ms) en el que se ejecuta. El hilo principal, una vez enviadas las tareas al ejecutor debe esperar a que éste termine y mostrar el número máximo de hilos que éste ha usado.

> [!info] Proyecto
> **Proyecto IntelliJ:** `Tema8_Ejercicio1` (entrega: `Tema8_Ejercicio1 - DanielMadridMerida.zip`)
> **Ruta fuente:** `/home/dublem/Documentos/Programas_clase/procesos/Tema8_Ejercicio1/src/`
> **Apuntes:** [[08 - Executor framework#8.2 Executor|8.2 Executor]], [[08 - Executor framework#8.3 ThreadPoolExecutor|8.3 ThreadPoolExecutor]], [[08 - Executor framework#8.4 Terminación de un ejecutor|8.4 Terminación]], [[08 - Executor framework#8.5 CachedThreadPool|8.5 CachedThreadPool]] y [[08 - Executor framework#8.6 FixedThreadPool|8.6 FixedThreadPool]] (con sus [[08 - Executor framework#Proyecto CachedThreadPool|Proyecto CachedThreadPool]] y [[08 - Executor framework#Proyecto FixedThreadPool|Proyecto FixedThreadPool]]).

### Punto de partida: el ejercicio 3.2

- La "Tarea Tablas de potencia" es el [[3.E - Ejercicios del Tema 3#Ejercicio 3.2 · Tablas de potencias con Runnable, nombres y prioridades|ejercicio 3.2]]: 10 tareas `PowerTable`, una por número del 1 al 10, que muestran sus potencias del 0 al 10 con el nombre del hilo.
- **`PowerTable` ya era un `Runnable`**, que es justo lo que acepta un ejecutor. Solo cambian tres cosas dentro: la pausa de 0,2 s, el instante `mm:ss:SSS` y que el nombre del hilo ya no lo ponemos nosotros (lo pone el ejecutor: `pool-1-thread-N`).
- **Lo que desaparece es el `new Thread(...).start()`** del `Main`. En su lugar, `executor.execute(new PowerTable(i))`. Las prioridades del 3.2 tampoco están: el enunciado no las pide y con un ejecutor los hilos no son nuestros.
- **Dos `main` casi iguales.** Lo único que cambia entre las versiones es la línea que crea el ejecutor. Por eso lo común (enviar las 10 tareas, `shutdown()`, esperar y mostrar el máximo de hilos) va en una clase `PowerTablesLauncher`, y cada `main` solo crea su ejecutor y se lo pasa. Así no se repite código y no hay métodos `static` auxiliares.

> [!example] Analogía
> En el 3.2 éramos el jefe de obra que contrata a 10 albañiles, uno por tabla. Ahora llamamos a una empresa de trabajo temporal y le dejamos los 10 encargos:
> - **Cached**: "mándame a todos los que hagan falta". Como los 10 encargos llegan a la vez, manda 10.
> - **Fixed**: "tengo sitio para tantos como procesadores". Si son 4, los otros 6 encargos esperan en la cola a que alguien termine.

### Clases y métodos introducidos

| Elemento | Para qué se usa aquí | Apuntes |
|---|---|---|
| `Executors.newCachedThreadPool()` | Versión 1: crea los hilos que hagan falta | [[08 - Executor framework#8.5 CachedThreadPool\|8.5]] |
| `Executors.newFixedThreadPool(processors)` | Versión 2: como mucho un hilo por procesador | [[08 - Executor framework#8.6 FixedThreadPool\|8.6]] |
| `Runtime.getRuntime().availableProcessors()` | Número de procesadores del equipo | [[08 - Executor framework#8.6 FixedThreadPool\|8.6]] |
| `(ThreadPoolExecutor)` | Cast: las fábricas devuelven `ExecutorService`, que no tiene `getLargestPoolSize()` | [[08 - Executor framework#8.3 ThreadPoolExecutor\|8.3]] |
| `executor.execute(runnable)` | Enviar cada tabla al ejecutor sin bloquear | [[08 - Executor framework#8.2 Executor\|8.2]] |
| `executor.shutdown()` | No admitir más tareas y acabar las enviadas | [[08 - Executor framework#8.4 Terminación de un ejecutor\|8.4]] |
| `executor.awaitTermination(1, TimeUnit.DAYS)` | El hilo principal espera a que el ejecutor termine | [[08 - Executor framework#8.4 Terminación de un ejecutor\|8.4]] |
| `executor.getLargestPoolSize()` | Máximo de hilos que ha tenido el pool a la vez | [[08 - Executor framework#8.3 ThreadPoolExecutor\|8.3]] |
| `TimeUnit.MILLISECONDS.sleep(200)` | Los 0,2 s entre potencia y potencia | [[03 - Gestión de hilos#3.6 Dormir un hilo\|3.6]] |
| `DateTimeFormatter.ofPattern("mm:ss:SSS")` | Instante con minutos, segundos y milisegundos | — |

### Código fuente (`Tema8_Ejercicio1/src/PowerTable.java`)

```java
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.TimeUnit;

// Tarea que muestra la tabla de potencias de un número (exponentes del 0 al 10).
// Ya no crea ni arranca su hilo: se la entregamos a un ejecutor y él decide qué hilo la ejecuta
public class PowerTable implements Runnable {

    private static final int MAX_EXPONENT = 10;
    private static final int PAUSE_MILLIS = 200; // 0,2 segundos entre una potencia y la siguiente
    private static final DateTimeFormatter TIME_FORMAT = DateTimeFormatter.ofPattern("mm:ss:SSS");

    private final int number;

    public PowerTable(int number) {
        this.number = number;
    }

    // Código que ejecuta el hilo del ejecutor al que le toque esta tarea
    @Override
    public void run() {
        // El nombre lo pone el ejecutor: "pool-1-thread-N"
        String threadName = Thread.currentThread().getName();
        long power = 1; // number ^ 0 = 1
        try {
            for (int exponent = 0; exponent <= MAX_EXPONENT; exponent++) {
                System.out.printf("[%s] %s: %d ^ %d = %d\n", now(), threadName, number, exponent, power);
                power *= number; // la siguiente potencia es la actual por el número
                TimeUnit.MILLISECONDS.sleep(PAUSE_MILLIS);
            }
        } catch (InterruptedException e) {
            System.out.printf("%s: la tabla del %d se ha interrumpido\n", threadName, number);
        }
    }

    // Instante actual con minutos, segundos y milisegundos (mm:ss:SSS)
    private String now() {
        return LocalTime.now().format(TIME_FORMAT);
    }

}
```

### Código fuente (`Tema8_Ejercicio1/src/PowerTablesLauncher.java`)

```java
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

// Envía las 10 tablas de potencias a un ejecutor, espera a que termine y muestra cuántos hilos ha usado.
// Lo usan los dos main: solo cambia el tipo de ejecutor que reciben
public class PowerTablesLauncher {

    private static final int LAST_NUMBER = 10;

    private final ThreadPoolExecutor executor;

    public PowerTablesLauncher(ThreadPoolExecutor executor) {
        this.executor = executor;
    }

    public void launch() throws InterruptedException {
        for (int i = 1; i <= LAST_NUMBER; i++) {
            // execute() no bloquea: deja la tarea al ejecutor y el bucle sigue
            executor.execute(new PowerTable(i));
        }
        // Ya no se admiten tareas nuevas; las enviadas se terminan de ejecutar
        executor.shutdown();
        // El hilo principal se bloquea hasta que el ejecutor ha terminado todas las tareas
        executor.awaitTermination(1, TimeUnit.DAYS);
        // Máximo de hilos que ha llegado a tener el ejecutor a la vez
        System.out.printf("Número máximo de hilos usados por el ejecutor: %d\n", executor.getLargestPoolSize());
    }

}
```

### Código fuente (`Tema8_Ejercicio1/src/CachedThreadPoolMain.java`)

```java
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadPoolExecutor;

// Versión 1: CachedThreadPool (crea los hilos que hagan falta y reutiliza los que quedan libres)
public class CachedThreadPoolMain {

    public static void main(String[] args) throws InterruptedException {
        // newCachedThreadPool() devuelve un ExecutorService: el cast deja usar getLargestPoolSize()
        ThreadPoolExecutor executor = (ThreadPoolExecutor) Executors.newCachedThreadPool();
        PowerTablesLauncher launcher = new PowerTablesLauncher(executor);
        launcher.launch();
    }

}
```

### Código fuente (`Tema8_Ejercicio1/src/FixedThreadPoolMain.java`)

```java
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadPoolExecutor;

// Versión 2: FixedThreadPool con tantos hilos como procesadores tenga el equipo
public class FixedThreadPoolMain {

    public static void main(String[] args) throws InterruptedException {
        int processors = Runtime.getRuntime().availableProcessors();
        System.out.printf("Procesadores disponibles: %d\n", processors);
        // Como mucho 'processors' hilos; las tareas que no caben esperan en la cola
        ThreadPoolExecutor executor = (ThreadPoolExecutor) Executors.newFixedThreadPool(processors);
        PowerTablesLauncher launcher = new PowerTablesLauncher(executor);
        launcher.launch();
    }

}
```

### Explicación paso a paso

**`PowerTable`, la tarea**

1. **Sigue siendo un `Runnable`.** Un ejecutor recibe tareas, no hilos. Si `PowerTable` extendiera de `Thread` (como en el 3.1), también funcionaría, porque `Thread` implementa `Runnable`. Pero sería un sinsentido: se crearía un objeto hilo que nadie arranca.
2. **El nombre del hilo es el del ejecutor.** `Thread.currentThread().getName()` devuelve `pool-1-thread-N`: pool número 1, hilo número N. En el 3.2 le poníamos nosotros `"Thread-" + i`; aquí no creamos los hilos y no podemos (para eso está `ThreadFactory`, apartado 8.12).
3. **El instante, con `mm:ss:SSS`.** `mm` son minutos, `ss` segundos y `SSS` milisegundos. Ojo con las mayúsculas: `MM` sería el mes y `ss` en mayúscula (`SS`) serían fracciones de segundo.
4. **La pausa va después de imprimir.** Así la potencia 0 sale nada más empezar la tarea y entre cada línea y la siguiente del mismo hilo pasan 0,2 s. Cada tabla dura unos 11 × 0,2 = 2,2 s.
5. **`sleep()` obliga a capturar `InterruptedException`.** `run()` no puede declarar `throws` porque el `run()` de `Runnable` no lo declara. Pasaría si alguien hiciera `shutdownNow()` mientras la tabla duerme ([[08 - Executor framework#8.4 Terminación de un ejecutor|8.4]]).

**`PowerTablesLauncher`, lo común a los dos `main`**

1. **Recibe el ejecutor en el constructor.** Así la misma clase sirve para el Cached y para el Fixed. El tipo es `ThreadPoolExecutor` y no `ExecutorService` porque al final necesitamos `getLargestPoolSize()`.
2. **`execute()` en un bucle.** Las 10 tareas se envían casi a la vez: `execute()` no espera a que la tarea termine, igual que `start()`.
3. **`shutdown()` justo después de enviar.** No para nada: solo cierra la puerta a tareas nuevas. Las 10 tablas siguen ejecutándose hasta el final. Sin él, los hilos del ejecutor se quedarían esperando trabajo y el programa no terminaría (en el Cached, hasta 60 s después; en el Fixed, nunca).
4. **`awaitTermination(1, TimeUnit.DAYS)` es el "espera a que termine" del enunciado.** El hilo principal se bloquea hasta que acaban las 10 tablas. El día es solo un tope muy grande: en cuanto el ejecutor termina, la llamada vuelve.
5. **`getLargestPoolSize()` y no `getPoolSize()`.** Cuando el ejecutor ha terminado ya no tiene hilos, así que `getPoolSize()` daría 0. El enunciado pide el **máximo** que ha usado, que es justo lo que guarda `getLargestPoolSize()`.

**Los dos `main`**

1. **El cast `(ThreadPoolExecutor)`.** `Executors.newCachedThreadPool()` y `newFixedThreadPool(n)` están declarados para devolver un `ExecutorService`, pero por dentro crean un `ThreadPoolExecutor`. El cast le dice al compilador "sé que es un `ThreadPoolExecutor`", y así podemos pasarlo al lanzador.
2. **Cached:** no hay que decirle cuántos hilos. Como las 10 tareas llegan a la vez y ninguna ha terminado cuando llega la siguiente, crea **10 hilos**.
3. **Fixed:** se le pasa `availableProcessors()`. Si hay 4 procesadores, crea 4 hilos. Las otras 6 tablas esperan en la cola y las van cogiendo los hilos que terminan. Se ve en la salida: `pool-1-thread-1` hace la tabla del 1 y luego la del 7, por ejemplo.

> [!warning] Errores típicos
> - **Olvidar `shutdown()`**: `awaitTermination()` espera hasta el tope (¡un día!) y el programa no muestra el número de hilos.
> - **Llamar a `awaitTermination()` antes que a `shutdown()`**: el mismo problema; el ejecutor no se da por terminado mientras admita tareas.
> - **Mostrar `getPoolSize()` al final**: sale 0, porque el ejecutor ya no tiene hilos.
> - **Usar `ExecutorService` como tipo de la variable**: no compila `getLargestPoolSize()`, que solo existe en `ThreadPoolExecutor`.
> - **Patrón `"mm:ss:ms"` tal cual**: en `DateTimeFormatter`, `m` es minuto y `s` segundo, así que `ms` saldría como minuto + segundo. Los milisegundos son `SSS`.

### Compilación y ejecución

Desde IntelliJ: abrir la carpeta `Tema8_Ejercicio1` y ejecutar `CachedThreadPoolMain` o `FixedThreadPoolMain` (botón ▶ junto a cada `main`). Desde terminal:

```bash
cd src
javac *.java
java CachedThreadPoolMain
java FixedThreadPoolMain
# Simular un equipo de 4 procesadores para ver la cola del FixedThreadPool
java -XX:ActiveProcessorCount=4 FixedThreadPoolMain
```

#### Ejemplo

Salidas reales (recortadas: cada ejecución tiene 110 líneas de potencias).

**CachedThreadPool:** las 10 tablas empiezan en el mismo milisegundo, cada una en su hilo.

```text
[02:48:130] pool-1-thread-10: 10 ^ 0 = 1
[02:48:130] pool-1-thread-9: 9 ^ 0 = 1
[02:48:130] pool-1-thread-6: 6 ^ 0 = 1
[02:48:130] pool-1-thread-2: 2 ^ 0 = 1
[02:48:130] pool-1-thread-3: 3 ^ 0 = 1
[02:48:130] pool-1-thread-1: 1 ^ 0 = 1
[02:48:130] pool-1-thread-8: 8 ^ 0 = 1
[02:48:130] pool-1-thread-4: 4 ^ 0 = 1
[02:48:130] pool-1-thread-5: 5 ^ 0 = 1
[02:48:130] pool-1-thread-7: 7 ^ 0 = 1
[02:48:342] pool-1-thread-6: 6 ^ 1 = 6
[02:48:342] pool-1-thread-2: 2 ^ 1 = 2
...
[02:50:145] pool-1-thread-5: 5 ^ 10 = 9765625
[02:50:145] pool-1-thread-7: 7 ^ 10 = 282475249
Número máximo de hilos usados por el ejecutor: 10
```

**FixedThreadPool en este PC (16 procesadores):** también 10, porque solo hay 10 tareas.

```text
Procesadores disponibles: 16
[02:50:417] pool-1-thread-7: 7 ^ 0 = 1
[02:50:417] pool-1-thread-4: 4 ^ 0 = 1
...
[02:52:423] pool-1-thread-10: 10 ^ 10 = 10000000000
Número máximo de hilos usados por el ejecutor: 10
```

**FixedThreadPool con 4 procesadores (`-XX:ActiveProcessorCount=4`):** aquí sí se ve la cola.

```text
Procesadores disponibles: 4
[02:52:674] pool-1-thread-2: 2 ^ 0 = 1
[02:52:674] pool-1-thread-3: 3 ^ 0 = 1
[02:52:674] pool-1-thread-1: 1 ^ 0 = 1
[02:52:674] pool-1-thread-4: 4 ^ 0 = 1
[02:52:875] pool-1-thread-2: 2 ^ 1 = 2
...
[02:54:679] pool-1-thread-1: 1 ^ 10 = 1
[02:54:679] pool-1-thread-4: 4 ^ 10 = 1048576
[02:54:879] pool-1-thread-2: 5 ^ 0 = 1
[02:54:879] pool-1-thread-3: 6 ^ 0 = 1
[02:54:879] pool-1-thread-1: 7 ^ 0 = 1
[02:54:879] pool-1-thread-4: 8 ^ 0 = 1
[02:55:079] pool-1-thread-2: 5 ^ 1 = 5
...
[02:59:085] pool-1-thread-4: 10 ^ 10 = 10000000000
[02:59:085] pool-1-thread-2: 9 ^ 10 = 3486784401
Número máximo de hilos usados por el ejecutor: 4
```

> [!tip] Comprobación
> - **Cada hilo escribe cada 0,2 s**: entre `02:48:130` y `02:48:342` hay unos 200 ms.
> - **Cached = 10 hilos y unos 2 s en total**: todas las tablas van en paralelo.
> - **Fixed con 4 = 4 hilos y unos 6,6 s**: tres tandas (4 + 4 + 2 tablas). Los hilos se **reutilizan**: `pool-1-thread-2` acaba la tabla del 2 y empieza la del 5; `pool-1-thread-1`, la del 1 y luego la del 7.
> - **Con 16 procesadores, Fixed también da 10**: un FixedThreadPool solo crea hilos cuando llegan tareas, así que nunca pasa de 10 si solo hay 10 ([[08 - Executor framework#8.6 FixedThreadPool|8.6]]). En los ordenadores de clase, con menos núcleos, saldrá su número de procesadores.
> - **La línea del máximo de hilos sale siempre la última**: el hilo principal está bloqueado en `awaitTermination()` hasta que acaban todas las tablas.

---

## Ejercicio 8.2 · Suma de una matriz con Callable: submit e invokeAll

> [!question] Enunciado (Tarea 2026/11/13 «submit e invokeAll», copiado de Classroom)
> 1. Lee los apartados 8.7-8.10 (ambos inclusive).
> 2. Visualiza los vídeos del 76 al 78 (ambos inclusive) de la lista de vídeos del Tema 8.
> 3. Realiza una aplicación que calcule la suma de una matriz 5x5 de valores generados aleatoriamente (de 1 a 10), pero de una forma concurrente.
> Para ello se usará un ejecutor con un número de hilos fijo igual al número de núcleos de procesamiento disponibles.
> El hilo principal enviará al ejecutor 5 tareas Callable, una por cada fila de la matriz, cuyo objetivo será sumar los valores de dicha fila de la matriz y retornar el resultado.
> Una vez el hilo principal haya obtenido todos los valores correspondientes a las sumas parciales de cada fila, deberá lanzar otra tarea Callable al ejecutor para que realice la suma final de las sumas parciales, que deberá retornar la suma total, que el hilo principal deberá mostrar por pantalla una vez el executor haya sido finalizado.
> La aplicación debe realizarse en dos versiones distintas (haz dos funciones main distintas):
> - Una versión en la que para el envío de las tareas correspondientes a las sumas parciales se haga uso del método submit(tareaCallable) del ejecutor.
> - Otra versión en la que para el envío de las tareas correspondientes a las sumas parciales se haga uso del método invokeAll(listaTareasCallable) del ejecutor.

> [!info] Proyecto
> **Proyecto IntelliJ:** `Tema8_Ejercicio2` (entrega: `Tema8_Ejercicio2 - DanielMadridMerida.zip`)
> **Ruta fuente:** `/home/dublem/Documentos/Programas_clase/procesos/Tema8_Ejercicio2/src/`
> **Apuntes:** [[08 - Executor framework#8.7 Callable|8.7 Callable]], [[08 - Executor framework#8.8 Future|8.8 Future]], [[08 - Executor framework#8.9 Métodos de envío de tareas en la interfaz ExecutorService|8.9 submit()]] (con su [[08 - Executor framework#Proyecto Callable|Proyecto Callable]]) y [[08 - Executor framework#8.10 invokeAll()|8.10 invokeAll()]] (con su [[08 - Executor framework#Proyecto InvokeAll|Proyecto InvokeAll]]).

### Punto de partida: el ejercicio 3.4 y los proyectos Callable e InvokeAll

- **El problema ya lo resolviste en el [[3.E - Ejercicios del Tema 3#Ejercicio 3.4 · Suma de una matriz con un hilo por fila|ejercicio 3.4]]** con un hilo por fila: `Matrix` guarda la matriz y `RowAdder` (un `Runnable`) suma una fila. Como `run()` no puede devolver nada, la suma se guardaba **en un atributo** y había que hacer `join()` antes de leerla con `getSum()`.
- **Con `Callable<Integer>` la tarea devuelve el resultado.** `call()` retorna la suma y el ejecutor la guarda en un `Future<Integer>`. Ni atributo, ni `join()`: `future.get()` espera a que la tarea termine y te da el valor ([[08 - Executor framework#8.8 Future|8.8]]).
- **Versión `submit`: calcada del Proyecto Callable.** Allí se envían 10 factoriales con `submit(task)`, se guardan los `Future` en una `List<Future<Integer>>` y luego se recorre la lista con `get()`. Aquí, igual con 5 filas.
- **Versión `invokeAll`: calcada del Proyecto InvokeAll.** Se meten las tareas en una `List` y una sola llamada `invokeAll(tasks)` las envía todas y **bloquea hasta que terminan todas**. Devuelve la lista de `Future` en el mismo orden que las tareas.
- **La suma final también es una tarea `Callable`** (`TotalAdder`), como pide el enunciado: el hilo principal no suma, solo reparte el trabajo y recoge resultados.
- **Lo común va en `MatrixSummer`.** Los dos `main` solo cambian en una línea (`partialSumsWithSubmit()` o `partialSumsWithInvokeAll()`), así que el ejecutor y la suma final viven en una clase con métodos de instancia, como el `PowerTablesLauncher` del 8.1.

> [!example] Analogía
> Eres el jefe de un equipo de contables (el ejecutor) y tienes 5 facturas (las filas).
> - **`submit()`**: le das cada factura a un contable y él te da **un resguardo** (`Future`) en ese momento. Luego vas pasando por las mesas con los resguardos: si un contable aún no ha terminado, te quedas esperando delante de él (`get()` bloquea).
> - **`invokeAll()`**: dejas las 5 facturas en la bandeja y **te sientas a esperar** hasta que todos han terminado. Cuando te levantas, todos los resguardos ya tienen el resultado (`get()` no espera).
> - Al final, le das las 5 cifras a otro contable para que haga la suma total (`TotalAdder`).

### Clases y métodos introducidos

| Elemento | Para qué se usa aquí | Apuntes |
|---|---|---|
| `Callable<Integer>` → `Integer call()` | Tareas que **retornan** la suma de una fila (`RowAdder`) y la total (`TotalAdder`) | [[08 - Executor framework#8.7 Callable\|8.7]] |
| `Future<Integer>` | "Resguardo" del resultado de cada tarea | [[08 - Executor framework#8.8 Future\|8.8]] |
| `future.get()` | Obtener el resultado; bloquea si la tarea aún no ha terminado | [[08 - Executor framework#8.8 Future\|8.8]] |
| `executor.submit(callable)` | Versión 1: enviar una tarea y recibir su `Future` al instante | [[08 - Executor framework#8.9 Métodos de envío de tareas en la interfaz ExecutorService\|8.9]] |
| `executor.invokeAll(tasks)` | Versión 2: enviar la lista entera y esperar a que acaben todas | [[08 - Executor framework#8.10 invokeAll()\|8.10]] |
| `ExecutionException` | La lanza `get()` si la tarea lanzó una excepción dentro de `call()` | [[08 - Executor framework#8.8 Future\|8.8]] |
| `Executors.newFixedThreadPool(processors)` | Hilos fijos = núcleos disponibles | [[08 - Executor framework#8.6 FixedThreadPool\|8.6]] |
| `shutdown()` + `awaitTermination()` en un `finally` | Terminar el ejecutor siempre, también si algo falla, y mostrar el total después | [[08 - Executor framework#8.4 Terminación de un ejecutor\|8.4]] |
| `ThreadLocalRandom.current().nextInt(1, 11)` | Valores del 1 al 10 (el límite no se incluye) | [[05 - Barreras#Proyecto CountDownLatch\|5.2 → Proyecto CountDownLatch]] |

### Código fuente (`Tema8_Ejercicio2/src/Matrix.java`)

```java
import java.util.concurrent.ThreadLocalRandom;

// Matriz cuadrada de enteros rellena con números aleatorios del 1 al 10
public class Matrix {

    private static final int MIN_VALUE = 1;
    private static final int MAX_VALUE = 10;

    private final int[][] cells;

    public Matrix(int size) {
        cells = new int[size][size];
        for (int row = 0; row < size; row++) {
            for (int column = 0; column < size; column++) {
                // nextInt(origen, límite): el límite no se incluye, por eso MAX_VALUE + 1
                cells[row][column] = ThreadLocalRandom.current().nextInt(MIN_VALUE, MAX_VALUE + 1);
            }
        }
    }

    public int getSize() {
        return cells.length;
    }

    public int[] getRow(int row) {
        return cells[row];
    }

    // Suma secuencial de todas las celdas (solo para comprobar el resultado concurrente)
    public int sum() {
        int total = 0;
        for (int[] row : cells) {
            for (int value : row) {
                total += value;
            }
        }
        return total;
    }

    public void show() {
        for (int[] row : cells) {
            for (int value : row) {
                System.out.printf("%3d", value);
            }
            System.out.println();
        }
    }

}
```

### Código fuente (`Tema8_Ejercicio2/src/RowAdder.java`)

```java
import java.util.concurrent.Callable;

// Tarea que suma los valores de una fila y RETORNA el resultado (en el 3.4 se guardaba en un atributo)
public class RowAdder implements Callable<Integer> {

    private final int rowIndex;
    private final int[] row;

    public RowAdder(int rowIndex, int[] row) {
        this.rowIndex = rowIndex;
        this.row = row;
    }

    @Override
    public Integer call() {
        int sum = 0;
        for (int value : row) {
            sum += value;
        }
        System.out.printf("%s: suma de la fila %d = %d\n", Thread.currentThread().getName(), rowIndex, sum);
        return sum; // este valor es el que devolverá future.get()
    }

}
```

### Código fuente (`Tema8_Ejercicio2/src/TotalAdder.java`)

```java
import java.util.List;
import java.util.concurrent.Callable;

// Tarea que suma las sumas parciales de las filas y retorna la suma total de la matriz
public class TotalAdder implements Callable<Integer> {

    private final List<Integer> partialSums;

    public TotalAdder(List<Integer> partialSums) {
        this.partialSums = partialSums;
    }

    @Override
    public Integer call() {
        int total = 0;
        for (int partialSum : partialSums) {
            total += partialSum;
        }
        System.out.printf("%s: suma de las sumas parciales = %d\n", Thread.currentThread().getName(), total);
        return total;
    }

}
```

### Código fuente (`Tema8_Ejercicio2/src/MatrixSummer.java`)

```java
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

// Suma una matriz de forma concurrente con un ejecutor de tantos hilos como núcleos.
// Las dos versiones (submit e invokeAll) solo cambian en cómo se obtienen las sumas parciales
public class MatrixSummer {

    private final Matrix matrix;
    private final ExecutorService executor;

    public MatrixSummer(Matrix matrix) {
        this.matrix = matrix;
        int processors = Runtime.getRuntime().availableProcessors();
        System.out.printf("Ejecutor con %d hilos (uno por núcleo)\n", processors);
        this.executor = Executors.newFixedThreadPool(processors);
    }

    // Versión 1: una llamada a submit() por fila; cada una devuelve su Future al momento
    public List<Integer> partialSumsWithSubmit() throws InterruptedException, ExecutionException {
        List<Future<Integer>> futures = new ArrayList<>();
        for (int i = 0; i < matrix.getSize(); i++) {
            futures.add(executor.submit(new RowAdder(i, matrix.getRow(i))));
        }
        // Aquí las tareas pueden seguir ejecutándose: get() bloquea hasta que termine cada una
        return getResults(futures);
    }

    // Versión 2: invokeAll() envía todas las tareas y bloquea hasta que hayan terminado todas
    public List<Integer> partialSumsWithInvokeAll() throws InterruptedException, ExecutionException {
        List<RowAdder> tasks = new ArrayList<>();
        for (int i = 0; i < matrix.getSize(); i++) {
            tasks.add(new RowAdder(i, matrix.getRow(i)));
        }
        List<Future<Integer>> futures = executor.invokeAll(tasks);
        // Aquí todas las tareas ya han terminado: get() devuelve el resultado sin esperar
        return getResults(futures);
    }

    // Segunda fase: otra tarea Callable suma las sumas parciales
    public int totalSum(List<Integer> partialSums) throws InterruptedException, ExecutionException {
        Future<Integer> future = executor.submit(new TotalAdder(partialSums));
        return future.get();
    }

    // Termina el ejecutor y espera a que acabe
    public void shutdown() throws InterruptedException {
        executor.shutdown();
        executor.awaitTermination(1, TimeUnit.DAYS);
    }

    // Saca el resultado de cada Future, en el mismo orden que las filas
    private List<Integer> getResults(List<Future<Integer>> futures) throws InterruptedException, ExecutionException {
        List<Integer> results = new ArrayList<>();
        for (Future<Integer> future : futures) {
            results.add(future.get());
        }
        return results;
    }

}
```

### Código fuente (`Tema8_Ejercicio2/src/SubmitMain.java`)

```java
import java.util.List;
import java.util.concurrent.ExecutionException;

// Versión 1: las sumas parciales se envían con submit(tareaCallable)
public class SubmitMain {

    private static final int SIZE = 5;

    public static void main(String[] args) throws InterruptedException, ExecutionException {
        Matrix matrix = new Matrix(SIZE);
        matrix.show();
        MatrixSummer summer = new MatrixSummer(matrix);
        int total;
        try {
            List<Integer> partialSums = summer.partialSumsWithSubmit();
            System.out.printf("Sumas parciales: %s\n", partialSums);
            total = summer.totalSum(partialSums);
        } finally {
            // El ejecutor se termina pase lo que pase (aunque una tarea lance una excepción)
            summer.shutdown();
        }
        // El total se muestra cuando el ejecutor ya ha finalizado
        System.out.printf("Suma total: %d (comprobación secuencial: %d)\n", total, matrix.sum());
    }

}
```

### Código fuente (`Tema8_Ejercicio2/src/InvokeAllMain.java`)

```java
import java.util.List;
import java.util.concurrent.ExecutionException;

// Versión 2: las sumas parciales se envían todas juntas con invokeAll(listaTareasCallable)
public class InvokeAllMain {

    private static final int SIZE = 5;

    public static void main(String[] args) throws InterruptedException, ExecutionException {
        Matrix matrix = new Matrix(SIZE);
        matrix.show();
        MatrixSummer summer = new MatrixSummer(matrix);
        int total;
        try {
            List<Integer> partialSums = summer.partialSumsWithInvokeAll();
            System.out.printf("Sumas parciales: %s\n", partialSums);
            total = summer.totalSum(partialSums);
        } finally {
            // El ejecutor se termina pase lo que pase (aunque una tarea lance una excepción)
            summer.shutdown();
        }
        // El total se muestra cuando el ejecutor ya ha finalizado
        System.out.printf("Suma total: %d (comprobación secuencial: %d)\n", total, matrix.sum());
    }

}
```

### Explicación paso a paso

**`Matrix`, la matriz**

1. **Es la del 3.4 con otro rango.** Allí los valores iban de 0 a 9; el enunciado pide **de 1 a 10**, así que `nextInt(1, 11)`: el segundo número **no se incluye**.
2. **`sum()` es solo para comprobar.** Suma la matriz de forma secuencial (sin hilos) para ver que el resultado concurrente es correcto.

**`RowAdder` y `TotalAdder`, las tareas**

1. **`implements Callable<Integer>`**: el `<Integer>` es el tipo que devuelve `call()`. Tiene que ser `Integer` y no `int` porque los genéricos solo admiten objetos; Java convierte el `int sum` en `Integer` automáticamente (*autoboxing*).
2. **`call()` retorna la suma.** Es la gran diferencia con el `RowAdder` del 3.4: ya no hace falta un atributo `sum` ni un *getter* que solo es fiable después del `join()`.
3. **`call()` no declara `throws Exception`.** Se puede: al sobrescribir un método se pueden quitar excepciones, no añadirlas. Como sumar no lanza nada, no hace falta.
4. **Cada tarea escribe el nombre de su hilo**, para ver en la salida que las filas se suman en hilos distintos y en cualquier orden.
5. **`TotalAdder` recibe la lista de sumas parciales** en el constructor y devuelve la suma total. Es la "otra tarea Callable" del enunciado.

**`MatrixSummer`, el ejecutor y las dos formas de enviar**

1. **El constructor crea el `FixedThreadPool` con `availableProcessors()` hilos**, como pide el enunciado.
2. **`partialSumsWithSubmit()`**: un `for` con `executor.submit(new RowAdder(...))`. Cada `submit()` vuelve **enseguida** con un `Future`, aunque la tarea no haya empezado. Los `Future` se guardan en una lista, como en el Proyecto Callable.
3. **`partialSumsWithInvokeAll()`**: primero se crea la `List<RowAdder>` con las 5 tareas y luego una sola llamada `executor.invokeAll(tasks)`. El hilo principal **se bloquea** dentro de `invokeAll()` hasta que han terminado las 5 ([[08 - Executor framework#8.10 invokeAll()|8.10]]).
4. **`getResults()` es igual en las dos versiones**: recorre los `Future` y llama a `get()`. La diferencia está en **cuándo** espera:
   - con `submit()`, el `get()` de una fila que aún se está sumando **bloquea** hasta que termina;
   - con `invokeAll()`, todas han terminado ya y `get()` **devuelve al momento**.
5. **Las sumas salen en el orden de las filas** aunque las tareas terminen en otro orden: la lista de `Future` está en el orden en que se enviaron las tareas, no en el que terminaron. En la primera ejecución del ejemplo terminan 0, 3, 2, 1, 4 y la lista sale `[23, 30, 17, 28, 32]` (filas 0 a 4).
6. **`totalSum()`** envía el `TotalAdder` con `submit()` y espera su resultado con `get()`. Solo se puede lanzar cuando ya están **todas** las sumas parciales: por eso va después de `getResults()`.
7. **`shutdown()`** cierra el ejecutor y espera con `awaitTermination()`, como en el 8.1.

**Los dos `main`**

1. **Son iguales salvo una línea**: `partialSumsWithSubmit()` o `partialSumsWithInvokeAll()`.
2. **`try`/`finally`**: el `finally` hace `summer.shutdown()` **pase lo que pase**. Si una tarea fallara, `get()` lanzaría `ExecutionException`, se saldría del `try` y, sin el `finally`, el ejecutor se quedaría vivo y el programa no terminaría. Es lo que hace el profesor en el Proyecto Callable (`finally { fixedThreadPool.shutdown(); }`).
3. **El total se muestra después del `finally`**, es decir, **cuando el ejecutor ya ha terminado**, como pide el enunciado. Por eso `total` se declara antes del `try`.
4. **`main` declara `throws InterruptedException, ExecutionException`.** Son excepciones comprobadas que lanzan `get()`, `invokeAll()` y `awaitTermination()`. Aquí ninguna tarea puede fallar, así que no se capturan una a una como en el proyecto del profesor.

> [!tip] ¿Por qué la suma final la hace `pool-1-thread-6`?
> Había 5 hilos libres, pero el ejecutor crea un sexto. Es la **Fase 1** de la [[08 - Executor framework#Lógica de decisión|lógica de decisión]] del `ThreadPoolExecutor` (8.3): *"si el número actual de hilos es menor que `corePoolSize`, el executor **siempre** crea un nuevo hilo para procesar la tarea entrante, incluso si existen hilos inactivos en el pool"*. Con 16 núcleos, `corePoolSize` es 16. Con 2 núcleos (tercera ejecución del ejemplo) ya no puede crear más y la suma final la hace un hilo reutilizado (`pool-1-thread-1`).

> [!warning] Errores típicos
> - **Llamar a `get()` justo después de cada `submit()`** (dentro del mismo `for`): el hilo principal esperaría a que acabe cada fila antes de enviar la siguiente y las sumas serían **secuenciales**. Primero se envían todas, luego se recogen.
> - **Lanzar el `TotalAdder` antes de tener todas las sumas parciales**: sumaría una lista incompleta.
> - **`implements Callable<int>`**: no compila; los genéricos necesitan `Integer`.
> - **Hacer `shutdown()` fuera de un `finally`**: si falla una tarea, el programa no termina.
> - **Mostrar el total antes de terminar el ejecutor**: el enunciado pide mostrarlo "una vez el executor haya sido finalizado".

### Compilación y ejecución

Desde IntelliJ: abrir la carpeta `Tema8_Ejercicio2` y ejecutar `SubmitMain` o `InvokeAllMain`. Desde terminal:

```bash
cd src
javac *.java
java SubmitMain
java InvokeAllMain
# Simular un equipo de 2 núcleos para ver cómo se reutilizan los hilos
java -XX:ActiveProcessorCount=2 InvokeAllMain
```

#### Ejemplo

Salidas reales (la matriz cambia en cada ejecución).

**`SubmitMain`**: las filas terminan en desorden (0, 3, 2, 1, 4), pero la lista de sumas sale en orden de filas.

```text
  6  4  3  8  2
  8  4  6  4  8
  3  3  3  7  1
  4 10  3  9  2
  8  4  6  6  8
Ejecutor con 16 hilos (uno por núcleo)
pool-1-thread-1: suma de la fila 0 = 23
pool-1-thread-4: suma de la fila 3 = 28
pool-1-thread-3: suma de la fila 2 = 17
pool-1-thread-2: suma de la fila 1 = 30
pool-1-thread-5: suma de la fila 4 = 32
Sumas parciales: [23, 30, 17, 28, 32]
pool-1-thread-6: suma de las sumas parciales = 130
Suma total: 130 (comprobación secuencial: 130)
```

**`InvokeAllMain`**:

```text
  9  9  4  8  5
  1  6 10  2  8
  8  1  8  9  5
  9  7  9  5  3
  1  6 10  3  3
Ejecutor con 16 hilos (uno por núcleo)
pool-1-thread-1: suma de la fila 0 = 35
pool-1-thread-2: suma de la fila 1 = 27
pool-1-thread-3: suma de la fila 2 = 31
pool-1-thread-4: suma de la fila 3 = 33
pool-1-thread-5: suma de la fila 4 = 23
Sumas parciales: [35, 27, 31, 33, 23]
pool-1-thread-6: suma de las sumas parciales = 149
Suma total: 149 (comprobación secuencial: 149)
```

**`InvokeAllMain` con 2 núcleos**: los dos hilos se reparten las 5 filas y uno de ellos hace también la suma final.

```text
  4  9  9  7  4
  8  7  2  4  8
 10  1  8  4  4
  1  3 10  4  3
  4  1  4  3  1
Ejecutor con 2 hilos (uno por núcleo)
pool-1-thread-1: suma de la fila 0 = 33
pool-1-thread-2: suma de la fila 1 = 29
pool-1-thread-2: suma de la fila 2 = 27
pool-1-thread-1: suma de la fila 3 = 21
pool-1-thread-2: suma de la fila 4 = 13
Sumas parciales: [33, 29, 27, 21, 13]
pool-1-thread-1: suma de las sumas parciales = 123
Suma total: 123 (comprobación secuencial: 123)
```

> [!tip] Comprobación
> - **La suma total coincide siempre con la secuencial.** Ejemplo: 23 + 30 + 17 + 28 + 32 = 130.
> - **La línea «Sumas parciales» sale siempre después de las 5 filas**: el hilo principal no sigue hasta tener todos los resultados (con `get()` en la versión `submit`, dentro de `invokeAll()` en la otra).
> - **«Suma total» sale la última**: se imprime después de `shutdown()` y `awaitTermination()`.

---

## Ejercicio 8.3 · Buscar un número en una matriz con invokeAny

> [!question] Enunciado (Tarea 2026/11/13 «InvokeAny», copiado de Classroom)
> 1. Lee los apartados 8.11-8.13 (ambos inclusive).
> 2. Visualiza los vídeos del 79 al 81 (ambos inclusive) de la lista de vídeos del Tema 8.
> 3. Realiza una aplicación que muestre alguna posición en la que se encuentre un determinado número (aleatorio, del 1 al 20) en una matriz 5x5 de números aleatorios (del 1 al 10), pero de una forma concurrente.
> Para ello se usará un ejecutor con un número de hilos fijo igual al número de núcleos de procesamiento disponibles.
> El hilo principal enviará al ejecutor 5 tareas Callable, una por cada fila de la matriz, cuyo objetivo será buscar la columna en la que se encuentra en la fila correspondiente el valor buscado. En cuanto encuentre el valor, debe retornar un objeto con la fila y la columna en la que lo ha encontrado.
> El hilo principal sólo está interesado en la posición que se encuentre antes. Una vez haya sido encontrada se debe mostrar por pantalla la posición de la matriz en la que se encuentra, y finalizar el ejecutor. Si no se encuentra en toda la matriz, el hilo principal debe mostrar un mensaje informativo.
> Para poder comprobar el resultado, el hilo principal deberá mostrar por pantalla la matriz generada aleatoriamente, así como el número a buscar, que también fue generado aleatoriamente.
> Para que la ejecución no sea tan rápida, entre comprobar un valor en la fila y el siguiente, el hilo correspondiente deberá esperar un valor aleatorio entre 0,5 y 1 segundo.

> [!info] Proyecto
> **Proyecto IntelliJ:** `Tema8_Ejercicio3` (entrega: `Tema8_Ejercicio3 - DanielMadridMerida.zip`)
> **Ruta fuente:** `/home/dublem/Documentos/Programas_clase/procesos/Tema8_Ejercicio3/src/`
> **Apuntes:** [[08 - Executor framework#8.11 invokeAny()|8.11 invokeAny()]] y su [[08 - Executor framework#Proyecto InvokeAny|Proyecto InvokeAny]]. Los apartados 8.12 (`ThreadFactory`) y 8.13 (`RejectedExecutionHandler`) entran en la lectura, pero el enunciado no los usa.

### Punto de partida: el Proyecto InvokeAny

- **Es el mismo esquema que la autenticación del profesor.** Allí dos tareas (base de datos local y remota) intentan autenticar al usuario; en cuanto **una** lo consigue, la otra deja de interesar y se cancela. Si **ninguna** lo consigue, `invokeAny()` lanza `ExecutionException` y se muestra *"User not authenticated"*. Aquí son 5 tareas (una por fila) intentando encontrar el número.
- **La clave: una tarea "fracasa" lanzando una excepción.** `invokeAny()` devuelve el resultado de la primera tarea que *"finalice exitosamente (es decir, que retorne un valor sin lanzar una excepción)"* ([[08 - Executor framework#8.11 invokeAny()|8.11]]). Si una fila sin el número devolviera algo (por ejemplo `null`), `invokeAny()` lo tomaría como un éxito y nos lo daría como respuesta. Por eso `RowSearcher` **lanza `ValueNotFoundException`** cuando la fila no contiene el número.
- **"No está en la matriz" = han fallado las 5 tareas.** En ese caso, `invokeAny()` lanza `ExecutionException`. El `main` la captura y muestra el mensaje informativo, igual que el `catch (ExecutionException e)` del profesor.
- **`invokeAny()` no devuelve un `Future`**, sino directamente el valor: aquí, un `Position`.
- **La matriz es la del [[#Ejercicio 8.2 · Suma de una matriz con Callable: submit e invokeAll|8.2]]** (valores del 1 al 10). El número a buscar va del 1 al 20, así que más o menos la mitad de las veces no estará.

> [!example] Analogía
> Has perdido las llaves y 5 amigos buscan cada uno en una habitación (una fila).
> - El primero que las encuentra grita «¡aquí!» (retorna `Position`) y los demás **dejan de buscar** (`invokeAny()` cancela las otras tareas).
> - Un amigo que termina su habitación sin encontrarlas no grita «¡aquí, no hay nada!», porque eso no es una respuesta. Dice «no están» (lanza la excepción) y deja de contar.
> - Si los 5 dicen «no están», las llaves no están en casa (`ExecutionException`).

### Clases y métodos introducidos

| Elemento | Para qué se usa aquí | Apuntes |
|---|---|---|
| `executor.invokeAny(tasks)` | Envía las 5 búsquedas y devuelve la **primera** posición encontrada | [[08 - Executor framework#8.11 invokeAny()\|8.11]] |
| Cancelación automática | Al llegar el primer resultado, `invokeAny()` interrumpe las tareas que siguen buscando | [[08 - Executor framework#8.11 invokeAny()\|8.11]] |
| `ExecutionException` en `invokeAny()` | Todas las tareas han lanzado una excepción: el número no está | [[08 - Executor framework#8.11 invokeAny()\|8.11]] |
| `class ValueNotFoundException extends Exception` | Excepción propia para decir «no está en esta fila» | [[Programación basica/Tema 6/Excepciones#9. Throw\|Excepciones → 9. Throw]] |
| `Callable<Position>` + `call() throws ...` | `call()` sí puede lanzar excepciones comprobadas (`run()` no) | [[08 - Executor framework#8.7 Callable\|8.7]] |
| `record Position(int row, int column)` | El "objeto con la fila y la columna" que pide el enunciado | [[08 - Executor framework#Novedades de Java 19 en la interfaz Future\|8.8 → record TaskResult]] |
| `ThreadLocalRandom.current().nextInt(500, 1001)` | Pausa aleatoria de 0,5 a 1 s entre valor y valor | [[03 - Gestión de hilos#3.6 Dormir un hilo\|3.6]] |

### Código fuente (`Tema8_Ejercicio3/src/Position.java`)

```java
// Posición de la matriz en la que se ha encontrado el valor (lo que retorna cada tarea)
public record Position(int row, int column) {
}
```

### Código fuente (`Tema8_Ejercicio3/src/ValueNotFoundException.java`)

```java
// La lanza una tarea cuando el valor no está en su fila.
// Para invokeAny() una tarea que lanza una excepción no ha tenido éxito y se descarta
public class ValueNotFoundException extends Exception {

    public ValueNotFoundException(String message) {
        super(message);
    }

}
```

### Código fuente (`Tema8_Ejercicio3/src/RowSearcher.java`)

```java
import java.util.concurrent.Callable;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;

// Tarea que busca un valor en una fila: retorna su posición en cuanto lo encuentra
// o lanza ValueNotFoundException si la fila no lo contiene
public class RowSearcher implements Callable<Position> {

    private static final int MIN_PAUSE_MILLIS = 500;
    private static final int MAX_PAUSE_MILLIS = 1000;

    private final int rowIndex;
    private final int[] row;
    private final int target;

    public RowSearcher(int rowIndex, int[] row, int target) {
        this.rowIndex = rowIndex;
        this.row = row;
        this.target = target;
    }

    @Override
    public Position call() throws ValueNotFoundException, InterruptedException {
        String threadName = Thread.currentThread().getName();
        try {
            for (int column = 0; column < row.length; column++) {
                System.out.printf("%s: fila %d, columna %d -> %d\n", threadName, rowIndex, column, row[column]);
                if (row[column] == target) {
                    return new Position(rowIndex, column); // encontrado: no se sigue buscando
                }
                // Entre comprobar un valor y el siguiente, entre 0,5 y 1 segundo
                if (column < row.length - 1) {
                    TimeUnit.MILLISECONDS.sleep(ThreadLocalRandom.current().nextInt(MIN_PAUSE_MILLIS, MAX_PAUSE_MILLIS + 1));
                }
            }
        } catch (InterruptedException e) {
            // invokeAny() interrumpe las tareas que siguen en marcha cuando otra ya ha encontrado el valor
            System.out.printf("%s: fila %d cancelada\n", threadName, rowIndex);
            throw e;
        }
        throw new ValueNotFoundException("El " + target + " no está en la fila " + rowIndex);
    }

}
```

### Código fuente (`Tema8_Ejercicio3/src/MatrixSearcher.java`)

```java
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

// Busca un valor en la matriz de forma concurrente: una tarea por fila y nos quedamos con la primera que lo encuentre
public class MatrixSearcher {

    private final Matrix matrix;
    private final ExecutorService executor;

    public MatrixSearcher(Matrix matrix) {
        this.matrix = matrix;
        int processors = Runtime.getRuntime().availableProcessors();
        System.out.printf("Ejecutor con %d hilos (uno por núcleo)\n", processors);
        this.executor = Executors.newFixedThreadPool(processors);
    }

    // Retorna la primera posición encontrada.
    // Lanza ExecutionException si todas las tareas fallan, es decir, si el valor no está en ninguna fila
    public Position search(int target) throws InterruptedException, ExecutionException {
        List<RowSearcher> tasks = new ArrayList<>();
        for (int i = 0; i < matrix.getSize(); i++) {
            tasks.add(new RowSearcher(i, matrix.getRow(i), target));
        }
        // Bloquea hasta que una tarea retorna sin excepción (y cancela las demás) o hasta que fallan todas
        return executor.invokeAny(tasks);
    }

    // Termina el ejecutor y espera a que acabe
    public void shutdown() throws InterruptedException {
        executor.shutdown();
        executor.awaitTermination(1, TimeUnit.DAYS);
    }

}
```

### Código fuente (`Tema8_Ejercicio3/src/Main.java`)

```java
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ThreadLocalRandom;

public class Main {

    private static final int SIZE = 5;
    private static final int MAX_TARGET = 20;

    public static void main(String[] args) throws InterruptedException {
        Matrix matrix = new Matrix(SIZE);
        int target = ThreadLocalRandom.current().nextInt(1, MAX_TARGET + 1); // del 1 al 20
        // Se muestran la matriz y el número para poder comprobar el resultado
        matrix.show();
        System.out.printf("Número a buscar: %d\n", target);

        MatrixSearcher searcher = new MatrixSearcher(matrix);
        try {
            Position position = searcher.search(target);
            System.out.printf("El %d está en la fila %d, columna %d\n", target, position.row(), position.column());
        } catch (ExecutionException e) {
            // Todas las tareas han lanzado ValueNotFoundException
            System.out.printf("El %d no está en la matriz\n", target);
        } finally {
            searcher.shutdown();
        }
    }

}
```

`Matrix.java` es la del ejercicio 8.2 sin el método `sum()`, que aquí no hace falta.

### Explicación paso a paso

**`Position`, el resultado**

1. **Un `record` es una clase pensada solo para guardar datos.** `record Position(int row, int column)` crea sola los atributos `final`, el constructor y los *getters* `row()` y `column()`; también `toString()`, `equals()` y `hashCode()`. Es lo mismo que el `record TaskResult` que usa el profesor en el apartado 8.8.
2. Es el *"objeto con la fila y la columna"* que pide el enunciado y lo que devuelve `invokeAny()`.

**`ValueNotFoundException`**

1. **Extiende de `Exception`**, así que es una excepción **comprobada**: quien llame a `call()` tiene que tratarla o declararla.
2. **No se captura en ningún sitio a mano.** El ejecutor la guarda como fallo de esa tarea. Si fallan las 5, `invokeAny()` lanza `ExecutionException`, y dentro va la última `ValueNotFoundException` (se puede ver con `e.getCause()`).

**`RowSearcher`, la búsqueda en una fila**

1. **Recorre la fila columna a columna** y muestra qué valor comprueba, para que en la salida se vea que las 5 filas se buscan a la vez.
2. **Si encuentra el número, `return new Position(...)` al momento**: no sigue mirando el resto de la fila (*"en cuanto encuentre el valor, debe retornar"*).
3. **Entre un valor y el siguiente duerme de 500 a 1000 ms.** `nextInt(500, 1001)`, porque el límite no se incluye. Después del último valor no espera: ya no hay "siguiente".
4. **Si termina la fila sin encontrarlo, lanza `ValueNotFoundException`.** Es lo que hace que `invokeAny()` no la cuente como respuesta.
5. **`catch (InterruptedException e)`: la cancelación.** Cuando otra fila encuentra el número, `invokeAny()` cancela las tareas que siguen buscando *"marcando como interrumpidos los hilos"* ([[08 - Executor framework#8.11 invokeAny()|8.11]]). El `sleep()` despierta con `InterruptedException`. La tarea muestra «fila N cancelada» y vuelve a lanzar la excepción (`throw e`), porque esa tarea ya no tiene nada que devolver.
6. **`call() throws ValueNotFoundException, InterruptedException`**: se pueden declarar porque `call()` de `Callable` declara `throws Exception` ([[08 - Executor framework#8.7 Callable|8.7]]). Con un `Runnable` no se podría.

**`MatrixSearcher`**

1. **El constructor crea el `FixedThreadPool` con un hilo por núcleo**, como en el 8.2.
2. **`search(target)` mete las 5 tareas en una lista y llama a `invokeAny(tasks)`.** El hilo principal **se bloquea** ahí hasta que pasa una de dos cosas: que una tarea retorne una posición (la devuelve y cancela las demás) o que fallen todas (lanza `ExecutionException`).
3. **`shutdown()`** termina el ejecutor y espera con `awaitTermination()`.

**`Main`**

1. **Muestra la matriz y el número a buscar** antes de empezar, para poder comprobar el resultado. El número va del 1 al 20: `nextInt(1, 21)`.
2. **`try`**: si `search()` devuelve una posición, se muestra.
3. **`catch (ExecutionException e)`**: el número no está en ninguna fila → mensaje informativo.
4. **`finally`**: termina el ejecutor en los dos casos (*"y finalizar el ejecutor"*).

> [!tip] ¿Y si el número está en dos filas?
> En la primera ejecución del ejemplo, el 8 está en la columna 0 de la fila 2 **y** de la fila 3, y las dos tareas lo encuentran casi a la vez. `invokeAny()` devuelve **solo una** (la fila 3, la que terminó antes) y no la otra. Por eso el enunciado dice *"alguna posición"*: el resultado puede cambiar de una ejecución a otra. La fila 2 no sale como «cancelada» porque ya había terminado con éxito; su resultado simplemente se ignora.

> [!warning] Errores típicos
> - **Devolver `null` (o una posición `-1, -1`) cuando la fila no tiene el número**: para `invokeAny()` eso es un éxito. Si esa fila termina antes que la que sí lo encuentra, el programa diría que lo ha encontrado en una posición que no existe.
> - **Usar `invokeAll()`**: esperaría a que terminaran las 5 filas aunque la primera ya lo hubiera encontrado.
> - **Tragarse la `InterruptedException`** con un `catch` vacío y seguir buscando: la tarea cancelada seguiría recorriendo la fila hasta el final.
> - **No hacer `shutdown()` cuando no se encuentra**: el `finally` es lo que garantiza que el programa termina en los dos casos.

### Compilación y ejecución

Desde IntelliJ: abrir la carpeta `Tema8_Ejercicio3` y ejecutar `Main`. Desde terminal:

```bash
cd src
javac *.java
java Main
```

#### Ejemplo

Salidas reales. Como la matriz y el número son aleatorios, ejecútalo varias veces para ver los tres casos.

**Encontrado a mitad de fila**: el 2 está en la fila 4, columna 3. En cuanto aparece, las otras cuatro búsquedas se cancelan.

```text
  5  8  5  8  9
  4  3  5  1  9
  3  4  9  7  8
  6  6  5  1  6
  3  8  5  2  4
Número a buscar: 2
Ejecutor con 16 hilos (uno por núcleo)
pool-1-thread-2: fila 1, columna 0 -> 4
pool-1-thread-4: fila 3, columna 0 -> 6
pool-1-thread-3: fila 2, columna 0 -> 3
pool-1-thread-1: fila 0, columna 0 -> 5
pool-1-thread-5: fila 4, columna 0 -> 3
pool-1-thread-5: fila 4, columna 1 -> 8
pool-1-thread-1: fila 0, columna 1 -> 8
pool-1-thread-2: fila 1, columna 1 -> 3
pool-1-thread-3: fila 2, columna 1 -> 4
pool-1-thread-4: fila 3, columna 1 -> 6
pool-1-thread-1: fila 0, columna 2 -> 5
pool-1-thread-5: fila 4, columna 2 -> 5
pool-1-thread-3: fila 2, columna 2 -> 9
pool-1-thread-2: fila 1, columna 2 -> 5
pool-1-thread-4: fila 3, columna 2 -> 5
pool-1-thread-3: fila 2, columna 3 -> 7
pool-1-thread-1: fila 0, columna 3 -> 8
pool-1-thread-5: fila 4, columna 3 -> 2
El 2 está en la fila 4, columna 3
pool-1-thread-3: fila 2 cancelada
pool-1-thread-2: fila 1 cancelada
pool-1-thread-1: fila 0 cancelada
pool-1-thread-4: fila 3 cancelada
```

**En dos filas a la vez**: el 8 está en la columna 0 de las filas 2 y 3, y solo se muestra una.

```text
  6  5  9  4  5
  3  8  6  5  4
  8  4  1  7  1
  8  7  3  6  7
 10 10  8  2  9
Número a buscar: 8
Ejecutor con 16 hilos (uno por núcleo)
pool-1-thread-4: fila 3, columna 0 -> 8
pool-1-thread-1: fila 0, columna 0 -> 6
pool-1-thread-2: fila 1, columna 0 -> 3
pool-1-thread-3: fila 2, columna 0 -> 8
pool-1-thread-5: fila 4, columna 0 -> 10
El 8 está en la fila 3, columna 0
pool-1-thread-1: fila 0 cancelada
pool-1-thread-2: fila 1 cancelada
pool-1-thread-5: fila 4 cancelada
```

**No está**: el 18 no puede estar (los valores van del 1 al 10). Se recorren las 25 celdas y fallan las 5 tareas.

```text
  9  9  2  3  2
  3  1  6  8  5
  8  8  8  5  2
  9  8  9  9  5
  2  9  6  8  6
Número a buscar: 18
Ejecutor con 16 hilos (uno por núcleo)
pool-1-thread-3: fila 2, columna 0 -> 8
pool-1-thread-1: fila 0, columna 0 -> 9
...
pool-1-thread-5: fila 4, columna 4 -> 6
pool-1-thread-1: fila 0, columna 4 -> 2
El 18 no está en la matriz
```

> [!tip] Comprobación
> - **La posición mostrada tiene de verdad el número**: fila 4, columna 3 de la primera matriz → `2` ✅.
> - **Después del resultado no se comprueba ninguna celda más**, solo salen las líneas «cancelada».
> - **Sin el número, salen las 25 comprobaciones** (5 filas × 5 columnas) y luego el mensaje informativo.
> - **Las pausas se notan**: cada fila tarda entre 2 y 4 s en recorrerse entera (4 pausas de 0,5 a 1 s).

---

## Esquema resumen de conceptos clave

| Concepto | Sintaxis | Comportamiento |
|---|---|---|
| Enviar una tarea | `executor.execute(new PowerTable(i))` | Sustituye a `new Thread(...).start()`; no bloquea (8.1) |
| Pool sin límite | `Executors.newCachedThreadPool()` | Crea un hilo por tarea si no hay ninguno libre (8.1) |
| Pool de tamaño fijo | `Executors.newFixedThreadPool(processors)` | Como mucho `processors` hilos; el resto de tareas, a la cola (8.1) |
| Procesadores | `Runtime.getRuntime().availableProcessors()` | Núcleos disponibles para la JVM (8.1) |
| Cast | `(ThreadPoolExecutor) Executors.newCachedThreadPool()` | Para usar los métodos de información del pool (8.1) |
| Cierre ordenado | `executor.shutdown()` | No admite tareas nuevas y termina las enviadas (8.1) |
| Esperar al ejecutor | `executor.awaitTermination(1, TimeUnit.DAYS)` | El `join()` del ejecutor (8.1) |
| Máximo de hilos | `executor.getLargestPoolSize()` | Máximo histórico; `getPoolSize()` al final daría 0 (8.1) |
| Instante | `DateTimeFormatter.ofPattern("mm:ss:SSS")` | Minutos, segundos y milisegundos (8.1) |
| Tarea con resultado | `class RowAdder implements Callable<Integer>` | `call()` retorna el valor; con genéricos, `Integer` y no `int` (8.2) |
| Enviar y recibir resguardo | `Future<Integer> f = executor.submit(callable)` | Vuelve al momento; el resultado llega después (8.2) |
| Recoger el resultado | `f.get()` | Bloquea hasta que la tarea termina; `ExecutionException` si falló (8.2) |
| Enviar una lista entera | `executor.invokeAll(tasks)` | Bloquea hasta que acaban todas; `Future` en el orden de las tareas (8.2) |
| Dos fases | sumas parciales → `submit(new TotalAdder(partialSums))` | La segunda tarea solo se lanza con todos los resultados de la primera (8.2) |
| Terminar siempre | `try { ... } finally { shutdown(); }` | El ejecutor se cierra aunque falle una tarea (8.2) |
| Primer resultado válido | `Position p = executor.invokeAny(tasks)` | Devuelve el valor (no un `Future`) de la primera tarea que acaba bien y cancela las demás (8.3) |
| Tarea que fracasa | `throw new ValueNotFoundException(...)` en `call()` | `invokeAny()` la descarta; devolver `null` contaría como éxito (8.3) |
| Ninguna tiene éxito | `catch (ExecutionException e)` | Han fallado todas las tareas: el número no está (8.3) |
| Cancelación | `catch (InterruptedException e)` en la tarea | Las tareas que siguen en marcha se interrumpen cuando otra gana (8.3) |
| Objeto de datos | `record Position(int row, int column)` | Atributos, constructor y *getters* `row()`/`column()` generados solos (8.3) |

## Relaciones

- [[08 - Executor framework#8.2 Executor]]: `execute()`, que envía las tablas.
- [[08 - Executor framework#8.3 ThreadPoolExecutor]]: el cast y `getLargestPoolSize()`.
- [[08 - Executor framework#8.4 Terminación de un ejecutor]]: `shutdown()` + `awaitTermination()`.
- [[08 - Executor framework#8.5 CachedThreadPool]] y [[08 - Executor framework#8.6 FixedThreadPool]]: las dos versiones del ejercicio.
- [[3.E - Ejercicios del Tema 3#Ejercicio 3.2 · Tablas de potencias con Runnable, nombres y prioridades]]: la misma tarea con hilos gestionados a mano.
- [[03 - Gestión de hilos#3.6 Dormir un hilo]]: la pausa de 0,2 s con `sleep()`.
- [[08 - Executor framework#8.7 Callable]] y [[08 - Executor framework#8.8 Future]]: `call()`, `get()` y `ExecutionException` (8.2).
- [[08 - Executor framework#8.9 Métodos de envío de tareas en la interfaz ExecutorService]] y [[08 - Executor framework#8.10 invokeAll()]]: las dos versiones del 8.2.
- [[3.E - Ejercicios del Tema 3#Ejercicio 3.4 · Suma de una matriz con un hilo por fila]]: la misma suma con hilos y `join()`.
- [[08 - Executor framework#8.11 invokeAny()]] y su [[08 - Executor framework#Proyecto InvokeAny|Proyecto InvokeAny]]: el modelo del 8.3.
- [[Programación basica/Tema 6/Excepciones#9. Throw|Excepciones → 9. Throw]] y [[Programación basica/Tema 6/Excepciones#6. Tipos de excepciones|Excepciones → 6. Tipos de excepciones]]: lanzar la `ValueNotFoundException` del 8.3 y por qué es comprobada.

## Para repasar

- [ ] (8.1) ¿Qué cambia en `PowerTable` respecto al 3.2? ¿Y en el `main`?
- [ ] (8.1) ¿Por qué los hilos se llaman `pool-1-thread-N`? ¿Cómo podrías cambiarles el nombre?
- [ ] (8.1) ¿Por qué hace falta el cast a `ThreadPoolExecutor`?
- [ ] (8.1) ¿Qué pasa si quitas `shutdown()`? ¿Y si lo pones después de `awaitTermination()`?
- [ ] (8.1) ¿Por qué se muestra `getLargestPoolSize()` y no `getPoolSize()`?
- [ ] (8.1) ¿Por qué el CachedThreadPool usa 10 hilos? ¿Usaría menos si cada tabla tardara muy poco?
- [ ] (8.1) Con 4 procesadores, ¿cuánto tarda el FixedThreadPool y por qué?
- [ ] (8.1) ¿Por qué con 16 procesadores el FixedThreadPool también da 10?
- [ ] (8.2) ¿Qué ventaja tiene que `RowAdder` sea `Callable` en vez de `Runnable` como en el 3.4?
- [ ] (8.2) ¿Por qué se escribe `Callable<Integer>` y no `Callable<int>`?
- [ ] (8.2) Con `submit()`, ¿cuándo bloquea `get()`? ¿Y con `invokeAll()`?
- [ ] (8.2) ¿Por qué las sumas parciales salen en orden de filas aunque las tareas terminen desordenadas?
- [ ] (8.2) ¿Qué pasaría si llamaras a `get()` dentro del mismo `for` que hace los `submit()`?
- [ ] (8.2) ¿Por qué `shutdown()` va en un `finally`? ¿Por qué `total` se declara antes del `try`?
- [ ] (8.2) ¿Por qué la suma final la hace un sexto hilo, si había 5 libres?
- [ ] (8.3) ¿Por qué `RowSearcher` lanza una excepción en vez de devolver `null` cuando no encuentra el número?
- [ ] (8.3) ¿Qué devuelve `invokeAny()`? ¿En qué se diferencia de `invokeAll()`?
- [ ] (8.3) ¿Cuándo lanza `invokeAny()` una `ExecutionException`? ¿Qué hay dentro (`getCause()`)?
- [ ] (8.3) ¿Cómo se entera una tarea de que la han cancelado? ¿Por qué vuelve a lanzar la `InterruptedException`?
- [ ] (8.3) Si el número está en dos filas, ¿cuál se muestra? ¿Por qué el enunciado dice «alguna posición»?
- [ ] (8.3) ¿Qué genera Java solo al escribir `record Position(int row, int column)`?
