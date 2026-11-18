---
asignatura: Optativa
tema: 1-22
tipo: guia
estado: completo
fecha: 2026-11-17
tags:
  - DAM/guia
  - DAM/optativa/android-resumen
---

# Resumen · Todo Android hasta ahora (temas 1–22)

> [!info] Asignatura
> **Optativa** · [[DAM/Programacion_Multimedia_y_Dispositivos_Moviles/Indice|temario en Programación Multimedia y Dispositivos Móviles]] · Android con vistas XML, temas 1–22 (hasta Corutinas) · **en clase: 1–13 → 22 → 18** (+ 15 por encima)

> [!tip] Cómo usar este resumen
> Es el **mapa de todo lo dado**: cada bloque explica la idea, enseña el código mínimo y termina con un `🔗 Fuente` plegado que lleva al apunte completo.
> - Para **hacer un ejercicio** paso a paso, la receta está en [[Guía - Cómo hacer un ejercicio de Android]].
> - Para **repasar**, lee los bloques en orden: cada uno se apoya en el anterior.
> - Al final tienes una **app completa** que junta todas las piezas (bloque 9) y las **trampas típicas** (bloque 10).
> - Cada bloque acaba en un **checkpoint ✏️**: ejercicios cortos para comprobar si te has enterado. Hazlos en papel o en Android Studio **antes** de abrir la solución, que está plegada.

> [!important] 🧭 Ruta seguida en clase (a 2026-11-18)
> El profesor no ha ido en orden: dio los **temas 1–13**, saltó a **22 · Corrutinas** y terminó con **18 · ViewModel**. Ahí se ha quedado por ahora. El **15 · Intents** se vio **por encima**.
>
> | Estudia ✅ | Sáltate de momento ⏭️ |
> | --- | --- |
> | Bloques **0, 1, 2, 3 y 7** · del bloque 5, solo **5.2** y los checkpoints **C5.2** y **C5.4** · del bloque 4, solo **4.2** y el checkpoint **C4.2** (tema 15, visto por encima) · bloque **9** salvo la lista · bloque **10** | **4.1** (14), **4.3** (16), **C4.1** y **C4.3** · **5.1** (17), **5.3** (19) y **5.4** · **C5.1** y **C5.3** · bloque **6** (temas 20–21) |
>
> Orden recomendado para repasar: 1 → 2 → 3 → **7** → **5.2**, igual que en clase (el ViewModel usa `StateFlow` y corrutinas del tema 22). Lo no dado lleva el aviso **⏭️ No dado en clase todavía**; cuando se dé, quita el aviso.

## Índice

- [[#0. La foto completa]]
- [[#1. Fundamentos · temas 1–3]]
	- [[#1.1 La plataforma]]
	- [[#1.2 El proyecto y sus piezas]]
	- [[#1.3 Recursos]]
	- [[#Checkpoint 1 · Fundamentos]] ✏️
- [[#2. Vistas básicas · temas 4–8]]
	- [[#2.1 Texto, botones e imágenes]]
	- [[#2.2 Selección y valores]]
	- [[#2.3 Mensajes emergentes]]
	- [[#2.4 Entrada de texto, foco y teclado]]
	- [[#Checkpoint 2 · Vistas básicas]] ✏️
- [[#3. Layouts y componentes Material · temas 9–13]]
	- [[#3.1 ViewGroups básicos]]
	- [[#3.2 ConstraintLayout]]
	- [[#3.3 Cards, FAB, app bar y menús]]
	- [[#Checkpoint 3 · Layouts y Material]] ✏️
- [[#4. Actividades y navegación · temas 14–16]] (en clase, solo el 15 por encima)
	- [[#4.1 Ciclo de vida y back stack]] ⏭️ no dado
	- [[#4.2 Intents]]
	- [[#4.3 Resultado de una actividad]] ⏭️ no dado
	- [[#Checkpoint 4 · Actividades y navegación]] ✏️
- [[#5. Estado y arquitectura · temas 17–19]] (en clase, solo el 18)
	- [[#5.1 Cambio de configuración]] ⏭️ no dado
	- [[#5.2 ViewModel con StateFlow]]
	- [[#5.3 ViewModel-SavedState]] ⏭️ no dado
	- [[#5.4 Los seis escenarios del ciclo de vida]] ⏭️ no dado
	- [[#Checkpoint 5 · Estado y arquitectura]] ✏️
- [[#6. Listas · temas 20–21]] ⏭️ no dado
	- [[#6.1 RecyclerView y ListAdapter]]
	- [[#6.2 Listas desplegables]]
	- [[#Checkpoint 6 · Listas]] ✏️
- [[#7. Corrutinas y Flow · tema 22]]
	- [[#7.1 Corrutinas]]
	- [[#7.2 Flow, StateFlow y SharedFlow]]
	- [[#Checkpoint 7 · Corrutinas y Flow]] ✏️
- [[#8. Dependencias y permisos]]
- [[#9. Juntándolo todo: una pantalla completa]]
- [[#10. Trampas típicas]]

---

## 0. La foto completa

Todo lo dado cabe en una idea: **el XML dibuja, la actividad reacciona y el ViewModel recuerda**.

```mermaid
flowchart TD
    R["Recursos<br/>strings · colors · dimens · drawables"] --> L["Layout XML<br/>vistas + ViewGroups"]
    L -->|ViewBinding| A["Activity<br/>listeners · setupViews()"]
    A -->|"onX() del usuario"| VM["ViewModel<br/>StateFlow + eventos"]
    VM -->|"state.collect { }"| A
    VM --> Repo["Repositorio / datos<br/>(corrutinas, Flow)"]
    A -->|"Intent / Activity Result"| A2["Otra Activity"]
```

| Bloque | Temas | Pregunta que responde | En clase |
| --- | --- | --- | --- |
| 1. Fundamentos | 1–3 | ¿Qué es un proyecto Android y dónde va cada cosa? | ✅ |
| 2. Vistas básicas | 4–8 | ¿Con qué controles hablo con el usuario? | ✅ |
| 3. Layouts y Material | 9–13 | ¿Cómo coloco las vistas y qué componentes de Material hay? | ✅ |
| 4. Actividades | 14–16 | ¿Cómo vive una pantalla y cómo paso a otra? | Solo el 15, por encima |
| 5. Estado | 17–19 | ¿Cómo no pierdo datos al girar el móvil o si Android mata la app? | Solo el 18 (3.º) |
| 6. Listas | 20–21 | ¿Cómo muestro muchos elementos? | ⏭️ |
| 7. Corrutinas | 22 | ¿Cómo hago trabajo lento sin congelar la pantalla? | ✅ (2.º) |

Orden en clase: 1–13 → 22 → 18.

---

## 1. Fundamentos · temas 1–3

### 1.1 La plataforma

- **Android** es un sistema operativo móvil sobre el **núcleo Linux**, abierto, en el que las apps se escriben en **Kotlin** (o Java) con el **Android SDK**. Una app se instala como **APK**.
- Cada versión tiene un **nivel de API** (API 21, 33, 36…). La **API mínima** (`minSdk`) decide en qué móviles se puede instalar; en el curso usamos **API 27**.
- **Fragmentación**: conviven muchas versiones y capas de fabricante. Google lo suaviza con Play Services y las **librerías de compatibilidad** (AndroidX, Material).
- **Android Studio** (basado en IntelliJ) trae Gradle, Lint, el editor visual de *layouts* y el **SDK Manager**.
- Para probar: un **emulador** (AVD, en `Device Manager`) o un **móvil real** con la *Depuración USB* activada (se desbloquean las opciones de desarrollo pulsando 7 veces en «Número de compilación»).

> [!example]- 🔗 Fuente
> [[01 - Introducción a la programación para Android#1. ¿Qué es Android?|01 · ¿Qué es Android?]] · [[01 - Introducción a la programación para Android#3. Versiones y distribución de uso|01 · Versiones]] · [[01 - Introducción a la programación para Android#6. Emulador|01 · Emulador]] · [[01 - Introducción a la programación para Android#8. Ejecución en dispositivo físico|01 · Dispositivo físico]]

### 1.2 El proyecto y sus piezas

Se crea con la plantilla **Empty Views Activity** (la *Empty Activity* es Jetpack Compose, otra cosa).

| Pieza | Dónde | Para qué |
| --- | --- | --- |
| Actividad | `java/…/MainActivity.kt` | Una pantalla; aquí va el Kotlin. Hereda de `AppCompatActivity`, que a su vez es un `Context`. |
| *Layout* | `res/layout/main_activity.xml` | Árbol de vistas con **una sola raíz**. |
| Recursos | `res/values/`, `res/drawable/`… | Textos, colores, medidas, imágenes. |
| Manifiesto | `AndroidManifest.xml` | Declara las actividades (y demás componentes) y los permisos. |
| Gradle | `app/build.gradle.kts` · `libs.versions.toml` | `applicationId`, `minSdk`, `targetSdk`, `compileSdk` y dependencias. |

- **Componentes** de una app: *Activity*, *Service*, *BroadcastReceiver* y *ContentProvider*. En el curso solo usamos actividades.
- **`View` y `ViewGroup`**: una `View` es un control (`TextView`, `Button`); un `ViewGroup` es una vista que contiene otras (`LinearLayout`).
- Toda vista hija lleva **`android:layout_width`** y **`android:layout_height`**: `match_parent` (todo el padre), `wrap_content` (lo justo) o un tamaño en `dp`.
- **`padding`** = espacio por dentro; **`layout_margin`** = espacio por fuera.
- *Namespaces*: `android:` (del *framework*), `app:` (de librerías como Material o ConstraintLayout) y `tools:` (solo para el editor, no llega a la app).
- **La clase `R`** se genera sola: cada recurso tiene un id `Int` (`R.string.x`, `R.id.btnLogin`). En XML se usa `@string/x`; el `+` de `@+id/x` crea el id si no existe.

**ViewBinding** sustituye a `findViewById()` (que puede dar `null` o `ClassCastException`). Se activa en `app/build.gradle.kts` con `buildFeatures { viewBinding = true }` y genera una clase por *layout*: `main_activity.xml` → `MainActivityBinding`. El esqueleto de toda actividad del curso:

```kotlin
class MainActivity : AppCompatActivity() {

    // Da acceso a todas las vistas con id del layout; lazy porque layoutInflater
    // aún no está listo cuando se construye la actividad
    private val binding: MainActivityBinding by lazy {
        MainActivityBinding.inflate(layoutInflater)
    }

    // Configura las vistas y asigna los listeners
    private fun setupViews() {
        binding.btnAccept.setOnClickListener { /* acción */ }
    }

    // Punto de entrada: Android lo llama al abrir la pantalla
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)
        setupViews()
    }
}
```

> [!example]- 🔗 Fuente
> [[02 - Creación de un proyecto#2. Estructura de un proyecto|02 · Estructura de un proyecto]] · [[02 - Creación de un proyecto#3. Componentes en una aplicación Android|02 · Componentes]] · [[02 - Creación de un proyecto#4. Contexto|02 · Contexto]] · [[02 - Creación de un proyecto#6. Especificación XML de layout|02 · Layout XML]] · [[02 - Creación de un proyecto#9. Namespaces XML en Android|02 · Namespaces]] · [[02 - Creación de un proyecto#11. Recursos y la clase R|02 · Recursos y R]] · [[02 - Creación de un proyecto#14. ViewBinding|02 · ViewBinding]]

### 1.3 Recursos

Todo lo que sea texto, color o medida va en `res/` con nombre, nunca escrito a mano: así se traduce o cambia en un solo sitio. Convención del curso: prefijo de la pantalla (`main_btnLogin`).

| Recurso | XML | Desde Kotlin |
| --- | --- | --- |
| Cadena | `<string name="main_title">Hola</string>` | `getString(R.string.main_title)` |
| Cadena con parámetros | `<string name="main_greet">Hola, %1$s. Tienes %2$d años</string>` | `getString(R.string.main_greet, name, age)` |
| Plural | `<plurals>` con `<item quantity="one">` / `"other"` | `resources.getQuantityString(R.plurals.x, n, n)` |
| Entero | `<integer name="x">2</integer>` | `resources.getInteger(R.integer.x)` |
| Color | `<color name="x">#AA8862</color>` | `ContextCompat.getColor(this, R.color.x)` |
| Dimensión | `<dimen name="x">16dp</dimen>` | `@dimen/x` en el XML |
| *Drawable* | archivo en `res/drawable/` (o *Vector Asset*) | `R.drawable.x` |

- Medidas: **`dp`** para tamaños, **`sp`** para texto, nunca `px`.
- Un **estilo** (`<style name="…" parent="…">` con `<item>`) agrupa atributos y se aplica con `style="@style/x"` (sin `android:`). Un **tema** es un estilo aplicado a toda la app o actividad con `android:theme`, normalmente heredando de `Theme.Material3…`.

> [!example]- 🔗 Fuente
> [[03 - Recursos#5. Recursos de cadena|03 · Cadenas]] · [[03 - Recursos#6. Recursos de cadena con parámetros|03 · Cadenas con parámetros]] · [[03 - Recursos#7. Recursos de plural|03 · Plurales]] · [[03 - Recursos#10. Recursos de dimensión|03 · Dimensiones]] · [[03 - Recursos#11. Recursos de estilo|03 · Estilos]] · [[03 - Recursos#12. Recursos de tema|03 · Temas]] · Ejercicio: [[03.1 - Ejercicios 3 Recursos]]

### Checkpoint 1 · Fundamentos

> [!question] ✏️ C1.1 · El esqueleto de memoria
> Tienes una actividad `LoginActivity` cuyo *layout* es `login_activity.xml`. Escribe la clase con su propiedad `binding` y su `onCreate()`, sin mirar arriba.

> [!success]- Solución
> **`app/src/main/java/[paquete]/LoginActivity.kt`**
>
> ```kotlin
> class LoginActivity : AppCompatActivity() {
>
>     // La clase de binding se llama como el layout: login_activity → LoginActivityBinding
>     private val binding: LoginActivityBinding by lazy {
>         LoginActivityBinding.inflate(layoutInflater)
>     }
>
>     override fun onCreate(savedInstanceState: Bundle?) {
>         super.onCreate(savedInstanceState)
>         setContentView(binding.root)
>     }
> }
> ```
> **Revisa:** ¿has puesto `by lazy`? (sin él, `layoutInflater` aún no existe). ¿`super.onCreate` lo primero? ¿`setContentView(binding.root)` y **no** `R.layout.login_activity`?

> [!question] ✏️ C1.2 · Cadena con parámetros
> En `lblWelcome` quieres mostrar «Hola, Ana. Tienes 3 mensajes», con el nombre y el número variables. Escribe el recurso de `strings.xml` y la línea de Kotlin que lo muestra.

> [!success]- Solución
> **`app/src/main/res/values/strings.xml`**
>
> ```xml
> <string name="login_welcome">Hola, %1$s. Tienes %2$d mensajes</string>
> ```
>
> **`app/src/main/java/[paquete]/LoginActivity.kt`** (dentro de una función, p. ej. `setupViews()`)
>
> ```kotlin
> binding.lblWelcome.text = getString(R.string.login_welcome, "Ana", 3)
> ```
> `%1$s` es el primer parámetro y es texto; `%2$d` es el segundo y es entero. No se concatena (`"Hola, " + name`) porque así no se puede traducir ni cambiar el orden. **Extra:** para que diga «1 mensaje» en singular, sería un `<plurals>` con `getQuantityString()`.

> [!question] ✏️ C1.3 · Preguntas rápidas
> 1. Quieres que un `TextView` muestre «Ejemplo» **solo en el editor de diseño**, no en la app. ¿Qué atributo usas?
> 2. Quieres separar un botón del campo de texto que tiene encima. ¿`padding` o `layout_margin`?
> 3. ¿`textSize="18dp"` o `"18sp"`? ¿Por qué?
> 4. ¿Qué hace el `+` en `@+id/btnLogin`?

> [!success]- Solución
> Los cuatro van en el *layout*: **`app/src/main/res/layout/login_activity.xml`**.
>
> 1. `tools:text="Ejemplo"`: el *namespace* `tools:` solo existe para el editor.
> 2. `layout_margin` (`layout_marginTop`): es espacio **por fuera**. El `padding` es por dentro, entre el borde y el contenido.
> 3. `sp`: escala con el tamaño de letra que el usuario tenga configurado. `dp` es para tamaños de vistas.
> 4. Crea el recurso de id si aún no existe. Para referirte a un id ya creado (por ejemplo en `ConstraintLayout`) basta `@id/…`.

---

## 2. Vistas básicas · temas 4–8

### 2.1 Texto, botones e imágenes

| Vista | Para qué | Lo esencial |
| --- | --- | --- |
| `TextView` | Mostrar texto | `android:text`, `textAppearance`, `tools:text`; en Kotlin `setText(R.string.x)` o `text = "…"` |
| `Button` | Acción | Es un `MaterialButton`; `app:icon`, estilos `Widget.Material3.Button.*` |
| `ImageView` | Imagen | `android:src`, `scaleType="centerCrop"`, `contentDescription`; `setImageResource(R.drawable.x)` |
| `ShapeableImageView` | Imagen con forma | `app:shapeAppearanceOverlay` (círculo, esquinas) y `app:strokeWidth` |
| `EditText` | Escribir | `inputType`, `hint`, `maxLength`; `text` es `Editable` → leer con `text.toString()`, escribir con `setText()` |
| `TextInputLayout` + `TextInputEditText` | Campo Material | *Hint* flotante, `error`, contador, iconos (`password_toggle`, `clear_text`), prefijo/sufijo |

- **Listeners**: `binding.btn.setOnClickListener { … }`. Se puede pasar una lambda gracias a la **conversión SAM** (interfaz con un único método); si la interfaz tiene varios, hace falta `object : …`.
- **Imágenes de Internet** con **Coil**: `binding.img.load(url) { crossfade(true) }`, más el permiso `INTERNET`.

> [!example]- 🔗 Fuente
> [[04 - Vistas básicas I#1. TextView|04 · TextView]] · [[04 - Vistas básicas I#2. Button|04 · Button]] · [[04 - Vistas básicas I#3. Listeners|04 · Listeners]] · [[04 - Vistas básicas I#4. ImageView|04 · ImageView]] · [[04 - Vistas básicas I#5. Carga de imágenes desde Internet|04 · Coil]] · [[04 - Vistas básicas I#7. TextInputLayout|04 · TextInputLayout]] · Ejercicio: [[04.1 - Ejercicios 4 Vistas básicas I]]

### 2.2 Selección y valores

| Vista | Para qué | Lo esencial |
| --- | --- | --- |
| `CheckBox` / `MaterialCheckBox` | Sí / no | `isChecked`, `toggle()`, `setOnCheckedChangeListener`; Material admite `checkedState="indeterminate"` |
| *Toggle icon button* | Icono que cambia (♡ / ♥) | `android:button="@drawable/sl_…"` con un `<selector>` por `state_checked` |
| `MaterialSwitch` | Interruptor | Mismos métodos que `CheckBox` (no usar el `Switch` antiguo) |
| `RadioGroup` + `RadioButton` | Una opción de varias | `checkedRadioButtonId` (`-1` si ninguno), `check()`, `clearCheck()` |
| `MaterialButtonToggleGroup` | Grupo de botones marcables | `app:singleSelection`, `app:selectionRequired`, `addOnButtonCheckedListener` |
| `LinearProgressIndicator` / `CircularProgressIndicator` | Progreso | Determinado (`max`, `progress`) o `indeterminate="true"`; no usar `ProgressBar` |
| `Slider` | Un `Float` de un rango | `valueFrom`, `valueTo`, `value`, `stepSize` (discreto), `addOnChangeListener` |
| `RangeSlider` | Un subrango | Dos *thumbs*; `values: List<Float>`; `setLabelFormatter` para la etiqueta |

> [!example]- 🔗 Fuente
> [[05 - Vistas básicas II#1. CheckBox|05 · CheckBox]] · [[05 - Vistas básicas II#3. Switch|05 · Switch]] · [[05 - Vistas básicas II#4. RadioButton y RadioGroup|05 · RadioGroup]] · [[05 - Vistas básicas II#5. MaterialButtonToggleGroup|05 · ToggleGroup]] · [[06 - Vistas básicas III#1. Indicadores de progreso|06 · Progreso]] · [[06 - Vistas básicas III#2. Slider|06 · Slider]] · [[06 - Vistas básicas III#3. RangeSlider|06 · RangeSlider]]

### 2.3 Mensajes emergentes

| Mensaje | Cuándo | Código |
| --- | --- | --- |
| `Toast` | Aviso breve, sin acción | `Toast.makeText(this, R.string.x, Toast.LENGTH_SHORT).show()` |
| `Snackbar` | Aviso con **una** acción (deshacer, ver…) | `Snackbar.make(binding.root, R.string.x, Snackbar.LENGTH_LONG).setAction(R.string.y) { … }.show()` |
| Diálogo | Preguntar o informar | `MaterialAlertDialogBuilder(this).setTitle(…).setMessage(…).setPositiveButton(…) { _, _ -> … }.create().show()` |
| `MaterialDatePicker` | Elegir fecha | `…Builder.datePicker().build().show(supportFragmentManager, tag)`; devuelve un `Long` en ms UTC |
| `MaterialTimePicker` | Elegir hora | `hour` y `minute` del *picker* |

- Un diálogo tiene hasta **tres botones** (positivo, negativo, neutral) y su contenido puede ser un mensaje, una lista (`setItems`) o una elección única/múltiple (`setSingleChoiceItems` / `setMultiChoiceItems`).
- El Snackbar avisa de por qué se cerró (`DISMISS_EVENT_SWIPE`, `_ACTION`, `_TIMEOUT`, `_MANUAL`) en `onDismissed()` de su `addCallback`.

> [!example]- 🔗 Fuente
> [[07 - Mensajes emergentes#1. Toast|07 · Toast]] · [[07 - Mensajes emergentes#2. Snackbar|07 · Snackbar]] · [[07 - Mensajes emergentes#3. Diálogos|07 · Diálogos]] · Práctica: [[Práctica 2 - Login con Snackbar y diálogo]]

### 2.4 Entrada de texto, foco y teclado

- **Foco**: solo una vista lo tiene a la vez. `requestFocus()`, `<requestFocus/>` en XML, orden con `android:nextFocusDown`… y `setOnFocusChangeListener { _, hasFocus -> … }`.
- **Teclado virtual**: en el manifiesto, `android:windowSoftInputMode` (`stateVisible` para abrirlo al empezar; `adjustResize` / `adjustPan` para que no tape las vistas). Para abrirlo/cerrarlo por código se usan *extension functions* con `InputMethodManager` (`hideSoftKeyboard()`).
- **Tecla de acción** del teclado: `android:imeOptions="actionDone"` y `setOnEditorActionListener { _, _, _ -> login(); true }` (devuelve `true` si consume el evento).
- **Reaccionar mientras se escribe**: `TextWatcher` tiene tres métodos (no admite lambda), así que se usa el atajo `doAfterTextChanged { … }`.

> [!warning] Listeners de texto y restauración
> Al recrear la actividad, `onRestoreInstanceState()` vuelve a poner el texto **entre `onStart()` y `onResume()`**. Si el *listener* se asigna en `onCreate()`, saltará al restaurar; si no quieres eso, asígnalo en `onResume()` y quítalo en `onPause()`.

> [!example]- 🔗 Fuente
> [[08 - Gestión de la entrada de texto#1. Gestión del foco|08 · Foco]] · [[08 - Gestión de la entrada de texto#2. Gestión del teclado virtual|08 · Teclado virtual]] · [[08 - Gestión de la entrada de texto#3. ImeOptions|08 · ImeOptions]] · [[08 - Gestión de la entrada de texto#4. Gestión de la escritura|08 · Escritura]] · Ejercicio: [[08.1 - Ejercicios 8 Gestión de la entrada de texto]] · Prácticas: [[Práctica 0 - Marco Polo]] · [[Práctica 1 - BMI]]

### Checkpoint 2 · Vistas básicas

> [!question] ✏️ C2.1 · Guardar con validación
> Tienes un `TextInputLayout` `tilName` con su `TextInputEditText` `txtName`, y un botón `btnSave`. Al pulsar el botón **o la tecla «Hecho» del teclado**:
> - Si el nombre está vacío, el campo muestra el error «Obligatorio».
> - Si no, se quita el error y sale un Snackbar «Guardado» con la acción «Deshacer», que vacía el campo.
>
> Escribe lo que va en el XML del campo y las funciones de la actividad, en orden de uso.

> [!success]- Solución
> **`app/src/main/res/values/strings.xml`**
>
> ```xml
> <string name="main_required">Obligatorio</string>
> <string name="main_saved">Guardado</string>
> <string name="main_undo">Deshacer</string>
> ```
>
> **`app/src/main/res/layout/main_activity.xml`** (atributos del `TextInputEditText` `txtName`)
>
> ```xml
> android:inputType="text"
> android:imeOptions="actionDone"
> ```
>
> **`app/src/main/java/[paquete]/MainActivity.kt`**
>
> ```kotlin
> // Acción del Snackbar: vacía el campo
> private fun undoSave() {
>     binding.txtName.setText("")
> }
>
> // Valida y, si todo está bien, confirma con un Snackbar
> private fun save() {
>     val name = binding.txtName.text.toString().trim()
>     if (name.isEmpty()) {
>         binding.tilName.error = getString(R.string.main_required)
>     } else {
>         binding.tilName.error = null
>         Snackbar.make(binding.root, R.string.main_saved, Snackbar.LENGTH_LONG)
>             .setAction(R.string.main_undo) { undoSave() }
>             .show()
>     }
> }
>
> private fun setupViews() {
>     binding.btnSave.setOnClickListener { save() }
>     // true = el evento queda consumido
>     binding.txtName.setOnEditorActionListener { _, _, _ ->
>         save()
>         true
>     }
> }
> ```
> **Revisa:** el error se pone en el **`TextInputLayout`** (`tilName`), no en el campo. `text` es un `Editable`: se lee con `toString()` y se escribe con `setText()`. Y sin `.show()` el Snackbar no aparece.

> [!question] ✏️ C2.2 · ¿Qué vista uso?
> 1. Elegir la talla S, M o L (solo una).
> 2. Aceptar las condiciones de uso.
> 3. Activar o desactivar las notificaciones.
> 4. Elegir el volumen, de 0 a 100, de 10 en 10.
> 5. Elegir un rango de precios, de 20 € a 80 €.
> 6. Mostrar que se está descargando algo sin saber cuánto falta.

> [!success]- Solución
> Todas se declaran en **`app/src/main/res/layout/main_activity.xml`**; sus *listeners* van en `setupViews()` de **`MainActivity.kt`**.
>
> 1. `RadioGroup` con tres `RadioButton` (o un `MaterialButtonToggleGroup` con `app:singleSelection="true"`).
> 2. `CheckBox`.
> 3. `MaterialSwitch`.
> 4. `Slider` con `valueFrom="0"`, `valueTo="100"` y `stepSize="10"`.
> 5. `RangeSlider`: dos *thumbs*, y `values` es una `List<Float>`.
> 6. `LinearProgressIndicator` o `CircularProgressIndicator` con `android:indeterminate="true"`.

> [!question] ✏️ C2.3 · ¿Toast, Snackbar o diálogo?
> 1. «¿Seguro que quieres borrar la foto?», con *Borrar* y *Cancelar*.
> 2. «Foto borrada», con la opción de *Deshacer*.
> 3. «Copiado al portapapeles», sin acción.

> [!success]- Solución
> Los tres se crean desde el Kotlin, en **`app/src/main/java/[paquete]/MainActivity.kt`**: no tienen *layout* propio. Sus textos van en **`res/values/strings.xml`**.
>
> 1. **Diálogo** (`MaterialAlertDialogBuilder`): hay que decidir, con botón positivo y negativo.
> 2. **Snackbar**: tiene **una** acción.
> 3. **Toast**: aviso breve, sin acción.

---

## 3. Layouts y componentes Material · temas 9–13

### 3.1 ViewGroups básicos

| ViewGroup | Cómo coloca | Atributos clave |
| --- | --- | --- |
| `FrameLayout` | **Apila** las hijas; la última se pinta encima | `android:layout_gravity="bottom\|end"` |
| `LinearLayout` | En **fila** (`horizontal`, por defecto) o **columna** (`vertical`) | `orientation`, `layout_weight` (con tamaño `0dp`) |
| `NestedScrollView` | Añade *scroll* a su **único** hijo | `android:fillViewport="true"`, `smoothScrollTo(x, y)` |

> [!warning] `gravity` ≠ `layout_gravity`
> `android:gravity` coloca el **contenido dentro** de la vista; `android:layout_gravity` coloca **la vista dentro de su padre**. Y anidar muchos `LinearLayout` es ineficiente: para *layouts* complejos, `ConstraintLayout`.

> [!example]- 🔗 Fuente
> [[09 - ViewGroups básicos#1. FrameLayout|09 · FrameLayout]] · [[09 - ViewGroups básicos#2. NestedScrollView|09 · NestedScrollView]] · [[09 - ViewGroups básicos#3. LinearLayout|09 · LinearLayout]]

### 3.2 ConstraintLayout

Coloca cada vista con **restricciones** (anclajes) respecto al padre o a sus hermanas, sin anidar. Sin restricciones, la vista acaba en `[0, 0]`.

```xml
<Button
    android:id="@+id/btnAccept"
    android:layout_width="0dp"
    android:layout_height="wrap_content"
    android:layout_marginTop="@dimen/main_margin"
    app:layout_constraintTop_toBottomOf="@id/tilName"
    app:layout_constraintStart_toStartOf="parent"
    app:layout_constraintEnd_toEndOf="parent" />
```

| Concepto | Atributo | Idea |
| --- | --- | --- |
| Anclar | `layout_constraint<Lado>_to<Lado>Of="parent\|id"` | Dos anclajes opuestos ⇒ la vista se **centra** entre ellos |
| Texto alineado | `layout_constraintBaseline_toBaselineOf` | Alinea las líneas base de dos textos |
| *Bias* | `layout_constraintHorizontal_bias="0.3"` | Por defecto `0.5`; menos tira a la izquierda/arriba |
| Tamaño | `0dp` (*match_constraints*) | El tamaño lo deciden las restricciones (`match_parent` no se usa aquí) |
| *Chain* | `layout_constraintHorizontal_chainStyle` | `spread` (defecto), `spread_inside`, `packed`; pesos con `_weight` |
| Proporción | `layout_constraintDimensionRatio="h,16:9"` | Necesita una dimensión a `0dp` |
| *Guideline* | `<Guideline>` + `layout_constraintGuide_percent` | Línea invisible para alinear |
| *Barrier* | `<Barrier>` + `barrierDirection` + `constraint_referenced_ids` | Borde que se mueve con la vista más grande del grupo |

> [!example]- 🔗 Fuente
> [[10 - ConstraintLayout#2. Restricciones|10 · Restricciones]] · [[10 - ConstraintLayout#8. Tendencia a un lado (bias)|10 · Bias]] · [[10 - ConstraintLayout#9. Tamaño de las vistas hijas|10 · Tamaño]] · [[10 - ConstraintLayout#10. Chains|10 · Chains]] · [[10 - ConstraintLayout#12. Alineación con una línea guía (guideline)|10 · Guideline]] · [[10 - ConstraintLayout#13. Barriers|10 · Barriers]]

### 3.3 Cards, FAB, app bar y menús

- **`MaterialCardView`**: tarjeta (hereda de `FrameLayout`); dentro, un `ConstraintLayout` como único hijo. Para que se pueda seleccionar: `clickable`, `focusable` y `checkable`.
- **`FloatingActionButton`**: la acción principal de la pantalla. `app:srcCompat` para el icono, `app:fabSize`, `show()` / `hide()` con animación.
- **App bar** con **`MaterialToolbar`**: icono de navegación · título · ítems de acción · menú *overflow* (⋮).
  - XML: `app:title`, `app:navigationIcon`, `app:menu="@menu/main"`, altura `?attr/actionBarSize`.
  - Kotlin: `setNavigationOnClickListener { … }` y `setOnMenuItemClickListener { item -> when (item.itemId) { … } }`.
  - Con *edge to edge*, `android:fitsSystemWindows="true"` para no quedar debajo de la barra de estado.
- **Recursos de menú** (`res/menu/*.xml`): `<menu>` → `<item>` (con `id`, `icon`, `title`) y `<group>`. En la app bar, `app:showAsAction="ifRoom|withText"`, `never` (al *overflow*) o `always`.
- **`PopupMenu(context, view)`**: menú anclado a una vista → `inflate(R.menu.x)`, `setOnMenuItemClickListener`, `show()`.

> [!example]- 🔗 Fuente
> [[11 - Cards y FABs#1. MaterialCardView|11 · MaterialCardView]] · [[11 - Cards y FABs#2. FloatingActionButton|11 · FAB]] · [[12 - App bar#2. MaterialToolbar|12 · MaterialToolbar]] · [[13 - Menús#1. Recursos de menú|13 · Recursos de menú]] · [[13 - Menús#2. Atributos para ítems de menú de una app bar|13 · showAsAction]] · [[13 - Menús#3. Popup menu|13 · Popup menu]]

### Checkpoint 3 · Layouts y Material

> [!question] ✏️ C3.1 · Pantalla de chat con ConstraintLayout
> Dentro de un `ConstraintLayout`:
> - `btnSend` va **abajo del todo**, ocupa todo el ancho y tiene un margen.
> - `txtMessages` ocupa **todo el espacio que queda encima** del botón.
>
> Escribe los atributos de tamaño y restricciones de las dos vistas.

> [!success]- Solución
> **`app/src/main/res/layout/main_activity.xml`** (dentro del `ConstraintLayout` raíz; `main_margin` en `res/values/dimens.xml` y `main_send` en `res/values/strings.xml`)
>
> ```xml
> <TextView
>     android:id="@+id/txtMessages"
>     android:layout_width="0dp"
>     android:layout_height="0dp"
>     app:layout_constraintTop_toTopOf="parent"
>     app:layout_constraintBottom_toTopOf="@id/btnSend"
>     app:layout_constraintStart_toStartOf="parent"
>     app:layout_constraintEnd_toEndOf="parent" />
>
> <Button
>     android:id="@+id/btnSend"
>     android:layout_width="0dp"
>     android:layout_height="wrap_content"
>     android:layout_margin="@dimen/main_margin"
>     android:text="@string/main_send"
>     app:layout_constraintBottom_toBottomOf="parent"
>     app:layout_constraintStart_toStartOf="parent"
>     app:layout_constraintEnd_toEndOf="parent" />
> ```
> **Revisa:** «todo el ancho» es `0dp` con los dos lados anclados al padre, **no** `match_parent`. El alto de los mensajes también es `0dp`: arriba se ancla al padre y abajo al botón.

> [!question] ✏️ C3.2 · Menú de la app bar
> La `MaterialToolbar` `toolbar` debe tener un ítem «Buscar» con icono, visible si cabe, y un ítem «Ajustes» siempre dentro del menú de los tres puntos. Escribe `res/menu/main.xml` y el *listener*, que llama a `search()` y a `openSettings()`.

> [!success]- Solución
> **`app/src/main/res/menu/main.xml`** (la carpeta `menu/` se crea con `New → Android Resource File → Menu`)
>
> ```xml
> <menu xmlns:android="http://schemas.android.com/apk/res/android"
>     xmlns:app="http://schemas.android.com/apk/res-auto">
>
>     <item
>         android:id="@+id/mnuSearch"
>         android:icon="@drawable/ic_search"
>         android:title="@string/main_search"
>         app:showAsAction="ifRoom" />
>
>     <item
>         android:id="@+id/mnuSettings"
>         android:title="@string/main_settings"
>         app:showAsAction="never" />
> </menu>
> ```
> **`app/src/main/res/layout/main_activity.xml`** (en la `MaterialToolbar` `toolbar`)
>
> ```xml
> app:menu="@menu/main"
> ```
>
> **`app/src/main/java/[paquete]/MainActivity.kt`** (dentro de `setupViews()`)
>
> ```kotlin
> binding.toolbar.setOnMenuItemClickListener { item ->
>     when (item.itemId) {
>         R.id.mnuSearch -> { search(); true }
>         R.id.mnuSettings -> { openSettings(); true }
>         else -> false
>     }
> }
> ```
> `showAsAction` usa el *namespace* `app:`, porque es de la librería. El *listener* devuelve `true` si ha atendido el ítem.

> [!question] ✏️ C3.3 · ¿gravity o layout_gravity?
> En un `LinearLayout` vertical:
> 1. Un `Button` con `wrap_content` debe quedar centrado en horizontal.
> 2. Un `TextView` con `match_parent` debe tener su texto centrado.
> 3. Dos botones en una fila (`LinearLayout` horizontal) deben repartirse el ancho a partes iguales.

> [!success]- Solución
> Todo va en el *layout*: **`app/src/main/res/layout/main_activity.xml`**.
>
> 1. `android:layout_gravity="center_horizontal"` **en el botón**: mueve la vista dentro del padre.
> 2. `android:gravity="center"` **en el TextView**: mueve el contenido dentro de la vista. `layout_gravity` no haría nada, porque ya ocupa todo el ancho.
> 3. Los dos con `android:layout_width="0dp"` y `android:layout_weight="1"`.

---

## 4. Actividades y navegación · temas 14–16

> [!important] En clase, solo el tema 15 (por encima)
> Estudia **4.2 · Intents** y el checkpoint **C4.2**. El 4.1 (tema 14), el 4.3 (tema 16), el C4.1 y el C4.3 aún no se han dado.

### 4.1 Ciclo de vida y back stack

> [!warning] ⏭️ No dado en clase todavía
> Tema 14. Sáltalo de momento.

Android (no tú) crea y destruye las actividades, y avisa de cada cambio llamando a un *hook method*:

```mermaid
stateDiagram-v2
    [*] --> Creada: onCreate(bundle)
    Creada --> Visible: onStart()
    Visible --> Interactiva: onResume()
    Interactiva --> Visible: onPause()
    Visible --> Parada: onStop()
    Parada --> Visible: onRestart() + onStart()
    Parada --> [*]: onDestroy()
```

| Método | Qué significa | Qué se hace ahí |
| --- | --- | --- |
| `onCreate(bundle)` | Se crea (el `Bundle` es `null` si es nueva) | Inflar vistas, `setupViews()`, leer el *intent* |
| `onStart` / `onStop` | Pasa a ser / deja de ser **visible** | Empezar / parar lo relacionado con la UI |
| `onResume` / `onPause` | Pasa a ser / deja de ser **interactiva** | Coger / soltar recursos exclusivos (cámara…) |
| `onDestroy` | Se destruye | Liberar memoria |

- `onStop()` es el **último método seguro**: guarda ahí los datos permanentes (`isFinishing()` dice si se está cerrando de verdad).
- Una **tarea** tiene una **back stack** (pila) de actividades: abrir una la apila; **Back** (o `finish()`) saca y destruye la de la cima. Al pasar a segundo plano, la pila se mantiene.
- Personalizar Back: `onBackPressedDispatcher.addCallback(this, true) { … }` (el *callback* solo actúa si está `enabled`).

> [!example]- 🔗 Fuente
> [[14 - Actividades y tareas#1. Ciclo de vida de una actividad|14 · Ciclo de vida]] · [[14 - Actividades y tareas#5. Tarea y back stack|14 · Back stack]] · [[14 - Actividades y tareas#7. Personalización de la navegación con la tecla Atrás|14 · Tecla Atrás]]

### 4.2 Intents

Un **`Intent`** es un mensaje asíncrono que pide una acción a otro componente. Se envía con `startActivity()`.

| Tipo | Destinatario | Ejemplo |
| --- | --- | --- |
| **Implícito** | Lo elige el sistema según los `<intent-filter>` (o un *chooser* si hay varios) | `Intent(Intent.ACTION_VIEW, Uri.parse("https://…"))` · `ACTION_DIAL`, `ACTION_SEND`… |
| **Explícito** | Una clase concreta de tu app | `Intent(this, DetailActivity::class.java)` |

- Si nadie atiende un implícito salta `ActivityNotFoundException`: captúrala o comprueba antes con `resolveActivity(packageManager)`.
- Los datos viajan como **extras** (pares clave-valor). La convención del curso es encapsular el *intent* en un **`newIntent()` del `companion object`** de la actividad destino, y leer los extras en ella con `by lazy`:

```kotlin
class DetailActivity : AppCompatActivity() {

    // Extra obligatorio: si no llega, se lanza una excepción
    private val name: String by lazy {
        intent?.getStringExtra(EXTRA_NAME)
            ?: throw IllegalArgumentException("DetailActivity needs to receive name as extra")
    }

    // ...

    companion object {
        const val EXTRA_NAME = "EXTRA_NAME"

        // Quien quiera abrir esta pantalla solo necesita llamar a esta función
        fun newIntent(context: Context, name: String): Intent =
            Intent(context, DetailActivity::class.java)
                .putExtras(bundleOf(EXTRA_NAME to name))
    }
}

// Desde MainActivity
startActivity(DetailActivity.newIntent(this, "Ana"))
```

> [!example]- 🔗 Fuente
> [[15 - Intents#1. Intent|15 · Intent]] · [[15 - Intents#2. Intents implícitos|15 · Implícitos]] · [[15 - Intents#3. Intents explícitos|15 · Explícitos]] · [[15 - Intents#4. Recepción de un intent|15 · Recepción]]

### 4.3 Resultado de una actividad

> [!warning] ⏭️ No dado en clase todavía
> Tema 16. Sáltalo de momento.

Para abrir una pantalla **y recibir algo de vuelta** se usa la **Activity Result API** (`activity-ktx`), en cuatro piezas:

```kotlin
// 1. Llamadora: registrar el callback (como propiedad, antes de que la actividad arranque)
private val dateSelectionCall =
    registerForActivityResult(StartActivityForResult()) { result ->
        if (result.resultCode == RESULT_OK && result.data != null) {
            val day = result.data!!.getIntExtra(DateSelectionActivity.EXTRA_DAY, 1)
            // ...
        }
    }

// 2. Llamadora: lanzar la llamada
dateSelectionCall.launch(DateSelectionActivity.newIntent(this, day, month, year))

// 3. Llamada: preparar el resultado y cerrarse (Intent() sin destinatario)
setResult(RESULT_OK, Intent().putExtras(bundleOf(EXTRA_DAY to day)))
finish()
```

- Si la llamada se cierra sin `setResult()`, llega `RESULT_CANCELED` con `data` a `null`.
- Un **contrato personalizado** (`ActivityResultContract<I, O>` con `createIntent()` y `parseResult()`) esconde los *intents* y da seguridad de tipos.

> [!example]- 🔗 Fuente
> [[16 - Resultado de una actividad#2. Registro del callback en la actividad llamadora|16 · Registro del callback]] · [[16 - Resultado de una actividad#3. Realización de la llamada en la actividad llamadora|16 · Llamada]] · [[16 - Resultado de una actividad#5. Preparación del resultado en la actividad llamada|16 · Preparar el resultado]] · [[16 - Resultado de una actividad#7. Contrato personalizado|16 · Contrato personalizado]]

### Checkpoint 4 · Actividades y navegación

> [!warning] ⏭️ No dado en clase todavía
> C4.1 es del tema 14: sáltalo y ve directo al C4.2.

> [!question] ✏️ C4.1 · Ordena el ciclo de vida
> Abres la app, pulsas **Home** y luego vuelves a ella desde recientes. Escribe, en orden, todos los métodos del ciclo de vida que se ejecutan.

> [!success]- Solución
> 1. **Abrir:** `onCreate()` → `onStart()` → `onResume()`.
> 2. **Home:** `onPause()` → `onStop()` (y el sistema llama a `onSaveInstanceState()` por si mata el proceso).
> 3. **Volver:** `onRestart()` → `onStart()` → `onResume()`.
>
> No se llama a `onDestroy()` ni a `onCreate()` otra vez: la actividad seguía en memoria (escenario 2).
>
> Si quieres verlo, sobrescribe estos métodos en **`app/src/main/java/[paquete]/MainActivity.kt`** con un `Log.d("Ciclo", "onStart")` en cada uno y mira el Logcat.

> [!question] ✏️ C4.2 · newIntent con un extra obligatorio
> Desde `MainActivity` quieres abrir `ProfileActivity` pasándole un `userId: Long`, que es obligatorio. Escribe el `companion object` de `ProfileActivity`, la propiedad que lee el extra y la llamada desde `MainActivity`.

> [!success]- Solución
> **`app/src/main/java/[paquete]/ProfileActivity.kt`**
>
> ```kotlin
> class ProfileActivity : AppCompatActivity() {
>
>     // Con un Long no basta el valor por defecto: hay que comprobar con hasExtra
>     private val userId: Long by lazy {
>         if (intent.hasExtra(EXTRA_USER_ID)) intent.getLongExtra(EXTRA_USER_ID, 0)
>         else throw IllegalArgumentException("ProfileActivity needs to receive userId as extra")
>     }
>
>     // ...
>
>     companion object {
>         const val EXTRA_USER_ID = "EXTRA_USER_ID"
>
>         fun newIntent(context: Context, userId: Long): Intent =
>             Intent(context, ProfileActivity::class.java)
>                 .putExtras(bundleOf(EXTRA_USER_ID to userId))
>     }
> }
> ```
>
> **`app/src/main/java/[paquete]/MainActivity.kt`** (donde se quiera navegar, p. ej. en una función `navigateToProfile()`)
>
> ```kotlin
> startActivity(ProfileActivity.newIntent(this, 42L))
> ```
>
> **`app/src/main/AndroidManifest.xml`** (dentro de `<application>`; si creas la actividad con `New → Activity`, Android Studio la añade solo)
>
> ```xml
> <activity android:name=".ProfileActivity" />
> ```
>
> **Revisa:** ¿por qué `hasExtra`? `getLongExtra` devuelve el valor por defecto si falta, y no se distingue un `0` enviado de uno que no llegó.

> [!warning] ⏭️ No dado en clase todavía
> C4.3 necesita el tema 16: sáltalo.

> [!question] ✏️ C4.3 · Ida y vuelta
> `MainActivity` abre `EditNameActivity`; el usuario escribe un nombre en `txtName`, pulsa `btnAccept` y `MainActivity` lo muestra en `lblName`. Escribe:
> 1. El registro del *callback* y la función que lanza la llamada (en `MainActivity`).
> 2. La función `accept()` de `EditNameActivity`.
> 3. ¿Qué recibe `MainActivity` si el usuario pulsa Back en vez de Aceptar?

> [!success]- Solución
> **`app/src/main/java/[paquete]/MainActivity.kt`**
>
> ```kotlin
> // 1. El callback se registra como propiedad
> private val editNameCall =
>     registerForActivityResult(StartActivityForResult()) { result ->
>         if (result.resultCode == RESULT_OK && result.data != null) {
>             binding.lblName.text = result.data!!.getStringExtra(EditNameActivity.EXTRA_NAME)
>         }
>     }
>
> private fun navigateToEditName() {
>     editNameCall.launch(Intent(this, EditNameActivity::class.java))
> }
> ```
>
> **`app/src/main/java/[paquete]/EditNameActivity.kt`** (también declarada en `AndroidManifest.xml`)
>
> ```kotlin
> class EditNameActivity : AppCompatActivity() {
>     // ... binding
>
>     // 2. El resultado va en un Intent sin destinatario
>     private fun accept() {
>         val name = binding.txtName.text.toString()
>         setResult(RESULT_OK, Intent().putExtras(bundleOf(EXTRA_NAME to name)))
>         finish()
>     }
>
>     // ... setupViews() con btnAccept → accept(), y onCreate()
>
>     companion object {
>         // La clave la comparten las dos actividades
>         const val EXTRA_NAME = "EXTRA_NAME"
>     }
> }
> ```
> 3. `RESULT_CANCELED` con `data` a `null`: por eso el *callback* comprueba las dos cosas.

---

## 5. Estado y arquitectura · temas 17–19

> [!important] En clase, solo el tema 18
> Estudia **5.2** y los checkpoints **C5.2** y **C5.4**. El 5.1, el 5.3, el 5.4, el C5.1 y el C5.3 son de temas aún no dados.

### 5.1 Cambio de configuración

> [!warning] ⏭️ No dado en clase todavía
> Tema 17. Sáltalo de momento.

Girar el móvil, cambiar el idioma o conectar un teclado es un **cambio de configuración**: Android **destruye y recrea** la actividad, y todas sus propiedades vuelven al valor inicial.

- Se puede evitar fijando la orientación (`android:screenOrientation="portrait"` en el manifiesto), pero lo correcto es **preservar el estado**.
- **Recursos por configuración**: carpetas con calificadores (`values-en/`, `layout-land/`, `values-sw600dp/`), en orden idioma → orientación → API → tamaño.
- Las vistas **con `android:id`** guardan solas su estado (texto, *check*, *scroll*…). Lo tuyo se guarda a mano:

```kotlin
// Guardar: el sistema lo llama antes de destruir la actividad
override fun onSaveInstanceState(outState: Bundle) {
    super.onSaveInstanceState(outState)
    outState.putInt(STATE_TIMES, times)
}

// Restaurar: en onCreate (el Bundle es null si la actividad es nueva)
override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    times = savedInstanceState?.getInt(STATE_TIMES) ?: 0
    // ...
}
```

- El `Bundle` debe ser **pequeño** (si no, `TransactionTooLargeException`). Para guardar objetos: **`Parcelable`** con `@Parcelize` (plugin `kotlin-parcelize`), mejor que `Serializable`, que usa reflexión y es lento.

> [!example]- 🔗 Fuente
> [[17 - Cambio de configuración#2. Consecuencias de un cambio de configuración|17 · Consecuencias]] · [[17 - Cambio de configuración#3. Recursos específicos para configuraciones|17 · Recursos por configuración]] · [[17 - Cambio de configuración#5. onSaveInstanceState y onRestoreInstanceState|17 · onSaveInstanceState]] · [[17 - Cambio de configuración#7. Parcelable|17 · Parcelable]]

### 5.2 ViewModel con StateFlow

Un **`ViewModel` sobrevive a los cambios de configuración**: la actividad se recrea, pero recibe el mismo *viewmodel*. Por eso guarda el **estado de la pantalla** y hace de puente con los datos (repositorio). Se destruye cuando la actividad termina de verdad (`onCleared()`).

> [!warning] Nunca una referencia a la actividad
> El *viewmodel* vive más que la actividad: si guarda la actividad o una vista, hay *memory leak*. Si necesita contexto, recibe `Application`. Por eso **no pinta nada**: expone el estado en un contenedor observable (`StateFlow`) y es la actividad la que lo observa.

- **Estado**: una *data class* `MainState` dentro de un `MutableStateFlow` privado, expuesto como `StateFlow` público. Se cambia con `update { it.copy(…) }`.
- **Eventos de un solo uso** (mostrar un mensaje, navegar): no son estado. Van por un `Channel` con *buffer* expuesto con `receiveAsFlow()`, modelados con una `sealed interface MainUiEvent`.
- **Factoría**: si el constructor recibe parámetros (repositorio, `Application`), hace falta un `ViewModelProvider.Factory`; `Application` sale de `extras[APPLICATION_KEY]`.
- **Recolección segura** en la actividad: `lifecycleScope.launch { repeatOnLifecycle(Lifecycle.State.STARTED) { … } }`, que recolecta entre `STARTED` y `STOPPED`. Varios flujos ⇒ un `launch` por flujo.

El código completo de esta pieza está en el [[#9. Juntándolo todo: una pantalla completa|bloque 9]].

> [!example]- 🔗 Fuente
> [[18 - ViewModel#1. La clase ViewModel|18 · ViewModel]] · [[18 - ViewModel#2. Factoría de viewmodels|18 · Factoría]] · [[18 - ViewModel#4. Uso de StateFlow para contener el estado de la actividad en el ViewModel|18 · StateFlow]] · [[18 - ViewModel#5. Recolección del estado desde la actividad|18 · Recolección]] · [[18 - ViewModel#6. Envío de mensajes desde el ViewModel a la UI|18 · Eventos]]

### 5.3 ViewModel-SavedState

> [!warning] ⏭️ No dado en clase todavía
> Tema 19. Sáltalo de momento.

El `ViewModel` **no sobrevive si Android mata el proceso** por falta de memoria; el `Bundle` sí. Reparto:

| Dónde | Qué guardar |
| --- | --- |
| `ViewModel` | El estado completo de la pantalla |
| `SavedStateHandle` / `Bundle` | **Lo mínimo** para reconstruirlo (un id, el texto de búsqueda…) |

Con `lifecycle-viewmodel-savedstate`, el *viewmodel* recibe un **`SavedStateHandle`** (un mapa que se preserva aunque muera el proceso), creado en la factoría con `extras.createSavedStateHandle()`:

```kotlin
private const val STATE_QUERY = "STATE_QUERY"

class MainViewModel(
    private val repository: Repository,
    private val savedStateHandle: SavedStateHandle,
) : ViewModel() {

    // StateFlow ligado a la clave: emite cada vez que cambia su valor
    val filteredData: StateFlow<List<String>> =
        savedStateHandle.getStateFlow(STATE_QUERY, "")
            .flatMapLatest { query -> repository.getFilteredData(query) }
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // Guardar en el handle actualiza el flujo y sobrevive a la muerte del proceso
    fun setQuery(query: String) {
        savedStateHandle[STATE_QUERY] = query
    }
}
```

> [!example]- 🔗 Fuente
> [[19 - ViewModel-SavedState#1. ViewModel vs. onSaveInstanceState(bundle)|19 · ViewModel vs Bundle]] · [[19 - ViewModel-SavedState#3. ViewModel-SavedState|19 · SavedStateHandle]]

### 5.4 Los seis escenarios del ciclo de vida

> [!warning] ⏭️ No dado en clase todavía
> Mezcla los temas 14, 15, 17, 18 y 19. Del 18 basta con saber que el `ViewModel` sobrevive al giro (5.2).

| # | Qué pasa | Consecuencia | ¿Qué sobrevive? |
| --- | --- | --- | --- |
| 1 | Back o `finish()` y se vuelve a abrir | Se destruye; al reabrir, `Bundle` = `null` | Nada (empieza de cero) |
| 2 | Home / cambio de app y se vuelve | `onPause` → `onStop`; al volver, `onRestart` → `onStart` → `onResume` | Todo: la instancia sigue en memoria |
| 3 | A abre B, Back, Back | A: `onSaveInstanceState` y `onStop`; al volver, **no** se llama a `onRestoreInstanceState` | A sigue en memoria |
| 4 | Giro con la actividad en primer plano | Se destruye y se recrea con el `Bundle` | `Bundle` y `ViewModel` |
| 5 | Giro con actividades en la *back stack* | **Todas** se destruyen; se recrean al llegar a la cima | `Bundle` y `ViewModel` de cada una |
| 6 | Android mata el proceso | Se recrea la de la cima; la pila se recuerda | **Solo** `Bundle` / `SavedStateHandle` |

> [!example]- 🔗 Fuente
> [[14 - Actividades y tareas#3. Escenario 1: Se finaliza la actividad y se reinicia|14 · Escenario 1]] · [[14 - Actividades y tareas#4. Escenario 2: El usuario navega fuera de la aplicación|14 · Escenario 2]] · [[15 - Intents#5. Escenario 3: Navegación entre actividades|15 · Escenario 3]] · [[17 - Cambio de configuración#6. Escenario 4: Cambio de configuración con actividad en primer plano|17 · Escenario 4]] · [[18 - ViewModel#3. Escenario 5: Actividad en la back stack y cambio de configuración|18 · Escenario 5]] · [[19 - ViewModel-SavedState#2. Escenario 6: Actividad en la back stack y el proceso de la aplicación es matado|19 · Escenario 6]]

### Checkpoint 5 · Estado y arquitectura

> [!warning] ⏭️ No dado en clase todavía
> C5.1 es del tema 17 (`Bundle`): sáltalo y ve directo al C5.2.

> [!question] ✏️ C5.1 · El contador que se pierde al girar
> En CountingClicks, la actividad tiene `private var times: Int = 0` y lo muestra con `showTimes()`. Al girar el móvil vuelve a 0. Arréglalo **sin ViewModel**, con el `Bundle`.

> [!success]- Solución
> **`app/src/main/java/[paquete]/MainActivity.kt`** (la constante va en el mismo archivo, fuera de la clase)
>
> ```kotlin
> private const val STATE_TIMES = "STATE_TIMES"
>
> class MainActivity : AppCompatActivity() {
>     // ...
>     private var times: Int = 0
>
>     // Antes de destruirse, guarda el contador
>     override fun onSaveInstanceState(outState: Bundle) {
>         super.onSaveInstanceState(outState)
>         outState.putInt(STATE_TIMES, times)
>     }
>
>     override fun onCreate(savedInstanceState: Bundle?) {
>         super.onCreate(savedInstanceState)
>         setContentView(binding.root)
>         // null si la actividad es nueva → empieza en 0
>         times = savedInstanceState?.getInt(STATE_TIMES) ?: 0
>         setupViews()
>         showTimes()
>     }
> }
> ```
> **Revisa:** `super.onSaveInstanceState()` es obligatorio: es lo que guarda el estado de las vistas con id.

> [!question] ✏️ C5.2 · Ahora con ViewModel
> Pasa el mismo contador a un `CounterViewModel` con un `StateFlow<CounterState>` y una función `onIncrement()`. La actividad pulsa `btnClickMe` y pinta `lblTimes`.

> [!success]- Solución
> **`app/build.gradle.kts`** (en `dependencies { }`)
>
> ```kotlin
> implementation("androidx.activity:activity-ktx:X.X.X")          // by viewModels()
> implementation("androidx.lifecycle:lifecycle-viewmodel-ktx:X.X.X")
> implementation("androidx.lifecycle:lifecycle-runtime-ktx:X.X.X")  // lifecycleScope, repeatOnLifecycle
> ```
>
> **`app/src/main/java/[paquete]/CounterState.kt`**
>
> ```kotlin
> data class CounterState(val times: Int = 0)
> ```
>
> **`app/src/main/java/[paquete]/CounterViewModel.kt`**
>
> ```kotlin
> class CounterViewModel : ViewModel() {
>     private val _state = MutableStateFlow(CounterState())
>     val state: StateFlow<CounterState> = _state.asStateFlow()
>
>     fun onIncrement() {
>         _state.update { it.copy(times = it.times + 1) }
>     }
> }
> ```
>
> **`app/src/main/java/[paquete]/MainActivity.kt`**
>
> ```kotlin
> class MainActivity : AppCompatActivity() {
>     // ... binding
>
>     // Sin parámetros en el constructor ⇒ no hace falta factoría
>     private val viewModel: CounterViewModel by viewModels()
>
>     private fun observeViewModel() {
>         lifecycleScope.launch {
>             repeatOnLifecycle(Lifecycle.State.STARTED) {
>                 viewModel.state.collect { state ->
>                     binding.lblTimes.text = state.times.toString()
>                 }
>             }
>         }
>     }
>
>     private fun setupViews() {
>         // La actividad no suma: solo avisa al viewmodel
>         binding.btnClickMe.setOnClickListener { viewModel.onIncrement() }
>     }
>
>     override fun onCreate(savedInstanceState: Bundle?) {
>         super.onCreate(savedInstanceState)
>         setContentView(binding.root)
>         setupViews()
>         observeViewModel()
>     }
> }
> ```
> Ya no hace falta `onSaveInstanceState`: al girar, la actividad nueva recibe el mismo *viewmodel* y el `StateFlow` le reemite el último valor.

> [!warning] ⏭️ No dado en clase todavía
> C5.3 necesita los temas 17 y 19: sáltalo.

> [!question] ✏️ C5.3 · ¿Qué sobrevive?
> Rellena la tabla con ✅ o ❌:
>
> | Dato | Al girar el móvil | Si Android mata el proceso |
> | --- | --- | --- |
> | `var` de la actividad | ? | ? |
> | Propiedad del `ViewModel` | ? | ? |
> | Valor en el `SavedStateHandle` | ? | ? |
> | Texto de un `EditText` **con** id | ? | ? |

> [!success]- Solución
> | Dato | Al girar el móvil | Si Android mata el proceso |
> | --- | --- | --- |
> | `var` de la actividad | ❌ | ❌ |
> | Propiedad del `ViewModel` | ✅ | ❌ |
> | Valor en el `SavedStateHandle` | ✅ | ✅ |
> | Texto de un `EditText` **con** id | ✅ | ✅ |
>
> El texto de una vista con id se guarda en el `Bundle` del estado de la instancia, que es lo mismo que sobrevive a la muerte del proceso.
>
> Dónde vive cada uno: la `var` en **`MainActivity.kt`**; la propiedad y el `SavedStateHandle` en **`MainViewModel.kt`**; el id de la vista en **`res/layout/main_activity.xml`**.

> [!question] ✏️ C5.4 · ¿Estado o evento?
> Un compañero guarda `val message: String?` en el `MainState` para mostrar un Snackbar «Guardado». ¿Qué pasa cuando gira el móvil? ¿Cómo lo harías tú?

> [!success]- Solución
> Al girar, la actividad nueva recolecta el `StateFlow`, que le reemite el último estado, y **el Snackbar vuelve a salir**. Un mensaje es un **evento de un solo uso**: va por un `Channel<MainUiEvent>(Channel.BUFFERED)` expuesto con `receiveAsFlow()` (por ejemplo, `MainUiEvent.ShowMessage`), que se consume una sola vez.
>
> Archivos: la `sealed interface` en **`MainUiEvent.kt`**; el `Channel` y el `send()` en **`MainViewModel.kt`**; la recolección (`events.collect`) y el Snackbar en **`MainActivity.kt`**. El código completo está en el [[#9. Juntándolo todo: una pantalla completa|bloque 9]].

---

## 6. Listas · temas 20–21

> [!warning] ⏭️ No dado en clase todavía
> Los temas 20–21 aún no se han dado: sáltate este bloque y su checkpoint.

### 6.1 RecyclerView y ListAdapter

`RecyclerView` muestra listas largas **reciclando** las vistas de los ítems que salen de pantalla. Piezas:

| Pieza | Qué hace |
| --- | --- |
| *Layout* del ítem (`main_item.xml`) | Cómo se ve **un** elemento (con `?android:attr/selectableItemBackground` para el *ripple*) |
| `ViewHolder` | Guarda el *binding* de un ítem y sabe pintarlo (`bind()`) |
| Adaptador | Crea ViewHolders (`onCreateViewHolder`) y los rellena (`onBindViewHolder`) |
| `LayoutManager` | Lista (`LinearLayoutManager`) o rejilla (`GridLayoutManager`, `StaggeredGridLayoutManager`) |
| `ItemDecoration` / `ItemAnimator` | Separadores (`DividerItemDecoration`) y animaciones (`DefaultItemAnimator`) |

Con el `RecyclerView.Adapter` clásico hay que avisar de cada cambio (`notifyItemInserted`…). El **`ListAdapter`** lo calcula solo: le das la lista nueva con `submitList()` y un **`DiffUtil.ItemCallback`** le dice cómo comparar.

```kotlin
// Cómo comparar dos alumnos: misma entidad (id) y mismos datos
object StudentDiffCallback : DiffUtil.ItemCallback<Student>() {
    override fun areItemsTheSame(oldItem: Student, newItem: Student): Boolean =
        oldItem.id == newItem.id
    override fun areContentsTheSame(oldItem: Student, newItem: Student): Boolean =
        oldItem == newItem
}

class MainAdapter(
    // La pulsación se delega en quien crea el adaptador (la actividad)
    private val onItemClick: (student: Student) -> Unit
) : ListAdapter<Student, MainAdapter.ViewHolder>(StudentDiffCallback) {

    // inner para poder usar currentList y onItemClick del adaptador
    inner class ViewHolder(private val binding: MainItemBinding) :
        RecyclerView.ViewHolder(binding.root) {

        init {
            itemView.setOnClickListener {
                val position = bindingAdapterPosition
                if (position != RecyclerView.NO_POSITION) onItemClick(currentList[position])
            }
        }

        // Pinta un alumno en las vistas del ítem
        fun bind(student: Student) {
            binding.lblName.text = student.name
            binding.imgAvatar.load(student.photoUrl)
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder =
        ViewHolder(MainItemBinding.inflate(LayoutInflater.from(parent.context), parent, false))

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(currentList[position])
    }
}
```

En la actividad: `binding.lstStudents.adapter = adapter`, `layoutManager = LinearLayoutManager(this)` y, cuando llegan datos, `adapter.submitList(list)`.

> [!example]- 🔗 Fuente
> [[20 - Listas#1. La vista RecyclerView|20 · RecyclerView]] · [[20 - Listas#3. ViewHolder|20 · ViewHolder]] · [[20 - Listas#4. RecyclerView.Adapter|20 · Adapter]] · [[20 - Listas#5. LayoutManager|20 · LayoutManager]] · [[20 - Listas#8. OnItemClick listener|20 · OnItemClick]] · [[20 - Listas#10. ListAdapter|20 · ListAdapter]] · [[20 - Listas#11. Mostrar una imagen en un ImageView a partir de una URL|20 · Imagen desde URL]]

### 6.2 Listas desplegables

El *combo box* de Material es un **`AutoCompleteTextView` dentro de un `TextInputLayout`** con estilo `…ExposedDropdownMenu` e `android:inputType="none"` (para elegir, no escribir).

- Se rellena con un **`ArrayAdapter`** (¡no es el de `RecyclerView`!). Como `ArrayAdapter` filtra por lo escrito, el curso usa un **`NoFilterArrayAdapter`** que anula el filtro.
- `NoFilterArrayAdapter(this, android.R.layout.simple_list_item_1, items)` muestra el `toString()` de cada elemento.
- Selección: `setOnItemClickListener { _, _, position, _ -> adapter.getItem(position) }`.

> [!example]- 🔗 Fuente
> [[21 - Listas desplegables#1. ExposedDropdownMenu|21 · ExposedDropdownMenu]]

### Checkpoint 6 · Listas

> [!question] ✏️ C6.1 · El DiffUtil
> Tienes `data class Product(val id: Long, val name: String, val price: Double)`. Escribe `ProductDiffCallback` para un `ListAdapter`.

> [!success]- Solución
> **`app/src/main/java/[paquete]/ProductDiffCallback.kt`** (`Product` en su propio `Product.kt`)
>
> ```kotlin
> object ProductDiffCallback : DiffUtil.ItemCallback<Product>() {
>
>     // ¿Es el mismo producto? (misma entidad)
>     override fun areItemsTheSame(oldItem: Product, newItem: Product): Boolean =
>         oldItem.id == newItem.id
>
>     // ¿Ha cambiado algo de lo que se muestra?
>     override fun areContentsTheSame(oldItem: Product, newItem: Product): Boolean =
>         oldItem == newItem
> }
> ```
> `==` en una *data class* compara todas las propiedades del constructor, así que vale para el contenido. La identidad, en cambio, va **por id**.

> [!question] ✏️ C6.2 · Preguntas rápidas de RecyclerView
> 1. ¿Qué tres piezas necesita un `RecyclerView` como mínimo para mostrar algo?
> 2. Con un `ListAdapter`, ¿cómo borras un producto de la lista? ¿Por qué no hay `adapter.remove()`?
> 3. En el clic del `ViewHolder`, ¿por qué se comprueba `position != RecyclerView.NO_POSITION`?
> 4. ¿Por qué el `ViewHolder` es una `inner class`?

> [!success]- Solución
> 1. Un **adaptador**, un **`LayoutManager`** (por ejemplo `LinearLayoutManager(this)`) y el ***layout* del ítem** con su `ViewHolder`. Por archivos:
>     - **`res/layout/main_activity.xml`**: el `<androidx.recyclerview.widget.RecyclerView>`.
>     - **`res/layout/main_item.xml`**: cómo se ve un ítem.
>     - **`MainAdapter.kt`**: el adaptador, con el `ViewHolder` como `inner class`.
>     - **`MainActivity.kt`**: en `setupViews()`, el `layoutManager` y el `adapter`.
> 2. Se borra en la fuente de datos (el repositorio o el estado del *viewmodel*, en **`MainViewModel.kt`**) y la actividad pasa la lista nueva con `submitList(nuevaLista)`. El `ListAdapter` trabaja con listas completas y calcula él solo las diferencias.
> 3. Porque el ítem puede estar desapareciendo o animándose y no tener ya una posición válida en el adaptador.
> 4. Para acceder a `currentList` y a la lambda `onItemClick` del adaptador que lo contiene.

> [!question] ✏️ C6.3 · Desplegable de colores
> Tienes un desplegable `cboColor` (un `AutoCompleteTextView` dentro de un `TextInputLayout`) y un `string-array` `main_colors`. Rellénalo y, al elegir un color, llama a `showColor(color: String)`.

> [!success]- Solución
> **`app/src/main/res/values/strings.xml`**
>
> ```xml
> <string-array name="main_colors">
>     <item>Rojo</item>
>     <item>Verde</item>
>     <item>Azul</item>
> </string-array>
> ```
>
> **`app/src/main/java/[paquete]/MainActivity.kt`** (`NoFilterArrayAdapter` es una clase de los apuntes, en su propio `NoFilterArrayAdapter.kt`)
>
> ```kotlin
> private fun setupViews() {
>     val colors = resources.getStringArray(R.array.main_colors).toMutableList()
>     // Sin filtro: el usuario elige, no escribe
>     val adapter = NoFilterArrayAdapter(this, android.R.layout.simple_list_item_1, colors)
>     binding.cboColor.setAdapter(adapter)
>     binding.cboColor.setOnItemClickListener { _, _, _, _ ->
>         // Con String basta leer el texto mostrado
>         showColor(binding.cboColor.text.toString())
>     }
> }
> ```
> En **`app/src/main/res/layout/main_activity.xml`**: el `TextInputLayout` lleva el estilo `…ExposedDropdownMenu` y el `AutoCompleteTextView`, `android:inputType="none"`.

---

## 7. Corrutinas y Flow · tema 22

### 7.1 Corrutinas

Una **corrutina** ejecuta código asíncrono **sin bloquear el hilo**: cuando espera (red, disco), se *suspende* y libera el hilo. Así la UI no se congela.

| Pieza | Sintaxis | Idea |
| --- | --- | --- |
| Función suspendible | `suspend fun load(): List<X>` | Solo se llama desde otra `suspend` o desde una corrutina |
| `launch` | `scope.launch { … }` | Lanza sin resultado; devuelve un `Job` (`join()`, `cancel()`) |
| `async` | `async { … }.await()` | Lanza con resultado (`Deferred<T>`) |
| *Scope* | `viewModelScope` · `lifecycleScope` | Ciclo de vida de las corrutinas: se cancelan con el *viewmodel* o la actividad |
| *Dispatcher* | `Dispatchers.Main` · `IO` · `Default` | Hilo principal · E/S · CPU intensiva |
| Cambio de contexto | `withContext(Dispatchers.IO) { … }` | Ejecuta un bloque en otro *dispatcher* y devuelve su valor |
| Subámbitos | `coroutineScope { }` · `supervisorScope { }` | Espera a los hijos; en el *supervisor* un fallo no cancela a los demás |

- **Concurrencia estructurada**: las corrutinas forman una jerarquía padre-hijo; el padre espera a sus hijos y la cancelación baja en cascada.
- Por defecto el código dentro de una corrutina es **secuencial**; para paralelo, varios `launch` / `async`.
- Evita `GlobalScope` (fugas) y `runBlocking` (bloquea el hilo; solo para consola o tests).

```kotlin
// En el ViewModel: lanzar en su scope y hacer la E/S fuera del hilo principal
fun loadStudents() {
    viewModelScope.launch {
        _state.update { it.copy(loading = true) }
        val students = withContext(Dispatchers.IO) { repository.getStudents() }
        _state.update { it.copy(loading = false, students = students) }
    }
}
```

> [!example]- 🔗 Fuente
> [[22 - Corutinas#1. ¿Qué es una corrutina?|22 · Corrutina]] · [[22 - Corutinas#3. Hacer que una función sea suspendible|22 · suspend]] · [[22 - Corutinas#4. Coroutine builder|22 · Builders]] · [[22 - Corutinas#5. Coroutine scope|22 · Scope]] · [[22 - Corutinas#7. Coroutine dispatcher|22 · Dispatchers]] · [[22 - Corutinas#8. Cambio de contexto|22 · withContext]] · [[22 - Corutinas#10. async()|22 · async]]

### 7.2 Flow, StateFlow y SharedFlow

| Tipo | Frío / caliente | Para qué |
| --- | --- | --- |
| `Flow<T>` | **Frío**: no hace nada hasta que alguien hace `collect` | Secuencia asíncrona de valores (`flow { emit(x) }`, `flowOf()`, `asFlow()`, `callbackFlow()`) |
| `StateFlow<T>` | **Caliente** | **Estado**: siempre tiene un valor y reemite el último a quien se suscribe |
| `SharedFlow<T>` / `Channel` | **Caliente** | **Eventos** de un solo uso (`replay = 0`) |

- **Operadores intermedios** (perezosos): `map`, `filter`, `onEach`, `take`, `debounce`, `flatMapLatest`…
- **Errores**: `.catch { e -> emit(estadoDeError) }` captura lo que falla antes (*upstream*).
- **`flowOn(Dispatchers.IO)`** cambia el hilo del productor y de los operadores anteriores.
- **Combinar**: `combine` y `zip` para estados, `merge` para eventos.
- **`stateIn(scope, started, initialValue)`** convierte un `Flow` frío en un `StateFlow`.
- **Recolectar desde la actividad**, siempre con `repeatOnLifecycle(Lifecycle.State.STARTED)`.

> [!example]- 🔗 Fuente
> [[22 - Corutinas#11. Flujos asíncronos con Flow|22 · Flow]] · [[22 - Corutinas#13. Operadores intermedios en flows|22 · Operadores]] · [[22 - Corutinas#14. Manejo de errores en Flow con el operador catch|22 · catch]] · [[22 - Corutinas#16. Combinación de flows|22 · Combinación]] · [[22 - Corutinas#18. StateFlow|22 · StateFlow]] · [[22 - Corutinas#19. Convertir un Flow en un StateFlow|22 · stateIn]] · [[22 - Corutinas#20. Emisión de eventos con SharedFlow y MutableSharedFlow|22 · SharedFlow]] · [[22 - Corutinas#21. Recolección de flujos desde actividad (o fragmento)|22 · Recolección]]

### Checkpoint 7 · Corrutinas y Flow

> [!question] ✏️ C7.1 · ¿Qué dispatcher?
> 1. Leer un archivo o llamar a una API.
> 2. Ordenar una lista de un millón de elementos.
> 3. Cambiar el texto de un `TextView`.

> [!success]- Solución
> 1. `Dispatchers.IO` (entrada/salida).
> 2. `Dispatchers.Default` (CPU intensiva).
> 3. `Dispatchers.Main`: las vistas solo se tocan desde el hilo principal.
>
> Los dos primeros se eligen en **`MainViewModel.kt`** (o en el repositorio) con `withContext(Dispatchers.IO) { … }`. Las vistas se tocan en **`MainActivity.kt`**, que ya corre en `Main`.

> [!question] ✏️ C7.2 · Cargar en el ViewModel
> `repository.getProducts()` es una `suspend fun` lenta. Escribe `loadProducts()` en el *viewmodel*: pone `loading = true`, carga los productos fuera del hilo principal y actualiza el estado con `loading = false` y la lista.

> [!success]- Solución
> **`app/src/main/java/[paquete]/MainViewModel.kt`** (`loading` y `products` son propiedades de `MainState`, en **`MainState.kt`**)
>
> ```kotlin
> fun loadProducts() {
>     // viewModelScope: se cancela solo si el viewmodel se destruye
>     viewModelScope.launch {
>         _state.update { it.copy(loading = true) }
>         val products = withContext(Dispatchers.IO) { repository.getProducts() }
>         _state.update { it.copy(loading = false, products = products) }
>     }
> }
> ```
> `withContext` suspende la corrutina (no bloquea el hilo principal) y **devuelve** el valor del bloque.

> [!question] ✏️ C7.3 · Encuentra el fallo
> Esta actividad muestra bien el estado, pero los mensajes **nunca** salen. ¿Por qué? Arréglalo.
> ```kotlin
> lifecycleScope.launch {
>     repeatOnLifecycle(Lifecycle.State.STARTED) {
>         viewModel.state.collect { render(it) }
>         viewModel.events.collect { handleEvent(it) }
>     }
> }
> ```

> [!success]- Solución
> `collect` de un `StateFlow` **no termina nunca**, y dentro de una corrutina el código es secuencial, así que la segunda línea no llega a ejecutarse. Cada recolección va en su propia corrutina hija:
>
> **`app/src/main/java/[paquete]/MainActivity.kt`** (en `observeViewModel()`, llamada desde `onCreate()`)
>
> ```kotlin
> lifecycleScope.launch {
>     repeatOnLifecycle(Lifecycle.State.STARTED) {
>         launch { viewModel.state.collect { render(it) } }
>         launch { viewModel.events.collect { handleEvent(it) } }
>     }
> }
> ```

> [!question] ✏️ C7.4 · En paralelo
> Tienes que cargar el usuario (`repository.getUser()`) y sus productos (`repository.getProducts()`), que son independientes. Con dos `withContext` seguidos tardas la suma de los dos. ¿Cómo los lanzas a la vez?

> [!success]- Solución
> **`app/src/main/java/[paquete]/MainViewModel.kt`** (dentro de una función como `loadData()`)
>
> ```kotlin
> viewModelScope.launch {
>     // async lanza cada carga y devuelve un Deferred
>     val user = async(Dispatchers.IO) { repository.getUser() }
>     val products = async(Dispatchers.IO) { repository.getProducts() }
>     // await() espera el resultado: el tiempo total es el de la más lenta
>     _state.update { it.copy(user = user.await(), products = products.await()) }
> }
> ```

> [!question] ✏️ C7.5 · Frío o caliente
> 1. Creas `val numbers = flow { println("Empiezo"); emit(1) }` y nadie lo recolecta. ¿Se imprime «Empiezo»?
> 2. Una actividad empieza a recolectar un `StateFlow` que ya vale `5`. ¿Recibe algo nada más suscribirse?
> 3. ¿Qué operador convierte un `Flow` frío del repositorio en un `StateFlow` para el *viewmodel*?

> [!success]- Solución
> 1. **No**: un `Flow` es **frío**. El bloque solo se ejecuta cuando alguien hace `collect`.
> 2. **Sí, el `5`**: un `StateFlow` siempre tiene valor y reemite el último a cada suscriptor nuevo.
> 3. `stateIn(scope, started, initialValue)`, en **`MainViewModel.kt`**; por ejemplo `.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())`.

---

## 8. Dependencias y permisos

Todo va en `app/build.gradle.kts` (`dependencies { implementation("…:X.X.X") }`) o en el manifiesto:

| Para… | Qué añadir | Tema |
| --- | --- | --- |
| ViewBinding | `buildFeatures { viewBinding = true }` | 2 |
| Imágenes desde URL | `io.coil-kt:coil` + `<uses-permission android:name="android.permission.INTERNET" />` | 4, 20 |
| ConstraintLayout | `androidx.constraintlayout:constraintlayout` | 10 |
| Activity Result API, `by viewModels()`, Back | `androidx.activity:activity-ktx` | 14, 16, 18 |
| `@Parcelize` | Plugin `kotlin-parcelize` | 17 |
| ViewModel | `androidx.lifecycle:lifecycle-viewmodel-ktx` | 18 |
| `lifecycleScope` y `repeatOnLifecycle` | `androidx.lifecycle:lifecycle-runtime-ktx` | 18, 22 |
| `SavedStateHandle` | `androidx.lifecycle:lifecycle-viewmodel-savedstate` | 19 |
| RecyclerView | `androidx.recyclerview:recyclerview` | 20 |
| Corrutinas | `kotlinx-coroutines-core` + `kotlinx-coroutines-android` | 22 |

---

## 9. Juntándolo todo: una pantalla completa

Una lista de alumnos con contador, usando casi todo lo anterior: **ViewBinding**, **ViewModel** con **StateFlow** y factoría, **corrutinas**, **eventos** de un solo uso, **ListAdapter** y navegación con **`newIntent()`**. Las funciones van en orden de uso, con `setupViews()` y `onCreate()` al final.

> [!warning] ⏭️ Partes no dadas todavía
> El `MainAdapter` / `ListAdapter` y el `RecyclerView` (tema 20) aún no se han dado: léelos por encima. Lo que sí entra es el **ViewModel**, el **StateFlow**, los **eventos**, las **corrutinas** y la navegación con `newIntent()` (tema 15).

> [!note] Ejemplo didáctico
> No es un ejercicio de clase: es un ejemplo construido con los fragmentos de los apuntes para ver cómo encajan. `Student`, `Repository` y `DetailActivity` se dan por hechos.

```kotlin
// MainState.kt — todo lo que la pantalla necesita para pintarse
data class MainState(
    val loading: Boolean = false,
    val students: List<Student> = emptyList(),
)

// MainUiEvent.kt — cosas que pasan una sola vez
sealed interface MainUiEvent {
    data class ShowMessage(val message: String) : MainUiEvent
    data class NavigateToDetail(val name: String) : MainUiEvent
}
```

```kotlin
// MainViewModel.kt
class MainViewModel(
    private val repository: Repository,
    private val application: Application,
) : ViewModel() {

    // Estado: privado y mutable dentro, público y de solo lectura fuera
    private val _state = MutableStateFlow(MainState())
    val state: StateFlow<MainState> = _state.asStateFlow()

    // Eventos: canal con buffer para no perderlos si la UI no está lista
    private val _events = Channel<MainUiEvent>(Channel.BUFFERED)
    val events = _events.receiveAsFlow()

    // Carga los alumnos fuera del hilo principal y actualiza el estado
    fun loadStudents() {
        viewModelScope.launch {
            _state.update { it.copy(loading = true) }
            val students = withContext(Dispatchers.IO) { repository.getStudents() }
            _state.update { it.copy(loading = false, students = students) }
            _events.send(MainUiEvent.ShowMessage(application.getString(R.string.main_loaded)))
        }
    }

    // La actividad avisa de la pulsación; el viewmodel decide qué hacer
    fun onStudentClick(student: Student) {
        viewModelScope.launch { _events.send(MainUiEvent.NavigateToDetail(student.name)) }
    }

    companion object {
        // Necesaria porque el constructor recibe parámetros
        val Factory = object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(modelClass: Class<T>, extras: CreationExtras): T =
                MainViewModel(DefaultRepository, checkNotNull(extras[APPLICATION_KEY])) as T
        }
    }
}
```

```kotlin
// MainActivity.kt
class MainActivity : AppCompatActivity() {

    private val binding: MainActivityBinding by lazy {
        MainActivityBinding.inflate(layoutInflater)
    }

    // Se crea la primera vez que se usa y sobrevive al giro
    private val viewModel: MainViewModel by viewModels { MainViewModel.Factory }

    // La pulsación de un ítem se pasa al viewmodel
    private val adapter = MainAdapter { student -> viewModel.onStudentClick(student) }

    // Pinta la pantalla a partir del estado
    private fun render(state: MainState) {
        binding.prgLoading.isVisible = state.loading
        binding.lblCount.text =
            resources.getQuantityString(R.plurals.main_count, state.students.size, state.students.size)
        adapter.submitList(state.students)
    }

    // Consume cada evento una sola vez
    private fun handleEvent(event: MainUiEvent) {
        when (event) {
            is MainUiEvent.ShowMessage ->
                Snackbar.make(binding.root, event.message, Snackbar.LENGTH_SHORT).show()
            is MainUiEvent.NavigateToDetail ->
                startActivity(DetailActivity.newIntent(this, event.name))
        }
    }

    // Recolecta estado y eventos solo mientras la actividad está visible
    private fun observeViewModel() {
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                launch { viewModel.state.collect { render(it) } }
                launch { viewModel.events.collect { handleEvent(it) } }
            }
        }
    }

    private fun setupViews() {
        binding.lstStudents.layoutManager = LinearLayoutManager(this)
        binding.lstStudents.adapter = adapter
        binding.fabRefresh.setOnClickListener { viewModel.loadStudents() }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)
        setupViews()
        observeViewModel()
        // Solo la primera vez: al girar, el viewmodel ya tiene los datos
        if (savedInstanceState == null) viewModel.loadStudents()
    }
}
```

> [!tip] Qué ha cambiado respecto a las primeras prácticas
> En Marco Polo o BMI el estado era un `private var` de la actividad y se perdía al girar. Ahora el estado vive en el *viewmodel*, la actividad solo **pinta** (`render`) y **avisa** (`viewModel.onX()`), y lo lento va en **corrutinas**.

---

## 10. Trampas típicas

> [!warning] Errores que más caen
> - **Plantilla equivocada**: *Empty Activity* es Compose; para vistas XML, **Empty Views Activity**.
> - **Dos `setContentView`**: si dejas el `setContentView(R.layout.…)` de la plantilla además de `binding.root`, el *binding* apunta a una copia invisible.
> - **`text = R.string.x`** no compila (es un `Int`): usa `setText(R.string.x)`. En un `EditText`, `text` es `Editable`: `setText("…")`.
> - **Vista sin `android:id`**: no aparece en el *binding* ni guarda su estado al girar.
> - **`Toast` sin `.show()`**: no aparece.
> - **`toDouble()` de un campo vacío**: la app se cierra. Usa `toDoubleOrNull()`.
> - **`gravity` vs `layout_gravity`**: contenido dentro de la vista frente a la vista dentro del padre.
> - **Referencias a la actividad en el ViewModel**: *memory leak*. Como mucho, `Application`.
> - **Eventos como estado**: un mensaje guardado en el `StateFlow` se vuelve a mostrar al girar. Los eventos van por `Channel`.
> - **Recolectar sin `repeatOnLifecycle`**: se sigue recolectando en segundo plano.
> - **Varios `collect` seguidos** en la misma corrutina: el segundo nunca empieza (`collect` no termina). Un `launch` por flujo.
> - ⏭️ **El `ArrayAdapter` de un desplegable filtra** lo escrito: usa `NoFilterArrayAdapter` (tema 21, no dado).
> - **Imagen de Internet que no carga**: falta el permiso `INTERNET` en el manifiesto.

---

## Esquema resumen de conceptos clave

| Concepto | Sintaxis | Idea clave |
| --- | --- | --- |
| ViewBinding | `MainActivityBinding.inflate(layoutInflater)` | Acceso tipado a las vistas con id |
| Recurso | `@string/x` · `R.string.x` | Nada escrito a mano en XML ni en Kotlin |
| *Listener* | `setOnClickListener { … }` | Lambda por conversión SAM |
| Snackbar | `Snackbar.make(…).setAction(…) { }.show()` | Mensaje con una acción |
| Diálogo | `MaterialAlertDialogBuilder(this)…show()` | Hasta tres botones |
| ConstraintLayout | `layout_constraintX_toYOf` · `0dp` | *Layouts* planos con restricciones |
| Menú | `res/menu/*.xml` · `setOnMenuItemClickListener` | App bar y *popup* |
| Ciclo de vida | `onCreate` → `onStart` → `onResume` → `onPause` → `onStop` → `onDestroy` | Lo llama Android, no tú |
| Intent explícito | `DetailActivity.newIntent(this, …)` | Extras en el `companion object` |
| Resultado | `registerForActivityResult` · `launch` · `setResult` + `finish` | Ida y vuelta entre pantallas |
| Estado mínimo | `onSaveInstanceState` · `SavedStateHandle` | Sobrevive incluso a la muerte del proceso |
| ViewModel | `by viewModels { Factory }` | Sobrevive al giro; nunca referencia la actividad |
| Estado observable | `MutableStateFlow` + `update { it.copy() }` | La actividad lo recolecta y pinta |
| Eventos | `Channel(BUFFERED)` + `receiveAsFlow()` | Se consumen una vez |
| Lista | `ListAdapter` + `DiffUtil.ItemCallback` + `submitList` | Calcula los cambios solo |
| Desplegable | `AutoCompleteTextView` + `NoFilterArrayAdapter` | *Combo box* de Material |
| Corrutina | `viewModelScope.launch { withContext(IO) { } }` | Trabajo lento sin congelar la UI |
| Recolección segura | `repeatOnLifecycle(STARTED) { launch { collect } }` | Solo con la pantalla visible |

## Relaciones

- Receta para hacer ejercicios: [[Guía - Cómo hacer un ejercicio de Android]]
- Teoría: [[01 - Introducción a la programación para Android]] · [[02 - Creación de un proyecto]] · [[03 - Recursos]] · [[04 - Vistas básicas I]] · [[05 - Vistas básicas II]] · [[06 - Vistas básicas III]] · [[07 - Mensajes emergentes]] · [[08 - Gestión de la entrada de texto]] · [[09 - ViewGroups básicos]] · [[10 - ConstraintLayout]] · [[11 - Cards y FABs]] · [[12 - App bar]] · [[13 - Menús]] · [[14 - Actividades y tareas]] · [[15 - Intents]] · [[16 - Resultado de una actividad]] · [[17 - Cambio de configuración]] · [[18 - ViewModel]] · [[19 - ViewModel-SavedState]] · [[20 - Listas]] · [[21 - Listas desplegables]] · [[22 - Corutinas]]
- Ejercicios resueltos: [[03.1 - Ejercicios 3 Recursos]] · [[04.1 - Ejercicios 4 Vistas básicas I]] · [[08.1 - Ejercicios 8 Gestión de la entrada de texto]]
- Prácticas: [[Práctica 0 - Marco Polo]] · [[Práctica 1 - BMI]] · [[Práctica 2 - Login con Snackbar y diálogo]]
- Volver al índice: [[DAM/Programacion_Multimedia_y_Dispositivos_Moviles/Indice|Índice de PMDM]]

## Para repasar

- [ ] Sé crear un proyecto *Empty Views Activity*, activar ViewBinding y escribir el esqueleto de la actividad de memoria.
- [ ] Distingo `padding` / `margin` y `gravity` / `layout_gravity`.
- [ ] Sé cuándo usar Toast, Snackbar o diálogo.
- [ ] Sé colocar vistas con `ConstraintLayout` (anclajes, `0dp`, *bias*, *chains*).
- [ ] Me sé el orden del ciclo de vida y qué pasa en los seis escenarios. ⏭️ no dado
- [ ] Sé pasar datos a otra actividad con `newIntent()` (el resultado con la Activity Result API es del tema 16 ⏭️).
- [ ] Sé explicar por qué el estado va en el ViewModel (el `SavedStateHandle` es del tema 19 ⏭️).
- [ ] Sé exponer estado con `StateFlow` y eventos con `Channel`, y recolectarlos con `repeatOnLifecycle`.
- [ ] Sé montar un `RecyclerView` con `ListAdapter`, `DiffUtil` y clic en los ítems. ⏭️ no dado
- [ ] Sé lanzar trabajo con `viewModelScope.launch` y `withContext(Dispatchers.IO)`.
- [ ] Distingo `Flow` (frío), `StateFlow` (estado) y `SharedFlow`/`Channel` (eventos).
