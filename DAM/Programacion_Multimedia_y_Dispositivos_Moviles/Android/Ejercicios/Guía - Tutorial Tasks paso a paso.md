---
asignatura: Optativa
tema: 4-23
tipo: guia
estado: completo
fecha: 2026-11-19
tags:
  - DAM/guia
  - DAM/optativa/android-practicas
  - DAM/optativa/android-room
---

# Guía · Tutorial de Tasks paso a paso (desde cero)

> [!info] Origen
> **Optativa** · [[DAM/Programacion_Multimedia_y_Dispositivos_Moviles/Indice|temario en Programación Multimedia y Dispositivos Móviles]] · Android (vistas)  
> Práctica: [[Práctica 3 - Tasks]] · Enunciado original: [[Task]] · [[Tasks.pdf]]  
> Apuntes: [[23 - Room]] · [[18 - ViewModel]] · [[20 - Listas]] · [[22 - Corutinas]] · Receta general: [[Guía - Cómo hacer un ejercicio de Android]]

> [!tip] Cómo usar esta guía
> Es la práctica Tasks contada **como si la hicieras tú desde un proyecto vacío**: en cada paso tienes el **archivo completo** que hay que escribir, qué hace cada parte dicho en palabras sencillas, **cómo comprobar** que va bien y los **errores** que suelen salir ahí. El código es el del proyecto `Practica03_Tasks`, compilado y probado, salvo un cambio posterior (2026-11-24, por indicación del profesor): el `MainViewModel` ya no recibe el `Application`, y su factoría recibe el repositorio desde la actividad y no usa `extras`.
> - **Primera vez:** léela entera siguiendo el orden y escribiendo tú el código (no copiando y pegando).
> - **Para el examen:** vuelve a hacerla mirando solo los títulos de los pasos y la [[#Chuleta final|chuleta final]]; consulta el código solo cuando te atasques.
>
> La nota de la práctica tiene el enunciado con las capturas y un resumen; esta guía es el «cómo se hace».

## Índice

- [[#0. La idea en un minuto]]
- [[#1. Leer el enunciado y sacar la lista de requisitos]]
- [[#2. Crear el proyecto y configurar Gradle]]
- [[#3. Recursos - textos, medidas, tema, iconos y menú]]
- [[#4. Los layouts - pantalla y fila]]
- [[#5. La capa de datos con Room]]
- [[#6. Repositorio, clase App y manifiesto]]
- [[#7. Estado, eventos y ViewModel]]
- [[#8. La lista - icono de categoría, DiffCallback y adaptador]]
- [[#9. La actividad]]
- [[#10. Probar contra el enunciado]]
- [[#11. Errores típicos]]
- [[#12. Plan para el examen]]
- [[#Chuleta final]]

---

## 0. La idea en un minuto

Tasks es una lista de tareas guardada en una **base de datos de verdad**. Todo el ejercicio se apoya en una idea:

> [!important] La base de datos manda
> Ninguna pantalla «añade a la lista» ni «quita de la lista». Las acciones **solo escriben en la base de datos** (insertar, actualizar, borrar) y Room, a través de un `Flow`, **avisa solo** con la lista nueva. El ViewModel la mete en el estado y la actividad la pinta.

El enunciado obliga a usar **tres capas**. Cada una solo habla con la de al lado:

```mermaid
flowchart TB
    subgraph UI["Capa de UI (paquete ui)"]
        A["MainActivity<br>detecta clics · pinta el estado"]
        VM["MainViewModel<br>MainState + eventos"]
        AD["MainAdapter<br>las filas de la lista"]
    end
    subgraph DATA["Capa de datos (paquete data)"]
        R["Repository / DefaultRepository"]
        DAO["TaskDao"]
        DB[("AppDatabase · tasks.db")]
    end
    APP["App : Application<br>crea la BD y el repositorio una vez"]
    A -->|"viewModel.onAddTask()…"| VM
    VM -->|"state · events"| A
    A --> AD
    VM -->|"suspend · Flow"| R --> DAO --> DB
    APP -.-> DB
    APP -.-> R
```

Al acabar tendrás estos archivos (el orden de los pasos es el orden en que se escriben):

```text
app/src/main/
├── AndroidManifest.xml                     ← paso 6
├── java/es/iessaladillo/pedrojoya/tasks/
│   ├── App.kt                              ← paso 6
│   ├── data/
│   │   ├── TaskCategory.kt                 ← paso 5
│   │   ├── Task.kt                         ← paso 5
│   │   ├── TaskDao.kt                      ← paso 5
│   │   ├── AppDatabase.kt                  ← paso 5
│   │   ├── Repository.kt                   ← paso 6
│   │   └── DefaultRepository.kt            ← paso 6
│   └── ui/
│       ├── MainState.kt                    ← paso 7
│       ├── MainUiEvent.kt                  ← paso 7
│       ├── MainViewModel.kt                ← paso 7
│       ├── TaskCategoryIcons.kt            ← paso 8
│       ├── TaskDiffCallback.kt             ← paso 8
│       ├── MainAdapter.kt                  ← paso 8
│       └── MainActivity.kt                 ← paso 9
└── res/
    ├── drawable/ic_*.xml                   ← paso 3
    ├── layout/main_activity.xml            ← paso 4
    ├── layout/main_item.xml                ← paso 4
    ├── menu/main_menu.xml                  ← paso 3
    └── values/strings.xml · dimens.xml · themes.xml   ← paso 3
```

> [!tip] ¿Por qué de abajo arriba (datos → ViewModel → pantalla)?
> Cada pieza usa la anterior: el ViewModel necesita el repositorio, el repositorio necesita el Dao, el Dao necesita la entidad. Si empiezas por la actividad, te pasas el rato escribiendo cosas que todavía no existen y nada compila.

---

## 1. Leer el enunciado y sacar la lista de requisitos

Antes de abrir Android Studio, convierte el enunciado en una **lista numerada**. Te sirve para no olvidarte de nada y para probar al final ([[#10. Probar contra el enunciado|paso 10]]).

| Nº | Requisito | Se resuelve con… |
| --- | --- | --- |
| R1 | Lista vacía al principio, con *emptyview* | `lblEmpty.isVisible = tasks.isEmpty()` |
| R2 | Zona superior para escribir y agregar una tarea | `llAddZone` con `tilTask` + `btnAdd` |
| R3 | Sin texto no se puede agregar | `btnAdd.isEnabled = description.isNotBlank()` y comprobación en `onAddTask()` |
| R4 | La tecla del teclado es «enviar» y agrega | `imeOptions="actionSend"` + `IME_ACTION_SEND` |
| R5 | El botón con icono de enviar agrega | `btnAdd.setOnClickListener` |
| R6 | 4 categorías con icono; pulsar el icono pasa a la siguiente | `enum TaskCategory` + `next()` + `startIcon` |
| R7 | Al agregar se guarda en BD con «Created at …» | `insertTask()` con `createdAt` |
| R8 | ✓ en la fila marca como completada: «Completed at …» y aparece 🗑 | `updateTask()` con `completedAt` |
| R9 | 🗑 → diálogo → borrar → Snackbar con «UNDO» | `MaterialAlertDialogBuilder` + `deleteTask()` + evento |
| R10 | «UNDO» la vuelve a agregar con «Created at» de ese momento | `insertTask()` con `createdAt` nuevo y `completedAt = null` |
| R11 | Ítem de menú que oculta / muestra la zona de agregar | `isAddZoneVisible` en el estado |
| R12 | ViewModel + repositorio (`suspend` / `Flow`) + Room real | Toda la arquitectura |

Ahora decide **qué datos hay**:

- **En la base de datos** (una fila por tarea): `id`, `description`, `category`, `createdAt`, `completedAt`. No hace falta un `Boolean` de «completada»: si `completedAt` es `null`, está pendiente.
- **En el estado de la pantalla** (`MainState`): la lista de tareas, el texto que se está escribiendo, la categoría elegida y si la zona de agregar se ve.
- **Eventos de un solo uso**: el Snackbar de «deleted · UNDO».

> [!note] ¿Por qué el texto y la categoría van en el estado?
> Porque si giras el móvil la actividad se destruye y se vuelve a crear, pero el ViewModel sobrevive. Lo que está en el ViewModel no se pierde. [[18 - ViewModel|Ver tema 18]]

---

## 2. Crear el proyecto y configurar Gradle

1. *New Project → Empty Views Activity*. Nombre `PracticaTasks`, paquete `es.iessaladillo.pedrojoya.tasks`, lenguaje Kotlin.
2. Prepara el proyecto como siempre ([[Guía - Cómo hacer un ejercicio de Android#Paso 3 · Preparar el proyecto (siempre igual)|receta, paso 3]]): ViewBinding activado, `layout` renombrado a `main_activity.xml`, tema propio.
3. Sustituye los tres archivos de Gradle por estos y pulsa **Sync Now**.

**`gradle/libs.versions.toml`**: aquí se declaran las versiones y los nombres cortos de cada librería.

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

**`build.gradle.kts` del proyecto**: declara los plugins, sin aplicarlos (`apply false`).

```kotlin
// Plugins a aplicar durante la construcción
plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.ksp) apply false
}
```

**`app/build.gradle.kts`**: aplica los plugins y añade las dependencias.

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

Qué es cada dependencia nueva:

| Dependencia | Para qué la necesitas | Si te la olvidas… |
| --- | --- | --- |
| plugin `ksp` | Lee `@Entity`, `@Dao`, `@Database` y **genera** el código de Room al compilar | Al ejecutar: `AppDatabase_Impl does not exist` |
| `room3-runtime` | La librería Room (ya incluye corrutinas y `Flow`) | No se reconocen las anotaciones |
| `ksp(room3-compiler)` | El generador de código. Va con **`ksp(…)`**, no con `implementation` | Igual que sin el plugin |
| `sqlite-bundled` | El motor SQLite metido dentro del APK | No existe `BundledSQLiteDriver` |
| `activity-ktx` | `by viewModels { }` | `viewModels` sale en rojo |
| `lifecycle-viewmodel-ktx` | `ViewModel` y `viewModelScope` | `viewModelScope` sale en rojo |
| `lifecycle-runtime-ktx` | `lifecycleScope` y `repeatOnLifecycle` | `repeatOnLifecycle` sale en rojo |
| `recyclerview` | La lista | `RecyclerView`/`ListAdapter` en rojo |

> [!warning] Si te dan la plantilla de los apuntes (con `sqlite-framework`)
> En los apuntes del [[23 - Room#3. Configuración|tema 23]] se puede elegir `sqlite-framework` (el SQLite del móvil) en vez de `sqlite-bundled`. Las dos valen, pero **cambian una línea del paso 6**:
> - `sqlite-bundled` → hay que poner `.setDriver(BundledSQLiteDriver())` al construir la base de datos (es lo que hace esta guía).
> - `sqlite-framework` → no se pone `setDriver`: Room 3 usa ese driver por defecto, y el `databaseBuilder` queda igual que en los apuntes.

> [!success] ✅ Comprueba
> *Sync Now* acaba sin errores y la app (aún vacía) arranca en el emulador. Si Gradle protesta por versiones, revisa que KSP, AGP, Kotlin y Room vayan coordinados ([[23 - Room#2. Dependencias y coordinación de versiones|tema 23 · 2]]).

---

## 3. Recursos - textos, medidas, tema, iconos y menú

**`res/values/strings.xml`**: todos los textos de las capturas, con el prefijo `main_`.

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

- `%1$s` es un hueco que se rellena desde Kotlin: `getString(R.string.main_item_created_at, fecha)`.
- «UNDO» va en mayúsculas porque Material 3 ya no las pone solo en los botones del Snackbar.

**`res/values/dimens.xml`**:

```xml
<resources>
    <dimen name="main_padding">16dp</dimen>
    <dimen name="main_btnAdd_marginStart">8dp</dimen>
    <dimen name="main_item_padding">16dp</dimen>
    <dimen name="main_item_lblDescription_marginStart">16dp</dimen>
    <dimen name="main_empty_drawablePadding">8dp</dimen>
</resources>
```

**`res/values/themes.xml`**: tema **sin action bar**, porque la barra será una `MaterialToolbar` dentro del *layout* (así le podemos poner el menú desde el XML).

```xml
<resources>
    <!-- Sin action bar: la barra superior es la MaterialToolbar del layout -->
    <style name="Theme.App" parent="Theme.Material3.DayNight.NoActionBar" />
</resources>
```

**Iconos.** *botón derecho en `res` → New → Vector Asset → Clip art* y crea estos ocho. El nombre del archivo es el que importa:

| Archivo | Clip art | Dónde se usa |
| --- | --- | --- |
| `ic_home` | `home` | Categoría HOME (y el icono inicial del cuadro) |
| `ic_work` | `work` | Categoría WORK |
| `ic_leisure` | `star` | Categoría LEISURE |
| `ic_other` | `label` | Categoría OTHER |
| `ic_send` | `send` | Botón de agregar |
| `ic_check` | `check` | Botón de completar de cada fila |
| `ic_delete` | `delete` | Botón de eliminar de cada fila |
| `ic_list` | `list` | Ítem de menú y dibujo de la *emptyview* |

Todos quedan así, cambiando solo el `pathData` (este es `ic_home.xml`):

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

**`res/menu/main_menu.xml`**: *botón derecho en `res` → New → Android Resource File → Resource type: Menu*.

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

`app:showAsAction="always"` hace que salga **como icono** en la barra y nunca escondido en los tres puntos. [[13 - Menús#2. Atributos para ítems de menú de una app bar|Ver tema 13 · 2]]

> [!success] ✅ Comprueba
> *Build → Make Project* compila. Si un recurso tiene un error (una comilla mal cerrada en `strings.xml`, por ejemplo), sale aquí.

---

## 4. Los layouts - pantalla y fila

### 4.1 `main_activity.xml`

Mira la figura 1 de arriba abajo: **barra · zona de agregar · línea · lista (o «No tasks yet»)**. Eso es un `LinearLayout` vertical con cuatro hijos:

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

Pieza a pieza:

- **`android:fitsSystemWindows="true"`** en la raíz: deja hueco para la barra de estado y la de navegación del móvil, para que la barra «Tasks» no quede debajo de la hora.
- **`MaterialToolbar`**: `app:menu` mete el menú del paso 3, `app:titleCentered` centra «Tasks». [[12 - App bar#2. MaterialToolbar|Ver tema 12 · 2]]
- **`llAddZone`**: un `LinearLayout` **horizontal** con el cuadro y el botón. Tiene `id` porque el menú lo ocultará entero.
  - El `TextInputLayout` lleva `layout_width="0dp"` + `layout_weight="1"`: ocupa todo el ancho que deje libre el botón.
  - `app:startIconDrawable="@drawable/ic_home"`: el icono de la categoría, a la izquierda **dentro** del cuadro. Empieza en HOME. [[04 - Vistas básicas I#7. TextInputLayout|Ver tema 4 · 7]]
  - `android:imeOptions="actionSend"`: el botón de abajo a la derecha del teclado será «enviar» (R4). [[08 - Gestión de la entrada de texto#3. ImeOptions|Ver tema 8 · 3]]
  - `android:inputType="textCapSentences"`: el teclado empieza la frase en mayúscula.
  - `btnAdd`: un `MaterialButton` **sin texto**, solo con `app:icon`. El estilo `IconButton.Filled.Tonal` lo hace redondo con fondo suave, como en las capturas. Lleva `contentDescription` porque no tiene texto.
- **`MaterialDivider`**: la línea fina debajo de la zona de agregar.
- **`FrameLayout`** con `layout_height="0dp"` + `layout_weight="1"`: ocupa todo lo que queda de pantalla. Dentro van **la lista y la *emptyview*, una encima de otra**; desde Kotlin se enseña solo una. [[09 - ViewGroups básicos#1. FrameLayout|Ver tema 9 · 1]]
  - `lblEmpty` usa `app:drawableTopCompat` para poner el icono encima del texto sin necesitar un `ImageView`.

> [!tip] Versión mínima si vas con prisa
> El estilo del botón y el `MaterialDivider` son estética. Un `MaterialButton` normal con `app:icon` y un `View` de `1dp` de alto con fondo gris hacen lo mismo.

### 4.2 `main_item.xml`

Mira una fila de la figura 2: **icono · (texto encima de la fecha) · botón**. Un `LinearLayout` horizontal; el bloque del medio es otro `LinearLayout`, vertical:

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

- El bloque del medio tiene `layout_weight="1"`: empuja los botones al borde derecho.
- Hay **dos** botones, `btnComplete` (✓) y `btnDelete` (🗑, con `visibility="gone"` al principio). Desde Kotlin se enseña uno u otro según la tarea esté pendiente o completada (R8).

> [!success] ✅ Comprueba
> Abre los dos *layouts* en la vista *Design*: la pantalla se parece a la figura 1 y la fila a una de la figura 2.

---

## 5. La capa de datos con Room

Crea el paquete **`data`** (*botón derecho en el paquete → New → Package*). Aquí van cuatro archivos, en este orden. [[23 - Room#4. Elementos principales|Ver tema 23 · 4. Elementos principales]]

### 5.1 `TaskCategory.kt`: las categorías

```kotlin
package es.iessaladillo.pedrojoya.tasks.data

// Las cuatro categorías del enunciado. Room guarda un enum como texto (su nombre)
enum class TaskCategory {
    HOME, WORK, LEISURE, OTHER;

    // La categoría siguiente; después de OTHER se vuelve a HOME
    fun next(): TaskCategory = entries[(ordinal + 1) % entries.size]
}
```

- Un `enum` con las cuatro categorías del enunciado (R6).
- `next()`: `entries` es la lista de valores del enum y `ordinal` la posición de este (HOME = 0 … OTHER = 3). El `% entries.size` hace que después de 3 vuelva a 0. Así: HOME → WORK → LEISURE → OTHER → HOME.
- Room sabe guardar un `enum` sin ayuda: lo guarda como texto (`"WORK"`).

### 5.2 `Task.kt`: la entidad (= la tabla)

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

- **`@Entity(tableName = "tasks")`**: Room crea la tabla `tasks` con una columna por propiedad. [[23 - Room#5.1 Nombre de la tabla|Ver 23 · 5.1]]
- **`@PrimaryKey(autoGenerate = true)` + `val id: Long = 0`**: el id lo pone Room al insertar. Gracias al `= 0` puedes crear una tarea sin pasarle el id. [[23 - Room#5.3 Clave primaria|Ver 23 · 5.3]]
- **`@ColumnInfo(name = "created_at")`**: el nombre de la columna en la tabla. Ojo: en las consultas (`@Query`) se usa **este** nombre, no el de Kotlin. [[23 - Room#5.2 Nombre de un campo|Ver 23 · 5.2]]
- **`createdAt: Long`**: la fecha se guarda como un número, los milisegundos de `System.currentTimeMillis()`. Se convierte a «10/12/2024 09:02» solo al pintarla.
- **`completedAt: Long? = null`**: el `?` hace que la columna admita `NULL`. `null` = pendiente; con valor = completada. [[23 - Room#5.4 Campo NOT NULL|Ver 23 · 5.4]]
- Es una `data class`: tiene `copy()` (lo usaremos para completar y para deshacer) y `==` compara todos los campos (lo usará el adaptador).

### 5.3 `TaskDao.kt`: las operaciones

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

- **`@Dao interface`**: tú solo declaras las funciones; Room escribe el código que las hace funcionar. [[23 - Room#6. DAOs|Ver 23 · 6]]
- **`queryAllTasks(): Flow<List<Task>>` SIN `suspend`**: devuelve un flujo. Cada vez que algo cambia en la tabla `tasks`, Room repite la consulta y manda la lista nueva por el flujo. Esto es lo que hace que la pantalla se actualice sola.
- **`insertTask`, `updateTask`, `deleteTask` CON `suspend`**: Room los ejecuta fuera del hilo principal (si no, la app se bloquearía o Room daría error). [[23 - Room#6.6 Uso de corrutinas|Ver 23 · 6.6]]
- **`@Update` y `@Delete`** buscan la fila **por la clave primaria** de la tarea que les pasas: por eso basta con pasar la tarea.
- **`OnConflictStrategy.REPLACE`**: al deshacer un borrado se vuelve a insertar la tarea con su mismo `id`. Si ese id existiera, en vez de fallar la sustituye.

> [!warning] La regla de oro del Dao
> **`Flow` → sin `suspend`. Todo lo demás → con `suspend`.** Un `suspend fun …(): Flow<…>` es un error típico de examen.

### 5.4 `AppDatabase.kt`: la base de datos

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

- Clase **abstracta** que hereda de `RoomDatabase`, con la lista de entidades y la versión. [[23 - Room#7.1 Anotación @Database|Ver 23 · 7.1]]
- Una propiedad **abstracta** por cada Dao: Room genera su implementación.
- `exportSchema = false`: no queremos que guarde el esquema en JSON (sin esto sale un aviso al compilar).

> [!success] ✅ Comprueba
> *Build → Make Project* compila. Si KSP falla con un mensaje sobre la consulta, revisa los nombres de la `@Query`: tienen que ser los de la **tabla** (`tasks`, `created_at`).

---

## 6. Repositorio, clase App y manifiesto

### 6.1 `Repository.kt` y `DefaultRepository.kt`

El enunciado pide un repositorio que «exponga métodos que sean *suspend functions* o que retornen *flows*». Se hace con una **interfaz** (qué se puede pedir) y una **implementación** (cómo se hace, aquí con Room):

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

- `DefaultRepository` recibe el Dao en el constructor y cada método **delega** en él.
- ¿Para qué tanta capa si solo delega? Para que el ViewModel no sepa que hay Room detrás: si mañana los datos vinieran de internet, solo cambiaría esta clase.

### 6.2 `App.kt`: una sola base de datos para toda la app

Va en el paquete **principal** (no en `data` ni en `ui`):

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

    // Un único repositorio para toda la app; la actividad lo recoge de aquí para la factoría
    val repository: Repository by lazy { DefaultRepository(db.taskDao) }
}
```

- `App` hereda de `Application`. Android crea **un único objeto** de esta clase al arrancar la app, antes que cualquier actividad.
- **`by lazy`**: la base de datos se construye la primera vez que se usa, y nunca más. Construirla es lento, y si la construyeras en la actividad, **cada giro** crearía otra. [[23 - Room#7.1 Anotación @Database|Ver 23 · 7.1]]
- `Room.databaseBuilder(contexto, clase, "tasks.db")`: `"tasks.db"` es el nombre del archivo en el móvil.
- `.setDriver(BundledSQLiteDriver())`: el SQLite de `sqlite-bundled` (ver el aviso del [[#2. Crear el proyecto y configurar Gradle|paso 2]] si usas `sqlite-framework`).
- `repository`: público, para que la actividad lo recoja y se lo pase a la factoría del ViewModel.

### 6.3 `AndroidManifest.xml`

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

Dos cambios respecto al de siempre:
- **`android:name=".App"`** en `<application>`: sin esto Android **no** usa tu clase `App` y el `application as App` de la actividad fallará con `ClassCastException`.
- **`android:name=".ui.MainActivity"`**: la actividad se ha movido al paquete `ui` (muévela con *Refactor → Move* para que Android Studio cambie todo solo).

> [!success] ✅ Comprueba
> Compila y la app arranca igual que antes (todavía no hemos tocado la actividad).

---

## 7. Estado, eventos y ViewModel

Crea el paquete **`ui`** (si no lo creaste al mover la actividad).

### 7.1 `MainState.kt`: lo que la pantalla necesita para dibujarse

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

Son las cuatro cosas que decidimos en el [[#1. Leer el enunciado y sacar la lista de requisitos|paso 1]], cada una con su valor inicial: sin tareas, sin texto, categoría HOME y zona visible (figura 1).

### 7.2 `MainUiEvent.kt`: lo que pasa una sola vez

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

El Snackbar **no** es estado: si lo guardaras en `MainState`, volvería a salir al girar el móvil. Por eso va como evento: se manda una vez y se consume una vez. Lleva el id del texto y el dato de su hueco, el id del texto de la acción («UNDO») y la acción (una lambda). Son ids (`R.string.…`) y no textos para que el ViewModel no necesite el `Application`: el `getString` lo hace la actividad. [[18 - ViewModel#6. Envío de mensajes desde el ViewModel a la UI|Ver 18 · 6]]

### 7.3 `MainViewModel.kt`: el cerebro de la pantalla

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

Por partes, de arriba abajo:

1. **Constructor**: recibe solo el `Repository` (para los datos). Los textos del Snackbar los manda como ids y la actividad hace el `getString`, así que no necesita el `Application`.
2. **`_state` / `state`**: el estado, privado y modificable dentro (`MutableStateFlow`), público y de solo lectura fuera (`StateFlow`). [[18 - ViewModel#4. Uso de StateFlow para contener el estado de la actividad en el ViewModel|Ver 18 · 4]]
3. **`_events` / `events`**: un `Channel` con *buffer* (si llega un evento mientras la actividad no escucha, se guarda) expuesto como `Flow` con `receiveAsFlow()`.
4. **`init`**: lo más importante. Se suscribe **una vez** al `Flow` de Room y mete cada lista que llega en el estado con `_state.update { it.copy(tasks = tasks) }`. Desde aquí, la lista se mantiene sola.
5. **Acciones de la pantalla** (no tocan la BD, solo el estado): `onDescriptionChanged()` guarda lo que se escribe, `onCategoryClicked()` pasa a `category.next()` y `onToggleAddZone()` invierte `isAddZoneVisible`.
6. **`onAddTask()`**: si el texto está vacío, `return` (R3). Si no, crea la `Task` con la descripción, la categoría elegida y `createdAt = ahora`; vacía el texto del estado y la inserta en una corrutina (`viewModelScope.launch`, porque `addTask` es `suspend`).
7. **`onCompleteTask(task)`**: `task.copy(completedAt = ahora)` y `updateTask` (R8). La copia tiene el mismo `id`, así que Room actualiza esa fila.
8. **`undoDeleteTask(task)`**: vuelve a insertar la tarea como pendiente y creada «ahora»: `copy(createdAt = ahora, completedAt = null)` (R10).
9. **`onDeleteTask(task)`**: borra y **después** manda el evento del Snackbar, con la acción `{ undoDeleteTask(task) }` (R9). Va dentro del mismo `launch` para que el Snackbar salga cuando el borrado ya está hecho.
10. **`Factory`**, clase anidada que recibe el repositorio: el ViewModel tiene parámetros, así que Android no sabe crearlo solo. La actividad llega al `App` con su propiedad `application` y le pasa `app.repository`, así que `create(modelClass)` no necesita los `extras`. [[23 - Room#7.1 Anotación @Database|Ver 23 · 7.1]] · [[18 - ViewModel#2. Factoría de viewmodels|Ver 18 · 2]]

> [!note] Fíjate en lo que NO hace el ViewModel
> En ningún sitio hace `tasks + nuevaTarea` ni `tasks - tarea`. Solo escribe en la base de datos; la lista nueva llega por el `init`.

> [!success] ✅ Comprueba
> Compila. Todavía no se ve nada nuevo: la actividad aún no mira al ViewModel.

---

## 8. La lista - icono de categoría, DiffCallback y adaptador

### 8.1 `TaskCategoryIcons.kt`: qué icono tiene cada categoría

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

Una **propiedad de extensión**: le añade a `TaskCategory` una propiedad `iconResId` sin tocar el `enum`. Así la capa de datos no sabe nada de *drawables*, y en la UI puedes escribir `task.category.iconResId`. La usan el adaptador (icono de cada fila) y la actividad (icono del cuadro).

### 8.2 `TaskDiffCallback.kt`: cómo comparar dos tareas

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

El `ListAdapter` compara la lista vieja con la nueva para animar solo lo que cambia:
- `areItemsTheSame`: ¿es la misma tarea? → mismo `id`.
- `areContentsTheSame`: ¿ha cambiado algo de lo que se ve? → `==` de la `data class`. Al completar una tarea cambia `completedAt`, así que solo esa fila se redibuja.

[[20 - Listas#10. ListAdapter|Ver 20 · 10. ListAdapter]]

### 8.3 `MainAdapter.kt`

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

- **Dos lambdas en el constructor**: qué hacer al pulsar ✓ y qué hacer al pulsar 🗑. El adaptador no decide nada: solo avisa a la actividad de qué tarea se ha pulsado.
- **`onCreateViewHolder`**: infla `main_item.xml` con su *binding*.
- **`ViewHolder` es `inner`**: así puede usar las lambdas y `currentList` del adaptador.
- **`init` del `ViewHolder`**: los dos `setOnClickListener` se ponen **una vez**, al crear la fila. Para saber qué tarea es, usan `bindingAdapterPosition` y comprueban que no sea `NO_POSITION` (puede pasar si la fila se está borrando). [[20 - Listas#8. OnItemClick listener|Ver 20 · 8]]
- **`bind(task)`**: pinta una tarea:
  - el icono con `setImageResource(task.category.iconResId)`;
  - la fecha con `SimpleDateFormat("dd/MM/yyyy HH:mm")`: «Created at …» si `completedAt` es `null`, «Completed at …» si no;
  - **las dos** visibilidades: ✓ si está pendiente, 🗑 si está completada.

> [!warning] Por qué hay que fijar SIEMPRE las dos visibilidades
> Las filas se **reciclan**: una fila que mostraba una tarea completada (con 🗑) puede reutilizarse para una pendiente. Si en `bind()` solo pusieras `btnDelete.isVisible = true` en un caso, el 🗑 se quedaría puesto donde no toca.

> [!success] ✅ Comprueba
> Compila. Las filas se verán en cuanto la actividad conecte el adaptador.

---

## 9. La actividad

La actividad **solo hace dos cosas**: avisar al ViewModel de lo que toca el usuario y pintar el estado. Archivo completo:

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

    private fun setupAddZone() {
        binding.txtTask.doAfterTextChanged { viewModel.onDescriptionChanged(it.toString()) }
        // Icono de la categoría (startIcon): siguiente categoría
        binding.tilTask.setStartIconOnClickListener { viewModel.onCategoryClicked() }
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

    private fun setupList() {
        binding.lstTasks.apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            addItemDecoration(DividerItemDecoration(this@MainActivity, DividerItemDecoration.VERTICAL))
            adapter = this@MainActivity.adapter
        }
    }

    private fun setupViews() {
        setupToolbar()
        setupAddZone()
        setupList()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)
        setupViews()
        observeViewModel()
    }
}
```

Las funciones están **en orden de uso**: cada una va después de las que llama, y `onCreate()`, por donde empieza Android, va al final. Léelas de abajo arriba para seguir el orden en que se ejecutan:

1. **`onCreate()`**: pone el *layout*, llama a `setupViews()` y a `observeViewModel()`.
2. **`setupViews()`** reparte el trabajo en tres:
   - **`setupToolbar()`**: el clic del menú va a `onMenuItemClick()`, que con un `when` sobre `R.id.mnuToggleAddZone` llama a `viewModel.onToggleAddZone()` (R11). [[12 - App bar#2. MaterialToolbar|Ver 12 · 2]]
   - **`setupAddZone()`**:
     - `doAfterTextChanged` → `onDescriptionChanged()`: cada letra que escribes llega al estado.
     - `setStartIconOnClickListener` → `onCategoryClicked()`: pulsar el icono del cuadro cambia de categoría (R6).
     - `setOnEditorActionListener`: la tecla enviar del teclado (`IME_ACTION_SEND`) o el Enter de un teclado físico (`IME_NULL`) → `onAddTask()` (R4). Igual que en la [[Práctica 1 - BMI|Práctica 1]] pero con *send* en vez de *done*.
     - `btnAdd` → `onAddTask()` (R5).
   - **`setupList()`**: `LinearLayoutManager` (lista vertical), una línea entre filas (`DividerItemDecoration`) y el adaptador.
3. **`observeViewModel()`**: con `lifecycleScope.launch { repeatOnLifecycle(STARTED) { … } }` recolecta **dos** flujos, cada uno en su `launch` para que vayan a la vez: el estado → `render()` y los eventos → `handleEvent()`. [[18 - ViewModel#5. Recolección del estado desde la actividad|Ver 18 · 5]]
4. **`render(state)`** pinta todo:
   - `submitList(state.tasks)`: la lista;
   - `lblEmpty.isVisible = tasks.isEmpty()`: la *emptyview* (R1);
   - `llAddZone.isVisible`: la zona de agregar (R11);
   - `setStartIconDrawable(category.iconResId)`: el icono de la categoría elegida;
   - `btnAdd.isEnabled = description.isNotBlank()`: el botón gris si no hay texto (R3);
   - el `if` antes de `setText`: solo reescribe el cuadro cuando el ViewModel lo ha cambiado (al vaciarlo tras agregar). Sin el `if`, cada letra provocaría un `setText` y el cursor saltaría.
5. **`handleEvent()` → `showMessage()`**: el Snackbar con `setAction("UNDO") { event.action.invoke() }` (R9 y R10). [[07 - Mensajes emergentes#2. Snackbar|Ver 7 · 2]]
6. **Las lambdas del adaptador** (propiedad `adapter`):
   - ✓ → `viewModel.onCompleteTask(task)`;
   - 🗑 → `showDeleteConfirmation(task)`: el diálogo con «Cancel» (no hace nada) y «Accept», que llama a `viewModel.onDeleteTask(task)`. [[07 - Mensajes emergentes#3. Diálogos|Ver 7 · 3]]

> [!question] ¿Por qué el diálogo lo abre la actividad y el Snackbar lo pide el ViewModel?
> El diálogo es solo **preguntar** al usuario (presentación): todavía no ha pasado nada en los datos. El Snackbar sale **porque se ha borrado** algo en la base de datos, y eso lo sabe el ViewModel.

> [!success] ✅ Comprueba
> Ejecuta: «No tasks yet» y el botón de enviar gris. Escribe y agrega: aparece la tarea. Sigue con el paso 10.

---

## 10. Probar contra el enunciado

Repasa la lista del [[#1. Leer el enunciado y sacar la lista de requisitos|paso 1]] **requisito por requisito**:

| Nº | Prueba | Debe pasar… |
| --- | --- | --- |
| R1 | Arrancar con la app recién instalada | «No tasks yet» en el centro (figura 1) |
| R3 | Dejar el cuadro vacío (o solo espacios) | El botón está gris y la tecla enviar no agrega |
| R4 | Escribir «Estudiar Room» y pulsar ➤ **del teclado** | Aparece con «Created at …» y el cuadro se vacía |
| R5 | Escribir otra y pulsar el **botón redondo** | Igual |
| R6 | Pulsar el icono del cuadro varias veces y agregar | Casa → maletín → estrella → etiqueta → casa; la tarea sale con ese icono |
| R8 | Pulsar ✓ | «Completed at …» y el ✓ pasa a 🗑 (figura 3) |
| R9 | 🗑 → «Cancel» | No pasa nada |
| R9 | 🗑 → «Accept» | Desaparece y sale «… deleted · UNDO» (figuras 4 y 5) |
| R10 | Pulsar «UNDO» enseguida | Vuelve como **pendiente**, con la hora actual |
| R11 | Pulsar ≡ dos veces | Se oculta la zona (figura 6) y vuelve |
| — | Escribir algo a medias y **girar** el móvil | Sigue el texto, la categoría y la zona como estaban |
| R7 | **Cerrar la app** desde recientes y abrirla | Las tareas siguen ahí: están en la base de datos |

> [!tip] Ver la base de datos por dentro
> Con la app en marcha: *View → Tool Windows → App Inspection → Database Inspector*. Abre la tabla `tasks` y verás aparecer filas, cambiar `completed_at` y desaparecer filas mientras usas la app. [[23 - Room#9. Depuración de la base de datos|Ver 23 · 9]]

---

## 11. Errores típicos

| Síntoma | Causa | Solución |
| --- | --- | --- |
| Al ejecutar: `AppDatabase_Impl does not exist` | Falta el plugin `ksp` o el compilador está como `implementation` | Plugin `ksp` en los dos `build.gradle.kts` y `ksp(libs.androidx.room.compiler)` |
| KSP falla al compilar señalando una `@Query` | Nombre de tabla o columna mal (`createdAt` en vez de `created_at`) | En `@Query` van los nombres de la **tabla** |
| No compila el Dao con un `Flow` | `suspend fun …(): Flow<…>` | Quita el `suspend` de las que devuelven `Flow` |
| Una función del Dao sin `suspend` no compila, o la app se cierra con `Cannot access database on the main thread` | Se olvidó el `suspend` en una función que no devuelve `Flow` | Añade `suspend` y llámala dentro de `viewModelScope.launch` |
| `ClassCastException: Application cannot be cast to App` | Falta `android:name=".App"` en el manifiesto | Añádelo en `<application>` |
| `viewModels` / `viewModelScope` / `repeatOnLifecycle` en rojo | Faltan `activity-ktx` o las de `lifecycle` | Ver la tabla del [[#2. Crear el proyecto y configurar Gradle|paso 2]] |
| La lista no cambia al agregar o borrar | Se cargó con una consulta normal en vez de recolectar el `Flow` | Recolecta `queryAllTasks()` en el `init` del ViewModel |
| Sale 🗑 en tareas pendientes al hacer *scroll* | En `bind()` solo se fija una visibilidad | Fija **las dos** en cada `bind()` |
| El cursor salta al principio al escribir | `render()` hace `setText` siempre | El `if` que compara antes de `setText` |
| El Snackbar vuelve a salir al girar | El mensaje se guardó en el estado | Va como evento por el `Channel` |
| UNDO no hace nada | La acción del Snackbar no llama al ViewModel, o la tarea se reinserta sin `copy` | `action = { undoDeleteTask(task) }` con `copy(createdAt = ahora, completedAt = null)` |
| Al deshacer, la tarea vuelve como completada | Falta `completedAt = null` en la copia | Ponlo en `undoDeleteTask()` |

---

## 12. Plan para el examen

**Orden de trabajo** (el mismo de esta guía; cada bloque acaba compilando):

1. **Papel** (5 min): lista de requisitos, entidad (qué columnas) y `MainState`.
2. **Gradle** (5 min): sincroniza al principio, que es lo que más tarda.
3. **Datos** (15 min): entidad → Dao → `AppDatabase` → repositorio → `App` → manifiesto. **Compila.**
4. **ViewModel** (15 min): estado, evento, `init` con el `Flow`, acciones y factoría. **Compila.**
5. **Layouts y recursos** (15 min): `main_activity`, `main_item`, menú, textos e iconos.
6. **Adaptador** (10 min) y **actividad** (15 min). **Ejecuta.**
7. **Probar** con la tabla del paso 10 y arreglar.

**Lo que tienes que saber escribir de memoria** (lo demás se deduce):
- `@Entity` + `@PrimaryKey(autoGenerate = true) val id: Long = 0` + `@ColumnInfo(name = …)`.
- El Dao con la regla `Flow` sin `suspend`.
- `@Database(entities = [...], version = 1) abstract class AppDatabase : RoomDatabase()`.
- `Room.databaseBuilder(applicationContext, AppDatabase::class.java, "nombre.db").build()` dentro de `App` con `by lazy`, y `android:name=".App"`.
- La factoría `class Factory(private val repository: Repository)` y `by viewModels { MainViewModel.Factory((application as App).repository) }`.
- `init { viewModelScope.launch { repository.queryAll().collect { … } } }`.
- `repeatOnLifecycle(Lifecycle.State.STARTED)` con dos `launch`.

**Si vas mal de tiempo**, recorta por aquí (en este orden): estilos del botón y la línea separadora → cambiar de categoría (deja siempre HOME) → ocultar la zona con el menú. Lo que **no** se puede recortar es la cadena Room → repositorio → ViewModel → lista, porque es lo que el enunciado exige.

---

## Chuleta final

| Necesito… | Escribo… | Dónde |
| --- | --- | --- |
| Una tabla | `@Entity(tableName = "tasks") data class Task(…)` | `data/Task.kt` |
| Id automático | `@PrimaryKey(autoGenerate = true) val id: Long = 0` | `Task` |
| Columna que admite NULL | `val completedAt: Long? = null` | `Task` |
| Lista que se actualiza sola | `@Query("SELECT * FROM tasks ORDER BY id") fun queryAllTasks(): Flow<List<Task>>` | `TaskDao` |
| Insertar / actualizar / borrar | `@Insert` · `@Update` · `@Delete` + `suspend fun` | `TaskDao` |
| La base de datos | `@Database(entities = [Task::class], version = 1) abstract class AppDatabase : RoomDatabase()` | `data/AppDatabase.kt` |
| Construirla una vez | `Room.databaseBuilder(…).build()` con `by lazy` en `App` | `App.kt` + manifiesto |
| Repositorio | `interface Repository` + `class DefaultRepository(taskDao)` | `data/` |
| Pasar el repositorio al ViewModel | `MainViewModel.Factory((application as App).repository)` | `MainActivity` + `MainViewModel.Factory` |
| Escuchar la BD | `init { viewModelScope.launch { repository.queryAllTasks().collect { … } } }` | `MainViewModel` |
| Cambiar el estado | `_state.update { it.copy(…) }` | `MainViewModel` |
| Snackbar desde el ViewModel | `_events.send(MainUiEvent.ShowMessage(…))` | `MainViewModel` |
| Completar | `updateTask(task.copy(completedAt = System.currentTimeMillis()))` | `MainViewModel` |
| Deshacer borrado | `addTask(task.copy(createdAt = ahora, completedAt = null))` | `MainViewModel` |
| Lista | `ListAdapter<Task, ViewHolder>(TaskDiffCallback)` + `submitList()` | `MainAdapter` |
| Icono pulsable en el cuadro | `app:startIconDrawable` · `setStartIconOnClickListener` · `setStartIconDrawable` | *layout* + actividad |
| Tecla enviar | `imeOptions="actionSend"` + `IME_ACTION_SEND` | *layout* + actividad |
| Menú en la barra | `app:menu` + `setOnMenuItemClickListener` | *layout* + actividad |
| Formatear la fecha | `SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault()).format(Date(millis))` | `MainAdapter` |

> [!check] Checklist antes de entregar
> - [ ] Plugin `ksp` y las dependencias de Room, ViewModel y lifecycle.
> - [ ] `@Query` con nombres de **tabla**; `Flow` sin `suspend`, lo demás con `suspend`.
> - [ ] `App` con `by lazy` y `android:name=".App"` en el manifiesto.
> - [ ] Factoría con el repositorio y `by viewModels { MainViewModel.Factory((application as App).repository) }`.
> - [ ] `init` del ViewModel recolectando el `Flow` de Room.
> - [ ] `bind()` fija las dos visibilidades de los botones.
> - [ ] Diálogo antes de borrar, Snackbar con UNDO después.
> - [ ] Las 12 pruebas del [[#10. Probar contra el enunciado|paso 10]], incluidas girar y cerrar la app.

## Guía relacionada

- [[Práctica 3 - Tasks]] · el enunciado con las capturas, la solución y su esquema.
- [[Guía - Cómo hacer un ejercicio de Android]] · la receta general de 7 pasos.
- [[23 - Room]] · [[18 - ViewModel]] · [[20 - Listas]] · [[22 - Corutinas]] · la teoría de cada capa.
- [[Examen 2025-26 - Android StockKeeper RA1-RA2 (1T)]] · el examen del curso pasado con el mismo esqueleto: después de esta guía, intenta hacerlo.
