---
asignatura: PMDM
tema: 1-11
tipo: guia
estado: completo
fecha: 2026-11-28
tags:
  - DAM/guia
  - DAM/pmdm/kotlin
---

# Resumen test Kotlin · Temas 1-11

> [!info] Alcance
> Resumen de la **teoría de Kotlin** (temas 1-11) para la parte **tipo test** del examen de Programación Móvil del **3 de diciembre**. Está hecho a partir de los apuntes de cada tema y de lo que preguntan los **529 tests del aula**: solo entra lo que cae en el test, contado con las frases que el test da por buenas.
>
> 🧭 Para practicar: [[Cuestionarios Kotlin temas 1-11]] (las 529 preguntas con la respuesta plegada) · [[DAM/Programacion_Multimedia_y_Dispositivos_Moviles/Indice|Volver al índice de PMDM]]

> [!tip] Cómo usar este resumen
> 1. Lee un tema: la tabla de ideas clave y, sobre todo, el callout **⚠️ Trampas del test**, que son las preguntas que más se repiten.
> 2. Haz las preguntas de ese tema en los [[Cuestionarios Kotlin temas 1-11|Cuestionarios]].
> 3. Si fallas una, abre el **🔗 Fuente** del tema y lee el apartado del apunte.
> 4. El día antes, repasa solo la [[#Chuleta final]] y marca el [[#Para repasar]].

## Índice

- [[#Tema 1 · Introducción a Kotlin]]
- [[#Tema 2 · Jerarquía de tipos]]
- [[#Tema 3 · Funciones]]
- [[#Tema 4 · Estructuras básicas]]
- [[#Tema 5 · Operaciones con tipos nullables]]
- [[#Tema 6 · POO I]]
- [[#Tema 7 · POO II]]
- [[#Tema 8 · POO III]]
- [[#Tema 9 · Genéricos]]
- [[#Tema 10 · Programación funcional]]
- [[#Tema 11 · Colecciones]]
- [[#Chuleta final]]

---

## Tema 1 · Introducción a Kotlin

| Concepto | Lo que dice el test |
| --- | --- |
| Qué es | Propósito general, **código abierto**, **estáticamente tipado**, multiplataforma y multiparadigma (**estructurada + POO + funcional**). |
| Quién lo gobierna | Creado por JetBrains; hoy lo protege la **Kotlin Foundation**. Los cambios se discuten en **KEEP** (propuestas abiertas a la comunidad). |
| Targets | **Kotlin/JVM** (bytecode), **Kotlin/JS** (JavaScript) y **Kotlin/Native** (código máquina, **sin JVM**). No genera código para GPU. |
| Interoperabilidad | Se mezclan archivos Java y Kotlin en el mismo proyecto (**migración progresiva**). Cualquier biblioteca Java vale en Kotlin/JVM. Lo único que Java no puede usar bien: las **suspend functions**. El compilador tiene un **10 %** de Java. |
| Dónde se usa | Android (estándar), backend con **Spring**, multiplataforma, interfaces con **Jetpack Compose**. |
| IDEs | IntelliJ IDEA, Android Studio y el **Kotlin Playground** online. **Xcode no**. Ver el Java equivalente: *Tools → Kotlin → Show Kotlin Bytecode → Decompile*. |
| `main` | Función **de nivel superior**, fuera de cualquier clase. Firmas válidas: `fun main()` y `fun main(args: Array<String>)`. |
| Salida | `print()` no salta de línea; `println()` sí; `println()` sin nada imprime solo un salto. |
| Entrada | `readln()` (lanza excepción si no hay entrada) · `readlnOrNull()` (devuelve `null`). |
| Conversión | `toInt()`, `toDouble()` → excepción `NumberFormatException` si no se puede (`"abc".toInt()`). `toIntOrNull()`, `toDoubleOrNull()` → `null`. |
| Varios valores | `readln().split(' ').map { it.toInt() }`: `split` corta por espacios y `map` convierte cada trozo a `Int`. |

**Variables**

```kotlin
val answer: Int = 42   // val = referencia inmutable (como final en Java)
var name = "Ana"       // var = mutable; tipo inferido: String
name = "Luis"          // ✔ var se puede reasignar
// name = 5            // ✘ error: el tipo es estático (String)
val x: Int
if (cond) x = 1 else x = 2   // ✔ val sin valor en su línea si se asigna en TODAS las ramas
val languages = mutableListOf("Java")
languages.add("Kotlin")      // ✔ val protege la referencia, no el objeto
```

> [!warning] ⚠️ Trampas del test
> - Reasignar un `val` → **error de compilación** (no de ejecución).
> - Las variables **no** se inicializan a `null` solas: hay que darles valor **antes de leerlas**, o error de compilación. El compilador lo comprueba con un **análisis de flujo**.
> - Omitir el tipo solo cuando es **obvio** por el valor inicial. Regla de estilo: **preferir `val`**.
> - El `;` solo hace falta para **varias sentencias en la misma línea** (compila, pero no se recomienda).
> - «Kotlin/Native compila a bytecode para la JVM» es **falso**.

> [!example]- 🔗 Fuente
> [[01 - Introduccion a Kotlin#1. El lenguaje Kotlin|1 · El lenguaje Kotlin]] · [[01 - Introduccion a Kotlin#2. IDEs|2 · IDEs]] · [[01 - Introduccion a Kotlin#3. La función main()|3 · main()]] · [[01 - Introduccion a Kotlin#5. Variables|5 · Variables]] · [[01 - Introduccion a Kotlin#6. Entrada desde consola|6 · Entrada desde consola]]

---

## Tema 2 · Jerarquía de tipos

| Concepto | Lo que dice el test |
| --- | --- |
| Todo es objeto | En Kotlin todos los tipos son referenciales, pero `Int` se compila a `int` de la JVM **siempre que puede**. Hay **boxing** cuando es `Int?` (nullable), se usa en genéricos o se asigna a `Any`. |
| Numéricos | `Byte`, `Short`, `Int`, `Long`, `Float`, `Double` heredan de **`Number`**. `Double` = **8 bytes**. Sufijos: `L` (Long), `f`/`F` (Float). Un literal que no cabe en `Int` es `Long`. |
| Sin conversiones implícitas | Un `Int` **no** es subtipo de `Long`: se convierte con `toLong()`… `1L + 3` funciona porque `Long` tiene sobrecargado `plus(Int)` y da `Long`. |
| Precisión ilimitada | `BigInteger` (enteros) y `BigDecimal` (decimales). |
| `Char` | 2 bytes, UTF-16, **no es un número**: `'A'.code` da `65`. |
| `Boolean` | No se mezcla con enteros (`if (1)` → error). `&&` / `\|\|` cortocircuitan; `and` / `or` evalúan siempre los dos lados. |
| Rangos | `1..3` cerrado (`rangeTo`, crea `IntRange`) · `1..<3` abierto por la derecha (`rangeUntil`, `OpenEndRange`) · `4 downTo 0 step 2` · `x in r` → `r.contains(x)`. En rangos de `Double` hace falta `step` (no hay «siguiente número» en los reales). |
| Strings | Inmutables. Raw strings `"""…"""`: **no** interpretan `\n` ni `\t`. Un `$` literal en raw string: `${'$'}` (o `$$"""…"""` desde Kotlin 2.2). Plantillas `$var` y `${expr}`. Un String constante se guarda como un único literal en el *string pool*. |
| `1 + "abc"` | **Error**: `Int` no tiene `plus(String)`. Al revés (`"abc" + 1`) sí compila. |
| Tipo ≠ clase | Una clase da **al menos dos tipos** (`User` y `User?`). `String` es **subtipo** de `String?` (Liskov). |
| Nullables | Un `String?` no deja llamar a sus métodos sin comprobar antes el `null`. |
| `Any` / `Any?` | `Any` = raíz de los no nullables, solo tiene `equals()`, `hashCode()` y `toString()`. **`Any?` es la raíz absoluta**. En genéricos, `T` equivale a `T : Any?`; para no nullable, `T : Any`. |
| `==` / `===` | `a == b` se traduce a `a?.equals(b) ?: (b === null)`. `===` compara referencias. |
| `is` | Sustituye a `instanceof` y vale para expresiones de cualquier tipo. |

**Arrays**

| Forma | Qué hace |
| --- | --- |
| `arrayOf(1, 2)` · `Array(5) { it * 2 }` | Constructor `Array(size: Int, init: (Int) -> T)`. |
| `arrayOfNulls<String>(3)` | Array de `null` del tamaño dado. |
| `copyOf()` · `copyOf(n)` · `copyOf(n) { … }` | Copia. Si `n` es mayor, rellena con `null`, o con la lambda **solo en las posiciones nuevas**. |
| `IntArray`, `DoubleArray`… | Se compilan a `int[]` primitivo (**sin boxing**). `toIntArray()` convierte. |

> [!warning] ⚠️ Trampas del test
> - Los arrays tienen **tamaño fijo** desde su creación.
> - `Array<T>` es **invariante**: `Array<Dog>` **no** es subtipo de `Array<Animal>`.
> - `IntArray` y `Array<Int>` **no** tienen relación de herencia (solo métodos parecidos).
> - `StringBuilder` en Kotlin/JVM es `java.lang.StringBuilder`.

> [!example]- 🔗 Fuente
> [[02 - Jerarquia de tipos#2. Tipos numéricos|2 · Tipos numéricos]] · [[02 - Jerarquia de tipos#3. Caracteres|3 · Caracteres]] · [[02 - Jerarquia de tipos#4. Rangos y progresiones|4 · Rangos]] · [[02 - Jerarquia de tipos#5. Booleanos|5 · Booleanos]] · [[02 - Jerarquia de tipos#6. Strings|6 · Strings]] · [[02 - Jerarquia de tipos#7. Tipo vs. clase|7 · Tipo vs. clase]] · [[02 - Jerarquia de tipos#8. Tipos nullables|8 · Nullables]] · [[02 - Jerarquia de tipos#9. Los tipos Any y Any?|9 · Any y Any?]] · [[02 - Jerarquia de tipos#10. Arrays|10 · Arrays]] · [[02 - Jerarquia de tipos#11. Comprobación de tipo|11 · Comprobación de tipo]]

---

## Tema 3 · Funciones

| Concepto | Lo que dice el test |
| --- | --- |
| Parámetros | Son **inmutables** (como `val`): reasignarlos → error. Poner `val`/`var` en un parámetro → error. |
| Nombres raros | Entre *backticks*: ``fun `suma dos números`()`` (se usa en tests). Si hay muchos parámetros: **uno por línea**, y el `)` y el tipo de retorno en líneas aparte. |
| *Trailing comma* | Coma tras el último parámetro, válida desde **Kotlin 1.4**. Ventaja: los *diffs* de Git cambian menos líneas. |
| `Unit` | Retorno por defecto. Es una **clase real con una sola instancia** (*singleton*) que hereda de `Any`; `void` es solo una palabra reservada. Se llama «Unit» porque tiene una única instancia. Un `return` sin valor devuelve `Unit`. |
| `Nothing` | Tipo **sin valores**, **subtipo de todos** los tipos no nullables. Lo devuelven `throw`, `return`, `error()` y los bucles infinitos: funciones que **nunca terminan bien**. Por eso `x ?: throw …` encaja con cualquier tipo. |
| `Nothing?` | El tipo de `null`; subtipo de todos los nullables. |
| Expresión única | `fun doble(x: Int) = x * 2`: sin llaves ni `return`, con `=`, retorno **inferido**. Con cuerpo de bloque el tipo de retorno es **obligatorio** (salvo `Unit`). `fun f() = error("…")` compila con tipo `Nothing`. |
| Sobrecarga | La firma = **nombre + número + tipos** de parámetros (el retorno no cuenta). Se resuelve **en compilación** (ligadura estática → polimorfismo estático). Si dos versiones encajan igual → error por llamada **ambigua**. |
| Valores por defecto | Se evalúan **en cada llamada** que los omite (a diferencia de Python, es seguro usar mutables). Un parámetro puede usar uno **anterior**. Buena práctica: **obligatorios primero, opcionales al final**. Si un opcional va antes de uno obligatorio, para omitirlo hay que usar argumentos **con nombre**. |
| Con nombre | Se pueden mezclar con posicionales si los posicionales **respetan el orden**. No valen con funciones Java (su bytecode no siempre guarda los nombres). Riesgo: si renombras el parámetro, se rompen las llamadas. |
| `vararg` | **Uno solo** por función. Dentro es un **`Array`**. Si no es el último, lo que va detrás se pasa con nombre (o fuera de paréntesis si es lambda). Lo ideal: último, o **penúltimo** con la lambda al final. |
| *Spread* `*` | Descompone un array en elementos: `sum(*numeros)`. Con una `List` → error: antes `*lista.toTypedArray()`. |
| `infix` | Método miembro o de extensión, **un único parámetro**, sin `vararg` ni valor por defecto. Necesita **receptor**: dentro de la clase, `this mifun x`. Precedencia: **menor que la aritmética, mayor que `&&` y `\|\|`**. |

> [!warning] ⚠️ Trampas del test
> - Cuándo se puede omitir el tipo de retorno: **expresión única** o retorno **`Unit`**.
> - Una rama sin valor (p. ej. un `println`) da `Unit`.
> - `throw` y `return` son **expresiones** de tipo `Nothing`.

> [!example]- 🔗 Fuente
> [[03 - Funciones#1. Definición de funciones|1 · Definición]] · [[03 - Funciones#2. Trailing comma|2 · Trailing comma]] · [[03 - Funciones#3. El tipo Unit|3 · Unit]] · [[03 - Funciones#4. Los tipos Nothing y Nothing?|4 · Nothing]] · [[03 - Funciones#5. Funciones cuyo cuerpo es una única expresión|5 · Expresión única]] · [[03 - Funciones#6. Sobrecarga de funciones|6 · Sobrecarga]] · [[03 - Funciones#7. Argumentos por defecto|7 · Por defecto]] · [[03 - Funciones#8. Argumentos con nombre|8 · Con nombre]] · [[03 - Funciones#9. varargs|9 · varargs]] · [[03 - Funciones#10. Spread operator|10 · Spread]] · [[03 - Funciones#11. Notación infija (infix)|11 · infix]]

---

## Tema 4 · Estructuras básicas

| Concepto | Lo que dice el test |
| --- | --- |
| `if` expresión | Devuelve un valor → **no hay operador ternario**. Como expresión **exige `else`**; como sentencia, no. Si las ramas dan tipos distintos (`Int` y `String`), el tipo es `Any`. |
| Valor de un bloque | El de su **última expresión**. |
| `when` | Sustituye a los `if-else-if` largos (más legible). Sin sujeto: evalúa las condiciones **en orden** y ejecuta solo la **primera verdadera**. Con sujeto: valores separados por **coma**, `in rango`, `!in`, `is Tipo` (con **smart cast** dentro de la rama) y expresiones evaluadas en ejecución. `else` = el `default` de Java. |
| Exhaustivo | `when` **expresión** (asignado a una variable) → exhaustivo o con `else`. `when` **sentencia** solo tiene que serlo si el sujeto es `Boolean`, `enum` o **sealed**. |
| Guardas | `is Gato if gato.edad > 2 -> …`. El smart cast de la condición principal sirve en la guarda. Se combinan con `&&`/`\|\|` (mejor con paréntesis). No valen con **varias condiciones separadas por coma**. `else if` en `when` = una guarda que se mira si no casó ninguna rama. |
| `for` | Solo `for (x in …)` (no hay `for` estilo C). Se puede iterar lo que tenga `iterator()` (normalmente `Iterable<T>`). `6 downTo 0 step 2` → 6, 4, 2, 0. `1..10` incluye el 10; `1 until 10` no. `for (i in lista.indices)` · `for ((i, v) in lista.withIndex())` · en un `Map` cada vuelta es un `Map.Entry` → `(key, value)`. |
| `repeat(n)` | Repite `n` veces; el índice **empieza en 0**; `repeat(0)` no ejecuta nada. |
| `forEachIndexed` | Su lambda recibe **índice y elemento** (`forEach`, solo el elemento). |
| `do-while` | Un `val` declarado en el `do` **se ve en la condición** del `while`. `break` / `continue` como en Java. |
| Excepciones | **No hay *checked exceptions***: nunca es obligatorio capturar. `try` es una expresión: vale lo último del `try` o del `catch`. `finally` se ejecuta **siempre** (incluso con `return`). Si no se captura, se propaga y no se asigna nada. |
| Validación | `require(cond)` → `IllegalArgumentException` (argumentos) · `check(cond)` → `IllegalStateException` (estado) · `error(msg)` → lanza y devuelve `Nothing` · `requireNotNull(x)` → `IllegalArgumentException` con mensaje claro (mejor que `!!`). |

> [!warning] ⚠️ Trampas del test
> - «¿Por qué hace falta el `else`?» → porque el `when`/`if` se usa como **expresión** (se asigna a una variable).
> - En `for (i in 1..3)`, `i` es `Int`.
> - `x ?: error("…")` compila en una función que devuelve `Int` porque `error()` es `Nothing`.

> [!example]- 🔗 Fuente
> [[04 - Estructuras básicas#1. La estructura `if`|1 · if]] · [[04 - Estructuras básicas#3. `when` con sujeto|3 · when con sujeto]] · [[04 - Estructuras básicas#4. `when` como expresión|4 · when expresión]] · [[04 - Estructuras básicas#5. Condiciones de guarda en `when`|5 · Guardas]] · [[04 - Estructuras básicas#6. Bucles `for` y `repeat`|6 · for y repeat]] · [[04 - Estructuras básicas#7. Bucles `while`, `break` y `continue`|7 · while]] · [[04 - Estructuras básicas#8. Excepciones|8 · Excepciones]]

---

## Tema 5 · Operaciones con tipos nullables

| Operador | Ejemplo | Qué hace | Tipo resultado |
| --- | --- | --- | --- |
| Smart cast | `if (s != null) s.length` | Tras comprobar, trata `s` como no nullable. | `Int` |
| Llamada segura `?.` | `s?.length` | Si `s` es `null`, da `null` (sin excepción). | `Int?` |
| Encadenada | `person?.department?.name` | Si uno es `null`, para y da `null`. | `String?` |
| Elvis `?:` | `s ?: "x"` | Usa la izquierda si no es `null`; si no, **evalúa** la derecha. | `String` |
| Aserción `!!` | `s!!.length` | Fuerza no nullable; `NullPointerException` si es `null`. | `Int` |
| Cast `as` | `x as String` | Si no es del tipo → `ClassCastException`. | `String` |
| Cast seguro `as?` | `x as? String` | Si no es del tipo → `null`. | `String?` |

- **Smart cast** solo funciona si la variable es **estable**: `val`, o `var` **local** que no se modifica tras comprobarla (*effectively final*). En un `var` **de clase no** (otro hilo podría cambiarla). Funciona a la derecha de `&&` (si la izquierda es `x != null`) y de `||` (si la izquierda es `x == null`).
- **`?.` a la izquierda del `=`**: `person?.name = calcular()` → si `person` es `null`, **no se evalúa** ni la derecha ni la asignación.
- `obj?.reset()` (con `reset(): Unit`) da `Unit?`. Para llamar a una función normal con un nullable: `message?.let { print(it) }`.
- **Elvis**: tiene **menos precedencia** que la aritmética → usa paréntesis: `(x ?: 0) + y`. En `a ?: b ?: c` se usa el valor por defecto solo si **los tres** son `null`. `?: return` y `?: throw` valen porque son `Nothing`. `T` combinado con `Nothing` da `T`.
- **`!!`** («*bang bang*», por los dos «disparos»): **evitarlo**; mejor `?.`, `?:`, `requireNotNull()` (→ `IllegalArgumentException`) o `checkNotNull()` (→ `IllegalStateException`); las dos reciben un `T?` y admiten una lambda con el mensaje. Una NPE puede venir de **código Java sin `@Nullable`/`@NonNull`**.
- **Casts con null**: `null as String` → excepción · `null as String?` → `null` · `null as? String` → `null` de tipo `String?`. *Up-cast* = usar un subtipo como su supertipo (implícito).
- Patrón típico de `equals`: `val p = other as? Person ?: return false`.

> [!warning] ⚠️ Trampas del test
> - `?.` abusado puede crear **errores silenciosos** (esconde nulos que habría que tratar).
> - `if (x != null) x else 0` y `x ?: 0` dan lo mismo: Elvis solo es más corto e idiomático.
> - `val n = s?.length ?: 0` → `Int` (no nullable).

> [!example]- 🔗 Fuente
> [[05 - Operaciones con tipos nullables#1. Smart cast hacia tipos no nullables|1 · Smart cast]] · [[05 - Operaciones con tipos nullables#2. Operador de llamada segura `?.`|2 · ?.]] · [[05 - Operaciones con tipos nullables#3. Operador Elvis `?:`|3 · Elvis]] · [[05 - Operaciones con tipos nullables#4. Operador de aserción no nula `!!`|4 · !!]] · [[05 - Operaciones con tipos nullables#5. Operadores de cast `as` y `as?`|5 · as y as?]]

---

## Tema 6 · POO I

```kotlin
open class Person(val name: String, age: Int) {   // name = propiedad · age = solo parámetro
    var age = age                                  // inicializador: se ejecuta una vez, en su orden
        private set                                // setter igual o MÁS restrictivo que la propiedad
    val isAdult get() = age >= 18                  // propiedad calculada: sin backing field
    init { require(age >= 0) }                     // lógica del primario va en init
    constructor(name: String) : this(name, 0)      // secundario: delega en el primario con this()
    open fun greet() = "Hola, $name"
}
class Student(name: String) : Person(name, 18) {  // llama al constructor del padre tras los :
    override fun greet() = "Soy alumno"            // override obligatorio; sigue siendo open
}
```

| Concepto | Lo que dice el test |
| --- | --- |
| Instanciar | **No hay `new`**: `Person("Ana", 20)`. Clase sin constructor → el compilador crea uno **público sin parámetros** (si no es abstracta). Si todos los parámetros tienen valor por defecto, también genera uno **sin parámetros** en el bytecode. |
| Primario | Va en la **cabecera**: no tiene cuerpo (la lógica, en `init` o inicializadores). La palabra `constructor` solo es obligatoria con **anotaciones o visibilidad**: `class P @Inject constructor()` · `protected constructor` → solo la clase y sus hijas. |
| Orden | Se asignan los argumentos del primario → inicializadores e `init` **en el orden en que están escritos** → cuerpo del **secundario**. Con herencia: **primero la superclase**, luego la derivada. |
| Secundario | Debe delegar en el primario (`this(...)`). Sus parámetros **no** llevan `val`/`var`. |
| Propiedad | **Campo privado de respaldo (*backing field*) + getter (+ setter si es `var`)**. `val` → solo getter. `obj.name` llama al getter. Sin inicializar → error de compilación. |
| `field` | Dentro del accesor se usa `field`. Si usas el **nombre de la propiedad** dentro de su getter/setter → recursión infinita → `StackOverflowError`. No hay *backing field* si los accesores propios no usan `field`. |
| Valor inicial | El del constructor va **directo al campo**, **sin pasar por el setter**. |
| Getter | Misma visibilidad que la propiedad. Sin efectos secundarios ni cálculos caros (posible, pero desaconsejado). En Java, `isMarried` se ve como `isMarried()`. |
| *Backing property* vs *explicit backing field* | La primera usa **dos propiedades** (`_items` privada y `items` pública). La segunda una sola: pública de solo lectura con campo interno mutable. |
| Herencia | Clases **`final` por defecto**: la base necesita `open`, y el método también. **Una sola** superclase. `override` **obligatorio** y sigue siendo `open` (ciérralo con `final override`). Al sobrescribir, visibilidad **igual o mayor**. Raíz: `Any` (solo `equals`, `hashCode`, `toString`; sin `wait`/`notify`). |
| Anidada / `inner` | Sin modificador = anidada «estática» (no ve la externa): `Outer.Nested()`. Con `inner` guarda referencia a la externa: `this@Outer`. |
| Visibilidad | Por defecto **`public`**. `private` (en top-level: **solo ese archivo**) · `protected` (clase y subclases) · `internal` (**mismo módulo**). |
| `object` | **Singleton**; se crea **perezosamente** la primera vez que se usa. |
| `companion object` | **Uno por clase**; nombre por defecto `Companion`. Puede heredar e implementar interfaces. Frente a una función *top-level*: va asociado a la clase y **ve sus `private`**. Kotlin no tiene `static`: usa *top-level* y *companion*. |

> [!warning] ⚠️ Trampas del test
> - `class P(firstName: String)` → **parámetro** (solo existe al construir). `class P(val firstName: String)` → **propiedad**. Ventaja: menos *boilerplate*.
> - Un accesor propio va en el **cuerpo** de la clase, no en el primario.
> - Heredar de una clase sin `open` → error, porque es `final`.

> [!example]- 🔗 Fuente
> [[06 - POO I#2. Constructor primario y bloques de inicialización|2 · Primario e init]] · [[06 - POO I#4. Constructores secundarios|4 · Secundarios]] · [[06 - POO I#5. Propiedades|5 · Propiedades]] · [[06 - POO I#8. Campo de respaldo|8 · Backing field]] · [[06 - POO I#9. Campos de respaldo explícitos|9 · Explicit backing field]] · [[06 - POO I#10. Propiedades de respaldo|10 · Backing property]] · [[06 - POO I#11. Herencia|11 · Herencia]] · [[06 - POO I#12. Sobrescribir métodos y propiedades|12 · override]] · [[06 - POO I#14. Clases internas|14 · inner]] · [[06 - POO I#15. Modificadores de visibilidad|15 · Visibilidad]] · [[06 - POO I#16. Declaraciones de objetos|16 · object]] · [[06 - POO I#17. Objetos compañeros|17 · companion]]

---

## Tema 7 · POO II

| Concepto | Lo que dice el test |
| --- | --- |
| `data class` | Genera `equals`, `hashCode`, `toString`, **`copy()`** y **`componentN()`** (el `record` de Java no tiene `copy` ni `componentN`). El primario necesita **al menos un parámetro**, todos con `val`/`var`. **No** puede ser `open`, `abstract`, `sealed` ni `inner`. Las propiedades del **cuerpo** no cuentan en lo generado. Si escribes tu `toString`, se respeta; `copy` y `componentN` **no** se pueden escribir a mano. |
| `copy()` | Nuevo objeto igual cambiando solo lo que indiques: `p.copy(age = 30)`. |
| Desestructuración | `val (a, b) = persona` → por **posición** con `component1()`, `component2()`. Ignorar uno: `_`. Clase normal → error salvo que declares `operator fun component1()`. |
| `Pair` / `Triple` | `Pair<A, B>` (`first`, `second`), `Triple` (`first`, `second`, `third`). Se crea con el infijo `to`: `"clave" to 100`. En una API pública mejor una data class (`first`/`second` no dicen nada). |
| `data object` | Como `object` pero con un `toString()` que da su nombre: `data object UnknownState`. |
| Abstractas | No se instancian. Son `open` implícitamente y sus miembros `abstract` también. |
| `enum class` | Si tiene miembros, `;` tras la última constante. `Color.entries` (o `values()`). Un método `abstract` obliga a cada constante a implementarlo. Pueden implementar interfaces (también *sealed*), para todas o por constante. |
| Interfaces | Métodos abstractos si no tienen cuerpo, o con implementación por defecto. Propiedades **sin estado** (sin *backing field*); `val x get() = 10` vale. `override` obligatorio: `class Person(override val name: String) : Named`. |
| Objeto anónimo | `object : ActionListener { … }`. De una clase, con paréntesis (constructor): `object : MouseAdapter() { … }`. |
| `sealed class` | Restringe la **jerarquía**: subclases en el **mismo paquete y módulo**. Constructor **`protected`** por defecto. Las subclases pueden ser `class`, `data class`, `object`, `abstract`, `open` u otra `sealed`. Si tiene estado común → sealed class. `when` **sin `else`** porque el compilador conoce todas las subclases. |
| sealed vs enum | `enum` limita el **número de instancias**; `sealed` limita la **herencia**. |
| `sealed interface` | Una clase puede implementar **varias** (dos sealed classes no, porque no hay herencia múltiple). |
| `value class` | `@JvmInline value class Password(val value: String)`: **una sola propiedad `val`**. Seguridad de tipos **sin el coste** de un objeto en el *heap*; `typealias`, en cambio, no crea tipo nuevo. Sin propiedades con *backing field*; `===` **prohibido**; `init` se ejecuta en un método estático factoría; con `operator` se opera sin `.value`. |

```kotlin
sealed interface Response
data class Success(val data: String) : Response
data class Error(val msg: String) : Response
fun show(r: Response) = when (r) {       // sin else: exhaustivo
    is Success -> r.data                 // smart cast
    is Error -> r.msg
}
```

> [!warning] ⚠️ Trampas del test
> - Un `object` dentro de un `when` se compara **directamente** (`Post.Headline ->`), no con `is`.
> - Una subclase de una sealed con varios constructores tiene que llamar **explícitamente** a uno.

> [!example]- 🔗 Fuente
> [[07 - POO II#Data class|Data class]] · [[07 - POO II#Desestructuración|Desestructuración]] · [[07 - POO II#Pair y Triple|Pair y Triple]] · [[07 - POO II#Data object declarations|data object]] · [[07 - POO II#Clases abstractas|Abstractas]] · [[07 - POO II#Enumeraciones|Enumeraciones]] · [[07 - POO II#Interfaces|Interfaces]] · [[07 - POO II#Anonymous object expression|Objeto anónimo]] · [[07 - POO II#Sealed classes|Sealed classes]] · [[07 - POO II#Sealed class vs enum|Sealed vs enum]] · [[07 - POO II#Sealed interfaces|Sealed interfaces]] · [[07 - POO II#Inline value classes|Value classes]]

---

## Tema 8 · POO III

| Concepto | Lo que dice el test |
| --- | --- |
| *Top-level* | En la JVM es un **método estático** de una clase `NombreArchivoKt` (`UtilsKt.greet()` desde Java). Cambiar el nombre: `@file:JvmName("Nuevo")`. `private` → solo el mismo archivo. Las propiedades *top-level* **se inicializan al declararlas**. |
| `const val` | Constante de compilación: solo primitivos o `String`, *top-level* o en un `object`. |
| `lateinit` | `var` no nullable y **no primitiva**. |
| Extensiones | `fun String.lastChar() = this[length - 1]` (`this` = receptor). En bytecode: método **estático** con el receptor como primer parámetro. Se resuelven **estáticamente** (por el tipo **declarado**). Si hay un **miembro** con la misma firma, **gana el miembro**. Se puede extender un nullable (`fun String?.x()`) y llamar con `.`; y un companion: `fun Widget.Companion.f()`. |
| Propiedad de extensión | `val <T> List<T>.lastPosition: Int get() = size - 1`. **Sin backing field** → sin inicializador y sin `field` (error). |
| Operadores | Se marcan con **`operator`**. `a + b` → `a.plus(b)` · `!a` → `a.not()` · `a in b` → `b.contains(a)` · `a..<b` → `a.rangeUntil(b)` · `a()` → `a.invoke()` · `a[i] = b` → `a.set(i, b)` · `a += b` → `plusAssign`, o si no existe `a = a.plus(b)` · `inc()` devuelve un objeto **nuevo** · `iterator()` para el `for`. Se llama sobre el **operando de la izquierda**: `3 + point` falla si `Int` no tiene `plus(Point)`. |
| Delegar interfaz | `class Goblin : Creature by GenericCreature()` (con **`by`** tras la interfaz). Si sobrescribes un método, se usa el tuyo. Si dos delegados tienen el mismo método → error: hay que sobrescribirlo. |
| Delegar propiedad | `var p: String by Delegado()`. El delegado necesita `operator fun getValue(thisRef: Any?, property: KProperty<*>)` (y `setValue(thisRef, property, value)` si es `var`; si falta `getValue` → error). Interfaces: `ReadOnlyProperty` / `ReadWriteProperty<R, T>`. `KProperty` da metadatos (nombre…). `provideDelegate` controla la creación del delegado. Alias de otra propiedad: `var newName by ::oldName`. |
| `lazy` | Solo `val`. Se calcula en la **primera lectura**. *Thread-safe* por defecto; `LazyThreadSafetyMode.NONE` quita la sincronización (más rápido en un solo hilo). |
| `Delegates.notNull()` | Como `lateinit` pero **sirve con primitivos**; leído sin valor → `IllegalStateException`. |
| `observable` | Lambda `(property, oldValue, newValue)` que salta **después** de guardar el valor. |
| `vetoable` | Lambda que devuelve `Boolean` **antes** de asignar; con `false` se queda el valor anterior (sin excepción). |

> [!warning] ⚠️ Trampas del test
> - `==` → `a?.equals(b) ?: (b === null)` (igualdad estructural) · `===` → misma referencia.
> - En `operator fun plus(other: Double)`, el tipo del parámetro es el del operando de la derecha.

> [!example]- 🔗 Fuente
> [[08 - POO III#1. Top-level functions|1 · Top-level]] · [[08 - POO III#3. Constantes conocidas en tiempo de compilación|3 · const]] · [[08 - POO III#4. lateinit|4 · lateinit]] · [[08 - POO III#5. Extension functions|5 · Extensiones]] · [[08 - POO III#6. Extension properties|6 · Propiedades de extensión]] · [[08 - POO III#7. Sobrecarga de operadores|7 · Operadores]] · [[08 - POO III#8. Delegación de implementación de interfaces|8 · Delegar interfaz]] · [[08 - POO III#9. Property delegation|9 · Delegar propiedad]] · [[08 - POO III#11. Inicialización perezosa con lazy|11 · lazy]] · [[08 - POO III#13. Otros delegados predefinidos|13 · Delegates]]

---

## Tema 9 · Genéricos

| Concepto | Lo que dice el test |
| --- | --- |
| Para qué | Código para varios tipos **con seguridad de tipos y sin casts** = **polimorfismo paramétrico**. |
| Sintaxis | `fun <T> myFunction(input: T)` · `class Box<T>(var value: T)`. El tipo se puede **inferir** de los argumentos. **No hay *raw types***: siempre `List<String>`. |
| Sin restricción | Límite por defecto `Any?` → solo puedes usar `toString`, `equals`, `hashCode`. |
| Restricción | `fun <T : Comparable<T>> maxOf(a: T, b: T)`: deja usar los métodos del límite. Varias con `where T : Animal, T : GoodTempered` (hay que cumplir **todas**). |
| Nulos | `T?` admite `null` sea cual sea `T`. `T & Any` = versión **no nullable** de `T`. |
| Herencia | Los parámetros de tipo de la hija y del padre son **independientes** aunque se llamen igual. |
| *Type erasure* | En ejecución se pierde `T`: `x is T` y `T()` → **error**. Solución: `inline fun <reified T>`. |
| Invarianza | **Por defecto**. `Box<Dog>` no es ni subtipo ni supertipo de `Box<Animal>`. Produce **y** consume (p. ej. `MutableList`). |
| Covarianza `out` | Si A ⊂ B, entonces `I<A>` ⊂ `I<B>`. **Productor**: `T` solo en **salidas** (retornos, `get(): T`). Ej.: `List<out T>`, `Iterator<out T>`, `class Container<out T>(val value: T)`. Un `var` público o `add(item: T)` → error (posición `in`). |
| Contravarianza `in` | Si A ⊂ B, entonces `I<B>` ⊂ `I<A>` (se **invierte**). **Consumidor**: `T` solo en **entradas** (parámetros). Ej.: `Comparator<in T>`. |
| Dónde va | En clases e interfaces parametrizadas (y funciones *top-level*). |
| `@UnsafeVariance` | Deja usar un tipo `out` como entrada cuando es seguro (`contains` en `List`). |

> [!tip] Regla para no liarse
> **out = sale = productor = covariante** · **in = entra = consumidor = contravariante** · **invariante = entra y sale**.

> [!example]- 🔗 Fuente
> [[09 - Genéricos#1. Introducción a los genéricos|1 · Introducción]] · [[09 - Genéricos#2. Funciones parametrizadas|2 · Funciones]] · [[09 - Genéricos#4. Genéricos y tipos nullables|4 · Nullables]] · [[09 - Genéricos#5. Parámetros de tipo y herencia|5 · Herencia]] · [[09 - Genéricos#6. Type erasure (borrado de tipo)|6 · Type erasure]] · [[09 - Genéricos#7. Restricciones en los parámetros de tipo|7 · Restricciones]] · [[09 - Genéricos#9. Varianza (invarianza, covarianza y contravarianza)|9 · Varianza]]

---

## Tema 10 · Programación funcional

| Concepto | Lo que dice el test |
| --- | --- |
| Funciones de primera clase | Se guardan en variables, se pasan y se devuelven como cualquier valor. |
| Tipo función | `(Int, Int) -> Int`. En la JVM son interfaces funcionales con un método **`invoke()`**: `action(x, y)` = `action.invoke(x, y)`. |
| Lambda | `{ a: Int, b: Int -> a + b }` (literal de función). Un solo parámetro → **`it`**. Parámetro que no usas → `_`. Los parámetros son `val`: reasignar `it` → error. |
| *Trailing lambda* | Si la lambda es el **último** argumento, va fuera de los paréntesis. Si hay varias lambdas, mejor **argumentos con nombre**. |
| Referencia | `runAction(::myAction)`. |
| SAM | Desde Java, la lambda se convierte sola en la interfaz. En Kotlin la interfaz tiene que ser **`fun interface`** (aporta un nombre y POO; un tipo función no). |
| `inline` | Copia el cuerpo en la llamada: **sin objetos lambda** (rendimiento). Un `return` en su lambda es **non-local** (sale de la función que la llama). **`noinline`** para no copiar una. Propiedad `inline` solo sin *backing field*. |
| Con receptor | `TipoReceptor.() -> Retorno`: dentro, `this` es el receptor (`StringBuilder.() -> Unit`). `buildString { append("A"); append("B") }` → `"AB"`. Un *builder* de listas usa `MutableList<T>.() -> Unit`. |

**Scope functions** (todas `inline` → sin coste)

| Función | Objeto dentro | Devuelve | Uso típico |
| --- | --- | --- | --- |
| `let` | `it` | resultado de la lambda | `x?.let { … } ?: valor` (nulos) |
| `run` | `this` | resultado | extensión: `obj.run { … }` |
| `with` | `this` | resultado | función normal: `with(obj) { … }` · firma `block: T.() -> R` |
| `apply` | `this` | **el objeto** | configurar: `obj?.apply { … }` |
| `also` | `it` | **el objeto** | efectos (log) sin romper la cadena |

> [!warning] ⚠️ Trampas del test
> - `null?.let { it * 2 } ?: 0` → `0`.
> - `with` recibe el objeto **como argumento**; `run` se llama **sobre** el objeto.

> [!example]- 🔗 Fuente
> [[10 - Programación funcional#1. Tipos función|1 · Tipos función]] · [[10 - Programación funcional#5. Expresiones lambda|5 · Lambdas]] · [[10 - Programación funcional#6. Conversión SAM|6 · SAM]] · [[10 - Programación funcional#7. Interfaz fun interface|7 · fun interface]] · [[10 - Programación funcional#10. Referencias a función|10 · Referencias]] · [[10 - Programación funcional#11. Inline functions|11 · inline]] · [[10 - Programación funcional#12. Literales de función con receptor (lambda with receiver)|12 · Con receptor]] · [[10 - Programación funcional#13. Scoping functions (with, run, apply, let, also)|13 · Scope functions]]

---

## Tema 11 · Colecciones

| Concepto | Lo que dice el test |
| --- | --- |
| Jerarquía | `Iterable<out T>` ← `Collection<out T>` ← `List`, `Set`. **`Map<K, V>` no es `Collection`** ni `Iterable`. **`Array` tampoco** es una colección. |
| Tipos | `List` ordenada con repetidos · `Set` sin repetidos · `Map`: claves **únicas**, valores repetibles. |
| Solo lectura / mutable | `List` es **covariante** (solo lee: `T` en `out`). `MutableList` es **invariante**: no pasas `MutableList<Rectangle>` donde piden `MutableList<Shape>`. |
| Crear | `listOf` (en la JVM, `java.util.ArrayList`) · `mutableListOf` · `setOf` · `mapOf("A" to 1)` · `emptySet()` · `List(3) { "Item${it + 1}" }` · una implementación concreta: `LinkedList(lista)`. |
| Convertir | `toSet()` (quita duplicados) · `toMutableList()` → **copia independiente**. |
| Operadores | `lista[i]` · `lista[0] = x` → `set(0, x)` · `mapa["A"] = 100` → `set` · `in` → `contains`. `lista + "C"` y `lista - otra` → **lista nueva** (`[1,2,3] - [2]` → `[1, 3]`). Con `var lista` inmutable, `+=` / `-=` crean una lista nueva y **reasignan** la variable (`-=` quita la **primera** aparición). |
| Consulta | `lastIndex` = `size - 1` · `lista[9]` → `IndexOutOfBoundsException`; `getOrNull` → `null`; `getOrElse` ejecuta su lambda solo si el índice no existe · `mapa["X"]` inexistente → `null`. |
| Recortar | `take(3)` (los 3 primeros) · `drop(2)` (quita los 2 primeros) · `shuffled()` (lista nueva desordenada) · `random()` · `joinToString()`. |
| Funcionales | `map` (lista nueva transformada) vs `onEach` (ejecuta y devuelve **la original**) · `flatMap` (transforma y **aplana** listas de listas) · `filter` (los que dan `true`) · `count { }` · `sortedBy` / `sortedByDescending` · `find` (primero) / `findLast` (último) · `firstOrNull` sin coincidencia → `null` · `all` · `any` · `none` (ninguno cumple). |
| Secuencias | `asSequence()` · `generateSequence { }` (para al devolver `null`) · `sequence { yield(…) }`. Evaluación **perezosa** (*lazy*) y **vertical** (cada elemento recorre toda la cadena) sin listas intermedias. Las colecciones son **ansiosas** (*eager*) y **horizontales** (cada paso entero). |
| Intermedias / terminales | `map`, `filter`, `take` son intermedias: **sin terminal no se ejecuta nada**. Terminales: `toList()`, `count()`, `first()`, `find()`. `take(5)` en una secuencia infinita evalúa **solo 5**. |

> [!warning] ⚠️ Trampas del test
> - **`all` sobre una lista vacía → `true`** (no hay ninguno que lo incumpla).
> - `+`, `-`, `map`, `filter`, `sorted…`, `shuffled` **no** modifican la lista: devuelven otra.

> [!example]- 🔗 Fuente
> [[11 - Colecciones#2. Interfaces de colecciones|2 · Interfaces]] · [[11 - Colecciones#3. Creación de colecciones|3 · Creación]] · [[11 - Colecciones#4. Obtener una colección a partir de otra|4 · Conversión]] · [[11 - Colecciones#5. Operadores sobrecargados en colecciones|5 · Operadores]] · [[11 - Colecciones#6. Métodos y propiedades de listas|6 · Métodos]] · [[11 - Colecciones#7. Procesamiento funcional de listas|7 · Funcional]] · [[11 - Colecciones#8. Secuencias|8 · Secuencias]]

---

## Chuleta final

| Si el test pregunta por… | Responde |
| --- | --- |
| Reasignar un `val` / leer sin inicializar | Error de **compilación** |
| Raíz de todos los tipos | `Any?` (de los no nullables, `Any`) |
| `String` y `String?` | `String` es **subtipo** de `String?` |
| Tipo de `throw`, `return`, `error()` | `Nothing` (subtipo de todo) |
| Tipo de `null` | `Nothing?` |
| Retorno por defecto | `Unit` (singleton, ≠ `void`) |
| Firma para la sobrecarga | Nombre + número + tipos (no el retorno) |
| `vararg` dentro de la función | Un `Array` (uno por función) |
| Requisitos de `infix` | Miembro o extensión, 1 parámetro, sin vararg ni defecto |
| `if`/`when` asignados a variable | Necesitan `else` (exhaustivos) |
| `when` sin `else` válido | Sujeto `Boolean`, `enum` o `sealed` |
| `require` / `check` | `IllegalArgumentException` / `IllegalStateException` |
| `!!` con `null` | `NullPointerException` |
| `as` / `as?` fallido | `ClassCastException` / `null` |
| Smart cast | Solo con `val` o `var` local sin modificar |
| Clases por defecto | `final` → `open` para heredar |
| Visibilidad por defecto | `public` · `internal` = módulo · `private` top-level = archivo |
| `object` / `companion` | Singleton perezoso / uno por clase, `Companion` |
| `data class` genera | `equals`, `hashCode`, `toString`, `copy`, `componentN` |
| sealed vs enum | Limita la herencia / limita las instancias |
| Extensión vs miembro | Gana el **miembro**; resolución **estática** |
| `lazy` / `lateinit` / `notNull` | `val` / `var` no primitiva / `var` también primitiva |
| `observable` / `vetoable` | Después de asignar / antes, con `Boolean` |
| Genérico por defecto | **Invariante**, límite `Any?` |
| `out` / `in` | Productor, covariante / consumidor, contravariante |
| `is T` en genérico | Error (*type erasure*) → `inline` + `reified` |
| `inline` | Sin objetos lambda + *non-local return* |
| `apply` / `also` devuelven | El propio objeto |
| `let` / `run` / `with` devuelven | El resultado de la lambda |
| `Map` y `Array` | **No** son `Collection` |
| `List` / `MutableList` | Covariante / invariante |
| Secuencias | Perezosas, verticales, necesitan terminal |
| `all` en lista vacía | `true` |

## Relaciones

- [[Cuestionarios Kotlin temas 1-11]]: las 529 preguntas del aula para practicar con este resumen.
- [[Examen 2025-26 - Kotlin RA1 (1T)]]: la parte práctica (código con TODO) del examen del año pasado.
- Apuntes: [[01 - Introduccion a Kotlin]] · [[02 - Jerarquia de tipos]] · [[03 - Funciones]] · [[04 - Estructuras básicas]] · [[05 - Operaciones con tipos nullables]] · [[06 - POO I]] · [[07 - POO II]] · [[08 - POO III]] · [[09 - Genéricos]] · [[10 - Programación funcional]] · [[11 - Colecciones]]

## Para repasar

- [ ] Tema 1: targets, `main`, `val`/`var`, `readln`/`toIntOrNull`.
- [ ] Tema 2: numéricos sin conversión implícita, rangos, raw strings, `Any?`, arrays invariantes.
- [ ] Tema 3: `Unit`, `Nothing`, sobrecarga, valores por defecto, `vararg`, `infix`.
- [ ] Tema 4: `if`/`when` como expresión, guardas, `for`/`repeat`, `require`/`check`/`error`.
- [ ] Tema 5: smart cast, `?.`, `?:` (precedencia), `!!`, `as`/`as?` con `null`.
- [ ] Tema 6: orden de construcción, `field`, `open`/`override`, visibilidad, `object`/`companion`.
- [ ] Tema 7: `data class`, desestructuración, `enum`, `sealed`, `value class`.
- [ ] Tema 8: top-level, extensiones, operadores, `by`, `lazy`, `Delegates`.
- [ ] Tema 9: restricciones, *type erasure*, `out`/`in`/invariante.
- [ ] Tema 10: lambdas, `inline`, receptor, las 5 *scope functions*.
- [ ] Tema 11: jerarquía, operadores `+`/`-`, funciones de lista, secuencias.
- [ ] Hacer los 11 bloques de [[Cuestionarios Kotlin temas 1-11]] y repasar los fallos con el 🔗 Fuente.
