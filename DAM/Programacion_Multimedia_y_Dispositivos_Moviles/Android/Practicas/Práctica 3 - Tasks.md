---
asignatura: Optativa
tema: 4-23
tipo: ejercicio
estado: completo
fecha: 2026-11-19
tags:
  - DAM/ejercicio
  - DAM/optativa/android-practicas
  - DAM/optativa/android-room
  - DAM/optativa/ejercicios
---

# Práctica 3 · Tasks

> [!info] Origen
> **Optativa** · [[DAM/Programacion_Multimedia_y_Dispositivos_Moviles/Indice|temario en Programación Multimedia y Dispositivos Móviles]] · Práctica evaluable de Android (vistas)  
> Práctica anterior: [[Práctica 2 - Login con Snackbar y diálogo]]  
> Enunciado original: [[Task]] · [[Tasks.pdf]]  
> Tutorial completo desde cero: [[Guía - Tutorial Tasks paso a paso]]  
> Apuntes en los que se apoya: [[23 - Room]] · [[18 - ViewModel]] · [[20 - Listas]] · [[22 - Corutinas]]

> [!note] Sobre la solución
> Solución desarrollada para esta nota (no viene de clase), con lo visto hasta el [[23 - Room|tema 23]] y el estilo del proyecto `HelloWorld` de los apuntes: paquete `es.iessaladillo.pedrojoya.<app>`, *layout* `main_activity.xml`, ViewBinding con `by lazy`, `setupViews()` y recursos con prefijo `main_`. Usa **Room 3.0.3** con el driver `sqlite-bundled`, como en los apuntes del tema 23. Compilada (AGP 9.5, KSP 2.3.14, `compileSdk = 37`, `minSdk = 27`) y probada en el emulador *Medium Phone* con API 37: agregar con el botón y con la tecla enviar, cambiar de categoría, completar, borrar con diálogo, deshacer, ocultar la zona de agregar y cerrar y abrir la app sin perder las tareas.
>
> El Kotlin lleva la explicación en comentarios y las funciones en orden de uso (primero las que se usan y después las que las llaman; `onCreate()` cierra la actividad). Es el mismo código que el proyecto, salvo un cambio.
>
> **Cambio respecto al proyecto (2026-11-24):** por indicación del profesor, `MainViewModel` solo recibe el `Repository` (ya no el `Application`) y su `Factory` es una clase anidada que recibe el repositorio y sobrescribe `create(modelClass)` **sin** `extras: CreationExtras`; la actividad se lo da con `(application as App).repository`. `MainUiEvent.ShowMessage` lleva los ids `R.string.…` y el dato del hueco (`messageArg`), y la actividad hace el `getString`. El proyecto de `Programas_clase/` sigue con la versión anterior.

> [!important] ¿Entra en el examen?
> Muy probablemente se parezca mucho. El examen del 1.er trimestre del curso pasado, [[Examen 2025-26 - Android StockKeeper RA1-RA2 (1T)]], es **el mismo esqueleto** con otro tema: lista con `RecyclerView`, base de datos con Room, diálogo de confirmación al borrar y `Snackbar` con deshacer. Si dominas esta práctica, el examen solo cambia la entidad y los campos. Lo que más pesa:
> 1. **Room de punta a punta**: entidad → Dao (`Flow` sin `suspend`, el resto `suspend`) → `AppDatabase` → `App` con `by lazy`.
> 2. **Repositorio + ViewModel + factoría** que recibe el repositorio (la actividad lo saca con `application as App`).
> 3. **`ListAdapter`** con dos botones por fila y su lambda.
> 4. **Diálogo → borrar → Snackbar con UNDO** mediante un `Channel` de eventos.
>
> Practica a hacerla **sin mirar**, empezando por el Paso 4 del tutorial (la capa de datos), que es lo que más se olvida.

---

## Práctica 3 · Tasks

> [!question] Enunciado
> Realiza la práctica descrita a continuación utilizando:
> - **ViewModel** en la capa de UI, de manera que la actividad esté dedicada tan solo a la interacción de usuario y a la presentación de datos en pantalla.
> - **Repositorio** en la capa de datos, que debe exponer métodos que sean *suspend functions* o que retornen *flows*.
> - **Room** como librería para la gestión de la fuente de datos, que debe ser una base de datos SQLite real.
>
> Realiza una aplicación Android llamada «Tasks» que permita al usuario gestionar sus tareas pendientes, permitiéndole crearlas, marcarlas como completadas, y eliminarlas una vez estén completadas.
>
> Inicialmente la lista de tareas está vacía y muestra una *emptyview*. Además, inicialmente se mostrará una zona superior donde el usuario podrá introducir una tarea y agregarla a la lista de tareas, de manera que se indique como pendiente (ver figura 1).
>
> A la hora de introducir una nueva tarea debemos tener en cuenta que, si no se ha introducido el texto de la tarea, no se podrá agregar. Además, cuando se está escribiendo el texto de la tarea, el teclado mostrará en el botón personalizable la opción de enviar, de manera que cuando se pulse se tratará de agregar la tarea. De igual forma, si se pulsa el botón con el icono de enviar se tratará de agregar la tarea.
>
> Cada tarea pertenece a una de las cuatro categorías existentes (*home*, *work*, *leisure*, *other*), representadas por cuatro iconos distintos (elige los iconos que quieras). Cuando en el cuadro de texto para agregar una tarea pulsamos sobre el icono, este cambia al icono correspondiente a la siguiente categoría.
>
> Cuando se agrega una tarea, esta debe quedar reflejada en la base de datos, con un campo textual que indique cuándo fue creada («Created at …»). Cada tarea en la lista incluye el icono de la categoría a la que pertenece. Cuando queramos indicar que una tarea se ha completado deberemos pulsar en el botón icónico del *check* en la tarea correspondiente en la lista (ver figura 2).
>
> Cuando la tarea se haya marcado como completada, esta habrá sido actualizada y, como consecuencia de ello, su campo textual mostrará «Completed at …» y no se mostrará el botón icónico de completar, sino el de eliminar. Por tanto, solo se podrán eliminar las tareas que previamente se hayan marcado como completadas. Cuando se quiera eliminar una tarea completada se pulsará sobre dicho botón icónico (ver figura 3).
>
> Al tratar de eliminar la tarea se mostrará un diálogo de confirmación (ver figura 4), de manera que, si se acepta, se borrará la tarea, mostrando un *snackbar* informativo que permite deshacer la operación (ver figura 5). Si el usuario pulsa la opción de «UNDO», se volverá a agregar la tarea estableciendo en su campo textual «Created at …» con el momento en el que se ha deshecho la operación. Si no se deshace la operación de eliminación, la tarea dejará de estar presente en la lista.
>
> La barra superior de la pantalla incluye un ítem de menú que permite ocultar / mostrar (conmutar la visibilidad) de la zona superior en la que se puede agregar una tarea. Si estando visible dicha zona pulsamos el ítem de menú, dicha zona se oculta (ver figura 6), y al contrario.
>
> Figuras 1 a 6 (vacía y escribiendo · tarea creada · completada · diálogo · snackbar · zona oculta):
>
> ![[android-practica3-vacia.png|150]] ![[android-practica3-creada.png|150]] ![[android-practica3-completada.png|150]] ![[android-practica3-dialogo.png|150]] ![[android-practica3-snackbar.png|150]] ![[android-practica3-menu.png|150]]

> [!info] Proyecto
> **Proyecto:** `PracticaTasks`  
> **Ruta fuente:** `/home/dublem/Documentos/Programas_clase/Programación Multimedia y para Dispositivos Móviles/Android/Practicas/Practica03_Tasks`

> [!note] Lo que se deduce de las capturas
> - La barra superior tiene el título centrado y **un solo icono** (≡) siempre visible: el que oculta y muestra la zona de agregar.
> - El cuadro de texto tiene la categoría como **icono de inicio** (a la izquierda) y, fuera del cuadro, un **botón redondo** con el icono de enviar.
> - Cada fila: icono de categoría · texto de la tarea · fecha (`dd/MM/yyyy HH:mm`) · **un** botón a la derecha: ✓ si está pendiente y 🗑 si está completada.
> - La *emptyview* es un icono de lista con «No tasks yet» en el centro.
> - En la figura 6 quedan una tarea pendiente y una completada a la vez: las completadas **no** desaparecen solas, solo al borrarlas.
>
> Decisiones que el enunciado deja abiertas: el botón de enviar se **deshabilita** mientras el texto está vacío (así «no se puede agregar»), y al deshacer la tarea vuelve con su mismo `id`, así que recupera su sitio en la lista.

### Clases y métodos introducidos
- **Room 3**: `@Entity`, `@PrimaryKey(autoGenerate = true)`, `@ColumnInfo`, `@Dao`, `@Insert(onConflict = …)`, `@Update`, `@Delete`, `@Query`, `@Database` y `Room.databaseBuilder(…).setDriver(BundledSQLiteDriver()).build()`.
- `Flow<List<Task>>` devuelto por el Dao: la lista se vuelve a emitir sola cada vez que cambia la tabla.
- Clase `App : Application()` registrada con `android:name=".App"`: un único objeto base de datos y un único repositorio para toda la app.
- `ViewModel` con `MutableStateFlow<MainState>`, `Channel<MainUiEvent>` y factoría `MainViewModel.Factory(repository)`, sin *extras*.
- `ListAdapter` + `DiffUtil.ItemCallback` con **dos** lambdas (completar y eliminar).
- `TextInputLayout` con `app:startIconDrawable` y `setStartIconOnClickListener { … }`.
- `MaterialButton` con estilo de botón icónico (`Widget.Material3.Button.IconButton…`).
- `MaterialToolbar` con `app:menu` y `setOnMenuItemClickListener { … }`.

> **Términos explicados:** [[23 - Room#5. Entidades|entidades]] · [[23 - Room#6. DAOs|DAOs]] · [[23 - Room#6.6 Uso de corrutinas|`suspend` y `Flow` en el Dao]] · [[23 - Room#7.1 Anotación @Database|`@Database` y la clase `App`]] · [[18 - ViewModel#2. Factoría de viewmodels|factoría]] · [[18 - ViewModel#4. Uso de StateFlow para contener el estado de la actividad en el ViewModel|`StateFlow`]] · [[18 - ViewModel#6. Envío de mensajes desde el ViewModel a la UI|`Channel` de eventos]] · [[20 - Listas#10. ListAdapter|`ListAdapter`]] · [[12 - App bar#2. MaterialToolbar|`MaterialToolbar`]] · [[13 - Menús#1. Recursos de menú|recursos de menú]] · [[07 - Mensajes emergentes#2. Snackbar|Snackbar]] · [[07 - Mensajes emergentes#3. Diálogos|diálogos]] · [[08 - Gestión de la entrada de texto#3. ImeOptions|tecla IME]] · [[04 - Vistas básicas I#7. TextInputLayout|`TextInputLayout`]] · [[09 - ViewGroups básicos#1. FrameLayout|`FrameLayout`]]

#### Ejemplo simple de funcionamiento
```kotlin
// Room: una entidad, un Dao que devuelve un Flow y la base de datos
@Entity(tableName = "tasks")
data class Task(@PrimaryKey(autoGenerate = true) val id: Long = 0, val description: String)

@Dao
interface TaskDao {
    @Query("SELECT * FROM tasks")
    fun queryAllTasks(): Flow<List<Task>>   // sin suspend: Flow

    @Insert
    suspend fun insertTask(task: Task): Long
}
```

```mermaid
flowchart LR
    A[MainActivity<br>clics y render] -->|onAddTask, onDeleteTask…| VM[MainViewModel<br>MainState + eventos]
    VM -->|state / events| A
    VM -->|suspend · Flow| R[Repository<br>DefaultRepository]
    R --> D[TaskDao]
    D --> DB[(AppDatabase<br>tasks.db)]
    DB -.->|la tabla cambia: Flow emite otra vez| VM
```

### Tutorial: cómo hacerla paso a paso

> [!tip] ¿Prefieres el tutorial largo?
> Este es el resumen. En [[Guía - Tutorial Tasks paso a paso]] cada paso trae el archivo completo explicado, las pruebas por requisito, los errores típicos y un plan para el examen.

> [!tip] Cómo seguir este tutorial
> La app se construye **por capas** y se ejecuta al final de cada paso (**✅ Comprueba**). Los callouts **🆕** explican lo nuevo respecto a la [[Práctica 2 - Login con Snackbar y diálogo|Práctica 2]]: **Room**, la **arquitectura** (repositorio + ViewModel), la **lista** y la **barra con menú**. El Snackbar, el diálogo y la tecla del teclado ya salieron en las prácticas anteriores y solo se enlazan.

#### Paso 1 · Plan en papel (a partir de las capturas)

| De… | a… | Qué ha pasado | Se convierte en… |
| --- | --- | --- | --- |
| Fig. 1 | Fig. 2 | Escribir y pulsar enviar (botón o teclado) | `onAddTask()` → `insertTask()` |
| — | — | Pulsar el icono del cuadro | `onCategoryClicked()` → `category.next()` |
| Fig. 2 | Fig. 3 | Pulsar ✓ | `onCompleteTask()` → `updateTask()` con `completedAt` |
| Fig. 3 | Fig. 4 | Pulsar 🗑 | La actividad abre el diálogo |
| Fig. 4 | Fig. 5 | «Accept» | `onDeleteTask()` → `deleteTask()` + evento Snackbar |
| Fig. 5 | — | «UNDO» | `undoDeleteTask()` → `insertTask()` otra vez, creada «ahora» |
| — | Fig. 6 | Pulsar ≡ | `onToggleAddZone()` |

**Qué se guarda en la base de datos** (la entidad `Task`): `id`, `description`, `category`, `createdAt` y `completedAt` (nulo si está pendiente). Así «pendiente o completada» no necesita un campo aparte: es `completedAt != null`.

**Qué estado tiene la pantalla** (`MainState`): la lista de tareas, el texto que se escribe, la categoría elegida y si la zona de agregar se ve. **Qué evento de un solo uso hay**: el Snackbar.

#### Paso 2 · Proyecto, Gradle y recursos

**1 · Crear el proyecto.** *File → New → New Project → Empty Views Activity*. Nombre `PracticaTasks`, paquete `es.iessaladillo.pedrojoya.tasks`, lenguaje Kotlin y *Minimum SDK* API 27.

**2 · Gradle.** Sustituye los tres archivos por estos y pulsa **Sync Now**. El de `app` ya trae `viewBinding = true`.

`gradle/libs.versions.toml` (el catálogo: versiones y nombres cortos de cada librería):

```toml
[versions]
agp = "9.5.0"
ksp = "2.3.14"
coreKtx = "1.19.1"
appcompat = "1.8.0"
material = "1.14.0"
activityKtx = "1.13.0"
lifecycle = "2.11.0"
recyclerview = "1.4.0"
room = "3.0.3"
sqlite = "2.7.0"

[libraries]
androidx-core-ktx = { group = "androidx.core", name = "core-ktx", version.ref = "coreKtx" }
androidx-appcompat = { group = "androidx.appcompat", name = "appcompat", version.ref = "appcompat" }
material = { group = "com.google.android.material", name = "material", version.ref = "material" }
androidx-activity-ktx = { group = "androidx.activity", name = "activity-ktx", version.ref = "activityKtx" }
androidx-lifecycle-viewmodel-ktx = { group = "androidx.lifecycle", name = "lifecycle-viewmodel-ktx", version.ref = "lifecycle" }
androidx-lifecycle-runtime-ktx = { group = "androidx.lifecycle", name = "lifecycle-runtime-ktx", version.ref = "lifecycle" }
androidx-recyclerview = { group = "androidx.recyclerview", name = "recyclerview", version.ref = "recyclerview" }
androidx-room-runtime = { group = "androidx.room3", name = "room3-runtime", version.ref = "room" }
androidx-room-compiler = { group = "androidx.room3", name = "room3-compiler", version.ref = "room" }
androidx-sqlite-bundled = { group = "androidx.sqlite", name = "sqlite-bundled", version.ref = "sqlite" }

[plugins]
android-application = { id = "com.android.application", version.ref = "agp" }
ksp = { id = "com.google.devtools.ksp", version.ref = "ksp" }
```

`build.gradle.kts` del proyecto (declara los *plugins* sin aplicarlos):

```kotlin
// Plugins a aplicar durante la construcción
plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.ksp) apply false
}
```

`app/build.gradle.kts` (aplica los *plugins* y añade las dependencias):

```kotlin
plugins {
    alias(libs.plugins.android.application)
    // KSP: genera el código de Room a partir de las anotaciones
    alias(libs.plugins.ksp)
}

android {
    namespace = "es.iessaladillo.pedrojoya.tasks"
    compileSdk = 37

    defaultConfig {
        applicationId = "es.iessaladillo.pedrojoya.tasks"
        minSdk = 27
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"
    }

    buildFeatures {
        viewBinding = true
    }
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    // by viewModels { }
    implementation(libs.androidx.activity.ktx)
    // ViewModel y viewModelScope
    implementation(libs.androidx.lifecycle.viewmodel.ktx)
    // lifecycleScope y repeatOnLifecycle
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.recyclerview)
    // Room 3: runtime + procesador (KSP) + driver de SQLite
    implementation(libs.androidx.room.runtime)
    ksp(libs.androidx.room.compiler)
    implementation(libs.androidx.sqlite.bundled)
}
```

> [!tip] Si al sincronizar sale `version reference 'X' doesn't exist`
> Falta la línea `X = "…"` en `[versions]` del catálogo: suele pasar al pegar solo una parte sobre el archivo de la plantilla.

**3 · Renombrar el *layout*.** Clic derecho en `res/layout/activity_main.xml` → *Refactor → Rename* → `main_activity.xml`. Así la clase de ViewBinding se llama `MainActivityBinding`. La plantilla lo trae con un `ConstraintLayout`, que no está entre las dependencias, así que de momento deja el archivo con un `LinearLayout` vacío (se rellena en el paso 3):

```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout xmlns:android="http://schemas.android.com/apk/res/android"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="vertical" />
```

**4 · Esqueleto de `MainActivity.kt`.** Sustituye el código de la plantilla (deja la línea `package`). Se quitan `enableEdgeToEdge()` y el bloque `ViewCompat…`, que busca una vista con id `main` que no va a existir. Se completa en los pasos 8 y 9:

```kotlin
class MainActivity : AppCompatActivity() {

    private val binding: MainActivityBinding by lazy {
        MainActivityBinding.inflate(layoutInflater)
    }

    private fun setupViews() {
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)
        setupViews()
    }
}
```

**5 · Recursos.** El tema va **sin action bar**, porque la barra será una `MaterialToolbar` del *layout*. Sustituye `res/values/themes.xml`, borra `res/values-night/themes.xml` si la plantilla lo creó (`DayNight` ya hace el modo oscuro) y, en el manifiesto, cambia `android:theme` por `@style/Theme.App`:

```xml
<resources>
    <!-- Sin action bar: la barra superior es la MaterialToolbar del layout -->
    <style name="Theme.App" parent="Theme.Material3.DayNight.NoActionBar" />
</resources>
```

`res/values/strings.xml`:

```xml
<resources>
    <string name="app_name">Tasks</string>
    <string name="main_mnuToggleAddZone">Show / hide add zone</string>
    <string name="main_tilTask">Task</string>
    <string name="main_change_category">Change category</string>
    <string name="main_btnAdd">Add task</string>
    <string name="main_empty">No tasks yet</string>
    <!-- %1$s = fecha y hora formateadas -->
    <string name="main_item_created_at">Created at %1$s</string>
    <string name="main_item_completed_at">Completed at %1$s</string>
    <string name="main_item_complete">Complete task</string>
    <string name="main_item_delete">Delete task</string>
    <string name="main_delete_confirmation">Delete confirmation</string>
    <!-- %1$s = texto de la tarea. Se copia tal cual de la captura, con el ¿ -->
    <string name="main_delete_question">¿Are you sure you want to delete %1$s?</string>
    <string name="main_cancel">Cancel</string>
    <string name="main_accept">Accept</string>
    <string name="main_task_deleted">%1$s deleted</string>
    <!-- En mayúsculas, como en la captura: Material 3 ya no las pone solo -->
    <string name="main_undo">UNDO</string>
</resources>
```

`res/values/dimens.xml` (*New → Values Resource File*):

```xml
<resources>
    <dimen name="main_padding">16dp</dimen>
    <dimen name="main_btnAdd_marginStart">8dp</dimen>
    <dimen name="main_item_padding">16dp</dimen>
    <dimen name="main_item_lblDescription_marginStart">16dp</dimen>
    <dimen name="main_empty_drawablePadding">8dp</dimen>
</resources>
```

`res/menu/main_menu.xml` (*New → Android Resource File*, tipo *Menu*):

```xml
<?xml version="1.0" encoding="utf-8"?>
<menu xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto">

    <!-- always: siempre como icono en la barra, nunca en el overflow -->
    <item
        android:id="@+id/mnuToggleAddZone"
        android:icon="@drawable/ic_list"
        android:title="@string/main_mnuToggleAddZone"
        app:showAsAction="always" />
</menu>
```

Iconos: *clic derecho en `res` → New → Vector Asset → Clip art*. Crea `ic_home` (*home*), `ic_work` (*work*), `ic_leisure` (*star*), `ic_other` (*label*), `ic_send` (*send*), `ic_check` (*check*), `ic_delete` (*delete*) e `ic_list` (*list*). Los ocho son iguales salvo el `pathData`; así queda `ic_home.xml`:

```xml
<?xml version="1.0" encoding="utf-8"?>
<vector xmlns:android="http://schemas.android.com/apk/res/android"
    android:width="24dp"
    android:height="24dp"
    android:tint="?attr/colorControlNormal"
    android:viewportWidth="24"
    android:viewportHeight="24">
    <path
        android:fillColor="@android:color/white"
        android:pathData="M10,20v-6h4v6h5v-8h3L12,3 2,12h3v8z" />
</vector>
```

> [!abstract] 🆕 Las dependencias de Room 3
> Tres piezas obligatorias y un plugin:
> | Qué | Dónde | Para qué |
> | --- | --- | --- |
> | `id("com.google.devtools.ksp")` | `plugins` del proyecto y del módulo | KSP lee las anotaciones y **genera** el código de Room al compilar. |
> | `room3-runtime` | `implementation` | La librería en sí (ya trae corrutinas y `Flow`). |
> | `room3-compiler` | **`ksp(…)`**, no `implementation` | El generador de código que usa KSP. |
> | `sqlite-bundled` | `implementation` | El motor SQLite que va dentro del APK (en Room 3 hay que elegir driver). |
>
> Además: `activity-ktx` (`by viewModels`), `lifecycle-viewmodel-ktx` y `lifecycle-runtime-ktx` (`viewModelScope`, `repeatOnLifecycle`) y `recyclerview`. [[23 - Room#3. Configuración|Ver 23 · 3. Configuración]]

> [!warning] Si no compila al sincronizar
> Casi siempre son las versiones: Kotlin, KSP, AGP y Room tienen que ir coordinadas ([[23 - Room#2. Dependencias y coordinación de versiones|ver 23 · 2]]). Con AGP 9.5 funcionan KSP 2.3.14 y Room 3.0.3.

> [!success] ✅ Comprueba
> *Sync Now* termina sin errores y la app vacía arranca.

#### Paso 3 · El *layout* principal

`main_activity.xml` es un `LinearLayout` vertical con cuatro piezas: la `MaterialToolbar` con el menú, la zona de agregar (`llAddZone`: cuadro de texto + botón), un `MaterialDivider` y un `FrameLayout` con la lista y la *emptyview*:

```xml
<?xml version="1.0" encoding="utf-8"?>
<!-- fitsSystemWindows: deja hueco para la barra de estado y la de navegación (edge to edge) -->
<LinearLayout xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:id="@+id/llRoot"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:fitsSystemWindows="true"
    android:orientation="vertical">

    <com.google.android.material.appbar.MaterialToolbar
        android:id="@+id/toolbar"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:minHeight="?attr/actionBarSize"
        app:menu="@menu/main_menu"
        app:title="@string/app_name"
        app:titleCentered="true" />

    <!-- Zona para agregar una tarea: el ítem de menú la oculta y la muestra -->
    <LinearLayout
        android:id="@+id/llAddZone"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:gravity="center_vertical"
        android:orientation="horizontal"
        android:padding="@dimen/main_padding">

        <!-- startIcon: el icono de la categoría; al pulsarlo pasa a la siguiente -->
        <com.google.android.material.textfield.TextInputLayout
            android:id="@+id/tilTask"
            style="@style/Widget.Material3.TextInputLayout.OutlinedBox"
            android:layout_width="0dp"
            android:layout_height="wrap_content"
            android:layout_weight="1"
            android:hint="@string/main_tilTask"
            app:startIconContentDescription="@string/main_change_category"
            app:startIconDrawable="@drawable/ic_home">

            <!-- actionSend: el botón personalizable del teclado es "enviar" -->
            <com.google.android.material.textfield.TextInputEditText
                android:id="@+id/txtTask"
                android:layout_width="match_parent"
                android:layout_height="wrap_content"
                android:imeOptions="actionSend"
                android:inputType="textCapSentences" />
        </com.google.android.material.textfield.TextInputLayout>

        <!-- Botón icónico redondo con el icono de enviar -->
        <com.google.android.material.button.MaterialButton
            android:id="@+id/btnAdd"
            style="@style/Widget.Material3.Button.IconButton.Filled.Tonal"
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:layout_marginStart="@dimen/main_btnAdd_marginStart"
            android:contentDescription="@string/main_btnAdd"
            app:icon="@drawable/ic_send" />
    </LinearLayout>

    <com.google.android.material.divider.MaterialDivider
        android:layout_width="match_parent"
        android:layout_height="wrap_content" />

    <!-- La lista y su emptyview ocupan el mismo sitio: solo se ve una de las dos -->
    <FrameLayout
        android:layout_width="match_parent"
        android:layout_height="0dp"
        android:layout_weight="1">

        <androidx.recyclerview.widget.RecyclerView
            android:id="@+id/lstTasks"
            android:layout_width="match_parent"
            android:layout_height="match_parent" />

        <TextView
            android:id="@+id/lblEmpty"
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:layout_gravity="center"
            android:drawablePadding="@dimen/main_empty_drawablePadding"
            android:gravity="center"
            android:text="@string/main_empty"
            app:drawableTopCompat="@drawable/ic_list" />
    </FrameLayout>

</LinearLayout>
```

> [!abstract] 🆕 `app:startIconDrawable`: icono **pulsable** al inicio del campo
> Es el hermano de `endIconMode` de la Práctica 2, pero a la izquierda y sin comportamiento propio: **tú** decides qué hace al pulsarlo con `setStartIconOnClickListener { … }` y lo cambias con `setStartIconDrawable(resId)`. Aquí, la categoría. [[04 - Vistas básicas I#7. TextInputLayout|Ver 4 · 7. TextInputLayout]]

> [!abstract] 🆕 Botón solo con icono
> Un `MaterialButton` sin texto, con `app:icon` y el estilo `Widget.Material3.Button.IconButton.Filled.Tonal`: sale redondo y con fondo suave, como en las capturas. Al no tener texto, lleva `android:contentDescription` para la accesibilidad.

> [!abstract] 🆕 *Emptyview* con `FrameLayout`
> El `RecyclerView` y el `TextView` «No tasks yet» van **en el mismo `FrameLayout`**, uno encima del otro. El Kotlin solo hará `lblEmpty.isVisible = tasks.isEmpty()`. [[09 - ViewGroups básicos#1. FrameLayout|Ver 9 · 1. FrameLayout]]

> [!abstract] 🆕 `android:imeOptions="actionSend"`
> El botón de abajo a la derecha del teclado pasa a ser «enviar» (➤). Es la misma idea que `actionDone` de la Práctica 1. [[08 - Gestión de la entrada de texto#3. ImeOptions|Ver 8 · 3. ImeOptions]]

> [!success] ✅ Comprueba
> Se ve la barra con «Tasks» y el icono ≡, el cuadro con la casa, el botón redondo y «No tasks yet» en el centro (figura 1). Todavía no hace nada.

#### Paso 4 · La capa de datos con Room

Crea el paquete `data` (*clic derecho en el paquete `tasks` → New → Package*) y, dentro, cuatro archivos. Primero la categoría y la **entidad**:

`data/TaskCategory.kt`:

```kotlin
package es.iessaladillo.pedrojoya.tasks.data

// Las cuatro categorías del enunciado. Room guarda un enum como texto (su nombre)
enum class TaskCategory {
    HOME, WORK, LEISURE, OTHER;

    // La categoría siguiente; después de OTHER se vuelve a HOME
    fun next(): TaskCategory = entries[(ordinal + 1) % entries.size]
}
```

`data/Task.kt`:

```kotlin
package es.iessaladillo.pedrojoya.tasks.data

import androidx.room3.ColumnInfo
import androidx.room3.Entity
import androidx.room3.PrimaryKey

// Entidad: Room crea la tabla "tasks" con un campo por propiedad
@Entity(tableName = "tasks")
data class Task(
    // Autogenerada: al insertar se pasa 0 y Room le da el siguiente id
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id")
    val id: Long = 0,
    @ColumnInfo(name = "description")
    val description: String,
    @ColumnInfo(name = "category")
    val category: TaskCategory,
    // Momento de creación en milisegundos (System.currentTimeMillis())
    @ColumnInfo(name = "created_at")
    val createdAt: Long,
    // null mientras está pendiente; al completarla guarda el momento
    @ColumnInfo(name = "completed_at")
    val completedAt: Long? = null,
)
```

Después el **Dao** y la **base de datos**:

`data/TaskDao.kt`:

```kotlin
package es.iessaladillo.pedrojoya.tasks.data

import androidx.room3.Dao
import androidx.room3.Delete
import androidx.room3.Insert
import androidx.room3.OnConflictStrategy
import androidx.room3.Query
import androidx.room3.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface TaskDao {

    // Flow (sin suspend): Room vuelve a emitir la lista cada vez que cambia la tabla
    @Query("SELECT * FROM tasks ORDER BY id")
    fun queryAllTasks(): Flow<List<Task>>

    // REPLACE: al deshacer un borrado se vuelve a insertar la tarea con su mismo id
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTask(task: Task): Long

    // Actualiza el registro con la misma clave primaria
    @Update
    suspend fun updateTask(task: Task): Int

    @Delete
    suspend fun deleteTask(task: Task): Int
}
```

`data/AppDatabase.kt`:

```kotlin
package es.iessaladillo.pedrojoya.tasks.data

import androidx.room3.Database
import androidx.room3.RoomDatabase

// exportSchema = false: no guardamos el esquema en JSON (no hay migraciones)
@Database(entities = [Task::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    // Una propiedad abstracta por Dao: Room genera su implementación
    abstract val taskDao: TaskDao
}
```

> [!abstract] 🆕 La entidad
> - `@Entity(tableName = "tasks")`: una tabla `tasks` con una columna por propiedad.
> - `id: Long = 0` con `autoGenerate = true`: al crear una tarea **no** se pasa el id; Room pone el siguiente al insertar.
> - `completedAt: Long?`: el `?` hace que la columna admita `NULL`; sin él sería `NOT NULL`.
> - `category: TaskCategory`: Room guarda los `enum` como texto (`"WORK"`) sin hacer nada.
> - Las fechas se guardan como `Long` (milisegundos de `System.currentTimeMillis()`) y se formatean al pintarlas.
>
> [[23 - Room#5. Entidades|Ver 23 · 5. Entidades]]

> [!abstract] 🆕 El Dao: `Flow` sin `suspend`, lo demás con `suspend`
> - `queryAllTasks()` devuelve un `Flow`: **no** lleva `suspend`, y cada vez que se inserta, actualiza o borra en `tasks`, Room vuelve a lanzar la consulta y emite la lista nueva. Por eso en toda la app **nadie** «refresca la lista» a mano.
> - `@Insert`, `@Update` y `@Delete` son `suspend`: Room los ejecuta fuera del hilo principal.
> - `@Update` y `@Delete` localizan el registro **por la clave primaria** de la tarea que reciben.
> - `OnConflictStrategy.REPLACE`: si al deshacer se inserta una tarea con un `id` que ya existiera, la sustituye en vez de fallar.
>
> [[23 - Room#6. DAOs|Ver 23 · 6. DAOs]] · [[23 - Room#6.6 Uso de corrutinas|Ver 23 · 6.6]]

> [!abstract] 🆕 `@Database`
> Clase **abstracta** con la lista de entidades, la versión y una propiedad abstracta por Dao. `exportSchema = false` evita el aviso de que no se guarda el esquema en JSON. [[23 - Room#7.1 Anotación @Database|Ver 23 · 7.1]]

> [!success] ✅ Comprueba
> *Build → Make Project* compila. Si KSP se queja, suele ser un nombre de columna en la `@Query` que no existe (en `@Query` van los nombres de la **tabla**: `created_at`, no `createdAt`).

#### Paso 5 · Repositorio y clase `App`

El repositorio es una interfaz (lo que la UI puede pedir) y una implementación que delega en el Dao. Los dos van en `data`:

`data/Repository.kt`:

```kotlin
package es.iessaladillo.pedrojoya.tasks.data

import kotlinx.coroutines.flow.Flow

// Lo que la capa de UI puede pedir a la capa de datos: suspend functions o flows
interface Repository {
    fun queryAllTasks(): Flow<List<Task>>
    suspend fun addTask(task: Task)
    suspend fun updateTask(task: Task)
    suspend fun deleteTask(task: Task)
}
```

`data/DefaultRepository.kt`:

```kotlin
package es.iessaladillo.pedrojoya.tasks.data

import kotlinx.coroutines.flow.Flow

// Implementación con Room: cada método delega en el Dao
class DefaultRepository(private val taskDao: TaskDao) : Repository {

    override fun queryAllTasks(): Flow<List<Task>> = taskDao.queryAllTasks()

    override suspend fun addTask(task: Task) {
        taskDao.insertTask(task)
    }

    override suspend fun updateTask(task: Task) {
        taskDao.updateTask(task)
    }

    override suspend fun deleteTask(task: Task) {
        taskDao.deleteTask(task)
    }
}
```

La base de datos se construye **una sola vez**, en la clase `App`, que va en el paquete raíz `tasks`:

`App.kt`:

```kotlin
package es.iessaladillo.pedrojoya.tasks

import android.app.Application
import androidx.room3.Room
import androidx.sqlite.driver.bundled.BundledSQLiteDriver
import es.iessaladillo.pedrojoya.tasks.data.AppDatabase
import es.iessaladillo.pedrojoya.tasks.data.DefaultRepository
import es.iessaladillo.pedrojoya.tasks.data.Repository

// Se crea una sola vez al iniciar la app (android:name=".App" en el manifiesto)
class App : Application() {

    // La base de datos se construye una única vez, la primera vez que se usa (by lazy)
    private val db: AppDatabase by lazy {
        Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java,
            "tasks.db"
        )
            // Room 3: driver de SQLite empaquetado en el APK (sqlite-bundled)
            .setDriver(BundledSQLiteDriver())
            .build()
    }

    // Un único repositorio para toda la app; la factoría del ViewModel lo recoge de aquí
    val repository: Repository by lazy { DefaultRepository(db.taskDao) }
}
```

Y se registra en el manifiesto: añade `android:name=".App"` como primer atributo de `<application>`:

```xml
    <!-- android:name=".App": el sistema crea un objeto App al iniciar la aplicación -->
    <application
        android:name=".App"
```

> [!abstract] 🆕 Por qué en `Application` y con `by lazy`
> Construir la base de datos es caro y tiene que haber **una sola** en toda la app. El objeto `App` lo crea Android una vez al arrancar, y `by lazy` retrasa la construcción hasta el primer uso. Si la construyeras en la actividad, cada giro de pantalla crearía otra. [[23 - Room#7.1 Anotación @Database|Ver 23 · 7.1]]

> [!abstract] 🆕 `.setDriver(BundledSQLiteDriver())`
> Es lo nuevo de **Room 3**: hay que decirle qué SQLite usar. `BundledSQLiteDriver` es el de `sqlite-bundled`, el que va dentro del APK. Con Room 2 no hacía falta. [[23 - Room#2. Dependencias y coordinación de versiones|Ver 23 · 2]]

> [!success] ✅ Comprueba
> Compila y la app arranca igual que antes. Si se cierra al arrancar con `ClassNotFoundException: …App`, falta (o está mal) `android:name=".App"`.

#### Paso 6 · Estado, eventos y ViewModel

Crea el paquete `ui` y mueve ahí `MainActivity` con *clic derecho → Refactor → Move*: así Android Studio cambia también el manifiesto (`.ui.MainActivity`). Queda así:

```xml
<?xml version="1.0" encoding="utf-8"?>
<manifest xmlns:android="http://schemas.android.com/apk/res/android">

    <!-- android:name=".App": el sistema crea un objeto App al iniciar la aplicación -->
    <application
        android:name=".App"
        android:allowBackup="true"
        android:icon="@mipmap/ic_launcher"
        android:label="@string/app_name"
        android:theme="@style/Theme.App">
        <activity
            android:name=".ui.MainActivity"
            android:exported="true">
            <intent-filter>
                <action android:name="android.intent.action.MAIN" />
                <category android:name="android.intent.category.LAUNCHER" />
            </intent-filter>
        </activity>
    </application>

</manifest>
```

Primero el estado y el evento:

`ui/MainState.kt`:

```kotlin
package es.iessaladillo.pedrojoya.tasks.ui

import es.iessaladillo.pedrojoya.tasks.data.Task
import es.iessaladillo.pedrojoya.tasks.data.TaskCategory

// Todo lo que la actividad necesita para dibujar la pantalla
data class MainState(
    val tasks: List<Task> = emptyList(),
    // Texto que se está escribiendo en la zona de agregar
    val description: String = "",
    // Categoría elegida con el icono del cuadro de texto
    val category: TaskCategory = TaskCategory.HOME,
    val isAddZoneVisible: Boolean = true,
)
```

`ui/MainUiEvent.kt`:

```kotlin
package es.iessaladillo.pedrojoya.tasks.ui

// Eventos de un solo uso del ViewModel a la actividad (no son estado)
sealed interface MainUiEvent {
    // message y actionText son ids de strings.xml (R.string.x es un Int), no el texto:
    // la actividad hace el getString, así el ViewModel no necesita el Application.
    // messageArg es el dato que va en el hueco %1$s del mensaje (si lo tiene)
    data class ShowMessage(
        val message: Int,
        val messageArg: String? = null,
        val actionText: Int? = null,
        val action: (() -> Unit)? = null,
    ) : MainUiEvent
}
```

Después el ViewModel. Recibe solo el repositorio; en `init` **recolecta el `Flow` de Room** y mete cada lista en el estado. Las funciones de acción van en orden de uso, y `onDeleteTask()` borra y **después** manda el evento del Snackbar con la acción de deshacer. La factoría es una clase anidada que recibe el repositorio:

`ui/MainViewModel.kt`:

```kotlin
package es.iessaladillo.pedrojoya.tasks.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import es.iessaladillo.pedrojoya.tasks.R
import es.iessaladillo.pedrojoya.tasks.data.Repository
import es.iessaladillo.pedrojoya.tasks.data.Task
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class MainViewModel(
    private val repository: Repository,
) : ViewModel() {

    // Estado de la pantalla: privado y mutable dentro, de solo lectura fuera
    private val _state: MutableStateFlow<MainState> = MutableStateFlow(MainState())
    val state: StateFlow<MainState> = _state

    // Eventos de un solo uso (el Snackbar); BUFFERED guarda los que lleguen sin nadie recolectando
    private val _events = Channel<MainUiEvent>(Channel.BUFFERED)
    val events = _events.receiveAsFlow()

    init {
        // Recolecta el Flow de Room: cada cambio en la tabla llega aquí como una lista nueva
        viewModelScope.launch {
            repository.queryAllTasks().collect { tasks ->
                _state.update { it.copy(tasks = tasks) }
            }
        }
    }

    fun onDescriptionChanged(description: String) {
        _state.update { it.copy(description = description) }
    }

    // Icono del cuadro de texto: pasa a la categoría siguiente
    fun onCategoryClicked() {
        _state.update { it.copy(category = it.category.next()) }
    }

    fun onToggleAddZone() {
        _state.update { it.copy(isAddZoneVisible = !it.isAddZoneVisible) }
    }

    // Botón enviar o tecla enviar del teclado. Sin texto no se agrega nada
    fun onAddTask() {
        val currentState = _state.value
        if (currentState.description.isBlank()) {
            return
        }
        val task = Task(
            description = currentState.description.trim(),
            category = currentState.category,
            createdAt = System.currentTimeMillis(),
        )
        // Vacía el cuadro de texto; la lista se actualiza sola cuando Room emita
        _state.update { it.copy(description = "") }
        viewModelScope.launch {
            repository.addTask(task)
        }
    }

    // Completar = actualizar la tarea guardando el momento en completedAt
    fun onCompleteTask(task: Task) {
        viewModelScope.launch {
            repository.updateTask(task.copy(completedAt = System.currentTimeMillis()))
        }
    }

    // Deshacer: se vuelve a agregar como pendiente y creada "ahora"
    private fun undoDeleteTask(task: Task) {
        viewModelScope.launch {
            repository.addTask(task.copy(createdAt = System.currentTimeMillis(), completedAt = null))
        }
    }

    // Se llama cuando el usuario ya ha aceptado el diálogo de confirmación
    fun onDeleteTask(task: Task) {
        viewModelScope.launch {
            repository.deleteTask(task)
            _events.send(
                MainUiEvent.ShowMessage(
                    message = R.string.main_task_deleted,
                    messageArg = task.description,
                    actionText = R.string.main_undo,
                    action = { undoDeleteTask(task) },
                )
            )
        }
    }

    // Factoría: recibe el repositorio (se lo da la actividad) y se lo pasa al ViewModel.
    // Clase anidada: se crea con MainViewModel.Factory(...) y create() no necesita los extras
    class Factory(private val repository: Repository) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            if (modelClass.isAssignableFrom(MainViewModel::class.java)) {
                return MainViewModel(repository) as T
            }
            throw IllegalArgumentException("Must provide MainViewModel class")
        }
    }
}
```

> [!abstract] 🆕 El `Flow` de Room dentro del estado
> El ViewModel se suscribe **una vez** y desde entonces cualquier cambio en la tabla (agregar, completar, borrar, deshacer) llega solo como una lista nueva. Las funciones de acción (`onAddTask()`, `onCompleteTask()`…) **solo escriben** en la base de datos y no tocan `tasks` del estado. [[22 - Corutinas#11. Flujos asíncronos con Flow|Ver 22 · 11. Flow]]

> [!abstract] 🆕 La factoría que recibe el repositorio
> `MainViewModel` tiene parámetros en el constructor, así que Android no sabe crearlo solo: la factoría lo construye. La actividad llega al objeto `App` con su propiedad `application` ([[23 - Room#7.1 Anotación @Database|Ver 23 · 7.1]]) y le pasa `app.repository` a `MainViewModel.Factory(…)`; por eso `create()` no necesita los `extras`. [[18 - ViewModel#2. Factoría de viewmodels|Ver 18 · 2]]

> [!success] ✅ Comprueba
> Compila. Aún no se ve nada nuevo: la actividad todavía no mira al ViewModel.

#### Paso 7 · La fila y el adaptador

`main_item.xml` es una fila horizontal: `imgCategory`, un bloque con `lblDescription` y `lblDate`, y **dos** botones icónicos, `btnComplete` (✓) y `btnDelete` (🗑, oculto de inicio):

`res/layout/main_item.xml`:

```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:gravity="center_vertical"
    android:orientation="horizontal"
    android:padding="@dimen/main_item_padding">

    <!-- Icono de la categoría de la tarea -->
    <ImageView
        android:id="@+id/imgCategory"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:importantForAccessibility="no"
        android:src="@drawable/ic_home" />

    <LinearLayout
        android:layout_width="0dp"
        android:layout_height="wrap_content"
        android:layout_marginStart="@dimen/main_item_lblDescription_marginStart"
        android:layout_weight="1"
        android:orientation="vertical">

        <TextView
            android:id="@+id/lblDescription"
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:textAppearance="?attr/textAppearanceBodyLarge" />

        <!-- "Created at …" o "Completed at …" -->
        <TextView
            android:id="@+id/lblDate"
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:textAppearance="?attr/textAppearanceBodySmall" />
    </LinearLayout>

    <!-- Solo uno de los dos botones es visible: completar (pendiente) o eliminar (completada) -->
    <com.google.android.material.button.MaterialButton
        android:id="@+id/btnComplete"
        style="@style/Widget.Material3.Button.IconButton"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:contentDescription="@string/main_item_complete"
        app:icon="@drawable/ic_check" />

    <com.google.android.material.button.MaterialButton
        android:id="@+id/btnDelete"
        style="@style/Widget.Material3.Button.IconButton"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:contentDescription="@string/main_item_delete"
        android:visibility="gone"
        app:icon="@drawable/ic_delete" />

</LinearLayout>
```

El icono de cada categoría se decide en la UI con una propiedad de extensión:

`ui/TaskCategoryIcons.kt`:

```kotlin
package es.iessaladillo.pedrojoya.tasks.ui

import androidx.annotation.DrawableRes
import es.iessaladillo.pedrojoya.tasks.R
import es.iessaladillo.pedrojoya.tasks.data.TaskCategory

// El icono de cada categoría es cosa de la UI: la entidad no sabe nada de drawables
@get:DrawableRes
val TaskCategory.iconResId: Int
    get() = when (this) {
        TaskCategory.HOME -> R.drawable.ic_home
        TaskCategory.WORK -> R.drawable.ic_work
        TaskCategory.LEISURE -> R.drawable.ic_leisure
        TaskCategory.OTHER -> R.drawable.ic_other
    }
```

El `DiffCallback` le dice al `ListAdapter` cómo comparar dos tareas:

`ui/TaskDiffCallback.kt`:

```kotlin
package es.iessaladillo.pedrojoya.tasks.ui

import androidx.recyclerview.widget.DiffUtil
import es.iessaladillo.pedrojoya.tasks.data.Task

// Cómo compara el ListAdapter dos tareas para animar solo lo que cambia
object TaskDiffCallback : DiffUtil.ItemCallback<Task>() {

    override fun areItemsTheSame(oldItem: Task, newItem: Task): Boolean =
        oldItem.id == newItem.id

    // Al ser data class, == compara todas las propiedades
    override fun areContentsTheSame(oldItem: Task, newItem: Task): Boolean =
        oldItem == newItem
}
```

El adaptador es un `ListAdapter` que recibe **dos lambdas**, y `bind()` decide qué texto y qué botón se ven:

`ui/MainAdapter.kt`:

```kotlin
package es.iessaladillo.pedrojoya.tasks.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.view.isVisible
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import es.iessaladillo.pedrojoya.tasks.R
import es.iessaladillo.pedrojoya.tasks.data.Task
import es.iessaladillo.pedrojoya.tasks.databinding.MainItemBinding
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

// Recibe dos lambdas: qué hacer al pulsar completar y al pulsar eliminar
class MainAdapter(
    private val onCompleteClick: (task: Task) -> Unit,
    private val onDeleteClick: (task: Task) -> Unit,
) : ListAdapter<Task, MainAdapter.ViewHolder>(TaskDiffCallback) {

    // Formato de las capturas: 10/12/2024 09:02
    private val dateFormat = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault())

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder =
        ViewHolder(MainItemBinding.inflate(LayoutInflater.from(parent.context), parent, false))

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(currentList[position])
    }

    // inner: para poder usar las lambdas y currentList del adaptador
    inner class ViewHolder(private val binding: MainItemBinding) :
        RecyclerView.ViewHolder(binding.root) {

        init {
            binding.btnComplete.setOnClickListener {
                val position = bindingAdapterPosition
                if (position != RecyclerView.NO_POSITION) {
                    onCompleteClick(currentList[position])
                }
            }
            binding.btnDelete.setOnClickListener {
                val position = bindingAdapterPosition
                if (position != RecyclerView.NO_POSITION) {
                    onDeleteClick(currentList[position])
                }
            }
        }

        fun bind(task: Task) {
            with(binding) {
                imgCategory.setImageResource(task.category.iconResId)
                lblDescription.text = task.description
                val context = itemView.context
                // Pendiente: "Created at …" y botón completar. Completada: "Completed at …" y botón eliminar
                val isCompleted = task.completedAt != null
                lblDate.text = if (task.completedAt == null) {
                    context.getString(R.string.main_item_created_at, dateFormat.format(Date(task.createdAt)))
                } else {
                    context.getString(R.string.main_item_completed_at, dateFormat.format(Date(task.completedAt)))
                }
                btnComplete.isVisible = !isCompleted
                btnDelete.isVisible = isCompleted
            }
        }
    }
}
```

> [!abstract] 🆕 Dos acciones por fila
> En el [[20 - Listas#8. OnItemClick listener|tema 20]] el clic era sobre toda la fila. Aquí cada botón tiene su `setOnClickListener` en el `init` del `ViewHolder` (que es `inner` para ver las lambdas y `currentList`) y comprueba `bindingAdapterPosition != RecyclerView.NO_POSITION` antes de usar la posición.

> [!abstract] 🆕 Un botón u otro, nunca los dos
> Los dos botones están en el *layout* y `isVisible` muestra uno y oculta el otro. Como los `ViewHolder` se **reciclan**, `bind()` tiene que fijar **siempre** las dos visibilidades: si solo pusieras la de la tarea completada, una fila reciclada podría enseñar el 🗑 en una tarea pendiente.

> [!abstract] 🆕 `areContentsTheSame` con `==`
> `Task` es una `data class`, así que `oldItem == newItem` compara todos los campos. Al completar una tarea cambia `completedAt`, y el `ListAdapter` redibuja **solo esa fila**. [[20 - Listas#10. ListAdapter|Ver 20 · 10. ListAdapter]]

> [!success] ✅ Comprueba
> Compila. Las tareas aparecerán en cuanto la actividad conecte el adaptador (paso siguiente).

#### Paso 8 · La actividad: pintar el estado

Ahora `ui/MainActivity.kt` se conecta al ViewModel. Sustituye el esqueleto del paso 2 por este armazón: arriba, los *imports* de la versión final (los que aún no se usan salen en gris hasta el paso 9; si escribes a mano, salen con **Alt + Enter**), y dentro de la clase, todo lo que viene después, en el mismo orden:

```kotlin
package es.iessaladillo.pedrojoya.tasks.ui

import android.os.Bundle
import android.view.KeyEvent
import android.view.MenuItem
import android.view.inputmethod.EditorInfo
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.isVisible
import androidx.core.widget.doAfterTextChanged
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.DividerItemDecoration
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.google.android.material.snackbar.Snackbar
import es.iessaladillo.pedrojoya.tasks.App
import es.iessaladillo.pedrojoya.tasks.R
import es.iessaladillo.pedrojoya.tasks.data.Task
import es.iessaladillo.pedrojoya.tasks.databinding.MainActivityBinding
import kotlinx.coroutines.launch

// La actividad solo detecta lo que hace el usuario (y se lo cuenta al ViewModel) y dibuja el estado
class MainActivity : AppCompatActivity() {

    // Aquí dentro van las propiedades y funciones de abajo, en este orden

}
```

La clase empieza con tres propiedades: `binding`, el `viewModel` creado con la factoría y el `adapter`. La lambda de eliminar se deja vacía hasta el paso 9, porque el diálogo aún no existe:

```kotlin
    private val binding: MainActivityBinding by lazy {
        MainActivityBinding.inflate(layoutInflater)
    }

    // application as App: el objeto App que Android creó al arrancar; de él sale el repositorio
    private val viewModel: MainViewModel by viewModels {
        MainViewModel.Factory((application as App).repository)
    }

    // Completar va directo al ViewModel; eliminar pasa antes por el diálogo
    private val adapter: MainAdapter = MainAdapter(
        onCompleteClick = { task -> viewModel.onCompleteTask(task) },
        onDeleteClick = { },  // provisional: se completa en el paso 9 (4 · Eliminar)
    )
```

Debajo, el Snackbar de los eventos y la función que pinta **todo** a partir del estado:

```kotlin
    // Snackbar con acción opcional (aquí, UNDO).
    // El evento trae ids de strings.xml: aquí se convierten en texto con getString
    private fun showMessage(event: MainUiEvent.ShowMessage) {
        val message = if (event.messageArg != null) {
            getString(event.message, event.messageArg)
        } else {
            getString(event.message)
        }
        Snackbar.make(binding.root, message, Snackbar.LENGTH_LONG).apply {
            if (event.actionText != null && event.action != null) {
                setAction(event.actionText) { event.action.invoke() }
            }
        }.show()
    }

    private fun handleEvent(event: MainUiEvent) {
        when (event) {
            is MainUiEvent.ShowMessage -> showMessage(event)
        }
    }

    // Pinta la pantalla a partir del estado
    private fun render(state: MainState) {
        adapter.submitList(state.tasks)
        binding.lblEmpty.isVisible = state.tasks.isEmpty()
        binding.llAddZone.isVisible = state.isAddZoneVisible
        binding.tilTask.setStartIconDrawable(state.category.iconResId)
        binding.btnAdd.isEnabled = state.description.isNotBlank()
        // Solo se reescribe el texto si es distinto (p. ej. al vaciarlo tras agregar),
        // para no mover el cursor mientras se escribe
        if (binding.txtTask.text.toString() != state.description) {
            binding.txtTask.setText(state.description)
        }
    }
```

`observeViewModel()` recolecta el estado y los eventos con `repeatOnLifecycle(Lifecycle.State.STARTED)`, cada uno en su `launch`, como en el [[18 - ViewModel#6. Envío de mensajes desde el ViewModel a la UI|tema 18]]. `setupList()` pone el `LinearLayoutManager`, un `DividerItemDecoration` y el adaptador. Por ahora `setupViews()` solo prepara la lista, y `onCreate()` ya queda como al final:

```kotlin
    // Recolecta estado y eventos solo mientras la actividad está visible (STARTED)
    private fun observeViewModel() {
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                launch {
                    viewModel.state.collect { state -> render(state) }
                }
                launch {
                    viewModel.events.collect { event -> handleEvent(event) }
                }
            }
        }
    }

    private fun setupList() {
        binding.lstTasks.apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            addItemDecoration(DividerItemDecoration(this@MainActivity, DividerItemDecoration.VERTICAL))
            adapter = this@MainActivity.adapter
        }
    }

    private fun setupViews() {
        setupList()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)
        setupViews()
        observeViewModel()
    }
```

> [!abstract] 🆕 Por qué el `if` antes de `setText`
> El texto vive en el estado del ViewModel y el cuadro avisa de cada cambio con `doAfterTextChanged`. Si `render()` hiciera `setText()` siempre, el cursor saltaría al principio con cada letra. Con el `if`, solo se reescribe cuando el ViewModel lo cambia de verdad: al **vaciarlo** después de agregar.

> [!success] ✅ Comprueba
> La app arranca con «No tasks yet» y el botón de enviar gris (deshabilitado).

#### Paso 9 · Las acciones, una a una

Engancha cada acción y ejecuta después de cada una. Cada función nueva se escribe **encima** de la que la usa.

**1 · Escribir y agregar.** `doAfterTextChanged` → `onDescriptionChanged()`, y `btnAdd` y la tecla enviar (`IME_ACTION_SEND`, más `IME_NULL` para el Enter físico, como en la [[Práctica 1 - BMI|Práctica 1]]) → `onAddTask()`. Escribe `setupAddZone()` encima de `setupList()` y llámala desde `setupViews()`:

```kotlin
    private fun setupAddZone() {
        binding.txtTask.doAfterTextChanged { viewModel.onDescriptionChanged(it.toString()) }
        // Tecla enviar del teclado en pantalla o Enter físico: igual que el botón
        binding.txtTask.setOnEditorActionListener { _, actionId, keyEvent ->
            when (actionId) {
                EditorInfo.IME_ACTION_SEND -> {
                    viewModel.onAddTask()
                    true
                }
                EditorInfo.IME_NULL -> {
                    if (keyEvent?.action == KeyEvent.ACTION_DOWN) {
                        viewModel.onAddTask()
                    }
                    true
                }
                else -> false
            }
        }
        binding.btnAdd.setOnClickListener { viewModel.onAddTask() }
    }

    private fun setupViews() {
        setupAddZone()
        setupList()
    }
```

> [!success] ✅ Comprueba
> Al escribir se activa el botón; al pulsarlo (o ➤ en el teclado) aparece la tarea con «Created at …» y el cuadro se vacía (figura 2).

**2 · Categoría.** Dentro de `setupAddZone()`, debajo de la línea de `doAfterTextChanged`, añade:

```kotlin
        // Icono de la categoría (startIcon): siguiente categoría
        binding.tilTask.setStartIconOnClickListener { viewModel.onCategoryClicked() }
```

> [!success] ✅ Comprueba
> La casa pasa a maletín, estrella, etiqueta y vuelve a la casa. La siguiente tarea sale con ese icono.

**3 · Completar.** Ya está hecho: la lambda `onCompleteClick` del `adapter` (paso 8) llama a `viewModel.onCompleteTask(task)`.

> [!success] ✅ Comprueba
> El ✓ se convierte en 🗑 y el texto en «Completed at …» (figura 3).

**4 · Eliminar con confirmación.** Escribe `showDeleteConfirmation()` justo debajo del `adapter` (es lo primero que usa) y cambia la lambda provisional `onDeleteClick` por la definitiva. El botón «Accept» llama a `viewModel.onDeleteTask(task)`; el evento llega a `handleEvent()` → `showMessage()`, que ya monta el Snackbar con `setAction`. [[07 - Mensajes emergentes#3. Diálogos|Ver 7 · 3. Diálogos]]

```kotlin
    // Completar va directo al ViewModel; eliminar pasa antes por el diálogo
    private val adapter: MainAdapter = MainAdapter(
        onCompleteClick = { task -> viewModel.onCompleteTask(task) },
        onDeleteClick = { task -> showDeleteConfirmation(task) },
    )

    // Diálogo de confirmación: solo si se acepta se le pide al ViewModel que borre
    private fun showDeleteConfirmation(task: Task) {
        MaterialAlertDialogBuilder(this)
            .setTitle(R.string.main_delete_confirmation)
            .setMessage(getString(R.string.main_delete_question, task.description))
            .setNegativeButton(R.string.main_cancel, null)
            .setPositiveButton(R.string.main_accept) { _, _ -> viewModel.onDeleteTask(task) }
            .show()
    }
```

> [!success] ✅ Comprueba
> 🗑 → diálogo (figura 4) → «Accept» → la tarea desaparece y sale «Estudiar Android deleted · UNDO» (figura 5). «UNDO» la devuelve como pendiente, con la hora actual.

**5 · Menú.** Un `when` sobre `R.id.mnuToggleAddZone` → `onToggleAddZone()`. Escribe las dos funciones encima de `setupAddZone()` y llama a `setupToolbar()` en `setupViews()`, que queda ya como al final. [[12 - App bar#2. MaterialToolbar|Ver 12 · 2. MaterialToolbar]]

```kotlin
    private fun onMenuItemClick(item: MenuItem): Boolean =
        when (item.itemId) {
            R.id.mnuToggleAddZone -> {
                viewModel.onToggleAddZone()
                true
            }
            else -> false
        }

    private fun setupToolbar() {
        binding.toolbar.setOnMenuItemClickListener { onMenuItemClick(it) }
    }

    private fun setupViews() {
        setupToolbar()
        setupAddZone()
        setupList()
    }
```

> [!success] ✅ Comprueba
> ≡ oculta la zona de agregar (figura 6) y la vuelve a mostrar.

> [!abstract] 🆕 ¿Por qué el diálogo lo abre la actividad y no el ViewModel?
> El diálogo es **presentación**: la actividad lo enseña y solo cuando el usuario acepta le dice al ViewModel «borra esta tarea». El Snackbar, en cambio, sale **después** de borrar en la base de datos, así que lo dispara el ViewModel con un evento del `Channel`.

#### Paso 10 · Remates y pruebas de verdad

- **Persistencia**: cierra la app del todo (deslizando en recientes) y ábrela: las tareas siguen ahí. Esa es la diferencia con guardar la lista en memoria.
- **Giro**: con texto a medio escribir y la zona oculta o a la vista, gira el móvil: todo sigue igual, porque está en el ViewModel.
- **Database Inspector**: con la app en marcha, *View → Tool Windows → App Inspection → Database Inspector*. Abre la tabla `tasks` y mira cómo cambian `completed_at` y las filas al usar la app. [[23 - Room#9. Depuración de la base de datos|Ver 23 · 9]]

> [!success] ✅ Comprueba
> Las seis figuras del enunciado se reproducen y nada se pierde al girar ni al cerrar la app.
