---
asignatura: Optativa
tema: 4-23
tipo: guia
estado: completo
fecha: 2026-11-30
tags:
  - DAM/guia
  - DAM/optativa/android-examenes
  - DAM/optativa/android-room
---

# Examen Android · Qué copiar de Tasks y qué es nuevo

> [!info] Asignatura
> **Optativa** · [[DAM/Programacion_Multimedia_y_Dispositivos_Moviles/Indice|temario en PMDM]] · Examen del 03/12 (Room + ViewModel)
> Modelo que tendrás abierto: [[Práctica 3 - Tasks]] · Examen de ejemplo: [[Examen 2025-26 - StockKeeper resuelto paso a paso]]

> [!note] De qué parte esta guía
> - En el examen tendrás abierto **tu proyecto Tasks completo** (no `Proyect_Tasks`, que está a medias). Lleva la versión comentada para el examen: `Programas_clase/…/Android/Practicas/Practica03_Tasks_Examen`. Cada archivo empieza con una línea discreta, `// Paso N/20 · qué cambiar`, y hay comentarios de una línea encima de donde va cada pieza nueva.
> - El profe da el **Gradle ya configurado** y los **strings**. El multiidioma seguramente no entra.
> - Los ejemplos son del StockKeeper del curso pasado (`Product`, prioridad, descatalogar), porque es lo más parecido que tenemos. En el examen cambia `Product` por lo que pidan.
> - Los fragmentos de Tasks se han sacado del proyecto `Practica03_Tasks`. Si el Tasks que os deje el profe tiene la factoría o el `ShowMessage` algo distintos (por ejemplo, `Factory(repository)` sin *extras*, o el mensaje como `Int`), **copia la versión del profe**: la idea y el orden son los mismos.

## Índice
- [[#Parte 1 · Orden de creación y qué copiar]]
	- [[#Leyenda]]
	- [[#Truco para copiar archivos sin romper el paquete]]
	- [[#Los pasos, en orden]]
- [[#Parte 2 · Las 6 piezas que Tasks no tiene]]
	- [[#1. Contador con plurales]]
	- [[#2. Filtro sin volver a consultar la base de datos]]
	- [[#3. Valor cíclico con color]]
	- [[#4. Fechas, y la fecha del cambio]]
	- [[#5. Un solo botón que hace dos cosas]]
	- [[#6. El diálogo lo pide el ViewModel con un evento]]
- [[#Chuleta final]]

---

## Parte 1 · Orden de creación y qué copiar

### Leyenda

| Marca | Significa |
| --- | --- |
| 🟢 **Literal** | Se copia el archivo tal cual. Solo cambias nombres (`Task` → `Product`, `task` → `product`, `tasks` → `products`) |
| 🟡 **Copiar y cambiar** | Copias el esqueleto y cambias lo que dice la columna «Qué cambias» |
| 🔴 **Nuevo** | Tasks no lo tiene: está explicado en la [[#Parte 2 · Las 6 piezas que Tasks no tiene\|Parte 2]] |

> [!tip] Por qué este orden
> Piensa en una casa: primero los cimientos (los datos), luego las paredes (el ViewModel) y al final los muebles (la pantalla). Cada archivo **usa** a los de antes, así que si los escribes en este orden, cuando llegues a uno ya existe todo lo que necesita y el IDE no te lo marca en rojo.

### Truco para copiar archivos sin romper el paquete

Al copiar un `.kt` de Tasks a tu proyecto, la primera línea (`package es.iessaladillo.pedrojoya.tasks…`) y los `import …tasks.R` apuntan al proyecto viejo.

1. **Arrastra o pega el archivo en el paquete de destino** (vista *Project*, `Ctrl+C` / `Ctrl+V` sobre el paquete). IntelliJ abre el diálogo *Copy Class* y **corrige la línea `package` solo**.
2. Los `import` que se queden en rojo se arreglan con `Alt+Enter`. Si son muchos, usa `Ctrl+Shift+R` (*Replace in Path*) para cambiar `pedrojoya.tasks` por tu paquete.
3. Para renombrar `Task` → `Product` dentro del archivo, usa `Ctrl+R` (buscar y reemplazar en el archivo) con **Match case** activado. Así cambias `Task`, y luego `task` aparte.

> [!warning] No hagas `Shift+F6` (Rename) en el proyecto de Tasks
> Si lo tienes abierto para copiar, **no edites nada allí**. Copia y cambia siempre en tu proyecto.

### Los pasos, en orden

**Capa de datos (`data/`)**

| # | Archivo | Tipo | Qué cambias |
| --- | --- | --- | --- |
| 1 | `TaskCategory.kt` → enum del examen (p. ej. `ProductPriority.kt`) | 🟡 | Los valores (`LOW, MEDIUM, HIGH`). La función `next()` es **literal** |
| 2 | `Task.kt` → la entidad (`Product.kt`) | 🟡 | `tableName` y los campos que pida el enunciado. Copia **literal** el `id` autogenerado y la forma `@ColumnInfo(name = …) val …` |
| 3 | `TaskDao.kt` → `ProductDao.kt` | 🟢 | Nombres, y el nombre de la tabla dentro del `@Query`. Si quieres otro orden en la lista, cambia el `ORDER BY` (p. ej. `ORDER BY id DESC`: lo más nuevo arriba) |
| 4 | `AppDatabase.kt` | 🟢 | `entities = [Product::class]` y `abstract val productDao: ProductDao` |
| 5 | `Repository.kt` | 🟢 | Nombres de los 4 métodos |
| 6 | `DefaultRepository.kt` | 🟢 | Nombres |
| 7 | `App.kt` | 🟢 | El nombre del archivo de la BD (`"stockkeeper.db"`) y `db.productDao` |
| 8 | `AndroidManifest.xml` | 🟢 | Que estén `android:name=".App"` y `android:name=".ui.MainActivity"`. Si falta `.App`, la app se cierra al abrirla |

**Recursos (`res/`)**

| # | Archivo | Tipo | Qué cambias |
| --- | --- | --- | --- |
| 9 | Iconos (`drawable/`) | 🟡 | Los creas con *New → Vector Asset* (no necesita internet) |
| 10 | `values/colors.xml` | 🔴 | Si hay valores con color: ver [[#3. Valor cíclico con color]] |
| 11 | `menu/main_menu.xml` | 🟢 | El `id` del ítem (`mnuFilter`), el icono y el `title` |
| 12 | `layout/main_activity.xml` | 🟡 | El esqueleto es **literal**: toolbar → zona de alta → `FrameLayout` con la lista y la *emptyview* encima. Cambias los ids, el `imeOptions` (`actionDone` en vez de `actionSend`), y añades lo nuevo (contador, tarjeta o botón de prioridad) |
| 13 | `layout/main_item.xml` | 🟡 | El esqueleto es literal: icono · columna con dos textos · botón. Cambias lo que pida cada fila |

**Capa de UI (`ui/`)**

| # | Archivo | Tipo | Qué cambias |
| --- | --- | --- | --- |
| 14 | `TaskCategoryIcons.kt` → `ProductPriorityUi.kt` | 🟡 | El `when` devuelve colores o textos en vez de iconos ([[#3. Valor cíclico con color]]) |
| 15 | `MainState.kt` | 🟡 | Los campos de tu pantalla. Para el filtro, la propiedad calculada 🔴 ([[#2. Filtro sin volver a consultar la base de datos]]) |
| 16 | `MainUiEvent.kt` | 🟡 | `ShowMessage` **literal**. Si un botón decide entre dos cosas, añades `ConfirmDelete` 🔴 ([[#6. El diálogo lo pide el ViewModel con un evento]]) |
| 17 | `MainViewModel.kt` | 🟡 | **Literal**: `_state`/`state`, `_events`/`events`, el `init` que recolecta Room y el `companion object` con la `Factory`. Cambias las funciones `onX()`, una por cada acción del usuario |
| 18 | `TaskDiffCallback.kt` → `ProductDiffCallback.kt` | 🟢 | Nombres |
| 19 | `MainAdapter.kt` | 🟡 | **Literal**: la clase, `onCreateViewHolder`, `onBindViewHolder`, el `inner class ViewHolder` y el `init` con `bindingAdapterPosition`. Cambias las lambdas del constructor y el `bind()` |
| 20 | `MainActivity.kt` | 🟡 | **Literal**: `binding`, `viewModel`, `showMessage`, `observeViewModel`, `setupToolbar`, `setupList`, `setupViews`, `onCreate`. Cambias `render()`, `onMenuItemClick()`, `setupAddZone()`, `handleEvent()` y lo que hace el adaptador al pulsar |

> [!success] Comprueba al acabar la capa de datos (paso 8)
> Ejecuta la app aunque la pantalla esté vacía. Si arranca sin cerrarse, Room y `App` están bien. Es mejor descubrir ahora un fallo de Room que con 20 archivos escritos.

> [!warning] La tecla del teclado: el cambio que más se olvida
> En Tasks es `actionSend` + `IME_ACTION_SEND`. Si piden la tecla **Done**, cambia **las dos**: `android:imeOptions="actionDone"` en el XML y `EditorInfo.IME_ACTION_DONE` en `setupAddZone()`. Si solo cambias el XML, la tecla aparece pero no guarda: solo cierra el teclado.

---

## Parte 2 · Las 6 piezas que Tasks no tiene

### 1. Contador con plurales

**Qué piden.** Un texto tipo «4 items» con el número de elementos **que se ven** en la lista.

**Por qué un plural y no un string normal.** En inglés se dice «1 item» pero «2 items». Un recurso de plural es como una caja con dos frases: Android elige cuál usar según el número.

**El recurso** (seguramente ya viene en los strings del profe; si no, va en `values/strings.xml`):

```xml
<!-- one: cuando hay 1 · other: el resto (0, 2, 3…) -->
<plurals name="main_items">
    <item quantity="one">%1$d item</item>
    <item quantity="other">%1$d items</item>
</plurals>
```

**En `render()` de la actividad:**

```kotlin
// 1.er número: elige la frase (one / other) · 2.º número: rellena el %1$d
binding.lblCount.text =
    resources.getQuantityString(R.plurals.main_items, state.products.size, state.products.size)
```

> [!warning] Trampa: el número va dos veces
> `getQuantityString(id, cantidad, valor)`: el primer número sirve para **elegir** la frase y el segundo para **escribirlo** en el hueco `%1$d`. Si lo pones una sola vez, compila, pero la app se cierra al formatear el texto porque le falta el valor.
> Se accede con `R.plurals.…`, no con `R.string.…`.

> [!example]- 🔗 Fuente
> [[03 - Recursos#7. Recursos de plural|Recursos → 7. Recursos de plural]]

---

### 2. Filtro sin volver a consultar la base de datos

**Qué piden.** Un ítem del menú que alterna entre «todos» y «solo los descatalogados», **sin** hacer otra consulta a Room.

**La idea.** Room te da siempre la lista **entera**. El estado guarda esa lista y un interruptor (`isFilterActive`). La lista que se pinta se **calcula** cada vez que la pides, a partir de las dos cosas.

> [!tip] Analogía: las gafas de sol
> La lista de Room es el paisaje y el filtro son unas gafas de sol. Ponerte las gafas no cambia el paisaje, solo cómo lo ves. Por eso no guardas «el paisaje oscuro» en ningún sitio: lo ves oscuro **mientras** llevas las gafas.

**`MainState.kt`:**

```kotlin
data class MainState(
    // La lista entera, tal y como llega de Room (en Tasks se llamaba "tasks")
    val allProducts: List<Product> = emptyList(),
    val name: String = "",
    val priority: ProductPriority = ProductPriority.MEDIUM,
    // El interruptor del filtro
    val isFilterActive: Boolean = false,
) {
    // Propiedad calculada: NO se guarda, se recalcula cada vez que alguien la lee.
    // Por eso, cuando llega una lista nueva de Room, el filtro se aplica solo
    val products: List<Product>
        get() = if (isFilterActive) {
            allProducts.filter { it.isDiscontinued }
        } else {
            allProducts
        }
}
```

**`MainViewModel.kt`** (se calca de `onToggleAddZone()` de Tasks: es la misma idea, un `Boolean` que se invierte):

```kotlin
// Solo invierte el interruptor; MainState.products hace el filtrado
fun onToggleFilter() {
    _state.update { it.copy(isFilterActive = !it.isFilterActive) }
}
```

En el `init`, donde Tasks hace `it.copy(tasks = tasks)`, aquí va `it.copy(allProducts = products)`.

**`MainActivity.kt`:**

```kotlin
// En onMenuItemClick(): igual que mnuToggleAddZone en Tasks
R.id.mnuFilter -> {
    viewModel.onToggleFilter()
    true
}

// En render(): se pinta la lista calculada…
adapter.submitList(state.products)
// …pero la emptyview mira la lista entera: "el almacén está vacío"
binding.lblEmpty.isVisible = state.allProducts.isEmpty()
```

> [!warning] Trampas
> - **No** guardes la lista filtrada en el estado (`it.copy(products = …filter…)`). Si lo haces, al llegar una lista nueva de Room (por ejemplo, al descatalogar algo) se pisa y el filtro «se quita solo».
> - El **contador** usa `products.size` (lo que se ve). La **emptyview** usa `allProducts` (lo que hay).
> - Lo que hizo el compañero el año pasado (dos `@Query` y cambiar de una a otra) es justo lo que el enunciado decía que no hacía falta.

> [!example]- 🔗 Fuente
> [[13 - Menús|Menús]] · [[18 - ViewModel|ViewModel]] · en el examen resuelto: [[Examen 2025-26 - StockKeeper resuelto paso a paso#Qué cambia respecto a Tasks|Qué cambia respecto a Tasks]]

---

### 3. Valor cíclico con color

**Qué piden.** Un botón que, al pulsarlo, pasa de Baja (verde) a Media (amarilla), a Alta (roja) y vuelve a Baja.

**Lo que ya tiene Tasks (🟢 literal).** El paso cíclico es exactamente la categoría de Tasks: un `enum` con `next()`.

```kotlin
enum class ProductPriority {
    LOW, MEDIUM, HIGH;

    // (posición + 1) % tamaño: después del último vuelve al primero (2 + 1) % 3 = 0
    fun next(): ProductPriority = entries[(ordinal + 1) % entries.size]
}
```

Y en el ViewModel, calcado de `onCategoryClicked()`:

```kotlin
fun onPriorityClicked() {
    _state.update { it.copy(priority = it.priority.next()) }
}
```

> [!note] Guardar el enum en Room
> Tasks guarda `val category: TaskCategory` en la entidad y Room lo convierte a texto solo. Haz lo mismo: `val priority: ProductPriority`. No necesitas `TypeConverter`.

**Lo nuevo 🔴: el color.** En Tasks cada categoría tenía un icono (`TaskCategoryIcons.kt`). Aquí copias ese archivo y haces que devuelva un **color**:

```xml
<!-- res/values/colors.xml -->
<color name="priority_low">#43A047</color>
<color name="priority_medium">#FBC02D</color>
<color name="priority_high">#E53935</color>
```

```kotlin
// ProductPriorityUi.kt: mismo patrón que TaskCategoryIcons.kt
val ProductPriority.colorResId: Int
    get() = when (this) {
        ProductPriority.LOW -> R.color.priority_low
        ProductPriority.MEDIUM -> R.color.priority_medium
        ProductPriority.HIGH -> R.color.priority_high
    }

// Y otra igual para el texto ("Baja", "Media", "Alta"), con R.string.…
val ProductPriority.labelResId: Int
    get() = when (this) {
        ProductPriority.LOW -> R.string.main_priority_low
        ProductPriority.MEDIUM -> R.string.main_priority_medium
        ProductPriority.HIGH -> R.string.main_priority_high
    }
```

**Pintarlo** (en `render()` para el botón de alta, y en `bind()` del adaptador para cada fila):

```kotlin
// ContextCompat.getColor convierte el id del recurso (R.color.x) en el color de verdad
binding.viewPriority.setBackgroundColor(ContextCompat.getColor(this, state.priority.colorResId))
binding.lblPriority.setText(state.priority.labelResId)
```

> [!warning] Trampa: el color sale negro o raro
> `setBackgroundColor(R.color.priority_low)` **compila**, pero `R.color.priority_low` es un número de id (el «DNI» del recurso), no un color. Pásalo siempre por `ContextCompat.getColor(context, …)`. En la actividad, el contexto es `this`. En el adaptador, `itemView.context`.

> [!example]- 🔗 Fuente
> [[03 - Recursos#9. Recursos de color|Recursos → 9. Recursos de color]] · [[07 - POO II#Enumeraciones|Kotlin 7 → Enumeraciones]]

---

### 4. Fechas, y la fecha del cambio

**Lo que ya tiene Tasks (🟢 literal).** Tasks guarda las fechas como `Long` (milisegundos) con `System.currentTimeMillis()`, y las formatea en el adaptador con `SimpleDateFormat`. **Cópialo tal cual**:

```kotlin
// En la entidad
@ColumnInfo(name = "date")
val date: Long,

// En el ViewModel, al crear el producto (como createdAt en onAddTask)
date = System.currentTimeMillis(),

// En el adaptador: el formato. Si el enunciado enseña segundos, añade ":ss"
private val dateFormat = SimpleDateFormat("dd/MM/yyyy HH:mm:ss", Locale.getDefault())
// …y en bind()
dateFormat.format(Date(product.date))
```

**Lo nuevo 🔴: la fecha cambia cuando cambia el estado.** En StockKeeper, al descatalogar se guarda la fecha **del cambio**. Es el `onCompleteTask()` de Tasks, pero en vez de rellenar un segundo campo (`completedAt`) se pisa el mismo:

```kotlin
// copy(): un producto igual pero con estas dos cosas cambiadas
repository.updateProduct(product.copy(isDiscontinued = true, date = System.currentTimeMillis()))
```

En `bind()` eliges el texto según el estado, como hacía Tasks con `completedAt == null`:

```kotlin
lblStatus.text = if (product.isDiscontinued) {
    context.getString(R.string.main_item_discontinued, dateFormat.format(Date(product.date)))
} else {
    context.getString(R.string.main_item_registered, dateFormat.format(Date(product.date)))
}
```

> [!tip] ¿Un campo o dos?
> Las dos formas valen. Con **dos campos** (como Tasks: `createdAt` + `completedAt: Long? = null`), el estado se deduce de si el segundo es `null`. Con **un `Boolean` + una fecha** (como StockKeeper) es más sencillo cuando el enunciado dice «se actualiza la fecha». Elige el que se parezca más al enunciado.

> [!warning] Trampa al deshacer
> Tasks, al deshacer, reinserta la tarea como **pendiente y creada ahora** (`task.copy(createdAt = …, completedAt = null)`). Lee bien qué pide tu enunciado. En StockKeeper volvía **tal cual** estaba: `repository.addProduct(product)` sin `copy`.

---

### 5. Un solo botón que hace dos cosas

**Qué piden.** En cada fila hay **un** icono de borrar. Si el producto está en stock, lo descataloga. Si ya está descatalogado, lo elimina (con diálogo).

**En qué se diferencia de Tasks.** Tasks tiene **dos botones** (✓ y 🗑) y enseña uno u otro con `isVisible`. Cada uno tiene su lambda y la actividad sabe qué hacer con cada uno. Aquí solo hay uno, así que **alguien tiene que decidir** qué hace.

> [!tip] Analogía: el botón del ascensor
> El botón no sabe a qué planta vas: solo avisa de que lo has pulsado. Quien decide es el cuadro de control. Aquí el botón (el adaptador) solo avisa «han pulsado borrar en este producto», y el cuadro de control (el **ViewModel**) mira el estado y decide. Decidir es lógica de UI, y el enunciado exige que esté en el ViewModel.

**Adaptador** (🟡: el `init` de Tasks con **una** lambda en vez de dos):

```kotlin
class MainAdapter(
    private val onDeleteClick: (product: Product) -> Unit,
) : ListAdapter<Product, MainAdapter.ViewHolder>(ProductDiffCallback) {
    // …
        init {
            binding.btnDelete.setOnClickListener {
                val position = bindingAdapterPosition
                if (position != RecyclerView.NO_POSITION) {
                    onDeleteClick(currentList[position])
                }
            }
        }
```

En `bind()` puedes cambiar el icono según el estado, para que se vea qué va a pasar (`btnDelete.setIconResource(…)` si es un `MaterialButton`, o `setImageResource(…)` si es un `ImageView`).

**Actividad:** el adaptador manda **siempre** al ViewModel, sin preguntar nada:

```kotlin
private val adapter: MainAdapter = MainAdapter(
    onDeleteClick = { product -> viewModel.onDeleteClicked(product) },
)
```

**ViewModel:** aquí está el `if`:

```kotlin
fun onDeleteClicked(product: Product) {
    viewModelScope.launch {
        if (product.isDiscontinued) {
            // Ya descatalogado → hay que preguntar antes de borrar (pieza 6)
            _events.send(MainUiEvent.ConfirmDelete(product))
        } else {
            // En stock → se descataloga, con la fecha del cambio (pieza 4)
            repository.updateProduct(product.copy(isDiscontinued = true, date = System.currentTimeMillis()))
        }
    }
}
```

---

### 6. El diálogo lo pide el ViewModel con un evento

**El problema.** En Tasks, la actividad abría el diálogo directamente (`onDeleteClick = { task -> showDeleteConfirmation(task) }`), porque el botón 🗑 **siempre** significaba «borrar». Ahora quien sabe si hay que preguntar es el ViewModel (pieza 5). Pero el ViewModel **no puede** abrir un diálogo: no tiene actividad, y un diálogo necesita una pantalla donde dibujarse.

**La solución.** El ViewModel manda un **evento** a la actividad («pregunta antes de borrar este»), igual que ya hacía con el Snackbar.

> [!tip] Analogía: el camarero y la cocina
> La cocina (ViewModel) no sale al comedor. Si necesita preguntarle algo al cliente, se lo dice al camarero (actividad), que es quien habla con él. El evento es la nota que la cocina le pasa al camarero.

**¿Por qué un evento y no un campo del estado?** El estado es lo que se ve **ahora** (como el marcador de un partido): si giras el móvil, se vuelve a pintar. Un diálogo tiene que salir **una sola vez**. Si lo pusieras en el estado (`showDialog = true`), volvería a salir cada vez que se repinta la pantalla. Para eso está el `Channel` que ya tiene Tasks.

**`MainUiEvent.kt`** (🟢 `ShowMessage` literal + 🔴 un evento más):

```kotlin
sealed interface MainUiEvent {
    // Nuevo: "pregunta antes de borrar este producto"
    data class ConfirmDelete(val product: Product) : MainUiEvent

    data class ShowMessage(
        val message: String,
        val actionText: String? = null,
        val action: (() -> Unit)? = null,
    ) : MainUiEvent
}
```

**`MainActivity.kt`:** `showDeleteConfirmation()` es **literal** de Tasks (con tus strings). Solo añades una rama al `when`:

```kotlin
private fun handleEvent(event: MainUiEvent) {
    when (event) {
        is MainUiEvent.ConfirmDelete -> showDeleteConfirmation(event.product)
        is MainUiEvent.ShowMessage -> showMessage(event)
    }
}
```

> [!warning] Si se te olvida la rama
> Como `MainUiEvent` es `sealed`, el `when` te marca error en cuanto añades `ConfirmDelete` y no lo tratas. Es una ayuda: el compilador te avisa de que falta algo.

**`MainViewModel.kt`:** el botón «Aceptar» del diálogo llama a `onDeleteConfirmed()`, que es el `onDeleteTask()` de Tasks **literal** (borra y manda el Snackbar con deshacer):

```kotlin
// El usuario ya ha aceptado el diálogo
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
```

**El viaje completo de un clic:**

```mermaid
sequenceDiagram
    participant U as Usuario
    participant A as Adaptador
    participant VM as ViewModel
    participant Act as Actividad
    U->>A: pulsa 🗑
    A->>VM: onDeleteClicked(product)
    alt en stock
        VM->>VM: updateProduct(descatalogado)
    else descatalogado
        VM-->>Act: evento ConfirmDelete
        Act->>U: diálogo «¿Eliminar…?»
        U->>Act: Aceptar
        Act->>VM: onDeleteConfirmed(product)
        VM-->>Act: evento ShowMessage
        Act->>U: Snackbar «Eliminado · DESHACER»
    end
```

> [!example]- 🔗 Fuente
> [[07 - Mensajes emergentes#3. Diálogos|Mensajes emergentes → 3. Diálogos]] · [[07 - Mensajes emergentes#2. Snackbar|Mensajes emergentes → 2. Snackbar]] · [[22 - Corutinas|Corutinas]]

---

## Chuleta final

Antes de entregar, repasa:

- [ ] La app arranca: `android:name=".App"` en el manifiesto.
- [ ] La tecla del teclado: `imeOptions` en el XML **y** el `IME_ACTION_…` en `setupAddZone()`, los dos iguales.
- [ ] No se puede guardar vacío: `btnSave.isEnabled` en `render()` + `if (… .isBlank()) return` en el ViewModel.
- [ ] Contador: `getQuantityString(id, n, n)` con `products.size`.
- [ ] Emptyview: con `allProducts.isEmpty()`.
- [ ] Filtro: propiedad calculada en `MainState`, sin otra `@Query`.
- [ ] Colores: siempre `ContextCompat.getColor(…)`.
- [ ] Un botón con dos acciones: el `if` en el ViewModel, no en la actividad.
- [ ] Diálogo: evento `ConfirmDelete` + rama en `handleEvent()`.
- [ ] Deshacer: lee si vuelve **tal cual** o **reiniciado**.
- [ ] Ningún texto escrito a mano en el código: todo con `R.string.…`.

## Relaciones
- [[Práctica 3 - Tasks]]: el proyecto que tendrás abierto.
- [[Guía - Tutorial Tasks paso a paso]]: cada archivo de Tasks explicado desde cero.
- [[Examen 2025-26 - StockKeeper resuelto paso a paso]]: el examen del curso pasado entero, con sus [[Examen 2025-26 - StockKeeper resuelto paso a paso#Fallos típicos sin internet|fallos típicos]].
