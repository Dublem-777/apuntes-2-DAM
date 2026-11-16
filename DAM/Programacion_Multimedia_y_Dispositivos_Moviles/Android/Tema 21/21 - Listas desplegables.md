---
asignatura: Optativa
tema: 21
tipo: tema
estado: completo
fecha: 2026-11-04
tags:
  - DAM/tema
  - DAM/optativa/android-listas-desplegables
---

# 21 · Listas desplegables

> [!info] Asignatura
> **Optativa** · [[DAM/Programacion_Multimedia_y_Dispositivos_Moviles/Indice|temario en Programación Multimedia y Dispositivos Móviles]] · Tema 21 · Android (vistas)
> Tema anterior: [[20 - Listas]]

> [!info] Material de referencia
> [Listas desplegables](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/244507/mod_resource/content/1/a21%20-%20Listas%20desplegables/)

## Índice del tema

- [[#1. ExposedDropdownMenu]]
- [[#2. Ejercicio]]

---

## 1. ExposedDropdownMenu

Una lista desplegable, *combo box*, o *exposed dropdown menu*, se caracteriza porque presenta al usuario una lista desplegable para que elija uno de sus elementos. Una vez seleccionado, el valor del elemento se muestra en la caja de texto que aparece junto al botón de despliegue de la lista.

> [!note]- 🖼️ Imagen: Exposed dropdown menu
> En los apuntes del aula hay aquí una imagen; solo se ve con la sesión iniciada: [abrir imagen](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/244507/mod_resource/content/1/files/exposeddropdownmenu.png)

**Especificación en el layout**

La guía de diseño *material design* recomienda usar una vista `AutoCompleteTextView` dentro de un `TextInputLayout` para implementar su funcionalidad:

**Especificación de lista desplegable material design en layout**

```xml
<com.google.android.material.textfield.TextInputLayout
    android:id="@+id/tilSystem"
    style="@style/Widget.MaterialComponents.TextInputLayout.FilledBox.ExposedDropdownMenu"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:hint="@string/system">

    <AutoCompleteTextView
        android:id="@+id/actSystem"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:inputType="none" />
</com.google.android.material.textfield.TextInputLayout>
```

La vista `AutoCompleteTextView` no deja de ser un `TextView` cuyo valor se puede autocompletar desde una lista desplegable de sugerencias que se muestra debajo de ella. Cuando el usuario pulsa sobre un elemento de la lista, dicho elemento se escribe automáticamente en el cuadro de texto.

Dado que `AutoCompleteTextView` hereda de `TextView`, podremos incluirlo dentro de un *viewgroup* `TextInputLayout` y, por tanto, darle las características de los campos de texto en *material design*.

En el código anterior debemos fijarnos en que al `TextInputLayout` le asignamos el estilo `@style/Widget.MaterialComponents.TextInputLayout.FilledBox.ExposedDropdownMenu`. De esta manera conseguimos que este muestre como *trailing icon* el icono típico de la flecha hacia abajo, característico del despliegue de un *combobox*. Cuando el usuario pulse dicho icono, se mostrará la lista desplegable, y el icono cambiará automáticamente a una flecha hacia arriba. Si, estando desplegada la lista, volvemos a pulsar sobre el icono, la lista se plegará automáticamente.

Si, en vez del estilo de *filled box* de *material design*, queremos que el `TextInputLayout` tenga el estilo *outlined*, deberemos darle el estilo `@style/Widget.MaterialComponents.TextInputLayout.OutlinedBox.ExposedDropdownMenu`.

Otro aspecto importante que debemos tener en cuenta es que en un *combobox* normalmente el usuario no puede escribir nada, sino que está forzado a seleccionar alguno de los elementos de la lista que se despliega. Para conseguir este efecto, en el `AutoCompleteTextView` debemos indicar la propiedad `android:inputType="none"`, para que el usuario no pueda escribir en él.

> [!warning] Aviso
> La vista `AutoCompleteTextView` trabaja con adaptadores distintos a los que usa la vista `RecyclerView`.

**El adaptador**

La vista `AutoCompleteTextView` trabaja con un adaptador, que debe ser de una clase que implemente las interfaces `ListAdapter` y `Filterable`. Así, tenemos disponible la clase `ArrayAdapter<T>`, que implementa ambas interfaces, especializada en trabajar con una fuente de datos que corresponda a un array `T[]` o un `ArrayList<T>`.

> [!definition] Adaptador
> Un adaptador (*adapter*) es una clase que actúa como objeto intermediario de comunicación entre una vista de lista de elementos y una fuente de datos, siguiendo el patrón de diseño conocido como patrón *adapter*.
>
> Los adaptadores son los encargados, entre otras cosas, de escribir los datos adecuados en las vistas de lista de elementos. De hecho, las vistas de listas de elementos no accederán directamente a los datos que muestran, sino que lo harán siempre a través de su adaptador.
>
> Además de proporcionar los datos a las vistas de listas de elementos, el adaptador tendrá la responsabilidad de generar, en base a dichos datos, las subvistas concretas que se mostrarán para cada elemento. Por ejemplo, si cada elemento de una lista debe mostrar una vista `ImageView` y un `TextView`, el adaptador debe crear dichas vistas y establecer su contenido a partir de los datos suministrados.

Para indicar el adaptador que debe usar la lista desplegable usaremos el método `setAdapter(adapter)`.

Para ello, vamos a crear una clase adaptadora que extienda de `ArrayAdapter<T>`, que trabaja con una lista mutable de datos de tipo `T`, eliminando las funcionalidades de filtrado que incorpora `ArrayAdapter`.

**NoFilterArrayAdapter**

```kotlin
class NoFilter : Filter() {
    override fun performFiltering(constraint: CharSequence?): FilterResults = FilterResults()
    override fun publishResults(constraint: CharSequence?, results: FilterResults?) { }
}

class NoFilterArrayAdapter<T>(
    context: Context,
    resource: Int,
    objects: MutableList<T>,
) : ArrayAdapter<T>(context, resource, objects) {

    override fun getFilter(): Filter = NoFilter()
}
```

**Creación del adaptador**

En nuestra actividad crearemos el objeto adaptador de forma perezosa:

**Creación del adaptador**

```kotlin
val listAdapter: NoFilterArrayAdapter<Student> by lazy {
    NoFilterArrayAdapter(
        context,
        android.R.layout.simple_list_item_1,
        optionList
    )
}
```

El constructor de la clase `NoFilterArrayAdapter` y de `ArrayAdapter` recibe como parámetro el contexto, el *resId* del *layout* que debe emplear para dibujar el elemento seleccionado cuando la lista está desplegada y la lista mutable de datos con la que debe trabajar el adaptador.

Aunque es posible usar *layouts* definidos por nosotros, lo habitual es usar uno de los *layouts* estándar suministrados por el propio *framework* para estos casos, accesibles mediante el *resId* `android.R.layout.simple_list_item_1`, que tan solo contiene un único `TextView` en el que mostrar un texto.

La lista de datos suministrada al constructor de `NoFilterArrayAdapter` y `ArrayAdapter` debe ser una lista mutable de un tipo `T`. A la hora de mostrar cada elemento en la lista desplegable, el adaptador llamará al método `toString()` del elemento. Cuando el usuario seleccione un elemento de la lista, dicho texto será establecido en el cuadro de texto del `AutoCompleteTextView`.

Si la lista de datos es fija y proviene de un recurso de tipo array de cadenas, como por ejemplo el siguiente, que indica los posibles estados civiles:

**`res/values/strings.xml`**

```xml
<string-array name="civil_state">
    <item>Single</item>
    <item>Married</item>
    <item>Divorced</item>
    <item>Widow</item>
</string-array>
```

podemos usar el método `getStringArray(resId)` de la clase `Resources` para obtener el `String[]` correspondiente, y después convertirlo en una `MutableList<String>`, mediante `resources.getStringArray(R.array.civil_state).toMutableList()`.

En algunas ocasiones, cuando debe crearse el adaptador aún no disponemos de la lista de datos, ya que esta se está obteniendo asíncronamente desde, por ejemplo, una base de datos.

En esos casos, crearemos nuestro adaptador con una lista inicialmente vacía, mediante `mutableListOf<Tipo>()`, y, más tarde, cuando tengamos la lista de datos disponible, usaremos el método `addAll(list)` del adaptador para añadir los elementos recibidos a la lista de datos de este.

**Asignación del adaptador**

Si desde código queremos establecer el texto que aparece inicialmente en el `AutoCompleteTextView`, podemos usar su método `setText(text)`. Debemos tener en cuenta que no estaremos «seleccionando» un elemento, sino simplemente escribiendo texto en el cuadro de texto de la vista.

No debemos olvidar asignar el adaptador al `AutoCompleteTextView` durante la configuración de las vistas.

**Asignación del adaptador al AutoCompleteTextView**

```kotlin
override fun setupViews() {
    // ...
    binding.autoCompleteTextView.setAdapter(listAdapter)
}
```

**Selección de un elemento**

Si queremos llevar a cabo alguna acción cada vez que se seleccione un elemento en la lista desplegable, deberemos usar el método `setOnItemClickListener(adapterViewOnItemClickListener)`, pasándole un objeto de una clase que implemente la interfaz funcional `AdapterView.OnItemClickListener`, cuyo método `onItemClick()` será llamado cuando el usuario pulse sobre un elemento de la lista, pasando, entre otras cosas, la posición del elemento pulsado. Podemos usar el método `getItem(position)` del adaptador para obtener el elemento correspondiente.

Dado que `AutoCompleteTextView` no deja de ser un `TextView` con autocompletado, no tiene asociado ningún concepto de selección. Si el tipo de la lista de datos del adaptador es `String`, podemos obtener el elemento seleccionado a través de la propiedad `text` del `AutoCompleteTextView`.

Si, por el contrario, el tipo de la lista de datos es cualquier otro, debemos usar el método `setOnItemClickListener(listener)` para, en el listener `AdapterView.OnItemClickListener` pasado como argumento, almacenar en alguna variable cuál es el elemento seleccionado.

**Listener de click en elementos de la lista**

```kotlin
var selectedItem: Student? = null
binding.autoCompleteTextView.setOnItemClickListener { _, _, position, _ ->
    selectedItem = listAdapter.getItem(position)
}
```

---

## 2. Ejercicio

> [!question] Ejercicio
> Realiza una aplicación cuya actividad muestre dos listas desplegables, una que muestre un recurso de array de cadenas con las posibles familias de pokemon (tierra, aire, etc.) y otra que muestre nombres de pokemons, de manera que cada vez que se cambie la familia de pokemons en la primera lista, en la segunda se muestren los pokemons adecuados.

---

## Esquema resumen de conceptos clave

| Concepto | Sintaxis | Idea clave |
| --- | --- | --- |
| Lista desplegable | `AutoCompleteTextView` dentro de `TextInputLayout` | *Combo box* de *material design*. |
| Estilo | `…TextInputLayout.FilledBox.ExposedDropdownMenu` (o `OutlinedBox`) | Muestra la flecha de despliegue como *trailing icon*. |
| Solo lectura | `android:inputType="none"` | El usuario debe seleccionar, no escribir. |
| Adaptador | `ArrayAdapter<T>` | Implementa `ListAdapter` y `Filterable`; distinto del de `RecyclerView`. |
| Sin filtrado | `NoFilterArrayAdapter<T>` | Anula el filtro con `getFilter()`. |
| Creación | `NoFilterArrayAdapter(context, android.R.layout.simple_list_item_1, lista)` | Usa el `toString()` del elemento. |
| Fuente de datos | `MutableList<T>` · `resources.getStringArray(R.array.x).toMutableList()` | Lista mutable de datos. |
| Datos asíncronos | `mutableListOf<Tipo>()` + `addAll(list)` | Se rellena el adaptador cuando llegan los datos. |
| Asignar | `setAdapter(adapter)` · `setText(text)` | En `setupViews()`. |
| Selección | `setOnItemClickListener { …, position, _ -> }` · `getItem(position)` | Con `String` basta la propiedad `text`. |

## Relaciones

- Tema anterior: [[20 - Listas]] — el `RecyclerView` y su adaptador (distinto al de la lista desplegable).
- [[08 - Gestión de la entrada de texto]] — `TextInputLayout` y los campos de texto.
- [[05 - Vistas básicas II]] — el `TextView` del que hereda `AutoCompleteTextView`.
- [[18 - ViewModel]] — las opciones y la selección como estado del *viewmodel*.
- Índice: [[DAM/Programacion_Multimedia_y_Dispositivos_Moviles/Indice|Índice de PMDM]]

## Para repasar

- [ ] Explicar qué es un *exposed dropdown menu* y cómo se implementa.
- [ ] Elegir el estilo *filled* u *outlined* y hacerlo de solo lectura.
- [ ] Crear un `NoFilterArrayAdapter`.
- [ ] Rellenar el adaptador desde un array de strings o de forma asíncrona.
- [ ] Asignar el adaptador y detectar la selección de un elemento.
