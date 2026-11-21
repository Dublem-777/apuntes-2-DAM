---
asignatura: PSyP
tema: 4
tipo: ejercicio
estado: completo
fecha: 2026-11-18
tags:
  - DAM/ejercicio
  - DAM/psyp/cerrojos
  - DAM/psyp/sincronizacion
  - DAM/psyp/synchronized
  - DAM/psyp/wait-notify
  - DAM/psyp/interbloqueo
  - DAM/psyp/reentrantlock
  - DAM/psyp/condition
  - DAM/psyp/semaphore
---

# 04 · Ejercicios del Tema 4: Cerrojos

> [!info] Asignatura
> [[DAM/Programacion_de_Servicios_y_Procesos/Indice|Programación de Servicios y Procesos]] · Tema 4 · Cerrojos · [[04 - Cerrojos#4.1 Introducción a los sincronizadores|Apuntes del Tema (4.1)]]
> Ejercicio anterior: [[3.E - Ejercicios del Tema 3]]
> **Ruta fuente:** `/home/dublem/Documentos/Programas_clase/procesos/` (un proyecto IntelliJ por ejercicio: `Tema3_Ejercicio5/` … `Tema3_Ejercicio9/`, `Tema4_Ejercicio6/`, `Tema4_Ejercicio7/`)

> [!note] Numeración y nombres de los proyectos
> Los cinco primeros ejercicios piden leer las entradas 4.1–4.8 de los apuntes, así que son del **Tema 4**, aunque se entregaron seguidos de los del Tema 3 (como *Ejercicio 5* … *Ejercicio 9*). En este boletín van numerados **4.1–4.5**, pero los proyectos conservan su nombre real: el 4.1 es `Tema3_Ejercicio5`, el 4.2 es `Tema3_Ejercicio6`… y el 4.5 es `Tema3_Ejercicio9`. Desde el 4.6 los proyectos ya se llaman como su número en este boletín (`Tema4_Ejercicio6`).

> [!note] Soluciones propias
> Estos ejercicios no tenían proyecto en `Programas_clase/`: los proyectos se crearon para la nota, siguiendo los proyectos de ejemplo de los apuntes.

## Índice de Ejercicios

- [[#Ejercicio 4.1 · Tres hilos lanzan un dado con un marcador compartido]]
- [[#Ejercicio 4.2 · Friegaplatos]]
- [[#Ejercicio 4.3 · Banco con dos cuentas y transferencias atómicas]]
- [[#Ejercicio 4.4 · Empresa de logística con ReentrantLock]]
- [[#Ejercicio 4.5 · Friegaplatos con ReentrantLock y Condition]]
- [[#Ejercicio 4.6 · Supermercado con cola única y semáforos]]
- [[#Ejercicio 4.7 · Marco / Polo con semáforos]]

---

## Ejercicio 4.1 · Tres hilos lanzan un dado con un marcador compartido

> [!question] Enunciado (copiado de Moodle)
> 1. Lee las entradas 4.1 y 4.3.
> 2. Visualiza los vídeos desde el 21 hasta 23 (ambos inclusive) de la lista de vídeos del Tema 4.
> 4. Realiza una aplicación en la que un hilo principal cree 3 hilos secundarios cuyo cometido sea lanzar un dado 10.000 veces e incrementar en una variable compartida Marcador el número de veces que ha salido el número mostrado por el dado. El hilo principal deberá esperar la finalización de los 3 hilos y mostrar por pantalla el mostrador, es decir cuantas veces ha salido cada número. Además deberá mostrar una línea final con la suma de todas las veces. Ejemplo de salida por pantalla:
>
> ```text
> Número 1: 2000 veces
> Número 2: 8000 veces
> Número 3: 4000 veces
> Número 4: 6000 veces
> Número 5: 5000 veces
> Número 6: 5000 veces
> Total de veces: 2000 + 8000 + 4000 + 6000 + 5000 + 5000 = 30000
> ```

> [!info] Proyecto
> **Proyecto IntelliJ:** `Tema3_Ejercicio5` · entregado como `Ejercicio 5 - DanielMadridMerida.zip`
> **Ruta fuente:** `/home/dublem/Documentos/Programas_clase/procesos/Tema3_Ejercicio5/src/`
> **Apuntes:** [[04 - Cerrojos#4.1 Introducción a los sincronizadores]], [[04 - Cerrojos#4.3 Cerrojo intrínseco]], [[03 - Gestión de hilos#3.7 Esperar la finalización de un hilo]], [[03 - Gestión de hilos#3.3 La interfaz Runnable]] y [[01 - Programación concurrente#1.6 Sincronización]].

> [!note] Materia del Tema 4
> El enunciado remite a las entradas **4.1** ([[04 - Cerrojos#4.1 Introducción a los sincronizadores|introducción a los sincronizadores]]) y **4.3** ([[04 - Cerrojos#4.3 Cerrojo intrínseco|cerrojo intrínseco]]). El ejercicio se resolvió antes de tener esos apuntes, con lo visto en [[01 - Programación concurrente#3. Exclusión mutua y sección crítica|1.6 → Exclusión mutua y sección crítica]]: el método `synchronized` de `Scoreboard` es lo mismo que el [[04 - Cerrojos#Proyecto SynchronizedMethod|Proyecto SynchronizedMethod]] de los apuntes.

### Punto de partida: el ejercicio 3.4 al revés

- **Lanzar 3 hilos y esperarlos** es lo mismo que en el [[3.E - Ejercicios del Tema 3#Ejercicio 3.4 · Suma de una matriz con un hilo por fila|ejercicio 3.4]]: un array de `Thread`, un bucle de `start()` y otro de `join()` ([[03 - Gestión de hilos#5. Proyecto Join|3.7 → Proyecto Join]]).
- **La diferencia está en el resultado.** En el 3.4 cada hilo guardaba su suma en **su propio** atributo y no compartían nada. Aquí los 3 hilos escriben en **el mismo** objeto (`Scoreboard`): es la comunicación por objetos compartidos de [[03 - Gestión de hilos#8.1 A través de objetos compartidos en memoria|3.1 → Objetos compartidos en memoria]].
- **Escribir varios hilos en la misma variable** provoca una condición de carrera ([[01 - Programación concurrente#3.1 Por qué fallan las condiciones 1ª y 2ª: escrituras no atómicas|1.6 → Escrituras no atómicas]]). Para evitarla, el incremento se convierte en una **sección crítica** con `synchronized`.

> [!example] Analogía
> Tres personas tiran un dado y apuntan cada tirada en **la misma pizarra**, donde hay un rotulador. Si dos van a la vez a cambiar el "500" del número 3, las dos leen 500, las dos escriben 501 y una tirada se pierde. `synchronized` es la regla de "solo escribe quien tiene el rotulador": los demás esperan su turno. El encargado (`main`) espera a que los tres digan "he terminado" (`join()`) y entonces lee la pizarra.

### Clases y métodos introducidos

| Elemento | Para qué se usa aquí | Apuntes |
|---|---|---|
| Objeto compartido `Scoreboard` | El "Marcador": un único objeto que reciben los 3 hilos en el constructor | [[03 - Gestión de hilos#8.1 A través de objetos compartidos en memoria\|3.1 → Objetos compartidos]] |
| `int[] counts` de 6 posiciones | Cuántas veces ha salido cada cara; la cara `n` va en la posición `n - 1` | [[Programación basica/Tema 4/4.2 Arrays multidimensionales#7. Utilización del bucle for\|Arrays → Bucle for]] |
| `public synchronized void increment(int face)` | Solo un hilo a la vez puede incrementar: no se pierden lanzamientos | [[01 - Programación concurrente#3.3 Exclusión mutua y mutex\|1.6 → Exclusión mutua y mutex]] · [[01 - Programación concurrente#6. Monitor\|1.6 → Monitor]] |
| `random.nextInt(6) + 1` | Simular el dado (de 1 a 6) | [[Programación basica/Tema 1/1.3 Iniciación a la Programación Orientada a Objetos#11. Números aleatorios\|POO → Números aleatorios]] |
| `StringBuilder` | Montar la línea `5050 + 5029 + … ` del total | — |
| `thread.join()` | Esperar a los 3 lanzadores antes de mostrar el marcador | [[03 - Gestión de hilos#2. Esperar la finalización de un hilo\|3.7 → Esperar la finalización]] |

### Código fuente (`Tema3_Ejercicio5/src/Scoreboard.java`)

```java
// Marcador compartido por todos los lanzadores: cuántas veces ha salido cada cara del dado
public class Scoreboard {

    private static final int FACES = 6;

    private final int[] counts = new int[FACES];

    // synchronized: solo un hilo a la vez puede incrementar, así no se pierden lanzamientos
    public synchronized void increment(int face) {
        counts[face - 1]++;
    }

    public int getFaces() {
        return FACES;
    }

    public int getCount(int face) {
        return counts[face - 1];
    }

    // Muestra cuántas veces ha salido cada número y la línea final con la suma
    public void show() {
        StringBuilder sumLine = new StringBuilder();
        int total = 0;
        for (int face = 1; face <= FACES; face++) {
            System.out.printf("Número %d: %d veces\n", face, getCount(face));
            if (face > 1) {
                sumLine.append(" + ");
            }
            sumLine.append(getCount(face));
            total += getCount(face);
        }
        System.out.printf("Total de veces: %s = %d\n", sumLine, total);
    }

}
```

### Código fuente (`Tema3_Ejercicio5/src/DiceRoller.java`)

```java
import java.util.Random;

// Tarea que lanza un dado muchas veces y apunta cada resultado en el marcador compartido
public class DiceRoller implements Runnable {

    private final Scoreboard scoreboard;
    private final int rolls;
    private final Random random = new Random();

    public DiceRoller(Scoreboard scoreboard, int rolls) {
        this.scoreboard = scoreboard;
        this.rolls = rolls;
    }

    @Override
    public void run() {
        for (int i = 0; i < rolls; i++) {
            int face = random.nextInt(scoreboard.getFaces()) + 1; // de 1 a 6
            scoreboard.increment(face);
        }
        System.out.printf("%s: %d lanzamientos terminados\n", Thread.currentThread().getName(), rolls);
    }

}
```

### Código fuente (`Tema3_Ejercicio5/src/Main.java`)

```java
public class Main {

    private static final int THREADS = 3;
    private static final int ROLLS = 10_000;

    public static void main(String[] args) throws InterruptedException {
        // Un único marcador compartido por los 3 hilos
        Scoreboard scoreboard = new Scoreboard();

        Thread[] threads = new Thread[THREADS];
        for (int i = 0; i < THREADS; i++) {
            threads[i] = new Thread(new DiceRoller(scoreboard, ROLLS), "Lanzador-" + i);
            threads[i].start();
        }

        // Esperar a que terminen todos los lanzadores antes de leer el marcador
        for (int i = 0; i < THREADS; i++) {
            threads[i].join();
        }

        scoreboard.show();
    }

}
```

### Explicación paso a paso

**`Scoreboard`, el marcador compartido**

1. **Un objeto, no una variable suelta.** El "Marcador" del enunciado es una clase con un array `counts` de 6 posiciones. Así los hilos no tocan el array directamente: tienen que pasar por `increment()`, y ahí es donde se controla el acceso.
2. **Cara `n` → posición `n - 1`.** El dado va de 1 a 6 y el array de 0 a 5; la resta se hace dentro de la clase para que quien la usa piense en caras, no en índices.
3. **`synchronized` en `increment()`.** `counts[face - 1]++` parece una instrucción, pero son tres: **leer** el valor, **sumar 1** y **guardar**. Si dos hilos leen a la vez el mismo valor, los dos guardan lo mismo y un lanzamiento se pierde. Un método `synchronized` usa el cerrojo del propio objeto (`scoreboard`): mientras un hilo está dentro, los otros dos esperan en estado _bloqueado_. Es exactamente el **monitor** de [[01 - Programación concurrente#6. Monitor|1.6 → Monitor]]: datos privados a los que solo se accede por métodos con exclusión mutua.
4. **`getCount()` y `show()` no son `synchronized`.** Solo los llama `main` **después** de los `join()`, cuando ya no queda ningún hilo escribiendo. Además, `join()` garantiza que `main` ve los valores finales.
5. **La línea del total.** `show()` recorre las 6 caras, imprime cada una y va añadiendo su número a un `StringBuilder` con `" + "` delante (salvo la primera). Al final imprime `Total de veces: … = total`.

**`DiceRoller`, el lanzador**

1. **`implements Runnable` y recibe el marcador en el constructor.** Los 3 lanzadores reciben **la misma referencia**, así que escriben todos en el mismo objeto: eso es lo que hace que la variable sea compartida.
2. **Un `Random` por lanzador.** Cada tarea tiene su propio generador, así que los hilos no compiten por él. (Compartir un `Random` también funcionaría, pero sería más lento: ver [[03 - Gestión de hilos#8. ThreadLocalRandom|3.12 → ThreadLocalRandom]]).
3. **El bucle.** 10.000 veces: sacar un número de 1 a 6 (`nextInt(6)` da de 0 a 5, `+ 1` lo pasa a 1–6) y apuntarlo con `increment()`.
4. **Mensaje al terminar.** No lo pide el enunciado; sirve para ver que los lanzadores acaban en cualquier orden.

**`Main`, el hilo principal**

1. **Un solo `Scoreboard`.** Se crea fuera del bucle y se pasa a los 3 `DiceRoller`. Si se creara uno dentro del bucle, cada hilo tendría su marcador y no habría nada compartido.
2. **Crear y arrancar.** Cada hilo recibe su tarea y un nombre (`Lanzador-0`…) y se arranca con `start()`.
3. **Los `join()`.** El principal se bloquea hasta que terminan los tres. Sin ellos, `show()` leería el marcador a medias y el total saldría menor de 30000.
4. **Mostrar.** `scoreboard.show()` imprime el resultado con el formato del enunciado.

> [!warning] Error típico: olvidar `synchronized`
> Sin `synchronized`, el programa compila y funciona "casi" bien, pero el total no llega a 30000. Salida real de tres ejecuciones con `synchronized` quitado:
> ```text
> Total de veces: 4666 + 4965 + 4872 + 4842 + 4802 + 4813 = 28960
> Total de veces: 4697 + 4920 + 4892 + 4777 + 4900 + 4729 = 28915
> Total de veces: 4677 + 4932 + 4928 + 4790 + 4854 + 4740 = 28921
> ```
> Se pierden unos 1000 lanzamientos, y cada vez una cantidad distinta: es un error **no determinista**, de los más difíciles de detectar.

### Compilación y ejecución

Desde IntelliJ: abrir la carpeta `Tema3_Ejercicio5` y ejecutar `Main`. Desde terminal:

```bash
cd src
javac Main.java Scoreboard.java DiceRoller.java
java Main
```

#### Ejemplo

Salida real:

```text
Lanzador-1: 10000 lanzamientos terminados
Lanzador-2: 10000 lanzamientos terminados
Lanzador-0: 10000 lanzamientos terminados
Número 1: 5050 veces
Número 2: 5029 veces
Número 3: 5000 veces
Número 4: 4920 veces
Número 5: 5104 veces
Número 6: 4897 veces
Total de veces: 5050 + 5029 + 5000 + 4920 + 5104 + 4897 = 30000
```

> [!tip] Comprobación
> - **El total es siempre 30000** (3 hilos × 10.000 lanzamientos), en todas las ejecuciones.
> - **Cada número sale unas 5000 veces** (30000 / 6): el dado es equilibrado, así que los valores rondan 5000 pero cambian en cada ejecución.
> - **Los lanzadores terminan en cualquier orden** (aquí el 1 antes que el 0), pero el resultado no cambia porque el principal espera a los tres.
> - Prueba a quitar `synchronized`: el total baja de 30000 (ver el aviso de arriba).

---

## Ejercicio 4.2 · Friegaplatos

> [!question] Enunciado (copiado de Moodle · autor: Pedro Joya Máñez)
> 1. Lee la entrada 4.6.
> 2. Visualiza los vídeos desde el 27 hasta el 30 (ambos inclusive) de la lista de vídeos del Tema 4.
> 3. Realiza la aplicación "Friegaplatos" cuyo enunciado se describe en el documento adjunto. (Se entrega por GitHub Classroom.)
>
> Un grupo de amigos se ha reunido en una casa rural para celebrar el cumpleaños de uno de ellos. Tras finalizar la cena, tres de los amigos se ofrecen voluntarios para fregar los platos de la misma.
>
> El primero de los amigos, conocido como **Fregador**, es el encargado de coger uno a uno cada plato que está sucio y de fregarlo, colocando el plato limpio en una bandeja de platos limpios, mostrando un mensaje informativo acerca de ello. Para fregar cada plato el Fregador tardará un valor aleatorio entre 4 y 8 segundos.
>
> El segundo de los amigos, conocido como **Secador**, coge uno a uno los platos de la bandeja de platos limpios y lo seca, tras lo que lo sitúa en otra bandeja, esta vez de platos secos, mostrando un mensaje informativo acerca de ello. En secar un plato el secador tarda un valor aleatorio entre 1 y 3 segundos.
>
> El tercer amigo, conocido como **Organizador**, coge uno a uno los platos de la bandeja de platos secos y los coloca en la alacena, mostrando un mensaje informativo acerca de ello. En colocar cada plato en la alacena el organizador tarda un valor aleatorio entre 1 y 2 segundos.
>
> Cada plato, representado por la clase `Plato`, tiene un número de serie entero.
>
> Simula el funcionamiento de la cadena de fregado descrita anteriormente, de manera que los amigos sean representados por hilos de ejecución del programa. Establece los siguientes nombres a los hilos: `"fregador"`, `"secador"` y `"organizador"`.
>
> Ten en cuenta que es posible que un amigo deba esperar a que haya algún plato en la bandeja correspondiente porque el amigo que debe ponerlo en ella es lento.
>
> Los mensajes informativos deben incluir siempre la hora, minuto y segundo actual, el nombre del hilo (amigo) que ha realizado la tarea, qué tarea ha realizado y el número de serie del plato sobre el que se ha realizado la tarea.
>
> El que celebra el cumpleaños (representado por el hilo principal), transcurridos 60 segundos, indicará al resto de amigos que dejen de hacer lo que están haciendo en la cocina porque va a soplar las velas de la tarta de cumpleaños. Cuando los amigos hayan finalizado, el que celebra el cumpleaños mostrará por pantalla la frase "Cumpleaños feliz".

> [!info] Proyecto
> **Proyecto IntelliJ:** `Tema3_Ejercicio6` · entregado como `Ejercicio 6 - DanielMadridMerida.zip` (y en el repositorio de GitHub Classroom)
> **Ruta fuente:** `/home/dublem/Documentos/Programas_clase/procesos/Tema3_Ejercicio6/src/`
> **Apuntes:** [[04 - Cerrojos#4.6 Condiciones y wait/notify]], [[01 - Programación concurrente#1.6 Sincronización]] (condición de sincronización y monitor), [[03 - Gestión de hilos#3.5 Interrumpir un hilo]] y [[03 - Gestión de hilos#3.7 Esperar la finalización de un hilo]].

> [!note] Materia del Tema 4
> El enunciado remite a la entrada **4.6** ([[04 - Cerrojos#4.6 Condiciones y wait/notify|condiciones y wait/notify]]). La bandeja es el esqueleto de monitor de [[01 - Programación concurrente#6. Monitor|1.6 → Monitor]] (`synchronized` + `wait()` + `notifyAll()`), el mismo que el [[04 - Cerrojos#Proyecto WaitNotify|Proyecto WaitNotify]] de los apuntes. La clase `Plato` conserva el nombre que **impone el enunciado**, igual que se hace en el ejercicio 4.4. El resto de nombres va en inglés, como en los demás ejercicios.

### Punto de partida: productor-consumidor en cadena

- **Cada bandeja es un buffer productor-consumidor** ([[01 - Programación concurrente#5.1 Productor-Consumidor|1.6 → Productor-Consumidor]]): el fregador **produce** platos limpios que el secador **consume**; el secador produce platos secos que consume el organizador.
- **"Un amigo debe esperar a que haya algún plato"** es la **condición de sincronización** "bandeja no vacía" ([[01 - Programación concurrente#5. Condición de sincronización|1.6 → Condición de sincronización]]). Con solo `synchronized` (ejercicio 4.1) no basta: hay que poder **esperar soltando el cerrojo**, y eso lo hace `wait()`.
- **Fregador → secador → organizador** es el patrón **línea de ensamblado** de [[03 - Gestión de hilos#9.3 Patrón línea de ensamblado (Pipeline)|3.1 → Pipeline]]: cada etapa es un hilo y las bandejas son los buffers intermedios. La etapa más lenta (fregar, 4–8 s) marca el ritmo de toda la cadena.
- **"Dejad lo que estáis haciendo"** es `interrupt()`. Tanto `sleep()` como `wait()` son métodos bloqueantes, así que lanzan `InterruptedException` aunque el amigo esté esperando un plato ([[03 - Gestión de hilos#5. Interrupción y métodos bloqueantes|3.5 → Interrupción y métodos bloqueantes]]).

> [!example] Analogía
> Entre cada dos amigos hay una bandeja. El secador mira la de platos limpios: si está vacía, **se sienta a esperar** (`wait()`) y deja la bandeja libre para que el fregador pueda dejar platos (no se queda agarrándola). Cuando el fregador deja un plato, **da una voz** (`notifyAll()`): "¡hay plato!". El secador se levanta, comprueba que de verdad hay plato (`while`) y lo coge. A los 60 s el cumpleañero grita "¡a soplar las velas!" (`interrupt()`): quien esté fregando o esperando lo deja al momento.

### Clases y métodos introducidos

| Elemento | Para qué se usa aquí | Apuntes |
|---|---|---|
| `Plato` | El plato, con su número de serie | — |
| `Tray` (monitor) | Bandeja compartida: `put()` y `take()` son `synchronized` | [[01 - Programación concurrente#6. Monitor\|1.6 → Monitor]] |
| `while (plates.isEmpty()) wait();` | Esperar a que haya plato **soltando el cerrojo** | [[01 - Programación concurrente#5. Condición de sincronización\|1.6 → Condición de sincronización]] |
| `notifyAll()` | Despertar a quien espera en esa bandeja al dejar un plato | [[01 - Programación concurrente#6. Monitor\|1.6 → Monitor]] |
| `Queue<Plato>` / `LinkedList` | Los platos salen en el orden en que entraron (FIFO) | — |
| Una sola clase `Friend` con parámetros | Los tres amigos hacen lo mismo: coger, tardar y dejar | [[03 - Gestión de hilos#2. Creación de un hilo que ejecute un Runnable\|3.3 → Hilo con Runnable]] |
| `new Thread(tarea, "fregador")` | Nombres de los hilos que pide el enunciado | [[03 - Gestión de hilos#3. Acceso desde el Runnable al hilo\|3.3 → Acceso al hilo]] |
| `random.nextInt(max - min + 1) + min` | Tiempo aleatorio entre `min` y `max` segundos | [[Programación basica/Tema 1/1.3 Iniciación a la Programación Orientada a Objetos#11. Números aleatorios\|POO → Números aleatorios]] |
| `LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"))` | Hora, minuto y segundo de cada mensaje | — |
| `TimeUnit.SECONDS.sleep(...)` | El tiempo que tarda cada tarea, y los 60 s de la fiesta | [[03 - Gestión de hilos#2. Dormir un hilo\|3.6 → Dormir un hilo]] |
| `interrupt()` + `join()` | Mandar parar a los tres y esperar a que acaben | [[03 - Gestión de hilos#2. Mecanismo de interrupción\|3.5 → Mecanismo de interrupción]] · [[03 - Gestión de hilos#2. Esperar la finalización de un hilo\|3.7 → join()]] |

### Código fuente (`Tema3_Ejercicio6/src/Plato.java`)

```java
// Plato de la cena, identificado por su número de serie
public class Plato {

    private final int serialNumber;

    public Plato(int serialNumber) {
        this.serialNumber = serialNumber;
    }

    public int getSerialNumber() {
        return serialNumber;
    }

}
```

### Código fuente (`Tema3_Ejercicio6/src/Tray.java`)

```java
import java.util.LinkedList;
import java.util.Queue;

// Bandeja compartida entre dos amigos (monitor): uno deja platos y otro los coge
public class Tray {

    private final Queue<Plato> plates = new LinkedList<>();

    // Deja un plato y avisa a quien esté esperando a que haya alguno
    public synchronized void put(Plato plate) {
        plates.add(plate);
        notifyAll();
    }

    // Coge un plato; si la bandeja está vacía, espera (liberando el cerrojo) a que alguien deje uno
    public synchronized Plato take() throws InterruptedException {
        while (plates.isEmpty()) {
            wait();
        }
        return plates.remove();
    }

}
```

### Código fuente (`Tema3_Ejercicio6/src/Friend.java`)

```java
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;
import java.util.concurrent.TimeUnit;

// Amigo de la cadena de fregado: coge un plato de una bandeja, hace su tarea y lo deja en la siguiente
public class Friend implements Runnable {

    private static final DateTimeFormatter TIME_FORMAT = DateTimeFormatter.ofPattern("HH:mm:ss");

    private final String task;
    private final Tray source;
    private final Tray destination;
    private final int minSeconds;
    private final int maxSeconds;
    private final Random random = new Random();

    public Friend(String task, Tray source, Tray destination, int minSeconds, int maxSeconds) {
        this.task = task;
        this.source = source;
        this.destination = destination;
        this.minSeconds = minSeconds;
        this.maxSeconds = maxSeconds;
    }

    @Override
    public void run() {
        // Plato que tiene en las manos (null mientras espera uno)
        Plato plate = null;
        try {
            while (!Thread.currentThread().isInterrupted()) {
                plate = source.take();
                // Tiempo aleatorio entre minSeconds y maxSeconds (ambos incluidos)
                TimeUnit.SECONDS.sleep(random.nextInt(maxSeconds - minSeconds + 1) + minSeconds);
                destination.put(plate);
                showMessage(String.format("ha %s el plato %d", task, plate.getSerialNumber()));
                plate = null;
            }
        } catch (InterruptedException e) {
            // Interrumpido mientras trabajaba en un plato o mientras esperaba uno: deja lo que estaba haciendo
            if (plate != null) {
                showMessage(String.format("deja a medias el plato %d", plate.getSerialNumber()));
            } else {
                showMessage("deja de esperar platos");
            }
        }
    }

    // Mensaje con la hora actual y el nombre del hilo (amigo)
    private void showMessage(String message) {
        System.out.printf("%s - %s %s\n", LocalTime.now().format(TIME_FORMAT),
                Thread.currentThread().getName(), message);
    }

}
```

### Código fuente (`Tema3_Ejercicio6/src/Main.java`)

```java
import java.util.concurrent.TimeUnit;

public class Main {

    private static final int DIRTY_PLATES = 20;
    private static final int PARTY_SECONDS = 60;

    public static void main(String[] args) throws InterruptedException {
        // Las cuatro bandejas de la cadena: sucios → limpios → secos → alacena
        Tray dirtyTray = new Tray();
        Tray cleanTray = new Tray();
        Tray dryTray = new Tray();
        Tray cupboard = new Tray();
        for (int i = 1; i <= DIRTY_PLATES; i++) {
            dirtyTray.put(new Plato(i));
        }

        Thread[] friends = {
                new Thread(new Friend("fregado", dirtyTray, cleanTray, 4, 8), "fregador"),
                new Thread(new Friend("secado", cleanTray, dryTray, 1, 3), "secador"),
                new Thread(new Friend("colocado en la alacena", dryTray, cupboard, 1, 2), "organizador")
        };
        for (Thread friend : friends) {
            friend.start();
        }

        // El que cumple años espera 60 segundos y avisa de que va a soplar las velas
        TimeUnit.SECONDS.sleep(PARTY_SECONDS);
        System.out.println("¡Dejad lo que estáis haciendo, que voy a soplar las velas!");
        for (Thread friend : friends) {
            friend.interrupt();
        }

        // Esperar a que todos los amigos hayan terminado
        for (Thread friend : friends) {
            friend.join();
        }
        System.out.println("Cumpleaños feliz");
    }

}
```

### Explicación paso a paso

**`Plato`, el plato**

1. Solo guarda su **número de serie** (`final`, porque un plato no cambia de número) y lo devuelve con un getter. Es la clase `Plato` del enunciado.

**`Tray`, la bandeja (el monitor)**

1. **Una cola de platos.** `Queue<Plato>` con `LinkedList`: `add()` mete al final y `remove()` saca del principio, así los platos salen en el mismo orden en que entraron.
2. **`put()` es `synchronized` y llama a `notifyAll()`.** Deja el plato y despierta a **todos** los hilos que estén en `wait()` sobre esta bandeja. En cada bandeja solo espera un amigo, pero `notifyAll()` es la opción segura que usa el esqueleto del 1.6.
3. **`take()` espera con `wait()` si la bandeja está vacía.** Esto es lo nuevo respecto al ejercicio 4.1. `wait()`:
   - **suelta el cerrojo** de la bandeja, para que el amigo anterior pueda entrar en `put()` y dejar un plato. Si se quedara esperando con el cerrojo (por ejemplo, con un bucle vacío), el otro nunca podría dejar el plato: **interbloqueo**.
   - **suspende el hilo sin gastar CPU** hasta que alguien haga `notifyAll()`.
   - al despertar, **vuelve a coger el cerrojo** antes de seguir.
4. **`while` y no `if`.** Al despertar, el hilo vuelve a comprobar que hay plato. Un hilo puede despertarse sin que la condición se cumpla (por ejemplo, si otro se adelanta a coger el plato), así que la regla es: **`wait()` siempre dentro de un `while`**.
5. **`wait()` solo puede llamarse dentro de `synchronized`.** Fuera, Java lanza `IllegalMonitorStateException`, porque el hilo tiene que tener el cerrojo para poder soltarlo.
6. **`take()` declara `throws InterruptedException`.** `wait()` es bloqueante: si interrumpen al amigo mientras espera, sale con la excepción. Así el organizador puede parar aunque esté esperando un plato que no llega.

**`Friend`, el amigo**

1. **Una clase para los tres amigos.** Fregador, secador y organizador hacen exactamente lo mismo: **coger** un plato de una bandeja, **tardar** un tiempo aleatorio y **dejarlo** en la siguiente. Solo cambian el nombre de la tarea, las bandejas y los tiempos, así que van como atributos del constructor en vez de escribir tres clases casi iguales.
2. **La alacena también es una `Tray`.** El organizador deja los platos en `cupboard`, así su código es igual que el de los otros dos.
3. **El bucle de `run()`.** Mientras no le interrumpan: `take()` (espera si no hay plato), `sleep()` del tiempo de la tarea, `put()` en la bandeja siguiente y mensaje. El mensaje se muestra **después** de dejar el plato, cuando la tarea ya está hecha.
4. **Tiempo aleatorio.** `random.nextInt(max - min + 1)` da de 0 a `max - min`; al sumar `min` queda entre `min` y `max`. Por ejemplo, el fregador: `nextInt(5) + 4` → de 4 a 8.
5. **El `catch` está fuera del `while`.** Da igual dónde le pille la interrupción (en `take()` esperando o en `sleep()` trabajando): salta la excepción, sale del bucle, muestra su mensaje y `run()` termina, así que el hilo acaba. No hace falta restaurar el _flag_ con `interrupt()` porque el hilo termina justo después.
6. **La variable `plate` va fuera del `try`.** Así el `catch` puede ver si el amigo tenía un plato en las manos. Vale `null` mientras espera en `take()`, apunta al plato mientras trabaja y vuelve a `null` al dejarlo. Con ella, el mensaje de parada dice **qué plato** se queda a medias ("deja a medias el plato 9") o que estaba esperando ("deja de esperar platos"). El enunciado pide que los mensajes lleven **siempre** el número de serie del plato con el que se ha hecho la tarea.
7. **`showMessage()`.** Formatea la hora con `HH:mm:ss` y pone el nombre del hilo con `Thread.currentThread().getName()`. Así cada mensaje lleva la hora, el amigo, la tarea y el plato, que es lo que pide el enunciado.

**`Main`, el que cumple años**

1. **Cuatro bandejas.** Sucios → limpios → secos → alacena. La de sucios se llena al principio con 20 platos (del 1 al 20). Son más de los que da tiempo a fregar en 60 s (como mucho 15, a 4 s cada uno), así que el fregador nunca se queda sin trabajo.
2. **Cada amigo se une a su par de bandejas.** La bandeja de **destino** de uno es la de **origen** del siguiente: así se forma la cadena.
3. **Nombres de los hilos.** El segundo parámetro de `new Thread(...)` es el nombre que pide el enunciado.
4. **Los 60 segundos.** El principal duerme 60 s mientras los amigos trabajan.
5. **`interrupt()` a los tres.** Es el "dejad lo que estáis haciendo". No los para a la fuerza: les activa el _flag_ y, como están en `sleep()` o en `wait()`, les salta `InterruptedException` al momento.
6. **`join()` a los tres y "Cumpleaños feliz".** El principal espera a que los tres hayan salido de `run()`, y solo entonces muestra la frase. Sin los `join()`, "Cumpleaños feliz" podría salir antes que los mensajes de parada de los amigos.

> [!warning] Errores típicos con `wait()`
> - **`if` en lugar de `while`**: si el hilo despierta y no hay plato, `remove()` lanza `NoSuchElementException`.
> - **Llamar a `wait()` fuera de `synchronized`**: `IllegalMonitorStateException`.
> - **Olvidar `notifyAll()` en `put()`**: el secador se queda dormido para siempre aunque la bandeja se llene, y solo despierta con la interrupción final.
> - **Esperar con un bucle vacío** (`while (plates.isEmpty()) { }`) dentro del `synchronized`: no suelta el cerrojo, el fregador no puede dejar plato y la cadena se bloquea (interbloqueo), además de gastar CPU.

### Compilación y ejecución

Desde IntelliJ: abrir la carpeta `Tema3_Ejercicio6` y ejecutar `Main`. Desde terminal:

```bash
cd src
javac Main.java Plato.java Tray.java Friend.java
java Main
```

#### Ejemplo

Salida real (60 segundos):

```text
17:11:33 - fregador ha fregado el plato 1
17:11:35 - secador ha secado el plato 1
17:11:37 - organizador ha colocado en la alacena el plato 1
17:11:41 - fregador ha fregado el plato 2
17:11:42 - secador ha secado el plato 2
17:11:44 - organizador ha colocado en la alacena el plato 2
17:11:48 - fregador ha fregado el plato 3
17:11:49 - secador ha secado el plato 3
17:11:51 - organizador ha colocado en la alacena el plato 3
...
17:12:18 - fregador ha fregado el plato 7
17:12:20 - secador ha secado el plato 7
17:12:21 - organizador ha colocado en la alacena el plato 7
17:12:22 - fregador ha fregado el plato 8
17:12:25 - secador ha secado el plato 8
¡Dejad lo que estáis haciendo, que voy a soplar las velas!
17:12:26 - secador deja de esperar platos
17:12:26 - fregador deja a medias el plato 9
17:12:26 - organizador deja a medias el plato 8
Cumpleaños feliz
```

> [!tip] Comprobación
> - **Secador y organizador esperan al fregador.** Fregar (4–8 s) es más lento que secar (1–3 s) y colocar (1–2 s), así que esos dos pasan casi todo el tiempo en `wait()`. Por eso los mensajes salen en tríos ordenados: cada plato recorre la cadena antes de que se friegue el siguiente.
> - **Los platos nunca se adelantan.** El plato N siempre se friega, luego se seca y luego se coloca, en ese orden.
> - **A los 60 s paran los tres**, estén trabajando o esperando, y cada uno dice cómo lo ha dejado. El fregador estaba con el plato 9 y el organizador con el 8 (que el secador acababa de dejarle): los dos se quedan a medias. El secador no tenía plato y estaba en `wait()`.
> - **"Cumpleaños feliz" sale lo último**, gracias a los `join()`.
> - Prueba a cambiar el tiempo de fregado a 1–1 s: entonces se acumulan platos en la bandeja de limpios y el secador ya no espera.

---

## Ejercicio 4.3 · Banco con dos cuentas y transferencias atómicas

> [!question] Enunciado (copiado de Moodle)
> Diseña un sistema bancario concurrente con dos cuentas (A y B), cada una con un saldo inicial, y múltiples hilos (cajeros) que realizan tres tipos de operaciones de forma aleatoria:
> - Ingreso en una cuenta,
> - Retiro de dinero de una cuenta y
> - Transferencia desde una cuenta a otra.
>
> La principal tarea es garantizar la integridad de las cuentas: la operación de transferencia debe ejecutarse de forma atómica para mantener la invariante de que toda transferencia es un movimiento de suma cero dentro del sistema. Además las operaciones de ingreso y de retiro de una cuenta deben mantener la integridad de la cuenta correspondiente.
>
> Para lograr esto, debe utilizar bloques `synchronized`, teniendo en cuenta que:
> - A la hora de realizar una transferencia, siempre se debe obtener el cerrojo de la cuenta con el menor id y luego el de la otra cuenta, para evitar el deadlock.
> - Si la cuenta de origen no tiene saldo suficiente no se puede realizar la transferencia.
> - En cada transferencia se debe realizar una operación de auditoría que escriba por pantalla la transferencia realizada (simulando que se escribe en un archivo), y cuya duración se debe simular como que tarda 50ms, por lo que deberá considerarse si debe realizarse con o sin los cerrojos adquiridos.

> [!info] Proyecto
> **Proyecto IntelliJ:** `Tema3_Ejercicio7` · entregado como `Ejercicio 7 - DanielMadridMerida.zip`
> **Ruta fuente:** `/home/dublem/Documentos/Programas_clase/procesos/Tema3_Ejercicio7/src/`
> **Apuntes:** [[04 - Cerrojos#4.3 Cerrojo intrínseco]] (sentencias `synchronized`), [[01 - Programación concurrente#1.6 Sincronización]] (sección crítica y exclusión mutua), [[01 - Programación concurrente#1.8 Corrección en los programas concurrentes]] (interbloqueo) y [[03 - Gestión de hilos#3.7 Esperar la finalización de un hilo]].

> [!note] Materia del Tema 4
> Los bloques `synchronized` y el **cerrojo intrínseco** se explican en [[04 - Cerrojos#Sentencias synchronized|4.3 → Sentencias synchronized]] (y el [[04 - Cerrojos#Proyecto SynchronizedStatement|Proyecto SynchronizedStatement]]). Aquí se usa lo mismo que en los ejercicios 4.1 y 4.2, pero con **bloques** (`synchronized (objeto) { … }`) en vez de métodos, porque una transferencia necesita **dos** cerrojos a la vez. Los saldos son `int` (euros enteros) y el retiro tampoco se permite sin saldo suficiente, para que ninguna cuenta quede en negativo: el enunciado no dice nada de esto último.

### Punto de partida: del 4.1 a dos cerrojos

- **Ingreso y retiro** son como el `increment()` del [[#Ejercicio 4.1 · Tres hilos lanzan un dado con un marcador compartido|ejercicio 4.1]]: una sección crítica sobre **una** cuenta, protegida con su propio cerrojo.
- **La transferencia toca dos cuentas** y tiene que ser **atómica**: o se mueve el dinero de las dos o de ninguna, y nadie puede ver el momento intermedio en el que el dinero ya ha salido de A pero aún no ha llegado a B. Por eso necesita los cerrojos de **las dos** cuentas a la vez.
- **Dos cerrojos traen el riesgo de interbloqueo** ([[01 - Programación concurrente#1.8 Corrección en los programas concurrentes]], *Interbloqueo pasivo*). Si el cajero 1 transfiere de A a B (coge A y espera B) y a la vez el cajero 2 transfiere de B a A (coge B y espera A), los dos esperan para siempre. La solución del enunciado es **pedir siempre los cerrojos en el mismo orden** (primero el id menor).
- **Esperar a los cajeros y comprobar el resultado** es el patrón del [[3.E - Ejercicios del Tema 3#Ejercicio 3.4 · Suma de una matriz con un hilo por fila|ejercicio 3.4]]: cada cajero guarda en atributos cuánto ha ingresado y retirado, y el principal lo lee tras los `join()`.

> [!example] Analogía
> Cada cuenta es un cajón con llave. Para ingresar o retirar basta con la llave de **ese** cajón. Para pasar dinero de un cajón a otro hay que tener **las dos** llaves, para que nadie abra un cajón a mitad de la operación. Si cada empleado coge primero "la llave de su cajón de origen", dos empleados pueden quedarse con una llave cada uno, esperando la del otro para siempre. La regla "coge siempre primero la llave con el número más bajo" lo evita: quien tenga la llave 1 acabará consiguiendo la 2. Y el papeleo de la auditoría (50 ms) se hace **después de devolver las llaves**, para no tener a todo el mundo esperando.

### Clases y métodos introducidos

| Elemento | Para qué se usa aquí | Apuntes |
|---|---|---|
| `synchronized (this) { … }` en `Account` | Ingreso, retiro y consulta de saldo con exclusión mutua sobre **esa** cuenta | [[01 - Programación concurrente#3.2 Sección crítica\|1.6 → Sección crítica]] |
| Comprobar + restar en el mismo bloque | Que nadie cambie el saldo entre la comprobación y el retiro | [[01 - Programación concurrente#3.1 Por qué fallan las condiciones 1ª y 2ª: escrituras no atómicas\|1.6 → Escrituras no atómicas]] |
| `synchronized (first) { synchronized (second) { … } }` | Transferencia atómica con los dos cerrojos | [[01 - Programación concurrente#3.3 Exclusión mutua y mutex\|1.6 → Exclusión mutua y mutex]] |
| `first` = cuenta con menor id | Orden fijo de los cerrojos: evita el interbloqueo | [[01 - Programación concurrente#1.8 Corrección en los programas concurrentes]] |
| Cerrojo reentrante | `transfer()` ya tiene el cerrojo de `from` y llama a `from.withdraw()`, que vuelve a pedirlo, sin bloquearse | [[04 - Cerrojos#Cerrojo intrínseco\|4.3 → Cerrojo intrínseco]] |
| Auditoría fuera de los cerrojos | No tener bloqueadas las cuentas 50 ms | [[03 - Gestión de hilos#2. Dormir un hilo\|3.6 → Dormir un hilo]] |
| `Account... accounts` (varargs) | Pasar las cuentas al constructor de `Bank` | — |
| `switch` con `->` | Elegir una de las 3 operaciones al azar | — |
| Atributos `deposited` / `withdrawn` + `join()` | Comprobar al final que el dinero cuadra | [[03 - Gestión de hilos#5. Cómo "retornar" un valor desde un Runnable\|3.3 → Cómo "retornar" un valor]] |

### Código fuente (`Tema3_Ejercicio7/src/Account.java`)

```java
// Cuenta bancaria: su propio objeto hace de cerrojo para proteger el saldo
public class Account {

    private final int id;
    private final String name;
    private int balance;

    public Account(int id, String name, int balance) {
        this.id = id;
        this.name = name;
        this.balance = balance;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getBalance() {
        synchronized (this) {
            return balance;
        }
    }

    public void deposit(int amount) {
        synchronized (this) {
            balance += amount;
        }
    }

    // Comprobar y restar dentro del mismo bloque: así nadie cambia el saldo entre medias
    public boolean withdraw(int amount) {
        synchronized (this) {
            if (balance < amount) {
                return false;
            }
            balance -= amount;
            return true;
        }
    }

}
```

### Código fuente (`Tema3_Ejercicio7/src/Bank.java`)

```java
import java.util.concurrent.TimeUnit;

// Banco con las dos cuentas; se encarga de las transferencias atómicas y de su auditoría
public class Bank {

    private static final int AUDIT_MILLIS = 50;

    private final Account[] accounts;

    public Bank(Account... accounts) {
        this.accounts = accounts;
    }

    public Account getAccount(int index) {
        return accounts[index];
    }

    public int getAccountCount() {
        return accounts.length;
    }

    public boolean transfer(Account from, Account to, int amount) throws InterruptedException {
        // Siempre se bloquea primero la cuenta con menor id: todos los hilos piden los cerrojos
        // en el mismo orden y no puede haber interbloqueo
        Account first = from.getId() < to.getId() ? from : to;
        Account second = first == from ? to : from;

        String record;
        synchronized (first) {
            synchronized (second) {
                // Con las dos cuentas bloqueadas, nadie ve el dinero "a medio camino"
                if (!from.withdraw(amount)) {
                    return false;
                }
                to.deposit(amount);
                record = String.format("%d € de %s a %s (saldos: %s = %d €, %s = %d €)", amount,
                        from.getName(), to.getName(), from.getName(), from.getBalance(),
                        to.getName(), to.getBalance());
            }
        }
        // La auditoría se hace sin los cerrojos: tarda 50 ms y no toca los saldos
        audit(record);
        return true;
    }

    // Simula que se escribe la transferencia en un archivo de auditoría
    private void audit(String record) throws InterruptedException {
        TimeUnit.MILLISECONDS.sleep(AUDIT_MILLIS);
        System.out.printf("[AUDITORÍA] %s: transferencia de %s\n", Thread.currentThread().getName(), record);
    }

    // Suma de los saldos con las dos cuentas bloqueadas (mismo orden que en transfer)
    public int getTotalBalance() {
        synchronized (accounts[0]) {
            synchronized (accounts[1]) {
                return accounts[0].getBalance() + accounts[1].getBalance();
            }
        }
    }

}
```

### Código fuente (`Tema3_Ejercicio7/src/Teller.java`)

```java
import java.util.Random;

// Cajero: hace operaciones aleatorias (ingreso, retiro o transferencia) sobre las cuentas del banco
public class Teller implements Runnable {

    private static final int MAX_AMOUNT = 500;

    private final Bank bank;
    private final int operations;
    private final Random random = new Random();
    // Dinero que este cajero ha metido y sacado del banco, para comprobar el saldo final
    private int deposited;
    private int withdrawn;

    public Teller(Bank bank, int operations) {
        this.bank = bank;
        this.operations = operations;
    }

    @Override
    public void run() {
        String name = Thread.currentThread().getName();
        try {
            for (int i = 0; i < operations; i++) {
                int amount = random.nextInt(MAX_AMOUNT) + 1; // de 1 a 500 €
                int index = random.nextInt(bank.getAccountCount());
                Account account = bank.getAccount(index);
                switch (random.nextInt(3)) {
                    case 0 -> {
                        account.deposit(amount);
                        deposited += amount;
                        System.out.printf("%s: ingreso de %d € en %s\n", name, amount, account.getName());
                    }
                    case 1 -> {
                        if (account.withdraw(amount)) {
                            withdrawn += amount;
                            System.out.printf("%s: retiro de %d € de %s\n", name, amount, account.getName());
                        } else {
                            System.out.printf("%s: retiro de %d € de %s rechazado (saldo insuficiente)\n",
                                    name, amount, account.getName());
                        }
                    }
                    default -> {
                        // La otra cuenta es el destino
                        Account to = bank.getAccount((index + 1) % bank.getAccountCount());
                        if (!bank.transfer(account, to, amount)) {
                            System.out.printf("%s: transferencia de %d € de %s a %s rechazada (saldo insuficiente)\n",
                                    name, amount, account.getName(), to.getName());
                        }
                    }
                }
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    // Solo son fiables cuando el hilo ha terminado (join)
    public int getDeposited() {
        return deposited;
    }

    public int getWithdrawn() {
        return withdrawn;
    }

}
```

### Código fuente (`Tema3_Ejercicio7/src/Main.java`)

```java
public class Main {

    private static final int TELLERS = 4;
    private static final int OPERATIONS = 5;
    private static final int INITIAL_BALANCE = 1000;

    public static void main(String[] args) throws InterruptedException {
        Bank bank = new Bank(new Account(1, "A", INITIAL_BALANCE), new Account(2, "B", INITIAL_BALANCE));
        int initialTotal = bank.getTotalBalance();
        System.out.printf("Saldo inicial: A = %d €, B = %d €, total = %d €\n",
                bank.getAccount(0).getBalance(), bank.getAccount(1).getBalance(), initialTotal);

        Teller[] tellers = new Teller[TELLERS];
        Thread[] threads = new Thread[TELLERS];
        for (int i = 0; i < TELLERS; i++) {
            tellers[i] = new Teller(bank, OPERATIONS);
            threads[i] = new Thread(tellers[i], "Cajero-" + i);
            threads[i].start();
        }

        // Esperar a todos los cajeros antes de comprobar los saldos
        int deposited = 0;
        int withdrawn = 0;
        for (int i = 0; i < TELLERS; i++) {
            threads[i].join();
            deposited += tellers[i].getDeposited();
            withdrawn += tellers[i].getWithdrawn();
        }

        // Las transferencias suman cero: el total solo cambia por los ingresos y los retiros
        int expectedTotal = initialTotal + deposited - withdrawn;
        int finalTotal = bank.getTotalBalance();
        System.out.printf("Saldo final: A = %d €, B = %d €, total = %d €\n",
                bank.getAccount(0).getBalance(), bank.getAccount(1).getBalance(), finalTotal);
        System.out.printf("Esperado: %d + %d (ingresos) - %d (retiros) = %d €\n",
                initialTotal, deposited, withdrawn, expectedTotal);
        if (finalTotal == expectedTotal) {
            System.out.println("Integridad correcta: las cuentas cuadran");
        } else {
            System.out.println("Error: las cuentas no cuadran");
        }
    }

}
```

### Explicación paso a paso

**`Account`, la cuenta**

1. **El cerrojo es la propia cuenta.** Todos los bloques usan `synchronized (this)`: mientras un hilo está dentro de un bloque de la cuenta A, ningún otro puede entrar en **ningún** bloque de A. Las cuentas A y B tienen cerrojos distintos, así que un ingreso en A y otro en B sí pueden ir a la vez.
2. **`deposit()`.** `balance += amount` son tres pasos (leer, sumar, guardar), igual que el `counts[i]++` del ejercicio 4.1: sin el bloque se perderían ingresos.
3. **`withdraw()` comprueba y resta en el mismo bloque.** Si la comprobación (`balance < amount`) estuviera fuera, dos cajeros podrían ver a la vez "hay 300 €", retirar 200 € cada uno y dejar la cuenta en −100 €. Devuelve `false` si no hay saldo, así quien llama sabe si se ha hecho.
4. **`getBalance()` también va sincronizado.** Así la lectura ve siempre el último valor guardado, y no un valor intermedio ni uno viejo ([[01 - Programación concurrente#4. El problema de la visibilidad de datos|1.6 → Visibilidad de datos]]).

**`Bank`, la transferencia**

1. **Ordenar las cuentas por id.** `first` es la de menor id y `second` la otra, **da igual cuál sea el origen**. Transferir de A a B y de B a A piden los cerrojos en el mismo orden (A y luego B), así que nunca puede pasar que un hilo tenga B y espere A mientras otro tiene A y espera B.
2. **Dos bloques anidados.** Dentro del segundo, el hilo tiene **las dos cuentas** para él solo. Ahí se hace todo: comprobar el saldo, retirar del origen e ingresar en el destino. Ningún otro hilo puede ver el dinero "a medio camino" ni tocar ninguna de las dos cuentas mientras tanto. Eso hace la transferencia **atómica**, y el total del banco no cambia (suma cero).
3. **Reutilizar `withdraw()` y `deposit()`: el cerrojo es reentrante.** Dentro de los bloques se llama a `from.withdraw()`, que hace `synchronized (this)` sobre una cuenta cuyo cerrojo **ya tiene** el propio hilo. Java lo permite: un hilo puede volver a entrar en un cerrojo que ya es suyo sin bloquearse a sí mismo. Así no se repite el código del ingreso y el retiro.
4. **Sin saldo, `return false`.** Si `withdraw()` falla, se sale del método **antes** de ingresar nada. Al salir de los bloques, los cerrojos se sueltan solos, también con `return` o con una excepción.
5. **El registro se prepara dentro y la auditoría se hace fuera.** El texto (`record`) se monta con los cerrojos puestos, para que los saldos que muestra sean los de justo después de la transferencia. La auditoría (50 ms) se hace **después de soltar los cerrojos**:
   - No toca los saldos, así que no necesita los cerrojos.
   - Si se hiciera dentro, cada transferencia dejaría las **dos** cuentas bloqueadas 50 ms y los demás cajeros se quedarían esperando: el banco iría casi en serie.
   - La contrapartida es que las líneas de auditoría pueden salir en un orden distinto del de las transferencias. Si hiciera falta un orden exacto, se podría numerar cada registro dentro de los cerrojos.
6. **`getTotalBalance()`.** Bloquea las dos cuentas (en el mismo orden, A y luego B) para sumar los saldos de un mismo instante. Se usa para el total inicial y el final.

**`Teller`, el cajero**

1. **Operación al azar.** Para cada una de sus operaciones elige un importe de 1 a 500 €, una cuenta y un tipo (`nextInt(3)`: 0 = ingreso, 1 = retiro, 2 = transferencia).
2. **Transferencia a "la otra" cuenta.** `(index + 1) % 2` da 1 si `index` es 0 y 0 si es 1, así que el destino nunca es la misma cuenta que el origen.
3. **Lleva la cuenta de su dinero.** `deposited` y `withdrawn` solo suman lo que **de verdad** se ha hecho (un retiro rechazado no cuenta). Las transferencias no se apuntan porque no meten ni sacan dinero del banco.
4. **El `catch`.** La auditoría usa `sleep()`, que puede lanzar `InterruptedException`. Aquí nadie interrumpe a los cajeros, pero se restaura el _flag_ como en el ejercicio 3.3.

**`Main`, la comprobación de integridad**

1. **Dos cuentas de 1000 €**, con ids 1 (A) y 2 (B).
2. **4 cajeros con 5 operaciones cada uno**, con un array de tareas y otro de hilos (igual que en el ejercicio 3.4).
3. **`join()` y sumar.** Tras esperar a cada cajero se suman sus ingresos y retiros.
4. **La invariante.** Como las transferencias suman cero, el total final tiene que ser *inicial + ingresos − retiros*. Si alguna operación no fuera atómica, no cuadraría.

> [!warning] Errores típicos
> - **Bloquear primero el origen** (`synchronized (from) { synchronized (to) { … } }`): una transferencia A→B y otra B→A a la vez se bloquean para siempre (**deadlock**). Con muchos cajeros, el programa se cuelga tarde o temprano.
> - **Comprobar el saldo fuera del cerrojo**: dos retiros a la vez pueden dejar la cuenta en negativo.
> - **Hacer la auditoría dentro de los cerrojos**: funciona, pero cada transferencia tiene las dos cuentas paradas 50 ms y se pierde casi toda la concurrencia.
> - **Retirar con un cerrojo y luego ingresar con otro, por separado**: entre los dos pasos el dinero "desaparece" y otro hilo podría ver un total incorrecto.

### Compilación y ejecución

Desde IntelliJ: abrir la carpeta `Tema3_Ejercicio7` y ejecutar `Main`. Desde terminal:

```bash
cd src
javac Main.java Account.java Bank.java Teller.java
java Main
```

#### Ejemplo

Salida real:

```text
Saldo inicial: A = 1000 €, B = 1000 €, total = 2000 €
Cajero-0: retiro de 145 € de B
Cajero-1: ingreso de 126 € en B
Cajero-2: ingreso de 42 € en A
Cajero-2: ingreso de 229 € en B
Cajero-2: retiro de 431 € de B
Cajero-2: retiro de 33 € de A
Cajero-2: ingreso de 367 € en B
Cajero-3: ingreso de 372 € en B
Cajero-3: retiro de 496 € de B
Cajero-3: ingreso de 277 € en B
Cajero-3: retiro de 156 € de B
Cajero-3: retiro de 238 € de B
[AUDITORÍA] Cajero-1: transferencia de 177 € de A a B (saldos: A = 385 €, B = 2010 €)
[AUDITORÍA] Cajero-0: transferencia de 480 € de A a B (saldos: A = 562 €, B = 1461 €)
Cajero-1: retiro de 86 € de B
Cajero-0: ingreso de 22 € en B
Cajero-1: retiro de 373 € de B
Cajero-1: retiro de 1 € de A
Cajero-0: ingreso de 377 € en B
Cajero-0: ingreso de 146 € en A
Saldo final: A = 497 €, B = 1502 €, total = 1999 €
Esperado: 2000 + 1958 (ingresos) - 1959 (retiros) = 1999 €
Integridad correcta: las cuentas cuadran
```

> [!tip] Comprobación
> - **Las cuentas cuadran**: 2000 + 1958 − 1959 = 1999 €, que es la suma de A y B al final.
> - **Las auditorías salen "desordenadas"**: la del Cajero-1 (A = 385 €) aparece antes que la del Cajero-0 (A = 562 €), aunque por los saldos se ve que la del Cajero-0 se hizo primero. Es la consecuencia de auditar sin los cerrojos: el Cajero-0 soltó las cuentas, el Cajero-1 hizo su transferencia y su `sleep(50)` terminó antes.
> - **Mientras los dos cajeros auditaban (50 ms), el Cajero-2 y el Cajero-3 hicieron todas sus operaciones**: si la auditoría tuviera los cerrojos, habrían tenido que esperar.
> - **Prueba de estrés** (copia temporal del proyecto con 20 cajeros, 200 operaciones cada uno y auditoría de 0 ms): en 3 ejecuciones seguidas, las cuentas cuadran y el programa termina, sin interbloqueos.
> - Prueba a cambiar el orden de los cerrojos por `synchronized (from) { synchronized (to) {` con muchos cajeros: el programa acaba colgándose.

---

## Ejercicio 4.4 · Empresa de logística con ReentrantLock

> [!question] Enunciado (copiado de Moodle)
> Somos una empresa de logística que disponemos de una serie de trabajadores (la mayoría de ellos camioneros, pero también los hay mecánicos y empleados de almacén). La empresa dispone de una serie de camiones y una serie de bahías de carga.
>
> Diseñar y codificar una solución concurrente en Java utilizando hilos y la clase `ReentrantLock` para gestionar el acceso a dichos recursos: Camiones y Bahías de Carga. El objetivo principal es evitar el deadlock en operaciones que requieren ambos recursos, permitiendo también operaciones de adquisición individual de ellos.
>
> Para ello debes crear una clase llamada `Central`, que debe contener las listas de recursos (`camionesDisponibles` y `bahiasDisponibles`). En la clase deberás implementar los siguientes métodos:
> - `intentarTransportar()`: El propósito de este método es tratar de adquirir simultáneamente un camión y una bahía, sacándolos de la lista de camiones disponibles y de bahías disponibles, y realizar la carga del camión. Una vez finalizado el transporte (que se simulará con un tiempo), se deberán liberar ambos recursos, agregándolos a la lista de disponibles. Si se pudiera adquirir el camión, pero no la bahía de carga, entonces, se deberá liberar el camión, agregándolo a la lista de disponibles, ya que no es posible realizar el transporte. El método retornará un booleano indicativo de si se ha podido o no realizar el transporte.
> - `repararCamion()`: El propósito de este método es adquirir un camión para realizar su reparación, sacándolo de la lista de camiones disponibles, de manera que tras realizarse la reparación simulando un tiempo determinado, se libere el camión, agregándolo a la lista de camiones disponibles.
> - `realizarInventarioBahia()`: El propósito de este método es adquirir una bahía para realizar un inventario de los productos que se encuentran en ella, sacándola de la lista de bahías disponibles, de manera que tras realizarse el inventario simulando un tiempo determinado, se libere la bahía, agregándola a la lista de bahías disponibles.
>
> Por otro lado, crear la clase `TerminalLogistica` que simulará un equipo de trabajo que realiza 10 operaciones, donde cada una de ellas puede ser aleatoriamente de `intentarTransportar`, de `repararCamion`, o de `realizarInventarioBahia`. Si se intentó un transporte, y no fue posible llevarlo a cabo, se deberá esperar un tiempo aleatorio entre 100 y 500 ms para realizar la siguiente operación.
>
> El hilo principal deberá crear cuatro hilos correspondientes a cuatro terminales logísticas. Cada terminal tendrá su propio nombre, que deberá ser mostrado por pantalla en cada mensaje que se muestre en relación a una operación que está realizando o ha intentado realizar dicha terminal.

> [!info] Proyecto
> **Proyecto IntelliJ:** `Tema3_Ejercicio8` · entregado como `Ejercicio 8 - DanielMadridMerida.zip`
> **Ruta fuente:** `/home/dublem/Documentos/Programas_clase/procesos/Tema3_Ejercicio8/src/`
> **Apuntes:** [[04 - Cerrojos#4.7 La interfaz Lock]] (`ReentrantLock`), [[01 - Programación concurrente#1.6 Sincronización]] (exclusión mutua), [[01 - Programación concurrente#1.8 Corrección en los programas concurrentes]] (interbloqueo) y [[03 - Gestión de hilos#3.7 Esperar la finalización de un hilo]].

> [!note] Materia del Tema 4 y nombres en español
> `ReentrantLock` es de la entrada **4.7** ([[04 - Cerrojos#4.7 La interfaz Lock|La interfaz Lock]] · [[04 - Cerrojos#Proyecto ReentrantLock|Proyecto ReentrantLock]]). Hace lo mismo que el cerrojo de `synchronized` de los ejercicios 4.1–4.3, pero con `lock()` y `unlock()` explícitos.
>
> Los nombres que **impone el enunciado** (`Central`, `TerminalLogistica`, `camionesDisponibles`, `bahiasDisponibles`, `intentarTransportar()`, `repararCamion()`, `realizarInventarioBahia()`) se han dejado en español, porque así se corrige. El resto va en inglés, como en los demás ejercicios (`Truck`, `LoadingBay`, `takeTruck()`...).
>
> El enunciado no dice qué hacer si `repararCamion()` o `realizarInventarioBahia()` no encuentran recurso. Aquí cancelan la operación y devuelven `false`, igual que el transporte, y solo el transporte fallido espera 100–500 ms. Tampoco da los tiempos: transporte 500–1000 ms, reparación 300–600 ms e inventario 200–400 ms. La empresa tiene 3 camiones y 2 bahías, pocos a propósito para que haya competencia.

### Punto de partida: del 4.3 a "si no puedo coger los dos, no me quedo con ninguno"

- **El riesgo de interbloqueo es el mismo que en el [[#Ejercicio 4.3 · Banco con dos cuentas y transferencias atómicas|ejercicio 4.3]]:** una operación que necesita **dos** recursos. Si una terminal se queda con el último camión **esperando** una bahía, y otra terminal que tiene la bahía necesita un camión, las dos esperan para siempre. El interbloqueo necesita **retener y esperar** ([[01 - Programación concurrente#1.8 Corrección en los programas concurrentes]], *Interbloqueo pasivo*).
- **La solución del enunciado rompe "retener y esperar":** si se consigue el camión pero no la bahía, **se devuelve el camión** y se cancela el transporte. Nadie espera nunca con un recurso en la mano, así que el interbloqueo es imposible. En el 4.3, en cambio, se rompía la **espera circular** ordenando los cerrojos.
- **Los cerrojos protegen las listas, no el trabajo.** Cada lista (`camionesDisponibles`, `bahiasDisponibles`) es un recurso compartido. Un `ArrayList` no está preparado para varios hilos, así que sacar o meter un elemento es una sección crítica ([[01 - Programación concurrente#3.2 Sección crítica|1.6 → Sección crítica]]). El cerrojo se tiene **solo el instante de sacar o meter**. Durante el transporte o la reparación, el camión ya no está en la lista: es de esa terminal y nadie más puede cogerlo.
- **Las 4 terminales con su nombre y sus `join()`** son el patrón de siempre ([[03 - Gestión de hilos#5. Proyecto Join|3.7 → Proyecto Join]]).

> [!example] Analogía
> La central es una ventanilla con dos tablones: uno de llaves de camiones y otro de bahías. Para coger o devolver una llave hay que pasar por la ventanilla, y solo atiende a uno a la vez (`lock()`/`unlock()`), pero el trámite es instantáneo. Un camionero coge una llave de camión, mira el tablón de bahías y, si está vacío, **no se queda plantado con la llave**: la devuelve, se va a dar una vuelta (100–500 ms) y vuelve a intentarlo más tarde. El mecánico solo necesita una llave de camión, y el del almacén una de bahía.

### Clases y métodos introducidos

| Elemento | Para qué se usa aquí | Apuntes |
|---|---|---|
| `ReentrantLock` | Un cerrojo explícito por lista de recursos | [[01 - Programación concurrente#3.3 Exclusión mutua y mutex\|1.6 → Exclusión mutua y mutex]] · [[04 - Cerrojos#4.7 La interfaz Lock\|4.7 → Lock]] |
| `lock.lock(); try { … } finally { lock.unlock(); }` | Sección crítica que suelta el cerrojo pase lo que pase | [[04 - Cerrojos#ReentrantLock\|4.7 → ReentrantLock]] |
| `takeTruck()` / `takeBay()` devuelven `null` | Coger un recurso **sin esperar** si no hay | — |
| Devolver el camión si no hay bahía | Romper "retener y esperar": no hay interbloqueo | [[01 - Programación concurrente#1.8 Corrección en los programas concurrentes]] |
| `try { sleep } finally { release }` | Devolver los recursos aunque el hilo sea interrumpido | [[03 - Gestión de hilos#3. Interacción con el mecanismo de interrupción\|3.6 → Interacción con la interrupción]] |
| `toString()` en `Truck` y `LoadingBay` | Que `"%s"` y las listas se impriman como `Camión 2`, `[Bahía 1, Bahía 2]` | — |
| `Object... args` + `String.format` | Un único `showMessage()` con el nombre de la terminal delante | — |
| `new Thread(tarea, "Terminal Norte")` | El nombre de cada terminal en todos sus mensajes | [[03 - Gestión de hilos#3. Acceso desde el Runnable al hilo\|3.3 → Acceso al hilo]] |

### Código fuente (`Tema3_Ejercicio8/src/Truck.java`)

```java
// Camión de la empresa, identificado por su número
public class Truck {

    private final int number;

    public Truck(int number) {
        this.number = number;
    }

    @Override
    public String toString() {
        return "Camión " + number;
    }

}
```

### Código fuente (`Tema3_Ejercicio8/src/LoadingBay.java`)

```java
// Bahía de carga del almacén, identificada por su número
public class LoadingBay {

    private final int number;

    public LoadingBay(int number) {
        this.number = number;
    }

    @Override
    public String toString() {
        return "Bahía " + number;
    }

}
```

### Código fuente (`Tema3_Ejercicio8/src/Central.java`)

```java
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

// Central de la empresa: guarda los camiones y bahías disponibles y gestiona su uso
public class Central {

    private static final int MIN_TRANSPORT_MILLIS = 500;
    private static final int MAX_TRANSPORT_MILLIS = 1000;
    private static final int MIN_REPAIR_MILLIS = 300;
    private static final int MAX_REPAIR_MILLIS = 600;
    private static final int MIN_INVENTORY_MILLIS = 200;
    private static final int MAX_INVENTORY_MILLIS = 400;

    private final List<Truck> camionesDisponibles = new ArrayList<>();
    private final List<LoadingBay> bahiasDisponibles = new ArrayList<>();
    // Un cerrojo por lista: solo se tienen el instante de sacar o meter un recurso
    private final ReentrantLock trucksLock = new ReentrantLock();
    private final ReentrantLock baysLock = new ReentrantLock();
    private final Random random = new Random();

    public Central(int trucks, int bays) {
        for (int i = 1; i <= trucks; i++) {
            camionesDisponibles.add(new Truck(i));
        }
        for (int i = 1; i <= bays; i++) {
            bahiasDisponibles.add(new LoadingBay(i));
        }
    }

    // Necesita un camión y una bahía; si no consigue los dos, no se queda con ninguno
    public boolean intentarTransportar() throws InterruptedException {
        Truck truck = takeTruck();
        if (truck == null) {
            showMessage("no hay camiones disponibles: transporte cancelado");
            return false;
        }
        LoadingBay bay = takeBay();
        if (bay == null) {
            showMessage("tenía el %s pero no hay bahías: libera el camión y cancela el transporte", truck);
            // Liberar el camión en vez de esperar con él: así nunca hay interbloqueo
            releaseTruck(truck);
            return false;
        }
        showMessage("carga el %s en la %s e inicia el transporte", truck, bay);
        try {
            TimeUnit.MILLISECONDS.sleep(randomBetween(MIN_TRANSPORT_MILLIS, MAX_TRANSPORT_MILLIS));
            // El mensaje va antes de devolverlos: así nadie puede usarlos antes de que salga
            showMessage("transporte terminado: libera el %s y la %s", truck, bay);
        } finally {
            // Los recursos se devuelven siempre, aunque el hilo sea interrumpido
            releaseBay(bay);
            releaseTruck(truck);
        }
        return true;
    }

    public boolean repararCamion() throws InterruptedException {
        Truck truck = takeTruck();
        if (truck == null) {
            showMessage("no hay camiones disponibles: reparación cancelada");
            return false;
        }
        showMessage("inicia la reparación del %s", truck);
        try {
            TimeUnit.MILLISECONDS.sleep(randomBetween(MIN_REPAIR_MILLIS, MAX_REPAIR_MILLIS));
            showMessage("reparación terminada: libera el %s", truck);
        } finally {
            releaseTruck(truck);
        }
        return true;
    }

    public boolean realizarInventarioBahia() throws InterruptedException {
        LoadingBay bay = takeBay();
        if (bay == null) {
            showMessage("no hay bahías disponibles: inventario cancelado");
            return false;
        }
        showMessage("inicia el inventario de la %s", bay);
        try {
            TimeUnit.MILLISECONDS.sleep(randomBetween(MIN_INVENTORY_MILLIS, MAX_INVENTORY_MILLIS));
            showMessage("inventario terminado: libera la %s", bay);
        } finally {
            releaseBay(bay);
        }
        return true;
    }

    // Saca un camión de la lista, o devuelve null si no queda ninguno (no espera)
    private Truck takeTruck() {
        trucksLock.lock();
        try {
            return camionesDisponibles.isEmpty() ? null : camionesDisponibles.remove(0);
        } finally {
            trucksLock.unlock();
        }
    }

    private void releaseTruck(Truck truck) {
        trucksLock.lock();
        try {
            camionesDisponibles.add(truck);
        } finally {
            trucksLock.unlock();
        }
    }

    // Saca una bahía de la lista, o devuelve null si no queda ninguna (no espera)
    private LoadingBay takeBay() {
        baysLock.lock();
        try {
            return bahiasDisponibles.isEmpty() ? null : bahiasDisponibles.remove(0);
        } finally {
            baysLock.unlock();
        }
    }

    private void releaseBay(LoadingBay bay) {
        baysLock.lock();
        try {
            bahiasDisponibles.add(bay);
        } finally {
            baysLock.unlock();
        }
    }

    // Recursos disponibles en este momento (para comprobar al final que se han devuelto todos)
    public String getAvailableSummary() {
        trucksLock.lock();
        baysLock.lock();
        try {
            return String.format("camiones disponibles %s · bahías disponibles %s",
                    camionesDisponibles, bahiasDisponibles);
        } finally {
            baysLock.unlock();
            trucksLock.unlock();
        }
    }

    private int randomBetween(int min, int max) {
        return random.nextInt(max - min + 1) + min;
    }

    // Todos los mensajes llevan el nombre de la terminal (el hilo) que hace la operación
    private void showMessage(String format, Object... args) {
        System.out.printf("[%s] %s\n", Thread.currentThread().getName(), String.format(format, args));
    }

}
```

### Código fuente (`Tema3_Ejercicio8/src/TerminalLogistica.java`)

```java
import java.util.Random;
import java.util.concurrent.TimeUnit;

// Equipo de trabajo que hace 10 operaciones aleatorias usando los recursos de la central
public class TerminalLogistica implements Runnable {

    private static final int OPERATIONS = 10;
    private static final int MIN_RETRY_MILLIS = 100;
    private static final int MAX_RETRY_MILLIS = 500;

    private final Central central;
    private final Random random = new Random();

    public TerminalLogistica(Central central) {
        this.central = central;
    }

    @Override
    public void run() {
        try {
            for (int i = 0; i < OPERATIONS; i++) {
                switch (random.nextInt(3)) {
                    case 0 -> {
                        if (!central.intentarTransportar()) {
                            // Transporte fallido: esperar entre 100 y 500 ms antes de la siguiente operación
                            int waitMillis = random.nextInt(MAX_RETRY_MILLIS - MIN_RETRY_MILLIS + 1) + MIN_RETRY_MILLIS;
                            System.out.printf("[%s] espera %d ms antes de la siguiente operación\n",
                                    Thread.currentThread().getName(), waitMillis);
                            TimeUnit.MILLISECONDS.sleep(waitMillis);
                        }
                    }
                    case 1 -> central.repararCamion();
                    default -> central.realizarInventarioBahia();
                }
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

}
```

### Código fuente (`Tema3_Ejercicio8/src/Main.java`)

```java
public class Main {

    private static final int TRUCKS = 3;
    private static final int BAYS = 2;
    private static final String[] TERMINAL_NAMES = {"Terminal Norte", "Terminal Sur", "Terminal Este", "Terminal Oeste"};

    public static void main(String[] args) throws InterruptedException {
        Central central = new Central(TRUCKS, BAYS);
        System.out.println("Al empezar: " + central.getAvailableSummary());

        // Una terminal (hilo) por nombre, todas compartiendo la misma central
        Thread[] terminals = new Thread[TERMINAL_NAMES.length];
        for (int i = 0; i < terminals.length; i++) {
            terminals[i] = new Thread(new TerminalLogistica(central), TERMINAL_NAMES[i]);
            terminals[i].start();
        }

        for (Thread terminal : terminals) {
            terminal.join();
        }

        // Si todo ha ido bien, todos los recursos han vuelto a sus listas
        System.out.println("Al terminar: " + central.getAvailableSummary());
    }

}
```

### Explicación paso a paso

**`Truck` y `LoadingBay`, los recursos**

1. Cada uno solo tiene su número y un `toString()`. Gracias a `toString()`, `printf("%s", truck)` escribe `Camión 2` y una lista entera se imprime como `[Camión 1, Camión 3]`.

**`Central`, los cerrojos**

1. **Las dos listas del enunciado y un `ReentrantLock` para cada una.** `ArrayList` no es seguro con varios hilos: si dos terminales hicieran `remove(0)` a la vez, podrían llevarse **el mismo** camión o estropear la lista. Por eso cada acceso a una lista va con su cerrojo.
2. **El patrón `lock()` / `try` / `finally { unlock() }`.** Con `synchronized`, Java suelta el cerrojo solo al salir del bloque. Con `ReentrantLock` hay que soltarlo **a mano**, y el `finally` garantiza que se suelta siempre, también con `return` o con una excepción. Si se olvidara el `unlock()`, ningún otro hilo podría volver a tocar esa lista.
3. **¿Por qué un cerrojo por lista y no uno para todo?** Así un mecánico que coge un camión y un empleado que coge una bahía no se estorban. Además, ninguna operación tiene nunca los dos cerrojos a la vez (salvo `getAvailableSummary()`, que los pide siempre en el mismo orden), así que los cerrojos tampoco pueden interbloquearse.
4. **`takeTruck()` y `takeBay()` no esperan.** Si la lista está vacía devuelven `null` en el momento. Son `private`: las terminales no tocan las listas, solo usan los tres métodos públicos.

**`Central`, las tres operaciones**

1. **`intentarTransportar()`:**
   - Coge un camión. Si no hay, cancela y devuelve `false`.
   - Coge una bahía. Si no hay, **devuelve el camión a la lista** y devuelve `false`. Esta es la clave del ejercicio: la terminal no se queda esperando una bahía con el camión en la mano, así que no se cumple "retener y esperar" y **no puede haber interbloqueo**.
   - Con los dos recursos, simula el transporte (500–1000 ms) y los devuelve en el `finally`.
2. **Durante el `sleep()` no se tiene ningún cerrojo.** El camión y la bahía ya están **fuera** de las listas, así que ninguna otra terminal puede cogerlos: son "de" esta terminal hasta que los devuelva. Es la misma idea que la auditoría del ejercicio 4.3: nada lento dentro de un cerrojo.
3. **Los mensajes de "libera…" se escriben antes de devolver el recurso.** En cuanto un camión vuelve a la lista, otra terminal puede cogerlo e imprimir "carga el Camión 3…". Si el "libera el Camión 3" se escribiera después, a veces saldría **detrás** de ese mensaje, y la salida parecería decir que dos terminales usan el mismo camión. Por eso `showMessage()` va dentro del `try`, justo antes del `finally` que hace la devolución. Lo mismo pasa con "tenía el Camión N pero no hay bahías": se escribe antes de `releaseTruck()`.
4. **`repararCamion()` y `realizarInventarioBahia()`** son la versión de un solo recurso: coger, trabajar y devolver en el `finally`. Como solo necesitan un recurso, nunca pueden provocar un interbloqueo.
5. **`showMessage()`** pone delante el nombre del hilo, que es el de la terminal. Así cada mensaje dice qué terminal hace o intenta la operación, como pide el enunciado. Recibe `Object... args` para usarse como un `printf`.

**`TerminalLogistica`, el equipo de trabajo**

1. **10 operaciones al azar** con `switch (random.nextInt(3))`: transportar, reparar o hacer inventario.
2. **Solo el transporte fallido espera** entre 100 y 500 ms antes de seguir, porque es lo que pide el enunciado. Esta espera da tiempo a que otras terminales devuelvan recursos. Si una terminal reintentara en el acto sin parar, podría quedarse "dando vueltas" y gastando CPU, como en un _livelock_.

**`Main`, el hilo principal**

1. Crea la central con 3 camiones y 2 bahías, y lanza 4 terminales con nombre propio.
2. Tras los `join()`, muestra los recursos disponibles. **Tienen que estar los 3 camiones y las 2 bahías** (en cualquier orden). Si faltara alguno, una operación se lo habría quedado sin devolverlo. Si hubiera alguno repetido, dos terminales habrían cogido el mismo.

> [!warning] Errores típicos
> - **Olvidar el `unlock()`, o no ponerlo en un `finally`**: si salta una excepción entre `lock()` y `unlock()`, el cerrojo se queda cogido para siempre y las demás terminales se bloquean.
> - **Esperar a que haya bahía teniendo ya el camión** (por ejemplo, con un bucle hasta que la lista no esté vacía): con pocos recursos, varias terminales se quedan con camiones esperando bahías que tienen otras, y aparece el **deadlock** que el ejercicio quiere evitar.
> - **Hacer el `sleep()` del transporte con el cerrojo cogido**: funciona, pero nadie más puede ni mirar la lista durante 1 s, y las terminales trabajan de una en una.
> - **Tocar las listas sin cerrojo**: con suerte funciona, pero dos terminales pueden llevarse el mismo camión o la lista puede corromperse.

### Compilación y ejecución

Desde IntelliJ: abrir la carpeta `Tema3_Ejercicio8` y ejecutar `Main`. Desde terminal:

```bash
cd src
javac *.java
java Main
```

#### Ejemplo

Salida real (recortada; cada ejecución es distinta):

```text
Al empezar: camiones disponibles [Camión 1, Camión 2, Camión 3] · bahías disponibles [Bahía 1, Bahía 2]
[Terminal Norte] inicia la reparación del Camión 1
[Terminal Sur] carga el Camión 2 en la Bahía 1 e inicia el transporte
[Terminal Este] inicia el inventario de la Bahía 2
[Terminal Oeste] tenía el Camión 3 pero no hay bahías: libera el camión y cancela el transporte
[Terminal Oeste] espera 164 ms antes de la siguiente operación
[Terminal Oeste] tenía el Camión 3 pero no hay bahías: libera el camión y cancela el transporte
[Terminal Oeste] espera 123 ms antes de la siguiente operación
[Terminal Oeste] no hay bahías disponibles: inventario cancelado
[Terminal Oeste] tenía el Camión 3 pero no hay bahías: libera el camión y cancela el transporte
[Terminal Oeste] espera 333 ms antes de la siguiente operación
[Terminal Este] inventario terminado: libera la Bahía 2
[Terminal Este] carga el Camión 3 en la Bahía 2 e inicia el transporte
[Terminal Norte] reparación terminada: libera el Camión 1
[Terminal Norte] inicia la reparación del Camión 1
[Terminal Sur] transporte terminado: libera el Camión 2 y la Bahía 1
[Terminal Sur] carga el Camión 2 en la Bahía 1 e inicia el transporte
[Terminal Oeste] no hay camiones disponibles: transporte cancelado
[Terminal Oeste] espera 484 ms antes de la siguiente operación
...
[Terminal Este] transporte terminado: libera el Camión 2 y la Bahía 2
[Terminal Este] carga el Camión 1 en la Bahía 1 e inicia el transporte
[Terminal Este] transporte terminado: libera el Camión 1 y la Bahía 1
[Terminal Este] carga el Camión 3 en la Bahía 2 e inicia el transporte
[Terminal Este] transporte terminado: libera el Camión 3 y la Bahía 2
[Terminal Este] carga el Camión 2 en la Bahía 1 e inicia el transporte
[Terminal Este] transporte terminado: libera el Camión 2 y la Bahía 1
[Terminal Este] inicia el inventario de la Bahía 2
[Terminal Este] inventario terminado: libera la Bahía 2
Al terminar: camiones disponibles [Camión 1, Camión 3, Camión 2] · bahías disponibles [Bahía 1, Bahía 2]
```

> [!tip] Comprobación
> - **"tenía el Camión 3 pero no hay bahías"** (tres veces seguidas): la Bahía 1 estaba en un transporte y la Bahía 2 en inventario, así que la Terminal Oeste devuelve el camión cada vez. Cuando la Terminal Este termina el inventario, es ella quien carga el Camión 3, lo que demuestra que de verdad volvió a la lista.
> - **Cada "libera…" sale antes de que otra terminal vuelva a usar ese recurso** (por ejemplo, la Bahía 2 se libera y en la línea siguiente se carga en ella el Camión 3).
> - **Al final solo queda la Terminal Este**: las demás ya han hecho sus 10 operaciones, así que ya no hay competencia y todos sus transportes salen bien.
> - **Las listas cambian de orden** (al final, `[Camión 1, Camión 3, Camión 2]`): se devuelven al final de la lista en el orden en que terminan las operaciones. Lo importante es que **están todos y ninguno repetido**.
> - **Prueba de estrés** (copia temporal con 12 terminales × 500 operaciones y tiempos de 1 ms): en 3 ejecuciones el programa termina y vuelven los 3 camiones y las 2 bahías.
> - Prueba a sustituir el `releaseTruck(truck)` del caso "sin bahía" por una espera hasta que haya bahía: con varias terminales, el programa puede quedarse colgado.

---

## Ejercicio 4.5 · Friegaplatos con ReentrantLock y Condition

> [!question] Enunciado (copiado de Moodle)
> 1. Lee las entradas 4.7 y 4.8 de los apuntes.
> 2. Visualiza los vídeos desde el 32 hasta el 36 (ambos inclusive) de la lista de vídeos del Tema 4.
> 3. Realiza la aplicación "Friegaplatos", similar a la de la tarea anterior, pero usando un objeto `ReentrantLock` para la sincronización, y objetos `Condition` para la espera y la notificación.
>
> El enunciado del Friegaplatos es el del [[#Ejercicio 4.2 · Friegaplatos|ejercicio 4.2]].

> [!info] Proyecto
> **Proyecto IntelliJ:** `Tema3_Ejercicio9` · entregado como `Ejercicio 9 - DanielMadridMerida.zip`
> **Ruta fuente:** `/home/dublem/Documentos/Programas_clase/procesos/Tema3_Ejercicio9/src/`
> **Apuntes:** [[04 - Cerrojos#4.7 La interfaz Lock]], [[04 - Cerrojos#4.8 Condition]], [[01 - Programación concurrente#1.6 Sincronización]] (condición de sincronización y monitor) y los ejercicios [[#Ejercicio 4.2 · Friegaplatos|4.2]] (la misma aplicación con `wait()`/`notifyAll()`) y [[#Ejercicio 4.4 · Empresa de logística con ReentrantLock|4.4]] (`ReentrantLock`).

> [!note] Materia del Tema 4
> El enunciado remite a las entradas **4.7** ([[04 - Cerrojos#4.7 La interfaz Lock|La interfaz Lock]]) y **4.8** ([[04 - Cerrojos#4.8 Condition|Condition]] · [[04 - Cerrojos#Proyecto Condition|Proyecto Condition]]).
>
> **Solo cambia `Tray.java`.** `Plato.java`, `Friend.java` y `Main.java` son **idénticos** a los del ejercicio 4.2 (comprobado con `diff`), así que su código y su explicación están en el [[#Ejercicio 4.2 · Friegaplatos|ejercicio 4.2]]. Es la ventaja de haber metido toda la sincronización dentro de la bandeja: los amigos no saben si por dentro se usa `synchronized` o `ReentrantLock`.

### Punto de partida: traducir el monitor del 4.2

`Condition` es a `ReentrantLock` lo que `wait()`/`notify()` son a `synchronized`. Cada pieza del 4.2 tiene su equivalente:

| Ejercicio 4.2 (cerrojo intrínseco) | Ejercicio 4.5 (`Lock` + `Condition`) |
|---|---|
| `public synchronized void put(...)` | `lock.lock(); try { … } finally { lock.unlock(); }` |
| Cerrojo implícito del objeto `this` | `private final ReentrantLock lock = new ReentrantLock();` |
| Una sola "sala de espera" por objeto | `Condition notEmpty = lock.newCondition();` (se pueden crear varias) |
| `wait()` | `notEmpty.await()` |
| `notifyAll()` / `notify()` | `notEmpty.signalAll()` / `notEmpty.signal()` |
| `IllegalMonitorStateException` si no hay `synchronized` | `IllegalMonitorStateException` si no se tiene el `lock` |

> [!example] Analogía
> Con `synchronized`, cada bandeja tiene **una única sala de espera** y `notifyAll()` despierta a todos los que hay en ella, esperen lo que esperen. Con `Condition`, la bandeja puede tener **varias salas con su cartel**: "esperan a que haya plato", "esperan a que haya hueco"... Con `signal()` se avisa **solo** a la sala adecuada. En esta bandeja solo hace falta una sala (`notEmpty`), porque no tiene límite de capacidad.

### Clases y métodos introducidos

| Elemento | Para qué se usa aquí | Apuntes |
|---|---|---|
| `lock.newCondition()` | Crear la condición "bandeja no vacía" asociada al cerrojo | [[01 - Programación concurrente#5. Condición de sincronización\|1.6 → Condición de sincronización]] · [[04 - Cerrojos#4.8 Condition\|4.8 → Condition]] |
| `notEmpty.await()` | Esperar a que haya plato **soltando el cerrojo**; al despertar lo vuelve a coger | [[01 - Programación concurrente#6. Monitor\|1.6 → Monitor]] · [[04 - Cerrojos#4.8 Condition\|4.8 → Condition]] |
| `notEmpty.signal()` | Despertar a **un** hilo de los que esperan en esa condición | [[04 - Cerrojos#4.8 Condition\|4.8 → Condition]] |
| `lock.lock()` / `finally { lock.unlock(); }` | Exclusión mutua, como en el [[#Ejercicio 4.4 · Empresa de logística con ReentrantLock\|ejercicio 4.4]] | [[04 - Cerrojos#4.7 La interfaz Lock\|4.7 → Lock]] |

### Código fuente (`Tema3_Ejercicio9/src/Tray.java`)

```java
import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

// Bandeja compartida entre dos amigos: uno deja platos y otro los coge
public class Tray {

    private final Queue<Plato> plates = new LinkedList<>();
    private final ReentrantLock lock = new ReentrantLock();
    // Condición "hay algún plato": aquí espera quien quiere coger de la bandeja vacía
    private final Condition notEmpty = lock.newCondition();

    // Deja un plato y avisa a quien esté esperando a que haya alguno
    public void put(Plato plate) {
        lock.lock();
        try {
            plates.add(plate);
            notEmpty.signal();
        } finally {
            lock.unlock();
        }
    }

    // Coge un plato; si la bandeja está vacía, espera (liberando el cerrojo) a que alguien deje uno
    public Plato take() throws InterruptedException {
        lock.lock();
        try {
            while (plates.isEmpty()) {
                notEmpty.await();
            }
            return plates.remove();
        } finally {
            lock.unlock();
        }
    }

}
```

> [!tip] Resto del código
> `Plato.java`, `Friend.java` y `Main.java`: copiados sin cambios del `Tema3_Ejercicio6`. Ver [[#Código fuente (`Tema3_Ejercicio6/src/Plato.java`)|Plato]], [[#Código fuente (`Tema3_Ejercicio6/src/Friend.java`)|Friend]] y [[#Código fuente (`Tema3_Ejercicio6/src/Main.java`)|Main]] en el ejercicio 4.2.

### Explicación paso a paso

1. **Un cerrojo y una condición por bandeja.** Cada `Tray` crea su propio `ReentrantLock` y, a partir de él, su `Condition` con `lock.newCondition()`. Una condición **siempre pertenece a un cerrojo**: para usar `await()` o `signal()` hay que tener ese cerrojo, igual que `wait()` exigía estar dentro de `synchronized`.
2. **`put()`: `lock()`, añadir, `signal()` y `unlock()` en el `finally`.** `signal()` despierta a **un** hilo de los que esperan en `notEmpty`. Aquí basta con uno porque en cada bandeja solo hay un amigo que coge platos (el secador en la de limpios, el organizador en la de secos). Con varios consumidores por bandeja también valdría, porque cada plato solo lo puede coger uno. Si hubiera condiciones distintas mezcladas, se usaría `signalAll()`.
3. **El hilo despertado no sigue en el acto.** `signal()` solo lo saca de la espera. Para continuar tiene que **volver a coger el cerrojo**, y lo conseguirá cuando `put()` haga `unlock()`.
4. **`take()`: `while (vacía) await()`.** `await()` hace lo mismo que `wait()`: suelta el cerrojo para que el amigo anterior pueda entrar en `put()`, suspende el hilo sin gastar CPU y, al despertar, vuelve a coger el cerrojo antes de seguir. El `while` sigue siendo obligatorio: la documentación de Java avisa de que puede haber **despertares espurios** (sin `signal()`), y al despertar hay que volver a comprobar que hay plato.
5. **La interrupción sigue funcionando.** `await()` lanza `InterruptedException` si interrumpen al hilo mientras espera. Así, cuando el cumpleañero llama a `interrupt()`, el organizador sale aunque esté esperando un plato. Lo importante es que, gracias al `finally`, **el cerrojo se suelta también en ese caso**.
6. **`return` dentro del `try`.** `return plates.remove()` saca el plato, y el `finally` hace el `unlock()` justo antes de que el método devuelva el valor.

> [!warning] Errores típicos con `Condition`
> - **Llamar a `wait()` en vez de `await()`**: compila, porque `Condition` es un objeto y hereda `wait()` de `Object`, pero lanza `IllegalMonitorStateException`. `wait()` necesita el cerrojo **intrínseco** (`synchronized`), no el `ReentrantLock`.
> - **`signal()` o `await()` sin haber hecho `lock()`**: `IllegalMonitorStateException`.
> - **`unlock()` fuera de un `finally`**: si `await()` lanza `InterruptedException`, el cerrojo se queda cogido y la cadena se bloquea.
> - **`if` en lugar de `while`**: un despertar espurio haría `remove()` sobre una cola vacía (`NoSuchElementException`).

### Compilación y ejecución

Desde IntelliJ: abrir la carpeta `Tema3_Ejercicio9` y ejecutar `Main`. Desde terminal:

```bash
cd src
javac *.java
java Main
```

#### Ejemplo

Salida real (60 segundos, recortada):

```text
17:11:30 - fregador ha fregado el plato 1
17:11:31 - secador ha secado el plato 1
17:11:33 - organizador ha colocado en la alacena el plato 1
17:11:36 - fregador ha fregado el plato 2
17:11:39 - secador ha secado el plato 2
17:11:40 - fregador ha fregado el plato 3
17:11:41 - organizador ha colocado en la alacena el plato 2
17:11:41 - secador ha secado el plato 3
17:11:43 - organizador ha colocado en la alacena el plato 3
...
17:12:22 - fregador ha fregado el plato 9
17:12:25 - secador ha secado el plato 9
¡Dejad lo que estáis haciendo, que voy a soplar las velas!
17:12:26 - secador deja de esperar platos
17:12:26 - organizador deja a medias el plato 9
17:12:26 - fregador deja a medias el plato 10
Cumpleaños feliz
```

> [!tip] Comprobación
> - **La salida tiene la misma forma que en el 4.2**: el cambio es interno. Secador y organizador esperan al fregador en `await()`, y a los 60 s paran los tres.
> - **Aquí se ven los dos casos de la interrupción.** El secador estaba en `await()` esperando plato ("deja de esperar platos") y para en el mismo segundo que los demás: `await()` responde a la interrupción igual que `wait()`. El organizador (plato 9) y el fregador (plato 10) estaban en `sleep()` trabajando.
> - **El plato 3 se friega antes de que el 2 esté colocado** (17:11:40): esta vez el fregador ha tardado poco y la cadena trabaja con dos platos a la vez, cada uno en una etapa. Es el _pipeline_ en marcha.
> - **Ampliación**: si la bandeja tuviera capacidad máxima, se añadiría una segunda condición `notFull`. `put()` haría `while (lleno) notFull.await()`, y `take()` haría `notFull.signal()` al sacar. Con `synchronized` solo hay una sala de espera para las dos cosas, y por eso el 1.6 usa `notifyAll()`.

---

## Ejercicio 4.6 · Supermercado con cola única y semáforos

> [!question] Enunciado (copiado de Moodle)
> 1. Lee el apartado 4.11 de los apuntes y los vídeos del 41 al 43 de la lista de vídeos del Tema 4 (ambos inclusive).
> 2. Realiza la aplicación descrita a continuación:
>
> "Unos supermercados han adoptado el sistema de cola única a la hora de que sus clientes accedan a las cajas automatizadas. Para acceder a la zona de caja el cliente deberá esperar en una cola hasta que esté disponible alguno de las 4 cajas, numeradas de la 1 a la 4. Cuando un cliente accede a la zona de cajas elegirá alguna de la cajas automáticas de entre las que se encuentren disponibles.
>
> Suponiendo que 50 hilos clientes llegan al supermercado “a la vez”, y que el tiempo de compra es aleatorio entre 1 y 3 segundos, y que el tiempo de tarda el cliente en pasar por caja todos sus productos es aleatorio entre 1 y 4 segundos, simula el sistema de atención descrito anteriormente, de manera que se muestre el instante en que instante (HH:MM:ss) llega cada cliente al supermercado, el instante en el que accede a la zona de cajeros, el instante en que comienza a ser atendido en una caja y en qué caja, y el instante en que sale de la caja en la que ha sido atendido. Para resolver el problema solo puedes usar semáforos"

> [!info] Proyecto
> **Proyecto IntelliJ:** `Tema4_Ejercicio6`
> **Ruta fuente:** `/home/dublem/Documentos/Programas_clase/procesos/Tema4_Ejercicio6/src/`
> **Apuntes:** [[04 - Cerrojos#4.11 Semaphore]] ([[04 - Cerrojos#Mutex y Multiplex|multiplex y mutex]], [[04 - Cerrojos#Torniquete (_Turnstile_)|torniquete]] y [[04 - Cerrojos#Proyecto Semaphore|Proyecto Semaphore]]) y [[03 - Gestión de hilos#3.7 Esperar la finalización de un hilo]].

> [!note] Solución propia
> Este ejercicio no tenía proyecto en `Programas_clase/`: el proyecto `Tema4_Ejercicio6` se ha creado para esta nota, a partir del Proyecto Semaphore de los apuntes (la cola de impresión con 3 impresoras). Ya se llama `Tema4_`, con el número que tiene en este boletín. El enunciado no dice cuándo llega el cliente a la cola de cajas: aquí llega al supermercado, compra (1–3 s) y entonces se pone en la cola.

### Punto de partida: el Proyecto Semaphore

- **Es la cola de impresión de los apuntes con otros nombres.** Allí había una cola única de documentos y 3 impresoras; aquí, una cola única de clientes y **4 cajas**. El semáforo cuenta **cuántas** cajas quedan libres ([[04 - Cerrojos#Mutex y Multiplex|4.11 → Multiplex]]): empieza en 4, cada cliente que entra lo baja (`acquire()`) y cada uno que sale lo sube (`release()`). Con el contador a 0, el siguiente espera en la cola.
- **El semáforo no sabe qué caja está libre**, solo cuántas. Los apuntes lo avisan: hace falta otro mecanismo que proteja el conjunto de recursos. En el Proyecto Semaphore es un `ReentrantLock`, pero aquí **solo se pueden usar semáforos**, así que el array de cajas se protege con un **semáforo binario** (contador a 1), que funciona como un mutex.
- **"Cola única"** significa que se entra a las cajas por orden de llegada a la cola. Eso es el **modo justo** del semáforo: `new Semaphore(4, true)` despierta antes al hilo que lleva más tiempo esperando.
- **"50 clientes llegan a la vez"** se consigue con el patrón **torniquete** ([[04 - Cerrojos#Torniquete (_Turnstile_)|4.11 → Torniquete]]): un semáforo a 0 en el que se quedan parados todos los clientes hasta que el principal abre la puerta con `release(50)`.
- **Esperar a los 50 clientes** antes del mensaje final es el array de hilos con `join()` de los ejercicios anteriores ([[03 - Gestión de hilos#2. Esperar la finalización de un hilo|3.7 → Esperar la finalización]]).

> [!example] Analogía
> La zona de cajas tiene un **portero con 4 fichas** (el semáforo multiplex). Para entrar hay que coger una ficha; si no queda ninguna, el cliente espera en la fila, y el portero deja pasar siempre al primero de la fila (modo justo). Al salir, el cliente devuelve la ficha. Dentro hay una **pizarra** con las 4 cajas, que dice cuáles están ocupadas, y un único **rotulador** (el semáforo binario). Para elegir caja o dejarla libre hay que tener el rotulador, así dos clientes nunca apuntan la misma caja. Por la mañana la puerta del supermercado está cerrada (el torniquete a 0) y los 50 clientes esperan fuera; el encargado la abre y entran todos de golpe.

### Clases y métodos introducidos

| Elemento | Para qué se usa aquí | Apuntes |
|---|---|---|
| `new Semaphore(4, true)` | Multiplex: como mucho 4 clientes en la zona de cajas; justo, para que sea una cola única | [[04 - Cerrojos#Mutex y Multiplex\|4.11 → Multiplex]] |
| `checkoutZone.acquire()` / `release()` | Esperar en la cola y entrar / salir y dejar sitio al siguiente | [[04 - Cerrojos#Semaphore\|4.11 → Semaphore]] |
| `new Semaphore(1)` | Semáforo binario (mutex): protege el array `busy[]` de las cajas | [[04 - Cerrojos#Mutex y Multiplex\|4.11 → Mutex]] |
| `acquireUninterruptibly()` | Coger el mutex sin `InterruptedException`: la sección crítica es muy corta | [[04 - Cerrojos#Semaphore\|4.11 → Semaphore]] |
| `new Semaphore(0)` + `release(50)` | Torniquete: los 50 clientes salen a la vez | [[04 - Cerrojos#Torniquete (_Turnstile_)\|4.11 → Torniquete]] |
| `boolean[] busy` | Qué cajas están ocupadas; la caja `n` va en la posición `n - 1` | [[Programación basica/Tema 4/4.2 Arrays multidimensionales#7. Utilización del bucle for\|Arrays → Bucle for]] |
| `try { … } finally { release }` | La caja y el sitio en la zona se devuelven pase lo que pase | [[04 - Cerrojos#Semaphore\|4.11 → Semaphore]] |
| `random.nextInt(3) + 1` / `nextInt(4) + 1` | Tiempo de compra (1–3 s) y de pasar por caja (1–4 s) | [[Programación basica/Tema 1/1.3 Iniciación a la Programación Orientada a Objetos#11. Números aleatorios\|POO → Números aleatorios]] |
| `LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"))` | Hora, minuto y segundo de cada mensaje (igual que en el 4.2) | — |
| `new Thread(tarea, "Cliente " + (i + 1))` + `join()` | Nombre de cada cliente y esperar a que salgan los 50 | [[03 - Gestión de hilos#3. Acceso desde el Runnable al hilo\|3.3 → Acceso al hilo]] |

### Código fuente (`Tema4_Ejercicio6/src/Supermarket.java`)

```java
import java.util.concurrent.Semaphore;

// Zona de cajas automáticas del supermercado, con una cola única para todas las cajas
public class Supermarket {

    // Multiplex: cuántos clientes pueden estar a la vez en la zona de cajas (uno por caja).
    // En modo justo (true) los clientes entran en el orden en que llegaron a la cola: es la cola única
    private final Semaphore checkoutZone;
    // Semáforo binario (mutex): protege el array de cajas mientras un cliente elige o deja una
    private final Semaphore mutex = new Semaphore(1);
    // busy[i] indica si la caja i + 1 está ocupada
    private final boolean[] busy;

    public Supermarket(int checkouts) {
        checkoutZone = new Semaphore(checkouts, true);
        busy = new boolean[checkouts];
    }

    // Espera en la cola hasta que haya alguna caja libre y entra en la zona de cajas
    public void enterCheckoutZone() throws InterruptedException {
        checkoutZone.acquire();
    }

    // Elige una de las cajas libres y la marca como ocupada. Devuelve su número (de 1 a 4).
    // Siempre hay alguna libre, porque el semáforo de la zona solo deja pasar a tantos clientes como cajas
    public int takeCheckout() {
        mutex.acquireUninterruptibly();
        try {
            int i = 0;
            while (busy[i]) {
                i++;
            }
            busy[i] = true;
            return i + 1;
        } finally {
            mutex.release();
        }
    }

    // Deja libre la caja y sale de la zona de cajas, dejando su sitio al primero de la cola
    public void leaveCheckout(int number) {
        mutex.acquireUninterruptibly();
        try {
            busy[number - 1] = false;
        } finally {
            mutex.release();
        }
        checkoutZone.release();
    }

}
```

### Código fuente (`Tema4_Ejercicio6/src/Customer.java`)

```java
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;

// Cliente del supermercado: hace la compra, espera en la cola única y pasa sus productos por una caja
public class Customer implements Runnable {

    private static final DateTimeFormatter TIME_FORMAT = DateTimeFormatter.ofPattern("HH:mm:ss");

    private final Supermarket supermarket;
    // Torniquete: todos los clientes esperan aquí hasta que el hilo principal les deja pasar a la vez
    private final Semaphore openingDoor;
    private final Random random = new Random();

    public Customer(Supermarket supermarket, Semaphore openingDoor) {
        this.supermarket = supermarket;
        this.openingDoor = openingDoor;
    }

    @Override
    public void run() {
        try {
            openingDoor.acquire();
            showMessage("llega al supermercado");
            // Tiempo de compra: entre 1 y 3 segundos
            TimeUnit.SECONDS.sleep(random.nextInt(3) + 1);

            supermarket.enterCheckoutZone();
            showMessage("accede a la zona de cajas");
            int checkout = supermarket.takeCheckout();
            try {
                showMessage("empieza a ser atendido en la caja " + checkout);
                // Tiempo en pasar todos sus productos: entre 1 y 4 segundos
                TimeUnit.SECONDS.sleep(random.nextInt(4) + 1);
                showMessage("sale de la caja " + checkout);
            } finally {
                // Pase lo que pase, la caja queda libre para el siguiente de la cola
                supermarket.leaveCheckout(checkout);
            }
        } catch (InterruptedException e) {
            showMessage("se marcha sin terminar");
        }
    }

    // Mensaje con la hora actual y el nombre del hilo (cliente)
    private void showMessage(String message) {
        System.out.printf("%s - %s %s\n", LocalTime.now().format(TIME_FORMAT),
                Thread.currentThread().getName(), message);
    }

}
```

### Código fuente (`Tema4_Ejercicio6/src/Main.java`)

```java
import java.util.concurrent.Semaphore;

public class Main {

    private static final int CUSTOMERS = 50;
    private static final int CHECKOUTS = 4;

    public static void main(String[] args) throws InterruptedException {
        Supermarket supermarket = new Supermarket(CHECKOUTS);
        // Torniquete cerrado (contador a 0): ningún cliente pasa hasta que se abra la puerta
        Semaphore openingDoor = new Semaphore(0);

        Thread[] customers = new Thread[CUSTOMERS];
        for (int i = 0; i < CUSTOMERS; i++) {
            customers[i] = new Thread(new Customer(supermarket, openingDoor), "Cliente " + (i + 1));
        }
        for (Thread customer : customers) {
            customer.start();
        }

        // Se abre la puerta: un permiso por cliente, así llegan los 50 "a la vez"
        openingDoor.release(CUSTOMERS);

        for (Thread customer : customers) {
            customer.join();
        }
        System.out.println("Todos los clientes han salido del supermercado");
    }

}
```

### Explicación paso a paso

**`Supermarket`, la zona de cajas**

1. **Tres piezas.** El semáforo `checkoutZone` cuenta las cajas libres, el array `busy[]` dice **cuáles** son, y el semáforo `mutex` protege ese array. Las tres van juntas en una clase, igual que en el Friegaplatos toda la sincronización iba dentro de la bandeja: el cliente solo llama a `enterCheckoutZone()`, `takeCheckout()` y `leaveCheckout()`, sin saber cómo funcionan por dentro.
2. **`new Semaphore(checkouts, true)`.** El contador empieza en 4, una "ficha" por caja. El `true` activa el **modo justo**: cuando queda una caja libre, entra el cliente que lleva **más tiempo esperando**. Sin él, cualquier cliente de la cola podría colarse, y eso ya no sería una cola única. Además, el modo justo evita la **inanición**: ningún cliente se queda esperando para siempre mientras otros le adelantan.
3. **`enterCheckoutZone()` es solo `acquire()`.** Si el contador es mayor que 0, lo baja y el cliente entra. Si está a 0 (las 4 cajas ocupadas), el hilo se queda esperando en la cola sin gastar CPU. Lanza `InterruptedException` como cualquier método bloqueante.
4. **`takeCheckout()`: elegir caja con el mutex cogido.** Recorre `busy[]` hasta la primera caja libre, la marca y devuelve su número (posición + 1, porque las cajas van de la 1 a la 4). Leer el array y marcar la caja tiene que ser **una sola operación**: sin el mutex, dos clientes podrían ver la caja 2 libre a la vez y ponerse los dos en ella, que es la condición de carrera del ejercicio 4.1.
5. **El `while` siempre encuentra caja.** No hace falta comprobar que `i` se sale del array: si el cliente ha pasado `checkoutZone`, como mucho hay 4 clientes dentro y, como él todavía no tiene caja, al menos una está libre. El semáforo grande garantiza **cuántas**; el mutex, **cuál**.
6. **`acquireUninterruptibly()` en el mutex.** Dentro del mutex solo se recorre un array de 4 posiciones, así que la espera es muy corta. Al no lanzar `InterruptedException`, una interrupción no puede dejar al cliente dentro de la zona **con su ficha y sin caja**: no se pierde ningún permiso.
7. **`release()` siempre en un `finally`.** Es el patrón de uso de los apuntes. El mutex se suelta aunque falle algo dentro, y el `return` del `try` devuelve el número después de que el `finally` haya soltado el mutex.
8. **`leaveCheckout()`: primero la caja y después la ficha.** Libera la caja en el array (con el mutex) y **luego** hace `checkoutZone.release()`. Si fuera al revés, podría entrar un cliente nuevo antes de que la caja estuviera marcada como libre, y el punto 5 dejaría de cumplirse.

> [!warning] Por qué no basta con un semáforo
> `Semaphore` lleva la cuenta de **cuántos** recursos quedan, no de **cuáles** (los apuntes lo subrayan). Con solo `checkoutZone` nunca habría más de 4 clientes a la vez, pero dos de ellos podrían elegir la misma caja. Por eso hay un segundo semáforo, el binario, que hace de mutex sobre el array.

**`Customer`, el cliente**

1. **Recibe lo compartido por el constructor.** Todos los clientes reciben **el mismo** `Supermarket` y **el mismo** torniquete `openingDoor`: es la comunicación por objetos compartidos de siempre.
2. **`openingDoor.acquire()` es lo primero.** El torniquete empieza a 0, así que los 50 clientes se quedan aquí parados hasta que `main` abre la puerta. Por eso los 50 mensajes de "llega al supermercado" salen en el mismo segundo.
3. **Los cuatro mensajes del enunciado,** en orden: llega → (compra 1–3 s) → accede a la zona de cajas → empieza a ser atendido en la caja N → (pasa los productos 1–4 s) → sale de la caja N.
4. **El `try`/`finally` interior.** En cuanto el cliente tiene caja, el `finally` llama a `leaveCheckout()`. Así, aunque lo interrumpan mientras pasa los productos, la caja y su sitio en la zona quedan libres para el siguiente. Si un cliente se quedara con una ficha para siempre, el supermercado funcionaría con 3 cajas.
5. **"Sale de la caja" se muestra antes de liberarla.** El mensaje va dentro del `try`, antes del `finally`. Si fuera después, podría aparecer "Cliente 37 accede…" antes de "Cliente 12 sale…", aunque el 12 ya se hubiera ido.
6. **`showMessage()`** es el mismo del Friegaplatos: hora `HH:mm:ss`, nombre del hilo y mensaje.

**`Main`, el supermercado abre**

1. **Crea los 50 hilos y los arranca.** Cada uno se queda parado en el torniquete.
2. **`openingDoor.release(CUSTOMERS)`.** Sube el contador del torniquete de 0 a 50 de una vez (los apuntes recomiendan `release(n)` en vez de un bucle de `release()`). Cada cliente consume un permiso y pasa.
3. **`join()` a los 50 y mensaje final.** Igual que en los ejercicios anteriores: el mensaje sale cuando todos los clientes han terminado su `run()`.

> [!warning] Errores típicos con semáforos
> - **`release()` sin haber hecho `acquire()`**: Java no avisa. El contador sube igualmente y, a partir de ahí, la zona dejaría pasar a 5 clientes con solo 4 cajas. El constructor solo da el valor **inicial**, no un máximo.
> - **`release()` fuera de un `finally`**: si salta una excepción, el permiso se pierde y el supermercado se queda con una caja menos.
> - **Elegir caja sin el mutex**: dos clientes en la misma caja (condición de carrera).
> - **Semáforo no justo** (`new Semaphore(4)`): funciona, pero un cliente recién llegado puede colarse delante de los que ya esperaban; deja de ser una cola única.

### Compilación y ejecución

Desde IntelliJ: abrir la carpeta `Tema4_Ejercicio6` y ejecutar `Main`. Desde terminal:

```bash
cd src
javac *.java
java Main
```

#### Ejemplo

Salida real (32 segundos, recortada):

```text
20:06:35 - Cliente 30 llega al supermercado
20:06:35 - Cliente 12 llega al supermercado
20:06:35 - Cliente 1 llega al supermercado
...                                  (los 50 llegan en el mismo segundo)
20:06:35 - Cliente 39 llega al supermercado
20:06:36 - Cliente 12 accede a la zona de cajas
20:06:36 - Cliente 26 accede a la zona de cajas
20:06:36 - Cliente 34 accede a la zona de cajas
20:06:36 - Cliente 40 accede a la zona de cajas
20:06:36 - Cliente 26 empieza a ser atendido en la caja 2
20:06:36 - Cliente 34 empieza a ser atendido en la caja 3
20:06:36 - Cliente 12 empieza a ser atendido en la caja 1
20:06:36 - Cliente 40 empieza a ser atendido en la caja 4
20:06:37 - Cliente 12 sale de la caja 1
20:06:37 - Cliente 37 accede a la zona de cajas
20:06:37 - Cliente 37 empieza a ser atendido en la caja 1
20:06:39 - Cliente 34 sale de la caja 3
20:06:39 - Cliente 40 sale de la caja 4
20:06:39 - Cliente 9 accede a la zona de cajas
20:06:39 - Cliente 2 accede a la zona de cajas
20:06:39 - Cliente 9 empieza a ser atendido en la caja 3
20:06:39 - Cliente 2 empieza a ser atendido en la caja 4
20:06:40 - Cliente 26 sale de la caja 2
20:06:40 - Cliente 49 accede a la zona de cajas
20:06:40 - Cliente 49 empieza a ser atendido en la caja 2
20:06:40 - Cliente 37 sale de la caja 1
20:06:40 - Cliente 2 sale de la caja 4
...
20:07:03 - Cliente 17 sale de la caja 1
20:07:03 - Cliente 6 accede a la zona de cajas
20:07:03 - Cliente 16 accede a la zona de cajas
20:07:03 - Cliente 6 empieza a ser atendido en la caja 1
20:07:03 - Cliente 16 empieza a ser atendido en la caja 2
20:07:04 - Cliente 36 sale de la caja 4
20:07:05 - Cliente 6 sale de la caja 1
20:07:06 - Cliente 21 sale de la caja 3
20:07:07 - Cliente 16 sale de la caja 2
Todos los clientes han salido del supermercado
```

> [!tip] Comprobación
> - **Los 50 llegan a la vez** (20:06:35): es el torniquete. Los primeros acceden a las cajas un segundo después, al terminar la compra más corta.
> - **Nunca hay más de 4 clientes en la zona.** El cliente 37 no accede hasta que el 12 sale de la caja 1 (20:06:37), y entra justo en **esa** caja, porque es la única libre. Lo mismo pasa con el 9 y el 2 en las cajas 3 y 4.
> - **Ninguna caja tiene dos clientes a la vez.** La salida completa (202 líneas) se ha comprobado con un script que lleva la cuenta de la zona y de cada caja: 50 clientes completos, como mucho 4 en la zona, nunca dos en la misma caja y cada cliente con sus cuatro mensajes en orden.
> - **Unos 32 s en total.** 50 clientes × 2,5 s de media en caja = 125 s de caja, repartidos entre 4 cajas ≈ 31 s. Las cajas son el cuello de botella; la compra (1–3 s) apenas cuenta, porque se hace a la vez.
> - Prueba a quitar el mutex de `takeCheckout()` y a poner un `sleep` corto entre el `while` y `busy[i] = true`: tarde o temprano dos clientes empiezan en la misma caja.

---

## Ejercicio 4.7 · Marco / Polo con semáforos

> [!question] Enunciado (copiado de Moodle)
> Realiza una app Marco / Polo usando semáforos.

> [!info] Proyecto
> **Proyecto IntelliJ:** `Tema4_Ejercicio7`
> **Ruta fuente:** `/home/dublem/Documentos/Programas_clase/procesos/Tema4_Ejercicio7/src/`
> **Apuntes:** [[04 - Cerrojos#4.11 Semaphore]] ([[04 - Cerrojos#Señalización (_Signal pattern_)|patrón de señalización]] y [[04 - Cerrojos#_Rendezvous_ (punto de encuento)|rendezvous]]) y [[03 - Gestión de hilos#3.7 Esperar la finalización de un hilo]].

> [!note] Solución propia e interpretación del enunciado
> El enunciado es de una sola línea, así que se ha interpretado como el juego clásico: dos hilos, `marco` y `polo`, que gritan **por turnos** "¡Marco!" y "¡Polo!" durante 10 rondas, empezando siempre Marco. El proyecto `Tema4_Ejercicio7` se ha creado para esta nota.

### Punto de partida: el patrón de señalización

- **Dos hilos que se turnan** es una **condición de sincronización**: Polo no puede gritar hasta que Marco haya gritado, y Marco no puede volver a gritar hasta que haya contestado Polo. Es lo que en el 4.2 se hacía con `wait()`/`notifyAll()` y en el 4.5 con `Condition`; aquí se hace con semáforos.
- **Cada turno es un semáforo usado como señal** ([[04 - Cerrojos#Señalización (_Signal pattern_)|4.11 → Señalización]]): un hilo se bloquea con `acquire()` hasta que el otro le avisa con `release()`. Hay dos señales, una para cada sentido: "te toca, Polo" y "te toca, Marco".
- **El valor inicial decide quién empieza.** `marcoTurn` empieza en **1** (Marco puede gritar ya) y `poloTurn` en **0** (Polo espera). A partir de ahí, en cada momento solo hay **un** permiso entre los dos semáforos, y va pasando de uno a otro como una pelota.
- **Se parece al rendezvous** ([[04 - Cerrojos#_Rendezvous_ (punto de encuento)|4.11 → Rendezvous]]): allí cada hilo hace `release()` del semáforo del otro y `acquire()` del suyo para **avanzar juntos**. Aquí el orden es al revés (primero `acquire()` del propio y luego `release()` del otro) para **avanzar por turnos**.

> [!example] Analogía
> Hay **una sola pelota** y dos jugadores. Solo puede gritar quien tiene la pelota. Al principio la tiene Marco (`marcoTurn = 1`). Marco grita "¡Marco!" y le lanza la pelota a Polo (`poloTurn.release()`); Polo, que la estaba esperando (`poloTurn.acquire()`), la coge, grita "¡Polo!" y se la devuelve. Por mucho que uno sea más rápido pensando, no puede gritar dos veces seguidas: no tiene la pelota.

### Clases y métodos introducidos

| Elemento | Para qué se usa aquí | Apuntes |
|---|---|---|
| `new Semaphore(1)` / `new Semaphore(0)` | Turno de Marco abierto y turno de Polo cerrado: el valor inicial decide quién empieza | [[04 - Cerrojos#Semaphore\|4.11 → Semaphore]] |
| `myTurn.acquire()` | Esperar a que sea mi turno | [[04 - Cerrojos#Señalización (_Signal pattern_)\|4.11 → Señalización]] |
| `otherTurn.release()` | Pasarle el turno al otro jugador (señal) | [[04 - Cerrojos#Señalización (_Signal pattern_)\|4.11 → Señalización]] |
| Una sola clase `Player` con parámetros | Los dos jugadores hacen lo mismo con los semáforos cruzados | [[03 - Gestión de hilos#2. Creación de un hilo que ejecute un Runnable\|3.3 → Hilo con Runnable]] |
| `TimeUnit.MILLISECONDS.sleep(random.nextInt(500))` | Que cada jugador tarde distinto en pensar, para que se note que el orden lo ponen los semáforos | [[03 - Gestión de hilos#2. Dormir un hilo\|3.6 → Dormir un hilo]] |
| `new Thread(tarea, "marco")` + `join()` | Nombres de los hilos y esperar al final de la partida | [[03 - Gestión de hilos#3. Acceso desde el Runnable al hilo\|3.3 → Acceso al hilo]] |

### Código fuente (`Tema4_Ejercicio7/src/Player.java`)

```java
import java.util.Random;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;

// Jugador de Marco / Polo: espera su turno, grita su palabra y le pasa el turno al otro
public class Player implements Runnable {

    private final String word;
    // Semáforo en el que este jugador espera su turno
    private final Semaphore myTurn;
    // Semáforo con el que avisa al otro jugador de que ya le toca
    private final Semaphore otherTurn;
    private final int rounds;
    private final Random random = new Random();

    public Player(String word, Semaphore myTurn, Semaphore otherTurn, int rounds) {
        this.word = word;
        this.myTurn = myTurn;
        this.otherTurn = otherTurn;
        this.rounds = rounds;
    }

    @Override
    public void run() {
        try {
            for (int i = 1; i <= rounds; i++) {
                // Tiempo aleatorio en pensar (hasta medio segundo): sin los semáforos, el orden se rompería
                TimeUnit.MILLISECONDS.sleep(random.nextInt(500));
                myTurn.acquire();
                System.out.printf("Ronda %d - %s: ¡%s!\n", i, Thread.currentThread().getName(), word);
                otherTurn.release();
            }
        } catch (InterruptedException e) {
            System.out.printf("%s deja de jugar\n", Thread.currentThread().getName());
        }
    }

}
```

### Código fuente (`Tema4_Ejercicio7/src/Main.java`)

```java
import java.util.concurrent.Semaphore;

public class Main {

    private static final int ROUNDS = 10;

    public static void main(String[] args) throws InterruptedException {
        // Turno de Marco abierto (1): empieza él. Turno de Polo cerrado (0): espera a que Marco lo abra
        Semaphore marcoTurn = new Semaphore(1);
        Semaphore poloTurn = new Semaphore(0);

        Thread marco = new Thread(new Player("Marco", marcoTurn, poloTurn, ROUNDS), "marco");
        Thread polo = new Thread(new Player("Polo", poloTurn, marcoTurn, ROUNDS), "polo");
        // Se arranca primero a Polo a propósito: aun así, el primero en gritar es Marco
        polo.start();
        marco.start();

        marco.join();
        polo.join();
        System.out.println("Fin del juego");
    }

}
```

### Explicación paso a paso

**`Player`, el jugador**

1. **Una clase para los dos jugadores.** Marco y Polo hacen lo mismo: esperar su turno, gritar y pasar el turno. Solo cambian la palabra y **qué semáforo es el suyo y cuál el del otro**, así que van como parámetros del constructor, igual que la clase `Friend` del 4.2.
2. **Los semáforos van cruzados.** Marco recibe `(marcoTurn, poloTurn)` y Polo recibe `(poloTurn, marcoTurn)`. El semáforo en el que espera uno es el mismo que suelta el otro.
3. **El bucle de cada ronda:** pensar un tiempo aleatorio → `myTurn.acquire()` → gritar → `otherTurn.release()`.
   - `acquire()` baja el contador de **mi** semáforo. Si estaba a 0, el hilo se bloquea hasta que el otro jugador haga `release()` sobre él.
   - `release()` sube el contador del semáforo **del otro** y lo despierta si estaba esperando.
4. **El `sleep()` aleatorio está ahí para la prueba.** Sin él, los dos hilos irían tan deprisa que podrían alternarse por casualidad. Con tiempos distintos en cada ronda, a veces Polo "piensa" antes que Marco, pero aun así tiene que esperar a que le llegue el turno.
5. **Aquí no hay `try`/`finally` con `release()`.** No se protege un recurso que haya que devolver, sino que se **envía una señal**. Además, el `release()` lo hace un hilo distinto del que hace el `acquire()`. Los apuntes recuerdan que Java lo permite (*not fully bracketed*), y es justo lo que se aprovecha en el patrón de señalización.
6. **Los dos hacen el mismo número de rondas.** Así, el último `release()` de Polo deja un permiso en `marcoTurn` que ya no recoge nadie, y no pasa nada. Si Marco hiciera una ronda más que Polo, se quedaría bloqueado para siempre en su último `acquire()` y el `join()` del principal no acabaría nunca.

**`Main`, el que empieza el juego**

1. **Los valores iniciales: 1 y 0.** Con el turno de Marco a 1, Marco puede gritar sin esperar. Con el de Polo a 0, Polo se bloquea en su primer `acquire()` hasta que Marco le pase el turno.
2. **Se arranca primero a Polo.** Es a propósito: aunque Polo empiece a ejecutarse antes, el primero en gritar es **siempre** Marco. El orden de los gritos no depende de `start()`, sino de los semáforos.
3. **`join()` a los dos y "Fin del juego".** El mensaje final sale después de las 20 líneas.

> [!warning] Errores típicos
> - **Los dos semáforos a 1**: los dos pueden gritar a la vez en la primera ronda y se pierde la alternancia.
> - **Los dos a 0**: ninguno puede empezar. Los dos se quedan bloqueados en `acquire()` para siempre (interbloqueo).
> - **Un solo semáforo compartido** (`new Semaphore(1)` como mutex): evita que griten **a la vez**, pero no impone el **orden**. Marco podría coger el permiso dos veces seguidas. Exclusión mutua no es lo mismo que sincronización por turnos.
> - **Pasar los semáforos sin cruzar** (los dos con `(marcoTurn, poloTurn)`): los dos esperan en el mismo semáforo y el turno no llega nunca a Polo.

### Compilación y ejecución

Desde IntelliJ: abrir la carpeta `Tema4_Ejercicio7` y ejecutar `Main`. Desde terminal:

```bash
cd src
javac *.java
java Main
```

#### Ejemplo

Salida real:

```text
Ronda 1 - marco: ¡Marco!
Ronda 1 - polo: ¡Polo!
Ronda 2 - marco: ¡Marco!
Ronda 2 - polo: ¡Polo!
Ronda 3 - marco: ¡Marco!
Ronda 3 - polo: ¡Polo!
Ronda 4 - marco: ¡Marco!
Ronda 4 - polo: ¡Polo!
Ronda 5 - marco: ¡Marco!
Ronda 5 - polo: ¡Polo!
Ronda 6 - marco: ¡Marco!
Ronda 6 - polo: ¡Polo!
Ronda 7 - marco: ¡Marco!
Ronda 7 - polo: ¡Polo!
Ronda 8 - marco: ¡Marco!
Ronda 8 - polo: ¡Polo!
Ronda 9 - marco: ¡Marco!
Ronda 9 - polo: ¡Polo!
Ronda 10 - marco: ¡Marco!
Ronda 10 - polo: ¡Polo!
Fin del juego
```

Y una salida real de la **misma aplicación sin los semáforos** (quitando las líneas de `acquire()` y `release()`), para comparar:

```text
Ronda 1 - marco: ¡Marco!
Ronda 2 - marco: ¡Marco!
Ronda 3 - marco: ¡Marco!
Ronda 1 - polo: ¡Polo!
Ronda 2 - polo: ¡Polo!
Ronda 3 - polo: ¡Polo!
Ronda 4 - polo: ¡Polo!
Ronda 4 - marco: ¡Marco!
...
```

> [!tip] Comprobación
> - **Siempre alternan y empieza Marco**, aunque `main` arranque primero a Polo. La salida se ha comprobado con un script en 5 ejecuciones seguidas: las 5 tienen 20 gritos en el orden Marco, Polo, Marco, Polo…
> - **Sin los semáforos, el orden depende de quién piense más rápido.** En la versión de control, Marco grita tres veces seguidas al principio, y en 3 ejecuciones el mismo jugador grita dos veces seguidas entre 8 y 11 veces por partida. Así se ve que **el orden no lo pone el `sleep()`, sino los semáforos**.
> - Prueba a cambiar los valores iniciales: con `poloTurn = 1` y `marcoTurn = 0` empieza Polo; con los dos a 0 el programa se queda colgado.

---

## Esquema resumen de conceptos clave

| Concepto | Sintaxis | Comportamiento |
|---|---|---|
| Objeto compartido | el mismo `scoreboard` en el constructor de cada tarea | Todos los hilos escriben en el mismo objeto (4.1) |
| Condición de carrera | `counts[i]++` desde varios hilos | Leer + sumar + guardar no es atómico: se pierden incrementos (4.1) |
| Exclusión mutua | `public synchronized void increment(...)` | Un hilo a la vez dentro del método; los demás esperan bloqueados (4.1) |
| Condición de sincronización | `while (plates.isEmpty()) wait();` | Espera a que haya plato **soltando el cerrojo**; siempre en `while` y dentro de `synchronized` (4.2) |
| Notificar | `notifyAll()` tras `plates.add(...)` | Despierta a los hilos en `wait()` sobre ese objeto (4.2) |
| Productor-consumidor en cadena | bandejas `Tray` entre etapas | El destino de una etapa es el origen de la siguiente (pipeline) (4.2) |
| Interrumpir una espera | `friend.interrupt()` | `wait()` y `sleep()` lanzan `InterruptedException` y el hilo termina (4.2) |
| Bloque sincronizado | `synchronized (objeto) { … }` | Sección crítica con el cerrojo de ese objeto (4.3) |
| Operación atómica sobre dos objetos | `synchronized (first) { synchronized (second) { … } }` | Nadie ve el estado intermedio de la transferencia (4.3) |
| Evitar el interbloqueo | cerrojos siempre en el mismo orden (menor id primero) | No se puede formar una espera circular (4.3) |
| Cerrojo reentrante | `withdraw()` dentro del `synchronized` de esa cuenta | Un hilo puede volver a entrar en un cerrojo que ya tiene (4.3) |
| Trabajo lento fuera del cerrojo | `audit()` tras salir de los bloques | Los cerrojos se tienen el mínimo tiempo posible (4.3) |
| Cerrojo explícito | `lock.lock(); try { … } finally { lock.unlock(); }` | Como `synchronized`, pero hay que soltarlo a mano, siempre en `finally` (4.4) |
| Coger sin esperar | `list.isEmpty() ? null : list.remove(0)` | Si no hay recurso, se cancela en vez de bloquearse (4.4) |
| Romper "retener y esperar" | devolver el camión si no hay bahía | Nadie espera con un recurso en la mano: no hay interbloqueo (4.4) |
| Devolver recursos siempre | `try { sleep } finally { release }` | Ni una interrupción deja un recurso perdido (4.4) |
| Condición de un `Lock` | `Condition notEmpty = lock.newCondition();` | "Sala de espera" con nombre; puede haber varias por cerrojo (4.5) |
| Esperar con `Condition` | `while (plates.isEmpty()) notEmpty.await();` | Como `wait()`: suelta el cerrojo y lo recupera al despertar (4.5) |
| Notificar con `Condition` | `notEmpty.signal()` / `signalAll()` | Como `notify()` / `notifyAll()`, pero solo en esa condición (4.5) |
| Multiplex | `new Semaphore(4, true)` + `acquire()` / `release()` | Como mucho 4 hilos a la vez; el resto espera. Justo: entran por orden de llegada (4.6) |
| Mutex con semáforo | `new Semaphore(1)` | Semáforo binario: un hilo a la vez en la sección crítica (4.6) |
| Cuántos frente a cuáles | semáforo + array protegido por el mutex | El semáforo cuenta los recursos libres, pero no dice cuáles son (4.6) |
| Torniquete | `new Semaphore(0)` + `release(n)` | Los hilos esperan hasta que otro abre el paso a `n` de golpe (4.6) |
| Liberar siempre | `acquire(); try { … } finally { release(); }` | `release()` sube el contador aunque no se haya adquirido: Java no avisa (4.6) |
| Señalización | `acquire()` en un hilo, `release()` en otro | Un hilo espera hasta que otro le avisa; el `release()` no lo hace quien adquirió (4.7) |
| Turnos con dos semáforos | `new Semaphore(1)` + `new Semaphore(0)`, cruzados | Solo hay un permiso entre los dos y va pasando de uno a otro; el que está a 1 empieza (4.7) |

## Relaciones

- [[04 - Cerrojos#4.1 Introducción a los sincronizadores]]: por qué hace falta sincronizar y qué mecanismos hay.
- [[04 - Cerrojos#4.3 Cerrojo intrínseco]]: métodos y sentencias `synchronized` (ejercicios 4.1 y 4.3).
- [[04 - Cerrojos#4.6 Condiciones y wait/notify]]: `wait()` y `notifyAll()` en la bandeja del Friegaplatos (ejercicio 4.2).
- [[04 - Cerrojos#4.7 La interfaz Lock]]: `ReentrantLock` (ejercicios 4.4 y 4.5).
- [[04 - Cerrojos#4.8 Condition]]: `await()` y `signal()` (ejercicio 4.5).
- [[04 - Cerrojos#4.11 Semaphore]]: `Semaphore`, sus patrones (multiplex, mutex, torniquete) y el Proyecto Semaphore (ejercicio 4.6); patrones de señalización y rendezvous (ejercicio 4.7).
- [[04 - Cerrojos#4.12 La cena de los filósofos]]: otro problema clásico de interbloqueo con varios recursos (ejercicios 4.3 y 4.4).
- [[01 - Programación concurrente#1.6 Sincronización]]: condición de carrera, sección crítica, exclusión mutua y monitor.
- [[01 - Programación concurrente#5.1 Productor-Consumidor|1.6 → Productor-Consumidor]] y [[03 - Gestión de hilos#9.3 Patrón línea de ensamblado (Pipeline)|3.1 → Pipeline]]: la cadena de bandejas (ejercicios 4.2 y 4.5).
- [[01 - Programación concurrente#1.8 Corrección en los programas concurrentes]]: interbloqueo pasivo (deadlock). Se evita ordenando los cerrojos (ejercicio 4.3) o soltando lo cogido si falta el otro recurso (ejercicio 4.4).
- [[03 - Gestión de hilos#3.7 Esperar la finalización de un hilo]]: `join()` para esperar a todos los hilos antes de mostrar el resultado.
- [[3.E - Ejercicios del Tema 3]]: ejercicios del Tema 3 (hilos sin compartir datos); el 4.1 parte del 3.4.

## Para repasar

- [ ] (4.1) ¿Qué diferencia hay entre el resultado del 3.4 (atributo propio) y el del 4.1 (objeto compartido)?
- [ ] (4.1) ¿Por qué `counts[i]++` no es seguro con varios hilos? ¿Qué tres pasos tiene?
- [ ] (4.1) ¿Qué hace `synchronized` en un método? ¿Qué cerrojo usa?
- [ ] (4.1) ¿Por qué `show()` no necesita ser `synchronized`?
- [ ] (4.1) ¿Qué pasaría si cada `DiceRoller` creara su propio `Scoreboard`?
- [ ] (4.2) ¿Por qué no basta con `synchronized` para que el secador espere a que haya plato?
- [ ] (4.2) ¿Qué tres cosas hace `wait()`? ¿Por qué tiene que soltar el cerrojo?
- [ ] (4.2) ¿Por qué `wait()` va dentro de un `while` y no de un `if`?
- [ ] (4.2) ¿Qué pasa si `put()` no llama a `notifyAll()`?
- [ ] (4.2) ¿Cómo para el organizador si está en `wait()` cuando el cumpleañero llama a `interrupt()`?
- [ ] (4.2) ¿Por qué basta una sola clase `Friend` para los tres amigos?
- [ ] (4.3) ¿Por qué la transferencia necesita los cerrojos de las dos cuentas a la vez?
- [ ] (4.3) ¿Cómo se produciría un interbloqueo si se bloqueara primero la cuenta de origen? ¿Por qué ordenar por id lo evita?
- [ ] (4.3) ¿Por qué la comprobación del saldo tiene que ir en el mismo bloque que el retiro?
- [ ] (4.3) ¿Por qué `transfer()` puede llamar a `withdraw()` sin bloquearse, si los dos piden el cerrojo de la misma cuenta?
- [ ] (4.3) ¿Por qué la auditoría va fuera de los cerrojos? ¿Qué se pierde al hacerlo así?
- [ ] (4.3) ¿Qué invariante comprueba `Main` al final y por qué las transferencias no aparecen en ella?
- [ ] (4.4) ¿Qué diferencia hay entre `ReentrantLock` y `synchronized`? ¿Por qué el `unlock()` va en un `finally`?
- [ ] (4.4) ¿Por qué devolver el camión cuando no hay bahía evita el interbloqueo? ¿Qué condición del deadlock se rompe?
- [ ] (4.4) ¿En qué se diferencia de la solución del 4.3 (ordenar los cerrojos)?
- [ ] (4.4) ¿Por qué durante el transporte no hace falta tener ningún cerrojo?
- [ ] (4.4) ¿Para qué sirve la espera de 100–500 ms tras un transporte fallido?
- [ ] (4.4) ¿Qué demuestra el resumen de recursos que muestra `Main` al terminar?
- [ ] (4.5) ¿Cuál es el equivalente con `Lock`/`Condition` de `synchronized`, `wait()` y `notifyAll()`?
- [ ] (4.5) ¿Qué ventaja tiene `Condition` frente a `wait()`/`notify()`? ¿Cuándo harían falta dos condiciones?
- [ ] (4.5) ¿Por qué `signal()` basta aquí y no hace falta `signalAll()`?
- [ ] (4.5) ¿Qué pasa si se llama a `wait()` sobre un objeto `Condition`?
- [ ] (4.5) ¿Por qué no ha hecho falta cambiar `Friend` ni `Main` respecto al 4.2?
- [ ] (4.6) ¿Por qué el semáforo de la zona de cajas empieza en 4? ¿Qué pasa cuando llega a 0?
- [ ] (4.6) ¿Qué cambia al crear el semáforo con `true`? ¿Por qué hace falta para que sea una cola única?
- [ ] (4.6) Si el semáforo ya limita a 4 clientes, ¿por qué hace falta además el mutex del array de cajas?
- [ ] (4.6) ¿Por qué `takeCheckout()` siempre encuentra una caja libre?
- [ ] (4.6) ¿Por qué `leaveCheckout()` libera primero la caja y después el semáforo de la zona?
- [ ] (4.6) ¿Cómo consigue el torniquete que los 50 clientes lleguen a la vez?
- [ ] (4.6) ¿Qué pasaría si se hiciera un `release()` de más en `checkoutZone`?
- [ ] (4.7) ¿Por qué un semáforo empieza en 1 y el otro en 0? ¿Qué pasa si los dos empiezan en 0? ¿Y en 1?
- [ ] (4.7) ¿Por qué no basta con un solo semáforo usado como mutex para que se alternen?
- [ ] (4.7) ¿Por qué Marco grita el primero aunque se arranque antes a Polo?
- [ ] (4.7) ¿Por qué aquí el `release()` no va en un `finally` ni lo hace el mismo hilo que el `acquire()`?
- [ ] (4.7) ¿Qué pasaría si Marco hiciera una ronda más que Polo?
