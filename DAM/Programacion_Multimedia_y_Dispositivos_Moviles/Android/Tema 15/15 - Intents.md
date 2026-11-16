---
asignatura: Optativa
tema: 15
tipo: tema
estado: completo
fecha: 2026-11-04
tags:
  - DAM/tema
  - DAM/optativa/android-intents
---

# 15 · Intents

> [!info] Asignatura
> **Optativa** · [[DAM/Programacion_Multimedia_y_Dispositivos_Moviles/Indice|temario en Programación Multimedia y Dispositivos Móviles]] · Tema 15 · Android (vistas)
> Tema anterior: [[14 - Actividades y tareas]]

> [!info] Material de referencia
> [Intents](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/244507/mod_resource/content/1/a15%20-%20Intents/)

## Índice del tema

- [[#1. Intent]]
- [[#2. Intents implícitos]]
- [[#3. Intents explícitos]]
- [[#4. Recepción de un intent]]
- [[#5. Escenario 3: Navegación entre actividades]]
- [[#6. Ejercicio]]

---

## 1. Intent

En un dispositivo Android tendremos muchas aplicaciones con diferentes componentes; algunas serán aplicaciones del propio sistema y otras aplicaciones de usuario. Para que este ecosistema funcione es necesario que exista algún mecanismo de comunicación entre estas aplicaciones y sus componentes. Android utiliza para ello un mecanismo muy peculiar basado en objetos de la clase `Intent`.

> [!definition] Intent
> Los **intents** (mensajes de intención) son mensajes asíncronos enviados al sistema que pueden ser escuchados por las aplicaciones y sus componentes, y así poder llevar a cabo las tareas que estimen oportunas. Se llaman mensajes de intención porque en muchas ocasiones el mensaje simplemente informa de la acción que se quiere llevar a cabo o del evento que ha acontecido, sin que haya un destinatario claro para este mensaje.

Los *intents* son utilizados de formas distintas:

- El sistema notifica a las aplicaciones mediante *intents* los eventos que ocurren en el dispositivo y que les competen, como cambios de estado en el hardware (por ejemplo, cuando se inserta una tarjeta de memoria SD en el teléfono), notificaciones de datos entrantes (por ejemplo, cuando llega un SMS), etc. Estos mensajes se conocen como *broadcast* (mensajes de multidifusión). El sistema también usa los *intents* para iniciar la ejecución de una aplicación desde el propio sistema, como por ejemplo desde el *launcher*.
- Nuestras aplicaciones pueden utilizar el mecanismo de los *intents* para llamar (ejecutar) otros componentes de otras aplicaciones.
- Un componente de nuestra aplicación puede lanzar otro de sus componentes mediante un *intent*, en el que normalmente se especificará explícitamente el componente destinatario.
- Los componentes de nuestra aplicación pueden usar *intents* para indicar que se ha producido algún evento relacionado con la aplicación, de manera que algún otro componente de la misma aplicación pueda reaccionar al respecto.

Para que un mecanismo tan genérico como el de los *intents* funcione, es necesario que las aplicaciones expongan de antemano qué tipos de mensajes van a escuchar, esto es, que indiquen mediante *intent-filters* (filtros de intenciones) qué tipos de mensajes *intent* pueden recibir. La declaración de los *intent-filters* se realiza en el manifiesto de la aplicación `AndroidManifest.xml`.

Por ejemplo, cuando el asistente de nuevo proyecto nos crea la actividad principal de nuestro proyecto, en el archivo `AndroidManifest.xml` inserta una etiqueta `<activity>` para la actividad y, dentro de ella, una etiqueta `<intent-filter>` para indicar lo que dicha actividad «sabe hacer». En el caso de la actividad principal, lo único que por defecto sabe hacer es «ser lanzada desde el *launcher*»:

**`app/src/main/AndroidManifest.xml`**

```xml
<manifest
    ...>
    <application
        ...>
        <activity android:name=".MainActivity">
            <intent-filter>
                <action android:name="android.intent.action.MAIN" />
                <category android:name="android.intent.category.LAUNCHER" />
            </intent-filter>
        </activity>
    </application>
</manifest>
```

Cuando se envía el *intent*, el sistema selecciona, de entre los componentes disponibles en el dispositivo, el más adecuado para dar respuesta al mensaje del *intent*. Si hay más de uno, y el usuario no ha seleccionado en el dispositivo una aplicación por defecto para dicho tipo de *intents*, el sistema mostrará al usuario una ventana de selección de la aplicación a usar, conocida como *chooser*.

> [!note]- 🖼️ Imagen: Chooser
> En los apuntes del aula hay aquí una imagen; solo se ve con la sesión iniciada: [abrir imagen](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/244507/mod_resource/content/1/files/chooser.jpg)

Por ejemplo, podemos hacer que nuestra aplicación lance un *intent* para enviar texto. El sistema lo detecta e inicia la actividad más adecuada para realizar dicha función, correspondiente a una actividad de alguna aplicación del sistema que haya indicado que es capaz de enviar texto, como por ejemplo las aplicaciones de mensajería o las de correo electrónico.

La ventaja de este sistema es que el desarrollador no tiene que conocer de antemano cómo se llama esta actividad ni en qué aplicación está, simplemente qué acción de entre las existentes quiere que contenga el *intent*.

El *intent* en sí no es más que una estructura de datos pasiva que encapsula una descripción abstracta de una acción u operación que queremos que sea realizada, junto con los datos necesarios, o, en el caso de los *broadcasts* (mensajes de difusión masiva), una descripción de un evento que ha ocurrido o que se está anunciando.

En un `Intent` podemos encontrar los siguientes datos:

- **Nombre del componente destinatario** (*ClassName*) (opcional): nombre del componente que queremos que reciba el mensaje. Está formado por el nombre del paquete de la aplicación destinataria y el nombre de la clase correspondiente al componente destino dentro de dicha aplicación. El conjunto de estos dos datos se denomina nombre completo de clase (*fully qualified class name*). Debemos tener en cuenta que se trata de un dato opcional, de manera que si se incluye, diremos que nuestro *intent* corresponde a un **intent explícito**, y si no se incluye, a un **intent implícito**.
- **Acción** (*Action*): cadena de texto que indica la acción a realizar. La clase `Intent` contiene muchas constantes de acción, aunque las acciones pueden estar definidas también en otras clases, e incluso nuestras aplicaciones pueden definir sus propias acciones. Dependiendo de la acción especificada deberán indicarse también una serie de datos adicionales para que sean tratados por la acción.
- **Datos** (*Data*): contiene la URI de los datos. Normalmente, cada tipo de acción lleva asociado un tipo de datos sobre el que trabajar distinto. Por ejemplo, si la acción es editar un SMS, no tiene sentido que el dato que la acompañe sea una dirección web, sino más bien el texto del SMS.
- **Tipo de datos** (*Type*): indica el tipo MIME de los datos. Algunas veces no hace falta indicarlo porque viene implícito en la URI de los datos, pero otras veces, como por ejemplo en el caso de ficheros, será necesario indicar el tipo MIME del fichero, ya que, por ejemplo, un fichero de audio no debe procesarse de igual forma que uno de texto.
- **Categorías** (*Category*): información adicional sobre el tipo de componente que debe atender el objeto `Intent`.
- **Extras** (*Extra*): datos almacenados en el `Intent` en un objeto `Bundle` (fardo, atillo), con formato clave-valor, que sirven para indicar información adicional. Algunas acciones necesitan de estos datos extras, como por ejemplo la acción de enviar un SMS, en el que el cuerpo del mensaje de texto deberá ser almacenado en un extra.
- **Banderas** (*Flags*): sirven para indicar el comportamiento del componente destino que atienda la petición.

La clase `Intent` nos proporciona distintas versiones del constructor que permiten establecer algunos de estos datos al crear el objeto `Intent`. Además, dispondremos de métodos *set* y *get* para establecer u obtener estos datos de manera individual, como `setClassName()`, `setAction()`, `setData()`, `setType()`, `addCategory()`, `putExtra()`, `addFlags()`, etc.

Como podemos comprobar, el *intent* no contiene en su interior ninguna indicación sobre el tipo de componente al que queremos enviarlo (actividad, servicio, *broadcast intent receiver* o *content provider*). Dicha indicación se realiza usando uno u otro método de envío del *intent*. Así, la clase `Context` define una serie de métodos para el envío de *intents*, entre los que destacamos:

- `startActivity(intent)`: para enviar un *intent* de manera que sea procesado por una actividad.
- `startService(intent)`: para enviar un *intent* de manera que sea procesado por un servicio.
- `sendBroadcast(intent)`: para enviar un *intent* de manera que sea procesado por un *broadcast intent receiver*.

El mecanismo de los *intents* proporciona una serie de ventajas, especialmente en el ámbito de la reusabilidad:

- Los componentes de unas aplicaciones pueden ser reutilizados en otras aplicaciones, simplemente mediante el envío de mensajes *intent*.
- Podemos usar en nuestras aplicaciones los componentes estándar que vienen de serie en nuestro dispositivo. Por ejemplo, si nuestra aplicación necesita que se seleccione una foto de entre las existentes en el sistema, no es necesario que escribamos una actividad para ello; podremos reutilizar la actividad correspondiente de la galería de fotos estándar de Android para nuestro dispositivo.
- Los componentes pueden ser reemplazados de una manera sencilla por nuevos componentes que lleven a cabo la misma tarea de una manera más óptima o que aporten una mayor funcionalidad, siempre y cuando especifiquen los mismos filtros, es decir, siempre y cuando puedan ser receptores de los mismos tipos de *intent*. Esta posibilidad de reemplazo sencillo incluye también a las actividades estándar del sistema, es decir, aquellas que vienen por defecto en la versión Android del dispositivo, de manera que si, por ejemplo, hemos desarrollado o instalado una aplicación mejor que la aplicación que viene de serie en el dispositivo para el manejo de la cámara de fotos, podemos hacer que la nueva aplicación sea la que se use por defecto.

---

## 2. Intents implícitos

Existen dos grupos principales de *intents*: los implícitos y los explícitos.

> [!definition] Intent implícito
> Un *intent* implícito es aquel que **no** tiene establecido el destinatario, por lo que el sistema debe buscarlo entre los posibles candidatos.

Para decidir el destinatario, el sistema tiene en cuenta, entre otras cosas, el método usado para enviarlo. Si se ha usado el método `startActivity(intent)` de la clase `Context`, el componente destinatario debe ser una actividad, mientras que si usamos `startService(intent)` debe tratarse de un servicio.

En el siguiente código podemos ver cómo crear un *intent* implícito. El constructor recibe, en este caso, la acción (`ACTION_VIEW`) y la URI de los datos (la correspondiente a la URL `http://www.iessaladillo.es`).

**Creación de un Intent implícito**

```kotlin
val intent = Intent(Intent.ACTION_VIEW, Uri.parse("http://www.iessaladillo.es"))
```

Cuando creamos un *intent* implícito deberemos especificar siempre la acción (*action*) que queremos llevar a cabo. Dependiendo de la acción, puede que tengamos que establecer la URI de los datos (*data*) e incluso una serie de datos extra (*extra*) necesarios para que la acción se pueda llevar a cabo con éxito. Por ejemplo, si queremos enviar un mensaje de texto, creamos un `intent` cuya acción sea `ACTION_SEND`, su tipo MIME sea `text/plain` y que posea un dato extra denominado `EXTRA_TEXT` con el contenido del mensaje, como vemos en el siguiente código.

**Creación de un intent implícito con extras**

```kotlin
val intent = Intent(Intent.ACTION_SEND)
intent.type = "text/plain"
intent.putExtra(android.content.Intent.EXTRA_TEXT, "Hola a todos")
```

En el código anterior, al crear el *intent* pasamos al constructor solamente la acción. Después usamos el método `setType()` para establecer el tipo MIME del *intent* a `text/plain`, indicando que se trata de texto simple. Posteriormente, añadimos con el método `putExtra()` un dato extra al *intent* cuya clave es `EXTRA_TEXT` y cuyo valor es `Hola a todos`.

La mayoría de los métodos de la clase `Intent` retornan el propio *intent*, por lo que podemos mejorar el código anterior usando una sintaxis fluida:

**Sintaxis fluida en la clase Intent**

```kotlin
val intent = Intent(Intent.ACTION_SEND)
    .setType("text/plain")
    .putExtra(Intent.EXTRA_TEXT, "Hola a todos")
```

A la hora de seleccionar los candidatos se realizará una comparación entre los contenidos encapsulados en el propio `Intent` con los **intent-filters** establecidos por cada componente. Los filtros son el mecanismo que establece Android para que los componentes puedan indicar al sistema los tipos de mensajes `Intent` que son capaces de manejar y que son, por tanto, candidatos a recibir. De hecho, si un componente no define ningún filtro, el sistema no lo tendrá en cuenta a la hora de buscar candidato para ningún tipo de *intent* implícito. Los componentes pueden establecer filtros respecto a los tipos de datos que pueden procesar, las acciones a las que pueden responder o la categoría del componente destino.

Finalmente, si una vez realizado el proceso de selección hay varios componentes que cumplen todos los requisitos para ser destinatarios del `Intent`, el sistema mostrará al usuario una ventana de selección, llamada *chooser* (seleccionador), para que elija qué componente quiere que se utilice en la llamada y, por tanto, reciba el `Intent`.

También puede darse el caso de que el sistema no encuentre ningún componente apto para recibir el mensaje, en cuyo caso se lanza una excepción `ActivityNotFoundException`, que deberemos controlar si no queremos que se produzca un error de ejecución en nuestra aplicación. Por ejemplo:

**Captura de excepción en envío de intent implícito**

```kotlin
try {
    startActivity(intent)
} catch (e: ActivityNotFoundException) {
    Toast.makeText(this, "No hay ninguna aplicación para realizar la acción",
        Toast.LENGTH_SHORT).show()
}
```

Otra opción, en vez de capturar la excepción, es, antes de enviar el *intent*, comprobar que hay alguna actividad que lo pueda recibir. Para ello podemos usar el método `resolveActivity(packageManager)` de nuestro *intent*, que retornará `null` si ninguna actividad puede recibirlo.

**Comprobación antes de envío de intent implícito**

```kotlin
if (intent.resolveActivity(packageManager) != null) {
    startActivity(intent)
}
```

> [!warning] Cuidado
> Nunca debemos dar por hecho que en el dispositivo va a existir al menos una actividad que va a saber tratar el *intent*, por lo que siempre que enviemos un *intent* implícito deberemos usar alguna de las dos técnicas anteriores.

Android define en la clase `Intent` una serie de constantes estándar para las acciones. Veamos el significado de las más usadas:

- `ACTION_VIEW`: mostrar al usuario los datos proporcionados. `getData()` debe contener la URI de los datos a mostrar. La actividad que actuará como destinataria se elige examinando el tipo de URI suministrada.
- `ACTION_PICK`: elegir un elemento concreto de un *content provider*, retornando el elemento seleccionado. `getData()` debe contener una URI que represente un *content provider*. Retorna la URI del elemento seleccionado, que se puede obtener mediante el método `getData()` del objeto `Intent` retornado. Para determinar qué actividad debe abrirse se examinan las características de la URI recibida.
- `ACTION_DIAL`: marcar un número de teléfono. El comienzo de la llamada lo debe hacer el usuario manualmente. `getData()` debe contener la URI del número de teléfono a marcar. Si no se especifica, simplemente muestra la pantalla de marcación.
- `ACTION_CALL`: realizar una llamada a un número de teléfono especificado. `getData()` debe contener la URI con el número de teléfono al que llamar. Requiere que la aplicación llamadora disponga del permiso necesario para hacer llamadas.
- `ACTION_SEND`: enviar datos a un destinatario remoto (no a otra aplicación). El destinatario de los datos no se especifica en la llamada, sino que el receptor del *intent* deberá preguntar al usuario quién es el destinatario. Normalmente se usa junto con una pantalla de selección (*chooser*) para que el usuario elija cómo enviar los datos. `getExtras()` debe contener un campo extra `EXTRA_TEXT` o `EXTRA_STREAM`, con los datos a enviar. `getType()` debe contener el tipo MIME de los datos a enviar, que será `text/plain` si hemos especificado el campo extra `EXTRA_TEXT`. Se pueden especificar otros campos extra que pueden ser interpretados por algunos receptores, como `EXTRA_EMAIL` (email), `EXTRA_CC` (con copia), `EXTRA_BCC` (con copia oculta) o `EXTRA_SUBJECT` (asunto), si lo que se quiere enviar es un email.
- `ACTION_SENDTO`: enviar un mensaje a un destinatario especificado en los datos. `getData()` es la URI del destinatario.
- `ACTION_SEARCH`: realizar una búsqueda. `getStringExtra(SearchManager.QUERY)` debe contener el texto a buscar. Si no se especifica, activa la interfaz de usuario para búsquedas.
- `ACTION_WEB_SEARCH`: realiza una búsqueda en la web. `getStringExtra(SearchManager.QUERY)` debe contener el texto a buscar. Si el texto es una URL que comienza por `http:` o `https:`, se mostrará dicha URL. Si es texto, se realizará una búsqueda en Google.

A continuación se muestran ejemplos de creación de *intents* para algunas de las acciones más habituales:

**Intents implícitos más habituales**

```kotlin
fun newViewUriIntent(uri: Uri) = Intent(Intent.ACTION_VIEW, uri)

fun newWebSearchIntent(text: String): Intent =
    Intent(Intent.ACTION_WEB_SEARCH)
        .putExtra(SearchManager.QUERY, text)

fun newDialIntent(phoneNumber: String) =
    Intent(Intent.ACTION_DIAL, Uri.parse("tel:${phoneNumber.trim()}"))

fun newShowInMapIntent(longit: Double, lat: Double, zoom: Int) =
    Intent(Intent.ACTION_VIEW, Uri.parse("geo:$longit,$lat?z=$zoom"))

fun newSearchInMapIntent(text: String) =
    Intent(Intent.ACTION_VIEW, Uri.parse("geo:${text.trim()}"))

fun newViewContactsIntent() =
    Intent(Intent.ACTION_VIEW, Uri.parse("content://contacts/people/"))

fun newSendSMSIntent(phoneNumber: String, body: String) =
    Intent(Intent.ACTION_SENDTO, Uri.parse("sms:${phoneNumber.trim()}"))
        .putExtra("sms_body", body)
```

> [!question] Ejercicio
> Realiza una aplicación que permita introducir una dirección y que proporcione dos botones: uno que permita buscar en Internet la dirección introducida y otro que permita mostrar en un mapa dicha dirección.

---

## 3. Intents explícitos

En otras ocasiones sí que sabemos de antemano el componente destinatario al que queremos que se envíe el *intent*.

> [!definition] Intent explícito
> Un *intent* explícito es aquel en el que se ha establecido explícitamente el nombre de la clase correspondiente al componente destinatario.

En este caso, el sistema no tendrá que buscar los componentes candidatos a recibir el mensaje (viene especificado explícitamente dentro de él), por lo que simplemente enviará el *intent* al componente destinatario, independientemente de los filtros que este haya establecido. Es más, el hecho de que un componente haya establecido filtros no lo inhabilita en absoluto para recibir *intents* explícitos.

El tipo de componente destinatario tiene que ir acorde con el método usado para el envío del *intent*. Por ejemplo, si el destinatario es una actividad, debemos usar el método `startActivity(intent)`; si es un servicio, `startService(intent)`, etc.

Los *intents* explícitos se usan principalmente para llamar a componentes de nuestras propias aplicaciones, de los que sabemos su nombre completo de clase, reservando los *intents* implícitos para el resto de los casos.

Para crear un *intent* explícito usamos el constructor de la clase `Intent(context, className)`, pasándole como argumentos el contexto y el `.class` de la clase correspondiente al componente destinatario.

Independientemente de si se trata de un *intent* implícito o explícito, el componente que crea el *intent* puede incluir en él una serie de datos adicionales o extras a través del método `putExtra(clave, valor)`. Cada dato viene representado por una dupla clave-valor, donde la clave es una cadena de caracteres que le asignamos nosotros para identificar el dato en el *intent*.

También podemos establecer de una vez todos los extras del *intent* mediante el método `putExtras(bundle)`. Si queremos construir el *bundle* de una forma más elegante, podemos usar la función `bundleOf(pair...)`, que recibe un *varargs* de objetos `Pair` (par clave-valor). Para construir cada par podemos usar el método infix `to` que ya conocemos de Kotlin.

Por ejemplo, si queremos crear un *intent* para lanzar la actividad `DetailActivity` que debe recibir dos extras, uno correspondiente a un nombre y otro a una edad, haríamos:

**Creación elegante de un Intent con extras**

```kotlin
private const val EXTRA_NAME = "EXTRA_NAME"
private const val EXTRA_AGE = "EXTRA_AGE"

val intent = Intent(this, DetailActivity::class.java)
    .putExtras(bundleOf(EXTRA_NAME to name, EXTRA_AGE to age))
```

A la hora de crear una segunda actividad en nuestra aplicación, se recomienda usar el asistente de creación de actividades, en el menú `New -> Activity`. La ventaja de ello es que el asistente agrega automáticamente la actividad al manifiesto de la aplicación. Si simplemente creamos una clase que extienda de `AppCompatActivity`, debemos acordarnos de agregar manualmente la actividad al manifiesto, o de lo contrario se producirá una excepción `ActivityNotFoundException` en la llamada al método `startActivity()` si usamos dicha actividad como destinatario de un *intent* explícito.

Es habitual que en el `companion object` de la actividad destinataria se cree un método que retorne el `Intent` que debe suministrarse para «llamar» a dicha actividad. Esta técnica permite que el desarrollador de la actividad llamadora no tenga que conocer de memoria qué extras debe proporcionar en el *intent* ni sus claves, sino tan solo conocer el nombre del método estático que debe usar.

**`app/src/main/java/[paquete]/DetailActivity.kt`**

```kotlin
class DetailActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_NAME = "EXTRA_NAME"
        const val EXTRA_AGE = "EXTRA_AGE"

        fun newIntent(context: Context, name: String, age: Int) =
            Intent(context, DetailActivity::class.java)
                .putExtras(bundleOf(EXTRA_NAME to name, EXTRA_AGE to age))
    }

    // ...
}
```

A la hora de llamar a esta actividad desde `MainActivity` haríamos:

**`app/src/main/java/[paquete]/MainActivity.kt`**

```kotlin
class MainActivity : AppCompatActivity() {
    // ...

    private fun navigateToDetailActivity(name: String, age: Int) {
        startActivity(DetailActivity.newIntent(this, name, age))
    }
}
```

---

## 4. Recepción de un intent

La actividad que ha sido llamada, ya sea mediante un *intent* implícito o uno explícito, puede acceder al objeto `Intent` con el que fue llamada a través del método `getIntent()` de la actividad (ten en cuenta que en Kotlin accederemos directamente con `intent` por el acceso a propiedad).

Una vez obtenido, podemos acceder a los distintos datos que lo componen a través de los métodos específicos de la clase `Intent`, como `getAction()`, para obtener la acción; `getData()`, para obtener la URI de los datos; o `getExtras()`, para obtener los datos extras, etc.

El método `getExtras()` del *intent* retorna un objeto `Bundle` que contiene los pares clave-valor con los datos extra insertados en el *intent* por el componente llamador. Si queremos obtener uno de estos datos tendremos que usar el método adecuado de la clase `Bundle`, dependiendo del tipo de dato del valor, como por ejemplo `getString(extraKey)` para obtener un dato de tipo cadena de caracteres, `getInt(extraKey, defaultValue)` para obtener un dato de tipo entero, etc. Todos estos métodos recibirán como parámetro la clave (el identificador) del dato que se quiere obtener.

La mayoría de estos métodos recibirán un segundo parámetro correspondiente al valor por defecto que queremos que retornen si no se encuentra en el *intent* un extra con la clave especificada. En el caso de `getString(extraKey)` se retornará `null` si no se encuentra.

La clase `Intent` dispone también de métodos `getStringExtra(extraKey)`, `getIntExtra(extraKey, defaultValue)`, etc., para acceder directamente a un extra sin tener que obtener previamente el `Bundle`.

En el caso de que el envío de determinados datos sea obligatorio, podemos usar el método `hasExtra(extraKey)` del *intent* para comprobar si se ha recibido algún dato con dicha clave, en cuyo caso contrario podemos lanzar una excepción.

Este proceso de obtención de los datos recibidos en el *intent* debe realizarse una vez la actividad esté disponible, esto es, en el `onCreate()` de la actividad receptora.

**`app/src/main/java/[paquete]/DetailActivity.kt`**

```kotlin
class DetailActivity : AppCompatActivity() {

    private val name: String by lazy {
        intent?.getStringExtra(EXTRA_NAME) ?:
            throw IllegalArgumentException("DetailActivity needs to receive name as extra")
    }
    private val age: Int by lazy {
        if (intent != null && intent.hasExtra(EXTRA_AGE)) intent.getIntExtra(EXTRA_AGE, 0)
        else throw IllegalArgumentException("DetailActivity needs to receive age as extra")
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // ...
        // Accedemos a las variables name y age
    }

    // ...

    companion object {
        const val EXTRA_NAME = "EXTRA_NAME"
        const val EXTRA_AGE = "EXTRA_AGE"

        fun newIntent(context: Context, name: String, age: Int) =
            Intent(context, DetailActivity::class.java)
                .putExtras(bundleOf(EXTRA_NAME to name, EXTRA_AGE to age))
    }
}
```

> [!tip] Sugerencia
> Para mejorar el código anterior, crea *extension functions* `Intent.requireStringExtra(extraKey)`, `Intent.requireIntExtra(extraKey)`, etc., que podamos usar directamente desde la lambda de `lazy`.

---

## 5. Escenario 3: Navegación entre actividades

Este escenario ocurre cuando el usuario navega desde una `Activity1` a una `Activity2`, después pulsa Back para volver a la `Activity1` y después pulsa Back para salir de esta.

> [!note]- 🖼️ Imagen: Escenario 3
> En los apuntes del aula hay aquí una imagen; solo se ve con la sesión iniciada: [abrir imagen](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/244507/mod_resource/content/1/files/lifecycle-scene3.png)

Debemos fijarnos en que el sistema llama a `onSaveInstanceState(bundle)` en `Activity1`, pero **no** se llama a `onRestoreInstanceState(bundle)` cuando se vuelve a `Activity1`. El motivo es que, si estando en `Activity2` se produce un cambio de configuración (ya lo veremos), `Activity1` será destruida y recreada cuando vuelva a estar en primer plano, por lo que es importante guardar su estado. Otro motivo es que, si el sistema mata el proceso por falta de recursos, debemos tener guardado el estado de `Activity1` para que, cuando se vuelva a iniciar la aplicación, se pueda restaurar dicha actividad.

---

## 6. Ejercicio

> [!question] Ejercicio · Proyecto CodigoPostal
> Realiza una aplicación Kotlin cuya actividad principal permita al usuario introducir un código postal y, al pulsar un botón, se navegue hacia otra actividad que muestre el código postal introducido por el usuario en la actividad anterior. El código postal deberá ser recibido obligatoriamente.

---

## Esquema resumen de conceptos clave

| Concepto | Sintaxis | Idea clave |
| --- | --- | --- |
| `Intent` | Mensaje asíncrono | Encapsula una acción y sus datos; no indica el tipo de componente. |
| Datos del intent | `ClassName` · `Action` · `Data` · `Type` · `Category` · `Extra` · `Flags` | `ClassName` es opcional; si está, el intent es explícito. |
| Envío | `startActivity()` · `startService()` · `sendBroadcast()` | El método decide el tipo de componente destinatario. |
| *Intent-filter* | `<intent-filter>` en `AndroidManifest.xml` | Declara qué mensajes sabe atender un componente. |
| Intent implícito | `Intent(Intent.ACTION_VIEW, uri)` | Sin destinatario: lo busca el sistema entre los candidatos. |
| Acciones comunes | `ACTION_VIEW` · `ACTION_PICK` · `ACTION_DIAL` · `ACTION_CALL` · `ACTION_SEND` · `ACTION_SENDTO` · `ACTION_SEARCH` · `ACTION_WEB_SEARCH` | Cada acción necesita unos datos concretos. |
| *Chooser* | Ventana de selección | Aparece si hay varios candidatos. |
| Sin candidatos | `ActivityNotFoundException` · `resolveActivity(packageManager)` | Captura la excepción o comprueba antes de enviar. |
| Intent explícito | `Intent(context, DetailActivity::class.java)` | Destinatario conocido; ignora los filtros. |
| Extras | `putExtra(clave, valor)` · `putExtras(bundleOf(clave to valor))` | Pares clave-valor que viajan con el intent. |
| `newIntent` | `companion object` de la actividad | Encapsula la construcción del intent y sus claves. |
| Recepción | `intent` · `getStringExtra()` · `getIntExtra()` · `hasExtra()` | Se leen en `onCreate()`; `hasExtra` comprueba los obligatorios. |

## Relaciones

- Tema anterior: [[14 - Actividades y tareas]] — el ciclo de vida, la *back stack* y el escenario 3.
- [[13 - Menús]] — las acciones del menú lanzan *intents*.
- [[12 - App bar]] — el icono de navegación y las acciones de la barra.
- [[04 - Vistas básicas I]] — el contexto (`this`) y las vistas que lanzan los *intents*.
- Índice: [[DAM/Programacion_Multimedia_y_Dispositivos_Moviles/Indice|Índice de PMDM]]

## Para repasar

- [ ] Explicar qué es un *intent* y qué datos puede contener.
- [ ] Diferenciar *intent* implícito y explícito.
- [ ] Enviar un *intent* implícito y controlar `ActivityNotFoundException`.
- [ ] Crear un *intent* explícito con extras usando `bundleOf` y `to`.
- [ ] Recibir los extras en la actividad destinataria (`getStringExtra`, `hasExtra`).
- [ ] Explicar el escenario 3 y por qué no se llama a `onRestoreInstanceState`.
