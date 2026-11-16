---
asignatura: Optativa
tema: 20
tipo: tema
estado: completo
fecha: 2026-11-04
tags:
  - DAM/tema
  - DAM/optativa/android-listas
---

# 20 · Listas

> [!info] Asignatura
> **Optativa** · [[DAM/Programacion_Multimedia_y_Dispositivos_Moviles/Indice|temario en Programación Multimedia y Dispositivos Móviles]] · Tema 20 · Android (vistas)
> Tema anterior: [[19 - ViewModel-SavedState]]

> [!info] Material de referencia
> [Listas](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/244507/mod_resource/content/1/a20%20-%20Listas/)

## Índice del tema

- [[#1. La vista RecyclerView]]
- [[#2. Definición de un layout para los elementos de la lista]]
- [[#3. ViewHolder]]
- [[#4. RecyclerView.Adapter]]
- [[#5. LayoutManager]]
- [[#6. ItemDecoration]]
- [[#7. ItemAnimator]]
- [[#8. OnItemClick listener]]
- [[#9. Notificación de cambios]]
- [[#10. ListAdapter]]
- [[#11. Mostrar una imagen en un ImageView a partir de una URL]]
- [[#12. Ejercicio]]

---

## 1. La vista RecyclerView

La vista `RecyclerView` es una de las vistas más usadas en Android, dado que la mayoría de las veces deberemos mostrar en nuestra aplicación colecciones de datos *scrollables* (listas o rejillas).

> [!note]- 🖼️ Imagen: RecyclerView
> En los apuntes del aula hay aquí una imagen; solo se ve con la sesión iniciada: [abrir imagen](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/244507/mod_resource/content/1/files/lists.png)

En realidad la vista `RecyclerView` no hace casi nada por sí sola, sino que tendremos a nuestra disposición distintas clases que nos permitan crear objetos de configuración que se le asignen al `RecyclerView` para configurar, por composición, todos los aspectos de su funcionamiento y de cómo se deben mostrar los datos de la colección. A continuación detallamos las clases más importantes:

- `RecyclerView.Adapter`: adaptador de datos para el `RecyclerView`. Nos obliga a utilizar el patrón `ViewHolder`. Viene a sustituir a las clases `BaseAdapter` o `ArrayAdapter` que usábamos en las vistas que heredan de `AdapterView`, como `ListView` o `GridView`.
- `RecyclerView.ViewHolder`: clase contenedora de las vistas pertenecientes a cada ítem del `RecyclerView`.
- `LayoutManager`: establece la disposición de los ítems en el `RecyclerView`. Android nos proporciona clases para las disposiciones más habituales:
	- `LinearLayoutManager`: para listas verticales u horizontales.
	- `GridLayoutManager`: para tablas con celdas apiladas.
	- `StaggeredGridLayoutManager`: para tablas de celdas no alineadas.
- `ItemDecoration`: establece la decoración del espacio entre dos ítems del `RecyclerView`. La implementación más habitual, que muestra una línea como separador entre los ítems, corresponde a la clase `DividerItemDecoration`.
- `ItemAnimator`: establece las animaciones al insertar, eliminar o mover ítems del `RecyclerView`. La implementación que nos servirá en la mayoría de las ocasiones corresponde a la clase `DefaultItemAnimator`.

Un método bastante importante de `RecyclerView` es `setHasFixedSize(true)`, mediante el que informamos al `RecyclerView` de que los cambios que se realicen en el adaptador, por ejemplo al añadir elementos o eliminarlos, no suponen un cambio en el tamaño del `RecyclerView` en sí. De esta manera, el `RecyclerView` va a poder optimizar su rendimiento, por lo que se recomienda el uso de este método siempre que sea posible.

Para poder usar `RecyclerView` en nuestra aplicación, deberemos incluir las siguientes dependencias en el archivo `build.gradle.kts` del módulo correspondiente de nuestro proyecto:

**`app/build.gradle.kts`**

```kotlin
dependencies {
    // ...
    implementation("androidx.recyclerview:recyclerview:X.X.X")
}
```

Una vez añadidas a nuestro proyecto las dependencias necesarias, podremos incluir un `RecyclerView` en una especificación XML de *layout* de la siguiente manera:

**Especificación de RecyclerView en layout**

```xml
<androidx.recyclerview.widget.RecyclerView
    android:id="@+id/lstStudents"
    android:layout_width="match_parent"
    android:layout_height="match_parent" />
```

---

## 2. Definición de un layout para los elementos de la lista

Aparte del *layout* de la actividad donde hayamos incluido el `RecyclerView`, deberemos definir una nueva especificación XML de *layout* para indicar cómo se deben dibujar los elementos que se mostrarán en el `RecyclerView`. Así, por ejemplo, creamos el siguiente recurso de *layout* `res/layout/main_item.xml`:

**`app/src/main/res/layout/main_item.xml`**

```xml
<androidx.constraintlayout.widget.ConstraintLayout
    android:id="@+id/clRoot"
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:padding="@dimen/main_item_margin">

    <TextView
        android:id="@+id/lblName"
        android:layout_width="0dp"
        android:layout_height="wrap_content"
        android:layout_marginEnd="@dimen/main_item_margin"
        android:textAppearance="@style/TextAppearance.AppCompat.Medium"
        app:layout_constraintEnd_toStartOf="@+id/lblAge"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintTop_toTopOf="parent" />

    <TextView
        android:id="@+id/lblAge"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        app:layout_constraintBaseline_toBaselineOf="@+id/lblName"
        app:layout_constraintEnd_toEndOf="parent"
        app:layout_constraintStart_toEndOf="@+id/lblName" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

---

## 3. ViewHolder

En lo que concierne al `RecyclerView`, cada elemento de la lista viene representado por un objeto `View` correspondiente a la vista que se debe dibujar en pantalla para ese elemento. Así, en el ejemplo anterior cada elemento a dibujar dentro del `RecyclerView` corresponderá a un `ConstraintLayout`. Dicho objeto `View` puede, si corresponde a un `ViewGroup`, contener en su interior otros objetos `View` que podríamos definir como subvistas, en las que se mostrarán los distintos datos del elemento. En el ejemplo anterior, los dos `TextView`, uno para el nombre y otro para la edad.

Mostrar una lista extensa de datos en un dispositivo móvil es una tarea crítica a efectos de rendimiento. La creación de objetos `View` para cada elemento de una lista es un proceso costoso en términos de tiempo y de consumo de memoria, por lo que debe ser implementada de la manera más eficiente posible.

Por otra parte, para poder establecer los valores adecuados en las distintas propiedades de las subvistas que componen la vista asociada al elemento, a lo que se conoce tradicionalmente como *bind*, es necesario que obtengamos los objetos correspondientes a dichas subvistas, que también puede resultar una operación costosa en tiempo, ya que el sistema debe recorrer el árbol de subvistas de la vista asociada al elemento hasta encontrar el objeto correspondiente.

Con objeto de que esta operación no se deba realizar con cada vista asociada a un elemento, `RecyclerView` sigue el patrón de diseño conocido como *view holder* (contenedor de vistas). Un *view holder* no es más que un contenedor de vistas, cuya misión principal es la de mantener una referencia a las distintas subvistas de la vista asociada al elemento correspondiente, de manera que no tengamos que buscarlas una y otra vez.

Un *view holder* siempre tiene noción sobre la vista sobre la que se está aplicando, a través de su atributo `itemView`, e incluso en qué posición de la lista del adaptador se está usando, a través de su método `getAdapterPosition()`.

Para mejorar el rendimiento, Android crea los *viewholders* solo cuando es estrictamente necesario. La implementación por defecto de `RecyclerView.Adapter` reciclará *viewholders* existentes y que ya no vayan a ser usados en ese momento. Por ejemplo, si un elemento de la lista ya no va a estar visible, por ejemplo porque hayamos hecho *scroll* en la lista, el *viewholder* asociado a dicho elemento es reciclado y usado para dibujar otro elemento.

Debemos tener en cuenta que el sistema no siempre podrá pasarnos un *viewholder* reciclado. Por ejemplo, inicialmente, cuando se desea mostrar los primeros elementos de la lista, cuyo número depende del espacio en pantalla disponible, el sistema no tiene aún ningún *viewholder* reciclado, porque todavía no se ha dejado de mostrar ningún elemento, ya que el usuario aún no ha hecho *scroll*.

Crearemos, normalmente dentro de la clase adaptadora como clase interna preferiblemente estática, una clase para representar el *viewholder*, que deberá extender de la clase `RecyclerView.ViewHolder`.

En dicha clase definiríamos como propiedad el *binding* del elemento, que recibiremos en el constructor primario, de manera que podamos acceder a las distintas subvistas que contiene la vista que representa al elemento. Así, en nuestro ejemplo el constructor de nuestro *viewholder* recibirá un objeto de la clase `MainItemBinding`.

Dado que el constructor de la clase `RecyclerView.ViewHolder` espera que le pasemos el *itemView*, usaremos la propiedad `root` del objeto `MainItemBinding` recibido para obtener dicho *itemView*.

**`app/src/main/java/[paquete]/MainAdapter.kt`**

```kotlin
class MainAdapter : RecyclerView.Adapter<MainAdapter.ViewHolder>() {
    // ...

    class ViewHolder(private val binding: MainItemBinding) :
        RecyclerView.ViewHolder(binding.root) {
        // ...
    }
}
```

---

## 4. RecyclerView.Adapter

Para que nuestro `RecyclerView` pueda mostrar datos es necesario que creemos un objeto adaptador personalizado y se lo asignemos mediante el método `setAdapter(adaptador)`.

Como vemos en el ejemplo anterior, para representar el adaptador crearemos una clase que extienda `RecyclerView.Adapter<ClaseViewHolder>`, donde `ClaseViewHolder` debe extender `RecyclerView.ViewHolder`. La clase adaptadora está parametrizada con el nombre de la clase que hemos creado anteriormente para representar el *view holder*.

Dado que `RecyclerView.Adapter` es una clase abstracta, estamos obligados a sobrescribir distintos métodos abstractos que son llamados internamente por el adaptador. El primero de ellos es `getItemCount()`, que debe retornar el número de datos gestionados por el adaptador. Normalmente corresponde al tamaño de la colección de datos que vaya a ser gestionada por el adaptador. En nuestro proyecto la colección de datos corresponderá a una lista (inicialmente una lista vacía):

**`app/src/main/java/[paquete]/MainAdapter.kt`**

```kotlin
class MainAdapter : RecyclerView.Adapter<MainAdapter.ViewHolder>() {

    private var data: List<Student> = emptyList()

    override fun getItemCount(): Int = data.size

    // ...
}
```

El siguiente método abstracto que estamos obligados a implementar es el método `onCreateViewHolder(parent, viewType)`, que será llamado automáticamente por el adaptador cuando sea necesario crear un *view holder* a partir de una vista que represente al elemento, debido a que no es posible reciclar uno existente. Recibe como vista padre el `RecyclerView` en el que se va a dibujar la vista que represente al elemento y el tipo de vista que es necesario crear, aunque no usaremos por ahora este segundo parámetro, ya que estamos trabajando con un único tipo de elemento.

La misión del método `onCreateViewHolder()` será la de crear y retornar un nuevo `ViewHolder`. Para construirlo necesitamos obtener un objeto `MainItemBinding` para pasárselo al constructor de la clase `ViewHolder`, algo que podemos conseguir usando el método estático `inflate(layoutInflater, parent, comoHijoDeRoot)` de la clase `MainItemBinding`:

**`app/src/main/java/[paquete]/MainAdapter.kt`**

```kotlin
class MainAdapter : RecyclerView.Adapter<MainAdapter.ViewHolder>() {
    // ...

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val layoutInflater = LayoutInflater.from(parent.context)
        val binding = MainItemBinding.inflate(layoutInflater, parent, false)
        return ViewHolder(binding)
    }
}
```

El método `inflate` de la clase `MainItemBinding` lleva a cabo el proceso conocido como «inflado» de una especificación XML, convirtiendo la especificación XML del *layout* asociado a dicha clase *binding* en un objeto `View` que contiene el árbol de vistas de dicho *layout*. Para poder «inflar» una especificación de *layout* es necesario obtener el objeto «inflador» de *layout* del sistema, representado por la clase `LayoutInflater`, que podemos obtener mediante su método estático `LayoutInflater.from(context)`. Podemos obtener el contexto desde la vista `parent`.

Es importante que también suministremos al método `inflate()` la vista padre de la que debe «colgar» la vista resultante del proceso de «inflado», ya que es necesario para aplicar correctamente algunas propiedades visuales, como la altura o la alineación. El tercer parámetro del método, `comoHijoDeRoot`, corresponde a un valor booleano para indicar si la vista resultante del proceso de «inflado», en vez de «colgar» de la vista padre, debe «colgar» del elemento raíz del *layout* donde esté contenido, por lo que normalmente pasaremos el valor `false` para dicho parámetro.

El tercero de los métodos abstractos que estamos obligados a implementar en el adaptador es `onBindViewHolder(viewHolder, position)`, que es llamado automáticamente por el adaptador cada vez que es necesario escribir los datos correspondientes a un elemento en las subvistas de la vista que lo representa. Recibe un *view holder* (reciclado o no) y la posición del elemento dentro del `RecyclerView` (*position*).

La misión de este método es obtener el objeto de datos correspondiente al elemento a partir de la posición, y escribir los datos adecuados en las subvistas correspondientes, accesibles a través del *viewholder* recibido. El proceso de escritura normalmente se delega en un método creado para tal fin en el propio *viewholder*. Así, en nuestro proyecto haremos:

**`app/src/main/java/[paquete]/MainAdapter.kt`**

```kotlin
class MainAdapter : RecyclerView.Adapter<MainAdapter.ViewHolder>() {

    private var data: List<Student> = emptyList()
    // ...

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(data[position])
    }

    class ViewHolder(private val binding: MainItemBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(student: Student) {
            with(binding) {
                lblName.text = student.name
                lblAge.text =
                    itemView.context.resources.getQuantityString(R.plurals.main_item_age, student.age, student.age)
            }
        }
    }
}
```

Como vemos en el código anterior, si desde el *viewholder* debemos acceder al contexto podemos hacerlo a través de la vista *itemView* o de cualquiera de sus subvistas, a través de la propiedad `context` de las vistas.

Otro aspecto habitual en los adaptadores es que, en el momento en el que se crea el adaptador, no tengamos disponible aún la lista de datos que debe mostrar, porque por ejemplo se esté obteniendo asíncronamente de la capa de datos.

Por este motivo es lógico definir un método *setter* que permita establecer posteriormente los datos, que recibirá normalmente el nombre `submitList(nuevaListaDatos)`. Este método **deberá notificar al `RecyclerView` que se han producido cambios en los datos, para que se proceda al repintado**. Para ello hará uso del método `notifyDataSetChanged()` del adaptador.

**`app/src/main/java/[paquete]/MainAdapter.kt`**

```kotlin
class MainAdapter : RecyclerView.Adapter<MainAdapter.ViewHolder>() {

    private var data: List<Student> = emptyList()
    // ...

    fun submitList(newData: List<Student>) {
        data = newData
        notifyDataSetChanged()
    }
}
```

Por su parte, la actividad que contenga el `RecyclerView` será la encargada de proporcionar al adaptador los datos una vez hayan sido obtenidos, a través del método anterior.

---

## 5. LayoutManager

Para establecer la disposición de los ítems en el `RecyclerView` deberemos crear un objeto de alguna clase que herede de `LayoutManager` y asignárselo al `RecyclerView` mediante el método `setLayoutManager(layoutManager)`.

Como ya hemos comentado, la librería de compatibilidad nos proporciona distintas clases que extienden `LayoutManager`, correspondientes a las disposiciones más habituales, que veremos a continuación:

- `LinearLayoutManager`: dispone los elementos en forma de lista, pudiendo tener orientación vertical u horizontal. El constructor recibe el contexto, una constante de orientación `RecyclerView.HORIZONTAL` o `RecyclerView.VERTICAL` y un valor booleano para indicar si queremos el modo inverso (desde el final al principio). Existe una versión simplificada del constructor que tan solo recibe el contexto y crea una disposición lineal vertical sin modo inverso:

**Uso de LinearLayoutManager**

```kotlin
recyclerView.layoutManager = LinearLayoutManager(context)

// Equivalente a...
recyclerView.layoutManager =
    LinearLayoutManager(context, RecyclerView.VERTICAL, false)
```

- `GridLayoutManager`: dispone los elementos en forma de tabla (*grid*) de celdas apiladas. El constructor recibe el contexto, el número de columnas (orientación horizontal) o de filas (orientación vertical) de la tabla, la orientación `RecyclerView.HORIZONTAL` o `RecyclerView.VERTICAL` y un valor booleano para indicar si queremos el modo inverso (desde el final al principio). Veamos un ejemplo de disposición en una tabla de celdas apiladas con orientación horizontal, de manera que las celdas se rellenan primero de izquierda a derecha:

**Uso de GridLayoutManager**

```kotlin
recyclerView.layoutManager =
    GridLayoutManager(context, 3, RecyclerView.HORIZONTAL, false)
```

- `StaggeredGridLayoutManager`: dispone los elementos en forma de tabla (*grid*) de celdas no alineadas. El constructor recibe el número de columnas (orientación horizontal) o de filas (orientación vertical) de la tabla y la orientación `RecyclerView.HORIZONTAL` o `RecyclerView.VERTICAL`. Veamos un ejemplo de disposición en una tabla de celdas no alineadas con orientación horizontal, de manera que las celdas se rellenan primero de izquierda a derecha:

**Uso de StaggeredGridLayoutManager**

```kotlin
recyclerView.layoutManager =
    StaggeredGridLayoutManager(2, RecyclerView.HORIZONTAL)
```

---

## 6. ItemDecoration

Un `ItemDecoration` es un objeto que dibuja una decoración entre cualesquiera dos elementos del `RecyclerView`. Podemos añadir uno o más objetos `ItemDecoration` a un `RecyclerView` a través de su método `addItemDecoration(itemDecoration)`.

Aunque podemos crear nuestros propios `ItemDecoration`, la librería de compatibilidad incluye la implementación más habitual, que muestra una línea como separador entre los ítems, llamada `DividerItemDecoration`. Para añadir un objeto de esta clase como decoración entre ítems del `RecyclerView` haremos:

**Uso de DividerItemDecoration**

```kotlin
recyclerView.addItemDecoration(DividerItemDecoration(context, RecyclerView.VERTICAL))
```

> [!warning] Aviso
> Si cada elemento de la lista está representado por un `CardView`, entonces **no** debemos usar un `DividerItemDecoration`.

---

## 7. ItemAnimator

Si queremos que nuestro `RecyclerView` lleve a cabo animaciones cuando se añadan, eliminen o muevan ítems del mismo, tendremos que asignarle mediante el método `setItemAnimator(itemAnimator)` un objeto de alguna clase que extienda `ItemAnimator`.

La librería de compatibilidad nos proporciona una implementación que nos servirá en la mayoría de las ocasiones, denominada `DefaultItemAnimator`, que asignaremos al `RecyclerView` de la siguiente manera:

**Uso de DefaultItemAnimator**

```kotlin
recyclerView.itemAnimator = DefaultItemAnimator()
```

**RecyclerView Animators**: la [librería recyclerview-animators](https://github.com/wasabeef/recyclerview-animators) incorpora numerosos tipos de clases que heredan de `ItemAnimator`, que llevan a cabo distintas animaciones.

---

## 8. OnItemClick listener

Es muy habitual que queramos que se realice alguna acción sobre un elemento determinado cuando el usuario pulse sobre él en el `RecyclerView`. Sin embargo, dicha funcionalidad no viene implementada «de serie» en esta vista, por lo que tendremos que desarrollarla nosotros mismos en el adaptador.

Para ello, haremos que el constructor de nuestro adaptador reciba en una propiedad una lambda con el código a ejecutar cuando se haga clic sobre un elemento, que recibirá el estudiante sobre el que se ha pulsado:

**`app/src/main/java/[paquete]/MainAdapter.kt`**

```kotlin
class MainAdapter(
    private val onItemClick: (student: Student) -> Unit
) : RecyclerView.Adapter<MainAdapter.ViewHolder>() {
    // ...
}
```

Para que nuestro *viewholder* pueda usar el *listener* es necesario que pueda acceder a él. Dado que las clases internas en Kotlin son por defecto lo que se conoce en Java como *static*, deberemos usar la palabra reservada `inner` para hacer que sí pueda acceder a las propiedades del adaptador.

En el *itemview* de nuestro *viewholder* deberemos detectar el clic y, como consecuencia de ello, ejecutar la lambda recibida. Para obtener la posición del elemento sobre el que se ha pulsado, usaremos el método `getBindingAdapterPosition()` del *viewholder* y deberemos comprobar que no corresponde a la posición inválida representada por la constante `RecyclerView.NO_POSITION`:

**`app/src/main/java/[paquete]/MainAdapter.kt`**

```kotlin
class MainAdapter(
    private val onItemClick: (student: Student) -> Unit
) : RecyclerView.Adapter<MainAdapter.ViewHolder>() {
    // ...

    inner class ViewHolder(
        private val binding: MainItemBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        init {
            itemView.setOnClickListener {
                val position = bindingAdapterPosition
                if (position != RecyclerView.NO_POSITION) {
                    onItemClick(data[position])
                }
            }
        }

        // ...
    }
}
```

Un último detalle importante es que, si queremos que se lleve a cabo el *ripple effect* sobre el elemento cuando se haga clic sobre él, deberemos hacer que el elemento raíz del *layout* usado para los ítems tenga como fondo `android:background="?android:attr/selectableItemBackground"`. Así, nuestro *layout* `res/layout/main_item.xml` contendría:

**`app/src/main/res/layout/main_item.xml`**

```xml
<androidx.constraintlayout.widget.ConstraintLayout
    android:id="@+id/clRoot"
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:background="?android:attr/selectableItemBackground"
    android:padding="@dimen/main_item_margin">

    <!-- -->
</androidx.constraintlayout.widget.ConstraintLayout>
```

---

## 9. Notificación de cambios

En el adaptador de nuestro proyecto, cuando se envía la nueva lista de datos a través del método `submitList(newData)`, internamente se llama al método `notifyDataSetChanged()`, para notificarle al adaptador que se han producido cambios en los datos que maneja. Sin embargo, no le estamos indicando exactamente qué cambios se han producido. De hecho, Android Studio nos muestra un *warning* avisándonos de que dicho método no es el más óptimo, ya que obliga a refrescar todos los elementos del `RecyclerView` al no saber exactamente qué ha cambiado.

En realidad, la clase `RecyclerView.Adapter` proporciona métodos para notificar que un determinado elemento individual ha sufrido cambios (se ha añadido, se ha borrado, se ha movido, etc.), lo que supone una mayor eficiencia respecto a `notifyDataSetChanged()`. Además, al llamar a uno de estos métodos de notificación individual, se realizará en el `RecyclerView` la animación correspondiente, que dependerá del objeto `ItemAnimator` que hayamos especificado.

Tenemos a nuestra disposición los siguientes métodos de notificación:

- `notifyItemChanged(int position)`: el elemento de dicha posición ha cambiado sus datos.
- `notifyItemInserted(int position)`: se ha insertado un elemento en dicha posición.
- `notifyItemMoved(int fromPosition, int toPosition)`: se ha movido un elemento de una posición inicial a una final.
- `notifyItemRemoved(int position)`: se ha eliminado el elemento que estaba en dicha posición.

También existen métodos similares, pero para un rango de elementos, como `notifyItemRangeChanged(int positionStart, int itemCount)`, `notifyItemRangeInserted(int positionStart, int itemCount)` y `notifyItemRangeRemoved(int positionStart, int itemCount)`.

---

## 10. ListAdapter

El problema es que, si quisiéramos usar estos métodos de notificación individuales en nuestro método `submitList(newData)`, tendríamos que ir comparando las dos listas de datos, la antigua y la nueva, y descubrir qué cambios se han producido.

Para ayudarnos en esta ardua tarea, tenemos a nuestra disposición la clase adaptadora `ListAdapter`, que extiende de `RecyclerView.Adapter`. Esta clase usa internamente una lista de elementos como fuente de datos, que podremos actualizar a través del método `submitList(newList)` proporcionado por la propia clase, que calculará automáticamente en un hilo secundario las diferencias entre la lista antigua y la nueva, actualizará la fuente de datos y aplicará los cambios oportunos mediante notificaciones individuales.

En otras palabras, `ListAdapter` hace el trabajo sucio por nosotros para que no tengamos que preocuparnos por calcular las diferencias, sino tan solo de suministrarle la lista de datos y de indicarle cómo se deben comparar los elementos.

Se trata de una clase parametrizada `ListAdapter<EntityClass, ViewHolderClass>`, que recibirá dos tipos: la clase que representa la entidad de datos y la clase que representa el *viewholder*.

El constructor de la clase recibirá un objeto de la clase `DiffUtil.ItemCallback<EntityClass>` mediante el que indicamos al adaptador cómo se deben comparar dos objetos de dicha clase entidad, a través de los siguientes métodos:

- `areItemsTheSame(T oldItem, T newItem)`: retorna si ambos elementos son semánticamente el mismo. Normalmente comprobamos si tienen el mismo `id`.
- `areContentsTheSame(oldItem, newItem)`: retorna si ambos elementos, además de ser semánticamente el mismo, tienen los mismos datos. Normalmente comparamos los atributos de la entidad que vayan a ser pintados en el elemento del `RecyclerView`.

La clase `ListAdapter` proporciona los métodos `submitList(newList)` y `getItemCount()`, por lo que si nuestro adaptador extiende de esta clase no será necesario que los implementemos nosotros. Además, proporciona la propiedad `currentList` correspondiente a la lista de datos con la que está trabajando el adaptador.

Otro aspecto importante de `ListAdapter` es que se trata de un adaptador pensado para que se le proporcionen listas completas de datos, de manera que se calculen y apliquen automáticamente los cambios, por lo que no tiene sentido que incorpore métodos para agregar, eliminar o actualizar elementos individuales. Dichas operaciones deberán realizarse sobre la fuente original de datos, por ejemplo una base de datos, y solicitar de nuevo la lista de datos actualizada, suministrándosela al adaptador, para que este calcule los cambios y los aplique.

Por ejemplo, podemos crear una clase adaptadora para mostrar una lista de estudiantes, que extienda de `ListAdapter`, y cuyo constructor reciba un objeto `StudentDiffCallback` que permite comparar dos estudiantes. Además, para acceder al estudiante sobre el que se ha pulsado usaremos la propiedad `currentList[position]` del adaptador:

**`app/src/main/java/[paquete]/MainAdapter.kt`**

```kotlin
class MainAdapter(
    private val onItemClick: (student: Student) -> Unit
) : ListAdapter<Student, ViewHolder>(StudentDiffCallback) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder =
        ViewHolder(MainItemBinding.inflate(LayoutInflater.from(parent.context), parent, false))

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(currentList[position])
    }

    inner class ViewHolder(private val binding: MainItemBinding) : RecyclerView.ViewHolder(binding.root) {

        init {
            itemView.setOnClickListener {
                val position = bindingAdapterPosition
                if (position != RecyclerView.NO_POSITION) {
                    onItemClick(currentList[position])
                }
            }
        }

        fun bind(student: Student) {
            with(binding) {
                lblName.text = student.name
                lblAge.text =
                    itemView.context.resources.getQuantityString(R.plurals.main_item_age, student.age, student.age)
            }
        }
    }
}
```

Definimos el `object` `StudentDiffCallback`, que determina cómo debe el adaptador comparar dos alumnos:

**`app/src/main/java/[paquete]/StudentDiffCallback.kt`**

```kotlin
object StudentDiffCallback : DiffUtil.ItemCallback<Student>() {

    override fun areItemsTheSame(oldItem: Student, newItem: Student): Boolean =
        oldItem.id == newItem.id

    override fun areContentsTheSame(oldItem: Student, newItem: Student): Boolean =
        oldItem.name == newItem.name && oldItem.age == newItem.age
}
```

El método `areItemsTheSame(oldItem, newItem)` debe retornar `true` si dos objetos `Student` distintos hacen referencia a la misma entidad, es decir, al mismo alumno. En nuestro caso diremos que hace referencia al mismo alumno si ambos tienen el mismo `id`.

Si el método `areItemsTheSame(oldItem, newItem)` retorna `true`, entonces se ejecutará `areContentsTheSame(oldItem, newItem)` para que indiquemos si es necesario refrescar el elemento correspondiente de la lista. En nuestro caso retornamos `true` si se ha producido algún cambio en los datos que se muestran en un elemento.

---

## 11. Mostrar una imagen en un ImageView a partir de una URL

Para usar la librería Coil es necesario que agreguemos la siguiente dependencia al archivo `build.gradle.kts` de nuestro módulo:

**`app/build.gradle.kts`**

```kotlin
dependencies {
    // ...
    implementation("io.coil-kt:coil:X.X.X")
}
```

Además, como la imagen a mostrar en el `ImageView` se descargará de Internet, es necesario que en el manifiesto de nuestra aplicación solicitemos el permiso de acceso a Internet. Para ello, en el archivo `AndroidManifest.xml` agregaremos lo siguiente:

**`app/src/main/AndroidManifest.xml`**

```xml
<manifest xmlns:android="http://schemas.android.com/apk/res/android"
    ...>

    <uses-permission android:name="android.permission.INTERNET" />

    <application ...>
        <!-- ... -->
    </application>
</manifest>
```

Finalmente, para mostrar una imagen en el `ImageView` a partir de una URL ejecutaremos:

**Mostrar una imagen en un ImageView a partir de una URL**

```kotlin
binding.imgPhoto.load("https://www.example.com/image.jpg")
```

---

## 12. Ejercicio

> [!question] Ejercicio · Proyecto StudentList
> Crea un Proyecto StudentList en el que se use un `RecyclerView` y un `ListAdapter` para mostrar una lista de estudiantes, en la que se muestre para cada estudiante una tarjeta con su nombre, su edad, si es repetidor o no, una foto de avatar obtenida a través de una URL de Internet y mostrada de forma circular, y un botón textual «Datos» y otro «Eliminar». Para obtener URLs de imágenes de ejemplo puedes usar la web [picsum.photos](https://picsum.photos/).

---

## Esquema resumen de conceptos clave

| Concepto | Sintaxis | Idea clave |
| --- | --- | --- |
| `RecyclerView` | `androidx.recyclerview:recyclerview` | Vista *scrollable* para listas y rejillas. |
| `RecyclerView.Adapter<VH>` | `getItemCount()` · `onCreateViewHolder()` · `onBindViewHolder()` | Crea y rellena los ítems; sustituye a `BaseAdapter`/`ArrayAdapter`. |
| `ViewHolder` | `RecyclerView.ViewHolder(binding.root)` | Guarda las referencias a las subvistas; se recicla. |
| *Layout* del ítem | `res/layout/main_item.xml` | Una especificación por tipo de elemento. |
| `LayoutManager` | `LinearLayoutManager` · `GridLayoutManager` · `StaggeredGridLayoutManager` | Dispone los ítems en lista o tabla. |
| `ItemDecoration` | `DividerItemDecoration(context, RecyclerView.VERTICAL)` | Decoración entre ítems; no usar con `CardView`. |
| `ItemAnimator` | `DefaultItemAnimator()` | Animaciones al añadir, mover o borrar. |
| OnItemClick | Lambda en el constructor + `inner class` | `getBindingAdapterPosition()` y `NO_POSITION`. |
| *Ripple effect* | `android:background="?android:attr/selectableItemBackground"` | En la raíz del *layout* del ítem. |
| Notificación | `notifyItemChanged/Inserted/Moved/Removed()` | Más eficiente que `notifyDataSetChanged()`. |
| `ListAdapter` | `ListAdapter<Entity, VH>(diffCallback)` | Calcula las diferencias solo; `submitList` y `currentList`. |
| `DiffUtil.ItemCallback` | `areItemsTheSame()` · `areContentsTheSame()` | Misma entidad (por `id`) y mismos datos. |
| Imagen desde URL | `binding.imgPhoto.load("https://…")` | Con Coil y el permiso `INTERNET`. |

## Relaciones

- Tema anterior: [[19 - ViewModel-SavedState]]
- [[04 - Vistas básicas I]] — `View` y las primeras vistas.
- [[05 - Vistas básicas II]] y [[06 - Vistas básicas III]] — más vistas que se muestran en las listas.
- [[10 - ConstraintLayout]] — el *layout* de cada ítem.
- [[11 - Cards y FABs]] — la tarjeta (`MaterialCardView`) de la lista y el FAB.
- [[18 - ViewModel]] — la lista de datos como estado del *viewmodel*.
- Índice: [[DAM/Programacion_Multimedia_y_Dispositivos_Moviles/Indice|Índice de PMDM]]

## Para repasar

- [ ] Explicar las piezas de un `RecyclerView` (Adapter, ViewHolder, LayoutManager, ItemDecoration, ItemAnimator).
- [ ] Definir el *layout* del ítem.
- [ ] Implementar un adaptador: `getItemCount`, `onCreateViewHolder` y `onBindViewHolder`.
- [ ] Añadir el clic con una lambda y el *ripple effect*.
- [ ] Notificar cambios individuales.
- [ ] Usar `ListAdapter` con `DiffUtil.ItemCallback`.
- [ ] Mostrar una imagen de Internet con Coil y el permiso `INTERNET`.
