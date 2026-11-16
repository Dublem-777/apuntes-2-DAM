---
asignatura: Optativa
tema: 13
tipo: tema
estado: completo
fecha: 2026-11-04
tags:
  - DAM/tema
  - DAM/optativa/android-menus
---

# 13 · Menús

> [!info] Asignatura
> **Optativa** · [[DAM/Programacion_Multimedia_y_Dispositivos_Moviles/Indice|temario en Programación Multimedia y Dispositivos Móviles]] · Tema 13 · Android (vistas)
> Tema anterior: [[12 - App bar]]

> [!info] Material de referencia
> [Menús](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/244507/mod_resource/content/1/a13%20-%20Menus/)

## Índice del tema

- [[#1. Recursos de menú]]
- [[#2. Atributos para ítems de menú de una app bar]]
- [[#3. Popup menu]]

---

## 1. Recursos de menú

Un recurso habitual cuando diseñamos una aplicación con distintas opciones es el empleo de menús. Los menús permiten al usuario acceder a diferentes partes u opciones de la aplicación sin ocupar mucho espacio en pantalla, lo que supone una gran ventaja.

Para definir un menú crearemos una especificación XML en el directorio `res/menu`. Podemos usar un asistente pulsando con el botón derecho del ratón sobre la carpeta `res` y eligiendo la opción `New -> Android Resource File`. En el asistente introduciremos un nombre para el menú, por ejemplo `main_activity`, y en el apartado *Resource File* elegiremos el valor `Menu`.

La etiqueta raíz de nuestra especificación será `<menu>`, que corresponde a la clase `Menu`. Podrá contener en su interior las siguientes etiquetas hijas:

- `<item>`: representa un ítem dentro del menú. Puede contener un elemento `menu` anidado, lo que nos permitirá crear submenús. Corresponde a la clase `MenuItem`.
- `<group>`: es un elemento opcional e invisible que nos permite agrupar opciones que compartan propiedades tales como el estado activo/inactivo o la visibilidad, y así poder establecer de una vez el valor de una cierta propiedad en todos los ítems de menú del grupo.

Las propiedades más importantes de los ítems de menú son:

- `android:id`: identificador del ítem de menú.
- `android:icon`: *drawable* que debe usarse como icono del menú. No será visible si el ítem se muestra en el menú de *overflow*. Opcional.
- `app:iconTint`: color con el que tintar el icono del menú. Corresponde a un atributo proporcionado por la librería de soporte, de ahí que use el *namespace* `app:`.
- `android:title`: título (texto) del ítem de menú.
- `android:enabled`: si el ítem está habilitado o no inicialmente.
- `android:checkable`: si debe aparecer un *checkbox* al lado del título del ítem que permita activarlo/desactivarlo.

En el siguiente código se muestra un ejemplo de especificación XML para un menú, contenido, por ejemplo, en el fichero `res/menu/activity_main.xml`:

**`res/menu/activity_main.xml`**

```xml
<menu xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto">

    <item
        android:id="@+id/mnuAdd"
        android:icon="@drawable/ic_add"
        app:iconTint="@color/white"
        android:title="@string/main_mnuAdd" />

    <item
        android:id="@+id/mnuUpdate"
        android:icon="@drawable/ic_update"
        app:iconTint="@color/white"
        android:title="@string/main_mnuUpdate" />

    <item
        android:id="@+id/mnuDelete"
        android:icon="@drawable/ic_delete"
        app:iconTint="@color/white"
        android:title="@string/main_mnuDelete" />

    <item
        android:id="@+id/submenu"
        android:title="@string/activity_main_mnuActions">

        <menu>
            <item
                android:id="@+id/mnuEdit"
                android:title="@string/activity_main_mnuEdit"
                android:icon="@drawable/ic_edit_black_24dp" />

            <item
                android:id="@+id/mnuShare"
                android:title="@string/main_mnuShare"
                android:icon="@drawable/ic_share_black_24dp" />
        </menu>
    </item>
</menu>
```

Para hacer referencia a un recurso de menú desde código XML usaremos `@menu/recurso_menu`.

---

## 2. Atributos para ítems de menú de una app bar

Si la especificación de menú va a ser usada para los ítems de acción de una *app bar*, para indicar cómo debe aparecer un ítem de menú en la *app bar* emplearemos el atributo `app:showAsAction`, que puede tomar uno de los siguientes valores, o varios de ellos separados por el carácter `|`:

- `ifRoom`: el ítem de menú se mostrará como un ítem de acción si hay espacio disponible. Si no lo hay, se incluirá en el menú de *overflow*. El ítem de acción mostrará como mínimo el icono (`android:icon`) del ítem de menú.
- `withText`: se mostrará el título (`android:title`) del ítem de menú junto a su icono, solo en caso de que este se muestre como ítem de acción.
- `never`: el ítem de menú se mostrará dentro del menú de *overflow*.
- `always`: el ítem de menú se mostrará siempre como ítem de acción, incluso aunque no quepa, lo que puede provocar que haya elementos que se solapen. No se recomienda su uso.
- `collapseActionView`: el ítem mostrará un *action view* colapsable. Lo usaremos, por ejemplo, con un ítem de menú que al pulsarlo muestre como *action view* una vista `SearchView`.

Veamos un ejemplo:

**`res/menu/activity_main.xml`**

```xml
<menu xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto">

    <item
        android:id="@+id/mnuAdd"
        app:showAsAction="ifRoom|withText"
        android:icon="@drawable/ic_menu_add"
        app:iconTint="@color/white"
        android:title="@string/main_mnuAdd" />

    <item
        android:id="@+id/mnuSave"
        app:showAsAction="ifRoom"
        android:icon="@drawable/ic_menu_save"
        app:iconTint="@color/white"
        android:title="@string/main_mnuSave" />

    <item
        android:id="@+id/mnuSettings"
        app:showAsAction="never"
        android:title="@string/main_mnuSettings" />
</menu>
```

En la especificación anterior, el ítem de menú con id `mnuSettings`, dado que no es una acción especialmente relevante, lo establecemos para que siempre se muestre en el menú de *overflow*, por lo que no le asignamos icono.

---

## 3. Popup menu

Un menú *popup* (emergente) es un menú modal anclado a una vista, que aparece justo debajo de esta (o encima si no hubiera espacio suficiente), que usaremos para proporcionar un menú de opciones adicionales que aparezca al pulsar un icono (por ejemplo, uno similar al menú de *overflow* de la *app bar*). El menú se oculta automáticamente cuando se selecciona un elemento o se toca fuera del menú.

> [!definition] Popup menu
> Menú modal anclado a una vista que aparece junto a ella y se cierra al seleccionar un elemento o tocar fuera.

> [!note]- 🖼️ Imagen: Popup menu
> En los apuntes del aula hay aquí una imagen; solo se ve con la sesión iniciada: [abrir imagen](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/244507/mod_resource/content/1/files/popupmenu.png)

Para crear un menú *popup* usaremos la clase `PopupMenu`, cuyo constructor recibe el contexto y la vista con la que el menú debe vincularse. Mediante el método `inflate(menuResId)` del objeto `PopupMenu` podremos inflar la especificación XML del menú que queremos que sea mostrado. Para establecer el objeto que actuará como *listener* cuando se pulse uno de los ítems del menú usaremos el método `setOnMenuItemClickListener(onMenuItemClickListener)`. Opcionalmente, podemos establecer un objeto que actúe como *listener* cuando se cierre el menú, para lo que usaremos el método `setOnDismissListener(listener)`. Finalmente, para mostrar el *popup menu* llamaremos a su método `show()`.

**Popup menu**

```kotlin
private fun showPopupMenu(view: View) {
    val popupMenu = PopupMenu(view.context, view).apply {
        inflate(R.menu.fragment_photolist_item)
        setOnMenuItemClickListener { menuItem -> processMenuItemClick(menuItem) }
    }
    popupMenu.show()
}
```

Para saber más sobre los *popup menu* visita la [documentación del componente Menu](https://github.com/material-components/material-components-android/blob/master/docs/components/Menu.md).

---

## Esquema resumen de conceptos clave

| Concepto | Sintaxis | Idea clave |
| --- | --- | --- |
| Recurso de menú | `res/menu/*.xml`, raíz `<menu>` | Corresponde a la clase `Menu`. |
| Ítem | `<item>` | Corresponde a `MenuItem`; puede anidar un `<menu>` (submenú). |
| Grupo | `<group>` | Invisible; agrupa ítems para cambiar propiedades en bloque. |
| Propiedades del ítem | `android:id` · `android:icon` · `app:iconTint` · `android:title` · `android:enabled` · `android:checkable` | El icono no se ve en el *overflow*. |
| Referencia al menú | `@menu/recurso_menu` | Para usarlo desde otro XML. |
| Ítem de acción | `app:showAsAction` | `ifRoom` · `withText` · `never` · `always` · `collapseActionView`; varios con `\|`. |
| Popup menu | `PopupMenu(context, view)` | Menú modal anclado a una vista. |
| Inflar el popup | `inflate(menuResId)` | Carga la especificación XML del menú. |
| *Listeners* del popup | `setOnMenuItemClickListener` · `setOnDismissListener` | Pulsación de ítem y cierre del menú. |
| Mostrar el popup | `show()` | Lo hace visible junto a la vista. |

## Relaciones

- Tema anterior: [[12 - App bar]] — los ítems de acción y el menú de *overflow* de la *app bar*.
- [[10 - ConstraintLayout]] — la vista a la que se ancla un *popup menu*.
- [[07 - Mensajes emergentes]] — otras respuestas a la interacción del usuario.
- [[11 - Cards y FABs]] — el FAB y los menús de acciones.
- Índice: [[DAM/Programacion_Multimedia_y_Dispositivos_Moviles/Indice|Índice de PMDM]]

## Para repasar

- [ ] Crear un recurso de menú en `res/menu` con `<item>` y un submenú.
- [ ] Explicar para qué sirve `<group>`.
- [ ] Distinguir `ifRoom`, `withText`, `never`, `always` y `collapseActionView`.
- [ ] Enlazar un menú a la *app bar* y responder a la pulsación de sus ítems.
- [ ] Mostrar un *popup menu* anclado a una vista.
