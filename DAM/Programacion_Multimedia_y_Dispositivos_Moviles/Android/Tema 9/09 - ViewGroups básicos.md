---
asignatura: Optativa
tema: 9
tipo: tema
estado: completo
fecha: 2026-11-04
tags:
  - DAM/tema
  - DAM/optativa/android-viewgroups
---

# 9 · ViewGroups básicos

> [!info] Asignatura
> **Optativa** · [[DAM/Programacion_Multimedia_y_Dispositivos_Moviles/Indice|temario en Programación Multimedia y Dispositivos Móviles]] · Tema 9 · Android (vistas)
> Tema anterior: [[08 - Gestión de la entrada de texto]]

> [!info] Material de referencia
> [ViewGroups básicos](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/244507/mod_resource/content/1/a09%20-%20ViewGroups%20basicos/)

## Índice del tema

- [[#1. FrameLayout]]
- [[#2. NestedScrollView]]
- [[#3. LinearLayout]]

---

## 1. FrameLayout

Como sabemos, un `ViewGroup` es una vista `View` con la capacidad de albergar en su interior otras vistas. El `FrameLayout` es el tipo de contenedor de vistas más simple y eficiente de Android. La clase `FrameLayout` es subclase de `ViewGroup` y, por tanto, de `View`.

Una vista hija dentro de un `FrameLayout` siempre se dibuja en relación con la esquina superior izquierda (*top start*) del contenedor. Si el `FrameLayout` contiene varias vistas hijas, estas se pintan, en orden, una encima de la otra: la primera queda al fondo y la última en primer plano.

Podemos usar el atributo `android:layout_gravity` para situar las vistas hijas dentro del `FrameLayout`. Se puede asignar un valor de alineación vertical, como `top` (valor por defecto), `center_vertical` y `bottom`, y además un valor de alineación horizontal, como `start` (valor por defecto), `center_horizontal` y `end`. También existe el valor `center`, que incluye tanto `center_vertical` como `center_horizontal`.

> [!note]- 🖼️ Imagen: FrameLayout
> En los apuntes del aula hay aquí una imagen; solo se ve con la sesión iniciada: [abrir imagen](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/244507/mod_resource/content/1/files/framelayout.png)

> [!warning] Ten en cuenta
> No debemos confundir `android:layout_gravity` con `android:gravity`. `android:gravity` alinea el contenido de una vista respecto al rectángulo en el que se pinta; `android:layout_gravity` alinea el rectángulo de una vista hija respecto al rectángulo de la vista que lo contiene.

Veamos un ejemplo:

**Uso de FrameLayout en layout**

```xml
<FrameLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:id="@+id/flRoot"
    android:layout_width="match_parent"
    android:layout_height="match_parent">

    <Button
        android:id="@+id/btn1"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:text="1" />

    <Button
        android:id="@+id/btn2"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:layout_gravity="top|center"
        android:text="2" />

    <Button
        android:id="@+id/btn3"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:layout_gravity="top|end"
        android:text="3" />

    <Button
        android:id="@+id/btn4"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:layout_gravity="center|start"
        android:text="4" />

    <Button
        android:id="@+id/btn5"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:layout_gravity="center"
        android:text="5" />

    <Button
        android:id="@+id/btn6"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:layout_gravity="center|end"
        android:text="6" />

    <Button
        android:id="@+id/btn7"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:layout_gravity="bottom|start"
        android:text="7" />

    <Button
        android:id="@+id/btn8"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:layout_gravity="bottom|center"
        android:text="8" />

    <Button
        android:id="@+id/btn9"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:layout_gravity="bottom|end"
        android:text="9" />
</FrameLayout>
```

El posicionamiento que se consigue con `android:layout_gravity` está muy limitado. Por ese motivo, `FrameLayout` solo suele usarse con pocas vistas hijas y siempre que la colocación de estas sea muy simple, o cuando queremos superponer vistas unas encima de otras.

Con la aparición de los fragmentos en Android, que estudiaremos más adelante, los `FrameLayout` pasaron a ser mucho más usados, ya que eran el candidato idóneo para definir en el *layout* de la actividad un «hueco» en el que cargar dinámicamente la vista de un fragmento. Sin embargo, la librería de soporte de Android ha incluido un `ViewGroup` especializado como contenedor de fragmentos, llamado `FragmentContainerView`, por lo que ahora los `FrameLayout` se usan con menos frecuencia.

---

## 2. NestedScrollView

A la hora de desarrollar aplicaciones para dispositivos móviles hay que tener en cuenta que el espacio disponible en pantalla no suele ser muy grande, por lo que deberemos diseñar la interfaz de modo que muestre la información relevante en cada momento optimizando el espacio utilizado.

Aun así, hay veces en las que la información relevante ocupa más espacio del que hay disponible en pantalla. En estos casos tenemos una alternativa que permite mostrar una parte de la información y proporcionar una barra de desplazamiento para ver el resto: un tipo de contenedor específico denominado `NestedScrollView`, que extiende `FrameLayout`.

Un `NestedScrollView` es un contenedor de vistas que ofrece una barra de desplazamiento para el contenido que situemos dentro de él. Cuando una o más vistas ocupen más espacio del disponible en pantalla, las incluiremos dentro de un `NestedScrollView`, de manera que el usuario pueda desplazarse por su contenido mediante la barra de desplazamiento.

Nuestro `NestedScrollView` puede estar contenido a su vez dentro de otra vista que posea *scroll*, manteniendo la funcionalidad de *scroll* interno; de ahí que reciba el nombre de *nested* (anidado).

Sin embargo, debemos tener en cuenta que, como veremos más adelante, las vistas específicas para mostrar listas de datos, como `RecyclerView`, ya implementan internamente la funcionalidad de *scroll* para desplazarse entre sus datos, por lo que en la mayoría de las ocasiones no será necesario usar un `NestedScrollView`.

De hecho, las guías de diseño establecen que si nuestra actividad debe mostrar muchos datos es preferible organizar y dividir dicha información en varias actividades (o fragmentos) frente al uso de un `NestedScrollView`.

El atributo más importante de este tipo de contenedor es `android:fillViewport="true"`, que indica que el `NestedScrollView` se estirará para abarcar todo el espacio disponible, incluso aunque no sea necesario por su contenido.

La clase `NestedScrollView` está definida dentro de la librería de soporte, de ahí que tengamos que definirla con el nombre completo. Por ejemplo:

**Uso de NestedScrollView en layout**

```xml
<androidx.core.widget.NestedScrollView
    android:id="@+id/nestedScrollView"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:fillViewport="true">

    <TextView
        android:id="@+id/lblText"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:textAppearance="?android:attr/textAppearanceMedium" />
</androidx.core.widget.NestedScrollView>
```

Si queremos hacer *scroll* desde código Java o Kotlin, podemos usar el método `smoothScrollTo(x, y)`.

> [!warning] Aviso
> Existe otra vista llamada `ScrollView` con funcionalidad similar, pero ha quedado obsoleta, por lo que **no se recomienda su uso**.

---

## 3. LinearLayout

`LinearLayout` es un `ViewGroup` que organiza los controles y contenedores secundarios que tenga dentro de manera lineal, uno detrás de otro, formando una fila o una columna según la orientación que establezcamos, atendiendo a su orden de aparición dentro del *layout*. La clase `LinearLayout` es subclase de `ViewGroup` y, por ende, de `View`.

Para determinar cómo se disponen los elementos hay que tener en cuenta varias características.

**Orientación**

La primera es la **orientación** del contenedor, representada por el atributo `android:orientation`, que permite indicar si queremos que las vistas hijas formen una fila, mediante el valor `horizontal`, que es el valor por defecto, o que formen una columna, con el valor `vertical`.

> [!note]- 🖼️ Imagen: Orientación de un LinearLayout
> [abrir imagen](https://s1.o7planning.com/en/12639/images/63417756.png)

**Peso (*layout_weight*)**

Para algunos elementos del contenedor podremos establecer que ocupen el **espacio sobrante** en la fila o columna (según la orientación) una vez colocados el resto de elementos.

> [!note]- 🖼️ Imagen: Espacio sobrante en un LinearLayout
> [abrir imagen](https://s1.o7planning.com/en/12639/images/63469867.png)

Para ello usaremos el atributo XML `android:layout_weight`, cuyo valor por defecto es 0, indicativo de que no debe recibir nada del espacio sobrante. El valor de este atributo recibe el nombre de **peso** e indica la proporción de espacio sobrante que debe ocupar un determinado elemento.

> [!note]- 🖼️ Imagen: Uso de layout_weight para repartir el espacio sobrante
> [abrir imagen](https://s1.o7planning.com/en/12639/images/63470018.png)

Por ejemplo, si tenemos dos elementos con peso 1 y sobra espacio en el `LinearLayout`, dicho espacio sobrante se dividirá equitativamente entre ambos, añadiéndose a su anchura o altura según la orientación. Si, por el contrario, tenemos un elemento con peso 1 y otro con peso 2 y sobra espacio en el *layout*, el segundo recibirá el doble de espacio libre que el primero.

> [!note]- 🖼️ Imagen: Pesos relativos en LinearLayout
> [abrir imagen](https://s1.o7planning.com/en/12639/images/63470020.png)

Este atributo sirve para repartir proporcionalmente la altura o anchura de un `LinearLayout` entre varias vistas hijas. Para ello, normalmente esas vistas hijas establecen su altura o anchura (según la orientación) al valor `0dp`, de manera que solo se les asigne tamaño a partir del valor de `android:layout_weight`. Por ejemplo, para dividir toda la altura de un `LinearLayout` entre dos hijas podríamos hacer:

**Uso de LinearLayout en layout**

```xml
<LinearLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:id="@+id/llRoot"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="vertical">

    <Button
        android:id="@+id/btn1"
        android:layout_width="wrap_content"
        android:layout_height="0dp"
        android:layout_weight="1"
        android:text="1" />

    <Button
        android:id="@+id/btn2"
        android:layout_width="wrap_content"
        android:layout_height="0dp"
        android:layout_weight="1"
        android:text="2" />
</LinearLayout>
```

**Alineación**

Por defecto los elementos de un `LinearLayout` se alinean a partir de la esquina superior izquierda (*top start*). Para cambiar la alineación de un elemento respecto a su contenedor podemos usar el atributo `android:layout_gravity` del elemento hijo, aunque hay que tener en cuenta una serie de restricciones.

> [!warning] Aviso
> En los `LinearLayout` con orientación vertical, sus elementos hijos siempre estarán alineados verticalmente arriba, uno debajo de otro, y este comportamiento no puede cambiarse. De igual forma, en los `LinearLayout` con orientación horizontal, sus elementos hijos siempre estarán alineados horizontalmente a la izquierda (*start*), uno detrás de otro, y dicho comportamiento tampoco podrá cambiarse.

La alineación horizontal de los elementos hijos de un `LinearLayout` con orientación vertical por defecto será `start`, aunque podremos alinearlos a `center_horizontal` o `end`.

> [!note]- 🖼️ Imagen: Alineación horizontal en LinearLayout vertical
> [abrir imagen](https://s1.o7planning.com/en/12639/images/63515782.png)

Por ejemplo:

**Alineación horizontal de hijos de LinearLayout vertical**

```xml
<LinearLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:id="@+id/flRoot"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="vertical">

    <Button
        android:id="@+id/btn1"
        android:layout_width="wrap_content"
        android:layout_height="0dp"
        android:layout_weight="1"
        android:layout_gravity="end"
        android:text="1" />

    <Button
        android:id="@+id/btn2"
        android:layout_width="wrap_content"
        android:layout_height="0dp"
        android:layout_weight="1"
        android:text="2" />
</LinearLayout>
```

La alineación vertical de los elementos hijos de un `LinearLayout` con orientación horizontal por defecto será `top`, aunque podremos cambiarla a `center_vertical`, `baseline` o `bottom`.

> [!note]- 🖼️ Imagen: Alineación vertical en LinearLayout horizontal
> [abrir imagen](https://s1.o7planning.com/en/12639/images/63514466.png)

Por ejemplo:

**Alineación vertical de hijos de LinearLayout horizontal**

```xml
<LinearLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:id="@+id/flRoot"
    android:layout_width="match_parent"
    android:layout_height="match_parent">

    <Button
        android:id="@+id/btn1"
        android:layout_width="0dp"
        android:layout_height="wrap_content"
        android:layout_weight="1"
        android:layout_gravity="bottom"
        android:text="1" />

    <Button
        android:id="@+id/btn2"
        android:layout_width="0dp"
        android:layout_height="wrap_content"
        android:layout_weight="1"
        android:text="2" />
</LinearLayout>
```

**Anidamiento**

La organización de las vistas hijas dentro de un `LinearLayout` es bastante sencilla, pero tiene el inconveniente de que en *layouts* complejos habitualmente será necesario anidar `LinearLayout` dentro de otros, lo que es poco eficiente a la hora de calcular las medidas de las vistas hijas y pintar la interfaz de usuario. Por ejemplo:

**LinearLayout anidados**

```xml
<LinearLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:id="@+id/flRoot"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="vertical">

    <Button
        android:id="@+id/btn1"
        android:layout_width="match_parent"
        android:layout_height="0dp"
        android:layout_weight="1"
        android:text="1" />

    <LinearLayout
        android:id="@+id/llButtons"
        android:layout_width="match_parent"
        android:layout_height="wrap_content">

        <Button
            android:id="@+id/btn2"
            android:layout_width="0dp"
            android:layout_height="wrap_content"
            android:layout_weight="1"
            android:text="2" />

        <Button
            android:id="@+id/btn3"
            android:layout_width="0dp"
            android:layout_height="wrap_content"
            android:layout_weight="1"
            android:text="3" />

        <Button
            android:id="@+id/btn4"
            android:layout_width="0dp"
            android:layout_height="wrap_content"
            android:layout_weight="1"
            android:text="4" />
    </LinearLayout>
</LinearLayout>
```

Una de las grandes limitaciones que presenta `LinearLayout` es que no permite situar una vista hija en relación con una vista hermana.

Por estos motivos, cuando tengamos interfaces de usuario complejas se recomienda el uso de la vista `ConstraintLayout`, que estudiaremos dentro de poco.

---

## Esquema resumen de conceptos clave

| Concepto | Sintaxis | Idea clave |
| --- | --- | --- |
| `ViewGroup` | `FrameLayout` · `LinearLayout` · `NestedScrollView`… | Es una `View` que puede contener otras vistas. |
| `FrameLayout` | `android:layout_gravity="top\|center"` | Apila las hijas desde la esquina superior izquierda; la última se pinta encima. |
| Alineación en `FrameLayout` | `top` · `center_vertical` · `bottom` + `start` · `center_horizontal` · `end` · `center` | Vertical y horizontal se combinan con `\|`. |
| `android:gravity` vs `layout_gravity` | `android:gravity` (contenido) · `android:layout_gravity` (vista hija) | No confundirlos. |
| `NestedScrollView` | `android:fillViewport="true"` | Contenedor con barra de desplazamiento que puede anidarse en otra vista con *scroll*. |
| *Scroll* por código | `smoothScrollTo(x, y)` | `ScrollView` está obsoleto. |
| `LinearLayout` | `android:orientation="horizontal\|vertical"` | Coloca las hijas en fila (`horizontal`, por defecto) o columna (`vertical`). |
| Peso | `android:layout_weight="1"` (+ `0dp`) | Reparte el espacio sobrante en proporción al peso. |
| Alineación en `LinearLayout` | `android:layout_gravity` | Vertical siempre arriba; horizontal siempre a la izquierda en el eje principal. |
| Anidamiento | `LinearLayout` dentro de `LinearLayout` | Poco eficiente en *layouts* complejos; para eso, `ConstraintLayout`. |

## Relaciones

- Tema anterior: [[08 - Gestión de la entrada de texto]]
- [[04 - Vistas básicas I]] — `View`, `ViewGroup` y las primeras vistas.
- [[05 - Vistas básicas II]] y [[06 - Vistas básicas III]] — más vistas que se colocan dentro de estos contenedores.
- [[07 - Mensajes emergentes]] — `Toast`, `Snackbar` y diálogos, que aparecen sobre el *layout*.
- Índice: [[DAM/Programacion_Multimedia_y_Dispositivos_Moviles/Indice|Índice de PMDM]]

## Para repasar

- [ ] Explicar qué es un `ViewGroup`.
- [ ] Situar vistas hijas en un `FrameLayout` con `android:layout_gravity`.
- [ ] Diferenciar `android:gravity` de `android:layout_gravity`.
- [ ] Decidir cuándo usar un `NestedScrollView` y qué hace `android:fillViewport`.
- [ ] Repartir el espacio de un `LinearLayout` con `android:layout_weight`.
- [ ] Alinear vistas hijas en un `LinearLayout` según su orientación.
- [ ] Explicar por qué se recomienda `ConstraintLayout` en *layouts* complejos.
