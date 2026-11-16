---
asignatura: DI
tema: 4
tipo: tema
estado: completo
fecha: 2026-10-01
tags:
  - DAM/tema
  - DAM/di/colores-tipografia-layout
---

# 4 · Diseño de interfaz de usuario - Colores, tipografía y layout

> [!info] Asignatura
> [[DAM/Desarrollo_de_Interfaces/Indice|Desarrollo de Interfaces]] · Tema 4 · completo
> Fuente: *Unidad 04. Diseño de interfaz de usuario - Colores, Tipografía y Layout* — Sergi García (actualizado en septiembre de 2025), licencia CC BY-NC-SA. El apartado 8 viene de la ficha resumen (cheat sheet) y el checklist de la unidad.

## Índice del tema

- [[#1. Introducción al diseño de interfaz de usuario (UI)]] ✅
	- [[#1.1 ¿Por qué es esencial el diseño UI?]] ✅
	- [[#1.2 Los 3 pilares del UI Design]] ✅
	- [[#1.3 Impacto en la experiencia de usuario]] ✅
- [[#2. ¿Qué es el diseño de interfaz de usuario (UI)?]] ✅
	- [[#2.1 UI vs UX - diferencias clave]] ✅
	- [[#2.2 Objetivos fundamentales del UI Design]] ✅
- [[#3. El color en el diseño UI]] ✅
	- [[#3.1 Psicología del color]] ✅
	- [[#3.2 Creación de paletas de color]] ✅
	- [[#3.3 Contraste y accesibilidad]] ✅
- [[#4. Tipografía en interfaces]] ✅
	- [[#4.1 Elección de fuentes]] ✅
	- [[#4.2 Jerarquía visual]] ✅
	- [[#4.3 Espaciado y alineación]] ✅
- [[#5. Distribución visual (layout)]] ✅
	- [[#5.1 Principios fundamentales de diseño visual]] ✅
	- [[#5.2 Rejillas (grids)]] ✅
	- [[#5.3 Layouts comunes]] ✅
- [[#6. Diseño responsive y mobile-first]] ✅
	- [[#6.1 Conceptos clave]] ✅
	- [[#6.2 Buenas prácticas para mobile-first]] ✅
	- [[#6.3 Ejemplo de flujo mobile-first]] ✅
	- [[#6.4 Errores comunes a evitar]] ✅
- [[#7. Ejemplo práctico de elementos clave del diseño UI]] ✅
	- [[#7.1 Repaso de elementos clave]] ✅
	- [[#7.2 Ejemplo práctico - UI de una app de clima]] ✅
- [[#8. Ficha resumen y checklist]] ✅
	- [[#8.1 Color]] ✅
	- [[#8.2 Tipografía]] ✅
	- [[#8.3 Layout (distribución)]] ✅
	- [[#8.4 Responsive y adaptabilidad]] ✅
	- [[#8.5 Diseño tradicional vs UI moderna]] ✅
	- [[#8.6 Checklist de evaluación]] ✅

---

## 1. Introducción al diseño de interfaz de usuario (UI)

El **Diseño de Interfaz de Usuario** (**UI**, *User Interface*) es la disciplina que se encarga de diseñar la **presentación** y la **interactividad** de un producto digital. Es la capa visual con la que los usuarios interactúan directamente. Un buen diseño UI no es solo hacerlo «bonito»: es una **herramienta estratégica** fundamental para el éxito del producto.

### 1.1 ¿Por qué es esencial el diseño UI?

1. **Primeras impresiones**
	- El **94 %** de los usuarios juzgan la credibilidad de un sitio web por su diseño visual (Stanford Research).
	- Ejemplo: ¿confiarías en un banco con colores fluorescentes y tipografía cómica?
2. **Guía al usuario**
	- El color y la tipografía dirigen la atención a lo importante (ej.: botones de acción en rojo).
	- Caso real: Spotify usa verde brillante para el botón «Play» (acción principal).
3. **Refuerza la marca**
	- Los colores y fuentes consistentes hacen reconocible una app entre miles.
	- Dato: el **80 %** del reconocimiento de marca depende del color (Color Marketing Group).
4. **Mejora la accesibilidad**
	- Un buen contraste ayuda a usuarios con discapacidad visual.
	- Regla: texto negro sobre fondo blanco tiene mejor legibilidad.

### 1.2 Los 3 pilares del UI Design

El diseño UI se sustenta en **tres pilares técnicos** cuya correcta aplicación determina la usabilidad, la estética y la eficacia de una interfaz digital.

**1. Color: sistema de comunicación visual**

El color es una propiedad perceptual que se gestiona a través de *design systems* mediante paletas codificadas (primaria, secundaria, neutral y semántica) que garantizan coherencia y accesibilidad.

- **Psicología del color (función semántica)**: transmite emociones y significados predefinidos.
	- **Azul** (`#2563EB`) → confianza y estabilidad. Se usa en banca y entornos profesionales (LinkedIn).
	- **Rojo** (`#DC2626`) → urgencia o error. Ideal para acciones críticas (promociones limitadas, alertas).
	- **Verde** (`#16A34A`) → éxito y confirmación. Para acciones positivas (validación, avance).
- **Jerarquía visual (función pragmática)**: el contraste de color dirige la atención hacia los elementos interactivos primarios (*Call To Action*, CTA) y establece un orden de lectura.

> [!tip] Entendiendo bien el concepto
> Imagina que el color es el código de colores de una fábrica: el rojo significa «peligro» o «parar» y el verde «avanzar» o «seguro». En tu UI usas ese mismo código: un botón rojo para «Eliminar» (peligro) y uno verde para «Aceptar» (avanzar). Elige una paleta limitada y úsala siempre con el mismo significado.

**2. Tipografía: arquitectura de la información**

La tipografía es el arte de disponer el sistema de fuentes para crear una jerarquía clara, mejorar la legibilidad y comunicar la personalidad de la marca. Se implementa mediante una escala tipográfica predefinida (con base de 8 pt) para todos los elementos de texto (H1, H2, Body, Caption…).

- **Jerarquía visual**: define el orden de importancia.
	- **H1 / Título principal**: Montserrat Bold, 2 rem (32 px) → máximo impacto, para títulos únicos.
	- **H2 / Subtítulo**: Montserrat SemiBold, 1,5 rem (24 px) → para dividir secciones.
	- **Body / Párrafo**: Open Sans Regular, 1 rem (16 px), `line-height: 1.5` → para bloques de texto legibles.
- **Legibilidad**: la correcta elección de la fuente, el tamaño, el interlineado (*line-height*) y el *tracking* (espaciado entre letras) asegura que el texto se lea con facilidad durante largos períodos.
- **Branding**: la tipografía transmite la voz de la marca (una serif para tradición, una sans-serif para modernidad).

> [!tip] Entendiendo bien el concepto
> Piensa en la tipografía como la voz de tu app: los títulos (H1) son como gritar una noticia importante, los subtítulos (H2) como hablar en un tono firme pero normal y el texto del cuerpo como conversar tranquilamente. Usa distintos «tonos de voz» (tamaños y pesos) para que el usuario sepa de un vistazo qué es lo más importante.

**3. Layout (composición) y espaciado: la retícula estructural**

El layout se construye sobre una retícula (*grid system*) que define columnas, márgenes y *gutters* (canalillos). El espaciado se rige por un múltiplo base (ej.: 8 px) para crear ritmo y alineación visual (regla de proximidad); se conoce como **ley del espaciado uniforme**.

- **Organización y escaneo**: la retícula (ej.: 12 columnas en web, 4 en móvil) permite alinear los elementos de forma coherente y facilita escanear la información rápidamente.
- **Respiración visual (*white space*)**: el espaciado consistente (ej.: 16 px, 24 px, 32 px) entre grupos reduce la densidad cognitiva, mejora la legibilidad y genera sensación de orden.
- **Responsividad**: un grid bien definido permite que la interfaz se adapte de forma predecible a distintos tamaños de pantalla.

> [!tip] Entendiendo bien el concepto
> El layout es el plano de tu casa: la retícula son las paredes y habitaciones que mantienen todo ordenado, y el espaciado es el «aire» entre los muebles. Si amontonas los muebles en el centro, no se puede pasar. En UI, el espacio en blanco es ese aire vital que hace que el diseño se vea limpio y fácil de recorrer. Usa siempre los mismos «metros» (múltiplos de 8) para medir las distancias.

### 1.3 Impacto en la experiencia de usuario

| Sin UI Design | Con UI Design profesional |
| --- | --- |
| Interfaz monótona | Atractiva y memorable |
| Dificultad para encontrar acciones | Botones destacados visualmente |
| Marca genérica | Identidad visual única |

> [!example] Caso de estudio
> Airbnb aumentó sus reservas un **25 %** tras rediseñar su UI con colores más cálidos y tipografía clara (TechCrunch).

---

## 2. ¿Qué es el diseño de interfaz de usuario (UI)?

El **UI Design** es la disciplina que se enfoca en la **presentación visual e interactiva** de un producto digital. Transforma la estructura funcional (definida por el UX) en una experiencia atractiva, intuitiva y emocionalmente resonante.

### 2.1 UI vs UX - diferencias clave

| UI Design | UX Design |
| --- | --- |
| Se ocupa del aspecto visual (colores, tipografía, iconos). | Define la estructura y los flujos (arquitectura de la información, usabilidad). |
| Responde: «¿Cómo se ve?». | Responde: «¿Cómo funciona?». |
| Ejemplo: diseñar un botón atractivo. | Ejemplo: decidir dónde colocar ese botón para optimizar el flujo. |

**Analogía:** si una app fuera un restaurante…

- El **UX** sería el diseño del menú, la disposición de las mesas y el proceso de pedido.
- El **UI** sería la presentación del plato, los colores del local y la vajilla.

### 2.2 Objetivos fundamentales del UI Design

1. **Comunicar información de forma clara**
	- **Jerarquía visual**: usar tamaño, color y contraste para guiar la atención (ej.: títulos en negrita de 24 px frente a un cuerpo de 16 px).
	- **Lenguaje visual intuitivo**: iconos reconocibles (lupa para buscar, «+» para añadir).
2. **Mejorar la interacción con el usuario**
	- **Feedback visual**: mostrar cambios al interactuar (ej.: botón que cambia de color al pulsarlo).
	- **Microinteracciones**: pequeñas animaciones que confirman acciones (el «me gusta» de Instagram).
3. **Crear una identidad visual coherente**
	- **Branding consistente**: mismos colores, tipografías y estilos en toda la app (el azul de Facebook en todos sus botones primarios).
	- **Guías de estilo**: documentar los patrones de diseño para los equipos.
4. **Facilitar la navegación y la comprensión**
	- **Consistencia**: mismos patrones en todas las pantallas (ej.: menú siempre abajo).
	- **Accesibilidad**: contraste adecuado y tamaños legibles.

---

## 3. El color en el diseño UI

Cómo utilizar el color para mejorar la usabilidad, las emociones y la accesibilidad.

### 3.1 Psicología del color

Guía práctica de emociones y aplicaciones:

| Color | Emoción / asociación | Usos recomendados | Ejemplos reales |
| --- | --- | --- | --- |
| **Azul** | Confianza, seguridad, calma | Apps bancarias, redes sociales, tecnología | Facebook (`#1877F2`), LinkedIn (`#0A66C2`) |
| **Rojo** | Urgencia, pasión, error | Botones de acción, promociones, alertas de error | Netflix (`#E50914`), YouTube (`#FF0000`) |
| **Verde** | Éxito, naturaleza, salud | Confirmaciones, apps de sostenibilidad y salud | WhatsApp (`#25D366`), Spotify (`#1DB954`) |
| **Amarillo** | Optimismo, advertencia | Avisos temporales, elementos gamificados | Snapchat (`#FFFC00`), Ikea (`#FFD700`) |
| **Gris** | Neutralidad, elegancia | Fondos, texto secundario, bordes | Apple (`#F5F5F7`), Slack (`#E8E8E8`) |
| **Negro** | Sofisticación, lujo | Modo oscuro, marcas premium | Chanel (`#000000`), Nike (`#111111`) |

### 3.2 Creación de paletas de color

Estructura profesional para interfaces:

1. **Color primario**: representa la marca.
	- Uso: botones principales y elementos clave.
	- Ejemplo: azul (`#3366FF`) para un botón «Guardar».
2. **Color secundario**: complementa al primario.
	- Uso: botones secundarios, *highlights*.
	- Ejemplo: naranja (`#FF9900`) para un botón «Cancelar».
3. **Colores neutros**: fondos, texto y contenedores. Escala recomendada:
	- Blanco (`#FFFFFF`) → fondos.
	- Gris claro (`#F8F9FA`) → tarjetas.
	- Gris medio (`#E9ECEF`) → bordes.
	- Gris oscuro (`#6C757D`) → texto secundario.
	- Negro (`#212529`) → texto principal.
4. **Colores de estado**: éxito (`#28A745`), error (`#DC3545`) y advertencia (`#FFC107`).

**Herramientas para generar paletas**: Adobe Color y Coolors.

> [!tip] Regla de oro
> Máximo **5 colores principales** (incluyendo neutros) y coherencia en toda la app.

### 3.3 Contraste y accesibilidad

**Normas WCAG** (*Web Content Accessibility Guidelines*):

1. **Contraste mínimo**:
	- Texto normal: **4.5:1** frente al fondo.
	- Texto grande (18 px o más): **3:1**.
2. **Herramientas de verificación**: WebAIM Contrast Checker y el plugin **Stark** para Figma (detecta problemas de contraste).
3. **Prácticas inclusivas**:
	- Nunca uses solo el color para comunicar información.
		- ❌ Rojo = error → ✅ rojo + icono de aviso + texto «Error».
	- Evita combinaciones problemáticas:
		- Rojo/verde (para daltónicos).
		- Texto amarillo sobre blanco.

**Ejemplo accesible:**

| Elemento | Color | Fondo | Ratio | ¿Cumple WCAG? |
| --- | --- | --- | --- | --- |
| Botón primario | `#3366FF` | `#FFFFFF` | 4.8:1 | ✅ |
| Texto en gris claro | `#F8F9FA` | `#6C757D` | 3.2:1 | ❌ (requiere 4.5:1) |

**Ejemplo para una app de salud:**

- Primario: verde (`#28A745`) → naturaleza y salud.
- Secundario: azul (`#17A2B8`) → confianza.
- Grises: `#F8F9FA`, `#E9ECEF`, `#6C757D`.

---

## 4. Tipografía en interfaces

Principios para optimizar legibilidad, jerarquía y usabilidad.

### 4.1 Elección de fuentes

Reglas fundamentales para la selección tipográfica:

- ✅ **Legibilidad ante todo**: evitar fuentes decorativas o con serifas finas en interfaces.
	- Ejemplo de mala práctica: usar Brush Script en un formulario médico.
- ✅ **Preferir sans-serif para pantallas**. Top 5 de fuentes para UI:
	1. **Roboto** (Android) → neutral y versátil.
	2. **Open Sans** → excelente legibilidad en tamaños pequeños.
	3. **Montserrat** → moderna para títulos.
	4. **Inter** → optimizada para pantallas de baja resolución.
	5. **SF Pro** (iOS) → alta legibilidad en móviles.
- ✅ **Máximo 2 familias tipográficas**. Combinación clásica:
	- Títulos: Montserrat Bold (impacto visual).
	- Cuerpo: Open Sans Regular (legibilidad prolongada).

**Recursos gratuitos**: Google Fonts y Font Pair (combinaciones predefinidas).

### 4.2 Jerarquía visual

Escala tipográfica estándar para móvil y web:

| Elemento | Tamaño | Peso | Color | Uso |
| --- | --- | --- | --- | --- |
| **H1** (título) | 24-32 px | Bold | `#000000` | Nombres de pantalla |
| **H2** (subtítulo) | 18-22 px | SemiBold | `#333333` | Secciones |
| **Body** (texto) | 16-18 px | Regular | `#555555` | Párrafos, botones |
| **Footnote** | 12-14 px | Light | `#777777` | Leyendas, ayudas |

**Técnicas para reforzar la jerarquía:**

- **Contraste de peso**: H1 en Bold (700) frente a Body en Regular (400).
- **Color estratégico**: títulos en negro (`#000`) y texto secundario en gris (`#6C757D`).
- **Espaciado vertical**: doble espacio entre títulos y cuerpo.

### 4.3 Espaciado y alineación

Buenas prácticas profesionales:

- **Interlineado (*line-height*)**:
	- Móvil: 1,5× el tamaño de fuente (ej.: 16 px → 24 px).
	- Escritorio: 1,4× (para líneas más largas).
- **Alineación**:
	- Texto largo: siempre alineado a la izquierda (mejor legibilidad).
	- Centrado: solo para títulos breves (menos de 2 líneas) o frases destacadas.
	- Justificado: ❌ evitarlo en interfaces (crea «ríos» de espacio en blanco).

**Errores comunes:**

- ❌ Interlineado menor de 1,2× (texto apretado).
- ❌ Mezclar alineaciones en una misma pantalla.

---

## 5. Distribución visual (layout)

Cómo organizar los elementos para crear experiencias intuitivas, equilibradas y eficaces. Un buen layout guía al usuario de forma natural por la interfaz.

### 5.1 Principios fundamentales de diseño visual

Estas reglas universales, derivadas de la Psicología de la Gestalt, son la base para crear interfaces comprensibles y agradables.

1. **Proximidad (ley de la agrupación)**
	- **Qué es**: agrupar visualmente los elementos que están relacionados entre sí.
	- **Por qué funciona**: el cerebro asume que los elementos cercanos pertenecen a un mismo grupo o concepto.
	- **Ejemplo práctico**:
		- Formulario: los campos «Nombre», «Apellido» y «Email» deben tener 8 px de separación entre ellos, pero el grupo debe estar separado del siguiente (ej.: «Dirección») por al menos 24 px. Esto reduce la carga cognitiva.
		- Tarjeta de producto: imagen, título, precio y botón «Añadir» agrupados con un espaciado consistente y claramente separados de la tarjeta contigua.
2. **Alineación (creando orden invisible)**
	- **Qué es**: organizar el contenido con una retícula (*grid*) estructural invisible.
	- **Por qué funciona**: crea una conexión visual entre los elementos, incluso si están lejos, y aporta orden, limpieza y profesionalidad.
	- **Cómo aplicarlo**:
		- **Sistema de 8 px**: usar múltiplos de 8 (8, 16, 24, 32, 40, 48…) para márgenes, *paddings* y dimensiones. Garantiza consistencia y escalabilidad.
		- **Truco en herramientas**: en Figma, activa *Layout Grid* y elige *Grid: Stripe* con un *gutter* de 8 px. Usa `Shift + ↑/↓` para ajustar valores rápidamente.
3. **Repetición (consistencia y ritmo)**
	- **Qué es**: reutilizar los mismos estilos y patrones en toda la interfaz.
	- **Por qué funciona**: crea sensación de coherencia y unidad; el usuario aprende cómo funciona una parte y puede predecir el resto.
	- **Ejemplo práctico**:
		- Botones: todos los primarios con el mismo estilo (color, *padding* de 12/24 px y radio de borde).
		- Espaciado: el espacio entre secciones debe repetirse (ej.: siempre 64 px entre el *hero* y la siguiente sección en web).
4. **Contraste (jerarquía y enfoque)**
	- **Qué es**: crear diferencias notorias entre elementos para destacar unos sobre otros.
	- **Por qué funciona**: atrae la atención hacia lo importante y establece un orden de lectura claro. Se logra con color, tamaño, peso tipográfico o espacio.
	- **Caso de estudio**:
		- Un botón «Suscribirse» debe tener el color de acento más fuerte (alto contraste con el fondo) y ser bastante más grande que un enlace «Leer más».
		- Un título (H1) debe diferenciarse radicalmente del cuerpo de texto por tamaño y peso (ej.: 48 px Bold frente a 16 px Regular).
5. **Espacio en blanco (respiración visual)**
	- **Qué es**: el área vacía entre elementos. No es «espacio desperdiciado», es un elemento activo del diseño.
	- **Por qué es crucial**:
		- Reduce la fatiga visual hasta un **30 %** (Nielsen Norman Group) al evitar el hacinamiento.
		- Guía el ojo y da énfasis al contenido importante.
		- Transmite elegancia y claridad.
	- **Recomendaciones prácticas**:
		- Mínimo entre secciones: 32 px en web y 24 px en móvil.
		- Mínimo entre elementos relacionados: 16 px.
		- En texto: un interlineado de 1,5 a 1,6× el tamaño de fuente mejora mucho la legibilidad en párrafos largos.

### 5.2 Rejillas (grids)

Sistemas para estructurar interfaces:

| Tipo de grid | Uso | Ejemplo |
| --- | --- | --- |
| **12 columnas** | Diseño web complejo y flexible | Máxima flexibilidad para layouts adaptativos; permite múltiples combinaciones (4+4+4, 3+6+3). |
| **8 px grid** | Alineación precisa en apps móviles | Todos los elementos y espacios en múltiplos de 8; garantiza consistencia visual. |
| **Baseline grid** | Alineación tipográfica perfecta | Textos alineados a una línea base invisible; interlineado consistente (ej.: 4 u 8 px). |

**Herramientas**: *Figma Layout Grids* (configurar columnas y *gutters*) y *CSS Grid Generator*.

### 5.3 Layouts comunes

Estructuras de layout más utilizadas:

1. **Patrón cabecera - cuerpo - pie (*Header-Body-Footer*)**
	- Estructura clásica y verticalmente segmentada: la cabecera contiene la navegación principal, el cuerpo el contenido central y el pie la información secundaria.
	- Ejemplo: Google Search.
	- **Ventaja**: extremadamente familiar, reduce la curva de aprendizaje y da sensación de usabilidad inmediata.
	- **Ideal para**: webs corporativas, blogs y *landing pages* donde priman la simplicidad y la claridad.
2. **Patrón menú lateral + contenido (*Sidebar + Content*)**
	- Divide la pantalla en dos áreas: una barra lateral fija o colapsable para la navegación y una sección principal dinámica para el contenido.
	- Ejemplo: Gmail (su menú izquierdo).
	- **Ventaja**: maximiza el espacio horizontal y da acceso rápido y constante a muchas secciones o herramientas.
	- **Ideal para**: aplicaciones web complejas, *dashboards*, herramientas de productividad y correo electrónico.
3. **Patrón de tarjetas (*Cards*)**
	- Organiza el contenido en módulos rectangulares independientes (tarjetas) con información relacionada: imagen, título y texto.
	- Ejemplo: Pinterest o Netflix.
	- **Ventaja**: escala de forma excepcional en diseños responsivos y favorece el «escaneo» del contenido.
	- **Ideal para**: galerías, *marketplaces*, catálogos de productos y cualquier interfaz que priorice lo visual.
4. **Patrón de desplazamiento a pantalla completa (*Full-Screen Scroll*)**
	- Cada sección ocupa el 100 % del *viewport* (altura y anchura de pantalla), creando una experiencia narrativa e inmersiva.
	- Ejemplo: páginas de producto de Apple.
	- **Truco clave**: usar la propiedad CSS `scroll-snap-type` para lograr un ajuste suave entre secciones en dispositivos táctiles.
	- **Ideal para**: portafolios, narrativas digitales, *landing pages* de alto impacto y presentaciones de producto.
5. **Diseño responsive y adaptativo**
	- Estrategia que permite que la interfaz se adapte al tamaño y la orientación del dispositivo, modificando su layout y sus componentes.
	- **Técnicas comunes**:
		- **Navegación adaptable**: menú hamburguesa (icono de tres barras) en móvil → barra de navegación horizontal completa en escritorio.
		- **Rejilla adaptativa**: 1 columna en móvil → 2 en tablet → 4 en escritorio, reordenando el contenido de forma óptima.
	- **Objetivo**: garantizar una experiencia óptima, legible y usable en cualquier dispositivo, del móvil al monitor de escritorio.

---

## 6. Diseño responsive y mobile-first

Estrategias para interfaces adaptables y centradas en el móvil.

### 6.1 Conceptos clave

| Término | Definición | Ejemplo |
| --- | --- | --- |
| **Responsive** | Diseño que se ajusta automáticamente al tamaño y la orientación de la pantalla. | Una web que pasa de 4 columnas (escritorio) a 1 (móvil). |
| **Mobile-first** | Metodología que prioriza el diseño para móvil antes que para escritorio. | Empezar con un menú hamburguesa en móvil y luego adaptarlo a una barra superior en escritorio. |

> [!note] Importante
> El **58 %** del tráfico web global proviene de móvil, y la cifra aumenta año a año.

### 6.2 Buenas prácticas para mobile-first

1. **Menús hamburguesa**
	- **¿Por qué?**: ahorra espacio en pantallas pequeñas.
	- **Cómo implementarlo**: icono ☰ en la esquina superior, menú desplegable con las opciones clave (ej.: Spotify móvil).
2. **Botones táctiles**
	- **Tamaño mínimo**: 48×48 px (recomendación de Apple y Google).
	- **Espaciado**: 8-12 px entre botones para evitar errores de pulsación.
	- Ejemplo de error: ❌ botón de 32 px en móvil (difícil de tocar).
3. **Contenido prioritario**
	- **Regla 80/20**: mostrar solo el 20 % de funcionalidades clave en móvil.
	- **Técnicas**: ocultar elementos secundarios bajo pestañas o «Ver más», y eliminar imágenes decorativas.
4. **Tipografía responsive**
	- Escala adaptable:
		- Móvil: títulos de 22 px y cuerpo de 16 px.
		- Escritorio: títulos de 28 px y cuerpo de 18 px.
5. **Media queries (CSS)**
	- Puntos de corte típicos:
		- **Móvil** (<768 px): `@media (max-width: 768px) { … }`
		- **Tablet** (768-1024 px): `@media (min-width: 768px) and (max-width: 1024px) { … }`
		- **Escritorio** (>1024 px): `@media (min-width: 1024px) { … }`

**Herramientas para probar**: Chrome DevTools (simulador de dispositivos) y Responsively App (visualización simultánea en varias pantallas).

### 6.3 Ejemplo de flujo mobile-first

1. **Diseñar para móvil**: menú hamburguesa, botón flotante de acción principal («+») y texto conciso.
2. **Adaptar a tablet**: mostrar 2 columnas en lugar de 1 y menú semi-expandido.
3. **Escalar a escritorio**: barra de navegación horizontal y grid de 4 columnas.

### 6.4 Errores comunes a evitar

- ❌ **Toque muerto**: áreas no clicables cerca de los botones.
- ❌ **Scroll horizontal**: forzar al usuario a desplazarse lateralmente.
- ❌ **Imágenes no optimizadas**: que ralentizan la carga en móvil.

> [!note] Importante
> El diseño responsive no es una opción, es una necesidad.

---

## 7. Ejemplo práctico de elementos clave del diseño UI

Repaso de los elementos clave del diseño de una UI y ejemplo práctico detallado.

### 7.1 Repaso de elementos clave

**A. Color**

- **Psicología del color**: azul → confianza (LinkedIn, Facebook); rojo → urgencia (Netflix, YouTube).
- **Paletas efectivas**: 1 color primario + 1-2 secundarios + neutros.
- **Clave en accesibilidad (A11y)**:
	- Contraste mínimo texto/fondo de 4.5:1 (WCAG AA). Herramienta: WebAIM Contrast Checker.
	- No usar solo el color para informar: los errores en formularios deben incluir un icono y texto, no solo rojo.
	- Simular daltonismo: verificar las paletas con herramientas como Stark o Colorblindly.

**B. Tipografía**

- **Reglas básicas**: máximo 2 fuentes (ej.: Roboto para texto, Montserrat para títulos) e interlineado de 1,5×.
- **Ejemplo de jerarquía**: título 24 px (bold), subtítulo 18 px, cuerpo 16 px y notas 14 px (gris).
- **Clave en accesibilidad (A11y)**:
	- Fuentes legibles: evitar tipografías decorativas o muy finas en textos largos.
	- Tamaño mínimo de 16 px para el cuerpo en web (adaptable con `rem`).
	- Color de texto: nunca gris claro sobre blanco (`#CCC` ❌); usar gris oscuro (`#555` ✅).

**C. Componentes UI**

- **Botones**: estados claros (normal, *hover*, *active*, *disabled*) y tamaño mínimo de 44×44 px para el tacto en móvil.
- **Tarjetas**: *padding* interno de 16 px o más y sombras suaves para dar profundidad.
- **Formularios**: etiquetas siempre visibles (no solo *placeholders*) y mensajes de error claros asociados al campo.
- **Clave en accesibilidad (A11y)**:
	- Enfoque visual: el *outline* de *focus* nunca debe ocultarse (ej.: `outline: 2px solid #2563EB`).
	- Texto alternativo en iconos: si un botón solo tiene un icono, añadir `aria-label` (ej.: `aria-label="Actualizar"`).
	- Lectores de pantalla: usar semántica HTML correcta (`<button>`, `<nav>`, `<article>`).

**D. Espacio y layout**

- **Ley de proximidad**: los elementos relacionados deben estar juntos (label + input + mensaje de error).
- **Grid system**: alineación consistente (ej.: 12 columnas en web, 4 en móvil).
- **Espaciado**: escala basada en 8 px (8, 16, 24, 32, 40 px).
- **Clave en accesibilidad (A11y)**:
	- Espaciado para la interacción: botones y enlaces con margen de separación suficiente para evitar errores de tacto.
	- Zonas de toque amplias: extender el área clicable más allá del texto visible (ej.: *padding* en los enlaces de menú).
	- Orden de lectura lógico: el flujo visual debe coincidir con el orden del HTML (para la navegación por teclado).

### 7.2 Ejemplo práctico - UI de una app de clima

Este caso práctico muestra la aplicación consciente de los 3 pilares del UI Design (color, tipografía y layout) en una interfaz real, justificando cada decisión desde la teoría y la usabilidad.

**1. Sistema de color: más que solo azul y amarillo**

La paleta no se elige solo por estética, sino por semántica y funcionalidad.

- **Color primario (fondo)**: `#E6F2FF` (azul claro muy tenue).
	- Simula un cielo despejado. Es un fondo neutro y no intrusivo que permite destacar el contenido sin forzar la vista; al no ser blanco puro, reduce el cansancio visual.
- **Color de acento (énfasis)**: `#FFB300` (amarillo mostaza vibrante, no neón).
	- Representa el sol. Se usa para los elementos interactivos y los datos más importantes (la temperatura actual); transmite energía y positividad.
- **Color de texto primario**: `#333333` (gris oscuro, casi negro).
	- Máximo contraste sobre el fondo azul claro; el negro puro (`#000`) puede resultar demasiado severo.
- **Color de texto secundario**: `#666666` (gris medio).
	- Para información menos crucial (humedad, velocidad del viento), estableciendo una jerarquía clara.
- **Color para estados**: `#2563EB` (azul corporativo).
	- Para el estado `:active` o `:pressed` del botón, dando *feedback* visual claro de que la interacción se registró.

**2. Sistema tipográfico: estableciendo una jerarquía clara**

La tipografía debe comunicar la información en orden de importancia.

- **Temperatura actual (H1)**: Oswald Bold, 2,5 rem (40 px).
	- Oswald es una fuente condensada y de alto impacto, perfecta para mostrar el dato más importante de un vistazo; su peso Bold y su gran tamaño la convierten en el foco absoluto.
- **Descripción del clima (H2)**: Roboto Regular, 1,125 rem (18 px).
	- Roboto es una sans-serif neutral y muy legible; su peso regular y su tamaño menor complementan al título sin competir con él.
- **Datos meteorológicos (H3 - humedad, viento)**: Roboto Medium, 1 rem (16 px).
	- El peso Medium (500) ofrece un énfasis sutil para datos importantes pero secundarios.
- **Hora en las tarjetas (*Caption*)**: Roboto Regular, 0,875 rem (14 px).
	- El tamaño más pequeño es adecuado para metainformación (la etiqueta de tiempo).

**3. Diseño de componentes y layout**

- **Estructura de layout**: grid de 4 columnas (estándar para móviles) con espaciado consistente de 8 px; todos los márgenes y *paddings* son múltiplos de 8 (16, 24, 32 px).
- **Botón «Actualizar»**:
	- Estilo: botón flotante (FAB) en la esquina inferior derecha.
	- Fondo: `#FFB300` (amarillo de acento).
	- Icono: flecha circular de recarga (universalmente reconocida).
	- *Padding*: 16 px.
	- **Por qué**: su posición flotante y su color lo hacen siempre visible y accesible con el pulgar; el icono es más universal que el texto «Actualizar».
- **Tarjetas de «Pronóstico por hora»**:
	- Estilo: fondo blanco (`#FFFFFF`) y sombra sutil (*elevation*: 2 dp).
	- *Padding* interno: 16 px.
	- Margen entre tarjetas: 16 px.
	- Contenido: alineado verticalmente (icono del clima → hora → temperatura).
	- **Por qué**: el fondo blanco y la sombra las separan del fondo, creando profundidad y organización; el espaciado generoso evita que se vean amontonadas.

**4. Accesibilidad - comprobación técnica**

Cada decisión de color se valida con herramientas como WebAIM Contrast Checker para cumplir las WCAG AA (nivel de conformidad doble-A).

| Caso de prueba | Texto | Fondo | Ratio | Resultado |
| --- | --- | --- | --- | --- |
| Texto principal sobre fondo | `#333333` | `#E6F2FF` | 5.7:1 | ✅ supera el mínimo de 4.5:1 |
| Texto sobre botón amarillo | `#333333` | `#FFB300` | 6.5:1 | ✅ supera el mínimo |
| Texto secundario | `#666666` | `#E6F2FF` | 3.8:1 | ❌ no cumple para texto normal |

> [!note] Iteración del diseño
> El texto secundario debe cambiar a un gris más oscuro (`#555555` o `#5A5A5A`) para superar el ratio de 4.5:1. Esto demuestra el proceso iterativo de diseño centrado en la accesibilidad.

**Impacto de un buen UI Design:**

- **+70 %** de retención de usuarios si la interfaz es visualmente coherente.
- **-60 %** de errores de usabilidad con botones bien diseñados.

---

## 8. Ficha resumen y checklist

### 8.1 Color

**✔️ ¿Qué hacer?**

- Usa 1 color primario dominante + 1 o 2 secundarios.
- Usa colores neutros (grises, blanco, negro) para fondo y texto.
- Asegura contraste suficiente: mínimo 4.5:1.

**❌ Errores comunes**

- Usar muchos colores sin jerarquía clara.
- Colores que no contrastan: gris claro sobre blanco = ilegible.
- Comunicar solo con color (ej.: usar solo rojo para mostrar error).

> [!tip] Consejo
> Los colores también transmiten emociones: azul = confianza, verde = éxito, rojo = alerta.

### 8.2 Tipografía

**✔️ ¿Qué hacer?**

- Usa solo 1 o 2 familias tipográficas (ej.: Montserrat + Roboto).
- Jerarquiza con tamaño, peso y color (no subrayes).
- Texto legible: cuerpo mínimo de 16 px e interlineado de 1,5×.

**❌ Errores comunes**

- Usar fuentes decorativas o con serifas finas en móvil.
- Justificar el texto: rompe el ritmo de lectura.
- Colocar texto centrado en párrafos largos.

> [!tip] Consejo
> Usa alineación a la izquierda en bloques de texto y tamaños progresivos (32, 24, 18, 16 px…).

### 8.3 Layout (distribución)

**✔️ ¿Qué hacer?**

- Usa márgenes amplios y espacio en blanco para respirar (mínimo 16 px).
- Organiza el contenido por secciones lógicas y alineadas.
- Usa una rejilla flexible (ej.: 12 columnas) para mantener la consistencia visual.

**❌ Errores comunes**

- Todo del mismo tamaño = no hay jerarquía.
- Textos o botones desalineados entre sí.
- Elementos demasiado pegados, sin aire visual.

> [!tip] Consejo
> Usa patrones conocidos: cabecera-contenido-pie, tarjetas, menú lateral, etc.

### 8.4 Responsive y adaptabilidad

**✔️ ¿Qué hacer?**

- Diseña primero para móvil (*mobile first*).
- Botones grandes (mínimo 48×48 px).
- Elimina el contenido innecesario en pantallas pequeñas.

> [!example] Ejemplo real
> En móvil solo muestro el botón «Reservar libro» y oculto los filtros avanzados.

### 8.5 Diseño tradicional vs UI moderna

- **Tradicional**: diseño rígido, poco accesible y poco enfocado en la experiencia.
- **UI moderna**: jerarquía visual, adaptabilidad, simplicidad y enfoque en el usuario.

### 8.6 Checklist de evaluación

Marca ✔️ si se cumple claramente el criterio o ❌ si no se aplica o hay dudas.

**Colores**

| Aspecto | Explicación |
| --- | --- |
| **Paleta coherente** | Usas un color primario dominante, uno o dos secundarios y neutros como fondo y texto. |
| **Contraste adecuado** | El texto se lee sin esfuerzo; no usas colores claros sobre fondo claro ni combinaciones que confunden (ej.: rojo sobre verde). |
| **El color no es el único indicador** | Los errores o estados importantes también llevan iconos o texto. |
| **Color consistente** | El mismo color siempre significa lo mismo (el azul, botones primarios). |

**Tipografía**

| Aspecto | Explicación |
| --- | --- |
| **Fuentes legibles y coherentes** | Usas una o dos tipografías, sin mezclas decorativas ni ilegibles; predomina una sans-serif clara. |
| **Jerarquía visual clara** | Se distinguen títulos, subtítulos y texto con tamaño, peso o color. |
| **Texto suficientemente grande** | El cuerpo tiene mínimo 16 px y el interlineado facilita la lectura, sobre todo en móvil. |

**Layout (distribución visual)**

| Aspecto | Explicación |
| --- | --- |
| **Estructura clara** | El diseño tiene partes bien diferenciadas (cabecera, cuerpo, pie…) y secciones alineadas. |
| **Espaciado adecuado** | Hay espacio suficiente entre bloques, botones y textos; nada está apretado ni saturado. |
| **Agrupación de elementos** | Los elementos relacionados están juntos (campos de un formulario, acciones de una tarjeta). |
| **Consistencia visual** | Márgenes, iconos, tamaños de botones y estilos se repiten de forma uniforme. |

**Adaptabilidad y usabilidad**

| Aspecto | Explicación |
| --- | --- |
| **Diseño responsive** | La interfaz se adapta a móvil y escritorio sin romperse ni exigir scroll horizontal. |
| **Botones aptos para móvil** | Se tocan fácilmente con el dedo (mínimo 48×48 px) y están bien separados. |
| **Contenido prioritario visible** | En móvil, lo más importante se muestra sin scroll innecesario (regla 80/20). |
| **Navegación intuitiva** | Menús, iconos y botones se entienden sin explicación adicional. |

> [!tip] Recomendación
> Revisa esta checklist al acabar tu diseño. Si hay más de 4 ❌, reflexiona qué deberías mejorar antes de entregar.
