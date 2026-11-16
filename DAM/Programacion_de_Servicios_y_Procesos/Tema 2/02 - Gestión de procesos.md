---
asignatura: PSyP
tema: 2
tipo: tema
estado: completo
fecha: 2026-10-02
tags:
  - DAM/tema
  - DAM/psyp/gestion-procesos
  - DAM/psyp/java
  - DAM/psyp/subprocesos
---

# 2 · Gestión de procesos

> [!info] Asignatura
> [[DAM/Programacion_de_Servicios_y_Procesos/Indice|Programación de Servicios y Procesos]] · Tema 2 · Gestión de procesos

## Índice del tema

- [[#2.1 Instalación, ejecución y empaquetado de Java]] ✅
- [[#2.2 Gestión de subprocesos]] ✅
- [[#2.3 Flujos de comunicación entre procesos]] ✅
- [[#2.4 Finalización de subprocesos]] ✅
- [[#2.5 Información sobre procesos]] ✅

---

## 2.1 Instalación, ejecución y empaquetado de Java

### Instalación y configuración de Java

Para instalar Java, consulta la página oficial de descargas de Oracle: [https://www.oracle.com/es/java/technologies/downloads/](https://www.oracle.com/es/java/technologies/downloads/). Descarga la versión adecuada para el sistema operativo y la arquitectura.

Después de instalarlo, añade al `PATH` el directorio que contiene los ejecutables de Java (`java`, `javac`, `jar`, etc.). La ruta depende del sistema operativo y del método de instalación. Vídeos de referencia:

- Windows: [tutorial](https://www.youtube.com/watch?v=RgNW4OkNPzM)
- Linux: [tutorial](https://www.youtube.com/watch?v=zDxXaByZdeI)
- macOS con Apple Silicon M1/M2: [tutorial](https://www.youtube.com/watch?v=n15tOYj6d4E)

### Compilación, ejecución y empaquetado

El flujo clásico de un programa Java es escribir fuentes `.java`, compilarlas a bytecode `.class` y, si conviene, empaquetar clases y recursos en un JAR.

```sh
javac Programa.java
java Programa
```

Para crear un JAR ejecutable hace falta indicar su clase principal en el manifiesto (`META-INF/MANIFEST.MF`):

```text
Main-Class: NombreClaseMain
```

El manifiesto debe terminar con un salto de línea. Se puede construir el JAR desde el directorio que contiene los `.class` y el manifiesto:

```sh
jar cfm programa.jar META-INF/MANIFEST.MF *.class
java -jar programa.jar
```

`c` crea el archivo, `f` indica su nombre y `m` especifica el manifiesto. Añade al comando los recursos que necesite la aplicación. `jar tf programa.jar` permite listar su contenido.

Para una clase sencilla, el comando correcto es `java NombreClase`, sin extensión `.class`.

### Ejecución directa de archivos fuente

Desde Java 11, el launcher puede ejecutar un archivo fuente directamente, sin una compilación explícita:

```sh
java Main.java
```

Java 22 amplió el modo de archivos fuente para programas formados por varios archivos. Por ejemplo, si las dependencias están en la carpeta `Lib`:

```sh
java -cp "Lib/*" Main.java
```

Las clases fuente deben respetar la estructura de paquetes. Esta modalidad resulta útil para ejemplos y programas pequeños; proyectos mayores suelen usar compilación y herramientas de construcción.

### Creación de JAR desde un IDE

Los IDE pueden generar JARs ejecutables. En Eclipse se puede usar **Export... > Java > Runnable JAR file**, elegir la configuración de ejecución, el destino y cómo tratar las bibliotecas. En IntelliJ IDEA se configura un artefacto desde **File > Project Structure > Artifacts**, normalmente con **JAR > From modules with dependencies**, y después se construye desde **Build > Build Artifacts**.

La opción para las dependencias determina cómo se distribuyen las bibliotecas externas. Comprueba siempre el manifiesto y prueba el resultado con `java -jar programa.jar`.

- Eclipse: [vídeo de compilación y JAR](https://www.youtube.com/embed/NYlpXTCHp5U?si=JDViPWR4ToqvgKUG)
- IntelliJ IDEA: [vídeo de creación de JAR](https://www.youtube.com/embed/d1CT7_WZGB8?si=b-6dMQDlu0tnpM-w)

### Argumentos de línea de comandos

Los argumentos pasados después del nombre de clase o de `-jar` llegan como cadenas al array `String[] args` del método `main`. El primer argumento ocupa `args[0]`; `args.length` indica cuántos se recibieron. Convierte explícitamente los valores que no sean texto y valida tanto la cantidad como el formato.

```sh
java Programa arg1 arg2
java -jar programa.jar arg1 arg2
```

Ejemplo: un argumento numérico debe convertirse con `Integer.parseInt`, gestionando `NumberFormatException`.

### Redirección de entrada y salida

La shell puede conectar los flujos estándar con archivos:

```sh
java MiClase < entrada.txt
java MiClase > salida.txt
java MiClase >> salida.txt
java MiClase 2> errores.txt
java MiClase 2>> errores.txt
```

`<` redirige `System.in`; `>` crea o sobrescribe el archivo de salida; `>>` añade al final. `2>` y `2>>` redirigen `System.err`.

Una tubería conecta la salida estándar de un proceso con la entrada estándar del siguiente:

```sh
java Programa1 | java Programa2
```

Los dos procesos pueden ejecutarse concurrentemente. Si una tubería se llena, el escritor puede bloquearse hasta que el lector consuma datos; si no hay datos disponibles, el lector espera. `System.err` no se canaliza por defecto. En Bash, el estado del pipeline suele ser el del último comando, salvo que se active `pipefail`.

### Esquema

- `PATH` permite invocar los ejecutables Java desde cualquier directorio.
- Flujo tradicional: `.java` → `javac` → `.class` → `java`; un JAR ejecutable requiere `Main-Class` en el manifiesto.
- Desde Java 11 se pueden ejecutar fuentes directamente; Java 22 amplía esta modalidad a programas con varios archivos.
- Los argumentos de `main` son `String[]`; valida cantidad y conversión.
- Las redirecciones conectan `stdin`, `stdout` y `stderr` con archivos; `|` conecta procesos.

### Relaciones

- [[02 - Gestión de procesos#2.2 Gestión de subprocesos]] — lanzamiento de procesos desde Java.
- [[02 - Gestión de procesos#2.3 Flujos de comunicación entre procesos]] — flujos estándar y tuberías.
- [[DAM/Programacion_de_Servicios_y_Procesos/Indice|Índice de PSyP]].

### Para repasar

- [ ] Diferencia entre compilar con `javac` y ejecutar con `java`.
- [ ] Qué contiene `Main-Class` y para qué sirve el manifiesto.
- [ ] Cómo redirigir `stdin`, `stdout` y `stderr`, y qué hace `|`.
- [ ] Qué versión de Java introdujo ejecución de fuente única y cuál amplió el modo multifichero.

## 2.2 Gestión de subprocesos

### Proceso, PID y estado de terminación

Un programa es la representación en disco de una aplicación; un proceso es una instancia de ese programa en ejecución. El sistema operativo asigna a cada proceso un identificador (**PID**) y mantiene su contexto y recursos.

Al finalizar, un proceso proporciona un código de salida: por convención, `0` indica éxito y un valor distinto de cero indica error. En Java, `System.exit(status)` termina la JVM; si el método `main` termina normalmente, el código suele ser `0`.

`System` da acceso a los flujos estándar, variables de entorno y propiedades de la JVM. `Runtime.getRuntime()` devuelve el objeto único que representa el entorno de ejecución y permite, entre otras cosas, iniciar procesos y consultar recursos.

### Variables de entorno y propiedades del sistema

Las variables de entorno pertenecen al entorno del sistema operativo y se consultan con `System.getenv()`. `System.getenv("PATH")` devuelve el valor o `null`; sin argumentos, `System.getenv()` devuelve un mapa de solo lectura.

Las propiedades del sistema son propias de la JVM y se leen con `System.getProperty(nombre)`. Se pueden definir algunas desde la línea de comandos con `-Dnombre=valor`.

| Propiedad | Significado |
|---|---|
| `java.version` | Versión de Java |
| `os.name`, `os.version` | Sistema operativo y versión |
| `user.home`, `user.dir` | Directorio personal y directorio de trabajo |
| `file.separator`, `line.separator` | Separadores propios del sistema |
| `java.home`, `java.class.path` | Instalación Java y classpath actual |

Para detectar el sistema operativo, puede compararse `os.name` sin distinguir mayúsculas. Evita asumir que todo sistema no Windows es Unix si el programa debe admitir otras plataformas.

### Órdenes y shell por sistema operativo

Un ejecutable independiente puede iniciarse directamente. En Windows, órdenes internas como `dir` necesitan el intérprete `cmd.exe /c`; en Unix-like, operaciones del shell como tuberías, redirecciones, comodines o `cd` requieren un shell con `-c`. No hace falta shell para invocar directamente ejecutables como `ls`, `java` o `python`.

`start` es un comando interno de `cmd.exe` que abre una aplicación de forma separada. Si el proceso queda desvinculado, Java no puede capturar sus flujos y no lo termina automáticamente.

Para rutas multiplataforma, usa `Path` o `File.separator`; las barras invertidas de literales Java deben escaparse (`\`).

### Creación con Runtime.exec

`Runtime.exec` inicia un programa y devuelve un objeto `Process`:

```java
Process proceso = Runtime.getRuntime().exec(new String[]{"ls", "-l"});
```

La forma `exec(String)` está obsoleta desde Java 18; se recomienda `ProcessBuilder` o una sobrecarga que reciba el comando como array. Cada elemento del array es un token independiente. Otras sobrecargas permiten configurar el entorno (`envp`) y el directorio de trabajo (`dir`). Una orden inválida o inaccesible puede producir `IOException`.

No pases una cadena con shell syntax esperando que `exec` la interprete: si necesitas tuberías o redirecciones, inicia explícitamente un intérprete.

### Creación y configuración con ProcessBuilder

`ProcessBuilder` es la API recomendada para configurar y lanzar procesos. Sus constructores reciben tokens separados; un argumento con espacios debe mantenerse como un único elemento:

```java
ProcessBuilder pb = new ProcessBuilder("cmd.exe", "/c", "dir", "/o");
Process proceso = pb.start();
```

`start()` crea un proceso nuevo cada vez que se invoca. El objeto `Process` representa una ejecución concreta y no puede reiniciarse.

Antes de `start()`, la lista devuelta por `command()` se puede modificar o reemplazar. Cambiar la configuración después de iniciar el proceso solo afecta a futuros `start()`.

El mapa de `environment()` comienza como copia del entorno heredado y puede modificarse antes del inicio. `directory(File)` establece el directorio de trabajo; por defecto se usa el directorio de trabajo del proceso padre.

Para lanzar otro programa Java desde el mismo entorno, pueden obtenerse `java.home`, `java.class.path` y el nombre binario de la clase (`Clase.class.getName()`). Evita codificar rutas dependientes del IDE o del sistema.

### Abrir aplicaciones con Desktop

`java.awt.Desktop` abre archivos, URLs o el cliente de correo predeterminado del sistema. No ofrece el control directo de un `Process`: normalmente no permite leer la salida del programa abierto ni gestionar su ciclo de vida.

Antes de usarlo, comprueba `Desktop.isDesktopSupported()` y `desktop.isSupported(Desktop.Action.BROWSE)` (o la acción correspondiente). Acciones comunes: `open(File)`, `edit(File)`, `print(File)`, `browse(URI)` y `mail()`.

> [!warning] Límite
> `Desktop` puede no estar disponible en entornos *headless* o plataformas que no soporten la acción solicitada.

### Esquema

- Un proceso es una instancia en ejecución; el sistema asigna PID y registra un código de salida.
- `System.getenv` lee entorno del SO; `System.getProperty` lee configuración de la JVM.
- `Runtime.exec` y `ProcessBuilder` crean procesos; prefiere `ProcessBuilder` y argumentos separados.
- Configura comando, entorno y directorio de trabajo antes de `start()`.
- Usa shell solo cuando necesites interpretar órdenes internas o sintaxis del shell.
- `Desktop` abre recursos con aplicaciones asociadas, pero no sustituye el control de `Process`.

### Relaciones

- [[02 - Gestión de procesos#2.1 Instalación, ejecución y empaquetado de Java]] — ejecución, classpath y directorio de trabajo.
- [[02 - Gestión de procesos#2.3 Flujos de comunicación entre procesos]] — E/S estándar de subprocesos.
- [[02 - Gestión de procesos#2.4 Finalización de subprocesos]] — esperar y terminar procesos.
- [[02 - Gestión de procesos#2.5 Información sobre procesos]] — datos consultables de `Process` y `ProcessHandle`.

### Para repasar

- [ ] Diferencia entre variables de entorno y propiedades del sistema.
- [ ] Por qué `dir` necesita `cmd.exe /c`, pero un ejecutable puede iniciarse directamente.
- [ ] Por qué se recomienda `ProcessBuilder` y cómo se representa un argumento con espacios.
- [ ] Qué configuración de `ProcessBuilder` debe hacerse antes de `start()`.
- [ ] Diferencia entre `Desktop` y `ProcessBuilder`.

## 2.3 Flujos de comunicación entre procesos

### Flujos predeterminados entre padre e hijo

Al iniciar un subproceso, sus flujos estándar se conectan por defecto a tuberías (`PIPE`) con el proceso padre:

| Flujo del hijo | Acceso desde `Process` del padre | Dirección |
|---|---|---|
| `stdin` | `getOutputStream()` | Padre → hijo |
| `stdout` | `getInputStream()` | Hijo → padre |
| `stderr` | `getErrorStream()` | Hijo → padre |

Los nombres de los métodos se entienden desde la perspectiva del padre. Por tanto, el padre escribe en `getOutputStream()` para alimentar la entrada del hijo y lee `getInputStream()` para recibir su salida.

### Lectura y escritura de datos

Es posible envolver los flujos de bytes en lectores y escritores de texto. Conviene indicar charset explícito cuando el protocolo lo requiera y cerrar el flujo de entrada del hijo cuando el padre haya terminado de enviar datos.

```java
Process proceso = new ProcessBuilder("programa").start();
try (BufferedWriter entrada = new BufferedWriter(
        new OutputStreamWriter(proceso.getOutputStream(), StandardCharsets.UTF_8))) {
    entrada.write("datos para el hijo");
    entrada.newLine();
}
try (BufferedReader salida = new BufferedReader(
        new InputStreamReader(proceso.getInputStream(), StandardCharsets.UTF_8))) {
    String linea;
    while ((linea = salida.readLine()) != null) {
        System.out.println(linea);
    }
}
```

Las operaciones de E/S pueden bloquearse cuando no hay datos o el búfer está lleno. Si el padre necesita hacer otras tareas mientras espera, puede delegar la lectura a otro hilo. `try-with-resources` cierra automáticamente recursos `AutoCloseable`.

> [!warning] Evitar interbloqueos por tuberías
> Si el hijo llena `stdout` o `stderr` y el padre no lee, el hijo puede bloquearse. Si el padre espera al hijo con `waitFor()` sin consumir sus salidas, ambos pueden quedar bloqueados. Lee ambos flujos concurrentemente, combínalos o redirígelos según corresponda.

### Codificación de caracteres

Los flujos transportan bytes; texto del padre e hijo debe usar una codificación compatible. La codificación de la consola puede variar según sistema y configuración. Evita asumir una página de códigos universal: especifica charset en ambos extremos cuando controles el programa y adapta la lectura a la codificación real de un comando externo.

### Redirección de los flujos

`ProcessBuilder` permite configurar flujos antes de `start()` mediante `redirectInput`, `redirectOutput` y `redirectError`. Opciones frecuentes de `ProcessBuilder.Redirect`:

- `PIPE`: tubería hacia/desde el padre; valor predeterminado.
- `INHERIT`: comparte el flujo correspondiente del padre.
- `DISCARD`: descarta la salida.
- `from(file)`, `to(file)` y `appendTo(file)`: lee desde un archivo, escribe/sobrescribe o añade al final.

`inheritIO()` hereda entrada, salida y error. Con `redirectErrorStream(true)`, `stderr` se combina con `stdout`; el flujo combinado se lee mediante `getInputStream()`.

```java
Process proceso = new ProcessBuilder("ls", "-la")
        .redirectOutput(new File("salida.txt"))
        .redirectError(ProcessBuilder.Redirect.INHERIT)
        .start();
```

### Creación de pipelines

Desde Java 9, `ProcessBuilder.startPipeline(List<ProcessBuilder>)` inicia una lista de procesos conectando la salida estándar de cada uno con la entrada estándar del siguiente. Devuelve una lista de `Process` en el mismo orden.

Se puede configurar la entrada del primero y la salida del último. Los flujos internos forman parte del pipeline y no se redirigen individualmente. Los procesos se ejecutan concurrentemente, como en una tubería de shell.

### Otras alternativas de comunicación

Además de los flujos estándar, los procesos pueden comunicarse mediante sockets. JNI permite integrar Java con código nativo; bibliotecas específicas también pueden proporcionar memoria compartida, tuberías o semáforos.

### Esquema

- Los tres flujos estándar conectan padre e hijo mediante tuberías por defecto.
- Desde el padre: `getOutputStream()` escribe al `stdin` del hijo; `getInputStream()` lee su `stdout`.
- E/S puede bloquearse; consumir stdout y stderr evita interbloqueos por búfer lleno.
- El charset debe coincidir en ambos extremos.
- `ProcessBuilder` permite heredar, descartar, combinar o redirigir flujos antes de iniciar el proceso.
- `startPipeline` conecta varios procesos en cadena.

### Relaciones

- [[02 - Gestión de procesos#2.2 Gestión de subprocesos]] — creación y configuración de `ProcessBuilder`.
- [[02 - Gestión de procesos#2.4 Finalización de subprocesos]] — espera y ciclo de vida del proceso.
- [[2.Repaso - Ejercicio filtro con subproceso|Ejercicio: filtro con un subproceso]] — ejemplo de comunicación padre-hijo.

### Para repasar

- [ ] Desde el padre, ¿qué método escribe en la entrada del hijo?
- [ ] Qué significa `PIPE`, `INHERIT` y `redirectErrorStream(true)`.
- [ ] Cómo puede producirse un interbloqueo si no se leen las salidas del hijo.
- [ ] Qué requisito deben cumplir los charsets de ambos procesos.
- [ ] Qué conecta `ProcessBuilder.startPipeline`.

## 2.4 Finalización de subprocesos

### Esperar a que termine un subproceso

`Process.waitFor()` bloquea el hilo llamador hasta que termine el proceso y devuelve su código de salida. Si el proceso ya terminó, retorna inmediatamente. Puede lanzar `InterruptedException`.

La sobrecarga `waitFor(timeout, unit)` espera hasta el límite y devuelve `true` si el proceso terminó, o `false` si sigue activo. Si terminó, `exitValue()` permite consultar el código de salida.

```java
if (proceso.waitFor(3, TimeUnit.SECONDS)) {
    int codigo = proceso.exitValue();
} else {
    // Sigue activo al vencer el plazo.
}
```

### Consultar estado sin bloquear

`isAlive()` indica si el proceso sigue ejecutándose. `exitValue()` devuelve su código una vez terminado; si aún vive, lanza `IllegalThreadStateException`.

Un bucle de consulta con pausas es una forma de espera activa y suele ser menos eficiente que `waitFor(timeout, unit)`. Evita sondear de forma continua.

### Acciones asíncronas con onExit

`Process.onExit()` devuelve un `CompletableFuture<Process>` que se completa cuando termina el proceso. Se pueden encadenar acciones sin bloquear el hilo actual o esperar explícitamente al future. Cancelar el future no termina el proceso.

### Terminación explícita

Los subprocesos suelen continuar ejecutándose aunque termine el proceso Java que los inició; no se debe asumir terminación en cascada. El padre puede solicitar su terminación con `destroy()` y forzarla con `destroyForcibly()`.

`supportsNormalTermination()` (Java 9+) indica si `destroy()` puede solicitar un cierre normal. El comportamiento depende de la plataforma. Patrón recomendado:

1. Solicitar terminación con `destroy()`.
2. Esperar un plazo razonable con `waitFor(timeout, unit)`.
3. Si sigue vivo, recurrir a `destroyForcibly()`.

Si el hilo es interrumpido durante la espera, restaura el estado de interrupción con `Thread.currentThread().interrupt()` y aplica la política de limpieza elegida.

### Drenar flujos durante la espera

Si el padre no consume `stdout` o `stderr`, los búferes limitados de las tuberías pueden llenarse y bloquear al hijo. A su vez, el padre puede quedar esperando en `waitFor()`: se forma un interbloqueo.

Lee los flujos mientras el proceso trabaja, por ejemplo con hilos dedicados o redirección a archivos. Tras destruir el proceso, un flujo puede cerrarse y lecturas posteriores pueden producir `IOException`; gestiona el cierre como parte de la limpieza.

### Esquema

- `waitFor()` espera y devuelve código de salida; la sobrecarga con timeout informa si terminó a tiempo.
- `isAlive()` consulta el estado; `exitValue()` solo es válido tras la terminación.
- `onExit()` permite reaccionar de forma asíncrona; cancelar su future no termina el proceso.
- Terminación escalonada: `destroy()`, espera limitada y `destroyForcibly()` si hace falta.
- Drena stdout/stderr para evitar bloqueo por búferes llenos.

### Relaciones

- [[02 - Gestión de procesos#2.2 Gestión de subprocesos]] — creación del objeto `Process`.
- [[02 - Gestión de procesos#2.3 Flujos de comunicación entre procesos]] — lectura y redirección de los flujos.
- [[02 - Gestión de procesos#2.5 Información sobre procesos]] — estado, código de salida y datos del proceso.

### Para repasar

- [ ] Qué devuelve `waitFor()` y qué significa `false` en su versión con timeout.
- [ ] Por qué `exitValue()` puede lanzar `IllegalThreadStateException`.
- [ ] Diferencia entre `destroy()` y `destroyForcibly()`.
- [ ] Por qué esperar con `waitFor()` sin drenar las salidas puede causar interbloqueo.
- [ ] Qué efecto tiene cancelar el future de `onExit()`.

## 2.5 Información sobre procesos

### Información del proceso representado por Process

`Process` representa un proceso iniciado por la aplicación. Métodos informativos importantes:

- `pid()`: identificador del proceso (Java 9+).
- `info()`: devuelve un `ProcessHandle.Info` con datos disponibles del proceso (Java 9+).
- `isAlive()`: indica si sigue ejecutándose.
- `exitValue()`: devuelve el código de salida cuando ya terminó.
- `children()` y `descendants()` (Java 9+): flujos de handles de procesos hijos directos y descendientes.

`toHandle()` permite obtener el `ProcessHandle` asociado. La disponibilidad de datos depende del sistema operativo, permisos y soporte; los valores de `ProcessHandle.Info` se representan como `Optional` y deben consultarse con operaciones como `orElse` o `ifPresent`.

### ProcessHandle.Info

`ProcessHandle.Info` puede proporcionar:

| Método | Información |
|---|---|
| `arguments()` | Argumentos del proceso, si están disponibles |
| `command()` | Ejecutable |
| `commandLine()` | Línea de comando |
| `startInstant()` | Instante de inicio |
| `totalCpuDuration()` | Tiempo de CPU acumulado |
| `user()` | Usuario asociado |

No todos los sistemas exponen todos los datos. Comprueba cada `Optional` antes de usar su valor.

### Consultar procesos del sistema

`ProcessHandle.current()` representa el proceso actual; `ProcessHandle.of(pid)` busca un proceso por PID y devuelve `Optional<ProcessHandle>`. `ProcessHandle.allProcesses()` proporciona un flujo de procesos visibles para la aplicación.

Un `ProcessHandle` también permite consultar `pid()`, `info()`, `isAlive()`, `parent()`, `children()` y `descendants()`, y ofrece operaciones de terminación y `onExit()`. Estas operaciones están sujetas a disponibilidad y permisos del sistema operativo. Limita las consultas a procesos que realmente necesites inspeccionar.

### Esquema

- `Process` representa una ejecución; `pid`, `info`, `isAlive` y `exitValue` permiten consultarla.
- `ProcessHandle` (Java 9+) permite consultar proceso actual, procesos visibles, padre e hijos.
- Los datos de `ProcessHandle.Info` son opcionales y dependen de plataforma y permisos.

### Relaciones

- [[02 - Gestión de procesos#2.2 Gestión de subprocesos]] — creación de `Process` y subprocesos.
- [[02 - Gestión de procesos#2.4 Finalización de subprocesos]] — estado y terminación.
- [[DAM/Programacion_de_Servicios_y_Procesos/Indice|Índice de PSyP]].

### Para repasar

- [ ] Diferencia entre `Process` y `ProcessHandle`.
- [ ] Qué devuelve `ProcessHandle.of(pid)` y por qué hay que tratarlo como opcional.
- [ ] Qué información puede proporcionar `ProcessHandle.Info`.
- [ ] Qué limitaciones afectan a los datos visibles sobre procesos.
