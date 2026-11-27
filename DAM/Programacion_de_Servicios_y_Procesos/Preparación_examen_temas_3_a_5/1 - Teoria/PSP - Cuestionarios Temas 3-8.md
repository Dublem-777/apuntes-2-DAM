---
asignatura: PSyP
tema: 3-8
tipo: cuestionario
estado: completo
fecha: 2026-11-26
tags:
  - DAM/cuestionario
  - DAM/psyp/hilos
  - DAM/psyp/sincronizacion
  - DAM/psyp/variables-atomicas
  - DAM/psyp/executor-framework
---

# Cuestionarios Moodle · Temas 3–8

> [!info] Alcance
> [[DAM/Programacion_de_Servicios_y_Procesos/Indice|Programación de Servicios y Procesos]] · Las **824 preguntas** de los cuestionarios de Moodle de los Temas 3 (Gestión de hilos), 4 (Cerrojos), 5 (Barreras), 6 (Variables atómicas) y 8 (Executor framework), una sección por cuestionario. El Tema 7 no tiene cuestionarios.
> **Material relacionado:** [[1.1 Explicacion desde cero (T3-T5)|Explicación desde cero (T3–T5)]] · [[3.1 Examen RA2 resuelto paso a paso (T3-T5)|Examen RA2 resuelto]]

> [!note] De dónde salen las respuestas
> Moodle no daba las soluciones: las he resuelto razonándolas con los apuntes de cada tema, y cada respuesta enlaza a su apartado. Revísalas antes de fiarte del todo.
> - En los **huecos**, la palabra que esperan los apuntes va en negrita; entre paréntesis, la forma alternativa que suele valer.
> - Hay preguntas de **varias respuestas** (las de «¿Cuáles…?»): se marcan todas las correctas.
> - Si los apuntes y la API real de Java no coinciden, la respuesta sigue a los apuntes y lo avisa (P571, P598).
> - El **Tema 6** aún no tiene nota de teoría en la bóveda, así que sus respuestas no llevan enlace.
> - A algunas preguntas del Tema 8 Moodle les quitó los genéricos (`<T>`); se han reconstruido (P723, P728, P729, P794).

> [!tip] Cómo usar este cuestionario
> Lee la pregunta, decide tu respuesta y solo entonces despliega **Respuesta**. Apunta las que falles y repasa su apartado con el enlace del *Por qué*. Para un simulacro, haz un cuestionario entero seguido.

## Índice
- [[#Tema 3 · Gestión de hilos]]
	- [[#Cuestionario 3-1 · 3.1 Introducción a los hilos]] (29 preguntas)
	- [[#Cuestionario 3-2 · 3.2 La clase Thread]] (25 preguntas)
	- [[#Cuestionario 3-3 · 3.3 La interfaz Runnable]] (30 preguntas)
	- [[#Cuestionario 3-4 · 3.4 Prioridad de los hilos]] (19 preguntas)
	- [[#Cuestionario 3-6 · 3.6 Dormir un hilo]] (20 preguntas)
	- [[#Cuestionario 3-7 · 3.7 Esperar la finalización de un hilo]] (21 preguntas)
- [[#Tema 4 · Cerrojos]]
	- [[#Cuestionario 4-1 · 4.1 Introducción a los sincronizadores]] (35 preguntas)
	- [[#Cuestionario 4-2 · 4.2 Volatile]] (24 preguntas)
	- [[#Cuestionario 4-3 · 4.3 Cerrojo intrínseco]] (23 preguntas)
	- [[#Cuestionario 4-6 · 4.6 Condiciones y wait/notify]] (28 preguntas)
	- [[#Cuestionario 4-7 · 4.7 La interfaz Lock]] (30 preguntas)
	- [[#Cuestionario 4-8 · 4.8 Condition]] (18 preguntas)
	- [[#Cuestionario 4-11 · 4.11 Semaphore]] (21 preguntas)
- [[#Tema 5 · Barreras]]
	- [[#Cuestionario 5-2 · 5.2 CountDownLatch]] (22 preguntas)
	- [[#Cuestionario 5-3 · 5.3 CyclicBarrier]] (29 preguntas)
	- [[#Cuestionario 5-4 · 5.4 Phaser]] (32 preguntas)
	- [[#Cuestionario 5-5 · 5.5 Exchanger]] (19 preguntas)
- [[#Tema 6 · Variables atómicas]]
	- [[#Cuestionario 6-1 · 6.1 Paquete atomic]] (18 preguntas)
	- [[#Cuestionario 6-2 · 6.2 Variables atómicas]] (19 preguntas)
	- [[#Cuestionario 6-3 · 6.3 Acumuladores atómicos]] (19 preguntas)
- [[#Tema 8 · Executor framework]]
	- [[#Cuestionario 8-1 · 8.1 Introducción al executor framework]] (19 preguntas)
	- [[#Cuestionario 8-2 · 8.2 Executor]] (28 preguntas)
	- [[#Cuestionario 8-3 · 8.3 ThreadPoolExecutor]] (37 preguntas)
	- [[#Cuestionario 8-4 · 8.4 Terminación de un ejecutor]] (34 preguntas)
	- [[#Cuestionario 8-5 · 8.5 CachedThreadPool]] (30 preguntas)
	- [[#Cuestionario 8-6 · 8.6 FixedThreadPool]] (34 preguntas)
	- [[#Cuestionario 8-7 · 8.7 Callable]] (16 preguntas)
	- [[#Cuestionario 8-8 · 8.8 Future]] (36 preguntas)
	- [[#Cuestionario 8-9 · 8.9 Métodos de envío de tareas en la interfaz ExecutorService]] (26 preguntas)
	- [[#Cuestionario 8-10 · 8.10 invokeAll()]] (26 preguntas)
	- [[#Cuestionario 8-11 · 8.11 invokeAny()]] (25 preguntas)
	- [[#Cuestionario 8-19 · 8.19 ExecutorCompletionService]] (32 preguntas)

## Preguntas (auto-test)

### Tema 3 · Gestión de hilos

#### Cuestionario 3-1 · 3.1 Introducción a los hilos

> [!question] P1 · Jefe-Trabajador
> En el patrón de concurrencia Jefe-Trabajador (Master-Worker), ¿cuál es la función del hilo jefe y cómo obtienen trabajo los hilos trabajadores?
> - a. El jefe asigna de forma estática una porción fija del conjunto de datos a cada trabajador antes de comenzar la ejecución.
> - b. El jefe divide el trabajo en tareas independientes encoladas en una BlockingQueue, de donde los trabajadores las extraen dinámicamente.
> - c. El jefe ejecuta el código principal mientras los trabajadores permanecen bloqueados hasta que el jefe finaliza la totalidad de las tareas.
> - d. Cada trabajador ejecuta una fase especializada y transmite su resultado directamente al siguiente trabajador mediante un buffer.

> [!success]- Respuesta
>
> - b. ✅ El jefe divide el trabajo en tareas independientes encoladas en una BlockingQueue, de donde los trabajadores las extraen dinámicamente.
>
> *Por qué:* El jefe descompone el trabajo en tareas y las encola en una `BlockingQueue`; cada trabajador saca la siguiente cuando queda libre (reparto dinámico). La a describe el Equipo de trabajo (partición estática), la d el Pipeline y la c no es concurrencia útil. [[03 - Gestión de hilos#3.1 Introducción a los hilos|Ver 3.1 · Introducción a los hilos]]

> [!question] P2 · start() sobre hilo terminado
> ¿Qué ocurre si en el código de un programa se intenta invocar el método start() sobre un objeto Thread que ya ha entrado en el estado 'Terminado' (TERMINATED)?
> - a. El hilo reinicia la ejecución de su método run() desde el comienzo limpiando la pila anterior.
> - b. Se lanza una excepción de tipo IllegalThreadStateException de forma inmediata.
> - c. Se crea un nuevo hilo duplicado en el sistema operativo que hereda el mismo identificador numérico (TID).
> - d. La JVM ignora la llamada silenciosamente y continúa la ejecución en el hilo llamador.

> [!success]- Respuesta
>
> - b. ✅ Se lanza una excepción de tipo IllegalThreadStateException de forma inmediata.
>
> *Por qué:* Un `Thread` es *one-shot*: `start()` solo vale en estado NEW; en cualquier otro estado lanza `IllegalThreadStateException`. No se reinicia, no se duplica y no se ignora en silencio. [[03 - Gestión de hilos#3.1 Introducción a los hilos|Ver 3.1 · Introducción a los hilos]]

> [!question] P3 · Patrón de partición estática
> El patrón de concurrencia basado en el paralelismo de datos, donde un equipo de hilos ejecuta el mismo código sobre subconjuntos exclusivos fruto de una partición estática, se denomina `______`

> [!success]- Respuesta
>
> ✅ **Equipo de trabajo (*work team*)**
>
> *Por qué:* Todos los hilos ejecutan el mismo código sobre un trozo exclusivo de los datos repartido antes de empezar: es la definición del patrón Equipo de trabajo. [[03 - Gestión de hilos#3.1 Introducción a los hilos|Ver 3.1 · Introducción a los hilos]]

> [!question] P4 · Fork/Join y desbalanceo
> ¿Qué mecanismo incorpora el Framework Fork/Join en Java para mitigar el riesgo de desbalanceo de carga inherente al patrón Equipo de Trabajo?
> - a. La técnica de 'robo de trabajo' (work-stealing), permitiendo que los hilos inactivos 'roben' tareas de la cola de hilos todavía ocupados.
> - b. El reinicio automático del proceso en el sistema operativo mediante nuevas estructuras EPROCESS.
> - c. La conversión forzada de las tareas paralelas en una serie de etapas encadenadas por BlockingQueues.
> - d. La eliminación de la memoria heap sustituyéndola por variables locales al hilo.

> [!success]- Respuesta
>
> - a. ✅ La técnica de 'robo de trabajo' (work-stealing), permitiendo que los hilos inactivos 'roben' tareas de la cola de hilos todavía ocupados.
>
> *Por qué:* Fork/Join usa *work-stealing*: un hilo que se queda sin tareas roba trabajo de la cola de otro ocupado, compensando el desbalanceo de la partición estática. Las demás opciones no existen o describen otros patrones. [[03 - Gestión de hilos#3.1 Introducción a los hilos|Ver 3.1 · Introducción a los hilos]]

> [!question] P5 · Contrapresión en Pipeline
> En el patrón Línea de Ensamblado (Pipeline), ¿a qué se refiere el término 'contrapresión' (back-pressure)?
> - a. Al bloqueo de una etapa productora cuando el buffer intermedio se llena, impidiendo que desborde a una etapa posterior más lenta.
> - b. A la degradación del tiempo de ejecución cuando dos hilos intentan escribir simultáneamente en el mismo registro de la CPU.
> - c. A la presión ejercida por el sistema operativo para reducir la prioridad de los hilos que consumen mucha CPU.
> - d. Al fallo masivo que ocurre cuando el hilo jefe destruye la cola de mensajes principal.

> [!success]- Respuesta
>
> - a. ✅ Al bloqueo de una etapa productora cuando el buffer intermedio se llena, impidiendo que desborde a una etapa posterior más lenta.
>
> *Por qué:* Con buffers acotados, si la etapa siguiente es más lenta el buffer se llena y la productora se bloquea en `put()`: eso es la *back-pressure*, que evita que el buffer crezca sin límite. [[03 - Gestión de hilos#3.1 Introducción a los hilos|Ver 3.1 · Introducción a los hilos]]

> [!question] P6 · Equipo de trabajo vs Jefe-Trabajador
> ¿Qué caracteriza fundamentalmente al patrón Equipo de Trabajo (Work team) en comparación con el patrón Jefe-Trabajador?
> - a. Se centra en el paralelismo de datos con partición estática, donde cada hilo procesa un subconjunto exclusivo sin competir por una cola central.
> - b. Utiliza un hilo maestro que reasigna dinámicamente cada unidad de trabajo durante toda la ejecución del programa.
> - c. Evita la necesidad de sincronizar o esperar a los hilos al finalizar el procesamiento general.
> - d. Organiza el procesamiento en una secuencia de etapas conectadas donde la salida de un hilo alimenta la entrada del siguiente.

> [!success]- Respuesta
>
> - a. ✅ Se centra en el paralelismo de datos con partición estática, donde cada hilo procesa un subconjunto exclusivo sin competir por una cola central.
>
> *Por qué:* El Equipo de trabajo reparte los datos de forma estática y cada hilo procesa su parte sin competir por una cola central. La b es el Jefe-Trabajador, la d el Pipeline, y la c es falsa (sí hay que esperar a todos al final). [[03 - Gestión de hilos#3.1 Introducción a los hilos|Ver 3.1 · Introducción a los hilos]]

> [!question] P7 · Paso de mensajes
> En el modelo de comunicación entre hilos por paso de mensajes, ¿cómo procesa el hilo receptor (como el hilo de UI) las solicitudes enviadas por los hilos trabajadores?
> - a. Bloquea a los hilos trabajadores hasta que la interfaz redibuje cada elemento enviado.
> - b. Interrumpe la CPU mediante una llamada al sistema para forzar la reescritura de los componentes gráficos.
> - c. Extrae e interpreta de forma asíncrona los mensajes depositados en su cola de mensajes (Message Queue) mediante su bucle de eventos.
> - d. Accede directamente a la pila local del hilo trabajador para modificar sus variables locales de forma síncrona.

> [!success]- Respuesta
>
> - c. ✅ Extrae e interpreta de forma asíncrona los mensajes depositados en su cola de mensajes (Message Queue) mediante su bucle de eventos.
>
> *Por qué:* El receptor tiene una cola de mensajes que su bucle de eventos va vaciando de forma asíncrona; los trabajadores solo depositan mensajes y siguen. No se bloquean ni se toca la pila de otro hilo. [[03 - Gestión de hilos#3.1 Introducción a los hilos|Ver 3.1 · Introducción a los hilos]]

> [!question] P8 · Cola del Jefe-Trabajador
> En el patrón de concurrencia Jefe-Trabajador (Master-Worker), el hilo jefe deposita las tareas descompuestas en una `______` compartida de la que los trabajadores extraen trabajo de forma dinámica.

> [!success]- Respuesta
>
> ✅ **cola de tareas (`BlockingQueue`)**
>
> *Por qué:* El jefe deposita las tareas en una cola compartida (típicamente una `BlockingQueue`) de la que los trabajadores las extraen dinámicamente. [[03 - Gestión de hilos#3.1 Introducción a los hilos|Ver 3.1 · Introducción a los hilos]]

> [!question] P9 · Estado BLOCKED
> ¿Cuál es la causa específica que provoca que un hilo pase al estado 'Bloqueado' (BLOCKED)?
> - a. Llamar al método wait() de un monitor sin haber especificado un tiempo máximo de espera.
> - b. Intentar acceder a una sección protegida por un monitor o cerrojo que en ese momento está siendo utilizado por otro hilo.
> - c. Invocar explícitamente el método Thread.sleep(milisegundos) desde el propio hilo.
> - d. Aguardar a que un hilo secundario finalice su ejecución tras invocar otrohilo.join().

> [!success]- Respuesta
>
> - b. ✅ Intentar acceder a una sección protegida por un monitor o cerrojo que en ese momento está siendo utilizado por otro hilo.
>
> *Por qué:* BLOCKED es exclusivamente esperar a adquirir un monitor/cerrojo ocupado por otro hilo. `wait()` y `join()` llevan a WAITING y `sleep()` a TIMED_WAITING. [[03 - Gestión de hilos#3.1 Introducción a los hilos|Ver 3.1 · Introducción a los hilos]]

> [!question] P10 · Ventaja del Jefe-Trabajador
> ¿Cuál es la principal ventaja operativa que aporta el patrón Jefe-Trabajador al gestionar tareas heterogéneas?
> - a. Evita el uso de hilos secundarios mediante la reutilización del hilo de la interfaz de usuario.
> - b. Ofrece un balanceo de carga dinámico, ya que los trabajadores más rápidos asumen automáticamente más tareas de la cola común.
> - c. Garantiza la ausencia total de contención en el acceso a la memoria al eliminar estructuras compartidas.
> - d. Aumenta la latencia individual de cada tarea para asegurar que todas terminen exactamente en el mismo instante.

> [!success]- Respuesta
>
> - b. ✅ Ofrece un balanceo de carga dinámico, ya que los trabajadores más rápidos asumen automáticamente más tareas de la cola común.
>
> *Por qué:* Como cada trabajador coge una tarea nueva al terminar la anterior, los más rápidos hacen más: balanceo de carga dinámico, ideal para tareas heterogéneas. La cola sí es estructura compartida (c falsa). [[03 - Gestión de hilos#3.1 Introducción a los hilos|Ver 3.1 · Introducción a los hilos]]

> [!question] P11 · Esperar a otro hilo
> Para lograr que el hilo actual suspenda su ejecución hasta que otro hilo específico haya finalizado completamente su método run(), se debe invocar el método `______`

> [!success]- Respuesta
>
> ✅ `join()`
>
> *Por qué:* `otroHilo.join()` suspende al hilo llamador hasta que `otroHilo` termina su `run()`. [[03 - Gestión de hilos#3.1 Introducción a los hilos|Ver 3.1 · Introducción a los hilos]]

> [!question] P12 · Esperando un monitor
> Cuando un hilo intenta ingresar a una sección protegida por un objeto monitor que se encuentra bloqueado por otro hilo, el hilo solicitante pasa al estado `______`

> [!success]- Respuesta
>
> ✅ **Bloqueado (BLOCKED)**
>
> *Por qué:* Intentar entrar en una sección protegida por un monitor ocupado deja al hilo en BLOCKED hasta que se libera. [[03 - Gestión de hilos#3.1 Introducción a los hilos|Ver 3.1 · Introducción a los hilos]]

> [!question] P13 · Proceso vs hilo
> ¿Cuál es la diferencia fundamental entre un proceso y un hilo desde la perspectiva de la asignación y aislamiento de recursos del sistema operativo?
> - a. Los procesos no pueden contener más de un hilo de ejecución, requiriendo mecanismos del sistema operativo para simular la ejecución multihilo.
> - b. Los hilos disponen de espacios de memoria totalmente independientes entre sí, mientras que los procesos comparten la misma pila de ejecución y la memoria heap.
> - c. El hilo es la unidad de reserva de espacio de direcciones de memoria aislada, mientras que el proceso solo gestiona los registros de la CPU y la pila.
> - d. El proceso es la unidad básica de reserva de memoria y protección con un espacio de direcciones aislado, mientras que el hilo es la unidad de ejecución que comparte el espacio de memoria de su proceso contenedor.

> [!success]- Respuesta
>
> - d. ✅ El proceso es la unidad básica de reserva de memoria y protección con un espacio de direcciones aislado, mientras que el hilo es la unidad de ejecución que comparte el espacio de memoria de su proceso contenedor.
>
> *Por qué:* El proceso es la unidad de asignación de recursos y de protección (espacio de direcciones aislado); el hilo es la unidad de ejecución y comparte la memoria del proceso. La b y la c lo dicen al revés. [[03 - Gestión de hilos#3.1 Introducción a los hilos|Ver 3.1 · Introducción a los hilos]]

> [!question] P14 · Objetos compartidos
> ¿Cuál es la principal ventaja y el riesgo asociado de utilizar la comunicación entre hilos mediante objetos compartidos en memoria?
> - a. Aísla completamente los datos entre hilos, impidiendo que la corrupción de datos en un hilo afecte a los demás.
> - b. Ofrece máxima velocidad al no requerir intervención del SO, pero exige sincronización explícita para evitar condiciones de carrera.
> - c. Elimina la necesidad de utilizar cerrojos o monitores, pero reduce drásticamente la velocidad por llamadas continuas al kernel.
> - d. Garantiza la seguridad de hilos (thread-safety) por defecto, pero limita el intercambio a variables de tipo primitivo.

> [!success]- Respuesta
>
> - b. ✅ Ofrece máxima velocidad al no requerir intervención del SO, pero exige sincronización explícita para evitar condiciones de carrera.
>
> *Por qué:* Compartir memoria es lo más rápido (no interviene el SO), pero obliga a sincronizar para evitar condiciones de carrera. No aísla, no elimina cerrojos y no es *thread-safe* por defecto. [[03 - Gestión de hilos#3.1 Introducción a los hilos|Ver 3.1 · Introducción a los hilos]]

> [!question] P15 · Unidad de planificación
> En los sistemas operativos modernos con soporte multihilo, ¿cuál es la unidad básica sobre la que el scheduler (planificador) realiza la asignación de núcleos de procesamiento?
> - a. El hilo individual, pudiendo asignar hilos de un mismo proceso a distintos núcleos de CPU de forma simultánea.
> - b. La cola de mensajes asociada a la interfaz de usuario del sistema operativo.
> - c. El proceso completo, garantizando que todos los hilos pertenecientes al mismo proceso se ejecuten secuencialmente en el mismo núcleo.
> - d. El bloque de control de proceso (PCB) en su totalidad de forma indivisible.

> [!success]- Respuesta
>
> - a. ✅ El hilo individual, pudiendo asignar hilos de un mismo proceso a distintos núcleos de CPU de forma simultánea.
>
> *Por qué:* El *scheduler* planifica hilos, no procesos: hilos de un mismo proceso pueden correr a la vez en núcleos distintos. El PCB o el proceso entero no son la unidad de planificación. [[03 - Gestión de hilos#3.1 Introducción a los hilos|Ver 3.1 · Introducción a los hilos]]

> [!question] P16 · Interrupción en Java
> El modelo de interrupción de hilos en Java se caracteriza por no ser forzoso ni inmediato, definiéndose técnicamente como un mecanismo de interrupción de carácter `______`

> [!success]- Respuesta
>
> ✅ **cooperativa**
>
> *Por qué:* `interrupt()` solo activa un indicador; el hilo decide cuándo y cómo atenderlo comprobándolo o al capturar `InterruptedException`. [[03 - Gestión de hilos#3.1 Introducción a los hilos|Ver 3.1 · Introducción a los hilos]]

> [!question] P17 · Píldora venenosa
> ¿Cómo se utiliza el concepto de 'píldora venenosa' (poison pill) en el diseño de un patrón Línea de Ensamblado (Pipeline)?
> - a. Es un comando enviado por el hilo de UI para cancelar la ejecución de todas las tareas en segundo plano de forma abrupta.
> - b. Es una excepción no capturada que destruye inmediatamente el proceso del sistema operativo ante un error grave.
> - c. Es un objeto centinela especial depositado en la cola para notificar a la etapa siguiente que no habrá más datos y debe finalizar.
> - d. Es un mecanismo del kernel de Linux para liberar la memoria de un proceso ligero (LWP) colgado.

> [!success]- Respuesta
>
> - c. ✅ Es un objeto centinela especial depositado en la cola para notificar a la etapa siguiente que no habrá más datos y debe finalizar.
>
> *Por qué:* La *poison pill* es un objeto centinela que se encola para avisar a la etapa siguiente de que no habrá más datos y debe terminar ordenadamente. [[03 - Gestión de hilos#3.1 Introducción a los hilos|Ver 3.1 · Introducción a los hilos]]

> [!question] P18 · Hilo de servicio en segundo plano
> Un hilo en Java que realiza servicios auxiliares en segundo plano y cuya ejecución activa no impide que la Máquina Virtual de Java finalice el programa al terminar los hilos de usuario se denomina hilo `______`

> [!success]- Respuesta
>
> ✅ **daemon**
>
> *Por qué:* Los hilos daemon no impiden que la JVM termine: cuando acaban todos los hilos de usuario, la JVM finaliza aunque haya daemons vivos. [[03 - Gestión de hilos#3.1 Introducción a los hilos|Ver 3.1 · Introducción a los hilos]]

> [!question] P19 · Unidad de asignación de CPU
> En los sistemas operativos modernos orientados a la programación concurrente, la unidad básica utilizada por el scheduler para asignar un núcleo de la CPU es el `______`

> [!success]- Respuesta
>
> ✅ **hilo**
>
> *Por qué:* En los SO multihilo el *scheduler* asigna núcleos a hilos, que son la unidad básica de ejecución. [[03 - Gestión de hilos#3.1 Introducción a los hilos|Ver 3.1 · Introducción a los hilos]]

> [!question] P20 · TIMED_WAITING vs WAITING
> ¿En qué se diferencia conceptualmente el estado 'Suspendido por tiempo' (TIMED_WAITING) del estado 'Suspendido' (WAITING)?
> - a. En el estado TIMED_WAITING el hilo continúa consumiendo tiempo de procesamiento de la CPU de forma reducida.
> - b. TIMED_WAITING es provocado únicamente por la contención de monitores, mientras que WAITING se activa con Thread.sleep().
> - c. TIMED_WAITING posee un tiempo límite (timeout) tras el cual el hilo vuelve automáticamente a 'Listo' sin requerir notificación externa.
> - d. Un hilo en WAITING puede pasar a 'Corriendo' directamente, mientras que en TIMED_WAITING pasa obligatoriamente a 'Terminado'.

> [!success]- Respuesta
>
> - c. ✅ TIMED_WAITING posee un tiempo límite (timeout) tras el cual el hilo vuelve automáticamente a 'Listo' sin requerir notificación externa.
>
> *Por qué:* TIMED_WAITING tiene un *timeout* (`sleep(ms)`, `join(ms)`, `wait(ms)`); al expirar vuelve solo a Listo. WAITING espera indefinidamente a una notificación. Ninguno consume CPU. [[03 - Gestión de hilos#3.1 Introducción a los hilos|Ver 3.1 · Introducción a los hilos]]

> [!question] P21 · Concurrencia en un solo núcleo
> En un sistema de computación con un solo núcleo de procesamiento, el paralelismo real no existe y la concurrencia entre tareas se simula mediante el mecanismo de `______` administrado por el sistema operativo.

> [!success]- Respuesta
>
> ✅ **tiempo compartido (multiplexación / *time slicing*)**
>
> *Por qué:* Con un solo núcleo no hay paralelismo real: el SO alterna los hilos repartiendo porciones de tiempo de CPU. [[03 - Gestión de hilos#3.1 Introducción a los hilos|Ver 3.1 · Introducción a los hilos]]

> [!question] P22 · Estado RUNNABLE (Listo)
> ¿Qué condición define exactamente al estado 'Listo / Ejecutable' (RUNNABLE) de un hilo en Java?
> - a. El hilo se halla detenido esperando la liberación de un monitor ocupado por otro hilo.
> - b. El hilo está preparado para ejecutarse y se encuentra en la cola de preparados esperando que el scheduler le asigne turno de CPU.
> - c. El hilo ha finalizado su método run() y está a la espera de ser recolectado por la JVM.
> - d. El hilo está ejecutando sus instrucciones activamente en un núcleo de la CPU en ese instante exacto.

> [!success]- Respuesta
>
> - b. ✅ El hilo está preparado para ejecutarse y se encuentra en la cola de preparados esperando que el scheduler le asigne turno de CPU.
>
> *Por qué:* Listo significa preparado para ejecutarse y en la cola de preparados a la espera de CPU. La d es el estado Corriendo, la a es BLOCKED y la c TERMINATED. [[03 - Gestión de hilos#3.1 Introducción a los hilos|Ver 3.1 · Introducción a los hilos]]

> [!question] P23 · Estructura con PC y registros
> La estructura de datos interna del sistema operativo que contiene la información privada de ejecución de un hilo específico, como su contador de programa y registros de CPU, se denomina `______`

> [!success]- Respuesta
>
> ✅ **TCB (*Thread Control Block*)**
>
> *Por qué:* El bloque de control de hilo guarda la información privada de ejecución de cada hilo: contador de programa, registros, puntero de pila, estado... [[03 - Gestión de hilos#3.1 Introducción a los hilos|Ver 3.1 · Introducción a los hilos]]

> [!question] P24 · Iniciar un hilo
> Para iniciar realmente la ejecución de un nuevo hilo en la JVM y solicitar los recursos nativos al sistema operativo, se debe invocar el método `______`

> [!success]- Respuesta
>
> ✅ `start()`
>
> *Por qué:* `start()` pide al SO crear el hilo nativo y luego invoca `run()` en ese hilo nuevo. Llamar a `run()` directamente no crea hilo. [[03 - Gestión de hilos#3.1 Introducción a los hilos|Ver 3.1 · Introducción a los hilos]]

> [!question] P25 · Estado tras new Thread()
> Cuando se instancia un hilo mediante la sintaxis Thread miHilo = new Thread(runnable);, ¿en qué estado se encuentra el hilo y qué acción se requiere para que pueda competir por tiempo de CPU?
> - a. Estado Listo (RUNNABLE); pasa a ejecutarse inmediatamente de forma automática sin llamadas adicionales.
> - b. Estado Nuevo (NEW); se debe invocar explícitamente al método start() para que sea admitido por el scheduler.
> - c. Estado Corriendo (RUNNING); la JVM le asigna un núcleo de procesamiento desde su instanciación.
> - d. Estado Suspendido (WAITING); requiere invocar directamente al método run() para despertar.

> [!success]- Respuesta
>
> - b. ✅ Estado Nuevo (NEW); se debe invocar explícitamente al método start() para que sea admitido por el scheduler.
>
> *Por qué:* Recién creado el hilo está en NEW; solo pasa a Listo cuando se llama a `start()`. No arranca solo ni se despierta con `run()`. [[03 - Gestión de hilos#3.1 Introducción a los hilos|Ver 3.1 · Introducción a los hilos]]

> [!question] P26 · Hilo actual desde un Runnable
> Para obtener una referencia al objeto Thread sobre el cual se está ejecutando la instrucción actual dentro de una tarea Runnable, se utiliza el método estático `______`

> [!success]- Respuesta
>
> ✅ `Thread.currentThread()`
>
> *Por qué:* Método estático que devuelve el `Thread` que está ejecutando la instrucción actual. [[03 - Gestión de hilos#3.1 Introducción a los hilos|Ver 3.1 · Introducción a los hilos]]

> [!question] P27 · Hilo de UI
> En entornos gráficos de usuario, ¿por qué es fundamental que las operaciones bloqueantes o de larga duración se ejecuten en hilos trabajadores (worker threads) y nunca en el hilo de UI?
> - a. Porque el hilo de UI no posee permisos en el sistema operativo para acceder a la memoria heap o al disco.
> - b. Porque el sistema operativo destruye automáticamente cualquier hilo principal que supere un quantum de tiempo en ejecución.
> - c. Porque si el hilo de UI se bloquea, la interfaz gráfica deja de atender eventos y el programa se congela ante el usuario.
> - d. Porque las operaciones de entrada/salida lanzadas desde el hilo de UI generan una excepción que finaliza el proceso inmediatamente.

> [!success]- Respuesta
>
> - c. ✅ Porque si el hilo de UI se bloquea, la interfaz gráfica deja de atender eventos y el programa se congela ante el usuario.
>
> *Por qué:* El hilo de UI procesa los eventos; si se bloquea con una operación larga, la interfaz deja de responder y se congela. Las demás causas son inventadas. [[03 - Gestión de hilos#3.1 Introducción a los hilos|Ver 3.1 · Introducción a los hilos]]

> [!question] P28 · Cambio de contexto barato
> ¿Por qué el cambio de contexto entre hilos del mismo proceso es significativamente menos costoso en rendimiento que el cambio de contexto entre procesos distintos?
> - a. Porque el cambio de contexto entre hilos no requiere guardar los registros de la CPU en la estructura TCB.
> - b. Porque los hilos son gestionados exclusivamente por el hardware del procesador sin intervención del scheduler del kernel.
> - c. Porque el cambio entre hilos detiene el contador de programa global sin necesidad de modificar el puntero de la pila.
> - d. Porque al compartir el mismo espacio de direcciones no es necesario vaciar ni recargar la memoria caché ni el TLB (Translation Lookaside Buffer).

> [!success]- Respuesta
>
> - d. ✅ Porque al compartir el mismo espacio de direcciones no es necesario vaciar ni recargar la memoria caché ni el TLB (Translation Lookaside Buffer).
>
> *Por qué:* Los hilos del mismo proceso comparten espacio de direcciones, así que no hay que cambiar de mapa de memoria ni vaciar caché/TLB. Sí se guardan los registros en el TCB (a falsa) y sí interviene el *scheduler* (b falsa). [[03 - Gestión de hilos#3.1 Introducción a los hilos|Ver 3.1 · Introducción a los hilos]]

> [!question] P29 · Centinela de fin en Pipeline
> En una arquitectura en línea de ensamblado (Pipeline), la técnica habitual para indicar la finalización de datos entre etapas consiste en encolar un objeto centinela denominado `______`

> [!success]- Respuesta
>
> ✅ **píldora venenosa (*poison pill*)**
>
> *Por qué:* Se encola un objeto especial que indica a la etapa siguiente que no habrá más datos. [[03 - Gestión de hilos#3.1 Introducción a los hilos|Ver 3.1 · Introducción a los hilos]]

#### Cuestionario 3-2 · 3.2 La clase Thread

> [!question] P30 · run() en lugar de start()
> ¿Qué sucede si un programa invoca directamente el método run() en lugar de llamar a start() en un objeto de tipo Thread?
> - a. El código del método run() se ejecuta de forma secuencial en el mismo hilo que realiza la llamada, sin crear concurrencia.
> - b. Se lanza una excepción de tipo IllegalThreadStateException de forma inmediata.
> - c. Se crea un nuevo hilo en segundo plano pero con la prioridad mínima por defecto.
> - d. El hilo principal se bloquea indefinidamente hasta que el método run() retorne.

> [!success]- Respuesta
>
> - a. ✅ El código del método run() se ejecuta de forma secuencial en el mismo hilo que realiza la llamada, sin crear concurrencia.
>
> *Por qué:* Llamar a `run()` es una llamada normal a método: se ejecuta en el hilo llamador, de forma secuencial, sin crear un hilo nuevo. [[03 - Gestión de hilos#3.2 La clase Thread|Ver 3.2 · La clase Thread]]

> [!question] P31 · Reiniciar un hilo terminado
> ¿Qué ocurre si se intenta invocar nuevamente el método start() sobre un objeto Thread cuya ejecución ya ha finalizado?
> - a. La llamada es ignorada de forma silenciosa por la Máquina Virtual de Java.
> - b. Se produce una excepción de tipo IllegalThreadStateException.
> - c. El hilo reinicia la ejecución de su método run() desde el comienzo.
> - d. El hilo pasa al estado WAITING hasta que el planificador le asigna tiempo de CPU.

> [!success]- Respuesta
>
> - b. ✅ Se produce una excepción de tipo IllegalThreadStateException.
>
> *Por qué:* Un hilo que ya terminó no se puede volver a iniciar: `start()` lanza `IllegalThreadStateException`. [[03 - Gestión de hilos#3.2 La clase Thread|Ver 3.2 · La clase Thread]]

> [!question] P32 · Identificador desde Java 19
> A partir de Java 19, ¿cuál es el método recomendado para obtener el identificador numérico único de un hilo frente al método obsoleto getId()?
> - a. getProcessId()
> - b. pid()
> - c. getNativeId()
> - d. threadId()

> [!success]- Respuesta
>
> - d. ✅ threadId()
>
> *Por qué:* `threadId()` sustituye a `getId()` (obsoleto) desde Java 19. `getNativeId()` y `pid()` no son de `Thread` en ese sentido. [[03 - Gestión de hilos#3.2 La clase Thread|Ver 3.2 · La clase Thread]]

> [!question] P33 · Recursos tras acabar run()
> ¿Qué realiza la Máquina Virtual de Java (JVM) con los recursos del sistema operativo asignados a un hilo cuando su método run() retorna?
> - a. Mantiene el identificador nativo reservado de forma permanente hasta que finalice el proceso principal.
> - b. Transforma automáticamente el hilo en un hilo de tipo daemon para tareas de fondo.
> - c. Conserva la pila de llamadas en memoria por si el hilo es reiniciado posteriormente.
> - d. Recicla automáticamente los recursos del sistema operativo, como la memoria reservada para su pila de ejecución.

> [!success]- Respuesta
>
> - d. ✅ Recicla automáticamente los recursos del sistema operativo, como la memoria reservada para su pila de ejecución.
>
> *Por qué:* Al retornar `run()` el hilo termina y la JVM libera sus recursos nativos (como la pila). No se conservan porque un hilo no se puede reiniciar. [[03 - Gestión de hilos#3.2 La clase Thread|Ver 3.2 · La clase Thread]]

> [!question] P34 · setPriority() y el SO
> ¿Cómo interpreta el planificador del sistema operativo el valor de prioridad configurado mediante setPriority() en un hilo de Java?
> - a. Como una directiva exclusiva de la JVM que no interactúa con el sistema operativo subyacente.
> - b. Como una sugerencia orientativa no determinista que la JVM transmite al sistema operativo.
> - c. Como un algoritmo de ordenación en tiempo real que reordena de forma fija la cola de ejecución.
> - d. Como una orden imperativa que garantiza más tiempo de procesador en cada ciclo de reloj.

> [!success]- Respuesta
>
> - b. ✅ Como una sugerencia orientativa no determinista que la JVM transmite al sistema operativo.
>
> *Por qué:* La prioridad es solo una sugerencia que la JVM traslada al SO; el resultado no es determinista ni garantiza más CPU. [[03 - Gestión de hilos#3.2 La clase Thread|Ver 3.2 · La clase Thread]]

> [!question] P35 · Huella de memoria por hilo
> Según el texto, ¿cuál es la huella de memoria (memory footprint) aproximada asociada a la pila de ejecución de cada hilo en Java?
> - a. Alrededor de 2 MB de memoria, independiente del heap utilizado.
> - b. Menos de 1 KB debido a la arquitectura de envoltorio ligero (thin wrapper).
> - c. 10 MB de memoria asignada de forma dinámica para el procesamiento de peticiones.
> - d. Aproximadamente 64 KB asignados dentro del espacio heap de la JVM.

> [!success]- Respuesta
>
> - a. ✅ Alrededor de 2 MB de memoria, independiente del heap utilizado.
>
> *Por qué:* Según los apuntes, cada hilo ocupa unos 2 MB (su pila), aparte del *heap* que use. [[03 - Gestión de hilos#3.2 La clase Thread|Ver 3.2 · La clase Thread]]

> [!question] P36 · Método a sobrescribir en Thread
> ¿Qué método es imprescindible sobrescribir al crear una clase personalizada que extiende de Thread para especificar el código que se ejecutará concurrentemente?
> - a. main()
> - b. start()
> - c. run()
> - d. execute()

> [!success]- Respuesta
>
> - c. ✅ run()
>
> *Por qué:* El código concurrente va en `run()`; `start()` es el que lo lanza y no debe sobrescribirse. [[03 - Gestión de hilos#3.2 La clase Thread|Ver 3.2 · La clase Thread]]

> [!question] P37 · Restricción en entornos UI
> En entornos de interfaz gráfica de usuario (UI) como Swing, JavaFX o Android, ¿qué restricción aplica sobre los hilos trabajadores secundarios?
> - a. Deben ser configurados como hilos de tipo daemon antes de llamar a start().
> - b. Deben ejecutarse obligatoriamente con la prioridad máxima Thread.MAX_PRIORITY.
> - c. Tienen prohibido acceder y modificar directamente los componentes visuales de la interfaz.
> - d. Solo pueden realizar operaciones de cálculo matemático, teniendo vetado el acceso a disco o red.

> [!success]- Respuesta
>
> - c. ✅ Tienen prohibido acceder y modificar directamente los componentes visuales de la interfaz.
>
> *Por qué:* Los componentes visuales solo pueden tocarse desde el hilo de UI; los trabajadores deben enviar el resultado al hilo de UI. Sí pueden acceder a disco o red (d falsa). [[03 - Gestión de hilos#3.2 La clase Thread|Ver 3.2 · La clase Thread]]

> [!question] P38 · Qué hace start()
> ¿Cuáles son las dos operaciones fundamentales que realiza internamente la llamada al método start() de un objeto Thread?
> - a. Bloquea la ejecución del hilo principal hasta que se complete la inicialización de la pila del subproceso.
> - b. Reserva espacio en el heap y ejecuta de forma sincrónica el método run() en el hilo actual.
> - c. Solicita al SO la creación del hilo reservando sus recursos e invoca internamente el método run() de forma asíncrona.
> - d. Cambia el estado del hilo a TERMINATED y registra su nombre en la tabla de procesos del SO.

> [!success]- Respuesta
>
> - c. ✅ Solicita al SO la creación del hilo reservando sus recursos e invoca internamente el método run() de forma asíncrona.
>
> *Por qué:* `start()` pide al SO el hilo nativo con sus recursos y hace que `run()` se ejecute en ese hilo, de forma asíncrona respecto al llamador. No bloquea al llamador. [[03 - Gestión de hilos#3.2 La clase Thread|Ver 3.2 · La clase Thread]]

> [!question] P39 · Thread *one-shot*
> ¿Por qué el documento describe la instancia de la clase Thread como una operación one-shot (de un solo disparo)?
> - a. Porque finaliza automáticamente el proceso principal si detecta un error de ejecución.
> - b. Porque exige la invocación inmediata de destroy() al completar su primera iteración.
> - c. Porque una vez que el hilo finaliza su ejecución, no puede volver a ser iniciado ni rearmado.
> - d. Porque solo puede ejecutar una única instrucción dentro de su bloque run().

> [!success]- Respuesta
>
> - c. ✅ Porque una vez que el hilo finaliza su ejecución, no puede volver a ser iniciado ni rearmado.
>
> *Por qué:* Un objeto `Thread` solo puede arrancarse una vez: al terminar no se puede rearmar. [[03 - Gestión de hilos#3.2 La clase Thread|Ver 3.2 · La clase Thread]]

> [!question] P40 · Consultar el estado
> ¿Qué método de la clase Thread permite a un programador u herramienta de monitorización consultar la fase actual del ciclo de vida de un hilo?
> - a. getPhase()
> - b. isAlive()
> - c. getStatus()
> - d. getState()

> [!success]- Respuesta
>
> - d. ✅ getState()
>
> *Por qué:* `getState()` devuelve un valor de `Thread.State`. `isAlive()` solo dice si está vivo (sí/no), no la fase concreta. [[03 - Gestión de hilos#3.2 La clase Thread|Ver 3.2 · La clase Thread]]

> [!question] P41 · Nombre por defecto
> Si no se le asigna de forma explícita un nombre a un hilo al momento de crearlo, ¿qué formato por defecto le otorga la Máquina Virtual de Java?
> - a. Process-XX
> - b. Thread-XX
> - c. JavaThread-XX
> - d. Worker-XX

> [!success]- Respuesta
>
> - b. ✅ Thread-XX
>
> *Por qué:* La JVM nombra los hilos `Thread-0`, `Thread-1`... si no se les da nombre. [[03 - Gestión de hilos#3.2 La clase Thread|Ver 3.2 · La clase Thread]]

> [!question] P42 · Coste de CPU con muchos hilos
> Además del consumo de memoria para la pila, ¿cuál es el principal coste a nivel de CPU derivado de mantener un elevado número de hilos alternando su ejecución?
> - a. La sobrecarga generada por los cambios de contexto (context switching).
> - b. La recompilación en tiempo real del código nativo en el entorno de ejecución.
> - c. El bloqueo de hilos por cerrojos de sincronización dentro de la clase System.
> - d. El tiempo dedicado a la recolección de basura (garbage collection) de los objetos nativos.

> [!success]- Respuesta
>
> - a. ✅ La sobrecarga generada por los cambios de contexto (context switching).
>
> *Por qué:* Cada cambio entre hilos obliga a guardar y restaurar contexto: con muchos hilos la sobrecarga de *context switching* se dispara. [[03 - Gestión de hilos#3.2 La clase Thread|Ver 3.2 · La clase Thread]]

> [!question] P43 · Hilos Java y nativos
> ¿Cómo se estructuran técnicamente los hilos de Java con relación a los hilos nativos del sistema operativo anfitrión?
> - a. Como subprocesos independientes aislados dentro de su propio espacio de memoria física.
> - b. Como simulaciones virtuales completamente aisladas que no consumen hilos del SO.
> - c. Como archivos ejecutables temporales creados en disco por la JVM durante la ejecución.
> - d. Como un envoltorio ligero (thin wrapper) alrededor de los hilos nativos del sistema operativo.

> [!success]- Respuesta
>
> - d. ✅ Como un envoltorio ligero (thin wrapper) alrededor de los hilos nativos del sistema operativo.
>
> *Por qué:* Cada hilo de plataforma de Java es un *thin wrapper* sobre un hilo nativo del SO, por eso el límite de hilos lo pone el SO. [[03 - Gestión de hilos#3.2 La clase Thread|Ver 3.2 · La clase Thread]]

> [!question] P44 · Segundo start()
> Si se intenta invocar por segunda vez el método start() en un objeto de la clase Thread que ya ha finalizado su ejecución, el entorno de ejecución de Java lanzará una excepción de tipo `______` .

> [!success]- Respuesta
>
> ✅ `IllegalThreadStateException`
>
> *Por qué:* `start()` solo es válido en estado NEW. [[03 - Gestión de hilos#3.2 La clase Thread|Ver 3.2 · La clase Thread]]

> [!question] P45 · Sustituto de getId()
> A partir de Java 19, el método getId() de la clase Thread fue marcado como obsoleto, recomendándose en su lugar el uso del nuevo método `______` para obtener el identificador numérico del hilo.

> [!success]- Respuesta
>
> ✅ `threadId()`
>
> *Por qué:* Desde Java 19 `getId()` está obsoleto y se usa `threadId()`. [[03 - Gestión de hilos#3.2 La clase Thread|Ver 3.2 · La clase Thread]]

> [!question] P46 · Prefijo del nombre por defecto
> Si no se especifica un nombre explícito en el constructor de un hilo, la JVM genera automáticamente un nombre por defecto compuesto por el prefijo `______` seguido de un identificador numérico secuencial.

> [!success]- Respuesta
>
> ✅ `Thread-`
>
> *Por qué:* Los nombres automáticos son `Thread-0`, `Thread-1`... [[03 - Gestión de hilos#3.2 La clase Thread|Ver 3.2 · La clase Thread]]

> [!question] P47 · Memoria de la pila
> La huella de memoria (memory footprint) estimada que requiere cada hilo nativo en Java para su pila de ejecución privada, de forma independiente al heap, es de aproximadamente `______` MB.

> [!success]- Respuesta
>
> ✅ **2**
>
> *Por qué:* Los apuntes dan unos 2 MB por hilo, aparte del *heap*. [[03 - Gestión de hilos#3.2 La clase Thread|Ver 3.2 · La clase Thread]]

> [!question] P48 · Envoltorio ligero
> Los hilos de Java actúan como un envoltorio ligero o `______` alrededor de los hilos nativos gestionados por el sistema operativo anfitrión.

> [!success]- Respuesta
>
> ✅ *thin wrapper*
>
> *Por qué:* Los hilos de Java envuelven a los hilos nativos del SO. [[03 - Gestión de hilos#3.2 La clase Thread|Ver 3.2 · La clase Thread]]

> [!question] P49 · Método observacional del estado
> El estado actual del ciclo de vida de un hilo, representado por la enumeración Thread.State, puede ser consultado de forma puramente observacional mediante el método `______` .

> [!success]- Respuesta
>
> ✅ `getState()`
>
> *Por qué:* Devuelve el `Thread.State` actual sin modificar el hilo. [[03 - Gestión de hilos#3.2 La clase Thread|Ver 3.2 · La clase Thread]]

> [!question] P50 · Crear hilos sin límite
> Cuando un programa crea hilos indefinidamente hasta agotar la capacidad de memoria reservada para sus pilas de ejecución, la JVM se detiene lanzando un error de tipo `______` .

> [!success]- Respuesta
>
> ✅ `OutOfMemoryError`
>
> *Por qué:* Cuando no queda memoria para las pilas de nuevos hilos, la JVM lanza `OutOfMemoryError` (proyecto `ThreadLimitTest` de los apuntes). [[03 - Gestión de hilos#3.2 La clase Thread|Ver 3.2 · La clase Thread]]

> [!question] P51 · Método con la tarea
> El código que contiene la lógica o tarea que el hilo debe ejecutar de forma concurrente con el resto del programa debe implementarse sobrescribiendo el método `______` .

> [!success]- Respuesta
>
> ✅ `run()`
>
> *Por qué:* Es el método que contiene el código que ejecuta el hilo. [[03 - Gestión de hilos#3.2 La clase Thread|Ver 3.2 · La clase Thread]]

> [!question] P52 · Pila de llamadas
> Cada hilo de ejecución en la JVM gestiona de manera independiente su propia pila de llamadas, conocida conceptualmente en inglés como `______` .

> [!success]- Respuesta
>
> ✅ *call stack*
>
> *Por qué:* Cada hilo tiene su propia pila de llamadas (*call stack*) con sus variables locales. [[03 - Gestión de hilos#3.2 La clase Thread|Ver 3.2 · La clase Thread]]

> [!question] P53 · Registrar el hilo en el SO
> Para que el sistema operativo registre efectivamente un nuevo hilo y la JVM invoque asíncronamente su método run(), es indispensable llamar previamente al método `______` .

> [!success]- Respuesta
>
> ✅ `start()`
>
> *Por qué:* Sin `start()` no hay hilo nativo; `run()` no se ejecuta en paralelo. [[03 - Gestión de hilos#3.2 La clase Thread|Ver 3.2 · La clase Thread]]

> [!question] P54 · Orden no determinista
> En programas multihilo, el orden exacto de ejecución de los hilos no es determinista debido a que la planificación depende directamente del `______` del sistema operativo y de la JVM.

> [!success]- Respuesta
>
> ✅ **planificador (*scheduler*)**
>
> *Por qué:* Qué hilo corre y cuándo lo decide el planificador del SO/JVM, por eso el orden cambia entre ejecuciones. [[03 - Gestión de hilos#3.2 La clase Thread|Ver 3.2 · La clase Thread]]

#### Cuestionario 3-3 · 3.3 La interfaz Runnable

> [!question] P55 · Tarea con resultado
> ¿Qué interfaz alternativa a Runnable permite definir tareas que devuelven un resultado y pueden lanzar excepciones comprobadas (checked exceptions)?
> - a. RunnableResult
> - b. UncaughtExceptionHandler
> - c. ProcessBuilder
> - d. Callable

> [!success]- Respuesta
>
> - d. ✅ Callable
>
> *Por qué:* `Callable<V>` define `V call() throws Exception`: devuelve resultado y puede lanzar excepciones comprobadas, a diferencia de `Runnable`. [[03 - Gestión de hilos#3.3 La interfaz Runnable|Ver 3.3 · La interfaz Runnable]]

> [!question] P56 · Interfaz con un único método
> Dado que la interfaz Runnable posee un único método abstracto, se clasifica en Java como una interfaz `______` , lo que permite representarla mediante expresiones lambda a partir de Java 8.

> [!success]- Respuesta
>
> ✅ **funcional**
>
> *Por qué:* Una interfaz con un solo método abstracto es funcional y se puede implementar con una lambda. [[03 - Gestión de hilos#3.3 La interfaz Runnable|Ver 3.3 · La interfaz Runnable]]

> [!question] P57 · Pasar argumentos a un Runnable
> El paso de argumentos a una tarea concurrente implementada mediante Runnable debe realizarse a través del `______` de la clase o mediante métodos setter.

> [!success]- Respuesta
>
> ✅ **constructor**
>
> *Por qué:* Los datos se pasan por el constructor (o *setters*) y se guardan en atributos, porque `run()` no recibe parámetros. [[03 - Gestión de hilos#3.3 La interfaz Runnable|Ver 3.3 · La interfaz Runnable]]

> [!question] P58 · Lambdas sin atributos
> Debido a que las expresiones lambda son funciones anónimas que no poseen atributos ni `______` , resultan incompatibles con el paso de argumentos mediante setters o parámetros de inicialización.

> [!success]- Respuesta
>
> ✅ **constructores**
>
> *Por qué:* Una lambda es una función anónima: no tiene ni atributos ni constructores, así que no admite *setters* ni parámetros de inicialización. [[03 - Gestión de hilos#3.3 La interfaz Runnable|Ver 3.3 · La interfaz Runnable]]

> [!question] P59 · Otro uso de Runnable
> ¿Además de la clase Thread, con qué otro componente avanzado de la API de concurrencia de Java se utilizan habitualmente los objetos Runnable?
> - a. Con los ejecutores (framework Executors).
> - b. Exclusivamente con la clase ProcessBuilder.
> - c. Con objetos de la clase InputStreamWriter.
> - d. Únicamente con la clase java.awt.Desktop.

> [!success]- Respuesta
>
> - a. ✅ Con los ejecutores (framework Executors).
>
> *Por qué:* Los `Runnable` se envían también a los ejecutores (`Executor`/`ExecutorService`), no solo a `Thread`. [[03 - Gestión de hilos#3.3 La interfaz Runnable|Ver 3.3 · La interfaz Runnable]]

> [!question] P60 · Thread y Runnable
> ¿Cuál es la relación jerárquica existente entre la clase Thread y la interfaz Runnable?
> - a. La clase Thread implementa directamente la interfaz Runnable.
> - b. La clase Thread y Runnable no tienen ninguna relación en la API de Java.
> - c. La interfaz Runnable extiende de la clase Thread.
> - d. Runnable es una subclase abstracta que hereda de Thread.

> [!success]- Respuesta
>
> - a. ✅ La clase Thread implementa directamente la interfaz Runnable.
>
> *Por qué:* `Thread implements Runnable`, por eso tiene un método `run()`. [[03 - Gestión de hilos#3.3 La interfaz Runnable|Ver 3.3 · La interfaz Runnable]]

> [!question] P61 · Iniciar un Runnable
> Dado que la interfaz Runnable solo define el código a ejecutar, para iniciar la ejecución en un nuevo hilo es necesario asociarla a un objeto Thread e invocar el método `______` () de dicho hilo.

> [!success]- Respuesta
>
> ✅ `start`
>
> *Por qué:* Se pasa el `Runnable` a un `Thread` y se llama a `start()` del hilo. [[03 - Gestión de hilos#3.3 La interfaz Runnable|Ver 3.3 · La interfaz Runnable]]

> [!question] P62 · Checked exceptions en run()
> Dado que el método run() de Runnable no incluye la cláusula throws, cualquier checked exception que pueda ocurrir dentro de él debe ser obligatoriamente gestionada con un bloque `______`

> [!success]- Respuesta
>
> ✅ `try-catch`
>
> *Por qué:* Como `run()` no declara `throws`, las excepciones comprobadas deben capturarse dentro con `try-catch`. [[03 - Gestión de hilos#3.3 La interfaz Runnable|Ver 3.3 · La interfaz Runnable]]

> [!question] P63 · run() no devuelve valor
> ¿Por qué el método run() de la interfaz Runnable no puede devolver directamente el resultado de una operación al hilo llamador?
> - a. Porque su tipo de retorno está explícitamente definido como void.
> - b. Porque Java impide la lectura de memoria entre hilos por razones de seguridad.
> - c. Porque requiere obligatoriamente una llamada a System.exit() para devolver datos.
> - d. Porque el hilo siempre se destruye antes de que el método pueda calcular el valor.

> [!success]- Respuesta
>
> - a. ✅ Porque su tipo de retorno está explícitamente definido como void.
>
> *Por qué:* Su firma es `void run()`; no hay forma de hacer `return valor`. [[03 - Gestión de hilos#3.3 La interfaz Runnable|Ver 3.3 · La interfaz Runnable]]

> [!question] P64 · Otra API que usa Runnable
> Una de las grandes ventajas de Runnable es que sus instancias no solo sirven para la clase Thread, sino también para otras APIs de Java como los `______` , que gestionan conjuntos o pools de hilos.

> [!success]- Respuesta
>
> ✅ **ejecutores (*executors*)**
>
> *Por qué:* Los ejecutores gestionan *pools* de hilos y aceptan `Runnable` como tareas. [[03 - Gestión de hilos#3.3 La interfaz Runnable|Ver 3.3 · La interfaz Runnable]]

> [!question] P65 · Separar tarea y ejecución
> ¿Cuál es una ventaja clave de la separación conceptual entre la tarea (Runnable) y el mecanismo de ejecución (Thread)?
> - a. Garantiza que la ejecución de la aplicación sea estrictamente determinista.
> - b. Elimina la necesidad de capturar excepciones en el código Java.
> - c. Evita el uso de memoria en el heap para la asignación de objetos.
> - d. Desacopla la lógica de negocio de la gestión de hilos y recursos de ejecución.

> [!success]- Respuesta
>
> - d. ✅ Desacopla la lógica de negocio de la gestión de hilos y recursos de ejecución.
>
> *Por qué:* Separar el qué (`Runnable`) del cómo (`Thread`, ejecutor) desacopla la lógica de negocio de la gestión de hilos. No hace la ejecución determinista ni elimina excepciones. [[03 - Gestión de hilos#3.3 La interfaz Runnable|Ver 3.3 · La interfaz Runnable]]

> [!question] P66 · Recuperar un valor de un Runnable
> Si se desea recuperar un valor calculado por una tarea Runnable después de que su hilo finalice, ¿qué técnica se puede implementar en la clase de la tarea?
> - a. Recoger el objeto devuelto automáticamente por el método Thread.start().
> - b. Almacenar el resultado en un atributo de la clase Runnable y consultarlo con un getter tras sincronizar con join().
> - c. Pasar una variable por referencia en los parámetros del método run().
> - d. Hacer un return del resultado al término del método run().

> [!success]- Respuesta
>
> - b. ✅ Almacenar el resultado en un atributo de la clase Runnable y consultarlo con un getter tras sincronizar con join().
>
> *Por qué:* Se guarda el resultado en un atributo, se espera al hilo con `join()` y se lee con un *getter*. `start()` no devuelve nada y `run()` es `void`. [[03 - Gestión de hilos#3.3 La interfaz Runnable|Ver 3.3 · La interfaz Runnable]]

> [!question] P67 · Interfaz que retorna resultado
> A diferencia de Runnable, cuyo método run() no devuelve ningún valor, la interfaz `______` permite definir tareas concurrentes que sí pueden retornar un resultado (utilizable mediante ejecutores).

> [!success]- Respuesta
>
> ✅ `Callable`
>
> *Por qué:* `Callable<V>` devuelve un valor desde `call()` y se usa con ejecutores (`submit` → `Future`). [[03 - Gestión de hilos#3.3 La interfaz Runnable|Ver 3.3 · La interfaz Runnable]]

> [!question] P68 · Interfaz que implementa Thread
> La propia clase Thread implementa la interfaz `______` , motivo por el cual dispone de forma heredada del método run().

> [!success]- Respuesta
>
> ✅ `Runnable`
>
> *Por qué:* `Thread` implementa `Runnable`; de ahí su `run()`. [[03 - Gestión de hilos#3.3 La interfaz Runnable|Ver 3.3 · La interfaz Runnable]]

> [!question] P69 · Limitación de extends Thread
> ¿Cuál es la principal limitación del diseño al crear hilos de ejecución mediante la herencia directa de la clase Thread en Java?
> - a. No permite declarar atributos o variables privadas dentro de la clase de hilo.
> - b. Inhabilita el uso de métodos de sincronización y control como join() o sleep().
> - c. Impide que la clase extienda cualquier otra clase base debido a la restricción de herencia única en Java.
> - d. Obliga a implementar la interfaz Callable de forma explícita.

> [!success]- Respuesta
>
> - c. ✅ Impide que la clase extienda cualquier otra clase base debido a la restricción de herencia única en Java.
>
> *Por qué:* Java tiene herencia simple: si la clase extiende `Thread` ya no puede extender otra. [[03 - Gestión de hilos#3.3 La interfaz Runnable|Ver 3.3 · La interfaz Runnable]]

> [!question] P70 · Forma recomendada de definir tareas
> La restricción de herencia única en Java impide que una clase que extiende de Thread pueda heredar de otra clase base, motivo por el cual la forma recomendada e idiomática para definir tareas concurrentes consiste en implementar la interfaz `______`

> [!success]- Respuesta
>
> ✅ `Runnable`
>
> *Por qué:* Implementar `Runnable` deja libre la herencia y separa tarea y mecanismo de ejecución. [[03 - Gestión de hilos#3.3 La interfaz Runnable|Ver 3.3 · La interfaz Runnable]]

> [!question] P71 · Objeto compartido con resultados
> Cuando se utiliza un objeto compartido entre el hilo principal y un Runnable para intercambiar resultados, es necesario emplear mecanismos de `______` adecuados para evitar problemas de concurrencia.

> [!success]- Respuesta
>
> ✅ **sincronización**
>
> *Por qué:* Si dos hilos comparten un objeto, hacen falta mecanismos de sincronización (p. ej. `join()`, `synchronized`) para evitar problemas de concurrencia. [[03 - Gestión de hilos#3.3 La interfaz Runnable|Ver 3.3 · La interfaz Runnable]]

> [!question] P72 · Hilo que ejecuta el Runnable
> ¿Qué método estático permite obtener una referencia al hilo que está ejecutando en ese instante el código de un Runnable?
> - a. Thread.getCurrentInstance()
> - b. Thread.getMainThread()
> - c. Runnable.getExecutingThread()
> - d. Thread.currentThread()

> [!success]- Respuesta
>
> - d. ✅ Thread.currentThread()
>
> *Por qué:* `Thread.currentThread()` es el método estático correcto; los demás no existen. [[03 - Gestión de hilos#3.3 La interfaz Runnable|Ver 3.3 · La interfaz Runnable]]

> [!question] P73 · Lambdas y argumentos
> ¿Por qué el uso directo de expresiones lambda para crear Runnables no es adecuado cuando la tarea requiere recibir argumentos dinámicos a través de un constructor?
> - a. Porque el compilador de Java prohíbe el uso de variables locales dentro de una expresión lambda.
> - b. Porque las expresiones lambda representan funciones anónimas y carecen de constructores y atributos explícitos.
> - c. Porque las lambdas obligan a que el hilo devuelva un valor de tipo Future.
> - d. Porque las expresiones lambda no se pueden ejecutar en un objeto Thread.

> [!success]- Respuesta
>
> - b. ✅ Porque las expresiones lambda representan funciones anónimas y carecen de constructores y atributos explícitos.
>
> *Por qué:* Una lambda es una función anónima sin constructor ni atributos, así que no puede recibir argumentos por constructor. Sí puede usar variables locales efectivamente finales (a falsa). [[03 - Gestión de hilos#3.3 La interfaz Runnable|Ver 3.3 · La interfaz Runnable]]

> [!question] P74 · Referencia al hilo desde run()
> Para obtener una referencia al objeto Thread desde el interior del método run() de una clase que implementa Runnable, se debe invocar el método estático `______`

> [!success]- Respuesta
>
> ✅ `Thread.currentThread()`
>
> *Por qué:* Devuelve el `Thread` que está ejecutando ese código. [[03 - Gestión de hilos#3.3 La interfaz Runnable|Ver 3.3 · La interfaz Runnable]]

> [!question] P75 · Hilo que ejecuta main()
> En el contexto de la ejecución del programa, ¿cómo se llama el hilo predeterminado en el que la JVM comienza a ejecutar el método main()?
> - a. UI-Thread
> - b. Master
> - c. Thread-0
> - d. main

> [!success]- Respuesta
>
> - d. ✅ main
>
> *Por qué:* La JVM arranca el programa en el hilo llamado `main`. [[03 - Gestión de hilos#3.3 La interfaz Runnable|Ver 3.3 · La interfaz Runnable]]

> [!question] P76 · run() sin throws Exception
> ¿Por qué el método run() de una clase que implementa Runnable no puede declarar una cláusula 'throws Exception' en su firma?
> - a. Porque las excepciones en hilos secundarios se redirigen automáticamente al hilo main en tiempo de compilación.
> - b. Porque la palabra clave throws solo está permitida en clases abstractas.
> - c. Porque Java prohíbe el lanzamiento de cualquier tipo de excepción dentro de programas multihilo.
> - d. Porque la firma original del método en la interfaz Runnable no incluye la cláusula throws, y las reglas de sobrescritura de Java lo prohíben.

> [!success]- Respuesta
>
> - d. ✅ Porque la firma original del método en la interfaz Runnable no incluye la cláusula throws, y las reglas de sobrescritura de Java lo prohíben.
>
> *Por qué:* Al sobrescribir no se pueden añadir excepciones comprobadas que el método original (`void run()` de `Runnable`) no declara. [[03 - Gestión de hilos#3.3 La interfaz Runnable|Ver 3.3 · La interfaz Runnable]]

> [!question] P77 · Quién llama a start()
> Al ejecutar la instrucción new Thread(new MyRunnable()).start() desde el hilo main, ¿cuál hilo efectúa la llamada al método start()?
> - a. El hilo de la interfaz de usuario de forma obligatoria.
> - b. El hilo del recolector de basura de la JVM.
> - c. El hilo main (hilo creador u originador).
> - d. El nuevo hilo secundario recién creado.

> [!success]- Respuesta
>
> - c. ✅ El hilo main (hilo creador u originador).
>
> *Por qué:* `start()` lo ejecuta el hilo que escribe esa instrucción, el `main`; el hilo nuevo es el que ejecuta `run()`. [[03 - Gestión de hilos#3.3 La interfaz Runnable|Ver 3.3 · La interfaz Runnable]]

> [!question] P78 · Firma de Runnable
> ¿Cuál es la firma exacta del único método abstracto definido en la interfaz Runnable?
> - a. void run()
> - b. Object run() throws Exception
> - c. boolean start()
> - d. void execute()

> [!success]- Respuesta
>
> - a. ✅ void run()
>
> *Por qué:* `public abstract void run()`, sin parámetros, sin retorno y sin `throws`. [[03 - Gestión de hilos#3.3 La interfaz Runnable|Ver 3.3 · La interfaz Runnable]]

> [!question] P79 · Argumentos para un Runnable
> ¿De qué manera se deben pasar argumentos a una tarea concurrente definida en una clase personalizada que implementa Runnable?
> - a. Pasándolos directamente como argumentos dentro del método run(Object... args).
> - b. A través del constructor o métodos setter de la clase implementadora, almacenándolos en sus atributos.
> - c. Definiéndolos como propiedades globales en System.setProperty().
> - d. Invocando la sobrecarga del método Thread.start(Object data).

> [!success]- Respuesta
>
> - b. ✅ A través del constructor o métodos setter de la clase implementadora, almacenándolos en sus atributos.
>
> *Por qué:* Por constructor o *setters*, guardándolos en atributos. `run()` no admite parámetros y `start()` no tiene sobrecarga con datos. [[03 - Gestión de hilos#3.3 La interfaz Runnable|Ver 3.3 · La interfaz Runnable]]

> [!question] P80 · Método de Runnable
> El único método abstracto definido en la interfaz Runnable, cuyo tipo de retorno es void, se denomina `______` ().

> [!success]- Respuesta
>
> ✅ `run`
>
> *Por qué:* Es el único método abstracto: `void run()`. [[03 - Gestión de hilos#3.3 La interfaz Runnable|Ver 3.3 · La interfaz Runnable]]

> [!question] P81 · Clase que ya hereda de otra
> Si una clase de la aplicación ya extiende de una clase base (por ejemplo, una clase de modelo o UI), ¿cómo puede ejecutar su código de forma concurrente?
> - a. Modificando la clase base para que herede de java.io.Serializable.
> - b. Implementando la interfaz Runnable e instanciando un objeto Thread pasando dicha clase como parámetro.
> - c. Sobrescribiendo el método estático Thread.start() dentro de la clase base.
> - d. Utilizando la sintaxis extends Thread, Runnable para heredar de ambos tipos.

> [!success]- Respuesta
>
> - b. ✅ Implementando la interfaz Runnable e instanciando un objeto Thread pasando dicha clase como parámetro.
>
> *Por qué:* Se implementa `Runnable` y se pasa la instancia a `new Thread(...)`. Java no permite `extends Thread, Runnable`. [[03 - Gestión de hilos#3.3 La interfaz Runnable|Ver 3.3 · La interfaz Runnable]]

> [!question] P82 · Esperar antes de leer el resultado
> Si se define un atributo en la clase que implementa Runnable para almacenar el resultado de un cálculo, el hilo principal puede esperar a que la tarea finalice llamando al método `______` () de la clase Thread antes de leer dicho resultado.

> [!success]- Respuesta
>
> ✅ `join`
>
> *Por qué:* `hilo.join()` garantiza que la tarea ha terminado antes de leer el atributo con el resultado. [[03 - Gestión de hilos#3.3 La interfaz Runnable|Ver 3.3 · La interfaz Runnable]]

> [!question] P83 · Runnable sin Thread
> ¿Qué ocurre si se instancia una clase que implementa Runnable pero no se asocia a un objeto Thread?
> - a. Se lanza una excepción de tipo IllegalStateException inmediatamente.
> - b. El método run() se ejecuta de forma asíncrona automáticamente.
> - c. La JVM crea automáticamente un hilo secundario en segundo plano al llamar al constructor.
> - d. No se crea ni se gestiona ningún hilo de ejecución en el sistema operativo.

> [!success]- Respuesta
>
> - d. ✅ No se crea ni se gestiona ningún hilo de ejecución en el sistema operativo.
>
> *Por qué:* Un `Runnable` es solo un objeto con código; si no se pasa a un `Thread` (o ejecutor) no se crea ningún hilo. [[03 - Gestión de hilos#3.3 La interfaz Runnable|Ver 3.3 · La interfaz Runnable]]

> [!question] P84 · Constructor con tarea y nombre
> ¿Qué constructor sobrecargado de Thread permite establecer simultáneamente la tarea Runnable y un nombre personalizado para el hilo?
> - a. Thread(Runnable target, String name)
> - b. Thread(Runnable target, int priority)
> - c. Thread(ThreadGroup group, String name)
> - d. Thread(String name, Callable task)

> [!success]- Respuesta
>
> - a. ✅ Thread(Runnable target, String name)
>
> *Por qué:* `Thread(Runnable target, String name)`. No hay constructor con prioridad ni con `Callable`. [[03 - Gestión de hilos#3.3 La interfaz Runnable|Ver 3.3 · La interfaz Runnable]]

#### Cuestionario 3-4 · 3.4 Prioridad de los hilos

> [!question] P85 · Prioridades 6 y 8 en Windows
> Supongamos dos hilos en Windows con prioridades asignadas de 6 y 8. ¿Por qué es probable que funcionen sin diferencias perceptibles de rendimiento?
> - a. Porque la JVM ejecuta los hilos en un solo núcleo de forma estrictamente secuencial.
> - b. Porque ambas prioridades de Java suelen traducirse al mismo nivel de prioridad nativo de Windows.
> - c. Porque Windows restablece automáticamente cualquier prioridad asignada a un valor fijo de 5.
> - d. Porque los valores de prioridad pares son ignorados por el motor de la JVM en Windows.

> [!success]- Respuesta
>
> - b. ✅ Porque ambas prioridades de Java suelen traducirse al mismo nivel de prioridad nativo de Windows.
>
> *Por qué:* Windows tiene pocos niveles nativos y agrupa varias prioridades de Java en el mismo nivel, así que 6 y 8 pueden acabar igual. [[03 - Gestión de hilos#3.4 Prioridad de los hilos|Ver 3.4 · Prioridad de los hilos]]

> [!question] P86 · Riesgo de tocar prioridades
> ¿Qué riesgo de concurrencia se incrementa si se alteran las prioridades de los hilos de forma indiscriminada dentro de una aplicación?
> - a. Inanición (starvation).
> - b. Desbordamiento de la pila (StackOverflowError).
> - c. Interbloqueo (deadlock).
> - d. Condición de carrera (race condition).

> [!success]- Respuesta
>
> - a. ✅ Inanición (starvation).
>
> *Por qué:* Si los hilos de alta prioridad acaparan la CPU, los de baja pueden no ejecutarse nunca: inanición. [[03 - Gestión de hilos#3.4 Prioridad de los hilos|Ver 3.4 · Prioridad de los hilos]]

> [!question] P87 · Traduce prioridades al SO
> El componente del entorno de Java encargada de traducir la prioridad de los hilos de Java a los niveles de prioridad nativos del sistema operativo es la `______`

> [!success]- Respuesta
>
> ✅ **JVM (Máquina Virtual de Java)**
>
> *Por qué:* La JVM mapea la escala 1–10 de Java a los niveles nativos del SO. [[03 - Gestión de hilos#3.4 Prioridad de los hilos|Ver 3.4 · Prioridad de los hilos]]

> [!question] P88 · Prioridades no deterministas
> ¿Por qué se afirma que el mecanismo de prioridades de hilos en Java es 'no determinista'?
> - a. Porque la prioridad asignada a un hilo varía automáticamente durante su ejecución.
> - b. Porque el valor de la prioridad solo es válido en equipos con un único núcleo de procesamiento.
> - c. Porque la JVM desconoce la prioridad de un hilo hasta que este completa su método run().
> - d. Porque el orden final depende del planificador del SO y de las condiciones del hardware en cada ejecución.

> [!success]- Respuesta
>
> - a. ✅ Porque la prioridad asignada a un hilo varía automáticamente durante su ejecución.
>
> *Por qué:* El resultado depende del planificador del SO y del hardware en cada ejecución, no solo del número asignado. [[03 - Gestión de hilos#3.4 Prioridad de los hilos|Ver 3.4 · Prioridad de los hilos]]

> [!question] P89 · A antes que B
> Si un programa requiere que la Tarea A se ejecute de forma estrictamente previa a la Tarea B, ¿cuál es la solución correcta?
> - a. Usar herramientas de sincronización o invocar join() en lugar de cambiar prioridades.
> - b. Pausar la Tarea B con un valor arbitrario en Thread.sleep().
> - c. Asignar prioridad 10 a la Tarea A y prioridad 1 a la Tarea B.
> - d. Invocar yield() repetidamente en la Tarea B hasta que termine la Tarea A.

> [!success]- Respuesta
>
> - a. ✅ Usar herramientas de sincronización o invocar join() en lugar de cambiar prioridades.
>
> *Por qué:* El orden se garantiza con sincronización (p. ej. `join()`), nunca con prioridades, `sleep()` o `yield()`, que no dan garantías. [[03 - Gestión de hilos#3.4 Prioridad de los hilos|Ver 3.4 · Prioridad de los hilos]]

> [!question] P90 · Rango de prioridades
> ¿Cuál es el rango explícito de valores enteros permitidos para configurar la prioridad de un hilo en Java mediante el método setPriority(int)?
> - a. De 1 a 10, donde 1 es la prioridad mínima y 10 la máxima.
> - b. De 1 a 5, siendo 5 el nivel asignado por defecto.
> - c. De -5 a 5, representando la desviación respecto a la prioridad normal.
> - d. De 0 a 10, donde 0 indica la prioridad más baja.

> [!success]- Respuesta
>
> - a. ✅ De 1 a 10, donde 1 es la prioridad mínima y 10 la máxima.
>
> *Por qué:* De `MIN_PRIORITY` (1) a `MAX_PRIORITY` (10); la normal es 5. Fuera de rango lanza `IllegalArgumentException`. [[03 - Gestión de hilos#3.4 Prioridad de los hilos|Ver 3.4 · Prioridad de los hilos]]

> [!question] P91 · Hilos de baja prioridad
> La modificación indiscriminada de prioridades en una aplicación multihilo aumenta el riesgo de que los hilos de menor prioridad sufran de `______` , impidiendo que completen sus tareas.

> [!success]- Respuesta
>
> ✅ **inanición (*starvation*)**
>
> *Por qué:* Pueden quedarse sin CPU de forma indefinida si los de alta prioridad la monopolizan. [[03 - Gestión de hilos#3.4 Prioridad de los hilos|Ver 3.4 · Prioridad de los hilos]]

> [!question] P92 · Windows vs POSIX
> ¿En qué se diferencia el comportamiento del mapeo de prioridades de hilos en Windows respecto a sistemas POSIX como Linux o macOS?
> - a. Linux colapsa todas las prioridades en un único nivel NORMAL sin distinción.
> - b. Windows realiza un mapeo más grueso, concentrando el rango 1-10 en pocos niveles nativos.
> - c. Windows impide modificar las prioridades desde la JVM lanzando una excepción de seguridad.
> - d. Windows ignora por completo la escala de prioridades de Java y Linux la aplica en tiempo real.

> [!success]- Respuesta
>
> - b. ✅ Windows realiza un mapeo más grueso, concentrando el rango 1-10 en pocos niveles nativos.
>
> *Por qué:* Windows hace un mapeo grueso: agrupa el rango 1–10 en pocos niveles nativos. Ni Linux colapsa todo ni Windows lanza excepciones. [[03 - Gestión de hilos#3.4 Prioridad de los hilos|Ver 3.4 · Prioridad de los hilos]]

> [!question] P93 · Interpretación de setPriority()
> ¿Cómo interpreta el planificador (scheduler) del sistema operativo la llamada al método setPriority(int) realizada en Java?
> - a. Como una reorganización estricta administrada únicamente en la memoria de la JVM.
> - b. Como una sugerencia orientativa que el SO decide cómo aplicar.
> - c. Como una orden imperativa y de cumplimiento estricto para la CPU.
> - d. Como una instrucción que congela de inmediato a los hilos de menor prioridad.

> [!success]- Respuesta
>
> - b. ✅ Como una sugerencia orientativa que el SO decide cómo aplicar.
>
> *Por qué:* Es una sugerencia; el SO decide cómo aplicarla. No es una orden ni congela hilos. [[03 - Gestión de hilos#3.4 Prioridad de los hilos|Ver 3.4 · Prioridad de los hilos]]

> [!question] P94 · Prioridad de una tarea de fondo
> Si un hilo realiza una tarea secundaria en segundo plano (como el guardado automático), ¿cuál es la recomendación adecuada sobre su prioridad?
> - a. Asignar Thread.MAX_PRIORITY para terminar la tarea lo más rápido posible.
> - b. Asignar el valor 0 para congelar su ejecución hasta que la CPU esté libre.
> - c. Asignar prioridades bajas o Thread.MIN_PRIORITY para dar preferencia a la interfaz.
> - d. Ejecutar la tarea directamente en el hilo de la interfaz de usuario.

> [!success]- Respuesta
>
> - c. ✅ Asignar prioridades bajas o Thread.MIN_PRIORITY para dar preferencia a la interfaz.
>
> *Por qué:* Las tareas secundarias (guardado automático...) van con prioridad baja para no restar respuesta a la interfaz. El 0 no es válido. [[03 - Gestión de hilos#3.4 Prioridad de los hilos|Ver 3.4 · Prioridad de los hilos]]

> [!question] P95 · Uso correcto de la prioridad
> ¿Cuál de las siguientes opciones describe el uso correcto del atributo de prioridad en la programación multihilo en Java?
> - a. Es el mecanismo estándar para evitar condiciones de carrera en variables compartidas.
> - b. Es una propiedad que solo puede modificarse si el hilo está en estado TERMINATED.
> - c. Es una herramienta que garantiza la finalización de hilos secundarios antes de terminar el hilo main.
> - d. Es una orientación al planificador sobre la importancia relativa de las tareas.

> [!success]- Respuesta
>
> - d. ✅ Es una orientación al planificador sobre la importancia relativa de las tareas.
>
> *Por qué:* Es una orientación al planificador sobre la importancia relativa de las tareas; no sincroniza ni garantiza orden. [[03 - Gestión de hilos#3.4 Prioridad de los hilos|Ver 3.4 · Prioridad de los hilos]]

> [!question] P96 · Prioridad por defecto
> La constante estática de la clase Thread que representa la prioridad por defecto asignada automáticamente a un hilo si no se especifica otra es `______`

> [!success]- Respuesta
>
> ✅ `Thread.NORM_PRIORITY`
>
> *Por qué:* Vale 5 (en realidad, el hilo hereda la del hilo creador, que normalmente es 5). [[03 - Gestión de hilos#3.4 Prioridad de los hilos|Ver 3.4 · Prioridad de los hilos]]

> [!question] P97 · Prioridades ignoradas
> ¿En qué entorno o plataforma el cambio de prioridades indicado desde Java podría ser completamente ignorado por el sistema operativo?
> - a. En aplicaciones que crean más de 10 hilos en paralelo.
> - b. Únicamente cuando el programa se ejecuta sobre una JVM de 32 bits.
> - c. En ciertas plataformas embebidas o sistemas en tiempo real que restringen la alteración de prioridades.
> - d. En todas las distribuciones modernas de Linux y macOS.

> [!success]- Respuesta
>
> - c. ✅ En ciertas plataformas embebidas o sistemas en tiempo real que restringen la alteración de prioridades.
>
> *Por qué:* Algunas plataformas embebidas o de tiempo real restringen cambiar prioridades y las ignoran. [[03 - Gestión de hilos#3.4 Prioridad de los hilos|Ver 3.4 · Prioridad de los hilos]]

> [!question] P98 · Coordinar en vez de priorizar
> Para asegurar el flujo correcto y la coordinación de un programa multihilo nunca deben usarse las prioridades, sino mecanismos explícitos de `______` como monitores o cerrojos.

> [!success]- Respuesta
>
> ✅ **sincronización**
>
> *Por qué:* El flujo correcto se asegura con monitores, cerrojos, `join()`..., nunca con prioridades. [[03 - Gestión de hilos#3.4 Prioridad de los hilos|Ver 3.4 · Prioridad de los hilos]]

> [!question] P99 · Prioridades y orden
> ¿Por qué no se deben utilizar las prioridades de los hilos para garantizar el orden de ejecución entre tareas dependientes?
> - a. Porque la planificación por prioridades es orientativa y no determinista.
> - b. Porque el valor de la prioridad cambia automáticamente tras cada ciclo de reloj.
> - c. Porque las prioridades solo se aplican a los hilos marcados como daemon.
> - d. Porque invocar setPriority bloquea permanentemente la ejecución del hilo principal.

> [!success]- Respuesta
>
> - a. ✅ Porque la planificación por prioridades es orientativa y no determinista.
>
> *Por qué:* La prioridad es orientativa y no determinista, así que no garantiza que una tarea vaya antes que otra. [[03 - Gestión de hilos#3.4 Prioridad de los hilos|Ver 3.4 · Prioridad de los hilos]]

> [!question] P100 · POSIX y prioridades
> ¿Cómo gestiona habitualmente un planificador de sistema operativo POSIX (Linux/macOS) los hilos con distintas prioridades de Java?
> - a. Asigna el 100% de la CPU al hilo de mayor prioridad hasta que finalice por completo.
> - b. Convierte los hilos de baja prioridad en procesos suspendidos permanentemente.
> - c. Ignora las prioridades y aplica estrictamente un algoritmo First-Come, First-Served.
> - d. Tiende a conceder más tiempo o frecuencia de CPU a los hilos con mayor prioridad.

> [!success]- Respuesta
>
> - d. ✅ Tiende a conceder más tiempo o frecuencia de CPU a los hilos con mayor prioridad.
>
> *Por qué:* Tiende a dar más tiempo o frecuencia de CPU a los hilos de mayor prioridad, sin exclusividad. [[03 - Gestión de hilos#3.4 Prioridad de los hilos|Ver 3.4 · Prioridad de los hilos]]

> [!question] P101 · Valor por defecto
> Si no se modifica explícitamente la prioridad de un hilo tras su creación, ¿qué valor numérico y constante le asigna la JVM por defecto?
> - a. Valor 1, correspondiente a la constante Thread.MIN_PRIORITY.
> - b. Valor 10, equivalente a Thread.MAX_PRIORITY.
> - c. Valor 5, correspondiente a la constante Thread.NORM_PRIORITY.
> - d. Valor 0, equivalente a Thread.MIN_PRIORITY.

> [!success]- Respuesta
>
> - c. ✅ Valor 5, correspondiente a la constante Thread.NORM_PRIORITY.
>
> *Por qué:* 5, `Thread.NORM_PRIORITY`. `MIN_PRIORITY` es 1, no 0. [[03 - Gestión de hilos#3.4 Prioridad de los hilos|Ver 3.4 · Prioridad de los hilos]]

> [!question] P102 · Destinatario de la prioridad
> La prioridad de un hilo en Java sirve como una orientación destinada al `______` de la JVM y del sistema operativo para determinar qué hilo debe ejecutarse cuando hay varios listos.

> [!success]- Respuesta
>
> ✅ **planificador (*scheduler*)**
>
> *Por qué:* La prioridad orienta al planificador para elegir entre varios hilos listos. [[03 - Gestión de hilos#3.4 Prioridad de los hilos|Ver 3.4 · Prioridad de los hilos]]

> [!question] P103 · Misma prioridad
> ¿Qué ocurre cuando dos hilos listos para ejecutarse tienen configurada la misma prioridad (por ejemplo, Thread.NORM_PRIORITY)?
> - a. El sistema entra en bloqueo por la imposibilidad de decidir qué hilo ejecutar.
> - b. El planificador del SO distribuye el tiempo de CPU entre ellos según sus propios criterios de tiempo compartido.
> - c. La JVM lanza una excepción de tipo IllegalThreadStateException.
> - d. Se finaliza uno de los dos hilos para evitar conflictos de concurrencia.

> [!success]- Respuesta
>
> - b. ✅ El planificador del SO distribuye el tiempo de CPU entre ellos según sus propios criterios de tiempo compartido.
>
> *Por qué:* El planificador reparte la CPU entre ellos con sus propios criterios de tiempo compartido; no pasa nada especial. [[03 - Gestión de hilos#3.4 Prioridad de los hilos|Ver 3.4 · Prioridad de los hilos]]

#### Cuestionario 3-6 · 3.6 Dormir un hilo

> [!question] P104 · sleep() con la interrupción activa
> ¿Qué ocurre si se invoca Thread.sleep(5000) en un hilo cuyo indicador de interrupción ya estaba en true antes de realizar la llamada?
> - a. Duerme durante los 5000 milisegundos normalmente y luego lanza la InterruptedException al despertar.
> - b. Ignora la interrupción previa y duerme placenteramente los 5000 milisegundos limpios de interrupción.
> - c. Lanza una excepción de tipo IllegalThreadStateException por inconsistencia de estado.
> - d. Lanza de forma inmediata la excepción InterruptedException sin llegar a suspender el hilo.

> [!success]- Respuesta
>
> - d. ✅ Lanza de forma inmediata la excepción InterruptedException sin llegar a suspender el hilo.
>
> *Por qué:* Si el indicador ya está a `true`, `sleep()` lanza `InterruptedException` en el acto, sin llegar a dormir (y limpia el indicador). [[03 - Gestión de hilos#3.6 Dormir un hilo|Ver 3.6 · Dormir un hilo]]

> [!question] P105 · Interrupción frente a sleep()
> ¿Por qué se dice que el mecanismo de interrupción al usar Thread.sleep() tiene 'prioridad' sobre la duración configurada?
> - a. Porque obliga al hilo principal a esperar a que el hilo secundario despierte.
> - b. Porque cambia la prioridad del hilo a Thread.MAX_PRIORITY de forma automática.
> - c. Porque la interrupción incrementa el valor del tiempo de sleep para evitar condiciones de carrera.
> - d. Porque si el hilo es interrumpido mientras duerme, se despierta de inmediato sin esperar a que expire el tiempo.

> [!success]- Respuesta
>
> - d. ✅ Porque si el hilo es interrumpido mientras duerme, se despierta de inmediato sin esperar a que expire el tiempo.
>
> *Por qué:* La interrupción despierta al hilo de inmediato (con `InterruptedException`) sin esperar a que se cumpla el tiempo. [[03 - Gestión de hilos#3.6 Dormir un hilo|Ver 3.6 · Dormir un hilo]]

> [!question] P106 · Flag tras InterruptedException
> Cuando un hilo dormido mediante Thread.sleep() es interrumpido y se lanza una InterruptedException, ¿qué sucede con la bandera (flag) de interrupción del hilo?
> - a. Cambia su valor al estado del hilo padre que invocó la interrupción.
> - b. Permanece en true indefinidamente hasta que finalice el método run().
> - c. Se restablece automáticamente a false como parte del contrato de lanzamiento de la excepción.
> - d. Se convierte en un valor nulo para indicar que el hilo ha finalizado bruscamente.

> [!success]- Respuesta
>
> - c. ✅ Se restablece automáticamente a false como parte del contrato de lanzamiento de la excepción.
>
> *Por qué:* Al lanzar `InterruptedException` el indicador de interrupción se pone a `false`; por eso se suele restaurar con `interrupt()`. [[03 - Gestión de hilos#3.6 Dormir un hilo|Ver 3.6 · Dormir un hilo]]

> [!question] P107 · Estado durante sleep()
> Cuando un hilo invoca el método estático Thread.sleep(), libera inmediatamente la CPU y pasa al estado de `______` durante el intervalo de tiempo especificado.

> [!success]- Respuesta
>
> ✅ **suspendido por tiempo (TIMED_WAITING)**
>
> *Por qué:* `sleep()` libera la CPU y deja el hilo en TIMED_WAITING hasta que pasa el tiempo o lo interrumpen. [[03 - Gestión de hilos#3.6 Dormir un hilo|Ver 3.6 · Dormir un hilo]]

> [!question] P108 · TimeUnit.sleep()
> ¿Cuál es la principal ventaja de utilizar TimeUnit.SECONDS.sleep(2) sobre Thread.sleep(2000)?
> - a. Evita tener que capturar o declarar la excepción comprobada InterruptedException.
> - b. Mejora la claridad y expresividad del código al evitar conversiones manuales de unidades temporales a milisegundos.
> - c. Previene que el hilo sea interrumpido durante el tiempo en que permanece dormido.
> - d. Proporciona una precisión de hardware superior a la de Thread.sleep.

> [!success]- Respuesta
>
> - b. ✅ Mejora la claridad y expresividad del código al evitar conversiones manuales de unidades temporales a milisegundos.
>
> *Por qué:* `TimeUnit.SECONDS.sleep(2)` es más legible y evita convertir a milisegundos; sigue lanzando `InterruptedException` y tiene la misma precisión. [[03 - Gestión de hilos#3.6 Dormir un hilo|Ver 3.6 · Dormir un hilo]]

> [!question] P109 · sleep() en pruebas
> En aplicaciones que simulan escenarios de latencia o carga de red en pruebas multihilo, ¿cuál es el papel principal del método Thread.sleep()?
> - a. Sincronizar la memoria caché de todos los procesadores del sistema.
> - b. Forzar un interbloqueo (deadlock) de forma determinista en el entorno de pruebas.
> - c. Introducir retrasos artificiales controlados para observar la respuesta del sistema ante bloqueos temporales.
> - d. Medir con precisión milimétrica el rendimiento del microprocesador.

> [!success]- Respuesta
>
> - c. ✅ Introducir retrasos artificiales controlados para observar la respuesta del sistema ante bloqueos temporales.
>
> *Por qué:* Sirve para simular latencias o carga introduciendo retrasos controlados. [[03 - Gestión de hilos#3.6 Dormir un hilo|Ver 3.6 · Dormir un hilo]]

> [!question] P110 · Propagar la interrupción
> Si un método captura InterruptedException tras interrumpirse un Thread.sleep() y necesita notificar a capas superiores de la pila que ocurrió una interrupción, ¿qué práctica es la recomendada?
> - a. Ejecutar el método Thread.yield() para transmitir el error al planificador del sistema.
> - b. Llamar a Thread.sleep(0) para forzar la reaparición del evento de interrupción.
> - c. Modificar directamente la propiedad privada isInterrupted de la clase Thread a true.
> - d. Invocar Thread.currentThread().interrupt() para volver a activar la bandera de interrupción.

> [!success]- Respuesta
>
> - d. ✅ Invocar Thread.currentThread().interrupt() para volver a activar la bandera de interrupción.
>
> *Por qué:* Tras capturar `InterruptedException` el indicador está a `false`; `Thread.currentThread().interrupt()` lo vuelve a activar para que lo vean capas superiores. [[03 - Gestión de hilos#3.6 Dormir un hilo|Ver 3.6 · Dormir un hilo]]

> [!question] P111 · sleep() frente a espera activa
> ¿Cuál es la ventaja fundamental de emplear la suspensión voluntaria con Thread.sleep() frente a un bucle de espera activa (busy waiting)?
> - a. Garantiza que ningún otro hilo de menor prioridad pueda ejecutarse durante la pausa.
> - b. Libera la CPU para que el sistema operativo la asigne a otros hilos o procesos que requieran procesamiento.
> - c. Mantiene el núcleo de la CPU asignado exclusivamente al hilo en modo de bajo consumo.
> - d. Aumenta automáticamente la prioridad del hilo al despertarse para recuperar el tiempo perdido.

> [!success]- Respuesta
>
> - b. ✅ Libera la CPU para que el sistema operativo la asigne a otros hilos o procesos que requieran procesamiento.
>
> *Por qué:* Dormir libera la CPU para otros hilos; la espera activa la gasta comprobando una condición en bucle. `sleep()` no cambia prioridades ni reserva el núcleo. [[03 - Gestión de hilos#3.6 Dormir un hilo|Ver 3.6 · Dormir un hilo]]

> [!question] P112 · Enumeración para dormir
> La enumeración `______` del paquete java.util.concurrent permite dormir un hilo especificando unidades de tiempo legibles como segundos o minutos.

> [!success]- Respuesta
>
> ✅ `TimeUnit`
>
> *Por qué:* `TimeUnit.SECONDS.sleep(2)`, `TimeUnit.MILLISECONDS.sleep(500)`... [[03 - Gestión de hilos#3.6 Dormir un hilo|Ver 3.6 · Dormir un hilo]]

> [!question] P113 · Cerrojos durante sleep()
> Cuando un hilo se encuentra suspendido mediante Thread.sleep(), ¿qué sucede con los cerrojos (monitores/locks) que el hilo hubiera adquirido previamente?
> - a. Los cerrojos se liberan automáticamente al dormirse y se vuelven a adquirir al despertar.
> - b. Se liberan únicamente aquellos cerrojos asignados a objetos de la API java.util.concurrent.
> - c. La JVM destruye los cerrojos y lanza una excepción SynchronizationException.
> - d. El hilo mantiene la posesión de todos sus cerrojos mientras permanece dormido.

> [!success]- Respuesta
>
> - d. ✅ El hilo mantiene la posesión de todos sus cerrojos mientras permanece dormido.
>
> *Por qué:* `sleep()` **no** libera los cerrojos que tenga el hilo (a diferencia de `wait()`, que sí libera el monitor). [[03 - Gestión de hilos#3.6 Dormir un hilo|Ver 3.6 · Dormir un hilo]]

> [!question] P114 · sleep() desde un hilo secundario
> ¿Qué ocurre si se invoca el método static Thread.sleep() desde un hilo secundario?
> - a. Se duerme el hilo principal (Main thread) independientemente de quién haga la llamada.
> - b. Se duerme exclusivamente el hilo desde el cual se invocó la instrucción.
> - c. Detiene la ejecución del proceso completo del sistema operativo.
> - d. Se duermen todos los hilos pertenecientes al mismo ThreadGroup del hilo llamador.

> [!success]- Respuesta
>
> - b. ✅ Se duerme exclusivamente el hilo desde el cual se invocó la instrucción.
>
> *Por qué:* `Thread.sleep()` es estático y siempre duerme al hilo que lo ejecuta, sea cual sea. [[03 - Gestión de hilos#3.6 Dormir un hilo|Ver 3.6 · Dormir un hilo]]

> [!question] P115 · Precisión de sleep()
> En cuanto a la precisión del tiempo de suspensión de Thread.sleep(millis), ¿cuál de las siguientes afirmaciones describe correctamente el comportamiento de la JVM?
> - a. El hilo puede despertarse espontáneamente antes de tiempo aunque no haya sido interrumpido.
> - b. La JVM garantiza una precisión exacta a nivel de nanosegundos en cualquier sistema operativo.
> - c. El tiempo es una suspensión mínima aproximada; el hilo no se despertará antes, pero puede tardar más por la carga del sistema.
> - d. Si el sistema operativo está sobrecargado, la JVM compensará acelerando la velocidad de ejecución del hilo tras despertar.

> [!success]- Respuesta
>
> - c. ✅ El tiempo es una suspensión mínima aproximada; el hilo no se despertará antes, pero puede tardar más por la carga del sistema.
>
> *Por qué:* Es un tiempo mínimo aproximado: no despierta antes (salvo interrupción), pero puede tardar algo más según el planificador y la carga. [[03 - Gestión de hilos#3.6 Dormir un hilo|Ver 3.6 · Dormir un hilo]]

> [!question] P116 · Dormir un segundo con TimeUnit
> Para pausar la ejecución de un hilo durante un segundo usando la enumeración de concurrencia de Java con alta legibilidad, se debe invocar TimeUnit. `______` .sleep(1).

> [!success]- Respuesta
>
> ✅ `SECONDS`
>
> *Por qué:* `TimeUnit.SECONDS.sleep(1)`. [[03 - Gestión de hilos#3.6 Dormir un hilo|Ver 3.6 · Dormir un hilo]]

> [!question] P117 · try-catch con sleep()
> Si durante la ejecución de Thread.sleep() ocurre una interrupción y se lanza InterruptedException, ¿por qué es necesario enmarcar la llamada en un bloque try-catch o declarar throws?
> - a. Porque el compilador necesita verificar si la CPU soporta la interrupción del hardware.
> - b. Porque evita que el hilo pase al estado TERMINATED si ocurre un error de hardware.
> - c. Porque InterruptedException es una checked exception (excepción comprobada).
> - d. Porque se trata de un error no comprobado derivado de RuntimeException.

> [!success]- Respuesta
>
> - c. ✅ Porque InterruptedException es una checked exception (excepción comprobada).
>
> *Por qué:* `InterruptedException` es comprobada (hereda de `Exception`, no de `RuntimeException`), así que el compilador obliga a capturarla o declararla. [[03 - Gestión de hilos#3.6 Dormir un hilo|Ver 3.6 · Dormir un hilo]]

> [!question] P118 · Interrupción durante sleep()
> Si un hilo dormido mediante Thread.sleep() recibe una señal de interrupción desde otro hilo, el periodo de suspensión finaliza abruptamente y se lanza la excepción comprobada `______`

> [!success]- Respuesta
>
> ✅ `InterruptedException`
>
> *Por qué:* Interrumpir un hilo dormido lo despierta lanzando `InterruptedException`. [[03 - Gestión de hilos#3.6 Dormir un hilo|Ver 3.6 · Dormir un hilo]]

> [!question] P119 · Mantener la señal de interrupción
> Si se desea mantener activa la señal de interrupción tras capturar una InterruptedException en un bloque catch, es necesario llamar manualmente a Thread.currentThread(). `______`

> [!success]- Respuesta
>
> ✅ `interrupt()`
>
> *Por qué:* Al capturar la excepción el indicador queda a `false`; `Thread.currentThread().interrupt()` lo restaura. [[03 - Gestión de hilos#3.6 Dormir un hilo|Ver 3.6 · Dormir un hilo]]

> [!question] P120 · Al despertar de sleep()
> ¿Cuál es la transición de estado que experimenta un hilo inmediatamente después de cumplir el tiempo fijado en Thread.sleep() y despertarse?
> - a. Pasa de WAITING a BLOCKED.
> - b. Pasa de TIMED_WAITING a RUNNABLE.
> - c. Pasa de BLOCKED a TERMINATED.
> - d. Pasa de TIMED_WAITING directamente a RUNNING.

> [!success]- Respuesta
>
> - b. ✅ Pasa de TIMED_WAITING a RUNNABLE.
>
> *Por qué:* Pasa de TIMED_WAITING a RUNNABLE (Listo) y espera a que el planificador le dé CPU; no va directo a ejecutarse. [[03 - Gestión de hilos#3.6 Dormir un hilo|Ver 3.6 · Dormir un hilo]]

> [!question] P121 · yield() desaconsejado
> ¿Por qué el uso del método Thread.yield() se considera desaconsejado en la programación multihilo profesional?
> - a. Porque lanza siempre una InterruptedException no comprobada si la CPU está al 100% de carga.
> - b. Porque está marcado como deprecado desde Java 1.2 y será eliminado en futuras versiones.
> - c. Porque detiene la ejecución de todos los demás hilos de la JVM de forma irreversible.
> - d. Porque su comportamiento es impredecible y la JVM o el sistema operativo pueden ignorar la sugerencia por completo.

> [!success]- Respuesta
>
> - c. ✅ Porque detiene la ejecución de todos los demás hilos de la JVM de forma irreversible.
>
> *Por qué:* `yield()` es solo una pista al planificador, que puede ignorarla: su efecto es impredecible. No está deprecado ni para a otros hilos. [[03 - Gestión de hilos#3.6 Dormir un hilo|Ver 3.6 · Dormir un hilo]]

> [!question] P122 · Estado con sleep()
> ¿A qué estado del ciclo de vida de un hilo pasa un hilo en Java cuando se invoca con éxito el método Thread.sleep(...) sobre él?
> - a. BLOCKED (Bloqueado)
> - b. WAITING (Suspendido)
> - c. RUNNABLE (Ejecutable / Listo)
> - d. TIMED_WAITING (Suspendido por tiempo)

> [!success]- Respuesta
>
> - d. ✅ TIMED_WAITING (Suspendido por tiempo)
>
> *Por qué:* `sleep(ms)` tiene tiempo límite, así que el estado es TIMED_WAITING. [[03 - Gestión de hilos#3.6 Dormir un hilo|Ver 3.6 · Dormir un hilo]]

> [!question] P123 · Estado tras sleep()
> Una vez que transcurre el tiempo especificado en la llamada a Thread.sleep(), el hilo no pasa inmediatamente a ejecutarse en la CPU, sino que regresa al estado `______`

> [!success]- Respuesta
>
> ✅ **Listo (RUNNABLE)**
>
> *Por qué:* Al cumplirse el tiempo vuelve a la cola de preparados y espera turno de CPU. [[03 - Gestión de hilos#3.6 Dormir un hilo|Ver 3.6 · Dormir un hilo]]

#### Cuestionario 3-7 · 3.7 Esperar la finalización de un hilo

> [!question] P124 · Flag tras interrumpir un join()
> Cuando un hilo bloqueado en el método join() es interrumpido, se lanza una excepción de tipo InterruptedException y la marca de interrupción del hilo pasa automáticamente a ser `______`

> [!success]- Respuesta
>
> ✅ `false`
>
> *Por qué:* Como en `sleep()`, lanzar `InterruptedException` limpia el indicador de interrupción. [[03 - Gestión de hilos#3.7 Esperar la finalización de un hilo|Ver 3.7 · Esperar la finalización de un hilo]]

> [!question] P125 · Comprobar tras join(ms)
> Si se utiliza la sobrecarga tradicional join(long milisegundos), ¿qué método de la clase Thread debe emplearse tras el desbloqueo para verificar si el hilo realmente terminó?
> - a. isInterrupted()
> - b. isDaemon()
> - c. getState()
> - d. isAlive()

> [!success]- Respuesta
>
> - d. ✅ isAlive()
>
> *Por qué:* `join(ms)` devuelve `void`; para saber si el hilo terminó o expiró el tiempo se consulta `isAlive()`. [[03 - Gestión de hilos#3.7 Esperar la finalización de un hilo|Ver 3.7 · Esperar la finalización de un hilo]]

> [!question] P126 · Retorno de join(Duration)
> En Java 19, la sobrecarga del método join que recibe una duración retorna un valor de tipo `______` para resolver la limitación histórica de no saber si la espera terminó por finalización del hilo o por expiración del tiempo límite.

> [!success]- Respuesta
>
> ✅ `boolean`
>
> *Por qué:* Devuelve `true` si el hilo terminó y `false` si venció el tiempo. [[03 - Gestión de hilos#3.7 Esperar la finalización de un hilo|Ver 3.7 · Esperar la finalización de un hilo]]

> [!question] P127 · Timeout vs interrupción en join()
> ¿En qué se diferencia sustancialmente la reacción de join() ante el vencimiento del timeout en comparación con la recepción de una interrupción?
> - a. No existe ninguna diferencia técnica, ambas situaciones provocan el lanzamiento de InterruptedException.
> - b. El vencimiento del timeout destruye el hilo objetivo, mientras que la interrupción solo detiene al hilo llamador.
> - c. La interrupción devuelve un valor booleano false, mientras que el vencimiento del timeout lanza una excepción comprobada.
> - d. El vencimiento del timeout provoca un reanudamiento normal del hilo sin lanzar excepciones, mientras que la interrupción cancela la espera mediante una InterruptedException.

> [!success]- Respuesta
>
> - d. ✅ El vencimiento del timeout provoca un reanudamiento normal del hilo sin lanzar excepciones, mientras que la interrupción cancela la espera mediante una InterruptedException.
>
> *Por qué:* Si vence el tiempo, `join()` retorna con normalidad; si interrumpen al hilo que espera, sale con `InterruptedException`. [[03 - Gestión de hilos#3.7 Esperar la finalización de un hilo|Ver 3.7 · Esperar la finalización de un hilo]]

> [!question] P128 · join() antes de agregar
> En una arquitectura de procesamiento paralelo de datos, ¿por qué es imprescindible invocar join() sobre todos los hilos trabajadores antes de la fase de agregación de resultados?
> - a. Para evitar que los hilos trabajadores consuman memoria de la pila durante la fase de reducción.
> - b. Para obligar a la JVM a volcar los datos de la memoria caché de cada hilo hacia el disco duro.
> - c. Para garantizar que todos los resultados parciales hayan sido calculados y estén disponibles antes de combinar el resultado final.
> - d. Para cambiar la prioridad de los hilos trabajadores a cero antes de leer sus atributos.

> [!success]- Respuesta
>
> - c. ✅ Para garantizar que todos los resultados parciales hayan sido calculados y estén disponibles antes de combinar el resultado final.
>
> *Por qué:* Hay que esperar a todos los trabajadores para que los resultados parciales estén completos (y visibles) antes de combinarlos. [[03 - Gestión de hilos#3.7 Esperar la finalización de un hilo|Ver 3.7 · Esperar la finalización de un hilo]]

> [!question] P129 · Interrumpir un hilo en join()
> Si un hilo se encuentra bloqueado dentro de una llamada a join() y otro hilo invoca interrupt() sobre él, ¿qué ocurre de manera inmediata?
> - a. El hilo ignorará la señal de interrupción hasta que el hilo objetivo sobre el que hace join() termine.
> - b. La llamada a join() devuelve false inmediatamente sin lanzar excepciones.
> - c. Se interrumpe la espera, el hilo se desbloquea al instante y se lanza una excepción InterruptedException.
> - d. El hilo objetivo al que se esperaba es destruido de forma abrupta por el sistema operativo.

> [!success]- Respuesta
>
> - c. ✅ Se interrumpe la espera, el hilo se desbloquea al instante y se lanza una excepción InterruptedException.
>
> *Por qué:* La espera se corta en el acto y se lanza `InterruptedException`. El hilo esperado sigue con normalidad. [[03 - Gestión de hilos#3.7 Esperar la finalización de un hilo|Ver 3.7 · Esperar la finalización de un hilo]]

> [!question] P130 · join(Duration) con 0 o negativo
> ¿Cómo actúa el método boolean join(Duration duration) de Java 19 si se le pasa una duración de cero o con valor negativo?
> - a. Funciona de forma no bloqueante, comprobando de inmediato si el hilo ya ha terminado (true) o si aún continúa en ejecución (false).
> - b. Lanza de inmediato una excepción no comprobada de tipo IllegalArgumentException.
> - c. Retorna siempre false sin realizar ninguna comprobación sobre el hilo objetivo.
> - d. Suspende la ejecución del hilo llamador indefinidamente hasta la terminación del hilo objetivo.

> [!success]- Respuesta
>
> - a. ✅ Funciona de forma no bloqueante, comprobando de inmediato si el hilo ya ha terminado (true) o si aún continúa en ejecución (false).
>
> *Por qué:* Con duración cero o negativa no espera: solo comprueba si el hilo ha terminado (`true`) o no (`false`). [[03 - Gestión de hilos#3.7 Esperar la finalización de un hilo|Ver 3.7 · Esperar la finalización de un hilo]]

> [!question] P131 · join() sobre hilo no iniciado
> ¿Qué ocurre si un hilo llamador ejecuta el método join() sobre un objeto Thread que nunca ha sido iniciado mediante el método start()?
> - a. El hilo llamador queda bloqueado indefinidamente a la espera de que el hilo sea iniciado.
> - b. Se lanza de manera automática una excepción de tipo IllegalThreadStateException.
> - c. La llamada al método join() retorna inmediatamente sin provocar ningún bloqueo en el hilo llamador.
> - d. Se produce una excepción comprobada de tipo InterruptedException.

> [!success]- Respuesta
>
> - c. ✅ La llamada al método join() retorna inmediatamente sin provocar ningún bloqueo en el hilo llamador.
>
> *Por qué:* El `join()` clásico retorna de inmediato porque el hilo no está vivo (`isAlive()` es `false`). [[03 - Gestión de hilos#3.7 Esperar la finalización de un hilo|Ver 3.7 · Esperar la finalización de un hilo]]

> [!question] P132 · Propósito de join()
> ¿Cuál es el propósito principal de invocar el método join() de un hilo B desde un hilo A?
> - a. Forzar la terminación inmediata del hilo B para que el hilo A pueda tomar sus recursos.
> - b. Suspender la ejecución del hilo A hasta que el hilo B haya finalizado su ejecución.
> - c. Pausar la ejecución del hilo B para que el hilo A pueda ejecutarse de forma prioritaria.
> - d. Fusionar los espacios de memoria y las pilas de llamadas de ambos hilos en una sola unidad de ejecución.

> [!success]- Respuesta
>
> - b. ✅ Suspender la ejecución del hilo A hasta que el hilo B haya finalizado su ejecución.
>
> *Por qué:* `B.join()` desde A suspende a A hasta que B termina. [[03 - Gestión de hilos#3.7 Esperar la finalización de un hilo|Ver 3.7 · Esperar la finalización de un hilo]]

> [!question] P133 · join(Duration) sin start()
> A diferencia del método clásico join(), que retorna inmediatamente si el hilo no ha sido iniciado, la versión join(Duration duration) lanza la excepción `______` si se invoca sobre un hilo al que nunca se le llamó a start().

> [!success]- Respuesta
>
> ✅ `IllegalThreadStateException`
>
> *Por qué:* La versión de Java 19 sí lo detecta y lanza esa excepción. [[03 - Gestión de hilos#3.7 Esperar la finalización de un hilo|Ver 3.7 · Esperar la finalización de un hilo]]

> [!question] P134 · Punto de sincronización final
> ¿Por qué se afirma en el material de estudio que el método join() establece un 'punto de sincronización final'?
> - a. Porque detiene definitivamente la ejecución de todos los demás procesos en la Máquina Virtual de Java.
> - b. Porque destruye inmediatamente los objetos compartidos para liberar el recolector de basura.
> - c. Porque fuerza a que el valor de terminación (exit code) del proceso sea siempre cero.
> - d. Porque alinea en el tiempo la continuación del hilo llamador con el instante exacto en que concluye el hilo esperado.

> [!success]- Respuesta
>
> - d. ✅ Porque alinea en el tiempo la continuación del hilo llamador con el instante exacto en que concluye el hilo esperado.
>
> *Por qué:* El hilo llamador continúa justo cuando termina el esperado: alinea ambos hilos en ese instante. [[03 - Gestión de hilos#3.7 Esperar la finalización de un hilo|Ver 3.7 · Esperar la finalización de un hilo]]

> [!question] P135 · join(5000) y el hilo acaba a los 2 s
> Si el hilo H1 invoca H2.join(5000) y el hilo H2 completa su ejecución transcurridos 2 segundos, ¿cuánto tiempo permanecerá bloqueado H1?
> - a. Permanecerá bloqueado 3 segundos, que es la diferencia entre el tiempo límite y el tiempo ejecutado.
> - b. No se bloqueará en absoluto porque el tiempo límite es mayor que la duración del subproceso.
> - c. Permanecerá bloqueado únicamente 2 segundos, desbloqueándose inmediatamente al finalizar H2.
> - d. Se mantendrá bloqueado durante los 5 segundos completos especificados en el temporizador.

> [!success]- Respuesta
>
> - c. ✅ Permanecerá bloqueado únicamente 2 segundos, desbloqueándose inmediatamente al finalizar H2.
>
> *Por qué:* `join(ms)` es un máximo: en cuanto termina H2 se desbloquea H1, así que solo espera 2 s. [[03 - Gestión de hilos#3.7 Esperar la finalización de un hilo|Ver 3.7 · Esperar la finalización de un hilo]]

> [!question] P136 · Excepción de join(Duration)
> A diferencia de los métodos join() tradicionales, ¿qué excepción específica lanza boolean join(Duration duration) si el hilo objetivo jamás se ha iniciado?
> - a. IllegalThreadStateException
> - b. InterruptedException
> - c. NullPointerException
> - d. UnsupportedOperationException

> [!success]- Respuesta
>
> - a. ✅ IllegalThreadStateException
>
> *Por qué:* `IllegalThreadStateException` si el hilo nunca se inició. [[03 - Gestión de hilos#3.7 Esperar la finalización de un hilo|Ver 3.7 · Esperar la finalización de un hilo]]

> [!question] P137 · join(0)
> ¿Qué efecto tiene pasar el valor 0 como argumento en la sobrecarga tradicional join(long milisegundos)?
> - a. Provoca un desbloqueo instantáneo actuando como una consulta no bloqueante del estado del hilo.
> - b. Asigna un tiempo de espera por defecto determinado por la configuración de la JVM.
> - c. Provoca que la llamada espere indefinidamente la finalización del hilo, exactamente igual que invocar join() sin argumentos.
> - d. Lanza inmediatamente una excepción de tipo IllegalArgumentException por tiempo no válido.

> [!success]- Respuesta
>
> - c. ✅ Provoca que la llamada espere indefinidamente la finalización del hilo, exactamente igual que invocar join() sin argumentos.
>
> *Por qué:* `join(0)` equivale a `join()`: espera indefinidamente. [[03 - Gestión de hilos#3.7 Esperar la finalización de un hilo|Ver 3.7 · Esperar la finalización de un hilo]]

> [!question] P138 · Joins encadenados
> Si el hilo A invoca B.join(), y dentro del método run() del hilo B este a su vez invoca C.join(), ¿en qué orden se desbloquearán finalmente los hilos?
> - a. Primero se desbloqueará el hilo A, permitiendo que B continúe esperando a C en segundo plano.
> - b. Primero se desbloqueará el hilo B cuando finalice C, y posteriormente se desbloqueará el hilo A cuando finalice B.
> - c. Ambos hilos A y B se desbloquearán de forma simultánea e inmediata en cuanto finalice el hilo C.
> - d. Se provocará de forma inevitable un interbloqueo (deadlock) que impedirá el desbloqueo de cualquiera de ellos.

> [!success]- Respuesta
>
> - b. ✅ Primero se desbloqueará el hilo B cuando finalice C, y posteriormente se desbloqueará el hilo A cuando finalice B.
>
> *Por qué:* B espera a C; cuando C acaba, B sigue y termina; entonces se desbloquea A. No hay ciclo, así que no hay interbloqueo. [[03 - Gestión de hilos#3.7 Esperar la finalización de un hilo|Ver 3.7 · Esperar la finalización de un hilo]]

> [!question] P139 · Limitación de join(ms)
> ¿Cuál es la principal limitación técnica de la sobrecarga join(long milisegundos) para gestionar esperas con tiempo límite?
> - a. Solo acepta valores de tiempo múltiplos de 1000 milisegundos.
> - b. Retorna void, lo que impide saber directamente mediante el valor devuelto si la espera concluyó por finalización o por vencimiento del timeout.
> - c. No puede ser interrumpida mediante el envío de la señal interrupt() desde otro hilo.
> - d. Requiere de forma obligatoria que el hilo llamador posea el monitor del objeto mediante un bloque synchronized.

> [!success]- Respuesta
>
> - b. ✅ Retorna void, lo que impide saber directamente mediante el valor devuelto si la espera concluyó por finalización o por vencimiento del timeout.
>
> *Por qué:* Devuelve `void`, así que no sabes si salió porque el hilo terminó o por *timeout* (hay que mirar `isAlive()`). [[03 - Gestión de hilos#3.7 Esperar la finalización de un hilo|Ver 3.7 · Esperar la finalización de un hilo]]

> [!question] P140 · Preservar la interrupción en join()
> ¿Cuál es la buena práctica recomendada para preservar la señal de interrupción tras capturar una InterruptedException en un bloque que ejecuta join()?
> - a. Invocar el método estático Thread.yield() para propagar la señal al planificador.
> - b. Modificar el atributo Status del hilo mediante la instrucción Thread.setCurrentState(Thread.State.WAITING).
> - c. Volver a invocar el método join() dentro del bloque catch para consumir el evento.
> - d. Restaurar la marca de interrupción llamando explícitamente a Thread.currentThread().interrupt().

> [!success]- Respuesta
>
> - d. ✅ Restaurar la marca de interrupción llamando explícitamente a Thread.currentThread().interrupt().
>
> *Por qué:* `Thread.currentThread().interrupt()` restaura el indicador que borró la excepción. [[03 - Gestión de hilos#3.7 Esperar la finalización de un hilo|Ver 3.7 · Esperar la finalización de un hilo]]

> [!question] P141 · join() en la inicialización
> Durante la fase de inicialización de una aplicación multihilo, ¿por qué el hilo principal debe esperar a los hilos de inicialización mediante join()?
> - a. Para garantizar que la prioridad de los hilos de inicialización se transfiera automáticamente al hilo principal.
> - b. Para asegurar que la configuración y los recursos compartidos estén totalmente cargados antes de iniciar el procesamiento principal.
> - c. Para impedir que la JVM promueva los hilos de inicialización al estado de hilos daemon.
> - d. Para evitar que los hilos de inicialización consuman memoria en la pila del hilo principal.

> [!success]- Respuesta
>
> - b. ✅ Para asegurar que la configuración y los recursos compartidos estén totalmente cargados antes de iniciar el procesamiento principal.
>
> *Por qué:* Garantiza que la configuración y los recursos están cargados antes de empezar el procesamiento principal. [[03 - Gestión de hilos#3.7 Esperar la finalización de un hilo|Ver 3.7 · Esperar la finalización de un hilo]]

> [!question] P142 · Flag tras InterruptedException en join()
> Cuando se captura la excepción InterruptedException provocada por la interrupción de un hilo bloqueado en join(), ¿qué ocurre con el indicador (flag) de interrupción del hilo?
> - a. El indicador se conmuta al estado opuesto que tuviera antes de la llamada.
> - b. El indicador de interrupción permanece activo en true para que otros métodos puedan leerlo.
> - c. El indicador de interrupción queda bloqueado y no puede volver a modificarse.
> - d. El indicador de interrupción se limpia automáticamente, quedando establecido en false.

> [!success]- Respuesta
>
> - d. ✅ El indicador de interrupción se limpia automáticamente, quedando establecido en false.
>
> *Por qué:* Se limpia y queda a `false`. [[03 - Gestión de hilos#3.7 Esperar la finalización de un hilo|Ver 3.7 · Esperar la finalización de un hilo]]

> [!question] P143 · Quién puede llamar a join()
> ¿Qué hilos tienen la capacidad de invocar el método join() para esperar la finalización de otro hilo?
> - a. Exclusivamente los hilos de tipo daemon pueden esperar la terminación de hilos de usuario.
> - b. Únicamente el hilo principal (main) tiene permiso para invocar join() sobre hilos secundarios.
> - c. Cualquier hilo de la aplicación puede invocar join() sobre cualquier otro hilo.
> - d. Solo el hilo creador que instanció a un hilo hijo puede invocar join() sobre este último.

> [!success]- Respuesta
>
> - c. ✅ Cualquier hilo de la aplicación puede invocar join() sobre cualquier otro hilo.
>
> *Por qué:* Cualquier hilo puede llamar a `join()` sobre cualquier otro hilo. [[03 - Gestión de hilos#3.7 Esperar la finalización de un hilo|Ver 3.7 · Esperar la finalización de un hilo]]

> [!question] P144 · join(Duration) devuelve false
> En la sobrecarga introducida en Java 19, boolean join(Duration duration), ¿qué significado tiene que el método devuelva false?
> - a. Indica que el tiempo máximo especificado en duration transcurrió sin que el hilo objetivo hubiera finalizado su ejecución.
> - b. Indica que el hilo llamador fue interrumpido por otro hilo durante el periodo de espera.
> - c. Señala que el hilo objetivo finalizó su ejecución antes de que expirase la duración fijada.
> - d. Significa que el hilo objetivo no se había iniciado previamente con el método start().

> [!success]- Respuesta
>
> - a. ✅ Indica que el tiempo máximo especificado en duration transcurrió sin que el hilo objetivo hubiera finalizado su ejecución.
>
> *Por qué:* `false` significa que el tiempo se agotó y el hilo seguía vivo. Una interrupción lanzaría excepción, no devolvería `false`. [[03 - Gestión de hilos#3.7 Esperar la finalización de un hilo|Ver 3.7 · Esperar la finalización de un hilo]]

### Tema 4 · Cerrojos

#### Cuestionario 4-1 · 4.1 Introducción a los sincronizadores

> [!question] P145 · Primitivos thread-safe
> En Java, las variables de tipo primitivo pasadas como argumentos a los constructores de Runnable son thread-safe por defecto debido a que se transmiten por `______` , entregando a cada hilo su propia copia independiente.

> [!success]- Respuesta
>
> ✅ **valor**
>
> *Por qué:* Java pasa los primitivos por valor: cada hilo recibe su propia copia. [[04 - Cerrojos#4.1 Introducción a los sincronizadores|Ver 4.1 · Introducción a los sincronizadores]]

> [!question] P146 · Indivisibilidad de una sección crítica
> Para prevenir las condiciones de carrera dentro de una sección crítica, se requiere garantizar la `______` , la cual asegura que una secuencia de operaciones se ejecute de forma indivisible.

> [!success]- Respuesta
>
> ✅ **atomicidad**
>
> *Por qué:* La atomicidad garantiza que la secuencia se ejecuta como una unidad sin que otro hilo intervenga a mitad. [[04 - Cerrojos#4.1 Introducción a los sincronizadores|Ver 4.1 · Introducción a los sincronizadores]]

> [!question] P147 · Read-modify-write con saldo
> En un escenario 'Read-modify-write' sobre un saldo con valor inicial de 100, si el Hilo 1 lee 100 para restar 50 y, antes de que escriba, el Hilo 2 lee 100 para restar 30 y escribe finalmente 70, ¿cuál será el resultado?
> - a. El saldo final será 20, porque la JVM corrige automáticamente la secuencia en tiempo de ejecución.
> - b. El saldo final será 120, sumando las dos diferencias a la cantidad de origen.
> - c. El sistema lanzará una excepción de tipo ConcurrentModificationException al detectar la segunda escritura.
> - d. El saldo final será 70, ya que la operación del Hilo 2 sobrescribe la resta realizada por el Hilo 1.

> [!success]- Respuesta
>
> - d. ✅ El saldo final será 70, ya que la operación del Hilo 2 sobrescribe la resta realizada por el Hilo 1.
>
> *Por qué:* Ambos leen 100; el último en escribir (70) pisa el 50 del otro: se pierde una actualización. El correcto sería 20, pero la JVM no lo corrige. [[04 - Cerrojos#4.1 Introducción a los sincronizadores|Ver 4.1 · Introducción a los sincronizadores]]

> [!question] P148 · Recurso compartido
> En el contexto de la programación concurrente, ¿cuál de los siguientes elementos constituye un 'recurso compartido'?
> - a. Una variable local primitiva declarada dentro del bloque de un método ejecutado por un único hilo.
> - b. El parámetro pasado por valor a un método privado y estático que no guarda ninguna referencia en atributos.
> - c. La pila de llamadas (call stack) reservada para la ejecución exclusiva de un hilo determinado.
> - d. Cualquier estructura de datos, variable en memoria, archivo o conexión de base de datos accesible por más de un hilo.

> [!success]- Respuesta
>
> - d. ✅ Cualquier estructura de datos, variable en memoria, archivo o conexión de base de datos accesible por más de un hilo.
>
> *Por qué:* Es cualquier dato o recurso (variable, estructura, fichero, conexión) accesible por más de un hilo. Las variables locales y la pila son privadas de cada hilo. [[04 - Cerrojos#4.1 Introducción a los sincronizadores|Ver 4.1 · Introducción a los sincronizadores]]

> [!question] P149 · Quién entra en la sección crítica
> Cuando varios hilos se encuentran suspendidos esperando para ingresar a la misma sección crítica ocupada, ¿quién determina cuál de ellos ingresará cuando quede libre?
> - a. El sistema asigna la entrada obligatoriamente al hilo con menor consumo de memoria acumulado.
> - b. Todos los hilos en espera ingresan al mismo tiempo y ejecutan el código de manera entrelazada.
> - c. El hilo saliente debe invocar explícitamente el ID del hilo específico que debe sustituirle.
> - d. La Máquina Virtual de Java (JVM) selecciona uno de los hilos en espera, mientras los demás continúan esperando su turno.

> [!success]- Respuesta
>
> - d. ✅ La Máquina Virtual de Java (JVM) selecciona uno de los hilos en espera, mientras los demás continúan esperando su turno.
>
> *Por qué:* La JVM elige uno de los hilos en espera (sin orden garantizado) y el resto sigue esperando. [[04 - Cerrojos#4.1 Introducción a los sincronizadores|Ver 4.1 · Introducción a los sincronizadores]]

> [!question] P150 · Visibilidad sin exclusión mutua
> La palabra reservada `______` en Java indica a la JVM que una variable de instancia debe ser leída y escrita directamente en la memoria principal, garantizando visibilidad pero no exclusión mutua.

> [!success]- Respuesta
>
> ✅ `volatile`
>
> *Por qué:* Lee y escribe en memoria principal: da visibilidad, pero no exclusión mutua. [[04 - Cerrojos#4.1 Introducción a los sincronizadores|Ver 4.1 · Introducción a los sincronizadores]]

> [!question] P151 · Thread-safety por defecto
> ¿Cuál es la norma general sobre la seguridad para hilos (thread-safety) de los objetos en Java por defecto?
> - a. Solo los objetos que implementan la interfaz Serializable incorporan sincronización automática.
> - b. Los objetos son thread-safe por defecto si se compilan utilizando la versión de 64 bits de Java.
> - c. Todos los objetos creados en Java son thread-safe de forma implícita gracias a la especificación del lenguaje.
> - d. La mayoría de los objetos en Java no son thread-safe por defecto, por lo que requieren el uso de mecanismos de sincronización explícitos.

> [!success]- Respuesta
>
> - d. ✅ La mayoría de los objetos en Java no son thread-safe por defecto, por lo que requieren el uso de mecanismos de sincronización explícitos.
>
> *Por qué:* La mayoría de objetos de Java no son *thread-safe*: hay que sincronizar explícitamente. [[04 - Cerrojos#4.1 Introducción a los sincronizadores|Ver 4.1 · Introducción a los sincronizadores]]

> [!question] P152 · Check-then-act
> En el patrón de condición de carrera 'Check-then-act', ¿qué circunstancia provoca el fallo o comportamiento inconsistente del programa?
> - a. Que la condición verificada inicialmente deje de ser válida antes de que el hilo ejecute la acción consecutiva debido a la intervención de otro hilo.
> - b. Que la condición contenga más de dos operadores lógicos combinados en la misma sentencia.
> - c. Que el hilo no disponga de los permisos del sistema operativo para evaluar expresiones booleanas en la sección crítica.
> - d. Que la acción modifique el valor comprobado mediante una instrucción de solo lectura.

> [!success]- Respuesta
>
> - a. ✅ Que la condición verificada inicialmente deje de ser válida antes de que el hilo ejecute la acción consecutiva debido a la intervención de otro hilo.
>
> *Por qué:* La condición comprobada deja de ser cierta antes de actuar porque otro hilo cambió el recurso en medio. [[04 - Cerrojos#4.1 Introducción a los sincronizadores|Ver 4.1 · Introducción a los sincronizadores]]

> [!question] P153 · Leer, calcular y escribir
> El problema de concurrencia conocido como `______` se produce cuando dos o más hilos leen el valor de una variable compartida, calculan una modificación basándose en dicha lectura y escriben el resultado de vuelta, sobreescribiendo las actualizaciones concurrentes de los otros hilos.

> [!success]- Respuesta
>
> ✅ *read-modify-write* (leer-modificar-escribir)
>
> *Por qué:* Dos hilos leen el mismo valor, calculan y escriben: uno pisa la actualización del otro. [[04 - Cerrojos#4.1 Introducción a los sincronizadores|Ver 4.1 · Introducción a los sincronizadores]]

> [!question] P154 · Depurar condiciones de carrera
> ¿Por qué las condiciones de carrera son consideradas uno de los errores más complejos de detectar y depurar?
> - a. Porque generan errores intermitentes cuyo fallo depende del orden de ejecución y temporización exacta de los hilos, siendo difíciles de reproducir.
> - b. Porque únicamente suceden en entornos donde la CPU posee un solo núcleo de procesamiento.
> - c. Porque provocan un reinicio instantáneo del hardware del servidor sin dejar registros de log.
> - d. Porque detienen la compilación del código inmediatamente indicando la línea exacta del error sintáctico.

> [!success]- Respuesta
>
> - a. ✅ Porque generan errores intermitentes cuyo fallo depende del orden de ejecución y temporización exacta de los hilos, siendo difíciles de reproducir.
>
> *Por qué:* Dependen del orden y la temporización exactos de los hilos: son intermitentes y difíciles de reproducir. Ocurren también en multinúcleo y no las detecta el compilador. [[04 - Cerrojos#4.1 Introducción a los sincronizadores|Ver 4.1 · Introducción a los sincronizadores]]

> [!question] P155 · Mecanismo de sincronización
> ¿Cuál es la definición general de 'mecanismo de sincronización' en el contexto de la concurrencia en Java?
> - a. Es una herramienta de compilación que optimiza los bucles 'for' convirtiéndolos en código paralelo.
> - b. Es un protocolo de red encargado de sincronizar el reloj interno de distintas JVM en un clúster.
> - c. Es un algoritmo de ordenación de memoria exclusivo de los procesadores multi-núcleo.
> - d. Es la palabra reservada o clase utilizada para controlar el flujo de hilos cooperativos en función de su estado.

> [!success]- Respuesta
>
> - d. ✅ Es la palabra reservada o clase utilizada para controlar el flujo de hilos cooperativos en función de su estado.
>
> *Por qué:* Según los apuntes, es la palabra reservada o clase que controla el flujo de hilos cooperativos en función de su estado. [[04 - Cerrojos#4.1 Introducción a los sincronizadores|Ver 4.1 · Introducción a los sincronizadores]]

> [!question] P156 · Evaluar y luego actuar
> El tipo de condición de carrera denominada `______` ocurre cuando un hilo evalúa un estado sobre un recurso compartido pero, antes de que actúe en consecuencia, otro hilo altera el recurso e invalida la premisa evaluada.

> [!success]- Respuesta
>
> ✅ *check-then-act* (comprobar-y-actuar)
>
> *Por qué:* Se comprueba una condición y, antes de actuar, otro hilo la invalida. [[04 - Cerrojos#4.1 Introducción a los sincronizadores|Ver 4.1 · Introducción a los sincronizadores]]

> [!question] P157 · Coordinación
> ¿Cuál es la función principal del principio de 'Coordinación' en los mecanismos de sincronización?
> - a. Convertir llamadas síncronas a bases de datos en ejecuciones asíncronas automáticamente.
> - b. Redistribuir equitativamente la carga de trabajo entre todos los núcleos físicos de la CPU.
> - c. Impedir que el recolector de basura elimine objetos mientras existan hilos en ejecución.
> - d. Asegurar que el código de los hilos cooperativos se ejecute en el orden adecuado, en el momento correcto y bajo las condiciones necesarias.

> [!success]- Respuesta
>
> - d. ✅ Asegurar que el código de los hilos cooperativos se ejecute en el orden adecuado, en el momento correcto y bajo las condiciones necesarias.
>
> *Por qué:* Asegura que el código se ejecuta en el orden correcto, en el momento correcto y bajo las condiciones necesarias. [[04 - Cerrojos#4.1 Introducción a los sincronizadores|Ver 4.1 · Introducción a los sincronizadores]]

> [!question] P158 · Atomicidad
> ¿Cómo se define el concepto de 'atomicidad' aplicado a la ejecución de una sección crítica?
> - a. Como la ejecución de una secuencia de operaciones de forma indivisible, evitando que otros hilos puedan interrumpir o ejecutar la misma sección simultáneamente.
> - b. Como la capacidad de un programa de convertir automáticamente variables primitivas en objetos de la clase AtomicInteger.
> - c. Como la fragmentación de un método complejo en múltiples hilos pequeños para acelerar su procesamiento.
> - d. Como la garantía de que el código compilado se ejecutará en una sola instrucción nativa del procesador.

> [!success]- Respuesta
>
> - a. ✅ Como la ejecución de una secuencia de operaciones de forma indivisible, evitando que otros hilos puedan interrumpir o ejecutar la misma sección simultáneamente.
>
> *Por qué:* Una secuencia indivisible: ningún otro hilo puede intercalarse ni ejecutar la misma sección a la vez. No significa una sola instrucción máquina (d). [[04 - Cerrojos#4.1 Introducción a los sincronizadores|Ver 4.1 · Introducción a los sincronizadores]]

> [!question] P159 · Errores por acceso descontrolado
> El acceso concurrente descontrolado a recursos compartidos mutables genera errores intermitentes y difíciles de depurar conocidos como `______`

> [!success]- Respuesta
>
> ✅ **condiciones de carrera (*race conditions*)**
>
> *Por qué:* El resultado depende del entrelazado de los hilos. [[04 - Cerrojos#4.1 Introducción a los sincronizadores|Ver 4.1 · Introducción a los sincronizadores]]

> [!question] P160 · Cambios percibidos por otros hilos
> La propiedad de sincronización denominada `______` asegura que las modificaciones realizadas sobre un recurso compartido por un hilo sean inmediatamente percibidas por los demás hilos que accedan a él.

> [!success]- Respuesta
>
> ✅ **visibilidad**
>
> *Por qué:* Garantiza que lo que escribe un hilo lo ven los demás al acceder. [[04 - Cerrojos#4.1 Introducción a los sincronizadores|Ver 4.1 · Introducción a los sincronizadores]]

> [!question] P161 · Punto de encuentro
> Una `______` es un mecanismo que suspende la ejecución de varios hilos en un punto específico hasta que la totalidad de ellos haya alcanzado dicho punto de encuentro.

> [!success]- Respuesta
>
> ✅ **barrera (de sincronización)**
>
> *Por qué:* Los hilos esperan en ella hasta que han llegado todos. [[04 - Cerrojos#4.1 Introducción a los sincronizadores|Ver 4.1 · Introducción a los sincronizadores]]

> [!question] P162 · Un hilo a la vez
> El mecanismo de sincronización que limita el acceso a una sección crítica a un único hilo simultáneamente implementa el principio de `______`

> [!success]- Respuesta
>
> ✅ **exclusión mutua**
>
> *Por qué:* Solo un hilo puede estar dentro de la sección crítica en cada momento. [[04 - Cerrojos#4.1 Introducción a los sincronizadores|Ver 4.1 · Introducción a los sincronizadores]]

> [!question] P163 · Evitar read-modify-write
> ¿Cuál de las siguientes capacidades de sincronización evita de forma explícita que se produzcan condiciones de carrera del tipo Read-modify-write?
> - a. Paginación dinámica.
> - b. Recolección de basura generacional.
> - c. Exclusión mutua.
> - d. Visibilidad pura sin bloqueo.

> [!success]- Respuesta
>
> - c. ✅ Exclusión mutua.
>
> *Por qué:* La exclusión mutua hace la secuencia leer-modificar-escribir indivisible. La visibilidad sola (d) no basta. [[04 - Cerrojos#4.1 Introducción a los sincronizadores|Ver 4.1 · Introducción a los sincronizadores]]

> [!question] P164 · Cerrojo + variable de condición
> La construcción de alto nivel para sincronización compuesta por un cerrojo implícito y una variable de condición implícita se denomina `______`

> [!success]- Respuesta
>
> ✅ **monitor**
>
> *Por qué:* Un monitor combina un cerrojo implícito y una variable de condición implícita (`synchronized` + `wait/notify`). [[04 - Cerrojos#4.1 Introducción a los sincronizadores|Ver 4.1 · Introducción a los sincronizadores]]

> [!question] P165 · Barrera de sincronización
> ¿Qué establece una 'Barrera de sincronización' en el flujo de ejecución multihilo?
> - a. Un método que impide que un hilo sea suspendido por el sistema operativo durante su ejecución.
> - b. Un límite de memoria Heap tras el cual ningún hilo puede instanciar nuevos objetos.
> - c. Punto de encuentro donde varios hilos deben suspender su ejecución hasta que la totalidad de los hilos involucrados haya alcanzado dicho punto.
> - d. Un firewall interno de la JVM que bloquea peticiones de hilos provenientes de la red.

> [!success]- Respuesta
>
> - c. ✅ Punto de encuentro donde varios hilos deben suspender su ejecución hasta que la totalidad de los hilos involucrados haya alcanzado dicho punto.
>
> *Por qué:* Es un punto donde los hilos se esperan hasta que llegan todos. [[04 - Cerrojos#4.1 Introducción a los sincronizadores|Ver 4.1 · Introducción a los sincronizadores]]

> [!question] P166 · Visibilidad
> ¿Qué asegura la propiedad de 'Visibilidad' en los mecanismos de sincronización de Java?
> - a. Permite que los métodos privados de un hilo puedan ser leídos por cualquier otra clase de la aplicación.
> - b. Asegura que el depurador de Java muestre el valor de las variables en tiempo real durante la ejecución.
> - c. Fuerza a la JVM a mostrar por consola todos los cambios de estado de los hilos cooperativos.
> - d. Garantiza que las modificaciones realizadas por un hilo en un recurso compartido sean inmediatamente perceptibles por el siguiente hilo que acceda a él.

> [!success]- Respuesta
>
> - d. ✅ Garantiza que las modificaciones realizadas por un hilo en un recurso compartido sean inmediatamente perceptibles por el siguiente hilo que acceda a él.
>
> *Por qué:* Los cambios de un hilo sobre un recurso compartido son visibles para el siguiente que lo use. No tiene que ver con modificadores de acceso ni con el depurador. [[04 - Cerrojos#4.1 Introducción a los sincronizadores|Ver 4.1 · Introducción a los sincronizadores]]

> [!question] P167 · Base de la sincronización
> ¿En qué elementos de bajo nivel se fundamentan los mecanismos de sincronización en el ecosistema Java?
> - a. En archivos de configuración XML interpretados en tiempo de compilación por el JDK.
> - b. En primitivas de bajo nivel provistas por el sistema operativo y la máquina virtual Java (JVM).
> - c. En servicios REST externos que arbitran las peticiones de los hilos.
> - d. En instrucciones exclusivas integradas dentro de los controladores de disco duro.

> [!success]- Respuesta
>
> - b. ✅ En primitivas de bajo nivel provistas por el sistema operativo y la máquina virtual Java (JVM).
>
> *Por qué:* Primitivas de bajo nivel del SO y de la JVM (bloquear, desbloquear, esperar, señalizar). [[04 - Cerrojos#4.1 Introducción a los sincronizadores|Ver 4.1 · Introducción a los sincronizadores]]

> [!question] P168 · volatile e invariantes
> Las variables declaradas como volatile no son seguras en operaciones donde la variable participa en un `______` con otros campos de la clase.

> [!success]- Respuesta
>
> ✅ **invariante**
>
> *Por qué:* Si la variable debe cumplir una relación con otros campos (p. ej. `inferior <= superior`), comprobarla y actualizarla no es atómico con `volatile`. [[04 - Cerrojos#4.1 Introducción a los sincronizadores|Ver 4.1 · Introducción a los sincronizadores]]

> [!question] P169 · Sección crítica
> ¿Qué representa una 'sección crítica' en el código de una aplicación multihilo?
> - a. Un conjunto de instrucciones destinadas al apagado seguro de la máquina virtual en caso de fallo crítico.
> - b. Un bloque try-catch encargado de capturar errores de hardware a nivel de sistema operativo.
> - c. Un bloque de código que accede a un recurso compartido y que no debe ser ejecutado por más de un hilo de forma simultánea.
> - d. Un método que consume más del 90% de la capacidad de procesamiento del núcleo de la CPU.

> [!success]- Respuesta
>
> - c. ✅ Un bloque de código que accede a un recurso compartido y que no debe ser ejecutado por más de un hilo de forma simultánea.
>
> *Por qué:* Bloque de código que accede a un recurso compartido y no puede ejecutarse por más de un hilo a la vez. [[04 - Cerrojos#4.1 Introducción a los sincronizadores|Ver 4.1 · Introducción a los sincronizadores]]

> [!question] P170 · Causa de las condiciones de carrera
> ¿Cuál es la causa principal que origina las condiciones de carrera (race conditions) en aplicaciones multihilo?
> - a. La declaración implícita de tipos primitivos dentro de la pila de llamadas del hilo.
> - b. El uso inadecuado de excepciones no comprobadas en métodos síncronos.
> - c. El acceso y manipulación concurrente no controlado sobre recursos compartidos por parte de múltiples hilos.
> - d. La incapacidad de la JVM para asignar la memoria RAM suficiente a cada hilo creado.

> [!success]- Respuesta
>
> - c. ✅ El acceso y manipulación concurrente no controlado sobre recursos compartidos por parte de múltiples hilos.
>
> *Por qué:* El acceso concurrente sin control a recursos compartidos mutables. [[04 - Cerrojos#4.1 Introducción a los sincronizadores|Ver 4.1 · Introducción a los sincronizadores]]

> [!question] P171 · Condición para hacer wait()
> En la implementación de condiciones dentro de bloques sincronizados, la expresión booleana evaluada para determinar si un hilo debe pausar su progreso mediante wait() se denomina `______`

> [!success]- Respuesta
>
> ✅ **centinela (*guard*) o condición de paso**
>
> *Por qué:* Es la condición que decide si el hilo puede avanzar en la sección crítica o debe esperar con `wait()`. [[04 - Cerrojos#4.1 Introducción a los sincronizadores|Ver 4.1 · Introducción a los sincronizadores]]

> [!question] P172 · Read-modify-write
> ¿En qué consiste el problema de concurrencia conocido como 'Read-modify-write' (leer-modificar-escribir)?
> - a. Ocurre cuando la JVM bloquea automáticamente las operaciones de lectura si detecta que la variable es de tipo entero.
> - b. Ocurre cuando un hilo comprueba una condición sobre una lista vacía e intenta eliminar un elemento que ya no existe.
> - c. Ocurre cuando dos hilos intentan escribir simultáneamente en el disco duro sin realizar ninguna lectura previa de la memoria.
> - d. Ocurre cuando varios hilos leen una variable compartida, calculan un nuevo valor basándose en la lectura y escriben dicho valor, pudiendo sobrescribir cambios recientes de otros hilos.

> [!success]- Respuesta
>
> - d. ✅ Ocurre cuando varios hilos leen una variable compartida, calculan un nuevo valor basándose en la lectura y escriben dicho valor, pudiendo sobrescribir cambios recientes de otros hilos.
>
> *Por qué:* Varios hilos leen, calculan a partir de lo leído y escriben, pisando cambios recientes de otros. La b es *check-then-act*. [[04 - Cerrojos#4.1 Introducción a los sincronizadores|Ver 4.1 · Introducción a los sincronizadores]]

> [!question] P173 · Visibilidad en primitivos
> ¿Tienen los tipos primitivos de Java (como int o float) la propiedad de visibilidad implementada por defecto?
> - a. Sí, todos los tipos primitivos son inherentemente visibles para cualquier hilo desde la versión Java 1.0.
> - b. No, porque los tipos primitivos no pueden almacenarse en la memoria Heap compartida.
> - c. Sí, pero únicamente los tipos primitivos de 64 bits como long y double.
> - d. No, los tipos primitivos no garantizan la visibilidad entre hilos por defecto a menos que se usen mecanismos de sincronización explícitos.

> [!success]- Respuesta
>
> - d. ✅ No, los tipos primitivos no garantizan la visibilidad entre hilos por defecto a menos que se usen mecanismos de sincronización explícitos.
>
> *Por qué:* Los primitivos no garantizan visibilidad entre hilos por defecto; hace falta `volatile`, `synchronized`... [[04 - Cerrojos#4.1 Introducción a los sincronizadores|Ver 4.1 · Introducción a los sincronizadores]]

> [!question] P174 · Acceso denegado a la sección crítica
> ¿En qué estado queda un hilo cuando se le deniega el acceso a una sección crítica por estar ocupada?
> - a. Se destruye la pila del hilo y se recrea un nuevo hilo cuando el bloqueo finaliza.
> - b. Pasa a estar en estado suspendido/bloqueado por el mecanismo de sincronización hasta que quede disponible.
> - c. Mantiene un bucle de espera activa (busy-waiting) consumiendo el 100% del procesador.
> - d. Pasa a ejecutarse en un entorno simulado dentro del almacenamiento secundario.

> [!success]- Respuesta
>
> - b. ✅ Pasa a estar en estado suspendido/bloqueado por el mecanismo de sincronización hasta que quede disponible.
>
> *Por qué:* El hilo queda suspendido/bloqueado por el mecanismo de sincronización hasta que quede libre, sin gastar CPU. [[04 - Cerrojos#4.1 Introducción a los sincronizadores|Ver 4.1 · Introducción a los sincronizadores]]

> [!question] P175 · Sección crítica ocupada
> ¿Cómo reacciona un mecanismo de sincronización cuando un hilo intenta acceder a una sección crítica que ya está siendo ejecutada por otro hilo?
> - a. Interrumpe de manera forzada la ejecución del hilo que estaba dentro para dar paso al nuevo hilo.
> - b. Lanza inmediatamente una excepción de tipo RaceConditionException y detiene el proceso.
> - c. Suspende la ejecución del hilo solicitante hasta que el hilo que ocupa la sección crítica finalice y la libere.
> - d. Duplica la sección crítica en la memoria RAM para que ambos hilos puedan trabajar paralelamente.

> [!success]- Respuesta
>
> - c. ✅ Suspende la ejecución del hilo solicitante hasta que el hilo que ocupa la sección crítica finalice y la libere.
>
> *Por qué:* Suspende al solicitante hasta que el hilo que está dentro sale y libera la sección crítica. [[04 - Cerrojos#4.1 Introducción a los sincronizadores|Ver 4.1 · Introducción a los sincronizadores]]

> [!question] P176 · Check-then-act con la lista
> En el ejemplo 'Check-then-act' con la lista compartida tareasPendientes = ['Tarea A', 'Tarea B'], si el Trabajador 1 comprueba que no está vacía y el Trabajador 2 comprueba lo mismo antes de que el 1 elimine la 'Tarea A', ¿qué problema ocurre si solo quedaba esa tarea?
> - a. La lista se bloquea permanentemente generando un interbloqueo (deadlock) de lectura.
> - b. El Trabajador 1 es forzado a ceder la 'Tarea A' al Trabajador 2.
> - c. El sistema duplicará la 'Tarea A' automáticamente para satisfacer al Trabajador 2.
> - d. El Trabajador 2 intentará eliminar o acceder a un elemento de la lista que ya fue modificado o vaciado, generando un error.

> [!success]- Respuesta
>
> - d. ✅ El Trabajador 2 intentará eliminar o acceder a un elemento de la lista que ya fue modificado o vaciado, generando un error.
>
> *Por qué:* Ambos vieron la lista no vacía; el segundo intenta sacar un elemento que ya no está y falla (p. ej. `IndexOutOfBoundsException`). [[04 - Cerrojos#4.1 Introducción a los sincronizadores|Ver 4.1 · Introducción a los sincronizadores]]

> [!question] P177 · Orden correcto y bajo condiciones
> La capacidad de sincronización conocida como `______` asegura que la ejecución de los hilos se realice en el orden correcto y bajo los estados o premisas necesarias.

> [!success]- Respuesta
>
> ✅ **coordinación**
>
> *Por qué:* La coordinación hace que los hilos avancen en el orden y bajo las condiciones necesarias. [[04 - Cerrojos#4.1 Introducción a los sincronizadores|Ver 4.1 · Introducción a los sincronizadores]]

> [!question] P178 · volatile y la caché
> Al declarar un campo como volatile, se obliga a la JVM a evitar el almacenamiento del valor en la memoria `______` del hilo, realizando accesos directos a la RAM principal.

> [!success]- Respuesta
>
> ✅ **caché (local)**
>
> *Por qué:* `volatile` obliga a leer y escribir en la memoria principal, no en la caché/registros del núcleo. [[04 - Cerrojos#4.1 Introducción a los sincronizadores|Ver 4.1 · Introducción a los sincronizadores]]

> [!question] P179 · Contenedor de un inmutable
> Una clase que contiene una referencia a un objeto inmutable seguirá sin ser thread-safe si la propia clase contenedora es `______` y sus métodos de modificación no están sincronizados.

> [!success]- Respuesta
>
> ✅ **mutable**
>
> *Por qué:* Si la clase contenedora es mutable y sus métodos de modificación no están sincronizados, no es *thread-safe* aunque su contenido lo sea. [[04 - Cerrojos#4.1 Introducción a los sincronizadores|Ver 4.1 · Introducción a los sincronizadores]]

#### Cuestionario 4-2 · 4.2 Volatile

> [!question] P180 · volatile ligero
> ¿Por qué la palabra reservada volatile se considera un mecanismo de sincronización ligero en Java?
> - a. Porque garantiza la exclusión mutua mediante un algoritmo de bloqueo optimista sin operaciones CAS.
> - b. Porque requiere poco código y supone muy poca sobrecarga en tiempo de ejecución al no utilizar bloqueos del sistema operativo.
> - c. Porque convierte automáticamente las operaciones compuestas como i++ en instrucciones atómicas del procesador.
> - d. Porque suspende temporalmente los hilos secundarios para permitir que el hilo principal lea el valor directo de la memoria.

> [!success]- Respuesta
>
> - b. ✅ Porque requiere poco código y supone muy poca sobrecarga en tiempo de ejecución al no utilizar bloqueos del sistema operativo.
>
> *Por qué:* Requiere poco código y apenas tiene coste: no usa bloqueos ni suspende hilos. No da exclusión mutua ni hace atómico `i++`. [[04 - Cerrojos#4.2 Volatile|Ver 4.2 · Volatile]]

> [!question] P181 · Limitación de volatile
> ¿Cuál es la principal limitación de una variable declarada como volatile en comparación con los bloques synchronized?
> - a. Solo puede aplicarse a tipos primitivos enteros como int o long, excluyendo referencias a objetos.
> - b. Impide que los hilos secundarios lean el valor actualizado a menos que la variable sea estática.
> - c. Garantiza la exclusión mutua, pero no fuerza la actualización de la variable en la memoria principal.
> - d. Resuelve los problemas de visibilidad entre hilos, pero NO garantiza la exclusión mutua.

> [!success]- Respuesta
>
> - d. ✅ Resuelve los problemas de visibilidad entre hilos, pero NO garantiza la exclusión mutua.
>
> *Por qué:* Resuelve la visibilidad, pero no garantiza la exclusión mutua. [[04 - Cerrojos#4.2 Volatile|Ver 4.2 · Volatile]]

> [!question] P182 · contador++ con volatile
> Suponga que una variable volatile llamada contador es incrementada mediante la instrucción contador++. ¿Por qué esta operación NO es segura en un entorno multihilo (thread-safe)?
> - a. Porque la palabra reservada volatile deshabilita la lectura en la memoria caché del hilo ejecutante.
> - b. Porque contador++ es una secuencia compuesta de lectura, modificación y escritura (read-modify-write) que no se ejecuta de forma atómica.
> - c. Porque la máquina virtual de Java invalida la referencia de la variable tras cada actualización no sincronizada.
> - d. Porque las variables volatile impiden que múltiples hilos lean simultáneamente su valor actual.

> [!success]- Respuesta
>
> - b. ✅ Porque contador++ es una secuencia compuesta de lectura, modificación y escritura (read-modify-write) que no se ejecuta de forma atómica.
>
> *Por qué:* `++` es leer-modificar-escribir: tres pasos no atómicos que pueden intercalarse. [[04 - Cerrojos#4.2 Volatile|Ver 4.2 · Volatile]]

> [!question] P183 · Condición para volatile
> ¿Cuál de las siguientes condiciones DEBE cumplirse obligatoriamente para poder utilizar una variable de instancia volatile de manera thread-safe?
> - a. Que la escritura del nuevo valor de la variable no dependa en absoluto de su valor actual.
> - b. Que la variable forme parte de un invariante que relacione múltiples campos dentro de la clase.
> - c. Que la variable sea modificada simultáneamente por al menos dos hilos distintos en cada ciclo de ejecución.
> - d. Que el acceso a la variable se realice exclusivamente a través de métodos definidos como synchronized.

> [!success]- Respuesta
>
> - a. ✅ Que la escritura del nuevo valor de la variable no dependa en absoluto de su valor actual.
>
> *Por qué:* La escritura no puede depender del valor actual (ni formar parte de un invariante con otros campos). [[04 - Cerrojos#4.2 Volatile|Ver 4.2 · Volatile]]

> [!question] P184 · Dos campos volatile con invariante
> Considere una clase con los campos volatile int extremoInferior y volatile int extremoSuperior sujeta a la regla $extremoInferior \le extremoSuperior$. ¿Por qué volatile NO garantiza la seguridad multihilo al actualizar ambos campos?
> - a. Porque el compilador reemplaza automáticamente los valores volatile por copias locales guardadas en registros de la CPU.
> - b. Porque declarar variables como volatile impide que dos campos de la misma clase pertenezcan al mismo tipo primitivo.
> - c. Porque la comprobación del invariante y la escritura subsiguiente de las dos variables no ocurren de manera atómica.
> - d. Porque volatile obliga a que el valor de extremoSuperior se reduzca en cada actualización.

> [!success]- Respuesta
>
> - c. ✅ Porque la comprobación del invariante y la escritura subsiguiente de las dos variables no ocurren de manera atómica.
>
> *Por qué:* Comprobar `inferior <= superior` y escribir no es atómico, así que otro hilo puede romper el invariante en medio. [[04 - Cerrojos#4.2 Volatile|Ver 4.2 · Volatile]]

> [!question] P185 · Referencia volatile a un mutable
> ¿Qué ocurre cuando una referencia a un objeto contenedor mutable se declara como volatile?
> - a. El objeto se vuelve inmutable inmediatamente, impidiendo cualquier modificación posterior de sus atributos internos.
> - b. Todos los métodos y atributos internos del objeto contenido pasan a ser automáticamente atómicos y thread-safe.
> - c. Se garantiza la visibilidad de la referencia al objeto, pero los atributos internos del contenedor no quedan protegidos.
> - d. Se genera una excepción de tiempo de ejecución si dos hilos intentan acceder al objeto al mismo tiempo.

> [!success]- Respuesta
>
> - c. ✅ Se garantiza la visibilidad de la referencia al objeto, pero los atributos internos del contenedor no quedan protegidos.
>
> *Por qué:* Solo se hace visible la referencia; los atributos internos del objeto no quedan protegidos. [[04 - Cerrojos#4.2 Volatile|Ver 4.2 · Volatile]]

> [!question] P186 · Uso apropiado de volatile
> ¿En cuál de los siguientes escenarios es APROPIADO y seguro utilizar una variable de instancia volatile?
> - a. Una pila compartida en la que varios hilos insertan y extraen elementos de forma concurrente.
> - b. Una variable que actúa como una bandera (flag) de estado para indicar la detención de un hilo en segundo plano.
> - c. Un saldo bancario actualizado simultáneamente mediante operaciones de abono y cargo desde distintos hilos.
> - d. Un contador de visitas global que es incrementado por múltiples hilos concurrentes.

> [!success]- Respuesta
>
> - b. ✅ Una variable que actúa como una bandera (flag) de estado para indicar la detención de un hilo en segundo plano.
>
> *Por qué:* Una bandera de parada escrita por un hilo y leída por otro es el caso típico. Pila, saldo y contador necesitan atomicidad. [[04 - Cerrojos#4.2 Volatile|Ver 4.2 · Volatile]]

> [!question] P187 · No ver cambios ajenos
> En el contexto de la memoria del sistema, ¿qué fenómeno impide que un hilo detecte los cambios realizados por otro hilo sobre una variable no volatile?
> - a. La retención del valor de la variable en la memoria caché local o registros de la CPU del hilo lector.
> - b. El lanzamiento silencioso de una condición de carrera que cancela la ejecución del hilo modificador.
> - c. El bloqueo del sistema operativo que congela la ejecución del hilo lector durante la escritura.
> - d. La conversión de la variable a una constante de tiempo de compilación por parte del ejecutable.

> [!success]- Respuesta
>
> - a. ✅ La retención del valor de la variable en la memoria caché local o registros de la CPU del hilo lector.
>
> *Por qué:* El hilo lector usa la copia en caché o registros de su núcleo y no relee la memoria principal. [[04 - Cerrojos#4.2 Volatile|Ver 4.2 · Volatile]]

> [!question] P188 · Un escritor, muchos lectores
> ¿Por qué el uso de volatile evita la sobrecarga de sincronización pesada en patrones con un único hilo escritor y múltiples hilos lectores?
> - a. Porque activa internamente un semáforo binario que coordina la lectura sin bloquear la memoria.
> - b. Porque los hilos lectores adquieren automáticamente el cerrojo intrínseco del objeto sin sintaxis synchronized.
> - c. Porque la escritura se propaga a la memoria principal y los lectores obtienen el valor actualizado sin sufrir cambios de contexto.
> - d. Porque la JVM pausa a los lectores únicamente durante un microsegundo cuando el escritor efectúa el cambio.

> [!success]- Respuesta
>
> - c. ✅ Porque la escritura se propaga a la memoria principal y los lectores obtienen el valor actualizado sin sufrir cambios de contexto.
>
> *Por qué:* La escritura llega a memoria principal y los lectores ven el valor sin cerrojos ni cambios de contexto. [[04 - Cerrojos#4.2 Volatile|Ver 4.2 · Volatile]]

> [!question] P189 · Temperatura volatile
> Si un hilo en segundo plano actualiza periódicamente una variable volatile de temperatura y varios hilos de la interfaz solo la leen, ¿por qué es un diseño correcto?
> - a. Porque la lectura de una variable volatile por parte de los lectores suspende al hilo en segundo plano.
> - b. Porque las variables volatile se escriben directamente en el disco duro para persistir su valor.
> - c. Porque volatile genera un bucle CAS implícito alrededor del atributo cada vez que es consultado.
> - d. Porque al haber un solo hilo modificador, la lectura no requiere atomicidad compuesta ni depende de invariantes.

> [!success]- Respuesta
>
> - d. ✅ Porque al haber un solo hilo modificador, la lectura no requiere atomicidad compuesta ni depende de invariantes.
>
> *Por qué:* Con un solo escritor y escrituras que no dependen del valor anterior, solo hace falta visibilidad. [[04 - Cerrojos#4.2 Volatile|Ver 4.2 · Volatile]]

> [!question] P190 · volatile y reordenamiento
> ¿Qué efecto tiene la palabra clave volatile sobre el reordenamiento de instrucciones por parte del compilador o la CPU?
> - a. Obliga al procesador a ejecutar todas las instrucciones del programa en un único núcleo de CPU.
> - b. Permite que el compilador reordene libremente las escrituras siempre que la variable no sea final.
> - c. Establece barreras de memoria que impiden reordenar lecturas y escrituras alrededor de la variable volatile.
> - d. Desactiva por completo cualquier optimización de código en toda la máquina virtual de Java.

> [!success]- Respuesta
>
> - c. ✅ Establece barreras de memoria que impiden reordenar lecturas y escrituras alrededor de la variable volatile.
>
> *Por qué:* Pone barreras de memoria (*happens-before*) que impiden reordenar los accesos alrededor de la variable. [[04 - Cerrojos#4.2 Volatile|Ver 4.2 · Volatile]]

> [!question] P191 · Omitir volatile en la demo
> ¿Qué ocurre en la práctica si se omite la palabra clave volatile en la variable compartida del proyecto de demostración?
> - a. El compilador de Java rechaza el código fuente por falta de sincronización.
> - b. El sistema operativo fuerza un cambio de contexto que sincroniza las cachés automáticamente.
> - c. El programa lanza inmediatamente una excepción de tipo NullPointerException.
> - d. El hilo observador puede entrar en un bucle infinito al no percatarse de los cambios hechos por el hilo escritor.

> [!success]- Respuesta
>
> - d. ✅ El hilo observador puede entrar en un bucle infinito al no percatarse de los cambios hechos por el hilo escritor.
>
> *Por qué:* El hilo observador puede quedarse leyendo su copia en caché y no ver nunca el cambio: bucle infinito. [[04 - Cerrojos#4.2 Volatile|Ver 4.2 · Volatile]]

> [!question] P192 · Actualización perdida
> ¿Cuál es el término técnico utilizado para describir el error cuando dos actualizaciones superpuestas producen la pérdida de una modificación?
> - a. Interbloqueo o interrupción de recursos (deadlock).
> - b. Inanición de hilos por prioridad (starvation).
> - c. Condición de carrera (race condition) del tipo lectura-modificación-escritura (read-modify-write).
> - d. Fuga de memoria por referencia volátil (memory leak).

> [!success]- Respuesta
>
> - c. ✅ Condición de carrera (race condition) del tipo lectura-modificación-escritura (read-modify-write).
>
> *Por qué:* Es una condición de carrera del tipo *read-modify-write*. [[04 - Cerrojos#4.2 Volatile|Ver 4.2 · Volatile]]

> [!question] P193 · Visibilidad en primitivos
> ¿Cuál de las siguientes afirmaciones sobre la visibilidad de las variables primitivas en Java es CORRECTA según el material de estudio?
> - a. La visibilidad solo falla al utilizar tipos de 64 bits como double o long, pero es automática en int.
> - b. Declarar un método como public otorga visibilidad de memoria inmediata a todas sus variables locales.
> - c. Los tipos primitivos como int o boolean son inherentemente seguros para hilos (thread-safe).
> - d. La visibilidad de los cambios en variables primitivas entre hilos no está implementada por defecto.

> [!success]- Respuesta
>
> - d. ✅ La visibilidad de los cambios en variables primitivas entre hilos no está implementada por defecto.
>
> *Por qué:* No está implementada por defecto: los primitivos no son *thread-safe*. [[04 - Cerrojos#4.2 Volatile|Ver 4.2 · Volatile]]

> [!question] P194 · Inicialización única
> Si un atributo se modifica únicamente una vez durante la inicialización tardía y después solo se lee, ¿por qué volatile es suficiente?
> - a. Porque volatile bloquea las lecturas concurrentes hasta que la inicialización se complete.
> - b. Porque obliga al recolector de basura a congelar la dirección del objeto en la memoria Heap.
> - c. Porque una vez escrito, el único requisito para los hilos lectores es percibir ese nuevo estado correctamente.
> - d. Porque impide que dos hilos lean el atributo en instantes de tiempo distintos.

> [!success]- Respuesta
>
> - c. ✅ Porque una vez escrito, el único requisito para los hilos lectores es percibir ese nuevo estado correctamente.
>
> *Por qué:* Tras una sola escritura los lectores solo necesitan ver el nuevo estado: basta con visibilidad. [[04 - Cerrojos#4.2 Volatile|Ver 4.2 · Volatile]]

> [!question] P195 · Contador con volatile
> ¿Por qué NO se debe emplear volatile en una variable que sirve como contador de eventos actualizado por múltiples hilos al mismo tiempo?
> - a. Porque incrementar un contador exige leer su valor previo, operar y escribir, careciendo de exclusión mutua.
> - b. Porque las variables volatile solo permiten almacenar tipos booleanos o referencias nulas.
> - c. Porque causa que el hilo principal entre en una pausa activa de forma indefinida.
> - d. Porque la velocidad de la CPU disminuye drásticamente al leer la variable más de una vez por segundo.

> [!success]- Respuesta
>
> - a. ✅ Porque incrementar un contador exige leer su valor previo, operar y escribir, careciendo de exclusión mutua.
>
> *Por qué:* Incrementar exige leer, operar y escribir sin exclusión mutua: se pierden incrementos. Se usa `AtomicInteger` o `synchronized`. [[04 - Cerrojos#4.2 Volatile|Ver 4.2 · Volatile]]

> [!question] P196 · volatile vs AtomicInteger
> ¿Cómo se compara volatile con una variable atómica como AtomicInteger en términos de garantías de sincronización?
> - a. AtomicInteger es idéntico a volatile en funcionalidad, cambiando únicamente la sintaxis de sus métodos.
> - b. volatile es más costoso en rendimiento porque genera transiciones de contexto al kernel del sistema operativo.
> - c. volatile solo ofrece visibilidad, mientras que AtomicInteger ofrece visibilidad y atomicidad en operaciones compuestas.
> - d. volatile bloquea todos los núcleos de la CPU durante la lectura, mientras que AtomicInteger no utiliza la RAM.

> [!success]- Respuesta
>
> - c. ✅ volatile solo ofrece visibilidad, mientras que AtomicInteger ofrece visibilidad y atomicidad en operaciones compuestas.
>
> *Por qué:* `volatile` da solo visibilidad; `AtomicInteger` da visibilidad y atomicidad en operaciones compuestas (`incrementAndGet()`...). [[04 - Cerrojos#4.2 Volatile|Ver 4.2 · Volatile]]

> [!question] P197 · Escritura volatile
> ¿Qué sucede en el subsistema de memoria cuando un hilo escribe en una variable declarada como volatile?
> - a. La variable incrementa su tamaño en bits para reservar espacio de sincronización.
> - b. El nuevo valor se escribe en la memoria principal e invalida la copia presente en las cachés de otros núcleos.
> - c. Se crea una copia local de la variable en cada hilo del sistema, bloqueando la pila de ejecución.
> - d. La máquina virtual de Java detiene a todos los demás hilos en ejecución hasta que el dato se guarde en disco.

> [!success]- Respuesta
>
> - b. ✅ El nuevo valor se escribe en la memoria principal e invalida la copia presente en las cachés de otros núcleos.
>
> *Por qué:* Se escribe en memoria principal y se invalidan las copias en caché de otros núcleos. [[04 - Cerrojos#4.2 Volatile|Ver 4.2 · Volatile]]

> [!question] P198 · Alcance de volatile
> En la declaración public volatile int valor;, ¿cuál es el alcance garantizado por la palabra reservada volatile?
> - a. Cualquier operación matemática compuesta realizada sobre valor se ejecutará en exclusión mutua.
> - b. Cualquier lectura de valor por parte de cualquier hilo devolverá la última escritura realizada por cualquier hilo.
> - c. El valor de la variable se mantendrá inalterable durante toda la vida útil de la aplicación.
> - d. No se permitirá que más de un hilo lea valor simultáneamente para evitar conflictos de lectura.

> [!success]- Respuesta
>
> - b. ✅ Cualquier lectura de valor por parte de cualquier hilo devolverá la última escritura realizada por cualquier hilo.
>
> *Por qué:* Cualquier lectura devuelve la última escritura de cualquier hilo. No hay exclusión mutua. [[04 - Cerrojos#4.2 Volatile|Ver 4.2 · Volatile]]

> [!question] P199 · Garantía de volatile
> El modificador volatile en Java garantiza únicamente la propiedad de `______` , asegurando que los cambios realizados por un hilo sean vistos de inmediato por todos los demás hilos.

> [!success]- Respuesta
>
> ✅ **visibilidad**
>
> *Por qué:* Solo visibilidad, no atomicidad ni exclusión mutua. [[04 - Cerrojos#4.2 Volatile|Ver 4.2 · Volatile]]

> [!question] P200 · contador++ no atómico
> Una operación compuesta clásica como contador++ no es segura con variables volatile porque se trata de una secuencia no atómica del tipo `______`

> [!success]- Respuesta
>
> ✅ *read-modify-write* (leer-modificar-escribir)
>
> *Por qué:* Leer el valor, sumarle 1 y escribirlo son tres pasos que otro hilo puede intercalar. [[04 - Cerrojos#4.2 Volatile|Ver 4.2 · Volatile]]

> [!question] P201 · Escritura y lectura volatile
> Entre una operación de escritura y una posterior operación de lectura sobre una variable volatile, la especificación de Java garantiza automáticamente una relación de tipo `______`

> [!success]- Respuesta
>
> ✅ *happens-before* (sucede-antes)
>
> *Por qué:* Una escritura en una variable `volatile` sucede-antes que cualquier lectura posterior de esa variable: lo escrito es visible. [[04 - Cerrojos#4.2 Volatile|Ver 4.2 · Volatile]]

> [!question] P202 · volatile e invariantes
> Una variable volatile no puede utilizarse de forma segura cuando participa en un `______` con otras variables de instancia, ya que la comprobación y la actualización no se ejecutan de forma atómica.

> [!success]- Respuesta
>
> ✅ **invariante**
>
> *Por qué:* Si debe cumplir una relación con otros campos, comprobar y actualizar no es atómico. [[04 - Cerrojos#4.2 Volatile|Ver 4.2 · Volatile]]

> [!question] P203 · Lo único que resuelve volatile
> Al no requerir la adquisición de un cerrojo explícito, la palabra clave volatile reduce la sobrecarga en tiempo de ejecución, pero su inconveniente es que sólo resuelve problemas de `______`

> [!success]- Respuesta
>
> ✅ **visibilidad**
>
> *Por qué:* No da exclusión mutua ni atomicidad en operaciones compuestas. [[04 - Cerrojos#4.2 Volatile|Ver 4.2 · Volatile]]

#### Cuestionario 4-3 · 4.3 Cerrojo intrínseco

> [!question] P204 · Componentes de un monitor
> ¿Cuáles son los dos componentes principales que constituyen la construcción de sincronización de alto nivel conocida como monitor?
> - a. Un cerrojo de lectura y un cerrojo de escritura independientes.
> - b. Un cerrojo implícito (mutex) y una variable de condición de sincronización implícita.
> - c. Un cerrojo explícito ReentrantLock y un semáforo binario.
> - d. Una variable de instancia volatile y una barrera de sincronización Phaser.

> [!success]- Respuesta
>
> - b. ✅ Un cerrojo implícito (mutex) y una variable de condición de sincronización implícita.
>
> *Por qué:* Cerrojo implícito (mutex) + variable de condición implícita (`wait/notify`). [[04 - Cerrojos#4.3 Cerrojo intrínseco|Ver 4.3 · Cerrojo intrínseco]]

> [!question] P205 · Métodos no sincronizados
> ¿Cómo afecta la ejecución de un método sincronizado en Java a otros métodos de la misma clase que NO están definidos como synchronized?
> - a. Provoca que la JVM lance una excepción de concurrencia si intentan acceder al mismo objeto.
> - b. Los bloquea automáticamente hasta que el método sincronizado finalice su ejecución.
> - c. No les afecta en absoluto, ya que los métodos no sincronizados no requieren adquirir el cerrojo intrínseco para ejecutarse.
> - d. Los obliga a ejecutarse en un hilo secundario separado asignado por la JVM.

> [!success]- Respuesta
>
> - c. ✅ No les afecta en absoluto, ya que los métodos no sincronizados no requieren adquirir el cerrojo intrínseco para ejecutarse.
>
> *Por qué:* Un método sin `synchronized` no pide el cerrojo, así que puede ejecutarse aunque otro hilo esté dentro de un método sincronizado del mismo objeto. [[04 - Cerrojos#4.3 Cerrojo intrínseco|Ver 4.3 · Cerrojo intrínseco]]

> [!question] P206 · Método synchronized
> Al aplicar la palabra reservada synchronized en la definición de un método, ¿en qué se convierte el bloque de código de dicho método?
> - a. En un proceso asíncrono no bloqueante ejecutado en segundo plano.
> - b. En una sección crítica accesible bajo exclusión mutua.
> - c. En una variable inmutable de solo lectura protegida contra modificaciones.
> - d. En una barrera de sincronización cíclica para múltiples hilos.

> [!success]- Respuesta
>
> - b. ✅ En una sección crítica accesible bajo exclusión mutua.
>
> *Por qué:* Su cuerpo pasa a ser una sección crítica con exclusión mutua sobre el cerrojo del objeto. [[04 - Cerrojos#4.3 Cerrojo intrínseco|Ver 4.3 · Cerrojo intrínseco]]

> [!question] P207 · println dentro del bloque
> ¿Por qué es importante colocar las sentencias de salida por pantalla (System.out.println) dentro de los bloques o métodos sincronizados al diagnosticar aplicaciones multihilo?
> - a. Porque convierte automáticamente la consola de salida en una variable con semántica volatile.
> - b. Porque la JVM prohíbe escribir en la consola del sistema desde hilos no sincronizados.
> - c. Porque elimina el costo de los cambios de contexto del sistema operativo durante la impresión.
> - d. Para asegurar que la impresión se realice en el orden real de ejecución bajo exclusión mutua, evitando solapamientos engañosos.

> [!success]- Respuesta
>
> - d. ✅ Para asegurar que la impresión se realice en el orden real de ejecución bajo exclusión mutua, evitando solapamientos engañosos.
>
> *Por qué:* Si se imprime fuera, la salida puede salir desordenada respecto a lo que pasó de verdad; dentro, se imprime en el orden real bajo exclusión mutua. [[04 - Cerrojos#4.3 Cerrojo intrínseco|Ver 4.3 · Cerrojo intrínseco]]

> [!question] P208 · Quién da la exclusión mutua
> ¿Qué componente del monitor asegura que solo un hilo a la vez pueda ejecutar el código dentro de un método synchronized?
> - a. El recolector de basura de la JVM.
> - b. El cerrojo implícito (mutex).
> - c. La variable de condición implícita.
> - d. El hilo principal o llamador del sistema.

> [!success]- Respuesta
>
> - b. ✅ El cerrojo implícito (mutex).
>
> *Por qué:* El cerrojo implícito (mutex). La variable de condición sirve para esperar, no para excluir. [[04 - Cerrojos#4.3 Cerrojo intrínseco|Ver 4.3 · Cerrojo intrínseco]]

> [!question] P209 · Cerrojo habitual
> En las sentencias o bloques synchronized, ¿qué objeto se utiliza más comúnmente como cerrojo intrínseco en métodos de instancia?
> - a. Una instancia de la clase ThreadLocal vinculada al hilo.
> - b. Un objeto de la interfaz Lock instanciado localmente.
> - c. El propio objeto que está ejecutando el método (this).
> - d. El hilo principal de la aplicación Java.

> [!success]- Respuesta
>
> - c. ✅ El propio objeto que está ejecutando el método (this).
>
> *Por qué:* En métodos de instancia se suele usar `this`, el propio objeto. [[04 - Cerrojos#4.3 Cerrojo intrínseco|Ver 4.3 · Cerrojo intrínseco]]

> [!question] P210 · Ventaja de los bloques
> A diferencia de sincronizar un método completo, ¿qué posibilidad ofrece el uso de bloques synchronized respecto al cerrojo intrínseco?
> - a. Prohíbe usar la referencia this como parámetro de sincronización.
> - b. Exige que el objeto cerrojo sea siempre una instancia de una clase atómica.
> - c. Obliga a emplear siempre la referencia Class asociada a la clase actual.
> - d. Permite utilizar cualquier objeto como cerrojo, incluso uno creado explícitamente con ese propósito.

> [!success]- Respuesta
>
> - d. ✅ Permite utilizar cualquier objeto como cerrojo, incluso uno creado explícitamente con ese propósito.
>
> *Por qué:* Un bloque `synchronized (obj)` admite cualquier objeto como cerrojo, también uno creado a propósito (`private final Object lock`). [[04 - Cerrojos#4.3 Cerrojo intrínseco|Ver 4.3 · Cerrojo intrínseco]]

> [!question] P211 · Cerrojo implícito
> El componente del monitor denominado 'cerrojo implícito' también se conoce técnicamente como:
> - a. Mutex
> - b. Semáforo
> - c. Barrera de fase
> - d. Phaser

> [!success]- Respuesta
>
> - a. ✅ Mutex
>
> *Por qué:* Es un mutex (*mutual exclusion*). [[04 - Cerrojos#4.3 Cerrojo intrínseco|Ver 4.3 · Cerrojo intrínseco]]

> [!question] P212 · Entrar en synchronized
> ¿Qué acción realiza un hilo al ingresar con éxito a un método o bloque synchronized en Java?
> - a. Adquiere el cerrojo intrínseco (mutex) asociado al objeto monitor.
> - b. Inhabilita el recolector de basura de la JVM durante la ejecución del bloque.
> - c. Suspende la ejecución de los demás procesos activos en el sistema operativo.
> - d. Duplica la instancia del objeto en memoria para trabajar sobre una copia privada.

> [!success]- Respuesta
>
> - a. ✅ Adquiere el cerrojo intrínseco (mutex) asociado al objeto monitor.
>
> *Por qué:* El hilo adquiere el cerrojo intrínseco del objeto monitor; al salir lo libera. [[04 - Cerrojos#4.3 Cerrojo intrínseco|Ver 4.3 · Cerrojo intrínseco]]

> [!question] P213 · Sintaxis del bloque
> ¿Cuál de las siguientes opciones muestra la estructura correcta de una sentencia de bloque sincronizado sobre el propio objeto?
> - a. synchronized (this) { / sección crítica / }
> - b. synchronized { this.lock(); }
> - c. synchronized.this() { / sección crítica / }
> - d. lock (this) { synchronized; }

> [!success]- Respuesta
>
> - a. ✅ synchronized (this) { / sección crítica / }
>
> *Por qué:* `synchronized (this) { ... }`. Las demás no son sintaxis Java. [[04 - Cerrojos#4.3 Cerrojo intrínseco|Ver 4.3 · Cerrojo intrínseco]]

> [!question] P214 · Dos hilos, mismo método synchronized
> Si dos hilos intentan ejecutar simultáneamente el mismo método synchronized sobre la misma instancia de un objeto, ¿cuál es el comportamiento de la JVM?
> - a. La JVM crea una nueva instancia del objeto para que el segundo hilo ejecute sin esperar.
> - b. La JVM lanza una excepción ConcurrentModificationException en el segundo hilo.
> - c. Un hilo adquiere el cerrojo y ejecuta el método, mientras que el otro queda suspendido a la espera de que se libere el cerrojo.
> - d. Ambos hilos ejecutan el método de manera paralela intercalando sus instrucciones.

> [!success]- Respuesta
>
> - c. ✅ Un hilo adquiere el cerrojo y ejecuta el método, mientras que el otro queda suspendido a la espera de que se libere el cerrojo.
>
> *Por qué:* Uno coge el cerrojo y ejecuta; el otro queda BLOCKED hasta que se libere. [[04 - Cerrojos#4.3 Cerrojo intrínseco|Ver 4.3 · Cerrojo intrínseco]]

> [!question] P215 · Cerrojo + condición
> El mecanismo de sincronización de alto nivel que combina un cerrojo implícito y una variable de condición implícita se denomina:
> - a. Monitor
> - b. Contenedor
> - c. Canal
> - d. Conector

> [!success]- Respuesta
>
> - a. ✅ Monitor
>
> *Por qué:* Es la definición de monitor. [[04 - Cerrojos#4.3 Cerrojo intrínseco|Ver 4.3 · Cerrojo intrínseco]]

> [!question] P216 · Bloques frente a métodos
> ¿Por qué la sincronización mediante bloques synchronized puede ser preferible a la sincronización de métodos completos?
> - a. Permite reducir el alcance de la sección crítica estrictamente al código que manipula el recurso compartido.
> - b. Porque los bloques sincronizados se ejecutan en hardware dedicado del procesador.
> - c. Porque los bloques sincronizados garantizan la inmunidad total contra interbloqueos.
> - d. Porque los bloques sincronizados no requieren adquirir un cerrojo intrínseco.

> [!success]- Respuesta
>
> - a. ✅ Permite reducir el alcance de la sección crítica estrictamente al código que manipula el recurso compartido.
>
> *Por qué:* Permiten reducir la sección crítica a lo que toca el recurso compartido, con menos contención. No evitan interbloqueos y siguen usando cerrojo. [[04 - Cerrojos#4.3 Cerrojo intrínseco|Ver 4.3 · Cerrojo intrínseco]]

> [!question] P217 · Método no sincronizado concurrente
> Si un método en una clase es synchronized y otro método en la misma clase NO es synchronized, ¿qué ocurre si el hilo A ejecuta el método synchronized y el hilo B intenta ejecutar el método no sincronizado sobre el mismo objeto al mismo tiempo?
> - a. La JVM detiene ambos hilos notificando un conflicto de acceso.
> - b. El hilo A cancela su ejecución para ceder prioridad al hilo B.
> - c. El hilo B es suspendido hasta que el hilo A libere el cerrojo del objeto.
> - d. El hilo B ejecuta el método no sincronizado inmediatamente sin esperar.

> [!success]- Respuesta
>
> - d. ✅ El hilo B ejecuta el método no sincronizado inmediatamente sin esperar.
>
> *Por qué:* B no pide el cerrojo, así que entra sin esperar (y puede ver datos a medias). [[04 - Cerrojos#4.3 Cerrojo intrínseco|Ver 4.3 · Cerrojo intrínseco]]

> [!question] P218 · Sin sincronización
> ¿Cuál es la consecuencia directa de no garantizar el orden de ejecución de hilos sobre variables compartidas mutables sin sincronización?
> - a. La JVM fuerza la ejecución síncrona en el hilo principal para corregir el acceso.
> - b. La JVM detiene la ejecución arrojando un error de compilación.
> - c. El recurso compartido se convierte de forma automática en una constante inmutable.
> - d. Ocurren condiciones de carrera (race conditions) que corrompen el estado del recurso compartido.

> [!success]- Respuesta
>
> - d. ✅ Ocurren condiciones de carrera (race conditions) que corrompen el estado del recurso compartido.
>
> *Por qué:* Sin control del orden de acceso se producen condiciones de carrera que corrompen el estado. [[04 - Cerrojos#4.3 Cerrojo intrínseco|Ver 4.3 · Cerrojo intrínseco]]

> [!question] P219 · Régimen de synchronized
> ¿Bajo qué régimen de acceso se ejecuta el código situado dentro de una sentencia synchronized?
> - a. En un entorno aislado protegido de la recolección de basura.
> - b. En una sección crítica bajo exclusión mutua.
> - c. En una ejecución paralela desacoplada de la JVM.
> - d. En un bucle de espera activa (busy-waiting).

> [!success]- Respuesta
>
> - b. ✅ En una sección crítica bajo exclusión mutua.
>
> *Por qué:* Sección crítica bajo exclusión mutua. [[04 - Cerrojos#4.3 Cerrojo intrínseco|Ver 4.3 · Cerrojo intrínseco]]

> [!question] P220 · Cerrojo + condición implícitos
> El concepto de `______` en Java combina un mecanismo de exclusión mutua y una variable de condición de sincronización implícita para coordinar el acceso a secciones críticas.

> [!success]- Respuesta
>
> ✅ **monitor**
>
> *Por qué:* Exclusión mutua + variable de condición implícita. [[04 - Cerrojos#4.3 Cerrojo intrínseco|Ver 4.3 · Cerrojo intrínseco]]

> [!question] P221 · Cerrojo de cada objeto
> Cada objeto en Java tiene un cerrojo `______` asociado a él que permite implementar exclusión mutua mediante la palabra clave synchronized.

> [!success]- Respuesta
>
> ✅ **intrínseco (implícito)**
>
> *Por qué:* Todo objeto Java tiene un cerrojo intrínseco que usa `synchronized`. [[04 - Cerrojos#4.3 Cerrojo intrínseco|Ver 4.3 · Cerrojo intrínseco]]

> [!question] P222 · Volver a adquirir el mismo cerrojo
> La propiedad de la sincronización que permite a un hilo adquirir varias veces un mismo cerrojo intrínseco que ya posee se conoce como sincronización `______`

> [!success]- Respuesta
>
> ✅ **reentrante**
>
> *Por qué:* Un hilo que ya tiene el cerrojo puede volver a entrar en otro bloque sincronizado con el mismo cerrojo sin bloquearse. [[04 - Cerrojos#4.3 Cerrojo intrínseco|Ver 4.3 · Cerrojo intrínseco]]

> [!question] P223 · Al salir del bloque
> Al salir de un bloque sincronizado, el cerrojo intrínseco garantiza la `______` de las modificaciones escribiendo los valores cacheados directamente en la memoria principal.

> [!success]- Respuesta
>
> ✅ **visibilidad**
>
> *Por qué:* Al liberar el cerrojo los valores cacheados se escriben en memoria principal y el siguiente hilo los ve. [[04 - Cerrojos#4.3 Cerrojo intrínseco|Ver 4.3 · Cerrojo intrínseco]]

> [!question] P224 · Liberar antes de adquirir
> La relación formal que establece Java para garantizar que la liberación de un cerrojo por un hilo sea visible antes de que otro hilo lo adquiera se denomina `______`

> [!success]- Respuesta
>
> ✅ *happens-before* (sucede-antes)
>
> *Por qué:* La liberación de un cerrojo sucede-antes que la siguiente adquisición del mismo cerrojo. [[04 - Cerrojos#4.3 Cerrojo intrínseco|Ver 4.3 · Cerrojo intrínseco]]

> [!question] P225 · Cerrojo como atributo
> Cuando una variable usada como cerrojo en un bloque sincronizado deba ser definida como atributo de clase, se recomienda que sea final y `______` para evitar que cambie su referencia o sufra interferencias externas.

> [!success]- Respuesta
>
> ✅ `private`
>
> *Por qué:* `private final Object lock = new Object();`: `final` para que no cambie la referencia y `private` para que nadie de fuera sincronice con él. [[04 - Cerrojos#4.3 Cerrojo intrínseco|Ver 4.3 · Cerrojo intrínseco]]

> [!question] P226 · Sincronizar con el propio objeto
> Para sincronizar un bloque de código dentro de un método de instancia utilizando el propio cerrojo del objeto actual, se pasa la palabra reservada `______` como parámetro a synchronized.

> [!success]- Respuesta
>
> ✅ `this`
>
> *Por qué:* `synchronized (this) { ... }`. [[04 - Cerrojos#4.3 Cerrojo intrínseco|Ver 4.3 · Cerrojo intrínseco]]

#### Cuestionario 4-6 · 4.6 Condiciones y wait/notify

> [!question] P227 · Qué hace wait()
> ¿Qué acción realiza automáticamente un hilo al invocar el método wait() dentro de un bloque sincronizado?
> - a. Finaliza su ejecución e interrumpe a los demás hilos que compiten por el monitor.
> - b. Libera el cerrojo intrínseco del monitor y pasa inmediatamente al estado WAITING.
> - c. Libera el cerrojo intrínseco y pasa directamente al estado TIMED_WAITING sin requerir notificación.
> - d. Mantiene retenido el cerrojo intrínseco y pasa al estado BLOCKED.

> [!success]- Respuesta
>
> - b. ✅ Libera el cerrojo intrínseco del monitor y pasa inmediatamente al estado WAITING.
>
> *Por qué:* Libera el cerrojo y pasa a WAITING hasta que lo notifiquen. Con `wait(ms)` sería TIMED_WAITING; nunca se queda con el cerrojo. [[04 - Cerrojos#4.6 Condiciones y wait/notify|Ver 4.6 · Condiciones y wait/notify]]

> [!question] P228 · Estado tras notify()
> Al llamar al método notify() sobre un objeto monitor, ¿a qué estado pasa el hilo que resulta seleccionado para ser despertado?
> - a. Permanecerá en estado WAITING hasta que el hilo llamador invoque también notifyAll().
> - b. Pasa del estado WAITING al estado BLOCKED.
> - c. Pasa del estado BLOCKED al estado WAITING.
> - d. Pasa del estado WAITING directamente a ejecución dentro de la sección crítica.

> [!success]- Respuesta
>
> - b. ✅ Pasa del estado WAITING al estado BLOCKED.
>
> *Por qué:* El hilo despertado pasa de WAITING a BLOCKED: tiene que esperar a re-adquirir el cerrojo. [[04 - Cerrojos#4.6 Condiciones y wait/notify|Ver 4.6 · Condiciones y wait/notify]]

> [!question] P229 · while con wait()
> ¿Por qué es imprescindible evaluar la condición centinela dentro de un bucle while al usar el método wait()?
> - a. Porque la sintaxis de Java prohíbe invocar el método wait() dentro de una sentencia de control if.
> - b. Para protegerse frente a despertares espurios (spurious wakeups) y verificar que la condición sigue cumpliéndose al re-adquirir el cerrojo.
> - c. Porque el método notifyAll() elimina la condición de la memoria principal al ejecutarse.
> - d. Para evitar que el hilo consumidor adquiera múltiples cerrojos intrínsecos simultáneamente.

> [!success]- Respuesta
>
> - b. ✅ Para protegerse frente a despertares espurios (spurious wakeups) y verificar que la condición sigue cumpliéndose al re-adquirir el cerrojo.
>
> *Por qué:* Por la política *Signal and Continue* (Mesa), otro hilo puede cambiar la condición antes de que el despertado coja el cerrojo; además hay despertares espurios. El `while` vuelve a comprobarla. [[04 - Cerrojos#4.6 Condiciones y wait/notify|Ver 4.6 · Condiciones y wait/notify]]

> [!question] P230 · notify() vs notifyAll()
> ¿Qué diferencia existe entre invocar notify() y notifyAll() sobre un objeto sincronizado?
> - a. notifyAll() destruye la condición centinela, mientras que notify() la reinicia a cero.
> - b. notify() entrega inmediatamente el cerrojo al hilo despertado, mientras que notifyAll() elimina el cerrojo del monitor.
> - c. notify() solo se puede usar en métodos estáticos y notifyAll() en métodos de instancia.
> - d. notify() despierta a un único hilo no especificado de la cola de espera, mientras que notifyAll() despierta a todos los hilos que esperan en dicho cerrojo.

> [!success]- Respuesta
>
> - d. ✅ notify() despierta a un único hilo no especificado de la cola de espera, mientras que notifyAll() despierta a todos los hilos que esperan en dicho cerrojo.
>
> *Por qué:* `notify()` despierta a uno cualquiera; `notifyAll()` a todos los que esperan en ese monitor. Ninguno entrega el cerrojo. [[04 - Cerrojos#4.6 Condiciones y wait/notify|Ver 4.6 · Condiciones y wait/notify]]

> [!question] P231 · Reanudar tras notify()
> Cuando un hilo en estado WAITING es despertado mediante notify(), ¿qué requisito debe cumplir para reanudar la ejecución de la sección crítica?
> - a. El hilo principal debe llamar explícitamente al método join() sobre dicho hilo.
> - b. Debe invocar a su vez al método notify() para confirmar la recepción del evento.
> - c. Debe competir y re-adquirir el cerrojo intrínseco del monitor una vez que el hilo notificador lo libere.
> - d. Entra directamente a la sección crítica sin necesitar el cerrojo intrínseco.

> [!success]- Respuesta
>
> - c. ✅ Debe competir y re-adquirir el cerrojo intrínseco del monitor una vez que el hilo notificador lo libere.
>
> *Por qué:* Debe volver a competir por el cerrojo y adquirirlo cuando el notificador salga del bloque. [[04 - Cerrojos#4.6 Condiciones y wait/notify|Ver 4.6 · Condiciones y wait/notify]]

> [!question] P232 · Cuándo espera el productor
> En el patrón Productor-Consumidor implementado con monitores intrínsecos, ¿cuál es la condición lógica para suspender mediante wait() al hilo Productor?
> - a. Que la estructura de datos compartida esté completamente vacía.
> - b. Que no existan hilos consumidores en el estado BLOCKED.
> - c. Que el hilo consumidor haya liberado la memoria del sistema operativo.
> - d. Que la estructura de datos compartida se encuentre llena y no admita más elementos.

> [!success]- Respuesta
>
> - d. ✅ Que la estructura de datos compartida se encuentre llena y no admita más elementos.
>
> *Por qué:* Espera mientras el buffer está lleno. La a es la condición del consumidor. [[04 - Cerrojos#4.6 Condiciones y wait/notify|Ver 4.6 · Condiciones y wait/notify]]

> [!question] P233 · wait/notify sin el cerrojo
> ¿Qué ocurre si un hilo ejecuta los métodos wait(), notify() o notifyAll() sobre un objeto sin haber adquirido previamente su cerrojo intrínseco?
> - a. La llamada se convierte en una operación nula (no-op) ignorada silenciosamente.
> - b. La máquina virtual de Java lanza una excepción IllegalMonitorStateException en tiempo de ejecución.
> - c. El sistema operativo asigna automáticamente un cerrojo por defecto sin notificar ningún error.
> - d. El hilo entra en un bucle de espera activa (busy-waiting) consumiendo CPU.

> [!success]- Respuesta
>
> - b. ✅ La máquina virtual de Java lanza una excepción IllegalMonitorStateException en tiempo de ejecución.
>
> *Por qué:* Lanza `IllegalMonitorStateException` en tiempo de ejecución. [[04 - Cerrojos#4.6 Condiciones y wait/notify|Ver 4.6 · Condiciones y wait/notify]]

> [!question] P234 · Quién suspende dentro del monitor
> ¿Qué componente del monitor de Java es responsable de gestionar la suspensión de un hilo dentro de una sección crítica cuando este no puede continuar?
> - a. La variable de condición de sincronización implícita asociada al cerrojo intrínseco del objeto.
> - b. El hilo principal de ejecución a través del administrador de garbage collection.
> - c. El temporizador de transiciones del kernel del sistema operativo.
> - d. La tabla de dispersión de la primitiva atómica CAS (Compare-And-Swap).

> [!success]- Respuesta
>
> - a. ✅ La variable de condición de sincronización implícita asociada al cerrojo intrínseco del objeto.
>
> *Por qué:* La variable de condición implícita asociada al cerrojo del objeto. [[04 - Cerrojos#4.6 Condiciones y wait/notify|Ver 4.6 · Condiciones y wait/notify]]

> [!question] P235 · Cuándo se libera el cerrojo tras notifyAll()
> Si un hilo ejecuta el método notifyAll() dentro de un bloque sincronizado, ¿cuándo se libera efectivamente el cerrojo del monitor?
> - a. Cuando el hilo notificador abandona su propio bloque o método sincronizado.
> - b. Cuando el primer hilo de la cola de espera vuelve a verificar la condición centinela.
> - c. En el instante exacto en que se invoca la línea con la instrucción notifyAll().
> - d. Inmediatamente, provocando que el hilo notificador pase automáticamente al estado WAITING.

> [!success]- Respuesta
>
> - a. ✅ Cuando el hilo notificador abandona su propio bloque o método sincronizado.
>
> *Por qué:* Política *Signal and Continue*: el notificador sigue con el cerrojo hasta que sale del bloque sincronizado. [[04 - Cerrojos#4.6 Condiciones y wait/notify|Ver 4.6 · Condiciones y wait/notify]]

> [!question] P236 · Condición del consumidor
> En el problema del Productor-Consumidor (ejemplo de la bandeja de donuts), ¿qué condición debe comprobar el hilo Consumidor dentro del bucle de espera antes de retirar un producto?
> - a. Que el hilo productor esté en estado WAITING.
> - b. Que ningún otro hilo consumidor se encuentre registrado en la JVM.
> - c. Que el número de elementos sea igual a la capacidad máxima del contenedor.
> - d. Que la estructura de datos no esté vacía.

> [!success]- Respuesta
>
> - d. ✅ Que la estructura de datos no esté vacía.
>
> *Por qué:* Solo puede retirar si la bandeja no está vacía (espera mientras esté vacía). [[04 - Cerrojos#4.6 Condiciones y wait/notify|Ver 4.6 · Condiciones y wait/notify]]

> [!question] P237 · A quién despierta notify()
> Cuando hay múltiples hilos en estado WAITING en la variable de condición de un objeto y se ejecuta notify(), ¿cómo decide la JVM cuál hilo será despertado?
> - a. Se selecciona de forma estrictamente determinista siguiendo el orden FIFO de llegada a la cola de espera.
> - b. Se selecciona el hilo que tenga asignado el valor de prioridad de hilo más alto.
> - c. La especificación de Java no garantiza qué hilo individual será seleccionado por la JVM.
> - d. Se selecciona el hilo que haya acumulado menor cantidad de tiempo en la CPU.

> [!success]- Respuesta
>
> - c. ✅ La especificación de Java no garantiza qué hilo individual será seleccionado por la JVM.
>
> *Por qué:* La especificación no garantiza cuál: ni FIFO ni por prioridad. [[04 - Cerrojos#4.6 Condiciones y wait/notify|Ver 4.6 · Condiciones y wait/notify]]

> [!question] P238 · notify() con productores y consumidores
> ¿Cuál es el principal peligro de usar notify() en lugar de notifyAll() en un sistema Productor-Consumidor con múltiples hilos de ambas categorías?
> - a. Que todos los hilos pasen a consumir el 100% del procesador en espera activa.
> - b. Ocurrencia de una pérdida de señal o interbloqueo si un hilo despierta a otro de su misma categoría que vuelve a dormirse inmediatamente.
> - c. Corrupción de memoria en los punteros internos de la clase que actúa como monitor.
> - d. Lanzamiento automático de una excepción ConcurrentModificationException por la JVM.

> [!success]- Respuesta
>
> - b. ✅ Ocurrencia de una pérdida de señal o interbloqueo si un hilo despierta a otro de su misma categoría que vuelve a dormirse inmediatamente.
>
> *Por qué:* `notify()` puede despertar a un hilo de la misma categoría (p. ej. un productor despierta a otro productor), que vuelve a dormir: la señal se pierde y todos pueden acabar esperando. [[04 - Cerrojos#4.6 Condiciones y wait/notify|Ver 4.6 · Condiciones y wait/notify]]

> [!question] P239 · Objeto y condición implícita
> ¿Cuál de las siguientes afirmaciones describe adecuadamente la relación entre un objeto Java y su variable de condición implícita?
> - a. Todo objeto en Java posee un único cerrojo intrínseco y una sola variable de condición implícita asociada a él.
> - b. Las variables de condición implícitas funcionan independientemente sin necesidad de un cerrojo intrínseco.
> - c. Un objeto Java puede contener múltiples variables de condición implícitas para un mismo bloque synchronized.
> - d. Los métodos wait() y notify() operan sobre variables de condición explícitas del paquete java.util.concurrent.locks.

> [!success]- Respuesta
>
> - a. ✅ Todo objeto en Java posee un único cerrojo intrínseco y una sola variable de condición implícita asociada a él.
>
> *Por qué:* Cada objeto tiene un único cerrojo intrínseco y una sola variable de condición implícita. Para varias condiciones hace falta `Lock` + `Condition`. [[04 - Cerrojos#4.6 Condiciones y wait/notify|Ver 4.6 · Condiciones y wait/notify]]

> [!question] P240 · Despertado y bandeja ya vacía
> Si un hilo consumidor en estado WAITING es despertado mediante notifyAll(), pero antes de re-adquirir el cerrojo otro consumidor vacía la bandeja, ¿qué garantiza que no intente extraer un producto inexistente?
> - a. El reintento dentro del bucle while, que reevalúa la condición centinela y obliga al hilo a llamar a wait() de nuevo.
> - b. La JVM previene automáticamente que dos hilos consumidores compitan si la bandeja solo tiene un elemento.
> - c. El método notifyAll() revoca los permisos de ejecución del consumidor que intentó actuar en segundo lugar.
> - d. El hilo notificador bloquea el acceso a la bandeja hasta que todos los consumidores completen su extracción.

> [!success]- Respuesta
>
> - a. ✅ El reintento dentro del bucle while, que reevalúa la condición centinela y obliga al hilo a llamar a wait() de nuevo.
>
> *Por qué:* El `while` vuelve a evaluar el centinela y, al ver la bandeja vacía, el hilo hace `wait()` de nuevo. [[04 - Cerrojos#4.6 Condiciones y wait/notify|Ver 4.6 · Condiciones y wait/notify]]

> [!question] P241 · Estado dentro de wait()
> ¿En qué estado se encuentra un hilo mientras está suspendido dentro de la ejecución del método wait()?
> - a. Permanece en estado RUNNABLE comprobando continuamente si cambia el objeto.
> - b. Se mantiene en el estado BLOCKED esperando la decisión del planificador del sistema operativo.
> - c. Pasa al estado TIMED_WAITING automáticamente durante un máximo de diez segundos.
> - d. Se encuentra en el estado WAITING y no consume tiempo de procesamiento en la CPU.

> [!success]- Respuesta
>
> - d. ✅ Se encuentra en el estado WAITING y no consume tiempo de procesamiento en la CPU.
>
> *Por qué:* WAITING, sin consumir CPU (con `wait(ms)` sería TIMED_WAITING). [[04 - Cerrojos#4.6 Condiciones y wait/notify|Ver 4.6 · Condiciones y wait/notify]]

> [!question] P242 · BLOCKED vs WAITING
> ¿Cuál es la diferencia conceptual entre los estados BLOCKED y WAITING en el modelo de hilos de Java?
> - a. WAITING implica que el hilo espera una notificación explícita, mientras que BLOCKED indica que el hilo espera re-adquirir o obtener un cerrojo ocupado.
> - b. BLOCKED se aplica cuando el hilo está finalizado y WAITING cuando está listo para ejecutarse.
> - c. WAITING consume ciclos de CPU mientras que BLOCKED suspende el proceso.
> - d. No existe diferencia en Java; ambos estados son sinónimos en la máquina virtual.

> [!success]- Respuesta
>
> - a. ✅ WAITING implica que el hilo espera una notificación explícita, mientras que BLOCKED indica que el hilo espera re-adquirir o obtener un cerrojo ocupado.
>
> *Por qué:* WAITING espera una notificación explícita (`notify`, `join`...); BLOCKED espera a que se libere un cerrojo. [[04 - Cerrojos#4.6 Condiciones y wait/notify|Ver 4.6 · Condiciones y wait/notify]]

> [!question] P243 · Cambiar sin notificar
> ¿Qué consecuencia ocurre si un hilo altera el estado del recurso compartido pero no invoca ni a notify() ni a notifyAll()?
> - a. Los hilos que estaban suspendidos en el método wait() permanecerán indefinidamente en el estado WAITING.
> - b. La máquina virtual detecta el cambio de estado y despierta automáticamente al hilo más antiguo.
> - c. Se lanza de manera inmediata una excepción InterruptedException en el hilo que modificó el recurso.
> - d. Los hilos en espera pasan a ejecutarse inmediatamente de forma síncrona en el hilo principal.

> [!success]- Respuesta
>
> - a. ✅ Los hilos que estaban suspendidos en el método wait() permanecerán indefinidamente en el estado WAITING.
>
> *Por qué:* Los hilos en `wait()` no se enteran y siguen en WAITING indefinidamente. [[04 - Cerrojos#4.6 Condiciones y wait/notify|Ver 4.6 · Condiciones y wait/notify]]

> [!question] P244 · Interrumpir un wait()
> Si un hilo suspendido en el método wait() es interrumpido mediante el método interrupt(), ¿cuál es su comportamiento?
> - a. Pasa directamente al estado TERMINATED sin pasar por el bloque catch correspondiente.
> - b. La interrupción es ignorada totalmente si el hilo no ha recibido previamente un notify().
> - c. Abandona el estado WAITING y lanza una InterruptedException una vez que logra re-adquirir el cerrojo del monitor.
> - d. Libera la sección crítica y continúa su ejecución ignorando las reglas de sincronización.

> [!success]- Respuesta
>
> - c. ✅ Abandona el estado WAITING y lanza una InterruptedException una vez que logra re-adquirir el cerrojo del monitor.
>
> *Por qué:* Sale de WAITING, pero antes de lanzar `InterruptedException` tiene que re-adquirir el cerrojo del monitor. [[04 - Cerrojos#4.6 Condiciones y wait/notify|Ver 4.6 · Condiciones y wait/notify]]

> [!question] P245 · Condición centinela
> ¿A qué se refiere el concepto de 'condición centinela' o guard condition en la programación con wait() y notify()?
> - a. A una variable de tipo AtomicBoolean que gestiona internamente la clase java.lang.Object.
> - b. Al mecanismo de seguridad del compilador que impide compilar secciones críticas sin synchronized.
> - c. Al parámetro numérico en milisegundos que se le pasa al método wait(long timeout).
> - d. A la expresión booleana que verifica si el estado del recurso compartido permite al hilo continuar o si debe suspenderse con wait().

> [!success]- Respuesta
>
> - d. ✅ A la expresión booleana que verifica si el estado del recurso compartido permite al hilo continuar o si debe suspenderse con wait().
>
> *Por qué:* Expresión booleana sobre el estado del recurso que decide si el hilo puede continuar o debe esperar con `wait()`. [[04 - Cerrojos#4.6 Condiciones y wait/notify|Ver 4.6 · Condiciones y wait/notify]]

> [!question] P246 · Segundo componente del monitor
> La construcción de alto nivel conocida como monitor combina dos componentes fundamentales: un cerrojo implícito para la exclusión mutua y una variable de `______` implícita para permitir que los hilos suspendan temporalmente su ejecución.

> [!success]- Respuesta
>
> ✅ **condición**
>
> *Por qué:* Variable de condición implícita. [[04 - Cerrojos#4.6 Condiciones y wait/notify|Ver 4.6 · Condiciones y wait/notify]]

> [!question] P247 · wait/notify sin cerrojo
> Si un hilo intenta invocar los métodos wait(), notify() o notifyAll() sin poseer previamente el cerrojo del monitor, la máquina virtual de Java lanzará la excepción `______` Exception.

> [!success]- Respuesta
>
> ✅ `IllegalMonitorState`
>
> *Por qué:* `IllegalMonitorStateException`. [[04 - Cerrojos#4.6 Condiciones y wait/notify|Ver 4.6 · Condiciones y wait/notify]]

> [!question] P248 · Tras notify()
> Tras ser notificado por la llamada de otro hilo a notify(), el hilo reanudado no pasa directamente a ejecutarse, sino que transita del estado WAITING al estado `______`

> [!success]- Respuesta
>
> ✅ **bloqueado (BLOCKED)**
>
> *Por qué:* Pasa de WAITING a BLOCKED hasta que consigue el cerrojo. [[04 - Cerrojos#4.6 Condiciones y wait/notify|Ver 4.6 · Condiciones y wait/notify]]

> [!question] P249 · Interrumpir un wait()
> Si un hilo se encuentra en suspensión por haber llamado a wait() y otro hilo invoca interrupt() sobre él, se reactiva de forma inmediata lanzando la excepción `______` Exception.

> [!success]- Respuesta
>
> ✅ `Interrupted`
>
> *Por qué:* `InterruptedException`. [[04 - Cerrojos#4.6 Condiciones y wait/notify|Ver 4.6 · Condiciones y wait/notify]]

> [!question] P250 · Despertar a todos
> A diferencia de notify(), que selecciona de forma no determinista a un único hilo de la cola de espera, el método `______` despierta a la totalidad de los hilos suspendidos en el cerrojo del monitor.

> [!success]- Respuesta
>
> ✅ `notifyAll()`
>
> *Por qué:* Despierta a todos los hilos en espera en ese monitor. [[04 - Cerrojos#4.6 Condiciones y wait/notify|Ver 4.6 · Condiciones y wait/notify]]

> [!question] P251 · notify() no determinista
> Cuando un hilo notificador ejecuta notify() sobre un objeto monitor, la falta de garantías en la selección del hilo reanudado en la cola de espera puede provocar riesgo de `______` en hilos ignorados.

> [!success]- Respuesta
>
> ✅ **inanición (*starvation*)**
>
> *Por qué:* Un hilo que nunca sea elegido puede quedarse esperando para siempre. [[04 - Cerrojos#4.6 Condiciones y wait/notify|Ver 4.6 · Condiciones y wait/notify]]

> [!question] P252 · Clase de wait()
> El método wait() pertenece a la clase java.lang. `______` y no a la clase Thread, debido a que la espera de condición está vinculada al objeto que actúa como monitor.

> [!success]- Respuesta
>
> ✅ `Object`
>
> *Por qué:* `wait()`, `notify()` y `notifyAll()` son de `Object` porque la espera va ligada al objeto monitor, no al hilo. [[04 - Cerrojos#4.6 Condiciones y wait/notify|Ver 4.6 · Condiciones y wait/notify]]

> [!question] P253 · Varias condiciones de espera
> Para evitar que la invocación a notify() active erróneamente a un hilo no interesado en el evento producido cuando existen múltiples condiciones de espera, la práctica recomendada dicta usar el método `______`

> [!success]- Respuesta
>
> ✅ `notifyAll()`
>
> *Por qué:* Con un único monitor y varias condiciones, `notifyAll()` asegura que se despierte el hilo interesado (cada uno revisa su condición en el `while`). [[04 - Cerrojos#4.6 Condiciones y wait/notify|Ver 4.6 · Condiciones y wait/notify]]

> [!question] P254 · Antes de liberar el cerrojo
> Una vez que un hilo notificado despierta y sale del bucle que evalúa la condición centinela, ejecuta la sección crítica y debe llamar a notifyAll() antes de liberar el cerrojo `______`

> [!success]- Respuesta
>
> ✅ **intrínseco**
>
> *Por qué:* Tras ejecutar la sección crítica, el hilo notifica con `notifyAll()` y después sale del bloque, liberando el cerrojo intrínseco. [[04 - Cerrojos#4.6 Condiciones y wait/notify|Ver 4.6 · Condiciones y wait/notify]]

#### Cuestionario 4-7 · 4.7 La interfaz Lock

> [!question] P255 · Volver a pedir el mismo Lock
> La característica de ser `______` permite que un hilo que ya posee el control de un ReentrantLock pueda volver a solicitar el cerrojo en un método anidado sin quedar bloqueado por sí mismo.

> [!success]- Respuesta
>
> ✅ **reentrante**
>
> *Por qué:* `ReentrantLock` deja que el hilo propietario lo adquiera otra vez (lleva la cuenta con `getHoldCount()`). [[04 - Cerrojos#4.7 La interfaz Lock|Ver 4.7 · La interfaz Lock]]

> [!question] P256 · lockInterruptibly() ya interrumpido
> Si se intenta llamar al método lockInterruptibly() sobre un hilo que ya había sido marcado previamente para interrupción antes de la llamada, ¿cuál es el comportamiento exacto del sistema?
> - a. Lanza directamente la excepción InterruptedException sin conceder el cerrojo al hilo.
> - b. Llama internamente a tryLock() para intentar una adquisición no bloqueante antes de fallar.
> - c. Adquiere el cerrojo normalmente y luego lanza la excepción InterruptedException dentro de la sección crítica.
> - d. Bloquea el hilo indefinidamente hasta que otro hilo limpie la marca de interrupción.

> [!success]- Respuesta
>
> - a. ✅ Lanza directamente la excepción InterruptedException sin conceder el cerrojo al hilo.
>
> *Por qué:* Si el indicador ya está activo, lanza `InterruptedException` sin adquirir el cerrojo. [[04 - Cerrojos#4.7 La interfaz Lock|Ver 4.7 · La interfaz Lock]]

> [!question] P257 · tryLock con tiempo e interbloqueos
> ¿De qué manera contribuye el uso del método tryLock(timeout, timeUnit) a la prevención y resolución de interbloqueos (deadlocks)?
> - a. Fuerza la cesión inmediata del cerrojo poseído por el otro hilo competidor de forma preemptiva.
> - b. Permite que un hilo desista de la adquisición tras cierto tiempo, pudiendo liberar sus cerrojos actuales para romper el bloqueo mutuo.
> - c. Detecta automáticamente la presencia de un ciclo de interbloqueo y destruye uno de los hilos implicados.
> - d. Reordena dinámicamente las instrucciones del código para que todos los hilos adquieran los recursos en la misma secuencia.

> [!success]- Respuesta
>
> - b. ✅ Permite que un hilo desista de la adquisición tras cierto tiempo, pudiendo liberar sus cerrojos actuales para romper el bloqueo mutuo.
>
> *Por qué:* Si no consigue el cerrojo a tiempo devuelve `false`; el hilo puede soltar los que tiene y reintentar, rompiendo la espera circular. [[04 - Cerrojos#4.7 La interfaz Lock|Ver 4.7 · La interfaz Lock]]

> [!question] P258 · ¿Lo tiene este hilo?
> Para verificar si el cerrojo explícito ha sido adquirido específicamente por el hilo que ejecuta la consulta, la clase ReentrantLock proporciona el método `______`

> [!success]- Respuesta
>
> ✅ `isHeldByCurrentThread()`
>
> *Por qué:* Devuelve `true` si el hilo actual es el dueño del cerrojo. [[04 - Cerrojos#4.7 La interfaz Lock|Ver 4.7 · La interfaz Lock]]

> [!question] P259 · Adquisición interrumpible
> Para intentar adquirir un cerrojo de manera bloqueante pero permitiendo que el hilo sea reactivado inmediatamente si se marca su estado de interrupción, se debe utilizar el método `______` de la interfaz Lock.

> [!success]- Respuesta
>
> ✅ `lockInterruptibly()`
>
> *Por qué:* Bloquea hasta obtener el cerrojo, pero responde a la interrupción con `InterruptedException`. [[04 - Cerrojos#4.7 La interfaz Lock|Ver 4.7 · La interfaz Lock]]

> [!question] P260 · Método que ignora el modo justo
> Al activar el modo justo (fair-mode) en un ReentrantLock mediante su constructor, ¿cuál de los siguientes métodos ignora este comportamiento estricto de cola FIFO?
> - a. tryLock(timeout, timeUnit)
> - b. lockInterruptibly()
> - c. tryLock() sin argumentos
> - d. lock()

> [!success]- Respuesta
>
> - c. ✅ tryLock() sin argumentos
>
> *Por qué:* `tryLock()` sin argumentos coge el cerrojo si está libre aunque haya hilos en cola (*barging*). [[04 - Cerrojos#4.7 La interfaz Lock|Ver 4.7 · La interfaz Lock]]

> [!question] P261 · Estado esperando un Lock
> ¿En qué estado de ejecución queda un hilo que se suspende a la espera de adquirir un cerrojo mediante el método lock() de la interfaz Lock, a diferencia de lo que ocurre con los cerrojos intrínsecos de synchronized?
> - a. El hilo queda en estado TIMED_WAITING.
> - b. El hilo permanece en estado RUNNABLE mediante espera activa.
> - c. El hilo queda en estado WAITING.
> - d. El hilo queda en estado BLOCKED.

> [!success]- Respuesta
>
> - c. ✅ El hilo queda en estado WAITING.
>
> *Por qué:* Un hilo esperando en `lock()` queda en WAITING (se aparca con `LockSupport`), no en BLOCKED como con `synchronized`. [[04 - Cerrojos#4.7 La interfaz Lock|Ver 4.7 · La interfaz Lock]]

> [!question] P262 · ¿Hay hilos esperando?
> ¿Qué método de la clase ReentrantLock se puede utilizar para comprobar si existe al menos un hilo esperando para adquirir el cerrojo?
> - a. isLocked()
> - b. hasQueuedThreads()
> - c. isFair()
> - d. isHeldByCurrentThread()

> [!success]- Respuesta
>
> - b. ✅ hasQueuedThreads()
>
> *Por qué:* `hasQueuedThreads()`. `isLocked()` solo dice si alguien lo tiene. [[04 - Cerrojos#4.7 La interfaz Lock|Ver 4.7 · La interfaz Lock]]

> [!question] P263 · unlock() sin ser dueño
> Si un hilo invoca el método unlock() de un objeto ReentrantLock sin haber adquirido previamente la propiedad del cerrojo, se lanzará la excepción `______`

> [!success]- Respuesta
>
> ✅ `IllegalMonitorStateException`
>
> *Por qué:* Solo el hilo propietario puede liberar un `ReentrantLock`. [[04 - Cerrojos#4.7 La interfaz Lock|Ver 4.7 · La interfaz Lock]]

> [!question] P264 · tryLock no bloqueante y justo
> Si se desea obligar a una adquisición no bloqueante a respetar el modo justo configurado en un ReentrantLock, ¿qué alternativa sintáctica se debe utilizar?
> - a. Ejecutando tryLock() dentro de una sentencia synchronized acoplada al mismo objeto.
> - b. Utilizando el método lockInterruptibly() dentro de un bloque try sin catch.
> - c. Invocando al método tryLock(0, timeUnit).
> - d. Llamando a reentrantLock.setFair(true) justo antes de ejecutar tryLock().

> [!success]- Respuesta
>
> - c. ✅ Invocando al método tryLock(0, timeUnit).
>
> *Por qué:* `tryLock(0, unidad)` respeta el modo justo y no espera. [[04 - Cerrojos#4.7 La interfaz Lock|Ver 4.7 · La interfaz Lock]]

> [!question] P265 · Ventaja de Lock con condiciones
> ¿Cuál es una de las ventajas principales del uso de la interfaz Lock sobre synchronized al gestionar condiciones de bloqueo dentro de una sección crítica?
> - a. Permite reactivar hilos bloqueados en otros procesos del sistema operativo fuera de la máquina virtual de Java.
> - b. Permite definir múltiples condiciones de espera para un mismo cerrojo, despertando selectivamente a hilos específicos.
> - c. Elimina la necesidad de invocar métodos de notificación, liberando los hilos automáticamente al modificar cualquier variable.
> - d. Garantiza que la sección crítica se ejecute en paralelo si los hilos están esperando por condiciones distintas.

> [!success]- Respuesta
>
> - b. ✅ Permite definir múltiples condiciones de espera para un mismo cerrojo, despertando selectivamente a hilos específicos.
>
> *Por qué:* Un `Lock` puede tener varias `Condition` (`newCondition()`), y así se despierta solo a los hilos de una condición concreta. [[04 - Cerrojos#4.7 La interfaz Lock|Ver 4.7 · La interfaz Lock]]

> [!question] P266 · Lock y volatile
> ¿Por qué no es necesario declarar como volatile las variables compartidas cuando estas están protegidas por un objeto de la interfaz Lock?
> - a. Porque Lock convierte internamente todas las variables numéricas en tipos atómicos de java.util.concurrent.atomic.
> - b. Porque las variables protegidas por un Lock se almacenan automáticamente en la memoria caché del hilo.
> - c. Porque la interfaz Lock garantiza tanto la atomicidad como la visibilidad de las variables protegidas.
> - d. Porque Lock obliga al compilador a desactivar las optimizaciones de registro en todo el programa.

> [!success]- Respuesta
>
> - c. ✅ Porque la interfaz Lock garantiza tanto la atomicidad como la visibilidad de las variables protegidas.
>
> *Por qué:* `lock()`/`unlock()` dan atomicidad y visibilidad (*happens-before*), igual que `synchronized`. [[04 - Cerrojos#4.7 La interfaz Lock|Ver 4.7 · La interfaz Lock]]

> [!question] P267 · Bloqueo mutuo
> Para prevenir el fenómeno de interbloqueo o `______` al intentar adquirir múltiples cerrojos, es recomendable utilizar el método tryLock con un tiempo máximo de espera.

> [!success]- Respuesta
>
> ✅ *deadlock* (interbloqueo)
>
> *Por qué:* `tryLock` con tiempo permite desistir y evitar esperar para siempre. [[04 - Cerrojos#4.7 La interfaz Lock|Ver 4.7 · La interfaz Lock]]

> [!question] P268 · Barging
> ¿En qué consiste el fenómeno conocido como 'barging' cuando un ReentrantLock opera en modo no justo (modo por defecto)?
> - a. Dos hilos adquieren el cerrojo al mismo tiempo dividiendo la sección crítica en subsecciones de lectura.
> - b. Un hilo suspendido cambia su prioridad dinámicamente para escalar al primer puesto de la cola de espera.
> - c. Un hilo recién llegado puede intentar adquirir el cerrojo inmediatamente y obtenerlo si está disponible, adelantándose a los hilos en cola.
> - d. Un hilo que libera un cerrojo fuerza la expulsión de todos los hilos que estaban esperando en la cola FIFO.

> [!success]- Respuesta
>
> - c. ✅ Un hilo recién llegado puede intentar adquirir el cerrojo inmediatamente y obtenerlo si está disponible, adelantándose a los hilos en cola.
>
> *Por qué:* En modo no justo, un hilo que llega puede quedarse el cerrojo si está libre en ese momento, adelantándose a los de la cola. [[04 - Cerrojos#4.7 La interfaz Lock|Ver 4.7 · La interfaz Lock]]

> [!question] P269 · Lock frente a synchronized
> En el contexto de la interfaz Lock, ¿qué diferencia sustancial existe en la estructura de adquisición y liberación de cerrojos con respecto al uso de bloques synchronized?
> - a. Los bloques synchronized permiten liberar un cerrojo desde un hilo distinto al que lo adquirió, mientras que Lock lo prohíbe.
> - b. Los cerrojos Lock deben liberarse en el orden inverso exacto en el que fueron adquiridos dentro del mismo bloque sintáctico.
> - c. La interfaz Lock solo permite adquirir un cerrojo por método, impidiendo adquisiciones múltiples en una misma clase.
> - d. La adquisición y liberación con Lock no es estructurada (not fully bracket), realizándose mediante llamadas explícitas a métodos.

> [!success]- Respuesta
>
> - d. ✅ La adquisición y liberación con Lock no es estructurada (not fully bracket), realizándose mediante llamadas explícitas a métodos.
>
> *Por qué:* Con `Lock` se adquiere y libera con llamadas explícitas, no estructuradas: se pueden liberar en otro orden o en otro método. [[04 - Cerrojos#4.7 La interfaz Lock|Ver 4.7 · La interfaz Lock]]

> [!question] P270 · Varias colas de espera
> Una ventaja clave de la interfaz Lock sobre synchronized es la capacidad de asociar múltiples objetos de tipo `______` a un mismo cerrojo para gestionar colas de espera independientes.

> [!success]- Respuesta
>
> ✅ `Condition`
>
> *Por qué:* Un `Lock` admite varias `Condition`, cada una con su cola de espera. [[04 - Cerrojos#4.7 La interfaz Lock|Ver 4.7 · La interfaz Lock]]

> [!question] P271 · tryLock con tiempo <= 0
> ¿Qué ocurre si se pasa un valor menor o igual a 0 como parámetro de tiempo al método sobrecargado tryLock(timeout, timeUnit)?
> - a. Provoca que el hilo espere un ciclo de reloj antes de retornar false.
> - b. Lanza una excepción de tipo IllegalArgumentException.
> - c. Se bloquea indefinidamente hasta que el cerrojo quede libre.
> - d. Se comporta igual que tryLock() y no se bloquea.

> [!success]- Respuesta
>
> - d. ✅ Se comporta igual que tryLock() y no se bloquea.
>
> *Por qué:* No espera nada: se comporta como un intento inmediato. [[04 - Cerrojos#4.7 La interfaz Lock|Ver 4.7 · La interfaz Lock]]

> [!question] P272 · unlock() sin ser dueño
> ¿Qué excepción se desencadena si un hilo intenta ejecutar el método unlock() de un objeto Lock sin ser el propietario actual de dicho cerrojo?
> - a. NullPointerException
> - b. IllegalMonitorStateException
> - c. IllegalThreadStateException
> - d. InterruptedException

> [!success]- Respuesta
>
> - b. ✅ IllegalMonitorStateException
>
> *Por qué:* `IllegalMonitorStateException`. [[04 - Cerrojos#4.7 La interfaz Lock|Ver 4.7 · La interfaz Lock]]

> [!question] P273 · Adquisición no bloqueante
> El método `______` de la interfaz Lock realiza una adquisición no bloqueante que retorna un valor booleano indicando si el cerrojo fue obtenido o no de manera inmediata.

> [!success]- Respuesta
>
> ✅ `tryLock()`
>
> *Por qué:* Devuelve `true` si lo obtiene y `false` si está ocupado, sin esperar. [[04 - Cerrojos#4.7 La interfaz Lock|Ver 4.7 · La interfaz Lock]]

> [!question] P274 · Hilos esperando el cerrojo
> Para obtener el número estimado de hilos que se encuentran suspendidos a la espera de adquirir un ReentrantLock, se debe invocar el método `______`

> [!success]- Respuesta
>
> ✅ `getQueueLength()`
>
> *Por qué:* Devuelve una estimación del número de hilos en cola. [[04 - Cerrojos#4.7 La interfaz Lock|Ver 4.7 · La interfaz Lock]]

> [!question] P275 · Liberar siempre
> Para garantizar que un cerrojo explícito sea liberado incluso ante la presencia de excepciones no controladas en la sección crítica, la llamada al método unlock() debe colocarse dentro de un bloque `______`

> [!success]- Respuesta
>
> ✅ `finally`
>
> *Por qué:* `lock.lock(); try { ... } finally { lock.unlock(); }`. [[04 - Cerrojos#4.7 La interfaz Lock|Ver 4.7 · La interfaz Lock]]

> [!question] P276 · Estado esperando lock()
> A diferencia de los bloques synchronized donde un hilo en espera pasa al estado blocked, al suspenderse esperando adquirir un cerrojo mediante el método lock(), el hilo queda en el estado `______`

> [!success]- Respuesta
>
> ✅ **WAITING (esperando)**
>
> *Por qué:* A diferencia de `synchronized` (BLOCKED), con `Lock` el hilo queda en WAITING. [[04 - Cerrojos#4.7 La interfaz Lock|Ver 4.7 · La interfaz Lock]]

> [!question] P277 · Objetivo del modo justo
> La activación del parámetro fair en el constructor de ReentrantLock implementa el modo justo con el objetivo principal de evitar la `______` en la adquisición del cerrojo por parte de los hilos.

> [!success]- Respuesta
>
> ✅ **inanición (*starvation*)**
>
> *Por qué:* El modo justo atiende por orden de llegada para que ningún hilo se quede sin cerrojo. [[04 - Cerrojos#4.7 La interfaz Lock|Ver 4.7 · La interfaz Lock]]

> [!question] P278 · unlock() en finally
> ¿Cuál es la razón principal por la que la llamada al método unlock() deba realizarse obligatoriamente dentro de un bloque finally al emplear la interfaz Lock?
> - a. Evitar que la máquina virtual lance un error de compilación al detectar el uso de Lock.
> - b. Garantizar que el cerrojo sea liberado tanto si la sección crítica finaliza con éxito como si ocurre una excepción.
> - c. Permitir que el compilador transforme la llamada en una instrucción intrínseca synchronized de bajo nivel.
> - d. Asegurar que el estado del cerrojo cambie automáticamente a modo justo antes de terminar la ejecución del hilo.

> [!success]- Respuesta
>
> - b. ✅ Garantizar que el cerrojo sea liberado tanto si la sección crítica finaliza con éxito como si ocurre una excepción.
>
> *Por qué:* Así se libera tanto si la sección crítica termina bien como si lanza una excepción; si no, el cerrojo quedaría cogido para siempre. [[04 - Cerrojos#4.7 La interfaz Lock|Ver 4.7 · La interfaz Lock]]

> [!question] P279 · tryLock justo sin espera
> Para obligar a que una llamada con tiempo límite a tryLock respete el modo justo de un ReentrantLock incluso sin requerir un tiempo de espera real, se debe pasar un valor de tiempo igual a `______`

> [!success]- Respuesta
>
> ✅ **0**
>
> *Por qué:* `tryLock(0, TimeUnit.SECONDS)` respeta la equidad sin esperar. [[04 - Cerrojos#4.7 La interfaz Lock|Ver 4.7 · La interfaz Lock]]

> [!question] P280 · Desventaja del modo justo
> ¿Cuál es la principal desventaja asociada a la activación del modo justo (fair-mode) en un ReentrantLock?
> - a. Aumenta la probabilidad de que los hilos sufran inanición (starvation).
> - b. Impide el uso de variables de condición mediante newCondition().
> - c. Añade un coste adicional en tiempo de ejecución, reduciendo potencialmente el rendimiento global (throughput).
> - d. Desactiva la capacidad del cerrojo para ser reentrante en llamadas recursivas.

> [!success]- Respuesta
>
> - c. ✅ Añade un coste adicional en tiempo de ejecución, reduciendo potencialmente el rendimiento global (throughput).
>
> *Por qué:* Mantener el orden FIFO tiene coste y reduce el rendimiento global. Precisamente evita la inanición (a falsa). [[04 - Cerrojos#4.7 La interfaz Lock|Ver 4.7 · La interfaz Lock]]

> [!question] P281 · Interrumpir un lock()
> ¿Cómo responde el método lock() si el hilo que está esperando adquirir el cerrojo es interrumpido mediante el método interrupt()?
> - a. Libera automáticamente todos los recursos adquiridos previamente por el hilo.
> - b. Lanza inmediatamente una excepción de tipo InterruptedException.
> - c. Ignora la interrupción de inmediato y no permite que el hilo vuelva a ser consciente de ella nunca.
> - d. Permanece bloqueado y no es consciente de la interrupción hasta que consigue adquirir el cerrojo.

> [!success]- Respuesta
>
> - d. ✅ Permanece bloqueado y no es consciente de la interrupción hasta que consigue adquirir el cerrojo.
>
> *Por qué:* `lock()` no es interrumpible: sigue esperando y el hilo solo verá la interrupción (el indicador) cuando consiga el cerrojo. [[04 - Cerrojos#4.7 La interfaz Lock|Ver 4.7 · La interfaz Lock]]

> [!question] P282 · Práctica NO recomendada
> De las siguientes buenas prácticas para minimizar el riesgo de interbloqueos (deadlocks) al trabajar con Lock, ¿cuál NO es recomendada en el documento?
> - a. Usar tryLock(time, timeUnit) con tiempo límite para evitar esperas indefinidas.
> - b. Evitar la espera indefinida por un cerrojo reestructurando el código o usando límites de tiempo.
> - c. Evitar la liberación de cerrojos en bloques finally si la sección crítica no lanza excepciones comprobadas.
> - d. Establecer un orden estricto y predefinido de adquisición de cerrojos entre todos los hilos.

> [!success]- Respuesta
>
> - c. ✅ Evitar la liberación de cerrojos en bloques finally si la sección crítica no lanza excepciones comprobadas.
>
> *Por qué:* Liberar en `finally` es obligatorio siempre, se lancen o no excepciones. Las otras tres sí son buenas prácticas. [[04 - Cerrojos#4.7 La interfaz Lock|Ver 4.7 · La interfaz Lock]]

> [!question] P283 · Veces que se ha adquirido
> ¿Qué método de la clase ReentrantLock permite conocer cuántas veces ha adquirido el cerrojo el hilo que se encuentra ejecutándose en ese momento?
> - a. getQueueLength()
> - b. isHeldByCurrentThread()
> - c. getHoldCount()
> - d. getOwner()

> [!success]- Respuesta
>
> - c. ✅ getHoldCount()
>
> *Por qué:* `getHoldCount()` devuelve cuántas veces lo tiene el hilo actual (cuántos `unlock()` faltan). [[04 - Cerrojos#4.7 La interfaz Lock|Ver 4.7 · La interfaz Lock]]

> [!question] P284 · Reentrada en ReentrantLock
> Señale la afirmación correcta respecto al funcionamiento de un ReentrantLock cuando un hilo reentra en un método que requiere el mismo cerrojo que ya posee:
> - a. El hilo queda en interbloqueo consigo mismo hasta que finalice el método primario.
> - b. El sistema asigna un cerrojo secundario temporal que se fusiona al salir del bloque.
> - c. El cerrojo libera la retención previa y exige llamar a lockInterruptibly() para volver a entrar.
> - d. El hilo continúa teniendo el control del cerrojo y no se bloquea a sí mismo al intentar adquirirlo de nuevo.

> [!success]- Respuesta
>
> - d. ✅ El hilo continúa teniendo el control del cerrojo y no se bloquea a sí mismo al intentar adquirirlo de nuevo.
>
> *Por qué:* El hilo dueño puede adquirirlo de nuevo sin bloquearse; se incrementa el contador de retenciones. [[04 - Cerrojos#4.7 La interfaz Lock|Ver 4.7 · La interfaz Lock]]

#### Cuestionario 4-8 · 4.8 Condition

> [!question] P285 · signal() en modo justo
> En un ReentrantLock configurado con modo justo (fairness = true), ¿dónde se ubica un hilo reactivado mediante una operación signal()?
> - a. Se sitúa al principio de la cola de adquisición para garantizar que consuma el recurso notificado antes que nadie.
> - b. Se reincorpora al final de la cola principal de adquisición respetando el orden FIFO respecto a los hilos que ya estaban en ella.
> - c. Obtiene inmediatamente el cerrojo sin pasar por la cola de adquisición principal.
> - d. Se mantiene en la cola de la condición hasta que finalicen todos los demás hilos concurrentes.

> [!success]- Respuesta
>
> - b. ✅ Se reincorpora al final de la cola principal de adquisición respetando el orden FIFO respecto a los hilos que ya estaban en ella.
>
> *Por qué:* El hilo señalado pasa de la cola de la condición al final de la cola del cerrojo y respeta el orden FIFO. [[04 - Cerrojos#4.8 Condition|Ver 4.8 · Condition]]

> [!question] P286 · wait/notify en una Condition
> ¿Qué advertencia explícita hace el texto respecto a los métodos heredados wait(), notify() y notifyAll() en una instancia de Condition?
> - a. Deben llamarse obligatoriamente antes de ejecutar lock.unlock() para sincronizar con la memoria principal.
> - b. Solo se pueden invocar cuando el cerrojo se ha configurado de forma no justa.
> - c. Nunca deben utilizarse en objetos Condition, reservándolos exclusivamente para bloques o métodos synchronized.
> - d. Son equivalentes y totalmente intercambiables con await(), signal() y signalAll().

> [!success]- Respuesta
>
> - c. ✅ Nunca deben utilizarse en objetos Condition, reservándolos exclusivamente para bloques o métodos synchronized.
>
> *Por qué:* Una `Condition` es un objeto y hereda `wait()`/`notify()`, pero no deben usarse; con `Condition` se usan `await()`, `signal()` y `signalAll()`. [[04 - Cerrojos#4.8 Condition|Ver 4.8 · Condition]]

> [!question] P287 · while con await()
> ¿Por qué es indispensable comprobar la condición de bloqueo dentro de un bucle while y nunca en un simple esquema de control if?
> - a. Porque el compilador de Java genera un error de sintaxis si await() se utiliza dentro de una estructura if.
> - b. Porque la llamada a await() solo suspende al hilo de forma parcial y requiere repeticiones del código.
> - c. Porque el método signal() no garantiza la reactivación a menos que la evaluación sea repetitiva.
> - d. Porque al ser reactivado y readecuarse en la cola de adquisición, otro hilo podría adelantarse y consumir el recurso antes de reanudar la ejecución.

> [!success]- Respuesta
>
> - d. ✅ Porque al ser reactivado y readecuarse en la cola de adquisición, otro hilo podría adelantarse y consumir el recurso antes de reanudar la ejecución.
>
> *Por qué:* Tras la señal el hilo vuelve a la cola del cerrojo y otro puede adelantarse y cambiar el estado; hay que recomprobar (y puede haber despertares espurios). [[04 - Cerrojos#4.8 Condition|Ver 4.8 · Condition]]

> [!question] P288 · await con tiempo agotado
> ¿Qué valor devuelve la función sobrecargada await(long timeout, TimeUnit unit) si transcurre el tiempo límite de espera sin recibir notificación?
> - a. -1
> - b. false
> - c. Lanza una excepción de tipo TimeoutException.
> - d. true

> [!success]- Respuesta
>
> - b. ✅ false
>
> *Por qué:* `await(long, TimeUnit)` devuelve `false` si se agotó el tiempo y `true` si lo señalaron. [[04 - Cerrojos#4.8 Condition|Ver 4.8 · Condition]]

> [!question] P289 · Despertar a todos en una condición
> Para despertar a todos los hilos que se encuentran esperando en una condición específica dentro de un Lock, se debe invocar el método `______` sobre el objeto Condition correspondiente.

> [!success]- Respuesta
>
> ✅ `signalAll()`
>
> *Por qué:* Despierta a todos los hilos que esperan en esa `Condition`. [[04 - Cerrojos#4.8 Condition|Ver 4.8 · Condition]]

> [!question] P290 · Tras despertar de await()
> Rellena el espacio en blanco: Cuando un hilo sale del estado de suspensión provocado por await() tras recibir una señal, debe `______` antes de reanudar la ejecución dentro del bloque protegido.
> - a. crear una nueva instancia de Condition
> - b. invocar al método notifyAll() del monitor intrínseco
> - c. reiniciar la capacidad de la bandeja
> - d. volver a adquirir el cerrojo ReentrantLock asociado

> [!success]- Respuesta
>
> - d. ✅ volver a adquirir el cerrojo ReentrantLock asociado
>
> *Por qué:* Debe volver a adquirir el `ReentrantLock` antes de seguir dentro del bloque protegido. [[04 - Cerrojos#4.8 Condition|Ver 4.8 · Condition]]

> [!question] P291 · signalAll() en una condición
> Si se llama a signalAll() sobre una condición específica, ¿cuál es el resultado sobre los hilos en espera?
> - a. Se reactivan todos los hilos que estaban aguardando en la cola de esa condición particular y se trasladan a la cola del cerrojo.
> - b. Se reactivan absolutamente todos los hilos de todas las condiciones asociadas a ese cerrojo.
> - c. Liberan de forma automática la memoria utilizada y terminan su ejecución de manera limpia.
> - d. Se les asigna prioridad máxima de CPU para garantizar que ejecuten la sección crítica inmediatamente.

> [!success]- Respuesta
>
> - a. ✅ Se reactivan todos los hilos que estaban aguardando en la cola de esa condición particular y se trasladan a la cola del cerrojo.
>
> *Por qué:* Despierta a todos los de esa condición concreta, que pasan a la cola del cerrojo. Las demás condiciones no se tocan. [[04 - Cerrojos#4.8 Condition|Ver 4.8 · Condition]]

> [!question] P292 · Estado con await()
> Cuando un hilo ejecuta el método await() sobre un objeto Condition, suspende su ejecución y pasa automáticamente al estado de `______` , liberando el cerrojo que había adquirido.

> [!success]- Respuesta
>
> ✅ **WAITING (esperando)**
>
> *Por qué:* Libera el cerrojo y queda en WAITING (TIMED_WAITING si lleva tiempo). [[04 - Cerrojos#4.8 Condition|Ver 4.8 · Condition]]

> [!question] P293 · Crear una condición
> ¿Cuál es el método factoría de la interfaz Lock utilizado para crear una nueva variable o cola de condición asociada a dicho cerrojo?
> - a. getConditionQueue()
> - b. newCondition()
> - c. createCondition()
> - d. buildCondition()

> [!success]- Respuesta
>
> - b. ✅ newCondition()
>
> *Por qué:* `lock.newCondition()`. [[04 - Cerrojos#4.8 Condition|Ver 4.8 · Condition]]

> [!question] P294 · await() ya interrumpido
> ¿Qué ocurre si un hilo que llama a await() ya había sido marcado como interrumpido antes del inicio de la llamada?
> - a. El método cambia silenciosamente su comportamiento al equivalente de awaitUninterruptibly().
> - b. El hilo se reactiva de forma inmediata y se lanza la excepción InterruptedException.
> - c. Ignora el estado de interrupción previo y espera indefinidamente a la notificación de la condición.
> - d. El cerrojo se destruye y se genera una excepción de tipo IllegalStateException.

> [!success]- Respuesta
>
> - b. ✅ El hilo se reactiva de forma inmediata y se lanza la excepción InterruptedException.
>
> *Por qué:* Lanza `InterruptedException` de inmediato (salvo `awaitUninterruptibly()`). [[04 - Cerrojos#4.8 Condition|Ver 4.8 · Condition]]

> [!question] P295 · signal() con muchos esperando
> ¿Cuál es el riesgo o problema potencial de utilizar el método signal() en lugar de signalAll() cuando existen múltiples hilos esperando?
> - a. Lanza automáticamente una excepción IllegalMonitorStateException en el hilo emisor.
> - b. Se puede producir la falta de reactivación de hilos pertinentes y provocar errores sutiles de estancamiento.
> - c. Invalida las condiciones de justicia (fairness) configuradas en el ReentrantLock.
> - d. Provoca inmediatamente el problema de la manada desbocada (thundering herd problem).

> [!success]- Respuesta
>
> - b. ✅ Se puede producir la falta de reactivación de hilos pertinentes y provocar errores sutiles de estancamiento.
>
> *Por qué:* Si se despierta al hilo equivocado o a uno solo, otros que podrían avanzar no se reactivan: estancamientos sutiles. La manada desbocada la causa `signalAll()`, no `signal()`. [[04 - Cerrojos#4.8 Condition|Ver 4.8 · Condition]]

> [!question] P296 · Ventaja de Condition
> ¿Cuál es la ventaja primordial de utilizar la interfaz Condition frente al mecanismo intrínseco wait()/notify() con bloques synchronized?
> - a. Permite asociar múltiples colas de espera independientes a un mismo cerrojo.
> - b. Evita tener que manejar excepciones comprobadas como InterruptedException.
> - c. Garantiza un rendimiento en CPU nulo sin necesidad de usar hilos del sistema operativo.
> - d. Sustituye por completo el uso de estructuras de bucle para evaluar variables compartidas.

> [!success]- Respuesta
>
> - a. ✅ Permite asociar múltiples colas de espera independientes a un mismo cerrojo.
>
> *Por qué:* Varias colas de espera independientes por cerrojo. Sigue habiendo `InterruptedException` y bucles `while`. [[04 - Cerrojos#4.8 Condition|Ver 4.8 · Condition]]

> [!question] P297 · Notificación selectiva
> ¿Qué problema común de concurrencia se ayuda a reducir mediante la notificación selectiva de Condition en comparación con el uso generalizado de notifyAll()?
> - a. El problema de la manada desbocada (thundering herd problem).
> - b. La pérdida de referencias en variables volátiles.
> - c. La exclusión mutua involuntaria de hilos de lectura.
> - d. La degradación del recopilador de basura por asignación masiva.

> [!success]- Respuesta
>
> - a. ✅ El problema de la manada desbocada (thundering herd problem).
>
> *Por qué:* Despertar solo a los de la condición adecuada evita la manada desbocada (*thundering herd*): despertar a todos para que casi todos vuelvan a dormir. [[04 - Cerrojos#4.8 Condition|Ver 4.8 · Condition]]

> [!question] P298 · signal() vs signalAll()
> ¿Cuál es la diferencia sustancial entre los métodos signal() y signalAll() de una instancia de Condition?
> - a. signalAll() libera el cerrojo permanentemente y signal() solo de forma temporal.
> - b. signal() no requiere poseer el cerrojo y signalAll() exige la adquisición previa.
> - c. signal() despierta a un único hilo que esté esperando en esa condición, mientras que signalAll() despierta a todos los hilos en espera en ella.
> - d. signal() opera sobre ReentrantLock y signalAll() opera sobre monitores intrínsecos.

> [!success]- Respuesta
>
> - c. ✅ signal() despierta a un único hilo que esté esperando en esa condición, mientras que signalAll() despierta a todos los hilos en espera en ella.
>
> *Por qué:* `signal()` despierta a un hilo de esa condición; `signalAll()` a todos. Ambos exigen tener el cerrojo. [[04 - Cerrojos#4.8 Condition|Ver 4.8 · Condition]]

> [!question] P299 · await() sin el cerrojo
> ¿Qué excepción se lanza si un hilo intenta invocar el método await() sobre una Condition sin haber obtenido previamente el cerrojo correspondiente?
> - a. NullPointerException
> - b. InterruptedException
> - c. IllegalStateException
> - d. IllegalMonitorStateException

> [!success]- Respuesta
>
> - d. ✅ IllegalMonitorStateException
>
> *Por qué:* `IllegalMonitorStateException`. [[04 - Cerrojos#4.8 Condition|Ver 4.8 · Condition]]

> [!question] P300 · signal() en la condición equivocada
> ¿Qué ocurre si se hace signal() sobre una condición que no corresponde al evento de estado que acaba de suceder?
> - a. Se eliminan todos los hilos en espera de la memoria de la JVM.
> - b. Se notifica a hilos para los cuales el evento no es relevante, provocando desperdicio de recursos o ejecuciones ineficientes.
> - c. El cerrojo libera de manera automática a todos los hilos de la cola principal para evitar un interbloqueo.
> - d. La máquina virtual lanza inmediatamente un error de compilación en tiempo de ejecución.

> [!success]- Respuesta
>
> - b. ✅ Se notifica a hilos para los cuales el evento no es relevante, provocando desperdicio de recursos o ejecuciones ineficientes.
>
> *Por qué:* Se despierta a hilos a los que el evento no les sirve: vuelven a dormir y se malgastan recursos (y quizá no se despierta al que debía). [[04 - Cerrojos#4.8 Condition|Ver 4.8 · Condition]]

> [!question] P301 · Posición tras await()
> ¿Qué ocurre internamente con la posición de un hilo cuando invoca cualquier variante de await() en un objeto Condition?
> - a. Es retirado de la cola de adquisición, libera el cerrojo y es añadido a la cola específica de esa condición.
> - b. Conserva la posesión del cerrojo mientras se congela su ejecución temporalmente en la condición.
> - c. Pasa a ser gestionado directamente por los métodos wait() y notify() del objeto intrínseco Object.
> - d. Permanecerá en la cola de adquisición del cerrojo principal pero con la prioridad reducida al mínimo.

> [!success]- Respuesta
>
> - a. ✅ Es retirado de la cola de adquisición, libera el cerrojo y es añadido a la cola específica de esa condición.
>
> *Por qué:* El hilo libera el cerrojo, sale de la cola de adquisición y entra en la cola de esa condición; al ser señalado vuelve a la del cerrojo. [[04 - Cerrojos#4.8 Condition|Ver 4.8 · Condition]]

> [!question] P302 · awaitUninterruptibly()
> ¿En qué se diferencia principalmente el método awaitUninterruptibly() respecto a await() en un objeto Condition?
> - a. Utiliza los métodos nativos wait() y notify() del objeto intrínseco en lugar de la cola del cerrojo.
> - b. Permite ser ejecutado sin necesidad de haber adquirido el cerrojo ReentrantLock previamente.
> - c. Libera el cerrojo solo de manera parcial para permitir que otros hilos de lectura accedan a la sección crítica.
> - d. Ignora las interrupciones durante la espera, evitando lanzar InterruptedException y manteniéndose suspendido.

> [!success]- Respuesta
>
> - d. ✅ Ignora las interrupciones durante la espera, evitando lanzar InterruptedException y manteniéndose suspendido.
>
> *Por qué:* Sigue esperando aunque lo interrumpan y no lanza `InterruptedException` (el indicador queda activo al volver). [[04 - Cerrojos#4.8 Condition|Ver 4.8 · Condition]]

#### Cuestionario 4-11 · 4.11 Semaphore

> [!question] P303 · acquire(3) con 2 permisos
> Si un hilo ejecuta acquire(3) sobre un semáforo que en ese momento solo tiene 2 permisos disponibles, ¿qué sucede?
> - a. El hilo toma los 2 permisos disponibles y se bloquea a la espera de que quede libre 1 permiso adicional.
> - b. Se lanza una excepción IllegalArgumentException por falta de permisos suficientes.
> - c. El hilo se suspende completamente sin tomar ningún permiso hasta que existan al menos 3 permisos disponibles.
> - d. El método decrementa el contador a -1 y permite el paso inmediato del hilo.

> [!success]- Respuesta
>
> - c. ✅ El hilo se suspende completamente sin tomar ningún permiso hasta que existan al menos 3 permisos disponibles.
>
> *Por qué:* `acquire(n)` es todo o nada: el hilo espera sin coger ninguno hasta que haya al menos 3. [[04 - Cerrojos#4.11 Semaphore|Ver 4.11 · Semaphore]]

> [!question] P304 · Origen del semáforo
> ¿Quién introdujo el concepto de semáforo en la programación concurrente y en qué año?
> - a. Alan Turing en 1950
> - b. A.R. Hoare en 1978
> - c. Leslie Lamport en 1974
> - d. Edsger Dijkstra en 1965

> [!success]- Respuesta
>
> - d. ✅ Edsger Dijkstra en 1965
>
> *Por qué:* Edsger Dijkstra lo propuso en 1965 (operaciones P y V). [[04 - Cerrojos#4.11 Semaphore|Ver 4.11 · Semaphore]]

> [!question] P305 · tryAcquire(0, ...) en modo justo
> A diferencia de tryAcquire(), ¿cómo reacciona tryAcquire(0, TimeUnit.SECONDS) en un semáforo que tiene activado el modo justo?
> - a. Respeta el modo justo, impidiendo que el hilo adelanté a otros hilos que ya aguardaban en la cola.
> - b. Convierte temporalmente el semáforo en un objeto de tipo ReentrantLock no justo.
> - c. Lanza una excepción IllegalArgumentException por recibir un tiempo igual a cero.
> - d. Ignora la equidad exactamente igual que tryAcquire() al tener un tiempo límite de cero.

> [!success]- Respuesta
>
> - a. ✅ Respeta el modo justo, impidiendo que el hilo adelanté a otros hilos que ya aguardaban en la cola.
>
> *Por qué:* La versión con tiempo, aunque sea 0, respeta la cola y no adelanta a los que esperan; `tryAcquire()` sin argumentos sí hace *barging*. [[04 - Cerrojos#4.11 Semaphore|Ver 4.11 · Semaphore]]

> [!question] P306 · acquireUninterruptibly()
> ¿Cuál es la diferencia fundamental del método acquireUninterruptibly() frente a acquire()?
> - a. Garantiza la adquisición inmediata en orden FIFO sin importar si el semáforo es justo o no.
> - b. Ignora la bandera de interrupción del hilo y continúa esperando hasta obtener el permiso.
> - c. Retorna inmediatamente un indicador booleano si el hilo es interrumpido.
> - d. Permite pasar argumentos de permisos negativos sin lanzar excepciones en tiempo de ejecución.

> [!success]- Respuesta
>
> - b. ✅ Ignora la bandera de interrupción del hilo y continúa esperando hasta obtener el permiso.
>
> *Por qué:* Ignora la interrupción y sigue esperando hasta obtener el permiso. [[04 - Cerrojos#4.11 Semaphore|Ver 4.11 · Semaphore]]

> [!question] P307 · acquire() con contador a 0
> En la clase Semaphore de Java, ¿qué ocurre si un hilo ejecuta acquire() y el contador interno de permisos es igual a cero?
> - a. El método retorna inmediatamente el valor booleano false sin bloquear la ejecución.
> - b. El hilo entra en un bucle de espera activa (busy-waiting) consumiendo ciclos de procesamiento.
> - c. El hilo se suspende (bloquea) y pasa a la cola de espera hasta que otro hilo invoque release().
> - d. Se lanza una excepción comprobada de tipo InterruptedException de forma inmediata.

> [!success]- Respuesta
>
> - c. ✅ El hilo se suspende (bloquea) y pasa a la cola de espera hasta que otro hilo invoque release().
>
> *Por qué:* El hilo se suspende en la cola hasta que otro haga `release()`. No hace espera activa ni devuelve `false` (eso es `tryAcquire()`). [[04 - Cerrojos#4.11 Semaphore|Ver 4.11 · Semaphore]]

> [!question] P308 · tryAcquire() en modo justo
> ¿Qué comportamiento caracteriza al método tryAcquire() sin argumentos cuando se invoca sobre un semáforo configurado en modo justo (fair = true)?
> - a. Retorna false de manera automática siempre que la opción fair sea verdadera.
> - b. Respeta estrictamente el orden FIFO de la cola y se bloquea si hay hilos esperando previamente.
> - c. Ignora el modo justo y puede adquirir el permiso si queda libre en ese instante (barging), adelantando a hilos en cola.
> - d. Lanza la excepción InterruptedException si la cola de espera no se encuentra vacía.

> [!success]- Respuesta
>
> - c. ✅ Ignora el modo justo y puede adquirir el permiso si queda libre en ese instante (barging), adelantando a hilos en cola.
>
> *Por qué:* Ignora la equidad: si hay permiso libre en ese instante lo coge, adelantando a los hilos en cola. [[04 - Cerrojos#4.11 Semaphore|Ver 4.11 · Semaphore]]

> [!question] P309 · availablePermits()
> ¿Qué información proporciona el método availablePermits() de la clase Semaphore?
> - a. Retorna el valor máximo inmutable con el que fue creado el semáforo.
> - b. Indica mediante un booleano si la opción de equidad está habilitada.
> - c. Devuelve el número actual de permisos disponibles en el contador interno del semáforo.
> - d. Devuelve la cantidad de hilos suspendidos en la cola de espera del semáforo.

> [!success]- Respuesta
>
> - c. ✅ Devuelve el número actual de permisos disponibles en el contador interno del semáforo.
>
> *Por qué:* Número actual de permisos disponibles. Los hilos en cola los da `getQueueLength()`. [[04 - Cerrojos#4.11 Semaphore|Ver 4.11 · Semaphore]]

> [!question] P310 · acquire() con contador > 0
> En el funcionamiento interno de un semáforo, ¿qué ocurre cuando un hilo invoca la operación acquire() y el contador interno es mayor que cero?
> - a. El hilo se bloquea temporalmente hasta que el contador llegue exactamente a cero.
> - b. El semáforo incrementa el contador en 1 y suspende el hilo hasta que se llame a release().
> - c. El semáforo reinicia el contador al valor máximo permitido y cede la ejecución a otro hilo.
> - d. El semáforo decrementa su contador en 1 y permite inmediatamente el acceso al hilo.

> [!success]- Respuesta
>
> - d. ✅ El semáforo decrementa su contador en 1 y permite inmediatamente el acceso al hilo.
>
> *Por qué:* Decrementa el contador en 1 y deja pasar al hilo inmediatamente. [[04 - Cerrojos#4.11 Semaphore|Ver 4.11 · Semaphore]]

> [!question] P311 · Interrumpir un acquire()
> ¿Qué evento se desencadena cuando un hilo bloqueado en acquire() es interrumpido con Thread.interrupt()?
> - a. El contador se decrementa y el método devuelve el valor booleano false.
> - b. El hilo ignora la interrupción y permanece en estado WAITING hasta obtener el permiso.
> - c. El semáforo invalida permanentemente todos sus permisos restantes.
> - d. Se reactiva el hilo de inmediato y el método lanza la excepción InterruptedException.

> [!success]- Respuesta
>
> - d. ✅ Se reactiva el hilo de inmediato y el método lanza la excepción InterruptedException.
>
> *Por qué:* El hilo se reactiva y `acquire()` lanza `InterruptedException`. [[04 - Cerrojos#4.11 Semaphore|Ver 4.11 · Semaphore]]

> [!question] P312 · Patrón Señalización
> En el patrón de sincronización de Señalización (Signal pattern), ¿cómo se coordinan dos hilos dependientes mediante un semáforo?
> - a. El hilo receptor se bloquea haciendo acquire() en un semáforo inicializado en 0 hasta que el emisor ejecuta release().
> - b. El hilo receptor invoca release() para notificar al emisor que ya puede ejecutar acquire().
> - c. El hilo emisor realiza una espera activa (busy-waiting) consultando el valor del contador hasta que el receptor lo decrementa.
> - d. Ambos hilos ejecutan acquire() de forma simultánea sobre un semáforo inicializado en 1.

> [!success]- Respuesta
>
> - a. ✅ El hilo receptor se bloquea haciendo acquire() en un semáforo inicializado en 0 hasta que el emisor ejecuta release().
>
> *Por qué:* Semáforo a 0: el receptor hace `acquire()` y espera; el emisor hace `release()` cuando ocurre el evento. [[04 - Cerrojos#4.11 Semaphore|Ver 4.11 · Semaphore]]

> [!question] P313 · release()
> ¿Qué ocurre internamente cuando un hilo invoca el método release() sobre una instancia de Semaphore?
> - a. Restablece inmediatamente la cuenta de permisos al valor inicial fijado en la construcción.
> - b. Decrementa en 1 el contador de permisos y bloquea al hilo llamador si el resultado es cero.
> - c. Incrementa en 1 el contador de permisos y desbloquea a uno de los hilos suspendidos en acquire(), si los hubiera.
> - d. Lanza una excepción de tipo IllegalMonitorStateException si el hilo no poseía previamente el permiso.

> [!success]- Respuesta
>
> - c. ✅ Incrementa en 1 el contador de permisos y desbloquea a uno de los hilos suspendidos en acquire(), si los hubiera.
>
> *Por qué:* Incrementa el contador en 1 y, si hay hilos esperando, despierta a uno. No exige haber hecho `acquire()` antes. [[04 - Cerrojos#4.11 Semaphore|Ver 4.11 · Semaphore]]

> [!question] P314 · isFair()
> ¿Qué indica el valor de retorno true al ejecutar el método isFair() sobre un semáforo?
> - a. Confirma que el contador de recursos disponibles es superior a cero.
> - b. Asegura que el método tryAcquire() sin parámetros respetará también la cola de espera.
> - c. Indica que el semáforo se comporta exactamente como un ReentrantLock exclusivo en todos sus métodos.
> - d. Garantiza que los hilos bloqueados serán reactivados en el orden FIFO en que solicitaron el acceso.

> [!success]- Respuesta
>
> - d. ✅ Garantiza que los hilos bloqueados serán reactivados en el orden FIFO en que solicitaron el acceso.
>
> *Por qué:* `true` significa modo justo: los hilos se atienden en orden FIFO. `tryAcquire()` sin argumentos sigue ignorándolo (b falsa). [[04 - Cerrojos#4.11 Semaphore|Ver 4.11 · Semaphore]]

> [!question] P315 · release() en finally
> En la práctica estándar con Java Semaphore, ¿por qué se sitúa la llamada al método release() dentro de un bloque finally?
> - a. Para impedir que otros hilos utilicen métodos informativos como getQueueLength().
> - b. Para asegurar la liberación del recurso independientemente de si la sección crítica completa normalmente o sufre una excepción.
> - c. Porque el compilador de Java genera un error de sintaxis si release() está fuera de finally.
> - d. Para obligar a la máquina virtual a ejecutar la liberación antes de cualquier llamada a acquire().

> [!success]- Respuesta
>
> - b. ✅ Para asegurar la liberación del recurso independientemente de si la sección crítica completa normalmente o sufre una excepción.
>
> *Por qué:* Así el permiso se devuelve aunque la sección crítica lance una excepción. [[04 - Cerrojos#4.11 Semaphore|Ver 4.11 · Semaphore]]

> [!question] P316 · drainPermits()
> ¿Cuál es la función del método drainPermits() en la clase Semaphore?
> - a. Incrementa el contador interno al máximo valor admitido por la memoria del sistema.
> - b. Adquiere todos los permisos disponibles, estableciendo el contador del semáforo a 0 y retornando el número de permisos obtenidos.
> - c. Reanima a todos los hilos que estaban bloqueados en la cola de espera.
> - d. Cancela todas las tareas pendientes y libera los recursos asociados a la cola de impresión.

> [!success]- Respuesta
>
> - b. ✅ Adquiere todos los permisos disponibles, estableciendo el contador del semáforo a 0 y retornando el número de permisos obtenidos.
>
> *Por qué:* Coge todos los permisos disponibles, deja el contador a 0 y devuelve cuántos obtuvo. [[04 - Cerrojos#4.11 Semaphore|Ver 4.11 · Semaphore]]

> [!question] P317 · Flexibilidad del semáforo
> De acuerdo con el texto, ¿cuáles son las dos razones principales por las que los semáforos son más flexibles que los cerrojos simples, a pesar de implicar un coste adicional en rendimiento?
> - a. Aseguran automáticamente la atomicidad de las estructuras complejas sin requerir cerrojos auxiliares.
> - b. No requieren la gestión de excepciones de interrupción y admiten hilos infinitos.
> - c. Permiten adquirir y liberar múltiples instancias del recurso a la vez, y posibilitan la liberación desde hilos distintos al adquirente.
> - d. Evitan totalmente los problemas de interbloqueo (deadlock) en cualquier patrón de sincronización.

> [!success]- Respuesta
>
> - c. ✅ Permiten adquirir y liberar múltiples instancias del recurso a la vez, y posibilitan la liberación desde hilos distintos al adquirente.
>
> *Por qué:* Permite adquirir y liberar varios permisos a la vez, y que libere un hilo distinto del que adquirió. [[04 - Cerrojos#4.11 Semaphore|Ver 4.11 · Semaphore]]

> [!question] P318 · Permisos negativos
> ¿Qué ocurre si se pasa un número negativo como argumento a los métodos sobrecargados de adquisición o liberación (por ejemplo release(-2))?
> - a. El semáforo invierte el signo internamente y ejecuta la operación sobre el valor absoluto.
> - b. Se lanza una excepción de tipo InterruptedException de manera inmediata.
> - c. El contador decrementa en lugar de incrementar sin notificar ningún fallo.
> - d. Se lanza una excepción de tipo IllegalArgumentException.

> [!success]- Respuesta
>
> - d. ✅ Se lanza una excepción de tipo IllegalArgumentException.
>
> *Por qué:* `acquire(-n)` o `release(-n)` lanzan `IllegalArgumentException`. [[04 - Cerrojos#4.11 Semaphore|Ver 4.11 · Semaphore]]

> [!question] P319 · acquire() con contador a 0
> ¿Qué ocurre cuando un hilo invoca el método acquire() en un semáforo cuyo contador interno es exactamente igual a 0?
> - a. El semáforo lanza inmediatamente una excepción IllegalStateException.
> - b. El contador pasa automáticamente a -1 y el hilo continúa su ejecución sin interrupción.
> - c. El método retorna inmediatamente false para indicar que el recurso no está disponible.
> - d. El hilo pasa al estado de WAITING y queda suspendido hasta que el contador sea mayor que 0.

> [!success]- Respuesta
>
> - d. ✅ El hilo pasa al estado de WAITING y queda suspendido hasta que el contador sea mayor que 0.
>
> *Por qué:* El hilo queda en WAITING hasta que el contador sea mayor que 0. [[04 - Cerrojos#4.11 Semaphore|Ver 4.11 · Semaphore]]

> [!question] P320 · Semáforo binario vs ReentrantLock
> Aunque un semáforo binario (inicializado en 1) permite lograr la exclusión mutua, ¿cuál es una diferencia conceptual y funcional clave respecto a ReentrantLock según la documentación?
> - a. ReentrantLock no admite políticas de equidad (fairness), a diferencia de Semaphore.
> - b. Semaphore permite que un hilo distinto al que realizó la llamada a acquire() ejecute la liberación con release().
> - c. Un Semaphore requiere obligatoriamente que el hilo que libera el permiso sea el mismo que lo adquirió.
> - d. ReentrantLock consume el doble de memoria al no poder gestionar contadores mayores que 1.

> [!success]- Respuesta
>
> - b. ✅ Semaphore permite que un hilo distinto al que realizó la llamada a acquire() ejecute la liberación con release().
>
> *Por qué:* Un semáforo no tiene propietario: otro hilo puede hacer `release()`. `ReentrantLock` exige que libere el dueño y también admite modo justo. [[04 - Cerrojos#4.11 Semaphore|Ver 4.11 · Semaphore]]

> [!question] P321 · new Semaphore(5)
> Si se instancia un semáforo mediante new Semaphore(5), ¿qué representa con precisión el entero 5 según el comportamiento de la clase en Java?
> - a. El número de reintentos de adquisición que realizará un hilo antes de lanzar una excepción.
> - b. El número de hilos que se mantendrán en cola antes de activar el modo justo.
> - c. El límite máximo infranqueable de permisos que el semáforo aceptará en toda su vida útil.
> - d. El valor inicial del contador interno del semáforo.

> [!success]- Respuesta
>
> - d. ✅ El valor inicial del contador interno del semáforo.
>
> *Por qué:* Es el valor inicial del contador. No es un máximo: `release()` de más puede superarlo. [[04 - Cerrojos#4.11 Semaphore|Ver 4.11 · Semaphore]]

> [!question] P322 · Mutex con semáforo
> ¿Cómo se configura un semáforo para implementar el patrón Mutex (exclusión mutua)?
> - a. Como un semáforo inicializado con 1 permiso que protege la sección crítica.
> - b. Como un semáforo con permisos ilimitados que registra únicamente la cantidad de accesos concurrentes.
> - c. Como un semáforo inicializado en 0 que retiene a todos los hilos hasta que el hilo principal libera los permisos.
> - d. Como una pareja de semáforos intercalados cuyo valor fluctúa entre positivo y negativo.

> [!success]- Respuesta
>
> - a. ✅ Como un semáforo inicializado con 1 permiso que protege la sección crítica.
>
> *Por qué:* Un semáforo de 1 permiso alrededor de la sección crítica. [[04 - Cerrojos#4.11 Semaphore|Ver 4.11 · Semaphore]]

> [!question] P323 · release() de más
> ¿Qué consecuencia directa tiene ejecutar llamadas adicionales a release() que no fueron precedidas por llamadas a acquire()?
> - a. El contador interno se incrementa indebidamente, pudiendo permitir un acceso concurrente superior al cupo pretendido.
> - b. El semáforo descarta la operación en silencio manteniendo el contador en su valor del constructor.
> - c. Java lanza una excepción de tipo IllegalMonitorStateException indicando un desbordamiento.
> - d. Todos los hilos que aguardan en la cola entran en estado de interrupción permanente.

> [!success]- Respuesta
>
> - a. ✅ El contador interno se incrementa indebidamente, pudiendo permitir un acceso concurrente superior al cupo pretendido.
>
> *Por qué:* El contador crece por encima de lo previsto y pueden entrar más hilos de los que se quería. No lanza excepción. [[04 - Cerrojos#4.11 Semaphore|Ver 4.11 · Semaphore]]

### Tema 5 · Barreras

#### Cuestionario 5-2 · 5.2 CountDownLatch

> [!question] P324 · Latch vs cerrojos
> ¿Qué distinción fundamental existe entre los mecanismos de exclusión mutua tradicionales (como cerrojos) y una barrera de sincronización como CountDownLatch?
> - a. CountDownLatch actúa como un semáforo contador estricto que limita la cantidad de hilos que pueden leer simultáneamente un recurso.
> - b. CountDownLatch no protege recursos compartidos frente a accesos concurrentes, sino que sincroniza el avance y progreso temporal de los hilos.
> - c. CountDownLatch garantiza exclusión mutua para escritura y concurrencia abierta para operaciones de lectura.
> - d. CountDownLatch bloquea las estructuras de memoria del sistema operativo para evitar condiciones de carrera a nivel de kernel.

> [!success]- Respuesta
>
> - b. ✅ CountDownLatch no protege recursos compartidos frente a accesos concurrentes, sino que sincroniza el avance y progreso temporal de los hilos.
>
> *Por qué:* Un `CountDownLatch` no protege recursos: sincroniza el avance de los hilos en el tiempo. [[05 - Barreras#5.2 CountDownLatch|Ver 5.2 · CountDownLatch]]

> [!question] P325 · Arranque sincronizado con latch
> En el patrón clásico de inicio en paralelo o arranque sincronizado con CountDownLatch, ¿cuál es la secuencia operativa correcta?
> - a. Los trabajadores inician inmediatamente su trabajo y el CountDownLatch se utiliza exclusivamente para detener la JVM si un hilo falla.
> - b. El coordinador invoca countDown() N veces seguidas y los trabajadores solo hacen llamadas periódicas a getCount().
> - c. Se inicializa el pestillo con el número de trabajadores; cada trabajador se inicializa, llama a countDown() y espera en await(); el coordinador espera en await() hasta que todos estén listos, reactivándose todos simultáneamente al llegar a 0.
> - d. Cada trabajador crea su propio CountDownLatch independiente y el hilo principal los combina mediante un CyclicBarrier.

> [!success]- Respuesta
>
> - c. ✅ Se inicializa el pestillo con el número de trabajadores; cada trabajador se inicializa, llama a countDown() y espera en await(); el coordinador espera en await() hasta que todos estén listos, reactivándose todos simultáneamente al llegar a 0.
>
> *Por qué:* Latch con N trabajadores: cada uno se prepara, hace `countDown()` y espera en `await()`; al llegar a 0 se reactivan todos a la vez (también el coordinador). [[05 - Barreras#5.2 CountDownLatch|Ver 5.2 · CountDownLatch]]

> [!question] P326 · Interrupción en await() del latch
> Si un hilo es interrumpido mientras permanece suspendido esperando en el método await() de un CountDownLatch, el método reacciona inmediatamente lanzando la excepción comprobada `______`

> [!success]- Respuesta
>
> ✅ `InterruptedException`
>
> *Por qué:* `await()` responde a la interrupción lanzándola. [[05 - Barreras#5.2 CountDownLatch|Ver 5.2 · CountDownLatch]]

> [!question] P327 · Reducir el contador
> Cada vez que concluye una de las operaciones gestionadas que reduce el recuento interno de un CountDownLatch, se debe invocar expresamente el método `______`

> [!success]- Respuesta
>
> ✅ `countDown()`
>
> *Por qué:* Cada evento completado se señala con `countDown()`. [[05 - Barreras#5.2 CountDownLatch|Ver 5.2 · CountDownLatch]]

> [!question] P328 · Latch ya a 0
> ¿Qué ocurre cuando el contador interno de un CountDownLatch llega a 0 y posteriormente otros hilos invocan await() o countDown()?
> - a. Todas las llamadas posteriores no tienen efecto alguno: await() retorna inmediatamente sin suspender al hilo y countDown() no altera el estado del objeto.
> - b. Las llamadas a await() lanzan inmediatamente una excepción IllegalStateException indicando pestillo cerrado.
> - c. El objeto se reinicializa automáticamente con el valor inicial fijado en el constructor y vuelve a bloquear los hilos.
> - d. El método await() queda bloqueado indefinidamente porque el pestillo ya no puede recibir nuevos eventos.

> [!success]- Respuesta
>
> - a. ✅ Todas las llamadas posteriores no tienen efecto alguno: await() retorna inmediatamente sin suspender al hilo y countDown() no altera el estado del objeto.
>
> *Por qué:* Queda abierto para siempre: `await()` retorna al momento y `countDown()` no hace nada. [[05 - Barreras#5.2 CountDownLatch|Ver 5.2 · CountDownLatch]]

> [!question] P329 · await con tiempo agotado
> Si transcurre el tiempo máximo de espera especificado en el método sobrecargado await(timeout, timeUnit) sin que el contador llegue a cero, el hilo se reactiva y el método retorna el valor booleano `______`

> [!success]- Respuesta
>
> ✅ `false`
>
> *Por qué:* Devuelve `false` si vence el tiempo sin que el contador llegue a 0. [[05 - Barreras#5.2 CountDownLatch|Ver 5.2 · CountDownLatch]]

> [!question] P330 · Reiniciar un CountDownLatch
> ¿Existe alguna forma en la API de Java de reiniciar el contador de un objeto CountDownLatch o de modificar directamente su valor tras su creación?
> - a. Sí, asignándole un valor negativo en countDown() para forzar un reinicio aritmético.
> - b. Sí, mediante el método reset(), el cual restaura el contador al valor original especificado en el constructor.
> - c. Sí, invocando el método modificador setCount(int newCount) desde el hilo propietario.
> - d. No, no existe ninguna forma de reinicializar el contador ni de modificarlo directamente; el único método que altera su valor es countDown() reduciéndolo de uno en uno.

> [!success]- Respuesta
>
> - d. ✅ No, no existe ninguna forma de reinicializar el contador ni de modificarlo directamente; el único método que altera su valor es countDown() reduciéndolo de uno en uno.
>
> *Por qué:* No hay `reset()` ni `setCount()`: solo `countDown()` lo modifica, de uno en uno. Es de un solo uso. [[05 - Barreras#5.2 CountDownLatch|Ver 5.2 · CountDownLatch]]

> [!question] P331 · Interrupción en await()
> ¿Cómo reaccionan los métodos await() y await(timeout, unit) si el hilo en espera es interrumpido mediante interrupt() o si ya tenía el flag de interrupción activado antes de invocarlos?
> - a. Retornan silenciosamente false sin lanzar excepciones ni alterar el flujo del hilo bloqueado.
> - b. Ignoran la señal de interrupción hasta que el contador interno alcance el valor 0, preservando el flag para su consulta posterior.
> - c. Lanzan la excepción comprobada InterruptedException, limpian el estado de interrupción y reactivan inmediatamente el hilo correspondiente.
> - d. Fuerzan la terminación abrupta de la JVM mediante un error de tipo ThreadDeath.

> [!success]- Respuesta
>
> - c. ✅ Lanzan la excepción comprobada InterruptedException, limpian el estado de interrupción y reactivan inmediatamente el hilo correspondiente.
>
> *Por qué:* Lanzan `InterruptedException`, limpian el indicador y el hilo se reactiva al momento. [[05 - Barreras#5.2 CountDownLatch|Ver 5.2 · CountDownLatch]]

> [!question] P332 · countDown()
> ¿Qué acción ejecuta internamente el método countDown() y qué consecuencia inmediata tiene el hecho de que el contador alcance el valor 0?
> - a. Pone a cero el contador inmediatamente sin importar su valor previo y suspende al hilo que lo invocó.
> - b. Decrementa el contador en una unidad y suspende al hilo actual para transferir la CPU al siguiente hilo en la cola.
> - c. Decrementa el contador interno en una unidad; si el contador llega a 0, se reactivan todos los hilos que estaban suspendidos en llamadas a await().
> - d. Incrementa el número de permisos disponibles permitiendo el avance de un único hilo por cada invocación.

> [!success]- Respuesta
>
> - c. ✅ Decrementa el contador interno en una unidad; si el contador llega a 0, se reactivan todos los hilos que estaban suspendidos en llamadas a await().
>
> *Por qué:* Decrementa en 1; al llegar a 0 despierta a todos los hilos en `await()`. No bloquea a quien lo llama. [[05 - Barreras#5.2 CountDownLatch|Ver 5.2 · CountDownLatch]]

> [!question] P333 · Repetir el ciclo
> Dado que un objeto CountDownLatch es de un solo uso (*one-shot*) y no puede reinicializarse, ¿qué debe hacer una aplicación si requiere repetir exactamente el mismo ciclo de sincronización de eventos en fases sucesivas?
> - a. Debe llamar a countDown() con valores negativos para incrementar el contador interno hasta el valor original.
> - b. Debe invocar el método reset() para reiniciar el contador antes de que los hilos vuelvan a ejecutar await().
> - c. Debe instanciar obligatoriamente un nuevo objeto CountDownLatch para cada nuevo ciclo, o bien optar por una barrera cíclica y reutilizable como CyclicBarrier.
> - d. Debe forzar la recolección de basura del objeto mediante System.gc() para que el recolector reasigne el contador original.

> [!success]- Respuesta
>
> - c. ✅ Debe instanciar obligatoriamente un nuevo objeto CountDownLatch para cada nuevo ciclo, o bien optar por una barrera cíclica y reutilizable como CyclicBarrier.
>
> *Por qué:* Hay que crear un `CountDownLatch` nuevo por ciclo o usar una barrera reutilizable como `CyclicBarrier`. [[05 - Barreras#5.2 CountDownLatch|Ver 5.2 · CountDownLatch]]

> [!question] P334 · await con cuenta a cero a tiempo
> En caso de que la cuenta atrás de un CountDownLatch alcance exitosamente el valor cero antes de que expire el tiempo fijado en await(timeout, timeUnit), dicho método devolverá el valor booleano `______`

> [!success]- Respuesta
>
> ✅ `true`
>
> *Por qué:* Devuelve `true` si el contador llegó a 0 antes del tiempo. [[05 - Barreras#5.2 CountDownLatch|Ver 5.2 · CountDownLatch]]

> [!question] P335 · await() con contador > 0
> ¿Qué sucede exactamente cuando un hilo ejecuta el método await() sobre un CountDownLatch cuyo contador interno tiene un valor estrictamente mayor que 0?
> - a. El método await() decrementa el contador en una unidad y retorna inmediatamente false.
> - b. El hilo llamador se suspende y permanece bloqueado en espera pasiva hasta que el contador interno alcance el valor 0 (o sea interrumpido).
> - c. El hilo llamador lanza de inmediato una excepción de tipo IllegalStateException por intento de acceso prematuro.
> - d. El hilo llamador entra en un bucle de espera activa (busy waiting) consumiendo ciclos de CPU hasta que el contador cambie.

> [!success]- Respuesta
>
> - b. ✅ El hilo llamador se suspende y permanece bloqueado en espera pasiva hasta que el contador interno alcance el valor 0 (o sea interrumpido).
>
> *Por qué:* El hilo se suspende (espera pasiva) hasta que el contador llegue a 0 o lo interrumpan. [[05 - Barreras#5.2 CountDownLatch|Ver 5.2 · CountDownLatch]]

> [!question] P336 · Consultar el contador
> ¿Qué método proporciona CountDownLatch para inspeccionar el estado de la cuenta atrás y qué tipo de dato retorna?
> - a. El método getRemainingOperations(), que retorna un entero de tipo int.
> - b. El método isOpened(), que retorna un valor booleano indicando si el contador es 0.
> - c. El método getCount(), que retorna un valor de tipo long correspondiente al recuento actual del pestillo.
> - d. El método availablePermits(), que retorna la cantidad de permisos en un AtomicInteger.

> [!success]- Respuesta
>
> - c. ✅ El método getCount(), que retorna un valor de tipo long correspondiente al recuento actual del pestillo.
>
> *Por qué:* `getCount()` devuelve un `long`. [[05 - Barreras#5.2 CountDownLatch|Ver 5.2 · CountDownLatch]]

> [!question] P337 · Argumento del constructor
> Al instanciar un objeto new CountDownLatch(int count), ¿qué representa formalmente el argumento entero pasado a su constructor?
> - a. El número máximo de hilos simultáneos que pueden invocar el método await() sin quedar bloqueados.
> - b. El tiempo en milisegundos que los hilos permanecerán dormidos en la cola de espera antes de continuar de forma autónoma.
> - c. La cantidad de veces que la barrera puede reciclarse cíclicamente antes de quedar inutilizable.
> - d. El número total de operaciones o eventos que los hilos deben esperar que se ejecuten antes de que el pestillo se abra y se les permita continuar.

> [!success]- Respuesta
>
> - d. ✅ El número total de operaciones o eventos que los hilos deben esperar que se ejecuten antes de que el pestillo se abra y se les permita continuar.
>
> *Por qué:* Número de operaciones o eventos que hay que esperar para que se abra el pestillo. [[05 - Barreras#5.2 CountDownLatch|Ver 5.2 · CountDownLatch]]

> [!question] P338 · Eventos, no hilos
> ¿Cuál es la diferencia conceptual clave entre sincronizar 'puntos de ejecución de hilos' y la sincronización que realiza CountDownLatch?
> - a. CountDownLatch solo contabiliza eventos generados por llamadas al sistema (syscalls) del kernel y no por código en espacio de usuario.
> - b. CountDownLatch bloquea el avance de hilos hasta que ocurra un número determinado de eventos, independientemente de qué hilos o cuántos hilos generen dichos eventos.
> - c. CountDownLatch asocia cada unidad del contador a la dirección de memoria de la pila (stack) de un hilo específico.
> - d. CountDownLatch exige que exactamente N hilos físicos distintos se encuentren físicamente suspendidos en la misma línea de código.

> [!success]- Respuesta
>
> - b. ✅ CountDownLatch bloquea el avance de hilos hasta que ocurra un número determinado de eventos, independientemente de qué hilos o cuántos hilos generen dichos eventos.
>
> *Por qué:* El latch espera N eventos sin importar qué hilos los producen ni cuántos. [[05 - Barreras#5.2 CountDownLatch|Ver 5.2 · CountDownLatch]]

> [!question] P339 · Equidad en CountDownLatch
> Respecto a las políticas de equidad (justicia) y la gestión de esperas en CountDownLatch, ¿qué características específicas tiene?
> - a. No implementa ningún modo de justicia (fairness) y no existe ninguna variante de await() en la que no sea posible interrumpir al hilo.
> - b. Permite configurar un modo de justicia mediante un constructor booleano CountDownLatch(int count, boolean fair).
> - c. Ofrece el método awaitUninterruptibly() para ignorar cualquier interrupción durante el bloqueo.
> - d. Garantiza un orden FIFO estricto de reactivación de hilos cuando el contador llega a cero mediante colas justas de sincronización.

> [!success]- Respuesta
>
> - a. ✅ No implementa ningún modo de justicia (fairness) y no existe ninguna variante de await() en la que no sea posible interrumpir al hilo.
>
> *Por qué:* No tiene modo justo ni ninguna variante de `await()` no interrumpible. [[05 - Barreras#5.2 CountDownLatch|Ver 5.2 · CountDownLatch]]

> [!question] P340 · await(timeout) true o false
> En el método sobrecargado boolean await(long timeout, TimeUnit unit), ¿bajo qué condiciones exactas se retorna el valor true o false?
> - a. Retorna true si el contador interno alcanza 0 antes de que expire el tiempo; retorna false si transcurre el tiempo máximo de espera sin que el contador llegue a 0.
> - b. Retorna trueúnicamente si el hilo llamador realizó al menos un decremento con countDown(); en caso contrario, retorna false.
> - c. Retorna true si la espera fue interrumpida por otro hilo; retorna false si finalizó por terminación natural de la cuenta.
> - d. Retorna siempre true si no se lanzan excepciones, ya que la expiración del timeout lanza obligatoriamente TimeoutException.

> [!success]- Respuesta
>
> - a. ✅ Retorna true si el contador interno alcanza 0 antes de que expire el tiempo; retorna false si transcurre el tiempo máximo de espera sin que el contador llegue a 0.
>
> *Por qué:* `true` si el contador llega a 0 a tiempo; `false` si vence el plazo. No lanza `TimeoutException`. [[05 - Barreras#5.2 CountDownLatch|Ver 5.2 · CountDownLatch]]

> [!question] P341 · countDown() y los hilos
> Respecto a la relación entre hilos y la invocación de countDown(), ¿qué regla fundamental establece la especificación de CountDownLatch?
> - a. Cada hilo tiene estrictamente prohibido invocar countDown() más de una vez, lanzándose IllegalMonitorStateException en llamadas consecutivas.
> - b. Cada invocación a countDown() debe provenir obligatoriamente de un identificador de hilo (threadId) diferente.
> - c. Un mismo hilo puede gestionar múltiples operaciones y, por tanto, invocar al método countDown() más de una vez a lo largo de su ejecución.
> - d. Solo el hilo principal o coordinador que instanció el CountDownLatch tiene privilegios para invocar countDown().

> [!success]- Respuesta
>
> - c. ✅ Un mismo hilo puede gestionar múltiples operaciones y, por tanto, invocar al método countDown() más de una vez a lo largo de su ejecución.
>
> *Por qué:* Un mismo hilo puede hacer varios `countDown()` si gestiona varias operaciones. [[05 - Barreras#5.2 CountDownLatch|Ver 5.2 · CountDownLatch]]

> [!question] P342 · Hasta cuándo espera await()
> Cuando un hilo ejecuta la llamada await() sobre un CountDownLatch, su ejecución se suspende hasta que el contador interno de la barrera alcanza el valor `______`

> [!success]- Respuesta
>
> ✅ **0 (cero)**
>
> *Por qué:* Espera hasta que el contador llega a 0. [[05 - Barreras#5.2 CountDownLatch|Ver 5.2 · CountDownLatch]]

> [!question] P343 · Qué es CountDownLatch
> ¿Cuál es la naturaleza conceptual y el propósito primordial de la clase CountDownLatch dentro de las utilidades de concurrencia de Java?
> - a. Es una estructura de datos de tipo cola bloqueante orientada al intercambio bidireccional de mensajes entre dos hilos.
> - b. Es una barrera de sincronización basada en un contador no reutilizable que permite a uno o más hilos esperar hasta que se complete un número determinado de operaciones o eventos.
> - c. Es un monitor intrínseco reentrante cíclico capaz de reiniciar automáticamente su contador cuando todos los hilos alcanzan el punto de espera.
> - d. Es un cerrojo de exclusión mutua diseñado para controlar el acceso exclusivo y secuencial a una sección crítica compartida.

> [!success]- Respuesta
>
> - b. ✅ Es una barrera de sincronización basada en un contador no reutilizable que permite a uno o más hilos esperar hasta que se complete un número determinado de operaciones o eventos.
>
> *Por qué:* Barrera basada en un contador no reutilizable para esperar a que se completen N operaciones o eventos. [[05 - Barreras#5.2 CountDownLatch|Ver 5.2 · CountDownLatch]]

> [!question] P344 · Latch vs CyclicBarrier
> ¿Cuál es la diferencia primordial entre CountDownLatch y CyclicBarrier?
> - a. CountDownLatch es cíclico y se reinicia llamando a reset(), mientras que CyclicBarrier se destruye tras su primer uso.
> - b. CountDownLatch se centra en contar eventos para liberar hilos al alcanzar un umbral y es de un solo uso; CyclicBarrier sincroniza hilos en un punto de encuentro donde todos deben converger antes de continuar, y es reutilizable cíclicamente.
> - c. CountDownLatch opera exclusivamente en espacio de usuario mediante CAS, mientras que CyclicBarrier requiere semáforos del sistema operativo.
> - d. CountDownLatch solo admite un único hilo esperando en await(), mientras que CyclicBarrier permite hilos ilimitados.

> [!success]- Respuesta
>
> - b. ✅ CountDownLatch se centra en contar eventos para liberar hilos al alcanzar un umbral y es de un solo uso; CyclicBarrier sincroniza hilos en un punto de encuentro donde todos deben converger antes de continuar, y es reutilizable cíclicamente.
>
> *Por qué:* El latch cuenta eventos y es de un solo uso; `CyclicBarrier` es un punto de encuentro de hilos y se reutiliza. [[05 - Barreras#5.2 CountDownLatch|Ver 5.2 · CountDownLatch]]

> [!question] P345 · Consultar el contador
> Para consultar en cualquier momento el estado del contador interno sin alterar su valor ni bloquear el hilo, la clase CountDownLatch ofrece el método informativo `______`

> [!success]- Respuesta
>
> ✅ `getCount()`
>
> *Por qué:* No modifica el contador ni bloquea. [[05 - Barreras#5.2 CountDownLatch|Ver 5.2 · CountDownLatch]]

#### Cuestionario 5-3 · 5.3 CyclicBarrier

> [!question] P346 · getNumberWaiting() y getParties()
> ¿Qué información proporcionan respectivamente los métodos inspectores `getNumberWaiting()` y `getParties()` en la clase `CyclicBarrier`?
> - a. `getNumberWaiting()` retorna el tiempo medio de bloqueo de los hilos en milisegundos, y `getParties()` retorna el tamaño máximo del pool de hilos.
> - b. `getNumberWaiting()` retorna el número de hilos que se encuentran suspendidos en la barrera en ese instante, y `getParties()` retorna el número total de hilos requeridos para abrirla.
> - c. `getNumberWaiting()` indica cuántas fases restan por ejecutar en el algoritmo, y `getParties()` retorna cuántos hilos han finalizado completamente su ciclo de vida.
> - d. `getNumberWaiting()` indica el número de hilos que aún no han llegado a la barrera, y `getParties()` retorna el índice asignado al hilo en ejecución.

> [!success]- Respuesta
>
> - b. ✅ `getNumberWaiting()` retorna el número de hilos que se encuentran suspendidos en la barrera en ese instante, y `getParties()` retorna el número total de hilos requeridos para abrirla.
>
> *Por qué:* `getNumberWaiting()`: hilos esperando ahora en la barrera. `getParties()`: hilos necesarios para abrirla. [[05 - Barreras#5.3 CyclicBarrier|Ver 5.3 · CyclicBarrier]]

> [!question] P347 · Cuándo se abre la barrera
> ¿Qué condición exacta determina que se 'abra la barrera' en un objeto `CyclicBarrier` permitiendo a los hilos continuar su flujo de ejecución?
> - a. Que al menos un hilo invoque `countDown()` de forma consecutiva tantas veces como indique el parámetro `parties`.
> - b. Que el último de los hilos participantes requeridos invoque `await()` o `await(timeout, unit)`, provocando que el contador interno alcance el valor `0`.
> - c. Que transcurra un tiempo fijo predefinido por la JVM independiente del número de hilos que hayan invocado `await()`.
> - d. Que el hilo principal del programa invoque explícitamente el método de notificación `notifyAll()` sobre el monitor del objeto de la barrera.

> [!success]- Respuesta
>
> - b. ✅ Que el último de los hilos participantes requeridos invoque `await()` o `await(timeout, unit)`, provocando que el contador interno alcance el valor `0`.
>
> *Por qué:* Cuando el último participante llama a `await()` y el contador interno llega a 0. [[05 - Barreras#5.3 CyclicBarrier|Ver 5.3 · CyclicBarrier]]

> [!question] P348 · isBroken()
> ¿Qué información devuelve el método `isBroken()` y en qué escenarios evalúa a `true`?
> - a. Devuelve `true` cada vez que la barrera se abre con éxito y el contador se restablece a su valor inicial.
> - b. Devuelve `true` si uno o más hilos salieron de la barrera por interrupción o timeout, si la acción de la barrera falló por excepción, o si se invocó `reset()`.
> - c. Devuelve `true` si el número de hilos que llaman a `await()` sobrepasa la capacidad configurada en `getParties()`.
> - d. Devuelve `true` únicamente si todos los hilos participantes han sido terminados de forma definitiva por el sistema operativo.

> [!success]- Respuesta
>
> - b. ✅ Devuelve `true` si uno o más hilos salieron de la barrera por interrupción o timeout, si la acción de la barrera falló por excepción, o si se invocó `reset()`.
>
> *Por qué:* Es `true` si algún hilo salió por interrupción o *timeout*, si la `barrierAction` lanzó una excepción o si se hizo `reset()` con hilos esperando. [[05 - Barreras#5.3 CyclicBarrier|Ver 5.3 · CyclicBarrier]]

> [!question] P349 · Qué es CyclicBarrier
> ¿Cuál es la definición formal y el propósito primordial de la clase `CyclicBarrier` en el paquete `java.util.concurrent`?
> - a. Es una estructura de intercambio bidireccional punto a punto que transfiere referencias atómicas entre exactamente dos hilos concurrentes.
> - b. Es un contador decreciente no reutilizable diseñado para desbloquear hilos consumidores tras registrar la ocurrencia de eventos asíncronos arbitrarios.
> - c. Es una barrera de sincronización que coordina a un número fijo y predeterminado de hilos, obligándolos a esperarse mutuamente en un punto de encuentro común antes de permitirles continuar su ejecución.
> - d. Es un cerrojo exclusivo reentrante diseñado para regular el acceso secuencial de hilos a una sección crítica compartida mediante exclusión mutua pesimista.

> [!success]- Respuesta
>
> - c. ✅ Es una barrera de sincronización que coordina a un número fijo y predeterminado de hilos, obligándolos a esperarse mutuamente en un punto de encuentro común antes de permitirles continuar su ejecución.
>
> *Por qué:* Barrera para un número fijo de hilos que se esperan en un punto común antes de seguir. [[05 - Barreras#5.3 CyclicBarrier|Ver 5.3 · CyclicBarrier]]

> [!question] P350 · Uso de barrierAction
> ¿Cuál de las siguientes situaciones representa el uso canónico y recomendado para el parámetro `Runnable barrierAction` de `CyclicBarrier`?
> - a. Cerrar los descriptores de archivos del sistema operativo para forzar la sincronización en disco de la base de datos.
> - b. Consolidar, fusionar o auditar los resultados parciales calculados por los hilos en la fase recién concluida antes de que estos comiencen a procesar la siguiente etapa.
> - c. Comprobar el balanceo de carga del sistema operativo y reasignar las afinidades de CPU de los núcleos del procesador.
> - d. Instanciar e iniciar nuevos hilos trabajadores para duplicar dinámicamente la capacidad de cómputo en la fase venidera.

> [!success]- Respuesta
>
> - b. ✅ Consolidar, fusionar o auditar los resultados parciales calculados por los hilos en la fase recién concluida antes de que estos comiencen a procesar la siguiente etapa.
>
> *Por qué:* Combinar o revisar los resultados parciales de la fase antes de empezar la siguiente. [[05 - Barreras#5.3 CyclicBarrier|Ver 5.3 · CyclicBarrier]]

> [!question] P351 · Interrumpido en CyclicBarrier.await()
> Si un hilo bloqueado en CyclicBarrier.await() recibe una orden de interrupción o se encontraba marcado para interrupción previamente, el hilo reacciona saliendo de la barrera mediante la excepción `______`

> [!success]- Respuesta
>
> ✅ `InterruptedException`
>
> *Por qué:* El hilo interrumpido la recibe (y los demás `BrokenBarrierException`). [[05 - Barreras#5.3 CyclicBarrier|Ver 5.3 · CyclicBarrier]]

> [!question] P352 · Dónde se ejecuta barrierAction
> En el constructor sobrecargado `CyclicBarrier(int parties, Runnable barrierAction)`, ¿cuándo y en qué hilo se ejecuta exactamente la tarea representada por `barrierAction`?
> - a. Se ejecuta en el hilo que instanció originalmente el objeto `CyclicBarrier` en el método `main()` antes de iniciar los hilos trabajadores.
> - b. Se ejecuta concurrentemente y de forma distribuida en todos y cada uno de los hilos que componen los `parties`.
> - c. Se ejecuta de forma automática en el contexto del último hilo que llega a la barrera e invoca `await()`, justo antes de reactivar a todos los hilos suspendidos.
> - d. Se ejecuta de forma asíncrona en un nuevo hilo trabajador creado específicamente por el recolector de basura de la JVM.

> [!success]- Respuesta
>
> - c. ✅ Se ejecuta de forma automática en el contexto del último hilo que llega a la barrera e invoca `await()`, justo antes de reactivar a todos los hilos suspendidos.
>
> *Por qué:* La ejecuta el último hilo en llegar, antes de liberar a los demás. [[05 - Barreras#5.3 CyclicBarrier|Ver 5.3 · CyclicBarrier]]

> [!question] P353 · Fases de los amigos en el pub
> En el proyecto práctico de los tres amigos en el pub (`NUMBER_OF_FRIENDS = 3`), ¿cuántas fases distintas de sincronización se modelan mediante el mismo objeto `CyclicBarrier`?
> - a. Una única fase de inicio coordinado, ya que el consumo posterior de cervezas se realiza de forma totalmente asíncrona sin barreras.
> - b. Tres fases sucesivas: llegada conjunta al bar antes de pedir, finalización coordinada de la primera cerveza y finalización coordinada de la segunda cerveza.
> - c. Cuatro fases: salida de casa, entrada al bar, consumo de bebidas y llegada final individual a los respectivos hogares.
> - d. Dos fases independientes: una para la llegada al establecimiento y otra final para pagar la cuenta antes de marcharse.

> [!success]- Respuesta
>
> - b. ✅ Tres fases sucesivas: llegada conjunta al bar antes de pedir, finalización coordinada de la primera cerveza y finalización coordinada de la segunda cerveza.
>
> *Por qué:* La misma barrera se usa tres veces: llegada al bar, fin de la primera cerveza y fin de la segunda. [[05 - Barreras#5.3 CyclicBarrier|Ver 5.3 · CyclicBarrier]]

> [!question] P354 · Reiniciar la barrera
> Para reiniciar explícitamente el contador interno de una CyclicBarrier a su valor inicial cuando la barrera está en uso o rota, se utiliza el método `______`

> [!success]- Respuesta
>
> ✅ `reset()`
>
> *Por qué:* Devuelve la barrera a su estado inicial (los que esperaban reciben `BrokenBarrierException`). [[05 - Barreras#5.3 CyclicBarrier|Ver 5.3 · CyclicBarrier]]

> [!question] P355 · Número de hilos
> El número fijo de hilos que deben sincronizarse en una CyclicBarrier se conoce internamente con el término inglés `______` y no se puede modificar de forma dinámica tras instanciar la barrera.

> [!success]- Respuesta
>
> ✅ *parties*
>
> *Por qué:* Se fija en el constructor y no se puede cambiar después. [[05 - Barreras#5.3 CyclicBarrier|Ver 5.3 · CyclicBarrier]]

> [!question] P356 · await con tiempo en CyclicBarrier
> En la sobrecarga `await(long timeout, TimeUnit unit)` de `CyclicBarrier`, ¿qué ocurre si se le suministra un valor de `timeout` menor o igual que cero, o si el tiempo máximo de espera transcurre sin que hayan llegado todos los participantes?
> - a. Si el `timeout` es menor o igual a cero, lanza `IllegalArgumentException`; y si expira el tiempo, el hilo llamador es el único que finaliza, dejando la barrera intacta para los demás participantes.
> - b. Si el `timeout` es menor o igual a cero, se omite la comprobación; y si expira el tiempo, los hilos suspendidos se reactivan de forma ordinaria recibiendo un retorno de `-1`.
> - c. Si el `timeout` es menor o igual a cero, el hilo no espera; y si el tiempo límite transcurre sin la llegada de todos los hilos, se lanza `TimeoutException` y la barrera queda marcada como rota (*broken*).
> - d. Si el `timeout` es menor o igual a cero, espera indefinidamente; y si expira el tiempo, el método retorna `false` y reinicia el contador de la barrera sin afectar al resto de hilos.

> [!success]- Respuesta
>
> - c. ✅ Si el `timeout` es menor o igual a cero, el hilo no espera; y si el tiempo límite transcurre sin la llegada de todos los hilos, se lanza `TimeoutException` y la barrera queda marcada como rota (*broken*).
>
> *Por qué:* Con tiempo <= 0 no espera; si vence el plazo se lanza `TimeoutException` y la barrera queda rota. [[05 - Barreras#5.3 CyclicBarrier|Ver 5.3 · CyclicBarrier]]

> [!question] P357 · Único evento por hilo
> A diferencia de CountDownLatch, en el que un mismo hilo puede gestionar múltiples eventos, en CyclicBarrier cada hilo solo puede aportar un único evento al punto de sincronización ejecutando el método `______`

> [!success]- Respuesta
>
> ✅ `await()`
>
> *Por qué:* Cada hilo llega una vez por ciclo llamando a `await()`. [[05 - Barreras#5.3 CyclicBarrier|Ver 5.3 · CyclicBarrier]]

> [!question] P358 · Resto de hilos al romperse
> Cuando un hilo en espera en una CyclicBarrier es interrumpido o sufre un agotamiento de tiempo de espera, la barrera pasa a un estado interno de ruptura provocando que el resto de los hilos en espera se despierten lanzando la excepción `______`

> [!success]- Respuesta
>
> ✅ `BrokenBarrierException`
>
> *Por qué:* Los demás hilos que esperaban se despiertan con ella. [[05 - Barreras#5.3 CyclicBarrier|Ver 5.3 · CyclicBarrier]]

> [!question] P359 · Total de participantes
> Para averiguar en tiempo de ejecución el número total de hilos participantes requeridos para abrir una CyclicBarrier, se debe invocar el método informativo `______`

> [!success]- Respuesta
>
> ✅ `getParties()`
>
> *Por qué:* Número de hilos necesarios para abrir la barrera. [[05 - Barreras#5.3 CyclicBarrier|Ver 5.3 · CyclicBarrier]]

> [!question] P360 · Capturar ambas excepciones
> En aplicaciones que emplean `CyclicBarrier`, ¿por qué es un patrón fundamental capturar conjuntamente tanto `InterruptedException` como `BrokenBarrierException` en los bloques que invocan `await()`?
> - a. Porque la especificación de Java prohíbe capturar `BrokenBarrierException` de manera aislada sin incluir `InterruptedException` en el mismo bloque `catch`.
> - b. Porque la Máquina Virtual de Java lanza alternativamente una u otra excepción según si el sistema operativo subyacente es POSIX o Windows.
> - c. Porque un hilo puede ser quien sufra la interrupción directa (`InterruptedException`) o puede ser una víctima pasiva del fallo o timeout de otro compañero (`BrokenBarrierException`).
> - d. Porque ambas excepciones representan la finalización normal y exitosa del ciclo de sincronización de la barrera.

> [!success]- Respuesta
>
> - c. ✅ Porque un hilo puede ser quien sufra la interrupción directa (`InterruptedException`) o puede ser una víctima pasiva del fallo o timeout de otro compañero (`BrokenBarrierException`).
>
> *Por qué:* Un hilo puede ser el interrumpido (`InterruptedException`) o víctima de lo que le pasó a otro (`BrokenBarrierException`). [[05 - Barreras#5.3 CyclicBarrier|Ver 5.3 · CyclicBarrier]]

> [!question] P361 · parties negativo
> Respecto al constructor básico `CyclicBarrier(int parties)`, ¿qué ocurre si se proporciona un valor negativo para dicho parámetro y cómo se comporta el número de participantes durante el ciclo de vida del objeto?
> - a. Lanza una excepción `NullPointerException` si `parties` es negativo, pero permite registrar y desregistrar participantes en tiempo de ejecución mediante `register()` y `deregister()`.
> - b. Lanza una excepción `IllegalArgumentException` si `parties` es negativo o menor que 1, y dicho número queda fijado permanentemente sin posibilidad de ser incrementado o decrementado dinámicamente.
> - c. Instancia la barrera con un valor por defecto igual a `Runtime.getRuntime().availableProcessors()` y adapta el número de hilos según la carga del hilo llamador.
> - d. Asigna automáticamente el valor absoluto del entero proporcionado y permite alterar el cupo dinámicamente mediante el método `setParties(int)`.

> [!success]- Respuesta
>
> - b. ✅ Lanza una excepción `IllegalArgumentException` si `parties` es negativo o menor que 1, y dicho número queda fijado permanentemente sin posibilidad de ser incrementado o decrementado dinámicamente.
>
> *Por qué:* Lanza `IllegalArgumentException` si `parties` < 1; el número queda fijo para siempre (registrar o quitar participantes es cosa de `Phaser`). [[05 - Barreras#5.3 CyclicBarrier|Ver 5.3 · CyclicBarrier]]

> [!question] P362 · Tres momentos de uso
> ¿Cuáles son los tres momentos del ciclo de vida de un flujo de hilos donde `CyclicBarrier` puede aplicarse gracias a su versatilidad de diseño?
> - a. Sincronización inicial (arranque sincronizado), sincronizaciones intermedias (coordinación en fases de algoritmos paralelos) y sincronización final (espera conjunta a la finalización).
> - b. Exclusión mutua en la entrada, monitorización durante la ejecución de la sección crítica y liberación de cerrojo a la salida.
> - c. Compilación de código fuente, carga de clases en el ClassLoader y verificación de bytecode por la JVM.
> - d. Asignación de prioridades, ordenación de peticiones de E/S y planificación preventiva por quantums de CPU.

> [!success]- Respuesta
>
> - a. ✅ Sincronización inicial (arranque sincronizado), sincronizaciones intermedias (coordinación en fases de algoritmos paralelos) y sincronización final (espera conjunta a la finalización).
>
> *Por qué:* Arranque sincronizado, sincronizaciones intermedias entre fases y espera conjunta al final. [[05 - Barreras#5.3 CyclicBarrier|Ver 5.3 · CyclicBarrier]]

> [!question] P363 · CyclicBarrier vs latch por eventos
> En relación con el origen y la correspondencia de los eventos, ¿cuál es la diferencia conceptual determinante entre `CyclicBarrier` y `CountDownLatch`?
> - a. `CyclicBarrier` garantiza exclusión mutua pesimista sobre variables compartidas, mientras que `CountDownLatch` se limita a la visibilidad en memoria volátil.
> - b. En `CyclicBarrier` un único hilo puede desbloquear la barrera invocando `await()` repetidamente, mientras que en `CountDownLatch` cada hilo tiene estrictamente prohibido llamar más de una vez a `countDown()`.
> - c. `CyclicBarrier` está diseñada exclusivamente para dos hilos, mientras que `CountDownLatch` soporta un número ilimitado y variable de participantes concurrentes.
> - d. En `CyclicBarrier` se sincronizan hilos específicos en un punto de encuentro común y cada hilo solo puede aportar un único arribo por fase, mientras que en `CountDownLatch` un único hilo puede decrementar el contador múltiples veces.

> [!success]- Respuesta
>
> - d. ✅ En `CyclicBarrier` se sincronizan hilos específicos en un punto de encuentro común y cada hilo solo puede aportar un único arribo por fase, mientras que en `CountDownLatch` un único hilo puede decrementar el contador múltiples veces.
>
> *Por qué:* En `CyclicBarrier` cada hilo aporta una sola llegada por fase; en el latch un mismo hilo puede decrementar varias veces. [[05 - Barreras#5.3 CyclicBarrier|Ver 5.3 · CyclicBarrier]]

> [!question] P364 · Fase N+1 tras la fase N
> En el contexto de algoritmos paralelos que operan en etapas o fases repetitivas, ¿cómo se asegura que ningún hilo comience los cómputos de la fase `N + 1` antes de que todos hayan concluido la fase `N`?
> - a. Cada hilo invoca `barrier.await()` al culminar su porción de trabajo de la fase `N`; la barrera retiene a los hilos adelantados y los libera coordinadamente para iniciar juntos la fase `N + 1`.
> - b. Los hilos deben llamar a `Thread.sleep()` con una duración proporcional al número de la fase para intercalar sus ejecuciones de forma ordenada.
> - c. El hilo coordinador debe destruir y reconstruir el array de hilos trabajadores al final de cada iteración del bucle.
> - d. Cada hilo trabajador debe invocar recursivamente el método `join()` sobre todos los demás hilos de la fase anterior antes de continuar.

> [!success]- Respuesta
>
> - a. ✅ Cada hilo invoca `barrier.await()` al culminar su porción de trabajo de la fase `N`; la barrera retiene a los hilos adelantados y los libera coordinadamente para iniciar juntos la fase `N + 1`.
>
> *Por qué:* Cada hilo hace `barrier.await()` al acabar la fase N; la barrera retiene a los rápidos y libera a todos juntos. [[05 - Barreras#5.3 CyclicBarrier|Ver 5.3 · CyclicBarrier]]

> [!question] P365 · Reinicio automático
> ¿En qué momento y bajo qué condiciones exactas un objeto `CyclicBarrier` resetea automáticamente su contador interno a su valor inicial para ser reutilizado en una fase posterior?
> - a. Únicamente cuando el desarrollador invoca explícitamente el método `restart()` al inicio de cada iteración del bucle.
> - b. Cuando el recolector de basura comprueba que todos los hilos han superado la sección crítica y llama a `finalize()`.
> - c. En el instante en que el primer hilo del siguiente ciclo invoca `await()`, descartando las llegadas anteriores de forma perezosa (*lazy*).
> - d. Cuando todos los hilos participantes han llegado al punto de encuentro invocando `await()`, la barrera se abre y se reinicia automáticamente para el siguiente ciclo, siempre que no se encuentre en estado rota.

> [!success]- Respuesta
>
> - d. ✅ Cuando todos los hilos participantes han llegado al punto de encuentro invocando `await()`, la barrera se abre y se reinicia automáticamente para el siguiente ciclo, siempre que no se encuentre en estado rota.
>
> *Por qué:* Cuando llegan todos, la barrera se abre y se reinicia sola para el siguiente ciclo, siempre que no esté rota. [[05 - Barreras#5.3 CyclicBarrier|Ver 5.3 · CyclicBarrier]]

> [!question] P366 · await() con barrera rota
> Si un hilo intenta llamar al método await() sobre un objeto CyclicBarrier que ya se encuentra en el estado broken, el hilo no se suspenderá y lanzará directamente la excepción `______`

> [!success]- Respuesta
>
> ✅ `BrokenBarrierException`
>
> *Por qué:* No se suspende: falla en el acto. [[05 - Barreras#5.3 CyclicBarrier|Ver 5.3 · CyclicBarrier]]

> [!question] P367 · barrierAction lanza excepción
> ¿Qué consecuencia se produce en el sistema si el objeto `Runnable barrierAction` lanza una excepción no controlada (*runtime exception*) durante su ejecución?
> - a. La excepción es ignorada de forma silenciosa por la barrera para garantizar que los hilos suspendidos puedan reactivarse sin interrupción.
> - b. Todos los hilos suspendidos reciben una copia idéntica de la excepción original no controlada encapsulada dentro de una `ExecutionException`.
> - c. La barrera reintenta automáticamente la ejecución del `Runnable` hasta tres veces consecutivas antes de permitir el desbloqueo de los hilos.
> - d. La excepción se propaga directamente en el último hilo llamador, la barrera pasa inmediatamente al estado de rota (*broken*), y el resto de los hilos en espera son reactivados lanzando `BrokenBarrierException`.

> [!success]- Respuesta
>
> - d. ✅ La excepción se propaga directamente en el último hilo llamador, la barrera pasa inmediatamente al estado de rota (*broken*), y el resto de los hilos en espera son reactivados lanzando `BrokenBarrierException`.
>
> *Por qué:* La excepción se propaga en el último hilo, la barrera se rompe y los demás reciben `BrokenBarrierException`. [[05 - Barreras#5.3 CyclicBarrier|Ver 5.3 · CyclicBarrier]]

> [!question] P368 · reset() con hilos esperando
> En el instante en que un hilo invoca el método reset() sobre una CyclicBarrier, los hilos que permanecían en espera dentro de ella son reactivados inmediatamente lanzando la excepción `______`

> [!success]- Respuesta
>
> ✅ `BrokenBarrierException`
>
> *Por qué:* Los que estaban esperando se despiertan con ella. [[05 - Barreras#5.3 CyclicBarrier|Ver 5.3 · CyclicBarrier]]

> [!question] P369 · Efecto de reset()
> ¿Qué efecto operativo y sobre los hilos suspendidos produce una llamada al método explícito `reset()` en un objeto `CyclicBarrier`?
> - a. Restablece el contador a su valor inicial sin afectar a los hilos en espera, los cuales continúan bloqueados pacíficamente hasta la llegada de nuevos participantes.
> - b. Desbloquea normalmente a todos los hilos en espera haciéndoles retornar el valor `0` sin propagar ninguna excepción.
> - c. Detiene forzosamente la ejecución de la JVM para prevenir inconsistencias de estado en algoritmos iterativos paralelos.
> - d. Restablece el contador y la barrera a su estado inicial, pero reactiva inmediatamente a todos los hilos que estuvieran suspendidos en ella lanzando la excepción `BrokenBarrierException`.

> [!success]- Respuesta
>
> - d. ✅ Restablece el contador y la barrera a su estado inicial, pero reactiva inmediatamente a todos los hilos que estuvieran suspendidos en ella lanzando la excepción `BrokenBarrierException`.
>
> *Por qué:* Vuelve al estado inicial, pero los hilos que esperaban se despiertan con `BrokenBarrierException`. [[05 - Barreras#5.3 CyclicBarrier|Ver 5.3 · CyclicBarrier]]

> [!question] P370 · Excepción en barrierAction
> Cuando ocurre una excepción no gestionada dentro del parámetro Runnable de una CyclicBarrier, los hilos en espera en la barrera no reciben la excepción original del bloque, sino que reciben la excepción `______`

> [!success]- Respuesta
>
> ✅ `BrokenBarrierException`
>
> *Por qué:* Los demás no reciben la excepción original, sino `BrokenBarrierException`. [[05 - Barreras#5.3 CyclicBarrier|Ver 5.3 · CyclicBarrier]]

> [!question] P371 · await() con barrera rota
> ¿Cómo reacciona `CyclicBarrier` si un hilo intenta invocar `await()` o `await(timeout, unit)` cuando la barrera ya se encuentra previamente en el estado de rota (*broken*)?
> - a. El método captura internamente el error y retorna el valor numérico especial `-1` para advertir del estado anómalo.
> - b. El hilo restablece automáticamente la barrera a su estado original no roto y continúa su suspensión de manera ordinaria.
> - c. El hilo queda bloqueado indefinidamente a la espera de que otro hilo invoque `repair()` o reinicialice la instancia.
> - d. El hilo no se bloquea en ningún momento y se lanza directamente la excepción `BrokenBarrierException`.

> [!success]- Respuesta
>
> - d. ✅ El hilo no se bloquea en ningún momento y se lanza directamente la excepción `BrokenBarrierException`.
>
> *Por qué:* No se bloquea: lanza `BrokenBarrierException` directamente. [[05 - Barreras#5.3 CyclicBarrier|Ver 5.3 · CyclicBarrier]]

> [!question] P372 · ¿Está rota?
> Para verificar mediante código si una barrera de sincronización CyclicBarrier ha pasado al estado de ruptura debido a la interrupción o temporización de algún hilo, se debe invocar el método `______`

> [!success]- Respuesta
>
> ✅ `isBroken()`
>
> *Por qué:* Devuelve `true` si la barrera está rota. [[05 - Barreras#5.3 CyclicBarrier|Ver 5.3 · CyclicBarrier]]

> [!question] P373 · Interrupción en CyclicBarrier
> Si un hilo es interrumpido mientras se encuentra suspendido en el método `await()` de un `CyclicBarrier`, ¿cuál es la reacción precisa del hilo interrumpido y de los restantes hilos que permanecían en la barrera?
> - a. El hilo interrumpido ignora la interrupción hasta que todos los hilos alcancen la barrera, momento en el cual se propaga la señal de interrupción al sistema.
> - b. El hilo interrumpido se reactiva inmediatamente lanzando `InterruptedException`, la barrera pasa al estado de rota (*broken*), y todos los demás hilos en espera se reactivan lanzando `BrokenBarrierException`.
> - c. El hilo interrumpido lanza `InterruptedException`, pero la barrera decrementa temporalmente `parties` en uno para permitir avanzar a los demás participantes.
> - d. Todos los hilos sin excepción se reactivan inmediatamente lanzando `InterruptedException`, preservando la barrera en estado limpio para reintentar la fase.

> [!success]- Respuesta
>
> - b. ✅ El hilo interrumpido se reactiva inmediatamente lanzando `InterruptedException`, la barrera pasa al estado de rota (*broken*), y todos los demás hilos en espera se reactivan lanzando `BrokenBarrierException`.
>
> *Por qué:* El interrumpido lanza `InterruptedException`, la barrera se rompe y los demás reciben `BrokenBarrierException`. [[05 - Barreras#5.3 CyclicBarrier|Ver 5.3 · CyclicBarrier]]

> [!question] P374 · Valor de await()
> ¿Qué valor entero exacto retornan las llamadas a los métodos `await()` y `await(timeout, timeUnit)` en una instancia de `CyclicBarrier` al suspender y reactivar un hilo?
> - a. El número de hilos que permanecen todavía bloqueados en la barrera tras la reanudación del hilo llamador.
> - b. El índice de llegada del hilo a la barrera, donde el primer hilo en alcanzar el punto de encuentro recibe el valor `parties - 1` y el último hilo en llegar recibe el valor `0`.
> - c. El orden cronológico directo de llegada en base 1, donde el primer hilo en invocar `await()` recibe el valor `1` y el último recibe `parties`.
> - d. El número secuencial de fases completadas con éxito por la barrera desde su instanciación inicial hasta el momento del desbloqueo.

> [!success]- Respuesta
>
> - b. ✅ El índice de llegada del hilo a la barrera, donde el primer hilo en alcanzar el punto de encuentro recibe el valor `parties - 1` y el último hilo en llegar recibe el valor `0`.
>
> *Por qué:* Índice de llegada: el primero recibe `parties - 1` y el último `0`. [[05 - Barreras#5.3 CyclicBarrier|Ver 5.3 · CyclicBarrier]]

#### Cuestionario 5-4 · 5.4 Phaser

> [!question] P375 · Llegados a la fase
> El método informativo de la clase Phaser que devuelve el número de participantes que ya han notificado su llegada a la fase actual es `______`

> [!success]- Respuesta
>
> ✅ `getArrivedParties()`
>
> *Por qué:* Participantes que ya han llegado en la fase actual. [[05 - Barreras#5.4 Phaser|Ver 5.4 · Phaser]]

> [!question] P376 · arriveAndDeregister() del hilo creador
> En el ejemplo donde se utiliza Phaser como barrera inicial para coordinar el comienzo simultáneo de varias tareas (runTasks), ¿por qué el hilo invocador realiza un arriveAndDeregister() al finalizar el bucle de creación de hilos?
> - a. Para forzar la terminación del Phaser e impedir que se agreguen más tareas posteriormente.
> - b. Porque es obligatorio que el hilo que instancia el Phaser sea el primero en destruirlo.
> - c. Para pausar la ejecución de las tareas hasta que el hilo principal vuelva a llamar a register().
> - d. Para liberar su propio registro en la barrera, permitiendo que las tareas lanzadas se sincronicen entre sí sin esperar más al hilo principal.

> [!success]- Respuesta
>
> - d. ✅ Para liberar su propio registro en la barrera, permitiendo que las tareas lanzadas se sincronicen entre sí sin esperar más al hilo principal.
>
> *Por qué:* El hilo principal se había registrado para que nadie empezara antes de tiempo; al desregistrarse deja que las tareas se sincronicen entre sí sin esperarle. [[05 - Barreras#5.4 Phaser|Ver 5.4 · Phaser]]

> [!question] P377 · Número de fase
> El método informativo que devuelve el número de la fase actual en la que se encuentra el Phaser, comenzando desde 0, se llama `______`

> [!success]- Respuesta
>
> ✅ `getPhase()`
>
> *Por qué:* Fase actual, empezando en 0 (negativo si el `Phaser` ha terminado). [[05 - Barreras#5.4 Phaser|Ver 5.4 · Phaser]]

> [!question] P378 · arrive() en vez de arriveAndDeregister()
> ¿Qué consecuencia negativa se produce si un hilo finaliza su trabajo en la sincronización y ejecuta arrive() en lugar de arriveAndDeregister()?
> - a. No se decrementa registered parties, lo que hará que en las siguientes fases el Phaser quede esperando a un hilo que ya no participará, bloqueando a los demás.
> - b. El Phaser lanzará inmediatamente una excepción de tipo IllegalStateException en el siguiente cambio de fase.
> - c. El método arrive() fallará y retornará un número negativo para advertir del error al hilo.
> - d. Se fuerza la terminación inmediata del Phaser impidiendo que los hilos activos continúen.

> [!success]- Respuesta
>
> - a. ✅ No se decrementa registered parties, lo que hará que en las siguientes fases el Phaser quede esperando a un hilo que ya no participará, bloqueando a los demás.
>
> *Por qué:* El hilo sigue contando como registrado y en las siguientes fases el `Phaser` le esperará para siempre. [[05 - Barreras#5.4 Phaser|Ver 5.4 · Phaser]]

> [!question] P379 · Llegar sin esperar
> El método de la clase Phaser que se utiliza para notificar que un hilo ha concluido la fase actual pero sin quedar bloqueado a la espera del resto de hilos es `______`

> [!success]- Respuesta
>
> ✅ `arrive()`
>
> *Por qué:* Notifica la llegada y sigue sin bloquearse. [[05 - Barreras#5.4 Phaser|Ver 5.4 · Phaser]]

> [!question] P380 · Indicador de cierre
> El indicador booleano interno de la clase Phaser que señala si la sincronización se ha cerrado de manera definitiva se denomina `______`

> [!success]- Respuesta
>
> ✅ `terminated`
>
> *Por qué:* El `Phaser` termina cuando `terminated` pasa a `true` (se consulta con `isTerminated()`). [[05 - Barreras#5.4 Phaser|Ver 5.4 · Phaser]]

> [!question] P381 · forceTermination()
> ¿Qué efecto inmediato produce invocar el método forceTermination() sobre un objeto Phaser?
> - a. Espera a que termine la fase actual antes de cambiar el valor de terminated a true.
> - b. Lanza la excepción InterruptedException en todos los hilos suspendidos en el Phaser.
> - c. Establece el valor true en terminated independientemente de las partes registradas o de la lógica de onAdvance(), y reactiva a los hilos en espera.
> - d. Elimina a los hilos registrados pero mantiene el conteo de fase en su número actual.

> [!success]- Respuesta
>
> - c. ✅ Establece el valor true en terminated independientemente de las partes registradas o de la lógica de onAdvance(), y reactiva a los hilos en espera.
>
> *Por qué:* Pone `terminated` a `true` pase lo que pase y despierta a los hilos que esperaban. [[05 - Barreras#5.4 Phaser|Ver 5.4 · Phaser]]

> [!question] P382 · awaitAdvance() de otra fase
> ¿Qué ocurre si un hilo ejecuta awaitAdvance(phase) pasando como parámetro un número de fase que no corresponde a la fase actual del Phaser (por ejemplo, una fase ya concluida)?
> - a. El método no bloquea al hilo ejecutor y retorna inmediatamente.
> - b. Se lanza una excepción de tipo IllegalArgumentException por desincronización de fase.
> - c. El Phaser fuerza un retroceso de fase para sincronizar al hilo retrasado.
> - d. El hilo se bloquea indefinidamente esperando a que el contador de fase vuelva a coincidir.

> [!success]- Respuesta
>
> - a. ✅ El método no bloquea al hilo ejecutor y retorna inmediatamente.
>
> *Por qué:* Si la fase pasada no es la actual, retorna enseguida sin bloquear. [[05 - Barreras#5.4 Phaser|Ver 5.4 · Phaser]]

> [!question] P383 · Añadir un participante
> A diferencia de la clase CyclicBarrier, la clase Phaser permite que el número de hilos participantes registrados varíe dinámicamente llamando al método `______` para añadir un único participante nuevo a la fase actual.

> [!success]- Respuesta
>
> ✅ `register()`
>
> *Por qué:* Añade un participante a la fase actual. [[05 - Barreras#5.4 Phaser|Ver 5.4 · Phaser]]

> [!question] P384 · arriveAndDeregister()
> ¿Qué modificaciones realiza el método arriveAndDeregister() sobre el estado del Phaser?
> - a. Decrementa el valor de unarrived en la fase actual y decrementa registered parties para las fases subsiguientes.
> - b. Aumenta el número de fase actual y resetea unarrived al valor de las tareas restantes.
> - c. Decrementa únicamente unarrived sin alterar el valor de registered parties.
> - d. Marca el Phaser directamente como terminado (terminated = true) e interrumpe a todos los hilos.

> [!success]- Respuesta
>
> - a. ✅ Decrementa el valor de unarrived en la fase actual y decrementa registered parties para las fases subsiguientes.
>
> *Por qué:* Resta 1 a `unarrived` en la fase actual y 1 a `registered parties` para las siguientes. [[05 - Barreras#5.4 Phaser|Ver 5.4 · Phaser]]

> [!question] P385 · await advance tras terminar
> Cuando un objeto Phaser ha entrado en estado de terminación (terminated == true), ¿qué tipo de valor retornan los métodos asociados a operaciones de await advance?
> - a. Lanzan siempre una excepción de tipo IllegalStateException.
> - b. El valor 0 correspondiente a la fase inicial.
> - c. El valor entero más alto posible (Integer.MAX_VALUE).
> - d. Un valor entero negativo.

> [!success]- Respuesta
>
> - d. ✅ Un valor entero negativo.
>
> *Por qué:* Devuelven un número negativo. [[05 - Barreras#5.4 Phaser|Ver 5.4 · Phaser]]

> [!question] P386 · arrive() vs awaitAdvance()
> ¿Cuál es la diferencia fundamental entre ejecutar la operación arrive() y la operación awaitAdvance(phase) en un Phaser?
> - a. arrive() desregistra al hilo para las siguientes fases, mientras que awaitAdvance(phase) incrementa el número de partes registradas.
> - b. arrive() informa que el hilo ha completado la fase decrementando unarrived sin bloquearlo, mientras que awaitAdvance(phase) suspende el hilo hasta que se complete la fase especificada.
> - c. Ambos métodos realizan exactamente la misma acción indivisible equivalente al await() de CyclicBarrier.
> - d. arrive() bloquea al hilo hasta que todos lleguen, mientras que awaitAdvance(phase) solo actualiza el valor de phase.

> [!success]- Respuesta
>
> - b. ✅ arrive() informa que el hilo ha completado la fase decrementando unarrived sin bloquearlo, mientras que awaitAdvance(phase) suspende el hilo hasta que se complete la fase especificada.
>
> *Por qué:* `arrive()` notifica la llegada sin bloquear; `awaitAdvance(phase)` espera hasta que esa fase se complete. [[05 - Barreras#5.4 Phaser|Ver 5.4 · Phaser]]

> [!question] P387 · Hilo de onAdvance()
> ¿En qué hilo se ejecuta el método onAdvance(phase, registeredParties) de un Phaser?
> - a. En el hilo cuya operación arrive hace que el valor de unarrived pase a ser 0.
> - b. En el hilo principal (main) que creó originalmente la instancia del Phaser.
> - c. En un hilo del sistema dedicado exclusivamente al mantenimiento de la JVM.
> - d. En el primer hilo que ejecutó el método register() en la fase actual.

> [!success]- Respuesta
>
> - a. ✅ En el hilo cuya operación arrive hace que el valor de unarrived pase a ser 0.
>
> *Por qué:* Lo ejecuta el hilo cuya llegada deja `unarrived` a 0. [[05 - Barreras#5.4 Phaser|Ver 5.4 · Phaser]]

> [!question] P388 · Registrar varios
> Para registrar múltiples participantes nuevos a la vez en la fase actual de un objeto Phaser, se debe utilizar el método `______`

> [!success]- Respuesta
>
> ✅ `bulkRegister(parties)`
>
> *Por qué:* Añade varios participantes de golpe. [[05 - Barreras#5.4 Phaser|Ver 5.4 · Phaser]]

> [!question] P389 · Faltan por llegar
> El método informativo de la clase Phaser que calcula y devuelve cuántos hilos faltan aún por notificar el fin de la etapa actual se denomina `______`

> [!success]- Respuesta
>
> ✅ `getUnarrivedParties()`
>
> *Por qué:* Participantes que aún no han llegado en esta fase. [[05 - Barreras#5.4 Phaser|Ver 5.4 · Phaser]]

> [!question] P390 · Registrados en la fase
> El método informativo que retorna el número total de participantes inscritos para formar parte de la fase actual en curso es `______`

> [!success]- Respuesta
>
> ✅ `getRegisteredParties()`
>
> *Por qué:* Total de participantes registrados. [[05 - Barreras#5.4 Phaser|Ver 5.4 · Phaser]]

> [!question] P391 · Terminar el Phaser
> Para forzar la finalización inmediata del ciclo de vida de un Phaser, independientemente de la cantidad de hilos registrados, se invoca el método `______`

> [!success]- Respuesta
>
> ✅ `forceTermination()`
>
> *Por qué:* Lo termina sin importar los registrados. [[05 - Barreras#5.4 Phaser|Ver 5.4 · Phaser]]

> [!question] P392 · Interrupción en Phaser
> A diferencia de CyclicBarrier, ¿qué ocurre con el estado interno del Phaser si se produce una excepción por InterruptedException o TimeoutException al usar un método de espera que soporta interrupción?
> - a. No produce ningún cambio de estado en el Phaser ni marca la barrera como rota.
> - b. Se invoca automáticamente el método forceTermination() en el Phaser.
> - c. El valor de registered parties se decrementa en una unidad de forma automática.
> - d. El Phaser queda permanentemente roto (broken) y ningún hilo puede volver a usarlo.

> [!success]- Respuesta
>
> - a. ✅ No produce ningún cambio de estado en el Phaser ni marca la barrera como rota.
>
> *Por qué:* A diferencia de `CyclicBarrier`, el `Phaser` no se rompe: su estado no cambia. [[05 - Barreras#5.4 Phaser|Ver 5.4 · Phaser]]

> [!question] P393 · Interrumpir arriveAndAwaitAdvance()
> ¿Cómo responden los métodos arriveAndAwaitAdvance() y awaitAdvance() si el hilo que los ejecuta es interrumpido durante la espera?
> - a. Desregistran automáticamente al hilo del Phaser y finalizan la ejecución del programa.
> - b. Fuerzan al Phaser a cambiar de fase de inmediato omitiendo a los hilos faltantes.
> - c. No se ven afectados por la interrupción y el hilo continúa esperando a que el resto de participantes concluya la fase.
> - d. Lanzan inmediatamente la excepción InterruptedException y rompen el Phaser.

> [!success]- Respuesta
>
> - c. ✅ No se ven afectados por la interrupción y el hilo continúa esperando a que el resto de participantes concluya la fase.
>
> *Por qué:* Esos métodos no son interrumpibles: siguen esperando (para interrumpir se usa `awaitAdvanceInterruptibly()`). [[05 - Barreras#5.4 Phaser|Ver 5.4 · Phaser]]

> [!question] P394 · Pendientes de llegar
> El contador interno de un Phaser que representa la cantidad de hilos registrados que aún no han notificado la llegada a la fase actual se denomina `______`

> [!success]- Respuesta
>
> ✅ *unarrived*
>
> *Por qué:* Contador de participantes que aún no han llegado a la fase actual. [[05 - Barreras#5.4 Phaser|Ver 5.4 · Phaser]]

> [!question] P395 · register() durante onAdvance()
> Si un hilo intenta registrarse invocando register() justo en el momento en que se está ejecutando el método onAdvance() del Phaser, ¿cómo se gestiona dicha operación?
> - a. El hilo es registrado pero su ejecución se suspende hasta que el Phaser complete todo su ciclo de vida.
> - b. Se registra inmediatamente incrementando el recuento de la fase actual que está terminando.
> - c. El registro del nuevo hilo esperará a que el método onAdvance() concluya su ejecución, registrándolo como participante de la nueva fase.
> - d. La llamada al método register() falla inmediatamente arrojando una excepción de concurrencia.

> [!success]- Respuesta
>
> - c. ✅ El registro del nuevo hilo esperará a que el método onAdvance() concluya su ejecución, registrándolo como participante de la nueva fase.
>
> *Por qué:* El registro espera a que acabe `onAdvance()` y el hilo entra como participante de la fase nueva. [[05 - Barreras#5.4 Phaser|Ver 5.4 · Phaser]]

> [!question] P396 · onAdvance() por defecto
> ¿Cuál es la implementación por defecto del método protected boolean onAdvance(int phase, int registeredParties) en la clase Phaser?
> - a. Retorna true si el número de participantes registrados para la nueva fase (registeredParties) es 0.
> - b. Lanza una excepción UnsupportedOperationException si no es sobrescrito por una subclase.
> - c. Retorna true inmediatamente al finalizar la fase 0.
> - d. Retorna siempre false de manera indefinida para permitir ciclos infinitos.

> [!success]- Respuesta
>
> - a. ✅ Retorna true si el número de participantes registrados para la nueva fase (registeredParties) es 0.
>
> *Por qué:* Devuelve `true` (terminar) cuando `registeredParties` es 0. [[05 - Barreras#5.4 Phaser|Ver 5.4 · Phaser]]

> [!question] P397 · Llegar y esperar
> En el patrón de uso habitual de Phaser, la combinación atómica de notificar la llegada a la fase actual y suspender la ejecución hasta que todos los hilos hayan concluido se efectúa mediante el método `______`

> [!success]- Respuesta
>
> ✅ `arriveAndAwaitAdvance()`
>
> *Por qué:* Equivale al `await()` de `CyclicBarrier`. [[05 - Barreras#5.4 Phaser|Ver 5.4 · Phaser]]

> [!question] P398 · ¿Ha terminado?
> Si se desea verificar si un Phaser ha finalizado de forma definitiva su ciclo de vida y no sincronizará más etapas, se debe llamar al método `______`

> [!success]- Respuesta
>
> ✅ `isTerminated()`
>
> *Por qué:* Devuelve `true` si el `Phaser` ha terminado. [[05 - Barreras#5.4 Phaser|Ver 5.4 · Phaser]]

> [!question] P399 · Ventajas de Phaser
> ¿Cuáles de las siguientes son dos ventajas clave de diseño que ofrece Phaser en comparación con CyclicBarrier?
> - a. Obliga a fijar el número definitivo de hilos desde el constructor e impide la desregistración de participantes.
> - b. Admite un número variable de participantes registrados dinámicamente y permite separar las operaciones de llegada (arrive) y de espera (await advance).
> - c. Rompe automáticamente la barrera para todos los hilos ante la mínima interrupción de un participante.
> - d. Garantiza un consumo de memoria nulo y procesa las transiciones en tiempo constante garantizado por el sistema operativo.

> [!success]- Respuesta
>
> - b. ✅ Admite un número variable de participantes registrados dinámicamente y permite separar las operaciones de llegada (arrive) y de espera (await advance).
>
> *Por qué:* Participantes dinámicos (`register`/`arriveAndDeregister`) y separar llegada (`arrive`) de espera (`awaitAdvance`). [[05 - Barreras#5.4 Phaser|Ver 5.4 · Phaser]]

> [!question] P400 · register() con el Phaser terminado
> ¿Qué efecto produce la invocación de los métodos register() o bulkRegister(parties) si el Phaser ya ha entrado en estado de terminación (terminated == true)?
> - a. Lanzan la excepción IllegalStateException indicando que el Phaser está cerrado.
> - b. No tienen ningún efecto sobre los hilos ni sobre el Phaser, y devuelven un número de fase negativo.
> - c. Reactivan el Phaser, cambiando el estado de terminated a false y reiniciando la fase en 0.
> - d. El hilo llamador queda bloqueado en espera de que el Phaser sea reiniciado.

> [!success]- Respuesta
>
> - b. ✅ No tienen ningún efecto sobre los hilos ni sobre el Phaser, y devuelven un número de fase negativo.
>
> *Por qué:* No hacen nada y devuelven un número de fase negativo. No lanzan excepción ni reactivan el `Phaser`. [[05 - Barreras#5.4 Phaser|Ver 5.4 · Phaser]]

> [!question] P401 · Estado inicial de Phaser()
> ¿Cuáles son los datos internos que mantiene un objeto Phaser para su funcionamiento y qué valores iniciales adoptan al usar el constructor sin parámetros Phaser()?
> - a. phase (1), registered parties (1), unarrived (1), terminated (false)
> - b. phase (0), registered parties (-1), unarrived (0), terminated (true)
> - c. phase (0), registered parties (0), unarrived (0), terminated (false)
> - d. phase (1), registered parties (0), unarrived (1), terminated (true)

> [!success]- Respuesta
>
> - c. ✅ phase (0), registered parties (0), unarrived (0), terminated (false)
>
> *Por qué:* Fase 0, 0 registrados, 0 sin llegar y `terminated` a `false`. [[05 - Barreras#5.4 Phaser|Ver 5.4 · Phaser]]

> [!question] P402 · Llegar y darse de baja
> Para señalar la conclusión de la fase actual y simultáneamente reducir el contador de participantes registrados para las fases posteriores, un hilo debe ejecutar el método `______`

> [!success]- Respuesta
>
> ✅ `arriveAndDeregister()`
>
> *Por qué:* Notifica la llegada y resta un participante para las fases siguientes. [[05 - Barreras#5.4 Phaser|Ver 5.4 · Phaser]]

> [!question] P403 · Método al acabar cada fase
> El método protegido de Phaser que se ejecuta automáticamente cuando finaliza una fase para evaluar si la barrera debe quedar marcada como terminada es `______`

> [!success]- Respuesta
>
> ✅ `onAdvance()`
>
> *Por qué:* `onAdvance(int phase, int registeredParties)` decide si el `Phaser` termina (`true`) o sigue (`false`). [[05 - Barreras#5.4 Phaser|Ver 5.4 · Phaser]]

> [!question] P404 · onAdvance() devuelve true
> La implementación por defecto del método protegido onAdvance(int phase, int registeredParties) devuelve el valor booleano true únicamente cuando el número de participantes registrados es igual a `______`

> [!success]- Respuesta
>
> ✅ **0 (cero)**
>
> *Por qué:* Por defecto termina cuando no quedan participantes registrados. [[05 - Barreras#5.4 Phaser|Ver 5.4 · Phaser]]

> [!question] P405 · Excepción en onAdvance()
> ¿Qué ocurre con la barrera de sincronización si el método onAdvance() lanza una excepción durante su ejecución al cambiar de fase?
> - a. La excepción se ignora silenciosamente y el Phaser avanza a la siguiente fase de todos modos.
> - b. La excepción es propagada al hilo que propició su ejecución al concluir la fase y el Phaser no avanza a la siguiente fase.
> - c. Se reintenta la ejecución de onAdvance() indefinidamente hasta que no se produzca ningún fallo.
> - d. El Phaser se fuerza a un estado de terminación (terminated = true) e interrumpe a todos los hilos en espera.

> [!success]- Respuesta
>
> - b. ✅ La excepción es propagada al hilo que propició su ejecución al concluir la fase y el Phaser no avanza a la siguiente fase.
>
> *Por qué:* La excepción se propaga al hilo que completó la fase y el `Phaser` no avanza. [[05 - Barreras#5.4 Phaser|Ver 5.4 · Phaser]]

> [!question] P406 · Inicio de fase con N registrados
> Si un Phaser tiene N participantes registrados al inicio de una fase, ¿qué valores devolverán las llamadas a getArrivedParties() y getUnarrivedParties() justo antes de que ningún hilo informe su llegada?
> - a. getArrivedParties() devuelve 0 y getUnarrivedParties() devuelve 0.
> - b. getArrivedParties() devuelve 0 y getUnarrivedParties() devuelve $N$.
> - c. Ambos métodos devuelven el número de la fase actual.
> - d. getArrivedParties() devuelve $N$ y getUnarrivedParties() devuelve 0.

> [!success]- Respuesta
>
> - b. ✅ getArrivedParties() devuelve 0 y getUnarrivedParties() devuelve $N$.
>
> *Por qué:* Nadie ha llegado: llegados 0 y sin llegar N. [[05 - Barreras#5.4 Phaser|Ver 5.4 · Phaser]]

#### Cuestionario 5-5 · 5.5 Exchanger

> [!question] P407 · Restricción de Exchanger
> Con respecto a la capacidad de participación de hilos, ¿cuál es la restricción estructural insalvable de la clase Exchanger?
> - a. Está diseñada exclusivamente para sincronizar e intercambiar datos entre exactamente dos hilos.
> - b. Permite sincronizar un número variable de hilos siempre que se registre previamente el número en el constructor.
> - c. Sincroniza grupos pares de hilos de forma dinámica emparejándolos en orden de llegada.
> - d. Admite múltiples hilos siempre que compartan la misma estructura de datos subyacente.

> [!success]- Respuesta
>
> - a. ✅ Está diseñada exclusivamente para sincronizar e intercambiar datos entre exactamente dos hilos.
>
> *Por qué:* Funciona exactamente con dos hilos. [[05 - Barreras#5.5 Exchanger|Ver 5.5 · Exchanger]]

> [!question] P408 · Primer hilo en exchange()
> Cuando el primer hilo ejecuta el método exchange(T_object) en un Exchanger, ¿qué le sucede si el segundo hilo aún no ha alcanzado dicho punto?
> - a. Lanza de manera automática e inmediata la excepción TimeoutException.
> - b. Retorna un valor null para indicar que la contraparte no estaba disponible.
> - c. Crea un buffer intermedio con su objeto $T$ y continúa la ejecución sin bloquearse.
> - d. El hilo es suspendido inmediatamente a la espera de que el otro hilo ejecute el mismo método.

> [!success]- Respuesta
>
> - d. ✅ El hilo es suspendido inmediatamente a la espera de que el otro hilo ejecute el mismo método.
>
> *Por qué:* Se suspende hasta que el otro hilo llame también a `exchange()`. [[05 - Barreras#5.5 Exchanger|Ver 5.5 · Exchanger]]

> [!question] P409 · Segundo hilo en exchange()
> Al momento en que el segundo hilo llama a exchange(T_object) existiendo ya un hilo suspendido en la barrera, ¿cuál es el comportamiento en la ejecución de este segundo hilo?
> - a. Ambos hilos permanecen retenidos hasta que un tercer hilo coordinador confirme el intercambio.
> - b. Pasa a estado suspendido para dar prioridad al hilo que llegó primero.
> - c. Debe invocar a un método auxiliar de confirmación para liberar la barrera.
> - d. Realiza el intercambio de datos y continúa su ejecución sin llegar a bloquearse.

> [!success]- Respuesta
>
> - d. ✅ Realiza el intercambio de datos y continúa su ejecución sin llegar a bloquearse.
>
> *Por qué:* El intercambio se hace en ese momento y el segundo hilo sigue sin bloquearse (y despierta al primero). [[05 - Barreras#5.5 Exchanger|Ver 5.5 · Exchanger]]

> [!question] P410 · Resultado de exchange()
> Tras completar con éxito la llamada a exchange(T_object), ¿qué obtiene cada hilo como resultado de la invocación?
> - a. Un valor booleano indicando el éxito del bloqueo.
> - b. El objeto de tipo $T$ que aportó el otro hilo al punto de sincronización.
> - c. Su propio objeto original como confirmación de haber sido procesado.
> - d. Un número entero que representa el identificador de la fase completada.

> [!success]- Respuesta
>
> - b. ✅ El objeto de tipo $T$ que aportó el otro hilo al punto de sincronización.
>
> *Por qué:* Cada hilo recibe el objeto que aportó el otro. [[05 - Barreras#5.5 Exchanger|Ver 5.5 · Exchanger]]

> [!question] P411 · exchange() con tiempo <= 0
> En el método sobrecargado exchange(T_object, timeout, timeUnit), ¿qué sucede si se proporciona un parámetro de tiempo menor o igual a 0?
> - a. El tiempo de espera se convierte en indefinido.
> - b. Se lanza una excepción IllegalArgumentException automáticamente al invocar el método.
> - c. El hilo no esperará al otro hilo en la barrera si este no ha llegado.
> - d. Se realiza el intercambio utilizando un objeto predeterminado instanciado por la JVM.

> [!success]- Respuesta
>
> - c. ✅ El hilo no esperará al otro hilo en la barrera si este no ha llegado.
>
> *Por qué:* No espera: si el otro no está, lanza `TimeoutException` enseguida. [[05 - Barreras#5.5 Exchanger|Ver 5.5 · Exchanger]]

> [!question] P412 · exchange() con tiempo agotado
> Si un hilo suspendido en exchange(T_object, timeout, timeUnit) sobrepasa la duración estipulada sin que llegue la contraparte, ¿qué evento ocurre?
> - a. El método devuelve null y el hilo continúa normalmente su ejecución.
> - b. El hilo reintenta automáticamente la llamada reiniciando el contador de tiempo.
> - c. Se reactiva automáticamente el hilo y se lanza una TimeoutException.
> - d. Se marca la estructura Exchanger como no reutilizable.

> [!success]- Respuesta
>
> - c. ✅ Se reactiva automáticamente el hilo y se lanza una TimeoutException.
>
> *Por qué:* El hilo se reactiva lanzando `TimeoutException`. [[05 - Barreras#5.5 Exchanger|Ver 5.5 · Exchanger]]

> [!question] P413 · Interrupción en exchange()
> ¿Cuál es el comportamiento de exchange(T_object) cuando el hilo que aguarda en la barrera es interrumpido por otro hilo mediante la señal interrupt()?
> - a. El hilo ignora la señal hasta que el segundo participante realiza la llamada.
> - b. Se realiza un intercambio forzado entregando un objeto incompleto.
> - c. Se reactiva inmediatamente el hilo y se lanza la excepción InterruptedException.
> - d. Se detiene el hilo de la contraparte si este estuviera en ejecución.

> [!success]- Respuesta
>
> - c. ✅ Se reactiva inmediatamente el hilo y se lanza la excepción InterruptedException.
>
> *Por qué:* Se reactiva y lanza `InterruptedException`. [[05 - Barreras#5.5 Exchanger|Ver 5.5 · Exchanger]]

> [!question] P414 · exchange() ya interrumpido
> Si un hilo ya posee marcada la bandera de interrupción antes de llamar al método exchange(T_object), ¿cuál es el resultado de la invocación?
> - a. Ejecuta el intercambio con normalidad ignorando la marca previa.
> - b. Retorna el propio objeto entregado en lugar de lanzar la excepción.
> - c. Limpia la bandera de interrupción, realiza el intercambio y luego interrumpe al segundo hilo.
> - d. Lanza de forma inmediata InterruptedException reactivando el hilo sin llegar a esperar.

> [!success]- Respuesta
>
> - d. ✅ Lanza de forma inmediata InterruptedException reactivando el hilo sin llegar a esperar.
>
> *Por qué:* Lanza `InterruptedException` en el acto, sin llegar a esperar. [[05 - Barreras#5.5 Exchanger|Ver 5.5 · Exchanger]]

> [!question] P415 · Uso de Exchanger
> ¿En cuál de los siguientes patrones arquitectónicos es especialmente adecuado el uso de Exchanger?
> - a. En sistemas de procesamiento masivo con múltiples productores volcando datos a un pool de trabajadores.
> - b. En una variante simplificada del problema Productor-Consumidor restringida a un único productor y un único consumidor.
> - c. En la sincronización por etapas cíclicas para tareas divididas en múltiples subfases concurrentes.
> - d. En la emisión de eventos de broadcast desde un hilo emisor hacia múltiples hilos oyentes.

> [!success]- Respuesta
>
> - b. ✅ En una variante simplificada del problema Productor-Consumidor restringida a un único productor y un único consumidor.
>
> *Por qué:* Un productor-consumidor con un único productor y un único consumidor que se intercambian buffers. [[05 - Barreras#5.5 Exchanger|Ver 5.5 · Exchanger]]

> [!question] P416 · Exchanger con 3+2 hilos
> ¿Por qué Exchanger resulta inviable para implementar un esquema Productor-Consumidor con 3 productores y 2 consumidores?
> - a. Porque fuerza a que los productores y consumidores se ejecuten a la misma velocidad en nanosegundos.
> - b. Porque no admite el uso de colecciones como tipo de dato genérico T.
> - c. Porque requiere que todos los hilos pertenezcan al mismo ThreadGroup.
> - d. Porque Exchanger limita la sincronización e intercambio a exactamente dos hilos por punto de cruce.

> [!success]- Respuesta
>
> - d. ✅ Porque Exchanger limita la sincronización e intercambio a exactamente dos hilos por punto de cruce.
>
> *Por qué:* Solo empareja exactamente dos hilos por intercambio. [[05 - Barreras#5.5 Exchanger|Ver 5.5 · Exchanger]]

> [!question] P417 · Qué se intercambia
> A nivel de implementación y gestión de memoria en la JVM, ¿qué ocurre físicamente durante la operación exitosa de exchange(T_object)?
> - a. Se intercambian las direcciones de memoria (referencias) de los objetos de tipo T proporcionados por cada hilo.
> - b. Se realiza una copia profunda (deep copy) de todos los datos de cada objeto.
> - c. Se vuelcan los objetos a un archivo temporal gestionado por el sistema operativo.
> - d. Se fusionan los campos de ambos objetos en una nueva instancia compartida.

> [!success]- Respuesta
>
> - a. ✅ Se intercambian las direcciones de memoria (referencias) de los objetos de tipo T proporcionados por cada hilo.
>
> *Por qué:* Se intercambian referencias, no copias: cada hilo pasa a apuntar al objeto del otro. [[05 - Barreras#5.5 Exchanger|Ver 5.5 · Exchanger]]

> [!question] P418 · Ventaja de Exchanger
> ¿Cuál es una ventaja clave de Exchanger frente a otros mecanismos unidireccionales de transferencia de datos?
> - a. La bidireccionalidad del intercambio, permitiendo que ambos hilos aporten y reciban información simultáneamente.
> - b. La posibilidad de acumular múltiples intercambios diferidos en una cola interna.
> - c. El reinicio automático de los datos perdidos si un hilo falla durante la ejecución.
> - d. La eliminación total de bloques de código try-catch para gestionar interrupciones.

> [!success]- Respuesta
>
> - a. ✅ La bidireccionalidad del intercambio, permitiendo que ambos hilos aporten y reciban información simultáneamente.
>
> *Por qué:* Es bidireccional: los dos hilos envían y reciben a la vez. [[05 - Barreras#5.5 Exchanger|Ver 5.5 · Exchanger]]

> [!question] P419 · Intercambios por llamada
> ¿Qué restricción existe sobre la cantidad de intercambios que se realizan en una sola invocación al método exchange?
> - a. Permite enviar un lote masivo de objetos a cambio de un único objeto de respuesta.
> - b. Intercambia automáticamente todos los objetos creados por el hilo desde su última llamada.
> - c. Mantiene el intercambio activo durante un rango de tiempo sin importar cuántas veces se invoque.
> - d. En cada punto de sincronización solo se produce un único intercambio de objetos entre la pareja de hilos.

> [!success]- Respuesta
>
> - d. ✅ En cada punto de sincronización solo se produce un único intercambio de objetos entre la pareja de hilos.
>
> *Por qué:* Cada punto de encuentro hace un único intercambio entre la pareja. [[05 - Barreras#5.5 Exchanger|Ver 5.5 · Exchanger]]

> [!question] P420 · Beneficio de Exchanger
> En cuanto a la prevención de problemas de concurrencia, ¿qué beneficio directo aporta Exchanger al transferir los datos?
> - a. Garantiza una sincronización y transferencia atómica evitando condiciones de carrera e inconsistencia.
> - b. Duplica automáticamente la memoria RAM para evitar colisiones de lectura.
> - c. Aplica una ordenación en los hilos basada en su prioridad de ejecución en el sistema operativo.
> - d. Fuerza a que los objetos intercambiados sean marcados como inmutables por la JVM.

> [!success]- Respuesta
>
> - a. ✅ Garantiza una sincronización y transferencia atómica evitando condiciones de carrera e inconsistencia.
>
> *Por qué:* La sincronización y la transferencia son atómicas, sin condiciones de carrera. [[05 - Barreras#5.5 Exchanger|Ver 5.5 · Exchanger]]

> [!question] P421 · Hilos de Exchanger
> A diferencia de barreras como CyclicBarrier o Phaser que coordinan grupos de hilos, la clase Exchanger está diseñada para sincronizar e intercambiar un objeto entre exactamente `______` hilos.

> [!success]- Respuesta
>
> ✅ **dos (2)**
>
> *Por qué:* Siempre exactamente dos hilos. [[05 - Barreras#5.5 Exchanger|Ver 5.5 · Exchanger]]

> [!question] P422 · Primer hilo en exchange()
> Cuando el primer hilo llega al punto de encuentro y ejecuta el método exchange(T_object), su ejecución queda en estado `______` hasta que el segundo hilo invoque el mismo método sobre el objeto compartido.

> [!success]- Respuesta
>
> ✅ **suspendido (WAITING)**
>
> *Por qué:* Espera a su pareja sin consumir CPU. [[05 - Barreras#5.5 Exchanger|Ver 5.5 · Exchanger]]

> [!question] P423 · Interrupción en exchange()
> Si un hilo suspendido dentro del método exchange(T_object) es interrumpido antes de que llegue el segundo hilo, se reactiva de forma inmediata lanzando la excepción comprobada `______`

> [!success]- Respuesta
>
> ✅ `InterruptedException`
>
> *Por qué:* Excepción comprobada. [[05 - Barreras#5.5 Exchanger|Ver 5.5 · Exchanger]]

> [!question] P424 · Tiempo agotado en exchange()
> En la variante del método exchange(T_object, timeout, timeUnit), si transcurre el tiempo especificado sin que el segundo hilo llegue al punto de encuentro, la espera se interrumpe lanzando la excepción `______`

> [!success]- Respuesta
>
> ✅ `TimeoutException`
>
> *Por qué:* Se lanza si el otro hilo no llega a tiempo. [[05 - Barreras#5.5 Exchanger|Ver 5.5 · Exchanger]]

> [!question] P425 · Instancia compartida
> Para que la sincronización sea efectiva entre dos hilos, ambos deben hacer referencia obligatoriamente a la misma instancia compartida del objeto `______`

> [!success]- Respuesta
>
> ✅ `Exchanger`
>
> *Por qué:* Los dos hilos deben usar el mismo objeto `Exchanger<T>`. [[05 - Barreras#5.5 Exchanger|Ver 5.5 · Exchanger]]

### Tema 6 · Variables atómicas

#### Cuestionario 6-1 · 6.1 Paquete atomic

> [!question] P426 · Cache thrashing
> ¿Cuál es la causa principal del fenómeno denominado cache thrashing durante la contención de bloqueos pesimistas a nivel de sistema operativo?
> - a. La saturación de la memoria principal provocada por el bucle de reintento en espera activa (busy waiting).
> - b. La invalidación de las líneas de caché de la CPU al suspender un hilo y reanudar otro mediante cambio de contexto.
> - c. El intento simultáneo de múltiples hilos de ejecutar la instrucción de hardware cmpxchg sin exclusión mutua.
> - d. El uso inadecuado de variables declaradas como volatile que fuerzan la reescritura continua en el bus de datos.

> [!success]- Respuesta
>
> - b. ✅ La invalidación de las líneas de caché de la CPU al suspender un hilo y reanudar otro mediante cambio de contexto.
>
> *Por qué:* Al suspender un hilo y reanudar otro (cambio de contexto) se invalidan las líneas de caché y hay que recargarlas desde memoria.

> [!question] P427 · CAS vs mutex
> ¿Cuál es el dilema fundamental que debe evaluar un desarrollador al elegir entre concurrencia optimista (CAS) y bloqueo pesimista (mutex)?
> - a. Comprobar si el sistema operativo soporta instrucciones de 64 bits para ejecutar transacciones atómicas.
> - b. Verificar si la variable compartida puede ser declarada como final para evitar modificaciones concurrentes.
> - c. Determinar si el costo del consumo de CPU por un lazo de reintento fallido de CAS es mayor que el costo de un cambio de contexto a nivel de SO.
> - d. Evaluar si el algoritmo puede causar interbloqueos (deadlocks) únicamente cuando se emplean variables atómicas.

> [!success]- Respuesta
>
> - c. ✅ Determinar si el costo del consumo de CPU por un lazo de reintento fallido de CAS es mayor que el costo de un cambio de contexto a nivel de SO.
>
> *Por qué:* Hay que valorar qué cuesta más: los reintentos fallidos de CAS (CPU) o la suspensión y el cambio de contexto del SO.

> [!question] P428 · Parámetros de CAS
> ¿Cuáles son los tres parámetros requeridos por la operación atómica Compare-and-Swap (CAS)?
> - a. La variable inicial (V), el incremento delta (A) y la referencia al cerrojo (B).
> - b. El monitor de objeto (V), el hilo ejecutor (A) y el tiempo de expiración (B).
> - c. La dirección de memoria (V), el valor esperado (A) y el nuevo valor (B).
> - d. La referencia volatile (V), el valor previo (A) y el sello de versión (B).

> [!success]- Respuesta
>
> - c. ✅ La dirección de memoria (V), el valor esperado (A) y el nuevo valor (B).
>
> *Por qué:* Dirección de memoria V, valor esperado A y valor nuevo B: si V vale A, escribe B.

> [!question] P429 · Atomicidad de CAS en hardware
> ¿Cómo se garantiza la atomicidad de la instrucción CAS a nivel de hardware en arquitecturas de multiprocesamiento simétrico (SMP) como x86?
> - a. A través de llamadas al kernel que pausan todos los demás núcleos de la CPU durante la ejecución de la instrucción.
> - b. Deshabilitando las interrupciones del procesador durante la secuencia de lectura, modificación y escritura.
> - c. Mediante instrucciones nativas del procesador como cmpxchg, apoyadas por el bloqueo del bus de memoria o protocolos de coherencia de caché.
> - d. Implementando un bucle de spin-lock de software dentro de la biblioteca nativa de la JVM.

> [!success]- Respuesta
>
> - c. ✅ Mediante instrucciones nativas del procesador como cmpxchg, apoyadas por el bloqueo del bus de memoria o protocolos de coherencia de caché.
>
> *Por qué:* La CPU tiene instrucciones nativas como `cmpxchg` (con prefijo `lock`) apoyadas en el bloqueo del bus o en la coherencia de caché.

> [!question] P430 · Lock-free
> ¿Qué propiedad define que un sistema o bucle de reintento basado en CAS sea clasificado como lock-free?
> - a. Garantiza que todos los hilos completan sus tareas exactamente en el mismo número de ciclos de CPU sin ningún fallo.
> - b. Garantiza que, en cualquier momento, al menos un hilo del sistema logra hacer progreso, aunque otros fallen sus operaciones.
> - c. Asegura que el sistema no requiere el uso de memoria caché para coordinar los datos entre hilos.
> - d. Elimina por completo la posibilidad de que ocurra el problema ABA en estructuras de datos concurrentes.

> [!success]- Respuesta
>
> - b. ✅ Garantiza que, en cualquier momento, al menos un hilo del sistema logra hacer progreso, aunque otros fallen sus operaciones.
>
> *Por qué:* Siempre hay al menos un hilo que progresa, aunque otros fallen y reintenten.

> [!question] P431 · CAS con alta contención
> ¿Qué factor puede degradar críticamente el rendimiento al utilizar un bucle de reintento CAS bajo alta contención?
> - a. La conversión automática del tipo atómico a un monitor pesado pesimista por parte de la JVM.
> - b. El incremento ilimitado de la memoria asignada debido a la creacion de cerrojos temporales.
> - c. El costo computacional de recalcular el nuevo valor dentro del lazo de reintento tras cada fallo de CAS.
> - d. La acumulación de llamadas al kernel del sistema operativo para reactivar los hilos suspendidos.

> [!success]- Respuesta
>
> - c. ✅ El costo computacional de recalcular el nuevo valor dentro del lazo de reintento tras cada fallo de CAS.
>
> *Por qué:* Cada fallo obliga a releer y recalcular el nuevo valor en el bucle, y bajo contención los fallos son continuos.

> [!question] P432 · Problema ABA
> ¿En qué consiste exactamente el problema ABA en algoritmos lock-free?
> - a. Un hilo lee el valor A, otro hilo modifica la variable a B y luego la regresa a A, haciendo que el CAS del hilo original tenga éxito sin detectar el cambio intermedio.
> - b. Un hilo intenta actualizar una variable atómica usando dos valores esperados simultáneos en una sola instrucción.
> - c. Un hilo altera el estado A a B, pero la CPU no sincroniza la caché a tiempo, haciendo que otros hilos lean permanentemente un valor no inicializado.
> - d. Dos hilos intentan cambiar de A a B secuencialmente, provocando que ambos hilos queden suspendidos indefinidamente.

> [!success]- Respuesta
>
> - a. ✅ Un hilo lee el valor A, otro hilo modifica la variable a B y luego la regresa a A, haciendo que el CAS del hilo original tenga éxito sin detectar el cambio intermedio.
>
> *Por qué:* El valor pasa de A a B y vuelve a A; el CAS del hilo original acierta sin enterarse del cambio intermedio.

> [!question] P433 · Bloqueo pesimista con secciones cortas
> ¿Por qué el bloqueo pesimista mediante synchronized o ReentrantLock degrada el rendimiento cuando la sección crítica es muy corta pero la contención es elevada?
> - a. Porque los mecanismos pesimistas obligan a reevaluar iterativamente la instrucción CAS dentro de un bucle de busy waiting.
> - b. Porque los monitores intrínsecos no permiten que ningún hilo entre a la sección crítica si dura menos de un milisegundo.
> - c. Porque el costo y la latencia asociados a la suspensión, el cambio de contexto y la reanudación del hilo por el SO superan el tiempo real de ejecución de la sección crítica.
> - d. Porque las secciones críticas cortas provocan fallos de segmentación en la memoria caché del procesador.

> [!success]- Respuesta
>
> - c. ✅ Porque el costo y la latencia asociados a la suspensión, el cambio de contexto y la reanudación del hilo por el SO superan el tiempo real de ejecución de la sección crítica.
>
> *Por qué:* Suspender, cambiar de contexto y reanudar cuesta más que la propia sección crítica.

> [!question] P434 · Atómicas con contención extrema
> ¿En qué escenario específico de concurrencia las variables atómicas simples (como AtomicInteger) sufren una pérdida drástica de rendimiento?
> - a. Cuando el valor almacenado en la variable atómica es siempre un número par.
> - b. En escenarios donde sólo existe un hilo ejecutando lecturas y escrituras secuenciales.
> - c. En aplicaciones que ejecutan en sistemas monoprocesador sin soporte para arquitecturas SMP.
> - d. En escenarios de contención extrema con muchos hilos compitiendo intensamente por actualizar la misma variable.

> [!success]- Respuesta
>
> - d. ✅ En escenarios de contención extrema con muchos hilos compitiendo intensamente por actualizar la misma variable.
>
> *Por qué:* Con muchos hilos peleando por la misma variable los CAS fallan sin parar.

> [!question] P435 · CAS con poca contención
> ¿Por qué las operaciones CAS logran una latencia significativamente menor que los bloqueos gestionados por el SO en entornos de baja contención?
> - a. Porque resuelven la sincronización primariamente a nivel de hardware y caché, evitando llamadas al kernel y cambios de contexto.
> - b. Porque deshabilitan la recolección de basura (Garbage Collector) durante la actualización de la variable.
> - c. Porque fuerzan a la CPU a ejecutar los hilos en modo monohilo sincronizado (single-thread mode).
> - d. Porque duplican la velocidad del bus de memoria principal durante la escritura de los datos.

> [!success]- Respuesta
>
> - a. ✅ Porque resuelven la sincronización primariamente a nivel de hardware y caché, evitando llamadas al kernel y cambios de contexto.
>
> *Por qué:* Se resuelve en hardware y caché, sin llamadas al kernel ni cambios de contexto.

> [!question] P436 · Invalidar la caché
> En el modelo de bloqueo pesimista, la suspensión y reanudación de hilos por parte del sistema operativo invalida las líneas de memoria de la CPU, un fenómeno perjudicial conocido como `______` que degrada la velocidad de recarga de datos.

> [!success]- Respuesta
>
> ✅ *cache thrashing*
>
> *Por qué:* Las cachés se vacían y recargan en cada cambio de contexto.

> [!question] P437 · Siglas CAS
> La primitiva atómica tripartita CAS requiere una dirección de memoria V, un valor esperado A y un nuevo valor B, representando las siglas de la operación conocida en inglés como `______`

> [!success]- Respuesta
>
> ✅ *Compare-And-Swap*
>
> *Por qué:* Comparar e intercambiar.

> [!question] P438 · Reintentar sin suspenderse
> Cuando un hilo intenta realizar una actualización con CAS bajo alta contención y falla, ejecuta repetidos reintentos dentro de un bucle sin suspenderse, una técnica conocida como `______`

> [!success]- Respuesta
>
> ✅ **espera activa (*busy waiting* / *spinning*)**
>
> *Por qué:* El hilo repite el CAS en bucle gastando CPU.

> [!question] P439 · Al menos un hilo progresa
> Una estructura de datos se considera `______` si garantiza conceptualmente que, independientemente de los fallos individuales de CAS por contención, al menos un hilo activo del sistema logra progresar en un tiempo finito.

> [!success]- Respuesta
>
> ✅ *lock-free* (libre de bloqueos)
>
> *Por qué:* Es la garantía de progreso global de los algoritmos no bloqueantes.

> [!question] P440 · A → B → A
> En algoritmos no bloqueantes, el problema de coherencia donde una variable cambia de valor A a B y retorna a A sin que el hilo observador detecte la modificación intermedia se denomina el `______`

> [!success]- Respuesta
>
> ✅ **problema ABA**
>
> *Por qué:* El CAS no detecta el cambio intermedio.

> [!question] P441 · Suponer que no habrá conflicto
> El paradigma de sincronización que asume que la mayoría de los accesos concurrentes no generarán conflicto y posterga la verificación de consistencia al momento exacto previo a la escritura se denomina `______`

> [!success]- Respuesta
>
> ✅ **concurrencia optimista**
>
> *Por qué:* Se trabaja sin bloquear y se comprueba (con CAS) justo antes de escribir.

> [!question] P442 · Solución al ABA
> Para solucionar el problema ABA en referencias de objetos, la clase `______` asocia un sello o número de versión entero que se incrementa de forma atómica con cada modificación.

> [!success]- Respuesta
>
> ✅ `AtomicStampedReference`
>
> *Por qué:* Añade un sello (versión) que cambia en cada modificación.

> [!question] P443 · Suponer conflictos siempre
> La estrategia tradicional de sincronización multihilo basada en synchronized o ReentrantLock que fuerza la exclusión mutua asumiendo conflictos constantes se clasifica como `______`

> [!success]- Respuesta
>
> ✅ **bloqueo pesimista**
>
> *Por qué:* `synchronized` y `ReentrantLock` imponen exclusión mutua siempre.

#### Cuestionario 6-2 · 6.2 Variables atómicas

> [!question] P444 · AtomicBoolean por dentro
> ¿Cómo representa la JVM internamente un AtomicBoolean y cuál es su efecto sobre su perfil de memoria?
> - a. Utiliza un byte nativo mediante instrucciones atómicas de 8 bits para minimizar el consumo de memoria respecto a otros tipos atómicos.
> - b. Utiliza un campo volatile boolean envuelto directamente debido a la presencia de instrucciones atómicas booleanas nativas en la arquitectura de hardware.
> - c. Mantiene un array interno de bits que comprime el espacio cuando se instancian múltiples banderas dentro de la misma clase.
> - d. Se implementa internamente utilizando un valor entero (int), haciendo que su perfil de memoria sea idéntico al de AtomicInteger.

> [!success]- Respuesta
>
> - d. ✅ Se implementa internamente utilizando un valor entero (int), haciendo que su perfil de memoria sea idéntico al de AtomicInteger.
>
> *Por qué:* Usa un `int` (1/0), así que ocupa lo mismo que un `AtomicInteger`.

> [!question] P445 · AtomicIntegerArray vs AtomicInteger[]
> ¿Cuál es la diferencia fundamental de almacenamiento y estructura entre un AtomicIntegerArray y un array de objetos AtomicInteger[]?
> - a. AtomicIntegerArray solo garantiza la volatilidad de la referencia principal, mientras que AtomicInteger[] garantiza la volatilidad de cada posición individual.
> - b. AtomicIntegerArray aplica un bloqueo global sobre todo el array, mientras que AtomicInteger[] permite accesos independientes por índice.
> - c. AtomicInteger[] almacena enteros primitivos directamente en un bloque continuo, mientras que AtomicIntegerArray contiene referencias dispersas.
> - d. AtomicIntegerArray almacena los datos enteros primitivos de forma contigua en memoria, mientras que AtomicInteger[] es un array de referencias a objetos independientes dispersos.

> [!success]- Respuesta
>
> - d. ✅ AtomicIntegerArray almacena los datos enteros primitivos de forma contigua en memoria, mientras que AtomicInteger[] es un array de referencias a objetos independientes dispersos.
>
> *Por qué:* `AtomicIntegerArray` guarda `int` contiguos; `AtomicInteger[]` es un array de referencias a objetos dispersos.

> [!question] P446 · volatile int[]
> Si se declara la variable 'private volatile int[] array = new int[10];', ¿qué garantía de sincronización se obtiene sobre los elementos del array?
> - a. Impide que múltiples hilos modifiquen elementos del array al mismo tiempo mediante un bloqueo intrínseco implícito.
> - b. Provoca un error de compilación, ya que las variables de tipo array no admiten el modificador volatile.
> - c. Garantiza que las lecturas y escrituras en cualquier índice del array sean atómicas y volátiles.
> - d. Garantiza únicamente la visibilidad de la referencia al array en sí, pero no el acceso atómico ni la volatilidad de los elementos individuales.

> [!success]- Respuesta
>
> - d. ✅ Garantiza únicamente la visibilidad de la referencia al array en sí, pero no el acceso atómico ni la volatilidad de los elementos individuales.
>
> *Por qué:* Solo la referencia al array es volátil; los elementos no tienen ni visibilidad ni atomicidad garantizada.

> [!question] P447 · Simular un AtomicFloat
> Dado que Java no incluye clases específicas como AtomicFloat o AtomicDouble en java.util.concurrent.atomic, ¿cuál es la técnica para simular atómicamente un float?
> - a. Castear el valor float directamente a un tipo long para almacenarlo de forma segura en un AtomicLong.
> - b. Utilizar un AtomicInteger y convertir el valor decimal a su representación binaria entera mediante Float.floatToIntBits(float).
> - c. Instanciar AtomicReference, ya que realiza automáticamente la conversión a nivel de hardware sin sobrecarga.
> - d. Sobrescribir el método compareAndSet de AtomicInteger para aceptar operandos de punto flotante.

> [!success]- Respuesta
>
> - b. ✅ Utilizar un AtomicInteger y convertir el valor decimal a su representación binaria entera mediante Float.floatToIntBits(float).
>
> *Por qué:* Se guarda en un `AtomicInteger` el resultado de `Float.floatToIntBits(f)` y se recupera con `Float.intBitsToFloat()`.

> [!question] P448 · AtomicReference y objetos mutables
> ¿Qué aspecto de seguridad debe considerarse al utilizar AtomicReference para proteger un estado compartido?
> - a. Protege únicamente la referencia al objeto, por lo que si el objeto interno es mutable, sus campos pueden ser alterados concurrentemente sin protección.
> - b. Bloquea el objeto referenciado impidiendo que otros hilos puedan invocar sus métodos modificadores.
> - c. Hace que todos los campos y métodos de la clase del objeto referenciado se vuelvan thread-safe de forma implícita.
> - d. Lanza una excepción en tiempo de ejecución si se inicializa con una clase que no implemente Serializable.

> [!success]- Respuesta
>
> - a. ✅ Protege únicamente la referencia al objeto, por lo que si el objeto interno es mutable, sus campos pueden ser alterados concurrentemente sin protección.
>
> *Por qué:* Solo protege la referencia; si el objeto es mutable, sus campos siguen desprotegidos. Lo ideal es usar objetos inmutables.

> [!question] P449 · updateAndGet()
> ¿Cómo gestiona internamente la actualización del estado el método updateAndGet(UnaryOperator updateFunction) de AtomicReference?
> - a. Crea una copia profunda de la instancia previa antes de ejecutar la función de actualización.
> - b. Adquiere un cerrojo exclusivo sobre la instancia de AtomicReference mientras se ejecuta la función lambda.
> - c. Ejecuta un bucle de reintento CAS donde lee el valor actual, aplica la función para calcular el nuevo estado e intenta el reemplazo hasta tener éxito.
> - d. Pausa los demás hilos mediante llamadas al sistema operativo hasta que la lambda devuelva el resultado.

> [!success]- Respuesta
>
> - c. ✅ Ejecuta un bucle de reintento CAS donde lee el valor actual, aplica la función para calcular el nuevo estado e intenta el reemplazo hasta tener éxito.
>
> *Por qué:* Bucle CAS: lee el valor, aplica la función y reintenta hasta que el `compareAndSet` acierta (por eso la función no debe tener efectos secundarios).

> [!question] P450 · Problema ABA
> ¿En qué consiste exactamente el 'Problema ABA' en algoritmos concurrentes no bloqueantes basados en CAS?
> - a. Ocurre cuando dos referencias atómicas apuntan simultáneamente a instancias distintas pero con valores idénticos.
> - b. Ocurre cuando un valor cambia de A a B y regresa a A, haciendo que una operación CAS asuma erróneamente que la variable no fue modificada.
> - c. Es la degradación de rendimiento provocada cuando el bucle CAS consume el 100% del procesador bajo alta contención.
> - d. Es el fallo donde tres hilos A, B y A entran en un interbloqueo circular al adquirir cerrojos.

> [!success]- Respuesta
>
> - b. ✅ Ocurre cuando un valor cambia de A a B y regresa a A, haciendo que una operación CAS asuma erróneamente que la variable no fue modificada.
>
> *Por qué:* El valor vuelve a A y el CAS cree que no cambió.

> [!question] P451 · get() y set() en atómicas
> ¿Qué garantía de memoria ofrecen las operaciones get() y set() en clases como AtomicInteger o AtomicLong?
> - a. Adquieren un monitor implícito para pausar otros hilos durante la operación.
> - b. Heredan las propiedades de visibilidad y ordenación de lectura y escritura de las variables volatile.
> - c. Aseguran la visibilidad únicamente entre hilos que se ejecuten dentro del mismo núcleo del procesador.
> - d. Garantizan la atomicidad de operaciones compuestas de comprobación y acción sin necesidad de usar CAS.

> [!success]- Respuesta
>
> - b. ✅ Heredan las propiedades de visibilidad y ordenación de lectura y escritura de las variables volatile.
>
> *Por qué:* Tienen la misma semántica de memoria que leer y escribir una variable `volatile`.

> [!question] P452 · true y false en AtomicBoolean
> En la implementación interna de AtomicBoolean, ¿qué valores enteros asigna la JVM para representar las banderas verdaderas y falsas?
> - a. El valor true se representa como -1 y false como 0.
> - b. El valor true se representa con cualquier entero distinto de cero y false con un puntero nulo.
> - c. Utiliza la codificación numérico-carácter ASCII de la letra 'T' y 'F'.
> - d. El valor true se representa como 1 y false se representa como 0.

> [!success]- Respuesta
>
> - d. ✅ El valor true se representa como 1 y false se representa como 0.
>
> *Por qué:* `true` es 1 y `false` es 0.

> [!question] P453 · Índices distintos de AtomicIntegerArray
> Si dos hilos modifican de forma concurrente los índices 0 y 5 de un AtomicIntegerArray, ¿cómo se gestiona la sincronización entre ellos?
> - a. Las operaciones son independientes y se ejecutan en paralelo aplicando CAS solo sobre la dirección del elemento específico.
> - b. El hilo del índice 5 falla el CAS y debe reintentar hasta que termine la operación del índice 0.
> - c. Se bloquean mutuamente porque la clase aplica un cerrojo exclusivo sobre el objeto array entero.
> - d. Las operaciones se serializan a través de un objeto monitor único en la cabecera del array.

> [!success]- Respuesta
>
> - a. ✅ Las operaciones son independientes y se ejecutan en paralelo aplicando CAS solo sobre la dirección del elemento específico.
>
> *Por qué:* Cada CAS actúa sobre su propio elemento, así que son independientes y van en paralelo.

> [!question] P454 · Float a bits
> Para simular un AtomicFloat mediante un AtomicInteger, se utiliza el método estático `______` de la clase Float para transformar el valor decimal en su representación de bits entera antes de ejecutar una operación CAS.

> [!success]- Respuesta
>
> ✅ `floatToIntBits`
>
> *Por qué:* `Float.floatToIntBits(float)` devuelve la representación en bits como `int`.

> [!question] P455 · Bits a float
> Para recuperar el valor flotante original a partir de la representación en bits guardada dentro de un AtomicInteger, se emplea el método estático `______` de la clase Float.

> [!success]- Respuesta
>
> ✅ `intBitsToFloat`
>
> *Por qué:* `Float.intBitsToFloat(int)`.

> [!question] P456 · Actualizar y devolver el anterior
> El método de la clase AtomicReference que actualiza el valor de forma atómica aplicando una función lambda y retorna el valor que existía previamente se denomina `______`

> [!success]- Respuesta
>
> ✅ `getAndUpdate()`
>
> *Por qué:* `getAndUpdate(fn)` devuelve el valor previo; `updateAndGet(fn)` devuelve el nuevo.

> [!question] P457 · A → B → A
> El fenómeno conocido como `______` , en el que un valor cambia de A a B y regresa a A haciendo que un CAS convencional asuma erróneamente que no hubo modificaciones, se resuelve mediante la clase AtomicStampedReference.

> [!success]- Respuesta
>
> ✅ **problema ABA**
>
> *Por qué:* Lo resuelve `AtomicStampedReference` con su sello de versión.

> [!question] P458 · Incrementar y devolver el nuevo
> El método de las clases atómicas numéricas que incrementa en una unidad el valor actual y devuelve el resultado obtenido tras el incremento se denomina `______`

> [!success]- Respuesta
>
> ✅ `incrementAndGet()`
>
> *Por qué:* `getAndIncrement()` devolvería el valor anterior.

> [!question] P459 · Comprobar y actuar atómicamente
> Para implementar una operación condicional atómica del tipo 'comprobar y actuar' (check-then-act) sobre una variable atómica, se debe invocar el método `______`

> [!success]- Respuesta
>
> ✅ `compareAndSet()`
>
> *Por qué:* `compareAndSet(esperado, nuevo)` solo escribe si el valor actual es el esperado.

> [!question] P460 · Asignar y devolver el anterior
> El método de AtomicInteger que asigna un nuevo valor de forma atómica y devuelve el valor que la variable contenía inmediatamente antes del cambio es `______`

> [!success]- Respuesta
>
> ✅ `getAndSet()`
>
> *Por qué:* Pone el nuevo valor y devuelve el que había.

> [!question] P461 · Ejecutar una sola vez
> Cuando se utiliza un AtomicBoolean para asegurar la ejecución única de una tarea, la invocación recomendada para validar que la bandera estaba apagada y encenderla atómicamente es `______`

> [!success]- Respuesta
>
> ✅ `compareAndSet(false, true)`
>
> *Por qué:* Solo el primer hilo consigue cambiarla de `false` a `true` y ejecuta la tarea.

> [!question] P462 · Double a bits
> Para simular un AtomicDouble utilizando un AtomicLong, la conversión del valor primitivo de doble precisión a su representación entera de 64 bits se realiza mediante el método `______` de la clase Double.

> [!success]- Respuesta
>
> ✅ `doubleToLongBits`
>
> *Por qué:* `Double.doubleToLongBits(double)` (y se recupera con `Double.longBitsToDouble()`).

#### Cuestionario 6-3 · 6.3 Acumuladores atómicos

> [!question] P463 · AtomicLong con mucha concurrencia
> ¿Cuál es la causa principal del degradation de rendimiento en un AtomicLong cuando existe una alta concurrencia de hilos?
> - a. La imposibilidad del procesador de ejecutar instrucciones atómicas en arquitecturas multi-núcleo.
> - b. El costo excesivo de crear nuevos objetos en el Heap durante cada incremento.
> - c. El fallo repetido de la operación CAS centralizada que genera un bucle de espera activa (busy waiting).
> - d. El bloqueo prolongado del monitor intrínseco a nivel de sistema operativo.

> [!success]- Respuesta
>
> - c. ✅ El fallo repetido de la operación CAS centralizada que genera un bucle de espera activa (busy waiting).
>
> *Por qué:* Todos compiten por un único valor: los CAS fallan una y otra vez y los hilos giran en espera activa.

> [!question] P464 · LongAdder con poca contención
> ¿Cómo se comporta inicialmente un objeto LongAdder cuando la contención entre hilos es baja o inexistente?
> - a. Crea inmediatamente un array de celdas asignando una celda por cada hilo del sistema.
> - b. Lanza una excepción de contención e invalida las celdas no utilizadas.
> - c. Intenta actualizar un valor base (base) compartido mediante una operación CAS directa, de forma similar a AtomicLong.
> - d. Bloquea el acceso a otros hilos hasta confirmar que la operación se ha escrito en la caché principal.

> [!success]- Respuesta
>
> - c. ✅ Intenta actualizar un valor base (base) compartido mediante una operación CAS directa, de forma similar a AtomicLong.
>
> *Por qué:* Actualiza el valor `base` con un CAS directo, igual que `AtomicLong`.

> [!question] P465 · Falla el CAS sobre base
> ¿Qué sucede internamente en LongAdder cuando falla la operación CAS sobre la variable base?
> - a. El hilo entra en estado de suspensión (parking) a nivel de sistema operativo.
> - b. Se reinicia la máquina virtual Java para reasignar la línea de caché del procesador.
> - c. Se crea o utiliza un array de objetos internos denominados celdas (cells) para reorientar la operación del hilo.
> - d. La operación se descarta y el método retorna un valor de error booleano.

> [!success]- Respuesta
>
> - c. ✅ Se crea o utiliza un array de objetos internos denominados celdas (cells) para reorientar la operación del hilo.
>
> *Por qué:* Se crea o usa el array de celdas (`cells`) y el hilo actualiza su celda.

> [!question] P466 · Asignar un hilo a una celda
> ¿Cómo se asigna un hilo a una celda específica dentro del array interno de un acumulador atómico bajo alta contención?
> - a. A través de una función hash basada en el identificador del hilo o un valor aleatorio local del hilo.
> - b. Por orden de prioridad del hilo asignado por el planificador del sistema operativo.
> - c. Mediante una cola secuencial FIFO de acceso estricto.
> - d. Asignando siempre la primera celda del array hasta que se llene su capacidad en bytes.

> [!success]- Respuesta
>
> - a. ✅ A través de una función hash basada en el identificador del hilo o un valor aleatorio local del hilo.
>
> *Por qué:* Con un *hash* basado en el hilo (una sonda pseudoaleatoria propia del hilo).

> [!question] P467 · sum()
> ¿Qué procedimiento realiza el método sum() en un LongAdder para calcular el valor total acumulado?
> - a. Itera sobre todas las celdas presentes en el array interno y suma sus contenidos al valor de la variable base.
> - b. Lee el valor de la celda principal y multiplica su valor por la cantidad de hilos activos.
> - c. Ejecuta una operación CAS global que destruye las celdas secundarias y reinicia el contador a cero.
> - d. Detiene temporalmente todos los hilos de escritura hasta consolidar las celdas en la variable base.

> [!success]- Respuesta
>
> - a. ✅ Itera sobre todas las celdas presentes en el array interno y suma sus contenidos al valor de la variable base.
>
> *Por qué:* Suma `base` más el contenido de todas las celdas.

> [!question] P468 · sum() con escrituras concurrentes
> ¿Cuál es la principal concesión respecto a la consistencia de datos al invocar sum() en LongAdder mientras ocurren escrituras concurrentes?
> - a. El resultado acumulado se redondea automáticamente al entero más cercano perdiendo precisión decimal.
> - b. Lanza la excepción ConcurrentModificationException si una celda es alterada durante la suma.
> - c. El método sum() puede provocar un interbloqueo (deadlock) si coincide con un incremento.
> - d. El valor devuelto representa una vista coherente, pero no necesariamente una instantánea atómica exacta del total en ese milisegundo.

> [!success]- Respuesta
>
> - d. ✅ El valor devuelto representa una vista coherente, pero no necesariamente una instantánea atómica exacta del total en ese milisegundo.
>
> *Por qué:* No es una instantánea atómica: puede no incluir las escrituras que ocurren mientras suma.

> [!question] P469 · DoubleAdder y DoubleAccumulator
> ¿Cuál es la relación conceptual entre la clase DoubleAdder y la clase DoubleAccumulator?
> - a. DoubleAdder es un caso particular de DoubleAccumulator especializado en sumas con valor inicial de cero.
> - b. DoubleAccumulator es una versión obsoleta de DoubleAdder mantenida solo por compatibilidad.
> - c. DoubleAdder permite funciones de acumulación personalizadas mediante expresiones lambda y DoubleAccumulator solo admite sumas.
> - d. DoubleAdder es una subclase de AtomicDouble mientras que DoubleAccumulator extiende a Double.

> [!success]- Respuesta
>
> - a. ✅ DoubleAdder es un caso particular de DoubleAccumulator especializado en sumas con valor inicial de cero.
>
> *Por qué:* `DoubleAdder` es el caso particular de `DoubleAccumulator` con la suma como función e identidad 0.

> [!question] P470 · Función de DoubleAccumulator
> ¿Qué interfaz funcional utiliza DoubleAccumulator para definir una operación de acumulación personalizada?
> - a. `java.util.function.DoubleFunction<Double>`
> - b. java.util.function.DoubleSupplier
> - c. java.util.function.DoubleBinaryOperator
> - d. `java.util.function.BiConsumer<Double, Double>`

> [!success]- Respuesta
>
> - c. ✅ java.util.function.DoubleBinaryOperator
>
> *Por qué:* `DoubleBinaryOperator`: recibe el acumulado y el valor nuevo y devuelve un `double`.

> [!question] P471 · Cuándo usar acumuladores
> ¿En qué escenario de uso se RECOMIENDA el empleo de acumuladores atómicos en lugar de variables atómicas básicas como AtomicLong?
> - a. Cuando la frecuencia de operaciones de acumulación (escritura) sea significativamente mayor que la frecuencia de lectura.
> - b. Cuando se busque minimizar el espacio de memoria utilizado por la aplicación en entornos embebidos.
> - c. Cuando las lecturas del valor acumulado sean drásticamente más frecuentes que las escrituras.
> - d. Cuando se requiera un estricto control de sincronización fino entre hilos mediante transiciones atómicas de estado.

> [!success]- Respuesta
>
> - a. ✅ Cuando la frecuencia de operaciones de acumulación (escritura) sea significativamente mayor que la frecuencia de lectura.
>
> *Por qué:* Cuando hay muchas más escrituras que lecturas (contadores, estadísticas).

> [!question] P472 · Lecturas frecuentes en LongAdder
> ¿Por qué las lecturas muy frecuentes en un LongAdder pueden degradar el rendimiento del sistema en comparación con AtomicLong?
> - a. Porque el método de lectura en LongAdder invalida la memoria Caché L1 del procesador en cada llamada.
> - b. Porque LongAdder bloquea todas las escrituras concurrentes cada vez que se ejecuta el método get() o sum().
> - c. Porque cada llamada a sum() fuerza un cambio de contexto (context switch) gestionado por el Kernel.
> - d. Porque consultar el total requiere recorrer e iterar sobre todas las celdas del array para sumarlas a la variable base.

> [!success]- Respuesta
>
> - d. ✅ Porque consultar el total requiere recorrer e iterar sobre todas las celdas del array para sumarlas a la variable base.
>
> *Por qué:* Cada `sum()` recorre todas las celdas; leer mucho sale más caro que el `get()` de `AtomicLong`.

> [!question] P473 · Reiniciar el acumulador
> ¿Qué método permite reiniciar el estado de un acumulador atómico a su valor de identidad inicial?
> - a. compareAndReset(0)
> - b. reset()
> - c. clear()
> - d. zero()

> [!success]- Respuesta
>
> - b. ✅ reset()
>
> *Por qué:* `reset()` lo devuelve a su identidad (0 en los *adders*).

> [!question] P474 · Memoria de los acumuladores
> ¿Qué desventaja de espacio en memoria presentan los acumuladores atómicos frente a variables como AtomicLong?
> - a. Consumen más memoria debido a la gestión y mantenimiento del array de objetos celda (cells) que crece dinámicamente.
> - b. Requieren duplicar el tamaño del ejecutable Java compiled en el disco duro.
> - c. Generan fugas de memoria (memory leaks) permanentes porque sus celdas nunca pueden ser limpiadas por el GC.
> - d. Obligan a reservar memoria Off-Heap mediante llamadas no seguras a la JVM.

> [!success]- Respuesta
>
> - a. ✅ Consumen más memoria debido a la gestión y mantenimiento del array de objetos celda (cells) que crece dinámicamente.
>
> *Por qué:* El array de celdas crece con la contención y ocupa más que un `AtomicLong`.

> [!question] P475 · Operaciones de LongAccumulator
> ¿Qué tipo de operaciones adicionales (no aditivas) permite realizar LongAccumulator en comparación con LongAdder?
> - a. Operaciones no aditivas arbitrarias como calcular el valor mínimo o máximo concurrente de una serie de datos.
> - b. Únicamente operaciones algebraicas complejas con números imaginarios.
> - c. Ordenamiento automático en tiempo real de colecciones concurrentes enlazadas.
> - d. Conversión automática de datos a estructuras JSON para persistencia sin bloqueos.

> [!success]- Respuesta
>
> - a. ✅ Operaciones no aditivas arbitrarias como calcular el valor mínimo o máximo concurrente de una serie de datos.
>
> *Por qué:* Admite cualquier función asociativa: máximo, mínimo, producto...

> [!question] P476 · AtomicLong en un bucle cerrado
> Cuando muchos hilos compiten intensamente sobre un AtomicLong en un bucle cerrado, ¿qué efecto indeseado sufren los núcleos de la CPU?
> - a. Generan interrupciones de hardware no gestionadas que detienen el hilo principal.
> - b. Se bloquean físicamente impidiendo la ejecución de cualquier proceso del sistema operativo.
> - c. Consumen ciclos de CPU inútilmente reintentando operaciones CAS que fallan constantemente.
> - d. Pasan a estado de suspensión profunda para ahorrar energía eléctrica.

> [!success]- Respuesta
>
> - c. ✅ Consumen ciclos de CPU inútilmente reintentando operaciones CAS que fallan constantemente.
>
> *Por qué:* Los núcleos gastan ciclos reintentando CAS que fallan.

> [!question] P477 · Coherencia de caché y AtomicLong
> ¿Por qué la coherencia de caché entre núcleos perjudica el rendimiento de un AtomicLong bajo cargas masivas de escritura?
> - a. Porque los procesadores no permiten operaciones de lectura cuando una línea de caché es declarada como volatile.
> - b. Porque la memoria caché se desactiva automáticamente al detectar más de dos hilos sobre el mismo objeto.
> - c. Porque cada intento de CAS requiere que el núcleo obtenga la propiedad exclusiva de la línea de caché que contiene la variable centralizada.
> - d. Porque la variable se copia a la memoria disco swap para evitar la pérdida de datos.

> [!success]- Respuesta
>
> - c. ✅ Porque cada intento de CAS requiere que el núcleo obtenga la propiedad exclusiva de la línea de caché que contiene la variable centralizada.
>
> *Por qué:* Cada CAS necesita la línea de caché en exclusiva y esa línea va saltando de núcleo en núcleo.

> [!question] P478 · Suma de double
> La clase de acumulador atómico especializada en la operación de suma para valores de punto flotante de tipo double es `______`

> [!success]- Respuesta
>
> ✅ `DoubleAdder`
>
> *Por qué:* Acumulador de sumas para `double`.

> [!question] P479 · Total de DoubleAdder
> El método de DoubleAdder utilizado para obtener la suma total combinada de todas las celdas y el valor base es `______`

> [!success]- Respuesta
>
> ✅ `sum()`
>
> *Por qué:* Devuelve `base` más todas las celdas.

> [!question] P480 · Reiniciar un acumulador
> Para restablecer el estado y valor de un acumulador atómico a su valor de identidad inicial se debe invocar el método `______`

> [!success]- Respuesta
>
> ✅ `reset()`
>
> *Por qué:* Vuelve al valor de identidad.

> [!question] P481 · Añadir valor a LongAccumulator
> En la clase LongAccumulator, el método utilizado para incorporar un nuevo valor al cálculo mediante la función de acumulación configurada es `______`

> [!success]- Respuesta
>
> ✅ `accumulate()`
>
> *Por qué:* `accumulate(x)` aplica la función con el valor nuevo.

### Tema 8 · Executor framework

#### Cuestionario 8-1 · 8.1 Introducción al executor framework

> [!question] P482 · Hilos antes de Java 5
> En el modelo de concurrencia tradicional de Java anterior a la versión 5, ¿cuál era la naturaleza fundamental de los hilos de ejecución que causaba una penalización significativa de rendimiento?
> - a. Eran envoltorios delgados (thin wrappers) sobre los hilos del kernel del sistema operativo (OS Threads).
> - b. Eran objetos inmutables administrados exclusivamente por el recolector de basura de la JVM.
> - c. Eran procesos ligeros gestionados enteramente dentro de la memoria heap sin llamadas al sistema.
> - d. Eran tareas ejecutadas cooperativamente sobre un único hilo físico mediante multiplexación.

> [!success]- Respuesta
>
> - a. ✅ Eran envoltorios delgados (thin wrappers) sobre los hilos del kernel del sistema operativo (OS Threads).
>
> *Por qué:* Cada `Thread` envolvía un hilo del SO: crearlos y destruirlos era caro. [[08 - Executor framework#8.1 Introducción al executor framework|Ver 8.1 · Introducción al executor framework]]

> [!question] P483 · Memoria de la pila
> En una arquitectura JVM de 64 bits típica, ¿dónde se asigna la memoria requerida para la pila de ejecución (stack memory) de un nuevo hilo nativo?
> - a. En el espacio de direcciones compartidas del proceso padre dentro del recolector de basura.
> - b. En la memoria heap asignada dinámicamente mediante los parámetros de arranque de la aplicación.
> - c. En una región de memoria nativa contigua reservada para variables locales y marcos de invocación, fuera del heap.
> - d. En el bloque de control del procesador (L1 Cache) directamente integrado en la CPU.

> [!success]- Respuesta
>
> - c. ✅ En una región de memoria nativa contigua reservada para variables locales y marcos de invocación, fuera del heap.
>
> *Por qué:* La pila se reserva en memoria nativa, fuera del *heap*. [[08 - Executor framework#8.1 Introducción al executor framework|Ver 8.1 · Introducción al executor framework]]

> [!question] P484 · Demasiados hilos
> Si una aplicación intenta instanciar 10.000 hilos simultáneamente en un sistema con límites de memoria nativa alcanzados, ¿qué error específico se desencadenará?
> - a. java.lang.StackOverflowError: native memory exhausted
> - b. java.util.concurrent.RejectedExecutionException
> - c. java.lang.OutOfMemoryError: unable to create new native thread
> - d. java.lang.OutOfMemoryError: Java heap space

> [!success]- Respuesta
>
> - c. ✅ java.lang.OutOfMemoryError: unable to create new native thread
>
> *Por qué:* `OutOfMemoryError: unable to create new native thread`. [[08 - Executor framework#8.1 Introducción al executor framework|Ver 8.1 · Introducción al executor framework]]

> [!question] P485 · Hilos de vida corta
> ¿Por qué la creación frecuente de hilos de vida corta para procesar peticiones breves resulta ineficiente para el rendimiento (throughput) del sistema?
> - a. Porque el tiempo invertido en la llamada al sistema (syscall) para crear y destruir el hilo puede superar al tiempo de ejecución de la lógica de negocio.
> - b. Porque la cola de tareas del ejecutor se bloquea de manera indefinida al no recibir objetos de tipo Callable.
> - c. Porque la memoria heap se fragmenta rápidamente debido a la continua recolección de basura de objetos Thread.
> - d. Porque los hilos de vida corta fuerzan al sistema operativo a desactivar temporalmente el planificador de procesos.

> [!success]- Respuesta
>
> - a. ✅ Porque el tiempo invertido en la llamada al sistema (syscall) para crear y destruir el hilo puede superar al tiempo de ejecución de la lógica de negocio.
>
> *Por qué:* Crear y destruir el hilo (llamadas al sistema) puede costar más que la tarea. [[08 - Executor framework#8.1 Introducción al executor framework|Ver 8.1 · Introducción al executor framework]]

> [!question] P486 · Thrashing con muchos hilos
> ¿Qué fenómeno ocurre a nivel del procesador cuando el número de hilos activos supera de forma drástica al número de núcleos físicos disponibles, entrando en estado de 'thrashing'?
> - a. La memoria heap se desborda debido a la acumulación de instrucciones no procesadas por el compilador JIT.
> - b. El sistema operativo detiene los hilos inactivos promoviéndolos a hilos de tipo daemon para liberar la CPU.
> - c. La cola BlockingQueue duplica sus elementos automáticamente para evitar la pérdida de tareas pendientes.
> - d. Los cambios de contexto continuos invalidan las cachés L1 y L2 del procesador y vacían los pipelines de ejecución.

> [!success]- Respuesta
>
> - d. ✅ Los cambios de contexto continuos invalidan las cachés L1 y L2 del procesador y vacían los pipelines de ejecución.
>
> *Por qué:* Los cambios de contexto constantes invalidan las cachés L1/L2 y vacían los *pipelines*. [[08 - Executor framework#8.1 Introducción al executor framework|Ver 8.1 · Introducción al executor framework]]

> [!question] P487 · Separar tarea y ejecución
> ¿Qué patrón de diseño de software aplica el Executor framework al separar la definición de las tareas de su mecanismo de ejecución?
> - a. Command
> - b. Observer
> - c. Strategy
> - d. Factory Method

> [!success]- Respuesta
>
> - a. ✅ Command
>
> *Por qué:* Patrón *Command*: la tarea se encapsula como objeto (`Runnable`/`Callable`) y otro decide cómo ejecutarla. [[08 - Executor framework#8.1 Introducción al executor framework|Ver 8.1 · Introducción al executor framework]]

> [!question] P488 · Reutilizar hilos
> ¿Qué patrón de diseño utiliza un Executor para administrar internamente un conjunto de hilos trabajadores (worker threads) y evitar destruirlos al término de cada tarea?
> - a. Singleton
> - b. Object Pool
> - c. Flyweight
> - d. Builder

> [!success]- Respuesta
>
> - b. ✅ Object Pool
>
> *Por qué:* *Object Pool*: un *pool* de hilos que se reutilizan. [[08 - Executor framework#8.1 Introducción al executor framework|Ver 8.1 · Introducción al executor framework]]

> [!question] P489 · BlockingQueue en un Executor
> En el mecanismo de gestión interna de un Executor, ¿cuál es la función de la cola de tareas BlockingQueue?
> - a. Sincronizar las cachés L1 y L2 del procesador antes de realizar un cambio de contexto entre hilos.
> - b. Guardar los identificadores nativos TCB para evitar llamadas al sistema durante la creación de la pila.
> - c. Almacenar temporalmente las tareas enviadas (offer) hasta que un hilo trabajador libre las extraiga (take) para ejecutarlas.
> - d. Prevenir excepciones de tipo OutOfMemoryError en la memoria heap borrando tareas obsoletas.

> [!success]- Respuesta
>
> - c. ✅ Almacenar temporalmente las tareas enviadas (offer) hasta que un hilo trabajador libre las extraiga (take) para ejecutarlas.
>
> *Por qué:* Guarda las tareas enviadas (`offer`) hasta que un trabajador libre las saca (`take`). [[08 - Executor framework#8.1 Introducción al executor framework|Ver 8.1 · Introducción al executor framework]]

> [!question] P490 · Trabajador sin tareas
> ¿Qué ocurre con un hilo trabajador (worker thread) dentro de un thread pool cuando la cola BlockingQueue no contiene tareas pendientes?
> - a. Se destruye de inmediato para liberar la pila de ejecución y se vuelve a instanciar al recibir trabajo.
> - b. Lanza una excepción de tipo NoSuchElementException que debe ser capturada por el programador.
> - c. Se bloquea en la llamada take a la espera de nuevas tareas, normalmente con un tiempo máximo de espera configurado.
> - d. Entra en un bucle de espera activa (busy-waiting) consumiendo ciclos de CPU hasta que ingrese una tarea.

> [!success]- Respuesta
>
> - c. ✅ Se bloquea en la llamada take a la espera de nuevas tareas, normalmente con un tiempo máximo de espera configurado.
>
> *Por qué:* Se bloquea en `take`/`poll` esperando tareas (con un tiempo máximo si es un hilo sobrante). [[08 - Executor framework#8.1 Introducción al executor framework|Ver 8.1 · Introducción al executor framework]]

> [!question] P491 · Ventaja del Executor
> ¿Cuál de las siguientes es una ventaja directa de utilizar el Executor framework frente a la creación manual de objetos Thread?
> - a. Conversión automática de tareas bloqueantes de E/S en llamadas no bloqueantes a nivel de sistema operativo.
> - b. Eliminación total del límite de memoria nativa requerida para las pilas de ejecución.
> - c. Amortización de la sobrecarga de creación y destrucción de hilos mediante la reutilización en thread pools.
> - d. Garantía de que las tareas nunca fallarán ni lanzarán excepciones no capturadas durante la ejecución.

> [!success]- Respuesta
>
> - c. ✅ Amortización de la sobrecarga de creación y destrucción de hilos mediante la reutilización en thread pools.
>
> *Por qué:* Reutiliza hilos y amortiza el coste de crearlos y destruirlos. [[08 - Executor framework#8.1 Introducción al executor framework|Ver 8.1 · Introducción al executor framework]]

> [!question] P492 · Jerarquía del framework
> ¿Cuál es la relación de herencia o implementación entre las interfaces principales del Executor framework?
> - a. Executor e ExecutorService son clases independientes que heredan directamente de java.lang.Thread.
> - b. ExecutorService extiende de Executor, y ThreadPoolExecutor implementa ExecutorService.
> - c. ThreadPoolExecutor es una interfaz abstracta de la cual heredan Executor y ExecutorService.
> - d. Executor extiende de ExecutorService, y ThreadPoolExecutor implementa ambas directamente.

> [!success]- Respuesta
>
> - b. ✅ ExecutorService extiende de Executor, y ThreadPoolExecutor implementa ExecutorService.
>
> *Por qué:* `ExecutorService extends Executor` y `ThreadPoolExecutor` implementa `ExecutorService` (a través de `AbstractExecutorService`). [[08 - Executor framework#8.1 Introducción al executor framework|Ver 8.1 · Introducción al executor framework]]

> [!question] P493 · Responsabilidad antes de Java 5
> En la gestión manual de hilos previa a Java 5, ¿cuál de los siguientes aspectos recaía completamente como responsabilidad del desarrollador?
> - a. El vaciado manual de las cachés L1 y L2 antes de invocar el método start().
> - b. La conversión de los marcos de invocación de la pila en código de bytes interpretado.
> - c. Toda la lógica del ciclo de vida de los objetos Thread, incluyendo inicio, terminación, captura de excepciones y obtención de resultados.
> - d. La asignación de registros físicos en las unidades aritmético-lógicas (ALU) de la CPU.

> [!success]- Respuesta
>
> - c. ✅ Toda la lógica del ciclo de vida de los objetos Thread, incluyendo inicio, terminación, captura de excepciones y obtención de resultados.
>
> *Por qué:* Todo el ciclo de vida: arrancar, terminar, capturar excepciones y recoger resultados. [[08 - Executor framework#8.1 Introducción al executor framework|Ver 8.1 · Introducción al executor framework]]

> [!question] P494 · Clase Executors
> La clase Executors del paquete java.util.concurrent se utiliza principalmente para:
> - a. Ejecutar de forma síncrona el ciclo de vida del planificador del sistema operativo.
> - b. Servir como la interfaz base obligatoria que debe implementar cualquier cola de trabajo de tipo BlockingQueue.
> - c. Sustituir la memoria nativa de los hilos por arreglos dinámicos almacenados en la metaspace de Java.
> - d. Proporcionar métodos estáticos factoría para crear instancias preconfiguradas de diferentes tipos de executors.

> [!success]- Respuesta
>
> - d. ✅ Proporcionar métodos estáticos factoría para crear instancias preconfiguradas de diferentes tipos de executors.
>
> *Por qué:* Métodos estáticos factoría para crear ejecutores preconfigurados. [[08 - Executor framework#8.1 Introducción al executor framework|Ver 8.1 · Introducción al executor framework]]

> [!question] P495 · Pools y memoria
> ¿Cómo contribuye el uso de un thread pool a la estabilización del consumo de memoria en un sistema de alta concurrencia?
> - a. Comprime automáticamente las variables locales almacenadas en la pila cuando un hilo pasa al estado inactivo.
> - b. Transfiere los marcos de invocación de los métodos de la memoria nativa hacia el espacio de almacenamiento del disco.
> - c. Elimina la necesidad de utilizar memoria de pila para la ejecución de tareas de tipo Runnable.
> - d. Mantiene acotado el número de pilas de ejecución nativas dentro de límites configurables, impidiendo un crecimiento desmedido.

> [!success]- Respuesta
>
> - d. ✅ Mantiene acotado el número de pilas de ejecución nativas dentro de límites configurables, impidiendo un crecimiento desmedido.
>
> *Por qué:* El número de hilos (y de pilas) queda acotado y configurable. [[08 - Executor framework#8.1 Introducción al executor framework|Ver 8.1 · Introducción al executor framework]]

> [!question] P496 · Hilos sin límite
> ¿Cuál es la consecuencia directa de no limitar la cantidad de hilos que una aplicación puede generar bajo una carga de trabajo masiva e imprevista?
> - a. Invocación automática del método shutdown() en todos los objetos ThreadPoolExecutor activos.
> - b. Activación inmediata del modo de ejecución de hilo único (Single Thread Mode) por parte de la JVM.
> - c. Saturación de los recursos de CPU y memoria del sistema, pudiendo degradar la aplicación y provocar la caída del sistema operativo.
> - d. Transformación de las excepciones OutOfMemoryError en advertencias no bloqueantes en los logs del sistema.

> [!success]- Respuesta
>
> - c. ✅ Saturación de los recursos de CPU y memoria del sistema, pudiendo degradar la aplicación y provocar la caída del sistema operativo.
>
> *Por qué:* Se saturan CPU y memoria y el sistema puede caer. [[08 - Executor framework#8.1 Introducción al executor framework|Ver 8.1 · Introducción al executor framework]]

> [!question] P497 · Mantenibilidad con Executor
> Desde la perspectiva de la mantenibilidad del código, ¿por qué el patrón introducido por el Executor framework resulta superior al modelo clásico?
> - a. Permite tratar las tareas como unidades lógicas de trabajo modulares, desligando a la lógica de negocio de la gestión de la infraestructura física.
> - b. Obliga a que todas las tareas se escriban dentro de una única clase monolítica que implemente Executor.
> - c. Garantiza que el código ejecute a la misma velocidad independientemente del hardware subyacente.
> - d. Evita que el desarrollador deba escribir bloqueos de sincronización al acceder a variables estáticas compartidas.

> [!success]- Respuesta
>
> - a. ✅ Permite tratar las tareas como unidades lógicas de trabajo modulares, desligando a la lógica de negocio de la gestión de la infraestructura física.
>
> *Por qué:* Las tareas son unidades lógicas independientes de la gestión de hilos. [[08 - Executor framework#8.1 Introducción al executor framework|Ver 8.1 · Introducción al executor framework]]

> [!question] P498 · Ciclo del trabajador
> En el ciclo continuo de un hilo trabajador (worker thread), ¿cuál es el orden correcto de operaciones que realiza respecto a la BlockingQueue?
> - a. Crea una nueva pila de ejecución (stack), invoca el método execute() y pausa la CPU.
> - b. Notifica al recolector de basura, bloquea la cola mediante lock() y ejecuta el método call() del ejecutor.
> - c. Obtiene la tarea de la cola (take), la ejecuta (run) y vuelve a intentar obtener la siguiente tarea de la cola.
> - d. Encola la tarea (offer), invoca el método start() de la tarea y destruye la referencia de la cola.

> [!success]- Respuesta
>
> - c. ✅ Obtiene la tarea de la cola (take), la ejecuta (run) y vuelve a intentar obtener la siguiente tarea de la cola.
>
> *Por qué:* Saca la tarea (`take`), la ejecuta (`run`) y vuelve a por otra. [[08 - Executor framework#8.1 Introducción al executor framework|Ver 8.1 · Introducción al executor framework]]

> [!question] P499 · Ejecutor configurable
> La clase fundamental y flexible provista por la API de Java para implementar un ejecutor mediante un grupo de hilos configurable es `______`

> [!success]- Respuesta
>
> ✅ `ThreadPoolExecutor`
>
> *Por qué:* Implementación base y configurable de los *pools*. [[08 - Executor framework#8.1 Introducción al executor framework|Ver 8.1 · Introducción al executor framework]]

> [!question] P500 · Tarea con resultado
> A diferencia de Runnable, la interfaz funcional introducida para representar tareas asíncronas capaces de retornar un resultado o lanzar una excepción es `______`

> [!success]- Respuesta
>
> ✅ `Callable`
>
> *Por qué:* `Callable<V>` tiene `V call() throws Exception`. [[08 - Executor framework#8.1 Introducción al executor framework|Ver 8.1 · Introducción al executor framework]]

#### Cuestionario 8-2 · 8.2 Executor

> [!question] P501 · Tipo de interfaz Executor
> ¿Qué tipo de interfaz es Executor dentro del ecosistema de concurrencia de Java?
> - a. Es una interfaz genérica que requiere obligatoriamente dos parámetros de tipo para su instanciación.
> - b. Es una interfaz funcional que define un único método abstracto para la ejecución de tareas.
> - c. Es una interfaz de marcado (marker interface) sin ningún método declarado.
> - d. Es una clase abstracta que implementa la gestión completa de hilos del sistema operativo.

> [!success]- Respuesta
>
> - b. ✅ Es una interfaz funcional que define un único método abstracto para la ejecución de tareas.
>
> *Por qué:* Es una interfaz funcional con un único método abstracto, `execute(Runnable)`. [[08 - Executor framework#8.2 Executor|Ver 8.2 · Executor]]

> [!question] P502 · Firma de Executor
> ¿Cuál es la firma exacta del único método declarado en la interfaz Executor?
> - a. boolean execute(Callable command)
> - b. void submit(Runnable command)
> - c. void execute(Runnable command)
> - d. Future execute(Runnable command)

> [!success]- Respuesta
>
> - c. ✅ void execute(Runnable command)
>
> *Por qué:* `void execute(Runnable command)`. `submit` es de `ExecutorService` y devuelve `Future`. [[08 - Executor framework#8.2 Executor|Ver 8.2 · Executor]]

> [!question] P503 · execute(null)
> ¿Qué excepción se lanza si se pasa el valor null como argumento al método execute de la interfaz Executor?
> - a. IllegalArgumentException
> - b. NullPointerException
> - c. IllegalStateException
> - d. RejectedExecutionException

> [!success]- Respuesta
>
> - b. ✅ NullPointerException
>
> *Por qué:* Lanza `NullPointerException`. `RejectedExecutionException` es para tareas que no se pueden aceptar. [[08 - Executor framework#8.2 Executor|Ver 8.2 · Executor]]

> [!question] P504 · Executor no basta
> Un equipo de desarrollo necesita supervisar el progreso de una tarea de cómputo en segundo plano, cancelar su ejecución si excede un tiempo límite y obtener el valor resultante. ¿Por qué la interfaz Executor por sí sola es insuficiente para este escenario?
> - a. El método execute bloquea de forma síncrona el hilo llamador hasta que la tarea Runnable finaliza su ejecución.
> - b. La interfaz Executor requiere que los hilos se creen manualmente con new Thread(), impidiendo el seguimiento centralizado.
> - c. Las tareas enviadas a un Executor solo pueden ejecutarse en modo bloqueante mediante cerraduras intrínsecas de objeto.
> - d. La interfaz Executor solo ofrece el método execute(Runnable), el cual no devuelve una referencia para monitorear, cancelar ni obtener resultados de la tarea.

> [!success]- Respuesta
>
> - d. ✅ La interfaz Executor solo ofrece el método execute(Runnable), el cual no devuelve una referencia para monitorear, cancelar ni obtener resultados de la tarea.
>
> *Por qué:* `execute()` devuelve `void`: no hay referencia para seguir, cancelar ni recoger el resultado. Para eso está `submit()` → `Future`. [[08 - Executor framework#8.2 Executor|Ver 8.2 · Executor]]

> [!question] P505 · RejectedExecutionException
> ¿En qué circunstancia el método execute de la interfaz Executor lanza una RejectedExecutionException?
> - a. Cuando el parámetro command recibido es null.
> - b. Cuando el método run() de la tarea lanza una excepción no capturada.
> - c. Cuando el tiempo de ejecución de la tarea supera el límite establecido por el sistema operativo.
> - d. Cuando la tarea no puede ser aceptada para su ejecución, como por ejemplo si el ejecutor ya ha sido terminado.

> [!success]- Respuesta
>
> - d. ✅ Cuando la tarea no puede ser aceptada para su ejecución, como por ejemplo si el ejecutor ya ha sido terminado.
>
> *Por qué:* Cuando la tarea no se puede aceptar, por ejemplo porque el ejecutor está apagado (o saturado). Con `null` sería `NullPointerException`. [[08 - Executor framework#8.2 Executor|Ver 8.2 · Executor]]

> [!question] P506 · Retorno de execute()
> ¿Cuál es el tipo de retorno del método execute en la interfaz Executor y qué implica esto?
> - a. Retorna `Future<?>`, lo que permite cancelar la tarea en cualquier momento.
> - b. Retorna void, lo que impide obtener directamente un resultado o valor de retorno de la tarea enviada.
> - c. Retorna un valor booleano que indica si la tarea se completó con éxito.
> - d. Retorna el identificador del hilo que ejecutará la tarea.

> [!success]- Respuesta
>
> - b. ✅ Retorna void, lo que impide obtener directamente un resultado o valor de retorno de la tarea enviada.
>
> *Por qué:* `void`: no devuelve resultado ni control de la tarea. [[08 - Executor framework#8.2 Executor|Ver 8.2 · Executor]]

> [!question] P507 · shutdownNow()
> ¿Cuáles de las siguientes afirmaciones describen correctamente el comportamiento del método shutdownNow() en una instancia de ExecutorService?
> - a. Intenta interrumpir los hilos del pool que se encuentran ejecutando tareas en ese instante mediante la llamada a interrupt().
> - b. Espera indefinidamente a que todas las tareas en cola y en ejecución completen su trabajo de forma natural antes de retornar.
> - c. Rechaza inmediatamente el procesamiento de cualquier nueva tarea enviada al ejecutor.
> - d. Retorna una lista `List<Runnable>` con las tareas que permanecían en la cola de trabajo y no llegaron a ejecutarse.

> [!success]- Respuesta
>
> - a. ✅ Intenta interrumpir los hilos del pool que se encuentran ejecutando tareas en ese instante mediante la llamada a interrupt().
> - c. ✅ Rechaza inmediatamente el procesamiento de cualquier nueva tarea enviada al ejecutor.
> - d. ✅ Retorna una lista `List<Runnable>` con las tareas que permanecían en la cola de trabajo y no llegaron a ejecutarse.
>
> *Por qué:* Rechaza nuevas tareas, interrumpe con `interrupt()` a los hilos que están trabajando y devuelve `List<Runnable>` con las que seguían en cola. No espera (b falsa: eso lo hace `awaitTermination()`). [[08 - Executor framework#8.2 Executor|Ver 8.2 · Executor]]

> [!question] P508 · Resultados con Executor
> Respecto a la obtención de resultados, ¿cuál es una limitación fundamental derivada del uso exclusivo de la interfaz Executor?
> - a. Exige el uso de variables globales volátiles de manera obligatoria en todas las tareas.
> - b. Solo admite objetos Runnable, cuyo método run() no devuelve ningún valor.
> - c. Convierte todos los valores devueltos en objetos Future no leíbles.
> - d. Obliga a que todas las tareas devuelvan un valor de tipo String sin excepción.

> [!success]- Respuesta
>
> - b. ✅ Solo admite objetos Runnable, cuyo método run() no devuelve ningún valor.
>
> *Por qué:* Solo acepta `Runnable`, cuyo `run()` no devuelve nada. [[08 - Executor framework#8.2 Executor|Ver 8.2 · Executor]]

> [!question] P509 · Estado de las tareas
> ¿Qué problema presenta la interfaz Executor en relación con el seguimiento del estado de las tareas enviadas?
> - a. Genera archivos de depuración masivos en el sistema de archivos al ejecutar cada tarea.
> - b. Bloquea el hilo principal si se intenta consultar el estado de una tarea activa.
> - c. No ofrece métodos para verificar si una tarea está en ejecución, ha finalizado o ha sido cancelada.
> - d. Cancela automáticamente cualquier tarea que permanezca en ejecución más de un segundo.

> [!success]- Respuesta
>
> - c. ✅ No ofrece métodos para verificar si una tarea está en ejecución, ha finalizado o ha sido cancelada.
>
> *Por qué:* No ofrece forma de saber si una tarea está en marcha, terminada o cancelada. [[08 - Executor framework#8.2 Executor|Ver 8.2 · Executor]]

> [!question] P510 · Cola ilimitada con 4 hilos
> Un ThreadPoolExecutor tiene configurado un corePoolSize de 4, un maximumPoolSize de 10 y una workQueue basada en LinkedBlockingQueue no acotada (sin límite de capacidad). Si actualmente hay 4 hilos activos ejecutando tareas e ingresan 20 tareas adicionales simultáneamente, ¿cuál será el comportamiento del ejecutor?
> - a. Rechazará las 20 tareas lanzando una RejectedExecutionException por saturación del núcleo.
> - b. Creará 6 hilos adicionales para alcanzar el maximumPoolSize de 10 hilos y encolará las 14 tareas restantes.
> - c. Encolará las 20 tareas en la workQueue y mantendrá el número de hilos activos en 4.
> - d. Reducirá el corePoolSize a 0 e iniciará hilos temporales mediante SynchronousQueue.

> [!success]- Respuesta
>
> - c. ✅ Encolará las 20 tareas en la workQueue y mantendrá el número de hilos activos en 4.
>
> *Por qué:* Con la cola ilimitada nunca se llena, así que no se crean hilos por encima de `corePoolSize`: las 20 tareas esperan en la cola y siguen 4 hilos. [[08 - Executor framework#8.2 Executor|Ver 8.2 · Executor]]

> [!question] P511 · Colecciones de tareas
> ¿Cómo gestiona la interfaz Executor la ejecución conjunta de colecciones de tareas?
> - a. No proporciona soporte directo para gestionar colecciones de tareas, obligando a implementar dicha lógica manualmente.
> - b. Agrupa automáticamente las tareas recibidas en un único objeto Callable antes de ejecutarlas.
> - c. Lanza una excepción si se intenta enviar más de una tarea por segundo.
> - d. Proporciona el método executeAll(`Collection<Runnable>` tasks) para procesar lotes de forma automática.

> [!success]- Respuesta
>
> - a. ✅ No proporciona soporte directo para gestionar colecciones de tareas, obligando a implementar dicha lógica manualmente.
>
> *Por qué:* `Executor` no tiene soporte para lotes; `invokeAll`/`invokeAny` son de `ExecutorService`. [[08 - Executor framework#8.2 Executor|Ver 8.2 · Executor]]

> [!question] P512 · Ciclo de vida en Executor
> En lo que respecta al ciclo de vida del ejecutor, ¿cuál es una limitación severa de la interfaz Executor?
> - a. Requiere llamar a System.gc() tras la ejecución de cada tarea para evitar la saturación de memoria.
> - b. Carece de un método estándar para detener o finalizar el ejecutor y liberar sus recursos y hilos asociados.
> - c. Finaliza los hilos del sistema operativo de forma abrupta utilizando Thread.stop().
> - d. Cierra la máquina virtual de Java (JVM) automáticamente tras procesar la primera tarea.

> [!success]- Respuesta
>
> - b. ✅ Carece de un método estándar para detener o finalizar el ejecutor y liberar sus recursos y hilos asociados.
>
> *Por qué:* No tiene ningún método para apagar el ejecutor y liberar sus hilos. [[08 - Executor framework#8.2 Executor|Ver 8.2 · Executor]]

> [!question] P513 · Executor y ExecutorService
> ¿Qué relación jerárquica existe entre las interfaces Executor y ExecutorService?
> - a. Executor es una subinterfaz que extiende a ExecutorService para simplificar la API.
> - b. Son dos interfaces independientes que no comparten ninguna relación de herencia.
> - c. ExecutorService es una subinterfaz que extiende a Executor, añadiendo métodos para el control del ciclo de vida y gestión avanzada de tareas.
> - d. ExecutorService es una clase concreta que implementa los métodos estáticos de Executor.

> [!success]- Respuesta
>
> - c. ✅ ExecutorService es una subinterfaz que extiende a Executor, añadiendo métodos para el control del ciclo de vida y gestión avanzada de tareas.
>
> *Por qué:* `ExecutorService extends Executor` y añade ciclo de vida (`shutdown`...) y gestión de tareas (`submit`, `invokeAll`...). [[08 - Executor framework#8.2 Executor|Ver 8.2 · Executor]]

> [!question] P514 · Riesgos de Executors
> ¿Cuáles de las siguientes situaciones representan riesgos reales de estabilidad al utilizar los métodos estáticos factoría de la clase Executors en entornos de producción?
> - a. Executors.newFixedThreadPool() utiliza internamente una LinkedBlockingQueue no acotada, lo que puede provocar un error OutOfMemoryError si los productores superan a los consumidores.
> - b. Executors.newCachedThreadPool() establece un maximumPoolSize de Integer.MAX_VALUE, pudiendo agotar los hilos del sistema operativo ante ráfagas masivas de peticiones.
> - c. Executors.newSingleThreadExecutor() garantiza el orden secuencial de ejecución pero comparte el riesgo de desbordamiento de memoria por el uso de una cola sin límite.
> - d. Executors.newFixedThreadPool() destruye e instancia hilos continuamente tras cada tarea ejecutada, elevando la sobrecarga de cambio de contexto.

> [!success]- Respuesta
>
> - a. ✅ Executors.newFixedThreadPool() utiliza internamente una LinkedBlockingQueue no acotada, lo que puede provocar un error OutOfMemoryError si los productores superan a los consumidores.
> - b. ✅ Executors.newCachedThreadPool() establece un maximumPoolSize de Integer.MAX_VALUE, pudiendo agotar los hilos del sistema operativo ante ráfagas masivas de peticiones.
> - c. ✅ Executors.newSingleThreadExecutor() garantiza el orden secuencial de ejecución pero comparte el riesgo de desbordamiento de memoria por el uso de una cola sin límite.
>
> *Por qué:* `newFixedThreadPool` y `newSingleThreadExecutor` usan una `LinkedBlockingQueue` sin límite (riesgo de OOM) y `newCachedThreadPool` admite `Integer.MAX_VALUE` hilos. La d es falsa: el *pool* fijo reutiliza sus hilos. [[08 - Executor framework#8.2 Executor|Ver 8.2 · Executor]]

> [!question] P515 · Propósito de Executor
> ¿Cuál es el propósito principal de la interfaz Executor dentro del Executor framework?
> - a. Proporcionar un mecanismo para la ejecución sincrónica obligatoria de tareas en el hilo principal.
> - b. Programar ejecuciones periódicas de tareas con retardos de tiempo fijos.
> - c. Reemplazar el uso de memoria heap por memoria de pila nativa en las tareas concurrentes.
> - d. Definir un contrato común para abstraer y desacoplar la definición de una tarea de su ejecución.

> [!success]- Respuesta
>
> - d. ✅ Definir un contrato común para abstraer y desacoplar la definición de una tarea de su ejecución.
>
> *Por qué:* Un contrato común que separa la definición de la tarea de su ejecución. [[08 - Executor framework#8.2 Executor|Ver 8.2 · Executor]]

> [!question] P516 · Implementar Executor
> Si una clase implementa directamente la interfaz Executor, ¿qué método está obligada a implementar?
> - a. shutdown()
> - b. execute(Runnable command)
> - c. run()
> - d. submit(Callable task)

> [!success]- Respuesta
>
> - b. ✅ execute(Runnable command)
>
> *Por qué:* Solo `execute(Runnable command)`. [[08 - Executor framework#8.2 Executor|Ver 8.2 · Executor]]

> [!question] P517 · Ejecutores concretos
> ¿Cómo se estructuran los tipos de ejecutores concretos en Java respecto a la interfaz Executor?
> - a. Reemplazan los métodos de Executor mediante la implementación obligatoria de AutoCloseable.
> - b. Solo pueden implementar Executor si se configuran para entornos de un solo núcleo de procesador.
> - c. Evitan el uso de Executor heredando únicamente de la clase java.lang.Thread.
> - d. Implementan directa o indirectamente la interfaz Executor a través de la jerarquía de herencia.

> [!success]- Respuesta
>
> - d. ✅ Implementan directa o indirectamente la interfaz Executor a través de la jerarquía de herencia.
>
> *Por qué:* Todos implementan `Executor` directa o indirectamente (`ExecutorService` → `AbstractExecutorService` → `ThreadPoolExecutor`...). [[08 - Executor framework#8.2 Executor|Ver 8.2 · Executor]]

> [!question] P518 · Cancelar con execute()
> ¿Por qué el método execute de la interfaz Executor no permite cancelar una tarea que se encuentra en ejecución?
> - a. Porque la llamada a execute bloquea la aplicación hasta que la tarea finaliza por completo.
> - b. Porque las tareas Runnable se eliminan de la memoria inmediatamente al invocar el método.
> - c. Porque no devuelve ninguna referencia de control (como un Future) que permita interactuar con la tarea tras ser enviada.
> - d. Porque el sistema operativo prohíbe la cancelación de tareas enviadas a través de interfaces funcionales.

> [!success]- Respuesta
>
> - c. ✅ Porque no devuelve ninguna referencia de control (como un Future) que permita interactuar con la tarea tras ser enviada.
>
> *Por qué:* No devuelve ningún `Future` ni referencia con la que actuar sobre la tarea. [[08 - Executor framework#8.2 Executor|Ver 8.2 · Executor]]

> [!question] P519 · Executor sin cerrar
> Si una aplicación utiliza únicamente una referencia de tipo Executor para gestionar hilos y no finaliza de forma explícita, ¿cuál es la consecuencia técnica principal?
> - a. Se lanza inmediatamente una excepción de tipo OutOfMemoryError al cabo de un minuto.
> - b. La aplicación puede no terminar nunca, ya que los hilos no demonio creados por el ejecutor continuarán vivos esperando tareas.
> - c. La JVM destruye los hilos de inmediato al no detectar llamadas a métodos de refresco.
> - d. El compilador rechaza el código por no incluir un bloque try-with-resources obligatorio.

> [!success]- Respuesta
>
> - b. ✅ La aplicación puede no terminar nunca, ya que los hilos no demonio creados por el ejecutor continuarán vivos esperando tareas.
>
> *Por qué:* Los hilos del *pool* no son daemon y siguen esperando tareas: la aplicación puede no terminar nunca. [[08 - Executor framework#8.2 Executor|Ver 8.2 · Executor]]

> [!question] P520 · Excepciones comprobadas
> ¿Cuál es la causa sintáctica por la que Executor no facilita el reenvío de excepciones comprobadas (checked exceptions) producidas dentro de la tarea?
> - a. El método run() de la interfaz Runnable no declara la cláusula throws Exception en su firma.
> - b. Las interfaces funcionales en Java tienen prohibido el uso de bloques try-catch.
> - c. El método execute() captura y elimina silenciosamente todas las excepciones del sistema.
> - d. La interfaz Executor obliga a empaquetar todas las excepciones dentro de un NullPointerException.

> [!success]- Respuesta
>
> - a. ✅ El método run() de la interfaz Runnable no declara la cláusula throws Exception en su firma.
>
> *Por qué:* `run()` no declara `throws`, así que no puede lanzarlas hacia fuera. [[08 - Executor framework#8.2 Executor|Ver 8.2 · Executor]]

> [!question] P521 · Esperar a un grupo con Executor
> ¿Qué debe hacer un desarrollador si utiliza únicamente la interfaz Executor y necesita esperar a que un grupo de tareas finalice?
> - a. Debe pasar la lista de tareas en un arreglo mediante execute(Runnable[] commands).
> - b. Debe invocar el método executeSync() presente en la interfaz Executor.
> - c. Debe implementar manualmente la lógica de sincronización y control para rastrear la finalización de cada tarea.
> - d. Debe llamar al método estático Executor.waitAll().

> [!success]- Respuesta
>
> - c. ✅ Debe implementar manualmente la lógica de sincronización y control para rastrear la finalización de cada tarea.
>
> *Por qué:* Hay que programar a mano la sincronización (latch, contadores...), porque `Executor` no lo ofrece. [[08 - Executor framework#8.2 Executor|Ver 8.2 · Executor]]

> [!question] P522 · Afirmación correcta
> ¿Cuál de las siguientes afirmaciones sobre la interfaz Executor es correcta?
> - a. Permite la ejecución de tareas mediante objetos de tipo Callable de forma nativa.
> - b. Ofrece un mecanismo básico y acotado cuya simplicidad fue superada por ExecutorService para la gestión avanzada de concurrencia.
> - c. Fue introducida en Java 19 para sustituir completamente a ThreadPoolExecutor.
> - d. Garantiza que las tareas siempre se ejecuten en orden estricto LIFO (Last In, First Out).

> [!success]- Respuesta
>
> - b. ✅ Ofrece un mecanismo básico y acotado cuya simplicidad fue superada por ExecutorService para la gestión avanzada de concurrencia.
>
> *Por qué:* `Executor` es básico y `ExecutorService` lo amplía. No admite `Callable`, no es de Java 19 y no garantiza orden LIFO. [[08 - Executor framework#8.2 Executor|Ver 8.2 · Executor]]

> [!question] P523 · Patrón Command
> ¿Por qué se considera que Executor aplica el patrón de diseño Command?
> - a. Porque encapsula la petición de ejecución en un objeto Runnable (el comando), separándola de la infraestructura que la ejecuta.
> - b. Porque hereda de la clase java.lang.ProcessBuilder para ejecutar procesos nativos.
> - c. Porque obliga a implementar métodos de desfaire (undo) para cada tarea ejecutada.
> - d. Porque requiere el uso de comandos de consola del sistema operativo para instanciar hilos.

> [!success]- Respuesta
>
> - a. ✅ Porque encapsula la petición de ejecución en un objeto Runnable (el comando), separándola de la infraestructura que la ejecuta.
>
> *Por qué:* La petición va encapsulada en un objeto `Runnable` (el comando), separada de quien la ejecuta. [[08 - Executor framework#8.2 Executor|Ver 8.2 · Executor]]

> [!question] P524 · Finalización Executor vs ExecutorService
> ¿En qué se diferencia el manejo de la finalización entre la interfaz base Executor y la subinterfaz ExecutorService?
> - a. Executor detiene los hilos automáticamente tras 60 segundos de inactividad, mientras que ExecutorService exige detención manual.
> - b. No existe ninguna diferencia; ambas interfaces poseen los mismos métodos de apagado.
> - c. Executor no contiene ningún método para iniciar el cierre, mientras que ExecutorService incluye métodos como shutdown() y shutdownNow().
> - d. Executor se apaga llamando a close(), mientras que ExecutorService se apaga mediante dispose().

> [!success]- Respuesta
>
> - c. ✅ Executor no contiene ningún método para iniciar el cierre, mientras que ExecutorService incluye métodos como shutdown() y shutdownNow().
>
> *Por qué:* `Executor` no tiene métodos de cierre; `ExecutorService` tiene `shutdown()`, `shutdownNow()`, `awaitTermination()`... [[08 - Executor framework#8.2 Executor|Ver 8.2 · Executor]]

> [!question] P525 · Método de Executor
> Dentro del Executor framework, la interfaz funcional básica Executor abstrae la ejecución de tareas asíncronas a través de su único método denominado `______` , el cual recibe un objeto de tipo Runnable y no devuelve ningún valor.

> [!success]- Respuesta
>
> ✅ `execute`
>
> *Por qué:* `void execute(Runnable command)`. [[08 - Executor framework#8.2 Executor|Ver 8.2 · Executor]]

> [!question] P526 · Tarea rechazada
> Cuando se invoca el método execute sobre un objeto Executor que ya ha sido finalizado o cuya capacidad para aceptar más trabajo se encuentra agotada, el ejecutor rechaza la tarea lanzando la excepción no comprobada `______`

> [!success]- Respuesta
>
> ✅ `RejectedExecutionException`
>
> *Por qué:* Excepción no comprobada. [[08 - Executor framework#8.2 Executor|Ver 8.2 · Executor]]

> [!question] P527 · Retorno de run()
> La interfaz Executor solo admite el envío de tareas representadas por objetos Runnable, cuyo método run() devuelve un valor de tipo `______` y no permite lanzar excepciones comprobadas directamente al hilo llamador.

> [!success]- Respuesta
>
> ✅ `void`
>
> *Por qué:* No devuelve nada ni lanza excepciones comprobadas. [[08 - Executor framework#8.2 Executor|Ver 8.2 · Executor]]

> [!question] P528 · close() desde Java 19
> Desde Java 19, al utilizar un ExecutorService dentro de un bloque try-with-resources, el método close() invocado automáticamente ejecuta primero shutdown() y posteriormente el método `______` fijando un tiempo de espera predeterminado de 1 día.

> [!success]- Respuesta
>
> ✅ `awaitTermination()`
>
> *Por qué:* `close()` hace `shutdown()` y luego `awaitTermination(1L, TimeUnit.DAYS)`. [[08 - Executor framework#8.2 Executor|Ver 8.2 · Executor]]

#### Cuestionario 8-3 · 8.3 ThreadPoolExecutor

> [!question] P529 · Clase base de los ejecutores
> ¿De qué clase abstracta descienden directamente todas las clases que representan ejecutores en Java, garantizando el cumplimiento de la interfaz ExecutorService?
> - a. ThreadPoolExecutor
> - b. AbstractExecutorService
> - c. Executors
> - d. ScheduledThreadPoolExecutor

> [!success]- Respuesta
>
> - b. ✅ AbstractExecutorService
>
> *Por qué:* `AbstractExecutorService` implementa `ExecutorService` y de ella heredan `ThreadPoolExecutor` y compañía. [[08 - Executor framework#8.3 ThreadPoolExecutor|Ver 8.3 · ThreadPoolExecutor]]

> [!question] P530 · Fase 1 (< corePoolSize)
> Durante la Fase 1 del algoritmo de decisión de ThreadPoolExecutor, ¿qué ocurre cuando llega una nueva tarea y el número actual de hilos es menor que corePoolSize?
> - a. La tarea se inserta en la workQueue hasta que el pool decida iniciar un hilo trabajador.
> - b. Se asigna la tarea a un hilo inactivo si existe uno disponible antes de crear un nuevo hilo.
> - c. Se crea siempre un nuevo hilo para procesar la tarea, independientemente de si existen hilos inactivos en el pool.
> - d. Se verifica si la cola está llena antes de determinar si se debe incrementar el tamaño del pool.

> [!success]- Respuesta
>
> - c. ✅ Se crea siempre un nuevo hilo para procesar la tarea, independientemente de si existen hilos inactivos en el pool.
>
> *Por qué:* Por debajo de `corePoolSize` siempre se crea un hilo nuevo, aunque haya otros inactivos. [[08 - Executor framework#8.3 ThreadPoolExecutor|Ver 8.3 · ThreadPoolExecutor]]

> [!question] P531 · Cola ilimitada y maximumPoolSize
> Si un ThreadPoolExecutor se configura con un corePoolSize de 5, un maximumPoolSize de 10 y una cola ilimitada como LinkedBlockingQueue, ¿cuándo se crearán hilos por encima de 5?
> - a. Se crearán hilos de desbordamiento en cuanto los 5 hilos centrales estén ocupados procesando tareas.
> - b. Se crearán automáticamente cuando expire el tiempo definido en keepAliveTime.
> - c. Nunca se crearán más de 5 hilos, haciendo irrelevante el parámetro maximumPoolSize.
> - d. Se crearán cuando el número de tareas en la cola supere el valor de corePoolSize.

> [!success]- Respuesta
>
> - c. ✅ Nunca se crearán más de 5 hilos, haciendo irrelevante el parámetro maximumPoolSize.
>
> *Por qué:* Los hilos extra solo se crean cuando la cola está llena; si no tiene límite, nunca se llena y `maximumPoolSize` no sirve de nada. [[08 - Executor framework#8.3 ThreadPoolExecutor|Ver 8.3 · ThreadPoolExecutor]]

> [!question] P532 · Pool a cero hilos
> ¿Qué parámetro o método de ThreadPoolExecutor permite reducir el número de hilos a cero durante periodos prolongados de inactividad?
> - a. setKeepAliveTime(0, TimeUnit.SECONDS)
> - b. preStartCoreThreads()
> - c. setCorePoolSize(0)
> - d. allowCoreThreadTimeOut(true)

> [!success]- Respuesta
>
> - d. ✅ allowCoreThreadTimeOut(true)
>
> *Por qué:* `allowCoreThreadTimeOut(true)` aplica `keepAliveTime` también a los hilos base. [[08 - Executor framework#8.3 ThreadPoolExecutor|Ver 8.3 · ThreadPoolExecutor]]

> [!question] P533 · Setter que NO existe
> En la configuración de parámetros de ThreadPoolExecutor, ¿cuál de los siguientes métodos de modificación (setter) NO existe en su API?
> - a. setQueue(BlockingQueue queue)
> - b. setCorePoolSize(int corePoolSize)
> - c. setMaximumPoolSize(int maximumPoolSize)
> - d. setRejectedExecutionHandler(RejectedExecutionHandler handler)

> [!success]- Respuesta
>
> - a. ✅ setQueue(BlockingQueue queue)
>
> *Por qué:* No hay `setQueue()`: la cola se fija en el constructor. Los otros tres sí existen. [[08 - Executor framework#8.3 ThreadPoolExecutor|Ver 8.3 · ThreadPoolExecutor]]

> [!question] P534 · SynchronousQueue
> ¿Cuál es la característica principal de SynchronousQueue al ser utilizada como workQueue en un ThreadPoolExecutor?
> - a. Almacena las tareas en un array de tamaño fijo mediante un único cerrojo global para alta capacidad.
> - b. Permite encolar un número ilimitado de elementos utilizando nodos dinámicamente enlazados.
> - c. Organiza las tareas en un montículo binario (heap) basándose en la prioridad de entrega de cada Runnable.
> - d. No posee capacidad interna y requiere que la inserción espere a una extracción simultánea por parte de otro hilo.

> [!success]- Respuesta
>
> - d. ✅ No posee capacidad interna y requiere que la inserción espere a una extracción simultánea por parte de otro hilo.
>
> *Por qué:* No tiene capacidad: cada inserción espera a que otro hilo la extraiga (entrega directa). [[08 - Executor framework#8.3 ThreadPoolExecutor|Ver 8.3 · ThreadPoolExecutor]]

> [!question] P535 · LinkedBlockingQueue vs ArrayBlockingQueue
> ¿Qué ventaja de rendimiento ofrece LinkedBlockingQueue frente a ArrayBlockingQueue, y cuál es su contrapartida?
> - a. Evita completamente la generación de basura en memoria pero sufre de cuellos de botella severos por sincronización en hilos.
> - b. Utiliza un único bloqueo para todas las operaciones pero consume menos memoria al preconfigurar el array interno.
> - c. Garantiza un consumo de recursos estrictamente acotado aunque reduce drásticamente el paralelismo de los hilos.
> - d. Ofrece un throughput superior por usar bloqueos separados de cabeza y cola, pero genera mayor presión sobre el Garbage Collector por crear nodos dinámicos.

> [!success]- Respuesta
>
> - d. ✅ Ofrece un throughput superior por usar bloqueos separados de cabeza y cola, pero genera mayor presión sobre el Garbage Collector por crear nodos dinámicos.
>
> *Por qué:* Usa dos cerrojos (cabeza y cola) y da más *throughput*, pero crea nodos y presiona más al recolector de basura. [[08 - Executor framework#8.3 ThreadPoolExecutor|Ver 8.3 · ThreadPoolExecutor]]

> [!question] P536 · ArrayBlockingQueue y fail-fast
> ¿Por qué ArrayBlockingQueue es la opción recomendada para sistemas que requieren límites estrictos de recursos (política 'fail-fast')?
> - a. Porque nunca rechaza tareas al expandir automáticamente el tamaño del array según la demanda.
> - b. Porque está respaldada por un array de tamaño fijo, es predecible en memoria y no genera basura por asignación de nodos.
> - c. Porque utiliza dos bloqueos independientes (putLock y takeLock) que previenen la saturación del sistema.
> - d. Porque transfiere las tareas directamente a los hilos de desbordamiento sin requerir tiempos de espera.

> [!success]- Respuesta
>
> - b. ✅ Porque está respaldada por un array de tamaño fijo, es predecible en memoria y no genera basura por asignación de nodos.
>
> *Por qué:* Usa un array de tamaño fijo, con memoria predecible y sin crear nodos; al llenarse se rechaza la tarea enseguida. [[08 - Executor framework#8.3 ThreadPoolExecutor|Ver 8.3 · ThreadPoolExecutor]]

> [!question] P537 · getTaskCount()
> ¿Qué mide exactamente el método informativo getTaskCount() de un ThreadPoolExecutor?
> - a. La suma exclusiva de las tareas que están ejecutándose activamente en este instante.
> - b. Únicamente la cantidad de tareas que han finalizado su ejecución con éxito.
> - c. El número total de tareas que se han enviado al ejecutor, incluyendo las completadas, en ejecución y en cola.
> - d. El número de tareas que se encuentran actualmente esperando dentro de la workQueue.

> [!success]- Respuesta
>
> - c. ✅ El número total de tareas que se han enviado al ejecutor, incluyendo las completadas, en ejecución y en cola.
>
> *Por qué:* Total aproximado de tareas enviadas: completadas, en ejecución y en cola. [[08 - Executor framework#8.3 ThreadPoolExecutor|Ver 8.3 · ThreadPoolExecutor]]

> [!question] P538 · getLargestPoolSize()
> ¿Qué métrica proporciona el método getLargestPoolSize() en un ThreadPoolExecutor?
> - a. El límite máximo configurado en el parámetro maximumPoolSize.
> - b. El número máximo de hilos que han existido simultáneamente en el pool en un momento dado desde su creación.
> - c. El número actual de hilos vivos (activos e inactivos) presentes en el ejecutor.
> - d. La cantidad máxima de tareas que han llegado a acumularse simultáneamente en la cola de trabajo.

> [!success]- Respuesta
>
> - b. ✅ El número máximo de hilos que han existido simultáneamente en el pool en un momento dado desde su creación.
>
> *Por qué:* El máximo de hilos que ha habido a la vez desde que se creó el *pool*. [[08 - Executor framework#8.3 ThreadPoolExecutor|Ver 8.3 · ThreadPoolExecutor]]

> [!question] P539 · Riesgo de newFixedThreadPool
> ¿Qué riesgo severo de producción conlleva el uso del método factoría Executors.newFixedThreadPool(int nThreads)?
> - a. Riesgo de agotamiento de hilos del sistema operativo al intentar crear infinitos hilos ante picos de tráfico.
> - b. Riesgo de bloqueo por cerrojo único (deadlock) al ejecutar tareas en un solo hilo de forma secuencial.
> - c. Riesgo de descarte silencioso de tareas debido a una política DiscardPolicy configurada por defecto.
> - d. Riesgo de OutOfMemoryError (OOM) si los productores envían tareas más rápido de lo que los consumidores las procesan, debido a su LinkedBlockingQueue ilimitada.

> [!success]- Respuesta
>
> - d. ✅ Riesgo de OutOfMemoryError (OOM) si los productores envían tareas más rápido de lo que los consumidores las procesan, debido a su LinkedBlockingQueue ilimitada.
>
> *Por qué:* Su `LinkedBlockingQueue` no tiene límite: si llegan tareas más rápido de lo que se procesan, la cola crece hasta un `OutOfMemoryError`. [[08 - Executor framework#8.3 ThreadPoolExecutor|Ver 8.3 · ThreadPoolExecutor]]

> [!question] P540 · Configuración de newCachedThreadPool
> ¿Cuál es la configuración subyacente de parámetros que define a Executors.newCachedThreadPool()?
> - a. corePoolSize = 1, maximumPoolSize = 1, keepAliveTime = 0s, LinkedBlockingQueue
> - b. corePoolSize = n, maximumPoolSize = n, keepAliveTime = 0s, LinkedBlockingQueue
> - c. corePoolSize = 0, maximumPoolSize = Integer.MAX_VALUE, keepAliveTime = 60s, SynchronousQueue
> - d. corePoolSize = n, maximumPoolSize = Integer.MAX_VALUE, keepAliveTime = 10s, ArrayBlockingQueue

> [!success]- Respuesta
>
> - c. ✅ corePoolSize = 0, maximumPoolSize = Integer.MAX_VALUE, keepAliveTime = 60s, SynchronousQueue
>
> *Por qué:* Core 0, máximo `Integer.MAX_VALUE`, *keep-alive* de 60 s y `SynchronousQueue`. [[08 - Executor framework#8.3 ThreadPoolExecutor|Ver 8.3 · ThreadPoolExecutor]]

> [!question] P541 · Métodos para métricas
> ¿Qué métodos protejidos de ThreadPoolExecutor se pueden sobrescribir para recopilar métricas precisas y tiempos de ejecución (por ejemplo, para telemetría)?
> - a. execute y submit
> - b. preStartCoreThreads y allowCoreThreadTimeOut
> - c. getTaskCount y getCompletedTaskCount
> - d. beforeExecute y afterExecute

> [!success]- Respuesta
>
> - d. ✅ beforeExecute y afterExecute
>
> *Por qué:* `beforeExecute()` y `afterExecute()` son los *hooks* protegidos para sobrescribir. [[08 - Executor framework#8.3 ThreadPoolExecutor|Ver 8.3 · ThreadPoolExecutor]]

> [!question] P542 · Evitar Executors en producción
> ¿Por qué las guías de optimización y mejores prácticas en entornos de producción recomiendan evitar la clase utilidad Executors?
> - a. Porque incrementa significativamente la latencia de las llamadas al sistema (syscalls) en comparación con ThreadPoolExecutor.
> - b. Porque Executors no permite asignar hilos a tareas de tipo Runnable.
> - c. Porque las instancias creadas con Executors no implementan la interfaz ExecutorService.
> - d. Porque sus configuraciones predefinidas usan colas ilimitadas o un número máximo de hilos ilimitado, lo que puede comprometer la estabilidad del sistema.

> [!success]- Respuesta
>
> - d. ✅ Porque sus configuraciones predefinidas usan colas ilimitadas o un número máximo de hilos ilimitado, lo que puede comprometer la estabilidad del sistema.
>
> *Por qué:* Sus configuraciones usan colas sin límite o hilos sin límite, lo que compromete la estabilidad. [[08 - Executor framework#8.3 ThreadPoolExecutor|Ver 8.3 · ThreadPoolExecutor]]

> [!question] P543 · Política de rechazo por defecto
> Si no se proporciona un manejador de rechazo al instanciar ThreadPoolExecutor, ¿cuál es el comportamiento predeterminado ante una saturación de tareas?
> - a. Se utiliza DiscardPolicy, que descarta la tarea de forma silenciosa sin generar errores.
> - b. Se utiliza AbortPolicy, la cual simplemente lanza una excepción de tipo RejectedExecutionException.
> - c. Se activa CallerRunsPolicy para ejecutar la tarea en el hilo que la envió.
> - d. Se invoca DiscardOldestPolicy para eliminar la tarea más antigua presente en la cola.

> [!success]- Respuesta
>
> - b. ✅ Se utiliza AbortPolicy, la cual simplemente lanza una excepción de tipo RejectedExecutionException.
>
> *Por qué:* `AbortPolicy`: lanza `RejectedExecutionException`. [[08 - Executor framework#8.3 ThreadPoolExecutor|Ver 8.3 · ThreadPoolExecutor]]

> [!question] P544 · Fase 4
> En el flujo de decisión de un ThreadPoolExecutor, ¿cuál es la Fase 4 y cuándo se alcanza?
> - a. Es la fase de reducción elástica; se alcanza cuando finaliza el tiempo de keepAliveTime en hilos inactivos.
> - b. Es la fase de encolamiento; se alcanza cuando el número de hilos es igual a corePoolSize.
> - c. Es la fase de rechazo; se alcanza si la cola de trabajo está completamente llena y el número de hilos ya ha alcanzado el valor de maximumPoolSize.
> - d. Es la fase de expansión máxima; se alcanza cuando la cola se vacía por completo.

> [!success]- Respuesta
>
> - c. ✅ Es la fase de rechazo; se alcanza si la cola de trabajo está completamente llena y el número de hilos ya ha alcanzado el valor de maximumPoolSize.
>
> *Por qué:* Rechazo: la cola está llena y ya hay `maximumPoolSize` hilos. [[08 - Executor framework#8.3 ThreadPoolExecutor|Ver 8.3 · ThreadPoolExecutor]]

> [!question] P545 · Sin threadFactory
> ¿Qué ocurre si no se especifica una factoría de hilos (threadFactory) al construir un ThreadPoolExecutor?
> - a. Se utiliza la factoría por defecto proporcionada por Executors.defaultThreadFactory().
> - b. No se podrán crear hilos de desbordamiento por encima de corePoolSize.
> - c. Los hilos se crearán como hilos de tipo daemon de forma automática.
> - d. El ejecutor lanzará una excepción IllegalArgumentException en tiempo de instanciación.

> [!success]- Respuesta
>
> - a. ✅ Se utiliza la factoría por defecto proporcionada por Executors.defaultThreadFactory().
>
> *Por qué:* Se usa `Executors.defaultThreadFactory()`, que crea hilos no daemon con prioridad normal. [[08 - Executor framework#8.3 ThreadPoolExecutor|Ver 8.3 · ThreadPoolExecutor]]

> [!question] P546 · Pool para tareas CPU-bound
> Un sistema ejecuta tareas intensivas de cálculo (CPU-bound). Siguiendo las recomendaciones de configuración, ¿cuál es el tamaño ideal sugerido para el pool de hilos?
> - a. Número de núcleos procesadores disponibles + 1
> - b. Un valor ilimitado gestionado dinámicamente mediante SynchronousQueue.
> - c. El doble del número de núcleos procesadores para maximizar el paralelismo.
> - d. Exactamente 1 hilo central para evitar de forma absoluta la contención de contexto.

> [!success]- Respuesta
>
> - a. ✅ Número de núcleos procesadores disponibles + 1
>
> *Por qué:* Núcleos + 1: aprovecha todos los núcleos y uno extra cubre pausas ocasionales. [[08 - Executor framework#8.3 ThreadPoolExecutor|Ver 8.3 · ThreadPoolExecutor]]

> [!question] P547 · maximumPoolSize como último recurso
> ¿Cuál es la principal razón por la cual el parámetro maximumPoolSize se considera el 'último recurso' y no el primero en el algoritmo de ThreadPoolExecutor?
> - a. Porque sólo se activa si la política de rechazo configurada es CallerRunsPolicy.
> - b. Porque exige una llamada explícita al método preStartAllCoreThreads() para poder utilizarse.
> - c. Porque el ejecutor prefiere siempre encolar las tareas en la workQueue antes de decidir crear hilos de desbordamiento.
> - d. Porque solo se consulta cuando los hilos inactivos superan el tiempo fijado por keepAliveTime.

> [!success]- Respuesta
>
> - c. ✅ Porque el ejecutor prefiere siempre encolar las tareas en la workQueue antes de decidir crear hilos de desbordamiento.
>
> *Por qué:* El ejecutor siempre intenta encolar antes de crear hilos de desbordamiento. [[08 - Executor framework#8.3 ThreadPoolExecutor|Ver 8.3 · ThreadPoolExecutor]]

> [!question] P548 · Hilos permanentes
> En la configuración de un ThreadPoolExecutor, el parámetro `______` define la cantidad mínima de hilos que se mantienen permanentemente en el pool, incluso si están inactivos.

> [!success]- Respuesta
>
> ✅ `corePoolSize`
>
> *Por qué:* Hilos base que se mantienen aunque estén inactivos. [[08 - Executor framework#8.3 ThreadPoolExecutor|Ver 8.3 · ThreadPoolExecutor]]

> [!question] P549 · Parámetro inútil con cola ilimitada
> Cuando un ThreadPoolExecutor utiliza una cola no acotada como LinkedBlockingQueue, el parámetro `______` pierde su efectividad práctica debido a que la cola jamás se saturará para activar la creación de hilos adicionales.

> [!success]- Respuesta
>
> ✅ `maximumPoolSize`
>
> *Por qué:* La cola nunca se llena, así que nunca se crean hilos extra. [[08 - Executor framework#8.3 ThreadPoolExecutor|Ver 8.3 · ThreadPoolExecutor]]

> [!question] P550 · Fase 3
> Dentro del algoritmo de decisión de un ThreadPoolExecutor, la creación de hilos de desbordamiento por encima de corePoolSize únicamente se desencadena durante la Fase 3 cuando la cola de trabajo se encuentra `______`

> [!success]- Respuesta
>
> ✅ **llena**
>
> *Por qué:* Solo se crean hilos por encima de `corePoolSize` si la cola está llena. [[08 - Executor framework#8.3 ThreadPoolExecutor|Ver 8.3 · ThreadPoolExecutor]]

> [!question] P551 · Eliminar hilos base
> Para permitir que un ThreadPoolExecutor elimine también los hilos base tras un periodo de inactividad keepAliveTime y reduzca el pool a cero, se debe invocar el método `______` pasando true como argumento.

> [!success]- Respuesta
>
> ✅ `allowCoreThreadTimeOut()`
>
> *Por qué:* `allowCoreThreadTimeOut(true)`. [[08 - Executor framework#8.3 ThreadPoolExecutor|Ver 8.3 · ThreadPoolExecutor]]

> [!question] P552 · Cola sin capacidad
> La estructura de datos `______` es una cola sin capacidad de almacenamiento que transfiere tareas de forma directa del productor al consumidor, siendo la opción por defecto en Executors.newCachedThreadPool().

> [!success]- Respuesta
>
> ✅ `SynchronousQueue`
>
> *Por qué:* Entrega directa de productor a consumidor. [[08 - Executor framework#8.3 ThreadPoolExecutor|Ver 8.3 · ThreadPoolExecutor]]

> [!question] P553 · Fallo de newFixedThreadPool
> El principal riesgo operativo en producción al emplear Executors.newFixedThreadPool() radica en que puede provocar un fallo de memoria de tipo `______` si el ritmo de llegada de tareas supera la capacidad de procesamiento.

> [!success]- Respuesta
>
> ✅ `OutOfMemoryError`
>
> *Por qué:* Por la cola sin límite. [[08 - Executor framework#8.3 ThreadPoolExecutor|Ver 8.3 · ThreadPoolExecutor]]

> [!question] P554 · Máximo de newCachedThreadPool
> En el método factoría Executors.newCachedThreadPool(), el parámetro maximumPoolSize se configura por defecto con el valor `______` , lo que puede colapsar el sistema operativo ante ráfagas masivas de peticiones.

> [!success]- Respuesta
>
> ✅ `Integer.MAX_VALUE`
>
> *Por qué:* Prácticamente hilos sin límite. [[08 - Executor framework#8.3 ThreadPoolExecutor|Ver 8.3 · ThreadPoolExecutor]]

> [!question] P555 · Gestor de rechazos
> Cuando un ThreadPoolExecutor no puede aceptar una tarea por estar la cola saturada y haberse alcanzado el número máximo de hilos, la tarea es enviada al gestor que implementa la interfaz `______`

> [!success]- Respuesta
>
> ✅ `RejectedExecutionHandler`
>
> *Por qué:* Recibe las tareas que el ejecutor no puede aceptar. [[08 - Executor framework#8.3 ThreadPoolExecutor|Ver 8.3 · ThreadPoolExecutor]]

> [!question] P556 · Hilos trabajando ahora
> El método informativo `______` permite consultar en tiempo real la cantidad de hilos trabajadores que se encuentran procesando tareas activamente en un ThreadPoolExecutor.

> [!success]- Respuesta
>
> ✅ `getActiveCount()`
>
> *Por qué:* Hilos que están ejecutando tareas en este momento. [[08 - Executor framework#8.3 ThreadPoolExecutor|Ver 8.3 · ThreadPoolExecutor]]

> [!question] P557 · Pico de hilos
> Para obtener el pico máximo de hilos simultáneos que han llegado a coexistir en el pool desde que fue creado el ThreadPoolExecutor, se utiliza el método `______`

> [!success]- Respuesta
>
> ✅ `getLargestPoolSize()`
>
> *Por qué:* Máximo histórico de hilos simultáneos. [[08 - Executor framework#8.3 ThreadPoolExecutor|Ver 8.3 · ThreadPoolExecutor]]

> [!question] P558 · Hook antes de cada tarea
> El método protegido de tipo gancho (hook) denominado `______` puede ser sobrescrito en una subclase de ThreadPoolExecutor para ejecutar lógica personalizada justo antes de iniciar cada tarea.

> [!success]- Respuesta
>
> ✅ `beforeExecute()`
>
> *Por qué:* `beforeExecute(Thread t, Runnable r)`. [[08 - Executor framework#8.3 ThreadPoolExecutor|Ver 8.3 · ThreadPoolExecutor]]

> [!question] P559 · Hook tras cada tarea
> Para capturar excepciones no controladas o registrar métricas tras la finalización de una tarea en un ThreadPoolExecutor, se debe sobrescribir el método protegido `______`

> [!success]- Respuesta
>
> ✅ `afterExecute()`
>
> *Por qué:* `afterExecute(Runnable r, Throwable t)` recibe la excepción si la hubo. [[08 - Executor framework#8.3 ThreadPoolExecutor|Ver 8.3 · ThreadPoolExecutor]]

> [!question] P560 · Clase factoría
> La clase factoría de la biblioteca estándar de Java que ofrece métodos estáticos listos para usar como newFixedThreadPool o newSingleThreadExecutor se llama `______`

> [!success]- Respuesta
>
> ✅ `Executors`
>
> *Por qué:* `newFixedThreadPool`, `newCachedThreadPool`, `newSingleThreadExecutor`... [[08 - Executor framework#8.3 ThreadPoolExecutor|Ver 8.3 · ThreadPoolExecutor]]

> [!question] P561 · Tareas completadas
> El método informativo de ThreadPoolExecutor denominado `______` devuelve la cifra acumulada de todas las tareas que han terminado su ejecución de manera satisfactoria.

> [!success]- Respuesta
>
> ✅ `getCompletedTaskCount()`
>
> *Por qué:* Total acumulado de tareas terminadas. [[08 - Executor framework#8.3 ThreadPoolExecutor|Ver 8.3 · ThreadPoolExecutor]]

> [!question] P562 · Fase 1 aunque haya hilos...
> Durante la Fase 1 del algoritmo de un ThreadPoolExecutor, si la cantidad de hilos actuales es menor a corePoolSize, se creará un hilo nuevo para la tarea recibida aunque existan hilos `______` en el pool.

> [!success]- Respuesta
>
> ✅ **inactivos (ociosos)**
>
> *Por qué:* Por debajo de `corePoolSize` se crea un hilo nuevo aunque otros estén ociosos. [[08 - Executor framework#8.3 ThreadPoolExecutor|Ver 8.3 · ThreadPoolExecutor]]

> [!question] P563 · Configurar los hilos
> Para aplicar configuraciones específicas a los hilos creados por un ejecutor, como asignar nombres personalizados o prioridades, se debe proporcionar una implementación de la interfaz `______`

> [!success]- Respuesta
>
> ✅ `ThreadFactory`
>
> *Por qué:* Permite poner nombre, prioridad, daemon, manejador de excepciones... [[08 - Executor framework#8.3 ThreadPoolExecutor|Ver 8.3 · ThreadPoolExecutor]]

> [!question] P564 · Total de tareas enviadas
> Para calcular la suma global de tareas enviadas a un ThreadPoolExecutor (incluyendo las completadas, las activas y las almacenadas en cola), se debe llamar al método `______`

> [!success]- Respuesta
>
> ✅ `getTaskCount()`
>
> *Por qué:* Completadas + activas + en cola. [[08 - Executor framework#8.3 ThreadPoolExecutor|Ver 8.3 · ThreadPoolExecutor]]

> [!question] P565 · Rechazo por defecto
> Si no se especifica un gestor personalizado al crear un ThreadPoolExecutor, la política por defecto ante la imposibilidad de aceptar una tarea lanzará una excepción de tipo `______`

> [!success]- Respuesta
>
> ✅ `RejectedExecutionException`
>
> *Por qué:* Es lo que hace `AbortPolicy`. [[08 - Executor framework#8.3 ThreadPoolExecutor|Ver 8.3 · ThreadPoolExecutor]]

#### Cuestionario 8-4 · 8.4 Terminación de un ejecutor

> [!question] P566 · Por qué cerrar un ExecutorService
> ¿Por qué es imprescindible finalizar explícitamente un ExecutorService cuando ya no se necesita en una aplicación Java?
> - a. Porque las tareas pendientes en la cola se ejecutan indefinidamente en un bucle infinito.
> - b. Porque los hilos del thread pool permanecen vivos en espera de nuevas tareas, impidiendo que el programa o la JVM finalice.
> - c. Porque se produce un error OutOfMemoryError inmediato en el Heap al quedar las tareas sin ejecutar.
> - d. Porque la JVM destruye automáticamente la pila de memoria del hilo principal si un ExecutorService queda huérfano.

> [!success]- Respuesta
>
> - b. ✅ Porque los hilos del thread pool permanecen vivos en espera de nuevas tareas, impidiendo que el programa o la JVM finalice.
>
> *Por qué:* Sus hilos (no daemon) siguen vivos esperando tareas e impiden que termine la JVM. [[08 - Executor framework#8.4 Terminación de un ejecutor|Ver 8.4 · Terminación de un ejecutor]]

> [!question] P567 · shutdown()
> Cuando se invoca el método shutdown() en un ExecutorService, ¿cuál es el comportamiento exacto con respecto a las tareas?
> - a. Interrumpe inmediatamente todas las tareas en ejecución y descarta las tareas que esperaban en la cola.
> - b. Sigue aceptando nuevas tareas durante un periodo de gracia antes de cerrar los hilos del pool.
> - c. Rechaza nuevas tareas y elimina de la cola las tareas pendientes sin ejecutar las que están en curso.
> - d. Rechaza la recepción de nuevas tareas, pero permite completar tanto las tareas en ejecución como las que están en cola.

> [!success]- Respuesta
>
> - d. ✅ Rechaza la recepción de nuevas tareas, pero permite completar tanto las tareas en ejecución como las que están en cola.
>
> *Por qué:* Rechaza tareas nuevas, pero termina las que están en ejecución y en cola. [[08 - Executor framework#8.4 Terminación de un ejecutor|Ver 8.4 · Terminación de un ejecutor]]

> [!question] P568 · Retorno de shutdownNow()
> ¿Qué devuelve el método shutdownNow() al ser invocado sobre un ejecutor?
> - a. Un valor booleano que indica si todas las tareas en ejecución respondieron con éxito a la interrupción.
> - b. Una lista de objetos Future que contienen los resultados parciales de las tareas interrumpidas.
> - c. Una lista de objetos Runnable con todas las tareas que estaban en la cola esperando a ser ejecutadas.
> - d. El número total de hilos que fueron destruidos inmediatamente por la llamada.

> [!success]- Respuesta
>
> - c. ✅ Una lista de objetos Runnable con todas las tareas que estaban en la cola esperando a ser ejecutadas.
>
> *Por qué:* `List<Runnable>` con las tareas que estaban en cola sin ejecutar. [[08 - Executor framework#8.4 Terminación de un ejecutor|Ver 8.4 · Terminación de un ejecutor]]

> [!question] P569 · Detener tareas activas
> ¿Cómo intenta shutdownNow() detener las tareas que están activamente ejecutándose en los hilos del pool?
> - a. Liberando la memoria nativa asignada al stack del hilo mediante una llamada al sistema operativo.
> - b. Llamando al método interrupt() de cada hilo, dependiendo del carácter cooperativo de las tareas para detenerse.
> - c. Forzando la terminación inmediata del hilo mediante la llamada al método deprecado Thread.stop().
> - d. Lanzando automáticamente una RuntimeException dentro del contexto de ejecución de la tarea.

> [!success]- Respuesta
>
> - b. ✅ Llamando al método interrupt() de cada hilo, dependiendo del carácter cooperativo de las tareas para detenerse.
>
> *Por qué:* Llama a `interrupt()` en cada hilo; la tarea tiene que colaborar para pararse. [[08 - Executor framework#8.4 Terminación de un ejecutor|Ver 8.4 · Terminación de un ejecutor]]

> [!question] P570 · Enviar tras shutdown()
> ¿Qué ocurre si se intenta enviar una tarea mediante execute() o submit() a un ejecutor que ya ha sido apagado con shutdown()?
> - a. Se rechaza la tarea y se lanza una excepción de tipo RejectedExecutionException.
> - b. El hilo llamador se bloquea indefinidamente esperando a que el ejecutor vuelva a estar activo.
> - c. La tarea se almacena en una cola secundaria de la JVM hasta que el ejecutor se vuelva a reiniciar.
> - d. El método retorna silenciosamente un objeto Future nulo sin ejecutar la tarea.

> [!success]- Respuesta
>
> - a. ✅ Se rechaza la tarea y se lanza una excepción de tipo RejectedExecutionException.
>
> *Por qué:* Se rechaza con `RejectedExecutionException`. [[08 - Executor framework#8.4 Terminación de un ejecutor|Ver 8.4 · Terminación de un ejecutor]]

> [!question] P571 · awaitTermination() sin shutdown()
> ¿Qué sucede si se llama al método awaitTermination(timeout, unit) SIN haber invocado previamente shutdown() ni shutdownNow()?
> - a. Bloquea el hilo llamador hasta que el Garbage Collector elimine el ejecutor de la memoria Heap.
> - b. Inicia implícitamente un shutdown() automático con el tiempo límite especificado.
> - c. Lanza inmediatamente una excepción IllegalStateException señalando que el ejecutor está activo.
> - d. El método retorna inmediatamente sin tener ningún efecto práctico.

> [!success]- Respuesta
>
> - d. ✅ El método retorna inmediatamente sin tener ningún efecto práctico.
>
> *Por qué:* Según los apuntes, retorna inmediatamente sin tener efecto. (Ojo: en la API real espera el tiempo indicado y devuelve `false`; en el test responde lo de los apuntes.) [[08 - Executor framework#8.4 Terminación de un ejecutor|Ver 8.4 · Terminación de un ejecutor]]

> [!question] P572 · awaitTermination() a tiempo
> ¿Cuál es el valor de retorno de awaitTermination(long timeout, TimeUnit unit) si todas las tareas finalizan antes de que expire el tiempo configurado?
> - a. false
> - b. Un objeto de tipo List con las tareas finalizadas.
> - c. true
> - d. 0

> [!success]- Respuesta
>
> - c. ✅ true
>
> *Por qué:* Devuelve `true` si todo terminó antes del plazo y `false` si se agotó. [[08 - Executor framework#8.4 Terminación de un ejecutor|Ver 8.4 · Terminación de un ejecutor]]

> [!question] P573 · Interrupción en awaitTermination()
> ¿Qué excepción se genera si el hilo que está bloqueado dentro de awaitTermination() recibe una llamada a interrupt()?
> - a. InterruptedException
> - b. TimeoutException
> - c. ExecutionException
> - d. RejectedExecutionException

> [!success]- Respuesta
>
> - a. ✅ InterruptedException
>
> *Por qué:* Lanza `InterruptedException`. [[08 - Executor framework#8.4 Terminación de un ejecutor|Ver 8.4 · Terminación de un ejecutor]]

> [!question] P574 · isShutdown() tras shutdown()
> Si se llama a shutdown() y aún quedan tareas ejecutándose e hilos trabajando en la cola, ¿qué retornará el método isShutdown()?
> - a. true
> - b. false
> - c. Depende de si las tareas en la cola son Runnable o Callable.
> - d. Lanzará una excepción IllegalThreadStateException.

> [!success]- Respuesta
>
> - a. ✅ true
>
> *Por qué:* Es `true` en cuanto se llama a `shutdown()`, aunque queden tareas. [[08 - Executor framework#8.4 Terminación de un ejecutor|Ver 8.4 · Terminación de un ejecutor]]

> [!question] P575 · isTerminating() vs isTerminated()
> ¿Cuál es la diferencia conceptual entre el método isTerminating() e isTerminated()?
> - a. No existe diferencia; isTerminating() es simplemente un alias de isTerminated() introducido en versiones recientes.
> - b. isTerminating() es true solo si se usó shutdownNow(), mientras que isTerminated() aplica solo para shutdown().
> - c. isTerminating() indica que el ejecutor se está apagando pero aún no ha concluido, mientras que isTerminated() indica que ya se cerró y todas las tareas han finalizado.
> - d. isTerminating() se refiere a las tareas individuales e isTerminated() al estado del thread pool completo.

> [!success]- Respuesta
>
> - c. ✅ isTerminating() indica que el ejecutor se está apagando pero aún no ha concluido, mientras que isTerminated() indica que ya se cerró y todas las tareas han finalizado.
>
> *Por qué:* `isTerminating()`: se está apagando y aún no ha acabado. `isTerminated()`: cerrado y sin tareas. [[08 - Executor framework#8.4 Terminación de un ejecutor|Ver 8.4 · Terminación de un ejecutor]]

> [!question] P576 · isTerminated() true
> ¿Bajo qué condición estricta el método isTerminated() devolverá el valor true?
> - a. Únicamente cuando el Garbage Collector ha destruido todos los objetos Thread asociados al pool.
> - b. Tan pronto como se invoca el método shutdownNow() sin necesidad de esperar a las tareas.
> - c. Cuando se haya llamado a shutdown() o shutdownNow() Y todas las tareas (en ejecución y en cola) hayan concluido completamente.
> - d. En el instante exacto en que la cola de tareas se queda vacía, sin importar si se llamó a shutdown().

> [!success]- Respuesta
>
> - c. ✅ Cuando se haya llamado a shutdown() o shutdownNow() Y todas las tareas (en ejecución y en cola) hayan concluido completamente.
>
> *Por qué:* Solo tras `shutdown()`/`shutdownNow()` y cuando han acabado todas las tareas. [[08 - Executor framework#8.4 Terminación de un ejecutor|Ver 8.4 · Terminación de un ejecutor]]

> [!question] P577 · Interrupción en shutdownAndAwaitTermination
> En el patrón de cierre recomendado shutdownAndAwaitTermination, ¿qué acción debe realizarse inmediatamente si el hilo que ejecuta la espera es interrumpido?
> - a. Lanzar inmediatamente una excepción RuntimeException finalizando abruptamente el proceso.
> - b. Invocarse shutdownNow() para forzar la cancelación y restablecer la interrupción del hilo actual con Thread.currentThread().interrupt().
> - c. Ignorar la interrupción y llamar nuevamente a awaitTermination con un timeout mayor.
> - d. Recrear el thread pool instanciando un nuevo ExecutorService con las tareas fallidas.

> [!success]- Respuesta
>
> - b. ✅ Invocarse shutdownNow() para forzar la cancelación y restablecer la interrupción del hilo actual con Thread.currentThread().interrupt().
>
> *Por qué:* Se llama a `shutdownNow()` y se restaura la interrupción con `Thread.currentThread().interrupt()`. [[08 - Executor framework#8.4 Terminación de un ejecutor|Ver 8.4 · Terminación de un ejecutor]]

> [!question] P578 · Interfaz desde Java 19
> ¿Qué importante interfaz del JDK pasa a extender ExecutorService a partir de Java 19?
> - a. Cloneable
> - b. Serializable
> - c. Completable
> - d. AutoCloseable

> [!success]- Respuesta
>
> - d. ✅ AutoCloseable
>
> *Por qué:* `AutoCloseable`, para usarlo en try-with-resources. [[08 - Executor framework#8.4 Terminación de un ejecutor|Ver 8.4 · Terminación de un ejecutor]]

> [!question] P579 · Espera de close()
> ¿Cuál es el tiempo máximo de espera establecido en la implementación por defecto del método close() en ExecutorService?
> - a. awaitTermination(60, TimeUnit.SECONDS)
> - b. awaitTermination(1L, TimeUnit.DAYS)
> - c. Esperar indefinidamente sin ningún tipo de argumento de tiempo.
> - d. awaitTermination(0, TimeUnit.MILLISECONDS)

> [!success]- Respuesta
>
> - b. ✅ awaitTermination(1L, TimeUnit.DAYS)
>
> *Por qué:* `awaitTermination(1L, TimeUnit.DAYS)`. [[08 - Executor framework#8.4 Terminación de un ejecutor|Ver 8.4 · Terminación de un ejecutor]]

> [!question] P580 · Interrupción en close()
> En la implementación por defecto de close() en ExecutorService, ¿qué ocurre si el hilo es interrumpido mientras espera dentro de awaitTermination()?
> - a. Se ignora la interrupción y se vuelve a llamar a shutdown() ordenadamente.
> - b. Se ejecuta de inmediato shutdownNow() para forzar el cierre y se continúa esperando hasta que finalice.
> - c. El método close() retorna inmediatamente lanzando una NullPointerException.
> - d. Se interrumpe el bloque try-with-resources y las tareas continúan ejecutándose como hilos huérfanos.

> [!success]- Respuesta
>
> - b. ✅ Se ejecuta de inmediato shutdownNow() para forzar el cierre y se continúa esperando hasta que finalice.
>
> *Por qué:* Llama a `shutdownNow()` y sigue esperando a que terminen las tareas en ejecución. [[08 - Executor framework#8.4 Terminación de un ejecutor|Ver 8.4 · Terminación de un ejecutor]]

> [!question] P581 · close() bloqueante
> ¿Por qué el método close() por defecto en ExecutorService espera de forma bloqueante a que concluyan todas las tareas antes de salir del bloque try-with-resources?
> - a. Para obligar al Garbage Collector a liberar la memoria heap del ejecutor antes de avanzar.
> - b. Para garantizar que todos los objetos Future retornados por las tareas tengan valor null.
> - c. Para alinearse con el paradigma de concurrencia estructurada y evitar la presencia de hilos huérfanos.
> - d. Porque la API de Java prohíbe técnicamente la ejecución de hilos en segundo plano al terminar un bloque de código.

> [!success]- Respuesta
>
> - c. ✅ Para alinearse con el paradigma de concurrencia estructurada y evitar la presencia de hilos huérfanos.
>
> *Por qué:* Sigue la concurrencia estructurada: al salir del bloque no quedan hilos huérfanos. [[08 - Executor framework#8.4 Terminación de un ejecutor|Ver 8.4 · Terminación de un ejecutor]]

> [!question] P582 · close() tras una interrupción
> ¿Qué hace la implementación predeterminada de close() justo antes de terminar si detectó que el hilo fue interrumpido durante la espera en awaitTermination()?
> - a. Llama al método System.exit(1) para forzar la terminación del proceso de la JVM.
> - b. Lanza de forma directa una excepción de tipo InterruptedException no comprobada.
> - c. Reactiva el indicador de interrupción mediante Thread.currentThread().interrupt().
> - d. Imprime un mensaje de advertencia en la consola de error estándar System.err y continúa.

> [!success]- Respuesta
>
> - c. ✅ Reactiva el indicador de interrupción mediante Thread.currentThread().interrupt().
>
> *Por qué:* Vuelve a activar el indicador con `Thread.currentThread().interrupt()`. [[08 - Executor framework#8.4 Terminación de un ejecutor|Ver 8.4 · Terminación de un ejecutor]]

> [!question] P583 · Cola con shutdownNow()
> ¿Qué ocurre con las tareas que se encuentran almacenadas en la cola de trabajo (work queue) cuando se ejecuta shutdownNow()?
> - a. Permanecen en la cola esperando que se cree un nuevo ejecutor para procesarlas.
> - b. Se completan con un valor de retorno predeterminado o nulo de forma inmediata.
> - c. Son extraídas de la cola, nunca llegan a ejecutarse y se devuelven en una lista al llamador.
> - d. Se ejecutan inmediatamente de forma síncrona en el hilo que llamó al método shutdownNow().

> [!success]- Respuesta
>
> - c. ✅ Son extraídas de la cola, nunca llegan a ejecutarse y se devuelven en una lista al llamador.
>
> *Por qué:* Se sacan de la cola, no se ejecutan y se devuelven en la lista. [[08 - Executor framework#8.4 Terminación de un ejecutor|Ver 8.4 · Terminación de un ejecutor]]

> [!question] P584 · Límite de shutdownNow()
> ¿Cuál es la principal limitación del mecanismo de interrupción utilizado por shutdownNow() para detener tareas en marcha?
> - a. Solo funciona si las tareas son instancias de Callable, ignorando los objetos Runnable.
> - b. Lanza siempre una excepción de tipo SecurityException si el hilo no pertenece al mismo ThreadGroup.
> - c. Requiere la destrucción previa del objeto ThreadPoolExecutor antes de poder enviar la señal.
> - d. Es un mecanismo cooperativo; si la tarea no comprueba la interrupción ni ejecuta operaciones bloqueantes receptivas, continuará hasta terminar.

> [!success]- Respuesta
>
> - d. ✅ Es un mecanismo cooperativo; si la tarea no comprueba la interrupción ni ejecuta operaciones bloqueantes receptivas, continuará hasta terminar.
>
> *Por qué:* La interrupción es cooperativa: si la tarea no la comprueba ni hace operaciones bloqueantes, sigue hasta acabar. [[08 - Executor framework#8.4 Terminación de un ejecutor|Ver 8.4 · Terminación de un ejecutor]]

> [!question] P585 · try-with-resources con ExecutorService
> ¿Cuál es la ventaja fundamental de usar la sintaxis try-with-resources con ExecutorService en Java 19 en comparación con la gestión manual de cierre?
> - a. Permite omitir el manejo de RejectedExecutionException al enviar nuevas tareas.
> - b. Aumenta automáticamente el tamaño del thread pool si se detectan cuellos de botella dentro del bloque try.
> - c. Garantiza que el ejecutor será cerrado y sus recursos liberados automáticamente al salir del bloque, incluso si se producen excepciones.
> - d. Convierte automáticamente las tareas síncronas en tareas periódicas con programación fija.

> [!success]- Respuesta
>
> - c. ✅ Garantiza que el ejecutor será cerrado y sus recursos liberados automáticamente al salir del bloque, incluso si se producen excepciones.
>
> *Por qué:* Garantiza el cierre al salir del bloque, incluso con excepciones. [[08 - Executor framework#8.4 Terminación de un ejecutor|Ver 8.4 · Terminación de un ejecutor]]

> [!question] P586 · Cierre ordenado
> Para iniciar un proceso de terminación ordenada que rechace nuevas tareas pero permita completar las existentes, se debe invocar el método `______`

> [!success]- Respuesta
>
> ✅ `shutdown()`
>
> *Por qué:* Rechaza nuevas y termina las existentes. [[08 - Executor framework#8.4 Terminación de un ejecutor|Ver 8.4 · Terminación de un ejecutor]]

> [!question] P587 · Retorno de shutdownNow()
> Al invocar el método shutdownNow(), el ejecutor intenta cancelar las tareas activas y devuelve una colección de tipo `______` con las tareas que nunca llegaron a ejecutarse.

> [!success]- Respuesta
>
> ✅ `List<Runnable>`
>
> *Por qué:* Tareas que no llegaron a ejecutarse. [[08 - Executor framework#8.4 Terminación de un ejecutor|Ver 8.4 · Terminación de un ejecutor]]

> [!question] P588 · Enviar a un ejecutor cerrado
> Si se intenta enviar una tarea a un ejecutor que ya ha iniciado su proceso de cierre, este la rechazará lanzando la excepción `______`

> [!success]- Respuesta
>
> ✅ `RejectedExecutionException`
>
> *Por qué:* La lanza la política por defecto. [[08 - Executor framework#8.4 Terminación de un ejecutor|Ver 8.4 · Terminación de un ejecutor]]

> [!question] P589 · Esperar a que terminen
> El método bloqueante `______` permite suspender el hilo actual hasta que todas las tareas hayan finalizado o venza el tiempo límite especificado.

> [!success]- Respuesta
>
> ✅ `awaitTermination()`
>
> *Por qué:* `awaitTermination(timeout, unit)`. [[08 - Executor framework#8.4 Terminación de un ejecutor|Ver 8.4 · Terminación de un ejecutor]]

> [!question] P590 · Ya no acepta trabajo
> El método de consulta `______` devuelve true en cuanto se ha invocado shutdown() o shutdownNow(), indicando que el ejecutor ya no acepta nuevo trabajo.

> [!success]- Respuesta
>
> ✅ `isShutdown()`
>
> *Por qué:* Es `true` tras `shutdown()` o `shutdownNow()`. [[08 - Executor framework#8.4 Terminación de un ejecutor|Ver 8.4 · Terminación de un ejecutor]]

> [!question] P591 · Terminado del todo
> Para verificar que el ejecutor ha concluido totalmente y que no queda ninguna tarea pendiente ni en ejecución, se consulta el método `______`

> [!success]- Respuesta
>
> ✅ `isTerminated()`
>
> *Por qué:* Apagado y sin tareas. [[08 - Executor framework#8.4 Terminación de un ejecutor|Ver 8.4 · Terminación de un ejecutor]]

> [!question] P592 · Apagándose
> El método informativo `______` devuelve true si el ejecutor se encuentra procesando la finalización de tareas tras haber sido apagado, pero aún no ha concluido.

> [!success]- Respuesta
>
> ✅ `isTerminating()`
>
> *Por qué:* Apagado pero aún con tareas terminando. [[08 - Executor framework#8.4 Terminación de un ejecutor|Ver 8.4 · Terminación de un ejecutor]]

> [!question] P593 · Java 19 y try-with-resources
> A partir de Java 19, la interfaz ExecutorService extiende la interfaz `______` , facilitando su integración en bloques de gestión automática de recursos.

> [!success]- Respuesta
>
> ✅ `AutoCloseable`
>
> *Por qué:* `ExecutorService` extiende `AutoCloseable`. [[08 - Executor framework#8.4 Terminación de un ejecutor|Ver 8.4 · Terminación de un ejecutor]]

> [!question] P594 · Espera en close()
> La implementación por defecto del método close() en ExecutorService invoca inicialmente shutdown() y posteriormente espera la finalización mediante la llamada a `______`

> [!success]- Respuesta
>
> ✅ `awaitTermination()`
>
> *Por qué:* Con `(1L, TimeUnit.DAYS)`. [[08 - Executor framework#8.4 Terminación de un ejecutor|Ver 8.4 · Terminación de un ejecutor]]

> [!question] P595 · Salida drástica en close()
> En la implementación por defecto de close(), si el hilo es interrumpido durante la espera, se fuerza una salida drástica invocando inmediatamente el método `______`

> [!success]- Respuesta
>
> ✅ `shutdownNow()`
>
> *Por qué:* Se usa si interrumpen al hilo mientras espera. [[08 - Executor framework#8.4 Terminación de un ejecutor|Ver 8.4 · Terminación de un ejecutor]]

> [!question] P596 · Tercer paso del cierre
> El patrón de cierre ordenado y seguro en tres pasos sugiere llamar a shutdown(), esperar con awaitTermination() y, si este vence, invocar `______`

> [!success]- Respuesta
>
> ✅ `shutdownNow()`
>
> *Por qué:* Si `awaitTermination()` vence, se fuerza el cierre. [[08 - Executor framework#8.4 Terminación de un ejecutor|Ver 8.4 · Terminación de un ejecutor]]

> [!question] P597 · Señal a cada hilo
> El método shutdownNow() intenta detener las tareas en ejecución enviando una señal a cada hilo activo mediante la invocación de su método `______`

> [!success]- Respuesta
>
> ✅ `interrupt()`
>
> *Por qué:* Interrupción cooperativa. [[08 - Executor framework#8.4 Terminación de un ejecutor|Ver 8.4 · Terminación de un ejecutor]]

> [!question] P598 · awaitTermination() sin apagar
> Si se invoca el método awaitTermination() sin haber llamado previamente a un método de apagado, la llamada no tendrá efecto y retornará inmediatamente el valor booleano `______`

> [!success]- Respuesta
>
> ✅ `false`
>
> *Por qué:* Según los apuntes retorna inmediatamente sin efecto (el ejecutor no ha terminado, así que devuelve `false`). [[08 - Executor framework#8.4 Terminación de un ejecutor|Ver 8.4 · Terminación de un ejecutor]]

> [!question] P599 · Unidades de tiempo
> Para indicar el tiempo máximo de espera en métodos como awaitTermination(), la API de concurrencia utiliza la enumeración llamada `______`

> [!success]- Respuesta
>
> ✅ `TimeUnit`
>
> *Por qué:* `TimeUnit.SECONDS`, `TimeUnit.DAYS`... [[08 - Executor framework#8.4 Terminación de un ejecutor|Ver 8.4 · Terminación de un ejecutor]]

#### Cuestionario 8-5 · 8.5 CachedThreadPool

> [!question] P600 · Primera acción del CachedThreadPool
> ¿Cuál es la primera acción que realiza un CachedThreadPool al recibir una nueva tarea para su ejecución?
> - a. Verifica si se ha alcanzado el número mínimo de hilos en el parámetro corePoolSize antes de asignar la tarea.
> - b. Crea inmediatamente un nuevo hilo sin comprobar el estado de los hilos existentes.
> - c. Intenta ejecutar la tarea en alguno de los hilos del thread pool que se encuentre actualmente libre e inactivo.
> - d. Intenta encolar la tarea en una cola interna ilimitada para ser procesada en orden de llegada.

> [!success]- Respuesta
>
> - c. ✅ Intenta ejecutar la tarea en alguno de los hilos del thread pool que se encuentre actualmente libre e inactivo.
>
> *Por qué:* Intenta dar la tarea a un hilo libre (vía `SynchronousQueue`); solo si no hay ninguno crea otro. [[08 - Executor framework#8.5 CachedThreadPool|Ver 8.5 · CachedThreadPool]]

> [!question] P601 · corePoolSize del cached pool
> En la configuración interna predeterminada del método Executors.newCachedThreadPool(), ¿cuál es el valor asignado al parámetro corePoolSize y qué efecto tiene?
> - a. Es igual al número de núcleos del procesador del sistema operativo.
> - b. Es igual a 1, garantizando que al menos un hilo trabajador permanezca siempre en memoria.
> - c. Es igual a 0, lo que significa que no se mantienen hilos vivos de forma permanente cuando están inactivos.
> - d. Es igual a Integer.MAX_VALUE, permitiendo crear hilos ilimitados desde el arranque.

> [!success]- Respuesta
>
> - c. ✅ Es igual a 0, lo que significa que no se mantienen hilos vivos de forma permanente cuando están inactivos.
>
> *Por qué:* Es 0: no hay hilos permanentes y los inactivos acaban desapareciendo. [[08 - Executor framework#8.5 CachedThreadPool|Ver 8.5 · CachedThreadPool]]

> [!question] P602 · maximumPoolSize del cached pool
> ¿Qué valor asigna la factoría Executors.newCachedThreadPool() al parámetro maximumPoolSize y cuál es su riesgo asociado?
> - a. Se ajusta automáticamente según la memoria Heap asignada a la JVM en tiempo de ejecución.
> - b. Es igual a 0, forzando a que las tareas se ejecuten exclusivamente en el hilo llamador.
> - c. Posee el valor Integer.MAX_VALUE, lo que puede provocar un consumo excesivo de recursos si se envían muchas tareas simultáneas.
> - d. Posee un valor fijo de 100 hilos, lo que limita la capacidad de escalado en picos de tráfico.

> [!success]- Respuesta
>
> - c. ✅ Posee el valor Integer.MAX_VALUE, lo que puede provocar un consumo excesivo de recursos si se envían muchas tareas simultáneas.
>
> *Por qué:* `Integer.MAX_VALUE`: con muchas tareas simultáneas puede crear hilos sin control. [[08 - Executor framework#8.5 CachedThreadPool|Ver 8.5 · CachedThreadPool]]

> [!question] P603 · keepAliveTime del cached pool
> ¿Cómo se comporta el tiempo de vida de los hilos (keepAliveTime) en un CachedThreadPool configurado por defecto?
> - a. Los hilos inactivos se destruyen inmediatamente tras 60 milisegundos para liberar memoria nativa.
> - b. El tiempo de inactividad solo se aplica si la cola interna sobrepasa un determinado umbral de ocupación.
> - c. Los hilos permanecen vivos indefinidamente a menos que se invoque explícitamente el método shutdown().
> - d. Los hilos inactivos expiran tras 60 segundos y, como el corePoolSize es 0, todos pueden ser finalizados.

> [!success]- Respuesta
>
> - d. ✅ Los hilos inactivos expiran tras 60 segundos y, como el corePoolSize es 0, todos pueden ser finalizados.
>
> *Por qué:* 60 segundos; como el *core* es 0, al final pueden desaparecer todos los hilos. [[08 - Executor framework#8.5 CachedThreadPool|Ver 8.5 · CachedThreadPool]]

> [!question] P604 · Cola del cached pool
> ¿Qué estructura de datos utiliza internamente Executors.newCachedThreadPool() como cola de trabajo (workQueue)?
> - a. DelayedWorkQueue.
> - b. SynchronousQueue.
> - c. LinkedBlockingQueue sin límite de capacidad.
> - d. ArrayBlockingQueue de tamaño fijo.

> [!success]- Respuesta
>
> - b. ✅ SynchronousQueue.
>
> *Por qué:* `SynchronousQueue`. [[08 - Executor framework#8.5 CachedThreadPool|Ver 8.5 · CachedThreadPool]]

> [!question] P605 · Tareas largas en un cached pool
> Si se envía de forma continua un volumen elevado de tareas de larga duración a un CachedThreadPool, ¿qué efecto se observará en el sistema?
> - a. Las tareas se acumularán en la cola en orden FIFO hasta que los hilos existentes queden libres.
> - b. El hilo que envía las tareas se bloqueará automáticamente aplicando contrapresión al productor.
> - c. El ejecutor creará hilos continuamente pudiendo agotar los recursos de memoria y CPU del sistema operativo.
> - d. Se lanzará inmediatamente la excepción RejectedExecutionException al saturarse la cola.

> [!success]- Respuesta
>
> - c. ✅ El ejecutor creará hilos continuamente pudiendo agotar los recursos de memoria y CPU del sistema operativo.
>
> *Por qué:* Como los hilos no se liberan, crea hilos sin parar hasta agotar memoria y CPU. [[08 - Executor framework#8.5 CachedThreadPool|Ver 8.5 · CachedThreadPool]]

> [!question] P606 · newCachedThreadPool(ThreadFactory)
> ¿Qué ventaja ofrece utilizar la versión sobrecargada Executors.newCachedThreadPool(ThreadFactory threadFactory)?
> - a. Permite personalizar atributos de los hilos creados, como su nombre, grupo de hilos o prioridad.
> - b. Permite fijar un límite máximo estricto para el parámetro maximumPoolSize.
> - c. Modifica el tiempo de inactividad de los hilos de 60 segundos a un valor personalizado.
> - d. Sustituye la SynchronousQueue por una cola limitada para evitar el desbordamiento de memoria.

> [!success]- Respuesta
>
> - a. ✅ Permite personalizar atributos de los hilos creados, como su nombre, grupo de hilos o prioridad.
>
> *Por qué:* La factoría permite configurar los hilos (nombre, grupo, prioridad, daemon...). [[08 - Executor framework#8.5 CachedThreadPool|Ver 8.5 · CachedThreadPool]]

> [!question] P607 · Baja latencia
> ¿Por qué se considera que un CachedThreadPool ofrece una latencia muy baja en la ejecución de tareas?
> - a. Porque ejecuta siempre las tareas dentro del mismo hilo que invoca al método de envío.
> - b. Porque reordena la cola de trabajo priorizando las tareas que requieren menor tiempo de cómputo.
> - c. Porque pre-crea e inicializa todos los hilos en memoria en el momento de instanciar el ejecutor.
> - d. Porque intenta asignar la tarea de inmediato a un hilo libre o crea uno nuevo de forma instantánea si todos están ocupados.

> [!success]- Respuesta
>
> - d. ✅ Porque intenta asignar la tarea de inmediato a un hilo libre o crea uno nuevo de forma instantánea si todos están ocupados.
>
> *Por qué:* La tarea va al momento a un hilo libre o a uno nuevo; nunca espera en cola. [[08 - Executor framework#8.5 CachedThreadPool|Ver 8.5 · CachedThreadPool]]

> [!question] P608 · Cálculo intensivo con cached pool
> ¿Por qué se desaconseja el uso de CachedThreadPool para trabajos de cálculo científico intensivo o procesamiento batch continuo?
> - a. Porque la creación ininterrumpida de hilos de larga duración puede degradar severamente el rendimiento y colapsar el sistema.
> - b. Porque el ejecutor destruye forzosamente los hilos cada 60 segundos aunque la tarea no haya terminado.
> - c. Porque la cola SynchronousQueue no admite la ejecución de más de una tarea a la vez.
> - d. Porque este tipo de ejecutor no soporta el envío de tareas que retornen resultados mediante la interfaz Callable.

> [!success]- Respuesta
>
> - a. ✅ Porque la creación ininterrumpida de hilos de larga duración puede degradar severamente el rendimiento y colapsar el sistema.
>
> *Por qué:* Las tareas largas y continuas hacen que cree hilos sin límite y el sistema se colapsa. [[08 - Executor framework#8.5 CachedThreadPool|Ver 8.5 · CachedThreadPool]]

> [!question] P609 · Retorno de newCachedThreadPool()
> Al llamar a Executors.newCachedThreadPool(), ¿qué tipo de retorno declara el método y qué utilidad tiene hacer un cast a ThreadPoolExecutor?
> - a. Devuelve ScheduledExecutorService, y el cast habilita la planificación de tareas periódicas.
> - b. Devuelve ThreadPoolExecutor directamente, por lo que el cast es un requisito de compatibilidad con versiones antiguas.
> - c. Devuelve una clase abstracta que requiere ser casteada para poder invocar al método execute().
> - d. Devuelve ExecutorService, y el cast permite acceder a métodos informativos como getPoolSize() y getActiveCount().

> [!success]- Respuesta
>
> - d. ✅ Devuelve ExecutorService, y el cast permite acceder a métodos informativos como getPoolSize() y getActiveCount().
>
> *Por qué:* Devuelve `ExecutorService`; el *cast* a `ThreadPoolExecutor` da acceso a `getPoolSize()`, `getActiveCount()`... [[08 - Executor framework#8.5 CachedThreadPool|Ver 8.5 · CachedThreadPool]]

> [!question] P610 · Cached pool inactivo 2 minutos
> Si un CachedThreadPool permanece completamente inactivo sin recibir tareas durante más de dos minutos, ¿cuál será el tamaño de su grupo de hilos?
> - a. Se mantendrá exactamente en 1 hilo de respaldo listo para atender nuevas peticiones.
> - b. Se mantendrá en el número máximo de hilos alcanzado durante el último pico de trabajo.
> - c. Se reducirá a 0 hilos, liberando los recursos de memoria nativa asociados.
> - d. Lanzará una excepción de tiempo de espera finalizando de forma abrupta el propio ejecutor.

> [!success]- Respuesta
>
> - c. ✅ Se reducirá a 0 hilos, liberando los recursos de memoria nativa asociados.
>
> *Por qué:* Pasados 60 s cada hilo inactivo muere y, con *core* 0, el *pool* se queda en 0 hilos. [[08 - Executor framework#8.5 CachedThreadPool|Ver 8.5 · CachedThreadPool]]

> [!question] P611 · SynchronousQueue sin hilos libres
> ¿Qué ocurre internamente cuando la cola SynchronousQueue intenta recibir una tarea enviada mediante execute() y no hay hilos libres esperando?
> - a. La transferencia directa falla, provocando que el ThreadPoolExecutor cree un nuevo hilo para procesar la tarea.
> - b. Se interrumpe el hilo principal arrojando una excepción de tipo InterruptedException.
> - c. La tarea se almacena temporalmente en el buffer interno de la cola hasta que un hilo se desocupe.
> - d. La tarea se descarta de forma silenciosa sin notificar al programa.

> [!success]- Respuesta
>
> - a. ✅ La transferencia directa falla, provocando que el ThreadPoolExecutor cree un nuevo hilo para procesar la tarea.
>
> *Por qué:* La entrega directa falla (`offer` devuelve `false`) y el ejecutor crea un hilo nuevo. [[08 - Executor framework#8.5 CachedThreadPool|Ver 8.5 · CachedThreadPool]]

> [!question] P612 · Cached vs Fixed
> En comparación con un FixedThreadPool, ¿cuál es la principal desventaja de un CachedThreadPool en términos de control del sistema?
> - a. La imposibilidad de reutilizar hilos previamente creados.
> - b. La falta de métodos para consultar el recuento de tareas completadas.
> - c. La obligación de enviar todas las tareas de forma conjunta mediante el método invokeAll().
> - d. La menor predictibilidad en el consumo de recursos debido a la ausencia de un límite fijo de hilos.

> [!success]- Respuesta
>
> - d. ✅ La menor predictibilidad en el consumo de recursos debido a la ausencia de un límite fijo de hilos.
>
> *Por qué:* Sin límite fijo de hilos, su consumo de recursos es poco predecible. [[08 - Executor framework#8.5 CachedThreadPool|Ver 8.5 · CachedThreadPool]]

> [!question] P613 · Hilo inactivo 61 s
> ¿Qué le sucede a un hilo de un CachedThreadPool que ha terminado su tarea y permanece inactivo durante 61 segundos consecutivos?
> - a. Se reasigna a la cola SynchronousQueue a la espera de ser reutilizado en el siguiente pico.
> - b. Reduce su prioridad al nivel mínimo mediante la llamada a Thread.setPriority().
> - c. Es destruido por el ejecutor para reducir el tamaño del pool y liberar recursos del sistema operativo.
> - d. Se convierte en un hilo demonio (daemon) hasta que vuelva a recibir trabajo.

> [!success]- Respuesta
>
> - c. ✅ Es destruido por el ejecutor para reducir el tamaño del pool y liberar recursos del sistema operativo.
>
> *Por qué:* Supera los 60 s de *keep-alive* y el ejecutor lo destruye. [[08 - Executor framework#8.5 CachedThreadPool|Ver 8.5 · CachedThreadPool]]

> [!question] P614 · Uso ideal del cached pool
> ¿En cuál de los siguientes escenarios es MÁS adecuado utilizar un CachedThreadPool?
> - a. Un motor de base de datos que ejecuta consultas masivas e ininterrumpidas las 24 horas del día.
> - b. Un sistema de procesamiento secuencial que debe garantizar la ejecución estricta de tareas de una en una.
> - c. Un servicio web que procesa peticiones HTTP muy cortas que llegan de forma esporádica o con picos puntuales de carga.
> - d. Un proceso de renderizado de gráficos 3D que ocupa el 100% de la CPU durante varias horas.

> [!success]- Respuesta
>
> - c. ✅ Un servicio web que procesa peticiones HTTP muy cortas que llegan de forma esporádica o con picos puntuales de carga.
>
> *Por qué:* Muchas tareas cortas que llegan de forma esporádica o con picos puntuales. [[08 - Executor framework#8.5 CachedThreadPool|Ver 8.5 · CachedThreadPool]]

> [!question] P615 · Miles de hilos
> Cuando un CachedThreadPool crea miles de hilos simultáneos debido a una ráfaga masiva de solicitudes, ¿cuál es el factor clave que causa la degradación del rendimiento del sistema operativo?
> - a. La recolección continua de basura provocada por la destrucción de hilos cada 60 segundos.
> - b. El elevado consumo de memoria de pila (stack memory) y la sobrecarga por cambios de contexto (context switching).
> - c. El bloqueo del hilo principal al llamar implícitamente al método awaitTermination().
> - d. El tiempo dedicado por la JVM a reordenar los elementos en la cola SynchronousQueue.

> [!success]- Respuesta
>
> - b. ✅ El elevado consumo de memoria de pila (stack memory) y la sobrecarga por cambios de contexto (context switching).
>
> *Por qué:* Mucha memoria de pila y sobrecarga por cambios de contexto. [[08 - Executor framework#8.5 CachedThreadPool|Ver 8.5 · CachedThreadPool]]

> [!question] P616 · core 0 + SynchronousQueue
> ¿Cómo se combinan el parámetro corePoolSize = 0 y la cola SynchronousQueue para condicionar el escalado de un CachedThreadPool?
> - a. Al no haber hilos centrales, las tareas no pueden quedarse en la cola y fuerzan la creación de hilos si no hay ninguno libre.
> - b. Impiden que el ejecutor pueda crear más de un hilo simultáneo para procesar solicitudes.
> - c. Obligan a que todas las tareas se ejecuten de forma síncrona en el hilo llamador.
> - d. La cola SynchronousQueue almacena las tareas en memoria hasta que corePoolSize aumenta dinámicamente.

> [!success]- Respuesta
>
> - a. ✅ Al no haber hilos centrales, las tareas no pueden quedarse en la cola y fuerzan la creación de hilos si no hay ninguno libre.
>
> *Por qué:* Las tareas no pueden quedarse en la cola: si no hay un hilo libre, se crea uno. [[08 - Executor framework#8.5 CachedThreadPool|Ver 8.5 · CachedThreadPool]]

> [!question] P617 · Recuperación tras un pico
> Tras un pico de tráfico donde un CachedThreadPool ha creado 50 hilos, ¿qué mecanismo garantiza que el sistema recupere la eficiencia cuando la carga vuelve a la normalidad?
> - a. La destrucción progresiva de los hilos sobrantes que superen el tiempo de inactividad (keepAliveTime).
> - b. La invocación automática de shutdown() por parte del framework al detectar inactividad.
> - c. El vaciado periódico del buffer interno de la cola de trabajo por el recolector de basura.
> - d. La reconfiguración automática del parámetro maximumPoolSize reduciendo su valor a cero.

> [!success]- Respuesta
>
> - a. ✅ La destrucción progresiva de los hilos sobrantes que superen el tiempo de inactividad (keepAliveTime).
>
> *Por qué:* Los hilos sobrantes van muriendo al superar el `keepAliveTime`. [[08 - Executor framework#8.5 CachedThreadPool|Ver 8.5 · CachedThreadPool]]

> [!question] P618 · Unidad de los 60L
> Al examinar la definición del método Executors.newCachedThreadPool(), ¿cuál es la unidad de tiempo exacta que acompaña al valor de 60L?
> - a. TimeUnit.HOURS
> - b. TimeUnit.SECONDS
> - c. TimeUnit.MILLISECONDS
> - d. TimeUnit.MINUTES

> [!success]- Respuesta
>
> - b. ✅ TimeUnit.SECONDS
>
> *Por qué:* `TimeUnit.SECONDS`. [[08 - Executor framework#8.5 CachedThreadPool|Ver 8.5 · CachedThreadPool]]

> [!question] P619 · Cached pool con LinkedBlockingQueue
> ¿Qué comportamiento anómalo ocurriría si se reemplazara la SynchronousQueue de un CachedThreadPool por una LinkedBlockingQueue ilimitada manteniendo corePoolSize = 0?
> - a. Se arrojaría un error de tipo OutOfMemoryError de forma inmediata al instanciar el ejecutor.
> - b. El tiempo de keepAliveTime se ignoraría pasando a ser infinito automáticamente.
> - c. El ejecutor crearía hilos aún más rápido al no requerir sincronización directa.
> - d. No se crearía más de un hilo para procesar la cola, porque la cola ilimitada nunca rechazaría tareas y no se activarían hilos del maximumPoolSize.

> [!success]- Respuesta
>
> - d. ✅ No se crearía más de un hilo para procesar la cola, porque la cola ilimitada nunca rechazaría tareas y no se activarían hilos del maximumPoolSize.
>
> *Por qué:* La cola nunca se llenaría, así que no se activarían hilos extra: un solo hilo para todo. [[08 - Executor framework#8.5 CachedThreadPool|Ver 8.5 · CachedThreadPool]]

> [!question] P620 · Cola de traspaso directo
> En la configuración interna de un *cached thread pool*, la cola de trabajo utilizada para el traspaso directo de tareas sin capacidad de almacenamiento intermedio es una `______` .

> [!success]- Respuesta
>
> ✅ `SynchronousQueue`
>
> *Por qué:* Capacidad cero. [[08 - Executor framework#8.5 CachedThreadPool|Ver 8.5 · CachedThreadPool]]

> [!question] P621 · Sin hilos permanentes
> Para permitir que un *cached thread pool* destruya todos sus hilos inactivos tras un periodo de inactividad y no mantenga ningún hilo permanente, su parámetro `______` se establece internamente en 0.

> [!success]- Respuesta
>
> ✅ `corePoolSize`
>
> *Por qué:* Vale 0. [[08 - Executor framework#8.5 CachedThreadPool|Ver 8.5 · CachedThreadPool]]

> [!question] P622 · Máximo del cached pool
> El límite máximo de hilos que puede llegar a crear un *cached thread pool* está determinado por el valor de `maximumPoolSize`, configurado por defecto como `______` .

> [!success]- Respuesta
>
> ✅ `Integer.MAX_VALUE`
>
> *Por qué:* Prácticamente sin límite. [[08 - Executor framework#8.5 CachedThreadPool|Ver 8.5 · CachedThreadPool]]

> [!question] P623 · Tiempo de inactividad
> Si un hilo de un *cached thread pool* permanece inactivo sin recibir nuevas tareas durante un tiempo máximo de `______` segundos, el *thread pool* lo finalizará para liberar recursos del sistema.

> [!success]- Respuesta
>
> ✅ **60**
>
> *Por qué:* Pasados 60 s inactivo, el hilo se elimina. [[08 - Executor framework#8.5 CachedThreadPool|Ver 8.5 · CachedThreadPool]]

> [!question] P624 · Unidad del keepAliveTime
> La unidad de tiempo asociada al parámetro `keepAliveTime` de 60 unidades en la definición interna de `Executors.newCachedThreadPool()` es `______` .

> [!success]- Respuesta
>
> ✅ `TimeUnit.SECONDS`
>
> *Por qué:* 60 segundos. [[08 - Executor framework#8.5 CachedThreadPool|Ver 8.5 · CachedThreadPool]]

> [!question] P625 · Capacidad de SynchronousQueue
> La estructura de datos `SynchronousQueue` empleada en el *cached thread pool* se caracteriza por ser una cola de traspaso directo con una capacidad de `______` elementos.

> [!success]- Respuesta
>
> ✅ **0 (cero)**
>
> *Por qué:* No almacena nada. [[08 - Executor framework#8.5 CachedThreadPool|Ver 8.5 · CachedThreadPool]]

> [!question] P626 · Hilos trabajando
> Para obtener el número de hilos del *cached thread pool* que se encuentran ejecutando activamente una tarea en un instante dado, se utiliza el método `______` .

> [!success]- Respuesta
>
> ✅ `getActiveCount()`
>
> *Por qué:* Método de `ThreadPoolExecutor`. [[08 - Executor framework#8.5 CachedThreadPool|Ver 8.5 · CachedThreadPool]]

> [!question] P627 · Cierre ordenado
> Para iniciar la finalización ordenada de un *cached thread pool* permitiendo que las tareas enviadas previamente concluyan su ejecución, se debe invocar el método `______` .

> [!success]- Respuesta
>
> ✅ `shutdown()`
>
> *Por qué:* Termina lo pendiente y no acepta más. [[08 - Executor framework#8.5 CachedThreadPool|Ver 8.5 · CachedThreadPool]]

> [!question] P628 · Esperar el cierre
> Para bloquear el hilo principal y esperar hasta que el *cached thread pool* haya finalizado completamente o transcurra un tiempo máximo especificado, se utiliza el método `______` de la interfaz `ExecutorService`.

> [!success]- Respuesta
>
> ✅ `awaitTermination()`
>
> *Por qué:* Bloquea hasta que termina o vence el tiempo. [[08 - Executor framework#8.5 CachedThreadPool|Ver 8.5 · CachedThreadPool]]

> [!question] P629 · Cierre inmediato
> Si en lugar de un cierre ordenado se requiere intentar cancelar las tareas en ejecución e interrumpir los hilos del *cached thread pool* inmediatamente, debe llamarse al método `______` .

> [!success]- Respuesta
>
> ✅ `shutdownNow()`
>
> *Por qué:* Interrumpe los hilos y devuelve las tareas en cola. [[08 - Executor framework#8.5 CachedThreadPool|Ver 8.5 · CachedThreadPool]]

#### Cuestionario 8-6 · 8.6 FixedThreadPool

> [!question] P630 · Configuración de newFixedThreadPool
> ¿Cuál es la configuración exacta de parámetros que aplica internamente el método factoría Executors.newFixedThreadPool(int nThreads) al instanciar un ThreadPoolExecutor?
> - a. corePoolSize = nThreads, maximumPoolSize = nThreads, keepAliveTime = 0L y una LinkedBlockingQueue ilimitada.
> - b. corePoolSize = nThreads, maximumPoolSize = Integer.MAX_VALUE, keepAliveTime = 0L y una ArrayBlockingQueue.
> - c. corePoolSize = 0, maximumPoolSize = nThreads, keepAliveTime = 60L y una SynchronousQueue.
> - d. corePoolSize = 1, maximumPoolSize = nThreads, keepAliveTime = 1000L y una DelayedWorkQueue.

> [!success]- Respuesta
>
> - a. ✅ corePoolSize = nThreads, maximumPoolSize = nThreads, keepAliveTime = 0L y una LinkedBlockingQueue ilimitada.
>
> *Por qué:* Core = máximo = `nThreads`, `keepAliveTime` 0 y `LinkedBlockingQueue` sin límite. [[08 - Executor framework#8.6 FixedThreadPool|Ver 8.6 · FixedThreadPool]]

> [!question] P631 · Creación de hilos en el fixed pool
> ¿Cómo gestiona FixedThreadPool la creación de sus hilos desde el momento de su instanciación por defecto?
> - a. Reutiliza hilos de un pool global de la JVM antes de instanciar hilos propios.
> - b. Crea e inicializa inmediatamente todos los hilos del pool en el momento en que se llama al método factoría.
> - c. Crea un único hilo inicial y sólo amplía el pool cuando la cola de tareas se llena por completo.
> - d. Los hilos se crean de forma perezosa (bajo demanda) a medida que llegan las tareas hasta alcanzar el número máximo configurado.

> [!success]- Respuesta
>
> - d. ✅ Los hilos se crean de forma perezosa (bajo demanda) a medida que llegan las tareas hasta alcanzar el número máximo configurado.
>
> *Por qué:* Se crean bajo demanda al llegar tareas hasta llegar a `nThreads` (salvo que se use `preStartAllCoreThreads()`). [[08 - Executor framework#8.6 FixedThreadPool|Ver 8.6 · FixedThreadPool]]

> [!question] P632 · preStartAllCoreThreads()
> ¿Qué efecto produce invocar el método preStartAllCoreThreads() en un ThreadPoolExecutor recién creado mediante newFixedThreadPool?
> - a. Inicia la ejecución inmediata de las tareas almacenadas en la cola de trabajo en modo paralelo.
> - b. Modifica el tamaño del pool para duplicar la capacidad de hilos antes de que ocurra la saturación.
> - c. Asigna prioridad máxima a todos los hilos centrales para acelerar el procesamiento de las tareas pendientes.
> - d. Fuerza la creación e inicio inmediato de los $n$ hilos centrales del pool sin esperar a la llegada de tareas.

> [!success]- Respuesta
>
> - d. ✅ Fuerza la creación e inicio inmediato de los $n$ hilos centrales del pool sin esperar a la llegada de tareas.
>
> *Por qué:* Crea y arranca ya los n hilos base, sin esperar a las tareas. [[08 - Executor framework#8.6 FixedThreadPool|Ver 8.6 · FixedThreadPool]]

> [!question] P633 · Sexta tarea con 5 hilos ocupados
> En un FixedThreadPool de 5 hilos en el que todos están ocupados ejecutando tareas, ¿qué ocurre cuando se envía la sexta tarea?
> - a. Se almacena en la LinkedBlockingQueue en espera de que un hilo quede libre, respetando el orden FIFO.
> - b. Se crea inmediatamente un hilo temporal de desbordamiento para ejecutar la sexta tarea de forma urgente.
> - c. Se suspende la tarea con mayor tiempo en ejecución para dar prioridad a la tarea recién ingresada.
> - d. Se rechaza inmediatamente la tarea lanzando una excepción RejectedExecutionException.

> [!success]- Respuesta
>
> - a. ✅ Se almacena en la LinkedBlockingQueue en espera de que un hilo quede libre, respetando el orden FIFO.
>
> *Por qué:* Va a la `LinkedBlockingQueue` y espera a que se libere un hilo, en orden FIFO. [[08 - Executor framework#8.6 FixedThreadPool|Ver 8.6 · FixedThreadPool]]

> [!question] P634 · Tamaño para tareas de CPU
> Para el procesamiento de tareas altamente intensivas en uso de CPU, ¿cuál es la fórmula recomendada para determinar el tamaño del FixedThreadPool y cuál es su justificación?
> - a. $N_{\text{núcleos}} \times 10$, maximizando el paralelismo y reduciendo el tiempo global de espera en cola.
> - b. $2 \times N_{\text{núcleos}}$, para permitir que la mitad de los hilos realice cálculos mientras la otra mitad conmuta el contexto.
> - c. $N_{\text{núcleos}} + 1$, incluyendo el hilo adicional como buffer para prevenir pausas e inactividades puntuales.
> - d. Un único hilo independientemente de los núcleos, garantizando la consistencia en el acceso a la memoria caché.

> [!success]- Respuesta
>
> - c. ✅ $N_{\text{núcleos}} + 1$, incluyendo el hilo adicional como buffer para prevenir pausas e inactividades puntuales.
>
> *Por qué:* Núcleos + 1: el hilo extra cubre las pausas puntuales. [[08 - Executor framework#8.6 FixedThreadPool|Ver 8.6 · FixedThreadPool]]

> [!question] P635 · Fixed pool sin llegar al máximo
> Antes de que un FixedThreadPool alcance su número máximo de hilos configurado, ¿cuál es el comportamiento exacto al recibir una nueva tarea mientras hay hilos inactivos previamente creados?
> - a. Se asigna la tarea al hilo inactivo para maximizar la reutilización desde el primer instante.
> - b. Se evalúa si el hilo inactivo ha superado el tiempo límite antes de decidir si reutilizarlo o crear uno nuevo.
> - c. Se encola la tarea en la cola de trabajo hasta que todos los hilos centrales se hayan instanciado de forma diferida.
> - d. Se crea un nuevo hilo para procesar la tarea entrante hasta alcanzar el límite máximo fijado, en lugar de reutilizar los inactivos.

> [!success]- Respuesta
>
> - d. ✅ Se crea un nuevo hilo para procesar la tarea entrante hasta alcanzar el límite máximo fijado, en lugar de reutilizar los inactivos.
>
> *Por qué:* Por debajo de `corePoolSize` se crea un hilo nuevo aunque haya inactivos. [[08 - Executor framework#8.6 FixedThreadPool|Ver 8.6 · FixedThreadPool]]

> [!question] P636 · newSingleThreadExecutor()
> ¿Cuál es la característica operativa fundamental de un ejecutor creado mediante Executors.newSingleThreadExecutor()?
> - a. Ejecuta tareas de manera concurrente mediante multiplexación en un único hilo del sistema operativo.
> - b. Mantiene un hilo activo principal y crea hilos auxiliares efímeros únicamente si la cola ilimitada supera las 100 tareas.
> - c. Garantiza la ejecución secuencial de las tareas de una en una en un único hilo y en estricto orden de llegada (FIFO).
> - d. Asigna un hilo dedicado que se destruye y vuelve a crear por cada tarea individual enviada al ejecutor.

> [!success]- Respuesta
>
> - c. ✅ Garantiza la ejecución secuencial de las tareas de una en una en un único hilo y en estricto orden de llegada (FIFO).
>
> *Por qué:* Un solo hilo que ejecuta las tareas de una en una y en orden de llegada. [[08 - Executor framework#8.6 FixedThreadPool|Ver 8.6 · FixedThreadPool]]

> [!question] P637 · Rechazo en un fixed pool
> ¿Bajo qué circunstancia un FixedThreadPool configurado con la cola por defecto (LinkedBlockingQueue) rechazará una tarea recién enviada?
> - a. Tan pronto como los hilos del pool estén ocupados y la cola contenga al menos una tarea en espera.
> - b. Si el tiempo promedio de espera en la cola de trabajo supera el límite predeterminado de 60 segundos.
> - c. Únicamente si el ejecutor ha sido cerrado previamente mediante shutdown() o shutdownNow().
> - d. Cuando el número de tareas activas supere el doble del parámetro maximumPoolSize.

> [!success]- Respuesta
>
> - c. ✅ Únicamente si el ejecutor ha sido cerrado previamente mediante shutdown() o shutdownNow().
>
> *Por qué:* Su cola no tiene límite y nunca se llena, así que solo rechaza si el ejecutor está cerrado. [[08 - Executor framework#8.6 FixedThreadPool|Ver 8.6 · FixedThreadPool]]

> [!question] P638 · CallerRunsPolicy
> ¿Qué sucede cuando una tarea es rechazada en un ejecutor configurado con la política ThreadPoolExecutor.CallerRunsPolicy?
> - a. Se destruye el hilo con más tiempo de inactividad para dar cabida a la ejecución de la tarea rechazada.
> - b. El hilo llamador se bloquea indefinidamente hasta que la cola de trabajo libere espacio.
> - c. La tarea se envía a una cola secundaria global administrada por la JVM.
> - d. La tarea se ejecuta de forma síncrona directamente en el hilo que intentó enviarla al ejecutor.

> [!success]- Respuesta
>
> - d. ✅ La tarea se ejecuta de forma síncrona directamente en el hilo que intentó enviarla al ejecutor.
>
> *Por qué:* La tarea rechazada la ejecuta el propio hilo que la envió. [[08 - Executor framework#8.6 FixedThreadPool|Ver 8.6 · FixedThreadPool]]

> [!question] P639 · CallerRunsPolicy como contrapresión
> ¿Por qué la política ThreadPoolExecutor.CallerRunsPolicy actúa como un mecanismo natural de control de flujo o contrapresión (backpressure)?
> - a. Porque al obligar al hilo productor a ejecutar la tarea rechazada, se ralentiza el ritmo de envío de nuevas tareas al pool.
> - b. Porque incrementa automáticamente el parámetro maximumPoolSize mientras el hilo productor está bloqueado.
> - c. Porque redirige el exceso de carga hacia un pool secundario configurado previamente en el servidor.
> - d. Porque detiene la producción de datos lanzando excepciones controladas de tiempo de espera hacia el cliente.

> [!success]- Respuesta
>
> - a. ✅ Porque al obligar al hilo productor a ejecutar la tarea rechazada, se ralentiza el ritmo de envío de nuevas tareas al pool.
>
> *Por qué:* Mientras el productor ejecuta la tarea no puede enviar más, y así se frena el ritmo de envío. [[08 - Executor framework#8.6 FixedThreadPool|Ver 8.6 · FixedThreadPool]]

> [!question] P640 · DiscardOldestPolicy
> En una situación de saturación con una cola limitada, ¿cuál es el comportamiento de la política ThreadPoolExecutor.DiscardOldestPolicy?
> - a. Finaliza el hilo que lleva más tiempo ejecutando una tarea e inserta la nueva en el pool de inmediato.
> - b. Cancela la ejecución de la tarea más antigua que esté actualmente en curso dentro del thread pool.
> - c. Descarta la tarea recién enviada y conserva intactas todas las tareas previamente encoladas.
> - d. Elimina la tarea no procesada que lleva más tiempo en la cola e intenta reenviar la tarea recién rechazada.

> [!success]- Respuesta
>
> - d. ✅ Elimina la tarea no procesada que lleva más tiempo en la cola e intenta reenviar la tarea recién rechazada.
>
> *Por qué:* Descarta la tarea más antigua de la cola y reintenta encolar la nueva. [[08 - Executor framework#8.6 FixedThreadPool|Ver 8.6 · FixedThreadPool]]

> [!question] P641 · Riesgo de la cola ilimitada
> ¿Cuál es el principal riesgo en producción de utilizar un FixedThreadPool con una LinkedBlockingQueue ilimitada ante un flujo de trabajo masivo y persistente?
> - a. Bloqueo de los hilos productores por contención excesiva en el candado único de inserción de la cola.
> - b. Elevada latencia causada por la expiración periódica de los hilos del núcleo del pool.
> - c. Agotamiento de la memoria heap y un posible error java.lang.OutOfMemoryError por la acumulación indefinida de tareas en cola.
> - d. Creación descontrolada de hilos nativos del sistema operativo que saturen la tabla de procesos de la JVM.

> [!success]- Respuesta
>
> - c. ✅ Agotamiento de la memoria heap y un posible error java.lang.OutOfMemoryError por la acumulación indefinida de tareas en cola.
>
> *Por qué:* Las tareas se acumulan sin fin hasta un `OutOfMemoryError`. [[08 - Executor framework#8.6 FixedThreadPool|Ver 8.6 · FixedThreadPool]]

> [!question] P642 · Pool grande para E/S
> ¿Por qué se recomienda un tamaño de pool mayor que el número de núcleos físicos para tareas intensivas en operaciones de Entrada/Salida (E/S)?
> - a. Porque la JVM requiere obligatoriamente un hilo dedicado por cada socket de red abierto.
> - b. Porque las operaciones de E/S deshabilitan la conmutación de contexto del sistema operativo en los núcleos activos.
> - c. Porque evita que la LinkedBlockingQueue entre en estado de contención durante la lectura de datos externos.
> - d. Porque los hilos pasan la mayor parte del tiempo bloqueados esperando respuestas de E/S, lo que permite a otros hilos aprovechar la CPU.

> [!success]- Respuesta
>
> - d. ✅ Porque los hilos pasan la mayor parte del tiempo bloqueados esperando respuestas de E/S, lo que permite a otros hilos aprovechar la CPU.
>
> *Por qué:* Los hilos pasan mucho tiempo bloqueados en E/S y mientras tanto otros aprovechan la CPU. [[08 - Executor framework#8.6 FixedThreadPool|Ver 8.6 · FixedThreadPool]]

> [!question] P643 · keepAliveTime del fixed pool
> En la configuración predefinida de Executors.newFixedThreadPool, ¿cuál es el tiempo de vida inactivo (keepAliveTime) de los hilos y qué implicación tiene?
> - a. Es de 60 segundos, tras los cuales los hilos sobrantes por encima de 1 son destruidos automáticamente.
> - b. Es infinito pero configurable dinámicamente en función del consumo global de memoria nativa.
> - c. Es equivalente a la duración máxima estimada de la tarea más larga almacenada en la cola de trabajo.
> - d. Es de 0 milisegundos, lo que significa que los hilos del pool nunca expiran ni son eliminados una vez creados.

> [!success]- Respuesta
>
> - d. ✅ Es de 0 milisegundos, lo que significa que los hilos del pool nunca expiran ni son eliminados una vez creados.
>
> *Por qué:* 0 ms; da igual porque core = máximo y los hilos nunca expiran. [[08 - Executor framework#8.6 FixedThreadPool|Ver 8.6 · FixedThreadPool]]

> [!question] P644 · DiscardPolicy
> ¿Cuál es el comportamiento de la política de rechazo ThreadPoolExecutor.DiscardPolicy ante la saturación de un ejecutor?
> - a. Suspende el hilo del productor durante un intervalo fijo antes de descartar la tarea definitivamente.
> - b. Lanza una excepción RejectedExecutionException de forma silenciosa capturada internamente por el pool.
> - c. Mueve la tarea rechazada a un almacenamiento temporal en disco para su posterior reintento.
> - d. Descarta silenciosamente la tarea rechazada sin ejecutarla ni lanzar ninguna excepción.

> [!success]- Respuesta
>
> - d. ✅ Descarta silenciosamente la tarea rechazada sin ejecutarla ni lanzar ninguna excepción.
>
> *Por qué:* Descarta la tarea sin ejecutarla y sin avisar. [[08 - Executor framework#8.6 FixedThreadPool|Ver 8.6 · FixedThreadPool]]

> [!question] P645 · newFixedThreadPool con ThreadFactory
> ¿Qué beneficio aporta utilizar la sobrecarga Executors.newFixedThreadPool(int nThreads, ThreadFactory threadFactory)?
> - a. Permite definir una política de rechazo personalizada directamente en la llamada al método factoría.
> - b. Modifica el tipo de cola interna pasando de una LinkedBlockingQueue a una ArrayBlockingQueue.
> - c. Habilita la reconversión dinámica del FixedThreadPool en un CachedThreadPool según la demanda.
> - d. Permite personalizar la creación de los hilos del pool, como asignar nombres descriptivos, prioridades o grupos de hilos.

> [!success]- Respuesta
>
> - d. ✅ Permite personalizar la creación de los hilos del pool, como asignar nombres descriptivos, prioridades o grupos de hilos.
>
> *Por qué:* Permite personalizar los hilos (nombres, prioridad, grupo...). [[08 - Executor framework#8.6 FixedThreadPool|Ver 8.6 · FixedThreadPool]]

> [!question] P646 · Cambiar la política de rechazo
> Si se desea modificar la política de rechazo de un ThreadPoolExecutor ya instanciado, ¿qué método debe invocarse?
> - a. setQueuePolicy(RejectedExecutionHandler handler)
> - b. setRejectedExecutionHandler(RejectedExecutionHandler handler)
> - c. setErrorHandler(RejectedExecutionHandler handler)
> - d. configureSaturationPolicy(RejectedExecutionHandler handler)

> [!success]- Respuesta
>
> - b. ✅ setRejectedExecutionHandler(RejectedExecutionHandler handler)
>
> *Por qué:* `setRejectedExecutionHandler(handler)`. [[08 - Executor framework#8.6 FixedThreadPool|Ver 8.6 · FixedThreadPool]]

> [!question] P647 · Política por defecto
> ¿Cuál es la política de rechazo por defecto que utiliza ThreadPoolExecutor cuando se emplean colas de capacidad limitada (como ArrayBlockingQueue) si no se especifica una personalizada?
> - a. ThreadPoolExecutor.DiscardPolicy
> - b. ThreadPoolExecutor.CallerRunsPolicy
> - c. ThreadPoolExecutor.AbortPolicy
> - d. ThreadPoolExecutor.DiscardOldestPolicy

> [!success]- Respuesta
>
> - c. ✅ ThreadPoolExecutor.AbortPolicy
>
> *Por qué:* `AbortPolicy` (lanza `RejectedExecutionException`). [[08 - Executor framework#8.6 FixedThreadPool|Ver 8.6 · FixedThreadPool]]

> [!question] P648 · Orden de la LinkedBlockingQueue
> ¿Cómo gestiona la LinkedBlockingQueue interna del FixedThreadPool las tareas que permanecen en espera?
> - a. Reordena las tareas asignando prioridad a aquellas con menor estimación de tiempo de ejecución.
> - b. Aplica una estrategia LIFO (Last In, First Out) para minimizar el tiempo de respuesta de las peticiones recientes.
> - c. Las entrega a los hilos trabajadores que quedan libres siguiendo un orden estricto FIFO (First In, First Out).
> - d. Mantiene las tareas agrupadas en lotes para entregarlas de forma simultánea a múltiples hilos.

> [!success]- Respuesta
>
> - c. ✅ Las entrega a los hilos trabajadores que quedan libres siguiendo un orden estricto FIFO (First In, First Out).
>
> *Por qué:* FIFO. [[08 - Executor framework#8.6 FixedThreadPool|Ver 8.6 · FixedThreadPool]]

> [!question] P649 · preStartCoreThreads() vs preStartAllCoreThreads()
> ¿En qué se diferencia el método preStartCoreThreads() de preStartAllCoreThreads() en la clase ThreadPoolExecutor?
> - a. preStartCoreThreads() crea los hilos en estado suspendido, mientras que preStartAllCoreThreads() los pone a ejecutar la cola inmediatamente.
> - b. preStartCoreThreads() solo funciona en SingleThreadExecutor, mientras que preStartAllCoreThreads() aplica a cualquier ThreadPoolExecutor.
> - c. preStartCoreThreads() inicia los hilos con prioridad baja, mientras que preStartAllCoreThreads() los inicia con prioridad normal.
> - d. preStartCoreThreads() inicia un único hilo central, mientras que preStartAllCoreThreads() inicia la totalidad de los hilos centrales del pool.

> [!success]- Respuesta
>
> - d. ✅ preStartCoreThreads() inicia un único hilo central, mientras que preStartAllCoreThreads() inicia la totalidad de los hilos centrales del pool.
>
> *Por qué:* El primero arranca un hilo base; el segundo, todos. [[08 - Executor framework#8.6 FixedThreadPool|Ver 8.6 · FixedThreadPool]]

> [!question] P650 · Cola del fixed pool
> En la implementación interna del método `Executors.newFixedThreadPool`, la cola de trabajo utilizada para almacenar las tareas pendientes es de tipo `______`

> [!success]- Respuesta
>
> ✅ `LinkedBlockingQueue`
>
> *Por qué:* Sin límite de capacidad. [[08 - Executor framework#8.6 FixedThreadPool|Ver 8.6 · FixedThreadPool]]

> [!question] P651 · keepAliveTime del fixed pool
> En la configuración interna de un `FixedThreadPool`, el parámetro de tiempo de vida de inactividad (`keepAliveTime`) está fijado en `______` milisegundos.

> [!success]- Respuesta
>
> ✅ **0**
>
> *Por qué:* `0L, TimeUnit.MILLISECONDS`. [[08 - Executor framework#8.6 FixedThreadPool|Ver 8.6 · FixedThreadPool]]

> [!question] P652 · Crear todos los hilos por adelantado
> Para evitar la latencia de creación perezosa de hilos al recibir las primeras tareas, la clase `ThreadPoolExecutor` ofrece el método `______` para forzar la creación e inicio de toda la capacidad del pool de manera anticipada.

> [!success]- Respuesta
>
> ✅ `preStartAllCoreThreads()`
>
> *Por qué:* Arranca todos los hilos base. [[08 - Executor framework#8.6 FixedThreadPool|Ver 8.6 · FixedThreadPool]]

> [!question] P653 · Crear un solo hilo por adelantado
> Si únicamente se desea inicializar por adelantado un solo hilo central en el ejecutor, se debe invocar el método `______` de la clase `ThreadPoolExecutor`.

> [!success]- Respuesta
>
> ✅ `preStartCoreThread()`
>
> *Por qué:* Arranca un hilo base. [[08 - Executor framework#8.6 FixedThreadPool|Ver 8.6 · FixedThreadPool]]

> [!question] P654 · Núcleos disponibles
> En Java, el método `Runtime.getRuntime(). ______ ` permite obtener de forma dinámica la cantidad de procesadores o núcleos disponibles para dimensionar el thread pool.

> [!success]- Respuesta
>
> ✅ `availableProcessors()`
>
> *Por qué:* `Runtime.getRuntime().availableProcessors()`. [[08 - Executor framework#8.6 FixedThreadPool|Ver 8.6 · FixedThreadPool]]

> [!question] P655 · Pool de un solo hilo
> El ejecutor de tipo `FixedThreadPool` extremo que garantiza la ejecución estrictamente secuencial de tareas en un único hilo se crea invocando a `Executors. ______ `.

> [!success]- Respuesta
>
> ✅ `newSingleThreadExecutor()`
>
> *Por qué:* Ejecución secuencial. [[08 - Executor framework#8.6 FixedThreadPool|Ver 8.6 · FixedThreadPool]]

> [!question] P656 · Política que lanza excepción
> La política de saturación por defecto que lanza una excepción al rechazar una tarea se denomina `ThreadPoolExecutor. ______ `.

> [!success]- Respuesta
>
> ✅ `AbortPolicy`
>
> *Por qué:* La de por defecto. [[08 - Executor framework#8.6 FixedThreadPool|Ver 8.6 · FixedThreadPool]]

> [!question] P657 · Ejecutar en el hilo emisor
> La política de rechazo `ThreadPoolExecutor. ______ ` ejecuta la tarea rechazada directamente en el hilo emisor que llamó al método de envío.

> [!success]- Respuesta
>
> ✅ `CallerRunsPolicy`
>
> *Por qué:* Contrapresión natural. [[08 - Executor framework#8.6 FixedThreadPool|Ver 8.6 · FixedThreadPool]]

> [!question] P658 · Descartar en silencio
> La política de saturación que elimina silenciosamente la tarea rechazada sin lanzar excepciones ni ejecutarla se denomina `ThreadPoolExecutor. ______ `.

> [!success]- Respuesta
>
> ✅ `DiscardPolicy`
>
> *Por qué:* Ni ejecuta ni avisa. [[08 - Executor framework#8.6 FixedThreadPool|Ver 8.6 · FixedThreadPool]]

> [!question] P659 · Descartar la más antigua
> Cuando se activa la política `ThreadPoolExecutor. ______ `, el ejecutor elimina la tarea que lleva más tiempo esperando en la cola para intentar encolar la nueva tarea entrante.

> [!success]- Respuesta
>
> ✅ `DiscardOldestPolicy`
>
> *Por qué:* Hace sitio a la nueva. [[08 - Executor framework#8.6 FixedThreadPool|Ver 8.6 · FixedThreadPool]]

> [!question] P660 · Política personalizada
> Para establecer una política de saturación personalizada en una instancia de `ThreadPoolExecutor`, se debe invocar el método ` ______ `.

> [!success]- Respuesta
>
> ✅ `setRejectedExecutionHandler()`
>
> *Por qué:* Recibe un `RejectedExecutionHandler`. [[08 - Executor framework#8.6 FixedThreadPool|Ver 8.6 · FixedThreadPool]]

> [!question] P661 · Orden de llegada
> Las tareas almacenadas en la `LinkedBlockingQueue` de un `FixedThreadPool` se procesan de forma predeterminada siguiendo el orden de llegada conocido por las siglas `______`

> [!success]- Respuesta
>
> ✅ **FIFO (*First In, First Out*)**
>
> *Por qué:* El primero que entra es el primero que sale. [[08 - Executor framework#8.6 FixedThreadPool|Ver 8.6 · FixedThreadPool]]

> [!question] P662 · Cola de capacidad cero
> La cola de trabajo de capacidad cero que requiere la presencia inmediata de un hilo libre para traspasar la tarea se llama `______`

> [!success]- Respuesta
>
> ✅ `SynchronousQueue`
>
> *Por qué:* Traspaso directo. [[08 - Executor framework#8.6 FixedThreadPool|Ver 8.6 · FixedThreadPool]]

> [!question] P663 · corePoolSize del fixed pool
> En la firma interna de `Executors.newFixedThreadPool()`, el valor de `corePoolSize` es idéntico al valor asignado a `______`

> [!success]- Respuesta
>
> ✅ `maximumPoolSize` (ambos `nThreads`)
>
> *Por qué:* Core y máximo valen lo mismo: `nThreads`. [[08 - Executor framework#8.6 FixedThreadPool|Ver 8.6 · FixedThreadPool]]

#### Cuestionario 8-7 · 8.7 Callable

> [!question] P664 · throws de call()
> La interfaz `Callable<V>` se diferencia principalmente de `Runnable` en que su método de ejecución devuelve un resultado de tipo V y está declarado para lanzar la clase base de excepciones comprobadas ` ______ `.

> [!success]- Respuesta
>
> ✅ `Exception`
>
> *Por qué:* `V call() throws Exception`. [[08 - Executor framework#8.7 Callable|Ver 8.7 · Callable]]

> [!question] P665 · Método de Callable
> El único método abstracto definido dentro de la interfaz funcional `Callable<V>` se denomina ` ______ `.

> [!success]- Respuesta
>
> ✅ `call()`
>
> *Por qué:* Su único método. [[08 - Executor framework#8.7 Callable|Ver 8.7 · Callable]]

> [!question] P666 · Retorno de run()
> A diferencia del método `call()` de `Callable<V>`, el método `run()` de la interfaz `Runnable` posee un tipo de retorno ` ______ `.

> [!success]- Respuesta
>
> ✅ `void`
>
> *Por qué:* No devuelve nada. [[08 - Executor framework#8.7 Callable|Ver 8.7 · Callable]]

> [!question] P667 · Procesar excepciones de tareas
> Para interceptar y procesar de forma personalizada las excepciones lanzadas por las tareas `Callable` una vez finalizadas, los ejecutores basados en `ThreadPoolExecutor` permiten sobrescribir el método protegido denominado ` ______ `.

> [!success]- Respuesta
>
> ✅ `afterExecute()`
>
> *Por qué:* `afterExecute(Runnable r, Throwable t)`. [[08 - Executor framework#8.7 Callable|Ver 8.7 · Callable]]

> [!question] P668 · Interfaz funcional
> Dado que la interfaz `Callable<V>` posee un único método abstracto, está anotada como una interfaz funcional, lo que permite instanciarla utilizando expresiones ` ______ `.

> [!success]- Respuesta
>
> ✅ **lambda**
>
> *Por qué:* `Callable<Integer> c = () -> 42;` [[08 - Executor framework#8.7 Callable|Ver 8.7 · Callable]]

> [!question] P669 · Excepciones no comprobadas
> Las excepciones que no requieren ser declaradas obligatoriamente en la cláusula `throws` de un método ni ser capturadas explícitamente se conocen como excepciones no comprobadas o ` ______ exceptions`.

> [!success]- Respuesta
>
> ✅ *unchecked*
>
> *Por qué:* Heredan de `RuntimeException`. [[08 - Executor framework#8.7 Callable|Ver 8.7 · Callable]]

> [!question] P670 · Tareas sin retorno
> Mientras que `Callable<V>` se utiliza para tareas con retorno o que pueden lanzar excepciones comprobadas, la interfaz ` ______ ` se emplea para operaciones más simples que no retornan un valor.

> [!success]- Respuesta
>
> ✅ `Runnable`
>
> *Por qué:* Para operaciones simples sin resultado. [[08 - Executor framework#8.7 Callable|Ver 8.7 · Callable]]

> [!question] P671 · Excepciones comprobadas
> Las excepciones que deben ser declaradas en la firma de un método o capturadas explícitamente en un bloque `try-catch` reciben el nombre de ` ______ exceptions`.

> [!success]- Respuesta
>
> ✅ *checked*
>
> *Por qué:* Hay que declararlas o capturarlas. [[08 - Executor framework#8.7 Callable|Ver 8.7 · Callable]]

> [!question] P672 · Dónde se relanzan
> Cuando una tarea `Callable` es ejecutada por el Executor framework, las excepciones lanzadas por `call()` se empaquetan internamente para ser relanzadas al invocar el método `get()` de la interfaz ` ______ `.

> [!success]- Respuesta
>
> ✅ `Future`
>
> *Por qué:* `get()` de `Future` las relanza envueltas. [[08 - Executor framework#8.7 Callable|Ver 8.7 · Callable]]

> [!question] P673 · Paquete de Callable
> La interfaz `Callable<V>` forma parte del marco de trabajo de concurrencia y se encuentra dentro del paquete `java.util. ______ `.

> [!success]- Respuesta
>
> ✅ `concurrent`
>
> *Por qué:* `java.util.concurrent.Callable`. [[08 - Executor framework#8.7 Callable|Ver 8.7 · Callable]]

> [!question] P674 · Tareas de execute()
> La principal limitación de la interfaz `Executor` base que motivó la adopción de `Callable<V>` es que su método `execute()` solo permitía enviar tareas de tipo ` ______ `.

> [!success]- Respuesta
>
> ✅ `Runnable`
>
> *Por qué:* `Executor.execute()` solo acepta `Runnable`. [[08 - Executor framework#8.7 Callable|Ver 8.7 · Callable]]

> [!question] P675 · Enviar un Callable
> En el marco de los ejecutores, el método principal para enviar una tarea `Callable<V>` a un `ExecutorService` y recibir una promesa de resultado es ` ______ `.

> [!success]- Respuesta
>
> ✅ `submit()`
>
> *Por qué:* `submit(Callable<T>)` devuelve `Future<T>`. [[08 - Executor framework#8.7 Callable|Ver 8.7 · Callable]]

> [!question] P676 · Excepción envolvente
> Si una tarea `Callable` lanza una excepción durante su ejecución asíncrona, al llamar al método `get()` del `Future` correspondiente se lanzará una excepción envolvente del tipo ` ______ Exception`.

> [!success]- Respuesta
>
> ✅ `Execution`
>
> *Por qué:* `ExecutionException`. [[08 - Executor framework#8.7 Callable|Ver 8.7 · Callable]]

> [!question] P677 · Excepción original
> Para acceder a la excepción original que provocó el fallo dentro del método `call()` de una tarea `Callable`, se debe utilizar el método ` ______ ()` sobre la excepción `ExecutionException` capturada.

> [!success]- Respuesta
>
> ✅ `getCause`
>
> *Por qué:* `e.getCause()` devuelve la excepción lanzada en `call()`. [[08 - Executor framework#8.7 Callable|Ver 8.7 · Callable]]

> [!question] P678 · Retorno de submit()
> A diferencia del método `execute()`, los métodos de envío de tareas en `ExecutorService` devuelven un objeto de la interfaz ` ______ ` para controlar el estado del procesamiento.

> [!success]- Respuesta
>
> ✅ `Future`
>
> *Por qué:* Permite controlar la tarea y obtener el resultado. [[08 - Executor framework#8.7 Callable|Ver 8.7 · Callable]]

> [!question] P679 · Terminar con excepción
> Una tarea representable por `Callable<V>` cuya ejecución concluye mediante el lanzamiento de una excepción se clasifica como una finalización de tipo ` ______ `.

> [!success]- Respuesta
>
> ✅ **excepcional**
>
> *Por qué:* Terminar lanzando una excepción es una finalización excepcional (anómala); terminar devolviendo el valor es la normal. [[08 - Executor framework#8.7 Callable|Ver 8.7 · Callable]]

#### Cuestionario 8-8 · 8.8 Future

> [!question] P680 · Qué es un Future
> ¿Qué representa conceptualmente un objeto que implementa la interfaz java.util.concurrent.Future en el Executor framework?
> - a. Un envoltorio ligero alrededor de un hilo del sistema operativo para gestionar su pila de ejecución.
> - b. Una factoría encargada de instanciar hilos personalizados para el thread pool.
> - c. Una cola bloqueante de tareas pendiendes que se encarga de asignar prioridad de procesamiento.
> - d. Una promesa o representación del resultado futuro de una computación asíncrona enviada a un ejecutor.

> [!success]- Respuesta
>
> - d. ✅ Una promesa o representación del resultado futuro de una computación asíncrona enviada a un ejecutor.
>
> *Por qué:* Una promesa del resultado de una computación asíncrona. [[08 - Executor framework#8.8 Future|Ver 8.8 · Future]]

> [!question] P681 · get() sin terminar
> Si un hilo invoca el método get() sobre un objeto Future cuya tarea asociada aún no ha terminado de ejecutarse, ¿cuál es el comportamiento del hilo llamador?
> - a. Retorna inmediatamente un valor nulo y permite al hilo continuar sin esperar.
> - b. Cancela automáticamente la tarea en ejecución para evitar esperas indefinidas.
> - c. Se bloquea y entra en estado de espera hasta que la tarea concluya su ejecución.
> - d. Lanza inmediatamente una excepción IllegalStateException al no estar listo el resultado.

> [!success]- Respuesta
>
> - c. ✅ Se bloquea y entra en estado de espera hasta que la tarea concluya su ejecución.
>
> *Por qué:* Bloquea al hilo hasta que la tarea termina. [[08 - Executor framework#8.8 Future|Ver 8.8 · Future]]

> [!question] P682 · get() de tarea cancelada
> ¿Qué excepción lanza el método get() cuando se intenta acceder al resultado de una tarea que fue cancelada previamente?
> - a. InterruptedException
> - b. TimeoutException
> - c. ExecutionException
> - d. CancellationException

> [!success]- Respuesta
>
> - d. ✅ CancellationException
>
> *Por qué:* `CancellationException`. [[08 - Executor framework#8.8 Future|Ver 8.8 · Future]]

> [!question] P683 · Excepción en call() y get()
> Si el método call() de una tarea Callable lanza una excepción durante su ejecución en el executor, ¿cómo se propaga dicha excepción al invocar get()?
> - a. Se ignora silenciosamente y el método get() retorna null.
> - b. El método get() lanza una ExecutionException que encapsula la excepción original.
> - c. Se cancela el ejecutor completo y se finalizan los demás hilos activos.
> - d. Se relanza exactamente la misma excepción original sin ninguna modificación.

> [!success]- Respuesta
>
> - b. ✅ El método get() lanza una ExecutionException que encapsula la excepción original.
>
> *Por qué:* `get()` lanza `ExecutionException` con la original dentro (`getCause()`). [[08 - Executor framework#8.8 Future|Ver 8.8 · Future]]

> [!question] P684 · Excepción extra de get(timeout)
> ¿Qué excepción adicional puede lanzar la versión sobrecargada get(long timeout, TimeUnit unit) que no lanza el método get() sin parámetros?
> - a. IllegalStateException
> - b. IllegalArgumentException
> - c. TimeoutException
> - d. RejectedExecutionException

> [!success]- Respuesta
>
> - c. ✅ TimeoutException
>
> *Por qué:* `TimeoutException` si no termina a tiempo. [[08 - Executor framework#8.8 Future|Ver 8.8 · Future]]

> [!question] P685 · cancel() sobre tarea terminada
> ¿Cuál es el resultado de invocar cancel(boolean mayInterruptIfRunning) sobre un Future cuya tarea ya ha concluido su ejecución satisfactoriamente?
> - a. Lanza una IllegalStateException señalando que el estado es terminal.
> - b. Retorna false porque una tarea finalizada ya no puede ser cancelada.
> - c. Interrumpe el hilo llamador para notificar la inefectividad de la llamada.
> - d. Retorna true y borra el resultado almacenado en el Future.

> [!success]- Respuesta
>
> - b. ✅ Retorna false porque una tarea finalizada ya no puede ser cancelada.
>
> *Por qué:* Devuelve `false`: una tarea acabada no se puede cancelar. [[08 - Executor framework#8.8 Future|Ver 8.8 · Future]]

> [!question] P686 · cancel(true) en cola
> Cuando una tarea aún se encuentra en la cola de espera del executor sin haber iniciado su ejecución y se invoca cancel(true), ¿qué sucede?
> - a. Se marca la tarea como cancelada, se impide su ejecución futura y el método retorna true.
> - b. El método cancel() retorna false porque la tarea aún no tiene un hilo asignado.
> - c. La tarea se ejecuta de todos modos pero se descarta su resultado.
> - d. Se lanza una InterruptedException en el hilo de la cola de trabajo.

> [!success]- Respuesta
>
> - a. ✅ Se marca la tarea como cancelada, se impide su ejecución futura y el método retorna true.
>
> *Por qué:* Se marca cancelada, ya no se ejecutará y devuelve `true`. [[08 - Executor framework#8.8 Future|Ver 8.8 · Future]]

> [!question] P687 · cancel(true) en ejecución
> Si una tarea se encuentra actualmente en ejecución y se invoca cancel(true), ¿cuál es el procedimiento que sigue el Executor framework?
> - a. Marca la tarea como cancelada, retorna true e intenta interrumpir el hilo llamando a Thread.interrupt().
> - b. Ignora el parámetro booleano y espera a que la tarea termine sin enviar interrupciones.
> - c. Detiene inmediatamente el proceso de la JVM para forzar la cancelación.
> - d. Retorna false porque las tareas en ejecución no admiten intentos de interrupción.

> [!success]- Respuesta
>
> - a. ✅ Marca la tarea como cancelada, retorna true e intenta interrumpir el hilo llamando a Thread.interrupt().
>
> *Por qué:* La marca cancelada, devuelve `true` e interrumpe el hilo con `interrupt()`. [[08 - Executor framework#8.8 Future|Ver 8.8 · Future]]

> [!question] P688 · Detener tras cancel(true)
> Para que una tarea en ejecución se detenga efectivamente tras recibir una llamada a cancel(true), ¿qué requisito debe cumplir el código de la tarea?
> - a. Debe invocar de manera recurrente el método Future.resultNow().
> - b. Debe extender explícitamente la clase ThreadPoolExecutor.
> - c. Debe estar envuelta obligatoriamente dentro de un bloque try-with-resources.
> - d. Debe cooperar con la interrupción, comprobando el estado del hilo o respondiendo a InterruptedException.

> [!success]- Respuesta
>
> - d. ✅ Debe cooperar con la interrupción, comprobando el estado del hilo o respondiendo a InterruptedException.
>
> *Por qué:* La tarea tiene que colaborar con la interrupción (comprobarla o responder a `InterruptedException`). [[08 - Executor framework#8.8 Future|Ver 8.8 · Future]]

> [!question] P689 · isDone() tras una excepción
> ¿Qué valor retorna el método isDone() cuando una tarea finaliza debido a que su método call() lanzó una excepción no capturada?
> - a. Retorna true, ya que la tarea ha alcanzado un estado terminal de finalización.
> - b. Lanza una ExecutionException al consultar el estado.
> - c. Retorna false, porque solo las ejecuciones con éxito se consideran completadas.
> - d. Retorna null hasta que se capture la excepción mediante get().

> [!success]- Respuesta
>
> - a. ✅ Retorna true, ya que la tarea ha alcanzado un estado terminal de finalización.
>
> *Por qué:* `true`: lanzar excepción también es terminar. [[08 - Executor framework#8.8 Future|Ver 8.8 · Future]]

> [!question] P690 · isDone() tras cancelar
> Si una tarea es cancelada con éxito antes de iniciar su ejecución, ¿cuál es el resultado de invocar el método isDone() sobre su Future?
> - a. Retorna false, porque la tarea nunca llegó a ejecutarse.
> - b. Retorna un valor indeterminado dependiendo del tipo de ejecutor.
> - c. Lanza una CancellationException.
> - d. Retorna true, dado que la cancelación finaliza el ciclo de vida de la tarea.

> [!success]- Respuesta
>
> - d. ✅ Retorna true, dado que la cancelación finaliza el ciclo de vida de la tarea.
>
> *Por qué:* `true`: la cancelación también termina el ciclo de vida. [[08 - Executor framework#8.8 Future|Ver 8.8 · Future]]

> [!question] P691 · isCancelled() vs isDone()
> ¿En qué se diferencia el método isCancelled() del método isDone() en la interfaz Future?
> - a. isCancelled() es un método bloqueante y isDone() es no bloqueante.
> - b. isCancelled() solo retorna true si la tarea fue cancelada expresamente, mientras que isDone() es true para cualquier finalización.
> - c. isCancelled() fue introducido en Java 19 y isDone() existe desde Java 5.
> - d. isCancelled() lanza una excepción si la tarea terminó con éxito.

> [!success]- Respuesta
>
> - b. ✅ isCancelled() solo retorna true si la tarea fue cancelada expresamente, mientras que isDone() es true para cualquier finalización.
>
> *Por qué:* `isCancelled()` solo si se canceló; `isDone()` para cualquier final (éxito, excepción o cancelación). [[08 - Executor framework#8.8 Future|Ver 8.8 · Future]]

> [!question] P692 · Métodos no bloqueantes de Java 19
> ¿Cuáles son los métodos no bloqueantes añadidos a la interfaz Future a partir de Java 19 para consultar el resultado o la excepción de una tarea completada?
> - a. getNow() y pollResult()
> - b. resultNow() y exceptionNow()
> - c. awaitResult() y clearException()
> - d. fetchResult() y catchException()

> [!success]- Respuesta
>
> - b. ✅ resultNow() y exceptionNow()
>
> *Por qué:* `resultNow()` y `exceptionNow()`. [[08 - Executor framework#8.8 Future|Ver 8.8 · Future]]

> [!question] P693 · resultNow() sin éxito
> ¿Qué ocurre si se invoca el método resultNow() de Java 19 en un Future cuyo estado actual es RUNNING o FAILED?
> - a. Lanza una excepción no comprobada IllegalStateException.
> - b. Se bloquea hasta que el estado cambie a SUCCESS.
> - c. Lanza una checked exception de tipo ExecutionException.
> - d. Retorna null sin lanzar ninguna excepción.

> [!success]- Respuesta
>
> - a. ✅ Lanza una excepción no comprobada IllegalStateException.
>
> *Por qué:* Lanza `IllegalStateException` si la tarea no terminó con éxito. [[08 - Executor framework#8.8 Future|Ver 8.8 · Future]]

> [!question] P694 · exceptionNow()
> ¿Bajo qué condición específica el método exceptionNow() de Java 19 retorna con éxito el objeto Throwable de una tarea?
> - a. En cualquier momento, bloqueando el hilo si la tarea está en ejecución.
> - b. Cuando la tarea finaliza correctamente con un valor de retorno.
> - c. Si la tarea fue cancelada mediante cancel(false).
> - d. Únicamente si la tarea ha completado su ejecución lanzando una excepción (estado FAILED).

> [!success]- Respuesta
>
> - d. ✅ Únicamente si la tarea ha completado su ejecución lanzando una excepción (estado FAILED).
>
> *Por qué:* Solo si la tarea terminó lanzando una excepción (FAILED). [[08 - Executor framework#8.8 Future|Ver 8.8 · Future]]

> [!question] P695 · resultNow() en streams
> ¿Cuál es una ventaja clave de resultNow() frente a get() al procesar colecciones de Future mediante Streams y lambdas en Java 19?
> - a. Garantiza un menor consumo de memoria en el Heap de la JVM.
> - b. Fuerza la ejecución síncrona de las tareas pendientes en el hilo principal.
> - c. No declara ni requiere capturar checked exceptions como InterruptedException o ExecutionException.
> - d. Permite modificar el resultado devuelto por la tarea antes de extraerlo.

> [!success]- Respuesta
>
> - c. ✅ No declara ni requiere capturar checked exceptions como InterruptedException o ExecutionException.
>
> *Por qué:* No declara excepciones comprobadas, así que cabe en una lambda sin `try-catch`. [[08 - Executor framework#8.8 Future|Ver 8.8 · Future]]

> [!question] P696 · Future.State
> ¿Cuáles son los valores posibles que componen el enum Future.State introducido en Java 19?
> - a. STARTED, FINISHED, ERROR, INTERRUPTED
> - b. NEW, WAITING, BLOCKED, TERMINATED
> - c. RUNNING, SUCCESS, FAILED, CANCELLED
> - d. PENDING, PROCESSING, COMPLETED, REJECTED

> [!success]- Respuesta
>
> - c. ✅ RUNNING, SUCCESS, FAILED, CANCELLED
>
> *Por qué:* `RUNNING`, `SUCCESS`, `FAILED` y `CANCELLED`. [[08 - Executor framework#8.8 Future|Ver 8.8 · Future]]

> [!question] P697 · Filtrar tareas exitosas
> En el ejemplo de código de Java 19 del texto, ¿cómo se asegura el programa de invocar resultNow() solo sobre tareas exitosas?
> - a. Verificando que resultNow() no devuelva un valor nulo.
> - b. Llamando a executor.shutdownNow() antes de procesar el stream.
> - c. Capturando la excepción TimeoutException dentro de un bloque try-catch en la lambda.
> - d. Filtrando el stream con el predicado f.state() == Future.State.SUCCESS después de llamar a invokeAll().

> [!success]- Respuesta
>
> - d. ✅ Filtrando el stream con el predicado f.state() == Future.State.SUCCESS después de llamar a invokeAll().
>
> *Por qué:* Tras `invokeAll()` se filtra con `f.state() == Future.State.SUCCESS` y luego se llama a `resultNow()`. [[08 - Executor framework#8.8 Future|Ver 8.8 · Future]]

> [!question] P698 · Interrumpir un get()
> Si un hilo se encuentra bloqueado en la llamada a get() y otro hilo interrumpe a este hilo llamador mediante interrupt(), ¿qué excepción recibe el hilo bloqueado?
> - a. InterruptedException
> - b. CancellationException
> - c. IllegalThreadStateException
> - d. ExecutionException

> [!success]- Respuesta
>
> - a. ✅ InterruptedException
>
> *Por qué:* El hilo bloqueado recibe `InterruptedException`. [[08 - Executor framework#8.8 Future|Ver 8.8 · Future]]

> [!question] P699 · resultNow() más eficiente
> ¿Por qué el método resultNow() resulta más eficiente que get() cuando ya se sabe que todas las tareas han finalizado?
> - a. Porque accede directamente al resultado almacenado sin activar el mecanismo de bloqueo y sincronización de hilos.
> - b. Porque elimina automáticamente los objetos Future del recolector de basura.
> - c. Porque compila las expresiones lambda directamente en código nativo de la máquina.
> - d. Porque ejecuta la tarea en el hilo local en lugar de usar el thread pool.

> [!success]- Respuesta
>
> - a. ✅ Porque accede directamente al resultado almacenado sin activar el mecanismo de bloqueo y sincronización de hilos.
>
> *Por qué:* Lee el resultado ya guardado sin pasar por el mecanismo de espera y sincronización. [[08 - Executor framework#8.8 Future|Ver 8.8 · Future]]

> [!question] P700 · get() de una tarea cancelada
> Al invocar al método `get()` de un objeto `Future`, si la tarea asíncrona fue cancelada previamente mediante `cancel()`, el método lanzará la excepción no comprobada denominada `______`

> [!success]- Respuesta
>
> ✅ `CancellationException`
>
> *Por qué:* Excepción no comprobada. [[08 - Executor framework#8.8 Future|Ver 8.8 · Future]]

> [!question] P701 · cancel(true) en ejecución
> En el método `cancel(boolean mayInterruptIfRunning)` de la interfaz `Future`, si la tarea ya está en ejecución y el parámetro se pasa como `true`, el ejecutor intentará interrumpir el hilo de trabajo mediante la llamada al método `______`

> [!success]- Respuesta
>
> ✅ `interrupt()`
>
> *Por qué:* Se interrumpe el hilo trabajador. [[08 - Executor framework#8.8 Future|Ver 8.8 · Future]]

> [!question] P702 · Excepción envolvente
> Si durante la ejecución de una tarea `Callable` se produce una excepción no capturada, el método `Future.get()` la envolverá y la relanzará dentro de una excepción comprobada de tipo `______`

> [!success]- Respuesta
>
> ✅ `ExecutionException`
>
> *Por qué:* Su causa (`getCause()`) es la excepción original. [[08 - Executor framework#8.8 Future|Ver 8.8 · Future]]

> [!question] P703 · Resultado sin bloquear (Java 19)
> Introducido en Java 19, el método no bloqueante que permite acceder inmediatamente al resultado de un `Future` completado con éxito sin declarar checked exceptions es `______`

> [!success]- Respuesta
>
> ✅ `resultNow()`
>
> *Por qué:* No declara excepciones comprobadas. [[08 - Executor framework#8.8 Future|Ver 8.8 · Future]]

> [!question] P704 · resultNow() sin éxito
> Si se invoca el método `resultNow()` sobre una instancia de `Future` cuya tarea aún no ha terminado o falló con una excepción, se lanzará una excepción no comprobada de tipo `______`

> [!success]- Respuesta
>
> ✅ `IllegalStateException`
>
> *Por qué:* Si la tarea no ha terminado, falló o se canceló. [[08 - Executor framework#8.8 Future|Ver 8.8 · Future]]

> [!question] P705 · Excepción original
> Para extraer la excepción original no capturada que causó el fallo de una tarea dentro de una `ExecutionException`, se debe invocar el método `______`

> [!success]- Respuesta
>
> ✅ `getCause()`
>
> *Por qué:* Sobre la `ExecutionException` capturada. [[08 - Executor framework#8.8 Future|Ver 8.8 · Future]]

> [!question] P706 · Excepción sin bloquear (Java 19)
> Para consultar de forma no bloqueante en Java 19 la excepción producida por una tarea asíncrona fallida, sin lidiar con excepciones comprobadas, se utiliza el método `______`

> [!success]- Respuesta
>
> ✅ `exceptionNow()`
>
> *Por qué:* Devuelve el `Throwable` de una tarea fallida. [[08 - Executor framework#8.8 Future|Ver 8.8 · Future]]

> [!question] P707 · Retorno de state()
> El método `state()`, introducido en Java 19 en la interfaz `Future`, retorna una constante perteneciente al tipo enumerado `______`

> [!success]- Respuesta
>
> ✅ `Future.State`
>
> *Por qué:* Enumerado con `RUNNING`, `SUCCESS`, `FAILED` y `CANCELLED`. [[08 - Executor framework#8.8 Future|Ver 8.8 · Future]]

> [!question] P708 · Terminó bien
> En el enumerado `Future.State`, la constante que representa que la tarea se completó correctamente devolviendo un valor es `______`

> [!success]- Respuesta
>
> ✅ `SUCCESS`
>
> *Por qué:* Completada con un valor. [[08 - Executor framework#8.8 Future|Ver 8.8 · Future]]

> [!question] P709 · Terminó con excepción
> En el enumerado `Future.State`, la constante que indica que la tarea asíncrona terminó debido a una excepción no capturada es `______`

> [!success]- Respuesta
>
> ✅ `FAILED`
>
> *Por qué:* Completada lanzando una excepción. [[08 - Executor framework#8.8 Future|Ver 8.8 · Future]]

> [!question] P710 · En ejecución
> En el enumerado `Future.State`, la constante que indica que la tarea asíncrona se encuentra actualmente en proceso de ejecución por un hilo es `______`

> [!success]- Respuesta
>
> ✅ `RUNNING`
>
> *Por qué:* Aún no ha terminado. [[08 - Executor framework#8.8 Future|Ver 8.8 · Future]]

> [!question] P711 · Cancelada
> En el enumerado `Future.State`, la constante asociada a una tarea que fue abortada antes de comenzar o interrumpida durante su ejecución es `______`

> [!success]- Respuesta
>
> ✅ `CANCELLED`
>
> *Por qué:* Cancelada antes de empezar o durante la ejecución. [[08 - Executor framework#8.8 Future|Ver 8.8 · Future]]

> [!question] P712 · get() con tiempo agotado
> A diferencia de `get()`, la versión sobrecargada `get(long timeout, TimeUnit unit)` lanzará la excepción comprobada `______` si el tiempo límite expira antes de completar la tarea.

> [!success]- Respuesta
>
> ✅ `TimeoutException`
>
> *Por qué:* Comprobada. [[08 - Executor framework#8.8 Future|Ver 8.8 · Future]]

> [!question] P713 · Interrupción en get()
> Si el hilo que espera en el método `Future.get()` es interrumpido externamente durante el bloqueo, se lanzará la excepción comprobada `______`

> [!success]- Respuesta
>
> ✅ `InterruptedException`
>
> *Por qué:* La recibe el hilo que esperaba. [[08 - Executor framework#8.8 Future|Ver 8.8 · Future]]

> [!question] P714 · cancel() sobre tarea terminada
> Si una tarea ya completó su ejecución de forma normal, una llamada posterior al método `cancel(boolean mayInterruptIfRunning)` devolverá el valor booleano `______`

> [!success]- Respuesta
>
> ✅ `false`
>
> *Por qué:* Ya no se puede cancelar. [[08 - Executor framework#8.8 Future|Ver 8.8 · Future]]

> [!question] P715 · ¿Fue cancelada?
> Para verificar si una tarea asociada a un objeto `Future` fue marcada previamente para ser anulada, se utiliza el método de consulta `______`

> [!success]- Respuesta
>
> ✅ `isCancelled()`
>
> *Por qué:* `true` si se canceló antes de terminar normalmente. [[08 - Executor framework#8.8 Future|Ver 8.8 · Future]]

#### Cuestionario 8-9 · 8.9 Métodos de envío de tareas en la interfaz ExecutorService

> [!question] P716 · execute() vs submit()
> ¿Cuál es la diferencia fundamental entre el método execute(Runnable) definido en Executor y los métodos submit() definidos en ExecutorService?
> - a. execute() es un método bloqueante que espera la finalización de la tarea, mientras que submit() es asíncrono.
> - b. execute() lanza una excepción de tipo ExecutionException de forma directa, mientras que submit() captura todas las excepciones.
> - c. execute() permite enviar tareas Callable, mientras que submit() solo admite objetos Runnable.
> - d. execute() no retorna ningún valor ni permite rastrear la tarea, mientras que submit() retorna un objeto Future para controlar y consultar la tarea.

> [!success]- Respuesta
>
> - d. ✅ execute() no retorna ningún valor ni permite rastrear la tarea, mientras que submit() retorna un objeto Future para controlar y consultar la tarea.
>
> *Por qué:* `execute()` devuelve `void`; `submit()` devuelve un `Future` para controlar y consultar la tarea. Los dos son asíncronos. [[08 - Executor framework#8.9 Métodos de envío de tareas en la interfaz ExecutorService|Ver 8.9 · Métodos de envío de tareas en la interfaz ExecutorService]]

> [!question] P717 · Excepción en invokeAll()
> Un desarrollador envía una colección de 5 tareas `Callable` a un `ExecutorService` mediante `invokeAll()`. Durante la ejecución, la tercera tarea lanza una `IllegalArgumentException`. ¿Qué sucede cuando el hilo principal llama al método `get()` sobre el `Future` correspondiente a esa tercera tarea?
> - a. Se cancelan inmediatamente todas las demás tareas pendientes y se lanza una `CancellationException` global.
> - b. El método `get()` retorna `null` y la excepción se registra de forma silenciosa en la factoría de hilos.
> - c. Se lanza directamente la `IllegalArgumentException` sin ningún tipo de envoltorio.
> - d. Se lanza una `ExecutionException` cuya causa (`getCause()`) es la `IllegalArgumentException` original.

> [!success]- Respuesta
>
> - d. ✅ Se lanza una `ExecutionException` cuya causa (`getCause()`) es la `IllegalArgumentException` original.
>
> *Por qué:* El `get()` de ese `Future` lanza `ExecutionException` con la `IllegalArgumentException` como causa; las demás tareas no se ven afectadas. [[08 - Executor framework#8.9 Métodos de envío de tareas en la interfaz ExecutorService|Ver 8.9 · Métodos de envío de tareas en la interfaz ExecutorService]]

> [!question] P718 · get() de submit(Runnable)
> Al invocar submit(Runnable task) en un ExecutorService, ¿qué valor devuelve la llamada a get() sobre el objeto Future retornado cuando la tarea finaliza correctamente?
> - a. Devuelve siempre null.
> - b. Lanza una excepción UnsupportedOperationException por no ser una tarea Callable.
> - c. Devuelve un objeto de tipo Boolean indicando true si finalizó con éxito.
> - d. Devuelve una instancia de la propia clase Runnable ejecutada.

> [!success]- Respuesta
>
> - a. ✅ Devuelve siempre null.
>
> *Por qué:* Devuelve `null` al terminar bien. [[08 - Executor framework#8.9 Métodos de envío de tareas en la interfaz ExecutorService|Ver 8.9 · Métodos de envío de tareas en la interfaz ExecutorService]]

> [!question] P719 · submit(Runnable, T result)
> ¿Cuál es la función del segundo argumento en la sobrecarga submit(Runnable task, T result)?
> - a. Servir como un manejador de excepciones personalizado para fallos durante la ejecución del Runnable.
> - b. Establecer el tiempo límite máximo de ejecución para el Runnable enviado.
> - c. Proporcionar un valor predeterminado que será devuelto por Future.get() si la tarea Runnable se completa con éxito.
> - d. Pasar un objeto de entrada que se inyecta como parámetro en el método run() del Runnable.

> [!success]- Respuesta
>
> - c. ✅ Proporcionar un valor predeterminado que será devuelto por Future.get() si la tarea Runnable se completa con éxito.
>
> *Por qué:* `result` es lo que devolverá `get()` si el `Runnable` termina bien. [[08 - Executor framework#8.9 Métodos de envío de tareas en la interfaz ExecutorService|Ver 8.9 · Métodos de envío de tareas en la interfaz ExecutorService]]

> [!question] P720 · invokeAny()
> ¿Cuáles de los siguientes comportamientos son característicos del método `invokeAny()` de la interfaz `ExecutorService`? (Selecciona todas las opciones correctas)
> - a. Cancela automáticamente el resto de tareas en ejecución o pendientes tan pronto como una de ellas completa con éxito.
> - b. Lanza una `ExecutionException` si todas las tareas de la colección finalizan con excepción sin que ninguna tenga éxito.
> - c. Bloquea el hilo invocador hasta que todas las tareas de la colección completen su ejecución.
> - d. Retorna directamente el valor devuelto por la primera tarea que finalice exitosamente, en lugar de retornar un objeto `Future`.

> [!success]- Respuesta
>
> - a. ✅ Cancela automáticamente el resto de tareas en ejecución o pendientes tan pronto como una de ellas completa con éxito.
> - b. ✅ Lanza una `ExecutionException` si todas las tareas de la colección finalizan con excepción sin que ninguna tenga éxito.
> - d. ✅ Retorna directamente el valor devuelto por la primera tarea que finalice exitosamente, en lugar de retornar un objeto `Future`.
>
> *Por qué:* Devuelve directamente el resultado de la primera tarea con éxito, cancela las demás y lanza `ExecutionException` si fallan todas. No espera a todas (c falsa). [[08 - Executor framework#8.9 Métodos de envío de tareas en la interfaz ExecutorService|Ver 8.9 · Métodos de envío de tareas en la interfaz ExecutorService]]

> [!question] P721 · Excepción en call()
> Si una tarea Callable enviada mediante submit(Callable task) lanza una excepción no capturada dentro de su método call(), ¿qué ocurre al invocar Future.get()?
> - a. El método get() retorna null y silencia la excepción de la tarea.
> - b. El método get() lanza una ExecutionException que envuelve la excepción original producida.
> - c. El método get() lanza una InterruptedException inmediatamente.
> - d. El hilo principal de la aplicación finaliza inmediatamente sin posibilidad de captura.

> [!success]- Respuesta
>
> - b. ✅ El método get() lanza una ExecutionException que envuelve la excepción original producida.
>
> *Por qué:* `get()` lanza `ExecutionException` con la original dentro. [[08 - Executor framework#8.9 Métodos de envío de tareas en la interfaz ExecutorService|Ver 8.9 · Métodos de envío de tareas en la interfaz ExecutorService]]

> [!question] P722 · scheduleAtFixedRate con tarea lenta
> Un proceso periódico se programa en un `ScheduledThreadPoolExecutor` mediante `scheduleAtFixedRate(task, 1, 5, TimeUnit.SECONDS)`. Si la tarea tarda 8 segundos en completar su primera iteración, ¿cuándo comenzará la segunda iteración?
> - a. Comenzará exactamente a los 5 segundos del inicio de la primera iteración, ejecutándose en un hilo paralelo.
> - b. Comenzará exactamente 5 segundos después de la finalización de la primera iteración (13 segundos después del inicio).
> - c. Comenzará inmediatamente al finalizar la primera iteración, sin ejecutarse de forma concurrente pero sin esperar los 5 segundos de intervalo.
> - d. Se cancelará automáticamente la tarea periódica al haberse producido un desbordamiento del tiempo de ejecución programado.

> [!success]- Respuesta
>
> - c. ✅ Comenzará inmediatamente al finalizar la primera iteración, sin ejecutarse de forma concurrente pero sin esperar los 5 segundos de intervalo.
>
> *Por qué:* Si una ejecución dura más que el periodo, la siguiente empieza nada más acabar la anterior; nunca se solapan. [[08 - Executor framework#8.9 Métodos de envío de tareas en la interfaz ExecutorService|Ver 8.9 · Métodos de envío de tareas en la interfaz ExecutorService]]

> [!question] P723 · Firma de submit(Callable)
> En la interfaz ExecutorService, ¿cuál es la firma exacta del método submit para enviar una tarea Callable?
> - a. `Future submit(Callable task)`
> - b. CallableFuture submit(Callable task)
> - c. `<T> T submit(Callable<T> task)`
> - d. `<T> Future<T> submit(Callable<T> task)`

> [!success]- Respuesta
>
> - d. ✅ `<T> Future<T> submit(Callable<T> task)`
>
> *Por qué:* `<T> Future<T> submit(Callable<T> task)`. (El texto de Moodle perdió los `<...>`: la d es la que empezaba por `<T>`; la a era sin genérico y la c devolvía `T`.) [[08 - Executor framework#8.9 Métodos de envío de tareas en la interfaz ExecutorService|Ver 8.9 · Métodos de envío de tareas en la interfaz ExecutorService]]

> [!question] P724 · result si run() falla
> En el uso de submit(Runnable task, T result), ¿qué ocurre con el objeto result si el método run() de la tarea finaliza abruptamente por una excepción no controlada?
> - a. El método Future.get() lanzará una ExecutionException y el objeto result nunca será retornado.
> - b. El valor result es modificado por el framework para contener el mensaje del fallo.
> - c. El ejecutor descarta la excepción y devuelve null al llamar a get().
> - d. El método Future.get() devolverá el objeto result de todos modos.

> [!success]- Respuesta
>
> - a. ✅ El método Future.get() lanzará una ExecutionException y el objeto result nunca será retornado.
>
> *Por qué:* `get()` lanza `ExecutionException` y `result` nunca se devuelve. [[08 - Executor framework#8.9 Métodos de envío de tareas en la interfaz ExecutorService|Ver 8.9 · Métodos de envío de tareas en la interfaz ExecutorService]]

> [!question] P725 · CallerRunsPolicy
> En la política de saturación `ThreadPoolExecutor.CallerRunsPolicy`, ¿qué efecto ocurre cuando el pool de hilos y su cola de trabajo están completamente llenos y se intenta enviar una nueva tarea?
> - a. La tarea se descarta en silencio sin ejecutar ninguna acción ni lanzar excepciones.
> - b. El ejecutor lanza de inmediato una `RejectedExecutionException` hacia el código invocador.
> - c. La tarea más antigua en la cola de trabajo es descartada silenciosamente para alojar la nueva tarea.
> - d. El hilo cliente que llamó al método de envío ejecuta directamente la tarea de forma síncrona.

> [!success]- Respuesta
>
> - d. ✅ El hilo cliente que llamó al método de envío ejecuta directamente la tarea de forma síncrona.
>
> *Por qué:* El hilo que envió la tarea la ejecuta él mismo, de forma síncrona. [[08 - Executor framework#8.9 Métodos de envío de tareas en la interfaz ExecutorService|Ver 8.9 · Métodos de envío de tareas en la interfaz ExecutorService]]

> [!question] P726 · Factorial negativo en el Proyecto Callable
> En el código del Proyecto Callable (tema8-9.md), ¿qué excepción se captura dentro del bucle de procesamiento de resultados cuando el número enviado a la tarea factorial es negativo?
> - a. IllegalArgumentException de forma directa
> - b. CancellationException
> - c. ExecutionException
> - d. NullPointerException

> [!success]- Respuesta
>
> - c. ✅ ExecutionException
>
> *Por qué:* La `IllegalArgumentException` de `call()` llega envuelta en una `ExecutionException` al hacer `get()`. [[08 - Executor framework#8.9 Métodos de envío de tareas en la interfaz ExecutorService|Ver 8.9 · Métodos de envío de tareas en la interfaz ExecutorService]]

> [!question] P727 · Runnable vs Callable
> ¿Cuáles de las siguientes diferencias entre las interfaces `Runnable` y `Callable<V>` son correctas? (Selecciona todas las opciones correctas)
> - a. El método `execute()` de `Executor` acepta únicamente objetos `Callable`, mientras que `submit()` acepta `Runnable`.
> - b. El método `call()` de `Callable` puede lanzar excepciones comprobadas (*checked exceptions*), mientras que `run()` de `Runnable` no puede.
> - c. Una tarea `Callable<V>` devuelve un valor del tipo genérico $V$, mientras que `Runnable` define un tipo de retorno `void`.
> - d. Los constructores de la clase `Thread` aceptan directamente objetos `Runnable`, pero no aceptan objetos `Callable`.

> [!success]- Respuesta
>
> - b. ✅ El método `call()` de `Callable` puede lanzar excepciones comprobadas (*checked exceptions*), mientras que `run()` de `Runnable` no puede.
> - c. ✅ Una tarea `Callable<V>` devuelve un valor del tipo genérico $V$, mientras que `Runnable` define un tipo de retorno `void`.
> - d. ✅ Los constructores de la clase `Thread` aceptan directamente objetos `Runnable`, pero no aceptan objetos `Callable`.
>
> *Por qué:* `call()` puede lanzar excepciones comprobadas, devuelve `V` frente a `void`, y `Thread` solo acepta `Runnable`. La a es falsa: `execute()` solo acepta `Runnable`. [[08 - Executor framework#8.9 Métodos de envío de tareas en la interfaz ExecutorService|Ver 8.9 · Métodos de envío de tareas en la interfaz ExecutorService]]

> [!question] P728 · Guardar los Future en una lista
> En el Proyecto Callable, ¿cuál es la razón principal para almacenar los objetos devueltos por fixedThreadPool.submit(task) en una `List<Future<T>>`?
> - a. Garantizar que las tareas se ejecuten exactamente en el orden en que se insertaron en la lista.
> - b. Evitar que el ejecutor rechace tareas por exceso de carga en el thread pool.
> - c. Forzar al ejecutor a usar una cola de bloqueo ilimitada.
> - d. Permitir al hilo principal continuar enviando todas las tareas de forma asíncrona y consultar sus resultados posteriormente.

> [!success]- Respuesta
>
> - d. ✅ Permitir al hilo principal continuar enviando todas las tareas de forma asíncrona y consultar sus resultados posteriormente.
>
> *Por qué:* Así el hilo principal envía todas las tareas sin esperar y luego consulta los resultados. [[08 - Executor framework#8.9 Métodos de envío de tareas en la interfaz ExecutorService|Ver 8.9 · Métodos de envío de tareas en la interfaz ExecutorService]]

> [!question] P729 · Firma de invokeAll()
> Según la definición de la interfaz ExecutorService expuesta en el documento, ¿cuál es la firma del método invokeAll sin parámetro de timeout?
> - a. `<T> Stream<Future<T>> invokeAll(Collection<? extends Callable<T>> tasks)`
> - b. `<T> List<T> invokeAll(Collection<? extends Callable<T>> tasks) throws InterruptedException`
> - c. `<T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> tasks) throws InterruptedException`
> - d. `<T> Future<T>[] invokeAll(List<Callable<T>> tasks) throws ExecutionException`

> [!success]- Respuesta
>
> - c. ✅ `<T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> tasks) throws InterruptedException`
>
> *Por qué:* `<T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> tasks) throws InterruptedException`. (Moodle perdió los `<...>`.) [[08 - Executor framework#8.9 Métodos de envío de tareas en la interfaz ExecutorService|Ver 8.9 · Métodos de envío de tareas en la interfaz ExecutorService]]

> [!question] P730 · DiscardOldestPolicy con PriorityBlockingQueue
> ¿Qué consecuencia imprevista ocurre si se utiliza la política `ThreadPoolExecutor.DiscardOldestPolicy` junto con una cola de prioridades `PriorityBlockingQueue`?
> - a. La tarea entrante se descartará directamente sin realizar cambios en la `PriorityBlockingQueue`.
> - b. Se descartará la tarea de menor prioridad para hacer espacio a la nueva tarea enviada.
> - c. Se descartará la tarea de mayor prioridad presente en la cola de espera.
> - d. El ejecutor lanzará una `IllegalArgumentException` al detectar la incompatibilidad durante la instanciación.

> [!success]- Respuesta
>
> - c. ✅ Se descartará la tarea de mayor prioridad presente en la cola de espera.
>
> *Por qué:* Descarta la cabeza de la cola, que en una cola de prioridad es la tarea de mayor prioridad: justo la que menos querrías perder. [[08 - Executor framework#8.9 Métodos de envío de tareas en la interfaz ExecutorService|Ver 8.9 · Métodos de envío de tareas en la interfaz ExecutorService]]

> [!question] P731 · Excepciones de invokeAny()
> Según la interfaz ExecutorService presentada en la fuente, ¿qué excepciones declara el método invokeAny en su variante sin timeout?
> - a. InterruptedException y ExecutionException
> - b. InterruptedException, ExecutionException y TimeoutException
> - c. Solo InterruptedException
> - d. Ninguna, maneja todas las excepciones internamente.

> [!success]- Respuesta
>
> - a. ✅ InterruptedException y ExecutionException
>
> *Por qué:* `InterruptedException` y `ExecutionException`; `TimeoutException` solo en la versión con tiempo. [[08 - Executor framework#8.9 Métodos de envío de tareas en la interfaz ExecutorService|Ver 8.9 · Métodos de envío de tareas en la interfaz ExecutorService]]

> [!question] P732 · submit(null)
> ¿Qué ocurre cuando se invoca el método submit(Callable task) pasando un valor null como argumento?
> - a. La tarea se ignora silenciosamente sin lanzar excepciones.
> - b. Lanza inmediatamente una excepción NullPointerException.
> - c. Lanza una RejectedExecutionException.
> - d. Devuelve un Future cuyo método get() retornará null.

> [!success]- Respuesta
>
> - b. ✅ Lanza inmediatamente una excepción NullPointerException.
>
> *Por qué:* `NullPointerException`. [[08 - Executor framework#8.9 Métodos de envío de tareas en la interfaz ExecutorService|Ver 8.9 · Métodos de envío de tareas en la interfaz ExecutorService]]

> [!question] P733 · submit() con Runnable
> En el contexto de la interfaz ExecutorService, ¿por qué los métodos de envío submit() representan una clara ventaja frente al método execute() al tratar con tareas que solo implementan Runnable?
> - a. Porque submit() devuelve un Future que permite verificar si la tarea Runnable ha finalizado o cancelarla si es necesario.
> - b. Porque execute() solo funciona con ejecutores de un solo hilo, mientras que submit() funciona con todos.
> - c. Porque submit() garantiza la ejecución síncrona secuencial de las tareas Runnable.
> - d. Porque submit() convierte automáticamente cualquier Runnable en un hilo de mayor prioridad dentro del pool.

> [!success]- Respuesta
>
> - a. ✅ Porque submit() devuelve un Future que permite verificar si la tarea Runnable ha finalizado o cancelarla si es necesario.
>
> *Por qué:* Devuelve un `Future` para saber si terminó o cancelarla. [[08 - Executor framework#8.9 Métodos de envío de tareas en la interfaz ExecutorService|Ver 8.9 · Métodos de envío de tareas en la interfaz ExecutorService]]

> [!question] P734 · shutdown() en el Proyecto Callable
> En la estructura del Proyecto Callable presentada en el documento, ¿dónde se ubica la llamada al método fixedThreadPool.shutdown() y cuál es su objetivo?
> - a. Al inicio del método main, para reservar los recursos del sistema antes de enviar las tareas.
> - b. Dentro del bucle for inmediatamente después de cada llamada a submit().
> - c. En el bloque finally del bloque try-catch principal, para asegurar que el ejecutor inicie una terminación ordenada tras procesar los resultados.
> - d. Dentro del método call() de la clase Task, al finalizar el cálculo del factorial.

> [!success]- Respuesta
>
> - c. ✅ En el bloque finally del bloque try-catch principal, para asegurar que el ejecutor inicie una terminación ordenada tras procesar los resultados.
>
> *Por qué:* Va en el `finally`, para iniciar el cierre ordenado tras procesar los resultados. [[08 - Executor framework#8.9 Métodos de envío de tareas en la interfaz ExecutorService|Ver 8.9 · Métodos de envío de tareas en la interfaz ExecutorService]]

> [!question] P735 · IllegalStateException de resultNow()
> En Java 19, el método `resultNow()` de la interfaz `Future` permite acceder al resultado de forma no bloqueante. ¿En qué circunstancia este método lanzará una `IllegalStateException`?
> - a. Si la tarea aún no ha completado su ejecución, o si completó de forma excepcional o fue cancelada.
> - b. Únicamente si el hilo invocador es interrumpido durante la ejecución de la consulta.
> - c. Cuando el método `call()` de la tarea devuelva un valor legítimo igual a `null`.
> - d. Si la tarea fue enviada a través de un `ScheduledThreadPoolExecutor` en lugar de un `ThreadPoolExecutor` normal.

> [!success]- Respuesta
>
> - a. ✅ Si la tarea aún no ha completado su ejecución, o si completó de forma excepcional o fue cancelada.
>
> *Por qué:* Si la tarea no ha terminado, terminó con excepción o se canceló. [[08 - Executor framework#8.9 Métodos de envío de tareas en la interfaz ExecutorService|Ver 8.9 · Métodos de envío de tareas en la interfaz ExecutorService]]

> [!question] P736 · cancel(true) en un cálculo
> Si se ejecuta `future.cancel(true)` sobre una tarea `Callable` que está realizando un cálculo intensivo en un hilo del pool, ¿qué acción realiza el Executor framework?
> - a. Marca la tarea como cancelada e invoca `interrupt()` sobre el hilo en ejecución, requiriendo cooperación de la tarea para detenerse.
> - b. Bloquea el hilo permanentemente para evitar que escriba su resultado en la memoria principal.
> - c. Destruye el hilo del pool y crea uno nuevo en la factoría para reemplazarlo inmediatamente.
> - d. Detiene inmediatamente el hilo de forma forzosa invocando el método `Thread.stop()`.

> [!success]- Respuesta
>
> - a. ✅ Marca la tarea como cancelada e invoca `interrupt()` sobre el hilo en ejecución, requiriendo cooperación de la tarea para detenerse.
>
> *Por qué:* Marca la tarea como cancelada y llama a `interrupt()`; la tarea debe colaborar. [[08 - Executor framework#8.9 Métodos de envío de tareas en la interfaz ExecutorService|Ver 8.9 · Métodos de envío de tareas en la interfaz ExecutorService]]

> [!question] P737 · Devuelve el resultado directamente
> En la interfaz ExecutorService, ¿cuál de los siguientes métodos de envío devuelve directamente el resultado de una tarea en lugar de un objeto Future o una colección de estos?
> - a. submit(Callable task)
> - b. invokeAll
> - c. execute(Runnable task)
> - d. invokeAny

> [!success]- Respuesta
>
> - d. ✅ invokeAny
>
> *Por qué:* `invokeAny()` devuelve `T`, no un `Future`. [[08 - Executor framework#8.9 Métodos de envío de tareas en la interfaz ExecutorService|Ver 8.9 · Métodos de envío de tareas en la interfaz ExecutorService]]

> [!question] P738 · Interrupción en invokeAll()
> En el contexto de ExecutorService, ¿qué ocurre si el hilo llamador es interrumpido mientras está bloqueado esperando la respuesta de un método invokeAll()?
> - a. El método ignora la interrupción y continúa esperando a que finalicen todas las tareas.
> - b. Se lanza una ExecutionException que envuelve la causa de la interrupción.
> - c. El método lanza una InterruptedException y las tareas no completadas son canceladas.
> - d. El método retorna inmediatamente la lista con los resultados parciales obtenidos hasta el momento.

> [!success]- Respuesta
>
> - c. ✅ El método lanza una InterruptedException y las tareas no completadas son canceladas.
>
> *Por qué:* Lanza `InterruptedException` y cancela las tareas no terminadas. [[08 - Executor framework#8.9 Métodos de envío de tareas en la interfaz ExecutorService|Ver 8.9 · Métodos de envío de tareas en la interfaz ExecutorService]]

> [!question] P739 · Excepciones de invokeAll()
> ¿Cuáles de las siguientes excepciones pueden ser lanzadas directamente por la llamada al método `invokeAll(Collection tasks)`? (Selecciona todas las opciones correctas)
> - a. `TimeoutException` si alguna de las tareas sobrepasa un segundo de ejecución en la versión sin timeout.
> - b. `InterruptedException` si el hilo invocador es interrumpido mientras espera la finalización de las tareas.
> - c. `NullPointerException` si la colección de tareas pasada como argumento es `null`.
> - d. `RejectedExecutionException` si alguna de las tareas enviadas es rechazada por el ejecutor.

> [!success]- Respuesta
>
> - b. ✅ `InterruptedException` si el hilo invocador es interrumpido mientras espera la finalización de las tareas.
> - c. ✅ `NullPointerException` si la colección de tareas pasada como argumento es `null`.
> - d. ✅ `RejectedExecutionException` si alguna de las tareas enviadas es rechazada por el ejecutor.
>
> *Por qué:* `InterruptedException` si interrumpen al llamador, `NullPointerException` con `null` y `RejectedExecutionException` si se rechaza una tarea. La versión sin tiempo no lanza `TimeoutException`. [[08 - Executor framework#8.9 Métodos de envío de tareas en la interfaz ExecutorService|Ver 8.9 · Métodos de envío de tareas en la interfaz ExecutorService]]

> [!question] P740 · submit(Callable) frente a Runnable
> ¿Cuál es la principal ventaja de utilizar el método submit(Callable task) frente al envío de un Runnable para realizar cálculos complejos en aplicaciones concurrentes?
> - a. Evita la necesidad de llamar al método shutdown() en el ExecutorService.
> - b. Aumenta automáticamente el tamaño del thread pool según la complejidad matemática del cálculo.
> - c. Permite recuperar directamente el resultado del cálculo a través del Future devuelto y gestionar las excepciones controladas producidas.
> - d. Garantiza que la tarea se ejecute sin consumir memoria de la pila (stack).

> [!success]- Respuesta
>
> - c. ✅ Permite recuperar directamente el resultado del cálculo a través del Future devuelto y gestionar las excepciones controladas producidas.
>
> *Por qué:* Permite recoger el resultado por el `Future` y tratar las excepciones de la tarea. [[08 - Executor framework#8.9 Métodos de envío de tareas en la interfaz ExecutorService|Ver 8.9 · Métodos de envío de tareas en la interfaz ExecutorService]]

> [!question] P741 · Tareas tras el timeout
> Cuando se invoca la sobrecarga `invokeAll(tasks, timeout, unit)` y expira el tiempo límite sin que todas las tareas hayan concluido, las tareas que aún permanecen en ejecución o pendientes son marcadas automáticamente como `______`

> [!success]- Respuesta
>
> ✅ **canceladas**
>
> *Por qué:* `invokeAll` con tiempo cancela las que no han terminado; `isCancelled()` lo confirma. [[08 - Executor framework#8.9 Métodos de envío de tareas en la interfaz ExecutorService|Ver 8.9 · Métodos de envío de tareas en la interfaz ExecutorService]]

#### Cuestionario 8-10 · 8.10 invokeAll()

> [!question] P742 · Orden de la lista
> ¿En qué orden se posicionan los objetos `Future<V>` dentro de la `List<Future<V>>` que retorna el método invokeAll()?
> - a. En el orden cronológico en que las tareas finalizan su ejecución dentro del thread pool.
> - b. En orden inverso al de la colección de entrada para facilitar la extracción LIFO.
> - c. En un orden no determinista que depende de la asignación interna de hilos.
> - d. En el mismo orden en que aparecen las tareas Callable en la colección entregada como argumento.

> [!success]- Respuesta
>
> - d. ✅ En el mismo orden en que aparecen las tareas Callable en la colección entregada como argumento.
>
> *Por qué:* El mismo orden que la colección de entrada. [[08 - Executor framework#8.10 invokeAll()|Ver 8.10 · invokeAll()]]

> [!question] P743 · invokeAll(null)
> ¿Qué excepción se produce de forma inmediata si se pasa null como argumento del parámetro tasks en el método invokeAll()?
> - a. ExecutionException
> - b. IllegalArgumentException
> - c. RejectedExecutionException
> - d. NullPointerException

> [!success]- Respuesta
>
> - d. ✅ NullPointerException
>
> *Por qué:* `NullPointerException`. [[08 - Executor framework#8.10 invokeAll()|Ver 8.10 · invokeAll()]]

> [!question] P744 · invokeAll() en un ejecutor cerrado
> Si se intenta invocar al método invokeAll() en un ejecutor que ya ha sido cerrado previamente (shutdown), ¿cuál es el comportamiento esperado?
> - a. El hilo se bloquea indefinidamente esperando a que el ejecutor vuelva a activarse.
> - b. Se lanza la excepción RejectedExecutionException.
> - c. Se lanza una excepción de tipo IllegalStateException.
> - d. Se retorna una lista vacía de objetos Future.

> [!success]- Respuesta
>
> - b. ✅ Se lanza la excepción RejectedExecutionException.
>
> *Por qué:* `RejectedExecutionException`. [[08 - Executor framework#8.10 invokeAll()|Ver 8.10 · invokeAll()]]

> [!question] P745 · invokeAll() bloqueante
> ¿Cuál es la característica operativa fundamental que define la ejecución del método invokeAll() respecto al hilo invocador?
> - a. Bloquea al hilo invocador únicamente hasta que la primera tarea de la lista complete su procesamiento.
> - b. Es una llamada asíncrona no bloqueante que retorna inmediatamente listas de tareas en progreso.
> - c. Es un método bloqueante que suspende la ejecución del hilo invocador hasta que todas las tareas del conjunto hayan finalizado.
> - d. Ejecuta secuencialmente todas las tareas en el hilo invocador sin utilizar los hilos del pool.

> [!success]- Respuesta
>
> - c. ✅ Es un método bloqueante que suspende la ejecución del hilo invocador hasta que todas las tareas del conjunto hayan finalizado.
>
> *Por qué:* Bloquea al llamador hasta que todas las tareas han terminado. [[08 - Executor framework#8.10 invokeAll()|Ver 8.10 · invokeAll()]]

> [!question] P746 · Una tarea falla en invokeAll()
> Si una de las tareas Callable lanzara una excepción durante su ejecución al ser procesada mediante invokeAll(), ¿qué ocurre con las demás tareas del conjunto?
> - a. Todas las demás tareas se cancelan automáticamente de forma inmediata.
> - b. El ejecutor descarta los resultados de las tareas exitosas previas.
> - c. El método invokeAll() interrumpe su espera y lanza la excepción inmediatamente al hilo principal.
> - d. Las demás tareas continúan su ejecución normal y invokeAll() espera a que todas finalicen.

> [!success]- Respuesta
>
> - d. ✅ Las demás tareas continúan su ejecución normal y invokeAll() espera a que todas finalicen.
>
> *Por qué:* Las demás siguen; el fallo queda guardado en su `Future`. [[08 - Executor framework#8.10 invokeAll()|Ver 8.10 · invokeAll()]]

> [!question] P747 · Recuperar la excepción
> ¿De qué manera se debe recuperar la excepción lanzada originalmente por una tarea Callable que falló durante su ejecución en invokeAll()?
> - a. Invocando al método get() del Future correspondiente, capturando ExecutionException y utilizando getCause().
> - b. Examinando la lista devuelta por invokeAll(), donde las posiciones fallidas contienen objetos Throwable.
> - c. Accediendo directamente al método getException() definido en la interfaz Callable.
> - d. Capturando la InterruptedException lanzada directamente al retornar el método invokeAll().

> [!success]- Respuesta
>
> - a. ✅ Invocando al método get() del Future correspondiente, capturando ExecutionException y utilizando getCause().
>
> *Por qué:* `get()` del `Future`, capturar `ExecutionException` y usar `getCause()`. [[08 - Executor framework#8.10 invokeAll()|Ver 8.10 · invokeAll()]]

> [!question] P748 · Interrumpir invokeAll()
> ¿Qué consecuencia tiene la interrupción del hilo invocador (vía interrupt()) mientras se encuentra bloqueado dentro de invokeAll()?
> - a. El método retorna inmediatamente con una lista parcial que contiene únicamente las tareas ya completadas.
> - b. Se lanza InterruptedException y se cancelan las tareas que no hayan comenzado o completado su ejecución.
> - c. Se envuelven las tareas no finalizadas en una ExecutionException para su posterior inspección.
> - d. Se ignora la interrupción y el hilo continúa esperando a que concluyan todas las tareas de forma transparente.

> [!success]- Respuesta
>
> - b. ✅ Se lanza InterruptedException y se cancelan las tareas que no hayan comenzado o completado su ejecución.
>
> *Por qué:* Lanza `InterruptedException` y cancela las tareas no terminadas. [[08 - Executor framework#8.10 invokeAll()|Ver 8.10 · invokeAll()]]

> [!question] P749 · No modificar la colección
> ¿Por qué se exige que la colección de objetos Callable pasada a invokeAll() permanezca inmutable durante la ejecución del método?
> - a. Para evitar que el ejecutor pierda las referencias de los hilos trabajadores asignados a cada tarea.
> - b. Porque modificar la colección concurrentemente puede provocar comportamientos indeterminados o excepciones de tipo ConcurrentModificationException.
> - c. Porque el ejecutor bloquea la memoria del Heap donde reside la colección mediante cerrojos de bajo nivel.
> - d. Porque invokeAll() la convierte automáticamente en una instancia de UnmodifiableCollection al iniciar.

> [!success]- Respuesta
>
> - b. ✅ Porque modificar la colección concurrentemente puede provocar comportamientos indeterminados o excepciones de tipo ConcurrentModificationException.
>
> *Por qué:* Cambiarla mientras se ejecuta da resultados indefinidos o `ConcurrentModificationException`. [[08 - Executor framework#8.10 invokeAll()|Ver 8.10 · invokeAll()]]

> [!question] P750 · Escenario de invokeAll()
> ¿Para qué patrón o escenario de arquitectura de software es especialmente idóneo el uso de invokeAll()?
> - a. Sistemas de respuesta ultrarrápida donde solo interesa procesar el primer resultado que esté disponible.
> - b. Sistemas donde las tareas deben ejecutarse de forma estrictamente secuencial y monohilo.
> - c. Procesamiento de flujos de datos continuos sin límite de tiempo o tareas periódicas programadas.
> - d. Patrones de agregación de datos de tipo scatter-gather, donde se requiere recopilar información de múltiples fuentes antes de proceder.

> [!success]- Respuesta
>
> - d. ✅ Patrones de agregación de datos de tipo scatter-gather, donde se requiere recopilar información de múltiples fuentes antes de proceder.
>
> *Por qué:* *Scatter-gather*: reunir resultados de varias fuentes antes de seguir. [[08 - Executor framework#8.10 invokeAll()|Ver 8.10 · invokeAll()]]

> [!question] P751 · invokeAll con tiempo agotado
> En la versión sobrecargada invokeAll(Collection tasks, long timeout, TimeUnit unit), ¿qué ocurre si el tiempo límite expira antes de que concluyan todas las tareas?
> - a. Las tareas continúan ejecutándose indefinidamente en segundo plano sin alterar el retorno del método.
> - b. El método interrumpe la ejecución lanzando de inmediato una excepción TimeoutException.
> - c. El método retorna la lista de Future, habiendo cancelado previamente las tareas que aún estaban ejecutándose o pendientes.
> - d. Se descartan las tareas pendientes y el método retorna un valor null en lugar de la lista de Future.

> [!success]- Respuesta
>
> - c. ✅ El método retorna la lista de Future, habiendo cancelado previamente las tareas que aún estaban ejecutándose o pendientes.
>
> *Por qué:* Devuelve la lista, con las tareas pendientes ya canceladas. [[08 - Executor framework#8.10 invokeAll()|Ver 8.10 · invokeAll()]]

> [!question] P752 · ¿Cancelada por timeout?
> Dado que invokeAll() con timeout NO lanza TimeoutException, ¿cómo debe el código cliente verificar si una tarea específica fue cancelada por expirar el plazo?
> - a. Evaluando si el tamaño de la lista retornada es menor que el tamaño de la colección enviada.
> - b. Comprobando si isCancelled() retorna true en el objeto Future correspondiente de la lista devuelta.
> - c. Verificando si la posición de la tarea dentro de la `List<Future>` contiene una referencia a null.
> - d. Consultando el método isDone() de la tarea, el cual retorna false para tareas canceladas por timeout.

> [!success]- Respuesta
>
> - b. ✅ Comprobando si isCancelled() retorna true en el objeto Future correspondiente de la lista devuelta.
>
> *Por qué:* `isCancelled()` del `Future` correspondiente. `isDone()` es `true` también para las canceladas. [[08 - Executor framework#8.10 invokeAll()|Ver 8.10 · invokeAll()]]

> [!question] P753 · Ventaja de invokeAll()
> ¿Cuál es una ventaja clave de utilizar invokeAll() frente al envío individual de tareas mediante llamadas repetidas a submit() en un bucle?
> - a. Asegura que el ejecutor no requiera más de un hilo de trabajo en el pool independientemente del volumen de tareas.
> - b. Transforma automáticamente las tareas Callable en instancias de Runnable para acelerar su procesamiento.
> - c. Evita tener que capturar las excepciones de tipo ExecutionException al leer los resultados.
> - d. Permite el envío conjunto y proporciona una sincronización bloqueante unificada para la espera de todos los resultados.

> [!success]- Respuesta
>
> - d. ✅ Permite el envío conjunto y proporciona una sincronización bloqueante unificada para la espera de todos los resultados.
>
> *Por qué:* Envío conjunto y una sola espera bloqueante para todos los resultados. [[08 - Executor framework#8.10 invokeAll()|Ver 8.10 · invokeAll()]]

> [!question] P754 · Todas terminan antes del plazo
> En invokeAll(tasks, timeout, unit), si TODAS las tareas finalizan ANTES de alcanzar el tiempo límite configurado, ¿cuál es el comportamiento del método?
> - a. Pone en pausa los hilos trabajadores del pool hasta que la unidad de tiempo caduque oficialmente.
> - b. Mantiene el hilo bloqueado hasta que transcurra exactamente la totalidad del plazo de tiempo indicado.
> - c. Lanza una excepción de estado ilegal por no haberse cumplido la duración estimada del cronómetro.
> - d. Retorna inmediatamente la lista de resultados sin agotar el tiempo restante del temporizador.

> [!success]- Respuesta
>
> - d. ✅ Retorna inmediatamente la lista de resultados sin agotar el tiempo restante del temporizador.
>
> *Por qué:* Devuelve enseguida sin agotar el tiempo. [[08 - Executor framework#8.10 invokeAll()|Ver 8.10 · invokeAll()]]

> [!question] P755 · get() tras invokeAll()
> En el contexto de invokeAll() sin timeout, cuando se llama a future.get() sobre los elementos de la lista devuelta, ¿cuál es el comportamiento de dicha llamada?
> - a. Lanza una excepción de tipo TimeoutException al no haberse especificado un tiempo límite de lectura.
> - b. Vuelve a suspender el hilo llamador durante un tiempo equivalente a la duración de la tarea asociada.
> - c. Retorna el valor inmediatamente sin generar bloqueos adicionales, ya que invokeAll() esperó previamente la finalización de todas las tareas.
> - d. Requiere invocar previamente a isDone() para desbloquear el valor interno antes de llamar a get().

> [!success]- Respuesta
>
> - c. ✅ Retorna el valor inmediatamente sin generar bloqueos adicionales, ya que invokeAll() esperó previamente la finalización de todas las tareas.
>
> *Por qué:* Devuelve al momento, porque `invokeAll()` ya esperó a que terminaran. [[08 - Executor framework#8.10 invokeAll()|Ver 8.10 · invokeAll()]]

> [!question] P756 · get() de una tarea cancelada por timeout
> Si se intenta invocar el método get() sobre un Future de la lista devuelta por invokeAll() correspondiente a una tarea que fue cancelada por expiración del timeout, ¿qué excepción se lanzará?
> - a. CancellationException
> - b. ExecutionException
> - c. InterruptedException
> - d. TimeoutException

> [!success]- Respuesta
>
> - a. ✅ CancellationException
>
> *Por qué:* `CancellationException`. [[08 - Executor framework#8.10 invokeAll()|Ver 8.10 · invokeAll()]]

> [!question] P757 · Atomicidad de invokeAll()
> ¿En qué sentido se afirma que el método invokeAll() proporciona una forma de "atomicidad" en la ejecución de un conjunto de tareas?
> - a. En el envío y la espera del conjunto: o bien se envían todas y se espera su conclusión/timeout, o se produce una excepción y no se procesan o se cancelan las restantes.
> - b. En que se impide la entrada de nuevas tareas de otros hilos al ExecutorService mientras invokeAll() se esté ejecutando.
> - c. En que todas las tareas del conjunto se ejecutan garantizando que ningún otro proceso del SO interrumpa la CPU.
> - d. En que si una sola tarea falla, la memoria de la aplicación se revierte automáticamente (rollback) al estado inicial.

> [!success]- Respuesta
>
> - a. ✅ En el envío y la espera del conjunto: o bien se envían todas y se espera su conclusión/timeout, o se produce una excepción y no se procesan o se cancelan las restantes.
>
> *Por qué:* O se envían todas y se espera a todas (o al *timeout*), o hay excepción y se cancelan las restantes. [[08 - Executor framework#8.10 invokeAll()|Ver 8.10 · invokeAll()]]

> [!question] P758 · Factorial negativo con invokeAll()
> En un proyecto que utiliza invokeAll(), si una de las tareas Callable calcula un factorial y recibe un argumento negativo lanzando IllegalArgumentException, ¿qué ocurre durante la lectura de resultados?
> - a. La llamada a future.get() retorna directamente null para ignorar la tarea errónea sin notificar nada.
> - b. La llamada a future.get() sobre esa tarea específica lanza una ExecutionException que encapsula la IllegalArgumentException.
> - c. El objeto Future es marcado como cancelado y al llamar a get() se lanza CancellationException.
> - d. El método invokeAll() se interrumpe inmediatamente y no llega a devolver la lista de objetos Future al hilo principal.

> [!success]- Respuesta
>
> - b. ✅ La llamada a future.get() sobre esa tarea específica lanza una ExecutionException que encapsula la IllegalArgumentException.
>
> *Por qué:* Ese `get()` lanza `ExecutionException` con la `IllegalArgumentException` dentro. [[08 - Executor framework#8.10 invokeAll()|Ver 8.10 · invokeAll()]]

> [!question] P759 · Cuándo usar invokeAll con tiempo
> ¿Cuándo es técnicamente preferible utilizar la versión sobrecargada de invokeAll() CON tiempo límite en lugar de la versión SIN tiempo límite?
> - a. Cuando las tareas son totalmente instantáneas y no existe riesgo alguno de que se demoren.
> - b. En escenarios con requisitos estrictos de latencia donde se prefiere cancelar tareas lentas antes que degradar el tiempo de respuesta global.
> - c. En entornos monohilo para evitar contención en la cola de tareas del ejecutor.
> - d. Cuando es obligatorio garantizar que el 100% de los resultados sean procesados sin importar cuánto tiempo tome.

> [!success]- Respuesta
>
> - b. ✅ En escenarios con requisitos estrictos de latencia donde se prefiere cancelar tareas lentas antes que degradar el tiempo de respuesta global.
>
> *Por qué:* Cuando la latencia importa y es mejor cancelar las tareas lentas. [[08 - Executor framework#8.10 invokeAll()|Ver 8.10 · invokeAll()]]

> [!question] P760 · Cancelar tareas en marcha
> Al cancelar tareas inconclusas debido a un timeout o interrupción dentro de invokeAll(), ¿de qué manera intenta el marco detener las tareas que ya están ejecutándose?
> - a. Sustituyendo dinámicamente el código fuente de la tarea por una instrucción de retorno nulo.
> - b. Intentando interrumpir los hilos del pool que las ejecutan (si son receptivas a la interrupción) y marcando los Future como cancelados.
> - c. Esperando silenciosamente a que las tareas terminen su ejecución normal sin notificar ninguna señal de cancelación.
> - d. Destruyendo inmediatamente los procesos del sistema operativo asociados a cada hilo del pool.

> [!success]- Respuesta
>
> - b. ✅ Intentando interrumpir los hilos del pool que las ejecutan (si son receptivas a la interrupción) y marcando los Future como cancelados.
>
> *Por qué:* Interrumpe sus hilos (si responden a la interrupción) y marca los `Future` como cancelados. [[08 - Executor framework#8.10 invokeAll()|Ver 8.10 · invokeAll()]]

> [!question] P761 · invokeAll(null)
> Si se le pasa un valor null como argumento de colección de tareas al método invokeAll(), este lanzará inmediatamente la excepción `______`

> [!success]- Respuesta
>
> ✅ `NullPointerException`
>
> *Por qué:* Inmediata. [[08 - Executor framework#8.10 invokeAll()|Ver 8.10 · invokeAll()]]

> [!question] P762 · Tarea rechazada en invokeAll()
> Cuando cualquier tarea de la colección enviada mediante invokeAll() es rechazada por el ejecutor por haber sido finalizado previamente, se lanzará la excepción `______`

> [!success]- Respuesta
>
> ✅ `RejectedExecutionException`
>
> *Por qué:* Si el ejecutor está cerrado. [[08 - Executor framework#8.10 invokeAll()|Ver 8.10 · invokeAll()]]

> [!question] P763 · Excepción original
> Para extraer la excepción original que desencadenó el fallo de una tarea Callable dentro de una ExecutionException, se debe invocar el método `______`

> [!success]- Respuesta
>
> ✅ `getCause()`
>
> *Por qué:* Sobre la `ExecutionException`. [[08 - Executor framework#8.10 invokeAll()|Ver 8.10 · invokeAll()]]

> [!question] P764 · Interrupción en invokeAll()
> Si el hilo bloqueado esperando la finalización en invokeAll() recibe una señal de interrupción, el método lanzará una excepción `______` y procederá a cancelar las tareas no completadas.

> [!success]- Respuesta
>
> ✅ `InterruptedException`
>
> *Por qué:* Y cancela las no completadas. [[08 - Executor framework#8.10 invokeAll()|Ver 8.10 · invokeAll()]]

> [!question] P765 · Modificar la colección
> Alterar la estructura de la colección de tareas Callable mientras el hilo llamador está bloqueado en invokeAll() puede desencadenar la excepción `______`

> [!success]- Respuesta
>
> ✅ `ConcurrentModificationException`
>
> *Por qué:* Comportamiento indefinido. [[08 - Executor framework#8.10 invokeAll()|Ver 8.10 · invokeAll()]]

> [!question] P766 · ¿Cancelada tras el timeout?
> Para determinar si una tarea individual fue interrumpida prematuramente tras alcanzar el timeout de invokeAll(), el código receptor debe consultar el método `______` sobre el objeto Future correspondiente.

> [!success]- Respuesta
>
> ✅ `isCancelled()`
>
> *Por qué:* Sobre el `Future` de esa tarea. [[08 - Executor framework#8.10 invokeAll()|Ver 8.10 · invokeAll()]]

> [!question] P767 · Escala de tiempo
> En la sobrecarga con temporización de invokeAll(), la escala temporal del tiempo de espera (como segundos o milisegundos) se especifica mediante un enum de la clase `______`

> [!success]- Respuesta
>
> ✅ `TimeUnit`
>
> *Por qué:* `TimeUnit.SECONDS`, `TimeUnit.MILLISECONDS`... [[08 - Executor framework#8.10 invokeAll()|Ver 8.10 · invokeAll()]]

#### Cuestionario 8-11 · 8.11 invokeAny()

> [!question] P768 · Propósito de invokeAny()
> ¿Cuál es el propósito fundamental del método invokeAny() dentro del Executor Framework?
> - a. Ejecutar todas las tareas recibidas y retornar una lista con los resultados de aquellas que no hayan lanzado excepciones.
> - b. Esperar a que todas las tareas se completen y retornar únicamente la respuesta que haya requerido el menor tiempo de ejecución.
> - c. Enviar una colección de tareas al ejecutor y retornar el Future de la tarea que tenga asignada la mayor prioridad.
> - d. Ejecutar en paralelo varias tareas que resuelven el mismo problema y retornar el resultado de la primera que finalice exitosamente.

> [!success]- Respuesta
>
> - d. ✅ Ejecutar en paralelo varias tareas que resuelven el mismo problema y retornar el resultado de la primera que finalice exitosamente.
>
> *Por qué:* Lanzar varias tareas que resuelven lo mismo y quedarse con la primera que acabe bien. [[08 - Executor framework#8.11 invokeAny()|Ver 8.11 · invokeAny()]]

> [!question] P769 · Retorno de invokeAny()
> ¿Qué tipo de dato retorna directamente la llamada al método invokeAny(`Collection<? extends Callable<V>>` tasks)?
> - a. Una colección de tipo `List<Future<V>>` ordenada por tiempo de finalización.
> - b. Un valor de tipo V correspondiente al resultado de la primera tarea exitosa.
> - c. Un objeto `Future<V>` que permite consultar el resultado de la tarea más rápida.
> - d. Un valor booleano boolean que indica si al menos una tarea se completó con éxito.

> [!success]- Respuesta
>
> - b. ✅ Un valor de tipo V correspondiente al resultado de la primera tarea exitosa.
>
> *Por qué:* Un valor de tipo `V`, el resultado de la primera tarea con éxito. [[08 - Executor framework#8.11 invokeAny()|Ver 8.11 · invokeAny()]]

> [!question] P770 · Resto de tareas en invokeAny()
> ¿Qué ocurre con las tareas restantes de la colección enviada a invokeAny() una vez que la primera tarea se completa satisfactoriamente?
> - a. Se cancelan automáticamente, tanto las que están en ejecución como las pendientes en la cola.
> - b. Continuarán ejecutándose en segundo plano hasta finalizar, pero sus resultados serán ignorados.
> - c. Permanecen pausadas en el thread pool hasta que se invoque explícitamente el método shutdown().
> - d. Se transfieren a una cola secundaria para ser procesadas si el resultado devuelto resulta ser inválido.

> [!success]- Respuesta
>
> - a. ✅ Se cancelan automáticamente, tanto las que están en ejecución como las pendientes en la cola.
>
> *Por qué:* Se cancelan, tanto las que están en marcha como las pendientes. [[08 - Executor framework#8.11 invokeAny()|Ver 8.11 · invokeAny()]]

> [!question] P771 · Cancelar las que siguen
> ¿Cómo lleva a cabo invokeAny() la cancelación de las tareas que aún siguen ejecutándose en el thread pool cuando otra ya ha triunfado?
> - a. Eliminando la clase del ClassLoader para forzar la detención de la tarea.
> - b. Lanzando automáticamente una excepción RejectedExecutionException en los hilos trabajadores.
> - c. Destruyendo de forma inmediata las instancias de los hilos mediante llamadas a Thread.stop().
> - d. Marcando como interrumpidos los hilos del thread pool que ejecutan dichas tareas.

> [!success]- Respuesta
>
> - d. ✅ Marcando como interrumpidos los hilos del thread pool que ejecutan dichas tareas.
>
> *Por qué:* Interrumpe los hilos que las ejecutan. [[08 - Executor framework#8.11 invokeAny()|Ver 8.11 · invokeAny()]]

> [!question] P772 · Fallan todas en invokeAny()
> ¿Qué sucede si TODAS las tareas pasadas a invokeAny() lanzan una excepción durante su ejecución?
> - a. El hilo bloqueado se libera y vuelve a reintentar indefinidamente la ejecución del lote de tareas.
> - b. El método retorna el valor null para reflejar la ausencia de un resultado exitoso.
> - c. El método lanza una excepción ExecutionException indicando que ninguna tarea tuvo éxito.
> - d. El método lanza la primera excepción individual que haya sido generada por cualquiera de las tareas.

> [!success]- Respuesta
>
> - c. ✅ El método lanza una excepción ExecutionException indicando que ninguna tarea tuvo éxito.
>
> *Por qué:* Lanza `ExecutionException`. [[08 - Executor framework#8.11 invokeAny()|Ver 8.11 · invokeAny()]]

> [!question] P773 · Llamador de invokeAny()
> ¿En qué estado permanece el hilo que llama a invokeAny() mientras las tareas se están procesando?
> - a. Se bloquea y suspende su ejecución hasta que se obtenga un resultado exitoso o todas las tareas fallen.
> - b. Pasa automáticamente a estado de terminación y cede sus recursos de forma definitiva.
> - c. Se ejecuta en paralelo con el primer hilo del thread pool actuando como coordinador.
> - d. Sigue ejecutando instrucciones de manera asíncrona mediante sondeo no bloqueante.

> [!success]- Respuesta
>
> - a. ✅ Se bloquea y suspende su ejecución hasta que se obtenga un resultado exitoso o todas las tareas fallen.
>
> *Por qué:* Queda bloqueado hasta un éxito o hasta que fallen todas. [[08 - Executor framework#8.11 invokeAny()|Ver 8.11 · invokeAny()]]

> [!question] P774 · invokeAny con tiempo agotado
> En la versión sobrecargada invokeAny(tasks, timeout, unit), ¿qué excepción se lanza si transcurre el tiempo límite sin que ninguna tarea complete con éxito?
> - a. TimeoutException.
> - b. InterruptedException.
> - c. ExecutionException.
> - d. CancellationException.

> [!success]- Respuesta
>
> - a. ✅ TimeoutException.
>
> *Por qué:* `TimeoutException`. [[08 - Executor framework#8.11 invokeAny()|Ver 8.11 · invokeAny()]]

> [!question] P775 · Todas fallan antes del plazo
> ¿Qué ocurre en la versión con timeout de invokeAny() si todas las tareas de la colección fallan lanzando excepciones ANTES de que expire el tiempo estipulado?
> - a. Se reinicia el temporizador y se vuelven a ejecutar las tareas fallidas.
> - b. Se devuelve el valor por defecto del tipo V para agotar el tiempo de espera de forma limpia.
> - c. El método responde inmediatamente lanzando ExecutionException sin esperar a que transcurra el tiempo restante.
> - d. El hilo se mantiene bloqueado durante todo el tiempo de timeout antes de lanzar TimeoutException.

> [!success]- Respuesta
>
> - c. ✅ El método responde inmediatamente lanzando ExecutionException sin esperar a que transcurra el tiempo restante.
>
> *Por qué:* Lanza `ExecutionException` enseguida, sin esperar al plazo. [[08 - Executor framework#8.11 invokeAny()|Ver 8.11 · invokeAny()]]

> [!question] P776 · Una falla y otras siguen
> Si una de las tareas ejecutadas dentro de invokeAny() lanza una excepción pero aún existen otras tareas ejecutándose en el pool, ¿cómo reacciona el método?
> - a. Reintenta inmediatamente la ejecución de la tarea fallida en un nuevo hilo.
> - b. Ignora el fallo de esa tarea individual y continúa esperando a que alguna de las tareas restantes finalice con éxito.
> - c. Cancela inmediatamente todas las demás tareas y lanza una ExecutionException con la causa del primer fallo.
> - d. Bloquea indefinidamente la ejecución a la espera de que el desarrollador capture el fallo.

> [!success]- Respuesta
>
> - b. ✅ Ignora el fallo de esa tarea individual y continúa esperando a que alguna de las tareas restantes finalice con éxito.
>
> *Por qué:* Ignora ese fallo y espera a que otra termine bien. [[08 - Executor framework#8.11 invokeAny()|Ver 8.11 · invokeAny()]]

> [!question] P777 · Caso de uso de invokeAny()
> ¿Cuál de los siguientes escenarios representa el caso de uso principal descrito para la aplicación de invokeAny()?
> - a. La consulta simultánea a múltiples servicios externos redundantes donde solo se requiere la respuesta más rápida.
> - b. El procesamiento por lotes donde se necesita consolidar los datos calculados por todos los worker threads.
> - c. La serialización estricta de eventos que deben procesarse secuencialmente uno detrás de otro.
> - d. La planificación periódica de tareas de mantenimiento que deben ejecutarse a intervalos fijos.

> [!success]- Respuesta
>
> - a. ✅ La consulta simultánea a múltiples servicios externos redundantes donde solo se requiere la respuesta más rápida.
>
> *Por qué:* Consultar varios servicios redundantes y quedarse con la respuesta más rápida. [[08 - Executor framework#8.11 invokeAny()|Ver 8.11 · invokeAny()]]

> [!question] P778 · Interrumpir invokeAny()
> Si el hilo que llamó a invokeAny() es interrumpido externamente mediante Thread.interrupt() mientras esperaba el resultado, ¿cuál es el comportamiento del método?
> - a. Lanza una ExecutionException que envuelve la causa de la interrupción.
> - b. Lanza una excepción InterruptedException y procede a cancelar todas las tareas en curso o pendientes.
> - c. Ignora la señal de interrupción hasta que la primera tarea complete su ejecución con éxito.
> - d. Devuelve la lista de las tareas que no pudieron completarse debido a la interrupción.

> [!success]- Respuesta
>
> - b. ✅ Lanza una excepción InterruptedException y procede a cancelar todas las tareas en curso o pendientes.
>
> *Por qué:* Lanza `InterruptedException` y cancela las tareas. [[08 - Executor framework#8.11 invokeAny()|Ver 8.11 · invokeAny()]]

> [!question] P779 · Autenticación fallida en el proyecto
> En el proyecto práctico de autenticación (Proyecto InvokeAny), ¿cómo se diseñó la tarea AuthenticationTask para indicar que un intento de autenticación no fue exitoso?
> - a. Retornando false mediante un objeto envoltorio de tipo Boolean.
> - b. Retornando el valor null dentro del método call().
> - c. Invocando internamente el método Thread.currentThread().interrupt().
> - d. Lanzando una excepción no comprobada (RuntimeException) cuando la autenticación falla.

> [!success]- Respuesta
>
> - d. ✅ Lanzando una excepción no comprobada (RuntimeException) cuando la autenticación falla.
>
> *Por qué:* `AuthenticationTask` lanza una `RuntimeException` si falla, para que `invokeAny()` no la cuente como éxito. [[08 - Executor framework#8.11 invokeAny()|Ver 8.11 · invokeAny()]]

> [!question] P780 · Tarea secundaria si la primera valida
> En el contexto de la tarea de autenticación del proyecto de ejemplo, ¿qué ocurre con la tarea de autenticación secundaria si la primera base de datos valida al usuario exitosamente?
> - a. Finaliza su consulta a la base de datos y guarda el resultado redundante en un archivo de registros.
> - b. Permanece bloqueada permanentemente esperando a que un nuevo usuario intente autenticarse.
> - c. Es interrumpida activamente durante su tiempo de espera/búsqueda, capturando la interrupción y cancelando su proceso.
> - d. Lanza una excepción ExecutionException que es capturada por el hilo principal.

> [!success]- Respuesta
>
> - c. ✅ Es interrumpida activamente durante su tiempo de espera/búsqueda, capturando la interrupción y cancelando su proceso.
>
> *Por qué:* Se interrumpe mientras espera o busca, captura la interrupción y abandona. [[08 - Executor framework#8.11 invokeAny()|Ver 8.11 · invokeAny()]]

> [!question] P781 · Capturar ExecutionException
> ¿Por qué es imprescindible capturar la excepción ExecutionException al invocar invokeAny() en el código cliente?
> - a. Porque previene que el thread pool del executor se cierre de manera imprevista.
> - b. Porque es la única forma de recuperar los objetos Future de las tareas que fueron canceladas.
> - c. Porque permite detectar y gestionar el escenario en el que ninguna de las tareas enviadas pudo completarse con éxito.
> - d. Porque es exigido por el compilador para verificar si la tarea devuelta fue interrumpida durante el timeout.

> [!success]- Respuesta
>
> - c. ✅ Porque permite detectar y gestionar el escenario en el que ninguna de las tareas enviadas pudo completarse con éxito.
>
> *Por qué:* Es la forma de detectar que no hubo ninguna tarea con éxito. [[08 - Executor framework#8.11 invokeAny()|Ver 8.11 · invokeAny()]]

> [!question] P782 · invokeAny con tiempo
> ¿Cuál es la principal ventaja de utilizar la versión con timeout de invokeAny() frente a su versión sin límite de tiempo?
> - a. Permite fijar un límite estricto de latencia y evitar que la aplicación quede bloqueada indefinidamente si ningún servicio responde a tiempo.
> - b. Garantiza que todas las tareas se ejecuten de forma secuencial evitando la competencia de recursos.
> - c. Permite obtener una lista de resultados parciales si el plazo expira antes de completar la totalidad de las tareas.
> - d. Aumenta la probabilidad de éxito de las tareas al asignarles mayor prioridad en la cola.

> [!success]- Respuesta
>
> - a. ✅ Permite fijar un límite estricto de latencia y evitar que la aplicación quede bloqueada indefinidamente si ningún servicio responde a tiempo.
>
> *Por qué:* Pone un límite de latencia y evita quedarse bloqueado para siempre. [[08 - Executor framework#8.11 invokeAny()|Ver 8.11 · invokeAny()]]

> [!question] P783 · Cancelar las pendientes
> En relación con el manejo de memoria y recursos, ¿qué beneficio directo aporta que invokeAny() cancele las tareas pendientes en la cola del ejecutor?
> - a. Incrementa el tamaño del pool de hilos para procesar nuevas llamadas a invokeAny().
> - b. Garantiza que la cola del executor se convierta automáticamente en una estructura inmutable.
> - c. Evita el procesamiento innecesario de trabajos cuyos resultados ya no son requeridos, liberando hilos y CPU.
> - d. Fuerza la ejecución inmediata del recolector de basura (Garbage Collector) sobre las tareas canceladas.

> [!success]- Respuesta
>
> - c. ✅ Evita el procesamiento innecesario de trabajos cuyos resultados ya no son requeridos, liberando hilos y CPU.
>
> *Por qué:* No se gasta CPU ni hilos en trabajo que ya no hace falta. [[08 - Executor framework#8.11 invokeAny()|Ver 8.11 · invokeAny()]]

> [!question] P784 · Colección de invokeAny()
> ¿Qué regla crucial se debe respetar con respecto a la colección de objetos Callable pasada como argumento a invokeAny() mientras la llamada está en curso?
> - a. Debe contener únicamente tareas del mismo tipo concreto de clase y no de subclases derivadas.
> - b. No se debe modificar la colección (agregar o quitar elementos) durante la ejecución bloqueante del método.
> - c. Todos sus elementos deben estar previamente ordenados según su tiempo estimado de ejecución.
> - d. Debe convertirse explícitamente a un arreglo estático Callable[] antes de enviarla.

> [!success]- Respuesta
>
> - b. ✅ No se debe modificar la colección (agregar o quitar elementos) durante la ejecución bloqueante del método.
>
> *Por qué:* No se puede modificar mientras se ejecuta. [[08 - Executor framework#8.11 invokeAny()|Ver 8.11 · invokeAny()]]

> [!question] P785 · invokeAny(null)
> Si se envía una colección con el valor null al método invokeAny(), ¿cuál es el comportamiento esperado?
> - a. Retorna inmediatamente el valor null sin ejecutar nada.
> - b. Lanza una excepción IllegalArgumentException.
> - c. Crea una colección vacía internamente y espera hasta que se añada alguna tarea.
> - d. Lanza una excepción NullPointerException.

> [!success]- Respuesta
>
> - d. ✅ Lanza una excepción NullPointerException.
>
> *Por qué:* `NullPointerException`. [[08 - Executor framework#8.11 invokeAny()|Ver 8.11 · invokeAny()]]

> [!question] P786 · Tarea cancelable
> Para que una tarea Callable personalizada pueda ser cancelada eficazmente por invokeAny() cuando otra gana la competencia, ¿qué requisito debe cumplir el código interno de la tarea?
> - a. Debe ser receptiva a la interrupción, respondiendo a InterruptedException o comprobando el estado de interrupción del hilo.
> - b. Debe ejecutarse en un hilo configurado previamente como demonio (daemon thread).
> - c. Debe invocar explícitamente al método Future.cancel() en su bloque finally.
> - d. Debe implementar obligatoriamente la interfaz AutoCloseable para cerrar sus recursos.

> [!success]- Respuesta
>
> - a. ✅ Debe ser receptiva a la interrupción, respondiendo a InterruptedException o comprobando el estado de interrupción del hilo.
>
> *Por qué:* Debe responder a la interrupción (`InterruptedException` o comprobar el indicador). [[08 - Executor framework#8.11 invokeAny()|Ver 8.11 · invokeAny()]]

> [!question] P787 · invokeAny() vs submit()
> ¿En qué se diferencia fundamentalmente la gestión de resultados de invokeAny() con respecto a submit() cuando se envían múltiples tareas?
> - a. invokeAny() ejecuta todas las tareas en el hilo llamador, mientras que submit() las envía siempre al thread pool.
> - b. submit() solo permite enviar tareas Runnable, mientras que invokeAny() solo permite tareas Callable.
> - c. invokeAny() gestiona la espera y entrega directamente el primer resultado válido, mientras que submit() exige gestionar manualmente los Future individualmente.
> - d. submit() cancela automáticamente las tareas lentas, mientras que invokeAny() las deja ejecutándose indefinidamente.

> [!success]- Respuesta
>
> - c. ✅ invokeAny() gestiona la espera y entrega directamente el primer resultado válido, mientras que submit() exige gestionar manualmente los Future individualmente.
>
> *Por qué:* `invokeAny()` gestiona la espera y devuelve el primer resultado válido; con `submit()` hay que gestionar cada `Future` a mano. [[08 - Executor framework#8.11 invokeAny()|Ver 8.11 · invokeAny()]]

> [!question] P788 · Fallan todas
> Si todas las tareas Callable enviadas al método `invokeAny()` finalizan lanzando una excepción, el método no retorna ningún valor y lanza una excepción de tipo `______`

> [!success]- Respuesta
>
> ✅ `ExecutionException`
>
> *Por qué:* `invokeAny()` no devuelve nada. [[08 - Executor framework#8.11 invokeAny()|Ver 8.11 · invokeAny()]]

> [!question] P789 · Plazo agotado
> Si se especifica un tiempo límite al invocar `invokeAny()` y este transcurre sin que ninguna tarea finalice exitosamente, se lanza una excepción de tipo `______`

> [!success]- Respuesta
>
> ✅ `TimeoutException`
>
> *Por qué:* Ninguna terminó a tiempo. [[08 - Executor framework#8.11 invokeAny()|Ver 8.11 · invokeAny()]]

> [!question] P790 · Llamador interrumpido
> Si el hilo que ha llamado a `invokeAny()` es interrumpido mientras aguarda los resultados, el método aborta y lanza una excepción de tipo `______`

> [!success]- Respuesta
>
> ✅ `InterruptedException`
>
> *Por qué:* El método aborta. [[08 - Executor framework#8.11 invokeAny()|Ver 8.11 · invokeAny()]]

> [!question] P791 · Tipo de las tareas
> Las tareas pasadas en la colección a `invokeAny()` deben implementar la interfaz `______` , ya que es necesario poder retornar un resultado directamente al hilo invocador.

> [!success]- Respuesta
>
> ✅ `Callable`
>
> *Por qué:* Hace falta devolver un resultado. [[08 - Executor framework#8.11 invokeAny()|Ver 8.11 · invokeAny()]]

> [!question] P792 · Tipo devuelto
> Si la colección de tareas pasada a `invokeAny()` contiene elementos de tipo `Callable<V>`, la firma del método indica que este devolverá un valor de tipo `______`

> [!success]- Respuesta
>
> ✅ `V` (el tipo genérico del `Callable<V>`)
>
> *Por qué:* `<T> T invokeAny(Collection<? extends Callable<T>>)`. [[08 - Executor framework#8.11 invokeAny()|Ver 8.11 · invokeAny()]]

#### Cuestionario 8-19 · 8.19 ExecutorCompletionService

> [!question] P793 · Problema de los Future individuales
> ¿Cuál es la principal desventaja del modelo tradicional de procesamiento de resultados con ExecutorService y objetos Future individuales que motiva el uso de ExecutorCompletionService?
> - a. Obliga a crear una subclase personalizada de Thread por cada tarea enviada al ejecutor.
> - b. Exige que el hilo que procesa los resultados consulte o espere los objetos Future secuencialmente o en orden de envío, lo que puede causar bloqueos innecesarios si una tarea lenta se procesa antes que otras ya completadas.
> - c. Desacopla el envío de tareas de su ejecución física en el thread pool.
> - d. Impide completamente que las tareas de tipo Callable puedan devolver excepciones al hilo llamador.

> [!success]- Respuesta
>
> - b. ✅ Exige que el hilo que procesa los resultados consulte o espere los objetos Future secuencialmente o en orden de envío, lo que puede causar bloqueos innecesarios si una tarea lenta se procesa antes que otras ya completadas.
>
> *Por qué:* Si se recorren en orden de envío, una tarea lenta bloquea el procesado de otras que ya terminaron. [[08 - Executor framework#8.19 ExecutorCompletionService|Ver 8.19 · ExecutorCompletionService]]

> [!question] P794 · Componentes de ExecutorCompletionService
> ¿Cuáles son los dos componentes principales que constituyen internamente un ExecutorCompletionService?
> - a. Un ThreadFactory personalizado y un RejectedExecutionHandler.
> - b. Un ThreadPoolExecutor y una lista sincronizada Collections.synchronizedList.
> - c. Un ExecutorService (productor de ejecución) y una `BlockingQueue<Future<V>>` (broker de resultados completados).
> - d. Un ScheduledExecutorService y una SynchronousQueue.

> [!success]- Respuesta
>
> - c. ✅ Un ExecutorService (productor de ejecución) y una `BlockingQueue<Future<V>>` (broker de resultados completados).
>
> *Por qué:* Un `ExecutorService` que ejecuta y una `BlockingQueue<Future<V>>` donde se van dejando los terminados. [[08 - Executor framework#8.19 ExecutorCompletionService|Ver 8.19 · ExecutorCompletionService]]

> [!question] P795 · Encolado automático
> ¿Cómo logra ExecutorCompletionService que los objetos Future se encolen automáticamente en su BlockingQueue interna tan pronto como finaliza una tarea?
> - a. Invocando explícitamente el método setUncaughtExceptionHandler() en el hilo ejecutor.
> - b. Modificando directamente el código fuente de la máquina virtual Java para interceptar la llamada al método call().
> - c. Creando internamente un objeto de la clase QueuingFuture (subclase de FutureTask) que sobrescribe el método done() para auto-encolarse al completar la tarea.
> - d. Mediante un hilo demonio interno que realiza polling continuo a la lista de tareas activas.

> [!success]- Respuesta
>
> - c. ✅ Creando internamente un objeto de la clase QueuingFuture (subclase de FutureTask) que sobrescribe el método done() para auto-encolarse al completar la tarea.
>
> *Por qué:* Envuelve cada tarea en un `QueuingFuture` (subclase de `FutureTask`) cuyo `done()` lo mete en la cola. [[08 - Executor framework#8.19 ExecutorCompletionService|Ver 8.19 · ExecutorCompletionService]]

> [!question] P796 · get() de un Future de la cola
> ¿Qué comportamiento tiene la llamada al método Future.get() sobre un objeto Future recién extraído de ExecutorCompletionService a través de take() o poll()?
> - a. Reiniciará la ejecución de la tarea si esta finalizó con un error.
> - b. Retornará de forma inmediata sin bloquearse, ya que la tarea asociada forzosamente ya ha finalizado su ejecución (isDone() es true).
> - c. Se bloqueará indefinidamente hasta que el hilo consumidor notifique al hilo productor.
> - d. Lanzará siempre una excepción IllegalStateException si no se ha llamado previamente a isDone().

> [!success]- Respuesta
>
> - b. ✅ Retornará de forma inmediata sin bloquearse, ya que la tarea asociada forzosamente ya ha finalizado su ejecución (isDone() es true).
>
> *Por qué:* Devuelve al momento, porque la tarea ya ha terminado. [[08 - Executor framework#8.19 ExecutorCompletionService|Ver 8.19 · ExecutorCompletionService]]

> [!question] P797 · submit(Runnable, V result)
> En el marco de ExecutorCompletionService, ¿cuál es la función del método submit(Runnable runnable, V result)?
> - a. Transforma el Runnable en un Callable que retorna una excepción encapsulada de tipo V.
> - b. Envía el Runnable al ejecutor y, tras completar su ejecución, establece el valor result proporcionado en el Future que se encola en el servicio.
> - c. Ejecuta el Runnable de forma síncrona en el hilo llamador y le asigna el valor result.
> - d. Cancela la ejecución del Runnable si el resultado result es nulo.

> [!success]- Respuesta
>
> - b. ✅ Envía el Runnable al ejecutor y, tras completar su ejecución, establece el valor result proporcionado en el Future que se encola en el servicio.
>
> *Por qué:* Ejecuta el `Runnable` y, al terminar, el `Future` encolado tiene `result` como valor. [[08 - Executor framework#8.19 ExecutorCompletionService|Ver 8.19 · ExecutorCompletionService]]

> [!question] P798 · No usar los Future de submit()
> ¿Por qué se considera desaconsejado que los hilos productores utilicen directamente los objetos Future retornados por el método submit() de un CompletionService?
> - a. Porque lanzarían una excepción UnsupportedOperationException al invocar cualquier método.
> - b. Porque llamar a métodos de obtención en ese Future acoplaría nuevamente el envío con el consumo de resultados, anulando el propósito de CompletionService.
> - c. Porque el método cancel() de esos objetos Future destruye inmediatamente el thread pool.
> - d. Porque los objetos Future retornados por submit() en CompletionService siempre son nulos.

> [!success]- Respuesta
>
> - b. ✅ Porque llamar a métodos de obtención en ese Future acoplaría nuevamente el envío con el consumo de resultados, anulando el propósito de CompletionService.
>
> *Por qué:* Esperar en ellos vuelve a acoplar envío y consumo, que es lo que `CompletionService` quiere separar. [[08 - Executor framework#8.19 ExecutorCompletionService|Ver 8.19 · ExecutorCompletionService]]

> [!question] P799 · take() vs poll()
> ¿Qué diferencia existe entre los métodos take() y poll() proporcionados por la interfaz CompletionService para la extracción de resultados?
> - a. take() destruye las tareas canceladas, mientras que poll() las ejecuta nuevamente.
> - b. take() se bloquea de forma indefinida hasta que haya un Future disponible en la cola, mientras que poll() intenta extraer inmediatamente un Future y retorna null si la cola está vacía.
> - c. take() solo funciona con tareas de tipo Runnable, mientras que poll() solo acepta Callable.
> - d. take() es no bloqueante y retorna null si no hay resultados, mientras que poll() se bloquea indefinidamente.

> [!success]- Respuesta
>
> - b. ✅ take() se bloquea de forma indefinida hasta que haya un Future disponible en la cola, mientras que poll() intenta extraer inmediatamente un Future y retorna null si la cola está vacía.
>
> *Por qué:* `take()` espera hasta que haya un `Future`; `poll()` devuelve `null` si la cola está vacía. [[08 - Executor framework#8.19 ExecutorCompletionService|Ver 8.19 · ExecutorCompletionService]]

> [!question] P800 · poll(timeout)
> ¿Cómo se comporta el método sobrecargado poll(long timeout, TimeUnit unit) en un ExecutorCompletionService?
> - a. Lanza una excepción TimeoutException inmediatamente si la cola no tiene elementos al llamar al método.
> - b. Finaliza el hilo llamador y lo elimina del pool de hilos.
> - c. Cancela automáticamente todas las tareas pendientes en el ejecutor si transcurre el tiempo indicado sin respuestas.
> - d. Espera hasta el tiempo máximo especificado a que haya un Future disponible; si expira el tiempo sin resultados, retorna null.

> [!success]- Respuesta
>
> - d. ✅ Espera hasta el tiempo máximo especificado a que haya un Future disponible; si expira el tiempo sin resultados, retorna null.
>
> *Por qué:* Espera hasta el plazo; si no llega nada, devuelve `null`. [[08 - Executor framework#8.19 ExecutorCompletionService|Ver 8.19 · ExecutorCompletionService]]

> [!question] P801 · Limitación de CompletionService
> ¿Cuál es una de las limitaciones inherentes al uso de CompletionService frente a otras abstracciones como CompletableFuture?
> - a. No permite procesar tareas que devuelvan valores genéricos parametrizados con tipos de datos complejos.
> - b. Requiere obligatoriamente utilizar hilos de la interfaz de usuario para consumir los resultados.
> - c. Es incompatible con ejecutores creados a través de Executors.newCachedThreadPool().
> - d. Los hilos consumidores solo pueden obtener Future de tareas que ya han finalizado, imposibilitando el control individual de tareas en curso (como cancelación previa o verificación de estado mientras se ejecutan).

> [!success]- Respuesta
>
> - d. ✅ Los hilos consumidores solo pueden obtener Future de tareas que ya han finalizado, imposibilitando el control individual de tareas en curso (como cancelación previa o verificación de estado mientras se ejecutan).
>
> *Por qué:* El consumidor solo ve tareas ya terminadas: no puede cancelar ni consultar las que están en marcha. [[08 - Executor framework#8.19 ExecutorCompletionService|Ver 8.19 · ExecutorCompletionService]]

> [!question] P802 · Orden de entrega
> ¿En qué orden entrega ExecutorCompletionService los resultados de los objetos Future a los hilos consumidores a través de su cola de completitud?
> - a. En el estricto orden secuencial en el que las tareas fueron enviadas mediante el método submit().
> - b. Ordenados prioritariamente de acuerdo con el valor numérico devuelto por la tarea.
> - c. En el orden de finalización de las tareas, es decir, a medida que van terminando su ejecución independientemente de cuándo fueron enviadas.
> - d. En orden inverso al envío (LIFO: Last In, First Out).

> [!success]- Respuesta
>
> - c. ✅ En el orden de finalización de las tareas, es decir, a medida que van terminando su ejecución independientemente de cuándo fueron enviadas.
>
> *Por qué:* Por orden de finalización. [[08 - Executor framework#8.19 ExecutorCompletionService|Ver 8.19 · ExecutorCompletionService]]

> [!question] P803 · Quedarse con el primero
> En un escenario donde se envían múltiples tareas redundantes a un ExecutorCompletionService y solo se necesita el primer resultado exitoso, ¿qué patrón se suele aplicar para gestionar el resto de tareas?
> - a. Esperar a que la cola interna se llene por completo antes de llamar al método poll().
> - b. Guardar los Future retornados al hacer submit() en una lista y, al obtener el primer resultado con take(), iterar esa lista y llamar a cancel(true) en las tareas pendientes.
> - c. Reinvocar el método submit() pasando tareas nulas para sobrescribir las tareas en ejecución.
> - d. Llamar inmediatamente a shutdownNow() en el ExecutorCompletionService para eliminar la cola interna sin tocar el ejecutor.

> [!success]- Respuesta
>
> - b. ✅ Guardar los Future retornados al hacer submit() en una lista y, al obtener el primer resultado con take(), iterar esa lista y llamar a cancel(true) en las tareas pendientes.
>
> *Por qué:* Guardar los `Future` de `submit()`, tomar el primero con `take()` y cancelar el resto con `cancel(true)`. [[08 - Executor framework#8.19 ExecutorCompletionService|Ver 8.19 · ExecutorCompletionService]]

> [!question] P804 · done() de QueuingFuture
> ¿Qué sucede internamente cuando el método done() de la clase interna QueuingFuture es invocado por el framework?
> - a. Se elimina la tarea de la memoria sin guardar su resultado ni su excepción.
> - b. El objeto QueuingFuture se auto-encola en la BlockingQueue gestionada por el ExecutorCompletionService.
> - c. El hilo principal se suspende hasta que todos los consumidores liberen el cerrojo de sincronización.
> - d. Se lanza automáticamente una excepción ExecutionException para notificar al consumidor.

> [!success]- Respuesta
>
> - b. ✅ El objeto QueuingFuture se auto-encola en la BlockingQueue gestionada por el ExecutorCompletionService.
>
> *Por qué:* Se mete a sí mismo en la `BlockingQueue` del servicio. [[08 - Executor framework#8.19 ExecutorCompletionService|Ver 8.19 · ExecutorCompletionService]]

> [!question] P805 · Tarea fallida en CompletionService
> Si una tarea Callable enviada a un ExecutorCompletionService finaliza lanzando una excepción no controlada, ¿cuál es el resultado al extraer su Future y llamar a get()?
> - a. El servicio se detiene y cierra automáticamente el ExecutorService subyacente.
> - b. El método take() lanzará una NullPointerException antes de entregar el objeto Future.
> - c. El método get() lanzará una ExecutionException que encapsula la excepción original lanzada por la tarea Callable.
> - d. El Future no se encola en el CompletionService y se pierde silenciosamente.

> [!success]- Respuesta
>
> - c. ✅ El método get() lanzará una ExecutionException que encapsula la excepción original lanzada por la tarea Callable.
>
> *Por qué:* Su `get()` lanza `ExecutionException` con la original dentro. [[08 - Executor framework#8.19 ExecutorCompletionService|Ver 8.19 · ExecutorCompletionService]]

> [!question] P806 · TaskProducer
> En el proyecto de ejemplo PR039-ExecutorCompletionService, ¿cuál es el rol de los hilos TaskProducer?
> - a. Extraer resultados de la cola del ExecutorCompletionService mediante la llamada al método take().
> - b. Generar tareas de cálculo de factorial y enviarlas al CompletionService mediante su método submit().
> - c. Cancelar activamente el ejecutor en cuanto detectan una excepción de tipo IllegalArgumentException.
> - d. Crear subclases directas de FutureTask para sobrescribir el método done().

> [!success]- Respuesta
>
> - b. ✅ Generar tareas de cálculo de factorial y enviarlas al CompletionService mediante su método submit().
>
> *Por qué:* Genera tareas de factorial y las envía con `submit()` al `CompletionService`. [[08 - Executor framework#8.19 ExecutorCompletionService|Ver 8.19 · ExecutorCompletionService]]

> [!question] P807 · TaskConsumer
> En el proyecto de ejemplo de ExecutorCompletionService, ¿qué rol cumple la clase TaskConsumer?
> - a. Reemplazar la BlockingQueue interna por una SynchronousQueue cuando la carga aumenta.
> - b. Enviar tareas Callable a la cola del ejecutor utilizando un bucle de comprobación rápida.
> - c. Ejecutar un bucle donde llama a completionService.take() para extraer e imprimir los resultados o errores de las tareas a medida que se completan.
> - d. Interrumpir a los hilos TaskProducer cuando el factorial devuelto es mayor que 1000.

> [!success]- Respuesta
>
> - c. ✅ Ejecutar un bucle donde llama a completionService.take() para extraer e imprimir los resultados o errores de las tareas a medida que se completan.
>
> *Por qué:* En bucle hace `take()` e imprime resultados o errores según van terminando. [[08 - Executor framework#8.19 ExecutorCompletionService|Ver 8.19 · ExecutorCompletionService]]

> [!question] P808 · Interrumpir take()
> ¿Qué ocurre si un hilo consumidor está bloqueado esperando en el método take() de ExecutorCompletionService y su hilo es interrumpido mediante interrupt()?
> - a. El servicio ignora la interrupción y permanece bloqueado hasta que llegue una tarea completada.
> - b. El método take() retorna silenciosamente un objeto Future con valor null.
> - c. El método take() lanza la excepción InterruptedException.
> - d. Se elimina automáticamente la cola de completitud e imprime una traza por la consola.

> [!success]- Respuesta
>
> - c. ✅ El método take() lanza la excepción InterruptedException.
>
> *Por qué:* Lanza `InterruptedException`. [[08 - Executor framework#8.19 ExecutorCompletionService|Ver 8.19 · ExecutorCompletionService]]

> [!question] P809 · poll() con la cola vacía
> Si la cola interna de completitud de un ExecutorCompletionService está vacía y un hilo invoca el método poll() sin parámetros, ¿cuál es el resultado devuelto de inmediato?
> - a. Se bloquea indefinidamente hasta que finalice la primera tarea.
> - b. Retorna null.
> - c. Lanza una excepción NoSuchElementException.
> - d. Retorna un Future cuyo método isDone() devuelve false.

> [!success]- Respuesta
>
> - b. ✅ Retorna null.
>
> *Por qué:* Devuelve `null`. [[08 - Executor framework#8.19 ExecutorCompletionService|Ver 8.19 · ExecutorCompletionService]]

> [!question] P810 · CompletionService y ExecutorCompletionService
> ¿Cuál de las siguientes afirmaciones describe con precisión la relación entre CompletionService y ExecutorCompletionService?
> - a. CompletionService es la clase concreta e ExecutorCompletionService es una interfaz funcional introducida en Java 8.
> - b. Ambas son clases abstractas que heredan de AbstractExecutorService.
> - c. CompletionService es la interfaz que define el contrato de gestión de resultados, y ExecutorCompletionService es su implementación estándar en Java.
> - d. ExecutorCompletionService extiende directamente de ThreadPoolExecutor para añadir soporte de temporizadores.

> [!success]- Respuesta
>
> - c. ✅ CompletionService es la interfaz que define el contrato de gestión de resultados, y ExecutorCompletionService es su implementación estándar en Java.
>
> *Por qué:* `CompletionService` es la interfaz y `ExecutorCompletionService` su implementación estándar. [[08 - Executor framework#8.19 ExecutorCompletionService|Ver 8.19 · ExecutorCompletionService]]

> [!question] P811 · Alternativa de más nivel
> Frente a flujos de trabajo concurrentes complejos con composición de tareas y gestión avanzada de dependencias o fallbacks, ¿qué alternativa de mayor nivel supera las limitaciones de ExecutorCompletionService según el texto?
> - a. La implementación manual de bloqueos con synchronized sobre variables primitivas.
> - b. La utilización de CompletableFuture o reactive streams.
> - c. El uso directo de java.util.Timer y TimerTask.
> - d. La sustitución de Callable por invocaciones explícitamente sincronizadas sobre Thread.stop().

> [!success]- Respuesta
>
> - b. ✅ La utilización de CompletableFuture o reactive streams.
>
> *Por qué:* `CompletableFuture` o *reactive streams*. [[08 - Executor framework#8.19 ExecutorCompletionService|Ver 8.19 · ExecutorCompletionService]]

> [!question] P812 · ResultOrThrowable
> En el proyecto PR039-ExecutorCompletionService, ¿para qué se utiliza la clase auxiliar ResultOrThrowable dentro de FactorialCalculation?
> - a. Para encapsular en el objeto resultado de la tarea o bien el valor calculado con éxito o bien la excepción producida durante la ejecución.
> - b. Para sincronizar los hilos productores mediante un semáforo de conteo.
> - c. Para convertir una tarea de tipo Runnable en un objeto de tipo CompletableFuture.
> - d. Para obligar al ejecutor a usar la política de rechazo CallerRunsPolicy.

> [!success]- Respuesta
>
> - a. ✅ Para encapsular en el objeto resultado de la tarea o bien el valor calculado con éxito o bien la excepción producida durante la ejecución.
>
> *Por qué:* Lleva o el valor calculado o la excepción producida. [[08 - Executor framework#8.19 ExecutorCompletionService|Ver 8.19 · ExecutorCompletionService]]

> [!question] P813 · Implementación de CompletionService
> La implementación principal de la interfaz `CompletionService` proporcionada por la API de concurrencia de Java para gestionar resultados de tareas según su orden de finalización es la clase `______`

> [!success]- Respuesta
>
> ✅ `ExecutorCompletionService`
>
> *Por qué:* Entrega los resultados por orden de finalización. [[08 - Executor framework#8.19 ExecutorCompletionService|Ver 8.19 · ExecutorCompletionService]]

> [!question] P814 · Callback de QueuingFuture
> Para lograr la inserción automática en la cola de bloqueo, la clase `QueuingFuture` sobrescribe el método callback protected llamado `______` heredado de `FutureTask`.

> [!success]- Respuesta
>
> ✅ `done()`
>
> *Por qué:* Método protegido de `FutureTask`. [[08 - Executor framework#8.19 ExecutorCompletionService|Ver 8.19 · ExecutorCompletionService]]

> [!question] P815 · Cola de resultados
> El componente dentro de `ExecutorCompletionService` que actúa como broker de resultados para almacenar los objetos `Future` finalizados es una cola que implementa la interfaz `______`

> [!success]- Respuesta
>
> ✅ `BlockingQueue`
>
> *Por qué:* `BlockingQueue<Future<V>>`. [[08 - Executor framework#8.19 ExecutorCompletionService|Ver 8.19 · ExecutorCompletionService]]

> [!question] P816 · Extraer sin bloquear
> El método de `CompletionService` que intenta extraer inmediatamente un `Future` completado sin bloquear el hilo invocador si la cola está vacía se denomina `______`

> [!success]- Respuesta
>
> ✅ `poll()`
>
> *Por qué:* Devuelve `null` si no hay nada. [[08 - Executor framework#8.19 ExecutorCompletionService|Ver 8.19 · ExecutorCompletionService]]

> [!question] P817 · Extraer bloqueando
> Para extraer un `Future` de la cola interna de `CompletionService` bloqueando al hilo consumidor indefinidamente hasta que una tarea finalice, se utiliza el método `______`

> [!success]- Respuesta
>
> ✅ `take()`
>
> *Por qué:* Espera a que termine alguna tarea. [[08 - Executor framework#8.19 ExecutorCompletionService|Ver 8.19 · ExecutorCompletionService]]

> [!question] P818 · poll() con la cola vacía
> Si la cola de completitud no contiene ninguna tarea finalizada en el momento de invocar el método `poll()` sin argumentos de tiempo, este retorna el valor `______`

> [!success]- Respuesta
>
> ✅ `null`
>
> *Por qué:* No bloquea. [[08 - Executor framework#8.19 ExecutorCompletionService|Ver 8.19 · ExecutorCompletionService]]

> [!question] P819 · isDone() de un Future extraído
> Dado que `ExecutorCompletionService` solo encola tareas tras su terminación, la invocación del método `isDone()` sobre cualquier `Future` extraído de la cola siempre retorna `______`

> [!success]- Respuesta
>
> ✅ `true`
>
> *Por qué:* Solo se encolan tareas terminadas. [[08 - Executor framework#8.19 ExecutorCompletionService|Ver 8.19 · ExecutorCompletionService]]

> [!question] P820 · Enviar tareas
> El método genérico definido en la interfaz `CompletionService` utilizado para enviar tareas de cálculo al ejecutor interno se denomina `______`

> [!success]- Respuesta
>
> ✅ `submit()`
>
> *Por qué:* `submit(Callable<V>)` o `submit(Runnable, V)`. [[08 - Executor framework#8.19 ExecutorCompletionService|Ver 8.19 · ExecutorCompletionService]]

> [!question] P821 · Interrupción en take()/poll()
> Cuando un hilo consumidor está esperando en una llamada a `take()` o `poll()` con tiempo límite y es interrumpido, se lanza la excepción chequeada `______`

> [!success]- Respuesta
>
> ✅ `InterruptedException`
>
> *Por qué:* Excepción comprobada. [[08 - Executor framework#8.19 ExecutorCompletionService|Ver 8.19 · ExecutorCompletionService]]

> [!question] P822 · Nunca bloquea
> Una ventaja clave al consumir un `Future` obtenido de `CompletionService` es que invocar su método `______` nunca bloqueará al hilo consumidor.

> [!success]- Respuesta
>
> ✅ `get()`
>
> *Por qué:* La tarea ya terminó. [[08 - Executor framework#8.19 ExecutorCompletionService|Ver 8.19 · ExecutorCompletionService]]

> [!question] P823 · Quién ejecuta las tareas
> En la arquitectura de `ExecutorCompletionService`, el componente responsable de ejecutar las tareas en el pool de hilos es de tipo `______`

> [!success]- Respuesta
>
> ✅ `Executor` (`ExecutorService`)
>
> *Por qué:* El ejecutor que se pasa al constructor. [[08 - Executor framework#8.19 ExecutorCompletionService|Ver 8.19 · ExecutorCompletionService]]

> [!question] P824 · Interfaz de gestión de resultados
> La interfaz de la API de concurrencia que abstrae un servicio especializado en la gestión de resultados de tareas completadas de tipo V se denomina `______`

> [!success]- Respuesta
>
> ✅ `CompletionService`
>
> *Por qué:* `CompletionService<V>`. [[08 - Executor framework#8.19 ExecutorCompletionService|Ver 8.19 · ExecutorCompletionService]]

## Esquema de repaso

| Tema | Cuestionarios | Preguntas | Lo que más cae |
| --- | --- | --- | --- |
| 3 · Gestión de hilos | 6 | 144 | Estados del hilo (BLOCKED vs WAITING vs TIMED_WAITING), `start()` vs `run()`, `IllegalThreadStateException`, prioridades orientativas, interrupción cooperativa y el indicador que se limpia, `join()` y sus variantes |
| 4 · Cerrojos | 7 | 179 | `volatile` = solo visibilidad, monitor = cerrojo + condición, `wait()` libera el cerrojo y va en `while`, `Lock` en `finally`, `tryLock`, modo justo y *barging*, `Condition`, `Semaphore` |
| 5 · Barreras | 4 | 102 | `CountDownLatch` de un solo uso, `CyclicBarrier` reutilizable y `BrokenBarrierException`, `Phaser` dinámico (`register`, `arriveAndDeregister`, `onAdvance`), `Exchanger` con dos hilos |
| 6 · Variables atómicas | 3 | 56 | CAS (V, A, B), optimista vs pesimista, *lock-free*, problema ABA y `AtomicStampedReference`, `compareAndSet`, `LongAdder` y acumuladores |
| 8 · Executor framework | 12 | 343 | Fases de `ThreadPoolExecutor`, colas (`SynchronousQueue`, `LinkedBlockingQueue`), riesgos de `Executors`, políticas de rechazo, `shutdown` vs `shutdownNow`, `Future` y Java 19, `invokeAll`/`invokeAny`, `CompletionService` |

## Relaciones

- [[DAM/Programacion_de_Servicios_y_Procesos/Indice|Índice de PSyP]]
- [[03 - Gestión de hilos]]: apuntes del Tema 3
- [[04 - Cerrojos]]: apuntes del Tema 4
- [[05 - Barreras]]: apuntes del Tema 5
- [[08 - Executor framework]]: apuntes del Tema 8
- [[1.1 Explicacion desde cero (T3-T5)]]: teoría desde cero para el examen RA2
- [[3.1 Examen RA2 resuelto paso a paso (T3-T5)]]: práctico del examen RA2

## Para repasar

- [ ] Cuestionario 3-1 · 3.1 Introducción a los hilos (29 preguntas)
- [ ] Cuestionario 3-2 · 3.2 La clase Thread (25 preguntas)
- [ ] Cuestionario 3-3 · 3.3 La interfaz Runnable (30 preguntas)
- [ ] Cuestionario 3-4 · 3.4 Prioridad de los hilos (19 preguntas)
- [ ] Cuestionario 3-6 · 3.6 Dormir un hilo (20 preguntas)
- [ ] Cuestionario 3-7 · 3.7 Esperar la finalización de un hilo (21 preguntas)
- [ ] Cuestionario 4-1 · 4.1 Introducción a los sincronizadores (35 preguntas)
- [ ] Cuestionario 4-2 · 4.2 Volatile (24 preguntas)
- [ ] Cuestionario 4-3 · 4.3 Cerrojo intrínseco (23 preguntas)
- [ ] Cuestionario 4-6 · 4.6 Condiciones y wait/notify (28 preguntas)
- [ ] Cuestionario 4-7 · 4.7 La interfaz Lock (30 preguntas)
- [ ] Cuestionario 4-8 · 4.8 Condition (18 preguntas)
- [ ] Cuestionario 4-11 · 4.11 Semaphore (21 preguntas)
- [ ] Cuestionario 5-2 · 5.2 CountDownLatch (22 preguntas)
- [ ] Cuestionario 5-3 · 5.3 CyclicBarrier (29 preguntas)
- [ ] Cuestionario 5-4 · 5.4 Phaser (32 preguntas)
- [ ] Cuestionario 5-5 · 5.5 Exchanger (19 preguntas)
- [ ] Cuestionario 6-1 · 6.1 Paquete atomic (18 preguntas)
- [ ] Cuestionario 6-2 · 6.2 Variables atómicas (19 preguntas)
- [ ] Cuestionario 6-3 · 6.3 Acumuladores atómicos (19 preguntas)
- [ ] Cuestionario 8-1 · 8.1 Introducción al executor framework (19 preguntas)
- [ ] Cuestionario 8-2 · 8.2 Executor (28 preguntas)
- [ ] Cuestionario 8-3 · 8.3 ThreadPoolExecutor (37 preguntas)
- [ ] Cuestionario 8-4 · 8.4 Terminación de un ejecutor (34 preguntas)
- [ ] Cuestionario 8-5 · 8.5 CachedThreadPool (30 preguntas)
- [ ] Cuestionario 8-6 · 8.6 FixedThreadPool (34 preguntas)
- [ ] Cuestionario 8-7 · 8.7 Callable (16 preguntas)
- [ ] Cuestionario 8-8 · 8.8 Future (36 preguntas)
- [ ] Cuestionario 8-9 · 8.9 Métodos de envío de tareas en la interfaz ExecutorService (26 preguntas)
- [ ] Cuestionario 8-10 · 8.10 invokeAll() (26 preguntas)
- [ ] Cuestionario 8-11 · 8.11 invokeAny() (25 preguntas)
- [ ] Cuestionario 8-19 · 8.19 ExecutorCompletionService (32 preguntas)

## Guía relacionada

- [[1.1 Explicacion desde cero (T3-T5)|Explicación desde cero (T3–T5)]]
- [[3.1 Examen RA2 resuelto paso a paso (T3-T5)|Examen RA2 resuelto paso a paso]]
