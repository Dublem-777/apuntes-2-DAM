<!-- generado por scripts/generar_readmes.py: no editar a mano -->
# Programación de Servicios y Procesos

[🏠 Volver al inicio](../../README.md)

## 📂 Temas

| Carpeta | Notas |
| --- | --- |
| [Preparación_examen_temas_3_a_5](Preparaci%C3%B3n_examen_temas_3_a_5/README.md) | 9 |
| [Tema 1](Tema%201/README.md) | 4 |
| [Tema 2](Tema%202/README.md) | 5 |
| [Tema 3](Tema%203/README.md) | 2 |
| [Tema 4](Tema%204/README.md) | 2 |
| [Tema 5](Tema%205/README.md) | 2 |
| [Tema 8](Tema%208/README.md) | 2 |

---

## 🗂️ Índice de la asignatura

> Copia del `Indice.md` de Obsidian con los enlaces adaptados a GitHub.

## Programación de Servicios y Procesos — Índice

> [!TIP]
> **Preparación de examen RA2 (Temas 3, 4 y 5)**
> - 🐣 [Explicación desde cero](Preparaci%C3%B3n_examen_temas_3_a_5/1%20-%20Teoria/1.1%20Explicacion%20desde%20cero%20%28T3-T5%29.md) — empieza aquí: solo lo que sale en los tests (hilos, cerrojos, semáforos, barreras, variables atómicas y ejecutores) con analogías, avisos de test, qué sincronizador toca según el enunciado, plantilla del práctico y chuleta.
> - 🗂️ [Fichas de cada herramienta](Preparaci%C3%B3n_examen_temas_3_a_5/1%20-%20Teoria/1.2%20Fichas%20de%20cada%20herramienta%20%28T3-T8%29.md) — qué es cada herramienta (de `Thread` a `ExecutorCompletionService`), cuándo se usa, cómo se usa en pasos, código mínimo y errores típicos. Para consultar rápido mientras completas un `TODO`.
> - 🧭 [Guía práctica desde cero](Preparaci%C3%B3n_examen_temas_3_a_5/3%20-%20Practico/3.0%20Guia%20practica%20desde%20cero%20%28T3-T8%29.md) — para el práctico: cómo reconocer la herramienta en una historia (el profe no la dirá) y un ejemplo ejecutado de cada una, todos en la cocina del friegaplatos: hilos, `interrupt`/`join`, `synchronized`, `volatile`, `wait`/`notifyAll`, `Lock` + `Condition`, `Semaphore`, las cuatro barreras, atómicas (T6) y ejecutores (T8). Proyecto en `GuiaPractica/`.
> - 🏋️ 3.2 Ejercicios con TODO (T3-T8) — 15 historias para adivinar la herramienta y 6 ejercicios con `// TODO` (dos simulacros de dos ejercicios + dos extra), con solución plegada y salida real. Proyecto en `EjerciciosTODO/`.
> - ⚡ [3.4 Ejercicios con TODO en estatico (T3-T8)](Preparaci%C3%B3n_examen_temas_3_a_5/3%20-%20Practico/3.4%20Ejercicios%20con%20TODO%20en%20estatico%20%28T3-T8%29.md) — **el formato del examen: todo en `static` dentro de `Main`**. Chuleta «de clases a estático» (campos `static`, `Main::metodo`, la `i` en la lambda, `wait()` sin `this`), 9 ejercicios con `// TODO` (uno por herramienta) y un simulacro cronometrado de 2. Proyecto en `EjerciciosTODOEstatico/` (`src/` con TODO, `solucion/` resuelto).
> - 🧑‍🏫 [3.5 Explicacion de los ejercicios en estatico (T3-T8)](Preparaci%C3%B3n_examen_temas_3_a_5/3%20-%20Practico/3.5%20Explicacion%20de%20los%20ejercicios%20en%20estatico%20%28T3-T8%29.md) — la sesión del 03/12 por escrito: E1–E9 y el simulacro explicados desde cero (portero del semáforo, cuenta atrás, punto de encuentro, llave y salas de espera, pizarra del `volatile`, oficina del pool, lista del `Phaser`), el método de 4 pasos para el examen y una chuleta final.
> - 🎯 [3.6 Examen RA2 en estatico con TODO (T3-T5)](Preparaci%C3%B3n_examen_temas_3_a_5/3%20-%20Practico/3.6%20Examen%20RA2%20en%20estatico%20con%20TODO%20%28T3-T5%29.md) — **el examen del año pasado (alumnos + parking «Baldomero») en estático con `// TODO`**, para hacerlo cronometrado. Proyecto en `ExamenRA2Estatico/` (`src/` con TODO, `solucion/` resuelto).
> - 🍽️ [3.3 Ejercicio completo resuelto (T3-T8)](Preparaci%C3%B3n_examen_temas_3_a_5/3%20-%20Practico/3.3%20Ejercicio%20completo%20resuelto%20%28T3-T8%29.md) — un solo ejercicio con **todo** lo de la guía práctica (una noche en el restaurante: de los hilos y `volatile` a `Phaser`, `Exchanger`, atómicas y los cuatro usos del ejecutor), resuelto clase a clase, con la salida real explicada y pruebas para romperlo. Proyecto en `EjercicioCompleto/`.
> - 💻 [3.1 Examen RA2 resuelto paso a paso (T3-T5)](Preparaci%C3%B3n_examen_temas_3_a_5/3%20-%20Practico/3.1%20Examen%20RA2%20resuelto%20paso%20a%20paso%20%28T3-T5%29.md) — el examen RA2 del año pasado (alumnos y profesor, parking «Baldomero») resuelto desde cero: `CountDownLatch`, `CyclicBarrier`, `Semaphore` + `ReentrantLock`. Proyecto en `ExamenRA2/`.
> - ✅ [Cuestionarios Moodle (T3–T8)](Preparaci%C3%B3n_examen_temas_3_a_5/1%20-%20Teoria/PSP%20-%20Cuestionarios%20Temas%203-8.md) — las 824 preguntas de los cuestionarios 3-1 … 8-19, una sección por apartado, con la respuesta plegada, el porqué y el enlace al apunte.

> [!TIP]
> **Preparación de examen (Temas 1 y 2)**
> - 🐣 Explicación desde cero — empieza aquí: Tema 1 y Tema 2 con analogías y palabras de los huecos (test del jueves), Tema 2 paso a paso y recetario para completar funciones.
> - 📝 3.2 Simulacro examen practico (T2) — simulacro del práctico (1 h, 24 huecos + 12 líneas completas) · soluciones
> - 🧠 Teoría y chuleta — conceptos, tablas comparativas y resumen final.
> - ✅ 2.1 Repaso general - 55 preguntas (T1-T2) — 55 preguntas tipo test con solución razonada.
> - ⏱️ 2.2 Simulacros por apartado (T1) — 8 simulacros (174 preguntas de los cuestionarios Moodle, uno por apartado) con hoja de respuestas.
> - 📝 2.4 Examen completo - 50 preguntas (T1) — examen completo de 50 preguntas con opciones barajadas y patrones de respuesta detectados.
> - ⏱️ 2.3 Simulacros por apartado (T2) — 5 simulacros (las 149 preguntas reales de los cuestionarios 2-1 … 2-5, uno por apartado) con hoja de respuestas.
> - 📝 2.5 Examen completo - 40 preguntas (T2) — examen tipo test del Tema 2 (30 de test + 10 de hueco de los cuestionarios 2-1 … 2-5), con nota con y sin penalización.
> - 💻 3.1 Ejercicios resueltos (T1-T2) — ejercicios resueltos y explicados (huecos de código).
> - 🧪 3.4 Examen del año pasado — enunciado real del examen práctico (Analizador de textos distribuido; proyecto `CharacterCounterExamen`).

> [!NOTE]
> **Exámenes del curso pasado (2025-26), resueltos por un compañero (sin corregir)**
> **1.er trimestre**
> - 🧪 Examen 2025-26 - PSyP RA1 Procesos (1T) — Temas 1 y 2 · intento a medias del mismo examen que 3.4 Examen del año pasado.
> - 🧪 Examen 2025-26 - PSyP RA2 Hilos (1T) — Tema 3 · alumnos y profesor, parking «Baldomero» · enunciado en foto (solo la página 2).
>
> **2.º trimestre**
> - 🧪 Examen 2025-26 - PSyP RA3 Sockets (2T) — cliente/servidor con sockets · sin enunciado.
> - 🧪 Examen 2025-26 - PSyP RA4 API REST (2T) — cliente HTTP de una API REST · sin enunciado.

## Procesos e Hilos

- [1 - Programación concurrente](Tema%201/01%20-%20Programaci%C3%B3n%20concurrente.md) ✅ completo
	- [1.1 Programa vs. Proceso](Tema%201/01%20-%20Programaci%C3%B3n%20concurrente.md#11-programa-vs-proceso) ✅
	- [1.2 Computación concurrente](Tema%201/01%20-%20Programaci%C3%B3n%20concurrente.md#12-computación-concurrente) ✅
	- [1.3 Procesos en el sistema operativo](Tema%201/01%20-%20Programaci%C3%B3n%20concurrente.md#13-procesos-en-el-sistema-operativo) ✅
	- [1.4 Técnicas de programación concurrente](Tema%201/01%20-%20Programaci%C3%B3n%20concurrente.md#14-técnicas-de-programación-concurrente) ✅
	- [1.5 Orden de ejecución](Tema%201/01%20-%20Programaci%C3%B3n%20concurrente.md#15-orden-de-ejecución) ✅
	- [1.6 Sincronización](Tema%201/01%20-%20Programaci%C3%B3n%20concurrente.md#16-sincronización) ✅
	- [1.7 Comunicación](Tema%201/01%20-%20Programaci%C3%B3n%20concurrente.md#17-comunicación) ✅
	- [1.8 Corrección en los programas concurrentes](Tema%201/01%20-%20Programaci%C3%B3n%20concurrente.md#18-corrección-en-los-programas-concurrentes) ✅
	- [1.C - Cuestionario Apartado 1.1](Tema%201/Ejercicios/1.C%20-%20Cuestionario%20Apartado%201.1.md) ✅ 38/40 (auto-test)
	- [1.R - Preguntas del Tema 1](Tema%201/Ejercicios/1.R%20-%20Preguntas%20del%20Tema%201.md) ✅ (repaso 14 preguntas)
	- [1.R2 - Preguntas del Tema 1 (II)](Tema%201/Ejercicios/1.R2%20-%20Preguntas%20del%20Tema%201%20%28II%29.md) ✅ (repaso 13 preguntas)

- [2 - Gestión de procesos](Tema%202/02%20-%20Gesti%C3%B3n%20de%20procesos.md) ✅ completo
	- [2.1 Instalación, ejecución y empaquetado de Java](Tema%202/02%20-%20Gesti%C3%B3n%20de%20procesos.md#21-instalación-ejecución-y-empaquetado-de-java) ✅
	- [2.2 Gestión de subprocesos](Tema%202/02%20-%20Gesti%C3%B3n%20de%20procesos.md#22-gestión-de-subprocesos) ✅
	- [2.3 Flujos de comunicación entre procesos](Tema%202/02%20-%20Gesti%C3%B3n%20de%20procesos.md#23-flujos-de-comunicación-entre-procesos) ✅
	- [2.4 Finalización de subprocesos](Tema%202/02%20-%20Gesti%C3%B3n%20de%20procesos.md#24-finalización-de-subprocesos) ✅
	- [2.5 Información sobre procesos](Tema%202/02%20-%20Gesti%C3%B3n%20de%20procesos.md#25-información-sobre-procesos) ✅
	- 2.Repaso - Ejercicio filtro con subproceso ✅
	- 2.Repaso - Listar archivos con Runtime ✅
	- [2.E - Ejercicio filtro con subproceso](Tema%202/Ejercicios/2.E%20-%20Ejercicio%20filtro%20con%20subproceso.md) ✅
	- [2.E2 - Listar archivos con Runtime](Tema%202/Ejercicios/2.E2%20-%20Listar%20archivos%20con%20Runtime.md) ✅
	- [2.E3 - Diccionario con subprocesos](Tema%202/Ejercicios/2.E3%20-%20Diccionario%20con%20subprocesos.md) ✅
	- [2.E4 - Invertir líneas con subproceso](Tema%202/Ejercicios/2.E4%20-%20Invertir%20l%C3%ADneas%20con%20subproceso.md) ✅

- [3 - Gestión de hilos](Tema%203/03%20-%20Gesti%C3%B3n%20de%20hilos.md) ✅ completo
	- [3.1 Introducción a los hilos](Tema%203/03%20-%20Gesti%C3%B3n%20de%20hilos.md#31-introducción-a-los-hilos) ✅
	- [3.2 La clase Thread](Tema%203/03%20-%20Gesti%C3%B3n%20de%20hilos.md#32-la-clase-thread) ✅
	- [3.3 La interfaz Runnable](Tema%203/03%20-%20Gesti%C3%B3n%20de%20hilos.md#33-la-interfaz-runnable) ✅
	- [3.4 Prioridad de los hilos](Tema%203/03%20-%20Gesti%C3%B3n%20de%20hilos.md#34-prioridad-de-los-hilos) ✅
	- [3.5 Interrumpir un hilo](Tema%203/03%20-%20Gesti%C3%B3n%20de%20hilos.md#35-interrumpir-un-hilo) ✅
	- [3.6 Dormir un hilo](Tema%203/03%20-%20Gesti%C3%B3n%20de%20hilos.md#36-dormir-un-hilo) ✅
	- [3.7 Esperar la finalización de un hilo](Tema%203/03%20-%20Gesti%C3%B3n%20de%20hilos.md#37-esperar-la-finalización-de-un-hilo) ✅
	- [3.8 Hilos daemon](Tema%203/03%20-%20Gesti%C3%B3n%20de%20hilos.md#38-hilos-daemon) ✅
	- [3.9 UncaughtExceptionHandler](Tema%203/03%20-%20Gesti%C3%B3n%20de%20hilos.md#39-uncaughtexceptionhandler) ✅
	- [3.10 ThreadGroup](Tema%203/03%20-%20Gesti%C3%B3n%20de%20hilos.md#310-threadgroup) ✅
	- [3.11 ThreadFactory](Tema%203/03%20-%20Gesti%C3%B3n%20de%20hilos.md#311-threadfactory) ✅
	- [3.12 ThreadLocal](Tema%203/03%20-%20Gesti%C3%B3n%20de%20hilos.md#312-threadlocal) ✅
	- [3.E - Ejercicios del Tema 3](Tema%203/Ejercicios/3.E%20-%20Ejercicios%20del%20Tema%203.md) (en curso: ejercicios 3.1–3.4)

- [4 - Cerrojos](Tema%204/04%20-%20Cerrojos.md) ✅ completo
	- [4.1 Introducción a los sincronizadores](Tema%204/04%20-%20Cerrojos.md#41-introducción-a-los-sincronizadores) ✅
	- [4.2 Volatile](Tema%204/04%20-%20Cerrojos.md#42-volatile) ✅
	- [4.3 Cerrojo intrínseco](Tema%204/04%20-%20Cerrojos.md#43-cerrojo-intrínseco) ✅
	- [4.4 Sincronización independiente (lock striping)](Tema%204/04%20-%20Cerrojos.md#44-sincronización-independiente-lock-striping) ✅
	- [4.5 Espera activa (spin waiting)](Tema%204/04%20-%20Cerrojos.md#45-espera-activa-spin-waiting) ✅
	- [4.6 Condiciones y wait/notify](Tema%204/04%20-%20Cerrojos.md#46-condiciones-y-waitnotify) ✅
	- [4.7 La interfaz Lock](Tema%204/04%20-%20Cerrojos.md#47-la-interfaz-lock) ✅
	- [4.8 Condition](Tema%204/04%20-%20Cerrojos.md#48-condition) ✅
	- [4.9 ReentrantReadWriteLock](Tema%204/04%20-%20Cerrojos.md#49-reentrantreadwritelock) ✅
	- [4.10 StampedLock](Tema%204/04%20-%20Cerrojos.md#410-stampedlock) ✅
	- [4.11 Semaphore](Tema%204/04%20-%20Cerrojos.md#411-semaphore) ✅
	- [4.12 La cena de los filósofos](Tema%204/04%20-%20Cerrojos.md#412-la-cena-de-los-filósofos) ✅
	- [04 - Ejercicios del Tema 4](Tema%204/Ejercicios/04%20-%20Ejercicios%20del%20Tema%204.md) ✅ (ejercicios 4.1–4.7: marcador, Friegaplatos, banco, logística, Friegaplatos con `Condition`, supermercado y Marco/Polo con semáforos)

- [5 - Barreras](Tema%205/05%20-%20Barreras.md) ✅ completo
	- [5.1 Barreras de sincronización](Tema%205/05%20-%20Barreras.md#51-barreras-de-sincronización) ✅
	- [5.2 CountDownLatch](Tema%205/05%20-%20Barreras.md#52-countdownlatch) ✅
	- [5.3 CyclicBarrier](Tema%205/05%20-%20Barreras.md#53-cyclicbarrier) ✅
	- [5.4 Phaser](Tema%205/05%20-%20Barreras.md#54-phaser) ✅
	- [5.5 Exchanger](Tema%205/05%20-%20Barreras.md#55-exchanger) ✅
	- [05 - Ejercicios del Tema 5](Tema%205/Ejercicios/05%20-%20Ejercicios%20del%20Tema%205.md) ✅ (ejercicios 5.1–5.3: regalo para la maestra con `CountDownLatch` y etapa ciclista con `CyclicBarrier` y con `Phaser`)

- 6 - Variables atómicas
    - [Intro 6]
    - [6.1 - Paquete atomic]
    - [6.2 - Variables atómicas]
    - [6.3 - Acumuladores atómicos]
    - [6.4 - VarHandle]
    
- 7 - Colecciones thread-safe
    - [Intro 7]
    - [7.1 - Tipos de colecciones thread-safe]
    - [7.2 - Unmodifiable collections]
    - [7.3 - Copy on write collections]
    - [7.4 - Inmutable collections]
    - [7.5 - Synchronized collections]
    - [7.6 - Concurrent-aware collections]
    - [7.7 - Concurrent-aware collections que usan cerrojos]
    - [7.8 - Lock-free concurrent-aware collections]
    
- [8 - Executor framework](Tema%208/08%20-%20Executor%20framework.md) ✅ completo
    - [8.1 Introducción al executor framework](Tema%208/08%20-%20Executor%20framework.md#81-introducción-al-executor-framework) ✅
    - [8.2 Executor](Tema%208/08%20-%20Executor%20framework.md#82-executor) ✅
    - [8.3 ThreadPoolExecutor](Tema%208/08%20-%20Executor%20framework.md#83-threadpoolexecutor) ✅
    - [8.4 Terminación de un ejecutor](Tema%208/08%20-%20Executor%20framework.md#84-terminación-de-un-ejecutor) ✅
    - [8.5 CachedThreadPool](Tema%208/08%20-%20Executor%20framework.md#85-cachedthreadpool) ✅
    - [8.6 FixedThreadPool](Tema%208/08%20-%20Executor%20framework.md#86-fixedthreadpool) ✅
    - [8.7 Callable](Tema%208/08%20-%20Executor%20framework.md#87-callable) ✅
    - [8.8 Future](Tema%208/08%20-%20Executor%20framework.md#88-future) ✅
    - [8.9 Métodos de envío de tareas en la interfaz ExecutorService](Tema%208/08%20-%20Executor%20framework.md#89-métodos-de-envío-de-tareas-en-la-interfaz-executorservice) ✅
    - [8.10 invokeAll()](Tema%208/08%20-%20Executor%20framework.md#810-invokeall) ✅
    - [8.11 invokeAny()](Tema%208/08%20-%20Executor%20framework.md#811-invokeany) ✅
    - [8.12 ThreadFactory](Tema%208/08%20-%20Executor%20framework.md#812-threadfactory) ✅
    - [8.13 RejectedExecutionHandler](Tema%208/08%20-%20Executor%20framework.md#813-rejectedexecutionhandler) ✅
    - [8.14 ScheduledThreadPoolExecutor](Tema%208/08%20-%20Executor%20framework.md#814-scheduledthreadpoolexecutor) ✅
    - [8.15 Planificación del inicio de ejecución de una tarea](Tema%208/08%20-%20Executor%20framework.md#815-planificación-del-inicio-de-ejecución-de-una-tarea) ✅
    - [8.16 Ejecutar una tarea de manera periódica](Tema%208/08%20-%20Executor%20framework.md#816-ejecutar-una-tarea-de-manera-periódica) ✅
    - [8.17 Cancelación de tareas y terminación del ScheduledThreadPoolExecutor](Tema%208/08%20-%20Executor%20framework.md#817-cancelación-de-tareas-y-terminación-del-scheduledthreadpoolexecutor) ✅
    - [8.18 FutureTask](Tema%208/08%20-%20Executor%20framework.md#818-futuretask) ✅
    - [8.19 ExecutorCompletionService](Tema%208/08%20-%20Executor%20framework.md#819-executorcompletionservice) ✅
    - [08 - Ejercicios del Tema 8](Tema%208/Ejercicios/08%20-%20Ejercicios%20del%20Tema%208.md) (en curso: ejercicios 8.1–8.3, tablas de potencias con `CachedThreadPool` y `FixedThreadPool`, suma de una matriz con `submit` e `invokeAll` y búsqueda en una matriz con `invokeAny`)
    
- 9 - Fork-Join framework
    - [Intro 9]
    - [9.1 - Introducción al Fork-Join framework]
    - [9.2 - ForkJoinPool]
    - [9.3 - ForkJoinTask]
    - [9.4 - Algoritmo de robo de trabajo]
    - [9.5 - RecursiveAction]
    - [9.6 - RecursiveTask]
    - [9.7 - Common Fork-Join pool]
    
- 10 - CompletableFuture
    - [Intro 10]
    - [10.1 - Introducción a CompletableFuture]
    - [10.2 - Nomenclatura de los métodos]
    - [10.3 - Métodos factoría]
    - [10.4 - Obtención del valor]
    - [10.5 - Ejecutar un runnable asíncronamente]
    - [10.6 - Consumir el resultado asíncronamente]
    - [10.7 - Transformar el resultado asíncronamente]
    - [10.8 - Gestión de excepciones]
    - [10.9 - Completado explícito]
    - [10.10 - Trabajo con más de dos CompletableFuture]
    
- 11 - Hilos virtuales y concurrencia estructurada
    - [Intro 11]
    - [11.1 - Hilos virtuales]
    - [11.2 - Concurrencia estructurada]

---

## Networking


- 12 - Sockets
    - [Intro] 
    - [12.1 - Arquitectura Cliente Servidor]
    - [12.2 - TCP/IP]
    - [12.3 - InetAddress y NetworkInterface]
    - [12.4 - Concepto de socket]
    - [12.5 - Sockets orientados a conexión]
    - [12.6 - Sockets no orientados a conexión]
    
- 13 - HTTP
    - [Intro]
    - [13.1 - URI]
    - [13.2 - URL]
    - [13.3 - URLEncoder y URLDecoder]
    - [13.4 - UrlConnection]
    - [13.5 - Protocolo HTTP]
    - [13.6 - Arquitectura REST]
    - [13.7 - HttpURLConnection]
    - [13.8 - OkHttp]
    - [13.9 - HttpClient]
    - [13.10 - Retrofit]
    
- 14 - Otros protocolos de la capa de aplicación
    - [14.1 - FTP]
    - [14.2 - Mail]
    
- 19 - APIs REST con Spring boot
    - [19.1 - Spring]
    - [19.2 - Spring IoC]
    - [19.3 - Definición de entidades JPA]
    - [19.4 - Definición de un rest controller y consulta de entidades]
    - [19.5 - Consulta de una entidad a partir de su id]
    - [19.6 - Respuesta de error por defecto]
    - [19.7 - Eliminar una entidad]
    - [19.8 - Actualizar una entidad]
    - [19.9 - Agregar una entidad]
    - [19.10 - Request params]
    - [19.11 - Necesidad de validación]
    - [19.12 - Paginación]
    - [19.13 - Relaciones entre entidades]
    - [19.14 - Documentación de APIs REST con OpenAPI 3 y Swagger]
    - [19.15 - CORS (Cross-Origin Resource Sharing)]
    - [19.16 - Niveles de madurez de Richardson]
    - [19.17 - Nesecidad de securizar nuestra API Rest]
    - [19.18 - JWT]

---

## Programación Segura


15 - Criptografía
- [Intro]
- [15.1 - Objetivos de seguridad]
- [15.2 - Definición de criptografía]
- [15.3 - Tipos de algoritmos y de cifradores]
- [15.4 - JCA y JCE]
- [15.5 - Proveedores y motores criptográficos]
- [15.6 - Claves criptográficas]
- [15.7 - Funciones hash]
- [15.8 - Algoritmos de criptografía simétrica]
- [15.9 - MAC y HMAC]
- [15.10 - Algoritmos de criptografía asimétrica]
- [15.11 - Claves de sesión]
- [15.12 - Firma digital]
- [15.13 - Certificado digital]
- [15.14 - Encriptar y desencriptar flujos de datos]
- [15.15 - Herramienta keytool y almacén de claves]
- [15.16 - Firma de archivos jar]
- [15.17 - TLS/SSL y SSH]
- [15.18 - Sockets seguros]
- [15.19 - Herramienta OpenSSL]
