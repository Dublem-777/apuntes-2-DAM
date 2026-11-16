---
asignatura: Optativa
tema: 16
tipo: tema
estado: completo
fecha: 2026-11-04
tags:
  - DAM/tema
  - DAM/optativa/android-activity-result
---

# 16 · Resultado de una actividad

> [!info] Asignatura
> **Optativa** · [[DAM/Programacion_Multimedia_y_Dispositivos_Moviles/Indice|temario en Programación Multimedia y Dispositivos Móviles]] · Tema 16 · Android (vistas)
> Tema anterior: [[15 - Intents]]

> [!info] Material de referencia
> [Resultado de una actividad](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/244507/mod_resource/content/1/a16%20-%20Resultado%20de%20una%20actividad/)

## Índice del tema

- [[#1. Iniciar una actividad esperando respuesta con la Activity Result API]]
- [[#2. Registro del callback en la actividad llamadora]]
- [[#3. Realización de la llamada en la actividad llamadora]]
- [[#4. Recepción del intent en la actividad llamada]]
- [[#5. Preparación del resultado en la actividad llamada]]
- [[#6. Ejecución del callback en la actividad llamadora]]
- [[#7. Contrato personalizado]]

---

## 1. Iniciar una actividad esperando respuesta con la Activity Result API

En algunas ocasiones queremos llamar a una actividad para que el usuario interactúe con ella y que, al finalizar esta, se devuelva algún resultado a la actividad llamadora.

Para realizar esta operación la librería de soporte incluye la API conocida como *Activity Result*. Para poder usarla es necesario que comprobemos que tenemos añadida la siguiente dependencia en el archivo `build.gradle.kts` del módulo:

**`app/build.gradle.kts`**

```kotlin
dependencies {
    implementation("androidx.activity:activity-ktx:X.X.X")
}
```

La actividad llamadora deberá registrar el *callback* que quiera que sea ejecutado cuando se reciba la respuesta proporcionada por la actividad llamada. Dicha respuesta corresponderá a un *intent* de resultado.

Cuando la actividad llamadora realice la llamada, deberá proporcionar un *intent*, que será entregado por el sistema a la actividad llamada, que pasará a primer plano, haciendo que la actividad llamadora quede en la pila de actividades.

La actividad llamada accederá al *intent* recibido a través de la propiedad `getIntent()`, pudiendo extraer de él los datos que le hayan sido enviados.

Una vez que la actividad llamada lleva a cabo su tarea, debe preparar el resultado que enviará de vuelta. Este resultado se va a empaquetar en forma de objeto `Intent` sin acción ni destinatario, ya que se va a usar simplemente para empaquetar la información resultante de la ejecución de la actividad llamada, y que la actividad llamadora espera que le sea entregada al *callback* registrado.

Tanto el *intent* entregado a la actividad llamada como el *intent* de resultado enviado de vuelta por esta pueden contener en su interior extras, la propiedad *data* rellena, etc.

En el caso de que la actividad llamada corresponda a una actividad de otra aplicación, habitualmente el *intent* de resultado incluirá en el campo *data* una URI que apunte al contenido que se pretende retornar, como por ejemplo el contacto seleccionado, un número de teléfono o un archivo multimedia, como una foto o una canción. Además, podrá incluir una serie de extras con información adicional de retorno.

Para preparar el *intent* de resultado, la actividad llamada deberá usar el método `setResult(resultCode, intent)`. Dicho método recibe el conocido como `resultCode`, que es un valor entero indicativo de si la tarea se ha realizado con éxito o no. Como valor de dicho parámetro podemos usar las constantes `Activity.RESULT_OK` y `Activity.RESULT_CANCELED`. Además, el método `setResult()` recibe el *intent* que encapsula el resultado y que queremos que sea entregado a la actividad llamadora.

Cuando se finalice la actividad llamada, ya sea desde código mediante el método `finish()` o por la interacción del usuario, por ejemplo al pulsar el usuario la tecla Back, se entrega al sistema el objeto `Intent` que hayamos establecido en la actividad llamada mediante el método `setResult()`, junto con el `resultCode` que hayamos indicado.

Si la actividad llamada ha sido finalizada, ya sea mediante código o por el usuario, sin que se hubiera establecido el resultado mediante el método `setResult()`, el código de resultado será `Activity.RESULT_CANCELED` y el *intent* de resultado será `null`.

> [!warning] Aviso
> Al crear el `Intent` que queremos retornar como resultado de la actividad, **no** debemos especificar destinatario. Así, debemos usar el constructor vacío `Intent()` para crearlo.

Al finalizarse la actividad llamada, la actividad llamadora, que había quedado en la pila de actividades, será reactivada y pasará a primer plano. Cuando se encuentre en un estado adecuado de su ciclo de vida, el sistema ejecutará el *callback* que la actividad llamadora había registrado. Dicho *callback* recibirá un objeto que contendrá el `resultCode` y el *intent* de resultado establecidos por la actividad llamada a través del método `setResult()`.

Veamos el proceso paso a paso, en el que una actividad llamadora llama a otra proporcionándole un día, mes y año, y la actividad llamada devuelve como resultado el día, mes y año modificado.

---

## 2. Registro del callback en la actividad llamadora

El *callback* que debe ejecutarse cuando se obtenga el resultado es almacenado en un registro, de la clase `ActivityResultRegistry`, que es preservado automáticamente si la actividad es destruida por falta de memoria. Toda actividad que herede de `AppCompatActivity` poseerá en su interior un registro de la clase `ActivityResultRegistry`.

En nuestro código haremos que cada vez que se cree una nueva instancia de la clase actividad, esta se vuelva a suscribir al registro para recibir los resultados de una determinada llamada.

Para ello, en la actividad llamadora usaremos el método `registerForActivityResult(contract, callback)`. Este método recibe dos parámetros: el contrato y el *callback*.

El contrato debe corresponder a un objeto de una clase que implemente la clase abstracta `ActivityResultContract<I, O>`, que representa una especie de contrato en el que se define cómo debe crearse el *intent* que va a enviarse y cómo debe parsearse el *intent* de resultado una vez haya sido recibido. El tipo `I` corresponde al tipo de datos que se va a suministrar (*input*) para ser almacenado en el `intent` antes de ser enviado, y que será proporcionado al realizar la llamada. Por su parte, el tipo `O` corresponde al tipo de datos resultante de extraer la información deseada del *intent* resultado (*output*) «retornado» por la actividad llamada, tal y como queremos que sea proporcionado al *callback*.

Aunque nosotros podemos crear nuestras propias clases contrato que hereden de `ActivityResultContract`, en muchas ocasiones no será necesario, ya que la clase de utilidad `ActivityResultContracts` define una serie de métodos estáticos para construir los contratos adecuados para los casos más habituales.

Uno de los contratos predefinidos en esta clase de utilidad es la clase `StartActivityForResult`, que es un contrato cuyo tipo `I` de entrada es el `Intent` a enviar y el tipo `O` de salida es un objeto de la clase `ActivityResult`, que posee dos propiedades muy interesantes: `getResultCode()` para obtener el código de resultado de la respuesta, y `getData()`, para obtener el `intent` retornado por la actividad llamada.

Por otra parte, al método `registerForActivityResult(contract, callback)` debemos pasarle un objeto de una clase que implemente la interfaz `ActivityResultCallback<O>`, que representa el *callback* que debe ejecutarse, donde el tipo `O` corresponde al tipo de la salida (*output*) producida por el contrato. Esta interfaz tendrá un único método abstracto que recibe el resultado de tipo `O`, para que podamos realizar con él la acción que se estime oportuna.

La llamada al método `registerForActivityResult(contract, callback)` retorna un objeto de la clase `ActivityResultLauncher<I>`, donde `I` corresponde al tipo de entrada (*input*) que se haya especificado en el contrato. Dicho objeto *launcher* deberá ser almacenado en alguna propiedad para más adelante poder realizar la llamada.

Veamos un ejemplo:

**Registro del callback**

```kotlin
class MainActivity : AppCompatActivity() {
    // ...

    // Se registra el callback para la llamada
    private val dateSelectionCall =
        registerForActivityResult(StartActivityForResult()) { result: ActivityResult ->
            if (result.resultCode == Activity.RESULT_OK && result.data != null) {
                // ... (dentro de poco veremos este código)
            }
        }
}
```

---

## 3. Realización de la llamada en la actividad llamadora

Posteriormente, cuando se desee realizar la llamada, por ejemplo en respuesta a que el usuario haya pulsado un botón, deberemos llamar al método `launch(input)` del objeto `ActivityResultLauncher<I>` obtenido de llamar a `registerForActivityResult()`, suministrándole la entrada (*input*) que queremos proporcionar al contrato para que se use en la construcción del *intent* que se va a enviar. Dicha entrada deberá ser del tipo `I`.

Por ejemplo, realizamos una llamada para que se muestre la actividad `DateSelectionActivity`, proporcionándole día, mes y año como extras del *intent* proporcionado:

**Realización de la llamada**

```kotlin
class MainActivity : AppCompatActivity() {
    // ...

    private fun navigateToDateSelectionActivity() {
        val intent = DateSelectionActivity.newIntent(this, day, month, year)
        // Se realiza la llamada
        dateSelectionCall.launch(intent)
    }
}
```

**Método del companion object de DateSelectionActivity para crear el intent**

```kotlin
class DateSelectionActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_DAY = "EXTRA_DAY"
        const val EXTRA_MONTH = "EXTRA_MONTH"
        const val EXTRA_YEAR = "EXTRA_YEAR"

        fun newIntent(context: Context, day: Int, month: Int, year: Int): Intent =
            Intent(context, DateSelectionActivity::class.java)
                .putExtras(bundleOf(EXTRA_DAY to day, EXTRA_MONTH to month,
                                    EXTRA_YEAR to year))
    }

    // ...
}
```

---

## 4. Recepción del intent en la actividad llamada

La actividad llamada accederá al *intent* recibido a través de la propiedad `getIntent()`, pudiendo extraer de él los datos que le hayan sido enviados. En este caso, en la actividad `DateSelectionActivity` se extraen del *intent* recibido el día, mes y año, y se muestran en los campos correspondientes.

Por ejemplo:

**Recepción del intent en la actividad llamada**

```kotlin
class DateSelectionActivity : AppCompatActivity() {
    // ...

    private var day: Int = 0
    private var year: Int = 0
    private var month: Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // ...
        getIntentData()
        setupViews()
    }

    private fun getIntentData() {
        if (intent == null || !intent.hasExtra(EXTRA_DAY) || !intent.hasExtra(EXTRA_MONTH) ||
            !intent.hasExtra(EXTRA_YEAR)) {
            throw RuntimeException(
                "DateSelectionActivity needs to receive day, month and year as extras")
        }
        day = intent.getIntExtra(EXTRA_DAY, 0)
        month = intent.getIntExtra(EXTRA_MONTH, 0)
        year = intent.getIntExtra(EXTRA_YEAR, 0)
    }

    private fun setupViews() {
        binding.txtDay.setText(day.toString())
        binding.txtMonth.setText(month.toString())
        binding.txtYear.setText(year.toString())
        // ...
    }

    // ...
}
```

---

## 5. Preparación del resultado en la actividad llamada

Una vez que la actividad llamada lleva a cabo su tarea, debe preparar el resultado que enviará de vuelta cuando la actividad sea finalizada. En este caso, cuando se pulsa un botón, se prepara el *intent* de resultado al que se le establecen como extras el día, mes y año introducidos por el usuario en los campos correspondientes, y se finaliza la actividad.

**Preparación del resultado**

```kotlin
class DateSelectionActivity : AppCompatActivity() {
    // ...

    private fun setupViews() {
        // ...
        binding.btnAccept.setOnClickListener { btnAcceptOnClick() }
    }

    private fun btnAcceptOnClick() {
        val day = binding.txtDay.text.toString()
        val month = binding.txtMonth.text.toString()
        val year = binding.txtYear.text.toString()
        binding.txtDay.hideSoftKeyboard()
        if (isValidForm(day, month, year)) {
            setActivityResult(day.toInt(), month.toInt(), year.toInt())
            finish()
        } else {
            showInvalidDate()
            binding.txtDay.requestFocus()
        }
    }

    private fun setActivityResult(day: Int, month: Int, year: Int) {
        val result = Intent().putExtras(
            bundleOf(EXTRA_DAY to day, EXTRA_MONTH to month, EXTRA_YEAR to year))
        setResult(RESULT_OK, result)
    }
}
```

---

## 6. Ejecución del callback en la actividad llamadora

Al finalizarse la actividad llamada, la actividad llamadora, que había quedado en la pila de actividades, será reactivada y pasará a primer plano. Cuando se encuentre en un estado adecuado de su ciclo de vida, el sistema ejecutará el *callback* que la actividad llamadora había registrado. Dicho *callback* recibirá un objeto que contendrá el `resultCode` y el *intent* de resultado establecidos por la actividad llamada a través del método `setResult()`.

En este caso, se extraen el día, mes y año de los extras del *intent* de resultado, se actualizan las variables correspondientes y se muestra por pantalla la fecha seleccionada.

**Ejecución del callback**

```kotlin
class MainActivity : AppCompatActivity() {
    // ...

    private val dateSelectionCall =
        registerForActivityResult(StartActivityForResult()) { result: ActivityResult ->
            if (result.resultCode == Activity.RESULT_OK && result.data != null) {
                extractResult(result.data!!)
                showDate()
            }
        }

    private fun extractResult(intent: Intent) {
        if (!intent.hasExtra(DateSelectionActivity.EXTRA_DAY) ||
            !intent.hasExtra(DateSelectionActivity.EXTRA_MONTH) ||
            !intent.hasExtra(DateSelectionActivity.EXTRA_YEAR)) {
            throw RuntimeException(
                "DateSelectionActivity must receive day, month and year in result intent")
        }
        day = intent.getIntExtra(DateSelectionActivity.EXTRA_DAY, 0)
        month = intent.getIntExtra(DateSelectionActivity.EXTRA_MONTH, 0)
        year = intent.getIntExtra(DateSelectionActivity.EXTRA_YEAR, 0)
    }

    private fun showDate() {
        binding.lblDate.text = getString(R.string.main_date, day, month, year)
    }
}
```

---

## 7. Contrato personalizado

Si queremos ir un paso más allá y abstraernos del uso de *intents* para enviar y recibir el resultado en la actividad llamadora, podemos crear nuestro propio contrato personalizado. Esto nos va a permitir también que la llamada y la recepción del resultado sean seguras respecto a los tipos usados.

Debemos tener en cuenta que internamente se seguirán usando *intents* para comunicarnos entre las dos actividades, pero gracias a la clase contrato personalizada, dicho uso quedará como un detalle de implementación.

Dado que la clase contrato que vamos a crear solo puede tener un único tipo de entrada y un único tipo de salida, el primer paso es crear una clase, que llamaremos `DayMonthYear`, que incluya los valores correspondientes al día, al mes y al año:

**Clase DayMonthYear**

```kotlin
data class DayMonthYear(
    val day: Int,
    val month: Int,
    val year: Int,
)
```

Dado que la clase contrato que vamos a crear es para llamar a la actividad `DateSelectionActivity` esperando una respuesta, la definiremos como una clase interna dentro de esta última, y la llamaremos `Contract`.

Nuestra clase contrato debe extender de la clase abstracta `ActivityResultContract`, que está parametrizada con dos tipos: el tipo de entrada y el tipo de salida.

El tipo de entrada corresponde al dato que se va a proporcionar al hacer la llamada. En nuestro caso, `DayMonthYear`. El tipo de salida corresponde al dato que va a recibir el *callback* que será ejecutado cuando esté disponible la respuesta. Debemos tener en cuenta que el tipo debe ser *nullable*, ya que puede que la actividad llamada no establezca ningún resultado. Así, en nuestro caso el tipo de salida será `DayMonthYear?`.

**`DateSelectionActivity.kt`**

```kotlin
class DateSelectionActivity : AppCompatActivity() {

    class Contract : ActivityResultContract<DayMonthYear, DayMonthYear?>() {
        // ...
    }

    // ...
}
```

Al extender de la clase abstracta `ActivityResultContract`, estamos obligados a implementar dos métodos: uno llamado `createIntent`, cuyo cometido es crear a partir de los datos de entrada el *intent* que debe ser enviado a la actividad llamada, y otro llamado `parseResult`, cuyo objetivo es obtener un objeto del tipo de salida a partir del *intent* devuelto por la clase llamada.

El método `createIntent()` recibe el contexto y el objeto proporcionado en la llamada y debe retornar un *intent*. En nuestro caso, básicamente crearemos un objeto `Intent` con un extra para el día, otro para el mes y otro para el año.

**`app/src/main/java/[paquete]/DateSelectionActivity.kt`**

```kotlin
class DateSelectionActivity : AppCompatActivity() {

    class Contract :
        ActivityResultContract<DayMonthYear, DayMonthYear?>() {

        override fun createIntent(context: Context, input: DayMonthYear): Intent =
            // Se construye el intent con los extras adecuados
            Intent(context, DateSelectionActivity::class.java)
                .putExtras(bundleOf(
                        EXTRA_DAY to input.day,
                        EXTRA_MONTH to input.month,
                        EXTRA_YEAR to input.year
                ))

        // ...
    }

    // ...
}
```

Por su parte, el método `parseResult()` recibe el `resultCode` y el *intent* devuelto por la actividad llamada, y debe retornar un objeto del tipo de salida o `null`. En nuestro caso, si el `resultCode` no es el esperado retornaremos `null`; por otra parte, si el *intent* devuelto no trae los valores adecuados lanzaremos una excepción; y si todo ha sido devuelto correctamente, crearemos un objeto `DayMonthYear` a partir de los extras obtenidos del *intent*.

**`DateSelectionActivity.kt`**

```kotlin
class DateSelectionActivity : AppCompatActivity() {

    class Contract :
        ActivityResultContract<DayMonthYear, DayMonthYear?>() {

        // ...

        override fun parseResult(resultCode: Int, intent: Intent?): DayMonthYear? {
            // Si la respuesta no es correcta, se retorna null
            if (resultCode != Activity.RESULT_OK) {
                return null
            }
            // Si la respuesta no incluye intent, o este no
            // incluye los extras adecuados, lanzamos una excepción,
            // ya que la respuesta no tiene el formato adecuado.
            if (intent == null ||
                !intent.hasExtra(EXTRA_DAY) ||
                !intent.hasExtra(EXTRA_MONTH) ||
                !intent.hasExtra(EXTRA_YEAR)
            ) {
                throw IllegalArgumentException("Wrong result intent")
            }
            // Si la respuesta es correcta, se extrae de ella
            // los datos del día, mes y año, se construye el objeto
            // DayMonthYear y se retorna
            return DayMonthYear(
                intent.getIntExtra(EXTRA_DAY, 0),
                intent.getIntExtra(EXTRA_MONTH, 0),
                intent.getIntExtra(EXTRA_YEAR, 0),
            )
        }
    }

    // ...
}
```

Para realizar la llamada usando la clase contrato recién creada, llevaremos a cabo los siguientes cambios en la actividad llamadora `MainActivity`:

**`MainActivity.kt`**

```kotlin
class MainActivity : AppCompatActivity() {
    // ...

    private val calendar = Calendar.getInstance()
    private var date: DayMonthYear = DayMonthYear(
        day = calendar.get(Calendar.DAY_OF_MONTH),
        month = calendar.get(Calendar.MONTH) + 1,
        year = calendar.get(Calendar.YEAR)
    )

    // Se prepara la llamada con un objeto contrato y el callback
    private val dateSelectionCall =
        registerForActivityResult(DateSelectionActivity.Contract()) { result: DayMonthYear? ->
            // El callback recibe el DayMonthYear? directamente.
            if (result != null) {
                date = result
                showDate()
            }
        }

    private fun navigateToDateSelectionActivity() {
        // Se realiza la llamada pasando un objeto DayMonthYear
        dateSelectionCall.launch(date)
    }
}
```

---

## Esquema resumen de conceptos clave

| Concepto | Sintaxis | Idea clave |
| --- | --- | --- |
| Activity Result API | `registerForActivityResult(contract, callback)` | Devuelve un `ActivityResultLauncher<I>`. |
| Dependencia | `androidx.activity:activity-ktx` | Necesaria para usar la API. |
| Contrato | `ActivityResultContract<I, O>` | Define cómo crear el *intent* y cómo parsear el resultado. |
| Contrato predefinido | `StartActivityForResult()` | `I` = `Intent`, `O` = `ActivityResult`. |
| `ActivityResult` | `getResultCode()` · `getData()` | Código de resultado y *intent* de vuelta. |
| *Callback* | `ActivityResultCallback<O>` | Único método que recibe el resultado. |
| Lanzar la llamada | `launcher.launch(input)` | `input` es del tipo `I` del contrato. |
| Preparar el resultado | `setResult(resultCode, intent)` + `finish()` | El *intent* se crea con `Intent()` sin destinatario. |
| `resultCode` | `RESULT_OK` · `RESULT_CANCELED` | Si no se llama a `setResult()`, se devuelve `RESULT_CANCELED` y `null`. |
| Recepción en la llamada | `intent` · `getIntExtra()` · `hasExtra()` | Se leen en `onCreate()`. |
| Contrato personalizado | `createIntent()` · `parseResult()` | Abstrae los *intents* y da seguridad de tipos. |

## Relaciones

- Tema anterior: [[15 - Intents]]
- [[14 - Actividades y tareas]] — el ciclo de vida y la navegación entre actividades.
- [[08 - Gestión de la entrada de texto]] — `hideSoftKeyboard()` al preparar el resultado.
- [[03 - Recursos]] — `getString(R.string.main_date, …)` al mostrar la fecha.
- Índice: [[DAM/Programacion_Multimedia_y_Dispositivos_Moviles/Indice|Índice de PMDM]]

## Para repasar

- [ ] Explicar el flujo de la Activity Result API (registro, llamada, resultado, *callback*).
- [ ] Registrar el *callback* y lanzar la actividad con el *launcher*.
- [ ] Preparar el *intent* de resultado con `setResult()` y `finish()`.
- [ ] Explicar `RESULT_OK` y `RESULT_CANCELED`.
- [ ] Crear un contrato personalizado con `createIntent()` y `parseResult()`.
