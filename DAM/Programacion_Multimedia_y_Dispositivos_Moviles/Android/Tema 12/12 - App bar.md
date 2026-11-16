---
asignatura: Optativa
tema: 12
tipo: tema
estado: completo
fecha: 2026-11-04
tags:
  - DAM/tema
  - DAM/optativa/android-appbar
---

# 12 · App bar

> [!info] Asignatura
> **Optativa** · [[DAM/Programacion_Multimedia_y_Dispositivos_Moviles/Indice|temario en Programación Multimedia y Dispositivos Móviles]] · Tema 12 · Android (vistas)
> Tema anterior: [[11 - Cards y FABs]]

> [!info] Material de referencia
> [App bar](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/244507/mod_resource/content/1/a12%20-%20App%20bar/)

## Índice del tema

- [[#1. Intro]]
- [[#2. MaterialToolbar]]

---

## 1. Intro

La **app bar** (barra de aplicación) es una barra de herramientas que aparece normalmente en la parte superior de la actividad, incluyendo una serie de acciones que el usuario puede llevar a cabo en la misma, así como utilidades de navegación.

> [!definition] App bar
> Barra de herramientas situada en la parte superior de la actividad con las acciones y la navegación principales de la pantalla.

> [!note]- 🖼️ Imagen: App bar
> En los apuntes del aula hay aquí una imagen; solo se ve con la sesión iniciada: [abrir imagen](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/244507/mod_resource/content/1/files/appbar.svg)

Entre otros elementos, la *app bar* mostrará lo que se conoce como menú de opciones de la actividad, en forma de ítems de acción o de ítems de un menú de *overflow*. Solo se podrán incluir en la *top app bar* unos pocos ítems de menú como ítems de acción, dependiendo de la orientación y de la resolución del dispositivo. El resto de ítems deberá mostrarse en el menú de *overflow* (que se representa con el icono de los tres puntos verticales).

A continuación se describen los elementos que normalmente se pueden mostrar en la *app bar*, indicados por orden de aparición de izquierda a derecha:

- **Icono de navegación**: es opcional. Se puede utilizar para lo siguiente:
	- Para indicar que se quiere salir de la pantalla navegando hacia atrás. En ese caso deberá mostrar el icono *arrow back* (flecha hacia la izquierda).
	- Para abrir un *navigation drawer* (que estudiaremos más adelante). En ese caso deberá mostrar el icono de *menu* (las tres barritas).
	- Para indicar que se quiere salir de la pantalla cancelando la operación representada por la pantalla. Deberá mostrar el icono *close* (un aspa).
	- Para indicar que se quiere salir de la pantalla confirmando la operación representada por la pantalla. Deberá mostrar el icono *done* (una marca de *check*).
- **Título de la actividad**: sirve para identificar la pantalla dentro de la aplicación. Por defecto corresponde al atributo `android:label` del elemento `<activity>` correspondiente en el manifiesto de la aplicación, y si no está definido, a dicho atributo en la etiqueta `<application>`. También lo podemos especificar desde código a través del método `setTitle(string)`. Puede aparecer centrado o no.
- **Ítems de acción**: muestra una serie de acciones que el usuario puede llevar a cabo simplemente pulsando sobre ellas. Cada acción se muestra como un icono y, opcionalmente, un texto. Corresponden a ítems del menú de opciones de la actividad para los que se ha establecido mediante su atributo `android:showAsAction` que se muestren como acción, como veremos dentro de poco.
- **Menú de *overflow* (desbordamiento)**: muestra un menú desplegable que incluye más acciones que el usuario puede llevar a cabo, pero que no se muestran directamente como ítems de acción por falta de espacio en la barra o por ser menos relevantes. Cada acción se muestra como un texto. Se representa mediante un icono con tres puntos verticales, que al pulsarlo despliega los ítems de menú que contiene. Solo será visible si contiene algún ítem.

---

## 2. MaterialToolbar

La librería *material design* incluye la vista `com.google.android.material.appbar.MaterialToolbar`, que extiende de `ViewGroup`, con la que podremos crear una *top app bar*. Incluiremos esta vista en la parte superior de nuestro *layout*.

Esta vista proporciona toda la funcionalidad necesaria para contener un icono de navegación, un título e ítems de menú en forma de ítems de acción o de menú de *overflow*. Además, dado que `MaterialToolbar` hereda de `ViewGroup`, puede contener en su interior las vistas que se desee, como por ejemplo una lista desplegable o un *searchview* (cuadro de texto de búsqueda), que podremos indicar como elementos hijos de `<com.google.android.material.appbar.MaterialToolbar>` en la especificación XML del *layout*.

Veamos los atributos XML que podemos usar en la especificación de la barra para indicar sus elementos característicos:

- `app:title`: título que se visualizará en la *toolbar*.
- `app:menu`: *menuResId* del menú que debe inflarse automáticamente. Debemos usarlo únicamente cuando el menú de la *toolbar* no vaya a cambiar dinámicamente.
- `app:navigationIcon`: *drawableResId* del icono de navegación.
- `app:titleCentered`: si queremos que el título aparezca centrado horizontalmente en la barra.

Si queremos que la *toolbar* tome la altura estándar de las *app bar* para su atributo `android:height` usaremos el valor `?attr/actionBarSize`. Además, deberemos aplicar a la *toolbar* el estilo `@style/Widget.MaterialComponents.Toolbar.Primary`.

Veamos un ejemplo de *toolbar* dentro de una especificación de *layout*:

**Incluir una toolbar en una especificación de layout**

```xml
<com.google.android.material.appbar.MaterialToolbar
    android:id="@+id/topAppBar"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:minHeight="?attr/actionBarSize"
    android:fitsSystemWindows="true"
    app:title="@string/page_title"
    app:menu="@menu/top_app_bar"
    app:navigationIcon="@drawable/ic_close_24dp" />
```

Usamos el atributo `android:fitsSystemWindows="true"` para que, en las aplicaciones *edge to edge*, la barra respete el espacio necesario para la *status bar*.

La clase `MaterialToolbar` también dispone de los siguientes métodos para establecer los elementos de la *toolbar*:

- `setTitle(title)`: para establecer el título.
- `setNavigationIcon(drawableResId)`: para establecer el icono de navegación que debe mostrarse.
- `setNavigationOnClickListener(onClickListener)`: para indicar el *listener* que será llamado cuando se pulse sobre el icono de navegación de la *toolbar*.
- `setOnMenuItemClickListener(onMenuItemClickListener)`: para indicar el *listener* que será llamado cuando se pulse sobre un elemento del menú que muestra la *toolbar*. Solo se recomienda usar cuando el menú no vaya a cambiar dinámicamente y haya sido establecido mediante el atributo `app:menu`.
- `getMenu()`: retorna el objeto `Menu` que ha sido inflado en la *toolbar*.

Así, para poder responder a la pulsación del icono de navegación o de los ítems del menú haremos desde código:

**Gestión de la pulsación del icono de navegación y de los ítems de menú de la toolbar**

```kotlin
private fun setupToolbar() {
    with(binding.toolbar) {
        setOnMenuItemClickListener { onMenuItemClick(it) }
        setNavigationOnClickListener {
            // ...
        }
    }
}

private fun onMenuItemClick(item: MenuItem): Boolean {
    when (item.itemId) {
        R.id.mnuAdd -> viewModel.add()
        else -> return false
    }
    return true
}
```

---

## Esquema resumen de conceptos clave

| Concepto | Sintaxis | Idea clave |
| --- | --- | --- |
| App bar | Barra superior de la actividad | Contiene navegación y las acciones principales. |
| Elementos | Icono de navegación · título · ítems de acción · menú de *overflow* | De izquierda a derecha; el *overflow* son los tres puntos. |
| `MaterialToolbar` | `com.google.android.material.appbar.MaterialToolbar` | Crea la *top app bar*; extiende de `ViewGroup`. |
| Título | `app:title` · `app:titleCentered` | También con `setTitle(title)`. |
| Menú | `app:menu="@menu/…"` | Solo si el menú no cambia dinámicamente. |
| Icono de navegación | `app:navigationIcon="@drawable/…"` | *Arrow back*, *menu*, *close* o *done*. |
| Altura y estilo | `?attr/actionBarSize` · `@style/Widget.MaterialComponents.Toolbar.Primary` | Altura estándar de *app bar*. |
| *Edge to edge* | `android:fitsSystemWindows="true"` | Respeta el espacio de la *status bar*. |
| *Listeners* | `setNavigationOnClickListener` · `setOnMenuItemClickListener` | Responden a la navegación y a los ítems de menú. |
| Menú inflado | `getMenu()` | Retorna el `Menu` de la *toolbar*. |

## Relaciones

- Tema anterior: [[11 - Cards y FABs]]
- [[10 - ConstraintLayout]] — la *toolbar* se coloca dentro del *layout* de la actividad.
- [[09 - ViewGroups básicos]] — `MaterialToolbar` extiende de `ViewGroup`.
- [[07 - Mensajes emergentes]] — el menú de *overflow* y los `Toast`/`Snackbar` como respuesta a acciones.
- Índice: [[DAM/Programacion_Multimedia_y_Dispositivos_Moviles/Indice|Índice de PMDM]]

## Para repasar

- [ ] Explicar qué es la *app bar* y qué elementos puede mostrar.
- [ ] Añadir una `MaterialToolbar` al *layout* con su altura y estilo.
- [ ] Establecer título, menú e icono de navegación (por XML y por código).
- [ ] Responder a la pulsación del icono de navegación y de los ítems de menú.
- [ ] Explicar para qué sirve `android:fitsSystemWindows` en apps *edge to edge*.
