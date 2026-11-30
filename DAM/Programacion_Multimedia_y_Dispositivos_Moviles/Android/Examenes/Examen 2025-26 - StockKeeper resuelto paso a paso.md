---
asignatura: PMDM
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
> Enunciado original, fotos y solución del compañero: [[Examen_2025-26_-_Android_StockKeeper_RA1-RA2_(1T)]]  
> Modelo en el que se calca: [[Práctica 3 - Tasks]] · [[Guía - Tutorial Tasks paso a paso]]  
> Apuntes en los que se apoya: [[23 - Room]] · [[18 - ViewModel]] · [[20 - Listas]] · [[03 - Recursos]] · [[13 - Menús]] · todos los términos, en [[#Dónde se explica cada término]]

> [!note] Sobre la solución
> Solución desarrollada para esta nota (no es la del profesor ni la del compañero), con **la misma arquitectura y el mismo estilo que [[Práctica 3 - Tasks|Tasks]]**, para que lo que estudias te sirva para las dos: paquete `es.iessaladillo.pedrojoya.stockkeeper`, `main_activity.xml`, ViewBinding con `by lazy`, Room 3, repositorio, `MainState` + `MainViewModel` con factoría y `ListAdapter`.
>
> **Solo usa lo que se ha dado** en los apuntes de Android (temas 1–23), de Kotlin y, para las fechas, de Programación básica. Se comprobó término a término: la tabla [[#Dónde se explica cada término]] enlaza cada uno con su apartado, y [[#Comprobación - solo lo que se ha dado]] cuenta qué se cambió para conseguirlo.
>
> Compilada **sin conexión** (`./gradlew --offline assembleDebug`, reutilizando las librerías que ya descargó Tasks) y probada en el emulador *Medium Phone* (API 33) en inglés y en español: guardar con el botón y con la tecla ✓ (Done) del teclado, cambiar la prioridad, descatalogar, filtrar, borrar con el diálogo (cancelar y aceptar), deshacer con el Snackbar y cerrar y abrir la app sin perder datos.
>
> El Kotlin lleva la explicación en comentarios y las funciones en orden de uso (primero las que se usan y después las que las llaman; `onCreate()` cierra la actividad). El código de esta nota hace **lo mismo** que el del proyecto, pero lleva **muchos más comentarios** (línea a línea en lo nuevo) y en el tutorial **cada archivo se explica en el mismo orden**: qué es y con qué archivos se relaciona, después una **🧠 analogía** y al final el código. El proyecto de `Programas_clase/` no se ha tocado.
>
> **Cambio respecto al proyecto (2026-11-24):** por indicación del profesor, `MainViewModel` ya no recibe el `Application` en el constructor, solo el `Repository`, y su `Factory` es una clase anidada que recibe el repositorio y sobrescribe `create(modelClass)` **sin** `extras: CreationExtras` (la actividad saca el repositorio con `(application as App).repository`). `MainUiEvent.ShowMessage` lleva los ids `R.string.…` (`Int`) en vez del texto, y la actividad se los pasa tal cual a `Snackbar.make()` y `setAction()`, que hacen el `getString`. El proyecto de `Programas_clase/` sigue con la versión anterior.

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
	- [[#Mapa de archivos y cómo se relacionan]]
	- [[#Paso 0 · Plan en papel (5 min)]]
	- [[#Paso 1 · Crear el proyecto (5 min)]]
	- [[#Paso 2 · Configurar Gradle (10 min)]]
	- [[#Paso 3 · Recursos y textos en dos idiomas (15 min)]]
	- [[#Paso 4 · Los layouts (20 min)]]
	- [[#Paso 5 · La capa de datos con Room (15 min)]]
	- [[#Paso 6 · Repositorio, App y manifiesto (10 min)]]
	- [[#Paso 7 · Estado, eventos y ViewModel (20 min)]]
	- [[#Paso 8 · La lista - comparador y adaptador (15 min)]]
	- [[#Paso 9 · La actividad (20 min)]]
	- [[#Paso 10 · Probar los 18 requisitos (10 min)]]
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

La solución de [[Examen_2025-26_-_Android_StockKeeper_RA1-RA2_(1T)]] funciona en lo básico, pero se deja requisitos. Te sirve para ver **qué mira el profe**:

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
| Factoría (`ViewModelProvider.Factory`) | `MainViewModel.Factory` | [[18 - ViewModel#2. Factoría de viewmodels\|ViewModel → 2]] |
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
| Clase anidada | `MainViewModel.Factory` | [[06 - POO I#13. Clases anidadas\|Kotlin 6 → 13]] |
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

> [!tip] Cómo está organizado este tutorial
> Los archivos van **en el orden en que los escribirías tú en el examen**: cada archivo solo usa cosas de archivos que ya has escrito antes. Así nunca tienes código en rojo esperando algo que todavía no existe. El orden es: proyecto → Gradle → recursos → *layouts* → datos → repositorio y `App` → ViewModel → adaptador → actividad.
>
> **Cada archivo se explica siempre igual**, en este orden:
> 1. **Qué es y para qué sirve.**
> 2. **Con qué archivos se relaciona**: ⬅️ lo que **usa** de otros archivos y ➡️ quién lo **usa** a él.
> 3. **🧠 Analogía**, para quedarte con la idea.
> 4. **Código**, con comentarios que explican las líneas. Lee primero el comentario y después la línea.
>
> Cada paso termina con un **✅ Comprueba**. Los callouts **🆕** marcan lo que no estaba en Tasks; lo que ya estaba se explica igual, pero puedes ampliarlo en la [[Guía - Tutorial Tasks paso a paso|guía de Tasks]]. Tiempo orientativo: unas **2 horas y 20 minutos** la primera vez; el objetivo es bajar de 1 h 30 min.

### Mapa de archivos y cómo se relacionan

Antes de escribir nada, mira el proyecto terminado entero. Cada archivo tiene **un único trabajo**:

```text
StockKeeper/
├── settings.gradle.kts                 ← Paso 2: de dónde se descarga todo y qué módulos hay
├── build.gradle.kts                    ← Paso 2: qué plugins existen en el proyecto
├── gradle/libs.versions.toml           ← Paso 2: catálogo de librerías y versiones
└── app/
    ├── build.gradle.kts                ← Paso 2: qué librerías usa la app
    └── src/main/
        ├── AndroidManifest.xml         ← Paso 6: qué clase App y qué pantalla arrancan
        ├── java/es/iessaladillo/pedrojoya/stockkeeper/
        │   ├── App.kt                  ← Paso 6: crea la base de datos y el repositorio (una vez)
        │   ├── data/                   ← CAPA DE DATOS (no sabe nada de pantallas)
        │   │   ├── ProductPriority.kt  ← Paso 5: Baja / Media / Alta
        │   │   ├── Product.kt          ← Paso 5: la tabla
        │   │   ├── ProductDao.kt       ← Paso 5: las operaciones con la tabla
        │   │   ├── AppDatabase.kt      ← Paso 5: la base de datos
        │   │   ├── Repository.kt       ← Paso 6: lo que la UI puede pedir
        │   │   └── DefaultRepository.kt← Paso 6: cómo se hace (con el Dao)
        │   └── ui/                     ← CAPA DE PANTALLA
        │       ├── ProductPriorityUi.kt← Paso 7: color y texto de cada prioridad
        │       ├── MainState.kt        ← Paso 7: cómo debe verse la pantalla
        │       ├── MainUiEvent.kt      ← Paso 7: avisos de un solo uso (diálogo, Snackbar)
        │       ├── MainViewModel.kt    ← Paso 7: la lógica
        │       ├── ProductDiffCallback.kt ← Paso 8: cómo comparar dos productos
        │       ├── MainAdapter.kt      ← Paso 8: rellena las filas de la lista
        │       └── MainActivity.kt     ← Paso 9: conecta todo y dibuja
        └── res/
            ├── drawable/ic_*.xml       ← Paso 3: iconos
            ├── values/                 ← Paso 3: themes, colors, dimens, strings (inglés)
            ├── values-es/strings.xml   ← Paso 3: textos en español
            ├── menu/main_menu.xml      ← Paso 3: el icono de filtro
            └── layout/                 ← Paso 4: main_activity.xml y main_item.xml
```

Y así se usan unos a otros. Lee cada flecha como «**usa a**»:

```mermaid
flowchart TD
    MAN[AndroidManifest.xml] -->|crea al arrancar| APP[App.kt]
    MAN -->|abre| ACT[MainActivity.kt]
    MAN -->|tema| TH[themes.xml]
    APP -->|construye| DB[AppDatabase.kt]
    APP -->|construye| REPO[DefaultRepository.kt]
    DB --> DAO[ProductDao.kt]
    REPO --> DAO
    REPO -->|implementa| IREPO[Repository.kt]
    DAO --> P[Product.kt]
    ACT -->|by viewModels + Factory| VM[MainViewModel.kt]
    ACT -->|saca el repositorio de| APP
    VM --> IREPO
    VM --> ST[MainState.kt]
    VM --> EV[MainUiEvent.kt]
    ACT --> AD[MainAdapter.kt]
    ACT -->|MainActivityBinding| LA[main_activity.xml]
    AD -->|MainItemBinding| LI[main_item.xml]
    AD --> DIFF[ProductDiffCallback.kt]
    AD --> UI[ProductPriorityUi.kt]
    UI --> PR[ProductPriority.kt]
    ST --> PR
    LA --> MENU[main_menu.xml]
    LA --> RES[strings · colors · dimens · iconos]
    LI --> RES
```

Fíjate en dos cosas del dibujo:
- **Las flechas van de arriba (pantalla) hacia abajo (datos), nunca al revés.** `Product` no sabe que existe una actividad; la actividad no sabe que existe Room. Eso es lo que pide el req. 18 («organiza en capas»).
- **La actividad nunca toca el repositorio ni la base de datos**: todo pasa por el ViewModel (req. 16).

> [!example] 🧠 La analogía que recorre toda la app: una tienda con almacén
> StockKeeper es literalmente un almacén, así que se puede pensar la arquitectura como **una tienda de verdad**:
>
> | Pieza del código | En la tienda | Qué hace |
> | --- | --- | --- |
> | Base de datos (`AppDatabase`, SQLite) | **Las estanterías del almacén** | Donde se guardan las cosas aunque cierres la tienda (apagues el móvil) |
> | `Product` (entidad) | **La ficha de cada caja** | Qué datos tiene cada producto: nombre, prioridad, estado, fecha |
> | `ProductDao` | **El mozo de almacén** | El único que sabe meter, sacar, cambiar y tirar cajas de las estanterías |
> | `Repository` | **El encargado** | Habla con el mozo; los de arriba no necesitan saber dónde está cada estantería |
> | `App` | **El edificio** | Existe una sola vez y dentro está el único almacén y el único encargado |
> | `MainViewModel` | **El jefe de tienda** | Decide qué se hace en cada caso (¿descatalogo o pregunto antes de tirar?) |
> | `MainState` | **La pizarra del jefe** | Apunta cómo debe verse la tienda ahora mismo |
> | `MainUiEvent` | **Una nota en el buzón** | Un aviso de una sola vez: «pregúntale al cliente», «dile que se ha tirado» |
> | `MainActivity` | **El dependiente del mostrador** | No decide nada: le cuenta al jefe lo que pide el cliente y coloca el escaparate según la pizarra |
> | `MainAdapter` + `ViewHolder` | **Las etiquetas del escaparate** | Rellena una etiqueta por producto y las reutiliza |
> | `res/` (recursos) | **El armario de material** | Carteles, pinturas e iconos que usa todo el mundo |
>
> Si en el examen dudas de *dónde va* un trozo de código, pregúntate: «¿esto lo haría el mozo, el encargado, el jefe o el dependiente?».

### Paso 0 · Plan en papel (5 min)

**Qué haces:** antes de tocar el ordenador, sacas del enunciado tres cosas: **qué se guarda** (la tabla), **qué puede cambiar en la pantalla** (el estado) y **qué pasa con cada acción del usuario** (las funciones del ViewModel). Con eso ya sabes qué va en `Product.kt`, en `MainState.kt` y en `MainViewModel.kt`, que son los tres archivos donde más se piensa. El resto es «rellenar huecos».

> [!example] 🧠 Analogía · La lista de la compra
> Antes de cocinar un plato nuevo, apuntas qué ingredientes necesitas y en qué orden van. Si empiezas a cocinar sin lista, a mitad descubres que te falta algo y tienes que deshacer. Aquí igual: si sabes **qué columnas tiene la tabla** y **qué función hay para cada botón**, ya no improvisas.

**1. La tabla de la base de datos** (req. 7) → irá en `Product.kt`: `id`, `name`, `priority` (texto), `discontinued` (`Boolean`) y `date` (texto ya formateado).

> [!tip] Cómo sacar la tabla del enunciado
> Busca la frase que dice **qué se guarda**: «Al guardar, se almacena: Nombre, Prioridad, Estado y Fecha». Cada palabra es una columna. Añade siempre un `id` (la «matrícula» de cada fila, para poder distinguir dos productos que se llamen igual).

**2. El estado de la pantalla** → irá en `MainState.kt`: todos los productos, el nombre que se escribe, la prioridad elegida y si el filtro está puesto.

> [!tip] Cómo sacar el estado
> Mira el boceto y pregúntate: **¿qué cosas de la pantalla pueden cambiar?** La lista (cambia al guardar o borrar), el texto del cuadro (cambia al escribir), la prioridad (cambia al pulsar la tarjeta) y el filtro (cambia al pulsar el icono). Lo que nunca cambia (el título, la palabra «PRIORIDAD») no va en el estado: va en el *layout*.

**3. Qué pasa en cada acción** → cada fila será una función de `MainViewModel.kt`, y `MainActivity.kt` la llamará desde un *listener*:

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

### Paso 1 · Crear el proyecto (5 min)

**Qué haces:** creas el proyecto vacío con el asistente de Android Studio y lo dejas con la estructura del curso (la de Tasks y el HelloWorld de los apuntes, ver [[02 - Creación de un proyecto#14. ViewBinding|Android 2 → 14. ViewBinding]]).

**Qué crea el asistente y para qué sirve cada carpeta:**
- `app/src/main/java/…/stockkeeper/`: tu código Kotlin.
- `app/src/main/res/`: los recursos (textos, colores, iconos, *layouts*).
- `app/src/main/AndroidManifest.xml`: la «ficha» de la app para el sistema.
- Los archivos de Gradle (`settings.gradle.kts`, los dos `build.gradle.kts` y `gradle/libs.versions.toml`): cómo se compila. Los rellenas en el paso 2.

> [!example] 🧠 Analogía · El local vacío
> El asistente te da **el local de la tienda vacío**: paredes, puerta y un mostrador (una actividad que dice «Hello World»). Antes de traer género, lo organizas: pones los carteles de cada zona (los paquetes `data` y `ui`) y cambias el nombre del mostrador por el que usáis en clase (`main_activity.xml`).

1. *New Project → Empty Views Activity*. Nombre `StockKeeper`, paquete `es.iessaladillo.pedrojoya.stockkeeper`, lenguaje Kotlin, `minSdk` 27.
2. Crea dos paquetes dentro del paquete raíz: `data` y `ui` (clic derecho → *New → Package*). Son las dos capas del req. 18.
3. Mueve `MainActivity.kt` a `ui` con *Refactor → Move* (no arrastrando a mano): así el IDE actualiza también el `android:name` del manifiesto.
4. Renombra `activity_main.xml` a `main_activity.xml` con *Refactor → Rename*: el IDE cambia también el `R.layout.activity_main` del código.
5. Si el asistente creó `values-night/themes.xml`, bórralo: el tema `DayNight` del paso 3 ya se adapta solo al modo oscuro.

> [!success] ✅ Comprueba
> La app vacía se ejecuta en el emulador y `MainActivity.kt` está en el paquete `ui`.

### Paso 2 · Configurar Gradle (10 min)

**Qué es Gradle:** la herramienta que **compila** tu app. Lee unos archivos de configuración, descarga las librerías que le pidas (Material, RecyclerView, Room…) y lo empaqueta todo en el `.apk` que se instala en el móvil.

**Los cuatro archivos y cómo se encadenan.** Gradle los lee en este orden, y cada uno usa al anterior:

1. `settings.gradle.kts` → **de dónde** se descargan las cosas y **qué módulos** tiene el proyecto (aquí, solo `app`).
2. `gradle/libs.versions.toml` → el **catálogo**: un nombre corto (*alias*) y una versión para cada librería y cada plugin.
3. `build.gradle.kts` (raíz) → **qué plugins existen** en el proyecto, cogiendo su versión del catálogo.
4. `app/build.gradle.kts` → **qué usa la app**: aplica los plugins, configura Android y pide las librerías **por su alias del catálogo** (`libs.material`, `libs.androidx.room.runtime`…).

El asistente ya crea los cuatro; tú los dejas como se ven aquí. Lo que más cambia de un proyecto a otro son el catálogo y `app/build.gradle.kts`: las líneas de Room y KSP que no trae un proyecto vacío.

> [!example] 🧠 Analogía · El pedido al proveedor
> Tu proyecto vacío es una cocina sin ingredientes.
> - `settings.gradle.kts` es **la agenda de proveedores**: a qué almacenes se puede llamar (Google, Maven Central) y qué cocinas hay en el restaurante (`app`).
> - `libs.versions.toml` es **el catálogo con las referencias**: «Room = referencia `androidx.room3:room3-runtime`, modelo 3.0.3». Si cambias una versión, la cambias solo aquí.
> - El `build.gradle.kts` de raíz es **la lista de máquinas** que hay en el restaurante (horno de Android, máquina KSP), aún sin enchufar.
> - `app/build.gradle.kts` es **el pedido de esta cocina**: enchufa las máquinas que usa y pide los ingredientes por su referencia del catálogo.
> - **Sync Now** es pulsar «enviar pedido»: hasta que no llega, el IDE no conoce esas clases y las pinta en rojo.
>
> **KSP** es una máquina muy especial: lee las etiquetas que pones en tu código (`@Entity`, `@Dao`, `@Database`) y **escribe por ti** el código aburrido de SQL. Por eso Room necesita `ksp(...)` además de `implementation(...)`.

#### `settings.gradle.kts`

**Qué es:** lo primero que lee Gradle al abrir el proyecto.
**Se relaciona con:** ➡️ lo usan todos los demás: los repositorios que declara son los sitios donde Gradle busca lo que piden el catálogo y los `build.gradle.kts`. Su `include(":app")` es lo que hace que exista el módulo `app/`.

```kotlin
// Lo PRIMERO que lee Gradle: de dónde se descargan las cosas y qué módulos hay

// De dónde se descargan los PLUGINS (las herramientas de compilación: el de Android, KSP...)
pluginManagement {
    repositories {
        // Repositorio de Google: el plugin de Android y las librerías androidx
        google()
        // El gran repositorio general de librerías de Java y Kotlin
        mavenCentral()
        // El repositorio oficial de plugins de Gradle
        gradlePluginPortal()
    }
}

// De dónde se descargan las LIBRERÍAS que usa la app (Room, Material, RecyclerView...)
dependencyResolutionManagement {
    // Los repositorios se declaran solo aquí, una vez para todo el proyecto,
    // y no en cada módulo (si un módulo pone los suyos, falla la compilación)
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

// Nombre del proyecto (el que sale en el IDE)
rootProject.name = "StockKeeper"
// Módulos del proyecto: solo uno, la carpeta app/
include(":app")
```

#### `gradle/libs.versions.toml`

**Qué es:** el **catálogo de versiones**. Tiene tres secciones: `[versions]` (los números de versión, con un nombre), `[libraries]` (cada librería: grupo, nombre y qué versión usa) y `[plugins]`.
**Se relaciona con:** ➡️ lo usan los dos `build.gradle.kts` a través del objeto `libs`. El alias se escribe con **guiones** en el catálogo y con **puntos** en Gradle: `androidx-room-runtime` aquí es `libs.androidx.room.runtime` allí.

> [!warning] Sin internet en el examen
> Gradle solo compila sin conexión si las versiones del catálogo son **las que ya tienes descargadas** en ese ordenador. Las versiones no hay quien se las sepa de memoria: copia el `libs.versions.toml` de un proyecto que te compile en ese ordenador (Tasks usa exactamente este) y no cambies ningún número.

```toml
# Catálogo: TODAS las versiones y nombres de librerías en un solo sitio.
# Los build.gradle.kts no escriben versiones: piden cada cosa por su alias (libs.xxx)

# 1) Las versiones, con un nombre corto para poder reutilizarlas
[versions]
# Android Gradle Plugin: el que sabe compilar apps Android
agp = "9.5.0"
# KSP: genera el código de Room a partir de las anotaciones
ksp = "2.3.14"
coreKtx = "1.19.1"
appcompat = "1.8.0"
material = "1.14.0"
activityKtx = "1.13.0"
# Una sola versión para las dos librerías de lifecycle (viewmodel y runtime)
lifecycle = "2.11.0"
recyclerview = "1.4.0"
# Una sola versión para las dos de Room (runtime y compiler): tienen que coincidir
room = "3.0.3"
sqlite = "2.7.0"

# 2) Las librerías: alias = { grupo, nombre, qué versión de arriba usa (version.ref) }
[libraries]
androidx-core-ktx = { group = "androidx.core", name = "core-ktx", version.ref = "coreKtx" }
androidx-appcompat = { group = "androidx.appcompat", name = "appcompat", version.ref = "appcompat" }
material = { group = "com.google.android.material", name = "material", version.ref = "material" }
androidx-activity-ktx = { group = "androidx.activity", name = "activity-ktx", version.ref = "activityKtx" }
androidx-lifecycle-viewmodel-ktx = { group = "androidx.lifecycle", name = "lifecycle-viewmodel-ktx", version.ref = "lifecycle" }
androidx-lifecycle-runtime-ktx = { group = "androidx.lifecycle", name = "lifecycle-runtime-ktx", version.ref = "lifecycle" }
androidx-recyclerview = { group = "androidx.recyclerview", name = "recyclerview", version.ref = "recyclerview" }
# Room 3: el grupo es androidx.room3, y por eso los imports son androidx.room3.*
androidx-room-runtime = { group = "androidx.room3", name = "room3-runtime", version.ref = "room" }
androidx-room-compiler = { group = "androidx.room3", name = "room3-compiler", version.ref = "room" }
# El "motor" de SQLite que va dentro de la app
androidx-sqlite-bundled = { group = "androidx.sqlite", name = "sqlite-bundled", version.ref = "sqlite" }

# 3) Los plugins: alias = { identificador, versión }
[plugins]
android-application = { id = "com.android.application", version.ref = "agp" }
ksp = { id = "com.google.devtools.ksp", version.ref = "ksp" }
```

#### `build.gradle.kts` (el de la raíz)

**Qué es:** la configuración común a todo el proyecto. Aquí solo **declara** los dos plugins.
**Se relaciona con:** ⬅️ coge las versiones de `libs.versions.toml` (`libs.plugins.…`). ➡️ deja los plugins preparados para que `app/build.gradle.kts` los aplique sin volver a decir la versión.

```kotlin
// build.gradle.kts de la RAÍZ: qué plugins existen en el proyecto y con qué versión
// (la saca del catálogo), pero sin aplicarlos a nada todavía.
// apply false = "tenlos preparados"; cada módulo decide después si los usa
plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.ksp) apply false
}
```

#### `app/build.gradle.kts`

**Qué es:** la configuración del módulo `app`: qué tipo de proyecto es, con qué versión de Android se compila, si se usa ViewBinding y **qué librerías** necesita.
**Se relaciona con:**
- ⬅️ aplica los plugins que declaró el `build.gradle.kts` de raíz y pide las librerías por su alias de `libs.versions.toml`.
- ➡️ `namespace` es el paquete de la clase `R` que usará todo el código (`R.string.x`, `R.id.x`).
- ➡️ `viewBinding = true` genera `MainActivityBinding` (lo usa `MainActivity`) y `MainItemBinding` (lo usa `MainAdapter`) a partir de los *layouts* del paso 4.
- ➡️ el plugin `ksp` + `ksp(room.compiler)` generan las clases `AppDatabase_Impl` y `ProductDao_Impl` a partir del paso 5.

Las dependencias de Room son las de [[23 - Room#2. Dependencias y coordinación de versiones|Room → 2]].

```kotlin
// Los plugins dicen QUÉ tipo de proyecto es y qué "herramientas extra" se usan al compilar
plugins {
    // Esto es una app Android (no una librería)
    alias(libs.plugins.android.application)
    // KSP: genera el código de Room a partir de las anotaciones (@Entity, @Dao, @Database).
    // Sin él, al ejecutar sale "AppDatabase_Impl does not exist"
    alias(libs.plugins.ksp)
}

android {
    // Paquete donde se genera la clase R (R.string.x, R.id.x...) y el binding
    namespace = "es.iessaladillo.pedrojoya.stockkeeper"
    // Versión de Android con la que se compila
    compileSdk = 37

    defaultConfig {
        // El "DNI" de la app en el móvil y en la Play Store: dos apps no pueden tener el mismo
        applicationId = "es.iessaladillo.pedrojoya.stockkeeper"
        // Versión mínima de Android en la que se puede instalar
        minSdk = 27
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"
    }

    buildFeatures {
        // Genera MainActivityBinding y MainItemBinding a partir de los layouts:
        // así accedemos a las vistas con binding.btnSave en vez de findViewById
        viewBinding = true
    }
}

// La "lista de la compra": cada línea es una librería que la app necesita
dependencies {
    implementation(libs.androidx.core.ktx)
    // AppCompatActivity
    implementation(libs.androidx.appcompat)
    // Componentes Material: MaterialToolbar, MaterialCardView, Snackbar, diálogos...
    implementation(libs.material)
    // by viewModels { }
    implementation(libs.androidx.activity.ktx)
    // ViewModel y viewModelScope
    implementation(libs.androidx.lifecycle.viewmodel.ktx)
    // lifecycleScope y repeatOnLifecycle
    implementation(libs.androidx.lifecycle.runtime.ktx)
    // RecyclerView y ListAdapter
    implementation(libs.androidx.recyclerview)
    // Room 3: runtime (las clases que usas) + procesador (KSP, escribe el código por ti)
    // + driver de SQLite (el "motor" que habla con el archivo .db)
    implementation(libs.androidx.room.runtime)
    // ⚠️ ksp(...), NO implementation(...): el compilador de Room se usa al compilar, no dentro de la app
    ksp(libs.androidx.room.compiler)
    implementation(libs.androidx.sqlite.bundled)
}
```

Pulsa **Sync Now** ahora, al principio: es lo que más tarda.

> [!success] ✅ Comprueba
> La sincronización termina sin errores y la app vacía se ejecuta. Si sale `AppDatabase_Impl does not exist` más adelante, revisa aquí el plugin `ksp` y el `ksp(libs.androidx.room.compiler)`.

### Paso 3 · Recursos y textos en dos idiomas (15 min)

**Qué son los recursos:** todo lo que **no es código** y la app necesita: el tema, los colores, las medidas, los textos, los iconos y el menú. Viven en `res/`, y por cada uno Android genera un número en la clase `R`.

**Cómo se usan desde otros archivos:**
- Desde un XML (*layout*, menú, manifiesto), con `@tipo/nombre`: `@string/main_btnSave`, `@dimen/main_padding`, `@drawable/ic_save`.
- Desde Kotlin, con `R.tipo.nombre`: `R.string.main_btnSave`, `R.color.priority_high`. Es **solo un número** (un id): para tener el texto o el color de verdad hay que pedirlo (`getString()`, `ContextCompat.getColor()`).

Se escriben **antes que los *layouts*** porque los *layouts* los usan: si escribes el *layout* primero, todo sale en rojo.

> [!example] 🧠 Analogía · El armario de material
> Los recursos son **el armario del material de la tienda**: en un cajón los colores de pintura (`colors.xml`), en otro las medidas estándar (`dimens.xml`), en otro los carteles con los textos (`strings.xml`) y en otro los iconos (`drawable/`). El código nunca escribe «#E53935» ni «Guardar» a mano: dice «trae del armario el cartel `main_btnSave`» (`R.string.main_btnSave`).
>
> ¿Por qué tanto lío? Porque si mañana cambias de color o de idioma, **solo cambias el armario**, no buscas por todo el código. Y para el multiidioma es imprescindible: es como tener **el mismo cartel impreso en dos idiomas** y que Android coja el del idioma del cliente.

#### `values/themes.xml`

**Qué es:** el **tema**: el estilo general de todas las vistas (colores, tipografía, forma de los botones). Ver [[03 - Recursos#12. Recursos de tema|Recursos → 12]].
**Se relaciona con:** ➡️ lo usa el manifiesto (`android:theme="@style/Theme.App"`, paso 6). Como es `NoActionBar`, la barra superior la pones tú en `main_activity.xml` (paso 4) con una `MaterialToolbar` ([[12 - App bar#2. MaterialToolbar|App bar → 2]]).

> [!example] 🧠 Analogía
> El tema es **el uniforme de la tienda**: decides una vez de qué color es y todos los empleados (las vistas) salen vestidos igual sin tener que decírselo uno a uno.

```xml
<resources>
    <!-- El tema de toda la app. parent = heredamos el tema Material 3, que se adapta
         solo al modo claro y al oscuro (DayNight).
         NoActionBar: SIN la barra que pone Android por defecto, porque la barra superior
         la ponemos nosotros en el layout (MaterialToolbar), con su icono de filtro.
         El nombre Theme.App es el que pide el manifiesto en android:theme -->
    <style name="Theme.App" parent="Theme.Material3.DayNight.NoActionBar" />
</resources>
```

#### Iconos (`drawable/ic_*.xml`)

**Qué son:** dibujos vectoriales (XML que describe líneas y formas, así se ven nítidos a cualquier tamaño). Se crean con *File → New → Vector Asset → Clip Art*, que funciona **sin internet**. Ver [[03 - Recursos#3. Recursos drawable de iconos vectoriales|Recursos → 3]].
**Se relacionan con:** ➡️ cada uno lo usa un archivo distinto:

| Clip Art | Archivo | Lo usa |
| --- | --- | --- |
| `inventory_2` | `ic_inventory.xml` | La caja de la barra (`navigationIcon` de `main_activity.xml`) |
| `edit` | `ic_edit.xml` | El lápiz del cuadro de texto (`startIconDrawable`) |
| `save` | `ic_save.xml` | El botón Guardar (`app:icon`) |
| `warehouse` | `ic_warehouse.xml` | La imagen de la *emptyview* |
| `filter_alt` | `ic_filter.xml` | El ítem de `main_menu.xml` |
| `delete` | `ic_delete.xml` | La fila en stock (`main_item.xml` y `MainAdapter`) |
| `delete_forever` | `ic_delete_forever.xml` | La fila descatalogada (`MainAdapter`) |

#### `values/colors.xml`

**Qué es:** los colores con nombre. Uno por prioridad (req. 4) y el gris de los descatalogados. Ver [[03 - Recursos#9. Recursos de color|Recursos → 9]].
**Se relaciona con:** ➡️ `ProductPriorityUi.kt` (paso 7) elige `R.color.priority_low/medium/high` según la prioridad, y `MainAdapter` (paso 8) usa `R.color.priority_discontinued`. `MainActivity` y `MainAdapter` los convierten en color real con `ContextCompat.getColor()`.

> [!example] 🧠 Analogía
> Son **botes de pintura con etiqueta**. En el código dices «el bote `priority_high`», nunca «#E53935»: si un día el rojo no te gusta, cambias el bote y se repinta toda la app.

```xml
<resources>
    <!-- Este ya lo crea Android Studio para el fondo del icono de la app -->
    <color name="ic_launcher_background">#6750A4</color>
    <!-- Req. 4: Verde/Baja, Amarillo/Media, Rojo/Alta.
         Formato #RRGGBB: cuánto rojo, verde y azul, de 00 (nada) a FF (todo) -->
    <color name="priority_low">#43A047</color>
    <color name="priority_medium">#FBC02D</color>
    <color name="priority_high">#E53935</color>
    <!-- Cuadrado de los productos descatalogados -->
    <color name="priority_discontinued">#9E9E9E</color>
</resources>
```

#### `values/dimens.xml`

**Qué es:** las medidas con nombre (márgenes, tamaños). Ver [[03 - Recursos#10. Recursos de dimensión|Recursos → 10]].
**Se relaciona con:** ➡️ solo los usan los dos *layouts* del paso 4 (`@dimen/…`). El prefijo `main_` dice a qué *layout* pertenecen, como en Tasks.

> [!example] 🧠 Analogía
> Es **la regla del carpintero**: «el margen de la tienda es de 16». Todos miden con la misma regla y la tienda queda alineada.

```xml
<resources>
    <!-- dp = "píxel independiente de la densidad": 16dp miden lo mismo en un móvil
         barato que en uno con pantalla de mucha resolución. Prefijo main_ = de main_activity -->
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

#### `values/strings.xml` (inglés, el idioma por defecto)

**Qué es:** todos los textos que se ven en la app. La carpeta `values/` (sin sufijo) es el idioma **por defecto**: el que se usa si el móvil está en un idioma que no tienes traducido.
**Se relaciona con:**
- ➡️ Los *layouts* (`android:text="@string/…"`, `android:hint`), el menú (`android:title`) y el manifiesto (`android:label="@string/app_name"`).
- ➡️ En Kotlin: `MainActivity` (diálogo y contador), `MainAdapter` (texto de la fila), `MainViewModel` (Snackbar: manda los ids `R.string.…` y la actividad los convierte en texto) y `ProductPriorityUi.kt` (Baja/Media/Alta).
- ↔️ `values-es/strings.xml` tiene **las mismas claves** (`name`) con el texto en español.

> [!abstract] 🆕 Cadenas con huecos y plurales
> - **Huecos** (`%1$s`, `%2$s`): un texto con sitios para rellenar. `%1` es «el primer dato que me pases», `$s` que es un texto y `$d` que es un número entero. Se rellenan con `getString(R.string.x, dato1, dato2)`. Ver [[03 - Recursos#6. Recursos de cadena con parámetros|Recursos → 6]].
> - **Plurales** (`<plurals>`, req. 1): guardan una frase para `one` y otra para `other`, y `resources.getQuantityString(R.plurals.main_items, n, n)` elige la buena. Se pasa `n` **dos veces**: la primera para elegir la frase y la segunda para rellenar el `%1$d`. `getQuantityString()` no está en `Activity`: se llama sobre `resources`. Ver [[03 - Recursos#7. Recursos de plural|Recursos → 7]].
>
> 🧠 **Analogía:** el plural es como el camarero que pregunta «¿cuántos sois?» (primer `n`) para elegir entre la mesa «para **1** persona» o la mesa «para **N** personas», y luego escribe el número en la reserva (segundo `n`). Con `getString()` normal tendrías que hacer tú el `if (n == 1)`, y en otros idiomas las reglas del plural cambian.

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
    <!-- %1$d = número de productos mostrados.
         %1 = "el primer dato que me pases"; $d = "es un número entero" ($s sería un texto).
         Es como un formulario con un hueco: "___ items", y getQuantityString rellena el hueco -->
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

#### `values-es/strings.xml` (español)

**Qué es:** los mismos textos traducidos. Se crea con clic derecho en `res` → *New → Android Resource File*, nombre `strings`, tipo *Values* y *Locale* → `es` (o creando a mano la carpeta `values-es`).
**Se relaciona con:** ↔️ `values/strings.xml`: Android coge cada clave de aquí si el móvil está en español y, si no la encuentra, la coge de `values/`. El código y los *layouts* **no cambian nada**: siguen pidiendo `R.string.main_btnSave`, y es Android quien elige la carpeta.

> [!abstract] 🆕 Multiidioma (req. 15)
> Android busca cada texto en la carpeta que coincide con el idioma del móvil (`values-es/` para español) y, si no la hay, usa `values/`. Por eso `values/` debe tener **todas** las claves: si falta una en `values-es/` sale en inglés, pero si falta en `values/` la app se cierra en un móvil en francés.
>
> - El nombre de la app solo está en `values/`: como no hay versión en español, se usa ese en los dos idiomas.
> - La regla de oro es que **ningún texto visible se escribe en el código**: ni en el *layout* (`android:text="@string/…"`) ni en Kotlin (`getString(R.string.…)`). El Snackbar lo pide el ViewModel, pero solo manda los ids (`R.string.main_product_deleted`): el texto lo saca la actividad, que ya es un contexto. Así el ViewModel no necesita el `Application`.
> - Para probar el español sin cambiar el idioma del móvil entero: *Ajustes → Sistema → Idiomas → Idiomas de las aplicaciones → StockKeeper*.
>
> Ver [[17 - Cambio de configuración#3. Recursos específicos para configuraciones|Cambio de configuración → 3. Recursos específicos para configuraciones]] (los sufijos como `-es` se llaman *calificadores*) y [[03.1 - Ejercicios 3 Recursos]].

> [!example] 🧠 Analogía
> Es **el mismo cartel impreso en otro idioma**, colgado en la misma percha (la misma clave). El dependiente no elige: Android mira el idioma del cliente y descuelga el cartel que toca.

```xml
<resources>
    <!-- Las MISMAS claves (name) que values/strings.xml, con el texto en español.
         app_name no está: al no encontrarlo aquí, Android usa el de values/ -->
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

#### `menu/main_menu.xml`

**Qué es:** las opciones de la barra superior. Aquí solo hay una: el filtro (req. 14). Ver [[13 - Menús#1. Recursos de menú|Menús → 1]] y [[13 - Menús#2. Atributos para ítems de menú de una app bar|2]].
**Se relaciona con:**
- ⬅️ usa `ic_filter.xml` (el icono) y `main_mnuFilter` de `strings.xml` (el texto). Por eso se escribe después de ellos.
- ➡️ lo «pega» en la barra el `app:menu="@menu/main_menu"` de `main_activity.xml`.
- ➡️ su id, `R.id.mnuFilter`, es el que compara `onMenuItemClick()` de `MainActivity` para saber qué se ha pulsado.

> [!example] 🧠 Analogía
> Es **el botón del panel de la puerta**: el menú solo dice qué botón hay y qué dibujo lleva. Qué pasa al pulsarlo lo decide la actividad (y, en realidad, el ViewModel).

```xml
<?xml version="1.0" encoding="utf-8"?>
<menu xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto">

    <!-- Cada <item> es una opción del menú de la barra superior.
         id: para saber en Kotlin cuál se ha pulsado (R.id.mnuFilter)
         icon: el embudo que se ve; title: el texto que lee el lector de pantalla
         always: siempre como icono en la barra, nunca escondido en los tres puntos (overflow) -->
    <item
        android:id="@+id/mnuFilter"
        android:icon="@drawable/ic_filter"
        android:title="@string/main_mnuFilter"
        app:showAsAction="always" />
</menu>
```

> [!success] ✅ Comprueba
> *Build → Make Project* compila. En `strings.xml`, *Open editor* muestra las dos columnas (por defecto y `es`) sin huecos en rojo.

### Paso 4 · Los layouts (20 min)

**Qué son:** los XML que dicen **qué vistas hay y cómo se colocan**. Hay dos: el de la pantalla entera y el de **una** fila de la lista.

**Cómo se conectan con el código:** con `viewBinding = true` (paso 2), Android genera **una clase por *layout*** con una propiedad por cada vista que tenga `android:id`. Pasando el nombre del archivo a *PascalCase* y añadiendo `Binding`:
- `main_activity.xml` → `MainActivityBinding` → lo usa `MainActivity` (`binding.btnSave`, `binding.lstProducts`…).
- `main_item.xml` → `MainItemBinding` → lo usa el `ViewHolder` de `MainAdapter` (`binding.lblName`…).

Un id como `@+id/btnSave` se convierte en `binding.btnSave`. **Las vistas sin id no salen en el binding**: solo pon id a las que vayas a tocar desde Kotlin.

> [!example] 🧠 Analogía · Estanterías, cajas y folios
> - Un **`LinearLayout`** es **una estantería**: coloca sus hijos uno detrás de otro, en vertical (baldas apiladas) o en horizontal (cajas en fila). La pantalla entera es una estantería vertical: barra → panel de alta → cabecera → lista.
> - **`layout_weight`** es **repartir una pizza**: después de colocar lo que tiene tamaño fijo, el espacio que sobra se reparte según los pesos. Tarjeta con peso 1 y botón con peso 1 = mitad y mitad. Se pone `layout_width="0dp"` para decir «no midas tú, que te lo doy yo con el peso».
> - Un **`FrameLayout`** es **un montón de folios transparentes**: los hijos se dibujan uno *encima* de otro en el mismo sitio. Por eso la lista y la *emptyview* van dentro: ocupan el mismo hueco y se enseña una u otra.
> - `wrap_content` = «tan grande como lo que llevo dentro» (una bolsa que se ajusta). `match_parent` = «tan grande como mi padre» (llenar el cajón entero).
> - El **binding** es **el plano de la tienda con el nombre de cada mueble**: desde Kotlin no buscas el botón por la tienda (`findViewById`), lo llamas por su nombre en el plano.
>
> Truco para el examen: **dibuja el boceto con cajas** y escribe al lado de cada caja si es vertical u horizontal. Luego cada caja es un `LinearLayout`.

#### `layout/main_activity.xml`

**Qué es:** la pantalla entera. De arriba abajo:

```text
LinearLayout vertical (llRoot)
├── MaterialToolbar (toolbar)            ← caja · título · filtro
├── LinearLayout vertical (llAddZone)    ← panel de alta (req. 3)
│   ├── TextInputLayout (tilName) > TextInputEditText (txtName)
│   └── LinearLayout horizontal
│       ├── MaterialCardView (cardPriority) ← PRIORIDAD / Media + cuadrado (viewPriorityColor)
│       └── MaterialButton (btnSave)
├── LinearLayout horizontal              ← INVENTARIO RECIENTE · lblCount
└── FrameLayout (peso 1)
    ├── RecyclerView (lstProducts)
    └── LinearLayout (llEmpty)           ← emptyview, encima de la lista
```

**Se relaciona con:**
- ⬅️ usa `main_menu.xml`, los iconos, `dimens.xml` y `strings.xml` del paso 3.
- ➡️ `MainActivity` lo infla con `MainActivityBinding.inflate()` y toca estas vistas:

| Id | Qué hace `MainActivity` con ella |
| --- | --- |
| `toolbar` | `setOnMenuItemClickListener` → filtro |
| `txtName` | `doAfterTextChanged`, `setOnEditorActionListener` (Done) y `setText` en `render()` |
| `cardPriority` | `setOnClickListener` → siguiente prioridad |
| `lblPriority`, `viewPriorityColor` | Texto y color de la prioridad en `render()` |
| `btnSave` | `setOnClickListener` → guardar; `isEnabled` en `render()` |
| `lblCount` | El contador en `render()` |
| `lstProducts` | `setupList()`: *layout manager*, separador y adaptador |
| `llEmpty` | `visibility` en `render()` |

> [!abstract] 🆕 La tarjeta de prioridad como botón (req. 3 y 4)
> El boceto pone un texto, un valor y un cuadrado de color dentro de un recuadro pulsable. Un `MaterialButton` no admite eso, así que se usa una `MaterialCardView` (es un `FrameLayout`, ver [[09 - ViewGroups básicos#1. FrameLayout|ViewGroups → 1]]) con `clickable="true"` y `focusable="true"` y un `LinearLayout` dentro. Desde código se le pone un `setOnClickListener` como a cualquier vista. Ver [[11 - Cards y FABs#1. MaterialCardView]].

```xml
<?xml version="1.0" encoding="utf-8"?>
<!-- La "estantería" principal: vertical, de arriba abajo -> barra, panel de alta, cabecera, lista.
     fitsSystemWindows: deja hueco para la barra de estado y la de navegación (edge to edge),
     para que la barra superior no quede debajo del reloj y la batería -->
<LinearLayout xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:id="@+id/llRoot"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:fitsSystemWindows="true"
    android:orientation="vertical">

    <!-- Barra superior. Como el tema es NoActionBar, la barra la ponemos nosotros aquí.
         navigationIcon: la caja del boceto, a la izquierda
         menu: "pega" el main_menu.xml (el embudo de filtro, a la derecha)
         minHeight="?attr/actionBarSize": la altura estándar de una barra de Android -->
    <com.google.android.material.appbar.MaterialToolbar
        android:id="@+id/toolbar"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:minHeight="?attr/actionBarSize"
        app:menu="@menu/main_menu"
        app:navigationIcon="@drawable/ic_inventory"
        app:title="@string/app_name" />

    <!-- Req. 3: panel de alta, siempre visible (va FUERA de la lista, así no se va con el scroll).
         Estantería vertical: arriba el cuadro de texto, abajo la fila tarjeta + botón -->
    <LinearLayout
        android:id="@+id/llAddZone"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:orientation="vertical"
        android:padding="@dimen/main_padding">

        <!-- TextInputLayout es el "marco" (borde, texto de ayuda flotante y el lápiz);
             el TextInputEditText de dentro es donde de verdad se escribe.
             hint: el texto gris que sube arriba al empezar a escribir
             startIconDrawable: el lápiz del boceto, a la izquierda -->
        <com.google.android.material.textfield.TextInputLayout
            android:id="@+id/tilName"
            style="@style/Widget.Material3.TextInputLayout.OutlinedBox"
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:hint="@string/main_tilName"
            app:startIconDrawable="@drawable/ic_edit">

            <!-- Req. 6: actionDone, el botón personalizable del teclado es "hecho" (✓).
                 Ojo: esto solo CAMBIA EL DIBUJO de la tecla; que guarde lo hace
                 el setOnEditorActionListener de la actividad.
                 textCapSentences: la primera letra sale en mayúscula -->
            <com.google.android.material.textfield.TextInputEditText
                android:id="@+id/txtName"
                android:layout_width="match_parent"
                android:layout_height="wrap_content"
                android:imeOptions="actionDone"
                android:inputType="textCapSentences" />
        </com.google.android.material.textfield.TextInputLayout>

        <!-- Fila horizontal: tarjeta de prioridad (izquierda) + botón Guardar (derecha),
             cada uno con layout_weight="1" -> se reparten el ancho a medias -->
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

                <!-- Dentro de la tarjeta: textos a la izquierda y cuadrado de color a la derecha.
                     gravity="center_vertical": centra los hijos en altura -->
                <LinearLayout
                    android:layout_width="match_parent"
                    android:layout_height="wrap_content"
                    android:gravity="center_vertical"
                    android:orientation="horizontal"
                    android:padding="@dimen/main_card_padding">

                    <!-- Peso 1: los textos se quedan con todo el ancho que deja libre el cuadrado,
                         y así el cuadrado queda pegado a la derecha -->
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

                        <!-- Sin android:text: el texto ("Media", "Alta"...) lo pone render() desde el estado -->
                        <TextView
                            android:id="@+id/lblPriority"
                            android:layout_width="wrap_content"
                            android:layout_height="wrap_content"
                            android:textAppearance="@style/TextAppearance.Material3.TitleMedium" />
                    </LinearLayout>

                    <!-- Una View "pelada" es un rectángulo vacío: le damos tamaño fijo
                         y desde Kotlin la pintamos con setBackgroundColor() -->
                    <View
                        android:id="@+id/viewPriorityColor"
                        android:layout_width="@dimen/main_priority_size"
                        android:layout_height="@dimen/main_priority_size" />
                </LinearLayout>
            </com.google.android.material.card.MaterialCardView>

            <!-- Botón Guardar con el disquete (app:icon).
                 height="match_parent": se estira hasta la altura de la tarjeta.
                 insetTop/insetBottom="0dp": quita el margen invisible que Material pone
                 arriba y abajo de los botones, para que mida exactamente lo mismo -->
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

    <!-- Cabecera de la lista con el indicador del número de productos (req. 1).
         "INVENTARIO RECIENTE" con peso 1 empuja el contador a la derecha -->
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

    <!-- La lista y su emptyview ocupan el mismo sitio (folios uno encima de otro).
         height="0dp" + weight="1": "quédate con TODO lo que sobra de la pantalla
         después de la barra, el panel y la cabecera" -->
    <FrameLayout
        android:layout_width="match_parent"
        android:layout_height="0dp"
        android:layout_weight="1">

        <androidx.recyclerview.widget.RecyclerView
            android:id="@+id/lstProducts"
            android:layout_width="match_parent"
            android:layout_height="match_parent" />

        <!-- Req. 2: emptyview con imagen y mensaje alusivos al almacén vacío.
             Va DESPUÉS de la lista, así que se dibuja encima de ella.
             layout_gravity="center": se coloca en el centro del FrameLayout.
             Si se ve o no lo decide render() con visibility (VISIBLE / GONE) -->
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

> [!warning] ⚠️ Trampa que pasó al probarlo
> Si la tarjeta tiene `layout_height="match_parent"` en una fila `wrap_content`, toma la altura del botón y su texto sale cortado. Al revés funciona: la tarjeta mide lo suyo (`wrap_content`) y el botón se estira (`match_parent`, con `insetTop`/`insetBottom` a `0dp` para que mida exactamente lo mismo; ver [[05 - Vistas básicas II#5. MaterialButtonToggleGroup|Vistas básicas II → 5]]).

#### `layout/main_item.xml`

**Qué es:** el molde de **una sola fila** de la lista (req. 8): cuadrado de color · nombre y estado · icono de borrar. Ver [[20 - Listas#2. Definición de un layout para los elementos de la lista|Listas → 2]].
**Se relaciona con:**
- ⬅️ usa `dimens.xml`, `ic_delete.xml` y `strings.xml`.
- ➡️ `MainAdapter` lo infla con `MainItemBinding.inflate()` una vez por cada fila visible, y su `bind()` rellena `viewPriority`, `lblName`, `lblStatus` e `imgDelete` con los datos de cada producto. Al `imgDelete` le pone el clic el `init` del `ViewHolder`: cualquier vista admite `setOnClickListener` ([[04 - Vistas básicas I#4. ImageView|Vistas básicas I → 4]]).

> [!example] 🧠 Analogía
> Es **el molde de la etiqueta** del escaparate: todas las etiquetas tienen los mismos huecos (color, nombre, estado, papelera) y el adaptador escribe en cada una los datos de su producto.

```xml
<?xml version="1.0" encoding="utf-8"?>
<!-- El "molde" de UNA fila. El adaptador lo infla una vez por cada fila visible
     y después lo rellena con los datos de cada producto en bind().
     height="wrap_content": cada fila mide lo que su contenido (con match_parent
     cada fila ocuparía la pantalla entera) -->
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

    <!-- Los dos textos uno encima de otro; peso 1 = ocupan el hueco del centro
         y empujan el icono de borrar al borde derecho -->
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

    <!-- Un solo icono pulsable: descataloga si está en stock y borra si está descatalogado.
         El padding agranda la zona que se puede tocar sin agrandar el dibujo
         (como un timbre pequeño con una placa grande alrededor).
         src y contentDescription cambian desde bind() según el estado -->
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

### Paso 5 · La capa de datos con Room (15 min)

**Qué es Room:** la librería que guarda los datos en una base de datos **SQLite** dentro del móvil (req. 17), sin que tengas que escribir el código de conexión. Tú escribes cuatro archivos con anotaciones y KSP genera el resto. Todo va en el paquete `data`. Es la parte que más se olvida: practícala hasta que salga sin mirar.

**Cómo se encadenan los cuatro archivos:**
1. `ProductPriority.kt`: los tres valores de la prioridad. No lo usa Room directamente (se guarda su nombre), sino el estado, el adaptador y `ProductPriorityUi.kt`.
2. `Product.kt` → la **tabla**.
3. `ProductDao.kt` → las **operaciones** sobre esa tabla (usa `Product`).
4. `AppDatabase.kt` → la **base de datos**: dice qué tablas tiene (`Product`) y da acceso al Dao (`ProductDao`).

Después, en el paso 6, `App.kt` construye la `AppDatabase` y el repositorio usa su Dao.

> [!example] 🧠 Analogía · El almacén y su mozo
> - La **base de datos** (`AppDatabase`) son **las estanterías**: lo que se guarda ahí sigue ahí aunque cierres la app o apagues el móvil.
> - La **entidad** (`Product` con `@Entity`) es **el modelo de ficha** pegada en cada caja: dice qué casillas tiene (nombre, prioridad, estado, fecha). Room convierte esa ficha en una **tabla**: cada propiedad es una columna y cada producto es una fila.
> - El **Dao** (`ProductDao`) es **el mozo de almacén**: tú no subes a las estanterías, le dices «guarda esta caja», «tira esta», «dame todas». Tú solo escribes *qué* le pides (una función con una anotación) y Room/KSP le enseña *cómo* hacerlo.
> - **`suspend`** = «esto tarda, espérame sin bloquear la tienda»: el mozo tiene que ir al fondo del almacén, y mientras tanto el dependiente sigue atendiendo (la pantalla no se congela).
> - **`Flow`** = **una suscripción**: no es «dame la lista una vez», sino «avísame **cada vez** que cambie algo en las estanterías». Es como seguir a alguien en redes: cada publicación nueva te llega sola.

#### `data/ProductPriority.kt`

**Qué es:** un `enum` con las tres prioridades y la función `next()`, que da la siguiente de forma cíclica (req. 4). Igual que `TaskCategory` de Tasks ([[07 - POO II#Enumeraciones|Kotlin 7 → Enumeraciones]]).
**Se relaciona con:** ➡️ `MainState` guarda la prioridad elegida; `MainViewModel` llama a `next()` y guarda `priority.name` en `Product`; `MainAdapter` la recupera con `valueOf()`; `ProductPriorityUi.kt` le añade color y texto.

> [!example] 🧠 Analogía
> Es **un semáforo**: solo tiene tres luces posibles y después de la última vuelve a la primera. Nunca puede estar en «morado» (con un `String` sí podría pasar un texto mal escrito).

```kotlin
package es.iessaladillo.pedrojoya.stockkeeper.data

// Las tres prioridades del enunciado.
// Un enum es una lista CERRADA de valores: la prioridad solo puede ser una de estas tres,
// nunca "Altísima" ni un texto mal escrito (con un String sí podría pasar)
enum class ProductPriority {
    // Cada valor tiene un ordinal (su posición): LOW = 0, MEDIUM = 1, HIGH = 2.
    // El ; es obligatorio porque después del listado vienen funciones
    LOW, MEDIUM, HIGH;

    // La prioridad siguiente; después de HIGH se vuelve a LOW (req. 4: cambia cíclicamente).
    // values() = el array [LOW, MEDIUM, HIGH]; values().size = 3.
    // % (resto) hace de "reloj": igual que después de las 12 vienen las 1, después del 2 viene el 0.
    //   LOW    -> (0 + 1) % 3 = 1 -> MEDIUM
    //   MEDIUM -> (1 + 1) % 3 = 2 -> HIGH
    //   HIGH   -> (2 + 1) % 3 = 0 -> LOW   <- aquí está la vuelta
    fun next(): ProductPriority = values()[(ordinal + 1) % values().size]
}
```

#### `data/Product.kt`

**Qué es:** la **entidad**: la clase que Room convierte en la tabla `products` (req. 7). Ver [[23 - Room#5. Entidades|Room → 5]].

> [!abstract] 🆕 Guardar prioridad, estado y fecha solo con lo dado
> Los apuntes de Room no explican cómo guardar un `enum` ni una fecha, así que se guardan con tipos básicos:
> - **Prioridad** → su nombre (`"HIGH"`), con `priority.name`; al leerla, `ProductPriority.valueOf(product.priority)` la vuelve a convertir en el `enum`. Ver [[07 - POO II#Enumeraciones|Kotlin 7 → Enumeraciones]].
> - **Estado** → `isDiscontinued: Boolean`. `false` = «En stock», que es el valor por defecto (req. 7).
> - **Fecha** → un `String` **ya formateado** («23/11/2026 17:06:51»), creado con `LocalDateTime.now().format(…)` en el ViewModel. Así la fila solo tiene que mostrarlo. Ver [[Programación basica/Tema 10/Fechas#11. Clase LocalDateTime|Fechas → 11]] y [[Programación basica/Tema 10/Fechas#12. Clase DateTimeFormatter|Fechas → 12]].
>
> La lista se ordena por `id` (no por fecha), así que guardar la fecha como texto no estorba.

**Se relaciona con:**
- ➡️ `ProductDao` la usa en todas sus funciones; `AppDatabase` la lista en `entities`.
- ➡️ Sube por todas las capas: el repositorio la pasa, `MainState` guarda la lista, `MainUiEvent.ConfirmDelete` la lleva y `MainAdapter` la pinta.
- Los nombres de `@ColumnInfo` son los que se escriben en las `@Query` del Dao.

> [!example] 🧠 Analogía
> Es **el modelo de ficha** de cada caja: casillas fijas (nombre, prioridad, estado, fecha) y un número de matrícula (`id`) que pone el almacén al recibirla.

```kotlin
package es.iessaladillo.pedrojoya.stockkeeper.data

import androidx.room3.ColumnInfo
import androidx.room3.Entity
import androidx.room3.PrimaryKey

// Entidad: Room crea la tabla "products" con un campo por propiedad (req. 7).
// @Entity es una "etiqueta" que KSP lee para escribir el CREATE TABLE por ti.
// data class: Kotlin le da gratis equals() (comparar por contenido), toString() y copy(),
// que usaremos para "descatalogar" creando una copia con dos campos cambiados
@Entity(tableName = "products")
data class Product(
    // Clave primaria = la matrícula de cada fila: no se repite nunca.
    // Autogenerada: al insertar se pasa 0 y Room le da el siguiente id (1, 2, 3...)
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id")
    val id: Long = 0,
    // @ColumnInfo(name = ...): nombre de la columna en SQL. En las @Query se usa ESTE nombre
    @ColumnInfo(name = "name")
    val name: String,
    // Nombre de la prioridad ("LOW", "MEDIUM" o "HIGH"): se recupera con ProductPriority.valueOf()
    @ColumnInfo(name = "priority")
    val priority: String,
    // Estado: false = "En stock" (por defecto), true = "Descatalogado".
    // Como tiene valor por defecto, al crear un producto nuevo no hace falta pasarlo
    @ColumnInfo(name = "discontinued")
    val isDiscontinued: Boolean = false,
    // Fecha y hora ya formateadas; al descatalogarlo pasa a ser la del cambio (req. 10)
    @ColumnInfo(name = "date")
    val date: String,
)
```

#### `data/ProductDao.kt`

**Qué es:** la *interface* con las operaciones sobre la tabla: consultar todo, insertar, actualizar y borrar. Ver [[23 - Room#6. DAOs|Room → 6]]. La regla de siempre ([[23 - Room#6.6 Uso de corrutinas|Room → 6.6]]): lo que devuelve `Flow` va **sin** `suspend`; el resto, **con** `suspend`.
**Se relaciona con:**
- ⬅️ usa `Product` (parámetros y resultado) y el nombre de tabla y columnas de su `@Entity`/`@ColumnInfo`.
- ➡️ `AppDatabase` lo ofrece con `abstract val productDao`, y `DefaultRepository` llama a sus cuatro funciones.

> [!example] 🧠 Analogía
> Es **la lista de encargos que sabe hacer el mozo**: «dame todas las cajas, de la más nueva a la más vieja», «guarda esta», «cámbiale la ficha a esta», «tira esta». Tú escribes la lista; KSP le enseña a hacerlos.

```kotlin
package es.iessaladillo.pedrojoya.stockkeeper.data

import androidx.room3.Dao
import androidx.room3.Delete
import androidx.room3.Insert
import androidx.room3.OnConflictStrategy
import androidx.room3.Query
import androidx.room3.Update
import kotlinx.coroutines.flow.Flow

// El "mozo de almacén". Es una INTERFACE: tú solo escribes qué operaciones hay
// y KSP genera la clase ProductDao_Impl con el SQL de verdad
@Dao
interface ProductDao {

    // Flow (sin suspend): Room vuelve a emitir la lista cada vez que cambia la tabla.
    // No hace falta suspend porque la función no espera nada: devuelve al momento
    // la "suscripción", y los datos van llegando después por ella.
    // SELECT * = todas las columnas; ORDER BY id DESC = de mayor a menor id,
    // es decir, los últimos registrados arriba ("Inventario reciente")
    @Query("SELECT * FROM products ORDER BY id DESC")
    fun queryAllProducts(): Flow<List<Product>>

    // suspend: escribir en disco tarda; se hace sin congelar la pantalla.
    // REPLACE: si ya existe una fila con el mismo id, la sustituye en vez de dar error.
    // Lo necesitamos para deshacer: se vuelve a insertar el producto con su mismo id.
    // Devuelve el id que se le ha dado (no lo usamos, pero es lo que devuelve @Insert)
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertProduct(product: Product): Long

    // Actualiza el registro con la misma clave primaria (busca por id y sobrescribe
    // el resto de columnas). Devuelve cuántas filas ha cambiado
    @Update
    suspend fun updateProduct(product: Product): Int

    // Borra la fila con ese id. Devuelve cuántas filas ha borrado
    @Delete
    suspend fun deleteProduct(product: Product): Int
}
```

#### `data/AppDatabase.kt`

**Qué es:** la clase que representa la base de datos entera. Tal cual la de [[23 - Room#7.1 Anotación @Database|Room → 7.1]].
**Se relaciona con:**
- ⬅️ usa `Product` (en `entities`) y `ProductDao` (la propiedad abstracta).
- ➡️ `App.kt` la construye con `Room.databaseBuilder(…)`, y de ella saca el Dao para el repositorio.

> [!example] 🧠 Analogía
> Es **el almacén como edificio**: dice qué estanterías tiene (las tablas) y cuál es la puerta por la que se llama al mozo (`productDao`).

```kotlin
package es.iessaladillo.pedrojoya.stockkeeper.data

import androidx.room3.Database
import androidx.room3.RoomDatabase

// La versión y la lista de entidades (tablas) de la base de datos.
// entities: una entrada por tabla (aquí solo una). version: se sube si cambias la tabla
// cuando la app ya está instalada en móviles de otros (en el examen, siempre 1)
@Database(entities = [Product::class], version = 1)
// abstract: no la instancias tú con AppDatabase(); KSP genera AppDatabase_Impl
// y Room.databaseBuilder() (en App) te da un objeto ya construido
abstract class AppDatabase : RoomDatabase() {
    // Una propiedad abstracta por Dao: Room genera su implementación.
    // Es "la puerta" por la que pides al mozo: db.productDao
    abstract val productDao: ProductDao
}
```

> [!success] ✅ Comprueba
> *Build → Make Project*. Sale el aviso *«Schema export directory was not provided…»*: es solo un aviso y se puede ignorar (ver [[#Comprobación - solo lo que se ha dado]]). Si KSP se queja de una `@Query`, mira que el nombre de la tabla (`products`) y de las columnas sea el del `@ColumnInfo`, no el de la propiedad. Más detalle en [[Guía - Tutorial Tasks paso a paso#5. La capa de datos con Room|la guía de Tasks, paso 5]].

### Paso 6 · Repositorio, App y manifiesto (10 min)

**Qué haces:** conectas la base de datos con el resto de la app. Son la misma copia de Tasks, cambiando `Task` por `Product`:
- `Repository.kt` + `DefaultRepository.kt`: la puerta de la capa de datos. El ViewModel solo verá el `Repository`, nunca el Dao ni Room.
- `App.kt`: crea **una sola** base de datos y **un solo** repositorio para toda la app.
- `AndroidManifest.xml`: le dice a Android que use tu clase `App` y qué actividad abrir.

> [!example] 🧠 Analogía · El encargado y el edificio
> - El **repositorio** es **el encargado**: el jefe de tienda (ViewModel) le dice «añade este producto» y no sabe ni le importa si el encargado lo guarda en Room, en un servidor o en una libreta. Hoy solo pasa el recado al mozo (el Dao), pero si mañana los datos vinieran de internet, **solo cambiarías el encargado**.
> - Por eso hay **dos piezas**: `Repository` (la *interface*) es **el puesto de trabajo** («el encargado debe saber hacer estas 4 cosas») y `DefaultRepository` es **la persona contratada** que lo ocupa.
> - **`App`** es **el edificio**: Android lo construye una sola vez al abrir la app, antes que cualquier pantalla, y vive mientras la app viva. Dentro hay **un único almacén** (la base de datos) y **un único encargado**. Si cada pantalla creara su propia base de datos, sería como tener dos almacenes que no se enteran de lo que hace el otro.
> - **`by lazy`** es **la luz con sensor de movimiento**: no se enciende al construir el edificio, sino la primera vez que alguien entra (la primera vez que se usa `repository`). Y luego ya se queda encendida: no se vuelve a crear.
> - El **manifiesto** es **el cartel de la puerta** que lee Android: «este edificio se llama App y el mostrador está en `ui.MainActivity`».

#### `data/Repository.kt`

**Qué es:** una *interface* con lo que la capa de pantalla puede pedirle a la capa de datos.
**Se relaciona con:** ⬅️ usa `Product`. ➡️ `DefaultRepository` la implementa; `MainViewModel` la recibe por el constructor y solo conoce esto (no sabe que por debajo hay Room); `App` expone su repositorio con este tipo.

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

#### `data/DefaultRepository.kt`

**Qué es:** la implementación del repositorio con Room: cada función pasa el recado al Dao.
**Se relaciona con:** ⬅️ implementa `Repository` y recibe un `ProductDao` por el constructor. ➡️ lo construye `App.kt` con `DefaultRepository(db.productDao)`.

```kotlin
package es.iessaladillo.pedrojoya.stockkeeper.data

import kotlinx.coroutines.flow.Flow

// Implementación con Room: cada método delega en el Dao ("pasa el recado al mozo").
// Recibe el Dao por el constructor en vez de crearlo él: así quien lo construye (App)
// decide qué Dao le da. ": Repository" = "ocupo el puesto de encargado"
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

#### `App.kt` (en el paquete raíz, no en `data`)

**Qué es:** una clase que hereda de `Application`: Android crea **un solo objeto** de ella al arrancar la app, antes que cualquier pantalla. Como en [[23 - Room#7.1 Anotación @Database|Room → 7.1]], con `Room.databaseBuilder(…).build()` y nada más.
**Se relaciona con:**
- ⬅️ construye `AppDatabase` y `DefaultRepository` (con el `productDao` de la base de datos).
- ➡️ el manifiesto la registra con `android:name=".App"`.
- ➡️ `MainActivity` la recoge (`application as App`) y le pasa `app.repository` a la `Factory` de `MainViewModel`.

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
            // El contexto de la app entera (no de una pantalla): vive lo mismo que App
            applicationContext,
            // Qué clase de base de datos construir (::class.java = "la clase", no un objeto)
            AppDatabase::class.java,
            // Nombre del archivo que se crea en el móvil
            "stockkeeper.db"
        ).build()
    }

    // Un único repositorio para toda la app; la factoría del ViewModel lo recoge de aquí
    val repository: Repository by lazy { DefaultRepository(db.productDao) }
}
```

#### `AndroidManifest.xml`

**Qué es:** la ficha que lee Android **antes** de ejecutar nada: qué clase `Application` usar, el icono, el nombre, el tema y qué actividad abrir al pulsar el icono de la app.
**Se relaciona con:** ⬅️ usa `App` (`android:name=".App"`), `MainActivity` (`.ui.MainActivity`), `themes.xml` (`@style/Theme.App`) y `strings.xml` (`@string/app_name`). ⚠️ Lo que se olvida siempre es el `android:name=".App"`.

```xml
<?xml version="1.0" encoding="utf-8"?>
<manifest xmlns:android="http://schemas.android.com/apk/res/android">

    <!-- android:name=".App": el sistema crea un objeto App al iniciar la aplicación.
         Si falta, Android crea un Application normal (sin repository) y la actividad
         revienta al hacer "application as App" -->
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

### Paso 7 · Estado, eventos y ViewModel (20 min)

**Qué haces:** escribes el «cerebro» de la pantalla, en el paquete `ui`. Primero las tres piezas que el ViewModel necesita y después el ViewModel:
- `ProductPriorityUi.kt`: el color y el texto de cada prioridad.
- `MainState.kt`: **cómo debe verse** la pantalla ahora mismo (el estado).
- `MainUiEvent.kt`: los avisos que pasan **una sola vez** (diálogo y Snackbar).
- `MainViewModel.kt`: recibe las acciones del usuario, decide, cambia el estado y habla con el repositorio.

> [!example] 🧠 Analogía · El jefe, su pizarra y su buzón
> - El **ViewModel** es **el jefe de tienda**: recibe los avisos del dependiente («el cliente ha pulsado Guardar») y **decide** qué hacer. Además, sobrevive a los giros de pantalla: si giras el móvil, Android destruye y crea de nuevo la actividad (cambia el dependiente), pero el jefe sigue ahí con todo apuntado.
> - **`MainState`** es **la pizarra** del jefe: dice *cómo tiene que verse la tienda ahora* (qué productos, qué texto en el cuadro, qué prioridad, si hay filtro). El dependiente no recuerda nada: mira la pizarra y coloca el escaparate tal cual (`render()`).
> - **`StateFlow`** es **la pizarra con cámara en directo**: cada vez que el jefe cambia algo, el dependiente lo ve al instante. Y si llega un dependiente nuevo (tras girar), ve la pizarra como está ahora mismo.
> - **`_state` privado y `state` público** = la pizarra está **en el despacho del jefe** (solo él escribe en ella, `MutableStateFlow`) y el dependiente la ve **a través de un cristal** (solo lectura, `StateFlow`). Así nadie más puede tocarla.
> - **`update { it.copy(...) }`** = no se borra la pizarra entera: se hace **una fotocopia cambiando solo una casilla** y se cuelga la fotocopia. Lo demás queda igual.
> - **`Channel` de eventos** es **el buzón de notas**: para cosas que deben pasar **una sola vez** («enseña el diálogo», «saca el Snackbar»). Si eso estuviera en la pizarra, cada vez que el dependiente la mirara (por ejemplo, al girar) volvería a sacar el Snackbar. Una nota del buzón, en cambio, se lee y se tira.

#### `ui/ProductPriorityUi.kt`

**Qué es:** dos **propiedades de extensión** que le añaden a `ProductPriority` su color y su texto, como `TaskCategoryIcons.kt` en Tasks ([[08 - POO III#6. Extension properties|Kotlin 8 → 6]], con un `when`: [[04 - Estructuras básicas#3. `when` con sujeto|Kotlin 4 → 3]]). Va en `ui` y no en `data` porque los colores y los textos son cosa de la pantalla: la capa de datos no debe conocer `R`.
**Se relaciona con:** ⬅️ usa `ProductPriority`, `colors.xml` y `strings.xml`. ➡️ `MainActivity.render()` (la tarjeta) y `MainAdapter.bind()` (cada fila) llaman a `colorResId` y `labelResId`.

> [!example] 🧠 Analogía
> Es **ponerle una pegatina a una caja que no es tuya**: no abres `ProductPriority.kt`, pero desde aquí cada prioridad «tiene» un color y un texto.

```kotlin
package es.iessaladillo.pedrojoya.stockkeeper.ui

import es.iessaladillo.pedrojoya.stockkeeper.R
import es.iessaladillo.pedrojoya.stockkeeper.data.ProductPriority

// El color y el texto de cada prioridad son cosa de la UI: la entidad no sabe nada de recursos.
// El texto es un recurso para que la app sea multiidioma (req. 15).
//
// "Propiedad de extensión": le añadimos a ProductPriority una propiedad nueva SIN tocar
// su archivo, como ponerle una pegatina a una caja que no es tuya. Desde aquí se puede
// escribir priority.colorResId como si fuera parte del enum.
// Devuelve un Int porque R.color.x y R.string.x son NÚMEROS (ids), no el color ni el texto:
// el color de verdad se saca después con ContextCompat.getColor()
//
// when (this): this es la prioridad sobre la que se llama (LOW, MEDIUM o HIGH).
// Como el enum es cerrado, el when cubre todos los casos y no hace falta else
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

#### `ui/MainState.kt`

**Qué es:** una `data class` con todo lo que la actividad necesita para dibujar la pantalla. Ver [[18 - ViewModel#4. Uso de StateFlow para contener el estado de la actividad en el ViewModel|ViewModel → 4]].
**Se relaciona con:** ⬅️ usa `Product` y `ProductPriority`. ➡️ `MainViewModel` lo guarda en un `MutableStateFlow` y lo cambia con `copy()`; `MainActivity.render()` lo lee para pintar.

> [!abstract] 🆕 El filtro sin reconsultar (req. 14)
> El estado guarda **todos** los productos (`allProducts`) y una bandera (`isFilterActive`). La lista que se pinta, `products`, es una **propiedad calculada**: no tiene valor guardado, sino un `get()` que se ejecuta cada vez que alguien la lee. Así:
> - El filtro no hace otra consulta: filtra en memoria lo que ya llegó de Room.
> - Cuando Room emite una lista nueva (por ejemplo, al descatalogar algo), el filtro se aplica solo sobre la lista nueva.
> - El contador usa `products.size` y la *emptyview* `allProducts.isEmpty()`, y cada uno cumple su requisito.
>
> Es lo que el compañero hizo con dos consultas y `switchMap`, y lo que el enunciado dice que no hace falta. Ver [[06 - POO I#7. Propiedades calculadas|Kotlin 6 → 7. Propiedades calculadas]] y [[11 - Colecciones#7. Procesamiento funcional de listas|Kotlin 11 → 7 (`filter`)]].

> [!example] 🧠 Analogía
> `MainState` es **la pizarra**. Y para el filtro: `allProducts` es **todo el almacén** y `products` son **unas gafas** que te pones o te quitas. Con las gafas de filtro puestas solo ves las cajas descatalogadas, pero las demás siguen en la estantería: no has ido a por otra lista al almacén, solo cambias lo que miras. Y si entra una caja nueva, la ves (o no) con las mismas gafas, sin hacer nada más.

```kotlin
package es.iessaladillo.pedrojoya.stockkeeper.ui

import es.iessaladillo.pedrojoya.stockkeeper.data.Product
import es.iessaladillo.pedrojoya.stockkeeper.data.ProductPriority

// Todo lo que la actividad necesita para dibujar la pantalla ("la pizarra").
// data class para poder usar copy(): cambiar una casilla y dejar el resto igual.
// Todas las propiedades llevan valor por defecto: MainState() es la pantalla al arrancar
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
    // se aplica aquí, sobre la lista que ya llegó de Room, a la hora de mostrarla.
    // Va en el CUERPO de la clase (no en el constructor) y con get(): no guarda nada,
    // se calcula cada vez que alguien lee state.products.
    // filter { it.isDiscontinued }: se queda solo con los elementos para los que
    // la condición es true (it = cada producto, uno a uno)
    val products: List<Product>
        get() = if (isFilterActive) {
            allProducts.filter { it.isDiscontinued }
        } else {
            allProducts
        }
}
```

#### `ui/MainUiEvent.kt`

**Qué es:** una `sealed interface` con los dos avisos de un solo uso que el ViewModel manda a la actividad.
**Se relaciona con:** ⬅️ usa `Product`. ➡️ `MainViewModel` los envía por su `Channel` (`_events.send(…)`); `MainActivity.handleEvent()` los recibe y, con un `when`, muestra el diálogo o el Snackbar.

> [!abstract] 🆕 El diálogo también es un evento (req. 11 y 16)
> En Tasks había dos botones y la actividad sabía cuál era cuál. Aquí hay **un** botón y lo que hace depende del estado del producto: eso es lógica, así que la decide el ViewModel. Si hay que preguntar, manda `ConfirmDelete` por el mismo `Channel` que el Snackbar, y la actividad solo dibuja el diálogo. Ver [[18 - ViewModel#6. Envío de mensajes desde el ViewModel a la UI]].

> [!example] 🧠 Analogía
> Son **los dos modelos de nota** que el jefe puede echar al buzón: «pregúntale al cliente si quiere tirar esta caja» y «dile que se ha tirado (y que puede deshacerlo)».

```kotlin
package es.iessaladillo.pedrojoya.stockkeeper.ui

import es.iessaladillo.pedrojoya.stockkeeper.data.Product

// Eventos de un solo uso del ViewModel a la actividad (no son estado): las "notas del buzón".
// sealed = familia cerrada: los únicos tipos de nota que existen son los de este archivo.
// Ventaja: en el when de la actividad, Kotlin sabe que solo hay dos casos y no pide else
sealed interface MainUiEvent {
    // El ViewModel decide que hay que preguntar antes de borrar; la actividad muestra el diálogo.
    // Lleva el producto para que el diálogo diga su nombre y para borrarlo si se acepta
    data class ConfirmDelete(val product: Product) : MainUiEvent

    // Mensaje para el Snackbar. actionText y action son opcionales (? y null por defecto):
    // un Snackbar puede no tener botón. action es una FUNCIÓN guardada en una variable
    // (() -> Unit = "algo que se puede ejecutar y no devuelve nada"): aquí, deshacer.
    // message y actionText son ids de strings.xml (R.string.x es un Int), no el texto:
    // la actividad los convierte en texto, así el ViewModel no necesita un contexto
    data class ShowMessage(
        val message: Int,
        val actionText: Int? = null,
        val action: (() -> Unit)? = null,
    ) : MainUiEvent
}
```

#### `ui/MainViewModel.kt`

**Qué es:** la clase con **toda la lógica** de la pantalla (req. 16). Guarda el estado, recibe cada acción del usuario con una función `onX()`, decide qué hacer y llama al repositorio. Ver [[18 - ViewModel#2. Factoría de viewmodels|factoría]] · [[18 - ViewModel#6. Envío de mensajes desde el ViewModel a la UI|eventos]] · [[22 - Corutinas#5. Coroutine scope|`viewModelScope`]].

**Se relaciona con:**
- ⬅️ usa `Repository` (los datos), `MainState` (el estado), `MainUiEvent` (los avisos), `Product`, `strings.xml` (texto del Snackbar).
- ➡️ `MainActivity` lo obtiene con `by viewModels { MainViewModel.Factory((application as App).repository) }`, recolecta `state` y `events`, y llama a sus funciones desde los *listeners*:

| Función | Quién la llama en `MainActivity` | Qué cambia |
| --- | --- | --- |
| `onNameChanged()` | `doAfterTextChanged` de `txtName` | `state.name` |
| `onPriorityClicked()` | Clic en `cardPriority` | `state.priority` |
| `onToggleFilter()` | `onMenuItemClick()` (filtro) | `state.isFilterActive` |
| `onSaveProduct()` | `btnSave` y la tecla Done | Inserta en Room |
| `onDeleteClicked()` | La lambda del adaptador (icono 🗑) | Actualiza en Room o manda `ConfirmDelete` |
| `onDeleteConfirmed()` | Botón *Eliminar* del diálogo | Borra en Room y manda `ShowMessage` |
| `undoDeleteProduct()` | Nadie directamente: va dentro de la lambda `action` del Snackbar | Reinserta en Room |

Fíjate en que **ninguna función añade ni quita productos de `allProducts` a mano**: el ViewModel cambia la base de datos, Room emite la lista nueva por el `Flow` y el `collect` del `init` la mete en el estado.

> [!example] 🧠 Analogía
> Es **el jefe de tienda**: tiene la pizarra (`_state`), el buzón (`_events`) y el teléfono del encargado (`repository`). La `Factory` es **la agencia de contratación**: Android no sabe contratar a un jefe que necesita un encargado, así que el dependiente (la actividad) busca al encargado en el edificio (`App`) y se lo da a la agencia, que monta al jefe con él.

```kotlin
package es.iessaladillo.pedrojoya.stockkeeper.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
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

// Req. 16: toda la lógica de UI está aquí; la actividad solo avisa de los clics y dibuja.
// Recibe solo el repositorio por el constructor (se lo pasa la factoría de abajo).
// No necesita el Application: los textos del Snackbar los manda como ids (R.string.x)
// y la actividad hace el getString
class MainViewModel(
    private val repository: Repository,
) : ViewModel() {

    // Estado de la pantalla: privado y mutable dentro, de solo lectura fuera.
    // _state = la pizarra del despacho (solo el ViewModel escribe);
    // state  = la misma pizarra vista a través del cristal (la actividad solo lee).
    // MutableStateFlow(MainState()) = la pizarra empieza con los valores por defecto
    private val _state: MutableStateFlow<MainState> = MutableStateFlow(MainState())
    val state: StateFlow<MainState> = _state

    // Eventos de un solo uso (diálogo y Snackbar); BUFFERED guarda los que lleguen sin nadie recolectando
    // (por ejemplo, si llega una nota justo mientras se gira la pantalla, espera en el buzón).
    // receiveAsFlow(): convierte el buzón en un Flow que la actividad puede recolectar con collect
    private val _events = Channel<MainUiEvent>(Channel.BUFFERED)
    val events = _events.receiveAsFlow()

    // Formato del boceto: 24/10/2023 10:42:00
    // dd = día, MM = mes (en MAYÚSCULA: mm serían minutos), yyyy = año,
    // HH = hora de 0 a 23, mm = minutos, ss = segundos
    private val dateFormatter: DateTimeFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss")

    // init se ejecuta una vez, al crear el ViewModel (antes de que la actividad lo use)
    init {
        // Recolecta el Flow de Room: cada cambio en la tabla llega aquí como una lista nueva.
        // viewModelScope.launch: abre una corrutina que vive lo mismo que el ViewModel
        // (si el ViewModel muere, se cancela sola). Hace falta porque collect es suspend:
        // se queda "escuchando" para siempre, y eso no puede hacerse en el hilo principal a pelo
        viewModelScope.launch {
            // collect { }: el bloque se ejecuta CADA VEZ que Room emite una lista
            // (al arrancar, y después tras cada insert, update o delete)
            repository.queryAllProducts().collect { products ->
                // it = el estado actual; copy cambia solo allProducts y deja lo demás igual
                _state.update { it.copy(allProducts = products) }
            }
        }
    }

    // Cada letra que se escribe en el cuadro llega aquí y se apunta en la pizarra
    fun onNameChanged(name: String) {
        _state.update { it.copy(name = name) }
    }

    // Req. 4: Baja → Media → Alta → Baja…
    fun onPriorityClicked() {
        _state.update { it.copy(priority = it.priority.next()) }
    }

    // Req. 14: solo cambia una bandera; MainState.products hace el filtrado.
    // !it.isFilterActive = "lo contrario de lo que había": un interruptor de la luz
    fun onToggleFilter() {
        _state.update { it.copy(isFilterActive = !it.isFilterActive) }
    }

    // Fecha y hora actuales ya formateadas: así se guardan en la base de datos.
    // LocalDateTime.now() = "qué día y hora es ahora"; format(...) lo convierte en texto
    private fun now(): String = LocalDateTime.now().format(dateFormatter)

    // Botón Guardar o tecla Done del teclado (req. 6). Sin nombre no se guarda (req. 5)
    fun onSaveProduct() {
        // .value = lo que pone la pizarra AHORA (una foto del estado)
        val currentState = _state.value
        // trim() quita los espacios de los lados: "   " cuenta como vacío.
        // El botón ya está deshabilitado sin nombre, pero la tecla Done también llega aquí,
        // así que el ViewModel lo comprueba otra vez (es el que manda)
        if (currentState.name.trim().isEmpty()) {
            return
        }
        // No se pasan id (0 por defecto: Room lo genera) ni isDiscontinued
        // (false por defecto = "En stock", req. 7)
        val product = Product(
            name = currentState.name.trim(),
            // El enum se guarda como su nombre: "LOW", "MEDIUM" o "HIGH"
            priority = currentState.priority.name,
            date = now(),
        )
        // Vacía el cuadro de texto; la lista se actualiza sola cuando Room emita
        _state.update { it.copy(name = "") }
        // addProduct es suspend (escribe en disco): solo se puede llamar dentro de una corrutina
        viewModelScope.launch {
            repository.addProduct(product)
        }
        // Fíjate: aquí NO se añade el producto a allProducts a mano. Room cambia la tabla,
        // el Flow emite la lista nueva y el collect del init la mete en el estado
    }

    // Icono de borrar de una fila: qué hace depende del estado del producto.
    // Esta decisión es la "lógica de UI" del req. 16: por eso está aquí y no en la actividad
    fun onDeleteClicked(product: Product) {
        // launch porque las dos ramas llaman a funciones suspend (send y updateProduct)
        viewModelScope.launch {
            if (product.isDiscontinued) {
                // Req. 10 y 11: descatalogado → antes de borrar hay que preguntar.
                // Se echa una nota al buzón; la actividad la recoge y muestra el diálogo
                _events.send(MainUiEvent.ConfirmDelete(product))
            } else {
                // Req. 9: en stock → pasa a descatalogado, con la fecha del cambio (req. 10).
                // copy(...) = el mismo producto (mismo id) con esos dos campos cambiados;
                // @Update busca la fila por id y la sobrescribe
                repository.updateProduct(product.copy(isDiscontinued = true, date = now()))
            }
        }
    }

    // Req. 13: se vuelve a insertar tal cual (mismo id, descatalogado y con su fecha).
    // Funciona porque el objeto product se guardó dentro de la lambda del Snackbar
    // antes de borrarlo: es como hacer una foto a la caja antes de tirarla
    private fun undoDeleteProduct(product: Product) {
        viewModelScope.launch {
            repository.addProduct(product)
        }
    }

    // Se llama cuando el usuario ya ha aceptado el diálogo de confirmación (req. 11 y 12)
    fun onDeleteConfirmed(product: Product) {
        viewModelScope.launch {
            // 1.º se borra de la base de datos (el Flow emitirá la lista sin él)
            repository.deleteProduct(product)
            // 2.º se manda la nota del Snackbar. Van los ids de strings.xml, no el texto:
            // la actividad los traduce al idioma del móvil al mostrarlo (req. 15)
            _events.send(
                MainUiEvent.ShowMessage(
                    message = R.string.main_product_deleted,
                    actionText = R.string.main_undo,
                    // Lambda: NO se ejecuta ahora; se guarda y se ejecuta
                    // solo si el usuario pulsa DESHACER
                    action = { undoDeleteProduct(product) },
                )
            )
        }
    }

    // Factoría: recibe el repositorio por su constructor y se lo pasa al ViewModel.
    // ¿Por qué hace falta? Android crea los ViewModel él solo, y por defecto solo sabe
    // usar constructores SIN parámetros. Nuestro ViewModel necesita el repositorio,
    // así que le damos a Android "las instrucciones de montaje".
    // Es una clase anidada (sin inner): se escribe MainViewModel.Factory(...) sin tener
    // todavía ningún MainViewModel. El repositorio se lo da la actividad, que llega al App
    // con su propiedad application: por eso create() no necesita los extras
    class Factory(private val repository: Repository) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            // Comprueba que nos piden un MainViewModel (y no otro ViewModel)
            if (modelClass.isAssignableFrom(MainViewModel::class.java)) {
                // as T: el compilador no puede saber que T es MainViewModel,
                // por eso el @Suppress de arriba quita el aviso
                return MainViewModel(repository) as T
            }
            throw IllegalArgumentException("Must provide MainViewModel class")
        }
    }
}
```

> [!success] ✅ Comprueba
> *Make Project* compila. Fíjate en el `if` de `onDeleteClicked()`: es el corazón de los req. 9, 10 y 11.

### Paso 8 · La lista - comparador y adaptador (15 min)

**Qué haces:** escribes las dos piezas que convierten la lista de productos en filas en pantalla:
- `ProductDiffCallback.kt`: le dice al adaptador cómo saber si dos productos son el mismo y si han cambiado.
- `MainAdapter.kt`: crea las filas (`main_item.xml`) y las rellena con cada producto.

Después, en el paso 9, la actividad se lo pone al `RecyclerView` y le pasa la lista con `submitList()`.

> [!example] 🧠 Analogía · El restaurante de sushi de cinta
> - El **`RecyclerView`** es **la cinta del restaurante de sushi**: aunque la carta tenga 500 productos, en la cinta solo caben unos 10 platos a la vez. Cuando un plato sale por un lado de la pantalla, **no se tira**: se lava y vuelve a entrar por el otro lado con otra comida. Por eso se llama *Recycler*.
> - El **`ViewHolder`** es **el plato**: la fila ya montada (`main_item.xml` inflado), que se reutiliza una y otra vez.
> - **`onCreateViewHolder()`** = **fabricar un plato nuevo** (solo pasa unas pocas veces, al principio).
> - **`bind()`** = **poner la comida en el plato**: rellenar nombre, color, texto e icono de *este* producto. Como el plato viene usado, hay que **poner todo** cada vez; si te olvidas de cambiar algo, sale la comida del cliente anterior (el fallo del cuadrado gris en un producto en stock).
> - El **adaptador** es **el cocinero**: tiene la lista de pedidos (`currentList`) y sabe cuál va en cada plato.
> - **`DiffUtil`** es el juego de **«busca las diferencias»**: cuando llega una lista nueva, compara con la anterior y solo cambia los platos que han cambiado (y los anima), en vez de vaciar la cinta entera.

#### `ui/ProductDiffCallback.kt`

**Qué es:** el comparador que usa el `ListAdapter`. Igual que en Tasks ([[20 - Listas#10. ListAdapter|Listas → 10]]).
**Se relaciona con:** ⬅️ compara objetos `Product`. ➡️ `MainAdapter` lo recibe en su cabecera: `ListAdapter<…>(ProductDiffCallback)`.

```kotlin
package es.iessaladillo.pedrojoya.stockkeeper.ui

import androidx.recyclerview.widget.DiffUtil
import es.iessaladillo.pedrojoya.stockkeeper.data.Product

// Cómo compara el ListAdapter dos productos para animar solo lo que cambia.
// object (no class): solo hace falta uno en toda la app y no guarda datos propios
object ProductDiffCallback : DiffUtil.ItemCallback<Product>() {

    // ¿Es la MISMA caja? Se mira la matrícula (id): aunque cambie su estado,
    // sigue siendo el mismo producto, así que se actualiza su fila en vez de crear otra
    override fun areItemsTheSame(oldItem: Product, newItem: Product): Boolean =
        oldItem.id == newItem.id

    // Si es la misma caja, ¿ha cambiado algo de dentro? Si sí, se vuelve a llamar a bind().
    // Al ser data class, == compara todas las propiedades
    override fun areContentsTheSame(oldItem: Product, newItem: Product): Boolean =
        oldItem == newItem
}
```

#### `ui/MainAdapter.kt`

**Qué es:** el adaptador de la lista: infla una fila por cada plato que hace falta y la rellena con los datos de un producto (req. 8, 9 y 10). Ver [[20 - Listas#10. ListAdapter|Listas → 10]] y [[20 - Listas#8. OnItemClick listener|clic en un elemento]]. Recibe **una sola lambda**: qué hacer al pulsar el icono.

**Se relaciona con:**
- ⬅️ usa `MainItemBinding` (de `main_item.xml`), `ProductDiffCallback`, `Product`, `ProductPriority` (con `valueOf()`), `ProductPriorityUi.kt` (`colorResId`, `labelResId`) y los recursos `colors.xml`, `strings.xml` e iconos.
- ➡️ `MainActivity` lo crea pasándole la lambda `{ product -> viewModel.onDeleteClicked(product) }`, se lo pone al `RecyclerView` en `setupList()` y le pasa la lista en `render()` con `submitList(state.products)`.
- Fíjate: el adaptador **no conoce al ViewModel**. Solo sabe «cuando pulsen, llamo a esta función».

> [!abstract] 🆕 Lo que cambia en `bind()`
> - `ProductPriority.valueOf(product.priority)` convierte el texto guardado en el `enum`, para sacar su color y su texto.
> - `ContextCompat.getColor(context, R.color.x)` convierte el **id** del color en el color de verdad. `setBackgroundColor(R.color.x)` compila, pero pinta un color sin sentido: es el fallo típico. Ver [[03 - Recursos#1. La clase Resources|Recursos → 1]].
> - `imgDelete.setImageResource(…)` cambia el icono. Ver [[04 - Vistas básicas I#4. ImageView|Vistas básicas I → 4]].
> - En `bind()` se fija **todo** en las dos ramas (color, texto e icono), porque el `ViewHolder` se recicla: si solo pusieras el gris a los descatalogados, al hacer *scroll* saldrían en gris productos en stock.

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

// Recibe una lambda: qué hacer al pulsar el icono de borrar (el ViewModel decide el resto).
// El adaptador NO conoce al ViewModel: solo sabe "cuando pulsen, llamo a esta función".
// Es como un timbre: el timbre no sabe quién vive en la casa, solo suena.
// ListAdapter<Product, ViewHolder>: "adapto una lista de Product a filas de tipo ViewHolder",
// y le pasamos el ProductDiffCallback para que sepa comparar
class MainAdapter(
    private val onDeleteClick: (product: Product) -> Unit,
) : ListAdapter<Product, MainAdapter.ViewHolder>(ProductDiffCallback) {

    // Fabricar un plato nuevo: infla main_item.xml y lo mete en un ViewHolder.
    // parent = el RecyclerView; false = "no lo pegues tú al padre, ya lo hace el RecyclerView"
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder =
        ViewHolder(MainItemBinding.inflate(LayoutInflater.from(parent.context), parent, false))

    // Poner la comida en el plato: el RecyclerView dice "rellena este holder con la posición N"
    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(currentList[position])
    }

    // inner: para poder usar la lambda y currentList del adaptador
    // (una clase anidada normal no podría ver las propiedades de MainAdapter)
    inner class ViewHolder(private val binding: MainItemBinding) :
        RecyclerView.ViewHolder(binding.root) {

        // El listener se pone UNA vez, al fabricar el plato, y no en bind():
        // si se pusiera en bind() se crearía uno nuevo cada vez que se recicla la fila
        init {
            binding.imgDelete.setOnClickListener {
                // ¿En qué posición está AHORA este plato? (como se recicla, cambia)
                val position = bindingAdapterPosition
                // NO_POSITION: la fila se está quitando justo en ese momento; mejor no hacer nada
                if (position != RecyclerView.NO_POSITION) {
                    onDeleteClick(currentList[position])
                }
            }
        }

        // Req. 8: indicador de prioridad, nombre, texto de estado/fecha e icono de borrar
        fun bind(product: Product) {
            // with(binding): dentro del bloque se escribe lblName en vez de binding.lblName
            with(binding) {
                // El adaptador no es una actividad: el contexto (para getString y colores)
                // se lo pedimos a la vista de la fila
                val context = itemView.context
                // En la base de datos la prioridad es su nombre: valueOf() la convierte en el enum
                val priority = ProductPriority.valueOf(product.priority)
                // Descatalogado: cuadrado gris (como la fila apagada del boceto); en stock: su color
                val colorResId = if (product.isDiscontinued) R.color.priority_discontinued else priority.colorResId
                // R.color.x es solo un número (la "etiqueta del bote de pintura");
                // ContextCompat.getColor abre el bote y devuelve el color de verdad
                viewPriority.setBackgroundColor(ContextCompat.getColor(context, colorResId))
                lblName.text = product.name
                // Req. 9 y 10: "Registrado: …" o "Descatalogado: …"
                // En Kotlin el if es una EXPRESIÓN: devuelve un valor, que va a lblStatus.text.
                // getString(id, dato1, dato2...) rellena los huecos %1$s, %2$s del texto
                lblStatus.text = if (product.isDiscontinued) {
                    // "Descatalogado: %1$s" -> %1$s = la fecha
                    context.getString(R.string.main_item_discontinued, product.date)
                } else {
                    // "%1$s prioridad · Registrado: %2$s" -> %1$s = "Alta", %2$s = la fecha.
                    // El nombre de la prioridad también es un recurso: primero se traduce
                    // con su propio getString y luego se mete en el hueco
                    context.getString(
                        R.string.main_item_registered,
                        context.getString(priority.labelResId),
                        product.date,
                    )
                }
                // Icono de borrar, o de borrar definitivamente si ya está descatalogado.
                // Las dos ramas fijan el icono: el plato viene usado y hay que poner siempre todo
                imgDelete.setImageResource(
                    if (product.isDiscontinued) R.drawable.ic_delete_forever else R.drawable.ic_delete
                )
                // contentDescription: lo que lee en voz alta el lector de pantalla (accesibilidad)
                imgDelete.contentDescription = context.getString(
                    if (product.isDiscontinued) R.string.main_item_delete else R.string.main_item_discontinue
                )
            }
        }
    }
}
```

> [!success] ✅ Comprueba
> Compila. Todavía no se ve nada: falta conectarlo en la actividad.

### Paso 9 · La actividad (20 min)

**Qué es:** `MainActivity` es la pantalla, y el archivo que **conecta todo**. Tiene solo dos trabajos:
1. **Avisar al ViewModel** de lo que hace el usuario: cada clic, cada letra, la tecla Done (`setupViews()` pone los *listeners* y cada uno llama a un `viewModel.onX()`). No decide nada: ni si se puede guardar, ni si se descataloga o se borra.
2. **Dibujar lo que diga el ViewModel**: `render(state)` pinta la pantalla entera a partir del estado, y `handleEvent()` muestra el diálogo o el Snackbar cuando llega un evento.

Misma estructura que la de Tasks, de arriba abajo en orden de uso y con `onCreate()` al final. Recolecta como en [[18 - ViewModel#5. Recolección del estado desde la actividad|ViewModel → 5]], muestra el diálogo y el Snackbar como en [[07 - Mensajes emergentes#3. Diálogos|Mensajes → 3]] y [[07 - Mensajes emergentes#2. Snackbar|2]], y escucha la tecla Done como en [[08 - Gestión de la entrada de texto#3. ImeOptions|Entrada de texto → 3]].

**Se relaciona con:**
- ⬅️ `MainActivityBinding` (de `main_activity.xml`): todas las vistas.
- ⬅️ `MainViewModel` (con su `Factory`): le pasa las acciones y recolecta `state` y `events`.
- ⬅️ `MainAdapter`: lo crea con la lambda del icono y se lo pone al `RecyclerView`.
- ⬅️ `MainState`, `MainUiEvent`, `ProductPriorityUi.kt` y los recursos (`strings.xml`, plurales, colores, `R.id.mnuFilter`).
- ➡️ la arranca Android porque el manifiesto la declara como `LAUNCHER`.

> [!example] 🧠 Analogía · El dependiente que no piensa
> La actividad es **el dependiente del mostrador**: oye al cliente y avisa al jefe; mira la pizarra y coloca el escaparate tal cual; y recoge las notas del buzón (diálogo o Snackbar). Si la pizarra dice «lista vacía», enseña el cartel de almacén vacío; si dice «Alta», pinta el cuadrado de rojo.
>
> **`repeatOnLifecycle(STARTED)`** = **el dependiente solo mira la pizarra con la tienda abierta**: cuando la app pasa a segundo plano deja de mirar (no gasta), y cuando vuelve, se pone a mirar otra vez. Al girar la pantalla viene un dependiente nuevo, mira la pizarra (que el jefe conserva) y deja el escaparate igual que estaba.
>
> **`by lazy` en el binding** = el dependiente no saca el plano de la tienda hasta que lo necesita por primera vez (en `setContentView`).
>
> **Truco para el examen:** si en la actividad te ves escribiendo un `if` que decide algo del negocio (¿está descatalogado?, ¿está vacío el nombre?), **para**: eso va en el ViewModel. En la actividad solo valen los `if` de «cómo se dibuja».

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
import es.iessaladillo.pedrojoya.stockkeeper.App
import es.iessaladillo.pedrojoya.stockkeeper.R
import es.iessaladillo.pedrojoya.stockkeeper.data.Product
import es.iessaladillo.pedrojoya.stockkeeper.databinding.MainActivityBinding
import kotlinx.coroutines.launch

// La actividad solo detecta lo que hace el usuario (y se lo cuenta al ViewModel) y dibuja el estado
class MainActivity : AppCompatActivity() {

    // ViewBinding: un objeto con una propiedad por cada vista con id del layout
    // (binding.btnSave, binding.lstProducts...). by lazy: se crea la primera vez que se usa
    private val binding: MainActivityBinding by lazy {
        MainActivityBinding.inflate(layoutInflater)
    }

    // by viewModels: "dame el ViewModel de esta pantalla". La primera vez lo crea con la Factory;
    // si la actividad se recrea (al girar), devuelve EL MISMO, con su estado intacto.
    // application as App: el objeto App que Android creó al arrancar; de él sale el repositorio
    private val viewModel: MainViewModel by viewModels {
        MainViewModel.Factory((application as App).repository)
    }

    // El icono de borrar va siempre al ViewModel: él decide si descatalogar o preguntar.
    // Aquí "conectamos el timbre": cuando el adaptador avise, llamamos al ViewModel
    private val adapter: MainAdapter = MainAdapter(
        onDeleteClick = { product -> viewModel.onDeleteClicked(product) },
    )

    // Req. 11: diálogo de confirmación; solo si se acepta se le pide al ViewModel que borre.
    // El Builder se encadena: cada .setX() devuelve el mismo builder, y .show() lo enseña
    private fun showDeleteConfirmation(product: Product) {
        MaterialAlertDialogBuilder(this)
            .setTitle(R.string.main_delete_title)
            // "¿Eliminar definitivamente %1$s?" con el nombre del producto en el hueco
            .setMessage(getString(R.string.main_delete_question, product.name))
            // null = al pulsar Cancelar solo se cierra el diálogo y no pasa nada (req. 11)
            .setNegativeButton(R.string.main_cancel, null)
            // { _, _ -> ... }: la lambda recibe el diálogo y el botón; no los usamos (_)
            .setPositiveButton(R.string.main_delete) { _, _ -> viewModel.onDeleteConfirmed(product) }
            .show()
    }

    // Req. 12: Snackbar con acción opcional (aquí, DESHACER).
    // binding.root: la vista en la que se "apoya" el Snackbar (aparece abajo de ella).
    // make y setAction aceptan directamente el id R.string.x: hacen ellos el getString
    private fun showMessage(event: MainUiEvent.ShowMessage) {
        Snackbar.make(binding.root, event.message, Snackbar.LENGTH_LONG).apply {
            // Solo se pone el botón si el evento trae texto Y función
            if (event.actionText != null && event.action != null) {
                // Al pulsar DESHACER se ejecuta la lambda que preparó el ViewModel
                setAction(event.actionText) { event.action.invoke() }
            }
        }.show()
    }

    // Lee la nota del buzón y, según su tipo, hace una cosa u otra.
    // is = "¿es de este tipo?"; dentro de cada rama Kotlin ya sabe el tipo (smart cast),
    // por eso se puede usar event.product sin convertir nada
    private fun handleEvent(event: MainUiEvent) {
        when (event) {
            is MainUiEvent.ConfirmDelete -> showDeleteConfirmation(event.product)
            is MainUiEvent.ShowMessage -> showMessage(event)
        }
    }

    // Pinta la pantalla a partir del estado ("coloca el escaparate según la pizarra").
    // Se llama cada vez que cambia CUALQUIER cosa del estado, y pinta TODO:
    // así nunca queda una vista desactualizada
    private fun render(state: MainState) {
        // La lista ya viene filtrada (o no) desde MainState.products.
        // submitList: le da la lista nueva al adaptador, que con DiffUtil cambia solo lo necesario
        adapter.submitList(state.products)
        // Req. 1: indicador del número de productos mostrados ("1 item" / "4 items")
        binding.lblCount.text =
            resources.getQuantityString(R.plurals.main_items, state.products.size, state.products.size)
        // Req. 2: la emptyview solo se ve si no hay productos en el almacén.
        // allProducts (todo el almacén), no products (lo filtrado): ver las decisiones bajo el enunciado.
        // GONE = no se ve y no ocupa sitio (INVISIBLE no se vería pero seguiría ocupando)
        binding.llEmpty.visibility = if (state.allProducts.isEmpty()) View.VISIBLE else View.GONE
        // Req. 4: color y texto de la prioridad elegida.
        // this = la actividad, que también es un Context
        binding.viewPriorityColor.setBackgroundColor(ContextCompat.getColor(this, state.priority.colorResId))
        // setText(id) acepta directamente el id de un string (R.string.x) y lo traduce
        binding.lblPriority.setText(state.priority.labelResId)
        // Req. 5: sin nombre, el botón Guardar está deshabilitado
        binding.btnSave.isEnabled = state.name.trim().isNotEmpty()
        // Solo se reescribe el texto si es distinto (p. ej. al vaciarlo tras guardar),
        // para no mover el cursor mientras se escribe.
        // Sin este if habría un bucle: setText -> doAfterTextChanged -> onNameChanged
        // -> nuevo estado -> render -> setText... y el cursor saltaría al principio
        if (binding.txtName.text.toString() != state.name) {
            binding.txtName.setText(state.name)
        }
    }

    // Recolecta estado y eventos solo mientras la actividad está visible (STARTED)
    private fun observeViewModel() {
        // lifecycleScope: corrutinas que mueren con la actividad (como viewModelScope con el ViewModel)
        lifecycleScope.launch {
            // Arranca el bloque al pasar a STARTED (visible) y lo cancela al dejar de estarlo;
            // si vuelve a ser visible, lo arranca de nuevo
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                // Dos launch porque collect nunca termina: si los pusieras uno detrás de otro
                // sin launch, el segundo collect no llegaría a ejecutarse nunca
                launch {
                    viewModel.state.collect { state -> render(state) }
                }
                launch {
                    viewModel.events.collect { event -> handleEvent(event) }
                }
            }
        }
    }

    // Req. 14: el ítem de filtro alterna entre todos y solo descatalogados.
    // Devuelve true = "este clic lo he tratado yo"; false = "no es mío"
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
        // Después de cada cambio en el texto, se lo cuenta al ViewModel
        // (it = el texto del cuadro, de tipo Editable; toString() lo pasa a String)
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
        // apply: dentro del bloque, this es el RecyclerView (por eso layoutManager sin binding.).
        // this@MainActivity = "el this de fuera", la actividad, que hace falta como contexto
        binding.lstProducts.apply {
            // Cómo se colocan las filas: una debajo de otra (lista vertical)
            layoutManager = LinearLayoutManager(this@MainActivity)
            // Una línea fina de separación entre filas
            addItemDecoration(DividerItemDecoration(this@MainActivity, DividerItemDecoration.VERTICAL))
            // adapter (izquierda) es el del RecyclerView; this@MainActivity.adapter el nuestro
            adapter = this@MainActivity.adapter
        }
    }

    private fun setupViews() {
        setupToolbar()
        setupAddZone()
        setupList()
    }

    // Lo primero que ejecuta Android al abrir la pantalla. Orden: poner el layout,
    // configurar las vistas (listeners, lista) y empezar a escuchar al ViewModel
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Aquí se usa binding por primera vez: el by lazy infla main_activity.xml ahora
        setContentView(binding.root)
        setupViews()
        observeViewModel()
    }
}
```

> [!success] ✅ Comprueba
> Ejecuta: ya funciona todo. Pasa al paso 10 y pruébalo requisito a requisito.

### Paso 10 · Probar los 18 requisitos (10 min)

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

La explicación de cada línea está **en los comentarios del código**. Aquí se ve cómo **trabajan juntos los archivos**: qué recorrido sigue cada acción, archivo a archivo.

**1. Al abrir la app**
1. Android lee `AndroidManifest.xml`, crea el objeto `App` y abre `MainActivity`.
2. `MainActivity.onCreate()` infla `main_activity.xml` (por el `binding`), pone los *listeners* (`setupViews()`) y empieza a escuchar (`observeViewModel()`).
3. El primer uso de `viewModel` saca el repositorio de `App` (`application as App`), se lo pasa a `MainViewModel.Factory` y la factoría crea el ViewModel con él. Al pedir el repositorio por primera vez, el `by lazy` de `App` construye la `AppDatabase` y el `DefaultRepository`.
4. El `init` del ViewModel recolecta `repository.queryAllProducts()` → `ProductDao` → tabla `products`. Room emite la lista y el ViewModel la guarda en `MainState.allProducts`.
5. `MainActivity` recibe el estado nuevo y `render()` pinta: lista, contador, *emptyview*, tarjeta de prioridad y botón.

**2. Al escribir un nombre y pulsar Guardar (o la tecla Done)**
1. Cada letra: `doAfterTextChanged` (actividad) → `onNameChanged()` (ViewModel) → `state.name` cambia → `render()` habilita el botón.
2. Guardar: `btnSave` o `IME_ACTION_DONE` → `onSaveProduct()` crea un `Product` con `priority.name` y la fecha de `now()`, vacía `state.name` y llama a `repository.addProduct()` → `DefaultRepository` → `ProductDao.insertProduct()`.
3. La tabla cambia, así que el `Flow` del Dao emite otra vez → el `collect` del `init` actualiza `allProducts` → `render()` → `adapter.submitList()` → `ProductDiffCallback` detecta un producto nuevo → `MainAdapter.bind()` pinta su fila.

**3. Al pulsar 🗑 en un producto en stock**
1. `imgDelete` (fila) → el `init` del `ViewHolder` → la lambda `onDeleteClick` que le pasó la actividad → `viewModel.onDeleteClicked(product)`.
2. Como `isDiscontinued` es `false`, el ViewModel llama a `repository.updateProduct(product.copy(isDiscontinued = true, date = now()))` → `ProductDao.updateProduct()`.
3. El `Flow` emite → `render()` → `submitList()` → `ProductDiffCallback` ve el mismo `id` con otro contenido → `bind()` pinta la fila en gris, con «Descatalogado: …» y el icono 🗑✖.

**4. Al pulsar 🗑 en un descatalogado, aceptar y deshacer**
1. El mismo camino hasta `onDeleteClicked()`, pero ahora `isDiscontinued` es `true` → `_events.send(MainUiEvent.ConfirmDelete(product))`.
2. La actividad recolecta el evento → `handleEvent()` → `showDeleteConfirmation()` muestra el diálogo con el nombre.
3. *Eliminar* → `onDeleteConfirmed()` → `repository.deleteProduct()` → `ProductDao.deleteProduct()`, y manda `MainUiEvent.ShowMessage` con la lambda `{ undoDeleteProduct(product) }`.
4. La actividad recibe el evento → `showMessage()` muestra el Snackbar. Mientras, el `Flow` emite la lista sin el producto y la fila desaparece.
5. *DESHACER* → se ejecuta la lambda → `undoDeleteProduct()` → `repository.addProduct(product)` → `@Insert(REPLACE)` con el mismo `id` → el `Flow` emite y la fila vuelve tal cual.

**5. Al pulsar el filtro**
1. `toolbar` → `onMenuItemClick()` comprueba `R.id.mnuFilter` → `viewModel.onToggleFilter()` → `state.isFilterActive` cambia.
2. **No se toca el repositorio ni Room.** `render()` lee `state.products`, que es la propiedad calculada de `MainState`: filtra `allProducts` en ese momento. El contador usa `products.size`, así que también cambia.

---

## Lo que tienes que saber de memoria

Lo que **no** te salva el autocompletado, por orden de importancia:

1. **El orden de las capas**: entidad → Dao → `AppDatabase` → `Repository`/`DefaultRepository` → `App` → manifiesto → `MainState`/`MainUiEvent` → `MainViewModel` + `Factory` → `DiffCallback` → `MainAdapter` → `MainActivity`.
2. **Las anotaciones de Room** y la regla del Dao: `Flow` sin `suspend`, lo demás con `suspend`. `@Insert(onConflict = OnConflictStrategy.REPLACE)` para poder deshacer.
3. **`App`**: `Room.databaseBuilder(applicationContext, AppDatabase::class.java, "x.db").build()` dentro de un `by lazy`, y `android:name=".App"`.
4. **La factoría**: `class Factory(private val repository: Repository)` con `create(modelClass)` (sin *extras*), y en la actividad `by viewModels { MainViewModel.Factory((application as App).repository) }`.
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
| El texto de la tarjeta sale cortado | La tarjeta con `match_parent` en una fila `wrap_content` | Tarjeta `wrap_content` y botón `match_parent` (paso 4) |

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

- [[Examen_2025-26_-_Android_StockKeeper_RA1-RA2_(1T)]] · el enunciado original con las fotos y la solución del compañero.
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
