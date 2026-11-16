---
asignatura: DI
tema: 1
tipo: tema
estado: completo
fecha: 2026-09-21
tags:
  - DAM/tema
  - DAM/di/planificacion-interfaces-graficas
---

# 1 · Planificación de interfaces gráficas

> [!info] Asignatura
> [[DAM/Desarrollo_de_Interfaces/Indice|Desarrollo de Interfaces]] · Tema 1 · completo
> Fuente: *Unidad 01. Planificación de interfaces gráficas* — Sergi García (actualizado en septiembre de 2025), licencia CC BY-NC-SA.

## Índice del tema

- [[#1. Introducción y contexto profesional]] ✅
	- [[#1.1 Características clave de las interfaces gráficas]] ✅
	- [[#1.2 El papel del diseñador de interfaces]] ✅
	- [[#1.3 Colaboración con equipos de desarrollo, UX y cliente]] ✅
	- [[#1.4 Objetivos de una interfaz gráfica]] ✅
- [[#2. Tipos de interfaces gráficas]] ✅
	- [[#2.1 Interfaces de escritorio (Windows, MacOS, Linux)]] ✅
	- [[#2.2 Interfaces móviles (Android, iOS)]] ✅
	- [[#2.3 Interfaces híbridas (app multiplataforma)]] ✅
	- [[#2.4 Realidad Aumentada (AR) y Realidad Virtual (VR)]] ✅
	- [[#2.5 Interfaces gestuales (Kinect, sensores)]] ✅
	- [[#2.6 Interfaces por voz (asistentes personales)]] ✅
	- [[#2.7 Resumen de los distintos tipos de interfaces]] ✅
- [[#3. Usabilidad y experiencia de usuario]] ✅
	- [[#3.1 Definición y principios de usabilidad]] ✅
	- [[#3.2 Diferencias entre usabilidad y experiencia de usuario (UX)]] ✅
	- [[#3.3 Métricas de evaluación]] ✅
	- [[#3.4 Heurísticas de usabilidad de Jakob Nielsen]] ✅
	- [[#3.5 Accesibilidad principios básicos]] ✅
- [[#4. Diseño visual y percepción]] ✅
	- [[#4.1 Teoría de la Gestalt aplicada al diseño]] ✅
	- [[#4.2 Colorimetría y representación del color]] ✅
	- [[#4.3 Tipografía y legibilidad]] ✅
	- [[#4.4 Composición y coherencia visual]] ✅
	- [[#4.5 Iconografía y semiótica visual]] ✅
- [[#5. Guías de estilo]] ✅
	- [[#5.1 ¿Qué es y para qué sirve una guía de estilo?]] ✅
	- [[#5.2 Elementos comunes en una guía de estilo]] ✅
	- [[#5.3 Ventajas de usar una guía de estilo]] ✅
	- [[#5.4 Ejemplos reales de guías de estilo]] ✅
- [[#6. Componentes y estructuras de una interfaz]] ✅
	- [[#6.1 Componentes típicos]] ✅
	- [[#6.2 Estructura de ventanas]] ✅
	- [[#6.3 Interfaces SDI vs MDI]] ✅
	- [[#6.4 Patrones de interacción]] ✅
- [[#7. Planificación del diseño de la interfaz]] ✅
	- [[#7.1 Investigación del usuario]] ✅
	- [[#7.2 Modelado conceptual]] ✅
	- [[#7.3 Flujos de navegación y diagramas]] ✅
	- [[#7.4 Mapa de pantallas o módulos]] ✅
	- [[#7.5 Wireframes (estructuras básicas)]] ✅
	- [[#7.6 Mockups (maquetas visuales detalladas)]] ✅
	- [[#7.7 Documentación del diseño]] ✅
- [[#8. Herramientas de diseño y prototipado (sin código)]] ✅
	- [[#8.1 Introducción a herramientas visuales]] ✅
	- [[#8.2 Comparativa básica funcionalidad y uso educativo]] ✅

---

## 1. Introducción y contexto profesional

Una **interfaz gráfica de usuario** (**GUI**, *Graphical User Interface*) es el espacio visual y funcional donde el usuario interactúa con un sistema informático, una aplicación o un dispositivo. Está formada por elementos visuales como ventanas, botones, menús, iconos, formularios, textos y otros componentes gráficos que permiten que el usuario controle y reciba información del sistema de manera sencilla, intuitiva y eficiente.

### 1.1 Características clave de las interfaces gráficas

- **Visual y táctil** (en pantallas táctiles).
- Basada en **metáforas visuales reconocibles** (carpetas, papeles, botones).
- **Interactiva**: responde a las acciones del usuario (clics, toques, gestos).
- Puede estar en **dispositivos diversos**: ordenadores, móviles, tablets, dispositivos inteligentes.

### 1.2 El papel del diseñador de interfaces

El diseñador de interfaces gráficas es el profesional encargado de crear estos espacios visuales donde los usuarios interactúan con la tecnología. Su trabajo permite que la experiencia sea:

| Cualidad | Qué significa |
| --- | --- |
| **Fácil de entender** | El usuario sabe qué hacer sin explicaciones complicadas. |
| **Eficiente** | Puede realizar sus tareas con el mínimo esfuerzo y tiempo. |
| **Atractiva** | El diseño es visualmente agradable y coherente. |
| **Accesible** | Puede usarla cualquier persona, independientemente de sus capacidades. |

**Funciones principales:**

- Investigar y comprender las necesidades y comportamientos de los usuarios.
- Diseñar estructuras, componentes y flujos de navegación.
- Elegir colores, tipografías, iconos y estilos que transmitan la identidad del producto y faciliten su uso.
- Elaborar prototipos, wireframes y mockups para mostrar la interfaz antes de desarrollarla.
- Colaborar con desarrolladores para asegurar que el diseño se implemente correctamente.
- Realizar pruebas y mejoras continuas basadas en el feedback de usuarios.

### 1.3 Colaboración con equipos de desarrollo, UX y cliente

El diseño de interfaces es un proceso **colaborativo** que involucra varios perfiles profesionales:

| Perfil | De qué se encarga |
| --- | --- |
| **Diseñadores UX** (Experiencia de Usuario) | Investigación del usuario, análisis de necesidades, arquitectura de la información y usabilidad general. |
| **Diseñadores UI** (Interfaz de Usuario) | Aspecto visual e interacción directa: diseño gráfico y planificación de componentes. |
| **Desarrolladores front-end** | Programan la interfaz en código, implementando los diseños con tecnologías web, móviles o de escritorio. |
| **Clientes y usuarios finales** | Proveen los requisitos y expectativas, y validan que el producto cumpla sus objetivos. |

> [!tip] Idea clave
> El diseñador de interfaces actúa como **puente** entre estas partes: traduce las necesidades del usuario y del cliente en un diseño visual y funcional que los desarrolladores puedan construir.

### 1.4 Objetivos de una interfaz gráfica

Una interfaz gráfica eficaz debe cumplir **tres objetivos fundamentales**:

**1. Facilitar la interacción**

- Permitir que el usuario realice sus tareas sin confusión ni esfuerzo excesivo.
- Ofrecer una navegación clara y componentes reconocibles.
- Proveer feedback inmediato a las acciones del usuario para que se sienta en control.

**2. Transmitir información**

- Mostrar datos, estados o mensajes de forma comprensible y visualmente organizada.
- Priorizar la información importante para evitar saturar al usuario.
- Usar códigos visuales (colores, iconos, tipografía) que ayuden a interpretar el contenido.

**3. Generar confianza**

- Que el usuario perciba la interfaz como profesional, fiable y segura.
- Mantener coherencia visual que refuerce la identidad del producto o marca.
- Evitar errores y ofrecer ayudas o mensajes claros cuando algo no funcione.

---

## 2. Tipos de interfaces gráficas

Las interfaces gráficas de usuario pueden clasificarse según el **tipo de dispositivo** o la **tecnología** con la que se interactúa. Cada tipo tiene características propias, retos específicos y usos comunes. Es importante conocer estas diferencias para planificar y diseñar interfaces adecuadas y efectivas.

### 2.1 Interfaces de escritorio (Windows, MacOS, Linux)

Son las más clásicas y tradicionales, diseñadas para ordenadores personales y estaciones de trabajo.

**Características principales:**

- Uso con teclado y ratón.
- Ventanas múltiples, menús desplegables, barras de herramientas.
- Suelen permitir gran cantidad de información y funcionalidades en pantalla.
- Espacios amplios para elementos visuales.

**Sistemas operativos comunes:**

- **Windows**: dominante en entornos empresariales y domésticos.
- **MacOS**: usado en equipos Apple, reconocido por su diseño cuidado.
- **Linux**: popular en entornos técnicos y desarrolladores, con interfaces variadas (GNOME, KDE, etc.).

### 2.2 Interfaces móviles (Android, iOS)

Diseñadas para dispositivos con pantalla táctil, como smartphones y tablets.

**Características principales:**

- Interacción táctil: toques, deslizamientos, pellizcos.
- Espacios limitados, necesidad de simplificar la interfaz.
- Uso frecuente en movimiento y con una sola mano.
- Interfaces orientadas a gestos, accesos rápidos y notificaciones.

**Sistemas operativos principales:**

- **Android**: sistema abierto y altamente personalizable.
- **iOS**: sistema cerrado, enfocado en una experiencia uniforme y controlada.

### 2.3 Interfaces híbridas (app multiplataforma)

Son aplicaciones que funcionan en varios tipos de dispositivos con **una sola base de código**.

- Se adaptan automáticamente a pantallas grandes y pequeñas.
- Permiten un desarrollo más rápido y económico.
- Usan tecnologías como React Native, Flutter, Ionic, Quasar o Kotlin Multiplatform.

> [!warning] Desafío
> Lograr buen rendimiento y experiencia nativa en cada plataforma.

### 2.4 Realidad Aumentada (AR) y Realidad Virtual (VR)

Interfaces que integran o crean entornos digitales para aumentar o sustituir la realidad.

| | Realidad Aumentada (AR) | Realidad Virtual (VR) |
| --- | --- | --- |
| **Qué hace** | Superpone información digital sobre la imagen del mundo real. | Sumerge al usuario en un entorno completamente digital. |
| **Con qué** | Smartphones, gafas. | Gafas o cascos especiales. |
| **Ejemplos** | Juegos como Pokémon Go, aplicaciones de navegación o diseño. | Videojuegos, formación, simulación. |

**Características comunes:**

- Interfaces 3D, inmersivas.
- Requieren sensores de movimiento, cámaras o mandos.

> [!warning] Desafíos
> Evitar mareos y diseñar interacciones intuitivas en 3D.

### 2.5 Interfaces gestuales (Kinect, sensores)

Permiten controlar dispositivos mediante movimientos del cuerpo o gestos con las manos.

**Ejemplos:**

- **Kinect**: sensor de Microsoft para videoconsolas que detecta movimientos.
- Cámaras y sensores en dispositivos para reconocer gestos.
- Aplicaciones en juegos, presentaciones, control sin contacto.

**Características:**

- Eliminan la necesidad de dispositivos físicos (ratón, teclado).
- Interacción natural, pero pueden ser menos precisas.
- Requieren un diseño claro de gestos para evitar confusión.

### 2.6 Interfaces por voz (asistentes personales)

Interacción mediante comandos y respuestas habladas.

**Ejemplos:**

- Siri (Apple), Alexa (Amazon), Google Assistant.
- Se usan en smartphones, altavoces inteligentes, coches, etc.

**Características:**

- Permiten controlar dispositivos sin usar las manos.
- Ideales para multitarea o accesibilidad.

> [!warning] Desafíos
> Reconocimiento de voz preciso, interpretación del lenguaje natural y respuesta contextual.

### 2.7 Resumen de los distintos tipos de interfaces

| Tipo de interfaz | Dispositivo típico | Interacción principal | Retos principales |
| --- | --- | --- | --- |
| Escritorio | PC, portátil | Ratón y teclado | Complejidad, multitarea |
| Móvil | Smartphone, tablet | Táctil | Espacio reducido, gestos |
| Híbrida | Móviles y escritorio | Táctil y ratón | Adaptación multi-dispositivo |
| AR / VR | Gafas, smartphones | Movimiento, visual 3D | Inmersión, ergonomía, mareos |
| Gestual | Sensores, cámaras | Movimientos corporales | Precisión, aprendizaje de gestos |
| Voz | Altavoces, smartphones | Comandos de voz | Reconocimiento, contexto, ruido |

---

## 3. Usabilidad y experiencia de usuario

### 3.1 Definición y principios de usabilidad

> [!definition] Usabilidad
> Facilidad con la que un usuario puede **aprender a usar** un sistema, **completar sus tareas** y hacerlo de forma **satisfactoria y eficiente**.

Es un aspecto fundamental del diseño de interfaces que garantiza que el producto sea accesible y efectivo para sus usuarios.

**Principios básicos de usabilidad:**

| Principio | Qué exige |
| --- | --- |
| **Facilidad de aprendizaje** | Los usuarios nuevos deben poder entender rápidamente cómo usar la interfaz. |
| **Eficiencia de uso** | Los usuarios frecuentes deben poder realizar sus tareas de forma rápida y sin obstáculos. |
| **Memorabilidad** | Los usuarios que vuelven después de un tiempo sin usar la interfaz deben poder retomarla sin problemas. |
| **Tasa de errores baja** | La interfaz debe minimizar los errores del usuario y permitir su recuperación fácil. |
| **Satisfacción** | La experiencia debe ser agradable y cumplir con las expectativas. |

### 3.2 Diferencias entre usabilidad y experiencia de usuario (UX)

Aunque están relacionadas, usabilidad y experiencia de usuario (UX) **no son lo mismo**:

- La **usabilidad** se centra en cómo de fácil y eficiente es usar un producto.
- La **experiencia de usuario (UX)** es más amplia e incluye todas las percepciones, emociones y reacciones del usuario **antes, durante y después** de usar el producto. Incluye la usabilidad, pero también diseño emocional, accesibilidad, estética, rendimiento y contexto de uso.

> [!tip] Idea clave
> La usabilidad es una parte importante, pero no la única, de una buena experiencia de usuario: **usabilidad ⊂ UX**.

### 3.3 Métricas de evaluación

Para medir la usabilidad de una interfaz se usan varias métricas. Las más utilizadas son:

| Métrica | Qué mide | Ejemplo / herramientas |
| --- | --- | --- |
| **Eficacia** | El porcentaje de éxito con que los usuarios completan las tareas propuestas. | Si 8 de 10 usuarios logran realizar una acción, la eficacia es del 80 %. |
| **Eficiencia** | El tiempo y los recursos (clics, pasos) que los usuarios necesitan para completar tareas. | Cuanto menos tiempo y menos pasos, mayor eficiencia. |
| **Satisfacción del usuario** | La percepción y opinión del usuario sobre la interfaz, con escalas y cuestionarios. | Cuestionarios **SUS** (*System Usability Scale*), encuestas con preguntas tipo **Likert** (de «muy de acuerdo» a «muy en desacuerdo»). |

### 3.4 Heurísticas de usabilidad de Jakob Nielsen

Jakob Nielsen definió **10 reglas heurísticas** para evaluar y diseñar interfaces usables:

1. **Visibilidad del estado del sistema**: el usuario debe saber en todo momento qué está pasando.
2. **Correspondencia entre el sistema y el mundo real**: usar lenguaje y conceptos familiares para el usuario.
3. **Control y libertad del usuario**: permitir deshacer y rehacer acciones fácilmente.
4. **Consistencia y estándares**: la interfaz debe ser coherente y seguir convenciones.
5. **Prevención de errores**: diseñar para evitar que el usuario cometa errores.
6. **Reconocer antes que recordar**: facilitar el reconocimiento de opciones y elementos, no depender de la memoria.
7. **Flexibilidad y eficiencia**: permitir atajos para usuarios avanzados.
8. **Estética y diseño minimalista**: evitar la sobrecarga de información.
9. **Ayudar a reconocer, diagnosticar y recuperarse de errores**: mensajes claros y comprensibles.
10. **Ayuda y documentación**: ofrecer ayuda accesible aunque el sistema sea fácil de usar.

### 3.5 Accesibilidad principios básicos

La accesibilidad es un componente esencial para que **cualquier usuario**, incluidas las personas con discapacidades, pueda usar la interfaz. Hay multitud de elementos que tener en cuenta para hacer una aplicación más accesible; estos son algunos de los principios más importantes:

| Principio | En qué consiste |
| --- | --- |
| **Contraste adecuado** | Colores que permitan distinguir texto y elementos visuales, importante para personas con dificultades visuales. |
| **Navegación clara** | Que sea posible navegar usando el teclado o lectores de pantalla. |
| **Diseño inclusivo** | Evitar depender únicamente del color para transmitir información. |
| **Tamaño de fuente legible** | Textos suficientemente grandes y con tipografías claras. |
| **Compatibilidad con tecnologías asistivas** | Interfaces que funcionen con lectores de pantalla, ampliadores de pantalla, etc. |

> [!warning] No dependas solo del color
> El rojo para indicar un error debe ir acompañado de un icono o de un texto.

---

## 4. Diseño visual y percepción

### 4.1 Teoría de la Gestalt aplicada al diseño

La **Teoría de la Gestalt** proviene de la psicología y explica cómo percibimos patrones y estructuras visuales. En diseño se utiliza para crear interfaces que el usuario pueda entender de forma rápida y natural, gracias a la forma en que organizamos los elementos.

| Principio | Cómo lo percibimos |
| --- | --- |
| **Proximidad** | Los elementos cercanos se perciben como relacionados. |
| **Semejanza** | Los elementos similares en forma, color o tamaño se agrupan visualmente. |
| **Continuidad** | La mente tiende a seguir líneas y patrones continuos. |
| **Figura-fondo** | Distinguimos un objeto (figura) de su fondo para enfocar la atención. |
| **Cierre** | La mente completa formas incompletas para crear figuras completas. |
| **Simetría** | Los elementos simétricos se perciben como parte de un mismo grupo o como visualmente agradables. |

Estos principios ayudan a organizar contenido, menús, botones y otros elementos para mejorar la comprensión y la usabilidad.

### 4.2 Colorimetría y representación del color

El color es una herramienta poderosa en el diseño visual. Su correcta aplicación mejora la comunicación y la experiencia del usuario.

**Modelos de color más comunes:**

| Modelo | Qué es | Uso |
| --- | --- | --- |
| **RGB** (*Red, Green, Blue*) | Modelo aditivo: combina luz roja, verde y azul para crear colores. | Pantallas. |
| **HSL** (*Hue, Saturation, Lightness*) | Describe el color en términos de tono, saturación y luminosidad. | Seleccionar colores armónicos. |
| **HEX** | Código hexadecimal que representa colores en formatos digitales. | Diseño web y desarrollo. |

**Psicología del color**

Cada color puede transmitir diferentes emociones y significados:

| Color | Transmite |
| --- | --- |
| Rojo | Energía, urgencia, alerta. |
| Azul | Confianza, calma, profesionalismo. |
| Verde | Naturaleza, crecimiento, seguridad. |
| Amarillo | Atención, optimismo, advertencia. |

El diseño debe considerar estos aspectos para alinear la interfaz con el mensaje y el público objetivo.

**Contraste, armonía y accesibilidad visual**

- **Contraste**: importante para que el texto y los elementos sean legibles y destacables, especialmente para personas con dificultades visuales.
- **Armonía**: combinación de colores que resultan agradables y coherentes.
- **Accesibilidad**: garantizar que las combinaciones de color funcionen para usuarios con daltonismo u otras discapacidades visuales.

### 4.3 Tipografía y legibilidad

La tipografía es mucho más que elegir una fuente «bonita». Es una herramienta de comunicación esencial que:

- **Transmite emociones y tono**: una tipografía puede hacer que un mensaje se sienta serio, divertido, elegante o tecnológico antes de que la gente termine de leerlo.
- **Mejora (o empeora) la legibilidad**: la elección correcta permite leer durante mucho tiempo sin fatigarse. La incorrecta cansa la vista y hace que el lector abandone el contenido.
- **Establece jerarquía y orden**: usando diferentes pesos (negrita, light) y estilos podemos guiar al lector, indicándole qué es importante, qué es un título y qué es un cuerpo de texto.
- **Construye identidad de marca**: tipografías específicas se asocian inmediatamente a marcas (como la Futura de Disney o la Helvetica de Panasonic).

**Principales tipos de fuentes:**

| Tipo | Cómo es | Ejemplo / uso |
| --- | --- | --- |
| **Serif** | Con remates. | Times New Roman; textos impresos, formales y tradicionales. |
| **Sans-serif** | Sin remates. | Arial, Helvetica; más modernas y legibles en pantalla. |
| **Monoespaciadas** | Todas las letras ocupan el mismo espacio. | Courier; programación y algunos diseños técnicos. |
| **Caligráficas** | Imitan la escritura a mano, con trazos fluidos y, a menudo, letras conectadas entre sí. | — |
| **Decorativas** | Altamente estilizadas y temáticas. | Su diseño prioriza el impacto visual sobre la legibilidad. |

Además de la fuente, hay elementos que transforman un bloque de texto plano en una composición clara, atractiva y fácil de navegar:

- **Tamaño**: importante para la legibilidad y la jerarquía visual.
- **Jerarquía**: usar diferentes tamaños y estilos (negrita, cursiva) para organizar la información y destacar títulos o secciones.
- **Interlineado**: espacio entre líneas que mejora la lectura y evita la saturación.
- **Espaciado**: margen y padding para separar elementos y mejorar la composición.

### 4.4 Composición y coherencia visual

Una composición adecuada y con coherencia visual es lo que hace que un sitio web o una app se sienta **sólido, profesional y fácil de usar**, incluso si el usuario no sabe por qué, además de facilitar la navegación y la comprensión de la aplicación. Los principales aspectos que tener en cuenta son:

**Rejillas, alineación y márgenes**

- Las **rejillas** estructuran el espacio para colocar los elementos de manera ordenada.
- La **alineación** asegura que los elementos visuales estén bien organizados y creen fluidez.
- Los **márgenes** generan espacio entre elementos para evitar la aglomeración.

**Consistencia visual entre pantallas**

Mantener la coherencia en el uso de colores, tipografías, botones e iconos entre las diferentes pantallas ayuda a que el usuario reconozca patrones y reduce la curva de aprendizaje.

### 4.5 Iconografía y semiótica visual

Los iconos y símbolos comunican de forma rápida e intuitiva.

- **Metáforas visuales**: usar imágenes o iconos que representen conceptos de manera figurada (un sobre para el email, una lupa para buscar).
- **Simbología y lenguaje icónico**:
	- El lenguaje icónico debe ser universal y entendible para evitar confusiones.
	- Los iconos deben ser simples, claros y coherentes con el estilo general del diseño.

---

## 5. Guías de estilo

### 5.1 ¿Qué es y para qué sirve una guía de estilo?

> [!definition] Guía de estilo
> Documento o conjunto de normas que establece las reglas y recomendaciones para el **diseño visual** y la **interacción** dentro de un proyecto digital o una marca.

Su objetivo principal es garantizar la **coherencia visual y funcional** a lo largo de todos los productos, aplicaciones o sitios web, independientemente de quién realice el diseño o el desarrollo.

Sirve para:

- Mantener una imagen y experiencia unificada.
- Facilitar la colaboración entre diseñadores, desarrolladores y otros equipos.
- Acelerar el proceso de diseño y desarrollo al contar con elementos y pautas predefinidas.
- Asegurar la accesibilidad y la usabilidad mediante estándares claros.
- Permitir la escalabilidad del proyecto, incorporando nuevos elementos sin perder la identidad visual.

### 5.2 Elementos comunes en una guía de estilo

Las guías de estilo suelen incluir definiciones y ejemplos concretos de varios elementos visuales y funcionales clave:

| Elemento | Qué define |
| --- | --- |
| **Paleta de colores** | Conjunto de colores principales, secundarios y de acento, con códigos específicos (HEX, RGB, etc.) que garantizan uniformidad en todas las interfaces. |
| **Tipografías** | Fuentes autorizadas, tamaños, estilos (negrita, cursiva), jerarquías y reglas para asegurar legibilidad y coherencia. |
| **Botones** | Formas, tamaños, colores, estados (normal, hover, clic, deshabilitado) y animaciones o transiciones. |
| **Iconos** | Conjunto de iconos oficiales, estilo gráfico (lineal, relleno, flat), tamaños y uso recomendado para facilitar la comunicación visual. |
| **Componentes** | Elementos reutilizables como menús, formularios, barras de navegación, tarjetas, modales, etc., con sus estilos y comportamientos definidos. |

Además, pueden incluir directrices sobre:

- Espaciado y márgenes.
- Estilos para textos (links, listas, citas, cajas de texto).
- Imágenes y gráficos, así como interacciones y animaciones.
- Accesibilidad (contrastes, tamaños mínimos, navegación por teclado).

### 5.3 Ventajas de usar una guía de estilo

| Ventaja | Qué aporta |
| --- | --- |
| **Coherencia** | Mantiene un aspecto visual homogéneo en todas las pantallas y productos, fortaleciendo la identidad de marca y la experiencia del usuario. |
| **Escalabilidad** | Facilita incorporar nuevos elementos o funcionalidades sin romper el diseño establecido, permitiendo el crecimiento ordenado del proyecto. |
| **Reutilización** | Favorece el uso repetido de componentes y estilos, ahorrando tiempo y esfuerzo en el diseño y la codificación. |
| **Colaboración** | Simplifica la comunicación y el trabajo conjunto entre diseñadores, desarrolladores y otros roles, evitando malentendidos o duplicidad de trabajo. |
| **Calidad** | Ayuda a mantener estándares de usabilidad, accesibilidad y estética, mejorando la satisfacción del usuario final. |

### 5.4 Ejemplos reales de guías de estilo

Hay varias guías de estilo ampliamente utilizadas en la industria que pueden servir como referencia o inspiración:

| Guía | De quién | En qué se centra |
| --- | --- | --- |
| **Material Design** | Google | Guía de diseño visual y de interacción para aplicaciones web y móviles. Incorpora principios de diseño basados en materiales físicos y enfatiza animaciones, profundidad y claridad. |
| **Fluent UI** | Microsoft | Directrices para el diseño y desarrollo de interfaces en productos Microsoft, centradas en la fluidez, la accesibilidad y la adaptabilidad a diferentes dispositivos. |
| **Human Interface Guidelines (HIG)** | Apple | Normas oficiales para diseñar aplicaciones en el ecosistema Apple, con énfasis en la simplicidad, la claridad y la consistencia en macOS, iOS, watchOS y tvOS. |

---

## 6. Componentes y estructuras de una interfaz

### 6.1 Componentes típicos

Las interfaces gráficas están formadas por diversos elementos visuales y funcionales que permiten la interacción entre el usuario y el sistema. Los componentes más comunes son:

| Componente | Qué es |
| --- | --- |
| **Botones** | Elementos clicables que ejecutan acciones específicas. Pueden variar en forma, tamaño, color y estado (activo, inactivo, presionado). |
| **Menús** | Listados desplegables o fijos que agrupan opciones o comandos para la navegación o selección. |
| **Formularios** | Conjuntos de campos donde el usuario introduce datos (texto, selección, casillas, etc.). Incluyen validaciones y ayudas para facilitar la entrada correcta. |
| **Cuadros de diálogo** | Ventanas emergentes que solicitan información, presentan alertas o confirman acciones del usuario. |
| **Sliders** (deslizadores) | Controles para seleccionar valores dentro de un rango continuo o discreto, como el volumen o el brillo. |

Otros componentes pueden ser pestañas, listas desplegables, barras de progreso, iconos interactivos, etc.

### 6.2 Estructura de ventanas

La organización de la interfaz en ventanas es clave para gestionar la información y las acciones del usuario. Hay dos conceptos fundamentales:

| | Ventanas modales | Ventanas no modales |
| --- | --- | --- |
| **Comportamiento** | Requieren la atención inmediata del usuario: **bloquean** la interacción con otras partes de la interfaz hasta que se cierran o se completa una acción. | Permiten al usuario interactuar **a la vez** con otras ventanas o elementos de la interfaz, facilitando la multitarea o las consultas paralelas. |
| **Ejemplos** | Diálogos de confirmación, formularios críticos. | Ventanas de ayuda o paneles flotantes. |

### 6.3 Interfaces SDI vs MDI

| | SDI (*Single Document Interface*) | MDI (*Multiple Document Interface*) |
| --- | --- | --- |
| **Cómo funciona** | Cada ventana de la aplicación maneja **un único** documento o tarea. | La aplicación contiene **múltiples** documentos o ventanas dentro de una ventana principal, permitiendo organizarlos y cambiar entre ellos fácilmente. |
| **Ejemplo** | Editores de texto donde cada documento está en su propia ventana independiente. | Programas de edición gráfica o de desarrollo que gestionan varios archivos simultáneamente. |

### 6.4 Patrones de interacción

Para lograr interfaces intuitivas y eficientes es importante aplicar patrones y principios que mejoren la interacción:

- **Consistencia**: mantener un diseño uniforme en estilos, comportamientos y nomenclaturas para que el usuario aprenda y reconozca fácilmente cómo usar la interfaz.
- **Feedback**: proporcionar respuestas claras e inmediatas a las acciones del usuario, como cambios visuales, mensajes o sonidos, para confirmar que una operación se está procesando o ha concluido.
- **Accesibilidad**: garantizar que la interfaz sea usable por personas con diferentes capacidades, incluyendo navegación por teclado, contraste adecuado, tamaños legibles y soporte para tecnologías de asistencia.

---

## 7. Planificación del diseño de la interfaz

### 7.1 Investigación del usuario

La planificación comienza con la investigación del usuario, fundamental para comprender **a quién va dirigida** la interfaz y cómo debe adaptarse a sus características y necesidades.

> [!definition] Personas
> Perfiles o arquetipos representativos que sintetizan características, motivaciones, comportamientos y objetivos de grupos de usuarios reales. Ayudan a diseñar con foco en usuarios concretos y a anticipar sus expectativas y problemas.

### 7.2 Modelado conceptual

El modelado conceptual traduce la información obtenida sobre los usuarios en una **estructura lógica** que guía el diseño.

- **Tareas y necesidades**: identificación de las acciones que los usuarios deben realizar y los requisitos que la interfaz debe cubrir.
- **Estructura lógica**: organización clara y coherente de los contenidos y funciones, facilitando la navegación y el acceso a la información.

### 7.3 Flujos de navegación y diagramas

Para representar cómo interactuarán los usuarios con la interfaz se utilizan:

- **Flujos de navegación**: diagramas que muestran las rutas posibles entre pantallas o módulos según las acciones del usuario, identificando caminos comunes y alternativos.
- **Diagramas de interacción**: modelos visuales que detallan las transiciones, estados y respuestas del sistema ante eventos del usuario.

### 7.4 Mapa de pantallas o módulos

Un **mapa de pantallas** es un esquema que presenta todas las pantallas o módulos principales de la interfaz y sus relaciones jerárquicas o funcionales. Permite visualizar la estructura global y planificar el desarrollo progresivo.

### 7.5 Wireframes (estructuras básicas)

Los **wireframes** son esquemas simplificados que muestran la disposición general de los elementos en cada pantalla, **sin detalles gráficos**, centrados en la funcionalidad y la jerarquía visual.

### 7.6 Mockups (maquetas visuales detalladas)

Los **mockups** son representaciones más elaboradas y realistas de las pantallas, que incluyen colores, tipografías, iconos y el estilo gráfico final. Permiten evaluar el aspecto visual y la experiencia antes de la implementación.

> [!tip] Wireframe vs mockup
> El wireframe es el **plano** de la casa (dónde va cada cosa); el mockup es la **foto** de la casa ya pintada y amueblada (cómo se verá).

### 7.7 Documentación del diseño

Todo el proceso y las decisiones deben quedar registrados en una documentación clara y accesible, que incluya:

- Descripciones de personas y casos de uso.
- Diagramas y mapas.
- Wireframes y mockups.
- Normas y estándares aplicados.
- Requisitos funcionales y de usabilidad.

Esta documentación es clave para la comunicación entre equipos y para futuras revisiones o actualizaciones del diseño.

---

## 8. Herramientas de diseño y prototipado (sin código)

### 8.1 Introducción a herramientas visuales

En el diseño de interfaces, las herramientas de prototipado permiten crear representaciones visuales y funcionales de la interfaz **sin necesidad de programar**, facilitando la comunicación, la iteración y la validación antes del desarrollo.

Algunas de las más populares son:

- **Figma**: herramienta online colaborativa que permite diseñar interfaces, crear prototipos interactivos y trabajar en equipo en tiempo real. Es muy usada por su facilidad y sus capacidades avanzadas.
- **Adobe XD**: software de Adobe orientado al diseño y prototipado de interfaces con herramientas intuitivas, integración con el ecosistema Adobe y opciones para compartir prototipos.
- **Sketch**: aplicación para macOS enfocada en diseño UI/UX, conocida por su simplicidad, su gran cantidad de plugins y su uso profesional en diseño web y móvil.
- **Pencil Project**: herramienta de código abierto para crear diagramas y wireframes, ideal para entornos educativos o para quienes buscan software gratuito y sencillo.
- **Balsamiq**: software que simula el estilo de boceto a mano para wireframes rápidos y comprensibles, favoreciendo la concentración en la estructura y la usabilidad antes del diseño visual.
- **Canva**: plataforma online muy popular por su simplicidad y su biblioteca de plantillas. Aunque está más orientada al diseño gráfico general, también permite crear prototipos básicos, presentaciones de interfaces y materiales visuales para comunicar ideas de diseño de manera rápida y accesible.

### 8.2 Comparativa básica funcionalidad y uso educativo

| Herramienta | Plataformas | Nivel de dificultad | Colaboración | Precio |
| --- | --- | --- | --- | --- |
| Figma | Web, Windows, Mac | Bajo - Medio | Sí | Gratis y suscripción |
| Adobe XD | Windows, Mac | Medio | Sí | Gratis y suscripción |
| Sketch | Mac | Medio | Limitada | Pago |
| Pencil Project | Windows, Mac, Linux | Bajo | No | Gratis |
| Balsamiq | Web, Windows, Mac | Bajo | Limitada | Pago |
| Canva | Web, Windows, Mac | Bajo - Medio | Sí | Gratis y suscripción |

Con estas herramientas se pueden:

- **Crear wireframes**: diseño básico de la estructura, la disposición y la funcionalidad, sin distracciones visuales.
- **Desarrollar mockups**: maquetas visuales detalladas que representan el aspecto final, incluyendo colores, tipografías, iconos y estilos.
- **Prototipar interacciones**: definir flujos y transiciones para simular la experiencia de usuario y validar la navegación.
