---
asignatura: PSyP
tema: 8
tipo: tema
estado: completo
fecha: 2026-11-22
tags:
  - DAM/tema
  - DAM/psyp/executors
  - DAM/psyp/threadpoolexecutor
  - DAM/psyp/thread-pool
  - DAM/psyp/callable
  - DAM/psyp/future
  - DAM/psyp/scheduled-executor
  - DAM/psyp/executorcompletionservice
---

# 8 · Executor framework

> [!info] Asignatura
> [[DAM/Programacion_de_Servicios_y_Procesos/Indice|Programación de Servicios y Procesos]] · Tema 8 · Executor framework (apuntes oficiales de Moodle, apartados 8.1–8.19)

> [!note] Cómo se ha pasado de Moodle
> - El código venía aplastado en una sola línea: se le han devuelto los saltos de línea y la sangría. Los `Main` de los proyectos se han comprobado con `javac` (sin errores de sintaxis).
> - De cada proyecto solo se copió la pestaña `Main`; las demás clases (`Server`, `Task`...) están en Moodle y en el enlace ▶ Replit.
> - Las imágenes siguen enlazadas a Moodle y solo se ven con la sesión iniciada.
> - En el 8.13 Moodle repetía dos veces el apartado «6.2 Implementación de Políticas Personalizadas» (la primera, un borrador sin formato): se ha dejado solo la versión buena.

## Índice del tema

- [[#8.1 Introducción al executor framework]] ✅
- [[#8.2 Executor]] ✅
- [[#8.3 ThreadPoolExecutor]] ✅
- [[#8.4 Terminación de un ejecutor]] ✅
- [[#8.5 CachedThreadPool]] ✅
- [[#8.6 FixedThreadPool]] ✅
- [[#8.7 Callable]] ✅
- [[#8.8 Future]] ✅
- [[#8.9 Métodos de envío de tareas en la interfaz ExecutorService]] ✅
- [[#8.10 invokeAll()]] ✅
- [[#8.11 invokeAny()]] ✅
- [[#8.12 ThreadFactory]] ✅
- [[#8.13 RejectedExecutionHandler]] ✅
- [[#8.14 ScheduledThreadPoolExecutor]] ✅
- [[#8.15 Planificación del inicio de ejecución de una tarea]] ✅
- [[#8.16 Ejecutar una tarea de manera periódica]] ✅
- [[#8.17 Cancelación de tareas y terminación del ScheduledThreadPoolExecutor]] ✅
- [[#8.18 FutureTask]] ✅
- [[#8.19 ExecutorCompletionService]] ✅

---

## 8.1 Introducción al executor framework
### Ejecutores

La gestión de la concurrencia en el ecosistema Java ha experimentado una transformación radical desde sus inicios, evolucionando desde la manipulación primitiva de hilos del sistema operativo hasta abstracciones de alto nivel diseñadas para la computación masivamente paralela y la eficiencia de recursos. En el desarrollo de software empresarial y sistemas de alta disponibilidad, la transición del manejo manual de la clase `java.lang.Thread` hacia el Executor Framework no representa meramente una mejora sintáctica, sino un cambio fundamental en la arquitectura de asignación de recursos computacionales.

En el modelo tradicional de concurrencia, anterior a Java 5, la práctica estándar para ejecutar una tarea asíncrona implicaba instanciar explícitamente un objeto `Thread`. Si bien este enfoque es válido para aplicaciones sencillas con un número limitado de tareas, cuando la aplicación necesita gestionar un gran volumen de tareas concurrentes, este método presenta varias desventajas que pueden afectar a la eficiencia, escalabilidad y mantenibilidad del código, dado que conlleva una penalización de rendimiento significativa debido a que los hilos en Java (hasta la llegada de Project Loom) son envoltorios delgados (_thin wrapper_) sobre los hilos del kernel del sistema operativo (_OS Threads_).

El costo de instanciar un hilo se desglosa en tres vectores principales:

1. **Asignación de memoria de pila (_stack memory_):** A diferencia de los objetos en el _heap_, cada hilo nativo requiere una región de memoria contigua para su pila de ejecución (_stack_), utilizada para almacenar variables locales y marcos de invocación de métodos (_call stack_). En una arquitectura JVM de 64 bits típica, el tamaño por defecto de la pila suele oscilar entre 512 KB y 1 MB. En un escenario de alta concurrencia donde se intentan generar 10,000 hilos simultáneamente, el consumo de memoria nativa ascendería a 10 GB, independientemente de la memoria _heap_ asignada a la aplicación. Esto conduce frecuentemente a errores de tipo `java.lang.OutOfMemoryError: unable to create new native thread`, que son distintos y más difíciles de manejar que los errores de _heap_ convencionales.
2. **Latencia de _system calls_:** La creación de un hilo no es una operación puramente en espacio de usuario. Requiere una llamada al sistema (_syscall_) para solicitar al kernel la creación de la estructura de datos del hilo (_thread control block_). Esta transición entre el espacio de usuario y el espacio del kernel es costosa en términos de ciclos de CPU. Para tareas de vida corta, como el procesamiento de una solicitud HTTP simple o un cálculo matemático rápido, el tiempo invertido en crear y destruir el hilo puede superar al tiempo de ejecución de la lógica de negocio, degradando el throughput (rendimiento) general del sistema.
3. **Sobrecarga del planificador (_context switching_):** El planificador del sistema operativo (_OS Scheduler_) es responsable de asignar tiempo de CPU a los hilos activos. A medida que aumenta el número de hilos, la frecuencia de los cambios de contexto se incrementa. Cada cambio de contexto implica guardar y restaurar registros del procesador, vaciar pipelines de ejecución y, lo más crítico, invalidar las cachés L1 y L2 del procesador. Cuando la proporción de hilos activos supera significativamente el número de núcleos físicos disponibles, el sistema entra en un estado de "thrashing" ("agitación" de hilos), donde la CPU gasta más tiempo gestionando los hilos que ejecutando trabajo útil.

Por tanto, la creación descontrolada de hilos puede llevar a un consumo excesivo de recursos del sistema (memoria, CPU, etc.), pudiendo incluso saturar el sistema y degradar el rendimiento general de la aplicación y del propio sistema operativo. Es necesario un mecanismo para limitar y gestionar eficientemente el número de hilos concurrentes.

Además, desde el punto de vista del desarrollador, la gestión manual de hilos puede resultar tediosa y propensa a errores, especialmente en aplicaciones complejas que requieren la ejecución de múltiples tareas concurrentes. El desarrollador debe implementar toda la lógica relacionada con la gestión del ciclo de vida de los objetos `Thread` (creación, inicio, terminación, gestión de excepciones, obtención de resultados, etc.).

Para resolver estos problemas de forma eficiente y estandarizada, Java 5 introdujo el _Executor framework_ (entorno de trabajo de ejecución) en su API de concurrencia. Este framework proporciona un mecanismo robusto y flexible para la gestión de la ejecución de tareas concurrentes, basado en las interfaces `Executor` (ejecutor), su subinterfaz `ExecutorService` (servicio de ejecución) y la clase `ThreadPoolExecutor` (ejecutor mediante grupos de hilos), que implementa ambas interfaces.

El _Executor framework_ se basa en el principio de separar la definición de las tareas (qué hacer) de su ejecución (cómo y cuándo hacerlo), aplicando el patrón de diseño conocido como _Command_. Esta separación de responsabilidades permite tratar las tareas como unidades lógicas de trabajo, mientras que el _Executor_ gestiona los recursos físicos necesarios para ejecutarlas. El desarrollador solo necesita implementar las tareas como objetos `Runnable` o `Callable` (que veremos más adelante) y enviárselas al ejecutor. El _Executor_ se encarga de toda la gestión de la ejecución de las tareas, incluyendo la creación y gestión de hilos, la planificación de la ejecución, la gestión de la cola de tareas y la reutilización de hilos.

El _Executor_ gestiona internamente un grupo de hilos (_thread pool_) en el que va ejecutando las tareas que se le envían, siguiendo el patrón de diseño conocido como _object pool_. Dependiendo del tipo de ejecutor del que se trate, en algunos casos es posible aumentar o decrementar el número de hilos del _thread pool_ atendiendo a las necesidades.

El objetivo principal del uso de un _thread pool_ (grupo de hilos) es la reutilización de hilos. En lugar de crear un nuevo hilo para cada tarea, el _thread pool_ mantiene un conjunto de hilos trabajadores (_worker threads_) pre-creados y listos para ejecutar tareas. Cuando se envía una nueva tarea al executor, no se crea un nuevo hilo, sino que se asigna una tarea a un hilo libre del thread pool. Una vez que un hilo termina de ejecutar una tarea, no se destruye, sino que vuelve al thread pool y queda disponible para ejecutar nuevas tareas.

Al mantener un conjunto de hilos "trabajadores" (_worker threads_) vivos y reutilizables, el framework amortiza el costo de creación del hilo a lo largo de múltiples tareas. Esto elimina la latencia de creación para cada solicitud subsiguiente y estabiliza el consumo de memoria, ya que el número de pilas de hilos se mantiene acotado dentro de límites configurables.

Para gestionar las tareas pendientes de ejecución, el executor utiliza una cola de tareas (`BlockingQueue`). Cuando se envía una tarea al executor, se encola en esta cola (_offer_). Cada hilo del _thread pool_ ejecuta un bucle continuo en el que intenta obtener (_take_) la siguiente tarea de la cola. Si la cola no está vacía, el hilo obtiene una tarea, la ejecuta (_run_) y vuelve a intentar obtener la siguiente tarea de la cola. Si la cola está vacía, el hilo se bloquea y espera a que haya nuevas tareas disponibles en la cola (normalmente, con un tiempo máximo de espera). Si transcurre el tiempo máximo de espera sin que haya nuevas tareas, el hilo puede ser finalizado (dependiendo del tipo de executor), reduciendo el tamaño del thread pool.

![ThreadPoolExecutor](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/242057/mod_resource/content/10/files/threadpool.png)
*Figura: ThreadPoolExecutor* (imagen alojada en Moodle: hace falta tener la sesión iniciada para verla)

El _Executor framework_ de Java se diseñó precisamente para superar las desventajas de la creación manual de hilos y proporcionar una forma más eficiente, robusta y flexible de gestionar la concurrencia en aplicaciones Java. Sus principales ventajas son:

- **Simplificación de la gestión de hilos**: El framework abstrae al desarrollador de la complejidad de la gestión manual de hilos. El desarrollador se centra en la definición de las tareas, mientras que el framework se encarga de toda la gestión de la ejecución.
- **Mejora del rendimiento y la eficiencia**: La reutilización de hilos mediante _thread pools_ reduce la sobrecarga de la creación y destrucción de hilos, mejorando el rendimiento y la eficiencia, especialmente en aplicaciones con un gran número de tareas.
- **Control y gestión de recursos**: El framework permite controlar y limitar el número de hilos concurrentes mediante la configuración del _thread pool_, evitando la saturación del sistema y optimizando el uso de recursos.
- **Mayor escalabilidad y robustez**: El framework facilita la creación de aplicaciones concurrentes más escalables y robustas, capaces de gestionar un mayor volumen de trabajo y adaptarse a diferentes cargas de trabajo.
- **Mayor mantenibilidad y legibilidad del código**: Al separar la definición de las tareas de su ejecución, el código se vuelve más modular, legible y fácil de mantener.

Java proporciona diferentes tipos de _executors_ predefinidos en el paquete `java.util.concurrent.Executors`, cada uno con características y comportamientos específicos en cuanto a la gestión del _thread pool_, la cola de tareas y la creación y destrucción de hilos. En las siguientes secciones, exploraremos en detalle algunos de los tipos de executors más comunes y útiles, como `ThreadPoolExecutor` (la clase base para la configuración avanzada de thread pools), `FixedThreadPool` (con un número fijo de hilos), `CachedThreadPool` (con hilos reutilizables y creación dinámica), `ScheduledThreadPool` (para la ejecución programada de tareas), entre otros. Comprender las diferencias entre estos tipos de _executors_ es fundamental para elegir el más adecuado para cada tipo de aplicación y escenario de concurrencia.

---

## 8.2 Executor
### La interfaz Executor

Como se mencionó en la introducción, el Executor framework de Java se basa en la interfaz `Executor`. La interfaz `Executor` es una interfaz funcional que, de forma directa o indirecta, es implementada por todos los tipos de ejecutores que exploraremos en este capítulo. Su objetivo principal es definir un contrato común para la ejecución de tareas. La interfaz Executor define un único método, `execute(Runnable command)`, que se utiliza para enviar una tarea al ejecutor en forma de un objeto `Runnable` para que sea ejecutada por alguno de los hilos gestionados por el ejecutor. La llamada al método execute() no retorna ningún valor.

**Definición de la interfaz Executor**

```java
public interface Executor {
    void execute(Runnable command);
}
```

El método lanzará la excepción `NullPointerException` si le pasamos `null` como _runnable_, o `RejectedExecutionException` si la tarea no pudo ser aceptada para su ejecución, por ejemplo porque el ejecutor ya ha sido terminado, como estudiaremos más adelante.

Aunque la interfaz `Executor` proporciona un mecanismo fundamental para la ejecución de tareas, la interfaz `Executor` por sí sola presenta importantes limitaciones que restringen su utilidad en aplicaciones concurrentes más complejas. Estas limitaciones se derivan de su simplicidad y de su diseño como interfaz básica para la ejecución asíncrona de tareas. Las principales limitaciones de la interfaz `Executor` son:

- Solo admite el envío de tareas en forma de objetos `Runnable`. Dado que el método `run()` de la interfaz `Runnable` no retorna ningún valor, resulta complicado obtener un resultado o valor de retorno de la ejecución de la tarea. Esto limita la capacidad de realizar tareas que necesiten devolver un resultado al hilo que las envió.
- No proporciona ninguna forma directa de realizar un seguimiento del progreso de la ejecución de las tareas `Runnable` enviadas. No es posible cancelar una tarea en ejecución, determinar cuándo ha finalizado su ejecución, o obtener información sobre su estado (en ejecución, finalizada, cancelada, etc.).
- No ofrece un método directo para ejecutar una colección de tareas de forma conjunta (por ejemplo, ejecutar una lista de `Runnable` y esperar a que todas finalicen). Es necesario implementar la lógica para gestionar colecciones de tareas manualmente.
- No proporciona un método directo para terminar o detener el executor y sus hilos de forma controlada, liberando los recursos asociados al executor y a los hilos del _thread pool_. Una vez que se crea un executor basado en la interfaz `Executor`, no hay una forma estándar de detenerlo y liberar sus recursos.

Afortunadamente, estas limitaciones de la interfaz `Executor` son solventadas por la interfaz `ExecutorService`, que extiende la interfaz `Executor` y añade una serie de métodos y funcionalidades adicionales para la gestión más completa y flexible de la ejecución de tareas concurrentes. En las siguientes secciones, exploraremos en detalle la interfaz `ExecutorService` y sus métodos, y veremos cómo supera las limitaciones de `Executor` y proporciona un framework mucho más potente y útil para la programación concurrente en Java.

---

## 8.3 ThreadPoolExecutor
### Creación de un ThreadPoolExecutor

Para comenzar a utilizar el _Executor framework_, el primer paso es crear un objeto ejecutor. En Java, todas las clases que representan diferentes tipos de ejecutores descienden de la clase abstracta `AbstractExecutorService`, que a su vez implementa la interfaz `ExecutorService` (y, por lo tanto, también la interfaz `Executor`). Esto asegura que todos los ejecutores compartan una base común y cumplan con el contrato definido por estas interfaces.

Aunque Java proporciona varias clases que implementan diferentes tipos de ejecutores (que veremos más adelante), comenzaremos nuestro estudio con la clase `ThreadPoolExecutor`. `ThreadPoolExecutor` es la clase más fundamental y versátil para la creación de ejecutores en Java. Ofrece la mayor flexibilidad y control sobre la configuración del _thread pool_ y el comportamiento del ejecutor, permitiendo ajustar con precisión sus parámetros para adaptarlo a las necesidades específicas de cada aplicación.

Internamente, un objeto `ThreadPoolExecutor` se configura y personaliza mediante un conjunto de parámetros que definen el comportamiento del _thread pool_ y la gestión de las tareas. Comprender el significado y la función de cada uno de estos parámetros es crucial para configurar un `ThreadPoolExecutor` de forma adecuada y eficiente para cada tipo de aplicación y carga de trabajo. Los parámetros de configuración principales de `ThreadPoolExecutor` son:

- **_corePoolSize_**: Número de hilos centrales o mínimos en el _thread pool_. Este parámetro define el número de hilos que se mantienen vivos en el _thread pool_ de forma permanente, incluso si están inactivos y no están ejecutando ninguna tarea. El _thread pool_ siempre tendrá al menos este número de hilos, y nunca se reducirá por debajo de este tamaño, a menos que se termine explícitamente el executor.

- **_maximumPoolSize_**: Número máximo de hilos que puede haber en el _thread pool_. Este parámetro define el límite superior en el número de hilos que el _thread pool_ puede crear. El _thread pool_ puede crecer hasta este tamaño máximo si es necesario para gestionar la carga de trabajo, pero nunca superará este límite.

- **_keepAliveTime_**: Tiempo máximo de inactividad que un hilo excedente (por encima de _corePoolSize_) esperará por una nueva tarea antes de finalizar. Este parámetro, junto con _keepAliveTimeUnit_, define el tiempo máximo que un hilo inactivo (que no está ejecutando ninguna tarea) puede permanecer vivo en el _thread pool_ siempre y cuando el número actual de hilos sea mayor que _corePoolSize_. Si un hilo excedente permanece inactivo durante este tiempo, el _thread pool_ lo finalizará, reduciendo el tamaño del _thread pool_. Esto permite que el pool se adapte elásticamente: crece durante picos de demanda (hasta `maximumPoolSize`) y se contrae cuando la carga disminuye, liberando recursos del sistema operativo.

- **_keepAliveTimeUnit_**: Unidad de tiempo para el parámetro _keepAliveTime_. Define la unidad de tiempo en la que se expresa el valor de _keepAliveTime_ (por ejemplo, `TimeUnit.SECONDS`, `TimeUnit.MILLISECONDS`, etc.).

- **_workQueue_**: Cola de trabajo `BlockingQueue<Runnable>` donde se encolan las tareas antes de ser ejecutadas. Este parámetro define la cola que utiliza el executor para almacenar las tareas `Runnable` que se envían para su ejecución mediante el método `execute()`. El comportamiento de la cola (tamaño, política de bloqueo, etc.) influye directamente en la política de gestión de tareas y en el comportamiento del executor (veremos diferentes tipos de colas más adelante).

- **_threadFactory_**: Factoría de hilos utilizada por el executor para crear nuevos hilos cuando es necesario. Define la factoría que el executor utiliza para crear nuevos hilos cuando necesita aumentar el tamaño del thread pool (hasta _maximumPoolSize_). Si no se especifica una factoría, se utiliza la factoría por defecto proporcionada por `Executors.defaultThreadFactory()`. Se puede usar una factoría personalizada para personalizar la creación de hilos (por ejemplo, asignar nombres específicos a los hilos, configurar thread groups, etc.).

- **_rejectedExecutionHandler_**: Gestor de tareas rechazadas por el executor. Define el handler (manejador) que se invoca cuando el executor rechaza una tarea porque no puede ser aceptada para su ejecución (por ejemplo, porque el executor está terminado o la cola de tareas está llena y se ha alcanzado el tamaño máximo del thread pool). Si no se especifica un handler, se utiliza el handler por defecto, que simplemente lanza una excepción `RejectedExecutionException`. Se puede usar un handler personalizado para implementar diferentes políticas de rechazo (por ejemplo, descartar la tarea, ejecutarla en el hilo que la envió, etc.).

La clase `ThreadPoolExecutor` posee distintos constructores sobrecargados para crear un _threadpool executor_ configurando los parámetros anteriores. Por ejemplo, el más simple corresponde a:

**Constructor de ThreadPoolExecutor**

```java
ThreadPoolExecutor(corePoolSize, maximumPoolSize, keepAliveTime,
                keepAlilveTimeUnit, workQueue)
```

También tendremos los métodos _getter_ y _setter_ correspondientes a dichos parámetros de configuración del ejecutor, como `getCorePoolSize()`, `setCorePoolSize()`, etc., excepto `setQueue(blockingQueue)`, que no existe.

La configuración adecuada de los parámetros de un `ThreadPoolExecutor` es crucial para obtener un rendimiento óptimo y un comportamiento predecible del executor en cada aplicación. La elección de los valores para _corePoolSize_, _maximumPoolSize_, _keepAliveTime_, _workQueue_ y _rejectedExecutionHandler_ depende en gran medida del tipo de tareas que se van a ejecutar, la carga de trabajo esperada, los recursos disponibles y los requisitos de rendimiento de la aplicación. Una configuración incorrecta puede llevar a problemas de rendimiento (por ejemplo, subutilización de recursos, cuellos de botella, retrasos en la ejecución de tareas) o de estabilidad (por ejemplo, rechazo de tareas, exceso de consumo de recursos). Por lo tanto, es fundamental comprender a fondo el significado y la interacción de estos parámetros para poder configurar un ThreadPoolExecutor de forma efectiva.

### Lógica de decisión

Existe un algoritmo determinista que `ThreadPoolExecutor` sigue al recibir una nueva tarea. Es crucial entender que el parámetro `maximumPoolSize` **no es el primer recurso**, sino el último. El flujo es el siguiente:

1. **Fase 1 (crecimiento inicial):** Si el número actual de hilos es menor que `corePoolSize`, el executor **siempre** crea un nuevo hilo para procesar la tarea entrante, incluso si existen hilos inactivos en el pool. El objetivo es alcanzar el tamaño base (_core_) rápidamente para estar preparado para la carga.
2. **Fase 2 (encolamiento):** Si el número de hilos es igual o mayor que `corePoolSize`, la tarea se intenta insertar en la `workQueue`. Mientras la cola tenga capacidad, **no se crearán más hilos**. El pool permanecerá en `corePoolSize`. Esto significa que si se usa una cola sin límite (como `LinkedBlockingQueue` por defecto), el pool **nunca** crecerá más allá de `corePoolSize`, haciendo irrelevante el parámetro `maximumPoolSize`.
3. **Fase 3 (expansión máxima):** Solo si la cola está llena (rechaza la oferta de la tarea), el executor verifica si el número de hilos actual es menor que `maximumPoolSize`. Si hay margen, crea un nuevo hilo "no-core" para manejar la tarea inmediatamente. Estos son los hilos de desbordamiento.
4. **Fase 4 (rechazo):** Si la cola está llena y el número de hilos ya ha alcanzado `maximumPoolSize`, la tarea es rechazada y se invoca al `RejectedExecutionHandler`.

Si un hilo excedente permanece inactivo durante el tiempo determinado por `keepAliveTime`, el _thread pool_ lo finalizará, reduciendo el tamaño del _thread pool_. Esto permite que el pool se adapte elásticamente: crece durante picos de demanda (hasta `maximumPoolSize`) y se contrae cuando la carga disminuye, liberando recursos del sistema operativo.

Adicionalmente, tenemos disponible el método `allowCoreThreadTimeOut(boolean value)`, que permite aplicar la política de terminación incluso a los hilos del núcleo (`corePoolSize`). Si se activa (`true`), el pool puede reducirse a cero hilos si no hay actividad, lo cual es útil para aplicaciones de escritorio o servicios con periodos de inactividad prolongados donde mantener hilos vivos es un desperdicio.

### Elección de la cola de tareas

La elección de la estructura de datos para la `workQueue` determina fundamentalmente el perfil de rendimiento y consumo de memoria del executor.

- **SynchronousQueue:** No tiene capacidad interna. Cada operación de inserción debe esperar a una operación de eliminación correspondiente por otro hilo. Transfiere la tarea directamente del productor al consumidor. Es la opción por defecto para `newCachedThreadPool()`. Es ideal cuando se desea minimizar la latencia y se dispone de un `maximumPoolSize` alto, ya que fuerza la creación de hilos inmediatos si no hay ninguno disponible, evitando que las tareas esperen en una cola.
- **LinkedBlockingQueue:** Basada en nodos enlazados, habitualmente tiene un throughput superior a las colas basadas en arrays debido a que utiliza bloqueos separados para la cabeza y la cola (_takeLock_ y _putLock_). Sin embargo, su creación de nodos dinámicos genera más basura (_GC pressure_). Si se usa sin límite de capacidad, anula la efectividad de `maximumPoolSize`.
- **ArrayBlockingQueue:** Respaldada por un array de tamaño fijo. Es eficiente en memoria y predecible, no genera basura por nodo. Sin embargo, utiliza un único bloqueo para la inserción y extracción, lo que puede causar contención en escenarios de altísima concurrencia. Es la opción recomendada para sistemas que requieren estabilidad y límites estrictos de recursos ("_fail-fast_").
- **DelayedWorkQueue:** Estructura especializada basada en un _heap_ binario, utilizada internamente por `ScheduledThreadPoolExecutor`. Ordena las tareas por su tiempo de ejecución programado en lugar de FIFO, permitiendo la ejecución eficiente de tareas diferidas o periódicas.

### Métodos informativos

Además de los métodos para configurar el executor, la clase `ThreadPoolExecutor` también proporciona un conjunto de métodos informativos que permiten obtener información en tiempo real sobre el estado y el rendimiento del executor y de su thread pool. Estos métodos son útiles para monitorizar el executor, recopilar métricas y ajustar la configuración si es necesario. Entre los métodos informativos más importantes se encuentran:

- `getPoolSize()`: Retorna el número actual de hilos en el _threadpool_ gestionado por el ejecutor, incluyendo tanto los hilos activos (ejecutando tareas) como los hilos inactivos (esperando tareas)
- `getActiveCount()`: Retorna el número de hilos que están actualmente ejecutando tareas en el ejecutor.
- `getCompletedTaskCount()`: Retorna el número de tareas ejecutadas y completadas exitosamente por el ejecutor.
- `getTaskCount()`: Retorna el número de tareas que han sido enviadas al ejecutor para su ejecución, independientemente de si ya han sido ejecutadas o no. Incluye tanto las tareas que ya se han completado, como las que están en ejecución o en cola esperando a ser ejecutadas.
- `getLargestPoolSize()`: Retorna el número máximo de hilos que han sido utilizados a la vez por el ejecutor en un momento dado. Es decir, el tamaño máximo que ha alcanzado el _thread pool_ en cualquier momento desde la creación del executor.

También podemos extender `ThreadPoolExecutor` y sobreescribir los métodos `beforeExecute` y `afterExecute` para recolectar tiempos de ejecución y contadores precisos, enviándolos a sistemas de telemetría como Prometheus o Micrometer.

### La clase Executors

Dado que la configuración de un `ThreadPoolExecutor` directamente puede ser compleja y requiere un buen entendimiento de sus parámetros, la biblioteca estándar proporciona la clase factoría `Executors` para crear configuraciones predefinidas, como una forma más sencilla y conveniente de crear executors para los casos de uso más comunes. La clase `Executors` ofrece una serie de métodos estáticos factoría especializados en la creación de diferentes tipos de thread pool executors, que internamente llaman al constructor de `ThreadPoolExecutor` con los argumentos predefinidos adecuados para cada tipo de executor.

Así tenemos los métodos factoría `Executors.newCachedThreadPool()`, `Executors.newFixedThreadPool(numberOfThreads)`, `Executors.newSingleThreadExecutor()`, etc. En las siguientes secciones, estudiaremos en detalle estos métodos factoría y los tipos de executors que crean, analizando sus características, casos de uso y diferencias.

En las siguientes secciones, exploraremos en detalle los métodos factoría de la clase `Executors` y los tipos de thread pool executors que crean. Veremos cómo estos métodos simplifican la creación de executors para los casos de uso más habituales, evitando la necesidad de configurar manualmente todos los parámetros de `ThreadPoolExecutor`. Analizaremos las características, ventajas, desventajas y casos de uso de cada tipo de executor creado por los métodos factoría de `Executors`, para entender cuándo y cómo utilizar cada uno de ellos de forma más efectiva.

Si bien son convenientes para desarrollo y pruebas, el uso en producción de estos métodos requiere extrema precaución debido a configuraciones internas que pueden comprometer la estabilidad del sistema. Debido a estos riesgos, las mejores prácticas de la industria y guías de optimización recomiendan evitar Executors y utilizar directamente el constructor de ThreadPoolExecutor para tener control granular sobre los límites de memoria y concurrencia.

Veamos una tabla resumen de los principales métodos de la clase `Executors`:

|Método de Factoría|Configuración Subyacente|Riesgo en Producción|
|---|---|---|
|newFixedThreadPool(int nThreads)|corePoolSize = n, maxPoolSize = n, **LinkedBlockingQueue (sin límite)**|Riesgo de **OutOfMemoryError (OOM)**. Si los productores son más rápidos que los consumidores, la cola crecerá indefinidamente hasta agotar el Heap.|
|newCachedThreadPool()|corePoolSize = 0, **maxPoolSize = Integer.MAX_VALUE**, SynchronousQueue|Riesgo de agotamiento de hilos del SO. Ante una ráfaga de tráfico, intentará crear infinitos hilos, pudiendo colapsar el sistema operativo.|
|newSingleThreadExecutor()|corePoolSize = 1, maxPoolSize = 1, LinkedBlockingQueue (sin límite)|Mismo riesgo de OOM que FixedThreadPool. Además, serializa todas las tareas, lo que puede crear cuellos de botella severos.|
---

## 8.4 Terminación de un ejecutor
### Terminación de un ejecutor

En la sección anterior, hemos explorado cómo crear y configurar un `ThreadPoolExecutor`. Una vez que un executor se ha creado y se han enviado tareas para su ejecución, es crucial gestionar su ciclo de vida de forma adecuada, incluyendo su terminación explícita. A diferencia de los hilos normales que finalizan cuando su método `run()` termina, los executors y sus thread pools están diseñados para mantenerse activos y reutilizar hilos para ejecutar múltiples tareas a lo largo del tiempo. Esto significa que, **si no se termina explícitamente un executor una vez que ya no es necesario, el programa que lo utiliza nunca finalizará**, incluso si el executor no tiene ninguna tarea pendiente de ejecutar. Esto se debe a que los hilos del thread pool permanecerán vivos y en espera de nuevas tareas indefinidamente.

La interfaz `ExecutorService` extiende la interfaz `Executor` para proporcionar la funcionalidad que solvente las limitaciones de ésta última. Este aspecto es muy importante, ya que los ejecutores están diseñados de manera que si no se termina su ejecución explícitamente, el programa que lo uso nunca terminará, incluso aunque el ejecutor no tenga ninguna tarea para ejecutar, dado que los hilos del ejecutor seguirán vivos.

Por este motivo, la interfaz `ExecutorService`, que extiende la interfaz `Executor`, proporciona, entre otras funcionalidades, un conjunto de métodos esenciales que permiten a la aplicación terminar (detener) un executor y sus hilos de forma controlada, liberando los recursos del sistema que estaban siendo utilizados por el executor y su thread pool. La gestión adecuada de la terminación de los executors es una parte fundamental de la programación concurrente con el _Executor framework_, y es imprescindible para evitar fugas de recursos y asegurar la correcta finalización de las aplicaciones concurrentes.

La correcta finalización de un `ExecutorService` es tan crítica como su configuración. Un manejo inadecuado del cierre puede resultar en pérdida de datos (tareas no completadas), corrupción de estado (interrupción insegura) o la incapacidad de la aplicación para terminar (JVM zombies).

Veamos parte de la definición de la interfaz `ExecutorService`:

**Definición de la interfaz ExecutorService**

```java
public interface ExecutorService extends Executor {

    // Métodos relacionados con el control del ciclo de vida de los ejecutores
    void shutdown();
    List<Runnable> shutdownNow();
    boolean isShutdown();
    boolean isTerminated();
    boolean awaitTermination(long timeout, TimeUnit unit)
        throws InterruptedException;

    // ...

}
```

El método `shutdown()` inicia el proceso de **terminación ordenada** del executor. Cuando se llama a `shutdown()`, el executor entra en un estado de "apagado" (_shutdown_). En este estado, el executor realiza las siguientes acciones:

- **Rechaza nuevas tareas**: El executor deja de aceptar nuevas tareas que se intenten enviar mediante los métodos `execute()`, `submit()`, etc.
- **Permite la finalización de tareas en curso y en cola**: El executor continúa ejecutando todas las tareas que ya estaban en ejecución en el momento de la llamada a `shutdown()`, así como las tareas que ya habían sido recibidas y estaban en cola esperando a ser ejecutadas. El executor no interrumpe la ejecución de estas tareas, sino que espera a que finalicen de forma natural.

En contraste con `shutdown()`, el método `shutdownNow()` inicia una **terminación drástica e inmediata** del executor. Cuando se llama a `shutdownNow()`, el executor realiza las siguientes acciones:

- **Rechaza nuevas tareas**: Al igual que `shutdown()`, `shutdownNow()` también rechaza cualquier nueva tarea que se intente enviar al executor.
- **Intenta interrumpir las tareas en ejecución**: El executor intenta interrumpir todos los hilos del thread pool que estén actualmente ejecutando tareas. Esto se realiza mediante la llamada al método `interrupt()` de cada hilo. Sin embargo, es importante tener en cuenta que la interrupción de hilos en Java es cooperativa. Esto significa que no hay garantía de que las tareas realmente detecten la interrupción y finalicen su ejecución de forma inmediata. Depende de la implementación de la tarea el responder o no a la interrupción. Algunas tareas pueden ignorar la interrupción y continuar ejecutándose hasta su finalización natural.
- **Retorna una lista de tareas pendientes**: El método `shutdownNow()` retorna inmediatamente, sin esperar a que las tareas en ejecución finalicen. Además, retorna una lista `List<Runnable>` con todas las tareas que estaban en cola esperando a ser ejecutadas en el momento de la llamada a `shutdownNow()`. Estas tareas no llegarán a ser ejecutadas por el executor.

Si después de haber llamado al método `shutdown()` o `shutdownNow()` tratamos de enviar alguna otra tarea al ejecutor, ésta será rechazada y el ejecutor lanzará una excepción `RejectedExecutionException` en la llamada al método que ha sido usado para el envío.

Si se necesita esperar a que el executor termine completamente, es decir, a que todas las tareas (tanto las que estaban en ejecución como las que estaban en cola en el momento de llamar a `shutdown()` o `shutdownNow()`) finalicen su ejecución, se puede utilizar el método `awaitTermination(long timeout, TimeUnit unit)`. Este método bloquea el hilo que realiza la llamada hasta que se cumpla una de las siguientes condiciones:

- Todas las tareas gestionadas por el executor han finalizado su ejecución. En este caso, el método retorna `true`.
- Transcurre el tiempo máximo de espera especificado por el parámetro `timeout`. El parámetro `timeout` define el tiempo máximo que el método esperará a la terminación del executor, y el parámetro `unit` define la unidad de tiempo para `timeout` (por ejemplo, `TimeUnit.SECONDS`, `TimeUnit.MILLISECONDS`, etc.). Si se supera el tiempo de espera máximo sin que el executor haya terminado, el método retorna `false`.

El método `awaitTermination()` es especialmente útil cuando se necesita sincronizar la finalización de un conjunto de tareas concurrentes antes de continuar con la ejecución del programa principal, o cuando se necesita asegurar que todos los recursos utilizados por el executor sean liberados antes de finalizar la aplicación.

Debemos tener en cuenta que si llamamos a `awaitTermination()` sin haber llamado antes a `shutdown()` o `shutdownNow()`, la llamada a `awaitTermination()` retornará inmediatamente y no tendrá ningún efecto.

Una práctica común y recomendada para terminar un executor de forma robusta y controlada es utilizar una combinación de los métodos `shutdown()`, `shutdownNow()` y `awaitTermination()`. El objetivo es intentar primero una terminación ordenada con `shutdown()`, esperando un tiempo prudencial a que las tareas finalicen de forma natural con `awaitTermination()`, y si transcurre el tiempo de espera sin que el executor haya terminado, forzar una terminación drástica con `shutdownNow()` para asegurar que el executor se detenga en un tiempo razonable.

**Finalización de un ejecutor**

```java
void shutdownAndAwaitTermination(ExecutorService pool) {
    pool.shutdown(); // Deshabilitar nuevas tareas
    try {
        // Esperar un tiempo para que terminen las tareas existentes
        if (!pool.awaitTermination(60, TimeUnit.SECONDS)) {
            pool.shutdownNow(); // Cancelar tareas en ejecución actual
        // Esperar un tiempo para que las tareas respondan a la cancelación
        if (!pool.awaitTermination(60, TimeUnit.SECONDS))
            System.err.println("El pool no terminó");
        }
    } catch (InterruptedException ie) {
        // (Re-)Cancelar si el hilo actual es interrumpido durante la espera
        pool.shutdownNow();
        Thread.currentThread().interrupt(); // Preservar estado de interrupción
    }
}
```

Además de los métodos para iniciar y esperar la terminación del executor, la interfaz `ExecutorService` también proporciona un conjunto de métodos informativos que permiten consultar el estado de terminación del executor en cualquier momento. Estos métodos son útiles para monitorizar el proceso de terminación y tomar decisiones en función del estado actual del executor.

- `isShutdown()`: Retorna `true` si se ha llamado al método `shutdown()` o `shutdownNow()` del ejecutor. Indica si el executor ha entrado en el estado de "apagado" (_shutdown_) y ya no acepta nuevas tareas. Retorna `true` incluso si el executor no ha terminado completamente de ejecutar todas las tareas (es decir, si todavía hay tareas en ejecución o en cola).
- `isTerminating()`: Retorna `true` si el executor está en proceso de terminación, pero aún no ha terminado completamente. Indica si el executor ha sido apagado (`shutdown()` o `shutdownNow()` ha sido llamado) y está actualmente realizando las operaciones de finalización (por ejemplo, esperando a que las tareas en ejecución terminen, interrumpiendo hilos, etc.), pero todavía no ha concluido completamente el proceso de terminación.
- `isTerminated()`: Retorna `true` si el executor ha sido completamente terminado. Indica si se ha llamado a `shutdown()` o `shutdownNow()` y todas las tareas gestionadas por el executor han finalizado su ejecución (incluyendo las que estaban en ejecución y las que estaban en cola en el momento de la llamada a `shutdown()` o `shutdownNow()`). Una vez que `isTerminated()` retorna tr`ue, el executor se considera completamente detenido y todos sus recursos pueden ser liberados.

### Ejecutor Autocloseable

Como novedad introducida en Java 19, la interfaz `ExecutorService` extiende ahora la interfaz `Autocloseable`. La interfaz `Autocloseable` es una interfaz funcional que define un único método `close()`, que se utiliza para liberar recursos asociados a un objeto cuando ya no es necesario. Al extender `Autocloseable`, la interfaz `ExecutorService` proporciona una forma estándar y conveniente de gestionar la terminación de los executors mediante el mecanismo `try-with-resources` de Java.

Dicha implementación por defecto llama a `shutdown()` y después ejecuta `awaitTermination(1L, TimeUnit.DAYS)` para esperar a que terminen de ejecutarse todas las tareas que estuvieran ejecutándose o en espera de ser ejecutadas. Este comportamiento es intencional y se alinea con el paradigma de concurrencia estructurada: el flujo de control del programa no debe escapar del bloque try hasta que todo el trabajo asíncrono engendrado dentro de él haya concluido. Esto previene la existencia de "hilos huérfanos" que continúan ejecutándose en segundo plano sin control.

Si estando esperando en `awaitTermination()` el hilo fuera interrumpido, se ejecutará `shutdownNow()` y de nuevo `awaitTermination()`, esperando a que terminen de ejecutarse las tareas que estuvieran en ejecución, y rechanzando las que estuvieran pendientes.

Además, el indicador de interrupción del hilo se vuelve a activar antes de finalizar, si es que el hilo fue interrumpido en un `awaitTermination()`.

**Implementación por defecto de close() en ExecutorService**

```java
public interface ExecutorService extends Executor, AutoCloseable {
    // ...
    @Override
    default void close() {
        boolean terminated = isTerminated();
        if (!terminated) {
            shutdown();
            boolean interrupted = false;
            while (!terminated) {
                try {
                    terminated = awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException e) {
                    if (!interrupted) {
                        shutdownNow();
                        interrupted = true;
                    }
                }
            }
            if (interrupted) {
                Thread.currentThread().interrupt();
            }
        }
    }
}
```

Gracias a que `ExecutorService` ahora extiende `Autocloseable`, se simplifica enormemente la gestión del ciclo de vida de los executors. Ahora, se puede crear un executor dentro de un bloque `try-with-resources`, garantizando que el executor será automáticamente terminado (y sus recursos liberados) cuando se abandone el bloque `try-with-resources`, independientemente de si el bloque se completa de forma normal o se lanza una excepción. Esto elimina la necesidad de llamar explícitamente a los métodos de terminación (`shutdown()`, `shutdownNow()`, `awaitTermination()`) en la mayoría de los casos, reduciendo la posibilidad de errores y fugas de recursos. Por ejemplo:

**Uso de un ejecutor con try-with-resources**

```java
try (ExecutorService executor = Executors.newFixedThreadPool(2)) {
    // Enviar tareas al ejecutor.
    // ...
    // Cuando termine de ejecutarse este bloque el ejecutor
    // se finalizará automáticamente
}
```

En general, se recomienda utilizar la estructura `try-with-resources` para gestionar el ciclo de vida de los executors siempre que sea posible, especialmente en aplicaciones donde la creación y terminación de executors es frecuente o se necesita asegurar la liberación de recursos de forma garantizada. El uso de `try-with-resources` simplifica el código, reduce la posibilidad de errores relacionados con la gestión manual de la terminación, y mejora la robustez y mantenibilidad de las aplicaciones concurrentes. En los casos donde no sea posible utilizar `try-with-resources` (por ejemplo, si el executor necesita tener un ciclo de vida más largo que el ámbito de un bloque `try-with-resources`), se deberá gestionar la terminación del executor de forma explícita utilizando los métodos `shutdown()`, `shutdownNow()` y `awaitTermination()` de forma adecuada, siguiendo las recomendaciones y prácticas explicadas en esta sección.

---

## 8.5 CachedThreadPool
### CachedThreadPool

Dentro de los diferentes tipos de `ThreadPoolExecutor` que podemos crear, uno de los más interesantes y utilizados en ciertos escenarios es el _cached thread pool_ (grupo de hilos cacheado). Un _cached thread pool_ se caracteriza por su comportamiento dinámico y adaptable en la gestión de hilos. Cuando un _cached thread pool_ recibe una nueva tarea para ejecutar, el executor sigue la siguiente lógica:

1. **Reutilización de hilos libres**: Primero, el executor intenta ejecutar la tarea en alguno de los hilos del thread pool que se encuentre actualmente libre (inactivo) y disponible para ejecutar una nueva tarea.
2. **Creación de nuevos hilos si es necesario**: Si todos los hilos del thread pool están ocupados ejecutando otras tareas en ese momento, el executor crea un nuevo hilo y lo añade al thread pool. La nueva tarea se ejecuta en este nuevo hilo.

La forma más común y recomendada de crear un cached thread pool executor en Java es utilizando el método estático factoría `Executors.newCachedThreadPool()`. Este método factoría simplifica la creación del executor y devuelve un objeto de la interfaz `ExecutorService` que implementa el comportamiento de un _cached thread pool_. En el ejemplo siguiente, se muestra cómo crear un _cached thread pool executor_ y realizar un _cast_ a `ThreadPoolExecutor` para poder acceder a métodos específicos de esta clase (como los métodos informativos que vimos anteriormente):

**Creación de un cachedThreadPool**

```java
ThreadPoolExecutor cachedThreadPoolExecutor =
    (ThreadPoolExecutor) Executors.newCachedThreadPool();
```

Al igual que otros métodos factoría de `Executors`, `Executors.newCachedThreadPool()` también está sobrecargado con una versión que acepta un argumento de tipo `ThreadFactory`: `Executors.newCachedThreadPool(ThreadFactory threadFactory)`. Esta versión permite personalizar la creación de los hilos del thread pool mediante la especificación de una factoría de hilos (`ThreadFactory`). Si se utiliza esta sobrecarga, el executor utilizará la `ThreadFactory` proporcionada para crear nuevos hilos cuando sea necesario aumentar el tamaño del thread pool. Esto puede ser útil para configurar atributos específicos de los hilos (como el nombre, el thread group, la prioridad, etc.) o para utilizar una implementación personalizada de `ThreadFactory` para un control más avanzado sobre la creación de hilos.

Es importante tener en cuenta que el _cached thread pool_ tiene un potencial riesgo de sobrecargar el sistema si se le envían muchas tareas de forma simultánea o muy seguida. Dado que el _cached thread pool_ no tiene un tamaño máximo fijo para su thread pool (el límite es `Integer.MAX_VALUE`, que en la práctica es ilimitado), si se envían continuamente nuevas tareas mientras todos los hilos existentes están ocupados, el thread pool crecerá indefinidamente, creando tantos hilos como tareas se envíen en un momento dado. Esto puede llevar a un consumo excesivo de recursos del sistema (CPU, memoria, etc.) y degradar el rendimiento general de la aplicación e incluso del sistema operativo.

Por otro lado, el _cached thread pool_ tiene la gran ventaja de que las tareas siempre se ejecutan inmediatamente en cuanto son recibidas por el executor. Esto se debe a que el executor siempre intenta asignar una tarea a un hilo inmediatamente, ya sea reutilizando un hilo existente o creando un nuevo hilo si es necesario. Esta característica hace que el _cached thread pool_ sea muy adecuado para escenarios donde se necesita minimizar la latencia en la ejecución de tareas y se espera que las tareas sean de corta duración y lleguen de forma esporádica o con picos de carga puntuales.

Por tanto, el rendimiento óptimo de un _cached thread pool_ se obtiene cuando las tareas que se le envían llegan espaciadas en el tiempo y requieren un tiempo de ejecución relativamente corto. En estos escenarios, el _cached thread pool_ puede reutilizar eficientemente los hilos existentes y evitar la sobrecarga de la creación y destrucción continua de hilos, proporcionando una alta capacidad de respuesta y un buen rendimiento general. Sin embargo, en escenarios donde se envían grandes volúmenes de tareas de forma continua o muy frecuente, o donde las tareas son de larga duración, el _cached thread pool_ puede no ser la mejor opción debido al riesgo de sobrecarga del sistema.

Veamos la definición interna del método `Executors.newCachedThreadPool()`, lo que nos servirá para entender correctamente su funcionamiento:

**Definición del método Executors.newCachedThreadPool**

```java
public static ExecutorService newCachedThreadPool() {
    return new ThreadPoolExecutor(
        0,                                  // corePoolSize = 0 (no hilos centrales)
        Integer.MAX_VALUE,                  // maximumPoolSize = Integer.MAX_VALUE (sin límite máximo práctico)
        60L,                                // keepAliveTime = 60 segundos
        TimeUnit.SECONDS,                   // keepAliveTimeUnit = segundos
        new SynchronousQueue<Runnable>()    // workQueue = SynchronousQueue (cola de traspaso directo)
    );
}
```

Analizando la definición del método `Executors.newCachedThreadPool()`, podemos observar cómo se configura internamente el ThreadPoolExecutor que crea:

- `corePoolSize = 0`: El tamaño central del thread pool es cero. Esto significa que el _cached thread pool_ no mantiene ningún hilo vivo de forma permanente cuando están inactivos. Los hilos se crean solo cuando son necesarios para ejecutar tareas, y se finalizan si permanecen inactivos durante un tiempo.
- `maximumPoolSize = Integer.MAX_VALUE`: El tamaño máximo del thread pool es `Integer.MAX_VALUE`, que en la práctica se considera ilimitado. Esto significa que el cached thread pool puede crecer sin límite (limitado solo por los recursos del sistema) para acomodar la carga de trabajo.
- `keepAliveTime = 60` y `keepAliveTimeUnit = TimeUnit.SECONDS`: El tiempo máximo de inactividad para los hilos excedentes (todos los hilos, ya que _corePoolSize_ es 0) es de 60 segundos. Si un hilo permanece inactivo durante 60 segundos, el thread pool lo finalizará, reduciendo el tamaño del thread pool. Este mecanismo de tiempo de vida (_keep-alive_) permite que el thread pool se reduzca automáticamente cuando la carga de trabajo disminuye, liberando recursos del sistema.
- `workQueue = new SynchronousQueue<Runnable>()`: La cola de trabajo utilizada es una `SynchronousQueue<Runnable>`. Una `SynchronousQueue` es un tipo especial de cola sin capacidad (o capacidad 0). En una `SynchronousQueue`, la inserción de un elemento en la cola solo puede ocurrir si hay otro hilo esperando para extraer ese elemento de forma simultánea. En el contexto del _cached thread pool_, esto significa que cada vez que se envía una tarea al executor, la inserción en la cola `SynchronousQueue` espera hasta que haya un hilo disponible para tomar la tarea inmediatamente. Si no hay hilos disponibles en ese momento, el executor crea un nuevo hilo para ejecutar la tarea (siempre que no se haya alcanzado _maximumPoolSize_, que en este caso es ilimitado).

Por tanto, el _cached thread pool_ presenta las siguientes ventajas principales:

- **Ejecución inmediata de tareas**: Minimiza la latencia en la ejecución de tareas, ya que siempre intenta asignar un hilo a una tarea de forma inmediata, creando nuevos hilos si es necesario.
- **Adaptabilidad a cargas de trabajo variables**: Se adapta dinámicamente a la carga de trabajo, creando nuevos hilos bajo demanda y reduciendo el tamaño del thread pool en periodos de inactividad, optimizando el uso de recursos en escenarios con picos de carga.
- **Ideal para tareas de corta duración y llegada esporádica**: Funciona muy bien en escenarios donde las tareas son rápidas de ejecutar y no llegan de forma continua, permitiendo la reutilización eficiente de hilos y evitando la sobrecarga de la creación y destrucción constante.

Sin embargo, también presente una serie de desventajas:

- **Riesgo de sobrecarga del sistema**: Si se envían muchas tareas de forma simultánea o continua, el thread pool puede crecer sin límite, consumiendo recursos excesivos y degradando el rendimiento.
- **Menor control sobre el thread pool**: Al no tener un tamaño máximo fijo, es más difícil predecir y controlar el consumo de recursos del cached thread pool en escenarios de alta carga.
- **No adecuado para tareas de larga duración o carga continua**: En escenarios con tareas de larga duración o carga de trabajo continua y alta, otros tipos de executors con thread pools de tamaño fijo o limitado pueden ser más adecuados para controlar el consumo de recursos y evitar la sobrecarga.

En general, el _cached thread pool_ es una buena opción en los siguientes escenarios:

- **Aplicaciones con tareas cortas y llegada esporádica o con picos de carga puntuales**: Servidores web con peticiones HTTP rápidas y no continuas, aplicaciones de escritorio con acciones de usuario discretas, sistemas de procesamiento de eventos con ráfagas de eventos puntuales, etc.
- **Cuando se prioriza la baja latencia y la respuesta rápida a las tareas**: Aplicaciones interactivas, sistemas en tiempo real soft, etc.
- **Cuando no se conoce la carga de trabajo de antemano o es muy variable**: El _cached thread pool_ se adapta automáticamente a la carga, lo que puede ser útil en escenarios donde la carga de trabajo es impredecible.

Sin embargo, se debe evitar su uso en los siguientes escenarios:

- **Aplicaciones con tareas de larga duración o carga de trabajo continua y alta**: Procesamiento batch intensivo, cálculos científicos complejos, sistemas de streaming continuo, etc. En estos casos, otros tipos de executors con thread pools de tamaño fijo o limitado son más adecuados para controlar el consumo de recursos.
- **Cuando se necesita un control preciso sobre el consumo de recursos del thread pool**: En entornos con recursos limitados o donde se necesita garantizar un consumo máximo de recursos, el cached thread pool puede no ser la mejor opción debido a su crecimiento ilimitado.

### Proyecto CachedThreadPool

En este proyecto simularemos el funcionamiento de un servidor web que procesa peticiones de varios clientes. Internamente el servidor hará uso de un _cached thread pool executor_ para ejecutar las tareas que le vayan llegando.

**Proyecto CachedThreadPool** · [▶ Replit](https://repl.it/@PedroJoya/PR030-CachedThreadPool)

*Clases del proyecto en Moodle: `Main` · `Server` · `Task` (aquí solo está `Main`).*

```java
class Main {

    public static void main(String[] args) {
        Server server = new Server();
        for (int i = 0; i < 50; i++) {
            Task task = new Task("Task " + i);
            server.execute(task);
            try {
                // The less time you sleep the greater the thread pool size gets.
                // Try to reduce the time sleeping and see what happens to thread pool size.
                Thread.sleep(100);
            } catch (InterruptedException e) {
                return;
            }
        }
        try {
            server.shutdown();
            // Try shutdownNow instead and see what happens.
            // server.shutdownNow();
        } catch (InterruptedException e) {
            return;
        }
        Task task = new Task("Task sent after shutdown");
        server.execute(task);
    }

}
```

Si ejecutamos la aplicación veremos que el servidor hace uso de un _cached thread pool executor_ para ejecutar las tareas que le vayan llegando.

---

## 8.6 FixedThreadPool
### FixedThreadPool

Como vimos en el apartado anterior, el uso de `ThreadPoolExecutor` creado con `newCachedThreadPool()` puede ser problemático en escenarios de alta carga debido al riesgo de sobrecargar el sistema con la creación ilimitada de hilos. Para evitar este riesgo y controlar mejor el consumo de recursos del thread pool, la clase Executors proporciona una alternativa más limitada y predecible: el _fixed thread pool_ (grupo de hilos fijo). El _fixed thread pool_ es un tipo de `ThreadPoolExecutor` que se caracteriza por utilizar un número fijo de hilos en su thread pool, limitando el crecimiento del thread pool y evitando la creación excesiva de hilos.

La forma principal de crear un _fixed thread pool_ en Java es utilizando el método estático factoría `Executors.newFixedThreadPool(int numberOfThreads)`. Este método factoría recibe como argumento el número fijo de hilos que se desea utilizar en el thread pool del executor, y devuelve un objeto de la interfaz `ExecutorService` que implementa el comportamiento de un _fixed thread pool_.

Este método está sobrecargado `Executors.newFixedThreadPool(numberOfThreads, threadFactory)` para recibir también un objeto que implemente la interfaz `ThreadFactory`, cuyo método `newThread(runnable)` será llamado cuando sea necesario crear un hilo para el _threadpool_ del ejecutor.

Veamos la definición interna del método factoría para comprender su funcionamiento:

**Definición del método Executors.newFixedThreadPool**

```java
public static ExecutorService newFixedThreadPool(int nThreads) {
    return new ThreadPoolExecutor(
        nThreads,                              // corePoolSize = n (tamaño central = n)
        nThreads,                              // maximumPoolSize = n (tamaño máximo = n)
        0L,                                    // keepAliveTime = 0 (hilos centrales nunca expiran)
        TimeUnit.MILLISECONDS,                 // keepAliveTimeUnit = milisegundos
        new LinkedBlockingQueue<Runnable>()    // workQueue = LinkedBlockingQueue (cola ilimitada)
    );
}
```

Por defecto, el _fixed thread pool_ no crea todos los hilos de su thread pool inmediatamente al inicio. En lugar de ello, los hilos del thread pool se van creando bajo demanda (de forma perezosa) a medida que se van enviando tareas al executor y se necesitan hilos para ejecutarlas, hasta alcanzar el número máximo fijo de hilos especificado en la creación del executor. Una vez que el thread pool alcanza su tamaño máximo fijo, no se crean más hilos, y los hilos existentes nunca son eliminados (a menos que se termine explícitamente el executor).

Sin embargo, en ciertos escenarios, puede ser deseable que el thread pool cree e inicie todos sus hilos inmediatamente al inicio, en lugar de esperar a que lleguen las tareas. Para lograr este comportamiento, el `ThreadPoolExecutor` proporciona los métodos `preStartAllCoreThreads()` y `preStartCoreThreads()`:

- `preStartAllCoreThreads()`: Este método crea e inicia todos los hilos centrales (en el caso del _fixed thread pool_, todos los hilos, ya que _corePoolSize_ y _maximumPoolSize_ son iguales) del thread pool inmediatamente. Los hilos creados se inician y quedan en espera de recibir tareas para ejecutar.
- `preStartCoreThreads()`: Este método crea e inicia un solo hilo central del thread pool.

Estos métodos pueden ser útiles en situaciones donde se necesita asegurar que el thread pool esté completamente inicializado y listo para procesar tareas desde el inicio, o cuando se quiere evitar la latencia inicial asociada a la creación de hilos bajo demanda cuando llegan las primeras tareas.

Gracias a estos métodos sobrescribimos la política por defecto de crear e iniciar los hilos solo cuando llega una nueva tarea y no hay ningún hilo disponible.

Cuando un _fixed thread pool_ recibe una tarea y todos los hilos de su thread pool están ocupados (y se ha alcanzado el número máximo fijo de hilos), el executor no crea nuevos hilos. En este caso, la tarea no es rechazada (por defecto), sino que es almacenada en la cola de trabajo `LinkedBlockingQueue` proporcionada en la configuración del executor. La tarea permanece en la cola esperando a que algún hilo del thread pool termine de ejecutar su tarea actual y quede disponible para tomar una nueva tarea de la cola y ejecutarla. Este comportamiento de cola de espera es fundamental para el funcionamiento del _fixed thread pool_, ya que garantiza que todas las tareas enviadas al executor serán ejecutadas eventualmente, incluso si en un momento dado todos los hilos están ocupados. La cola LinkedBlockingQueue actúa como un buffer o almacén temporal para las tareas en espera, evitando que las tareas se pierdan o sean rechazadas y asegurando que se procesen en el orden en que fueron recibidas (FIFO, _First In First Out_).

Con este comportamiento de tamaño fijo del thread pool y cola de espera ilimitada (con `LinkedBlockingQueue`), el _fixed thread pool_ garantiza que el executor nunca sobrecargará el sistema con la creación excesiva de hilos, evitando el riesgo de degradación del rendimiento asociado al _cached thread pool_. Esta es la principal ventaja del _fixed thread pool_ en comparación con el _cached thread pool_: el control sobre el consumo de recursos y la previsibilidad del comportamiento del executor, especialmente en escenarios de alta carga de trabajo.

Debemos tener en cuenta que los hilos no son reusados si aún no se ha llegado a crear el máximo de hilos que se puede crear en el ejecutor. Es importante aclarar que, en el _fixed thread pool_, los hilos no se "reutilizan" mientras no se haya alcanzado el número máximo de hilos, sino que se crea uno nuevo. Una vez que el thread pool alcanza su tamaño máximo fijo, todos los hilos creados permanecen vivos y en el thread pool de forma permanente, reutilizándose continuamente para ejecutar las siguientes tareas que se extraen de la cola de trabajo. La creación de hilos solo ocurre inicialmente, hasta alcanzar el tamaño fijo, y no se crean nuevos hilos después de alcanzar este límite.

La elección del número fijo de hilos adecuado para un _fixed thread pool_ depende en gran medida del tipo de tareas que se van a ejecutar y de las características del sistema donde se ejecuta la aplicación, especialmente del número de núcleos de procesamiento disponibles. Como norma general, se pueden seguir las siguientes recomendaciones:

- **Tareas CPU-intensivas** (cálculo intensivo, corta duración): Para tareas que consumen mucha CPU y tienen un tiempo de ejecución relativamente corto, se recomienda utilizar un tamaño de thread pool igual al número de núcleos de procesamiento disponibles en la máquina + 1. El hilo adicional se añade como buffer para prevenir posibles pausas o bloqueos puntuales y mantener la CPU ocupada en la mayor medida posible. El número de núcleos de procesamiento disponibles se puede obtener en Java mediante `Runtime.getRuntime().availableProcessors()`.
- **Tareas E/S-intensivas** (acceso a red, disco, larga duración): Para tareas que pasan la mayor parte del tiempo esperando operaciones de Entrada/Salida (E/S), como accesos a Internet, bases de datos, sistemas de archivos, etc., y que suelen tener un tiempo de ejecución más largo, se recomienda utilizar un tamaño de thread pool mayor que el número de núcleos de procesamiento. Dado que los hilos se bloquearán mientras esperan las operaciones de E/S, tener más hilos en el thread pool permite que más tareas puedan estar en ejecución simultáneamente aprovechando los tiempos de espera de otras tareas, aumentando el paralelismo y el rendimiento general de la aplicación. El tamaño óptimo del thread pool para tareas E/S intensivas depende de la ratio entre el tiempo de cálculo y el tiempo de espera de E/S de las tareas, y puede requerir experimentación y ajuste para encontrar el valor más adecuado en cada caso.

Un caso extremo de _fixed thread pool_ es el que se obtiene al crear un executor con un thread pool de tamaño fijo igual a 1. Este tipo de executor, conocido como _single thread pool_ (executor de un solo hilo), se crea utilizando el método estático factoría `Executors.newSingleThreadExecutor()`. Un _single thread pool_ crea un executor cuyo thread pool solo puede contener como máximo un único hilo. En la práctica, esto significa que las tareas enviadas a un _single thread pool_ se ejecutan de una en una de forma secuencial, en el mismo hilo y en el orden en que fueron recibidas (FIFO).

La definición interna de este método factoría es (más o menos) la siguiente:

**Definición del método Executors.newSingleThreadExecutor**

```java
public static ExecutorService newSingleThreadExecutor() {
    return new ThreadPoolExecutor(
        1,                                     // corePoolSize = 1 (tamaño central = 1)
        1,                                     // maximumPoolSize = 1 (tamaño máximo = 1)
        0L,                                    // keepAliveTime = 0 (hilos centrales nunca expiran)
        TimeUnit.MILLISECONDS,                 // keepAliveTimeUnit = milisegundos
        new LinkedBlockingQueue<Runnable>()    // workQueue = LinkedBlockingQueue (cola ilimitada)
    );
}
```

Por tanto, el _fixed thread pool_ presenta las siguientes ventajas principales:

- **Control preciso sobre el tamaño del thread pool**: Permite limitar el número máximo de hilos utilizados por el executor, evitando la sobrecarga del sistema y facilitando la gestión de recursos.
- **Comportamiento predecible y estable**: Al tener un tamaño fijo y utilizar una cola de espera, el _fixed thread pool_ ofrece un comportamiento más predecible y estable bajo carga de trabajo, evitando fluctuaciones inesperadas en el consumo de recursos.
- **Adecuado para tareas intensivas de CPU y carga de trabajo continua**: Funciona bien en escenarios donde las tareas consumen mucha CPU y la carga de trabajo es relativamente constante y predecible, permitiendo optimizar el uso de los núcleos de procesamiento disponibles.

Sin embargo, también presenta una serie de desventajas:

- **Menor adaptabilidad a cargas de trabajo variables**: Al tener un tamaño fijo, el _fixed thread pool_ puede ser menos eficiente en escenarios donde la carga de trabajo es muy variable o tiene picos de carga puntuales. Si el tamaño fijo del thread pool es demasiado pequeño, puede limitar el paralelismo y reducir el rendimiento en momentos de alta demanda.
- **Posible acumulación de tareas en cola si la carga supera la capacidad del thread pool**: Si la carga de trabajo supera de forma persistente la capacidad del thread pool (el número fijo de hilos), las tareas pueden acumularse en la cola de espera `LinkedBlockingQueue`, lo que puede llevar a latencias elevadas y posibles problemas de memoria si la cola crece demasiado (aunque `LinkedBlockingQueue` es ilimitada, un crecimiento excesivo puede ser problemático).

### Políticas de saturación

En el contexto de los `ThreadPoolExecutor`, se produce **saturación** cuando se envía una tarea al executor y todos los hilos de su thread pool están actualmente ocupados ejecutando otras tareas, y además, la cola de trabajo está llena (si la cola tiene capacidad limitada) o no se pueden crear más hilos (si se ha alcanzado el tamaño máximo del thread pool). En situaciones de saturación, el executor debe decidir qué hacer con la nueva tarea que no puede ser ejecutada inmediatamente. La política de saturación por defecto de `ThreadPoolExecutor` (cuando se utiliza una `LinkedBlockingQueue` ilimitada como cola de trabajo, que es el caso de _fixed thread pool executor_ y _single thread pool executor_) es que la tarea se añade a la cola de espera `LinkedBlockingQueue` y espera en la cola hasta que algún hilo del executor quede disponible para ejecutarla. En este caso, nunca se produce rechazo de tareas (a menos que el executor sea terminado), ya que la cola `LinkedBlockingQueue` tiene capacidad ilimitada y puede almacenar todas las tareas que se envíen al executor, aunque haya una gran acumulación de tareas en espera.

Es importante destacar que las políticas de rechazo que vamos a ver a continuación entran en juego principalmente cuando se utilizan colas de trabajo de capacidad limitada en un `ThreadPoolExecutor`, como `ArrayBlockingQueue` o `SynchronousQueue`. Cuando se utiliza una cola de trabajo de capacidad ilimitada como `LinkedBlockingQueue`, la cola nunca se llena (en teoría), y por lo tanto, nunca se produce saturación en el sentido de que el executor no pueda aceptar más tareas. En estos casos, las tareas simplemente se acumulan en la cola esperando a ser ejecutadas, y la política de rechazo no se invoca (a menos que el executor sea terminado y se intente enviar una nueva tarea). Las políticas de rechazo se vuelven relevantes cuando se quiere limitar la cantidad de tareas en cola y controlar el comportamiento del executor en situaciones de alta carga donde la cola podría crecer indefinidamente y consumir demasiada memoria, o cuando se quiere implementar una política específica de gestión de tareas rechazadas en lugar de simplemente encolarlas indefinidamente.

Java proporciona varias políticas de rechazo predefinidas que se pueden utilizar con `ThreadPoolExecutor` mediante el método `setRejectedExecutionHandler(RejectedExecutionHandler handler)`. Las políticas de rechazo predefinidas más comunes son:

- `ThreadPoolExecutor.AbortPolicy`: Política de rechazo inmediato con excepción. Cuando se rechaza una tarea con esta política, el executor lanza una excepción `RejectedExecutionException` en el hilo que intentó enviar la tarea al executor. Esta es la política de rechazo por defecto de `ThreadPoolExecutor` cuando se utilizan colas de trabajo de capacidad limitada (como `ArrayBlockingQueue` o `SynchronousQueue`). Esta política es adecuada cuando se quiere detectar y manejar explícitamente el rechazo de tareas y detener el envío de nuevas tareas si el executor está saturado.
- `ThreadPoolExecutor.CallerRunsPolicy`: Política de ejecución en el hilo que envió la tarea. Cuando se rechaza una tarea con esta política, el executor no ejecuta la tarea en ninguno de sus hilos del thread pool. En lugar de ello, la tarea se ejecuta directamente en el hilo que envió la tarea al executor (el hilo "caller"). Esta política no descarta la tarea, sino que simplemente delega su ejecución al hilo que la envió. Esta política puede ser útil para implementar un mecanismo de control de flujo o ralentización del envío de tareas. Al ejecutar la tarea en el hilo que la envió, se ralentiza la velocidad de envío de nuevas tareas por parte de ese hilo, aliviando la carga del executor. Esta política es adecuada cuando se quiere evitar el rechazo de tareas a toda costa, aunque implique ejecutar algunas tareas de forma síncrona en el hilo que las envió y reducir el paralelismo.
- `ThreadPoolExecutor.DiscardPolicy`: Política de descarte silencioso. Cuando se rechaza una tarea con esta política, el executor simplemente descarta la tarea, sin ejecutarla y sin lanzar ninguna excepción. La tarea se pierde y nunca será ejecutada. Esta política es adecuada cuando se quiere priorizar la respuesta rápida y evitar la acumulación de tareas en espera, aceptando la posible pérdida de algunas tareas en situaciones de alta carga. Se debe utilizar con precaución, ya que puede llevar a la pérdida de información o inconsistencia en la aplicación si las tareas descartadas son importantes.
- `ThreadPoolExecutor.DiscardOldestPolicy`: Política de descarte de la tarea más antigua en cola. Cuando se rechaza una tarea con esta política, el executor descarta la tarea más antigua que se encuentra actualmente en la cola de espera (la tarea que lleva más tiempo en la cola) y, a continuación, intenta ejecutar la nueva tarea que se acaba de enviar. Esta política puede ser útil en escenarios donde se quiere mantener la cola de tareas lo más corta posible y priorizar las tareas más recientes, descartando las tareas más antiguas que llevan mucho tiempo esperando en la cola. Se debe utilizar con precaución, ya que puede llevar a la inanición de las tareas más antiguas, que podrían nunca llegar a ser ejecutadas si la carga de trabajo es persistentemente alta.

### Proyecto FixedThreadPool

En este proyecto simularemos el funcionamiento de un servidor web que procesa peticiones de varios clientes usando internamente un _fixed thread pool executor_ de como máximo 5 hilos.

**Proyecto FixedThreadPool** · [▶ Replit](https://repl.it/@PedroJoya/PR031-FixedThreadPool)

*Clases del proyecto en Moodle: `Main` · `Server` · `Task` (aquí solo está `Main`).*

```java
class Main {

    public static void main(String[] args) {
        Server server = new Server();
        for (int i = 0; i < 50; i++) {
            Task task = new Task("Task " + i);
            server.execute(task);
            try {
                // The less time you sleep the greater the thread pool size gets.
                // Try to reduce the time sleeping and see what happens to thread pool size.
                Thread.sleep(100);
            } catch (InterruptedException e) {
                return;
            }
        }
        try {
            server.shutdown();
            // Try shutdownNow instead and see what happens.
            // server.shutdownNow();
        } catch (InterruptedException exception) {
            return;
        }
        Task task = new Task("Task sent after shutdown");
        server.execute(task);
    }

}
```

Si ejecutamos el programa veremos que el servidor no puede procesar más de 5 peticiones a la vez.

---

## 8.7 Callable
### La interfaz Callable

Como vimos en la sección sobre la interfaz `Executor`, una de sus principales limitaciones es que solo permite ejecutar tareas `Runnable` que no retornan ningún valor. Para solventar esta limitación y permitir la ejecución de tareas concurrentes que devuelvan un resultado, la API de concurrencia de Java proporciona la interfaz `Callable<V>`. La interfaz `Callable<V>` es una pieza fundamental del Executor framework que amplía las posibilidades de la programación concurrente en Java, permitiendo realizar computaciones asíncronas que producen un valor de retorno.

La interfaz `Callable<T>` es una interfaz funcional parametrizada (genérica) que se utiliza para representar una computación o tarea que, a diferencia de `Runnable`, retorna un valor de un tipo específico. Al igual que `Runnable`, `Callable` define un contrato para la ejecución de tareas concurrentes, pero ampliando su funcionalidad para soportar el retorno de resultados. La interfaz `Callable<T>` contiene un único método abstracto llamado `call()`, que no recibe ningún argumento y retorna un valor de tipo `T`. El tipo `T` es el parámetro de tipo de la interfaz `Callable<T>`, y especifica el tipo de valor que la tarea `Callable` debe retornar al finalizar su ejecución.

Veamos la definición interna de la interfaz `Callable<V>`.

**Definición de la interfaz Callable**

```java
@FunctionalInterface
public interface Callable<V> {
    // Método call() que retorna un valor de tipo V y puede lanzar excepciones
    V call() throws Exception

}
```

Es importante tener en cuenta que el método `call()` de la interfaz `Callable` tiene una característica distintiva con respecto al método `run()` de `Runnable`: `call()` puede lanzar excepciones. Concretamente, `call()` está declarado para lanzar excepciones de tipo `Exception`. Esto significa que la implementación del método `call()` puede lanzar tanto _unchecked exceptions_ (como `RuntimeException` y sus subclases) como _checked exceptions_ (que deben ser declaradas en la cláusula throws del método). Esta capacidad de lanzar excepciones permite a las tareas `Callable` señalizar errores o condiciones excepcionales que ocurran durante su ejecución y propagarlos al código que las invocó.

El Executor framework proporciona un mecanismo para procesar estas excepciones lanzadas por las tareas `Callable`. Aunque la interfaz `Callable` en sí misma no define un mecanismo directo para gestionar excepciones, los executors (especialmente `ThreadPoolExecutor` y sus subclases) permiten sobrescribir el método `afterExecute()` para interceptar y procesar las excepciones lanzadas por las tareas `Callable` (y también por las tareas `Runnable`).

Por tanto, las principales diferencias entre las interfaces `Runnable` y `Callable` son:

- **Valor de retorno**: Runnable no retorna ningún valor (su método `run()` es `void`), mientras que `Callable<V>` retorna un valor de tipo `V` (su método `call()` retorna `V`). Esta es la diferencia fundamental y el principal motivo para elegir `Callable` cuando se necesita obtener un resultado de la tarea.
- **Excepciones**: `Runnable.run()` no puede lanzar _checked exceptions_, mientras que `Callable.call()` sí que puede. Esta diferencia refleja que las tareas `Callable` están diseñadas para realizar computaciones que pueden fallar y señalizar errores mediante excepciones, mientras que las tareas `Runnable` se suelen utilizar para operaciones más simples que no se espera que fallen o que gestionan los errores internamente.
- **Uso en el Executor framework**: Ambas interfaces (`Runnable` y `Callable`) se utilizan para representar tareas que se pueden ejecutar en el _Executor framework_. Sin embargo, la forma de enviar y gestionar las tareas es ligeramente diferente (veremos esto en las siguientes secciones). En general, se utiliza `Runnable` para tareas que no necesitan retornar un valor y `Callable` para tareas que sí necesitan retornar un resultado o que pueden lanzar _checked exceptions_.

De esta manera, la elección entre `Runnable` y `Callable` depende del tipo de tarea que se necesita ejecutar y de si se requiere obtener un resultado o gestionar posibles _checked exceptions_.

En las siguientes secciones, exploraremos en detalle cómo utilizar la interfaz `Callable` con el _Executor framework_ para ejecutar tareas concurrentes que retornen resultados. Veremos *ómo enviar tareas `Callable` a un executor, cómo obtener el valor de retorno de las tareas `Callable`, y cómo gestionar las excepciones que puedan ser lanzadas por las tareas `Callable.

---

## 8.8 Future
### La interfaz Future

En la sección anterior, hemos explorado la interfaz `Callable<V>`, que permite definir tareas concurrentes que retornan un valor. Para gestionar el resultado de estas tareas `Callable` y proporcionar un mecanismo para acceder a dicho resultado en un momento futuro, el _Executor framework_ de Java proporciona la interfaz `Future<V>`.

La interfaz `Future<V>` representa una tarea asíncrona que ha sido enviada a un ejecutor (normalmente una tarea `Callable`), y cuyo resultado estará disponible en algún momento posterior a la finalización de la tarea. En esencia, `Future<V>` actúa como una promesa de valor: representa el resultado futuro de una computación asíncrona.

Veamos la definición de la interfaz `Future<V>`:

**Definición de la interfaz Future**

```java
public interface Future<V> {

    // Métodos relacionados con la obtención del valor retornado
    // por la tarea asíncrona.
    V get() throws InterruptedException, ExecutionException;
    V get(long timeout, TimeUnit unit)
        throws InterruptedException, ExecutionException, TimeoutException;
    V resultNow(); // Desde Java 19
    Throwable exceptionNow(); // Desde Java 19

        // Métodos relacionados con la cancelación de la tarea asíncrona.
    boolean cancel(boolean mayInterruptIfRunning);

    // Métodos relacionados con información sobre el estado de la tarea asíncrona.
    boolean isDone();
    boolean isCancelled();
    State state(); // Desde Java 19.

}
```

El método `get()` es el método principal de la interfaz `Future<V>` para acceder al resultado de la tarea asíncrona. Cuando un hilo que ha enviado una tarea asíncrona al executor desea obtener el valor que ha retornado dicha tarea, puede llamar al método `get()` del objeto `Future<V>` que fue retornado como respuesta al envío de la tarea al executor. El comportamiento del método `get()` depende del estado de la tarea asociada al `Future` en el momento de la llamada:

- **Tarea ya finalizada con éxito**: Si, cuando se llama a `get()`, la tarea correspondiente ya ha terminado su ejecución de forma correcta (sin lanzar excepciones), el método `get()` retorna inmediatamente el valor de tipo `V` que haya sido retornado por la tarea.
- **Tarea cancelada**: Si la tarea ha sido cancelada (mediante el método `cancel()` del `Future`), el método `get()` lanza una excepción `CancellationException`.
- **Tarea aún en ejecución**: Si, cuando se llama a `get()`, la tarea correspondiente aún no ha terminado de ejecutarse, el hilo que llama al método `get()` se bloquea (entra en estado de espera). El hilo permanecerá bloqueado hasta que la tarea termine su ejecución (ya sea con éxito, con excepción o por cancelación). Una vez que la tarea concluye, el hilo se reactiva y el método `get()` retorna el resultado (o lanza una excepción, según el caso).

Si estando bloqueado el hilo que llamó a `get()` éste es interrumpido, se le lanzará la excepción `InterruptedException`.

El método `get(long timeout, TimeUnit unit)` proporciona una versión sobrecargada del método `get()` que permite especificar un tiempo máximo de espera (`timeout`) para la terminación de la tarea. Este método es útil para evitar bloqueos indefinidos en caso de que la tarea tarde demasiado en finalizar o se produzca algún problema que impida su finalización. Al igual que `get()`, `get(timeout, timeUnit)` bloquea el hilo que lo llama hasta que se cumpla una de las siguientes condiciones:

- **La tarea finaliza con éxito, con excepción o por cancelación**: En este caso, el comportamiento es similar al de `get()` (retorna el resultado, lanza `CancellationException` o `ExecutionException`, según corresponda).
- **Transcurre el tiempo máximo de espera especificado por `timeout` y `timeUnit` sin que la tarea haya finalizado**: En este caso, el método `get(timeout, timeUnit)` lanza una excepción `TimeoutException`, indicando que se ha superado el tiempo de espera máximo sin obtener un resultado de la tarea.

Otra de las funcionalidades que nos proporciona la interfaz `Future`, aparte de obtener el valor retornado por la tarea, es la poder cancelar la tarea si ya no estamos interesados en que se ejecute o termine su ejecución.

Para ello, tenemos disponible el método `cancel(boolean mayInterruptIfRunning)`, que intenta cancelar la tarea asíncrona asociada al Future. El parámetro `mayInterruptIfRunning` es un valor booleano que controla si se debe intentar interrumpir el hilo que está ejecutando la tarea en caso de que ya haya comenzado su ejecución. El método `cancel(mayInterruptIfRunning)` retorna un valor booleano que indica si la cancelación fue exitosa o no. Los posibles casos y el comportamiento este método son los siguientes:

- **Tarea ya finalizada**: Si la tarea ya ha concluido su ejecución (ya sea con éxito o con excepción), el método `cancel(mayInterruptIfRunning)` no puede cancelar la tarea (ya que ya ha terminado) y retorna `false`.
- **Tarea ya cancelada**: Si la tarea ya había sido cancelada previamente (mediante una llamada anterior a `cancel()`), el método `cancel(mayInterruptIfRunning)` no puede volver a cancelarla y retorna `false`.
- **Tarea en cola** (aún no iniciada): Si la tarea está en la cola del executor esperando a ser ejecutada (pero aún no ha comenzado su ejecución), el método `cancel(mayInterruptIfRunning)` marca la tarea como cancelada. La tarea nunca llegará a ejecutarse, y el método retorna true.
- **Tarea en ejecución**: Si la tarea está actualmente en ejecución en un hilo del thread pool del executor, el método `cancel(mayInterruptIfRunning)` realiza las siguientes acciones:
    1. Marca la tarea como cancelada.
    2. Retorna `true` (indicando que la cancelación se ha intentado).
    3. Si el parámetro `mayInterruptIfRunning` es `true`, intenta interrumpir el hilo en el que se está ejecutando la tarea (mediante la llamada al método `interrupt()` del hilo). Como se mencionó anteriormente, la interrupción de hilos en Java es cooperativa, por lo que depende de la implementación de la tarea el responder o no a la interrupción y finalizar su ejecución.
    4. Si mayInterruptIfRunning es `false`, no se intenta interrumpir el hilo, y la tarea continuará ejecutándose hasta su finalización natural (o hasta que decida comprobar el estado de cancelación y detenerse por sí misma).

Debemos tener en cuenta que una tarea ha sido marcada como cancelada, si llamamos al método `get()` del objeto para obtener su valor `Future` correspondiente se lanzará la excepción `CancellationException`.

Si queremos saber si la tarea asociada a un objeto `Future` ha sido marcada como cancelada podemos llamar a su método `isCancelled()`.

Y si queremos saber si la tarea asociada terminó su ejecución, ya sea correctamente, lanzando una excepción, o porque no llegó a ejecutarse al ser cancelada antes de poder iniciar su ejecución, podemos usar el método `isDone()`, que retorna `true` si la tarea ha finalizado su ejecución por cualquiera de las razones anteriores.

### Novedades de Java 19 en la interfaz Future

Como novedad introducida en Java 19, la interfaz `Future<V>` se ha enriquecido con nuevos métodos que proporcionan formas no-bloqueantes de obtener el resultado de una tarea asíncrona y consultar su estado. Estos métodos están diseñados para ser utilizados en situaciones específicas donde se conoce o se asume que la tarea asociada al `Future` ya ha terminado su ejecución y se desea acceder a su resultado o estado de forma inmediata, sin riesgo de bloqueo.

El método `V resultNow()` retorna el resultado de la tarea asíncrona de forma inmediata, sin bloquear el hilo que lo llama. Sin embargo, es crucial utilizar `resultNow()` solo cuando se está seguro de que la tarea asociada al `Future` ya ha terminado su ejecución con éxito (es decir, sin lanzar excepciones ni ser cancelada). Si se llama a `resultNow()` y la tarea no se ha completado aún o se completó lanzando una excepción, el método lanza una excepción `IllegalStateException`, indicando que el estado del `Future` no permite obtener el resultado en este momento.

La principal ventaja de usar `resultNow()` en lugar de `get()` cuando estamos seguros de que el resultado ya está disponible radica en que `resultNow()` no bloquea el hilo que lo llama, mientras que `get()` siempre es bloqueante, aunque la tarea ya esté completada, y el bloqueo sea muy breve, lo que suppone una pequeña sobrecarga.

En estos casos, se asume que todas las tareas ya han sido completadas previamente (por ejemplo, después de usar `invokeAll()` que espera a la finalización de todas las tareas), por lo que se puede usar `resultNow()` con seguridad.

De forma similar a `resultNow()`, el método `Throwable exceptionNow()` retorna la excepción producida por la tarea asíncrona de forma inmediata, sin bloquear el hilo que lo llama. Al igual que con `resultNow()`, es crucial utilizar `exceptionNow()` solo cuando se está seguro de que la tarea asociada al `Future` ya ha terminado su ejecución lanzando una excepción. Si se llama a `exceptionNow()` y la tarea se completó normalmente con un valor o fue cancelada, el método lanza una excepción `IllegalStateException`, indicando que no hay ninguna excepción disponible para retornar en este momento.

Por su parte, el método `State state()` proporciona una forma no-bloqueante de consultar el estado actual de la tarea asíncrona asociada al `Future`. El método `state()` retorna un objeto de tipo `Future.State`, que es un enum que representa los posibles estados de una tarea `Future`. Los valores del enum `Future.State` son:

- `RUNNING`: La tarea está actualmente en ejecución.
- `SUCCESS`: La tarea ha finalizado con éxito y ha retornado un valor.
- `FAILED`: La tarea ha finalizado con una excepción.
- `CANCELLED`: La tarea ha sido cancelada antes de iniciar o durante su ejecución.

La principal ventaja de los métodos `resultNow()` y `exceptionNow()` es que no lanzan ninguna _checked exception_ (como `InterruptedException` o `ExecutionException`). En su lugar, lanzan `IllegalStateException`, que es una _unchecked exception_, por lo que no requiere ser declarada ni capturada explícitamente.

Esta característica hace que `resultNow()` y `exceptionNow()` sean especialmente útiles en ciertos escenarios, como por ejemplo, cuando se trabaja con _streams_ de `Future` y se desea procesar los resultados de las tareas de forma funcional sin tener que lidiar con bloques `try-catch` para gestionar _checked exceptions_ dentro de las expresiones lambda o métodos de stream, algo que sí tendríamos que hacer si usáramos `get()`. Esto simplifica el código y mejora la legibilidad en estos casos.

Así, en el siguiente ejemplo, usando programación funcional obtenemos una lista con los resultados producidos por una serie de operaciones asíncronas, representadas por su correspondiente lista de futures, incluyendo en la lista solo los resultados de las operaciones que hayan finalizado satisfactoriamente (sin lanzar una excepción). Debemos tener en cuenta que para que el siguiente código sea correcto debemos asegurarnos anteriormente de que todos los futures de la lista ya han sido completados, es decir, ha finalizado la ejecución de las tareas.

**Uso de resultNow() y state() en Java 19**

```java
class Main {

    public static void main(String[] args) throws InterruptedException {
        // Record para que la operación asíncrona retorne el número y el resultado.
        record TaskResult(int number, int result){}
        // El ejecutor se cerrará solo automáticamente.
        try (var executor = Executors.newFixedThreadPool(4)) {
            // Se generan 10 números aleatorios entre -5 y 9.
            var numbers = ThreadLocalRandom.current()
                    .ints(10, -5, 10)
                    .toArray();
            System.out.printf("Numbers: %s\n", Arrays.toString(numbers));
            // Lista de tareas.
            var tasks = Arrays.stream(numbers)
                    // Para cada número se crea una tarea Callable que retorna
                    // un TaskResult con el número y el resultado de su factorial.
                    .mapToObj(number -> (Callable<TaskResult>) () -> new TaskResult(number, factorial(number)))
                    .toList();
            // Se envían todas las tareas y se espera a que se completen.
            executor.invokeAll(tasks)
                    // La lista de futures (ya completadas) se convierte en un stream.
                    .stream()
                    // Nos quedamos con las tareas que han finalizado satisfactoriamente.
                    .filter(f -> f.state() == Future.State.SUCCESS)
                    // Se extrae el resultado de la tarea, que es un TaskResult
                    .map(Future::resultNow)
                    // Se muestra cada resultado por pantalla.
                    .forEach(taskResult ->
                            System.out.printf("factorial(%d) = %d\n",
                                    taskResult.number(), taskResult.result()));
        }

    }

    // Calcula el factorial de un número o lanza una excepción si no es posible.
    private static int factorial(int number) throws InterruptedException {
        if (number < 0) throw new IllegalArgumentException("Number can't be negative");
        int factorial = 1;
        for (int i = 2; i <= number; i++) {
            factorial *= i;
            TimeUnit.MILLISECONDS.sleep(200);
        }
        return factorial;
    }
}
```

---

## 8.9 Métodos de envío de tareas en la interfaz ExecutorService
### Métodos de envío de tareas en la interfaz ExecutorService

Además de los métodos para la terminación de la ejecución que ya hemos estudiado, la interfaz `ExecutorService` define una serie de métodos para el envío de tareas al executor. Estos métodos permiten enviar tareas para su ejecución asíncrona en el thread pool del executor y obtener información sobre el estado y el resultado de la ejecución de dichas tareas:

**Definición de la interfaz ExecutorService**

```java
public interface ExecutorService extends Executor {

    // ...
    // Métodos relacionados con el envío de runnables.
    Future<?> submit(Runnable task);
    <T> Future<T> submit(Runnable task, T result);

    // Métodos relacionados con el envío de callables.
    <T> Future<T> submit(Callable<T> task);
    <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> tasks)
        throws InterruptedException;
    <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> tasks,
                                long timeout, TimeUnit unit)
    <T> T invokeAny(Collection<? extends Callable<T>> tasks)
        throws InterruptedException, ExecutionException;
    <T> T invokeAny(Collection<? extends Callable<T>> tasks,
                    long timeout, TimeUnit unit)
        throws InterruptedException, ExecutionException, TimeoutException;

}
```

A diferencia del método `execute(Runnable command)` definido en la interfaz `Executor` (que simplemente envía una tarea para su ejecución sin retornar información sobre su estado o resultado), los métodos de envío de tareas de `ExecutorService` retornan un objeto de la interfaz `Future`. Esta es la principal diferencia entre los métodos `submit()` de `ExecutorService` y el método `execute()` de `Executor`: los métodos `submit()` permiten obtener un `Future` que representa la tarea asíncrona y que puede ser utilizado para controlar la ejecución de la tarea, obtener su resultado (si lo tiene) o cancelarla. Así, la interfaz `ExecutorService` proporciona nuevas formas de enviar runnables a un executor, que, a diferencia del método `execute(runnable)` de la interfaz `Executor`, permiten obtener un Future para interactuar con la tarea asíncrona.

El primero de los métodos `submit()` para runnables es `submit(Runnable task)`. Este método envía al executor la tarea correspondiente al `Runnable` proporcionado como argumento. Dado que un Runnable no retorna ningún valor al finalizar su ejecución, el método `submit(runnable)` retorna un `Future<?>`. Este `Future<?>` representa la tarea asíncrona que se está ejecutando, y puede ser utilizado para cancelar la tarea (mediante el método `cancel()`) o para comprobar si la tarea ha finalizado (mediante los métodos `isDone()` e `isCancelled()`). Sin embargo, el objeto `Future<?>` no contendrá ningún valor útil que se pueda obtener mediante el método `get()`, ya que la tarea `Runnable` no produce ningún resultado (contendrá `null`). El uso de este método es adecuado para tareas `Runnable` que no necesitan retornar ningún valor y solo se ejecutan por sus efectos secundarios (por ejemplo, actualizar una variable compartida, realizar operaciones de E/S, etc.).

Una mejora al método `submit(runnable)` es el método `submit(Runnable task, T result)`. Este método también envía al executor la tarea correspondiente al `Runnable` proporcionado como primer argumento. Sin embargo, a diferencia del anterior, recibe un segundo argumento `result` de tipo `T`. El método `submit(runnable, T result)` retorna un `Future<T>`. En este caso, el `Future<T>` sí contendrá un valor que se puede obtener mediante el método `get()`: el valor establecido como argumento `result`. Este valor será el que se obtendrá al llamar al método `get()` del `Future<T>` cuando el `Runnable` termine de ejecutarse correctamente, sin que se haya producido una excepción durante la ejecución o sin que la tarea haya sido cancelada antes de comenzar su ejecución. El valor `result` puede ser cualquier objeto (incluido `null`) y no está relacionado con la ejecución interna del `Runnable` en sí misma. Como vemos, este método permite establecer un valor para el `Future` asociado a la tarea, aunque la tarea en sí misma (el `Runnable`) no retorne ningún valor directamente. Esto puede ser útil en situaciones donde se quiere asociar un valor predeterminado a la tarea `Runnable` para representar un resultado genérico o para facilitar la gestión de resultados en el código que espera la finalización de la tarea.

Aparte de las mejoras para el envío de _runnables_ al ejecutor, la interfaz `ExecutorService` proporciona una serie de métodos específicos para el envío al ejecutor de tareas en forma de objetos `Callable`.

El primero de los métodos `submit()` para callables es `submit(Callable<T> task)`. Este método envía al executor la tarea representada por el `Callable` proporcionado como argumento. Dado que un `Callable` sí retorna un valor al finalizar su ejecución (a través de su método `call()`), el método `submit(callable<T>)` retorna un `Future<T>`. En este caso, el `Future<T>` contendrá el valor retornado por el método `call()` del `Callable` cuando la tarea se complete exitosamente (sin excepciones ni cancelaciones). Este método `submit(callable<T>)` es el método principal para enviar tareas `Callable` a un executor y obtener el resultado de su ejecución a través del `Future<T>` retornado.

En secciones posteriores estudiaremos en detalle los otros dos métodos disponibles en la interfaz `ExecutorService` para el envío de listas de objetos `Callable`, llamados `invokeAll(Collection<? extends Callable<T>> tasks)` y `invokeAny(Collection<? extends Callable<T>> tasks)`. Estos métodos permiten enviar múltiples tareas `Callable` de forma simultánea a un executor y gestionar los resultados de la ejecución de todas o alguna de ellas.

![ExecutorService](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/242057/mod_resource/content/10/files/executorservice.png)
*Figura: ExecutorService* (imagen alojada en Moodle: hace falta tener la sesión iniciada para verla)

### Proyecto Callable

En este proyecto desarrollaremos una aplicación que calcula el factorial de 10 números distintos. Crearemos un tarea `Callable` que calcule el factorial de un número y un ejecutor con un _threadpool_ fijo de 2 hilos que lance las diez tareas y obtenga el resultado de cada una de ellas, usando objetos `Future`, y lo almacene en una lista, para finalmente mostrar todos los resultados.

**Proyecto Callable** · [▶ Replit](https://repl.it/@PedroJoya/PR032-Callable)

*Clases del proyecto en Moodle: `Main` · `Task` (aquí solo está `Main`).*

```java
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

class Main {

    public static void main(String[] args) {
        ThreadPoolExecutor fixedThreadPool =
                (ThreadPoolExecutor) Executors.newFixedThreadPool(2);
        List<Future<Integer>> futureList = new ArrayList<>();
        int[] numbers = new int[10];
        for (int i = 0; i < 10; i++) {
            numbers[i] = ThreadLocalRandom.current().nextInt(15) - 5;
            Task task = new Task(numbers[i]);
            futureList.add(fixedThreadPool.submit(task));
        }
        // Main thread can do some work here.
        // ...
        System.out.print("Results:\n");
        try {
            for (int i = 0; i < futureList.size(); i++) {
                Future<Integer> future = futureList.get(i);
                try {
                    Integer factorial = future.get();
                    System.out.printf("Task %d -> factorial(%d) = %d\n", i + 1,
                            numbers[i], factorial);
                } catch (ExecutionException e) {
                    System.out.printf("Task %d -> factorial(%d) threw an exception\n",
                            i + 1, numbers[i]);
                }
            }
        } catch (InterruptedException ignored) {
        } finally {
            fixedThreadPool.shutdown();
        }
    }

}
```

Si ejecutamos el programa veremos cómo se utiliza la interfaz `Future` para acceder a los resultados de las tareas de cálculo enviadas al ejecutor.

---

## 8.10 invokeAll()
### invokeAll()

Como vimos en el ejemplo anterior, para enviar una colección de tareas `Callable` a un executor y obtener sus resultados, podemos utilizar el método `submit(callableV)` de forma repetida, enviando cada tarea una a una y almacenando los objetos `Future<V>` retornados en una `List<Future<V>>`. Posteriormente, debemos recorrer esta lista para obtener los resultados de cada tarea individualmente. Sin embargo, la interfaz `ExecutorService` proporciona un método más eficiente y conveniente para realizar esta operación de forma conjunta con una colección de tareas `Callable`: el método `invokeAll(Collection<? extends Callable<V>> tasks)`.

El método `invokeAll(Collection<? extends Callable<V>> tasks)` recibe como argumento una colección de objetos `Callable<V>` que se desean ejecutar en el executor. El método retorna una `List<Future<V>>`. Esta lista contiene un objeto `Future<V>` por cada tarea `Callable` en la colección de entrada, y en el mismo orden en que aparecen las tareas en la colección de entrada. Cada objeto `Future<V`> en la lista representa la ejecución de la tarea `Callable<V>` correspondiente y contendrá más adelante el valor retornado por dicha tarea (cuando se complete su ejecución). De esta forma, `invokeAll()` simplifica el envío y la gestión de resultados de múltiples tareas Callable en una sola operación.

Si le pasamos `null` como `tasks` el método lanzará la excepción `NullPointerException`. Si cualquiera de las tareas enviadas es rechazada por el ejecutor, por ejemplo porque éste ya haya sido terminado, el método lanzará la excepción `RejectedExecutionException`.

Lo más importante y característico del método `invokeAll()` es que es un método **bloqueante**. Esto significa que el hilo que llama al método `invokeAll(tasks)` se bloquea (se suspende su ejecución) y espera hasta que todas las tareas de la lista proporcionada como argumento hayan finalizado su ejecución. La finalización de las tareas puede ser exitosa (retornando un valor), fallida (lanzando una excepción) o por cancelación. Solo después de que todas las tareas hayan finalizado, el método `invokeAll()` retorna y el hilo que lo llamó continúa su ejecución. Este comportamiento bloqueante es crucial para entender el uso de `invokeAll()`, ya que implica que el hilo que llama a este método no puede realizar otras tareas mientras espera a que se completen las tareas enviadas. `invokeAll()` es adecuado para escenarios donde se necesita esperar a que se completen todas las tareas de un conjunto antes de continuar con la siguiente fase de procesamiento o para obtener los resultados de todas las tareas de forma conjunta.

Es importante tener en cuenta que, si alguna de las tareas `Callable` lanza una excepción durante su ejecución, esto no interrumpe la ejecución de las demás tareas en la lista. `invokeAll()` espera a que todas las tareas finalicen, independientemente de si han tenido éxito o han fallado. Si una tarea `Callable` lanzó una excepción, cuando se intenta acceder al resultado de dicha tarea a través del método `get()` del `Future` correspondiente, se lanzará una excepción `ExecutionException`. La `ExecutionException` encapsula la excepción original lanzada por la tarea `Callable`, que puede ser obtenida mediante el método `getCause()` de `ExecutionException`. De esta forma, `invokeAll()` permite detectar y manejar las excepciones lanzadas por las tareas `Callable` individualmente al intentar obtener sus resultados.

De forma similar, si mientras el hilo está bloqueado esperando en el método `invokeAll(callableVCollection)` es interrumpido (por ejemplo, mediante una llamada al método `interrupt()` de ese hilo), se lanzará una excepción `InterruptedException`. En este caso, `invokeAll()` reacciona a la interrupción cancelando todas las tareas de la lista que aún no hayan comenzado su ejecución y aquellas que no hayan completado su ejecución en ese momento. La cancelación de las tareas se realiza intentando interrumpir los hilos del thread pool del executor que estén ejecutando las tareas (si son receptivas a la interrupción) y marcando los `Future` correspondientes a las tareas canceladas como canceladas (de forma que `Future.isCancelled()` retornará `true` para esas tareas).

Un aspecto muy importante a tener en cuenta al utilizar `invokeAll()` es que se debe evitar modificar la lista de `Callable` pasada como argumento mientras se están ejecutando las tareas en el executor (es decir, mientras el hilo está bloqueado en `invokeAll()`). Modificar la lista de callables (por ejemplo, agregar o quitar elementos) mientras `invokeAll()` está en ejecución puede llevar a resultados indeterminados y errores de concurrencia (como `ConcurrentModificationException`). La lista de callables debe considerarse inmutable durante la ejecución de `invokeAll()` para garantizar un comportamiento correcto y predecible.

Esta versión del método es adecuada para escenarios donde la completitud de los resultados es más importante que la latencia, y se tolera un tiempo de espera potencialmente largo para la finalización de las tareas. También es útil para procesamientos batch o tareas offline donde el tiempo de ejecución total no es un factor crítico y se prioriza la obtención de todos los resultados. Ideal para agregación de datos (_scatter-gather_). Por ejemplo, un servicio de viajes que consulta precios a 5 aerolíneas diferentes. El sistema necesita esperar a todas las respuestas para presentar la mejor oferta o una lista completa.

El método `invokeAll()` se encuentra sobrecargado con una versión que permite especificar un tiempo máximo de espera para la finalización de todas las tareas: `invokeAll(Collection<? extends Callable<T>> tasks, long timeout, TimeUnit unit)`. Esta sobrecarga recibe dos argumentos adicionales: `timeout` (el tiempo máximo de espera) y `unit` (la unidad de tiempo del timeout, por ejemplo, `TimeUnit.SECONDS`, `TimeUnit.MILLISECONDS`, etc.). Con esta sobrecarga, el hilo que llama a `invokeAll()` se bloqueará y esperará a que todas las tareas de la lista hayan finalizado su ejecución o hasta que transcurra el tiempo máximo especificado en el timeout, lo que ocurra primero. Si todas las tareas finalizan antes de que se alcance el timeout, `invokeAll()` retorna normalmente (como la versión sin timeout). Sin embargo, si el timeout se alcanza antes de que todas las tareas hayan finalizado, `invokeAll()` también retorna, pero antes de retornar, cancela todas las tareas de la lista que aún estén en ejecución o pendientes de ejecución. La cancelación de las tareas se realiza de la misma forma que en el caso de la interrupción del hilo (intentando interrumpir los hilos y marcando los `Future` como cancelados). Es responsabilidad del código que llama a `invokeAll()` verificar si el timeout se ha alcanzado y manejar las tareas que puedan haber sido canceladas debido al timeout (por ejemplo, reintentar su ejecución más tarde, notificar un error de timeout al usuario, etc.). Para ello, deberá verificar cada `Future` y ver si la tarea fue cancelada o no, ya que el método NO lanza una `TimeoutException`.

Esta versión del método con timeout es adecuado para escenarios donde la latencia es crítica y se prefiere cancelar las tareas que no se completen dentro del timeout para evitar retrasos en el procesamiento general. También es útil para protegerse contra posibles problemas de rendimiento o bloqueos en la ejecución de las tareas, estableciendo un límite de tiempo razonable para su finalización.

Por tanto, el método `invokeAll()` ofrece varias ventajas principales en comparación con el envío individual de tareas `Callable` mediante llamadas repetidas a `submit()`:

- **Envío conjunto de múltiples tareas**: `invokeAll()` permite enviar una colección completa de tareas `Callable` al executor en una sola llamada, simplificando el código y reduciendo la sobrecarga asociada al envío individual de tareas.
- **Ejecución bloqueante y espera conjunta de resultados**: `invokeAll()` bloquea el hilo que lo llama hasta que todas las tareas hayan finalizado, facilitando la sincronización y la espera de resultados de un conjunto de tareas. Esto es especialmente útil cuando se necesita procesar los resultados de todas las tareas de forma conjunta o continuar la ejecución solo después de que todas las tareas hayan finalizado.
- **Atomicidad** (en cierto sentido): Aunque `invokeAll()` no garantiza la atomicidad de la ejecución de las tareas en sí mismas, sí proporciona una cierta atomicidad en el envío y la espera de resultados de todo el conjunto de tareas. O bien todas las tareas se envían y se espera a que finalicen (o se alcance el timeout), o bien se produce una excepción (`NullPointerException`, `RejectedExecutionException`, `InterruptedException`) y ninguna tarea se ejecuta (o se cancelan las que ya se estaban ejecutando en caso de interrupción o timeout). Esto simplifica el manejo de errores y garantiza una mayor coherencia en la ejecución de conjuntos de tareas.

Estas ventajas hacen que `invokeAll()` sea una opción más eficiente y conveniente que el envío individual de tareas con `submit()` cuando se necesita ejecutar un conjunto de tareas `Callable` de forma simultánea y esperar a que todas (o la mayoría) finalicen para continuar con el procesamiento.

### Proyecto InvokeAll

En este proyecto desarrollaremos una aplicación similar a la del proyecto anterior, en la que se calcula el factorial de 10 números distintos. Crearemos un tarea `Callable` que calcule el factorial de un número y un ejecutor con un _threadpool_ fijo de 2 hilos que lance las diez tareas y obtenga el resultado de cada una de ellas, usando objetos `Future`, y lo almacene en una lista, para finalmente mostrar todos los resultados.

**Proyecto InvokeAll** · [▶ Replit](https://repl.it/@PedroJoya/PR033-InvokeAll)

*Clases del proyecto en Moodle: `Main` · `Task` (aquí solo está `Main`).*

```java
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

class Main {

    public static void main(String[] args) {
        ThreadPoolExecutor fixedThreadPool =
                (ThreadPoolExecutor) Executors.newFixedThreadPool(2);
        List<Task> tasks = new ArrayList<>();
        int[] numbers = new int[10];
        for (int i = 0; i < 10; i++) {
            numbers[i] = ThreadLocalRandom.current().nextInt(15) - 5;
            tasks.add(new Task(numbers[i]));
        }
        try {
            List<Future<Integer>> futureList =
                fixedThreadPool.invokeAll(tasks, 2, TimeUnit.SECONDS);
            System.out.print("Results:\n");
            for (int i = 0; i < futureList.size(); i++) {
                // This get returns inmediately.
                Future<Integer> future = futureList.get(i);
                try {
                    Integer factorial = future.get();
                    System.out.printf("Task %d -> factorial(%d) = %d\n", i + 1,
                            numbers[i], factorial);
                } catch (ExecutionException e) {
                    System.out.printf("Task %d -> factorial(%d) threw an exception\n",
                            i + 1, numbers[i]);
                } catch (CancellationException e) {
                    System.out.printf("Task %d -> factorial(%d) was cancelled\n",
                            i + 1, numbers[i]);
                }
            }
        } catch (InterruptedException ignored) {
        } finally {
            fixedThreadPool.shutdown();
        }
    }

}
```

Si ejecutamos el programa veremos cómo se envían al ejecutor todas la tareas de cálculo de una vez y el hilo principal queda bloqueado hasta que todas hayan terminado.

---

## 8.11 invokeAny()
### invokeAny()

Una de las estrategias específicas de resolución de problemas con programación concurrente consiste en ejecutar simultáneamente varias tareas que resuelven el mismo problema pero utilizando diferentes enfoques o algoritmos, y **quedarnos con el resultado de la primera tarea que lo resuelva exitosamente** (sin lanzar una excepción). Esta estrategia es útil en situaciones donde existen múltiples formas de resolver un problema, pero *no se conoce a priori cuál será la más rápida o eficiente en un caso particular, o cuando se quiere aumentar la probabilidad de obtener una respuesta válida rápidamente redundando en la ejecución de varias tareas en paralelo. Por ejemplo, podríamos querer ordenar un array utilizando diferentes algoritmos de ordenación en paralelo y quedarnos con el resultado del algoritmo que termine primero.

Para implementar esta estrategia en Java utilizando el executor framework, debemos agrupar los objetos `Callable` correspondientes a las distintas tareas (cada una resolviendo el mismo problema con un enfoque diferente) en una lista de tareas (`List<Callable<V>>`) y enviar dicha lista al executor mediante el método `invokeAny(Collection<? extends Callable<V>> tasks)`.

El método `invokeAny(Collection<? extends Callable<V>> tasks)` de la interfaz `ExecutorService` recibe una lista de tareas `Callable`, inicia la ejecución de todas ellas en el thread pool del executor y retorna el resultado de la primera tarea que finalice exitosamente (es decir, que retorne un valor sin lanzar una excepción). **En el momento en que una tarea finaliza exitosamente, el método `invokeAny()` inmediatamente retorna el resultado de esa tarea y automáticamente cancela todas las demás tareas** que aún estén en ejecución o pendientes de ejecución en el executor. La cancelación de las tareas se realiza marcando como interrumpidos los hilos del thread pool del executor que estén ejecutando esas tareas (si son receptivas a la interrupción).

Al igual que `invokeAll()`, el método `invokeAny(callableList)` es un método bloqueante. Esto significa que **el hilo que llama al método `invokeAny(callableList)` se bloquea** (se suspende su ejecución) y espera hasta que ocurra uno de los siguientes eventos:

- Que alguna tarea de la lista finalice exitosamente (retornando un valor sin excepción). En este caso, `invokeAny()` retorna inmediatamente el resultado de esa tarea y cancela las demás tareas.
- Que todas las tareas de la lista finalicen lanzando una excepción. En este caso, `invokeAny()` lanza una excepción `ExecutionException` (indicando que ninguna tarea tuvo éxito) y no retorna ningún valor.

El hilo que llama a `invokeAny(callableList)` permanece bloqueado hasta que se produzca uno de estos dos escenarios. Este comportamiento bloqueante es esencial para entender el uso de `invokeAny()`, ya que implica que el hilo que llama a este método no puede realizar otras tareas mientras espera a que alguna tarea tenga éxito o todas fallen. `invokeAny()` es adecuado para escenarios donde se necesita obtener el primer resultado válido de un conjunto de tareas lo antes posible, y no es necesario esperar a que todas las tareas finalicen o obtener resultados de todas ellas.

Es crucial manejar la excepción `ExecutionException` al llamar a `invokeAny()` para detectar y gestionar la situación en la que ninguna tarea tuvo éxito, y tomar las medidas adecuadas (por ejemplo, notificar un error al usuario, reintentar la operación con otros enfoques, etc.).

Es fundamental recordar que, a diferencia de los métodos `submit()` e `invokeAll()`, **el método `invokeAny(callableList)` no retorna un objeto de la interfaz `Future`**. En lugar de ello, `invokeAny()` retorna directamente un valor del tipo `V`, que corresponde al tipo genérico `V` declarado en la interfaz `Callable<V>` de las tareas enviadas. Este valor retornado es el resultado de la primera tarea que finaliza exitosamente. Esta diferencia en el tipo de retorno es clave para distinguir `invokeAny()` de los otros métodos de envío de tareas de `ExecutorService` y refleja su propósito específico de obtener el primer resultado válido directamente, sin necesidad de gestionar objetos `Future` individualmente.

La interfaz `ExecutorService` proporciona una versión sobrecargada del método `invokeAny()` que permite especificar un tiempo máximo de espera para que alguna tarea finalice exitosamente: `invokeAny(Collection<? extends Callable<T>> tasks, long timeout, TimeUnit unit)`. Esta sobrecarga recibe dos argumentos adicionales: `timeout` (el tiempo máximo de espera) y `unit` (la unidad de tiempo del timeout, por ejemplo, `TimeUnit.SECONDS`, `TimeUnit.MILLISECONDS`, etc.). Con esta sobrecarga, el hilo que llama a `invokeAny()` se bloqueará y esperará hasta que ocurra uno de los siguientes eventos:

- Que alguna tarea de la lista finalice exitosamente (retornando un valor sin excepción) antes de que se alcance el timeout. En este caso, `invokeAny()` retorna inmediatamente el resultado de esa tarea y cancela las demás tareas.
- Que transcurra el tiempo máximo especificado en el timeout sin que ninguna tarea haya finalizado exitosamente. En este caso, `invokeAny()` lanza una excepción `TimeoutException` (indicando que se superó el timeout sin obtener un resultado exitoso) y cancela las tareas que aún estén en ejecución.
- Que todas las tareas de la lista finalicen lanzando una excepción (incluso antes de que se alcance el timeout). En este caso, `invokeAny()` lanza una excepción `ExecutionException` (como en la versión sin timeout, indicando que ninguna tarea tuvo éxito) y no retorna ningún valor.

El hilo que llama a `invokeAny(callableList, timeout, timeUnit)` permanece bloqueado hasta que se produzca uno de estos tres escenarios. Es responsabilidad del código que llama a `invokeAny()` manejar las posibles excepciones `ExecutionException` y `TimeoutException` y responder adecuadamente a las diferentes situaciones (éxito, fallo general, timeout).

La elección entre utilizar la versión de `invokeAny()` con timeout o la versión sin timeout depende de las necesidades de control de tiempo de espera y tolerancia a retrasos en la obtención del primer resultado exitoso en el contexto de la aplicación. En general, la versión con timeout es adecuado para escenarios donde la latencia en la obtención del primer resultado válido es crítica y se prefiere abandonar la búsqueda y notificar un timeout si no se encuentra un resultado exitoso dentro del tiempo límite, mientras que la versión sin timeout es adecuada para escenarios donde la obtención de un resultado válido es prioritario frente a la latencia, y se asume que al menos una de las tareas eventualmente tendrá éxito (o se quiere esperar indefinidamente hasta que esto ocurra). También es útil cuando no se espera que las tareas se demoren excesivamente o se produzcan bloqueos que impidan la obtención de un resultado exitoso en un tiempo razonable.

El caso de uso principal de `invokeAny()` es la llamada a servicios redundantes: imagine un sistema que necesita validar una dirección IP geográfica. Puede consultar tres servicios externos simultáneamente (GeoIP Service A, B y C). No importa cuál responda, solo importa la respuesta más rápida.

### Proyecto InvokeAny

En este proyecto vamos a desarrollar una aplicación para la autenticación de un usuario en el sistema. La comprobación se llevará a cabo mediante dos métodos: comprobación sobre una base de datos local y comprobación sobre una base de datos remota. En realidad, en cuanto una de las dos autenticaciones tengan éxito y nos indique que el usuario es un usuario registrado en el sistema, el resultado de la otra comprobación no nos será de interés, y de hecho será cancelada. Finalmente mostraremos por pantalla el método que ha autenticado al usuario, si es que alguno lo ha hecho. Si ninguno lo ha hecho, se mostrará un mensaje de que el usuario no se ha autenticado.

**Proyecto InvokeAny** · [▶ Replit](https://repl.it/@PedroJoya/PR034-InvokeAny)

*Clases del proyecto en Moodle: `Main` · `AuthenticationSystem` · `LocalDatabase` · `RemoteDatabase` · `AuthenticationTask` (aquí solo está `Main`).*

```java
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadPoolExecutor;

class Main {

    public static void main(String[] args) {
        String username = "username";
        String password = "password";
        RemoteDatabase remoteDatabase = new RemoteDatabase();
        LocalDatabase localDatabase = new LocalDatabase();
        AuthenticationTask remoteDatabaseTask =
            new AuthenticationTask(remoteDatabase, username, password);
        AuthenticationTask localDatabaseTask =
            new AuthenticationTask(localDatabase, username, password);
        List<AuthenticationTask> tasks = new ArrayList<>();
        tasks.add(remoteDatabaseTask);
        tasks.add(localDatabaseTask);
        ThreadPoolExecutor fixedThreadPoolExecutor =
                (ThreadPoolExecutor) Executors.newFixedThreadPool(2);
        try {
            AuthenticationSystem authenticationSystem =
                fixedThreadPoolExecutor.invokeAny(tasks);
            System.out.printf("User authenticated by %s\n",
                            authenticationSystem.getName());
        } catch (InterruptedException ignored) {
        } catch (ExecutionException e) {
            System.out.print("User not authenticated\n");
        } finally {
            fixedThreadPoolExecutor.shutdown();
        }
    }

}
```

---

## 8.12 ThreadFactory
### ThreadFactory

Si bien los executors proporcionan una forma conveniente de gestionar la ejecución de tareas en thread pools, en ocasiones puede ser necesario personalizar la forma en que los executors crean los hilos cuando es necesario aumentar el tamaño del thread pool o crear nuevos hilos para ejecutar tareas. Para lograr esta personalización en la creación de hilos, el executor framework proporciona la interfaz `ThreadFactory`. Esta interfaz permite definir una factoría de hilos personalizada que el executor utilizará cada vez que necesite crear un nuevo hilo.

La interfaz `ThreadFactory` se puede proporcionar al executor de diferentes maneras, dependiendo del tipo de executor y de cómo se cree:

- **A través del constructor del executor**: Algunos tipos de executors, como `ThreadPoolExecutor`, ofrecen constructores que reciben un objeto `ThreadFactory` como argumento.
- **A través de métodos estáticos factoría de la clase `Executors`**: La clase `Executors` proporciona métodos estáticos factoría para crear tipos comunes de executors (como `newFixedThreadPool()`, `newCachedThreadPool()`, etc.). Algunos de estos métodos factoría aceptan un argumento `ThreadFactory` para personalizar la creación de hilos.
- **A través del método `setThreadFactory(ThreadFactory threadFactory)` del executor**: Algunos tipos de executors, especialmente `ThreadPoolExecutor`, proporcionan un método `setThreadFactory(ThreadFactory threadFactory)` que permite establecer o reemplazar la factoría de hilos utilizada por el executor después de su creación. Es importante tener en cuenta que no todos los tipos de executors ofrecen este método `setThreadFactory()`, siendo más común encontrarlo en `ThreadPoolExecutor` y sus subclases.

`ThreadFactory` es una interfaz funcional, lo que significa que define un único método abstracto: `newThread(Runnable runnable)`. Este método es el método clave de la interfaz `ThreadFactory` y define la lógica de creación de nuevos hilos personalizada. El método recibe como argumento el `Runnable` que representa la tarea que debe ejecutar el hilo. La implementación de `newThread(runnable)` debe construir y retornar un nuevo objeto `Thread` que ejecute el `Runnable` proporcionado cuando se inicie el hilo (mediante el método `start()` del `Thread`). De esta forma, al proporcionar una implementación personalizada de `ThreadFactory` a un executor, se controla completamente el proceso de creación de nuevos hilos por parte del executor.

Al implementar la interfaz `ThreadFactory`, se puede personalizar diversos aspectos de la creación de hilos, como por ejemplo:

- **Establecer una política de nombres para los hilos**: Se puede asignar nombres descriptivos a los hilos creados por la factoría, facilitando la identificación y el seguimiento de los hilos en herramientas de monitorización y depuración. Por ejemplo, se podría asignar un nombre base común a todos los hilos creados por una factoría específica, seguido de un número secuencial para distinguirlos individualmente. Asignar nombres que reflejen el propósito del pool (ej. OrderProcessing-Worker-1, PaymentGateway-Worker-3) permite identificar inmediatamente qué subsistema está consumiendo CPU o bloqueado.
- **Establecer prioridades para los hilos**: Se puede asignar prioridades específicas a los hilos creados por la factoría (mediante el método `Thread.setPriority()`), influyendo en la planificación de la ejecución de los hilos por parte del sistema operativo. Por ejemplo, se podrían asignar prioridades más altas a los hilos que ejecutan tareas críticas o urgentes, y prioridades más bajas a los hilos que ejecutan tareas menos importantes o en segundo plano, para asegurar que no compitan igualitariamente en situaciones de alta carga.
- **Hilos Daemon:** Configurar hilos como demonios (`setDaemon(true)`) si se desea que el pool no impida el cierre de la JVM (útil para servicios accesorios de monitoreo).
- **Configurar el `ThreadGroup` de los hilos**: Se puede asignar los hilos creados a un `ThreadGroup` específico (mediante el constructor `Thread(ThreadGroup group, Runnable target, String name)`), permitiendo gestionar los hilos de forma grupal (por ejemplo, interrumpir o modificar la prioridad de todos los hilos de un mismo grupo simultáneamente).
- **Establecer handlers de excepciones no capturadas para los hilos**: Se puede configurar un handler de excepciones no capturadas personalizado para los hilos creados por la factoría (mediante el método `Thread.setUncaughtExceptionHandler()`), permitiendo registrar o manejar las excepciones no capturadas que se produzcan en la ejecución de las tareas de forma centralizada y personalizada. Aunque los Future capturan excepciones dentro de las tareas, los errores del propio hilo (error de la JVM, StackOverflow fuera de la tarea) pueden ser registrados aquí.

**Uso de ThreadFactory en la creación de un cachedThreadPool**

```java
ThreadPoolExecutor cachedThreadPoolExecutor =
    (ThreadPoolExecutor) Executors.newCachedThreadPool(new ThreadFactory() {
            @Override
            public Thread newThread(Runnable runnable) {
                Thread thread = new Thread(runnable);
                // Customize thread
                // ...
                return thread;
            }
    });
```

Por tanto, el uso de `ThreadFactory` para personalizar la creación de hilos en executors ofrece varias ventajas principales:

- **Flexibilidad y control total sobre la creación de hilos**: ThreadFactory proporciona completo control sobre cómo se crean los hilos por parte del executor, permitiendo adaptar la creación de hilos a las necesidades específicas de la aplicación o del entorno de ejecución.
- **Mejora en la gestión y monitorización de hilos**: La personalización de nombres, prioridades, `ThreadGroup` y handlers de excepciones de los hilos creados por la factoría facilita la gestión, monitorización y depuración de los hilos en aplicaciones concurrentes complejas. Así, el suo de nombres descriptivos permiten identificar fácilmente los hilos en herramientas de monitorización, la configuración de `ThreadGroup` permite gestionar grupos de hilos de forma coordinada, y la configuración de handlers de excepciones permite manejar errores no capturados de forma centralizada.
- **Adaptación a diferentes entornos de ejecución**: `ThreadFactory` permite adaptar la creación de hilos a diferentes entornos de ejecución o plataformas, teniendo en cuenta características específicas del entorno, como limitaciones de recursos, políticas de seguridad o configuraciones específicas del sistema operativo.

Estas ventajas hacen que ThreadFactory sea una herramienta potente y útil para personalizar y optimizar la creación de hilos en aplicaciones concurrentes que utilizan el executor framework, especialmente en escenarios complejos o críticos donde se requiere un control fino sobre la gestión de hilos.

---

## 8.13 RejectedExecutionHandler
### Controlar las tareas rechazadas por el ejecutor

Cuando deseamos finalizar la ejecución de un executor, utilizamos sus métodos `shutdown()` o `shutdownNow()` para indicarle que debe concluir su ejecución de forma ordenada o inmediata, respectivamente. Una vez que se llama a `shutdown()` o `shutdownNow()`, el executor entra en un estado de "finalización" y deja de aceptar nuevas tareas que se le intenten enviar para su ejecución.

Si intentamos enviar una tarea al executor después de haberle informado de que debe terminarse (es decir, después de llamar al método `shutdown()` o `shutdownNow()`), dicha tarea es rechazada por el executor. Por defecto, cuando un executor rechaza una tarea, la llamada al método con el que se ha enviado la tarea (por ejemplo, `execute()`, `submit()`, `invokeAll()`, `invokeAny()`) lanzará una excepción `RejectedExecutionException`. Esta excepción señala que la tarea no pudo ser aceptada para su ejecución por el executor debido a que ya se encuentra en proceso de finalización y no acepta nuevas tareas.

Sin embargo, este comportamiento por defecto (lanzar `RejectedExecutionException`) puede ser personalizado en `ThreadPoolExecutor` mediante el uso de la interfaz `RejectedExecutionHandler`. La clase `ThreadPoolExecutor` proporciona un mecanismo para personalizar la respuesta ante el hecho de que una tarea sea rechazada. En lugar de simplemente lanzar la excepción `RejectedExecutionException` cuando se rechaza una tarea, `ThreadPoolExecutor` permite delegar el manejo del rechazo a un objeto de una clase que implemente la interfaz `RejectedExecutionHandler`. Para ello, podemos proporcionar al executor un objeto `RejectedExecutionHandler`, ya sea a través del constructor de `ThreadPoolExecutor` o a través del método `setRejectedExecutionHandler(rejectedExecutionHandler)` del executor.

`RejectedExecutionHandler` es una interfaz funcional, lo que significa que define un único método abstracto: `rejectedExecution(Runnable runnable, ThreadPoolExecutor executor)`. Este método es el método clave de la interfaz `RejectedExecutionHandler` y define la lógica de manejo de tareas rechazadas personalizada. El método recibe dos argumentos: el objeto `Runnable` correspondiente a la tarea que ha sido rechazada por el executor, y una referencia al propio ejecutor `ThreadPoolExecutor` que ha rechazado la tarea. La implementación de `rejectedExecution(runnable, threadPoolExecutor)` debe definir la acción a realizar cuando una tarea es rechazada. En este método, se puede implementar cualquier lógica de manejo del rechazo que sea adecuada para la aplicación.

De igual forma, cuando un sistema concurrente alcanza su capacidad máxima (cola llena e hilos máximos ocupados), debe tomar una decisión sobre qué hacer con el exceso de carga. Esta lógica se delega al `RejectedExecutionHandler`. Elegir la política incorrecta puede llevar a pérdida de datos silenciosa o a colapsos en cascada.

### Estrategias de manejo de rechazo

Existen diversas estrategias que se pueden implementar en el método `rejectedExecution(Runnable runnable, ThreadPoolExecutor executor)` de un `RejectedExecutionHandler` personalizado, dependiendo de las necesidades de la aplicación y de cómo se quiera gestionar el rechazo de tareas. La propia clase `ThreadPoolExecutor` proporciona algunas implementaciones predefinidas de `RejectedExecutionHandler` como clases estáticas anidadas, que representan estrategias comunes de manejo de rechazo.

#### `ThreadPoolExecutor.AbortPolicy` (política de abortar)

Esta es la política de rechazo por defecto de `ThreadPoolExecutor`. Su implementación de `rejectedExecution()` simplemente lanza una excepción `RejectedExecutionException`. El productor recibe un error inmediato.

Esta política es adecuada cuando se quiere señalar explícitamente el rechazo de la tarea mediante una excepción y detener el procesamiento en caso de rechazo. Ideal para sistemas transaccionales donde la pérdida de una tarea debe ser notificada y manejada explícitamente.

Es la única política que garantiza que el llamador se entere del rechazo.

#### `ThreadPoolExecutor.CallerRunsPolicy` (política de ejecutar en el hilo llamador)

Esta política ejecuta la tarea rechazada directamente en el hilo que llamó al método `execute()` (o `submit()`, etc.). Es decir, en lugar de rechazar la tarea, se ejecuta de forma síncrona en el hilo llamador.

Esta política evita perder tareas rechazadas y puede ser útil en situaciones donde se prefiere ralentizar el ritmo de envío de tareas en lugar de rechazarlas, proporcionando un mecanismo de control de flujo implícito.

Esta política implementa una forma natural de contrapresión. Al obligar al productor a ejecutar la tarea, este se ocupa y deja de enviar nuevas tareas al pool durante ese tiempo. Esto da un respiro al pool para drenar su cola.

Sin embargo, si el hilo llamador también está involucrado en otras tareas o operaciones críticas, ejecutar la tarea rechazada en ese hilo podría afectar su rendimiento o capacidad de respuesta. Si el productor es un hilo crítico (como el hilo de I/O de un servidor web o el Event Dispatch Thread de una GUI), bloquearlo ejecutando una tarea pesada puede degradar severamente la latencia de toda la aplicación o causar timeouts en las conexiones de red.

#### `ThreadPoolExecutor.DiscardPolicy` (política de descartar)

Esta política simplemente descarta silenciosamente la tarea rechazada sin realizar ninguna acción adicional. Su implementación de `rejectedExecution()` está vacía (no hace nada).

Esta política es adecuada cuando se tolera la pérdida de tareas rechazadas y se prefiere mantener el rendimiento del executor descartando tareas en lugar de ralentizarlo o generar excepciones. Por ejemplo, en sistemas de logging o monitorización donde se pueden perder algunos eventos sin afectar la funcionalidad principal.

Solo aceptable en situaciones donde la pérdida de datos es irrelevante, como en el registro de logs no críticos o estadísticas de muestreo.

#### `ThreadPoolExecutor.DiscardOldestPolicy` (política de descartar la tarea más antigua)

Esta política descarta la tarea más antigua que se encuentra en la cola de espera del executor y luego intenta reenviar la tarea rechazada al executor. Si el executor todavía está saturado y rechaza nuevamente la tarea, esta política vuelve a intentar descartar la tarea más antigua y reenviar la tarea rechazada, y así sucesivamente.

Esta política intenta priorizar las tareas más recientes y descartar las tareas más antiguas en caso de saturación del executor. Sin embargo, puede llevar a pérdida de tareas antiguas y no garantiza que la tarea rechazada sea finalmente aceptada si el executor permanece saturado.

Si se utiliza con una PriorityBlockingQueue, esta política descartará la tarea de _mayor prioridad_, lo cual suele ser lo opuesto a lo deseado.

### Implementación de políticas personalizadas

En escenarios de producción complejos, las políticas estándar pueden ser insuficientes. Por ejemplo, es posible que se desee bloquear al productor (esperar a que haya espacio) en lugar de rechazar o ejecutar, o quizás persistir la tarea fallida en una base de datos secundaria.

Además de estas políticas predefinidas, se pueden implementar estrategias de manejo de rechazo completamente personalizadas en el método `rejectedExecution()`, adaptadas a las necesidades específicas de la aplicación. Por ejemplo, se podría:

- Almacenar las tareas rechazadas en una cola separada para reintentar su ejecución posteriormente (con un mecanismo de reintento con retardo o backoff).
- Enviar las tareas rechazadas a otro executor de reserva (por ejemplo, un executor más grande o con mayor capacidad).
- Notificar a un sistema de monitorización o alerta sobre el rechazo de tareas para detectar posibles problemas de rendimiento o saturación del sistema.
- Registrar un mensaje de log o traza indicando que la tarea fue rechazada.
- Intentar reenviar la tarea al executor (con precaución para evitar bucles infinitos de rechazo).
- Lanzar una excepción diferente a `RejectedExecutionException` para señalar el rechazo de la tarea.

Si hemos proporcionado al executor un objeto `RejectedExecutionHandler`, cuando el executor rechace una tarea, no lanzará la excepción `RejectedExecutionException` por defecto, sino que llamará al método `rejectedExecution(runnable, threadPoolExecutor)` del `RejectedExecutionHandler` configurado, pasándole como argumentos la tarea rechazada y él mismo como executor como argumentos. De esta forma, se delega el control del manejo del rechazo a la implementación personalizada de `RejectedExecutionHandler`.

Una implementación común pero arriesgada es intentar poner la tarea en la cola usando métodos bloqueantes (queue.put()) dentro del handler.

**Ejemplo de política personalizada que puede producir deadlocks**

```java
// Ejemplo conceptual - ¡CUIDADO CON DEADLOCKS!
public void rejectedExecution(Runnable r, ThreadPoolExecutor e) {
    try {
        e.getQueue().put(r); // Bloquea hasta que haya espacio
    } catch (InterruptedException ex) {... }
}
```

Si bien esto parece resolver el problema de rechazo, puede causar _deadlocks_ si las tareas dentro del pool dependen de la sumisión de nuevas tareas (o de la intervención del hilo productor) para progresar. Si el pool está lleno de tareas esperando, y el productor se bloquea intentando meter una nueva, el sistema se detiene. Expertos sugieren usar semáforos externos o colas limitadas personalizadas para controlar la tasa de ingreso antes de llegar al executor.

### Proyecto RejectedExecutionHandler

Este proyecto es similar al proyecto FixedThreadPool que estudiamos anteriormente, pero se usará un objeto `ThreadFactory` para que el ejecutor cree sus hilos y un objeto `RejectedExecutionHandler` para tratar las tareas que hayan sido rechazadas por haber sido enviadas después de que el el servidor se haya terminado.

**Proyecto RejectedExecutionHandler** · [▶ Replit](https://repl.it/@PedroJoya/PR035-RejectedExecutionHandler)

*Clases del proyecto en Moodle: `Main` · `Server` · `Task` (aquí solo está `Main`).*

```java
class Main {

    public static void main(String[] args) {
        Server server = new Server();
        for (int i = 0; i < 50; i++) {
            Task task = new Task("Task " + i);
            server.execute(task);
            try {
                // The less time you sleep the greater the thread pool size gets.
                // Try to reduce the time sleeping and see what happens to thread pool size.
                Thread.sleep(100);
            } catch (InterruptedException e) {
                return;
            }
        }
        try {
            // server.shutdown();
            // Try shutdownNow instead and see what happens.
            server.shutdownNow();
        } catch (InterruptedException exception) {
            return;
        }
        Task task = new Task("Task sent after shutdown");
        server.execute(task);
    }

}
```

---

## 8.14 ScheduledThreadPoolExecutor
### ScheduledThreadPoolExecutor

Como hemos visto en las secciones anteriores, el _Executor framework_ proporciona la clase `ThreadPoolExecutor` para ejecutar tareas `Callable` y `Runnable` utilizando un grupo de hilos gestionado por el executor, liberándonos de la complejidad de la creación y gestión manual de hilos. Cuando se envía una tarea a un `ThreadPoolExecutor`, ésta se ejecuta lo antes posible, en cuanto haya un hilo disponible en el thread pool y la tarea sea seleccionada por el planificador del executor. Sin embargo, en muchas ocasiones este comportamiento de ejecución inmediata no es el más adecuado o deseado. A menudo, se necesita planificar la ejecución de tareas para que se ejecuten en un momento específico en el futuro, o de forma periódica a intervalos regulares. Para satisfacer estas necesidades de planificación de tareas, el Executor framework proporciona la interfaz `ScheduledExecutorService` y su implementación principal, la clase `ScheduledThreadPoolExecutor`.

Para este cometido de planificación de tareas, el Executor framework pone a nuestra disposición la interfaz `ScheduledExecutorService`, que extiende la interfaz `ExecutorService`, heredando toda su funcionalidad de gestión de thread pools y ejecución de tareas, pero añadiendo métodos específicos para planificar cuándo queremos que se ejecute una tarea (con un retardo inicial) aproximadamente, e incluso que ésta se ejecute de forma periódica a intervalos regulares.

Veamos la definición de la interfaz `ScheduledExecutorService`:

**Definición de la interfaz ScheduledExecutorService**

```java
public interface ScheduledExecutorService extends ExecutorService {

    // Métodos para retrasar un determinado tiempo la ejecución
    // de una tarea en el ejecutor.
    public ScheduledFuture<?> schedule(Runnable command, long delay, TimeUnit unit);
    public <V> ScheduledFuture<V> schedule(Callable<V> callable, long delay,
                                        TimeUnit unit);

    // Métodos para planificar la ejecución periódica de una tarea
    // en el ejecutor.
    public ScheduledFuture<?> scheduleAtFixedRate(Runnable command, long initialDelay,
                                                long period, TimeUnit unit);
    public ScheduledFuture<?> scheduleWithFixedDelay(Runnable command, long initialDelay,
                                                    long delay, TimeUnit unit);

}
```

La clase `ScheduledThreadPoolExecutor` es la implementación principal de la interfaz `ScheduledExecutorService` en el executor framework. `ScheduledThreadPoolExecutor` extiende la clase `ThreadPoolExecutor`, por lo que hereda toda su funcionalidad de gestión de thread pools, reutilización de hilos, configuración de tamaño del pool, etc. Además, `ScheduledThreadPoolExecutor` implementa la interfaz `ScheduledExecutorService`, añadiendo la funcionalidad de planificación de tareas (ejecución con retardo y ejecución periódica) definida en esta interfaz. Por tanto, `ScheduledThreadPoolExecutor` combina las capacidades de gestión de thread pools de `ThreadPoolExecutor` con las capacidades de planificación de tareas de `ScheduledExecutorService` en una única clase, proporcionando una solución completa y flexible para la ejecución de tareas concurrentes planificadas.

Esta clase `ScheduledThreadPoolExecutor` ofrece distintos constructores sobrecargados, que nos permiten configurar varios aspectos del executor, de forma similar a `ThreadPoolExecutor`, como por ejemplo:

- `corePoolSize`: El número mínimo de hilos que se *mantendrán activos en el thread pool del executor.
- `ThreadFactory`: Un objeto `ThreadFactory` personalizado para controlar la creación de hilos por parte del executor.
- `RejectedExecutionHandler`: Un objeto `RejectedExecutionHandler` personalizado para manejar las tareas que son rechazadas por el executor (por ejemplo, cuando el executor está en proceso de finalización y deja de aceptar nuevas tareas).

No todos los constructores de `ScheduledThreadPoolExecutor` permiten configurar todos estos parámetros. Algunos constructores permiten especificar algunos de ellos (como el `corePoolSize`), mientras que otros utilizan valores por defecto para los parámetros no especificados. Es importante consultar la documentación de la API de `ScheduledThreadPoolExecutor` para conocer los constructores disponibles y los parámetros que se pueden configurar en cada uno de ellos.

**Constructor de ScheduledThreadPoolExecutor**

```java
public class ScheduledThreadPoolExecutor extends ThreadPoolExecutor
    implements ScheduledExecutorService {
    public ScheduledThreadPoolExecutor(int corePoolSize) {
        super(corePoolSize, Integer.MAX_VALUE,
            DEFAULT_KEEPALIVE_MILLIS, MILLISECONDS,
            new DelayedWorkQueue());
    }
    // ...
}
```

Como vemos en el constructor de `ScheduledThreadPoolExecutor`, las tareas se mantienen en un tipo especial de `BlockingQueue<Runnable>` llamada `DelayedWorkQueue`. `DelayedWorkQueue` es una cola de prioridad especializada diseñada para almacenar y gestionar tareas planificadas con retardo o ejecución periódica. A diferencia de las colas de espera tradicionales, `DelayedWorkQueue` ordena las tareas no por orden de llegada, sino por su tiempo de ejecución programado (es decir, por el retardo o próxima ejecución periódica). Además, `DelayedWorkQueue` permite retrasar la entrega de las tareas a los hilos del thread pool hasta que su tiempo de ejecución programado se haya alcanzado. De esta forma, `DelayedWorkQueue` facilita la planificación y ejecución precisa de tareas con retardo y periódicas en `ScheduledThreadPoolExecutor`.

La clase `Executors` también proporciona métodos estáticos factoría para crear instancias de `ScheduledThreadPoolExecutor` de forma *más conveniente y simplificada:

- `Executors.newScheduledThreadPool(int corePoolSize)`: Este método factoría recibe como argumento el número de hilos mínimos que queremos que tenga el thread pool del executor (corePoolSize) y retorna un nuevo `ScheduledThreadPoolExecutor` configurado con ese corePoolSize y otros valores por defecto para los demás parámetros (como maximumPoolSize ilimitado, keepAliveTime por defecto, `DelayedWorkQueue` como cola de espera, etc.).
- `Executors.newSingleThreadScheduledExecutor()`: Este método factoría no recibe argumentos y retorna un nuevo `ScheduledThreadPoolExecutor` configurado con un corePoolSize de 1 (es decir, un único hilo en el thread pool) y otros valores por defecto para los demás parámetros. Este tipo de executor es útil para ejecutar tareas planificadas de forma secuencial (una tras otra) en un único hilo, garantizando el orden de ejecución y evitando problemas de concurrencia al acceder a recursos compartidos.

Por tanto, la clase `ScheduledThreadPoolExecutor` ofrece varias ventajas principales para la planificación de tareas en aplicaciones concurrentes:

- **Combinación de thread pool y planificación de tareas**: `ScheduledThreadPoolExecutor` integra en una única clase las capacidades de gestión de thread pools de `ThreadPoolExecutor` y las capacidades de planificación de tareas de `ScheduledExecutorService`, proporcionando una solución completa y coherente para la ejecución de tareas concurrentes planificadas.
- **Planificación precisa de tareas**: Gracias a la cola de espera `DelayedWorkQueue`, `ScheduledThreadPoolExecutor` permite planificar la ejecución de tareas con retardos precisos y ejecución periódica a intervalos regulares, adaptándose a requisitos de temporización estrictos.
- **Flexibilidad de configuración**: `ScheduledThreadPoolExecutor` hereda la flexibilidad de configuración de `ThreadPoolExecutor`, permitiendo ajustar el tamaño del thread pool (corePoolSize, maximumPoolSize, keepAliveTime), personalizar la factoría de hilos (`ThreadFactory`) y el manejo de tareas rechazadas (`RejectedExecutionHandler`), adaptándose a diferentes cargas de trabajo y entornos de ejecución.
- **Facilidad de uso a través de Executors**: La clase `Executors` proporciona métodos estáticos factoría (`newScheduledThreadPool()`, `newSingleThreadScheduledExecutor()`) que simplifican la creación y configuración de `ScheduledThreadPoolExecutor` para casos de uso comunes, facilitando su integración en las aplicaciones.

Estas ventajas hacen que `ScheduledThreadPoolExecutor` sea una opción robusta, eficiente y versátil para implementar tareas planificadas en aplicaciones concurrentes en Java, cubriendo una amplia gama de escenarios y requisitos de temporización.

### Aislamiento y auditoría de fallos

`ScheduledThreadPoolExecutor` está diseñado para la resiliencia mediante el aislamiento de fallos. El _framework_ de ejecución captura las excepciones lanzadas por una tarea. El comportamiento estándar es que solo la tarea que lanzó la excepción es cancelada y se le impide volver a ejecutarse si es periódica, mientras que las demás tareas programadas en el pool continúan su ejecución normal.

Además, debido a que `ScheduledThreadPoolExecutor` hereda de `ThreadPoolExecutor`, ofrece un mecanismo de auditoría y recuperación avanzado a través del método `protected void afterExecute(Runnable r, Throwable t)`. Este _hook_ se invoca después de que cualquier tarea finaliza, permitiendo al desarrollador inspeccionar el objeto `Throwable t`. Si `t` es no nulo, indica una finalización excepcional, lo que permite implementar lógica de _logging_, auditoría o intentos de recuperación sin comprometer la infraestructura de planificación principal.

---

## 8.15 Planificación del inicio de ejecución de una tarea
### Planificación del inicio de ejecución de una tarea

Para poder planificar el momento exacto en el que debe comenzar a ejecutarse una tarea en un executor (con un retardo inicial), la interfaz `ScheduledExecutorService` proporciona el método `schedule(Runnable command, long delay, TimeUnit unit)`. Este método permite enviar una tarea en forma de `Runnable` al executor y especificar un periodo de tiempo (`delay`) en la unidad de tiempo `unit` que el executor debe esperar antes de iniciar la ejecución de la tarea, respecto al momento en que se recibe la tarea.

El método `schedule(Runnable command, long delay, TimeUnit unit)` retorna un objeto `ScheduledFuture<?>`, que representa la tarea asíncrona enviada que no va a retornar ningún valor, ya que se trata de un `Runnable`.

`ScheduledFuture<V>` es una interfaz que extiende la interfaz `Future<V>`, por lo que hereda toda la funcionalidad de `Future<V>` que ya conocemos para gestionar el ciclo de vida de la tarea asíncrona (como obtener el resultado, cancelar la tarea, comprobar si ha finalizado, etc.). Además, `ScheduledFuture<V>` extiende también la interfaz `Delayed`, que proporciona el método `getDelay(TimeUnit unit)` para obtener el tiempo de retardo restante antes de que se inicie la ejecución de la tarea asociada.

![ScheduledExecutorService](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/242057/mod_resource/content/10/files/scheduledexecutorservice.png)
*Figura: ScheduledExecutorService* (imagen alojada en Moodle: hace falta tener la sesión iniciada para verla)

Si la tarea que queremos planificar es un `Callable<V>` (es decir, una tarea que retorna un valor de tipo `V`), podemos usar el método `schedule(Callable<V> callable, long delay, TimeUnit unit)`. Este método recibe los mismos parámetros `delay` y `unit` que el método anterior, pero en lugar de recibir un `Runnable`, recibe un `Callable<V>` que representa la tarea que retorna un valor de tipo `V`. La llamada a este método retornará un objeto `ScheduledFuture<V>`.

El `ScheduledFuture<V>` retornado permite obtener el valor retornado por el `Callable<V>` (mediante el método `get()`), además de cancelar la tarea e incluso consultar cuánto tiempo falta para su ejecución (mediante `getDelay()`).

Un aspecto muy importante de ambos métodos `schedule()` es que el valor del parámetro `delay` debe ser expresado respecto al momento del envío de la tarea al executor. Esto significa que el reloj que se utiliza para medir el `delay` comienza a contar en el instante en que se llama al método `schedule()` y se envía la tarea al executor. Por lo tanto, si queremos que la tarea se ejecute en un momento concreto en el futuro (por ejemplo, a una hora específica del día), no podemos simplemente pasar la hora futura como delay. En lugar de ello, debemos calcular la diferencia de tiempo entre el momento futuro deseado y la fecha/hora actual (en el momento de enviar la tarea) y utilizar esa diferencia de tiempo como valor del parámetro `delay`.

Por ejemplo, si queremos que una tarea se ejecute a las 15:30:00 y la hora actual es 11:20:50, debemos calcular el delay en segundos como la diferencia entre las 15:30:00 y las 11:20:50, que sería aproximadamente 4 horas y 9 minutos y 10 segundos, o 14950 segundos. Este valor de 14950 segundos (o su equivalente en otra unidad de tiempo) sería el valor que debemos pasar como parámetro delay al método schedule() para planificar la tarea para que se ejecute aproximadamente a las 15:30:00.

El executor garantiza que la tarea no comenzará su ejecución antes de que haya transcurrido el delay especificado, ya que su ejecución no estará habilitada por el planificador del executor hasta que no pase dicho lapso de tiempo. Sin embargo, una vez que se habilita la posibilidad de ejecución de la tarea (después de transcurrir el delay), no hay una garantía del momento exacto en el que ésta comenzará a ejecutarse. La ejecución real de la tarea dependerá de varios factores, como la carga del sistema, la disponibilidad de hilos en el thread pool del executor, la prioridad de la tarea (si se ha configurado), etc. En general, el executor intentará ejecutar la tarea lo antes posible una vez que se haya cumplido el delay, pero no se puede garantizar un momento de inicio absolutamente preciso. Si varias tareas son habilitadas para ejecución exactamente en el mismo momento (es decir, sus delays expiran al mismo tiempo), se ejecutarán aproximadamente en el orden en el que fueron enviadas al executor (aunque tampoco se puede garantizar un orden estricto en este caso debido a la naturaleza concurrente de la ejecución).

Veamos un ejemplo:

**Ejemplo de cálculo del delay**

```java
class Main {

    public static void main(String[] args) {
        ScheduledExecutorService scheduledExecutor = Executors.newSingleThreadScheduledExecutor();

        // Desired future time (e.g., today at 15:30:00)
        LocalDateTime desiredTime = LocalDateTime.now()
                .withHour(15)
                .withMinute(30)
                .withSecond(0)
                .withNano(0);

        // Get current time
        LocalDateTime currentTime = LocalDateTime.now();

        // Calculate the time difference (delay) between desired time and current time
        Duration duration = Duration.between(currentTime, desiredTime);
        long delaySeconds = duration.getSeconds();

        // Ensure delay is not negative (if desired time is in the past, execute immediately)
        if (delaySeconds < 0) {
            delaySeconds = 0;
        }

        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("HH:mm:ss");
        System.out.printf("%s - Current time: %s\n",
                Thread.currentThread().getName(), dateTimeFormatter.format(currentTime));
        System.out.printf("%s - Desired time: %s\n",
                Thread.currentThread().getName(), dateTimeFormatter.format(desiredTime));
        System.out.printf("%s - Calculated delay: %d seconds\n",
                Thread.currentThread().getName(), delaySeconds);

        // Schedule a task to run after the calculated delay
        Runnable task = () -> {
            LocalDateTime executionTime = LocalDateTime.now();
            System.out.printf("%s - Task executed at: %s\n",
                    Thread.currentThread().getName(), dateTimeFormatter.format(executionTime));
        };

        ScheduledFuture<?> scheduledFuture = scheduledExecutor.schedule(task, delaySeconds, TimeUnit.SECONDS);

        scheduledExecutor.shutdown();
    }
}
```

Por tanto, los métodos `schedule()` de `ScheduledExecutorService` son especialmente útiles en ciertos tipos de escenarios de programación concurrente, donde se requiere planificar la ejecución de tareas con un retardo inicial y ejecutarlas una sola vez en el futuro. Algunos ejemplos de escenarios donde el uso de `schedule()` es apropiado incluyen:

- **Ejecución de tareas de inicialización o configuración retrasadas**: Se pueden planificar tareas de inicialización de componentes o servicios de la aplicación para que se ejecuten después de un cierto tiempo de arranque de la aplicación, permitiendo que otros componentes o servicios se inicien primero o se estabilicen antes de ejecutar la tarea de inicialización.
- **Ejecución de tareas de limpieza o cierre retrasadas**: Se pueden planificar tareas de limpieza de recursos, liberación de conexiones o cierre de servicios para que se ejecuten después de un cierto tiempo de inactividad o finalización de la aplicación, asegurando que los recursos se liberen correctamente incluso si la aplicación termina inesperadamente.
- **Implementación de mecanismos de timeout o reintentos con retardo**: Se pueden planificar tareas para comprobar si una operación ha superado un tiempo límite (timeout) o para reintentar una operación fallida después de un retardo, implementando estrategias de resiliencia y manejo de errores en la aplicación.
- **Ejecución de tareas dependientes de eventos futuros o condiciones que se cumplen después de un cierto tiempo**: Se pueden planificar tareas para reaccionar a eventos que se espera que ocurran en el futuro o para realizar acciones cuando se cumplan ciertas condiciones después de un tiempo de espera, implementando lógica de negocio basada en temporización y eventos futuros.

En general, `schedule()` es útil cuando se necesita ejecutar una tarea en un momento futuro específico y no se requiere ejecución periódica, sino solo una ejecución única después de un retardo inicial.

### Proyecto Schedule

En este proyecto crearemos un ejecutor `ScheduledThreadPoolExecutor` con uno sólo hilo al que enviaremos , de manera que las tareas se ejecuten en orden y con un retardo de 1 segundo entre ellas. La tarea en sí será simulada con la escritura de un mensaje y retornará una cadena con un saludo.

**Proyecto Schedule** · [▶ Replit](https://repl.it/@PedroJoya/PR036-Schedule)

*Clases del proyecto en Moodle: `Main` · `GreetTask` · `FactorialTask` (aquí solo está `Main`).*

```java
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.*;

class Main {

    public static void main(String[] args) {
        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("HH:mm:ss");
        ScheduledExecutorService scheduledExecutor =
                Executors.newScheduledThreadPool(5);
        GreetTask greetTask = new GreetTask("Hello");
        ScheduledFuture<?> greetScheduledFuture = scheduledExecutor.schedule(greetTask, 5, TimeUnit.SECONDS);
        System.out.printf("%s -> %s - Greet task sent. Still %d seconds left\n",
                Thread.currentThread().getName(),
                dateTimeFormatter.format(LocalTime.now()),
                greetScheduledFuture.getDelay(TimeUnit.SECONDS));
        int number = -10;
        // Try with
        //int number = -1;
        int factorialTaskDelay = 10;
        // Try with
        // int factorialTaskDelay = 1;
        FactorialTask factorialTask = new FactorialTask(number);
        ScheduledFuture<Integer> factorialScheduledFuture =
                scheduledExecutor.schedule(factorialTask, factorialTaskDelay, TimeUnit.SECONDS);
        System.out.printf("%s -> %s - factorial(%d) task sent\n",
                Thread.currentThread().getName(),
                dateTimeFormatter.format(LocalTime.now()),
                number);
        System.out.printf("%s -> %s - Waiting for factorial(%d) result. Still %d seconds left\n",
                Thread.currentThread().getName(),
                dateTimeFormatter.format(LocalTime.now()),
                number,
                factorialScheduledFuture.getDelay(TimeUnit.SECONDS));
        try {
            Integer factorial = factorialScheduledFuture.get();
            System.out.printf("%s -> %s - factorial(%d) = %d\n",
                    Thread.currentThread().getName(),
                    dateTimeFormatter.format(LocalTime.now()),
                    number, factorial);
        } catch (InterruptedException ignored) {
        } catch (ExecutionException e) {
            System.out.printf("%s -> %s - factorial(%d) launched an exception\n",
                    Thread.currentThread().getName(),
                    dateTimeFormatter.format(LocalTime.now()),
                    number);
        } finally {
            scheduledExecutor.shutdown();
        }
    }

}
```

---

## 8.16 Ejecutar una tarea de manera periódica
### Ejecutar una tarea de manera periódica con un inicio a intervalo fijo

En muchas aplicaciones concurrentes, es común la necesidad de enviar una misma tarea al executor de manera periódica, para que sea ejecutada repetidamente cada cierto tiempo. Para satisfacer esta necesidad de ejecución periódica, la interfaz `ScheduledExecutorService` nos define el método `scheduledAtFixedRate(Runnable command, long initialDelay, long period, TimeUnit unit)`. Este método permite planificar la ejecución periódica de una tarea especificando la tarea a ejecutar (en forma de `Runnable`), el tiempo de espera para la primera ejecución (`initialDelay`), el tiempo entre ejecuciones sucesivas (`period`) y la unidad de tiempo en la que se miden estos parámetros (`timeUnit`).

La llamada al método `scheduledAtFixedRate(Runnable command, long initialDelay, long period, TimeUnit unit)` retornará un objeto `ScheduledFuture<?>`, que permite controlar el ciclo de vida de la tarea periódica (como cancelar la ejecución periódica, comprobar si ha sido cancelada, etc.), pero no permite obtener un resultado de la tarea, ya que se espera que las tareas periódicas no retornen un valor (por eso se utiliza `Runnable` y no `Callable`).

Es crucial entender el comportamiento de `scheduledAtFixedRate()` en relación con la duración de las tareas y el periodo especificado. El objetivo de `scheduleAtFixedRate()` es mantener un calendario de ejecución estricto basado en el periodo especificado, pero siempre asegurando la ejecución secuencial de una única instancia de la tarea.

Si alguna ejecución de esta tarea tarda más que su periodo entre ejecuciones, las ejecuciones subsiguientes pueden comenzar tarde, pero no se ejecutarán concurrentemente. Por diseño, el planificador no permite que dos instancias de la misma tarea periódica se ejecuten concurrentemente (se garantiza la serialización de instancias de la misma tarea), la siguiente instancia, que ya estaba programada para iniciarse en un tiempo pasado o inminente, se habilita inmediatamente después de que la ejecución actual finaliza.

Por ejemplo, si una tarea tarda 5 segundos en ejecutarse y el periodo entre ejecucionesse establece en 3 segundos, la tarea volverá a ser habilitada para ejecución 3 segundos después de que lo fuera la vez anterior (es decir, antes de que finalice la ejecución actual). Sin embargo, no podrá ser ejecutada hasta que termine de ejecutarse la instancia que aún está ejecutándose. Cuando la ejecución de la instancia actual finalice, y dado que la tarea ya ha sido habilitada nuevamente, podrá comenzar a ejecutarse de nuevo inmediatamente. Esto asegura que solo haya una instancia de la tarea activa en cualquier momento.

Si en vez de querer habilitar para ejecución la tarea cada "x" tiempo desde el inicio de la ejecución anterior, lo que queremos es hacer que se vuelva a habilitar para ejecución cuando haya transcurrido un cierto tiempo desde que finalizara su última ejecución, entonces podemos usar el método `scheduleWithFixedDelay(Runnable command, long initialDelay, long delay, TimeUnit unit)`. Este método es muy parecido a `scheduleAtFixedRate()`, pero la interpretación del parámetro de tiempo relativo a la periodicidad es diferente. En `scheduleWithFixedDelay()`, el parámetro `delay` hace referencia al tiempo transcurrido entre la finalización de la ejecución de la tarea y el inicio de la siguiente habilitación (y posterior ejecución). Es decir, el retardo se aplica después de cada ejecución, garantizando un tiempo mínimo de delay entre el final de una ejecución y el inicio de la siguiente.

Al igual que `scheduleAtFixedRate()`, el método `scheduleWithFixedDelay(Runnable command, long initialDelay, long delay, TimeUnit unit)` recibe los mismos parámetros `initialDelay`, para la primera ejecución, y `unit`, para la unidad de tiempo, y retorna un objeto `ScheduledFuture<?>` para controlar la tarea periódica.

La principal diferencia es que en `scheduleAtFixedRate()` el periodo se mide desde el inicio de cada ejecución hasta el inicio de la siguiente, y por tanto las ejecuciones pueden solaparse si la tarea tarda más que el periodo de delay, mientras que en `scheduleWithFixedDelay()` el retardo se mide desde la finalización de cada ejecución hasta el inicio de la siguiente, lo que garantiza un tiempo mínimo entre ejecuciones y por tanto que no haya solapamiento.

Si la tarea tarda mucho, el retraso siempre se respeta. La próxima ejecución se retrasa en correspondencia con el tiempo adicional tomado por la ejecución previa, asegurando que los recursos tengan un tiempo de inactividad mínimo garantizado. Este mecanismo prioriza la estabilidad y la garantía de descanso sobre la precisión de la frecuencia absoluta.

En general, `scheduleWithFixedDelay()` tiende a ser más adecuado en situaciones donde se quiere evitar el solapamiento de ejecuciones y garantizar un tiempo mínimo de inactividad entre ejecuciones, incluso si la duración de las tareas es variable o impredecible. Sin embargo, `scheduleAtFixedRate()` puede ser más preciso en términos de periodicidad absoluta cuando se necesita ejecutar la tarea aproximadamente cada "x" tiempo, incluso si esto implica posibles solapamientos en caso de que las tareas tarden más que el periodo. La elección entre ambos métodos dependerá de los requisitos específicos de la aplicación y de cómo se quiera gestionar la periodicidad y el posible solapamiento de las tareas.

|Característica|scheduleAtFixedRate()|scheduleWithFixedDelay()|
|---|---|---|
|Periodicidad|A tasa fija (intervalos fijos desde el inicio)|Con retardo fijo (intervalos fijos desde la finalización)|
|Medición del Periodo/Delay|Desde el inicio de cada ejecución hasta el inicio de la siguiente|Desde la finalización de cada ejecución hasta el inicio de la siguiente|
|Posible Solapamiento|Sí, si la tarea tarda más que el periodo|No, se garantiza tiempo mínimo entre ejecuciones|
|Precisión Temporal|Más preciso en periodicidad absoluta (si no hay solapamiento)|Menos preciso en periodicidad absoluta (periodicidad relativa a la duración de la tarea)|
|Control de Flujo|Menos control de flujo (posible saturación si hay solapamiento)|Más control de flujo (evita solapamiento y saturación)|
|Casos de Uso|Tareas que deben ejecutarse aproximadamente cada "x" tiempo, incluso con posible solapamiento (ej. monitorización, heartbeats)|Tareas que deben ejecutarse _periódicamente sin solapamiento y con tiempo mínimo entre ejecuciones (ej. procesamiento por lotes, recolección de datos,_ tareas con tiempo de procesamiento variable)|

Como vemos en ambos métodos de planificación periódica, la tarea debe ser enviada en forma de `Runnable`. Esto se debe a que en el contexto de la ejecución periódica, no suele tener sentido tener una tarea de cálculo en forma de `Callable<V>` que sea ejecutada periódicamente y retorne un valor en cada ejecución periódica. Los métodos de planificación periódica de `ScheduledExecutorService` están diseñados para ejecutar tareas repetidamente a intervalos regulares, sin esperar un valor de retorno directo de cada ejecución periódica. Si se necesitara procesar resultados de cada ejecución periódica, se podría almacenar los resultados internamente dentro de la tarea `Runnable` o utilizar otros mecanismos de comunicación entre hilos para recoger los resultados de las ejecuciones periódicas.

La decisión de utilizar `scheduleAtFixedRate()` o `scheduleWithFixedDelay()` depende de los requisitos específicos de la ejecución periódica que se desea implementar y de cómo se quiera gestionar la periodicidad y el posible solapamiento de las tareas.

El método `scheduleAtFixedRate()` es adecuado para escenarios donde la periodicidad absoluta (ejecutar cada "x" tiempo aproximadamente) es más importante que evitar el solapamiento de ejecuciones o garantizar un tiempo mínimo entre ellas. Ejemplos de casos de uso para `scheduleAtFixedRate()` incluyen:

- Tareas de monitorización o supervisión que deben ejecutarse regularmente a intervalos fijos para comprobar el estado del sistema, recopilar métricas o enviar heartbeats (latidos de corazón) a otros sistemas, incluso si las ejecuciones se solapan ocasionalmente bajo carga alta.
- Animaciones o actualizaciones periódicas de interfaces de usuario que deben refrescarse aproximadamente cada cierto tiempo, sin importar si la actualización anterior ha terminado exactamente o no.

Por su parte `scheduleWithFixedDelay()` es adecuado para escenarios donde es crucial evitar el solapamiento de ejecuciones y mantener un ritmo de procesamiento controlado, incluso si la periodicidad absoluta es menos precisa o variable. Es la opción preferida para tareas que interactúan con recursos externos sensibles a la carga o que pueden variar significativamente en tiempo de ejecución, como llamadas a APIs o tareas de mantenimiento. Ejemplos de casos de uso para `scheduleWithFixedDelay()` incluyen:

- Procesamiento por lotes de datos o tareas que deben ejecutarse periódicamente, pero solo después de que el lote anterior se haya completado completamente, evitando sobrecargar el sistema o procesar datos incompletos.
- Recolección de datos de fuentes externas (ej. sensores, APIs remotas) que deben consultarse periódicamente, pero solo después de que la consulta anterior haya finalizado y se haya procesado la respuesta, evitando sobrecargar las fuentes de datos o perder datos.
- Tareas que requieren un tiempo de procesamiento variable y se desea garantizar un tiempo mínimo de reposo o inactividad entre ejecuciones, adaptándose a la duración de cada ejecución y evitando consumir recursos continuamente.

### Proyecto ScheduledPeriodicTask

En este proyecto enviaremos la misma tarea de saludo del proyecto anterior pero esta vez para que se ejecute de forma periódica, de manera que transcurridos unos segundos se termina el ejecutor.

**Proyecto ScheduledPeriodicTask** · [▶ Replit](https://repl.it/@PedroJoya/PR037-SchedulePeriodicTask)

*Clases del proyecto en Moodle: `Main` · `GreetTask` (aquí solo está `Main`).*

```java
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

class Main {

    public static void main(String[] args) {
        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("HH:mm:ss");
        ScheduledThreadPoolExecutor scheduledExecutor =
                (ScheduledThreadPoolExecutor) Executors.newScheduledThreadPool(1);
        GreetTask greetTask = new GreetTask("Hello");
        int periodSeconds = 5;
        ScheduledFuture<?> greetScheduledFuture =
                scheduledExecutor.scheduleAtFixedRate(greetTask, 5, periodSeconds, TimeUnit.SECONDS);
        System.out.printf("%s -> %s - Greet task sent to be executed every %d seconds. Still %d seconds left to first ejecution\n",
                Thread.currentThread().getName(),
                dateTimeFormatter.format(LocalTime.now()),
                periodSeconds,
                greetScheduledFuture.getDelay(TimeUnit.SECONDS));
        int sleepSeconds = 25;
        try {
            TimeUnit.SECONDS.sleep(sleepSeconds);
        } catch (InterruptedException ignored) {
        } finally {
            System.out.printf("%s -> %s - Executor shut down after %d seconds\n",
                    Thread.currentThread().getName(),
                    dateTimeFormatter.format(LocalTime.now()),
                    sleepSeconds);
            scheduledExecutor.shutdownNow();
        }
    }

}
```

### TimerTask

La versión 1.3 del JDK introdujo la clase `java.util.Timer`, que permite planificar la ejecución de una tarea e incluso su ejecución periódica. Usa un único hilo trabajador, por lo que si sólo una de las tareas que le hayamos enviado podrá estar ejecutándose en un momento dado, incluso aunque por su delay inicial o periodicidad indicara que debiera estar ejecutándose. Esto significa que si una tarea tarda en ejecutarse más tiempo que el periodo de ejecución periódica, las ejecuciones siguientes se retrasarán y podrían incluso perderse si se acumulan retrasos.

La tareas con las que puede trabajar un objeto `Timer` deberán ser objetos de la clase `TimerTask` o de alguna clase que la extienda. Esta clase implementa la interfaz `Runnable`, de manera que en su método `run()` especificaremos el código que debe ejecutar la tarea.

La clase `Timer` proporciona distintos métodos para poder enviarle una tarea, como por ejemplo `schedule()` o `scheduleAtFixedRate()`. Para cancelar la ejecución de las tareas enviadas objeto `Timer` podemos llamar a su método `cancel()`.

Se recomienda encarecidamente **no usar las clases `Timer` o `TimerTask`** en aplicaciones concurrentes modernas, sino utilizar en su lugar un `ScheduledThreadPoolExecutor`. `ScheduledThreadPoolExecutor` ofrece ventajas significativas sobre `Timer` en términos de rendimiento, flexibilidad y robustez para la planificación de tareas periódicas y con retardo:

- `ScheduledThreadPoolExecutor` utiliza un thread pool gestionado por el executor framework, permitiendo la ejecución concurrente de múltiples tareas planificadas en diferentes hilos. En cambio, `Timer` utiliza un único hilo trabajador, lo que limita la concurrencia y puede provocar cuellos de botella si las tareas tardan en ejecutarse o si se planifican muchas tareas periódicas.
- `ScheduledThreadPoolExecutor` ofrece mayor flexibilidad en la configuración del thread pool (tamaño del pool, política de rechazo, etc.) y en las opciones de planificación (métodos `schedule()`, `scheduleAtFixedRate()`, `scheduleWithFixedDelay()`), adaptándose a una amplia gama de escenarios y requisitos de temporización. `Timer` es más limitado en sus opciones de configuración y planificación.
- `ScheduledThreadPoolExecutor` está mejor integrado con el executor framework y aprovecha las ventajas de la gestión de thread pools y la ejecución asíncrona proporcionadas por este framework. `Timer` es una clase más antigua y aislada, menos consistente con los patrones de concurrencia modernos de Java.
- `ScheduledThreadPoolExecutor` maneja mejor las excepciones que se producen en las tareas planificadas y evita que una excepción en una tarea afecte a otras tareas planificadas. `Timer` es más sensible a las excepciones y una excepción no controlada en una `TimerTask` puede cancelar todo el `Timer` y afectar a todas las tareas planificadas.

Por estas razones, `ScheduledThreadPoolExecutor` es la opción recomendada y preferida para la planificación de tareas periódicas y con retardo en aplicaciones Java modernas, superando las limitaciones y desventajas de la clase `Timer`.

---

## 8.17 Cancelación de tareas y terminación del ScheduledThreadPoolExecutor
### Cancelación de tareas en ScheduledThreadPoolExecutor

Cuando marcamos como cancelada una tarea del executor llamando al método `cancel(boolean mayInterruptIfRunning)` del `ScheduledFuture` correspondiente, si dicha tarea aún no ha comenzado a ejecutarse (por ejemplo, si estaba deshabilitada para ejecución esperando que transcurriera el delay inicial especificado cuando se envió), la tarea nunca llegará a ejecutarse. La cancelación impide que la tarea sea seleccionada para ejecución por el planificador del executor y que se asigne un hilo para su ejecución.

Es importante tener en cuenta que la cancelación no interrumpe automáticamente una tarea que ya está en ejecución, a menos que se especifique explícitamente en la llamada a `cancel()` (mediante el parámetro `mayInterruptIfRunning`) y la tarea en sí coopere con la interrupción (por ejemplo, comprobando el estado de interrupción del hilo y deteniendo su ejecución). En el contexto de `ScheduledThreadPoolExecutor`, la cancelación afecta principalmente a las tareas que aún no han comenzado a ejecutarse debido a un retardo inicial o a la planificación periódica.

Por defecto, las tareas canceladas no son inmediatamente eliminadas de la cola de espera (_work queue_) del executor. En lugar de ello, las tareas canceladas permanecen en la cola de espera hasta que transcurra el delay especificado cuando se enviaron, aunque ya no vayan a ser ejecutadas. Esto puede consumir recursos de memoria innecesariamente, especialmente si se cancelan muchas tareas con delays largos. Sin embargo, `ScheduledThreadPoolExecutor` permite cambiar dicha política de gestión de tareas canceladas mediante el método `setRemoveOnCancelPolicy(boolean removeOnCancelPolicy)`, disponible desde Java 7. Si llamamos al método `setRemoveOnCancelPolicy(true)`, configuraremos el executor para que las tareas canceladas sean eliminadas inmediatamente de la cola de espera en el momento de la cancelación, liberando los recursos de memoria asociados a esas tareas.

La activación de la política de eliminación de tareas canceladas con `setRemoveOnCancelPolicy(true)` ofrece ventajas significativas en ciertos escenarios de programación concurrente, especialmente en aplicaciones donde se cancelan tareas con frecuencia y estas tareas tienen delays iniciales largos. Sus principales ventajas son:

- **Ahorro de recursos de memoria**: Al eliminar inmediatamente las tareas canceladas de la cola de espera, se liberan los recursos de memoria asociados a esas tareas antes de que transcurra su delay programado. Esto puede ser especialmente relevante cuando se cancelan muchas tareas con delays largos, evitando el consumo innecesario de memoria y reduciendo la presión sobre el garbage collector de Java.
- **Potencial mejora del rendimiento**: Al reducir el tamaño de la cola de espera eliminando las tareas canceladas, se puede mejorar el rendimiento del executor en ciertos casos, especialmente si la cola de espera se convierte en un cuello de botella bajo carga alta. Una cola de espera más pequeña puede facilitar la gestión de las tareas activas y reducir la latencia en la selección y ejecución de nuevas tareas.

Sin embargo, es importante tener en cuenta que la eliminación de tareas canceladas puede tener un coste computacional ligero en sí misma (por ejemplo, para reorganizar la cola de espera después de la eliminación). En escenarios donde las cancelaciones son infrecuentes o los delays son cortos, la ventaja de rendimiento de `setRemoveOnCancelPolicy(true)` podría ser despreciable o incluso inexistente. La decisión de utilizar `setRemoveOnCancelPolicy(true)` debe basarse en un análisis de las características específicas de la aplicación y de la frecuencia de cancelaciones y delays de las tareas planificadas.

### Terminación de un ScheduledThreadPoolExecutor

Cuando llamamos al método `shutdown()` para finalizar el `ScheduledThreadPoolExecutor`, al igual que ocurría con la clase `ThreadPoolExecutor`, el executor deja de aceptar nuevas tareas a partir de ese momento. Si se le envían nuevas tareas al executor después de llamar a `shutdown()`, éstas son rechazadas y se lanza una excepción `RejectedExecutionException`. Además, por defecto, `shutdown()` inicia un proceso de finalización ordenada del executor, permitiendo que se completen su ejecución tanto las tareas que ya estén en ejecución en ese momento como aquellas que estén en espera en la cola de espera para comenzar su ejecución. Esto incluye incluso las tareas que estén deshabilitadas para ejecución en ese momento al no haber transcurrido aún el delay especificado cuando se enviaron. `shutdown()` espera a que todas las tareas pendientes (en ejecución o en espera) finalicen antes de terminar completamente el executor y liberar sus recursos. Si se necesita forzar la terminación inmediata de todas las tareas, incluidas las que están en ejecución, se debe utilizar el método `shutdownNow()`.

Sin embargo, la clase `ScheduledThreadPoolExecutor` nos permite cambiar la política concreta de qué hacer con las tareas que están deshabilitadas para ejecución (debido a un delay) cuando se llama a `shutdown()`. Por defecto, `ScheduledThreadPoolExecutor` ejecuta todas las tareas pendientes, incluidas las tareas con delay que aún no han comenzado a ejecutarse en el momento de llamar a `shutdown()` (siempre y cuando no hayan sido canceladas previamente).Esto significa que incluso después de llamar a `shutdown()`, el executor seguirá procesando las tareas con delay que ya habían sido planificadas y cuyo delay aún no había expirado en el momento del shutdown. Pero, si llamamos al método `setExecuteExistingDelayedTasksAfterShutdownPolicy(false)` con el argumento `false`, configuraremos el executor para que dichas tareas con delay que aún no han comenzado a ejecutarse en el momento del `shutdown()` no lleguen a ser ejecutadas. En este caso, las tareas con delay pendientes serán descartadas y no se ejecutarán.

De forma similar, la clase `ScheduledThreadPoolExecutor` también nos permite controlar qué ocurre con las tareas periódicas que están en curso o pendientes de la siguiente ejecución periódica cuando se llama a `shutdown()`. Por defecto, `ScheduledThreadPoolExecutor` continúa ejecutando las tareas periódicas existentes incluso después de llamar a `shutdown()`, permitiendo que se completen las ejecuciones en curso y que se inicien las siguientes ejecuciones periódicas programadas (siempre y cuando no se haya cancelado explícitamente la tarea periódica). Sin embargo, mediante el método `setContinueExistingPeriodicTasksAfterShutdownPolicy(false)`, podemos hacer que las tareas periódicas que estén esperando la siguiente ejecución periódica no lleguen a ser ejecutadas más después de llamar a `shutdown()`. En este caso, las tareas periódicas existentes dejarán de ejecutarse periódicamente, aunque se permitirá que se completen las ejecuciones que estén en curso en el momento del `shutdown()`.

La política de no continuar la ejecución de tareas periódicas después del shutdown activada con `setContinueExistingPeriodicTasksAfterShutdownPolicy(false`) ofrece ventajas importantes en ciertos escenarios de programación concurrente, especialmente en aplicaciones donde se necesita controlar precisamente la finalización de las tareas periódicas durante el proceso de shutdown del executor:

- **Control preciso sobre la finalización de tareas periódicas durante el shutdown**: Garantiza que las tareas periódicas dejen de ejecutarse periódicamente después de que se inicie el shutdown del executor, evitando que se inicien nuevas ejecuciones periódicas y permitiendo que el proceso de shutdown se complete de forma más rápida y predecible.
- **Evitar ejecuciones periódicas innecesarias durante el shutdown**: En muchas aplicaciones, no tiene sentido que las tareas periódicas continúen ejecutándose después de que se haya iniciado el shutdown del executor, ya que la aplicación está en proceso de finalización y no se espera que se realicen nuevas operaciones periódicas, evitando ejecuciones innecesarias, ahorrando recursos computacionales y simplificando el proceso de shutdown.
- **Facilitar un shutdown ordenado y controlado**: Contribuye a un proceso de shutdown más ordenado y controlado, evitando comportamientos inesperados o retrasos en la finalización de la aplicación debido a la ejecución continua de tareas periódicas.

Si llamamos al método `shutdownNow(boolean mayInterruptIfRunning)`, en vez de a `shutdown()`, el funcionamiento de este método será exactamente igual que en el caso de `ThreadPoolExecutor`. Es decir, `shutdownNow()` fuerza la terminación inmediata del `ScheduledThreadPoolExecutor` y de todas las tareas pendientes de ejecución, sean periódicas o no periódicas, sean tareas que estén en espera en la cola de espera o tareas que estén deshabilitadas para ejecución debido a un delay inicial. Además, si `mayInterruptIfRunning` es true, interrumpiendo los hilos que están ejecutando las tareas (que para que sean interrumpidas deberan cooperar y comprobar el estado de interrupción del hilo). En resumen, `shutdownNow()` provoca una terminación abrupta e inmediata del executor y de todas sus tareas, sin esperar a que finalicen ordenadamente y sin ejecutar las tareas pendientes.

### Proyecto CancelPeriodicTask

En este proyecto modificamos el proyecto anterior para cancelar la tarea periódica antes de terminar el ejecutor.

CancelPeriodicTask [▶](https://repl.it/@PedroJoya/PR038-CancelPeriodicTask)

*Clases del proyecto en Moodle: `Main` · `GreetTask` (aquí solo está `Main`).*

```java
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

class Main {

    public static void main(String[] args) {
        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("HH:mm:ss");
        ScheduledThreadPoolExecutor scheduledExecutor =
                (ScheduledThreadPoolExecutor) Executors.newScheduledThreadPool(1);
        scheduledExecutor.setContinueExistingPeriodicTasksAfterShutdownPolicy(false);
        scheduledExecutor.setRemoveOnCancelPolicy(true);
        GreetTask greetTask = new GreetTask("Hello");
        int periodSeconds = 5;
        ScheduledFuture<?> greetScheduledFuture =
                scheduledExecutor.scheduleAtFixedRate(greetTask, 5, periodSeconds, TimeUnit.SECONDS);
        System.out.printf("%s -> %s - Greet task sent to be executed every %d seconds. Still %d seconds left to first ejecution\n",
                Thread.currentThread().getName(),
                dateTimeFormatter.format(LocalTime.now()),
                periodSeconds,
                greetScheduledFuture.getDelay(TimeUnit.SECONDS));
        int sleepSeconds = 25;
        try {
            TimeUnit.SECONDS.sleep(sleepSeconds);
        } catch (InterruptedException ignored) {
        } finally {
            greetScheduledFuture.cancel(true);
            System.out.printf("%s -> %s - Greet periodic task cancelled after %d seconds\n",
                    Thread.currentThread().getName(),
                    dateTimeFormatter.format(LocalTime.now()),
                    sleepSeconds);
            scheduledExecutor.shutdownNow();
        }
    }

}
```

---

## 8.18 FutureTask
### FutureTask

La clase `FutureTask` es la implementación base de la interfaz `Future` y actúa como una abstracción de una computación cancelable y asíncrona.

La clase `FutureTask` proporciona una forma conveniente de combinar en un mismo objeto tanto la definición de una operación ejecutable como la capacidad de gestionar su resultado futuro y su ciclo de vida.

En esencia, `FutureTask` permite **encapsular en un único objeto las funcionalidades de una operación ejecutable (como un `Runnable` o un `Callable`) y de un resultado futuro (como un `Future<V>`)**.

Esto significa que `FutureTask` actúa simultáneamente como una tarea que se puede ejecutar y como un representante de un resultado que estará disponible en el futuro. De hecho, la clase está diseñada para implementar ambas funcionalidades en un único objeto, implementando la interfaz `RunnableFuture<V>`, que a su vez extiende de las interfaces `Runnable` y `Future<V>`.

**Definición de la interfaz RunnableFuture**

```java
public interface RunnableFuture<V> extends Runnable, Future<V> {
    void run();
}
```

Representa por tanto una operación asíncrona con una serie de características muy importantes, derivadas de la implementación de las interfaces `Runnable` y `Future<V>`, como:

- Cancelación de la operación en cualquier momento, dado que implementa la interfaz `Future`, a través de su método `cancel(mayInterruptIfRunning)`.
- Comprobación de si la operación se ha completado, dado que implementa la interfaz `Future`, a través de su método `isDone()`.
- Obtención del resultado de la operación, dado que implementa la interfaz `Future`, a través del método `get()`.
- Ejecución directa en un hilo gestionado por nosotros mismos o envío a un ejecutor, dado que implementa la interfaz `Runnable`, y por tanto dispone del método `run()`.

La clase `FutureTask` nos permite envolver un `Callable<V>` que queramos ejecutar, actuando como un wrapper alrededor del `Callable`. El `Callable<V>` se recibe a través del constructor de `FutureTask(Callable<V> callable)`.

Su papel va más allá de la simple envoltura de una `Callable` o `Runnable`; proporciona funcionalidad protegida crucial para personalizar el ciclo de vida de la tarea.

Cuando se llama al método `run()` del `FutureTask` (ya sea directamente en un hilo gestionado manualmente o indirectamente a través de un executor), internamente el `FutureTask` invocará al método `call()` del `Callable<V>` que envuelve.

El valor retornado por la llamada a `call()` será capturado y establecido como el resultado del propio `FutureTask`, almacenándose internamente en el `FutureTask` para ser recuperado posteriormente mediante el método `get()`.

Existe otra opción para construir un `FutureTask`, consistente en pasar al constructor de la clase `FutureTask(Runnable runnable, V result)` un `Runnable` junto a un valor de retorno `V`. Este constructor proporciona una forma conveniente de adaptar un `Runnable` (que no retorna ningún valor) para que se comporte efectivamente como un `Callable<V>` que retorna un valor predeterminado `V`.

Internamente, el constructor `FutureTask(Runnable runnable, V result)` creará un `Callable<V>` anónimo cuyo método `call()` consiste en llamar al método `run()` del `Runnable` proporcionado y retornar el valor `V` indicado. El método `run()` del `FutureTask` llamará al método `call()` del `Callable<V>` creado (en este caso, el `Callable` anónimo que invoca al `Runnable` y retorna el valor `V`), y establecerá el valor resultante de la llamada (que será siempre el valor `V` predeterminado indicado en el constructor) como el resultado del propio `FutureTask`, almacenándose internamente para ser recuperado posteriormente con `get()`.

Además de toda la funcionalidad proporcionada por las interfaces `Runnable` y `Future`, la clase `FutureTask` proporciona un método `protected` llamado `done()`, que un _hook_ de _callback_ que se ejecuta automáticamente de forma interna por el framework inmediatamente cuando el `FutureTask` se da por completado, es decir, cuando el método `isDone()` pasa a retornar `true`.

El método `done()` se invoca independientemente de la razón por la que la tarea se ha completado, ya sea por cancelación, por finalización satisfactoria o por finalización con excepción.

La implementación por defecto de `FutureTask` no realiza ninguna acción en este método. Su propósito es ser sobrescrito por subclases que deseen realizar operaciones de post-procesamiento o contabilidad justo después de que la computación finaliza y su resultado (o excepción) ha sido almacenado internamente.

No se debe llamar al método `done()` directamente desde el código del usuario, ya que su invocación es gestionada internamente por el framework cuando se completa la tarea.

El método `done()` proporciona un punto de extensión útil para ejecutar código adicional justo después de que la tarea `FutureTask` se haya completado, independientemente de su resultado o estado de finalización.

Dentro del método `done()` sobrescrito, podemos realizar diversas operaciones de post-procesamiento, como:

- Generar un informe o registrar información sobre la finalización de la tarea.
- Enviar resultados por correo electrónico o notificaciones.
- Liberar recursos que se estuvieran utilizando durante la ejecución de la tarea (ej. conexiones a bases de datos, ficheros abiertos, etc.).
- Realizar operaciones de limpieza o rollback si la tarea ha fallado o ha sido cancelada.

Para ello, dentro del método `done()`, se puede consultar el estado final (por ejemplo, `isCancelled()` o intentar `get()` para detectar si hubo una excepción) para adaptar la lógica de post-procesamiento.

Si desde el método `done()` sobrescrito se necesita acceder al valor retornado por la tarea (en caso de que haya finalizado normalmente), se puede utilizar el método `get()` del `FutureTask`.

Sin embargo, es importante tener en cuenta que llamar a `get()` dentro de `done()` podría bloquear el hilo que invoca a `done()` (que suele ser un hilo del _executor framework_), por lo que se debe utilizar con precaución y evitar operaciones bloqueantes prolongadas dentro de `done()` para no afectar al rendimiento del executor.

Es fundamental entender que desde el método `done()` no se puede cambiar el valor retornado o el estado de la tarea (éxito, fallo, cancelación), ya que la tarea ya se ha completado en el momento en que se invoca `done()`. `done()` solo permite realizar acciones después de la finalización de la tarea, sin modificar su resultado o estado.

El _hook method_ `done()` es invocado por el mismo hilo trabajador del Executor que ejecutó la tarea. Su ejecución tiene lugar después de que el resultado se establece internamente (vía `set()` o `setException()`) pero _antes_ de que los hilos que están bloqueados en `Future.get()` sean notificados y liberados. Esta secuencia de eventos garantiza que cualquier lógica crítica en `done()` (como la liberación de recursos) se ejecute de forma atómica y determinista lo más rápido posible, minimizando el tiempo de retención de recursos.

Por ejemplo, la clase `ExecutorCompletionService` hace uso de una extensión de la clase `FutureTask`, llamada `ExecutorCompletionService.QueueingFuture`, que proporciona un ejemplo concreto y relevante de cómo se puede sobrescribir el método `done()` para implementar una funcionalidad adicional al completarse una tarea. En `ExecutorCompletionService.QueueingFuture`, el método `done()` sobrescrito se utiliza para que cada `Future` ejecutado por el executor asociado al `ExecutorCompletionService` se auto-encole en la cola de tareas completadas cuando termine su ejecución. Esto permite al `ExecutorCompletionService` proporcionar una forma eficiente de recuperar los resultados de las tareas en el orden en que se completan, independientemente del orden en que se enviaron, facilitando la gestión de múltiples tareas asíncronas y el procesamiento de sus resultados a medida que están disponibles. Este ejemplo ilustra cómo la extensibilidad de `FutureTask` a través del método `done()` permite implementar comportamientos personalizados y adaptar `FutureTask` a necesidades específicas dentro del _executor framework_ y en aplicaciones concurrentes más complejas.

Aunque `FutureTask` es una clase versátil y potente, la decisión de utilizar `FutureTask` directamente o recurrir a otras abstracciones de nivel superior del executor framework dependerá de la complejidad de la tarea concurrente que se desea implementar y de los requisitos específicos de la aplicación.

En general, se puede itilizar `FutureTask` directamente cuando se necesita:

- Implementar una tarea asíncrona personalizada que requiera un control fino sobre su ciclo de vida (cancelación, comprobación de finalización, etc.) y se desee aprovechar la extensibilidad del método done() para añadir lógica de post-procesamiento específica.
- Integrar una tarea asíncrona con componentes existentes que esperan un objeto `Runnable` o `Future` (ya que `FutureTask` implementa ambas interfaces).
- Crear componentes reutilizables que encapsulen tanto la ejecución de una tarea como la gestión de su resultado futuro, proporcionando una interfaz coherente y unificada.

Sin embargo, para otros casos, debemos considerar alternativas de nivel superior (como `ExecutorService`, `CompletableFuture`, etc.), como cuando:

- Se necesita simplemente ejecutar un conjunto de tareas asíncronamente en un thread pool sin requerir un control fino sobre el ciclo de vida de cada tarea individual o lógica de post-procesamiento personalizada. En estos casos, utilizar directamente `ExecutorService` (con métodos como `submit()` o `execute()`) puede ser más sencillo y eficiente.
- Se requiere una programación asíncrona más reactiva y basada en eventos, con mecanismos avanzados para componer y combinar tareas asíncronas, gestionar dependencias, manejar errores y orquestar flujos de trabajo concurrentes complejos. En estos escenarios, `CompletableFuture` (introducido en Java 8) ofrece una alternativa más potente y flexible a `FutureTask`, proporcionando una API más rica y expresiva para la programación asíncrona.
- Se está trabajando con frameworks o bibliotecas que ya proporcionan abstracciones de concurrencia de nivel superior basadas en `ExecutorService` o `CompletableFuture`. En estos casos, es recomendable utilizar las abstracciones proporcionadas por el framework o biblioteca en lugar de implementar soluciones personalizadas con `FutureTask` para mantener la coherencia y aprovechar las funcionalidades integradas."

Por tanto, `FutureTask` sigue siendo una herramienta fundamental en el arsenal de la programación concurrente en Java, especialmente cuando se necesita un control preciso sobre las tareas asíncronas y se desea extender su funcionalidad con lógica de post-procesamiento personalizada. Sin embargo, en escenarios más simples o más complejos que requieren abstracciones de nivel superior, otras opciones como `ExecutorService` o `CompletableFuture` pueden ser más adecuadas y eficientes.

### Proyecto FutureTask

En este proyecto crearemos dos _FutureTask_ que envuelve dos _Callable_ que calculan dos factoriales distintos. La primera _FutureTask_ será ejecutada a través de un hilo que crearemos expresamente para ello y la segunda _FutureTask_ será enviada a un ejecutor.

Las _FutureTask_ están diseñadas para que muestren por pantalla cuando se han completado si ha sido cancelada, ha finalizado el cálculo correctamente o se ha producido una excepción.

**Proyecto FutureTask** · [▶ Replit](https://repl.it/@PedroJoya/PR040-FutureTask)

*Clases del proyecto en Moodle: `Main` · `LogFutureTask` · `FactorialTask` (aquí solo está `Main`).*

```java
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Main {

    public static void main(String[] args) throws InterruptedException {
        final DateTimeFormatter dateTimeFormatter =
                DateTimeFormatter.ofPattern("HH:mm:ss");
        ExecutorService executor = Executors.newCachedThreadPool();
        LogFutureTask<Integer> task1 = new LogFutureTask<>(new FactorialTask(-1));
        LogFutureTask<Integer> task2 = new LogFutureTask<>(new FactorialTask(4));
        Thread thread = new Thread(task1);
        System.out.printf("%s - %s - Task1 started\n",
                Thread.currentThread().getName(),
                dateTimeFormatter.format(LocalTime.now()));
        thread.start();
        System.out.printf("%s - %s - Task2 sent\n",
                Thread.currentThread().getName(),
                dateTimeFormatter.format(LocalTime.now()));
        executor.submit(task2);
        executor.shutdown();
        TimeUnit.SECONDS.sleep(2);
        //task1.cancel(true);
        //task2.cancel(true);
        thread.join();
        executor.awaitTermination(1, TimeUnit.MINUTES);
    }

}
```

---

## 8.19 ExecutorCompletionService
### ExecutorCompletionService

En el modelo típico de ejecución de tareas concurrentes con un ejecutor (`ExecutorService`) y objetos `Future`, cuando enviamos una tarea (`Runnable` o `Callable`) al ejecutor mediante alguno de sus métodos (`submit()`, `execute()`, etc.), el hilo que envía la tarea (por ejemplo, el hilo principal de la clase `Main` en los proyectos anteriores) es también el responsable de obtener el objeto `Future` retornado y, posteriormente, procesar el resultado de la tarea (mediante el método `get()` del `Future`). Este enfoque se puede considerar síncrono en el sentido de que el hilo que inicia la tarea es también el que espera y procesa su resultado (aunque la ejecución de la tarea en sí sea asíncrona en otro hilo del thread pool del ejecutor). Además, la obtención del valor mediante el método `get()` del `Future` es bloqueante, lo que refuerza la idea de un modelo de "procesamiento futuro síncrono" (_synchronous future processing_).

Sin embargo, en ciertas ocasiones, este modelo síncrono de procesamiento de resultados puede ser limitante o poco eficiente, especialmente cuando se necesita independizar completamente el envío de tareas en un hilo y el procesamiento de los resultados en otro hilo distinto o cuando se desea realizar un procesamiento asíncrono del resultado (en contraste con el procesamiento futuro asíncrono descrito en el párrafo anterior, que sigue siendo síncrono desde la perspectiva del hilo que inicia la tarea y procesa el resultado).

Para abordar estas limitaciones y permitir un procesamiento verdaderamente asíncrono de los resultados de las tareas concurrentes, la API de concurrencia de Java proporciona un mecanismo especializado representado por la interfaz `CompletionService` (servicio de completitud), cuya implementación principal es la clase `ExecutorCompletionService`.

Este mecanismo define una interfaz para un servicio especializado dedicado a la gestión de los resultados de tareas completadas de tipo `V`. Este mecanismo nos permite crear un objeto que actúa como servicio intermedio de almacenaje de los objetos `Future` correspondientes a tareas `Callable` que han completado su ejecución. De esta manera, el procesamiento de los resultados puede llevarse a cabo asíncronamente en hilos diferentes a los que enviaron las tareas, desacoplando completamente el envío de tareas de su procesamiento de resultados.

El `ExecutorCompletionService<V>` es una abstracción vital para el procesamiento de lotes de tareas donde la prioridad es gestionar los resultados en el orden en que finalizan, en lugar del orden en que fueron sometidos. Implementa el patrón CompletionService que logra un desacoplamiento eficiente entre la producción de la tarea y el consumo de sus resultados.

La clase principal que implementa este mecanismo es `ExecutorCompletionService`, que proporciona una implementación concreta de la interfaz `CompletionService` basada en la combinación de dos componentes principales:

1. Un `ExecutorService` (el **productor de la ejecución**): Responsable de ejecutar las tareas en su pool de hilos.
2. Una `BlockingQueue<Future<V>>` (el **broker de resultados**): La cola de completitud interna, típicamente una `LinkedBlockingQueue`.

El productor (la lógica que somete las tareas al `ExecutorCompletionService`) y el consumidor (el hilo que espera los resultados) operan de manera independiente.

`ExecutorCompletionService` usa internamente un objeto ejecutor que implementa la interfaz `ExecutorService` y que deberemos suministrar en la construcción del `ExecutorCompletionService`.

Las tareas se envían al `ExecutorCompletionService`, que las pasa al `ExecutorService` para su ejecución. Cuando una tarea finaliza, ya sea correctamente o mediante una excepción, su resultado no espera a ser consultado; en su lugar, se encola automáticamente en la `BlockingQueue`.

La `BlockingQueue` actúa como un _buffer_ o cola de tareas completadas, almacenando los `Future` en el orden en que las tareas finalizan su ejecución, permitiendo que los hilos consumidores recuperen los resultados en el orden de finalización. El hilo consumidor puede utilizar los métodos `take()` o `poll()` en el `ExecutorCompletionService` para extraer de la cola los `Future` ya terminados.

### Funcionamiento interno

Para que esto sea posible, cada vez que el servicio recibe una tarea en forma de `Callable<V>` o de `Runnable` a través del método `submit()`, crea internamente, a partir del `Callable` o `Runnable` proporcionado, un objeto de la clase interna `QueuingFuture`, que extiende de la clase `FutureTask<V>`. La clase `QueuingFuture` se caracteriza principalmente porque sobrescribe el método `done()` heredado de `FutureTask`, modificando su comportamiento para que, cuando el `Callable` o `Runnable` subyacente se haya completado (ya sea normalmente o con excepción), el propio objeto `QueuingFuture` se auto-encole en la `BlockingQueue` gestionada por el `ExecutorCompletionService`. De esta manera, `QueuingFuture` actúa como un intermediario entre el `Callable` o `Runnable` enviado al servicio y la `BlockingQueue` de resultados, asegurando que cada `Future` se encole en la cola de bloqueo automáticamente cuando la tarea asociada finaliza su ejecución.

### Interfaz CompletionService

La clase `ExecutorCompletionService` implementa la interfaz `CompletionService<V>`, que define la interfaz o contrato para cualquier servicio de gestión de resultados de tareas completadas de tipo `V`. La interfaz `CompletionService<V>` establece los métodos genéricos que cualquier implementación de un servicio de completación de tareas debe proporcionar, incluyendo métodos para enviar tareas al servicio y para extraer objetos `Future` del mismo. `ExecutorCompletionService` es simplemente una implementación concreta de la interfaz `CompletionService<V>` que utiliza un ejecutor interno y una `BlockingQueue` para gestionar los `Future` completados, pero podrían existir otras implementaciones alternativas de `CompletionService<V>` con diferentes mecanismos internos de gestión de tareas y resultados (aunque en la API estándar de Java no se proporcionan otras implementaciones directamente).

![Interfaces y clases de ExecutorCompetionService](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/242057/mod_resource/content/10/files/executorcompletionservice.png)
*Figura: Interfaces y clases de ExecutorCompetionService* (imagen alojada en Moodle: hace falta tener la sesión iniciada para verla)

ExecutorCompetionService

De esta manera, el objeto `ExecutorCompletionService` actúa como puente entre una serie de hilos productores que le envían tareas a través de su método `submit()`, desacoplando completamente la producción de tareas de su procesamiento de resultados. Por otro lado, otra serie de hilos consumidores pueden extraer los objetos `Future` resultantes de la ejecución de las tareas de la cola de bloqueo del `ExecutorCompletionService`, por ejemplo a través de su método `poll()`, para procesar los resultados de forma asíncrona y en paralelo a la ejecución de las tareas.

Este mecanismo permite un procesamiento verdaderamente asíncrono de las tareas y sus resultados, donde los hilos productores se dedican exclusivamente a enviar tareas al ejecutor, sin preocuparse por esperar o procesar sus resultados, y los hilos consumidores se encargan exclusivamente de recuperar y procesar los resultados a medida que están disponibles en la cola de bloqueo.

### Limitaciones

Sin embargo, este mecanismo tiene la limitación de que los hilos consumidores de resultados tan solo puede obtener los objetos `Future` de aquellas tareas que hayan finalizado su ejecución. Esta limitación es inherente al diseño de `CompletionService`, que prioriza el procesamiento de los resultados en el orden de finalización de las tareas, simplificando el modelo de programación y facilitando la implementación de patrones de procesamiento asíncrono basados en la disponibilidad de resultados.

Como consecuencia de esta limitación, los hilos consumidores únicamente pueden ser usados para obtener el resultado de las tareas y no para otras operaciones de control sobre las tareas individuales, como por ejemplo la cancelación de las tareas o la comprobación de su estado de ejecución antes de su finalización.

De hecho, cuando un hilo consumidor extraiga un `Future` de la cola del `ExecutorCompletionService`, dicho `Future` forzosamente habrá sido completado (`isDone()` retornará `true`), lo que garantiza que el resultado de la tarea está disponible y listo para ser procesado. Por lo tanto, si se llama al método `get()` sobre un `Future` extraído del `ExecutorCompletionService`, nunca quedará bloqueado, ya que la tarea asociada ya habrá finalizado su ejecución y el resultado estará inmediatamente disponible.

### Envío de tareas

La interfaz `CompletionService<V>` proporciona una serie de métodos para enviar tareas al servicio. Es importante destacar que estos métodos `submit()` son análogos a los métodos `submit()` definidos en la interfaz `ExecutorService`, pero adaptados para integrarse con el mecanismo de completitud de tareas proporcionado por `CompletionService`:

- `submit(Callable<V> callable)`: Este método envía un `Callable<V>` al ejecutor interno del `ExecutorCompletionService` para que sea ejecutado. El resultado de la tarea (retornado por el `Callable`) será encolado en el servicio automáticamente cuando la tarea finalice su ejecución.
- `submit(Runnable runnable, V returnValue)`: Este método envía un `Runnable` al ejecutor interno. Una vez concluida su ejecución (el método `run()` del `Runnable` haya retornado), el valor `returnValue` indicado en el segundo argumento se establece como el valor del `Future<V>` que es encolado en el servicio. Este método permite adaptar un `Runnable` (que no retorna ningún valor) para que se integre con el mecanismo de completación de tareas de `CompletionService`, proporcionando un valor predeterminado como resultado de la tarea.

Es fundamental tener en cuenta que, aunque estos métodos `submit()` retornan un `Future<V>`, no debemos usar estos `Future` directamente para obtener los resultados de las tareas en el hilo que envía las tareas (hilos productores). De hecho, todo el propósito de usar un `CompletionService` es precisamente evitar que los hilos productores actúen como consumidores de los resultados, desacoplando completamente el envío de tareas del procesamiento de resultados. Los objetos `Future` retornados por `submit()` están destinados a ser gestionados internamente por el `ExecutorCompletionService` y encolados en su cola de bloqueo cuando las tareas finalicen, para que sean posteriormente extraídos y procesados por los hilos consumidores.

### Extracción de resultados

Por otra parte, la interfaz `CompletionService<V>` proporciona una serie métodos para obtener los objetos `Future<V>` correspondiente al resultado de la ejecución de las tareas (es decir, para extraer `Future` de la cola de bloqueo del servicio). Estos métodos permiten a los hilos consumidores recuperar los resultados de las tareas completadas de la cola de bloqueo del `ExecutorCompletionService` y procesarlos de forma asíncrona:

- `Future<V> poll()`: Este método intenta extraer inmediatamente un objeto `Future<V>` de la cola interna del servicio. Si la cola no está vacía (es decir, si hay alguna tarea completada cuyo `Future` está en la cola), extrae y retorna el `Future<V>` correspondiente al resultado de la siguiente tarea completada en la cola. Si la cola está vacía (es decir, si no hay tareas completadas en la cola en ese momento), retorna `null` inmediatamente, sin bloquear el hilo llamador. `poll()` proporciona un _polling_ no bloqueante de la cola de resultados, permitiendo a los hilos consumidores comprobar periódicamente si hay nuevos resultados disponibles y procesarlos si los hay, sin quedar bloqueados indefinidamente si no hay resultados inmediatamente disponibles.
- `Future<V> poll(long timeout, TimeUnit unit)`: Este método intenta extraer un objeto `Future<V>` de la cola interna del servicio, pero esperando un tiempo máximo especificado si la cola está vacía. Si hay algún `Future<V>` disponible en la cola (inmediatamente o después de esperar un tiempo), extrae y retorna el `Future<V>` correspondiente al resultado de la siguiente tarea completada. Si la cola permanece vacía durante el tiempo máximo especificado (`timeout`), retorna `null`. Si el hilo es interrumpido mientras espera a que haya un `Future<V>` disponible en la cola, lanza la excepción `InterruptedException`. `poll(long timeout, TimeUnit unit)` proporciona un _polling_ bloqueante con _timeout_ de la cola de resultados, permitiendo a los hilos consumidores esperar un tiempo máximo a que haya nuevos resultados disponibles y procesarlos si los hay, evitando un _polling_ continuo y consumo innecesario de recursos (como en el caso de `poll()`), pero sin quedar bloqueados indefinidamente si no hay resultados disponibles inmediatamente (como en el caso de `take()`).
- `Future<V> take()`: Este método extrae siempre un objeto `Future<V>` de la cola interna del servicio, bloqueando el hilo llamador hasta que la cola tenga algún elemento. Es decir, `take()` espera indefinidamente hasta que haya al menos un `Future<V>` disponible en la cola (lo que indica que alguna tarea se ha completado y su `Future` ha sido encolado). Una vez que hay un `Future<V>` disponible en la cola, `take()` extrae y retorna el `Future<V>` correspondiente al resultado de la siguiente tarea completada. Si el hilo es interrumpido mientras espera a que haya un `Future<V>` disponible en la cola, lanza la excepción `InterruptedException`. `take()` proporciona un bloqueo indefinido hasta que haya resultados disponibles en la cola, siendo adecuado para hilos consumidores que se dedican exclusivamente a procesar resultados y pueden esperar indefinidamente a que lleguen nuevos resultados.

La elección entre `poll()`, `poll(long timeout, TimeUnit unit)` y `take()` dependerá de las necesidades específicas de procesamiento de resultados de la aplicación y del comportamiento deseado para los hilos consumidores. `poll()` es adecuado para _polling_ no bloqueante y comprobación periódica de resultados, `poll(timeout, TimeUnit unit)` para _polling_ bloqueante con _timeout_ y espera limitada de resultados, y `take()` para bloqueo indefinido y espera incondicional de resultados.

![Interfaces y clases de ExecutorCompetionService](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/242057/mod_resource/content/10/files/completionservice.png)
*Figura: Interfaces y clases de ExecutorCompetionService* (imagen alojada en Moodle: hace falta tener la sesión iniciada para verla)

ExecutorCompetionService

### Comparación con CompletableFuture

Aunque `ExecutorCompletionService` proporciona un mecanismo útil para el procesamiento asíncrono de resultados de tareas concurrentes, es importante ser consciente de sus limitaciones en comparación con abstracciones de concurrencia más avanzadas disponibles en Java (como `CompletableFuture` introducido en Java 8 o _reactive streams_). Las principales limitaciones de `ExecutorCompletionService` incluyen:

- **Limitación al procesamiento de resultados en el orden de finalización**: `ExecutorCompletionService` garantiza que los resultados se procesen en el orden en que las tareas finalizan, independientemente del orden en que se enviaron. Si se necesita procesar los resultados en un orden diferente (ej. orden de envío, orden lógico basado en dependencias entre tareas, etc.), `ExecutorCompletionService` no proporciona mecanismos directos para implementar este tipo de procesamiento y se requerirían soluciones más complejas o alternativas.
- **Falta de control fino sobre las tareas individuales**: Como se mencionó anteriormente, `ExecutorCompletionService` se centra principalmente en la gestión de los resultados de las tareas completadas y no proporciona mecanismos directos para controlar individualmente las tareas mientras están en ejecución. Operaciones como la cancelación individual de tareas, la comprobación de su estado de ejecución antes de la finalización o la gestión de dependencias entre tareas no son fácilmente implementables con `ExecutorCompletionService` y requerirían utilizar otras abstracciones o mecanismos adicionales.
- **Dificultad para componer y combinar tareas y manejar errores en flujos de trabajo complejos**: `ExecutorCompletionService` está diseñado principalmente para escenarios donde se envía un conjunto de tareas independientes y se procesan sus resultados a medida que están disponibles. En flujos de trabajo concurrentes más complejos, donde se necesita componer y combinar tareas, establecer dependencias entre ellas, manejar errores de forma centralizada o implementar lógica de reintento o _fallback_, `ExecutorCompletionService` puede resultar limitado y poco expresivo. En estos casos, abstracciones más avanzadas como `CompletableFuture` o _reactive streams_ ofrecen APIs más ricas y flexibles para gestionar la complejidad de los flujos de trabajo concurrentes.

Por tanto, `ExecutorCompletionService` es una herramienta útil para ciertos escenarios de procesamiento asíncrono de resultados, especialmente cuando se trata de tareas independientes y se prioriza el procesamiento de resultados en el orden de finalización. Sin embargo, para aplicaciones concurrentes más complejas que requieren control fino sobre las tareas, procesamiento de resultados en orden específico o gestión avanzada de flujos de trabajo, otras abstracciones de nivel superior como `CompletableFuture` o _reactive streams_ pueden ser más adecuadas y potentes.

### Patrones de uso

Un patrón de uso común de `ExecutorCompletionService` es almacenar una lista de todos los Futures sometidos. Una vez que el primer resultado satisfactorio se obtiene mediante `ecs.take().get()`, el consumidor puede iterar sobre la lista original de Futures pendientes y llamar explícitamente a `f.cancel(true)` para detener el resto de las tareas en curso.

### Proyecto ExecutorCompletionService

En este proyecto vamos a desarrollar una aplicación en la que varios hilos solicitantes solicitan el cálculo de factoriales a un `ExecutorCompletionService`. Por otro lado, un hilo consumidor de resultados va obteniendo del `ExecutorCompletionService` los resultados uno a uno y los muestra por pantalla.

La tarea de cálculo que se envía está representada por la clase `Task`, que implementa la interfaz `Callable<FactorialCalculation>`. El resultado del cálculo está representado por la clase `FactorialCalculation`, que contiene información sobre quién la solicitó, cuándo, con qué valor, y el resultado obtenido o la excepción lanzada durante el cálculo.

Para representar el hecho de que haya un resultado o se haya producido una excepción definimos una clase `ResultOrThrowable<T>`.

**Proyecto ExecutorCompletionService** · [▶ Replit](https://repl.it/@PedroJoya/PR039-ExecutorCompletionService)

*Clases del proyecto en Moodle: `Main` · `ResultOrThrowable` · `FactorialCalculation` · `Task` · `TaskProducer` · `TaskConsumer` (aquí solo está `Main`).*

```java
import java.util.concurrent.*;

class Main {

    public static void main(String[] args) {
        ExecutorService executor = Executors.newCachedThreadPool();
        CompletionService<FactorialCalculation> completionService
                = new ExecutorCompletionService<>(executor);
        Thread taskProducer1 = new Thread(new TaskProducer("Task producer 1", completionService));
        Thread taskProducer2 = new Thread(new TaskProducer("Task producer 2", completionService));
        Thread taskConsumer = new Thread(new TaskConsumer(completionService));
        taskProducer1.start();
        taskProducer2.start();
        taskConsumer.start();
        try {
            TimeUnit.SECONDS.sleep(15);
            taskConsumer.interrupt();
            taskConsumer.join();
        } catch (InterruptedException ignored) {
        } finally {
            executor.shutdownNow();
        }
    }

}
```

---

## Esquema

| Concepto | Sintaxis | Comportamiento |
| --- | --- | --- |
| Ejecutor | `Executor` · `ExecutorService` · `ThreadPoolExecutor` | Separa la tarea (qué hacer) de su ejecución (qué hilo y cuándo) con un _thread pool_ (8.1–8.2) |
| Enviar un `Runnable` | `executor.execute(runnable)` | No bloquea y no devuelve nada (8.2) |
| Configurar el pool | `corePoolSize`, `maximumPoolSize`, `keepAliveTime`, `workQueue` | Crear hilo hasta _core_ → encolar → crecer hasta _max_ si la cola está llena → rechazar (8.3) |
| Métodos informativos | `getPoolSize()`, `getActiveCount()`, `getLargestPoolSize()`... | Estado del pool; el cast `(ThreadPoolExecutor)` permite usarlos (8.3) |
| Terminar | `shutdown()` / `shutdownNow()` + `awaitTermination()` | Cierre ordenado o inmediato; `awaitTermination` es el `join()` del ejecutor (8.4) |
| Ejecutor _AutoCloseable_ | `try (ExecutorService e = ...) {}` | `close()` hace `shutdown()` y espera (8.4) |
| _Cached thread pool_ | `Executors.newCachedThreadPool()` | Core 0, máximo ilimitado, `SynchronousQueue`, hilos inactivos mueren a los 60 s (8.5) |
| _Fixed thread pool_ | `Executors.newFixedThreadPool(n)` | Core = máximo = n, `LinkedBlockingQueue` ilimitada (8.6) |
| Tarea con resultado | `Callable<V>` → `V call() throws Exception` | Devuelve un valor y puede lanzar excepciones comprobadas (8.7) |
| Resultado futuro | `Future<V>`: `get()`, `cancel()`, `isDone()`, `state()`, `resultNow()` | `get()` bloquea hasta que la tarea termina (8.8) |
| Enviar y obtener `Future` | `submit(callable)` / `submit(runnable)` | Como `execute()` pero con `Future` (8.9) |
| Varias tareas, todas | `invokeAll(tasks)` | Bloquea hasta que terminan todas; devuelve la lista de `Future` (8.10) |
| Varias tareas, la primera | `invokeAny(tasks)` | Devuelve el resultado de la primera que acaba bien y cancela el resto (8.11) |
| Fábrica de hilos | `ThreadFactory` → `newThread(runnable)` | Personaliza los hilos que crea el ejecutor (8.12) |
| Tareas rechazadas | `RejectedExecutionHandler` · `AbortPolicy`, `CallerRunsPolicy`, `DiscardPolicy`, `DiscardOldestPolicy` | Qué hacer cuando el ejecutor no admite una tarea (8.13) |
| Planificar | `schedule(tarea, delay, unit)` → `ScheduledFuture` | Ejecuta la tarea tras un retardo (8.14–8.15) |
| Periódica | `scheduleAtFixedRate(...)` / `scheduleWithFixedDelay(...)` | Periodo desde el inicio / retardo desde el final de cada ejecución (8.16) |
| Cancelar periódica | `future.cancel(true)` · `setRemoveOnCancelPolicy(true)` | Para la repetición y la quita de la cola (8.17) |
| `FutureTask` | `new FutureTask<>(callable)` | `Runnable` + `Future`: se puede ejecutar con un `Thread` o un ejecutor; `done()` al acabar (8.18) |
| Resultados por orden de llegada | `ExecutorCompletionService` · `take()` / `poll()` | Entrega los `Future` según terminan, no según se enviaron (8.19) |

## Relaciones

- [[03 - Gestión de hilos#9.1 Patrón jefe-trabajador (Master-Worker)|Patrón jefe-trabajador]]: el ejecutor es su implementación en Java.
- [[03 - Gestión de hilos#3.3 La interfaz Runnable|3.3 La interfaz Runnable]] y [[03 - Gestión de hilos#3.11 ThreadFactory|3.11 ThreadFactory]]: las tareas y la fábrica de hilos que usa el ejecutor.
- [[03 - Gestión de hilos#3.7 Esperar la finalización de un hilo|3.7 join()]]: lo que sustituye `awaitTermination()`.
- [[05 - Barreras]]: tema anterior con apuntes (los Temas 6 y 7 aún no están).
- [[08 - Ejercicios del Tema 8]]: ejercicios del tema (8.1: tablas de potencias con `CachedThreadPool` y `FixedThreadPool`).

## Para repasar

- [ ] Tres costes de crear un hilo a mano y cómo los evita un _thread pool_ (8.1).
- [ ] Qué limitaciones tiene `Executor` y qué añade `ExecutorService` (8.2).
- [ ] Orden de decisión de `ThreadPoolExecutor` al recibir una tarea: _core_, cola, _max_, rechazo (8.3).
- [ ] Diferencia entre `getPoolSize()` y `getLargestPoolSize()` (8.3).
- [ ] `shutdown()` frente a `shutdownNow()`; por qué `awaitTermination()` va después (8.4).
- [ ] Configuración interna de `newCachedThreadPool()`, `newFixedThreadPool(n)` y `newSingleThreadExecutor()` y el riesgo de cada uno (8.5–8.6).
- [ ] Diferencias entre `Runnable` y `Callable` (8.7).
- [ ] Qué hace `cancel(mayInterruptIfRunning)` según el estado de la tarea (8.8).
- [ ] `submit()` frente a `execute()`; `invokeAll()` frente a `invokeAny()` (8.9–8.11).
- [ ] Las cuatro políticas de rechazo predefinidas y el peligro de bloquear en el _handler_ (8.13).
- [ ] `scheduleAtFixedRate()` frente a `scheduleWithFixedDelay()` (8.16).
- [ ] Cómo cancelar una tarea periódica y terminar un `ScheduledThreadPoolExecutor` (8.17).
- [ ] Para qué sirve `FutureTask` y su método `done()` (8.18).
- [ ] Qué aporta `ExecutorCompletionService` frente a recorrer una lista de `Future` (8.19).
