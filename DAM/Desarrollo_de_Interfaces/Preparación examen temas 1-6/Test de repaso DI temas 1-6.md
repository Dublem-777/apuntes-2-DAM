---
asignatura: DI
tema: 1-6
tipo: cuestionario
estado: completo
fecha: 2026-11-18
tags:
  - DAM/cuestionario
  - DAM/di/preparacion-examen
---

# Test de repaso · DI temas 1-6

> [!info] Alcance
> **60 preguntas tipo test**, 10 por tema, sobre los Temas 1–6 de [[DAM/Desarrollo_de_Interfaces/Indice|Desarrollo de Interfaces]]. Cada respuesta está en un desplegable con el porqué y un enlace al apunte donde se explica.
> Navegación: 🧠 [[Guia examen DI temas 1-6|Guía de examen]] · ✏️ [[Practicos DI temas 1-6|Prácticos de wireframes]]

> [!tip] Cómo usar este cuestionario
> Elige una opción antes de abrir **Respuesta** e intenta decir por qué fallan las demás. Si fallas una, sigue el enlace de la solución y repasa ese apartado.

## Preguntas (auto-test)

### Tema 1 · Planificación de interfaces gráficas

> [!question] P1 · Spinner al subir un archivo
> Una app muestra un círculo de progreso mientras sube un archivo. ¿Qué heurística de Nielsen aplica?
> - a. Flexibilidad y eficiencia de uso.
> - b. Visibilidad del estado del sistema.
> - c. Estética y diseño minimalista.
> - d. Ayuda y documentación.

> [!success]- Respuesta
>
> - b. ✅ Visibilidad del estado del sistema.
>
> *Por qué:* el usuario debe saber en todo momento qué está pasando, y el spinner se lo dice. La flexibilidad (a) va de atajos para expertos, la estética (c) de no sobrecargar y la ayuda (d) de documentación. [[01 - Planificación de interfaces gráficas#3.4 Heurísticas de usabilidad de Jakob Nielsen|Ver T1 · 3.4 Heurísticas de Nielsen]]

> [!question] P2 · Usabilidad y UX
> ¿Qué relación hay entre usabilidad y experiencia de usuario?
> - a. Son sinónimos.
> - b. La UX es una parte de la usabilidad.
> - c. No tienen relación: una es visual y la otra técnica.
> - d. La usabilidad es una parte de la UX, que además incluye emociones, estética y contexto.

> [!success]- Respuesta
>
> - d. ✅ La usabilidad es una parte de la UX.
>
> *Por qué:* la UX abarca las percepciones antes, durante y después del uso; la usabilidad solo mide lo fácil y eficiente que es usarlo (**usabilidad ⊂ UX**). La b invierte la relación y la a y la c niegan que estén relacionadas. [[01 - Planificación de interfaces gráficas#3.2 Diferencias entre usabilidad y experiencia de usuario (UX)|Ver T1 · 3.2 Usabilidad vs UX]]

> [!question] P3 · 8 de cada 10
> En una prueba, 8 de cada 10 usuarios consiguen completar una compra. ¿Qué métrica se está midiendo?
> - a. Eficacia.
> - b. Eficiencia.
> - c. Satisfacción.
> - d. Memorabilidad.

> [!success]- Respuesta
>
> - a. ✅ Eficacia (80 %).
>
> *Por qué:* la eficacia es el porcentaje de éxito en la tarea. La eficiencia (b) mide tiempo y clics, la satisfacción (c) se mide con SUS o Likert, y la memorabilidad (d) es un principio de usabilidad, no una de las tres métricas. [[01 - Planificación de interfaces gráficas#3.3 Métricas de evaluación|Ver T1 · 3.3 Métricas]]

> [!question] P4 · Ventana que bloquea
> Un diálogo «¿Seguro que quieres borrar?» que no deja tocar nada más hasta que respondes es una ventana…
> - a. No modal.
> - b. MDI.
> - c. Modal.
> - d. SDI.

> [!success]- Respuesta
>
> - c. ✅ Modal.
>
> *Por qué:* la ventana modal bloquea la interacción con el resto de la interfaz hasta que se cierra. La no modal (a) permite seguir trabajando, y SDI/MDI (b, d) clasifican cuántos documentos gestiona la aplicación, no si una ventana bloquea. [[01 - Planificación de interfaces gráficas#6.2 Estructura de ventanas|Ver T1 · 6.2 Estructura de ventanas]]

> [!question] P5 · Un IDE con varias pestañas
> Un entorno de desarrollo que abre muchos archivos dentro de una sola ventana principal sigue el modelo…
> - a. MDI (*Multiple Document Interface*).
> - b. SDI (*Single Document Interface*).
> - c. Modal.
> - d. Híbrido.

> [!success]- Respuesta
>
> - a. ✅ MDI.
>
> *Por qué:* MDI gestiona varios documentos dentro de una ventana principal. SDI (b) usa una ventana por documento, «modal» (c) habla del bloqueo de una ventana e «híbrido» (d) es un tipo de app multiplataforma. [[01 - Planificación de interfaces gráficas#6.3 Interfaces SDI vs MDI|Ver T1 · 6.3 SDI vs MDI]]

> [!question] P6 · Campos juntos, grupos separados
> Separar los campos «Nombre» y «Email» por 8 px pero dejar 24 px hasta el bloque «Dirección» aplica el principio Gestalt de…
> - a. Cierre.
> - b. Figura-fondo.
> - c. Simetría.
> - d. Proximidad.

> [!success]- Respuesta
>
> - d. ✅ Proximidad.
>
> *Por qué:* lo que está cerca se percibe como relacionado. El cierre (a) completa formas incompletas, la figura-fondo (b) separa el objeto del fondo y la simetría (c) agrupa lo simétrico. [[01 - Planificación de interfaces gráficas#4.1 Teoría de la Gestalt aplicada al diseño|Ver T1 · 4.1 Gestalt]]

> [!question] P7 · Fluent UI
> ¿De quién es la guía de estilo Fluent UI?
> - a. Google.
> - b. Microsoft.
> - c. Apple.
> - d. Adobe.

> [!success]- Respuesta
>
> - b. ✅ Microsoft.
>
> *Por qué:* Fluent UI es de Microsoft (fluidez, accesibilidad, adaptabilidad). Google tiene **Material Design** y Apple las **Human Interface Guidelines**; Adobe no aparece entre los ejemplos. [[01 - Planificación de interfaces gráficas#5.4 Ejemplos reales de guías de estilo|Ver T1 · 5.4 Ejemplos de guías]]

> [!question] P8 · Herramienta libre y gratuita
> ¿Qué herramienta de wireframes es de código abierto, gratuita y funciona en Windows, Mac y Linux?
> - a. Sketch.
> - b. Balsamiq.
> - c. Pencil Project.
> - d. Adobe XD.

> [!success]- Respuesta
>
> - c. ✅ Pencil Project.
>
> *Por qué:* Pencil es open source y gratis. Sketch (a) es solo para Mac y de pago, Balsamiq (b) es de pago con estilo de boceto y Adobe XD (d) no funciona en Linux. [[01 - Planificación de interfaces gráficas#8.2 Comparativa básica funcionalidad y uso educativo|Ver T1 · 8.2 Comparativa de herramientas]]

> [!question] P9 · Pokémon Go
> Un juego que superpone criaturas digitales sobre la imagen de la cámara es un ejemplo de…
> - a. Realidad virtual.
> - b. Interfaz gestual.
> - c. Interfaz híbrida.
> - d. Realidad aumentada.

> [!success]- Respuesta
>
> - d. ✅ Realidad aumentada (AR).
>
> *Por qué:* la AR superpone información digital sobre el mundo real. La VR (a) sustituye la realidad por un entorno digital, la gestual (b) se controla con el cuerpo (Kinect) y la híbrida (c) es una app multiplataforma con una sola base de código. [[01 - Planificación de interfaces gráficas#2.4 Realidad Aumentada (AR) y Realidad Virtual (VR)|Ver T1 · 2.4 AR y VR]]

> [!question] P10 · Volver después de meses
> Un usuario que deja de usar una app durante meses y, al volver, la maneja sin problemas demuestra que la app tiene buena…
> - a. Memorabilidad.
> - b. Eficacia.
> - c. Facilidad de aprendizaje.
> - d. Tasa de errores baja.

> [!success]- Respuesta
>
> - a. ✅ Memorabilidad.
>
> *Por qué:* es el principio de quien **vuelve** tras un tiempo. La facilidad de aprendizaje (c) se refiere a usuarios **nuevos**, la eficacia (b) es una métrica de éxito y la tasa de errores (d) mide fallos. [[01 - Planificación de interfaces gráficas#3.1 Definición y principios de usabilidad|Ver T1 · 3.1 Principios de usabilidad]]

### Tema 2 · Fundamentos del diseño UI - UX

> [!question] P11 · ¿UI o UX?
> «Que el botón rojo de compra esté justo donde el usuario lo espera y no lo lleve a un error». ¿De qué se ocupa esto?
> - a. De UI, porque habla de un botón rojo.
> - b. De la guía de estilo.
> - c. De UX.
> - d. Del desarrollador front-end.

> [!success]- Respuesta
>
> - c. ✅ De UX.
>
> *Por qué:* la ubicación y el flujo sin errores son experiencia («¿funciona bien?»). El color y la animación del botón serían UI (a); la guía de estilo (b) y el front-end (d) no deciden dónde lo espera el usuario. [[02 - Fundamentos del diseño UI - UX#1.1 ¿UI o UX? Diferencias clave|Ver T2 · 1.1 UI o UX]]

> [!question] P12 · Coche deportivo sin motor
> En el tema, «un coche deportivo sin motor» describe un producto con…
> - a. UI bonita y UX pobre.
> - b. UX sólida y UI descuidada.
> - c. Buena accesibilidad y mal rendimiento.
> - d. Demasiadas funciones.

> [!success]- Respuesta
>
> - a. ✅ UI bonita y UX pobre: atractivo, pero inútil.
>
> *Por qué:* la carrocería (UI) es atractiva, pero no funciona (UX). La b es el caso contrario (funciona, pero frustra), y la c y la d no forman parte de la metáfora. [[02 - Fundamentos del diseño UI - UX#1.2 ¿Por qué son complementarios?|Ver T2 · 1.2 Complementarios]]

> [!question] P13 · Botón desactivado
> Mantener desactivado el botón «Enviar» hasta que se rellenen los campos obligatorios aplica el principio de…
> - a. Reconocimiento antes que recuerdo.
> - b. Control y libertad del usuario.
> - c. Consistencia.
> - d. Prevención de errores.

> [!success]- Respuesta
>
> - d. ✅ Prevención de errores: «mejor un "no puedes" que un "ups"».
>
> *Por qué:* evita que el error llegue a producirse. El control y la libertad (b) consisten en deshacer y tener salidas, la consistencia (c) en usar lo mismo para lo mismo y el reconocimiento (a) en dejar las opciones visibles. [[02 - Fundamentos del diseño UI - UX#2.4 Prevención de errores (mejor un «no puedes» que un «ups»)|Ver T2 · 2.4 Prevención de errores]]

> [!question] P14 · El icono del disquete
> Que todo el mundo entienda el disquete como «guardar», aunque ya no se usen disquetes, se explica por…
> - a. La ley de Hick.
> - b. Los modelos mentales.
> - c. El patrón en F.
> - d. La arquitectura emocional.

> [!success]- Respuesta
>
> - b. ✅ Los modelos mentales: la representación interna basada en la experiencia previa.
>
> *Por qué:* los usuarios asociaron durante décadas el disquete a guardar. La ley de Hick (a) relaciona opciones con tiempo de decisión, el patrón F (c) describe cómo se lee y la arquitectura emocional (d) va de emociones. [[02 - Fundamentos del diseño UI - UX#4.1 ¿Qué es un modelo mental?|Ver T2 · 4.1 Modelo mental]]

> [!question] P15 · Affordance
> ¿Qué es una *affordance* clara?
> - a. Una animación de agradecimiento al terminar una tarea.
> - b. Un elemento que, por su aspecto, «invita» a interactuar (un botón que parece pulsable).
> - c. Un tutorial obligatorio al abrir la app.
> - d. Un mapa de calor de clics.

> [!success]- Respuesta
>
> - b. ✅ Un elemento cuyo aspecto invita a interactuar.
>
> *Por qué:* forma parte del «diseño que no necesita instrucciones». La a es una microinteracción o un detalle de deleite, la c contradice la regla («si necesitas un tutorial, tu diseño ha fallado») y la d es una herramienta de análisis. [[02 - Fundamentos del diseño UI - UX#4.2 Claves para diseñar con modelos mentales|Ver T2 · 4.2 Modelos mentales]]

> [!question] P16 · Landing con pocos elementos
> ¿Qué patrón de lectura es ideal para una landing page con pocos elementos?
> - a. Patrón en F.
> - b. Patrón en L.
> - c. Patrón en Z.
> - d. Lectura centrada.

> [!success]- Respuesta
>
> - c. ✅ Patrón en Z.
>
> *Por qué:* la Z es para sitios con pocos elementos; la F (a) es la típica de webs con mucho texto. Los patrones en L y centrado (b, d) no aparecen en el tema. [[02 - Fundamentos del diseño UI - UX#5.2 Técnicas para dominar la jerarquía visual|Ver T2 · 5.2 Jerarquía visual]]

> [!question] P17 · Regla 80/20
> En diseño centrado en tareas, ¿qué dice la regla 80/20?
> - a. El 20 % de las funciones genera el 80 % del uso, así que esas deben ser obvias.
> - b. El 80 % de los usuarios usa el 80 % de las funciones.
> - c. Hay que dedicar el 80 % del tiempo al diseño visual.
> - d. Cada paso extra reduce la conversión un 80 %.

> [!success]- Respuesta
>
> - a. ✅ El 20 % de las funciones genera el 80 % del uso.
>
> *Por qué:* hay que identificar esas funciones y hacerlas visibles (Spotify deja «Buscar» y «Reproducir» siempre a mano). La d confunde con el dato de que cada paso extra resta un **10 %** de conversión; la b y la c no son la regla. [[02 - Fundamentos del diseño UI - UX#6.2 Los tres pilares del diseño centrado en tareas|Ver T2 · 6.2 Tres pilares]]

> [!question] P18 · El Ribbon de Word 2007
> El cambio de los menús de Word por el «Ribbon» en 2007 se cita como ejemplo de…
> - a. Buena aplicación del patrón en Z.
> - b. Éxito de la arquitectura emocional.
> - c. Prevención de errores.
> - d. Fracaso por ignorar los modelos mentales de los usuarios.

> [!success]- Respuesta
>
> - d. ✅ Fracaso por ignorar los modelos mentales.
>
> *Por qué:* rompió los menús a los que los usuarios estaban acostumbrados y tardaron años en adaptarse. El otro caso del tema es el botón «Crear» de Instagram sustituido por Reels. Las demás opciones no tienen relación. [[02 - Fundamentos del diseño UI - UX#4.3 Casos de fracaso por ignorar modelos mentales|Ver T2 · 4.3 Casos de fracaso]]

> [!question] P19 · ¿Quién define el «qué»?
> En la colaboración ideal entre UI y UX…
> - a. UI investiga a los usuarios y UX elige los colores.
> - b. UI y UX trabajan por separado y se juntan al final.
> - c. UX define el «qué» y el «por qué» (investigación, wireframes); UI diseña el «cómo».
> - d. UX solo interviene después de programar.

> [!success]- Respuesta
>
> - c. ✅ UX define el qué y el porqué; UI, el cómo.
>
> *Por qué:* el flujo es UX investiga → UI propone → testean juntos → iteran. La a invierte los papeles, la b es el error de «trabajar en silos» y la d contradice que UX trabaje antes de programar. [[02 - Fundamentos del diseño UI - UX#7.2 ¿Cómo colaboran?|Ver T2 · 7.2 Cómo colaboran]]

> [!question] P20 · Fricción
> En arquitectura emocional, ¿qué es la «fricción»?
> - a. Una animación que simula resistencia al arrastrar.
> - b. Cualquier obstáculo que genera frustración (formularios largos, pasos redundantes…).
> - c. El contraste entre dos colores de la paleta.
> - d. El tiempo de carga de la app.

> [!success]- Respuesta
>
> - b. ✅ Cualquier obstáculo que frustra al usuario.
>
> *Por qué:* se combate simplificando los flujos y usando lenguaje humano. La a es una microinteracción, la c habla de color y la d es rendimiento. [[02 - Fundamentos del diseño UI - UX#3.2 Claves para diseñar emociones|Ver T2 · 3.2 Claves para diseñar emociones]]

### Tema 3 · Design Thinking

> [!question] P21 · Orden de las fases
> ¿Cuál es el orden de las 5 fases del Design Thinking?
> - a. Empatizar → Definir → Idear → Prototipar → Testear.
> - b. Definir → Empatizar → Prototipar → Idear → Testear.
> - c. Idear → Empatizar → Definir → Testear → Prototipar.
> - d. Empatizar → Idear → Definir → Testear → Prototipar.

> [!success]- Respuesta
>
> - a. ✅ Empatizar → Definir → Idear → Prototipar → Testear.
>
> *Por qué:* primero se entiende al usuario, luego se formula el problema, después se generan ideas y por último se materializan y se prueban. Las otras opciones cambian el orden. Aunque el proceso es **no lineal**, el orden de referencia es este. [[03 - Introducción al Design Thinking#7.3 Las 5 fases en breve|Ver T3 · 7.3 Las 5 fases]]

> [!question] P22 · «¿Cómo podríamos…?»
> La técnica *How Might We* («¿Cómo podríamos ayudar a [usuarios] a [necesidad] para que [beneficio]?») se usa en la fase de…
> - a. Empatizar.
> - b. Testear.
> - c. Definir.
> - d. Prototipar.

> [!success]- Respuesta
>
> - c. ✅ Definir.
>
> *Por qué:* HMW, igual que POV, reformula el problema desde el usuario y lo convierte en una oportunidad de diseño. En empatizar (a) se entrevista y se observa, en prototipar (d) se construye y en testear (b) se valida. [[03 - Introducción al Design Thinking#3.2 Definir el problema|Ver T3 · 3.2 Definir]]

> [!question] P23 · Wizard of Oz
> ¿Qué es un prototipo «Wizard of Oz»?
> - a. Un boceto en papel hecho en 8 minutos.
> - b. Un prototipo en el que el usuario cree que el sistema es automático, pero hay una persona detrás haciéndolo funcionar.
> - c. Un prototipo en Flutter que se reutiliza en producción.
> - d. Un test que compara dos versiones de un botón.

> [!success]- Respuesta
>
> - b. ✅ Hay una persona detrás simulando el sistema (por ejemplo, un chatbot llevado a mano).
>
> *Por qué:* permite probar una idea sin construirla. La a recuerda a Crazy 8s, la c es el prototipado con Flutter y la d es un test A/B. [[03 - Introducción al Design Thinking#1.2 Esencia del Design Thinking|Ver T3 · 1.2 Esencia]]

> [!question] P24 · Crazy 8s
> ¿En qué consiste la técnica Crazy 8s?
> - a. Entrevistar a 8 usuarios en 8 días.
> - b. Testear 8 prototipos a la vez.
> - c. Modificar una idea con 8 verbos (sustituir, combinar…).
> - d. Dibujar 8 ideas en 8 minutos, aunque sean absurdas.

> [!success]- Respuesta
>
> - d. ✅ 8 ideas en 8 minutos.
>
> *Por qué:* es una técnica de la fase de **idear** para conseguir cantidad sin juzgar. Modificar ideas existentes (c) es **SCAMPER**; la a y la b no existen como técnicas. [[03 - Introducción al Design Thinking#3.3 Idear|Ver T3 · 3.3 Idear]]

> [!question] P25 · ¿Síntoma o problema?
> ¿Cuál de estas frases es el **problema real** y no un síntoma?
> - a. «El registro pide demasiados datos personales».
> - b. «Los usuarios no completan el registro».
> - c. «Ha bajado el número de altas».
> - d. «Los usuarios abandonan la app».

> [!success]- Respuesta
>
> - a. ✅ «El registro pide demasiados datos personales».
>
> *Por qué:* señala la **causa raíz** sobre la que se puede actuar. La b, la c y la d describen lo que se observa, los síntomas. Confundirlos es el error común de la fase Definir. [[03 - Introducción al Design Thinking#3.2 Definir el problema|Ver T3 · 3.2 Definir]]

> [!question] P26 · Plantilla POV
> ¿Cuál es la plantilla de un *Point of View* (POV)?
> - a. «¿Cómo podríamos ayudar a [usuario] a [necesidad]?»
> - b. «Del 1 al 5, ¿qué tan fácil fue la tarea?»
> - c. «[Usuario] necesita [necesidad] porque [insight]».
> - d. «Como [rol] quiero [acción] para [beneficio]».

> [!success]- Respuesta
>
> - c. ✅ «[Usuario] necesita [necesidad] porque [insight]».
>
> *Por qué:* el POV formula el problema con su porqué. La a es HMW, la b es feedback con escala (testear) y la d es una historia de usuario de metodologías ágiles que no aparece en el tema. [[03 - Introducción al Design Thinking#3.2 Definir el problema|Ver T3 · 3.2 Definir]]

> [!question] P27 · Cuándo NO usar Design Thinking
> ¿En cuál de estos proyectos encaja mejor el enfoque **tradicional**?
> - a. Una app innovadora para estudiantes.
> - b. Mejorar una UX confusa cuyo problema no está claro.
> - c. Un proyecto con un equipo multidisciplinar y un público poco conocido.
> - d. Una migración de datos con requisitos claros y estables.

> [!success]- Respuesta
>
> - d. ✅ Migración de datos con requisitos claros y estables.
>
> *Por qué:* el enfoque tradicional va bien cuando los requisitos son fijos o hay una regulación estricta. Innovación (a), problema ambiguo (b) y equipo variado (c) son justo los casos de Design Thinking. [[03 - Introducción al Design Thinking#5.1 ¿Cuándo usar cada enfoque?|Ver T3 · 5.1 Cuándo usar cada enfoque]]

> [!question] P28 · Pensar en voz alta
> El usuario dice lo que piensa mientras usa el prototipo («No encuentro el botón de guardar…»). ¿Qué método de testeo es?
> - a. Test A/B.
> - b. Think Aloud.
> - c. Test de los 5 segundos.
> - d. Card sorting.

> [!success]- Respuesta
>
> - b. ✅ Think Aloud.
>
> *Por qué:* el usuario verbaliza su razonamiento. El A/B (a) compara dos versiones, el de los 5 segundos (c) comprueba si se entiende el propósito de un vistazo y el card sorting (d) agrupa funciones para la arquitectura de la información. [[03 - Introducción al Design Thinking#3.5 Testear|Ver T3 · 3.5 Testear]]

> [!question] P29 · Frase clave
> Completa: «El Design Thinking diseña ______; los métodos tradicionales lo diseñan ______».
> - a. lo correcto · correctamente.
> - b. rápido · barato.
> - c. lo bonito · lo útil.
> - d. para el cliente · para el usuario.

> [!success]- Respuesta
>
> - a. ✅ Lo correcto · correctamente.
>
> *Por qué:* el DT acierta con **qué** construir (lo que el usuario necesita) y los métodos tradicionales con **cómo** construirlo bien. La b, la c y la d no son la frase del tema. [[03 - Introducción al Design Thinking#5.3 Conclusión|Ver T3 · 5.3 Conclusión]]

> [!question] P30 · Reglas del brainstorming
> ¿Cuál **es** una regla de oro del brainstorming en Design Thinking?
> - a. Descartar enseguida las ideas absurdas para no perder tiempo.
> - b. Priorizar la viabilidad técnica desde el principio.
> - c. Que solo hablen los diseñadores.
> - d. Aplazar el juicio y buscar cantidad, construyendo sobre las ideas de otros («sí, y además…»).

> [!success]- Respuesta
>
> - d. ✅ Aplazar el juicio, buscar cantidad y apoyarse en las ideas de otros.
>
> *Por qué:* las ideas absurdas pueden llevar a otras viables (el ejemplo del «viaje en globo» que acaba en rutas panorámicas). La a y la b contradicen el «sin juicio» y la c, el carácter colaborativo. [[03 - Introducción al Design Thinking#1.2 Esencia del Design Thinking|Ver T3 · 1.2 Esencia]]

### Tema 4 · Color, tipografía y layout

> [!question] P31 · Contraste del texto normal
> Según WCAG (nivel AA), ¿qué contraste mínimo necesita el texto normal frente a su fondo?
> - a. 3:1.
> - b. 4.5:1.
> - c. 7:1.
> - d. 2:1.

> [!success]- Respuesta
>
> - b. ✅ 4.5:1.
>
> *Por qué:* es el mínimo AA para texto normal. **3:1** (a) es para texto grande (≥ 18 px) y componentes; 7:1 (c) y 2:1 (d) no aparecen en los apuntes. [[04 - Diseño de interfaz de usuario - Colores, tipografía y layout#3.3 Contraste y accesibilidad|Ver T4 · 3.3 Contraste]]

> [!question] P32 · Texto grande
> Un titular de 24 px tiene un contraste de 3,2:1. Según WCAG AA…
> - a. No cumple, porque todo texto necesita 4.5:1.
> - b. No cumple, porque necesita 7:1.
> - c. Cumple solo si es negrita.
> - d. Cumple, porque al texto grande (≥ 18 px) le basta con 3:1.

> [!success]- Respuesta
>
> - d. ✅ Cumple: el texto grande necesita 3:1.
>
> *Por qué:* 24 px ≥ 18 px, así que se aplica el umbral de 3:1. La a aplica el de texto normal, la b se inventa un umbral y la c añade una condición que no está en los apuntes. [[05 - Patrones de diseño de formularios#9.3 Contraste visual suficiente|Ver T5 · 9.3 Contraste]]

> [!question] P33 · Alineación del texto largo
> ¿Qué alineación hay que evitar en los bloques de texto de una interfaz?
> - a. Alineado a la izquierda.
> - b. Centrado en un título de una línea.
> - c. Justificado, porque crea «ríos» de espacio en blanco.
> - d. Alineado a una baseline grid.

> [!success]- Respuesta
>
> - c. ✅ El justificado.
>
> *Por qué:* rompe el ritmo de lectura. La izquierda (a) es la recomendada para texto largo, el centrado (b) se admite en títulos breves y la baseline grid (d) es un sistema de alineación tipográfica. [[04 - Diseño de interfaz de usuario - Colores, tipografía y layout#4.3 Espaciado y alineación|Ver T4 · 4.3 Espaciado y alineación]]

> [!question] P34 · Sistema de espaciado
> ¿Qué valores de espaciado sigue el sistema recomendado en el tema?
> - a. Múltiplos de 8 (8, 16, 24, 32…).
> - b. Múltiplos de 5 (5, 10, 15…).
> - c. Potencias de 2 (2, 4, 8, 16, 32, 64…).
> - d. Valores libres, a ojo.

> [!success]- Respuesta
>
> - a. ✅ Múltiplos de 8.
>
> *Por qué:* el **sistema de 8 px** da consistencia y escalabilidad. La c se parece, pero salta valores (24, 40) que el sistema sí usa; la b no es la del tema y la d rompe la consistencia. [[04 - Diseño de interfaz de usuario - Colores, tipografía y layout#5.1 Principios fundamentales de diseño visual|Ver T4 · 5.1 Principios de layout]]

> [!question] P35 · Columnas del grid
> ¿Qué número de columnas suele usarse en web y en móvil?
> - a. 6 en web y 2 en móvil.
> - b. 16 en web y 8 en móvil.
> - c. 10 en web y 5 en móvil.
> - d. 12 en web y 4 en móvil.

> [!success]- Respuesta
>
> - d. ✅ 12 en web y 4 en móvil.
>
> *Por qué:* 12 columnas permiten muchas combinaciones (4+4+4, 3+6+3) y 4 es el estándar móvil (lo usa el ejemplo de la app del clima). Las demás no aparecen en el tema. [[04 - Diseño de interfaz de usuario - Colores, tipografía y layout#5.2 Rejillas (grids)|Ver T4 · 5.2 Grids]]

> [!question] P36 · Layout de Gmail
> El layout de barra lateral + contenido (como el de Gmail) es ideal para…
> - a. Landing pages de un solo producto.
> - b. Dashboards y aplicaciones web complejas con muchas secciones.
> - c. Portfolios narrativos a pantalla completa.
> - d. Galerías de fotos.

> [!success]- Respuesta
>
> - b. ✅ Dashboards y apps complejas.
>
> *Por qué:* da acceso constante a muchas secciones. Las landings (a) usan Header–Body–Footer o Z, los portfolios (c) el full-screen scroll y las galerías (d) las tarjetas. [[04 - Diseño de interfaz de usuario - Colores, tipografía y layout#5.3 Layouts comunes|Ver T4 · 5.3 Layouts comunes]]

> [!question] P37 · Mobile-first
> ¿Qué es «mobile-first»?
> - a. Una metodología que diseña primero para móvil y después adapta a pantallas más grandes.
> - b. Que la web se ajuste sola a cualquier pantalla.
> - c. Hacer solo la versión móvil.
> - d. Usar siempre el menú hamburguesa, también en escritorio.

> [!success]- Respuesta
>
> - a. ✅ Diseñar primero para móvil y luego escalar.
>
> *Por qué:* es un **método**. La b es la definición de **responsive** (el resultado), la c olvida el escalado y la d es falsa: en escritorio el ☰ pasa a barra horizontal. [[04 - Diseño de interfaz de usuario - Colores, tipografía y layout#6.1 Conceptos clave|Ver T4 · 6.1 Conceptos clave]]

> [!question] P38 · Familias tipográficas
> ¿Cuántas familias tipográficas se recomiendan como máximo en una interfaz?
> - a. 1.
> - b. 4.
> - c. 2.
> - d. Sin límite, mientras sean sans-serif.

> [!success]- Respuesta
>
> - c. ✅ 2 (por ejemplo, Montserrat para los títulos y Open Sans para el cuerpo).
>
> *Por qué:* más de 2–3 fuentes rompe la jerarquía. Una sola (a) es posible, pero no es el máximo; 4 (b) es demasiado y la d no tiene en cuenta la coherencia. [[04 - Diseño de interfaz de usuario - Colores, tipografía y layout#4.1 Elección de fuentes|Ver T4 · 4.1 Elección de fuentes]]

> [!question] P39 · Tamaño de la paleta
> ¿Cuántos colores principales recomienda como máximo la «regla de oro» de las paletas?
> - a. 3, sin contar los neutros.
> - b. 5, incluidos los neutros.
> - c. 8.
> - d. 12, uno por columna del grid.

> [!success]- Respuesta
>
> - b. ✅ 5, incluidos los neutros.
>
> *Por qué:* basta con 1 primario, 1–2 secundarios, neutros y estados, usados siempre con el mismo significado. La a no es la cifra del tema y la c y la d son demasiados. [[04 - Diseño de interfaz de usuario - Colores, tipografía y layout#3.2 Creación de paletas de color|Ver T4 · 3.2 Paletas]]

> [!question] P40 · Botón táctil
> ¿Qué tamaño mínimo de botón táctil recomiendan Apple y Google en los apuntes de mobile-first?
> - a. 24×24 px.
> - b. 32×32 px.
> - c. 36×36 px.
> - d. 48×48 px.

> [!success]- Respuesta
>
> - d. ✅ 48×48 px, con 8–12 px de separación.
>
> *Por qué:* el ejemplo de error del tema es justo un botón de **32 px** (b). En algún apartado aparece también 44×44 px, pero la cifra que más se repite es 48×48. La a y la c son demasiado pequeñas. [[04 - Diseño de interfaz de usuario - Colores, tipografía y layout#6.2 Buenas prácticas para mobile-first|Ver T4 · 6.2 Mobile-first]]

### Tema 5 · Patrones de diseño de formularios

> [!question] P41 · Café o té (pero solo uno)
> El usuario debe elegir **una única** forma de envío entre tres. ¿Qué componente uso?
> - a. Checkboxes.
> - b. Un campo de texto libre.
> - c. Radio buttons.
> - d. Gestión de tags.

> [!success]- Respuesta
>
> - c. ✅ Radio buttons.
>
> *Por qué:* son para opciones **mutuamente excluyentes**. Los checkboxes (a) permiten varias a la vez, el texto libre (b) provoca errores y los tags (d) son para valores múltiples creados por el usuario. [[05 - Patrones de diseño de formularios#5.2 Componentes de selección|Ver T5 · 5.2 Componentes de selección]]

> [!question] P42 · Formulario de 25 campos
> ¿Qué estructura conviene para un alta con 25 campos en varias secciones (un CV en un portal de empleo)?
> - a. Formulario dividido por pasos (wizard) con «Paso X de Y».
> - b. Una sola columna con los 25 campos seguidos.
> - c. Campos en tres columnas para que quepan en una pantalla.
> - d. Solo autocompletado.

> [!success]- Respuesta
>
> - a. ✅ Wizard.
>
> *Por qué:* está pensado para más de 15 campos y reduce la carga cognitiva. Una columna (b) es para menos de 10, tres columnas (c) rompen el flujo, sobre todo en móvil, y el autocompletado (d) es un complemento, no una estructura. [[05 - Patrones de diseño de formularios#3.2 Formulario dividido por pasos (wizard)|Ver T5 · 3.2 Wizard]]

> [!question] P43 · ¿Cuándo valido el formato del email?
> Según la tabla de validación del tema, el formato de un email se comprueba…
> - a. Con cada tecla que pulsa el usuario.
> - b. Al perder el foco el campo (*blur*).
> - c. Solo en el servidor, al enviar.
> - d. Nunca: se confía en el usuario.

> [!success]- Respuesta
>
> - b. ✅ Al perder el foco.
>
> *Por qué:* durante la escritura (a) se validan cosas simples como la longitud, y al enviar (c) lo que depende del servidor («Usuario ya registrado»). La d no es una opción de diseño. [[05 - Patrones de diseño de formularios#6.5 Validación en tiempo real vs. post-envío|Ver T5 · 6.5 Validación]]

> [!question] P44 · Placeholder
> Un formulario usa solo *placeholders* («Nombre», «Email») dentro de los campos, sin etiquetas. ¿Qué problema tiene?
> - a. Ninguno: ahorra espacio y es la práctica recomendada en móvil.
> - b. Solo un problema estético.
> - c. Que los placeholders no se pueden traducir.
> - d. Que el placeholder desaparece al escribir, el usuario pierde el contexto y los lectores de pantalla no lo tratan como etiqueta.

> [!success]- Respuesta
>
> - d. ✅ Desaparece al escribir y no es una etiqueta accesible.
>
> *Por qué:* el placeholder es solo un ejemplo («Ej.: usuario@email.com»); hace falta un `<label>` visible y permanente. Es el primer error común de los formularios, así que la a es falsa, y la b y la c no apuntan al problema real. [[05 - Patrones de diseño de formularios#9.1 Etiquetas claras, visibles y permanentes|Ver T5 · 9.1 Etiquetas]]

> [!question] P45 · Atributo ARIA del mensaje de error
> ¿Qué atributo vincula un mensaje de error o unas instrucciones con su campo para que el lector de pantalla lo lea?
> - a. `aria-required`.
> - b. `tabindex="-1"`.
> - c. `aria-describedby`.
> - d. `placeholder`.

> [!success]- Respuesta
>
> - c. ✅ `aria-describedby`.
>
> *Por qué:* asocia la descripción al campo. `aria-required` (a) marca que es obligatorio, `tabindex="-1"` (b) lo saca del orden de tabulación (hay que evitarlo en campos editables) y el placeholder (d) no es accesible como descripción. [[05 - Patrones de diseño de formularios#9.2 Compatibilidad con lectores de pantalla|Ver T5 · 9.2 Lectores de pantalla]]

> [!question] P46 · Nomenclatura universal
> Según la propuesta de nomenclatura, ¿qué nombre corresponde al botón de envío en estado deshabilitado?
> - a. `btn_submit_disabled`
> - b. `SubmitButtonDisabled`
> - c. `submit-btn-off`
> - d. `button1`

> [!success]- Respuesta
>
> - a. ✅ `btn_submit_disabled`.
>
> *Por qué:* sigue el patrón `prefijo_nombre_estado` en `snake_case`. La b está en PascalCase, la c usa guiones y otro orden, y la d es justo el tipo de nombre poco descriptivo que hay que evitar. [[05 - Patrones de diseño de formularios#10.1 Convenciones generales multiplataforma|Ver T5 · 10.1 Nomenclatura]]

> [!question] P47 · Campo de teléfono en móvil
> ¿Qué tipo de input saca el teclado numérico en el móvil para un número de teléfono?
> - a. `type="text"`
> - b. `type="search"`
> - c. `type="email"`
> - d. `type="tel"`

> [!success]- Respuesta
>
> - d. ✅ `type="tel"`.
>
> *Por qué:* adapta el teclado al tipo de dato. `email` (c) muestra la «@», `search` (b) pone el botón «Buscar» y `text` (a) saca el teclado genérico. [[05 - Patrones de diseño de formularios#8.3 Inputs adaptados al tipo de dato|Ver T5 · 8.3 Inputs por tipo de dato]]

> [!question] P48 · Botón «Enviando…»
> ¿Para qué sirve sobre todo que el botón cambie a «Enviando…» con un spinner y un color desaturado?
> - a. Para que el formulario parezca más moderno.
> - b. Para comunicar que la acción se ha registrado y evitar clics repetidos y ansiedad.
> - c. Para ocultar los errores de validación.
> - d. Para reducir el tamaño del botón.

> [!success]- Respuesta
>
> - b. ✅ Comunicar que se está procesando y evitar los clics múltiples.
>
> *Por qué:* es visibilidad del estado aplicada a un formulario (en el Tema 2 aparece el formulario que el usuario rellena 5 veces porque no sabe que se está enviando). La a es secundaria y la c y la d no son su propósito. [[05 - Patrones de diseño de formularios#7.1 Botón que cambia a «Enviando...»|Ver T5 · 7.1 Botón «Enviando…»]]

> [!question] P49 · País → Provincia → CP
> Mostrar «Provincia» solo después de elegir «España» en «País» es el patrón de…
> - a. Campos agrupados en bloques.
> - b. Formulario de una sola columna.
> - c. Campos dependientes.
> - d. Feedback global.

> [!success]- Respuesta
>
> - c. ✅ Campos dependientes.
>
> *Por qué:* solo aparece lo relevante según la elección anterior. Los bloques (a) agrupan por temática, la columna única (b) es una disposición y el feedback global (d) es un resumen de errores. [[05 - Patrones de diseño de formularios#3.3 Campos dependientes|Ver T5 · 3.3 Campos dependientes]]

> [!question] P50 · Orden de los campos
> ¿Qué orden **viola** el principio de flujo lógico?
> - a. Pedir el código postal antes que la dirección.
> - b. Nombre → Email → Contraseña.
> - c. Datos personales → contacto → preferencias.
> - d. Lo general antes que lo específico.

> [!success]- Respuesta
>
> - a. ✅ El código postal antes que la dirección.
>
> *Por qué:* es el ejemplo de «salto» que pone el tema. La b y la c son las secuencias recomendadas y la d es la propia regla. [[05 - Patrones de diseño de formularios#2.3 Flujo lógico|Ver T5 · 2.3 Flujo lógico]]

### Tema 6 · Arquitectura de la información, wireframes y prototipado

> [!question] P51 · Rosenfeld y Morville
> ¿Cuál de estos **no** es uno de los 4 componentes de la arquitectura de la información según Rosenfeld y Morville?
> - a. Sistemas de organización.
> - b. Sistemas de etiquetado.
> - c. Sistemas de búsqueda.
> - d. Sistemas de color.

> [!success]- Respuesta
>
> - d. ✅ Sistemas de color.
>
> *Por qué:* los cuatro componentes son **organización, etiquetado, navegación y búsqueda**. El color es diseño visual (UI), es decir, la «piel», no la estructura. [[06 - Arquitectura de la información, wireframes y prototipado#2.2 Componentes clave de la AI (modelo de Rosenfeld y Morville)|Ver T6 · 2.2 Rosenfeld y Morville]]

> [!question] P52 · Menos opciones
> «Cuantas menos opciones, más rápido decide el usuario» (Dropbox redujo su menú a 5 opciones). ¿Qué ley es?
> - a. Ley de Miller.
> - b. Ley de Hick.
> - c. Ley de los 3 clics.
> - d. Ley de proximidad.

> [!success]- Respuesta
>
> - b. ✅ Ley de Hick.
>
> *Por qué:* relaciona el número de opciones con el tiempo de decisión. La de Miller (a) es la que limita la navegación global a 5–7 ítems, la de los 3 clics (c) mide la profundidad y la de proximidad (d) es de la Gestalt. [[06 - Arquitectura de la información, wireframes y prototipado#2.1 Objetivos clave de la AI|Ver T6 · 2.1 Objetivos de la AI]]

> [!question] P53 · Inicio > Cursos > Diseño
> Ese rastro de navegación se llama…
> - a. Migas de pan, recomendadas cuando hay más de 3 niveles.
> - b. Navegación global.
> - c. Navegación contextual.
> - d. Mapa de pantallas.

> [!success]- Respuesta
>
> - a. ✅ Migas de pan (*breadcrumbs*).
>
> *Por qué:* dicen dónde estás y cómo volver. La global (b) es el menú accesible desde cualquier pantalla, la contextual (c) depende de lo que pulsas y el mapa de pantallas (d) es un diagrama de diseño, no algo que vea el usuario. [[06 - Arquitectura de la información, wireframes y prototipado#3.2 Navegación|Ver T6 · 3.2 Navegación]]

> [!question] P54 · Mapa de pantallas o flujo de usuario
> ¿Qué afirmación es correcta?
> - a. El flujo de usuario muestra todas las pantallas de la app y sus relaciones.
> - b. Son lo mismo con distinto nombre.
> - c. El mapa de pantallas da una visión estática de todas las pantallas; el flujo de usuario describe la ruta dinámica de una tarea concreta.
> - d. El mapa de pantallas solo incluye los estados de error.

> [!success]- Respuesta
>
> - c. ✅ El mapa es estático y global; el flujo, dinámico y de una sola tarea.
>
> *Por qué:* la a atribuye al flujo la definición del mapa, la b los confunde y la d es falsa: olvidar los estados de error es precisamente un error típico del mapa. [[06 - Arquitectura de la información, wireframes y prototipado#4.3 Diferencias clave|Ver T6 · 4.3 Mapa vs flujo]]

> [!question] P55 · Color en un wireframe
> ¿Cuándo se admite el color en un wireframe?
> - a. Nunca, bajo ningún concepto.
> - b. Solo para indicar estados interactivos, como el rojo de un mensaje de error.
> - c. Siempre que sea el color de la marca.
> - d. Para las imágenes de fondo.

> [!success]- Respuesta
>
> - b. ✅ Solo para los estados interactivos (errores).
>
> *Por qué:* la regla es escala de grises con 2–3 tonos, con esa única excepción. La a ignora la excepción y la c y la d son «detalles prematuros» que desvían el feedback hacia la estética. [[06 - Arquitectura de la información, wireframes y prototipado#7.3 Sin color ni imágenes decorativas|Ver T6 · 7.3 Sin color]]

> [!question] P56 · Mockup
> ¿Qué describe mejor un **mockup**?
> - a. Un boceto en papel en escala de grises.
> - b. Una simulación en la que se puede hacer clic y navegar.
> - c. El código final de la app.
> - d. Una versión visual estática, con colores, tipografía e imágenes reales, pero sin interacción.

> [!success]- Respuesta
>
> - d. ✅ Visual y estático.
>
> *Por qué:* el mockup es de fidelidad media-alta y no tiene interacción. La a es un wireframe, la b un prototipo y la c ya es el producto. [[06 - Arquitectura de la información, wireframes y prototipado#9.1 Diferencia entre wireframe, mockup y prototipo|Ver T6 · 9.1 Wireframe, mockup y prototipo]]

> [!question] P57 · Filtrar hoteles
> Permitir llegar a un hotel filtrando por precio, ubicación **o** valoración es una organización…
> - a. Jerárquica.
> - b. Secuencial.
> - c. Matricial.
> - d. Cronológica.

> [!success]- Respuesta
>
> - c. ✅ Matricial: varios criterios de acceso.
>
> *Por qué:* la jerárquica (a) es un árbol padre → hijo, la secuencial (b) un camino paso a paso y la cronológica (d) solo ordena por fecha. [[06 - Arquitectura de la información, wireframes y prototipado#3.1 Organización del contenido|Ver T6 · 3.1 Organización]]

> [!question] P58 · Logo a todo color en el wireframe
> Un compañero pone en su wireframe el logo a color, fotos reales y la tipografía de la marca. ¿Cuál es el principal riesgo?
> - a. Que el feedback se centre en la estética y no en la estructura, el flujo y la usabilidad.
> - b. Ninguno: así el cliente lo entiende mejor.
> - c. Que el archivo pese demasiado.
> - d. Que no se pueda pasar a Figma.

> [!success]- Respuesta
>
> - a. ✅ Sesga el feedback hacia la estética.
>
> *Por qué:* es el error de «añadir detalles prematuros». La solución es usar grises, formas geométricas, *Lorem ipsum* y un recuadro con X para el logo. La b, la c y la d no son el problema que señala el tema. [[06 - Arquitectura de la información, wireframes y prototipado#5.3 Errores comunes al hacer wireframes|Ver T6 · 5.3 Errores en wireframes]]

> [!question] P59 · Modal en Figma
> En el modo Prototype de Figma, ¿qué acción abre un modal centrado sobre la pantalla actual?
> - a. `Navigate To`.
> - b. `Smart Animate`.
> - c. `While Hovering`.
> - d. `Open Overlay`.

> [!success]- Respuesta
>
> - d. ✅ `Open Overlay`, con Position `Center`.
>
> *Por qué:* `Navigate To` (a) cambia de pantalla, `Smart Animate` (b) es un tipo de animación de la transición y `While Hovering` (c) es un *trigger*, no una acción. [[06 - Arquitectura de la información, wireframes y prototipado#11.4 Simulación de scroll y overlays|Ver T6 · 11.4 Scroll y overlays]]

> [!question] P60 · ¿Cuándo prototipar con Flutter?
> ¿En qué caso conviene más prototipar con Flutter que con Figma?
> - a. Para validar rápido la paleta de colores.
> - b. Para validar un flujo con lógica compleja (una pasarela de pago o datos reales de una API) en dispositivos reales.
> - c. Para un boceto de 5 minutos en una reunión.
> - d. Cuando no hay nadie en el equipo que sepa programar.

> [!success]- Respuesta
>
> - b. ✅ Lógica compleja y pruebas en dispositivos reales.
>
> *Por qué:* Flutter hace prototipos **funcionales** con código reutilizable en producción. Para el *look & feel* (a) basta Figma, el boceto rápido (c) se hace en papel y sin programadores (d) Flutter no es viable. [[06 - Arquitectura de la información, wireframes y prototipado#12.4 ¿Cuándo elegir Flutter para prototipar?|Ver T6 · 12.4 Cuándo elegir Flutter]]

## Esquema de repaso

| Tema | Lo que más se pregunta |
| --- | --- |
| 1 | Heurísticas de Nielsen, usabilidad ⊂ UX, eficacia/eficiencia, modal, SDI/MDI, Gestalt, guías de estilo, herramientas |
| 2 | UI vs UX, los 5 principios, modelos mentales, jerarquía (F/Z, CTA), 80/20, fricción |
| 3 | Las 5 fases y sus técnicas, HMW/POV, Wizard of Oz, Crazy 8s, síntoma vs problema, DT vs tradicional |
| 4 | 4.5:1 / 3:1, 8 px, 12/4 columnas, 2 fuentes, 5 colores, 48×48, responsive vs mobile-first, layouts |
| 5 | Patrón según el número de campos, checkbox/radio, momento de validar, label vs placeholder, ARIA, nomenclatura `btn_` |
| 6 | Rosenfeld y Morville, Hick/Miller/3 clics, tipos de navegación y de organización, mapa vs flujo, wireframe/mockup/prototipo, Figma |

## Guía relacionada

- 🧠 [[Guia examen DI temas 1-6]]: teoría condensada y chuleta.
- ✏️ [[Practicos DI temas 1-6]]: wireframes para dibujar y arreglar.
- 📚 [[DAM/Desarrollo_de_Interfaces/Indice|Índice de Desarrollo de Interfaces]]
