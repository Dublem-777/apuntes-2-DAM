---
asignatura: PSyP
tema: 1
tipo: tema
estado: completo
fecha: 2026-09-18
tags:
  - DAM/tema
  - DAM/psyp/programacion-concurrente
  - DAM/psyp/programa-vs-proceso
  - DAM/psyp/computacion-concurrente
  - DAM/psyp/procesos-en-el-so
  - DAM/psyp/tecnicas-concurrentes
  - DAM/psyp/orden-ejecucion
  - DAM/psyp/sincronizacion
  - DAM/psyp/comunicacion
  - DAM/psyp/correccion
---

# 1 · Programación concurrente

> [!info] Asignatura
> [[DAM/Programacion_de_Servicios_y_Procesos/Indice|Programación de Servicios y Procesos]] · Tema 1 · Programación concurrente

## Índice del tema

- [[#1.1 Programa vs. Proceso]] ✅
- [[#1.2 Computación concurrente]] ✅
- [[#1.3 Procesos en el sistema operativo]] ✅
- [[#1.4 Técnicas de programación concurrente]] ✅
- [[#1.5 Orden de ejecución]] ✅
- [[#1.6 Sincronización]] ✅
- [[#1.7 Comunicación]] ✅
- [[#1.8 Corrección en los programas concurrentes]] ✅

---

## 1.1 Programa vs. Proceso

### 1. Aplicación

A menudo, los términos **aplicación**, **ejecutable** y **proceso** se utilizan de manera indistinta, pero cada uno hace referencia a un concepto diferente dentro de la programación y los sistemas operativos.

En general, conocemos como **software** el conjunto de programas informáticos que se ejecutan sobre el hardware del equipo.

#### 1.1 Programa

> [!definition] Programa
> Conjunto de instrucciones que, diseñadas para ser ejecutadas en un ordenador, realizan una tarea específica o ayudan al usuario a realizarla.

Los programas se subdividen en dos grandes grupos:

| Grupo | Qué es | Ejemplos |
| --- | --- | --- |
| Programas para la gestión del hardware | Base sobre la que se ejecuta todo lo demás | Sistema operativo (Windows, GNU/Linux, macOS), controladores de dispositivos, firmware |
| Aplicaciones de usuario | Resuelven problemas específicos del usuario | Procesadores de texto (Word, Writer), navegadores (Chrome, Firefox), editores de imágenes (GIMP), reproductores (VLC) |

Las aplicaciones de usuario se ejecutan **sobre la base proporcionada por el sistema operativo**: el SO gestiona los recursos del hardware (memoria, procesador, E/S) y ofrece una interfaz para que las aplicaciones interactúen con el usuario y con el hardware de manera controlada y eficiente.

#### 1.2 Aplicación

> [!definition] Aplicación
> Programa informático diseñado para resolver de manera automática un problema específico del usuario.

Desde el punto de vista de los sistemas operativos, llamamos **programa** a la **representación en disco** de una aplicación, que contiene tanto el código como los datos que maneja.

> [!tip] Idea clave
> **Programa** = representación estática en disco (código + datos). **Aplicación** = concepto más amplio que define la *finalidad y el uso* del programa para resolver un problema del usuario.

> [!example]- Ejercicios
> 1. Define con tus propias palabras: programa, aplicación, software. Explica las diferencias y pon un ejemplo de cada uno.
> 2. Clasifica como *gestión del hardware* o *aplicación de usuario*: Microsoft Word · Controlador de tarjeta de red · Sistema operativo Android · Navegador Google Chrome · Firmware de una impresora · Videojuego "Pac-Man".

---

### 2. Ejecutable

> [!definition] Ejecutable
> Fichero que contiene el código binario o interpretado que puede ser directamente ejecutado por un ordenador, o por una máquina virtual en el caso de código interpretado.

Nuestro punto de partida como programadores es el **código fuente**. Para que la máquina lo ejecute hay que traducirlo con un **compilador** o un **intérprete**, dando como resultado un fichero ejecutable.

- **Windows**: un ejecutable se reconoce por la extensión `.exe`.
- **GNU/Linux / macOS**: son ficheros con el **permiso de ejecución** activado; a veces con extensión `.bin` o sin extensión.

#### 2.1 Clasificación según el tipo de código

| Tipo | Cómo funciona | Portabilidad |
| --- | --- | --- |
| **Binarios** | Instrucciones ejecutadas directamente por el procesador; se obtienen al compilar. Sólo funcionan en arquitecturas compatibles (requiere recompilar para cada plataforma) | Baja (no multiplataforma) |
| **Interpretados** | Código de operación que toma un intérprete (JVM para Java/bytecode, intérprete de Python…) y lo traduce a lenguaje máquina | Alta (multiplataforma) |

> [!tip] Balance
> Binarios → mayor **rendimiento**, menor portabilidad. Interpretados → sacrifican algo de rendimiento (necesitan intérprete) pero ganan en **portabilidad y flexibilidad**. La elección depende del proyecto.

#### 2.2 Scripts

Tipo especial de ejecutables interpretados: contienen instrucciones que el intérprete ejecuta **una detrás de otra** y **no se compilan**, así que podemos abrirlos y ver el código con un editor de texto plano (no pasa con binarios ni interpretados compilados). Los intérpretes de este tipo se llaman **motores o intérpretes de script**.

Ejemplos: JavaScript, PHP, Python, `.BAT` (MS-DOS), PowerShell (Windows), bash (GNU/Linux), AppleScript (macOS).

```bash
#!/bin/bash
echo "Hola mundo desde un script bash"
```

Este script (`myecho.sh`) se ejecuta con la orden `bash myecho.sh` en la línea de comandos de Linux o macOS.

#### 2.3 Librerías

Contienen código ejecutable **de utilidad para varios programas**, que invocan sus funciones. Altamente reutilizables: evitan reescribir el mismo código, fomentan la **modularidad** y facilitan el desarrollo y mantenimiento de aplicaciones complejas.

> [!example]- Ejercicios
> 1. Explica qué es un fichero ejecutable y la diferencia entre binario e interpretado. Cita lenguajes de cada tipo.
> 2. Ventajas y desventajas de ejecutables binarios e interpretados: rendimiento, portabilidad, facilidad de desarrollo y seguridad.

---

### 3. Proceso

> [!definition] Proceso
> Entidad dinámica que representa en el sistema operativo la ejecución de un programa.

Un fichero ejecutable por sí solo no realiza ninguna acción: es **al ejecutarlo** cuando surge el proceso. Para el SO, un programa no deja de ser un conjunto de ficheros en disco (al menos uno ejecutable); al ejecutarlo aparece el proceso, la **representación en el sistema operativo de un programa en ejecución**.

Un proceso no es sólo el código y los datos: también incluye **todos los recursos que el SO le asigna**:

| Componente | Qué es |
| --- | --- |
| Espacio de direcciones de memoria | Zona reservada para el código, datos y pila del proceso |
| Contador de programa | Indica la siguiente instrucción a ejecutar |
| Registros de la CPU | Valores intermedios y estado del procesador para el proceso |
| Descriptores de ficheros | Permisos para acceder a ficheros y otros recursos |
| Información de gestión del proceso | PID, prioridad, estado, etc. |

El conjunto de todos estos elementos en un momento dado se conoce como **contexto de proceso** o **imagen del proceso**. El SO gestiona el contexto de cada proceso para que se ejecuten de forma *aparentemente* simultánea, alternando rápidamente la ejecución entre ellos (en un monoprocesador).

Imagen del proceso:

![[proceso_memoria.png]]

> [!note] Dos relaciones importantes
> - **Un programa, varios procesos**: si ejecutamos el mismo programa dos veces, hay dos procesos distintos (contador, imagen de memoria y estado diferentes). Ejemplo: dos ventanas del mismo navegador.
> - **Un programa que lanza varios procesos**: el navegador puede crear procesos de interfaz, de red, de extensiones, por pestaña… Esta división mejora la **estabilidad** y la **capacidad de respuesta**.

> [!example]- Ejercicios
> 1. Diferencia entre programa y proceso usando la analogía del "libro de recetas" y el "chef cocinando".
> 2. Enumera y describe al menos cinco componentes del "contexto de proceso". ¿Por qué es importante que el SO los gestione?
> 3. Investiga cómo obtener el PID de un proceso en tu SO (línea de comandos o administrador de tareas).

---

### 4. Demonios y servicios

> [!definition] Demonio (daemon)
> Proceso que se ejecuta continuamente en segundo plano, en espera de peticiones o eventos, sin interactuar directamente con el usuario.

**Demonio** y **servicio** son términos sinónimos (Windows usa "servicio" para el mismo concepto): procesos en segundo plano que proveen funcionalidades esenciales al SO o a otras aplicaciones.

Características comunes:

- **Ejecución en segundo plano**: invisibles para el usuario directo.
- **Inicio automático** (frecuente): se arrancan con el sistema operativo.
- **Sin interfaz de usuario directa**: se gestionan con herramientas de administración u otras aplicaciones.
- **Larga duración**: funcionan de forma continua mientras el sistema está encendido.

Ejemplo del **servicio de impresión**: las aplicaciones envían trabajos a su cola sin preocuparse de los detalles de la impresora; el servicio va entregando los datos conforme la impresora los necesita (que no siempre tiene memoria para un trabajo completo), notifica al usuario al terminar y, si la cola se vacía, deja la impresora en *standby*.

| Tipo | Quién lo instala | Ejemplos |
| --- | --- | --- |
| Servicios del sistema operativo | El propio SO | Servicio de red, gestión de usuarios (autenticación/permisos), audio, gestión de energía |
| Servicios de aplicación | El usuario, configurables al arranque | Servidor web (Apache, Nginx), bases de datos (MySQL, PostgreSQL), correo, sincronización/copias en la nube |

> [!example]- Ejercicios
> 1. Define demonio/servicio y explica su importancia en un SO moderno.
> 2. Cita cinco demonios o servicios de tu sistema y su función.
> 3. Diferencias entre una aplicación de usuario "normal" y un servicio/demonio: implicaciones en interacción con el usuario y gestión de recursos.

---

### Esquema

- **Software** = programas sobre el hardware → gestión del hardware (SO, drivers, firmware) vs. aplicaciones de usuario.
- **Programa** = representación estática en disco · **Aplicación** = finalidad para el usuario · **Ejecutable** = fichero con código ejecutable · **Proceso** = entidad dinámica = programa en ejecución + recursos asignados.
- Ejecutables: **binarios** (directos, poco portables) vs. **interpretados** (intérprete/JVM, portables); **scripts** = interpretados no compilados, legibles en texto plano.
- **Contexto/imagen del proceso**: espacio de direcciones, contador de programa, registros, descriptores, PID/prioridad/estado.
- 1 programa → N procesos y 1 proceso puede requerir N procesos colaboradores (navegador por pestañas).
- **Demonio = servicio**: segundo plano, sin UI, larga duración, espera de peticiones.

### Relaciones

- Continúa en: [[01 - Programación concurrente#1.2 Computación concurrente]] (cómo conviven muchos procesos) y [[01 - Programación concurrente#1.3 Procesos en el sistema operativo]] (PCB, estados, planificación).
- [[01 - Programación concurrente#1.4 Técnicas de programación concurrente]] — el "para qué" de estudiar todo esto desde Java.

### Para repasar

- [ ] Diferenciar programa / aplicación / ejecutable / proceso sin mirar
- [ ] Componentes del contexto de proceso (mínimo 5)
- [ ] Binario vs. interpretado: rendimiento y portabilidad
- [ ] Demonio vs. servicio de aplicación, con ejemplos

## 1.2 Computación concurrente

### 1. Computación concurrente y multitarea

Con un sólo microprocesador, varias tareas nunca podrán ejecutarse *a la vez*. El extremo es la **ejecución secuencial**: una tarea hasta terminar y luego la siguiente (sistemas **monotarea**).

Ejecución secuencial de múltiples tareas en un único núcleo:

![[gantt_sequential.svg]]

En la práctica usamos el ordenador con música, navegador, editor de texto y descargas a la vez. Esa sensación de que "muchas cosas pasan a la vez" es la computación concurrente / multitarea (incluidos procesos del SO en segundo plano).

> [!definition] Computación concurrente
> Varios procesos se están ejecutando concurrentemente en el sistema operativo.

Múltiples procesos **parecen progresar al mismo tiempo** compartiendo los recursos, aunque no se ejecuten de forma simultánea en un instante dado (sistemas de un sólo procesador).

> [!tip] Definición precisa
> Dos procesos son **concurrentes** cuando la primera instrucción de uno se ejecuta después de la primera del otro y **antes de la última** de aquél: hay **solapamiento** en la ejecución de sus instrucciones.
> - CPU única → concurrencia por **multiplexación del tiempo** (ilusión de simultaneidad).
> - Multiprocesador / multinúcleo → la concurrencia **puede ser real**, con procesos ejecutándose verdaderamente en paralelo.

Los sistemas concurrentes aprovechan que los procesos pasan mucho tiempo en operaciones que no requieren procesador (esperar E/S, interacción con el usuario, datos de red…) para ejecutar otros. La ejecución **se multiplexa en el tiempo**.

> [!definition] Multitarea
> Percepción de computación concurrente desde el punto de vista del usuario, que permite realizar múltiples tareas de forma aparentemente simultánea.

Ventajas para el usuario:

| Ventaja | En qué consiste |
| --- | --- |
| Mayor productividad | Varias tareas a la vez: optimiza el tiempo y la eficiencia |
| Mejor respuesta del sistema | Una aplicación no bloquea todo el sistema en tareas largas |
| Aprovechamiento de recursos | CPU y memoria ocupadas mientras otras tareas esperan |
| Mayor comodidad y flexibilidad | Alternar entre tareas rápida y sencillamente |

Todos los SO actuales (Windows, macOS, Linux) son multitarea — base de la **programación multihilo**. Java proporciona potentes herramientas para la concurrencia y el multihilo.

Ejecución concurrente de múltiples tareas en un único núcleo:

![[gantt_concurrent.svg]]

> [!example]- Ejercicios
> 1. Define computación concurrente y multitarea, y la relación entre ambas.
> 2. ¿Cómo se logra la concurrencia con una sola CPU? ¿Simultaneidad verdadera o ilusión? Justifica.
> 3. Tres ventajas de la concurrencia/multitarea para el usuario.

---

### 2. Paralelismo y multiprogramación

> [!definition] Paralelismo
> Ejecución simultánea y **real** (en paralelo) de diferentes partes de un programa o de varios programas, requiriendo múltiples unidades de procesamiento (núcleos), dentro de un único procesador (multicore) o en varios procesadores físicos.

Hace falta **al menos dos núcleos**: cada uno ejecuta una instrucción a la vez. Ejemplos: Intel Core i7, AMD Ryzen, servidores multiprocesador.

> [!definition] Multiprogramación
> Técnica que simula la ejecución concurrente planificando **por turnos** la ejecución de varios procesos en un único núcleo, alternando rápidamente entre ellos.

En cada cambio de turno se produce el **cambio de contexto**:

> [!definition] Cambio de contexto
> Operaciones necesarias para suspender el proceso actual en el núcleo y restaurar el estado de otro proceso listo, permitiendo la alternancia rápida entre procesos.

Consiste en guardar la información del proceso saliente (contador de programa, imagen de memoria, estado de los registros…) y recuperar la del entrante.

Multiprogramación vs. Paralelismo:

![[multiprogramacion_vs_paralelismo.jpg]]

| Característica | Paralelismo | Multiprogramación |
| --- | --- | --- |
| Ejecución | Simultánea y real | Secuencial por turnos (simulación) |
| Hardware | Múltiples núcleos | Un único núcleo (o múltiples) |
| Mejora del tiempo | Puede reducir el tiempo global | No lo reduce (lo incrementa ligeramente) |
| Objetivo | Acelerar la ejecución | Simular concurrencia, mejorar experiencia de usuario |
| Ejemplos | Videojuego en CPU multinúcleo | Varias aplicaciones en un PC de un núcleo |

> [!warning] Sobrecarga
> El tiempo de los cambios de contexto **no** ejecuta instrucciones útiles: la multiprogramación no mejora el tiempo global de ejecución, lo incrementa ligeramente. A cambio consigue la percepción de ejecución simultánea y fluida.

#### 2.1 Núcleos, hilos lógicos y SMT

- Cada **núcleo** es una unidad de procesamiento independiente con su propia **ALU**, registros y caché L1/L2 → los multicore permiten paralelismo real (un hilo de ejecución por núcleo).
- **SMT** (Simultaneous Multithreading), comercialmente **Intel Hyper-Threading (HT)**: un núcleo físico se presenta al SO como dos (o más) **núcleos lógicos / hilos de hardware**. Comparte los recursos de ejecución (ALUs, cachés) con distintos conjuntos de registros: cuando un hilo espera datos de memoria, el núcleo cambia inmediatamente al otro hilo lógico.
- El SMT **no es paralelismo puro**, sino concurrencia muy eficiente: aumenta la utilización del núcleo y el rendimiento en cargas concurrentes.
- El planificador trata cada hilo lógico como un núcleo independiente.

> [!example]- Ejercicios
> 1. Define y diferencia paralelismo y multiprogramación. ¿En qué sistemas se aplica cada uno?
> 2. ¿Qué es el cambio de contexto? ¿Por qué es necesario? ¿Implicaciones en el rendimiento?
> 3. Programa de 10 s en monoprocesador: ¿puede tardar menos con 4 núcleos y paralelismo? ¿Y dos instancias por multiprogramación, tardará cada una 10 s? Justifica.

---

### 3. Mecanismos de comunicación y sincronización

Con varios procesos concurrentes (paralelismo real o multiprogramación), unos **colaboran** para un fin y otros **compiten** por los recursos; incluso los colaboradores compiten por el tiempo de procesador. Por eso hacen falta **mecanismos de comunicación y sincronización** entre procesos — fundamentales en programación concurrente y objeto de estudio del resto del curso. Java los ofrece para su programación multihilo.

---

### 4. Multiprocesamiento y procesamiento distribuido

Dentro de los sistemas que permiten paralelismo, hay dos arquitecturas. La diferencia clave: **cómo se gestiona la memoria** y la comunicación entre procesadores.

| | Multiprocesamiento (fuertemente acoplado) | Procesamiento distribuido (débilmente acoplado) |
| --- | --- | --- |
| Memoria | Principal **compartida** | Memoria **local** por procesador |

Ventajas del procesamiento paralelo: ejecución simultánea de tareas · disminuye el tiempo total · resuelve problemas complejos y de grandes dimensiones.
Inconvenientes: compiladores/entornos más difíciles de desarrollar · programas más difíciles de escribir · mayor consumo de energía · mayor complejidad de acceso a datos · complejidad de comunicación y sincronización de subtareas.

| Característica | Multiprocesamiento (SMP) | Procesamiento Distribuido |
| --- | --- | --- |
| Memoria | Compartida por todos los procesadores | Distribuida, memoria local por procesador |
| Comunicación | Memoria compartida (rápida y eficiente) | Mensajes por red (más lenta y compleja) |
| Acoplamiento | Fuertemente acoplados | Débilmente acoplados |
| Escalabilidad | Limitada por memoria compartida y bus | Mayor (más fácil añadir nodos) |
| Complejidad prog. | Menor en comunicación/sincronización | Mayor + tolerancia a fallos |
| Coste | Menor a pequeña escala | Mayor a pequeña escala, menor a gran escala |
| Ejemplos | PCs multinúcleo, servidores SMP | Clusters, supercomputadoras, Cloud |

Java: hilos y Fork/Join para multiprocesamiento; con extensiones (sockets, RMI, Spark, Hadoop) también para distribuido.

#### 4.1 Multiprocesamiento

> [!definition] Multiprocesamiento
> Arquitectura de sistemas paralelos en la que múltiples núcleos comparten una **memoria principal común**, permitiendo el acceso directo a los mismos datos por todos los procesadores.

Los procesos en distintos núcleos se comunican de forma rápida y eficiente a través de la memoria común. Todos acceden a memoria principal y E/S por un bus o red de interconexión de alta velocidad. La memoria compartida facilita comunicación y sincronización, pero puede ser **cuello de botella**; la **coherencia de caché** es un aspecto clave.

![[multiprocesamiento.png]]

| Tipo | Cómo funciona | Dónde se usa |
| --- | --- | --- |
| **SMP** (simétrico) | Todos los procesadores funcionan igual, cualquiera hace cualquier tarea | La mayoría de PCs y servidores multinúcleo: Windows, Linux, macOS |
| **AMP** (asimétrico, master-slave) | Un procesador **maestro** controla a los **esclavos** y reparte tareas | Sistemas embebidos y de tiempo real; históricos: coprocesadores matemáticos, control industrial |

#### 4.2 Procesamiento distribuido

> [!definition] Procesamiento distribuido
> Arquitectura en la que múltiples procesadores **no comparten memoria principal**: cada uno tiene su memoria local y se comunican a través de una red de interconexión.

> [!quote] Tanenbaum
> Un sistema distribuido es una colección de computadores independientes que aparecen ante los usuarios como un único sistema coherente.

Cada procesador tiene su memoria local y su propio sistema de E/S, funcionando de forma más independiente que en SMP. La comunicación es por **intercambio de mensajes** a través de la red.

Tipos según proximidad e interconexión:

| Tipo | Características | Ejemplos |
| --- | --- | --- |
| **Supercomputación** | Procesadores físicamente cercanos, red a medida de muy alta velocidad, estructura regular (malla, hipercubo). Simulaciones científicas, modelado climático, física de partículas | Frontier (Oak Ridge), MareNostrum (BSC) |
| **Clusters** | Punto intermedio rendimiento/coste: ordenadores convencionales (servidores o PCs) en LAN (Ethernet, InfiniBand), estructura relativamente regular. Alto rendimiento, web y apps empresariales escalables | Clusters de servidores web, computación científica en universidades |
| **Sistemas distribuidos** (Grid/Cloud) | Procesadores geográficamente dispersos e independientes por WAN/Internet. Heterogeneidad, autonomía entre sistemas | AWS, Google Cloud, Azure, redes P2P, computación grid |

Características principales:

- **Concurrencia**: ejecución de programas concurrentes.
- **Inexistencia de un reloj global**: la sincronización se hace con el paso de mensajes.
- **Fallos independientes**: cada componente puede fallar sin perjudicar a los demás.

![[distribuida.jpg]]

La comunicación usa protocolos estándar (TCP/IP, UDP). Programa más complejo que en SMP por: latencia de red, heterogeneidad de nodos, tolerancia a fallos y consistencia de datos distribuidos.

Ventajas: se comparten recursos y datos · crecimiento bajo demanda (**escalado**) · más flexibilidad para distribuir carga · alta disponibilidad · soporte de aplicaciones distribuidas · filosofía abierta y heterogénea.
Inconvenientes: aumenta la complejidad · software especializado nuevo · problemas de comunicaciones (pérdidas, saturaciones) · problemas de seguridad, ataques DDoS.

> [!example]- Ejercicios
> 1. Define y diferencia multiprocesamiento y procesamiento distribuido. ¿Característica distintiva de cada uno?
> 2. Compara SMP y AMP: ¿en qué aplicaciones es más adecuada cada arquitectura?
> 3. Describe supercomputación, clusters y sistemas distribuidos (Grid/Cloud) con un ejemplo de cada uno.
> 4. Investiga la arquitectura de un superordenador actual (Frontier, MareNostrum): procesamiento, interconexión y aplicaciones.

---

### Esquema

- **Concurrencia** = procesos que progresan con solapamiento (ilusión con 1 CPU por multiplexación temporal; real con multinúcleo). **Multitarea** = la concurrencia vista por el usuario.
- **Paralelismo** = simultaneidad real (≥2 núcleos) · **Multiprogramación** = turnos + cambio de contexto en 1 núcleo → no acelera, simula.
- **SMT/Hyper-Threading**: 1 núcleo físico = varios lógicos; concurrencia eficiente, no paralelismo puro.
- Colaboración/competencia ⇒ hace falta **comunicación + sincronización**.
- Paralelismo en dos familias: **multiprocesamiento** (memoria compartida, SMP/AMP) y **procesamiento distribuido** (memoria local + mensajes; supercomputación → clusters → Grid/Cloud).

### Relaciones

- Antes: [[01 - Programación concurrente#1.1 Programa vs. Proceso]] (qué es un proceso y su contexto).
- Después: [[01 - Programación concurrente#1.3 Procesos en el sistema operativo]] (PCB, estados, planificador — quién hace la multiprogramación) y [[01 - Programación concurrente#1.4 Técnicas de programación concurrente]] (concurrente vs. paralela vs. distribuida desde el punto de vista del programador).

### Para repasar

- [ ] Concurrencia vs. paralelismo vs. simultaneidad — ejemplo con un solo núcleo
- [ ] Cambio de contexto: qué se guarda y qué se recupera
- [ ] Por qué la multiprogramación incrementa ligeramente el tiempo total
- [ ] SMP vs. AMP; memoria compartida vs. distribuida
- [ ] Supercomputación / cluster / cloud: proximidad, red y ejemplos

## 1.3 Procesos en el sistema operativo

### 1. Gestión de procesos en multiprogramación

La gestión de procesos es una de las funciones más importantes y complejas del SO: en multiprogramación, el SO actúa como **director de orquesta** — crea, administra, ejecuta y finaliza procesos de manera eficiente y justa.

> [!note] Proceso vs. hilo
> Un **proceso** es una instancia de un programa en ejecución (código, datos, espacio de direcciones y recursos asignados por el SO). Un **hilo** es la **unidad mínima de ejecución dentro de un proceso**: todo proceso tiene al menos un hilo y puede tener varios (multihilo).

El SO mantiene una **tabla de procesos** (tabla de descriptores de proceso) con información detallada de cada proceso activo.

#### 1.1 El cargador de procesos

Al lanzar un ejecutable, el **cargador de procesos** del SO crea el proceso:

1. Crea y configura un **espacio de direcciones de memoria virtual** en RAM: asocia (mapea) el código del ejecutable de disco y reserva espacio para datos, pila de llamadas y otros segmentos.
2. Es **virtual**: el proceso percibe una zona de memoria contigua y exclusiva, aunque físicamente esté fragmentada y no corresponda directamente a la RAM física.
3. Crea el **PCB** (ver 1.2) y sitúa el proceso en la **cola de listos**.

Proceso en memoria — los segmentos:

| Segmento | Contenido |
| --- | --- |
| **Código (Texto)** | Instrucciones del programa |
| **Datos** | Variables globales, datos estáticos |
| **Pila (Stack)** | Pila de llamadas a funciones, variables locales |
| **Heap (Montón)** | Memoria dinámica asignada en tiempo de ejecución |

![[proceso_memoria.png]]

#### 1.2 El PCB (Process Control Block)

> [!definition] PCB
> Bloque de Control de Proceso: estructura de datos con la información única de cada proceso — el "DNI del proceso" para el SO. Permite controlarlo a lo largo de su ciclo de vida y la usa el planificador para decidir qué proceso ejecutar.

Contenido:

| Campo | Qué guarda |
| --- | --- |
| **PID** | Identificador entero único del proceso |
| **Estado actual** | En ejecución, listo, bloqueado/en espera, suspendido, finalizando |
| **Espacio de direcciones** | Punteros al inicio y tamaño de la zona de memoria virtual reservada |
| **Información de planificación** | Prioridad, quantum asignado, estadísticas de uso de CPU |
| **Información para el cambio de contexto** | Contador del programa (PC), estado de los registros de la CPU, puntero de pila (Stack Pointer) |
| **Gestión de memoria** | Tablas de páginas u otra información de memoria virtual |
| **Recursos utilizados** | Ficheros abiertos, conexiones de red, dispositivos E/S asignados |

> [!note] La ejecución siempre es desde RAM
> Para ejecutar, código y datos (o la parte activa) deben estar cargados en la memoria RAM física. El SO mueve datos entre RAM y disco con técnicas de memoria virtual, pero las instrucciones siempre se ejecutan desde RAM.

> [!warning] Protección de memoria
> El proceso está **confinado a su espacio de direcciones**: si intenta acceder fuera, el SO detecta la violación y genera una excepción — *segmentation fault* (Unix/Linux) o *error de protección general* (Windows, los antiguos "pantallazos azules"). Este mecanismo evita que un proceso erróneo o malicioso corrompa la memoria de otros procesos o del propio SO.

#### 1.3 Ciclo de reparto de la CPU

- Los procesos nuevos cargados entran en la **cola de procesos listos** (*ready queue*), esperando turno.
- Al llegar su turno, el SO concede el núcleo a un hilo del proceso durante un tiempo limitado y equitativo: **quantum** o *time slice*.
- Al expirar el quantum o bloquearse el proceso (p. ej. por E/S), el planificador elige el siguiente de la cola de listos, y el ciclo se repite — así se logra la multiprogramación.
- Un proceso puede perder el procesador **antes** de agotar el quantum si debe esperar una entrada del usuario, una lectura/escritura en disco o un dato de otro proceso; cuando termina su espera vuelve a la cola de preparados.

> [!example]- Ejercicios
> 1. Función del cargador de procesos: ¿qué tareas realiza al crear un proceso?
> 2. ¿Qué es el PCB? Enumera y explica al menos cinco elementos y por qué son necesarios.
> 3. ¿Qué es el espacio de direcciones de memoria virtual? ¿Por qué "virtual"? Ventajas en gestión y protección.
> 4. Investiga cómo ver la tabla de procesos en tu SO (Administrador de tareas, `ps`, `top`): qué datos obtienes (PID, estado, CPU, memoria…).

---

### 2. Estados de un proceso

A lo largo de su vida un proceso pasa por distintos estados. El diagrama es una visión **general y simplificada**: la nomenclatura y el número exacto varían según el SO, pero el modelo conceptual básico es similar.

![[estados_proceso.png]]

#### 2.1 Los estados

| Estado | Significado |
| --- | --- |
| **Nuevo** (*new*) | El proceso está siendo creado: el SO configura memoria, espacio de direcciones y PCB. Aún no se ha ejecutado |
| **Listo** (*ready*) | Preparado para ejecutarse, esperando que el planificador le asigne un núcleo. Todos los recursos asignados **excepto la CPU**. Está en la cola de listos |
| **En ejecución** (*running*) | Ejecutándose activamente en la CPU. Monoprocesador: sólo uno a la vez. Multiprocesador: varios, uno por núcleo |
| **Bloqueado** (*blocked*) | No puede continuar hasta que termine una operación de E/S u otro evento externo. Incluye el estado *esperando* (*waiting*): bloqueado por un recurso compartido (semáforo, mutex, monitor). Sigue cargado en RAM |
| **Suspendido** (*suspended*) | Movido temporalmente de RAM a disco mediante **swapping**, para liberar memoria. No puede competir por la CPU ni hacer E/S. Puede ser *suspendido bloqueado* (venía de bloqueado) o *suspendido listo* (venía de listo, menos frecuente) |
| **Terminado** (*terminated*) | Ha finalizado (con éxito o por error). Deja de ejecutarse y el SO libera sus recursos **poco a poco**: la información de salida (código de retorno) sigue en el PCB hasta que el **proceso padre** la recoge. Mientras ocupa entrada en la tabla de procesos se llama **zombie** / proceso zombi |

> [!tip] Por qué existe "bloqueado"
> Las operaciones de E/S son mucho más lentas que la CPU: mientras un proceso espera, se le retira el procesador y se asigna a otros, optimizando su uso.

> [!note] Zombis (Unix/Linux/macOS)
> Proceso que ya terminó pero mantiene su entrada en la tabla de procesos hasta que su padre "recolecta" su estado/código de retorno.

#### 2.2 Las transiciones

| Transición | De → A | Qué la provoca |
| --- | --- | --- |
| **Asignación** (*dispatching*) | listo → en ejecución | El planificador asigna un núcleo a un proceso listo (según el algoritmo: prioridad, tiempo de espera…) |
| **Apropiación / interrupción** (*preemption*) | en ejecución → listo | Agota el quantum o llega un proceso de mayor prioridad: el SO interrumpe, guarda el contexto y devuelve el proceso a la cola de listos |
| **Terminación** (*termination*) | en ejecución → terminado | El proceso acaba de forma normal o por error y libera sus recursos |
| **Espera** (*event wait*) | en ejecución → bloqueado | Necesita una E/S o esperar un evento (liberación de recurso, señal…) y cede la CPU **voluntariamente** |
| **Espera completada** (*event completion*) | bloqueado → listo | El dispositivo/recurso notifica al SO que el evento ocurrió; el proceso vuelve a la cola de listos |
| **Suspensión** (*suspension*) | RAM → disco | El SO necesita liberar RAM. Habitual desde *bloqueado* (bloqueado suspendido: no usa CPU y espera un evento, es buen candidato); menos habitual desde *listo* (suspensión "voluntaria" del SO, último recurso por escasez de memoria) |
| **Reactivación** (*resume*) | disco → RAM | Se ha liberado memoria, el proceso tiene mayor prioridad, o el evento que lo bloqueaba se completó. Pasa a *Listo*; si estaba suspendido bloqueado, no se reactiva hasta que el evento se complete |

> [!example]- Ejercicios
> 1. Dibuja el diagrama de estados y explica cada estado y transición con tus palabras.
> 2. Diferencia "Listo" vs. "En ejecución", y "Listo" vs. "Bloqueado".
> 3. ¿Por qué hace falta el estado "Suspendido"? Diferencia entre suspendido bloqueado y suspendido listo — ¿cuál es más habitual y por qué?
> 4. ¿Qué evento o acción provoca cada transición (asignación, apropiación, espera, espera completada, suspensión, reactivación)?
> 5. Proceso muy calculador vs. proceso muy de E/S: ¿en qué estados pasa más tiempo cada uno? Compara sus ciclos de vida.

---

### 3. Planificación de procesos

El **kernel** (núcleo) del SO se encarga de la funcionalidad básica: es el responsable de la gestión de los recursos, se accede a él mediante **llamadas al sistema**, es la parte más pequeña del sistema comparada con la interfaz. El resto del SO son los **programas del sistema**.

Todos los programas se ejecutan como conjunto de procesos: el SO decide **pausar** la ejecución (p. ej. por llevar mucho tiempo en la CPU) y **cuál es el siguiente** proceso. Almacena una tabla con los procesos cargados — una entrada por proceso que apunta a su PCB:

![[process_control_blocks.gif]]

> [!definition] Scheduler (planificador)
> Componente del SO que decide en cada instante qué proceso de la cola de "listos" debe asignarse a la CPU para su ejecución, y durante cuánto tiempo (quantum).

Para planificar, el SO organiza los procesos en **colas** y los va pasando de una a otra según su estado:

- **Cola de procesos**: todos los procesos del sistema.
- **Cola de preparados**: todos los listos esperando ejecutarse.
- **Varias colas de dispositivos**: procesos esperando alguna operación de E/S.

![[process_queues.gif]]

| Tipo de planificación | Función | Frecuencia |
| --- | --- | --- |
| **Corto plazo** | Selecciona procesos de la cola de preparados para pasarlos a ejecución. Opciones: *sin desalojo* (sólo sale si termina o se bloquea), *apropiativa* (sale si termina, se bloquea o llega uno de mayor prioridad), *tiempo compartido* (desalojo cada quantum, todos con la misma prioridad) | Muy frecuente (milisegundos) → algoritmo muy sencillo |
| **Largo plazo** | Selecciona qué procesos nuevos pasan a la cola de preparados; controla el **grado de multiprogramación** | Menos frecuente |

#### 3.1 Algoritmos de planificación

La estrategia del planificador es el **algoritmo de planificación**. No existe un algoritmo "perfecto": elegir implica **compromiso** (*trade-off*) porque algunos objetivos son conflictivos.

Objetivos que se busca conciliar:

| Objetivo | Qué busca |
| --- | --- |
| **Eficacia / utilización de la CPU** | Mantener la CPU ocupada ≈100%, sin *idle time* |
| **Equidad / justicia** | Todos los procesos con oportunidad justa; evitar la inanición (*starvation*) |
| **Tiempo de respuesta** | Minimizar el tiempo desde la acción del usuario hasta la primera respuesta (clave en sistemas interactivos) |
| **Tiempo de finalización** | Minimizar el tiempo total del proceso desde que inicia hasta terminar (relevante en *batch*) |
| **Rendimiento / throughput** | Maximizar tareas completadas por unidad de tiempo |

Algoritmos comunes:

| Algoritmo | Funcionamiento | Puntos fuertes / débiles |
| --- | --- | --- |
| **FIFO / FCFS** | El primero que llega a la cola de listos es el primero en ejecutarse | Sencillo, pero procesos cortos esperan mucho si llega uno largo |
| **Round Robin (RR)** | Asigna un **quantum** a cada proceso de forma rotatoria; si no termina, se expulsa y pasa al siguiente (circular) | Mejora el tiempo de respuesta interactivo; quantum muy pequeño → mucha sobrecarga de cambios de contexto |
| **SJF** (Shortest Job First) | Ejecuta el de tiempo estimado **más corto** primero | Minimiza el tiempo de finalización medio; requiere conocer/estimar el tiempo — no siempre posible |
| **Por prioridades** | Siempre el proceso listo de mayor prioridad | Prefiere procesos críticos; puede causar *starvation* de baja prioridad |
| **Multinivel** | Combina algoritmos para distintos tipos de procesos o colas de prioridad; en Windows y macOS los procesos nuevos entran con máxima prioridad y **se degradan de cola** conforme se ejecutan | Más flexibilidad; favorece procesos cortos e interactivos |

#### 3.2 El dispatcher

> [!definition] Dispatcher
> Módulo del planificador que realiza el **cambio de contexto** (conmutación de procesos): retira la CPU al proceso en ejecución y se la asigna al elegido por el planificador.

- El **scheduler decide** y el **dispatcher ejecuta** la decisión.
- Cuando un proceso pierde el procesador, su estado de ejecución debe **preservarse** (en el PCB) para continuar exactamente en el "punto" y con el "estado" en que estaba.
- La **latencia del cambio de contexto** (*dispatch latency*) es el tiempo que dura la operación: durante él la CPU no ejecuta instrucciones útiles. Debe ser lo más rápido posible; una latencia excesiva degrada el rendimiento global (quanta pequeños o alta frecuencia de cambios).

> [!tip] Procesos críticos
> Los procesos del SO (gestión de memoria, el propio planificador, controladores de dispositivos, servicios de red y de usuarios) tienen **prioridad más alta** que los de usuario, para que el sistema no se vuelva inestable.

> [!example]- Ejercicios
> 1. ¿Qué es el planificador y cuál es su función principal?
> 2. Cinco objetivos de un algoritmo de planificación — ¿por qué algunos son conflictivos entre sí?
> 3. ¿Qué es el dispatcher? ¿Cuál es su función y por qué debe ser eficiente? ¿Qué es la latencia del cambio de contexto?
> 4. Investiga qué algoritmo usa tu SO habitual para procesos de propósito general. ¿Es justo? ¿Prioriza tiempo de respuesta o rendimiento?
> 5. Compara FIFO/FCFS y Round Robin: principio, ventajas/inconvenientes (equidad, respuesta, finalización, rendimiento) y sistemas donde encaja cada uno.

---

### 4. Herramientas de gestión de procesos

Todo SO con interfaz gráfica tiene una aplicación de monitorización y gestión de procesos: **Administrador de tareas** (Windows), **Monitor del sistema** / `gnome-system-monitor` (Linux), **Monitor de Actividad** (macOS). Funcionalidades comunes:

- **Listado detallado de procesos activos**: nombre, PID, usuario propietario, ruta del ejecutable, en tiempo real.
- **Finalizar procesos** (forzar cierre / "matar"): útil con aplicaciones que no responden, con precaución (puede provocar pérdida de datos o inestabilidad).
- **Información de uso de recursos** por proceso y global: CPU (%), RAM y memoria virtual (intercambio en disco), red (ancho de banda, conexiones), disco (lectura/escritura) — para detectar procesos que consumen de más y diagnosticar rendimiento.
- **Modificar la prioridad** de ejecución de un proceso (suele requerir permisos de administrador).

GUI vs. CLI:

| Característica | Herramientas GUI | Herramientas CLI |
| --- | --- | --- |
| Interfaz | Visual, intuitiva, ratón y menús | Textual, comandos y sintaxis |
| Curva de aprendizaje | Baja | Más alta |
| Funcionalidad | Básica/intermedia, suficiente para lo común | Mayor potencia y flexibilidad, tareas avanzadas |
| Automatización | Limitada | Ideal (shell scripts, batch) |
| Acceso remoto | Requiere escritorio remoto | Ideal (SSH o terminal) |
| Consumo de recursos | Mayor (interfaz gráfica) | Menor, muy eficiente |
| Mejor para | Principiantes, monitorización general, tareas puntuales | Administradores, usuarios avanzados, automatización, remoto |

#### 4.1 Comandos en Windows

| Comando | Uso |
| --- | --- |
| `tasklist` | Lista los procesos del sistema: ejecutable, PID, sesión, nº de sesión, memoria (KB). Filtros y formatos (tabla, lista, CSV) → `tasklist /?` |
| `taskkill` | Finaliza procesos: `taskkill /PID <pid>` o por imagen `taskkill /IM <nombre>`; `/F` fuerza el cierre (con precaución) → `taskkill /?` |

#### 4.2 Comandos en Linux

| Comando | Uso |
| --- | --- |
| `ps` | Lista procesos; sin opciones, los del usuario en la sesión actual. `ps aux` = todos los del sistema (**a** todos los usuarios, **u** info del usuario propietario, **x** sin terminal de control — demonios) → `man ps` |
| `pstree` | Árbol jerárquico de procesos con relaciones padre/hijo. `pstree -AGu`: líneas guía + usuario propietario → `man pstree` |
| `kill` | Envía **señales** a un proceso por PID. `kill -9 <PID>` = SIGKILL, terminación incondicional (sin limpieza: riesgo de pérdida/corrupción de datos). `kill <PID>` = SIGTERM (15), terminación controlada y liberación adecuada de recursos → `man kill` |
| `killall` | Mata procesos **por nombre de ejecutable**: `killall <app>` — termina **todas** las instancias con ese nombre → `man killall` |
| `nice` | Ejecuta un programa con prioridad modificada: `nice -n <nivel> <comando>`. 0 = normal; positivos hasta **19** = menor prioridad; negativos hasta **-20** = mayor prioridad (requiere administrador). Sólo afecta a procesos **nuevos**; para cambiar la prioridad de uno en ejecución, `renice` → `man nice`, `man renice` |

> [!example]- Ejercicios
> 1. Funcionalidades de las herramientas GUI de procesos y en qué situaciones son más útiles.
> 2. Ejecuta `tasklist` (Windows) o `ps aux` (Linux/macOS): explica la salida, identifica PID, usuario, CPU y memoria; filtra por usuario o por % de CPU.
> 3. Finaliza un proceso con `taskkill <PID>` o `kill -9 <PID>` — ¡usando un proceso de prueba tuyo, nunca del SO! ¿Qué ocurre? ¿Se cierra inmediatamente?
> 4. Ejecuta dos instancias del mismo programa, una normal y otra con `nice -n 10`. ¿Notas diferencia de comportamiento/rendimiento?
> 5. Investiga al menos dos herramientas adicionales de tu SO (GUI o CLI) no mencionadas aquí y describe su funcionalidad.

---

### Esquema

- **Cargador de procesos**: crea el espacio de direcciones virtual (código, datos, pila, heap) + PCB, y deja el proceso en cola de listos.
- **PCB** = DNI del proceso: PID, estado, direcciones, prioridad/quantum, contexto (PC, registros, SP), memoria, recursos.
- **Confinamiento** a su espacio de direcciones → segmentación fault / protección general.
- Estados: **nuevo → listo → en ejecución → terminado**, con **bloqueado** (espera E/S o recurso) y **suspendido** (swapping a disco, listo o bloqueado); *zombie* = terminado esperando que el padre recoja su estado.
- Transiciones: asignación, apropiación, terminación, espera, espera completada, suspensión, reactivación.
- **Scheduler** (corto/largo plazo) decide + **dispatcher** ejecuta el cambio de contexto; *dispatch latency*.
- Algoritmos: FIFO, Round Robin (quantum), SJF, prioridades, multinivel — siempre con compromiso entre eficacia, equidad, respuesta, finalización y throughput.
- Herramientas: GUI (Administrador de tareas, Monitor del sistema, Monitor de Actividad) vs. CLI (`tasklist`/`taskkill`, `ps`/`pstree`/`kill`/`killall`/`nice`).

### Relaciones

- El "cambio de contexto" de [[01 - Programación concurrente#1.2 Computación concurrente]] es lo que aquí realiza el dispatcher.
- El **espacio de direcciones virtual** se apoya en los conceptos de [[01 - Programación concurrente#1.1 Programa vs. Proceso]] (contexto/imagen del proceso).
- Las **señales** (`kill`) son un mecanismo de comunicación entre procesos → se amplía en [[01 - Programación concurrente#1.4 Técnicas de programación concurrente]].
- El "grado de multiprogramación" (largo plazo) conecta con la multiprogramación por turnos de [[01 - Programación concurrente#1.2 Computación concurrente]].

### Para repasar

- [ ] Los 4 segmentos del espacio de direcciones de un proceso
- [ ] Campos del PCB, mínimo cinco, y para qué sirve cada uno
- [ ] Diagrama de estados y las 7 transiciones con su causa
- [ ] Diferencia scheduler (decide) vs. dispatcher (materializa)
- [ ] Cada algoritmo de planificación: cuándo brilla y cuándo falla
- [ ] `ps aux`, `pstree -AGu`, `kill` vs. `kill -9` vs. `killall`, `nice`/`renice`
- [ ] `tasklist`, `taskkill /PID` / `/IM` / `/F`

## 1.4 Técnicas de programación concurrente

### 1. Técnicas de programación relacionadas con la computación concurrente

La **programación concurrente** es la disciplina que diseña y construye programas capaces de ejecutar múltiples tareas de forma *aparentemente* simultánea. Su clave: **subdividir un programa en procesos (o hilos)** que se ejecutan en paralelo o entrelazados, aprovechando los recursos lo mejor posible. Trabajar con procesos concurrentes añade complejidad: hay que abordar los problemas inherentes a la ejecución concurrente, principalmente la **comunicación** y la **sincronización** entre procesos que interactúan y comparten recursos.

> [!note] Programación paralela
> Subconjunto de la concurrente centrada en explotar al máximo sistemas con **multiprocesamiento (SMP)**: múltiples núcleos que comparten memoria principal. Objetivo: **acelerar la ejecución** dividiendo el trabajo en subtareas que se ejecutan **verdaderamente en paralelo**, reduciendo significativamente el tiempo total.

> [!note] Programación distribuida
> Programas diseñados para **sistemas de procesamiento distribuido**: múltiples nodos (ordenadores/servidores) **sin memoria compartida**, interconectados por red. La comunicación y coordinación se hace mediante **intercambio de mensajes**, lo que añade desafíos extra respecto a la paralela en memoria compartida.

| Característica | Concurrente (general) | Paralela (SMP) | Distribuida |
| --- | --- | --- | --- |
| Tipo de sistema | Monoprocesador o multiprocesador | Sistemas con Multiprocesamiento (SMP) | Procesamiento Distribuido |
| Memoria | Según el sistema (compartida o distribuida) | Compartida | Distribuida (local a cada nodo) |
| Comunicación | Según el sistema (memoria o mensajes) | Memoria compartida (eficiente) | Mensajes por red (más compleja) |
| Objetivo principal | Gestionar la concurrencia, reparto de tiempo | Acelerar con paralelismo real | Ejecutar apps en sistemas distribuidos |
| Complejidad | Inherente a la concurrencia (sincronización) | Menor en comunicación (memoria comp.) | Mayor (red, heterogeneidad, fallos) |
| Ejemplos | Servidor web multitarea, app GUI | Simulación científica paralela, procesamiento de imágenes | Cloud, aplicaciones P2P |

> [!warning] Alcance del curso
> Estudiaremos la programación **concurrente**, y de manera muy somera la **paralela**. No trataremos nada de programación distribuida. El lenguaje usado para ilustrar los conceptos será **Java**: creación y gestión de procesos concurrentes (hilos), sincronización de su ejecución y aprovechamiento del paralelismo en sistemas multinúcleo.

> [!example]- Ejercicios
> 1. Define y diferencia programación concurrente, paralela y distribuida — característica distintiva de cada una.
> 2. ¿En qué sistemas de computación se aplica principalmente la paralela? ¿Y la distribuida? Justifica.
> 3. Objetivo principal de cada una y en qué se diferencia del de la concurrente en general.
> 4. Pon un ejemplo de aplicación para cada tipo y explica por qué usa ese tipo de programación y qué ventajas aporta.
> 5. Investiga lenguajes/frameworks específicos: paralela (OpenMP, MPI) y distribuida (Apache Spark, Hadoop, gRPC) — características y aplicaciones.

---

### 2. Interacción entre procesos concurrentes

En un sistema con multiprogramación, los procesos que comparten recursos e interaccionan entre sí (directa o indirectamente) pueden hacerlo de tres formas básicas:

| Tipo | Definición | ¿Qué necesita? | Ejemplos |
| --- | --- | --- | --- |
| **Independientes** | No comparten ningún recurso entre sí aparte de la CPU; cada uno ejecuta aislado. Sólo "interfieren" compitiendo por CPU/memoria/E/S (lo gestiona el planificador) | Ningún mecanismo especial | Varias instancias de un editor, un navegador y un reproductor de música a la vez |
| **Cooperantes** | Trabajan juntos hacia una tarea común: un proceso genera información/datos o presta un servicio que otro necesita | **Comunicación** (intercambiar información y coordinar acciones) | Productor-consumor con buffer compartido; servidor web + procesos trabajadores; tuberías (*pipes*) Unix donde la salida de uno es la entrada del siguiente |
| **Competidores** | Compiten por recursos compartidos que exigen **acceso exclusivo** (mutuamente excluyente): hardware (impresora, fichero en disco, base de datos) o software (variable global, estructura de datos común) | **Sincronización** (exclusión mutua: sólo un proceso a la vez en la sección crítica) | Varios procesos escribiendo en el mismo log/BD; variable global de contador que debe actualizarse de forma atómica; procesos que comparten impresora |

> [!warning] Riesgos de no sincronizar
> Si varios procesos acceden a un recurso compartido concurrentemente sin coordinación adecuada surgen: **inconsistencia de datos**, **condiciones de carrera** (*race conditions*) y **accesos corruptos**. En procesos competidores la sincronización es crucial para la integridad de los datos; en los cooperantes, la comunicación es esencial para el objetivo común.

> [!tip] Regla general
> - Independientes → no requieren mecanismos especiales.
> - Cooperantes → **imprescindible comunicación**.
> - Competidores → **imprescindible sincronización**.
>
> La elección de los mecanismos concretos depende del tipo de interacción, del sistema (memoria compartida o distribuida) y del lenguaje. En los próximos apartados del tema se estudian las técnicas de sincronización y comunicación en Java.

> [!example]- Ejercicios
> 1. Define y diferencia los tres tipos de interacción (independientes, cooperantes, competidores) con un ejemplo de cada.
> 2. ¿En qué tipo es necesaria la **comunicación**? ¿Y la **sincronización**? Explica por qué y qué problemas surgen sin ella.
> 3. Clasifica cada escenario: SO con varios programas de usuario · servidor de BD con peticiones concurrentes sobre los mismos datos · programa que divide una imagen en regiones procesadas en paralelo · control de tráfico aéreo con sensores y radares coordinados.
> 4. Busca una aplicación real que use los tres tipos a la vez y describe cómo se manifiesta cada interacción.

---

### Esquema

- Concurrente = disciplina general (tareas aparentemente simultáneas) ⊃ **paralela** (SMP, acelerar de verdad) y **distribuida** (nodos + mensajes) — el curso: concurrente + algo de paralela, en **Java**.
- Problemas inherentes a la concurrencia: **comunicación** y **sincronización**.
- Interacción entre procesos: **independientes** (sólo compiten por la CPU, sin mecanismos), **cooperantes** (necesitan comunicación), **competidores** (necesitan sincronización / exclusión mutua).
- Sin sincronización: condiciones de carrera, inconsistencia de datos, accesos corruptos.

### Relaciones

- Los tres tipos de interacción explican por qué [[01 - Programación concurrente#1.2 Computación concurrente]] habla de "mecanismos de comunicación y sincronización".
- La terminología SMP / memoria compartida vs. distribuida viene de [[01 - Programación concurrente#1.2 Computación concurrente]]; la gestión de la CPU por el planificador, de [[01 - Programación concurrente#1.3 Procesos en el sistema operativo]].
- Es la presentación del resto del curso en [[DAM/Programacion_de_Servicios_y_Procesos/Indice]]: hilos, cerrojos, barreras, atómicos, executors…

### Para repasar

- [ ] Diferencia concurrente / paralela / distribuida en una frase cada una
- [ ] Los 3 tipos de interacción con un ejemplo propio de cada
- [ ] Qué problema detectas en cada caso: ¿falta de comunicación o falta de sincronización?
- [ ] Qué lenguaje se usará en el curso y qué NO se tratará (distribuida)

## 1.5 Orden de ejecución

### 1. Orden total vs. orden parcial

> [!definition] Orden parcial
> Conocemos el orden de ejecución **dentro de cada proceso** pero no el orden en el que se **intercala** la ejecución de los mismos.

Para entender la complejidad de la programación concurrente es fundamental comprender la diferencia en el orden de ejecución de las instrucciones entre programas secuenciales y concurrentes.

En un programa **secuencial**, el orden de ejecución está totalmente determinado y es predecible: lo establece el código y los datos que maneja. Ejecutando varias veces el mismo programa con las mismas entradas, las instrucciones siempre se ejecutan en la misma secuencia, siguiendo un camino único por el código. A este comportamiento determinista se le llama **orden total** — una línea recta donde las instrucciones van una tras otra.

En un programa **concurrente**, el orden exacto en que se intercalarán los procesos o hilos NO puede establecerse ni predecirse de antemano. Depende de factores externos al código: el planificador del SO, la carga del sistema, las interrupciones de hardware y otros eventos asíncronos. Dentro de cada hilo individual sí se mantiene el orden secuencial de sus instrucciones; el problema es la **intercalación** entre hilos. En lugar de una línea recta, son múltiples caminos que se entrelazan, y el orden preciso del entrelazado es variable e impredecible.

| | Secuencial | Concurrente |
| --- | --- | --- |
| Orden entre instrucciones propias | Total, predeterminado | Total **dentro de cada hilo** |
| Orden entre hilos | — (hay un solo flujo) | **Parcial**: impredecible |
| Depende de | Código + datos | Planificador SO, carga, interrupciones, eventos asíncronos |
| Misma entrada → misma salida | Siempre | No necesariamente |

> [!example] Ejemplo: dos hilos y un "gestor"
> Dos hilos (Hilo A y Hilo B) ejecutándose concurrentemente en un sistema multitarea. Ambos quieren la CPU; el **planificador** decide en cada momento qué hilo se ejecuta y cuánto tiempo. No sabemos de antemano si A irá primero, luego B, o cómo se intercalarán.
>
> Es como dos personas trabajando en paralelo en tareas distintas con un "gestor" que reparte el turno: cada persona sigue un orden secuencial en SU tarea, pero el orden global en que avanzan ambas es parcial e impredecible.

```java
// Cada hilo imprime sus instrucciones en orden... pero la intercalación
// de las salidas de A y B varía en cada ejecución.
public class OrdenParcial {
    public static void main(String[] args) {
        Runnable a = () -> { for (int i = 1; i <= 3; i++) System.out.println("A" + i); };
        Runnable b = () -> { for (int i = 1; i <= 3; i++) System.out.println("B" + i); };
        new Thread(a).start();
        new Thread(b).start();
    }
}
// Salida típica 1: A1 A2 B1 B2 A3 B3
// Salida típica 2: B1 B2 B3 A1 A2 A3   <- mismo código, distinto entrelazado
```

> [!note] Por qué importa
> Esta impredecibilidad del orden de ejecución es **inherente** a la programación concurrente, y es lo que introduce la complejidad y la **necesidad de sincronización** ([[01 - Programación concurrente#1.6 Sincronización]]).

---

### 2. Condición de carrera (race condition)

> [!definition] Condición de carrera
> Para que un programa funcione correctamente, el procesador debe ejecutar sus hilos en una determinada secuencia o *timing* de intercalación.

Un programa concurrente debe diseñarse para ser **robusto** frente a las variaciones del orden de intercalación. Que existan diferentes salidas para los mismos datos de entrada **no significa necesariamente** que el programa sea incorrecto (p. ej., un orden de impresión distinto es inofensivo). El problema aparece cuando, sin el cuidado necesario, el programa se comporta de forma **errática**: ante las mismas entradas arroja resultados erróneos en algunas ejecuciones o falla de forma inesperada.

Las condiciones de carrera son uno de los errores más comunes y difíciles de depurar en concurrencia. Pueden provocar:

| Consecuencia | Descripción |
| --- | --- |
| Resultados incorrectos o inconsistentes | Salidas erróneas o datos corruptos por falta de sincronización en el acceso a recursos compartidos. |
| Comportamiento errático e impredecible | Funciona bien unas ejecuciones y falla en otras: muy difícil de depurar y reproducir. |
| Fallos intermitentes | Pueden manifestarse solo esporádicamente o bajo ciertas condiciones de carga. |
| Vulnerabilidades de seguridad | En algunos casos un atacante puede explotarlas para comprometer el sistema. |

> [!warning] Sutiles y esporádicas
> Una race condition puede no aparecer en las pruebas porque requiere un entrelazado concreto de instrucciones que solo se da a veces ("heisenbug"). Comprender el concepto y usar sincronización adecuada es la única defensa.

---

### 3. Carrera de datos (data race)

> [!definition] Carrera de datos
> Condición de carrera específica para la **escritura de una variable compartida**.

Una *data race* ocurre cuando se cumplen **tres condiciones simultáneamente**:

1. Dos o más hilos acceden a la **misma variable compartida** (en memoria accesible por varios hilos).
2. **Al menos uno** de esos accesos es de **escritura**.
3. Los accesos **no están sincronizados** ni protegidos (exclusión mutua, semáforos...) para garantizar el acceso exclusivo.

En esencia: múltiples hilos leen o escriben la misma variable "al mismo tiempo", al menos uno escribe, y no hay sincronización. El valor final depende de la secuencia de ejecución y de **quién escriba el último valor** → comportamiento indefinido e resultados inesperados.

```java
// Data race clásica: dos hilos incrementan SIN protección (ver traza en 1.6)
class Contador { static int x = 0; }

public class DataRace {
    public static void main(String[] args) throws InterruptedException {
        Runnable r = () -> { for (int i = 0; i < 1_000_000; i++) Contador.x++; };
        Thread t1 = new Thread(r), t2 = new Thread(r);
        t1.start(); t2.start(); t1.join(); t2.join();
        System.out.println(Contador.x);   // ¿2000000? A veces menos: se pierden incrementos
    }
}
```

> [!tip] Siguiente paso
> *Por qué* se pierden esos incrementos a nivel de máquina (LOAD/ADD/STORE) y cómo se protege el acceso se ve en detalle en [[01 - Programación concurrente#1.6 Sincronización]] → sección crítica y exclusión mutua.

---

### Esquema

- **Orden total** (secuencial): instrucciones siempre en la misma secuencia, determinista.
- **Orden parcial** (concurrente): orden secuencial *dentro* de cada hilo, intercalación *entre* hilos impredecible (planificador, carga, interrupciones).
- Impredecibilidad ≠ error: solo es un problema si la **corrección** depende del orden → **condición de carrera**.
- Race conditions: resultados inconsistentes, fallos intermitentes, vulnerabilidades.
- **Data race** = caso específico: ≥2 hilos a la misma variable + ≥1 escribe + sin sincronizar.
- Causa de todo: necesidad de **sincronización** ([[01 - Programación concurrente#1.6 Sincronización]]).

### Relaciones

- [[01 - Programación concurrente#1.4 Técnicas de programación concurrente]] — los problemas de la concurrencia que allí se anunciaban se concretan aquí en el orden de ejecución.
- [[01 - Programación concurrente#1.6 Sincronización]] — cómo se evitan las condiciones de carrera vistas aquí (sección crítica, mutex, monitores).
- [[01 - Programación concurrente#1.2 Computación concurrente]] — la multiprogramación y el cambio de contexto son lo que hace impredecible la intercalación.
- [[1.C - Cuestionario Apartado 1.1]] — concepts de concurrencia/paralelismo que sustentan este apartado.

### Para repasar

- [ ] Diferencia entre orden total y orden parcial, con un ejemplo.
- [ ] ¿De qué factores externos depende el orden de intercalación de hilos?
- [ ] ¿Toda salida no determinista implica un programa incorrecto? ¿Por qué?
- [ ] Define condición de carrera y cita sus 4 consecuencias.
- [ ] Las 3 condiciones que deben darse a la vez para que exista una data race.
- [ ] Explica por qué un `x++` compartida entre 2 hilos puede terminar con x=1.

## 1.6 Sincronización

### 1. Sincronización de tareas

Vimos en [[01 - Programación concurrente#1.5 Orden de ejecución]] que la ejecución concurrente introduce un **orden parcial e impredecible**. Para que el programa produzca los resultados esperados hay que **coordinar** la ejecución de las tareas y controlar su interacción.

> [!definition] Sincronización
> Conjunto de mecanismos y técnicas utilizados para lograr la coordinación de dos o más tareas, con el objetivo de obtener un resultado correcto y consistente.

Hay **dos tipos principales**:

| Tipo | ¿Cuándo? | Objetivo | Ejemplos |
| --- | --- | --- | --- |
| **Sincronización de acceso a datos** (exclusión mutua) | Varias tareas acceden a un recurso compartido (variable, estructura, archivo, E/S) y al menos una escribe | Que **solo una tarea** acceda a la vez a la **sección crítica** → evitar race conditions y corrupción de datos | `synchronized`, mutex, semáforos |
| **Sincronización de control** (de flujo) | La continuidad de una tarea depende de un evento previo: que otra termine o alcance un punto | Establecer **dependencias y restricciones en el orden** de ejecución | Hilo principal que espera a los trabajadores (`join`); esperar datos de red o una tecla; pipeline de etapas ordenadas |

> [!tip] Thread-safe
> Un código o estructura de datos es **thread-safe** (seguro para hilos) si está correctamente protegido con mecanismos de sincronización que aseguran el acceso concurrente controlado y consistente — o si sus objetos son **inmutables** (no se modifican, luego no hay problema).

> [!note] No son excluyentes: se combinan
> En la práctica muchas veces hacen falta ambas. En **productor-consumidor**: sincronización de *acceso* para proteger el buffer compartido + sincronización de *control* para que el consumidor no consuma antes de que el productor produzca (y viceversa). La elección del mecanismo (semáforos, mutex, variables de condición, monitores...) depende del problema, del modelo de concurrencia (memoria compartida vs. paso de mensajes) y de lo que ofrezcan el lenguaje y el SO.

---

### 2. Teorema de Bernstein

> [!definition] Teorema de Bernstein
> Criterio formal que determina si dos o más procesos (o conjuntos de instrucciones) pueden ejecutarse **en paralelo de forma segura**, sin interferirse y sin riesgo de errores de concurrencia.

Definido por A.J. Bernstein para saber si dos conjuntos de instrucciones `Si` y `Sj` pueden ejecutarse concurrentemente. Primero define dos conjuntos por cada `Sk`:

- **L(Sk)** = conjunto de **lectura**: todas las variables cuyos valores se **leen** al ejecutar Sk.
- **E(Sk)** = conjunto de **escritura**: todas las variables cuyos valores se **actualizan** al ejecutar Sk.

`Si` y `Sj` pueden ejecutarse concurrentemente **si se cumplen a la vez** estas tres condiciones:

| # | Condición formal | Nombre | Qué significa |
| --- | --- | --- | --- |
| 1 | L(Si) ∩ E(Sj) = ∅ | **Independencia de entrada** | Ninguna variable que lee uno es escrita por el otro |
| 2 | E(Si) ∩ L(Sj) = ∅ | **Independencia de salida** | Ninguna variable que escribe uno es leída por el otro |
| 3 | E(Si) ∩ E(Sj) = ∅ | **Independencia de flujo de datos** | Ninguna variable es escrita por ambos |

#### 2.1 Independencia de entrada

Los procesos no deben leer/acceder a los **mismos recursos de entrada** de forma concurrente, especialmente si alguno los modifica — surgiría un conflicto o condición de carrera. Si no se cumple → hace falta **sincronización de acceso a datos**.

> Ejemplo: A lee `datos_A.txt` y B lee `datos_B.txt` → paralelizable. Ambos leen y modifican el mismo `datos.txt` → problemas y resultados inconsistentes.

> [!example] Símil de cocina
> Dos personas cocinan recetas distintas. Tú usas cebolla y ajo, la otra pimiento y tomate → sin problema. Si ambos necesitáis a la vez el único bote de sal o la única sartén, uno tendrá que esperar: se pierde el paralelismo.

#### 2.2 Independencia de salida

Los procesos no deben **escribir los mismos recursos de salida** (variables compartidas, archivos, registros de BD). Si ambos escriben en el mismo → el valor final depende de quién escriba el último → **data race** (ver [[01 - Programación concurrente#1.5 Orden de ejecución]]). Si no se cumple → sincronización de acceso + exclusión mutua.

> Ejemplo: A escribe en `resultado1` y B en `resultado2` → OK. Ambos escriben en la misma variable `resultado` → condición de carrera.

> [!example] Símil de cocina
> Cada receta se presenta en su propio plato (Plato A, Plato B) → trabajo en paralelo. Si ambos usáis el mismo "Plato Común" → uno sobrescribe la presentación del otro o las recetas se mezclan: resultado incorrecto.

#### 2.3 Independencia de flujo de datos

Un proceso no debe **depender de los resultados generados por el otro** para continuar. Si A produce un valor que B necesita como entrada, B debe **esperar** a que A termine → hay una **relación de precedencia** que impide la simultaneidad real. Si no se cumple → hace falta **sincronización de control**.

> Ejemplo: A calcula un valor intermedio necesario para B → B espera obligatoriamente a A.

> [!example] Símil de cocina
> Paso 1 (persona B): preparar la salsa base. Paso 2 (tú): usar esa salsa para el plato final. No puedes empezar el paso 2 hasta que te entreguen la salsa: secuencia obligada, no paralelismo.

> [!warning] Resumen del teorema
> Se cumplen las 3 → paralelismo **seguro sin sincronización**. Falla alguna → existe dependencia/conflicto → hay que **sincronizar** (los mecanismos de los siguientes apartados). Es la herramienta para detectar dónde hay paralelismo aprovechable y dónde no.

---

### 3. Exclusión mutua y sección crítica

Aplicando Bernstein a instrucciones que acceden a **variables compartidas**, el teorema determina con precisión cuándo dos conjuntos NO pueden ejecutarse concurrentemente sin riesgo → cuándo hace falta **exclusión mutua**.

#### 3.1 Por qué fallan las condiciones 1ª y 2ª: escrituras no atómicas

El conflicto aparece cuando un hilo **lee** el estado de un objeto compartido mientras otro lo **modifica**. La escritura de un objeto compartido **no suele ser atómica ni instantánea**: se lleva a cabo en varios pasos/instrucciones. Si la lectura cae en medio de la escritura, el lector obtiene una **vista inconsistente o parcial** (mezcla del valor antiguo y el nuevo).

> [!example] El clásico `x = x + 1` con x=0 compartida por dos procesos
> En alto nivel parece atómico, pero en ensamblador son **tres instrucciones**:
> 1. `LOAD X R1` — cargar x desde memoria al registro R1
> 2. `ADD R1 1` — incrementar R1
> 3. `STORE R1 X` — escribir R1 de vuelta en x
>
> Con 2 procesos son 6 instrucciones cuyo entrelazado NO controlamos. Esperaríamos x = 2, pero esta traza da **x = 1**:

| Paso | Proceso | Instrucción | R1 (Proceso 1) | R1 (Proceso 2) | x (memoria) |
| --- | --- | --- | --- | --- | --- |
| 1 | Proceso 1 | LOAD X R1 | 0 | - | 0 |
| 2 | Proceso 2 | LOAD X R1 | 0 | 0 | 0 |
| 3 | Proceso 1 | ADD R1 1 | 1 | 0 | 0 |
| 4 | Proceso 2 | ADD R1 1 | 1 | 1 | 0 |
| 5 | Proceso 1 | STORE R1 X | 1 | 1 | 1 |
| 6 | Proceso 2 | STORE R1 X | 1 | 1 | **1** ← se perdió un incremento |

Ambos leen 0, ambos suman 1, ambos escriben 1. Uno de los incrementos se **pierde**. El motivo de fondo: **no cumplen Bernstein** — las lecturas y escrituras de ambos solapan en la variable x, accediendo a la vez para actualizarla sin coordinación.

> [!tip] La clave
> Si pudiéramos garantizar que LOAD+ADD+STORE se ejecuten de forma **secuencial y atómica** (indivisible, sin intercalado del otro proceso), la condición de carrera **desaparece** y el resultado es correcto.

#### 3.2 Sección crítica

> [!definition] Sección crítica
> Secuencia de instrucciones que queremos que se ejecute de forma **indivisible**.

Se llama así porque es **crítico para la corrección** del programa que esa sección se ejecute de forma atómica e ininterrumpida. En el ejemplo, las tres instrucciones de `x = x + 1` forman una sección crítica. Consecuencia: hace falta un mecanismo que garantice que, cuando un proceso inicia una sección crítica, su ejecución se realice en exclusión mutua.

#### 3.3 Exclusión mutua y mutex

> [!definition] Exclusión mutua
> Si un proceso está ejecutando una sección crítica, ningún otro podrá ejecutarla hasta que el otro la abandone.

Solo un proceso a la vez puede estar **dentro** de su sección crítica, garantizando atomicidad e integridad en las operaciones sobre recursos compartidos. Es "mutua" porque no sabemos de antemano **cuál** llegará primero (depende del planificador); lo que sí aseguramos es que el primero que llegue obtiene el acceso **exclusivo** y los demás quedan **bloqueados** hasta que lo libere.

> [!warning] Lock contention (contención por bloqueo)
> Es la **competición** por acceder a la sección crítica. Puede degradar el rendimiento: muchos procesos compitiendo, o secciones críticas **largas o frecuentes**. Mientras un proceso espera fuera, no avanza ni hace trabajo útil. Cómo minimizarla: **acortar** las secciones críticas, **reducir** el número de competidores por recurso y usar mecanismos **eficientes**.

> [!definition] Mutex
> Mecanismo de bloqueo o primitiva de sincronización que permite garantizar la propiedad de exclusión mutua (de *mutual exclusion*). Bajo nivel: los aportan el SO o las bibliotecas de hilos.

Los lenguajes concurrentes (Java, C++, Python...) proporcionan primitivas para implementar la exclusión mutua. En C/C++ existe el mutex tal cual (pthreads, `std::mutex`). En Java **no hay una clase "Mutex"**: se logra la misma propiedad con bloques `synchronized` y la clase `ReentrantLock` (se verán en el tema 4 - Cerrojos).

> [!note] Aviso: sección crítica ≠ una sola región
> La sección crítica se define **por el recurso compartido** que protege (aquí, la variable x). Puede estar formada por **varias regiones críticas** — conjuntos de instrucciones que acceden/modifican la misma variable — gestionadas **por el mismo mutex**. Ejemplo: una región que hace `x = x + 1` y otra `x = x - 1` pertenecen a la MISMA sección crítica de x si las gestiona el mismo mutex.

```java
// Las dos regiones comparten sección crítica: mismo cerrojo (this) sobre x
class ContadorSeguro {
    private int x = 0;
    public synchronized void incrementa() { x = x + 1; }
    public synchronized void decrementa() { x = x - 1; }
}
```

---

### 4. El problema de la visibilidad de datos

> [!definition] JMM — Java Memory Model
> Especificación de la plataforma Java que define cómo los hilos interactúan con la memoria en un entorno concurrente: reglas y garantías de **coherencia y visibilidad** de los datos compartidos — cómo y cuándo los cambios de un hilo en variables compartidas (memoria principal) se hacen visibles al resto.

Para mejorar el rendimiento, cada hilo **no trabaja directamente con la memoria principal** en cada acceso: dispone de su propia **memoria caché local** (memoria de trabajo del hilo) con copias de las variables compartidas frecuentes. La memoria principal es la "**memoria maestra**" / fuente de verdad; las cachés locales son copias de trabajo privadas de cada hilo.

> [!warning] El problema
> Los cambios en la caché local **no se propagan de forma inmediata ni automática** a la memoria principal ni a las cachés de los demás hilos. Eventualmente se "flushean", pero **sin sincronización el JMM NO garantiza CUÁNDO**. Si el Hilo A escribe en su caché y el Hilo B lee poco después sin sincronizar, B puede leer una **versión obsoleta**.

Esto rompe la **tercera condición de Bernstein** (independencia de flujo de datos): un hilo que depende del resultado de otro puede no recibirlo a tiempo → errores lógicos.

**Consecuencias si no se aborda:**

- Resultados incorrectos **no deterministas** (dependen del timing y la latencia de propagación).
- Errores **difíciles de depurar**: intermitentes y difíciles de reproducir.
- Comportamiento **inesperado y fallos aleatorios** entre ejecuciones.
- **Violación de las dependencias de flujo** del programa.

**Las soluciones de Java** actúan como "**barreras de memoria**" que fuerzan la propagación ordenada y consistente de los cambios a memoria principal, haciéndolos visibles antes de que otros hilos lean:

| Mecanismo | Qué da |
| --- | --- |
| `volatile` | Visibilidad (lectura/escritura directa en memoria maestra) |
| `synchronized` (bloques/métodos) | Visibilidad + exclusión mutua |
| `java.util.concurrent` (`Lock`, `Semaphore`, `ConcurrentHashMap`...) | Garantías equivalentes de nivel biblioteca |

> [!example] Modelo de memoria — imagen pendiente
> TODO: pegar aquí la imagen **"Modelo de memoria"** (memoria principal + cachés locales por hilo) del apunte original. No venía en `Notas/resources/`.

---

### 5. Condición de sincronización

A veces la exclusión mutua **no basta**. Un recurso compartido protegido por mutex (p. ej. una estructura compleja: array, cola, lista enlazada) puede estar en un **estado temporalmente inválido** para la operación que el proceso quiere hacer.

> [!definition] Condición de sincronización
> Un proceso dentro de la sección crítica no puede continuar hasta que se cumpla una determinada condición que cambie el estado del recurso — aunque ya tenga el acceso exclusivo.

> [!warning] El inconveniente grave
> Mientras espera la condición, el proceso **sigue dentro de la sección crítica manteniendo el bloqueo**: impide acceder a los demás, incluso a operaciones que SÍ serían posibles con el estado actual. Y si la condición esperada **depende de otro proceso que necesita ese mismo recurso** → **interbloqueo (deadlock)** potencial. Ejemplo clásico: productor-consumidor.

#### 5.1 Productor-Consumidor

> [!example] Productor-consumidor — imagen pendiente
> TODO: pegar aquí la imagen del esquema **productor → buffer (cola) → consumidor** del apunte original. No venía en `Notas/resources/`.

**Enunciado:** un **buffer (cola) compartido** entre un proceso productor (añade elementos) y un consumidor (extrae y procesa). Ambos necesitan exclusión mutua para acceder al buffer. Dos situaciones problemáticas:

| Situación | Condición de sincronización que falta | Qué pasa si se espera "a la fuerza" dentro de la SC |
| --- | --- | --- |
| Consumidor intenta consumir de un buffer **vacío** | "buffer **no vacío**" | Bucle infinito dentro de la sección crítica esperando: bloquea al productor → **imposible** que la condición se cumpla → interbloqueo |
| Productor intenta producir en un buffer **lleno** | "buffer **no lleno**" | Idem: bloquea al consumidor, que no puede liberar espacio → interbloqueo |

**La solución** requiere mecanismos más avanzados que la simple exclusión mutua. El lenguaje/SO debe permitir a un proceso bloqueado en la SC por una condición:

1. **Suspenderse temporalmente**, **liberando el recurso** → otros procesos pueden entrar y cambiar su estado.
2. Cuando otro proceso (o el mismo más tarde) provoca que la condición se cumpla, se le **notifica**.
3. El suspendido **despierta**, **vuelve a competir** por el bloqueo, y si lo obtiene, continúa y termina su sección crítica, liberando el recurso.

> [!tip] Espera eficiente
> La suspensión no debe consumir CPU: el proceso suspendido **cede el procesador** para que otros se ejecuten (espera bloqueada, no *busy waiting*).

---

### 6. Monitor

> [!definition] Monitor
> Abstracción de alto nivel / patrón de diseño que **encapsula un recurso compartido garantizando exclusión mutua** y proporcionando **sincronización condicional** entre hilos (espera y notificación).

Combina de forma integrada las dos funcionalidades esenciales:

- **Exclusión mutua** (como un mutex o semáforo binario) para proteger el recurso.
- **Sincronización condicional** para esperar/notificar condiciones sobre el estado del recurso.

Los monitores agrupan el recurso (o conjunto de recursos relacionados) + el mecanismo de exclusión + los mecanismos de espera/notificación. Resultado: código concurrente **más legible, modular y menos propenso a errores**.

> [!note] Monitores en Java
> En Java los monitores están **integrados en el lenguaje**: **todos los objetos pueden actuar como monitores**, con exclusión mutua intrínseca (bloques `synchronized`) y sincronización condicional (métodos `wait()`, `notify()`, `notifyAll()` de `Object`).

```java
// Esqueleto de monitor: los métodos son la sección crítica del objeto;
// wait() se usa DENTRO de synchronized y libera el cerrojo mientras espera.
class BufferMonitor<T> {
    private final java.util.Queue<T> cola = new java.util.LinkedList<>();
    private final int max;
    BufferMonitor(int max) { this.max = max; }

    public synchronized void producir(T item) throws InterruptedException {
        while (cola.size() == max) wait();   // condición "no lleno" -> suspende y LIBERA el cerrojo
        cola.add(item);
        notifyAll();                         // despierta al consumidor
    }

    public synchronized T consumir() throws InterruptedException {
        while (cola.isEmpty()) wait();       // condición "no vacío"
        T item = cola.remove();
        notifyAll();                         // despierta al productor
        return item;
    }
}
```

> [!warning] Siguiente parada
> Los mecanismos concretos de condición de sincronización (semáforos, `wait/notify`, `Lock`/`Condition`, monitores explícitos) se estudian en detalle en el **tema 4 — Cerrojos** del [[DAM/Programacion_de_Servicios_y_Procesos/Indice|índice]], resolviendo aquí enunciados como productor-consumidor.

---

### Esquema

- **Sincronización** = coordinar tareas: de **acceso a datos** (exclusión mutua sobre recursos compartidos) y de **control/flujo** (orden y dependencias entre tareas); suelen combinarse.
- **Bernstein**: `Si` ∥ `Sj` seguros ⟺ L(Si)∩E(Sj)=∅ ∧ E(Si)∩L(Sj)=∅ ∧ E(Si)∩E(Sj)=∅ → independencia de entrada, salida y flujo de datos; cada incumplimiento exige un tipo de sincronización.
- Escrituras no atómicas (LOAD/ADD/STORE) → traza con incremento perdido → **sección crítica** = lo que debe ejecutarse indivisible; **exclusión mutua** = uno dentro a la vez; **mutex** = primitiva que la garantiza; **lock contention** = precio de la competición.
- Sección crítica definida **por el recurso**, puede tener varias regiones gestionadas por el mismo mutex.
- **Visibilidad (JMM)**: cachés locales por hilo sin garantía de propagación → datos obsoletos → `volatile`, `synchronized`, `java.util.concurrent` como barreras de memoria.
- **Condición de sincronización**: tener el mutex no basta si el recurso está en estado no válido; esperar dentro de la SC → deadlock (productor-consumidor). Solución: **suspendirse liberando el recurso + notificación**.
- **Monitor**: recurso + exclusión mutua + espera/notificación encapsulados; en Java todo objeto es monitor (`synchronized` + `wait/notify/notifyAll`).

### Relaciones

- [[01 - Programación concurrente#1.5 Orden de ejecución]] — el orden parcial y las race conditions que este apartado resuelve.
- [[01 - Programación concurrente#1.4 Técnicas de programación concurrente]] — comunicación y sincronización como problemas centrales de la concurrencia.
- [[01 - Programación concurrente#1.2 Computación concurrente]] — la intercalación impredecible nace de la multiprogramación/planificación.
- [[01 - Programación concurrente#1.3 Procesos en el sistema operativo]] — bloques de control y estados: dónde el SO aplica bloqueos y despertares.
- [[DAM/Programacion_de_Servicios_y_Procesos/Indice]] — tema 4 (Cerrojos: volatile, synchronized, Lock, Condition, Semaphore) desarrolla los mecanismos anunciados aquí.

### Para repasar

- [ ] Diferencia entre sincronización de acceso a datos y de control, con un ejemplo de cada.
- [ ] Qué es un objeto *thread-safe* y por qué la inmutabilidad también lo es.
- [ ] Enunciar las 3 condiciones de Bernstein con L(Sk)/E(Sk) y decir qué tipo de sincronización exige cada incumplimiento.
- [ ] Razonar con la traza LOAD/ADD/STORE por qué dos `x = x + 1` concurrentes pueden dejar x=1.
- [ ] Definir sección crítica, exclusión mutua, mutex y lock contention. ¿Puede una sección crítica tener varias regiones?
- [ ] Explicar el problema de visibilidad de datos del JMM y cómo lo resuelven `volatile`/`synchronized`.
- [ ] En productor-consumidor: ¿por qué esperar dentro de la sección crítica produce interbloqueo? ¿Qué debe ofrecer el lenguaje para evitarlo?
- [ ] Qué dos funcionalidades combina un monitor y con qué primitivas las aporta Java.

## 1.7 Comunicación

### 1. Comunicación de tareas

Para que las distintas tareas que componen un programa concurrente puedan cooperar y coordinarse para lograr un objetivo común, es fundamental que puedan comunicarse e intercambiar información entre sí. Existen dos modelos o paradigmas principales para la comunicación entre tareas concurrentes.

#### 1.1 Memoria compartida y paso de mensajes

> [!definition] Comunicación a través de memoria compartida
> Las tareas concurrentes (normalmente hilos dentro de un mismo proceso) comparten una región de memoria principal que es accesible por todas ellas y que se utiliza como espacio común para el intercambio de datos.

La comunicación a través de memoria compartida es **habitual y eficiente cuando las tareas se están ejecutando dentro del mismo ordenador o sistema**, ya que el acceso a la memoria principal suele ser relativamente rápido. Sin embargo, la principal desventaja de la memoria compartida es que requiere mecanismos de sincronización de acceso a datos para evitar condiciones de carrera y problemas de visibilidad de datos, como hemos visto en apartados anteriores. La sincronización es imprescindible en este modelo para garantizar la coherencia y la integridad de los datos compartidos y para coordinar el acceso concurrente a la memoria compartida por parte de múltiples tareas. Este modelo de comunicación es típico en la programación multihilo dentro de un mismo proceso, donde los hilos comparten el mismo espacio de memoria del proceso.

> [!definition] Comunicación a través de paso de mensajes
> Las tareas concurrentes (que pueden ser procesos o hilos, y pueden estar ejecutándose en el mismo ordenador o en ordenadores distintos) se comunican enviándose mensajes entre sí a través de un canal de comunicación. Cada tarea tiene su propio espacio de memoria privado, y la comunicación se realiza de forma explícita mediante operaciones de envío y recepción de mensajes.

El paso de mensajes es especialmente adecuado y frecuente cuando las tareas se están ejecutando en ordenadores distintos o en sistemas distribuidos, donde no existe una memoria física compartida directamente accesible por todas las tareas. Una de las ventajas del paso de mensajes es que la sincronización suele ser implícita en las propias operaciones de envío y recepción de mensajes, lo que puede simplificar la programación concurrente en algunos casos y reducir la necesidad de mecanismos de sincronización explícitos (aunque la sincronización a nivel lógico y de coordinación de tareas sigue siendo necesaria). Este modelo de comunicación es **típico en la programación multiproceso** (donde los procesos tienen espacios de memoria separados) **y en sistemas distribuidos**, donde la comunicación entre nodos se realiza a través de la red.

| | Memoria compartida | Paso de mensajes |
| --- | --- | --- |
| Tareas típicas | Hilos de un mismo proceso | Procesos o hilos, en la misma máquina o en máquinas distintas |
| Memoria | Región común accesible por todas | Espacio privado por tarea |
| Sincronización | **Explícita** e imprescindible (condiciones de carrera, visibilidad) | Suele ser **implícita** en el envío/recepción |
| Dónde encaja | Mismo ordenador: rápida y eficiente | Multiproceso y sistemas distribuidos |

#### 1.2 Implementación del paso de mensajes

El **intercambio de mensajes** entre tareas concurrentes se puede implementar utilizando diferentes mecanismos y tecnologías, dependiendo del contexto y de las necesidades de la aplicación. Dos de las formas más comunes de implementar el paso de mensajes son:

- **Utilizar un buffer de memoria (o cola de mensajes)**: En este caso, se crea un canal de comunicación intraproceso o interproceso utilizando una **estructura de datos compartida en memoria principal**, que actúa como un buffer o una cola donde los procesos o hilos pueden depositar (enviar) mensajes y de donde otros procesos o hilos pueden extraer (recibir) mensajes. Este buffer de memoria puede ser una cola FIFO (primero en entrar, primero en salir), una pila LIFO (último en entrar, primero en salir), o cualquier otra estructura de datos adecuada para el intercambio de mensajes. Cuando se utiliza un buffer de memoria compartido, es importante proteger el acceso al buffer con mecanismos de sincronización de acceso a datos (exclusión mutua) para evitar condiciones de carrera en las operaciones de encolado y desencolado de mensajes. Este mecanismo es eficiente para la comunicación entre tareas que se ejecutan en el mismo ordenador y comparten memoria, y es la base de muchas implementaciones de colas de mensajes y canales de comunicación en sistemas operativos y bibliotecas de concurrencia. Ejemplos de uso de buffers de memoria para paso de mensajes son: comunicación entre hilos en Java utilizando `BlockingQueue`, canales en Go, o colas de mensajes en sistemas operativos.
- **Utilizar sockets de red (o comunicación en red)**: Los sockets son un mecanismo fundamental para el intercambio de información entre procesos que se ejecutan en máquinas distintas, conectadas a través de una red de comunicaciones (como una red local o Internet). Los sockets utilizan protocolos de red (como TCP/IP o UDP) para la transmisión de mensajes a través de la red. La comunicación basada en sockets es esencial para construir sistemas distribuidos y aplicaciones cliente-servidor, donde diferentes componentes del sistema se ejecutan en máquinas separadas y necesitan comunicarse entre sí a través de la red. Ejemplos de uso de sockets para paso de mensajes son: comunicación entre un servidor web y un cliente web, comunicación entre microservicios en una arquitectura distribuida, o comunicación en aplicaciones peer-to-peer.

> [!definition] Socket
> Punto final de comunicación en una red, a través del cual un proceso puede enviar y recibir datos a otro proceso en otra máquina (o en la misma máquina).

> [!warning] La cola de mensajes también necesita exclusión mutua
> Aunque sea paso de mensajes, si el buffer está en **memoria compartida**, encolar y desencolar son operaciones sobre un recurso compartido: hay que protegerlas para evitar condiciones de carrera.

> [!tip] En resumen
> Tanto la memoria compartida como el paso de mensajes son modelos válidos y ampliamente utilizados para la comunicación entre tareas concurrentes, pero presentan características y compromisos diferentes. La memoria compartida suele ser más eficiente en términos de rendimiento y latencia para la comunicación intraproceso en sistemas con memoria compartida, pero requiere una gestión cuidadosa de la sincronización explícita para evitar errores de concurrencia. El paso de mensajes, por otro lado, es más adecuado para sistemas distribuidos y para la comunicación interproceso o intermáquina, donde no hay memoria física compartida, y simplifica la sincronización en algunos aspectos al ser implícita en el envío y recepción de mensajes, pero puede introducir una mayor latencia y sobrecarga de comunicación debido a la necesidad de serializar y deserializar mensajes y transmitirlos a través de la red.
>
> La elección del modelo de comunicación más adecuado dependerá del tipo de sistema concurrente que se esté construyendo, de los requisitos de rendimiento, de la complejidad de la sincronización, y de las herramientas y tecnologías disponibles. En muchos sistemas complejos, se pueden utilizar combinaciones de ambos modelos, utilizando memoria compartida para la comunicación eficiente dentro de un mismo proceso y paso de mensajes para la comunicación entre procesos o máquinas.

> [!note] Vídeo
> [Vídeo explicativo](https://www.youtube.com/watch?v=bfco12KBfps)

---

### 2. Tipos de comunicación

#### 2.1 Elementos de la comunicación

Para comprender mejor las diferentes formas en que las tareas concurrentes pueden comunicarse, es útil analizar los elementos básicos que intervienen en cualquier proceso de comunicación. En toda comunicación, podemos identificar los siguientes componentes fundamentales:

- **Mensaje**: Es la información o los datos que se transmiten entre el emisor y el receptor. El mensaje es el objeto fundamental de la comunicación, y puede contener cualquier tipo de información relevante para las tareas concurrentes (datos, órdenes, señales, etc.).
- **Emisor**: Es la entidad (proceso, hilo, tarea) que inicia la comunicación y envía o genera el mensaje. El emisor es el origen de la información que se quiere transmitir.
- **Receptor**: Es la entidad (proceso, hilo, tarea) que recibe o recoge el mensaje enviado por el emisor. El receptor es el destino de la información y quien la procesa o utiliza.
- **Canal**: Es el medio o la vía a través de la cual viaja o se transmite el mensaje desde el emisor hasta el receptor. El canal es el soporte físico o lógico de la comunicación, y puede ser un cable, una red, una memoria compartida, etc.

#### 2.2 Según el canal

Podemos clasificar el canal de comunicación en función de su capacidad para transmitir información en uno o ambos sentidos, y de la simultaneidad en la transmisión:

- **Simplex** (unidireccional o símplex): En un canal símplex, la comunicación se produce en una única dirección o sentido. La información fluye siempre desde el emisor hacia el receptor, pero no en sentido contrario. El emisor actúa únicamente como fuente de mensajes, y el receptor únicamente como destino o "escucha" del mensaje al final del canal. Ejemplo clásico: la radiodifusión (una emisora de radio transmite señales, y los receptores de radio solo pueden recibir la señal, no enviar mensajes de vuelta) o la reproducción de una película en una sala de cine (el proyector emite la película, y el público solo la recibe, sin interactuar con el proyector). Símil: una calle de dirección única, donde el tráfico solo puede circular en un sentido.
- **Full duplex** (bidireccional o dúplex completo): En un canal full duplex, la comunicación puede viajar en ambos sentidos (desde el emisor hacia el receptor, y desde el receptor hacia el emisor) de forma simultánea. Ambas entidades (emisor y receptor) pueden transmitir y recibir mensajes al mismo tiempo, estableciendo una comunicación bidireccional completa. Ejemplo típico: las comunicaciones telefónicas (ambas personas pueden hablar y escuchar simultáneamente) o las videoconferencias. Símil: una avenida de doble sentido con carriles separados, donde el tráfico puede circular en ambas direcciones al mismo tiempo sin interferencia.
- **Half duplex** (semibidireccional o semidúplex): En un canal half duplex, la comunicación puede viajar en ambos sentidos (desde el emisor hacia el receptor, y viceversa), pero no al mismo tiempo. La transmisión es bidireccional, pero alternante en el tiempo. En un momento dado, solo una de las entidades puede transmitir, mientras que la otra debe escuchar o esperar su turno para transmitir. Ejemplo clásico: la comunicación con walkie-talkies (solo una persona puede hablar a la vez, mientras la otra escucha, y para responder hay que esperar a que la primera persona termine de hablar y pulse el botón para cambiar el sentido de la comunicación). Símil: una calle estrecha de un solo carril con tráfico en ambos sentidos, donde los coches deben esperar su turno para circular en una u otra dirección, sin poder circular simultáneamente en sentidos opuestos.

![Tipos de canales de comunicación](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/242057/mod_resource/content/10/files/duplex.png)

*Tipos de canales de comunicación*

> [!warning] Half duplex ≠ full duplex
> Los dos son **bidireccionales**. La diferencia es la **simultaneidad**: half duplex va **por turnos** (walkie-talkie); full duplex, **a la vez** (teléfono).

#### 2.3 Según la sincronía

Otra clasificación importante de la comunicación se basa en el grado de sincronía o acoplamiento temporal que se establece entre el emisor y el receptor durante el proceso de comunicación:

- **Comunicación síncrona** (o bloqueante): En la comunicación síncrona, el proceso emisor que envía un mensaje queda bloqueado o suspendido en su ejecución hasta que el proceso receptor recibe y procesa el mensaje. El emisor no puede continuar con su tarea hasta que se complete la operación de recepción por parte del receptor y, en algunos casos, hasta que reciba una respuesta o confirmación del receptor. Este tipo de comunicación implica una sincronización explícita entre el emisor y el receptor en el momento de la recepción del mensaje. Ejemplo: una llamada a una función o procedimiento síncrono en programación (el hilo que llama a la función se bloquea hasta que la función retorna un resultado). Analogía: una conversación cara a cara donde una persona espera a que la otra termine de escuchar y responder antes de continuar hablando.
- **Comunicación asíncrona** (o no bloqueante): En la comunicación asíncrona, el proceso emisor que envía un mensaje no se bloquea ni se suspende después de enviar el mensaje. El emisor continúa con su ejecución inmediatamente después de emitir el mensaje, sin esperar a que el receptor lo reciba o lo procese. La entrega del mensaje al receptor se realiza en segundo plano, de forma asíncrona con respecto a la ejecución del emisor. El receptor recibirá el mensaje en algún momento futuro, pero no hay una sincronización explícita en el momento del envío. Ejemplo: el envío de un correo electrónico (el emisor envía el correo y continúa trabajando, sin esperar a que el receptor lo lea o responda inmediatamente) o el envío de un mensaje a una cola de mensajes. Analogía: enviar una carta por correo postal: el emisor deposita la carta en el buzón y sigue con sus tareas, sin esperar confirmación inmediata de recepción.
- **Invocación remota** (o síncrona con respuesta): La invocación remota es un tipo de comunicación que combina aspectos de la comunicación síncrona y asíncrona, y que se utiliza típicamente en sistemas distribuidos y programación orientada a servicios (SOA) o microservicios. En la invocación remota, el proceso emisor (cliente) envía una solicitud o mensaje a un proceso receptor (servidor) que se encuentra en otra máquina (o en el mismo sistema, pero como un servicio separado). El proceso emisor queda suspendido o bloqueado temporalmente después de enviar la solicitud, esperando a recibir una respuesta o resultado del proceso receptor. Una vez que el proceso receptor recibe la solicitud, la procesa y envía una respuesta de vuelta al emisor. Cuando el emisor recibe la respuesta, se reanuda su ejecución. La invocación remota se considera síncrona desde el punto de vista del emisor, ya que se bloquea y espera una respuesta, pero la comunicación subyacente puede ser asíncrona y utilizar mecanismos de paso de mensajes en red. Ejemplo: una petición HTTP de un navegador web a un servidor web (el navegador envía la petición y espera la respuesta del servidor antes de mostrar la página web) o una llamada a un método o función de un objeto remoto en un sistema distribuido (RPC - Remote Procedure Call). Analogía: pedir comida a domicilio por teléfono: el cliente llama al restaurante (emisor envía solicitud), espera en la línea hasta que le confirman el pedido y le dan un tiempo de entrega (receptor procesa y envía respuesta), y solo entonces el cliente puede continuar con otras tareas sabiendo que la comida llegará. Después de la recepción de la respuesta, emisor y receptor pueden ejecutar síncronamente un segmento de código común si es necesario para completar la interacción, aunque esto no es siempre el caso en todas las formas de invocación remota. En algunos casos, la invocación remota puede ser unidireccional (sin respuesta esperada), acercándose más a la comunicación asíncrona.

La elección del tipo de sincronía en la comunicación (síncrona, asíncrona o invocación remota) tiene importantes implicaciones en el diseño y el comportamiento de los sistemas concurrentes:

| Tipo | Ventaja | Inconveniente |
| --- | --- | --- |
| **Síncrona** | Punto de sincronización claro entre emisor y receptor; facilita razonar sobre el flujo de control | Puede introducir bloqueos y reducir el paralelismo: el emisor espera a que el receptor termine |
| **Asíncrona** | Maximiza el paralelismo y la eficiencia: el emisor sigue trabajando | Más complejidad: gestionar la recepción en un momento futuro y coordinar las tareas |
| **Invocación remota** | Compromiso entre ambas; modelo solicitud-respuesta que facilita las aplicaciones cliente-servidor | Latencia de la red y complejidad de los entornos distribuidos |

La elección del tipo de sincronía más adecuado dependerá de los requisitos de la aplicación, del nivel de paralelismo deseado, de la complejidad de la sincronización que se pueda asumir, y del entorno de ejecución (sistema local o distribuido).

#### 2.4 Según el rol de los interlocutores

Finalmente, podemos clasificar la comunicación en función del comportamiento o rol que asumen los interlocutores (procesos o tareas) que participan en la comunicación:

- **Comunicación simétrica** (o entre pares): En la comunicación simétrica, todos los procesos o tareas que participan en la comunicación tienen el mismo rol o comportamiento. Todos los interlocutores son iguales y pueden actuar tanto como emisores (enviando información) como receptores (recibiendo información). No hay una distinción jerárquica o funcional predefinida entre los participantes. Ejemplo: una conversación entre dos personas (ambas pueden preguntar y responder, iniciar y terminar la conversación) o una red peer-to-peer (P2P) donde todos los nodos pueden actuar como clientes y servidores. Analogía: una reunión o debate entre iguales, donde todos los participantes tienen voz y voto y pueden contribuir a la discusión.
- **Comunicación asimétrica** (o cliente-servidor): En la comunicación asimétrica, se establece una distinción clara de roles o comportamientos entre los interlocutores. Uno o varios procesos actúan como emisores o clientes, iniciando la comunicación y solicitando servicios o información. Otro proceso (o conjunto de procesos) actúa como receptor o servidor, escuchando las peticiones de los clientes y respondiendo a ellas, proporcionando los servicios o la información solicitada. En este modelo, la comunicación es principalmente dirigida desde los clientes hacia el servidor, y la respuesta fluye en sentido contrario, desde el servidor hacia los clientes. Ejemplo: la arquitectura cliente-servidor en la web (navegadores web como clientes que solicitan páginas web a servidores web) o un sistema de base de datos (aplicaciones cliente que envían consultas a un servidor de base de datos). Analogía: una relación entre un cliente y un proveedor de servicios, donde el cliente solicita un servicio y el proveedor lo ofrece.

> [!warning] Trampa del cuestionario
> "Los clientes inician las solicitudes y el servidor escucha y responde" → comunicación **asimétrica**, también llamada **cliente-servidor**. P2P, en cambio, es **simétrica**.

---

### Ejercicios

1. Explica con tus propias palabras las dos formas principales de comunicación entre tareas concurrentes: memoria compartida y paso de mensajes. ¿En qué se diferencian estos dos modelos? ¿Cuáles son sus ventajas e inconvenientes relativos?
2. ¿En qué tipo de sistemas o escenarios es más habitual utilizar la comunicación por memoria compartida? ¿Y la comunicación por paso de mensajes? Justifica tus respuestas y pon ejemplos.
3. Describe cómo se puede implementar el paso de mensajes utilizando un buffer de memoria (cola de mensajes). ¿Qué tipo de sincronización es necesaria al utilizar un buffer de memoria compartido? Pon un ejemplo de un lenguaje o biblioteca que ofrezca mecanismos para el paso de mensajes basado en buffers de memoria.
4. Describe cómo se puede implementar el paso de mensajes utilizando sockets de red. ¿Para qué tipo de comunicación es especialmente adecuado el uso de sockets? ¿Qué protocolos de red suelen utilizar los sockets para la comunicación? Pon un ejemplo de un escenario donde se utilice la comunicación basada en sockets.
5. Imagina que estás diseñando un sistema concurrente para resolver un problema específico. ¿Qué factores tendrías en cuenta para decidir si utilizar comunicación por memoria compartida o por paso de mensajes en tu sistema? Considera aspectos como el rendimiento, la complejidad de la sincronización, la escalabilidad, la distribución geográfica de las tareas, etc. Pon un ejemplo de un tipo de aplicación donde sería más adecuado cada modelo de comunicación.

---

### Esquema

| Clasificación | Tipos | Clave |
| --- | --- | --- |
| Modelo | Memoria compartida · Paso de mensajes | Región común + sincronización explícita / mensajes por un canal, sincronización implícita |
| Implementación del paso de mensajes | Buffer o cola en memoria · Sockets de red | `BlockingQueue`, canales de Go / TCP/IP o UDP entre máquinas |
| Elementos | Mensaje · Emisor · Receptor · Canal | El canal es el soporte físico o lógico |
| Canal | Símplex · Half duplex · Full duplex | Un sentido / dos sentidos por turnos / dos sentidos a la vez |
| Sincronía | Síncrona · Asíncrona · Invocación remota | El emisor espera / sigue / espera la respuesta (HTTP, RPC) |
| Rol | Simétrica · Asimétrica | Todos iguales (P2P) / cliente-servidor |

### Relaciones

- [[01 - Programación concurrente#1.6 Sincronización]] — exclusión mutua, visibilidad y productor-consumidor: lo que exige la memoria compartida (y la cola de mensajes).
- [[01 - Programación concurrente#1.4 Técnicas de programación concurrente]] — comunicación y sincronización como problemas centrales de la concurrencia.
- [[01 - Programación concurrente#1.2 Computación concurrente]] — sistemas distribuidos y paralelos, donde el paso de mensajes es la norma.
- [[01 - Programación concurrente#1.8 Corrección en los programas concurrentes]] — propiedades que debe cumplir el programa una vez las tareas se comunican.
- [[02 - Gestión de procesos#2.3 Flujos de comunicación entre procesos]] — comunicación padre-hijo entre procesos con flujos de E/S.
- [[Moodle 1.7 - Comunicacion entre procesos]] · [[1.2 Guia y chuleta (T1-T2)#A.7 · Comunicación entre procesos|Guía · A.7]] · [[2.2 Simulacros por apartado (T1)#Simulacro 7 · 1.7 · Comunicación entre procesos|Simulacro 7]] — material de examen de este apartado.

### Para repasar

- [ ] Diferencias entre memoria compartida y paso de mensajes: tareas típicas, memoria, sincronización y dónde encaja cada uno.
- [ ] Por qué una cola de mensajes en memoria compartida necesita exclusión mutua.
- [ ] Qué es un socket y qué protocolos usa.
- [ ] Los cuatro elementos de la comunicación.
- [ ] Símplex, half duplex y full duplex con un ejemplo de cada.
- [ ] Síncrona, asíncrona e invocación remota: qué hace el emisor en cada una y un ejemplo.
- [ ] Simétrica vs. asimétrica (cliente-servidor) y dónde encaja P2P.

## 1.8 Corrección en los programas concurrentes

Como hemos visto en apartados anteriores, el orden parcial e indeterminismo inherentes a la ejecución de las instrucciones en programas concurrentes complican significativamente la tarea de asegurar la corrección de estos programas, en comparación con los programas secuenciales.

En un programa secuencial, la corrección se centra principalmente en garantizar que el programa realice la tarea deseada y produzca los resultados esperados para unas entradas dadas (cumplimiento de los requisitos funcionales).

Sin embargo, **en un programa concurrente, la corrección no solo implica satisfacer los requisitos funcionales básicos, sino que también requiere cumplir una serie de propiedades adicionales, específicas de la concurrencia**, que garanticen un comportamiento correcto y robusto en un entorno donde múltiples tareas interactúan y compiten por recursos compartidos.

Estas propiedades inherentes a la concurrencia se pueden clasificar en dos categorías principales: las propiedades de seguridad y las propiedades de viveza.

### Propiedades de seguridad

Las propiedades de seguridad en programas concurrentes se refieren a **garantías que deben cumplirse para evitar que el programa entre en estados incorrectos**, inconsistentes o peligrosos.

En esencia, las propiedades de seguridad **especifican "lo que no debe ocurrir"** en un programa concurrente para asegurar su correcto funcionamiento y evitar resultados erróneos o comportamientos inesperados. Estas propiedades se centran en prevenir situaciones indeseables y garantizar la integridad y consistencia del sistema en presencia de concurrencia.

Algunas de las propiedades de seguridad más importantes en programación concurrente son:

#### Exclusión mutua

Exclusión mutua

![](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/242057/mod_resource/content/10/files/exclusion_mutua.jpg)

Exclusión mutua

Como ya hemos analizado en apartados anteriores, la exclusión mutua es una propiedad de seguridad fundamental que **garantiza que el acceso a ciertos recursos compartidos o secciones críticas del código se realice de forma exclusiva por un único proceso o hilo a la vez**.

Hay recursos en el sistema (variables compartidas, estructuras de datos, dispositivos de E/S, etc.) que deben ser accedidos en exclusión mutua para evitar condiciones de carrera y asegurar la integridad de los datos.

Tal y como hemos visto anteriormente, la exclusión mutua garantiza que si un proceso adquiere el derecho de acceso exclusivo al recurso (entra en la sección crítica), el resto de los procesos que intenten acceder al mismo recurso deberán esperar a que el proceso actual libere el recurso (salga de la sección crítica) para poder acceder a él.

Esto es esencial para evitar conflictos y asegurar la consistencia e integridad de los datos cuando múltiples procesos intentan acceder o modificar recursos compartidos simultáneamente. Sin la exclusión mutua, el acceso concurrente no controlado a recursos compartidos podría llevar a resultados incorrectos, corrupción de datos, y comportamientos impredecibles del programa.

Para implementar y hacer cumplir la exclusión mutua, se utilizan diversos **mecanismos de sincronización** que permiten que un proceso obtenga acceso exclusivo a la sección crítica y al recurso protegido. Algunos de los mecanismos más comunes y fundamentales para implementar la exclusión mutua son: mutexes, semáforos y monitores.

Un **mutex** (_Mutual Exclusion Lock_, cerrojo de exclusión mutua) es un **objeto de sincronización binario (puede estar en dos estados: "bloqueado" o "desbloqueado") que permite que un solo hilo o proceso tenga acceso a un recurso protegido en un momento dado.**

Cuando un hilo desea acceder a la sección crítica protegida por un mutex, debe intentar adquirir o bloquear el mutex. Si el mutex está actualmente desbloqueado, el hilo lo adquiere, lo pone en estado "bloqueado" y puede acceder a la sección crítica. Si el mutex ya está en uso o bloqueado por otro hilo, el hilo solicitante se bloquea y se pone en espera hasta que el hilo que actualmente posee el mutex lo libere o desbloquee. Una vez que el hilo ha terminado de acceder a la sección crítica, debe liberar o desbloquear el mutex, permitiendo que otro hilo en espera pueda adquirirlo y acceder a la sección crítica.

Los mutexes son una de las primitivas de sincronización más básicas y ampliamente utilizadas para implementar la exclusión mutua.

Un **semáforo** es una **variable entera no negativa que se utiliza para controlar el acceso a uno o más recursos compartidos**. Un semáforo puede ser **binario** (en cuyo caso actúa de forma similar a un mutex, permitiendo el acceso exclusivo a un recurso) **o general** (permitiendo un **número específico de accesos simultáneos** a un recurso compartido).

Un semáforo se manipula mediante dos operaciones atómicas: _acquire_ (o _wait_ o P) y _release_ (o _signal_ o V). La operación de **_acquire_ (adquirir) intenta disminuir el valor del semáforo en 1. Si el valor del semáforo es mayor que cero, la operación tiene éxito, el valor se decrementa y el proceso puede continuar. Si el valor del semáforo es cero, significa que no hay recursos disponibles o que se ha alcanzado el límite de accesos simultáneos, por lo que el proceso se bloquea y se pone en espera hasta que el valor del semáforo sea mayor que cero. La operación de _release_ (liberar) aumenta el valor del semáforo en 1**, indicando que un recurso ha sido liberado o que un acceso simultáneo ha terminado.

Los semáforos son una primitiva de sincronización más general que los mutexes, y pueden utilizarse para implementar exclusión mutua, pero también para controlar el acceso a un número limitado de recursos y para la sincronización condicional.

Un **monitor** es una **abstracción de programación de alto nivel que facilita la sincronización y la exclusión mutua** en programas concurrentes. Un monitor es similar a un objeto en programación orientada a objetos, que encapsula un recurso compartido (o un conjunto de recursos relacionados) junto con los métodos o procedimientos que acceden a ese recurso.

La característica principal de un monitor es que **garantiza la exclusión mutua** en la ejecución de sus métodos: solo un hilo puede estar ejecutando un método del monitor en un momento dado. Además de la exclusión mutua implícita, los monitores también suelen **proporcionar mecanismos para la gestión de condiciones de sincronización**, permitiendo que un hilo espere dentro del monitor a que se cumpla una determinada condición antes de continuar con su ejecución, y que otros hilos puedan señalizar o notificar a los hilos en espera cuando la condición se cumple.

De esta manera, los monitores combinan en una única abstracción la exclusión mutua y la sincronización condicional, simplificando la programación concurrente y reduciendo la probabilidad de errores de sincronización.

En lenguajes como Java, los monitores se implementan de forma implícita utilizando la palabra clave `synchronized` y los métodos `wait()`, `notify()` y `notifyAll()` de los objetos.

Estudiaremos estos mecanismos de sincronización con mayor detalle más adelante.

#### Condición de sincronización

Condición de sincronización

![](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/242057/mod_resource/content/10/files/wait.gif)

Condición de sincronización

Como vimos en el apartado anterior, en muchas situaciones de programación concurrente, la simple exclusión mutua no es suficiente para lograr la coordinación adecuada entre procesos o hilos. Existen condiciones de sincronización que deben cumplirse para que un proceso pueda avanzar en su ejecución.

Hay situaciones en las que **un proceso debe esperar a que ocurra un determinado evento o a que se cumpla una cierta condición para poder seguir ejecutándose de forma segura y correcta**. Cuando esto ocurre, es fundamental garantizar que el proceso no prosiga con su ejecución hasta que la condición de sincronización se produzca o se cumpla. De lo contrario, el resultado del programa puede ser incorrecto, inconsistente o imprevisible.

Por ejemplo, consideremos el caso de un proceso consumidor que necesita leer un dato de un buffer compartido que está actualmente vacío. En esta situación, el proceso consumidor debe esperar (suspender su ejecución) hasta que otro proceso (productor) llene el buffer con datos antes de poder continuar con la lectura. Si el proceso consumidor intentara leer del buffer vacío sin esperar, obtendría un error o un dato inválido.

Antes de que un proceso intente verificar si un recurso está disponible o si se cumple una condición de sincronización, es crucial que se asegure de que no hay otros procesos accediendo o modificando el recurso al mismo tiempo, para evitar condiciones de carrera y lecturas inconsistentes. Por lo tanto, **el acceso a la variable o al recurso que se utiliza para verificar la condición de sincronización suele ser necesario que se haga bajo exclusión mutua**. Es decir, el proceso debe adquirir un mecanismo de exclusión mutua (como un mutex o un monitor) antes de evaluar la condición de sincronización.

Sin embargo, c**uando un proceso se encuentra esperando a que se cumpla una condición de sincronización, es crucial que salga de la sección crítica y libere el mecanismo de exclusión mutua que había adquirido**. Si el proceso se quedara dentro de la sección crítica mientras espera, estaría bloqueando el acceso al recurso protegido para otros procesos, incluyendo aquellos procesos que podrían ser los responsables de hacer que se cumpla la condición de sincronización que el proceso en espera está esperando. Esto podría llevar a un interbloqueo o deadlock, como ya vimos en el problema del productor-consumidor.

Por lo tanto, los mecanismos de sincronización para condiciones de sincronización **deben permitir que un proceso se suspenda liberando la exclusión mutua, y que pueda ser despertado o notificado cuando la condición se cumple**.

#### Interbloqueo pasivo (deadlock)

Deadlock

![](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/242057/mod_resource/content/10/files/deadlock.jpeg)

Deadlock

El interbloqueo pasivo (o simplemente _deadlock_ o abrazo mortal) es una de las situaciones más graves y problemáticas en programación concurrente. Se produce una situación de interbloqueo pasivo cuando un **conjunto de dos o más procesos o hilos se encuentran bloqueados indefinidamente, esperando mutuamente a que otro proceso del mismo conjunto libere un recurso que necesitan para poder continuar con su ejecución**.

En un _deadlock_, todos los procesos involucrados están **suspendidos, esperando en una condición de sincronización a un evento que nunca se producirá, ya que los recursos que necesitan solo pueden ser liberados por otros procesos que también están bloqueados esperando recursos**.

Un ejemplo clásico de deadlock es la **espera circular** de recursos: la tarea 1 obtiene en exclusión mutua el recurso A, y se bloquea esperando a obtener el recurso B, mientras que simultáneamente, la tarea 2 obtiene en exclusión mutua el recurso B, y se bloquea esperando a obtener el recurso A. En esta situación, ninguna de las tareas puede avanzar, ya que la condición necesaria para que alguna de ellas termine de ejecutar su cometido (obtener el recurso que le falta) nunca va a darse, y ambas tareas terminarán suspendidas indefinidamente, provocando que el programa se quede "colgado" o bloqueado.

Así, en general, un interbloqueo se produce cuando un proceso retiene uno o más recursos que ya ha adquirido, y al mismo tiempo solicita uno o más recursos adicionales que están siendo retenidos por otros procesos, sin liberar los recursos que ya posee. En estas circunstancias, se puede formar una cadena o ciclo de dependencias de recursos que lleva al interbloqueo.

El científico Edsger Dijkstra describió el _deadlock_ como "el abrazo mortal", ilustrando la situación en la que dos personas se abrazan tan fuerte que se impiden mutuamente moverse o separarse.

El científico E.G. Coffman definió las cuatro condiciones necesarias que deben darse simultáneamente en un sistema para que se produzca un interbloqueo. Si alguna de estas condiciones no se cumple, el interbloqueo no puede ocurrir:

- **Exclusión mutua**: Al menos un recurso debe ser accesible en exclusión mutua, es decir, solo un proceso puede utilizar el recurso a la vez. Si los recursos pudieran ser compartidos simultáneamente por múltiples procesos, no habría necesidad de esperar y no podría producirse un interbloqueo.
- **Retención y espera** (_Hold and Wait_): Un proceso debe retener al menos un recurso que ya ha obtenido, mientras espera a obtener uno o más recursos adicionales que están siendo retenidos por otros procesos. Si un proceso tuviera que solicitar y obtener todos los recursos que necesita de una vez antes de comenzar a ejecutarse, o si tuviera que liberar todos los recursos que posee antes de solicitar nuevos recursos, esta condición no se cumpliría y se evitaría el interbloqueo.
- **No apropiación** (_No Preemption_): Los recursos que un proceso ha obtenido en exclusión mutua solo pueden ser liberados voluntariamente por el propio proceso que los ha adquirido, después de que haya completado su tarea. **El sistema operativo no puede forzar a un proceso a liberar un recurso que ya posee para asignárselo a otro proceso que lo necesite**. Si el sistema operativo pudiera apropiarse de los recursos de un proceso y reasignarlos a otro, esta condición no se cumpliría y se podría evitar el interbloqueo.
- **Espera circular** (_Circular Wait_): Debe existir una cadena circular de dos o más procesos, donde cada proceso está esperando un recurso que está siendo retenido por el siguiente proceso en la cadena. Por ejemplo, proceso P1 espera recurso R1, que está retenido por P2; P2 espera R2, retenido por P3; ... ; Pn espera Rn, retenido por P1. Si no existiera esta dependencia circular, no se produciría el interbloqueo.

Para prevenir o evitar el interbloqueo, existen diversas estrategias y técnicas que se centran en romper o evitar alguna de estas cuatro condiciones de Coffman. La estrategia más habitual para prevenir el interbloqueo es analizar los recursos que deben ser obtenidos por las tareas concurrentes, y **establecer un orden de adquisición de los recursos que sea consistente y evite las esperas circulares**. Por ejemplo, se puede imponer un orden jerárquico en la adquisición de recursos, de forma que un proceso solo pueda solicitar un recurso de nivel inferior si ya posee recursos de niveles superiores, y nunca al revés.

Otra alternativa para detectar y resolver interbloqueos es **establecer un tiempo máximo de espera al intentar adquirir un recurso**. Si un proceso no consigue adquirir un recurso en un tiempo determinado, puede liberar todos los recursos que ya había adquirido y reintentar la operación más tarde, rompiendo así la condición de "retención y espera" y evitando el interbloqueo.

También existen técnicas más complejas para detectar interbloqueos una vez que se han producido y recuperarse de ellos, como la **detección de ciclos en grafos de asignación de recursos y la recuperación mediante rollback o reinicio de procesos bloqueados**.

### Propiedades de viveza

Las propiedades de viveza en programas concurrentes se refieren a **garantías de que el programa progresa y avanza en su ejecución, y de que eventualmente terminará realizando la tarea para la que fue diseñado**. En esencia, las propiedades de viveza **especifican "lo que debe ocurrir"** en un programa concurrente para asegurar que no se quede "atascado" o bloqueado indefinidamente, y que pueda completar su ejecución en un tiempo razonable.

Estas propiedades se centran en **prevenir situaciones en las que los procesos, aunque no entren en estados erróneos (seguridad), tampoco son capaces de avanzar** o de realizar un progreso significativo hacia la consecución del objetivo del programa.

Las propiedades de viveza son, en general, muy **dependientes de la política de planificación de procesos o hilos** que se utilice en el sistema operativo o en la máquina virtual de lenguaje de programación (como la JVM).

Las propiedades de viveza son tan importantes como las propiedades de seguridad para asegurar la corrección y la calidad de los programas concurrentes. Un programa concurrente que solo cumple las propiedades de seguridad, pero no las de viveza, podría ser seguro en el sentido de que no produce errores graves o inconsistencias, pero podría ser inútil o inaceptable en la práctica si se queda bloqueado indefinidamente, si tarda demasiado en responder, o si no permite que ciertas tareas progresen de forma adecuada.

Las propiedades de viveza están estrechamente relacionadas con el rendimiento, la eficiencia y la usabilidad de los programas concurrentes. Un buen diseño de un programa concurrente debe buscar un equilibrio adecuado entre las propiedades de seguridad (evitar errores) y las propiedades de viveza (garantizar el progreso y la eficiencia), utilizando mecanismos de sincronización y políticas de planificación que permitan alcanzar ambos objetivos de forma simultánea.

Algunas de las propiedades de viveza más importantes en programación concurrente son:

#### Interbloqueo activo (livelock)

Interbloqueo activo

![](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/242057/mod_resource/content/10/files/live_lock.jpg)

Interbloqueo activo

El interbloqueo activo (livelock) es una situación sutil y problemática en la concurrencia que, a diferencia del deadlock (interbloqueo pasivo), no implica que los procesos estén bloqueados o suspendidos, sino que **están continuamente ejecutándose y cambiando de estado, pero sin realizar ningún progreso efectivo hacia la finalización de su tarea**.

Se produce un interbloqueo activo cuando **varios procesos o hilos se encuentran en un bucle infinito de intentos repetidos y fallidos de acceder a recursos compartidos o de coordinarse entre sí, de forma que ninguno es capaz de avanzar y finalizar su ejecución, aunque técnicamente no estén bloqueados en espera de un evento específico**.

Por ejemplo, imaginemos un escenario en el que la tarea 1 obtiene el recurso A y la tarea 2 obtiene el recurso B. La tarea 1 necesita también el recurso B para continuar, pero como este está siendo usado por la tarea 2, la tarea 1 decide liberar voluntariamente el recurso A que ya poseía, y reintentar la operación más tarde. Simultáneamente, la tarea 2 necesita también el recurso A para continuar, pero como este está siendo (en ese momento) usado por la tarea 1 (o lo estaba justo antes de liberarlo), la tarea 2 decide liberar voluntariamente el recurso B que ya poseía, y reintentar la operación más tarde. Si ambas tareas repiten este comportamiento de forma indefinida, liberando y reintentando continuamente la adquisición de recursos, se produce un livelock: ambas tareas están activas (ejecutándose y cambiando de estado), pero ninguna progresa realmente y ambas quedan atrapadas en un bucle inútil, sin poder completar su cometido.

El livelock se diferencia fundamentalmente del deadlock en el estado de los procesos involucrados: en el deadlock, las tareas están definitivamente suspendidas (no en ejecución), esperando pasivamente a que ocurra un evento que nunca sucederá. En el livelock, en cambio, las tareas están activas (en ejecución o listas para ejecutarse), pero inútilmente ocupadas en un ciclo de reintentos sin progreso.

La detección de los livelock es generalmente mucho más compleja que la detección de los deadlock, ya que no hay un estado de bloqueo claro y observable, sino un patrón de comportamiento ineficiente y repetitivo que puede ser difícil de identificar y diagnosticar. La prevención de los livelock suele requerir un diseño cuidadoso de los algoritmos concurrentes y de las políticas de gestión de recursos, evitando estrategias de "espera activa" o "reintento continuo" que puedan llevar a este tipo de situaciones.

#### Inanición (starvation)

Inanición

![](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/242057/mod_resource/content/10/files/inanicion.jpeg)

Inanición

La inanición (_starvation_) o inanición de recursos es otra propiedad de viveza que se produce **cuando uno o más procesos o hilos se ven indefinidamente privados de acceso a un recurso compartido que necesitan para progresar en su ejecución, a pesar de que el recurso está siendo utilizado por otros procesos y eventualmente se libera**.

Se produce inanición cuando un proceso **nunca o raramente tiene la oportunidad de acceder a un recurso que necesita, ya que el sistema o el algoritmo de planificación de recursos siempre se lo concede a algún otro proceso, de forma sistemática o injusta**.

Para evitar la inanición, se suele aplicar en los algoritmos y mecanismos de sincronización el concepto de **fairness** (justicia o equidad), que implica que cualquier proceso que requiera un recurso debería obtenerlo en algún momento, y no ser indefinidamente postergado o ignorado en favor de otros procesos.

Para garantizar la fairness, los sistemas operativos y las bibliotecas de concurrencia normalmente **tienen en cuenta el momento en el que un proceso realizó la solicitud de un recurso** (antigüedad de la petición), y utilizan políticas de planificación que eviten la discriminación sistemática de ciertos procesos.

Por ejemplo, un algoritmo de planificación de procesos basado únicamente en prioridades estáticas puede producir que los procesos de baja prioridad sufran de inanición, porque siempre haya procesos de mayor prioridad listos para ejecutarse y consumir tiempo de CPU, dejando a los procesos de baja prioridad sin oportunidades de ejecución.

De forma similar, en sistemas donde la planificación es muy dinámica y basada en eventos, un proceso podría ser interrumpido continuamente por la llegada de nuevos eventos o la activación de otros procesos de mayor prioridad, y nunca tener la oportunidad de completar su ejecución o de acceder a los recursos que necesita.

Otros casos que pueden producir inanición están relacionados con la gestión de recursos compartidos y la exclusión mutua. **Un proceso podría causar inanición a otros procesos si mantiene indefinidamente bloqueado un determinado recurso compartido**, por ejemplo, si entra en una sección crítica protegida por exclusión mutua y nunca sale de ella, bien sea por error de programación, por un bucle infinito, o porque se queda bloqueado indefinidamente dentro de la sección crítica esperando por una condición de sincronización que nunca se cumple (aunque en este último caso, podría ser más apropiado hablar de deadlock si la espera es mutua y circular). Este tipo de inanición causada por la retención prolongada de recursos en exclusión mutua puede impedir que otros procesos que también necesitan acceder a ese recurso puedan avanzar en su ejecución.

#### Inversión de prioridad (priority inversion)

Inversión de prioridad

![](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/242057/mod_resource/content/10/files/inversion_prioridad.jpeg)

Inversión de prioridad

La inversión de prioridad es un problema sutil y potencialmente grave en la planificación de tareas en sistemas informáticos, especialmente en sistemas de tiempo real o sistemas críticos donde se deben cumplir estrictos plazos de respuesta.

La inversión de prioridad ocurre **cuando una tarea de baja prioridad retiene o bloquea un recurso compartido que necesita una tarea de alta prioridad, impidiendo que esta última se ejecute o progrese de forma oportuna**. Esto puede llevar a que la tarea de alta prioridad, que se supone que debe tener preferencia en la ejecución, quede bloqueada o retrasada indefinidamente hasta que la tarea de baja prioridad libere el recurso que necesita. La inversión de prioridad viola el principio básico de la planificación por prioridades, donde se espera que las tareas de mayor prioridad siempre tengan preferencia en el acceso a los recursos y en la ejecución.

Por ejemplo, imaginemos un escenario con tres tareas: Tarea A (de alta prioridad), Tarea B (de media prioridad) y Tarea C (de baja prioridad). Supongamos que la Tarea C está utilizando un recurso compartido (por ejemplo, un mutex o un semáforo) que también necesita la Tarea A para continuar su ejecución. Si la Tarea A intenta acceder al recurso y lo encuentra bloqueado por la Tarea C, la Tarea A se bloqueará y entrará en espera. Ahora, si la Tarea B (de prioridad media) se vuelve lista para ejecutarse y tiene mayor prioridad que la Tarea C (que está bloqueando el recurso), el planificador del sistema podría decidir ejecutar la Tarea B en lugar de la Tarea C.

En esta situación, la Tarea A (de alta prioridad) se encuentra indirectamente bloqueada por la Tarea B (de media prioridad), a pesar de que la Tarea B tiene menor prioridad que la Tarea A en términos absolutos. La Tarea A tendrá que esperar a que tanto la Tarea B como la Tarea C terminen de ejecutarse y liberen los recursos necesarios, a pesar de que la Tarea A es la de mayor prioridad de las tres. Se ha producido una inversión de prioridad: una tarea de baja prioridad (C) está, indirectamente, retrasando o impidiendo la ejecución de una tarea de alta prioridad (A) a través de una tarea de prioridad media (B).

Este problema de inversión de prioridad puede ser especialmente crítico en sistemas de tiempo real, donde los retrasos inesperados en la ejecución de tareas de alta prioridad pueden llevar a fallos del sistema o al incumplimiento de plazos críticos.

El problema de la inversión de prioridad puede mitigarse o resolverse mediante técnicas de planificación más avanzadas, como la herencia de prioridad. La **herencia de prioridad** es un **mecanismo que permite que la tarea de baja prioridad** (en este caso, la Tarea C) **que está bloqueando un recurso necesario para una tarea de alta prioridad** (Tarea A), **herede temporalmente la prioridad de la tarea bloqueada de alta prioridad**.

De esta forma, la Tarea C aumenta temporalmente su prioridad al nivel de la Tarea A, lo que hace que el planificador del sistema le dé preferencia en la ejecución sobre otras tareas de prioridad media (como la Tarea B), permitiendo que la Tarea C termine de usar el recurso bloqueado y lo libere lo antes posible, desbloqueando así a la Tarea A y minimizando el tiempo de bloqueo de la tarea de alta prioridad. Una vez que la Tarea C libera el recurso, vuelve a su prioridad original.

### Ejercicios

Ejercicios

1. Explica con tus propias palabras la diferencia entre propiedades de seguridad y propiedades de viveza en programas concurrentes. Pon un ejemplo de una propiedad de seguridad y de una propiedad de viveza. ¿Por qué son importantes ambas categorías de propiedades para asegurar la corrección de un programa concurrente?
2. Define qué es la exclusión mutua. ¿Por qué es necesaria la exclusión mutua en programación concurrente? Cita y describe brevemente tres mecanismos comunes para implementar la exclusión mutua. ¿En qué se diferencian un mutex y un semáforo binario? ¿Y un semáforo contador? ¿Qué ventajas ofrecen los monitores en comparación con los mutexes y semáforos?
3. Explica qué es una condición de sincronización. ¿Por qué es importante esperar a que se cumpla una condición de sincronización antes de que un proceso continúe su ejecución? ¿Qué problema puede surgir si un proceso se queda esperando una condición de sincronización dentro de una sección crítica protegida por exclusión mutua? ¿Cómo se soluciona este problema?
4. Define qué es el interbloqueo pasivo (deadlock). Describe el ejemplo de la "espera circular". ¿Cuáles son las cuatro condiciones de Coffman que deben cumplirse simultáneamente para que se produzca un deadlock? Explica brevemente cada una de estas condiciones. ¿Qué estrategias se pueden utilizar para prevenir o evitar los deadlocks?
5. Diferencia el interbloqueo activo (livelock) del interbloqueo pasivo (deadlock). ¿En qué se parecen y en qué se diferencian ambos problemas? ¿Por qué es más difícil detectar un livelock que un deadlock? Pon un ejemplo de una situación que pueda llevar a un livelock.
6. Define qué es la inanición (starvation). ¿Por qué se produce la inanición? Pon un ejemplo de una situación que pueda llevar a la inanición. ¿Qué significa el concepto de "fairness (justicia)" en relación con la inanición? ¿Cómo se puede evitar la inanición en los algoritmos de planificación y sincronización?
7. Explica qué es la inversión de prioridad (priority inversion). ¿Por qué es un problema en la planificación de tareas por prioridades? Describe el ejemplo de las tres tareas (A, B, C) y cómo se produce la inversión de prioridad en ese escenario. ¿Qué es la "herencia de prioridad" y cómo puede mitigar el problema de la inversión de prioridad? ¿En qué tipo de sistemas es especialmente importante resolver el problema de la inversión de prioridad?
