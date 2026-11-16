---
asignatura: Optativa
tema: 14
tipo: tema
estado: completo
fecha: 2026-11-04
tags:
  - DAM/tema
  - DAM/optativa/android-actividades
---

# 14 · Actividades y tareas

> [!info] Asignatura
> **Optativa** · [[DAM/Programacion_Multimedia_y_Dispositivos_Moviles/Indice|temario en Programación Multimedia y Dispositivos Móviles]] · Tema 14 · Android (vistas)
> Tema anterior: [[13 - Menús]]

> [!info] Material de referencia
> [Actividades y tareas](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/244507/mod_resource/content/1/a14%20-%20Actividades%20y%20tareas/)

## Índice del tema

- [[#1. Ciclo de vida de una actividad]]
- [[#2. Finalización de una actividad]]
- [[#3. Escenario 1: Se finaliza la actividad y se reinicia]]
- [[#4. Escenario 2: El usuario navega fuera de la aplicación]]
- [[#5. Tarea y back stack]]
- [[#6. Multitarea]]
- [[#7. Personalización de la navegación con la tecla Atrás]]

---

## 1. Ciclo de vida de una actividad

El objeto correspondiente a la actividad principal de nuestra aplicación es creado automáticamente por el sistema cuando el usuario lanza la aplicación desde el *launcher*. Sin embargo, la creación es solo uno de los estados en los que se puede encontrar una actividad a lo largo de su vida. Al conjunto de estos estados se le conoce como el **ciclo de vida** de una actividad.

Con objeto de que podamos personalizar la respuesta a los cambios de estado en la actividad, la clase `Activity` posee una serie de **métodos de enganche** (*hook methods*) que son ejecutados automáticamente cuando la actividad cambia de estado.

Aunque la clase `Activity` proporciona **implementaciones predeterminadas** para todos ellos, podemos sobrescribir dichos métodos en nuestra clase actividad que extienda de `Activity` para personalizar su comportamiento. No obstante, si lo hacemos, debemos incluir una llamada al método original de la clase padre para que se siga realizando la funcionalidad predeterminada.

Cada uno de estos métodos se ejecuta en un momento concreto del ciclo de vida de la actividad. Es necesario que conozcamos qué condiciones provocan cada cambio de estado y qué método será ejecutado como consecuencia de ello, para determinar qué métodos debemos sobrescribir y con qué propósito.

Veamos un diagrama donde se muestran los *hook methods* del ciclo de vida de la actividad y las transiciones entre ellos.

> [!note]- 🖼️ Imagen: Ciclo de vida de una actividad
> En los apuntes del aula hay aquí una imagen; solo se ve con la sesión iniciada: [abrir imagen](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/244507/mod_resource/content/1/files/ciclodevida.png)

Estudiemos en detalle cada uno de ellos.

- **Constructor**: el constructor de nuestra clase actividad se ejecuta cuando el sistema crea el nuevo objeto que representa la actividad. Hasta que no finaliza la ejecución de este método, la actividad no está realmente creada. Por este motivo no es habitual implementar el constructor, relegando las tareas de inicialización al método `onCreate(bundle)`. Sí que se podría utilizar, por ejemplo, para construir e inicializar estructuras de datos propias, reservar memoria o cosas similares que no dependieran de objetos de la API de Android.
- `onCreate(bundle)`: se ejecuta en cuanto se crea la actividad, después del constructor. Es el lugar idóneo para **inicializar la actividad**, como **crear las vistas** que contendrá, cargar los datos que se vayan a visualizar, etc. Este método recibe un objeto de tipo `Bundle`, que es una especie de estructura de datos mapa. Si es la primera vez que se crea la actividad en la ejecución actual de la aplicación, el valor de este parámetro será `null`. Sin embargo, si la actividad ha sido recreada, por ejemplo como consecuencia de un cambio de configuración, el objeto `Bundle` contendrá el estado en el que se encontraba la interfaz de usuario de la actividad antes de ser destruida, lo que podremos usar para restaurar dicho estado en la nueva instancia de la actividad.
- `onStart()`: se ejecuta cuando el sistema tiene intención de hacer visible la actividad, incluso aunque luego no llegue a ocurrir realmente. Se suele utilizar para crear aquellos procesos cuyo objetivo es actualizar la interfaz de usuario: animaciones, temporizadores, localización GPS, etc.
- `onResume()`: se ejecuta justo antes de que la actividad sea completamente visible y el usuario pueda empezar a interactuar con ella. Es el sitio ideal para iniciar animaciones, acceder a recursos que se tienen que utilizar de forma exclusiva (como la cámara), etc.
- `onPause()`: se ejecuta cuando el usuario deja de poder interactuar con la actividad actual, porque va a ser reemplazada por otra. Es, por lo tanto, el sitio ideal para detener todo lo que se ha activado en `onResume()` y liberar los recursos de uso exclusivo.
- `onStop()`: se llama a este método cuando la actividad ha sido ocultada totalmente por otra que ya está interactuando con el usuario. Aquí se suelen destruir los procesos creados en el método `onStart()`, para liberar recursos. También se suele aprovechar este método para guardar en ficheros o en una base de datos los cambios que no queremos que se pierdan entre ejecuciones de la aplicación, dado que desde este estado del ciclo de vida la actividad puede ser destruida o su proceso eliminado de memoria en cualquier momento (como veremos más adelante).
- `onRestart()`: se ejecuta cuando una actividad había dejado de ser completamente visible pero tiene que mostrarse de nuevo, sin que haya sido destruida entre tanto. Su uso no es tan habitual como el del resto de métodos, pero puede ser útil en algunos casos donde no compensa destruir ciertos elementos en `onStop()` para luego tener que crearlos de nuevo en `onStart()`, por cuestiones de eficiencia o porque eso provocaría el reinicio no deseado de alguna operación. En esos casos, lo que se hace es crear los procesos en `onStart()` solo la primera vez, detenerlos sin destruirlos en `onStop()` y reanudarlos de nuevo en `onRestart()`.
- `onDestroy()`: el sistema ejecuta este método cuando ya no tiene intención de reutilizar más el objeto que contiene la actividad, ya sea porque se ha eliminado la actividad desde el propio código o porque el sistema está tratando de liberar memoria. Aquí ya no se puede hacer otra cosa que destruir los objetos que hayamos creado en `onCreate()`, liberando su memoria, para no dejar basura atrás.
- **`finalize`**: este método es el destructor de la clase, que se ejecuta cuando el recolector de basura va a eliminar el objeto. Por paralelismo, aquí habría que destruir lo que hayamos creado en el constructor, pero lo habitual es no usar ninguno de los dos.
- `onSaveInstanceState(bundle)`: permite guardar en el *bundle* recibido el estado de la actividad que queramos preservar. El sistema solo ejecutará este método si hay posibilidades de que la actividad vaya a reutilizarse.
- `onRestoreInstanceState(bundle)`: permite restaurar un estado de la actividad que hubiera sido preservado mediante el método `onSaveInstanceState(bundle)`. El sistema solo lo ejecutará si `onSaveInstanceState(bundle)` fue ejecutado y si la actividad se está reconstruyendo (ha pasado por `onCreate(bundle)`). Recibe el *bundle* que fue preservado. El motivo por el que `onRestoreInstanceState(bundle)` no se suele implementar es que siempre que se ejecuta también lo hace el método `onCreate(bundle)`, y ambos reciben el mismo objeto `Bundle` con el estado a restaurar, por lo que suele usarse directamente este último.

> [!definition] Bundle
> Un `Bundle` (que se traduce como fardo o atillo) no es más que una especie de estructura de datos mapa, que almacenará pares clave-valor. La clase nos proporciona una serie de métodos para guardar datos en él dependiendo del tipo del valor que queremos guardar: `putInt(key, int)`, `putString(key, string)`, etc., junto con una serie de métodos para recuperar un valor a partir de su clave: `getInt(key)`, `getString(key)`, etc.

Así, una actividad se puede encontrar en los siguientes estados:

- **Viva**: una actividad está viva desde el inicio de la ejecución de su constructor hasta que se llama al destructor o el proceso que la alberga es eliminado de memoria. Sin embargo, se señala que la vida activa comienza en el método `onCreate()`, porque es ahí donde se construye la estructura de vistas que mostrará la actividad como interfaz de usuario. De forma análoga, se considera que finaliza con el método `onDestroy()`, porque una vez que se llama a ese evento ya no hay vuelta atrás, la actividad va a ser destruida y tendrá que crearse un nuevo objeto si se quiere volver a utilizar.
- **Visible**: una actividad no es completamente visible hasta que finaliza la ejecución de `onResume()`. En cuanto la actividad va a dejar de ser visible completamente se ejecuta `onPause()`. Si la nueva actividad que se va a mostrar no ocupa toda la pantalla, la actividad anterior seguirá siendo parcialmente visible hasta que finalice el método `onResume()` de la nueva, con el objetivo de que tenga menos probabilidades de que el sistema la mate si se encuentra con falta de recursos. Se llama a `onStop()` cuando la actividad deja de ser visible completamente.
- **Activa**: una actividad solo está realmente activa, esto es, atendiendo a interacciones del usuario, desde que finaliza `onResume()` hasta que comienza `onPause()`, justo el mismo tiempo que la actividad es visible completamente.

---

## 2. Finalización de una actividad

Una actividad es finalizada cuando ocurre alguna de las siguientes cosas:

- Se llama a su método `finish()`.
- El usuario pulsa la tecla Back del dispositivo.
- El usuario elimina la aplicación de la vista de Aplicaciones recientes.
- Cuando se produce un cambio de configuración.
- El sistema finaliza la actividad por falta de recursos, lo que es bastante más probable si la aplicación está en segundo plano que si está en primer plano.

> [!warning] Aviso
> En los dos últimos casos anteriores el usuario esperará que, cuando la actividad vuelva a estar disponible, siga manteniendo los mismos datos que tenía antes de la destrucción o el cambio de configuración, por lo que será misión nuestra como desarrolladores mantener dichos datos, como veremos cuando hablemos de los cambios de configuración.

En todos los casos anteriores, el sistema Android nos asegura que el método `onStop()` será llamado, mientras que es posible que el método `onDestroy()` no llegue a ser llamado si el sistema finaliza la actividad por falta de recursos. Podemos saber si `onDestroy()` será llamado usando el método `isFinishing()` de la actividad.

Por este motivo, se dice que el método `onStop()` es el **último método seguro** del ciclo de vida de la actividad, por lo que lo podemos emplear para guardar en almacenamiento permanente los datos que no queremos que se pierdan.

> [!question] Ejercicio
> Realiza una aplicación cuya actividad sobrescriba todos los métodos anteriores de manera que muestren en el *LogCat* un mensaje indicativo del método que se ha ejecutado.
>
> Después ejecuta la aplicación y realiza varias acciones, como girar la pantalla, pulsar la tecla Home, seleccionar la aplicación en «Aplicaciones recientes», etc. Fíjate bien en los mensajes que aparecen en la ventana *LogCat* de Android Studio. El objetivo es que te familiarices con los métodos que son ejecutados, el orden en el que se ejecutan y el hecho de que no en todos los casos se ejecutan los mismos métodos del ciclo de vida de la actividad.
>
> Para escribir en el *LogCat* puedes usar el método estático `Log.d(tag, mensaje)`, donde `tag` es una etiqueta (cadena) para poder filtrar en el *LogCat* y así solo ver tus propios mensajes. El método se llama `Log.d` porque sirve para mostrar un mensaje de depuración (*debug*). Si fuera un mensaje de error debería usarse `Log.e(tag, mensaje)`.

---

## 3. Escenario 1: Se finaliza la actividad y se reinicia

Este escenario puede ocurrir cuando el usuario pulsa el botón Back o desde la actividad se llama a su método `finish()`.

> [!note]- 🖼️ Imagen: Escenario 1
> En los apuntes del aula hay aquí una imagen; solo se ve con la sesión iniciada: [abrir imagen](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/244507/mod_resource/content/1/files/lifecycle-scene1.png)

`onCreate(bundle)` recibe `null` como *Bundle* cuando se reinicia la actividad, ya que, como la actividad fue finalizada, no hay un estado que restaurar.

---

## 4. Escenario 2: El usuario navega fuera de la aplicación

Este escenario puede ocurrir cuando el usuario pulsa la tecla Home, o cuando el usuario cambia de aplicación, por ejemplo a través de la pantalla de aplicaciones recientes, al pulsar una notificación o recibir una llamada, etc., y luego vuelve a la aplicación en la que estaba anteriormente.

> [!note]- 🖼️ Imagen: Escenario 2
> En los apuntes del aula hay aquí una imagen; solo se ve con la sesión iniciada: [abrir imagen](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/244507/mod_resource/content/1/files/lifecycle-scene2.png)

Como vemos, en este caso la actividad es parada por el sistema, pero este no la finaliza inmediatamente, en previsión de que el usuario vuelva a acceder a ella dentro de poco.

Al parar la actividad, el sistema usa internamente el método `onSaveInstanceState(bundle)` para guardar el estado de su interfaz de usuario, por si el sistema destruye el proceso de la aplicación más adelante por falta de recursos, permitiendo restaurar su estado cuando sea iniciada de nuevo en un futuro.

Mientras no sea destruido el proceso, la instancia de la actividad es mantenida en memoria, con todo su estado intacto. Si el usuario vuelve a la actividad, esta se mostrará tal y como estaba antes de navegar fuera de ella, al no haber sido destruida.

---

## 5. Tarea y back stack

Una aplicación puede contener varias actividades. Cada actividad debe ser diseñada para un tipo específico de funcionalidad que la aplicación le proporciona al usuario.

Desde una actividad podemos iniciar otras actividades, tanto de nuestra aplicación como de otras aplicaciones. Incluso aunque las dos actividades pertenezcan a diferentes aplicaciones, Android dispone de un mecanismo que permite crear en el usuario la ilusión de que pertenecen a la misma aplicación, mejorando significativamente la experiencia de usuario. La base de este mecanismo son las tareas.

> [!definition] Tarea y back stack
> Una **tarea** es una colección de actividades con las que interactúa el usuario cuando lleva a cabo un determinado trabajo. Las actividades de una tarea se organizan en una pila, denominada la **back stack** de la tarea (pila de la tecla Back), de manera que se sitúan una sobre la otra, en el orden en que se inician. La *back stack* debe tener al menos una actividad.

El punto de inicio de la mayoría de las tareas es la pantalla Home del dispositivo. Cuando el usuario pulsa un enlace directo de esta pantalla o un icono en la pantalla de Aplicaciones (*launcher*), la tarea correspondiente a dicha aplicación pasa a primer plano (*foreground*). Si no existe una tarea para la aplicación porque no haya sido usada recientemente, se crea una tarea nueva y una *back stack* para ella, en cuya cima se inserta la actividad principal de la aplicación. De hecho, hasta que explícitamente no se cree una nueva tarea, se considerará que todas las actividades que inicie el usuario pertenecen a la tarea actual.

Cuando la actividad actual de la tarea que está en primer plano inicia otra actividad, la nueva actividad se inserta en la cima de la pila de actividades de dicha tarea y toma el foco. La actividad anterior permanece en la pila de actividades de la tarea, pero está **parada**. Cuando se para una actividad, el sistema mantiene el estado actual de su interfaz de usuario, es decir, todos sus datos.

Cuando el usuario pulsa la tecla Back, la actividad actual se saca de la cima de la pila de actividades de la tarea que está en primer plano, se destruye, y la actividad situada justo debajo de ella pasa a la cima de la *back stack* de la tarea y, por tanto, al primer plano, restaurándose el estado previo de su interfaz de usuario y sus datos.

La siguiente imagen muestra este comportamiento en una línea temporal con la secuencia de actividades en primer plano y el estado de la pila de actividades de una tarea en cada momento.

> [!note]- 🖼️ Imagen: Estado de la pila
> En los apuntes del aula hay aquí una imagen; solo se ve con la sesión iniciada: [abrir imagen](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/244507/mod_resource/content/1/files/diagrambackstack.png)

Si el usuario sigue pulsando la tecla Back, las actividades de la pila de actividades son extraídas en orden desde la cima, de manera que la actividad que se coloca en cada momento en la cima pasa a primer plano. Este proceso concluye cuando el usuario retorna a la pantalla Home, o a aquella actividad que estaba ejecutándose cuando se creó la tarea.

Cuando todas las actividades son extraídas de la pila de actividades, la tarea dejará de existir, de manera que si otra tarea está esperando en segundo plano, pasará a primer plano con su propia pila de actividades.

No debemos olvidar que existe otro caso en el que Android también creará una nueva tarea, correspondiente a cuando el usuario pulsa alguna opción de la barra de notificaciones como respuesta a la aparición de alguna notificación.

---

## 6. Multitarea

Una tarea es una unidad integral que puede ser movida a segundo plano (*background*) cuando el usuario comienza una nueva tarea o visita la pantalla Home.

Mientras se encuentra en segundo plano, todas las actividades pertenecientes a esa tarea están paradas, pero la *back stack* de la tarea permanece intacta, ya que simplemente otra tarea toma su lugar en el primer plano (*foreground*), aunque más adelante nuestra tarea original podrá volver al primer plano en el estado exacto en el que lo abandonó.

> [!note]- 🖼️ Imagen: Multitarea
> En los apuntes del aula hay aquí una imagen; solo se ve con la sesión iniciada: [abrir imagen](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/244507/mod_resource/content/1/files/multitarea.png)

El usuario puede volver a activar una tarea que se encuentre en *background*. Por ejemplo, pulsando la tecla Home y luego el icono de la aplicación que inició dicha tarea, o pulsando la tecla para visitar la pantalla de tareas recientes y seleccionando la tarea correspondiente.

Hay que tener en cuenta que puede que el sistema deba destruir una tarea en segundo plano por necesidades imperiosas de memoria.

---

## 7. Personalización de la navegación con la tecla Atrás

La clase `ComponentActivity`, clase base de `AppCompatActivity`, posee el método `getOnBackPressedDispatcher()`, que nos retorna un objeto `OnBackPressedDispatcher`, que gestiona lo que sucede cuando se pulsa la tecla Back estando en nuestra actividad.

Si desde código queremos simular la pulsación de la tecla Back, deberemos llamar al método `onBackPressed()` del objeto `OnBackPressedDispatcher` de la actividad.

Por otra parte, si queremos que se ejecute un determinado código cuando se pulse la tecla Back o se ejecute el método `onBackPressed()` del `OnBackPressedDispatcher`, debemos agregar al `OnBackPressedDispatcher` un objeto de una clase que extienda de la clase abstracta `OnBackPressedCallback`, para lo que usaremos el método `addCallback(lifecycleOwner, onBackPressedCallback)` del *dispatcher*.

El argumento pasado al parámetro `lifecycleOwner` corresponde a un propietario de ciclo de vida, por ejemplo una actividad (o un fragmento), lo que permite asegurar que el objeto `OnBackPressedCallback` es agregado cuando dicho propietario está en el estado `Lifecycle.State.STARTED`, y que el *callback* es quitado cuando el propietario es destruido.

Para construir el objeto `OnBackPressedCallback` deberemos suministrar al constructor un valor booleano para la propiedad `enabled`, indicativo de si ese *callback* está habilitado o no. Para indicar el código que se debe ejecutar cuando se detecte que se ha pulsado la tecla Back deberemos implementar el método abstracto `handleOnBackPressed()`, que solo será llamado si la propiedad `enabled` vale `true`.

Será muy habitual crear el objeto `OnBackPressedCallback` mediante una sintaxis de clase anónima *inline*. Por ejemplo:

**Agregar un OnBackPressedCallback al OnBackPressedDispatcher de la actividad**

```kotlin
class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // ...

        val callback = object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                // Código de respuesta a la pulsación de la tecla Back
                // ...

                // Si finalmente decidimos "hacer atrás", debemos deshabilitar
                // el callback para que no se llame recursivamente
                callback.isEnabled = false
                onBackPressedDispatcher.onBackPressed()
            }
        }
        onBackPressedDispatcher.addCallback(this, callback)
    }

    // ...
}
```

Si, finalmente, en la lambda de respuesta a la pulsación de la tecla Back queremos que se realice la navegación hacia atrás, podemos usar el método `onBackPressed()` del objeto `OnBackPressedDispatcher` de la actividad. Pero antes tendremos que deshabilitar el *callback*, para que no se vuelva a disparar.

Si en el archivo `build.gradle.kts` de nuestro módulo hemos agregado la siguiente dependencia (versión ktx):

**`build.gradle.kts`**

```kotlin
dependencies {
    // ...
    implementation("androidx.activity:activity-ktx:X.X.X")
}
```

entonces tendremos disponible una *extension function* que nos facilita bastante el trabajo, ya que recibe el `LifecycleOwner`, el valor booleano para la propiedad `enabled` (con el valor por defecto `true`) y la lambda que debe ser ejecutada cuando se detecte la pulsación de la tecla Back.

Internamente, la *extension function* crea el objeto `OnBackPressedCallback`, para que internamente llame a la *lambda with receiver* indicada, que recibirá como receptor el propio objeto `OnBackPressedCallback` creado. Además, la *extension function* agrega al objeto `OnBackPressedDispatcher` el objeto `OnBackPressedCallback` creado, y lo retorna, para que podamos almacenarlo.

Así, el ejemplo anterior podríamos escribirlo de una manera mucho más sencilla:

**Agregar un OnBackPressedCallback mediante la extension function**

```kotlin
class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // ...

        val callback = onBackPressedDispatcher.addCallback(this, true) {
            // Código de respuesta a la pulsación de la tecla Back
            // ...

            // Si finalmente decidimos "hacer atrás", debemos deshabilitar
            // el callback para que no se llame recursivamente
            isEnabled = false
            onBackPressedDispatcher.onBackPressed()
        }
    }

    // ...
}
```

Debemos ser conscientes de que podemos agregar varios `OnBackPressedCallback` al `OnBackPressedDispatcher` de la actividad, de ahí que el método se llame `addCallback()` y no `setCallback()`. Si agregamos varios `OnBackPressedCallback`, solo se llamará al método `handleOnBackPressed` del *callback* más reciente que esté habilitado (con `enabled` a `true`).

---

## Esquema resumen de conceptos clave

| Concepto | Sintaxis | Idea clave |
| --- | --- | --- |
| Ciclo de vida | `onCreate` → `onStart` → `onResume` → `onPause` → `onStop` → `onRestart`/`onDestroy` | Cada cambio de estado ejecuta su *hook method*. |
| `onCreate(bundle)` | `onCreate(savedInstanceState)` | Inicializa la actividad y crea las vistas; el `Bundle` es `null` si es nueva. |
| `onStart` / `onStop` | — | La actividad se hace/deja de ser visible; crear/destruir procesos de UI. |
| `onResume` / `onPause` | — | La actividad es interactiva; coger/liberar recursos exclusivos. |
| `onRestart` | — | Vuelve a mostrarse sin haber sido destruida. |
| `onDestroy` | — | La actividad se destruye; liberar memoria. |
| Estado guardado | `onSaveInstanceState(bundle)` · `onRestoreInstanceState(bundle)` | El sistema los llama si la actividad puede reutilizarse; suelen resolverse en `onCreate`. |
| `Bundle` | `putInt(key, v)` · `getInt(key)`… | Mapa clave-valor para el estado. |
| Último método seguro | `onStop()` · `isFinishing()` | Guardar los datos permanentes aquí. |
| Finalizar | `finish()` · tecla Back | Cierra la actividad. |
| Tarea y *back stack* | Pila de actividades | Al pulsar Back se extrae la de la cima y se destruye. |
| Multitarea | *Foreground* / *background* | La *back stack* se mantiene al pasar a segundo plano. |
| Tecla Atrás | `OnBackPressedDispatcher` · `addCallback(lifecycleOwner, callback)` | Personaliza la pulsación de Back. |
| *Callback* | `OnBackPressedCallback(enabled)` · `handleOnBackPressed()` | Solo se llama si `enabled` es `true`. |
| Atajo ktx | `onBackPressedDispatcher.addCallback(this, true) { … }` | *Extension function* de `activity-ktx`. |

## Relaciones

- Tema anterior: [[13 - Menús]]
- [[02 - Creación de un proyecto]] — la `MainActivity` y su `onCreate()`.
- [[04 - Vistas básicas I]] — las vistas que se crean en `onCreate()` y se restauran con el estado guardado.
- [[12 - App bar]] — el icono de navegación *arrow back*, equivalente a la tecla Back.
- [[15 - Intents]] — cómo se inician otras actividades dentro de una tarea.
- Índice: [[DAM/Programacion_Multimedia_y_Dispositivos_Moviles/Indice|Índice de PMDM]]

## Para repasar

- [ ] Explicar el ciclo de vida y el orden de sus métodos.
- [ ] Saber qué hacer en `onCreate`, `onStart`, `onResume`, `onPause`, `onStop` y `onDestroy`.
- [ ] Explicar cuándo se llama a `onSaveInstanceState`/`onRestoreInstanceState`.
- [ ] Justificar por qué `onStop()` es el último método seguro.
- [ ] Describir tarea, *back stack* y multitarea.
- [ ] Personalizar la tecla Atrás con `OnBackPressedCallback` (y con el atajo de `activity-ktx`).
