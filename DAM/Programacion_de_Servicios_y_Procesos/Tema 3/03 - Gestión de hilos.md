---
asignatura: PSyP
tema: 3
tipo: tema
estado: completo
fecha: 2026-11-02
tags:
  - DAM/tema
  - DAM/psyp/gestion-hilos
  - DAM/psyp/hilos
  - DAM/psyp/estados-hilo
  - DAM/psyp/comunicacion-hilos
  - DAM/psyp/thread
  - DAM/psyp/runnable
  - DAM/psyp/prioridad
  - DAM/psyp/interrupcion
  - DAM/psyp/sleep
  - DAM/psyp/join
  - DAM/psyp/daemon
  - DAM/psyp/excepciones-hilos
  - DAM/psyp/threadgroup
  - DAM/psyp/threadfactory
  - DAM/psyp/threadlocal
---

# 3 · Gestión de hilos

> [!info] Asignatura
> [[DAM/Programacion_de_Servicios_y_Procesos/Indice|Programación de Servicios y Procesos]] · Tema 3 · Gestión de hilos

## Índice del tema

- [[#3.1 Introducción a los hilos]] ✅
- [[#3.2 La clase Thread]] ✅
- [[#3.3 La interfaz Runnable]] ✅
- [[#3.4 Prioridad de los hilos]] ✅
- [[#3.5 Interrumpir un hilo]] ✅
- [[#3.6 Dormir un hilo]] ✅
- [[#3.7 Esperar la finalización de un hilo]] ✅
- [[#3.8 Hilos daemon]] ✅
- [[#3.9 UncaughtExceptionHandler]] ✅
- [[#3.10 ThreadGroup]] ✅
- [[#3.11 ThreadFactory]] ✅
- [[#3.12 ThreadLocal]] ✅

---

## 3.1 Introducción a los hilos

### 1. Proceso

En el mundo actual de la informática, la concurrencia se ha convertido en un concepto fundamental en el desarrollo de software. Cuando hablamos de concurrencia en ordenadores, nos referimos a la capacidad de un sistema para ejecutar múltiples tareas o partes de un programa aparentemente al mismo tiempo. Esta simultaneidad puede ser real, si el ordenador tiene más de un procesador o un procesador con varios núcleos (donde las tareas se ejecutan en paralelo en diferentes núcleos), o simulada, si el ordenador sólo dispone de un único núcleo de procesamiento (donde el sistema operativo alterna rápidamente entre las tareas, dando la ilusión de simultaneidad). Todos los sistemas operativos modernos permiten la ejecución de tareas concurrentes.

> [!definition] Proceso
> Unidad de reserva de memoria y de protección del sistema operativo

Un proceso es, desde la perspectiva del sistema operativo, la unidad básica de asignación de recursos del sistema, como memoria, ficheros abiertos, y otros recursos del sistema. También es una unidad de protección, ya que los procesos suelen tener espacios de memoria aislados entre sí, lo que impide que un proceso interfiera directamente con la memoria de otro proceso (protección de memoria).

Cuando iniciamos un programa, el sistema operativo crea un nuevo proceso para ejecutar ese programa. Cada proceso tiene su propio espacio de direcciones de memoria, y el sistema operativo gestiona y planifica la ejecución de los procesos, repartiendo el tiempo de la CPU entre ellos para lograr la multitarea a nivel de proceso.

### 2. ¿Qué es un hilo?

> [!definition] Hilo
> Unidad de ejecución de conjunto de instrucciones

Dentro de un proceso, podemos tener múltiples hilos de ejecución (o hebras), también conocidos como **threads** en inglés. Un hilo es la unidad básica de ejecución dentro de un proceso.

Podemos definir un hilo como una **secuencia de instrucciones que se ejecuta de forma concurrente con otros hilos dentro del mismo proceso**.

A diferencia de los procesos, **los hilos comparten el mismo espacio de memoria y los recursos del proceso al que pertenecen**, lo que facilita la comunicación y el intercambio de datos entre ellos, pero también requiere mecanismos de sincronización para evitar problemas de concurrencia (como condiciones de carrera o corrupción de datos).

Un proceso siempre tiene al menos un hilo, que es el hilo principal o hilo inicial. Este hilo principal puede, a su vez, crear nuevos hilos para realizar tareas en paralelo.

![Procesos e hilos](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/242057/mod_resource/content/10/files/processes_and_threads.png)
*Procesos e hilos*

### 3. Hilo vs. Proceso

Aunque procesos e hilos permiten lograr concurrencia en un sistema informático, existen diferencias fundamentales entre ellos que debemos comprender para decidir cuándo es más apropiado utilizar procesos o hilos en el diseño de nuestras aplicaciones concurrentes.

Los hilos no pueden ejecutarse por sí solos, necesitan estar contenidos en un proceso padre. Cuando se crea un proceso (cuando se lanza la ejecución de un programa), se crea dentro de él un hilo principal, que puede, a su vez, crear tantos hilos como desee, que pasarán a ejecutarse contenidos dentro del proceso.

Los hilos del mismo proceso comparten el espacio de memoria del éste, incluyendo datos, código y recursos, mientras que los procesos generalmente disponen de espacios de memoria independientes.

La memoria necesaria para un hilo es menor que la necesaria para un proceso, porque un hilo comparte gran parte de los recursos del proceso padre. Por ejemplo, los siguientes elementos son compartidos por todos los hilos del proceso:

- Espacio de Direcciones de Memoria:
    - Código
    - Datos globales
    - _heap_.
- Recursos del Sistema Operativo: Descriptores de archivos, señales, etc.

Sin embargo, cada hilo dispone de su propio **TCB (_Thread Control Block_, bloque de control de hilo)**. La TCB es una estructura de datos fundamental utilizada por el sistema operativo para gestionar y mantener toda la información esencial de un **hilo de ejecución** (o _thread_). Es el equivalente del PCB (_Process Control Block_) para los hilos, pero contiene la información específica del hilo, mientras que el proceso al que pertenece el hilo tiene su propia PCB para la información compartida.

La TCB contiene la información privada del hilo, la cual es crucial para su ejecución y para que el sistema operativo pueda realizar tareas como la planificación y el cambio de contexto. Los campos almacenados en la TCB típicamente incluyen:

- **TID (_Thread Identification_):** Un identificador único para el hilo.
- **Contador de programa (_program counter_ o PC):** La dirección de la próxima instrucción a ejecutar, esencial para reanudar la ejecución.
- **Registros de la CPU:** Los valores de los registros del procesador que el hilo estaba utilizando antes de ser interrumpido. Esta información es vital para el **cambio de contexto**.
- **Pila (_stack_):** El puntero o una referencia a la pila de ejecución del hilo, utilizada para llamadas a funciones locales y variables.
- **Estado del hilo (_status_):** El estado actual del hilo (ej. listo, en ejecución, bloqueado).
- **Información de planificación:** Prioridad del hilo, punteros para listas de planificación.
- **Puntero al PCB:** Una referencia al **Bloque de Control de Proceso (PCB)** al que pertenece el hilo, ya que los hilos comparten recursos del proceso padre (como el espacio de direcciones de memoria).
- Almacenamiento local del hilo (TLS, _Thread-Local Storage_)

![TCP de hilo y memoria del proceso](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/242057/mod_resource/content/10/files/threads_vs_process.jpg)
*TCP de hilo y memoria del proceso*

La TCB cumple dos funciones principales:

- **Gestión y seguimiento:** Permite al núcleo del sistema operativo rastrear el estado y la identidad de cada hilo en el sistema.
- **Cambio de contexto:** Cuando el sistema operativo decide interrumpir un hilo para ejecutar otro (un **cambio de contexto**), la TCB se utiliza para guardar el estado actual del hilo que se va a suspender (PC, registros de CPU) en su TCB, y cargar el estado guardado del próximo hilo a ejecutar desde su TCB a los registros de la CPU, permitiendo que el nuevo hilo continúe su ejecución exactamente desde donde se detuvo.

Dado que los hilos dentro del mismo proceso comparten el espacio de memoria, el cambio de contexto entre hilos es significativamente **más rápido** (menos costoso) que el cambio de contexto entre procesos, ya que no es necesario vaciar y recargar la caché y el TLB (_Translation Lookaside Buffer_, caché de traducción de direcciones virtuales a dirección físicas) como ocurre con el cambio de contexto entre procesos (donde se cambia todo el espacio de direcciones).

Los hilos del mismo proceso interactúan normalmente a través de mecanismos de sincronización establecidos por el desarrollador, mientras que los procesos interactuán entre sí a través de mecanismos de sincronización dados por el propio sistema.

### 4. ¿Para qué se usan los hilos?

Los hilos son usados normalmente para, dentro de un proceso, llevar a cabo distintas tareas simultáneamente, o para realizar tareas costosas en tiempo sin detener el resto del programa.

Por ejemplo en un proceso correspondiente a un editor de textos, podemos tener un hilo encargado de estar llevando a cabo la comprobación ortográfica del texto, o guardando automáticamente en documento en segundo plano cada cierto tiempo. Otro ejemplo típico es el de un servidor web que cada vez que recibe una petición crea uno nuevo para atenderla, permitiendo seguir recibiendo peticiones en el hilo principal.

Otro caso de uso habitual es cuando una aplicación debe descargar varios archivos de internet simultáneamente. Podríamos crear un hilo diferente para cada descarga de archivo. De esta manera, si una descarga se ralentiza (por ejemplo, debido a una conexión de red lenta o a un servidor remoto con baja capacidad de respuesta), sólo se bloqueará el hilo encargado de esa descarga específica, pero los otros hilos de descarga podrán seguir funcionando y descargando otros archivos en paralelo, sin que la aplicación se quede "colgada" o deje de responder. Una vez que todos los hilos de descarga hayan terminado, el hilo principal podría notificar al usuario que todas las descargas se han completado.

En los entornos gráficos (como aplicaciones de escritorio con ventanas, aplicaciones móviles, etc.), el hilo principal de una aplicación corresponde normalmente a lo que se conoce como hilo de la interfaz de usuario (UI thread o hilo de eventos). La misión principal del hilo de la interfaz de usuario es gestionar y actualizar la interfaz gráfica de la aplicación (ventanas, botones, textos, imágenes, etc.) y responder a los eventos e interacciones del usuario (clics de ratón, pulsaciones de teclado, gestos táctiles, etc.).

En estos sistemas, es críticamente importante que el hilo de la interfaz de usuario nunca quede bloqueado por una operación costosa o de larga duración. Si el hilo de la UI se bloquea (por ejemplo, mientras realiza un cálculo complejo, accede a un fichero grande en disco, o espera una respuesta de red), la aplicación dejará de responder a las interacciones del usuario, la interfaz gráfica se congelará o se colgará, y el usuario tendrá la sensación de que la aplicación no funciona correctamente o se ha bloqueado.

Por este motivo, en los entornos gráficos, todas las tareas que no sean prácticamente inmediatas (operaciones de red, acceso a disco, cálculos complejos, etc.) deben llevarse a cabo en hilos secundarios o hilos trabajadores (worker threads), de manera que estos hilos puedan realizar su trabajo en segundo plano y, si se bloquean, no afecten a la capacidad de respuesta y fluidez del hilo de la interfaz de usuario. El hilo de la UI se mantendrá siempre libre y disponible para atender las interacciones del usuario y mantener la interfaz gráfica actualizada y responsiva.

### 5. Ventajas e inconvenientes del uso de hilos

La utilización de hilos en la programación concurrente ofrece una serie de importantes beneficios que pueden mejorar significativamente el rendimiento, la capacidad de respuesta y la eficiencia de nuestras aplicaciones. Los principales beneficios de utilizar hilos son:

- Mejoran el rendimiento de la aplicación en hardware con varios núcleos de procesamiento, ya que se ejecutan en paralelo.
- Incrementan el rendimiento de la aplicación, ya que una llamada de E/S solamente bloqueará el hilo en el que se realiza.
- Aumentan la capacidad de respuesta de la aplicación, ya que un hilo de la UI puede estar atendiendo siempre las peticiones de usuario mientras otros hilos realizan otras tareas más costosas. El resultado es que el usuario no adquiere la sensación de que el programa esté "colgado".
- La comunicación entre hilos se puede realizar mediante variables, ya que todos los hilos del proceso comparten la memoria y los recursos asignados a éste. Sin embargo, este tipo de comunicación hace necesario el establecimiento de métodos de sincronización entre los hilos. En otros casos se lleva a cabo la comunicación entre hilos a través de paso de mensajes, como en el caso de entornos en el que el hilo principal está dedicado a la interfaz de usuario, como en el caso de Android.
- La creación de nuevos hilos necesitan una pila específica para cada uno de ellos.

Los hilos son una herramienta poderosa y fundamental para lograr concurrencia y mejorar el rendimiento y la capacidad de respuesta de las aplicaciones. Son especialmente útiles en situaciones donde:

- Se necesita realizar tareas que pueden ejecutarse en paralelo, aprovechando sistemas con múltiples núcleos de procesamiento.
- Se deben realizar operaciones que pueden ser bloqueantes (como operaciones de E/S, espera de respuestas de red, etc.), sin bloquear la ejecución del resto del programa, especialmente el hilo de la interfaz de usuario en aplicaciones gráficas.
- Se busca mejorar la capacidad de respuesta de la interfaz de usuario, manteniéndola siempre fluida y reactiva a las interacciones del usuario, incluso mientras se realizan tareas costosas en segundo plano.
- Se requiere compartir datos y recursos de forma eficiente entre diferentes partes de un programa, ya que los hilos comparten el espacio de memoria del proceso.

Sin embargo, la programación multihilo también introduce complejidades adicionales que debemos tener en cuenta. La principal complejidad surge de la necesidad de gestionar la concurrencia y la sincronización entre los hilos, para evitar problemas como las condiciones de carrera, los interbloqueos y la inanición.

Además, los programas multihilo pueden ser más difíciles de depurar y probar que los programas secuenciales, debido a la naturaleza no determinista de la ejecución concurrente y a la posibilidad de que los problemas de concurrencia sólo se manifiesten de forma intermitente o en ciertas condiciones de carga.

Dentro de poco, exploraremos en detalle cómo crear y gestionar hilos en Java, cómo sincronizar la ejecución de hilos y el acceso a recursos compartidos, y cómo evitar los problemas comunes de la programación multihilo.

> [!tip] Vídeo
> [Vídeo explicativo](https://www.youtube.com/watch?v=HgD1BjSg7AA)

> [!example]- Ejercicios del apartado (Moodle)
> 1. Explica con tus propias palabras qué se entiende por concurrencia en informática. ¿Cuál es la diferencia entre concurrencia real y simulada? ¿Qué son los hilos y los procesos? ¿Cuál es la relación entre procesos e hilos? ¿Puede un hilo existir fuera de un proceso?
> 2. Define proceso e hilo utilizando las definiciones en recuadros del texto. Expande estas definiciones con tus propias palabras, detallando las características clave de cada uno. ¿Qué es una "unidad de reserva de memoria y de protección"? ¿Qué es una "unidad de ejecución de conjunto de instrucciones"?
> 3. Enumera y explica brevemente al menos 3 diferencias importantes entre procesos e hilos mencionadas en el texto. ¿Qué significa que los hilos "comparten el espacio de memoria del usuario"? ¿Por qué el cambio de estado de un hilo es menos costoso que el de un proceso?
> 4. Describe al menos 3 ejemplos de uso de hilos en aplicaciones informáticas mencionados en el texto (editor de textos, servidor web, aplicación de descarga). Para cada ejemplo, explica qué tarea o tareas se podrían realizar en hilos separados y qué beneficios se obtendrían al usar hilos en ese caso.
> 5. ¿Qué es el hilo de la interfaz de usuario (UI thread) en entornos gráficos? ¿Cuál es su misión principal? ¿Por qué es crítico que el hilo de la UI no se bloquee? ¿Qué consecuencias negativas puede tener bloquear el hilo de la UI para la experiencia del usuario? ¿Qué tipo de tareas no deberían realizarse en el hilo de la UI y deberían delegarse a hilos secundarios?
> 6. Enumera y explica brevemente al menos 4 beneficios de utilizar hilos en la programación concurrente mencionados en el texto. ¿Cómo mejoran los hilos el rendimiento en hardware multinúcleo? ¿Cómo incrementan el rendimiento en operaciones de E/S? ¿Cómo aumentan la capacidad de respuesta de la aplicación? ¿Cómo facilitan la comunicación entre tareas concurrentes?
> 7. En tus propias palabras, resume cuándo consideras que es apropiado utilizar hilos en un programa y cuándo no lo sería. ¿Qué complejidades introduce la programación multihilo? ¿Crees que los beneficios de usar hilos siempre superan las complejidades añadidas? Justifica tu respuesta.

### 6. Los hilos y el sistema operativo

Para entender completamente cómo funcionan los hilos en nuestros programas Java, es importante conocer cómo los sistemas operativos modernos gestionan internamente los hilos y los procesos.

En sistemas operativos que soportan multithreading (multihilo), como Linux y Windows, el sistema operativo mantiene una tabla de procesos que contiene información no sólo sobre los procesos en ejecución, sino también sobre los hilos que pertenecen a cada proceso. Sin embargo, la forma en que se gestiona esta información y se representan los hilos en la tabla de procesos varía ligeramente dependiendo del sistema operativo. A continuación, veremos las diferencias principales en la gestión de hilos entre Linux y Windows.

En Linux, la gestión de hilos se realiza de una forma particular. En lugar de tener una estructura de datos separada para los hilos dentro de un proceso, Linux implementa los hilos como procesos ligeros (_lightweight processes_ o LWPs). Esto significa que cada hilo en Linux se representa en la tabla de procesos del sistema operativo con su propia entrada individual y su propio PID (Process ID), al igual que un proceso "normal". De ahí que se les conozca como procesos ligeros, ya que comparten muchos de los recursos del proceso padre, pero a nivel de sistema operativo se gestionan de forma similar a procesos independientes.

Sin embargo, para indicar que varios de estos "procesos ligeros" pertenecen al mismo proceso, los hilos de un mismo proceso comparten el mismo TGID (Thread Group ID), que corresponde al PID del proceso "padre" al que pertenecen. De esta forma, el sistema operativo Linux puede gestionar y planificar los hilos individualmente (ya que cada uno tiene su propio PID), pero también puede agruparlos y reconocer que pertenecen al mismo proceso (a través del TGID). Esta implementación de hilos como procesos ligeros en Linux tiene algunas implicaciones en cuanto a la gestión de recursos y la planificación, pero en general proporciona un modelo eficiente y flexible para la programación multihilo.

En Windows, la gestión de hilos se realiza de una forma diferente a Linux, con estructuras de datos específicas para representar procesos e hilos. El sistema operativo Windows utiliza dos estructuras de datos principales para gestionar procesos e hilos:

- EPROCESS (Executive Process Block): Es una estructura de datos del kernel de Windows que contiene información a nivel de proceso. Cada proceso en Windows tiene asociado una estructura EPROCESS que contiene información como el PID del proceso, el espacio de direcciones de memoria asignado al proceso, la lista de hilos que pertenecen al proceso, los recursos del sistema que tiene asignados, información de seguridad, etc. La estructura EPROCESS representa al proceso como una entidad contenedora de recursos y de hilos de ejecución.
- ETHREAD (Executive Thread Block): Es otra estructura de datos del kernel de Windows que contiene información a nivel de hilo. Cada hilo de ejecución en Windows tiene asociado una estructura ETHREAD que contiene información como el TID (Thread ID) del hilo, el estado actual del hilo (ejecutándose, listo, bloqueado, etc.), el contador de programa del hilo, la pila del hilo, y un puntero al EPROCESS del proceso al que pertenece el hilo. La estructura ETHREAD representa al hilo como una unidad de ejecución dentro de un proceso.

En Windows, la tabla de procesos (o más correctamente, las estructuras de datos internas del kernel que gestionan procesos e hilos) contiene información tanto a nivel de proceso (a través de las estructuras EPROCESS) como a nivel de hilo (a través de las estructuras ETHREAD). Cada hilo tiene su propio TID (Thread ID), que es un identificador único para cada hilo dentro del sistema Windows. Además, cada ETHREAD está vinculado al EPROCESS del proceso al que pertenece a través del PID de este proceso, estableciendo así la relación jerárquica entre procesos e hilos en Windows.

Este modelo de gestión de hilos en Windows permite al sistema operativo realizar un seguimiento detallado de cada hilo de ejecución y de su proceso padre, y gestionar la planificación y la asignación de recursos de forma eficiente.

Un punto fundamental a destacar es que, en sistemas operativos modernos que soportan multihilo (_multithreading_), **la asignación del núcleo de procesamiento (CPU core) por parte del scheduler (planificador) del sistema operativo se realiza a nivel de hilos, no de procesos**. Esta es una de las ventajas clave del multithreading y una de las razones por las que se utiliza ampliamente en programación concurrente. En lugar de planificar la ejecución de procesos completos, el sistema operativo planifica la ejecución de los hilos individuales dentro de un proceso (o de diferentes procesos). Esto significa que el scheduler del sistema operativo decide qué hilo de entre todos los hilos listos para ejecutarse (de todos los procesos del sistema) se ejecutará a continuación en un núcleo de la CPU, y durante cuánto tiempo. **La unidad de planificación es el hilo, no el proceso**.

De hecho, en sistemas con procesadores multinúcleo (multicore processors), el scheduler del sistema operativo puede ir más allá y asignar diferentes hilos de un mismo proceso a distintos núcleos de procesamiento de la CPU al mismo tiempo. Esto es lo que permite que varios hilos de un mismo proceso se ejecuten verdaderamente en paralelo, en núcleos de CPU separados, aprovechando al máximo la capacidad de procesamiento multinúcleo (multicore parallelism). Los hilos del proceso podrían estar ejecutándose simultáneamente en paralelo en sus respectivos núcleos, realizando trabajo de forma concurrente y reduciendo el tiempo total de ejecución de la aplicación.

Esta capacidad de paralelismo real a nivel de hilos es una de las principales razones por las que se utiliza el multithreading para desarrollar aplicaciones de alto rendimiento que pueden aprovechar al máximo las arquitecturas de hardware modernas con múltiples núcleos de procesamiento.

En sistemas con un único núcleo de procesamiento, la concurrencia de hilos sigue siendo útil para mejorar la capacidad de respuesta y gestionar operaciones bloqueantes, pero el paralelismo es simulado (por tiempo compartido), no real, ya que en un instante de tiempo dado, sólo un hilo puede estar ejecutándose en el único núcleo disponible.

> [!example]- Ejercicios del apartado (Moodle)
> 1. Explica con tus propias palabras cómo gestionan los hilos los sistemas operativos modernos como Linux y Windows. ¿Qué significa que la tabla de procesos contiene información sobre los hilos además de los procesos? ¿Varía la gestión de hilos entre diferentes sistemas operativos?
> 2. Describe cómo se gestionan los hilos en Linux. ¿Qué son los "procesos ligeros" (lightweight processes)? ¿Qué significa que cada hilo en Linux tiene su propio PID? ¿Qué es el TGID y para qué sirve? ¿Por qué se les llama "procesos ligeros" a los hilos en Linux?
> 3. Describe cómo se gestionan los hilos en Windows. ¿Qué son las estructuras EPROCESS y ETHREAD? ¿Qué tipo de información contiene cada una de estas estructuras? ¿Qué es el TID y cómo se relaciona con el PID en Windows? ¿Cómo se representa la relación entre procesos e hilos en la gestión de hilos de Windows?
> 4. Explica por qué es importante el hecho de que la asignación del núcleo de procesamiento por parte del scheduler del sistema operativo se realice a nivel de hilos y no de procesos. ¿Qué implicaciones tiene esto para la programación multihilo? ¿Cómo permite esto aprovechar los sistemas multinúcleo?
> 5. Compara y contrasta las aproximaciones a la gestión de hilos en Linux (procesos ligeros) y Windows (estructuras EPROCESS/ETHREAD). ¿Cuáles crees que son las ventajas y desventajas de cada enfoque? ¿Crees que la diferencia en la gestión de hilos entre sistemas operativos tiene un impacto significativo en la forma en que se programan aplicaciones multihilo en Java? Justifica tu respuesta.

### 7. Estados de un hilo

Para poder gestionar y controlar correctamente los hilos en nuestros programas Java, es fundamental comprender los diferentes estados por los que puede pasar un hilo a lo largo de su ciclo de vida, desde su creación hasta su finalización. Un hilo no está siempre en el mismo estado: puede estar ejecutándose, esperando a que ocurra algo, listo para ejecutarse, o finalizado. Entender estos estados y las transiciones entre ellos es esencial para escribir programas multihilo correctos, eficientes y sin problemas de concurrencia. A lo largo de su ejecución, un hilo puede pasar por los siguientes estados:

![Diagrama de estados de un hilo](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/242057/mod_resource/content/10/files/thread_states.png)
*Diagrama de estados de un hilo*

#### 7.1 Nuevo / Naciendo (new)

El estado **Nuevo / Naciendo (new)** es el estado inicial de un hilo, justo después de su creación. Cuando creamos un nuevo hilo en Java utilizando la palabra clave new (por ejemplo, `Thread miHilo = new Thread(miRunnable);`), se crea el objeto `Thread` correspondiente en memoria, y el hilo entra en el estado "Nuevo" o "Naciendo".

En este estado, el hilo existe, pero aún no está activo y no ha comenzado su ejecución. Todavía no se han asignado recursos del sistema operativo al hilo (más allá de la memoria para el objeto `Thread` en sí), y el hilo no es elegible para ser planificado por el _scheduler_ del sistema operativo.

En este estado, solo podemos realizar operaciones muy básicas sobre el hilo, como configurar su nombre o prioridad, pero no podemos iniciarlo todavía. Para que un hilo "Nuevo" comience a ejecutarse y pase al siguiente estado, debemos iniciarlo explícitamente invocando al método `start()` del objeto `Thread`.

#### 7.2 Listo / Ejecutable (runnable)

Una vez que un hilo "Nuevo" ha sido iniciado mediante la llamada al método start(), el hilo pasa al estado **Listo / Ejecutable** (_runnable_). En este estado, el hilo ya está preparado para ser ejecutado y está compitiendo por tiempo de CPU con otros hilos listos del sistema. El hilo "Listo" ha sido admitido por el _scheduler_ del sistema operativo y se encuentra en la cola de hilos listos (o cola de preparados). Esto significa que el hilo está esperando a que el planificador del sistema operativo le asigne un núcleo de procesamiento (CPU core) para poder comenzar a ejecutar sus instrucciones.

Es importante destacar que estar en estado "Listo" no significa que el hilo se esté ejecutando realmente en ese instante. Significa que está preparado y a la espera de que el _scheduler_ le dé su turno de ejecución. El _scheduler_ es el encargado de decidir cuándo y durante cuánto tiempo cada hilo "Listo" pasa al estado "Corriendo" (running).

La transición del estado "Listo" al estado "Corriendo" es gestionada completamente por el sistema operativo y su planificador, y es transparente para el programador Java.

#### 7.3 Corriendo / En ejecución (running)

Cuando el _scheduler_ del sistema operativo decide asignar tiempo de CPU a un hilo "Listo", el hilo pasa al estado **Corriendo / En ejecución** (_running_). En este estado, el hilo está realmente ejecutando sus instrucciones en un núcleo de procesamiento de la CPU. El hilo "Corriendo" tiene asignado un núcleo de CPU y está progresando en la ejecución de su método `run()` (o el código que se haya definido para el hilo). Durante el tiempo que el hilo permanece en estado "Corriendo", está activamente utilizando la CPU para realizar su tarea.

Un hilo puede permanecer en estado "Corriendo" durante un cierto tiempo (_quantum_) que le asigna el _scheduler_. Después de este tiempo, o si ocurre algún evento que provoque que el hilo deba esperar (por ejemplo, una operación de E/S, espera por un monitor, etc.), el hilo puede volver al estado "Listo" para que el _scheduler_ pueda asignar el núcleo de CPU a otro hilo, o puede pasar a otro estado como "Bloqueado" o "Suspendido".

La transición del estado "Corriendo" de vuelta al estado "Listo" o a otros estados también es gestionada por el sistema operativo y su planificador.

#### 7.4 Bloqueado (blocked)

Un hilo entra en el estado **Bloqueado** (_blocked_) cuando intenta acceder a un recurso compartido (como un objeto, una variable, una sección de código, etc.) que está protegido por un objeto monitor (o cerrojo o mutex) y que en ese momento no está libre, sino que está siendo utilizado por otro hilo.

En Java, los objetos monitor se utilizan para implementar mecanismos de sincronización y exclusión mutua para proteger el acceso concurrente a recursos compartidos y evitar condiciones de carrera.

Cuando un hilo intenta entrar en una sección de código o acceder a un recurso que está protegido por un monitor que ya está adquirido (bloqueado) por otro hilo, el primer hilo se bloquea y entra en el estado "Bloqueado".

El hilo "Bloqueado" queda en espera de que el hilo que actualmente posee el monitor lo libere (lo desbloquee) para poder intentar adquirirlo y continuar su ejecución. Un hilo permanece en estado "Bloqueado" hasta que el monitor que estaba intentando adquirir se libera por parte del hilo que lo poseía.

Una vez que el monitor se libera, el hilo (o uno de los hilos en espera) puede intentar adquirirlo de nuevo y, si lo consigue, pasará al estado "Listo" (y eventualmente a "Corriendo") para continuar su ejecución en la sección crítica protegida por el monitor.

El estado "Bloqueado" es un mecanismo fundamental para implementar la sincronización y la exclusión mutua en programación multihilo, garantizando que el acceso a recursos compartidos se realice de forma controlada y segura.

#### 7.5 Suspendido (waiting)

Un hilo entra en el estado **Suspendido / En Espera** (_waiting_) cuando voluntariamente decide suspender su propia ejecución y esperar a que ocurra un determinado evento o condición para poder continuar. A diferencia del estado "Bloqueado" (que es una suspensión involuntaria debido a la contención por un monitor), el estado "Suspendido" es una suspensión activa y controlada por el propio hilo a través de código. Un hilo puede entrar en estado "Suspendido" de varias formas, por ejemplo:

- Llamando al método `wait()` de un objeto monitor: Cuando un hilo invoca el método wait() de un objeto, libera el monitor de ese objeto (si lo poseía) y se suspende, entrando en la cola de espera de ese monitor. El hilo permanecerá en estado "Suspendido" hasta que otro hilo invoque el método `notify()` o `notifyAll()` del mismo objeto monitor, lo que le notificará que puede volver a intentar ejecutarse. Este mecanismo se utiliza para la sincronización basada en condiciones (_condition synchronization_).
- Llamando al método `join()` de otro hilo: Cuando un hilo A invoca el método `join()` de otro hilo B (por ejemplo, `hiloB.join()`), el hilo A se suspende y entra en estado "Suspendido" hasta que el hilo B termine su ejecución y muera. Este mecanismo se utiliza para esperar a que otro hilo complete su tarea antes de continuar.
- Llamando a métodos de pausa y espera de bajo nivel como `LockSupport.park()` (que suspende el hilo hasta que sea "desaparcado" con `LockSupport.unpark()`).

Un hilo en estado "Suspendido" no consume tiempo de CPU y no es elegible para ser planificado por el scheduler (a menos que se trate de "Suspendido por tiempo", ver siguiente estado).

Permanece en este estado hasta que reciba una notificación (por ejemplo, a través de `notify()`, `notifyAll()`, `unpark()`, o la finalización del hilo al que se hizo `join()`) que le indique que puede volver a intentar ejecutarse. Una vez notificado, el hilo vuelve al estado "Listo", para que el scheduler pueda volver a planificar su ejecución.

#### 7.6 Suspendido por tiempo (timed waiting)

El estado **Suspendido por tiempo** (_timed waiting_) es una variante del estado "Suspendido" (waiting). Un hilo entra en estado "Suspendido por tiempo" cuando se suspende voluntariamente su ejecución, pero con un límite de tiempo máximo de espera. Es decir, el hilo se suspende y espera a que ocurra un determinado evento o a que transcurra un tiempo máximo especificado. Si ocurre el evento antes de que expire el tiempo, el hilo puede reanudar su ejecución antes. Si el tiempo expira antes de que ocurra el evento, el hilo se despertará automáticamente y volverá a estar listo para ejecutarse, incluso si el evento esperado no ha ocurrido. Ejemplos de acciones que llevan a un hilo al estado "Suspendido por tiempo" son:

- Llamando al método `Thread.sleep(tiempo)`: Este método suspende la ejecución del hilo actual durante un tiempo mínimo especificado en milisegundos. Una vez transcurrido ese tiempo (o más, dependiendo de la precisión del scheduler), el hilo se despierta automáticamente y vuelve al estado "Listo".
- Llamando a las versiones con timeout de los métodos `wait(timeout)`, `join(timeout)` y `parkNanos(nanos)`, `parkUntil(deadline)`: Estos métodos permiten suspender un hilo en espera de una notificación o de la finalización de otro hilo, pero estableciendo un tiempo máximo de espera. Si la notificación o la finalización del otro hilo no ocurre antes de que expire el timeout, el hilo se despertará automáticamente y volverá al estado "Listo", incluso si la condición de espera no se ha cumplido.

Un hilo en estado "Suspendido por tiempo" tampoco consume tiempo de CPU mientras está suspendido, y no es elegible para ser planificado hasta que se cumpla el tiempo de espera o reciba una notificación (si aplica). La diferencia con el estado "Suspendido" (waiting) es que en "Suspendido por tiempo" la suspensión tiene una duración máxima, mientras que en "Suspendido" (waiting) la suspensión puede ser indefinida hasta que se reciba una notificación. Una vez que el tiempo de espera expira o se recibe una notificación, el hilo vuelve al estado "Listo", para que el scheduler pueda volver a planificar su ejecución.

#### 7.7 Terminado (terminated)

Este es el estado final de un hilo. Un hilo entra en el estado **Terminado** (terminated) o "Muerto" cuando ha finalizado su ejecución. Esto puede ocurrir de dos formas principales:

- **Finalización natural**: El hilo termina su ejecución de forma normal cuando el código de su método `run()` (o el `Runnable` o `Callable` asociado al hilo) llega al final y retorna (finaliza la ejecución del método `run()` de forma exitosa).
- **Finalización abrupta por excepción**: El hilo termina su ejecución de forma anormal si se produce una excepción no capturada dentro del método `run()` del hilo, y esta excepción se propaga hasta el nivel superior del hilo, provocando que el hilo termine abruptamente debido a la excepción.

Una vez que un hilo ha entrado en el estado "Terminado", no puede volver a ejecutarse ni a cambiar de estado. Es un estado final. El hilo ha muerto y ya no está activo.

El entorno de ejecución de Java (JVM) puede liberar los recursos del sistema operativo que estaban asociados al hilo terminado, como por ejemplo, la memoria de su pila, y la entrada del hilo en la tabla de hilos del sistema operativo puede ser eliminada (dependiendo de la implementación del sistema operativo y de la JVM).

Si intentamos realizar operaciones sobre un hilo que ya ha terminado (por ejemplo, intentar reiniciarlo o volver a ejecutar su método `run()`), se producirá una excepción de tipo `IllegalThreadStateException`, indicando que la operación no es válida en un hilo terminado.

> [!tip] Vídeo
> [Vídeo explicativo](https://www.youtube.com/watch?v=UT1-Opl0res)

> [!example]- Ejercicios del apartado (Moodle)
> 1. Dibuja el diagrama de estados de un hilo en Java de memoria. Enumera y describe brevemente cada uno de los 7 estados por los que puede pasar un hilo a lo largo de su ciclo de vida. ¿Cuál es el estado inicial de un hilo? ¿Cuál es el estado final? ¿Puede un hilo volver al estado "Listo" desde el estado "Corriendo"? ¿Y desde el estado "Terminado"?
> 2. Explica la diferencia entre los estados "Listo" (runnable) y "Corriendo" (running). ¿Qué significa que un hilo esté en estado "Listo"? ¿Está ejecutándose realmente en ese momento? ¿Quién decide cuándo un hilo "Listo" pasa al estado "Corriendo"? ¿Cómo se llama el componente del sistema operativo que se encarga de esto?
> 3. ¿Qué significa que un hilo esté en estado "Bloqueado" (blocked)? ¿Por qué un hilo puede entrar en estado "Bloqueado"? ¿Qué es un "objeto monitor" y cómo se relaciona con el estado "Bloqueado"? ¿Es una suspensión voluntaria o involuntaria? ¿Cuándo sale un hilo del estado "Bloqueado"?
> 4. Explica la diferencia entre los estados "Suspendido" (waiting) y "Suspendido por tiempo" (timed waiting). ¿En qué se parecen y en qué se diferencian? ¿Qué métodos de Java pueden llevar a un hilo al estado "Suspendido"? ¿Y al estado "Suspendido por tiempo"? ¿Son suspensiones voluntarias o involuntarias? ¿Qué necesita un hilo para salir del estado "Suspendido" y volver a estar "Listo"? ¿Y para salir del estado "Suspendido por tiempo"?
> 5. ¿Qué significa que un hilo esté en estado "Terminado" (terminated)? ¿Cuáles son las dos formas principales en las que un hilo puede llegar al estado "Terminado"? ¿Puede un hilo volver a ejecutarse una vez que ha llegado al estado "Terminado"? ¿Qué ocurre con los recursos del sistema operativo asociados a un hilo terminado?
> 6. Imagina que tienes un programa multihilo con varios hilos que comparten recursos y necesitan sincronizarse. Describe un escenario hipotético en el que un hilo podría pasar por varios de los estados que has estudiado (por ejemplo, "Listo" -> "Corriendo" -> "Bloqueado" -> "Listo" -> "Corriendo" -> "Suspendido" -> "Listo" -> "Corriendo" -> "Terminado"). Explica qué podría causar cada una de las transiciones de estado en tu escenario. ¿Por qué crees que es importante para un programador multihilo entender los estados de un hilo y sus transiciones?

### 8. Comunicación entre hilos

Una vez que hemos creado múltiples hilos dentro de un proceso para lograr concurrencia, surge la necesidad de que estos hilos puedan comunicarse y coordinarse entre sí para llevar a cabo tareas complejas de forma conjunta. La comunicación entre hilos es un aspecto fundamental de la programación multihilo, ya que permite que los hilos compartan información, sincronicen sus acciones y colaboren para lograr un objetivo común. Existen dos mecanismos principales para la comunicación entre hilos dentro de un mismo proceso:

#### 8.1 A través de objetos compartidos en memoria

![Objetos compartidos](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/242057/mod_resource/content/10/files/shared_object.png)
*Objetos compartidos*

Una de las formas más directas y eficientes de comunicación entre hilos que pertenecen a un mismo proceso es a través de la memoria compartida. Dado que todos los hilos de un proceso comparten el mismo espacio de memoria del proceso padre, pueden utilizar esta memoria común para intercambiar información y datos entre sí.

En este modelo de comunicación, los hilos se comunican indirectamente a través de objetos que residen en la memoria compartida del proceso. Un hilo puede escribir datos en un objeto compartido, y otros hilos del mismo proceso pueden leer esos mismos datos desde el mismo objeto compartido.

Este mecanismo de comunicación es muy rápido y eficiente, ya que no implica la intervención del sistema operativo para el intercambio de datos (como sí ocurre en la comunicación entre procesos).

Sin embargo, la comunicación mediante objetos compartidos también introduce desafíos importantes relacionados con la concurrencia y la sincronización, ya que múltiples hilos pueden acceder y modificar los mismos objetos compartidos al mismo tiempo, lo que puede dar lugar a problemas de corrupción de datos, condiciones de carrera y otros errores de concurrencia si no se gestiona adecuadamente.

Debido a que múltiples hilos pueden acceder y modificar simultáneamente los mismos objetos compartidos en memoria, es absolutamente esencial establecer mecanismos de sincronización de acceso a datos. Si no se implementa una sincronización adecuada, se pueden producir graves problemas de concurrencia.

Por lo tanto, la comunicación a través de objetos compartidos en memoria requiere siempre la utilización de mecanismos de sincronización (como monitores, cerrojos, semáforos, variables de condición, etc.) para controlar y coordinar el acceso concurrente a los objetos compartidos, garantizando la integridad de los datos y el correcto funcionamiento de la aplicación multihilo.

La comunicación entre hilos a través de objetos compartidos en memoria presenta tanto ventajas como desventajas que debemos considerar al elegir este mecanismo de comunicación en nuestros programas multihilo.

Entre las ventajas destacamos su alta eficiencia y rendimiento, su implicidad conceptual y su flexiblidad. Sin embargo también presenta una serie de desventajas, como la complejidad de la sincronización, el riesgo de errores de concurrencia y el menor aislamiento entre hilos.

En general, la comunicación por objetos compartidos es una técnica poderosa y eficiente, pero requiere mayor cuidado y experiencia en programación concurrente para evitar los riesgos asociados a la sincronización y la concurrencia.

En los casos donde la seguridad, la robustez y la facilidad de programación son prioritarias, el paso de mensajes puede ser una alternativa más adecuada, como veremos en el siguiente apartado.

#### 8.2 A través de paso de mensajes entre hilos

![Paso de mensajes](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/242057/mod_resource/content/10/files/message_passing.png)
*Paso de mensajes*

Una alternativa a la comunicación mediante objetos compartidos en memoria es el paso de mensajes entre hilos. En este modelo de comunicación, los hilos se comunican enviándose mensajes mutuamente, en lugar de acceder directamente a una memoria compartida.

Cada hilo posee una cola de mensajes (también llamada _message queue_ en inglés), que actúa como un canal de comunicación para recibir mensajes de otros hilos. Un hilo que quiere enviar información a otro hilo, construye un mensaje (que puede contener datos, comandos, notificaciones, etc.) y lo envía a la cola de mensajes del hilo destinatario. El sistema de paso de mensajes se encarga de entregar el mensaje a la cola buzón del hilo destino. La operación de envío de mensajes suele ser _asíncrona_, lo que significa que el hilo emisor no espera a que el mensaje sea procesado por el hilo receptor, sino que continúa con su ejecución inmediatamente después de enviar el mensaje.

El hilo receptor, en algún momento de su ejecución, consulta su cola de mensajes para ver si hay mensajes pendientes de ser procesados. Una vez que el hilo receptor ha extraído un mensaje de su cola, procesa el mensaje, extrae la información contenida en él, y realiza las acciones correspondientes en función del tipo de mensaje y de su contenido.

A diferencia de la memoria compartida, en el paso de mensajes los hilos no acceden directamente a la memoria del otro, sino que la comunicación es indirecta y asíncrona, a través del envío y recepción de mensajes. El sistema de paso de mensajes se encarga de la entrega de los mensajes desde el hilo emisor a la cola de mensajes del hilo receptor, proporcionando un mecanismo de comunicación desacoplado y asíncrono entre los hilos.

El paso de mensajes es un modelo de comunicación especialmente adecuado y ampliamente utilizado en los sistemas en los que el hilo principal de una aplicación corresponde al hilo de la interfaz de usuario (_UI thread_), y donde se impone la restricción de que solo el hilo de la interfaz de usuario puede actualizar la interfaz gráfica. Este es el caso, por ejemplo, de los sistemas operativos móviles como Android y iOS, y de muchos frameworks de desarrollo de interfaces gráficas de usuario en general.

![Paso de mensajes al hilo de UI en Android](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/242057/mod_resource/content/10/files/looper_android.png)
*Paso de mensajes al hilo de UI en Android*

En estos sistemas, se utiliza el paso de mensajes como el mecanismo principal de comunicación entre los hilos trabajadores (que realizan tareas en segundo plano) y el hilo de la interfaz de usuario (que gestiona la interfaz gráfica y responde a los eventos del usuario). Cuando un hilo trabajador necesita notificar al hilo de la interfaz de usuario de que ha completado una tarea, de que se ha producido un evento, o de que hay datos que deben ser mostrados o actualizados en la interfaz gráfica, no puede acceder directamente a los objetos de la interfaz de usuario y modificarlos, ya que esto solo puede hacerlo el hilo de la UI.

En su lugar, el hilo trabajador envía un mensaje a la cola de mensajes del hilo de la interfaz de usuario, indicando la acción a realizar o los datos a actualizar. El hilo de la interfaz de usuario, en su bucle de eventos principal, procesa continuamente los mensajes que llegan a su cola de mensajes. Cuando recibe un mensaje de un hilo trabajador, el hilo de la UI extrae el mensaje de la cola, interpreta el mensaje, y realiza las actualizaciones necesarias en la interfaz gráfica (por ejemplo, actualizando un texto, mostrando una imagen, animando un elemento, etc.) de forma segura y sincronizada, ya que todo el acceso y la modificación de la interfaz gráfica se realiza siempre desde el propio hilo de la interfaz de usuario.

Este modelo de paso de mensajes garantiza que solo el hilo de la interfaz de usuario accede y modifica la interfaz gráfica, evitando problemas de concurrencia y corrupción de la interfaz, y manteniendo la consistencia y la capacidad de respuesta de la interfaz de usuario, incluso en aplicaciones complejas con múltiples hilos trabajando en segundo plano.

La comunicación entre hilos a través de paso de mensajes presenta también ventajas y desventajas que debemos considerar al elegir este mecanismo de comunicación en nuestros programas multihilo

Entre las ventajas destacamos una mayor seguridad y robustez frente a errores de concurrencia, un mayor aislamiento entre hilos, y su facilidad de programación y depuración. Sin embargo también presenta desventajas, como por ejemplo una menor eficiencia y rendimiento en comparación con la memoria compartida, una mayor sobrecarga (_overhead_) y menor flexibilidad para compartir datos complejos.

En resumen, el paso de mensajes es una técnica de comunicación más segura y robusta que la memoria compartida, pero puede ser menos eficiente en términos de rendimiento. La elección entre memoria compartida y paso de mensajes dependerá de los requisitos específicos de cada aplicación, priorizando el rendimiento en algunos casos y la seguridad y la facilidad de programación en otros.

### 9. Patrones de concurrencia y trabajo con hilos en Java

En el desarrollo de software concurrente, la mera creación de hilos no es suficiente. Una gestión desestructurada de la concurrencia puede conducir a sistemas frágiles, difíciles de depurar y plagados de errores sutiles como las condiciones de carrera (_race conditions_), el interbloqueo (_deadlock_) o la inanición (_starvation_). Para abordar esta complejidad, la ingeniería de software se apoya en **patrones de diseño de concurrencia**, que son soluciones probadas y reutilizables a problemas comunes en entornos multihilo.

Estos patrones nos ofrecen un vocabulario común y un marco conceptual para razonar sobre la organización de las tareas y la comunicación entre hilos. A continuación, profundizaremos en tres patrones fundamentales que todo desarrollador en Java debe conocer: **Jefe-Trabajador** (_Master-Worker_), **Equipo de trabajo** (_Work team_) y **Línea de Ensamblado** (_Pipeline_).

#### 9.1 Patrón jefe-trabajador (Master-Worker)

Este patrón, también conocido como _Master-Slave_, se basa en una estructura jerárquica y es uno de los modelos de concurrencia más extendidos por su simplicidad y eficacia. La idea central es la separación de responsabilidades: un único hilo, el **jefe** (_master_), se encarga de la coordinación y distribución del trabajo, mientras que un grupo de hilos **trabajadores** (_workers_) se dedica exclusivamente a la ejecución de las tareas.

El flujo de trabajo se inicia cuando el hilo **jefe** recibe una carga de trabajo completa, que puede ser, por ejemplo, una lista de archivos para procesar o un conjunto de peticiones de red. La primera responsabilidad del jefe es descomponer este trabajo en unidades más pequeñas, discretas e independientes, denominadas tareas. A continuación, deposita estas tareas en una estructura de datos compartida, que típicamente es una **cola bloqueante** (`BlockingQueue`).

Los hilos **trabajadores**, que conforman un _pool_ o grupo, operan en un bucle simple: solicitan una tarea de la cola, la ejecutan y, una vez finalizada, vuelven a la cola para solicitar la siguiente. El uso de una cola bloqueante simplifica enormemente la sincronización, ya que un trabajador que intente tomar una tarea de una cola vacía quedará bloqueado automáticamente hasta que el jefe añada una nueva.

![Patrón jefe-trabajador (_Master-Worker_)](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/242057/mod_resource/content/10/files/master_worker_pattern.png)
*Patrón jefe-trabajador (_Master-Worker_)*

La principal ventaja de este patrón es el **balanceo de carga dinámico**. Dado que los trabajadores toman tareas de una cola común, aquellos que terminan más rápido (ya sea porque son más eficientes o porque les tocaron tareas más cortas) se pondrán a trabajar inmediatamente en la siguiente tarea disponible. Esto maximiza la utilización de la CPU y es especialmente eficaz cuando las tareas son heterogéneas, es decir, de duración y complejidad variables. Este modelo se enmarca dentro del **paralelismo de tareas**, ya que el foco está en distribuir diferentes tareas, que pueden ser funcionalmente distintas, entre los hilos.

Sin embargo, el patrón no está exento de inconvenientes. El hilo jefe puede convertirse en un **cuello de botella** si la tarea de dividir y distribuir el trabajo es computacionalmente costosa. Además, la cola de tareas compartida es un punto de contención central: con un número muy elevado de trabajadores, el acceso concurrente a la cola puede degradar el rendimiento.

En Java, rara vez se implementa este patrón desde cero. El framework `ExecutorService`, parte del paquete `java.util.concurrent`, y que estudiaremos más adelante, es la encarnación canónica del patrón Jefe-Trabajador. El `ExecutorService` actúa como el "jefe", gestionando un _pool_ de hilos y una cola interna de tareas. Nosotros, como programadores, simplemente creamos un `ExecutorService` y le enviamos tareas (`Runnable` o `Callable`) a través del método `submit()`. El `ExecutorService` se encarga de toda la complejidad de la gestión del ciclo de vida de los hilos y la asignación de tareas.

#### 9.2 Patrón equipo de trabajo (Work team)

Este patrón adopta un enfoque diferente. En lugar de una jerarquía, tenemos un **equipo de hilos** iguales que colaboran para resolver un problema de gran envergadura. El principio subyacente es el **paralelismo de datos**, una estrategia de "divide y vencerás" aplicada a los datos. El conjunto de datos masivo se divide en fragmentos, y cada hilo del equipo se hace responsable de procesar uno de esos fragmentos.

La característica distintiva de este patrón es la **partición estática del trabajo**. Antes de que comience el procesamiento, el conjunto de datos se divide. Por ejemplo, si se debe aplicar un filtro a una imagen de 4000x4000 píxeles con un equipo de 8 hilos, se podría asignar a cada hilo una franja horizontal de 500x4000 píxeles. Todos los hilos ejecutan el mismo código, pero sobre su subconjunto exclusivo de datos.

![Patrón equipo de trabajo (_Work team_)](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/242057/mod_resource/content/10/files/work_team_pattern.png)
*Patrón equipo de trabajo (_Work team_)*

La gran ventaja es la **mínima sobrecarga de coordinación**. Una vez que el trabajo ha sido distribuido, los hilos operan de manera mayormente independiente, sin necesidad de competir por una cola de tareas compartida. Esto reduce drásticamente la contención y puede ofrecer un rendimiento excelente para problemas que se ajustan bien a este modelo, como los cálculos científicos, el renderizado de gráficos o el procesamiento de grandes arrays.

Sin embargo, su principal debilidad es el riesgo de **desbalanceo de carga**. Si la complejidad computacional de los datos no es uniforme, algunos hilos pueden terminar su trabajo mucho antes que otros. Por ejemplo, al procesar un genoma, algunas secciones pueden ser más repetitivas y requerir más análisis. Los hilos que terminen pronto permanecerán inactivos, esperando al hilo más lento, lo que limita la eficiencia global del sistema. Al final del proceso, es casi siempre necesario un punto de **sincronización** (una barrera) donde el hilo principal espera a que todos los miembros del equipo terminen para poder combinar sus resultados parciales en una solución final.

Aunque se puede implementar manualmente, Java ofrece abstracciones más potentes para el paralelismo de datos. El **Framework Fork/Join**, introducido en Java 7, es una implementación sofisticada de este patrón que utiliza una estrategia de _work-stealing_ (robo de trabajo) para mitigar el desbalanceo de carga: los hilos que terminan su trabajo pueden "robar" tareas de la cola de otros hilos que todavía están ocupados.

A un nivel aún más alto, los **streams paralelos** (introducidos en Java 8) utilizan el framework Fork/Join por debajo y permiten paralelizar operaciones sobre colecciones con un simple cambio de método: de `stream()` a `parallelStream()`.

#### 9.3 Patrón línea de ensamblado (Pipeline)

Inspirado en las cadenas de montaje industriales, el patrón de línea de ensamblado o _pipeline_ organiza el procesamiento en una secuencia de **etapas**. Cada etapa es gestionada por uno o más hilos y se especializa en una parte del trabajo total. La salida de una etapa se convierte en la entrada de la siguiente, permitiendo que múltiples elementos de datos se procesen simultáneamente en diferentes puntos de la cadena.

Imaginemos un proceso de transformación de datos con tres fases: leer desde disco, comprimir y enviar por red. En un modelo _pipeline_, tendríamos al menos tres hilos: uno para cada fase. Estos hilos se comunican a través de **buffers intermedios**, que en Java se implementan perfectamente con `BlockingQueue`. El primer hilo lee un bloque de datos y lo encola en el primer buffer. El segundo hilo lo toma, lo comprime y lo encola en el segundo buffer. El tercer hilo lo toma y lo envía por la red.

![Patrón línea de ensamblado (Pipeline)](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/242057/mod_resource/content/10/files/pipeline_pattern.png)
*Patrón línea de ensamblado (Pipeline)*

La gran ventaja de este patrón es el aumento del **rendimiento global** (_throughput_). Aunque la latencia para un único dato (el tiempo que tarda en recorrer toda la cadena) no disminuye, la capacidad del sistema para procesar datos por segundo aumenta drásticamente, ya que mientras un hilo envía el dato N, otro puede estar comprimiendo el dato N+1 y un tercero leyendo el dato N+2.

Las colas bloqueantes entre etapas son cruciales porque **desacoplan** los hilos. Si la etapa de compresión es temporalmente más lenta, el buffer de entrada se llenará. Una vez lleno, el hilo de lectura que intente añadir un nuevo dato (`put()`) se bloqueará. Este mecanismo, conocido como **contrapresión** (_back-pressure_), regula de forma natural el flujo a través del _pipeline_, evitando que una etapa rápida desborde a una más lenta y agote la memoria.

El desafío principal en el diseño de un _pipeline_ es **balancear las etapas**. La velocidad de toda la línea de ensamblado está limitada por su componente más lento (la "etapa cuello de botella"). Optimizar el rendimiento del sistema a menudo implica identificar y mejorar esa etapa específica, quizás asignándole más hilos.

La implementación en Java se basa en hilos que ejecutan bucles infinitos y se comunican a través de `BlockingQueue`. Un aspecto crítico es cómo detener el _pipeline_ de forma ordenada. Una técnica común es la _"poison pill"_ (píldora venenosa): cuando la primera etapa (el productor) termina de generar datos, inserta un objeto centinela especial en la cola. Cada etapa, al recibir esta "píldora", sabe que no llegarán más datos, por lo que debe terminar su trabajo pendiente, propagar la píldora a la siguiente etapa y finalizar su ejecución.

---

### Esquema

| Concepto | Idea clave |
|---|---|
| Proceso | Unidad de reserva de memoria y de protección del SO (PCB) |
| Hilo | Unidad de ejecución dentro de un proceso (TCB); comparte código, datos y _heap_ |
| Cambio de contexto | Entre hilos es más barato que entre procesos (no cambia el espacio de direcciones) |
| Linux / Windows | Linux: hilos = procesos ligeros con PID propio y TGID común · Windows: `EPROCESS` + `ETHREAD` |
| Unidad de planificación | El **hilo**, no el proceso |
| Estados | Nuevo → Listo ⇄ Corriendo → Bloqueado / Suspendido / Suspendido por tiempo → Terminado |
| Comunicación | Objetos compartidos (rápido, exige sincronización) o paso de mensajes (seguro, más lento) |
| Patrones | Jefe-trabajador (`ExecutorService`) · Equipo de trabajo (Fork/Join) · Pipeline (`BlockingQueue`) |

### Relaciones

- [[01 - Programación concurrente#1.1 Programa vs. Proceso]]: qué es un proceso.
- [[01 - Programación concurrente#1.3 Procesos en el sistema operativo]]: PCB, estados y planificación de procesos.
- [[01 - Programación concurrente#1.6 Sincronización]]: por qué la memoria compartida exige sincronizar.
- [[03 - Gestión de hilos#3.2 La clase Thread]]: cómo se crea un hilo en Java.

### Para repasar

- [ ] ¿Qué comparten los hilos de un proceso y qué tiene cada uno en su TCB?
- [ ] ¿Por qué el cambio de contexto entre hilos es más barato que entre procesos?
- [ ] ¿Qué es el TGID en Linux?
- [ ] Dibuja el diagrama de estados de un hilo y explica cada transición.
- [ ] Diferencia entre Bloqueado, Suspendido y Suspendido por tiempo.
- [ ] Ventajas e inconvenientes de la memoria compartida frente al paso de mensajes.
- [ ] ¿Qué patrón usa `ExecutorService`? ¿Y Fork/Join?

## 3.2 La clase Thread

### 1. La clase Thread

![Thread](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/242057/mod_resource/content/10/files/thread.png)
*Thread*

Java 1.0 fue lanzado en 1996 y venía con soporte incorporado (_built-in support_) para hilos (_threads_). Esta característica definitoria lo diferenció de muchos otros lenguajes de programación en aquel momento.

Esta API fundacional ha permanecido sin cambios durante casi tres décadas, demostrando la robustez de su diseño. Aunque Java ha añadido innumerables mejoras de concurrencia, desde `java.util.concurrent` hasta los hilos virtuales (_virtual threads_), estos bloques de construcción originales siguen siendo la base del modelo de hilos de Java.

En Java, la unidad fundamental de concurrencia, el hilo de ejecución, está representada por la clase `Thread`. La clase `Thread`, perteneciente al paquete `java.lang`, es la base sobre la que se construye toda la programación multihilo en Java. Si queremos crear y gestionar hilos en nuestros programas Java, necesitamos comprender y utilizar la clase `Thread` y sus métodos. Si queremos crear un hilo que ejecute un determinado código, deberemos definir una clase que extienda de la clase `Thread` y sobrescribir su método `run()`. Dicho método será ejecutado automáticamente por el sistema cuando iniciemos la ejecución del hilo.

Debemos tener en cuenta que si simplemente instanciamos la clase `Thread` usando su constructor vacío, `new Thread()`, estaremos creando un hilo que no ejecuta ningún código.

El método `run()` es el punto de entrada del código que se ejecutará en el nuevo hilo. Es en el método `run()` donde debemos implementar la lógica o las tareas que queremos que nuestro hilo realice de forma concurrente con el resto del programa. Cuando sobrescribimos el método `run()` en una clase que extiende de `Thread`, estamos definiendo el código que se ejecutará cuando se inicie el hilo.

> [!danger] Nunca hagas esto
> Nunca llames directamente al método `run()`. Debes llamar a `start()`

Sin embargo, llamar directamente al método `run()` no crea un nuevo hilo de ejecución. Si invocamos `miHilo.run()`, el código del método `run()` se ejecutará secuencialmente en el mismo hilo desde el que se realiza la llamada, como si fuera una llamada a un método normal, sin crear concurrencia.

El método `start()` es el método clave para iniciar la ejecución de un nuevo hilo. Cuando llamamos al método `start()` de un objeto Thread (por ejemplo, `miHilo.start()`), ocurren dos cosas importantes:

1. El método `start()` solicita al sistema operativo la creación de un nuevo hilo de ejecución para el objeto `Thread` sobre el que se invoca. El sistema operativo asigna los recursos necesarios para el nuevo hilo (como una pila de ejecución, un identificador de hilo, etc.) y lo registra en la tabla de hilos del sistema. La JVM también realiza la gestión interna necesaria para el nuevo hilo. Es en este momento, cuando se llama a `start()`, cuando se crea realmente el nuevo hilo de ejecución en el sistema operativo, no antes, cuando simplemente se instancia el objeto `Thread` con `new Thread()`.
2. Una vez que el hilo ha sido creado y registrado, el entorno de ejecución de Java llama internamente al método `run()` del objeto `Thread` en el nuevo hilo de ejecución que se ha creado. Esta llamada al método `run()` se realiza de forma asíncrona y concurrente con el hilo desde el que se llamó a `start()`. Esto significa que el hilo que llamó a `start()` continúa su ejecución inmediatamente después de invocar `start()`, sin esperar a que termine la ejecución del método `run()` en el nuevo hilo. El código del método `run()` se ejecutará concurrentemente con el resto del programa, en un hilo de ejecución separado.

**Extendiendo Thread**
```java
class MyThread extends Thread {

    @Override
    public void run() {
        // ...
    }

}
```

Para iniciar un objeto de dicha clase deberemos instanciarlo y llamar a su método `start()`:

**Iniciando un hilo**
```java
public class Main {

    public static void main(String[] args) {
        MyThread myThread = new MyThread();
        myThread.start();
    }

}
```

### 2. Restricciones en entornos visuales

![UI Thread](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/242057/mod_resource/content/10/files/ui_worker_thread.png)
*UI Thread*

En general, dentro del método `run()` podemos ejecutar prácticamente cualquier código Java que queramos que se ejecute en el nuevo hilo. Sin embargo, en entornos visuales con interfaz de usuario (UI), como aplicaciones de escritorio con ventanas o aplicaciones móviles, pueden existir restricciones sobre qué hilos pueden acceder a los componentes de la interfaz de usuario. En muchos frameworks de UI (como Swing, JavaFX, Android UI, etc.), se impone la regla de que solo el hilo principal de la aplicación, el hilo de la interfaz de usuario (UI thread), puede acceder y modificar los componentes visuales de la interfaz gráfica.

En estos entornos, si un hilo secundario (un hilo trabajador) necesita actualizar la interfaz de usuario (por ejemplo, mostrar un resultado de un cálculo, actualizar una barra de progreso, etc.), no puede acceder directamente a los componentes de la UI y modificarlos. En su lugar, debe utilizar mecanismos de sincronización y comunicación específicos (como el paso de mensajes al hilo de la UI, o el uso de colas de eventos de la UI) para delegar la actualización de la interfaz al hilo de la UI, que es el único hilo autorizado para realizar estas operaciones de forma segura.

### 3. ¿Cuándo finaliza su ejecución un hilo?

Un hilo finaliza su ejecución automáticamente en cuanto se retorna de su método `run()`, ya sea por una salida anticipada mediante la instrucción return o simplemente porque se haya ejecutado la última instrucción del método `run()`. También puede terminar su ejecución abruptamente si el código del método `run()` lanza o produce una excepción que no es capturada dentro del método run(). En ambos casos, una vez que el hilo ha terminado su ejecución (ya sea de forma normal o por excepción), el hilo entra en el estado "Terminado" (_terminated_) y muere.

Una vez que un hilo ha finalizado su ejecución y ha entrado en el estado "Terminado", no puede volver a ejecutarse ni a ser reiniciado. Si intentamos llamar de nuevo al método start() de un objeto `Thread` que ya ha terminado su ejecución, se producirá una excepción de tipo `IllegalThreadStateException`.

> [!warning] Aviso
> Un hilo se finaliza cuando termina de ejecutarse su método `run()`

Por su parte, el planificador interno de hilos puede suspender y resumir la ejecución de un hilo muchas veces durante su ciclo de vida, algunas veces atendiendo a determinadas sentencias especificadas por el desarrollador dentro del código del hilo, y que estudiaremos más adelante, como `sleep()`, `wait()`, `notify()`, `join()`, etc.

Es importante tener en cuenta que, una vez que un hilo finaliza su ejecución (retorna de `run()`), el entorno de ejecución de Java (JVM) recicla los recursos del sistema operativo que fueron obtenidos para ese hilo, como por ejemplo, la memoria reservada para su pila de ejecución, el identificador de hilo, etc. Esto significa que no podemos reutilizar el mismo objeto `Thread` que corresponde a un hilo ya finalizado para ejecutar alguna otra tarea o para iniciar un nuevo hilo de ejecución. Un objeto `Thread` representa una única ejecución de un hilo (operación _one-shot_, de un solo disparo). Si queremos ejecutar una tarea concurrente otra vez o una tarea diferente, debemos crear un nuevo objeto `Thread` y volver a iniciarlo con `start()`.

### 4. ¿Cuándo finaliza un proceso con varios hilos?

Cuando un proceso posee múltiples hilos de ejecución, es importante entender cuándo termina la ejecución del proceso en su conjunto.

Un proceso continúa ejecutándose mientras al menos uno de sus hilos esté todavía en ejecución (es decir, no haya terminado su método `run()` y no haya entrado en el estado "Terminado").

Esto significa que, incluso si el hilo principal, es decir, el hilo que ejecuta el método `main()`, termina su ejecución, el proceso no finalizará inmediatamente si otros hilos (hilos secundarios) siguen en ejecución. El proceso seguirá ejecutándose hasta que todos los hilos que no sean hilos demonio (o hilos de servicio, que veremos más adelante) hayan terminado su ejecución.

Si, en cambio, uno de los hilos (sea el hilo principal o un hilo secundario) utiliza la instrucción `System.exit(código_de_salida)` para terminar la ejecución del programa Java, se finalizará inmediatamente la ejecución de todos los hilos del proceso, incluyendo el hilo que llamó a `System.exit()` y todos los demás hilos que pudieran estar todavía en ejecución. La instrucción `System.exit()` provoca una terminación abrupta e inmediata de todo el programa Java y de todos sus hilos, independientemente de su estado o de si han terminado o no su tarea.

### 5. Atributos de la clase Thread

La clase `Thread` proporciona una serie de atributos de información que nos pueden ser útiles para identificar un hilo, conocer su estado actual, o gestionar su prioridad. Estos atributos son:

- **ID**: Cada hilo tiene asignado un identificador numérico único dentro de la JVM. El ID de un hilo es un valor de tipo `long` que se genera automáticamente cuando se crea el hilo y que lo identifica de forma unívoca dentro de la JVM. En versiones recientes de Java (a partir de Java 19), el método `getId()` ha sido marcado como obsoleto y se recomienda usar en su lugar el nuevo método `threadId()` (`long idDelHilo = miHilo.threadId()`).
- **Name**: Cada hilo tiene asociado un nombre, que es una cadena de texto que sirve para identificar el hilo de forma más descriptiva y legible para los programadores (especialmente en tareas de depuración y monitorización). Si no se especifica un nombre al crear un hilo, la JVM le asigna automáticamente un nombre por defecto con el formato Thread-XX, donde XX es un número secuencial. Podemos obtener el nombre de un hilo utilizando el método `getName()`. Podemos asignar un nombre específico a un hilo de dos formas:

    - Pasando el nombre como argumento al constructor de la clase `Thread`: `Thread miHilo = new Thread(miRunnable, "Hilo-Procesador-De-Pedidos")`.
    - Utilizando el método `setName(String nombre)` del objeto `Thread`: `miHilo.setName("Hilo-Calculador-De-Estadisticas")`
- **Priority**: Cada hilo tiene asignada una prioridad, que es un valor entero que indica la importancia relativa del hilo con respecto a otros hilos a la hora de ser planificado por el scheduler de la JVM. La prioridad de un hilo es un valor entero entre 1 y 10, donde 1 representa la mínima prioridad y 10 representa la máxima prioridad. La prioridad por defecto de un hilo (si no se especifica otra) es 5 (prioridad normal). El método `setPriority()` puede lanzar una excepción `IllegalArgumentException` si se intenta establecer una prioridad que no esté entre `1` y `10`.

- **Status**: El estado de un hilo indica la fase actual de su ciclo de vida (ver apartado anterior sobre "Estados de un hilo"). El estado de un hilo puede ser uno de los siguientes valores de la enumeración `Thread.State`: `NEW` (nuevo), `RUNNABLE` (ejecutable o listo), `RUNNING` (corriendo o en ejecución), `BLOCKED` (bloqueado), `WAITING` (esperando), `TIMED_WAITING` (esperando por tiempo), o `TERMINATED` (terminado). El estado de un hilo es actualizado automáticamente por la JVM a medida que el hilo avanza en su ciclo de vida y cambia de estado. No es posible modificar el estado de un hilo directamente desde código. El programador solo puede observar el estado actual de un hilo utilizando el método `getState()` para monitorizar o depurar la aplicación multihilo.

> [!warning] Aviso
> La prioridad de los hilos es un mecanismo orientativo para el scheduler de la JVM, pero no garantiza un comportamiento determinista en la planificación de los hilos. El scheduler de la JVM intentará favorecer la ejecución de los hilos con mayor prioridad frente a los de menor prioridad, pero no es una garantía absoluta de que un hilo de mayor prioridad siempre se ejecute antes o durante más tiempo que un hilo de menor prioridad.

La planificación de hilos depende de muchos factores, como el sistema operativo subyacente, la carga del sistema, la implementación específica de la JVM, y el algoritmo de planificación utilizado por el scheduler. Por lo tanto, no se debe depender exclusivamente de la prioridad de los hilos para garantizar la sincronización o el orden de ejecución en programas multihilo.

La prioridad de los hilos es más útil para dar pistas al scheduler sobre la importancia relativa de los hilos, pero no para controlar de forma precisa la planificación.

### 6. Los hilos, las excepciones y el depurador

En Java, cada hilo (_thread_) tiene su propia pila de llamadas (_call stack_) separada, que registra todas las invocaciones de métodos realizadas durante el tiempo de vida del hilo. Cuando se lanza una excepción, la pila de llamadas de ese hilo se convierte en una parte vital del historial de diagnóstico; muestra la secuencia de invocaciones de métodos que condujeron a la excepción, ayudando a los desarrolladores a rastrear la causa raíz de un problema.

Esta traza (_trace_) permite a los desarrolladores inspeccionar la pila de llamadas dentro de un contexto de hilo (_thread_) específico (es decir, el contexto del hilo donde ocurrió la excepción). Esta granularidad es muy beneficiosa en la JVM, especialmente para depurar aplicaciones multihilo donde varios hilos pueden ejecutarse concurrentemente en las mismas o diferentes tareas. Este detalle nos ayuda a localizar problemas más rápido, haciendo que la depuración sea más enfocada y eficiente, y conduciendo a una resolución más rápida.

Al "engancharse" (_attaching_) a los diversos hilos de la aplicación, el depurador (_debugger_) puede seleccionar cuál de estos hilos individuales examinar, o incluso cambiar su estado mientras depura una aplicación activa. Esto es fundamental para la capacidad de encontrar y corregir errores (_bugs_) en aplicaciones donde varios hilos pueden estar ejecutándose simultáneamente en diferentes etapas, y donde diferentes hilos pueden estar interactuando de maneras que necesitan ser comprendidas.

Cada acción puede ser ejecutada "paso a paso por dentro" (_step into_), "paso a paso por encima" (_step over_), o "paso a paso saliendo de" (_step out_) con respecto a un hilo. Se pueden inspeccionar una o más pilas de llamadas independientes de los hilos activos en una sesión de depuración. La pila de llamadas nos dice qué sucedió antes, como qué causó que un hilo estuviera en un punto determinado de un programa. Comprender cómo un hilo llegó a cierto estado es inestimable cuando estamos tratando de averiguar la causa de una excepción inesperada o una manipulación de datos errónea.

### 7. Proyecto Thread

Para ilustrar de forma práctica cómo crear y utilizar hilos en Java extendiendo la clase `Thread` y sobrescribiendo el método `run()`, vamos a desarrollar un sencillo proyecto que muestra la tabla de multiplicar de los números del 1 al 10, utilizando un hilo de ejecución diferente para cada tabla de multiplicar. Este proyecto, aunque simple, nos permitirá ver en funcionamiento la creación y ejecución de múltiples hilos en Java y observar el comportamiento concurrente de los hilos en un programa multihilo. Para representar la tabla de multiplicar de un número, definiremos una clase llamada `MultiplicationTable` que extienda de la clase `Thread`.

**Proyecto Thread** · [▶ Replit](https://repl.it/@PedroJoya/PR001-Thread)

> [!warning] Código incompleto
> En Moodle el proyecto tiene las pestañas `Main`, `MultiplicationTable`, pero al copiarlo solo se guardó **`Main`**.

`Main.java`
```java
public class Main {

    public static void main(String[] args) {

        for (int i = 1; i <= 10; i++) {
            MultiplicationTable table = new MultiplicationTable(i);
            table.start();
            // ¡IMPORTANTE! start() NO bloquea la ejecución del hilo principal,
            // que continúa con la siguiente iteración del bucle.
            // Los hilos creados se ejecutarán de forma concurrente
            // con el hilo principal y entre sí.
        }
        // El hilo principal termina, pero el programa Java NO termina aquí,
        // ya que los 10 hilos MultiplicationTable siguen ejecutándose.
        // El programa Java continuará ejecutándose hasta que todos los hilos
        // terminen su ejecución.
    }

}
```

Al ejecutar el proyecto, podemos comprobar el comportamiento concurrente de los hilos. Observamos que el orden en que se muestran las líneas de las diferentes tablas de multiplicar no es secuencial y no coincide con el orden de creación de los hilos. Las líneas de salida de las diferentes tablas de multiplicar se entremezclan entre sí, y el orden exacto de las líneas puede variar en cada ejecución diferente del programa. Esto se debe a que los 10 hilos MultiplicationTable se están ejecutando de forma concurrente (en paralelo o por tiempo compartido), y el scheduler del sistema operativo (y de la JVM) es el que decide en qué orden y durante cuánto tiempo se ejecuta cada hilo en cada momento, y este orden no es determinista y puede variar entre ejecuciones.

Este comportamiento no determinista en el orden de ejecución de los hilos es una característica fundamental de la programación multihilo y de la concurrencia en general. En programas multihilo, no podemos predecir ni controlar el orden exacto en que se ejecutarán los hilos, sino que debemos diseñar nuestros programas para que funcionen correctamente independientemente del orden de ejecución de los hilos y para gestionar adecuadamente la concurrencia y la sincronización entre los hilos cuando sea necesario.

### 8. ¿Cuántos hilos podemos crear?

Un detalle importante a tener en cuenta es la huella de memoria (_memory footprint_) de cada hilo: unos 2 MB de memoria (aparte del _heap_ del que haga uso cada hilo). Esto puede convertirse rápidamente en mucho, especialmente en aplicaciones a gran escala que manejan miles de conexiones concurrentes, bajo un modelo de "hilo por petición" (_thread-per-request_), donde se asigna un hilo a cada petición.

Los hilos de Java son, en realidad, un envoltorio ligero (_thin wrapper_) alrededor de los hilos nativos proporcionados por el sistema operativo anfitrión. Esto significa que el número máximo de hilos que podemos crear para cualquier aplicación está, en la práctica, limitado por el límite de creación de hilos nativos que impone el sistema operativo anfitrión. Casi todos los sistemas operativos tienen un límite máximo en la cantidad de hilos que se pueden crear (_spawn_). Por lo tanto, el potencial de escalabilidad de una aplicación está limitado por este cuello de botella.

Además, debemos tener en cuenta el coste del cambio de contexto (_context switching_). La creación de hilos no es solo una sobrecarga (_overhead_) de memoria. Es también una sobrecarga de CPU. Cuando se cambia entre hilos, eso es un cambio de contexto. El contexto del hilo actual debe ser guardado, y el contexto del nuevo hilo debe ser restaurado. Todo ese cambio de contexto cuesta ciclos de CPU y, en sistemas bajo alta carga, esta sobrecarga puede suponer una diferencia enorme en el rendimiento. Esta es otra fuente de carga (_weight_) en una aplicación que a menudo se subestima.

Pero, entonces, ¿cuántos hilos podemos crear? Ejecutando un programa de prueba simple, podemos determinar el número máximo de hilos (_threads_) que nuestro sistema puede manejar antes de experimentar problemas.

**Número máximo de hilos**
```java
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.LockSupport;

public class ThreadLimitTest {
    public static void main(String[] args) {
        // Más adelante estudiaremos qué es un AtomicInteger.
        var threadCount = new AtomicInteger(0);
        try {
            while (true) {
                var thread = new Thread(() -> {
                    threadCount.incrementAndGet();
                    // Suspender el hilo de forma indefinida para evitar que termine.
                    // No usar en producción, solo para testing
                    LockSupport.park();
                });
                thread.start();
            }
        } catch (OutOfMemoryError error) {
            System.out.println("Reached thread limit: " + threadCount);
            error.printStackTrace();
        }
    }
}
```

Ejecútalo en tu sistema y prueba a ver cuál es tu límite de hilos. El programa lanzará una excepción `OutOfMemoryError` cuando se alcance se alcance el límite de memoria debido a la memoria necesaria para crear cada hilo.

---

### Esquema

| Concepto | Sintaxis | Comportamiento |
|---|---|---|
| Definir un hilo | `class X extends Thread` + `@Override run()` | `run()` es el código del hilo |
| Iniciar | `hilo.start()` | Crea el hilo en el SO y llama a `run()` en él |
| Llamar a `run()` | `hilo.run()` | ❌ Se ejecuta en el hilo actual, sin concurrencia |
| Reiniciar | `start()` dos veces | `IllegalThreadStateException` (un `Thread` es _one-shot_) |
| Fin del hilo | sale de `run()` (o excepción no capturada) | Pasa a `TERMINATED` |
| Fin del proceso | todos los hilos no daemon terminan · `System.exit()` | `exit` mata todos los hilos |
| Atributos | `threadId()`, `getName()`/`setName()`, `setPriority()`, `getState()` | Prioridad 1–10, por defecto 5 |
| Coste | ~2 MB por hilo + cambios de contexto | El SO limita el nº de hilos |

### Relaciones

- [[03 - Gestión de hilos#3.1 Introducción a los hilos]]: estados de un hilo.
- [[03 - Gestión de hilos#3.3 La interfaz Runnable]]: la alternativa recomendada a heredar de `Thread`.
- [[03 - Gestión de hilos#3.4 Prioridad de los hilos]]: el atributo prioridad en detalle.
- [[3.E - Ejercicios del Tema 3#Ejercicio 3.1 · Tablas de potencias con 10 hilos|Ejercicio 3.1]]: tablas de potencias, versión del Proyecto Thread.
- [[Programación basica/Tema 7/Herencia#3. Sobrecarga y anulación de métodos|Herencia → Sobrecarga y anulación de métodos]]: sobrescribir `run()`.

### Para repasar

- [ ] ¿Qué diferencia hay entre `start()` y `run()`?
- [ ] ¿En qué momento se crea de verdad el hilo en el sistema operativo?
- [ ] ¿Cuándo termina un hilo? ¿Y un proceso con varios hilos?
- [ ] ¿Qué pasa si llamas dos veces a `start()` sobre el mismo objeto?
- [ ] ¿Qué atributos tiene un `Thread` y con qué métodos se consultan?
- [ ] ¿Por qué no se pueden crear hilos sin límite?

## 3.3 La interfaz Runnable

### 1. La interfaz Runnable

La técnica que vimos en el apartado anterior, de definir una clase que extiende de `Thread`, es una forma directa y sencilla de crear hilos en Java. Sin embargo, presenta una limitación importante: como bien sabemos, Java no permite la herencia múltiple de clases. Esto significa que, si definimos una clase que extiende de `Thread`, esta clase no podrá heredar de ninguna otra clase en la jerarquía de herencia de Java. Esta restricción de la herencia única puede ser un inconveniente significativo en muchos escenarios de programación orientada a objetos, donde podríamos querer que nuestra clase de hilo herede de otra clase base para reutilizar código o implementar una jerarquía de clases más compleja.

**Definición de Runnable**
```java
package java.lang;

@FunctionalInterface
public interface Runnable {
    void run();
}
```

Para solucionar este problema y proporcionar una forma más flexible y versátil de definir tareas concurrentes en Java, se introdujo la interfaz `Runnable`, perteneciente al paquete `java.lang`. La interfaz `Runnable` representa el comportamiento de una "tarea", es decir, un conjunto de líneas de código que puede ser ejecutado en un hilo de ejecución. La interfaz `Runnable` se ha convertido en la forma idiomática y recomendada en Java para definir tareas concurrentes, ya que evita la limitación de la herencia única y proporciona una mayor flexibilidad en el diseño de aplicaciones multihilo.

De esta manera, en vez de definir una clase que extienda de `Thread`, definiremos una clase que implemente la interfaz `Runnable`, permitiéndonos que la clase extienda de cualquier otra clase que nos interese.

La interfaz `Runnable` es muy sencilla y concisa. Su único objetivo es definir la tarea que se quiere ejecutar de forma concurrente. La interfaz `Runnable` posee un único método abstracto: el método `run()`. El método `run()` de la interfaz `Runnable` es análogo al método `run()` de la clase `Thread`. Cuando implementamos la interfaz `Runnable` en una clase, debemos sobrescribir el método `run()` para indicar el código que debe ser ejecutado como una tarea concurrente.

De hecho, es importante destacar que la propia clase `Thread` implementa la interfaz `Runnable`, y es por eso que la clase `Thread` ya dispone del método `run()` (heredado de la interfaz `Runnable`).

Así, definiremos una clase que represente la "tarea" y que implementará la interfaz `Runnable`:

**Implementando Runnable**
```java
class MyRunnable implements Runnable {

    // ...
    @Override
    public void run() {
        // ...
    }

}
```

### 2. Creación de un hilo que ejecute un Runnable

Sin embargo, es fundamental entender que la interfaz `Runnable` por sí sola no crea ni gestiona un hilo de ejecución. La interfaz `Runnable` solo define la tarea, el código que se va a ejecutar de forma concurrente. Para ejecutar realmente la tarea definida en un `Runnable` en un nuevo hilo de ejecución, necesitamos utilizar la clase `Thread` y asociar el objeto `Runnable` a un objeto `Thread`, como veremos a continuación.

Para ejecutar la tarea en un nuevo hilo de ejecución haremos:

**Ejecutando un Runnable en un hilo**
```java
public class Main {

    public static void main(String[] args) {
        new Thread(new MyRunnable()).start();
    }

}
```

Dado que la interfaz `Runnable` corresponde a una interfaz funcional, porque posee un único método abstracto, si estamos empleando Java 8+ podemos usar una expresión lambda o una referencia a método para representar el objeto `Runnable`. En el siguiente ejemplo creamos un nuevo objeto `Thread` al que le pasamos un nuevo objeto `Runnable` representado mediante una expresión _lambda_:

**Ejecutando en un hilo una lambda como Runnable**
```java
public class Main {

    public static void main(String[] args) {
        new Thread(() -> {
            // ...
        }).start();
    }

}
```

Es importante tener en cuenta que, si necesitamos pasar argumentos o datos al código que se va a ejecutar dentro del método `run()` del `Runnable`, debemos hacerlo a través del constructor de la clase que implementa `Runnable` o mediante métodos setter definidos en esa clase. La idea es almacenar los argumentos recibidos en el constructor o con los setters como atributos (campos) de la clase `Runnable`, de manera que el código del método `run()` pueda acceder a estos atributos y utilizar los valores de los argumentos durante la ejecución de la tarea.

Estas técnicas de paso de argumentos mediante constructor o setters son incompatibles con el empleo directo de expresiones lambda para crear Runnables, debido a las características de las lambdas (las lambdas son funciones anónimas y no tienen constructores ni atributos). Si necesitamos pasar argumentos a la tarea concurrente, normalmente tendremos que definir una clase separada que implemente Runnable y que tenga un constructor o setters para recibir los argumentos.

El constructor de la clase `Thread` está sobrecargado, `Thread(String name, Runnable runnable)`, de manera que podemos pasarle el nombre que queremos que tenga el hilo.

> [!tip] Vídeo
> [Vídeo explicativo](https://www.youtube.com/watch?v=xFSIaEvAApU)

### 3. Acceso desde el Runnable al hilo

> [!definition] Acceso al hilo desde el Runnable
> `Thread.currentThread()` retorna el objeto `Thread` en el que nos estamos ejecutando

Si desde el objeto `Runnable` necesitamos **acceder a información sobre el hilo de ejecución** en el que se está ejecutando, podemos usar **el método estático `Thread.currentThread()`, que retorna el objeto `Thread` en el que está ejecutando** dicha línea de código.

### 4. Beneficios de Runnable

En general, el uso de la interfaz `Runnable` se considera más flexible y recomendable que la herencia directa de `Thread` para la creación de hilos en Java, especialmente en la mayoría de los escenarios de programación multihilo. La principal ventaja de `Runnable` es la mayor flexibilidad que proporciona al evitar la limitación de la herencia única de Java.

Además, la interfaz Runnable es más genérica y versátil que la clase Thread. Los objetos `Runnable` no solo se pueden utilizar con la clase `Thread`, sino que también se pueden utilizar con otras clases y APIs de Java que gestionan la ejecución de tareas concurrentes, como los executors (ejecutores en español), que estudiaremos más adelante.

Así, la interfaz `Runnable` se considera la forma preferida y más idiomática de definir tareas concurrentes en Java en la mayoría de los casos.

### 5. Cómo "retornar" un valor desde un Runnable

Un aspecto importante a tener en cuenta es que el método `run()` de la interfaz `Runnable` está definido para no retornar ningún valor (`void`). Esto significa que, directamente, no podemos hacer que un hilo secundario (que ejecuta un `Runnable`) devuelva un resultado a través del método `run()`. Entonces, ¿cómo podemos hacer si necesitamos que un hilo secundario calcule un resultado y devuelva ese resultado al hilo que lo inició? Aunque el método `run()` no permite retornar directamente un valor, existen varias formas de "simular" el retorno de un resultado desde un Runnable:

- Definir un objeto compartido entre el hilo que inicia la tarea (hilo principal) y el hilo secundario (que ejecuta el `Runnable`), para almacenar el resultado. Es esencial utilizar mecanismos de sincronización adecuados para proteger el acceso concurrente al objeto compartido y evitar problemas de concurrencia.
- Defnir un atributo en la clase que implementa `Runnable` para almacenar el resultado del cálculo. El hilo principal, después de iniciar el hilo secundario y esperar a que termine, puede acceder al objeto `Runnable` y obtener el resultado accediendo al valor del campo que hemos definido. Esta técnica también requiere precauciones con la concurrencia si varios hilos acceden al mismo objeto `Runnable` y a su campo de resultado.
- Utilizar la interfaz `Callable` como alternativa a `Runnable` para definir tareas concurrentes que sí pueden retornar un resultado. Solo podemos usar objetos `Callable` con los ejecutores, que estudiaremos más adelante.

> [!tip] Vídeo
> [Vídeo explicativo](https://www.youtube.com/watch?v=EcU43lGhCYg)

### 6. Proyecto Runnable

Para ilustrar de forma práctica cómo crear y utilizar hilos en Java implementando la interfaz `Runnable` y utilizando el constructor de `Thread` que recibe un `Runnable`, vamos a reimplementar el mismo proyecto de las tablas de multiplicar que vimos en el apartado anterior, pero esta vez utilizando la interfaz `Runnable` en lugar de extender la clase `Thread`. Este proyecto nos permitirá comparar ambas formas de crear hilos en Java y ver cómo se utiliza la interfaz `Runnable` en la práctica para definir tareas concurrentes. Al igual que en el proyecto anterior, representaremos la tabla de multiplicar de un número definiendo una clase llamada `MultiplicationTable`, pero en este caso, esta clase implementará la interfaz `Runnable` en lugar de extender la clase `Thread`.

El código corresponde a las clases descritas en los ejemplos anterior.

**Proyecto Runnable** · [▶ Replit](https://repl.it/@PedroJoya/PR002-Runnable)

> [!warning] Código incompleto
> En Moodle el proyecto tiene las pestañas `Main`, `MultiplicationTable`, pero al copiarlo solo se guardó **`Main`**.

`Main.java`
```java
public class Main {

    public static void main(String[] args) {
        System.out.printf("%s: Lanzando hilos de la tabla de multiplicar\n", Thread.currentThread().getName());
        for (int i = 1; i <= 10; i++) {
            MultiplicationTable tableTask = new MultiplicationTable(i);
            Thread tableThread = new Thread(tableTask);
            tableThread.start();
        }
    }

}
```

Al ejecutar el proyecto podemos comprobar como el orden en que se muestran las líneas de las diferentes tablas de multiplicar no es igual al de un programa con un único hilo, e incluso puede ser diferentes en distintas ejecuciones.

Además, en el proyecto anterior, vemos como el `main()` se ejecuta en su propio hilo, conocido como hilo principal o `main`.

---

### Esquema

| Concepto | Sintaxis | Comportamiento |
|---|---|---|
| Definir la tarea | `class X implements Runnable` + `run()` | Solo define el código, no crea hilo |
| Ejecutarla en un hilo | `new Thread(new X()).start()` | El `Thread` ejecuta el `run()` del `Runnable` |
| Con lambda | `new Thread(() -> { ... }).start()` | `Runnable` es interfaz funcional |
| Con nombre | `new Thread(runnable, "nombre")` | Nombre del hilo |
| Hilo actual | `Thread.currentThread()` | El `Thread` que ejecuta esa línea |
| Pasar datos | constructor o setters | Las lambdas no tienen atributos ni constructor |
| "Devolver" un valor | objeto compartido · atributo del `Runnable` · `Callable` | `run()` es `void` |

### Relaciones

- [[03 - Gestión de hilos#3.2 La clase Thread]]: heredar de `Thread` (la otra forma).
- [[Programación basica/Tema 7/Herencia#12. Interfaces|Herencia → 12. Interfaces]]: implementar una interfaz.
- [[03 - Gestión de hilos#3.4 Prioridad de los hilos]]: el siguiente proyecto parte de este.

### Para repasar

- [ ] ¿Por qué se prefiere `Runnable` a heredar de `Thread`?
- [ ] ¿Crea un hilo un objeto `Runnable` por sí solo?
- [ ] ¿Cómo se pasan datos a la tarea? ¿Por qué no se puede con una lambda?
- [ ] ¿Para qué sirve `Thread.currentThread()`?
- [ ] ¿Cómo puede una tarea "devolver" un resultado si `run()` es `void`?

## 3.4 Prioridad de los hilos

### 1. Prioridad en los hilos

Como vimos anteriormente al hablar de la clase `Thread`, uno de los atributos de información gestionados internamente por cada hilo es su prioridad. La prioridad de un hilo es un valor entero que indica la importancia relativa de ese hilo con respecto a otros hilos en el sistema. La prioridad se utiliza como una guía para el planificador de hilos (scheduler) del sistema operativo y de la Máquina Virtual de Java (JVM) a la hora de decidir qué hilo debe ejecutarse en cada momento cuando hay múltiples hilos listos para ejecutarse.

En Java, cada hilo tiene asignada una prioridad que puede ser consultada y modificada (aunque con ciertas limitaciones, como veremos). Mediante el método `setPriority(int prioridad)` podemos establecer la prioridad de un determinado hilo, indicando al sistema la importancia que le damos a la ejecución de este hilo en relación con otros hilos del programa.

![Prioridades de hilos](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/242057/mod_resource/content/10/files/thread_priority.webp)
*Prioridades de hilos*

La clase Thread nos proporciona una serie de constantes estáticas que representan los valores estándar de prioridad que podemos utilizar al establecer la prioridad de un hilo. Estas constantes son:

- `Thread.MIN_PRIORITY`: Representa la prioridad mínima que puede tener un hilo. Su valor numérico es `1`. Se utiliza para hilos que realizan tareas de muy baja prioridad o en segundo plano que pueden ser relegadas a un segundo plano en favor de otros hilos más importantes.
- `Thread.NORM_PRIORITY`: Representa la prioridad normal o prioridad por defecto que se asigna a los hilos si no se especifica otra prioridad explícitamente. Su valor numérico es `5`. Se utiliza para la mayoría de los hilos que realizan tareas ordinarias en la aplicación.
- `Thread.MAX_PRIORITY`: Representa la prioridad máxima que puede tener un hilo. Su valor numérico es `10`. Se utiliza para hilos que realizan tareas de alta prioridad o críticas que deben tener preferencia en la ejecución sobre otros hilos menos importantes (aunque, como hemos advertido, sin garantías absolutas).

El rango de prioridades válidas para los hilos en Java es de `1` (mínima prioridad) a `10` (máxima prioridad), pasando por la prioridad normal `5`. Si intentamos establecer una prioridad fuera de este rango (por ejemplo, 0 o 11), el método `setPriority()` lanzará una excepción de tipo `IllegalArgumentException`.

Por defecto, si no establecemos explícitamente la prioridad de un hilo al crearlo, se le asigna la prioridad normal (`Thread.NORM_PRIORITY = 5`).

### 2. Recomendación sobre el uso de prioridades

> [!warning] Aviso
> `setPriority(priority)` solo hace una sugerencia al sistema operativo, no es una orden ni una garantía

Es importante entender que la prioridad de Java es solo una sugerencia que la Máquina Virtual de Java (JVM) transmite al sistema operativo, y este último decide cómo aplicarla.

Cuando llamamos a `thread.setPriority(priority)`, la JVM intenta mapear este valor (1-10) a los niveles de prioridad nativos que utiliza el planificador del sistema operativo (que suelen ser valores numéricos diferentes, o incluso constantes como "normal", "alta", o "tiempo real").

Los sistemas operativos POSIX (Linux, macOS) generalmente tienen un buen soporte para la prioridad de hilos. El planificador del sistema suele honrar la sugerencia de Java, dando más tiempo de CPU a los hilos de mayor prioridad (10) y menos a los de menor prioridad (1).

Windows utiliza un mapeo más "grueso" de las prioridades. A menudo, mapea todo el rango de Java (1-10) a solo unos pocos niveles de prioridad nativos (ej., NORMAL, HIGH, IDLE). Esto significa que cambiar la prioridad de Java de 6 a 8 podría no tener ningún efecto discernible porque ambos podrían mapear al mismo nivel de prioridad nativa de Windows.

En algunas plataformas incrustadas o sistemas en tiempo real, el mapeo de prioridades puede ser muy estricto o ignorarse por completo si el planificador del SO no permite la manipulación de prioridades por parte de programas de usuario.

El empleo de prioridades es útil para indicar al SO qué hilos son críticos para la capacidad de respuesta (ej., el hilo de interfaz de usuario) y cuáles pueden ejecutarse en segundo plano (ej., el hilo de guardado automático).

Sin embargo, por lo general **no se recomienda generalmente cambiar la prioridad de los hilos** en la mayoría de las aplicaciones multihilo.

Aunque Java proporciona el mecanismo para establecer la prioridad de los hilos, modificar las prioridades de los hilos de forma indiscriminada o sin una justificación muy clara puede ser contraproducente y generar más problemas que soluciones en la programación concurrente.

Es una práctica común evitar usar `MIN_PRIORITY` y `MAX_PRIORITY` a menos que el hilo sea verdaderamente crítico o un proceso de fondo que no importa si tarda más.

En particular, cambiar las prioridades de los hilos puede aumentar el riesgo de problemas de inanición (o _starvation_ en inglés) en los hilos de menor prioridad. Si en nuestra aplicación aumentamos artificialmente la prioridad de algunos hilos y disminuimos la prioridad de otros, podemos provocar involuntariamente situaciones de inanición en los hilos de menor prioridad, haciendo que nunca lleguen a ejecutarse o que tarden muchísimo tiempo en completar su tarea, incluso si tienen trabajo pendiente y están listos para ejecutarse.

En general, es preferible dejar que el scheduler del sistema operativo gestione la planificación de los hilos de forma equitativa y automática, basándose en criterios internos del sistema operativo y de la JVM, sin interferir manualmente con las prioridades de los hilos.

De hecho, nunca deben usarse para garantizar la corrección o la sincronización de un programa. Para eso se usan mecanismos de sincronización y coordinación que estudiaremos más adelante, como monitores, cerrojos, colas concurrentes, etc., para controlar el flujo de ejecución y la concurrencia entre los hilos, en lugar de manipular las prioridades de los hilos de forma manual.

Debemos tener muy claro que al utilizar el método `setPriority(prioridad)` para establecer la prioridad de un hilo, tan solo estamos haciendo una sugerencia al sistema operativo subyacente. NO estamos dando una orden imperativa al sistema operativo ni a la JVM, y NO tenemos ninguna garantía absoluta de que dicha sugerencia vaya a ser tenida en cuenta o de que vaya a producir el efecto deseado en la planificación de la ejecución de los hilos. La prioridad de los hilos en Java es un mecanismo orientativo y no determinista. El scheduler del sistema operativo (y de la JVM) intentará favorecer la ejecución de los hilos con mayor prioridad frente a los de menor prioridad, pero no está obligado a hacerlo siempre ni en todo momento.

### 3. Proyecto Priority

Similar al proyecto anterior de las tablas de multiplicar con Runnable, en este nuevo proyecto vamos a explorar el concepto de prioridad de los hilos y comprobar si realmente la prioridad influye en el orden de ejecución de los hilos. Vamos a modificar el proyecto anterior para asignar prioridades diferentes a los hilos que calculan las tablas de multiplicar, y observar si esto tiene algún efecto perceptible en el orden en que se muestran las líneas de salida de las tablas. En concreto, vamos a establecer la prioridad máxima (Thread.MAX_PRIORITY) para los hilos que calculan las tablas de los números pares, y la prioridad mínima (Thread.MIN_PRIORITY) para los hilos que calculan las tablas de los números impares, y comprobaremos si los hilos con prioridad máxima se ejecutan antes o con mayor frecuencia que los hilos con prioridad mínima.

**Proyecto Priority** · [▶ Replit](https://repl.it/@PedroJoya/PR003-Priority)

> [!warning] Código incompleto
> En Moodle el proyecto tiene las pestañas `Main`, `MultiplicationTable`, pero al copiarlo solo se guardó **`Main`**.

`Main.java`
```java
public class Main {

    public static void main(String[] args) {
        for (int i = 1; i <= 10; i++) {
            Thread thread = new Thread(new MultiplicationTable(i));
            if ((i % 2) == 0) {
                thread.setPriority(Thread.MAX_PRIORITY);
            } else {
                thread.setPriority(Thread.MIN_PRIORITY);
            }
            thread.start();
        }
    }

}
```

Al ejecutar el proyecto podemos comprobar como el orden en que se muestran las líneas de las diferentes tablas de multiplicar no es igual al de un programa con un único hilo, e incluso puede ser diferentes en distintas ejecuciones. Además vemos como establecer la prioridad no es ninguna garantía de ejecución temprana.

---

### Esquema

| Concepto | Sintaxis | Comportamiento |
|---|---|---|
| Cambiar prioridad | `hilo.setPriority(p)` | Solo una **sugerencia** al SO |
| Constantes | `MIN_PRIORITY` (1) · `NORM_PRIORITY` (5) · `MAX_PRIORITY` (10) | Por defecto, 5 |
| Fuera de rango | `setPriority(0)` / `setPriority(11)` | `IllegalArgumentException` |
| Linux/macOS vs. Windows | — | POSIX la respeta mejor; Windows agrupa en pocos niveles |
| Riesgo | prioridades muy distintas | Inanición de los hilos de baja prioridad |

### Relaciones

- [[03 - Gestión de hilos#5. Atributos de la clase Thread|3.2 → Atributos de la clase Thread]]: la prioridad como atributo.
- [[03 - Gestión de hilos#3.3 La interfaz Runnable]]: proyecto base de las tablas de multiplicar.
- [[01 - Programación concurrente#1.6 Sincronización]]: lo que sí sirve para ordenar la ejecución.

### Para repasar

- [ ] ¿Qué valores puede tomar la prioridad y cuál es el valor por defecto?
- [ ] ¿Garantiza `MAX_PRIORITY` que un hilo se ejecute antes?
- [ ] ¿Por qué Windows puede ignorar el cambio de 6 a 8?
- [ ] ¿Qué es la inanición y cómo la pueden provocar las prioridades?

## 3.5 Interrumpir un hilo

### 1. Motivos para interrumpir un hilo

Como hemos visto, un programa Java con más de un hilo de ejecución continúa ejecutándose hasta que todos sus hilos (que no sean demonios) finalizan su ejecución, o hasta que uno de sus hilos invoca el método `System.exit()` para terminar la aplicación completa. Sin embargo, en muchas situaciones prácticas, es necesario poder finalizar la ejecución de un hilo concreto de forma controlada y bajo demanda, sin tener que esperar a que termine por sí solo de forma natural. Esta necesidad de finalización controlada de hilos puede surgir por diversas razones, como por ejemplo:

- **Cancelar una tarea en curso**: Si un hilo está ejecutando una tarea de larga duración (como un cálculo complejo, una operación de red, etc.) y el usuario o la aplicación decide cancelar esa tarea antes de que termine, necesitamos un mecanismo para indicar al hilo que debe detener su ejecución inmediatamente.
- **Finalizar un hilo al terminar su utilidad**: En algunas aplicaciones, un hilo puede ser necesario solo durante un cierto tiempo o para realizar una tarea específica, y una vez que esa tarea se ha completado o ya no es necesario, queremos finalizar el hilo para liberar recursos del sistema y evitar que siga consumiendo CPU innecesariamente.
- **Cerrar la aplicación de forma controlada**: En aplicaciones multihilo, antes de finalizar la aplicación completa, es conveniente asegurarse de que todos los hilos han terminado correctamente y han liberado los recursos que pudieran estar utilizando. Para ello, necesitamos un mecanismo para indicar a cada hilo que debe finalizar su ejecución de forma ordenada.

### 2. Mecanismo de interrupción

![Interrupción de un hilo](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/242057/mod_resource/content/10/files/thread_interrupt.png)
*Interrupción de un hilo*

Para hacer frente a esta necesidad de finalización controlada de hilos, Java proporciona un mecanismo de interrupción que permite indicar a un hilo que se desea que finalice su ejecución. Este mecanismo de interrupción en Java tiene una característica importante y peculiar: no es un mecanismo de finalización forzosa e inmediata, sino que es un mecanismo cooperativo.

Esto significa que es el propio hilo el que debe comprobar periódicamente si ha sido interrumpido o no, y decidir si aceptar la solicitud de finalización y terminar su ejecución de forma ordenada, o ignorar la solicitud y seguir con su ejecución (aunque no es el comportamiento que se espera de un hilo bien programado en caso de interrupción). Si el hilo decide aceptar la interrupción y finalizar, simplemente retornará (hará `return`) del método `run()`, lo que provocará la terminación natural del hilo.

La clase `Thread` mantiene internamente un atributo booleano (un flag o bandera) que indica si el hilo ha sido interrumpido o no. Inicialmente, este atributo está a `false` para todos los hilos.

Cuando se llama al método `interrupt()` de un objeto `Thread` desde otro hilo, lo que ocurre es que se establece este atributo booleano a `true` para el hilo sobre el que se ha invocado `interrupt()`.

Es importante entender que el método `interrupt()` no fuerza la terminación inmediata del hilo. El método `interrupt()` simplemente envía una señal o solicitud de interrupción al hilo, activando su bandera de interrupción (poniéndola a `true`). Es responsabilidad del propio hilo (del código que se está ejecutando dentro del hilo) comprobar periódicamente el valor de esta bandera de interrupción y actuar en consecuencia, decidiendo si debe finalizar su ejecución de forma ordenada o continuar con su tarea (aunque lo esperado es que el hilo responda a la interrupción y termine de forma cooperativa).

> [!danger] Nunca hagas esto
> Nunca uses el método `stop()` de la clase Thread

La clase `Thread` dispone de un método llamado `stop()` que parece a primera vista que podría servir para forzar la finalización inmediata de un hilo. El método `stop()` efectivamente fuerza que un hilo deje de ejecutarse de forma abrupta e inmediata, sin darle tiempo a realizar ninguna operación de limpieza o liberación de recursos. Pero esta forma de actuar es extremadamente peligrosa e insegura. El método `stop()` es inherentemente inseguro y puede provocar graves problemas en la aplicación multihilo, como corrupción de datos, inconsistencia de estado, liberación incorrecta de recursos, bloqueos inesperados, y comportamiento impredecible e inestable de la aplicación.

### 3. Comprobación de haber sido interrumpido

> [!warning] Aviso
> `Thread.interrupted()` retorna el _flag_ de interrumpido y lo establece a `false`

Podemos utilizar el método de instancia `isInterrupted()` para consultar el valor actual de la bandera de interrupción de un hilo en particular. El método `isInterrupted()` retorna `true` si la bandera de interrupción del hilo está activada, y `false` en caso contrario. El método `isInterrupted()` no modifica el valor de la bandera de interrupción, simplemente lo consulta.

Por tanto, dentro del método `run()` del hilo deberemos comprobar periódicamente el valor de `isInterrupted()` para comprobar si se ha solicitado la interrupción del hilo.

**Consulta de si el hilo marcado para interrupción**
```java
public class MyRunnable implements Runnable {

    @Override
    public void run() {
        while (!Thread.currentThread().isInterrupted()) {
            // ...
        }
    }

}
```

### 4. El método estático Thread.interrupted()

Existe otro método en la clase `Thread`, en este caso estático, llamado `Thread.interrupted()` que retorna si el hilo que se está ejecutando ha sido interrumpido o no, y establece dicho atributo a `false`.

Es fundamental tener cuidado con el método estático `Thread.interrupted()`, ya que su comportamiento es ligeramente diferente al del método de instancia `isInterrupted()` y puede llevar a errores sutiles si no se comprende bien su funcionamiento.

El método estático `Thread.interrupted()` realiza dos acciones atómicas en una sola llamada: primero, retorna el valor actual de la bandera de interrupción del hilo actual (el hilo que está ejecutando la llamada a `Thread.interrupted()`), y segundo, e inmediatamente después, establece la bandera de interrupción de ese mismo hilo a `false`.

Esta característica de borrar la bandera de interrupción después de consultarla hace que el método `Thread.interrupted()` sea menos adecuado para la comprobación periódica de la interrupción dentro de un bucle o de un método `run()`.

El método `Thread.interrupted()` es más adecuado para ser utilizado por el propio hilo, fuera del bucle de comprobación de interrupción, en situaciones muy específicas donde se quiere comprobar si el hilo ha sido interrumpido y al mismo tiempo limpiar la bandera de interrupción, para que no se propague más la señal de interrupción, siempre y cuando el hilo esté implementando una política de cancelación.

> [!tip] Consejo
> En general se prefiere usar `isInterrupted()` frente a `Thread.interrupted()`.

En la gran mayoría de los casos de programación multihilo en Java, y especialmente cuando se trabaja con `Runnable`, se prefiere utilizar el método de instancia `isInterrupted()` frente al método estático `Thread.interrupted()` para comprobar el estado de interrupción de un hilo, debido a su comportamiento más seguro, predecible y adecuado para la cooperación en la gestión de la interrupción.

### 5. Interrupción y métodos bloqueantes

Un aspecto muy importante del mecanismo de interrupción en Java es su interacción con las operaciones bloqueantes de los hilos. En la programación multihilo, es muy común que un hilo se vea bloqueado o en espera mientras realiza ciertas operaciones que pueden tardar un tiempo indeterminado en completarse, como por ejemplo las operaciones `wait()`, `join()`, `sleep()` (que veremos más adelante), o las llamadas de E/S bloqueantes, como operaciones de lectura o escritura en ficheros, sockets de red, pipes, terminales, etc.

Todas estas operaciones se denominan "operaciones bloqueantes" porque tienen la capacidad de poner al hilo en estado de bloqueo o espera, deteniendo su progreso hasta que se cumpla una determinada condición.

El mecanismo de interrupción en Java está especialmente diseñado para interactuar de forma cooperativa con estas operaciones bloqueantes. Si un hilo intenta ejecutar alguna de estas operaciones bloqueantes (como `wait()`, `join()`, `sleep()`, o llamadas de E/S bloqueantes), y en ese momento o mientras está bloqueado en la operación, dicho hilo tiene activado su bandera booleana de interrupción, la llamada al método bloqueante no se completará de forma normal, sino que lanzará automáticamente la excepción `InterruptedException`.

De forma similar, si un hilo ya está bloqueado en alguna de estas operaciones bloqueantes, y se le activa el valor booleano de interrupción desde otro hilo (se llama a `thread.interrupt()` desde otro hilo mientras el hilo está bloqueado), el hilo que estaba bloqueado será desbloqueado inmediatamente (saldrá del estado de bloqueo) y se le lanzará automáticamente la excepción `InterruptedException`.

La excepción `InterruptedException` es la forma en que Java señala a un hilo que ha sido interrumpido mientras estaba realizando una operación bloqueante. La excepción `InterruptedException` no es un error en sí mismo, sino que es parte del mecanismo de interrupción cooperativa. La excepción `InterruptedException` es la forma en que el hilo coopera con la solicitud de interrupción, indicando que ha recibido la señal de interrupción y que va a intentar finalizar su ejecución de forma ordenada.

Cuando un hilo recibe una excepción `InterruptedException`, debe capturar esta excepción en un bloque `catch` y gestionar la interrupción de forma adecuada, normalmente terminando la ejecución del método `run()` (haciendo `return`) para finalizar el hilo de forma controlada.

Piensa en `InterruptedException` como una señal muy específica. Si un método te _obliga_ a manejarla (es una _checked exception_), es porque es un **método de bloqueo** (como `sleep()`, `wait()`, `join()`, `take()` de un `BlockingQueue`, `lockInterruptibly()` de un `ReentrantLock`, etc.).

Cualquier método bien diseñado en la biblioteca estándar de Java (como los del paquete `java.util.concurrent`) que lanza `InterruptedException` cumple con el siguiente contrato: al capturar esta excepción se **limpia el estado de interrupción** en el _flag_ o indicador de interrupción, para que sea el código que captura la excpeción la que decida qué hacer. Este hecho puede causar problemas al código que se encuentre más arriba en la pila de llamadas (_call stack_) y que necesite saber sobre la interrupción.

Por eso, la práctica recomendada es volver a marcar el hilo como interrumpido en el bloque `catch`, llamando a `Thread.currentThread().interrupt()`, si queremos que el código superior (quien llamó a nuestro método) se entere de que la interrupción ocurrió.

**Excepción InterruptedException**
```java
public class MyRunnable implements Runnable {

    @Override
    public void run() {
        while (!Thread.currentThread().isInterrupted()) {
            // ...
            try {
                Thread.sleep(sleepingTime);
            } catch (InterruptedException e) {
                // The thread has been interrupted
                Thread.currentThread().interrupt();
                return;
            }
        }
    }

}
```

Si lo que queremos es detener la ejecución inmediatamente en respuesta a la interrupción, otra opción es envolver (_wrap_) la `InterruptedException` en una `RuntimeException` y lanzarla, lo que permite que la interrupción se propague hacia arriba por la pila de llamadas, incluso a través de métodos que no declaran `InterruptedException` en su cláusula `throws`. Esto es particularmente útil en contextos donde no puedes añadir _checked exceptions_ a las firmas de los métodos (como al implementar interfaces que no las declaran).

Cuando el código de un hilo no es sencillo, como por ejemplo en el caso de que el código del `run()` llame a otros métodos, o que utilice recursividad, el método descrito anteriormente de capturar directamente la excepción `InterruptedException` dentro del bucle `run()` puede llegar a ser complejo de implementar y mantener. En estos casos más complejos, es mejor opción dejar que los métodos internos del hilo lancen la excepción `InterruptedException` cuando detecten que el hilo ha sido marcado como interrumpido, y propagar la excepción hacia arriba en la cadena de llamadas, hasta que finalmente la excepción llegue al método `run()`, donde la capturaremos en un bloque `catch` y gestionaremos la interrupción terminando el hilo. Para ello, los métodos internos que puedan realizar operaciones bloqueantes (o que llamen a otros métodos que puedan hacerlo) deben declarar que lanzan la excepción `InterruptedException` en su cláusula `throws InterruptedException` en la firma del método. Dentro de estos métodos, en lugar de capturar la excepción InterruptedException directamente, simplemente la dejamos propagar hacia el método llamador.

**Excepción InterruptedException en funciones recursivas**
```java
public class MyRunnable implements Runnable {

    @Override
    public void run() {
        try {
            recursiveMethod(initialValue);
        } catch (InterruptedException e) {
            // The thread has been interrupted
            return;
        }
    }

    private void recursiveMethod(int value) throws InterruptedException {
        // ...
    }

}
```

En general, debemos decidir qué hacer cuando detectamos que el hilo ha sido marcado para interrupción. Tenemos varias opciones:

- Propagar la excepción `InterruptedException` simplemente no capturándola.
- Capturar la excepción, realizar operaciones de liberaciones de recursos obtenidos por el hilo y después relanzar la excepción.
- Capturar la excepción y terminar.
- Capturar la excepción, restaurar el indicador de interrupción y terminar.

> [!tip] Vídeo
> [Vídeo explicativo](https://www.youtube.com/watch?v=7ixYJ4BR7Z8)

### 6. Proyecto Interrupt

En este proyecto vamos a desarrollar un programa sencillo que ilustra el mecanismo básico de interrupción cooperativa de hilos en Java, utilizando los métodos `interrupt()` e `isInterrupted()`. Crearemos un hilo dedicado a mostrar por pantalla números primos de forma indefinida, y desde el hilo principal, después de un cierto tiempo, solicitaremos al hilo impresor de números primos que finalice su ejecución utilizando el mecanismo de interrupción que hemos descrito anteriormente. Este proyecto nos permitirá ver en la práctica cómo se utiliza `interrupt()` para solicitar la interrupción de un hilo, y cómo el hilo debe comprobar periódicamente su estado de interrupción con `isInterrupted()` y responder a la interrupción terminando su ejecución de forma controlada.

**Proyecto Interrupt** · [▶ Replit](https://repl.it/@PedroJoya/PR004-Interrupt)

> [!warning] Código incompleto
> En Moodle el proyecto tiene las pestañas `Main`, `PrimeNumberPrinter`, pero al copiarlo solo se guardó **`Main`**.

`Main.java`
```java
public class Main {

    public static void main(String[] args) throws InterruptedException {
        Thread thread = new Thread(new PrimeNumberPrinter(), "Prime number printer");
        thread.start();
        // Sleep for 2 second.
        Thread.sleep(2000);
        // Active interruption flag in thread.
        thread.interrupt();
    }

}
```

Si ejecutamos el proyecto veremos que tan sólo se imprimen números durante dos segundos, dado que transcurrido dicho tiempo el hilo principal interrumpe el hilo secundario.

### 7. Proyecto InterruptedRecursiveFactorial

En este proyecto vamos a desarrollar un programa más elaborado que ilustra la técnica de propagación de la excepción `InterruptedException` para gestionar la interrupción de hilos en código más complejo, especialmente en funciones recursivas. Crearemos un hilo dedicado a mostrar por pantalla el factorial de los números naturales de forma indefinida, utilizando una función recursiva para calcular el factorial. Desde el hilo principal, después de un cierto tiempo, solicitaremos al hilo impresor de factoriales que finalice su ejecución utilizando el mecanismo de interrupción, y veremos cómo se propaga la excepción `InterruptedException` a través de las llamadas recursivas hasta llegar al método `run()`, donde se gestiona la interrupción y se termina el hilo de forma controlada. Este proyecto nos permitirá comprender mejor cómo manejar la interrupción en código recursivo y cómo utilizar la propagación de excepciones para simplificar la gestión de la interrupción en código complejo.

**Proyecto InterruptedRecursiveFactorial** · [▶ Replit](https://repl.it/@PedroJoya/PR005-InterruptedRecursiveFactorial)

> [!warning] Código incompleto
> En Moodle el proyecto tiene las pestañas `Main`, `FactorialPrinter`, pero al copiarlo solo se guardó **`Main`**.

`Main.java`
```java
public class Main {

    public static void main(String[] args) throws InterruptedException {
        Thread thread = new Thread(new FactorialPrinter(), "Factorial printer");
        thread.start();
        Thread.sleep(2000);
        thread.interrupt();
    }

}
```

Si ejecutamos el proyecto veremos que tan sólo se imprimen factoriales durante dos segundos, dado que transcurrido dicho tiempo el hilo principal interrumpe el hilo secundario.

---

### Esquema

| Concepto | Sintaxis | Comportamiento |
|---|---|---|
| Pedir la interrupción | `hilo.interrupt()` | Pone el _flag_ a `true`; **no** para el hilo |
| Consultar | `Thread.currentThread().isInterrupted()` | No modifica el _flag_ (preferido) |
| Consultar y limpiar | `Thread.interrupted()` (estático) | Devuelve el _flag_ y lo pone a `false` |
| Métodos bloqueantes | `sleep()`, `join()`, `wait()`… | Lanzan `InterruptedException` y limpian el _flag_ |
| Restaurar el _flag_ | `Thread.currentThread().interrupt()` en el `catch` | Para que el código de arriba se entere |
| Código recursivo | `throws InterruptedException` hasta `run()` | Se captura una sola vez |
| Prohibido | `stop()` | Inseguro: corrompe datos y estado |

### Relaciones

- [[03 - Gestión de hilos#3.6 Dormir un hilo]]: `sleep()` como método bloqueante interrumpible.
- [[03 - Gestión de hilos#3.7 Esperar la finalización de un hilo]]: `join()` y la interrupción.
- [[Programación basica/Tema 6/Excepciones#2. Try-catch|Excepciones → 2. Try-catch]] y [[Programación basica/Tema 6/Excepciones#7. Throws|Excepciones → 7. Throws]].

### Para repasar

- [ ] ¿Por qué se dice que la interrupción es cooperativa?
- [ ] Diferencia entre `isInterrupted()` y `Thread.interrupted()`.
- [ ] ¿Qué ocurre si se interrumpe un hilo que está en `sleep()`?
- [ ] ¿Por qué se vuelve a llamar a `interrupt()` dentro del `catch`?
- [ ] ¿Por qué no se debe usar `stop()`?
- [ ] Cuatro formas de reaccionar a una `InterruptedException`.

## 3.6 Dormir un hilo

### 1. Motivos para dormir un hilo

En muchas ocasiones, en la programación multihilo, resulta interesante poder suspender temporalmente la ejecución de un hilo durante un periodo de tiempo determinado. La capacidad de "dormir" un hilo es una técnica fundamental en la programación concurrente, que permite lograr diversos objetivos, como por ejemplo:

- **Liberar la CPU para otros hilos o procesos**: Cuando un hilo está inactivo o no necesita ejecutarse de forma continua durante un cierto tiempo (por ejemplo, porque está esperando un evento externo, o porque necesita reducir su consumo de CPU), dormir el hilo permite que el sistema operativo pueda asignar el tiempo de CPU a otros hilos o procesos que sí tengan trabajo pendiente, mejorando la eficiencia y la capacidad de respuesta general del sistema. En lugar de que el hilo se quede en un bucle de espera activa (consumiendo CPU innecesariamente), dormir el hilo lo pone en estado de espera pasiva, liberando la CPU para que otros hilos puedan utilizarla.
- **Controlar la frecuencia de ejecución de tareas periódicas**: En aplicaciones que realizan tareas periódicas (como el ejemplo del sensor que se menciona, o como tareas de monitorización, lectura de datos a intervalos regulares, actualización de interfaces gráficas a cierta frecuencia, etc.), dormir el hilo entre cada ejecución de la tarea permite controlar la frecuencia con la que se realiza la tarea, evitando que se ejecute de forma excesivamente rápida o innecesaria, y ajustando la frecuencia a las necesidades de la aplicación. Por ejemplo, si un hilo debe comprobar el estado de un sensor cada minuto, después de cada comprobación, el hilo puede dormirse durante aproximadamente un minuto, liberando la CPU durante ese tiempo y asegurando que la siguiente comprobación se realice aproximadamente un minuto después.
- **Simular esperas o retrasos en la ejecución**: En pruebas, simulaciones o demos de aplicaciones multihilo, puede ser útil introducir retrasos artificiales en la ejecución de ciertos hilos para simular condiciones de carga, latencia o espera en el sistema. Dormir un hilo es una forma sencilla de simular estos retrasos y observar el comportamiento de la aplicación en diferentes escenarios.

> [!definition] Uso de Thread.sleep()
> Nosotros usaremos `Thread.sleep()` para simular tareas que tardan un determinado tiempo en ejecutarse

### 2. Dormir un hilo

![Dormir un hilo](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/242057/mod_resource/content/10/files/thread_sleep.png)
*Dormir un hilo*

Para dormir un hilo en Java, podemos utilizar el método estático `Thread.sleep(long milliseconds)`, que recibe como argumento un valor entero que indica el número de milisegundos que queremos que el hilo suspenda su ejecución. Cuando se invoca el método `Thread.sleep(milliseconds)` desde un hilo, el hilo que está ejecutando la llamada libera la CPU y pasa al estado de suspendido por tiempo (_time waiting_) durante el tiempo especificado. Durante este tiempo, el hilo no consume tiempo de CPU y no puede ejecutarse. La CPU queda libre para ejecutar otros hilos o procesos.

Una vez que transcurre el tiempo indicado (o si el hilo es interrumpido antes de tiempo, como veremos más adelante), el hilo vuelve a estar listo para ejecutarse (pasa al estado listo o ejecutable), y continuará su ejecución en la instrucción siguiente a la llamada a `sleep()`, tan pronto como el planificador de hilos (_scheduler_) del sistema operativo le asigne tiempo de CPU (lo ponga en estado "en ejecución").

Java 19 trajo consigo una nueva versión del método estático `Thread.sleep(Duration duration)`, que recibe un objeto `Duration` con el que se indica el tiempo que se desea "dormir" el hilo.

Existe otra posibilidad alternativa y más flexible para dormir un hilo, que consiste en utilizar el método `sleep()` de algún elemento de la enumeración `TimeUnit`, definida en el paquete `java.util.concurrent`. La enumeración `TimeUnit` proporciona una serie de constantes que representan diferentes unidades de tiempo (como segundos, milisegundos, nanosegundos, minutos, horas, días), y cada constante de `TimeUnit` tiene un método `sleep(long tiempo)` que permite dormir el hilo durante el tiempo especificado en la unidad de tiempo correspondiente a esa constante, en lugar de tener que especificar el tiempo siempre en milisegundos como en `Thread.sleep(milliseconds)`. Por ejemplo: `TimeUnit.SECONDS.sleep(1)`, `TimeUnit.MILLISECONDS.sleep(100)`, `TimeUnit.MINUTES.sleep(5)`, etc.

Utilizar `TimeUnit.unidad.sleep(tiempo)` puede ser más legible y expresivo que utilizar `Thread.sleep(milisegundos)`, especialmente cuando se quieren especificar tiempos de suspensión en unidades diferentes a milisegundos (como segundos, minutos, horas, etc.).

### 3. Interacción con el mecanismo de interrupción

Un aspecto muy importante a tener en cuenta al utilizar `Thread.sleep()` (o `TimeUnit.unidad.sleep()`) es su interacción con el mecanismo de interrupción de hilos. Como vimos en el apartado anterior, si un hilo es marcado como interrumpido (con `thread.interrupt()`), y ese hilo intenta ejecutar una operación bloqueante, como `sleep()`, la operación bloqueante no se completará de forma normal, sino que lanzará inmediatamente la excepción `InterruptedException`.

Esto ocurre incluso si el hilo ya estaba dormido (bloqueado en `sleep()`) y se le marca como interrumpido desde otro hilo. En ese caso, el hilo se despertará inmediatamente de su estado de dormido y se le lanzará la excepción `InterruptedException`, sin esperar a que concluya el tiempo durante el cual el hilo debía estar dormido. Es decir, si se interrumpe un hilo mientras está dormido con `sleep()`, la interrupción tiene prioridad sobre el tiempo de suspensión, y el hilo se despierta inmediatamente y es notificado de la interrupción mediante la excepción `InterruptedException`.

Además, es importante recordar que, cuando se lanza la excepción `InterruptedException` en respuesta a una interrupción durante `sleep()`, la marca de interrupción del hilo se limpia (se establece a `false`). Esto significa que, si se quiere que la señal de interrupción se mantenga activa después de capturar la excepción `InterruptedException`, es necesario restaurar manualmente la marca de interrupción llamando de nuevo a `Thread.currentThread().interrupt()` dentro del bloque catch de `InterruptedException`.

### 4. El método yield()

> [!warning] Aviso
> No se recomienda el uso del método `yield()`

La clase `Thread` posee otro método llamado `yield()` (que significa "ceder") que parece a primera vista que podría servir para liberar voluntariamente la CPU y dar oportunidad a otros hilos de ejecutarse. El método `yield()` intenta hacer que el hilo que lo invoca ceda voluntariamente el uso de la CPU al planificador de hilos (scheduler) del sistema operativo, sugiriendo que el hilo actual está dispuesto a dejar de ejecutarse temporalmente para que otros hilos iguales o de mayor prioridad puedan tener la oportunidad de ejecutarse.

Sin embargo, es fundamental entender que la JVM no garantiza que dicha cesión se lleve a cabo siempre ni de forma inmediata. El comportamiento exacto del método yield() es altamente dependiente de la implementación de la JVM y del sistema operativo subyacente. La JVM puede ignorar completamente la llamada a `yield()` y seguir ejecutando el hilo que lo invocó sin ceder la CPU, o puede intentar ceder la CPU, pero sin ninguna garantía de que otros hilos realmente vayan a ser ejecutados inmediatamente después. En muchos casos, la llamada a `yield()` puede no tener ningún efecto perceptible en el comportamiento de la aplicación multihilo.

Debido a esta falta de garantías y a su comportamiento impredecible y dependiente de la plataforma, el método `yield()` no se considera una herramienta fiable ni útil para la programación multihilo en Java. Utilizar `yield()` para intentar controlar el flujo de ejecución de los hilos o para mejorar el rendimiento de la aplicación es generalmente ineficaz y puede llevar a comportamientos inesperados y difíciles de depurar, por lo que se recomienda no usar este método.

En la gran mayoría de los casos, existen alternativas mucho más adecuadas y fiables para lograr los objetivos que teóricamente se podrían intentar conseguir con `yield()`, como por ejemplo, utilizar mecanismos de sincronización adecuados (monitores, cerrojos, colas concurrentes, etc.) para controlar el acceso a recursos compartidos y la coordinación entre hilos, o utilizar `Thread.sleep()` para introducir pausas temporales controladas en la ejecución de los hilos.

> [!tip] Vídeo
> [Vídeo explicativo](https://www.youtube.com/watch?v=0JRNoUQm-Nc)

### 5. Precisión de sleep()

Es importante tener en cuenta que el tiempo de suspensión especificado en `Thread.sleep()` es un valor aproximado y no una garantía de precisión absoluta. El tiempo real que el hilo permanece dormido puede ser igual o ligeramente mayor al valor especificado, pero nunca menor. La precisión de `sleep()` depende de la granularidad del reloj del sistema operativo y de la carga del sistema. En sistemas operativos en tiempo real, la precisión del `sleep()` puede ser mayor, pero en sistemas operativos de propósito general, la precisión puede ser menor. En general, podemos considerar que `Thread.sleep()` proporciona una suspensión temporal razonablemente precisa para la mayoría de las aplicaciones Java, pero no debemos confiar en una precisión milimétrica o en tiempo real.

### 6. Proyecto Clock

En este proyecto vamos a desarrollar un programa sencillo que ilustra el uso del método `Thread.sleep()` para introducir pausas temporales en la ejecución de un hilo y para implementar tareas periódicas. Crearemos un hilo que simule un reloj digital, mostrando por pantalla la hora actual (horas, minutos y segundos) cada segundo. Para lograr esto, utilizaremos el método `sleep()` para dormir el hilo durante un segundo entre cada muestra de la hora, creando así un bucle de ejecución periódica que se repite aproximadamente cada segundo. Además, transcurridos unos segundos, el hilo principal interrumpirá al hilo reloj utilizando el mecanismo de interrupción que vimos en el apartado anterior, para detener la ejecución del reloj de forma controlada.

**Proyecto Clock** · [▶ Replit](https://repl.it/@PedroJoya/PR006-Clock)

> [!warning] Código incompleto
> En Moodle el proyecto tiene las pestañas `Main`, `SecondsHand`, pero al copiarlo solo se guardó **`Main`**.

`Main.java`
```java
import java.util.concurrent.TimeUnit;

public class Main {

    public static void main(String[] args) throws InterruptedException {
        Thread thread = new Thread(new SecondsHand(), "Seconds hand");
        thread.start();
        TimeUnit.SECONDS.sleep(5);
        thread.interrupt();
    }

}
```

Si ejecutamos el programa veremos que se va mostrando la hora segundo a segundo hasta que pasan 5 segundos, momento en el que el hilo principal interrumpe al hilo secundario.

---

### Esquema

| Concepto | Sintaxis | Comportamiento |
|---|---|---|
| Dormir | `Thread.sleep(ms)` · `Thread.sleep(Duration)` (Java 19) | Pasa a _timed waiting_, libera la CPU |
| Con unidades | `TimeUnit.SECONDS.sleep(1)` | Más legible |
| Interrupción | interrumpir durante `sleep()` | `InterruptedException` inmediata y _flag_ a `false` |
| Precisión | — | Duerme **al menos** lo indicado, nunca menos |
| Ceder la CPU | `Thread.yield()` | ❌ Sin garantías, no se recomienda |

### Relaciones

- [[03 - Gestión de hilos#7.6 Suspendido por tiempo (timed waiting)|3.1 → Suspendido por tiempo]]: el estado al que pasa el hilo.
- [[03 - Gestión de hilos#3.5 Interrumpir un hilo]]: el mecanismo de interrupción.
- [[03 - Gestión de hilos#3.7 Esperar la finalización de un hilo]]: otro método bloqueante.

### Para repasar

- [ ] ¿En qué estado queda un hilo que llama a `sleep()`?
- [ ] ¿Qué ventaja tiene `TimeUnit` frente a `Thread.sleep(ms)`?
- [ ] ¿Qué pasa con el _flag_ de interrupción al saltar la `InterruptedException`?
- [ ] ¿Puede `sleep(1000)` durar menos de un segundo?
- [ ] ¿Por qué no se recomienda `yield()`?

## 3.7 Esperar la finalización de un hilo

### 1. Motivos para esperar la finalización de un hilo

![Esperar la finalización de un hilo](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/242057/mod_resource/content/10/files/thread_join.png)
*Esperar la finalización de un hilo*

En muchas situaciones de programación multihilo, es necesario que un hilo (normalmente el hilo principal u otro hilo coordinador) espere a que uno o varios hilos secundarios terminen su ejecución antes de poder continuar con su propia tarea. Esta necesidad de "espera de finalización" de hilos es fundamental para sincronizar la ejecución de diferentes partes de un programa multihilo y asegurar que las operaciones se realicen en el orden correcto y cuando sea necesario. Algunos ejemplos típicos de situaciones donde es imprescindible esperar la finalización de hilos son:

- **Inicialización de la aplicación**: Si se lanzan varios hilos para realizar tareas de inicialización del programa (como cargar datos de configuración, establecer conexiones de red, inicializar recursos compartidos, etc.), el hilo principal debe esperar a que todos estos hilos de inicialización terminen correctamente antes de continuar con la ejecución principal de la aplicación. Es esencial que la inicialización se complete antes de que la aplicación empiece a realizar otras tareas que dependan de los recursos inicializados.
- **Procesamiento paralelo de datos con agregación de resultados**: En aplicaciones que realizan procesamiento paralelo de grandes conjuntos de datos, se puede dividir el trabajo en varios hilos, cada uno procesando una parte de los datos. Una vez que todos los hilos han terminado de procesar sus partes correspondientes, es necesario que el hilo principal (o un hilo coordinador) espere a que todos los hilos de procesamiento finalicen para poder agregar o combinar los resultados parciales generados por cada hilo y obtener el resultado final completo. Sin esta espera de finalización, el hilo principal podría intentar agregar los resultados antes de que todos los hilos de procesamiento hayan terminado, lo que llevaría a un resultado incompleto o incorrecto.
- **Tareas dependientes de resultados de hilos secundarios**: En general, si una tarea principal (ejecutada por un hilo) depende de los resultados o acciones realizadas por hilos secundarios, es necesario que el hilo principal espere a que todos los hilos secundarios que generan los resultados necesarios terminen su ejecución antes de poder continuar con la tarea principal. Esta espera de finalización garantiza que los resultados necesarios estén disponibles y completos antes de que la tarea principal intente utilizarlos.

### 2. Esperar la finalización de un hilo

Para hacer frente a esta necesidad de esperar la finalización de hilos, la clase `Thread` proporciona el método `join()`. Cuando se invoca el método `join()` sobre un objeto `Thread` desde otro hilo (hilo llamador), lo que ocurre es que la ejecución del hilo llamador se suspende (se bloquea) hasta que el hilo sobre el que se ha invocado `join()` (hilo llamado) finalice su ejecución. Una vez que el hilo llamado termina, el hilo llamador se desbloquea y continúa su ejecución en la instrucción siguiente a la llamada a `join()`. De esta manera, podríamos decir que el hilo llamador espera la unión (`join`) del hilo llamado, es decir, espera a que el hilo llamado se una a su ejecución tras finalizar.

> [!definition] Sincronización final
> `join()` supone un punto de sincronización con la terminación de otro hilo

Por ejemplo, si desde el hilo principal de la aplicación se realiza la llamada `hilo2.join()`, el hilo principal de la aplicación suspende su ejecución y se queda bloqueado hasta que finaliza la ejecución del hilo `hilo2`. Solo cuando `hilo2` termina, el hilo principal se desbloquea y continúa su ejecución a partir de la instrucción siguiente a `hilo2.join()`.

Si el hilo sobre el que se ejecuta join() no había sido iniciado (nunca se llamó a `start()` sobre él), la llamada al método `join()` retorna inmediatamente, sin esperar nada, ya que el hilo no está en ejecución.

No debemos olvidar que cualquier hilo puede esperar la finalización de otro hilo, no sólo es el el hilo principal el que puede esperar a otros hilos.

### 3. Espera de finalización con timeout

Java proporciona una sobrecarga adicional del método `join()` con el formato `join(long milisegundos)`, que permite que la espera no sea indefinida, sino que se establezca un tiempo máximo de espera (_timeout_). En este caso, cuando se invoca `join(long milisegundos)` sobre un hilo (hilo llamado) desde otro hilo (hilo llamador), el hilo llamador suspende su ejecución y espera a que ocurra una de estas dos cosas primero:

- Que el hilo llamado termine su ejecución de forma natural: Si el hilo llamado finaliza su método `run()` y termina su ejecución antes de que transcurra el tiempo máximo de espera especificado en `join(long milisegundos)`, el hilo llamador se desbloquea inmediatamente y continúa su ejecución en la instrucción siguiente a `join(long milisegundos)`.
- Que transcurra el tiempo máximo de espera (_timeout_) especificado en `join(long milisegundos)`: Si el hilo llamado no ha terminado su ejecución antes de que transcurra el tiempo máximo de espera (_timeout_) especificado en `join(long milisegundos)`, el hilo llamador se desbloquea automáticamente una vez que se cumple el _timeout_, incluso si el hilo llamado sigue ejecutándose en ese momento. En este caso, el hilo llamador continúa su ejecución en la instrucción siguiente a `join(long milisegundos)`, independientemente de si el hilo llamado ha terminado o no.

Por ejemplo, si desde el hilo principal de la aplicación se realiza la llamada `hilo2.join(3000)`, el hilo principal de la aplicación suspende su ejecución y espera a que finalice la ejecución de `hilo2` o hasta que hayan transcurrido 3000 milisegundos (3 segundos), lo que ocurra antes. Si `hilo2` termina en 2 segundos, el hilo principal se desbloquea a los 2 segundos. Si `hilo2` no ha terminado en 3 segundos, el hilo principal se desbloquea a los 3 segundos, incluso si `hilo2` sigue ejecutándose.

Si pasamos el valor 0 como tiempo máximo de espera, se esperará indefinidamente la finalización del hilo, lo que es equivalente a llamar a `join()` sin argumentos.

Ten en cuenta que el método `join(long milisegundos)` no retorna nada para saber si se ha cumplido o no el _timeout_. Para averiguarlo, podríamos llamar al método `isAlive()` del hilo secundario.

Java 19 trajo consigo una nueva versión de este método: `boolean join(Duration duration)`, que recibe un objeto `Duration` con el que se indica el tiempo máximo que se desea esperar a que el hilo haya finalizado su ejecución. La principal novedad de esta nueva versión es que retorna un valor booleano que indica si el hilo llamado terminó su ejecución antes de que se cumpliera el timeout o no. Este valor de retorno booleano permite al hilo llamador saber si la espera terminó porque el hilo llamado finalizó o porque se alcanzó el timeout, solucionando la limitación de la versión anterior de `join(long milisegundos)` que no proporcionaba esta información. Así, el método retorna `true` si el hilo llamado finalizó su ejecución antes de que transcurriera el tiempo especificado en duration (es decir, si la espera terminó por finalización del hilo), y retorna `false` si el hilo llamado no finalizó su ejecución antes de que transcurriera el tiempo especificado en `duration` (es decir, si la espera terminó por _timeout_).

Si le pasamos una duración negativa o 0 a `join(Duration duration)`, el método no parará la ejecución del hilo llamador ni esperará un tiempo determinado, sino que simplemente comprobará si el hilo llamado ya ha terminado su ejecución o no en ese momento, y retornará `true` si el hilo ya ha terminado, o `false` si el hilo sigue en ejecución. En este caso, el método join(Duration duration) se convierte en una forma no bloqueante de consultar si un hilo ha terminado o no.

Otra diferencia es que el método `boolean join(Duration duration)` lanza la excepción `IllegalThreadStateException` si el hilo sobre el que se invoca `join()` no se había iniciado (nunca se llamó a `start()` sobre él).

### 4. Interacción con el mecanismo de interrupción

Como ocurre con la mayoría de los métodos bloqueantes (que bloquean un hilo) en Java, el método `join()` también interactúa con el mecanismo de interrupción de hilos. Si un hilo es marcado para interrupción (con `thread.interrupt()`), y ese hilo intenta ejecutar `join()` sobre otro hilo, o si el hilo ya está bloqueado esperando a que finalice el hilo sobre el que ha hecho `join()` y se le marca para interrupción desde otro hilo, se lanzará inmediatamente la excepción `InterruptedException` en el hilo que llamó a `join()`, sin esperar a que finalice el hilo sobre el que ha hecho `join()`.

Es decir, si se interrumpe un hilo mientras está bloqueado en `join()`, la interrupción tiene prioridad sobre la espera de finalización, y el hilo se desbloquea inmediatamente y es notificado de la interrupción mediante la excepción `InterruptedException`.

Además, es importante recordar que, cuando se lanza la excepción `InterruptedException` en respuesta a una interrupción durante `join()`, la marca de interrupción del hilo se limpia (se establece a `false`). Esto significa que, si se quiere que la señal de interrupción se mantenga activa después de capturar la excepción `InterruptedException`, es necesario restaurar manualmente la marca de interrupción llamando de nuevo a `Thread.currentThread().interrupt()` dentro del bloque `catch`.

> [!tip] Vídeo
> [Vídeo explicativo](https://www.youtube.com/watch?v=juY6isBy-L4)

### 5. Proyecto Join

En este proyecto vamos a desarrollar un programa sencillo que ilustra el uso del método `join()` para esperar la finalización de múltiples hilos y sincronizar la ejecución del hilo principal con la de los hilos secundarios. Crearemos una aplicación que muestra por pantalla las tablas de multiplicar de los números del 1 al 10, utilizando un hilo diferente para cada tabla de multiplicar. El hilo principal lanzará todos los hilos de las tablas de multiplicar y, a continuación, utilizará el método join() para esperar a que todos los hilos de las tablas de multiplicar terminen su ejecución antes de mostrar un mensaje final indicando que la operación ha concluido.

**Proyecto Join** · [▶ Replit](https://repl.it/@PedroJoya/PR007-Join)

> [!warning] Código incompleto
> En Moodle el proyecto tiene las pestañas `Main`, `MultiplicationTable`, pero al copiarlo solo se guardó **`Main`**.

`Main.java`
```java
public class Main {

    private static final int LAST_NUMBER = 10;

    public static void main(String[] args) throws InterruptedException {
        Thread[] threads = new Thread[LAST_NUMBER + 1];
        for (int i = 1; i <= LAST_NUMBER; i++) {
            threads[i-1] = new Thread(new MultiplicationTable(i), "Table of " + i);
            threads[i-1].start();
        }
        for (int i = 1; i <= LAST_NUMBER; i++) {
            threads[i-1].join();
        }
        System.out.println("All multiplication tables printed");
    }

}
```

Si ejecutamos el programa veremos que hasta que no hayan terminado de ejecutarse todos los hilos secundarios el hilo principal no mostrará el mensaje de que todas las tablas se han imprimido.

---

### Esquema

| Concepto | Sintaxis | Comportamiento |
|---|---|---|
| Esperar a que termine | `hilo.join()` | Bloquea al llamador hasta que `hilo` acaba |
| Con límite | `hilo.join(ms)` | No dice si hubo _timeout_: usar `isAlive()` |
| Con `Duration` (Java 19) | `boolean ok = hilo.join(Duration)` | `true` si terminó a tiempo |
| Hilo sin iniciar | `join()` / `join(Duration)` | Retorna al momento / `IllegalThreadStateException` |
| `join(0)` | — | Espera indefinida (igual que `join()`) |
| Interrupción | interrumpir durante `join()` | `InterruptedException` y _flag_ a `false` |

### Relaciones

- [[03 - Gestión de hilos#3.5 Interrumpir un hilo]]: interrupción de métodos bloqueantes.
- [[03 - Gestión de hilos#3.6 Dormir un hilo]]: `sleep()`, el otro bloqueo con tiempo.
- [[03 - Gestión de hilos#3.3 La interfaz Runnable]]: base del proyecto Join.

### Para repasar

- [ ] ¿Qué hilo se bloquea al llamar a `hilo2.join()`?
- [ ] ¿Cómo sabes si `join(3000)` terminó por _timeout_?
- [ ] ¿Qué aporta `join(Duration)` frente a `join(long)`?
- [ ] ¿Qué ocurre al hacer `join()` sobre un hilo que no se ha iniciado?
- [ ] ¿Solo el hilo principal puede hacer `join()`?

## 3.8 Hilos daemon

### 1. Hilos daemon

> [!definition] Hilo demonio
> Realizan una determinada tarea y luego se echan a dormir durante un cierto tiempo, en un bucle

En Java, además de los hilos de usuario o hilos normales que hemos visto hasta ahora, existe un tipo especial de hilos llamados **hilos _daemon_ (o hilos demonio)**. Un _hilo daemon_ es un hilo que se ejecuta en segundo plano y que proporciona servicios de soporte a otros hilos de la aplicación (normalmente a los hilos de usuario o no demonio).

La característica fundamental de un hilo _daemon_ es que su existencia y ejecución no impiden que la JVM termine su ejecución cuando todos los hilos de usuario (no demonio) han finalizado. En otras palabras, la JVM considera que un programa Java ha terminado su ejecución cuando todos los hilos de usuario (no demonio) han finalizado, incluso si quedan hilos _daemon_ todavía en ejecución. En este caso, la JVM finaliza la ejecución del programa de forma forzosa, interrumpiendo y terminando todos los hilos _daemon_ que sigan ejecutándose, sin esperar a que terminen de forma natural.

![Daemon thread](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/242057/mod_resource/content/10/files/daemon_thread.png)
*Daemon thread*

Por lo tanto, podemos decir que los hilos _daemon_ son hilos "en segundo plano" que se ejecutan mientras haya hilos de usuario en ejecución que necesiten sus servicios, pero que no son esenciales para la continuidad de la aplicación en sí misma. Si no quedan hilos de usuario en ejecución, la aplicación se considera terminada, y los hilos daemon se detienen automáticamente.

En contraste, los hilos de usuario (los hilos que hemos estado utilizando hasta ahora y que _no son marcados como daemon_) son hilos "de primer plano" que sí mantienen la aplicación en ejecución. La JVM espera a que todos los hilos de usuario terminen su ejecución de forma natural antes de finalizar la aplicación. Si quedan hilos de usuario en ejecución, la aplicación no termina, incluso si no quedan hilos daemon en ejecución.

Por tanto, los hilos demonios se emplean principalmente como hilos proveedores de servicios a otros hilos del programa. Normalmente poseen un bucle infinito que les hace estar siempre en ejecución, en espera de que le llegue una petición de servicio, o realizando una determinada tarea cada cierto tiempo. Un ejemplo típico de este comportamiento es el recolector de basura (_garbage collector_) de Java.

### 2. Establecer un hilo como daemon

Para indicar que un determinado hilo debe comportarse como hilo _daemon_ debemos llamar al método `setDaemon(boolean on)` del objeto `Thread`. Recibe un argumento booleano que indica si el hilo debe ser marcado como _daemon_ (`true`) o como hilo de usuario (`false`). Por defecto, todos los hilos en Java son hilos de usuario (no demonio).

Es fundamental tener en cuenta que la llamada a `setDaemon(true)` debe realizarse siempre **antes de iniciar el hilo con `start()`**. Una vez que el hilo ha sido iniciado y está en ejecución, no se puede modificar su tipo _daemon_ (ya no se puede cambiar si es demonio o no). Si se intenta llamar al método setDaemon() después de que el hilo haya sido iniciado, se producirá la excepción `IllegalThreadStateException`.

**Establecer un hilo como demonio antes de iniciarlo**
```java
Thread thread = new Thread(miRunnable);
thread.setDaemon(true); // Hacerlo antes de start()
thread.start();
```

Para consultar si un hilo es un hilo daemon o no, podemos llamar al método `isDaemon()` del objeto `Thread`. Este método retorna un valor booleano que será `true` si el hilo es un hilo _daemon_, y `false` si es un hilo de usuario (no demonio). Este método se puede llamar en cualquier momento durante la vida del hilo, incluso después de que haya terminado su ejecución.

### 3. Usos principales de los hilos daemon

Los hilos demonio se emplean habitualmente para tareas como las siguientes:

- **Recolector de basura de Java** (_garbage collector_): El recolector de basura de Java es un hilo _daemon_ que se ejecuta en segundo plano y automáticamente para liberar la memoria no utilizada por los objetos que ya no son referenciados por la aplicación.
- **Hilos de monitorización o vigilancia** (_watchdog threads_): Hilos que monitorizan el estado de la aplicación, del sistema o de otros recursos, y realizan acciones automáticas en caso de detectar problemas o anomalías (por ejemplo, enviar alertas, registrar eventos, reiniciar componentes, etc.).
- **Hilos de cache o limpieza de recursos temporales**: Hilos que gestionan caches de datos o recursos temporales utilizados por la aplicación, y que periódicamente realizan tareas de limpieza o actualización de estas caches o recursos (por ejemplo, eliminar datos antiguos o no utilizados de la cache, cerrar conexiones inactivas, liberar ficheros temporales, etc.). Estos hilos de limpieza no son esenciales para la funcionalidad principal de la aplicación, sino que proporcionan un servicio de mantenimiento y optimización de recursos en segundo plano.
- **Hilos servidores de sockets en aplicaciones de red**: En algunas aplicaciones de red, se pueden utilizar hilos _daemon_ para gestionar conexiones de red entrantes o salientes en segundo plano.

---

### Esquema

| Concepto | Sintaxis | Comportamiento |
|---|---|---|
| Hilo daemon | `hilo.setDaemon(true)` **antes** de `start()` | No impide que la JVM termine |
| Después de `start()` | `setDaemon(...)` | `IllegalThreadStateException` |
| Consultar | `hilo.isDaemon()` | Se puede llamar siempre |
| Por defecto | — | Todos los hilos son de usuario |
| Usos | GC, _watchdog_, limpieza de cachés, servidores de sockets | Tareas de soporte en segundo plano |

### Relaciones

- [[03 - Gestión de hilos#4. ¿Cuándo finaliza un proceso con varios hilos?|3.2 → ¿Cuándo finaliza un proceso con varios hilos?]]
- [[03 - Gestión de hilos#3.6 Dormir un hilo]]: los daemon suelen trabajar y dormir en bucle.

### Para repasar

- [ ] ¿Qué diferencia hay entre un hilo daemon y uno de usuario?
- [ ] ¿Qué pasa con los hilos daemon cuando terminan todos los de usuario?
- [ ] ¿Cuándo hay que llamar a `setDaemon(true)`? ¿Qué pasa si no?
- [ ] Pon dos ejemplos de hilos daemon.

## 3.9 UncaughtExceptionHandler

### 1. UncaughtExceptionHandler

Como sabemos, en general en la JVM se pueden producir dos tipos de excepciones:

- **_Checked exceptions_** (excepciones comprobadas): Son aquellas que deben ser capturadas mediante `try-catch` o relanzadas incluyendo la cláusula `throws` en la declaración del método. Ejemplos de este tipo de excepciones son `IOException` o `ClassNotFoundException`.
- **_Unchecked exceptions_** (excepciones no comprobadas): Son aquellas que NO es necesario capturar o relanzar, como por ejemplo `NumberFormatException`.

En el contexto de la programación multihilo, la gestión de excepciones, especialmente de las _unchecked exceptions_, en los métodos `run()` de los hilos (o de los objetos `Runnable`) presenta algunas particularidades importantes. Como sabemos, **en el método `run()` de un hilo no podemos declarar que se lanzan _checked exceptions_ utilizando la cláusula `throws`, ya que el método `run()` está definido en la interfaz `Runnable` (o en la clase `Thread`) sin la cláusula `throws`**, y no podemos modificar la firma de un método al implementarlo o sobreescribirlo.

Esto significa que, **si se produce una _checked exception_ dentro del método `run()` de un hilo, no tenemos más remedio que capturarla dentro del propio método `run()` utilizando un bloque `try-catch`**. No podemos delegar la gestión de la _checked exception_ al hilo que creó o lanzó el hilo actual (por ejemplo, al hilo principal).

Por otro lado, **si se produce una _unchecked exception_ dentro del método `run()` de un hilo, el comportamiento por defecto de la JVM es simplemente imprimir el error en la consola (la traza de la excepción) y terminar la ejecución del hilo en el que se produjo la excepción**. En muchos casos, este comportamiento por defecto puede ser insuficiente o inadecuado, especialmente en aplicaciones multihilo complejas donde queremos controlar de forma más precisa y personalizada qué ocurre cuando se produce una _unchecked exception_ en un hilo, en lugar de simplemente dejar que el hilo termine de forma abrupta y se imprima un mensaje de error en la consola.

Por ejemplo, podríamos querer registrar el error en un fichero de log, enviar una alerta, intentar recuperar el hilo de alguna forma, o tomar otras acciones específicas para manejar la situación de error de forma más robusta y controlada, evitando la posible propagación de errores a otros hilos o a la aplicación en general.

**Para hacer frente a esta necesidad de personalizar el manejo de _unchecked exceptions_ en hilos, Java proporciona el mecanismo `Thread.UncaughtExceptionHandler`, que nos permite definir un manejador de excepciones no capturadas (_uncaught exception handler_) para un hilo**, y especificar qué debe hacer la JVM cuando se produce una _unchecked exception_ en ese hilo y no ha sido capturada dentro de su método `run()`.

**Definición de Thread.UncaughtExceptionHandler**
```java
@FunctionalInterface
public interface UncaughtExceptionHandler {
    void uncaughtException(Thread t, Throwable e);
}
```

### 2. Asignar un UncaughtExceptionHandler a un hilo

Así, crearemos un objeto manejador (_handler_) que implemente la interfaz `Thread.UncaughtExceptionHandler`, y se lo asignaremos al hilo mediante el método `setUncaughtExceptionHandler(handler)` de la clase `Thread`.

Si intentamos asignar un `UncaughtExceptionHandler` a un hilo después de que ya ha sido iniciado, la configuración no tendrá efecto para ese hilo en particular. Esto se debe a que el `UncaughtExceptionHandler` debe estar configurado antes de que el hilo comience su ejecución.

La interfaz `Thread.UncaughtExceptionHandler` define un único método abstracto llamado `uncaughtException(Thread t, Throwable e)`. La JVM llamará automáticamente al método `uncaughtException()` del objeto manejador asignado al hilo, en lugar de utilizar el manejador de excepciones por defecto. La JVM pasa al método `uncaughtException()` dos argumentos: el objeto `Thread` en el que se ha producido la excepción, y el objeto `Throwable` que representa la _unchecked exception_ no capturada que se ha producido.

Dentro de la implementación del método `uncaughtException(Thread t, Throwable e)` en nuestra clase manejadora, podemos escribir el código que queramos para manejar la situación de error de forma personalizada.

Cada hilo puede tener solo un manejador de excepciones no capturadas establecido mediante `Thread.setUncaughtExceptionHandler()`. Si se invoca este método repetidamente, el último manejador definido reemplazará al anterior.

### 3. Usos habituales de UncaughtExceptionHandler

Algunas acciones típicas que se pueden realizar dentro del método uncaughtException() son:

- Registrar la excepción en un fichero de log o en un sistema de monitorización, para su posterior análisis o depuración.
- Mostrar un mensaje de error más informativo en la consola o en la interfaz de usuario, en lugar del genérico.
- Enviar una alerta o notificación del error a un administrador o a otro sistema
- Intentar recuperar el hilo o la tarea si es posible), por ejemplo, reiniciar el hilo, reintentar la operación que falló, utilizar un valor por defecto, etc.
- Realizar acciones de limpieza o rollback para dejar el sistema en un estado consistente después del error, por ejemplo, liberar recursos, deshacer transacciones, restaurar el estado anterior, etc.
- Terminar la ejecución del hilo de forma controlada (si no es posible recuperarse del error), en lugar de dejar que la JVM termine el hilo de forma abrupta.
- Relanzar la excepción (o lanzar una excepción diferente) para que sea gestionada por otro nivel superior en la aplicación, si es necesario, aunque normalmente el objetivo de `UncaughtExceptionHandler` es manejar la excepción y evitar que se propague más.

![UncaughtExceptionHandler](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/242057/mod_resource/content/10/files/uncaughtexceptionhandler.png)
*UncaughtExceptionHandler*

### 4. Manejador por defecto para los hilos de la aplicación

La clase `Thread` proporciona también el **método estático `Thread.setDefaultUncaughtExceptionHandler(handler),` que permite establecer un objeto manejador que actuará como manejador de excepciones no capturadas por defecto para todos los hilos** de la aplicación.

Cuando se establece un manejador de excepciones por defecto utilizando Thread.setDefaultUncaughtExceptionHandler(handler), este manejador se aplicará a todos los hilos que se creen a partir de ese momento en la aplicación, siempre y cuando esos hilos no tengan ya asignado un manejador de excepciones individual (mediante `setUncaughtExceptionHandler(handler)`). Si un hilo tiene asignado un manejador individual, ese manejador individual tendrá prioridad sobre el manejador por defecto establecido con `Thread.setDefaultUncaughtExceptionHandler(handler)`.

El método `Thread.setDefaultUncaughtExceptionHandler(handler)` es especialmente útil cuando se quiere establecer una política de manejo de excepciones no capturadas común para toda la aplicación o para gran parte de ella, evitando tener que configurar un manejador individualmente para cada hilo. Basta con llamar a `Thread.setDefaultUncaughtExceptionHandler(handler)` una sola vez al inicio de la aplicación (por ejemplo, en el método `main()`) para establecer el manejador por defecto para todos los hilos que se creen a partir de ese punto.

### 5. Procedimiento de resolución de unchecked exception en un hilo

Así, en caso de producirse una _unchecked exception_ dentro del método `run()` de un hilo, la JVM sigue el siguiente procedimiento para buscar y llamar a un manejador de excepciones no capturadas (en este orden de prioridad):

1. **Manejador individual del hilo**: Primero, la JVM comprueba si el hilo en el que se produjo la excepción tiene asignado un manejador de excepciones individual mediante el método `setUncaughtExceptionHandler(handler)`. Si existe un manejador individual, la JVM llama al método `uncaughtException()` de ese manejador individual y termina el proceso de búsqueda. El manejador individual tiene la máxima prioridad.
2. **Manejador del grupo de hilos al que pertenece el hilo (ThreadGroup)**: Si el hilo no tiene asignado un manejador individual, la JVM comprueba si el grupo de hilos al que pertenece el hilo (objeto `ThreadGroup`) tiene establecido un manejador de excepciones por defecto para el grupo. (Los grupos de hilos y los manejadores de excepciones de grupo se verán en apartados posteriores, pero es importante saber que existen). Si existe un manejador de grupo, la JVM llama al método `uncaughtException()` de ese manejador de grupo y termina el proceso de búsqueda.
3. **Manejador por defecto establecido para la aplicación (manejador global)**: Si el hilo no tiene manejador individual y tampoco el grupo de hilos tiene manejador de grupo, la JVM comprueba si se ha establecido un manejador de excepciones por defecto para toda la aplicación mediante el método estático `Thread.setDefaultUncaughtExceptionHandler(handler)`. Si existe un manejador por defecto de la aplicación, la JVM llama al método `uncaughtException()` de ese manejador por defecto de la aplicación y termina el proceso de búsqueda.
4. **Manejador por defecto de la JVM (comportamiento por defecto de la JVM)**: Si ninguno de los manejadores anteriores existe (ni manejador individual del hilo, ni manejador de grupo, ni manejador por defecto de la aplicación), la JVM utiliza su manejador de excepciones por defecto. El comportamiento del manejador por defecto de la JVM es simplemente imprimir la traza de error de la excepción en la consola de error estándar (`System.err`) y terminar la ejecución del hilo en el que se produjo la excepción. Este es el último recurso de la JVM para gestionar las _unchecked exceptions_ no capturadas en hilos.

Este mecanismo de jerarquía de manejadores proporciona una gran flexibilidad para configurar el manejo de excepciones no capturadas en hilos a diferentes niveles de granularidad (individual, de grupo, global), permitiendo adaptar la gestión de errores a las necesidades específicas de cada hilo, grupo de hilos o de toda la aplicación.

### 6. Proyecto UncaughtExceptionHandler

En este proyecto vamos a desarrollar un programa sencillo que ilustra el uso de la interfaz `Thread.UncaughtExceptionHandler` para manejar de forma personalizada las excepciones no capturadas (unchecked exceptions) que se produzcan en un hilo Java. Crearemos un programa que intencionadamente produce una _unchecked exception_ dentro de un hilo, y utilizaremos un objeto que implementa `UncaughtExceptionHandler` para capturar y manejar esa excepción de forma personalizada, evitando que se utilice el manejador de excepciones por defecto de la JVM. Asociaremos este manejador de excepciones individualmente al hilo problemático utilizando el método `setUncaughtExceptionHandler(handler)` de la clase `Thread`.

**Proyecto UncaughtExceptionHandler** · [▶ Replit](https://repl.it/@PedroJoya/PR-UncaughtExceptionHandler)

> [!warning] Código incompleto
> En Moodle el proyecto tiene las pestañas `Main`, `ExceptionHandler`, `Task`, pero al copiarlo solo se guardó **`Main`**.

`Main.java`
```java
public class Main {

    public static void main(String[] args) {
        Thread thread = new Thread(new Task());
        thread.setUncaughtExceptionHandler(new ExceptionHandler());
        thread.start();
    }

}
```

Si ejecutamos el programa veremos que se captura la excepción y se muestran datos sobre ella

---

### Esquema

| Concepto | Sintaxis | Comportamiento |
|---|---|---|
| _Checked_ en `run()` | `try-catch` obligatorio | `run()` no puede declarar `throws` |
| _Unchecked_ sin capturar | — | Por defecto: traza en `System.err` y el hilo muere |
| Manejador del hilo | `hilo.setUncaughtExceptionHandler(h)` | Antes de `start()`; el último sustituye al anterior |
| Manejador global | `Thread.setDefaultUncaughtExceptionHandler(h)` | Para todos los hilos sin manejador propio |
| Interfaz | `void uncaughtException(Thread t, Throwable e)` | Interfaz funcional |
| Orden de búsqueda | hilo → `ThreadGroup` → global → JVM | Se usa el primero que exista |

### Relaciones

- [[03 - Gestión de hilos#4. Gestión de excepciones del grupo|3.10 → Gestión de excepciones del grupo]]: el paso 2 de la búsqueda.
- [[Programación basica/Tema 6/Excepciones#2. Try-catch|Excepciones → 2. Try-catch]]
- [[03 - Gestión de hilos#3.11 ThreadFactory]]: la fábrica puede asignar el manejador a todos sus hilos.

### Para repasar

- [ ] ¿Por qué una _checked exception_ hay que capturarla dentro de `run()`?
- [ ] ¿Qué hace la JVM por defecto con una _unchecked exception_ no capturada en un hilo?
- [ ] Diferencia entre `setUncaughtExceptionHandler` y `setDefaultUncaughtExceptionHandler`.
- [ ] Ordena los cuatro niveles de búsqueda del manejador.

## 3.10 ThreadGroup

### 1. Grupos de hilos

Una funcionalidad muy interesante y útil que nos ofrece Java para la programación multihilo es la posibilidad de agrupar hilos en grupos de hilos (_thread groups_). La agrupación de hilos permite organizar y gestionar conjuntos de hilos relacionados entre sí como si fueran una sola unidad lógica. Esto facilita la realización de operaciones globales sobre todos los hilos de un grupo de forma conjunta y eficiente, simplificando la gestión y el control de aplicaciones multihilo complejas.

Por ejemplo, si tenemos varios hilos que colaboran en la misma tarea o que pertenecen al mismo subsistema de la aplicación, podemos agruparlos bajo un mismo grupo de hilos. Una vez agrupados, podemos aplicar operaciones a todo el grupo de forma simultánea, como interrumpir todos los hilos del grupo de una sola vez, cambiar la prioridad de todos los hilos del grupo, monitorizar el estado general del grupo, o establecer un manejador de excepciones común para todos los hilos del grupo.

![ThreadGroup](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/242057/mod_resource/content/10/files/threadgroup.png)
*ThreadGroup*

### 2. Creación de un grupo de hilos

Java nos proporciona la clase `ThreadGroup` para trabajar con grupos de hilos. Un objeto `ThreadGroup` representa un grupo de hilos. Un objeto `ThreadGroup` puede contener tanto objetos `Thread` (hilos) como otros objetos `ThreadGroup` (subgrupos de hilos), permitiendo crear jerarquías de grupos de hilos con una estructura de árbol.

El grupo raíz de la jerarquía de grupos de hilos es el grupo "system", que se crea automáticamente al inicio de la JVM y que contiene todos los demás grupos de hilos. Cada hilo pertenece a un único grupo de hilos, y un grupo de hilos puede contener múltiples hilos y múltiples subgrupos.

Si queremos crear un nuevo hilo y agregarlo a un determinado grupo de hilos existente, simplemente tendremos que especificar el objeto `ThreadGroup` correspondiente al grupo como primer parámetro del constructor de `Thread`. La clase `Thread` proporciona constructores sobrecargados para este cometido, que permiten especificar el grupo de hilos al que pertenecerá el nuevo hilo en el momento de su creación. Las sintaxis posibles de estos constructores sobrecargados son:

- `Thread(ThreadGroup grupo, Runnable objeto)`: Crea un nuevo hilo que ejecutará el objeto Runnable objeto y que pertenecerá al grupo de hilos grupo. El hilo heredará el nombre por defecto del grupo de hilos.
- `Thread(ThreadGroup grupo, Runnable objeto, String nombreHilo)`: Crea un nuevo hilo que ejecutará el objeto Runnable objeto, que pertenecerá al grupo de hilos grupo, y que tendrá el nombre nombreHilo.

En ambas sintaxis, el primer parámetro es siempre el objeto `ThreadGroup` que representa el grupo de hilos al que se desea agregar el nuevo hilo.

Es importante tener en cuenta que la asignación de un hilo a un grupo de hilos se realiza en el momento de la creación del hilo utilizando estos constructores, y **una vez que el hilo ha sido creado, no se puede modificar el grupo de hilos al que pertenece**. Un hilo pertenece a un grupo de hilos durante toda su vida.

### 3. Métodos de un grupo de hilos

La clase `ThreadGroup` proporciona diversos métodos para realizar operaciones conjuntas sobre todos los hilos del grupo o para obtener información sobre el estado del grupo y sus hilos. Algunos de los métodos más importantes de `ThreadGroup` son:

- `interrupt()`: Este método marca para interrupción todos los hilos que pertenecen al grupo (y a todos sus subgrupos de forma recursiva). Cuando se llama a `grupoHilos.interrupt()`, se invoca el método `interrupt()` de cada uno de los hilos contenidos directamente en grupoHilos, y también se repite la operación de interrupción para todos los hilos contenidos en cualquier subgrupo de grupoHilos. Este método es muy útil para cancelar o terminar de forma coordinada un conjunto de tareas paralelas ejecutadas por los hilos de un grupo. Por ejemplo, si queremos detener una tarea compleja que se ha dividido en varios hilos, basta con interrumpir el grupo de hilos que ejecutan esas subtareas para cancelar toda la tarea de forma global.
- `activeCount()`: Este método retorna el número de hilos activos (en estado `RUNNABLE` o `BLOCKED`) que pertenecen al grupo de hilos (y a todos sus subgrupos de forma recursiva). Este método es útil para monitorizar el número de hilos en ejecución en un grupo en un momento dado, y determinar si el grupo todavía tiene hilos trabajando o si todos los hilos del grupo han terminado. Por ejemplo, se puede utilizar `activeCount()` para esperar a que todos los hilos de un grupo terminen su ejecución antes de continuar con otra tarea que dependa de los resultados de esos hilos.
- `list()`: Este método muestra por la salida estándar de error (System.err) información detallada sobre todos los hilos que pertenecen al grupo (y a todos sus subgrupos de forma recursiva). La información que se muestra para cada hilo incluye el nombre del hilo, su prioridad, y el grupo de hilos al que pertenece. Este método es útil para depurar y monitorizar el estado de los hilos de un grupo durante la ejecución de la aplicación, proporcionando una visión general de los hilos activos en el grupo y su configuración. La salida de list() se suele utilizar para propósitos de diagnóstico y depuración, no para obtener información programáticamente para la lógica de la aplicación.
- `enumerate(Thread[] lista)`: Este método copia en el array de `Thread` lista pasado como argumento una lista de todos los hilos activos (en estado `RUNNABLE` o `BLOCKED`) que pertenecen al grupo de hilos (y a todos sus subgrupos de forma recursiva). El método retorna el número de hilos que se han copiado en el array. Si el array pasado como argumento es demasiado pequeño para contener todos los hilos activos del grupo, solo se copiarán los hilos que quepan en el array, y el método seguirá retornando el número total de hilos activos (que puede ser mayor que el tamaño del array). Este método es útil para obtener una lista de los hilos activos de un grupo de forma programática, para poder iterar sobre ellos y realizar operaciones individuales sobre cada hilo (si es necesario).

### 4. Gestión de excepciones del grupo

Por otro lado, como mencionamos cuando hablamos de `UncaughtExceptionHandler`, la clase `ThreadGroup` también implementa la interfaz `Thread.UncaughtExceptionHandler`. Esto significa que un objeto `ThreadGroup` puede actuar como un manejador de excepciones no capturadas por defecto para todos los hilos que pertenecen a ese grupo. Si un hilo del grupo no tiene asignado un manejador de excepciones individual (mediante `setUncaughtExceptionHandler(handler)`), y se produce una _unchecked exception_ dentro de su método `run()`, la JVM buscará un manejador de excepciones para ese hilo siguiendo el procedimiento que vimos en el apartado anterior. Si la JVM llega al paso de comprobar el manejador del grupo de hilos al que pertenece el hilo, y el grupo de hilos tiene un manejador de excepciones definido (que es el propio objeto `ThreadGroup`), la JVM llamará al método `uncaughtException(Thread t, Throwable e)` del objeto `ThreadGroup` para que gestione la excepción no capturada. De esta manera podemos gestionar las excepciones a nivel de gurpo de hilos.

### 5. Usos habituales de los grupos de hilos

Algunas situaciones típicas donde es especialmente útil utilizar grupos de hilos son:

- **Aplicaciones con tareas paralelas relacionadas entre sí**: En aplicaciones que realizan tareas complejas que se pueden dividir en subtareas paralelas ejecutadas por múltiples hilos, agrupar los hilos que realizan las subtareas de la misma tarea principal en un grupo facilita la gestión y el control de la tarea principal en su conjunto. Por ejemplo, en un servidor web multihilo, se podrían agrupar los hilos que gestionan las peticiones de un mismo cliente en un grupo, para poder gestionar las peticiones de cada cliente como una unidad lógica.
- **Aplicaciones con subsistemas o componentes independientes que utilizan múltiples hilos**: En aplicaciones grandes y modulares, se pueden utilizar grupos de hilos para organizar los hilos que pertenecen a cada subsistema o componente de la aplicación. Esto permite aislar y gestionar los hilos de cada subsistema de forma independiente, mejorando la organización y la modularidad del código multihilo. Por ejemplo, en un sistema operativo, se podrían utilizar grupos de hilos para agrupar los hilos del planificador de procesos, del gestor de memoria, del sistema de archivos, etc., cada uno gestionando su propio conjunto de hilos de forma independiente.
- **Aplicaciones que necesitan cancelar o interrumpir conjuntamente varios hilos**: En situaciones donde es necesario cancelar o interrumpir la ejecución de un conjunto de hilos relacionados entre sí de forma simultánea, agrupar estos hilos en un grupo permite interrumpirlos a todos de una sola vez con una única llamada al método interrupt() del grupo. Esto simplifica la lógica de cancelación y terminación de tareas multihilo, evitando tener que iterar y llamar a `interrupt()` individualmente para cada hilo.

Por otro lado, como mencionamos cuando hablamos de `UncaughtExceptionHandler`, en caso se producirse una _uncaught exception_ dentro del método `run()` de un hilo, la JVM sigue el siguiente procedimiento trata de llamar al método `uncaughtException()` del objeto manejador establecido individualmente para dicho hilo. Pero si no se ha establecido en el hilo un manejador para ese tipo de excepciones, la JVM llamará al método `uncaughtException(Thread t, Throwable e)` del `ThreadGroup` grupo de hilos al que pertenezca el hilo. Por tanto si queremos manejar este tipo de excepciones a nivel de `ThreadGroup` simplemente tendremos que sobrescribir en el `TheadGroup` dicho método.

### 6. Proyecto ThreadGroup

Este ejemplo simula una aplicación que realiza una serie de tareas en segundo plano (por ejemplo, descargas, cálculos, etc.). Estas tareas se agrupan en un ThreadGroup. La aplicación permite al usuario cancelar todas las tareas en segundo plano de forma conjunta. Además, se implementa un manejador de excepciones no capturadas para registrar cualquier error que ocurra en los hilos del grupo.

**Proyecto ThreadGroup**

> [!warning] Código incompleto
> En Moodle el proyecto tiene las pestañas `Main`, `Tarea`, pero al copiarlo solo se guardó **`Main`**.

`Main.java`
```java
public class Main {
    public static void main(String[] args) {
        // Se crea un nuevo ThreadGroup para las tareas en segundo plano.
        ThreadGroup tareas = new ThreadGroup("Tareas en Segundo Plano");

        // Se define un manejador de excepciones no capturadas para el grupo.
        tareas.setUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() {
            @Override
            public void uncaughtException(Thread t, Throwable e) {
                System.err.printf("Hilo %s del grupo %s lanzó excepción no capturada: %s\n",
                        t.getName(), t.getThreadGroup().getName(), e.getMessage());
                // Aquí se podría añadir lógica adicional de manejo de errores, como
                // registrar el error en un log, notificar al usuario, etc.
            }
        });

        // Se simulan algunas tareas en segundo plano.
        for (int i = 0; i < 5; i++) {
            Tarea tarea = new Tarea("Tarea-" + i);
            Thread hiloTarea = new Thread(tareas, tarea, "Hilo-Tarea-" + i);
            hiloTarea.start();
        }

        System.out.println("Tareas en segundo plano iniciadas. Esperando 5 segundos...");
        try {
            TimeUnit.SECONDS.sleep(5); // Se simula un tiempo de ejecución de la aplicación.
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Simulación de la cancelación por parte del usuario.
        System.out.println("Simulando cancelación de tareas por el usuario...");
        tareas.interrupt(); // Se interrumpen todas las tareas en segundo plano.
        System.out.println("Programa principal finalizado.");
    }
}
```

---

### Esquema

| Concepto | Sintaxis | Comportamiento |
|---|---|---|
| Crear un grupo | `new ThreadGroup("nombre")` | Árbol de grupos; la raíz es `system` |
| Hilo en un grupo | `new Thread(grupo, runnable[, nombre])` | Solo al crearlo; no se puede cambiar |
| Interrumpir todos | `grupo.interrupt()` | Recursivo en los subgrupos |
| Contar activos | `grupo.activeCount()` | Estimación de hilos vivos |
| Listar | `grupo.list()` · `grupo.enumerate(array)` | Depuración / copia a un array |
| Excepciones | sobrescribir `uncaughtException()` del grupo | Manejador común del grupo |

### Relaciones

- [[03 - Gestión de hilos#3.9 UncaughtExceptionHandler]]: orden de búsqueda del manejador.
- [[03 - Gestión de hilos#3.5 Interrumpir un hilo]]: lo que hace `interrupt()` en cada hilo.
- [[03 - Gestión de hilos#3.11 ThreadFactory]]: asignar grupo desde la fábrica.

### Para repasar

- [ ] ¿Se puede cambiar el grupo de un hilo después de crearlo?
- [ ] ¿Qué hace `grupo.interrupt()`?
- [ ] ¿Para qué sirven `activeCount()`, `list()` y `enumerate()`?
- [ ] ¿Cómo se gestionan las excepciones no capturadas a nivel de grupo?

## 3.11 ThreadFactory

### 1. Fábrica de hilos

Uno de los patrones de diseño más clásicos y utilizados en el mundo de la programación orientada a objetos es el conocido como fábrica de objetos (_factory pattern_, en inglés). Un objeto fábrica tiene la misión principal de crear otros objetos de uno o varias clases. Cuando queremos instanciar un objeto de una de esas clases, en lugar de utilizar directamente el operador de instanciación new, utilizamos un método de la fábrica para obtener el objeto deseado. El patrón de fábrica encapsula el proceso de creación de objetos, ocultando la lógica de instanciación compleja o variable dentro de la fábrica, y proporcionando una interfaz más sencilla y uniforme para la creación de objetos desde el exterior.

Si utilizamos una fábrica de hilos, lo más recomendable y coherente es asegurarnos de que todos los hilos de nuestro programa son creados exclusivamente a través de dicha fábrica. En lugar de crear hilos directamente con el operador `new Thread(...)` en diferentes partes del código, utilizamos siempre la fábrica de hilos para obtener objetos `Thread`. De esta forma, garantizamos que todos los hilos de la aplicación se crean siguiendo la misma política de configuración y gestión definida en la fábrica. Esto mejora la consistencia, la mantenibilidad y la gestión global de los hilos de la aplicación, facilitando la aplicación de cambios o mejoras en la creación de hilos en un único punto (la fábrica), en lugar de tener que modificar la creación de hilos en múltiples lugares del código.

![ThreadFactory](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/242057/mod_resource/content/10/files/threadfactory.png)
*ThreadFactory*

Utilizar una fábrica de hilos de forma consistente para toda la aplicación es una buena práctica de programación multihilo que contribuye a la creación de aplicaciones más organizadas, flexibles y fáciles de mantener a largo plazo, y aporta varias ventajas importantes:

- **Centralización de la creación de hilos y desacoplamiento del código de creación de hilos del código que los utiliza**: Al utilizar una fábrica de hilos, la lógica de creación de hilos se encapsula en un único lugar (la fábrica), separándola del código que necesita utilizar hilos para ejecutar tareas. Esto mejora la organización y la modularidad del código multihilo, facilitando el mantenimiento y la reutilización del código de creación de hilos. El código que utiliza hilos no necesita conocer los detalles de cómo se crean los hilos, simplemente solicita la creación de un nuevo hilo a la fábrica y recibe el objeto Thread ya creado y configurado.
- **Flexibilidad para cambiar la clase de los hilos creados o la forma en la que se crean sin modificar el código cliente**: Si en el futuro necesitamos cambiar la forma en que se crean los hilos (por ejemplo, utilizar una subclase de Thread diferente, establecer propiedades específicas de los hilos, o utilizar un pool de hilos en lugar de crear hilos nuevos cada vez), solo tenemos que modificar la implementación de la fábrica de hilos. El código que utiliza la fábrica de hilos no se verá afectado por estos cambios, ya que seguirá utilizando la misma interfaz de la fábrica para crear hilos. Esto aumenta la flexibilidad y la adaptabilidad del código multihilo a posibles cambios en los requisitos o en la implementación.
- **Posibilidad de limitar el número de hilos creados o de gestionar recursos limitados asociados a la creación de hilos**: Una fábrica de hilos puede implementar lógica para controlar el número de hilos que se crean, evitando la creación excesiva de hilos que pueda sobrecargar el sistema o consumir recursos limitados de forma ineficiente. Por ejemplo, una fábrica de hilos podría limitar el número máximo de hilos concurrentes, reutilizar hilos existentes en lugar de crear hilos nuevos cada vez (implementando un pool de hilos básico), o asignar hilos a diferentes grupos de hilos según su tipo o función. Esto permite optimizar el uso de recursos y mejorar el rendimiento y la estabilidad de las aplicaciones multihilo.
- **Facilidad para generar datos estadísticos o registrar información sobre la creación de hilos**: Una fábrica de hilos puede registrar información sobre cada hilo que crea, como la hora de creación, el nombre del hilo, el grupo de hilos al que pertenece, o cualquier otra información relevante para el seguimiento y la monitorización de los hilos de la aplicación. Estos registros pueden ser útiles para depurar problemas, analizar el rendimiento de la aplicación multihilo, o generar estadísticas sobre el uso de hilos.

### 2. Creación de hilos mediante una fábrica de hilos

Java nos proporciona la interfaz `ThreadFactory` para implementar fábricas de hilos. La interfaz `ThreadFactory` define el contrato que deben cumplir todas las fábricas de hilos en Java, garantizando que todas las fábricas de hilos proporcionen un método estándar para crear nuevos hilos.

**Definición de ThreadFactory**
```java
package java.util.concurrent;

public interface ThreadFactory {
    Thread newThread(Runnable r);
}
```

La interfaz `ThreadFactory` define un único método abstracto llamado `newThread(Runnable r)`. Cualquier clase que quiera implementar una fábrica de hilos en Java debe implementar esta interfaz y proporcionar una implementación para el método `newThread(Runnable r)`. El método `newThread(Runnable r)` recibe como argumento el objeto `Runnable` que representa la tarea que se desea ejecutar en el nuevo hilo. La implementación de `newThread(Runnable r)` debe crear y retornar un nuevo objeto `Thread` que esté configurado para ejecutar la tarea `r`.

Cuando queramos crear un hilo a través de la factoría tan solo tendremos que llamar al método `newThread()` de esta, pasándole el objeto `Runnable` correspondiernte a la tarea que debe ejecutar el hilo. Por ejemplo:

**Creación de un hilo a través de un ThreadFactory**
```java
public class MyThreadFactory implements ThreadFactory {
    // ...
    @Override
    public Thread newThread(Runnable runnable) {
        Thread thread = new Thread(...);
        // ...
        return thread;
    }
}

public class Task implements Runnable {
    // ...
    @Override
    public void run() {
        // ...
    }
}

ThreadFactory factory = new MyThreadFactory();
Task task = new Task();
Thread thread = factory.newThread(task);
thread.start();
```

Es importante destacar que el método `newThread(Runnable r)` solo crea el objeto `Thread`, pero NO inicia la ejecución del hilo. La responsabilidad de iniciar el hilo recae en el código que utiliza la fábrica de hilos, no en la propia fábrica.

Dentro de la implementación del método `newThread(Runnable r)` en una clase que implementa `ThreadFactory`, se suelen realizar operaciones de configuración y personalización del hilo que se va a crear, antes de retornarlo. Algunas operaciones típicas que se pueden realizar dentro de `newThread(Runnable r)` son:

- **Crear una instancia de la clase `Thread` (o de una subclase de `Thread`)**: Utilizando el constructor adecuado de `Thread`, pasándole el objeto `Runnable` como argumento (y opcionalmente, un nombre para el hilo, un grupo de hilos, etc.).
- **Establecer el nombre del hilo**: Utilizando el método `setName()` del objeto `Thread`. Se puede generar un nombre descriptivo y único para cada hilo creado por la fábrica, facilitando la identificación y el seguimiento de los hilos en logs o herramientas de monitorización.
- **Establecer la prioridad del hilo**: Utilizando el método `setPriority()` del objeto Thread. Se puede asignar una prioridad específica a los hilos creados por la fábrica, según el tipo de tarea que van a ejecutar o la importancia relativa de esos hilos en la aplicación.
- **Asignar el hilo a un grupo de hilos específico**: Utilizando el constructor de `Thread` que permite especificar el `ThreadGroup`. Se pueden agrupar los hilos creados por la fábrica en un grupo de hilos lógico, facilitando la gestión y el control de conjuntos de hilos relacionados.
- **Establecer un manejador de excepciones no capturadas personalizado para el hilo**: Utilizando el método `setUncaughtExceptionHandler()` del objeto `Thread`. Se puede asignar un `UncaughtExceptionHandler` específico a los hilos creados por la fábrica, personalizando el manejo de errores no capturados en esos hilos y estableciendo una política de gestión de errores coherente para todos los hilos creados por la fábrica.
- **Registrar la creación del hilo en un log o sistema de monitorización**: Se puede registrar información sobre la creación de cada hilo, como la hora de creación, el nombre del hilo, la fábrica que lo creó, etc., para propósitos de seguimiento, depuración o análisis de rendimiento.
- **Realizar cualquier otra configuración o inicialización específica del hilo antes de retornarlo**: En general, dentro del método `newThread(Runnable r)` se puede incluir cualquier código necesario para preparar y configurar el hilo antes de que sea utilizado por el código cliente.

### 3. Proyecto ThreadFactory

En el siguiente ejemplo vamos a crear una fábrica de hilos personalizada que ilustra el uso de la interfaz `ThreadFactory` para implementar una lógica de creación de hilos específica. Desarrollaremos una fábrica de hilos que construye los hilos con un nombre base personalizado y que mantiene un registro de la creación de cada hilo, almacenando información como la hora de creación y el nombre del hilo. Al finalizar la ejecución de todos los hilos creados por la fábrica, se mostrará el registro de creación de hilos generado por la fábrica.

**Proyecto ThreadFactory** · [▶ Replit](https://repl.it/@PedroJoya/PR-ThreadFactory)

> [!warning] Código incompleto
> En Moodle el proyecto tiene las pestañas `Main`, `Task`, `MyThreadFactory`, pero al copiarlo solo se guardó **`Main`**.

`Main.java`
```java
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;

public class Main {

    public static void main(String[] args) {
        final MyThreadFactory threadFactory = new MyThreadFactory("MyThreadFactory");
        ArrayList<Thread> threads = new ArrayList<>();
        for (int i = 0; i < 3; i++) {
            Thread thread = threadFactory.newThread(new Task());
            threads.add(thread);
            thread.start();
            try {
                TimeUnit.SECONDS.sleep(1);
            } catch (InterruptedException exception) {
                return;
            }
        }
        for (Thread thread : threads) {
            try {
                thread.join();
            } catch (InterruptedException exception) {
                return;
            }
        }
        System.out.printf("\n\nMyThreadFactory Log\n\n%s", threadFactory.getLog());
    }

}
```

Si ejecutamos el programa veremos que los hilos se crean usando la factoría y que se guarda un registro con la hora de creación de los hilos.

---

### Esquema

| Concepto | Sintaxis | Comportamiento |
|---|---|---|
| Interfaz | `java.util.concurrent.ThreadFactory` | Un método: `Thread newThread(Runnable r)` |
| Crear un hilo | `factory.newThread(task)` | Crea y configura el hilo, **no** lo inicia |
| Configuración típica | nombre, prioridad, grupo, manejador, log | Política común en un solo sitio |
| Buena práctica | crear **todos** los hilos con la fábrica | Coherencia y mantenimiento |

### Relaciones

- [[03 - Gestión de hilos#3.9 UncaughtExceptionHandler]] y [[03 - Gestión de hilos#3.10 ThreadGroup]]: lo que suele configurar la fábrica.
- [[03 - Gestión de hilos#3.4 Prioridad de los hilos]]: prioridad asignada por la fábrica.

### Para repasar

- [ ] ¿Qué es el patrón fábrica y qué ventajas tiene para los hilos?
- [ ] ¿Qué método define `ThreadFactory`?
- [ ] ¿Inicia el hilo `newThread()`?
- [ ] Cita cuatro cosas que se suelen configurar dentro de `newThread()`.

## 3.12 ThreadLocal

### 1. Objetos Runnable compartidos

En todos los ejemplos anteriores de este tema, cada hilo que lanzamos recibe su propio objeto de una clase que implementa `Runnable` para representar la tarea a ejecutar. En todos esos casos, los objetos `Runnable` que representan una tarea NO son reutilizados en varios hilos, sino que cada hilo tiene su propia instancia de `Runnable`. Esta aproximación es adecuada y sencilla para muchos escenarios de programación multihilo, pero no siempre es la más eficiente o práctica en todas las situaciones.

Existen situaciones en las que compartir un mismo objeto `Runnable` entre múltiples hilos puede ser más conveniente o incluso necesario. Por ejemplo, en escenarios donde:

- La tarea a ejecutar es costosa de crear o inicializar, y recrearla para cada hilo sería ineficiente: Si el objeto `Runnable` requiere mucho tiempo o recursos para su creación o inicialización (por ejemplo, si establece conexiones a bases de datos, carga ficheros grandes en memoria, o realiza cálculos complejos en su constructor), reutilizar el mismo objeto `Runnable` entre varios hilos evita la sobrecarga de crear y destruir instancias de `Runnable` innecesariamente. En estos casos, compartir un único objeto `Runnable` puede ser más eficiente en términos de rendimiento y consumo de recursos.
- Se está utilizando un framework o biblioteca que requiere que las tareas sean objetos reutilizables y compartidos entre hilos: Algunos frameworks de concurrencia o bibliotecas multihilo (como servidores de aplicaciones, frameworks web multihilo, o pools de hilos avanzados) diseñados para reutilizar objetos de tarea entre hilos para optimizar el rendimiento y la gestión de recursos. En estos entornos, es obligatorio o altamente recomendable compartir objetos `Runnable` entre hilos.
- La mayor parte de los datos que utiliza la tarea son compartidos por todos los hilos, y solo una pequeña parte de la información es específica para cada hilo: En situaciones donde la lógica principal de la tarea es común a todos los hilos, y solo algunos datos o parámetros varían entre hilos, compartir un objeto `Runnable` evita la duplicación innecesaria de código y facilita el mantenimiento y la evolución de la tarea. En lugar de tener múltiples versiones de la misma tarea con pequeñas variaciones para cada hilo, se tiene una única tarea compartida que se adapta a cada hilo.

Sin embargo, compartir un mismo objeto `Runnable` entre distintos hilos presenta un gran inconveniente inicial: por defecto, los hilos compartirán los mismos atributos del objeto `Runnable`. Esto significa que si un hilo modifica un atributo del objeto `Runnable` que debería ser específico para ese hilo, esa modificación afectará a todos los demás hilos que comparten el mismo objeto `Runnable`, ya que todos acceden a la misma instancia del atributo compartido.

Además, las operaciones de actualización de atributos compartidos podrían no ser seguras para ejecutarse concurrentemente desde distintos hilos, pudiendo provocar condiciones de carrera, inconsistencia de datos, o comportamiento indeterminado en la aplicación multihilo. Entonces, la pregunta clave es: ¿cómo podemos compartir un mismo `Runnable` entre distintos hilos, pero garantizando que la gestión y actualización de los atributos que deben ser específicos para cada hilo sea segura y aislada, sin que las modificaciones de un hilo afecten a los demás hilos que comparten la misma tarea?

### 2. ThreadLocal

Para resolver este problema fundamental de compartir tareas entre hilos manteniendo el estado específico de cada hilo de forma aislada y segura, la API de concurrencia de Java proporciona el mecanismo conocido como variables thread-local (locales al hilo), a través de la clase `ThreadLocal<T>`.

Cuando dentro de un `Runnable` creamos una variable del tipo `ThreadLocal<T>`, lo que estamos haciendo en realidad es definir una variable que tendrá un valor diferente para cada hilo que esté ejecutando ese `Runnable`. Para cada hilo que ejecute el `Runnable` correspondiente, se creará automáticamente su propia copia independiente de la variable de tipo `T` contenida en el `ThreadLocal`.

De esta manera, cuando un hilo modifica el valor de la variable `ThreadLocal`, solo se modifica su propia copia local del valor, sin que ningún otro hilo que comparta el mismo objeto `Runnable` se vea afectado por esa modificación.

![ThreadLocal](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/242057/mod_resource/content/10/files/threadlocal.png)
*ThreadLocal*

Es como si cada hilo tuviera su propia versión privada de la variable `ThreadLocal`, aunque todos los hilos estén ejecutando el mismo código del `Runnable`. Podemos pensar en una variable `ThreadLocal` como una variable local a un hilo, similar a una variable local dentro de un método, pero con un alcance más amplio: la variable `ThreadLocal` es local a todo el hilo, y puede ser accedida y modificada desde cualquier parte del código que se ejecute dentro de ese hilo, manteniendo su valor independiente del valor que tenga la misma variable `ThreadLocal` en otros hilos.

La clase `ThreadLocal<T>` no almacena un único valor compartido por todos los hilos, sino que mantiene un mapa interno que asocia cada hilo que utiliza la variable `ThreadLocal` con su propia copia del valor de tipo `T`. Este mecanismo interno de almacenamiento garantiza el aislamiento y la seguridad de los valores `ThreadLocal` entre hilos, permitiendo compartir objetos `Runnable` entre hilos sin problemas de concurrencia al acceder a variables que deben ser específicas de cada hilo.

Así para crear un objeto `ThreadLocal` dentro de un `Runnable` haríamos:

**Creación y uso de ThreadLocal**
```java
// Dentro de un Runnable...
ThreadLocal<Integer> threadLocalValue = new ThreadLocal<>();
```

### 3. Métodos de ThreadLocal

La clase `ThreadLocal<T>` proporciona una serie de métodos fundamentales para trabajar con el valor local al hilo asociado a la variable `ThreadLocal`. Estos métodos permiten obtener, establecer, inicializar y eliminar el valor `ThreadLocal` específico para el hilo actual. Los métodos principales de `ThreadLocal<T>` son:

- `T get()`: Este método permite obtener el valor de la variable `ThreadLocal` asociado al hilo. Si el hilo todavía no tiene un valor asociado a la variable `ThreadLocal` (por ejemplo, la primera vez que el hilo llama a get() para esta variable), el método `get()` internamente llamará al método `initialValue()` (que veremos a continuación) para obtener el valor inicial de la variable para este hilo, y asociará ese valor inicial al hilo en el mapa interno de `ThreadLocal`. Posteriormente, cada vez que el mismo hilo vuelva a llamar a `get()` para la misma variable `ThreadLocal`, el método `get()` retornará el valor específico que se ha asociado a ese hilo en el mapa interno de ThreadLocal.
- `void set(T valor)`: Este método permite establecer o modificar el valor de la variable `ThreadLocal` asociado al hilo en el que se ejecuta.
- `protected T initialValue()`: Este método NO se llama directamente desde el código del usuario. Es un método protegido que se sobrescribe en una subclase anónima de `ThreadLocal<T>` (o en una subclase con nombre) para definir el valor inicial que se asignará a la variable `ThreadLocal` para un hilo la primera vez que ese hilo llame al método `get()` para esa variable, si el hilo todavía no tiene un valor asociado a ella. La implementación por defecto de `initialValue()` en la clase `ThreadLocal` retorna `null`.

**Uso de initialValue()**
```java
// Dentro de un Runnable...
ThreadLocal<Integer> threadLocalCounter = new ThreadLocal<Integer>() {
    @Override
    protected Integer initialValue() {
        return 0; // Valor inicial
    }
};
// ThreadLocal no inicializado para el hilo. Se llama internamente a initialValue()
Integer contadorInicial = threadLocalCounter.get();
```

- `void remove()`: Este método permite eliminar el valor de la variable `ThreadLocal` asociado al hilo en el que se ejecuta la llamada. Después de llamar a `remove()`, el hilo ya no tendrá un valor asociado a la variable `ThreadLocal` en el mapa interno de ThreadLocal. Si posteriormente el mismo hilo vuelve a llamar a `get()` para la misma variable `ThreadLocal`, se volverá a llamar internamente al método `initialValue()` (si está sobrescrito) para obtener un nuevo valor inicial para el hilo y asociarlo a la variable `ThreadLocal`. El método `remove()` es útil en situaciones donde se necesita liberar la memoria ocupada por el valor `ThreadLocal` asociado a un hilo cuando ese valor ya no es necesario (por ejemplo, al finalizar una tarea o al reutilizar hilos en un pool de hilos).

También podemos crear una instancia de `ThreadLocal` utilizando el método estático `withInitial()`, que fue introducido en Java 8. El método `ThreadLocal.withInitial()` recibe como argumento un objeto `Supplier<T>`, que es una interfaz funcional que representa una función que no recibe argumentos y retorna un valor de tipo `T`. Cuando se utiliza `ThreadLocal.withInitial(supplier)` para crear una variable `ThreadLocal`, la implementación de `initialValue()` se genera automáticamente a partir del `Supplier<T>` proporcionado. La primera vez que un hilo llama a `get()` para la variable `ThreadLocal` creada con `withInitial(supplier)`, se ejecutará el método `get()` del `Supplier<T>` para obtener el valor inicial, y ese valor inicial se asociará al hilo en el mapa interno de `ThreadLocal`.

El uso de `ThreadLocal.withInitial(supplier)` es una forma más concisa y legible de definir el valor inicial de una variable `ThreadLocal`, especialmente cuando el valor inicial se puede calcular o generar de forma sencilla mediante una expresión lambda o una referencia a método.

Veamos un ejemplo:

**Creación de ThreadLocal con un supplier**
```java
import java.util.Random;

// Dentro de un Runnable...
ThreadLocal<Integer> threadLocalRandomNumber = ThreadLocal.withInitial(() -> {
    Random random = new Random();
    return random.nextInt(100);
});
// Como no tiene valor, el valor inicial se obtiene a través del supplier.
Integer numeroAleatorioInicial = threadLocalRandomNumber.get();
```

### 4. ThreadLocal en objetos que no implementan Runnable

La variable `ThreadLocal<T>` no tiene por qué ser definida directamente en el `Runnable`. Podemos utilizar `ThreadLocal` en cualquier clase que sea utilizada por múltiples hilos, para gestionar variables que deben ser específicas para cada hilo en el contexto de esa clase.

Veamos un ejemplo práctico en el que creamos un servicio de log (`LogService`) que se encarga de registrar información de nuestras aplicaciones en tiempo de ejecución. Este servicio utiliza un objeto de la clase `Logger` (de la API de logging de Java) para escribir los registros en un archivo o en la consola. Sin embargo, la clase `Logger` no es segura para su uso en múltiples hilos (no es thread-safe). Si varios hilos intentan acceder al mismo objeto `Logger` simultáneamente para registrar mensajes, podrían producirse problemas de concurrencia, como mensajes entremezclados, registros incompletos, o incluso excepciones.

Para evitar estos problemas de concurrencia al utilizar `Logger` en un entorno multihilo, podemos utilizar `ThreadLocal<Logger>` para crear una instancia de `Logger` independiente para cada hilo que esté utilizando el servicio de log. De esta manera, cada hilo tendrá su propia instancia de `Logger` local al hilo, y no habrá conflictos de concurrencia al registrar mensajes, ya que cada hilo accederá a su propia instancia de `Logger` de forma aislada.

**Uso de ThreadLocal en una clase servicio**
```java
import java.util.logging.Level;
import java.util.logging.Logger;

public class LogService {

    // Se crea una variable ThreadLocal de tipo Logger, que almacenará una instancia de Logger diferente para cada hilo.
    private static ThreadLocal<Logger> loggerThreadLocal = new ThreadLocal<Logger>() {

        // Se sobrescribe el método initialValue() para que se ejecute
        // la primera vez que un hilo llame a loggerThreadLocal.get().
        @Override
        protected Logger initialValue() {
            // El nombre del Logger se personaliza para cada hilo,
            // incluyendo el ID del hilo en el nombre.
            return Logger.getLogger("log-" + Thread.currentThread().getId());
        }
    };

    // Método para registrar un mensaje de log
    // thread-safe gracias a ThreadLocal<Logger>).
    public void log(String message) {

        Logger logger = loggerThreadLocal.get();
        // Se utiliza la instancia de Logger específica del hilo actual para registrar el mensaje.
        logger.log(Level.INFO, message);
    }
}

public class Task implements Runnable {

    private LogService logService;
    private String taskName;

    public LoggingTask(LogService logService, String taskName) {
        this.logService = logService;
        this.taskName = taskName;
    }

    @Override
    public void run() {
        String threadName = Thread.currentThread().getName();
        logService.log(String.format("Hilo %s: Tarea '%s' comenzando.", threadName, taskName));
        // Simula la ejecución de la tarea.
        try {
            Thread.sleep(2000); // Simula un trabajo de 2 segundos.
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            logService.log(String.format("Hilo %s: Tarea '%s' interrumpida.", threadName, taskName));
            return;
        }
        logService.log(String.format("Hilo %s: Tarea '%s' finalizada.", threadName, taskName));
    }
}

public class Main {

    public static void main(String[] args) throws InterruptedException {
        LogService logService = new LogService();
        LoggingTask loggingTask = new LoggingTask(logService, "Tarea-Compartida");
        ArrayList<Thread> threads = new ArrayList<>();
        System.out.println("Iniciando tareas de logging con Runnable compartido");
        // Se lanzan 5 hilos, todos con el mismo Runnable.
        for (int i = 0; i < 5; i++) {

            Thread thread = new Thread(loggingTask);
            threads.add(thread); // Se añade el hilo a la lista.
            thread.start(); // Se inicia el hilo directamente.
        }
        for (Thread thread : threads) {
            thread.join();
        }
        System.out.println("Tareas de logging finalizadas (sin ExecutorService).");
    }
}
```

> [!note] Erratas del ejemplo original
> La clase de la tarea se declara como `Task`, pero su constructor y `Main` la llaman `LoggingTask`, y a `Main` le falta `import java.util.ArrayList;`. Para que compile hay que llamar a la clase `LoggingTask` y añadir el import. Además, `getId()` está obsoleto desde Java 19: hoy se usaría `threadId()` (ver [[03 - Gestión de hilos#5. Atributos de la clase Thread|3.2 → Atributos de la clase Thread]]).

### 5. Tiempo de vida de los valores ThreadLocal

Debemos tener en cuenta un aspecto importante sobre las variables `ThreadLocal`: los valores `ThreadLocal` se mantienen asociados a un hilo mientras el hilo esté vivo y se mantenga una referencia al `ThreadLocal`. Esto significa que mientras un hilo siga existiendo en la aplicación, y mientras haya alguna referencia a la variable `ThreadLocal` accesible desde el hilo, el valor `ThreadLocal` específico para ese hilo se mantendrá en memoria.

Cuando el hilo termina su ejecución y desaparece, todas las copias locales de los `ThreadLocal` asociadas a ese hilo son automáticamente liberadas por el recolector de basura de Java.

Sin embargo, el hecho de que el valor de los `ThreadLocal` se mantenga mientras el hilo esté vivo puede resultar problemático en ciertos escenarios, especialmente cuando se reutilizan hilos para distintas tareas, como en el caso de los pools de hilos (thread pools), que estudiaremos más adelante.

En los pools de hilos, los hilos se crean una vez y se reutilizan para ejecutar múltiples tareas diferentes a lo largo del tiempo. Si no se gestionan adecuadamente los valores `ThreadLocal` en un entorno de pool de hilos, podría ocurrir que el valor `ThreadLocal` establecido por una tarea anterior se mantenga asociado al hilo cuando se le asigna una nueva tarea, provocando comportamiento inesperado o errores en la nueva tarea si asume que el `ThreadLocal` tiene un valor inicial por defecto, o si utiliza un valor `ThreadLocal` obsoleto de la tarea anterior.

En estos casos de reutilización de hilos, puede ser interesante o incluso necesario "limpiar" el valor de una variable `ThreadLocal` después de concluir la tarea para la que es necesaria, para evitar que el valor `ThreadLocal` persista indefinidamente y afecte a tareas posteriores ejecutadas por el mismo hilo. Para ello usaremos en la tarea el método `remove()` del `ThreadLocal`.

### 6. Casos de uso de ThreadLocal

El uso de ThreadLocal resulta especialmente útil en las siguientes situaciones comunes en la programación multihilo:

- Almacenar información de contexto específica de cada hilo: Este es el uso más frecuente y típico de `ThreadLocal`. Cuando queremos asociar información de contexto que es relevante para una tarea específica que se está ejecutando en un hilo, y que debe ser accesible desde diferentes partes del código dentro de ese hilo, pero no debe ser compartida ni visible para otros hilos, `ThreadLocal` es la solución ideal. Ejemplos de información de contexto que se puede almacenar en `ThreadLocal`:

    - **Información de sesión de usuario en aplicaciones web multihilo**: En un servidor web multihilo que procesa peticiones de múltiples usuarios concurrentemente, cada hilo podría necesitar acceder a la información de la sesión del usuario que ha realizado la petición (por ejemplo, identificador de sesión, datos de perfil del usuario, permisos, carrito de compra, etc.). Utilizando `ThreadLocal`, se puede almacenar la información de sesión específica de cada usuario en una variable `ThreadLocal`, de manera que cada hilo que procesa una petición tenga acceso únicamente a la información de sesión del usuario correspondiente a esa petición, sin interferir con las sesiones de otros usuarios procesadas por otros hilos.
    - **Información de transacción en sistemas transaccionales multihilo**: En un sistema transaccional (por ejemplo, un servidor de bases de datos o un sistema de procesamiento de pagos), cada hilo podría estar ejecutando una transacción diferente. Cada transacción podría tener asociada información de contexto específica, como el identificador de la transacción, el estado actual de la transacción, o recursos específicos asignados a la transacción. Utilizando `ThreadLocal`, se puede almacenar la información de contexto de cada transacción en una variable `ThreadLocal`, de manera que cada hilo que ejecuta una transacción tenga acceso únicamente a la información de contexto de esa transacción específica, garantizando el aislamiento y la consistencia de las transacciones concurrentes.
    - **Idioma de usuario o zona horaria en aplicaciones internacionales multihilo**: En aplicaciones que soportan múltiples idiomas o zonas horarias, cada hilo podría estar procesando una tarea para un usuario con una preferencia de idioma o zona horaria diferente. Utilizando `ThreadLocal`, se puede almacenar el idioma de usuario o la zona horaria específica de cada hilo en una variable `ThreadLocal`, de manera que el código que se ejecuta en ese hilo pueda acceder fácilmente a la configuración localizada correcta para el usuario correspondiente a ese hilo, sin tener que pasar explícitamente el idioma o la zona horaria como argumento a cada método o función.
- **Compartir información global de forma segura y sin conflictos en entornos multihilo**: En ocasiones, necesitamos almacenar información que es conceptualmente global para toda la aplicación multihilo, pero que debe ser modificada únicamente por el hilo que la creó o inicializó, y debe ser accesible de forma segura y sin conflictos desde todos los demás hilos. `ThreadLocal` puede ser utilizado para implementar este patrón de información global thread-safe. Ejemplos de información global que se puede compartir de forma segura con `ThreadLocal`:

    - **Generador de números aleatorios thread-safe**: Como veremos con `ThreadLocalRandom`, se puede utilizar `ThreadLocal` para crear un generador de números aleatorios independiente para cada hilo, evitando problemas de concurrencia al utilizar generadores de números aleatorios que no son thread-safe como `java.util.Random` en entornos multihilo. Cada hilo tendrá su propia instancia de generador de números aleatorios local al hilo, pero conceptualmente se está compartiendo la funcionalidad de generación de números aleatorios de forma global en la aplicación.
    - **Caché de datos compartido pero local a cada hilo**: Se podría implementar una caché de datos compartida conceptualmente por toda la aplicación multihilo, pero utilizando `ThreadLocal` para que cada hilo tenga su propia copia local de la caché. De esta forma, cada hilo puede acceder a la caché de forma rápida y local, sin tener que competir por el acceso a una caché global compartida por todos los hilos. Esto puede mejorar el rendimiento y la escalabilidad de la aplicación en escenarios donde el acceso a la caché es frecuente y crítico. Sin embargo, es importante tener en cuenta que cada hilo tendrá su propia copia de la caché, por lo que la coherencia de los datos en la caché entre hilos no estará garantizada de forma automática, y se deberá implementar mecanismos de sincronización o invalidación de caché adicionales si se requiere coherencia entre hilos.
- **Asegurar la seguridad en entornos multihilo cuando se utilizan variables que no son thread-safe**: En algunos casos, podemos estar obligados a utilizar clases o variables que no han sido diseñadas para ser seguras en entornos multihilo (no son thread-safe), ya sea porque son bibliotecas legacy o porque no existe una alternativa thread-safe disponible. En estas situaciones, `ThreadLocal` puede proporcionar una solución para evitar problemas de concurrencia al aislar el acceso a esas variables no thread-safe a cada hilo. Al envolver una variable no thread-safe en un `ThreadLocal`, cada hilo tendrá su propia copia local de la variable, evitando que múltiples hilos accedan simultáneamente a la misma instancia no thread-safe y provocar problemas de concurrencia.

`ThreadLocal` se usa sobre todo en frameworks y bibliotecas de concurrencia para almacenar un determinado contexto asociándolo a cada hilo de forma automática y transparente para el usuario del framework. De esta manera se reduce la necesidad de pasar explícitamente dicho contexto como argumento a cada método o función que lo necesita, ya que el código puede acceder al contexto directamente a través del `ThreadLocal`.

Sin embargo, el uso de `ThreadLocal` tiene el inconveniente de que acopla el código que lo usa al framework o a la implementación específica que utiliza `ThreadLocal`. El código que depende de un `ThreadLocal` se vuelve menos reutilizable y más difícil de testear fuera del contexto del framework que lo utiliza. Por tanto, no debemos abusar del uso de `ThreadLocal`. Al igual que no debemos abusar del uso de variables globales en la programación en general, tampoco debemos abusar del uso de variables thread-local en la programación multihilo.

El uso de `ThreadLocal` debe estar justificado por una necesidad real de gestionar información específica de cada hilo de forma aislada y segura, y debe ser utilizado con moderación y criterio, evitando su uso excesivo o innecesario que pueda complicar el código y reducir su reusabilidad y testabilidad. En muchos casos, es preferible pasar la información de contexto explícitamente como argumento a las funciones o métodos que la necesitan, en lugar de ocultarla implícitamente en un `ThreadLocal`, siempre que esto no complique excesivamente la firma de las funciones o la legibilidad del código.

El equilibrio entre la comodidad de acceso implícito al contexto que proporciona `ThreadLocal` y el acoplamiento y la potencial complejidad que puede introducir en el código debe ser evaluado cuidadosamente en cada caso particular.

### 7. InheritableThreadLocal

La API de concurrencia de Java también incluye la clase `InheritableThreadLocal<T>`, que extiende de `ThreadLocal<T>` para proporcionar una funcionalidad adicional: la herencia de variables thread-local entre hilos padre e hijo.

`InheritableThreadLocal<T>` permite crear variables thread-local que pueden ser heredadas automáticamente por un hilo "hijo" cuando es lanzado o creado desde un hilo "padre". Esta funcionalidad puede ser muy útil en situaciones donde se necesita que un hilo "hijo" tenga acceso a cierta información específica del hilo "padre" que lo lanzó, sin tener que pasar explícitamente esa información como argumento al hilo "hijo".

Por ejemplo, en escenarios donde se propaga un contexto de ejecución a través de una cadena de llamadas asíncronas entre hilos, o donde se necesita que los hilos "hijos" hereden cierta configuración o estado del hilo "padre".

Para utilizar la funcionalidad de herencia de `ThreadLocal`, basta con que en el hilo "padre" definamos la variable como `InheritableThreadLocal<T>` en lugar de como `ThreadLocal<T>`. El resto de la API de `InheritableThreadLocal<T>` es idéntica a la de `ThreadLocal<T>` (métodos `get()`, `set()`, `initialValue()`, `remove()`).

Cuando un hilo "padre" crea y lanza un nuevo hilo "hijo" a partir de sí mismo (por ejemplo, utilizando `new Thread(runnable).start()` dentro del hilo "padre"), el hilo "hijo" heredará automáticamente el valor de todas las variables `InheritableThreadLocal` que tenga definidas el hilo "padre" en el momento de la creación del hilo "hijo".

Por defecto, el hilo "hijo" tendrá como valor inicial de la variable `InheritableThreadLocal` el mismo valor que tuviera dicha variable `InheritableThreadLocal` en el hilo "padre" en el momento de la creación del hilo "hijo". Es decir, se realiza una copia del valor `InheritableThreadLocal` del hilo "padre" al hilo "hijo" en el momento de la creación del hilo "hijo".

A partir de ese momento, el hilo "padre" y el hilo "hijo" tendrán copias independientes del valor `InheritableThreadLocal`, y las modificaciones que realice un hilo en su copia no afectarán a la copia del otro hilo.

Sin embargo, si es necesario personalizar el valor inicial de la variable `InheritableThreadLocal` en el hilo "hijo" para que sea diferente del valor heredado del hilo "padre", podemos sobrescribir el método `childValue(T parentValue)` en una subclase anónima de `InheritableThreadLocal<T>` (o en una subclase con nombre). El método `childValue(T parentValue)` se llama automáticamente por la JVM en el hilo "hijo" justo después de la creación del hilo, y antes de que el hilo "hijo" comience a ejecutar su método `run()`. El método `childValue(T parentValue)` recibe como parámetro el valor que posee la variable `InheritableThreadLocal` en el hilo "padre" en el momento de la creación del hilo "hijo" (el valor "heredado"), y debe retornar el valor inicial que se desea establecer para la variable `InheritableThreadLocal` en el hilo "hijo".

La implementación por defecto de `childValue(T parentValue)` en la clase `InheritableThreadLocal` simplemente retorna el mismo parentValue (realizando la copia del valor del padre al hijo). Al sobrescribir `childValue(T parentValue)`, se puede modificar o transformar el valor heredado `parentValue` para generar un valor inicial diferente para el hilo "hijo", o incluso ignorar el valor heredado y establecer un valor inicial completamente nuevo para el hilo "hijo".

Veamos un ejemplo, en el que el hilo principal define un `InheritableThreadLocal<T>` que es "heredado" por un hilo secundario lanzado desde el hilo principal, que primero muestra el valor "heredado", después lo actualiza, y después muestra el nuevo valor:

**Ejemplo de InheritableThreadLocal**
```java
public class InheritableThreadLocalExample {
    public static InheritableThreadLocal<String> inheritableThreadLocal = new InheritableThreadLocal<>();

    public static void main(String[] args) {
        inheritableThreadLocal.set("Hello");
        Thread thread = new Thread(() -> {
            System.out.println(inheritableThreadLocal.get()); // Prints "Hello"
            inheritableThreadLocal.set("Bye");
            System.out.println(inheritableThreadLocal.get()); // Prints "Bye"
        });
        thread.start();
        try {
            thread.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println(inheritableThreadLocal.get()); // Prints "Hello"
    }
}
```

### 8. ThreadLocalRandom

La clase `Random` de Java es una clase clásica y ampliamente utilizada para generar números aleatorios en Java. Sin embargo, la clase `Random` no es thread-safe, es decir, NO es segura para su uso directo en aplicaciones multihilo. Esto se debe a que la clase `Random` utiliza un único generador de números pseudoaleatorios que es compartido entre todos los hilos que acceden a la misma instancia de `Random`.

Cuando múltiples hilos intentan acceder y modificar el estado interno del generador de números pseudoaleatorios simultáneamente, se pueden producir problemas de concurrencia, como condiciones de carrera, valores incorrectos o repetidos en la generación de números aleatorios, o incluso corrupción del estado interno del generador.

En particular, el método `next()` de la clase `Random`, que es utilizado internamente por todos los demás métodos de la clase para generar números aleatorios, no está sincronizado. Esto implica que si varios hilos llaman a `next()` al mismo tiempo, pueden interferir entre sí en el acceso al estado interno del generador, provocando los problemas de concurrencia mencionados.

Para solucionar este problema de concurrencia al generar números aleatorios en aplicaciones multihilo, en Java 7 se introdujo la clase `ThreadLocalRandom`. La clase `ThreadLocalRandom` es la opción recomendada y preferente para generar números aleatorios en aplicaciones multihilo en Java, ya que es específicamente diseñada para ser thread-safe y más eficiente en este tipo de escenarios.

La clase `ThreadLocalRandom` utiliza un `ThreadLocal` interno para almacenar una instancia separada de generador de números aleatorios para cada hilo que accede a ella. Para acceder a la instancia asociada al hilo actual usaremos el método estático `ThreadLocalRandom.current()`.

Cuando un hilo llama por primera vez a `ThreadLocalRandom.current()`, se inicializa una instancia independiente del generador de números aleatorios específica para ese hilo y se almacena en el `ThreadLocal` asociado a la clase `ThreadLocalRandom`.

A partir de ese momento, cada vez que el mismo hilo accede a un método de `ThreadLocalRandom`, como por ejemplo `nextInt()`, se utiliza la instancia almacenada en el `ThreadLocal` para generar un valor aleatorio para dicho ese hilo. De esta manera, cada hilo utiliza su propio generador de números aleatorios local al hilo, y no hay necesidad de sincronizar el acceso al generador de números aleatorios compartido, como sería necesario si se utilizara la clase `Random` directamente.

Esto permite una mayor concurrencia en la generación de números aleatorios y, por lo tanto, una mejor escalabilidad y rendimiento en aplicaciones multihilo que necesitan generar números aleatorios de forma frecuente desde múltiples hilos.

**ThreadLocalRandom**
```java
import java.util.concurrent.ThreadLocalRandom;

public class DemoThreadLocalRandom {

    public static void main(String[] args) {
        ThreadLocalRandom random = ThreadLocalRandom.current();
        int numeroAleatorio = random.nextInt(0, 10);
        double decimalAleatorio = random.nextDouble();
        boolean valorAleatorio = random.nextBoolean();
    }
}
```

Además de ser thread-safe y más eficiente en entornos multihilo, `ThreadLocalRandom` también utiliza un algoritmo de generación de números pseudoaleatorios más moderno y robusto que la clase `Random` por defecto, proporcionando mejor calidad estadística en la generación de números aleatorios en general.

Los métodos principales de `ThreadLocalRandom` son similares a los de la clase `Random`, pero se accede a ellos de forma estática a través de la clase `ThreadLocalRandom.current()` (en lugar de crear una instancia de `ThreadLocalRandom` con `new`). Algunos de los métodos más utilizados de `ThreadLocalRandom` son:

- `nextInt()`, `nextInt(bound)`: para generar enteros entre `0` y `bound - 1`.
- `nextInt(origin, bound)`: para generar enteros entre `origin` y `bound - 1`.
- `nextLong()`, `nextDouble()`, `nextBoolean()` y `nextFloat()`.

Todos estos métodos generan números aleatorios del tipo correspondiente utilizando el algoritmo de generación de números pseudoaleatorios _thread-safe_ de la clase `ThreadLocalRandom`.

### 9. Proyecto ThreadLocal

En este proyecto vamos a crear un programa que ilustra de forma práctica la problemática de compartir un objeto `Runnable` no thread-safe entre varios hilos, y cómo `ThreadLocal` soluciona este problema garantizando la seguridad en entornos multihilo. Crearemos un único objeto `Tarea` (que implementa `Runnable`) que es ejecutado por varios hilos concurrentemente. Implementaremos dos versiones de la tarea: `TareaErronea` (sin utilizar `ThreadLocal`) y `TareaCorrecta` (utilizando `ThreadLocal`). En la versión `TareaErronea`, veremos cómo los resultados mostrados por pantalla son incorrectos e inconsistentes, debido a que los hilos comparten un atributo no thread-safe de la tarea y modifican ese atributo de forma concurrente, provocando condiciones de carrera y datos corruptos. En la versión `TareaCorrecta`, veremos cómo al utilizar `ThreadLocal` para gestionar el atributo que debe ser específico de cada hilo, los resultados mostrados por pantalla son correctos y consistentes, ya que cada hilo dispone de su propia copia independiente del atributo, evitando problemas de concurrencia y garantizando la seguridad en el acceso y la modificación del atributo en entornos multihilo.

**Proyecto ThreadLocal**

> [!warning] Código incompleto
> En Moodle el proyecto tiene las pestañas `Main`, `TareaErronea`, `TareaCorrecta`, pero al copiarlo solo se guardó **`Main`**.

`Main.java`
```java
public class Main {

    private static int NUM_HILOS = 10;

    public static void main(String[] args) {

        TareaCorrecta tarea = new TareaCorrecta();
        Thread[] hilos = new Thread[NUM_HILOS];

        // Se crean hilos que ejecutan la tarea insegura.
        for (int i = 0; i < NUM_HILOS; i++) {
            hilos[i] = new Thread(tarea);
            hilos[i].start();
            try {
                TimeUnit.SECONDS.sleep(2);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

}
```

---

### Esquema

| Concepto | Sintaxis | Comportamiento |
|---|---|---|
| Variable local al hilo | `ThreadLocal<T> v = new ThreadLocal<>()` | Una copia del valor por cada hilo |
| Leer / escribir | `v.get()` · `v.set(x)` | Solo afecta al hilo actual |
| Valor inicial | sobrescribir `initialValue()` · `ThreadLocal.withInitial(() -> ...)` | Se usa en el primer `get()` |
| Limpiar | `v.remove()` | Importante en _pools_ que reutilizan hilos |
| Heredar | `InheritableThreadLocal<T>` (+ `childValue()`) | El hijo copia el valor del padre al crearse |
| Aleatorios | `ThreadLocalRandom.current().nextInt(a, b)` | Alternativa _thread-safe_ a `Random` |

### Relaciones

- [[03 - Gestión de hilos#3.3 La interfaz Runnable]]: un mismo `Runnable` en varios hilos.
- [[01 - Programación concurrente#2. Condición de carrera (race condition)|1.5 → Condición de carrera]]: el problema que evita `ThreadLocal`.
- [[03 - Gestión de hilos#3.11 ThreadFactory]]: apartado anterior.

### Para repasar

- [ ] ¿Qué problema aparece al compartir un `Runnable` entre varios hilos?
- [ ] ¿Cómo guarda `ThreadLocal` un valor distinto por hilo?
- [ ] Dos formas de dar un valor inicial a un `ThreadLocal`.
- [ ] ¿Por qué hay que llamar a `remove()` en un _pool_ de hilos?
- [ ] ¿Qué hace `InheritableThreadLocal`?
- [ ] ¿Por qué usar `ThreadLocalRandom` y no `Random`?
