---
asignatura: Optativa
tema: 4-23
tipo: ejercicio
estado: completo
fecha: 2026-11-23
tags:
  - DAM/ejercicio
  - DAM/optativa/android-room
  - DAM/optativa/android-examenes
  - DAM/optativa/ejercicios
---

# Examen 2025-26 · StockKeeper resuelto paso a paso

> [!info] Origen
> **Optativa** · [[DAM/Programacion_Multimedia_y_Dispositivos_Moviles/Indice|temario en Programación Multimedia y Dispositivos Móviles]] · Examen del 1.er trimestre del curso pasado (RA1 y RA2)  
> Enunciado original, fotos y solución del compañero: [[Examen 2025-26 - Android StockKeeper RA1-RA2 (1T)]]  
> Modelo en el que se calca: [[Práctica 3 - Tasks]] · [[Guía - Tutorial Tasks paso a paso]]  
> Apuntes en los que se apoya: [[23 - Room]] · [[18 - ViewModel]] · [[20 - Listas]] · [[03 - Recursos]] · [[13 - Menús]] · todos los términos, en [[#Dónde se explica cada término]]

> [!note] Sobre la solución
> Solución desarrollada para esta nota (no es la del profesor ni la del compañero), con **la misma arquitectura y el mismo estilo que [[Práctica 3 - Tasks|Tasks]]**, para que lo que estudias te sirva para las dos: paquete `es.iessaladillo.pedrojoya.stockkeeper`, `main_activity.xml`, ViewBinding con `by lazy`, Room 3, repositorio, `MainState` + `MainViewModel` con factoría y `ListAdapter`.
>
> **Solo usa lo que se ha dado** en los apuntes de Android (temas 1–23), de Kotlin y, para las fechas, de Programación básica. Se comprobó término a término: la tabla [[#Dónde se explica cada término]] enlaza cada uno con su apartado, y [[#Comprobación - solo lo que se ha dado]] cuenta qué se cambió para conseguirlo.
>
> Compilada **sin conexión** (`./gradlew --offline assembleDebug`, reutilizando las librerías que ya descargó Tasks) y probada en el emulador *Medium Phone* (API 33) en inglés y en español: guardar con el botón y con la tecla ✓ (Done) del teclado, cambiar la prioridad, descatalogar, filtrar, borrar con el diálogo (cancelar y aceptar), deshacer con el Snackbar y cerrar y abrir la app sin perder datos.
>
> El Kotlin lleva la explicación en comentarios y las funciones en orden de uso (primero las que se usan y después las que las llaman; `onCreate()` cierra la actividad). El código de esta nota es **el mismo** que el del proyecto.

> [!info] Proyecto
> **Proyecto:** `StockKeeper`  
> **Ruta fuente:** `/home/dublem/Documentos/Programas_clase/Programación Multimedia y para Dispositivos Móviles/Android/Examenes/Examen2025_26_StockKeeper`

> [!important] Cómo usar esta nota (el examen es sin apuntes)
> 1. Léela una vez entera, **con el proyecto abierto** y ejecutando cada paso.
> 2. Después, haz el examen **desde un proyecto vacío y sin mirar**, cronometrándote. Cuando te atasques, apunta en un papel *en qué* y mira solo eso.
> 3. Repítelo hasta que el esqueleto (datos → ViewModel → lista → actividad) te salga solo. Los apartados [[#Lo que tienes que saber de memoria]] y [[#Fallos típicos sin internet]] son tu chuleta para los últimos días.

---

## Índice

- [[#Enunciado]]
- [[#Requisitos y dónde se cumple cada uno]]
- [[#Qué cambia respecto a Tasks]]
- [[#Fallos de la solución del compañero]]
- [[#Comprobación - solo lo que se ha dado]]
- [[#Dónde se explica cada término]]
- [[#Clases y métodos introducidos]]
- [[#Tutorial paso a paso desde cero]]
	- [[#Paso 0 · Plan en papel (5 min)]]
	- [[#Paso 1 · Proyecto y Gradle (10 min)]]
	- [[#Paso 2 · Recursos y textos en dos idiomas (15 min)]]
	- [[#Paso 3 · Los layouts (20 min)]]
	- [[#Paso 4 · La capa de datos con Room (15 min)]]
	- [[#Paso 5 · Repositorio, App y manifiesto (10 min)]]
	- [[#Paso 6 · Estado, eventos y ViewModel (20 min)]]
	- [[#Paso 7 · La fila y el adaptador (15 min)]]
	- [[#Paso 8 · La actividad (20 min)]]
	- [[#Paso 9 · Probar los 18 requisitos (10 min)]]
- [[#Explicación paso a paso]]
- [[#Lo que tienes que saber de memoria]]
- [[#Fallos típicos sin internet]]
- [[#Esquema resumen de conceptos clave]]

---

## Enunciado

> [!question] Enunciado (IES Saladillo · PMDMO 2025-2026 · página 2 de 3)
> Realiza una aplicación Android llamada «StockKeeper» que permita al usuario controlar el inventario de un pequeño almacén, permitiéndole agregar productos, marcarlos como descatalogados, o quitarlos del almacén.
> 1. La pantalla principal mostrará una lista con los productos, con un indicador del número de productos mostrados en la lista.
> 2. Si la lista está vacía, se mostrará una *Empty View* con un mensaje e imagen alusiva al almacén vacío, que solo estará visible si no tenemos productos en el almacén.
> 3. En la parte superior, siempre visible, habrá un área para registrar nuevos productos. El panel de alta consta de un cuadro de texto para el nombre del producto, una vista para indicar la prioridad del producto y un botón de Guardar.
> 4. El producto tiene 3 prioridades: Baja, Media, Alta. Al pulsar el botón de prioridad, este debe cambiar cíclicamente de color y texto/icono (ej. Verde/Baja → Amarillo/Media → Rojo/Alta → Verde…).
> 5. No se permite guardar si el nombre está vacío.
> 6. El teclado virtual debe mostrar la acción «Done» cuando se esté editando el cuadro de texto de producto. Pulsar esta acción en el teclado debe intentar guardar el producto automáticamente sin necesidad de pulsar el botón «Guardar» de la interfaz.
> 7. Al guardar, se almacena: Nombre, Prioridad, Estado (por defecto «En Stock») y Fecha de registro.
> 8. Cada ítem en la lista muestra: Indicador visual de prioridad, Nombre, Texto de estado/fecha y un icono de borrar.
> 9. Si el producto está en stock se mostrará el texto «Registrado: [Fecha/Hora]». Al pulsar el icono de borrar, el producto pasa a estado «Descatalogado». Esto actualiza la base de datos y la interfaz.
> 10. Si el producto está descatalogado, se muestra el texto «Descatalogado: [Fecha/Hora Actual]» (se actualiza la fecha al momento del cambio). Al pulsar el icono de borrar, se lleva a cabo la operación de eliminación del producto.
> 11. Para la eliminación se debe mostrar un diálogo de confirmación que indique «¿Eliminar definitivamente [Nombre Producto]?». Si se cancela, no ocurre nada. Si se acepta, el producto se borra de la BBDD y desaparece de la lista.
> 12. Como resultado de la eliminación se debe mostrar un Snackbar con el mensaje «Producto eliminado» y la acción «DESHACER».
> 13. Si se pulsa «DESHACER», el producto se restaura en la base de datos y en la lista con el estado «Descatalogado» que tenía antes de borrarlo.
> 14. El menú de la barra superior tendrá un icono de «Filtro». Por defecto, la lista muestra TODOS los productos. Al pulsar el ítem de menú de filtro, la lista debe alternar para mostrar SOLO LOS DESCATALOGADOS, actualizando el indicador de número de productos. Al pulsarlo de nuevo, vuelve a mostrar TODOS. Este filtrado NO es necesario llevarlo a cabo reconsultando a la base de datos, sino simplemente filtrando la lista obtenida de la base de datos a la hora de ser mostrada.
> 15. Realiza la aplicación multiidioma (español / inglés).
> 16. Toda la lógica de UI debe residir en un viewModel y no en la actividad.
> 17. Los productos deberán almacenarse en una base de datos local SQLite gestionada por Room.
> 18. Organiza la arquitectura de la aplicación en las capas que estimes oportunas.
>
> Boceto de la pantalla (del enunciado):
>
> ![[examen-2025-26-android-stockkeeper-enunciado-2.jpg|300]]

> [!example] Interfaz de la solución
> En español: vacía · con productos · filtro · diálogo · Snackbar.
>
> ![[android-examen-stockkeeper-vacia.png|150]] ![[android-examen-stockkeeper-lista.png|150]] ![[android-examen-stockkeeper-filtro.png|150]] ![[android-examen-stockkeeper-dialogo.png|150]] ![[android-examen-stockkeeper-snackbar.png|150]]

> [!note] Lo que se deduce del boceto y lo que el enunciado deja abierto
> - Barra superior: icono de caja a la izquierda, título y **un solo icono** de filtro a la derecha.
> - El cuadro de texto lleva un lápiz delante. Debajo, en una fila: la tarjeta **PRIORIDAD / Media** con un cuadrado de color y el botón **Guardar** con un icono de disquete.
> - Cabecera de la lista: «INVENTARIO RECIENTE» y el contador «4 items». La lista va de lo más nuevo a lo más viejo.
> - Cada fila: cuadrado de color · nombre · «Alta Prioridad · fecha» · icono a la derecha. La fila **descatalogada sale atenuada** y con otro icono.
>
> **Decisiones tomadas** (el enunciado no las fija):
> - La prioridad empieza en **Media**, como en el boceto, y no se reinicia al guardar (igual que la categoría de Tasks).
> - El botón Guardar está **deshabilitado** mientras el nombre esté vacío. Así se cumple el req. 5 de forma visible, y el ViewModel lo comprueba también por si llega desde la tecla Done.
> - La *emptyview* se ve solo si **el almacén** está vacío (req. 2). Si el filtro está puesto y no hay descatalogados, la lista sale vacía pero sin el mensaje, porque el almacén sí tiene productos.
> - En stock, el texto es «Alta prioridad · Registrado: fecha» (junta el req. 9 con el boceto). Descatalogado: «Descatalogado: fecha».
> - El icono de la fila es 🗑 en stock y 🗑✖ (*delete forever*) si está descatalogado, para que se vea que el siguiente toque borra de verdad.
> - El boceto pinta la fila descatalogada apagada. Atenuar una vista entera no está en los apuntes, así que el producto descatalogado se distingue con lo que sí está: **cuadrado gris**, texto «Descatalogado» e icono distinto.

---

## Requisitos y dónde se cumple cada uno

Antes de entregar, repasa esta tabla: es la forma de no dejarte ninguno.

| Req. | Qué pide | Dónde se cumple |
| --- | --- | --- |
| 1 | Lista + contador de productos **mostrados** | `lstProducts` y `lblCount` con `getQuantityString(…, state.products.size, …)` en `render()` |
| 2 | *Emptyview* con imagen y mensaje | `llEmpty` en el *layout*; `visibility` según `state.allProducts.isEmpty()` |
| 3 | Panel de alta siempre visible | `llAddZone`: `tilName` + `cardPriority` + `btnSave` |
| 4 | Prioridad cíclica con color y texto | `ProductPriority.next()`, `colorResId`/`labelResId` y `onPriorityClicked()` |
| 5 | No guardar sin nombre | `btnSave.isEnabled` y el `if (name.trim().isEmpty()) return` de `onSaveProduct()` |
| 6 | Tecla Done guarda | `imeOptions="actionDone"` + `setOnEditorActionListener` con `IME_ACTION_DONE` |
| 7 | Guardar nombre, prioridad, estado y fecha | Entidad `Product` (`isDiscontinued = false` por defecto = «En stock») |
| 8 | Fila: prioridad, nombre, estado/fecha, borrar | `main_item.xml` + `bind()` |
| 9 | En stock: «Registrado» y borrar → descatalogar | `onDeleteClicked()`, rama `else` → `updateProduct()` |
| 10 | Descatalogado: fecha del cambio y borrar → eliminar | `copy(isDiscontinued = true, date = now())` y rama `if (product.isDiscontinued)` |
| 11 | Diálogo de confirmación | Evento `ConfirmDelete` → `showDeleteConfirmation()` → `onDeleteConfirmed()` |
| 12 | Snackbar «Producto eliminado» + DESHACER | Evento `ShowMessage` con `action` |
| 13 | DESHACER restaura como descatalogado | `undoDeleteProduct()` reinserta el mismo objeto (`REPLACE`, mismo `id`) |
| 14 | Filtro sin reconsultar la BD | `isFilterActive` + la propiedad calculada `MainState.products` |
| 15 | Español / inglés | `values/strings.xml` (inglés) + `values-es/strings.xml` (español) |
| 16 | Lógica de UI en el ViewModel | La actividad solo llama a `viewModel.onX()` y pinta en `render()` |
| 17 | SQLite con Room | `Product`, `ProductDao`, `AppDatabase`, `App` |
| 18 | Arquitectura en capas | Paquetes `data` (entidad, Dao, BD, repositorio) y `ui` (estado, ViewModel, adaptador, actividad) |

---

## Qué cambia respecto a Tasks

| Tasks | StockKeeper | Qué hay que cambiar |
| --- | --- | --- |
| `Task` con `description`, `category`, `createdAt`, `completedAt` | `Product` con `name`, `priority`, `isDiscontinued`, `date` | La entidad. El estado es un `Boolean` y la fecha se guarda ya formateada |
| 4 categorías con icono | 3 prioridades con **color y texto** | `ProductPriorityUi.kt` devuelve un `@ColorRes` y un `@StringRes` |
| Dos botones por fila (✓ y 🗑) | **Un** icono cuyo efecto depende del estado | El ViewModel decide: `onDeleteClicked()` |
| El diálogo lo abre la actividad directamente | El ViewModel manda un evento `ConfirmDelete` | Un evento más en `MainUiEvent` |
| Deshacer: vuelve **pendiente** y creada «ahora» | Deshacer: vuelve **tal cual** (descatalogado y con su fecha) | `addProduct(product)` sin `copy` |
| Menú: ocultar la zona de agregar | Menú: **filtro** | `isFilterActive` + propiedad calculada `products` |
| — | Contador «N items» | Recurso de **plural** |
| Solo inglés | **Inglés y español** | Carpeta `values-es/` |
| Tecla *Send* | Tecla **Done** | `actionDone` / `IME_ACTION_DONE` |

Todo lo demás (Gradle, `AppDatabase`, `App`, repositorio, factoría, `Channel`, `repeatOnLifecycle`, `ListAdapter`, el `if` antes de `setText`…) es **igual**: solo cambian los nombres.

---

## Fallos de la solución del compañero

La solución de [[Examen 2025-26 - Android StockKeeper RA1-RA2 (1T)]] funciona en lo básico, pero se deja requisitos. Te sirve para ver **qué mira el profe**:

> [!warning] Lo que incumple
> - **Req. 14 (filtro):** usa `switchMap` con **dos consultas** (`getAll()` y `getDiscontinued()`), justo lo que el enunciado dice que no hace falta. Aquí el filtro es un `filter` sobre la lista que ya llegó.
> - **Req. 15 (multiidioma):** no hay `values-es/` ni `values-en/`, y hay textos escritos a mano en el código (`"Producto eliminado"`, `"Descatalogado - $date"`, `"${products.size} items"`). Cualquier texto que se vea **tiene que ser un recurso**.
> - **Req. 6 (tecla Done):** pone `imeOptions="actionDone"` pero no escucha la tecla (`setOnEditorActionListener`), así que Done solo cierra el teclado.
> - **Req. 16 y 18 (ViewModel y capas):** el ViewModel es un `AndroidViewModel` que crea la base de datos él mismo (sin repositorio ni clase `App`), y el diálogo se pide con un *callback* que va del ViewModel a la actividad en vez de con un evento.
> - **Req. 5:** se puede pulsar Guardar con el nombre vacío (no hace nada, pero no se ve que esté prohibido).

> [!tip] Lo que sí está bien y puedes copiar la idea
> - Los `enum` para la prioridad y el estado, con un `next()` cíclico.
> - Reinsertar el mismo objeto con `OnConflictStrategy.REPLACE` para deshacer.
> - La fecha que se actualiza con `copy(…)` al descatalogar (él usa `System.currentTimeMillis()`; aquí, `LocalDateTime.now()`, que es lo que está en los apuntes).
> - Su `TypeConverter` **no está en los apuntes**. Aquí se evita guardando el nombre de la prioridad (`priority.name`) y recuperándola con `ProductPriority.valueOf()`, que sí está en [[07 - POO II#Enumeraciones|Kotlin 7 → Enumeraciones]].

---

## Comprobación - solo lo que se ha dado

> [!info] Cómo se comprobó
> Se buscó **cada clase, método, atributo y anotación** de la solución en los apuntes de Android (temas 1–23), en los de Kotlin y, para las fechas, en los de Programación básica. Lo que no aparecía se cambió por algo que sí aparece, y después se volvió a compilar y a probar la app entera en el emulador.

La primera versión (calcada de Tasks) usaba **13 cosas que no están en los apuntes**. Así quedan:

| No está en los apuntes | Se cambió por | Dónde se explica lo nuevo |
| --- | --- | --- |
| `.setDriver(BundledSQLiteDriver())` | `Room.databaseBuilder(…).build()` sin más | [[23 - Room#7.1 Anotación @Database\|Room → 7.1]] |
| `exportSchema = false` | `@Database(entities = [...], version = 1)` | [[23 - Room#7.1 Anotación @Database\|Room → 7.1]] |
| Guardar un `enum` en Room | La prioridad como texto (`priority.name`) y `valueOf()` al leerla | [[07 - POO II#Enumeraciones\|Kotlin 7 → Enumeraciones]] |
| Un `enum` para el estado | `isDiscontinued: Boolean` | [[23 - Room#5. Entidades\|Room → 5. Entidades]] |
| `SimpleDateFormat`, `Date`, `currentTimeMillis()` | `LocalDateTime.now()` + `DateTimeFormatter`, fecha guardada ya formateada | [[Programación basica/Tema 10/Fechas#12. Clase DateTimeFormatter\|Fechas → 12. Clase DateTimeFormatter]] |
| `entries` | `values()` | [[07 - POO II#Enumeraciones\|Kotlin 7 → Enumeraciones]] |
| `isBlank()` / `isNotBlank()` | `trim().isEmpty()` / `trim().isNotEmpty()` | [[05 - Operaciones con tipos nullables#1. Smart cast hacia tipos no nullables\|Kotlin 5 → 1]] |
| `isVisible` (de *core-ktx*) | `visibility = View.VISIBLE` / `View.GONE` | [[02 - Creación de un proyecto#8. Propiedades, métodos y atributos XML principales de View\|Android 2 → 8]] |
| `alpha` para atenuar la fila | Cuadrado de prioridad en gris | [[03 - Recursos#9. Recursos de color\|Recursos → 9. Color]] |
| `MaterialButton` icónico + `setIconResource()` | `ImageView` + `setImageResource()` | [[04 - Vistas básicas I#4. ImageView\|Vistas básicas I → 4. ImageView]] |
| `IME_NULL` y `KeyEvent` | Solo `EditorInfo.IME_ACTION_DONE` | [[08 - Gestión de la entrada de texto#3. ImeOptions\|Entrada de texto → 3. ImeOptions]] |
| Subtítulo de la barra y `MaterialDivider` | Quitados (eran añadidos míos, no los pide el enunciado) | — |
| `@ColorRes`/`@StringRes`, `translatable`, `importantForAccessibility`, estilo `CardView.Outlined`, `?attr/textAppearance…` | Quitados, o `@style/TextAppearance.Material3.…` como en los apuntes | [[04 - Vistas básicas I#1. TextView\|Vistas básicas I → 1. TextView]] |

> [!warning] Lo único que avisa al compilar
> Sin `exportSchema = false`, KSP muestra el aviso *«Schema export directory was not provided…»*. Es **solo un aviso** (la app compila y funciona), y es lo mismo que pasa con el `@Database` de los apuntes. No hace falta tocar nada.

---

## Dónde se explica cada término

Cada término de la solución, con el sitio de tus apuntes donde se explica. Si en el examen te bloqueas con algo, aquí sabes qué repasar.

### Proyecto y recursos

| Término | Se usa en | Dónde se explica |
| --- | --- | --- |
| Gradle con Room 3, KSP y `sqlite-bundled` | `app/build.gradle.kts` | [[23 - Room#2. Dependencias y coordinación de versiones\|Room → 2. Dependencias]] · [[23 - Room#3. Configuración\|3. Configuración]] |
| ViewBinding y `by lazy` | `MainActivity` | [[02 - Creación de un proyecto#14. ViewBinding\|Android 2 → 14. ViewBinding]] · [[08 - POO III#11. Inicialización perezosa con lazy\|Kotlin 8 → 11. lazy]] |
| Iconos vectoriales (*Vector Asset*) | `res/drawable/ic_*.xml` | [[03 - Recursos#3. Recursos drawable de iconos vectoriales\|Recursos → 3]] |
| Recursos de cadena | `strings.xml` | [[03 - Recursos#5. Recursos de cadena\|Recursos → 5]] |
| Cadenas con parámetros (`%1$s`) y `getString(id, args)` | `main_item_registered`, `main_delete_question` | [[03 - Recursos#6. Recursos de cadena con parámetros\|Recursos → 6]] |
| Plurales y `getQuantityString()` | Contador «N items» | [[03 - Recursos#7. Recursos de plural\|Recursos → 7]] |
| Colores y `ContextCompat.getColor()` | Cuadrado de prioridad | [[03 - Recursos#9. Recursos de color\|Recursos → 9]] · [[03 - Recursos#1. La clase Resources\|1. La clase Resources]] |
| Dimensiones | `dimens.xml` | [[03 - Recursos#10. Recursos de dimensión\|Recursos → 10]] |
| Tema `Theme.Material3.DayNight.NoActionBar` | `themes.xml` | [[03 - Recursos#12. Recursos de tema\|Recursos → 12]] · [[12 - App bar#2. MaterialToolbar\|App bar → 2]] |
| `values-es/` (recursos por idioma) | Multiidioma (req. 15) | [[17 - Cambio de configuración#3. Recursos específicos para configuraciones\|Cambio de configuración → 3]] |
| `android:name=".App"` en el manifiesto | `AndroidManifest.xml` | [[23 - Room#7.1 Anotación @Database\|Room → 7.1]] |

### Vistas y *layouts*

| Término | Se usa en | Dónde se explica |
| --- | --- | --- |
| `LinearLayout` y `layout_weight` | Toda la pantalla y la fila | [[09 - ViewGroups básicos#3. LinearLayout\|ViewGroups → 3. LinearLayout]] |
| `FrameLayout` (vistas superpuestas) | Lista + *emptyview* | [[09 - ViewGroups básicos#1. FrameLayout\|ViewGroups → 1. FrameLayout]] |
| `visibility` (`VISIBLE`/`GONE`), `setBackgroundColor()`, `isEnabled`, `padding` | *Emptyview*, cuadrado, botón Guardar | [[02 - Creación de un proyecto#8. Propiedades, métodos y atributos XML principales de View\|Android 2 → 8]] |
| `TextView` y `textAppearance` | Textos | [[04 - Vistas básicas I#1. TextView\|Vistas básicas I → 1. TextView]] |
| `MaterialButton` con `app:icon` | Botón Guardar | [[04 - Vistas básicas I#2. Button\|Vistas básicas I → 2. Button]] |
| `insetTop` / `insetBottom` | Altura del botón Guardar | [[05 - Vistas básicas II#5. MaterialButtonToggleGroup\|Vistas básicas II → 5]] |
| `setOnClickListener()` | Tarjeta, botón e icono | [[04 - Vistas básicas I#3. Listeners\|Vistas básicas I → 3. Listeners]] |
| `ImageView`, `setImageResource()`, `contentDescription` | Icono de borrar, *emptyview* | [[04 - Vistas básicas I#4. ImageView\|Vistas básicas I → 4. ImageView]] |
| `EditText`, `inputType` | Cuadro del nombre | [[04 - Vistas básicas I#6. EditText\|Vistas básicas I → 6. EditText]] |
| `TextInputLayout` (`OutlinedBox`, `startIconDrawable`) | Cuadro con el lápiz | [[04 - Vistas básicas I#7. TextInputLayout\|Vistas básicas I → 7]] · [[21 - Listas desplegables#1. ExposedDropdownMenu\|estilo *outlined*]] |
| `MaterialCardView` pulsable (`clickable`, `focusable`) | Tarjeta de prioridad | [[11 - Cards y FABs#1. MaterialCardView\|Cards y FABs → 1]] |
| `MaterialToolbar` (`app:menu`, `navigationIcon`, `fitsSystemWindows`) | Barra superior | [[12 - App bar#2. MaterialToolbar\|App bar → 2]] |
| Recurso de menú y `showAsAction="always"` | Icono de filtro | [[13 - Menús#1. Recursos de menú\|Menús → 1]] · [[13 - Menús#2. Atributos para ítems de menú de una app bar\|2]] |
| `setOnMenuItemClickListener` | Pulsar el filtro | [[12 - App bar#2. MaterialToolbar\|App bar → 2]] |

### Entrada de texto y mensajes

| Término | Se usa en | Dónde se explica |
| --- | --- | --- |
| `imeOptions="actionDone"`, `setOnEditorActionListener`, `IME_ACTION_DONE` | Tecla Done (req. 6) | [[08 - Gestión de la entrada de texto#3. ImeOptions\|Entrada de texto → 3]] |
| `doAfterTextChanged` | Guardar el nombre en el estado | [[08 - Gestión de la entrada de texto#4. Gestión de la escritura\|Entrada de texto → 4]] |
| `MaterialAlertDialogBuilder` | Confirmar el borrado (req. 11) | [[07 - Mensajes emergentes#3. Diálogos\|Mensajes → 3. Diálogos]] |
| `Snackbar` con `setAction()` | DESHACER (req. 12) | [[07 - Mensajes emergentes#2. Snackbar\|Mensajes → 2. Snackbar]] |

### Lista

| Término | Se usa en | Dónde se explica |
| --- | --- | --- |
| `RecyclerView`, `LinearLayoutManager`, `DividerItemDecoration` | `setupList()` | [[20 - Listas#1. La vista RecyclerView\|Listas → 1]] |
| *Layout* de la fila | `main_item.xml` | [[20 - Listas#2. Definición de un layout para los elementos de la lista\|Listas → 2]] |
| `ViewHolder` | `MainAdapter.ViewHolder` | [[20 - Listas#3. ViewHolder\|Listas → 3]] |
| Clic en un elemento con `bindingAdapterPosition` | `init` del `ViewHolder` | [[20 - Listas#8. OnItemClick listener\|Listas → 8]] |
| `ListAdapter`, `DiffUtil.ItemCallback`, `submitList()` | `MainAdapter`, `ProductDiffCallback` | [[20 - Listas#10. ListAdapter\|Listas → 10]] |

### Arquitectura (ViewModel y corrutinas)

| Término | Se usa en | Dónde se explica |
| --- | --- | --- |
| `ViewModel` y `by viewModels` | `MainViewModel` | [[18 - ViewModel#1. La clase ViewModel\|ViewModel → 1]] |
| Factoría con `APPLICATION_KEY` y `Application` en el ViewModel | `MainViewModel.Factory` | [[18 - ViewModel#2. Factoría de viewmodels\|ViewModel → 2]] |
| `MutableStateFlow`, `StateFlow`, `update { it.copy() }` | Estado | [[18 - ViewModel#4. Uso de StateFlow para contener el estado de la actividad en el ViewModel\|ViewModel → 4]] |
| `lifecycleScope` + `repeatOnLifecycle` | `observeViewModel()` | [[18 - ViewModel#5. Recolección del estado desde la actividad\|ViewModel → 5]] · [[22 - Corutinas#21. Recolección de flujos desde actividad (o fragmento)\|Corrutinas → 21]] |
| `Channel`, `receiveAsFlow()`, `sealed interface MainUiEvent` | Diálogo y Snackbar | [[18 - ViewModel#6. Envío de mensajes desde el ViewModel a la UI\|ViewModel → 6]] |
| `viewModelScope.launch` | Llamadas al repositorio | [[22 - Corutinas#5. Coroutine scope\|Corrutinas → 5]] |
| `Flow` y `collect` | Lista de Room | [[22 - Corutinas#11. Flujos asíncronos con Flow\|Corrutinas → 11]] |

### Room

| Término | Se usa en | Dónde se explica |
| --- | --- | --- |
| `@Entity(tableName = …)` | `Product` | [[23 - Room#5.1 Nombre de la tabla\|Room → 5.1]] |
| `@ColumnInfo(name = …)` | `Product` | [[23 - Room#5.2 Nombre de un campo\|Room → 5.2]] |
| `@PrimaryKey(autoGenerate = true)` | `id` | [[23 - Room#5.3 Clave primaria\|Room → 5.3]] |
| `@Dao` e `@Insert(onConflict = REPLACE)` | Guardar y deshacer | [[23 - Room#6. DAOs\|Room → 6]] · [[23 - Room#6.1 Inserción de entidades\|6.1]] |
| `@Update` | Descatalogar | [[23 - Room#6.2 Actualización de entidades\|Room → 6.2]] |
| `@Delete` | Borrar | [[23 - Room#6.3 Eliminación de entidades\|Room → 6.3]] |
| `@Query` | Consultar todos | [[23 - Room#6.4 Consulta de entidades y vistas\|Room → 6.4]] |
| `suspend` y `Flow` en el Dao | `ProductDao` | [[23 - Room#6.6 Uso de corrutinas\|Room → 6.6]] |
| `@Database`, `Room.databaseBuilder()`, clase `App` | `AppDatabase`, `App` | [[23 - Room#7.1 Anotación @Database\|Room → 7.1]] |

### Kotlin y Java

| Término | Se usa en | Dónde se explica |
| --- | --- | --- |
| `enum class`, `ordinal`, `values()`, `valueOf()`, `name` | `ProductPriority` | [[07 - POO II#Enumeraciones\|Kotlin 7 → Enumeraciones]] |
| `data class` y `copy()` | `Product`, `MainState` | [[07 - POO II#Data class\|Kotlin 7 → Data class]] |
| `sealed interface` | `MainUiEvent` | [[07 - POO II#Sealed interfaces\|Kotlin 7 → Sealed interfaces]] |
| Propiedad calculada (`get() =`) | `MainState.products` | [[06 - POO I#7. Propiedades calculadas\|Kotlin 6 → 7]] |
| `inner class` | `ViewHolder` | [[06 - POO I#14. Clases internas\|Kotlin 6 → 14]] |
| `companion object` | `Factory` | [[06 - POO I#17. Objetos compañeros\|Kotlin 6 → 17]] |
| Propiedades de extensión | `colorResId`, `labelResId` | [[08 - POO III#6. Extension properties\|Kotlin 8 → 6]] |
| `when` con sujeto | `colorResId`, `onMenuItemClick()` | [[04 - Estructuras básicas#3. `when` con sujeto\|Kotlin 4 → 3]] |
| `filter { }` | Filtro (req. 14) | [[11 - Colecciones#7. Procesamiento funcional de listas\|Kotlin 11 → 7]] |
| Lambdas como parámetro | `onDeleteClick` del adaptador | [[10 - Programación funcional#5. Expresiones lambda\|Kotlin 10 → 5]] |
| `with`, `apply` | `bind()`, `setupList()`, Snackbar | [[10 - Programación funcional#13. Scoping functions (with, run, apply, let, also)\|Kotlin 10 → 13]] |
| `trim()`, `isEmpty()` / `isNotEmpty()` | Nombre vacío (req. 5) | [[15 - Intents#2. Intents implícitos\|Android 15 → 2]] · [[05 - Operaciones con tipos nullables#1. Smart cast hacia tipos no nullables\|Kotlin 5 → 1]] |
| `LocalDateTime.now()` | `now()` del ViewModel | [[Programación basica/Tema 10/Fechas#11. Clase LocalDateTime\|Fechas → 11. Clase LocalDateTime]] |
| `DateTimeFormatter.ofPattern()` y `format()` | Fecha «dd/MM/yyyy HH:mm:ss» | [[Programación basica/Tema 10/Fechas#12. Clase DateTimeFormatter\|Fechas → 12. Clase DateTimeFormatter]] |

---

## Clases y métodos introducidos

Casi todo viene de [[Práctica 3 - Tasks#Clases y métodos introducidos|Tasks]]. Lo nuevo es:

- **Recurso de plural** `<plurals>` + `resources.getQuantityString(id, cantidad, cantidad)`: «1 item» / «4 items». Ver [[03 - Recursos#7. Recursos de plural|Recursos → 7]].
- **Carpeta `values-es/`**: Android elige `values-es/strings.xml` si el móvil está en español y `values/strings.xml` en cualquier otro caso. Ver [[17 - Cambio de configuración#3. Recursos específicos para configuraciones|Cambio de configuración → 3]].
- **Propiedad calculada** dentro de una `data class` (`val products get() = …`): se recalcula cada vez que se lee, sin guardarla. Ver [[06 - POO I#7. Propiedades calculadas|Kotlin 6 → 7]].
- **`MaterialCardView`** pulsable (`clickable`/`focusable`) como «botón» con varias vistas dentro. Ver [[11 - Cards y FABs#1. MaterialCardView|Cards y FABs → 1]].
- `ImageView.setImageResource()` para cambiar el icono de la fila desde código. Ver [[04 - Vistas básicas I#4. ImageView|Vistas básicas I → 4]].
- `ContextCompat.getColor(context, R.color.x)` + `setBackgroundColor()` para pintar una `View` de un color de recursos. Ver [[03 - Recursos#1. La clase Resources|Recursos → 1]] y [[02 - Creación de un proyecto#8. Propiedades, métodos y atributos XML principales de View|Android 2 → 8]].
- `visibility = View.VISIBLE / View.GONE` para mostrar u ocultar la *emptyview*. Ver [[02 - Creación de un proyecto#8. Propiedades, métodos y atributos XML principales de View|Android 2 → 8]].
- `enum` guardado en Room como su `name` y recuperado con `valueOf()`. Ver [[07 - POO II#Enumeraciones|Kotlin 7 → Enumeraciones]].
- `LocalDateTime.now().format(DateTimeFormatter.ofPattern(…))` para la fecha. Ver [[Programación basica/Tema 10/Fechas#12. Clase DateTimeFormatter|Fechas → 12. Clase DateTimeFormatter]].

> **Todos los demás términos**, con su enlace, en [[#Dónde se explica cada término]].

#### Ejemplo simple de funcionamiento

```kotlin
// El filtro del req. 14 en tres líneas: la lista completa viene de Room
// y la que se muestra se calcula al leerla, sin otra consulta
data class MainState(val allProducts: List<Product> = emptyList(), val isFilterActive: Boolean = false) {
    val products get() = if (isFilterActive) allProducts.filter { it.isDiscontinued } else allProducts
}
```

```mermaid
flowchart LR
    A[MainActivity<br>clics y render] -->|onSaveProduct, onDeleteClicked…| VM[MainViewModel<br>MainState + eventos]
    VM -->|state / events| A
    VM -->|suspend · Flow| R[Repository<br>DefaultRepository]
    R --> D[ProductDao]
    D --> DB[(AppDatabase<br>stockkeeper.db)]
    DB -.->|la tabla cambia: Flow emite otra vez| VM
```

---

## Tutorial paso a paso desde cero

> [!tip] Cómo seguir este tutorial
> Se construye **por capas** y cada paso acaba con un **✅ Comprueba**. Los tiempos son orientativos: el total ronda las **2 horas y 20 minutos** la primera vez; el objetivo es bajar de 1 h 30 min. Los callouts **🆕** marcan lo que no estaba en Tasks; lo demás solo se enlaza a la [[Guía - Tutorial Tasks paso a paso|guía de Tasks]], que lo explica archivo a archivo.

### Paso 0 · Plan en papel (5 min)

Antes de tocar el ordenador, saca tres cosas del enunciado:

**1. La tabla de la base de datos** (req. 7): `id`, `name`, `priority` (texto), `discontinued` (`Boolean`) y `date` (texto ya formateado).

**2. El estado de la pantalla** (`MainState`): todos los productos, el nombre que se escribe, la prioridad elegida y si el filtro está puesto.

**3. Qué pasa en cada acción:**

| Acción del usuario | Función del ViewModel | Qué hace |
| --- | --- | --- |
| Escribir | `onNameChanged()` | Guarda el texto en el estado |
| Pulsar la tarjeta de prioridad | `onPriorityClicked()` | `priority.next()` |
| Guardar o tecla Done | `onSaveProduct()` | Inserta y vacía el cuadro |
| 🗑 en un producto en stock | `onDeleteClicked()` | Lo actualiza a descatalogado con la fecha de ahora |
| 🗑 en uno descatalogado | `onDeleteClicked()` | Manda el evento `ConfirmDelete` |
| Aceptar el diálogo | `onDeleteConfirmed()` | Borra y manda el evento del Snackbar |
| DESHACER | `undoDeleteProduct()` | Reinserta el producto tal cual |
| Icono de filtro | `onToggleFilter()` | Invierte `isFilterActive` |

> [!success] ✅ Comprueba
> Cada uno de los 18 requisitos cae en alguna fila de esta tabla, en la entidad o en el estado. Si alguno no cae en ninguno, te falta algo en el plan.

### Paso 1 · Proyecto y Gradle (10 min)

1. *New Project → Empty Views Activity*. Nombre `StockKeeper`, paquete `es.iessaladillo.pedrojoya.stockkeeper`, Kotlin, `minSdk` 27.
2. Prepara el proyecto como siempre ([[02 - Creación de un proyecto#14. ViewBinding|ViewBinding]]): ViewBinding activado, `activity_main.xml` renombrado a `main_activity.xml`, `MainActivity` dentro de un paquete `ui` y el tema propio. Está explicado en [[Guía - Tutorial Tasks paso a paso#2. Crear el proyecto y configurar Gradle|la guía de Tasks, paso 2]].
3. El `build.gradle.kts` de raíz **te lo da el profe** (en el proyecto está igual que en Tasks). Lo que te toca a ti es el del módulo `app`. El `libs.versions.toml` es el mismo de Tasks: si no te lo dan, cópialo de un proyecto que tengas en el ordenador (las versiones no hay quien se las sepa).

**`app/build.gradle.kts`**

```kotlin
plugins {
    alias(libs.plugins.android.application)
    // KSP: genera el código de Room a partir de las anotaciones
    alias(libs.plugins.ksp)
}

android {
    namespace = "es.iessaladillo.pedrojoya.stockkeeper"
    compileSdk = 37

    defaultConfig {
        applicationId = "es.iessaladillo.pedrojoya.stockkeeper"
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

4. Pulsa **Sync Now** ahora, al principio: es lo que más tarda. Las dependencias de Room son las de [[23 - Room#2. Dependencias y coordinación de versiones|Room → 2]].

> [!success] ✅ Comprueba
> La sincronización termina sin errores y la app vacía se ejecuta. Si sale `AppDatabase_Impl does not exist` más adelante, revisa aquí el plugin `ksp` y el `ksp(libs.androidx.room.compiler)`.

### Paso 2 · Recursos y textos en dos idiomas (15 min)

**Iconos** ([[03 - Recursos#3. Recursos drawable de iconos vectoriales|Recursos → 3]]). *File → New → Vector Asset* y elige *Clip Art*: `inventory_2` (`ic_inventory`), `edit` (`ic_edit`), `save` (`ic_save`), `filter_alt` (`ic_filter`), `warehouse` (`ic_warehouse`), `delete` (`ic_delete`) y `delete_forever` (`ic_delete_forever`). El asistente funciona sin internet.

**Colores** (`values/colors.xml`, [[03 - Recursos#9. Recursos de color|Recursos → 9]]), uno por prioridad y el gris de los descatalogados:

```xml
<resources>
    <color name="ic_launcher_background">#6750A4</color>
    <!-- Req. 4: Verde/Baja, Amarillo/Media, Rojo/Alta -->
    <color name="priority_low">#43A047</color>
    <color name="priority_medium">#FBC02D</color>
    <color name="priority_high">#E53935</color>
    <!-- Cuadrado de los productos descatalogados -->
    <color name="priority_discontinued">#9E9E9E</color>
</resources>
```

**Medidas** (`values/dimens.xml`, [[03 - Recursos#10. Recursos de dimensión|Recursos → 10]]), con prefijo `main_` como en Tasks:

```xml
<resources>
    <dimen name="main_padding">16dp</dimen>
    <dimen name="main_row_marginTop">12dp</dimen>
    <dimen name="main_card_padding">12dp</dimen>
    <dimen name="main_priority_size">24dp</dimen>
    <dimen name="main_btnSave_marginStart">12dp</dimen>
    <dimen name="main_header_paddingBottom">8dp</dimen>
    <dimen name="main_empty_image_size">80dp</dimen>
    <dimen name="main_item_padding">16dp</dimen>
    <dimen name="main_item_lblName_marginStart">16dp</dimen>
    <dimen name="main_item_imgDelete_padding">12dp</dimen>
</resources>
```

**Menú** (`menu/main_menu.xml`, [[13 - Menús#1. Recursos de menú|Menús → 1]]):

```xml
<?xml version="1.0" encoding="utf-8"?>
<menu xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto">

    <!-- always: siempre como icono en la barra, nunca en el overflow -->
    <item
        android:id="@+id/mnuFilter"
        android:icon="@drawable/ic_filter"
        android:title="@string/main_mnuFilter"
        app:showAsAction="always" />
</menu>
```

**Textos.** Primero `values/strings.xml`, que es el idioma **por defecto** (inglés):

```xml
<resources>
    <!-- El nombre de la app no se traduce: solo está aquí -->
    <string name="app_name">StockKeeper</string>
    <string name="main_mnuFilter">Filter</string>
    <string name="main_tilName">Product name</string>
    <string name="main_priority_title">PRIORITY</string>
    <string name="main_priority_change">Change priority</string>
    <string name="main_priority_low">Low</string>
    <string name="main_priority_medium">Medium</string>
    <string name="main_priority_high">High</string>
    <string name="main_btnSave">Save</string>
    <string name="main_inventory">RECENT INVENTORY</string>
    <!-- %1$d = número de productos mostrados -->
    <plurals name="main_items">
        <item quantity="one">%1$d item</item>
        <item quantity="other">%1$d items</item>
    </plurals>
    <string name="main_empty_title">Your warehouse is empty</string>
    <string name="main_empty_subtitle">No products registered.</string>
    <!-- %1$s = prioridad, %2$s = fecha y hora -->
    <string name="main_item_registered">%1$s priority · Registered: %2$s</string>
    <!-- %1$s = fecha y hora del cambio -->
    <string name="main_item_discontinued">Discontinued: %1$s</string>
    <string name="main_item_discontinue">Discontinue product</string>
    <string name="main_item_delete">Delete product</string>
    <string name="main_delete_title">Delete product</string>
    <!-- %1$s = nombre del producto -->
    <string name="main_delete_question">Permanently delete %1$s?</string>
    <string name="main_cancel">Cancel</string>
    <string name="main_delete">Delete</string>
    <string name="main_product_deleted">Product deleted</string>
    <!-- En mayúsculas, como en el enunciado: Material 3 ya no las pone solo -->
    <string name="main_undo">UNDO</string>
</resources>
```

Y después `values-es/strings.xml`, con **las mismas claves** traducidas. Se crea con clic derecho en `res` → *New → Android Resource File*, *Locale* → `es`. También puedes crear a mano la carpeta `values-es`:

```xml
<resources>
    <string name="main_mnuFilter">Filtro</string>
    <string name="main_tilName">Nombre del producto</string>
    <string name="main_priority_title">PRIORIDAD</string>
    <string name="main_priority_change">Cambiar la prioridad</string>
    <string name="main_priority_low">Baja</string>
    <string name="main_priority_medium">Media</string>
    <string name="main_priority_high">Alta</string>
    <string name="main_btnSave">Guardar</string>
    <string name="main_inventory">INVENTARIO RECIENTE</string>
    <plurals name="main_items">
        <item quantity="one">%1$d item</item>
        <item quantity="other">%1$d items</item>
    </plurals>
    <string name="main_empty_title">Tu almacén está vacío</string>
    <string name="main_empty_subtitle">No hay productos registrados.</string>
    <string name="main_item_registered">%1$s prioridad · Registrado: %2$s</string>
    <string name="main_item_discontinued">Descatalogado: %1$s</string>
    <string name="main_item_discontinue">Descatalogar producto</string>
    <string name="main_item_delete">Eliminar producto</string>
    <string name="main_delete_title">Eliminar producto</string>
    <string name="main_delete_question">¿Eliminar definitivamente %1$s?</string>
    <string name="main_cancel">Cancelar</string>
    <string name="main_delete">Eliminar</string>
    <string name="main_product_deleted">Producto eliminado</string>
    <string name="main_undo">DESHACER</string>
</resources>
```

> [!abstract] 🆕 Multiidioma (req. 15)
> Android busca cada texto en la carpeta que coincide con el idioma del móvil (`values-es/` para español) y, si no la hay, usa `values/`. Por eso `values/` debe tener **todas** las claves: si falta una en `values-es/` sale en inglés, pero si falta en `values/` la app se cierra en un móvil en francés.
>
> - El nombre de la app solo está en `values/`: como no hay versión en español, se usa ese en los dos idiomas.
> - La regla de oro es que **ningún texto visible se escribe en el código**: ni en el *layout* (`android:text="@string/…"`) ni en Kotlin (`getString(R.string.…)`). El Snackbar se genera en el ViewModel, así que usa `application.getString(…)`.
> - Para probar el español sin cambiar el idioma del móvil entero: *Ajustes → Sistema → Idiomas → Idiomas de las aplicaciones → StockKeeper*.
>
> Ver [[17 - Cambio de configuración#3. Recursos específicos para configuraciones|Cambio de configuración → 3. Recursos específicos para configuraciones]] (los sufijos como `-es` se llaman *calificadores*) y [[03.1 - Ejercicios 3 Recursos]].

> [!abstract] 🆕 Recurso de plural (req. 1)
> `<plurals>` guarda una frase para `one` y otra para `other`, y `resources.getQuantityString(R.plurals.main_items, n, n)` elige la buena. Se pasa `n` **dos veces**: la primera para elegir la frase y la segunda para rellenar el `%1$d`. `getQuantityString()` no está en `Activity`: se llama sobre `resources`. Ver [[03 - Recursos#7. Recursos de plural]].

> [!success] ✅ Comprueba
> *Build → Make Project* compila. En el editor de `strings.xml`, *Open editor* muestra las dos columnas (por defecto y `es`) sin huecos en rojo.

### Paso 3 · Los layouts (20 min)

**`layout/main_activity.xml`**: barra, panel de alta, cabecera con el contador y la lista con su *emptyview* encima.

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

    <!-- navigationIcon: la caja del boceto; el menú trae el ítem de filtro -->
    <com.google.android.material.appbar.MaterialToolbar
        android:id="@+id/toolbar"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:minHeight="?attr/actionBarSize"
        app:menu="@menu/main_menu"
        app:navigationIcon="@drawable/ic_inventory"
        app:title="@string/app_name" />

    <!-- Req. 3: panel de alta, siempre visible -->
    <LinearLayout
        android:id="@+id/llAddZone"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:orientation="vertical"
        android:padding="@dimen/main_padding">

        <com.google.android.material.textfield.TextInputLayout
            android:id="@+id/tilName"
            style="@style/Widget.Material3.TextInputLayout.OutlinedBox"
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:hint="@string/main_tilName"
            app:startIconDrawable="@drawable/ic_edit">

            <!-- Req. 6: actionDone, el botón personalizable del teclado es "hecho" -->
            <com.google.android.material.textfield.TextInputEditText
                android:id="@+id/txtName"
                android:layout_width="match_parent"
                android:layout_height="wrap_content"
                android:imeOptions="actionDone"
                android:inputType="textCapSentences" />
        </com.google.android.material.textfield.TextInputLayout>

        <LinearLayout
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:layout_marginTop="@dimen/main_row_marginTop"
            android:orientation="horizontal">

            <!-- Req. 4: tarjeta pulsable con el texto y el color de la prioridad.
                 Ella marca la altura de la fila y el botón Guardar se estira hasta igualarla -->
            <com.google.android.material.card.MaterialCardView
                android:id="@+id/cardPriority"
                android:layout_width="0dp"
                android:layout_height="wrap_content"
                android:layout_weight="1"
                android:clickable="true"
                android:contentDescription="@string/main_priority_change"
                android:focusable="true">

                <LinearLayout
                    android:layout_width="match_parent"
                    android:layout_height="wrap_content"
                    android:gravity="center_vertical"
                    android:orientation="horizontal"
                    android:padding="@dimen/main_card_padding">

                    <LinearLayout
                        android:layout_width="0dp"
                        android:layout_height="wrap_content"
                        android:layout_weight="1"
                        android:orientation="vertical">

                        <TextView
                            android:layout_width="wrap_content"
                            android:layout_height="wrap_content"
                            android:text="@string/main_priority_title"
                            android:textAppearance="@style/TextAppearance.Material3.LabelSmall" />

                        <TextView
                            android:id="@+id/lblPriority"
                            android:layout_width="wrap_content"
                            android:layout_height="wrap_content"
                            android:textAppearance="@style/TextAppearance.Material3.TitleMedium" />
                    </LinearLayout>

                    <View
                        android:id="@+id/viewPriorityColor"
                        android:layout_width="@dimen/main_priority_size"
                        android:layout_height="@dimen/main_priority_size" />
                </LinearLayout>
            </com.google.android.material.card.MaterialCardView>

            <com.google.android.material.button.MaterialButton
                android:id="@+id/btnSave"
                android:layout_width="0dp"
                android:layout_height="match_parent"
                android:insetTop="0dp"
                android:insetBottom="0dp"
                android:layout_marginStart="@dimen/main_btnSave_marginStart"
                android:layout_weight="1"
                android:text="@string/main_btnSave"
                app:icon="@drawable/ic_save" />
        </LinearLayout>
    </LinearLayout>

    <!-- Cabecera de la lista con el indicador del número de productos (req. 1) -->
    <LinearLayout
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:gravity="center_vertical"
        android:orientation="horizontal"
        android:paddingHorizontal="@dimen/main_padding"
        android:paddingBottom="@dimen/main_header_paddingBottom">

        <TextView
            android:layout_width="0dp"
            android:layout_height="wrap_content"
            android:layout_weight="1"
            android:text="@string/main_inventory"
            android:textAppearance="@style/TextAppearance.Material3.LabelLarge" />

        <TextView
            android:id="@+id/lblCount"
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:textAppearance="@style/TextAppearance.Material3.LabelMedium" />
    </LinearLayout>

    <!-- La lista y su emptyview ocupan el mismo sitio -->
    <FrameLayout
        android:layout_width="match_parent"
        android:layout_height="0dp"
        android:layout_weight="1">

        <androidx.recyclerview.widget.RecyclerView
            android:id="@+id/lstProducts"
            android:layout_width="match_parent"
            android:layout_height="match_parent" />

        <!-- Req. 2: emptyview con imagen y mensaje alusivos al almacén vacío -->
        <LinearLayout
            android:id="@+id/llEmpty"
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:layout_gravity="center"
            android:gravity="center_horizontal"
            android:orientation="vertical">

            <ImageView
                android:layout_width="@dimen/main_empty_image_size"
                android:layout_height="@dimen/main_empty_image_size"
                android:contentDescription="@string/main_empty_title"
                android:src="@drawable/ic_warehouse" />

            <TextView
                android:layout_width="wrap_content"
                android:layout_height="wrap_content"
                android:text="@string/main_empty_title"
                android:textAppearance="@style/TextAppearance.Material3.TitleMedium" />

            <TextView
                android:layout_width="wrap_content"
                android:layout_height="wrap_content"
                android:text="@string/main_empty_subtitle"
                android:textAppearance="@style/TextAppearance.Material3.BodyMedium" />
        </LinearLayout>
    </FrameLayout>

</LinearLayout>
```

> [!abstract] 🆕 La tarjeta de prioridad como botón (req. 3 y 4)
> El boceto pone un texto, un valor y un cuadrado de color dentro de un recuadro pulsable. Un `MaterialButton` no admite eso, así que se usa una `MaterialCardView` (es un `FrameLayout`, ver [[09 - ViewGroups básicos#1. FrameLayout|ViewGroups → 1]]) con `clickable="true"` y `focusable="true"` y un `LinearLayout` dentro. Desde código se le pone un `setOnClickListener` como a cualquier vista. Ver [[11 - Cards y FABs#1. MaterialCardView]].
>
> ⚠️ **Trampa que pasó al probarlo**: si la tarjeta tiene `layout_height="match_parent"` en una fila `wrap_content`, toma la altura del botón y su texto sale cortado. Al revés funciona: la tarjeta mide lo suyo (`wrap_content`) y el botón se estira (`match_parent`, con `insetTop`/`insetBottom` a `0dp` para que mida exactamente lo mismo; ver [[05 - Vistas básicas II#5. MaterialButtonToggleGroup|Vistas básicas II → 5]]).

**`layout/main_item.xml`**: la fila ([[20 - Listas#2. Definición de un layout para los elementos de la lista|Listas → 2]]). El icono de borrar es un `ImageView` pulsable ([[04 - Vistas básicas I#4. ImageView|Vistas básicas I → 4]]): cualquier vista admite `setOnClickListener`.

```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout xmlns:android="http://schemas.android.com/apk/res/android"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:gravity="center_vertical"
    android:orientation="horizontal"
    android:padding="@dimen/main_item_padding">

    <!-- Indicador visual de prioridad: un cuadrado con el color -->
    <View
        android:id="@+id/viewPriority"
        android:layout_width="@dimen/main_priority_size"
        android:layout_height="@dimen/main_priority_size" />

    <LinearLayout
        android:layout_width="0dp"
        android:layout_height="wrap_content"
        android:layout_marginStart="@dimen/main_item_lblName_marginStart"
        android:layout_weight="1"
        android:orientation="vertical">

        <TextView
            android:id="@+id/lblName"
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:textAppearance="@style/TextAppearance.Material3.TitleMedium" />

        <!-- "Alta prioridad · Registrado: …" o "Descatalogado: …" -->
        <TextView
            android:id="@+id/lblStatus"
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:textAppearance="@style/TextAppearance.Material3.BodySmall" />
    </LinearLayout>

    <!-- Un solo icono pulsable: descataloga si está en stock y borra si está descatalogado -->
    <ImageView
        android:id="@+id/imgDelete"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:contentDescription="@string/main_item_discontinue"
        android:padding="@dimen/main_item_imgDelete_padding"
        android:src="@drawable/ic_delete" />

</LinearLayout>
```

> [!success] ✅ Comprueba
> La pestaña *Design* de `main_activity.xml` se parece al boceto. Al ejecutar, sale la pantalla con «Your warehouse is empty» (aún no hace nada).

### Paso 4 · La capa de datos con Room (15 min)

Todo en el paquete `data`. Es la parte que más se olvida: practícala hasta que salga sin mirar.

**`ProductPriority.kt`**: igual que `TaskCategory` de Tasks, con tres valores y `values()` ([[07 - POO II#Enumeraciones|Kotlin 7 → Enumeraciones]]).

```kotlin
package es.iessaladillo.pedrojoya.stockkeeper.data

// Las tres prioridades del enunciado
enum class ProductPriority {
    LOW, MEDIUM, HIGH;

    // La prioridad siguiente; después de HIGH se vuelve a LOW (req. 4: cambia cíclicamente)
    fun next(): ProductPriority = values()[(ordinal + 1) % values().size]
}
```

> [!abstract] 🆕 Guardar prioridad, estado y fecha solo con lo dado
> Los apuntes de Room no explican cómo guardar un `enum` ni una fecha, así que se guardan con tipos básicos:
> - **Prioridad** → su nombre (`"HIGH"`), con `priority.name`; al leerla, `ProductPriority.valueOf(product.priority)` la vuelve a convertir en el `enum`. Ver [[07 - POO II#Enumeraciones|Kotlin 7 → Enumeraciones]].
> - **Estado** → `isDiscontinued: Boolean`. `false` = «En stock», que es el valor por defecto (req. 7).
> - **Fecha** → un `String` **ya formateado** («23/11/2026 17:06:51»), creado con `LocalDateTime.now().format(…)` en el ViewModel. Así la fila solo tiene que mostrarlo. Ver [[Programación basica/Tema 10/Fechas#11. Clase LocalDateTime|Fechas → 11]] y [[Programación basica/Tema 10/Fechas#12. Clase DateTimeFormatter|Fechas → 12]].
>
> La lista se ordena por `id` (no por fecha), así que guardar la fecha como texto no estorba.

**`Product.kt`**: la entidad (req. 7, [[23 - Room#5. Entidades|Room → 5]]).

```kotlin
package es.iessaladillo.pedrojoya.stockkeeper.data

import androidx.room3.ColumnInfo
import androidx.room3.Entity
import androidx.room3.PrimaryKey

// Entidad: Room crea la tabla "products" con un campo por propiedad (req. 7)
@Entity(tableName = "products")
data class Product(
    // Autogenerada: al insertar se pasa 0 y Room le da el siguiente id
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id")
    val id: Long = 0,
    @ColumnInfo(name = "name")
    val name: String,
    // Nombre de la prioridad ("LOW", "MEDIUM" o "HIGH"): se recupera con ProductPriority.valueOf()
    @ColumnInfo(name = "priority")
    val priority: String,
    // Estado: false = "En stock" (por defecto), true = "Descatalogado"
    @ColumnInfo(name = "discontinued")
    val isDiscontinued: Boolean = false,
    // Fecha y hora ya formateadas; al descatalogarlo pasa a ser la del cambio (req. 10)
    @ColumnInfo(name = "date")
    val date: String,
)
```

**`ProductDao.kt`** ([[23 - Room#6. DAOs|Room → 6]]): la regla de siempre ([[23 - Room#6.6 Uso de corrutinas|Room → 6.6]]): lo que devuelve `Flow` **sin** `suspend`; el resto, **con** `suspend`.

```kotlin
package es.iessaladillo.pedrojoya.stockkeeper.data

import androidx.room3.Dao
import androidx.room3.Delete
import androidx.room3.Insert
import androidx.room3.OnConflictStrategy
import androidx.room3.Query
import androidx.room3.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface ProductDao {

    // Flow (sin suspend): Room vuelve a emitir la lista cada vez que cambia la tabla.
    // DESC: los últimos registrados arriba ("Inventario reciente")
    @Query("SELECT * FROM products ORDER BY id DESC")
    fun queryAllProducts(): Flow<List<Product>>

    // REPLACE: al deshacer un borrado se vuelve a insertar el producto con su mismo id
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertProduct(product: Product): Long

    // Actualiza el registro con la misma clave primaria
    @Update
    suspend fun updateProduct(product: Product): Int

    @Delete
    suspend fun deleteProduct(product: Product): Int
}
```

**`AppDatabase.kt`**: tal cual el de [[23 - Room#7.1 Anotación @Database|Room → 7.1]].

```kotlin
package es.iessaladillo.pedrojoya.stockkeeper.data

import androidx.room3.Database
import androidx.room3.RoomDatabase

// La versión y la lista de entidades (tablas) de la base de datos
@Database(entities = [Product::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    // Una propiedad abstracta por Dao: Room genera su implementación
    abstract val productDao: ProductDao
}
```

> [!success] ✅ Comprueba
> *Build → Make Project*. Sale el aviso *«Schema export directory was not provided…»*: es solo un aviso y se puede ignorar (ver [[#Comprobación - solo lo que se ha dado]]). Si KSP se queja de una `@Query`, mira que el nombre de la tabla (`products`) y de las columnas sea el del `@ColumnInfo`, no el de la propiedad. Más detalle en [[Guía - Tutorial Tasks paso a paso#5. La capa de datos con Room|la guía de Tasks, paso 5]].

### Paso 5 · Repositorio, App y manifiesto (10 min)

Copia exacta de Tasks cambiando `Task` por `Product`.

**`Repository.kt`** y **`DefaultRepository.kt`**

```kotlin
package es.iessaladillo.pedrojoya.stockkeeper.data

import kotlinx.coroutines.flow.Flow

// Lo que la capa de UI puede pedir a la capa de datos: suspend functions o flows
interface Repository {
    fun queryAllProducts(): Flow<List<Product>>
    suspend fun addProduct(product: Product)
    suspend fun updateProduct(product: Product)
    suspend fun deleteProduct(product: Product)
}
```

```kotlin
package es.iessaladillo.pedrojoya.stockkeeper.data

import kotlinx.coroutines.flow.Flow

// Implementación con Room: cada método delega en el Dao
class DefaultRepository(private val productDao: ProductDao) : Repository {

    override fun queryAllProducts(): Flow<List<Product>> = productDao.queryAllProducts()

    override suspend fun addProduct(product: Product) {
        productDao.insertProduct(product)
    }

    override suspend fun updateProduct(product: Product) {
        productDao.updateProduct(product)
    }

    override suspend fun deleteProduct(product: Product) {
        productDao.deleteProduct(product)
    }
}
```

**`App.kt`** (en el paquete raíz): como en [[23 - Room#7.1 Anotación @Database|Room → 7.1]], con `Room.databaseBuilder(…).build()` y nada más.

```kotlin
package es.iessaladillo.pedrojoya.stockkeeper

import android.app.Application
import androidx.room3.Room
import es.iessaladillo.pedrojoya.stockkeeper.data.AppDatabase
import es.iessaladillo.pedrojoya.stockkeeper.data.DefaultRepository
import es.iessaladillo.pedrojoya.stockkeeper.data.Repository

// Se crea una sola vez al iniciar la app (android:name=".App" en el manifiesto)
class App : Application() {

    // La base de datos se construye una única vez, la primera vez que se usa (by lazy)
    private val db: AppDatabase by lazy {
        Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java,
            "stockkeeper.db"
        ).build()
    }

    // Un único repositorio para toda la app; la factoría del ViewModel lo recoge de aquí
    val repository: Repository by lazy { DefaultRepository(db.productDao) }
}
```

**`AndroidManifest.xml`**: ⚠️ el `android:name=".App"`.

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

> [!success] ✅ Comprueba
> La app arranca. Si se cierra al abrirla con `ClassCastException: Application cannot be cast to App`, falta el `android:name=".App"`.
>
> Si cambias la entidad después de haber ejecutado la app, desinstálala del emulador antes de volver a ejecutarla: la base de datos vieja tiene otras columnas y Room se cierra al abrirla.

### Paso 6 · Estado, eventos y ViewModel (20 min)

Paquete `ui`. Primero lo que necesita el ViewModel y después el ViewModel.

**`ProductPriorityUi.kt`**: el color y el texto de cada prioridad, como `TaskCategoryIcons.kt` en Tasks. Son propiedades de extensión ([[08 - POO III#6. Extension properties|Kotlin 8 → 6]]) con un `when` ([[04 - Estructuras básicas#3. `when` con sujeto|Kotlin 4 → 3]]).

```kotlin
package es.iessaladillo.pedrojoya.stockkeeper.ui

import es.iessaladillo.pedrojoya.stockkeeper.R
import es.iessaladillo.pedrojoya.stockkeeper.data.ProductPriority

// El color y el texto de cada prioridad son cosa de la UI: la entidad no sabe nada de recursos.
// El texto es un recurso para que la app sea multiidioma (req. 15)
val ProductPriority.colorResId: Int
    get() = when (this) {
        ProductPriority.LOW -> R.color.priority_low
        ProductPriority.MEDIUM -> R.color.priority_medium
        ProductPriority.HIGH -> R.color.priority_high
    }

val ProductPriority.labelResId: Int
    get() = when (this) {
        ProductPriority.LOW -> R.string.main_priority_low
        ProductPriority.MEDIUM -> R.string.main_priority_medium
        ProductPriority.HIGH -> R.string.main_priority_high
    }
```

**`MainState.kt`** ([[18 - ViewModel#4. Uso de StateFlow para contener el estado de la actividad en el ViewModel|ViewModel → 4]])

```kotlin
package es.iessaladillo.pedrojoya.stockkeeper.ui

import es.iessaladillo.pedrojoya.stockkeeper.data.Product
import es.iessaladillo.pedrojoya.stockkeeper.data.ProductPriority

// Todo lo que la actividad necesita para dibujar la pantalla
data class MainState(
    // Todos los productos, tal y como llegan de Room
    val allProducts: List<Product> = emptyList(),
    // Texto que se está escribiendo en el cuadro del nombre
    val name: String = "",
    // Prioridad elegida en el panel de alta (el boceto muestra "Media" al empezar)
    val priority: ProductPriority = ProductPriority.MEDIUM,
    // true: solo se muestran los descatalogados
    val isFilterActive: Boolean = false,
) {
    // Req. 14: el filtro NO vuelve a consultar la base de datos;
    // se aplica aquí, sobre la lista que ya llegó de Room, a la hora de mostrarla
    val products: List<Product>
        get() = if (isFilterActive) {
            allProducts.filter { it.isDiscontinued }
        } else {
            allProducts
        }
}
```

> [!abstract] 🆕 El filtro sin reconsultar (req. 14)
> El estado guarda **todos** los productos (`allProducts`) y una bandera (`isFilterActive`). La lista que se pinta, `products`, es una **propiedad calculada**: no tiene valor guardado, sino un `get()` que se ejecuta cada vez que alguien la lee. Así:
> - El filtro no hace otra consulta: filtra en memoria lo que ya llegó de Room.
> - Cuando Room emite una lista nueva (por ejemplo, al descatalogar algo), el filtro se aplica solo sobre la lista nueva.
> - El contador usa `products.size` y la *emptyview* `allProducts.isEmpty()`, y cada uno cumple su requisito.
>
> Es lo que el compañero hizo con dos consultas y `switchMap`, y lo que el enunciado dice que no hace falta. Ver [[06 - POO I#7. Propiedades calculadas|Kotlin 6 → 7. Propiedades calculadas]] y [[11 - Colecciones#7. Procesamiento funcional de listas|Kotlin 11 → 7 (`filter`)]].

**`MainUiEvent.kt`**

```kotlin
package es.iessaladillo.pedrojoya.stockkeeper.ui

import es.iessaladillo.pedrojoya.stockkeeper.data.Product

// Eventos de un solo uso del ViewModel a la actividad (no son estado)
sealed interface MainUiEvent {
    // El ViewModel decide que hay que preguntar antes de borrar; la actividad muestra el diálogo
    data class ConfirmDelete(val product: Product) : MainUiEvent

    data class ShowMessage(
        val message: String,
        val actionText: String? = null,
        val action: (() -> Unit)? = null,
    ) : MainUiEvent
}
```

> [!abstract] 🆕 El diálogo también es un evento (req. 11 y 16)
> En Tasks había dos botones y la actividad sabía cuál era cuál. Aquí hay **un** botón y lo que hace depende del estado del producto: eso es lógica, así que la decide el ViewModel. Si hay que preguntar, manda `ConfirmDelete` por el mismo `Channel` que el Snackbar, y la actividad solo dibuja el diálogo. Ver [[18 - ViewModel#6. Envío de mensajes desde el ViewModel a la UI]].

**`MainViewModel.kt`** ([[18 - ViewModel#2. Factoría de viewmodels|factoría]] · [[18 - ViewModel#6. Envío de mensajes desde el ViewModel a la UI|eventos]] · [[22 - Corutinas#5. Coroutine scope|`viewModelScope`]])

```kotlin
package es.iessaladillo.pedrojoya.stockkeeper.ui

import android.app.Application
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.CreationExtras
import es.iessaladillo.pedrojoya.stockkeeper.App
import es.iessaladillo.pedrojoya.stockkeeper.R
import es.iessaladillo.pedrojoya.stockkeeper.data.Product
import es.iessaladillo.pedrojoya.stockkeeper.data.Repository
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

// Req. 16: toda la lógica de UI está aquí; la actividad solo avisa de los clics y dibuja
class MainViewModel(
    private val repository: Repository,
    private val application: Application,
) : ViewModel() {

    // Estado de la pantalla: privado y mutable dentro, de solo lectura fuera
    private val _state: MutableStateFlow<MainState> = MutableStateFlow(MainState())
    val state: StateFlow<MainState> = _state

    // Eventos de un solo uso (diálogo y Snackbar); BUFFERED guarda los que lleguen sin nadie recolectando
    private val _events = Channel<MainUiEvent>(Channel.BUFFERED)
    val events = _events.receiveAsFlow()

    // Formato del boceto: 24/10/2023 10:42:00
    private val dateFormatter: DateTimeFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss")

    init {
        // Recolecta el Flow de Room: cada cambio en la tabla llega aquí como una lista nueva
        viewModelScope.launch {
            repository.queryAllProducts().collect { products ->
                _state.update { it.copy(allProducts = products) }
            }
        }
    }

    fun onNameChanged(name: String) {
        _state.update { it.copy(name = name) }
    }

    // Req. 4: Baja → Media → Alta → Baja…
    fun onPriorityClicked() {
        _state.update { it.copy(priority = it.priority.next()) }
    }

    // Req. 14: solo cambia una bandera; MainState.products hace el filtrado
    fun onToggleFilter() {
        _state.update { it.copy(isFilterActive = !it.isFilterActive) }
    }

    // Fecha y hora actuales ya formateadas: así se guardan en la base de datos
    private fun now(): String = LocalDateTime.now().format(dateFormatter)

    // Botón Guardar o tecla Done del teclado (req. 6). Sin nombre no se guarda (req. 5)
    fun onSaveProduct() {
        val currentState = _state.value
        if (currentState.name.trim().isEmpty()) {
            return
        }
        val product = Product(
            name = currentState.name.trim(),
            priority = currentState.priority.name,
            date = now(),
        )
        // Vacía el cuadro de texto; la lista se actualiza sola cuando Room emita
        _state.update { it.copy(name = "") }
        viewModelScope.launch {
            repository.addProduct(product)
        }
    }

    // Icono de borrar de una fila: qué hace depende del estado del producto
    fun onDeleteClicked(product: Product) {
        viewModelScope.launch {
            if (product.isDiscontinued) {
                // Req. 10 y 11: descatalogado → antes de borrar hay que preguntar
                _events.send(MainUiEvent.ConfirmDelete(product))
            } else {
                // Req. 9: en stock → pasa a descatalogado, con la fecha del cambio (req. 10)
                repository.updateProduct(product.copy(isDiscontinued = true, date = now()))
            }
        }
    }

    // Req. 13: se vuelve a insertar tal cual (mismo id, descatalogado y con su fecha)
    private fun undoDeleteProduct(product: Product) {
        viewModelScope.launch {
            repository.addProduct(product)
        }
    }

    // Se llama cuando el usuario ya ha aceptado el diálogo de confirmación (req. 11 y 12)
    fun onDeleteConfirmed(product: Product) {
        viewModelScope.launch {
            repository.deleteProduct(product)
            _events.send(
                MainUiEvent.ShowMessage(
                    message = application.getString(R.string.main_product_deleted),
                    actionText = application.getString(R.string.main_undo),
                    action = { undoDeleteProduct(product) },
                )
            )
        }
    }

    companion object {
        // Factoría: saca el App de los extras y le pasa al ViewModel su repositorio
        val Factory: ViewModelProvider.Factory = object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(modelClass: Class<T>, extras: CreationExtras): T {
                val app = extras[APPLICATION_KEY] as App
                if (modelClass.isAssignableFrom(MainViewModel::class.java)) {
                    return MainViewModel(app.repository, app) as T
                }
                throw IllegalArgumentException("Must provide MainViewModel class")
            }
        }
    }
}
```

> [!success] ✅ Comprueba
> *Make Project* compila. Fíjate en el `if` de `onDeleteClicked()`: es el corazón de los req. 9, 10 y 11.

### Paso 7 · La fila y el adaptador (15 min)

**`ProductDiffCallback.kt`**: igual que en Tasks.

```kotlin
package es.iessaladillo.pedrojoya.stockkeeper.ui

import androidx.recyclerview.widget.DiffUtil
import es.iessaladillo.pedrojoya.stockkeeper.data.Product

// Cómo compara el ListAdapter dos productos para animar solo lo que cambia
object ProductDiffCallback : DiffUtil.ItemCallback<Product>() {

    override fun areItemsTheSame(oldItem: Product, newItem: Product): Boolean =
        oldItem.id == newItem.id

    // Al ser data class, == compara todas las propiedades
    override fun areContentsTheSame(oldItem: Product, newItem: Product): Boolean =
        oldItem == newItem
}
```

**`MainAdapter.kt`** ([[20 - Listas#10. ListAdapter|Listas → 10]] · [[20 - Listas#8. OnItemClick listener|clic en un elemento]]): una sola lambda.

```kotlin
package es.iessaladillo.pedrojoya.stockkeeper.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import es.iessaladillo.pedrojoya.stockkeeper.R
import es.iessaladillo.pedrojoya.stockkeeper.data.Product
import es.iessaladillo.pedrojoya.stockkeeper.data.ProductPriority
import es.iessaladillo.pedrojoya.stockkeeper.databinding.MainItemBinding

// Recibe una lambda: qué hacer al pulsar el icono de borrar (el ViewModel decide el resto)
class MainAdapter(
    private val onDeleteClick: (product: Product) -> Unit,
) : ListAdapter<Product, MainAdapter.ViewHolder>(ProductDiffCallback) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder =
        ViewHolder(MainItemBinding.inflate(LayoutInflater.from(parent.context), parent, false))

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(currentList[position])
    }

    // inner: para poder usar la lambda y currentList del adaptador
    inner class ViewHolder(private val binding: MainItemBinding) :
        RecyclerView.ViewHolder(binding.root) {

        init {
            binding.imgDelete.setOnClickListener {
                val position = bindingAdapterPosition
                if (position != RecyclerView.NO_POSITION) {
                    onDeleteClick(currentList[position])
                }
            }
        }

        // Req. 8: indicador de prioridad, nombre, texto de estado/fecha e icono de borrar
        fun bind(product: Product) {
            with(binding) {
                val context = itemView.context
                // En la base de datos la prioridad es su nombre: valueOf() la convierte en el enum
                val priority = ProductPriority.valueOf(product.priority)
                // Descatalogado: cuadrado gris (como la fila apagada del boceto); en stock: su color
                val colorResId = if (product.isDiscontinued) R.color.priority_discontinued else priority.colorResId
                viewPriority.setBackgroundColor(ContextCompat.getColor(context, colorResId))
                lblName.text = product.name
                // Req. 9 y 10: "Registrado: …" o "Descatalogado: …"
                lblStatus.text = if (product.isDiscontinued) {
                    context.getString(R.string.main_item_discontinued, product.date)
                } else {
                    context.getString(
                        R.string.main_item_registered,
                        context.getString(priority.labelResId),
                        product.date,
                    )
                }
                // Icono de borrar, o de borrar definitivamente si ya está descatalogado
                imgDelete.setImageResource(
                    if (product.isDiscontinued) R.drawable.ic_delete_forever else R.drawable.ic_delete
                )
                imgDelete.contentDescription = context.getString(
                    if (product.isDiscontinued) R.string.main_item_delete else R.string.main_item_discontinue
                )
            }
        }
    }
}
```

> [!abstract] 🆕 Lo que cambia en `bind()`
> - `ProductPriority.valueOf(product.priority)` convierte el texto guardado en el `enum`, para sacar su color y su texto.
> - `ContextCompat.getColor(context, R.color.x)` convierte el **id** del color en el color de verdad. `setBackgroundColor(R.color.x)` compila, pero pinta un color sin sentido: es el fallo típico. Ver [[03 - Recursos#1. La clase Resources|Recursos → 1]].
> - `imgDelete.setImageResource(…)` cambia el icono. Ver [[04 - Vistas básicas I#4. ImageView|Vistas básicas I → 4]].
> - En `bind()` se fija **todo** en las dos ramas (color, texto e icono), porque el `ViewHolder` se recicla: si solo pusieras el gris a los descatalogados, al hacer *scroll* saldrían en gris productos en stock.

> [!success] ✅ Comprueba
> Compila. Todavía no se ve nada: falta conectarlo en la actividad.

### Paso 8 · La actividad (20 min)

**`MainActivity.kt`**: misma estructura que la de Tasks, de arriba abajo en orden de uso y con `onCreate()` al final. Recolecta como en [[18 - ViewModel#5. Recolección del estado desde la actividad|ViewModel → 5]], muestra el diálogo y el Snackbar como en [[07 - Mensajes emergentes#3. Diálogos|Mensajes → 3]] y [[07 - Mensajes emergentes#2. Snackbar|2]], y escucha la tecla Done como en [[08 - Gestión de la entrada de texto#3. ImeOptions|Entrada de texto → 3]].

```kotlin
package es.iessaladillo.pedrojoya.stockkeeper.ui

import android.os.Bundle
import android.view.MenuItem
import android.view.View
import android.view.inputmethod.EditorInfo
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.widget.doAfterTextChanged
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.DividerItemDecoration
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.google.android.material.snackbar.Snackbar
import es.iessaladillo.pedrojoya.stockkeeper.R
import es.iessaladillo.pedrojoya.stockkeeper.data.Product
import es.iessaladillo.pedrojoya.stockkeeper.databinding.MainActivityBinding
import kotlinx.coroutines.launch

// La actividad solo detecta lo que hace el usuario (y se lo cuenta al ViewModel) y dibuja el estado
class MainActivity : AppCompatActivity() {

    private val binding: MainActivityBinding by lazy {
        MainActivityBinding.inflate(layoutInflater)
    }

    private val viewModel: MainViewModel by viewModels { MainViewModel.Factory }

    // El icono de borrar va siempre al ViewModel: él decide si descatalogar o preguntar
    private val adapter: MainAdapter = MainAdapter(
        onDeleteClick = { product -> viewModel.onDeleteClicked(product) },
    )

    // Req. 11: diálogo de confirmación; solo si se acepta se le pide al ViewModel que borre
    private fun showDeleteConfirmation(product: Product) {
        MaterialAlertDialogBuilder(this)
            .setTitle(R.string.main_delete_title)
            .setMessage(getString(R.string.main_delete_question, product.name))
            .setNegativeButton(R.string.main_cancel, null)
            .setPositiveButton(R.string.main_delete) { _, _ -> viewModel.onDeleteConfirmed(product) }
            .show()
    }

    // Req. 12: Snackbar con acción opcional (aquí, DESHACER)
    private fun showMessage(event: MainUiEvent.ShowMessage) {
        Snackbar.make(binding.root, event.message, Snackbar.LENGTH_LONG).apply {
            if (event.actionText != null && event.action != null) {
                setAction(event.actionText) { event.action.invoke() }
            }
        }.show()
    }

    private fun handleEvent(event: MainUiEvent) {
        when (event) {
            is MainUiEvent.ConfirmDelete -> showDeleteConfirmation(event.product)
            is MainUiEvent.ShowMessage -> showMessage(event)
        }
    }

    // Pinta la pantalla a partir del estado
    private fun render(state: MainState) {
        // La lista ya viene filtrada (o no) desde MainState.products
        adapter.submitList(state.products)
        // Req. 1: indicador del número de productos mostrados ("1 item" / "4 items")
        binding.lblCount.text =
            resources.getQuantityString(R.plurals.main_items, state.products.size, state.products.size)
        // Req. 2: la emptyview solo se ve si no hay productos en el almacén
        binding.llEmpty.visibility = if (state.allProducts.isEmpty()) View.VISIBLE else View.GONE
        // Req. 4: color y texto de la prioridad elegida
        binding.viewPriorityColor.setBackgroundColor(ContextCompat.getColor(this, state.priority.colorResId))
        binding.lblPriority.setText(state.priority.labelResId)
        // Req. 5: sin nombre, el botón Guardar está deshabilitado
        binding.btnSave.isEnabled = state.name.trim().isNotEmpty()
        // Solo se reescribe el texto si es distinto (p. ej. al vaciarlo tras guardar),
        // para no mover el cursor mientras se escribe
        if (binding.txtName.text.toString() != state.name) {
            binding.txtName.setText(state.name)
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

    // Req. 14: el ítem de filtro alterna entre todos y solo descatalogados
    private fun onMenuItemClick(item: MenuItem): Boolean =
        when (item.itemId) {
            R.id.mnuFilter -> {
                viewModel.onToggleFilter()
                true
            }
            else -> false
        }

    private fun setupToolbar() {
        binding.toolbar.setOnMenuItemClickListener { onMenuItemClick(it) }
    }

    private fun setupAddZone() {
        binding.txtName.doAfterTextChanged { viewModel.onNameChanged(it.toString()) }
        // Req. 4: pulsar la tarjeta de prioridad pasa a la siguiente
        binding.cardPriority.setOnClickListener { viewModel.onPriorityClicked() }
        // Req. 6: tecla Done del teclado: igual que el botón Guardar.
        // Devuelve true si consume el evento (lo ha tratado) y false si no
        binding.txtName.setOnEditorActionListener { _, actionId, _ ->
            if (actionId == EditorInfo.IME_ACTION_DONE) {
                viewModel.onSaveProduct()
                true
            } else {
                false
            }
        }
        binding.btnSave.setOnClickListener { viewModel.onSaveProduct() }
    }

    private fun setupList() {
        binding.lstProducts.apply {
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

> [!success] ✅ Comprueba
> Ejecuta: ya funciona todo. Pasa al paso 9 y pruébalo requisito a requisito.

### Paso 9 · Probar los 18 requisitos (10 min)

| Prueba | Resultado esperado | Req. |
| --- | --- | --- |
| Abrir la app vacía | Almacén vacío + «0 items» | 1, 2 |
| Pulsar la tarjeta tres veces | Media → Alta → Baja → Media, con color | 4 |
| Guardar con el nombre vacío | El botón está deshabilitado | 5 |
| Escribir y pulsar ✓ en el teclado | Se guarda y el cuadro se vacía | 6, 7 |
| Mirar la fila | Color, nombre, «Alta prioridad · Registrado: …», 🗑 | 8, 9 |
| 🗑 en un producto en stock | «Descatalogado: hora de ahora», cuadrado gris e icono 🗑✖ | 9, 10 |
| 🗑 en un descatalogado → Cancelar | No pasa nada | 11 |
| 🗑 → Eliminar | Desaparece y sale «Producto eliminado · DESHACER» | 11, 12 |
| DESHACER | Vuelve descatalogado y con su fecha | 13 |
| Icono de filtro (dos veces) | Solo descatalogados y el contador cambia; luego todos | 14 |
| Poner la app en español | Todo en español, también el diálogo y el Snackbar | 15 |
| Cerrar la app del todo y abrirla | Los productos siguen ahí | 17 |
| Girar la pantalla | No se pierde nada ni se repite el Snackbar | 16 |

> [!success] ✅ Comprueba
> Las 13 pruebas salen como dice la tabla. Son las que se pasaron en el emulador para esta nota.

---

## Explicación paso a paso

La explicación detallada está **en los comentarios del código** de cada paso. En resumen:

1. **Datos:** `Product` es la tabla; `ProductDao` da un `Flow` con todos los productos y tres operaciones `suspend`; `AppDatabase` y `App` crean una sola base de datos y un solo repositorio.
2. **ViewModel:** en el `init` recolecta el `Flow` y guarda la lista en `MainState.allProducts`. Cada acción del usuario es una función `onX()` que cambia el estado o llama al repositorio.
3. **El icono de borrar** lo decide el ViewModel: en stock → `updateProduct()` con `isDiscontinued = true` y la hora; descatalogado → evento `ConfirmDelete`.
4. **Borrar y deshacer:** `onDeleteConfirmed()` borra y manda un `ShowMessage` cuya `action` reinserta el mismo producto (`REPLACE` con el mismo `id`).
5. **Filtro:** solo cambia `isFilterActive`; la lista que se ve es la propiedad calculada `products`.
6. **Actividad:** `render()` pinta todo desde el estado (lista, contador, *emptyview*, prioridad, botón y texto) y `handleEvent()` muestra el diálogo o el Snackbar.

---

## Lo que tienes que saber de memoria

Lo que **no** te salva el autocompletado, por orden de importancia:

1. **El orden de las capas**: entidad → Dao → `AppDatabase` → `Repository`/`DefaultRepository` → `App` → manifiesto → `MainState`/`MainUiEvent` → `MainViewModel` + `Factory` → `DiffCallback` → `MainAdapter` → `MainActivity`.
2. **Las anotaciones de Room** y la regla del Dao: `Flow` sin `suspend`, lo demás con `suspend`. `@Insert(onConflict = OnConflictStrategy.REPLACE)` para poder deshacer.
3. **`App`**: `Room.databaseBuilder(applicationContext, AppDatabase::class.java, "x.db").build()` dentro de un `by lazy`, y `android:name=".App"`.
4. **La factoría**: `extras[APPLICATION_KEY] as App` y `MainViewModel(app.repository, app)`.
5. **El ViewModel**: `MutableStateFlow` + `StateFlow`, `Channel(Channel.BUFFERED)` + `receiveAsFlow()`, `init { viewModelScope.launch { …collect { _state.update { it.copy(…) } } } }`.
6. **La actividad**: `lifecycleScope.launch { repeatOnLifecycle(Lifecycle.State.STARTED) { launch { state.collect } ; launch { events.collect } } }`.
7. **El adaptador**: `ListAdapter<Product, MainAdapter.ViewHolder>(ProductDiffCallback)`, `inner class ViewHolder`, el `bindingAdapterPosition` con `NO_POSITION` y `submitList()`.
8. **Lo nuevo del examen**: la propiedad calculada del filtro, el `<plurals>` + `getQuantityString(id, n, n)`, la carpeta `values-es/` y `LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"))`.

Lo que **sí** te da el IDE: los imports (`Alt+Enter`; en Room elige siempre `androidx.room3`), los métodos a implementar (`Ctrl+I` en el adaptador y en el `DiffUtil.ItemCallback`) y los iconos (*Vector Asset*).

---

## Fallos típicos sin internet

| Síntoma | Causa | Solución |
| --- | --- | --- |
| Gradle no sincroniza y pide descargar | Las versiones del `libs.versions.toml` no son las que ya tienes en el ordenador | Copia el `libs.versions.toml` de un proyecto que compile en ese ordenador (Tasks) |
| `Unresolved reference: room` | Has importado `androidx.room.*` | En Room 3 es `androidx.room3.*` |
| `AppDatabase_Impl does not exist` | Falta el plugin `ksp` o pusiste `implementation` en el compilador | `alias(libs.plugins.ksp)` y `ksp(libs.androidx.room.compiler)` |
| La app se cierra al abrirla | Falta `android:name=".App"` | Añádelo en `<application>` |
| El color de prioridad sale negro o raro | `setBackgroundColor(R.color.x)` | `setBackgroundColor(ContextCompat.getColor(context, R.color.x))` |
| La tecla Done solo cierra el teclado | Falta el `setOnEditorActionListener` | Escucha `EditorInfo.IME_ACTION_DONE` y devuelve `true` |
| Aviso *«Schema export directory was not provided»* | `@Database` sin `exportSchema` (como en los apuntes) | Es solo un aviso: ignóralo |
| La app se cierra al abrirla tras cambiar la entidad | La base de datos vieja del emulador tiene otras columnas | Desinstala la app y vuelve a ejecutar |
| `IllegalArgumentException: No enum constant…` | El texto guardado no coincide con ningún valor del `enum` | Guarda siempre `priority.name` y lee con `valueOf()` |
| El contador no cambia con el filtro | Usas `allProducts.size` | Usa `products.size` |
| El filtro «se quita» al descatalogar algo | Filtraste una vez y guardaste el resultado en el estado | Usa la propiedad calculada: el filtro se recalcula con cada lista nueva |
| Al deshacer, el producto vuelve «En stock» o con otra fecha | Lo reinsertas con `copy(…)` como en Tasks | Aquí se reinserta **tal cual** (req. 13) |
| Sale en inglés aunque el móvil esté en español | Falta la clave en `values-es/` o la carpeta se llama `values-ES` / `values_es` | Carpeta `values-es` y las mismas claves |
| Productos en stock en gris al hacer *scroll* | En `bind()` el color solo se fija para los descatalogados | Fija el color en las dos ramas |
| El texto de la tarjeta sale cortado | La tarjeta con `match_parent` en una fila `wrap_content` | Tarjeta `wrap_content` y botón `match_parent` (paso 3) |

Los demás errores de Room y del ViewModel, que son los mismos de Tasks, están en [[Guía - Tutorial Tasks paso a paso#11. Errores típicos]].

---

## Esquema resumen de conceptos clave

| Concepto | Sintaxis | Comportamiento |
| --- | --- | --- |
| Estado | `val isDiscontinued: Boolean = false` | `false` = «En stock» por defecto |
| Enum en Room sin convertidor | `priority = priority.name` · `ProductPriority.valueOf(product.priority)` | Se guarda el nombre y se recupera el `enum` |
| Fecha | `LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"))` | Se guarda como texto ya formateado |
| Cambio de estado | `repository.updateProduct(product.copy(isDiscontinued = true, date = now()))` | `@Update` busca por clave primaria; el `Flow` emite la lista nueva |
| Un icono, dos acciones | `if (product.isDiscontinued) … else …` en el ViewModel | La lógica queda fuera de la actividad (req. 16) |
| Confirmación como evento | `_events.send(MainUiEvent.ConfirmDelete(product))` | La actividad solo muestra el diálogo |
| Deshacer tal cual | `@Insert(onConflict = REPLACE)` + `addProduct(product)` | Vuelve con su `id`, estado y fecha |
| Filtro en memoria | `val products get() = if (isFilterActive) allProducts.filter { … } else allProducts` | Sin otra consulta (req. 14) |
| Plural | `resources.getQuantityString(R.plurals.main_items, n, n)` | «1 item» / «N items» |
| Multiidioma | `values/strings.xml` + `values-es/strings.xml` | Android elige por el idioma del móvil |
| Color de recursos | `ContextCompat.getColor(context, R.color.x)` | Pasa del id al color real |
| Icono pulsable | `imgDelete.setImageResource(R.drawable.x)` + `setOnClickListener` | Un `ImageView` hace de botón |
| Mostrar / ocultar | `visibility = if (…) View.VISIBLE else View.GONE` | *Emptyview* (req. 2) |
| Tecla Done | `imeOptions="actionDone"` + `IME_ACTION_DONE` | Guarda sin pulsar el botón (req. 6) |

---

## Relaciones

- [[Examen 2025-26 - Android StockKeeper RA1-RA2 (1T)]] · el enunciado original con las fotos y la solución del compañero.
- [[Práctica 3 - Tasks]] · [[Guía - Tutorial Tasks paso a paso]] · el mismo esqueleto, explicado archivo a archivo.
- [[Guía - Cómo hacer un ejercicio de Android]] · la receta general.
- [[23 - Room]] · [[18 - ViewModel]] · [[20 - Listas]] · [[22 - Corutinas]] · [[03 - Recursos]] · [[07 - Mensajes emergentes]] · [[13 - Menús]] · la teoría de cada pieza (enlaces a cada apartado en [[#Dónde se explica cada término]]).
- [[Programación basica/Tema 10/Fechas|Programación básica → Fechas]] · `LocalDateTime` y `DateTimeFormatter`.

## Para repasar

- [ ] Hacer StockKeeper **desde un proyecto vacío y sin mirar**, cronometrando.
- [ ] Escribir de memoria la capa de datos (entidad, Dao, `AppDatabase`, `App`) en menos de 15 minutos.
- [ ] Explicar por qué el filtro no necesita otra consulta y cómo lo hace la propiedad calculada.
- [ ] Explicar por qué el diálogo se pide con un evento y no desde el adaptador.
- [ ] Repasar los apartados de [[#Dónde se explica cada término]] que no recuerdes bien.
- [ ] Añadir un idioma más (por ejemplo, `values-fr/`) y comprobar que cambia.
- [ ] Repasar los fallos de la solución del compañero: ¿sabrías decir qué requisito incumple cada uno?
