---
asignatura: DI
tema: 1-6
tipo: guia
estado: completo
fecha: 2026-11-18
tags:
  - DAM/guia
  - DAM/di/preparacion-examen
---

# Guía de examen · DI temas 1-6

> [!info] Alcance
> [[DAM/Desarrollo_de_Interfaces/Indice|Desarrollo de Interfaces]] · Temas 1–6 · examen **tipo test** con algún **problema corto de wireframes** (dibujar uno o arreglar uno mal hecho).
> Resume lo que hay que saber de cada tema, las cifras que suelen preguntar y las trampas típicas. Cada bloque termina con un desplegable **🔗 Fuente** que lleva al apartado exacto de los apuntes.

> [!tip] Material de preparación
> - 🧠 **Guía** (esta nota): teoría condensada, comparativas y chuleta final.
> - ✅ [[Test de repaso DI temas 1-6]]: 60 preguntas tipo test (10 por tema) con la solución razonada.
> - ✏️ [[Practicos DI temas 1-6]]: problemas de dibujar y arreglar wireframes, flujos y contraste.
> - 🎯 [[Tests de prueba DI temas 1-6]]: las preguntas de los dos tests de prueba de clase, resueltas (el examen serán estas, refinadas).

## Índice

- [[#1. Tema 1 - Planificación de interfaces gráficas]]
- [[#2. Tema 2 - Fundamentos del diseño UI - UX]]
- [[#3. Tema 3 - Design Thinking]]
- [[#4. Tema 4 - Color, tipografía y layout]]
- [[#5. Tema 5 - Patrones de diseño de formularios]]
- [[#6. Tema 6 - Arquitectura de la información, wireframes y prototipado]]
- [[#7. Comparativas que se confunden entre temas]]
- [[#8. Cómo resolver un problema de wireframe]]
- [[#9. Chuleta final]]

---

## 1. Tema 1 - Planificación de interfaces gráficas

### 1.1 GUI, diseñador y objetivos

> [!definition] GUI (*Graphical User Interface*)
> Espacio **visual y funcional** donde el usuario interactúa con un sistema (ventanas, botones, menús, iconos, formularios…). Es visual/táctil, se basa en **metáforas reconocibles** (carpetas, papelera), es **interactiva** y funciona en dispositivos muy distintos.

- Una buena interfaz es **fácil de entender, eficiente, atractiva y accesible**.
- El diseñador hace de **puente** entre el cliente/usuario y los desarrolladores. Perfiles que intervienen:
	- **UX**: investigación, arquitectura de la información, usabilidad.
	- **UI**: aspecto visual e interacción directa.
	- **Front-end**: lo programa.
	- **Cliente/usuario**: da los requisitos y valida.
- **3 objetivos** de una GUI: **facilitar la interacción**, **transmitir información** y **generar confianza**.

### 1.2 Tipos de interfaces

| Tipo | Dispositivo | Interacción | Reto principal |
| --- | --- | --- | --- |
| Escritorio | PC, portátil | Ratón y teclado | Complejidad, multitarea |
| Móvil | Smartphone, tablet | Táctil | Espacio reducido, gestos, una mano |
| Híbrida | Móvil y escritorio (**una sola base de código**: Flutter, React Native, Ionic, KMP) | Táctil y ratón | Rendimiento y sensación nativa |
| AR / VR | Gafas, smartphone | Movimiento, 3D | **Mareos**, ergonomía |
| Gestual | Kinect, sensores | Movimiento corporal | **Precisión**, aprender los gestos |
| Voz | Altavoces (Siri, Alexa) | Comandos de voz | Reconocimiento, contexto, ruido |

> [!warning] Trampas
> - **AR superpone** información al mundo real (Pokémon Go); **VR sustituye** la realidad por un entorno digital.
> - Android es **abierto y personalizable**; iOS es **cerrado y uniforme**.

### 1.3 Usabilidad, UX y métricas

> [!definition] Usabilidad
> Facilidad para **aprender** a usar un sistema, **completar tareas** y hacerlo de forma **satisfactoria y eficiente**.

**5 principios de usabilidad:** facilidad de aprendizaje · eficiencia de uso · **memorabilidad** (volver tras un tiempo sin perderse) · tasa de errores baja · satisfacción.

- **Usabilidad ⊂ UX**. La UX es más amplia: percepciones y emociones **antes, durante y después** del uso (estética, rendimiento, contexto…).

| Métrica | Mide | Ejemplo |
| --- | --- | --- |
| **Eficacia** | % de usuarios que completan la tarea | 8 de 10 → 80 % |
| **Eficiencia** | Tiempo y recursos (clics, pasos) | Menos pasos = más eficiente |
| **Satisfacción** | Opinión del usuario | Cuestionario **SUS**, escala **Likert** |

> [!warning] Eficacia ≠ eficiencia
> **Eficacia** = ¿lo consigue? (porcentaje de éxito). **Eficiencia** = ¿cuánto le cuesta? (tiempo, clics).

### 1.4 Heurísticas de Nielsen

Las **10 heurísticas de Jakob Nielsen** (sabérselas por número y por ejemplo):

| # | Heurística | Ejemplo típico |
| --- | --- | --- |
| 1 | Visibilidad del estado del sistema | Spinner, barra de progreso |
| 2 | Correspondencia sistema–mundo real | Lenguaje del usuario, metáforas (papelera) |
| 3 | Control y libertad del usuario | Deshacer, botón «Cancelar» |
| 4 | Consistencia y estándares | Mismo icono y color para lo mismo |
| 5 | Prevención de errores | Botón desactivado hasta rellenar los campos |
| 6 | Reconocer antes que recordar | Opciones visibles, no comandos ocultos |
| 7 | Flexibilidad y eficiencia | **Atajos** para usuarios avanzados |
| 8 | Estética y diseño minimalista | Nada de sobrecarga |
| 9 | Ayudar a reconocer, diagnosticar y recuperarse de errores | Mensajes claros, no «Error 0x80» |
| 10 | Ayuda y documentación | Ayuda accesible aunque sea fácil |

> [!warning] Trampa
> **5 (prevenir)** evita que el error ocurra; **9 (recuperarse)** ayuda cuando ya ha ocurrido.

### 1.5 Accesibilidad básica

Contraste adecuado · navegación con **teclado y lector de pantalla** · **no depender solo del color** · fuente legible · compatibilidad con **tecnologías asistivas**.

> [!warning] Regla que cae en todos los temas
> El rojo de error **siempre** va acompañado de **icono + texto**.

### 1.6 Gestalt, color, tipografía e iconos

| Gestalt | Idea |
| --- | --- |
| **Proximidad** | Lo cercano se percibe como relacionado |
| **Semejanza** | Lo parecido (forma, color, tamaño) se agrupa |
| **Continuidad** | El ojo sigue líneas y patrones |
| **Figura-fondo** | Separamos el objeto del fondo |
| **Cierre** | La mente completa formas incompletas |
| **Simetría** | Lo simétrico se ve como grupo y agrada |

- **Modelos de color**:
	- **RGB**: aditivo, de luz; el de las pantallas.
	- **HSL**: tono, saturación y luminosidad; sirve para buscar colores armónicos.
	- **HEX**: código hexadecimal para web.
- **Fuentes**:
	- **Serif**, con remates: impreso, formal.
	- **Sans-serif**, sin remates: la más legible en pantalla.
	- **Monoespaciada**: código.
	- **Caligráfica** y **decorativa**: impacto visual por encima de la legibilidad.
- **Iconos** = metáforas visuales (sobre = email, lupa = buscar): simples, universales y coherentes.

### 1.7 Guías de estilo

> [!definition] Guía de estilo
> Normas de **diseño visual e interacción** de un proyecto o marca para garantizar **coherencia** sea quien sea quien diseñe o programe.

- **Incluye**:
	- **Paleta** de colores con sus códigos.
	- **Tipografías**.
	- **Botones**, con sus estados: normal, hover, clic y deshabilitado.
	- **Iconos**.
	- **Componentes**: menús, tarjetas, modales…
	- Y además: espaciado, accesibilidad y animaciones.
- **Ventajas:** coherencia, escalabilidad, reutilización, colaboración y calidad.
- **Ejemplos reales**:
	- **Material Design**: Google.
	- **Fluent UI**: Microsoft.
	- **Human Interface Guidelines (HIG)**: Apple.

### 1.8 Componentes y estructura de ventanas

| | Modal | No modal |
| --- | --- | --- |
| Comportamiento | **Bloquea** el resto hasta cerrarse | Permite seguir usando lo demás |
| Ejemplo | Diálogo de confirmación | Ventana de ayuda, panel flotante |

| | SDI | MDI |
| --- | --- | --- |
| Significa | *Single Document Interface* | *Multiple Document Interface* |
| Cómo | **Un** documento por ventana | **Varios** documentos dentro de una ventana principal |
| Ejemplo | Editor con cada documento en su ventana | IDE o editor gráfico con varios archivos |

Patrones de interacción: **consistencia, feedback y accesibilidad**.

### 1.9 Planificación del diseño y herramientas

Orden de la planificación: **investigación del usuario** (*personas*) → **modelado conceptual** (tareas y estructura lógica) → **flujos de navegación** y diagramas de interacción → **mapa de pantallas** → **wireframes** → **mockups** → **documentación**.

> [!definition] Personas
> Arquetipos ficticios basados en usuarios reales (características, motivaciones, objetivos).

> [!tip] Wireframe vs mockup
> El wireframe es el **plano** de la casa; el mockup es la **foto** de la casa pintada y amueblada.

| Herramienta | Clave para el test |
| --- | --- |
| **Figma** | Web, colaborativa en tiempo real, gratis + suscripción |
| **Adobe XD** | Ecosistema Adobe |
| **Sketch** | **Solo Mac**, de pago, muchos plugins |
| **Pencil Project** | **Código abierto y gratis**, Win/Mac/Linux, sin colaboración |
| **Balsamiq** | Estilo **boceto a mano**, de pago |
| **Canva** | Diseño gráfico general, plantillas |

> [!example]- 🔗 Fuente
> - [[01 - Planificación de interfaces gráficas#1. Introducción y contexto profesional|T1 · 1. Introducción y contexto profesional]]
> - [[01 - Planificación de interfaces gráficas#2.7 Resumen de los distintos tipos de interfaces|T1 · 2.7 Resumen de tipos de interfaces]]
> - [[01 - Planificación de interfaces gráficas#3.1 Definición y principios de usabilidad|T1 · 3.1 Usabilidad]] · [[01 - Planificación de interfaces gráficas#3.3 Métricas de evaluación|3.3 Métricas]] · [[01 - Planificación de interfaces gráficas#3.4 Heurísticas de usabilidad de Jakob Nielsen|3.4 Heurísticas de Nielsen]] · [[01 - Planificación de interfaces gráficas#3.5 Accesibilidad principios básicos|3.5 Accesibilidad]]
> - [[01 - Planificación de interfaces gráficas#4.1 Teoría de la Gestalt aplicada al diseño|T1 · 4.1 Gestalt]] · [[01 - Planificación de interfaces gráficas#4.2 Colorimetría y representación del color|4.2 Color]] · [[01 - Planificación de interfaces gráficas#4.3 Tipografía y legibilidad|4.3 Tipografía]]
> - [[01 - Planificación de interfaces gráficas#5. Guías de estilo|T1 · 5. Guías de estilo]]
> - [[01 - Planificación de interfaces gráficas#6.2 Estructura de ventanas|T1 · 6.2 Ventanas]] · [[01 - Planificación de interfaces gráficas#6.3 Interfaces SDI vs MDI|6.3 SDI vs MDI]]
> - [[01 - Planificación de interfaces gráficas#7. Planificación del diseño de la interfaz|T1 · 7. Planificación]] · [[01 - Planificación de interfaces gráficas#8.2 Comparativa básica funcionalidad y uso educativo|8.2 Comparativa de herramientas]]

---

## 2. Tema 2 - Fundamentos del diseño UI - UX

### 2.1 UI frente a UX

| | UI | UX |
| --- | --- | --- |
| Se ocupa de | Lo **tangible**: colores, tipografía, botones, iconos | Lo **intangible**: emociones, eficiencia, satisfacción |
| Pregunta | ¿**Se ve** bien? | ¿**Funciona** bien? |
| Metáfora | El «rostro»; el **diseñador de interiores** | El «viaje»; el **arquitecto** |
| Restaurante | Presentación del plato, decoración | Espera, trato, sabor, el momento de pagar |
| Proceso | Diseño visual, animaciones, prototipos | Investigación, **wireframes**, testeos |
| Herramientas | Figma, Adobe XD, Sketch, After Effects | Miro, FigJam, Hotjar, UserTesting |

- UI bonita + UX mala = **coche deportivo sin motor**.
- **UX define el «qué» y el «por qué»; UI diseña el «cómo».**
- Flujo de trabajo conjunto: **UX investiga → UI propone → testean juntos → iteran**.
- Error de colaboración: **trabajar en silos**. Caso real: el rediseño de **Snapchat en 2018**.

### 2.2 Los 5 principios de diseño

| Principio | Idea | Error típico |
| --- | --- | --- |
| **Consistencia** | Mismo color/icono para lo mismo | Cambiar el carrito de sitio |
| **Visibilidad del estado** | Feedback, spinner | Formulario que no dice que se está enviando |
| **Control y libertad** | Deshacer, «Cancelar» (puerta de emergencia) | Compra sin poder editar el carrito |
| **Prevención de errores** | Desactivar botón, validar en tiempo real | Errores solo tras enviar |
| **Reconocimiento > recuerdo** | Opciones visibles | Transferencias escondidas en el menú hamburguesa |

> [!tip] Dato
> Corregir un error cuesta **10 veces más** que prevenirlo.

### 2.3 Arquitectura emocional

- El **95 %** de las decisiones de compra son subconscientes.
- **Claves**:
	- **Empatizar**: mapa de empatía y *personas* con emociones.
	- **Experiencias memorables**: microinteracciones, sorpresa y deleite.
	- **Eliminar fricciones**: simplificar flujos, lenguaje humano en lugar de «Error 404».

> [!definition] Fricción
> Cualquier obstáculo que genera frustración: formularios largos, pasos redundantes…

### 2.4 Modelos mentales

> [!definition] Modelo mental
> Representación interna de cómo **cree** el usuario que funciona un sistema, basada en su experiencia previa (disquete = guardar).

- **Metáforas universales**: papelera, carpeta, lupa. **Skeuomorfismo** = imitar objetos reales (la calculadora de Apple).
- **Patrones aprendidos**:
	- ≡ = navegación.
	- Swipe a la izquierda = eliminar.
	- Arrastrar y soltar.
- Romper un patrón **solo si aporta valor** (el scroll infinito de Pinterest).
- *«Si necesitas un tutorial, tu diseño ha fallado»* → jerarquía obvia, **affordances** (elementos que «invitan» a usarse) y agrupación lógica.
- **Fracasos**: el **Ribbon** de Word 2007 y el botón «Crear» de Instagram sustituido por **Reels** en 2020.

### 2.5 Jerarquía visual

- El cerebro juzga una interfaz en **50 ms**.
- **Tamaño = importancia**: el H1 mide **2–3 veces** el texto normal y el CTA es mayor que los botones secundarios.
- Los colores **cálidos** (rojo, naranja) atraen más que los fríos.
- **Patrones de lectura**:
	- **F**: webs con mucho texto.
	- **Z**: landing pages con pocos elementos.
- **Zonas clave**:
	- Arriba a la izquierda: logo y menú.
	- Centro superior: título.
	- Final de la F: los CTA.
- **Errores**: todo compite por la atención, falta de contraste, espaciado inconsistente y **más de 2–3 fuentes**.

### 2.6 Diseño centrado en tareas

- El **55 %** abandona si no encuentra lo que busca en **15 s**.
- **3 pilares**: **contexto de uso** (entrevistas, mapas de calor) · **priorizar** (regla **80/20**: el 20 % de las funciones genera el 80 % del uso) · **minimizar pasos** (cada paso extra resta un **10 %** de conversión).
- Errores: esconder la función principal, información irrelevante, confirmaciones redundantes.

> [!example]- 🔗 Fuente
> - [[02 - Fundamentos del diseño UI - UX#1.1 ¿UI o UX? Diferencias clave|T2 · 1.1 UI o UX]] · [[02 - Fundamentos del diseño UI - UX#1.5 La analogía del restaurante|1.5 Analogía del restaurante]]
> - [[02 - Fundamentos del diseño UI - UX#2. Principios de diseño de interfaces gráficas|T2 · 2. Principios de diseño]]
> - [[02 - Fundamentos del diseño UI - UX#3.2 Claves para diseñar emociones|T2 · 3.2 Claves para diseñar emociones]]
> - [[02 - Fundamentos del diseño UI - UX#4.2 Claves para diseñar con modelos mentales|T2 · 4.2 Modelos mentales]] · [[02 - Fundamentos del diseño UI - UX#4.3 Casos de fracaso por ignorar modelos mentales|4.3 Casos de fracaso]]
> - [[02 - Fundamentos del diseño UI - UX#5.2 Técnicas para dominar la jerarquía visual|T2 · 5.2 Jerarquía visual]] · [[02 - Fundamentos del diseño UI - UX#5.4 Errores comunes que rompen la jerarquía|5.4 Errores de jerarquía]]
> - [[02 - Fundamentos del diseño UI - UX#6.2 Los tres pilares del diseño centrado en tareas|T2 · 6.2 Tres pilares]]
> - [[02 - Fundamentos del diseño UI - UX#7.1 Diferencias clave entre UI y UX|T2 · 7.1 UI vs UX]] · [[02 - Fundamentos del diseño UI - UX#7.4 Flujo ideal de trabajo conjunto|7.4 Flujo de trabajo]]

---

## 3. Tema 3 - Design Thinking

### 3.1 Qué es y cómo es

> [!definition] Design Thinking
> Enfoque **iterativo y humanista** para resolver problemas complejos, que pone las **necesidades reales del usuario** por delante de los supuestos o de las limitaciones técnicas. Lo popularizaron **IDEO** y la **Universidad de Stanford**.

- **5 características**:
	- **Empático**.
	- **Iterativo y no lineal**.
	- **Colaborativo**.
	- **Visual y tangible**.
	- **Orientado a la acción**.
- Lema: *«Ningún prototipo es sagrado»* · *«Fallar rápido y barato»*.
- Frase clave: *«El Design Thinking diseña **lo correcto**; los métodos tradicionales lo diseñan **correctamente**»*.

### 3.2 Las 5 fases

**Empatizar → Definir → Idear → Prototipar → Testear** (se puede volver atrás en cualquier momento).

| Fase | Objetivo | Técnicas |
| --- | --- | --- |
| **1. Empatizar** | Entender las necesidades **reales** | Entrevistas abiertas, observación contextual, **mapa de empatía** (piensa/siente/dice/hace), **User Persona**, Customer Journey Map |
| **2. Definir** | Reformular el problema desde el usuario | **HMW**: «¿Cómo podríamos ayudar a [usuario] a [necesidad] para que [beneficio]?» · **POV**: «[Usuario] necesita [necesidad] porque [insight]» |
| **3. Idear** | Muchas ideas, sin juzgar | **Brainstorming**, **Crazy 8s** (8 ideas en 8 min), **SCAMPER** (sustituir, combinar…), mapas mentales, brainwriting |
| **4. Prototipar** | Materializar rápido y barato | Papel → wireframe → prototipo digital; **Wizard of Oz** |
| **5. Testear** | Validar con usuarios reales | **Think aloud**, **test A/B**, test remoto no moderado, **test de los 5 segundos**, escala del 1 al 5, heatmaps |

> [!warning] Trampas de las fases
> - **Síntoma ≠ problema**: «no completan el registro» es un síntoma; «el registro pide demasiados datos» es el problema.
> - Las preguntas de empatía son **abiertas y sin sesgo**: ❌ «¿Te gustaría una función de…?» → ✅ «¿Cómo resuelves ahora…?».
> - En el testeo cuenta **lo que hacen, no solo lo que dicen**.
> - **Wizard of Oz**: el usuario cree que el sistema es automático, pero hay **una persona detrás** (por ejemplo, un chatbot llevado a mano).
> - **Card sorting** (los usuarios agrupan funciones) sirve para la arquitectura de la información.

### 3.3 Herramientas de colaboración y acción

- **Colaboración**:
	- **Lego Serious Play**.
	- **Brainwriting**: 3 ideas en silencio cada uno.
	- **Crítica en sándwich**: positivo + mejora + positivo.
- **Acción**:
	- **Timeboxing**: 20 min de ideas.
	- **Prototipos en 1 hora**.
	- **Pruebas «guerrilla»**: 5 usuarios en un café.

### 3.4 Design Thinking frente al enfoque tradicional

| Aspecto | Design Thinking | Tradicional |
| --- | --- | --- |
| Enfoque | Usuario final | Requisitos técnicos o de negocio |
| Proceso | Iterativo, flexible | Lineal, secuencial |
| Prototipo | Temprano y barato (post-its) | Final y costoso (MVP completo) |
| Test | Desde el principio, con 5 usuarios | Al final, encuesta a 100 |
| Error | «Fallar rápido es aprender» | «El error es costoso» |
| Úsalo cuando | Problema **ambiguo**, innovación, equipo multidisciplinar | Requisitos **claros y estables**, regulación estricta (banca), migración de datos |

### 3.5 Caso FocusFlow

**FocusFlow** es una plataforma que convierte el estudio en una experiencia motivadora. El problema de partida es la **procrastinación**: las soluciones que ya existían (bloquear distracciones, Pomodoro) descuidan la **motivación intrínseca** y el **aislamiento social**.

| Fase | Qué se hizo |
| --- | --- |
| **Empatizar** | **Diarios reflexivos** (20 participantes durante 2 semanas), **entrevistas semiestructuradas** y **mapas de empatía**. *Insights*: el estudio se vive como algo aislado y sin recompensa inmediata; la sobrecarga de material paraliza; el móvil distrae, pero también conecta; falta reconocimiento de los pequeños logros; hay picos de distracción por la tarde. |
| **Definir** | Síntoma: «rutinas de estudio inconsistentes». **POV**: hacen falta sistemas que den **compañía virtual y gratificación inmediata**. **HMW**: estudio social (1), microobjetivos con feedback (2), móvil como facilitador (3) y gamificación (extra). |
| **Idear** | Ideación colaborativa con «Sí, y…». Ideas elegidas: **salas de estudio virtual pasivo** (HMW 1), **gamificación RPG** con *quests* y XP (HMW 2), **avatar que evoluciona** (HMW 2), **Pomodoro de 25 min con tokens** (HMW 3) y **clanes** (HMW 1 y 2). Extras: un asistente de IA y modos multisensoriales. |
| **Prototipar** | Prototipo **interactivo de alta fidelidad** (Figma, Canva, XD): *onboarding* con avatar y objetivos → pantalla principal (avatar con nivel y XP, botón central de sesión, salas, logros) → sesión minimalista con cuenta atrás → pantalla de celebración al terminar. |
| **Testear** | **10 participantes** con la tarea «completa una sesión de 25 min». Iteraciones: un *marketplace* que aclara qué se gana con XP y tokens, audio pasivo, clanes y anonimato (las salas públicas generaban ansiedad), curvas de progreso mensual y sincronización con el calendario. |

> [!warning] Trampa
> FocusFlow **no** se limita a bloquear el móvil ni a un Pomodoro clásico: **combina** lo social, la gamificación y las recompensas.

> [!example]- 🔗 Fuente
> - [[03 - Introducción al Design Thinking#1. ¿Qué es el Design Thinking?|T3 · 1. Qué es el Design Thinking]] · [[03 - Introducción al Design Thinking#1.2 Esencia del Design Thinking|1.2 Esencia]]
> - [[03 - Introducción al Design Thinking#2. Características del Design Thinking|T3 · 2. Características]] · [[03 - Introducción al Design Thinking#2.7 Comparativa con otros enfoques|2.7 Comparativa]]
> - [[03 - Introducción al Design Thinking#3. Las 5 fases del proceso de Design Thinking|T3 · 3. Las 5 fases]]
> - [[03 - Introducción al Design Thinking#4.4 Corregir errores antes de codificar (testeo)|T3 · 4.4 Testeo]]
> - [[03 - Introducción al Design Thinking#5.1 ¿Cuándo usar cada enfoque?|T3 · 5.1 Cuándo usar cada enfoque]]
> - [[03 - Introducción al Design Thinking#6. Ejemplo detallado de Design Thinking - FocusFlow|T3 · 6. FocusFlow]] · [[03 - Introducción al Design Thinking#6.4 Fase 3 Idear - Generación de soluciones innovadoras|6.4 Idear en FocusFlow]]
> - [[03 - Introducción al Design Thinking#7. Ficha resumen y checklist|T3 · 7. Ficha resumen]]

---

## 4. Tema 4 - Color, tipografía y layout

### 4.1 Los 3 pilares del diseño UI

**Color · Tipografía · Layout y espaciado.**

- El **94 %** juzga la credibilidad de una web por su diseño visual.
- El **80 %** del reconocimiento de marca depende del color.

### 4.2 Color

| Color | Transmite | Uso |
| --- | --- | --- |
| Azul | Confianza, calma | Banca, redes sociales (Facebook, LinkedIn) |
| Rojo | Urgencia, error | Alertas, CTA de urgencia (Netflix) |
| Verde | Éxito, salud | Confirmaciones (WhatsApp, Spotify) |
| Amarillo | Optimismo, advertencia | Avisos |
| Gris | Neutralidad | Fondos, texto secundario |
| Negro | Lujo, sofisticación | Modo oscuro, marcas premium |

- **Una paleta tiene**:
	- **Primario**: la marca.
	- **Secundario**.
	- **Neutros**: fondos y texto.
	- **De estado**: éxito, error y advertencia.
- Regla de oro: **máximo 5 colores** en total, neutros incluidos.
- **Herramientas**: Adobe Color, Coolors.

> [!warning] Contraste WCAG (lo más preguntado)
> - Texto normal: **4.5:1** (nivel AA).
> - Texto grande (≥ 18 px): **3:1**.
> - Componentes de UI (botones) frente a lo que tienen al lado: **3:1**.
> - Herramientas para comprobarlo: **WebAIM Contrast Checker** y el plugin **Stark** de Figma.
> - Combinaciones que hay que evitar: **rojo/verde** (daltonismo) y **amarillo sobre blanco**.

### 4.3 Tipografía

- **Sans-serif** en pantalla.
- **Máximo 2 familias**: por ejemplo, Montserrat para los títulos y Open Sans para el cuerpo.
- Fuentes típicas: **Roboto** (Android), **SF Pro** (iOS), Inter, Open Sans, Montserrat.
- **Escala**:

| Nivel | Tamaño | Peso |
| --- | --- | --- |
| H1 | 24–32 px | Bold |
| H2 | 18–22 px | SemiBold |
| Body | 16–18 px | Regular |
| Footnote | 12–14 px | Light |

- Cuerpo **mínimo 16 px**.
- **Interlineado**:
	- 1,5× en móvil.
	- 1,4× en escritorio.
	- Nunca menos de 1,2×.
- **Alineación**:
	- Texto largo, **a la izquierda**.
	- Centrado, solo en títulos cortos.
	- **Justificado, nunca**: crea «ríos» de espacio en blanco.
- Para jerarquizar se usan tamaño, peso y color; **no se subraya**.

### 4.4 Layout

- **Principios**:
	- **Proximidad**: 8 px dentro de un grupo y ≥ 24 px entre grupos.
	- **Alineación**: **sistema de 8 px**, todo en múltiplos de 8.
	- **Repetición**.
	- **Contraste**.
	- **Espacio en blanco**: no es espacio desperdiciado; reduce la fatiga hasta un 30 %.
- **Grids**:
	- **12 columnas** en web.
	- **4 columnas** en móvil.
	- **8 px grid** en apps.
	- **Baseline grid** para alinear el texto.
- **Layouts comunes**:

| Layout | Ejemplo | Ideal para |
| --- | --- | --- |
| Header–Body–Footer | Google Search | Webs corporativas, blogs, landings |
| Sidebar + contenido | Gmail | Dashboards, apps complejas |
| Tarjetas (*cards*) | Pinterest, Netflix | Catálogos, galerías |
| Full-screen scroll | Producto de Apple (`scroll-snap-type`) | Portfolios, narrativas |

### 4.5 Responsive y mobile-first

- **Responsive**: el diseño **se ajusta** al tamaño de la pantalla.
- **Mobile-first**: una **metodología** que diseña primero para móvil y luego escala.
- **Botones táctiles**:
	- **48×48 px** mínimo.
	- **8–12 px** de separación.
- El **58 %** del tráfico es móvil.
- **Breakpoints**:
	- Móvil: < 768 px.
	- Tablet: 768–1024 px.
	- Escritorio: > 1024 px.
- **Flujo**:
	- Móvil: ☰ + FAB.
	- Tablet: 2 columnas.
	- Escritorio: barra horizontal + grid de 4 columnas.
- **Errores**: toque muerto, **scroll horizontal**, imágenes sin optimizar.

> [!warning] 48 o 44 px
> Los apuntes dan **48×48 px** como mínimo táctil (Apple/Google, WCAG), pero en dos sitios aparece **44×44 px** (componentes UI del Tema 4 y normas de usabilidad del Tema 5). Si una pregunta dice «mínimo recomendado para botones táctiles», la respuesta más repetida es **48×48 px**.

> [!example]- 🔗 Fuente
> - [[04 - Diseño de interfaz de usuario - Colores, tipografía y layout#1.2 Los 3 pilares del UI Design|T4 · 1.2 Los 3 pilares]]
> - [[04 - Diseño de interfaz de usuario - Colores, tipografía y layout#3.1 Psicología del color|T4 · 3.1 Psicología del color]] · [[04 - Diseño de interfaz de usuario - Colores, tipografía y layout#3.2 Creación de paletas de color|3.2 Paletas]] · [[04 - Diseño de interfaz de usuario - Colores, tipografía y layout#3.3 Contraste y accesibilidad|3.3 Contraste]]
> - [[04 - Diseño de interfaz de usuario - Colores, tipografía y layout#4.2 Jerarquía visual|T4 · 4.2 Jerarquía tipográfica]] · [[04 - Diseño de interfaz de usuario - Colores, tipografía y layout#4.3 Espaciado y alineación|4.3 Espaciado y alineación]]
> - [[04 - Diseño de interfaz de usuario - Colores, tipografía y layout#5.1 Principios fundamentales de diseño visual|T4 · 5.1 Principios de layout]] · [[04 - Diseño de interfaz de usuario - Colores, tipografía y layout#5.2 Rejillas (grids)|5.2 Grids]] · [[04 - Diseño de interfaz de usuario - Colores, tipografía y layout#5.3 Layouts comunes|5.3 Layouts comunes]]
> - [[04 - Diseño de interfaz de usuario - Colores, tipografía y layout#6.2 Buenas prácticas para mobile-first|T4 · 6.2 Mobile-first]]
> - [[04 - Diseño de interfaz de usuario - Colores, tipografía y layout#8. Ficha resumen y checklist|T4 · 8. Ficha resumen]]

---

## 5. Tema 5 - Patrones de diseño de formularios

### 5.1 Principios

- **5 principios**:
	- **Claridad**: etiquetas descriptivas y agrupación.
	- **Brevedad**: un formulario de 3 campos se completa un 25 % más que uno de 7 o más.
	- **Flujo lógico**: de lo general a lo específico (personales → contacto → preferencias).
	- **Feedback**.
	- **Accesibilidad**.
- El **67 %** abandona los formularios mal diseñados.

### 5.2 Estructuras

| Patrón | Cuándo | Complejidad |
| --- | --- | --- |
| **Una columna** | Móvil, **< 10 campos**, login/registro | Baja |
| **Wizard (pasos)** | **> 15 campos**, checkout, CV («Paso 2 de 4») | Alta |
| **Campos dependientes** | Jerarquías: País → Provincia → CP | Media |
| **Bloques** | Varias temáticas (datos personales / dirección) | Baja |
| **Autocompletado** | Opciones predefinidas (ciudades); hasta un 30 % más rápido | Media |

### 5.3 Tipos de campo

- **Checkbox**: opciones **independientes**; se pueden marcar varias y admite un estado **indeterminado**.
- **Radio**: opciones **excluyentes**; solo se elige una.
- **Desplegable**:
	- Con más de 100 ítems → **virtualización**.
	- En listas largas → **búsqueda interna**.
- **Contraseña**: barra de fortaleza, poder ver lo escrito, sugerencias para mejorarla.
- **Fecha**:
	- Modal en móvil, *inline* en escritorio.
	- En rangos, el inicio no puede ser posterior al fin.
	- Formato según la región.
- **Archivos**: previsualización, progreso y control de errores (tamaño, tipo).
- **Inputs móviles**:
	- `email` saca un teclado con @.
	- `tel` saca el teclado numérico.
	- `date` abre el selector nativo.
	- `search` pone un botón «Buscar» en el teclado.
- **Patrones emergentes** (el futuro de los formularios):
	- **Voz a texto**: dictado con puntuación automática.
	- **Reconocimiento de imágenes**: extraer el texto de fotos de documentos.
	- **Autocompletado con IA**: sugerir respuestas según el contexto.
	- **Validación proactiva**: corregir el error antes de que se produzca.

### 5.4 Feedback y validación

| Momento | Para qué | Ejemplo |
| --- | --- | --- |
| **Durante la escritura** | Validaciones simples (longitud) | Contador de caracteres |
| **Al perder el foco (*blur*)** | Formato | Email con @ |
| **Al enviar** | Validación de servidor | «Usuario ya registrado» |

> [!warning] Trampa: los apuntes dan dos versiones
> - **Feedback inline (5 · 6.1)**: las validaciones **simples** (longitud, formato) van **durante la escritura** y las **complejas** (disponibilidad del usuario) **al perder el foco**. Es la que cayó en el test de prueba (P53).
> - **Tabla de validación (5 · 6.5)**: durante la escritura, la longitud; al perder el foco, el **formato** (email); al enviar, el servidor («Usuario ya registrado»).
> - **Normas de usabilidad (5 · 4.2)**: el formato se valida en *blur* y en tiempo real **solo lo imprescindible** (disponibilidad).
>
> Si la pregunta dice «simples frente a complejas», usa la del 6.1. Si pregunta por los tres momentos (escritura, foco, envío), usa la tabla del 6.5.

- **Feedback inline**: junto al campo, con color + icono + texto específico. **Feedback global**: resumen encima del botón de envío, con enlaces a los campos que fallan.
- **Colores**:
	- Error: `#DC3545`.
	- Éxito: `#28A745`.
	- Advertencia: `#FFC107`.
- **Mensajes**: sin jerga y con la solución. ❌ «Campo inválido» → ✅ «El email debe contener @».

### 5.5 Microinteracciones

- **Estados del botón**:
	- Normal.
	- Hover/Focus.
	- Active.
	- **Loading**: «Enviando…», color desaturado y spinner; **evita los clics repetidos**.
	- Éxito: «¡Enviado!».
	- Error: «Reintentar».
- Las transiciones duran **300–500 ms**.
- **Error leve** → *shake* de 5 px.
- **Pasos**:
	- Los hechos llevan ✓.
	- El actual va resaltado.
	- Los futuros, desaturados.
- **Skeletons** mientras cargan los campos dependientes.

### 5.6 Mobile-first y accesibilidad

- **Mobile-first**:
	- Una columna.
	- **Labels encima** del campo, no al lado.
	- ≥ 24 px entre campos.
	- Inputs de **48 px** de alto y botones de **56 px**.
	- Ancho del 100 % en móvil y de 400–500 px como máximo en escritorio.
- **Accesibilidad**:
	- `<label for>` + `id`.
	- **El placeholder no es una etiqueta**: es solo un ejemplo.
	- `<fieldset>` + `<legend>` para agrupar.
	- **ARIA**:
		- `aria-required` para los campos obligatorios.
		- `aria-invalid` + `aria-live="polite"` para los errores dinámicos.
		- `aria-describedby` para las instrucciones y los mensajes.
	- Hay que evitar:
		- `div` usado como botón.
		- Validar solo con color.
		- *Timeouts* sin aviso.
	- El texto debe poder ampliarse al **200 %** sin romperse.
	- Hay que ofrecer una alternativa a los CAPTCHA.

### 5.7 Nomenclatura universal

- **Formato**: `prefijo_nombre_estado`, en **`snake_case`**.
- **Prefijos**:
	- `btn_` botón.
	- `txt_` campo de texto.
	- `lbl_` etiqueta.
	- `chk_` checkbox.
	- `swt_` switch.
	- `dd_` dropdown.
	- `ico_` icono.
	- `msg_` mensaje.
- **Sufijos**: `_disabled`, `_hover`, `_active`, `_error`, `_small`.
- **Ejemplos**: `btn_submit_disabled`, `txt_password_error`.

> [!example]- 🔗 Fuente
> - [[05 - Patrones de diseño de formularios#2. Principios generales de diseño de formularios|T5 · 2. Principios generales]]
> - [[05 - Patrones de diseño de formularios#3.6 Comparativa de patrones|T5 · 3.6 Comparativa de patrones]]
> - [[05 - Patrones de diseño de formularios#4.1 Normas de accesibilidad (WCAG 2.1)|T5 · 4.1 WCAG 2.1]] · [[05 - Patrones de diseño de formularios#4.2 Normas de usabilidad|4.2 Normas de usabilidad]]
> - [[05 - Patrones de diseño de formularios#5.2 Componentes de selección|T5 · 5.2 Componentes de selección]]
> - [[05 - Patrones de diseño de formularios#5.5 Consideraciones multiplataforma|T5 · 5.5 Patrones emergentes]]
> - [[05 - Patrones de diseño de formularios#6.1 Feedback inline (junto al campo)|T5 · 6.1 Feedback inline]] · [[05 - Patrones de diseño de formularios#6.5 Validación en tiempo real vs. post-envío|6.5 Validación]] · [[05 - Patrones de diseño de formularios#6.6 Ejemplo de flujo completo|6.6 Flujo completo]]
> - [[05 - Patrones de diseño de formularios#7.1 Botón que cambia a «Enviando...»|T5 · 7.1 Botón «Enviando…»]]
> - [[05 - Patrones de diseño de formularios#8.3 Inputs adaptados al tipo de dato|T5 · 8.3 Inputs por tipo de dato]]
> - [[05 - Patrones de diseño de formularios#9.2 Compatibilidad con lectores de pantalla|T5 · 9.2 Lectores de pantalla]]
> - [[05 - Patrones de diseño de formularios#10.1 Convenciones generales multiplataforma|T5 · 10.1 Nomenclatura]]

---

## 6. Tema 6 - Arquitectura de la información, wireframes y prototipado

### 6.1 Arquitectura de la información (AI)

> [!definition] Arquitectura de la información
> Organizar y estructurar la información de un entorno digital para que el usuario **encuentre** lo que busca, **complete tareas** y **entienda** el sistema sin manuales.

> [!tip] Metáfora del cuerpo humano
> AI = **sistema nervioso** · wireframe = **huesos** · diseño visual = **piel**.

- **Leyes**:
	- **Ley de los 3 clics**: todo debe estar a 3 clics como máximo.
	- **Ley de Hick**: cuantas menos opciones, más rápida es la decisión.
	- **Ley de Miller**: la navegación global tiene **5–7 ítems**, como mucho 7.
- **Search first** (Google) frente a **navigation first** (banca).
- **4 componentes** de la AI, según **Rosenfeld y Morville**: **organización · etiquetado · navegación · búsqueda**.

| Organización | Cómo | Ejemplo |
| --- | --- | --- |
| **Jerárquica** | Árbol padre → hijo | Inicio → Productos → Zapatos |
| **Matricial** | Varios criterios a la vez | Filtrar hoteles por precio y ubicación |
| **Red semántica / hipertextual** | Enlaces no lineales | Wikipedia |
| **Secuencial** | Camino paso a paso | Formularios, procesos |

| Navegación | Qué es | Ejemplo / regla |
| --- | --- | --- |
| **Global** | Visible desde cualquier pantalla | Barra inferior de Instagram, 5–7 ítems |
| **Local** | Submenú dentro de una sección | Pestañas de «Configuración» |
| **Contextual** | Opciones según el contexto | «Añadir a favoritos» |
| **Migas de pan** | La ruta recorrida | Inicio > Cursos > Diseño; para **más de 3 niveles** |

- **Etiquetado**:
	- Sin jerga: «Actualizar lista» mejor que «Sincronizar ítems».
	- Específico: «Privacidad y seguridad» mejor que «Configuración».
	- Consistente: no mezclar «Cerrar sesión» con «Salir».
	- Sin etiquetas vagas como «Otros».
- **Herramientas**:
	- Mapas mentales: XMind.
	- **Card sorting**: OptimalSort.
	- Diagramas de flujo: Lucidchart, Whimsical.

### 6.2 Mapa de pantallas frente a flujo de usuario

| Mapa de pantallas | Flujo de usuario |
| --- | --- |
| **Todas** las pantallas y sus conexiones | La ruta concreta de **una tarea** |
| Visión **estática** (relaciones) | Visión **dinámica** (acciones) |
| Diagrama de nodos | Diagrama de flujo / *user journey* |
| Evita pantallas **huérfanas** | Tipos: **ideal**, **alternativo** (sin registrar) y **de error** (pago rechazado) |

Error típico del mapa: olvidar los **estados de error** («No hay tareas») y qué pasa al pulsar «Atrás».

### 6.3 Wireframes

> [!definition] Wireframe
> Esquema visual de **baja fidelidad** que muestra la **disposición**, la **jerarquía** y la **funcionalidad básica** de una pantalla. Es el **plano** de la casa.

- **Reglas**:
	- **Escala de grises**, con 2–3 tonos.
	- Las imágenes son **rectángulos con una X**.
	- Fuente genérica.
	- Texto *Lorem ipsum*.
	- Iconos convencionales: ☰ y 🔍.
- **Excepción al color**: se puede usar para los **estados interactivos**, como el rojo de error.
- **Tiempo**: 5–10 min en papel y unos 30 min en digital.
- **Elementos**:
	- **Encabezado**: logo, nombre, menú.
	- **Menú de navegación**: horizontal, sidebar o inferior, **≤ 7 ítems**, con icono + texto.
	- **Cuerpo**.
	- **Botones**:
		- Primario.
		- Secundario.
		- Terciario (un enlace).
		- 48×48 px.
	- **Campos con etiqueta**: ❌ `[____]` → ✅ `Nombre: [____]`.
	- **Mensajes**, cerca del elemento al que se refieren.
	- **Pie**: legal, contacto, ©.
- **Errores típicos**:
	- **Detalles prematuros** (color, logos): desvían el feedback hacia la estética.
	- **No pensar en el contenido real**: hay que diseñar para el peor caso y definir el truncado con «…».
	- **Olvidar los estados interactivos y de error**.
- Van con **notas al margen** que explican la validación, los estados de éxito y error y `aria-describedby`.
- **Buenas prácticas**:
	- Baja fidelidad primero.
	- **Varias versiones**: Crazy 8s, A/B en papel.
	- **UX-first**: Ley F, CTA grande y arriba.
	- Etiquetado claro: «Perfil del usuario», no «Sección 3».

### 6.4 Wireframe, mockup y prototipo

| | Wireframe | Mockup | Prototipo |
| --- | --- | --- | --- |
| Qué es | Esquema estructural | Versión visual **estática** | Simulación **interactiva** |
| Color e imágenes | No | Sí | Sí, según la fidelidad |
| Interacción | No | **No** | **Sí** (clics, hover, transiciones) |
| Fidelidad | Baja | Media-alta | Baja a alta |
| Herramientas | Papel, Balsamiq, Figma | Figma, XD, Sketch | Figma, Proto.io, Framer |

**Niveles de fidelidad de un prototipo:**

- **Baja**: enlaces entre pantallas en gris (PowerPoint, papel).
- **Media**: algunos estilos y transiciones; se enseña al cliente (Figma, XD).
- **Alta**: *pixel-perfect* con microinteracciones; es la validación final (Proto.io, código).

- **Papel**: rápido y fácil de cambiar, pero alguien tiene que simular los clics y solo se prueba en persona.
- **Digital**: clics reales y se comparte con un enlace.
- **Técnica híbrida**: **POP** (*Prototyping on Paper*), que convierte fotos de bocetos en un prototipo.
- **Ciclo de iteración**:
	- Prototipo en 1–2 días.
	- Prueba con **3–5 usuarios**.
	- Corregir primero lo que impide completar las tareas.
	- Repetir cada 1–2 semanas.

### 6.5 Figma y Flutter

- **Figma**:
	- **Frames** (`F`): iPhone 14 mide 390×844 y la web, 1440×1024.
	- **Conexiones**: Trigger `On Click` → Action `Navigate To` → Animation `Smart Animate`.
	- **Hover**: componente (`Ctrl+Alt+K`) con **variants** y la interacción `While Hovering` → `Change To`.
	- **Modales**: `Open Overlay`.
	- **Scroll**: `Scrolling: Vertical`.
	- **Probar**: `Present` y **Figma Mirror**.
	- **Plugins**: Autoflow (flujos), LottieFiles (animaciones), Content Reel (contenido realista).
	- **Nombres**: `Screen_Login`, `Component_Button`.
- **Flutter**:
	- Framework de Google con **un solo código** para móvil, web y escritorio.
	- Hace prototipos **funcionales** que se prueban en **dispositivos reales** y se reutilizan en producción.
	- Conviene cuando hay **lógica compleja** (pasarela de pago, APIs) o el equipo ya usa Flutter.
	- Figma sirve para validar el *look & feel*; Flutter, para validar la experiencia completa.

> [!example]- 🔗 Fuente
> - [[06 - Arquitectura de la información, wireframes y prototipado#1.1 ¿Por qué son clave la AI y los wireframes?|T6 · 1.1 Por qué son clave]]
> - [[06 - Arquitectura de la información, wireframes y prototipado#2.1 Objetivos clave de la AI|T6 · 2.1 Objetivos de la AI]] · [[06 - Arquitectura de la información, wireframes y prototipado#2.2 Componentes clave de la AI (modelo de Rosenfeld y Morville)|2.2 Rosenfeld y Morville]]
> - [[06 - Arquitectura de la información, wireframes y prototipado#3.1 Organización del contenido|T6 · 3.1 Organización]] · [[06 - Arquitectura de la información, wireframes y prototipado#3.2 Navegación|3.2 Navegación]] · [[06 - Arquitectura de la información, wireframes y prototipado#3.3 Etiquetado|3.3 Etiquetado]]
> - [[06 - Arquitectura de la información, wireframes y prototipado#4.3 Diferencias clave|T6 · 4.3 Mapa vs flujo]]
> - [[06 - Arquitectura de la información, wireframes y prototipado#5.1 Características esenciales|T6 · 5.1 Wireframe]] · [[06 - Arquitectura de la información, wireframes y prototipado#5.3 Errores comunes al hacer wireframes|5.3 Errores en wireframes]]
> - [[06 - Arquitectura de la información, wireframes y prototipado#6. Elementos comunes en un wireframe|T6 · 6. Elementos de un wireframe]] · [[06 - Arquitectura de la información, wireframes y prototipado#7. Buenas prácticas al crear wireframes|7. Buenas prácticas]]
> - [[06 - Arquitectura de la información, wireframes y prototipado#9.1 Diferencia entre wireframe, mockup y prototipo|T6 · 9.1 Wireframe, mockup y prototipo]] · [[06 - Arquitectura de la información, wireframes y prototipado#9.3 Niveles de fidelidad en prototipos|9.3 Fidelidad]] · [[06 - Arquitectura de la información, wireframes y prototipado#9.4 Prototipos en papel vs. digitales|9.4 Papel vs digital]]
> - [[06 - Arquitectura de la información, wireframes y prototipado#11.2 Crear interacciones básicas|T6 · 11.2 Interacciones en Figma]] · [[06 - Arquitectura de la información, wireframes y prototipado#12.3 Ventajas frente a herramientas de diseño (Figma/XD)|12.3 Flutter vs Figma]]
> - [[06 - Arquitectura de la información, wireframes y prototipado#13.5 Checklist - Wireframes|T6 · 13.5 Checklist de wireframes]]

---

## 7. Comparativas que se confunden entre temas

| Pareja | Diferencia en una línea |
| --- | --- |
| Usabilidad / UX | La usabilidad (fácil y eficiente) es una **parte** de la UX (toda la experiencia) |
| UI / UX | UI = cómo se ve (interiorista) · UX = cómo funciona (arquitecto) |
| Eficacia / eficiencia | Eficacia = % de éxito · eficiencia = tiempo y clics |
| Modal / no modal | El modal **bloquea**; el no modal deja seguir trabajando |
| SDI / MDI | Un documento por ventana / varios dentro de una principal |
| AR / VR | Superpone / sustituye la realidad |
| Responsive / mobile-first | Se adapta solo (resultado) / diseñar el móvil primero (método) |
| Checkbox / radio | Varias opciones independientes / una sola excluyente |
| HMW / POV | «¿Cómo podríamos…?» / «[Usuario] necesita… porque…» |
| Mapa de pantallas / flujo de usuario | Todas las pantallas (estático) / una tarea (dinámico) |
| Wireframe / mockup / prototipo | Estructura gris / visual estático / interactivo |
| Prevención (heurística 5) / recuperación (heurística 9) | Evitar el error / ayudar a salir de él |
| Placeholder / label | Ejemplo que desaparece / etiqueta permanente y obligatoria |
| Navegación global / local / contextual | En toda la app / dentro de una sección / según lo que pulses |
| Ley de Hick / Ley de Miller | Menos opciones, decisión más rápida / 5–7 ítems en el menú |

> [!warning] Las fidelidades de los prototipos según el tema
> - **Tema 3**: baja = papel y storyboards; **media = maquetas digitales estáticas** (Figma, XD); alta = maquetas interactivas; y aparte, Wizard of Oz.
> - **Tema 6**: baja = enlaces básicos en gris; media = algunos estilos y transiciones; alta = *pixel-perfect* con microinteracciones.
> - En los dos casos, **cuanta más fidelidad, más detalle visual e interacción**. El **wireframe** es siempre de baja fidelidad.

---

## 8. Cómo resolver un problema de wireframe

Si piden **dibujarlo**, sigue este orden, que se corresponde con el checklist de wireframes del Tema 6:

1. **Marco del dispositivo**: móvil (vertical, una columna) o web (cabecera + cuerpo + pie, grid).
2. **Encabezado**: `[X] logo`, título de la pantalla, ☰ o enlaces y 🔍 si hay búsqueda.
3. **Cuerpo**, en orden de prioridad (Ley F):
	- El **título** primero.
	- Después el contenido clave.
	- El **CTA principal grande** y visible.
4. **Formularios**:
	- Una columna.
	- **Label visible encima** de cada campo.
	- Agrupar en bloques.
	- Botón primario + secundario («Cancelar»).
5. **Navegación**: barra inferior o menú con **≤ 7 ítems**, icono + texto.
6. **Mensajes y estados**: dónde aparece el error (bajo el campo), el estado vacío y la carga.
7. **Pie** (en web): legal y contacto.
8. **Notas al margen** numeradas: qué hace cada botón, validaciones y estados.
9. **Nada de color ni imágenes reales**: rectángulo con X y *Lorem ipsum*.

Si piden **arreglarlo**, repasa esta lista de fallos típicos:

- [ ] ¿Hay campos **sin etiqueta** o con un placeholder como única etiqueta?
- [ ] ¿El **CTA principal** está escondido, es pequeño o compite con otros?
- [ ] ¿Tiene **colores, logos o fotos reales**? En un wireframe sobran.
- [ ] ¿El menú tiene **más de 7 ítems** o etiquetas vagas («Otros», «Sección 3»)?
- [ ] ¿Hay **errores comunicados solo con color**, o sin mensaje junto al campo?
- [ ] ¿Faltan los **estados** de error, vacío o carga?
- [ ] ¿Es un formulario a **varias columnas en móvil** o con un orden ilógico (código postal antes que la dirección)?
- [ ] ¿Los **botones son pequeños** (< 48 px) o están pegados?
- [ ] ¿Falta una **salida**: «Cancelar», «Atrás»? (control y libertad)
- [ ] ¿La **función principal** está escondida en ☰?
- [ ] ¿Hay **más de 3 clics** hasta la tarea clave, o no hay migas de pan con más de 3 niveles?
- [ ] ¿Están **desalineados** o tienen un espaciado incoherente?

> [!example]- 🔗 Fuente
> - [[06 - Arquitectura de la información, wireframes y prototipado#5.4 Plantilla para wireframes efectivos|T6 · 5.4 Plantilla para wireframes]] · [[06 - Arquitectura de la información, wireframes y prototipado#6.8 Plantilla de wireframe completa|6.8 Plantilla completa]]
> - [[06 - Arquitectura de la información, wireframes y prototipado#7.5 Etiquetado claro y consistente|T6 · 7.5 Etiquetado y anotaciones]]
> - [[06 - Arquitectura de la información, wireframes y prototipado#13.5 Checklist - Wireframes|T6 · 13.5 Checklist de wireframes]]
> - [[05 - Patrones de diseño de formularios#11.9 Checklist de evaluación|T5 · 11.9 Checklist de formularios]]

---

## 9. Chuleta final

| Dato | Valor |
| --- | --- |
| Contraste del texto normal (WCAG AA) | **4.5:1** |
| Contraste del texto grande (≥ 18 px) y de los componentes UI | **3:1** |
| Área táctil mínima | **48×48 px** (a veces se cita 44×44) |
| Separación entre botones táctiles | 8–12 px |
| Altura de input / botón en formulario móvil | 48 px / 56 px |
| Sistema de espaciado | Múltiplos de **8 px** |
| Grid web / móvil | **12** / **4** columnas |
| Cuerpo de texto mínimo | **16 px** |
| Interlineado | 1,5× en móvil, 1,4× en escritorio, nunca < 1,2× |
| Familias tipográficas | **Máximo 2** (errores con más de 2–3) |
| Colores de la paleta | **Máximo 5**, neutros incluidos |
| Ítems del menú global | **5–7** (Ley de Miller) |
| Profundidad máxima | **3 clics** |
| Migas de pan | Con más de 3 niveles |
| Una columna / wizard | < 10 campos / > 15 campos |
| Usuarios en un test rápido | 5 (guerrilla) · 3–5 por iteración |
| Crazy 8s | 8 ideas en 8 minutos |
| Transiciones de microinteracción | 300–500 ms |
| Breakpoints | Móvil < 768 · tablet 768–1024 · escritorio > 1024 |
| Juicio de una interfaz | 50 ms |
| Prevenir frente a corregir | Corregir cuesta 10 veces más |
| Regla de priorización | 80/20 |

**Datos y casos reales** (el examen pregunta porcentajes y ejemplos concretos)

| Tema | Dato o caso | Valor |
| --- | --- | --- |
| 2 | Abandonan una app si no encuentran lo que buscan en **15 s** | **55 %** (Google) |
| 2 | No vuelven a un sitio tras una mala experiencia | 88 % |
| 2 | Decisiones de compra subconscientes | 95 % |
| 2 | Abandonan una web si cuesta escanear la información | 94 % (NNGroup) |
| 2 | Conversión que se pierde con cada paso extra en un formulario | 10 % (Baymard) |
| 2 | Velocidad a la que se procesa una imagen frente al texto | 60 000 veces más rápido |
| 2 | Rediseño de Snapchat (2018) | 1,2 millones de quejas y −25 % de ingresos |
| 3 | Proyectos digitales que fallan por no entender al usuario | **70 %** |
| 3 | Errores de diseño por no entender al usuario | 85 % (NNGroup) |
| 3 | Corregir en el prototipo frente a en desarrollo | Un 90 % más barato (IBM) |
| 3 | Retención de las interfaces basadas en la empatía | +60 % (Adobe) |
| 3 | Airbnb con anfitriones reales en el rediseño | +30 % de reservas |
| 4 | Juzgan la credibilidad de una web por su diseño visual | 94 % (Stanford) |
| 4 | Reconocimiento de marca que depende del color | 80 % |
| 4 | Tráfico web que llega desde el móvil | 58 % |
| 4 | Airbnb con colores cálidos y tipografía clara | +25 % de reservas |
| 4 | Reducción de la fatiga visual gracias al espacio en blanco | Hasta un 30 % |
| 5 | Abandonan los formularios mal diseñados | 67 % |
| 5 | Población con discapacidad (OMS) | 15 % |
| 5 | Formularios de 3 campos frente a 7 o más | +25 % de completitud (HubSpot) |
| 5 | Autocompletado | Hasta un 30 % más rápido |
| 5 | Usuarios con discapacidad visual que abandonan por etiquetas mal hechas | 62 % (WebAIM 2023) |
| 6 | Corregir la navegación en desarrollo frente a en wireframes | 10 veces más caro (IBM) |
| 6 | App de la biblioteca universitaria | Búsqueda de 15 min a 2 min |
| 6 | App educativa de FP | −65 % de tiempo para encontrar un curso y +40 % de finalización |

> [!warning] Cifras que se cruzan
> - **55 %** son los usuarios que abandonan la app en 15 s (Tema 2); **70 %** son los proyectos que fallan (Tema 3). En el test de prueba el 70 % aparece como opción falsa para la pregunta de los 15 s.
> - Hay dos **94 %**: el de escaneo (Tema 2) y el de credibilidad (Tema 4).
> - Airbnb aparece con **+25 %** (UI, Tema 4) y **+30 %** (anfitriones, Tema 3).

**Ejemplos reales que suelen preguntar:**
- Gmail deja recuperar un email borrado durante **30 s** (control y libertad).
- Twitter pone en rojo el texto que supera el límite (prevención).
- LinkedIn muestra un círculo de progreso al subir un archivo (visibilidad del estado).
- Google usa el azul para los enlaces en todos sus productos (consistencia).
- Amazon:
	- La compra con **1-Click** / «Comprar ahora».
	- El botón **amarillo** de «Añadir al carrito».
	- El menú gigante de categorías.
- Spotify:
	- El botón «Reproducir» es **verde y enorme**.
	- Probó **50 versiones** del botón Play.
- Netflix pone «Reproducir» en el centro.
- Uber abre con un botón gigante para pedir un viaje.
- Duolingo deja empezar sin registrarse.
- Pinterest introdujo el scroll infinito.
- Dropbox:
	- Redujo su menú a 5 opciones (ley de Hick).
	- Validó su MVP con wireframes en papel.
- Apple usa el full-screen scroll con `scroll-snap-type` en sus páginas de producto.

**Checklist antes del examen**

- [ ] Sé enumerar las **10 heurísticas de Nielsen** y poner un ejemplo de cada una.
- [ ] Distingo **UI/UX**, **usabilidad/UX** y **eficacia/eficiencia**.
- [ ] Me sé las **5 fases** del Design Thinking con dos técnicas de cada una, y qué es HMW, POV y Wizard of Oz.
- [ ] Me sé los **ratios WCAG** y que no se informa **solo con color**.
- [ ] Sé elegir el **patrón de formulario** (una columna, wizard, dependientes, bloques, autocompletado) y el **momento de validar**.
- [ ] Me sé los **4 componentes de la AI** (Rosenfeld y Morville), los tipos de organización y los de navegación.
- [ ] Diferencio el **mapa de pantallas** del **flujo de usuario**, y el **wireframe**, el **mockup** y el **prototipo**.
- [ ] Sé **dibujar** un wireframe con cabecera, cuerpo, CTA, campos etiquetados, navegación y notas.
- [ ] Sé **detectar errores** en un wireframe con la lista del apartado 8.

## Guía relacionada

- ✅ [[Test de repaso DI temas 1-6]]: 60 preguntas tipo test.
- ✏️ [[Practicos DI temas 1-6]]: wireframes para dibujar y arreglar.
- 📚 [[DAM/Desarrollo_de_Interfaces/Indice|Índice de Desarrollo de Interfaces]]
