---
asignatura: Optativa
tema: 23
tipo: tema
estado: completo
fecha: 2026-11-18
tags:
  - DAM/tema
  - DAM/optativa/android-room
---

# 23 · Room

> [!info] Asignatura
> **Optativa** · [[DAM/Programacion_Multimedia_y_Dispositivos_Moviles/Indice|temario en Programación Multimedia y Dispositivos Móviles]] · Tema 23 · Android (vistas)
> Tema anterior: [[22 - Corutinas]]

> [!info] Material de referencia
> [Room](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/244507/mod_resource/content/6/a23%20-%20Room/)

> [!note] Correcciones respecto a los apuntes del aula
> En los apuntes el código venía en una sola línea; aquí está reconstruido con su sangrado. Se han corregido cuatro erratas que no compilaban: la coma que faltaba tras `tableName = "books"`, la comilla de `"user_id"`, el espacio que faltaba entre `user` y `JOIN` en la consulta del mapa y el comentario `#` (de TOML) dentro de un `build.gradle.kts`, que pasa a `//`. Además, el texto de los apuntes nombra `builder()`, `default` y `targetEntity` donde el código usa `build()`, `defaultValue` y `entity`: aquí se usa el nombre del código, que es el real.

## Índice del tema

- [[#1. La librería Room]]
- [[#2. Dependencias y coordinación de versiones]]
- [[#3. Configuración]]
- [[#4. Elementos principales]]
- [[#5. Entidades]]
	- [[#5.1 Nombre de la tabla]]
	- [[#5.2 Nombre de un campo]]
	- [[#5.3 Clave primaria]]
	- [[#5.4 Campo NOT NULL]]
	- [[#5.5 Campo con valor por defecto]]
	- [[#5.6 Índices]]
	- [[#5.7 Campo UNIQUE]]
	- [[#5.8 Foreign keys]]
	- [[#5.9 Ignorando propiedades]]
- [[#6. DAOs]]
	- [[#6.1 Inserción de entidades]]
	- [[#6.2 Actualización de entidades]]
	- [[#6.3 Eliminación de entidades]]
	- [[#6.4 Consulta de entidades y vistas]]
	- [[#6.5 Operaciones sobre clases que no sean una entidad]]
	- [[#6.6 Uso de corrutinas]]
- [[#7. Database]]
	- [[#7.1 Anotación @Database]]
	- [[#7.2 Datos iniciales]]
- [[#8. Consultas que retornan un mapa]]
- [[#9. Depuración de la base de datos]]

---

## 1. La librería Room

Room es una librería desarrollada por Google que proporciona una capa de abstracción sobre SQLite con el objetivo de permitir un acceso fluido a la base de datos, aprovechando al mismo tiempo toda la potencia de SQLite.

---

## 2. Dependencias y coordinación de versiones

Room analiza las anotaciones que definiremos (`@Entity`, `@Dao`, `@Query`), leyendo directamente los metadatos internos de las clases generadas por el compilador de Kotlin. Por lo tanto, si usamos una versión de Kotlin demasiado moderna, el procesador de Room no entiende las estructuras del lenguaje moderno; si usamos una versión de Kotlin demasiado nueva respecto a KSP, el procesador falla al leer los símbolos. Room utiliza **KSP** (*Kotlin Symbol Processing*) para generar código. Por tanto, es de vital importancia **coordinar las versiones de Kotlin, KSP y Room**.

Como los procesadores de Room y KSP se ejecutan durante la compilación, requieren que sus versiones estén estrictamente alineadas con la versión de **Android Gradle Plugin** (AGP).

A partir de AGP 9.0, Google integró el compilador de Kotlin dentro del propio plugin de Android. Esto obliga a que KSP y AGP estén sincronizados para que KSP sepa dónde encontrar los archivos fuente (*source sets*) y las variantes de compilación (Debug/Release) sin generar errores de tareas duplicadas.

Además, si nuestro `compileSdk` es inferior al que usó Google para compilar Room, Gradle bloqueará la compilación porque no encuentra las definiciones de esas APIs nuevas.

En la rama 2.X, Room nació pensado para Java y *callbacks* tradicionales; `room-ktx` era una capa extra con extensiones para soportar `suspend` y `Flow`. En Room 3.0, Google reescribió el núcleo desde cero pensado para Kotlin Multiplatform (*coroutines-first*), por lo que las corrutinas dejaron de ser un añadido opcional y pasaron a formar parte del `room3-runtime` base.

Históricamente, Room dependía de las clases internas del sistema operativo Android (`SupportSQLite`), lo que impedía usar Room fuera de Android (como en iOS o Desktop) y hacía que nuestra app dependiera de la versión de SQLite que tuviera instalada el teléfono del usuario (un Android antiguo tiene un SQLite viejo con menos funciones). Por este motivo, a partir de la versión 3.0.X de Room deberemos agregar una dependencia de `androidx.sqlite` para indicar la versión de SQLite que queremos usar. Tenemos dos opciones:

- `sqlite-framework`: usa el motor SQLite que ya trae el teléfono Android (pesa 0 KB extra, pero varía según la versión de Android del usuario).
- `sqlite-bundled`: empaqueta dentro de tu APK una versión moderna, idéntica y controlada de SQLite compilada en C++, y garantiza que tus consultas SQL funcionen exactamente igual en cualquier versión de Android y en otras plataformas KMP.

| Qué necesitas configurar / añadir | Room 2.8.5 (rama clásica / mantenimiento) | Room 3.0.3 (estable actual) | Room 3.1.0-alpha03 (experimental) |
| --- | --- | --- | --- |
| **1. Requisitos previos en tu proyecto** | • **AGP:** `9.0.0+` (o `8.13.x`)<br>• **Kotlin:** `2.1.20` – `2.2.x`<br>• **KSP:** `2.3.5+` (`com.google.devtools.ksp`)<br>• **SDK:** `minSdk 23` / `compileSdk 35+` | • **AGP:** `9.2.0+`<br>• **Kotlin:** `2.2.10` – `2.3.x`<br>• **KSP:** `2.3.10+` (KAPT ya no funciona)<br>• **SDK:** `minSdk 23` / `compileSdk 36` | • **AGP:** `9.4.0+`<br>• **Kotlin:** `2.3.20+`<br>• **KSP:** `2.3.14+`<br>• **SDK:** `minSdk 23` / `compileSdk 36` |
| **2. Plugin de Room (opcional, para esquemas)** | `id("androidx.room")` versión `2.8.5` | `id("androidx.room3")` versión `3.0.3` | `id("androidx.room3")` versión `3.1.0-alpha03` |
| **3. Dependencia base (`implementation`)** | `androidx.room:room-runtime:2.8.5` | `androidx.room3:room3-runtime:3.0.3` | `androidx.room3:room3-runtime:3.1.0-alpha03` |
| **4. Soporte de corrutinas (`implementation`)** | `androidx.room:room-ktx:2.8.5` | *No se añade* (ya viene integrado en `room3-runtime`) | *No se añade* (ya viene integrado en `room3-runtime`) |
| **5. Procesador de anotaciones (`ksp`)** | `androidx.room:room-compiler:2.8.5` | `androidx.room3:room3-compiler:3.0.3` | `androidx.room3:room3-compiler:3.1.0-alpha03` |
| **6. Driver de SQLite (`implementation`)** | *No es obligatorio declararlo* (usa el del sistema Android por defecto) | **Obligatorio elegir uno (`2.7.0`):**<br>• `androidx.sqlite:sqlite-bundled:2.7.0` (recomendado/KMP)<br>• `androidx.sqlite:sqlite-framework:2.7.0` (nativo Android) | **Obligatorio elegir uno (`2.8.0-alpha03`):**<br>• `androidx.sqlite:sqlite-bundled:2.8.0-alpha03`<br>• `androidx.sqlite:sqlite-framework:2.8.0-alpha03` |
| **7. Módulos extra opcionales (`implementation`)** | • `androidx.room:room-paging:2.8.5`<br>• `androidx.room:room-rxjava3:2.8.5`<br>• `androidx.room:room-guava:2.8.5` | • `androidx.room3:room3-paging:3.0.3`<br>• `androidx.room3:room3-livedata:3.0.3`<br>• `androidx.room3:room3-rxjava3:3.0.3` | • `androidx.room3:room3-paging:3.1.0-alpha03`<br>• `androidx.room3:room3-livedata:3.1.0-alpha03` |
| **8. Dependencia para tests (`testImplementation`)** | `androidx.room:room-testing:2.8.5` | `androidx.room3:room3-testing:3.0.3` | `androidx.room3:room3-testing:3.1.0-alpha03` |

---

## 3. Configuración

Lo primero que debemos hacer es agregar las versiones, las librerías y los plugins que vamos a usar a nuestro archivo `libs.versions.toml`:

**Archivo `libs.versions.toml` del proyecto**

```toml
[versions]
# ...
# --- OBLIGATORIOS (Base del proyecto) ---
ksp = "2.3.10"
# agp = "9.2.0" # O superior (9.2.x - 9.5.x)
room = "3.0.3"
sqlite = "2.7.0"

[libraries]
# ...
# --- OBLIGATORIOS ---
# Motor principal de Room 3 (ya incluye Coroutines y Flow)
androidx-room-runtime = { group = "androidx.room3", name = "room3-runtime", version.ref = "room" }
# Procesador de anotaciones para KSP
androidx-room-compiler = { group = "androidx.room3", name = "room3-compiler", version.ref = "room" }

# --- OBLIGATORIO ELEGIR UNO DE LOS DOS DRIVERS ---
# Opción 1 (Recomendada): Empaqueta SQLite moderno en tu APK (idéntico en todos los Android)
androidx-sqlite-bundled = { group = "androidx.sqlite", name = "sqlite-bundled", version.ref = "sqlite" }
# Opción 2 (Alternativa): Usa el SQLite nativo que trae el teléfono (pesa 0 KB extra)
androidx-sqlite-framework = { group = "androidx.sqlite", name = "sqlite-framework", version.ref = "sqlite" }

# --- OPCIONALES (Módulos de integración y tests) ---
# Paginación con Paging 3
androidx-room-paging = { group = "androidx.room3", name = "room3-paging", version.ref = "room" }
# Soporte para LiveData clásico
androidx-room-livedata = { group = "androidx.room3", name = "room3-livedata", version.ref = "room" }
# Soporte para RxJava 3
androidx-room-rxjava3 = { group = "androidx.room3", name = "room3-rxjava3", version.ref = "room" }
# Utilidades para probar migraciones de base de datos en tests
androidx-room-testing = { group = "androidx.room3", name = "room3-testing", version.ref = "room" }

[plugins]
# ...
# --- OBLIGATORIOS ---
android-application = { id = "com.android.application", version.ref = "agp" }
ksp = { id = "com.google.devtools.ksp", version.ref = "ksp" }
# --- OPCIONAL (Muy recomendado para gestionar esquemas JSON de migraciones) ---
room = { id = "androidx.room3", version.ref = "room" }
```

Después debemos incluir los plugins deseados en el archivo `build.gradle.kts` a nivel de proyecto:

**Archivo `build.gradle.kts` del proyecto**

```kotlin
plugins {
    // ...
    // --- OBLIGATORIO ---
    alias(libs.plugins.ksp) apply false
    // --- OPCIONAL (Solo si usas el plugin de esquemas de Room) ---
    alias(libs.plugins.room) apply false
}
```

y después en el archivo `build.gradle.kts` del módulo debemos aplicar los plugins y además incluir las dependencias:

**Archivo `build.gradle.kts` del módulo**

```kotlin
plugins {
    // ...
    // --- OBLIGATORIO ---
    alias(libs.plugins.ksp)
    // --- OPCIONAL (Para exportar esquemas JSON automáticamente) ---
    alias(libs.plugins.room)
}

android {
    compileSdk {
        version = release(36) // Al menos 36 por el driver de sqlite 2.7.0
    }
    defaultConfig {
        minSdk = 23
        // ... resto de tu configuración
    }
    // --- OPCIONAL (Solo si haces tests instrumentados de migraciones) ---
    // Permite que los tests de androidTest lean los archivos JSON generados por el plugin de Room
    sourceSets {
        getByName("androidTest").assets.srcDirs("$projectDir/schemas")
    }
}

// --- OPCIONAL (Requiere tener aplicado el plugin 'alias(libs.plugins.room)') ---
// Define la carpeta donde Room guardará el historial de versiones de tus tablas en formato JSON
room3 {
    schemaDirectory("$projectDir/schemas")
}

dependencies {
    // --- OBLIGATORIOS ---
    implementation(libs.androidx.room.runtime)
    ksp(libs.androidx.room.compiler)

    // --- OBLIGATORIO ELEGIR UNO DE LOS DOS ---
    implementation(libs.androidx.sqlite.bundled)   // Recomendado
    // implementation(libs.androidx.sqlite.framework) // Alternativa nativa

    // --- OPCIONALES (Añade solo los que use tu arquitectura) ---
    implementation(libs.androidx.room.paging)      // Si usas Paging 3
    implementation(libs.androidx.room.livedata)    // Si usas LiveData
    implementation(libs.androidx.room.rxjava3)     // Si usas RxJava 3

    // --- OPCIONALES PARA TESTS ---
    testImplementation(libs.androidx.room.testing)        // Tests unitarios (JVM)
    androidTestImplementation(libs.androidx.room.testing) // Tests instrumentados (Emulador/Dispositivo)
}
```

> [!warning] La versión de KSP debe estar coordinada con la versión de AGP
> Es muy importante que la versión de KSP sea compatible con la versión de AGP, y que la versión de Room sea compatible con la versión de AGP.

---

## 4. Elementos principales

Room utiliza una serie de anotaciones para generar las clases necesarias para poder trabajar con una base de datos con un determinado esquema. Tendremos que definir tres tipos de componentes principales, que iremos estudiando poco a poco:

- **Entity** (entidad): corresponde a una clase modelo a la que añadimos una serie de anotaciones para que represente la estructura de una tabla. Para cada entidad se crea una tabla en la base de datos. Por defecto, para cada propiedad de la clase se crea un campo en la tabla. Definiremos tantas entidades como tablas posea nuestra base de datos.
- **Dao** (*data access object*, objeto de acceso a datos): corresponde a una interfaz o clase abstracta que define métodos con los que ejecutar consultas sobre la base de datos. Podemos crear distintos DAOs. Room usa esta interfaz para generar una clase concreta con la implementación real, que usaremos en nuestro código para realizar las consultas correspondientes.
- **Database** (base de datos): corresponde a una clase abstracta a la que añadimos una anotación para indicar los datos principales de la base de datos, como su versión y la lista de entidades que tendrá. Deberemos definir en esta clase una propiedad abstracta por cada Dao creado. Room usará esta clase para crear una clase concreta que corresponde a la base de datos.

```mermaid
flowchart LR
    E["@Entity<br>User"] -->|una tabla por entidad| DB["@Database<br>AppDatabase"]
    D["@Dao<br>UserDao"] -->|una propiedad abstracta por Dao| DB
    DB -->|Room.databaseBuilder ... build| R[Repositorio / ViewModel]
    R -->|llama a los métodos del Dao| D
```

---

## 5. Entidades

Cuando se anota una clase con la anotación `@Entity` y además dicha clase es referenciada en la propiedad `entities` de la anotación `@Database`, Room crea una tabla en la base de datos para dicha clase. Por defecto, se creará un campo en la tabla por cada propiedad de dicha clase.

**Definición de una entidad**

```kotlin
@Entity
data class User(
    // ...
)
```

Room exige una serie de restricciones respecto a los constructores y las propiedades de la clase entidad:

- Cada entidad debe tener o un constructor sin argumentos o un constructor cuyos parámetros coincidan con los campos especificados.
- No es necesario que el constructor reciba parámetros para todos los campos especificados, pero en ese caso la propiedad correspondiente al campo debe ser pública.
- Si una propiedad es `val`, Room deberá encontrar un constructor en el que se le asigne un valor inicial a dicha propiedad.
- Si queremos definir un constructor y que este no sea tenido en cuenta por Room, deberemos anotar dicho constructor con la anotación `@Ignore`.

### 5.1 Nombre de la tabla

La anotación `@Entity` puede contener una serie de propiedades; la más importante de ellas es `tableName`, en la que indicaremos el nombre con el que queremos que se cree la tabla correspondiente en la base de datos. Si no indicamos dicha propiedad, la tabla se creará con el mismo nombre que la clase.

> [!note] SQLite y las mayúsculas
> Los nombres de las tablas en SQLite no distinguen entre mayúsculas y minúsculas.

**Indicación del nombre para la tabla**

```kotlin
@Entity(tableName = "users")
data class User(
    // ...
)
```

### 5.2 Nombre de un campo

Usaremos la anotación `@ColumnInfo` y su atributo `name = "nombre_columna"` para indicar el nombre que debe tomar el campo que se crea en la tabla para una determinada propiedad de la clase. Si no usamos esta anotación, el campo se creará con el mismo nombre que la propiedad.

> [!tip] Usa siempre `@ColumnInfo`
> Así, si cambiamos el nombre de una propiedad de la clase, ello no supone un cambio del esquema de la base de datos ni implica una migración.

**Indicación del nombre para un campo**

```kotlin
@Entity(tableName = "users")
data class User(
    @ColumnInfo(name = "first_name")
    val firstName: String?,
    // ...
)
```

### 5.3 Clave primaria

Para toda clase anotada con `@Entity` debemos especificar qué propiedad (o propiedades) debe actuar como clave primaria de la tabla que va a crearse.

Si la clave primaria va a corresponder a una única propiedad, podemos usar la anotación `@PrimaryKey` en la definición de dicha propiedad.

**Clave primaria de un solo campo**

```kotlin
@Entity(tableName = "users")
data class User(
    @PrimaryKey
    @ColumnInfo(name = "id")
    val id: Int,
    // ...
)
```

Si queremos que el valor de la clave primaria sea autogenerado, debemos especificar en la anotación `@PrimaryKey` la propiedad `autoGenerate = true`, y la propiedad de la clase debe ser `Int` o `Long`. En este caso, cuando queramos insertar un registro en la tabla deberemos suministrar el valor `0` para dicho campo. Por este motivo, estableceremos el valor `0` como valor por defecto para la propiedad.

**Clave primaria de un solo campo autogenerado**

```kotlin
@Entity(tableName = "users")
data class User(
    @PrimaryKey(autoGenerate = true)
    val id: Long,
    // ...
)
```

> [!tip] En la práctica
> El texto recomienda dar el valor por defecto `0`: `val id: Long = 0`. Así puedes crear `User(firstName = …)` sin pasar el `id` y Room le asigna uno al insertar.

Si la clave primaria es compuesta, entonces debemos especificar la clave mediante la propiedad `primaryKeys` de la anotación `@Entity`, que recibe un array con los nombres de los campos que forman parte de la clave primaria:

**Clave primaria compuesta**

```kotlin
@Entity(
    tableName = "users",
    primaryKeys = ["firstName", "lastName"]
)
data class User(
    val firstName: String,
    val lastName: String,
)
```

### 5.4 Campo NOT NULL

En Kotlin, si el tipo de una propiedad de la clase no es *nullable*, el campo correspondiente de la tabla se creará como `NOT NULL`. Si es de un tipo *nullable*, entonces el campo correspondiente de la tabla podrá contener `NULL`.

**Campos NOT NULL**

```kotlin
@Entity
data class User(
    // ...
    @ColumnInfo(name = "first_name")
    val firstName: String?,
    @ColumnInfo(name = "last_name")
    val lastName: String?,
    @ColumnInfo(name = "zip_code")
    val zipCode: String
)
```

En el ejemplo anterior el campo `zip_code` será creado como `NOT NULL`, mientras que los campos `first_name` y `last_name` podrán contener `NULL`.

> [!note] Comparación con Java
> Si estuviéramos usando Java, deberíamos usar la anotación `@NotNull` para indicar que se cree en la tabla el campo correspondiente como `NOT NULL`.

### 5.5 Campo con valor por defecto

Si queremos que el campo creado en la tabla para una determinada propiedad de la entidad tenga un valor por defecto, podemos usar la propiedad `defaultValue` de la anotación `@ColumnInfo`, que recibirá una cadena con el valor por defecto, cuyo valor debe ser compatible con el tipo del campo.

**Campos con valor por defecto**

```kotlin
@Entity
data class User(
    // ...
    @ColumnInfo(name = "zip_code", defaultValue = "12345")
    val zipCode: String?
)
```

### 5.6 Índices

Si queremos establecer un índice sobre un campo simple, que mejora la búsqueda de registros a partir de este, podemos usar la propiedad `index = true` de la anotación `@ColumnInfo` sobre la propiedad correspondiente:

**Índice de un solo campo**

```kotlin
@Entity
data class User(
    // ...
    @ColumnInfo(
        name = "last_name",
        index = true
    )
    val lastName: String?
)
```

Si se trata de un índice formado por varios campos, entonces tendremos que especificarlo en la anotación `@Entity`, usando su atributo `indices`, que recibe un array de objetos `Index`, para cada uno de los cuales podemos definir el atributo `name` para indicar el nombre del índice, y el atributo `value`, que recibe un array con los nombres de los campos que forman parte del índice.

**Índice de varios campos**

```kotlin
@Entity(
    tableName = "users",
    indices = [
        Index(
            name = "USERS_LAST_NAME_ADDRESS_INDEX",
            value = ["last_name", "address"]
        )
    ]
)
data class User(
    // ...
    @ColumnInfo(name = "last_name")
    val lastName: String,
    @ColumnInfo(name = "address")
    val address: String
)
```

### 5.7 Campo UNIQUE

Si queremos que un determinado campo de la tabla sea único, es decir, que no pueda contener valores repetidos en los registros de la tabla, deberemos definir un índice para dicho campo y establecer que el valor del índice sea único. Para ello deberemos definir el índice en el atributo `indices` de la anotación `@Entity`, incluso aunque se trate de un campo individual, tal y como hemos visto anteriormente, pero esta vez para el índice indicaremos el atributo `unique = true`:

**Índice único. Campo UNIQUE**

```kotlin
@Entity(
    tableName = "users",
    indices = [
        Index(
            name = "USERS_INDEX_NAME_UNIQUE",
            value = ["first_name", "last_name"],
            unique = true
        )
    ]
)
data class User(
    // ...
    @ColumnInfo(name = "first_name")
    val firstName: String,
    @ColumnInfo(name = "last_name")
    val lastName: String
)
```

### 5.8 Foreign keys

Room también nos permite especificar que un determinado campo sea clave ajena (*foreign key*), estableciendo su relación con un campo de otra tabla.

Para ello usaremos el atributo `foreignKeys` de la anotación `@Entity`, que recibe un array de objetos `ForeignKey`, para cada uno de los cuales podemos especificar los siguientes atributos:

- `entity`: clase de la entidad (tabla) con la que está relacionada.
- `parentColumns`: array con los nombres de los campos de la tabla ajena con los que están relacionados los campos de esta tabla que forman parte de la *foreign key*.
- `childColumns`: array con los nombres de los campos de esta tabla que forman parte de la *foreign key*.
- `onUpdate`: qué se debe hacer con los campos de esta tabla que forman parte de la *foreign key* cuando cambia el valor de los campos relacionados en el registro de la tabla ajena.
- `onDelete`: qué se debe hacer con los campos de esta tabla que forman parte de la *foreign key* cuando se elimina el registro asociado en la tabla ajena.

`onUpdate` y `onDelete` pueden recibir los siguientes valores, representados por constantes:

| Constante | Qué hace |
| --- | --- |
| `CASCADE` | Actualiza o elimina en cascada la entidad hija. |
| `SET_DEFAULT` | Pone el valor por defecto en la columna de la entidad hija. |
| `SET_NULL` | Pone el valor `null` en la columna de la entidad hija. |
| `RESTRICT` | No permite realizar la actualización o el borrado en la entidad padre. |
| `NO_ACTION` | No se lleva a cabo ninguna acción. **Es el valor por defecto.** |

**Foreign key**

```kotlin
@Entity(
    tableName = "books",
    foreignKeys = [
        ForeignKey(
            entity = User::class,
            parentColumns = ["id"],
            childColumns = ["user_id"],
            onUpdate = CASCADE,
            onDelete = RESTRICT
        )
    ]
)
class Book {
    // ...
    @ColumnInfo(name = "user_id")
    val userId: Int
}
```

### 5.9 Ignorando propiedades

Por defecto, Room crea en la tabla generada una columna por cada propiedad de la entidad asociada. Si nuestra entidad contiene propiedades para las que no queramos que se cree un campo en la tabla, deberemos anotarlas con `@Ignore`:

**Ignorando propiedades**

```kotlin
@Entity
data class User(
    // ...
    @Ignore val picture: Bitmap?
)
```

En el caso de que la entidad herede de otra clase la propiedad a ignorar, entonces tendremos que usar el atributo `ignoredColumns` de la anotación `@Entity`:

**Ignorando propiedades heredadas**

```kotlin
open class User {
    var picture: Bitmap? = null
}

@Entity(ignoredColumns = arrayOf("picture"))
data class RemoteUser(
    // ...
) : User()
```

---

## 6. DAOs

Las clases DAO son el componente principal de Room, ya que abstraen el acceso a la base de datos al resto de elementos de nuestra aplicación. Para crear estas clases usaremos la anotación `@Dao` en una clase abstracta o en una interfaz. Si se trata de una clase abstracta, esta podrá definir opcionalmente un constructor que recibe como único parámetro un objeto `RoomDatabase`.

Room usará dicha clase abstracta o interfaz, y las anotaciones usadas, para generar una clase que la herede o la implemente (dependiendo de si hemos usado una clase abstracta o una interfaz), que contendrá el código real de acceso a la base de datos.

Si queremos que la clase generada contenga métodos propios, aparte de los generados por Room, tendremos que definir la clase como abstracta y marcar como abstractos todos los métodos que anotemos con anotaciones de Room.

Room proporciona una serie de anotaciones para que le indiquemos exactamente qué queremos que haga cada método declarado en el Dao, como veremos a continuación.

### 6.1 Inserción de entidades

Podemos usar la anotación `@Insert` en un método de una clase Dao para indicar que queremos insertar un nuevo registro en una tabla. El método puede recibir como parámetro una entidad, un array de entidades, un `vararg` de entidades o una `List` de entidades. Estos métodos pueden optar por no retornar nada (`Unit`), o por retornar un `Long` con el `rowId` del registro insertado en la tabla. Si el método recibe varias entidades a insertar, en forma de *vararg*, array o lista, podrá retornar un `List<Long>` con los `rowIds` de los registros insertados.

Si la clave primaria de la tabla correspondiente es autoincremental (numérica autogenerada), el *rowid* corresponderá con el id proporcionado al nuevo registro:

**Inserción**

```kotlin
@Dao
interface UserDao {
    @Insert
    suspend fun insertUser(user: User): Long

    @Insert
    suspend fun insertUsers(vararg users: User): List<Long>

    @Insert
    suspend fun insertUserList(user: List<User>): List<Long>

    // ...
}
```

Podemos especificar `@Insert(onConflict = estrategia)` para indicar la estrategia que se debe seguir en caso de conflicto en la inserción, cuyo valor debe ser una de las siguientes constantes:

- `OnConflictStrategy.ABORT`: cancela la sentencia pero preserva los resultados anteriores si está dentro de una transacción, manteniendo la transacción viva. **Es el valor por defecto.**
- `OnConflictStrategy.IGNORE`: similar a `ABORT`, pero los cambios realizados anteriormente en la misma sentencia se mantienen (por ejemplo, si se querían insertar 20 entidades y da fallo en la 18, las 17 anteriores son insertadas). Además, continúa con el resto de inserciones deseadas después del fallo (por ejemplo, se seguirán intentando de la 19 en adelante).
- `OnConflictStrategy.REPLACE`: si se produce un error por restricción de índice único, borra los registros existentes que lo provocan y después realiza la inserción.

### 6.2 Actualización de entidades

Usaremos la anotación `@Update` en un método de una clase Dao para indicar que queremos actualizar uno o más registros en una tabla. Esta anotación funciona únicamente sobre una entidad. La actualización se realiza sobre el registro de la tabla que contiene **la misma clave primaria** que la de la entidad suministrada.

El método puede recibir como parámetro una entidad, un `vararg` de entidades, un array de entidades o una lista de entidades. Podemos no retornar nada (`Unit`), o retornar un valor `Int` indicativo del número de registros actualizados.

**Actualización**

```kotlin
@Dao
interface UserDao {
    // ...

    @Update
    suspend fun updateUser(user: User): Int

    @Update
    suspend fun updateUsers(vararg users: User): Int

    @Update
    suspend fun updateUserList(users: List<User>): Int
}
```

### 6.3 Eliminación de entidades

Podemos usar la anotación `@Delete` en un método de una clase Dao para indicar que queremos eliminar uno o más registros en una tabla. Esta anotación funciona únicamente sobre una entidad. La eliminación se realiza sobre el registro de la tabla que contiene **la misma clave primaria** que la de la entidad suministrada.

El método puede recibir como parámetro una entidad, un `vararg` de entidades, un array de entidades o una lista de entidades. Podemos no retornar nada (`Unit`), o retornar un valor `Int` indicativo del número de registros eliminados.

**Eliminación**

```kotlin
@Dao
interface UserDao {
    // ...

    @Delete
    suspend fun deleteUser(user: User): Int

    @Delete
    suspend fun deleteUsers(vararg users: User): Int

    @Delete
    suspend fun deleteUserList(users: List<User>): Int
}
```

### 6.4 Consulta de entidades y vistas

Usaremos la anotación `@Query(consulta)` en un método de una clase Dao para indicar que queremos realizar cualquier tipo de consulta sobre la base de datos. La anotación recibe como parámetro la consulta SQL; Room la comprueba en tiempo de compilación y, si no es válida atendiendo al esquema de la base de datos, se muestra un error de compilación.

Room trata de realizar automáticamente el mapeo desde el cursor retornado por la consulta hacia el tipo de retorno especificado para el método, lanzando un error en tiempo de ejecución si dicho mapeo no es posible.

Los parámetros recibidos por el método pueden ser usados, a su vez, como parámetros en la consulta anteponiendo el carácter `:` a su nombre en la especificación de la consulta. Si la asignación de valores no es posible, por ejemplo por tipos incompatibles, Room generará un error en tiempo de compilación.

Veamos algunos ejemplos:

**Consultas**

```kotlin
@Dao
interface UserDao {
    // ...

    @Query("SELECT * FROM users")
    suspend fun queryAllUsers(): List<User>

    @Query("SELECT * FROM users WHERE id = :userId")
    suspend fun queryUser(userId: Long): User?

    @Query("SELECT * FROM users WHERE id IN (:userIds)")
    suspend fun queryUsersByIds(userIds: List<Long>): List<User>

    @Query("SELECT * FROM users WHERE first_name LIKE :searchName")
    suspend fun queryUsersLikeName(searchName: String): List<User>

    @Query("SELECT * FROM users WHERE age IN (:ages) LIMIT :limitRecords")
    suspend fun queryUsersWithAgesLimited(ages: List<Int>, limitRecords: Int): List<User>
}
```

> [!warning] En `@Query` van los nombres de SQLite, no los de Kotlin
> A la hora de especificar la consulta en la anotación `@Query(consulta)` debemos usar los nombres de tablas y de campos de la base de datos SQLite y no los de la clase entidad. Es decir, debemos tener cuidado si hemos usado en la entidad la anotación `@Entity(tableName = "nombre_tabla")` o la anotación `@ColumnInfo(name = "nombre_columna")`: se escribe `first_name`, no `firstName`.

Otro aspecto importante es que la anotación `@Query()` no solo se puede usar para hacer consultas que retornen un conjunto de datos, sino además para realizar cualquier sentencia SQL válida, incluso aunque esta no retorne nada, o retorne un tipo primitivo:

**Consultas que no ejecutan SELECT**

```kotlin
@Dao
interface UserDao {
    // ...

    @Query("SELECT COUNT(*) FROM users")
    suspend fun queryUsersCount(): Int

    @Query("DELETE FROM users")
    suspend fun deleteAllUsers()
}
```

### 6.5 Operaciones sobre clases que no sean una entidad

Un aspecto muy interesante de `@Query` es que el tipo de retorno del método **no** tiene que ser necesariamente una entidad, sino que podemos crear cualquier clase POJO y usarla como tipo de retorno del método, siempre y cuando el mapeo desde el resultado de la consulta a dicho tipo sea posible.

Podemos usar esta técnica para, por ejemplo, mapear el resultado de consultas *inner join*, o consultas que no retornan todos los campos de una entidad.

En el siguiente ejemplo se crean dos clases de datos que no son entidades:

**Clases que no son entidades diseñadas para consultas**

```kotlin
data class UserName(
    @ColumnInfo(name = "id")
    val id: Long,
    @ColumnInfo(name = "first_name")
    val firstName: String,
    @ColumnInfo(name = "last_name")
    val lastName: String
)

data class UserPet(
    val userName: String,
    val petName: String
)
```

De hecho, la anotación `@ColumnInfo()` puede ser usada no solo en entidades anotadas con `@Entity()`, sino en cualquier clase, por lo que podemos usarla en las clases creadas exclusivamente para representar el resultado de una consulta.

Dichas clases pueden ser usadas como tipo de retorno de métodos del Dao:

**Consultas que no retornan entidades**

```kotlin
@Dao
interface UserDao {
    // ...

    @Query("SELECT id, first_name, last_name FROM users")
    suspend fun loadFullName(): List<UserName>

    @Query(
        "SELECT users.name AS userName, pets.name AS petName "
            + "FROM users, pets "
            + "WHERE users.id = pets.user_id"
    )
    suspend fun loadUserAndPetNames(): List<UserPet>
}
```

Por su parte, las anotaciones `@Insert`, `@Update` y `@Delete` proporcionan la propiedad `entity`, mediante la que especificar la clase que representa la tabla concreta sobre la que el método debe actuar. Esto nos va a permitir que el parámetro recibido por estos métodos no corresponda a una entidad completa, sino a un objeto de cualquier clase POJO, que es interpretado como una **entidad parcial**.

- En el caso de `@Insert`, el POJO recibido por el método puede contener un subconjunto de los campos de la tabla correspondiente, de manera que la inserción se llevará a cabo siempre que no se incumpla alguna restricción `NOT NULL` (es decir, que algún campo obligatorio no haya sido incluido en el POJO). Si la clave primaria de la tabla es autogenerada, entonces no es obligatorio que el POJO incluya este campo.
- En el caso de `@Update`, debemos tener en cuenta que el POJO debe incluir forzosamente el o los campos correspondientes a la clave primaria de la tabla.

**Actualización y eliminado sin recibir entidades**

```kotlin
@Dao
interface UserDao {
    // ...

    @Update(entity = User::class)
    suspend fun updateUserName(userName: UserName): Int

    @Delete(entity = User::class)
    suspend fun deleteUserName(userName: UserName): Int
}
```

### 6.6 Uso de corrutinas

Debemos tener en cuenta que **por defecto Room NO permite el acceso a la base de datos desde el hilo principal de la aplicación**, por lo que los métodos incluidos en el Dao deben ser ejecutados en un hilo secundario.

Para facilitarnos ese trabajo, Room permite trabajar con *suspend functions*. Así, en los ejemplos anteriores hemos definido nuestras funciones del Dao con la palabra `suspend`. Esto hará que automáticamente Room las ejecute en un hilo secundario (digamos que internamente llama a `withContext()` para cambiar a un *dispatcher* definido internamente). Además, si la función es de inserción, actualización o eliminación, hará que dicha operación no sea cancelable, incluso si se cancela el *coroutine scope* desde el que se inició la corrutina.

De igual forma, Room permite que una función de consulta retorne un `Flow<T>`. De esta manera la consulta se realizará automáticamente en un hilo secundario de un *dispatcher* interno, pero además, **cada vez que se modifiquen los registros de la tabla consultada, la consulta será ejecutada de nuevo** y su resultado será emitido a través del flujo, para que pueda ser recibido por la corrutina recolectora y, si es necesario, actualizar con los nuevos datos la interfaz de usuario.

**Suspend functions en métodos del Dao**

```kotlin
@Dao
interface UserDao {
    @Insert
    suspend fun insertStudent(student: Student)

    @Update
    suspend fun updateUser(user: User): Int

    @Delete
    suspend fun deleteUser(user: User): Int

    @Query("SELECT * FROM STUDENTS ORDER BY STU_NAME")
    fun queryAllStudents(): Flow<List<Student>>
}
```

> [!warning] Cuidado
> Cuando una función retorna un `Flow<T>` **NO** debemos marcarla como *suspending function* con la palabra `suspend`.

---

## 7. Database

### 7.1 Anotación @Database

Para representar la base de datos que debe ser creada, crearemos una clase abstracta a la que añadimos la anotación `@Database` para indicar los datos principales de la base de datos, como su versión y la lista de entidades que debe tener en cuenta a la hora de generar las tablas para la misma.

Además, deberemos definir en la clase una propiedad abstracta por cada DAO creado, que permita el acceso a un objeto de la clase generada para él.

Así, en nuestro proyecto RoomStudentList, definiríamos la siguiente clase:

**Definición de la base de datos**

```kotlin
@Database(entities = [User::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract val userDao: UserDao
}
```

Una vez definida la clase que representa la base de datos, en tiempo de ejecución deberemos indicar a Room que construya la base de datos en base a ella. Para ello, usaremos el patrón de diseño *builder*. Llamaremos al método estático `Room.databaseBuilder(applicationContext, databaseClass, databaseName)`. Este método retornará un objeto `RoomDatabase.Builder` que podremos usar para establecer configuraciones adicionales para la construcción de la base de datos. Finalmente, cuando queramos construirla, llamaremos al método `build()` del objeto `RoomDatabase.Builder`, que construirá la base de datos y nos la retornará en forma de objeto de la clase que representa la base de datos.

Por ejemplo, en el caso de nuestro proyecto haremos:

**Construcción del objeto base de datos**

```kotlin
val db: AppDatabase = Room.databaseBuilder(
    context.applicationContext,
    AppDatabase::class.java,
    "app_database"
).build()
```

La base de datos será construida únicamente la primera vez que accedamos a ella. Las siguientes veces que accedamos, como ya existe el fichero correspondiente a la base de datos, no se volverá a ejecutar el proceso de construcción.

> [!important] Una sola instancia de `AppDatabase`
> **En nuestro código, este proceso de obtención del objeto `AppDatabase` debe ser realizado una única vez durante la ejecución de la aplicación**, ya que es costoso en tiempo. Por este motivo suele construirse la base de datos en el objeto `Application`.

Para ello, debemos crear una clase, por ejemplo llamada `App`, que extienda de `Application`, y definir en ella la base de datos:

**Clase Application**

```kotlin
class App : Application() {
    private val db: AppDatabase by lazy {
        Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java, "appdatabase"
        ).build()
    }
    // ...
}
```

Luego, en nuestro manifiesto, debemos indicar que dicha clase corresponde al atributo `android:name` de la etiqueta `<application>`:

**Manifiesto de la aplicación `AndroidManifest.xml`**

```xml
<application
    android:name=".App"
    ... >
```

Como consecuencia de ello, cuando se inicie la aplicación, automáticamente el sistema creará un objeto de dicha clase `App`.

Para acceder al objeto *application* desde una actividad usaremos la propiedad `application` de la clase `Activity`. Para acceder al objeto *application* desde un objeto `CreationExtras` recibido por un `ViewModelProvider.Factory`, deberemos usar `extras[APPLICATION_KEY]`, siendo `APPLICATION_KEY` una clave predefinida en `AndroidViewModelFactory`:

**Factoría de ViewModel que accede al objeto Application**

```kotlin
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY

val Factory = object : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>, extras: CreationExtras): T {
        val app: App = extras[APPLICATION_KEY] as App
        // ...
    }
}
```

> [!tip] Cómo encaja con lo dado
> Es la misma factoría de [[18 - ViewModel]]: la diferencia es que ahora saca el `App` de los `extras` para pasarle al repositorio el Dao de la base de datos.

### 7.2 Datos iniciales

Si queremos que se ejecuten una serie de sentencias SQL justo después de crear la base de datos, por ejemplo para añadir datos iniciales a algunas tablas, podemos especificar a la hora de construir el objeto `AppDatabase` un objeto que implemente la interfaz `RoomDatabase.Callback`, cuyo método `onCreate()` es llamado por el sistema cuando se crea la base de datos, pasándole como parámetro la base de datos ya abierta, de manera que podemos emplear este método para ejecutar las sentencias que creamos oportunas. Veamos un ejemplo:

**Ejecución de sentencias al crear la base de datos**

```kotlin
val db: AppDatabase = Room.databaseBuilder(
    context.applicationContext,
    AppDatabase::class.java,
    "app_database"
)
    .addCallback(object : Callback() {
        override fun onCreate(db: SupportSQLiteDatabase) {
            // Ejecutar sentencias SQL sobre db
            // o a través de los métodos de los Dao.
            // Si necesitamos un coroutine scope podemos usar GlobalScope o, mejor aún, un scope asociado a la aplicación.
        }
    })
    .build()
```

> [!warning] Aviso
> El *callback* que hayamos establecido con el método `addCallback()` será ejecutado cuando se cree la base de datos, y dicha creación se realizará de forma perezosa la primera vez que realicemos alguna operación con la base de datos. Por tanto, si queremos forzar a que se ejecute el *callback* en cuanto se inicie la aplicación, podemos simplemente realizar una consulta simple, lo que provocará que se ejecute el *callback*.

---

## 8. Consultas que retornan un mapa

Para las consultas que relacionan varias tablas, Room nos ofrece una alternativa muy interesante. Por ejemplo, supongamos que queremos obtener los datos de un usuario y también los datos de todos los libros que posee. En vez de crear una clase de datos especial para el mapeo, podemos indicarle a Room que la función retorne un `Map<User, List<Book>>` y él se encargará de hacer todo el trabajo sucio de mapeo por nosotros: obtendremos un mapa con una entrada por cada usuario, en la que la clave es el objeto `User` y el valor es una lista de objetos `Book`.

**Consultas que retornan un mapa**

```kotlin
@Query(
    "SELECT * FROM user " +
        "JOIN book ON user.id = book.user_id"
)
suspend fun loadUserAndBookNames(): Map<User, List<Book>>
```

---

## 9. Depuración de la base de datos

Android Studio integra una herramienta eficaz para depurar bases de datos, conocida como ***Database Inspector*** (inspector de base de datos), que nos permite inspeccionar, consultar y modificar la base de datos de nuestra aplicación mientras se está ejecutando.

Para acceder a ella, estando nuestra aplicación en ejecución, seleccionaremos el menú `View > Tool Windows > App Inspection > Pestaña Database Inspector`. La base de datos aparecerá en el panel correspondiente.

Para mostrar los datos de una tabla podemos hacer doble clic sobre ella. Si queremos ordenar por una columna determinada, debemos pulsar sobre la cabecera de dicha columna. Para modificar un dato haremos doble clic sobre él.

> [!note]- 🖼️ Imagen: Database Inspector
> En los apuntes del aula hay aquí una imagen; solo se ve con la sesión iniciada: [abrir imagen](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/244507/mod_resource/content/6/files/db-inspector-window.png)

- Si nuestra aplicación está observando los cambios que realizamos, por ejemplo con un `Flow<T>`, cualquier cambio que hagamos en los datos desde el inspector implicará la actualización de la aplicación. Si nuestra aplicación no observa cambios, solo veremos estos reflejados cuando volvamos a ejecutar la aplicación.
- Si queremos que los cambios que realizamos a través de la aplicación se reflejen inmediatamente en las tablas del inspector, debemos marcar la opción `Live updates`, en cuyo caso la tabla en el inspector se volverá de solo lectura, no permitiendo realizar cambios desde ella. Otra opción es no activarla y pulsar cuando queramos el icono de `Refresh` para actualizar los datos que muestra el inspector.
- El inspector nos permite ejecutar consultas sobre nuestra base de datos. De hecho, en el código del DAO de nuestra aplicación aparecen unos iconos que nos permiten ejecutar las consultas de dicho DAO.
- También podemos crear en el inspector una nueva pestaña de consulta y escribir y ejecutar en ella la consulta que queramos. Los resultados de la consulta no son de solo lectura.
- Podemos continuar inspeccionando nuestra base de datos incluso si el proceso de la aplicación se ha desconectado.
- Finalmente, tenemos distintas opciones de exportación de la base de datos, o de sus tablas de forma individual, a través de los iconos correspondientes, permitiéndonos por ejemplo exportar a SQL.

---

## Esquema resumen de conceptos clave

| Concepto | Sintaxis | Comportamiento |
| --- | --- | --- |
| Room | `room3-runtime` + `room3-compiler` (KSP) + driver `sqlite-bundled` | Capa sobre SQLite; genera el código a partir de anotaciones. |
| Versiones | Kotlin · KSP · AGP · Room · `compileSdk` | Tienen que ir coordinadas o no compila. |
| Entidad | `@Entity(tableName = "users") data class User(…)` | Una tabla por entidad; un campo por propiedad. |
| Nombre de campo | `@ColumnInfo(name = "first_name")` | Desacopla el nombre de Kotlin del de la tabla. |
| Clave primaria | `@PrimaryKey(autoGenerate = true) val id: Long = 0` | Compuesta: `@Entity(primaryKeys = [...])`. |
| NOT NULL | Tipo no *nullable* (`String`) | `String?` admite `NULL`. |
| Valor por defecto | `@ColumnInfo(defaultValue = "12345")` | Valor del campo si no se indica. |
| Índice | `@ColumnInfo(index = true)` · `@Entity(indices = [Index(...)])` | Acelera búsquedas; `unique = true` → campo UNIQUE. |
| Clave ajena | `@Entity(foreignKeys = [ForeignKey(...)])` | `onUpdate`/`onDelete`: `CASCADE`, `SET_NULL`, `RESTRICT`… (`NO_ACTION` por defecto). |
| Ignorar | `@Ignore` · `@Entity(ignoredColumns = ...)` | La propiedad no genera columna. |
| Dao | `@Dao interface UserDao` | Room genera la implementación. |
| Insertar | `@Insert(onConflict = ...)` | Retorna `Long` (rowId) o `List<Long>`; `ABORT` por defecto. |
| Actualizar / borrar | `@Update` · `@Delete` | Por clave primaria; retornan `Int` (filas afectadas). |
| Consulta | `@Query("SELECT * FROM users WHERE id = :userId")` | Comprobada al compilar; `:param` enlaza parámetros. |
| Entidad parcial | `@Update(entity = User::class)` | Recibe un POJO con parte de los campos. |
| Corrutinas | `suspend fun …` · `fun …(): Flow<T>` (sin `suspend`) | Fuera del hilo principal; el `Flow` se reemite al cambiar la tabla. |
| Base de datos | `@Database(entities = [...], version = 1) abstract class AppDatabase : RoomDatabase()` | Una propiedad abstracta por Dao. |
| Construcción | `Room.databaseBuilder(ctx, AppDatabase::class.java, "nombre").build()` | Una sola vez, en `App : Application()` con `by lazy`. |
| `Application` | `android:name=".App"` · `extras[APPLICATION_KEY]` | Acceso al `App` desde la actividad y la factoría del ViewModel. |
| Datos iniciales | `.addCallback(object : Callback() { onCreate(...) })` | Se ejecuta al crear la BD (de forma perezosa). |
| Mapa | `Map<User, List<Book>>` | Room agrupa un JOIN sin clase intermedia. |
| Depuración | *Database Inspector* (App Inspection) | Ver, consultar y editar la BD en ejecución. |

## Relaciones

- Tema anterior: [[22 - Corutinas]] — `suspend`, `Flow`, `withContext` y los *dispatchers* que Room usa por dentro.
- [[18 - ViewModel]] — el repositorio y la factoría del `ViewModel` que reciben el Dao.
- [[20 - Listas]] — mostrar en un `RecyclerView` la lista que llega de la base de datos.
- Índice: [[DAM/Programacion_Multimedia_y_Dispositivos_Moviles/Indice|Índice de PMDM]]

## Para repasar

- [ ] Explicar qué es Room y por qué hay que coordinar Kotlin, KSP, AGP y Room.
- [ ] Configurar `libs.versions.toml` y los dos `build.gradle.kts` con Room 3 y el driver `sqlite-bundled`.
- [ ] Distinguir los tres componentes: Entity, Dao y Database.
- [ ] Definir una entidad con `tableName`, `@ColumnInfo`, `@PrimaryKey(autoGenerate = true)`, índices, UNIQUE y *foreign keys*.
- [ ] Escribir un Dao con `@Insert`, `@Update`, `@Delete` y `@Query` con parámetros `:param`.
- [ ] Recordar que en `@Query` van los nombres de la tabla y las columnas, no los de Kotlin.
- [ ] Saber cuándo usar `suspend` y cuándo retornar un `Flow` (sin `suspend`).
- [ ] Crear `AppDatabase` y construirla una sola vez en la clase `App`, registrada en el manifiesto.
- [ ] Acceder al `App` desde la factoría del `ViewModel` con `extras[APPLICATION_KEY]`.
- [ ] Cargar datos iniciales con `addCallback()` y depurar con el *Database Inspector*.
