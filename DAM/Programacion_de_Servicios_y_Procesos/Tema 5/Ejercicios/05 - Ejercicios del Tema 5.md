---
asignatura: PSyP
tema: 5
tipo: ejercicio
estado: completo
fecha: 2026-11-18
tags:
  - DAM/ejercicio
  - DAM/psyp/barreras
  - DAM/psyp/countdownlatch
  - DAM/psyp/cyclicbarrier
  - DAM/psyp/phaser
  - DAM/psyp/sincronizacion
---

# 05 · Ejercicios del Tema 5: Barreras

> [!info] Asignatura
> [[DAM/Programacion_de_Servicios_y_Procesos/Indice|Programación de Servicios y Procesos]] · Tema 5 · Barreras · [[05 - Barreras#5.1 Barreras de sincronización|Apuntes del Tema (5.1)]]
> Ejercicio anterior: [[04 - Ejercicios del Tema 4]]
> **Ruta fuente:** `/home/dublem/Documentos/Programas_clase/procesos/` (un proyecto IntelliJ por ejercicio: `Tema5_Ejercicio1/`, `Tema5_Ejercicio2/`, `Tema5_Ejercicio3/`)

> [!note] Soluciones propias
> Estos ejercicios no tenían proyecto en `Programas_clase/`: los proyectos se crearon para esta nota a partir de los proyectos de los apuntes (Proyecto CountDownLatch, Proyecto CyclicBarrier y Proyecto Phaser).

## Índice de Ejercicios

- [[#Ejercicio 5.1 · Regalo para la maestra con CountDownLatch]]
- [[#Ejercicio 5.2 · Etapa ciclista con CyclicBarrier]]
- [[#Ejercicio 5.3 · Etapa ciclista con Phaser]]

---

## Ejercicio 5.1 · Regalo para la maestra con CountDownLatch

> [!question] Enunciado (copiado de Moodle)
> 1. Lee los apartados 5.1 y 5.2 de los apuntes.
> 2. Desarrolla una aplicación que usando un objeto CountDownLatch simule la siguiente situación: 5 alumnos compañeros de primaria deciden comprarle un regalo en común a su maestra. Para ello deberán conseguir cada uno de ellos unos cuantos euros. Supón que en conseguir unos cuantos euros cada alumno tarda un tiempo aleatorio entre 3 y 10 segundos. Además el número de euros que consigue cada alumno es también aleatorio (entre 2 y 5 euros). Cada amigo, cuando termina de conseguir los euros lo entrega al monto total, mostrando por pantalla en qué instante, qué amigo y cuanto aporta, tras lo que simplemente finaliza su ejecución. El hermano mayor de uno de los alumnos debe mostrar un mensaje indicativo de que está esperando a que se recauden los 10 euros que son necesario para comprar el regalo. En cuanto se hayan recaudado al menos 10 euros, independientemente de que a todos los alumnos les haya dado tiempo a aportado algo o no, el hermano mayor mostrará un mensaje indicando que se dirige hacia la tienda para comprar el regalo, mostrando por pantalla el instante en el que eso sucede.

> [!info] Proyecto
> **Proyecto IntelliJ:** `Tema5_Ejercicio1`
> **Ruta fuente:** `/home/dublem/Documentos/Programas_clase/procesos/Tema5_Ejercicio1/src/`
> **Apuntes:** [[05 - Barreras#5.1 Barreras de sincronización]], [[05 - Barreras#5.2 CountDownLatch]] y su [[05 - Barreras#Proyecto CountDownLatch|Proyecto CountDownLatch]].

### Punto de partida: el quorum del Proyecto CountDownLatch

- El ejercicio es **el mismo problema que el proyecto de los apuntes** con otros nombres. Allí la reunión no empieza hasta que haya un quorum de al menos 10 participantes, vengan del país que vengan. Aquí el hermano no va a la tienda hasta que haya al menos 10 euros, los ponga quien los ponga.
- **Lo que se cuenta son euros, no alumnos.** Los apuntes lo dicen así: un `CountDownLatch` *"no sincroniza hilos en un determinado punto de ejecución, sino que bloquea el avance de hilos hasta que ocurra un determinado número de eventos, independientemente de en qué hilos se generen"*. Aquí el evento es "ha entrado un euro". Por eso el pestillo se crea con `new CountDownLatch(10)` y no con `new CountDownLatch(5)`.
- **Cada alumno llama a `countDown()` tantas veces como euros aporta.** Un alumno que trae 4 euros baja la cuenta 4 veces. Los apuntes avisan de que un hilo puede llamar a `countDown()` más de una vez.
- **Si `countDown()` se hace más veces de la cuenta, no pasa nada.** Si al final hay 17 euros, sobran 7 llamadas. Cuando el contador llega a 0, el `CountDownLatch` ya se ha abierto y deja de hacer caso (es de un solo uso, *one-shot*).
- **Con `join()` no se podría.** Esperar a los 5 alumnos sería esperar a que **terminen todos** (sincronización final). El enunciado pide que el hermano salga **en cuanto haya 10 euros**, aunque falten alumnos por aportar ([[05 - Barreras#5.1 Barreras de sincronización|5.1]]).

> [!example] Analogía
> El hermano mayor tiene una **hucha con 10 casillas** dibujadas. Cada euro que entra tacha una casilla. El hermano está sentado en la puerta (`await()`) y no se levanta hasta que no queda ninguna casilla sin tachar. Si luego llegan más euros, ya no hay casillas que tachar, pero el dinero entra igual en la hucha (el total sigue subiendo).

### Clases y métodos introducidos

| Elemento | Para qué se usa aquí | Apuntes |
|---|---|---|
| `new CountDownLatch(target)` | Pestillo con una cuenta atrás de 10: una por euro que falta | [[05 - Barreras#CountDownLatch\|5.2 → CountDownLatch]] |
| `targetReached.countDown()` (en un `for`) | Cada euro aportado baja la cuenta en 1; un alumno la baja varias veces | [[05 - Barreras#CountDownLatch\|5.2 → CountDownLatch]] |
| `targetReached.await()` | El hermano mayor se bloquea hasta que la cuenta llega a 0 | [[05 - Barreras#CountDownLatch\|5.2 → CountDownLatch]] |
| `synchronized` en `contribute()` y `getTotal()` | El total es un dato compartido por 5 hilos: sumar y mostrar sin condición de carrera | [[04 - Cerrojos#4.3 Cerrojo intrínseco]] |
| `ThreadLocalRandom.current().nextInt(origen, límite)` | Segundos (3–10) y euros (2–5) aleatorios; el límite **no** se incluye | [[05 - Barreras#Proyecto CountDownLatch\|5.2 → Proyecto CountDownLatch]] |
| `TimeUnit.SECONDS.sleep(...)` | Simular lo que tarda cada alumno en conseguir el dinero | [[03 - Gestión de hilos#2. Dormir un hilo\|3.6 → Dormir un hilo]] |
| `LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"))` | Mostrar el instante de cada aportación y de la salida hacia la tienda | — |

### Código fuente (`Tema5_Ejercicio1/src/GiftFund.java`)

```java
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.CountDownLatch;

// Monto común del regalo: guarda el total recaudado y abre el pestillo cuando se llega al objetivo
public class GiftFund {

    private static final DateTimeFormatter TIME_FORMAT = DateTimeFormatter.ofPattern("HH:mm:ss");

    private final int target;
    // Una cuenta atrás por cada euro que falta: cada euro aportado es un countDown()
    private final CountDownLatch targetReached;
    private int total = 0;

    public GiftFund(int target) {
        this.target = target;
        this.targetReached = new CountDownLatch(target);
    }

    // Lo llama cada alumno al entregar sus euros
    public synchronized void contribute(String student, int euros) {
        total += euros;
        System.out.printf("[%s] %s aporta %d euros (total: %d euros)\n", now(), student, euros, total);
        // Un mismo hilo puede llamar a countDown() varias veces: una por euro.
        // Cuando la cuenta llega a 0, las llamadas de más no hacen nada
        for (int i = 0; i < euros; i++) {
            targetReached.countDown();
        }
    }

    // Bloquea al hilo que la llama hasta que se hayan recaudado al menos 'target' euros
    public void waitForTarget() throws InterruptedException {
        targetReached.await();
    }

    public synchronized int getTotal() {
        return total;
    }

    public int getTarget() {
        return target;
    }

    public String now() {
        return LocalTime.now().format(TIME_FORMAT);
    }

}
```

### Código fuente (`Tema5_Ejercicio1/src/Student.java`)

```java
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;

// Alumno: tarda entre 3 y 10 segundos en conseguir entre 2 y 5 euros, los entrega y termina
public class Student implements Runnable {

    private final String name;
    private final GiftFund fund;

    public Student(String name, GiftFund fund) {
        this.name = name;
        this.fund = fund;
    }

    @Override
    public void run() {
        try {
            // Tiempo aleatorio en conseguir el dinero: entre 3 y 10 segundos (ambos incluidos)
            TimeUnit.SECONDS.sleep(ThreadLocalRandom.current().nextInt(3, 11));
            // Euros conseguidos: entre 2 y 5 (ambos incluidos)
            int euros = ThreadLocalRandom.current().nextInt(2, 6);
            fund.contribute(name, euros);
        } catch (InterruptedException e) {
            System.out.printf("%s no ha podido conseguir el dinero\n", name);
        }
    }

}
```

### Código fuente (`Tema5_Ejercicio1/src/OlderBrother.java`)

```java
// Hermano mayor de uno de los alumnos: espera a que se recaude el dinero y va a la tienda
public class OlderBrother implements Runnable {

    private final String siblingName;
    private final GiftFund fund;

    public OlderBrother(String siblingName, GiftFund fund) {
        this.siblingName = siblingName;
        this.fund = fund;
    }

    @Override
    public void run() {
        System.out.printf("[%s] El hermano mayor de %s espera a que se recauden %d euros\n",
                fund.now(), siblingName, fund.getTarget());
        try {
            // Se bloquea hasta que la cuenta atrás del CountDownLatch llega a 0
            fund.waitForTarget();
            System.out.printf("[%s] Ya hay %d euros: el hermano mayor de %s se dirige a la tienda a comprar el regalo\n",
                    fund.now(), fund.getTotal(), siblingName);
        } catch (InterruptedException e) {
            System.out.println("El hermano mayor deja de esperar");
        }
    }

}
```

### Código fuente (`Tema5_Ejercicio1/src/Main.java`)

```java
public class Main {

    private static final int GIFT_PRICE = 10;
    private static final String[] STUDENTS = {"Ana", "Luis", "Marta", "Pablo", "Sara"};

    public static void main(String[] args) {
        GiftFund fund = new GiftFund(GIFT_PRICE);

        // El hermano mayor arranca primero: así su mensaje de espera sale antes que las aportaciones
        new Thread(new OlderBrother("Pablo", fund), "hermano").start();
        for (String name : STUDENTS) {
            new Thread(new Student(name, fund), name).start();
        }
    }

}
```

### Explicación paso a paso

**`GiftFund`, el monto común**

1. **Es el objeto compartido.** Los 5 alumnos y el hermano reciben **el mismo** `GiftFund` en el constructor, igual que el `MeetingSession` del proyecto de los apuntes. Dentro van el total en euros y el `CountDownLatch`.
2. **El pestillo se crea con el precio del regalo.** `new CountDownLatch(10)` = "hacen falta 10 eventos". Cada euro es un evento.
3. **`contribute()` hace tres cosas:** suma los euros al total, muestra el mensaje con el instante, el alumno y lo que aporta, y baja la cuenta atrás una vez por euro.
4. **¿Por qué `synchronized`?** El `CountDownLatch` es seguro con varios hilos, pero `total += euros` **no** lo es: es leer, sumar y guardar, y si dos alumnos aportan en el mismo segundo se podría perder una suma (es la condición de carrera del 4.1). El `synchronized` también hace que el mensaje de cada aportación salga con el total correcto, sin mezclarse con otro.
5. **El orden dentro de `contribute()` importa.** Primero se imprime la aportación y **después** se hace `countDown()`. Así, el mensaje del alumno que completa los 10 euros sale siempre **antes** que el del hermano. Si se hiciera al revés, el hermano podría despertarse y escribir "voy a la tienda" antes de que se viera quién puso el último euro.
6. **`waitForTarget()` solo envuelve el `await()`.** Así el hermano no tiene que saber que dentro hay un `CountDownLatch`; solo pide "avísame cuando haya dinero".
7. **`now()` da la hora como `HH:mm:ss`.** Es el "instante" que pide el enunciado. Va aquí para que alumnos y hermano escriban la hora con el mismo formato.

**`Student`, cada alumno**

1. **Duerme entre 3 y 10 segundos.** `nextInt(3, 11)` da un número de 3 a 10: el segundo parámetro **no se incluye**, por eso es 11.
2. **Consigue entre 2 y 5 euros** con `nextInt(2, 6)`, por el mismo motivo.
3. **Entrega el dinero y termina.** Después de `contribute()`, el `run()` acaba y el hilo muere: el alumno *"simplemente finaliza su ejecución"*. No espera a nadie.

**`OlderBrother`, el hermano mayor**

1. **Primero avisa de que espera** y muestra el objetivo (`getTarget()`).
2. **`waitForTarget()` lo bloquea** hasta que la cuenta llega a 0. Mientras tanto no gasta CPU: está suspendido, no comprobando en bucle (no es espera activa).
3. **Al despertar, escribe la hora y el total.** El total puede ser 10 o más (en la prueba sale 11 cuando la última aportación pasa de 8 a 11).
4. **No espera a los alumnos que faltan.** Si a Pablo le toca tardar 10 segundos y ya hay 10 euros antes, el hermano sale hacia la tienda y Pablo aporta después. Es lo que pide el *"independientemente de que a todos los alumnos les haya dado tiempo a aportar"*.

**`Main`**

1. **Crea el monto con `GIFT_PRICE = 10`** y lanza primero al hermano y luego a los 5 alumnos, cada uno en su hilo con su nombre.
2. **No hace `join()`.** No hay nada que mostrar al final: el programa termina solo cuando acaban los 6 hilos.

> [!tip] ¿Siempre se llega a 10 euros?
> Sí. Como mínimo, cada alumno aporta 2 euros: 5 × 2 = **10**. En el peor caso, el hermano sale justo cuando aporta el quinto alumno. Si el mínimo fuera 1 euro, podría pasar que no se llegara nunca a 10: el hermano se quedaría bloqueado en `await()` para siempre y el programa no terminaría. Para eso existe `await(timeout, timeUnit)` ([[05 - Barreras#CountDownLatch|5.2]]), que se rinde pasado un tiempo y devuelve `false`.

> [!warning] Errores típicos
> - **`new CountDownLatch(5)` y un `countDown()` por alumno**: el hermano esperaría a que aportaran **todos**, aunque ya hubiera 10 euros con tres alumnos. Es lo mismo que hacer `join()` a los 5.
> - **Un solo `countDown()` por alumno con `new CountDownLatch(10)`**: harían falta 10 alumnos y solo hay 5, así que el hermano se quedaría esperando para siempre.
> - **Comprobar el total en un bucle** (`while (total < 10) {}`): es espera activa, gasta CPU sin hacer nada y, sin `volatile` o `synchronized`, el hermano podría no ver nunca el total actualizado ([[04 - Cerrojos#4.5 Espera activa (spin waiting)|4.5]]).
> - **Hacer `countDown()` antes de imprimir**: el mensaje del hermano puede salir antes que el del alumno que completó los 10 euros.

### Compilación y ejecución

Desde IntelliJ: abrir la carpeta `Tema5_Ejercicio1` y ejecutar `Main`. Desde terminal:

```bash
cd src
javac *.java
java Main
```

#### Ejemplo

Tres salidas reales seguidas:

```text
[20:27:36] El hermano mayor de Pablo espera a que se recauden 10 euros
[20:27:39] Luis aporta 2 euros (total: 2 euros)
[20:27:39] Ana aporta 3 euros (total: 5 euros)
[20:27:42] Sara aporta 3 euros (total: 8 euros)
[20:27:42] Marta aporta 3 euros (total: 11 euros)
[20:27:42] Ya hay 11 euros: el hermano mayor de Pablo se dirige a la tienda a comprar el regalo
[20:27:43] Pablo aporta 4 euros (total: 15 euros)
```

```text
[20:27:43] El hermano mayor de Pablo espera a que se recauden 10 euros
[20:27:46] Luis aporta 4 euros (total: 4 euros)
[20:27:47] Marta aporta 4 euros (total: 8 euros)
[20:27:47] Sara aporta 2 euros (total: 10 euros)
[20:27:47] Ya hay 10 euros: el hermano mayor de Pablo se dirige a la tienda a comprar el regalo
[20:27:50] Ana aporta 3 euros (total: 13 euros)
[20:27:53] Pablo aporta 3 euros (total: 16 euros)
```

```text
[20:27:53] El hermano mayor de Pablo espera a que se recauden 10 euros
[20:27:58] Ana aporta 5 euros (total: 5 euros)
[20:27:59] Sara aporta 5 euros (total: 10 euros)
[20:27:59] Ya hay 10 euros: el hermano mayor de Pablo se dirige a la tienda a comprar el regalo
[20:28:00] Luis aporta 2 euros (total: 12 euros)
[20:28:00] Marta aporta 3 euros (total: 15 euros)
[20:28:02] Pablo aporta 2 euros (total: 17 euros)
```

> [!tip] Comprobación
> - **El hermano sale en el mismo segundo en que el total llega a 10 o más**, y siempre justo después de la línea del alumno que lo completa.
> - **No espera a todos.** En la tercera ejecución bastan dos alumnos (Ana y Sara, 5 + 5) y los otros tres aportan después de que el hermano se haya ido.
> - **Los `countDown()` de más no rompen nada.** En la primera ejecución se llega a 15 euros con un pestillo de 10, y en la tercera a 17: las llamadas sobrantes no tienen efecto.
> - Prueba a cambiar `GIFT_PRICE` a 30: como el máximo posible es 5 × 5 = 25, el hermano se queda esperando y el programa no termina nunca.

---

## Ejercicio 5.2 · Etapa ciclista con CyclicBarrier

> [!question] Enunciado (copiado de Moodle)
> 1. Lee el apartado 5.3 de los apuntes.
> 2. Desarrolla una aplicación que usando un objeto CyclicBarrier simule la siguiente situación:
> - 10 amigos ciclistas deciden aprovechar el domingo para hacer una etapa ciclista y así practicar su deporte favorito. Para ello deciden quedar a una hora determinada en una gasolinera concreta de la ciudad para comenzar la etapa a partir de ahí.
> - Cuando un ciclista sale de su casa muestra un mensaje incluyendo el instante y su nombre. Simula el tiempo que un ciclista llega a dicha gasolinera con un tiempo aleatorio entre 1 y 3 segundos.
> - Conforme un ciclista llega a la gasolinera lo indica con un mensaje indicando el instante y su nombre, y se pone a esperar hasta que hayan llegado los 10 amigos ciclistas.
> - Cuando dicho evento se produce, se debe mostrar un mensaje indicativo de "Comienza la etapa", incluyendo el instante y el nombre del hilo en el que se ejecute dicho mensaje. En ese momento todos los amigos comienzan la etapa.
> - Los amigos han acordado que el punto de reunión sea en una determinada venta situada en la ruta de la etapa. Simula el tiempo que un ciclista llega a dicha venta desde la gasolinera con un tiempo aleatorio entre 5 y 10 segundos.
> - Conforme un ciclista llega a la venta lo indica con un mensaje indicando el instante y su nombre, y se pone a esperar hasta que hayan llegado los 10 amigos ciclistas.
> - Cuando dicho evento se produce, se debe mostrar un mensaje indicativo de "De vuelta a casa", incluyendo el instante y el nombre de hilo en el que se ejecute dicho mensaje. En ese momento todos los amigos toman el camino de vuelta hacia la gasolinera de la que partieron.
> - Simula el tiempo que un ciclista tarda en llegar desde la venta de vuelta hasta la gasolinera con un tiempo aleatorio entre 5 y 10 segundos.
> - Conforme un ciclista llega de vuelta a la gasolinera lo indica con un mensaje indicando el instante y su nombre, y se pone a esperar hasta que hayan llegado los 10 amigos ciclistas.
> - Cuando dicho evento se produce, se debe mostrar un mensaje indicativo de "Etapa finalizada", incluyendo el instante y el nombre del hilo en el que se ejecute dicho mensaje. Tras ello, cada amigo emprende su camino a casa.
> - Simula el tiempo que un ciclista llega desde la gasolinera a casa con un tiempo aleatorio entre 1 y 3 segundos.
> - Cuando un ciclista llega a casa muestra un mensaje "Ya en casa", indicando el instante y su nombre, y finaliza su ejecución.

> [!info] Proyecto
> **Proyecto IntelliJ:** `Tema5_Ejercicio2`
> **Ruta fuente:** `/home/dublem/Documentos/Programas_clase/procesos/Tema5_Ejercicio2/src/`
> **Apuntes:** [[05 - Barreras#5.3 CyclicBarrier]] y su [[05 - Barreras#Proyecto CyclicBarrier|Proyecto CyclicBarrier]] (los tres amigos y las dos cervezas).

### Punto de partida: del 5.1 a una barrera que se reutiliza

- **Ahora se esperan hilos, no eventos.** En el 5.1 daba igual quién aportara los euros. Aquí no se sale de la gasolinera hasta que estén **los 10 ciclistas**: cada ciclista aporta **una sola llegada** a la barrera. Es la diferencia que marcan los apuntes entre `CountDownLatch` y `CyclicBarrier` ([[05 - Barreras#CyclicBarrier|5.3]]).
- **Hay tres puntos de encuentro** (gasolinera, venta y vuelta a la gasolinera) y **una sola barrera**. `CyclicBarrier` es **cíclica**: cuando llega el décimo ciclista, se abre y su contador vuelve sola a 10, lista para el siguiente punto. Con `CountDownLatch` harían falta tres objetos, porque es de un solo uso.
- **Los mensajes "Comienza la etapa", "De vuelta a casa" y "Etapa finalizada" son la acción de la barrera.** Es el `Runnable` que se pasa al constructor: se ejecuta **una sola vez** cada vez que se abre la barrera, **en el hilo del último ciclista en llegar** y antes de despertar a los demás. Por eso el enunciado pide mostrar *"el nombre del hilo en el que se ejecute dicho mensaje"*: será el del ciclista que ha llegado el último a ese punto.
- **Es el Proyecto CyclicBarrier de los apuntes con más fases.** Allí eran 3 amigos y 2 cervezas con una `OpenedBarrierAction`. Aquí son 10 ciclistas y 3 puntos de encuentro con una `StageAction`.

> [!example] Analogía
> La barrera es el **capitán del grupo** con una lista de 10 nombres. Cada ciclista que llega se apunta y se queda esperando. Cuando se apunta el décimo, ese ciclista grita "¡Comienza la etapa!" (la acción de la barrera) y todos salen a la vez. El capitán borra la lista y la usa otra vez en la venta y en la vuelta a la gasolinera.

### Clases y métodos introducidos

| Elemento | Para qué se usa aquí | Apuntes |
|---|---|---|
| `new CyclicBarrier(10, new StageAction(clock))` | Barrera para los 10 ciclistas con una acción que se ejecuta cada vez que se abre | [[05 - Barreras#CyclicBarrier\|5.3 → CyclicBarrier]] |
| `meetingPoint.await()` | El ciclista llega a un punto y espera al resto; la barrera se reinicia sola al abrirse | [[05 - Barreras#CyclicBarrier\|5.3 → CyclicBarrier]] |
| `StageAction implements Runnable` | Muestra el mensaje de cada apertura en el hilo del último en llegar | [[05 - Barreras#Proyecto CyclicBarrier\|5.3 → Proyecto CyclicBarrier]] |
| `BrokenBarrierException` | Avisa a los que esperan de que un compañero no va a llegar (barrera rota) | [[05 - Barreras#CyclicBarrier\|5.3 → CyclicBarrier]] |
| `Thread.currentThread().interrupt()` + `await()` | Romper la barrera a propósito cuando un ciclista abandona fuera de ella | [[03 - Gestión de hilos#5. Interrupción y métodos bloqueantes\|3.5 → Interrupción y métodos bloqueantes]] |
| `new Thread(tarea, nombre)` | El hilo se llama como el ciclista: así el mensaje de la barrera dice quién llegó el último | [[03 - Gestión de hilos#3. Acceso desde el Runnable al hilo\|3.3 → Acceso al hilo]] |
| `Clock` | Un objeto compartido que da la hora `HH:mm:ss` para todos los mensajes | — |

### Código fuente (`Tema5_Ejercicio2/src/Clock.java`)

```java
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

// Reloj compartido: da el instante actual con el mismo formato para todos los mensajes
public class Clock {

    private final DateTimeFormatter format = DateTimeFormatter.ofPattern("HH:mm:ss");

    public String now() {
        return LocalTime.now().format(format);
    }

}
```

### Código fuente (`Tema5_Ejercicio2/src/StageAction.java`)

```java
// Acción de la barrera: la ejecuta el último ciclista en llegar, justo antes de que se abra la barrera
public class StageAction implements Runnable {

    // Un mensaje por cada vez que se abre la barrera (gasolinera, venta y vuelta a la gasolinera)
    private final String[] messages = {"Comienza la etapa", "De vuelta a casa", "Etapa finalizada"};
    private final Clock clock;
    private int opening = 0;

    public StageAction(Clock clock) {
        this.clock = clock;
    }

    @Override
    public void run() {
        // El hilo que la ejecuta es el del último ciclista que ha llamado a await()
        System.out.printf("[%s] *** %s *** (hilo: %s)\n",
                clock.now(), messages[opening], Thread.currentThread().getName());
        opening++;
    }

}
```

### Código fuente (`Tema5_Ejercicio2/src/Cyclist.java`)

```java
import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;

// Ciclista: va a la gasolinera, a la venta, vuelve a la gasolinera y a casa, esperando al grupo en cada punto
public class Cyclist implements Runnable {

    private final CyclicBarrier meetingPoint;
    private final Clock clock;

    public Cyclist(CyclicBarrier meetingPoint, Clock clock) {
        this.meetingPoint = meetingPoint;
        this.clock = clock;
    }

    @Override
    public void run() {
        String name = Thread.currentThread().getName();
        System.out.printf("[%s] %s sale de casa\n", clock.now(), name);
        try {
            // La misma barrera se usa tres veces: se reinicia sola cada vez que se abre
            rideAndWait(1, 3, "llega a la gasolinera");
            rideAndWait(5, 10, "llega a la venta");
            rideAndWait(5, 10, "llega de vuelta a la gasolinera");
            ride(1, 3);
            System.out.printf("[%s] %s: Ya en casa\n", clock.now(), name);
        } catch (InterruptedException e) {
            System.out.printf("[%s] %s ha sido interrumpido y abandona la etapa\n", clock.now(), name);
            breakMeetingPoint();
        } catch (BrokenBarrierException e) {
            System.out.printf("[%s] %s deja de esperar: un compañero ha abandonado\n", clock.now(), name);
        }
    }

    // Pedalea hasta el siguiente punto, lo anuncia y espera a que lleguen todos
    private void rideAndWait(int minSeconds, int maxSeconds, String arrival)
            throws InterruptedException, BrokenBarrierException {
        ride(minSeconds, maxSeconds);
        System.out.printf("[%s] %s %s\n", clock.now(), Thread.currentThread().getName(), arrival);
        meetingPoint.await();
    }

    // Si el ciclista abandona mientras pedalea (en sleep()), la barrera no se entera y los demás esperarían
    // para siempre. Llamar a await() con el hilo marcado para interrupción rompe la barrera al instante:
    // los que esperan reciben BrokenBarrierException y los que lleguen después también
    private void breakMeetingPoint() {
        Thread.currentThread().interrupt();
        try {
            meetingPoint.await();
        } catch (InterruptedException | BrokenBarrierException ignored) {
            // Lo esperado: la barrera ya queda rota
        }
    }

    // Simula el trayecto con un tiempo aleatorio entre minSeconds y maxSeconds (ambos incluidos)
    private void ride(int minSeconds, int maxSeconds) throws InterruptedException {
        TimeUnit.SECONDS.sleep(ThreadLocalRandom.current().nextInt(minSeconds, maxSeconds + 1));
    }

}
```

### Código fuente (`Tema5_Ejercicio2/src/Main.java`)

```java
import java.util.concurrent.CyclicBarrier;

public class Main {

    private static final String[] CYCLISTS = {
            "Ana", "Luis", "Marta", "Pablo", "Sara", "Javier", "Lucía", "Diego", "Elena", "Carlos"
    };

    public static void main(String[] args) {
        Clock clock = new Clock();
        // Una sola barrera para los 10 ciclistas; al abrirse ejecuta StageAction en el último en llegar
        CyclicBarrier meetingPoint = new CyclicBarrier(CYCLISTS.length, new StageAction(clock));

        for (String name : CYCLISTS) {
            // El nombre del hilo es el del ciclista: así se ve qué hilo ejecuta la acción de la barrera
            new Thread(new Cyclist(meetingPoint, clock), name).start();
        }
    }

}
```

### Explicación paso a paso

**`StageAction`, la acción de la barrera**

1. **Es un `Runnable` normal**, pero no se lanza con un `Thread`: se le pasa al constructor de la `CyclicBarrier` y es **la barrera** la que llama a su `run()` cada vez que se abre.
2. **Lleva la cuenta de qué apertura es** (`opening`) para elegir el mensaje: la primera vez "Comienza la etapa", la segunda "De vuelta a casa" y la tercera "Etapa finalizada".
3. **¿Por qué `opening` no necesita `synchronized`?** Porque la acción se ejecuta **una sola vez por apertura** y siempre mientras los otros 9 ciclistas están parados en la barrera. Nunca la ejecutan dos hilos a la vez.
4. **`Thread.currentThread().getName()` da el nombre del último en llegar.** Los apuntes lo explican así: la acción se ejecuta *"en dicho hilo"*, el último que llama a `await()`, *"antes de reactivar a los hilos que estaban esperando"*. En la salida de ejemplo se ve que el hilo cambia en cada punto (Diego, Diego, Luis): siempre es el que llegó el último.

**`Cyclist`, cada ciclista**

1. **Sale de casa** y lo anuncia con la hora y su nombre (el del hilo).
2. **`rideAndWait()` se repite tres veces.** Cada vez pedalea un tiempo aleatorio (`ride()`), anuncia dónde ha llegado y hace `meetingPoint.await()`. Los tramos son los del enunciado: 1–3 s hasta la gasolinera, 5–10 s hasta la venta y 5–10 s de vuelta.
3. **Las tres llamadas usan la misma barrera.** No hay que crear otra ni llamar a `reset()`: al abrirse, el contador vuelve solo a 10.
4. **El último tramo no tiene `await()`.** Desde la gasolinera, cada uno va a su casa sin esperar a nadie, dice "Ya en casa" y termina.
5. **`ride()` suma 1 al máximo** (`nextInt(min, max + 1)`) porque el segundo parámetro de `nextInt` no se incluye. Así `ride(1, 3)` da 1, 2 o 3 segundos.

**Qué pasa si un ciclista abandona**

1. **Si lo interrumpen mientras espera en la barrera**, `await()` lanza `InterruptedException` y la barrera **se rompe** sola. Los que estaban esperando reciben `BrokenBarrierException` y terminan con "deja de esperar".
2. **Pero si lo interrumpen mientras pedalea** (en el `sleep()`), la barrera no se entera de nada. Seguiría esperando 10 llegadas que no se van a dar nunca, y los otros 9 ciclistas se quedarían parados en la venta para siempre. Este fallo salió en una prueba, al interrumpir a un ciclista a los 6 segundos.
3. **`breakMeetingPoint()` lo arregla rompiendo la barrera a mano.** Se vuelve a marcar el hilo para interrupción (`interrupt()`, porque al lanzarse la excepción la marca se borra) y se llama a `await()`. Los apuntes dicen que si el hilo *"ya había sido marcado para interrupción antes de llamar a estos métodos"* se lanza la excepción enseguida, y entonces la barrera pasa a **rota**.
4. **La barrera rota se queda rota.** Los que estaban esperando se despiertan con `BrokenBarrierException`, y los que lleguen después también la reciben nada más llamar a `await()`, sin bloquearse.
5. **¿Por qué no `reset()`?** `reset()` despierta con excepción a los que **ya** esperan, pero deja la barrera como nueva. Un ciclista que llegara después se quedaría esperando para siempre.

**`Main`**

1. **Crea el reloj y la barrera** con `CYCLISTS.length` (10) participantes y la `StageAction`.
2. **Lanza un hilo por ciclista con su nombre.** No hace `join()`: el programa acaba cuando los 10 llegan a casa.

> [!warning] Errores típicos
> - **Crear la barrera con un número distinto de 10**: con 9, la etapa empezaría sin esperar al último y se mezclarían los grupos de los puntos siguientes; con 11, nadie saldría nunca de la gasolinera.
> - **Imprimir "Comienza la etapa" dentro de `Cyclist` después del `await()`**: saldría 10 veces, una por ciclista. La acción de la barrera se ejecuta **una sola vez**.
> - **Usar `CountDownLatch`**: haría falta uno por cada punto de encuentro, porque no se reinicia.
> - **No tratar la interrupción fuera del `await()`**: si un ciclista abandona pedaleando, los demás se quedan bloqueados para siempre (ver arriba).

### Compilación y ejecución

Desde IntelliJ: abrir la carpeta `Tema5_Ejercicio2` y ejecutar `Main`. Desde terminal:

```bash
cd src
javac *.java
java Main
```

#### Ejemplo

Salida real (dura unos 26 segundos):

```text
[20:35:43] Lucía sale de casa
[20:35:43] Luis sale de casa
[20:35:43] Sara sale de casa
[20:35:43] Carlos sale de casa
[20:35:43] Javier sale de casa
[20:35:43] Elena sale de casa
[20:35:43] Marta sale de casa
[20:35:43] Ana sale de casa
[20:35:43] Pablo sale de casa
[20:35:43] Diego sale de casa
[20:35:44] Marta llega a la gasolinera
[20:35:44] Carlos llega a la gasolinera
[20:35:45] Elena llega a la gasolinera
[20:35:45] Sara llega a la gasolinera
[20:35:45] Ana llega a la gasolinera
[20:35:46] Javier llega a la gasolinera
[20:35:46] Luis llega a la gasolinera
[20:35:46] Lucía llega a la gasolinera
[20:35:46] Pablo llega a la gasolinera
[20:35:46] Diego llega a la gasolinera
[20:35:46] *** Comienza la etapa *** (hilo: Diego)
[20:35:51] Marta llega a la venta
[20:35:52] Carlos llega a la venta
[20:35:52] Elena llega a la venta
[20:35:52] Javier llega a la venta
[20:35:52] Pablo llega a la venta
[20:35:53] Luis llega a la venta
[20:35:54] Lucía llega a la venta
[20:35:55] Sara llega a la venta
[20:35:55] Ana llega a la venta
[20:35:56] Diego llega a la venta
[20:35:56] *** De vuelta a casa *** (hilo: Diego)
[20:36:01] Marta llega de vuelta a la gasolinera
[20:36:01] Javier llega de vuelta a la gasolinera
[20:36:01] Lucía llega de vuelta a la gasolinera
[20:36:03] Ana llega de vuelta a la gasolinera
[20:36:03] Sara llega de vuelta a la gasolinera
[20:36:05] Pablo llega de vuelta a la gasolinera
[20:36:06] Diego llega de vuelta a la gasolinera
[20:36:06] Carlos llega de vuelta a la gasolinera
[20:36:06] Elena llega de vuelta a la gasolinera
[20:36:06] Luis llega de vuelta a la gasolinera
[20:36:06] *** Etapa finalizada *** (hilo: Luis)
[20:36:07] Marta: Ya en casa
[20:36:07] Javier: Ya en casa
[20:36:07] Luis: Ya en casa
[20:36:08] Ana: Ya en casa
[20:36:08] Sara: Ya en casa
[20:36:09] Lucía: Ya en casa
[20:36:09] Elena: Ya en casa
[20:36:09] Pablo: Ya en casa
[20:36:09] Diego: Ya en casa
[20:36:09] Carlos: Ya en casa
```

Y una prueba aparte con 3 ciclistas, interrumpiendo a Ana a los 6 segundos, cuando ya ha salido de la gasolinera:

```text
[20:35:32] *** Comienza la etapa *** (hilo: Marta)
[20:35:35] Ana ha sido interrumpido y abandona la etapa
[20:35:38] Luis llega a la venta
[20:35:38] Marta llega a la venta
[20:35:38] Luis deja de esperar: un compañero ha abandonado
[20:35:38] Marta deja de esperar: un compañero ha abandonado
```

> [!tip] Comprobación
> - **Nadie sale de un punto hasta que han llegado los 10.** Diego llega el último a la gasolinera (20:35:46) y la etapa empieza en ese mismo segundo. En la venta, el primero llega a las 20:35:51 y no se sale hasta las 20:35:56.
> - **Cada mensaje de la barrera sale una sola vez y en el hilo del último en llegar**: Diego en la gasolinera y en la venta, Luis en la vuelta.
> - **La misma barrera sirve para los tres puntos**, sin crear otra ni llamar a `reset()`.
> - **En la prueba de abandono**, Luis y Marta llegan a la venta después de que Ana haya roto la barrera, y en vez de quedarse esperando terminan al instante. Sin `breakMeetingPoint()`, la misma prueba se quedaba colgada para siempre.

---

## Ejercicio 5.3 · Etapa ciclista con Phaser

> [!question] Enunciado (copiado de Moodle)
> 1. Lee el apartado 5.4 de los apuntes.
> 2. Desarrolla una aplicación similar a la anterior, pero usando un objeto Phaser en vez de un CyclicBarrier, pero en el que además participan tres nuevos ciclistas:
> - Un ciclista que una vez que se salga de la gasolinera ya no va a esperar a nadie.
> - Un ciclista que se levanta tarde y para cuando sale de casa el resto de amigos, que ni lo esperaban, ya han salido de la gasolinera. Los otros ciclistas lo esperarán en la venta.
> - Un ciclista que para cuando trata de unirse al resto es demasiado tarde porque los otros ya han llegado todos a la gasolinera y se han ido para casa.

> [!info] Proyecto
> **Proyecto IntelliJ:** `Tema5_Ejercicio3`
> **Ruta fuente:** `/home/dublem/Documentos/Programas_clase/procesos/Tema5_Ejercicio3/src/`
> **Apuntes:** [[05 - Barreras#5.4 Phaser]] y su [[05 - Barreras#Proyecto Phaser|Proyecto Phaser]] (amigos en el pub con un impaciente y dos que llegan tarde).

> [!note] Interpretación del enunciado
> - Los **10 ciclistas del 5.2** siguen igual. Los tres nuevos son **Rubén** (el impaciente), **Nacho** (el que se levanta tarde) y **Alba** (la que llega demasiado tarde).
> - **Rubén espera en la gasolinera**, porque la etapa empieza todos juntos. Al llegar a la venta avisa de que ha llegado y **se da de baja**: los demás lo esperan hasta que llega a la venta, pero él no espera a nadie y hace el resto del recorrido por libre.
> - **Nacho sale de casa cuando el grupo ya ha salido de la gasolinera**. Tiene que pasar por la gasolinera (vacía) antes de ir a la venta, así que su primer trayecto es casa → gasolinera → venta.

### Punto de partida: del 5.2 a un número de participantes que cambia

- **Con `CyclicBarrier` no se podría.** Su número de participantes es fijo (10 en el 5.2) y no admite a alguien que llega tarde ni que se va antes. `Phaser` sí lo permite: *"el número de hilos participantes en una sincronización con `Phaser` puede variar durante el proceso de sincronización"* ([[05 - Barreras#Phaser|5.4]]).
- **Cada punto de encuentro es una fase:** fase 0 = gasolinera, fase 1 = venta, fase 2 = vuelta a la gasolinera. Al acabar la fase 2, el `Phaser` se termina.
- **Los mensajes de la barrera van en `onAdvance()`**, que hace el papel de la acción de la `CyclicBarrier`. Lo ejecuta el último hilo que llega a la fase, antes de despertar a los demás. Es el `FriendsPhaser` del proyecto de los apuntes.
- **Cada tipo de ciclista usa una operación distinta del `Phaser`:**

| Ciclista | Operación | Qué hace |
|---|---|---|
| Normal (`Cyclist`) | `register()` al crearse + `arriveAndAwaitAdvance()` en cada punto | Llega y espera a todos, como el `await()` de la `CyclicBarrier` |
| Impaciente (`ImpatientCyclist`) | `arriveAndAwaitAdvance()` en la gasolinera + `arriveAndDeregister()` en la venta | Avisa de que ha llegado a la venta y se da de baja: desde ahí no espera ni lo esperan |
| Tardón (`LateCyclist`) | `register()` al salir de casa, ya en la fase 1 | Se une al grupo en la fase en la que esté: los demás lo esperan al final de esa fase (la venta) |
| Demasiado tarde (`LateCyclist`) | `register()` con el `Phaser` ya terminado | Devuelve un número negativo: no se une a nada y se vuelve a casa |

> [!example] Analogía
> El `Phaser` es una **lista de asistencia que se puede editar**. En cada punto de encuentro se pasa lista y nadie sigue hasta que han llegado todos los apuntados. Nacho se apunta por WhatsApp cuando el grupo ya va hacia la venta, así que lo esperan allí. Rubén llega a la venta, dice "ya estoy, pero me borro" y se va. Cuando Alba quiere apuntarse, la lista ya está cerrada.

### Clases y métodos introducidos

| Elemento | Para qué se usa aquí | Apuntes |
|---|---|---|
| `class StagePhaser extends Phaser` | `Phaser` propio con los mensajes de cada fase | [[05 - Barreras#Proyecto Phaser\|5.4 → Proyecto Phaser]] |
| `onAdvance(phase, registeredParties)` | Se ejecuta al acabar cada fase en el hilo del último en llegar; si devuelve `true`, el `Phaser` termina | [[05 - Barreras#Phaser\|5.4 → Phaser]] |
| `register()` | Apuntarse como participante. Devuelve la fase en la que se une, o un número negativo si el `Phaser` ya ha terminado | [[05 - Barreras#Phaser\|5.4 → Phaser]] |
| `arriveAndAwaitAdvance()` | Llegar al punto y esperar a todos los registrados (como `await()` de `CyclicBarrier`) | [[05 - Barreras#Phaser\|5.4 → Phaser]] |
| `arriveAndDeregister()` | Llegar sin esperar y darse de baja para las fases siguientes | [[05 - Barreras#Phaser\|5.4 → Phaser]] |
| Hilo principal registrado y luego dado de baja | Que la fase 0 no pueda acabar mientras se crean los ciclistas | [[05 - Barreras#Phaser\|5.4 → Phaser como barrera inicial]] |
| `Route` | Un objeto con los tramos de la etapa (mensaje y tiempos de cada fase), compartido por todos los ciclistas | — |

### Código fuente (`Tema5_Ejercicio3/src/StagePhaser.java`)

```java
import java.util.concurrent.Phaser;

// Phaser de la etapa: muestra un mensaje al acabar cada fase y se termina al volver a la gasolinera
public class StagePhaser extends Phaser {

    private final String[] messages = {"Comienza la etapa", "De vuelta a casa", "Etapa finalizada"};
    private final Clock clock;

    public StagePhaser(Clock clock) {
        this.clock = clock;
    }

    // Lo ejecuta el último hilo en llegar a la fase, antes de despertar a los que esperan
    @Override
    protected boolean onAdvance(int phase, int registeredParties) {
        System.out.printf("[%s] *** %s *** (hilo: %s · registrados para la siguiente fase: %d)\n",
                clock.now(), messages[phase], Thread.currentThread().getName(), registeredParties);
        // true = Phaser terminado: tras la fase 2 (vuelta a la gasolinera) o si ya no queda nadie
        return phase >= messages.length - 1 || registeredParties == 0;
    }

}
```

### Código fuente (`Tema5_Ejercicio3/src/Route.java`)

```java
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;

// Recorrido de la etapa: un tramo por cada fase del Phaser, con su mensaje de llegada y sus tiempos
public class Route {

    // Fase 0: gasolinera · Fase 1: venta · Fase 2: vuelta a la gasolinera
    private final String[] arrivals = {"llega a la gasolinera", "llega a la venta", "llega de vuelta a la gasolinera"};
    private final int[] minSeconds = {1, 5, 5};
    private final int[] maxSeconds = {3, 10, 10};

    public int getStages() {
        return arrivals.length;
    }

    public String getArrival(int stage) {
        return arrivals[stage];
    }

    // Simula el tramo que lleva hasta el punto de encuentro de esa fase
    public void rideTo(int stage) throws InterruptedException {
        ride(minSeconds[stage], maxSeconds[stage]);
    }

    // Simula el camino de la gasolinera a casa: entre 1 y 3 segundos
    public void rideHome() throws InterruptedException {
        ride(1, 3);
    }

    // Tiempo aleatorio entre min y max segundos (ambos incluidos)
    private void ride(int min, int max) throws InterruptedException {
        TimeUnit.SECONDS.sleep(ThreadLocalRandom.current().nextInt(min, max + 1));
    }

}
```

`Clock.java` es el mismo del [[#Código fuente (`Tema5_Ejercicio2/src/Clock.java`)|ejercicio 5.2]].

### Código fuente (`Tema5_Ejercicio3/src/Cyclist.java`)

```java
import java.util.concurrent.Phaser;

// Ciclista normal: hace todas las fases y espera al grupo en cada punto de encuentro
public class Cyclist implements Runnable {

    private final Phaser phaser;
    private final Route route;
    private final Clock clock;

    public Cyclist(Phaser phaser, Route route, Clock clock) {
        this.phaser = phaser;
        this.route = route;
        this.clock = clock;
        // Se registra al crearse (en el hilo principal), antes de que nadie pueda llegar a la gasolinera
        phaser.register();
    }

    @Override
    public void run() {
        String name = Thread.currentThread().getName();
        System.out.printf("[%s] %s sale de casa\n", clock.now(), name);
        try {
            for (int stage = 0; stage < route.getStages(); stage++) {
                route.rideTo(stage);
                System.out.printf("[%s] %s %s\n", clock.now(), name, route.getArrival(stage));
                // Llega (arrive) y espera a que lleguen todos los registrados (await advance)
                phaser.arriveAndAwaitAdvance();
            }
            route.rideHome();
            System.out.printf("[%s] %s: Ya en casa\n", clock.now(), name);
        } catch (InterruptedException e) {
            System.out.printf("[%s] %s ha sido interrumpido y abandona la etapa\n", clock.now(), name);
            // Se da de baja para que los demás no lo esperen en las fases que faltan
            phaser.arriveAndDeregister();
        }
    }

}
```

### Código fuente (`Tema5_Ejercicio3/src/ImpatientCyclist.java`)

```java
import java.util.concurrent.Phaser;

// Ciclista impaciente: espera al grupo en la gasolinera, pero una vez sale de ella ya no espera a nadie
public class ImpatientCyclist implements Runnable {

    private final Phaser phaser;
    private final Route route;
    private final Clock clock;

    public ImpatientCyclist(Phaser phaser, Route route, Clock clock) {
        this.phaser = phaser;
        this.route = route;
        this.clock = clock;
        phaser.register();
    }

    @Override
    public void run() {
        String name = Thread.currentThread().getName();
        // Sigue registrado hasta que llega a la venta: solo entonces hay que darlo de baja si abandona
        boolean inGroup = true;
        System.out.printf("[%s] %s (impaciente) sale de casa\n", clock.now(), name);
        try {
            // Fase 0: a la gasolinera sí espera, porque la etapa empieza todos juntos
            route.rideTo(0);
            System.out.printf("[%s] %s %s\n", clock.now(), name, route.getArrival(0));
            phaser.arriveAndAwaitAdvance();

            // Fase 1: llega a la venta, avisa de que ha llegado y se da de baja sin esperar a nadie.
            // Con arrive() a secas seguiría registrado y los demás lo esperarían en la fase 2
            route.rideTo(1);
            System.out.printf("[%s] %s %s y sigue sin esperar a nadie\n", clock.now(), name, route.getArrival(1));
            phaser.arriveAndDeregister();
            inGroup = false;

            // Fase 2 y vuelta a casa: ya va por libre
            route.rideTo(2);
            System.out.printf("[%s] %s %s y se va directo a casa\n", clock.now(), name, route.getArrival(2));
            route.rideHome();
            System.out.printf("[%s] %s: Ya en casa\n", clock.now(), name);
        } catch (InterruptedException e) {
            System.out.printf("[%s] %s ha sido interrumpido y abandona la etapa\n", clock.now(), name);
            if (inGroup) {
                phaser.arriveAndDeregister();
            }
        }
    }

}
```

### Código fuente (`Tema5_Ejercicio3/src/LateCyclist.java`)

```java
import java.util.concurrent.Phaser;

// Ciclista que se levanta tarde: se registra al salir de casa y se une al grupo en la fase en la que esté
public class LateCyclist implements Runnable {

    private final Phaser phaser;
    private final Route route;
    private final Clock clock;

    public LateCyclist(Phaser phaser, Route route, Clock clock) {
        this.phaser = phaser;
        this.route = route;
        this.clock = clock;
    }

    @Override
    public void run() {
        String name = Thread.currentThread().getName();
        System.out.printf("[%s] %s se ha levantado tarde y sale de casa\n", clock.now(), name);
        // register() devuelve la fase en la que se une, o un número negativo si el Phaser ya ha terminado
        int firstStage = phaser.register();
        if (firstStage < 0) {
            System.out.printf("[%s] %s llega demasiado tarde: los demás ya han vuelto a casa. Se vuelve a casa\n",
                    clock.now(), name);
            return;
        }
        System.out.printf("[%s] %s se une al grupo en la fase %d: lo esperarán al final de esa fase\n",
                clock.now(), name, firstStage);
        try {
            // Los tramos de las fases que ya han pasado los hace solo y sin esperar: el Phaser no cuenta con él ahí
            for (int stage = 0; stage < firstStage; stage++) {
                route.rideTo(stage);
                System.out.printf("[%s] %s %s, pero ya no hay nadie\n", clock.now(), name, route.getArrival(stage));
            }
            // Las fases que quedan desde que se ha unido las hace con el grupo
            for (int stage = firstStage; stage < route.getStages(); stage++) {
                route.rideTo(stage);
                System.out.printf("[%s] %s %s\n", clock.now(), name, route.getArrival(stage));
                phaser.arriveAndAwaitAdvance();
            }
            route.rideHome();
            System.out.printf("[%s] %s: Ya en casa\n", clock.now(), name);
        } catch (InterruptedException e) {
            System.out.printf("[%s] %s ha sido interrumpido y abandona la etapa\n", clock.now(), name);
            phaser.arriveAndDeregister();
        }
    }

}
```

### Código fuente (`Tema5_Ejercicio3/src/Main.java`)

```java
import java.util.concurrent.TimeUnit;

public class Main {

    private static final String[] CYCLISTS = {
            "Ana", "Luis", "Marta", "Pablo", "Sara", "Javier", "Lucía", "Diego", "Elena", "Carlos"
    };
    // La gasolinera se abre como mucho a los 3 s y la venta como pronto a los 6 s: a los 4 s ya están en la fase 1
    private static final int LATE_DELAY = 4;
    // La etapa dura como mucho 3 + 10 + 10 = 23 s: a los 30 s el Phaser ya ha terminado
    private static final int TOO_LATE_DELAY = 30;

    public static void main(String[] args) throws InterruptedException {
        Clock clock = new Clock();
        Route route = new Route();
        StagePhaser phaser = new StagePhaser(clock);

        // El principal se registra para que la fase 0 no pueda acabar mientras está creando a los ciclistas
        phaser.register();
        for (String name : CYCLISTS) {
            new Thread(new Cyclist(phaser, route, clock), name).start();
        }
        new Thread(new ImpatientCyclist(phaser, route, clock), "Rubén").start();
        // Ya están todos registrados: el principal se da de baja y no participa en ninguna fase
        phaser.arriveAndDeregister();

        // Se levanta tarde: cuando sale, los demás ya han salido de la gasolinera (fase 1)
        TimeUnit.SECONDS.sleep(LATE_DELAY);
        new Thread(new LateCyclist(phaser, route, clock), "Nacho").start();

        // Demasiado tarde: cuando quiere unirse, la etapa ya ha terminado
        TimeUnit.SECONDS.sleep(TOO_LATE_DELAY - LATE_DELAY);
        new Thread(new LateCyclist(phaser, route, clock), "Alba").start();
    }

}
```

### Explicación paso a paso

**`StagePhaser`, el `Phaser` de la etapa**

1. **Hereda de `Phaser` para sobrescribir `onAdvance()`**, igual que el `FriendsPhaser` del proyecto de los apuntes. Con la `CyclicBarrier` se le pasaba un `Runnable`; con `Phaser`, el sitio para la acción de cada fase es este método.
2. **`onAdvance()` recibe la fase que acaba de terminar** (0, 1 o 2) y cuántos participantes hay registrados para la siguiente. Con la fase se elige el mensaje, y el número de registrados se muestra para que se vea cómo cambia el grupo.
3. **Lo que devuelve decide si el `Phaser` sigue o termina.** Devuelve `true` al acabar la fase 2 (o si no queda nadie registrado, como hace la versión por defecto). A partir de ahí el `Phaser` está **terminado**, y cualquier `register()` devuelve un número negativo. Eso es lo que le pasa a Alba.

**`Route`, el recorrido**

1. **Guarda en tablas los tres tramos de la etapa**: el mensaje de llegada y los tiempos mínimo y máximo de cada fase. Así el número de fase sirve de índice: `rideTo(1)` es el tramo hasta la venta.
2. **La comparten los cuatro tipos de ciclista.** Así no se repite el código de los `sleep()` aleatorios en cada clase.

**`Cyclist`, el ciclista normal**

1. **Se registra en el constructor**, que se ejecuta en el hilo principal **antes** de `start()`. Si se registrara en `run()`, el primero en llegar a la gasolinera podría cerrar la fase 0 antes de que los demás se hubieran apuntado.
2. **En cada fase:** pedalea, anuncia la llegada y llama a `arriveAndAwaitAdvance()`, que es el equivalente al `await()` del 5.2.
3. **Si lo interrumpen**, se da de baja con `arriveAndDeregister()`. En el 5.2 hubo que romper la barrera a mano. Aquí basta con darse de baja: el `Phaser` deja de contar con él y los demás siguen sin esperarlo. Los apuntes insisten en esto: quien deja de participar tiene que hacer `arriveAndDeregister()`, no solo `arrive()`.

**`ImpatientCyclist`, Rubén**

1. **En la gasolinera espera** con `arriveAndAwaitAdvance()`, como todos.
2. **En la venta hace `arriveAndDeregister()`**: cuenta como llegado en la fase 1 (sin esa llegada, los demás no podrían salir de la venta) y se borra para las fases siguientes. No se bloquea, así que sigue pedaleando enseguida.
3. **¿Por qué no `arrive()` a secas?** Con `arrive()` seguiría registrado, y en la fase 2 los demás lo esperarían en la gasolinera. Además, en la vuelta tendría que volver a llegar, y como es más rápido que el grupo, podría hacerlo cuando el `Phaser` todavía estuviera en la fase 1. Su segunda llegada se contaría en la fase equivocada.
4. **`inGroup`** recuerda si sigue registrado, para darse de baja en el `catch` solo si no lo había hecho ya.

**`LateCyclist`, Nacho y Alba**

1. **Se registra en `run()`, al salir de casa**, no en el constructor: el registro tiene que hacerse **tarde**, cuando de verdad sale.
2. **`register()` devuelve la fase en la que entra.** Nacho sale a los 4 s, cuando el grupo ya ha dejado la gasolinera, así que entra en la **fase 1**. Desde ese momento la fase 1 tiene un participante más y nadie sale de la venta hasta que llega él: *"los otros ciclistas lo esperarán en la venta"*.
3. **Las fases que se ha perdido las hace solo.** Pasa por la gasolinera sin parar ("ya no hay nadie") y sigue hacia la venta. Desde ahí hace las fases que quedan con `arriveAndAwaitAdvance()`.
4. **Si `register()` devuelve un número negativo, es demasiado tarde.** Alba sale a los 30 s y el `Phaser` ya terminó al acabar la fase 2, así que se vuelve a casa sin hacer nada más. Los apuntes lo explican: *"si el valor de terminated es true […] estos métodos […] retornarán un valor negativo como número de fase"*.

**`Main`**

1. **El principal se registra antes de crear a nadie** y se da de baja (`arriveAndDeregister()`) cuando ya están todos creados. Es el patrón de *"Phaser como barrera inicial"* de los apuntes: mientras el principal esté apuntado, la fase 0 no puede acabar, aunque un ciclista llegue a la gasolinera antes de que se haya creado el último.
2. **Los tiempos de Nacho y Alba están calculados.**
   - La gasolinera se cierra como mucho a los 3 s y la venta como pronto a los 6 s (1 + 5), así que a los **4 s** el `Phaser` está siempre en la fase 1.
   - La etapa dura como mucho 3 + 10 + 10 = 23 s, así que a los **30 s** ya ha terminado.

> [!warning] Errores típicos
> - **Registrar a los ciclistas en `run()`**: el primero en llegar a la gasolinera podría ser el único registrado y empezar la etapa solo.
> - **Que el principal no se dé de baja**: queda como participante que nunca llega y la fase 0 no se acaba nunca.
> - **Usar `arrive()` en vez de `arriveAndDeregister()` para el impaciente**: sigue registrado y lo esperan en la fase siguiente; además, sus llegadas pueden caer en la fase equivocada.
> - **No comprobar el valor negativo de `register()`**: el bucle de Alba empezaría en una fase negativa y `rideTo()` fallaría con `ArrayIndexOutOfBoundsException`.
> - **Devolver siempre `false` en `onAdvance()`**: el `Phaser` no termina nunca. Alba se uniría a una fase 3 que nadie va a cerrar, haría sola todo el recorrido y el mensaje de "demasiado tarde" no saldría nunca.

### Compilación y ejecución

Desde IntelliJ: abrir la carpeta `Tema5_Ejercicio3` y ejecutar `Main`. Desde terminal:

```bash
cd src
javac *.java
java Main
```

#### Ejemplo

Salida real (dura unos 30 segundos, hasta que aparece Alba):

```text
[20:48:59] Ana sale de casa
[20:48:59] Lucía sale de casa
[20:48:59] Diego sale de casa
[20:48:59] Javier sale de casa
[20:48:59] Luis sale de casa
[20:48:59] Marta sale de casa
[20:48:59] Carlos sale de casa
[20:48:59] Pablo sale de casa
[20:48:59] Elena sale de casa
[20:48:59] Rubén (impaciente) sale de casa
[20:48:59] Sara sale de casa
[20:49:00] Ana llega a la gasolinera
[20:49:00] Luis llega a la gasolinera
[20:49:00] Elena llega a la gasolinera
[20:49:00] Marta llega a la gasolinera
[20:49:00] Carlos llega a la gasolinera
[20:49:00] Pablo llega a la gasolinera
[20:49:01] Rubén llega a la gasolinera
[20:49:02] Lucía llega a la gasolinera
[20:49:02] Javier llega a la gasolinera
[20:49:02] Diego llega a la gasolinera
[20:49:02] Sara llega a la gasolinera
[20:49:02] *** Comienza la etapa *** (hilo: Sara · registrados para la siguiente fase: 11)
[20:49:03] Nacho se ha levantado tarde y sale de casa
[20:49:03] Nacho se une al grupo en la fase 1: lo esperarán al final de esa fase
[20:49:06] Nacho llega a la gasolinera, pero ya no hay nadie
[20:49:07] Sara llega a la venta
[20:49:08] Carlos llega a la venta
[20:49:09] Marta llega a la venta
[20:49:09] Pablo llega a la venta
[20:49:09] Diego llega a la venta
[20:49:09] Elena llega a la venta
[20:49:09] Luis llega a la venta
[20:49:10] Lucía llega a la venta
[20:49:10] Ana llega a la venta
[20:49:11] Nacho llega a la venta
[20:49:12] Rubén llega a la venta y sigue sin esperar a nadie
[20:49:12] Javier llega a la venta
[20:49:12] *** De vuelta a casa *** (hilo: Javier · registrados para la siguiente fase: 11)
[20:49:17] Carlos llega de vuelta a la gasolinera
[20:49:17] Sara llega de vuelta a la gasolinera
[20:49:17] Nacho llega de vuelta a la gasolinera
[20:49:17] Diego llega de vuelta a la gasolinera
[20:49:18] Marta llega de vuelta a la gasolinera
[20:49:18] Pablo llega de vuelta a la gasolinera
[20:49:19] Rubén llega de vuelta a la gasolinera y se va directo a casa
[20:49:19] Elena llega de vuelta a la gasolinera
[20:49:20] Rubén: Ya en casa
[20:49:20] Lucía llega de vuelta a la gasolinera
[20:49:20] Javier llega de vuelta a la gasolinera
[20:49:22] Ana llega de vuelta a la gasolinera
[20:49:22] Luis llega de vuelta a la gasolinera
[20:49:22] *** Etapa finalizada *** (hilo: Luis · registrados para la siguiente fase: 11)
[20:49:23] Diego: Ya en casa
[20:49:23] Pablo: Ya en casa
[20:49:23] Marta: Ya en casa
[20:49:24] Carlos: Ya en casa
[20:49:24] Luis: Ya en casa
[20:49:24] Elena: Ya en casa
[20:49:24] Ana: Ya en casa
[20:49:24] Sara: Ya en casa
[20:49:24] Javier: Ya en casa
[20:49:25] Nacho: Ya en casa
[20:49:25] Lucía: Ya en casa
[20:49:29] Alba se ha levantado tarde y sale de casa
[20:49:29] Alba llega demasiado tarde: los demás ya han vuelto a casa. Se vuelve a casa
```

En las ejecuciones normales Nacho casi nunca es el último en llegar a la venta, así que no se nota que lo esperan. Para comprobarlo se hizo una prueba aparte con 3 ciclistas: Nacho tarda 15 s en llegar a la venta, y a Ana la interrumpen mientras pedalea.

```text
[20:50:13] *** Comienza la etapa *** (hilo: Rubén · registrados para la siguiente fase: 3)
[20:50:14] Nacho se une al grupo en la fase 1: lo esperarán al final de esa fase
[20:50:15] Ana ha sido interrumpido y abandona la etapa
[20:50:18] Rubén llega a la venta y sigue sin esperar a nadie
[20:50:23] Luis llega a la venta
[20:50:30] Nacho llega a la venta
[20:50:30] *** De vuelta a casa *** (hilo: Nacho · registrados para la siguiente fase: 2)
[20:50:35] Luis llega de vuelta a la gasolinera
[20:50:35] *** Etapa finalizada *** (hilo: Luis · registrados para la siguiente fase: 2)
```

> [!tip] Comprobación
> - **Los registrados cambian como se espera.** En la ejecución normal se empieza con 11 (10 + Rubén). En la venta sigue habiendo 11, porque entra Nacho (+1) y sale Rubén (−1). En la prueba aparte se pasa de 3 (Ana, Luis y Rubén) a 2 (Luis y Nacho), porque Ana y Rubén se dan de baja y entra Nacho.
> - **Los demás esperan a Nacho en la venta.** En la prueba aparte, Luis llega a las 20:50:23 y no sale hasta las 20:50:30, cuando llega Nacho. El mensaje de la fase sale en el hilo de Nacho, porque es el último en llegar.
> - **Rubén no espera a nadie desde la venta** ni lo esperan en la vuelta: llega a casa antes de que se cierre la fase 2.
> - **Alba llega con el `Phaser` terminado** y se vuelve a casa sin unirse.
> - **El abandono de Ana no bloquea a nadie**: con `arriveAndDeregister()` no hace falta romper nada, a diferencia del 5.2.

---

## Esquema resumen de conceptos clave

| Concepto | Sintaxis | Comportamiento |
|---|---|---|
| Barrera | `CountDownLatch`, `CyclicBarrier`, `Phaser`… | No protege un recurso: sincroniza **el avance** de los hilos (5.1) |
| Pestillo con cuenta atrás | `new CountDownLatch(10)` | Se abre cuando el contador llega a 0; no se puede reiniciar (5.1) |
| Contar eventos, no hilos | un `countDown()` por euro, en un `for` | Un mismo hilo puede bajar la cuenta varias veces (5.1) |
| Esperar el pestillo | `latch.await()` | El hilo se suspende sin gastar CPU hasta que la cuenta es 0 (5.1) |
| Un solo uso (*one-shot*) | `countDown()` con la cuenta ya a 0 | No hace nada: los euros de más no dan error (5.1) |
| Espera con límite | `latch.await(timeout, unit)` | Devuelve `false` si se acaba el tiempo antes de llegar a 0 (5.1) |
| Dato compartido junto al pestillo | `synchronized contribute()` | El `CountDownLatch` es seguro, pero el `total` hay que protegerlo aparte (5.1) |
| Aleatorio en un rango | `ThreadLocalRandom.current().nextInt(3, 11)` | De 3 a 10: el límite superior no se incluye (5.1) |
| Barrera de hilos | `new CyclicBarrier(10)` + `await()` | Cada hilo aporta **una** llegada; nadie sigue hasta que llegan los 10 (5.2) |
| Barrera cíclica | la misma `CyclicBarrier` en tres puntos | Al abrirse, el contador vuelve solo a su valor inicial (5.2) |
| Acción de la barrera | `new CyclicBarrier(10, new StageAction(clock))` | Se ejecuta una vez por apertura, en el hilo del último en llegar, antes de despertar a los demás (5.2) |
| Barrera rota | `BrokenBarrierException` | Si un hilo se interrumpe en `await()`, los demás dejan de esperar; los que lleguen después, también (5.2) |
| Romper la barrera a propósito | `Thread.currentThread().interrupt(); barrier.await();` | Para abandonar fuera de `await()` sin dejar a los demás bloqueados (5.2) |
| Barrera con participantes variables | `class StagePhaser extends Phaser` | Cada punto de encuentro es una fase; se puede entrar y salir entre fases (5.3) |
| Apuntarse | `phaser.register()` | Devuelve la fase en la que se entra; negativo si el `Phaser` ya ha terminado (5.3) |
| Llegar y esperar | `phaser.arriveAndAwaitAdvance()` | Como `await()` de `CyclicBarrier`: espera a todos los registrados (5.3) |
| Llegar y darse de baja | `phaser.arriveAndDeregister()` | Cuenta como llegado y deja de participar: no espera ni lo esperan (5.3) |
| Acción al cambiar de fase | `onAdvance(phase, registeredParties)` | En el hilo del último en llegar; si devuelve `true`, el `Phaser` termina (5.3) |
| Barrera inicial con el principal | `register()` antes de crear hilos + `arriveAndDeregister()` después | La fase 0 no acaba mientras se están creando los participantes (5.3) |

## Relaciones

- [[05 - Barreras#5.1 Barreras de sincronización]]: qué es una barrera y por qué `join()` solo da sincronización final.
- [[05 - Barreras#5.2 CountDownLatch]]: `countDown()`, `await()`, *one-shot* y el Proyecto CountDownLatch, del que sale este ejercicio (5.1).
- [[05 - Barreras#5.3 CyclicBarrier]]: `await()`, acción de la barrera, barrera rota, `reset()` y el Proyecto CyclicBarrier, del que sale el ejercicio 5.2.
- [[05 - Barreras#5.4 Phaser]]: `register()`, `arriveAndAwaitAdvance()`, `arriveAndDeregister()`, `onAdvance()` y el Proyecto Phaser, del que sale el ejercicio 5.3.
- [[03 - Gestión de hilos#5. Interrupción y métodos bloqueantes]]: por qué `sleep()` y `await()` lanzan `InterruptedException` y borran la marca de interrupción (5.2).
- [[04 - Cerrojos#4.3 Cerrojo intrínseco]]: el `synchronized` que protege el total.
- [[04 - Cerrojos#4.5 Espera activa (spin waiting)]]: lo que se evita al esperar con `await()`.
- [[03 - Gestión de hilos#3.7 Esperar la finalización de un hilo]]: `join()`, la sincronización final que aquí no sirve.
- [[04 - Ejercicios del Tema 4]]: ejercicios del Tema 4 (cerrojos y semáforos).

## Para repasar

- [ ] (5.1) ¿Por qué el `CountDownLatch` se crea con 10 y no con 5?
- [ ] (5.1) ¿Por qué un alumno llama a `countDown()` varias veces? ¿Qué pasa con las llamadas que sobran cuando ya hay más de 10 euros?
- [ ] (5.1) ¿Por qué no sirve hacer `join()` a los 5 alumnos?
- [ ] (5.1) Si el `CountDownLatch` ya es seguro con varios hilos, ¿por qué `contribute()` es `synchronized`?
- [ ] (5.1) ¿Por qué se imprime la aportación antes de hacer `countDown()`?
- [ ] (5.1) ¿Qué pasaría si cada alumno pudiera conseguir solo 1 euro? ¿Cómo lo arreglarías con `await(timeout, unit)`?
- [ ] (5.1) ¿Qué diferencia hay entre esperar con `await()` y con un `while (total < 10)`?
- [ ] (5.2) ¿Por qué aquí se usa `CyclicBarrier` y no `CountDownLatch`? ¿Cuántos `CountDownLatch` harían falta?
- [ ] (5.2) ¿Por qué "Comienza la etapa" sale una sola vez y no diez?
- [ ] (5.2) ¿En qué hilo se ejecuta la acción de la barrera? ¿Por qué cambia de una apertura a otra?
- [ ] (5.2) ¿Por qué `opening` en `StageAction` no necesita `synchronized`?
- [ ] (5.2) ¿Qué pasa si un ciclista es interrumpido mientras espera en la barrera? ¿Y mientras pedalea?
- [ ] (5.2) ¿Por qué `breakMeetingPoint()` vuelve a llamar a `interrupt()` antes de `await()`? ¿Por qué no sirve `reset()`?
- [ ] (5.3) ¿Por qué este ejercicio no se puede hacer con `CyclicBarrier`?
- [ ] (5.3) ¿Por qué los ciclistas normales se registran en el constructor y el tardón en `run()`?
- [ ] (5.3) ¿Para qué se registra el hilo principal si luego no participa en ninguna fase?
- [ ] (5.3) ¿Qué diferencia hay entre `arrive()` y `arriveAndDeregister()`? ¿Por qué el impaciente usa la segunda?
- [ ] (5.3) ¿En qué fase entra Nacho y por qué lo esperan en la venta y no en la gasolinera?
- [ ] (5.3) ¿Cómo sabe Alba que llega demasiado tarde? ¿Qué tiene que devolver `onAdvance()` para que eso pase?
- [ ] (5.3) ¿Por qué con `Phaser` un abandono no deja colgados a los demás, y con `CyclicBarrier` sí?
