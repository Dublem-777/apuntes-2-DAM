---
asignatura: DI
tema: 6
tipo: tema
estado: completo
fecha: 2026-10-15
tags:
  - DAM/tema
  - DAM/di/arquitectura-wireframes-prototipado
---

# 6 · Arquitectura de la información, wireframes y prototipado

> [!info] Asignatura
> [[DAM/Desarrollo_de_Interfaces/Indice|Desarrollo de Interfaces]] · Tema 6 · completo
> Fuente: *Unidad 06. Arquitectura de la Información, Wireframes y Prototipado* — Sergi García (actualizado en septiembre de 2025), licencia CC BY-NC-SA. El apartado 13 viene de las fichas resumen (cheat sheets) y los checklists de la unidad.

## Índice del tema

- [[#1. Introducción a la arquitectura de la información y wireframes]] ✅
	- [[#1.1 ¿Por qué son clave la AI y los wireframes?]] ✅
	- [[#1.2 Impacto en la experiencia de usuario]] ✅
	- [[#1.3 Relación con otros conceptos de diseño]] ✅
	- [[#1.4 Ejemplo aplicado - App de biblioteca universitaria]] ✅
	- [[#1.5 Errores comunes al omitir esta fase]] ✅
- [[#2. ¿Qué es la arquitectura de la información (AI)?]] ✅
	- [[#2.1 Objetivos clave de la AI]] ✅
	- [[#2.2 Componentes clave de la AI (modelo de Rosenfeld y Morville)]] ✅
	- [[#2.3 Ejemplo práctico - AI en una app educativa]] ✅
	- [[#2.4 Herramientas para diseñar AI]] ✅
	- [[#2.5 ¿Por qué fracasan algunos proyectos sin AI?]] ✅
- [[#3. Componentes básicos de la arquitectura de la información]] ✅
	- [[#3.1 Organización del contenido]] ✅
	- [[#3.2 Navegación]] ✅
	- [[#3.3 Etiquetado]] ✅
	- [[#3.4 Búsqueda]] ✅
	- [[#3.5 Comparativa - AI buena vs. AI mala]] ✅
	- [[#3.6 Ejemplo de análisis - WhatsApp]] ✅
- [[#4. Mapas de navegación y flujos de usuario]] ✅
	- [[#4.1 Mapa de pantallas]] ✅
	- [[#4.2 Flujo de usuario]] ✅
	- [[#4.3 Diferencias clave]] ✅
	- [[#4.4 Ejemplo integrado - App de reparto de comida rápida]] ✅
- [[#5. ¿Qué es un wireframe?]] ✅
	- [[#5.1 Características esenciales]] ✅
	- [[#5.2 Tipos de wireframes]] ✅
	- [[#5.3 Errores comunes al hacer wireframes]] ✅
	- [[#5.4 Plantilla para wireframes efectivos]] ✅
- [[#6. Elementos comunes en un wireframe]] ✅
	- [[#6.1 Encabezado]] ✅
	- [[#6.2 Menú de navegación]] ✅
	- [[#6.3 Cuerpo principal]] ✅
	- [[#6.4 Botones]] ✅
	- [[#6.5 Campos de formulario]] ✅
	- [[#6.6 Mensajes o alertas]] ✅
	- [[#6.7 Pie de página]] ✅
	- [[#6.8 Plantilla de wireframe completa]] ✅
- [[#7. Buenas prácticas al crear wireframes]] ✅
	- [[#7.1 Empieza simple - baja fidelidad primero]] ✅
	- [[#7.2 Crea varias versiones (exploración de alternativas)]] ✅
	- [[#7.3 Sin color ni imágenes decorativas]] ✅
	- [[#7.4 Piensa en la experiencia del usuario (UX-first)]] ✅
	- [[#7.5 Etiquetado claro y consistente]] ✅
- [[#8. Herramientas para wireframes]] ✅
- [[#9. Del wireframe al prototipo]] ✅
	- [[#9.1 Diferencia entre wireframe, mockup y prototipo]] ✅
	- [[#9.2 Ventajas del prototipado en el diseño iterativo]] ✅
	- [[#9.3 Niveles de fidelidad en prototipos]] ✅
	- [[#9.4 Prototipos en papel vs. digitales]] ✅
- [[#10. Buenas prácticas de prototipado]] ✅
	- [[#10.1 Prototipado progresivo - de simple a interactivo]] ✅
	- [[#10.2 Uso para validar ideas con usuarios reales]] ✅
	- [[#10.3 Testeo temprano sin necesidad de código]] ✅
	- [[#10.4 Ciclos rápidos de iteración y mejora]] ✅
- [[#11. Prototipado con Figma]] ✅
	- [[#11.1 Configuración inicial]] ✅
	- [[#11.2 Crear interacciones básicas]] ✅
	- [[#11.3 Microinteracciones avanzadas]] ✅
	- [[#11.4 Simulación de scroll y overlays]] ✅
	- [[#11.5 Testeo y compartición]] ✅
	- [[#11.6 Plugins útiles para prototipado]] ✅
	- [[#11.7 Buenas prácticas en Figma]] ✅
- [[#12. Prototipado con Flutter]] ✅
	- [[#12.1 ¿Qué es Flutter?]] ✅
	- [[#12.2 Flujo de prototipado con Flutter]] ✅
	- [[#12.3 Ventajas frente a herramientas de diseño (Figma/XD)]] ✅
	- [[#12.4 ¿Cuándo elegir Flutter para prototipar?]] ✅
- [[#13. Ficha resumen y checklist]] ✅
	- [[#13.1 Cheat sheet - Arquitectura de la información (AI)]] ✅
	- [[#13.2 Cheat sheet - Prototipos]] ✅
	- [[#13.3 Checklist - Arquitectura de la información]] ✅
	- [[#13.4 Checklist - Prototipado de interfaces]] ✅
	- [[#13.5 Checklist - Wireframes]] ✅

---

## 1. Introducción a la arquitectura de la información y wireframes

Un porcentaje elevadísimo de usuarios abandona un sitio web o una app si la navegación es confusa (Forrester Research). Por eso, el diseño de interfaces va más allá de la estética: debe resolver problemas de **encontrabilidad, usabilidad y eficiencia**.

### 1.1 ¿Por qué son clave la AI y los wireframes?

1. **Arquitectura de la Información (AI)**: es el esqueleto invisible que determina:
	- Dónde va cada elemento (menús, botones, contenido).
	- Cómo se relacionan las pantallas entre sí.
	- Qué prioriza el usuario en cada contexto.
2. **Wireframes**: son los planos técnicos del diseño, que traducen la AI a una estructura visual clara, sin distracciones estéticas.

> [!warning] Atención
> Si una interfaz fuera un cuerpo humano, la AI sería el sistema nervioso y los wireframes, los huesos. El diseño visual sería la piel.

### 1.2 Impacto en la experiencia de usuario

| Sin AI ni wireframes | Con AI y wireframes |
| --- | --- |
| Menús desorganizados | Rutas de navegación intuitivas |
| Contenido difícil de encontrar | Jerarquía visual clara |
| Reprocesos costosos en desarrollo | Correcciones tempranas y baratas |

### 1.3 Relación con otros conceptos de diseño

1. **Design Thinking**: la AI y los wireframes materializan las ideas generadas en las fases de ideación y prototipado.
2. **Usabilidad**: cumplen principios como la **consistencia** (patrones predecibles) y el **control del usuario** (siempre sabe dónde está).
3. **Accesibilidad**: una buena AI incluye atajos de teclado y rutas redundantes para llegar a un contenido.

### 1.4 Ejemplo aplicado - App de biblioteca universitaria

**Problema inicial**: los estudiantes pierden 15 minutos buscando libros en el catálogo actual.

**Solución con AI y wireframes**:

1. **AI**:
	- Reorganizar las categorías por facultades (no por tipo de libro).
	- Añadir filtros de disponibilidad y ubicación física.
2. **Wireframe**: pantalla de búsqueda con un buscador por título/autor, filtros («Disponibles ahora», «Por facultad») y una lista de libros con su ubicación y disponibilidad.

**Resultado**: tiempo de búsqueda reducido a 2 minutos.

### 1.5 Errores comunes al omitir esta fase

1. **«Directo al diseño visual»**: interfaces bonitas pero ilegibles (ej.: texto blanco sobre fondo amarillo).
2. **Estructuras caóticas**: una app de banca donde «Transferencias» estaba dentro de «Ajustes».
3. **Costes elevados**: corregir errores de navegación en la fase de desarrollo cuesta 10 veces más que en wireframes (IBM Design Study).

---

## 2. ¿Qué es la arquitectura de la información (AI)?

La **Arquitectura de la Información (AI)** es la ciencia de organizar y estructurar información en entornos digitales (webs, apps, software) para que los usuarios puedan:

- ✅ Encontrar lo que necesitan de forma intuitiva.
- ✅ Completar tareas sin frustración.
- ✅ Entender el sistema sin necesidad de manuales.

### 2.1 Objetivos clave de la AI

**1. Facilitar la navegación lógica**

- Creando rutas claras entre contenidos.
- Usando jerarquías visuales (ej.: menús anidados).
- Implementando patrones reconocibles (ej.: carrito de compra siempre arriba a la derecha).
- Ejemplo en LinkedIn: Inicio → Mi Perfil → Editar → «Experiencia» sigue un flujo lógico paso a paso.

**2. Hacer que el usuario encuentre lo que busca sin esfuerzo**

- **Ley de los 3 clics**: cualquier contenido debe estar a un máximo de 3 clics de distancia.
- **Search First vs. Navigation First**: decidir si se prioriza la búsqueda (ej.: Google) o la navegación guiada (ej.: banca online).

**3. Evitar frustraciones por desorden o sobrecarga**

- **Ley de Hick**: menos opciones = decisiones más rápidas. Ejemplo: Dropbox simplificó su menú principal a solo 5 opciones clave.
- **Agrupación por afinidad**: usar *card sorting* para organizar el contenido según la mentalidad del usuario.

**4. Servir de base para wireframes y prototipos**

- **Error común**: saltar la AI y diseñar directamente en Figma o Sketch lleva a pantallas desconectadas entre sí y funciones «perdidas» en lugares incoherentes.

### 2.2 Componentes clave de la AI (modelo de Rosenfeld y Morville)

| Componente | Descripción | Ejemplo en una app de banco |
| --- | --- | --- |
| **Sistemas de organización** | Cómo se clasifica la información (jerárquica, cronológica…). | Cuentas → Tarjetas → Movimientos |
| **Sistemas de etiquetado** | Términos claros para la navegación. | «Transferencias» en vez de «Movimientos de fondos» |
| **Sistemas de navegación** | Menús, *breadcrumbs*, enlaces. | Menú flotante con iconos reconocibles |
| **Sistemas de búsqueda** | Motor de búsqueda y filtros. | Buscar por fecha, monto o beneficiario |

### 2.3 Ejemplo práctico - AI en una app educativa

**Contexto**: plataforma de cursos online para FP.

**Problemas sin AI**:

- Cursos mezclados sin categorías.
- Los estudiantes no ven su progreso.
- El botón de «Certificado» está escondido.

**Solución con AI**:

1. **Organización**: cursos agrupados por familias profesionales (Informática, Sanidad…) y subcategorías por nivel (Básico, Avanzado).
2. **Etiquetado**: cambiar «Módulos» por «Tus cursos» y «Opciones de cuenta» por «Tu perfil».
3. **Navegación**: Inicio → **Tus cursos** (progreso en %) · **Catálogo** (filtros por área) · **Certificados** (acceso directo).
4. **Búsqueda**: barra con autocompletado (ej.: «Excel básico»).

**Resultado**: tiempo para encontrar un curso reducido un **65 %** y aumento del **40 %** en finalización de cursos.

### 2.4 Herramientas para diseñar AI

- **Mapas mentales**: XMind, MindMeister.
- ***Card sorting* digital**: OptimalSort, Maze.
- **Diagramas de flujo**: Lucidchart, Whimsical.

### 2.5 ¿Por qué fracasan algunos proyectos sin AI?

1. **Sesgo del diseñador**: crear estructuras que a ti te parecen lógicas, pero no al usuario.
2. **Falta de pruebas**: no validar con usuarios reales (ej.: adultos mayores frente a nativos digitales).
3. **Copiar a competidores**: sin adaptar a las necesidades específicas de tu audiencia.

> [!note] Importante
> La Arquitectura de la Información es como el aire: cuando es buena, nadie la nota; cuando es mala, todos se ahogan.

---

## 3. Componentes básicos de la arquitectura de la información

Estos cuatro pilares determinan si los usuarios entenderán tu interfaz o se perderán en ella.

### 3.1 Organización del contenido

**¿Qué resuelve?** Cómo agrupar y jerarquizar la información para que sea intuitiva y predecible.

| Tipo | Descripción | Ejemplo | Cuándo usarlo |
| --- | --- | --- | --- |
| **Jerárquico** | Estructura de árbol (padre → hijo). | Inicio → Productos → Zapatos → Deportivos | Apps con categorías claras (e-commerce, educación) |
| **Matricial** | Múltiples criterios de acceso. | Filtrar hoteles por precio, ubicación o valoración | Contenido complejo (viajes, bibliotecas) |
| **Red semántica** | Relaciones no lineales (hipervínculos). | Wikipedia: enlaces entre artículos | Sistemas de conocimiento |

**Error típico**: crear demasiados niveles (Inicio → Cursos → FP → Informática → Programación → Python → Tema 1).

**Solución**: usar accesos directos (barra de búsqueda o «Tus cursos recientes»).

### 3.2 Navegación

| Tipo | Descripción | Ejemplo | Regla de oro |
| --- | --- | --- | --- |
| **Global** | Menú accesible desde cualquier pantalla. | Barra inferior en Instagram | Máximo 5-7 ítems (Ley de Miller) |
| **Local** | Submenús dentro de una sección. | Pestañas en «Configuración de perfil» | Usar pestañas o acordeones |
| **Contextual** | Opciones que aparecen según el contexto. | «Añadir a favoritos» al pulsar un producto | No abusar: puede desorientar |
| **Migas de pan** | Ruta de navegación (Inicio > Cursos > Diseño). | Ideal para webs con profundidad | Incluir en sistemas con más de 3 niveles |

### 3.3 Etiquetado

Claves para un lenguaje claro:

1. **Evitar jerga técnica**: ❌ «Sincronizar ítems» → ✅ «Actualizar lista».
2. **Ser específico**: ❌ «Configuración» → ✅ «Privacidad y seguridad».
3. **Mantener consistencia**: no mezclar «Cerrar sesión» y «Salir».

> [!example] Ejemplo de flujo con buen etiquetado
> Inicio → Mis proyectos → Crear nuevo → Plantillas → Seleccionar.

### 3.4 Búsqueda

Elementos para un buscador eficiente:

1. **Autocompletado**: sugerir «Tarea 1 - Matemáticas» al escribir «mat».
2. **Filtros avanzados**: por fecha, tipo de archivo o estado («Entregado/Pendiente»).
3. **Resultados inteligentes**: priorizar lo más usado (si buscas «examen», mostrar primero los próximos).

> [!example] Ejemplo en una app de biblioteca
> Buscador de libros con filtros: disponibles hoy, por autor (A-Z) o por tema (Ciencias, Arte…).

### 3.5 Comparativa - AI buena vs. AI mala

| Componente | Buena AI | Mala AI |
| --- | --- | --- |
| **Organización** | Cursos agrupados por nivel | Todos los cursos en una lista plana |
| **Navegación** | Menú con iconos reconocibles | Menú desplegable con 20 opciones |
| **Etiquetado** | «Ver tus certificados» | «Descargar ítems de validación» |
| **Búsqueda** | Filtra por fecha de entrega | Solo busca por título exacto |

### 3.6 Ejemplo de análisis - WhatsApp

- **Organización**: jerárquica (Chats → Contactos → Ajustes).
- **Navegación**: pestañas inferiores (Chats, Estados, Llamadas).
- **Etiquetado**: claro («Archivar chat», «Silenciar»).
- **Búsqueda**: filtra chats, pero no mensajes dentro de ellos.
- **Mejora propuesta**: búsqueda semántica (ej.: «mensaje de Ana sobre el proyecto»).

---

## 4. Mapas de navegación y flujos de usuario

Herramientas clave para planificar la experiencia antes del diseño visual.

### 4.1 Mapa de pantallas

**Definición**: diagrama que lista todas las pantallas o estados de una interfaz y sus conexiones.

**¿Por qué es esencial?**

- Evita dejar pantallas «huérfanas» (sin ruta de acceso).
- Ayuda a calcular el alcance del proyecto (¿cuántas pantallas necesita realmente la app?).

**Cómo crearlo**:

1. Listar todas las vistas (incluidos modales y *pop-ups*).
2. Conectar con flechas las relaciones padre-hijo.
3. Agrupar por módulos (ej.: «Perfil», «Configuración»).

**Errores comunes**:

- Olvidar estados de error (ej.: «No hay tareas»).
- No incluir transiciones (¿qué pasa al pulsar «Atrás»?).

### 4.2 Flujo de usuario

**Definición**: secuencia detallada de pasos que sigue un usuario para completar una tarea concreta.

**Tipos clave**:

1. **Flujo ideal** (compra en e-commerce): Home → Buscar producto → Seleccionar talla → Añadir al carrito → Checkout → Pago.
2. **Flujo alternativo** (usuario no registrado): Checkout → Registro obligatorio → Volver al checkout.
3. **Flujo de error** (pago rechazado): Pago fallido → Reintentar o cambiar método.

> [!example] Cómo documentarlo
> **Tarea**: reservar un libro en la biblioteca → Inicio → clic en «Biblioteca» → buscar por título/autor → seleccionar un libro disponible → clic en «Reservar» → confirmar la reserva (modal).

### 4.3 Diferencias clave

| Mapa de pantallas | Flujo de usuario |
| --- | --- |
| Muestra todas las pantallas existentes. | Describe una ruta concreta para una tarea. |
| Visión estática (relaciones). | Visión dinámica (acciones). |
| Herramienta: diagrama de nodos. | Herramienta: diagrama de flujo o *user journey*. |

### 4.4 Ejemplo integrado - App de reparto de comida rápida

**Flujo de usuario («Pedir comida»)**:

1. Home → Buscar «pizza».
2. Seleccionar restaurante → Ver menú.
3. Añadir 1 pizza al carrito → Ver resumen.
4. Clic en «Pagar» → Elegir tarjeta guardada.
5. Confirmar pedido → Pantalla de seguimiento.

**Posibles errores**:

- Restaurante cerrado → mostrar opciones similares.
- Pago rechazado → sugerir otra tarjeta.

> [!note] Importante
> Los mapas y flujos son el GPS del diseño: sin ellos, los usuarios se pierden. Una vez definida la estructura, toca convertirla en wireframes.

---

## 5. ¿Qué es un wireframe?

Un **wireframe** (o «prototipo de baja fidelidad») es un esquema visual que representa la estructura básica de una interfaz, centrándose en:

- La **disposición** de los elementos (botones, menús, contenido).
- La **jerarquía** de la información (qué va primero y qué después).
- La **funcionalidad básica** (cómo interactúan los componentes).

> [!note] Importante
> El wireframe es como el plano de una casa: muestra dónde irán las puertas y ventanas, pero no el color de las paredes ni los muebles.

### 5.1 Características esenciales

**a. Bajo nivel de detalle visual**

- **Qué excluir**: colores (solo escala de grises), imágenes reales (rectángulos con «X») y tipografías estilizadas (una sans-serif genérica como Arial).
- Ejemplo: una cabecera con el logo, un menú ☰ y, en el cuerpo, un título, un bloque de texto y un botón «Guardar».

**b. Formas simples y estándar**

- **Convenciones universales**: ☰ = menú hamburguesa, 🔍 = buscador, «...» = texto truncado.
- **Herramientas rápidas**: lápiz y papel, o *stencils* prediseñados (UI Kit para Balsamiq).

**c. Enfoque en estructura y funcionalidad**

Preguntas clave al diseñar:

- ¿El botón principal es visible?
- ¿El flujo de navegación es lógico?
- ¿Hay espacio suficiente para el contenido real?

**d. Creación y modificación rápidas**

- Tiempos ideales: 5-10 min para un wireframe en papel y 30 min para uno digital (Figma/Balsamiq).
- **Ventaja**: permite iterar 10 versiones en el tiempo que llevaría hacer 1 mockup detallado.

**e. Feedback temprano y objetivo**

- **Pruebas de los 5 segundos**: mostrar el wireframe y preguntar «¿qué acción harías aquí?».
- ***Think-aloud***: pedir al usuario que verbalice su pensamiento mientras interactúa.

> [!example] Caso real
> Dropbox validó su primer MVP (*Minimum Viable Product*) con wireframes en papel antes de programar, ahorrando meses de desarrollo.

### 5.2 Tipos de wireframes

| Baja fidelidad | Alta fidelidad |
| --- | --- |
| Bocetos a mano | Digital con grids y componentes |
| Sin grids precisos | Incluye textos reales |
| Ideal para *brainstorming* | Útil para presentar a clientes |

### 5.3 Errores comunes al hacer wireframes

1. **Añadir detalles prematuros** (colores, logos, imágenes reales):
	- **Riesgo**: sesga el *feedback*, que se centrará en la estética y no en la estructura, el flujo o la usabilidad; es una pérdida de tiempo en una etapa temprana.
	- **Solución**: usar solo escalas de grises, formas geométricas y texto genérico (*Lorem Ipsum*); los logos se representan con un recuadro con una «X».
2. **No considerar la escalabilidad y el contenido real**:
	- **Riesgo**: el diseño se rompe con contenido real (un título de una palabra frente a una frase larga, un menú de 3 ítems frente a uno de 10…).
	- **Solución**: diseñar para el peor de los casos, probar con el contenido más largo, corto y extremo posible y definir reglas de truncado («...» después de X caracteres).
3. **Ignorar estados interactivos y de error**:
	- **Riesgo**: los desarrolladores asumen comportamientos o los diseñadores olvidan flujos críticos, lo que lleva a una mala experiencia de usuario.
	- **Solución**: diseñar y anotar todos los estados posibles de cada componente.

Los wireframes deben ir acompañados de **notas claras y específicas al margen** que describan la funcionalidad, evitando ambigüedades para el desarrollador.

> [!example] Ejemplo de nota al margen (formulario de registro)
> **Campo «Nombre de usuario»**:
> - **Validación**: en tiempo real al salir del campo (`onBlur`); solo permite caracteres alfanuméricos y guiones bajos (`a-z`, `0-9`, `_`).
> - **Estado de éxito**: borde verde + icono de check. Texto: «Nombre disponible».
> - **Estado de error**: borde rojo + icono de cruz. Mensaje específico: «Solo se permiten letras, números y _». El mensaje se vincula al campo con `aria-describedby`.

### 5.4 Plantilla para wireframes efectivos

- **Encabezado**: logo + menú principal (3-5 ítems).
- **Cuerpo**: título claro, contenido prioritario arriba (Ley F de lectura) y llamadas a la acción visibles.
- **Pie**: enlaces secundarios (privacidad, contacto).

> [!example] Ejemplo para una app de clima
> Cabecera con «ClimApp» y buscador de ciudad; cuerpo con «Hoy: 22 °C» y «Lluvia: 10 %»; pie con Inicio, Mapa y Ajustes.

---

## 6. Elementos comunes en un wireframe

Checklist para no olvidar ningún componente clave.

### 6.1 Encabezado

- **Qué incluir**: logo (o espacio reservado), nombre de la app o sección y menú principal (icono ☰ o enlaces).
- Ejemplo: una barra con «EduApp», Inicio y Perfil.

### 6.2 Menú de navegación

- **Tipos**:
	- **Horizontal**: en la cabecera (ej.: Amazon).
	- **Vertical**: *sidebar* (ej.: Slack).
	- **Inferior**: pestañas (ej.: Instagram).
- **Buenas prácticas**: máximo 7 ítems (Ley de Miller) e iconos + texto para mayor claridad.

### 6.3 Cuerpo principal

- **Contenido variable** según la pantalla: listas (tareas, productos), detalles (perfil de usuario) o formularios (registro).
- **Jerarquía visual**: títulos > subtítulos > cuerpo de texto.

### 6.4 Botones

- **Tipos esenciales**: primarios (acción principal: «Guardar»), secundarios («Cancelar») y terciarios (enlaces subrayados).
- **Tamaños mínimos**: 48×48 px para móvil (accesibilidad).

### 6.5 Campos de formulario

- **Elementos básicos**: inputs de texto, selectores (*dropdowns*) y *checkboxes*/radio buttons.
- **Etiquetas obligatorias**: ❌ `[_________]` → ✅ `Nombre: [_________]`.

### 6.6 Mensajes o alertas

- **Tipos**: errores («Contraseña incorrecta»), éxito («Datos guardados») y advertencias («Se borrarán los datos»).
- **Ubicación**: cerca del elemento relacionado (el error, bajo el campo inválido).

### 6.7 Pie de página

- **Contenido típico**: enlaces legales (términos, privacidad), información de contacto y copyright.
- Ejemplo: «© 2025 EduApp · Contacto».

### 6.8 Plantilla de wireframe completa

> [!example] Estructura general
> **Header**: logo, menú ☰ y buscador 🔍. **Main**: título, contenido y botón «OK». **Footer**: Ayuda y Legal.

---

## 7. Buenas prácticas al crear wireframes

### 7.1 Empieza simple - baja fidelidad primero

**¿Por qué?**

- **Evita el sesgo estético**: te centras en la estructura, no en colores o detalles.
- **Ahorra tiempo**: un boceto en papel se hace en 5 minutos frente a horas en digital.

**Técnicas recomendadas**:

- *Sketching* rápido: dibujar 3 versiones en 15 minutos y elegir la mejor.
- Plantillas imprimibles: usar grids prediseñados para mantener proporciones.

### 7.2 Crea varias versiones (exploración de alternativas)

**Métodos para idear**:

- **Crazy 8s**: 8 variantes de una misma pantalla en 8 minutos.
- ***A/B testing* en papel**: probar 2 estructuras con usuarios y comparar el *feedback*.

**Beneficio**: descubrir soluciones innovadoras (menú lateral frente a pestañas inferiores).

### 7.3 Sin color ni imágenes decorativas

**Reglas estrictas**:

- **Escala de grises**: solo negro, blanco y 2-3 tonos de gris para la jerarquía.
- ***Placeholders***: imágenes con un recuadro y una «X» dentro; texto con *Lorem ipsum* o notas breves.
- **Excepción**: el color para indicar estados interactivos (ej.: rojo en mensajes de error).

### 7.4 Piensa en la experiencia del usuario (UX-first)

**Preguntas clave**:

- ¿Qué acción debe realizar el usuario primero?
- ¿El flujo sigue patrones conocidos (carrito → checkout)?
- ¿Hay elementos redundantes o innecesarios?

**Técnicas**:

- **Ley F de lectura**: colocar el contenido clave en las zonas donde el ojo se enfoca primero.
- **Priorización**: usar tamaño y posición para destacar lo importante (botón «Comprar» grande y arriba).

### 7.5 Etiquetado claro y consistente

**Qué incluir**:

- **Nombres de secciones**: «Perfil del usuario», no «Sección 3».
- **Funcionalidad**: anotar comportamientos («Botón "Guardar": valida los campos antes de enviar»).
- **Estados**: especificar *hover*, *active* y *disabled*.

> [!example] Ejemplo de anotaciones
> **Botón «Enviar»**: al hacer clic, validar email → mostrar *spinner* → redirigir a «Éxito». En caso de error, mostrar el mensaje bajo el campo inválido.

---

## 8. Herramientas para wireframes

Selección por tipo de proyecto y fase:

| Herramienta | Ventajas | Desventajas |
| --- | --- | --- |
| **Figma** | Gratis para educación, permite prototipado interactivo y colaboración en tiempo real. | Curva de aprendizaje media. |
| **Balsamiq** | Estilo *sketch-like* (parece dibujado a mano) y librería de componentes UI. | Poco colaborativo y limitado para flujos complejos. |
| **Lápiz y papel** | Sin barreras técnicas y fomenta la creatividad. | Difícil de compartir y editar. |

> [!example] Ejemplo de flujo de trabajo
> Bocetar en papel → digitalizar en Figma → testear con usuarios → iterar.

**Checklist antes de finalizar**:

- ¿Todos los botones están etiquetados?
- ¿Hay consistencia en los nombres de las secciones?
- ¿Se incluyeron estados de error y de éxito?
- ¿El flujo sigue la lógica del usuario (no la del desarrollador)?

---

## 9. Del wireframe al prototipo

### 9.1 Diferencia entre wireframe, mockup y prototipo

| Tipo | Definición | Características | Fidelidad | Herramientas |
| --- | --- | --- | --- | --- |
| **Wireframe** | Esquema estructural básico. | Sin colores ni imágenes; enfoque en la funcionalidad; rápido de crear. | Baja | Papel, Figma, Balsamiq |
| **Mockup** | Versión visual estática. | Colores, tipografía e imágenes reales; sin interacción. | Media-Alta | Figma, Adobe XD, Sketch |
| **Prototipo** | Simulación interactiva. | Permite navegar entre pantallas e incluye microinteracciones (*hover*, clics). | Alta | Figma, Canva, Proto.io |

> [!example] Ejemplo práctico
> **Wireframe**: un dibujo en papel de un formulario de login. **Mockup**: el mismo formulario con colores y tipografía reales. **Prototipo**: permite hacer clic en los campos y simular un inicio de sesión.

### 9.2 Ventajas del prototipado en el diseño iterativo

1. **Identifica errores temprano**: corregir un fallo en prototipo cuesta 10 veces menos que en desarrollo (IBM Design Study). Ejemplo: testear un flujo de compra antes de programarlo.
2. **Feedback real con usuarios**: los usuarios interactúan como si fuera el producto final. Técnica: test *think aloud* (verbalizar acciones).
3. **Ahorra tiempo y recursos**: evita desarrollar *features* que luego se descartan. Caso Airbnb: validaron el cambio del botón «Reservar» con prototipos antes de codificar.
4. **Facilita la comunicación en equipo**: desarrolladores y diseñadores trabajan sobre algo tangible.

### 9.3 Niveles de fidelidad en prototipos

| Nivel | Características | Usos | Herramientas |
| --- | --- | --- | --- |
| **Baja** | Interacciones básicas (enlaces entre pantallas) y diseño en escala de grises. | Testeo inicial de flujos. | PowerPoint, Keynote |
| **Media** | Algunos estilos visuales y transiciones básicas. | Presentación a personas (cliente, inversores…). | Figma, Adobe XD |
| **Alta** | *Pixel-perfect* y microinteracciones (animaciones, gestos). | Validación final antes de desarrollar. | Proto.io, Figma, código |

> [!example] Ejemplo evolutivo
> 1. **Baja fidelidad**: prototipo en papel con enlaces simulados. 2. **Alta fidelidad**: prototipo en Figma con animaciones de carga.

### 9.4 Prototipos en papel vs. digitales

| Aspecto | Prototipos en papel | Prototipos digitales |
| --- | --- | --- |
| **Velocidad** | ✔️ Rápidos (minutos). | ❌ Requieren diseño previo. |
| **Iteración** | ✔️ Fácil modificación. | ❌ Costoso cambiar *assets*. |
| **Interacción** | ❌ Manual (una persona simula los clics). | ✔️ Clics reales (Figma). |
| **Testeo remoto** | ❌ Solo presencial. | ✔️ Se comparte por enlace. |
| **Usuarios** | Ideal para talleres co-creativos. | Perfecto para *feedback* preciso. |

**Técnica híbrida**: **POP App** (*Prototyping on Paper*) permite fotografiar bocetos y convertirlos en prototipos digitales, apoyándose en herramientas como Figma, Canva o asistentes de IA.

---

## 10. Buenas prácticas de prototipado

### 10.1 Prototipado progresivo - de simple a interactivo

Metodología recomendada:

1. **Baja fidelidad** (papel o digital básico): validar estructura y flujo básico. Ejemplo: dibujar pantallas en papel y simular la navegación con post-its.
2. **Media fidelidad** (digital con interacciones simples): añadir navegación entre pantallas (*hotspots*). Herramientas: Figma, Adobe XD.
3. **Alta fidelidad** (interacciones avanzadas): incluir microinteracciones (*hover*, animaciones). Herramientas: Proto.io, Framer.

**Beneficio**: evita invertir tiempo en detalles prematuros.

### 10.2 Uso para validar ideas con usuarios reales

**Técnicas efectivas**:

- **Pruebas de usabilidad remotas**: plataformas como UserTesting o Lookback. Ejemplo: grabar la pantalla mientras un usuario navega por el prototipo.
- **Tarea específica + *think aloud***: pedir al usuario que complete una acción (ej.: «Compra este producto») y verbalice su proceso.

### 10.3 Testeo temprano sin necesidad de código

**Ventajas del prototipado sin código**:

- **Rapidez**: crear un flujo interactivo en horas frente a días de desarrollo.
- **Flexibilidad**: hacer cambios sobre la marcha.

| Herramienta | Mejor para… |
| --- | --- |
| **Figma** | Prototipos web/app |
| **Proto.io** | Interacciones complejas |
| **Framer** | Animaciones avanzadas |

### 10.4 Ciclos rápidos de iteración y mejora

**Proceso iterativo ideal**:

1. Crear el prototipo (1-2 días).
2. Testear con usuarios (3-5 personas).
3. Identificar problemas (ej.: botón no visible).
4. Ajustar el diseño (priorizar los cambios críticos).
5. Repetir cada 1-2 semanas.

**Consejos para iterar eficientemente**:

- **Documentar cambios**: usar notas en Figma o versionado («V1 → V2: botón más grande»).
- **Priorizar**: corregir primero lo que impide completar las tareas clave.

---

## 11. Prototipado con Figma

Guía práctica para crear prototipos interactivos sin código.

### 11.1 Configuración inicial

1. Crear un nuevo proyecto en Figma: `File → New Design File`.
2. Importar los wireframes (si ya existen) o diseñar desde cero.
3. Organizar las pantallas usando *frames* (`F`), con tamaños predefinidos: iPhone 14 (390×844 px), web (1440×1024 px).

> [!tip] Consejo
> Usa grids y *layout guides* (`Ctrl + G`) para alinear elementos.

### 11.2 Crear interacciones básicas

Ejemplo: prototipar un flujo de login.

1. Diseñar 2 pantallas: *Login Screen* (campos de usuario y contraseña) y *Home Screen* (pantalla posterior al login).
2. Conectar pantallas:
	- Seleccionar el botón «Ingresar».
	- Ir a la pestaña **Prototype** (icono de *play*).
	- Arrastrar el conector azul hacia el *Home Screen*.
	- Configurar: **Trigger** `On Click`, **Action** `Navigate To` y **Animation** `Smart Animate` (para una transición suave).

### 11.3 Microinteracciones avanzadas

Ejemplo: efecto *hover* en un botón.

1. Crear un *component* del botón (`Ctrl + Alt + K`).
2. Diseñar dos *variants*: `Default` y `Hover`.
3. En el modo Prototype: **Trigger** `While Hovering` y **Action** `Change To → Variant "Hover"`.

### 11.4 Simulación de scroll y overlays

Para pantallas largas (ej.: perfil de usuario):

1. Crear un *frame* alto (ej.: 2000 px).
2. Habilitar el *scrolling* en Prototype: seleccionar el *frame* → `Scrolling: Vertical`.

Para modales o menús:

1. Diseñar el *overlay* (ej.: `Modal_Login`).
2. Configurar la interacción: **Trigger** `On Click` (botón «Abrir modal»), **Action** `Open Overlay` y **Position** `Center`.

### 11.5 Testeo y compartición

- **Preview local**: `Present` (`Ctrl + Shift + P`).
- **Compartir con *stakeholders***: `Share → Copy Link` (permite comentarios en tiempo real).
- **Testing con usuarios**: usar *Figma Mirror* (app para iOS/Android) o plataformas como UserTesting o Lookback.

### 11.6 Plugins útiles para prototipado

1. **Autoflow**: dibuja flujos entre pantallas automáticamente.
2. **LottieFiles**: inserta animaciones en los prototipos.
3. **Content Reel**: genera texto e imágenes realistas para los prototipos.

### 11.7 Buenas prácticas en Figma

- ✅ **Nombrado claro**: usa convenciones como `Screen_Login`, `Component_Button`.
- ✅ **Versionado**: usa `File → Save as Version` para tener historial.
- ✅ **Documentación**: añade notas en modo *Comment* (`C`).

---

## 12. Prototipado con Flutter

### 12.1 ¿Qué es Flutter?

Flutter es un framework de desarrollo creado por Google para construir aplicaciones móviles, web y de escritorio desde un único código base.

**¿Por qué usarlo para prototipos?**

- **Prototipos funcionales**: no solo muestras diseños, sino que pruebas interacciones reales.
- **Fidelidad alta**: los prototipos se ven y funcionan como una app final.
- **Puente natural a producción**: el mismo prototipo puede convertirse en la app definitiva.

> [!example] Ejemplo
> Un prototipo de app de reservas con navegación entre pantallas, formularios que responden a *inputs* y animaciones básicas.

### 12.2 Flujo de prototipado con Flutter

1. **Diseño visual**: crear la interfaz con *widgets* (botones, listas, menús) y personalizar colores, tipografías y layouts.
2. **Interacciones básicas**: añadir navegación (pasar de login a home) y simular gestos como arrastrar o hacer clic.
3. **Pruebas con usuarios**: instalar el prototipo directamente en dispositivos móviles y observar cómo interactúan con la app real (no solo imágenes).
4. **Iteración rápida**: modificar diseños y funcionalidades en minutos y volver a testear con los cambios.

### 12.3 Ventajas frente a herramientas de diseño (Figma/XD)

| Figma/XD | Flutter |
| --- | --- |
| Prototipos estáticos o interactivos | Prototipos funcionales |
| Ideal para validar *look & feel* | Ideal para validar la experiencia completa |
| Sin código | Código reutilizable en producción |
| Pruebas en simulador | Pruebas en dispositivos reales |

**Caso típico**: usar Figma para el diseño inicial y pasar a Flutter cuando necesites probar formularios que validen datos, *scrolls* complejos o integración con APIs (mostrar datos reales).

### 12.4 ¿Cuándo elegir Flutter para prototipar?

- ✔️ Si tu equipo ya usa Flutter para desarrollo.
- ✔️ Para validar flujos con lógica compleja (ej.: pasarela de pago).
- 🚀 Funcionalidad real (no solo apariencia).
- 🔄 Transición sin fisuras al desarrollo final.
- 📱 Pruebas en dispositivos reales (iOS/Android).

---

## 13. Ficha resumen y checklist

### 13.1 Cheat sheet - Arquitectura de la información (AI)

**¿Qué es la Arquitectura de la Información?**

- Es la disciplina que estructura, clasifica y etiqueta contenidos para que sean fácilmente localizables, comprensibles y utilizables.
- Combina principios de usabilidad, diseño, biblioteconomía y experiencia de usuario.
- Es clave en cualquier interfaz digital: sitios web, apps, intranets, tiendas online…

**Objetivos principales**

- Ayudar a los usuarios a encontrar lo que buscan de forma rápida y lógica.
- Organizar el contenido para que tenga sentido desde el punto de vista del usuario, no solo del negocio.
- Reducir la confusión, los errores de navegación o el abandono de tareas.
- Hacer escalable el sistema de información cuando crece el contenido.

**Componentes fundamentales**

- **Organización**: estructura de contenidos (categorías, jerarquías, taxonomías).
- **Etiquetado**: cómo se nombran las secciones, botones, enlaces o categorías.
- **Navegación**: cómo se mueve el usuario por el sistema (menús, rutas, migas de pan).
- **Búsqueda**: cómo se recupera información concreta (buscador, filtros, autocompletado).

**Tipos de estructuras organizativas**

- **Jerárquica**: contenido en niveles padre-hijo. Muy común en webs institucionales o tiendas online.
- **Secuencial**: el usuario sigue un camino predeterminado paso a paso. Ideal para formularios o procesos.
- **Matricial**: el usuario elige el orden o la combinación (filtros cruzados en buscadores).
- **Hipertextual**: basada en enlaces cruzados sin jerarquía, como Wikipedia o los blogs.

**Principios de diseño en AI**

- **Visibilidad**: lo importante debe estar accesible en pocos clics o *taps*.
- **Consistencia**: la misma lógica en menús, nombres y jerarquías en todo el sistema.
- **Reconocimiento**: las etiquetas deben ser comprensibles y familiares para el usuario.
- **Recuperación**: los usuarios deben poder recuperar fácilmente lo que ya vieron o buscaron.

**Buenas prácticas**

- Piensa en la estructura antes de diseñar pantallas o estilos.
- Organiza el contenido en función de las tareas del usuario, no de la lógica interna del equipo o la empresa.
- Evita categorías abstractas o nombres ambiguos («Otros», «Más cosas»…).
- Realiza pruebas con tarjetas (*card sorting*) para validar cómo agrupan los usuarios la información.
- Incluye migas de pan y rutas claras para ayudar a ubicarse.
- Si hay mucho contenido, ofrece filtros y herramientas de búsqueda avanzadas.

> [!tip] Consejo
> Una buena arquitectura no se nota: solo se nota cuando está mal hecha. Si el usuario se pierde, la AI está fallando.

### 13.2 Cheat sheet - Prototipos

**¿Qué es un prototipo?**

- Es una representación interactiva y simulada de una interfaz digital (web, app, software…).
- Permite experimentar el funcionamiento, el flujo y el comportamiento de una aplicación antes de implementarla en código.
- A diferencia de los wireframes, incluye navegación entre pantallas, botones activos, animaciones o efectos simulados.

**Objetivos del prototipado**

- Explorar cómo se comporta una interfaz en la práctica sin necesidad de programación.
- Detectar errores de flujo, ambigüedad, confusión o pasos innecesarios en tareas comunes.
- Validar ideas de diseño con usuarios reales mediante pruebas de usabilidad.
- Facilitar la comunicación con el cliente o el equipo de desarrollo.

**Tipos de prototipos**

- **Baja fidelidad**: representa las interacciones básicas; puede usarse papel escaneado o wireframes clicables. Ideal para el testeo temprano.
- **Media fidelidad**: añade navegación realista, transiciones básicas y elementos interactivos. No tiene diseño final ni detalles gráficos.
- **Alta fidelidad**: simula la experiencia casi final del producto; incluye colores, tipografía, imágenes, comportamiento dinámico, transiciones y microinteracciones.

**Elementos incluidos en un prototipo**

- Vistas completas o pantallas con todos los elementos funcionales.
- Botones, enlaces o áreas activas con navegación entre pantallas.
- Comportamiento simulado: *pop-ups*, menús desplegables, *scroll*, cambios de estado.
- Mensajes de error, validación y retroalimentación visual.
- Animaciones simples o efectos de transición (según el nivel de fidelidad).

**Buenas prácticas al prototipar**

- **Prototipa solo lo necesario**: no hace falta simular todas las pantallas, solo las clave para validar el flujo.
- **Etiqueta y organiza**: nombra pantallas y conexiones de forma clara para no perderse en proyectos grandes.
- **Reutiliza componentes**: usa bloques repetibles (botones, menús, tarjetas) para mantener la coherencia.
- **Incluye navegación realista**: simula lo que haría una persona real en tareas comunes.
- **Itera con *feedback***: testea con usuarios y ajusta antes de pasar a desarrollo.

> [!tip] Consejo
> No confundas un prototipo con el producto final: su valor está en aprender antes de invertir en programación real.

### 13.3 Checklist - Arquitectura de la información

Marca ✔️ si se cumple claramente el criterio o ❌ si no se aplica o necesita revisión.

**Organización del contenido**

| Aspecto | Explicación |
| --- | --- |
| **Estructura clara y lógica** | La información está agrupada jerárquicamente o según criterios funcionales comprensibles para el usuario. |
| **Categorías bien definidas** | Los contenidos no se repiten ni solapan; cada categoría tiene un propósito claro. |
| **Contenido accesible en pocos clics** | La mayoría del contenido importante se accede en 3 clics o menos desde la página principal. |

**Etiquetado**

| Aspecto | Explicación |
| --- | --- |
| **Nombre de secciones claro** | Los títulos de menús y páginas son comprensibles y describen exactamente su contenido. |
| **Consistencia en los nombres** | El mismo tipo de contenido siempre se nombra de la misma manera en todo el sitio. |
| **Evita términos ambiguos** | No se usan etiquetas vagas como «Otros» o «Varios» sin aclaración adicional. |

**Navegación**

| Aspecto | Explicación |
| --- | --- |
| **Menú principal lógico** | Las secciones del menú se organizan según la prioridad y el flujo del usuario, no del negocio. |
| **Migas de pan o rastro de navegación** | El usuario puede saber en todo momento dónde está y cómo volver. |
| **Navegación entre secciones relacionadas** | Se ofrecen enlaces o sugerencias a contenidos relacionados dentro del flujo de navegación. |

**Búsqueda y recuperación**

| Aspecto | Explicación |
| --- | --- |
| **Buscador disponible** | El sitio o app incluye un sistema de búsqueda accesible desde cualquier pantalla principal. |
| **Resultados relevantes** | El sistema devuelve resultados útiles y priorizados correctamente. |
| **Filtros o categorías adicionales** | Se permite refinar la búsqueda mediante filtros, etiquetas u ordenaciones. |

**Principios de experiencia**

| Aspecto | Explicación |
| --- | --- |
| **Contenido orientado al usuario** | La arquitectura se basa en lo que busca el usuario, no en cómo piensa la organización. |
| **Permite escanear fácilmente** | Los usuarios pueden visualizar rápidamente títulos y jerarquías y ubicarse sin leerlo todo. |
| **Escalable y mantenible** | La estructura permite añadir nuevas secciones o productos sin desorganizar el sistema. |

> [!tip] Consejo
> Si marcas más de 4 ❌, considera reorganizar la arquitectura. Prueba con usuarios reales o revisa con técnicas como *card sorting* o tests de árbol.

### 13.4 Checklist - Prototipado de interfaces

Revisión de los aspectos esenciales para validar un prototipo antes de presentarlo o testearlo.

**Estructura y fidelidad**

| Aspecto | Explicación |
| --- | --- |
| **Representa el flujo completo** | El prototipo cubre las tareas principales del usuario (inicio, navegación, acciones clave…). |
| **Fidelidad adecuada al objetivo** | Es de baja, media o alta fidelidad según la etapa del proyecto; no tiene detalles innecesarios. |
| **Contiene varias pantallas conectadas** | El prototipo simula la navegación real entre diferentes vistas o secciones. |

**Interactividad**

| Aspecto | Explicación |
| --- | --- |
| **Botones o enlaces activos** | Los elementos interactivos funcionan (pasan de una pantalla a otra, abren ventanas…). |
| **Transiciones o animaciones simuladas** | El prototipo incluye algunos efectos o cambios de estado que reflejan la experiencia real. |
| **Elementos dinámicos representados** | Hay simulación de componentes como menús desplegables, campos validados o ventanas emergentes. |

**Claridad y validación**

| Aspecto | Explicación |
| --- | --- |
| **Fácil de usar sin instrucciones** | Un usuario sin explicación puede entender qué hacer y cómo moverse por el prototipo. |
| **Sirve para pruebas de usabilidad** | Está preparado para testear tareas concretas con usuarios reales. |
| **Refleja la jerarquía visual esperada** | Se respetan tamaños, ubicación y proporciones que orientan al usuario (aunque no tenga diseño final). |

**Documentación y feedback**

| Aspecto | Explicación |
| --- | --- |
| **Pantallas nombradas y organizadas** | Las vistas están bien etiquetadas para identificar su rol en el flujo del prototipo. |
| **Componentes reutilizables** | Los elementos repetidos (botones, formularios, menús…) mantienen el mismo diseño y comportamiento. |
| **Incluye anotaciones si es necesario** | Si hay dudas o comportamientos especiales, están explicados mediante notas o comentarios. |

> [!tip] Recomendación
> Usa este checklist antes de enseñar el prototipo a usuarios o clientes. Si no se entienden las acciones, probablemente haya que simplificar o guiar más.

### 13.5 Checklist - Wireframes

Revisa los aspectos clave antes de dar por terminado un wireframe.

**Estructura y composición**

| Aspecto | Explicación |
| --- | --- |
| **Organización clara de los bloques** | Las secciones están separadas lógicamente (cabecera, cuerpo, pie…); el layout es comprensible. |
| **Prioridad visual** | Se refleja claramente qué es más importante (por tamaño, posición o número de elementos). |
| **Uso coherente de rejilla o alineación** | Los elementos están bien alineados entre sí, con márgenes y espaciado constante. |

**Elementos incluidos**

| Aspecto | Explicación |
| --- | --- |
| **Cabecera con navegación o título** | Incluye un lugar reservado para el logo, el nombre del sitio o el menú principal, aunque sea genérico. |
| **Contenido simulado** | El wireframe contiene bloques de texto o imágenes simuladas (líneas, rectángulos, *Lorem ipsum*). |
| **Botones o acciones visibles** | Las zonas de interacción están representadas y etiquetadas (aunque sea genéricamente). |
| **Campos de formulario simulados** | Si hay formularios, los campos están representados como cajas vacías con etiquetas. |

**Claridad y propósito**

| Aspecto | Explicación |
| --- | --- |
| **No hay color ni diseño final** | El wireframe evita detalles visuales innecesarios como colores, imágenes reales o estilos finales. |
| **Se entiende el flujo principal** | Es fácil comprender qué haría el usuario en esta pantalla y cuál sería su siguiente paso. |
| **Se puede explicar sin esfuerzo** | No hace falta justificar cada elemento: el wireframe «se explica solo». |

**Buenas prácticas**

| Aspecto | Explicación |
| --- | --- |
| **Reutiliza componentes comunes** | Se usan patrones coherentes para menús, tarjetas, botones, etc. |
| **Documentación o notas claras** | Se han añadido etiquetas, comentarios o leyendas que explican comportamientos si es necesario. |
| **Preparado para testeo temprano** | Se puede mostrar a otras personas para validar flujo y estructura antes del diseño final. |

> [!tip] Consejo
> Si el wireframe no ayuda a tomar decisiones de diseño o no guía al usuario, probablemente necesita simplificarse o clarificarse.
