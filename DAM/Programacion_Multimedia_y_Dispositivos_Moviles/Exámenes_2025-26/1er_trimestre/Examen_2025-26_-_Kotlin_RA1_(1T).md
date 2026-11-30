---
asignatura: PMDM
tema: 3-11
convocatoria: 2025-26 · 1.er trimestre
tipo: examen
estado: completo
fecha: 2025-12-09
tags:
  - DAM/examen
  - DAM/pmdm/kotlin
  - DAM/pmdm/ejercicios
---

# Examen 2025-26 · Kotlin · RA1

> [!info] Origen
> [[DAM/Programacion_Multimedia_y_Dispositivos_Moviles/Indice|PMDM]] · Examen real del curso **2025-26** · **1.er trimestre** · RA1
> **Módulo del año pasado:** Optativa (el año pasado Kotlin se daba ahí; este curso está en PMDM)
> **Fecha:** hacia el 09/12/2025 (fecha de los archivos)
> **Archivos:** `Exámenes_2025-26/1er_trimestre/Examen_RA1_-_Kotlin/`

> [!warning] Enunciados intuidos
> **No hay enunciado**: solo el código que entregó un compañero del curso pasado para los ejercicios 1, 2, 3 y 5 (la carpeta del ejercicio 4 venía vacía). Los enunciados de abajo están **reconstruidos a partir de ese código**: nombres de clases, valores por defecto y reglas de precio salen de ahí. Pueden no coincidir palabra por palabra con lo que pidió el profesor.

> [!note] Sobre la solución
> Cada ejercicio empieza con una **explicación desde cero** de lo que hace falta saber y sigue con el **código de la solución**, su salida y un repaso paso a paso. La solución es propia, no del profesor (corrige la del compañero, que se queda sin tocar en los `.kt` de la carpeta); se ha compilado y ejecutado con `kotlinc` y la salida que aparece es la real.

---
## Índice de Ejercicios
- [[#Ejercicio 1 · Point con operador menos y extensión toPoint]]
- [[#Ejercicio 2 · NotificacionBuilder con lambda con receptor]]
- [[#Ejercicio 3 · Sumar una lista nullable de nullables]]
- [[#Ejercicio 4 · Propuesta: resultado genérico con sealed class]] ⚠️ inventado, no es el real
- [[#Ejercicio 5 · Jerarquía de vehículos]]

---
## Ejercicio 1 · Point con operador menos y extensión toPoint

> [!question] Enunciado (intuido)
> 1. Crea una _data class_ `Point` con dos coordenadas `x` e `y` de tipo `Double`.
> 2. Sobrecarga el operador `-` para que `p1 - p2` devuelva un nuevo punto con la resta de las coordenadas.
> 3. Crea una _extension function_ `toPoint` sobre `Double` que convierta un número en un punto, usando el número como `x` y el parámetro como `y`, de forma que se pueda escribir `5.0 toPoint 7.0`.
> 4. Demuestra su funcionamiento en `main`.

### Clases y métodos introducidos
- `operator fun minus(other)`: al marcar `minus` con `operator`, `a - b` se traduce a `a.minus(b)`.
- `fun Double.toPoint(y)`: _extension function_; dentro, `this` es el `Double` sobre el que se llama.
- `infix`: permite llamar a una función de un solo parámetro sin punto ni paréntesis (`5.0 toPoint 7.0`), igual que `1 to "uno"`.

> **Términos explicados:** [[08 - POO III#7. Sobrecarga de operadores|7. Sobrecarga de operadores]] · [[08 - POO III#5. Extension functions|5. Extension functions]] · [[03 - Funciones#11. Notación infija (infix)|11. Notación infija (infix)]] · [[07 - POO II#Data class|Data class]]

### Explicación desde cero

#### ¿Qué es una _data class_?
Una clase normal sirve para guardar datos y tener comportamiento. Cuando una clase **solo existe para guardar datos** (como un punto, que solo es una `x` y una `y`), Kotlin ofrece `data class`: escribes los datos en el constructor y el compilador te genera solo `toString()`, `equals()`, `hashCode()` y `copy()`.

```kotlin
data class Point(val x: Double, val y: Double)

val p = Point(2.0, 3.0)
println(p)                       // Point(x=2.0, y=3.0)  ← toString() generado
println(p == Point(2.0, 3.0))    // true                 ← equals() compara los datos
```

Piénsalo como una ficha de papel con dos casillas: la _data class_ ya viene con la ficha impresa, sabe leerse en voz alta y sabe compararse con otra ficha.

#### Los operadores son funciones con otro nombre
En Kotlin, cuando escribes `a - b`, el compilador lo **traduce** a `a.minus(b)`. El símbolo `-` es un atajo para llamar a un método. Los números ya traen `minus`; tu clase `Point` no, así que `p1 - p2` no compila… hasta que se lo escribes tú:

```kotlin
data class Point(val x: Double, val y: Double) {
    operator fun minus(other: Point): Point = Point(x - other.x, y - other.y)
}
```

- `operator` es obligatorio: le dice a Kotlin «este `minus` es el que tienes que usar con el símbolo `-`».
- El objeto de la **izquierda** del `-` es `this` (el que ejecuta el método) y el de la **derecha** llega como parámetro (`other`).
- Devuelve un punto **nuevo**: `p1` y `p2` no cambian (las propiedades son `val`).

Cada operador tiene su nombre fijo: `+` → `plus`, `*` → `times`, `/` → `div`… La tabla completa está en los apuntes.

#### Añadir un método a una clase que no es tuya: _extension function_
`Double` es una clase de Kotlin: no puedes abrirla y añadirle un método. Una _extension function_ consigue el mismo efecto **desde fuera**: escribes el tipo, un punto y el nombre de la función.

```kotlin
fun Double.toPoint(y: Double): Point = Point(this, y)

val p = 5.0.toPoint(7.0)   // Point(x=5.0, y=7.0)
```

Dentro de la función, `this` es el número sobre el que la llamas (aquí, `5.0`). Es como ponerle una pegatina a un objeto que no es tuyo: el objeto no cambia, pero desde tu código parece que tiene un botón más.

#### Quitar el punto y los paréntesis: `infix`
Si una función tiene **un solo parámetro**, se le puede poner `infix` y llamarla sin punto ni paréntesis, como si fuera una palabra entre dos valores. Es lo que hace `to` cuando creas un `Pair` (`1 to "uno"`).

```kotlin
infix fun Double.toPoint(y: Double): Point = Point(this, y)

val a = 5.0 toPoint 7.0      // forma infija
val b = 5.0.toPoint(7.0)     // forma normal: sigue funcionando
```

> [!tip] Cómo atacarlo en el examen
> 1. Escribe la `data class` con sus dos `val`.
> 2. Dentro, el `operator fun` con el nombre del operador que te pidan.
> 3. Fuera de la clase, la _extension function_ (`Tipo.nombre`), con `infix` si hay que usarla sin punto.
> 4. Un `main` corto que cree dos puntos, los reste y los imprima.

### Código fuente (`Ejercicio-1/src/Point.kt`)

```kotlin
// Punto inmutable en el plano: la data class genera equals, hashCode y toString
data class Point(val x: Double, val y: Double) {

    // p1 - p2 se traduce a p1.minus(p2): resta coordenada a coordenada
    operator fun minus(other: Point): Point = Point(x - other.x, y - other.y)
}

// Extension function sobre Double: el receptor (this) es la x y el parámetro es la y.
// Al ser infix se puede escribir 5.0 toPoint 7.0, igual que 1 to "uno" crea un Pair
infix fun Double.toPoint(y: Double): Point = Point(this, y)

fun main() {
    val p1 = 5.0 toPoint 7.0      // notación infija
    val p2 = 2.0.toPoint(3.0)     // llamada normal: también vale
    val difference = p1 - p2      // equivale a p1.minus(p2)
    println("$p1 - $p2 = $difference")
}
```

> [!tip] Salida por consola
> ```text
> Point(x=5.0, y=7.0) - Point(x=2.0, y=3.0) = Point(x=3.0, y=4.0)
> ```

### Explicación paso a paso
1. `Point` es una _data class_: por eso el `println` muestra `Point(x=…, y=…)` sin escribir `toString()`.
2. `minus` lleva `operator`, así que Kotlin traduce `p1 - p2` a `p1.minus(p2)`: el operando de la izquierda es el objeto sobre el que se ejecuta y el de la derecha es el argumento. Devuelve un punto **nuevo**; no modifica ninguno de los dos.
3. `Double.toPoint` es una _extension function_: se escribe fuera de cualquier clase y se usa como si `Double` tuviera ese método. `this` es el número de la izquierda (la `x`).
4. Al ser `infix`, `5.0 toPoint 7.0` y `5.0.toPoint(7.0)` son exactamente lo mismo.

---
## Ejercicio 2 · NotificacionBuilder con lambda con receptor

> [!question] Enunciado (intuido)
> 1. Crea una clase `NotificacionBuilder` con tres propiedades modificables y con valor por defecto: `title` (`"Notificación Genérica"`), `body` (`"Este es un mensaje por defecto"`) y `priority` (`"Baja"`), y un método `build()` que devuelva el texto `"<title> (Prioridad: <priority>): <body>"`.
> 2. Crea una función `crearNotificacionPersonalizada` que reciba una **lambda con receptor** de tipo `NotificacionBuilder`, la aplique sobre un builder nuevo y devuelva el resultado de `build()`. Así se podrá escribir:
> ```kotlin
> crearNotificacionPersonalizada {
>     title = "Examen"
>     priority = "Alta"
> }
> ```
> 3. Demuestra su funcionamiento en `main` con una notificación por defecto y otras personalizadas.

### Clases y métodos introducidos
- `NotificacionBuilder.() -> Unit`: **tipo función con receptor**. La lambda que se pase se ejecuta *sobre* un `NotificacionBuilder`, y dentro de ella `this` es ese builder.
- `builder.configure()`: forma de ejecutar la lambda sobre el receptor (no se le pasa como argumento).
- Alternativa en una línea: `NotificacionBuilder().apply(configure).build()`, porque `apply` hace justo eso (ejecuta una lambda con receptor y devuelve el objeto).

> **Términos explicados:** [[10 - Programación funcional#12. Literales de función con receptor (lambda with receiver)|12. Lambda con receptor]] · [[10 - Programación funcional#13.3 T.apply()|13.3 T.apply()]]

### Explicación desde cero

#### ¿Qué es un _builder_?
Un _builder_ («constructor» en el sentido de «el que construye») es un objeto que **va guardando la configuración** de algo y, al final, con `build()`, **fabrica el resultado**. Piensa en pedir un bocadillo: el de la casa ya viene con pan, jamón y tomate; tú solo dices lo que quieres cambiar («sin tomate») y al final te lo preparan.

```kotlin
class NotificacionBuilder {
    var title = "Notificación Genérica"      // valor de la casa
    var body = "Este es un mensaje por defecto"
    var priority = "Baja"

    fun build(): String = "$title (Prioridad: $priority): $body"
}
```

Se usan `var` porque hay que poder cambiarlas después de crear el objeto.

#### Una variable puede guardar una función
En Kotlin, las funciones son valores: se pueden guardar en variables y pasar como parámetros. El **tipo** de una función se escribe `(parámetros) -> retorno`:

```kotlin
val double: (Int) -> Int = { n -> n * 2 }
println(double(4))   // 8
```

`Unit` como retorno significa «no devuelve nada» (como `void` en Java).

#### La lambda con receptor: `NotificacionBuilder.() -> Unit`
Si la función recibiera el builder como **parámetro normal**, la lambda tendría que nombrarlo todo el rato:

```kotlin
// Tipo (NotificacionBuilder) -> Unit: el builder llega como "it"
crear { it.title = "Examen"; it.priority = "Alta" }
```

Con un **tipo función con receptor** (`NotificacionBuilder.() -> Unit`), la lambda se ejecuta *como si estuviera dentro* del builder: `this` es el builder y no hace falta nombrarlo.

```kotlin
// Tipo NotificacionBuilder.() -> Unit: dentro, this es el builder
crear { title = "Examen"; priority = "Alta" }
```

Es la misma idea que una _extension function_ (el `Double.toPoint` del ejercicio 1), pero sin nombre y pasada como parámetro.

#### ¿Cómo se ejecuta esa lambda?
Como tiene receptor, se llama **sobre** un objeto, igual que un método:

```kotlin
fun crearNotificacionPersonalizada(configure: NotificacionBuilder.() -> Unit): String {
    val builder = NotificacionBuilder()   // 1. bocadillo de la casa
    builder.configure()                   // 2. se aplican los cambios del cliente
    return builder.build()                // 3. se prepara y se entrega
}
```

`builder.configure()` ejecuta las líneas de la lambda con `this = builder`. Por eso `title = "Examen"` dentro de las llaves cambia el `title` de **ese** builder.

> [!tip] Cómo atacarlo en el examen
> 1. La clase con sus `var` y valores por defecto, y `build()`.
> 2. La función con un parámetro de tipo `Clase.() -> Unit`.
> 3. Dentro: crear el objeto → `objeto.lambda()` → devolver `build()`. O en una línea: `Clase().apply(lambda).build()`.
> 4. En `main`, llámala una vez con `{ }` (todo por defecto) y otra cambiando algo.

### Código fuente (`Ejercicio-2/src/NotificacionBuilder.kt`)

```kotlin
// Constructor de notificaciones: cada propiedad empieza con su valor por defecto
class NotificacionBuilder {
    var title = "Notificación Genérica"
    var body = "Este es un mensaje por defecto"
    var priority = "Baja"

    // Monta el texto final con los valores que tengan las propiedades en ese momento
    fun build(): String = "$title (Prioridad: $priority): $body"
}

// Recibe una lambda con receptor: dentro de ella, this es el NotificacionBuilder,
// así que se puede escribir title = "..." sin poner builder.title
fun crearNotificacionPersonalizada(configure: NotificacionBuilder.() -> Unit): String {
    // Se crea el builder con los valores por defecto
    val builder = NotificacionBuilder()
    // Se ejecuta la lambda SOBRE el builder (no se le pasa como argumento)
    builder.configure()
    // Se construye el texto con lo que haya cambiado la lambda
    return builder.build()
}

fun main() {
    // Lambda vacía: se quedan todos los valores por defecto
    println(crearNotificacionPersonalizada { })

    // Solo se cambia lo que interesa; lo demás sigue por defecto
    println(crearNotificacionPersonalizada {
        title = "Recordatorio"
        priority = "Alta"
    })

    println(crearNotificacionPersonalizada {
        title = "Examen"
        body = "Mañana hay examen de Kotlin"
        priority = "Media"
    })
}
```

> [!tip] Salida por consola
> ```text
> Notificación Genérica (Prioridad: Baja): Este es un mensaje por defecto
> Recordatorio (Prioridad: Alta): Este es un mensaje por defecto
> Examen (Prioridad: Media): Mañana hay examen de Kotlin
> ```

### Explicación paso a paso
1. `NotificacionBuilder` guarda la configuración en propiedades `var` con valor inicial: si nadie las cambia, `build()` usa los valores por defecto.
2. El parámetro `configure` es de tipo `NotificacionBuilder.() -> Unit`. Es como darle a alguien un formulario ya relleno con valores por defecto y dejarle tachar solo las casillas que quiera: la lambda recibe el builder como `this` y cambia lo que le interese.
3. `builder.configure()` ejecuta la lambda **sobre** ese builder. Por eso dentro de las llaves se escribe `title = "Examen"` (que en realidad es `this.title = "Examen"`).
4. Por último se llama a `build()` y se devuelve el texto. Es el mismo patrón que `buildMyString` de los apuntes, con un `NotificacionBuilder` en lugar de un `StringBuilder`.

> [!tip] Versión corta con `apply`
> ```kotlin
> fun crearNotificacionPersonalizada(configure: NotificacionBuilder.() -> Unit): String =
>     NotificacionBuilder().apply(configure).build()
> ```
> `apply` ejecuta la lambda con receptor sobre el objeto y devuelve el propio objeto, así que se puede encadenar `.build()`.

---
## Ejercicio 3 · Sumar una lista nullable de nullables

> [!question] Enunciado (intuido)
> Crea una _extension function_ sobre `List<Int?>?` (una lista que puede ser `null` y cuyos elementos también pueden ser `null`) que devuelva la suma de los elementos que no sean `null`. Si la lista es `null`, debe devolver `0`. Demuestra su funcionamiento con una lista con nulos, una con solo nulos, una vacía y una lista `null`.

### Clases y métodos introducidos
- `List<Int?>?`: el primer `?` (dentro del `<>`) permite elementos `null`; el segundo, que la lista entera sea `null`.
- `?.`: llamada segura; si lo de la izquierda es `null`, no se llama y el resultado es `null`.
- `filterNotNull()`: devuelve una `List<Int>` sin los `null`.
- `?:` (Elvis): valor por defecto cuando lo de la izquierda es `null`.

> **Términos explicados:** [[08 - POO III#5. Extension functions|5. Extension functions]] · [[05 - Operaciones con tipos nullables#2. Operador de llamada segura `?.`|2. Llamada segura ?.]] · [[05 - Operaciones con tipos nullables#3. Operador Elvis `?:`|3. Operador Elvis ?:]] · [[11 - Colecciones#7. Procesamiento funcional de listas|7. Procesamiento funcional de listas]]

### Explicación desde cero

#### Tipos que pueden ser `null`
En Kotlin, un `Int` **nunca** puede ser `null`. Si quieres permitirlo, añades `?`: `Int?` es «un entero o nada». Ese `?` puede ir en dos sitios distintos, y significan cosas distintas:

| Tipo | ¿La lista puede ser `null`? | ¿Los elementos pueden ser `null`? |
| --- | --- | --- |
| `List<Int>` | No | No |
| `List<Int?>` | No | Sí |
| `List<Int>?` | Sí | No |
| `List<Int?>?` | Sí | Sí |

Imagina una caja de huevos: `List<Int?>?` es una caja **que puede no existir** y que, si existe, puede tener **huecos vacíos**.

#### Extension function sobre un tipo nullable
Como en el ejercicio 1, `fun List<Int?>?.sumarElementos()` añade un método «desde fuera». La diferencia es el `?` final: el receptor puede ser `null`, así que se puede llamar incluso sobre una variable que valga `null`, y dentro `this` puede ser `null`. Por eso hay que tratar ese caso.

#### Las tres piezas
- **`?.` (llamada segura)**: «si no es `null`, llama al método; si es `null`, no hagas nada y devuelve `null`».
  ```kotlin
  val name: String? = null
  println(name?.length)   // null (no explota)
  ```
- **`filterNotNull()`**: recorre la lista y se queda solo con los elementos que no son `null`. Convierte `List<Int?>` en `List<Int>`.
- **`?:` (Elvis)**: «si lo de la izquierda es `null`, usa lo de la derecha».
  ```kotlin
  println(name?.length ?: 0)   // 0
  ```

#### Juntándolo: traza de dos casos

```kotlin
fun List<Int?>?.sumarElementos(): Int = this?.filterNotNull()?.sum() ?: 0
```

| Paso | `listOf(1, null, 3)` | `null` |
| --- | --- | --- |
| `this?.filterNotNull()` | `[1, 3]` | `null` (no se llama) |
| `?.sum()` | `4` | `null` (no se llama) |
| `?: 0` | `4` (no es `null`, se queda) | `0` |

> [!tip] Cómo atacarlo en el examen
> Lee el tipo de dentro hacia fuera: primero quita los `null` de dentro (`filterNotNull`), luego opera (`sum`) y, para el `null` de fuera, encadena con `?.` y termina con `?:` y el valor por defecto.

### Código fuente (`Ejercicio-3/src/Main.kt`)

```kotlin
// Extension function sobre una lista nullable de enteros nullables:
// - this?.        → si la lista es null, toda la cadena da null
// - filterNotNull → quita los null de dentro de la lista (List<Int?> → List<Int>)
// - ?: 0          → si la lista era null, el resultado es 0
fun List<Int?>?.sumarElementos(): Int = this?.filterNotNull()?.sum() ?: 0

fun main() {
    val numbers: List<Int?> = listOf(1, null, 3, null, 6)
    val onlyNulls: List<Int?> = listOf(null, null)
    val empty: List<Int?> = emptyList()
    val noList: List<Int?>? = null

    println("Con nulos dentro: ${numbers.sumarElementos()}")
    println("Solo nulos:       ${onlyNulls.sumarElementos()}")
    println("Lista vacía:      ${empty.sumarElementos()}")
    println("Lista null:       ${noList.sumarElementos()}")
}
```

> [!tip] Salida por consola
> ```text
> Con nulos dentro: 10
> Solo nulos:       0
> Lista vacía:      0
> Lista null:       0
> ```

### Explicación paso a paso
1. Como el receptor es nullable (`List<Int?>?`), la función se puede llamar incluso sobre una variable que valga `null` (`noList.sumarElementos()`) sin usar `?.` al llamarla. Dentro, `this` puede ser `null`.
2. `this?.filterNotNull()`: si la lista existe, quita los `null` y queda una `List<Int>`; si no existe, da `null`.
3. `?.sum()`: suma la lista limpia (una lista vacía suma `0`).
4. `?: 0`: si toda la cadena dio `null` (la lista no existía), el resultado es `0`. Es como una caja que puede no estar y que puede tener huecos vacíos: si no está, la suma es 0; si está, se suman solo los huecos con número.

---
## Ejercicio 4 · Propuesta: resultado genérico con sealed class

> [!danger] ⚠️ Esto es solo una idea: NO es el ejercicio 4 real
> La carpeta `Ejercicio-4/` solo tiene el `.gitignore`: **no se entregó y no queda ningún código ni enunciado**. Lo que sigue **no se ha sacado de ninguna fuente**: es un ejercicio **inventado** que podría caer en el examen, y **en ningún caso es fiable** que sea lo que se pidió ni lo que se vaya a pedir.
> Es **solo una suposición**, basada en una única pista: los ejercicios 1, 2, 3 y 5 tocan operadores, _extension functions_, lambdas con receptor, nullables y herencia, así que los temas que **no salen** son _sealed classes_ (Tema 7) y **genéricos** (Tema 9). Igual de bien podría haber sido de delegación (`by`, `lazy`), interfaces, colecciones o cualquier otra cosa.
> Úsalo como **práctica extra**, no como predicción.

> [!question] Enunciado (inventado)
> 1. Crea una _sealed class_ genérica `OperationResult<out T>` que represente el resultado de una operación, con tres casos posibles:
>    - `Success`: guarda el dato obtenido (`data`), del tipo que sea.
>    - `Error`: guarda un mensaje de error (`message`).
>    - `Loading`: la operación aún no ha terminado (no guarda nada).
> 2. Crea una _extension function_ genérica `describe()` sobre `OperationResult<T>` que devuelva un texto según el caso, usando un `when` **sin rama `else`**.
> 3. Crea una función `divide(a, b)` que devuelva un `OperationResult<Int>`: un `Error` si `b` es 0 y un `Success` con el cociente en otro caso.
> 4. Crea una función genérica `getOrDefault(default)` que devuelva el dato si es un éxito o el valor por defecto si no lo es.
> 5. Demuéstralo en `main` con una lista que mezcle resultados de distintos tipos.

### Clases y métodos introducidos
- `sealed class`: clase abstracta cuyas subclases directas están **cerradas** y se conocen al compilar.
- `<out T>`: parámetro de tipo **covariante**; un `OperationResult<Int>` se puede usar donde se espera un `OperationResult<Any>`.
- `Nothing`: tipo que es subtipo de **todos** los tipos; lo usan `Error` y `Loading`, que no llevan dato.
- `data object`: un único objeto (_singleton_) con un `toString()` legible.
- `fun <T> OperationResult<T>.describe()`: _extension function_ **genérica**.
- `when` exhaustivo + _smart cast_: con una _sealed class_ no hace falta `else` y, dentro de cada rama, `this` ya es del subtipo.

> **Términos explicados:** [[07 - POO II#Sealed classes|Sealed classes]] · [[07 - POO II#Data object declarations|Data object declarations]] · [[09 - Genéricos#2. Funciones parametrizadas|2. Funciones parametrizadas]] · [[09 - Genéricos#3. Clases e interfaces parametrizadas|3. Clases parametrizadas]] · [[09 - Genéricos#9. Varianza (invarianza, covarianza y contravarianza)|9. Varianza]] · [[08 - POO III#5. Extension functions|5. Extension functions]]

### Explicación desde cero

#### ¿Qué es una _sealed class_?
Con `open class Vehiculo` (ejercicio 5) **cualquiera** puede crear más hijas: mañana alguien añade `Camion` y nadie se entera. Una `sealed class` es como un **menú cerrado de un restaurante**: solo hay los platos que vienen escritos y no se pueden pedir otros. Las hijas se declaran (normalmente dentro de la propia clase) y no puede haber más.

```kotlin
sealed class Light {
    data object Red : Light()
    data object Green : Light()
}
```

La gran ventaja aparece en el `when`: como el compilador **sabe** que solo existen esas hijas, si las cubres todas no te pide `else`, y si mañana añades una hija nueva, el `when` deja de compilar hasta que la trates. Es un aviso gratis.

> [!note] _Sealed class_ vs `enum`
> En un `enum` todos los valores son del **mismo tipo** y con los mismos datos. En una _sealed class_ cada hija es un **tipo distinto** y puede llevar datos distintos: `Success` lleva un dato, `Error` un mensaje y `Loading` nada. Por eso aquí no sirve un `enum`.

#### Genéricos: una caja que vale para cualquier cosa
`Success` debe poder guardar un `Int` (resultado de una división), un `String` (un nombre de usuario)… En lugar de crear `SuccessInt`, `SuccessString`, etc., se usa un **parámetro de tipo** `T`: «aquí irá un tipo que decidirá quien lo use». Es como una **caja con etiqueta en blanco**: al usarla escribes en la etiqueta qué guarda.

```kotlin
val a: OperationResult<Int> = OperationResult.Success(5)          // T = Int
val b: OperationResult<String> = OperationResult.Success("Hola")  // T = String
```

#### ¿Y qué `T` usan `Error` y `Loading`? `Nothing` + `out`
`Error` y `Loading` **no llevan dato**, así que no tienen un `T` que poner. Se usa `Nothing`, un tipo especial que es **hijo de todos los tipos** (no tiene ningún valor).

Para que un `Error` (que es `OperationResult<Nothing>`) se pueda devolver donde se espera un `OperationResult<Int>`, el `T` se marca como `out` (**covariante**). Con la analogía de los apuntes: si pides una bolsa de **frutas** para **sacar** cosas, te vale una bolsa de manzanas. `out` significa «de aquí solo se **saca** `T`, nunca se mete», y entonces:

- `Nothing` es hijo de `Int` → `OperationResult<Nothing>` vale como `OperationResult<Int>`.
- `Int` es hijo de `Any` → `OperationResult<Int>` vale como `OperationResult<Any>` (por eso la lista de `main` puede mezclar tipos).

> [!warning] Trampa típica
> Sin el `out`, `divide()` no compila: el compilador dice que `Error` no es un `OperationResult<Int>`. Si te sale un _type mismatch_ con genéricos, mira si falta `out`.

#### Extension function genérica
Igual que `fun Double.toPoint()` en el ejercicio 1, pero con un `<T>` delante para que valga para cualquier `OperationResult<T>`:

```kotlin
fun <T> OperationResult<T>.describe(): String = …
```

Dentro, `this` es el resultado; en cada rama del `when`, gracias al _smart cast_, ya puedes usar `data` o `message` directamente.

> [!tip] Cómo atacarlo en el examen
> 1. Escribe la `sealed class` con sus tres hijas (las que no llevan dato, con `Nothing`).
> 2. Pon `out` en el `<T>`.
> 3. En el `when`, una rama por hija: `is` para las clases y el nombre a secas para el `object`. Nada de `else`.

### Código fuente (propuesta, `Main.kt`)

```kotlin
// Jerarquía restringida: solo existen estos tres resultados posibles.
// out T → covariante: un OperationResult<Int> vale donde se espera un OperationResult<Any>
sealed class OperationResult<out T> {
    // Éxito: guarda el dato, del tipo que sea
    data class Success<T>(val data: T) : OperationResult<T>()

    // Error: no lleva dato, así que usa Nothing (subtipo de todos los tipos)
    data class Error(val message: String) : OperationResult<Nothing>()

    // Cargando: no tiene datos, basta con un único objeto
    data object Loading : OperationResult<Nothing>()
}

// Extension function genérica: sirve para cualquier OperationResult<T>
// El when no lleva else: el compilador sabe que solo hay tres subtipos
fun <T> OperationResult<T>.describe(): String = when (this) {
    is OperationResult.Success -> "Éxito: $data"          // smart cast: aquí this es Success
    is OperationResult.Error -> "Error: $message"
    OperationResult.Loading -> "Cargando..."               // es un object: se compara sin is
}

// Devuelve Error en lugar de lanzar una excepción al dividir entre 0
fun divide(a: Int, b: Int): OperationResult<Int> =
    if (b == 0) OperationResult.Error("No se puede dividir entre 0")
    else OperationResult.Success(a / b)

// Función genérica: el dato del éxito o un valor por defecto
fun <T> OperationResult<T>.getOrDefault(default: T): T =
    if (this is OperationResult.Success) data else default

fun main() {
    val results: List<OperationResult<Any>> = listOf(
        divide(10, 2),
        divide(5, 0),
        OperationResult.Success("Usuario Daniel"),
        OperationResult.Loading
    )

    results.forEach { println(it.describe()) }

    println("Con valor por defecto: ${divide(5, 0).getOrDefault(-1)}")
    println("Éxitos: ${results.count { it is OperationResult.Success }}")
}
```

> [!tip] Salida por consola
> ```text
> Éxito: 5
> Error: No se puede dividir entre 0
> Éxito: Usuario Daniel
> Cargando...
> Con valor por defecto: -1
> Éxitos: 2
> ```

> [!note] ¿Por qué `OperationResult` y no `Result`?
> Kotlin ya trae una clase `kotlin.Result`. Llamar igual a la tuya funciona, pero se presta a confusiones al leer el código o al importar; con otro nombre se evita.

### Explicación paso a paso
1. **`sealed class OperationResult<out T>`**: define el «menú cerrado» de resultados. El `out` hace que los resultados sean covariantes.
2. **`Success<T>(val data: T)`**: la única hija con dato; hereda de `OperationResult<T>` con el mismo `T`.
3. **`Error` y `Loading`** heredan de `OperationResult<Nothing>`. Gracias a `out`, sirven como resultado de cualquier tipo. `Loading` es un `data object` porque no tiene datos y basta con uno.
4. **`describe()`**: `when (this)` con una rama por hija y **sin `else`**. En cada rama el _smart cast_ deja usar `data` o `message`.
5. **`divide()`**: en vez de lanzar una excepción al dividir entre 0, devuelve un `Error`. Quien la llama está obligado a mirar qué ha salido.
6. **`getOrDefault()`**: si es `Success`, devuelve `data`; si no, el valor por defecto.
7. **`main`**: la lista es de `OperationResult<Any>` y mezcla un `Int`, un `String`, un `Error` y `Loading`; todo encaja por la covarianza. `count { it is … }` cuenta los éxitos.

---
## Ejercicio 5 · Jerarquía de vehículos

> [!question] Enunciado (intuido)
> 1. Crea un `enum class Color` con los valores `ROJO`, `AZUL`, `NEGRO`, `BLANCO` y `GRIS`, cada uno con su nombre para mostrar (`"Rojo"`, …).
> 2. Crea una clase abierta `Vehiculo` con `marca` (por defecto `"Genérica"`), `modelo`, `añoFabricacion` (por defecto `2020`), `precioBase` (por defecto `10000.0`) y `color` (por defecto `BLANCO`). Al crearla se valida:
>    - Si la marca está vacía, se guarda `"Genérica"`.
>    - Si el año no está entre 1900 y 2025, se guarda `2020`.
> 3. `Vehiculo` tiene un método `calcularPrecioFinal()` que parte del precio base y suma:
>    - **Por año:** +500 € si es de 2024–2025 y +200 € si es de 2020–2023.
>    - **Por modelo:** +1000 € si es `"Deportivo"` y +300 € si es `"Familiar"`.
> 4. `Coche` hereda de `Vehiculo`, añade el número de puertas (por defecto 4) y suma **+200 €** si tiene 2 puertas.
> 5. `Motocicleta` hereda de `Vehiculo`, añade la cilindrada (por defecto 125) y si es eléctrica (por defecto `false`). El precio sube un **15 %** si pasa de 500 cc y **+300 €** si es eléctrica.
> 6. En `main`, crea un array con varios coches, motos y vehículos y muestra el precio total de las motos, el de los coches y el de todos los vehículos.

### Clases y métodos introducidos
- `open class` / `open fun` / `override fun`: en Kotlin todo es `final` por defecto; hay que abrir la clase para heredar y el método para sobrescribirlo.
- `super.calcularPrecioFinal()`: reutiliza el cálculo del padre y la subclase solo suma lo suyo.
- **Parámetros del constructor sin `val`**: solo existen mientras se construye el objeto; sirven para validarlos antes de guardarlos en una propiedad.
- `when` **como expresión**: su resultado se guarda en una variable (`val recargo = when (…) { … }`).
- `enum class Color(val displayName: String)`: con `val`, cada constante guarda su texto.
- `is`: comprueba el tipo real del objeto en tiempo de ejecución.

> **Términos explicados:** [[06 - POO I#2. Constructor primario y bloques de inicialización|2. Constructor primario e init]] · [[06 - POO I#11. Herencia|11. Herencia]] · [[06 - POO I#12. Sobrescribir métodos y propiedades|12. Sobrescribir métodos]] · [[04 - Estructuras básicas#4. `when` como expresión|4. when como expresión]] · [[07 - POO II#Enumeraciones|Enumeraciones]]

### Explicación desde cero

#### La idea: lo común arriba, lo especial abajo
Coches, motos y vehículos en general tienen cosas **en común** (marca, modelo, año, precio, color, y una forma de calcular el precio). Coches y motos añaden cosas **propias** (puertas; cilindrada y si es eléctrica). La **herencia** permite escribir lo común una sola vez en una clase padre (`Vehiculo`) y que las hijas (`Coche`, `Motocicleta`) lo reciban sin copiarlo.

```mermaid
classDiagram
    Vehiculo <|-- Coche
    Vehiculo <|-- Motocicleta
    Vehiculo : marca, modelo, añoFabricacion, precioBase, color
    Vehiculo : calcularPrecioFinal()
    Coche : numPuertas
    Coche : calcularPrecioFinal()
    Motocicleta : cilindrada, esElectrica
    Motocicleta : calcularPrecioFinal()
```

En Kotlin, a diferencia de Java, **las clases y los métodos son `final` por defecto**: nadie puede heredar ni sobrescribir. Hay que abrirlos con `open`.

#### Un `enum` con un texto dentro
Un `enum class` es una lista cerrada de valores posibles (no puede haber un color «MORADO» si no lo pones). Cada constante puede llevar datos, que se declaran en su constructor. **Si no pones `val`, el dato se pierde** después de crear la constante:

```kotlin
enum class Color(val displayName: String) {
    ROJO("Rojo"), AZUL("Azul"), NEGRO("Negro"), BLANCO("Blanco"), GRIS("Gris")
}

println(Color.ROJO.displayName)   // Rojo
```

#### Parámetros con y sin `val` en el constructor
En el constructor primario:
- `val modelo: String` → es parámetro **y** propiedad: se guarda en el objeto tal cual.
- `marca: String` (sin `val`) → es **solo un parámetro**: existe mientras se crea el objeto y luego desaparece.

Esto sirve para **validar antes de guardar**. El parámetro es lo que te dan; la propiedad es lo que te quedas después de revisarlo. Es como un portero de discoteca: el dato llega por la puerta (parámetro) y solo entra (propiedad) si pasa la revisión; si no, entra el valor por defecto.

```kotlin
open class Vehiculo(marca: String = "Genérica", /* … */) {
    val marca: String = validarMarca(marca)   // propiedad = parámetro ya revisado

    private fun validarMarca(marca: String): String =
        if (marca.isNotBlank()) marca else "Genérica"
}
```

`isNotBlank()` es mejor que `!isEmpty()`: una marca hecha solo de espacios (`"   "`) no está vacía, pero sí está en blanco. Los `= "Genérica"`, `= 2020`… son **valores por defecto**: si quien crea el objeto no pasa ese dato, se usa ese.

#### Calcular el precio con `when` como expresión
`when` es el `switch` de Kotlin, pero además puede **devolver un valor**, que se guarda en una variable:

```kotlin
val recargoAño = when (añoFabricacion) {
    in 2024..2025 -> 500.0
    in 2020..2023 -> 200.0
    else -> 0.0
}
```

- `in 2024..2025` comprueba si el año está en ese rango (ambos incluidos).
- El `else` es **obligatorio** cuando el `when` devuelve valor: el compilador necesita saber qué vale en cualquier caso.

> [!warning] Trampa: un `when` que no guarda nada
> ```kotlin
> var precio = precioBase
> when (añoFabricacion) {
>     in 2024..2025 -> (precio + 500)   // ❌ calcula la suma… y la tira
> }
> return precio                          // sigue valiendo precioBase
> ```
> `precio + 500` **no cambia** `precio`: es como hacer la cuenta en la calculadora y no apuntarla. Hay que guardar el resultado (`precio += 500` o `val recargo = when …`). Si ves el aviso `expression is unused` del compilador, es esto.

#### Las clases hijas: pasar datos al padre, `override` y `super`
```kotlin
class Coche(
    marca: String = "Genérica",
    // … resto de datos comunes, sin val …
    val numPuertas: Int = 4                                   // lo propio, con val
) : Vehiculo(marca, modelo, añoFabricacion, precioBase, color) {  // se los pasa al padre

    override fun calcularPrecioFinal(): Double {
        val precio = super.calcularPrecioFinal()   // lo que calcula Vehiculo
        return if (numPuertas == 2) precio + 200 else precio
    }
}
```

- Los datos comunes van **sin `val`** en la hija porque ya los guarda el padre: la hija solo los recibe y se los pasa en `: Vehiculo(…)`.
- `override` sustituye el método del padre (que tiene que ser `open`).
- `super.calcularPrecioFinal()` llama a la versión del padre: así la hija **reutiliza** los recargos por año y modelo y solo suma su regla. Es como heredar una receta y añadirle un ingrediente, sin reescribirla.

#### Polimorfismo en `main`
Un `Array<Vehiculo>` puede guardar coches, motos y vehículos, porque un coche **es un** vehículo. Al llamar a `vehicle.calcularPrecioFinal()`, Kotlin ejecuta la versión del **tipo real** del objeto, no la del tipo de la variable. Para saber qué tipo es cada uno se usa `is`:

```kotlin
when (vehicle) {
    is Coche -> totalCoches += precio
    is Motocicleta -> totalMotos += precio
}
```

> [!tip] Cómo atacarlo en el examen
> 1. El `enum` con `val`.
> 2. `open class Vehiculo`: parámetros de lo que hay que validar **sin** `val`, propiedades inicializadas con la función de validar, y `open fun calcularPrecioFinal()` con `when` que **devuelve** el recargo.
> 3. Cada hija: datos comunes sin `val` pasados al padre, lo propio con `val`, `override` que parte de `super`.
> 4. `main`: array, bucle, `is` para repartir los totales, e imprimir.

### Código fuente

#### `Ejercicio-5/src/Color.kt`

```kotlin
// Con val, el texto pasa a ser una propiedad de cada constante (Color.ROJO.displayName)
enum class Color(val displayName: String) {
    ROJO("Rojo"), AZUL("Azul"), NEGRO("Negro"), BLANCO("Blanco"), GRIS("Gris")
}
```

#### `Ejercicio-5/src/Vehiculo.kt`

```kotlin
// open: sin él no se podría heredar de Vehiculo (en Kotlin las clases son final por defecto)
open class Vehiculo(
    marca: String = "Genérica",
    val modelo: String = "Desconocido",
    añoFabricacion: Int = 2020,
    val precioBase: Double = 10000.0,
    val color: Color = Color.BLANCO
) {
    // Se validan al crear el objeto: si el dato no es válido, se guarda el valor por defecto
    val marca: String = validarMarca(marca)
    val añoFabricacion: Int = validarAño(añoFabricacion)

    // Año fuera de 1900..2025 → 2020
    private fun validarAño(año: Int): Int = if (año in 1900..2025) año else 2020

    // Marca vacía o solo con espacios → "Genérica"
    private fun validarMarca(marca: String): String = if (marca.isNotBlank()) marca else "Genérica"

    // open: las subclases pueden sobrescribirlo y sumar sus propios recargos
    open fun calcularPrecioFinal(): Double {
        // when como expresión: su resultado se guarda en una variable
        val recargoAño = when (añoFabricacion) {
            in 2024..2025 -> 500.0
            in 2020..2023 -> 200.0
            else -> 0.0
        }
        val recargoModelo = when (modelo) {
            "Deportivo" -> 1000.0
            "Familiar" -> 300.0
            else -> 0.0
        }
        return precioBase + recargoAño + recargoModelo
    }

    override fun toString(): String =
        "$marca $modelo ($añoFabricacion, ${color.displayName}): ${calcularPrecioFinal()} €"
}
```

#### `Ejercicio-5/src/Coche.kt`

```kotlin
// Los parámetros sin val/var solo se reciben para pasárselos al constructor de Vehiculo
class Coche(
    marca: String = "Genérica",
    modelo: String = "Desconocido",
    añoFabricacion: Int = 2020,
    precioBase: Double = 10000.0,
    color: Color = Color.BLANCO,
    val numPuertas: Int = 4
) : Vehiculo(marca, modelo, añoFabricacion, precioBase, color) {

    // Precio del vehículo (con sus recargos) + 200 € si tiene 2 puertas
    override fun calcularPrecioFinal(): Double {
        val precio = super.calcularPrecioFinal()
        return if (numPuertas == 2) precio + 200 else precio
    }
}
```

#### `Ejercicio-5/src/Motocicleta.kt`

```kotlin
class Motocicleta(
    marca: String = "Genérica",
    modelo: String = "Desconocido",
    añoFabricacion: Int = 2020,
    precioBase: Double = 10000.0,
    color: Color = Color.BLANCO,
    val cilindrada: Int = 125,
    val esElectrica: Boolean = false
) : Vehiculo(marca, modelo, añoFabricacion, precioBase, color) {

    // Precio del vehículo + 15 % si pasa de 500 cc + 300 € si es eléctrica
    override fun calcularPrecioFinal(): Double {
        var precio = super.calcularPrecioFinal()
        if (cilindrada > 500) precio *= 1.15
        if (esElectrica) precio += 300
        return precio
    }
}
```

#### `Ejercicio-5/src/Main.kt`

```kotlin
fun main() {
    // El array es de tipo Array<Vehiculo>: cabe cualquier subclase (polimorfismo)
    val vehicles = arrayOf(
        Coche("BMW", "Deportivo", 2024, 150000.0, Color.NEGRO, 4),
        Coche("Toyota", "Familiar", 2022, 15000.0, Color.ROJO, 4),
        Coche("Ford", "Super Deportivo", 2025, 250000.0, Color.BLANCO, 2),
        Motocicleta("Honda", "Deportivo", 2014, 10000.0, Color.NEGRO, 125, false),
        Motocicleta("BMW", "Otro", 1950, 30000.0, Color.AZUL, 350, false),
        Motocicleta("Yamaha", "Deportivo", 2025, 15000.0, Color.GRIS, 399, true),
        Vehiculo("Ford", "Genérico", 1999, 5000.0),
        Vehiculo("Peugeot", "Deportivo", 2025, 155000.0),
        Vehiculo("Seat", "Genérico", 2000, 10000.0),
        Vehiculo("Cupra", "Familiar", 2013, 10000.0),
    )

    var totalMotos = 0.0
    var totalCoches = 0.0
    var total = 0.0

    for (vehicle in vehicles) {
        // Se ejecuta la versión de calcularPrecioFinal() del tipo REAL del objeto
        val precio = vehicle.calcularPrecioFinal()
        total += precio
        when (vehicle) {
            is Coche -> totalCoches += precio
            is Motocicleta -> totalMotos += precio
        }
        println(vehicle)
    }

    println()
    println("Precio de los vehículos (separados por tipo)")
    println("\tPrecio total motocicletas: $totalMotos €")
    println("\tPrecio total coches: $totalCoches €")
    println("\tPrecio total de todos los vehículos: $total €")
}
```

> [!tip] Salida por consola
> ```text
> BMW Deportivo (2024, Negro): 151500.0 €
> Toyota Familiar (2022, Rojo): 15500.0 €
> Ford Super Deportivo (2025, Blanco): 250700.0 €
> Honda Deportivo (2014, Negro): 11000.0 €
> BMW Otro (1950, Azul): 30000.0 €
> Yamaha Deportivo (2025, Gris): 16800.0 €
> Ford Genérico (1999, Blanco): 5000.0 €
> Peugeot Deportivo (2025, Blanco): 156500.0 €
> Seat Genérico (2000, Blanco): 10000.0 €
> Cupra Familiar (2013, Blanco): 10300.0 €
>
> Precio de los vehículos (separados por tipo)
> 	Precio total motocicletas: 57800.0 €
> 	Precio total coches: 417700.0 €
> 	Precio total de todos los vehículos: 657300.0 €
> ```

> [!tip] Comprobación a mano de dos casos
> - **Ford Super Deportivo (coche, 2025, 2 puertas):** 250000 + 500 (año) + 0 (el modelo no es exactamente `"Deportivo"`) + 200 (2 puertas) = **250700 €**.
> - **Yamaha (moto eléctrica, 2025, 399 cc):** 15000 + 500 (año) + 1000 (deportivo) = 16500; no pasa de 500 cc, así que no hay 15 %; + 300 (eléctrica) = **16800 €**.

### Explicación paso a paso
1. **`Color`**: con `val displayName`, cada constante guarda su texto y se puede usar en `toString()` (`color.displayName`).
2. **Validación en `Vehiculo`**: `marca` y `añoFabricacion` llegan como parámetros sin `val` (no se guardan tal cual). Las propiedades del mismo nombre se inicializan con el resultado de validarlos. Daría lo mismo hacerlo en un bloque `init`; aquí va directamente en la declaración.
3. **Los `when`**: cada uno devuelve un recargo (`500.0`, `200.0` o `0.0` con `else`) que se guarda en un `val`, y el precio final es la suma de las tres partes. El `else` es obligatorio cuando el `when` se usa como expresión y no cubre todos los casos.
4. **`Coche` y `Motocicleta`** reciben los datos comunes y se los pasan al constructor del padre (`: Vehiculo(marca, modelo, …)`). Solo guardan como propiedad lo suyo (`numPuertas`, `cilindrada`, `esElectrica`).
5. **`super.calcularPrecioFinal()`**: cada subclase parte del precio ya calculado por `Vehiculo` (con sus recargos) y añade su regla. Si mañana cambia el recargo por año, solo se toca `Vehiculo`.
6. **Polimorfismo en `main`**: `vehicles` es un `Array<Vehiculo>`, pero en cada vuelta `vehicle.calcularPrecioFinal()` ejecuta la versión del tipo real (coche, moto o vehículo). El `when (vehicle) { is Coche -> … }` sustituye al `if … else if` para repartir los totales.

---
## Esquema resumen de conceptos clave

| Concepto | Sintaxis | Comportamiento |
| --- | --- | --- |
| Sobrecarga de operador | `operator fun minus(other: Point)` | `a - b` se traduce a `a.minus(b)` |
| Extension function | `fun Double.toPoint(y: Double)` | Se llama como un método de `Double`; `this` es el receptor |
| Función infija | `infix fun …` | `5.0 toPoint 7.0` = `5.0.toPoint(7.0)` |
| Tipo función con receptor | `NotificacionBuilder.() -> Unit` | Dentro de la lambda, `this` es el builder |
| Ejecutar lambda con receptor | `builder.configure()` · `apply(configure)` | Ejecuta la lambda sobre el objeto |
| Receptor nullable | `fun List<Int?>?.f()` | Se puede llamar sobre `null`; dentro `this` puede ser `null` |
| Llamada segura + Elvis | `this?.filterNotNull()?.sum() ?: 0` | Si algo es `null`, se corta la cadena y se usa `0` |
| `when` como expresión | `val r = when (x) { … else -> 0.0 }` | Devuelve un valor; necesita `else` si no cubre todo |
| Propiedad en un enum | `enum class Color(val displayName: String)` | Sin `val`, el parámetro no se guarda |
| Herencia | `open class` · `open fun` · `override fun` | Todo es `final` por defecto |
| Llamar al padre | `super.calcularPrecioFinal()` | Reutiliza el cálculo y se añade lo propio |
| Comprobación de tipo | `is Coche` | Comprueba el tipo real en tiempo de ejecución |
| _Sealed class_ (ej. 4, propuesta) | `sealed class OperationResult<out T>` | Hijas cerradas: `when` sin `else` |
| Covarianza + `Nothing` (ej. 4, propuesta) | `<out T>` · `OperationResult<Nothing>` | `Error` vale como resultado de cualquier tipo |

## Relaciones

- [[03 - Funciones]] · [[04 - Estructuras básicas]] · [[05 - Operaciones con tipos nullables]] · [[10 - Programación funcional]] · [[11 - Colecciones]]
- [[06 - POO I]] · [[07 - POO II]] · [[08 - POO III]]
- Otros exámenes de 2025-26: [[Examen_2025-26_-_Android_StockKeeper_RA1-RA2_(1T)]] · [[Examen_2025-26_-_Compose_CallApp_RA3_(2T)]] · [[Examen_2025-26_-_Compose_API_REST_RA3-RA4_(2T)]]

## Para repasar

- [ ] Sé sobrecargar un operador con `operator fun` y decir a qué método se traduce cada símbolo.
- [ ] Sé escribir una _extension function_ y hacerla `infix`.
- [ ] Sé declarar un parámetro de tipo función con receptor y ejecutarlo sobre un objeto (`obj.lambda()` o `apply`).
- [ ] Sé encadenar `?.` y `?:` sobre un receptor nullable.
- [ ] Sé ver que un `when` cuyo resultado no se guarda **no cambia nada** (el aviso `expression is unused` lo delata).
- [ ] Sé validar parámetros del constructor antes de guardarlos en propiedades.
- [ ] Sé usar `open`, `override` y `super` en una jerarquía de clases.
- [ ] (Propuesta del ej. 4) Sé escribir una _sealed class_ genérica con `out T` y recorrerla con un `when` sin `else`.
