---
asignatura: PSyP
tipo: indice
curso: 2026-27
tags:
  - DAM/indice
---

# Programación de Servicios y Procesos — Índice

> [!tip] Preparación de examen RA2 (Temas 3, 4 y 5)
> - 🐣 [[1.1 Explicacion desde cero (T3-T5)|Explicación desde cero]] — empieza aquí: solo lo que sale en los tests (hilos, cerrojos, semáforos, barreras, variables atómicas y ejecutores) con analogías, avisos de test, qué sincronizador toca según el enunciado, plantilla del práctico y chuleta.
> - 🗂️ [[1.2 Fichas de cada herramienta (T3-T8)|Fichas de cada herramienta]] — qué es cada herramienta (de `Thread` a `ExecutorCompletionService`), cuándo se usa, cómo se usa en pasos, código mínimo y errores típicos. Para consultar rápido mientras completas un `TODO`.
> - 🧭 [[3.0 Guia practica desde cero (T3-T8)|Guía práctica desde cero]] — para el práctico: cómo reconocer la herramienta en una historia (el profe no la dirá) y un ejemplo ejecutado de cada una, todos en la cocina del friegaplatos: hilos, `interrupt`/`join`, `synchronized`, `volatile`, `wait`/`notifyAll`, `Lock` + `Condition`, `Semaphore`, las cuatro barreras, atómicas (T6) y ejecutores (T8). Proyecto en `GuiaPractica/`.
> - 🏋️ [[3.2 Ejercicios con TODO (T3-T8)]] — 15 historias para adivinar la herramienta y 6 ejercicios con `// TODO` (dos simulacros de dos ejercicios + dos extra), con solución plegada y salida real. Proyecto en `EjerciciosTODO/`.
> - ⚡ [[3.4 Ejercicios con TODO en estatico (T3-T8)]] — **el formato del examen: todo en `static` dentro de `Main`**. Chuleta «de clases a estático» (campos `static`, `Main::metodo`, la `i` en la lambda, `wait()` sin `this`), 9 ejercicios con `// TODO` (uno por herramienta) y un simulacro cronometrado de 2. Proyecto en `EjerciciosTODOEstatico/` (`src/` con TODO, `solucion/` resuelto).
> - 🧑‍🏫 [[3.5 Explicacion de los ejercicios en estatico (T3-T8)]] — la sesión del 03/12 por escrito: E1–E9 y el simulacro explicados desde cero (portero del semáforo, cuenta atrás, punto de encuentro, llave y salas de espera, pizarra del `volatile`, oficina del pool, lista del `Phaser`), el método de 4 pasos para el examen y una chuleta final.
> - 🎯 [[3.6 Examen RA2 en estatico con TODO (T3-T5)]] — **el examen del año pasado (alumnos + parking «Baldomero») en estático con `// TODO`**, para hacerlo cronometrado. Proyecto en `ExamenRA2Estatico/` (`src/` con TODO, `solucion/` resuelto).
> - 🍽️ [[3.3 Ejercicio completo resuelto (T3-T8)]] — un solo ejercicio con **todo** lo de la guía práctica (una noche en el restaurante: de los hilos y `volatile` a `Phaser`, `Exchanger`, atómicas y los cuatro usos del ejecutor), resuelto clase a clase, con la salida real explicada y pruebas para romperlo. Proyecto en `EjercicioCompleto/`.
> - 💻 [[3.1 Examen RA2 resuelto paso a paso (T3-T5)]] — el examen RA2 del año pasado (alumnos y profesor, parking «Baldomero») resuelto desde cero: `CountDownLatch`, `CyclicBarrier`, `Semaphore` + `ReentrantLock`. Proyecto en `ExamenRA2/`.
> - ✅ [[PSP - Cuestionarios Temas 3-8|Cuestionarios Moodle (T3–T8)]] — las 824 preguntas de los cuestionarios 3-1 … 8-19, una sección por apartado, con la respuesta plegada, el porqué y el enlace al apunte.

> [!tip] Preparación de examen (Temas 1 y 2)
> - 🐣 [[1.1 Explicacion desde cero (T1-T2)|Explicación desde cero]] — empieza aquí: Tema 1 y Tema 2 con analogías y palabras de los huecos (test del jueves), Tema 2 paso a paso y recetario para completar funciones.
> - 📝 [[3.2 Simulacro examen practico (T2)]] — simulacro del práctico (1 h, 24 huecos + 12 líneas completas) · [[3.3 Simulacro examen practico (T2) - Soluciones|soluciones]]
> - 🧠 [[1.2 Guia y chuleta (T1-T2)|Teoría y chuleta]] — conceptos, tablas comparativas y resumen final.
> - ✅ [[2.1 Repaso general - 55 preguntas (T1-T2)]] — 55 preguntas tipo test con solución razonada.
> - ⏱️ [[2.2 Simulacros por apartado (T1)]] — 8 simulacros (174 preguntas de los cuestionarios Moodle, uno por apartado) con hoja de respuestas.
> - 📝 [[2.4 Examen completo - 50 preguntas (T1)]] — examen completo de 50 preguntas con opciones barajadas y patrones de respuesta detectados.
> - ⏱️ [[2.3 Simulacros por apartado (T2)]] — 5 simulacros (las 149 preguntas reales de los cuestionarios 2-1 … 2-5, uno por apartado) con hoja de respuestas.
> - 📝 [[2.5 Examen completo - 40 preguntas (T2)]] — examen tipo test del Tema 2 (30 de test + 10 de hueco de los cuestionarios 2-1 … 2-5), con nota con y sin penalización.
> - 💻 [[3.1 Ejercicios resueltos (T1-T2)]] — ejercicios resueltos y explicados (huecos de código).
> - 🧪 [[3.4 Examen del año pasado]] — enunciado real del examen práctico (Analizador de textos distribuido; proyecto `CharacterCounterExamen`).

> [!example] Exámenes del curso pasado (2025-26), resueltos por un compañero (sin corregir)
> **1.er trimestre**
> - 🧪 [[Examen 2025-26 - PSyP RA1 Procesos (1T)]] — Temas 1 y 2 · intento a medias del mismo examen que [[3.4 Examen del año pasado]].
> - 🧪 [[Examen 2025-26 - PSyP RA2 Hilos (1T)]] — Tema 3 · alumnos y profesor, parking «Baldomero» · enunciado en foto (solo la página 2).
>
> **2.º trimestre**
> - 🧪 [[Examen 2025-26 - PSyP RA3 Sockets (2T)]] — cliente/servidor con sockets · sin enunciado.
> - 🧪 [[Examen 2025-26 - PSyP RA4 API REST (2T)]] — cliente HTTP de una API REST · sin enunciado.

# Procesos e Hilos

- [[01 - Programación concurrente|1 - Programación concurrente]] ✅ completo
	- [[01 - Programación concurrente#1.1 Programa vs. Proceso|1.1 Programa vs. Proceso]] ✅
	- [[01 - Programación concurrente#1.2 Computación concurrente|1.2 Computación concurrente]] ✅
	- [[01 - Programación concurrente#1.3 Procesos en el sistema operativo|1.3 Procesos en el sistema operativo]] ✅
	- [[01 - Programación concurrente#1.4 Técnicas de programación concurrente|1.4 Técnicas de programación concurrente]] ✅
	- [[01 - Programación concurrente#1.5 Orden de ejecución|1.5 Orden de ejecución]] ✅
	- [[01 - Programación concurrente#1.6 Sincronización|1.6 Sincronización]] ✅
	- [[01 - Programación concurrente#1.7 Comunicación|1.7 Comunicación]] ✅
	- [[01 - Programación concurrente#1.8 Corrección en los programas concurrentes|1.8 Corrección en los programas concurrentes]] ✅
	- [[1.C - Cuestionario Apartado 1.1]] ✅ 38/40 (auto-test)
	- [[1.R - Preguntas del Tema 1]] ✅ (repaso 14 preguntas)
	- [[1.R2 - Preguntas del Tema 1 (II)]] ✅ (repaso 13 preguntas)

- [[02 - Gestión de procesos|2 - Gestión de procesos]] ✅ completo
	- [[02 - Gestión de procesos#2.1 Instalación, ejecución y empaquetado de Java|2.1 Instalación, ejecución y empaquetado de Java]] ✅
	- [[02 - Gestión de procesos#2.2 Gestión de subprocesos|2.2 Gestión de subprocesos]] ✅
	- [[02 - Gestión de procesos#2.3 Flujos de comunicación entre procesos|2.3 Flujos de comunicación entre procesos]] ✅
	- [[02 - Gestión de procesos#2.4 Finalización de subprocesos|2.4 Finalización de subprocesos]] ✅
	- [[02 - Gestión de procesos#2.5 Información sobre procesos|2.5 Información sobre procesos]] ✅
	- [[2.Repaso - Ejercicio filtro con subproceso]] ✅
	- [[2.Repaso - Listar archivos con Runtime]] ✅
	- [[2.E - Ejercicio filtro con subproceso]] ✅
	- [[2.E2 - Listar archivos con Runtime]] ✅
	- [[2.E3 - Diccionario con subprocesos]] ✅
	- [[2.E4 - Invertir líneas con subproceso]] ✅

- [[03 - Gestión de hilos|3 - Gestión de hilos]] ✅ completo
	- [[03 - Gestión de hilos#3.1 Introducción a los hilos|3.1 Introducción a los hilos]] ✅
	- [[03 - Gestión de hilos#3.2 La clase Thread|3.2 La clase Thread]] ✅
	- [[03 - Gestión de hilos#3.3 La interfaz Runnable|3.3 La interfaz Runnable]] ✅
	- [[03 - Gestión de hilos#3.4 Prioridad de los hilos|3.4 Prioridad de los hilos]] ✅
	- [[03 - Gestión de hilos#3.5 Interrumpir un hilo|3.5 Interrumpir un hilo]] ✅
	- [[03 - Gestión de hilos#3.6 Dormir un hilo|3.6 Dormir un hilo]] ✅
	- [[03 - Gestión de hilos#3.7 Esperar la finalización de un hilo|3.7 Esperar la finalización de un hilo]] ✅
	- [[03 - Gestión de hilos#3.8 Hilos daemon|3.8 Hilos daemon]] ✅
	- [[03 - Gestión de hilos#3.9 UncaughtExceptionHandler|3.9 UncaughtExceptionHandler]] ✅
	- [[03 - Gestión de hilos#3.10 ThreadGroup|3.10 ThreadGroup]] ✅
	- [[03 - Gestión de hilos#3.11 ThreadFactory|3.11 ThreadFactory]] ✅
	- [[03 - Gestión de hilos#3.12 ThreadLocal|3.12 ThreadLocal]] ✅
	- [[3.E - Ejercicios del Tema 3]] (en curso: ejercicios 3.1–3.4)

- [[04 - Cerrojos|4 - Cerrojos]] ✅ completo
	- [[04 - Cerrojos#4.1 Introducción a los sincronizadores|4.1 Introducción a los sincronizadores]] ✅
	- [[04 - Cerrojos#4.2 Volatile|4.2 Volatile]] ✅
	- [[04 - Cerrojos#4.3 Cerrojo intrínseco|4.3 Cerrojo intrínseco]] ✅
	- [[04 - Cerrojos#4.4 Sincronización independiente (lock striping)|4.4 Sincronización independiente (lock striping)]] ✅
	- [[04 - Cerrojos#4.5 Espera activa (spin waiting)|4.5 Espera activa (spin waiting)]] ✅
	- [[04 - Cerrojos#4.6 Condiciones y wait/notify|4.6 Condiciones y wait/notify]] ✅
	- [[04 - Cerrojos#4.7 La interfaz Lock|4.7 La interfaz Lock]] ✅
	- [[04 - Cerrojos#4.8 Condition|4.8 Condition]] ✅
	- [[04 - Cerrojos#4.9 ReentrantReadWriteLock|4.9 ReentrantReadWriteLock]] ✅
	- [[04 - Cerrojos#4.10 StampedLock|4.10 StampedLock]] ✅
	- [[04 - Cerrojos#4.11 Semaphore|4.11 Semaphore]] ✅
	- [[04 - Cerrojos#4.12 La cena de los filósofos|4.12 La cena de los filósofos]] ✅
	- [[04 - Ejercicios del Tema 4]] ✅ (ejercicios 4.1–4.7: marcador, Friegaplatos, banco, logística, Friegaplatos con `Condition`, supermercado y Marco/Polo con semáforos)

- [[05 - Barreras|5 - Barreras]] ✅ completo
	- [[05 - Barreras#5.1 Barreras de sincronización|5.1 Barreras de sincronización]] ✅
	- [[05 - Barreras#5.2 CountDownLatch|5.2 CountDownLatch]] ✅
	- [[05 - Barreras#5.3 CyclicBarrier|5.3 CyclicBarrier]] ✅
	- [[05 - Barreras#5.4 Phaser|5.4 Phaser]] ✅
	- [[05 - Barreras#5.5 Exchanger|5.5 Exchanger]] ✅
	- [[05 - Ejercicios del Tema 5]] ✅ (ejercicios 5.1–5.3: regalo para la maestra con `CountDownLatch` y etapa ciclista con `CyclicBarrier` y con `Phaser`)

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
    
- [[08 - Executor framework|8 - Executor framework]] ✅ completo
    - [[08 - Executor framework#8.1 Introducción al executor framework|8.1 Introducción al executor framework]] ✅
    - [[08 - Executor framework#8.2 Executor|8.2 Executor]] ✅
    - [[08 - Executor framework#8.3 ThreadPoolExecutor|8.3 ThreadPoolExecutor]] ✅
    - [[08 - Executor framework#8.4 Terminación de un ejecutor|8.4 Terminación de un ejecutor]] ✅
    - [[08 - Executor framework#8.5 CachedThreadPool|8.5 CachedThreadPool]] ✅
    - [[08 - Executor framework#8.6 FixedThreadPool|8.6 FixedThreadPool]] ✅
    - [[08 - Executor framework#8.7 Callable|8.7 Callable]] ✅
    - [[08 - Executor framework#8.8 Future|8.8 Future]] ✅
    - [[08 - Executor framework#8.9 Métodos de envío de tareas en la interfaz ExecutorService|8.9 Métodos de envío de tareas en la interfaz ExecutorService]] ✅
    - [[08 - Executor framework#8.10 invokeAll()|8.10 invokeAll()]] ✅
    - [[08 - Executor framework#8.11 invokeAny()|8.11 invokeAny()]] ✅
    - [[08 - Executor framework#8.12 ThreadFactory|8.12 ThreadFactory]] ✅
    - [[08 - Executor framework#8.13 RejectedExecutionHandler|8.13 RejectedExecutionHandler]] ✅
    - [[08 - Executor framework#8.14 ScheduledThreadPoolExecutor|8.14 ScheduledThreadPoolExecutor]] ✅
    - [[08 - Executor framework#8.15 Planificación del inicio de ejecución de una tarea|8.15 Planificación del inicio de ejecución de una tarea]] ✅
    - [[08 - Executor framework#8.16 Ejecutar una tarea de manera periódica|8.16 Ejecutar una tarea de manera periódica]] ✅
    - [[08 - Executor framework#8.17 Cancelación de tareas y terminación del ScheduledThreadPoolExecutor|8.17 Cancelación de tareas y terminación del ScheduledThreadPoolExecutor]] ✅
    - [[08 - Executor framework#8.18 FutureTask|8.18 FutureTask]] ✅
    - [[08 - Executor framework#8.19 ExecutorCompletionService|8.19 ExecutorCompletionService]] ✅
    - [[08 - Ejercicios del Tema 8]] (en curso: ejercicios 8.1–8.3, tablas de potencias con `CachedThreadPool` y `FixedThreadPool`, suma de una matriz con `submit` e `invokeAll` y búsqueda en una matriz con `invokeAny`)
    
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

# Networking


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

# Programación Segura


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