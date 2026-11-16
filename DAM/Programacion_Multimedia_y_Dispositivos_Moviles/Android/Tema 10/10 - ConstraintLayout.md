---
asignatura: Optativa
tema: 10
tipo: tema
estado: completo
fecha: 2026-11-04
tags:
  - DAM/tema
  - DAM/optativa/android-constraintlayout
---

# 10 · ConstraintLayout

> [!info] Asignatura
> **Optativa** · [[DAM/Programacion_Multimedia_y_Dispositivos_Moviles/Indice|temario en Programación Multimedia y Dispositivos Móviles]] · Tema 10 · Android (vistas)
> Tema anterior: [[09 - ViewGroups básicos]]

> [!info] Material de referencia
> [ConstraintLayout](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/244507/mod_resource/content/1/a10%20-%20ConstraintLayout/)

## Índice del tema

- [[#1. Intro]]
- [[#2. Restricciones]]
- [[#3. Alinear el lado de una vista respecto a su padre ConstraintLayout]]
- [[#4. Posicionamiento de una vista respecto a otras vistas hermanas]]
- [[#5. Alineación con otra vista hermana]]
- [[#6. Alineación del texto de dos vistas hermanas]]
- [[#7. Márgenes]]
- [[#8. Tendencia a un lado (bias)]]
- [[#9. Tamaño de las vistas hijas]]
- [[#10. Chains]]
- [[#11. Tamaño proporcional]]
- [[#12. Alineación con una línea guía (guideline)]]
- [[#13. Barriers]]

---

## 1. Intro

`ConstraintLayout` es un tipo de `ViewGroup` que nos permite crear *layouts* complejos sin tener que anidar unas vistas dentro de otras. Podríamos decir que se trata de un contenedor `RelativeLayout` mejorado, ya que se establecen relaciones entre vistas, pero ofreciendo una flexibilidad aún mayor.

Además, el editor de *layouts* de Android Studio ha sido totalmente rediseñado para hacernos más sencillo el diseño de nuestra interfaz de usuario haciendo uso de `ConstraintLayout`, permitiendo establecer visualmente las relaciones entre las vistas.

Para poder usar `ConstraintLayout` es necesario que agreguemos la siguiente dependencia al archivo `build.gradle.kts` de nuestro módulo:

**`app/build.gradle.kts`**

```kotlin
dependencies {
    // ...
    implementation("androidx.constraintlayout:constraintlayout:X.X.X")
}
```

Al estar contenido en una librería aparte, para incluir un `ConstraintLayout` en nuestra especificación de interfaz de usuario deberemos usar el nombre completo de la clase:

**Uso de ConstraintLayout en layout**

```xml
<androidx.constraintlayout.widget.ConstraintLayout>
    <!-- ... -->
</androidx.constraintlayout.widget.ConstraintLayout>
```

> [!tip] Sugerencia
> `ConstraintLayout` es el `ViewGroup` con mayor funcionalidad de entre los existentes, por lo que en el caso de *layouts* complejos se recomienda encarecidamente su uso. Sin embargo, si el *layout* es muy sencillo y podemos usar alguno de los anteriores, se recomienda no sobrecargar al sistema usando `ConstraintLayout`, que realiza muchos más cálculos para posicionar sus hijos.

---

## 2. Restricciones

En el editor de *layout*, cuando soltamos una vista dentro de un `ConstraintLayout`, esta se mantiene en la posición en la que se ha soltado, simplemente por facilitarnos la tarea de diseño, pero dicha posición **no** corresponde con la posición real que ocupará la vista en el *layout* real, que será determinada por el `ConstraintLayout` dependiendo de las restricciones de la vista. De hecho, si no establecemos ninguna restricción para una vista hija de un `ConstraintLayout`, en tiempo de ejecución la vista se posicionará en la posición `[0, 0]`.

Al seleccionarla, la vista mostrará (además de unos cuadrados en las esquinas) unos círculos en el centro de cada lado de su caja. Estos círculos nos permitirán establecer restricciones para la vista origen con tan solo pulsar uno de ellos y, sin soltar, arrastrar hacia un determinado punto de anclaje, que determina la vista destinataria de la restricción y que puede ser:

- Un lado de otra vista.
- Un lado del `ConstraintLayout`.
- Una guía de diseño invisible.

Al soltar, se establece la restricción, dejando un determinado margen por defecto entre las dos vistas.

> [!note]- 🖼️ Imagen: Restricción a un lado
> En los apuntes del aula hay aquí una imagen; solo se ve con la sesión iniciada: [abrir imagen](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/244507/mod_resource/content/1/files/constraintlayout1.png)

Para eliminar una restricción, seleccione la vista y pulse sobre el círculo correspondiente a la restricción. Si desea eliminar todas las restricciones de una vista, puede pulsar sobre el icono que muestra un aspa.

Si se añaden restricciones a ambos lados opuestos de una vista, las líneas de las restricciones aparecen dentadas, para indicar que fuerzas opuestas «tiran» de la vista. Si el tamaño de la vista es fijo o `wrap_content`, entonces, por defecto, se centrará en relación con las restricciones opuestas. Si no queremos que aparezca centrada, podemos usar el parámetro de inclinación (*constraint bias*), como veremos más adelante. Si el tamaño de la vista se ha especificado como `match_constraints`, entonces se estira para alinearse con las vistas destinatarias de ambas restricciones.

> [!note]- 🖼️ Imagen: Restricciones en lados opuestos
> En los apuntes del aula hay aquí una imagen; solo se ve con la sesión iniciada: [abrir imagen](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/244507/mod_resource/content/1/files/constraintlayout2.png)

---

## 3. Alinear el lado de una vista respecto a su padre ConstraintLayout

Podemos hacer que un lado de una vista se alinee con un lado de su vista padre `ConstraintLayout`. Para representar la vista padre se usa el valor especial `parent`.

> [!note]- 🖼️ Imagen: Alineación respecto al padre
> En los apuntes del aula hay aquí una imagen; solo se ve con la sesión iniciada: [abrir imagen](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/244507/mod_resource/content/1/files/parentconstraint2x.png)

El atributo correspondiente será alguno de los siguientes, dependiendo del lado que corresponda:

- `app:layout_constraintLeft_toLeftOf="parent"`
- `app:layout_constraintRight_toRightOf="parent"`
- `app:layout_constraintTop_toTopOf="parent"`
- `app:layout_constraintBottom_toBottomOf="parent"`

---

## 4. Posicionamiento de una vista respecto a otras vistas hermanas

Podemos hacer que el posicionamiento de una vista dependa de la posición de otras vistas hermanas.

> [!note]- 🖼️ Imagen: Posicionamiento de una vista respecto a la posición de otras
> En los apuntes del aula hay aquí una imagen; solo se ve con la sesión iniciada: [abrir imagen](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/244507/mod_resource/content/1/files/positionconstraint2x.png)

En el ejemplo anterior la vista C se posicionará debajo de la vista A, y la vista B se posicionará a la derecha de la vista A.

Se usarán los siguientes atributos:

- `app:layout_constraintLeft_toRightOf="idVistaA"`: indica que la vista está a la derecha de la vista A.
- `app:layout_constraintRight_toLeftOf="idVistaA"`: indica que la vista está a la izquierda de la vista A.
- `app:layout_constraintTop_toBottomOf="idVistaA"`: indica que la vista está debajo de la vista A.
- `app:layout_constraintBottom_toTopOf="idVistaA"`: indica que la vista está encima de la vista A.

---

## 5. Alineación con otra vista hermana

Para alinear la vista B con la vista A crearemos una restricción desde un lado de la vista B hasta el mismo lado de la vista A.

> [!note]- 🖼️ Imagen: Alineación de una vista respecto a otra vista hermana
> En los apuntes del aula hay aquí una imagen; solo se ve con la sesión iniciada: [abrir imagen](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/244507/mod_resource/content/1/files/alignmentconstraint2x.png)

Se usarán los siguientes atributos:

- `app:layout_constraintLeft_toLeftOf="idVistaA"`: alinea el lado izquierdo de la vista con el lado izquierdo de la vista A.
- `app:layout_constraintRight_toRightOf="idVistaA"`: alinea el lado derecho de la vista con el lado derecho de la vista A.
- `app:layout_constraintTop_toTopOf="idVistaA"`: alinea el lado superior de la vista con el lado superior de la vista A.
- `app:layout_constraintBottom_toBottomOf="idVistaA"`: alinea el lado inferior de la vista con el lado inferior de la vista A.

Si quiere alinear las vistas al centro, cree restricciones de alineación en ambos lados opuestos:

- A la vez `app:layout_constraintLeft_toLeftOf="idVistaA"` y `app:layout_constraintRight_toRightOf="idVistaA"`: para alinear una vista con el centro horizontal de la vista A.
- A la vez `app:layout_constraintTop_toTopOf="idVistaA"` y `app:layout_constraintBottom_toBottomOf="idVistaA"`: para alinear una vista con el centro vertical de la vista A.

Si quiere que una vista aparezca centrada respecto a un determinado lado de otra vista, cree restricciones desde ambos lados opuestos al lado correspondiente de la vista de referencia:

- A la vez `app:layout_constraintLeft_toLeftOf="idVistaA"` y `app:layout_constraintRight_toLeftOf="idVistaA"`: para alinear el centro horizontal de una vista respecto al lado izquierdo de la vista A.
- A la vez `app:layout_constraintLeft_toRightOf="idVistaA"` y `app:layout_constraintRight_toRightOf="idVistaA"`: para alinear el centro horizontal de una vista respecto al lado derecho de la vista A.
- A la vez `app:layout_constraintTop_toTopOf="idVistaA"` y `app:layout_constraintBottom_toTopOf="idVistaA"`: para alinear el centro vertical de una vista respecto al lado superior de la vista A.
- A la vez `app:layout_constraintTop_toBottomOf="idVistaA"` y `app:layout_constraintBottom_toBottomOf="idVistaA"`: para alinear el centro vertical de una vista respecto al lado inferior de la vista A.

También es posible establecer un determinado *offset* (desplazamiento) desde la alineación, simplemente arrastrando la vista alineada, lo que creará internamente un determinado margen.

> [!note]- 🖼️ Imagen: Alineación de una vista respecto a otra vista hermana con offset
> En los apuntes del aula hay aquí una imagen; solo se ve con la sesión iniciada: [abrir imagen](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/244507/mod_resource/content/1/files/alignmentconstraintoffset2x.png)

---

## 6. Alineación del texto de dos vistas hermanas

Para crear la restricción, seleccione la vista B y pulse sobre su botón «ab» ([icono](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/244507/mod_resource/content/1/files/layouteditoractionbaseline.png)). Entonces pulse sobre el óvalo interior de la vista y arrástrelo sobre la *baseline* de la vista A.

> [!note]- 🖼️ Imagen: Alineación del texto de dos vistas hermanas
> En los apuntes del aula hay aquí una imagen; solo se ve con la sesión iniciada: [abrir imagen](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/244507/mod_resource/content/1/files/baselineconstraint2x.png)

Así, para alinear el texto de una vista respecto al texto de otra vista A se usará el atributo:

- `app:layout_constraintBaseline_toBaselineOf="idVistaA"`

---

## 7. Márgenes

Si establecemos márgenes en una vista, estos serán tenidos en cuenta a la hora de posicionarla atendiendo a las restricciones que hayamos establecido para ella, dejando el margen correspondiente. Para ello se usarán los atributos habituales para el margen: `android:layout_marginStart`, `android:layout_marginEnd`, `android:layout_marginLeft`, `android:layout_marginTop`, `android:layout_marginRight` y `android:layout_marginBottom`, que **no** pueden tomar valores negativos.

---

## 8. Tendencia a un lado (bias)

Como hemos comentado anteriormente, si se añaden restricciones a ambos lados opuestos de una vista, las líneas de las restricciones aparecen dentadas, para indicar que fuerzas opuestas «tiran» de la vista. Si el tamaño de la vista es fijo o `wrap_content`, la vista se centrará en relación con las restricciones opuestas, dado que por defecto su «tendencia» (*bias*) es del 50 %.

> [!note]- 🖼️ Imagen: Centrado por defecto (bias al 50 %)
> En los apuntes del aula hay aquí una imagen; solo se ve con la sesión iniciada: [abrir imagen](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/244507/mod_resource/content/1/files/centeringpositioning.png)

Sin embargo, podemos hacer que la vista no se posicione centrada, sino que «tienda» más hacia una de las restricciones, posicionándose más cerca de la vista correspondiente. Para ello podemos simplemente arrastrar la vista en el editor hacia el lado deseado o ajustar el valor en el *slider* del panel de propiedades.

> [!note]- 🖼️ Imagen: Ajuste de la tendencia (bias)
> En los apuntes del aula hay aquí una imagen; solo se ve con la sesión iniciada: [abrir imagen](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/244507/mod_resource/content/1/files/bias.png)

Así, un valor menor del 50 % hará que tienda más hacia la izquierda (o arriba) y un valor mayor del 50 % hará que tienda más hacia la derecha (o abajo).

> [!note]- 🖼️ Imagen: Con tendencia hacia la restricción izquierda
> En los apuntes del aula hay aquí una imagen; solo se ve con la sesión iniciada: [abrir imagen](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/244507/mod_resource/content/1/files/centeringpositioningbias.png)

En realidad estaremos estableciendo el valor de las siguientes propiedades, cuyo valor se expresa en tanto por uno (`[0-1]`):

- `app:layout_constraintHorizontal_bias`: indica la tendencia horizontal. Un valor < 0.5 hará que tienda a la izquierda y uno > 0.5 que tienda a la derecha.
- `app:layout_constraintVertical_bias`: indica la tendencia vertical. Un valor < 0.5 hará que tienda hacia arriba y uno > 0.5 que tienda hacia abajo.

---

## 9. Tamaño de las vistas hijas

El editor de *layouts* de Android Studio nos proporciona dentro del panel de propiedades los controles necesarios para cambiar, entre otros aspectos, el tamaño de la vista seleccionada. La apariencia del panel es la siguiente:

> [!note]- 🖼️ Imagen: Panel de propiedades
> En los apuntes del aula hay aquí una imagen; solo se ve con la sesión iniciada: [abrir imagen](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/244507/mod_resource/content/1/files/layouteditorproperties.png)

donde:

- El **1** indica el selector de ratio de tamaño para la vista.
- El **2** permite eliminar la restricción correspondiente.
- El **3** permite cambiar el modo de tamaño de la propiedad correspondiente.
- El **4** permite cambiar el margen correspondiente.
- El **5** permite cambiar la tendencia (*bias*) correspondiente.

Una vista hija de un `ConstraintLayout` puede tomar como valor para la anchura (`layout_width`) y la altura (`layout_height`) uno de los siguientes:

- Un **tamaño fijo** (expresado en `dp`). Representado en el panel mediante el [icono de tamaño fijo](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/244507/mod_resource/content/1/files/layoutwidthfixed.png).
- El valor **`wrap_content`**. Representado en el panel mediante el [icono de `wrap_content`](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/244507/mod_resource/content/1/files/layoutwidthwrap.png). Por defecto, si asignamos este valor, no se tendrán en cuenta las restricciones establecidas y el tamaño de la vista será el necesario para envolver su contenido. Si queremos forzar que se tomen en consideración dichas restricciones tendremos que establecer la propiedad `app:layout_constrainedWidth="true"` o `app:layout_constrainedHeight="true"`, según el caso.
- El valor **`0dp`**, de manera que el tamaño de la vista será calculado según las restricciones. Representado en el panel mediante el [icono de `match_constraints`](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/244507/mod_resource/content/1/files/layoutwidthmatch.png). Debemos tener en cuenta que si para dicha dimensión (altura o anchura) solo se ha establecido una única restricción, la vista se expandirá hasta adecuarse a su contenido (similar a `wrap_content`).
- El valor **`match_parent`**, de manera que el tamaño de la vista corresponderá a todo el disponible en el padre, sin tener en cuenta las restricciones establecidas para el eje correspondiente.

---

## 10. Chains

Se considera que un grupo de vistas (dos o más) conforman una cadena (*chain*) cuando están vinculadas mediante restricciones que establecen una conexión bidireccional. Por ejemplo, en la siguiente imagen las vistas A y B conforman una cadena, dado que se han establecido las siguientes restricciones:

- B debe posicionarse a la derecha de A.
- A debe posicionarse a la izquierda de B.
- A debe alinearse con el lado izquierdo del contenedor.
- B debe alinearse con el lado derecho del contenedor.

> [!note]- 🖼️ Imagen: Chain
> En los apuntes del aula hay aquí una imagen; solo se ve con la sesión iniciada: [abrir imagen](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/244507/mod_resource/content/1/files/chains.png)

Las cadenas proporcionan a sus vistas integrantes un comportamiento conjunto respecto a un determinado eje, horizontal o vertical. Para el otro eje se pueden establecer restricciones individuales a cada vista, aunque esta pertenezca a una cadena.

El comportamiento de las cadenas es controlado por los atributos establecidos en el primer elemento de la cadena, conocido como la **cabecera de la cadena** (*head of the chain*), que corresponde al elemento situado más a la izquierda en el caso de cadenas horizontales y al situado más arriba en el caso de cadenas verticales. En la imagen anterior, la cabecera de la cadena corresponde a la vista A.

En dicho elemento cabecera de la cadena estableceremos el atributo `app:layout_constraintHorizontal_chainStyle` (o `app:layout_constraintVertical_chainStyle` si se trata de una cadena vertical) para indicar el estilo de la cadena. `ConstraintLayout` nos permite crear los siguientes estilos de cadena:

- ***Spread*** (distribuida): el espacio sobrante en el eje correspondiente, respetando el tamaño de las vistas y sus márgenes, se distribuye proporcionalmente como huecos a izquierda y derecha de las vistas. Es el comportamiento por defecto. Corresponde al valor `CHAIN_SPREAD` del atributo `app:layout_constraintHorizontal_chainStyle`.
- ***Spread inside*** (distribuida internamente): las vistas primera y última de la cadena se alinean con el respectivo lado del contenedor, y el espacio sobrante se distribuye proporcionalmente como huecos a izquierda y derecha del resto de vistas de la cadena. Corresponde al valor `CHAIN_SPREAD_INSIDE`.
- ***Weighted*** (ponderada): si establecemos que la cadena tenga un estilo *spread* o *spread inside*, podemos hacer que el espacio sobrante se le asigne como tamaño a determinadas vistas. Por defecto el espacio sobrante se repartirá proporcionalmente entre las vistas de la cadena para las que se haya establecido un tamaño de `0dp`, de manera que estas crezcan. Si queremos establecer un reparto con una proporción distinta, podemos usar el atributo `app:layout_constraintHorizontal_weight` (o `app:layout_constraintVertical_weight` en cadenas verticales) para asignar un mayor peso a una determinada vista (similar a cuando establecíamos `layout_weight` en un `LinearLayout`).
- ***Packed*** (empaquetada): el espacio sobrante, respetando el tamaño de las vistas y sus márgenes, se distribuye proporcionalmente como huecos a la izquierda de la primera vista y a la derecha de la última. Corresponde al valor `CHAIN_PACKED`. Si queremos que el reparto no sea proporcional, podemos establecer la tendencia de la cadena estableciendo en la vista cabecera el atributo `app:layout_constraintHorizontal_bias` (o `app:layout_constraintVertical_bias`).

Veamos los distintos estilos de cadenas en una imagen explicativa:

> [!note]- 🖼️ Imagen: Estilos de chains
> En los apuntes del aula hay aquí una imagen; solo se ve con la sesión iniciada: [abrir imagen](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/244507/mod_resource/content/1/files/chainsstyles.png)

Para crear una cadena de vistas en el editor, lo más fácil es seleccionar todas las vistas que la van a conformar, pulsar el botón derecho del ratón y elegir en el menú contextual la opción «Center Horizontally» (centrar horizontalmente) o «Center Vertically» (centrar verticalmente), dependiendo del eje que deseemos para la cadena.

Una vez creada la cadena, para cambiar su estilo podemos pulsar el pequeño botón que muestra un icono con un eslabón que aparece debajo de las vistas, para ir cambiando entre los estilos *spread*, *spread inside* y *packed*.

Cuando usemos cadenas no debemos olvidar además que:

- Una vista puede formar parte a la vez de una cadena horizontal y de otra cadena vertical.
- Los extremos de una cadena deben forzosamente tener una restricción en el mismo eje con respecto a algún otro elemento. En los ejemplos anteriores, respecto al propio contenedor.
- Las cadenas **no** establecen ningún posicionamiento a las vistas respecto al otro eje, por lo que deberemos establecer individualmente las restricciones adecuadas para dicho eje en las vistas que componen la cadena.

Debemos tener en cuenta que si usamos márgenes en elementos incluidos en una *chain*, dichos márgenes serán acumulativos. Por ejemplo, en una cadena horizontal, si un elemento define un margen derecho de `10dp` y el siguiente define un margen izquierdo de `5dp`, el margen entre ellos será de `15dp`.

Además, cada ítem junto con sus márgenes se considera de manera conjunta a la hora de calcular el espacio libre sobrante usado por la cadena para posicionar los ítems. El espacio libre sobrante no contendrá los márgenes.

---

## 11. Tamaño proporcional

También es posible establecer el tamaño de la vista en base a un determinado ratio o proporción, por ejemplo `16:9`. Para ello es necesario que al menos una de las dimensiones (altura o anchura) tenga el valor `0dp`. Si cumplimos esta condición, podemos habilitar la funcionalidad de ratio pulsando el selector de ratio (numerado en la imagen con 1) y estableciendo el valor de ratio en la casilla correspondiente.

Si ambas dimensiones tienen de tamaño `0dp`, al pulsar el selector de ratio podremos ir cambiando entre qué dimensión es calculada en base a la otra, que será mostrada en el panel mediante una línea continua.

La propiedad que establece este ratio es `app:layout_constraintDimensionRatio`, que como valor recibe la propiedad a calcular automáticamente y el ratio anchura:altura deseado. Veamos algunos ejemplos:

- `app:layout_constraintDimensionRatio="h,16:9"`: en este caso se calcula automáticamente la altura (`h`) en base a la anchura de la vista, aplicando un ratio de proporción de `16:9`.
- `app:layout_constraintDimensionRatio="w,1:1"`: en este caso se calcula automáticamente la anchura (`w`) en base a la altura de la vista, aplicando un ratio de proporción de `1:1`.

En el siguiente ejemplo la altura del `ImageView` se calcula mediante una proporción `16:9` respecto a la anchura que toma la vista atendiendo a sus restricciones:

**Vista con proporciones**

```xml
<androidx.constraintlayout.widget.ConstraintLayout
    android:id="@+id/clRoot"
    android:layout_width="match_parent"
    android:layout_height="match_parent">

    <ImageView
        android:id="@+id/imgAvatar"
        android:layout_width="0dp"
        android:layout_height="0dp"
        android:layout_marginEnd="0dp"
        android:layout_marginStart="0dp"
        android:layout_marginTop="0dp"
        android:contentDescription="@string/activity_main_imgAvatar"
        android:scaleType="centerCrop"
        app:layout_constraintDimensionRatio="h,16:9"
        app:layout_constraintEnd_toEndOf="parent"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintTop_toTopOf="parent"
        app:srcCompat="@drawable/photo" />
    <!-- ... -->
</androidx.constraintlayout.widget.ConstraintLayout>
```

---

## 12. Alineación con una línea guía (guideline)

En algunas ocasiones nos interesa establecer una línea guía que nos sirva simplemente de referencia para posicionar otras vistas. Android Studio nos permite crear líneas guía horizontales y verticales. Para ello pulsaremos el botón [icono de línea guía](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/244507/mod_resource/content/1/files/layouteditorguidelines.png) y seleccionaremos la orientación de la misma entre horizontal y vertical.

Como resultado, en nuestro *layout* se incluirá una vista `androidx.constraintlayout.widget.Guideline`. En el siguiente ejemplo se ve una línea guía vertical posicionada respecto al extremo izquierdo:

**Guideline**

```xml
<androidx.constraintlayout.widget.Guideline
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:id="@+id/guideline"
    android:orientation="vertical"
    app:layout_constraintGuide_begin="32dp" />
```

Como vemos, gracias al atributo `android:orientation` podemos indicar si la línea guía es horizontal o vertical.

Para posicionar la línea guía deberemos simplemente arrastrarla al lugar adecuado. En este sentido podemos posicionarla de tres maneras distintas:

- En **`dp` respecto al lado inicial** (izquierdo o superior): el valor del atributo `app:layout_constraintGuide_begin` corresponderá a la distancia en `dp` respecto al lado izquierdo, en el caso de las líneas guía verticales, o al lado superior, en el caso de líneas guía horizontales.
- En **`dp` respecto al lado final** (derecho o inferior): el valor del atributo `app:layout_constraintGuide_end` corresponderá a la distancia en `dp` respecto al lado derecho, en el caso de las líneas guía verticales, o al lado inferior, en el caso de líneas guía horizontales.
- En **`%` (tanto por uno) respecto al lado inicial**: el valor del atributo `app:layout_constraintGuide_percent` corresponderá a la distancia en tanto por 1 (de 0 a 1) respecto al lado izquierdo, en el caso de las líneas guía verticales, o al lado superior, en el caso de líneas guía horizontales.

Para cambiar el modo de posicionamiento pulse sobre el círculo que encabeza la línea guía en el editor.

Una vez creada la línea guía, puede alinear una vista con ella de la misma manera que si la alineara con cualquier otra vista, haciendo uso del `id` asignado a la línea guía.

> [!note]- 🖼️ Imagen: Alineación respecto a una línea guía
> En los apuntes del aula hay aquí una imagen; solo se ve con la sesión iniciada: [abrir imagen](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/244507/mod_resource/content/1/files/guidelineconstraint2x.png)

---

## 13. Barriers

Un *barrier* es una vista invisible que está relacionada con una serie de vistas que conforman una «barrera invisible» que puede ser usada para posicionar otras vistas. Una barrera se caracteriza por dos propiedades principales:

- `app:barrierDirection`: indica el lado en el que se crea la barrera (`start`, `end`, `top`, `bottom`). Por ejemplo: `app:barrierDirection="start"`.
- `app:constraint_referenced_ids`: lista de ids (separados por `,` y solo los nombres de los ids) de las vistas que conforman la barrera. Por ejemplo: `app:constraint_referenced_ids="btnAccept, lblName"`.

Las barreras son útiles, por ejemplo, cuando podemos tener problemas de posicionamiento atendiendo al tamaño del contenido textual en distintos idiomas.

Veamos un ejemplo:

**Barrier**

```xml
<androidx.constraintlayout.widget.Barrier
    android:id="@+id/barrier"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    app:barrierDirection="right"
    app:constraint_referenced_ids="button_example,text_view_status" />
```

> [!note]- 🖼️ Imagen: Barrier
> En los apuntes del aula hay aquí una imagen; solo se ve con la sesión iniciada: [abrir imagen](https://educacionadistancia.juntadeandalucia.es/centros/cadiz/pluginfile.php/244507/mod_resource/content/1/files/barrier.gif)

---

## Esquema resumen de conceptos clave

| Concepto | Sintaxis | Idea clave |
| --- | --- | --- |
| `ConstraintLayout` | `androidx.constraintlayout.widget.ConstraintLayout` | `ViewGroup` para *layouts* complejos sin anidar; editor visual de restricciones. |
| Dependencia | `implementation("androidx.constraintlayout:constraintlayout:X.X.X")` | En `app/build.gradle.kts`. |
| Restricción | Arrastrar un círculo a un punto de anclaje | Sin restricciones, la vista se coloca en `[0, 0]`. |
| Anclaje al padre | `app:layout_constraintLeft_toLeftOf="parent"` | Cualquier lado puede anclarse a un lado del contenedor. |
| Anclaje a una hermana | `app:layout_constraintTop_toBottomOf="idVistaA"` | `_toLeftOf` · `_toRightOf` · `_toTopOf` · `_toBottomOf`. |
| Alineación con hermana | `app:layout_constraintLeft_toLeftOf="idVistaA"` | Mismo lado en ambos extremos; con dos opuestas se centra. |
| Texto alineado | `app:layout_constraintBaseline_toBaselineOf="idVistaA"` | Alinea las *baselines* de dos vistas. |
| Márgenes | `android:layout_margin*` | Se tienen en cuenta al posicionar; nunca negativos. |
| Tendencia (*bias*) | `app:layout_constraintHorizontal_bias` (0-1) | Por defecto 0.5; < 0.5 tira a izquierda/arriba, > 0.5 a derecha/abajo. |
| Tamaño | Fijo (`dp`) · `wrap_content` · `0dp` (*match_constraints*) · `match_parent` | `0dp` calcula el tamaño según las restricciones. |
| `wrap_content` con restricciones | `app:layout_constrainedWidth/Height="true"` | Fuerza a respetar las restricciones aunque el tamaño sea `wrap_content`. |
| Chain | `app:layout_constraintHorizontal_chainStyle` | `CHAIN_SPREAD` (defecto) · `CHAIN_SPREAD_INSIDE` · `CHAIN_PACKED`; pesos con `..._weight`. |
| Tamaño proporcional | `app:layout_constraintDimensionRatio="h,16:9"` | Necesita al menos una dimensión en `0dp`. |
| Guideline | `androidx.constraintlayout.widget.Guideline` | `app:layout_constraintGuide_begin/end/percent`; `android:orientation`. |
| Barrier | `androidx.constraintlayout.widget.Barrier` | `app:barrierDirection` + `app:constraint_referenced_ids`. |

## Relaciones

- Tema anterior: [[09 - ViewGroups básicos]]
- [[04 - Vistas básicas I]] — `View`, `ViewGroup` y las primeras vistas.
- [[05 - Vistas básicas II]] y [[06 - Vistas básicas III]] — más vistas que se colocan dentro de estos contenedores.
- [[08 - Gestión de la entrada de texto]] — `EditText` y su alineación por *baseline*.
- Índice: [[DAM/Programacion_Multimedia_y_Dispositivos_Moviles/Indice|Índice de PMDM]]

## Para repasar

- [ ] Explicar en qué se diferencia `ConstraintLayout` de `LinearLayout`.
- [ ] Anclar un lado de una vista al `parent` y a una vista hermana.
- [ ] Centrar una vista con dos restricciones opuestas y ajustar su *bias*.
- [ ] Alinear los textos de dos vistas por *baseline*.
- [ ] Distinguir `wrap_content`, `0dp` y `match_parent`, y `layout_constrainedWidth/Height`.
- [ ] Crear una *chain* y cambiar entre `spread`, `spread inside` y `packed`.
- [ ] Fijar una proporción con `layout_constraintDimensionRatio`.
- [ ] Posicionar una vista con una `Guideline` y con una `Barrier`.
