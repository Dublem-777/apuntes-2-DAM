---
asignatura: Optativa
tema: 11
tipo: tema
estado: completo
fecha: 2026-11-04
tags:
  - DAM/tema
  - DAM/optativa/android-cards-fabs
---

# 11 · Cards y FABs

> [!info] Asignatura
> **Optativa** · [[DAM/Programacion_Multimedia_y_Dispositivos_Moviles/Indice|temario en Programación Multimedia y Dispositivos Móviles]] · Tema 11 · Android (vistas)
> Tema anterior: [[10 - ConstraintLayout]]

> [!info] Material de referencia
> [Cards y FABs](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/244507/mod_resource/content/1/a11%20-%20Cards%20y%20FABs/)

## Índice del tema

- [[#1. MaterialCardView]]
- [[#2. FloatingActionButton]]

---

## 1. MaterialCardView

En algunas ocasiones es conveniente la implementación visual de una tarjeta de información, que contiene varios elementos en su interior. La librería de *material design* define la vista `MaterialCardView`, que permite crear tarjetas y que estas sean seleccionables.

> [!definition] MaterialCardView
> Vista de *material design* que dibuja una tarjeta con contenido y que puede ser seleccionable.

> [!note]- 🖼️ Imagen: MaterialCardView seleccionada
> En los apuntes del aula hay aquí una imagen; solo se ve con la sesión iniciada: [abrir imagen](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/244507/mod_resource/content/1/files/materialcardview.png)

Google, en su guía de *material design*, recomienda el uso de estas tarjetas para representar un elemento en las siguientes circunstancias:

- El elemento pertenece a una colección que contiene varios tipos de elementos. Por ejemplo, en una colección de imágenes, películas, libros, etc.
- Cuando el contenido del elemento sea de gran longitud, por ejemplo en los comentarios.
- Cuando el elemento contenga elementos de interacción, como botones +1 y comentarios.
- Cuando deba mostrar más de 3 líneas de texto.
- Cuando en una rejilla de imágenes se deba mostrar texto adicional.

Debemos tener en cuenta que la clase `MaterialCardView` hereda de `FrameLayout`, por lo que la organización de sus etiquetas hijas es la misma que en dicho tipo de `ViewGroup`. De hecho, si la organización interna de la tarjeta es compleja, lo normal es incorporar como único hijo del `MaterialCardView` un `ConstraintLayout` que incluya como hijas las diferentes vistas de la tarjeta, de manera que podamos organizarlas perfectamente dentro del `ConstraintLayout`. Veamos un ejemplo:

**Especificación de CardView en layout**

```xml
<com.google.android.material.card.MaterialCardView
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    xmlns:tools="http://schemas.android.com/tools"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:layout_margin="@dimen/margin"
    android:clickable="true"
    android:focusable="true"
    android:checkable="true">

    <androidx.constraintlayout.widget.ConstraintLayout
        android:layout_width="match_parent"
        android:layout_height="wrap_content">

        <!-- Contenido de la tarjeta ... -->
    </androidx.constraintlayout.widget.ConstraintLayout>
</com.google.android.material.card.MaterialCardView>
```

**Para saber más:**

- [Using of ConstraintLayout to build out CardView with Material Design](https://medium.com/@eugenebrusov/using-of-constraintlayout-to-build-out-cardview-with-material-design-e111e64575c2) — *layouts* habituales para las tarjetas.
- [Documentación oficial del componente Card](https://github.com/material-components/material-components-android/blob/master/docs/components/Card.md).

> [!warning] Aviso
> Existe otra vista, denominada `CardView`, que **no** implementa todas las funcionalidades asociadas a las tarjetas por *material design* (por ejemplo, el hecho de ser seleccionables), por lo que **no se recomienda su uso**.

---

## 2. FloatingActionButton

El *Floating Action Button* (botón de acción flotante o FAB) es un tipo de botón, incluido en la guía de diseño *material design*, que debe usarse para albergar la acción más importante que un usuario pueda llevar a cabo en la pantalla en la que se encuentre.

> [!definition] FloatingActionButton
> Botón flotante de *material design* que representa la acción principal de una pantalla.

La librería de *material design* para Android incluye la vista `FloatingActionButton`, que hereda de `ImageView`.

En el siguiente ejemplo definimos un FAB (suponiendo que está dentro de un `FrameLayout`):

**Especificación de FAB en layout**

```xml
<com.google.android.material.floatingactionbutton.FloatingActionButton
    android:id="@+id/fab"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    app:srcCompat="@drawable/ic_add"
    android:layout_gravity="bottom|end"
    android:layout_marginEnd="@dimen/activity_main_fab_margin"
    android:layout_marginBottom="@dimen/activity_main_fab_margin"
    android:contentDescription="@string/fab_content_desc" />
```

Sus principales atributos son:

- `app:srcCompat`: *drawable* correspondiente al icono que mostrará el botón.
- `app:fabSize`: tamaño del botón (valores `normal` o `mini`). Por defecto el botón tendrá el tamaño `normal`.

La gestión de la pulsación sobre el botón se realiza de igual forma que para el resto de vistas, esto es, usando el método `setOnClickListener(listener)`, al que le pasaremos como argumento el objeto que actuará como *listener* cuando se pulse el botón.

Si necesitamos ocultar el FAB, podemos usar su método `hide()`. Para volver a mostrarlo usaremos el método `show()`. Ambos métodos llevan a cabo una animación al realizar su tarea.

---

## Esquema resumen de conceptos clave

| Concepto | Sintaxis | Idea clave |
| --- | --- | --- |
| `MaterialCardView` | `com.google.android.material.card.MaterialCardView` | Tarjeta de *material design* que puede ser seleccionable; hereda de `FrameLayout`. |
| Tarjeta seleccionable | `android:clickable` · `android:focusable` · `android:checkable` | Hay que activarlos para poder seleccionarla. |
| Contenido de la tarjeta | `ConstraintLayout` como único hijo | Si el interior es complejo, se organiza con un `ConstraintLayout`. |
| `CardView` (antigua) | `androidx.cardview.widget.CardView` | No implementa todo *material design*: no se recomienda. |
| `FloatingActionButton` | `com.google.android.material.floatingactionbutton.FloatingActionButton` | Acción principal de la pantalla; hereda de `ImageView`. |
| Icono del FAB | `app:srcCompat="@drawable/ic_add"` | *Drawable* del icono. |
| Tamaño del FAB | `app:fabSize="normal\|mini"` | `normal` por defecto. |
| Pulsación | `setOnClickListener(listener)` | Igual que en el resto de vistas. |
| Mostrar / ocultar | `show()` · `hide()` | Ambos con animación. |

## Relaciones

- Tema anterior: [[10 - ConstraintLayout]]
- [[09 - ViewGroups básicos]] — `FrameLayout`, del que hereda `MaterialCardView`.
- [[10 - ConstraintLayout]] — el *layout* que se anida dentro de la tarjeta.
- [[05 - Vistas básicas II]] — `ImageView`, de la que hereda el FAB.
- Índice: [[DAM/Programacion_Multimedia_y_Dispositivos_Moviles/Indice|Índice de PMDM]]

## Para repasar

- [ ] Explicar cuándo conviene usar una `MaterialCardView`.
- [ ] Crear una tarjeta seleccionable con un `ConstraintLayout` dentro.
- [ ] Explicar por qué no se debe usar `CardView`.
- [ ] Añadir un FAB con su icono y su tamaño.
- [ ] Gestionar la pulsación del FAB y mostrarlo u ocultarlo con `show()` y `hide()`.
