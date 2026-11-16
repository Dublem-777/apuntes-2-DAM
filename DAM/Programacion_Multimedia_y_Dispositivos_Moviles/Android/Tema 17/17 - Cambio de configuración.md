---
asignatura: Optativa
tema: 17
tipo: tema
estado: completo
fecha: 2026-11-04
tags:
  - DAM/tema
  - DAM/optativa/android-configuracion
---

# 17 · Cambio de configuración

> [!info] Asignatura
> **Optativa** · [[DAM/Programacion_Multimedia_y_Dispositivos_Moviles/Indice|temario en Programación Multimedia y Dispositivos Móviles]] · Tema 17 · Android (vistas)
> Tema anterior: [[16 - Resultado de una actividad]]

> [!info] Material de referencia
> [Cambio de configuración](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/244507/mod_resource/content/1/a17%20-%20Cambio%20de%20configuracion/)

## Índice del tema

- [[#1. Fijar la orientación de una actividad]]
- [[#2. Consecuencias de un cambio de configuración]]
- [[#3. Recursos específicos para configuraciones]]
- [[#4. Preservar el estado de la IU durante cambio de configuración]]
- [[#5. onSaveInstanceState y onRestoreInstanceState]]
- [[#6. Escenario 4: Cambio de configuración con actividad en primer plano]]
- [[#7. Parcelable]]
- [[#8. Ejercicio]]

---

## 1. Fijar la orientación de una actividad

Hasta ahora no nos hemos preguntado qué pasaría si giráramos la pantalla del dispositivo. Para empezar, nuestro *layout* no se vería correctamente en una orientación apaisada (*landscape*).

Algunas aplicaciones solo tienen sentido en una determinada orientación de pantalla; por ejemplo, los juegos que deben ser apaisados. Por este motivo, podemos fijar la orientación de la actividad al modo retrato (*portrait*) o al modo apaisado (*landscape*).

Para ello, en la declaración de la actividad en el manifiesto de la aplicación, esto es, en el archivo `AndroidManifest.xml`, estableceremos el atributo `android:screenOrientation` al valor `portrait` o `landscape`.

**`app/src/main/AndroidManifest.xml`**

```xml
<manifest package="es.iessaladillo.pedrojoya.login"
    xmlns:android="http://schemas.android.com/apk/res/android">

    <application
        android:allowBackup="true"
        android:icon="@mipmap/ic_launcher"
        android:label="@string/app_name"
        android:roundIcon="@mipmap/ic_launcher_round"
        android:supportsRtl="true"
        android:theme="@style/AppTheme">

        <activity
            android:name=".MainActivity"
            android:screenOrientation="portrait">
            <intent-filter>
                <action android:name="android.intent.action.MAIN" />
                <category android:name="android.intent.category.LAUNCHER" />
            </intent-filter>
        </activity>
    </application>
</manifest>
```

---

## 2. Consecuencias de un cambio de configuración

Por defecto, cuando se produce un cambio de configuración del dispositivo, como por ejemplo cuando se cambia la orientación de pantalla, se cambia el idioma o se abre un teclado físico, el sistema procede a destruir y volver a recrear la actividad que estuviera en ejecución, pasando por todos los estados correspondientes de su ciclo de vida.

Gracias a este proceso de destrucción y recreación, la actividad puede adaptarse a la nueva configuración, cargando los recursos alternativos adecuados para esta. Por ejemplo, si el usuario ha cambiado el idioma del dispositivo, la aplicación deberá usar los recursos de cadena del nuevo idioma; o si ha cambiado su orientación, la aplicación deberá usar el *layout* adecuado para la nueva orientación.

Aunque este proceso es útil para que se seleccionen automáticamente los recursos adecuados según la configuración, supone un reto para el programador, ya que, dado que la actividad es destruida, deberemos guardar el estado de su interfaz de usuario para que no se pierda.

Para ayudarnos en esta tarea el sistema proporciona varias herramientas, que estudiaremos en breve.

---

## 3. Recursos específicos para configuraciones

Para que nuestra aplicación haga uso de recursos específicos para ciertas configuraciones de dispositivo será necesario crear subcarpetas específicas dentro de la carpeta `res/` de nuestro proyecto.

Los nombres de estas subcarpetas serán los mismos que los de las subcarpetas por defecto, pero añadiéndoles uno o más sufijos calificadores, separados por guiones, indicativos de la configuración de dispositivo para la que queremos que se usen los recursos que contenga dicha carpeta.

Por ejemplo, los recursos gráficos contenidos en la carpeta `res/drawable-es-land/` serán los seleccionados automáticamente por el sistema al hacer referencia a ellos desde nuestro programa cuando este se esté ejecutando en un dispositivo configurado con el idioma español (`es`) y cuya pantalla se encuentre en orientación apaisada (`land`).

El orden de los sufijos calificadores no es intercambiable, debiendo atenerse al orden que se detalla a continuación. Normalmente esto no es un problema, porque si utilizamos el asistente de creación de recursos de Android Studio, en el que seleccionaremos uno o más calificadores, Android Studio creará para nosotros la subcarpeta correspondiente con el orden de sufijos calificadores adecuado.

Veamos los calificadores más usados, respetando el orden en el que deben usarse:

- **Idioma y región**: por ejemplo `es` (español), `en-rUS` (inglés de EE. UU.).
- **Orientación de pantalla**: `port` (retrato), `land` (apaisado).
- **Versión de API de Android**: por ejemplo `v24` (API 24).
- **Anchura mínima de pantalla**: por ejemplo `sw600dp`. Hace referencia al valor menor entre la altura y la anchura del dispositivo. Nos sirve para asegurarnos de que, independientemente de la orientación actual de la pantalla, nuestra aplicación va a disponer de al menos N dps para mostrar su interfaz de usuario. Se usa básicamente para poder distinguir cuándo nuestra aplicación se está usando en un dispositivo tipo *tablet* y así usar un diseño específico para este tipo de dispositivos. El calificador `sw600dp` se emplea para *tablets* de 7″ y el calificador `sw720dp` para *tablets* de 10″.

Debemos tener en cuenta que hay ciertas normas respecto al uso de los calificadores:

- Se pueden especificar varios calificadores separados por el carácter `-` (guión), pero respetando el orden de la lista anterior.
- No se pueden anidar directorios.
- Solo se permite indicar un valor de cada tipo de calificador para una subcarpeta. Por ejemplo, no es válido `res/drawable-es-fr`.

---

## 4. Preservar el estado de la IU durante cambio de configuración

Como hemos comentado, cuando se produce un cambio de orientación la actividad será destruida y recreada automáticamente por el sistema, con objeto de usar la versión de los recursos adecuada para la nueva configuración. El problema de esta destrucción y reconstrucción es que es necesario preservar el estado en el que se encuentra la interfaz de usuario de la actividad antes de que esta sea destruida, y restaurarlo una vez sea recreada.

Afortunadamente, en esta ardua tarea no estamos solos. El sistema será capaz de guardar y restaurar de manera automática los datos de las vistas de la interfaz de usuario a los que le hayamos asignado un `id`.

Por ejemplo, si tenemos una vista `EditText` en la que el usuario ha introducido un texto, el sistema guardará automáticamente dicho texto cuando la actividad vaya a ser destruida, y lo colocará de nuevo en ese `EditText` cuando la actividad se haya recreado. Este es el motivo por el que es tan importante que **asignemos un `id` a todas las vistas de la interfaz de usuario**.

A continuación se muestra la información que es salvada y restaurada automáticamente por el sistema en los tipos de vistas que ya conocemos:

- En las vistas `TextView` se retendrá automáticamente el texto introducido por el usuario, la selección del texto y el texto de error, pero solo si se ha seleccionado texto o se ha establecido el atributo `android:freezesText="true"`. En caso contrario no se retendrá nada.
- En las vistas `EditText` se retendrá automáticamente el texto, la selección del texto y el texto de error.
- En las vistas que hereden de `CompoundButton`, como `CheckBox`, `RadioButton` o `SwitchCompat`, se retendrá automáticamente el estado de chequeo.
- En las vistas `ProgressBar` se retendrá automáticamente el nivel de progreso.
- En las vistas `NestedScrollView` se retendrá la posición de *scroll*.

Visto lo anterior, debemos tener en cuenta dos aspectos muy importantes:

- **No** se retendrán automáticamente todas las propiedades de las vistas. Por ejemplo, el estado de visibilidad (*visibility*) o el estado de habilitación (*enabled*) no son preservados automáticamente.
- **No** se retendrán de manera automática las variables a nivel de clase (*fields*) de la propia actividad.

Con objeto de que podamos complementar dicho proceso de preservación automática, Android proporciona una serie de técnicas para poder salvar y restaurar el estado de la actividad durante, por ejemplo, un cambio de orientación. Veamos algunas de ellas.

---

## 5. onSaveInstanceState y onRestoreInstanceState

Una de las alternativas que nos proporciona Android para preservar el estado de la actividad durante un cambio de configuración es el empleo de un par de *hook methods* adicionales, que complementan el ciclo de vida básico de la actividad. Estos métodos son usados además internamente por el sistema para preservar automáticamente algunas propiedades de las vistas, como vimos en el apartado anterior.

El método `onSaveInstanceState(bundle)` se ejecuta cuando el sistema debe destruir la actividad, pero es muy probable que esta se vuelva a usar posteriormente. Usaremos este método para guardar en el objeto `Bundle` recibido todo aquello que queremos preservar y que no haya sido preservado automáticamente por el sistema.

La implementación de este método en la clase `Activity` realiza el trabajo de llamar al método `onSaveInstanceState(bundle)` de cada vista de la actividad para que esta salve algunas de sus propiedades, tal y como explicamos en el apartado anterior. Por este motivo, obligatoriamente debemos llamar a `super.onSaveInstanceState(bundle)` en la implementación de dicho método en nuestra actividad.

La ejecución de una actividad a menudo requiere del uso de una serie de atributos que almacenan valores necesarios para controlar su comportamiento, como por ejemplo elecciones previas del usuario que condicionan el funcionamiento actual, valores calculados que determinan cómo se muestran ciertos elementos de la actividad, etc. Esto es, datos que evolucionan a medida que el usuario va utilizando la actividad y que no se guardan directamente en las vistas mostradas, aunque puedan determinar su aspecto o funcionamiento. Todo eso forma también parte del estado de la actividad y, en caso de perderse, podría provocar que la actividad ya no se comportase de la misma forma cuando el usuario regresara a ella después del cambio de configuración.

Para guardar toda esta información utilizaremos el método `onSaveInstanceState(bundle)`, que recibe el mismo objeto `Bundle` que después obtendrá el método `onCreate(bundle)` y también `onRestoreInstanceState(bundle)`. En dicho *bundle* almacenaremos los datos de la actividad que queramos guardar, en formato de pares clave-valor. Por ejemplo:

**`app/src/main/java/[paquete]/MainActivity.kt`**

```kotlin
private const val STATE_COUNT = "STATE_COUNT"

class MainActivity : AppCompatActivity() {

    private var count: Int = 0

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putInt(STATE_COUNT, count)
    }

    // ...
}
```

Como vemos en el código anterior, cada valor a preservar es almacenado usando una clave correspondiente a una cadena de caracteres.

Por su parte, el método `onRestoreInstanceState(bundle)` sirve para recuperar los datos almacenados en `onSaveInstanceState(bundle)`. La versión del método en la clase `Activity` ya se encarga de recuperar la información de las vistas que hubiera sido preservada automáticamente, por lo que en nuestra implementación, además de llamar a `super.onRestoreInstanceState(bundle)`, tan solo tendríamos que restaurar los datos específicos que hayamos guardado nosotros.

Este método no se suele utilizar habitualmente, dado que el objeto *bundle* que recibe es exactamente el mismo que recibe `onCreate(bundle)`, por lo que la recuperación se suele hacer allí, ya que de todas formas debemos implementar `onCreate(bundle)` para otros menesteres.

Cuando se inicia una actividad sin provenir de un estado anterior, el *bundle* recibido por el método `onCreate(bundle)` será `null`, lo que nos permite determinar si debemos o no restaurar un estado anterior.

**`app/src/main/java/[paquete]/MainActivity.kt`**

```kotlin
private const val STATE_COUNT = "STATE_COUNT"

class MainActivity : AppCompatActivity() {

    private lateinit var binding: MainActivityBinding
    private var count: Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        restoreInstanceState(savedInstanceState)
        // ...
    }

    private fun restoreInstanceState(savedInstanceState: Bundle?) {
        if (savedInstanceState != null) {
            count = savedInstanceState.getInt(STATE_COUNT, 0)
        }
    }

    // ...
}
```

Un aspecto importante es que `onSaveInstanceState(bundle)` **no está pensado para almacenar grandes cantidades de datos**. De hecho, se puede producir una excepción `TransactionTooLargeException` en ese caso.

En realidad, `onSaveInstanceState(bundle)` debe usarse para almacenar la mínima cantidad de información necesaria para poder recuperar posteriormente los datos que se estaban mostrando en pantalla antes del cambio de configuración o de la destrucción de la actividad por falta de recursos.

Por ejemplo, si en pantalla debemos mostrar los datos de un usuario, y dichos datos han sido obtenidos de una base de datos a partir del `id` del usuario, en el método `onSaveInstanceState(bundle)` no deberíamos tratar de almacenar en el *bundle* el objeto usuario completo, sino tan solo su `id`, ya que a partir de él podemos obtener el resto de datos.

Otra característica muy importante es que, como vimos en el apartado «Escenario 2», el sistema llama al método `onSaveInstanceState(bundle)` cuando se navega a otra actividad, por si estando en segundo plano el sistema destruye la actividad por falta de recursos. En ese caso, el *bundle* correspondiente será guardado en memoria, de manera que cuando se vuelva a entregar la actividad se le entregará ese mismo *bundle* al método `onCreate(bundle)`, para que la actividad pueda recuperar el estado anterior a la destrucción.

Para probar esta característica, basta con ejecutar la aplicación, modificar su estado, pulsar la tecla Home y, desde la ventana de *LogCat* de Android Studio, pulsar el botón para terminar la aplicación. Después, si desde el *launcher* volvemos a lanzar la aplicación, la actividad recibirá el *bundle* guardado antes de la destrucción.

También podemos simular el mismo comportamiento configurando nuestro dispositivo para que las actividades sean destruidas automáticamente cuando salgamos de ellas, activando la opción `Settings -> Developer settings -> Don't keep activities`.

---

## 6. Escenario 4: Cambio de configuración con actividad en primer plano

Este escenario ocurre cuando, estando la actividad en primer plano, el usuario produce un cambio de configuración, por ejemplo rotando el dispositivo, cambiando el idioma, etc.

> [!note]- 🖼️ Imagen: Escenario 4
> En los apuntes del aula hay aquí una imagen; solo se ve con la sesión iniciada: [abrir imagen](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/244507/mod_resource/content/1/files/lifecycle-scene4.png)

Como vemos, la actividad es destruida, pero se preserva su estado en un *bundle*, que luego le es entregado a la nueva instancia de la actividad al ser recreada.

---

## 7. Parcelable

Como hemos comentado en secciones anteriores, usamos un objeto de la clase `Bundle` tanto para pasar datos de una actividad a otra a través de los extras de un *intent*, como para almacenar el estado de nuestra actividad ante un cambio de configuración, gracias al método `onSaveInstanceState(bundle)`, que podremos recuperar en `onCreate(bundle)` o en `onRestoreInstanceState(bundle)`.

La clase `Bundle` dispone de una serie de métodos para escribir en él o leer de él un dato simple, como por ejemplo `putString(key, string)` y `getString(key)` para escribir o leer, respectivamente, una cadena de caracteres, o `putInt(key, integer)` y `getInt(key)` para un entero.

Sin embargo, cuando el número de datos a almacenar en el `Bundle` es alto o todos ellos corresponden a propiedades de un mismo objeto, estos métodos individuales no son efectivos. Supongamos que modelamos las propiedades y métodos relativos a un alumno en una clase llamada `Student`, y que una actividad quiere pasar a otra actividad un objeto de esta clase. Para ello tendríamos que almacenar una a una las propiedades del alumno en el *bundle*, con alguno de los métodos descritos en el párrafo anterior. Pero ¿no sería más efectivo poder almacenar en el *bundle* el objeto alumno completo de una sola vez?

Para ello Java nos proporciona la interfaz `Serializable`, que usa reflexión para serializar los campos de nuestro objeto. De esta manera, si nuestra clase `Student` implementa `Serializable`, podríamos almacenar un alumno en un *bundle* haciendo uso del método `putSerializable(key, serializable)` de la clase `Bundle` y recuperarlo haciendo `bundle.getSerializable(key) as Student`.

> [!definition] Serializar
> La serialización consiste en convertir una determinada estructura de datos, como un objeto o una lista de objetos, en una secuencia de datos concatenados, uno después del otro, como una gran ristra de ceros y unos.

Sin embargo, la interfaz `Serializable` **no** es adecuada para Android, al ser un proceso lento debido a la reflexión y a que se crean muchos objetos intermedios que deben ser recolectados por el recolector de basura.

Para solucionar este problema Android nos proporciona la interfaz `Parcelable`, cuyo cometido es similar a la interfaz `Serializable` pero sin usar reflexión. Así, nuestra clase `Student` debe implementar la interfaz `Parcelable` (empaquetable), que permite que nuestro objeto pueda ser escrito en un `Parcel` (paquete), que es un contenedor para el envío de mensajes. Para almacenar un objeto `Parcelable` en un `Bundle` usaremos el método `putParcelable(key, parcelable)` y para extraerlo del *bundle* usaremos `bundle.getParcelable(key)`.

Por su parte, para almacenar un `Parcelable` como extra de un *intent* usaremos el método `putExtra(key, parcelable)`, y para recuperarlo del *intent* haremos `intent.getParcelableExtra(key)`.

La manera más fácil de hacer que nuestra clase implemente la interfaz `Parcelable` es usar el plugin `kotlin-parcelize` de Kotlin.

Para ello, deberemos añadir el plugin al archivo `libs.versions.toml`:

**`libs.versions.toml`**

```toml
[plugins]
# ...
jetbrains-kotlin-parcelize = { id = "org.jetbrains.kotlin.plugin.parcelize", version.ref = "kotlin" }
```

También debemos especificarlo en el archivo `build.gradle` de nuestra aplicación:

**`app/build.gradle.kts`**

```kotlin
plugins {
    // ...
    alias(libs.plugins.jetbrains.kotlin.plugin.parcelize) apply false
}
```

y en el archivo `build.gradle.kts` del módulo deberemos aplicar dicho plugin:

**`app/build.gradle.kts`**

```kotlin
plugins {
    // ...
    alias(libs.plugins.jetbrains.kotlin.plugin.parcelize)
}
```

Bastará entonces con que hagamos que la *data class* implemente la interfaz `Parcelable` y anotarla con la anotación `@Parcelize`:

**Data class usando la anotación `@Parcelize`**

```kotlin
import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Student(val id: Int, val name: String, val age: Int) : Parcelable
```

`@Parcelize` requiere que todas las propiedades a serializar sean declaradas en el constructor primario. Además, todos los parámetros del constructor primario deben ser propiedades.

---

## 8. Ejercicio

> [!question] Ejercicio
> Realiza una aplicación que muestre un `RadioGroup` con 4 `RadioButton`, cada uno de los cuales muestra el nombre de un pokemon, entre los que se encuentra Pikachu, que será el seleccionado por defecto. Además, la aplicación mostrará un `TextView` con el texto grande que visualizará el nombre del pokemon seleccionado. Si se gira el dispositivo, la actividad deberá seguir mostrando como seleccionado aquel que lo estaba antes del giro, y el `TextView` deberá seguir mostrando el nombre de dicho pokemon.

---

## Esquema resumen de conceptos clave

| Concepto | Sintaxis | Idea clave |
| --- | --- | --- |
| Fijar orientación | `android:screenOrientation="portrait\|landscape"` | En la etiqueta `<activity>` del manifiesto. |
| Cambio de configuración | Orientación, idioma, teclado físico… | El sistema **destruye y recrea** la actividad. |
| Recursos por configuración | `res/<tipo>-<calificadores>/` | Se seleccionan según la configuración del dispositivo. |
| Orden de calificadores | idioma/región · orientación · versión API · `sw<N>dp` | Separados por `-`; no se anidan ni se repiten tipos. |
| Estado automático | `android:id` en las vistas | Se guardan texto, selección, *check*, progreso y *scroll*. |
| `onSaveInstanceState(bundle)` | `outState.putInt(CLAVE, valor)` | Guardar el estado propio; llamar a `super`. |
| Restaurar | `onCreate(bundle)` · `onRestoreInstanceState(bundle)` | El `Bundle` es `null` si la actividad es nueva. |
| Tamaño del estado | `TransactionTooLargeException` | Guardar lo mínimo (p. ej., un `id`). |
| `Serializable` | `putSerializable()` · `getSerializable()` | Usa reflexión: lento, no recomendado en Android. |
| `Parcelable` | `putParcelable()` · `getParcelable()` · `getParcelableExtra()` | Sin reflexión; se escribe en un `Parcel`. |
| `@Parcelize` | Plugin `kotlin-parcelize` | La *data class* implementa `Parcelable` sola; todo en el constructor primario. |

## Relaciones

- Tema anterior: [[16 - Resultado de una actividad]]
- [[14 - Actividades y tareas]] — el ciclo de vida, `onSaveInstanceState`/`onRestoreInstanceState` y el escenario 2.
- [[15 - Intents]] — el `Bundle` de los extras y `getParcelableExtra`.
- [[03 - Recursos]] — los recursos alternativos por configuración.
- [[08 - Gestión de la entrada de texto]] — el `EditText` y el estado que se conserva.
- Índice: [[DAM/Programacion_Multimedia_y_Dispositivos_Moviles/Indice|Índice de PMDM]]

## Para repasar

- [ ] Fijar la orientación de una actividad en el manifiesto.
- [ ] Explicar qué ocurre cuando cambia la configuración.
- [ ] Crear recursos específicos por configuración y ordenar los calificadores.
- [ ] Saber qué propiedades de las vistas se guardan solas.
- [ ] Guardar y restaurar el estado con `onSaveInstanceState` y `onCreate`.
- [ ] Explicar por qué usar `Parcelable` en vez de `Serializable` y cómo con `@Parcelize`.
