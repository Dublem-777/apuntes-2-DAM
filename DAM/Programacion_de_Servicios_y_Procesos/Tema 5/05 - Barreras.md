---
asignatura: PSyP
tema: 5
tipo: tema
estado: completo
fecha: 2026-11-16
tags:
  - DAM/tema
  - DAM/psyp/barreras
  - DAM/psyp/countdownlatch
  - DAM/psyp/cyclicbarrier
  - DAM/psyp/phaser
  - DAM/psyp/exchanger
---

# 5 · Barreras

> [!info] Asignatura
> [[DAM/Programacion_de_Servicios_y_Procesos/Indice|Programación de Servicios y Procesos]] · Tema 5 · Barreras de sincronización

## Índice del tema

- [[#5.1 Barreras de sincronización]] ✅
- [[#5.2 CountDownLatch]] ✅
- [[#5.3 CyclicBarrier]] ✅
- [[#5.4 Phaser]] ✅
- [[#5.5 Exchanger]] ✅

---

## 5.1 Barreras de sincronización
### Barreras

En el tema anterior, hemos estudiado una serie de mecanismos de sincronización como `Lock`, `ReadWriteLock`, `StampedLock` y `Semaphore`. Todos ellos correspondían a herramientas para asegurar la visibilidad (siempre se obtiene el valor actualizado) y la atomicidad (exclusión mutua) en el acceso a recursos compartidos. En este tema, en cambio, vamos a explorar un tipo diferente de herramientas de sincronización que no se usan para proteger el acceso a un recurso compartido o sección crítica, sino para **sincronizar la ejecución de varios hilos en uno o varios puntos**. Estas herramientas son conocidas como barreras (_barriers_).

> [!definition] Barrera
> Elemento que permite sincronizar la ejecución de varios hilos en uno o varios puntos

En un tema anterior, ya vimos una herramienta de este tipo, el método `join()` de la clase `Thread`, pero dicho método proporciona únicamente sincronización final, es decir sincronizarse con el momento en que otro hilo concluye su ejecución. Esta limitación de `join()` implica que no es útil para escenarios donde se requiere una sincronización más flexible, como por ejemplo una sincronización inicial, es decir, que ambos hilos se sincronicen para empezar a trabajar, ni una sincronización en un punto intermedio de ejecución de ambos hilos, ni una sincronización por fases con varios puntos de sincronización.

Las barreras de sincronización son esenciales en aplicaciones concurrentes donde se requiere que varios hilos avancen en su ejecución de forma coordinada, alcanzando ciertos puntos en el código simultáneamente antes de continuar. Imagina un algoritmo paralelo que divide una tarea compleja en subtareas que se ejecutan en hilos separados. En muchos casos, es necesario que todos los hilos completen una fase de cálculo antes de que cualquiera de ellos pueda comenzar la siguiente fase, ya que la siguiente fase puede depender de los resultados de la fase anterior. Las barreras proporcionan precisamente este mecanismo: aseguran que ningún hilo avance más allá de un cierto punto hasta que todos los hilos participantes hayan llegado a ese mismo punto. Esto permite coordinar el progreso de los hilos y garantizar la correcta ejecución de algoritmos paralelos y otras tareas concurrentes complejas.

En comparación con los mecanismos de bloqueo que hemos estudiado previamente, las barreras ofrecen un enfoque diferente para la sincronización. Mientras que los _locks_ y semáforos se centran en controlar el acceso a recursos compartidos y secciones críticas, las barreras se enfocan en coordinar el flujo de ejecución de grupos de hilos. Las barreras permiten implementar patrones de sincronización más complejos y flexibles, como la sincronización por fases, la ejecución paralela coordinada y la espera colectiva de un grupo de hilos en puntos específicos del código.

En los siguientes apartados, exploraremos diferentes tipos de barreras proporcionadas por el paquete `java.util.concurrent` y cómo utilizarlas para resolver problemas de sincronización más allá de la simple exclusión mutua.

Veamos una tabla comparativa de estas herramientas:

|Característica|CountDownLatch|CyclicBarrier|Phaser|Exchanger|
|---|---|---|---|---|
|**Propósito principal**|Sincronizar uno o más hilos hasta que se complete un conjunto de operaciones.|Sincronizar un grupo de hilos en un punto común (barrera) antes de continuar.|Ofrecer una barrera reutilizable con fases y funcionalidad avanzada.|Intercambiar datos entre dos hilos.|
|**Reutilizable**|No|Sí|Sí|Sí|
|**Número de participantes**|Fijo (se define en el constructor).|Fijo (se define en el constructor).|Dinámico (puede cambiar en tiempo de ejecución).|2 hilos por intercambio.|
|**Reset automático**|No|Sí|Sí|No|
|**Uso típico**|Esperar a que varios hilos completen tareas antes de continuar.|Dividir trabajo en fases sincronizadas.|Sincronización dinámica y en fases (más flexible que `CyclicBarrier`).|Intercambio de datos entre dos hilos.|
|**Método clave**|`countDown()`, `await()`|`await()`|`register()`, `arriveAndAwaitAdvance()`|`exchange()`|
|**Flexibilidad**|Baja|Media|Alta|Baja|
|**Ejemplo de uso**|Esperar a que todos los hilos terminen de procesar datos antes de continuar.|Sincronizar hilos para procesar datos en fases.|Coordinar tareas en fases dinámicas (ej: pipeline).|Intercambiar mensajes entre dos hilos.|
|**Constructor**|`new CountDownLatch(int count)`|`new CyclicBarrier(int parties)`|`new Phaser()`|`new Exchanger<>()`|
|**Capacidad de reseteo**|No se puede resetear.|Sí (automático tras cada barrera).|Sí (automático tras cada fase).|No aplica (solo intercambia).|
|**Soporte para excepciones**|Si un hilo falla, otros esperan indefinidamente.|Si un hilo falla, otros lanzan `BrokenBarrierException`.|Si un hilo falla, otros pueden manejarlo dinámicamente.|Si un hilo falla, el otro queda bloqueado.|

## 5.2 CountDownLatch
### CountDownLatch

Dentro de las barreras de sincronización que proporciona Java, la clase `CountDownLatch` es una herramienta que **permite a uno o más hilos esperar hasta que un conjunto de operaciones son ejecutadas**. Como vimos en la introducción a las barreras, estas herramientas no protegen recursos, sino que sincronizan el progreso de los hilos.

> [!definition] CountDownLatch
> Barrera de sincronización basada en el valor de un contador no reutilizable

El constructor de esta clase recibe un parámetro entero que indica el número de operaciones que los hilos deberán esperar antes de poder continuar su ejecución. Se trata, por tanto, de un sistema de control de avance (pestillo) que sólo se abre cuando su cuenta atrás es 0.

Cuando un hilo ejecuta el método `await()` de un objeto de esta clase, el hilo se suspende hasta que sean completadas el número de operaciones indicadas al crear el objeto `CountDownLatch`.

**CountDownLatch**

![](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/242057/mod_resource/content/10/files/countdownlatch.png)


El método `await(timeout, timeUnit)` está sobrecargado de manera que le podemos pasar el tiempo máximo que el hilo estará esperando a que finalice la cuenta atrás del objeto `CountDownLatch`, transcurrido el cual será reactivado y continuará su ejecución aunque la cuenta atrás no haya llegado a `0`, retornando el valor `false`. Si el contador interno llega al valor `0` el método retornará el valor `true`.

Como la mayoría de los métodos bloqueantes, `await()` y `await(timeout, timeUnit)` lanzarán la excepción `InterruptedException` si el hilo es interrumpido mientras estaba esperando en dichos métodos para poder avanzar, o si ya había sido marcado para interrupción antes de ejecutarlos, reactivando inmediatamente el hilo correspondiente.

**Cada vez que termina la ejecución de una de las operaciones gestionadas que afecten a la cuenta atrás del `CountDownLatch`, debe llamarse al método `countDown()`** del mismo, que decrementa el contador interno del pestillo en una unidad. Cuando este contador llega a 0, la clase reactiva todos los hilos que estuvieran suspendidos por el método `await()` o `await(timeout, timeUnit)`, que continúan su ejecución.

Debemos tener en cuenta que **un hilo puede gestionar más de una operación que afecte a la cuenta atrás del `CountDownLatch` y por tanto llamar a su método `countDown()` más de una vez**. Podríamos por tanto decir que **un `CountDownLatch` no sincroniza hilos en un determinado punto de ejecución, sino que bloquea el avance de hilos hasta que ocurra un determinado número de eventos, independientemente de en qué hilos se generen dichos eventos**. Es importante diferenciar `CountDownLatch` de otro tipo de barrera de sincronización, `CyclicBarrier`, que veremos en el siguiente apartado. Mientras que `CountDownLatch` se centra en contar eventos y liberar hilos cuando se alcanza un número determinado de eventos, `CyclicBarrier` se centra en sincronizar hilos en un punto de encuentro específico, haciendo que todos los hilos esperen a que todos los demás lleguen a ese punto antes de continuar.

**No hay ninguna manera de reinicializar el contador interno del objeto `CountDownLatch`** o de modificar directamente su valor. Una vez que el contador se inicializa al crear el objeto, el único método que modifica su valor es `countDown()`, como vimos en el párrafo anterior. Si que tenemos un método informativo, `getCount()` que retorna el valor actual del contador interno del `CountDownLatch`.

**El objeto `CountDownLatch` admite un único uso**. Una vez que el contador interno llega a 0 todas las llamadas a sus métodos no tienen efecto alguno, de manera que los hilos que los llaman continúan su ejecución normalmente. Se tendría que crear un nuevo objeto de dicha clase para llevar a cabo la misma sincronización de nuevo. Se dice, por tanto, que los `CountDownLatch` **no son cíclicos**, sino que son de un solo "tiro" (_one-shot_). En esto también se diferencia `CyclicBarrier`, que sí es cíclica y reutilizable.

Otro aspecto curioso es que la clase `CountDownLatch` no implementa ningún modo de justicia, y que no existe una versión de `await()` en la que no sea posible interrumpir al hilo.

Un patrón de uso común de `CountDownLatch` es la sincronización inicial de un grupo de hilos trabajadores. Imagina un escenario donde varios hilos deben realizar una tarea en paralelo, pero ninguno de ellos puede comenzar a trabajar hasta que todos estén listos e inicializados. En este caso, se puede crear un `CountDownLatch` con un contador inicial igual al número de hilos trabajadores. Cada hilo trabajador, después de inicializarse, llama a `countDown()`. Un hilo coordinador (o el hilo principal) llama a `await()` en el `CountDownLatch`. Este hilo coordinador se bloqueará hasta que todos los hilos trabajadores hayan llamado a `countDown()`, indicando que están listos. Una vez que el contador llega a 0, el hilo coordinador se reactiva y los hilos trabajadores, que después de llamar a `countDown()` llmaraon a `await()`, también serán reactivados. Este patrón se conoce como inicio en paralelo o arranque sincronizado de hilos.

**Inicio en paralelo**

```java
import java.util.concurrent.CountDownLatch;
class WorkerThread implements Runnable {
    private final CountDownLatch startLatch;
    private final String name;
    public WorkerThread(CountDownLatch latch, String name) {
        this.startLatch = latch;
        this.name = name;
    }
    @Override
    public void run() {
        System.out.println(name + " is initializing...");
        // Simula la inicialización del hilo trabajador
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println(name + " is ready and waiting for start signal.");
        startLatch.countDown(); // Señala que este hilo está listo
        try {
            startLatch.await(); // Espera a la señal de inicio
            System.out.println(name + " has started working!");
            // Simula el trabajo principal del hilo
            Thread.sleep(2000);
            System.out.println(name + " has finished working.");
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
public class ParallelStartExample {
    public static void main(String[] args) throws InterruptedException {
        int numWorkers = 3;
        CountDownLatch latch = new CountDownLatch(numWorkers); // Inicializa el contador con el número de trabajadores
        Thread[] workers = new Thread[numWorkers];
        for (int i = 0; i < numWorkers; i++) {
            workers[i] = new Thread(new WorkerThread(latch, "Worker-" + (i + 1)));
            workers[i].start();
        }
        latch.await(); // El hilo principal espera a que todos los trabajadores estén listos
        System.out.println("All workers are ready. Starting parallel work!");
        // Espera a que terminen los hilos trabajadores (opcional)
        for (int i = 0; i < numWorkers; i++) {
            workers[i].join();
        }
        System.out.println("All workers have finished.");
    }
}
```

### Proyecto CountDownLatch

En este proyecto simularemos una reunión de delegaciones de países para la que cada país aporta un número de participantes. La reunión no puede comenzar hasta que no haya un quorum de al menos 10 participantes, independiente de qué país procedan, y el presidente de la reunión de por comenzada la reunión cuando haya quorum. Para controlar que la reunión no comienza hasta que no haya quorum usaremos un `CountDownLatch`. Una vez haya comenzado la reunión las delegaciones podrán realizar propuestas para la misma. Para que los participantes no puedan hacer propuestas hasta que el presidente no haya dado por comenzada la sesión usaremos otro `CountDownLatch`.

**Proyecto CountDownLatch** · [▶ Replit](https://repl.it/@PedroJoya/PR018-CountDownLatch)

```java
import java.util.concurrent.ThreadLocalRandom;
public class Main {
    private static final int QUORUM = 10;
    public static void main(String[] args) {
        MeetingSession meetingSession = new MeetingSession(QUORUM);
        Meeting meeting = new Meeting(meetingSession);
        new Thread(new President(meetingSession)).start();
        for (int i = 0; i < 10; i++) {
            new Thread(new Country(
            ThreadLocalRandom.current().nextInt(5) + 1,
            meeting, "Country #" + i)).start();
        }
    }
}
```

Si ejecutamos el programa veremos que hasta que no haya quorum no comenzará la reunión.

## 5.3 CyclicBarrier
### CyclicBarrier

Continuando con las barreras de sincronización, vamos a estudiar ahora la clase `CyclicBarrier` de la API de concurrencia de Java. A diferencia de `CountDownLatch`, que se centra en la cuenta de eventos, `CyclicBarrier` **permite la sincronización de un número fijo de dos o más hilos que deben esperarse unos a los otros en un determinado punto de sincronización común antes de continuar su ejecución**. En esencia, la barrera (_barrier_) no dejará avanzar a los hilos que lleguen a un determinado punto de sincronización hasta que todos hayan llegado a dicho punto.

> [!definition] CyclicBarrier
> Barrera de sincronización de un número predeterminado de hilos, que se reinicia automáticamente

La gran ventaja de `CyclicBarrier` es que puede usarse tanto para implementar una sincronización inicial (arranque sincronizado de hilos), como para sincronizaciones intermedias (coordinación en fases de un algoritmo paralelo) o incluso para una sincronización final (espera a la finalización de un grupo de hilos en un punto común). Esta versatilidad la convierte en una herramienta muy potente para coordinar el flujo de ejecución de programas concurrentes complejos.

El constructor de esta clase recibe un parámetro entero que indica el **número de hilos que serán sincronizados** (denominado internamente _parties_). Si pasamos un valor negativo para dicho parámetro se lanzará la excepción `IllegalArgumentException`.

Un objeto `CyclicBarrier` posee un contador interno para controlar cuántos hilos han llegado al punto de sincronización. **Cuando uno de estos hilos llega al punto establecido, llama al método `await()` para esperar al resto de los hilos, de manera que queda suspendido**.

El método `await(timeout, timeUnit)` está sobrecargado de manera que recibe un tiempo máximo de espera, transcurrido el cuál el hilo es reactivado automáticamente y se lanza la excepción `TimeoutException`. Si el `timeout` pasado al método es menor o igual que 0, el hilo no esperará.

Tanto `await()` como `await(timeout, timeUnit)` **retornan el orden en el que el hilo ha llegado a la barrera**, donde el primer en llegar recibe el valor `participantes - 1` y el último en llegar recibe el valor `0`.

Cuando el último de los hilos llama al método `await()` del objeto `CyclicBarrier`, es decir, cuando el contador interno llega a `0`, se dice que se "abre la barrera" y el resto de hilos que estaban esperando en la misma son reactivados y continúan su ejecución.

**CyclicBarrier**

![](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/242057/mod_resource/content/10/files/cyclicbarrier.png)


Como la mayoría de los métodos bloqueantes, `await()` y `await(timeout, timeUnit)` lanzan la excepción `InterruptedException` si el hilo es interrumpido mientras está esperando en la barrera o si ya había sido marcado para interrupción antes de llamar a estos métodos, de manera que el hilo es reactivado inmediatamente.

Pero entonces, ¿qué ocurre entonces con los otros hilos que estaban esperando en la barrera? Dado que un hilo ha sido interrumpido podemos afirmar que las condiciones que debían de darse para permitir avanzar a los hilos no van a poder darse, porque el contador interno de la barrera no podrá llegar a 0. En ese caso, podemos decir que **la barrera "se ha roto"**, pasando a un estado interno conocido como _broken_.

Igualmente, si en un hilo que está ejecutando el método `await(timeout, timeUnit)` se lanza la excepción `TimeoutException` porque el hilo haya esperado "demasiado", la barrera quedará "rota".

**Cuando una barrera "se rompe" los hilos que estuvieran esperando en dicha barrera son reactivados automáticamente lanzando la excepción `BrokenBarrierException`**. Podemos saber si una barrera está rota llamando al método `isBroken()`.

**Si un hilo llama al método `await()` o `await(timeout, timeUnit)` una vez que la barrera ha sido marcada como rota, el hilo no será bloqueado y se lanzará directamente la excepción `BrokenBarrierException`**.

Un aspecto interesante de la clase `CyclicBarrier` es que su constructor puede recibir un parámetro adicional consistente en un **objeto `Runnable` que será ejecutado automáticamente cuando el último de los hilos participantes haya indicado que han llegado a la barrera** ejecutando el método `await()` o `await(timeout, timeUnit)`. La tarea representada por el `Runnable` será ejecutada en dicho hilo antes reactivar a los hilos que estaban esperando en la barrera para que continúen con su ejecución. Suele emplazase para actualizar un estado común a todos los hilos antes de que estos puedan continuar su ejecución.

Si se produjera una excepción no gestionada en el objeto `Runnable` la excepción será propagada a dicho hilo y la barrera pasará al estado de rota, lanzando la excepción `BrokenBarrierException` en el resto de hilos que estaban esperando en la barrera.

Debemos tener en cuenta que un objeto `CyclicBarrier` corresponde, como su nombre indica, a una barrera cíclica. Esto quiere decir, que **el contador interno es reseteado automáticamente a su valor inicial cuando todos los hilos participantes llegan a punto de sincronización y llaman al método `await()` o `await(timeout, timeUnit)`, siempre y cuando la barrera no se encuentre o pase al estado de rota**. Por tanto podremos reutilizar el mismo objeto `CyclicBarrier` para volver a sincronizar más adelante a los mismos hilos en un punto de sincronización posterior.

En algunas ocasiones complejas es necesario reiniciar el proceso de sincronización de la barrera como si nada hubiera ocurrido. Para ello se necesita **resetear explícitamente el contador interno de la barrera a su valor inicial**, para lo que podemos usar el método `reset()`. Debemos tener en cuenta que **en cuanto un hilo llama al método `reset()` de la barrera los hilos que estuvieran esperando en la misma serán reactivados inmediatamente y se lanzará en ellos la excepción `BrokenBarrierException`**. En general la operación de reseteo puede ser compleja de gestionar por lo que puede resultar más conveniente simplemente crear un nuevo objeto `CyclicBarrier`.

El objeto `CyclicBarrier` presenta una serie de diferencias importantes respecto a `CountDownLatch`:

- `CyclicBarrier` sincroniza hilos en un determinado punto de ejecución, mientras `CountDownLatch` bloquea el avance de hilos hasta que ocurra un determinado número de eventos, independientemente de en qué hilos se generen dichos eventos. Dicho de manera sencilla, cada hilo participante en un `CyclicBarrier` sólo puede aportar un único evento (y no varios).
- Una `CyclicBarrier` es por definición cíclica, mientras que un `CountDownLatch` no puede ser reutilizado para una segunda sincronización una vez que su contador interno llega a `0`.
- Podemos resetear explícitamente una `CyclicBarrier`, mientras que los `CountDownLatch` no pueden ser reseteados.

Otra característica importante de la clase `CyclicBarrier` es que **no se permite incrementar o decrementar dinámicamente el número de hilos que deben sincronizarse en la barrera, sino que la barrera siempre funcionará con el número de hilos que le hayamos indicado en el constructor**.

La clase `CyclicBarrier` posee también una serie de métodos informativos sobre el estado de la barrera, como:

- `getNumberWaiting()`: Retorna el número de hilos que están suspendidos en la barrera.
- `getParties()`: Retorna el número de hilos participantes que van a ser sincronizados en la barrera.

Un patrón de uso fundamental de `CyclicBarrier` es la sincronización cíclica de hilos en algoritmos paralelos que se ejecutan en fases. Imagina un algoritmo iterativo donde un grupo de hilos debe repetir varias fases de cálculo de forma coordinada. Al final de cada fase, todos los hilos deben esperar a que todos los demás terminen antes de poder comenzar la siguiente fase. En este caso, se puede crear un `CyclicBarrier` con un número de parties igual al número de hilos trabajadores. Al final de cada fase de cálculo, cada hilo llama a `await()` en el `CyclicBarrier`. El primer hilo que llega a la barrera se suspende, y así sucesivamente hasta que el último hilo llega y llama a `await()`. En ese momento, la barrera se abre, todos los hilos se reactivan simultáneamente y pueden comenzar la siguiente fase de cálculo. Este proceso se repite en cada iteración del algoritmo, reutilizando el mismo objeto `CyclicBarrier` una y otra vez.

**Sincronización cíclica de hilos con `CyclicBarrier`**

```java
import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CyclicBarrier;
class WorkerThread implements Runnable {
    private final CyclicBarrier barrier;
    private final String name;
    private int phase = 1;
    public WorkerThread(CyclicBarrier barrier, String name) {
        this.barrier = barrier;
        this.name = name;
    }
    @Override
    public void run() {
        while (phase <= 3) { // Simula 3 fases de trabajo
            try {
                doWorkForPhase(phase);
                System.out.println(name + " finished phase " + phase + ". Waiting at barrier.");
                barrier.await(); // Espera a que todos los hilos terminen la fase
                System.out.println(name + " passed barrier for phase " + phase + ".");
                phase++;
            } catch (InterruptedException | BrokenBarrierException e) {
                System.out.println(name + " interrupted or barrier broken.");
                return;
            }
        }
        System.out.println(name + " finished all phases.");
    }
    private void doWorkForPhase(int phase) throws InterruptedException {
        System.out.println(name + " is working on phase " + phase + "...");
        Thread.sleep((long) (Math.random() * 2000)); // Simula trabajo en cada fase
    }
}
public class CyclicBarrierExample {
    public static void main(String[] args) {
        int numWorkers = 3;
        CyclicBarrier barrier = new CyclicBarrier(numWorkers, () ->
        System.out.println("Barrier opened! All threads completed phase " + (new WorkerThread(null, "").phase - 1) + ". Proceeding to next phase.") // Action to run when barrier opens
        );
        Thread[] workers = new Thread[numWorkers];
        for (int i = 0; i < numWorkers; i++) {
            workers[i] = new Thread(new WorkerThread(barrier, "Worker-" + (i + 1)));
            workers[i].start();
        }
    }
}
```

Por tanto, `CyclicBarrier` ofrece varias ventajas clave para la sincronización de hilos en Java:

- **Sincronización en puntos de encuentro**: Permite coordinar la ejecución de un grupo de hilos, asegurando que todos lleguen a un punto común antes de continuar.
- **Reutilización cíclica**: Puede reutilizarse para múltiples sincronizaciones, facilitando la implementación de algoritmos iterativos o por fases.
- **Ejecución de acciones al abrir la barrera**: Permite ejecutar una acción (`Runnable`) de forma atómica cuando todos los hilos llegan a la barrera, útil para actualizar estados compartidos o coordinar el siguiente paso.
- **Manejo de interrupciones y timeouts**: Proporciona mecanismos para manejar interrupciones y timeouts, permitiendo una gestión robusta de errores y situaciones inesperadas.

`CyclicBarrier` es especialmente útil en escenarios donde se requiere la sincronización precisa de un número fijo de hilos en puntos de encuentro repetidos, como en algoritmos paralelos iterativos, procesamiento por etapas, simulaciones multi-agente o juegos concurrentes.

### Proyecto CyclicBarrier

En este proyecto desarrollaremos una aplicación que simula tres amigos que quedan en un bar para tomar dos cervezas. Como son buenos amigos, ninguno de ellos empieza a beber la primera cerveza hasta que todos han llegado al bar. De igual forma, hasta que todos no se han bebido la primera cerveza, ninguno comienza a beberse la segunda cerveza. Finalmente, cuando todos han terminado la segunda cerveza, los amigos se van cada uno a su casa. Si algún amigo es interrumpido, finaliza, u en cuanto el resto detecta que el amigo que ha sido finalizado no va a continuar, también finalizan. Para llevar a cabo la sincronización entre los amigos usaremos un objeto `CyclicBarrier` y lo configuraremos de manera que cada vez que los amigos dejen de esperar se lance un mensaje de cambio de actividad.

**Proyecto CyclicBarrier** · [▶ Replit](https://repl.it/@PedroJoya/PR019-CyclicBarrier)

```java
import java.util.concurrent.CyclicBarrier;
public class Main {
    private static final int NUMBER_OF_FRIENDS = 3;
    public static void main(String[] args) throws InterruptedException {
        CyclicBarrier cyclicBarrier = new CyclicBarrier(NUMBER_OF_FRIENDS, new OpenedBarrierAction());
        Thread[] friends = new Thread[NUMBER_OF_FRIENDS];
        for (int i = 0; i < NUMBER_OF_FRIENDS; i++) {
            friends[i] = new Thread(new Friend("Friend #" + i, cyclicBarrier), "Friend #" + i);
            friends[i].start();
        }
        // Uncomment these lines to see what happens if first friend is interrupted
        // Thread.sleep(8000);
        // friends[0].interrupt();
    }
}
```

Si ejecutamos el programa veremos que unos amigos se esperan a los otros, y si descomentamos el código que interrumpe al primer amigo, veremos que el resto también finalice cuando lo detecta.

## 5.4 Phaser
### Phaser

Después de estudiar `CountDownLatch` y `CyclicBarrier`, vamos a analizar la clase `Phaser` (secuenciador por fases), que representa una de las funcionalidades más potentes y flexibles de la API de concurrencia de Java. `Phaser` permite ejecutar tareas concurrentes que se sincronicen en distintas fases, ampliando las capacidades de las barreras que hemos visto hasta ahora.

> [!definition] Phaser
> Barrera de sincronización de un número variable de hilos que se reinicia automáticamente

Este mecanismo es **útil cuando las tareas concurrentes se dividen en varias fases** (pasos o etapas). La clase `Phaser` nos proporciona el mecanismo **para sincronizar los hilos al final de cada fase, de manera que ningún hilo comienza una nueva fase hasta que todos los hilos hayan concluido la fase anterior**.

Internamente, un objeto `Phaser` mantiene cuatro datos muy importantes para su funcionamiento:

- _phase_: Número de fase en el que se encuentra. Comienza en 0 y se incrementa con cada avance de fase.
- _registered parties_: Número de participantes registrados para participar en la siguiente fase.
- _unarrived_: Número de hilos registrados que aún no han llegado a la barrera en la fase actual, y por tanto todavía no la han concluído. Al inicio de cada fase, se reinicializa con el valor de _registered parties_.
- _terminated_: Indicador booleano que señala si el `Phaser` ha terminado su ciclo de vida y ya no sincronizará más fases. Su valor inicial es _false_.

A diferencia de con otros tipos de barreras, como `CyclicBarrier`, **el número de hilos participantes en una sincronización con `Phaser` puede variar durante el proceso de sincronización**.

Para indicar el número inicial de hilos participantes registrados podemos pasar un valor entero al constructor `Phaser(parties)` de la clase `Phaser`. Si le pasamos un valor negativo se lanzará la excepción `IllegalArgumentException`. Dicho valor será establecido como valor inicial de _unarrived_ y de _registered parties_.

Si usamos el constructor vacío `Phaser()`, el valor de _unarrived_ y de _registered parties_ será inicializado a 0.

A diferencia de los `CyclicBarrier`, los propios hilos pueden registrarse como participantes en la sincronización, para lo que llamarán al método `register()`, que registra un nuevo participante en la fase actual, o al método `bulkRegister(parties)`, que registra el número de hilos indicados como participantes de la fase actual. Estos métodos retornan el número de fase en el que se han registrado (el valor actual de _phase_).

**En ambos casos, los hilos registrados son contabilizados como hilos que aún no han concluido la fase actual, incrementando el valor de _unarrived_, y como hilos registrados para la próxima fase, incrementando el valor de_ registered parties_**.

Si el proceso de sincronización ya ha sido marcada como terminado para cuando el hilo se registra, es decir, si el valor de _terminated_ es _true_ para cuando un hilo llama a `register()` o `bulkRegister(parties)`, estos métodos no tendrán ningún efecto sobre los hilos ni sobre el `Phaser`, y retornarán un valor negativo como número de fase.

Si un hilo trata de registrarse justo en el momento de un cambio de fase, es decir, como veremos más adelante, mientras se está ejecutando el método `onAdvance()` del `Phaser`, el registro de los nuevos hilo esperará hasta que dicho método concluya su ejecución, registrando a los hilos como participantes de la nueva fase.

El hecho de que los propios hilos puedan registrarse en el proceso de sincronización otorga una flexibilidad adicional que no posee _CyclicBarrier_. Gracias a ello, si usamos _Phaser_ no tenemos por qué saber de antemano el número de hilos a sincronizar, ya que cada uno de ellos puede registrarse personalmente, algo que no era posible en el caso de _CyclicBarrier_.

Cada vez que un hilo concluye una fase debe informar de ello al `Phaser`. Dicha operación se denomina _arrive_. Por otra parte, si queremos que el hilo espere a que el resto de hilos concluya la fase actual del `Phaser` deberá de comunicárselo expresamente a través de una operación conocida como _await advance_. Esta es otra de las diferencias principales respecto a otro tipos de barreras, en las que ambas operaciones, la indicación de haber llegado a la barrera y la operación de esperar al resto de hilos que deben llegar a la barrera correspondía a una única operación indivisible, como en el caso del método `await()` de `CyclicBarrier`.

La clase `Phaser` nos ofrece distintos métodos para llevar a cabo las operaciones _arrive_ y _await advance_. El primero de ellos es el método `arrive()`, mediante el que un hilo informa al `Phaser` de que ha concluido la fase actual del mismo, sin ponerse a esperar a que el resto de hilos lo haga. Como consecuencia el `Phaser` decrementará el valor de _unarrived_. Este método retorna la fase actual del `Phaser` a la que el hilo ha llegado, o un valor negativo si el `Phaser` ya ha sido marcado como terminado, es decir, si _terminated_ es _true_.

Gracias a esta separación entre las operaciones _arrive_ y _await advance_, el número de participantes no tiene por qué corresponder obligatoriamente con el número de hilos a sincronizar, aunque lo habitual es que coincidan.

Como complemento a `arrive()`, tenemos el método `awaitAdvance(phase)`, que permite al hilo indicar que desea esperar a que los hilos concluyan la fase pasada como argumento, es decir, a que el valor de _unarrived_ sea 0. Si el `Phaser` no se encuentra en ese momento en dicha fase, o ya ha sido marcado como terminado (_terminated_ es _true_), el método no bloqueará al hilo que lo ejecuta, retornando inmediatamente.

El valor proporcionado como argumento a `awaitAdvance(phase)` provendrá normalmente del valor retornado por una llamada anterior al método `arrive()`. De hecho, si queremos realizar ambas operaciones _arrive_ y _await advance_ seguidas una detrás de la otra haríamos `awaitAdvance(arrive())`.

Como esta opción de hacer ambas operaciones una seguida de la otra es la más habitual, la clase `Phaser` proporciona un método para ejecutarlas con una única llamada, a través del método `arriveAndAwaitAdvance()`, que informa de que el hilo la concluido la fase actual del `Phaser` (_arrive_), decrementando _unarrived_, y lo suspende hasta que todos los hilos participantes en dicha fase de la sincronización hayan informado de que la han concluido (_awaitAdvance_). Como vemos, el funcionamiento del método `arriveAndAwaitAdvance()` es similar al del método `await()` de un `CyclicBarrier`.

Otra opción disponible para los hilos es indicar que se ha concluido la fase actual y que ya no se quiere participar en el resto de fases de la sincronización, por lo que ni siquiera va a esperar al resto de hilos. Para ello hará uso del método `arriveAndDeregister()`, que decrementa el valor de _unarrived_ y además hace que en las siguientes fases de la sincronización haya un participante menos, decrementando el valor de _registered parties_.

Este método es usado habitualmente por el hilo que controla la inicialización del _Phaser_, por ejemplo el hilo principal, que desea coordinador el inicio del proceso de ejecución de los otros hilos, como veremos más adelante en un ejemplo en el que se usa el _Phaser_ como barrera inicial.

Es importante que cuando un hilo ya no quiera participar en las siguientes fases de la sincronización haga `arriveAndDeregister()` ya que si tan sólo hace `arrive()` no decrementará _registered parties_, afectando al correcto funcionamiento del `Phaser` y del resto de hilos que continúen en la sincronización, que estarán esperando a que dicho hilo haga el _arrive_ en la fase siguiente para poder continuar.

**Phaser**

![](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/242057/mod_resource/content/10/files/phaser.png)


Los métodos `arrive()`, `awaitAdvance()`, `arriveAndAwaitAdvance()` y `arriveAndDeregister()` no se ven afectados por el hecho de que el hilo ya estuviera marcado para interrupción.

Además, los métodos `arriveAndAwaitAdvance()` y `awaitAdvance()` ni siquiera se ven afectados por el hecho de que el hilo sea interrumpido mientras está esperando a que el resto de hilos concluyan la fase actual del `Phaser`. Si queremos que se lance la interrupción `InterruptedException` en este caso, deberemos usar el método `awaitAdvanceInterruptibly(phase)` o la versión con _timeout_ explicado en el siguiente párrafo.

El método `awaitAdvanceInterruptibly(phase, timeout, timeUnit)` se encuentra sobrecargado para indicar un tiempo máximo que deseamos que el hilo sea suspendido en espera de que el resto de hilos concluyan la fase actual del `Phaser`, transcurrido el cuál se lanzará la excepción `TimeoutException` y el hilo será reactivado inmediatamente.

A diferencia de en el caso de `CyclicBarrier`, en el que la generación de la excepción `InterruptedException` o de `TimeoutException` en el método `await()` producía que la barrera fuera marcada como rota, la generación de la excepción `InterruptedException` en los métodos anteriores del `Phaser` no produce ningún cambio de estado en el mismo.

Todos los métodos vistos con anterioridad para realizar las operaciones de _arrive_ y _await advance_ retornan el número de fase en el que se encuentra el `Phaser` cuando se llaman, o un valor negativo si la sincronización ya había concluido para cuando se llama a estos métodos, es decir, cuando el `Phaser` ya había sido marcado como terminado.

Cuando el hecho de que un hilo ejecute la operación _arrive_ hace el valor de _unarrived_ pase a ser 0, se considera que la fase actual ha concluido, y en dicho hilo se ejecuta el método `onAdvance(phase, registeredParties)` del `Phaser`, que recibe el número de fase que se acaba de concluir y el número de hilos que están registrados para la próxima fase. Al cambiar de fase, _unarrived_ se reinicializa al valor de _registered parties_ y el valor de _phase_ es incrementado en una unidad.

El método `onAdvance()` debe retornar un valor booleano indicativo de si el proceso de sincronización o ha concluido o no y por tanto si el `Phaser` debe ser marcado como terminado, activando el valor _terminated_. La implementación por defecto de este método retornará `false`, a no ser que el número de participantes registrados para la nueva fase sea `0`:

**Implementación por defecto de onAdvance()**

```java
// Default implementation of onAdvance
protected boolean onAdvance(int phase, int registeredParties) {
    return registeredParties == 0;
}
```

Si se produce una excepción en este método, dicha excepción será propagada al hilo que propició su ejecución al concluir la fase y el `Phaser` no avanzará a la siguiente fase.

Para saber si un `Phaser` ha sido marcado como terminado podemos usar el método `isTerminated()`. Si queremos forzar el marcado como terminado del `Phaser` podemos usar su método `forceTermination()`, que establece el valor _true_ en _terminated_, independientemente del número de participantes que hayan ejecutado el método `arriveAndDeregister()`, o de que hayamos sobrescrito el método `onAdvance()`. Si había hilos esperando que otros finalizaran la fase actual, son reactivados.

Cuando un objeto `Phaser` entra en este estado de terminación, es decir cuando _terminated_ es _true_, los métodos relacionados con la operación _await advance_ retornan un valor negativo, en vez del valor positivo correspondiente al número de fase actual que retornan habitualmente, algo que deberemos comprobar cuando el objeto `Phaser` pueda ser terminado abruptamente.

La clase `Phaser` define además una serie de métodos informativos que nos permiten hacer un seguimiento del estado del mismo:

- `getPhase()`: Retorna la fase en la que se encuentra el `Phaser`.
- `getRegisteredParties()`: Retorna el número de participantes registrados en la fase actual del `Phaser`.
- `getArrivedParties()`: Retorna el número de participantes que han concluido la fase actual del `Phaser`.
- `getUnarrivedParties()`: Retorna el número de participantes registrados que no han concluido aún la fase actual del `Phaser`.

Veamos distintos casos de uso de `Phaser`:

**Uso de Phaser como barrera inicial de sincronización**

```java
void runTasks(List<Runnable> tasks) {
    // The thread than calls runTasks creates the Phaser and registers itself.
    final Phaser phaser = new Phaser(1);
    // Create and starts the tasks
    for (final Runnable task : tasks) {
        // Register the task. It must be done before running the tasks, so they
        // can wait each other.
        phaser.register();
        new Thread() {
            public void run() {
                // The first thing each task does is awaiting creation of all tasks.
                phaser.arriveAndAwaitAdvance();
                task.run();
            }
        }.start();
    }
    // After registering the task the thread that calls runTasks can continue
    // without any later synchronization
    phaser.arriveAndDeregister();
}
```

Como vemos el código anterior es bastante parecido al funcionamiento de una _CyclicBarrier_ que actúe como barrera inicial. Sin embargo el uso de _Phaser_ lo hace más flexible, porque no tenemos por qué saber de antemano el número de hilos a sincronizar, ya que cada uno de ellos puede registrarse, algo que no era posible en el caso de _CyclicBarrier_.

**Uso de Phaser como barrera cíclica con un número de ciclos**

```java
void startTasks(List<Runnable> tasks, final int iterations) {
    // The thread that calls startTasks creates and custom phaser is marked
    // as terminated when the number of iterations is done or no
    // parties are registered.
    final Phaser phaser = new Phaser() {
        protected boolean onAdvance(int phase, int registeredParties) {
            return phase >= iterations || registeredParties == 0;
        }
    };
    // The thread that calls startTasks register itself and each task before
    // stating them
    phaser.register();
    for (final Runnable task : tasks) {
        phaser.register();
        new Thread() {
            public void run() {
                do {
                    // Each task runs and then await to the rest to advance
                    // to the next iteration until the phaser is terminated.
                    task.run();
                    phaser.arriveAndAwaitAdvance();
                } while (!phaser.isTerminated());
            }
        }.start();
    }
    // The thread that calls startTasks can continue without any later synchronization
    phaser.arriveAndDeregister();
}
```

Como vemos, `Phaser` y `CyclicBarrier` son barreras de sincronización para múltiples hilos, pero presentan diferencias importantes en su diseño y uso:

- **Número de participantes**: `CyclicBarrier` requiere un número fijo de participantes definido en el constructor. `Phaser` permite un número variable de participantes que pueden registrarse dinámicamente en cualquier momento.
- **Operaciones de sincronización**: `CyclicBarrier` tiene un único método `await()` que combina la llegada a la barrera y la espera. Phaser separa las operaciones _arrive_ (llegada a la fase) y _await advance_ (espera a la fase), ofreciendo mayor flexibilidad.
- **Reutilización**: Ambas son cíclicas y reutilizables, pero `Phaser` ofrece un control más fino sobre el avance de fases y la terminación.
- **Manejo de fallos**: En `CyclicBarrier`, una interrupción o _timeout_ rompe la barrera para todos los hilos. En `Phaser`, las interrupciones y _timeouts_ no necesariamente rompen la barrera, ofreciendo mayor robustez y control en situaciones de error.
- **Funcionalidades avanzadas**: `Phaser` ofrece funcionalidades más avanzadas como la desregistración de participantes (`arriveAndDeregister()`), la personalización del avance de fase (`onAdvance()`) y la terminación forzada (`forceTermination()`), que no están presentes en `CyclicBarrier`.

En general, `CyclicBarrier` es más sencilla de usar para sincronizaciones básicas con un número fijo de hilos, mientras que `Phaser` ofrece mayor flexibilidad y control para escenarios más complejos con fases, registro dinámico de participantes y manejo avanzado de la sincronización.

Por tanto, `Phaser` ofrece una gran potencia y flexibilidad para la sincronización de hilos en Java, con ventajas clave como:

- **Sincronización por fases**: Permite coordinar tareas concurrentes divididas en etapas, asegurando el avance sincronizado a través de las fases.
- **Registro dinámico de participantes**: Permite que los hilos se registren en la sincronización en cualquier momento, adaptándose a escenarios donde el número de hilos no se conoce de antemano o puede variar.
- **Operaciones arrive y await advance separadas**: Ofrece mayor control sobre el proceso de sincronización, permitiendo escenarios más complejos que la simple espera en una barrera.
- **Personalización del avance de fase**: El método `onAdvance()` permite definir la lógica para determinar cuándo avanzar de fase y cuándo terminar la sincronización, adaptándose a diferentes necesidades.
- **Robustez ante interrupciones y timeouts**: El manejo de interrupciones y timeouts no rompe necesariamente la barrera, permitiendo una mayor tolerancia a fallos y un control más preciso.

Phaser es una herramienta muy versátil, ideal para aplicaciones complejas que requieren sincronización en fases, como algoritmos paralelos avanzados, frameworks de procesamiento por etapas, simulaciones complejas, juegos concurrentes con múltiples fases o cualquier escenario donde se necesite un control fino y dinámico sobre la sincronización de un grupo de hilos.

### Proyecto Phaser

En este proyecto desarrollaremos una aplicación que simula una conjunto de amigos que han quedado para tomar unas cervezas en un pub. El plan consiste en salir de casa y quedar en el pub, esperando a que lleguen todos los amigos para tomar la primera cerveza. Cuando todos hayan terminado de beber la primera cerveza, se tomarán una segunda cerveza, y cuando todos se la hayan tomado, se despedirán y se irán a casa.

En esta demo tendremos diferentes tipos de amigos:

- Tres amigos que realizan al completo todas las fases cumpliendo con las esperas de rigor (friend #0, #1 y #2, representados por la clase Friend).
- Un amigo impaciente que realizar al completo todas la fases pero que no piensa esperar a nadie (friend #3, representado por la clase ImpacientFriend).
- Un amigo que sólo se tomará una cerveza, pero que esperará a los amigos en el pub y esperará a que se terminen la primera cerveza antes de irse a casa (friend #4, representado por la clase OneBeerFriend).
- Un amigo que va a unirse más tarde, y que se tomará las cervezas que pueda dependiendo que cuando haya informado a los amigos de su incorporación. Los amigos respetuosos lo esperarán en la fase en la que se encuentren (friend #5, representado por la clase TardyFriend).
- Un amigo que para cuando trata de unirse es demasiado tarde porque el resto de amigos ya no están tomando cervezas (friend #6, representado también por la clase TardyFriend, pero que será lanzado mucho más tarde, cuando el phaser ya se encuentre terminado).

Para la sincronización se creará una clase que extienda de `Phaser` en la que sobrescribiremos el método `onAdvance()` para mostrar mensajes personalizados cuando se cambie de fase, y que de por terminada la secuenciación cuando los amigos se terminen la segunda cerveza.

**Proyecto Phaser** · [▶ Replit](https://repl.it/@PedroJoya/PR020-Phaser)

```java
import java.util.concurrent.TimeUnit;
public class Main {
    private static final int NORMAL_FRIENDS = 3;
    public static void main(String[] args) throws InterruptedException {
        int i;
        FriendsPhaser phaser = new FriendsPhaser();
        for (i = 0; i < NORMAL_FRIENDS; i++) {
            new Thread(new Friend("Friend #" + i, phaser), "Friend #" + i).start();
        }
        // This friend won't wait for anybody.
        new Thread(new ImpacientFriend("Friend #" + i, phaser), "Friend #" + i).start();
        i++;
        // This friend will drink just one beer and will go home.
        new Thread(new OneBeerFriend("Friend #" + i, phaser), "Friend #" + i).start();
        i++;
        // This friend will join be late, maybe when other friends are drinking.
        TimeUnit.SECONDS.sleep(9);
        new Thread(new TardyFriend("Friend #" + i, phaser), "Friend #" + i).start();
        i++;
        // This friend will join very very late.
        TimeUnit.SECONDS.sleep(12);
        new Thread(new TardyFriend("Friend #" + i, phaser), "Friend #" + i).start();
    }
}
```

Si ejecutamos el programa veremos el comportamiento de los distintos tipos de amigos respecto al phaser.

## 5.5 Exchanger
### Exchanger

Continuando con nuestro estudio de barreras de sincronización, analizaremos ahora la clase `Exchanger<T>` (intercambiador), que nos proporciona la API de concurrencia de Java. A diferencia de `CyclicBarrier` y `Phaser`, que sincronizan a un grupo de hilos en un punto común, `Exchanger<T>` se centra en la **sincronización de exactamente dos hilos de manera que el primero de los dos en llegar es bloqueado en espera del otro, de manera que cuando ambos llegan a dicho punto de sincronización intercambian entre ellos un determinado objeto de tipo `T`**. Esta barrera especializada permite el intercambio seguro y sincronizado de datos entre dos tareas concurrentes.

> [!definition] Exchanger
> Barrera de sincronización entre dos hilos para el intercambio de una estructura de datos

Ambos hilos tendrán definido un objeto del tipo `T` cuyas direcciones de memoria serán intercambiadas al llegar al punto de sincronización.

Para poder llevar a cabo el intercambio ambos hilos deben compartir el objeto `Exchanger<T>` y tener definido un objeto propio del tipo `T`. Al llegar al punto de sincronización, cada hilo llamará al método `exchange(T_object)` del objeto `Exchanger` pasándole el objeto `T` que aporta al intercambio. Si el otro hilo aún no ha llegado al punto de sincronización el hilo es suspendido hasta que el otro hilo ejecute el mismo método. Cuando ambos hilos hayan llamado al método `exchange(T_object)`, el hilo que estuviera esperando (el primero que llegó) será reactivado y el otro ni siquiera será bloqueado, y como valor de retorno de la llamada a `exchange(T_object)`, cada hilo recibirá el objeto proporcionando por el otro hilo, que normalmente asignará a la variable que albergaba su objeto. De esta manera, ambos hilos pueden continuar su ejecución, pero ahora su objeto en realidad corresponde al que contenía el otro hilo antes del intercambio.

Imagina dos amigos, Ana y Juan, que quieren intercambiarse cromos repetidos. Ana tiene un cromo de tipo A que quiere intercambiar, y Juan tiene un cromo de tipo B. Quedan en un punto de intercambio (el `Exchanger`). Ana llega primero al punto de intercambio y espera con su cromo de tipo A. Cuando Juan llega con su cromo de tipo B, se produce el intercambio: Ana le da su cromo de tipo A a Juan y recibe el cromo de tipo B de Juan. Ambos amigos se van del punto de intercambio, pero ahora Ana tiene el cromo de tipo B y Juan tiene el cromo de tipo A. Exchanger funciona de forma similar, pero con hilos y objetos en lugar de amigos y cromos. El punto de intercambio es el objeto `Exchanger`, y los cromos son objetos de tipo `T`.

El método `exchange(T_object, timeout, timeUnit)` está sobrecargado de manera que recibe un tiempo máximo de espera, transcurrido el cuál el hilo es reactivado automáticamente y se lanza la excepción `TimeoutException`. Si el `timeout` pasado al método es menor o igual que 0, el hilo no esperará.

Como la mayoría de los métodos bloqueantes, `exchange(T_object)` y `exchange(T_object, timeout, timeUnit)` lanzarán la excepción `InterruptedException` si el hilo es interrumpido mientras estaba esperando en dichos métodos, o si ya había sido marcado para interrupción antes de ejecutarlos, reactivando inmediatamente el hilo correspondiente.

**Exchanger**

![](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/242057/mod_resource/content/10/files/exchanger.png)


Esta clase puede ser muy útil en problemas parecidos al del productor-consumidor, especialmente en escenarios simplificados donde solo interactúan un único productor y un único consumidor. Es fundamental tener en cuenta la limitación de `Exchanger<T>`: **sólo funciona para sincronizar e intercambiar datos entre exactamente dos hilos**. Si necesitas sincronizar más de dos hilos en un patrón productor-consumidor, deberás considerar otras herramientas como colas concurrentes (`BlockingQueue`), que estudiaremos más adelante, o mecanismos de sincronización más generales.

Por tanto, `Exchanger<T>` ofrece una solución especializada y eficiente para la sincronización e intercambio de datos entre dos hilos en Java, con las siguiente ventajas principales:

- **Sincronización y transferencia atómica**: Asegura que el intercambio de objetos entre dos hilos se realice de forma segura y sincronizada, evitando condiciones de carrera y garantizando la integridad de los datos.
- **Simplicidad para patrones de dos hilos**: Simplifica la implementación de patrones de interacción entre dos hilos que necesitan intercambiar información en un punto específico de su ejecución.
- **Bidireccionalidad del intercambio**: Permite que ambos hilos aporten y reciban un objeto en el punto de sincronización, facilitando la comunicación bidireccional.

Sin embargo, es fundamental recordar sus limitaciones:

- **Limitación a dos hilos**: Exchanger está diseñado exclusivamente para sincronizar dos hilos. No es adecuado para sincronizar grupos mayores de hilos.
- **Intercambio único por sincronización**: En cada punto de sincronización, solo se produce un intercambio de objetos. Para intercambios más complejos o múltiples, se requerirían múltiples usos de Exchanger o el uso de otros mecanismos.

### Proyecto Exchanger

En este proyecto desarrollaremos una aplicación para simular el problema del productor-consumidor con un solo productor y un solo consumidor, que intercambiarán el buffer de datos una vez éste se haya llenado, para lo que hará uso de la clase `Exchanger`.

**Proyecto Exchanger** · [▶ Replit](https://repl.it/@PedroJoya/PR021-Exchanger)

```java
import java.util.List;
import java.util.concurrent.Exchanger;
public class Main {
    public static final int BUFFER_SIZE = 10;
    public static void main(String[] args) {
        Exchanger<List<Integer>> exchanger = new Exchanger<>();
        Thread doughnutProducerThread = new Thread(new DoughnutProducer(exchanger),
        "Doughnut producer");
        Thread doughnutConsumerThread = new Thread(new DoughnutConsumer(exchanger),
        "Doughnut consumer");
        doughnutProducerThread.start();
        doughnutConsumerThread.start();
    }
}
```

Si ejecutamos el programa veremos como el productor y el consumidor se interambian las respecivas bandejas cuando la del productor está llena y la del consumidor vacía.

---

## Esquema

| Clase | Para qué sirve | Participantes | ¿Reutilizable? |
| --- | --- | --- | --- |
| `CountDownLatch` | Esperar a que ocurran N eventos (`countDown()`) | Fijo, eventos (varios por hilo) | No (un solo uso) |
| `CyclicBarrier` | Que N hilos se esperen en un punto | Fijo, un evento por hilo | Sí (se resetea solo) |
| `Phaser` | Barrera por fases con registro dinámico | Variable | Sí (por fases) |
| `Exchanger<T>` | Intercambiar un objeto entre dos hilos | Exactamente 2 | Sí (por intercambio) |

## Relaciones

- [[04 - Cerrojos|4 - Cerrojos]]: los mecanismos de exclusión mutua previos.
- [[03 - Gestión de hilos#3.7 Esperar la finalización de un hilo]]: `join()`, la sincronización final más básica.
- [[Examen 2025-26 - PSyP RA2 Hilos (1T)]]: usa `CountDownLatch` y `CyclicBarrier`.
- [[DAM/Programacion_de_Servicios_y_Procesos/Indice]]: el Tema 6 sigue con las variables atómicas.

## Para repasar

- [ ] Qué diferencia una barrera de un cerrojo o un semáforo.
- [ ] `CountDownLatch`: `await()`, `countDown()`, `getCount()` y por qué no es reutilizable.
- [ ] `CyclicBarrier`: `await()`, la acción al abrir la barrera, `reset()` y el estado _broken_.
- [ ] `Phaser`: `register()`, `arrive()`, `awaitAdvance()`, `arriveAndAwaitAdvance()`, `arriveAndDeregister()` y `onAdvance()`.
- [ ] `Exchanger`: `exchange()` y por qué es solo para dos hilos.
- [ ] Cuándo usar cada una (contar eventos, esperar en un punto, fases dinámicas, intercambiar datos).
