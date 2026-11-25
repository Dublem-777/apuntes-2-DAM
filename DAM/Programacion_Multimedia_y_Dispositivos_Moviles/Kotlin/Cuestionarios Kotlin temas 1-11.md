---
asignatura: PMDM
tema: 1-11
tipo: cuestionario
estado: completo
fecha: 2026-11-24
tags:
  - DAM/cuestionario
  - DAM/pmdm/kotlin
---

# Cuestionarios de Kotlin · Temas 1-11

> [!info] Alcance
> Los **11 cuestionarios de Kotlin del aula** (529 preguntas tipo test), copiados tal cual de [[Tests Android]] y puestos en el formato de cuestionario de la bóveda. Entran en el examen de Programación Móvil (Kotlin) del **3 de diciembre**.
>
> Las preguntas no traían la respuesta marcada. **Las he resuelto yo** con los apuntes de cada tema: cada solución explica por qué es la buena, por qué fallan las otras y enlaza al apartado del apunte.

> [!tip] Cómo usar este cuestionario
> Lee la pregunta, elige una opción **antes** de abrir *Respuesta* e intenta decir por qué fallan las otras. Si Moodle te da por buena otra letra, apúntalo: o el test usa una frase literal del apunte o hay que corregir la solución.

> [!warning] Retoques sobre el original
> - Lo que en Moodle iba entre comillas simples y era código (`'infix'`, `'a == b'`) va aquí como `código`.
> - Dos opciones que Moodle había convertido en emoticonos (la 5.22 d y la 11.12) se han devuelto a su texto: `:(` y `(n)`.
> - En algunas preguntas del Tema 9 falta un trozo del enunciado (p. ej. «hereden de ?»): venía así del aula, porque se perdió el `<T>`.

## Índice

- [[#Tema 1 · Introducción a Kotlin]] · 50 preguntas
- [[#Tema 2 · Jerarquía de tipos en Kotlin]] · 50 preguntas
- [[#Tema 3 · Funciones en Kotlin]] · 51 preguntas
- [[#Tema 4 · Estructuras basicas de Kotlin]] · 51 preguntas
- [[#Tema 5 · Operaciones con tipos nullables en Kotlin]] · 50 preguntas
- [[#Tema 6 · POO en Kotlin I]] · 56 preguntas
- [[#Tema 7 · POO en Kotlin II]] · 51 preguntas
- [[#Tema 8 · POO en Kotlin III]] · 50 preguntas
- [[#Tema 9 · Genéricos]] · 40 preguntas
- [[#Tema 10 · Programación funcional en Kotlin]] · 30 preguntas
- [[#Tema 11 · Colecciones en Kotlin]] · 50 preguntas

---

## Preguntas (auto-test)

### Tema 1 · Introducción a Kotlin

Apuntes del tema: [[01 - Introduccion a Kotlin]]

> [!question] P1.1 · Inferencia de tipos
> Si se omite el tipo de dato al declarar una variable con inicialización (`val x = "Hola"`), ¿cómo determina el compilador el tipo de la variable?
> - a. Convirtiendo la variable en un puntero genérico sin tipo.
> - b. Asignando dinámicamente el tipo `Any` en tiempo de ejecución.
> - c. Mediante inferencia de tipos a partir del valor asignado durante la inicialización.
> - d. Rechazando la declaración hasta que el usuario especifique el tipo con dos puntos.

> [!success]- Respuesta
>
> - c. ✅ Mediante inferencia de tipos a partir del valor asignado durante la inicialización.
>
> *Por qué:* el compilador deduce el tipo (`String`) del valor con el que se inicializa. No hay punteros genéricos (a), el tipo no se decide en ejecución ni es `Any` (b), y no hace falta escribir `: String` (d). [[01 - Introduccion a Kotlin#5.3 Inferencia de tipos|Ver 5.3 · Inferencia de tipos]]

> [!question] P1.2 · Proyectos Java antiguos
> ¿Qué sucede con proyectos antiguos de Java si una empresa decide comenzar a adoptar Kotlin?
> - a. Kotlin solo se puede utilizar en proyectos completamente nuevos sin código previo.
> - b. Es obligatorio reescribir todo el código Java a Kotlin antes de poder compilar.
> - c. Los archivos Java deben compilarse en un módulo separado e inaccesible desde Kotlin.
> - d. Se pueden mezclar archivos Java y Kotlin en el mismo proyecto y realizar una migración progresiva.

> [!success]- Respuesta
>
> - d. ✅ Se pueden mezclar archivos Java y Kotlin en el mismo proyecto y realizar una migración progresiva.
>
> *Por qué:* Kotlin y Java conviven en el mismo proyecto y se puede migrar poco a poco. No hace falta reescribir nada (b) ni separar módulos (c), y no solo vale para proyectos nuevos (a). [[01 - Introduccion a Kotlin#1.3 Interoperabilidad con Java|Ver 1.3 · Interoperabilidad con Java]]

> [!question] P1.3 · main() de nivel superior
> ¿Cuál de las siguientes afirmaciones sobre la función `main()` en Kotlin es correcta?
> - a. Es obligatorio que reciba siempre un parámetro de tipo `Array<String>`.
> - b. Debe incluirse dentro de un objeto `companion` dentro de la clase `Main`.
> - c. Debe devolver un entero que indique el código de salida del programa.
> - d. Puede definirse fuera de cualquier clase como una función de nivel superior.

> [!success]- Respuesta
>
> - d. ✅ Puede definirse fuera de cualquier clase como una función de nivel superior.
>
> *Por qué:* en Kotlin `main()` es una función *top-level*: no va dentro de ninguna clase ni de un `companion` (b), el parámetro `args` es opcional (a) y devuelve `Unit`, no un entero (c). [[01 - Introduccion a Kotlin#3. La función main()|Ver 3 · La función main()]]

> [!question] P1.4 · Reasignar un val
> ¿Qué ocurre si se intenta reasignar un nuevo valor a una variable declarada con la palabra reservada `val`?
> - a. La variable cambia automáticamente su tipo a `var`.
> - b. Se produce un error de compilación.
> - c. Se lanza una excepción de tipo `NullPointerException` en tiempo de ejecución.
> - d. El valor se sobrescribe silenciosamente en tiempo de ejecución.

> [!success]- Respuesta
>
> - b. ✅ Se produce un error de compilación.
>
> *Por qué:* `val` es una referencia de solo lectura: reasignarla es un error **de compilación**, no de ejecución (c, d), y nunca se convierte en `var` (a). [[01 - Introduccion a Kotlin#5.1 Los dos grupos: val y var|Ver 5.1 · Los dos grupos: val y var]]

> [!question] P1.5 · Firmas válidas de main
> ¿Cuáles de las siguientes firmas de la función `main()` son ambas válidas en Kotlin?
> - a. `fun main(args: List<String>)` y `void main()`
> - b. `fun main(vararg args: String)` únicamente.
> - c. `fun main()` y `fun main(args: Array<String>)`
> - d. `public static void main(String[] args)` y `fun main()`

> [!success]- Respuesta
>
> - c. ✅ `fun main()` y `fun main(args: Array<String>)`
>
> *Por qué:* las dos formas válidas son `fun main()` y `fun main(args: Array<String>)`. `void` y `public static` son Java (a, d), y `List<String>` no sirve como parámetro de `main`. [[01 - Introduccion a Kotlin#3. La función main()|Ver 3 · La función main()]]

> [!question] P1.6 · El tipo es estático
> ¿Qué sucede al intentar ejecutar el código `var answer = 42; answer = "no answer"` en Kotlin?
> - a. Genera un error de compilación porque el tipo de la variable es estático e inferido como `Int`.
> - b. Compila correctamente porque `var` permite cambiar dinámicamente el tipo de dato.
> - c. Se ejecuta con éxito asignando `null` a la variable.
> - d. Se realiza una conversión implícita de `String` a `Int`.

> [!success]- Respuesta
>
> - a. ✅ Genera un error de compilación porque el tipo de la variable es estático e inferido como `Int`.
>
> *Por qué:* `answer` se infiere como `Int` y el tipo no cambia nunca: asignarle un `String` no compila. `var` permite cambiar el **valor**, no el tipo (b), y no hay conversiones implícitas (d). [[01 - Introduccion a Kotlin#5.6 El tipo es estático|Ver 5.6 · El tipo es estático]]

> [!question] P1.7 · IDEs para Kotlin
> ¿Cuál de los siguientes editores o IDEs NO está mencionado explícitamente en la fuente como opción para escribir código Kotlin?
> - a. Xcode.
> - b. VS Code.
> - c. Vim.
> - d. IntelliJ IDEA.

> [!success]- Respuesta
>
> - a. ✅ Xcode.
>
> *Por qué:* el apunte cita IntelliJ IDEA y otros editores como VS Code, Eclipse, Vim, Emacs o Sublime Text. Xcode (el IDE de Apple) no aparece. [[01 - Introduccion a Kotlin#2. IDEs|Ver 2 · IDEs]]

> [!question] P1.8 · Targets de compilación (FALSA)
> ¿Cuál de las siguientes afirmaciones sobre los entornos de compilación de Kotlin es FALSA?
> - a. Kotlin puede ser utilizado en proyectos multiplataforma para compartir código entre Android e iOS.
> - b. Kotlin/JS permite traducir código Kotlin a JavaScript.
> - c. Kotlin/Native compila el código a bytecode que requiere ser ejecutado dentro de una JVM.
> - d. Kotlin/JVM genera bytecode compatible con la máquina virtual de Java.

> [!success]- Respuesta
>
> - c. ✅ Kotlin/Native compila el código a bytecode que requiere ser ejecutado dentro de una JVM.
>
> *Por qué:* la falsa es la c: Kotlin/Native genera **código máquina nativo**, que se ejecuta sin JVM. Las otras tres son ciertas. [[01 - Introduccion a Kotlin#1.2 Compilación: los tres targets|Ver 1.2 · Compilación: los tres targets]]

> [!question] P1.9 · Leer varios enteros en una línea
> Si se desea leer varios números enteros ingresados en una única línea de consola separados por un espacio, ¿cuál de las siguientes expresiones es la correcta?
> - a. `readlnOrNull().splitToInt(' ')`
> - b. `readln().toIntList(' ')`
> - c. `readln().split(' ').map { it.toInt() }`
> - d. `readln().map { it.toInt() }`

> [!success]- Respuesta
>
> - c. ✅ `readln().split(' ').map { it.toInt() }`
>
> *Por qué:* `readln()` lee la línea, `split(' ')` la trocea por espacios y `map { it.toInt() }` convierte cada trozo. `splitToInt` y `toIntList` no existen (a, b), y `map` directamente sobre el `String` recorrería caracteres (d). [[01 - Introduccion a Kotlin#6.3 Varios valores en una línea: split()|Ver 6.3 · Varios valores en una línea: split()]]

> [!question] P1.10 · Lo que Kotlin no genera
> ¿A cuál de los siguientes objetivos de compilación NO puede ser traducido directamente el código fuente de Kotlin?
> - a. Código interpretable directo en la GPU sin compilación previa.
> - b. Código máquina nativo (Kotlin/Native).
> - c. Bytecode de la JVM (Kotlin/JVM).
> - d. JavaScript (Kotlin/JS).

> [!success]- Respuesta
>
> - a. ✅ Código interpretable directo en la GPU sin compilación previa.
>
> *Por qué:* los tres *targets* son JVM, JavaScript y nativo. No existe un «código interpretable en la GPU». [[01 - Introduccion a Kotlin#1.2 Compilación: los tres targets|Ver 1.2 · Compilación: los tres targets]]

> [!question] P1.11 · val sin inicializar en su línea
> ¿Es válido declarar una variable `val` sin inicializarla inmediatamente en su línea de declaración?
> - a. Sí, siempre que se inicialice en todas las ramas de control posibles antes de ser leída.
> - b. Solo si la variable es de tipo `String` o `Int`.
> - c. Sí, pero se convierte automáticamente en una variable `var`.
> - d. No, las variables `val` exigen un valor inicial en su declaración de forma estricta.

> [!success]- Respuesta
>
> - a. ✅ Sí, siempre que se inicialice en todas las ramas de control posibles antes de ser leída.
>
> *Por qué:* se puede declarar `val x: Int` y asignarlo después, siempre que el compilador vea que se asigna **una sola vez** en todas las ramas antes de leerlo. No depende del tipo (b) ni lo convierte en `var` (c). [[01 - Introduccion a Kotlin#5.4 Inicialización obligatoria|Ver 5.4 · Inicialización obligatoria]]

> [!question] P1.12 · Kotlin en backend
> En el desarrollo backend con Kotlin, ¿qué framework popular se destaca explícitamente en el documento?
> - a. Django.
> - b. Express.js.
> - c. Spring.
> - d. Ruby on Rails.

> [!success]- Respuesta
>
> - c. ✅ Spring.
>
> *Por qué:* el apunte destaca **Spring**. Django (Python), Express.js (JavaScript) y Rails (Ruby) son de otros lenguajes. [[01 - Introduccion a Kotlin#1.4 Dónde se usa Kotlin|Ver 1.4 · Dónde se usa Kotlin]]

> [!question] P1.13 · val leído sin asignar
> ¿Qué ocurre si se intenta compilar una variable declarada como `val` a la que no se le asigna ningún valor antes de su primera lectura?
> - a. La variable adopta el valor predeterminado `0` o `""` según su tipo.
> - b. El compilador marca un error de compilación indicando que la variable debe ser inicializada.
> - c. La variable se elimina automáticamente del programa compilado.
> - d. Se genera una advertencia (warning), pero el programa ejecuta imprimiendo `null`.

> [!success]- Respuesta
>
> - b. ✅ El compilador marca un error de compilación indicando que la variable debe ser inicializada.
>
> *Por qué:* leer una variable que no se ha inicializado es un error de compilación. Kotlin no pone valores por defecto a las locales (a, d). [[01 - Introduccion a Kotlin#5.4 Inicialización obligatoria|Ver 5.4 · Inicialización obligatoria]]

> [!question] P1.14 · Kotlin Foundation
> ¿Qué entidad u organización supervisa actualmente el lenguaje Kotlin junto con JetBrains?
> - a. La Kotlin Foundation.
> - b. Oracle Corporation.
> - c. Google LLC de forma exclusiva.
> - d. La Apache Software Foundation.

> [!success]- Respuesta
>
> - a. ✅ La Kotlin Foundation.
>
> *Por qué:* lo creó JetBrains y hoy lo supervisa junto a la **Kotlin Foundation**. No es de Oracle ni de Apache, ni solo de Google. [[01 - Introduccion a Kotlin#1.1 ¿Qué es Kotlin?|Ver 1.1 · ¿Qué es Kotlin?]]

> [!question] P1.15 · Multiplataforma
> ¿En qué consiste la característica `multiplataforma` de Kotlin según el documento introductorio?
> - a. Permite ejecutar código Java en cualquier navegador sin compilación.
> - b. Permite escribir código que puede compilarse y ejecutarse en múltiples plataformas como Android, iOS, Web y Backend.
> - c. Significa que Kotlin solo puede instalarse en sistemas operativos Linux.
> - d. Exige que el programador escriba código distinto para cada tipo de procesador manualmente.

> [!success]- Respuesta
>
> - b. ✅ Permite escribir código que puede compilarse y ejecutarse en múltiples plataformas como Android, iOS, Web y Backend.
>
> *Por qué:* el mismo código se compila para Android, iOS, web y backend. No va de ejecutar Java en el navegador (a), ni de Linux (c), ni de escribir código por procesador (d). [[01 - Introduccion a Kotlin#1.1 ¿Qué es Kotlin?|Ver 1.1 · ¿Qué es Kotlin?]]

> [!question] P1.16 · toDoubleOrNull()
> ¿Qué método de conversión devuelve `null` en lugar de lanzar una excepción si la cadena leída de consola no se puede convertir a `Double`?
> - a. `toDoubleOrNull()`
> - b. `toDouble()`
> - c. `tryToDouble()`
> - d. `toDoubleOrDefault()`

> [!success]- Respuesta
>
> - a. ✅ `toDoubleOrNull()`
>
> *Por qué:* las variantes `...OrNull()` devuelven `null` si no pueden convertir. `toDouble()` lanza excepción (b); `tryToDouble` y `toDoubleOrDefault` no existen. [[01 - Introduccion a Kotlin#6.1 readln() y compañía|Ver 6.1 · readln() y compañía]]

> [!question] P1.17 · val frente a final
> ¿Cuál es la diferencia sintáctica al declarar una referencia inmutable en Kotlin frente a la sintaxis equivalente en Java?
> - a. En Kotlin se usa la palabra reservada `const` para todas las variables locales inmutables.
> - b. No existe diferencia; ambos lenguajes usan la palabra `immutable`.
> - c. En Kotlin se utiliza la palabra reservada `val`, mientras que en Java se utiliza el modificador `final`.
> - d. En Java las referencias inmutables usan `static` y en Kotlin se usan siempre `var`.

> [!success]- Respuesta
>
> - c. ✅ En Kotlin se utiliza la palabra reservada `val`, mientras que en Java se utiliza el modificador `final`.
>
> *Por qué:* `val` equivale a una variable `final` de Java. `const` es solo para constantes de compilación (a), e `immutable` no existe en ninguno de los dos lenguajes (b). [[01 - Introduccion a Kotlin#5.1 Los dos grupos: val y var|Ver 5.1 · Los dos grupos: val y var]]

> [!question] P1.18 · Análisis de flujo
> ¿Por qué motivo un código como `val x: Int; if (condicion) { x = 1 } else { x = 2 }; println(x)` es completamente legal en Kotlin?
> - a. Porque las variables `val` se pueden reasignar tantas veces como sea necesario dentro de un bloque `if`.
> - b. Porque el tipo `Int` asigna automáticamente el valor `0` si falla la condición.
> - c. Porque `println()` inicializa automáticamente las variables no asignadas.
> - d. Porque el compilador realiza un análisis de flujo que garantiza que `x` se inicializa exactamente una vez antes de su lectura.

> [!success]- Respuesta
>
> - d. ✅ Porque el compilador realiza un análisis de flujo que garantiza que `x` se inicializa exactamente una vez antes de su lectura.
>
> *Por qué:* el compilador comprueba que `x` recibe valor exactamente una vez en cada rama antes de leerla. Un `val` no se reasigna (a) y no hay valores por defecto (b, c). [[01 - Introduccion a Kotlin#5.4 Inicialización obligatoria|Ver 5.4 · Inicialización obligatoria]]

> [!question] P1.19 · Ver el bytecode en Java
> ¿Qué ruta de menú debe seguirse en el IDE IntelliJ IDEA para inspeccionar el equivalente en Java del bytecode generado por Kotlin?
> - a. File > Export > Convert Kotlin to Java Source.
> - b. Build > Refactor > Reverse Engineer to Java.
> - c. View > Tool Windows > Java Structure Analyzer.
> - d. Tools > Kotlin > Show Kotlin Bytecode > Decompile.

> [!success]- Respuesta
>
> - d. ✅ Tools > Kotlin > Show Kotlin Bytecode > Decompile.
>
> *Por qué:* en IntelliJ: **Tools → Kotlin → Show Kotlin Bytecode → Decompile**. Las otras rutas no existen. [[01 - Introduccion a Kotlin#2. IDEs|Ver 2 · IDEs]]

> [!question] P1.20 · Varias sentencias con ;
> ¿Qué sucede si se ejecutan varias sentencias en la misma línea separándolas con punto y coma (`;`)?
> - a. El código es sintácticamente válido y compila, aunque no se recomienda por razones de legibilidad.
> - b. Las instrucciones se ejecutan en orden inverso.
> - c. El compilador ignora las instrucciones posteriores al primer punto y coma.
> - d. Se produce un error de sintaxis ya que el punto y coma está estrictamente prohibido en Kotlin.

> [!success]- Respuesta
>
> - a. ✅ El código es sintácticamente válido y compila, aunque no se recomienda por razones de legibilidad.
>
> *Por qué:* el `;` es opcional, pero vale para separar sentencias en una misma línea; compila, aunque se lee peor. No cambia el orden (b) ni se ignora nada (c), y no está prohibido (d). [[01 - Introduccion a Kotlin#5.2 Sin punto y coma|Ver 5.2 · Sin punto y coma]]

> [!question] P1.21 · Paradigmas de Kotlin
> ¿Cuáles de los siguientes paradigmas de programación son explícitamente respaldados por Kotlin según el documento?
> - a. Únicamente el paradigma orientado a objetos puro.
> - b. Programación estructurada, orientada a objetos y funcional.
> - c. Programación reactiva pura sin soporte para orientación a objetos.
> - d. Programación lógica y lógica difusa únicamente.

> [!success]- Respuesta
>
> - b. ✅ Programación estructurada, orientada a objetos y funcional.
>
> *Por qué:* Kotlin es multiparadigma: estructurado, orientado a objetos y funcional. [[01 - Introduccion a Kotlin#1.1 ¿Qué es Kotlin?|Ver 1.1 · ¿Qué es Kotlin?]]

> [!question] P1.22 · Bibliotecas Java desde Kotlin
> ¿Cuál de las siguientes afirmaciones sobre la interoperabilidad entre Kotlin/JVM y las bibliotecas Java es correcta?
> - a. Las bibliotecas de Java no son compatibles si utilizan procesamiento de anotaciones.
> - b. Se requiere compilar primero el proyecto en JavaScript para poder invocar bibliotecas Java.
> - c. Cualquier biblioteca de Java, incluidas las basadas en procesamiento de anotaciones, se puede usar en Kotlin/JVM.
> - d. Solo se pueden usar bibliotecas de Java que hayan sido reconvertidas previamente con la herramienta KEEP.

> [!success]- Respuesta
>
> - c. ✅ Cualquier biblioteca de Java, incluidas las basadas en procesamiento de anotaciones, se puede usar en Kotlin/JVM.
>
> *Por qué:* Kotlin/JVM puede usar **cualquier** biblioteca Java, también las de procesamiento de anotaciones. No hace falta pasar por JavaScript (b) ni por KEEP, que es el proceso de propuestas del lenguaje (d). [[01 - Introduccion a Kotlin#1.3 Interoperabilidad con Java|Ver 1.3 · Interoperabilidad con Java]]

> [!question] P1.23 · toDouble()
> ¿Qué método de conversión debe aplicarse sobre una cadena leída de consola para obtener un valor decimal de tipo `Double`?
> - a. `parseDouble()`
> - b. `toDouble()`
> - c. `toDecimal()`
> - d. `castToDouble()`

> [!success]- Respuesta
>
> - b. ✅ `toDouble()`
>
> *Por qué:* en Kotlin se convierte con `toDouble()` sobre el `String`. `parseDouble()` es de Java (`Double.parseDouble`), y `toDecimal` y `castToDouble` no existen. [[01 - Introduccion a Kotlin#6.1 readln() y compañía|Ver 6.1 · readln() y compañía]]

> [!question] P1.24 · El compilador, un 10% Java
> ¿Aproximadamente qué porcentaje del código fuente del compilador de Kotlin está escrito actualmente en Java?
> - a. Un 10%.
> - b. Un 50%.
> - c. Un 0%, ya que fue escrito desde cero enteramente en C++.
> - d. Un 85%.

> [!success]- Respuesta
>
> - a. ✅ Un 10%.
>
> *Por qué:* según el apunte, el compilador pasó de estar escrito íntegramente en Java a serlo solo en un 10%; el resto es Kotlin, no C++ (c). [[01 - Introduccion a Kotlin#1.3 Interoperabilidad con Java|Ver 1.3 · Interoperabilidad con Java]]

> [!question] P1.25 · println() sin argumentos
> ¿Qué ocurre si se omite el argumento en la llamada a la función `println()`?
> - a. Imprime la palabra `null`.
> - b. Imprime un salto de línea en la consola de salida.
> - c. Genera un error de compilación por falta de parámetros.
> - d. Lanza una excepción en tiempo de ejecución.

> [!success]- Respuesta
>
> - b. ✅ Imprime un salto de línea en la consola de salida.
>
> *Por qué:* `println()` sin nada escribe solo un salto de línea. No imprime `null` (a) ni da error (c, d). [[01 - Introduccion a Kotlin#4. Salida por consola|Ver 4 · Salida por consola]]

> [!question] P1.26 · toIntOrNull()
> ¿Qué método debe usarse si se desea intentar convertir un `String` a entero sin riesgo de que se lance una excepción si el texto no es numérico?
> - a. `toIntSafe()`
> - b. `convertToInt()`
> - c. `parseInteger()`
> - d. `toIntOrNull()`

> [!success]- Respuesta
>
> - d. ✅ `toIntOrNull()`
>
> *Por qué:* `toIntOrNull()` devuelve `null` si el texto no es un número, en vez de lanzar una excepción. Las demás no existen en Kotlin. [[01 - Introduccion a Kotlin#6.1 readln() y compañía|Ver 6.1 · readln() y compañía]]

> [!question] P1.27 · Kotlin Playground
> ¿Qué herramienta online oficial permite probar fragmentos de código Kotlin directamente en el navegador sin instalar nada?
> - a. KEEP Online Compiler.
> - b. IntelliJ Web Express.
> - c. Kotlin Playground.
> - d. Android Studio Web.

> [!success]- Respuesta
>
> - c. ✅ Kotlin Playground.
>
> *Por qué:* el **Kotlin Playground** (play.kotlinlang.org) ejecuta código en el navegador. Las otras opciones no existen; KEEP es otra cosa. [[01 - Introduccion a Kotlin#2. IDEs|Ver 2 · IDEs]]

> [!question] P1.28 · Inicializar antes de leer
> ¿Cuál es la regla fundamental respecto a la inicialización de variables en Kotlin antes de su uso?
> - a. Deben ser inicializadas forzosamente antes de cualquier instrucción que lea su valor.
> - b. Deben inicializarse obligatoriamente en la misma línea donde se declaran.
> - c. Las variables `var` se inicializan con cero y las `val` con `null`.
> - d. Se inicializan automáticamente con `null` si no se les asigna valor.

> [!success]- Respuesta
>
> - a. ✅ Deben ser inicializadas forzosamente antes de cualquier instrucción que lea su valor.
>
> *Por qué:* la regla es que una variable tiene que tener valor antes de leerla, no necesariamente en su misma línea (b). No hay valores por defecto (c, d). [[01 - Introduccion a Kotlin#5.4 Inicialización obligatoria|Ver 5.4 · Inicialización obligatoria]]

> [!question] P1.29 · Tipado estático
> ¿Cuál es la naturaleza del sistema de tipos de Kotlin según la clasificación formal de lenguajes?
> - a. Estáticamente tipado.
> - b. Tipado débil sin verificación.
> - c. No tipado.
> - d. Dinámicamente tipado.

> [!success]- Respuesta
>
> - a. ✅ Estáticamente tipado.
>
> *Por qué:* los tipos se comprueban **en compilación** y no cambian: Kotlin es estáticamente tipado (y fuerte). [[01 - Introduccion a Kotlin#5.6 El tipo es estático|Ver 5.6 · El tipo es estático]]

> [!question] P1.30 · Preferir val
> ¿Cuál es la recomendación general respecto a la elección entre declarar variables con `val` o con `var`?
> - a. Utilizar siempre `var` para tener la libertad de modificar los valores en el futuro.
> - b. Usar `var` dentro de funciones y `val` fuera de ellas exclusivamente.
> - c. Declarar las variables como referencias inmutables (`val`) siempre que sea posible.
> - d. Usar `val` solo para números enteros y `var` para cadenas de texto.

> [!success]- Respuesta
>
> - c. ✅ Declarar las variables como referencias inmutables (`val`) siempre que sea posible.
>
> *Por qué:* la recomendación es usar `val` siempre que se pueda y `var` solo cuando el valor tenga que cambiar. Así el código es más seguro y fácil de seguir. [[01 - Introduccion a Kotlin#5.1 Los dos grupos: val y var|Ver 5.1 · Los dos grupos: val y var]]

> [!question] P1.31 · Cuándo hace falta el ;
> ¿Cuándo es sintácticamente necesario utilizar el punto y coma (`;`) en Kotlin?
> - a. Al final de cada declaración de variable obligatoriamente.
> - b. Cuando se desea incluir más de una sentencia en la misma línea de código.
> - c. Para finalizar los bloques de código dentro de la función `main()`.
> - d. Al declarar funciones que no reciben argumentos.

> [!success]- Respuesta
>
> - b. ✅ Cuando se desea incluir más de una sentencia en la misma línea de código.
>
> *Por qué:* solo es necesario para poner varias sentencias en una línea. Al final de cada sentencia es opcional. [[01 - Introduccion a Kotlin#5.2 Sin punto y coma|Ver 5.2 · Sin punto y coma]]

> [!question] P1.32 · val answer: Int = 42
> ¿Cuál es la sintaxis correcta para declarar explícitamente una variable inmutable llamada `answer` de tipo entero con el valor 42?
> - a. `var Int answer = 42`
> - b. `val answer: Int = 42`
> - c. `val answer Int = 42`
> - d. `int answer = 42;`

> [!success]- Respuesta
>
> - b. ✅ `val answer: Int = 42`
>
> *Por qué:* la sintaxis es `val nombre: Tipo = valor`. En (a) y (c) el orden está mal, y (d) es Java. [[01 - Introduccion a Kotlin#5.1 Los dos grupos: val y var|Ver 5.1 · Los dos grupos: val y var]]

> [!question] P1.33 · Sin null implícito
> A diferencia de Java, ¿cómo maneja Kotlin la inicialización implícita de variables de tipo referencial declaradas a nivel local?
> - a. Les asigna un objeto vacío por defecto según su tipo.
> - b. Las inicializa automáticamente con el valor `null` por seguridad.
> - c. Lanza un error en tiempo de compilación si no se les asigna valor exactamente en la misma instrucción de declaración.
> - d. No son inicializadas implícitamente a `null`; deben inicializarse explícitamente antes de su lectura.

> [!success]- Respuesta
>
> - d. ✅ No son inicializadas implícitamente a `null`; deben inicializarse explícitamente antes de su lectura.
>
> *Por qué:* las variables locales no reciben `null` ni ningún valor por defecto: hay que darles valor antes de leerlas. Tampoco tiene que ser en la misma línea (c). [[01 - Introduccion a Kotlin#5.4 Inicialización obligatoria|Ver 5.4 · Inicialización obligatoria]]

> [!question] P1.34 · Cuándo omitir el tipo
> ¿Cuándo se recomienda omitir la especificación explícita del tipo al declarar una variable en Kotlin?
> - a. Solo cuando la variable sea declarada como `var` y no como `val`.
> - b. Únicamente cuando resulte completamente obvio cuál es el tipo inferido a partir del valor inicial.
> - c. Nunca; está prohibido por el compilador omitir el tipo.
> - d. Siempre en todos los casos para reducir el código escrito.

> [!success]- Respuesta
>
> - b. ✅ Únicamente cuando resulte completamente obvio cuál es el tipo inferido a partir del valor inicial.
>
> *Por qué:* se omite cuando el tipo es evidente por el valor inicial (`val name = "Ana"`). Si no queda claro, conviene escribirlo. No es obligatorio ni está prohibido (c, d). [[01 - Introduccion a Kotlin#5.3 Inferencia de tipos|Ver 5.3 · Inferencia de tipos]]

> [!question] P1.35 · NumberFormatException
> ¿Qué tipo de excepción se genera si `readln().toInt()` no puede convertir la entrada del usuario por contener letras?
> - a. `NullPointerException`
> - b. `ClassCastException`
> - c. Una excepción de formato numérico / conversión (como `NumberFormatException`).
> - d. `IndexOutOfBoundsException`

> [!success]- Respuesta
>
> - c. ✅ Una excepción de formato numérico / conversión (como `NumberFormatException`).
>
> *Por qué:* si el texto no es un número, `toInt()` lanza `NumberFormatException`. [[01 - Introduccion a Kotlin#6.1 readln() y compañía|Ver 6.1 · readln() y compañía]]

> [!question] P1.36 · Local sin inicializar
> ¿Cuál es la consecuencia de intentar usar una variable local que ha sido declarada pero no inicializada en ninguna rama de código previo a su lectura?
> - a. Se lee el valor `null` por defecto.
> - b. El compilador genera un error impidiendo la compilación.
> - c. Se obtiene un valor basurero aleatorio en memoria.
> - d. Se emite únicamente un aviso (warning) en la consola.

> [!success]- Respuesta
>
> - b. ✅ El compilador genera un error impidiendo la compilación.
>
> *Por qué:* leer una variable que no se ha inicializado no compila. No hay `null` por defecto (a), ni «basura» de memoria como en C (c), ni un simple aviso (d). [[01 - Introduccion a Kotlin#5.4 Inicialización obligatoria|Ver 5.4 · Inicialización obligatoria]]

> [!question] P1.37 · Reasignar un var
> Si se declara `var name = "Baldomero"` y posteriormente se ejecuta `name = "Germán"`, ¿cuál es el resultado?
> - a. Se produce un error de compilación porque las cadenas de texto son inmutables.
> - b. La variable actualiza su referencia al nuevo objeto `String` sin errores.
> - c. Se requiere llamar al método `.update()` para cambiar valores en variables `var`.
> - d. La variable cambia su nombre a `Germán`.

> [!success]- Respuesta
>
> - b. ✅ La variable actualiza su referencia al nuevo objeto `String` sin errores.
>
> *Por qué:* `var` permite cambiar a qué objeto apunta la variable: ahora `name` apunta al nuevo `String`. Que los `String` sean inmutables no impide reasignar la variable (a), y `.update()` no existe (c). [[01 - Introduccion a Kotlin#5.1 Los dos grupos: val y var|Ver 5.1 · Los dos grupos: val y var]]

> [!question] P1.38 · "abc".toInt()
> ¿Qué ocurre si un usuario introduce el texto `"abc"` cuando el programa ejecuta `readln().toInt()`?
> - a. El método devuelve el valor `0` por defecto.
> - b. La función retorna `null` de forma segura.
> - c. La cadena se convierte al código ASCII del primer carácter.
> - d. Se lanza una excepción debido a que la cadena no se puede convertir a un número entero.

> [!success]- Respuesta
>
> - d. ✅ Se lanza una excepción debido a que la cadena no se puede convertir a un número entero.
>
> *Por qué:* `"abc"` no se puede convertir, así que `toInt()` lanza una excepción (`NumberFormatException`). No devuelve `0` (a); el que devolvería `null` es `toIntOrNull()` (b). [[01 - Introduccion a Kotlin#6.1 readln() y compañía|Ver 6.1 · readln() y compañía]]

> [!question] P1.39 · Código abierto
> De acuerdo con el documento, ¿cuál es el estado de licenciamiento y desarrollo del código fuente del compilador de Kotlin?
> - a. Es de código abierto y está disponible libremente para su modificación y redistribución.
> - b. Es de uso gratuito pero está prohibido modificar o redistribuir su compilador.
> - c. Es de código cerrado gestionado exclusivamente bajo licencia comercial de Google.
> - d. Es un software propietario de código cerrado de JetBrains.

> [!success]- Respuesta
>
> - a. ✅ Es de código abierto y está disponible libremente para su modificación y redistribución.
>
> *Por qué:* Kotlin es open source (licencia Apache 2): se puede modificar y redistribuir. [[01 - Introduccion a Kotlin#1.1 ¿Qué es Kotlin?|Ver 1.1 · ¿Qué es Kotlin?]]

> [!question] P1.40 · Tipo inferido String
> En una declaración como `val question = "¿De qué color es el caballo blanco de Santiago?"`, ¿cuál es el tipo de dato inferido para `question`?
> - a. `String`
> - b. `Char`
> - c. `Any`
> - d. `Text`

> [!success]- Respuesta
>
> - a. ✅ `String`
>
> *Por qué:* un literal entre comillas dobles es un `String`. `Char` va entre comillas simples (b), y `Text` no existe (d). [[01 - Introduccion a Kotlin#5.3 Inferencia de tipos|Ver 5.3 · Inferencia de tipos]]

> [!question] P1.41 · print frente a println
> ¿En qué se diferencian fundamentalmente las funciones `print()` y `println()` en Kotlin?
> - a. `print()` solo acepta cadenas de texto, mientras que `println()` acepta cualquier tipo básico.
> - b. `print()` requiere el uso explícito de punto y coma al final de la llamada.
> - c. `println()` agrega automáticamente un salto de línea al final del contenido impreso, mientras que `print()` no.
> - d. `println()` escribe en la consola de errores estándar y `print()` en la salida estándar.

> [!success]- Respuesta
>
> - c. ✅ `println()` agrega automáticamente un salto de línea al final del contenido impreso, mientras que `print()` no.
>
> *Por qué:* los dos escriben en la salida estándar; `println()` añade además un salto de línea al final. Los dos aceptan cualquier tipo (a), y ninguno escribe en la salida de errores (d). [[01 - Introduccion a Kotlin#4. Salida por consola|Ver 4 · Salida por consola]]

> [!question] P1.42 · Jetpack Compose
> ¿Qué tecnología permite escribir código en Kotlin para crear interfaces de usuario nativas en Android, iOS, escritorio y web?
> - a. KEEP UI.
> - b. Kotlin Playground.
> - c. Android Studio SDK.
> - d. Jetpack Compose.

> [!success]- Respuesta
>
> - d. ✅ Jetpack Compose.
>
> *Por qué:* **Compose** (Compose Multiplatform fuera de Android) es el *toolkit* declarativo de interfaces. Playground es para probar código (b) y KEEP es para propuestas (a). [[01 - Introduccion a Kotlin#1.4 Dónde se usa Kotlin|Ver 1.4 · Dónde se usa Kotlin]]

> [!question] P1.43 · readln()
> ¿Qué función de lectura de consola se debe emplear para obtener una cadena y lanzar una excepción en caso de error o fin de flujo?
> - a. `readLine()`
> - b. `readln()`
> - c. `readlnOrNull()`
> - d. `getConsoleLine()`

> [!success]- Respuesta
>
> - b. ✅ `readln()`
>
> *Por qué:* `readln()` devuelve un `String` y lanza excepción si llega al final de la entrada. `readlnOrNull()` devuelve `null` en ese caso (c); `readLine()` es la versión antigua, que devuelve `String?` (a). [[01 - Introduccion a Kotlin#6.1 readln() y compañía|Ver 6.1 · readln() y compañía]]

> [!question] P1.44 · Papel de map
> En la instrucción `readln().split(' ').map { it.toInt() }`, ¿qué papel desempeña la función `map { it.toInt() }`?
> - a. Ordenar la lista de números enteros de menor a mayor.
> - b. Transformar cada elemento `String` de la lista resultante de `split` en un valor de tipo `Int`.
> - c. Agrupar las entradas en un mapa clave-valor.
> - d. Filtrar los elementos que no se puedan convertir a enteros.

> [!success]- Respuesta
>
> - b. ✅ Transformar cada elemento `String` de la lista resultante de `split` en un valor de tipo `Int`.
>
> *Por qué:* `map` transforma cada elemento de la lista: cada `String` que sale del `split` pasa a ser un `Int`. No ordena (a), no crea un `Map` (c) y no filtra (d). [[01 - Introduccion a Kotlin#6.3 Varios valores en una línea: split()|Ver 6.3 · Varios valores en una línea: split()]]

> [!question] P1.45 · KEEP
> ¿Cuál es el propósito del procedimiento denominado KEEP en el ecosistema de Kotlin?
> - a. Permitir a la comunidad examinar y discutir propuestas oficiales de modificación de diseño del lenguaje.
> - b. Servir como el entorno de ejecución ligero para compilar Kotlin a JavaScript.
> - c. Gestionar el proceso automático de conversión de proyectos Java a Kotlin.
> - d. Garantizar la compatibilidad exclusiva de Kotlin con el framework Spring.

> [!success]- Respuesta
>
> - a. ✅ Permitir a la comunidad examinar y discutir propuestas oficiales de modificación de diseño del lenguaje.
>
> *Por qué:* **KEEP** (*Kotlin Evolution and Enhancement Process*) es el proceso público para discutir las propuestas de cambios en el lenguaje. [[01 - Introduccion a Kotlin#1.1 ¿Qué es Kotlin?|Ver 1.1 · ¿Qué es Kotlin?]]

> [!question] P1.46 · val protege la referencia
> Dada la declaración `val languages = arrayListOf("Java")`, ¿es válida la instrucción `languages.add("Kotlin")`?
> - a. Solo si se añade un punto y coma al final de la instrucción `add`.
> - b. No, porque `val` impide cualquier modificación en el objeto referenciado.
> - c. No, se requiere cambiar la declaración a `var languages` para poder agregar elementos.
> - d. Sí, porque la referencia `languages` es inmutable, pero el objeto lista al que apunta es mutable.

> [!success]- Respuesta
>
> - d. ✅ Sí, porque la referencia `languages` es inmutable, pero el objeto lista al que apunta es mutable.
>
> *Por qué:* `val` impide **reasignar** la variable, pero el objeto al que apunta (un `ArrayList`) sigue siendo mutable, así que `add` funciona sin cambiar a `var` (c). [[01 - Introduccion a Kotlin#5.5 val protege la referencia, no el objeto|Ver 5.5 · val protege la referencia, no el objeto]]

> [!question] P1.47 · readlnOrNull()
> ¿Qué función de lectura desde consola devuelve una cadena o el valor `null` si no es posible leer la línea?
> - a. `readString()`
> - b. `readlnOrNull()`
> - c. `inputLine()`
> - d. `readln()`

> [!success]- Respuesta
>
> - b. ✅ `readlnOrNull()`
>
> *Por qué:* `readlnOrNull()` devuelve `String?`: `null` si no puede leer. `readln()` lanzaría una excepción (d). [[01 - Introduccion a Kotlin#6.1 readln() y compañía|Ver 6.1 · readln() y compañía]]

> [!question] P1.48 · suspend desde Java
> ¿Qué característica de Kotlin/JVM NO está disponible de forma directa para ser consumida desde código escrito en Java?
> - a. Las suspend functions.
> - b. Las funciones que devuelven tipos de datos básicos como Int.
> - c. El uso de bibliotecas basadas en procesamiento de anotaciones de Java.
> - d. Las clases que implementan interfaces de la biblioteca estándar.

> [!success]- Respuesta
>
> - a. ✅ Las suspend functions.
>
> *Por qué:* las funciones `suspend` (corrutinas) no se pueden llamar directamente desde Java porque llevan un parámetro oculto `Continuation`. El resto sí se usa sin problemas. [[01 - Introduccion a Kotlin#1.3 Interoperabilidad con Java|Ver 1.3 · Interoperabilidad con Java]]

> [!question] P1.49 · main sin clase
> En el contexto de la ejecución de programas en Kotlin, ¿cuál de los siguientes elementos NO es obligatorio?
> - a. Inicializar las variables locales antes de que se lea su valor.
> - b. Respetar la verificación de tipos estática.
> - c. Encerrar la función `main()` dentro de una estructura de clase.
> - d. Compilar el código fuente para generar el artefacto de ejecución deseado.

> [!success]- Respuesta
>
> - c. ✅ Encerrar la función `main()` dentro de una estructura de clase.
>
> *Por qué:* en Kotlin `main` **no** necesita estar dentro de una clase. Lo demás sí es obligatorio: inicializar antes de leer, respetar los tipos y compilar. [[01 - Introduccion a Kotlin#3. La función main()|Ver 3 · La función main()]]

> [!question] P1.50 · Papel de split(' ')
> En la expresión `val numbers: List<Int> = readln().split(' ').map { it.toInt() }`, ¿cuál es la función del método `split(' ')`?
> - a. Filtrar únicamente los caracteres que sean dígitos.
> - b. Convertir directamente la línea ingresada en una lista de números enteros.
> - c. Eliminar los espacios en blanco iniciales y finales de la entrada.
> - d. Dividir la cadena leída en una lista de subcadenas utilizando el espacio como delimitador.

> [!success]- Respuesta
>
> - d. ✅ Dividir la cadena leída en una lista de subcadenas utilizando el espacio como delimitador.
>
> *Por qué:* `split(' ')` parte la cadena por cada espacio y devuelve una `List<String>`. La conversión a `Int` la hace después `map` (b), y quitar espacios de los extremos es cosa de `trim()` (c). [[01 - Introduccion a Kotlin#6.3 Varios valores en una línea: split()|Ver 6.3 · Varios valores en una línea: split()]]

### Tema 2 · Jerarquía de tipos en Kotlin

Apuntes del tema: [[02 - Jerarquia de tipos]]

> [!question] P2.1 · Liskov y nullables
> Atendiendo al principio de sustitución de Liskov, ¿cuál de las siguientes relaciones de subtipado entre tipos nullables y no nullables es CORRECTA?
> - a. `Any?` es un subtipo de `Any`.
> - b. `Int` es un subtipo directo de `Long`.
> - c. El tipo no-nullable `String` es un subtipo del tipo nullable `String?`.
> - d. El tipo `String?` es un subtipo del tipo `String`.

> [!success]- Respuesta
>
> - c. ✅ El tipo no-nullable `String` es un subtipo del tipo nullable `String?`.
>
> *Por qué:* un `String` puede ir donde se espera un `String?` (cualquier valor no nulo es un valor válido de `String?`), así que `String` es subtipo de `String?`. Al revés no (d, a), e `Int` no es subtipo de `Long` (b). [[02 - Jerarquia de tipos#8. Tipos nullables|Ver 8 · Tipos nullables]]

> [!question] P2.2 · .. frente a ..\<
> ¿Qué diferencia existe entre las expresiones de rango `a..b` y `a..<b` en Kotlin?
> - a. `a..b` produce una progresión decreciente, mientras que `a..<b` produce una progresión creciente.
> - b. `a..b` crea un rango cerrado que incluye ambos extremos, mientras que `a..<b` crea un rango con límite derecho abierto.
> - c. `a..b` solo funciona con caracteres, mientras que `a..<b` solo funciona con enteros.
> - d. `a..b` crea un rango con el extremo derecho abierto, mientras que `a..<b` crea un rango cerrado.

> [!success]- Respuesta
>
> - b. ✅ `a..b` crea un rango cerrado que incluye ambos extremos, mientras que `a..<b` crea un rango con límite derecho abierto.
>
> *Por qué:* `a..b` es cerrado (incluye `b`) y `a..<b` deja fuera el extremo derecho. Los dos son crecientes (para bajar se usa `downTo`) y sirven para cualquier tipo comparable. [[02 - Jerarquia de tipos#4. Rangos y progresiones|Ver 4 · Rangos y progresiones]]

> [!question] P2.3 · Interpolación \$\$
> A partir de Kotlin 2.2.0, ¿qué prefijo sintáctico permite definir interpolaciones con `$$` para usar el símbolo `$` sin escapar en plantillas de cadena?
> - a. `$$""" ... """`
> - b. `f""" ... """`
> - c. `raw""" ... """`
> - d. `s""" ... """`

> [!success]- Respuesta
>
> - a. ✅ `$$""" ... """`
>
> *Por qué:* desde Kotlin 2.2.0, poner `$$` delante de la cadena hace que `$` sea un carácter normal, y se interpola con `$$`. Los prefijos `f`, `raw` y `s` no existen en Kotlin. [[02 - Jerarquia de tipos#6. Strings|Ver 6 · Strings]]

> [!question] P2.4 · if con un entero
> ¿Qué sucede en Kotlin si se intenta evaluar un entero con valor `0` directamente dentro de una instrucción `if`?
> - a. Se produce un error de compilación porque el tipo `Boolean` no es intercambiable con tipos enteros.
> - b. El compilador aplica _smart cast_ del entero a tipo `Boolean` de forma transparente.
> - c. Se evalúa como `true` al ser un número distinto de nulo.
> - d. Se evalúa implícitamente como `false`, imitando el comportamiento de C o C++.

> [!success]- Respuesta
>
> - a. ✅ Se produce un error de compilación porque el tipo `Boolean` no es intercambiable con tipos enteros.
>
> *Por qué:* la condición de un `if` tiene que ser `Boolean`, y `Int` no se convierte a `Boolean`: no compila. No es como C (d), y no hay *smart cast* de números a booleanos (b). [[02 - Jerarquia de tipos#5. Booleanos|Ver 5 · Booleanos]]

> [!question] P2.5 · Boxing hacia Any
> ¿Qué ocurre internamente cuando se asigna un literal primitivo entero como `42` a una variable declarada con el tipo explícito `Any`?
> - a. Genera un error de compilación debido a la incompatibilidad entre `Int` y `Any`.
> - b. El compilador fuerza la conversión del número a su representación en `String`.
> - c. Se ejecuta automáticamente una operación de empaquetado (_boxing_) del valor primitivo hacia su objeto wrapper de la JVM.
> - d. El tipo de la variable se transforma automáticamente en `Nothing`.

> [!success]- Respuesta
>
> - c. ✅ Se ejecuta automáticamente una operación de empaquetado (_boxing_) del valor primitivo hacia su objeto wrapper de la JVM.
>
> *Por qué:* `Any` es un tipo referencial, así que el `int` primitivo se empaqueta (*boxing*) en un `java.lang.Integer`. Es válido porque `Int` es subtipo de `Any` (a), y no se convierte a `String` (b). [[02 - Jerarquia de tipos#9. Los tipos Any y Any?|Ver 9 · Los tipos Any y Any?]]

> [!question] P2.6 · rangeTo
> ¿Cuál es el resultado directo de llamar al método `1.rangeTo(3)` sobre un número entero en Kotlin?
> - a. Crea una instancia de `IntRange` correspondiente al rango cerrado `1..3`.
> - b. Devuelve un rango semiabierto que excluye el número 3.
> - c. Provoca un error de compilación al invocar métodos sobre literales primitivos.
> - d. Genera una colección `List<Int>` con tres elementos.

> [!success]- Respuesta
>
> - a. ✅ Crea una instancia de `IntRange` correspondiente al rango cerrado `1..3`.
>
> *Por qué:* `1.rangeTo(3)` es exactamente lo que hay detrás de `1..3`: un `IntRange` cerrado. No es una `List` (d), y sí se pueden llamar métodos sobre literales (c). [[02 - Jerarquia de tipos#4. Rangos y progresiones|Ver 4 · Rangos y progresiones]]

> [!question] P2.7 · Nullable sin valor
> Al declarar una variable de tipo nullable como `var b: String?`, ¿cuál es su valor inicial implícito si no se le asigna ninguno explícitamente?
> - a. Se le asigna una referencia vacía que falla solo al intentar escribir en ella.
> - b. Se inicializa automáticamente con el valor `null`.
> - c. Se inicializa automáticamente con una cadena vacía `""`.
> - d. No se inicializa implícitamente; debe asignársele un valor de forma explícita antes de poder ser leída.

> [!success]- Respuesta
>
> - d. ✅ No se inicializa implícitamente; debe asignársele un valor de forma explícita antes de poder ser leída.
>
> *Por qué:* declarar un tipo `String?` no le da `null` por defecto: una variable local tiene que inicializarse antes de leerla, sea o no nullable. [[02 - Jerarquia de tipos#8. Tipos nullables|Ver 8 · Tipos nullables]]

> [!question] P2.8 · IntArray frente a Array\<Int>
> ¿Cuál es la ventaja fundamental de emplear `IntArray` en lugar de `Array<Int>` en Kotlin?
> - a. `IntArray` se compila directamente al tipo primitivo `int[]` de la JVM, evitando el boxing y la sobrecarga de memoria.
> - b. `IntArray` implementa la interfaz `List<Int>` de manera nativa.
> - c. `IntArray` puede contener valores de tipo `Float` y `Double` mediante conversiones implícitas.
> - d. `IntArray` permite modificar su capacidad e incorporar elementos dinámicamente.

> [!success]- Respuesta
>
> - a. ✅ `IntArray` se compila directamente al tipo primitivo `int[]` de la JVM, evitando el boxing y la sobrecarga de memoria.
>
> *Por qué:* `IntArray` se compila a `int[]` de la JVM, sin *boxing*. Tiene tamaño fijo como cualquier array (d), solo guarda `Int` (c) y no implementa `List` (b). [[02 - Jerarquia de tipos#10. Arrays|Ver 10 · Arrays]]

> [!question] P2.9 · Int y el int primitivo
> ¿Cómo gestiona Kotlin internamente los tipos de datos básicos como `Int` para optimizar el rendimiento en tiempo de ejecución en la JVM?
> - a. Kotlin traduce `Int` al tipo primitivo `int` de la JVM siempre que es posible, realizando boxing/unboxing automático cuando se requiere un objeto.
> - b. Kotlin utiliza internamente un motor de ejecución propio que elimina la necesidad de tipos primitivos en la JVM.
> - c. `Int` siempre se compila como el objeto `java.lang.Integer` para mantener la homogeneidad del sistema de tipos.
> - d. Los tipos primitivos de la JVM se reemplazan por completo en Kotlin mediante estructuras envolventes inmutables sin sobrecarga.

> [!success]- Respuesta
>
> - a. ✅ Kotlin traduce `Int` al tipo primitivo `int` de la JVM siempre que es posible, realizando boxing/unboxing automático cuando se requiere un objeto.
>
> *Por qué:* el compilador usa el `int` primitivo siempre que puede y lo empaqueta en `Integer` solo cuando hace falta un objeto (nullable, genéricos). No siempre es `Integer` (c). [[02 - Jerarquia de tipos#1. Tipos básicos|Ver 1 · Tipos básicos]]

> [!question] P2.10 · Cuándo hay boxing
> ¿En qué situación de las siguientes Kotlin NO puede optimizar un tipo básico `Int` al tipo primitivo `int` de la JVM?
> - a. Cuando se utiliza dentro de una expresión aritmética directa entre enteros.
> - b. Cuando la variable es declarada de tipo `Int?` (nullable) o se utiliza como argumento de genéricos.
> - c. Cuando el valor asignado es un literal numérico de valor positivo.
> - d. Cuando la variable se declara como inmutable con la palabra reservada `val`.

> [!success]- Respuesta
>
> - b. ✅ Cuando la variable es declarada de tipo `Int?` (nullable) o se utiliza como argumento de genéricos.
>
> *Por qué:* `Int?` necesita poder valer `null` y los genéricos trabajan con objetos: en los dos casos se usa `java.lang.Integer`. Ni las operaciones (a), ni los literales (c), ni `val` (d) lo impiden. [[02 - Jerarquia de tipos#1. Tipos básicos|Ver 1 · Tipos básicos]]

> [!question] P2.11 · Number
> ¿De qué clase abstracta heredan directamente todos los tipos de números básicos (`Byte`, `Short`, `Int`, `Long`, `Float`, `Double`) en Kotlin?
> - a. `Number`
> - b. `Object`
> - c. `Numeric`
> - d. `AnyNumber`

> [!success]- Respuesta
>
> - a. ✅ `Number`
>
> *Por qué:* todos los numéricos heredan de la clase abstracta `Number`. `Object` es de Java, y `Numeric` y `AnyNumber` no existen. [[02 - Jerarquia de tipos#2. Tipos numéricos|Ver 2 · Tipos numéricos]]

> [!question] P2.12 · arrayOfNulls
> ¿Qué función factoría se debe utilizar para instanciar un array con un tamaño fijo relleno inicialmente con valores `null`?
> - a. `nullArrayOf(size)`
> - b. `Array.empty(size)`
> - c. `arrayOf()`
> - d. `arrayOfNulls<T>(size)`

> [!success]- Respuesta
>
> - d. ✅ `arrayOfNulls<T>(size)`
>
> *Por qué:* `arrayOfNulls<T>(size)` crea un `Array<T?>` de ese tamaño lleno de `null`. `arrayOf()` crea el array con los elementos que le pases (c). [[02 - Jerarquia de tipos#10. Arrays|Ver 10 · Arrays]]

> [!question] P2.13 · Tamaño fijo de un array
> ¿Qué sucede cuando se intenta alterar la capacidad de elementos de un array ya instanciado en Kotlin?
> - a. Se transforma implícitamente en un objeto de tipo `MutableList`.
> - b. Se lanza de inmediato un error de compilación por desbordamiento.
> - c. El array amplía su tamaño automáticamente en la memoria.
> - d. Los arrays en Kotlin mantienen un tamaño inalterable fijado desde el momento de su creación.

> [!success]- Respuesta
>
> - d. ✅ Los arrays en Kotlin mantienen un tamaño inalterable fijado desde el momento de su creación.
>
> *Por qué:* el tamaño de un array se fija al crearlo y no cambia. Para crecer hay que copiarlo (`copyOf`) o usar una `MutableList`. [[02 - Jerarquia de tipos#10. Arrays|Ver 10 · Arrays]]

> [!question] P2.14 · Array\<T>
> A diferencia de la sintaxis nativa de arrays de Java, ¿cómo se representa un array genérico común en Kotlin?
> - a. `ArrayList<T>`
> - b. `IntArray`
> - c. `Vector<T>`
> - d. `Array<T>`

> [!success]- Respuesta
>
> - d. ✅ `Array<T>`
>
> *Por qué:* en Kotlin los arrays son la clase genérica `Array<T>` (no hay sintaxis `T[]`). `IntArray` es el especializado para primitivos (b), y `ArrayList` y `Vector` son listas. [[02 - Jerarquia de tipos#10. Arrays|Ver 10 · Arrays]]

> [!question] P2.15 · 1 + "abc"
> Dada la concatenación de cadenas mediante el operador `+`, ¿cuál de las siguientes expresiones provocará un error de compilación?
> - a. `val s = "abc".plus(1)`
> - b. `val s = "abc" + true`
> - c. `val s = "abc" + 1`
> - d. `val s = 1 + "abc"`

> [!success]- Respuesta
>
> - d. ✅ `val s = 1 + "abc"`
>
> *Por qué:* `String.plus(Any?)` existe, así que `"abc" + 1`, `"abc" + true` y `"abc".plus(1)` compilan. Pero `Int.plus(String)` no existe, así que `1 + "abc"` da error. [[02 - Jerarquia de tipos#6. Strings|Ver 6 · Strings]]

> [!question] P2.16 · copyOf más grande
> Si se ejecuta `array.copyOf(newSize)` pasando un `newSize` superior al tamaño del array original, ¿cómo se rellenan las posiciones adicionales?
> - a. Lanzando una excepción por índice fuera de límites.
> - b. Duplicando de nuevo cíclicamente los elementos desde la primera posición.
> - c. Con ceros numéricos de manera predeterminada.
> - d. Con el valor `null`.

> [!success]- Respuesta
>
> - d. ✅ Con el valor `null`.
>
> *Por qué:* si el nuevo tamaño es mayor, las posiciones que sobran se rellenan con `null`, y por eso devuelve un array de tipo nullable. Los ceros son solo para `IntArray` y demás arrays primitivos. [[02 - Jerarquia de tipos#10. Arrays|Ver 10 · Arrays]]

> [!question] P2.17 · step en rangos flotantes
> ¿Por qué es muy recomendable especificar un argumento `step` al definir rangos con números de punto flotante (`ClosedFloatingPointRange`)?
> - a. Porque los valores flotantes se convierten implícitamente a enteros durante la iteración si se omite el paso.
> - b. Porque el compilador lanza un error sintáctico si no se incluye la cláusula `step`.
> - c. Porque al no existir un 'siguiente número' unívocamente definido en los reales, el iterador requiere del paso para avanzar correctamente.
> - d. Para evitar que el rango devuelva valores de precisión `Double`.

> [!success]- Respuesta
>
> - c. ✅ Porque al no existir un 'siguiente número' unívocamente definido en los reales, el iterador requiere del paso para avanzar correctamente.
>
> *Por qué:* entre dos reales no hay un «siguiente» número, así que para recorrer o progresar hace falta el paso. No hay conversión a entero (a). [[02 - Jerarquia de tipos#4. Rangos y progresiones|Ver 4 · Rangos y progresiones]]

> [!question] P2.18 · `A`.code
> ¿Cuál es el resultado de consultar la propiedad `c.code` sobre una variable `c` de tipo `Char` inicializada con el carácter `'A'`?
> - a. La cadena de texto `"A"`.
> - b. El número entero `65`.
> - c. Un error de compilación por ser `Char` incompatible con valores numéricos.
> - d. El valor booleano `true`.

> [!success]- Respuesta
>
> - b. ✅ El número entero `65`.
>
> *Por qué:* `code` da el valor Unicode del carácter como `Int`: `'A'.code == 65`. [[02 - Jerarquia de tipos#3. Caracteres|Ver 3 · Caracteres]]

> [!question] P2.19 · toIntArray()
> ¿Qué función de extensión permite transformar un objeto de tipo `Array<Int>` en un array primitivo `IntArray`?
> - a. `castToIntArray()`
> - b. `asIntArray()`
> - c. `toIntArray()`
> - d. `toPrimitiveArray()`

> [!success]- Respuesta
>
> - c. ✅ `toIntArray()`
>
> *Por qué:* `toIntArray()` convierte un `Array<Int>` en `IntArray` (de objetos a primitivos). Las demás no existen. [[02 - Jerarquia de tipos#10. Arrays|Ver 10 · Arrays]]

> [!question] P2.20 · Operador is
> ¿Qué operador se utiliza en Kotlin para verificar si un objeto pertenece a un tipo determinado en tiempo de ejecución?
> - a. `instanceOf`
> - b. `as`
> - c. `is`
> - d. `typeof`

> [!success]- Respuesta
>
> - c. ✅ `is`
>
> *Por qué:* `is` comprueba el tipo en ejecución (y hace *smart cast*). `as` es para hacer el cast (b); `instanceof` (a) y `typeof` (d) son de Java y JavaScript. [[02 - Jerarquia de tipos#11. Comprobación de tipo|Ver 11 · Comprobación de tipo]]

> [!question] P2.21 · Any frente a Object
> En comparación con la clase `java.lang.Object`, ¿cuál es la característica distintiva de la clase `Any` en Kotlin?
> - a. `Any` permite almacenar referencias nulas sin necesidad de declarar el tipo `Any?`.
> - b. `Any` contiene la totalidad de los métodos de `java.lang.Object`, incluyendo `wait()` y `notify()`.
> - c. `Any` es el supertipo de todos los tipos no nullables y únicamente declara los métodos `equals()`, `hashCode()` y `toString()`.
> - d. `Any` es una interfaz que debe ser implementada manualmente por las clases del usuario.

> [!success]- Respuesta
>
> - c. ✅ `Any` es el supertipo de todos los tipos no nullables y únicamente declara los métodos `equals()`, `hashCode()` y `toString()`.
>
> *Por qué:* `Any` es el supertipo de todos los no nullables y solo declara `equals()`, `hashCode()` y `toString()`. No tiene `wait()` ni `notify()` (b) ni admite `null` (a: para eso está `Any?`). [[02 - Jerarquia de tipos#9. Los tipos Any y Any?|Ver 9 · Los tipos Any y Any?]]

> [!question] P2.22 · Propiedad code
> ¿Qué propiedad de la clase `Char` permite acceder directamente a su valor numérico correspondiente en Unicode?
> - a. `code`
> - b. `toIntCode()`
> - c. `ascii`
> - d. `unicodeValue`

> [!success]- Respuesta
>
> - a. ✅ `code`
>
> *Por qué:* es la propiedad `code` (`Int`). El antiguo `toInt()` está obsoleto, y `ascii` y `unicodeValue` no existen. [[02 - Jerarquia de tipos#3. Caracteres|Ver 3 · Caracteres]]

> [!question] P2.23 · Char
> Respecto al tipo `Char` en Kotlin, ¿cuál de las siguientes afirmaciones es CORRECTA?
> - a. Hereda directamente de la clase abstracta `Number` junto con `Int` y `Double`.
> - b. Ocupa 2 bytes (16 bits) en memoria codificado en UTF-16 y no se trata directamente como un número.
> - c. Los literales de tipo `Char` se denotan entre comillas dobles (`"A"`).
> - d. Un `Char` puede compararse directamente con un valor numérico `Int` mediante el operador `==`.

> [!success]- Respuesta
>
> - b. ✅ Ocupa 2 bytes (16 bits) en memoria codificado en UTF-16 y no se trata directamente como un número.
>
> *Por qué:* `Char` ocupa 16 bits (UTF-16) y no es un número: no hereda de `Number` (a) ni se compara con un `Int` usando `==` (d). Sus literales van entre comillas simples (c). [[02 - Jerarquia de tipos#3. Caracteres|Ver 3 · Caracteres]]

> [!question] P2.24 · OpenEndRange
> ¿Cuál de las siguientes afirmaciones respecto a la interfaz `OpenEndRange<T>` es CORRECTA?
> - a. Está restringida para trabajar únicamente con valores del tipo `Char`.
> - b. Representa intervalos donde el extremo derecho o límite superior NO está incluido dentro del rango.
> - c. Representa únicamente rangos cerrados donde ambos límites están incluidos.
> - d. Es la interfaz principal requerida para utilizar la función infija `downTo`.

> [!success]- Respuesta
>
> - b. ✅ Representa intervalos donde el extremo derecho o límite superior NO está incluido dentro del rango.
>
> *Por qué:* `OpenEndRange<T>` es la interfaz de los rangos con el extremo superior excluido (`a..<b`). No es solo para `Char` (a), y `downTo` no la usa (d). [[02 - Jerarquia de tipos#4. Rangos y progresiones|Ver 4 · Rangos y progresiones]]

> [!question] P2.25 · Clase y tipo
> ¿Cuál es la relación teórica entre los conceptos de `clase` y `tipo` en Kotlin?
> - a. Una clase no genera ningún tipo hasta que se instancia explícitamente en el código.
> - b. Una clase define al menos un tipo, pero puede dar origen a múltiples tipos distintos (como `User` y `User?`, o versiones de clases genéricas).
> - c. Clase y tipo son exactamente la misma entidad sintáctica y conceptual.
> - d. Los tipos solo provienen de la definición de interfaces, mientras que las clases no generan tipos.

> [!success]- Respuesta
>
> - b. ✅ Una clase define al menos un tipo, pero puede dar origen a múltiples tipos distintos (como `User` y `User?`, o versiones de clases genéricas).
>
> *Por qué:* una clase define al menos un tipo, pero puede originar varios: `User` y `User?`, o `List<Int>` y `List<String>`. No son lo mismo (c). [[02 - Jerarquia de tipos#7. Tipo vs. clase|Ver 7 · Tipo vs. clase]]

> [!question] P2.26 · Sin conversiones implícitas
> ¿Cuál de las siguientes afirmaciones sobre la conversión de tipos numéricos en Kotlin es CORRECTA?
> - a. Kotlin convierte automáticamente un tipo numérico menor a uno mayor, como de `Int` a `Long`.
> - b. Los caracteres en Kotlin pueden asignarse directamente a variables de tipo `Int` debido a conversiones implícitas de código ASCII.
> - c. Kotlin no realiza conversiones implícitas entre tipos numéricos; los tipos más pequeños no son subtipos de los más grandes.
> - d. Los literales octales permiten realizar conversiones implícitas a tipos de punto flotante.

> [!success]- Respuesta
>
> - c. ✅ Kotlin no realiza conversiones implícitas entre tipos numéricos; los tipos más pequeños no son subtipos de los más grandes.
>
> *Por qué:* Kotlin no convierte solo entre numéricos: `Int` no es subtipo de `Long`, y hay que usar `toLong()`. Tampoco convierte `Char` a `Int` (b). [[02 - Jerarquia de tipos#2. Tipos numéricos|Ver 2 · Tipos numéricos]]

> [!question] P2.27 · 4 downTo 0 step 2
> ¿Cuál de las siguientes expresiones construye una progresión decreciente que incluye los valores 4, 2 y 0?
> - a. `4..0 step 2`
> - b. `0 downTo 4 step -2`
> - c. `4 until 0 step 2`
> - d. `4 downTo 0 step 2`

> [!success]- Respuesta
>
> - d. ✅ `4 downTo 0 step 2`
>
> *Por qué:* `downTo` hace progresiones decrecientes y `step 2` salta de dos en dos: 4, 2, 0. `4..0` está vacío (a), el `step` tiene que ser positivo (b) y `until` va hacia arriba (c). [[02 - Jerarquia de tipos#4. Rangos y progresiones|Ver 4 · Rangos y progresiones]]

> [!question] P2.28 · Sufijo f / F
> ¿Qué sufijos están permitidos para indicar explícitamente que un literal numérico real debe ser tratado como de tipo `Float`?
> - a. `d` o `D`
> - b. `f` o `F`
> - c. `m` o `M`
> - d. `L` o `l`

> [!success]- Respuesta
>
> - b. ✅ `f` o `F`
>
> *Por qué:* los literales `Float` llevan `f` o `F` (`2.5f`). `L` es de `Long` (d), y `d` y `m` no existen en Kotlin. [[02 - Jerarquia de tipos#2. Tipos numéricos|Ver 2 · Tipos numéricos]]

> [!question] P2.29 · \$ en raw strings antes de 2.2
> ¿Cómo se debe incluir el símbolo literal `$` dentro de una cadena de texto multilínea (`""" ... """`) en versiones anteriores a Kotlin 2.2?
> - a. Anteponiéndole una barra invertida de escape (`\$`).
> - b. Utilizando el código unicode `\u0024` directamente en el texto.
> - c. Cambiando las comillas triples por comillas simples triples.
> - d. Encerrándolo dentro de una expresión de plantilla como `${'$'}`.

> [!success]- Respuesta
>
> - d. ✅ Encerrándolo dentro de una expresión de plantilla como `${'$'}`.
>
> *Por qué:* las cadenas `"""` no procesan escapes, así que `\$` no funciona. Hay que usar la plantilla `${'$'}`. [[02 - Jerarquia de tipos#6. Strings|Ver 6 · Strings]]

> [!question] P2.30 · StringBuilder
> Si una plantilla de cadena incluye expresiones dinámicas evaluadas en tiempo de ejecución (ej. `"${user.name}"`), ¿qué clase utiliza el compilador internamente para construir el texto final de forma eficiente?
> - a. `java.util.Formatter`
> - b. `java.io.StringWriter`
> - c. `java.lang.StringBuilder`
> - d. `java.lang.String` concatenando mediante el operador `+` de manera repetida.

> [!success]- Respuesta
>
> - c. ✅ `java.lang.StringBuilder`
>
> *Por qué:* con partes que se calculan en ejecución, el compilador construye la cadena con `StringBuilder`, que es mucho más eficiente que concatenar con `+` (d). [[02 - Jerarquia de tipos#6. Strings|Ver 6 · Strings]]

> [!question] P2.31 · T : Any
> ¿Cómo se declara una función genérica para garantizar que el parámetro de tipo `T` solo acepte tipos NO nullables?
> - a. `fun <T !is null> process(item: T)`
> - b. `fun <T : NonNull> process(item: T)`
> - c. `fun <T : Nothing?> process(item: T)`
> - d. `fun <T : Any> process(item: T)`

> [!success]- Respuesta
>
> - d. ✅ `fun <T : Any> process(item: T)`
>
> *Por qué:* poner `Any` como límite superior (`<T : Any>`) excluye los tipos nullables. `NonNull` y `!is null` no existen (a, b), y `Nothing?` solo admitiría `null` (c). [[02 - Jerarquia de tipos#9. Los tipos Any y Any?|Ver 9 · Los tipos Any y Any?]]

> [!question] P2.32 · Límite por defecto Any?
> Si se define una función genérica como `fun <T> process(item: T)`, ¿cuál es el límite superior por defecto para el parámetro de tipo `T`?
> - a. `T : Any`
> - b. `T : Number`
> - c. `T : Nothing`
> - d. `T : Any?`

> [!success]- Respuesta
>
> - d. ✅ `T : Any?`
>
> *Por qué:* sin límite explícito, `T` puede ser cualquier tipo, también nullable: el límite implícito es `Any?`. [[02 - Jerarquia de tipos#9. Los tipos Any y Any?|Ver 9 · Los tipos Any y Any?]]

> [!question] P2.33 · Constructor de Array
> ¿Cuál es la firma básica del constructor de la clase `Array<T>` que permite inicializar sus elementos dinámicamente mediante una función lambda?
> - a. `Array(init: () -> T, size: Int)`
> - b. `Array(size: Int, init: (Int) -> T)`
> - c. `Array<T>(size: Int)`
> - d. `Array.create(size: Int, lambda: () -> T)`

> [!success]- Respuesta
>
> - b. ✅ `Array(size: Int, init: (Int) -> T)`
>
> *Por qué:* `Array(size: Int, init: (Int) -> T)`, por ejemplo `Array(5) { i -> i * i }`. La lambda recibe el índice. [[02 - Jerarquia de tipos#10. Arrays|Ver 10 · Arrays]]

> [!question] P2.34 · 1L + 3
> ¿Qué ocurre al ejecutar la operación `val x = 1L + 3` en Kotlin?
> - a. Genera un error de compilación por intentar sumar tipos numéricos distintos sin un cast explícito.
> - b. El resultado se infiere como tipo `Number` al no ser ambos operandos del mismo tipo exacto.
> - c. El valor `1L` se convierte implícitamente a `Int` antes de realizar la suma.
> - d. Se ejecuta el método `plus` sobrecargado de la clase `Long`, devolviendo un resultado de tipo `Long`.

> [!success]- Respuesta
>
> - d. ✅ Se ejecuta el método `plus` sobrecargado de la clase `Long`, devolviendo un resultado de tipo `Long`.
>
> *Por qué:* `Long` tiene un `plus(Int)` sobrecargado que devuelve `Long`. Es una sobrecarga, no una conversión implícita (c), así que no hay error (a) ni sale `Number` (b). [[02 - Jerarquia de tipos#2. Tipos numéricos|Ver 2 · Tipos numéricos]]

> [!question] P2.35 · && frente a and
> ¿Cuál es la diferencia fundamental entre los operadores lógicos `&&` / `||` y los métodos infijos `and` / `or` en el tipo `Boolean`?
> - a. `&&` y `||` utilizan evaluación en modo cortocircuito, mientras que `and` y `or` evalúan siempre ambos operandos.
> - b. `&&` y `||` operan a nivel de bits sobre enteros, mientras que `and` y `or` trabajan únicamente con valores booleanos.
> - c. `and` y `or` ejecutan evaluación en cortocircuito, a diferencia de los operadores `&&` y `||`.
> - d. No existe ninguna diferencia funcional; `and` y `or` son alias sintácticos exactos de `&&` y `||`.

> [!success]- Respuesta
>
> - a. ✅ `&&` y `||` utilizan evaluación en modo cortocircuito, mientras que `and` y `or` evalúan siempre ambos operandos.
>
> *Por qué:* `&&` y `||` son de cortocircuito; `and` y `or` son funciones infijas y evalúan siempre los dos lados. [[02 - Jerarquia de tipos#5. Booleanos|Ver 5 · Booleanos]]

> [!question] P2.36 · Restricción del nullable
> ¿Cuál de las siguientes restricciones impone el compilador sobre una variable declarada con un tipo nullable (por ejemplo `b: String?`)?
> - a. No se le puede reasignar un valor no nulo posteriormente a su declaración.
> - b. No se pueden invocar directamente sus métodos o propiedades sin realizar previa comprobación de nulidad o usar llamadas seguras.
> - c. No se puede pasar como argumento a ninguna función del programa.
> - d. Su tipo se convierte automáticamente a `Any` durante la compilación.

> [!success]- Respuesta
>
> - b. ✅ No se pueden invocar directamente sus métodos o propiedades sin realizar previa comprobación de nulidad o usar llamadas seguras.
>
> *Por qué:* sobre un `String?` no se puede llamar a `b.length` sin comprobar antes que no es `null` o usar `?.`. Sí se le puede asignar un valor y pasar como argumento (a, c). [[02 - Jerarquia de tipos#8. Tipos nullables|Ver 8 · Tipos nullables]]

> [!question] P2.37 · is frente a instanceof
> A diferencia del operador `instanceof` de Java, ¿qué ventaja ofrece el uso del operador `is` en Kotlin?
> - a. Convierte automáticamente cualquier variable en una cadena de texto.
> - b. Funciona de manera exclusiva dentro de las ramas de un bloque `when`.
> - c. Puede utilizarse con expresiones de cualquier tipo, dado que todos los tipos en Kotlin se tratan como referenciales dentro del lenguaje.
> - d. Permite modificar el objeto en la memoria heap de forma directa durante la comprobación.

> [!success]- Respuesta
>
> - c. ✅ Puede utilizarse con expresiones de cualquier tipo, dado que todos los tipos en Kotlin se tratan como referenciales dentro del lenguaje.
>
> *Por qué:* en Kotlin todos los tipos se tratan como referenciales, así que `is` funciona con cualquier expresión, también `Int`. Además hace *smart cast*. No es solo para `when` (b). [[02 - Jerarquia de tipos#11. Comprobación de tipo|Ver 11 · Comprobación de tipo]]

> [!question] P2.38 · Traducción de \=\=
> ¿Cómo traduce internamente el compilador de Kotlin la comparación estructural de cadenas `a == b`?
> - a. `a?.equals(b) ?: (b === null)`
> - b. `a === b`, comparando únicamente la identidad de referencias de memoria.
> - c. `a.equals(b)` de manera directa.
> - d. `a.compareTo(b) == 0`

> [!success]- Respuesta
>
> - a. ✅ `a?.equals(b) ?: (b === null)`
>
> *Por qué:* `a == b` se traduce a `a?.equals(b) ?: (b === null)`, que es una comparación estructural segura frente a nulos. `===` compara referencias (b). [[02 - Jerarquia de tipos#6. Strings|Ver 6 · Strings]]

> [!question] P2.39 · Double, 8 bytes
> ¿Cuántos bytes de almacenamiento en memoria ocupa una variable de tipo `Double` en Kotlin?
> - a. 4 bytes (32 bits)
> - b. 8 bytes (64 bits)
> - c. Es de tamaño variable según la cantidad de dígitos decimales que contenga.
> - d. 16 bytes (128 bits)

> [!success]- Respuesta
>
> - b. ✅ 8 bytes (64 bits)
>
> *Por qué:* `Double` ocupa 64 bits (8 bytes); `Float` ocupa 32 bits (a). [[02 - Jerarquia de tipos#2. Tipos numéricos|Ver 2 · Tipos numéricos]]

> [!question] P2.40 · Any?, la raíz
> ¿Cuál es la clase o tipo que actúa como la raíz absoluta de TODA la jerarquía de tipos en Kotlin?
> - a. `Nothing`
> - b. `Any?`
> - c. `Object`
> - d. `Any`

> [!success]- Respuesta
>
> - b. ✅ `Any?`
>
> *Por qué:* `Any?` es el supertipo de todo, nullables incluidos. `Any` es solo la raíz de los no nullables (d), y `Nothing` es el **subtipo** de todo (a). [[02 - Jerarquia de tipos#9. Los tipos Any y Any?|Ver 9 · Los tipos Any y Any?]]

> [!question] P2.41 · IntArray y Array\<Int>
> ¿Qué relación de herencia existe entre la clase `IntArray` y la clase parametrizada `Array<Int>`?
> - a. No existe ninguna relación de herencia entre ambas, aunque comparten un conjunto equivalente de métodos y propiedades.
> - b. Ambas heredan de la clase abstracta genérica `PrimitiveArray`.
> - c. `IntArray` hereda directamente de la clase `Array<Int>`.
> - d. `Array<Int>` implementa a `IntArray` como interfaz.

> [!success]- Respuesta
>
> - a. ✅ No existe ninguna relación de herencia entre ambas, aunque comparten un conjunto equivalente de métodos y propiedades.
>
> *Por qué:* no tienen relación de herencia: solo tienen métodos y propiedades parecidos. Hay que convertir uno en otro (`toIntArray()`, `toTypedArray()`). [[02 - Jerarquia de tipos#10. Arrays|Ver 10 · Arrays]]

> [!question] P2.42 · rangeUntil
> ¿A qué método se traduce internamente el uso de la sintaxis de rango semiabierto `1..<3`?
> - a. `1.openRange(3)`
> - b. `1.rangeTo(2)`
> - c. `1.rangeUntil(3)`
> - d. `1.until(3)`

> [!success]- Respuesta
>
> - c. ✅ `1.rangeUntil(3)`
>
> *Por qué:* `a..<b` se traduce a `a.rangeUntil(b)`. `until` es la función infija equivalente (d), pero el operador llama a `rangeUntil`. [[02 - Jerarquia de tipos#4. Rangos y progresiones|Ver 4 · Rangos y progresiones]]

> [!question] P2.43 · Escapes en """
> ¿Qué comportamiento caracteriza el tratamiento de las secuencias de escape dentro de las cadenas multilínea (`""" ... """`)?
> - a. Transforman los saltos de línea automáticamente en espacios simples.
> - b. Son modificables carácter a carácter en tiempo de ejecución.
> - c. No interpretan las secuencias de escape tradicionales como `\n` o `\t`, tomándolas como caracteres literales.
> - d. Se compilan como un `Array<Char>` en lugar de `java.lang.String`.

> [!success]- Respuesta
>
> - c. ✅ No interpretan las secuencias de escape tradicionales como `\n` o `\t`, tomándolas como caracteres literales.
>
> *Por qué:* en las cadenas multilínea, `\n` o `\t` se quedan tal cual, como caracteres literales. Son `String` normales e inmutables (b, d). [[02 - Jerarquia de tipos#6. Strings|Ver 6 · Strings]]

> [!question] P2.44 · Literal único en compilación
> Cuando una plantilla de cadena contiene exclusivamente variables o partes conocidas estáticamente en tiempo de compilación, ¿cómo optimiza el compilador de Kotlin el resultado?
> - a. Fuerza la evaluación diferida mediante una función lambda.
> - b. Construye una matriz de caracteres estáticos de solo lectura.
> - c. La traduce directamente a un único literal de cadena en el bytecode aprovechando el string pool.
> - d. Instancia un `StringBuilder` precalculado en cada llamada.

> [!success]- Respuesta
>
> - c. ✅ La traduce directamente a un único literal de cadena en el bytecode aprovechando el string pool.
>
> *Por qué:* si todo se conoce al compilar, el compilador genera **un único literal**, que se guarda en el *string pool*. [[02 - Jerarquia de tipos#6. Strings|Ver 6 · Strings]]

> [!question] P2.45 · Array es invariante
> ¿Cómo se comporta la clase `Array<T>` en Kotlin con respecto a la varianza de sus tipos de elementos?
> - a. Es dinámicamente tipada; su jerarquía cambia según la ejecución.
> - b. Es covariante; por lo tanto, `Array<String>` se considera un subtipo de `Array<Any>`.
> - c. Es contravariante; por lo tanto, `Array<Any>` se considera un subtipo de `Array<String>`.
> - d. Es invariante; por lo tanto, `Array<Dog>` NO es un subtipo de `Array<Animal>` aunque `Dog` sea subtipo de `Animal`.

> [!success]- Respuesta
>
> - d. ✅ Es invariante; por lo tanto, `Array<Dog>` NO es un subtipo de `Array<Animal>` aunque `Dog` sea subtipo de `Animal`.
>
> *Por qué:* `Array<Dog>` no es subtipo de `Array<Animal>`: si lo fuera, se podría meter un `Cat` en un array de perros. No es covariante (b) ni contravariante (c). [[02 - Jerarquia de tipos#10. Arrays|Ver 10 · Arrays]]

> [!question] P2.46 · in → contains
> Al ejecutar una verificación como `x in progresion`, ¿qué método de la progresión se invoca internamente?
> - a. `progresion.matches(x)`
> - b. `progresion.includes(x)`
> - c. `progresion.contains(x)`
> - d. `progresion.has(x)`

> [!success]- Respuesta
>
> - c. ✅ `progresion.contains(x)`
>
> *Por qué:* `x in r` se traduce a `r.contains(x)`, el operador del convenio `in`. [[02 - Jerarquia de tipos#4. Rangos y progresiones|Ver 4 · Rangos y progresiones]]

> [!question] P2.47 · copyOf con lambda
> A partir de Kotlin 2.2, la función sobrecargada `array.copyOf(newSize, lambda)` permite pasar una función inicializadora. ¿Cuál es su comportamiento?
> - a. Ejecuta la lambda únicamente para inicializar las posiciones adicionales del nuevo array que exceden el tamaño del original.
> - b. Aplica la transformación enviada sobre la totalidad de los elementos copiados.
> - c. Filtra los elementos originales que cumplan con el predicado de la lambda.
> - d. Ordena el nuevo array utilizando la lambda como comparador.

> [!success]- Respuesta
>
> - a. ✅ Ejecuta la lambda únicamente para inicializar las posiciones adicionales del nuevo array que exceden el tamaño del original.
>
> *Por qué:* la lambda solo inicializa las posiciones **nuevas** (las que sobran respecto al original); las copiadas no se tocan. [[02 - Jerarquia de tipos#10. Arrays|Ver 10 · Arrays]]

> [!question] P2.48 · BigInteger y BigDecimal
> ¿Cuál es la principal diferencia entre `BigInteger` y `BigDecimal` en la plataforma Kotlin/JVM?
> - a. `BigInteger` es un subtipo directo de `Int`, mientras que `BigDecimal` hereda directamente de `Double`.
> - b. `BigInteger` soporta operaciones de punto flotante de precisión finita, mientras que `BigDecimal` tiene precisión infinita sin decimales.
> - c. `BigDecimal` solo se puede instanciar a través de literales especiales de Kotlin, mientras que `BigInteger` requiere constructores.
> - d. `BigInteger` representa números enteros de tamaño ilimitado, mientras que `BigDecimal` representa números con parte decimal de tamaño y precisión ilimitados.

> [!success]- Respuesta
>
> - d. ✅ `BigInteger` representa números enteros de tamaño ilimitado, mientras que `BigDecimal` representa números con parte decimal de tamaño y precisión ilimitados.
>
> *Por qué:* `BigInteger` es para enteros de tamaño ilimitado y `BigDecimal` para decimales de precisión ilimitada. No heredan de `Int` ni de `Double` (a), y se crean con constructores o factorías (c). [[02 - Jerarquia de tipos#2. Tipos numéricos|Ver 2 · Tipos numéricos]]

> [!question] P2.49 · copyOf()
> ¿Qué función se utiliza para generar un nuevo array duplicando el contenido parcial o total de otro array existente en Kotlin?
> - a. `array.sliceAll()`
> - b. `array.duplicate()`
> - c. `array.clone()`
> - d. `array.copyOf()`

> [!success]- Respuesta
>
> - d. ✅ `array.copyOf()`
>
> *Por qué:* `copyOf()` devuelve un array nuevo con una copia total, o parcial si le pasas un tamaño. Las demás no son la forma estándar de Kotlin. [[02 - Jerarquia de tipos#10. Arrays|Ver 10 · Arrays]]

> [!question] P2.50 · Literal grande → Long
> Si se declara la variable `val num = 12345678912345` sin especificar el tipo explícito, ¿qué tipo infiere el compilador de Kotlin?
> - a. `Number`, al ser la superclase abstracta para todos los tipos numéricos.
> - b. `Double`, para prevenir la pérdida de precisión en literales con muchas cifras.
> - c. `Long`, debido a que el valor del literal supera el rango máximo representable por un `Int` de 32 bits.
> - d. `Int`, realizando un truncamiento automático de los bits sobrantes.

> [!success]- Respuesta
>
> - c. ✅ `Long`, debido a que el valor del literal supera el rango máximo representable por un `Int` de 32 bits.
>
> *Por qué:* si el literal no cabe en un `Int` (32 bits), se infiere `Long` sin necesidad del sufijo `L`. Nunca se trunca (d) ni se pasa a `Double` (b). [[02 - Jerarquia de tipos#2. Tipos numéricos|Ver 2 · Tipos numéricos]]

### Tema 3 · Funciones en Kotlin

Apuntes del tema: [[03 - Funciones]]

> [!question] P3.1 · Requisitos de infix
> ¿Qué requisitos debe cumplir obligatoriamente una función para poder ser definida con el modificador `infix`?
> - a. Debe devolver obligatoriamente un valor de tipo `Boolean` o numérico.
> - b. Debe ser un método miembro o función de extensión, tener un único parámetro, y este no debe ser vararg ni tener valor por defecto.
> - c. Puede tener cualquier número de parámetros siempre que se invoque entre paréntesis.
> - d. Debe ser una `top-level function`, aceptar dos parámetros y retornar `Unit`.

> [!success]- Respuesta
>
> - b. ✅ Debe ser un método miembro o función de extensión, tener un único parámetro, y este no debe ser vararg ni tener valor por defecto.
>
> *Por qué:* una función `infix` tiene que ser miembro o de extensión (necesita un receptor) y tener **un único parámetro**, que no puede ser `vararg` ni tener valor por defecto. Puede devolver cualquier tipo (a). [[03 - Funciones#11. Notación infija (infix)|Ver 11 · Notación infija (infix)]]

> [!question] P3.2 · Retorno por defecto: Unit
> ¿Cuál es el tipo de retorno por defecto de una función en Kotlin cuando no se especifica de forma explícita en su declaración?
> - a. Nothing
> - b. void
> - c. Any?
> - d. Unit

> [!success]- Respuesta
>
> - d. ✅ Unit
>
> *Por qué:* si no se indica el tipo de retorno en una función con bloque, devuelve `Unit`. `void` no existe en Kotlin (b), y `Nothing` es para funciones que nunca terminan (a). [[03 - Funciones#3. El tipo Unit|Ver 3 · El tipo Unit]]

> [!question] P3.3 · Por qué «Unit»
> ¿Por qué se utiliza el nombre `Unit` en los lenguajes de programación funcional para denominar el tipo que indica ausencia de un valor devuelto significativo?
> - a. Porque exige que la función se ejecute dentro de una unidad de pruebas (unit test).
> - b. Porque agrupa a todos los tipos numéricos enteros en una sola unidad.
> - c. Porque hace referencia a un tipo que posee solo una única instancia (unidad).
> - d. Porque representa la unidad mínima de ejecución en la CPU.

> [!success]- Respuesta
>
> - c. ✅ Porque hace referencia a un tipo que posee solo una única instancia (unidad).
>
> *Por qué:* el nombre viene de que es un tipo con **una sola instancia**: `Unit` es un `object`. [[03 - Funciones#3. El tipo Unit|Ver 3 · El tipo Unit]]

> [!question] P3.4 · Defecto antes de obligatorio
> ¿Qué sucede si en una función se define un parámetro con valor por defecto ANTES de un parámetro que NO tiene valor por defecto?
> - a. Para omitir el primer parámetro en una llamada, se debe obligatoriamente usar el paso de argumentos con nombre para el parámetro posterior.
> - b. Los argumentos posicionales se asignarán de derecha a izquierda automáticamente.
> - c. El parámetro opcional inicial perderá su valor por defecto y pasará a ser obligatorio.
> - d. El código no compilará bajo ninguna circunstancia.

> [!success]- Respuesta
>
> - a. ✅ Para omitir el primer parámetro en una llamada, se debe obligatoriamente usar el paso de argumentos con nombre para el parámetro posterior.
>
> *Por qué:* compila, pero para saltarte el primero tienes que pasar el siguiente **por nombre**: `foo(baz = 1)`. El parámetro no pierde su valor por defecto (c), y no se asigna de derecha a izquierda (b). [[03 - Funciones#7. Argumentos por defecto|Ver 7 · Argumentos por defecto]]

> [!question] P3.5 · Lugar de Nothing
> ¿Cuál es la posición exacta del tipo `Nothing` dentro de la jerarquía de tipos de Kotlin?
> - a. Es un tipo directo equivalente a `Unit` pero sin heredar de `Any`.
> - b. Es un supertipo de `Int`, `String` y `Boolean`, pero no de las clases personalizadas.
> - c. Es la raíz de todos los tipos nullables, situándose por encima de `Any?`.
> - d. Es un subtipo de todos los tipos no nullables.

> [!success]- Respuesta
>
> - d. ✅ Es un subtipo de todos los tipos no nullables.
>
> *Por qué:* `Nothing` está en lo más bajo de la jerarquía: es subtipo de todos los tipos, así que se puede usar donde se espere cualquiera. La raíz es `Any?`, no `Nothing` (c). [[03 - Funciones#4. Los tipos Nothing y Nothing?|Ver 4 · Los tipos Nothing y Nothing?]]

> [!question] P3.6 · infix con this
> Si se llama a una función infija definida en la propia clase dentro de un método miembro sin especificar un receptor externo, ¿qué sintaxis es obligatoria para usar la notación infija?
> - a. Reemplazar el modificador `infix` por `super` en la llamada.
> - b. Omitir el receptor y colocar un punto al principio de la línea.
> - c. Utilizar comillas dobles alrededor del nombre de la función.
> - d. Especificar explícitamente `this` como receptor antes del nombre de la función.

> [!success]- Respuesta
>
> - d. ✅ Especificar explícitamente `this` como receptor antes del nombre de la función.
>
> *Por qué:* dentro de la clase hay que poner el receptor explícito: `this shl 2`. Sin `this` habría que llamarla de la forma normal, con paréntesis. [[03 - Funciones#11. Notación infija (infix)|Ver 11 · Notación infija (infix)]]

> [!question] P3.7 · Un solo vararg
> ¿Cuántos parámetros declarados con la palabra reservada `vararg` se permiten por función en Kotlin?
> - a. Solamente uno.
> - b. Un máximo de dos, siempre que uno sea de tipo `String` y otro de tipo `Int`.
> - c. Ilimitados, si se pasan exclusivamente utilizando argumentos con nombre.
> - d. Tantos como parámetros tenga la función.

> [!success]- Respuesta
>
> - a. ✅ Solamente uno.
>
> *Por qué:* cada función admite **un único** parámetro `vararg`. [[03 - Funciones#9. varargs|Ver 9 · varargs]]

> [!question] P3.8 · return en Unit
> ¿Qué sucede cuando se ejecuta una instrucción `return` sin especificar ningún valor dentro de una función cuyo tipo de retorno es `Unit`?
> - a. Se retorna la referencia especial `null`.
> - b. Se produce un error de compilación por falta de un argumento en `return`.
> - c. Se evalúa la función a `Nothing` en tiempo de ejecución.
> - d. Se retorna implícitamente el objeto singleton `Unit`

> [!success]- Respuesta
>
> - d. ✅ Se retorna implícitamente el objeto singleton `Unit`
>
> *Por qué:* `return` sin valor en una función `Unit` devuelve implícitamente el objeto `Unit`. No es `null` (a) ni un error (b). [[03 - Funciones#3. El tipo Unit|Ver 3 · El tipo Unit]]

> [!question] P3.9 · Cuerpo de expresión única
> ¿Qué caracteriza a una función cuyo cuerpo es una única expresión?
> - a. No puede recibir más de un parámetro en su lista de argumentos.
> - b. Se omiten las llaves y la sentencia `return`, utilizando el símbolo `=` antes de la expresión.
> - c. Debe retornar obligatoriamente el tipo `Nothing`.
> - d. Exige que se utilicen comillas invertidas (backticks) en su nombre.

> [!success]- Respuesta
>
> - b. ✅ Se omiten las llaves y la sentencia `return`, utilizando el símbolo `=` antes de la expresión.
>
> *Por qué:* se quitan las llaves y el `return`, y se pone `=` antes de la expresión: `fun double(x: Int) = x * 2`. Puede tener cualquier número de parámetros (a). [[03 - Funciones#5. Funciones cuyo cuerpo es una única expresión|Ver 5 · Funciones cuyo cuerpo es una única expresión]]

> [!question] P3.10 · Trailing comma
> Dada la declaración `fun reformat(str: String, uppercase: Boolean = true,)`, ¿qué representa la coma situada tras `true`?
> - a. Un operador que indica que el parámetro siguiente será un `vararg`.
> - b. Una instrucción para que el compilador ignore el valor por defecto `true`.
> - c. Un error sintáctico que impedirá la compilación.
> - d. Una 'trailing comma' válida que facilita la edición multilínea de la lista de parámetros.

> [!success]- Respuesta
>
> - d. ✅ Una 'trailing comma' válida que facilita la edición multilínea de la lista de parámetros.
>
> *Por qué:* es una coma final válida (desde Kotlin 1.4): no cambia nada y facilita añadir, quitar o reordenar parámetros en varias líneas. [[03 - Funciones#2. Trailing comma|Ver 2 · Trailing comma]]

> [!question] P3.11 · Parámetros largos
> ¿Cuál es la recomendación oficial de estilo en Kotlin cuando la declaración de parámetros de una función supera el ancho de línea recomendado?
> - a. Agrupar los parámetros de dos en dos separándolos por punto y coma.
> - b. Omitir los tipos de datos de los parámetros para acortar la línea.
> - c. Dividir la función en múltiples funciones pequeñas utilizando notación infija.
> - d. Escribir cada parámetro en una línea separada e indentada, y ubicar el paréntesis de cierre y el tipo de retorno en líneas independientes.

> [!success]- Respuesta
>
> - d. ✅ Escribir cada parámetro en una línea separada e indentada, y ubicar el paréntesis de cierre y el tipo de retorno en líneas independientes.
>
> *Por qué:* la guía de estilo pide un parámetro por línea, con sangría, y el paréntesis de cierre y el tipo de retorno en líneas aparte. [[03 - Funciones#1. Definición de funciones|Ver 1 · Definición de funciones]]

> [!question] P3.12 · Nombres con Java
> ¿Por qué NO se puede utilizar la sintaxis de paso de parámetros con nombre (named arguments) al llamar a funciones escritas en Java?
> - a. Debido a que Kotlin compila los 'named arguments' como clases anónimas incompatibles con Java.
> - b. Porque Java prohíbe el uso de parámetros opcionales en la máquina virtual.
> - c. Porque las funciones de Java exigen que todos sus argumentos sean pasados mediante el 'spread operator'.
> - d. Porque el código bytecode compilado de Java no siempre conserva los nombres reales de los parámetros.

> [!success]- Respuesta
>
> - d. ✅ Porque el código bytecode compilado de Java no siempre conserva los nombres reales de los parámetros.
>
> *Por qué:* el *bytecode* de Java no siempre guarda los nombres reales de los parámetros, así que Kotlin no puede usar argumentos con nombre en funciones de Java. [[03 - Funciones#8. Argumentos con nombre|Ver 8 · Argumentos con nombre]]

> [!question] P3.13 · Nothing? y null
> ¿Cómo se relaciona el tipo `Nothing?` con las variables asignadas con la referencia nula `null`?
> - a. `Nothing?` es el tipo exacto que el compilador asigna a la referencia `null`, actuando como subtipo de cualquier tipo nullable.
> - b. `Nothing?` no permite asignar el valor `null` bajo ningún concepto.
> - c. Hace que la variable se convierta en una constante inmutable no leíble.
> - d. Es un alias para `Unit?` en las funciones asíncronas.

> [!success]- Respuesta
>
> - a. ✅ `Nothing?` es el tipo exacto que el compilador asigna a la referencia `null`, actuando como subtipo de cualquier tipo nullable.
>
> *Por qué:* `null` es de tipo `Nothing?`, que es subtipo de **todos los tipos nullables**. Por eso `null` se puede asignar a cualquier `T?`. [[03 - Funciones#4. Los tipos Nothing y Nothing?|Ver 4 · Los tipos Nothing y Nothing?]]

> [!question] P3.14 · Precedencia de infix
> ¿Cómo se posicionan las funciones `infix` en términos de precedencia de operadores?
> - a. Tienen la mayor precedencia de todas, evaluándose antes que los paréntesis o el acceso a propiedades.
> - b. Su precedencia cambia aleatoriamente dependiendo de si retornan `Unit` o un valor con tipo.
> - c. Tienen exactamente la misma precedencia que el operador de asignación `=`.
> - d. Tienen menor precedencia que los operadores aritméticos, pero mayor precedencia que los operadores lógicos `&&` e `||`.

> [!success]- Respuesta
>
> - d. ✅ Tienen menor precedencia que los operadores aritméticos, pero mayor precedencia que los operadores lógicos `&&` e `||`.
>
> *Por qué:* las llamadas infijas tienen **menos** precedencia que los operadores aritméticos (`1 shl 2 + 3` es `1 shl 5`) y **más** que `&&`, `||`, `is` o `in`. [[03 - Funciones#11. Notación infija (infix)|Ver 11 · Notación infija (infix)]]

> [!question] P3.15 · val/var en parámetros
> ¿Qué sucede si un desarrollador intenta escribir explícitamente `val` o `var` delante del nombre de un parámetro en la declaración de una función?
> - a. Se acepta la sintaxis únicamente si se especifica `val`.
> - b. Se produce una advertencia de rendimiento pero el código compila.
> - c. Se genera un error de compilación.
> - d. Permite que el parámetro sea reasignado localmente si se usa `var`.

> [!success]- Respuesta
>
> - c. ✅ Se genera un error de compilación.
>
> *Por qué:* en las funciones no se escribe `val` ni `var` delante de los parámetros: es un error de compilación. Eso solo se hace en el constructor primario de una clase. [[03 - Funciones#1. Definición de funciones|Ver 1 · Definición de funciones]]

> [!question] P3.16 · Nombres con backticks
> ¿Cómo se debe definir una función en Kotlin si su identificador debe contener espacios en blanco o coincidir con una palabra reservada del lenguaje?
> - a. Anteponiendo la anotación `@JvmName` antes de la palabra `fun`.
> - b. Escribiendo la función en mayúsculas sostenidas y separada por guiones bajos.
> - c. Declarando la función dentro de un bloque 'raw string' con triples comillas.
> - d. Envolviendo el identificador entre comillas invertidas (backticks...).

> [!success]- Respuesta
>
> - d. ✅ Envolviendo el identificador entre comillas invertidas (backticks...).
>
> *Por qué:* con backticks se puede usar cualquier identificador: `` fun `suma dos números`() ``. Se ve mucho en los nombres de los tests. `@JvmName` solo cambia el nombre en la JVM (a). [[03 - Funciones#1. Definición de funciones|Ver 1 · Definición de funciones]]

> [!question] P3.17 · Cuándo se evalúa el valor por defecto
> ¿Cuándo se evalúan las expresiones asignadas como valores por defecto en los parámetros de una función en Kotlin?
> - a. Al inicializar la clase o archivo donde está declarada la función.
> - b. Únicamente si la función está marcada con el modificador `inline`.
> - c. Una sola vez en tiempo de compilación y se almacenan como constantes estáticas.
> - d. Bajo demanda en tiempo de ejecución, cada vez que se realiza una llamada a la función omitiendo dicho argumento.

> [!success]- Respuesta
>
> - d. ✅ Bajo demanda en tiempo de ejecución, cada vez que se realiza una llamada a la función omitiendo dicho argumento.
>
> *Por qué:* se evalúa en ejecución **cada vez** que se llama sin ese argumento. No se calcula una sola vez ni se guarda como estático (a, c). [[03 - Funciones#7. Argumentos por defecto|Ver 7 · Argumentos por defecto]]

> [!question] P3.18 · Bucle infinito → Nothing
> ¿Cuál es el tipo de retorno inferido o requerido para una función que contiene un bucle infinito `while(true)` sin ninguna instrucción de salida ni `return`?
> - a. Unit
> - b. Nothing
> - c. Boolean
> - d. Any

> [!success]- Respuesta
>
> - b. ✅ Nothing
>
> *Por qué:* una función que nunca termina (un `while (true)` sin salida o un `throw`) se puede declarar como `Nothing`. [[03 - Funciones#4. Los tipos Nothing y Nothing?|Ver 4 · Los tipos Nothing y Nothing?]]

> [!question] P3.19 · Llamada ambigua
> ¿Qué ocurre en tiempo de compilación si existen múltiples versiones sobrecargadas de una función y el compilador no puede determinar con certeza cuál debe invocarse?
> - a. Se delega la decisión a la JVM para que la resuelva en tiempo de ejecución.
> - b. Se ejecuta la función que tenga el tipo de retorno más genérico (`Any?`).
> - c. Se produce un error de compilación por llamada ambigua.
> - d. El compilador selecciona aleatoriamente la función declarada en primer lugar.

> [!success]- Respuesta
>
> - c. ✅ Se produce un error de compilación por llamada ambigua.
>
> *Por qué:* si el compilador no puede elegir una sola sobrecarga, da un error de **llamada ambigua**. No se deja para la ejecución (a) ni se elige al azar (d). [[03 - Funciones#6. Sobrecarga de funciones|Ver 6 · Sobrecarga de funciones]]

> [!question] P3.20 · Trailing comma y Git
> ¿Cuál es una ventaja técnica directa del uso de 'trailing comma' al trabajar con sistemas de control de versiones como Git?
> - a. Garantiza la compatibilidad binaria automática con versiones antiguas de Java.
> - b. Minimiza el número de líneas modificadas en los `diffs`, evitando cambiar la línea anterior al añadir un nuevo elemento al final.
> - c. Acelera el tiempo de compilación del código en un 15% al simplificar el parser.
> - d. Permite que el código se ejecute de forma multihilo sin bloquear listas.

> [!success]- Respuesta
>
> - b. ✅ Minimiza el número de líneas modificadas en los `diffs`, evitando cambiar la línea anterior al añadir un nuevo elemento al final.
>
> *Por qué:* al añadir un elemento al final no hay que tocar la línea anterior para ponerle la coma, así que el *diff* es más limpio. [[03 - Funciones#2. Trailing comma|Ver 2 · Trailing comma]]

> [!question] P3.21 · Retorno inferido
> ¿Qué ocurre si se omite el tipo de retorno en una función de expresión única cuyo resultado es deducible?
> - a. El compilador infiere automáticamente el tipo de retorno a partir del tipo de la expresión a la derecha del `=`.
> - b. Se genera un error indicando que falta la palabra `return`.
> - c. Se asigna `Any?` como tipo de retorno de forma preventiva por seguridad.
> - d. La función es tratada implícitamente como si devolviera `Unit`.

> [!success]- Respuesta
>
> - a. ✅ El compilador infiere automáticamente el tipo de retorno a partir del tipo de la expresión a la derecha del `=`.
>
> *Por qué:* en las funciones de expresión única el compilador deduce el tipo de retorno a partir de la expresión que va tras el `=`. [[03 - Funciones#5. Funciones cuyo cuerpo es una única expresión|Ver 5 · Funciones cuyo cuerpo es una única expresión]]

> [!question] P3.22 · Valores por defecto: Kotlin y Python
> ¿Qué importante diferencia existe entre el tratamiento de los valores por defecto en los parámetros de Kotlin respecto a lenguajes como Python?
> - a. Kotlin no permite expresiones complejas en los valores por defecto, solo literales primitivos.
> - b. En Kotlin las expresiones por defecto NO se almacenan de manera estática, por lo que es seguro usar objetos mutables como valores por defecto.
> - c. En Python las expresiones por defecto son evaluadas en cada llamada mientras que en Kotlin son estáticas.
> - d. En Kotlin los valores por defecto se compilan como variables globales compartidas por todos los hilos.

> [!success]- Respuesta
>
> - b. ✅ En Kotlin las expresiones por defecto NO se almacenan de manera estática, por lo que es seguro usar objetos mutables como valores por defecto.
>
> *Por qué:* Python evalúa el valor por defecto una sola vez, y un objeto mutable usado así se comparte entre llamadas (un fallo clásico). Kotlin lo evalúa en cada llamada, así que no hay ese problema. En (c) está al revés. [[03 - Funciones#7. Argumentos por defecto|Ver 7 · Argumentos por defecto]]

> [!question] P3.23 · Sobrecarga en compilación
> ¿Cómo y cuándo se resuelve la llamada a una función sobrecargada en Kotlin?
> - a. Mediante reflexión en la máquina virtual durante la carga de las clases.
> - b. Dependiendo de si los parámetros fueron pasados posicionalmente o por nombre únicamente.
> - c. En tiempo de compilación mediante ligadura estática (o temprana), basándose en los argumentos pasados.
> - d. En tiempo de ejecución mediante ligadura dinámica (o tardía), inspeccionando las instancias reales.

> [!success]- Respuesta
>
> - c. ✅ En tiempo de compilación mediante ligadura estática (o temprana), basándose en los argumentos pasados.
>
> *Por qué:* la versión que se llama se elige **al compilar**, según los argumentos (ligadura estática o temprana). No hay reflexión (a) ni ligadura dinámica (d). [[03 - Funciones#6. Sobrecarga de funciones|Ver 6 · Sobrecarga de funciones]]

> [!question] P3.24 · Riesgo de los argumentos con nombre
> ¿Cuál es un potencial inconveniente al utilizar argumentos con nombre (named arguments) de forma masiva en la llamada a funciones?
> - a. Impide que la función pueda utilizar valores por defecto.
> - b. Si se refactoriza y cambia el nombre de un parámetro en la definición de la función, todas las llamadas que usaban ese argumento nombrado deben actualizarse.
> - c. Provoca una reducción drástica en el rendimiento durante el tiempo de ejecución.
> - d. Desactiva la comprobación estática de tipos para esos parámetros.

> [!success]- Respuesta
>
> - b. ✅ Si se refactoriza y cambia el nombre de un parámetro en la definición de la función, todas las llamadas que usaban ese argumento nombrado deben actualizarse.
>
> *Por qué:* si cambias el nombre de un parámetro, todas las llamadas que lo usaban por nombre dejan de compilar. No afecta al rendimiento (c) ni a los tipos (d). [[03 - Funciones#8. Argumentos con nombre|Ver 8 · Argumentos con nombre]]

> [!question] P3.25 · Parámetros como val
> ¿Cómo son tratados los parámetros de una función dentro del cuerpo de la misma en Kotlin?
> - a. Como variables mutables equivalentes a declararse con `var`.
> - b. Como variables cuya mutabilidad depende de si el tipo es primitivo o referencial.
> - c. Como referencias inmutables equivalentes a declararse con `val`.
> - d. Como referencias mutables solo si la función se define dentro de una clase.

> [!success]- Respuesta
>
> - c. ✅ Como referencias inmutables equivalentes a declararse con `val`.
>
> *Por qué:* dentro de la función los parámetros se comportan como `val`: no se pueden reasignar. [[03 - Funciones#1. Definición de funciones|Ver 1 · Definición de funciones]]

> [!question] P3.26 · Mezclar posicionales y con nombre
> Al combinar argumentos posicionales y argumentos con nombre en una misma llamada a función en Kotlin, ¿qué regla sintáctica se debe cumplir?
> - a. Los argumentos con nombre deben escribirse obligatoriamente antes que cualquier argumento posicional.
> - b. Solo se permite mezclarlos si la función no contiene ningún parámetro de tipo `vararg`.
> - c. Todos los argumentos posicionales intercalados deben respetar el orden en que fueron definidos en la firma de la función.
> - d. Está estrictamente prohibido mezclar ambos tipos de paso de argumentos en una sola invocación.

> [!success]- Respuesta
>
> - c. ✅ Todos los argumentos posicionales intercalados deben respetar el orden en que fueron definidos en la firma de la función.
>
> *Por qué:* se pueden mezclar, pero los argumentos posicionales tienen que seguir el orden de la firma. No es obligatorio poner antes los que van con nombre (a). [[03 - Funciones#8. Argumentos con nombre|Ver 8 · Argumentos con nombre]]

> [!question] P3.27 · Nothing?
> ¿Cuál es la relación de subtipado del tipo `Nothing?` en Kotlin?
> - a. Es idéntico a `Any?` pero reservado únicamente para funciones con cuerpo de expresión.
> - b. Es un subtipo de todos los tipos nullables y el tipo de la referencia `null`.
> - c. Es un tipo especial que no guarda relación con la jerarquía de tipos nullables.
> - d. Es el supertipo directo de `Nothing` y `Unit` simultáneamente.

> [!success]- Respuesta
>
> - b. ✅ Es un subtipo de todos los tipos nullables y el tipo de la referencia `null`.
>
> *Por qué:* `Nothing?` es subtipo de todos los tipos nullables, y es el tipo de `null`. [[03 - Funciones#4. Los tipos Nothing y Nothing?|Ver 4 · Los tipos Nothing y Nothing?]]

> [!question] P3.28 · vararg es un Array
> ¿Cómo es tratado internamente un parámetro marcado como `vararg` de tipo `T` dentro del cuerpo de la función?
> - a. Como una lista inmutable de tipo `List`.
> - b. Como un objeto de tipo `Array`.
> - c. Como una tupla dinámica de elementos heterogeneous.
> - d. Como una secuencia perezosa de tipo `Sequence`.

> [!success]- Respuesta
>
> - b. ✅ Como un objeto de tipo `Array`.
>
> *Por qué:* dentro de la función, un `vararg x: T` es un `Array<out T>` (o un `IntArray`, etc., para los primitivos). No es una `List` (a). [[03 - Funciones#9. varargs|Ver 9 · varargs]]

> [!question] P3.29 · infix necesita receptor
> ¿Por qué una `top-level function` ordinaria NO puede ser declarada con el modificador `infix`?
> - a. Porque las funciones `top-level` no admiten genéricos.
> - b. Porque las funciones `infix` requieren obligatoriamente la presencia de un objeto receptor sobre el cual ejecutarse.
> - c. Debido a que la notación infija está reservada exclusivamente para las 'data classes'.
> - d. Porque las funciones `top-level` se compilan como privadas en la JVM.

> [!success]- Respuesta
>
> - b. ✅ Porque las funciones `infix` requieren obligatoriamente la presencia de un objeto receptor sobre el cual ejecutarse.
>
> *Por qué:* la notación infija es `receptor función argumento`. Una función *top-level* normal no tiene receptor, así que no puede ser `infix`. [[03 - Funciones#11. Notación infija (infix)|Ver 11 · Notación infija (infix)]]

> [!question] P3.30 · vararg y lambda final
> En una función que recibe un parámetro `vararg` y un parámetro de tipo función (lambda), ¿cuál es la posición recomendada para el `vararg` con el fin de optimizar la legibilidad?
> - a. Colocar el `vararg` como penúltimo parámetro, dejando la lambda al final para aprovechar la sintaxis 'trailing lambda'.
> - b. Colocar el `vararg` siempre en el primer lugar absoluto de la firma.
> - c. Está prohibido combinar parámetros `vararg` con tipos función en la misma declaración.
> - d. Encapsular el `vararg` dentro del bloque de la lambda.

> [!success]- Respuesta
>
> - a. ✅ Colocar el `vararg` como penúltimo parámetro, dejando la lambda al final para aprovechar la sintaxis 'trailing lambda'.
>
> *Por qué:* se pone el `vararg` el penúltimo y la lambda al final, para escribirla fuera de los paréntesis (*trailing lambda*). [[03 - Funciones#9. varargs|Ver 9 · varargs]]

> [!question] P3.31 · throw y return en Elvis
> ¿Por qué las expresiones `throw` y `return` se pueden ubicar en el lado derecho del operador Elvis (`?:`)?
> - a. Únicamente si la función está declarada como `inline`.
> - b. Porque son macros especiales interceptadas por el preprocesador de Kotlin.
> - c. Porque ambas son expresiones que retornan el tipo `Nothing`, el cual es un subtipo de cualquier otro tipo en Kotlin.
> - d. Porque el operador Elvis convierte automáticamente las sentencias de control en tipos `Unit`.

> [!success]- Respuesta
>
> - c. ✅ Porque ambas son expresiones que retornan el tipo `Nothing`, el cual es un subtipo de cualquier otro tipo en Kotlin.
>
> *Por qué:* `throw` y `return` son expresiones de tipo `Nothing`, que es subtipo de cualquier tipo, así que encajan a la derecha de `?:`. [[03 - Funciones#4. Los tipos Nothing y Nothing?|Ver 4 · Los tipos Nothing y Nothing?]]

> [!question] P3.32 · Reasignar un parámetro
> ¿Qué sucede si dentro del cuerpo de una función se intenta asignar un nuevo valor a uno de sus parámetros de entrada?
> - a. El valor del parámetro cambia localmente sin afectar a la variable original del llamador.
> - b. Se lanza un `IllegalArgumentException` durante la ejecución.
> - c. Se genera un error de compilación porque los parámetros son inmutables.
> - d. Se modifica la variable original en el ámbito de la función llamadora si es un tipo primitivo.

> [!success]- Respuesta
>
> - c. ✅ Se genera un error de compilación porque los parámetros son inmutables.
>
> *Por qué:* los parámetros son de solo lectura (como `val`): reasignarlos es un error **de compilación**, no de ejecución (b). [[03 - Funciones#1. Definición de funciones|Ver 1 · Definición de funciones]]

> [!question] P3.33 · Cuándo omitir el tipo de retorno
> ¿Cuándo se permite omitir el tipo de retorno en la declaración de una función en Kotlin?
> - a. Únicamente cuando todos los parámetros de la función son opcionales.
> - b. Cuando el cuerpo de la función es una única expresión o cuando el tipo de retorno es `Unit`.
> - c. Siempre que la función no utilice la sentencia `throw`.
> - d. Solo si la función está definida como `private` dentro de una clase.

> [!success]- Respuesta
>
> - b. ✅ Cuando el cuerpo de la función es una única expresión o cuando el tipo de retorno es `Unit`.
>
> *Por qué:* se omite en las funciones de expresión única (se infiere) o cuando la función devuelve `Unit`. En una función con bloque que devuelve un valor es obligatorio escribirlo. [[03 - Funciones#5. Funciones cuyo cuerpo es una única expresión|Ver 5 · Funciones cuyo cuerpo es una única expresión]]

> [!question] P3.34 · Spread operator
> ¿Para qué sirve el operador de extensión (spread operator) representado por un asterisco `*` en Kotlin?
> - a. Para convertir una función ordinaria en una función de tipo `infix`.
> - b. Para multiplicar cada elemento de una lista por un factor entero de forma automática.
> - c. Para descomponer un arreglo en elementos individuales al pasarlo a una función que acepta un parámetro `vararg`.
> - d. Para declarar punteros a direcciones de memoria en Kotlin/Native.

> [!success]- Respuesta
>
> - c. ✅ Para descomponer un arreglo en elementos individuales al pasarlo a una función que acepta un parámetro `vararg`.
>
> *Por qué:* `*array` desempaqueta el array en argumentos sueltos para un `vararg`: `sum(*nums)`. No multiplica (b) ni es un puntero (d). [[03 - Funciones#10. Spread operator|Ver 10 · Spread operator]]

> [!question] P3.35 · Parámetro de infix
> ¿Cuál es la restricción sobre el parámetro de una función infija (`infix`)?
> - a. Debe ser exactamente un único parámetro, no marcado como `vararg` y sin valor por defecto.
> - b. Debe declararse con la palabra reservada `out` para garantizar la covarianza.
> - c. Debe ser obligatoriamente de tipo `String` o `Any`.
> - d. Puede ser opcional siempre que se inicialice en `null`.

> [!success]- Respuesta
>
> - a. ✅ Debe ser exactamente un único parámetro, no marcado como `vararg` y sin valor por defecto.
>
> *Por qué:* exactamente un parámetro, que no sea `vararg` ni tenga valor por defecto. Puede ser de cualquier tipo (c). [[03 - Funciones#11. Notación infija (infix)|Ver 11 · Notación infija (infix)]]

> [!question] P3.36 · Firma para la sobrecarga
> ¿Qué elementos componen la firma de una función al determinar la sobrecarga en Kotlin?
> - a. El tipo de retorno y los modificadores de visibilidad utilizados.
> - b. Los nombres de los parámetros y sus valores por defecto.
> - c. El nombre de la función, sus parámetros y el tipo de retorno especificante.
> - d. El nombre de la función, la cantidad de parámetros y sus tipos de datos.

> [!success]- Respuesta
>
> - d. ✅ El nombre de la función, la cantidad de parámetros y sus tipos de datos.
>
> *Por qué:* la firma es el nombre más el número y el tipo de los parámetros. El tipo de retorno no cuenta (a, c): dos funciones que solo cambian en eso chocan. [[03 - Funciones#6. Sobrecarga de funciones|Ver 6 · Sobrecarga de funciones]]

> [!question] P3.37 · Polimorfismo estático
> ¿Por qué la sobrecarga de funciones es considerada una forma de polimorfismo estático?
> - a. Porque requiere que todas las funciones sobrecargadas sean declaradas con la palabra clave `static` de Java.
> - b. Porque solo opera sobre variables de referencias inmutables (`val`).
> - c. Porque la firma de las funciones no puede ser modificada una vez que la aplicación entra en ejecución.
> - d. Porque la decisión de qué versión de la función ejecutar se resuelve enteramente en tiempo de compilación.

> [!success]- Respuesta
>
> - d. ✅ Porque la decisión de qué versión de la función ejecutar se resuelve enteramente en tiempo de compilación.
>
> *Por qué:* se llama estático porque qué versión se ejecuta se decide entera **en compilación**. No tiene nada que ver con `static` de Java (a). [[03 - Funciones#6. Sobrecarga de funciones|Ver 6 · Sobrecarga de funciones]]

> [!question] P3.38 · Trailing comma desde 1.4
> ¿A partir de qué versión de Kotlin se introdujo el soporte oficial para la coma final o 'trailing comma'?
> - a. Kotlin 1.8
> - b. Kotlin 2.0
> - c. Kotlin 1.4
> - d. Kotlin 1.0

> [!success]- Respuesta
>
> - c. ✅ Kotlin 1.4
>
> *Por qué:* la coma final se admite desde **Kotlin 1.4**. [[03 - Funciones#2. Trailing comma|Ver 2 · Trailing comma]]

> [!question] P3.39 · Spread sobre una List
> ¿Qué sucede si un desarrollador aplica directamente el operador spread `*` sobre una variable de tipo `List` al llamar a una función `vararg`?
> - a. La lista se desempaqueta correctamente sin ningún problema.
> - b. Se convierte la lista a un arreglo `Array` de forma implícita y transparente.
> - c. Se pasa el primer elemento de la lista como único argumento del `vararg`.
> - d. Se produce un error de compilación.

> [!success]- Respuesta
>
> - d. ✅ Se produce un error de compilación.
>
> *Por qué:* `*` solo funciona con arrays. Aplicarlo a una `List` no compila: hay que convertirla antes con `toTypedArray()`. [[03 - Funciones#10. Spread operator|Ver 10 · Spread operator]]

> [!question] P3.40 · Bloque con return
> En una función definida con un bloque de código entre llaves, ¿qué regla aplica sobre el tipo de retorno si la función devuelve un valor con `return`?
> - a. El tipo de retorno debe especificarse obligatoriamente de forma explícita, salvo que sea `Unit`.
> - b. El compilador generará un error de sintaxis si se incluye `return` dentro de un bloque.
> - c. El tipo de retorno siempre es inferido automáticamente a partir de las sentencias `return`.
> - d. La función se compilará con tipo `Any` si no se declara un tipo de retorno.

> [!success]- Respuesta
>
> - a. ✅ El tipo de retorno debe especificarse obligatoriamente de forma explícita, salvo que sea `Unit`.
>
> *Por qué:* en una función con llaves que devuelve un valor, el tipo de retorno **hay que escribirlo** (salvo que sea `Unit`). No se infiere de los `return` (c). [[03 - Funciones#5. Funciones cuyo cuerpo es una única expresión|Ver 5 · Funciones cuyo cuerpo es una única expresión]]

> [!question] P3.41 · Argumentos posicionales
> ¿Qué define al 'paso de parámetros posicional' (positional arguments)?
> - a. La asociación entre un argumento y su parámetro se realiza según su posición relativa en la lista de argumentos.
> - b. Exige que todos los parámetros tengan definida una posición fija mediante anotaciones.
> - c. Es el paso de parámetros que se utiliza exclusivamente en las funciones que retornan `Nothing`.
> - d. Los argumentos se ordenan alfabéticamente antes de ser pasados a la función.

> [!success]- Respuesta
>
> - a. ✅ La asociación entre un argumento y su parámetro se realiza según su posición relativa en la lista de argumentos.
>
> *Por qué:* cada argumento se asigna al parámetro que ocupa la misma posición en la firma. [[03 - Funciones#8. Argumentos con nombre|Ver 8 · Argumentos con nombre]]

> [!question] P3.42 · Opcionales al final
> ¿Cuál es la recomendación de diseño general sobre la posición de los parámetros opcionales con valores por defecto al definir una función?
> - a. Definir primero los parámetros obligatorios y al final los parámetros opcionales con valores por defecto.
> - b. Ubicar los opcionales exclusivamente dentro de una lista `vararg`.
> - c. Colocar siempre los parámetros opcionales al principio de la firma.
> - d. Intercalar parámetros obligatorios y opcionales ordenados alfabéticamente por su tipo.

> [!success]- Respuesta
>
> - a. ✅ Definir primero los parámetros obligatorios y al final los parámetros opcionales con valores por defecto.
>
> *Por qué:* primero los obligatorios y al final los que tienen valor por defecto. Así se pueden omitir sin tener que usar nombres. [[03 - Funciones#7. Argumentos por defecto|Ver 7 · Argumentos por defecto]]

> [!question] P3.43 · Receptor en infix de extensión
> Cuando se define una función `infix` como una función de extensión ('extension function'), ¿qué elemento actúa como primer operando en la llamada mediante notación infija?
> - a. La clase contenedora del archivo `Kt` donde se compiló el método.
> - b. El parámetro pasado entre paréntesis.
> - c. El objeto receptor (extension receiver) sobre el cual se invoca la función.
> - d. Un objeto de tipo `Unit`.

> [!success]- Respuesta
>
> - c. ✅ El objeto receptor (extension receiver) sobre el cual se invoca la función.
>
> *Por qué:* en `a función b`, el primer operando `a` es el **receptor** (el `this` de la extensión) y `b` es el parámetro. [[03 - Funciones#11. Notación infija (infix)|Ver 11 · Notación infija (infix)]]

> [!question] P3.44 · List hacia vararg
> Si se desea pasar una colección de tipo `List` a una función que espera un argumento 'vararg String', ¿qué procedimiento debe realizarse?
> - a. Aplicar directamente el operador spread `*` sobre la referencia de la lista.
> - b. Usar la función `asList()` antes de aplicar el asterisco.
> - c. Convertir la lista a un arreglo con `toTypedArray()` y luego aplicar el operador spread `*`.
> - d. Pasar la lista directamente, ya que `List` y `vararg` son tipos intercambiables automáticamente.

> [!success]- Respuesta
>
> - c. ✅ Convertir la lista a un arreglo con `toTypedArray()` y luego aplicar el operador spread `*`.
>
> *Por qué:* primero `lista.toTypedArray()` para pasar a array, y luego `*`: `f(*lista.toTypedArray())`. Con `*` directo sobre la lista no compila (a), y no son tipos intercambiables (d). [[03 - Funciones#10. Spread operator|Ver 10 · Spread operator]]

> [!question] P3.45 · Rama sin expresión → Unit
> En una estructura `if/else` empleada como expresión, ¿qué valor devuelve un bloque de código en una de sus ramas si la última sentencia del bloque NO es una expresión o está vacío?
> - a. Unit
> - b. Nothing
> - c. Se genera un error de compilación inmediato.
> - d. null

> [!success]- Respuesta
>
> - a. ✅ Unit
>
> *Por qué:* si la última sentencia del bloque no es una expresión (o el bloque está vacío), esa rama vale `Unit`. [[03 - Funciones#3. El tipo Unit|Ver 3 · El tipo Unit]]

> [!question] P3.46 · Para qué sirve Nothing
> ¿Para qué se utiliza el tipo `Nothing` en Kotlin?
> - a. Para declarar funciones de extensión que no aceptan receptores.
> - b. Para señalar al compilador que una función nunca finalizará satisfactoriamente su ejecución.
> - c. Como sustituto de `Unit` en funciones asíncronas o corrutinas.
> - d. Para inicializar variables mutables antes de asignarles su primer valor.

> [!success]- Respuesta
>
> - b. ✅ Para señalar al compilador que una función nunca finalizará satisfactoriamente su ejecución.
>
> *Por qué:* `Nothing` indica que la función **nunca termina con normalidad**: siempre lanza una excepción o se queda en bucle. Así el compilador sabe que el código de después no se alcanza. [[03 - Funciones#4. Los tipos Nothing y Nothing?|Ver 4 · Los tipos Nothing y Nothing?]]

> [!question] P3.47 · Unit frente a void
> ¿En qué se diferencia conceptualmente el tipo `Unit` de Kotlin respecto a la palabra reservada `void` de Java?
> - a. `void` ocupa espacio en la pila de memoria mientras que `Unit` es optimizado completamente a nivel de ensamblador.
> - b. No existe diferencia; `Unit` es solo un alias de tipo (typealias) creado para `void`.
> - c. `Unit` permite retornar `null`, a diferencia de `void` que no retorna nada.
> - d. `Unit` es una clase real con una única instancia (singleton) que hereda de `Any`, mientras que `void` es una palabra reservada que indica ausencia de tipo.

> [!success]- Respuesta
>
> - d. ✅ `Unit` es una clase real con una única instancia (singleton) que hereda de `Any`, mientras que `void` es una palabra reservada que indica ausencia de tipo.
>
> *Por qué:* `Unit` es un tipo de verdad (un `object` con una sola instancia que hereda de `Any`), así que se puede usar en genéricos. `void` es una palabra clave que indica ausencia de valor. No es un alias (b). [[03 - Funciones#3. El tipo Unit|Ver 3 · El tipo Unit]]

> [!question] P3.48 · = error(...)
> En una función de expresión única (`=`), ¿cuál es el comportamiento si la expresión evaluada es una llamada a la función `error("mensajes")`?
> - a. Genera un error de compilación porque las funciones de expresión única no pueden lanzar excepciones.
> - b. La función compila correctamente y se le asigna implícitamente el tipo de retorno `Nothing`.
> - c. Se convierte automáticamente en una función de tipo `Unit`.
> - d. Exige que se envuelva la llamada a `error()` dentro de un bloque `try/catch`.

> [!success]- Respuesta
>
> - b. ✅ La función compila correctamente y se le asigna implícitamente el tipo de retorno `Nothing`.
>
> *Por qué:* `error()` devuelve `Nothing`, así que la función compila y su tipo inferido es `Nothing`. Lanzar excepciones no obliga a un `try` (d). [[03 - Funciones#4. Los tipos Nothing y Nothing?|Ver 4 · Los tipos Nothing y Nothing?]]

> [!question] P3.49 · vararg que no es el último
> Si el parámetro marcado como `vararg` NO es el último parámetro en la firma de una función, ¿cómo deben pasarse los argumentos para los parámetros posteriores?
> - a. No es necesario hacer nada especial; el compilador infiere la separación por los tipos.
> - b. Obligatoriamente mediante la sintaxis de argumentos con nombre (named arguments) o fuera de paréntesis si es una lambda.
> - c. Pasando un objeto de tipo `Array` con el spread operator.
> - d. Esa firma es ilegal y provocará un error al definir la función.

> [!success]- Respuesta
>
> - b. ✅ Obligatoriamente mediante la sintaxis de argumentos con nombre (named arguments) o fuera de paréntesis si es una lambda.
>
> *Por qué:* los parámetros que van detrás del `vararg` se pasan **por nombre**, o fuera de los paréntesis si son una lambda. La firma es legal (d). [[03 - Funciones#9. varargs|Ver 9 · varargs]]

> [!question] P3.50 · throw → Nothing
> ¿A qué tipo de dato evalúa la expresión `throw IllegalStateException()` cuando se utiliza dentro de un código en Kotlin?
> - a. Throwable
> - b. Unit
> - c. Nothing
> - d. Nothing?

> [!success]- Respuesta
>
> - c. ✅ Nothing
>
> *Por qué:* `throw` es una expresión de tipo `Nothing`. Por eso se puede usar, por ejemplo, a la derecha de `?:`. [[03 - Funciones#4. Los tipos Nothing y Nothing?|Ver 4 · Los tipos Nothing y Nothing?]]

> [!question] P3.51 · Defecto que usa otro parámetro
> ¿Es posible utilizar el valor de un parámetro anterior como valor por defecto de un parámetro posterior en la firma de una función?
> - a. Solo si ambos parámetros son de tipos numéricos primitivos.
> - b. No, genera un error de referencia circular durante la compilación.
> - c. Únicamente si la función es invocada mediante argumentos con nombre.
> - d. Sí, un parámetro posterior puede referenciar el valor de un parámetro previamente declarado a su izquierda.

> [!success]- Respuesta
>
> - d. ✅ Sí, un parámetro posterior puede referenciar el valor de un parámetro previamente declarado a su izquierda.
>
> *Por qué:* un valor por defecto puede usar los parámetros declarados **antes**: `fun f(a: Int, b: Int = a * 2)`. [[03 - Funciones#7. Argumentos por defecto|Ver 7 · Argumentos por defecto]]

### Tema 4 · Estructuras basicas de Kotlin

Apuntes del tema: [[04 - Estructuras básicas]]

> [!question] P4.1 · if sin else como expresión
> ¿Por qué el siguiente código produce un error de compilación en Kotlin?
> `val x = if (a > b) a`
> - a. Porque falta el operador ternario `?` para completar la evaluación del `if`.
> - b. Porque en Kotlin `if` no puede usarse para asignar valores a variables.
> - c. Porque al usarse como expresión, `if` exige obligatoriamente incluir la rama `else`.
> - d. Porque la variable `x` debe declararse explícitamente como `var` en lugar de `val`.

> [!success]- Respuesta
>
> - c. ✅ Porque al usarse como expresión, `if` exige obligatoriamente incluir la rama `else`.
>
> *Por qué:* si `if` se usa como expresión (para dar un valor), necesita `else`: sin él, ¿qué valdría `x` cuando `a <= b`? `if` sí puede asignar valores (b); lo que falta es la rama. [[04 - Estructuras básicas#1. La estructura `if`|Ver 1 · La estructura `if`]]

> [!question] P4.2 · Valor de un bloque
> Cuando se utiliza un bloque de código entre llaves en una rama de un `if` usado como expresión, ¿qué valor se asigna a la variable resultado?
> - a. El valor devuelto por la primera instrucción del bloque.
> - b. Se debe usar la palabra clave `return` explícitamente al final del bloque para devolver el valor.
> - c. Siempre devuelve el objeto `Unit`, independientemente de lo que contenga el bloque.
> - d. El valor al que se evalúa la última expresión dentro de ese bloque.

> [!success]- Respuesta
>
> - d. ✅ El valor al que se evalúa la última expresión dentro de ese bloque.
>
> *Por qué:* el valor de una rama con llaves es el de su **última expresión**. No se usa `return` (b), y solo vale `Unit` si la última línea no es una expresión (c). [[04 - Estructuras básicas#1. La estructura `if`|Ver 1 · La estructura `if`]]

> [!question] P4.3 · Sin operador ternario
> ¿Por qué Kotlin no incluye el operador ternario `condicion ? valor1 : valor2` característico de Java?
> - a. Porque las operaciones ternarias vulneran el sistema de verificación estricta de nulos.
> - b. Porque en Kotlin la estructura 'if else' es una expresión que retorna un valor directamente.
> - c. Porque el operador ternario fue reemplazado exclusivamente por las expresiones `when`.
> - d. Porque el compilador de Kotlin no permite sintaxis de una sola línea en condicionales.

> [!success]- Respuesta
>
> - b. ✅ Porque en Kotlin la estructura 'if else' es una expresión que retorna un valor directamente.
>
> *Por qué:* como `if-else` ya es una expresión que devuelve valor (`val max = if (a > b) a else b`), el ternario no hace falta. [[04 - Estructuras básicas#1. La estructura `if`|Ver 1 · La estructura `if`]]

> [!question] P4.4 · when en vez de if-else-if
> ¿Cuál es la recomendación oficial del lenguaje respecto al uso de estructuras 'if else if' anidadas múltiples veces?
> - a. Convertirlas siempre en funciones anónimas aisladas.
> - b. Usar bucles `while` con sentencias de ruptura para emular la selección múltiple.
> - c. Obligar a que cada rama lance una excepción de tipo `IllegalStateException`.
> - d. Sustituirlas por la estructura `when` utilizada como sentencia condicional.

> [!success]- Respuesta
>
> - d. ✅ Sustituirlas por la estructura `when` utilizada como sentencia condicional.
>
> *Por qué:* para muchas condiciones encadenadas se recomienda `when`, que se lee mejor y evita errores al anidar. [[04 - Estructuras básicas#2. `when` como selección de condiciones|Ver 2 · `when` como selección de condiciones]]

> [!question] P4.5 · when sin sujeto
> En la estructura `when` sin argumento o sujeto, ¿cómo se evalúan sus ramas condicionales?
> - a. Se evalúa únicamente la rama `else`, ignorando las condiciones superiores si no son constantes.
> - b. Se evalúan secuencialmente hasta encontrar la primera condición booleana verdadera y se ejecuta solo su cuerpo.
> - c. Se evalúan todas las ramas en paralelo utilizando hilos independientes.
> - d. Se ejecutan secuencialmente la rama verdadera y todas las ramas subsiguientes a menos que se incluya un `break`.

> [!success]- Respuesta
>
> - b. ✅ Se evalúan secuencialmente hasta encontrar la primera condición booleana verdadera y se ejecuta solo su cuerpo.
>
> *Por qué:* las condiciones se evalúan en orden y se ejecuta **solo** la primera que sea `true`. No hay *fall-through* ni `break` (d). [[04 - Estructuras básicas#2. `when` como selección de condiciones|Ver 2 · `when` como selección de condiciones]]

> [!question] P4.6 · Varios valores en una rama
> ¿Qué sintaxis se debe utilizar dentro de una rama de una sentencia `when` para agrupar múltiples valores que deben ejecutar la misma lógica?
> - a. Separar los valores mediante una coma `,` dentro de la declaración del caso.
> - b. Encerrar todos los valores entre corchetes formando un array implícito.
> - c. Definir múltiples flechas `->` consecutivas sin bloque intermedio.
> - d. Separar las condiciones o valores mediante el operador lógico `||`.

> [!success]- Respuesta
>
> - a. ✅ Separar los valores mediante una coma `,` dentro de la declaración del caso.
>
> *Por qué:* los valores se separan con coma: `0, 1 -> ...`. Con `||` (d) se haría en un `when` sin sujeto, con condiciones. [[04 - Estructuras básicas#3. `when` con sujeto|Ver 3 · `when` con sujeto]]

> [!question] P4.7 · Expresiones en las ramas
> ¿Qué ocurre si dentro de las ramas de un `when` con argumento se emplean expresiones complejas como llamadas a métodos (por ejemplo, `s.toInt()`)?
> - a. Provoca un error de compilación, ya que las ramas solo aceptan constantes literales.
> - b. El compilador las evalúa dinámicamente en tiempo de ejecución para comprobar la igualdad con el argumento.
> - c. Requiere la inclusión de una cláusula de conversión explícita mediante `as`.
> - d. Obliga a que el argumento del `when` sea de tipo `Any` sin excepción.

> [!success]- Respuesta
>
> - b. ✅ El compilador las evalúa dinámicamente en tiempo de ejecución para comprobar la igualdad con el argumento.
>
> *Por qué:* las ramas admiten expresiones cualquiera, no solo constantes. Se evalúan en ejecución y se comparan con el sujeto. [[04 - Estructuras básicas#3. `when` con sujeto|Ver 3 · `when` con sujeto]]

> [!question] P4.8 · is en when → smart cast
> ¿Qué ventaja aporta el uso de la verificación de tipo `is` dentro de las ramas de una estructura `when`?
> - a. Aplica automáticamente 'smart cast', permitiendo acceder a miembros del tipo verificado sin hacer casteo explícito.
> - b. Convierte la variable evaluada en un tipo inmutable de forma permanente en todo el archivo.
> - c. Permite modificar el tipo subyacente del objeto en la memoria heap.
> - d. Evita la necesidad de declarar la rama `else` incluso si el `when` se usa como expresión.

> [!success]- Respuesta
>
> - a. ✅ Aplica automáticamente 'smart cast', permitiendo acceder a miembros del tipo verificado sin hacer casteo explícito.
>
> *Por qué:* tras `is Tipo ->`, dentro de esa rama la variable ya se trata como `Tipo` sin hacer cast. No quita la obligación del `else` (d). [[04 - Estructuras básicas#3. `when` con sujeto|Ver 3 · `when` con sujeto]]

> [!question] P4.9 · when expresión exhaustivo
> Cuando la estructura `when` se utiliza como **expresión**, ¿cuál es una regla fundamental que exige el compilador?
> - a. Debe incluir la instrucción `return` en cada una de sus ramas.
> - b. Debe retornar siempre un objeto de tipo `String`.
> - c. No puede contener más de tres ramas condicionales para evitar problemas de rendimiento.
> - d. Debe ser estrictamente exhaustiva, cubriendo todos los casos posibles o incluyendo una rama `else`.

> [!success]- Respuesta
>
> - d. ✅ Debe ser estrictamente exhaustiva, cubriendo todos los casos posibles o incluyendo una rama `else`.
>
> *Por qué:* un `when` usado como expresión tiene que cubrir todos los casos o llevar `else`, porque siempre tiene que devolver algo. [[04 - Estructuras básicas#4. `when` como expresión|Ver 4 · `when` como expresión]]

> [!question] P4.10 · when de sentencia que debe ser exhaustivo
> ¿En cuál de los siguientes casos una sentencia `when` (utilizada como **sentencia**, no como expresión) generará un error de compilación si no cubre todas las opciones posibles ni incluye una rama `else`?
> - a. Cuando el argumento evaluado es de tipo `Int`.
> - b. Cuando el argumento evaluado es de tipo `String`.
> - c. Cuando el argumento evaluado es un `Boolean` o una 'sealed class' (sealed when).
> - d. Cuando la sentencia contiene más de 10 ramas diferentes.

> [!success]- Respuesta
>
> - c. ✅ Cuando el argumento evaluado es un `Boolean` o una 'sealed class' (sealed when).
>
> *Por qué:* con sujeto `Boolean`, `enum` o `sealed`, desde Kotlin 1.7 hasta el `when` de sentencia tiene que ser exhaustivo. Con `Int` o `String` no hace falta. [[04 - Estructuras básicas#4. `when` como expresión|Ver 4 · `when` como expresión]]

> [!question] P4.11 · Condiciones de guarda
> ¿Qué característica introducida en Kotlin 2.2.0 permite añadir condiciones lógicas secundarias dentro de las ramas de un `when` que posee sujeto?
> - a. Los operadores de coincidencia difusa `where`.
> - b. Las condiciones de guarda ('guard conditions'), anteponiendo la palabra reservada `if`.
> - c. Los modificadores de rama 'when check'.
> - d. Las expresiones de rescate o 'catch conditions'.

> [!success]- Respuesta
>
> - b. ✅ Las condiciones de guarda ('guard conditions'), anteponiendo la palabra reservada `if`.
>
> *Por qué:* desde Kotlin 2.2 una rama puede añadir `if condición` tras la coincidencia principal: `is Cat if !cat.hunter ->`. [[04 - Estructuras básicas#5. Condiciones de guarda en `when`|Ver 5 · Condiciones de guarda en `when`]]

> [!question] P4.12 · Smart cast en la guarda
> En una expresión `when` que utiliza una condición de guarda como `is Animal.Cat if !animal.mouseHunter ->`, ¿qué ocurre con la evaluación del smart cast dentro de la guarda?
> - a. El smart cast solo se aplica en el cuerpo de la rama pero falla si se usa dentro de la propia guarda.
> - b. El smart cast convierte la variable a tipo `Any` para evitar fallos de memoria.
> - c. No hay smart cast dentro de la guarda, por lo que exige hacer un cast explícito con `as`.
> - d. El smart cast se aplica correctamente en la condición de guarda respecto a la coincidencia principal previa.

> [!success]- Respuesta
>
> - d. ✅ El smart cast se aplica correctamente en la condición de guarda respecto a la coincidencia principal previa.
>
> *Por qué:* la guarda ya ve la variable con el tipo comprobado por la coincidencia principal, así que se pueden usar sus miembros sin `as`. [[04 - Estructuras básicas#5. Condiciones de guarda en `when`|Ver 5 · Condiciones de guarda en `when`]]

> [!question] P4.13 · else con guardas
> ¿A qué elemento del código queda asociado siempre el bloque `else` cuando se utilizan condiciones de guarda en una expresión `when`?
> - a. A la condición de guarda (`if`) de la rama inmediatamente anterior.
> - b. Queda deshabilitado, requiriendo usar sintaxis de 'else if' en cada guarda.
> - c. Al bloque `when` completo, sirviendo de alternativa si ninguna rama (condición principal + guarda) coincide.
> - d. Solo se evalúa si la guarda lanza una excepción de tipo `NullPointerException`.

> [!success]- Respuesta
>
> - c. ✅ Al bloque `when` completo, sirviendo de alternativa si ninguna rama (condición principal + guarda) coincide.
>
> *Por qué:* `else` es la rama de todo el `when`: se ejecuta si no encaja ninguna rama (coincidencia principal más guarda). [[04 - Estructuras básicas#5. Condiciones de guarda en `when`|Ver 5 · Condiciones de guarda en `when`]]

> [!question] P4.14 · Guarda con varias condiciones
> ¿En cuál de las siguientes situaciones **NO** se permite usar una condición de guarda (`if`) en una estructura `when`?
> - a. Cuando el `when` se utiliza como una sentencia en lugar de como una expresión.
> - b. Cuando el argumento del `when` es de tipo `String`.
> - c. Cuando se listan múltiples condiciones separadas por una coma en la misma rama (por ejemplo, `0, 1 ->`).
> - d. Cuando la rama comprueba el tipo de un objeto mediante `is`.

> [!success]- Respuesta
>
> - c. ✅ Cuando se listan múltiples condiciones separadas por una coma en la misma rama (por ejemplo, `0, 1 ->`).
>
> *Por qué:* no se puede poner una guarda en una rama que lista varios valores separados por comas (`0, 1 if ... ->`). Sí se puede en las ramas con `is` (d) o con `String` (b). [[04 - Estructuras básicas#5. Condiciones de guarda en `when`|Ver 5 · Condiciones de guarda en `when`]]

> [!question] P4.15 · Qué se puede iterar
> ¿Qué requisito debe cumplir cualquier objeto para poder ser iterado directamente mediante un bucle `for (elem in objeto)` en Kotlin?
> - a. Debe implementar la interfaz `Comparable`.
> - b. Debe heredar obligatoriamente de la clase `ArrayList`.
> - c. Debe ser de un tipo numérico primitivo o un array estático.
> - d. Debe proporcionar un método `iterator(): Iterator<T>`, habitualmente implementando la interfaz `Iterable<T>`.

> [!success]- Respuesta
>
> - d. ✅ Debe proporcionar un método `iterator(): Iterator<T>`, habitualmente implementando la interfaz `Iterable<T>`.
>
> *Por qué:* `for` necesita un `iterator()` (operador) que devuelva un iterador con `next()` y `hasNext()`. Lo normal es implementar `Iterable<T>`. [[04 - Estructuras básicas#6. Bucles `for` y `repeat`|Ver 6 · Bucles `for` y `repeat`]]

> [!question] P4.16 · 6 downTo 0 step 2
> Dada la expresión de rango en un bucle `for (i in 6 downTo 0 step 2)`, ¿cuál será la secuencia exacta de valores impresos?
> - a. 6, 4, 2, 0
> - b. 6, 4, 2
> - c. 0, 2, 4, 6
> - d. 5, 3, 1

> [!success]- Respuesta
>
> - a. ✅ 6, 4, 2, 0
>
> *Por qué:* baja desde 6 hasta 0, incluido, de dos en dos: 6, 4, 2, 0. [[04 - Estructuras básicas#6. Bucles `for` y `repeat`|Ver 6 · Bucles `for` y `repeat`]]

> [!question] P4.17 · .. frente a until
> ¿Cuál es la diferencia de comportamiento entre los operadores de rango `1..10` y `1 until 10` (o `1..<10`) al ser recorridos en un bucle `for`?
> - a. `1..10` incluye el número 10 (rango cerrado), mientras que '1 until 10' lo excluye (extremo derecho abierto).
> - b. '1 until 10' solo funciona con números reales de punto flotante.
> - c. `1..10` es descendente mientras que '1 until 10' es ascendente.
> - d. No existe ninguna diferencia; ambas expresiones producen secuencias idénticas.

> [!success]- Respuesta
>
> - a. ✅ `1..10` incluye el número 10 (rango cerrado), mientras que '1 until 10' lo excluye (extremo derecho abierto).
>
> *Por qué:* `1..10` incluye el 10; `1 until 10` y `1..<10` lo dejan fuera. [[04 - Estructuras básicas#6. Bucles `for` y `repeat`|Ver 6 · Bucles `for` y `repeat`]]

> [!question] P4.18 · withIndex()
> Si se desea iterar sobre una colección obteniendo tanto el índice como el valor de cada elemento usando la sintaxis de desestructuración, ¿qué método debe invocarse sobre la colección?
> - a. `collection.withIndex()`
> - b. `collection.indices()`
> - c. `collection.toIndexedList()`
> - d. `collection.zipWithPositions()`

> [!success]- Respuesta
>
> - a. ✅ `collection.withIndex()`
>
> *Por qué:* `for ((i, v) in lista.withIndex())` da pares índice-valor. `indices` es una propiedad que da solo los índices (b). [[04 - Estructuras básicas#6. Bucles `for` y `repeat`|Ver 6 · Bucles `for` y `repeat`]]

> [!question] P4.19 · repeat empieza en 0
> ¿Qué valor toma el argumento del índice en la primera iteración de la función `repeat(times) { index -> ... }`?
> - a. 0
> - b. El valor del parámetro `times`.
> - c. -1
> - d. 1

> [!success]- Respuesta
>
> - a. ✅ 0
>
> *Por qué:* el índice de `repeat` va de 0 a `times - 1`. [[04 - Estructuras básicas#6. Bucles `for` y `repeat`|Ver 6 · Bucles `for` y `repeat`]]

> [!question] P4.20 · forEach frente a forEachIndexed
> ¿Cuál es la diferencia fundamental entre los métodos de colección `forEach(lambda)` y `forEachIndexed(lambda)`?
> - a. `forEach` permite usar `break` no local mientras que `forEachIndexed` lo prohíbe.
> - b. `forEachIndexed` solo puede utilizarse sobre arrays de tipo primitivo.
> - c. La lambda de `forEachIndexed` recibe dos argumentos: el índice entero y el elemento actual.
> - d. `forEach` crea una copia mutable de la lista antes de iterar.

> [!success]- Respuesta
>
> - c. ✅ La lambda de `forEachIndexed` recibe dos argumentos: el índice entero y el elemento actual.
>
> *Por qué:* la lambda de `forEachIndexed` recibe `(index, element)`; la de `forEach` solo recibe el elemento. [[04 - Estructuras básicas#6. Bucles `for` y `repeat`|Ver 6 · Bucles `for` y `repeat`]]

> [!question] P4.21 · try como expresión
> ¿Cómo se comporta la estructura `try-catch` cuando es utilizada como **expresión** en Kotlin?
> - a. Devuelve el valor de la última expresión del bloque `try` si no hay error, o del bloque `catch` si se captura una excepción.
> - b. El valor retornado proviene exclusivamente del bloque `finally`.
> - c. Lanza un error de compilación si no se asigna explícitamente dentro del bloque `try`.
> - d. Devuelve siempre un objeto de tipo `Throwable`.

> [!success]- Respuesta
>
> - a. ✅ Devuelve el valor de la última expresión del bloque `try` si no hay error, o del bloque `catch` si se captura una excepción.
>
> *Por qué:* vale la última expresión del `try` si todo va bien, o la del `catch` si salta la excepción. El `finally` no cambia el valor (b). [[04 - Estructuras básicas#8. Excepciones|Ver 8 · Excepciones]]

> [!question] P4.22 · Sin checked exceptions
> ¿Cuál es la postura del lenguaje Kotlin con respecto a las excepciones comprobadas (_checked exceptions_) presentes en Java?
> - a. En Kotlin no existen las 'checked exceptions', por lo que nunca es obligatorio capturar una excepción con `try-catch`.
> - b. Kotlin las mantiene y exige declararlas con `throws` en cada función.
> - c. Las convierte automáticamente en errores de compilación fatales.
> - d. Solo se permiten 'checked exceptions' dentro de las expresiones `when`.

> [!success]- Respuesta
>
> - a. ✅ En Kotlin no existen las 'checked exceptions', por lo que nunca es obligatorio capturar una excepción con `try-catch`.
>
> *Por qué:* Kotlin no tiene excepciones comprobadas: nunca obliga a capturarlas ni a declarar `throws`. [[04 - Estructuras básicas#8. Excepciones|Ver 8 · Excepciones]]

> [!question] P4.23 · throw es Nothing
> ¿Cuál es el tipo de retorno de la expresión `throw Exception(...)` en el sistema de tipos de Kotlin y qué permite esto?
> - a. Retorna `Boolean`, indicando si la excepción se lanzó con éxito.
> - b. Retorna `Any?`, pudiendo evaluarse como nulo en caso de fallo.
> - c. Retorna el tipo `Nothing`, lo que permite usar `throw` a la derecha de expresiones como el operador Elvis `?:`.
> - d. Retorna `Unit`, obligando a colocarla en una línea de código independiente.

> [!success]- Respuesta
>
> - c. ✅ Retorna el tipo `Nothing`, lo que permite usar `throw` a la derecha de expresiones como el operador Elvis `?:`.
>
> *Por qué:* `throw` es una expresión de tipo `Nothing`, así que se puede usar donde se espera cualquier tipo: `val n = x ?: throw ...`. [[04 - Estructuras básicas#8. Excepciones|Ver 8 · Excepciones]]

> [!question] P4.24 · require → IllegalArgumentException
> ¿Qué excepción lanza la función de validación de precondiciones `require(condicion)` cuando su argumento se evalúa como `false`?
> - a. `NullPointerException`
> - b. `IndexOutOfBoundsException`
> - c. `IllegalStateException`
> - d. `IllegalArgumentException`

> [!success]- Respuesta
>
> - d. ✅ `IllegalArgumentException`
>
> *Por qué:* `require()` valida **argumentos** y lanza `IllegalArgumentException`. Es `check()` el que lanza `IllegalStateException` (c). [[04 - Estructuras básicas#8. Excepciones|Ver 8 · Excepciones]]

> [!question] P4.25 · check → IllegalStateException
> ¿Cuál es el propósito principal de la función estándar `check(condicion)` y qué excepción produce si la condición no se cumple?
> - a. Comprobar si una lista está vacía; lanza `NoSuchElementException`.
> - b. Validar los argumentos que recibe una función; lanza `IllegalArgumentException`.
> - c. Validar el estado interno de un objeto o componente; lanza `IllegalStateException`.
> - d. Verificar si una referencia es nula; lanza `NullPointerException`.

> [!success]- Respuesta
>
> - c. ✅ Validar el estado interno de un objeto o componente; lanza `IllegalStateException`.
>
> *Por qué:* `check()` valida el **estado** del objeto y lanza `IllegalStateException`. La de argumentos es `require` (b). [[04 - Estructuras básicas#8. Excepciones|Ver 8 · Excepciones]]

> [!question] P4.26 · error()
> ¿Cuál es la función de la librería estándar de Kotlin utilizada para señalar una situación irrecuperable o de error de lógica interna que 'nunca debería ocurrir' y qué tipo de retorno tiene?
> - a. La función `error(message)` que retorna el tipo `Nothing`.
> - b. La función `fail(message)` que retorna `Unit`.
> - c. La función `panic(message)` que retorna `Any`.
> - d. La función `stop(message)` que retorna `Nothing?`.

> [!success]- Respuesta
>
> - a. ✅ La función `error(message)` que retorna el tipo `Nothing`.
>
> *Por qué:* `error(message)` lanza un `IllegalStateException` y devuelve `Nothing`. `fail`, `panic` y `stop` no existen en la biblioteca estándar. [[04 - Estructuras básicas#8. Excepciones|Ver 8 · Excepciones]]

> [!question] P4.27 · finally siempre
> En una estructura `try-catch-finally`, ¿cuál es el comportamiento garantizado del bloque `finally`?
> - a. Se ejecuta siempre, ocurra o no una excepción, e incluso si se realiza un `return` desde el `try` o el `catch`.
> - b. Sustituye al valor devuelto por el bloque `try` cuando `try` se usa como expresión.
> - c. Se ejecuta únicamente si se produjo una excepción en el bloque `try`.
> - d. Solo se ejecuta si el compilador detecta una 'checked exception'.

> [!success]- Respuesta
>
> - a. ✅ Se ejecuta siempre, ocurra o no una excepción, e incluso si se realiza un `return` desde el `try` o el `catch`.
>
> *Por qué:* `finally` se ejecuta siempre: haya excepción o no, e incluso si hay un `return` en `try` o en `catch`. No da el valor de la expresión (b). [[04 - Estructuras básicas#8. Excepciones|Ver 8 · Excepciones]]

> [!question] P4.28 · Rama sin valor → Unit
> Si una expresión `if` con bloques de código contiene una rama cuyo bloque no tiene expresiones finales de valor (o termina con una sentencia como una asignación), ¿cuál es el tipo del valor retornado por esa rama?
> - a. `Any?`
> - b. `Nothing`
> - c. `Null`
> - d. `Unit`

> [!success]- Respuesta
>
> - d. ✅ `Unit`
>
> *Por qué:* si la última línea de la rama no es una expresión (una asignación, por ejemplo), esa rama vale `Unit`. [[04 - Estructuras básicas#1. La estructura `if`|Ver 1 · La estructura `if`]]

> [!question] P4.29 · else obligatorio
> Dada la siguiente expresión en Kotlin:
> `val price = when {   x in 1..10 -> "barato"   x > 30 -> "caro"   else -> "normal"   }`
> ¿Por qué es obligatoria la rama `else` en este código?
> - a. Porque el operador `in` no se puede usar sin un `else` de respaldo.
> - b. Porque los textos de retorno son `String` y deben normalizarse.
> - c. Porque la variable `x` no se pasó como sujeto o argumento entre paréntesis dentro de `when(x)`.
> - d. Porque al asignarse a la variable `price`, el `when` actúa como expresión y debe ser exhaustivo.

> [!success]- Respuesta
>
> - d. ✅ Porque al asignarse a la variable `price`, el `when` actúa como expresión y debe ser exhaustivo.
>
> *Por qué:* como el resultado se guarda en `price`, el `when` es una expresión y tiene que ser exhaustivo. Sin sujeto, el compilador no puede saber si están todos los casos. [[04 - Estructuras básicas#4. `when` como expresión|Ver 4 · `when` como expresión]]

> [!question] P4.30 · break y continue
> ¿Qué ocurre al intentar utilizar la instrucción `break` o `continue` dentro de un bucle `for` convencional en Kotlin?
> - a. Solo se pueden utilizar si el bucle opera sobre un array de tipo primitivo.
> - b. Están totalmente prohibidas en Kotlin y se deben sustituir por excepciones.
> - c. Obligan a que la función que contiene el bucle sea declarada con el modificador `inline`.
> - d. Funcionan de manera similar a Java, permitiendo interrumprir el bucle o saltar a la siguiente iteración.

> [!success]- Respuesta
>
> - d. ✅ Funcionan de manera similar a Java, permitiendo interrumprir el bucle o saltar a la siguiente iteración.
>
> *Por qué:* funcionan igual que en Java: `break` sale del bucle y `continue` salta a la siguiente vuelta. [[04 - Estructuras básicas#7. Bucles `while`, `break` y `continue`|Ver 7 · Bucles `while`, `break` y `continue`]]

> [!question] P4.31 · repeat(0)
> ¿Cuál es el resultado de ejecutar la función `repeat(0) { println("Hola") }`?
> - a. Lanza una excepción de tipo `IllegalArgumentException`.
> - b. Imprime "Hola" exactamente una vez.
> - c. No ejecuta el bloque de código en ningún momento.
> - d. Produce un bucle infinito.

> [!success]- Respuesta
>
> - c. ✅ No ejecuta el bloque de código en ningún momento.
>
> *Por qué:* con 0 repeticiones, el bloque no se ejecuta ninguna vez. [[04 - Estructuras básicas#6. Bucles `for` y `repeat`|Ver 6 · Bucles `for` y `repeat`]]

> [!question] P4.32 · Smart cast tras is
> En una estructura `when` que evalúa un objeto respecto a su tipo con `is`, ¿cuál es la razón por la que el siguiente código funciona sin castings explícitos?
> `when(x) { is String -> println(x.length) }`
> - a. Debido a la técnica de 'smart cast', donde el compilador convierte automáticamente `x` a `String` dentro del cuerpo de esa rama.
> - b. Porque Kotlin realiza una conversión reflexiva dinámica en tiempo de ejecución para cada propiedad.
> - c. Porque el parámetro de `when` es una variable de referencia mutable.
> - d. Porque `length` es una propiedad global de la clase `Any`.

> [!success]- Respuesta
>
> - a. ✅ Debido a la técnica de 'smart cast', donde el compilador convierte automáticamente `x` a `String` dentro del cuerpo de esa rama.
>
> *Por qué:* dentro de la rama `is String`, el compilador trata `x` como `String` (*smart cast*), y por eso `x.length` compila. [[04 - Estructuras básicas#3. `when` con sujeto|Ver 3 · `when` con sujeto]]

> [!question] P4.33 · if con ramas de tipos distintos
> Si se define una variable con `val result = if (c) 10 else "Diez"`, ¿de qué tipo infiere el compilador que es la variable `result`?
> - a. Provoca un error de compilación por inconsistencia de tipos entre las ramas.
> - b. `String`
> - c. `Int`
> - d. `Any`

> [!success]- Respuesta
>
> - d. ✅ `Any`
>
> *Por qué:* cuando las ramas tienen tipos distintos (`Int` y `String`), se infiere el supertipo común más cercano: `Any`. No da error (a). [[04 - Estructuras básicas#1. La estructura `if`|Ver 1 · La estructura `if`]]

> [!question] P4.34 · val del do visible en el while
> ¿Qué ocurre si dentro de un bucle `do..while` se declara una variable usando `val y = retrieveData()` dentro del bloque `do` y se intenta evaluar esa variable `y` en la condición de cierre del `while (y != null)`?
> - a. Obliga a declarar la variable `y` como `var` en lugar de `val`.
> - b. El código funciona correctamente porque el cuerpo de `do` comparte ámbito con la condición `while`.
> - c. Ocurre un error de tiempo de ejecución (`NullPointerException`).
> - d. Produce un error de compilación porque la variable `y` no es visible fuera de las llaves del `do`.

> [!success]- Respuesta
>
> - b. ✅ El código funciona correctamente porque el cuerpo de `do` comparte ámbito con la condición `while`.
>
> *Por qué:* en Kotlin, las variables declaradas dentro del `do` **se ven** en la condición del `while`: `do { val y = ... } while (y != null)` compila. [[04 - Estructuras básicas#7. Bucles `while`, `break` y `continue`|Ver 7 · Bucles `while`, `break` y `continue`]]

> [!question] P4.35 · Rango ..\<
> ¿Cómo se debe formar una progresión entera que vaya en sentido ascendente pero excluya explícitamente el límite superior utilizando el operador introducido en Kotlin 1.8?
> - a. `1 to 10`
> - b. `1..10.withoutLast()`
> - c. `1..10 step -1`
> - d. `1..<10`

> [!success]- Respuesta
>
> - d. ✅ `1..<10`
>
> *Por qué:* `1..<10` va de 1 a 9, sin el 10. `1 to 10` crea un `Pair` (a). [[04 - Estructuras básicas#6. Bucles `for` y `repeat`|Ver 6 · Bucles `for` y `repeat`]]

> [!question] P4.36 · indices
> Dada una colección `val students = listOf("Baldomero", "Germán", "Ginés")`, ¿cuál es la forma correcta de recorrer sus índices mediante la propiedad nativa de las colecciones?
> - a. `for (i in students.length)`
> - b. `for (i in students.indices)`
> - c. `for (i in 0..students.size)`
> - d. `for (i in students.range)`

> [!success]- Respuesta
>
> - b. ✅ `for (i in students.indices)`
>
> *Por qué:* `lista.indices` es el rango de índices válidos (`0..size-1`). `0..students.size` se pasaría uno (c), y `length` es de `String` (a). [[04 - Estructuras básicas#6. Bucles `for` y `repeat`|Ver 6 · Bucles `for` y `repeat`]]

> [!question] P4.37 · !in
> ¿Qué operador se utiliza para comprobar la **no** pertenencia de un valor dentro de un rango determinado?
> - a. `!=`
> - b. `not in`
> - c. `!in`
> - d. `out`

> [!success]- Respuesta
>
> - c. ✅ `!in`
>
> *Por qué:* `!in` comprueba que algo **no** está: `x !in 1..10`. `not in` no existe. [[04 - Estructuras básicas#6. Bucles `for` y `repeat`|Ver 6 · Bucles `for` y `repeat`]]

> [!question] P4.38 · else = default
> En el contexto de la sentencia `when`, ¿cuál es el equivalente conceptual de la cláusula `default` presente en el `switch` de lenguajes como C o Java?
> - a. La rama `else`
> - b. La rama `catch`
> - c. La rama `otherwise`
> - d. La rama `final`

> [!success]- Respuesta
>
> - a. ✅ La rama `else`
>
> *Por qué:* `else` hace en `when` lo que `default` en `switch`. [[04 - Estructuras básicas#2. `when` como selección de condiciones|Ver 2 · `when` como selección de condiciones]]

> [!question] P4.39 · if sentencia sin else
> ¿Qué ocurre si una función contiene el siguiente código e intenta compilarse?
> `fun demo(x: Int) {   if (x > 0) {   println("Positivo")   }   }`
> - a. El compilador sustituye el `if` por un bucle `while`.
> - b. Lanza una excepción `IllegalArgumentException` en tiempo de ejecución si `x` es negativo.
> - c. Falla la compilación porque exige poner la rama `else`.
> - d. Compila perfectamente, ya que cuando `if` se usa como sentencia (no como expresión), la rama `else` no es obligatoria.

> [!success]- Respuesta
>
> - d. ✅ Compila perfectamente, ya que cuando `if` se usa como sentencia (no como expresión), la rama `else` no es obligatoria.
>
> *Por qué:* como sentencia, el `if` no necesita `else`: compila sin problema. [[04 - Estructuras básicas#1. La estructura `if`|Ver 1 · La estructura `if`]]

> [!question] P4.40 · repeat(times)
> En Kotlin, cuando se desea realizar una acción un número fijo de veces de forma funcional y concisa sin declarar bucles explícitos, ¿qué función global de la biblioteca estándar se suele utilizar?
> - a. `doTimes(times) { ... }`
> - b. `execute(times) { ... }`
> - c. `loop(times) { ... }`
> - d. `repeat(times) { ... }`

> [!success]- Respuesta
>
> - d. ✅ `repeat(times) { ... }`
>
> *Por qué:* `repeat(n) { ... }` ejecuta el bloque `n` veces. Las demás funciones no existen. [[04 - Estructuras básicas#6. Bucles `for` y `repeat`|Ver 6 · Bucles `for` y `repeat`]]

> [!question] P4.41 · Smart cast en when
> Dada la sentencia `when (x)` donde `x` es de tipo `Any`, ¿qué sucede dentro de la rama `is String -> println(x.length)` si `x` contiene efectivamente un String?
> - a. El compilador lanza un error sugerido pidiendo cambiar el `when` por un `if-else`.
> - b. La variable `x` se convierte en `String` en toda la función contenedora.
> - c. Se puede acceder directamente a `x.length` debido a que Kotlin realiza un 'smart cast' automático a `String` dentro del ámbito de esa rama.
> - d. Es necesario escribir `(x as String).length` para poder acceder a la propiedad.

> [!success]- Respuesta
>
> - c. ✅ Se puede acceder directamente a `x.length` debido a que Kotlin realiza un 'smart cast' automático a `String` dentro del ámbito de esa rama.
>
> *Por qué:* en la rama `is String`, `x` se trata como `String` solo dentro de esa rama. No hace falta el `as` (d), y no cambia el tipo en el resto de la función (b). [[04 - Estructuras básicas#3. `when` con sujeto|Ver 3 · `when` con sujeto]]

> [!question] P4.42 · Por qué preferir when
> ¿Cuál es la razón principal por la que se prefiere utilizar `when` en lugar de una secuencia de `if else if` anidados cuando se evalúan múltiples condiciones independientes?
> - a. Porque 'if else if' está desaprobado (`deprecated`) a partir de Kotlin 1.5.
> - b. Porque `when` está mejor adaptado a múltiples condiciones, mejora sensiblemente la legibilidad del código y evita errores de sintaxis en anidaciones complejas.
> - c. Porque 'if else if' exige obligatoriamente incluir llamadas a `print()`.
> - d. Porque `when` se ejecuta siempre en paralelo en la GPU.

> [!success]- Respuesta
>
> - b. ✅ Porque `when` está mejor adaptado a múltiples condiciones, mejora sensiblemente la legibilidad del código y evita errores de sintaxis en anidaciones complejas.
>
> *Por qué:* se adapta mejor a varias condiciones y queda más legible. `if-else-if` no está obsoleto (a). [[04 - Estructuras básicas#2. `when` como selección de condiciones|Ver 2 · `when` como selección de condiciones]]

> [!question] P4.43 · Excepción no capturada en try
> ¿Qué ocurre si dentro del cuerpo de un bloque `try` que es utilizado como expresión se produce una excepción no capturada por ningún bloque `catch`?
> - a. La expresión adopta el valor de retorno predeterminado del bloque `finally`.
> - b. El programa ignora el error y asigna `Unit` a la variable.
> - c. La excepción se propaga hacia arriba en la pila de llamadas e interrumpe la asignación de la expresión.
> - d. La expresión evalúa automáticamente a `null`.

> [!success]- Respuesta
>
> - c. ✅ La excepción se propaga hacia arriba en la pila de llamadas e interrumpe la asignación de la expresión.
>
> *Por qué:* la excepción sale hacia arriba por la pila de llamadas y la asignación no llega a hacerse. [[04 - Estructuras básicas#8. Excepciones|Ver 8 · Excepciones]]

> [!question] P4.44 · for sobre un Map
> Al iterar un mapa mediante un bucle `for` en Kotlin, ¿qué objeto o estructura se recibe en cada paso de iteración por defecto?
> - a. Únicamente los valores del mapa (`Collection`).
> - b. Un objeto de tipo `IndexedValue`.
> - c. Únicamente las claves del mapa (`Set`).
> - d. Un par clave-valor representado por `Map.Entry` que puede desestructurarse como `(key, value)`.

> [!success]- Respuesta
>
> - d. ✅ Un par clave-valor representado por `Map.Entry` que puede desestructurarse como `(key, value)`.
>
> *Por qué:* cada vuelta recibe un `Map.Entry`, que se puede desestructurar: `for ((k, v) in map)`. [[04 - Estructuras básicas#6. Bucles `for` y `repeat`|Ver 6 · Bucles `for` y `repeat`]]

> [!question] P4.45 · requireNotNull frente a !!
> ¿Cuál es la función principal de la llamada `requireNotNull(valor)` en comparación con el operador `!!`?
> - a. Hace lo mismo pero es más lenta porque utiliza reflexión.
> - b. Inspecciona la referencia nula y lanza una `IllegalArgumentException` descriptiva en lugar de una opaca `NullPointerException`.
> - c. Convierte la variable nula en una cadena vacía automáticamente.
> - d. Devuelve siempre un tipo de datos `Any?`.

> [!success]- Respuesta
>
> - b. ✅ Inspecciona la referencia nula y lanza una `IllegalArgumentException` descriptiva en lugar de una opaca `NullPointerException`.
>
> *Por qué:* `requireNotNull` lanza un `IllegalArgumentException` con un mensaje claro, en vez del `NullPointerException` genérico de `!!`. Además hace *smart cast*. [[04 - Estructuras básicas#8. Excepciones|Ver 8 · Excepciones]]

> [!question] P4.46 · Tipo de i en 1..3
> Dada la declaración `for (i in 1..3)`, ¿cuál es el tipo implícito de la variable de iteración `i`?
> - a. `Int`
> - b. `Any`
> - c. `Number`
> - d. `Long`

> [!success]- Respuesta
>
> - a. ✅ `Int`
>
> *Por qué:* `1..3` es un `IntRange`, así que `i` es `Int`. [[04 - Estructuras básicas#6. Bucles `for` y `repeat`|Ver 6 · Bucles `for` y `repeat`]]

> [!question] P4.47 · Operadores lógicos en guardas
> ¿Qué ocurre si en una expresión `when` con condiciones de guarda se combinan operadores booleanos como `&&` o `||` dentro de la guarda?
> - a. Obliga a utilizar la palabra reservada `else` dentro de la misma línea.
> - b. Se pueden combinar múltiples condiciones, siendo muy recomendable usar paréntesis para evitar confusiones de precedencia.
> - c. Está prohibido combinar más de una condición lógica dentro de una guarda.
> - d. La guarda se evalúa en tiempo de compilación y no en tiempo de ejecución.

> [!success]- Respuesta
>
> - b. ✅ Se pueden combinar múltiples condiciones, siendo muy recomendable usar paréntesis para evitar confusiones de precedencia.
>
> *Por qué:* una guarda admite condiciones combinadas, y conviene poner paréntesis para que no haya dudas de precedencia. [[04 - Estructuras básicas#5. Condiciones de guarda en `when`|Ver 5 · Condiciones de guarda en `when`]]

> [!question] P4.48 · if como sentencia
> Si tenemos el siguiente bloque de código:
> `var max = a`
> `if (a < b) max = b`
> ¿A qué estilo sintáctico equivale este enfoque en Kotlin?
> - a. Uso de `if` como una expresión pura de asignación.
> - b. Uso de `if` con evaluación perezosa.
> - c. Uso de un bloque de inicialización desacoplado.
> - d. Uso tradicional de `if` como una sentencia de control de flujo.

> [!success]- Respuesta
>
> - d. ✅ Uso tradicional de `if` como una sentencia de control de flujo.
>
> *Por qué:* aquí el `if` es una sentencia de control: ejecuta o no una asignación. Como expresión sería `val max = if (a < b) b else a`. [[04 - Estructuras básicas#1. La estructura `if`|Ver 1 · La estructura `if`]]

> [!question] P4.49 · Sin for estilo C
> ¿Por qué el siguiente código genera un error en Kotlin?
> `for (i = 0; i < 10; i++) { ... }`
> - a. Porque la condición `i < 10` debe encerrarse entre llaves.
> - b. Porque Kotlin no proporciona la estructura de bucle `for` tradicional basada en índices estilo Java; en su lugar usa bucles `for-in` sobre iterables o rangos.
> - c. Porque la variable `i` debe ser declarada previamente con `var`.
> - d. Porque el operador `++` está prohibido en bucles.

> [!success]- Respuesta
>
> - b. ✅ Porque Kotlin no proporciona la estructura de bucle `for` tradicional basada en índices estilo Java; en su lugar usa bucles `for-in` sobre iterables o rangos.
>
> *Por qué:* Kotlin no tiene el `for (init; cond; inc)` de Java: el `for` recorre rangos o iterables (`for (i in 0 until 10)`). [[04 - Estructuras básicas#6. Bucles `for` y `repeat`|Ver 6 · Bucles `for` y `repeat`]]

> [!question] P4.50 · error() a la derecha de ?:
> En el contexto de la función `performOperation` vista en los ejemplos del material, ¿cuál es el beneficio de colocar `error(...)` a la derecha del operador Elvis `?:`?
> - a. Obliga a la función contenedora a volverse asíncrona.
> - b. Dado que `error()` devuelve el tipo `Nothing`, encaja en cualquier tipo esperado por la expresión a la izquierda (como `Int`) al tiempo que gestiona el estado inválido.
> - c. Permite retornar un número negativo por defecto en caso de nulo.
> - d. Evita tener que capturar la excepción en cualquier bloque `try-catch`.

> [!success]- Respuesta
>
> - b. ✅ Dado que `error()` devuelve el tipo `Nothing`, encaja en cualquier tipo esperado por la expresión a la izquierda (como `Int`) al tiempo que gestiona el estado inválido.
>
> *Por qué:* `error()` devuelve `Nothing`, que encaja con cualquier tipo de la izquierda (por ejemplo `Int`), y lanza la excepción si el valor es `null`. [[04 - Estructuras básicas#8. Excepciones|Ver 8 · Excepciones]]

> [!question] P4.51 · else if en when
> Dada la siguiente estructura de código con condiciones de guarda:
> `when (animalType) {`
> `"Cat" if !isMouseHunter -> feedCat()`
> `else if eatsPlants(animalType) -> giveLettuce()`
> `}`
> ¿Qué representa la sintaxis `else if` dentro de las ramas de este `when`?
> - a. Una directiva para forzar la iteración de un bucle condicional.
> - b. Un operador que convierte `animalType` a un valor de tipo booleano.
> - c. Un error de sintaxis, ya que 'else if' no se puede usar dentro de `when`.
> - d. Una condición de guarda secundaria que se evalúa si ninguna de las ramas/guardas anteriores coincidió.

> [!success]- Respuesta
>
> - d. ✅ Una condición de guarda secundaria que se evalúa si ninguna de las ramas/guardas anteriores coincidió.
>
> *Por qué:* `else if condición ->` es una guarda en la rama `else`: se mira solo si no ha encajado ninguna rama anterior. [[04 - Estructuras básicas#5. Condiciones de guarda en `when`|Ver 5 · Condiciones de guarda en `when`]]

### Tema 5 · Operaciones con tipos nullables en Kotlin

Apuntes del tema: [[05 - Operaciones con tipos nullables]]

> [!question] P5.1 · Requisito del smart cast
> ¿Qué requisito debe cumplir una variable de tipo nullable para que el compilador de Kotlin pueda realizar un Smart Cast automáticamente tras una comprobación `if (b != null)`?
> - a. Debe ser de un tipo básico numérico o primitivo encapsulado de la JVM.
> - b. Debe ser definida como una referencia inmutable (`val`) o ser una variable `var` no modificada después de la comprobación.
> - c. Debe implementarse obligatoriamente dentro de un bloque `try-catch` para capturar modificaciones concurrentes.
> - d. Debe declararse obligatoriamente mediante la palabra reservada `lateinit`.

> [!success]- Respuesta
>
> - b. ✅ Debe ser definida como una referencia inmutable (`val`) o ser una variable `var` no modificada después de la comprobación.
>
> *Por qué:* el compilador tiene que estar seguro de que la variable no cambia entre la comprobación y el uso: vale un `val`, o un `var` local que no se modifica después. `lateinit` no tiene nada que ver (d). [[05 - Operaciones con tipos nullables#1. Smart cast hacia tipos no nullables|Ver 1 · Smart cast hacia tipos no nullables]]

> [!question] P5.2 · Sin smart cast en un var de clase
> ¿Por qué el compilador de Kotlin no puede realizar un Smart Cast sobre una variable `var` de ámbito de clase tras comprobar que no es nula?
> - a. Porque las propiedades mutables solo aceptan conversiones explícitas mediante el operador `as`.
> - b. Porque las variables `var` no tienen métodos de acceso _getter_ y _setter_ generados automáticamente.
> - c. Porque el compilador convierte internamente todas las variables `var` al tipo `java.lang.Object` sin conservación de tipo.
> - d. Porque no existe garantía de que la variable no sea modificada desde otro hilo de ejecución entre la comprobación y la llamada al miembro.

> [!success]- Respuesta
>
> - d. ✅ Porque no existe garantía de que la variable no sea modificada desde otro hilo de ejecución entre la comprobación y la llamada al miembro.
>
> *Por qué:* una propiedad `var` la puede cambiar otro hilo (u otro código) entre el `if` y el uso, así que el compilador no se fía. Las propiedades sí tienen *getter* y *setter* (b). [[05 - Operaciones con tipos nullables#1. Smart cast hacia tipos no nullables|Ver 1 · Smart cast hacia tipos no nullables]]

> [!question] P5.3 · Smart cast tras &&
> En la expresión `if (b != null && b.length > 0)`, ¿por qué compila `b.length` sin necesidad del operador de llamada segura `?.`?
> - a. Porque las propiedades de longitud como `length` están exentas de las reglas de nulabilidad de Kotlin.
> - b. Porque la variable `b` se convierte automáticamente a tipo `Nothing` si es nula antes de llegar al segundo término.
> - c. Porque el operador `&&` convierte automáticamente la expresión lógica completa en una llamada a `b.length`.
> - d. Porque el operador de conjunción `&&` utiliza evaluación en cortocircuito y aplica Smart Cast a la derecha si la izquierda se evalúa como verdadera.

> [!success]- Respuesta
>
> - d. ✅ Porque el operador de conjunción `&&` utiliza evaluación en cortocircuito y aplica Smart Cast a la derecha si la izquierda se evalúa como verdadera.
>
> *Por qué:* por el cortocircuito, la parte derecha de `&&` solo se evalúa si `b != null` es cierto, y ahí `b` ya es `String`. [[05 - Operaciones con tipos nullables#1. Smart cast hacia tipos no nullables|Ver 1 · Smart cast hacia tipos no nullables]]

> [!question] P5.4 · Smart cast tras OR
> ¿Qué ocurre si intentamos compilar `if (b == null || b.length > 0)` cuando `b` es de tipo `String?`?
> - a. El programa se ejecuta y lanza una excepción `NullPointerException` en tiempo de ejecución.
> - b. Compila perfectamente porque `||` evalúa primero la verificación de nulos.
> - c. Se produce un error de compilación porque en la parte derecha del `||` no se ha realizado un Smart Cast hacia no nullable.
> - d. El compilador sustituye `b.length` por `0` automáticamente en la rama derecha.

> [!success]- Respuesta
>
> - b. ✅ Compila perfectamente porque `||` evalúa primero la verificación de nulos.
>
> *Por qué:* a la derecha de `||` solo se llega si la izquierda es falsa, es decir, si `b != null`. Así que ahí hay *smart cast* y compila. [[05 - Operaciones con tipos nullables#1. Smart cast hacia tipos no nullables|Ver 1 · Smart cast hacia tipos no nullables]]

> [!question] P5.5 · Tipo inferido: Int
> Dada la declaración `val b: String? = "Hola"`, ¿cuál es el tipo exacto inferido para la variable `length` en la sentencia `val length = if (b != null) b.length else 0`?
> - a. `Any`.
> - b. `Int` (no nullable).
> - c. `Nothing`.
> - d. `Int?` (nullable).

> [!success]- Respuesta
>
> - b. ✅ `Int` (no nullable).
>
> *Por qué:* en la rama `if` hay *smart cast* (`b.length` es `Int`) y la otra rama da `0`, también `Int`. El resultado es `Int` no nullable. [[05 - Operaciones con tipos nullables#1. Smart cast hacia tipos no nullables|Ver 1 · Smart cast hacia tipos no nullables]]

> [!question] P5.6 · Alternativa al smart cast: as
> ¿Qué alternativa explícita de _cast_ sugiere la documentación cuando el compilador no puede aplicar Smart Cast sobre una variable nullable?
> - a. Encadenar una llamada a la función `toTypedArray()`.
> - b. Convertir la variable en un objeto de la clase `BigInteger`.
> - c. Usar explícitamente los operadores `as` o `as?`.
> - d. Declarar la variable dentro de una interfaz `sealed`.

> [!success]- Respuesta
>
> - c. ✅ Usar explícitamente los operadores `as` o `as?`.
>
> *Por qué:* si no hay *smart cast*, se puede hacer el cast explícito con `as` (inseguro) o con `as?` (devuelve `null` si falla). [[05 - Operaciones con tipos nullables#1. Smart cast hacia tipos no nullables|Ver 1 · Smart cast hacia tipos no nullables]]

> [!question] P5.7 · No nullable ⊂ nullable
> ¿Cuál es la relación de subtipado entre un tipo no nullable y su versión nullable correspondiente en la jerarquía de tipos de Kotlin?
> - a. Son el mismo tipo para el compilador, diferenciándose únicamente mediante metadatos de anotaciones en Java.
> - b. El tipo nullable es un subtipo del tipo no nullable correspondiente.
> - c. El tipo no nullable es un subtipo del tipo nullable correspondiente.
> - d. No existe relación de subtipado; pertenecen a jerarquías totalmente independientes que heredan directamente de `Any`.

> [!success]- Respuesta
>
> - c. ✅ El tipo no nullable es un subtipo del tipo nullable correspondiente.
>
> *Por qué:* `String` es subtipo de `String?`, porque todo valor de `String` es un valor válido de `String?`. Al revés no (b). [[05 - Operaciones con tipos nullables#1. Smart cast hacia tipos no nullables|Ver 1 · Smart cast hacia tipos no nullables]]

> [!question] P5.8 · is String en when
> En una estructura `when` que evalúa una variable `x` de tipo `Any?`, ¿qué ocurre dentro de la rama `is String ->` respecto a la variable `x`?
> - a. La variable `x` se convierte al tipo `String?` manteniendo la posibilidad de ser nula.
> - b. Se lanza una excepción `ClassCastException` si `x` contenía un valor nulo antes del `when`.
> - c. Es obligatorio usar `x as String` para poder invocar miembros de `String`.
> - d. Se aplica un Smart Cast a la variable `x`, convirtiéndola automáticamente al tipo `String` dentro del bloque de esa rama.

> [!success]- Respuesta
>
> - d. ✅ Se aplica un Smart Cast a la variable `x`, convirtiéndola automáticamente al tipo `String` dentro del bloque de esa rama.
>
> *Por qué:* dentro de la rama `is String`, `x` pasa a ser `String`, no `String?`, porque un `null` no cumpliría `is String`. [[05 - Operaciones con tipos nullables#1. Smart cast hacia tipos no nullables|Ver 1 · Smart cast hacia tipos no nullables]]

> [!question] P5.9 · var local sin modificar
> Si una variable `b` es una variable local `var` de tipo `String?` y **no es modificada** en ningún momento dentro del método, ¿qué hace el compilador ante la condición `if (b != null)`?
> - a. Transforma la variable `var` en `val` en el bytecode compilado.
> - b. Aplica el Smart Cast porque la variable es _effectively final_ (efectivamente final).
> - c. Obliga a inicializar la variable con la función `requireNotNull()`.
> - d. Rechaza el Smart Cast de todos modos por el simple hecho de haber sido declarada con `var`.

> [!success]- Respuesta
>
> - b. ✅ Aplica el Smart Cast porque la variable es _effectively final_ (efectivamente final).
>
> *Por qué:* si un `var` local no se modifica, el compilador lo trata como «efectivamente final» y sí hace *smart cast*. [[05 - Operaciones con tipos nullables#1. Smart cast hacia tipos no nullables|Ver 1 · Smart cast hacia tipos no nullables]]

> [!question] P5.10 · Llamada directa sobre un nullable
> ¿Qué ocurre si se intenta llamar directamente a un método sobre una variable de tipo nullable sin usar comprobaciones, operador seguro ni cast explícito?
> - a. Se produce un error de compilación indicando que el acceso no es seguro.
> - b. Se asigna el objeto `Unit` a la llamada de manera predeterminada.
> - c. El compilador añade automáticamente el operador `?.` antes del nombre del método.
> - d. Compila correctamente, pero lanza `NullPointerException` en tiempo de ejecución si el valor es nulo.

> [!success]- Respuesta
>
> - a. ✅ Se produce un error de compilación indicando que el acceso no es seguro.
>
> *Por qué:* llamar a un método de un `T?` sin `?.`, `!!` o comprobación previa es un **error de compilación**. Kotlin no espera a la ejecución (d). [[05 - Operaciones con tipos nullables#1. Smart cast hacia tipos no nullables|Ver 1 · Smart cast hacia tipos no nullables]]

> [!question] P5.11 · ?. con null
> Dada la expresión `val length: Int? = b?.length`, ¿qué valor adopta `length` si `b` es `null`?
> - a. `0`
> - b. `null`
> - c. Lanza una excepción `NullPointerException`.
> - d. `Nothing`

> [!success]- Respuesta
>
> - b. ✅ `null`
>
> *Por qué:* si `b` es `null`, `b?.length` vale `null` sin lanzar excepción. [[05 - Operaciones con tipos nullables#2. Operador de llamada segura `?.`|Ver 2 · Operador de llamada segura `?.`]]

> [!question] P5.12 · Cadena de ?.
> ¿Cuál es el tipo de retorno final de la cadena de llamadas seguras `bob?.department?.head?.name` sabiendo que `name` es de tipo `String`?
> - a. `String?`
> - b. `String`
> - c. `Any`
> - d. `Unit?`

> [!success]- Respuesta
>
> - a. ✅ `String?`
>
> *Por qué:* si cualquier eslabón es `null`, el resultado es `null`, así que el tipo final es `String?`. [[05 - Operaciones con tipos nullables#2. Operador de llamada segura `?.`|Ver 2 · Operador de llamada segura `?.`]]

> [!question] P5.13 · ?. a la izquierda del =
> En una asignación en el lado izquierdo utilizando llamadas seguras, como `person?.department?.head = manager`, ¿qué ocurre si `person` o `department` son `null`?
> - a. Se ejecuta el método `set` correspondiente pasando `null` como argumento.
> - b. Se lanza una excepción `NullPointerException` al intentar asignar un valor sobre una referencia nula.
> - c. Se asigna el valor `manager` a una variable temporal del sistema.
> - d. La evaluación de la expresión del lado derecho y la propia asignación se omiten por completo.

> [!success]- Respuesta
>
> - d. ✅ La evaluación de la expresión del lado derecho y la propia asignación se omiten por completo.
>
> *Por qué:* si algún eslabón de la izquierda es `null`, la asignación no se hace **y la parte derecha ni siquiera se evalúa**. [[05 - Operaciones con tipos nullables#2. Operador de llamada segura `?.`|Ver 2 · Operador de llamada segura `?.`]]

> [!question] P5.14 · Errores silenciosos
> ¿Por qué el material de estudio advierte contra el uso indiscriminado de `?.` únicamente para evitar que se lancen excepciones `NullPointerException`?
> - a. Porque el operador `?.` reduce considerablemente el rendimiento de ejecución en la JVM frente a un bloque `try-catch`.
> - b. Porque obliga a que todas las variables del ámbito actual se conviertan en mutables (`var`).
> - c. Porque impide que el compilador pueda generar el código bytecode de Java correspondiente.
> - d. Porque puede generar errores silenciosos (_silent errors_), ocultando estados nulos no deseados que deberían ser gestionados o informados adecuadamente.

> [!success]- Respuesta
>
> - d. ✅ Porque puede generar errores silenciosos (_silent errors_), ocultando estados nulos no deseados que deberían ser gestionados o informados adecuadamente.
>
> *Por qué:* usar `?.` solo para que no salte el `NullPointerException` puede esconder un `null` que no debería estar ahí. El fallo se queda oculto en vez de tratarse o avisarse. [[05 - Operaciones con tipos nullables#2. Operador de llamada segura `?.`|Ver 2 · Operador de llamada segura `?.`]]

> [!question] P5.15 · obj?.reset() → Unit?
> Dada una llamada a método seguro que devuelve `Unit`, como `fun reset()` sobre una variable `obj: Printer?`, ¿cuál es el tipo de la expresión `obj?.reset()`?
> - a. `Void`
> - b. `Unit`
> - c. `Nothing?`
> - d. `Unit?`

> [!success]- Respuesta
>
> - d. ✅ `Unit?`
>
> *Por qué:* si `obj` es `null` la expresión vale `null`; si no, vale `Unit`. Así que su tipo es `Unit?`. [[05 - Operaciones con tipos nullables#2. Operador de llamada segura `?.`|Ver 2 · Operador de llamada segura `?.`]]

> [!question] P5.16 · Cuándo se evalúa la parte derecha
> En una asignación de la forma `person?.department?.head = managersPool.getManager()`, ¿en qué caso se ejecuta la función `getManager()`?
> - a. Únicamente si tanto `person` como `department` son distintos de `null`.
> - b. Solo se ejecuta si `getManager()` devuelve una referencia declarada con la palabra `val`.
> - c. Se ejecuta antes de evaluar la cadena de la izquierda para preparar el valor en memoria.
> - d. Siempre se ejecuta `getManager()`, pero el resultado se descarta si `person` es `null`.

> [!success]- Respuesta
>
> - a. ✅ Únicamente si tanto `person` como `department` son distintos de `null`.
>
> *Por qué:* en `a?.b = f()`, `f()` solo se ejecuta si todos los eslabones de la izquierda no son `null`. [[05 - Operaciones con tipos nullables#2. Operador de llamada segura `?.`|Ver 2 · Operador de llamada segura `?.`]]

> [!question] P5.17 · Qué hace ?.
> ¿Cuál de las siguientes afirmaciones describe mejor el comportamiento del operador `?.`?
> - a. Fuerza la conversión del tipo de la variable a no nullable, lanzando `NullPointerException` si es nulo.
> - b. Accede al miembro solo si la referencia no es nula; de lo contrario, devuelve `null` sin lanzar una excepción.
> - c. Comprueba el tipo del objeto en tiempo de ejecución y realiza una conversión segura sin retorno de nulos.
> - d. Evalúa la expresión a la derecha únicamente si la expresión de la izquierda resulta ser nula.

> [!success]- Respuesta
>
> - b. ✅ Accede al miembro solo si la referencia no es nula; de lo contrario, devuelve `null` sin lanzar una excepción.
>
> *Por qué:* accede al miembro si la referencia no es `null`; si lo es, devuelve `null` sin lanzar excepción. Lo de forzar y lanzar NPE es `!!` (a). [[05 - Operaciones con tipos nullables#2. Operador de llamada segura `?.`|Ver 2 · Operador de llamada segura `?.`]]

> [!question] P5.18 · Acceso directo a un nullable
> Dada la sentencia `val name: String? = person?.name`, ¿qué ocurre si se elimina el signo `?` dejando `val name: String? = person.name` siendo `person` de tipo `Person?`?
> - a. La variable `name` recibe el valor `null` por omisión.
> - b. Ocurre un error de compilación porque no se puede acceder directamente a propiedades de una variable de tipo nullable.
> - c. El código compila correctamente pero lanza una excepción en tiempo de ejecución si `person` es nulo.
> - d. Se genera un cast implícito inseguro hacia la clase `Person`.

> [!success]- Respuesta
>
> - b. ✅ Ocurre un error de compilación porque no se puede acceder directamente a propiedades de una variable de tipo nullable.
>
> *Por qué:* `person.name` con `person: Person?` no compila: hay que usar `?.` o comprobar antes que no es `null`. [[05 - Operaciones con tipos nullables#2. Operador de llamada segura `?.`|Ver 2 · Operador de llamada segura `?.`]]

> [!question] P5.19 · ?. sobre una propiedad nullable
> ¿Qué tipo de datos se obtiene al encadenar una llamada segura sobre una propiedad que ya es de por sí nullable, como `b?.nullableProperty` (donde `b: A?` y `nullableProperty: String?`)?
> - a. `String?`
> - b. `Any`
> - c. `String`
> - d. `String??`

> [!success]- Respuesta
>
> - a. ✅ `String?`
>
> *Por qué:* `b?.nullableProperty` es `String?`: los dos `null` posibles (el de `b` y el de la propiedad) se juntan en uno. `String??` no existe (d). [[05 - Operaciones con tipos nullables#2. Operador de llamada segura `?.`|Ver 2 · Operador de llamada segura `?.`]]

> [!question] P5.20 · Llamada segura con let
> ¿Cuál es la sintaxis correcta para declarar una llamada segura a la función `print()` sobre la variable nullable `message: String?`?
> - a. `?print(message)`
> - b. `message?.let { print(it) }` o `message?.print()` si fuera una función de extensión.
> - c. `message:?print()`
> - d. `print(message?)`

> [!success]- Respuesta
>
> - b. ✅ `message?.let { print(it) }` o `message?.print()` si fuera una función de extensión.
>
> *Por qué:* `message?.let { print(it) }` ejecuta el bloque solo si no es `null`. Si `print` fuera una extensión, valdría también `message?.print()`. [[05 - Operaciones con tipos nullables#2. Operador de llamada segura `?.`|Ver 2 · Operador de llamada segura `?.`]]

> [!question] P5.21 · Precedencia de ?:
> En la expresión `val sum = x ?: 0 + y`, sabiendo que `x` es de tipo `Int?` y vale `null`, y `y` vale `5`, ¿cuál es el resultado final de `sum` según las reglas de precedencia de Kotlin?
> - a. Un error de compilación por ambigüedad sintáctica.
> - b. `0`
> - c. `5`
> - d. `null`

> [!success]- Respuesta
>
> - c. ✅ `5`
>
> *Por qué:* `?:` tiene menos precedencia que `+`, así que es `x ?: (0 + y)`. Como `x` es `null`, el resultado es `0 + 5 = 5`. [[05 - Operaciones con tipos nullables#3. Operador Elvis `?:`|Ver 3 · Operador Elvis `?:`]]

> [!question] P5.22 · Paréntesis con Elvis
> ¿Cómo se debe reescribir la expresión anterior si deseamos que el operador Elvis se evalúe **antes** que la suma con `y`?
> - a. `val sum = x !! ?: 0 + y`
> - b. `val sum = (x ?: 0) + y`
> - c. `val sum = x ?: (0) + y`
> - d. `val sum = x ?:(0 + y)`

> [!success]- Respuesta
>
> - b. ✅ `val sum = (x ?: 0) + y`
>
> *Por qué:* `(x ?: 0) + y` hace primero el Elvis y luego la suma. [[05 - Operaciones con tipos nullables#3. Operador Elvis `?:`|Ver 3 · Operador Elvis `?:`]]

> [!question] P5.23 · ?: return
> ¿Por qué es legal escribir `val parent: Node = node.getParent() ?: return null` dentro de una función que devuelve un tipo nullable?
> - a. Porque `return` es una expresión que devuelve el tipo `Nothing`, el cual es subtipo de todos los tipos en Kotlin.
> - b. Porque el operador Elvis convierte automáticamente cualquier instrucción de salto en un objeto `Node` vacío.
> - c. Porque la función `getParent()` devuelve internamente una instancia de la clase `Exception`.
> - d. Porque el compilador ignora el tipo del lado derecho de `?:` si contiene la palabra reservada `return`.

> [!success]- Respuesta
>
> - a. ✅ Porque `return` es una expresión que devuelve el tipo `Nothing`, el cual es subtipo de todos los tipos en Kotlin.
>
> *Por qué:* `return` es una expresión de tipo `Nothing`, subtipo de todo, así que encaja a la derecha de `?:` aunque se espere un `Node`. [[05 - Operaciones con tipos nullables#3. Operador Elvis `?:`|Ver 3 · Operador Elvis `?:`]]

> [!question] P5.24 · Izquierda no nula
> ¿Qué ocurre si la expresión a la **izquierda** del operador Elvis `?:` se evalúa a un valor distinto de `null`?
> - a. Se devuelve dicho valor de la izquierda y la expresión de la derecha no se evalúa en absoluto.
> - b. El resultado final siempre se convierte a un tipo nullable (`T?`).
> - c. Se ejecuta el lado derecho para validar que no existan errores de sintaxis en tiempo de ejecución.
> - d. Se evalúan ambas expresiones y se devuelve la de mayor valor numérico.

> [!success]- Respuesta
>
> - a. ✅ Se devuelve dicho valor de la izquierda y la expresión de la derecha no se evalúa en absoluto.
>
> *Por qué:* si la izquierda no es `null`, se devuelve ella y la derecha **no se evalúa** (cortocircuito). [[05 - Operaciones con tipos nullables#3. Operador Elvis `?:`|Ver 3 · Operador Elvis `?:`]]

> [!question] P5.25 · Tipo tras ?: throw
> En la línea `val name: String = person?.name ?: throw IllegalArgumentException("Name required")`, ¿cuál es el tipo final asignado a la variable `name`?
> - a. `String?` (nullable).
> - b. `Nothing`
> - c. `Any?`
> - d. `String` (no nullable).

> [!success]- Respuesta
>
> - d. ✅ `String` (no nullable).
>
> *Por qué:* si `person?.name` es `null` se lanza la excepción; si no, se obtiene un `String`. Por eso `name` es `String` no nullable. [[05 - Operaciones con tipos nullables#3. Operador Elvis `?:`|Ver 3 · Operador Elvis `?:`]]

> [!question] P5.26 · Nothing, bottom type
> ¿Qué representa conceptualmente el tipo `Nothing` en la jerarquía de tipos de Kotlin?
> - a. Un _bottom type_ que denota la ausencia total de un valor y representa ejecuciones que nunca terminan normalmente.
> - b. La clase base de la cual heredan todos los tipos nullables como `String?` o `Int?`.
> - c. El tipo equivalente a `void` de Java para funciones que no retornan nada pero terminan satisfactoriamente.
> - d. Un tipo de datos especial utilizado exclusivamente para instanciar arreglos vacíos.

> [!success]- Respuesta
>
> - a. ✅ Un _bottom type_ que denota la ausencia total de un valor y representa ejecuciones que nunca terminan normalmente.
>
> *Por qué:* `Nothing` no tiene ningún valor: representa código que nunca termina con normalidad (un `throw` o un bucle infinito). Es el tipo más bajo de todos. La raíz es `Any?` (b), y el «void» es `Unit` (c). [[05 - Operaciones con tipos nullables#3. Operador Elvis `?:`|Ver 3 · Operador Elvis `?:`]]

> [!question] P5.27 · Cadena de Elvis
> Dada la expresión `val res = a ?: b ?: c ?: "Default"`, ¿cuándo tomará `res` el valor `"Default"`?
> - a. Cuando las tres variables sean de tipos incompatibles en tiempo de compilación.
> - b. Cuando `a`, `b` y `c` se evalúen todos como `null`.
> - c. Únicamente si la variable `c` es explícitamente de tipo `Nothing`.
> - d. Cuando al menos uno de los tres valores `a`, `b` o `c` sea nulo.

> [!success]- Respuesta
>
> - b. ✅ Cuando `a`, `b` y `c` se evalúen todos como `null`.
>
> *Por qué:* se queda con el primer valor no `null`, de izquierda a derecha. `"Default"` solo sale si `a`, `b` y `c` son todos `null`. [[05 - Operaciones con tipos nullables#3. Operador Elvis `?:`|Ver 3 · Operador Elvis `?:`]]

> [!question] P5.28 · T con Nothing da T
> ¿Qué tipo resulta de unificar un tipo `T` con el tipo `Nothing` en una expresión condicional Elvis (`expr ?: return`)?
> - a. `Nothing?`
> - b. `Any?`
> - c. `Unit`
> - d. `T`

> [!success]- Respuesta
>
> - d. ✅ `T`
>
> *Por qué:* `Nothing` es subtipo de `T`, así que el supertipo común de los dos es `T`. [[05 - Operaciones con tipos nullables#3. Operador Elvis `?:`|Ver 3 · Operador Elvis `?:`]]

> [!question] P5.29 · ?: error() en una función Int
> En la función `fun perform(op: String, r: Int?): Int = r ?: error("Required")`, ¿cuál es la razón por la que la función compila correctamente devolviendo `Int`?
> - a. Porque el operador Elvis ignora el tipo de la función a la derecha si es una llamada del sistema.
> - b. Porque la función `perform` convierte la excepción en el número `0` internamente.
> - c. Porque la función `error()` realiza un cast implícito de la cadena de texto hacia el tipo `Int`.
> - d. Porque la función `error()` devuelve `Nothing`, lo que permite al compilador inferir que el resultado del operador Elvis es de tipo `Int`.

> [!success]- Respuesta
>
> - d. ✅ Porque la función `error()` devuelve `Nothing`, lo que permite al compilador inferir que el resultado del operador Elvis es de tipo `Int`.
>
> *Por qué:* `error()` devuelve `Nothing`, así que el tipo del Elvis es el de `r` sin el `null`: `Int`. [[05 - Operaciones con tipos nullables#3. Operador Elvis `?:`|Ver 3 · Operador Elvis `?:`]]

> [!question] P5.30 · if frente a Elvis
> ¿Cuál es la principal diferencia entre usar `if (x != null) x else default` y la sintaxis equivalente con el operador Elvis `x ?: default`?
> - a. El operador `if` evalúa la variable en tiempo de compilación y el operador Elvis en tiempo de ejecución.
> - b. El operador Elvis funciona con variables `var` no thread-safe mientras que `if` lanza un error.
> - c. No hay diferencia funcional en el resultado, pero la sintaxis Elvis es más concisa e idiomática en Kotlin.
> - d. La expresión `if` siempre exige que `default` sea del tipo `Nothing`.

> [!success]- Respuesta
>
> - c. ✅ No hay diferencia funcional en el resultado, pero la sintaxis Elvis es más concisa e idiomática en Kotlin.
>
> *Por qué:* dan el mismo resultado; `?:` es solo la forma corta e idiomática. [[05 - Operaciones con tipos nullables#3. Operador Elvis `?:`|Ver 3 · Operador Elvis `?:`]]

> [!question] P5.31 · !!
> ¿Qué efecto tiene el operador `!!` (aserción no nula) sobre una variable `x` de tipo `String?`?
> - a. Fuerza la conversión de `x` al tipo no nullable `String`, lanzando `NullPointerException` si `x` es `null`.
> - b. Captura cualquier excepción y devuelve el tipo `Unit`.
> - c. Convierte la variable `x` a tipo `String` asignándole una cadena vacía `""` si era nula.
> - d. Aplica una comprobación perezosa mediante la cual `x` solo se valida al finalizar la función.

> [!success]- Respuesta
>
> - a. ✅ Fuerza la conversión de `x` al tipo no nullable `String`, lanzando `NullPointerException` si `x` es `null`.
>
> *Por qué:* `x!!` convierte `String?` en `String`, y si `x` es `null` lanza `NullPointerException`. [[05 - Operaciones con tipos nullables#4. Operador de aserción no nula `!!`|Ver 4 · Operador de aserción no nula `!!`]]

> [!question] P5.32 · requireNotNull → IllegalArgumentException
> ¿Qué excepción específica lanza la función de la librería estándar `requireNotNull(value)` si el argumento `value` es `null`?
> - a. `IllegalStateException`
> - b. `NullPointerException`
> - c. `ClassCastException`
> - d. `IllegalArgumentException`

> [!success]- Respuesta
>
> - d. ✅ `IllegalArgumentException`
>
> *Por qué:* `requireNotNull(v)` lanza `IllegalArgumentException` si `v` es `null`, y si no devuelve el valor no nullable. [[05 - Operaciones con tipos nullables#4. Operador de aserción no nula `!!`|Ver 4 · Operador de aserción no nula `!!`]]

> [!question] P5.33 · checkNotNull → IllegalStateException
> ¿Qué función de la librería estándar de Kotlin permite validar que una variable no sea nula lanzando un `IllegalStateException` en caso negativo?
> - a. `errorNotNull()`
> - b. `requireNotNull()`
> - c. `assertNotNull()`
> - d. `checkNotNull()`

> [!success]- Respuesta
>
> - d. ✅ `checkNotNull()`
>
> *Por qué:* `checkNotNull()` valida el **estado** y lanza `IllegalStateException`. `requireNotNull` (b) lanza `IllegalArgumentException`. [[05 - Operaciones con tipos nullables#4. Operador de aserción no nula `!!`|Ver 4 · Operador de aserción no nula `!!`]]

> [!question] P5.34 · Evitar !!
> ¿Cuál es la recomendación general expresada en los materiales respecto al uso del operador `!!` en código de producción?
> - a. Se recomienda evitarlo al máximo, utilizando en su lugar llamadas seguras, operador Elvis o funciones como `requireNotNull()`/`checkNotNull()`.
> - b. Solo se puede emplear en clases definidas con el modificador `sealed`.
> - c. Es la opción preferida por el compilador para optimizar las llamadas a métodos en código JVM.
> - d. Debe usarse siempre que se trabaje con propiedades de tipo `String?` o `Int?`.

> [!success]- Respuesta
>
> - a. ✅ Se recomienda evitarlo al máximo, utilizando en su lugar llamadas seguras, operador Elvis o funciones como `requireNotNull()`/`checkNotNull()`.
>
> *Por qué:* el apunte pide usarlo lo menos posible y preferir `?.`, `?:`, `requireNotNull()` o `checkNotNull()`, que dan más contexto cuando algo falla. [[05 - Operaciones con tipos nullables#4. Operador de aserción no nula `!!`|Ver 4 · Operador de aserción no nula `!!`]]

> [!question] P5.35 · NPE desde Java
> Además del uso del operador `!!`, ¿en qué otra situación puede producirse una excepción `NullPointerException` en código Kotlin según el texto de estudio?
> - a. Al usar el operador Elvis `?:` con la expresión `return` en el lado derecho.
> - b. Al interactuar con código Java que no ha sido anotado adecuadamente con `@Nullable` o `@NonNull`.
> - c. Al declarar variables inmutables con la palabra reservada `val` e inicializarlas explícitamente.
> - d. Cada vez que se encadenan más de tres operadores de llamada segura `?.` en la misma línea.

> [!success]- Respuesta
>
> - b. ✅ Al interactuar con código Java que no ha sido anotado adecuadamente con `@Nullable` o `@NonNull`.
>
> *Por qué:* el código Java sin anotar `@Nullable` o `@NonNull` da «tipos plataforma», y ahí puede saltar un `NullPointerException` aunque no hayas escrito `!!`. [[05 - Operaciones con tipos nullables#4. Operador de aserción no nula `!!`|Ver 4 · Operador de aserción no nula `!!`]]

> [!question] P5.36 · Parámetro de requireNotNull
> Dada la llamada `val str: String = requireNotNull(input)`, ¿cuál es el tipo de la variable `input` que acepta la función como parámetro?
> - a. Un tipo nullable (`T?`).
> - b. Solamente variables declaradas con el modificador `lateinit`.
> - c. Únicamente el tipo `Nothing?`.
> - d. Exclusivamente un tipo `String` no nullable.

> [!success]- Respuesta
>
> - a. ✅ Un tipo nullable (`T?`).
>
> *Por qué:* recibe un `T?` y devuelve un `T`. Su sentido es justo comprobar un valor que puede ser `null`. [[05 - Operaciones con tipos nullables#4. Operador de aserción no nula `!!`|Ver 4 · Operador de aserción no nula `!!`]]

> [!question] P5.37 · !! con un valor
> Si ejecutamos `val length = name!!.length` y la variable `name` contiene la cadena `"Kotlin"`, ¿qué ocurre durante la ejecución?
> - a. Se evalúa con éxito la longitud de la cadena y `length` recibe el valor `6` de tipo `Int`.
> - b. Se asigna el valor `6` pero dentro de una variable de tipo `Int?`.
> - c. Se interrumpe la función retornando el valor `Nothing`.
> - d. Se lanza una excepción `NullPointerException` porque el uso de `!!` siempre dispara la excepción.

> [!success]- Respuesta
>
> - a. ✅ Se evalúa con éxito la longitud de la cadena y `length` recibe el valor `6` de tipo `Int`.
>
> *Por qué:* si `name` no es `null`, `!!` no hace nada especial: `length` vale `6` y es `Int`. Solo lanza excepción si hay `null` (d). [[05 - Operaciones con tipos nullables#4. Operador de aserción no nula `!!`|Ver 4 · Operador de aserción no nula `!!`]]

> [!question] P5.38 · requireNotNull con lambda
> ¿Qué diferencia existe en la sobrecarga de mensajes entre `requireNotNull(value)` y `requireNotNull(value) { "Mensaje de error" }`?
> - a. La segunda variante permite personalizar la cadena descriptiva de la excepción en caso de que `value` sea `null`.
> - b. La primera variante devuelve `String` y la segunda variante devuelve `Unit`.
> - c. La segunda variante ejecuta la lambda siempre, antes de evaluar la nulabilidad de `value`.
> - d. La primera variante lanza `IllegalArgumentException` y la segunda `NullPointerException`.

> [!success]- Respuesta
>
> - a. ✅ La segunda variante permite personalizar la cadena descriptiva de la excepción en caso de que `value` sea `null`.
>
> *Por qué:* la lambda da el mensaje de la excepción, y solo se evalúa si el valor es `null` (c). Las dos versiones lanzan `IllegalArgumentException` (d). [[05 - Operaciones con tipos nullables#4. Operador de aserción no nula `!!`|Ver 4 · Operador de aserción no nula `!!`]]

> [!question] P5.39 · Tipo de entrada de checkNotNull
> En la expresión `val len = checkNotNull(data) { "Data state invalid" }.length`, ¿qué tipo tiene la variable `data` previa a la llamada?
> - a. Debe ser de un tipo nullable `T?` (como `String?`).
> - b. Debe ser obligatoriamente un tipo no nullable `String`.
> - c. Debe ser de tipo `Any` sin posibilidad de contener nulos.
> - d. Debe ser un tipo primitivo de Java no encapsulado.

> [!success]- Respuesta
>
> - a. ✅ Debe ser de un tipo nullable `T?` (como `String?`).
>
> *Por qué:* `data` es de un tipo nullable (`T?`): `checkNotNull` lo comprueba y devuelve un `T`, sobre el que ya se puede llamar a `.length`. [[05 - Operaciones con tipos nullables#4. Operador de aserción no nula `!!`|Ver 4 · Operador de aserción no nula `!!`]]

> [!question] P5.40 · «Bang bang»
> ¿Por qué el operador `!!` se conoce informalmente en la comunidad de desarrolladores como el _bang bang operator_?
> - a. Por la presencia de los dos signos de exclamación consecutivos (`!!`) que se asemejan al sonido de dos disparos.
> - b. Porque duplica la velocidad de ejecución de las llamadas a miembros.
> - c. Porque fue introducido por el lenguaje Bash antes de ser adoptado por Kotlin.
> - d. Porque interrumpe el hilo principal provocando un reinicio (_reboot_) del programa.

> [!success]- Respuesta
>
> - a. ✅ Por la presencia de los dos signos de exclamación consecutivos (`!!`) que se asemejan al sonido de dos disparos.
>
> *Por qué:* el nombre viene de los dos signos de exclamación seguidos (`!!`), que suenan como dos disparos. [[05 - Operaciones con tipos nullables#4. Operador de aserción no nula `!!`|Ver 4 · Operador de aserción no nula `!!`]]

> [!question] P5.41 · as con un tipo incompatible
> Dada la variable `val y: Any = 3.14`, ¿qué ocurre al ejecutar la sentencia `val x: String = y as String`?
> - a. Se convierte automáticamente el número `3.14` a la cadena `"3.14"`.
> - b. La variable `x` recibe el valor `null` sin lanzar ningún error.
> - c. Se genera un error de compilación por intentar usar el operador `as` con tipos no primitivos.
> - d. Se lanza una excepción `ClassCastException` en tiempo de ejecución porque un valor `Double` no se puede moldear a `String`.

> [!success]- Respuesta
>
> - d. ✅ Se lanza una excepción `ClassCastException` en tiempo de ejecución porque un valor `Double` no se puede moldear a `String`.
>
> *Por qué:* un `Double` no es un `String`, así que `as` lanza `ClassCastException` en ejecución. No convierte (a): eso lo haría `toString()`. [[05 - Operaciones con tipos nullables#5. Operadores de cast `as` y `as?`|Ver 5 · Operadores de cast `as` y `as?`]]

> [!question] P5.42 · null as String
> Dada la variable `val y: Any? = null`, ¿qué ocurre si intentamos ejecutar `val x: String = y as String`?
> - a. La variable `x` toma el valor `null` correctamente.
> - b. Se realiza un Smart Cast automático de `y` hacia el tipo `Nothing`.
> - c. Se lanza una excepción (`TypeCastException` o `NullPointerException`) porque el tipo de destino `String` no permite valores nulos.
> - d. Se asigna una cadena de texto vacía `""` a la variable `x`.

> [!success]- Respuesta
>
> - c. ✅ Se lanza una excepción (`TypeCastException` o `NullPointerException`) porque el tipo de destino `String` no permite valores nulos.
>
> *Por qué:* el tipo de destino no admite `null`, así que el cast falla con una excepción (`NullPointerException` o `TypeCastException`, según la versión). [[05 - Operaciones con tipos nullables#5. Operadores de cast `as` y `as?`|Ver 5 · Operadores de cast `as` y `as?`]]

> [!question] P5.43 · as? fallido
> ¿Cómo se comporta el operador de cast seguro `as?` ante un intento de conversión fallido, como `val x: String? = 3.14 as? String`?
> - a. Devuelve `null` en lugar de lanzar una excepción `ClassCastException`.
> - b. Lanza una excepción `ClassCastException` capturable solo con un bloque `try-catch`.
> - c. Devuelve el valor original `3.14` convertido a entero.
> - d. Provoca un error de compilación por falta de compatibilidad de tipos.

> [!success]- Respuesta
>
> - a. ✅ Devuelve `null` en lugar de lanzar una excepción `ClassCastException`.
>
> *Por qué:* `as?` devuelve `null` si el cast no es posible, en vez de lanzar la excepción. [[05 - Operaciones con tipos nullables#5. Operadores de cast `as` y `as?`|Ver 5 · Operadores de cast `as` y `as?`]]

> [!question] P5.44 · Resultado de as?
> ¿Qué tipo de dato debe tener **obligatoriamente** la variable receptora `x` en la expresión `val x = y as? String`?
> - a. Un tipo no nullable (`String`).
> - b. Un tipo nullable (`String?`).
> - c. El tipo `Any`.
> - d. El tipo `Nothing`.

> [!success]- Respuesta
>
> - b. ✅ Un tipo nullable (`String?`).
>
> *Por qué:* como `as?` puede devolver `null`, el resultado siempre es nullable: `String?`. [[05 - Operaciones con tipos nullables#5. Operadores de cast `as` y `as?`|Ver 5 · Operadores de cast `as` y `as?`]]

> [!question] P5.45 · as? con ?:
> ¿Cuál es el resultado de combinar el operador de cast seguro `as?` con el operador Elvis `?:`, como en `val x: String = y as? String ?: ""`?
> - a. Se obtiene una conversión a `String` si es posible, o el valor por defecto `""` (de tipo no nullable `String`) si la conversión falla o `y` es `null`.
> - b. La variable `x` se infiere obligatoriamente como tipo `String?`.
> - c. Se lanza una excepción `TypeCastException` si `y` es un número flotante.
> - d. Se produce un error de sintaxis porque los operadores `as?` y `?:` son incompatibles en la misma línea.

> [!success]- Respuesta
>
> - a. ✅ Se obtiene una conversión a `String` si es posible, o el valor por defecto `""` (de tipo no nullable `String`) si la conversión falla o `y` es `null`.
>
> *Por qué:* si se puede convertir, sale el `String`; si no (o si era `null`), sale `""`. El resultado es `String` no nullable. [[05 - Operaciones con tipos nullables#5. Operadores de cast `as` y `as?`|Ver 5 · Operadores de cast `as` y `as?`]]

> [!question] P5.46 · equals con as? ?: return false
> En la implementación habitual del método `equals`, como en `val otherPerson: Person = o as? Person ?: return false`, ¿qué sucede si el parámetro `o` es de un tipo completamente diferente o es `null`?
> - a. La variable `otherPerson` recibe un objeto `Person` con propiedades nulas.
> - b. La expresión `o as? Person` evalúa a `null`, el operador Elvis se activa y ejecuta `return false`, saliendo inmediatamente de la función.
> - c. Se invoca el método `equals` de la clase `java.lang.Object` por defecto.
> - d. Se lanza una excepción `ClassCastException` interceptada internamente por la función `equals`.

> [!success]- Respuesta
>
> - b. ✅ La expresión `o as? Person` evalúa a `null`, el operador Elvis se activa y ejecuta `return false`, saliendo inmediatamente de la función.
>
> *Por qué:* si `o` no es un `Person` (o es `null`), `as?` da `null`, entra el Elvis y se ejecuta `return false`. [[05 - Operaciones con tipos nullables#5. Operadores de cast `as` y `as?`|Ver 5 · Operadores de cast `as` y `as?`]]

> [!question] P5.47 · Por qué as es inseguro
> ¿Por qué el operador `as` recibe el nombre de **operador de cast inseguro**?
> - a. Porque permite el acceso sin restricciones a campos privados de clases de Java.
> - b. Porque solo funciona si la variable ha sido marcada con el operador de aserción `!!`.
> - c. Porque convierte todos los datos al tipo primitivo `int` perdiendo precisión.
> - d. Porque puede lanzar una excepción `ClassCastException` o `TypeCastException` en tiempo de ejecución si los tipos no coinciden o la nulabilidad es incompatible.

> [!success]- Respuesta
>
> - d. ✅ Porque puede lanzar una excepción `ClassCastException` o `TypeCastException` en tiempo de ejecución si los tipos no coinciden o la nulabilidad es incompatible.
>
> *Por qué:* `as` puede fallar **en ejecución** con `ClassCastException` (o NPE / `TypeCastException` si hay un `null` de por medio). [[05 - Operaciones con tipos nullables#5. Operadores de cast `as` y `as?`|Ver 5 · Operadores de cast `as` y `as?`]]

> [!question] P5.48 · null as? String
> Dada la expresión `val x = null as? String`, ¿qué valor y tipo tiene la variable `x`?
> - a. Tiene el valor `null` y su tipo es `String?`.
> - b. Tiene el valor `""` y su tipo es `String`.
> - c. Es una sentencia inválida que no compila por usar literales nulos.
> - d. Lanza una excepción `NullPointerException` en tiempo de compilación.

> [!success]- Respuesta
>
> - a. ✅ Tiene el valor `null` y su tipo es `String?`.
>
> *Por qué:* vale `null` y su tipo es `String?`. Compila sin problema (c). [[05 - Operaciones con tipos nullables#5. Operadores de cast `as` y `as?`|Ver 5 · Operadores de cast `as` y `as?`]]

> [!question] P5.49 · null as String? frente a null as String
> ¿Cuál es la diferencia de comportamiento entre `null as String?` y `null as String`?
> - a. Ambas sentencias devuelven `null` sin lanzar ninguna excepción.
> - b. Ambas sentencias lanzan una excepción `ClassCastException`.
> - c. `null as String?` evalúa con éxito a `null`, mientras que `null as String` lanza una excepción.
> - d. `null as String?` produce un error de compilación y `null as String` se ejecuta normalmente.

> [!success]- Respuesta
>
> - c. ✅ `null as String?` evalúa con éxito a `null`, mientras que `null as String` lanza una excepción.
>
> *Por qué:* `String?` admite `null`, así que el primer cast funciona. `String` no lo admite, así que el segundo lanza una excepción. [[05 - Operaciones con tipos nullables#5. Operadores de cast `as` y `as?`|Ver 5 · Operadores de cast `as` y `as?`]]

> [!question] P5.50 · Up-cast
> En el contexto de las conversiones de tipo, ¿a qué se refiere el término _up-casting_ citado en los materiales?
> - a. A utilizar implícitamente un valor de un subtipo más específico como si fuera de un supertipo menos específico.
> - b. A la conversión forzada de un supertipo amplio hacia un subtipo mediante el operador `!!`.
> - c. Al proceso de boxing automático que realiza la JVM sobre los tipos primarios.
> - d. A la transformación de variables locales `var` en propiedades `val` globales.

> [!success]- Respuesta
>
> - a. ✅ A utilizar implícitamente un valor de un subtipo más específico como si fuera de un supertipo menos específico.
>
> *Por qué:* el *up-cast* usa un valor de un subtipo donde se espera un supertipo, y suele ser implícito (`val a: Any = "hola"`). Lo contrario es el *down-cast*. [[05 - Operaciones con tipos nullables#5. Operadores de cast `as` y `as?`|Ver 5 · Operadores de cast `as` y `as?`]]

### Tema 6 · POO en Kotlin I

Apuntes del tema: [[06 - POO I]]

> [!question] P6.1 · Visibilidad al sobrescribir
> ¿Cuál de los siguientes enunciados describe correctamente la regla de herencia sobre el modificador de acceso de un método sobrescrito?
> - a. El método sobrescrito debe mantener la misma visibilidad o conceder una visibilidad mayor que la declarada en la clase base.
> - b. El método sobrescrito en la clase hija puede reducir la visibilidad del método original (por ejemplo de public a private).
> - c. El método sobrescrito está obligado a ser siempre internal.
> - d. La visibilidad del método sobrescrito no se valida durante la compilación.

> [!success]- Respuesta
>
> - a. ✅ El método sobrescrito debe mantener la misma visibilidad o conceder una visibilidad mayor que la declarada en la clase base.
>
> *Por qué:* al sobrescribir se puede mantener la visibilidad o ampliarla, pero nunca reducirla (b): quien use la clase base tiene que poder llamar al método también en la hija. [[06 - POO I#15. Modificadores de visibilidad|Ver 15 · Modificadores de visibilidad]]

> [!question] P6.2 · Orden de construcción
> En el caso de un objeto de una subclase `Derived` que extiende de `Base`, ¿cuál es el orden exacto de llamadas a los constructores durante su instanciación?
> - a. Se ejecuta primero el constructor y la inicialización de la superclase Base y posteriormente el constructor e inicializaciones de Derived.
> - b. Se ejecuta primero el constructor y la inicialización de la subclase Derived y después los de Base.
> - c. Solo se ejecuta el constructor de Base si Derived no define un bloque init.
> - d. Se ejecutan en paralelo mediante hilos asíncronos creados por la JVM.

> [!success]- Respuesta
>
> - a. ✅ Se ejecuta primero el constructor y la inicialización de la superclase Base y posteriormente el constructor e inicializaciones de Derived.
>
> *Por qué:* primero se construye e inicializa la parte de `Base` y después la de `Derived`. Por eso no conviene usar miembros `open` desde el constructor de la base. [[06 - POO I#11. Herencia|Ver 11 · Herencia]]

> [!question] P6.3 · override sigue siendo open
> Si una clase `Derived` sobrescribe un método mediante `override fun v()`, ¿cuál es la visibilidad/modificador por defecto de `v()` para las subclases de `Derived`?
> - a. Pasa a ser final automáticamente y no se puede sobrescribir en subclases de Derived.
> - b. Pierde la visibilidad pública y se transforma en un método privado de Derived.
> - c. Requiere la palabra reservada open explícita para que la nieta pueda volver a sobrescribirlo.
> - d. Un método marcado con override es a su vez, por defecto, open, por lo que puede ser sobrescrito por clases que hereden de Derived.

> [!success]- Respuesta
>
> - d. ✅ Un método marcado con override es a su vez, por defecto, open, por lo que puede ser sobrescrito por clases que hereden de Derived.
>
> *Por qué:* un miembro con `override` es `open` por defecto, así que una nieta puede volver a sobrescribirlo. Para impedirlo se pone `final override`. [[06 - POO I#12. Sobrescribir métodos y propiedades|Ver 12 · Sobrescribir métodos y propiedades]]

> [!question] P6.4 · Propiedad sin inicializar
> ¿Qué ocurre si en una propiedad declarada dentro del cuerpo de una clase se define un `setter` personalizado con cuerpo pero NO se le asigna un valor inicial en su declaración ni en un constructor primario?
> - a. El setter se ejecuta en tiempo de compilación para calcular un valor estático.
> - b. El compilador genera un error de compilación de propiedad no inicializada.
> - c. La propiedad se convierte automáticamente en una propiedad calculada (computed property).
> - d. Se le asigna automáticamente null como valor predeterminado si el tipo es nullable.

> [!success]- Respuesta
>
> - b. ✅ El compilador genera un error de compilación de propiedad no inicializada.
>
> *Por qué:* si la propiedad tiene campo de respaldo (un *setter* con cuerpo que usa `field`, o el *getter* por defecto), hay que inicializarla: si no, es un error de compilación. No se le pone `null` por defecto (d). [[06 - POO I#6. Getters y setters personalizados|Ver 6 · Getters y setters personalizados]]

> [!question] P6.5 · Sin static
> ¿Por qué Kotlin NO define ni soporta la palabra reservada `static` para declarar miembros estáticos en una clase?
> - a. Porque promueve el uso de funciones de nivel superior (top-level) y objetos compañeros (companion objects) para suplir dichos casos de uso.
> - b. Porque en Kotlin todas las funciones deben estar obligatoriamente vinculadas a una clase anónima.
> - c. Porque en la JVM se prohibió el uso de bytecode estático a partir de Java 8.
> - d. Porque los miembros estáticos impedían la interoperabilidad completa con el código compilado en Java.

> [!success]- Respuesta
>
> - a. ✅ Porque promueve el uso de funciones de nivel superior (top-level) y objetos compañeros (companion objects) para suplir dichos casos de uso.
>
> *Por qué:* Kotlin sustituye `static` por funciones *top-level* y por `companion object`. [[06 - POO I#17. Objetos compañeros|Ver 17 · Objetos compañeros]]

> [!question] P6.6 · El valor inicial no pasa por el setter
> Durante la creación de un objeto e inicialización de sus propiedades en la declaración, ¿cómo se comporta un `setter` personalizado con cuerpo respecto al valor inicial del constructor?
> - a. El compilador lanza una excepción en tiempo de ejecución si el valor del constructor no coincide con la lógica del setter.
> - b. El valor inicial del constructor se asigna directamente al campo de respaldo (backing field), saltándose la lógica del setter.
> - c. Se invoca el setter de la superclase Any antes de asignar la propiedad.
> - d. El setter personalizado se ejecuta inmediatamente para validar el valor inicial del constructor.

> [!success]- Respuesta
>
> - b. ✅ El valor inicial del constructor se asigna directamente al campo de respaldo (backing field), saltándose la lógica del setter.
>
> *Por qué:* el valor inicial va directo al campo de respaldo, sin ejecutar el *setter*, porque el objeto aún está a medio construir. Para validar el valor inicial se usa `init`. [[06 - POO I#6. Getters y setters personalizados|Ver 6 · Getters y setters personalizados]]

> [!question] P6.7 · Secundario delega en el primario
> Si una clase en Kotlin tiene un constructor primario y se define además un constructor secundario, ¿qué regla sintáctica debe cumplirse obligatoriamente en el constructor secundario?
> - a. El constructor secundario debe llevar la anotación @SecondaryConstructor.
> - b. El constructor secundario debe declarar todas sus variables como mutables usando var.
> - c. El constructor secundario debe delegar la construcción al constructor primario (directa o indirectamente) usando this().
> - d. El constructor secundario debe ejecutarse en un bloque init secundario.

> [!success]- Respuesta
>
> - c. ✅ El constructor secundario debe delegar la construcción al constructor primario (directa o indirectamente) usando this().
>
> *Por qué:* si hay constructor primario, cada secundario tiene que delegar en él con `this(...)`, directa o indirectamente. [[06 - POO I#4. Constructores secundarios|Ver 4 · Constructores secundarios]]

> [!question] P6.8 · Cuándo no hay backing field
> ¿En cuál de las siguientes condiciones Kotlin decide NO crear un *backing field* (campo de respaldo) para una propiedad?
> - a. Siempre que la propiedad sea de tipo String o de un tipo primitivo.
> - b. When la propiedad no utiliza los accesores por defecto y la implementación personalizada del getter/setter no hace referencia a la palabra clave `field`.
> - c. Cuando la propiedad está declarada como var en el constructor primario.
> - d. Cuando la propiedad tiene visibilidad private.

> [!success]- Respuesta
>
> - b. ✅ When la propiedad no utiliza los accesores por defecto y la implementación personalizada del getter/setter no hace referencia a la palabra clave `field`.
>
> *Por qué:* solo se crea campo de respaldo si se usa algún accesor por defecto o si un accesor propio usa `field`. Si no es así, no hay campo (y la propiedad es calculada). [[06 - POO I#8. Campo de respaldo|Ver 8 · Campo de respaldo]]

> [!question] P6.9 · Any frente a Object
> ¿En qué se diferencia la clase `Any` de Kotlin de la clase `java.lang.Object` de Java?
> - a. `Any` es una interfaz mientras que `java.lang.Object` es una clase abstracta.
> - b. `java.lang.Object` permite herencia múltiple en Java mientras que `Any` no en Kotlin.
> - c. `Any` contiene únicamente los métodos `equals()`, `hashCode()` y `toString()`, omitiendo otros de `Object` como `wait()` y `notify()`.
> - d. `Any` no permite ser utilizada como tipo de referencia para tipos primitivos como Int.

> [!success]- Respuesta
>
> - c. ✅ `Any` contiene únicamente los métodos `equals()`, `hashCode()` y `toString()`, omitiendo otros de `Object` como `wait()` y `notify()`.
>
> *Por qué:* `Any` solo declara `equals()`, `hashCode()` y `toString()`; no tiene `wait()`, `notify()` ni `getClass()`. [[06 - POO I#1. Clases|Ver 1 · Clases]]

> [!question] P6.10 · Un solo companion
> ¿Cuántas declaraciones de tipo `companion object` se permiten incluir dentro de una misma clase en Kotlin?
> - a. Tantas como constructores secundarios tenga la clase.
> - b. Únicamente una.
> - c. Ninguna si la clase es abierta (open).
> - d. Ilimitadas, siempre que tengan nombres diferentes.

> [!success]- Respuesta
>
> - b. ✅ Únicamente una.
>
> *Por qué:* en cada clase solo puede haber **un** `companion object`. [[06 - POO I#17. Objetos compañeros|Ver 17 · Objetos compañeros]]

> [!question] P6.11 · Inicializador evaluado una vez
> Si una propiedad `val` se define dentro del cuerpo de una clase con una asignación inicial fija (ej. `val fullName2: String = "$name $surname"`), ¿cuándo se evalúa dicha asignación?
> - a. Una única vez durante la fase de instanciación del objeto.
> - b. Cada vez que se consulta o lee el valor de la propiedad fullName2.
> - c. En tiempo de compilación como una constante const.
> - d. Solo si se invoca previamente un bloque init dedicado.

> [!success]- Respuesta
>
> - a. ✅ Una única vez durante la fase de instanciación del objeto.
>
> *Por qué:* `val x = expr` se evalúa una sola vez, al crear el objeto, y el valor se guarda. Si quieres que se recalcule en cada lectura, usa un `get() = ...` (propiedad calculada). [[06 - POO I#7. Propiedades calculadas|Ver 7 · Propiedades calculadas]]

> [!question] P6.12 · override obligatorio
> A diferencia de Java donde la anotación `@Override` es opcional, ¿cuál es la regla en Kotlin al redefinir un miembro heredado en la subclase?
> - a. Basta con volver a declarar el método con la misma firma sin añadir ninguna palabra clave.
> - b. El uso del modificador override es obligatorio para sobrescribir un método o propiedad de la superclase.
> - c. Se debe usar la palabra reservada overload si el método de la superclase no era abierto.
> - d. El uso del modificador override es totalmente opcional si los tipos de parámetros coinciden.

> [!success]- Respuesta
>
> - b. ✅ El uso del modificador override es obligatorio para sobrescribir un método o propiedad de la superclase.
>
> *Por qué:* en Kotlin hay que escribir `override` sí o sí; si no, el compilador da error. En Java `@Override` es opcional. [[06 - POO I#12. Sobrescribir métodos y propiedades|Ver 12 · Sobrescribir métodos y propiedades]]

> [!question] P6.13 · object = Singleton
> ¿Qué patrón de diseño implementa nativamente la declaración de objetos mediante la palabra reservada `object` en Kotlin?
> - a. Patrón Singleton
> - b. Patrón Observer
> - c. Patrón Factory Method
> - d. Patrón Builder

> [!success]- Respuesta
>
> - a. ✅ Patrón Singleton
>
> *Por qué:* `object` declara una clase con una sola instancia: el patrón Singleton. [[06 - POO I#16. Declaraciones de objetos|Ver 16 · Declaraciones de objetos]]

> [!question] P6.14 · private set
> Dada la siguiente declaración de propiedad:
> `var salary: Float = 1000f`
> `private set`
> ¿Cuál es el resultado de intentar modificar `worker.salary = 2000f` desde una función externa a la clase?
> - a. Se ejecuta el setter por defecto de Any.
> - b. Lanza una excepción de tipo NullPointerException en tiempo de ejecución.
> - c. Produce un error de compilación indicando que el setter de la propiedad es privado.
> - d. Se modifica el valor correctamente porque la propiedad es var.

> [!success]- Respuesta
>
> - c. ✅ Produce un error de compilación indicando que el setter de la propiedad es privado.
>
> *Por qué:* con `private set`, la propiedad se puede leer desde fuera, pero solo se puede modificar dentro de la clase. Asignarla desde fuera es un error de compilación. [[06 - POO I#6. Getters y setters personalizados|Ver 6 · Getters y setters personalizados]]

> [!question] P6.15 · companion: herencia e interfaces
> ¿Qué característica de un `companion object` lo hace más potente y flexible que los métodos estáticos tradicionales de Java?
> - a. Sus métodos se compilan a código máquina de C directamente.
> - b. Puede heredar de otras clases e implementar interfaces.
> - c. Puede ser garbage-collected de forma independiente de la clase envolvente.
> - d. Permite modificar variables locales de funciones externas sin pasarlas como parámetro.

> [!success]- Respuesta
>
> - b. ✅ Puede heredar de otras clases e implementar interfaces.
>
> *Por qué:* el `companion` es un objeto de verdad: puede heredar de una clase, implementar interfaces y pasarse como valor. [[06 - POO I#17. Objetos compañeros|Ver 17 · Objetos compañeros]]

> [!question] P6.16 · Propiedades en el primario
> ¿Cuál es la razón principal por la que Kotlin recomienda utilizar la sintaxis de declaración de propiedades en el constructor primario en lugar de asignar campos manualmente en el cuerpo?
> - a. Hacer que las clases sean automáticamente serializables.
> - b. Permitir que las propiedades sean automáticamente mutables en hilos secundarios.
> - c. Aumentar la velocidad de ejecución de los métodos en la JVM.
> - d. Reducir el código repetitivo (boilerplate) al declarar los parámetros, la propiedad de respaldo y sus accesores en una única línea concisa.

> [!success]- Respuesta
>
> - d. ✅ Reducir el código repetitivo (boilerplate) al declarar los parámetros, la propiedad de respaldo y sus accesores en una única línea concisa.
>
> *Por qué:* `class P(val name: String)` declara parámetro, propiedad y accesores en una sola línea, sin código repetitivo. [[06 - POO I#2. Constructor primario y bloques de inicialización|Ver 2 · Constructor primario y bloques de inicialización]]

> [!question] P6.17 · Sin herencia múltiple
> ¿Admite Kotlin la herencia múltiple de clases?
> - a. Sí, siempre que todas las superclases estén marcadas con la palabra clave open.
> - b. No, en Kotlin solo se permite heredar de una única clase padre.
> - c. Sí, pero únicamente si las clases no definen propiedades mutables (var).
> - d. Sí, se pueden indicar múltiples superclases separándolas por comas tras el símbolo de dos puntos.

> [!success]- Respuesta
>
> - b. ✅ No, en Kotlin solo se permite heredar de una única clase padre.
>
> *Por qué:* cada clase hereda de **una** sola clase (aunque puede implementar varias interfaces). [[06 - POO I#11. Herencia|Ver 11 · Herencia]]

> [!question] P6.18 · : SuperClase(args)
> Sintácticamente, si una subclase que tiene constructor primario hereda de una superclase abierta, ¿cómo debe indicarse la superclase en la cabecera de la subclase?
> - a. Invocando explícitamente al constructor de la superclase inmediatamente después de los dos puntos, por ejemplo `: SuperClase(argumentos)`.
> - b. Mediante la palabra reservada constructor seguida del tipo de la superclase.
> - c. Escribiendo `: SuperClase` sin paréntesis.
> - d. Utilizando la sintaxis `super(argumentos)` dentro del primer bloque init de la subclase.

> [!success]- Respuesta
>
> - a. ✅ Invocando explícitamente al constructor de la superclase inmediatamente después de los dos puntos, por ejemplo `: SuperClase(argumentos)`.
>
> *Por qué:* si la subclase tiene constructor primario, llama al de la superclase en la cabecera: `class B(x: Int) : A(x)`. No se escribe `super` en `init` (d). [[06 - POO I#11. Herencia|Ver 11 · Herencia]]

> [!question] P6.19 · Instanciar una anidada
> Dada la siguiente declaración de clase anidada:
> `class Outer {`
> `class Nested`
> `}`
> ¿Cuál es la sintaxis correcta para instanciar la clase `Nested` desde una función `main`?
> - a. `val nested = Outer().Nested()`
> - b. `val nested = Outer.Nested()`
> - c. `val nested = new Outer.Nested()`
> - d. `val nested = Nested(Outer)`

> [!success]- Respuesta
>
> - b. ✅ `val nested = Outer.Nested()`
>
> *Por qué:* una clase anidada (sin `inner`) no necesita instancia de la externa: `Outer.Nested()`. `Outer().Nested()` es para las `inner` (a), y `new` no existe (c). [[06 - POO I#13. Clases anidadas|Ver 13 · Clases anidadas]]

> [!question] P6.20 · Efectos en un getter
> ¿Qué ocurre si dentro del getter personalizado de una propiedad de lectura y escritura (`var`) se trata de modificar el valor de otra propiedad de la misma clase?
> - a. La propiedad se convierte automáticamente en un objeto inmutable.
> - b. Es técnicamente posible, pero desaconsejado porque los getters no deberían ejecutar operaciones con efectos secundarios ni cálculos costosos.
> - c. Se cancela el proceso de compilación por bucle infinito.
> - d. Está prohibido y produce un error de compilación.

> [!success]- Respuesta
>
> - b. ✅ Es técnicamente posible, pero desaconsejado porque los getters no deberían ejecutar operaciones con efectos secundarios ni cálculos costosos.
>
> *Por qué:* se puede, pero no debe hacerse: leer una propiedad no debería cambiar nada ni ser costoso. [[06 - POO I#6. Getters y setters personalizados|Ver 6 · Getters y setters personalizados]]

> [!question] P6.21 · Constructor protected
> ¿Qué le sucede al modificador de visibilidad del constructor primario si una clase se declara como `open class Person protected constructor(...)`?
> - a. La clase se convierte implícitamente en una interfaz.
> - b. Se impide que las subclases puedan definir sus propios constructores primarios.
> - c. Se ignora el modificador protected porque las clases abiertas obligan a que el constructor sea público.
> - d. El constructor primario pasa a ser protegido y solo puede ser invocado desde la propia clase o desde sus subclases.

> [!success]- Respuesta
>
> - d. ✅ El constructor primario pasa a ser protegido y solo puede ser invocado desde la propia clase o desde sus subclases.
>
> *Por qué:* el constructor primario pasa a ser `protected`: solo se puede llamar desde la propia clase y sus subclases. [[06 - POO I#15. Modificadores de visibilidad|Ver 15 · Modificadores de visibilidad]]

> [!question] P6.22 · Anotar el constructor
> Si una clase no define ningún constructor primario ni secundario de forma explícita y se agrega una anotación (por ejemplo `@Inject`) al constructor predeterminado, ¿qué sintaxis es necesaria?
> - a. Se debe escribir explícitamente la cabecera `class Person @Inject constructor()`.
> - b. Se define un bloque `@Inject init` en el cuerpo.
> - c. Se coloca la anotación directamente sobre el nombre de la clase: `@Inject class Person`.
> - d. No se pueden usar anotaciones en clases que carezcan de constructores secundarios.

> [!success]- Respuesta
>
> - a. ✅ Se debe escribir explícitamente la cabecera `class Person @Inject constructor()`.
>
> *Por qué:* para anotar (o cambiar la visibilidad de) el constructor primario hay que escribir la palabra `constructor`: `class Person @Inject constructor()`. [[06 - POO I#2. Constructor primario y bloques de inicialización|Ver 2 · Constructor primario y bloques de inicialización]]

> [!question] P6.23 · Propiedad calculada
> ¿Qué es una propiedad calculada (*computed property*) en Kotlin?
> - a. Una propiedad mutable var que almacena en caché el resultado de una función matemática.
> - b. Una propiedad que no posee un campo de respaldo (backing field) y cuyo getter evalúa una expresión cada vez que es accedida.
> - c. Una propiedad declarada con const val que calcula su valor en tiempo de compilación.
> - d. Una propiedad privada accesible únicamente mediante un companion object.

> [!success]- Respuesta
>
> - b. ✅ Una propiedad que no posee un campo de respaldo (backing field) y cuyo getter evalúa una expresión cada vez que es accedida.
>
> *Por qué:* no tiene campo de respaldo: su *getter* calcula el valor cada vez que se lee. No es caché (a) ni `const` (c). [[06 - POO I#7. Propiedades calculadas|Ver 7 · Propiedades calculadas]]

> [!question] P6.24 · Dónde va un accesor propio
> ¿Dónde se debe definir una propiedad si se desea implementar para ella un getter o setter personalizado?
> - a. Directamente en la lista de parámetros del constructor primario.
> - b. En un constructor secundario usando la palabra clave operator.
> - c. Dentro de un bloque init obligatoriamente.
> - d. En el cuerpo de la clase.

> [!success]- Respuesta
>
> - d. ✅ En el cuerpo de la clase.
>
> *Por qué:* los *getters* y *setters* propios se escriben en el **cuerpo** de la clase, no en el constructor primario. [[06 - POO I#6. Getters y setters personalizados|Ver 6 · Getters y setters personalizados]]

> [!question] P6.25 · val → solo getter
> Al declarar una propiedad inmutable en Kotlin con la palabra reservada `val`, ¿qué métodos de acceso son generados automáticamente en el bytecode de la JVM?
> - a. Únicamente un método setter privado.
> - b. Tanto un método getter como un método setter públicos.
> - c. Únicamente un método getter.
> - d. No se genera ningún método de acceso, el campo se compila como public final field.

> [!success]- Respuesta
>
> - c. ✅ Únicamente un método getter.
>
> *Por qué:* un `val` genera solo el *getter*; un `var` genera el *getter* y el *setter*. [[06 - POO I#5. Propiedades|Ver 5 · Propiedades]]

> [!question] P6.26 · Raíz: Any
> ¿Cuál es la clase raíz de la que heredan implícitamente todas las clases en Kotlin si no se especifica ninguna superclase explícita?
> - a. java.lang.Object
> - b. Unit
> - c. Nothing
> - d. Any

> [!success]- Respuesta
>
> - d. ✅ Any
>
> *Por qué:* si no indicas superclase, todas heredan de `Any`. [[06 - POO I#1. Clases|Ver 1 · Clases]]

> [!question] P6.27 · Sin new
> En la instanciación de clases en Kotlin, ¿cuál de las siguientes afirmaciones sobre la sintaxis de creación de objetos es correcta?
> - a. La instanciación requiere el uso del operador de referencia :: seguido del constructor de la clase.
> - b. Kotlin no tiene la palabra reservada new; las instancias se crean llamando al constructor como si fuera una función regular.
> - c. Se debe anteponer la palabra reservada new únicamente cuando la clase carece de constructor primario.
> - d. Es obligatorio usar la palabra reservada new si se está instanciando una clase Java dentro de un archivo Kotlin.

> [!success]- Respuesta
>
> - b. ✅ Kotlin no tiene la palabra reservada new; las instancias se crean llamando al constructor como si fuera una función regular.
>
> *Por qué:* en Kotlin no existe `new`: el constructor se llama como una función (`Person("Ana")`), también con clases de Java. [[06 - POO I#3. Instanciación|Ver 3 · Instanciación]]

> [!question] P6.28 · Orden de inicialización
> En la inicialización de una clase en Kotlin, si una propiedad en el cuerpo realiza un procesamiento con la función `.also(::println)`, ¿en qué momento se imprime dicho mensaje?
> - a. Durante la compilación del código fuente.
> - b. Al finalizar la ejecución de la función main.
> - c. En la fase exacta de inicialización de esa propiedad dentro de la secuencia ordenada del cuerpo de la clase.
> - d. Únicamente cuando un código cliente externo lee por primera vez la propiedad.

> [!success]- Respuesta
>
> - c. ✅ En la fase exacta de inicialización de esa propiedad dentro de la secuencia ordenada del cuerpo de la clase.
>
> *Por qué:* los inicializadores y los bloques `init` del cuerpo se ejecutan en el orden en que aparecen. El `also(::println)` imprime justo cuando se inicializa esa propiedad. [[06 - POO I#2. Constructor primario y bloques de inicialización|Ver 2 · Constructor primario y bloques de inicialización]]

> [!question] P6.29 · final override
> ¿Cómo se evita que un método sobrescrito en una clase derivada pueda volver a ser sobrescrito por subclases más profundas?
> - a. Anteponiendo la palabra reservada final al modificador override (es decir, `final override fun v()`).
> - b. Eliminando la palabra reservada open de la clase derivada.
> - c. Declarando el método como private override fun v().
> - d. Usando la anotación @NonOverridable en la firma del método.

> [!success]- Respuesta
>
> - a. ✅ Anteponiendo la palabra reservada final al modificador override (es decir, `final override fun v()`).
>
> *Por qué:* con `final override fun v()` las subclases ya no pueden volver a sobrescribir `v()`. [[06 - POO I#12. Sobrescribir métodos y propiedades|Ver 12 · Sobrescribir métodos y propiedades]]

> [!question] P6.30 · Constructor sin parámetros
> Si todos los parámetros del constructor primario de una clase poseen valores por defecto, ¿qué comportamiento genera el compilador de Kotlin?
> - a. Genera automáticamente un constructor adicional sin parámetros en el bytecode que utiliza dichos valores por defecto.
> - b. Lanza un error de compilación exigiendo que al menos un parámetro sea obligatorio.
> - c. Bloquea la posibilidad de crear constructores secundarios en esa misma clase.
> - d. Convierte la clase en una data class inmutable.

> [!success]- Respuesta
>
> - a. ✅ Genera automáticamente un constructor adicional sin parámetros en el bytecode que utiliza dichos valores por defecto.
>
> *Por qué:* si todos los parámetros tienen valor por defecto, en la JVM se genera además un constructor sin argumentos que usa esos valores (útil para frameworks). [[06 - POO I#2. Constructor primario y bloques de inicialización|Ver 2 · Constructor primario y bloques de inicialización]]

> [!question] P6.31 · companion frente a top-level
> ¿Cuál es la ventaja principal de un `companion object` (objeto compañero) en comparación con las funciones de nivel superior (*top-level functions*)?
> - a. Que el companion object está asociado al nombre de la clase y sus miembros pueden acceder a los elementos privados de dicha clase (como un constructor privado).
> - b. Que se pueden definir múltiples companion objects dentro de la misma clase sin restricciones.
> - c. Que las funciones del companion object se ejecutan más rápido que las top-level functions.
> - d. Que las funciones dentro de un companion object son cerradas e imposibles de sobrescribir.

> [!success]- Respuesta
>
> - a. ✅ Que el companion object está asociado al nombre de la clase y sus miembros pueden acceder a los elementos privados de dicha clase (como un constructor privado).
>
> *Por qué:* el `companion` va ligado a la clase y puede acceder a sus miembros privados, por ejemplo a un constructor `private` (útil en las factorías). [[06 - POO I#17. Objetos compañeros|Ver 17 · Objetos compañeros]]

> [!question] P6.32 · Sin val/var en el secundario
> ¿Qué restricción específica aplica a la lista de parámetros de un constructor secundario en Kotlin?
> - a. No se pueden especificar valores por defecto para los parámetros de un constructor secundario.
> - b. No pueden recibir tipos de datos anulables (nullables).
> - c. No se pueden usar las palabras reservadas val o var en la definición de sus parámetros.
> - d. Deben tener exactamente el mismo número de argumentos que el constructor primario.

> [!success]- Respuesta
>
> - c. ✅ No se pueden usar las palabras reservadas val o var en la definición de sus parámetros.
>
> *Por qué:* en los parámetros de un constructor secundario no se puede poner `val` ni `var`: las propiedades se declaran en el primario o en el cuerpo. [[06 - POO I#4. Constructores secundarios|Ver 4 · Constructores secundarios]]

> [!question] P6.33 · Visibilidad por defecto: public
> ¿Cuál es el modificador de visibilidad por defecto en Kotlin para miembros de una clase y funciones de nivel superior (*top-level*) si no se especifica ninguno?
> - a. protected
> - b. public
> - c. internal
> - d. private

> [!success]- Respuesta
>
> - b. ✅ public
>
> *Por qué:* si no indicas nada, es `public`. [[06 - POO I#15. Modificadores de visibilidad|Ver 15 · Modificadores de visibilidad]]

> [!question] P6.34 · internal = módulo
> ¿Qué alcance o visibilidad otorga el modificador `internal` en Kotlin?
> - a. Hace que el elemento sea visible únicamente dentro del mismo paquete de código.
> - b. Hace que el elemento sea visible dentro de todo el mismo módulo de compilación.
> - c. Permite el acceso desde cualquier lugar, pero emite una advertencia (*warning*) durante la compilación.
> - d. Hace que el elemento solo sea visible dentro de la propia clase y de sus clases internas (inner).

> [!success]- Respuesta
>
> - b. ✅ Hace que el elemento sea visible dentro de todo el mismo módulo de compilación.
>
> *Por qué:* `internal` es visible en todo el **módulo** (un proyecto de IntelliJ, un módulo de Gradle…). No va por paquetes (a): Kotlin no tiene visibilidad de paquete. [[06 - POO I#15. Modificadores de visibilidad|Ver 15 · Modificadores de visibilidad]]

> [!question] P6.35 · Constructor por defecto
> ¿Qué ocurre por defecto si en Kotlin se define una clase con la sintaxis `class Person` sin especificar ningún constructor?
> - a. El compilador genera automáticamente un constructor primario público y sin parámetros si la clase no es abstracta.
> - b. Kotlin no permite instanciar la clase a menos que se defina explícitamente un bloque init.
> - c. La clase se considera automáticamente abstracta y no se puede instanciar de forma directa.
> - d. Se genera un constructor secundario protegido para evitar la instanciación desde fuera del paquete.

> [!success]- Respuesta
>
> - a. ✅ El compilador genera automáticamente un constructor primario público y sin parámetros si la clase no es abstracta.
>
> *Por qué:* si no defines ninguno, se genera un constructor primario público sin parámetros. [[06 - POO I#2. Constructor primario y bloques de inicialización|Ver 2 · Constructor primario y bloques de inicialización]]

> [!question] P6.36 · Backing property frente a explicit backing field
> ¿En qué se diferencia el uso de una *backing property* (propiedad de respaldo privada, por ejemplo `_table`) del mecanismo de *explicit backing field*?
> - a. El explicit backing field está obsoleto desde Kotlin 1.0 y se debe usar siempre backing property.
> - b. No hay diferencia; la sintaxis con guion bajo `_` es procesada por el compilador para generar exactamente la misma instrucción de bytecode.
> - c. La backing property solo funciona con tipos numéricos, mientras que el explicit backing field funciona con colecciones.
> - d. La backing property requiere declarar dos identificadores de propiedad distintos (uno privado y otro público), mientras que el explicit backing field usa un único nombre de propiedad.

> [!success]- Respuesta
>
> - d. ✅ La backing property requiere declarar dos identificadores de propiedad distintos (uno privado y otro público), mientras que el explicit backing field usa un único nombre de propiedad.
>
> *Por qué:* la *backing property* usa dos propiedades (`_table` privada y `table` pública). El *explicit backing field* lo hace con una sola propiedad y `field = ...`. [[06 - POO I#10. Propiedades de respaldo|Ver 10 · Propiedades de respaldo]]

> [!question] P6.37 · open en la clase y en el método
> Para poder sobrescribir un método de una clase base en una clase derivada en Kotlin, ¿qué condiciones deben cumplirse tanto en la clase base como en el método?
> - a. El método debe estar definido como abstracto (abstract) en la clase base obligatoriamente.
> - b. La clase base debe ser abierta (open) y el método en la clase base debe estar declarado explícitamente con el modificador open.
> - c. Basta con usar la palabra clave override en la clase hija sin modificar la clase base.
> - d. El método en la clase base debe llevar la anotación @Override y ser public.

> [!success]- Respuesta
>
> - b. ✅ La clase base debe ser abierta (open) y el método en la clase base debe estar declarado explícitamente con el modificador open.
>
> *Por qué:* para sobrescribir, la clase base tiene que ser `open` **y** el método también, porque en Kotlin todo es `final` por defecto. [[06 - POO I#12. Sobrescribir métodos y propiedades|Ver 12 · Sobrescribir métodos y propiedades]]

> [!question] P6.38 · Getter de isMarried
> En el contexto de Kotlin/JVM, ¿qué nombre reciben los métodos de lectura generados automáticamente para una propiedad booleana como `var isMarried: Boolean`?
> - a. No genera ningún método de acceso para tipos booleanos.
> - b. Únicamente `hasIsMarried()`.
> - c. Un método estático global en la clase Main.
> - d. `getIsMarried()` o `isMarried()` respetando las convenciones de JavaBeans según el caso.

> [!success]- Respuesta
>
> - d. ✅ `getIsMarried()` o `isMarried()` respetando las convenciones de JavaBeans según el caso.
>
> *Por qué:* para las propiedades que empiezan por `is`, el *getter* en la JVM se llama `isMarried()` (y el *setter*, `setMarried()`), siguiendo la convención JavaBeans. [[06 - POO I#5. Propiedades|Ver 5 · Propiedades]]

> [!question] P6.39 · Propiedad = campo + accesores
> ¿En qué consiste conceptualmente una `propiedad` (*property*) en Kotlin en comparación con un `campo` (*field*) en Java?
> - a. Una propiedad es la combinación de un campo privado de respaldo (backing field) y sus correspondientes métodos de acceso (getter y opcionalmente setter).
> - b. Una propiedad es una constante en tiempo de compilación que sustituye a los métodos estáticos.
> - c. En Kotlin no existen las propiedades; todos los datos declarados son campos públicos visibles en bytecode.
> - d. Una propiedad es una variable pública que no tiene ningún método de acceso asociado.

> [!success]- Respuesta
>
> - a. ✅ Una propiedad es la combinación de un campo privado de respaldo (backing field) y sus correspondientes métodos de acceso (getter y opcionalmente setter).
>
> *Por qué:* una propiedad es un campo privado de respaldo más su *getter* (y su *setter* si es `var`). [[06 - POO I#5. Propiedades|Ver 5 · Propiedades]]

> [!question] P6.40 · Explicit backing field
> ¿Cuál es la utilidad de declarar un *explicit backing field* (campo de respaldo explícito) con la sintaxis `field = ...` en una propiedad?
> - a. Fuerza a que la propiedad sea tratada como un miembro estático de la clase Java equivalente.
> - b. Permite que la propiedad sea sobrescrita en subclases sin usar la palabra reservada open.
> - c. Evita que la propiedad deba ser inicializada durante la instanciación de la clase.
> - d. Permite definir el tipo de la propiedad como público y de solo lectura externamente, mientras que internamente el campo es mutable o de un tipo diferente.

> [!success]- Respuesta
>
> - d. ✅ Permite definir el tipo de la propiedad como público y de solo lectura externamente, mientras que internamente el campo es mutable o de un tipo diferente.
>
> *Por qué:* por fuera la propiedad tiene un tipo de solo lectura (por ejemplo `List`), y por dentro un campo de otro tipo, mutable (`field = mutableListOf()`). [[06 - POO I#9. Campos de respaldo explícitos|Ver 9 · Campos de respaldo explícitos]]

> [!question] P6.41 · Nested frente a inner
> ¿Cuál es la diferencia sintáctica y de comportamiento entre declarar una clase anidada sin modificadores dentro de otra frente a declararla con el modificador `inner`?
> - a. Sin modificador solo se puede instanciar dentro del mismo archivo; con `inner` se vuelve pública para todo el proyecto.
> - b. Las clases marcadas con `inner` solo pueden contener métodos estáticos o companion objects.
> - c. Sin modificador permite la herencia múltiple; con `inner` prohíbe el uso de interfaces.
> - d. Sin modificador actúa como una clase anidada estática (sin acceso a la instancia externa); con `inner` guarda una referencia a la instancia de la clase externa y puede acceder a sus miembros.

> [!success]- Respuesta
>
> - d. ✅ Sin modificador actúa como una clase anidada estática (sin acceso a la instancia externa); con `inner` guarda una referencia a la instancia de la clase externa y puede acceder a sus miembros.
>
> *Por qué:* una anidada normal es como una `static` de Java: no ve la instancia externa. `inner` guarda una referencia a ella y puede usar sus miembros. [[06 - POO I#14. Clases internas|Ver 14 · Clases internas]]

> [!question] P6.42 · Cuándo se crea un object
> Respecto a la instanciación de un objeto definido con `object`, ¿cuándo crea Kotlin dicha instancia única en la plataforma JVM?
> - a. Únicamente al llamar de forma explícita al método `INSTANCE.getInstance()`.
> - b. De forma perezosa (lazy) la primera vez que se invoca uno de sus métodos.
> - c. De forma ansiosa (eager), en cuanto la JVM carga la clase correspondiente.
> - d. Durante la fase de compilación del proyecto.

> [!success]- Respuesta
>
> - b. ✅ De forma perezosa (lazy) la primera vez que se invoca uno de sus métodos.
>
> *Por qué:* la instancia de un `object` se crea **la primera vez que se accede** a él (de forma perezosa y segura entre hilos). En la JVM eso coincide con la primera vez que se usa la clase, no al compilar (d). [[06 - POO I#16. Declaraciones de objetos|Ver 16 · Declaraciones de objetos]]

> [!question] P6.43 · Visibilidad del setter
> En el caso del `setter` personalizado de una propiedad, ¿cuál es la regla con respecto a su visibilidad en relación con la visibilidad de la propiedad?
> - a. El setter no puede tener un modificador de visibilidad propio; siempre hereda el del getter.
> - b. El setter está obligado a ser siempre public.
> - c. El setter puede tener la misma visibilidad o una visibilidad menor (más restrictiva) que la propia propiedad.
> - d. El setter debe ser obligatoriamente más visible que la propiedad.

> [!success]- Respuesta
>
> - c. ✅ El setter puede tener la misma visibilidad o una visibilidad menor (más restrictiva) que la propia propiedad.
>
> *Por qué:* el *setter* puede ser igual de visible que la propiedad o más restrictivo (`private set`), pero nunca más visible. [[06 - POO I#6. Getters y setters personalizados|Ver 6 · Getters y setters personalizados]]

> [!question] P6.44 · Propiedad dentro de su accesor
> En el contexto de los getters y setters personalizados, ¿qué sucede si se utiliza directamente el identificador de la propia propiedad dentro de su cuerpo en lugar de la palabra reservada `field`?
> - a. El compilador realiza un smart cast al tipo del campo subyacente.
> - b. Se accede de forma segura al valor asignado en el constructor primario.
> - c. Se ignora la llamada y se devuelve el valor por defecto del tipo de datos.
> - d. Se genera una llamada recursiva infinita en tiempo de ejecución que provoca un error de desbordamiento de pila (StackOverflowError).

> [!success]- Respuesta
>
> - d. ✅ Se genera una llamada recursiva infinita en tiempo de ejecución que provoca un error de desbordamiento de pila (StackOverflowError).
>
> *Por qué:* usar el nombre de la propiedad dentro de su propio accesor lo vuelve a llamar: recursión infinita y `StackOverflowError`. Para eso está `field`. [[06 - POO I#8. Campo de respaldo|Ver 8 · Campo de respaldo]]

> [!question] P6.45 · private top-level
> ¿Qué limita el modificador de visibilidad `private` cuando se aplica a una función o propiedad de nivel superior (*top-level*) declarada fuera de cualquier clase?
> - a. Es visible únicamente dentro del mismo archivo fuente donde ha sido declarada.
> - b. Solo se puede usar si se importa explícitamente con un alias mediante la instrucción import.
> - c. Solo se puede invocar desde la función main del proyecto.
> - d. Se convierte en un método de utilidad público dentro del bytecode generado.

> [!success]- Respuesta
>
> - a. ✅ Es visible únicamente dentro del mismo archivo fuente donde ha sido declarada.
>
> *Por qué:* una declaración *top-level* con `private` solo se ve **dentro de su archivo**. [[06 - POO I#15. Modificadores de visibilidad|Ver 15 · Modificadores de visibilidad]]

> [!question] P6.46 · Orden: primario, luego cuerpo
> En relación con los bloques `init` y la inicialización de propiedades en la declaración, ¿cuál es el orden estricto de ejecución durante la instanciación de una clase?
> - a. Se ejecutan primero los constructores secundarios, luego los bloques init y finalmente las propiedades declaradas en el constructor primario.
> - b. Primero se inicializan las propiedades del cuerpo y al final se ejecutan en orden inverso los bloques init.
> - c. Se asignan los argumentos al constructor primario y luego se ejecutan los inicializadores de campos y bloques init en el orden exacto en que aparecen en el cuerpo.
> - d. Primero se ejecutan todos los bloques init de arriba abajo y después se inicializan todas las propiedades del cuerpo.

> [!success]- Respuesta
>
> - c. ✅ Se asignan los argumentos al constructor primario y luego se ejecutan los inicializadores de campos y bloques init en el orden exacto en que aparecen en el cuerpo.
>
> *Por qué:* se reciben los argumentos del primario y, después, los inicializadores y los bloques `init` se ejecutan en el orden del cuerpo. [[06 - POO I#2. Constructor primario y bloques de inicialización|Ver 2 · Constructor primario y bloques de inicialización]]

> [!question] P6.47 · this@Outer
> En una clase anidada declarada con `inner`, ¿cómo se puede hacer referencia explícita a la instancia de la clase externa si hay ambigüedad de nombres?
> - a. Invocando el método especial `super.getExternalInstance()`.
> - b. Utilizando la sintaxis `this@NombreClaseExterna`.
> - c. Declarando la propiedad externa como static dentro del bloque init.
> - d. Utilizando la sintaxis `outer.this`.

> [!success]- Respuesta
>
> - b. ✅ Utilizando la sintaxis `this@NombreClaseExterna`.
>
> *Por qué:* desde una clase `inner` se llega a la instancia externa con `this@NombreExterna`. `Outer.this` es la sintaxis de Java (d). [[06 - POO I#14. Clases internas|Ver 14 · Clases internas]]

> [!question] P6.48 · Palabra constructor obligatoria
> ¿En qué situación es estrictamente obligatorio incluir la palabra reservada `constructor` en la cabecera del constructor primario de una clase?
> - a. Siempre que la clase contenga propiedades mutables declaradas con la palabra clave var.
> - b. Cuando el constructor primario posee anotaciones o modificadores de visibilidad explicitados.
> - c. Cuando la clase tiene también uno o más constructores secundarios en su cuerpo.
> - d. Únicamente si la clase hereda de forma explícita de una clase base distinta de Any.

> [!success]- Respuesta
>
> - b. ✅ Cuando el constructor primario posee anotaciones o modificadores de visibilidad explicitados.
>
> *Por qué:* solo es obligatoria si el constructor primario lleva anotaciones o modificadores de visibilidad (`private constructor(...)`). [[06 - POO I#2. Constructor primario y bloques de inicialización|Ver 2 · Constructor primario y bloques de inicialización]]

> [!question] P6.49 · Primario sin código
> ¿Por qué el constructor primario de una clase en Kotlin no puede contener directamente instrucciones de código de ejecución?
> - a. Porque forma parte de la cabecera de la clase y la lógica de inicialización debe ubicarse en bloques init o inicializadores de propiedades.
> - b. Porque en Kotlin la memoria de los objetos se asigna únicamente cuando se invoca un constructor secundario.
> - c. Porque Kotlin compila los constructores primarios a interfaces Java que no admiten métodos concretos.
> - d. Porque las propiedades de la clase solo pueden tomar valores constantes conocidos en tiempo de compilación.

> [!success]- Respuesta
>
> - a. ✅ Porque forma parte de la cabecera de la clase y la lógica de inicialización debe ubicarse en bloques init o inicializadores de propiedades.
>
> *Por qué:* el constructor primario está en la cabecera y no tiene cuerpo: la lógica de inicialización va en `init` o en los inicializadores de propiedades. [[06 - POO I#2. Constructor primario y bloques de inicialización|Ver 2 · Constructor primario y bloques de inicialización]]

> [!question] P6.50 · Nombre por defecto: Companion
> Si no se le asigna un nombre explícito a la declaración de un `companion object` dentro de una clase `Foo`, ¿qué nombre por defecto le otorga Kotlin internamente?
> - a. Default
> - b. Companion
> - c. Static
> - d. Singleton

> [!success]- Respuesta
>
> - b. ✅ Companion
>
> *Por qué:* si no le pones nombre, se llama `Companion` (`Foo.Companion`). [[06 - POO I#17. Objetos compañeros|Ver 17 · Objetos compañeros]]

> [!question] P6.51 · Cuándo corre el secundario
> ¿En qué momento exacto se ejecuta el cuerpo de código de un constructor secundario respecto al resto de elementos de la clase?
> - a. De forma simultánea a la ejecución del constructor primario.
> - b. Antes de los bloques init y antes de la inicialización de propiedades del cuerpo.
> - c. Después de ejecutar el constructor primario y después de ejecutar los bloques init e inicializaciones de propiedades.
> - d. Únicamente si la llamada proviene de una subclase mediante super().

> [!success]- Respuesta
>
> - c. ✅ Después de ejecutar el constructor primario y después de ejecutar los bloques init e inicializaciones de propiedades.
>
> *Por qué:* primero se hace la delegación al primario (con todos los `init` e inicializadores) y **después** se ejecuta el cuerpo del secundario. [[06 - POO I#4. Constructores secundarios|Ver 4 · Constructores secundarios]]

> [!question] P6.52 · Parámetro frente a propiedad
> ¿Cuál es la diferencia fundamental entre declarar un parámetro como `firstName: String` frente a `val firstName: String` en el constructor primario de una clase?
> - a. No existe ninguna diferencia; ambos enfoques generan exactamente el mismo bytecode en la JVM.
> - b. `firstName: String` crea una propiedad privada, mientras que `val firstName: String` crea una propiedad pública.
> - c. `firstName: String` es solo un parámetro disponible durante la inicialización, mientras que `val firstName: String` declara explícitamente una propiedad de la clase.
> - d. `firstName: String` permite modificar el valor del argumento dentro del cuerpo, mientras que `val` lo hace inmutable.

> [!success]- Respuesta
>
> - c. ✅ `firstName: String` es solo un parámetro disponible durante la inicialización, mientras que `val firstName: String` declara explícitamente una propiedad de la clase.
>
> *Por qué:* sin `val` o `var`, el valor es solo un parámetro, que se puede usar al inicializar pero no luego en los métodos. Con `val` pasa a ser una propiedad. [[06 - POO I#2. Constructor primario y bloques de inicialización|Ver 2 · Constructor primario y bloques de inicialización]]

> [!question] P6.53 · Clases final por defecto
> ¿Por qué el siguiente código produce un error de compilación en Kotlin?
> `class Base`
> `class Derived : Base()`
> - a. Porque la llamada `: Base()` requiere la palabra reservada extends en lugar de dos puntos.
> - b. Porque el constructor de Derived debe llevar el modificador override.
> - c. Porque en Kotlin las clases son finales (final) por defecto y la clase Base debe ser declarada con la palabra reservada open para permitir la herencia.
> - d. Porque la clase Derived no ha implementado los métodos por defecto de Any.

> [!success]- Respuesta
>
> - c. ✅ Porque en Kotlin las clases son finales (final) por defecto y la clase Base debe ser declarada con la palabra reservada open para permitir la herencia.
>
> *Por qué:* `Base` es `final` por defecto; para heredar de ella hay que declararla `open class Base`. [[06 - POO I#11. Herencia|Ver 11 · Herencia]]

> [!question] P6.54 · Acceso con punto → getter
> Cuando en código Kotlin se accede al valor de una propiedad de un objeto mediante la sintaxis de punto (por ejemplo, `person.name`), ¿qué sucede internamente?
> - a. Se accede directamente a la memoria del campo privado sin pasar por ningún método.
> - b. Se realiza una operación de reflexión runtime para determinar el tipo de campo.
> - c. Se invoca de forma implícita el método getter correspondiente a la propiedad.
> - d. Se crea una copia inmutable de toda la instancia antes de retornar el valor.

> [!success]- Respuesta
>
> - c. ✅ Se invoca de forma implícita el método getter correspondiente a la propiedad.
>
> *Por qué:* `person.name` llama al *getter* por debajo, no al campo directamente. [[06 - POO I#5. Propiedades|Ver 5 · Propiedades]]

> [!question] P6.55 · Visibilidad del getter
> ¿Qué regla de visibilidad debe cumplir estrictamente el `getter` personalizado de una propiedad en Kotlin?
> - a. Su visibilidad es siempre public independientemente de cómo se haya declarado la propiedad.
> - b. Debe tener exactamente la misma visibilidad que la propia propiedad.
> - c. Puede ser private aunque la propiedad sea declarada como public.
> - d. Debe ser siempre más restrictivo que el setter de la misma propiedad.

> [!success]- Respuesta
>
> - b. ✅ Debe tener exactamente la misma visibilidad que la propia propiedad.
>
> *Por qué:* el *getter* tiene siempre la misma visibilidad que la propiedad: no se puede restringir. [[06 - POO I#6. Getters y setters personalizados|Ver 6 · Getters y setters personalizados]]

> [!question] P6.56 · protected
> En relación con el modificador `protected` en Kotlin, ¿cuál de las siguientes afirmaciones es correcta?
> - a. Un miembro protected es visible únicamente dentro de la clase que lo declara y dentro de sus subclases.
> - b. Los miembros protegidos son accesibles por cualquier objeto del mismo módulo.
> - c. Los elementos protegidos son visibles en todo el mismo paquete, igual que en Java.
> - d. El modificador protected se puede aplicar libremente a funciones de primer nivel (top-level).

> [!success]- Respuesta
>
> - a. ✅ Un miembro protected es visible únicamente dentro de la clase que lo declara y dentro de sus subclases.
>
> *Por qué:* `protected` es visible en la clase y en sus subclases, **no** en el paquete como en Java (c). [[06 - POO I#15. Modificadores de visibilidad|Ver 15 · Modificadores de visibilidad]]

### Tema 7 · POO en Kotlin II

Apuntes del tema: [[07 - POO II]]

> [!question] P7.1 · ; tras las constantes del enum
> Si una enumeración en Kotlin (`enum class`) define propiedades o métodos adicionales tras sus constantes, ¿qué regla sintáctica se debe respetar obligatoriamente?
> - a. Cada constante debe implementar una interfaz pública para poder alojar miembros personalizados.
> - b. Se debe colocar un punto y coma `;` inmediatamente después de la última constante antes de iniciar la declaración de miembros.
> - c. Las constantes deben encerrarse en un bloque `init` dentro del enum.
> - d. Las constantes deben estar separadas por punto y coma `;` en lugar de comas.

> [!success]- Respuesta
>
> - b. ✅ Se debe colocar un punto y coma `;` inmediatamente después de la última constante antes de iniciar la declaración de miembros.
>
> *Por qué:* si el enum tiene miembros después de las constantes, hay que poner `;` tras la última constante. Las constantes se separan con comas (d). [[07 - POO II#Enumeraciones|Ver Enumeraciones]]

> [!question] P7.2 · Enum que implementa una sealed interface
> Dada una 'sealed interface' `sealed interface UIState`, ¿cuál de las siguientes afirmaciones respecto a un `enum class Theme : UIState` es correcta?
> - a. Es un código inválido porque los 'enum class' no pueden implementar interfaces selladas.
> - b. Exige que `UIState` se convierta en una 'sealed class' en lugar de una interfaz.
> - c. Es totalmente válido ya que las 'enum class' pueden implementar interfaces, incluidas las 'sealed interfaces', enriqueciendo la jerarquía sellada.
> - d. Fuerza a todas las constantes del enum a ser declaradas como 'data class'.

> [!success]- Respuesta
>
> - c. ✅ Es totalmente válido ya que las 'enum class' pueden implementar interfaces, incluidas las 'sealed interfaces', enriqueciendo la jerarquía sellada.
>
> *Por qué:* una `enum class` puede implementar interfaces, también selladas, y así sus constantes forman parte de la jerarquía cerrada. [[07 - POO II#Sealed interfaces|Ver Sealed interfaces]]

> [!question] P7.3 · Ventaja de sealed interface
> ¿Qué ventaja clave aporta el uso de 'sealed interfaces' frente a 'sealed classes' en el diseño de jerarquías restringidas?
> - a. Las 'sealed interfaces' no requieren que sus implementaciones estén en el mismo módulo.
> - b. Las 'sealed interfaces' permiten almacenar campos de respaldo ('backing fields') para optimizar el estado.
> - c. Evitan la necesidad de realizar 'smart cast' dentro de las expresiones `when`.
> - d. Permiten la herencia o implementación múltiple, haciendo posible que una misma clase o 'sealed class' pertenezca a varias jerarquías selladas.

> [!success]- Respuesta
>
> - d. ✅ Permiten la herencia o implementación múltiple, haciendo posible que una misma clase o 'sealed class' pertenezca a varias jerarquías selladas.
>
> *Por qué:* al ser una interfaz, una clase puede implementar varias, así que puede estar en varias jerarquías selladas a la vez. No pueden tener estado (b). [[07 - POO II#Sealed interfaces|Ver Sealed interfaces]]

> [!question] P7.4 · Desestructurar una clase normal
> Dada la clase `class Simple(val x: Int, val y: Int)`, ¿por qué la instrucción `val (a, b) = Simple(1, 2)` produce un error de compilación?
> - a. Porque la variable `Simple` no está declarada como inmutable.
> - b. Porque faltan los tipos explícitos en la declaración `(a: Int, b: Int)`.
> - c. Porque los nombres `a` y `b` no coinciden con las propiedades `x` e `y`.
> - d. Porque `Simple` es una clase común y no ha definido ni autogenerado los métodos de operador `component1()` y `component2()`.

> [!success]- Respuesta
>
> - d. ✅ Porque `Simple` es una clase común y no ha definido ni autogenerado los métodos de operador `component1()` y `component2()`.
>
> *Por qué:* desestructurar llama a `component1()` y `component2()`, y una clase normal no los tiene: solo se generan en las `data class`. No va por nombres (c). [[07 - POO II#Desestructuración|Ver Desestructuración]]

> [!question] P7.5 · Subclases de una sealed
> ¿Qué tipos de estructuras representan válidamente a subclases hijas directas de una 'sealed class'?
> - a. Únicamente 'data class' y `object`.
> - b. Pueden ser `class`, 'abstract class', 'data class', `object`, 'open class' e incluso otras 'sealed class'.
> - c. Cualquier estructura, incluyendo 'enum class', clases locales y objetos anónimos.
> - d. Solamente otras clases declaradas con el modificador `sealed`.

> [!success]- Respuesta
>
> - b. ✅ Pueden ser `class`, 'abstract class', 'data class', `object`, 'open class' e incluso otras 'sealed class'.
>
> *Por qué:* una subclase directa puede ser `class`, `open`, `abstract`, `data class`, `object` u otra `sealed`. No pueden ser clases locales ni objetos anónimos (c). [[07 - POO II#Sealed classes|Ver Sealed classes]]

> [!question] P7.6 · Límite de value class
> ¿Cuál de las siguientes limitaciones aplica estrictamente a las 'inline value classes'?
> - a. No pueden definir constructores secundarios.
> - b. No pueden tener propiedades secundarias que utilicen un 'backing field' (`field`).
> - c. No pueden implementar interfaces.
> - d. No pueden contener bloques de inicialización `init`.

> [!success]- Respuesta
>
> - b. ✅ No pueden tener propiedades secundarias que utilicen un 'backing field' (`field`).
>
> *Por qué:* solo envuelven **una** propiedad; las demás propiedades no pueden tener campo de respaldo (solo pueden ser calculadas). Sí admiten secundarios, interfaces e `init` (a, c, d). [[07 - POO II#Inline value classes|Ver Inline value classes]]

> [!question] P7.7 · Estado en la base: sealed class
> Si una jerarquía sellada requiere que el tipo base almacene y gestione estado mediante propiedades en el constructor, ¿qué opción se debe elegir obligatoriamente?
> - a. Una 'sealed class'.
> - b. Una 'sealed interface'.
> - c. Un 'data object'.
> - d. Una 'inline value class'.

> [!success]- Respuesta
>
> - a. ✅ Una 'sealed class'.
>
> *Por qué:* para guardar estado (propiedades en el constructor) hace falta una `sealed class`: una interfaz no tiene constructor. [[07 - POO II#Sealed class vs enum|Ver Sealed class vs enum]]

> [!question] P7.8 · Dos sealed classes
> ¿Qué ocurre si una clase intenta heredar de dos 'sealed classes' diferentes en Kotlin?
> - a. Produce un error de compilación debido a la ausencia de herencia múltiple de clases en Kotlin.
> - b. Compila correctamente siempre que ambas clases vendrán del mismo paquete.
> - c. Se soluciona declarando la subclase como 'inline value class'.
> - d. El compilador fusiona ambas clases selladas en un 'data object'.

> [!success]- Respuesta
>
> - a. ✅ Produce un error de compilación debido a la ausencia de herencia múltiple de clases en Kotlin.
>
> *Por qué:* Kotlin no tiene herencia múltiple de clases, así que no se puede heredar de dos clases, sean selladas o no. Para eso están las `sealed interface`. [[07 - POO II#Sealed interfaces|Ver Sealed interfaces]]

> [!question] P7.9 · data object
> ¿Qué característica diferencia a un 'data object' (introducido en Kotlin 1.8) de un `object` singleton convencional?
> - a. Soporta la sobrecarga de funciones `componentN()` para ser desestructurado dentro de un `when`.
> - b. El 'data object' permite crear múltiples instancias en memoria mediante el método `copy()`.
> - c. Permite definir propiedades mutables de estado global compartidas entre hilos de forma segura.
> - d. Genera automáticamente una implementación útil de `toString()` que devuelve su nombre simple sin la dirección de memoria.

> [!success]- Respuesta
>
> - d. ✅ Genera automáticamente una implementación útil de `toString()` que devuelve su nombre simple sin la dirección de memoria.
>
> *Por qué:* un `data object` genera un `toString()` que devuelve su nombre (`UnknownState`), en vez de `Clase@1b6d3586`. No tiene `copy()` ni `componentN()` (a, b). [[07 - POO II#Data object declarations|Ver Data object declarations]]

> [!question] P7.10 · \=\=\= en value class
> ¿Qué sucede con la igualdad referencial (`===`) al intentar aplicarla entre dos instancias de una 'inline value class'?
> - a. Retorna siempre `true` si el valor envuelto es numérico.
> - b. Funciona normalmente comparando las direcciones del `heap` de ambas instancias.
> - c. Esta operación está expresamente prohibida por el compilador y genera un error de compilación.
> - d. Se delega automáticamente al método `equals()` de la propiedad subyacente

> [!success]- Respuesta
>
> - c. ✅ Esta operación está expresamente prohibida por el compilador y genera un error de compilación.
>
> *Por qué:* la igualdad referencial está prohibida en las *value classes*, porque a menudo no hay objeto real: es un error de compilación. [[07 - POO II#Inline value classes|Ver Inline value classes]]

> [!question] P7.11 · init en value class
> ¿En qué momento se ejecuta la validación alojada en un bloque `init` dentro de una 'inline value class'?
> - a. En el momento de la llamada al método estático sintético de construcción que simula la instanciación de la 'value class'.
> - b. En cada acceso de lectura a la propiedad subyacente.
> - c. Nunca; las 'inline value classes' no admiten bloques de código `init`.
> - d. Únicamente cuando la 'value class' sufre un proceso de `boxing` al ser pasada a un tipo genérico

> [!success]- Respuesta
>
> - a. ✅ En el momento de la llamada al método estático sintético de construcción que simula la instanciación de la 'value class'.
>
> *Por qué:* el `init` se mete en el método estático que el compilador genera para «crear» la instancia, así que se ejecuta cada vez que se construye un valor. [[07 - POO II#Inline value classes|Ver Inline value classes]]

> [!question] P7.12 · copy()
> ¿Por qué el método `copy()` en una 'data class' resulta especialmente útil cuando se trabaja con inmutabilidad?
> - a. Porque permite crear un nuevo objeto duplicando la instancia actual y modificando únicamente las propiedades especificadas mediante argumentos nombrados.
> - b. Porque convierte la clase de forma transparente en un objeto singleton.
> - c. Porque evita tener que invocar el constructor primario durante la inicialización de la app.
> - d. Porque modifica directamente los campos privados de la instancia original en memoria.

> [!success]- Respuesta
>
> - a. ✅ Porque permite crear un nuevo objeto duplicando la instancia actual y modificando únicamente las propiedades especificadas mediante argumentos nombrados.
>
> *Por qué:* `copy()` crea un objeto nuevo igual al original salvo lo que indiques por nombre: `user.copy(age = 30)`. El original no cambia (d). [[07 - POO II#Data class|Ver Data class]]

> [!question] P7.13 · Para qué es una value class
> ¿Cuál es el objetivo primordial de declarar una 'inline value class' mediante `@JvmInline value class Width(val value: Int)`?
> - a. Permitir que la clase herede de múltiples clases base de rendimiento nativo.
> - b. Hacer que la propiedad sea mutable y pública automáticamente.
> - c. Proporcionar seguridad de tipos específica eliminando la sobrecarga de memoria que supone la asignación de un objeto en el `heap`.
> - d. Generar automáticamente métodos de desestructuración `component1()` y `component2()`.

> [!success]- Respuesta
>
> - c. ✅ Proporcionar seguridad de tipos específica eliminando la sobrecarga de memoria que supone la asignación de un objeto en el `heap`.
>
> *Por qué:* da seguridad de tipos (`Width` no es un `Int` cualquiera) sin el coste de crear un objeto en el *heap*: en ejecución se usa el valor envuelto. [[07 - POO II#Inline value classes|Ver Inline value classes]]

> [!question] P7.14 · override en interfaces
> En la implementación de una interfaz por parte de una clase concreta en Kotlin, ¿cuál es la regla respecto a la palabra reservada `override`?
> - a. Solo es requerida para las propiedades, pero no para las funciones miembros.
> - b. Es completamente obligatoria al implementar o sobrescribir cualquier método o propiedad de la interfaz.
> - c. Es opcional si el método de la interfaz tiene una implementación por defecto.
> - d. Está prohibida cuando se implementa un método abstracto que carece de cuerpo en la interfaz.

> [!success]- Respuesta
>
> - b. ✅ Es completamente obligatoria al implementar o sobrescribir cualquier método o propiedad de la interfaz.
>
> *Por qué:* al implementar un miembro de una interfaz hay que poner `override` siempre, tenga o no implementación por defecto. [[07 - POO II#Interfaces|Ver Interfaces]]

> [!question] P7.15 · componentN() a mano
> ¿Qué requisito debe cumplir una clase personalizada que NO sea una 'data class' para permitir el uso de la sintaxis de desestructuración?
> - a. Debe anotar la clase con `@EnableDestructuring` y hacer públicos sus campos.
> - b. Debe heredar de la clase base `Tuple` u `OrderedStructure`.
> - c. Debe definir funciones de operador llamadas `component1()`, `component2()`, etc., marcadas con la palabra reservada `operator`.
> - d. Debe implementar la interfaz pública `Destructurable`.

> [!success]- Respuesta
>
> - c. ✅ Debe definir funciones de operador llamadas `component1()`, `component2()`, etc., marcadas con la palabra reservada `operator`.
>
> *Por qué:* para desestructurar una clase normal, hay que definirle funciones `operator fun component1()`, `component2()`… [[07 - POO II#Desestructuración|Ver Desestructuración]]

> [!question] P7.16 · Desestructuración por posición
> Dada la declaración `data class User(val name: String, val age: Int, val id: Long)`, ¿cómo funciona la desestructuración al ejecutar `val (a, b) = user`?
> - a. Asigna `a` a `name` y `b` a `id` omitiendo las propiedades del tipo básico `Int`.
> - b. Asigna `a` y `b` buscando coincidencias por nombre de variable con las propiedades de la clase.
> - c. Produce un error de compilación porque la cantidad de variables debe coincidir exactamente con el número total de propiedades.
> - d. Asigna `a` a `name` y `b` a `age` en función de su orden posicional utilizando `component1()` y `component2()`.

> [!success]- Respuesta
>
> - d. ✅ Asigna `a` a `name` y `b` a `age` en función de su orden posicional utilizando `component1()` y `component2()`.
>
> *Por qué:* va por **posición**: `a = component1()` (`name`) y `b = component2()` (`age`). Se pueden coger menos variables que propiedades (c). [[07 - POO II#Desestructuración|Ver Desestructuración]]

> [!question] P7.17 · data class open
> ¿Qué ocurre si se intenta declarar una 'data class' marcada con el modificador `open` para heredar de ella?
> - a. Se convierte automáticamente en una 'sealed class'.
> - b. Se compila normalmente permitiendo la herencia.
> - c. El modificador `open` es ignorado por el compilador sin lanzar errores.
> - d. Produce un error de compilación ya que una 'data class' no puede ser marcada como `open`, `abstract`, `sealed` o `inner`.

> [!success]- Respuesta
>
> - d. ✅ Produce un error de compilación ya que una 'data class' no puede ser marcada como `open`, `abstract`, `sealed` o `inner`.
>
> *Por qué:* una `data class` no puede ser `open`, `abstract`, `sealed` ni `inner`: es un error de compilación. [[07 - POO II#Data class|Ver Data class]]

> [!question] P7.18 · Métodos en interfaces
> ¿Cuál es el comportamiento por defecto de los métodos declarados dentro de una interfaz en Kotlin?
> - a. Requieren el modificador `open` explícito para poder ser sobrescritos.
> - b. Son abstractos por defecto si no contienen cuerpo, o tienen implementación por defecto si contienen un bloque de código.
> - c. Son privados por defecto para la interfaz y deben marcarse como `public` manualmente.
> - d. Son finales por defecto y no pueden tener cuerpo.

> [!success]- Respuesta
>
> - b. ✅ Son abstractos por defecto si no contienen cuerpo, o tienen implementación por defecto si contienen un bloque de código.
>
> *Por qué:* si no tienen cuerpo son abstractos; si lo tienen, esa es su implementación por defecto. Son `public` y se pueden sobrescribir sin `open`. [[07 - POO II#Interfaces|Ver Interfaces]]

> [!question] P7.19 · Constructor de sealed: protected
> En cuanto a los modificadores de visibilidad, ¿cuál es la visibilidad por defecto del constructor de una 'sealed class'?
> - a. `protected`
> - b. `private` obligatoriamente sin posibilidad de cambio.
> - c. `public`
> - d. `internal`

> [!success]- Respuesta
>
> - a. ✅ `protected`
>
> *Por qué:* el constructor de una `sealed class` es `protected` por defecto (también puede ser `private`, pero nunca `public`). [[07 - POO II#Sealed classes|Ver Sealed classes]]

> [!question] P7.20 · Pair en una API
> En el desarrollo de bibliotecas en Kotlin, ¿por qué puede ser problemático exponer tipos genéricos como `Pair<String, String>` en la API pública en lugar de una 'data class' personalizada?
> - a. Porque los objetos `Pair` consumen el doble de memoria de pila (`stack`) que una 'data class'.
> - b. Porque `Pair` no admite el uso de funciones de extensión.
> - c. Porque `Pair` no es compatible con el código Java.
> - d. Porque `Pair` carece de significado semántico, haciendo que `first` y `second` resulten ambiguos y reduzcan la legibilidad y mantenibilidad del código.

> [!success]- Respuesta
>
> - d. ✅ Porque `Pair` carece de significado semántico, haciendo que `first` y `second` resulten ambiguos y reduzcan la legibilidad y mantenibilidad del código.
>
> *Por qué:* `first` y `second` no dicen qué significa cada valor. Una `data class` con nombres claros se lee y se mantiene mejor. [[07 - POO II#Pair y Triple|Ver Pair y Triple]]

> [!question] P7.21 · data class frente a record
> ¿En qué se diferencia principalmente una 'data class' de Kotlin de un `record` introducido en Java 16?
> - a. Las 'data class' generan el método `copy()` y métodos `componentN()`, los cuales no son generados por los `record` de Java.
> - b. Los `record` de Java pueden heredar de otras clases base, a diferencia de las 'data class' que no admiten herencia.
> - c. Las 'data class' de Kotlin no soportan constructores secundarios ni parámetros con valores por defecto.
> - d. Los `record` de Java permiten campos mutables mientras que las 'data class' de Kotlin son estrictamente inmutables.

> [!success]- Respuesta
>
> - a. ✅ Las 'data class' generan el método `copy()` y métodos `componentN()`, los cuales no son generados por los `record` de Java.
>
> *Por qué:* las `data class` generan `copy()` y `componentN()`, que los `record` de Java no tienen. Ninguno de los dos admite herencia de clases (b). [[07 - POO II#Data class|Ver Data class]]

> [!question] P7.22 · entries / values()
> En el caso de las clases enumeradas (`enum class`), ¿qué método predefinido permite obtener un array con todas sus constantes representadas?
> - a. `EnumClass.all()`
> - b. `EnumClass.entries` (o `EnumClass.values()`)
> - c. `EnumClass.toList()`
> - d. `EnumClass.components()`

> [!success]- Respuesta
>
> - b. ✅ `EnumClass.entries` (o `EnumClass.values()`)
>
> *Por qué:* `entries` (desde Kotlin 1.9, se recomienda) o `values()` dan todas las constantes del enum. [[07 - POO II#Enumeraciones|Ver Enumeraciones]]

> [!question] P7.23 · Objeto anónimo con clase o interfaz
> ¿Qué diferencia sintáctica existe al crear una 'anonymous object expression' que hereda de una clase base abstracta frente a una que implementa una interfaz?
> - a. Las expresiones de objeto no pueden heredar de clases abstractas, solo pueden implementar interfaces.
> - b. Al heredar de la clase base se deben incluir paréntesis después del nombre de la clase para invocar su constructor; al implementar la interfaz no se usan paréntesis.
> - c. La interfaz requiere la palabra reservada `implements` dentro de la expresión de objeto.
> - d. No existe ninguna diferencia; ambas utilizan paréntesis tras el tipo superordinado.

> [!success]- Respuesta
>
> - b. ✅ Al heredar de la clase base se deben incluir paréntesis después del nombre de la clase para invocar su constructor; al implementar la interfaz no se usan paréntesis.
>
> *Por qué:* si hereda de una clase, se llama a su constructor con paréntesis (`object : Base() {}`); si implementa una interfaz, va sin paréntesis (`object : Listener {}`). [[07 - POO II#Anonymous object expression|Ver Anonymous object expression]]

> [!question] P7.24 · _ para ignorar
> ¿Cuál es la forma recomendada en Kotlin para omitir un componente que no nos interesa durante una declaración por desestructuración?
> - a. Dejar un espacio en blanco entre las comas, por ejemplo `val (a, , c) = triple`.
> - b. Utilizar la palabra reservada `null`, por ejemplo `val (a, null, c) = triple`.
> - c. Utilizar el carácter de guión bajo `_`, por ejemplo `val (a, _, c) = triple`.
> - d. Escribir la palabra `void` en el lugar del componente descartado.

> [!success]- Respuesta
>
> - c. ✅ Utilizar el carácter de guión bajo `_`, por ejemplo `val (a, _, c) = triple`.
>
> *Por qué:* `_` marca un componente que no te interesa, y así no se llama a su `componentN()`. [[07 - POO II#Desestructuración|Ver Desestructuración]]

> [!question] P7.25 · Sealed con varios constructores
> Si una clase extiende una 'sealed class' que posee varios constructores secundarios, ¿cuál es el requisito respecto a la superclase?
> - a. La subclase debe invocar explícitamente a uno de los constructores de la superclase en su cabecera o mediante `super()`.
> - b. La subclase no puede invocar constructores secundarios de la clase sellada.
> - c. La subclase debe ser declarada indefectiblemente como un 'data object'.
> - d. El compilador desactiva la comprobación exhaustiva del `when`.

> [!success]- Respuesta
>
> - a. ✅ La subclase debe invocar explícitamente a uno de los constructores de la superclase en su cabecera o mediante `super()`.
>
> *Por qué:* la subclase tiene que llamar a uno de los constructores de la `sealed` en su cabecera (o con `super(...)` desde un constructor secundario). [[07 - POO II#Sealed classes|Ver Sealed classes]]

> [!question] P7.26 · Pair
> Al definir un par de valores simples en Kotlin sin crear una clase personalizada, ¿qué contenedor inmutable genérico de la librería estándar se debe emplear?
> - a. `Map.Entry<A, B>`
> - b. `Pair<A, B>`
> - c. `Tuple2<A, B>`
> - d. `Doublet<A, B>`

> [!success]- Respuesta
>
> - b. ✅ `Pair<A, B>`
>
> *Por qué:* `Pair<A, B>` es la `data class` de la biblioteca estándar para dos valores. `Tuple2` y `Doublet` no existen. [[07 - POO II#Pair y Triple|Ver Pair y Triple]]

> [!question] P7.27 · to
> ¿Cuál es la forma recomendada en Kotlin para crear rápidamente una instancia de la clase `Pair` utilizando sintaxis infija?
> - a. Usar el operador infijo `and`, por ejemplo: `"clave" and 100`.
> - b. Emplear el operador de tupla binaria `("clave", 100)`.
> - c. Utilizar la función de extensión infija `to`, por ejemplo: `"clave" to 100`.
> - d. Llamar a la función `Pair.of("clave", 100)`.

> [!success]- Respuesta
>
> - c. ✅ Utilizar la función de extensión infija `to`, por ejemplo: `"clave" to 100`.
>
> *Por qué:* `"clave" to 100` crea un `Pair`, usando la función infija `to`. [[07 - POO II#Pair y Triple|Ver Pair y Triple]]

> [!question] P7.28 · override val en el primario
> Dada una interfaz `interface Named { val name: String }`, ¿cuál de las siguientes implementaciones dentro de una clase concreta es VÁLIDA?
> - a. `class Person : Named { val name: String = "Baldomero" }`
> - b. `class Person(override val name: String) : Named`
> - c. `class Person(val name: String) : Named`
> - d. `class Person : Named { field = "Baldomero" }`

> [!success]- Respuesta
>
> - b. ✅ `class Person(override val name: String) : Named`
>
> *Por qué:* la propiedad que viene de la interfaz hay que sobrescribirla: `override val name`, que puede ir en el primario. Sin `override` (a, c) no compila. [[07 - POO II#Interfaces|Ver Interfaces]]

> [!question] P7.29 · Desestructurar un Pair
> Si se desestructura un `Pair` mediante la instrucción `val (x, y) = pair`, ¿a qué métodos equivale internamente esta declaración?
> - a. `val x = pair.left; val y = pair.right`
> - b. `val x = pair.key; val y = pair.value`
> - c. `val x = pair.get(0); val y = pair.get(1)`
> - d. `val x = pair.first; val y = pair.second`

> [!success]- Respuesta
>
> - d. ✅ `val x = pair.first; val y = pair.second`
>
> *Por qué:* `val (x, y) = pair` es `x = pair.component1()` (`first`) e `y = pair.component2()` (`second`). [[07 - POO II#Pair y Triple|Ver Pair y Triple]]

> [!question] P7.30 · Instanciar una abstracta
> ¿Cuál es el resultado de intentar instanciar directamente una clase abstracta mediante `val a = MyAbstractClass()`?
> - a. Se crea una expresión de objeto anónimo automáticamente.
> - b. Se lanza una excepción `InstantiationException` exclusivamente en tiempo de ejecución.
> - c. Produce un error de compilación porque las clases abstractas no pueden ser instanciadas.
> - d. Se crea un objeto con valores nulos para sus miembros abstractos.

> [!success]- Respuesta
>
> - c. ✅ Produce un error de compilación porque las clases abstractas no pueden ser instanciadas.
>
> *Por qué:* una clase abstracta no se puede instanciar: es un error de compilación. Se usa una subclase o un `object : MyAbstractClass() {}`. [[07 - POO II#Clases abstractas|Ver Clases abstractas]]

> [!question] P7.31 · toString propio en data class
> Si una 'data class' invalida explícitamente el método `toString()` en su cuerpo, ¿cómo reacciona el compilador de Kotlin?
> - a. Respeta la implementación personalizada del desarrollador y no autogenera la versión por defecto de `toString()`.
> - b. Sobrescribe la versión del usuario con la autogenerada durante la fase de empaquetado del `bytecode`.
> - c. Genera un error de compilación indicando duplicidad de funciones.
> - d. La clase pierde automáticamente su condición de 'data class'.

> [!success]- Respuesta
>
> - a. ✅ Respeta la implementación personalizada del desarrollador y no autogenera la versión por defecto de `toString()`.
>
> *Por qué:* si escribes tu `toString()` (o `equals`/`hashCode`), el compilador usa el tuyo y no genera el suyo. [[07 - POO II#Data class|Ver Data class]]

> [!question] P7.32 · Método abstracto en enum
> ¿Cómo se comporta una 'enum class' en Kotlin cuando declara un método abstracto en su cuerpo?
> - a. Cada constante declarada en la enumeración está obligada a proporcionar su propia implementación mediante un cuerpo de clase individual.
> - b. Solo la primera constante necesita implementarlo; las demás heredan la primera implementación.
> - c. Proproduce un error de compilación ya que las enumeraciones no pueden contener miembros abstractos.
> - d. El método debe implementarse en un 'companion object' dentro de la 'enum class'.

> [!success]- Respuesta
>
> - a. ✅ Cada constante declarada en la enumeración está obligada a proporcionar su propia implementación mediante un cuerpo de clase individual.
>
> *Por qué:* cada constante tiene que implementarlo en su propio cuerpo: `RED { override fun ... }`. [[07 - POO II#Enumeraciones|Ver Enumeraciones]]

> [!question] P7.33 · value class frente a typealias
> ¿En qué se diferencia una 'inline value class' de un `typealias` en Kotlin?
> - a. Un `typealias` permite definir bloques `init` de validación y la 'inline value class' no.
> - b. Las 'inline value class' introducen sobrecarga en el `heap` y el `typealias` no.
> - c. Una 'inline value class' crea un tipo real con seguridad de tipos que el compilador impide asignar directamente a una variable del tipo subyacente.
> - d. Un `typealias` crea un tipo totalmente nuevo incompatible en asignaciones, mientras que la 'inline value class' es solo un sobrenombre.

> [!success]- Respuesta
>
> - c. ✅ Una 'inline value class' crea un tipo real con seguridad de tipos que el compilador impide asignar directamente a una variable del tipo subyacente.
>
> *Por qué:* un `typealias` es solo otro nombre para el mismo tipo, y se mezclan sin problema. Una *value class* es un tipo nuevo: no se puede asignar un `Int` donde se espera `Width`. [[07 - POO II#Inline value classes|Ver Inline value classes]]

> [!question] P7.34 · object en un when
> Si una de las opciones de una 'sealed class' se define como un `object Headline : Post()`, ¿cómo se evalúa dicha rama dentro del bloque `when`?
> - a. Se evalúa directamente usando la referencia de objeto `Post.Headline` (o `Headline`), ya que al ser una instancia única se comprueba su identidad estructural.
> - b. Se debe usar obligatoriamente `is Post.Headline`.
> - c. Los objetos singleton no pueden ser subclases de una 'sealed class'.
> - d. Requiere convertir previamente la variable con un `as Post.Headline`.

> [!success]- Respuesta
>
> - a. ✅ Se evalúa directamente usando la referencia de objeto `Post.Headline` (o `Headline`), ya que al ser una instancia única se comprueba su identidad estructural.
>
> *Por qué:* un `object` tiene una sola instancia, así que en el `when` se compara con su nombre (`Headline ->`), sin `is`. Con `is` también funcionaría, pero no hace falta (b). [[07 - POO II#Sealed classes|Ver Sealed classes]]

> [!question] P7.35 · Primario de una data class
> Al declarar una 'data class' en Kotlin, ¿cuál de las siguientes restricciones es obligatoria para su constructor primario?
> - a. Debe definir valores por defecto para todos sus parámetros para permitir la instanciación vacía.
> - b. Debe incluir únicamente propiedades inmutables declaradas con `val`.
> - c. No puede incluir visibilidad privada en sus parámetros de construcción.
> - d. Debe contener al menos un parámetro y todos sus parámetros deben ser marcados como `val` o `var`.

> [!success]- Respuesta
>
> - d. ✅ Debe contener al menos un parámetro y todos sus parámetros deben ser marcados como `val` o `var`.
>
> *Por qué:* tiene que tener al menos un parámetro, y todos con `val` o `var`. Pueden ser `var` (b) y pueden tener valores por defecto, que no son obligatorios (a). [[07 - POO II#Data class|Ver Data class]]

> [!question] P7.36 · operator en value class
> ¿Qué ocurre al intentar sobrecargar el operador `plus` (`operator fun plus(...)`) dentro de una 'inline value class'?
> - a. Exige que la propiedad del constructor sea declarada obligatoriamente como `var`.
> - b. No está permitido; las 'value class' no pueden sobrecargar operadores.
> - c. Permite realizar operaciones sintácticamente limpias con la clase sin necesidad de acceder continuamente a su propiedad `.value`.
> - d. Invalida automáticamente la optimización `inline`, forzando asignaciones en el `heap`.

> [!success]- Respuesta
>
> - c. ✅ Permite realizar operaciones sintácticamente limpias con la clase sin necesidad de acceder continuamente a su propiedad `.value`.
>
> *Por qué:* las *value classes* pueden sobrecargar operadores: así se escribe `a + b` en vez de andar con `.value`. [[07 - POO II#Inline value classes|Ver Inline value classes]]

> [!question] P7.37 · Propiedades en interfaces
> ¿Cuál es una restricción fundamental de las interfaces en Kotlin a la hora de declarar propiedades?
> - a. Las propiedades declaradas en una interfaz no pueden almacenar estado directo porque no poseen 'backing field' (`field`).
> - b. Toda propiedad de interfaz debe ser obligatoriamente de lectura y escritura (`var`).
> - c. Al implementar una propiedad `val` de una interfaz, la clase implementadora no puede redefinirla como `var`.
> - d. Las interfaces no pueden definir propiedades que tengan `getter` personalizado.

> [!success]- Respuesta
>
> - a. ✅ Las propiedades declaradas en una interfaz no pueden almacenar estado directo porque no poseen 'backing field' (`field`).
>
> *Por qué:* una interfaz no guarda estado: sus propiedades no tienen campo de respaldo. Pueden ser abstractas o tener un *getter* propio. [[07 - POO II#Interfaces|Ver Interfaces]]

> [!question] P7.38 · val con get() en interfaz
> ¿Qué ocurre si dentro del cuerpo de una interfaz se declara `val length: Int get() = 10`?
> - a. Asigna un campo de respaldo oculto (`field`) inicializado en 10 en la interfaz.
> - b. Proproduce un error de compilación porque las interfaces no pueden tener código en las propiedades.
> - c. Es una propiedad válida que no asigna estado ni 'backing field', devolviendo 10 cada vez que se consulte desde las clases implementadoras.
> - d. Obliga a la clase implementadora a declarar una variable pública llamada `field`.

> [!success]- Respuesta
>
> - c. ✅ Es una propiedad válida que no asigna estado ni 'backing field', devolviendo 10 cada vez que se consulte desde las clases implementadoras.
>
> *Por qué:* es válido: no tiene campo y el *getter* devuelve 10 cada vez que se lee. [[07 - POO II#Interfaces|Ver Interfaces]]

> [!question] P7.39 · Primario de una value class
> ¿Qué requisitos debe cumplir el constructor primario de una 'inline value class' en Kotlin?
> - a. Debe envolver exactamente una única propiedad inmutable (`val`).
> - b. Debe utilizar la palabra reservada `var` para permitir modificaciones `inline`.
> - c. Puede envolver múltiples propiedades siempre que todas sean `val`.
> - d. No debe contener ningún tipo de validación dentro del bloque `init`.

> [!success]- Respuesta
>
> - a. ✅ Debe envolver exactamente una única propiedad inmutable (`val`).
>
> *Por qué:* tiene que envolver exactamente **una** propiedad `val`. [[07 - POO II#Inline value classes|Ver Inline value classes]]

> [!question] P7.40 · Propiedad en el cuerpo de una data class
> ¿Qué ocurre con una propiedad declarada dentro del cuerpo de una 'data class' (fuera de su constructor primario)?
> - a. Causa un error de compilación ya que las 'data class' no permiten propiedades en el cuerpo.
> - b. Se incluye en la generación de `toString()`, pero se excluye de `equals()` y `hashCode()`.
> - c. Genera automáticamente un método `componentN()` adicional según el orden de su declaración en el cuerpo.
> - d. Es ignorada por el compilador al generar `equals()`, `hashCode()`, `toString()`, `copy()` y los métodos `componentN()`.

> [!success]- Respuesta
>
> - d. ✅ Es ignorada por el compilador al generar `equals()`, `hashCode()`, `toString()`, `copy()` y los métodos `componentN()`.
>
> *Por qué:* lo que se genera solo usa las propiedades del **constructor primario**. Las del cuerpo quedan fuera de `equals`, `hashCode`, `toString`, `copy` y `componentN`. [[07 - POO II#Data class|Ver Data class]]

> [!question] P7.41 · Triple
> ¿Cuáles son los nombres de las tres propiedades públicas de la 'data class' `Triple<A, B, C>` para acceder a sus elementos?
> - a. `left`, `center` y `right`
> - b. `first`, `second` y `third`
> - c. `component1`, `component2` y `component3` como únicas propiedades visibles.
> - d. `v1`, `v2` y `v3`

> [!success]- Respuesta
>
> - b. ✅ `first`, `second` y `third`
>
> *Por qué:* `first`, `second` y `third`. [[07 - POO II#Pair y Triple|Ver Pair y Triple]]

> [!question] P7.42 · Dónde van las subclases de una sealed
> ¿Cuál es la restricción principal sobre la ubicación geográfica en el código de las subclases directas de una 'sealed class' en Kotlin?
> - a. Deben ser obligatoriamente clases anidadas dentro de la propia 'sealed class'.
> - b. Deben estar marcadas individualmente con el modificador `internal` o `private`.
> - c. Deben declararse en el mismo archivo fuente donde está definida la 'sealed class'.
> - d. Deben estar definidas en el mismo paquete y módulo que la propia 'sealed class'.

> [!success]- Respuesta
>
> - d. ✅ Deben estar definidas en el mismo paquete y módulo que la propia 'sealed class'.
>
> *Por qué:* desde Kotlin 1.5 tienen que estar en el **mismo paquete y módulo** (antes, en el mismo archivo). [[07 - POO II#Sealed classes|Ver Sealed classes]]

> [!question] P7.43 · Objeto anónimo con interfaz
> ¿Cuál es la sintaxis correcta para instanciar un objeto anónimo que implementa una interfaz llamada `ActionListener` en Kotlin?
> - a. `val listener = new ActionListener() { ... }`
> - b. `val listener = ActionListener { ... }`
> - c. `val listener = object : ActionListener { ... }`
> - d. `val listener = object : ActionListener() { ... }`

> [!success]- Respuesta
>
> - c. ✅ `val listener = object : ActionListener { ... }`
>
> *Por qué:* `object : ActionListener { ... }`, sin paréntesis porque es una interfaz. `new` es de Java (a). [[07 - POO II#Anonymous object expression|Ver Anonymous object expression]]

> [!question] P7.44 · sealed frente a enum
> ¿Cuál es la diferencia conceptual principal entre una 'sealed class' y una 'enum class'?
> - a. Las 'enum class' pueden contener estado mutable mientras que las 'sealed class' son estrictamente inmutables.
> - b. No hay diferencia conceptual; 'sealed class' es simplemente el nombre moderno para las enumeraciones.
> - c. En una 'enum class' se restringe el número de instancias; en una 'sealed class' se restringe la jerarquía de herencia directa.
> - d. Una 'sealed class' solo admite objetos singleton `object`, mientras que 'enum class' admite instancias dinámicas.

> [!success]- Respuesta
>
> - c. ✅ En una 'enum class' se restringe el número de instancias; en una 'sealed class' se restringe la jerarquía de herencia directa.
>
> *Por qué:* un `enum` limita **las instancias** (un número fijo de constantes); una `sealed` limita **los subtipos**, y cada uno puede tener muchas instancias con su propio estado. [[07 - POO II#Sealed class vs enum|Ver Sealed class vs enum]]

> [!question] P7.45 · data object
> ¿Cuál es la sintaxis correcta para declarar un 'data object' llamado `UnknownState` en Kotlin?
> - a. `singleton data object UnknownState`
> - b. `object UnknownState : data()`
> - c. `data object UnknownState`
> - d. `data class object UnknownState`

> [!success]- Respuesta
>
> - c. ✅ `data object UnknownState`
>
> *Por qué:* se escribe `data object UnknownState`. [[07 - POO II#Data object declarations|Ver Data object declarations]]

> [!question] P7.46 · copy y componentN a mano
> En el contexto de las 'data classes', ¿cuál de las siguientes afirmaciones sobre los métodos `copy()` y `componentN()` es correcta?
> - a. Está prohibido proporcionar una implementación personalizada manual para `copy()` o `componentN()`.
> - b. El método `copy()` se genera únicamente si todas las propiedades del constructor primario son `val`.
> - c. Se pueden sobrescribir manualmente en el cuerpo de la clase si se requiere una lógica personalizada.
> - d. Los métodos `componentN()` se generan tanto para propiedades del constructor primario como para funciones miembro de la clase.

> [!success]- Respuesta
>
> - a. ✅ Está prohibido proporcionar una implementación personalizada manual para `copy()` o `componentN()`.
>
> *Por qué:* no se permite escribir tu propio `copy()` ni tus `componentN()` en una `data class`: los genera siempre el compilador. Con `toString`, `equals` y `hashCode` sí se puede. [[07 - POO II#Data class|Ver Data class]]

> [!question] P7.47 · Enum con interfaz
> En el caso de que una 'enum class' implemente una interfaz, ¿de qué maneras se puede proporcionar la implementación de los métodos de dicha interfaz?
> - a. Tanto de forma global para todas las constantes dentro del cuerpo del enum, como individualmente dentro del cuerpo de cada constante.
> - b. Solo se permite si la interfaz es marcadora y carece de métodos.
> - c. Únicamente de forma global en el cuerpo general de la 'enum class'.
> - d. Únicamente mediante expresiones de objeto fuera de la enumeración.

> [!success]- Respuesta
>
> - a. ✅ Tanto de forma global para todas las constantes dentro del cuerpo del enum, como individualmente dentro del cuerpo de cada constante.
>
> *Por qué:* la interfaz se puede implementar una vez para todas en el cuerpo del enum o por separado en cada constante. [[07 - POO II#Enumeraciones|Ver Enumeraciones]]

> [!question] P7.48 · when sin else con sealed
> ¿Por qué no se requiere una rama `else` al utilizar una estructura `when` con un argumento cuyo tipo es una 'sealed class'?
> - a. Porque el compilador realiza una conversión implícita de cualquier tipo no cubierto a `null`.
> - b. Porque el compilador conoce en tiempo de compilación todas las subclases directas posibles y puede comprobar que la evaluación es exhaustiva.
> - c. Porque las 'sealed class' heredan de la clase `Enum` que ya provee este comportamiento.
> - d. Porque las ramas no coincidentes lanzan automáticamente una excepción de tipo `IllegalStateException` en tiempo de ejecución.

> [!success]- Respuesta
>
> - b. ✅ Porque el compilador conoce en tiempo de compilación todas las subclases directas posibles y puede comprobar que la evaluación es exhaustiva.
>
> *Por qué:* el compilador conoce todos los subtipos directos y comprueba que el `when` los cubre todos, así que no hace falta `else`. [[07 - POO II#Sealed classes|Ver Sealed classes]]

> [!question] P7.49 · when con is
> Si se define una jerarquía sellada mediante `sealed class Response` con subclases `data class Success(val data: String)` y `data class Error(val code: Int)`, ¿cuál es la sintaxis correcta en un `when` para evaluar una variable `r` de este tipo?
> - a. `when(r.type) { "Success" -> ...; "Error" -> ... }`
> - b. `when(r) { case Success -> ...; case Error -> ... }`
> - c. `when(r) { is Response.Success -> ...; is Response.Error -> ... }` (o usando nombres directos si están importadas)
> - d. `when(r) { Response.Success -> ...; Response.Error -> ... }`

> [!success]- Respuesta
>
> - c. ✅ `when(r) { is Response.Success -> ...; is Response.Error -> ... }` (o usando nombres directos si están importadas)
>
> *Por qué:* para las `data class` (que tienen muchas instancias) se usa `is Response.Success ->`, y dentro ya hay *smart cast*. Sin `is` (d) es solo para los `object`. [[07 - POO II#Sealed classes|Ver Sealed classes]]

> [!question] P7.50 · Clases abstractas
> Respecto a las clases abstractas en Kotlin, ¿cuál de las siguientes afirmaciones sobre los modificadores de visibilidad y herencia es correcta?
> - a. Es obligatorio agregar el modificador `open` tanto a la clase abstracta como a sus métodos abstractos para permitir la herencia.
> - b. Los métodos concretos dentro de una clase abstracta son `open` por defecto y se pueden sobrescribir libremente.
> - c. Una clase abstracta en Kotlin puede ser instanciada si todos sus miembros abstractos tienen valores por defecto.
> - d. Toda clase abstracta es implícitamente `open`, y todos sus miembros marcados con `abstract` son implícitamente sobrescribibles.

> [!success]- Respuesta
>
> - d. ✅ Toda clase abstracta es implícitamente `open`, y todos sus miembros marcados con `abstract` son implícitamente sobrescribibles.
>
> *Por qué:* una clase abstracta ya es `open`, y sus miembros `abstract` se pueden sobrescribir (y hay que hacerlo). Sus métodos **concretos** siguen siendo `final` si no les pones `open` (b). [[07 - POO II#Clases abstractas|Ver Clases abstractas]]

> [!question] P7.51 · init en una value class
> ¿Qué ocurre internamente durante la compilación cuando se incluye un bloque `init` dentro de una 'inline value class'?
> - a. El compilador genera un método estático factoría especial que incluye la lógica de construcción y las validaciones del bloque `init`.
> - b. El compilador elimina el bloque `init` porque no se permiten validaciones en tipos `inline`.
> - c. Lanza un error de compilación a menos que la clase implemente la interfaz `Validatable`.
> - d. El bloque `init` fuerza a la clase a instanciarse siempre en el `heap` anulando la optimización `inline`.

> [!success]- Respuesta
>
> - a. ✅ El compilador genera un método estático factoría especial que incluye la lógica de construcción y las validaciones del bloque `init`.
>
> *Por qué:* el compilador genera un método estático factoría con la construcción y el código del `init`. [[07 - POO II#Inline value classes|Ver Inline value classes]]

### Tema 8 · POO en Kotlin III

Apuntes del tema: [[08 - POO III]]

> [!question] P8.1 · @file:JvmName
> ¿Qué anotación debe utilizarse en la primera línea de un archivo Kotlin para personalizar el nombre de la clase JVM generada para sus funciones top-level?
> - a. @file:JvmName("NuevoNombre")
> - b. @file:ClassAlias("NuevoNombre")
> - c. @JvmStatic("NuevoNombre")
> - d. @JvmFileName("NuevoNombre")

> [!success]- Respuesta
>
> - a. ✅ @file:JvmName("NuevoNombre")
>
> *Por qué:* `@file:JvmName("NuevoNombre")`, antes del `package`, cambia el nombre de la clase JVM (que por defecto es `ArchivoKt`). `@JvmStatic` es para otra cosa (c). [[08 - POO III#1. Top-level functions|Ver 1 · Top-level functions]]

> [!question] P8.2 · Delegación con by
> ¿Qué palabra clave se utiliza para realizar la delegación de implementación de una interfaz en Kotlin?
> - a. delegate
> - b. implements
> - c. using
> - d. by

> [!success]- Respuesta
>
> - d. ✅ by
>
> *Por qué:* `class A(b: Base) : Base by b` delega en `b` la implementación de la interfaz. [[08 - POO III#8. Delegación de implementación de interfaces|Ver 8 · Delegación de implementación de interfaces]]

> [!question] P8.3 · Cuándo salta observable
> ¿En qué momento se ejecuta la lambda pasada a `Delegates.observable()`?
> - a. Después de que el nuevo valor ha sido almacenado en la propiedad.
> - b. En cada operación de lectura de la propiedad.
> - c. Antes de que la propiedad cambie de valor, permitiendo cancelar la asignación.
> - d. Solo cuando la propiedad cambia a un valor no nulo.

> [!success]- Respuesta
>
> - a. ✅ Después de que el nuevo valor ha sido almacenado en la propiedad.
>
> *Por qué:* la lambda de `observable` se ejecuta **después** de guardar el nuevo valor. El que va antes y puede cancelar es `vetoable` (c). [[08 - POO III#13.2 Delegates.observable()|Ver 13.2 · Delegates.observable()]]

> [!question] P8.4 · inc() devuelve un objeto nuevo
> Si se sobrecarga el operador de incremento `a++`, ¿qué exige la convención respecto al valor devuelto por la función de operador `inc()`?
> - a. Debe devolver un entero con la diferencia calculada.
> - b. Debe devolver un nuevo objeto del mismo tipo que represente el valor incrementado.
> - c. Solo funciona si la clase implementa la interfaz Incrementable.
> - d. Debe modificar la instancia actual y devolver `Unit`.

> [!success]- Respuesta
>
> - b. ✅ Debe devolver un nuevo objeto del mismo tipo que represente el valor incrementado.
>
> *Por qué:* `inc()` no debe modificar el objeto: devuelve uno nuevo con el valor incrementado, y el compilador lo asigna a la variable. [[08 - POO III#7. Sobrecarga de operadores|Ver 7 · Sobrecarga de operadores]]

> [!question] P8.5 · private top-level
> ¿En qué se diferencia una `top-level function` de un método estático tradicional de Java en términos de visibilidad dentro del mismo archivo?
> - a. Las funciones top-level declaradas como privadas solo son visibles para los elementos definidos dentro del mismo archivo fuente.
> - b. Las funciones top-level de Kotlin solo existen dentro del entorno de desarrollo.
> - c. Las funciones top-level de Kotlin no se pueden importar en otros archivos.
> - d. No hay diferencia; ambas funcionan exactamente igual.

> [!success]- Respuesta
>
> - a. ✅ Las funciones top-level declaradas como privadas solo son visibles para los elementos definidos dentro del mismo archivo fuente.
>
> *Por qué:* una función *top-level* con `private` solo se ve dentro de su archivo, cosa que no existe en Java. [[08 - POO III#1. Top-level functions|Ver 1 · Top-level functions]]

> [!question] P8.6 · vetoable
> ¿Cuál es la característica distintiva de `Delegates.vetoable()` en comparación con `Delegates.observable()`?
> - a. Que se ejecuta de forma asíncrona en un hilo secundario.
> - b. Que la lambda debe devolver un Boolean para aceptar (true) o rechazar (false) la asignación antes de que ocurra.
> - c. Que solo funciona con propiedades de solo lectura `val`.
> - d. Que lanza una excepción `VetoException` si la condición no se cumple.

> [!success]- Respuesta
>
> - b. ✅ Que la lambda debe devolver un Boolean para aceptar (true) o rechazar (false) la asignación antes de que ocurra.
>
> *Por qué:* la lambda devuelve un `Boolean`: con `true` acepta el nuevo valor y con `false` lo rechaza, antes de que se guarde. No lanza excepciones (d). [[08 - POO III#13.3 Delegates.vetoable()|Ver 13.3 · Delegates.vetoable()]]

> [!question] P8.7 · operator
> Para poder sobrecargar un operador en una clase personalizada en Kotlin, ¿qué palabra reservada debe anteceder a la definición de la función?
> - a. operator
> - b. override
> - c. infix
> - d. overload

> [!success]- Respuesta
>
> - a. ✅ operator
>
> *Por qué:* las funciones que sobrecargan un operador llevan el modificador `operator`. `infix` es para la notación infija (c). [[08 - POO III#7. Sobrecarga de operadores|Ver 7 · Sobrecarga de operadores]]

> [!question] P8.8 · Traducción de \=\=
> ¿Cómo traduce el compilador de Kotlin el operador de igualdad estructurada `a == b`?
> - a. Objects.equals(a, b)
> - b. a?.equals(b) ?: (b \=\=\= null)
> - c. a.equals(b)
> - d. a.compareTo(b) \=\= 0

> [!success]- Respuesta
>
> - b. ✅ a?.equals(b) ?: (b \=\=\= null)
>
> *Por qué:* `a == b` se convierte en `a?.equals(b) ?: (b === null)`, así que es seguro con nulos. [[08 - POO III#7. Sobrecarga de operadores|Ver 7 · Sobrecarga de operadores]]

> [!question] P8.9 · Dónde va el delegado
> En el patrón de delegación con `by`, ¿dónde se declara el objeto delegado?
> - a. Únicamente dentro del cuerpo de la clase mediante un bloque `init`.
> - b. En el encabezado de la clase, inmediatamente después del nombre de la interfaz implementada seguido de `by`.
> - c. Dentro del 'companion object' de la clase delegante.
> - d. En un archivo externo mediante una anotación.

> [!success]- Respuesta
>
> - b. ✅ En el encabezado de la clase, inmediatamente después del nombre de la interfaz implementada seguido de `by`.
>
> *Por qué:* en la cabecera: `: Interfaz by objeto`, normalmente usando un parámetro del constructor. [[08 - POO III#8. Delegación de implementación de interfaces|Ver 8 · Delegación de implementación de interfaces]]

> [!question] P8.10 · Inicializar la top-level
> A diferencia de las variables locales, ¿qué requisito obligatorio imponen las propiedades de primer nivel (top-level properties)?
> - a. Deben ser definidas dentro del bloque main.
> - b. Deben ser marcadas explícitamente con la palabra reservada `const`.
> - c. Solo pueden ser de tipos primitivos o tipos no nullables.
> - d. Deben ser forzosamente inicializadas al declararlas.

> [!success]- Respuesta
>
> - d. ✅ Deben ser forzosamente inicializadas al declararlas.
>
> *Por qué:* una propiedad *top-level* hay que inicializarla al declararla (salvo que sea `lateinit`). No tiene que ser `const` (b). [[08 - POO III#2. Top-level properties|Ver 2 · Top-level properties]]

> [!question] P8.11 · Tipo del parámetro de plus
> Al definir la sobrecarga de un operador como `plus`, si se desea invocar `point + 5.0` donde `point` es un `Point`, ¿cuál debe ser el tipo del argumento recibido en la función `operator fun plus(...)`?
> - a. Double
> - b. Any
> - c. Point
> - d. Number

> [!success]- Respuesta
>
> - a. ✅ Double
>
> *Por qué:* el parámetro de `plus` es el operando de la derecha. Para `point + 5.0` tiene que ser `Double`. [[08 - POO III#7. Sobrecarga de operadores|Ver 7 · Sobrecarga de operadores]]

> [!question] P8.12 · by ::oldName
> ¿Cuál es la sintaxis correcta para delegar el acceso de una propiedad a otra propiedad dentro de la misma clase?
> - a. var newName: String by oldName
> - b. var newName: String delegateTo oldName
> - c. var newName: String by this.oldName()
> - d. var newName: String by ::oldName

> [!success]- Respuesta
>
> - d. ✅ var newName: String by ::oldName
>
> *Por qué:* para delegar en otra propiedad se usa una referencia a ella: `var newName by ::oldName` (o `this::oldName`). [[08 - POO III#10. Delegación básica a otra propiedad del mismo objeto|Ver 10 · Delegación básica a otra propiedad del mismo objeto]]

> [!question] P8.13 · lazy solo con val
> ¿Con qué tipo de propiedades se puede utilizar el delegado 'by lazy'?
> - a. Solo con variables marcadas con `lateinit`.
> - b. Únicamente con propiedades de solo lectura `val`.
> - c. Únicamente con propiedades mutables `var`.
> - d. Con cualquier propiedad independientemente de que sea `val` o `var`.

> [!success]- Respuesta
>
> - b. ✅ Únicamente con propiedades de solo lectura `val`.
>
> *Por qué:* `by lazy` es para `val`: el valor se calcula una vez y no se puede reasignar. Para un `var` sin valor inicial está `lateinit`. [[08 - POO III#11. Inicialización perezosa con lazy|Ver 11 · Inicialización perezosa con lazy]]

> [!question] P8.14 · += sin plusAssign
> ¿Cuál es el resultado de la expresión de operador asignación compulsiva `a += b` si la clase de `a` no define `plusAssign`, pero sí `plus` y `a` es una variable `var`?
> - a. Modifica directamente el estado interno del objeto `a` sin reasignarlo.
> - b. Genera un error de compilación inmediato por falta del operador de asignación.
> - c. Lanza un `UnsupportedOperationException`.
> - d. Se traduce automáticamente a `a = a.plus(b)`.

> [!success]- Respuesta
>
> - d. ✅ Se traduce automáticamente a `a = a.plus(b)`.
>
> *Por qué:* si no hay `plusAssign` pero sí `plus` y la variable es `var`, `a += b` se convierte en `a = a.plus(b)`. [[08 - POO III#7. Sobrecarga de operadores|Ver 7 · Sobrecarga de operadores]]

> [!question] P8.15 · in → contains
> Cuando se evalúa la expresión 'a in b', ¿qué método se ejecuta internamente y sobre cuál de los operandos?
> - a. Se ejecuta `a.contains(b)`.
> - b. Se ejecuta `a.inside(b)`.
> - c. Se ejecuta `b.contains(a)`.
> - d. Se ejecuta `b.has(a)`.

> [!success]- Respuesta
>
> - c. ✅ Se ejecuta `b.contains(a)`.
>
> *Por qué:* `a in b` se traduce a `b.contains(a)`: se llama sobre el operando de la **derecha**. [[08 - POO III#7. Sobrecarga de operadores|Ver 7 · Sobrecarga de operadores]]

> [!question] P8.16 · Top-level en la JVM
> ¿Cómo representa la JVM internamente una función de primer nivel (top-level function) definida en Kotlin en un archivo llamado `NetworkUtils.kt`?
> - a. Como una función global nativa sin vinculación a ninguna clase Java.
> - b. Como una propiedad de tipo lambda dentro de la interfaz NetworkUtils.
> - c. Como un método de instancia dentro de una clase singleton llamada NetworkUtils.
> - d. Como un método estático dentro de una clase generada automáticamente llamada NetworkUtilsKt.

> [!success]- Respuesta
>
> - d. ✅ Como un método estático dentro de una clase generada automáticamente llamada NetworkUtilsKt.
>
> *Por qué:* se compila como método `static` de una clase generada con el nombre del archivo más `Kt`: `NetworkUtilsKt`. [[08 - POO III#1. Top-level functions|Ver 1 · Top-level functions]]

> [!question] P8.17 · Parámetros de observable
> ¿Qué parámetros recibe la lambda proporcionada a `Delegates.observable()`?
> - a. (oldValue: T, newValue: T)
> - b. (thisRef: Any?, newValue: T)
> - c. (property: KProperty\<*>, oldValue: T, newValue: T)
> - d. (newValue: T)

> [!success]- Respuesta
>
> - c. ✅ (property: KProperty\<*>, oldValue: T, newValue: T)
>
> *Por qué:* la lambda recibe `(property, oldValue, newValue)`, con `property` de tipo `KProperty<*>`. [[08 - POO III#13.2 Delegates.observable()|Ver 13.2 · Delegates.observable()]]

> [!question] P8.18 · Extensión del companion
> ¿Cuál es la sintaxis correcta para declarar una función de extensión sobre el 'companion object' de una clase `Widget`?
> - a. fun companion Widget.myExtension()
> - b. fun Widget.static.myExtension()
> - c. fun Widget::Companion.myExtension()
> - d. fun Widget.Companion.myExtension()

> [!success]- Respuesta
>
> - d. ✅ fun Widget.Companion.myExtension()
>
> *Por qué:* `fun Widget.Companion.myExtension()`, y se llama como `Widget.myExtension()`. [[08 - POO III#5. Extension functions|Ver 5 · Extension functions]]

> [!question] P8.19 · ..\< → rangeUntil
> ¿Qué traduce la expresión de rango abierto `a..<b` introducida en versiones recientes de Kotlin?
> - a. a.rangeUntil(b)
> - b. a.until(b)
> - c. a.openRange(b)
> - d. a.rangeTo(b)

> [!success]- Respuesta
>
> - a. ✅ a.rangeUntil(b)
>
> *Por qué:* `a..<b` se traduce a `a.rangeUntil(b)`; `a..b` llama a `rangeTo` (d). [[08 - POO III#7. Sobrecarga de operadores|Ver 7 · Sobrecarga de operadores]]

> [!question] P8.20 · a() → invoke
> ¿A qué se traduce internamente el operador de llamada a función `a()`?
> - a. a.call()
> - b. a.run()
> - c. a.execute()
> - d. a.invoke()

> [!success]- Respuesta
>
> - d. ✅ a.invoke()
>
> *Por qué:* llamar a un objeto como si fuera una función (`a()`) se traduce a `a.invoke()`. [[08 - POO III#7. Sobrecarga de operadores|Ver 7 · Sobrecarga de operadores]]

> [!question] P8.21 · Cuándo se evalúa lazy
> En la delegación de propiedades con `lazy`, ¿cuándo se evalúa el bloque lambda pasado como argumento?
> - a. Cada vez que se consulta la propiedad en el código.
> - b. Inmediatamente cuando la clase contenedora es instanciada.
> - c. Durante la fase de compilación del proyecto.
> - d. La primera vez que se lee la propiedad.

> [!success]- Respuesta
>
> - d. ✅ La primera vez que se lee la propiedad.
>
> *Por qué:* la lambda se ejecuta la **primera vez** que se lee la propiedad; luego se devuelve el valor guardado. [[08 - POO III#11. Inicialización perezosa con lazy|Ver 11 · Inicialización perezosa con lazy]]

> [!question] P8.22 · Llamarla desde Java
> En un archivo `Utils.kt`, declaras `fun greet() { println("Hello") }`. ¿Cómo se debe invocar esta función desde código Java?
> - a. Utils.Companion.greet();
> - b. Utils.greet();
> - c. UtilsKt.greet();
> - d. new Utils().greet();

> [!success]- Respuesta
>
> - c. ✅ UtilsKt.greet();
>
> *Por qué:* desde Java se llama como un método estático de la clase `UtilsKt`: `UtilsKt.greet()`. [[08 - POO III#1. Top-level functions|Ver 1 · Top-level functions]]

> [!question] P8.23 · provideDelegate
> En la implementación de `PropertyDelegateProvider`, ¿qué método se debe implementar para validar y proveer un objeto delegado?
> - a. operator fun provideDelegate(thisRef: Any?, property: KProperty\<*>): Delegate
> - b. operator fun getValue(thisRef: Any?, property: KProperty\<*>): Delegate
> - c. fun getDelegateProvider(): Delegate
> - d. fun createDelegate(): Delegate

> [!success]- Respuesta
>
> - a. ✅ operator fun provideDelegate(thisRef: Any?, property: KProperty\<*>): Delegate
>
> *Por qué:* un *delegate provider* implementa `operator fun provideDelegate(thisRef, property)`, que crea y devuelve el delegado (y puede validar antes). [[08 - POO III#9. Property delegation|Ver 9 · Property delegation]]

> [!question] P8.24 · private top-level
> ¿Qué ocurre si se declara una función top-level con modificador de visibilidad `private`?
> - a. Solo es accesible dentro del mismo módulo de compilación.
> - b. Se convierte en un método protegido de la clase generada en bytecode.
> - c. Produce un error de compilación porque las funciones top-level deben ser públicas obligatoriamente.
> - d. Solo se puede invocar dentro del mismo archivo donde fue definida.

> [!success]- Respuesta
>
> - d. ✅ Solo se puede invocar dentro del mismo archivo donde fue definida.
>
> *Por qué:* solo se puede usar dentro del archivo donde está. Lo del módulo sería `internal` (a). [[08 - POO III#1. Top-level functions|Ver 1 · Top-level functions]]

> [!question] P8.25 · notNull frente a lateinit
> ¿Qué ventaja clave ofrece `Delegates.notNull()` sobre la palabra clave `lateinit`?
> - a. Se puede utilizar con tipos primitivos como Int, Boolean o Double.
> - b. Permite que la propiedad sea nula inicialmente sin lanzar excepciones.
> - c. Tiene un mejor rendimiento al no generar objetos adicionales.
> - d. Permite que la variable sea inmutable `val`.

> [!success]- Respuesta
>
> - a. ✅ Se puede utilizar con tipos primitivos como Int, Boolean o Double.
>
> *Por qué:* `lateinit` no se puede usar con tipos primitivos (`Int`, `Boolean`…); `Delegates.notNull()` sí. [[08 - POO III#13.1 Delegates.notNull()|Ver 13.1 · Delegates.notNull()]]

> [!question] P8.26 · Conflicto de métodos al delegar
> ¿Qué ocurre si una clase implementa dos interfaces distintas por delegación `by` y ambas poseen un método idéntico con la misma firma?
> - a. El compilador genera un error y exige que la clase sobrescriba manualmente dicho método para resolver el conflicto.
> - b. Kotlin selecciona automáticamente el método de la primera interfaz declarada.
> - c. La clase no puede delegar más de una interfaz a la vez.
> - d. Se ejecuta primero una interfaz y luego la otra en tiempo de ejecución.

> [!success]- Respuesta
>
> - a. ✅ El compilador genera un error y exige que la clase sobrescriba manualmente dicho método para resolver el conflicto.
>
> *Por qué:* si dos interfaces delegadas tienen el mismo método, el compilador obliga a sobrescribirlo en la clase para resolver el conflicto. [[08 - POO III#8. Delegación de implementación de interfaces|Ver 8 · Delegación de implementación de interfaces]]

> [!question] P8.27 · Extensión sobre un nullable
> ¿Es posible definir una función de extensión sobre un tipo nullable como `String?`?
> - a. No, porque las funciones de extensión requieren que el objeto receptor no sea nulo para poder acceder a `this`.
> - b. Sí, y se puede invocar directamente con el operador punto `.` sin necesidad de llamadas seguras.
> - c. Sí, pero solo se puede invocar utilizando obligatoriamente el operador `!!`.
> - d. No, genera un error de compilación a menos que la función sea inlinada.

> [!success]- Respuesta
>
> - b. ✅ Sí, y se puede invocar directamente con el operador punto `.` sin necesidad de llamadas seguras.
>
> *Por qué:* se puede: `fun String?.isNullOrBlank()`. Se llama con `.` aunque el valor sea `null`, y dentro hay que comprobar si `this` es `null`. [[08 - POO III#5. Extension functions|Ver 5 · Extension functions]]

> [!question] P8.28 · !a → not()
> ¿Qué método traduce el operador unario de negación `!a`?
> - a. a.inverse()
> - b. a.negate()
> - c. a.unaryMinus()
> - d. a.not()

> [!success]- Respuesta
>
> - d. ✅ a.not()
>
> *Por qué:* `!a` se traduce a `a.not()`. `unaryMinus` es el `-a` (c). [[08 - POO III#7. Sobrecarga de operadores|Ver 7 · Sobrecarga de operadores]]

> [!question] P8.29 · Sobrescribir un método delegado
> En la delegación de interfaces mediante `by`, ¿qué sucede si la clase delegante sobrescribe manualmente uno de los métodos de la interfaz?
> - a. Ocurre un error de compilación por duplicidad de implementación.
> - b. El objeto delegado queda destruido en memoria.
> - c. Se ejecuta primero la implementación de la clase y luego automáticamente la del objeto delegado.
> - d. El compilador ignora la implementación delegada predeterminada para ese método y utiliza la redefinida en la clase.

> [!success]- Respuesta
>
> - d. ✅ El compilador ignora la implementación delegada predeterminada para ese método y utiliza la redefinida en la clase.
>
> *Por qué:* si la clase sobrescribe un método, se usa el suyo, y los demás siguen delegados. No da error (a). [[08 - POO III#8. Delegación de implementación de interfaces|Ver 8 · Delegación de implementación de interfaces]]

> [!question] P8.30 · Extensiones con resolución estática
> Si una clase `D` hereda de `C`, y ambas tienen definidas funciones de extensión `fun C.foo()` y `fun D.foo()`, ¿qué sucede al ejecutar `printFoo(c: C)` llamando a `c.foo()` pasando una instancia de `D`?
> - a. Se ejecuta `C.foo()` porque las funciones de extensión se resuelven estáticamente según el tipo declarado de la variable.
> - b. Produce un error de compilación por ambigüedad de método.
> - c. Se produce una excepción `ClassCastException` en tiempo de ejecución.
> - d. Se ejecuta `D.foo()` porque el tipo del objeto real en tiempo de ejecución es `D`.

> [!success]- Respuesta
>
> - a. ✅ Se ejecuta `C.foo()` porque las funciones de extensión se resuelven estáticamente según el tipo declarado de la variable.
>
> *Por qué:* las extensiones se eligen por el tipo **declarado** (`C`), no por el objeto real, así que se ejecuta `C.foo()`. No son polimórficas como los métodos (d). [[08 - POO III#5. Extension functions|Ver 5 · Extension functions]]

> [!question] P8.31 · getValue para un val
> Cuando se realiza la delegación de propiedades ('property delegation') para una propiedad inmutable `val p: String by Delegate()`, ¿qué método de operador debe implementar el objeto `Delegate`?
> - a. operator fun get(thisRef: Any?, property: KProperty\<*>): String
> - b. operator fun getValue(thisRef: Any?, property: KProperty\<*>): String
> - c. fun readValue(): String
> - d. operator fun setValue(thisRef: Any?, property: KProperty\<*>, value: String)

> [!success]- Respuesta
>
> - b. ✅ operator fun getValue(thisRef: Any?, property: KProperty\<*>): String
>
> *Por qué:* el delegado de un `val` necesita `operator fun getValue(thisRef: Any?, property: KProperty<*>): T`. [[08 - POO III#9. Property delegation|Ver 9 · Property delegation]]

> [!question] P8.32 · Extensión sin inicializador
> ¿Por qué las propiedades de extensión (extension properties) NO pueden contener inicializadores?
> - a. Porque no se insertan campos reales (backing fields) en la clase extendida.
> - b. Porque la JVM prohíbe las propiedades que no sean estáticas.
> - c. Porque las propiedades de extensión son siempre privadas.
> - d. Porque solo se permite definir getters pero no setters en las extensiones.

> [!success]- Respuesta
>
> - a. ✅ Porque no se insertan campos reales (backing fields) en la clase extendida.
>
> *Por qué:* una extensión no añade campos a la clase, así que no hay dónde guardar un valor inicial. Solo puede tener *getter* (y *setter*) calculados. [[08 - POO III#6. Extension properties|Ver 6 · Extension properties]]

> [!question] P8.33 · ReadWriteProperty
> ¿Qué interfaz de la librería estándar de Kotlin se puede implementar para simplificar la creación de delegados para propiedades `var`?
> - a. ObservableProperty\<T>
> - b. ReadWriteProperty\<R, T>
> - c. PropertyDelegateProvider\<R, T>
> - d. ReadOnlyProperty\<R, T>

> [!success]- Respuesta
>
> - b. ✅ ReadWriteProperty\<R, T>
>
> *Por qué:* `ReadWriteProperty<R, T>` define `getValue` y `setValue`, justo lo que necesita un delegado de `var`. `ReadOnlyProperty` es para `val` (d). [[08 - POO III#9. Property delegation|Ver 9 · Property delegation]]

> [!question] P8.34 · iterator()
> ¿Qué método se debe definir para permitir que un objeto personalizado sea utilizado dentro de un bucle `for (item in myObject)`?
> - a. fun getIterable(): Iterable\<T>
> - b. fun loop(): Sequence\<T>
> - c. operator fun next(): T
> - d. operator fun iterator(): Iterator\<T>

> [!success]- Respuesta
>
> - d. ✅ operator fun iterator(): Iterator\<T>
>
> *Por qué:* para usar un objeto en un `for` hay que definirle `operator fun iterator(): Iterator<T>`. [[08 - POO III#7. Sobrecarga de operadores|Ver 7 · Sobrecarga de operadores]]

> [!question] P8.35 · val sin getValue
> ¿Qué ocurre si una propiedad de solo lectura `val` intenta ser delegada con un objeto que solo define `setValue` pero no `getValue`?
> - a. La variable se convierte automáticamente en mutable `var`.
> - b. El programa compila pero falla al intentar leer la variable.
> - c. Se crea automáticamente un `getValue` con valor predeterminado.
> - d. Se genera un error de compilación por falta del operador `getValue`.

> [!success]- Respuesta
>
> - d. ✅ Se genera un error de compilación por falta del operador `getValue`.
>
> *Por qué:* un `val` delegado necesita `getValue`; si el delegado no lo tiene, es un error de compilación. [[08 - POO III#9. Property delegation|Ver 9 · Property delegation]]

> [!question] P8.36 · + → plus
> ¿A qué función de operador se traduce internamente la expresión `a + b`?
> - a. a.plus(b)
> - b. a.sum(b)
> - c. a.add(b)
> - d. a.append(b)

> [!success]- Respuesta
>
> - a. ✅ a.plus(b)
>
> *Por qué:* `a + b` se traduce a `a.plus(b)`. [[08 - POO III#7. Sobrecarga de operadores|Ver 7 · Sobrecarga de operadores]]

> [!question] P8.37 · field en una extensión
> ¿Qué ocurre si intentas usar la palabra reservada `field` dentro del getter de una propiedad de extensión?
> - a. Se genera un error de compilación porque las propiedades de extensión no tienen backing field.
> - b. Devuelve el valor del objeto receptor `this`.
> - c. Accede al campo privado de la superclase mediante reflexión.
> - d. Compila correctamente y devuelve `null` si el campo no ha sido inicializado.

> [!success]- Respuesta
>
> - a. ✅ Se genera un error de compilación porque las propiedades de extensión no tienen backing field.
>
> *Por qué:* las propiedades de extensión no tienen campo de respaldo, así que usar `field` no compila. [[08 - POO III#6. Extension properties|Ver 6 · Extension properties]]

> [!question] P8.38 · Gana el miembro
> Si declaras una función de extensión con el mismo nombre y firma que un método miembro existente dentro de una clase, ¿cuál de los dos tiene prioridad al ser invocado?
> - a. La función de extensión siempre tiene prioridad.
> - b. Se elige aleatoriamente en tiempo de ejecución.
> - c. Ocurre un error de compilación por duplicidad de símbolo.
> - d. El método miembro de la clase siempre gana y la extensión no se ejecuta.

> [!success]- Respuesta
>
> - d. ✅ El método miembro de la clase siempre gana y la extensión no se ejecuta.
>
> *Por qué:* si hay un miembro con la misma firma, **gana el miembro** y la extensión no se llama nunca. [[08 - POO III#5. Extension functions|Ver 5 · Extension functions]]

> [!question] P8.39 · KProperty
> ¿Cuál es el propósito del parámetro `KProperty<*>` en las funciones de operador `getValue` y `setValue`?
> - a. Controlar el nivel de hilos de ejecución de la variable.
> - b. Hacer una referencia al objeto contenedor que posee la propiedad.
> - c. Proporcionar metadatos sobre la propiedad delegada, como su nombre o anotaciones.
> - d. Almacenar el valor que va a tomar la propiedad.

> [!success]- Respuesta
>
> - c. ✅ Proporcionar metadatos sobre la propiedad delegada, como su nombre o anotaciones.
>
> *Por qué:* da información de la propiedad delegada, como su nombre (`property.name`) o sus anotaciones. El objeto que la contiene es `thisRef` (b). [[08 - POO III#9. Property delegation|Ver 9 · Property delegation]]

> [!question] P8.40 · Extensión en bytecode
> ¿Cómo se traduce una función de extensión a nivel de bytecode de la JVM cuando se compila?
> - a. Se compila como una subclase anónima de la clase extendida.
> - b. Se inyecta dinámicamente en la tabla de métodos de la clase extendida.
> - c. Se transforma en una llamada por reflexión en tiempo de ejecución.
> - d. Se convierte en un método estático donde el primer parámetro es el objeto receptor.

> [!success]- Respuesta
>
> - d. ✅ Se convierte en un método estático donde el primer parámetro es el objeto receptor.
>
> *Por qué:* se compila como un método estático cuyo primer parámetro es el receptor. No toca la clase extendida (b). [[08 - POO III#5. Extension functions|Ver 5 · Extension functions]]

> [!question] P8.41 · LazyThreadSafetyMode.NONE
> Al utilizar el modo `LazyThreadSafetyMode.NONE` en una inicialización perezosa 'by lazy', ¿qué comportamiento se asume?
> - a. Impide que la variable vuelva a ser accedida en el futuro.
> - b. Genera un error de compilación si la variable es pública.
> - c. Se garantiza un bloqueo con cerrojos de sincronización para múltiples hilos.
> - d. No se utiliza ningún mecanismo de seguridad para subprocesos (hilos), optimizando el rendimiento en entornos mono-hilo.

> [!success]- Respuesta
>
> - d. ✅ No se utiliza ningún mecanismo de seguridad para subprocesos (hilos), optimizando el rendimiento en entornos mono-hilo.
>
> *Por qué:* `NONE` no sincroniza nada: es más rápido, pero solo es seguro si se usa desde un único hilo. [[08 - POO III#11. Inicialización perezosa con lazy|Ver 11 · Inicialización perezosa con lazy]]

> [!question] P8.42 · notNull sin inicializar
> Si se intenta leer una propiedad delegada con `Delegates.notNull()` antes de haber sido inicializada, ¿qué excepción se desencadena?
> - a. IllegalStateException
> - b. NullPointerException
> - c. UninitializedPropertyAccessException
> - d. IllegalArgumentException

> [!success]- Respuesta
>
> - a. ✅ IllegalStateException
>
> *Por qué:* leerla antes de darle valor lanza `IllegalStateException`. `UninitializedPropertyAccessException` es la de `lateinit` (c). [[08 - POO III#13.1 Delegates.notNull()|Ver 13.1 · Delegates.notNull()]]

> [!question] P8.43 · \=\= frente a \=\=\=
> ¿Cuál es la diferencia entre el operador `==` y el operador `===` en Kotlin?
> - a. `===` solo se puede usar con tipos primitivos.
> - b. `==` evalúa igualdad estructurada (equals) y `===` evalúa igualdad referencial (misma dirección de memoria).
> - c. `==` compara el tipo de dato y `===` compara el valor contenido.
> - d. No hay diferencia; ambos realizan exactamente la misma operación.

> [!success]- Respuesta
>
> - b. ✅ `==` evalúa igualdad estructurada (equals) y `===` evalúa igualdad referencial (misma dirección de memoria).
>
> *Por qué:* `==` compara contenido (`equals`) y `===` compara si son la misma referencia. [[08 - POO III#7. Sobrecarga de operadores|Ver 7 · Sobrecarga de operadores]]

> [!question] P8.44 · Propiedad de extensión
> Si se define una función de extensión sobre la interfaz `List<T>` llamada `lastPosition`, ¿por qué esta debe definirse como propiedad de extensión si se invoca como `list.lastPosition` sin paréntesis?
> - a. Porque se declaró como una 'extension property' con la sintaxis `val <T> List<T>.lastPosition: Int get() = size - 1`.
> - b. Porque sustituye al campo interno `size` de la lista.
> - c. Porque es una función infija declarada con `infix`.
> - d. Porque las funciones sin parámetros se convierten automáticamente en propiedades en Kotlin.

> [!success]- Respuesta
>
> - a. ✅ Porque se declaró como una 'extension property' con la sintaxis `val <T> List<T>.lastPosition: Int get() = size - 1`.
>
> *Por qué:* se puede usar sin paréntesis porque es una propiedad de extensión: `val <T> List<T>.lastPosition: Int get() = size - 1`. [[08 - POO III#6. Extension properties|Ver 6 · Extension properties]]

> [!question] P8.45 · vetoable con false
> Si la lambda de `Delegates.vetoable()` devuelve `false` ante una asignación, ¿qué sucede con la propiedad?
> - a. Conserva su valor previo sin modificar y no lanza ninguna excepción.
> - b. Lanza una excepción de tipo IllegalArgumentException.
> - c. Se asigna el valor `null`.
> - d. Reinicia el valor al estado por defecto del tipo de dato.

> [!success]- Respuesta
>
> - a. ✅ Conserva su valor previo sin modificar y no lanza ninguna excepción.
>
> *Por qué:* si la lambda devuelve `false`, la propiedad se queda con el valor que tenía, sin excepción. [[08 - POO III#13.3 Delegates.vetoable()|Ver 13.3 · Delegates.vetoable()]]

> [!question] P8.46 · setValue para un var
> Para poder delegar una propiedad mutable `var`, ¿qué método de operador adicional debe tener el delegado junto a `getValue`?
> - a. operator fun set(value: T)
> - b. operator fun putValue(thisRef: R, property: KProperty\<*>, value: T)
> - c. operator fun setValue(thisRef: R, property: KProperty\<*>, value: T)
> - d. operator fun update(newValue: T)

> [!success]- Respuesta
>
> - c. ✅ operator fun setValue(thisRef: R, property: KProperty\<*>, value: T)
>
> *Por qué:* un `var` delegado necesita además `operator fun setValue(thisRef, property, value)`. [[08 - POO III#9. Property delegation|Ver 9 · Property delegation]]

> [!question] P8.47 · 3 + point
> Si se intenta realizar la operación `3 + point` donde `point` es de una clase personalizada `Point`, ¿por qué falla la compilación si solo se ha definido `operator fun Point.plus(n: Int)`?
> - a. Porque los operadores sobrecargados solo aceptan parámetros del mismo tipo que la clase.
> - b. Porque los enteros no son objetos en Kotlin.
> - c. Porque `Point` debe implementar la interfaz Comparable.
> - d. Porque la llamada al operador siempre se ejecuta sobre el operando de la izquierda, y `Int` no tiene sobrecargado el método `plus(Point)`.

> [!success]- Respuesta
>
> - d. ✅ Porque la llamada al operador siempre se ejecuta sobre el operando de la izquierda, y `Int` no tiene sobrecargado el método `plus(Point)`.
>
> *Por qué:* el operador se llama sobre el operando de la izquierda: `3.plus(point)`, y `Int` no tiene ningún `plus(Point)`. Habría que definir `operator fun Int.plus(p: Point)`. [[08 - POO III#7. Sobrecarga de operadores|Ver 7 · Sobrecarga de operadores]]

> [!question] P8.48 · a[i] = b → set
> ¿A qué llamadas a métodos se traduce la expresión `a[i] = b` según la convención de operadores en Kotlin?
> - a. a.put(i, b)
> - b. a.assign(i, b)
> - c. a.set(i, b)
> - d. a.insert(i, b)

> [!success]- Respuesta
>
> - c. ✅ a.set(i, b)
>
> *Por qué:* `a[i] = b` se traduce a `a.set(i, b)`, y `a[i]` a `a.get(i)`. [[08 - POO III#7. Sobrecarga de operadores|Ver 7 · Sobrecarga de operadores]]

> [!question] P8.49 · this en una extensión
> ¿Qué representa la palabra reservada `this` dentro del cuerpo de una función de extensión (extension function)?
> - a. El objeto receptor de la extensión (extension receiver) sobre el que se invoca la función.
> - b. Una referencia estática a la clase extendida.
> - c. El objeto dispatch receiver que contiene la definición de la extensión.
> - d. El objeto companion object de la clase extendida.

> [!success]- Respuesta
>
> - a. ✅ El objeto receptor de la extensión (extension receiver) sobre el que se invoca la función.
>
> *Por qué:* `this` es el **receptor de la extensión**: el objeto sobre el que se llama la función. [[08 - POO III#5. Extension functions|Ver 5 · Extension functions]]

> [!question] P8.50 · Delegada sin inicializador
> Por qué no es posible definir un inicializador con asignación de valor inicial en una propiedad que utiliza delegación `by`?
> - a. Porque las propiedades delegadas deben ser nulas por defecto.
> - b. Porque la JVM no admite getters y setters en propiedades delegadas.
> - c. Porque el valor inicial debe pasarse obligatoriamente como argumento al objeto delegado durante su construcción si este lo requiere.
> - d. Porque las propiedades delegadas son convertidas a constantes de compilación.

> [!success]- Respuesta
>
> - c. ✅ Porque el valor inicial debe pasarse obligatoriamente como argumento al objeto delegado durante su construcción si este lo requiere.
>
> *Por qué:* el valor lo gestiona el delegado, así que si necesita uno inicial se le pasa al crearlo: `by Delegates.observable("inicial") {...}`. [[08 - POO III#9. Property delegation|Ver 9 · Property delegation]]

### Tema 9 · Genéricos

Apuntes del tema: [[09 - Genéricos]]

> [!question] P9.1 · inline + reified
> ¿Cuál es la forma en que Kotlin logra superar las limitaciones del borrado de tipos (Type Erasure) para operaciones como comprobaciones de tipo `is T`?
> - a. Utilizando la anotación `@UnsafeVariance` en todos los parámetros de la función.
> - b. Declarando la clase con la palabra reservada `out` en la firma de sus métodos.
> - c. Mediante el uso de funciones `inline` combinadas con argumentos de tipo reificados (`reified`).
> - d. Haciendo que todos los parámetros genéricos extiendan explícitamente de `Comparable<T>`.

> [!success]- Respuesta
>
> - c. ✅ Mediante el uso de funciones `inline` combinadas con argumentos de tipo reificados (`reified`).
>
> *Por qué:* en una función `inline` con `<reified T>`, el compilador copia el cuerpo en cada llamada con el tipo real, así que `is T` funciona. `out` (b) es varianza y no tiene que ver con esto. [[09 - Genéricos#6. Type erasure (borrado de tipo)|Ver 6 · Type erasure (borrado de tipo)]]

> [!question] P9.2 · Restricción con :
> ¿Cuál es la sintaxis adecuada para restringir un parámetro de tipo para que solo acepte tipos que implementen o hereden de ?
> - a. fun \<T extends Comparable\<T>> maxOf(a: T, b: T): T
> - b. fun \<T super Comparable\<T>> maxOf(a: T, b: T): T
> - c. fun \<T : Comparable\<T>> maxOf(a: T, b: T): T
> - d. fun \<T implemens Comparable\<T>> maxOf(a: T, b: T): T

> [!success]- Respuesta
>
> - c. ✅ fun \<T : Comparable\<T>> maxOf(a: T, b: T): T
>
> *Por qué:* el límite superior se escribe con dos puntos: `fun <T : Comparable<T>> maxOf(a: T, b: T)`. `extends` es de Java (a). [[09 - Genéricos#7. Restricciones en los parámetros de tipo|Ver 7 · Restricciones en los parámetros de tipo]]

> [!question] P9.3 · is T sin reified
> En Kotlin, ¿qué ocurre si intentas verificar el tipo de un parámetro genérico en tiempo de ejecución mediante `a is T` dentro de un método genérico estándar?
> - a. Realiza un smart cast automático de la variable `a` hacia la clase concreta en runtime.
> - b. Produce un error de compilación debido al proceso de borrado de tipos (type erasure).
> - c. Lanza una excepción de ClassCastException durante la ejecución.
> - d. Devuelve siempre true porque es evaluado automáticamente como el tipo Any?.

> [!success]- Respuesta
>
> - b. ✅ Produce un error de compilación debido al proceso de borrado de tipos (type erasure).
>
> *Por qué:* por el borrado de tipos, `T` no existe en ejecución, así que `a is T` es un **error de compilación** (*cannot check for instance of erased type*). [[09 - Genéricos#6. Type erasure (borrado de tipo)|Ver 6 · Type erasure (borrado de tipo)]]

> [!question] P9.4 · Posición in
> Si una interfaz genérica `MyConsumer<T>` declara el método `fun consume(value: T)`, ¿en qué posición se encuentra ?
> - a. En posición restringida de límite superior.
> - b. En posición de entrada (in position).
> - c. En posición de varianza no segura por definición.
> - d. En posición de salida (out position).

> [!success]- Respuesta
>
> - b. ✅ En posición de entrada (in position).
>
> *Por qué:* un `T` que entra como parámetro de un método está en **posición de entrada** (`in`). [[09 - Genéricos#9. Varianza (invarianza, covarianza y contravarianza)|Ver 9 · Varianza (invarianza, covarianza y contravarianza)]]

> [!question] P9.5 · Qué permite el límite
> En una función con parámetro de tipo restringido como `fun <T : Animal> feedAnimal(animal: T)`, ¿qué garantía ofrece el compilador dentro del cuerpo de la función?
> - a. Que la función aceptará únicamente instancias exactas de la clase `Animal` y rechazará sus subclases.
> - b. Que no habrá borrado de tipos (type erasure) durante la fase de compilación.
> - c. Que el objeto `animal` se convertirá automáticamente al tipo `Nothing` en tiempo de ejecución.
> - d. Que se pueden invocar con seguridad todos los métodos y propiedades pertenecientes a la clase `Animal` sobre el objeto `animal`.

> [!success]- Respuesta
>
> - d. ✅ Que se pueden invocar con seguridad todos los métodos y propiedades pertenecientes a la clase `Animal` sobre el objeto `animal`.
>
> *Por qué:* con `T : Animal` el compilador sabe que el objeto es al menos un `Animal`, así que se pueden usar sus métodos. Las subclases también valen (a). [[09 - Genéricos#7. Restricciones en los parámetros de tipo|Ver 7 · Restricciones en los parámetros de tipo]]

> [!question] P9.6 · out = productor = covarianza
> ¿Qué representa la regla nemotécnica de varianza "out = Salida = Productor = Covarianza"?
> - a. Que los métodos de entrada de la clase convierten automáticamente los datos al tipo `Any`.
> - b. Que las funciones deben devolver obligatoriamente objetos de tipo `Nothing`.
> - c. Que los parámetros genéricos covariantes solo se devuelven como resultado y mantienen la misma dirección de subtipado.
> - d. Que la varianza se invierte para aceptar cualquier subtipo proveniente del cliente.

> [!success]- Respuesta
>
> - c. ✅ Que los parámetros genéricos covariantes solo se devuelven como resultado y mantienen la misma dirección de subtipado.
>
> *Por qué:* `out` solo **produce** valores de `T` (los devuelve) y conserva el sentido del subtipado: si `Dog` es subtipo de `Animal`, `Box<Dog>` es subtipo de `Box<Animal>`. [[09 - Genéricos#9. Varianza (invarianza, covarianza y contravarianza)|Ver 9 · Varianza (invarianza, covarianza y contravarianza)]]

> [!question] P9.7 · Invarianza
> ¿Cuál de los siguientes enunciados describe correctamente el comportamiento de una clase genérica frente a la herencia cuando es invariante?
> - a. Aunque `Dog` sea subtipo de `Animal`, una clase invariante `Box<Dog>` NO es subtipo ni supertipo de `Box<Animal>`.
> - b. Si `Dog` es subtipo de `Animal`, entonces `Box<Dog>` se convierte automáticamente en supertipo de `Box<Animal>`.
> - c. Las clases invariantes no aceptan subclases como argumentos de sus parámetros genéricos.
> - d. Cualquier clase invariante permite asignar `Box<Animal>` a `Box<Dog>` si se realiza un cast seguro.

> [!success]- Respuesta
>
> - a. ✅ Aunque `Dog` sea subtipo de `Animal`, una clase invariante `Box<Dog>` NO es subtipo ni supertipo de `Box<Animal>`.
>
> *Por qué:* con `Box<T>` invariante, `Box<Dog>` y `Box<Animal>` no tienen relación de subtipado, aunque `Dog` sea subtipo de `Animal`. [[09 - Genéricos#9. Varianza (invarianza, covarianza y contravarianza)|Ver 9 · Varianza (invarianza, covarianza y contravarianza)]]

> [!question] P9.8 · Contravarianza
> ¿Cuál es la definición formal de Contravarianza en el sistema de tipos de Kotlin?
> - a. Indica que un tipo `I<A>` no puede ser asignado a `I<B>` ni viceversa bajo ningún concepto.
> - b. Garantiza que la clase genérica solo actúe como una fuente de datos de solo lectura.
> - c. Si A es subtipo de B, entonces un tipo `I<B>` es un subtipo del tipo `I<A>`.
> - d. Si A es subtipo de B, entonces un tipo `I<A>` es un subtipo del tipo `I<B>`.

> [!success]- Respuesta
>
> - c. ✅ Si A es subtipo de B, entonces un tipo `I<B>` es un subtipo del tipo `I<A>`.
>
> *Por qué:* si `A` es subtipo de `B`, entonces `I<B>` es subtipo de `I<A>`: el sentido se invierte. La opción (d) describe la covarianza. [[09 - Genéricos#9. Varianza (invarianza, covarianza y contravarianza)|Ver 9 · Varianza (invarianza, covarianza y contravarianza)]]

> [!question] P9.9 · out
> ¿Qué palabra reservada se utiliza en Kotlin para indicar que un parámetro de tipo genérico es covariante?
> - a. covar
> - b. out
> - c. in
> - d. producer

> [!success]- Respuesta
>
> - b. ✅ out
>
> *Por qué:* la covarianza se marca con `out`, y la contravarianza con `in` (c). [[09 - Genéricos#9. Varianza (invarianza, covarianza y contravarianza)|Ver 9 · Varianza (invarianza, covarianza y contravarianza)]]

> [!question] P9.10 · fun \<T>
> ¿Cuál es la sintaxis correcta para declarar una función genérica parametrizada con un tipo en Kotlin?
> - a. generic\<T> fun myFunction(input: T)
> - b. fun myFunction(input: T\<T>)
> - c. fun myFunction\<T>(input: T)
> - d. fun \<T> myFunction(input: T)

> [!success]- Respuesta
>
> - d. ✅ fun \<T> myFunction(input: T)
>
> *Por qué:* el parámetro de tipo va **antes** del nombre: `fun <T> myFunction(input: T)`. [[09 - Genéricos#2. Funciones parametrizadas|Ver 2 · Funciones parametrizadas]]

> [!question] P9.11 · No nullable ⊂ nullable
> ¿Cuál es la relación de subtipado entre un tipo no nullable y su correspondiente versión nullable en Kotlin?
> - a. No existe relación de subtipado entre ambos salvo si se utiliza la anotación `@UnsafeVariance`.
> - b. El tipo nullable es un subtipo del tipo no nullable .
> - c. Son tipos completamente equivalentes e intercambiables sin restricciones del compilador.
> - d. El tipo no nullable es un subtipo del tipo nullable .

> [!success]- Respuesta
>
> - d. ✅ El tipo no nullable es un subtipo del tipo nullable .
>
> *Por qué:* `T` es subtipo de `T?`: todo valor no nulo cabe en el tipo nullable. [[09 - Genéricos#4. Genéricos y tipos nullables|Ver 4 · Genéricos y tipos nullables]]

> [!question] P9.12 · in
> ¿Qué palabra clave se emplea en Kotlin para especificar contravarianza en un parámetro de tipo genérico?
> - a. contra
> - b. consumer
> - c. in
> - d. out

> [!success]- Respuesta
>
> - c. ✅ in
>
> *Por qué:* la contravarianza se declara con `in`. [[09 - Genéricos#9. Varianza (invarianza, covarianza y contravarianza)|Ver 9 · Varianza (invarianza, covarianza y contravarianza)]]

> [!question] P9.13 · Límite por defecto: Any?
> ¿Cuál es el límite superior (upper bound) por defecto para un parámetro de tipo cuando no se especifica ninguna restricción con la sintaxis `<T>`?
> - a. Any?
> - b. Nothing
> - c. Object
> - d. Any

> [!success]- Respuesta
>
> - a. ✅ Any?
>
> *Por qué:* sin restricción, `T` puede ser cualquier tipo, también uno nullable: el límite implícito es `Any?`. [[09 - Genéricos#7. Restricciones en los parámetros de tipo|Ver 7 · Restricciones en los parámetros de tipo]]

> [!question] P9.14 · Polimorfismo paramétrico
> Si se define la función `fun <T> printList(list: List<T>)`, ¿cómo se le llama a la capacidad de escribir esta función genérica que opera sobre diferentes tipos de datos?
> - a. Polimorfismo paramétrico.
> - b. Herencia múltiple de clases.
> - c. Casting dinámico reflexivo.
> - d. Polimorfismo ad-hoc por sobrecarga.

> [!success]- Respuesta
>
> - a. ✅ Polimorfismo paramétrico.
>
> *Por qué:* una función que trabaja con cualquier tipo a través de un parámetro de tipo es polimorfismo paramétrico. La sobrecarga sería polimorfismo *ad hoc* (d). [[09 - Genéricos#1. Introducción a los genéricos|Ver 1 · Introducción a los genéricos]]

> [!question] P9.15 · Covarianza
> ¿Cuál es la definición formal de Covarianza en el sistema de genéricos de Kotlin?
> - a. Aunque A sea subtipo de B, no existe ninguna relación de subtipado entre `I<A>` e `I<B>`.
> - b. Si A es subtipo de B, entonces un tipo `I<B>` es un subtipo del tipo `I<A>`.
> - c. Si A es subtipo de B, entonces un tipo `I<A>` es un subtipo del tipo `I<B>`.
> - d. Permite utilizar el tipo genérico tanto en posiciones de entrada (consumidor) como de salida (productor).

> [!success]- Respuesta
>
> - c. ✅ Si A es subtipo de B, entonces un tipo `I<A>` es un subtipo del tipo `I<B>`.
>
> *Por qué:* si `A` es subtipo de `B`, `I<A>` es subtipo de `I<B>`: se mantiene el sentido. [[09 - Genéricos#9. Varianza (invarianza, covarianza y contravarianza)|Ver 9 · Varianza (invarianza, covarianza y contravarianza)]]

> [!question] P9.16 · out con un var público
> ¿Por qué no se puede aplicar covarianza (`out`) sobre una propiedad declarada como `var` con visibilidad pública?
> - a. Porque la JVM prohíbe la mutabilidad de campos cuando se utiliza type erasure.
> - b. Porque el compilador convierte automáticamente las propiedades `var` en tipos `Nothing`.
> - c. Porque las propiedades `var` no admiten genéricos en Kotlin.
> - d. Porque una propiedad `var` pública expone un setter implícito que coloca al parámetro genérico en posición de entrada (`in`).

> [!success]- Respuesta
>
> - d. ✅ Porque una propiedad `var` pública expone un setter implícito que coloca al parámetro genérico en posición de entrada (`in`).
>
> *Por qué:* un `var` público tiene un *setter* que recibe `T`, y eso es una posición de entrada, incompatible con `out`. [[09 - Genéricos#9. Varianza (invarianza, covarianza y contravarianza)|Ver 9 · Varianza (invarianza, covarianza y contravarianza)]]

> [!question] P9.17 · Inferencia del tipo
> ¿Es posible llamar a una función genérica como `myFunction<Int>(23)` sin especificar explícitamente el argumento `<Int>`?
> - a. No, salvo que la función devuelva obligatoriamente el tipo `Unit`.
> - b. Sí, pero solo si la función ha sido anotada previamente con `@UnsafeVariance`.
> - c. No, en Kotlin es estrictamente obligatorio declarar siempre el argumento de tipo en cada llamada.
> - d. Sí, si el compilador puede inferir el argumento de tipo a partir de los datos pasados en los parámetros de la llamada.

> [!success]- Respuesta
>
> - d. ✅ Sí, si el compilador puede inferir el argumento de tipo a partir de los datos pasados en los parámetros de la llamada.
>
> *Por qué:* si el compilador puede deducir `T` de los argumentos (`myFunction(23)` → `Int`), no hace falta escribir `<Int>`. [[09 - Genéricos#2. Funciones parametrizadas|Ver 2 · Funciones parametrizadas]]

> [!question] P9.18 · get(): T es salida
> Si una clase genérica `Box<T>` define un método `get(): T`, ¿cómo se interpreta en este método dentro de la jerarquía de varianza?
> - a. Es un uso invariante forzado que impide la compilación.
> - b. Actúa en posición de salida (out position).
> - c. Actúa en posición de entrada (in position).
> - d. Se interpreta automáticamente como una proyección estrella (star projection).

> [!success]- Respuesta
>
> - b. ✅ Actúa en posición de salida (out position).
>
> *Por qué:* devolver `T` es una posición de **salida** (`out`). [[09 - Genéricos#9. Varianza (invarianza, covarianza y contravarianza)|Ver 9 · Varianza (invarianza, covarianza y contravarianza)]]

> [!question] P9.19 · Dónde va la varianza
> ¿En qué lugares de Kotlin se pueden especificar las palabras reservadas `out` e `in` para aplicar varianza?
> - a. Únicamente en las propiedades mutables (`var`) dentro de constructores secundarios.
> - b. En clases parametrizadas, interfaces parametrizadas y funciones top-level parametrizadas.
> - c. Solo dentro de las clases de tipo `inline value class`.
> - d. Exclusivamente dentro del cuerpo de la función `main` al instanciar colecciones.

> [!success]- Respuesta
>
> - b. ✅ En clases parametrizadas, interfaces parametrizadas y funciones top-level parametrizadas.
>
> *Por qué:* `in` y `out` se ponen al declarar clases e interfaces parametrizadas (varianza de declaración) y también al usar un tipo (`List<out T>`, varianza de uso). [[09 - Genéricos#9. Varianza (invarianza, covarianza y contravarianza)|Ver 9 · Varianza (invarianza, covarianza y contravarianza)]]

> [!question] P9.20 · Invarianza: entrada y salida
> Con respecto a la invarianza, ¿cuál es su regla nemotécnica asociada según el texto?
> - a. Invarianza = Desconocido = Proyección estrella.
> - b. Invarianza = Invertido = Entrada exclusiva = Únicamente Consumidor.
> - c. Invarianza = Variable = Salida exclusiva = Únicamente Productor.
> - d. Invarianza = Inflexible o Inmóvil = Entrada y Salida = Productor y Consumidor.

> [!success]- Respuesta
>
> - d. ✅ Invarianza = Inflexible o Inmóvil = Entrada y Salida = Productor y Consumidor.
>
> *Por qué:* un tipo invariante es a la vez productor y consumidor (`T` entra y sale), por eso no se puede hacer variante. [[09 - Genéricos#9. Varianza (invarianza, covarianza y contravarianza)|Ver 9 · Varianza (invarianza, covarianza y contravarianza)]]

> [!question] P9.21 · where con dos límites
> Si una clase `Crocodile` implementa únicamente la interfaz `Animal` y la función `petAndFeed` está declarada como `fun <T> petAndFeed(animal: T) where T : Animal, T : GoodTempered`, ¿qué sucede al ejecutar `petAndFeed(Crocodile())`?
> - a. Ocurre un error de compilación porque `Crocodile` no satisface la segunda restricción (`GoodTempered`).
> - b. El compilador aplica un smart cast implícito de `Crocodile` hacia la interfaz `GoodTempered`.
> - c. Se produce una excepción `ClassCastException` en tiempo de ejecución.
> - d. El programa compila y ejecuta ignorando la restricción `GoodTempered` en runtime.

> [!success]- Respuesta
>
> - a. ✅ Ocurre un error de compilación porque `Crocodile` no satisface la segunda restricción (`GoodTempered`).
>
> *Por qué:* con `where`, `T` tiene que cumplir **todas** las restricciones. `Crocodile` no implementa `GoodTempered`, así que no compila. [[09 - Genéricos#7. Restricciones en los parámetros de tipo|Ver 7 · Restricciones en los parámetros de tipo]]

> [!question] P9.22 · out solo en salidas
> ¿Cuál es la regla fundamental sobre el uso de un parámetro de tipo declarado con la palabra clave `out`?
> - a. Solo puede aparecer en posiciones de salida, como el tipo de retorno de métodos públicos.
> - b. Solo puede aparecer en posiciones de entrada, como parámetros de métodos públicos.
> - c. Debe usarse tanto en los métodos de entrada como en las propiedades mutables de la clase.
> - d. Inhabilita la posibilidad de usar la clase o interfaz dentro de estructuras genéricas.

> [!success]- Respuesta
>
> - a. ✅ Solo puede aparecer en posiciones de salida, como el tipo de retorno de métodos públicos.
>
> *Por qué:* un `T` marcado `out` solo puede aparecer como valor de retorno en los miembros públicos (o en propiedades `val`). [[09 - Genéricos#9. Varianza (invarianza, covarianza y contravarianza)|Ver 9 · Varianza (invarianza, covarianza y contravarianza)]]

> [!question] P9.23 · Iterator\<out T>
> ¿Por qué un objeto de tipo `Iterator<Int>` puede ser asignado a una variable de tipo `Iterator<Any>` en Kotlin?
> - a. Porque `Int` implementa directamente la interfaz `Iterator<Any>`.
> - b. Porque en la biblioteca estándar la interfaz `Iterator<out T>` está definida de forma covariante.
> - c. Porque en Kotlin todos los iteradores se convierten a arreglos primitivos en tiempo de compilación.
> - d. Porque el compilador realiza una conversión implícita usando el operador de cast inseguro `as`.

> [!success]- Respuesta
>
> - b. ✅ Porque en la biblioteca estándar la interfaz `Iterator<out T>` está definida de forma covariante.
>
> *Por qué:* `Iterator` se declara `Iterator<out T>` (covariante), así que `Iterator<Int>` es subtipo de `Iterator<Any>`. [[09 - Genéricos#9. Varianza (invarianza, covarianza y contravarianza)|Ver 9 · Varianza (invarianza, covarianza y contravarianza)]]

> [!question] P9.24 · in solo en entradas
> Un parámetro de tipo declarado con la palabra clave `in` está restringido a utilizarse en:
> - a. Posiciones de entrada, como argumentos pasados a métodos públicos.
> - b. Cualquier método, siempre y cuando no se apliquen operaciones de cast explícito.
> - c. Posiciones de salida exclusivamente, como el tipo de retorno de funciones.
> - d. Constructores primarios sin importar la visibilidad de las propiedades.

> [!success]- Respuesta
>
> - a. ✅ Posiciones de entrada, como argumentos pasados a métodos públicos.
>
> *Por qué:* un `T` marcado `in` solo puede aparecer como parámetro de los métodos públicos. [[09 - Genéricos#9. Varianza (invarianza, covarianza y contravarianza)|Ver 9 · Varianza (invarianza, covarianza y contravarianza)]]

> [!question] P9.25 · Invariante por defecto
> ¿Qué ocurre si no se especifica ninguna palabra clave (`in` u `out`) al definir un parámetro de tipo en una clase o interfaz en Kotlin?
> - a. El parámetro de tipo admite únicamente tipos no nullables (`Any`).
> - b. El parámetro de tipo se asume covariante (`out`) de forma implícita.
> - c. El parámetro de tipo es invariante por defecto.
> - d. Se genera un error de compilación al ser obligatorio declarar la varianza.

> [!success]- Respuesta
>
> - c. ✅ El parámetro de tipo es invariante por defecto.
>
> *Por qué:* sin `in` ni `out`, el parámetro de tipo es invariante. [[09 - Genéricos#9. Varianza (invarianza, covarianza y contravarianza)|Ver 9 · Varianza (invarianza, covarianza y contravarianza)]]

> [!question] P9.26 · Type erasure
> ¿Qué sucede con la información del parámetro genérico cuando el código Kotlin se compila a bytecode de la JVM?
> - a. Ocurre el proceso de Type Erasure (borrado de tipos), perdiéndose los argumentos de tipo genéricos en tiempo de ejecución.
> - b. Los genéricos se conservan intactos en la JVM mediante metadatos accesibles directamente con la sintaxis `T::class`.
> - c. El compilador genera de manera redundante una clase Java diferente para cada combinación de tipo utilizada.
> - d. Se lanza un error en caso de no utilizar funciones con modificador `reified`.

> [!success]- Respuesta
>
> - a. ✅ Ocurre el proceso de Type Erasure (borrado de tipos), perdiéndose los argumentos de tipo genéricos en tiempo de ejecución.
>
> *Por qué:* en la JVM los argumentos de tipo se borran al compilar: en ejecución, `List<String>` y `List<Int>` son el mismo `List`. [[09 - Genéricos#6. Type erasure (borrado de tipo)|Ver 6 · Type erasure (borrado de tipo)]]

> [!question] P9.27 · Sin raw types
> ¿Qué implica que Kotlin no permita los llamados "raw types" que existen en Java?
> - a. Que los parámetros de tipo en Kotlin se determinan exclusivamente en tiempo de ejecución mediante reflexión.
> - b. Que es obligatorio especificar explícitamente los argumentos de tipo o permitir que el compilador los infiera al instanciar un genérico.
> - c. Que todas las colecciones en Kotlin deben declararse únicamente utilizando el tipo Any.
> - d. Que las clases genéricas en Kotlin no pueden ser compiladas a bytecode compatible con la JVM.

> [!success]- Respuesta
>
> - b. ✅ Que es obligatorio especificar explícitamente los argumentos de tipo o permitir que el compilador los infiera al instanciar un genérico.
>
> *Por qué:* Kotlin no deja usar un genérico «a secas» (`List` sin `<...>`): hay que indicar el tipo o que el compilador lo infiera. [[09 - Genéricos#3. Clases e interfaces parametrizadas|Ver 3 · Clases e interfaces parametrizadas]]

> [!question] P9.28 · No se puede hacer T()
> ¿Cuál es una consecuencia directa del Type Erasure al trabajar con genéricos dentro de una clase parametrizada?
> - a. No se pueden instanciar objetos del tipo parametrizado mediante `T()`.
> - b. Las propiedades de la clase genérica no pueden ser declaradas como inmutables (`val`).
> - c. Es imposible invocar métodos del objeto recibido a través del parámetro de tipo .
> - d. No se pueden utilizar genéricos como tipos de retorno de funciones de la clase.

> [!success]- Respuesta
>
> - a. ✅ No se pueden instanciar objetos del tipo parametrizado mediante `T()`.
>
> *Por qué:* como `T` se borra en ejecución, no se sabe qué clase instanciar: `T()` no es posible. [[09 - Genéricos#6. Type erasure (borrado de tipo)|Ver 6 · Type erasure (borrado de tipo)]]

> [!question] P9.29 · List covariante, MutableList invariante
> En el desarrollo con Kotlin, ¿cuál es la razón técnica por la que `List<T>` (de solo lectura) es covariante (`List<out E>`), mientras que `MutableList<T>` es invariante?
> - a. Porque `MutableList<T>` no puede implementar la interfaz `Collection`.
> - b. Porque `List<T>` se compila directamente a un arreglo primitivo en C++ nativo.
> - c. Porque `List<T>` utiliza reflexión para verificar cada elemento añadido en tiempo de ejecución.
> - d. Porque `List<T>` no ofrece métodos que permitan modificar o insertar elementos, garantizando que el tipo genérico funcione exclusivamente como salida (`out`).

> [!success]- Respuesta
>
> - d. ✅ Porque `List<T>` no ofrece métodos que permitan modificar o insertar elementos, garantizando que el tipo genérico funcione exclusivamente como salida (`out`).
>
> *Por qué:* `List` solo deja leer (sus `E` solo salen), así que puede ser `out`. `MutableList` también recibe elementos (`add(E)`), y por eso tiene que ser invariante. [[09 - Genéricos#9. Varianza (invarianza, covarianza y contravarianza)|Ver 9 · Varianza (invarianza, covarianza y contravarianza)]]

> [!question] P9.30 · add(item: T) con out
> ¿Qué ocurre si dentro de una interfaz parametrizada como `interface Source<out T>` intentas declarar el método `fun add(item: T)`?
> - a. La interfaz se convierte automáticamente en una interfaz contravariante `interface Source<in T>`.
> - b. El método se compila correctamente ignorando la palabra reservada `out`.
> - c. Se produce un error de compilación por violar la posición de varianza al colocar un tipo `out` en una posición de entrada `in`.
> - d. Se ejecuta una conversión implícita mediante la cual es tratado como `Any?` únicamente dentro de `add`.

> [!success]- Respuesta
>
> - c. ✅ Se produce un error de compilación por violar la posición de varianza al colocar un tipo `out` en una posición de entrada `in`.
>
> *Por qué:* un `T` marcado `out` no puede ser parámetro de un método: es un error de compilación por varianza. [[09 - Genéricos#9. Varianza (invarianza, covarianza y contravarianza)|Ver 9 · Varianza (invarianza, covarianza y contravarianza)]]

> [!question] P9.31 · Por qué MutableList es invariante
> Dadas las clases `Cat` y `Animal` (donde `Cat` es subtipo de `Animal`), ¿por qué la interfaz `MutableList<T>` de Kotlin es invariante?
> - a. Porque permite tanto añadir (entrada) como extraer (salida) elementos, por lo que permitir covarianza o contravarianza rompería la seguridad de tipos.
> - b. Porque la JVM no soporta listas mutables con colecciones genéricas.
> - c. Porque las interfaces en Kotlin no pueden declarar parámetros covariantes.
> - d. Porque `MutableList<T>` hereda directamente de `ArrayList` de Java que deshace la varianza.

> [!success]- Respuesta
>
> - a. ✅ Porque permite tanto añadir (entrada) como extraer (salida) elementos, por lo que permitir covarianza o contravarianza rompería la seguridad de tipos.
>
> *Por qué:* si `MutableList<Cat>` fuera un `MutableList<Animal>`, podrías meterle un `Dog`. Como la lista lee y escribe, la única opción segura es la invarianza. [[09 - Genéricos#9. Varianza (invarianza, covarianza y contravarianza)|Ver 9 · Varianza (invarianza, covarianza y contravarianza)]]

> [!question] P9.32 · in = consumidor = contravarianza
> ¿Qué representa la regla nemotécnica "in = Entrada = Consumidor = Contravarianza"?
> - a. Que la clase genérica debe ser inmutable y no permitir cambios en sus propiedades.
> - b. Que los argumentos genéricos en posiciones de retorno son promovidos a `Any?`.
> - c. Que los parámetros genéricos contravariantes ingresan al objeto como argumentos de métodos y la relación de subtipado se invierte.
> - d. Que únicamente se pueden introducir elementos de tipo `String` o `Int` en la colección.

> [!success]- Respuesta
>
> - c. ✅ Que los parámetros genéricos contravariantes ingresan al objeto como argumentos de métodos y la relación de subtipado se invierte.
>
> *Por qué:* un tipo `in` solo **consume** valores de `T` (le entran como argumentos), y la relación de subtipado se invierte. [[09 - Genéricos#9. Varianza (invarianza, covarianza y contravarianza)|Ver 9 · Varianza (invarianza, covarianza y contravarianza)]]

> [!question] P9.33 · Ventaja de los genéricos
> ¿Por qué el polimorfismo paramétrico aporta un beneficio determinante frente al código de las primeras versiones de Java que operaba con `Object`?
> - a. Permite acceder a los métodos estáticos del parámetro genérico en tiempo de ejecución.
> - b. Hace que todas las colecciones mutables sean covariantes de forma implícita.
> - c. Elimina por completo la sobrecarga de memoria asociada al empaquetamiento (boxing) de tipos primitivos.
> - d. Permite escribir código que trabaje con diferentes tipos de datos manteniendo la seguridad de tipos sin necesidad de hacer cast explícito.

> [!success]- Respuesta
>
> - d. ✅ Permite escribir código que trabaje con diferentes tipos de datos manteniendo la seguridad de tipos sin necesidad de hacer cast explícito.
>
> *Por qué:* permiten reutilizar código para varios tipos sin perder la comprobación de tipos y sin hacer casts, al contrario que con `Object`. El *boxing* sigue existiendo (c). [[09 - Genéricos#1. Introducción a los genéricos|Ver 1 · Introducción a los genéricos]]

> [!question] P9.34 · T? en una clase genérica
> ¿Qué ocurre si dentro de una clase genérica `Box<T>` defines una propiedad como `var value: T? = null`?
> - a. Transforma automáticamente la variable en un objeto de tipo `Nothing?`.
> - b. Produce un error de compilación porque no se puede utilizar el operador `?` sobre un parámetro de tipo genérico .
> - c. La propiedad admite almacenar valores nulos sin importar si el argumento asignado a es o no de un tipo nullable.
> - d. Obliga a que la clase `Box` sea declarada con la palabra reservada `out`.

> [!success]- Respuesta
>
> - c. ✅ La propiedad admite almacenar valores nulos sin importar si el argumento asignado a es o no de un tipo nullable.
>
> *Por qué:* `T?` siempre admite `null`, sea cual sea el tipo concreto de `T`. [[09 - Genéricos#4. Genéricos y tipos nullables|Ver 4 · Genéricos y tipos nullables]]

> [!question] P9.35 · Parámetros de hija y padre
> ¿Qué relación existe entre los parámetros de tipo genéricos de una clase hija y los de su clase padre o interfaz?
> - a. La clase hija está obligada a reutilizar exactamente la misma letra identificadora que la clase padre.
> - b. El parámetro de la clase padre sobrescribe automáticamente al de la clase hija convirtiéndolo en covariante.
> - c. Los parámetros de tipo genéricos de la clase padre quedan invalidados y se convierten en `Nothing` en la clase hija.
> - d. Son independientes, por lo que los nombres de los parámetros de tipo en la clase hija y padre no deben confundirse aunque compartan el mismo identificador.

> [!success]- Respuesta
>
> - d. ✅ Son independientes, por lo que los nombres de los parámetros de tipo en la clase hija y padre no deben confundirse aunque compartan el mismo identificador.
>
> *Por qué:* son independientes: la `T` de la hija y la del padre son cosas distintas aunque se llamen igual. Se relacionan solo si tú lo indicas (`class Hija<T> : Padre<T>()`). [[09 - Genéricos#5. Parámetros de tipo y herencia|Ver 5 · Parámetros de tipo y herencia]]

> [!question] P9.36 · T sin restricción
> ¿Qué ocurre si dentro del cuerpo de una función genérica intentas llamar a un método del objeto recibido de tipo , cuando no tiene restricciones explícitas de tipo?
> - a. Solo se pueden invocar los métodos definidos en la clase `Any?` (como `toString()`, `equals()`, `hashCode()`).
> - b. Se fuerza un cast implícito al tipo `Comparable`.
> - c. Se genera un error de compilación inmediato al intentar utilizar la variable .
> - d. Se pueden llamar a cualquier método de cualquier clase existente sin restricción alguna.

> [!success]- Respuesta
>
> - a. ✅ Solo se pueden invocar los métodos definidos en la clase `Any?` (como `toString()`, `equals()`, `hashCode()`).
>
> *Por qué:* sin límite, `T` es como `Any?`: solo se pueden usar `toString()`, `equals()` y `hashCode()` (con cuidado con el `null`). [[09 - Genéricos#7. Restricciones en los parámetros de tipo|Ver 7 · Restricciones en los parámetros de tipo]]

> [!question] P9.37 · class Container\<out T>
> ¿Cuál es la sintaxis para definir un parámetro de tipo covariante directamente en la declaración de una clase parametrizada?
> - a. class Container\<T>(val value: out T)
> - b. class Container\<T : out Any>(val value: T)
> - c. class Container\<out T>(val value: T)
> - d. out class Container\<T>(val value: T)

> [!success]- Respuesta
>
> - c. ✅ class Container\<out T>(val value: T)
>
> *Por qué:* la varianza de declaración va junto al parámetro de tipo: `class Container<out T>(val value: T)`. [[09 - Genéricos#9. Varianza (invarianza, covarianza y contravarianza)|Ver 9 · Varianza (invarianza, covarianza y contravarianza)]]

> [!question] P9.38 · Comparator\<in T>
> ¿Por qué es válida la asignación `val intComparator: Comparator<Int> = anyComparator` (donde `anyComparator` es de tipo `Comparator<Any>`)?
> - a. Porque la relación de subtipado se mantiene en la misma dirección gracias a la covarianza.
> - b. Porque `Comparator` no utiliza genéricos en la máquina virtual de Java.
> - c. Porque los comparadores en Kotlin son siempre proyectados con estrella (`*`).
> - d. Porque `Comparator<in T>` es contravariante, permitiendo sustituir un comparador de un supertipo donde se requiere uno de un subtipo.

> [!success]- Respuesta
>
> - d. ✅ Porque `Comparator<in T>` es contravariante, permitiendo sustituir un comparador de un supertipo donde se requiere uno de un subtipo.
>
> *Por qué:* `Comparator` es contravariante (`in T`): un comparador de `Any` sabe comparar cualquier cosa, así que sirve donde se pide un `Comparator<Int>`. [[09 - Genéricos#9. Varianza (invarianza, covarianza y contravarianza)|Ver 9 · Varianza (invarianza, covarianza y contravarianza)]]

> [!question] P9.39 · T & Any
> En la firma `fun <T> List<T>.filterNonNull(): List<T & Any>`, ¿qué garantiza el uso de `T & Any` en el tipo de retorno?
> - a. Inhabilita el borrado de tipos para la función `filterNonNull`.
> - b. Garantiza que la lista devuelta contendrá exclusivamente elementos de la versión no nullable de , descartando los nulos.
> - c. Indica que la función solo acepta listas contravariantes.
> - d. Convierte la lista resultante en una `MutableList<Any>`.

> [!success]- Respuesta
>
> - b. ✅ Garantiza que la lista devuelta contendrá exclusivamente elementos de la versión no nullable de , descartando los nulos.
>
> *Por qué:* `T & Any` es la versión **no nullable** de `T`: la lista que se devuelve no tendrá ningún `null`. [[09 - Genéricos#4. Genéricos y tipos nullables|Ver 4 · Genéricos y tipos nullables]]

> [!question] P9.40 · @UnsafeVariance
> En la interfaz de la biblioteca estándar `List<out E>`, ¿por qué métodos como `indexOf(element: E)` pueden compilar recibiendo un parámetro de tipo ?
> - a. Porque el método `indexOf` no pertenece a la interfaz `List` sino a una función de extensión privada.
> - b. Porque `List` es una interfaz mutable en Kotlin.
> - c. Porque la posición del argumento está anotada con `@UnsafeVariance`.
> - d. Porque el parámetro en `indexOf` está declarado explícitamente con `in`.

> [!success]- Respuesta
>
> - c. ✅ Porque la posición del argumento está anotada con `@UnsafeVariance`.
>
> *Por qué:* en la biblioteca estándar, el parámetro lleva `@UnsafeVariance`, que permite usar un `E` en posición de entrada sabiendo que no rompe nada. [[09 - Genéricos#9. Varianza (invarianza, covarianza y contravarianza)|Ver 9 · Varianza (invarianza, covarianza y contravarianza)]]

### Tema 10 · Programación funcional en Kotlin

Apuntes del tema: [[10 - Programación funcional]]

> [!question] P10.1 · Tipos función en la JVM
> En Kotlin, ¿a qué tipo de estructura se traducen internamente los tipos función en el bytecode de la JVM?
> - a. A interfaces funcionales parametrizadas que contienen un método invoke().
> - b. A métodos estáticos genéricos declarados en la clase java.lang.Object.
> - c. A llamadas nativas reflejadas mediante Java Reflection API.
> - d. A instancias de clases anónimas que extienden obligatoriamente de Throwable.

> [!success]- Respuesta
>
> - a. ✅ A interfaces funcionales parametrizadas que contienen un método invoke().
>
> *Por qué:* un tipo `(A, B) -> R` se compila a una interfaz funcional (`Function2<A, B, R>`) con un método `invoke()`. [[10 - Programación funcional#1. Tipos función|Ver 1 · Tipos función]]

> [!question] P10.2 · Trailing lambda
> Al pasar una expresión lambda como argumento a una función, ¿en qué caso se pueden omitir los paréntesis de la llamada a la función contenedora?
> - a. Únicamente cuando la lambda no recibe ningún parámetro de entrada.
> - b. Cuando la lambda retorna explícitamente el tipo Unit.
> - c. Cuando la lambda es el último argumento en la lista de parámetros de la función.
> - d. Solo cuando la función contenedora haya sido declarada con el modificador infix.

> [!success]- Respuesta
>
> - c. ✅ Cuando la lambda es el último argumento en la lista de parámetros de la función.
>
> *Por qué:* si la lambda es el **último** argumento, puede ir fuera de los paréntesis; y si es el único, los paréntesis se quitan: `lista.forEach { ... }`. [[10 - Programación funcional#5. Expresiones lambda|Ver 5 · Expresiones lambda]]

> [!question] P10.3 · it
> En una expresión lambda con un único parámetro cuyo tipo es inferido por el compilador, ¿qué identificador implícito se le asigna a dicho parámetro si no se declara explícitamente?
> - a. this
> - b. it
> - c. arg
> - d. self

> [!success]- Respuesta
>
> - b. ✅ it
>
> *Por qué:* una lambda con un solo parámetro puede no declararlo, y entonces se llama `it`. [[10 - Programación funcional#5. Expresiones lambda|Ver 5 · Expresiones lambda]]

> [!question] P10.4 · _ en lambdas
> Si se desea omitir un parámetro no utilizado en la firma de una expresión lambda, ¿qué símbolo debe emplearse como su nombre?
> - a. El operador void
> - b. El modificador null
> - c. El identificador *
> - d. El carácter guion bajo (_)

> [!success]- Respuesta
>
> - d. ✅ El carácter guion bajo (_)
>
> *Por qué:* `_` marca un parámetro que no se usa: `{ _, value -> ... }`. [[10 - Programación funcional#5. Expresiones lambda|Ver 5 · Expresiones lambda]]

> [!question] P10.5 · fun interface
> ¿Qué condición debe cumplir una interfaz declarada en Kotlin para que se aplique automáticamente la conversión SAM al pasar una lambda?
> - a. Debe estar anotada obligatoriamente con @FunctionalInterface.
> - b. Debe implementar la interfaz java.lang.Runnable.
> - c. Debe poseer al menos dos métodos abstractos y un método por defecto.
> - d. Debe estar explícitamente declarada con el modificador `fun interface`.

> [!success]- Respuesta
>
> - d. ✅ Debe estar explícitamente declarada con el modificador `fun interface`.
>
> *Por qué:* en Kotlin, la conversión SAM solo se aplica a interfaces declaradas como `fun interface` (las de Java ya la tienen). `@FunctionalInterface` es de Java (a). [[10 - Programación funcional#7. Interfaz fun interface|Ver 7 · Interfaz fun interface]]

> [!question] P10.6 · fun interface frente a tipo función
> ¿Cuál es una ventaja clave de utilizar una `fun interface` frente a usar un tipo función estándar `(T) -> R`?
> - a. Permite que las lambdas asignadas tengan múltiples valores de retorno nativos.
> - b. Aporta un nombre semántico al tipo y permite aprovechar características de POO como herencia e implementación de interfaces.
> - c. Hace que todas las propiedades dentro de la interfaz sean mutables por defecto.
> - d. Elimina totalmente el proceso de compilación a nivel de bytecode.

> [!success]- Respuesta
>
> - b. ✅ Aporta un nombre semántico al tipo y permite aprovechar características de POO como herencia e implementación de interfaces.
>
> *Por qué:* da un nombre con significado y se integra con la POO: se puede implementar, heredar y tener más miembros no abstractos. [[10 - Programación funcional#7. Interfaz fun interface|Ver 7 · Interfaz fun interface]]

> [!question] P10.7 · Para qué sirve inline
> ¿Cuál es el propósito principal de marcar una función de orden superior con el modificador `inline` en Kotlin?
> - a. Ocultar la implementación interna del bytecode para evitar la descompilación.
> - b. Permitir que la función sea llamada exclusivamente mediante notación infija.
> - c. Evitar la sobrecarga de rendimiento y asignación de memoria asociada a la creación de objetos para las lambdas pasadas como argumento.
> - d. Hacer que la función se ejecute de manera asíncrona en un hilo secundario.

> [!success]- Respuesta
>
> - c. ✅ Evitar la sobrecarga de rendimiento y asignación de memoria asociada a la creación de objetos para las lambdas pasadas como argumento.
>
> *Por qué:* `inline` copia el cuerpo de la función y de sus lambdas en el sitio de la llamada, así que no se crean objetos para las lambdas ni hay llamada extra. [[10 - Programación funcional#11. Inline functions|Ver 11 · Inline functions]]

> [!question] P10.8 · Non-local return
> En una función declarada como `inline`, ¿qué efecto tiene la sentencia `return` utilizada dentro de una lambda pasada como argumento?
> - a. Realiza un `non-local return`, saliendo directamente de la función contenedora donde se llamó a la función inline.
> - b. Reintenta la ejecución del bucle más interno en el que esté contenida la llamada.
> - c. Provoca un fallo de compilación obligando a usar return@label en todos los casos.
> - d. Lanza una excepción NullPointerException en tiempo de ejecución.

> [!success]- Respuesta
>
> - a. ✅ Realiza un `non-local return`, saliendo directamente de la función contenedora donde se llamó a la función inline.
>
> *Por qué:* en una lambda pasada a una función `inline`, `return` sale de la **función que la contiene** (*non-local return*). Para salir solo de la lambda se usa `return@etiqueta`. [[10 - Programación funcional#11. Inline functions|Ver 11 · Inline functions]]

> [!question] P10.9 · noinline
> Si una función es declarada como `inline`, pero se requiere que uno de sus parámetros de tipo función NO sea insertado en línea, ¿qué modificador se le debe aplicar a dicho parámetro?
> - a. abstract
> - b. noinline
> - c. crossinline
> - d. reified

> [!success]- Respuesta
>
> - b. ✅ noinline
>
> *Por qué:* `noinline` hace que ese parámetro no se copie en línea (por ejemplo, para guardarlo en una variable). `crossinline` (c) solo prohíbe el *non-local return*. [[10 - Programación funcional#11. Inline functions|Ver 11 · Inline functions]]

> [!question] P10.10 · Tipo con receptor
> ¿Cuál es la sintaxis utilizada para definir un tipo función con receptor (function type with receiver)?
> - a. TipoReceptor.(listaParametros) -> TipoRetorno
> - b. receiver\<TipoReceptor> -> (listaParametros) : TipoRetorno
> - c. [TipoReceptor] :: (listaParametros) -> TipoRetorno
> - d. (TipoReceptor) => (listaParametros) -> TipoRetorno

> [!success]- Respuesta
>
> - a. ✅ TipoReceptor.(listaParametros) -> TipoRetorno
>
> *Por qué:* la sintaxis es `Receptor.(Parámetros) -> Retorno`, por ejemplo `StringBuilder.() -> Unit`. [[10 - Programación funcional#12. Literales de función con receptor (lambda with receiver)|Ver 12 · Literales de función con receptor (lambda with receiver)]]

> [!question] P10.11 · this en una lambda con receptor
> Dentro del cuerpo de una 'lambda with receiver' (`StringBuilder.() -> Unit`), ¿a qué hace referencia la palabra clave `this`?
> - a. Al primer argumento posicional de la lambda.
> - b. A la clase envolvente desde la que se definió la llamada a la función.
> - c. Al objeto de tipo StringBuilder que actúa como receptor sobre el cual se invoca la lambda.
> - d. A la propia referencia del objeto función de la lambda.

> [!success]- Respuesta
>
> - c. ✅ Al objeto de tipo StringBuilder que actúa como receptor sobre el cual se invoca la lambda.
>
> *Por qué:* `this` es el objeto receptor (aquí, el `StringBuilder`), y sus métodos se llaman directamente. [[10 - Programación funcional#12. Literales de función con receptor (lambda with receiver)|Ver 12 · Literales de función con receptor (lambda with receiver)]]

> [!question] P10.12 · with frente a run
> ¿En qué se diferencia el comportamiento de `with(obj) { ... }` frente a `T.run { ... }` en la librería estándar de Kotlin?
> - a. `with` devuelve el propio objeto receptor, mientras que `run` devuelve el resultado de la lambda.
> - b. `with` es una función ordinaria que recibe el objeto como argumento, mientras que `run` es una función de extensión llamada sobre el propio objeto receptor.
> - c. `run` ejecuta el código en un hilo asíncrono y `with` en el hilo principal.
> - d. `with` sólo puede usarse con tipos no nullables, mientras que `run` no funciona con lambdas.

> [!success]- Respuesta
>
> - b. ✅ `with` es una función ordinaria que recibe el objeto como argumento, mientras que `run` es una función de extensión llamada sobre el propio objeto receptor.
>
> *Por qué:* `with(obj) { }` es una función normal que recibe el objeto como argumento; `obj.run { }` es una extensión. Las dos dan el resultado de la lambda (a). [[10 - Programación funcional#13.1 with()|Ver 13.1 · with()]]

> [!question] P10.13 · apply devuelve el objeto
> ¿Cuál es la característica distintiva de la 'scope function' `T.apply` en cuanto al valor que retorna?
> - a. Devuelve el resultado de la última expresión contenida dentro de la lambda (`R`).
> - b. Devuelve una copia inmutable del objeto receptor.
> - c. Devuelve siempre el propio objeto receptor (`T`).
> - d. Devuelve un booleano que indica si el objeto es nulo o no.

> [!success]- Respuesta
>
> - c. ✅ Devuelve siempre el propio objeto receptor (`T`).
>
> *Por qué:* `apply` devuelve siempre el propio receptor, así que sirve para configurar un objeto y quedarte con él. [[10 - Programación funcional#13.3 T.apply()|Ver 13.3 · T.apply()]]

> [!question] P10.14 · let usa it
> ¿Cómo se accede al objeto receptor dentro del bloque lambda pasado a la función `T.let`?
> - a. Como objeto receptor accesible únicamente mediante la palabra reservada `this`.
> - b. Como argumento de la lambda, accesible mediante `it` (o un nombre personalizado).
> - c. Mediante la variable global `self` declarada implícitamente.
> - d. No es posible acceder al objeto receptor dentro del bloque de `let`.

> [!success]- Respuesta
>
> - b. ✅ Como argumento de la lambda, accesible mediante `it` (o un nombre personalizado).
>
> *Por qué:* en `let` el objeto llega como **argumento** de la lambda (`it`, o el nombre que le pongas), no como `this`. [[10 - Programación funcional#13.4 T.let()|Ver 13.4 · T.let()]]

> [!question] P10.15 · also para efectos
> ¿Cuál es el uso típico principal de la función de extensión `T.also`?
> - a. Transformar un objeto de tipo `T` a un tipo totalmente distinto `R` y retornar `R`.
> - b. Verificar de forma perezosa la inicialización de una propiedad lateinit.
> - c. Ejecutar efectos secundarios (como trazabilidad o logging) sobre el objeto sin alterar la cadena de llamadas, retornando el propio objeto.
> - d. Reemplazar todas las sentencias if-else por expresiones when.

> [!success]- Respuesta
>
> - c. ✅ Ejecutar efectos secundarios (como trazabilidad o logging) sobre el objeto sin alterar la cadena de llamadas, retornando el propio objeto.
>
> *Por qué:* `also` se usa para hacer algo «de paso» (como un log) y devuelve el mismo objeto, sin cortar la cadena de llamadas. [[10 - Programación funcional#13.5 T.also()|Ver 13.5 · T.also()]]

> [!question] P10.16 · obj?.apply
> Observa el siguiente cuadro resumen de 'Scoping Functions':
>
> | Función | Receptor | Retorno |
> | --- | --- | --- |
> | `run` | `this` | Resultado lambda |
> | `apply` | `this` | Objeto receptor (`this`) |
> | `let` | `it` | Resultado lambda |
> | `also` | `it` | Objeto receptor (`this`) |
>
> ¿Qué función completa adecuadamente una llamada condicional para mutar propiedades y devolver la misma instancia de un tipo nullable `obj?....`?
> - a. apply
> - b. let
> - c. run
> - d. with

> [!success]- Respuesta
>
> - a. ✅ apply
>
> *Por qué:* para modificar propiedades (con `this`) y devolver la misma instancia, se usa `apply`. `let` y `run` devolverían el resultado de la lambda (b, c). [[10 - Programación funcional#13.3 T.apply()|Ver 13.3 · T.apply()]]

> [!question] P10.17 · invoke
> En la expresión `val result = action(x, y)`, si `action` es una variable de tipo `Function2<Int, Int, Int>`, ¿qué llamada es totalmente equivalente según la especificación de Kotlin?
> - a. val result = action.call(x, y)
> - b. val result = action.invoke(x, y)
> - c. val result = action.execute(x, y)
> - d. val result = action.applyAsInt(x, y)

> [!success]- Respuesta
>
> - b. ✅ val result = action.invoke(x, y)
>
> *Por qué:* llamar a una variable de tipo función, `action(x, y)`, es lo mismo que `action.invoke(x, y)`. [[10 - Programación funcional#1. Tipos función|Ver 1 · Tipos función]]

> [!question] P10.18 · Literal de función
> Dada la declaración `val sum: (Int, Int) -> Int = { x, y -> x + y }`, ¿cuál es el tipo de la expresión literal `{ x, y -> x + y }`?
> - a. Una función anónima con nombre implícito `sum`.
> - b. Un bloque de inicialización estático de la clase actual.
> - c. Literal de función (expresión lambda) que representa una función que recibe dos enteros y devuelve un entero.
> - d. Un objeto anónimo que implementa la interfaz java.lang.Object.

> [!success]- Respuesta
>
> - c. ✅ Literal de función (expresión lambda) que representa una función que recibe dos enteros y devuelve un entero.
>
> *Por qué:* `{ x, y -> x + y }` es una expresión lambda (un literal de función) de tipo `(Int, Int) -> Int`. [[10 - Programación funcional#4. Instanciación de objetos de tipo función|Ver 4 · Instanciación de objetos de tipo función]]

> [!question] P10.19 · Varias lambdas: con nombre
> Si una función acepta más de un parámetro de tipo función, ¿cuál es la recomendación de diseño para mejorar la claridad de la llamada?
> - a. Escribir todas las lambdas fuera de los paréntesis separadas por comas.
> - b. Utilizar la sintaxis de argumentos con nombre (named arguments) para especificar claramente qué lambda se asigna a qué parámetro.
> - c. Convertir todas las lambdas obligatoriamente a objetos de tipo String.
> - d. Declarar la función con el identificador vararg para los tipos función.

> [!success]- Respuesta
>
> - b. ✅ Utilizar la sintaxis de argumentos con nombre (named arguments) para especificar claramente qué lambda se asigna a qué parámetro.
>
> *Por qué:* si hay varias lambdas, ponerles el nombre del parámetro aclara cuál es cuál. Solo la última puede ir fuera de los paréntesis (a). [[10 - Programación funcional#5. Expresiones lambda|Ver 5 · Expresiones lambda]]

> [!question] P10.20 · Propiedad inline
> ¿Qué limitación existe al declarar una propiedad de una clase como `inline`?
> - a. Solo se puede aplicar a propiedades que no tengan 'backing field' (es decir, propiedades calculadas con getter/setter sin almacenamiento de estado).
> - b. La propiedad debe ser de un tipo primitivo obligatoriamente.
> - c. Solo se puede usar en propiedades mutables declared con `var`.
> - d. Obliga a que la propiedad sea declarada como `private`.

> [!success]- Respuesta
>
> - a. ✅ Solo se puede aplicar a propiedades que no tengan 'backing field' (es decir, propiedades calculadas con getter/setter sin almacenamiento de estado).
>
> *Por qué:* `inline` solo vale para propiedades **sin** campo de respaldo, es decir, calculadas con *getter* o *setter*. [[10 - Programación funcional#11. Inline functions|Ver 11 · Inline functions]]

> [!question] P10.21 · builder con receptor
> Dada la función `inline fun <T> buildList(builder: MutableList<T>.() -> Unit): List<T>`, ¿qué representa el parámetro `builder`?
> - a. Una referencia a un método estático de la clase `List`.
> - b. Un tipo función con receptor, donde el receptor es una lista mutable (`MutableList<T>`).
> - c. Una fun interface de Java convertida con conversión SAM.
> - d. Un parámetro vararg de elementos de tipo `T`.

> [!success]- Respuesta
>
> - b. ✅ Un tipo función con receptor, donde el receptor es una lista mutable (`MutableList<T>`).
>
> *Por qué:* `MutableList<T>.() -> Unit` es un tipo función con receptor: dentro del bloque, `this` es la lista mutable y se puede llamar a `add(...)` directamente. [[10 - Programación funcional#12. Literales de función con receptor (lambda with receiver)|Ver 12 · Literales de función con receptor (lambda with receiver)]]

> [!question] P10.22 · buildString
> ¿Cuál es el resultado de ejecutar la función `buildString { append("A"); append("B") }` de la librería estándar de Kotlin?
> - a. Una cadena `String` con el contenido "AB".
> - b. Un objeto de tipo `StringBuilder` que contiene "AB".
> - c. Una lista `List<String>` con los elementos ["A", "B"].
> - d. Un valor de tipo `Unit`.

> [!success]- Respuesta
>
> - a. ✅ Una cadena `String` con el contenido "AB".
>
> *Por qué:* `buildString` usa un `StringBuilder` por dentro, pero devuelve el `String` final: `"AB"`. [[10 - Programación funcional#12. Literales de función con receptor (lambda with receiver)|Ver 12 · Literales de función con receptor (lambda with receiver)]]

> [!question] P10.23 · Firma de with
> En la función `with(receiver, block)`, ¿cuál es la firma exacta de la definición del parámetro `block`?
> - a. block: T.() -> R
> - b. block: () -> T
> - c. block: T.(T) -> Unit
> - d. block: (T) -> R

> [!success]- Respuesta
>
> - a. ✅ block: T.() -> R
>
> *Por qué:* `fun <T, R> with(receiver: T, block: T.() -> R): R`: el bloque es una lambda con receptor. [[10 - Programación funcional#13.1 with()|Ver 13.1 · with()]]

> [!question] P10.24 · ?.let con ?:
> Dada una variable `val text: String? = null`, ¿cuál es el resultado de evaluar `text?.let { it.length } ?: 0`?
> - a. Se produce un error de compilación por tipo imprevisto.
> - b. Lanza un NullPointerException.
> - c. null
> - d. 0

> [!success]- Respuesta
>
> - d. ✅ 0
>
> *Por qué:* como `text` es `null`, `?.let` no se ejecuta y da `null`; entonces el Elvis devuelve `0`. [[10 - Programación funcional#13.4 T.let()|Ver 13.4 · T.let()]]

> [!question] P10.25 · Reasignar it
> Al utilizar `T.also { ... }`, ¿qué ocurre si dentro de la lambda se intenta reasignar el parámetro implícito `it = newObj`?
> - a. El objeto receptor se sustituye exitosamente por `newObj` en la llamada devuelta.
> - b. Se modifica únicamente la copia local del objeto.
> - c. Se produce un error de compilación porque los parámetros pasados a una lambda son inmutables (val).
> - d. Se convierte automáticamente en una llamada a `T.apply`.

> [!success]- Respuesta
>
> - c. ✅ Se produce un error de compilación porque los parámetros pasados a una lambda son inmutables (val).
>
> *Por qué:* los parámetros de una lambda son de solo lectura (`val`): `it = ...` no compila. [[10 - Programación funcional#13.5 T.also()|Ver 13.5 · T.also()]]

> [!question] P10.26 · Scope functions inline
> ¿Cuál es la principal ventaja de definir las scoping functions (`run`, `apply`, `let`, `also`) como funciones `inline` en la librería estándar?
> - a. Permite que puedan acceder a bases de datos de forma implícita.
> - b. Obliga a que todas las variables usadas dentro del bloque sean de tipo `String`.
> - c. Evita que el desarrollador deba declarar variables con la palabra reservada `val`.
> - d. Garantiza que su uso no imponga ningún costo de rendimiento ni asignaciones de objetos adicionales en tiempo de ejecución.

> [!success]- Respuesta
>
> - d. ✅ Garantiza que su uso no imponga ningún costo de rendimiento ni asignaciones de objetos adicionales en tiempo de ejecución.
>
> *Por qué:* al ser `inline`, su código se copia donde se usan, así que no cuestan nada en ejecución: no se crea ningún objeto. [[10 - Programación funcional#13. Scoping functions (with, run, apply, let, also)|Ver 13 · Scoping functions (with, run, apply, let, also)]]

> [!question] P10.27 · Referencia a función
> Dada la función `fun runAction(action: () -> Unit)`, ¿cuál de las siguientes opciones representa una llamada válida pasando una referencia a la función top-level `fun myAction()`?
> - a. runAction(myAction::class)
> - b. runAction(&myAction)
> - c. runAction(::myAction)
> - d. runAction(myAction())

> [!success]- Respuesta
>
> - c. ✅ runAction(::myAction)
>
> *Por qué:* `::myAction` es una referencia a la función. `myAction()` (d) la **ejecutaría** y pasaría su resultado (`Unit`). [[10 - Programación funcional#10. Referencias a función|Ver 10 · Referencias a función]]

> [!question] P10.28 · Funciones de primera clase
> ¿Cuál de los siguientes enunciados describe correctamente el concepto de `First-Class Citizens` aplicado a las funciones en Kotlin?
> - a. Las funciones solo pueden declararse como miembros públicos dentro de clases abstractas.
> - b. Las funciones ejecutan su código obligatoriamente antes que los constructores primarios.
> - c. Las funciones se tratan como cualquier otro valor: se pueden almacenar en variables, pasar como parámetros y retornar desde otras funciones.
> - d. Las funciones no pueden recibir tipos genéricos en sus parámetros de entrada.

> [!success]- Respuesta
>
> - c. ✅ Las funciones se tratan como cualquier otro valor: se pueden almacenar en variables, pasar como parámetros y retornar desde otras funciones.
>
> *Por qué:* las funciones son valores: se guardan en variables, se pasan como parámetros y se devuelven desde otras funciones. [[10 - Programación funcional#1. Tipos función|Ver 1 · Tipos función]]

> [!question] P10.29 · SAM con Java
> Si una lambda implementa una interfaz funcional de Java (SAM) como `Runnable`, ¿cómo convierte Kotlin dicha lambda internamente al invocar el método Java?
> - a. Realiza una conversión SAM automática creando una instancia que implementa la interfaz en el punto de llamada.
> - b. Convierte el código en un Script de JavaScript nativo.
> - c. Crea una subclase de `Thread` que encapsula la llamada.
> - d. Falla la compilación a menos que se use la palabra clave `cast`.

> [!success]- Respuesta
>
> - a. ✅ Realiza una conversión SAM automática creando una instancia que implementa la interfaz en el punto de llamada.
>
> *Por qué:* al pasar una lambda donde Java espera una interfaz SAM (`Runnable`), Kotlin crea una instancia de esa interfaz con la lambda como implementación. [[10 - Programación funcional#6. Conversión SAM|Ver 6 · Conversión SAM]]

> [!question] P10.30 · also devuelve this
> Dada la firma `inline fun <T> T.also(block: (T) -> Unit): T`, ¿cuál es la razón por la que se devuelve `this` al final de la implementación?
> - a. Porque el parámetro `block` no puede ser ejecutado directamente.
> - b. Para convertir el objeto `T` en una referencia inmutable de tipo `Any`.
> - c. Es una exigencia impuesta por la especificación del recolector de basura de Java.
> - d. Para asegurar que la función devuelva la referencia del propio objeto receptor y permitir el encadenamiento de llamadas.

> [!success]- Respuesta
>
> - d. ✅ Para asegurar que la función devuelva la referencia del propio objeto receptor y permitir el encadenamiento de llamadas.
>
> *Por qué:* `also` devuelve el propio objeto para que se puedan seguir encadenando llamadas. [[10 - Programación funcional#13.5 T.also()|Ver 13.5 · T.also()]]

### Tema 11 · Colecciones en Kotlin

Apuntes del tema: [[11 - Colecciones]]

> [!question] P11.1 · -= sobre una lista inmutable con var
> ¿Qué ocurre al aplicar el operador `-=` sobre una variable `var list = listOf("A", "B", "C")` ejecutando `list -= "B"`?
> - a. Lanza una excepción UnsupportedOperationException.
> - b. Se elimina "B" directamente modificando el objeto subyacente.
> - c. Se crea una nueva lista inmutable sin la primera aparición de "B" y se reasigna a la variable list.
> - d. Se vacía la lista por completo al intentar eliminar elementos de un List inmutable.

> [!success]- Respuesta
>
> - c. ✅ Se crea una nueva lista inmutable sin la primera aparición de "B" y se reasigna a la variable list.
>
> *Por qué:* como `List` no tiene `minusAssign` y la variable es `var`, `list -= "B"` se convierte en `list = list - "B"`: una lista **nueva** sin la primera `"B"`. La original no se toca (b). [[11 - Colecciones#5. Operadores sobrecargados en colecciones|Ver 5 · Operadores sobrecargados en colecciones]]

> [!question] P11.2 · in → contains
> ¿Qué operador invoca internamente el método de comprobación de presencia `contains(element)` para ofrecer sintaxis de lenguaje natural?
> - a. El operador [].
> - b. El operador in (o !in).
> - c. El operador \=\=.
> - d. El operador is.

> [!success]- Respuesta
>
> - b. ✅ El operador in (o !in).
>
> *Por qué:* `x in lista` llama a `lista.contains(x)`, y `!in` es su negación. [[11 - Colecciones#5. Operadores sobrecargados en colecciones|Ver 5 · Operadores sobrecargados en colecciones]]

> [!question] P11.3 · toMutableList() copia
> Al hacer `val mutableList = list.toMutableList()` a partir de una lista inmutable `list`, ¿cuál es la relación entre ambas?
> - a. mutableList apunta a la misma dirección de memoria que list.
> - b. Cualquier modificación en mutableList provocará un fallo si la variable list no fue declarada como var.
> - c. list se convierte automáticamente en una lista mutable gracias a Smart Cast.
> - d. mutableList es una copia independiente en una nueva lista, por lo que modificarla no afecta a list.

> [!success]- Respuesta
>
> - d. ✅ mutableList es una copia independiente en una nueva lista, por lo que modificarla no afecta a list.
>
> *Por qué:* `toMutableList()` crea una lista **nueva** con los mismos elementos: modificarla no afecta a la original. [[11 - Colecciones#4. Obtener una colección a partir de otra|Ver 4 · Obtener una colección a partir de otra]]

> [!question] P11.4 · Secuencia sin operación terminal
> ¿Qué sucede si se encadenan únicamente operaciones intermedias como `filter` y `map` sobre una `Sequence` sin invocar una operación terminal?
> - a. Se ejecutan todas las transformaciones inmediatamente y se descarta el resultado.
> - b. Se crea una lista intermedia oculta en memoria.
> - c. Se lanza un error en tiempo de ejecución por falta de operación de cierre.
> - d. No se evalúa ningún elemento ni se ejecuta ninguna de las lambdas configuradas.

> [!success]- Respuesta
>
> - d. ✅ No se evalúa ningún elemento ni se ejecuta ninguna de las lambdas configuradas.
>
> *Por qué:* las secuencias son perezosas: sin una operación terminal (`toList()`, `first()`…) no se procesa ningún elemento ni se ejecuta ninguna lambda. [[11 - Colecciones#8. Secuencias|Ver 8 · Secuencias]]

> [!question] P11.5 · flatMap
> ¿En qué escenario es adecuado utilizar la función `flatMap` en lugar de `map`?
> - a. Cuando la lista contiene elementos nulos que deben descartarse.
> - b. Cuando se busca evaluar una condición booleana sobre cada elemento.
> - c. Cuando se requiere ordenar los elementos de forma descendente antes de mapear.
> - d. Cuando los elementos de la lista son a su vez colecciones y se desea transformar y aplanar el resultado en una lista simple.

> [!success]- Respuesta
>
> - d. ✅ Cuando los elementos de la lista son a su vez colecciones y se desea transformar y aplanar el resultado en una lista simple.
>
> *Por qué:* `flatMap` transforma cada elemento en una colección y junta todas en una sola lista: es lo que se usa con listas de listas. [[11 - Colecciones#7. Procesamiento funcional de listas|Ver 7 · Procesamiento funcional de listas]]

> [!question] P11.6 · count(predicado)
> ¿Qué calcula o devuelve el método `count(lambda_predicado)` al ejecutarse sobre una colección?
> - a. Cuenta la cantidad total de elementos e ignora el resultado de la lambda.
> - b. Retorna la cantidad de elementos que cumplen con el predicado booleano proporcionado.
> - c. Suma el valor numérico de cada elemento que cumple la condición.
> - d. Retorna la posición del índice del primer elemento que satisface la lambda.

> [!success]- Respuesta
>
> - b. ✅ Retorna la cantidad de elementos que cumplen con el predicado booleano proporcionado.
>
> *Por qué:* devuelve cuántos elementos cumplen la condición. [[11 - Colecciones#7. Procesamiento funcional de listas|Ver 7 · Procesamiento funcional de listas]]

> [!question] P11.7 · MutableList invariante
> Cuál es la consecuencia directa de que `MutableList<T>` sea un tipo invariante?
> - a. La lista solo puede ser leída si se convierte previamente mediante toSet().
> - b. Se permite leer elementos pero no escribirlos para preservar la seguridad de tipos.
> - c. No se puede pasar un MutableList\<Rectangle> donde se requiere un MutableList\<Shape>, aunque Rectangle sea subtipo de Shape.
> - d. Un MutableList\<Rectangle> se puede asignar a una variable de tipo MutableList\<Shape> de forma implícita.

> [!success]- Respuesta
>
> - c. ✅ No se puede pasar un MutableList\<Rectangle> donde se requiere un MutableList\<Shape>, aunque Rectangle sea subtipo de Shape.
>
> *Por qué:* `MutableList<Rectangle>` **no** es un `MutableList<Shape>`: si lo fuera, se le podría añadir un `Circle`. [[11 - Colecciones#2. Interfaces de colecciones|Ver 2 · Interfaces de colecciones]]

> [!question] P11.8 · getOrElse
> En el método `list.getOrElse(index, lambda)`, ¿cuándo se evalúa la lambda proporcionada?
> - a. Se evalúa si el índice consultado corresponde al primer o último elemento.
> - b. Solo se ejecuta si el elemento en el índice existe pero su valor almacenado es null.
> - c. Se ejecuta únicamente si el índice indicado no existe en la colección.
> - d. Siempre se evalúa antes de realizar la búsqueda en la lista.

> [!success]- Respuesta
>
> - c. ✅ Se ejecuta únicamente si el índice indicado no existe en la colección.
>
> *Por qué:* la lambda solo se ejecuta si el índice no existe, y recibe ese índice. [[11 - Colecciones#6. Métodos y propiedades de listas|Ver 6 · Métodos y propiedades de listas]]

> [!question] P11.9 · joinToString
> ¿Qué función de listas permite formatear todos sus elementos en un único `String` configurando delimitadores, prefijos y sufijos?
> - a. toString()
> - b. joinToString()
> - c. concatToString()
> - d. formatToString()

> [!success]- Respuesta
>
> - b. ✅ joinToString()
>
> *Por qué:* `joinToString(separator, prefix, postfix)` junta los elementos en un `String` con el formato que elijas. [[11 - Colecciones#7. Procesamiento funcional de listas|Ver 7 · Procesamiento funcional de listas]]

> [!question] P11.10 · map[k] = v → set
> Al realizar la asignación `mutableMap["A"] = 100`, ¿a qué método miembro del mapa equivale internamente esa sintaxis?
> - a. mutableMap.put("A", 100)
> - b. mutableMap.add("A", 100)
> - c. mutableMap.set("A", 100)
> - d. mutableMap.insert("A", 100)

> [!success]- Respuesta
>
> - c. ✅ mutableMap.set("A", 100)
>
> *Por qué:* `m["A"] = 100` se traduce al operador `set("A", 100)`, que por dentro llama a `put`. [[11 - Colecciones#5. Operadores sobrecargados en colecciones|Ver 5 · Operadores sobrecargados en colecciones]]

> [!question] P11.11 · take en una secuencia infinita
> Si aplicas `.take(5)` sobre una secuencia infinita y luego ejecutas `.toList()`, ¿qué sucede en el programa?
> - a. Se evalúan únicamente los primeros 5 elementos necesarios y se retorna una lista con esos 5 elementos.
> - b. Lanza un error OutOfMemoryError.
> - c. take falla en tiempo de compilación si se aplica sobre secuencias sin tamaño definido.
> - d. Se produce un bucle infinito al intentar materializar una secuencia sin fin.

> [!success]- Respuesta
>
> - a. ✅ Se evalúan únicamente los primeros 5 elementos necesarios y se retorna una lista con esos 5 elementos.
>
> *Por qué:* como las secuencias son perezosas, `take(5)` solo pide 5 elementos y `toList()` termina con esos 5. [[11 - Colecciones#8. Secuencias|Ver 8 · Secuencias]]

> [!question] P11.12 · drop(n)
> Si necesitas obtener una nueva lista que descarte los primeros elementos de la colección original, ¿qué método debes invocar?
> - a. take(n)
> - b. filterLast(n)
> - c. drop(n)
> - d. remove(n)

> [!success]- Respuesta
>
> - c. ✅ drop(n)
>
> *Por qué:* `drop(n)` descarta los `n` primeros elementos. `take(n)` se quedaría con ellos (a). [[11 - Colecciones#7. Procesamiento funcional de listas|Ver 7 · Procesamiento funcional de listas]]

> [!question] P11.13 · Array no es una colección
> Estrictamente hablando, ¿cuál es la relación entre la clase `Array<T>` y la jerarquía de colecciones en Kotlin?
> - a. Array\<T> implementa directamente la interfaz Collection\<out T>.
> - b. Array\<T> hereda de MutableList\<T> en la plataforma JVM.
> - c. Array\<T> NO es un tipo de colección propiamente dicho, aunque posee métodos parecidos.
> - d. Array\<T> extiende la interfaz Iterable\<T> y forma parte del paquete kotlin.collections.

> [!success]- Respuesta
>
> - c. ✅ Array\<T> NO es un tipo de colección propiamente dicho, aunque posee métodos parecidos.
>
> *Por qué:* `Array<T>` no forma parte de la jerarquía de colecciones, aunque tenga métodos parecidos. [[11 - Colecciones#1. Introducción|Ver 1 · Introducción]]

> [!question] P11.14 · map frente a onEach
> ¿Cuál es la diferencia fundamental entre los métodos de procesamiento `map` y `onEach`?
> - a. map modifica la lista original, mientras que onEach retorna una nueva lista.
> - b. map filtra elementos según un predicado y onEach transforma los valores.
> - c. map retorna una nueva lista con los resultados de la lambda, mientras que onEach ejecuta la lambda y retorna la lista original.
> - d. map evalúa la lista de forma perezosa y onEach lo hace de forma ansiosa.

> [!success]- Respuesta
>
> - c. ✅ map retorna una nueva lista con los resultados de la lambda, mientras que onEach ejecuta la lambda y retorna la lista original.
>
> *Por qué:* `map` devuelve una lista nueva con lo que devuelve la lambda; `onEach` ejecuta la lambda en cada elemento y devuelve la misma colección. Ninguno modifica la original (a). [[11 - Colecciones#7. Procesamiento funcional de listas|Ver 7 · Procesamiento funcional de listas]]

> [!question] P11.15 · += sobre una lista inmutable con var
> Si tenemos la variable `var list = listOf(1, 2)` y ejecutamos `list += 3`, ¿qué sucede internamente?
> - a. Falla en tiempo de compilación porque listOf crea una colección inmutable.
> - b. Se realiza un Smart Cast automático de list a MutableList.
> - c. Se crea una nueva lista con [1, 2, 3] y la variable list se reasigna para apuntar a ella.
> - d. Se añade el número 3 a la instancia de lista mutable existente.

> [!success]- Respuesta
>
> - c. ✅ Se crea una nueva lista con [1, 2, 3] y la variable list se reasigna para apuntar a ella.
>
> *Por qué:* como `list` es `var` y `List` no tiene `plusAssign`, se hace `list = list + 3`: una lista nueva `[1, 2, 3]`. [[11 - Colecciones#5. Operadores sobrecargados en colecciones|Ver 5 · Operadores sobrecargados en colecciones]]

> [!question] P11.16 · to crea un Pair
> Al declarar mapas mediante `mapOf("A" to 1, "B" to 2)`, ¿qué construcción representa la expresión `"A" to 1`?
> - a. Un método miembro privado de la interfaz Map.
> - b. Un operador sobrecargado del tipo String exclusivamente.
> - c. Una sintaxis primitiva especial del compilador para mapas.
> - d. Una función de extensión infija (infix) que construye y retorna un objeto Pair.

> [!success]- Respuesta
>
> - d. ✅ Una función de extensión infija (infix) que construye y retorna un objeto Pair.
>
> *Por qué:* `to` es una función infija que crea un `Pair("A", 1)`. [[11 - Colecciones#3. Creación de colecciones|Ver 3 · Creación de colecciones]]

> [!question] P11.17 · toSet() quita duplicados
> ¿Cuál es el resultado de invocar `toSet()` sobre la lista `listOf("Alice", "Bob", "Alice")`?
> - a. Lanza un error de duplicación en tiempo de ejecución.
> - b. Retorna un Set con los elementos únicos ["Alice", "Bob"], eliminando las repeticiones.
> - c. Sustituye el duplicado por un elemento nulo.
> - d. Mantiene las repeticiones asignándoles un índice secundario.

> [!success]- Respuesta
>
> - b. ✅ Retorna un Set con los elementos únicos ["Alice", "Bob"], eliminando las repeticiones.
>
> *Por qué:* un `Set` no admite repetidos: queda `["Alice", "Bob"]`. [[11 - Colecciones#4. Obtener una colección a partir de otra|Ver 4 · Obtener una colección a partir de otra]]

> [!question] P11.18 · Secuencias sin listas intermedias
> ¿Por qué el uso de `Sequence` optimiza el consumo de memoria en cadenas largas de transformación de datos?
> - a. Porque comprime los datos automáticamente antes de cada operación.
> - b. Porque almacena los datos en disco en lugar de la memoria RAM.
> - c. Porque no crea colecciones intermedias en cada paso de la cadena.
> - d. Porque convierte todos los elementos a tipos primitivos automáticamente.

> [!success]- Respuesta
>
> - c. ✅ Porque no crea colecciones intermedias en cada paso de la cadena.
>
> *Por qué:* cada elemento pasa por toda la cadena sin que se cree una colección en cada paso, y eso ahorra memoria. [[11 - Colecciones#8. Secuencias|Ver 8 · Secuencias]]

> [!question] P11.19 · firstOrNull
> ¿Cuál es el resultado de invocar `firstOrNull(predicado)` si ningún elemento de la colección satisface la condición dada?
> - a. Lanza una excepción NoSuchElementException.
> - b. Retorna null.
> - c. Retorna una colección vacía.
> - d. Retorna el valor escalar -1.

> [!success]- Respuesta
>
> - b. ✅ Retorna null.
>
> *Por qué:* si ningún elemento cumple la condición, devuelve `null`. `first()` lanzaría `NoSuchElementException` (a). [[11 - Colecciones#7. Procesamiento funcional de listas|Ver 7 · Procesamiento funcional de listas]]

> [!question] P11.20 · sequence { }
> ¿Cuál es la sintaxis de builder provista por Kotlin para generar secuencias complejas o infinitas mediante un bloque de código que emite valores?
> - a. createSequence { ... }
> - b. sequence { ... }
> - c. buildSequence { ... }
> - d. SequenceBuilder { ... }

> [!success]- Respuesta
>
> - b. ✅ sequence { ... }
>
> *Por qué:* el *builder* es `sequence { yield(...) }`. [[11 - Colecciones#8. Secuencias|Ver 8 · Secuencias]]

> [!question] P11.21 · find frente a findLast
> ¿Qué diferencia existe entre las funciones de búsqueda `find` y `findLast`?
> - a. find opera sobre colecciones y findLast solo sobre Secuencias.
> - b. find lanza una excepción si no encuentra el elemento y findLast retorna null.
> - c. find retorna un booleano y findLast retorna el elemento.
> - d. find busca desde el principio y retorna la primera coincidencia, mientras que findLast busca desde el final y retorna la última.

> [!success]- Respuesta
>
> - d. ✅ find busca desde el principio y retorna la primera coincidencia, mientras que findLast busca desde el final y retorna la última.
>
> *Por qué:* `find` devuelve la primera coincidencia y `findLast` la última. Si no hay ninguna, los dos devuelven `null`. [[11 - Colecciones#7. Procesamiento funcional de listas|Ver 7 · Procesamiento funcional de listas]]

> [!question] P11.22 · list + "C"
> Dado `val list = listOf("A", "B")`, ¿cuál es el resultado de ejecutar `val newList = list + "C"`?
> - a. Lanza un error de compilación porque list es una referencia inmutable.
> - b. Crea una nueva lista con todos los elementos de list más el elemento "C".
> - c. Modifica la lista original list agregando "C" al final.
> - d. Convierte automáticamente list en un MutableList y le añade "C".

> [!success]- Respuesta
>
> - b. ✅ Crea una nueva lista con todos los elementos de list más el elemento "C".
>
> *Por qué:* `+` crea una lista **nueva** con `"C"` al final, y la original sigue igual. [[11 - Colecciones#5. Operadores sobrecargados en colecciones|Ver 5 · Operadores sobrecargados en colecciones]]

> [!question] P11.23 · lastIndex
> Dada una lista no vacía `list`, ¿cuál es la fórmula de cálculo equivalente de la propiedad `lastIndex`?
> - a. list.size + 1
> - b. list.size - 1
> - c. list.size
> - d. list.indexOf(last)

> [!success]- Respuesta
>
> - b. ✅ list.size - 1
>
> *Por qué:* `lastIndex` es `size - 1`. [[11 - Colecciones#6. Métodos y propiedades de listas|Ver 6 · Métodos y propiedades de listas]]

> [!question] P11.24 · Restar una colección
> Si restas una colección de otra usando el operador `-`, como en `listOf(1, 2, 3, 2) - listOf(2)`, ¿cuál es el resultado devuelto?
> - a. [1, 2, 3]
> - b. [1, 3, 2]
> - c. [1, 3]
> - d. Ocurre un error de compilación.

> [!success]- Respuesta
>
> - c. ✅ [1, 3]
>
> *Por qué:* `- listOf(2)` quita **todas** las apariciones de 2: queda `[1, 3]`. Restar un solo elemento (`- 2`) quitaría solo la primera (b). [[11 - Colecciones#5. Operadores sobrecargados en colecciones|Ver 5 · Operadores sobrecargados en colecciones]]

> [!question] P11.25 · in → contains
> Al usar el operador `in` para verificar la existencia de un elemento (`element in collection`), ¿a qué método interno llama Kotlin?
> - a. collection.contains(element)
> - b. collection.get(element)
> - c. collection.find(element)
> - d. collection.indexOf(element)

> [!success]- Respuesta
>
> - a. ✅ collection.contains(element)
>
> *Por qué:* `element in collection` es `collection.contains(element)`. [[11 - Colecciones#5. Operadores sobrecargados en colecciones|Ver 5 · Operadores sobrecargados en colecciones]]

> [!question] P11.26 · Procesamiento vertical y horizontal
> En relación con el flujo de trabajo, ¿cómo difiere el procesamiento de elementos de una `Sequence` respecto al de una `Collection`?
> - a. Sequence procesa los elementos de forma horizontal (operación por operación), mientras que Collection procesa de forma vertical.
> - b. Sequence crea colecciones intermedias en cada paso, mientras que Collection no las necesita.
> - c. Sequence procesa elemento por elemento a lo largo de toda la cadena (procesamiento vertical), mientras que Collection procesa toda la colección en cada paso (procesamiento horizontal).
> - d. Sequence procesa siempre los elementos de forma asíncrona mediante hilos dedicados.

> [!success]- Respuesta
>
> - c. ✅ Sequence procesa elemento por elemento a lo largo de toda la cadena (procesamiento vertical), mientras que Collection procesa toda la colección en cada paso (procesamiento horizontal).
>
> *Por qué:* una `Sequence` lleva cada elemento por toda la cadena antes de pasar al siguiente (vertical); una `Collection` aplica cada operación a toda la colección antes de la siguiente (horizontal). [[11 - Colecciones#8. Secuencias|Ver 8 · Secuencias]]

> [!question] P11.27 · lista[i] = v → set
> Al reasignar el valor de una posición en una lista mutable con `mutableList[0] = "Nuevo"`, ¿qué método invoca internamente Kotlin?
> - a. get(0, "Nuevo")
> - b. set(0, "Nuevo")
> - c. update(0, "Nuevo")
> - d. put(0, "Nuevo")

> [!success]- Respuesta
>
> - b. ✅ set(0, "Nuevo")
>
> *Por qué:* `mutableList[0] = "Nuevo"` se traduce a `set(0, "Nuevo")`. [[11 - Colecciones#5. Operadores sobrecargados en colecciones|Ver 5 · Operadores sobrecargados en colecciones]]

> [!question] P11.28 · filter
> ¿Qué tipo de valor y estructura retorna la función `filter` aplicada sobre una `List<T>`?
> - a. Un valor booleano indicando si todos los elementos cumplen la condición.
> - b. Una nueva lista con aquellos elementos para los que la lambda retorna true.
> - c. El primer elemento que satisfaga la condición especificada.
> - d. Un entero con el número de elementos que cumplen la condición.

> [!success]- Respuesta
>
> - b. ✅ Una nueva lista con aquellos elementos para los que la lambda retorna true.
>
> *Por qué:* devuelve una lista nueva con los elementos para los que la lambda da `true`. [[11 - Colecciones#7. Procesamiento funcional de listas|Ver 7 · Procesamiento funcional de listas]]

> [!question] P11.29 · Una implementación concreta
> Si deseas que la implementación concreta de un `List<T>` sea obligatoriamente una `LinkedList<T>`, ¿qué patrón debes emplear?
> - a. Llamar a la función top-level linkedListOf().
> - b. Usar la función de extensión listOf().toLinkedList().
> - c. Hacer un cast forzado mediante listOf(...) as LinkedList.
> - d. Usar directamente el constructor de LinkedList pasándole una colección existente como argumento.

> [!success]- Respuesta
>
> - d. ✅ Usar directamente el constructor de LinkedList pasándole una colección existente como argumento.
>
> *Por qué:* para usar una clase concreta se llama a su constructor pasándole una colección: `LinkedList(listOf(...))`. Hacer `as LinkedList` (c) fallaría en ejecución. [[11 - Colecciones#3. Creación de colecciones|Ver 3 · Creación de colecciones]]

> [!question] P11.30 · asSequence()
> ¿Qué resultado produce invocar `lista.asSequence()` sobre una `List<T>`?
> - a. Convierte la lista en un arreglo estático Array\<T>.
> - b. Devuelve un objeto de tipo Sequence\<T> que permite procesar los elementos de la lista de manera perezosa.
> - c. Ejecuta de inmediato todas las transformaciones acumuladas en la lista.
> - d. Transforma la lista en una versión editable del tipo MutableList\<T>.

> [!success]- Respuesta
>
> - b. ✅ Devuelve un objeto de tipo Sequence\<T> que permite procesar los elementos de la lista de manera perezosa.
>
> *Por qué:* devuelve una `Sequence<T>` sobre los mismos elementos, para procesarlos de forma perezosa. [[11 - Colecciones#8. Secuencias|Ver 8 · Secuencias]]

> [!question] P11.31 · List covariante
> ¿Por qué las interfaces de solo lectura como `List<out T>` son covariantes en Kotlin?
> - a. Porque aceptan operaciones de escritura si se realiza un cast explícito.
> - b. Porque permiten modificar los elementos únicamente si son subtipos del tipo genérico.
> - c. Porque solo permiten operaciones de lectura y el tipo genérico T se utiliza en posiciones de salida (out).
> - d. Porque obligan a que T sea siempre de tipo Any.

> [!success]- Respuesta
>
> - c. ✅ Porque solo permiten operaciones de lectura y el tipo genérico T se utiliza en posiciones de salida (out).
>
> *Por qué:* una `List` solo deja leer, así que su `T` solo sale (`out`), y por eso puede ser covariante. [[11 - Colecciones#2. Interfaces de colecciones|Ver 2 · Interfaces de colecciones]]

> [!question] P11.32 · Eager frente a lazy
> ¿Cuál de las siguientes afirmaciones sobre los tipos de evaluación de `Collection` y `Sequence` es correcta?
> - a. Collection realiza una evaluación ansiosa (eager), mientras que Sequence realiza una evaluación perezosa (lazy).
> - b. Ambas evalúan de forma perezosa pero Sequence consume más memoria.
> - c. Collection es de evaluación perezosa (lazy) y Sequence es de evaluación ansiosa (eager).
> - d. Sequence solo permite operaciones de lectura y Collection solo de escritura.

> [!success]- Respuesta
>
> - a. ✅ Collection realiza una evaluación ansiosa (eager), mientras que Sequence realiza una evaluación perezosa (lazy).
>
> *Por qué:* las colecciones evalúan cada operación al momento (*eager*); las secuencias esperan a la operación terminal (*lazy*). [[11 - Colecciones#8. Secuencias|Ver 8 · Secuencias]]

> [!question] P11.33 · List(3) { }
> ¿Qué resultado genera la instrucción `List(3) { "Item${it + 1}" }`?
> - a. Crea una lista de tamaño 3 rellenada dinámicamente mediante la lambda con ["Item1", "Item2", "Item3"].
> - b. Lanza un error porque List es una interfaz y no se puede llamar como función de tamaño.
> - c. Crea una lista de 3 elementos nulos.
> - d. Crea una lista con una sola lambda almacenada en el índice 3.

> [!success]- Respuesta
>
> - a. ✅ Crea una lista de tamaño 3 rellenada dinámicamente mediante la lambda con ["Item1", "Item2", "Item3"].
>
> *Por qué:* `List(n) { i -> ... }` crea una lista de `n` elementos con la lambda: `["Item1", "Item2", "Item3"]`. [[11 - Colecciones#3. Creación de colecciones|Ver 3 · Creación de colecciones]]

> [!question] P11.34 · toList() es terminal
> En la API de Secuencias en Kotlin, ¿cuál de las siguientes funciones corresponde a una **operación terminal**?
> - a. map()
> - b. take()
> - c. toList()
> - d. filter()

> [!success]- Respuesta
>
> - c. ✅ toList()
>
> *Por qué:* `toList()` es la que hace que se procese todo. `map`, `filter` y `take` son intermedias. [[11 - Colecciones#8. Secuencias|Ver 8 · Secuencias]]

> [!question] P11.35 · drop(2)
> ¿Qué lista se obtiene al invocar `listOf(10, 20, 30, 40).drop(2)`?
> - a. Una lista con los dos primeros elementos: [10, 20].
> - b. El valor escalar 30.
> - c. Una lista descartando los dos primeros elementos: [30, 40].
> - d. Una lista con los dos últimos elementos eliminados: [10, 20].

> [!success]- Respuesta
>
> - c. ✅ Una lista descartando los dos primeros elementos: [30, 40].
>
> *Por qué:* descarta los dos primeros: `[30, 40]`. [[11 - Colecciones#7. Procesamiento funcional de listas|Ver 7 · Procesamiento funcional de listas]]

> [!question] P11.36 · shuffled()
> ¿Qué tipo de operación realiza la función de extensión `shuffled()` sobre una `List`?
> - a. Modifica la lista original permutando sus elementos in situ.
> - b. Devuelve una Sequence con los datos ordenados alfabéticamente.
> - c. Devuelve una nueva lista con los elementos de la lista original reorganizados en posiciones aleatorias.
> - d. Devuelve un único elemento elegido al azar de la lista.

> [!success]- Respuesta
>
> - c. ✅ Devuelve una nueva lista con los elementos de la lista original reorganizados en posiciones aleatorias.
>
> *Por qué:* devuelve una lista **nueva** desordenada al azar. El que desordena la propia lista es `shuffle()` (a), y solo existe en las listas mutables. [[11 - Colecciones#7. Procesamiento funcional de listas|Ver 7 · Procesamiento funcional de listas]]

> [!question] P11.37 · all en una lista vacía
> ¿Cuál es el resultado de evaluar `all { it > 0 }` sobre una lista vacía?
> - a. Lanza una excepción NoSuchElementException.
> - b. Retorna false.
> - c. Retorna null.
> - d. Retorna true.

> [!success]- Respuesta
>
> - d. ✅ Retorna true.
>
> *Por qué:* `all` en una colección vacía devuelve `true`: no hay ningún elemento que incumpla la condición. [[11 - Colecciones#7. Procesamiento funcional de listas|Ver 7 · Procesamiento funcional de listas]]

> [!question] P11.38 · listOf en la JVM
> Al trabajar sobre la JVM, ¿qué objeto de Java se crea internamente al invocar `listOf("A", "B")`?
> - a. java.util.ArrayList
> - b. java.util.LinkedList
> - c. java.util.Arrays\$ArrayList
> - d. java.util.HashSet

> [!success]- Respuesta
>
> - a. ✅ java.util.ArrayList
>
> *Por qué:* el apunte dice que se crea un `java.util.ArrayList`. Ojo: el aviso de ese mismo apartado precisa que `listOf("a", "b")` crea en realidad un `java.util.Arrays$ArrayList` de tamaño fijo. En el test, la respuesta esperada es `ArrayList`. [[11 - Colecciones#1. Introducción|Ver 1 · Introducción]]

> [!question] P11.39 · random()
> ¿Cuál de los siguientes métodos extrae directamente un elemento aleatorio de una lista no vacía?
> - a. list.any()
> - b. list.getRandom()
> - c. list.random()
> - d. list.shuffled()

> [!success]- Respuesta
>
> - c. ✅ list.random()
>
> *Por qué:* `random()` devuelve un elemento al azar. `shuffled()` (d) devuelve la lista entera desordenada. [[11 - Colecciones#6. Métodos y propiedades de listas|Ver 6 · Métodos y propiedades de listas]]

> [!question] P11.40 · emptySet()
> Para declarar un conjunto de elementos únicos que esté vacío inicialmente, ¿qué función top-level ofrece Kotlin?
> - a. setOfNull()
> - b. Set.empty()
> - c. emptySet()
> - d. nullSetOf()

> [!success]- Respuesta
>
> - c. ✅ emptySet()
>
> *Por qué:* `emptySet()` crea un `Set` vacío de solo lectura. Las demás no existen. [[11 - Colecciones#3. Creación de colecciones|Ver 3 · Creación de colecciones]]

> [!question] P11.41 · Collection, padre de List y Set
> De acuerdo con el diagrama del paquete `kotlin.collections`, ¿cuál es la interfaz de la cual extienden `List<out T>` y `Set<out T>`?
> - a. Iterable\<out T>
> - b. Collection\<out T>
> - c. MutableCollection\<T>
> - d. Map\<K, V>

> [!success]- Respuesta
>
> - b. ✅ Collection\<out T>
>
> *Por qué:* `List` y `Set` heredan de `Collection<out T>`, que a su vez hereda de `Iterable<out T>`. [[11 - Colecciones#2. Interfaces de colecciones|Ver 2 · Interfaces de colecciones]]

> [!question] P11.42 · sortedBy y sortedByDescending
> ¿Qué diferencia existe entre las funciones de ordenación `sortedBy` y `sortedByDescending`?
> - a. sortedBy retorna una lista ordenada de forma ascendente y sortedByDescending la retorna en orden descendente.
> - b. sortedBy solo se aplica a números y sortedByDescending a texto.
> - c. sortedByDescending realiza una evaluación perezosa sobre colecciones estándar.
> - d. sortedBy ordena la colección original in situ, mientras que sortedByDescending crea una nueva copia.

> [!success]- Respuesta
>
> - a. ✅ sortedBy retorna una lista ordenada de forma ascendente y sortedByDescending la retorna en orden descendente.
>
> *Por qué:* los dos devuelven una lista nueva: `sortedBy` en orden ascendente según el criterio y `sortedByDescending` en orden descendente. Ninguno ordena la original (d). [[11 - Colecciones#7. Procesamiento funcional de listas|Ver 7 · Procesamiento funcional de listas]]

> [!question] P11.43 · take(3)
> ¿Cuál es el resultado de ejecutar `listOf(1, 2, 3, 4, 5).take(3)`?
> - a. Un número entero con el valor 3.
> - b. Una lista habiendo eliminado los primeros 3 elementos.
> - c. Una lista con los tres primeros elementos: [1, 2, 3].
> - d. Una lista con los elementos [4, 5].

> [!success]- Respuesta
>
> - c. ✅ Una lista con los tres primeros elementos: [1, 2, 3].
>
> *Por qué:* se queda con los tres primeros: `[1, 2, 3]`. [[11 - Colecciones#7. Procesamiento funcional de listas|Ver 7 · Procesamiento funcional de listas]]

> [!question] P11.44 · Map no es una Collection
> En relación con el diagrama de interfaces de `kotlin.collections`, ¿cuál es la posición estructural de `Map` frente a `Collection`?
> - a. Map\<K, V> es una subclase de Set\<K>.
> - b. MutableMap\<K, V> extiende de MutableCollection\<Pair\<K, V>>.
> - c. Map\<K, V> no extiende de Collection\<out T> ni de Iterable\<T>.
> - d. Map\<K, V> hereda directamente de Collection\<out T>.

> [!success]- Respuesta
>
> - c. ✅ Map\<K, V> no extiende de Collection\<out T> ni de Iterable\<T>.
>
> *Por qué:* `Map<K, V>` está fuera de la jerarquía de `Collection` e `Iterable`: es una interfaz aparte. [[11 - Colecciones#2. Interfaces de colecciones|Ver 2 · Interfaces de colecciones]]

> [!question] P11.45 · Collection extiende Iterable
> ¿Qué relación de herencia directa existe entre `Collection<out T>` y `Iterable<out T>`?
> - a. Iterable\<out T> extiende de Collection\<out T>.
> - b. No tienen ninguna relación en el diagrama de tipos.
> - c. Collection\<out T> extiende de Iterable\<out T>.
> - d. Ambas son interfaces independientes que extienden de Map.

> [!success]- Respuesta
>
> - c. ✅ Collection\<out T> extiende de Iterable\<out T>.
>
> *Por qué:* `Collection<out T>` hereda de `Iterable<out T>`. [[11 - Colecciones#2. Interfaces de colecciones|Ver 2 · Interfaces de colecciones]]

> [!question] P11.46 · Clave que no existe
> Dado el mapa `val map = mapOf("A" to 1, "B" to 2)`, ¿qué retorna la lectura de una clave inexistente con `map["C"]`?
> - a. Lanza una excepción NoSuchElementException.
> - b. Lanza un error IndexOutOfBoundsException.
> - c. Retorna null.
> - d. Retorna la instancia especial Unit.

> [!success]- Respuesta
>
> - c. ✅ Retorna null.
>
> *Por qué:* `map["C"]` devuelve `null` si la clave no está; por eso su tipo es `V?`. [[11 - Colecciones#6. Métodos y propiedades de listas|Ver 6 · Métodos y propiedades de listas]]

> [!question] P11.47 · list[i] frente a getOrNull
> ¿Qué ocurre al intentar acceder a un índice fuera de límites con `list[index]` frente a `list.getOrNull(index)`?
> - a. get(index) lanza una excepción IndexOutOfBoundsException, mientras que getOrNull(index) retorna null.
> - b. get(index) lanza una excepción, mientras que getOrNull(index) ejecuta una lambda obligatoria.
> - c. get(index) retorna null, mientras que getOrNull(index) retorna Unit.
> - d. Ambas funciones retornan null sin lanzar excepciones.

> [!success]- Respuesta
>
> - a. ✅ get(index) lanza una excepción IndexOutOfBoundsException, mientras que getOrNull(index) retorna null.
>
> *Por qué:* `list[i]` (es decir, `get`) lanza `IndexOutOfBoundsException` si el índice no existe; `getOrNull(i)` devuelve `null`. [[11 - Colecciones#6. Métodos y propiedades de listas|Ver 6 · Métodos y propiedades de listas]]

> [!question] P11.48 · generateSequence
> Al definir una secuencia con generateSequence(1) { if (it \< 5)  it + 1 else null }, ¿cuándo se interrumpe la producción de elementos?
> - a. Genera siempre un tope fijo de 10 elementos por defecto.
> - b. Se detiene en el momento en que la función de generación retorna null.
> - c. Lanza una excepción NullPointerException al evaluar null.
> - d. Genera elementos de forma infinita ignorando la condición.

> [!success]- Respuesta
>
> - b. ✅ Se detiene en el momento en que la función de generación retorna null.
>
> *Por qué:* la secuencia termina cuando la función devuelve `null`: aquí da 1, 2, 3, 4, 5. [[11 - Colecciones#8. Secuencias|Ver 8 · Secuencias]]

> [!question] P11.49 · none
> ¿Cuál es el propósito y resultado del método `none(predicado)` en el procesamiento de listas?
> - a. Devuelve una copia de la lista sin los elementos que coincidan con el predicado.
> - b. Devuelve true si al menos un elemento cumple el predicado.
> - c. Devuelve true si ningún elemento de la colección cumple con la condición del predicado.
> - d. Sustituye por null los elementos que no satisfacen la condición.

> [!success]- Respuesta
>
> - c. ✅ Devuelve true si ningún elemento de la colección cumple con la condición del predicado.
>
> *Por qué:* `none(predicado)` es `true` si **ningún** elemento cumple la condición. [[11 - Colecciones#7. Procesamiento funcional de listas|Ver 7 · Procesamiento funcional de listas]]

> [!question] P11.50 · Claves y valores de un Map
> En la estructura de un `Map<K, V>`, ¿cuál de las siguientes propiedades sobre las claves (keys) y valores (values) es cierta?
> - a. Se permiten múltiples claves nulas asociadas a un mismo valor.
> - b. Las claves pueden duplicarse pero los valores deben ser únicos.
> - c. Tanto las claves como los valores deben ser estrictamente únicos.
> - d. Las claves son únicas y cada una se asigna a un solo valor, mientras que los valores sí pueden repetirse.

> [!success]- Respuesta
>
> - d. ✅ Las claves son únicas y cada una se asigna a un solo valor, mientras que los valores sí pueden repetirse.
>
> *Por qué:* las claves son únicas y cada una apunta a un solo valor; los valores sí se pueden repetir. [[11 - Colecciones#3. Creación de colecciones|Ver 3 · Creación de colecciones]]

---

## Esquema de repaso

| Tema | Preguntas | Lo que más se repite en el test |
| --- | --- | --- |
| [[#Tema 1 · Introducción a Kotlin\|1 · Introducción a Kotlin]] | 50 | `val`/`var`, inferencia, inicializar antes de leer, `readln()` + `toInt()` / `toIntOrNull()`, `split` + `map`, targets JVM/JS/Native |
| [[#Tema 2 · Jerarquía de tipos en Kotlin\|2 · Jerarquía de tipos en Kotlin]] | 50 | `Any?` raíz y `Nothing` fondo, sin conversiones implícitas, rangos `..` / `..<` / `downTo` / `step`, `IntArray` frente a `Array<Int>`, plantillas de `String` |
| [[#Tema 3 · Funciones en Kotlin\|3 · Funciones en Kotlin]] | 51 | `Unit` y `Nothing`, cuerpo de expresión, valores por defecto y argumentos con nombre, `vararg` + `*`, requisitos de `infix`, sobrecarga en compilación |
| [[#Tema 4 · Estructuras basicas de Kotlin\|4 · Estructuras basicas de Kotlin]] | 51 | `if` y `when` como expresión (exhaustivos), guardas de 2.2, `for` sobre rangos e iterables, `repeat`, `try` como expresión, `require` / `check` / `error` |
| [[#Tema 5 · Operaciones con tipos nullables en Kotlin\|5 · Operaciones con tipos nullables en Kotlin]] | 50 | *smart cast* (`val` o `var` local sin tocar), `?.`, `?:` con `return` / `throw`, `!!`, `requireNotNull` / `checkNotNull`, `as` / `as?` |
| [[#Tema 6 · POO en Kotlin I\|6 · POO en Kotlin I]] | 56 | constructores (primario, `init`, secundarios), propiedades y accesores, `field`, `open` / `override` / `final`, visibilidad, `object` y `companion` |
| [[#Tema 7 · POO en Kotlin II\|7 · POO en Kotlin II]] | 51 | `data class` (`copy`, `componentN`), desestructuración, `Pair` / `Triple`, `enum`, interfaces, `sealed` (when sin `else`), *value classes* |
| [[#Tema 8 · POO en Kotlin III\|8 · POO en Kotlin III]] | 50 | *top-level* (`ArchivoKt`), extensiones (estáticas, gana el miembro), operadores (`plus`, `contains`, `invoke`, `set`), delegación `by`, `lazy`, `Delegates.*` |
| [[#Tema 9 · Genéricos\|9 · Genéricos]] | 40 | sintaxis `fun <T>`, límites `T : X` y `where`, *type erasure* + `reified`, `out` = productor y covariante, `in` = consumidor y contravariante, invarianza de `MutableList` |
| [[#Tema 10 · Programación funcional en Kotlin\|10 · Programación funcional en Kotlin]] | 30 | tipos función e `invoke`, lambdas (`it`, `_`, *trailing lambda*), `fun interface` y SAM, `inline` / `noinline`, lambdas con receptor, `let` / `run` / `with` / `apply` / `also` |
| [[#Tema 11 · Colecciones en Kotlin\|11 · Colecciones en Kotlin]] | 50 | solo lectura frente a mutables, `+` / `-` crean listas nuevas, `in` → `contains`, `filter` / `map` / `flatMap` / `take` / `drop`, secuencias perezosas y operación terminal |

## Relaciones

- [[Tests Android]]: el volcado original de los cuestionarios del aula.
- [[01 - Introduccion a Kotlin]]: apuntes del Tema 1.
- [[02 - Jerarquia de tipos]]: apuntes del Tema 2.
- [[03 - Funciones]]: apuntes del Tema 3.
- [[04 - Estructuras básicas]]: apuntes del Tema 4.
- [[05 - Operaciones con tipos nullables]]: apuntes del Tema 5.
- [[06 - POO I]]: apuntes del Tema 6.
- [[07 - POO II]]: apuntes del Tema 7.
- [[08 - POO III]]: apuntes del Tema 8.
- [[09 - Genéricos]]: apuntes del Tema 9.
- [[10 - Programación funcional]]: apuntes del Tema 10.
- [[11 - Colecciones]]: apuntes del Tema 11.
- [[DAM/Programacion_Multimedia_y_Dispositivos_Moviles/Indice|Índice de PMDM]]

## Para repasar

- [ ] Tema 1 · Introducción a Kotlin (50 preguntas)
- [ ] Tema 2 · Jerarquía de tipos en Kotlin (50 preguntas)
- [ ] Tema 3 · Funciones en Kotlin (51 preguntas)
- [ ] Tema 4 · Estructuras basicas de Kotlin (51 preguntas)
- [ ] Tema 5 · Operaciones con tipos nullables en Kotlin (50 preguntas)
- [ ] Tema 6 · POO en Kotlin I (56 preguntas)
- [ ] Tema 7 · POO en Kotlin II (51 preguntas)
- [ ] Tema 8 · POO en Kotlin III (50 preguntas)
- [ ] Tema 9 · Genéricos (40 preguntas)
- [ ] Tema 10 · Programación funcional en Kotlin (30 preguntas)
- [ ] Tema 11 · Colecciones en Kotlin (50 preguntas)
- [ ] Repasar en los apuntes los apartados de las preguntas falladas
