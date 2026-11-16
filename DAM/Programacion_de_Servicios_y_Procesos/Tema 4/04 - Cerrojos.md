---
asignatura: PSyP
tema: 4
tipo: tema
estado: completo
fecha: 2026-11-16
tags:
  - DAM/tema
  - DAM/psyp/cerrojos
  - DAM/psyp/sincronizacion
  - DAM/psyp/volatile
  - DAM/psyp/synchronized
  - DAM/psyp/lock
  - DAM/psyp/condition
  - DAM/psyp/readwritelock
  - DAM/psyp/stampedlock
  - DAM/psyp/semaphore
  - DAM/psyp/filosofos
---

# 4 · Cerrojos

> [!info] Asignatura
> [[DAM/Programacion_de_Servicios_y_Procesos/Indice|Programación de Servicios y Procesos]] · Tema 4 · Cerrojos y sincronizadores

## Índice del tema

- [[#4.1 Introducción a los sincronizadores]] ✅
- [[#4.2 Volatile]] ✅
- [[#4.3 Cerrojo intrínseco]] ✅
- [[#4.4 Sincronización independiente (lock striping)]] ✅
- [[#4.5 Espera activa (spin waiting)]] ✅
- [[#4.6 Condiciones y wait/notify]] ✅
- [[#4.7 La interfaz Lock]] ✅
- [[#4.8 Condition]] ✅
- [[#4.9 ReentrantReadWriteLock]] ✅
- [[#4.10 StampedLock]] ✅
- [[#4.11 Semaphore]] ✅
- [[#4.12 La cena de los filósofos]] ✅

---

## 4.1 Introducción a los sincronizadores
### Necesidad de sincronización

La programación multihilo ofrece grandes ventajas en términos de rendimiento y capacidad de respuesta, pero introduce desafíos importantes en la gestión de recursos compartidos. Uno de los desafíos más fundamentales y frecuentes en la programación concurrente (multihilo) surge cuando múltiples hilos necesitan acceder y manipular recursos compartidos. Un recurso compartido puede ser cualquier elemento que pueda ser utilizado por más de un hilo, como variables de datos en memoria, estructuras de datos compartidas (listas, mapas, colas, etc.), ficheros en disco, conexiones de red, conexiones a bases de datos, o cualquier otro objeto o recurso que sea accesible desde múltiples hilos de forma concurrente.

En muchas aplicaciones multihilo, es habitual que distintos hilos necesiten leer y escribir sobre las mismas variables de datos, modificar las mismas estructuras de datos compartidas, o acceder al mismo fichero o conexión de base de datos. Esta compartición de recursos entre hilos introduce potenciales problemas de concurrencia, como la corrupción de datos o el comportamiento impredecible de la aplicación, ya que las operaciones de lectura y escritura sobre recursos compartidos realizadas por múltiples hilos de forma simultánea pueden interferir entre sí y provocar resultados incorrectos o inesperados.

En particular, la concurrencia descontrolada en el acceso a recursos compartidos puede dar lugar a las temidas race conditions (condiciones de carrera), que son errores intermitentes y difíciles de reproducir, además de difíciles de detectar y depurar, y que pueden comprometer la corrección y la estabilidad de la aplicación multihilo. Para evitar las race conditions y garantizar la integridad y la consistencia de los datos en entornos concurrentes, es esencial implementar mecanismos de sincronización que controlen y coordinen el acceso de los hilos a los recursos compartidos, asegurando que las operaciones críticas se ejecuten de forma segura y atómica, sin interferencias entre hilos.

En concreto, existen dos tipos de race conditions muy característicos y frecuentes en la programación multihilo, que ilustran los problemas que pueden surgir al compartir recursos entre hilos sin una sincronización adecuada:

El problema Read-modify-write (leer-modificar-escribir)es un tipo de race condition que se produce cuando dos o más hilos intentan realizar una secuencia de operaciones que implica leer un valor de una variable compartida, modificar ese valor basándose en el valor leído, y escribir el nuevo valor modificado de vuelta en la variable compartida.

El problema surge cuando varios hilos ejecutan esta secuencia de operaciones de forma concurrente y entrelazada, ya que el resultado final de la operación puede depender del orden relativo en el que se ejecuten las operaciones de cada hilo, y no del orden lógico esperado, provocando resultados incorrectos o inconsistentes en la variable compartida.

Para que esta operación pueda causar un problema, es necesario que el nuevo valor dependa de alguna forma del valor anterior (como se vio en el ejemplo de la exclusión mutua).

Un ejemplo cotidiano de read-modify-write sería una cuenta bancaria compartida por dos personas. Ambas personas intentan retirar dinero de la cuenta casi al mismo tiempo. Si no hay un mecanismo de sincronización adecuado, podría ocurrir que el saldo final no fuera correcto, por ejemplo ambas personas leen el saldo inicial antes de que ninguna haya realizado su retiro, y luego calculan y escriben sus nuevos saldos basándose en ese saldo obsoleto, sin tener en cuenta el retiro simultáneo de la otra persona.

**Read-modify-write**

```text
saldo = 100; // Recurso compartido
Hilo persona1:
leer saldo; // Lee 100
saldo = saldo - 50; // Calcula 50
escribir saldo; // Escribe 50
Hilo persona2:
leer saldo; // Lee 100 (¡valor obsoleto!)
saldo = saldo - 30; // Calcula 70
escribir saldo; // Escribe 70 (¡sobrescribe el valor de persona1!)
// Saldo
final incorrecto: 70 (debería ser 20)
```

El problema Check-then-act (comprobar y entonces actuar) es un tipo de race condition que se produce cuando dos o más hilos comprueban una determinada condición sobre un recurso compartido, y luego actúan en base a esa condición.

El problema surge cuando la condición puede cambiar entre el momento en que un hilo comprueba la condición y el momento en que actúa en base a ella, debido a la ejecución concurrente de otros hilos que también pueden modificar el recurso compartido y alterar la condición comprobada inicialmente.

Un ejemplo cotidiano de este problema sería una lista de tareas pendientes compartida por dos trabajadores. Ambos trabajadores quieren coger la siguiente tarea pendiente de la lista para realizarla. Si no hay un mecanismo de sincronización adecuado, podría ocurrir que se produjera un error, si ambos trabajadores comprueban simultáneamente si la lista tiene tareas antes de que ninguno haya cogido ninguna tarea. Luego, ambos intentan actuar en base a esa comprobación obsoleta, intentando eliminar la primera tarea de la lista. Sin embargo, cuando el Trabajador 2 intenta actuar, la lista ya ha sido modificada por el Trabajador 1, y la condición comprobada inicialmente (lista no vacía) ya no se cumple necesariamente.

**Check-then-act**

```text
Lista tareasPendientes = ["Tarea A", "Tarea B"]; // Recurso compartido
Hilo trabajador1: si tareasPendientes no está vacía: // Comprueba (está no vacía)
tarea = tareasPendientes.eliminarPrimera(); // Actúa (elimina "Tarea A")
realizarTarea(tarea);
Hilo trabajador2: si tareasPendientes no está vacía: // Comprueba (está no vacía - ¡obsoleto!)
tarea = tareasPendientes.eliminarPrimera(); // Actúa (¡error! intenta eliminar de lista ya modificada)
realizarTarea(tarea);
// Posible error: Intento de eliminar de lista vacía o inconsistencia en las tareas asignadas
```

Para prevenir que se produzcan estas y otras race conditions, debemos asegurarnos de que el código problemático (la sección crítica) se ejecuta de forma atómica. La atomicidad implica que una secuencia de operaciones se ejecuta como una única e indivisible unidad de trabajo, de manera que mientras un hilo está ejecutando la sección crítica, ningún otro hilo puede interrumpirlo o ejecutar la misma sección crítica hasta que el primer hilo abandone la sección crítica. De esta forma, se garantiza que el estado del recurso compartido se mantiene consistente y válido durante la ejecución de la sección crítica, evitando las race conditions y los errores de concurrencia.

### Objetos thread-safe por defecto

En Java, no todos los tipos de datos y objetos son inherentemente seguros para su uso en entornos multihilo (thread-safe). Por defecto, la mayoría de las clases y objetos mutables no son thread-safe, y requieren la implementación de mecanismos de sincronización explícitos para garantizar su uso seguro en aplicaciones concurrentes.

Sin embargo, existen algunos tipos de datos y objetos en Java que sí son thread-safe por defecto, debido a sus características intrínsecas. Estos objetos thread-safe por defecto pueden ser utilizados de forma segura en múltiples hilos sin necesidad de sincronización adicional, lo que simplifica la programación multihilo y reduce el riesgo de errores de concurrencia. Los principales tipos de objetos thread-safe por defecto en Java son:

- **Las variables de tipo primitivo son thread-safe**: Las variables de tipo primitivo en Java son inherentemente thread-safe debido a su propia naturaleza y a la forma en que se gestionan en memoria. Cuando las variables de tipo primitivo se pasan como argumentos a los constructores de las tareas (`Runnable`) que se ejecutan en los hilos, siempre se pasan por valor. Esto significa que cada tarea recibe su propia copia independiente de la variable primitiva. Si creamos distintos objetos `Runnable` y los ejecutamos en distintos hilos, los hilos no compartirán la misma instancia de la variable. Por lo tanto, cada hilo trabaja con su propia copia local de la variable primitiva, y las modificaciones que realice un hilo en su copia no afectarán a las copias de otros hilos. Al no haber compartición de la misma variable primitiva entre hilos, no hay riesgo de race conditions, y por lo tanto, se consideran thread-safe por defecto.
- **Los objetos inmutables son thread-safe**: Los objetos inmutables en Java (objetos cuyo estado interno no puede ser modificado después de su creación) son inherentemente thread-safe debido a su propiedad de inmutabilidad. Una vez que un objeto inmutable ha sido creado, su estado interno permanece constante e inalterable durante toda su vida útil. Como los objetos inmutables no pueden ser modificados después de su creación, no existe la posibilidad de que múltiples hilos intenten modificar el estado del objeto de forma concurrente y provocar race conditions o inconsistencia de datos. Una vez que un objeto inmutable ha sido creado, puede ser compartido y accedido de forma segura por múltiples hilos simultáneamente, sin necesidad de sincronización adicional. Como hemos visto, los problemas de concurrencia suelen aparecer cuando queremos modificar el valor de un objeto después de haber comprobado u obtenido su valor anterior. Sin embargo, en los objetos inmutables, no se permite la modificación del objeto en sí mismo después de la creación, por lo que este tipo de problemas no se producen. Por lo tanto, los objetos inmutables son considerados thread-safe por defecto. Cuando queremos realizar una operación de modificación (entre comillas) sobre un objeto inmutable, en realidad no se modifica el objeto original en sí mismo. En su lugar, se crea una nueva instancia del objeto inmutable con el nuevo valor resultante de la operación, pero el objeto original permanece inalterado. Esta forma de operar con objetos inmutables garantiza la seguridad en entornos multihilo, ya que no hay modificación del estado interno de los objetos compartidos, y por lo tanto, no hay riesgo de race conditions o inconsistencia de datos.

**Ejemplo de clase inmutable**

```java
public class ImmutableValue{
    private int value = 0;
    public ImmutableValue(int value){
        this.value = value;
    }
    public int getValue(){
        return this.value;
    }
    public ImmutableValue add(int valueToAdd){
        return new ImmutableValue(this.value + valueToAdd);
    }
}
```

Java proporciona varias clases inmutables de uso común, como `String`, que representa cadenas de texto inmutables; las clases wrapper de tipos primitivos como `Integer` y `Long`; y clases para representar valores numéricos de precisión arbitraria como `BigDecimal`. Estas clases pueden ser utilizadas de forma segura en entornos multihilo sin necesidad de sincronización.

Es fundamental comprender que la thread-safety es una propiedad de cada clase u objeto individualmente, y no se hereda o transmite automáticamente a clases u objetos que referencian o contienen objetos thread-safe. Un objeto de una clase inmutable siempre es thread-safe por sí mismo, ya que su estado no puede cambiar después de la creación. Sin embargo, un objeto que tenga una referencia a un objeto inmutable no tiene por qué ser thread-safe automáticamente.

La thread-safety de un objeto depende de cómo se gestionan y manipulan sus atributos internos, incluidas las referencias a otros objetos, y de si las operaciones que modifican el estado del objeto están sincronizadas adecuadamente para evitar _race conditions_ en entornos multihilo.

Por ejemplo, aunque los objetos de la clase `ImmutableValue` (del ejemplo anterior) sí son thread-safe por ser inmutables, los objetos de la clase `Calculator` no son thread-safe, a pesar de que `Calculator` utiliza una referencia a un objeto `ImmutableValue` que sí es thread-safe. La clase `Calculator` no es inmutable, sino que es mutable, ya que permite modificar su estado interno a través de los métodos `setValue()` y `add()`, que cambian la referencia `currentValue` a nuevos objetos `ImmutableValue`. Estas operaciones de modificación del estado de `Calculator` no están sincronizadas, por lo que si múltiples hilos intentan llamar a los métodos `setValue()` o `add()` de la misma instancia de `Calculator` simultáneamente, se pueden producir _race conditions_ e inconsistencia de datos en el estado de `Calculator`, a pesar de que el atributo current`Value sea de tipo`ImmutableValue` (que sí es thread-safe).

**Una clase no es thread-safe por usar un campo de una clase inmutable**

```java
public class Calculator{
    private ImmutableValue currentValue = null;
    public ImmutableValue getValue(){
        return currentValue;
    }
    public void setValue(ImmutableValue newValue){
        this.currentValue = newValue;
    }
    public void add(int newValue){
        this.currentValue = this.currentValue.add(newValue);
    }
}
```

En este caso, la clase `Calculator` es mutable, ya que su estado interno (la referencia `currentValue`) puede cambiar. Esta mutabilidad, aunque use un objeto inmutable internamente, es lo que introduce los problemas de concurrencia

### Mecanismos de sincronización

Dado que la mayoría de los objetos en Java no son thread-safe por defecto, se necesitan mecanismos de sincronización. Para ayudar a los programadores a implementar secciones críticas, Java, y la mayoría de los lenguajes de programación) ofrecen distintos mecanismos de sincronización. En general, llamamos mecanismo de sincronización a la palabra reservada o clase que es usada para controlar el flujo de hilos cooperativos en base a su estado ([ver](https://en.wikipedia.org/wiki/Synchronization_\(computer_science\))).

Los mecanismos de sincronización en Java proporcionan una o varias de las siguientes capacidades fundamentales para la programación concurrente:

- **Visibilidad**: Asegura que los cambios realizados por un hilo en un recurso compartido son visibles para el siguiente hilo que acceda a dicho recurso. Si no se cumpliera este requisito, los hilos podrían estar trabajando con valores inconsistentes para el recurso. La visibilidad no está implementada por defecto en los tipos primitivos de Java.
- **Exclusión mutua**: Permite el acceso concurrente y la actuación de datos compartidos mutables sin producir race conditions. Para ello se implementa el concepto de sección crítica, que consiste en un bloque de código que accede a un recurso compartido y que no puede ser ejecutado a la vez por más de un hilo en un momento dado. Cuando un hilo quiere acceso a una sección crítica, usa el mecanismo de sincronización para averiguar si ya hay algún otro hilo ejecutándola. Si la sección crítica está disponible, el hilo entra en ella. Si, por el contrario, ya está ocupada, el hilo es suspendido por el mecanismo de sincronización hasta que el hilo que la está ocupando termine la ejecución de la sección crítica. Cuando haya más de un hilo esperando para poder ejecutar la misma sección crítica, la JVM elige uno de ellos, y el resto esperan su turno.
- **Coordinación**: Asegura que el código se ejecuta en el orden correcto, en el momento correcto y bajo las condiciones necesarias. Por ejemplo, un hilo puede necesitar esperar a que otro hilo complete una tarea antes de poder continuar con la suya.
- **Barrera de sincronización**: Asegura que varios hilos deben suspender su ejecución en un determinado punto de sincronización (barrera) hasta que todos los hilos hayan llegado a dicho punto.

Los mecanismos de sincronización en Java se basan en **primitivas de bajo nivel proporcionadas por el sistema operativo y la JVM**. Estas primitivas permiten a los hilos bloquearse y desbloquearse, esperar por condiciones y señalizar eventos para coordinar su ejecución y el acceso a los recursos compartidos.

## 4.2 Volatile
### Volatile

Podemos pensar en las variables `volatile` como un mecanismo de sincronización ligero, ya que requiere poco código y suponen muy poca sobrecarga en tiempo de ejecución. El inconveniente es que sólo pueden ser usados para resolver un cierto tipo de problemas concretos, un subconjunto de los que pueden ser resueltos con otros tipos de mecanismos de sincronización más robustos, aunque más costosos en términos de rendimiento y complejidad.

> [!warning] Aviso
> Las variables de instancia `volatile` resuelven la visibilidad, pero NO la exclusión mutua.

El motivo es que, de las capacidades de sincronización, `volatile` **solo garantiza la visibilidad**. Es decir, asegura que los cambios en una variable de instancia `volatile` son visibles para todos los hilos inmediatamente. Sin embargo, **no proporciona exclusión mutua**, por lo que no protege contra _race conditions_ en operaciones compuestas (como _read-modify-write_).

Técnicamente, la palabra clave `volatile` en Java indica al compilador y a la JVM que una variable de instancia de una clase debe ser siempre leída directamente de la memoria principal y escrita directamente en la memoria principal, en lugar de utilizar la caché del hilo. Esto asegura que todos los hilos que accedan a una variable de instancia `volatile` de un objeto compartido siempre vean el valor más reciente de la variable de instancia, evitando problemas de visibilidad y datos obsoletos en la caché, de manera uqe se cumpla la propiedad de visibilidad.

> [!warning] Aviso
> El modificador volatile solo es útil y, por lo tanto, solo está permitido en variables de instancia y variables de clase estáticas. Esto se debe a que estas variables se almacenan en el _heap_ en memoria, que es una zona compartida por todos los hilos, mientras que las variables locales a métodos son almacenadas en la pila de cada hilo, por lo que no son compartidas y por tanto no tiene sentido el uso de `volatile` en este caso.

`volatile` significa que las operaciones de lectura y escritura en esta variable de instancia son lecturas `volatile` y escrituras `volatile`. Y esto tiene que ver con la existencia de relaciones _happens-before_ ("ocurre antes") entre una operación de escritura y una operación de lectura sobre la variable de instancia. La especificación de Java dice que automáticamente se asegura una relación _happens-before_ (ocurre antes) entre la escritura de una variable de instancia `volatile` y su lectura. De igual forma, también se asegura existe entre lecturas sincronizadas o `volatile` y escrituras sincronizadas o `volatile`.

Una referencia `volatile` en un contenedor mutable no protege el contenido de este contenedor contra condiciones de carrera. Al no cumplir con la exclusión mutua, las variables de instancia `volatile` sólo pueden ser usadas como mecanismo de sincronización en aquellos casos en los que no existen restricciones respecto a varias variables de instancia a la vez o entre el valor actual de la variable de instancia y sus valores futuros (invariantes).

**Conflicto de escritura-lectura**

![](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/242057/mod_resource/content/10/files/write-write-conflict.png)


Para definir una variable de instancia como `volatile` simplemente debemos comenzar su declaración con la palabra reservada `volatile`, como en:

**Definir una variable de instancia `volatile`**

```java
public volatile int value;
```

En general, para poder utilizar una variable de instancia `volatile` de manera _thread-safe_, deben cumplirse las siguientes dos condiciones:

1. Que la escritura de la variable de instancia no dependa de su valor actual. El motivo es que el declarar la variable de instancia como `volatile` NO asegura que la operación de lectura del valor actual más el de escritura del nuevo valor se vaya a realizar de forma atómica. Por tanto no deben utilizarse para, por ejemplo, contadores, a no ser que estemos seguros de que sólo va a ser modificada por un único hilo y que el resto de hilos tan sólo va a leer su valor.

**Problema de escritura que depende del valor actual**

```java
// Ejemplo de contador NO seguro con volatile (¡NO USAR!)
public class ContadorVolatile {
    public volatile int contador = 0;
    public void incrementar() {
        contador++; // ¡Operación NO atómica: read-modify-write!
    }
}
```

1. Que la variable de instancia no participa en invariantes (condición que no varía) con otras variables de instancia. El motivo es que si la variable de instancia en cuestión, por ejemplo `extremo_inferior` está relacionada con otro, por ejemplo `extremo_superior` mediante alguna condición que no puede variar, `extremo_inferior <= extremo_superior`, definir ambas variables de instancia como `volatile` NO asegura que se siga cumpliendo el invariante, al no realizarse la comprobación del invariante y la escritura de forma atómica.

**Problema de invariante**

```java
// Ejemplo de invariante NO seguro con volatile (¡NO USAR!)
public class IntervaloVolatile {
    public volatile int extremoInferior;
    public volatile int extremoSuperior;
    public void fijarIntervalo(int inferior, int superior) {
        // Invariante: extremoInferior <= extremoSuperior
        if (extremoInferior <= extremoSuperior) {
            extremoInferior = inferior;
            extremoSuperior = superior;
            // ¡Peligro! Otro hilo podría leer estado inconsistente entre las dos asignaciones
        }
    }
}
```

El uso de variables de instancia `volatile` tiene, sin embargo, una serie de ventajas:

- Son mucho más fáciles de usar.
- Como no bloquean los hilos que acceden al recurso, es menos probable que se produzcan problemas de escalabilidad al aumentar el número de hilos.
- Cuando los accesos al recurso es mayoritariamente para lectura y no para escritura, suponen una mejora de rendimiento frente a otros sistemas de sincronización.

Algunos casos típicos en los que podemos usar variables de instancia `volatile` frente a otros mecanismos de sincronización son los siguientes:

- Con variables de instancia que actúan como `flags` de estado.
- Con variables de instancia que sólo se actualizan una única vez.
- Con variables de instancia que son actualizadas desde un único hilo, como por ejemplo un hilo en segundo plano que almacena el valor de la temperatura actual y el resto de hilos simplemente leen dicho campo.

A pesar de sus ventajas, es crucial recordar que `volatile` es un mecanismo de sincronización limitado. No es adecuado para situaciones que requieran atomicidad en operaciones compuestas, exclusión mutua o coordinación compleja entre hilos. En estos casos, se deben utilizar otros mecanismos de sincronización más robustos, que estudiaremos dentro de poco.

### Proyecto Volatile

En este proyecto vamos a realizar un programa que demuestra un caso extremo en el que es necesario el empleo de la palabra reservada `volatile`. El hilo principal define una variable de instancia accesible desde otros dos hilos: uno que simplemente detecta cambios en el valor de la variable de instancia y otro cuyo cometido es producir dichos cambios.

**Proyecto Volatile** · [▶ Replit](https://repl.it/@PedroJoya/PR008-Volatile)

[Main](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/242057/mod_resource/content/10/tema4-2/#__tabbed_1_1)

```java
public class Main {
    // Try and remove volatile keyword and run. See what happens.
    private static volatile int value = 0;
    public static void main(String[] args) {
        new ChangeListener().start();
        new ChangeMaker().start();
    }
    static class ChangeListener extends Thread {
        @Override
        public void run() {
            int localValue = value;
            // JVM can't update cache value of "value" field, because is occupied
            // permforming the infinite loop. So we have to define the field as
            // volatile
            // to ensure it's cache value is updated when updated from another thread.
            while (localValue < 5) {
                if (localValue != value) {
                    System.out.printf("Detected new value: %d\n", value);
                    localValue = value;
                }
            }
        }
    }
    static class ChangeMaker extends Thread {
        @Override
        public void run() {
            int localValue = value;
            while (value < 5) {
                System.out.printf("Incrementing value to %d\n", localValue + 1);
                value = ++localValue;
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    return;
                }
            }
        }
    }
}
```

Si ejecutamos el programa veremos que uno de hilos secundarios detecta los cambios producidos en la variable de instancia desde el otro hilo secundario. Sin embargo, si quitamos la palabra reservada `volatile` en la definción de la variable de instancia, el hilo secundario no será capaz de detectar los cambios que produzca el otro hilo sobre la variable de instancia.

## 4.3 Cerrojo intrínseco

### Sincronizadores de acceso a recursos

Los sincronizadores de acceso a recursos son mecanismos esenciales en _Java_ para garantizar la integridad de datos en entornos concurrentes. Entre los más utilizados destacan:

- `synchronized`: Bloquea métodos o secciones críticas para asegurar exclusión mutua, aunque presenta limitaciones, como por ejemplo la falta de timeouts, interrupción durante la espera o el modo justo (_fairness_).
- `ReentrantLock`: Ofrece funcionalidades avanzadas (timeouts, interrupción durante la espera, _fairness_) y mayor flexibilidad que `synchronized`.
- `ReentrantReadWriteLock`: Separa bloqueos de lectura y escritura, permitiendo múltiples lectores o un único escritor, ideal para escenarios con alta concurrencia de lecturas.
- `StampedLock`: Optimiza el acceso con modos optimista (lecturas rápidas sin bloqueo) y pesimista (bloqueo tradicional), mejorando rendimiento en contención alta.
- `Semaphore`: Controla el acceso a un recurso mediante permisos, útil para limitar el número de hilos que pueden acceder simultáneamente (ej: pools de conexiones).

Estos mecanismos permiten gestionar eficientemente la contención, evitar condiciones de carrera y garantizar consistencia en aplicaciones multihilo. La elección depende del escenario: desde bloqueos simples (`synchronized`) hasta control fino con `StampedLock` o `Semaphore`. Su uso correcto es clave para diseñar sistemas concurrentes robustos y escalables.

Veamos una tabla comparativa entre ellos:

|Característica|synchronized|ReentrantLock|ReentrantReadWriteLock|StampedLock|Semaphore|
|---|---|---|---|---|---|
|**Tipo**|Palabra clave intrínseca|Interfaz `Lock`|Interfaz `ReadWriteLock`|Clase `StampedLock`|Clase `Semaphore`|
|**Propósito principal**|Bloquear acceso a métodos/bloques para **exclusión mutua**.|Alternativa flexible a `synchronized` con más funcionalidades.|Permite múltiples lectores o un único escritor.|Versión optimizada de `ReadWriteLock` con soporte para modos optimistas y pesimistas.|Controlar el **número de hilos** que acceden a un recurso.|
|**Reentrante**|Sí|Sí|Sí (lectura/escritura)|Sí (en modo pesimista)|No|
|**Exclusión mutua**|Sí|Sí|Sí (escritura) / No (lectura)|Sí (dependiendo del modo)|Sí (mediante permisos)|
|**Soporte para timeout**|No|Sí (`tryLock()`)|Sí (`tryLock()`)|Sí (`tryReadLock()`, etc.)|Sí (`tryAcquire()`)|
|**Interrupción durante espera**|No|Sí (`lockInterruptibly()`)|Sí (`lockInterruptibly()`)|Sí (en métodos específicos)|Sí (`acquireInterruptibly()`)|
|**Métodos clave**|`synchronized (obj) {}`|`lock()`, `unlock()`, `tryLock()`|`readLock()`, `writeLock()`|`readLock()`, `writeLock()`, `tryOptimisticRead()`|`acquire()`, `release()`, `tryAcquire()`|
|**Rendimiento**|Alto (bloqueo rígido)|Alto (más flexible)|Alto (mejor para lecturas concurrentes)|Alto (modo optimista mejora rendimiento)|Medio (depende de los permisos)|
|**Uso típico**|Métodos o bloques críticos simples.|Control fino de concurrencia con timeouts/interrupciones.|Escenarios con múltiples lectores y pocos escritores.|Escenarios con alta contención de lectura y necesidad de optimización.|Limitar acceso a recursos finitos (ej: conexiones en un pool).|
|**Constructor**|N/A (palabra clave)|`new ReentrantLock()`|`new ReentrantReadWriteLock()`|`new StampedLock()`|`new Semaphore(int permits)`|
|**Fairness**|No (puede causar inanición)|Opcional (`fair` en constructor)|Opcional (`fair` en constructor)|No|Opcional (`fair` en constructor)|
|**Condición de bloqueo**|Mediante `wait()`|Permite usar `Condition`|No soporta `Condition`|Permite `Condition` en modo pesimista|No aplica (controla permisos).|

A lo largo de los siguientes apartados iremos estudiando estos mecanismos.

### Cerrojo intrínseco

Como hemos visto, la exclusión mutua es esencial para evitar _race conditions_ en entornos multihilo. Dado que la exclusión mutua no está implementada por defecto en los tipos de Java, necesitamos mecanismos de sincronización.

El concepto de **monitor** es una construcción de sincronización de alto nivel. Un monitor consta de dos componentes principales:

- **Cerrojo implícito** (mutex): Un mecanismo de exclusión mutua que asegura que solo un hilo a la vez puede ejecutar el código protegido. En Java, se obtiene al ingresar a un método o bloque `synchronized`.
- **Variable de condición de sincronización implícita:** Un mecanismo para que los hilos, una vez dentro del monitor, puedan liberar temporalmente el cerrojo y esperar a que se cumpla una condición específica (estudiaremos sobre este componente en un apartado posterior)

Monitor

Objeto que actúa como vigilante de que el acceso a una determinada sección crítica se realice en exclusión mutua, permitiendo gestionar condiciones de sincronización.

En Java, no usamos una palabra reservada o clase especial para crear un monitor, sino que el lenguaje implementa este patrón de manera **implícita** en cada objeto. Cada objeto en Java puede actuar como un monitor gracias a la palabra clave `synchronized`. Por este motivo recibe el nombre de **cerrojo intrínseco**, ya que no es ningún elemento externo el que actúa como cerrojo, sino un elemento interno asociado a propio objeto.

Los términos monitor y cerrojo intrínseco se usan a menudo indistintamente para referirse al mismo mecanismo de sincronización en Java. Monitor es un término más genérico de la teoría de la concurrencia, mientras que cerrojo intrínseco es el término específico de Java para la implementación del monitor asociado a cada objeto.

Cada objeto tiene un cerrojo intrínseco asociado a él. Por convención, un hilo que necesita acceso exclusivo y consistente a los campos de un objeto tiene que adquirir el bloqueo intrínseco del objeto antes de acceder a ellos, y luego liberar el cerrojo intrínseco cuando haya terminado de usarlos.

Se dice que un hilo es propietario (están en posesión) del cerrojo intrínseco en el periodo de tiempo transcurrido desde que adquiere el cerrojo hasta que lo libera. Solo un hilo puede ser propietario del cerrojo intrínseco de un objeto en un momento dado.

Mientras un hilo posea un el cerrojo intrínseco, ningún otro hilo puede adquirir el mismo cerrojo, y al intentarlo quedará bloqueado hasta que el cerrojo haya sido liberado por el hilo que lo poseía. El hecho de que el hilo quede bloqueado implica que no se puede interrumpir mientras que no adquiera el cerrojo.

Cuando un hilo libera un cerrojo intrínseco, el sistema garantiza que dicha liberación se realizará antes de que otro hilo que estuviera bloqueado en espera del cerrojo lo adquiera (esta es la relación _happens-before_ que comentamos anteriormente), lo que **asegura que los efectos de la sección crítica ejecutada por el hilo anterior son visibles para el siguiente hilo que adquiera el cerrojo**.

Por tanto, los cerrojos intrínsecos de Java actúan sobre dos propiedades de los mecanismos de sincronización: por un lado hacer cumplir el acceso exclusivo al estado de un objeto, es decir, la **exclusión mutua**, y, por otro lado, asegurar la **visibilidad** de los cambios en todos los hilos, garantizando que determinadas acciones se llevan a cabo antes que otras (lo que se conoce como relaciones _happens-before_), asegurando que los cambios realizados dentro de una sección crítica son visibles para otros hilos que posteriormente adquieran el mismo cerrojo.

Por este motivo, si el acceso a un determinado campo está siendo protegido con un cerrojo intrínseco no es necesario (ni recomendable) definir dicho campo como `volatile`, ya que el cerrojo intrínseco ya garantiza la visibilidad, debido a que cuando un hilo trata de liberar el cerrojo intrínseco, los valores cacheados son escritos en las variables compartidas en memoria principal, lo que implica que el siguiente hilo que adquiera el mismo cerrojo siempre verá los valores más recientes de dichas variables compartidas.

### La palabra reservada `synchronized`

En Java, podemos usar la palabra reservada `synchronized` para controlar el acceso concurrente a un objeto. Cuando declaramos un método de una clase como `synchronized`, estamos indicando que cuando un hilo llame a dicho método en un determinado objeto automáticamente tratará de adquirir el cerrojo intrínseco asociado a dicho objeto antes de poder ejecutarlo, y que liberará automáticamente el cerrojo intrínseco cuando se termine de ejecutar el método, tanto si ha retornado satisfactoriamente como si se ha producido una excepción.

**Definición de un método synchronized**

```java
public class Account {
    // ...
    public synchronized void deposit(float amount) {
        // ...
    }
}
```

Método synchronized

Al definir un método como `synchronized` convertimos su código en una sección crítica accesible bajo exclusión mutua

En la práctica esto implica que cuando un hilo esté ejecutando un método declarado como `synchronized` de un determinado objeto, ningún otro hilo podrá ejecutar dicho método ni cualquier otro método `synchronized` del mismo objeto, siendo bloqueado hasta que el hilo que está en posesión del cerrojo intrínseco asociado al objeto lo libere.

La definición de métodos `synchronized` no afecta a la ejecución de otros métodos de la clase que no se hayan definido como `synchronized`, ya que para ejecutar éstos no es necesario adquirir el cerrojo intrínseco.

De esta manera, al usar la palabra reservada `synchronized` en la definición de un método, convertimos su código en una sección crítica accesible bajo exclusión mutua.

**Conflicto de escritura-lectura**

![](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/242057/mod_resource/content/10/files/monitor.png)


El comportamiento de la palabra reservada `synchronized` es ligeramente diferente si el método es además estático (`static`), ya que en dicho caso, el cerrojo intrínseco estará asociada a la clase y no a una determinada instancia (objeto) de la clase. En ese caso, cuando un hijo ejecute un método `static synchronized` de la clase estará adquiriendo el cerrojo intrínseco asociado al objeto `Class` correspondiente a la clase. Por tanto, el acceso a los campos `static synchronized` es controlado por un cerrojo intrínseco distinto al cerrojo intrínseco asociado a cada instancia de la clase.

Como consecuencia, **dos hilos no podrán estar ejecutando a la vez el mismo método `static synchronized` o dos métodos distintos `static synchronized` de la misma clase, pero sí es posible que un hilo esté ejecutando un método `static synchronized` de una clase y otro hilo esté ejecutando un método `synchronized` de una instancia de esa misma clase**.

Debemos tener en cuenta que el uso de métodos sincronizados penaliza en cierta manera el rendimiento de la aplicación, ya que si tenemos varios hilos llamando a un método sincronizado, sólo uno de ellos podrá estar ejecutándolo en un momento dado y los demás tendrán que esperar, aumentando el tiempo real de ejecución de la aplicación. Así que la palabra reservada `synchronized` debe ser usada solamente con métodos que sepamos que van a ser llamados por varios hilos y que además modifiquen datos compartidos por varios hilos en un entorno concurrente.

Debemos tener en cuenta que **si dentro de un método `synchronized` se llama al método `Thread.sleep(milliseconds)`, el hilo sigue siendo poseedor del cerrojo intrínseco durante el tiempo que está durmiendo**.

En Java, la capacidad de tener asociado un cerrojo intrínseco y por tanto tener métodos `synchronized` está incorporada en la clase `Object`, por lo que es heredada por todas las clases, lo que implica que cualquier objeto Java tiene asociado un objeto monitor y contener métodos `synchronized`.

Sincronización reentrante

Si un hilo ejecutando un método `synchronized` de un objeto llama internamente a otro método `synchronized` del mismo objeto, no tiene que adquirir de nuevo el cerrojo, porque ya lo tiene

Una de las características de la sincronización mediante la palabra reservada `synchronized` es que un hilo puede adquirir más de una vez un cerrojo intrínseco que ya posee. Esta casuística se produce en situaciones en las que un código protegido mediante `synchronized` invoca directamente o indirectamente a otro método (o a él mismo recursivamente) que también contiene código `synchronized` protegido por el mismo cerrojo intrínseco. Se dice por tanto que se trata de una **sincronización reentrante** (_reentrant synchronization_), con objeto de que un hilo no se bloquee a sí mismo.

Si queremos saber si el hilo en el que nos encontramos tiene adquirido en un momento dado el cerrojo intrínseco asociado a un determinado objeto, podemos llamar al método estático `Thread.holdsLock(object)`.

Debemos tener en cuenta que **el cerrojo intrínseco no proporciona ninguna garantía respecto al orden en el que los hilos que estén esperando adquirir el cerrojo finalmente lo adquieren**. Esto implica que, teóricamente, existe riesgo de que algún hilo sufra de inanición, si el cerrojo intrínseco es adquirido constantemente por otros hilos, lo que no permite a nuestro hilo adquirirlo nunca. La solución a este problema consiste en usar la clase `ReentrantLock` y su modo justo (_fair mode_), como estudiaremos dentro de poco.

> [!warning] Aviso
> En Java, **cualquier objeto** puede actuar como un monitor de sincronización, porque **todo objeto** tiene asociado un **cerrojo intrínseco** (a menudo denominado "monitor"). Sin embargo, **se desaconseja** sincronizar sobre objetos como `String` y los **envoltorios de primitivos** (`Integer`, `Boolean`, `Long`, etc.).

La principal razón para evitar estos objetos como monitores es que son objetos compartidos o agrupados (_pooled_) y su uso para la sincronización puede llevar a comportamiento inesperado, interbloqueos (_deadlocks_) y una reducción en el paralelismo, al pensar que son objetos diferentes cuando en realidad se trata del mismo objeto cacheado.

Por ejemplo, si dos partes de nuestro código, que no tienen relación entre sí, usan el mismo literal de cadena para sincronizar, ambos bloques de código están sincronizando sobre exactamente el mismo objeto `String`. Como resultado, si un hilo bloquea en la Clase A, bloquea también el código sincronizado en la Clase B. Esto crea un bloqueo global o contención de bloqueo no intencional que puede causar interbloqueos o problemas de rendimiento.

> [!tip] Para saber más
> Para saber más visite [https://docs.oracle.com/javase/tutorial/essential/concurrency/locksync.html](https://docs.oracle.com/javase/tutorial/essential/concurrency/locksync.html)

### Proyecto SynchronizedMethod

En este proyecto vamos a realizar un programa que simule una cuenta bancaria en la que un hilo que realiza una serie de abonos a la cuenta y otro hilo realiza una serie de cargos. Debemos recordar que el orden de ejecución de hilos no está garantizado por la JVM, por lo que podrían intercalarse las operaciones de manera que el saldo no reflejara el valor correcto. Usaremos métodos `synchronized` para asegurar que el saldo final es el correcto incluso aunque se pretendieran realizar ambas operaciones simultáneamente.

**Proyecto SynchronizedMethod** · [▶ Replit](https://repl.it/@PedroJoya/PR009-SynchronizedMethod)

[Main](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/242057/mod_resource/content/10/tema4-3/#__tabbed_1_1)[Account](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/242057/mod_resource/content/10/tema4-3/#__tabbed_1_2)[AccountConsumer](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/242057/mod_resource/content/10/tema4-3/#__tabbed_1_3)[AccountSaver](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/242057/mod_resource/content/10/tema4-3/#__tabbed_1_4)

```java
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
public class Main {
    public static void main(String[] args) throws InterruptedException {
        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("HH:mm:ss");
        Account account = new Account(0);
        // Show initial balance.
        System.out.printf("%s -> Initial balance: %.2f€\n",
        LocalTime.now().format(dateTimeFormatter), account.getBalance());
        // Start both saver and consumer threads. Both threads share the same account.
        Thread saverThread = new Thread(new AccountSaver(account));
        saverThread.start();
        Thread consumerThread = new Thread(new AccountConsumer(account));
        consumerThread.start();
        // Wait for both threads to finish.
        saverThread.join();
        consumerThread.join();
        // Show
        final balance.
        System.out.printf("\n%s -> Final balance: %.2f€\n",
        LocalTime.now().format(dateTimeFormatter), account.getBalance());
    }
}
```

Si ejecutamos el programa veremos que el saldo final es el esperado, es decir `50000`, pero si no usamos la palabra reservada `synchronized` en los métodos de la clase `Account` el resultado será erroneo y diferente en cada ejecución.

Salida por consola sincronizada

Hay que tener cuidado con la salida por pantalla desde distintos hilos. Todos los threads están usando `System.out` a la vez y el orden en el que se muestran los resultados por pantalla no siempre es el mismo orden en el que se han producido.

Si no controlamos la forma de mostrar la salida podemos encontrarnos con problemas que están bien resueltos pero que la salida nos dice lo contrario. Por este motivo, es importante que las salidas por pantalla de los hilos se coloquen dentro de los bloques sincronizados. De esta manera la salida por pantalla se realizará en el orden en el que se ejecutan los métodos sincronizados, sin que haya posibilidad de solapamiento, dado que se ejecutan en exclusión mutua respecto al objeto monitor.

### Sentencias synchronized

Con objeto de minimizar en la medida de lo posible la penalización en tiempo de ejecución que pueden producir los métodos sincronizados, podemos emplear la técnica consistente en proteger el acceso al bloque de código conflictivo del método en vez de al método completo.

Para ello usaremos la palabra reservada `synchronized` para crear un bloque con acceso protegido que contenga exclusivamente las líneas de código del método que accedan a datos compartidos, dejando el resto de operaciones fuera del bloque, lo que mejora el rendimiento de la aplicación. El objetivo es hacer la sección crítica lo más pequeña posible.

Cuando se usa la palabra reservada `synchronized` de esta manera la sintaxis que emplea es distinta a cuando se usa en la definición de un método. De hecho, le tendremos que pasar como parámetro a `synchronized` la referencia a un objeto, cuyo cerrojo intrínseco será usado para proteger el código contenido en el bloque.

**Definición de un bloque synchronized**

```java
public class Account {
    // ...
    public void deposit(float amount) {
        // ...
        synchronized (intrinsicLockSupplierObject) {
            // Critic section with mutual exclusion.
            // ...
        }
        // ...
    }
}
```

> [!warning] Aviso
> La variable correspondiente al objeto cuyo cerrojo intrínseco vaya a ser usado en un bloque `synchronized` debe ser `final` y `private`, porque si se le asigna otro objeto, quedarían sin efectos todos los bloqueos realizados a través del objeto original. Además, debe ser `private` para garantizar el encapsulamiento del bloqueo y evitar interferencias externas.

Antes de ejecutar la primera línea de código del bloque `synchronized` el hilo que lo ejecuta deberá adquirir el cerrojo intrínseco asociado al objeto proporcionado. Cuando se termine de ejecutar la última línea de código del bloque se liberará el cerrojo intrínseco. Como consecuencia, la JVM garantiza que en un momento dado un único hilo podrá tener acceso a cualquiera de los bloques de código protegidos por el cerrojo intrínseco de dicho objeto.

Normalmente usaremos como cerrojo intrínseco el asociado al propio objeto en el que está ejecutando el método, para lo que emplearemos la palabra clave `this`, aunque en realidad podríamos haber especificado cualquier otro objeto, incluso uno creado expresamente para ello, como veremos más adelante.

**Definición de un bloque synchronized que usa this como mutex**

```java
public class Account {
    // ...
    public void deposit(float amount) {
        // ...
        synchronized (this) {
            // Critic section with mutual exclusion.
            // ...
        }
        // ...
    }
}
```

### Proyecto SynchronizedStatement

Consiste en el mismo proyecto del enunciado anterior, pero sincronizando solamente el bloque correspondiente a la sección crítica en vez de el método completo.

**Proyecto SynchronizedStatement** · [▶ Replit](https://repl.it/@PedroJoya/PR010-SynchronizedSentence)

[Main](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/242057/mod_resource/content/10/tema4-3/#__tabbed_2_1)[Account](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/242057/mod_resource/content/10/tema4-3/#__tabbed_2_2)[AccountConsumer](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/242057/mod_resource/content/10/tema4-3/#__tabbed_2_3)[AccountSaver](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/242057/mod_resource/content/10/tema4-3/#__tabbed_2_4)

```java
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
public class Main {
    public static void main(String[] args) throws InterruptedException {
        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("HH:mm:ss");
        Account account = new Account(0);
        // Show initial balance.
        System.out.printf("%s -> Initial balance: %.2f€\n",
        LocalTime.now().format(dateTimeFormatter), account.getBalance());
        // Start both saver and consumer threads. Both threads share the same account.
        Thread saverThread = new Thread(new AccountSaver(account));
        saverThread.start();
        Thread consumerThread = new Thread(new AccountConsumer(account));
        consumerThread.start();
        // Wait for both threads to finish.
        saverThread.join();
        consumerThread.join();
        // Show
        final balance.
        System.out.printf("\n%s -> Final balance: %.2f€\n",
        LocalTime.now().format(dateTimeFormatter), account.getBalance());
    }
}
```

Si ejecutamos el programa veremos que el saldo final es el esperado, es decir `50000`, pero si no usamos la palabra reservada `synchronized` en los métodos de la clase `Account` el resultado será erroneo y diferente en cada ejecución.

## 4.4 Sincronización independiente (lock striping)

### Sincronización independiente (lock striping)

Cuando usamos la palabra reservada `synchronized` para proteger un bloque de código, el objeto que se usa como cerrojo es clave para el nivel de concurrencia que se permite. Aunque normalmente usemos como parámetro el propio objeto que está ejecutando el método (`this`), **hay ocasiones en las que es conveniente usar como parámetro un objeto independiente creado específicamente para este propósito**.

De esta manera conseguiremos restringir lo máximo posible el coste de ejecución asociado a la sincronización, haciendo que un cerrojo intrínseco proteja un único campo, lo que se conoce como _fine-grained synchronization_ (sincronización de grano fino) o **_lock striping_** (cinta de cerrojos). El objetivo principal del _lock striping_ es aumentar la concurrencia y reducir la contención, permitiendo que múltiples hilos accedan a diferentes partes de un objeto o recurso compartido simultáneamente sin interferir entre sí.

El _lock striping_ es una técnica valiosa cuando se tienen múltiples partes independientes de un objeto o recurso compartido que pueden ser accedidas concurrentemente sin riesgo de race conditions entre ellas. Es especialmente útil cuando la contención en un único cerrojo se convierte en un cuello de botella para el rendimiento. Sin embargo, no es apropiado si las diferentes partes del objeto o recurso compartido están inherentemente relacionadas y las operaciones sobre ellas deben ser atómicas en su conjunto. En esos casos, un único cerrojo que proteja todas las partes relacionadas es más adecuado para garantizar la consistencia.

Por ejemplo, supongamos que tenemos en una misma clase dos atributos cuyo acceso debe ser protegido, pero el hecho de que un hilo esté accediendo a uno de los atributos no implica problema alguno sobre que otro hilo esté accediendo al otro atributo. En este caso no deberíamos usar el mismo objeto (por ejemplo `this`) para proteger ambos atributos, sino que cada atributo debería ser protegido por un objeto distinto, que crearemos expresamente para dicho cometido. Esto permitirá que un hilo pueda acceder al primer atributo mientras que otro hilo acceda al segundo, ya que están protegidos por objetos distintos. Esta técnica puede mejorar significativamente el rendimiento en aplicaciones con alta concurrencia, ya que reduce la serialización innecesaria de hilos.

Así, el _lock striping_ presenta una serie de ventajas:

- **Mayor concurrencia**: Permite que múltiples hilos accedan a diferentes partes de un recurso compartido simultáneamente.
- **Reducción de la contención**: Disminuye la probabilidad de que los hilos esperen para adquirir un cerrojo.
- **Mejora del rendimiento**: Puede aumentar el rendimiento general de la aplicación, especialmente en escenarios con alta carga de trabajo y muchos hilos.

Aunque también tiene una serie de inconvenientes:

- **Mayor complejidad**: Requiere una gestión más cuidadosa de múltiples cerrojos y puede aumentar la complejidad del código.
- **Riesgo de errores**: Si no se implementa correctamente, puede introducir errores sutiles de concurrencia si se sincronizan incorrectamente las partes independientes.
- **Sobrecarga**: La creación y gestión de múltiples objetos cerrojo puede añadir una ligera sobrecarga, aunque generalmente es mucho menor que la ganancia en concurrencia."

### Proyecto MovieTheater

En este proyecto desarrollaremos una aplicación que simula el funcionamiento de un cine con dos taquillas y la cola de venta de entradas de cada una de ellas para las salas del cine. El número de butacas de cada sala debe ser sincronizada de manera independiente, para que mientras se esté realizando la venta de entradas a una sala en una taquilla, en la otra taquilla se puedan vender entradas para otra sala.

**Proyecto MovieTheater** · [▶ Replit](https://repl.it/@PedroJoya/PR011-MovieTheatre)

[Main](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/242057/mod_resource/content/10/tema4-4/#__tabbed_1_1)[Cinema](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/242057/mod_resource/content/10/tema4-4/#__tabbed_1_2)[BoxOffice1Queue](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/242057/mod_resource/content/10/tema4-4/#__tabbed_1_3)[BoxOffice2Queue](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/242057/mod_resource/content/10/tema4-4/#__tabbed_1_4)

```java
public class Main {
    private static final int BOX_OFFICES = 2;
    private static final int MOVIE_THEATER_CAPACITY = 20;
    public static void main(String[] args) {
        int movieTheaters[] = { MOVIE_THEATER_CAPACITY, MOVIE_THEATER_CAPACITY };
        Cinema cinema = new Cinema(movieTheaters, BOX_OFFICES);
        Thread boxOffice1Thread = new Thread(new BoxOffice1Queue(cinema, 1),
        "Box office 1");
        Thread boxOffice2Thread = new Thread(new BoxOffice2Queue(cinema, 2),
        "Box office 2");
        boxOffice1Thread.start();
        boxOffice2Thread.start();
        try {
            boxOffice1Thread.join();
            boxOffice2Thread.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        for (int i = 0; i < movieTheaters.length; i++) {
            System.out.printf("Movie theater %d: %d seats available\n", i + 1,
            cinema.getAvailableSeats(i));
        }
    }
}
```

Si ejecutamos el programa veremos que a la vez se pueden estar comprando entradas para distintas salas del cine.

## 4.5 Espera activa (spin waiting)

### Espera activa

En programación, se denomina **espera activa** (o espera ocupada) a una técnica en la que un hilo o proceso consume ciclos de CPU de forma reiterada para verificar si se cumple una condición, esperando que ésta se satisfaga en el futuro debido a la acción de otro hilo o evento externo.

La espera activa es generalmente desaconsejable debido a su ineficiencia en el uso de recursos de CPU. Mientras un hilo está en espera activa, está consumiendo ciclos de procesador de forma continua, sin realizar ningún trabajo productivo. Esto puede reducir el rendimiento general del sistema, especialmente en sistemas con muchos hilos o procesos, ya que se desperdician recursos que podrían ser utilizados por otros hilos para realizar tareas útiles. Además, la espera activa puede aumentar el consumo de energía y generar calor innecesariamente.

> [!info] Info
> Con el método `Thread.onSpinWait()` de Java 9 indicamos al sistema que estamos en espera activa, pero de una forma más cooperativa y eficiente que la espera activa tradicional.

El método estático `Thread.onSpinWait()`, añadido en Java 9, permite indicar al entorno de ejecución que el hilo momentáneamente no es capaz de progresar, hasta que ocurra alguna condición que se está comprobando en espera activa. Como consecuencia, el entorno de ejecución puede llevar a cabo determinadas acciones para mejorar el rendimiento del sistema, como asignar más recursos a otros hilos. De esta manera se consigue retrasar la ejecución de la siguiente instrucción del hilo en espera activa durante un determinado número de ciclos de procesador, indicando al procesador que el hilo está en una espera corta y muy ajustada (_spin-wait_), con la esperanza de que la ejecución de otros hilos hagan que la condición que lo bloquea deje de producirse y el hilo pueda avanzar, minimizando el consumo de energía. El número de ciclos de retraso puede variar de una familia de procesadores a otra.

En este caso el uso de `Thread.onSpinWait()` es más efectivo que el de `Thread.sleep(milliseconds)`, en el que se obliga al hilo a abandonar el procesador durante el tiempo indicado, obligando a un cambio de contexto adicional, que conlleva un coste adicional de tiempo. En resumen, `Thread.onSpinWait()` indica una espera activa pero cooperativa, mientras que `Thread.sleep()` indica una espera pasiva en la que el hilo se bloquea y libera el procesador.

A pesar de sus inconvenientes, la espera activa (especialmente con `Thread.onSpinWait()`) puede ser aceptable en situaciones muy específicas y limitadas, donde la espera es extremadamente corta (del orden de microsegundos o nanosegundos) y la latencia es crítica. En estos casos, el pequeño coste de CPU de la espera activa podría ser menor que la sobrecarga de un cambio de contexto asociado a otros mecanismos de sincronización más pasivos. Sin embargo, en la mayoría de los casos, es preferible utilizar mecanismos de sincronización basados en bloqueo o notificación (como _locks_, semáforos o variables de condición) en lugar de la espera activa.

### Proyecto BusyWaiting

En este proyecto crearemos una aplicación para simular el inicio de una carrera de fórmula 1. Así, el hilo principal creará un hilo director de carrera y 10 hilos cada uno de los cuales represente un piloto que participa en la carrera. Además el hilo principal creará un objeto compartido que representa el sistema de luces en forma de semáforos que se usa para dar inicio a la carrera, que inicialmente tiene el color rojo. Los pilotos calientan motores en espera de que el sistema de luces esté en verde. Transcurridos tres segundos, el director de carrera pone el sistema de luces en amarillo y transcurridos otros tres segundos lo pone en verde. Los pilotos, que se encuentran en una espera activa hasta que el sistema de luces se ponga en verde, en cuento detectan que dicho evento se ha producido, inician la carrera.

**Proyecto BusyWaiting** · [▶ Replit](https://repl.it/@PedroJoya/PR029-BusyWaiting)

[Main](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/242057/mod_resource/content/10/tema4-5/#__tabbed_1_1)[LightSystem](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/242057/mod_resource/content/10/tema4-5/#__tabbed_1_2)[RaceDirector](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/242057/mod_resource/content/10/tema4-5/#__tabbed_1_3)[Pilot](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/242057/mod_resource/content/10/tema4-5/#__tabbed_1_4)

```java
class Main {
    private static final int NUMBER_OF_PILOTS = 10;
    public static void main(String[] args) {
        LightSystem lightSystem = new LightSystem();
        Thread raceDirectorThread = new Thread(new RaceDirector(lightSystem),
        "Race director");
        Thread[] pilots = new Thread[NUMBER_OF_PILOTS];
        for (int i = 0; i < NUMBER_OF_PILOTS; i++) {
            pilots[i] = new Thread(new Pilot(i, lightSystem), "Pilot " + i);
        }
        raceDirectorThread.start();
        for (int i = 0; i < NUMBER_OF_PILOTS; i++) {
            pilots[i].start();
        }
    }
}
```

Si ejecutamos la aplicación veremos que todos los pilotos están en una espera activa esperando que el semáforo se ponga en verde.

## 4.6 Condiciones y wait/notify
### Condiciones en un bloque sincronizado

Como sabemos, el concepto de **monitor** es una construcción de sincronización de alto nivel que consta de dos componentes principales:

- **Cerrojo implícito** (mutex): Un mecanismo de exclusión mutua que asegura que solo un hilo a la vez puede ejecutar el código protegido. En Java, se obtiene al ingresar a un método o bloque `synchronized`.

- **Variable de condición implícita:** Un mecanismo para que los hilos, una vez dentro del monitor, puedan liberar temporalmente el cerrojo y esperar a que se cumpla una condición específica.

En este apartado vamos a estudiar el segundo de estos componentes, la variable de condición implícita implementada en los cerrojos intrínsecos de Java.

Cuando usamos varios bloques `synchronized` sobre el mismo cerrojo intrínseco, es fundamental considerar situaciones en las que un hilo debe detener temporalmente su progreso dentro de la sección crítica. **Si existe alguna condición por la que el hilo no pueda continuar la ejecución de la sección crítica, el hilo debería suspender su ejecución y liberar el cerrojo, en espera de que deje de cumplirse la condición que no le permite continuar**. El hilo pasará al estado de _waiting_ (esperando).

De esta manera, otro hilo podrá ejecutar el mismo u otro bloque sincronizado sobre protegido por dicho cerrojo. Esto es de vital importancia cuando el hecho de que la condición que bloquea al hilo deje de cumplirse depende de que otro hilo acceda a otra sección crítica protegida por el mismo cerrojo, ya que si el primer hilo no liberara dicho cerrojo, el segundo nunca podría entrar en dicha sección crítica y por tanto la condición que bloquea al primer hilo nunca dejaría de cumplirse.

Por otra parte, el hecho de que el hilo se suspenda esperando que la condición que lo bloquea deje de cumplirse implica que habrá que notificarle en el futuro cuando debería volver a estar listo para comprobar de nuevo la condición.

Así, **cuando otro hilo realice alguna acción que suponga que la condición que bloquea al primer hilo pueda dejar de cumplirse deberá notificarlo al sistema** para que el primer hilo trate de volver a adquirir el cerrojo y retome la sección crítica, volviendo a comprobar la condición, de manera que si deja de cumplirse, continúe con la ejecución de la sección crítica.

Esta condición de bloqueo recibe habitualmente el nombre de **centinela** (_guard_ en inglés) o condición de paso. El centinela controla si un hilo puede o no avanzar en la sección crítica.

El ejemplo típico de lo que acabamos de explicar es el llamado problema del productor-consumidor, que se describe a continuación. Tenemos un _buffer_ de datos en el que uno o más productores almacenan datos y del que uno o más consumidores extraen datos. Como el _buffer_ es una estructura de datos compartida por ellos, deberemos controlar su acceso usando el mecanismo de sincronización descrito en el apartado anterior. Sin embargo, tenemos más limitaciones, como el hecho de que un proveedor no puede almacenar más datos en el buffer si éste está lleno o que un consumidor no puede extraer datos del _buffer_ si está vacío.

### Operación de espera

Método wait()

Al llamar a `wait()` desde un bloque o método sincronizado, el hilo se suspende y automáticamente libera el cerrojo intrínseco que lo protege.

Para este tipo de situaciones, Java proporciona una serie de métodos específicos en la clase `Object`. Una vez obtenido mediante `synchronized` el cerrojo intrínseco asociado a un determinado objeto, un hilo puede llamar al método `wait()` sobre dicho objeto. Al llamar a `wait()`, el hilo se suspende, pasando al estado de _waiting_ (esperando) y se libera el cerrojo que protege el bloque sincronizado, lo que permite que otros hilos ejecuten otros bloques de código sincronizados protegidos por el mismo cerrojo.

El método `wait(timeoutMillis)` se encuentra sobrecargado para que podamos especificar un tiempo máximo que un hilo puede estar suspendido (estado _time-waiting_) esperando a que deje de cumplirse la condición de bloqueo, transcurrido el cual el hilo será reactivado automáticamente. Si se pasa un valor negativo para el parámetro `timeoutMilllis` se lanza la excepción `IllegalArgumentException`. Sin embargo, bajo nuestro punto de vista, el método `wait(timoutMillis)` tiene el inconveniente de que no nos informa de si se ha dejado de esperar porque nos han notificado o porque se ha consumido el tiempo máximo especificado.

Como la mayoría de métodos bloqueantes, los método `wait()` y `wait(timeoutMillis)` lanzan la excepción `InterruptedException` si el hilo correspondiente es interrumpido mientras está suspendido en espera de que deje de cumplirse la condición de bloqueo, o si ya había sido marcado como interrumpido antes de llamar a `wait()` o `wait(timeoutMillis)`, reactivando inmediatamente el hilo en ambos casos.

Si se llama a `wait()` o `wait(timeoutMillis)` desde hace fuera de un bloque o método `synchronized`, se lanzará la excepción `IllegalMonitorStateException`, ya que el empleo de estos métodos está asociado al cerrojo intrínseco del objeto sobre el que se ejecutan.

**Diagrama de estados de un proceso**

![](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/242057/mod_resource/content/10/files/wait_notify_monitor.png)

Wait y notifyAll

### Operación de notificación

Métodos notify() y notifyAll()

Al llamar a `notify()` desde un bloque o método sincronizado, notificamos a un hilo que estuviera esperando en dicho objeto monitor que es posible que pueda avanzar en su ejecución. Sin embargo, no se especifica qué hilo será despertado. El hilo reanudado pasará del estado _waiting_ (esperando) al estado _blocked_ (bloqueado). Con `notifyAll()` notificamos a todos los que estuvieran esperando en dicho cerrojo, y todos ellos pasarán al estado _blocked_ (bloqueado).

Para reactivar un hilo que ha sido bloqueado mediante `wait()` o `wait(timeoutMillis)`, otro hilo debe llamar al método `notify()` o `notifyAll()`, también desde dentro de un bloque de código protegido por el mismo cerrojo intrínseco, para notificar que se ha producido algún "evento" que hace que sea posible que alguna condición de bloqueo (_guard_) deje de cumplirse, y por tanto los hilos que estaban bloqueados en dicha condición pueden tratar de continuar.

Como consecuencia de la llamada a `notifyAll()` todos los hilos que hubieran sido suspendido mediante `wait()` o `wait(timeMillis)` en dicho cerrojo intrínseco por cualquier condición de bloqueo, y que estaban en estado _waiting_, serán reactivados, pasando al estado _blocked_ (bloqueados).

El patrón general para usar `wait()` y `notifyAll()` para implementar condiciones de sincronización implica los siguientes pasos:

1. Identificar la condición de bloqueo (_guard_): Determinar la condición que debe cumplirse para que un hilo deba suspender su ejecución (ej. buffer lleno, buffer vacío, recurso no disponible).
2. Proteger el acceso a la variable de condición con un cerrojo intrínseco: Asegurar que la comprobación y modificación de la variable de condición se realiza de forma atómica usando `synchronized`.
3. Comprobar la condición en un bucle `while`: Dentro del bloque `synchronized`, utilizar un bucle `while` para comprobar la condición de bloqueo.
4. Llamar a `wait()` si la condición se cumple: Si la condición de bloqueo es verdadera, llamar a `wait()` para suspender el hilo y liberar el cerrojo.
5. Llamar a `notifyAll()` cuando la condición pueda haber cambiado: Desde otro hilo, dentro de un bloque `synchronized` que modifique la variable de condición, llamar a `notifyAll()` para despertar a todos los hilos en espera.
6. Volver a comprobar la condición después de ser notificado: Al despertar de `wait()`, el hilo debe volver a entrar en el bucle while y comprobar de nuevo la condición, ya que puede que la condición se haya vuelto a cumplir antes de que el hilo adquiera el cerrojo.

Si se llama a `notify()` o `notifyAll()` desde hace fuera de un bloque o método `synchronized`, se lanzará la excepción `IllegalMonitorStateException`, ya que el empleo de estos métodos está asociado al cerrojo intrínseco del objeto sobre el que se ejecutan.

Un aspecto importante es que **cuando se hace `notifyAll()` no hay garantía de que el "evento" concreto que se está notificando sea por el que están interesados los hilos bloqueados en dicho cerrojo**. De hecho, existe otro método, llamado `notify()` que reactiva un sólo hilo, pero no se recomienda su uso cuando haya distintas condiciones de espera, porque el hilo reactivado podría no estar interesado en dicho "evento" y otros hilos que sí estarían interesados no serían reactivados.

Además, **el método `notify()` no proporciona ninguna garantía sobre qué hilo será reactivado** si varios hilos están esperando en el mismo objeto monitor, lo que puede llevar a que un determinado hilo sufra inanición, es decir que nunca sea reactivado cuando se llama `notify()` porque siempre es reactivado algún otro hilo que estuviera esperando. Para solucionar este problema, como estudiaremos más adelante, deberemos usar un objeto `ReentrantLock` con el modo _fair_ activado y definir un objeto `Condition` por el que esperar, asociado a dicho cerrojo.

Si existe una única condición de espera en dicho objeto monitor y el evento sólo va a permitir a un único hilo continuar, podría ser más adecuado llamar a `notify()` en vez de llamar a `notifyAll()`, ya que estaríamos reactivando a varios hilos innecesariamente, a lo que se conoce como el **_thundering herd problem_** (problema de la "manada atronadora").

Este problema ocurre cuando un gran número de procesos o hilos en espera de un evento ("la manada") son despertados repentinamente cuando se produce el evento, pero en realidad un sólo hilo es capaz de sacar provecho de ello y avanzar. Todos los hilos lo intentarán, compitiendo por los recursos, consumiendo ciclos de procesamiento, pero sólo uno de ellos lo conseguirá. Ese consumo de recursos cesará cuando los hilos descubran que no pueden avanzar y vuelvan a esperar, es decir, "cuando la manada vuelve a calmarse".

A pesar del _thundering herd problem_, en la mayoría de las situaciones es más seguro y recomendable utilizar `notifyAll()` en lugar de `notify()`, especialmente cuando existen múltiples condiciones de espera o no se tiene un control preciso sobre qué hilo debe ser reactivado. La ligera sobrecarga del _thundering herd_ suele ser preferible a los errores sutiles y difíciles de depurar que pueden surgir al usar `notify()` incorrectamente.

### Política de notificación

Java implementa la política de notificación **Signal and Continue (SC)**, también conocida como la política de **Mesa**, que se caracteriza por lo siguiente:

1. El hilo **A** está en el monitor y realiza `notify()`.
2. El hilo **B** es despertado, pero **no obtiene el cerrojo** de inmediato. Es movido a la cola de entrada del monitor para esperar.
3. El hilo **A** (el señalizador) **continúa su ejecución** y mantiene el cerrojo hasta que sale del bloque `synchronized`.

Esta política implica que para **cuando un hilo reactivado consiga adquirir el cerrojo para continuar con la ejecución de su sección crítica la condición de bloqueo que lo bloqueaba vuelva a cumplirse, a pesar de que en algún momento dejó de cumplirse y otro hilo lo notificó**. Existen distintos motivos por los que esto puede ocurrir:

- **Notificación masiva**: Si se hizo `notifyAll()` en vez de `notify()` varios hilos habrán sido reactivados y habrán competido por adquirir el cerrojo, por lo que es problable que alguno de ellos lo haya adquirido antes que yo y haya hecho que la condición de bloqueo vuelva a darse.
- **Interferencia de otros hilos** (el "ladrón"): El hilo notificador libera el bloqueo, pero no lo pasa directamente al hilo despertado. El bloqueo se vuelve disponible y cualquier otro hilo en contención puede adquirirlo. Si ese hilo "ladrón" ejecuta un código que revierte o consume el recurso por el que el primer hilo estaba esperando, este último despertará, pero la condición ya no será válida.
- **Despertares espurios** (_spurious wakeups_): El diseño de Java/JVM permite que, en raras ocasiones, un hilo sea despertado de `wait()` sin que haya habido una llamada a `notify()` o `notifyAll()`. Esto es una especificación de bajo nivel, y aunque es poco frecuente, el código debe ser robusto para manejarlo.

> [!warning] Aviso
> Si comprobamos la condición de bloque una sola vez, puede que avancemos sin que debiéramos

Para mitigar este problema inherente a la política SC, el estándar de concurrencia en Java **obliga** al hilo despertado a **volver a chequear su condición** en un bucle `while`, en vez de usar un simple `if`. El bucle `while` garantiza que el hilo volverá a entrar en `wait()` si la condición aún no se cumple.

Veamos un ejemplo de uso correcto de `wait()`:

**Uso de wait()**

```java
synchronized(this) {
    while(condicion_bloqueo) {
        wait();
    }
    // ... }
```

Política de notificación **Signal and Wait (SW)**

Otra posible política de notificación, conocida como **Signal and Wait (SW)**, o estilo Hoare, **NO implementada por Java**, consisete en el que hilo notificador al notificar queda bloqueado en una cola "urgente", entregando inmediatamente el cerrojo al hilo reactivado. En este caso la condición está garantizada para el hilo reactivado, que puede usar un simple `if`.

**Recuerda:** Los lenguajes modernos (Java, C#, C++) adoptaron la política **SC** porque es más fácil de implementar en el _kernel_ del sistema operativo, a costa de exigir más disciplina al programador (obligando a usar `while`).

### Proyecto WaitNotify

En este proyecto crearemos una aplicación que ejecuta dos hilos, un hilo productor dedicado a producir donuts y almacenarlos en una bandeja de la pastelería y otro hilo consumidor dedicado a extraer elementos de la bandeja de la pastelería y consumirlos.

El problema radica en que ambos pueden acceder simultáneamente a la misma estructura de datos para agregar o extraer un donut, lo que implica que deberemos proveer mecanismos de sincronización sobre dichos accesos.

Por otra parte, un productor no puede agregar un donut a la estructura de datos si la bandeja ya esta llena y un consumidor no puede extraer un elemento de la bandeja si ésta está vacía. Estas condiciones de bloqueo se ejecutan dentro del bloque sincronizado, por lo que deberemos usar el método `wait()` para suspender los hilos mientras no puedan continuar y usar el método `notifyAll()` para reactivarlos cuando deba volver a evaluarse la condición centinela.

**Proyecto WaitNotify** · [▶ Replit](https://repl.it/@PedroJoya/PR012-WaitNotify)

[Main](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/242057/mod_resource/content/10/tema4-6/#__tabbed_1_1)[Bakery](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/242057/mod_resource/content/10/tema4-6/#__tabbed_1_2)[DoughnutConsumer](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/242057/mod_resource/content/10/tema4-6/#__tabbed_1_3)[DoughnutProducer](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/242057/mod_resource/content/10/tema4-6/#__tabbed_1_4)

```java
public class Main {
    public static void main(String[] args) {
        Bakery bakery = new Bakery();
        Thread doughnutProducerThread = new Thread(new DoughnutProducer(bakery), "Doughnut producer");
        Thread doughnutConsumerThread = new Thread(new DoughnutConsumer(bakery), "Doughnut consumer");
        doughnutProducerThread.start();
        doughnutConsumerThread.start();
    }
}
```

Si ejecutamos el programa veremos que el productor queda suspendido esperando que la bandeja no esté llena y el consumidor queda suspendido esperando que la bandeja no esté vacía. Modifica el código para que el productor produzca muy rápido y ejecuta a ver qué pasa. Después modifica el consumidor para que consuma muy rápido y ejecutar a ver qué pasa.

## 4.7 La interfaz Lock
### La interfaz Lock

En apartados anteriores hemos estudiado los cerrojos intrínsecos (synchronized) como mecanismo básico de sincronización en Java. Sin embargo, Java 5 introdujo un nuevo paquete de clases diseñado específicamente para proporcionar herramientas útiles para el desarrollo de aplicaciones concurrentes con múltiples hilos de ejecución, denominado `java.util.concurrent`.

En ese paquete Java proporciona otro mecanismo más potente y flexible que los cerrojos intrínsecos para la sincronización de bloques de código, conocido como sincronización explícita, basado en la interfaz `Lock` y las clases que la implementan, como por ejemplo la clase `ReentrantLock`.

Al igual que en el caso de `synchronized` y los cerrojos íntrínsecos, al usar la interfaz `Lock` no sólo aseguramos la atomicidad sino también la visibilidad, por lo que no será necesario definir con `volatile` las variables protegidas mediante un `Lock`.

Este mecanismo presenta una serie de ventajas respecto al empleo de `synchronized` y los cerrojos intrínsecos, proporcionando funcionalidades adicionales.

En primer lugar, permite que estructuras más complejas implementen una sección crítica, dado que no está limitado por la construcción de un bloque sintáctico `synchronized`.

**Lock**

![](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/242057/mod_resource/content/10/files/lock.png)


Además, a diferencia de `synchronized`, la interfaz `Lock` permite a un hilo adquirir el cerrojo de distintas formas. La primera de ella es adquirirla de forma similar a si usáramos `synchronized`. Para ello usaremos el método `lock()` de la interfaz `Lock`, que trata de adquirir el cerrojo y si no es posible suspende al hilo en espera de poder adquirirlo. En este sentido, `lock()` se comporta de forma similar a la entrada en un bloque synchronized. Si el hilo es interrumpido mientras está bloqueado esperando la adquisición del cerrojo, nada sucede, hasta que no consiga adquirir el hilo no podrá ser consciente de que ha sido interrumpido. Se trata por tanto de una **adquisición bloqueante no interrumpible**.

Sin embargo, a diferencia de en el caso de los cerrojos intrínsecos, cuando un hilo se suspende en espera de poder adquirir un cerrojo `Lock`, el hilo no queda en el estado _blocked_ (bloqueado), sino en el estado _waiting_ (en espera).

Esta diferencia permite a `Lock` proporiconar una nueva forma de adquisición del cerrojo, no disponible mediante `synchronized`, usando el método `lockInterruptibly()` de la interfaz `Lock`, que trata de adquirir el cerrojo y si no es posible suspende al hilo en espera de poder adquirirlo, dejándolo en estado _waiting_ (esperando). Si el hilo es interrumpido mientras está suspendido esperando la adquisición del cerrojo, el hilo es reactivado y se lanza la excepción `InterruptedException`. Si el hilo ya había sido marcado para interrupción antes de llamar a `lockInteruptibly()`, dicho método lanzará directamente la excepción `InterruptedException` sin conceder el cerrojo al hilo. Se trata por tanto de una **adquisición bloqueante interrumpible**.

Una tercera forma de adquisición, tampoco disponible mediante `synchronized`, es intentar adquirir el cerrojo sin tener que bloquearse si no puede hacerlo. Para tal fin, la interfaz `Lock` proporciona el método `tryLock()`, que no bloquea el hilo, sino que retorna un valor booleano para indicar si se ha adquirido el cerrojo o no, permitiendo que el hilo decida qué hacer si no lo ha adquirido. Se trata por tanto de una **adquisición no bloqueante**

**Adquisición no bloqueante con `tryLock()`**

```java
Lock lock = new ReentrantLock(); if (lock.tryLock()) {
    try {
        // Sección crítica si se adquiere el cerrojo
        System.out.println("Cerrojo adquirido con tryLock()");
        // ...
    } finally {
        lock.unlock(); // Liberar el cerrojo siempre
    }
} else {
    // Acción alternativa si no se adquiere el cerrojo
    System.out.println("No se pudo adquirir el cerrojo con tryLock(), realizando acción alternativa");
    // ... }
```

Existe una cuarta alternativa intemedia, tampoco disponible mediante `synchronized`, consistente en usar el método `tryLock(time, timeUnit)` sobrecargado de manera que recibe el tiempo máximo que queremos que sea bloqueado el hilo en espera de poder adquirir el cerrojo, transcurrido el cual retornará `true`. Esta llamada es bloqueante, pero con un límite de tiempo. Si el hilo es interrumpido mientras está bloqueado en espera de adquirir el cerrojo, el hilo será reactivado y se lanzará la excepción `InterruptedException`. De igual forma, si el hilo ya había sido marcado como interrumpido antes de llamar a `tryLock(timeout, timeUnit)`, se lanzará la misma excepción. Se trata por tanto de una **adquisición bloqueante interrumpible con un tiempo máximo de espera**. Si el valor pasado como tiempo es menor o igual a 0, se comportará igual que `tryLock()` y no se bloqueará.

Podemos usar el método `tryLock(timeout, timeUnit)` para evitar el problema conocido como _dead lock_ (abrazo mortal), en el que dos hilos quedan interbloqueados en espera de adquisición de un cerrojo. Por ejemplo, si el hilo 1 adquiere el recurso A y trata de adquirir el recurso B, y el hilo 2 adquiere el recurso B y trata de adquirir el recurso A, ambos estarán interbloqueados para siempre. Sin embargo, si usamos `tryLock(timeout, timeUnit)` a la hora de adquirir los cerrojos correspondientes a los recursos, entonces podemos programar que si transcurrido el tiempo no se ha adquirido liberemos el recurso que ya teníamos, permitiendo al otro hilo avanzar, deshaciendo así el interbloqueo.

**Unlock**

![](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/242057/mod_resource/content/10/files/unlock.png)


A la hora de liberar el cerrojo que hayamos adquirido, deberemos llamar al método `unlock()` de la interfaz `Lock`. Si no lo hiciéramos, los otros hilos que estuvieran esperando a adquirir el cerrojo estarían bloqueados indefinidamente, provocando una situación de punto muerto (_deadlock_). Por este motivo, si usamos bloques `try-catch-finally` dentro de nuestra sección crítica, debemos hacer la llamada a `unlock()` dentro de `finally`. De esta manera tanto si la sección crítica es ejecutada satisfactoriamente como si se produce una excepción, el cerrojo será liberado.

Debemos tener en cuenta que **el cerrojo debe ser liberado desde el mismo hilo que lo adquirió**. Esto parece bastante obvio, pero como estudiaremos más adelante, en otros tipos de sincronizadores, llamados semáforos, la regla anterior no es obligatoria.

El método `unlock()` lanza la excepción `IllegalMonitorStateException` si se llama sin haber adquirido el cerrojo.

Veámoslo en código:

**Uso de un Lock**

```java
lock.lock(); try {
    // Sección crítica
    // ... } finally {
    // De esta manera, el cerrojo será liberado tanto
    lock.unlock();
}
```

Al usar `synchronized` la adquisición y liberación del cerrojo se realizaba de forma estructurada en forma de método o de bloque de sentencias (_fully bracket_). De hecho, cuando se adquieren varios cerrojos intrínsecos, éstos son liberados obligatoriamente en el orden inverso en el que fueron adquiridos. Sin embargo **al usar la interface `Lock`, la adquisición y liberación de cerrojo no es estructurada** (_not fully bracket_), sino que corresponde a simples llamadas a los métodos vistos anteriormente. **Este sistema es más flexible, pero obliga al programador a ser muy cuidadoso** al establecer el orden en el que se llama a dichos métodos.

Otro aspecto muy importante con el que debemos tener cuidado a la hora de usar la interfaz `Lock` es evitar crear interbloqueos (_deadlock_) debido a que dos o más hilos queden bloqueados esperando la liberación de cerrojos que nunca llegarán a ser liberados. Por ejemplo, supongamos que un hilo A adquiere un cerrojo X y otro hilo B adquiere otro cerrojo Y. Si ahora el hilo A trata de adquirir el cerrojo Y y el hilo B simultáneamente trata de adquirir el cerrojo X, ambos hilos estarán interbloqueados indefinidamente, porque están esperando la liberación de cerrojos que nunca serán liberados. En este caso el problema ocurre porque ambos hilos tratan de obtener los cerrojos en el orden inverso uno respecto al otro.

Para minimizar el riesgo de deadlocks al usar la interfaz `Lock`, se recomienda seguir estas buenas prácticas:

- **Establecer un orden de adquisición de cerrojos**: Si un hilo necesita adquirir múltiples cerrojos, intentar siempre adquirirlos en el mismo orden predefinido.
- **Usar `tryLock(time, timeUnit)` con tiempo límite**: Utilizar la adquisición de cerrojo con tiempo límite para evitar esperas indefinidas y poder liberar recursos en caso de no obtener el cerrojo en un tiempo razonable.
- **Liberar los cerrojos en bloques `finally`**: Asegurarse siempre de liberar los cerrojos en bloques `finally` para garantizar que se liberen incluso si se producen excepciones.
- **Evitar la espera indefinida por un cerrojo**: Siempre que sea posible, evitar situaciones en las que un hilo pueda quedar bloqueado indefinidamente esperando un cerrojo. Considerar alternativas como el uso de timeouts o la reestructuración del código para reducir la necesidad de múltiples cerrojos.

Otro aspecto diferenciador respecto a `synchronized` es que, como veremos en un apartado posterior, la interfaz `Lock` es usada por la interfaz `ReadWriteLock` y la clase `ReentrantReadWriteLock`, que permite que existan varios hilos lectores realizando operaciones de lectura sobre la estructura de datos protegida, algo que no es posible con los bloques o los métodos `synchronized`.

Una última diferencia respecto a `synchronized` es que, como estudiaremos en un apartado posterior, **la interfaz `Lock` permite definir más de una condición de bloqueo** por la que los hilos pueden tener que ser bloqueados dentro de la sección crítica una vez adquirido el cerrojo. Gracias a ello, cuando se produce un evento que puede hacer que deja de cumplirse una determinada condición de bloqueo, se puede notificar dicho evento a esa condición en concreto, de manera que sólo sean reactivados los hilos que estuvieran bloqueados esperando en dicha condición de bloqueo, y no en otras. Esto es especialmente interesante porque nos permite "notificar" del evento a un único hilo que estuviera esperando, de manera que sólo se reactive un único hilo. En la práctica, con los bloques `synchronized`, al no disponer de distintas colas de espera no es tan seguro "notificar" del evento a un único hilo, ya que puede que el hilo reactivado no estuviera esperando por dicho evento, con lo que ningún hilo que realmente estuviera esperando dicho evento sería despertado.

Por tanto, la interfaz `Lock` ofrece una serie de ventajas significativas sobre la sincronización intrínseca (`synchronized`):

- **Mayor flexibilidad en la adquisición del cerrojo**: Permite adquisiciones bloqueantes interrumpibles (`lockInterruptibly()`), adquisiciones no bloqueantes (`tryLock()`), y adquisiciones con tiempo límite (`tryLock(time, timeUnit)`), además de la adquisición bloqueante similar a synchronized (`lock()`).
- **Posibilidad de interrumpir la espera por el cerrojo**: Con `lockInterruptibly()` y `tryLock(time, timeUnit)`, un hilo puede ser interrumpido mientras espera adquirir el cerrojo, lo que no es posible con `synchronized`.
- **Intento de adquisición de cerrojo sin bloqueo**: `tryLock()` permite intentar adquirir el cerrojo sin bloquear el hilo si no está disponible, lo que puede ser útil en ciertas situaciones.
- **Adquisición de cerrojo con tiempo límite**: `tryLock(time, timeUnit)` permite limitar el tiempo que un hilo espera para adquirir el cerrojo, lo que ayuda a prevenir deadlocks.
- **Sincronización no estructurada**: Permite una mayor flexibilidad en la gestión de la adquisición y liberación del cerrojo, aunque esto también aumenta la responsabilidad del programador.
- **Soporte para múltiples condiciones de espera**: La interfaz `Lock` permite asociar múltiples condiciones de espera a un mismo cerrojo, lo que facilita la implementación de patrones de sincronización más complejos y eficientes.

### ReentrantLock

La clase `ReentrantLock` es la clase principal de implementa la interfaz `Lock`. Además de la funcionalidad definida por dicha interfaz, la clase `ReentrantLock` proporciona una serie de métodos informativos que permiten hacer un seguimiento del cerrojo:

- `getOwner()`: Retorna el nombre del hilo que ha adquirido el _lock_.
- `getQueuedThreads()`: Retorna la lista de hilos que están esperando a entrar en la sección crítica protegida por el _lock_.
- `hasQueuedThreads()`: Retorna `true` si hay hilos esperando en el _lock_.
- `getQueueLength()`: Retorna el número de hilos esperando en el _lock_.
- `isLocked()`: Retorna `true` si algún hilo ha obtenido el _lock_.
- `isFair()`: Retorna `true` si el _lock_ tiene activado el modo justo.
- `getHoldCount()`: Retorna el número de veces que el hilo actual ha adquirido el _lock_.
- `isHeldByCurrentThread()`: Retorna si el _lock_ ha sido adquirido por el hilo actual.

El cerrojo definido por `ReentrantLock` es también reentrante (de ahí su nombre), al igual que el cerrojo intrínseco usado por `synchronized`, por lo que cuando un hilo obtiene en un método el control de un cerrojo y realiza una llamada a otro método o a ese mismo método de forma recursiva, continúa teniendo el control del cerrojo, y si se trata de adquirir de nuevo no queda bloqueado por él mismo.

**ReentrantLock**

![](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/242057/mod_resource/content/10/files/reentrantlock.png)


El constructor de la clase `ReentrantLock` está sobrecargado para admitir un parámetro booleano denominado `fair` (justo), que permite establecer si queremos que se active en el cerrojo el modo justo (_fair-mode_). Por defecto, los cerrojos tienen desactivados este modo, pero podemos activarlo pasando el valor `true` para dicho parámetro en el constructor.

Al activar el modo justo, cuando varios hilos estén esperando en el cerrojo, y éste deba seleccionar un hilo para darle acceso a la sección crítica, al haber sido liberado por el hilo que poseía, se seleccionará el hilo que lleve más tiempo esperando para obtener el cerrojo (cola FIFO).

Si el modo justo NO está activada (valor por defecto), la cola de adquisición funciona de forma no FIFO. El sistema prioriza el rendimiento (_throughput_) por encima del orden de llegada. Un hilo recién llegado que solicita el cerrojo puede intentar adquirirlo inmediatamente (_barging_) sin unirse a la cola. Si el cerrojo está disponible, el hilo recién llegado puede "ganar la carrera" y obtenerlo antes que los hilos que ya estaban esperando en la fila. La principal desventaja es que los hilos esperando pueden sufrir inanición (starvation), ya que pueden ser constantemente superados por hilos recién llegados. De hecho, los bloqueos `synchronized` (los intrínsecos de Java) funcionan siempre en este modo no justo.

Por tanto, la ventaja principal del modo justo es que impide que se produzca inanición en la adquisición del cerrojo por parte de los hilos.

El modo justo es respetado por los métodos `lock()`, `lockInterruptibly()` y `tryLock(time, timeUnit)`, pero NO por el método `tryLock()`, que puede hacer que el hilo que lo llama "se cuele". Si queremos forzar a que lo respete deberemos llamar a `tryLock(0, timeUnit)`.

Finalmente, debemos tener en cuenta que la aplicación del modo justo a un cerrojo añade un determinado coste en tiempo de ejecución, por lo que sólo debemos establecerlo cuando los requerimientos así lo especifiquen.

### Proyecto ReentrantLock

En este proyecto crearemos un programa que simula el envío de documentos a la cola de impresión de una impresora, teniendo en cuenta que sólo un documento puede estar imprimiéndose en un momento dado. Para la sincronización usaremos un objeto de la clase `ReentrantLock`, que implementa la interfaz `Lock`.

**Proyecto ReentrantLock** · [▶ Replit](https://repl.it/@PedroJoya/PR013-ReentrantLock)

[Main](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/242057/mod_resource/content/10/tema4-7/#__tabbed_1_1)[Printer](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/242057/mod_resource/content/10/tema4-7/#__tabbed_1_2)[PrintJob](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/242057/mod_resource/content/10/tema4-7/#__tabbed_1_3)

```java
public class Main {
    public static void main(String[] args) {
        Printer printer = new Printer();
        Thread[] printJobThreads = new Thread[10];
        for (int i = 0; i < 10; i++) {
            printJobThreads[i] = new Thread(new PrintJob(printer, "Document #" + i), "Print job #" + i);
        }
        for (int i = 0; i < 10; i++) {
            printJobThreads[i].start();
        }
    }
}
```

Si ejecutamos el proyecto veremos que solo un documento puede estar imprimiéndose a la vez.

## 4.8 Condition
### Condition

Un cerrojo (`Lock`) puede extender su funcionalidad de sincronización mediante la asociación de una o más condiciones, también llamadas colas de condición (_condition queues_) o variables de condición (_condition variables_). **Las condiciones, definidas por la interfaz `Condition`, proporcionan un mecanismo para suspender a un hilo que haya obtenido el cerrojo al que está asociado la condición, porque ésta no se cumpla, liberando el cerrojo** para que otro hilo lo pueda adquirir.

Cuando otro hilo que haya adquirido el cerrojo genere un evento por el que sospeche que la condición por la que han sido suspendidos otros hilos pueda cumplirse, podrá notificarlo para que sean reactivados uno o más hilos, de manera que se pongan a la cola de adquisición del cerrojo y, una vez adquirido, volver a evaluar la condición (bucle).

Este mecanismo es similar al que habíamos utilizado con los bloques `synchronized` y los métodos `wait()` y `notify()`. Sin embargo, la principal ventaja de `Condition` es que permite asociar múltiples colas de espera a un mismo cerrojo. Para un cerrojo podremos determinar distintas condiciones de suspensión independientes con distintas colas de espera, a diferencia de los bloques `synchronized` que poseen una única cola de espera de eventos (una única condición).

Para crear una condición de un cerrojo utilizaremos el método factoría `newCondition()`de la interfaz `Lock`, que retornará un objeto `Condition` asociado a dicho cerrojo y que normalmente almacenaremos en una variable cuyo nombre refleje la condición por la que un hilo deberá esperar. Por ejemplo:

**Creación de objetos Condition en un ReentrantLock**

```java
Lock lock = new ReentrantLock(); Condition notFull = lock.newCondition();
Condition notEmpty = lock.newCondition();
```

Si queremos que un hilo sea suspendido en la cola correspondiente a una determinada condición usaremos el método `await()` de dicho objeto `Condition`. El método `await()` tiene una funcionalidad similar al método `wait()` de los cerrojos intrínsecos usados por `synchronized`.

**Uso de await() en un objeto Condiction de un ReentrantLock**

```java
lock.lock(); try {
    while (items.length == CAPACITY) {
        notFull.await();
    }
    // ... } finally {
    lock.unlock();
}
```

El método `await(timeout, timeUnit)` se encuentra sobrecargado para que podamos especificar un tiempo máximo que un hilo puede estar suspendido esperando por una determinada condición, transcurrido el cual el hilo será reactivado automáticamente, retornando el valor `false`. En caso contrario retorna `true`.

Como la mayoría de métodos bloqueantes, los método `await()` y `await(timeout, timeUnit)` lanzan la excepción `InterruptedException` si el hilo correspondiente es interrumpido mientras está suspendido en espera en una condición, o si ya había sido marcado como interrumpido antes de llamar a `await()` o `await(timeout, timeUnit)`, reactivando inmediatamente el hilo en ambos casos.

La interfaz `Condition` nos ofrece otra alternativa, no disponible en la clase `Object` y los cerrojos intrínsecos, consistente en el método `awaitUninterruptibly()`, que funciona de forma similar a `await()`, pero si el hilo es marcado para interrupción mientras está suspendido en la condición, o ya había sido marcado para interrupción antes de llamar a `awaitUninterruptibly()`, el hilo no será reactivado inmediatamente ni se lanzará la excepción `InterruptedException`.

Si se llama a `await()`, `await(timeout, timeUnit)` o `awaitUninterruptibly()` sobre una condición de un cerrojo sin estar en posesión de dicho cerrojo, se lanzará la excepción `IllegalMonitorStateException`, ya que la condición está asociada a la posesión del cerrojo correspondiente.

Para reactivar un hilo que ha sido bloqueado mediante `await()` o `await(timeout, timeUnit)` o `awaitUninterruptibly()` en una determinada condición, otro hilo debe llamar al método `signal()` o al método `signalAll()` de dicha condición, estando en posesión del cerrojo correspondiente, para notificar que se ha producido algún "evento" que hace que sea posible que dicha condición se cumpla.

Como consecuencia de la llamada a `signal()` el primer los hilos que estuvieran esperando en la cola de dicha condición al haber llamado a `await()`, `await(timeout, timeUnit)` o `awaitUninterruptibly()` en dicha condición será reactivado, colocándose en la cola de adquisición del cerrojo, de manera que una vez adquirido vuelva a comprar la condición (bucle).

Si usamos `signalAll()` para la notificación, entonces será reactivados todos los hilos que estuvieran esperando en dicha condición, siendo añadido a la cola de adquisición del cerrojo.

Un aspecto importante es que se debe hacer `signal()` o `signalAll()` sobre la condición relacionada con el "evento" que se ha producido, y no sobre cualquier condición asociada al cerrojo correspondiente, ya que queremos reactivar a los hilos adecuados, aquellos para los que el "evento" puede ser relevante.

**Condition**

![](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/242057/mod_resource/content/10/files/condition.png)


Cuando el hilo W llama a alguna de las versiones de `await()`, es sacado de la cola de adquisición y puesto en la cola específica de esa condición. Si un hilo A llega después y encuentra el cerrojo ocupado, se pone en la cola de adquisición (la cola principal). Cuando W es reactivado con una operación `signal()`, es reincorporado a la cola de adquisición.

Si hemos establecido el modo de justicia (_fairness_) en el `ReentrantLock`, la cola de adquisición se trata como una cola FIFO, lo que significa que los hilos se atienden en orden FIFO de la cola de adquisición. En este caso, como A entró en esa cola antes de que el hilo W fuera transferido de vuelta a ella (después del `signal()`), el hilo A tiene prioridad para adquirir el cerrojo, y por tanto, potencialmente para "consumir" el recurso por el que se reactivó al hilo W.

Por tanto, al ser reactivados debemos tener en cuenta que los hilos deben volver a adquirir el cerrojo, lo que puede implicar que para cuando un hilo reactivado consiga adquirir el cerrojo para continuar con la ejecución de su sección crítica la condición que lo bloqueaba vuelva a dejar de cumplirse, a pesar de que en algún momento sí se cumplió y otro hilo lo notificó. Por este motivo se debe evaluar la condición en un bucle `while` y no en un simple `if`.

**Usa await() simpre dentro de un while**

```java
lock.lock(); try {
    while (items.length == CAPACITY) {
        notFull.await();
    }
    // ... } finally {
    lock.unlock();
}
```

En general, es más seguro y a menudo más eficiente utilizar `signalAll()` en la mayoría de los casos, especialmente cuando varios hilos podrían estar esperando por la misma condición o cuando no se tiene certeza de qué hilo específico debe ser reactivado. `signal()` puede ser más apropiado en situaciones muy específicas donde se sabe con seguridad que solo un hilo está esperando por una condición particular y que solo ese hilo debe ser reactivado. Sin embargo, el uso incorrecto de `signal()` puede llevar a errores sutiles y a la falta de reactivación de hilos que sí deberían ser despertados.

Nunca hagas esto

Nunca uses los métodos `wait()`, `notify` y `notifyAll` del objeto `Condition`.

Algo que debemos tener en cuenta es que, dado que `Condition` extiende de `Object`, nuestro objeto `Condition` también posee los métodos `wait()`, `notify` y `notifyAll`, pero nunca debemos usarlos. Estos métodos sólo deben ser usados desde bloques o métodos `synchronized`.

Si creamos condiciones en un `Lock` en el que ha establecido el modo justo, cuando los hilos sean reactivados mediante una notificación, se añadirán "en orden" a la cola de adquisición del cerrojo.

Por tanto, la interfaz `Condition` ofrece varias ventajas clave sobre el uso de `wait()` y `notify()` con bloques `synchronized`:

- **Múltiples colas de espera por cerrojo**: Permite asociar múltiples condiciones a un mismo cerrojo, cada una con su propia cola de hilos en espera. Esto facilita la implementación de patrones de sincronización más complejos y eficientes.
- **Notificación selectiva**: Con `signal()` y `signalAll()`, se puede notificar a los hilos que esperan en una condición específica, en lugar de notificar a todos los hilos que esperan en el cerrojo (como con `notifyAll()`), lo que reduce la contención y el _thundering herd problem_.
- **Espera interrumpible y no interrumpible**: Ofrece opciones de espera interrumpible (`await()`, `await(timeout, timeUnit)`) y no interrumpible (`awaitUninterruptibly()`), proporcionando mayor flexibilidad en el manejo de interrupciones.
- **Mayor control sobre el tiempo de espera**: `await(timeout, timeUnit)` permite especificar un tiempo máximo de espera, con información sobre si el despertar fue por _timeout_ o notificación.

### Proyecto Condition

En este proyecto realizaremos el ejemplo del productor-consumidor que vimos en un apartado anterior, pero usando los cerrojos y las condiciones en vez de bloques `synchronized`.

**Proyecto Condition** · [▶ Replit](https://repl.it/@PedroJoya/PR014-Condition)

[Main](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/242057/mod_resource/content/10/tema4-8/#__tabbed_1_1)[Bakery](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/242057/mod_resource/content/10/tema4-8/#__tabbed_1_2)[DoughnutConsumer](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/242057/mod_resource/content/10/tema4-8/#__tabbed_1_3)[DoughnutProducer](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/242057/mod_resource/content/10/tema4-8/#__tabbed_1_4)

```java
public class Main {
    public static void main(String[] args) {
        Bakery bakery = new Bakery();
        Thread doughnutProducerThread = new Thread(new DoughnutProducer(bakery), "Doughnut producer");
        Thread doughnutConsumerThread = new Thread(new DoughnutConsumer(bakery), "Doughnut consumer");
        doughnutProducerThread.start();
        doughnutConsumerThread.start();
    }
}
```

Si ejecutamos el programa veremos que funciona de manera similar al "Proyecto WaitNotify".

## 4.9 ReentrantReadWriteLock
### ReentrantReadWriteLock

En el apartado anterior hemos estudiado la clase `ReentrantLock` como un mecanismo de sincronización más flexible que `synchronized`. Sin embargo, en algunas ocasiones, el recurso que estamos protegiendo mediante un cerrojo es accedido para lectura con una frecuencia mucho mayor que para escritura, y no queremos que la lectura se pueda realizar en medio de una escritura.

En estas situaciones, el uso exclusivo de `ReentrantLock` puede ser ineficiente ya que, como ya sabemos, el acceso concurrente para lectura no es problemático, y el uso de un objeto `ReentrantLock` para proteger el acceso al recurso supone un coste de ejecución excesivo teniendo en cuenta que el acceso para escritura es muy poco frecuente y que el acceso concurrente para lectura no debería bloquear a los hilos.

Cabría preguntarse los siguiente: ¿si varios hilos sólo van a leer el recurso y otros van a modificar el recurso, por qué es necesario que los hilos que sólo van a leer adquieran un cerrojo de lectura? ¿por qué no pueden simplemente leer el recurso?

La respuesta es que es necesario que adquieran un cerrojo de lectura porque de lo contrario puede que cuando un hilo lea el recurso otro hilo esté en medio de una operación de actualización del recurso, y entonces el hilo que lee el recurso obtendría un recurso inconsiste a medio actualizar.

Por ejemplo, supongamos que el recurso es un producto y el hilo escritor está actualizando su nombre y su precio, para lo que usa un cerrojo de escritura. Si los hilos lectores no usaran un cerrojo de lectura, y simplemente accedieran al recurso, podría ocurrir que recibieran una copia del producto en el que sólo estuviera actualizado el nombre del producto pero no el precio, si da la casualidad de que dicha lectura se produce justo entre el momento en el que el hilo de escritura actualiza el nombre y el momento en el que actualiza el precio.

ReentrantReadWriteLock

Cerrojo que proporciona dos modos distintos de adquisición independinetes, uno para lectura y otro para escritura

Para estos casos concretos, la librería de concurrencia de Java proporciona la interfaz `ReadWriteLock` y la clase `ReentrantReadWriteLock`, la única que la implementa. **La clave de `ReadWriteLock` es que proporciona dos cerrojos `Lock` distintos, uno para operaciones de lectura y otro para operaciones de escritura**.

**Cuando un hilo adquiere el cerrojo de lectura, ningún otro hilo puede adquirir el cerrojo de escritura, pero si que es posible que otros hilos adquieran también el cerrojo de lectura**, y por tanto ejecuten operaciones de lectura simultáneamente.

**Lectores en un ReadWriteLock**

![](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/242057/mod_resource/content/10/files/read_write_lock_readers.png)


Por otra parte, **si un hilo adquiere el cerrojo de escritura, ningún otro hilo puede adquirir el cerrojo de escritura ni el de lectura**.

**Escritor en un ReadWriteLock**

![](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/242057/mod_resource/content/10/files/read_write_lock_writer.png)


**Si hemos activado el modo justo**, el comportamiento es algo más complejo. En este modo:

- **Si un hilo lector trata de adquirir el cerrojo de lectura (de forma no reentrante), será bloqueado si el cerrojo de escritura ha sido adquirido o hay algún hilo escritor más antiguo que él esperando adquirirlo**.

- **Si un hilo escritor trata de adquirir el cerrojo de escritura (de forma no reentrante), será bloqueado si el cerrojo de escritura o el cerrojo de lectura han sido adquiridos, o si hay algún hilo esperando para adquirirlo**. Debemos tener en cuenta que el método `tryLock()` no respeta el modo justo, por lo que el hilo adquiriría el cerrojo si no ha sido adquirido, independientemente de que haya algún hilo esperando.

En teoría, el incremento de la concurrencia proporcionado por el uso de un cerrojo `ReadWriteLock` conllevará una mejora del rendimiento frente al uso de un simple cerrojo de exclusión mutua `Lock`. Sin embargo esto dependerá de la frecuencia con la que se producen acceso de lectura frente a los accesos de escritura, la duración del acceso y el número de accesos concurrentes, por lo que sólo debemos usar cerrojos `ReadWriteLock` cuando se den las condiciones adecuadas.

La interfaz `ReadWriteLock` proporciona dos métodos, el método `readLock()`, que retorna el objeto `Lock` correspondiente al cerrojo de lectura, y el método `writeLock()`, que retorna el objeto `Lock` correspondiente al cerrojo de escritura.

Una vez obtenido el objeto `Lock` deseado, podremos usar sobre él los métodos que ya estudiamos para adquirir o liberar el cerrojo, como `lock()`, `unlock()`, `tryLock()`, `lockInterruptibly()` y `newCondition()`.

**Uso de ReentrantReadWriteLock para lectura**

```java
Lock readLock = reentrantReadWriteLock.readLock(); readLock.lock(); try {
    // Acceso sólo para lectura.
    // ... } finally {
    readLock.unlock();
}
```

> [!warning] Aviso
> Es responsabilidad del programador usar el cerrojo adecuado, lectura o escritua, dependiendo de las operación que se quiera realizar

Un aspecto muy importante es que **es responsabilidad del programador asegurar el uso correcto de los cerrojos, realizando con ellos las operaciones para las que han sido diseñados**. Por ejemplo, cuando obtenemos un cerrojo de lectura, no deberíamos modificar el valor de la variable o estructura de datos protegida, o de lo contrario podemos tener problemas de inconsistencia de datos.

La clase principal que implementa la interfaz es `ReadWriteLock` es `ReentrantReadWriteLock`, que como su nombre indica implementa cerrojos de lectura y escritura reeentrantes, es decir que no es necesario readquirirlo si el hilo ya lo posee cuando llama a un determinado método que lo requiere, incluso recursivamente. El constructor de la clase `ReentrantReadWriteLock(boolean)`puede recibir un valor booleano indicativo de si hay que activar el modo justo.

El cerrojo de escritura de `ReentrantReadWriteLock` proporciona una implementación del método `newCondition()` similar a la de la clase `ReentrantLock`, por lo que podremos establecer condiciones para el cerrojo de escritura. Sin embargo, el cerrojo de lectura no permite el uso de objetos `Condition` y lanzará la excepción `UnsupportedOperationException` si llamamos a su método `newCondition()` sobre él.

Otra posibilidad es la operación conocida como **degradado de cerrojo (_lock downgrading_)**, según la cuál en un cerrojo `ReentrantReadWriteLock` podemos adquirir el cerrojo de escritura y, sin haberlo liberado aún explícitamente, adquirir el cerrojo de lectura. Posteriormente, una vez adquirido el de lectura, podemos liberar el de escritura, leer el valor y finalmente liberar el de lectura. ¿Qué conseguimos con esta operación? La principal ventaja del degradado de cerrojo es que permite realizar una operación de escritura y, sin liberar el cerrojo de forma completa, pasar a realizar operaciones de lectura de forma segura y concurrente, evitando la contención que supondría liberar y volver a adquirir un cerrojo de lectura por separado. Así, qu elo que conseguirmos es pasar de un cerrojo de escritura a uno de lectura sin tener que volver a competir por obtener el de lectura.

**Degradado de cerrojo**

```java
// Adquire write lock from the readWriteLock. Lock lock = readWriteLock.writeLock(); lock.lock(); try {
    // Perform write operation.
    // ...
    // Adquire the read lock from the readWriteLock.
    final readLock = readWriteLock.readLock();
    readLock.lock();
    try {
        // Try to release write lock. From this moment on, other threads can read the resource.
        lock.unlock();
        // Perform read operation.
        // ...
    } finally {
        // The lock to release eventually is the readLock
        lock = readLock;
    }
} finally {
    // Release the reaming lock.
    lock.unlock();
}
```

Sin embargo la operación contraria (_lock upgrading_) no está permitida, es decir, si obtenemos el cerrojo de lectura y después queremos obtener el de escritura deberemos antes liberar explícitamente el cerrojo de lectura, volviendo a competir para adquirir el de escritura.

El _lock downgrading_ es una técnica útil en situaciones donde un hilo necesita realizar una operación de escritura seguida inmediatamente por una o varias operaciones de lectura sobre el mismo recurso, y se desea evitar la contención que supondría liberar completamente el cerrojo de escritura y volver a competir por el cerrojo de lectura. Sin embargo, es importante usar el _lock downgrading_ con precaución y asegurarse de que la lógica de la aplicación garantiza que el cerrojo de escritura se libera después de adquirir el cerrojo de lectura dentro del mismo hilo, y antes de que finalice el bloque `finally` del cerrojo de escritura. Un error común es intentar liberar el cerrojo de escritura antes de adquirir el de lectura, lo que invalidaría el propósito del _downgrading_ y podría introducir _race conditions_.

A modo de resumen, decir que `ReentrantReadWriteLock` es especialmente útil en escenarios donde se cumplen las siguientes condiciones:

- **Alta frecuencia de operaciones de lectura**: El recurso protegido se lee con mucha más frecuencia de lo que se escribe.
- **Baja frecuencia de operaciones de escritura**: Las operaciones de escritura son relativamente poco frecuentes y no críticas en cuanto a rendimiento.
- **Importancia de la concurrencia en lectura**: Es deseable permitir que múltiples hilos lean el recurso simultáneamente para mejorar el rendimiento general del sistema.
- **Necesidad de exclusión mutua en escritura**: Es fundamental garantizar que las operaciones de escritura sean exclusivas y que no se produzcan lecturas inconsistentes durante las escrituras.

Si estas condiciones se cumplen, `ReentrantReadWriteLock` puede ofrecer una mejora significativa en el rendimiento en comparación con `ReentrantLock`, al permitir un mayor grado de concurrencia en las operaciones de lectura

### Proyecto ReadWriteLock

En este proyecto crearemos una aplicación que simula la venta de un producto en una tienda online. Por un lado existirán hilos clientes que consultarán el precio del producto y por otra parte un hilo que representa la tienda vendedora que incrementa el precio del producto de vez en cuando. Usaremos la clase `ReentrantReadWriteLock` para permitir que varios hilos clientes consulten el precio a la vez.

**Proyecto ReadWriteLock** · [▶ Replit](https://repl.it/@PedroJoya/PR015-ReadWriteLock)

**MainProductClientShop**

```java
import java.util.concurrent.TimeUnit;
public class Main {
    public static void main(String[] args) throws InterruptedException {
        Product product = new Product(100.00);
        Thread[] clientThreads= new Thread[4];
        for (int i = 0; i < 4; i++) {
            clientThreads[i] = new Thread(new Client(product), "Client " + i);
        }
        Thread shopThread = new Thread(new Shop(product), "Shop");
        shopThread.start();
        // Wait to start some clients.
        TimeUnit.SECONDS.sleep(1);
        for (int i = 0; i < 2; i++){
            clientThreads[i].start();
        }
        // Wait to start the rest of the clients.
        TimeUnit.SECONDS.sleep(3);
        for (int i = 2; i < 4; i++){
            clientThreads[i].start();
        }
        // Try to check a client thread blocks the shop thread but not other clients threads.
        // Try to check the shop thread blocks client threads.
    }
}
```

Si ejecutamos la aplicación veremos que varios lectores pueden estar leyendo a la vez, pero sólo uno puede estar escribiendo. Cambia los tiempos de los `sleep()` para tratar que un hilo cliente bloquee a un hilo tienda pero no a otros hilos cliente. Después trata de que un hilo tienda bloquee a hilos clientes.

## 4.10 StampedLock
### StampedLock

En el apartado anterior hemos estudiado `ReentrantReadWriteLock`, una herramienta útil para escenarios con muchas más lecturas que escrituras. Sin embargo, en versiones Java 5 y Java 6, el empleo de `ReentrantReadWriteLock` presentaba el problema de que podía producir inanición (_starvation_) en alguno de los hilos, por ejemplo porque sea tan frecuentes los accesos de lectura, que podría ocurrir que un hilo que quisiera acceder al recurso para escritura no pudiera adquirir nunca el cerrojo.

En versiones más recientes de Java se solventó este problema haciendo que en `ReentrantReadWriteLock` si hay un hilo esperando para escritura porque hay hilos que han adquirido el cerrojo de lectura, ningún otro hilo lector que llegue después podrá adquirir el cerrojo de lectura hasta que el hilo escritor adquiera el cerrojo de escritura.

Incluso si no se produce inanición, es probable que la adquisición del cerrojo para escritura se retrase en demasía.

StampedLock

Cerrojo que proporciona un modo de adquisición optimista para lectura, además de los modos pesimistas para lectura y para escritura

Para solucionar este problema, Java 8 trajo consigo un nuevo tipo de cerrojo denominado `StampedLock`, que supone en la práctica una mejora de las prestaciones proporcionadas por `ReentrantReadWriteLock`, siendo más eficiente y escalable. Una de dichas prestaciones adicionales es la **posibilidad de llevar a cabo una adquisición optimista del cerrojo de lectura**, algo que no es posible mediante `ReentrantReadWriteLock` que siempre emplea una adquisición pesimista.

Cabe destacar que la clase `StampedLock` **no implementa las interfaces `Lock` ni `ReadWriteLock`**, aunque proporciona una funcionalidad muy similar e incluso adicional a esta última.

Al igual que en el caso de `synchronized` y los cerrojos íntrínsecos, y de la interfaz `Lock`, al usar `StampedLock` no sólo aseguramos la atomicidad sino también la visibilidad, por lo que no será necesario definir las variables protegidas con `volatile`.

**La clase `StampedLock` proporciona tres modos distintos de obtener el cerrojo**, cada uno con sus propias características y niveles de bloqueo. En todos estos modos **el resultado de la adquisición del cerrojo se retorna de forma de un valor de tipo `long` conocido como _stamp_ (sello, ticket)**, de ahí el nombre de la clase. Dicho _stamp_ contiene internamente información sobre el modo de adquisición y un número de versión para la validación. Veamos los distintos modos de adquisición:

**Adquisición pesimista para escritura**:

Se realiza mediante el método `writeLock()`. Si un hilo obtiene el cerrojo para escritura, ningún otro hilo puede obtener el cerrojo para escritura ni para lectura. Si otro hilo ya había adquirido el cerrojo para escritura, el hilo que llama a `writeLock()` será suspendido. Retorna un _stamp_.

Podemos usar también el método `tryWriteLock()`, que trata de adquirir el cerrojo para escritura y si no puede NO suspende al hilo desde el que se llama, sino que simplemente retorna inmediatemente un sello (_stamp_) con valor `0`. También tenemos la versión sobrecargada `tryWriteLock(long time, TimeUnit unit)`, que trata de adquirir el cerrojo para escritura y si no puede porque otro hilo ya lo ha adquirido para escritura, suspende al hilo desde el que se llama como máximo el tiempo indicado. Si transcurrido dicho tiempo no se ha conseguido adquirir el cerrojo para escritura, retorna un sello con el valor 0.

En este caso podemos afirmar que este modo es pesimista, en el sentido de que se asume que puede haber dos hilos intentando acceder para escritura, por lo que se prohibe que esto suceda, haciendo que la adquisición sea en exclusiva. Como vemos, su funcionamiento es similar al del cerrojo de escritura de la clase `ReentrantReadWriteLock`.

**Adquisición pesimista para escritura**

```java
long stamp = stampedLock.writeLock(); try {
    // Update data
    // ... } finally {
    stampedLock.unlockWrite(stamp);
}
```

**Adquisición pesimista para lectura**:

Se realiza mediante el método `readLock()` o `readLockInterruptibly()`. Si un hilo obtiene el cerrojo para lectura, ningún otro hilo puede obtener el cerrojo para escritura, pero sí para lectura. Si otro hilo ya había adquirido el cerrojo para escritura, el hilo que llama a `readLock()` será suspendido. Estos métodos retornan un _stamp_.

Podemos usar también el método `tryReadLock()`, que trata de adquirir el cerrojo para lectura, y si no puede porque otro hilo ya lo ha adquirido para escritura, NO suspende al hilo desde el que se llama, sino que simplemente retorna inmediatemente un sello (_stamp_) con valor 0.

También tenemos la versión sobrecargada `tryReadLock(long time, TimeUnit unit)`, que trata de adquirir el cerrojo para lectura. Si no puede porque otro hilo ya lo ha adquirido para escritura, suspende al hilo desde el que se llama como máximo el tiempo indicado. Si transcurrido dicho tiempo no se ha conseguido adquirir el cerrojo para lectura, retorna un sello (_stamp_) con el valor 0.

En este caso podemos afirmar que este modo es pesimista, en el sentido de que se asume que además del hilo que quiere acceder al cerrojo para lectura puede haber otro hilo intentando acceder para escritura, por lo que se prohibe que esto suceda, haciendo que la adquisición del cerrojo para escritura sólo pueda realizarse cuando se libere el cerrojo de lectura. Como vemos, su funcionamiento es similar al del cerrojo de lectura de la clase `ReentrantReadWriteLock`.

**Adquisición pesimista para lectura**

```java
long stamp = stampedLock.readLock(); try {
    // Read data
    // ... } finally {
    stampedLock.unlockRead(stamp);
}
```

**Adquisición optimista para lectura**:

Se realiza mediante el método `tryOptimisticRead()`, que, independientemente de si el cerrojo está realmente disponible, nunca suspende al hilo llamador, sino que retorna un _stamp_. Si el cerrojo no está disponible porque ha sido adquirido para escritura, el valor retornado será 0.

Al obtener optimistamente el cerrojo de lectura, NO se bloquea la adquisición inmediata del cerrojo para para escritura por parte de otro hilo, a diferencia de cómo ocurre con `readLock()`.

Se dice que la adquisición es optimista porque estamos presuponiendo que es muy improbable que algún otro hilo obtenga el cerrojo para escritura, por lo que ni siquiera nos suspendemos. Si realmente el acceso para escritura es muy poco frecuente entonces el rendimiento de este tipo de adquisición es muy alto, ya que el hilo nunca será suspendido. Por este motivo, la adquisición optimista es especialmente eficiente si vamos a ejecutar un fragmento de código corto que sólo realice lectura de valores. Cuando más largo sea el fragmento de código más probable sea que el _stamp_ deje de ser válido porque otro hilo haya adquirido el cerrojo para escritura.

Sin embargo, debemos ser conscientes de que, aunque improbable, es posible que después de haber adquirido el cerrojo para lectura de forma optimista, otro hilo adquiera el cerrojo para escritura, y lo podrá hacer sin problema, dado que el acceso optimista para lectura no lo evita. En este caso, el _stamp_ que recibió el hilo como respuesta a la llamada al método `tryOptimisticRead()` deja de ser válido y seguirá siendo inválido incluso después de que el hilo libere el cerrojo de escritura.

Por este motivo, después de haber obtenido el cerrojo para lectura de forma optimista será necesario que validemos el _stamp_ recibido para comprobar que realmente podemos leer del recurso con seguridad. Para ello llamaremos al método `validate(stamp)`, que realiza una **comprobación atómica** del estado interno del bloqueo, y retornará `true` sólo si el _stamp_ sigue siendo válido (seguro de usar), es decir, sólo si no se ha adquirido el cerrojo de escritura desde el momento en el que obtuvo dicho _stamp_.

Si tenemos éxito con el método `validate()`, la sobrecarga por sincronización habrá sido prácticamente inexistente, y ni siquiera deberemos liberar ningún cerrojo, porque de hecho no se habrá obtenido realmente.

Si no hemos tenido éxito con el método `validate()` lo normal es que realicemos un segundo intento de adquisición del cerrojo para lectura, pero esta vez de forma pesimista, para asegurarnos de no tener que intentarlo una tercera vez.

Como vemos, la adquisición optimista para lectura es inherentemente frágil y obliga a que validemos el _stamp_ después de haber realizado la lectura.

La adquisición optimista de lectura con `tryOptimisticRead()` es más adecuada en escenarios donde:

- Las operaciones de lectura son muy cortas y rápidas.
- La contención por escritura es extremadamente baja.
- Se busca la máxima eficiencia en lectura y se puede tolerar la posibilidad de tener que reintentar la lectura en caso de validación fallida.

Sin embargo, la lectura optimista no es recomendable si:

- Las operaciones de lectura son largas o complejas.
- Existe una probabilidad no despreciable de contención por escritura.
- La lógica de la aplicación no puede manejar fácilmente la relectura de datos en caso de validación fallida.

En estos casos, la adquisición pesimista de lectura con `readLock()` o `tryReadLock()` suele ser una opción más robusta y predecible.

Pese a tener algunas similitudes, la clase `StampedLock` NO es una extensión de la clase `ReentrantReadWriteLock`, y de hecho NO implementa la interfaces `Lock` ni `ReadWriteLock`. A diferencia de `ReadWriteLock`, todos los métodos de adquisición del cerrojo en la clase `StampedLock` retornan un _stamp_, que puede ser usado posteriormente para otras operaciones, como liberar el cerrojo, comprobar si el acceso al cerrojo es aún válido o convertir el modo de acceso al mismo.

Para liberar un cerrojo adquirido previamente de forma pesimista usaremos alguno de los siguientes métodos, dependiendo del modo para el que se adquirió el cerrojo. Todos ellos reciben el _stamp_ que representa la adquisición del cerrojo:

- `unlockWrite(stamp)`: Para liberar un cerrojo que se adquirió para escritura de forma pesimista.
- `unlockRead(stamp)`: Para liberar un cerrojo que se adquirió para lectura de forma pesimista.
- `unlock(stamp)`: Para liberar un cerrojo independientemente del modo para el que se adquirió. Es menos eficiente que los anteriores.

Normalmente la llamada a estos métodos se incluirá dentro de la rama `finally` de un `try finally`, para asegurarnos de que el cerrojo es liberado independientemente de si se produce un error o no.

Si hemos adquirido el cerrojo para lectura de forma optimista y ha sido validado entonces no será necesario liberarlo, ya que realmente no se habrá suspendido a ningún hilo.

Veamos un ejemplo:

**Adquisición optimista de lectura en un StampedLock**

```java
class Point {
    // Variables a proteger.
    private double x, y;
    // Lock que las protege
    private final StampedLock stampedLock = new StampedLock();
    // Desplaza el punto
    void move(double deltaX, double deltaY) {
        // Adquiere el cerrojo para escritura (pesimista).
        long stamp = stampedLock.writeLock();
        try {
            x += deltaX;
            y += deltaY;
        } finally {
            // Lo libera.
            stampedLock.unlockWrite(stamp);
        }
    }
    // Retorna la distancia respecto al origen.
    double distanceFromOrigin() {
        // Obtiene el cerrojo para lectura de forma optimista.
        long stamp = stampedLock.tryOptimisticRead();
        // Se leen los valores.
        double currentX = x, currentY = y;
        // Debe validar que el stamp es aún válido antes de retornar, porque
        // puede que otro hilo haya llamado mientras tanto al mótodo move()
        // y haya obtenido el cerrojo para escritura, cambiando los valores
        // x e y.
        if (!stampedLock.validate(stamp)) {
            // Si no es válido debemos volver a leer los valores, pero antes
            // obtenemos el cerrojo de lectura de forma optimista.
            stamp = stampedLock.readLock();
            try {
                currentX = x;
                currentY = y;
            } finally {
                // Se libera el cerrojo de lectura.
                stampedLock.unlockRead(stamp);
            }
        }
        // Si hemos llegado aquí, es porque hemos leido los valores, ya haya
        // sido de forma optimista o pesimista.
        return Math.sqrt(currentX * currentX + currentY * currentY);
    }
}
```

Otra diferencia importante de `StampedLock` respecto a `ReentrantReadWriteLock`, que sólo permitía _lock downgrading_, es que `StampedLock` proporciona métodos específicos para convertir el modo de adquisición de un cerrojo ya adquirido previamente, permitiendo realizar _lock upgrading_, es decir cambiar a un modo de adquisición más severo:

- `tryConvertToWriteLock(stamp)`: Trata de adquirir para escritura un cerrojo adquirido anteriormente en otro modo. **Este método nunca suspenderá al hilo llamador**, sino que retornará un nuevo _stamp_, cuyo valor será 0 si la conversión no es posible porque otro hilo ya haya adquirido el cerrojo para escritura.
- `tryConvertToReadLock(stamp)`: Trata de adquirir para lectura un cerrojo adquirido anteriormente en otro modo. **Este método nunca suspenderá al hilo llamador**, sino que retornará un nuevo _stamp_, cuyo valor será 0 si la conversión no es posible porque otro hilo ya haya adquirido el cerrojo para escritura.
- `tryConvertToOptmisticRead(stamp)`: Trata de adquirir optimistamente para lectura un cerrojo adquirido anteriormente en otro modo. **Este método nunca suspenderá al hilo llamador**, sino que retornará un nuevo _stamp_.

Continuemos el ejemplo anterior, añadiendo a la clase `Point` un nuevo método en el que primero se adquiere el cerrojo para lectura de forma pesimista y una vez leídos los datos se trata de convertirlo a un cerrojo de escritura pesimista para poder modificarlos:

**Mejora de cerrojo en `StampedLock` (_lock upgrading_)**

```java
class Point {
    private double x, y;
    private final StampedLock stampedLock = new StampedLock();
    // ...
    // Mueve el punto sólo si éste se encuentra en el origen de coordenadas.
    void moveIfAtOrigin(double newX, double newY) {
        // Obtenemos el cerrojo para lectura de forma pesimista.
        // (también lo podríamos haber hecho de forma optimista).
        long stamp = stampedLock.readLock();
        try {
            // Solo intentamos cambiar los datos si el punto se encuentre en el origen
            // de coordenadas.
            // Debe ser un bucle para que volvamos a intentarlo si no
            // ha sido posible la conversión, teniendo en cuenta que otro hilo ha podido
            // cambiar la posición del punto entre las sentencias de las líneas 39 y 40.
            while (x == 0.0 && y == 0.0) {
                // Intentamos convertir el cerrojo a uno para escritura.
                long writeStamp = stampedLock.tryConvertToWriteLock(stamp);
                if (writeStamp != 0L) {
                    // Si ha sido posible la conversión del cerrojo, se guarda
                    // como stamp para luego liberarlo.
                    stamp = writeStamp;
                    // Se cambia la posición del punto.
                    x = newX;
                    y = newY;
                    // Para que se salga del bucle una vez hechos los cambios.
                    break;
                }
                else {
                    // Si no ha sido posible la conversión del cerrojo, se libera
                    // el cerrojo de lectura y se obtiene el de escritura de forma
                    // pesimista.
                    // Al tratarse de un bucle while, se vovlerá a entrar y la conversión
                    // obligatoriamente será posible, ya que estaremos convirtiendo en
                    // cerrojo de escrtura uno que ya lo es, por lo que finalmente
                    // se cambiará al punto de posición, saliendo del bucle.
                    stampedLock.unlockRead(stamp);
                    stamp = stampedLock.writeLock();
                }
            }
        } finally {
            // Se libera el cerrojo (el último obtenido, proveniente de la conversión).
            stampedLock.unlock(stamp);
        }
    }
}
```

La clase `StampedLock` también nos proporciona una serie de métodos informativos, como `isReadLocked()` y `isWriteLocked()`, que retornan si el cerrojo ha sido adquirido, respectivamente, en modo de lectura pesimista o en modo de escritura pesimista.

Debemos tener en cuenta que **`StampedLock` no implementa la característica de readquisición automática (_reentrant_) del cerrojo. Cada llamada a un método de adquisición del cerrojo retorna un nuevo _stamp_ y puede bloquear el hilo incluso aunque éste ya hubiera adquirido el cerrojo**, por lo que debemos prestar especial atención a no incurrir en _deadlocks_.

Otra diferencia importante es que **`StampedLock` no tiene noción de propiedad del cerrojo, lo que implica que puede ser adquirido por un hilo y liberado por otro, siempre y cuando se use el mismo _stamp_**.

Además, **no se puede aplicar un modo justo (_fair mode_), porque no se implementa ninguna política sobre cuál es el hilo que debe obtener el cerrojo a continuación**.

Por lo general, el empleo de `StampedLock` hace que nuestro código se ejecute más rápido que si usamos `ReentrantReadWriteLock`, aunque no en todas las ocasiones. Por otra parte, el uso de cerrojos de lectura y escritura frente al uso de `ReentrantLock` sólo mejora el rendimiento cuando el número de hilos lectores es muy superior al de hilos escritores, las operaciones de lectura no sean triviales y dispongamos de bastantes núcleos de procesamiento.

Po tanto, aunque `StampedLock` proporciona funcionalidades similares a `ReentrantReadWriteLock`, existen diferencias fundamentales entre ambas clases:

- **No implementa interfaces `Lock` ni `ReadWriteLock`**: `StampedLock` es una clase independiente con su propia API, no basada en las interfaces de bloqueo estándar.
- **_Stamps_ en lugar de objetos `Lock`**: `StampedLock` utiliza valores `long` llamados _stamps_ para representar la adquisición de los cerrojos, en lugar de retornar objetos `Lock` como `ReentrantReadWriteLock`.
- **Adquisición optimista de lectura**: `StampedLock` ofrece un modo de adquisición optimista de lectura (`tryOptimisticRead()`) que no está disponible en `ReentrantReadWriteLock`.
- **_Lock Upgrading_** (conversión a escritura): `StampedLock` permite convertir un cerrojo de lectura a uno de escritura sin necesidad de liberarlo completamente, mediante métodos como `tryConvertToWriteLock()`. `ReentrantReadWriteLock` solo soporta _lock downgrading_.
- **No reentrante**: `StampedLock` no es reentrante, a diferencia de `ReentrantReadWriteLock`. Cada adquisición requiere una liberación correspondiente y puede bloquear incluso si el hilo ya posee el cerrojo.
- **Sin modo justo**: `StampedLock` no soporta el modo justo (_fair mode_), mientras que `ReentrantReadWriteLock` sí lo permite.
- **Liberación por cualquier hilo** (con _stamp_): En `StampedLock`, el cerrojo puede ser liberado por cualquier hilo que posea el _stamp_ correcto, no necesariamente por el hilo que lo adquirió. En `ReentrantReadWriteLock`, la liberación debe realizarla el mismo hilo que adquirió el cerrojo.

### Proyecto StampedLock

En este proyecto crearemos una aplicación que simula la venta de un producto. Por un lado existirán clientes que consultarán el precio del producto y por otra parte un hilo que representa la tienda vendedora puede cambiar el precio del producto. Usaremos la clase `StampedLock` para permitir que varios clientes consulten el precio a la vez de manera optimista.

**Proyecto StampedLock** · [▶ Replit](https://repl.it/@PedroJoya/PR016-StampedLock)

[Main](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/242057/mod_resource/content/10/tema4-10/#__tabbed_1_1)[Product](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/242057/mod_resource/content/10/tema4-10/#__tabbed_1_2)[Client](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/242057/mod_resource/content/10/tema4-10/#__tabbed_1_3)[Shop](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/242057/mod_resource/content/10/tema4-10/#__tabbed_1_4)

```java
import java.util.concurrent.TimeUnit;
public class Main {
    public static void main(String[] args) throws InterruptedException {
        Product product = new Product(100.00);
        Thread[] clientThreads= new Thread[4];
        for (int i = 0; i < 4; i++) {
            clientThreads[i] = new Thread(new Client(product), "Client " + i);
        }
        Thread shopThread = new Thread(new Shop(product), "Shop");
        shopThread.start();
        // Wait to start some clients.
        TimeUnit.SECONDS.sleep(1);
        for (int i = 0; i < 2; i++){
            clientThreads[i].start();
        }
        // Wait to start the rest of the clients.
        TimeUnit.SECONDS.sleep(3);
        for (int i = 2; i < 4; i++){
            clientThreads[i].start();
        }
        // Try to check a client thread blocks the shop thread but not other clients threads.
        // Try to check the shop thread blocks client threads.
    }
}
```

Si ejecutamos la aplicación veremos que varios lectores pueden estar leyendo a la vez, pero sólo uno puede estar escribiendo. Cambia los tiempos de los `sleep()` para tratar que un hilo cliente bloquee a un hilo tienda pero no a otros hilos cliente. Después trata de que un hilo tienda bloquee a hilos clientes.

## 4.11 Semaphore
### Semaphore

Continuando con nuestro estudio de sincronizadores avanzados, en este apartado analizaremos los semáforos. **Un semáforo es un contador que protege el acceso a uno o más recursos compartidos**. El concepto de semáforo fue introducido por Edsger Dijkstra en 1965.

Semáforo

Contador que protege el acceso a uno o más recursos compartidos

Cuando un hilo quiere acceder a uno de estos recursos compartidos, primero debe adquirir (_acquire_) el semáforo. **Si el contador interno del semáforo es mayor que 0, el semáforo decrementa el contador interno y permite el acceso del hilo al recurso compartido**. Un valor mayor que 0 en el contador significa que hay recursos libres que pueden ser usados, por lo que el hilo puede acceder y obtener uno de ellos.

**Si, por el contrario, el contador interno del semáforo es 0, el semáforo suspende el hilo solicitante hasta que el contador sea mayor que 0**, quedando éste en el estado de _waiting_ (esperando). Un valor de 0 en el contador interno del semáforo significa que todos los recursos compartidos están siendo usados por otros hilos, por lo que el hilo solicitante debe esperar hasta que se libere uno de ellos.

**Cuando un hilo termina de usar un recurso compartido, debe liberar el semáforo, de manera que su contador interno se incrementa y se reactiva automáticamente alguno de los hilos que estaban esperando** uno de los recursos compartidos gestionados por el semáforo.

Un caso particular e importante de semáforos son los **semáforos binarios**, que son aquellos cuyo valor inicial del contador es `1`. Un semáforo binario se comporta de forma muy similar a un mutex (cerrojo de exclusión mutua). Debido a su similitud con los mutex, los semáforos binarios se pueden utilizar para implementar exclusión mutua, aunque la clase `ReentrantLock` suele ser más apropiada para este propósito en Java, ya que ofrece más funcionalidades y un uso más intuitivo.

La clase `Semaphore` nos permite crear semáforos en nuestras aplicaciones. El constructor de dicha clase recibe el **valor inicial** para el contador interno del semáforo. Este valor inicial debería corresponder, en principio, al número de instancias del recurso compartido controlados por el semáforo. Curiosamente, Java permite proporcionar un valor que no tenga mucho sentido, como por ejemplo `-1`.

Opcionalmente, el constructor puede recibir además un valor booleano (_fair_) para indicar si queremos que funcione el modo justo, es decir, que los hilos sean reactivados en el orden en que solicitaron el semáforo cuando haya disponible de nuevo un recurso compartido. Por defecto el valor de dicho parámetro es `false`. Al usar semáforos con el modo justo activado evitaremos la inanición, aunque su rendimiento es peor que el de los semáforos no justos.

La clase `Semaphore` nos proporciona distintas formas de adquirir el semáforo. La primera de ellas es mediante el método `acquire()`, que como la mayoría de los métodos bloqueantes, lanzará la excepción `InterruptedException` si el hilo es interrumpido mientras se encuentra esperando a poder acceder a alguna instancia del recurso, o si ya había sido marcado para interrupción antes de ejecutar `acquire()`, reactivando el hilo inmediatamente.

Si queremos que no se lance la excepción en dichos casos, deberemos usar el método `acquireUninterruptibly()`, que no hace caso al estado de interrupción del hilo.

Una tercera forma de adquirir el semáforo es mediante el método `tryAcquire()`, que no suspende el hilo si no es posible adquirir el semáforo, retornando simplemente un valor booleano indicativo de si se ha adquirido o no. Debemos tener en cuenta que a `tryAcquire()` no le afecta el hecho de que el semáforo está funcionando en modo justo o no y puede que el hilo adquiera el semáforo si justo en el momento en que llama a `tryAcquire()` otro hilo libera un recurso, incluso aunque hubiera otros hilos esperando adquirir el semáforo.

Una cuarta forma de adquirir el semáforo es mediante el método `tryAcquire(timout, timeUnit)`, al que pasamos el tiempo máximo que el hilo podrá ser suspendido en espera de adquirir el semáforo, transcurrido el cuál es reactivado inmediatamente, retornando el método el valor `false`. Si el hilo consigue adquirir el semáforo el método retornará `true`. Al igual que con `acquire()`, si el hilo es interrumpido mientras está suspendido tratando de adquirir el semáforo o ya había sido marcado para interrupción antes de llamar al método `tryAcquire(time, timeUnit)`, se lanzará la excepción `InterruptedException` y se reactivará inmediatamente el hilo. Sin embargo, y a diferencia de lo que ocurre con `tryAcquire()`, `tryAcquire(timeout, timeUnit)` sí respeta el hecho de que el semáforo sea justo, incluso aunque establezcamos `tryAcquire(0, TimeUnit.SECOND`).

Si queremos obtener el resto de permisos gestionados por el semáforo, es decir, si queremos hacer que el contador del semáforo pase a estar a 0, podemos llamar a su método `drainPermits()`.

Para liberar un semáforo haremos uso del método `release()`, que normalmente se incluye dentro de `finally` para asegurarnos de que la instancia del recurso gestionada por el semáforo es liberada independientemente de que se produzca una excepción o no después de haberlo adquirido, de esta manera que dicha instancia pueda ser más adelante usada por otro hilo.

**Uso de Semaphore**

```java
semaphore.acquire(); try {
    // ... } finally {
    semaphore.release();
}
```

Debemos tener en cuenta que **la llamada a `release()` incrementará el contador interno del semáforo, incluso si éste no ha sido adquirido nunca**. Esto quiere decir, implícitamente, que **el valor recibido por el constructor de la clase `Semaphore` NO corresponde al número máximo de instancias gestionadas por el semáforo, sino tan sólo al valor inicial del contador interno**. Como consecuencia es posible que erróneamente estemos realizando `release()` cuando no debiéramos, ya que Java no nos avisará, por lo que hay que ser especialmente cuidadoso.

Un aspecto curioso es que Java no exige que el hilo que libere el semáforo sea el mismo que lo adquirió, aunque lo habitual será que sea el mismo hilo. Si bien la flexibilidad de permitir que diferentes hilos adquieran y liberen permisos de un semáforo puede ser útil en ciertos patrones de diseño, también introduce un riesgo potencial de error si no se gestiona con cuidado. Es fundamental que la lógica de la aplicación garantice que el número total de llamadas a `release()` no exceda el número total de llamadas a `acquire()` para evitar que el contador del semáforo se incremente incorrectamente y se permita el acceso concurrente a más recursos de los previstos. En la mayoría de los casos, especialmente cuando se utiliza un semáforo para proteger un conjunto finito de recursos, es recomendable seguir el patrón habitual de que el mismo hilo que realiza `acquire()` sea el responsable de realizar `release()` dentro de un bloque `try-finally` para asegurar la liberación incluso en caso de excepción.

Los métodos `acquire(permits)`, `tryAcquire(permits)`, `acquireUninterruptibly(permits)` y `release(permits)` están sobrecargados, de manera que pueden recibir un parámetro entero que represente el número de instancias del recurso compartido que se quieren adquirir o liberar, que corresponderá al valor que se decrementará o incrementará el contador interno del semáforo. Es preferible usar esta opción frente a hacer un bucle que llame repetidamente a la versión sin parámetro. Debemos tener en cuenta que en el caso de la adquisición, el hilo será suspendido hasta que estén disponibles al menos el número de recursos compartidos pasados en dicho argumento. Todos estos métodos lanzarán la excepción `IllegalArgumentException` si se pasa un número negativo para el parámetro `permits`.

Un aspecto muy importante de los semáforos es que implementan la sincronización necesaria para restringir el acceso al conjunto de instancias del recurso, de decir, que gestionan el número de instancias disponibles, pero **no qué instancias están disponibles**, es decir, que no asegura la consistencia del conjunto de recursos en sí, para lo que deberemos usar posteriormente algún otro sistema que asegure la atomicidad, como por ejemplo un `ReentrantLock`. Este aspecto es estudiado con más detenimiento en el proyecto Semaphore mostrado a continuación.

La clase `Semaphore` proporciona una serie de métodos informativos que permite realizar un seguimiento de su funcionamiento:

- `availablePermits()`: Retorna el número de recursos disponibles del semáforo (cuántos hilos más podrán pasar).
- `hasQueuedThreads()`: Retorna `true` si hay hilos esperando un recurso protegido por el semáforo.
- `getQueueLength()`: Retorna el número de hilos esperando un recurso protegido por el semáforo.
- `isFair()`: Retorna `true` si el semáforo tiene activado el modo justo, lo que indica que cuando debe seleccionarse uno de los hilos esperando por un recurso, se elige el que lleve más tiempo esperando.

Los semáforos son un tipo de sincronizador que no sólo sirven para controlar el acceso a un número de recursos, sino que además permiten la coordinación de hilos, aunque no son muy útiles cuando la sincronización es compleja. En estos casos es mejor usar objetos `Condition`.

En general los semáforos son más flexibles que los cerrojos, por dos motivos principales, porque nos permiten adquirir y liberar varias instancias del recurso protegido, y porque se pueden adquirir y liberar las instancias desde hilos distintos (_not fully bracket_). Dicha flexibilidad supone sin embargo un coste adicional en rendimiento.

### Patrones de sincronización con semáforos (detalle)

Podemos usar semáforos para coordinar y sincronizar la ejecución de múltiples hilos. A con tinuación mostramos una serie de patrones de uso de semáforos para distintas funcionalidades:

#### Señalización (_Signal pattern_)

Un hilo espera en un semáforo. Otro hilo "libera" ese semáforo cuando ocurre cierto evento, permitiendo que el hilo que espera se despierte. Es la base para que los hilos puedan coordinarse si dependen de que algo ocurra.

Por ejemplo, imagina un hilo que procesa datos y debe esperar a que llegue información por parte de otro hilo. El hilo receptor espera (se bloquea) en el semáforo hasta que el emisor libera el semáforo por medio de `release`. El receptor sigue ejecutando después del evento.

Se utiliza este patrón para la comunicación entre productor-consumidor, esperar confirmaciones, etc.

**Patrón de señalización**

```java
import java.util.concurrent.Semaphore;
Semaphore sem = new Semaphore(0);
// Hilo A: espera señal de B sem.acquire(); // bloquea hasta que otro hilo libere // ...continúa ejecución...
// Hilo B: hace trabajo y luego libera // ...trabajo... sem.release(); // permite a A continuar
```

#### _Rendezvous_ (punto de encuento)

Dos hilos deben comenzar una tarea simultáneamente (ninguno avanza sin que el otro también esté listo). Se cruzan señales usando semáforos: cada uno libera el semáforo del otro, y espera a que se libere el propio.

Cada hilo hace un `release()` sobre el semáforo del otro y luego un `acquire()` sobre el propio. Ambos quedan sincronizados al avanzar juntos.

Este patrón se utiliza para sincronizar el inicio de tareas entre procesos/hilos.

**Punto de encuentro**

```java
import java.util.concurrent.Semaphore;
Semaphore semA = new Semaphore(0); Semaphore semB = new Semaphore(0);
// Hilo A semA.release(); // Señala a B que está listo semB.acquire(); // Espera a B
// Hilo B semB.release(); // Señala a A que está listo semA.acquire(); // Espera a A
```

#### Mutex y Multiplex

**Mutex** es el caso de uso más común. Un semáforo inicializado en `1` protege una región de código crítica (exclusión mutua). Solo el primer hilo que hace `acquire` ingresa; los demás esperan hasta que se libere con `release`. El ejemplo clásico es el control de acceso a una variable compartida, evitando el acceso concurrente no seguro.

**Mutex**

```java
import java.util.concurrent.Semaphore;
Semaphore mutex = new Semaphore(1);
mutex.acquire(); // entra en sección crítica // ...sección crítica... mutex.release(); // sale de sección crítica
```

Por su parte, el patrón **Multiplex** consiste en inicializar un semáforo en un valor mayor que uno (`N`). Permite que `N` hilos accedan simultáneamente a un recurso. Muy útil cuando el recurso se puede compartir hasta cierto límite. Se usa para limitar acceso concurrente a recursos finitos. Por ejemplo, para permitir máximo 5 jugadores conectados en una sala.

**Multiplex**

```java
import java.util.concurrent.Semaphore;
Semaphore multi = new Semaphore(5); // máximo 5 hilos a la vez
multi.acquire(); // entra si hay cupo // ...trabajo... multi.release(); // sale y libera cupo
```

#### Torniquete (_Turnstile_)

Un semáforo (inicializado en `0`) bloquea el paso de todos los hilos que llegan. Cuando ocurre cierto evento especial, el semáforo se libera y todos los hilos pueden pasar, uno a uno, conforme van haciendo `acquire()` y `release()`.

Se usa para sincronizar el arranque masivo, con liberación grupal en algún punto del cálculo. Por ejemplo, una fila de ejecución donde nadie puede avanzar hasta que el "torniquete" se abra (por ejemplo, terminar de preparar los datos, transmitir una señal de inicio).

**Torniquete**

```java
import java.util.concurrent.Semaphore;
int N = 10; // número de hilos esperando Semaphore turnstile = new Semaphore(0);
// Cada hilo hace: turnstile.acquire(); // todos bloqueados aquí
// Evento especial (por ejemplo, el hilo principal tras preparar datos) for (int i = 0; i < N; i++) {
    turnstile.release(); // permite pasar a los N hilos }
```

#### Barreras (_Barriers_)

Todos los hilos deben llegar a un punto antes de continuar juntos. Una vez que todos llegan, la barrera se "abre" y permite a todos avanzar. Usada para sincronizar etapas ("fases") de trabajo.

Puede implementarse con un contador y un semáforo. Cada hilo incrementa el contador al llegar, y el último en llegar libera el semáforo para todos. Se utiliza para sincronizar fases en simulaciones, procesamiento por lotes, trabajos escalonados.

**Barreras**

```java
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicInteger;
int N = 10; // total hilos Semaphore barrier = new Semaphore(0); AtomicInteger count = new AtomicInteger(0);
// Cada hilo: if (count.incrementAndGet() == N) {
    // último hilo libera la barrera
    for (int i = 0; i < N; i++) {
        barrier.release();
    }
} barrier.acquire(); // todos esperan aquí // ...avanzan juntos...
```

#### Apagador (_lightswitch_)

Más allá de los mecanismos básicos de exclusión mutua como los cerrojos (`Lock`) o los semáforos binarios (`Mutex`), existen problemas de concurrencia que requieren una coordinación más sofisticada. Estos problemas a menudo involucran la interacción entre diferentes **categorías** o **tipos** de hilos. Los patrones de diseño como el **apagador (_Lightswitch_)** y la **cola (_Queue_)** nos proporcionan soluciones elegantes y reutilizables para gestionar estas interacciones complejas.

El patrón **apagador** es una construcción ingeniosa que resuelve el problema de la **exclusión categórica**. A diferencia de un `Mutex` simple, que impone exclusión mutua a todos los hilos por igual, el apagador permite que un número ilimitado de hilos de una misma categoría accedan a un recurso compartido, mientras excluye por completo a todos los hilos de otras categorías.

Su analogía más famosa es el problema clásico de los **lectores y escritores**, que es el caso de uso canónico para este patrón. Imagina un sistema donde múltiples hilos necesitan leer un dato (lectores) y ocasionalmente algunos hilos necesitan modificarlo (escritores). Las condiciones de acceso son las siguientes:

1. Varios lectores pueden acceder al dato simultáneamente sin problemas.
2. Un escritor necesita acceso exclusivo. Mientras un escritor está modificando el dato, ningún otro hilo (ni lector ni escritor) puede acceder.

Un mutex simple sería demasiado restrictivo, ya que solo permitiría un lector a la vez, eliminando la posibilidad de lecturas concurrentes. Aquí es donde el apagador brilla, permitiendo el acceso concurrente para una categoría (lectores) mientras bloquea a la otra (escritores).

El "apagador" funciona manteniendo un contador para una categoría de hilos. La lógica es simple pero poderosa:

- El **primer hilo de la categoría** que llega para acceder al recurso "enciende la luz". En términos de sincronización, esto significa que adquiere un cerrojo que bloqueará a las otras categorías.
- Los **siguientes hilos de la misma categoría** que llegan simplemente incrementan el contador y pasan, ya que la "luz" ya está encendida.
- Cuando un hilo de esa categoría termina su trabajo, decrementa el contador.
- El **último hilo de la categoría** en salir es el responsable de "apagar la luz", es decir, liberar el cerrojo que bloqueaba a las demás categorías.

Este comportamiento "el primero que entra bloquea, el último que sale desbloquea" es el corazón del patrón.

Esta es la implementación clásica usando semáforos binarios. Usaremos una clase auxiliar `Lightswitch` para encapsular la lógica del contador.

**Patrón apagador con semáforos para el problema de lectores-escritores**

```java
import java.util.concurrent.Semaphore;
int counter; Semaphore mutex = new Semaphore(1); // Protege el contador Semaphore roomEmpty = new Semaphore(1); // Semáforo para los escritores
// El primer hilo lector que entra "enciende" adquiriendo el semáforo roomEmpty mutex.acquire(); counter++; if (counter == 1) {
    s.acquire(); // Bloquea a la otra categoría (escritores) } mutex.release();
// El último hilo lector que sale "apaga" liberando el semáforo roomEmpty mutex.acquire(); counter--; if (counter == 0) {
    s.release(); // Desbloquea a la otra categoría } mutex.release();
// El escritor simplemente adquiere el semáforo roomEmpty para pedir acceso exclusivo // y cuando termina lo libera. roomEmpty.acquire(); // ... roomEmpty.release(); // Libera el acceso
```

En este código, `roomEmpty` es el cerrojo principal. El `readSwitch` se asegura de que solo el primer lector intente adquirir `roomEmpty` y solo el último lo libere, permitiendo que múltiples lectores coexistan.

#### Cola (_queue_)

El patrón **cola** es una forma de **_rendezvous_ generalizado**. Mientras que un _rendezvous_ clásico sincroniza dos hilos para que se encuentren en un punto y quizás intercambien datos, el patrón cola organiza la sincronización entre dos o más **categorías** de hilos, asegurando que un hilo de una categoría no pueda proceder hasta que sea emparejado con un hilo de otra categoría. La metáfora más común es la de un **salón de baile** con líderes (_leaders_) y seguidores (_followers_). 💃🕺

Este patrón modela situaciones de "emparejamiento" o "productor-consumidor acoplado", donde una acción solo puede ocurrir cuando dos entidades de tipos complementarios están presentes.

Las reglas del salón de baile son:

1. Un líder llega y busca un seguidor.
    - Si hay un seguidor esperando, se emparejan y entran a bailar.
    - Si no hay seguidores, el líder debe esperar en una cola.
2. Un seguidor llega y busca un líder.
    - Si hay un líder esperando, se emparejan y entran a bailar.
    - Si no hay líderes, el seguidor debe esperar en su propia cola.

El acceso al recurso (la pista de baile) está condicionado a la formación de una pareja.

La implementación requiere de varios semáforos para gestionar las colas de espera y la exclusión mutua para las variables compartidas (los contadores de hilos en espera).

**Implementación del patrón cola con semáforos**

```java
import java.util.concurrent.Semaphore;
class DanceHall {
    private int leadersWaiting = 0;
    private int followersWaiting = 0;
    private final Semaphore mutex = new Semaphore(1);
    private final Semaphore leaderQueue = new Semaphore(0); // Cola donde esperan los líderes
    private final Semaphore followerQueue = new Semaphore(0); // Cola donde esperan los seguidores
    public void leaderArrives() throws InterruptedException {
        mutex.acquire();
        if (followersWaiting > 0) {
            // Hay un seguidor esperando, lo despertamos
            followersWaiting--;
            followerQueue.release();
        } else {
            // No hay seguidores, nos toca esperar
            leadersWaiting++;
            mutex.release(); // IMPORTANTE: liberar mutex antes de esperar
            leaderQueue.acquire();
            // Cuando despertamos, ya estamos emparejados, pero el seguidor
            // nos cederá el mutex, así que lo volvemos a adquirir para liberarlo después.
            mutex.acquire();
        }
        System.out.println("Líder " + Thread.currentThread().getName() + " entra a bailar.");
        // Aquí iría el código para bailar (zona crítica)
        mutex.release();
    }
    public void followerArrives() throws InterruptedException {
        mutex.acquire();
        if (leadersWaiting > 0) {
            // Hay un líder esperando, lo despertamos
            leadersWaiting--;
            leaderQueue.release();
        } else {
            // No hay líderes, nos toca esperar
            followersWaiting++;
            mutex.release(); // Liberar mutex antes de esperar
            followerQueue.acquire();
            // Adquirimos el mutex que nos pasa el líder que nos despertó.
            mutex.acquire();
        }
        System.out.println("Seguidor " + Thread.currentThread().getName() + " entra a bailar.");
        // Aquí iría el código para bailar (zona crítica)
        mutex.release();
    }
}
```

Esta implementación es funcional pero compleja. La gestión del `mutex` es delicada: hay que liberarlo antes de que un hilo se bloquee en su cola (`leaderQueue` o `followerQueue`) para evitar un interbloqueo (_deadlock_).

### Proyecto Semaphore

En este proyecto vamos a simular una cola de impresión única que recibe los documentos a imprimir por parte de los distintos hilos y que los imprime en alguna de las tres impresoras disponibles. Para gestionar el acceso a las impresoras usaremos un semáforo. Para comprobar la disponibilidad de las impresoras usaremos un array protegido con un objeto `ReentrantLock`.

**Proyecto Semaphore** · [▶ Replit](https://repl.it/@PedroJoya/PR017-Semaphore)

[Main](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/242057/mod_resource/content/10/tema4-11/#__tabbed_1_1)[PrintingQueue](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/242057/mod_resource/content/10/tema4-11/#__tabbed_1_2)[Printer](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/242057/mod_resource/content/10/tema4-11/#__tabbed_1_3)[PrintJob](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/242057/mod_resource/content/10/tema4-11/#__tabbed_1_4)

```java
public class Main {
    public static void main (String[] args){
        PrintingQueue printingQueue = new PrintingQueue(3);
        Thread[] printJobThreads = new Thread[10];
        for (int i = 0; i < 10; i++) {
            printJobThreads[i] = new Thread(new PrintJob(printingQueue, "Document #" + i), "Print job #" + i);
        }
        for (int i = 0; i < 10; i++) {
            printJobThreads[i].start();
        }
    }
}
```

Si ejecutamos el programa veremos que sólo tres documentos se pueden estar imprimiendo a la vez, y que se hará en impresoras distintas.

## 4.12 La cena de los filósofos

El problema de la **cena de los filósofos** es un problema clásico de concurrencia que se utiliza para ilustrar los desafíos de la asignación de recursos y la prevención de interbloqueos (_deadlocks_). Fue formulado por Edsger Dijkstra en 1965 y es una metáfora excelente para sistemas operativos y cualquier sistema concurrente donde múltiples procesos compiten por un conjunto limitado de recursos.

Imagina a cinco filósofos sentados alrededor de una mesa circular. En el centro de la mesa hay un gran plato de espaguetis. Entre cada par de filósofos hay un único palillo. Para comer, un filósofo necesita tomar **ambos** palillos que tiene a sus lados (el de su izquierda y el de su derecha).

El ciclo de vida de un filósofo es simple:

1. **Pensar**: Pasa un tiempo meditando.
2. **Intentar comer**: Cuando le da hambre, intenta tomar los dos palillos.
3. **Comer**: Si consigue ambos palillos, come durante un rato.
4. **Liberar recursos**: Al terminar, deja los dos palillos sobre la mesa.
5. Vuelve a pensar.

El problema fundamental es: ¿cómo podemos diseñar un protocolo para que los filósofos puedan comer sin que el sistema se bloquee o que algún filósofo muera de hambre por inanición (_starvation_)?

### La implementación ingenua (y el riesgo de interbloqueo)

La primera aproximación, y la más intuitiva, es que cada filósofo intente tomar primero su palillo izquierdo y luego su palillo derecho. Sin embargo, esta solución tiene un fallo fatal.

**¿Qué pasa si todos los filósofos tienen hambre al mismo tiempo?** Todos tomarían su palillo izquierdo simultáneamente. En ese momento, todos los palillos estarían ocupados. Cuando cada filósofo intente tomar su palillo derecho, se encontrará con que ya ha sido tomado por su vecino. Todos los filósofos quedarán esperando indefinidamente a que se libere un palillo que nunca se liberará. Esto es un **interbloqueo** clásico por espera circular.

**Implementación ingenua con riesgo de interbloqueo**

```java
import java.util.concurrent.Semaphore;
import java.util.concurrent.ThreadLocalRandom;
class FilosofoIngenuo implements Runnable {
    private final int id;
    private final Semaphore palilloIzquierdo;
    private final Semaphore palilloDerecho;
    public FilosofoIngenuo(int id, Semaphore palilloIzquierdo, Semaphore palilloDerecho) {
        this.id = id;
        this.palilloIzquierdo = palilloIzquierdo;
        this.palilloDerecho = palilloDerecho;
    }
    private void pensar() throws InterruptedException {
        System.out.println("Filósofo " + id + " está pensando 🧠");
        Thread.sleep(ThreadLocalRandom.current().nextInt(1000, 3000));
    }
    private void comer() throws InterruptedException {
        System.out.println("Filósofo " + id + " está comiendo 🍝");
        Thread.sleep(ThreadLocalRandom.current().nextInt(1000, 4000));
    }
    @Override
    public void run() {
        try {
            while (true) {
                pensar();
                System.out.println("Filósofo " + id + " tiene hambre y intenta tomar el palillo izquierdo.");
                palilloIzquierdo.acquire(); // Toma el palillo izquierdo
                System.out.println("Filósofo " + id + " tomó el palillo izquierdo. Intenta tomar el derecho.");
                // Aquí puede ocurrir el deadlock si todos los filósofos llegan a este punto a la vez
                palilloDerecho.acquire(); // Toma el palillo derecho
                comer();
                System.out.println("Filósofo " + id + " terminó de comer y suelta los palillos.");
                palilloDerecho.release();
                palilloIzquierdo.release();
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
```

Para resolver este problema, debemos romper una de las cuatro condiciones de Coffman para el interbloqueo. Las soluciones más comunes se centran en romper la **espera circular**.

### Solución 1: Uso de un mutex global (árbitro)

Esta solución introduce un "árbitro" o "maitre" en la sala. Un filósofo solo puede intentar tomar los palillos si tiene el permiso del árbitro. El árbitro se implementa como un `Mutex` (un `Semaphore(1)`).

Se garantiza que solo un filósofo a la vez puede estar en el proceso de tomar palillos. Esto elimina la posibilidad de que todos lo intenten simultáneamente. Es muy simple de implementar y garantiza la ausencia de interbloqueo. Sin embargo, reduce drásticamente la concurrencia. Si hay N filósofos, solo uno puede intentar comer a la vez, incluso si los palillos que necesita otro filósofo están libres. En la práctica, el sistema se vuelve secuencial en la fase de adquisición.

**Solución 1: Uso de un mutex global (árbitro)**

```java
import java.util.concurrent.Semaphore;
import java.util.concurrent.ThreadLocalRandom;
class FilosofoConArbitro implements Runnable {
    private final int id;
    private final Semaphore palilloIzquierdo;
    private final Semaphore palilloDerecho;
    private final Semaphore arbitro; // Mutex global
    public FilosofoConArbitro(int id, Semaphore izq, Semaphore der, Semaphore arbitro) {
        this.id = id;
        this.palilloIzquierdo = izq;
        this.palilloDerecho = der;
        this.arbitro = arbitro;
    }
    // ... métodos pensar() y comer() iguales al anterior ...
    @Override
    public void run() {
        try {
            while (true) {
                pensar();
                arbitro.acquire(); // Pide permiso al árbitro para tomar palillos
                palilloIzquierdo.acquire();
                palilloDerecho.acquire();
                comer();
                palilloDerecho.release();
                palilloIzquierdo.release();
                arbitro.release(); // Libera al árbitro para que otro pueda intentarlo
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
```

### Solución 2: Uso de un multiplex para limitar la concurrencia

Esta es una mejora de la solución anterior. En lugar de permitir que solo uno intente comer, permitimos que hasta **N-1** filósofos lo intenten simultáneamente, donde N es el número total de filósofos.

Se utiliza un semáforo inicializado en `N-1`. Esto garantiza que, en el peor de los casos, si `N-1` filósofos toman su palillo izquierdo, siempre quedará al menos un palillo libre sobre la mesa. El último filósofo que quiera comer (`N`) se bloqueará. Esto asegura que al menos un filósofo de los `N-1` podrá tomar su segundo palillo, comer, y liberar los recursos, rompiendo el ciclo de espera.

La ventaja de esta solución es que Ppermite más concurrencia que el mutex global de la solución anterior. Sin embargo, no es una concurrencia máxima. Podría darse el caso de que un filósofo no pueda entrar a comer aunque los dos palillos que necesita estén libres, simplemente porque el multiplex ya está en su límite.

**Solución 2: uso de un multiplex para limitar la concurrencia**

```java
import java.util.concurrent.Semaphore;
import java.util.concurrent.ThreadLocalRandom;
class FilosofoConMultiplex implements Runnable {
    private final int id;
    private final Semaphore palilloIzquierdo;
    private final Semaphore palilloDerecho;
    private final Semaphore multiplex; // Semáforo limitador (N-1)
    public FilosofoConMultiplex(int id, Semaphore izq, Semaphore der, Semaphore multiplex) {
        this.id = id;
        this.palilloIzquierdo = izq;
        this.palilloDerecho = der;
        this.multiplex = multiplex;
    }
    // ... métodos pensar() y comer() ...
    @Override
    public void run() {
        try {
            while (true) {
                pensar();
                multiplex.acquire(); // Ocupa uno de los N-1 "asientos" en la mesa
                palilloIzquierdo.acquire();
                palilloDerecho.acquire();
                comer();
                palilloDerecho.release();
                palilloIzquierdo.release();
                multiplex.release(); // Libera el "asiento"
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
```

### Solución 3: Romper la simetría con un filósofo zurdo

Esta es una de las soluciones más elegantes y eficientes. El interbloqueo ocurre porque todos los filósofos siguen el mismo patrón (izquierdo, luego derecho), creando una dependencia circular. Si rompemos esa simetría, la dependencia circular desaparece.

Se designa a un filósofo (por ejemplo, el último) para que sea "zurdo". Este filósofo tomará primero su palillo derecho y luego el izquierdo. Todos los demás seguirán el orden normal (izquierdo, luego derecho). Esto elimina la posibilidad de un ciclo de espera.

Esta solución permite la máxima concurrencia posible sin añadir semáforos adicionales. Es una solución simple y distribuida. Como inconveniente, puede ser menos intuitiva a primera vista, y si el problema se generaliza, mantener esta asimetría puede ser más complejo.

**Solución 3: romper la simetría con un filósofo zurdo**

```java
import java.util.concurrent.Semaphore;
import java.util.concurrent.ThreadLocalRandom;
class FilosofoZurdo implements Runnable {
    private final int id;
    private final int totalFilosofos;
    private final Semaphore palilloIzquierdo;
    private final Semaphore palilloDerecho;
    public FilosofoZurdo(int id, int total, Semaphore izq, Semaphore der) {
        this.id = id;
        this.totalFilosofos = total;
        this.palilloIzquierdo = izq;
        this.palilloDerecho = der;
    }
    // ... métodos pensar() y comer() ...
    @Override
    public void run() {
        try {
            while (true) {
                // pensar();
                // El último filósofo es el zurdo
                if (id == totalFilosofos - 1) {
                    System.out.println("Filósofo " + id + " (zurdo) intenta tomar el palillo derecho.");
                    palilloDerecho.acquire();
                    System.out.println("Filósofo " + id + " tomó el derecho. Intenta tomar el izquierdo.");
                    palilloIzquierdo.acquire();
                } else { // El resto son diestros
                    System.out.println("Filósofo " + id + " (diestro) intenta tomar el palillo izquierdo.");
                    palilloIzquierdo.acquire();
                    System.out.println("Filósofo " + id + " tomó el izquierdo. Intenta tomar el derecho.");
                    palilloDerecho.acquire();
                }
                // comer();
                palilloDerecho.release();
                palilloIzquierdo.release();
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
```

### Solución 4: Monitor con cerrojos y variables de condición

Esta es una solución de más alto nivel, más robusta y representativa del desarrollo concurrente moderno en Java. Se centraliza la lógica de adquisición y liberación de palillos en un **monitor** (un objeto que gestiona la sincronización).

Los filósofos no toman los palillos directamente. En su lugar, le piden permiso a un monitor (`GestorPalillos`). El monitor verifica si ambos palillos están disponibles. Si lo están, se los asigna. Si no, el filósofo se pone a esperar en una **variable de condición** (`Condition`). Cuando un filósofo suelta sus palillos, notifica al monitor, que a su vez puede "despertar" a los filósofos que estaban esperando para que vuelvan a intentar comer.

Su principal ventaja es que encapsula la lógica de sincronización, haciendo el código del filósofo más limpio. Las variables de condición son más eficientes que el _busy-waiting_. Además, permite implementar políticas de justicia (_fairness_) para evitar la inanición. El inconveniente es que es conceptualmente más compleja, ya que requiere entender el patrón Monitor y el uso de `Lock` y `Condition`.

**Solución 4: Monitor con cerrojos y variables de condición**

```java
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
// Monitor que gestiona el estado de los palillos
class GestorPalillos {
    private final Lock lock = new ReentrantLock();
    private final Condition[] condiciones;
    private final boolean[] palillosDisponibles;
    private final int numFilosofos;
    public GestorPalillos(int numFilosofos) {
        this.numFilosofos = numFilosofos;
        this.condiciones = new Condition[numFilosofos];
        this.palillosDisponibles = new boolean[numFilosofos];
        for (int i = 0; i < numFilosofos; i++) {
            condiciones[i] = lock.newCondition();
            palillosDisponibles[i] = true; // Todos los palillos empiezan libres
        }
    }
    public void tomarPalillos(int id) throws InterruptedException {
        lock.lock();
        try {
            // Mientras no pueda tomar ambos palillos, espera
            while (!palillosDisponibles[id] || !palillosDisponibles[(id + 1) % numFilosofos]) {
                condiciones[id].await(); // Se duerme y libera el lock
            }
            // Toma los palillos
            palillosDisponibles[id] = false;
            palillosDisponibles[(id + 1) % numFilosofos] = false;
            System.out.println("Filósofo " + id + " tomó sus palillos.");
        } finally {
            lock.unlock();
        }
    }
    public void dejarPalillos(int id) {
        lock.lock();
        try {
            // Libera los palillos
            palillosDisponibles[id] = true;
            palillosDisponibles[(id + 1) % numFilosofos] = true;
            // Notifica a los vecinos que podrían estar esperando
            condiciones[(id + numFilosofos - 1) % numFilosofos].signalAll();
            condiciones[(id + 1) % numFilosofos].signalAll();
            System.out.println("Filósofo " + id + " dejó sus palillos.");
        } finally {
            lock.unlock();
        }
    }
}
class FilosofoConMonitor implements Runnable {
    private final int id;
    private final GestorPalillos gestor;
    public FilosofoConMonitor(int id, GestorPalillos gestor) {
        this.id = id;
        this.gestor = gestor;
    }
    // ... métodos pensar() y comer() ...
    @Override
    public void run() {
        try {
            while (true) {
                pensar();
                gestor.tomarPalillos(id);
                comer();
                gestor.dejarPalillos(id);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
```

---

## Esquema

| Mecanismo | Visibilidad | Exclusión mutua | Coordinación | Cuándo usarlo |
| --- | --- | --- | --- | --- |
| `volatile` | Sí | No | No | Solo visibilidad de una variable que no dependa de su valor |
| `synchronized` (cerrojo intrínseco) | Sí | Sí | Con `wait()`/`notify()` | Casos simples; método o bloque crítico |
| `Lock` / `ReentrantLock` | Sí | Sí | Con `Condition` | Timeout, interrupción o *fairness* |
| `ReentrantReadWriteLock` | Sí | Sí (escritura) | No | Muchas lecturas y pocas escrituras |
| `StampedLock` | Sí | Sí | No | Lecturas optimistas de alto rendimiento |
| `Semaphore` | Sí | Sí (según permisos) | Sí (patrones) | Limitar concurrencia, señalizar, barreras |

## Relaciones

- [[01 - Programación concurrente#1.6 Sincronización]]: por qué la memoria compartida exige sincronizar.
- [[03 - Gestión de hilos]]: los hilos que estos mecanismos coordinan.
- [[Examen 2025-26 - PSyP RA2 Hilos (1T)]]: examen que usa `Semaphore`, `CountDownLatch` y `CyclicBarrier`.
- [[DAM/Programacion_de_Servicios_y_Procesos/Indice]]: el Tema 5 (Barreras) continúa con `CountDownLatch`, `CyclicBarrier` y `Phaser`.

## Para repasar

- [ ] Distinguir visibilidad, exclusión mutua, coordinación y barrera.
- [ ] Explicar *read-modify-write* y *check-then-act*.
- [ ] Cuándo basta `volatile` y cuándo no.
- [ ] Diferencia entre `synchronized` y `Lock`.
- [ ] Para qué sirve cada método de `Condition` (`await`, `signal`, `signalAll`).
- [ ] Cuándo usar `ReentrantReadWriteLock` y `StampedLock`.
- [ ] Patrones con `Semaphore`: señalización, rendezvous, mutex, multiplex, torniquete, barrera.
- [ ] Las cuatro soluciones de la cena de los filósofos.
