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

# Tests de prueba · DI temas 1-6

> [!info] Alcance
> Preguntas de los **dos tests de prueba** hechos en clase de [[DAM/Desarrollo_de_Interfaces/Indice|Desarrollo de Interfaces]]. El profesor ha dicho que el examen serán estas preguntas **«refinadas»**: es el material más parecido al examen real.
> - **Test 1**: banco de **60 preguntas** de los Temas 1–6, en orden de número. Por temas: T1 8 · T2 7 · T3 5 · T4 11 · **T5 18** · T6 11.
> - **Test 2**: 25 preguntas del Tema 2 (Fundamentos UI/UX), completo.
>
> Navegación: 🧠 [[Guia examen DI temas 1-6|Guía de examen]] · ✅ [[Test de repaso DI temas 1-6|Test de repaso]] · ✏️ [[Practicos DI temas 1-6|Prácticos]]

> [!note] Fuente del texto
> Los dos tests están copiados del archivo `test 1.md`, con el texto original de cada pregunta (solo he corregido alguna errata). Las respuestas son las mías, comprobadas una a una contra los apuntes.

> [!tip] Cómo usar este cuestionario
> Elige una opción antes de abrir **Respuesta**. En estos tests las opciones falsas suelen ser absurdas o exageradas («elimina por completo», «16 columnas sin márgenes») y la correcta suele copiar casi literalmente una frase de los apuntes.

## Preguntas (auto-test)

### Test 1 · Banco de los Temas 1–6

> [!question] P1 · Patrones emergentes en formularios
> ¿Cuál de los siguientes se menciona en el tema como un patrón emergente en el futuro de los formularios?
> - a. Eliminación total de la validación en cliente para depender exclusivamente de revisiones manuales.
> - b. Sustitución de los teclados virtuales táctiles por comandos de código binario en aplicaciones móviles.
> - c. Uso obligatorio de formularios en papel escaneados para cualquier trámite de comercio electrónico.
> - d. Reconocimiento de imágenes para extraer texto de documentos y dictado de voz a texto con puntuación.

> [!success]- Respuesta
>
> - d. ✅ Reconocimiento de imágenes y dictado de voz a texto con puntuación.
>
> *Por qué:* los patrones emergentes son la voz a texto, el reconocimiento de imágenes, el autocompletado con IA y la validación proactiva. Las demás opciones van contra el tema: quitar la validación, sustituir los teclados y volver al papel. [[05 - Patrones de diseño de formularios#5.5 Consideraciones multiplataforma|Ver T5 · 5.5 Consideraciones multiplataforma]]

> [!question] P2 · Subida de archivos completa
> En un flujo completo de subida de archivos (punto 5.3), ¿qué funcionalidades mejoran la experiencia frente a un input file básico?
> - a. Previsualización con miniaturas, progreso con porcentaje y velocidad, y edición inmediata como rotar.
> - b. Mostrar un código de error genérico del servidor sin indicar si el fallo es por tamaño o formato.
> - c. Impedir que el usuario recorte o rote una imagen antes de subirla para mantener el archivo intacto en cualquier tipo de formulario.
> - d. Ocultar cualquier indicador de progreso hasta que el archivo termine de subirse o falle por tamaño.

> [!success]- Respuesta
>
> - a. ✅ Previsualización, progreso detallado y edición inmediata.
>
> *Por qué:* son tres de los cuatro puntos del apartado; el cuarto es la gestión de errores por tamaño o tipo, con opciones para corregirlos. La b es justo un error mal gestionado, la c impide la edición y la d oculta el progreso. [[05 - Patrones de diseño de formularios#5.3 Campos especializados|Ver T5 · 5.3 Campos especializados]]

> [!question] P3 · UI en la analogía del restaurante
> En la analogía del restaurante propuesta en el tema para distinguir UX y UI, ¿qué elementos representan al Diseño UI?
> - a. El diseño del menú, la distribución estratégica de las mesas en el comedor y la optimización del proceso para tomar el pedido al cliente.
> - b. La gestión financiera del inventario de la cocina, la contratación de los camareros y el cálculo de los impuestos trimestrales del establecimiento.
> - c. El tiempo que tarda el proveedor en entregar las materias primas frescas y la ubicación geográfica del restaurante dentro de la ciudad.
> - d. La presentación estética del plato, los colores decorativos del local y el estilo de la vajilla utilizada para servir la comida.

> [!success]- Respuesta
>
> - d. ✅ La presentación del plato, los colores del local y la vajilla.
>
> *Por qué:* es la analogía del Tema 4. **Trampa:** la **a** es lo que en esa misma analogía representa la **UX** (el menú, las mesas y el proceso de pedido). La b y la c no forman parte de la analogía. [[04 - Diseño de interfaz de usuario - Colores, tipografía y layout#2.1 UI vs UX - diferencias clave|Ver T4 · 2.1 UI vs UX]]

> [!question] P4 · Interfaces gestuales
> ¿Cómo permiten interactuar las interfaces gestuales con un dispositivo?
> - a. Mediante comandos escritos en consola y combinaciones avanzadas de atajos de teclado.
> - b. A través de la lectura directa de ondas cerebrales sin necesidad de cámaras, sensores ni movimientos físicos realizados por el cuerpo del usuario.
> - c. Mediante movimientos del cuerpo o gestos con las manos captados por cámaras y sensores, eliminando dispositivos físicos como ratón o teclado.
> - d. Únicamente mediante llamadas telefónicas convencionales a un operador humano que ejecuta las acciones.

> [!success]- Respuesta
>
> - c. ✅ Movimientos del cuerpo o gestos captados por cámaras y sensores.
>
> *Por qué:* el ejemplo del tema es Kinect. Eliminan el ratón y el teclado, pero son menos precisas. La a describe una interfaz de consola, la b no existe en el tema y la d no es una interfaz gestual. [[01 - Planificación de interfaces gráficas#2.5 Interfaces gestuales (Kinect, sensores)|Ver T1 · 2.5 Interfaces gestuales]]

> [!question] P5 · Descripciones accesibles
> ¿En qué casos de uso clave resulta imprescindible proporcionar descripciones accesibles según el punto 9.4?
> - a. Exclusivamente en el logotipo de la empresa situado en la cabecera superior de la página web principal.
> - b. Únicamente en campos decorativos ocultos que no requieren ninguna interacción por parte del usuario final.
> - c. En botones estándar cuyo texto 'Enviar' ya explica por sí solo toda la lógica interna del servidor.
> - d. En instrucciones complejas (requisitos de contraseña), errores dinámicos y contexto adicional como el CVV.

> [!success]- Respuesta
>
> - d. ✅ Instrucciones complejas, errores dinámicos y contexto adicional.
>
> *Por qué:* son los tres casos que da el 9.4, con el ejemplo «El CVV está en el reverso de tu tarjeta». Las demás opciones ponen la descripción donde no aporta nada. [[05 - Patrones de diseño de formularios#9.4 Descripciones accesibles|Ver T5 · 9.4 Descripciones accesibles]]

> [!question] P6 · Nombres y etiquetas multiplataforma
> ¿Qué buena práctica de nomenclatura y etiquetas multiplataforma se destaca en el apartado 4.3?
> - a. Utilizar instrucciones genéricas como 'Ingrese datos' en todos los campos para estandarizar la interfaz.
> - b. Abusar de pop-ups modales en dispositivos móviles cada vez que el usuario cambia de campo de texto.
> - c. Usar nombres descriptivos como userEmail en lugar de input1 y etiquetas claras como labelText en móvil.
> - d. Emplear trampas de foco en móvil para que el usuario no pueda salir de un campo hasta que lo valide.

> [!success]- Respuesta
>
> - c. ✅ Nombres descriptivos (`userEmail`, no `input1`) y etiquetas claras (`InputDecoration.labelText`).
>
> *Por qué:* las otras tres son justo lo que el apartado dice que hay que **evitar**: instrucciones ambiguas como «Ingrese datos», pop-ups que interrumpen el flujo y trampas de foco. [[05 - Patrones de diseño de formularios#4.3 Normas de desarrollo web (aplicables a otras tecnologías)|Ver T5 · 4.3 Normas de desarrollo]]

> [!question] P7 · Ventajas del prototipado sin código
> ¿Qué dos ventajas principales ofrece el prototipado sin código ('no-code') para el testeo temprano?
> - a. Rapidez (crear un flujo interactivo en horas frente a días de desarrollo) y flexibilidad (hacer cambios sobre la marcha).
> - b. Compilación directa a código binario nativo y optimización automática del consumo de batería en servidores remotos en la nube.
> - c. Seguridad bancaria certificada y cifrado de extremo a extremo para procesar pagos reales con tarjeta.
> - d. Eliminación definitiva de la fase de pruebas con usuarios y ausencia total de iteraciones posteriores.

> [!success]- Respuesta
>
> - a. ✅ Rapidez y flexibilidad.
>
> *Por qué:* son las dos ventajas literales del apartado. Prototipar sirve justo para **testear e iterar**, así que la d contradice el tema; la b y la c no tienen nada que ver. [[06 - Arquitectura de la información, wireframes y prototipado#10.3 Testeo temprano sin necesidad de código|Ver T6 · 10.3 Testeo sin código]]

> [!question] P8 · Pasos extra y conversión
> Según el Baymard Institute, ¿en qué porcentaje reduce la conversión cada paso adicional que se añade en un formulario?
> - a. Cada paso extra en un formulario aumenta la confianza del comprador y mejora la tasa de conversión en un 25%.
> - b. Añadir pasos adicionales en un formulario no afecta a la conversión siempre que se pida confirmación en cada pantalla.
> - c. Cada paso extra en un formulario duplica automáticamente las ventas porque los usuarios disfrutan rellenando datos repetidos.
> - d. Cada paso extra en un formulario reduce la tasa de conversión en un 10%.

> [!success]- Respuesta
>
> - d. ✅ Un 10 % menos por cada paso.
>
> *Por qué:* «cada clic es un riesgo de abandono». La a y la c dicen lo contrario, y la b añade confirmaciones, que es uno de los errores que matan la eficiencia. [[02 - Fundamentos del diseño UI - UX#6.2 Los tres pilares del diseño centrado en tareas|Ver T2 · 6.2 Tres pilares]]

> [!question] P9 · Alineación frente a repetición
> ¿Qué diferencia conceptual existe entre los principios de 'Alineación' y 'Repetición' en la distribución visual de una interfaz?
> - a. La alineación organiza los elementos sobre una retícula estructural invisible (como el sistema de 8px) creando orden, mientras que la repetición reutiliza los mismos estilos y patrones (como padding y bordes de botones) para dar coherencia y ritmo.
> - b. La alineación consiste en duplicar exactamente el mismo texto informativo en la cabecera superior y en el pie de página inferior, mientras que la repetición consiste en colocar todos los elementos en diagonal sin seguir ninguna retícula estructural.
> - c. La alineación se aplica exclusivamente a las imágenes fotográficas de las galerías de productos, mientras que la repetición se refiere únicamente a la reproducción automática en bucle de los vídeos promocionales de la portada.
> - d. Ambos principios consisten en alternar aleatoriamente el radio de borde y el color de los botones primarios en cada pantalla para que el usuario tenga que redescubrir cómo funciona la aplicación en cada paso.

> [!success]- Respuesta
>
> - a. ✅ Retícula invisible (alineación) y estilos reutilizados (repetición).
>
> *Por qué:* la alineación conecta los elementos aunque estén lejos, y la repetición hace que el usuario aprenda una parte y pueda predecir el resto. La d es justo lo contrario de la repetición. [[04 - Diseño de interfaz de usuario - Colores, tipografía y layout#5.1 Principios fundamentales de diseño visual|Ver T4 · 5.1 Principios de diseño visual]]

> [!question] P10 · Placeholders y etiquetas
> ¿Cómo deben combinarse los placeholders y las etiquetas en los campos de texto simple según el punto 5.1?
> - a. Sustituyendo las etiquetas persistentes por placeholders para ahorrar espacio vertical en la pantalla.
> - b. Utilizando el mismo teclado alfabético estándar en móviles sin adaptarlo a tipos como email o URL.
> - c. Incluyendo placeholders que desaparezcan al escribir, acompañados siempre de etiquetas persistentes.
> - d. Manteniendo el texto del placeholder fijo mientras el usuario escribe encima de las mismas palabras.

> [!success]- Respuesta
>
> - c. ✅ Un placeholder que desaparece al escribir **más** una etiqueta persistente.
>
> *Por qué:* así no se pierde el contexto. La a es el error número uno de los formularios (solo placeholders), la b contradice la adaptación del teclado y la d no tiene sentido. [[05 - Patrones de diseño de formularios#5.1 Campos de entrada básica|Ver T5 · 5.1 Campos de entrada básica]]

> [!question] P11 · Ventana no modal
> ¿Cuál es un ejemplo típico de uso de una ventana no modal?
> - a. Una pantalla azul de error crítico del sistema operativo que impide cualquier acción.
> - b. Un diálogo crítico de confirmación antes de formatear un disco duro completo.
> - c. Una ventana de ayuda o un panel flotante de herramientas que permite consultas paralelas.
> - d. Un bloqueo de seguridad bancario que impide pulsar cualquier otro elemento hasta validar un código SMS.

> [!success]- Respuesta
>
> - c. ✅ Una ventana de ayuda o un panel flotante.
>
> *Por qué:* la no modal deja seguir usando el resto de la interfaz. La a, la b y la d **bloquean**, así que son ejemplos de ventanas modales. [[01 - Planificación de interfaces gráficas#6.2 Estructura de ventanas|Ver T1 · 6.2 Estructura de ventanas]]

> [!question] P12 · Si necesita tutorial
> Según la regla de oro del diseño que no necesita instrucciones, ¿qué indica el hecho de que una interfaz requiera un tutorial para usarse?
> - a. Indica que la aplicación es altamente profesional y avanzada, puesto que solo las interfaces complejas y difíciles de entender aportan valor real al usuario.
> - b. Indica que el usuario carece de los conocimientos informáticos básicos necesarios y debe realizar un curso previo antes de usar la web.
> - c. Indica que el diseño ha alcanzado la perfección absoluta, ya que el objetivo principal de toda app es incluir tutoriales de diez páginas.
> - d. Indica que el diseño ha fallado, ya que un diseño intuitivo debe entenderse mediante jerarquía visual obvia, affordances claras y agrupación lógica.

> [!success]- Respuesta
>
> - d. ✅ El diseño ha fallado.
>
> *Por qué:* es la regla «Si necesitas un tutorial, tu diseño ha fallado», y las tres técnicas que propone para evitarlo son la jerarquía obvia, las affordances y la agrupación lógica. Las demás culpan al usuario o celebran la complejidad. [[02 - Fundamentos del diseño UI - UX#4.2 Claves para diseñar con modelos mentales|Ver T2 · 4.2 Modelos mentales]]

> [!question] P13 · Sistemas de etiquetado
> En el modelo de Rosenfeld & Morville sobre los componentes clave de la AI, ¿de qué se encargan los 'Sistemas de etiquetado'?
> - a. De estructurar las barras de navegación flotantes con iconos reconocibles, las migas de pan y los enlaces internos entre las distintas pantallas del sistema.
> - b. De establecer términos claros y comprensibles para la navegación y las secciones, como decidir entre 'Transferencias' o 'Movimientos de fondos'.
> - c. De definir los motores de búsqueda internos y los filtros avanzados por fecha, monto o beneficiario dentro de la aplicación.
> - d. De diseñar los colores corporativos, las animaciones de transición y las ilustraciones vectoriales de la pantalla de bienvenida.

> [!success]- Respuesta
>
> - b. ✅ Términos claros («Transferencias» en vez de «Movimientos de fondos»).
>
> *Por qué:* **trampa**, porque cada opción describe otro componente del mismo modelo: la a es el de **navegación** y la c el de **búsqueda**. La d es diseño visual y no forma parte de la AI. [[06 - Arquitectura de la información, wireframes y prototipado#2.2 Componentes clave de la AI (modelo de Rosenfeld y Morville)|Ver T6 · 2.2 Rosenfeld y Morville]]

> [!question] P14 · Ratios WCAG 2.1 AA
> ¿Qué ratios mínimos de contraste exige WCAG 2.1 (nivel AA) según el apartado 4.1 del documento?
> - a. No exige ningún ratio numérico concreto si el diseñador utiliza colores primarios saturados en bordes.
> - b. Mínimo de 7:1 para texto grande y 2:1 para texto normal únicamente en formularios de acceso público.
> - c. Mínimo de 3:1 para texto normal y 1.5:1 para texto grande siempre que el fondo de pantalla sea blanco puro.
> - d. Mínimo de 4.5:1 para texto normal y 3:1 para texto grande, verificable con herramientas como Lighthouse.

> [!success]- Respuesta
>
> - d. ✅ 4.5:1 para el texto normal y 3:1 para el grande (Lighthouse o un *contrast checker*).
>
> *Por qué:* son los ratios del nivel AA. La b invierte la lógica, porque el texto grande necesita **menos** contraste; la c baja los dos umbrales y la a se inventa una excepción. [[05 - Patrones de diseño de formularios#4.1 Normas de accesibilidad (WCAG 2.1)|Ver T5 · 4.1 WCAG 2.1]]

> [!question] P15 · Gestión de tags
> ¿Cómo debe diseñarse la interacción en un componente de gestión de tags según el punto 5.4?
> - a. Obligando a recargar la página completa cada vez que se añade o elimina una etiqueta nueva del campo.
> - b. Ocultando el límite máximo de etiquetas hasta que el formulario rechaza el envío final al servidor.
> - c. Permitiendo crear tags con coma o enter, mostrar sugerencias, editarlos y ver un contador de límite.
> - d. Impidiendo modificar o borrar un tag una vez que el usuario ha pulsado la tecla enter en el teclado.

> [!success]- Respuesta
>
> - c. ✅ Crear con coma o Enter, sugerencias, edición directa y contador.
>
> *Por qué:* son los cuatro requisitos del apartado: creación fluida, sugerencias, edición directa y límites visuales. La b oculta el límite, la d impide editar y la a rompe la fluidez. [[05 - Patrones de diseño de formularios#5.4 Componentes avanzados|Ver T5 · 5.4 Componentes avanzados]]

> [!question] P16 · Por qué trabajar la AI y los wireframes
> ¿Qué diferencia principal aporta trabajar la Arquitectura de la Información y los Wireframes frente a omitir estas fases en el desarrollo de una interfaz?
> - a. Elimina por completo la necesidad de realizar pruebas con usuarios reales antes de publicar la aplicación en producción.
> - b. Sustituye el trabajo de los desarrolladores front-end al generar automáticamente todo el código fuente definitivo de la aplicación.
> - c. Permite obtener rutas de navegación intuitivas, una jerarquía visual clara y correcciones tempranas y baratas en lugar de reprocesos costosos.
> - d. Garantiza que la interfaz utilice paletas cromáticas muy llamativas, tipografías artísticas y animaciones complejas desde el primer minuto del proyecto sin validar la estructura.

> [!success]- Respuesta
>
> - c. ✅ Rutas intuitivas, jerarquía clara y correcciones tempranas y baratas.
>
> *Por qué:* es literalmente la tabla «Sin AI ni wireframes / Con AI y wireframes» del apartado. Los wireframes sirven para validar con usuarios (a), no generan código (b), y la d es el error de ir «directo al diseño visual». [[06 - Arquitectura de la información, wireframes y prototipado#1.2 Impacto en la experiencia de usuario|Ver T6 · 1.2 Impacto en la UX]]

> [!question] P17 · Sistemas operativos de escritorio
> Respecto a los sistemas operativos comunes en interfaces de escritorio mencionados en el tema, señala la opción correcta:
> - a. macOS es el sistema dominante en entornos empresariales y domésticos gracias a su arquitectura abierta y personalizable por cualquier fabricante.
> - b. Windows se caracteriza por ser un sistema operativo exclusivo de equipos Apple que no admite ventanas múltiples ni barras de herramientas.
> - c. Android e iOS son los dos sistemas operativos de escritorio más utilizados en estaciones de trabajo industriales de alto rendimiento.
> - d. Linux es popular en entornos técnicos y de desarrolladores, ofreciendo interfaces variadas como GNOME o KDE.

> [!success]- Respuesta
>
> - d. ✅ Linux: entornos técnicos, con GNOME y KDE.
>
> *Por qué:* la a le atribuye a macOS lo que es de Windows (dominante en empresas y hogares), la b mezcla Windows con Apple y la c pone en escritorio dos sistemas **móviles**. [[01 - Planificación de interfaces gráficas#2.1 Interfaces de escritorio (Windows, MacOS, Linux)|Ver T1 · 2.1 Interfaces de escritorio]]

> [!question] P18 · Ley F en un wireframe
> ¿Cómo se aplica la 'Ley F de lectura' dentro del principio 'UX-first' al crear un Wireframe?
> - a. Situando los botones más importantes en la esquina inferior derecha de la pantalla para obligar al usuario a leer toda la página hasta el final.
> - b. Colocando el contenido clave y las acciones prioritarias en las zonas superiores e izquierdas donde el ojo humano se enfoca primero.
> - c. Ocultando el título principal de la pantalla hasta que el usuario haya hecho scroll hasta el final del documento.
> - d. Escribiendo todos los párrafos del cuerpo principal alineados en vertical formando la letra F.

> [!success]- Respuesta
>
> - b. ✅ Lo clave, arriba y a la izquierda, que es donde mira primero el ojo.
>
> *Por qué:* la F describe cómo se **escanea**, no cómo se maquetan los párrafos (d). La a y la c esconden lo importante. [[06 - Arquitectura de la información, wireframes y prototipado#7.4 Piensa en la experiencia del usuario (UX-first)|Ver T6 · 7.4 UX-first]]

> [!question] P19 · Claridad en un menú de navegación
> ¿Qué combinación de elementos se considera una buena práctica para maximizar la claridad en un menú de navegación?
> - a. Colocar exclusivamente textos largos de más de cinco palabras en cada opción sin ningún apoyo visual.
> - b. Incluir veinte opciones diferentes en una barra inferior móvil para evitar el uso de pantallas secundarias.
> - c. Utilizar únicamente iconos abstractos sin ningún texto acompañante para ahorrar el máximo espacio horizontal disponible en la pantalla.
> - d. Combinar iconos reconocibles junto con texto descriptivo y no superar un máximo de 7 ítems (Ley de Miller).

> [!success]- Respuesta
>
> - d. ✅ Icono + texto y como mucho 7 ítems.
>
> *Por qué:* la b rompe la ley de Miller, la c deja los iconos sin texto (y los abstractos son un error en sí mismos) y la a quita el apoyo visual. [[06 - Arquitectura de la información, wireframes y prototipado#6.2 Menú de navegación|Ver T6 · 6.2 Menú de navegación]]

> [!question] P20 · El amarillo
> ¿Qué asociación emocional y usos recomendados corresponden al color amarillo en el diseño de interfaces de usuario?
> - a. Se asocia con el optimismo y la advertencia, siendo adecuado para avisos temporales y elementos gamificados (como en Snapchat o Ikea).
> - b. Se asocia con la calma y la seguridad financiera, recomendándose como color principal en aplicaciones bancarias y redes profesionales.
> - c. Se asocia con la confirmación de operaciones exitosas y la validación de formularios médicos en entornos hospitalarios de urgencias.
> - d. Se asocia con la imposibilidad de interactuar con la pantalla, indicando siempre que la aplicación se ha bloqueado y debe reiniciarse.

> [!success]- Respuesta
>
> - a. ✅ Optimismo y advertencia (Snapchat, Ikea).
>
> *Por qué:* la b describe el **azul** (banca, LinkedIn) y la c el **verde** (éxito, salud). La d no corresponde a ningún color del tema. [[04 - Diseño de interfaz de usuario - Colores, tipografía y layout#3.1 Psicología del color|Ver T4 · 3.1 Psicología del color]]

> [!question] P21 · App de comida saludable
> En el ejemplo de la app de comida saludable de la fase Empatizar, ¿qué necesidad real se descubrió mediante la observación?
> - a. Que los usuarios prefieren comprar exclusivamente comida ultraprocesada a domicilio porque no disponen de cocina en sus viviendas.
> - b. Que los usuarios exigen una red social integrada para competir entre sí publicando fotografías profesionales de sus platos diarios.
> - c. Que los usuarios nunca revisan su nevera y solo utilizan el teléfono móvil para realizar llamadas de voz tradicionales.
> - d. Que los usuarios tiran verduras porque olvidan usarlas a tiempo, necesitando recordatorios de caducidad en lugar de más recetas.

> [!success]- Respuesta
>
> - d. ✅ Tiran verduras porque se olvidan de usarlas, así que necesitan recordatorios de caducidad.
>
> *Por qué:* es el ejemplo del 3.1. Enseña que la **necesidad real** sale de observar al usuario, no de lo que se supone (más recetas). Las demás opciones no aparecen en el tema. [[03 - Introducción al Design Thinking#3.1 Empatizar|Ver T3 · 3.1 Empatizar]]

> [!question] P22 · Iconos de estado
> Según las buenas prácticas del apartado 6.3, ¿dónde deben ubicarse los iconos de estado y cómo se hacen accesibles?
> - a. Como imágenes de fondo decorativas sin texto alternativo para que los lectores de pantalla los omitan.
> - b. Al final del campo (derecha) o integrados en el borde, con texto alternativo aria-label descriptivo.
> - c. Superpuestos en el centro exacto del input tapando los caracteres que escribe el usuario.
> - d. Fuera del formulario en la esquina superior izquierda de la ventana sin ningún atributo accesible.

> [!success]- Respuesta
>
> - b. ✅ A la derecha del campo o en el borde, con `aria-label`.
>
> *Por qué:* un ejemplo de `aria-label` es «Error: email inválido». La a y la d quitan la accesibilidad, y la c tapa lo que escribe el usuario. [[05 - Patrones de diseño de formularios#6.3 Iconografía|Ver T5 · 6.3 Iconografía]]

> [!question] P23 · Usabilidad y UX
> ¿Cuál es la relación y diferencia clave entre usabilidad y experiencia de usuario (UX)?
> - a. La UX es más amplia e incluye emociones, estética, accesibilidad y contexto antes, durante y después del uso; la usabilidad forma parte de ella.
> - b. La usabilidad abarca todas las emociones subjetivas y la estrategia comercial de la marca, mientras que la UX solo mide la velocidad de clic del ratón.
> - c. Son dos términos exactamente sinónimos que se refieren únicamente al grosor de los bordes de las ventanas en sistemas operativos Linux.
> - d. La usabilidad solo se aplica a páginas web informativas y la experiencia de usuario únicamente a videojuegos de consola.

> [!success]- Respuesta
>
> - a. ✅ Usabilidad ⊂ UX.
>
> *Por qué:* la UX incluye la usabilidad y además el diseño emocional, la accesibilidad, la estética, el rendimiento y el contexto. La b invierte los papeles y la c y la d no tienen sentido. [[01 - Planificación de interfaces gráficas#3.2 Diferencias entre usabilidad y experiencia de usuario (UX)|Ver T1 · 3.2 Usabilidad vs UX]]

> [!question] P24 · Complejidad del patrón de bloques
> Según la tabla comparativa de estructuras, ¿qué nivel de complejidad presenta el patrón de bloques y en qué casos se utiliza?
> - a. Presenta complejidad baja y se utiliza cuando hay múltiples temáticas como perfiles de usuario o pedidos.
> - b. Presenta complejidad alta y se reserva exclusivamente para motores de búsqueda predictiva con autocompletado.
> - c. Presenta complejidad alta y sustituye por completo la necesidad de utilizar etiquetas visibles en los inputs.
> - d. Presenta complejidad media y solo puede aplicarse en formularios muy cortos que tengan menos de tres campos.

> [!success]- Respuesta
>
> - a. ✅ Complejidad baja; se usa cuando hay varias temáticas.
>
> *Por qué:* según la tabla, una columna y bloques son de complejidad **baja**, campos dependientes y autocompletado **media**, y wizard **alta**. La b le pone el uso del autocompletado y la c se inventa que sustituye a las etiquetas. [[05 - Patrones de diseño de formularios#3.6 Comparativa de patrones|Ver T5 · 3.6 Comparativa de patrones]]

> [!question] P25 · Escala tipográfica Body y Footnote
> Según la escala tipográfica estándar para móvil y web recogida en el apartado 4.2, ¿qué valores de tamaño y peso corresponden al texto de cuerpo (Body) y a las notas al pie (Footnote)?
> - a. El texto Body tiene un tamaño de 24-32 px con peso Bold, mientras que Footnote tiene un tamaño de 18-22 px con peso SemiBold.
> - b. El texto Body tiene un tamaño fijo de 8 px en cursiva, mientras que Footnote debe tener un tamaño mínimo de 36 px en negrita.
> - c. Ambos elementos comparten exactamente el mismo tamaño de 14 px y peso Medium, diferenciándose únicamente por el subrayado continuo.
> - d. El texto Body tiene un tamaño de 16-18 px con peso Regular, mientras que Footnote tiene un tamaño de 12-14 px con peso Light.

> [!success]- Respuesta
>
> - d. ✅ Body 16–18 px Regular · Footnote 12–14 px Light.
>
> *Por qué:* la escala completa es H1 24–32 Bold, H2 18–22 SemiBold, Body 16–18 Regular y Footnote 12–14 Light. La **a** da los valores de H1 y H2: es la trampa. [[04 - Diseño de interfaz de usuario - Colores, tipografía y layout#4.2 Jerarquía visual|Ver T4 · 4.2 Jerarquía visual]]

> [!question] P26 · Duración de las transiciones del botón
> Según las especificaciones del punto 7.1, ¿qué duración deben tener las transiciones entre estados del botón?
> - a. Una transición instantánea de 0 milisegundos sin cambio de color ni animación de carga visible.
> - b. Una transición lenta de entre 5 y 8 segundos para que el usuario aprecie cada fotograma del cambio en cualquier tipo de formulario.
> - c. Una transición de 2000 milisegundos en la que el botón parpadea en rojo antes de empezar a enviar.
> - d. Una transición suave de entre 300 y 500 milisegundos, acompañando el estado loading con color desaturado.

> [!success]- Respuesta
>
> - d. ✅ Entre 300 y 500 ms.
>
> *Por qué:* en el estado *loading* el color se desatura (de `#2563EB` a `#94A3B8`). La a no da feedback y la b y la c son demasiado lentas. [[05 - Patrones de diseño de formularios#7.1 Botón que cambia a «Enviando...»|Ver T5 · 7.1 Botón «Enviando…»]]

> [!question] P27 · Visibilidad del botón de envío
> ¿Qué regla establecen las normas de usabilidad respecto a la visibilidad del botón de envío principal?
> - a. Debe ocultarse en un menú desplegable secundario para evitar que el usuario lo pulse de forma accidental.
> - b. Debe aparecer solamente cuando el usuario haya rellenado todos los campos opcionales del sistema.
> - c. Debe colocarse únicamente al principio del formulario antes de que el usuario rellene ningún dato.
> - d. Debe permanecer siempre visible en el viewport o ser accesible sin recorrer todo el formulario de nuevo.

> [!success]- Respuesta
>
> - d. ✅ Siempre visible en el *viewport* (fijo abajo o anclado).
>
> *Por qué:* en un formulario largo el CTA tiene que estar a mano. La a lo esconde, la b condiciona su aparición a los campos **opcionales** y la c lo pone donde todavía no sirve. [[05 - Patrones de diseño de formularios#4.2 Normas de usabilidad|Ver T5 · 4.2 Normas de usabilidad]]

> [!question] P28 · Control y libertad del usuario
> ¿En qué consiste el principio de 'Control y libertad del usuario' dentro del diseño de interfaces?
> - a. En ofrecer salidas obvias y mecanismos como deshacer o rehacer (Ctrl + Z) para que el usuario pueda rectificar si se equivoca al usar la app.
> - b. En impedir que el usuario pueda retroceder o cancelar una operación una vez iniciada para asegurar que complete todos los pasos sin distracciones.
> - c. En permitir que cada usuario modifique el código fuente de la interfaz para reorganizar los menús a su antojo mediante programación.
> - d. En eliminar todos los botones de 'Cancelar' y 'Volver atrás' para que la pantalla tenga menos elementos visuales y sea más rápida.

> [!success]- Respuesta
>
> - a. ✅ Salidas obvias y deshacer o rehacer.
>
> *Por qué:* es la «puerta de emergencia». La b y la d quitan precisamente las salidas, y la c confunde la libertad del usuario con editar el código. [[02 - Fundamentos del diseño UI - UX#2.3 Control y libertad del usuario (la puerta de emergencia)|Ver T2 · 2.3 Control y libertad]]

> [!question] P29 · Inter y Open Sans
> Dentro del 'Top 5 de fuentes Sans-Serif para UI' presentadas en el tema, ¿qué característica destaca específicamente en la fuente 'Inter' y cuál en 'Open Sans'?
> - a. Inter es una fuente caligráfica decorativa ideal para formularios médicos y Open Sans es una fuente con serifas finas exclusiva de iOS.
> - b. Inter está optimizada para pantallas de baja resolución y Open Sans ofrece una excelente legibilidad en tamaños pequeños.
> - c. Inter se utiliza únicamente para logotipos impresos en papel y Open Sans está diseñada exclusivamente para titulares de más de 72 píxeles.
> - d. Inter es la tipografía oficial por defecto del sistema operativo Android y Open Sans es la fuente propietaria exclusiva de Apple para macOS.

> [!success]- Respuesta
>
> - b. ✅ Inter, para pantallas de baja resolución; Open Sans, legible en tamaños pequeños.
>
> *Por qué:* el top 5 completo es Roboto (Android, neutral y versátil), Open Sans (tamaños pequeños), Montserrat (títulos), Inter (baja resolución) y SF Pro (iOS). La d les atribuye lo que es de Roboto y de SF Pro. [[04 - Diseño de interfaz de usuario - Colores, tipografía y layout#4.1 Elección de fuentes|Ver T4 · 4.1 Elección de fuentes]]

> [!question] P30 · SCAMPER
> ¿Cuál es el propósito de la técnica SCAMPER dentro de la fase de Idear?
> - a. Prohibir cualquier combinación de herramientas existentes para obligar al equipo a inventar siempre tecnología desde cero.
> - b. Modificar ideas o elementos existentes mediante acciones como Sustituir (ej. texto por iconos) o Combinar funcionalidades.
> - c. Sustituir las sesiones de lluvia de ideas en grupo por un algoritmo automático que genera pantallas sin intervención humana.
> - d. Medir con precisión estadística el tiempo exacto en milisegundos que tarda un usuario en pulsar un botón en la pantalla.

> [!success]- Respuesta
>
> - b. ✅ Modificar ideas existentes (sustituir, combinar…).
>
> *Por qué:* los ejemplos del tema son cambiar texto por iconos (sustituir) e integrar el calendario con la lista de tareas (combinar). La a prohíbe justo lo que hace SCAMPER y la d es medición, no ideación. [[03 - Introducción al Design Thinking#3.3 Idear|Ver T3 · 3.3 Idear]]

> [!question] P31 · Truco del Full-Screen Scroll
> En el patrón de desplazamiento a pantalla completa (Full-Screen Scroll), utilizado en páginas de producto de Apple donde cada bloque ocupa el 100% del viewport, ¿qué propiedad CSS se señala como truco clave?
> - a. La propiedad 'overflow: hidden', que bloquea completamente el desplazamiento vertical e impide que el usuario pueda bajar más allá de la primera sección visible.
> - b. La propiedad 'text-align: justify', que ajusta automáticamente la altura de cada fotografía panorámica al ancho exacto del menú hamburguesa superior.
> - c. La propiedad 'display: table-cell', que divide cada pantalla completa en dieciséis columnas verticales idénticas sin márgenes de separación entre ellas.
> - d. La propiedad 'scroll-snap-type', que permite lograr un ajuste o snapping suave entre secciones mejorando la navegación, especialmente en dispositivos táctiles.

> [!success]- Respuesta
>
> - d. ✅ `scroll-snap-type`.
>
> *Por qué:* hace que cada sección encaje suavemente al hacer scroll. `overflow: hidden` impediría el scroll y `text-align: justify` es para texto, y además en interfaces hay que evitarlo. [[04 - Diseño de interfaz de usuario - Colores, tipografía y layout#5.3 Layouts comunes|Ver T4 · 5.3 Layouts comunes]]

> [!question] P32 · Eliminar fricciones
> ¿Cuál de las siguientes técnicas sirve para eliminar fricciones y evitar emociones negativas como la frustración del usuario?
> - a. Simplificar los flujos de pasos, sustituir códigos técnicos como 'Error 404' por lenguaje humano y ofrecer opciones como '1-Click Order' de Amazon.
> - b. Añadir pasos adicionales de verificación con códigos técnicos complejos en cada pantalla para que el usuario sienta que el sistema es muy riguroso.
> - c. Utilizar botones grises y completamente estáticos sin ningún tipo de animación ni sonido al hacer clic para no distraer al usuario.
> - d. Aumentar la longitud de los formularios de registro a un mínimo de veinte campos obligatorios para recopilar todos los datos posibles.

> [!success]- Respuesta
>
> - a. ✅ Simplificar los flujos, usar lenguaje humano y ofrecer el 1-Click.
>
> *Por qué:* las tres son las técnicas del punto «Eliminar fricciones». La c es el botón «sin emociones» del ejemplo de la ONG, y la b y la d **crean** fricción. [[02 - Fundamentos del diseño UI - UX#3.2 Claves para diseñar emociones|Ver T2 · 3.2 Claves para diseñar emociones]]

> [!question] P33 · Detalles prematuros en un wireframe
> ¿Por qué se considera un error común añadir colores, logotipos e imágenes reales de forma prematura en un Wireframe?
> - a. Porque aumenta el tamaño del archivo hasta el punto de impedir que los desarrolladores puedan abrirlo en sus ordenadores.
> - b. Porque sesga el feedback de los usuarios y clientes hacia la estética en lugar de centrarse en la estructura, el flujo y la usabilidad.
> - c. Porque la legislación vigente sobre accesibilidad web prohíbe mostrar imágenes antes de haber terminado la programación del servidor.
> - d. Porque las herramientas de wireframing como Figma o Balsamiq bloquean automáticamente el archivo del proyecto si se inserta algún color distinto al tono gris.

> [!success]- Respuesta
>
> - b. ✅ Sesga el feedback hacia la estética.
>
> *Por qué:* además, en una etapa temprana es una pérdida de tiempo. La solución es usar grises, formas geométricas, *Lorem ipsum* y una X para el logo. La a, la c y la d se inventan consecuencias técnicas o legales. [[06 - Arquitectura de la información, wireframes y prototipado#5.3 Errores comunes al hacer wireframes|Ver T6 · 5.3 Errores en wireframes]]

> [!question] P34 · Interlineado
> ¿Qué recomendación establece el tema sobre el interlineado (line-height) en dispositivos móviles frente a escritorio (desktop) y qué valor se considera un error común?
> - a. En móvil se recomienda un interlineado de 0.8x para que quepa más texto sin hacer scroll y en desktop de 3.0x, siendo un error grave superar el valor de 1.5x en pantallas táctiles.
> - b. En móvil se recomienda un interlineado de 1.5x (ej. 24px para fuente de 16px) y en desktop de 1.4x, considerándose un error común bajar de 1.2x porque deja el texto apretado.
> - c. En móvil se recomienda un interlineado fijo de 10px independientemente del tamaño de fuente y en desktop se exige utilizar siempre interlineado simple (1.0x) en todos los bloques.
> - d. Tanto en móvil como en desktop debe evitarse cualquier ajuste de line-height en CSS, dejando que cada navegador aplique un espaciado aleatorio entre líneas según el idioma.

> [!success]- Respuesta
>
> - b. ✅ 1,5× en móvil y 1,4× en escritorio; el error es bajar de 1,2×.
>
> *Por qué:* en escritorio es un poco menor porque las líneas son más largas. La a y la c dan valores por debajo de 1,2×, que es justo el error. [[04 - Diseño de interfaz de usuario - Colores, tipografía y layout#4.3 Espaciado y alineación|Ver T4 · 4.3 Espaciado y alineación]]

> [!question] P35 · Balsamiq
> ¿Qué característica distingue especialmente a Balsamiq frente a otras herramientas de diseño visual?
> - a. Genera automáticamente videojuegos en 3D con gráficos fotorrealistas listos para consola.
> - b. Es un editor exclusivo para retoque fotográfico profesional y montaje cinematográfico.
> - c. Solo permite trabajar en equipo en tiempo real desde navegadores móviles sin soporte para ordenadores de sobremesa.
> - d. Simula el estilo de boceto a mano para crear wireframes rápidos y centrarse en la estructura y usabilidad.

> [!success]- Respuesta
>
> - d. ✅ Estilo de boceto a mano (*sketch-like*).
>
> *Por qué:* en el tema 6 aparecen sus desventajas: es poco colaborativo y se queda corto para flujos complejos, así que la c es falsa. La a y la b no tienen nada que ver con Balsamiq. [[01 - Planificación de interfaces gráficas#8.1 Introducción a herramientas visuales|Ver T1 · 8.1 Herramientas visuales]]

> [!question] P36 · Rediseño de Snapchat en 2018
> ¿Qué consecuencias tuvo para Snapchat en 2018 el error de rediseñar su interfaz (UI) sin considerar los hábitos de sus usuarios (UX)?
> - a. Provocó 1,2 millones de quejas de usuarios y una caída del 25% en sus ingresos.
> - b. Generó un aumento inmediato del 25% en sus ingresos diarios y más de un millón de valoraciones positivas en las tiendas de aplicaciones.
> - c. Obligó a la empresa a cerrar sus servidores durante seis meses para volver a programar toda la aplicación desde cero.
> - d. No tuvo ninguna repercusión negativa porque los usuarios siempre agradecen que se cambien todos los menús de sitio sin previo aviso.

> [!success]- Respuesta
>
> - a. ✅ 1,2 millones de quejas y −25 % de ingresos.
>
> *Por qué:* es el «caso real» del error de trabajar en silos. La b usa las mismas cifras pero en positivo, que es la trampa. [[02 - Fundamentos del diseño UI - UX#7.3 Errores comunes en la colaboración|Ver T2 · 7.3 Errores en la colaboración]]

> [!question] P37 · Breakpoints y tipografía responsive
> ¿Cuáles son los puntos de corte (breakpoints) típicos en Media Queries CSS para móvil, tablet y desktop indicados en el tema, junto con su escala tipográfica responsive?
> - a. Móvil (<320px) con títulos de 48px y cuerpo de 28px; Tablet (320px-480px); y Desktop (>480px) con títulos de 14px y cuerpo de 10px.
> - b. Móvil (<1024px) con títulos de 16px y cuerpo de 12px; Tablet (1024px-1920px); y Desktop (>1920px) con títulos de 20px y cuerpo de 14px.
> - c. Móvil (<500px) con títulos de 32px y cuerpo de 20px; Tablet (500px-800px); y Desktop (>800px) manteniendo exactamente los mismos tamaños de fuente que en móvil.
> - d. Móvil (<768px) con títulos de 22px y cuerpo de 16px; Tablet (768px-1024px); y Desktop (>1024px) con títulos de 28px y cuerpo de 18px.

> [!success]- Respuesta
>
> - d. ✅ < 768 / 768–1024 / > 1024 px; móvil 22/16 y escritorio 28/18.
>
> *Por qué:* los tamaños **crecen** en escritorio. La a los reduce, la b pone el cuerpo por debajo de 16 px y la c mantiene los mismos tamaños en todas las pantallas. [[04 - Diseño de interfaz de usuario - Colores, tipografía y layout#6.2 Buenas prácticas para mobile-first|Ver T4 · 6.2 Mobile-first]]

> [!question] P38 · Cuándo elegir Flutter
> ¿En qué escenario específico recomienda el tema elegir Flutter directamente para prototipar?
> - a. Cuando el objetivo exclusivo del prototipo es mostrar una presentación estática de diapositivas sin interacción.
> - b. Cuando la aplicación solo va a consistir en un documento PDF estático sin navegación ni entrada de datos.
> - c. Cuando el equipo ya domina Flutter para desarrollo y se necesita validar flujos con lógica compleja, como una pasarela de pago o funcionalidad real.
> - d. Cuando ningún miembro del equipo sabe programar en ningún lenguaje y se dispone únicamente de diez minutos para dibujar un esquema muy rápido en papel.

> [!success]- Respuesta
>
> - c. ✅ Cuando el equipo ya usa Flutter y hay que validar lógica compleja.
>
> *Por qué:* Flutter da prototipos **funcionales** que se prueban en dispositivos reales. La a y la b no necesitan interacción y la d pide papel, no código. [[06 - Arquitectura de la información, wireframes y prototipado#12.4 ¿Cuándo elegir Flutter para prototipar?|Ver T6 · 12.4 Cuándo elegir Flutter]]

> [!question] P39 · Qué más incluye una guía de estilo
> Además de colores, tipografías, botones e iconos, ¿qué otros aspectos suele incluir una guía de estilo?
> - a. Componentes reutilizables (menús, formularios, modales), espaciados, márgenes y pautas de accesibilidad.
> - b. Las nóminas del equipo de desarrollo, el inventario de mobiliario de oficina y las facturas de suministro eléctrico.
> - c. Las contraseñas de administrador de todos los usuarios registrados en la plataforma.
> - d. El manual de desmontaje físico de los teléfonos móviles compatibles con la aplicación.

> [!success]- Respuesta
>
> - a. ✅ Componentes, espaciado, márgenes y accesibilidad.
>
> *Por qué:* también incluye estilos de texto, imágenes, interacciones y animaciones. Las demás opciones no tienen relación con el diseño. [[01 - Planificación de interfaces gráficas#5.2 Elementos comunes en una guía de estilo|Ver T1 · 5.2 Elementos de una guía de estilo]]

> [!question] P40 · Utilidad del mapa de pantallas
> ¿Qué utilidad principal aporta el mapa de pantallas durante la planificación del proyecto?
> - a. Sustituye por completo la necesidad de realizar pruebas de usabilidad con usuarios reales.
> - b. Permite compilar automáticamente la aplicación para Android e iOS sin escribir una sola línea de código.
> - c. Sirve para medir la temperatura de la pantalla mientras se ejecutan animaciones pesadas.
> - d. Permite visualizar la estructura global de la aplicación y planificar el desarrollo progresivo.

> [!success]- Respuesta
>
> - d. ✅ Ver la estructura global y planificar el desarrollo progresivo.
>
> *Por qué:* es la definición del Tema 1 (7.4). El Tema 6 añade que evita las pantallas «huérfanas» y ayuda a calcular el alcance. Nada sustituye a las pruebas (a). [[01 - Planificación de interfaces gráficas#7.4 Mapa de pantallas o módulos|Ver T1 · 7.4 Mapa de pantallas]]

> [!question] P41 · Ley de proximidad
> ¿En qué consiste la 'Ley de Proximidad' aplicada al espaciado y agrupación en una interfaz gráfica?
> - a. Todos los elementos de la pantalla deben tener exactamente la misma separación en píxeles entre sí sin importar si pertenecen al mismo bloque temático.
> - b. Los botones de acción principales deben colocarse lo más lejos posible de los campos de formulario a los que hacen referencia para evitar clics.
> - c. Los textos y las imágenes de distintos productos deben superponerse unos encima de otros para ahorrar espacio vertical en la pantalla.
> - d. Los elementos que están relacionados entre sí deben colocarse juntos, mientras que los elementos no relacionados deben tener espacio que los separe.

> [!success]- Respuesta
>
> - d. ✅ Lo relacionado, junto; lo no relacionado, separado.
>
> *Por qué:* un ejemplo es separar «Datos personales» de «Datos de pago». La a es la trampa: un espaciado idéntico entre todo **impide** ver los grupos. [[02 - Fundamentos del diseño UI - UX#5.2 Técnicas para dominar la jerarquía visual|Ver T2 · 5.2 Jerarquía visual]]

> [!question] P42 · Atajo para crear un componente en Figma
> ¿Qué atajo de teclado permite convertir un elemento seleccionado en un 'Component' en Figma según el tema?
> - a. Ctrl + Shift + P.
> - b. Ctrl + Alt + K.
> - c. Alt + F4.
> - d. Ctrl + G.

> [!success]- Respuesta
>
> - b. ✅ `Ctrl + Alt + K`.
>
> *Por qué:* los otros atajos también salen en el tema, pero hacen otra cosa: `Ctrl + Shift + P` es Present (vista previa), `Ctrl + G` son los grids y layout guides, y `Alt + F4` cierra la ventana. [[06 - Arquitectura de la información, wireframes y prototipado#11.3 Microinteracciones avanzadas|Ver T6 · 11.3 Microinteracciones en Figma]]

> [!question] P43 · Figura-fondo
> En el diseño de interfaces, ¿para qué resulta fundamental el principio Gestalt de Figura-fondo?
> - a. Para mezclar el color del texto con el del fondo hasta que resulten indistinguibles.
> - b. Para agrupar botones que tienen exactamente el mismo tamaño y forma geométrica.
> - c. Para distinguir claramente un objeto principal (figura) de su entorno (fondo) y enfocar la atención del usuario.
> - d. Para asegurar que todos los elementos de una página web se distribuyan de forma estrictamente simétrica en ambos ejes.

> [!success]- Respuesta
>
> - c. ✅ Distinguir la figura del fondo para enfocar la atención.
>
> *Por qué:* la b describe la **semejanza** y la d la **simetría**, que son otros principios Gestalt. La a es lo contrario de la figura-fondo. [[01 - Planificación de interfaces gráficas#4.1 Teoría de la Gestalt aplicada al diseño|Ver T1 · 4.1 Gestalt]]

> [!question] P44 · Romper «Reconocimiento > Recuerdo»
> ¿Qué error común ejemplifica el incumplimiento del principio 'Reconocimiento > Recuerdo' en una aplicación móvil?
> - a. Una aplicación de banca móvil que esconde una función principal como realizar transferencias dentro de un menú hamburguesa.
> - b. Una tienda online como Amazon que muestra sus categorías principales en un menú desplegable amplio para que nada quede escondido.
> - c. Un periódico digital que coloca los titulares más importantes en la parte superior con un tamaño de letra mayor que el resto.
> - d. Un reproductor de música que mantiene siempre visibles los botones de reproducir, pausar y avanzar canción en la barra inferior.

> [!success]- Respuesta
>
> - a. ✅ La banca que esconde las transferencias en el ☰.
>
> *Por qué:* es el «error común» literal del apartado. La b es su «ejemplo real» positivo, y la c y la d también **cumplen** el principio. [[02 - Fundamentos del diseño UI - UX#2.5 Reconocimiento antes que recuerdo (¿dónde estaba eso? ¡ah, aquí!)|Ver T2 · 2.5 Reconocimiento]]

> [!question] P45 · Prototipo de media fidelidad
> ¿Para qué uso principal resulta más adecuado un prototipo de 'Media fidelidad'?
> - a. Para realizar presentaciones a personas externas como clientes o inversores, incorporando algunos estilos visuales y transiciones básicas.
> - b. Para realizar únicamente bocetos rápidos a lápiz en escala de grises sin ningún estilo visual ni transición.
> - c. Para realizar la validación técnica final pixel-perfect con animaciones complejas, microinteracciones y gestos táctiles antes de pasar a producción.
> - d. Para sustituir el código del servidor en la nube una vez que la aplicación ya tiene millones de usuarios activos.

> [!success]- Respuesta
>
> - a. ✅ Presentaciones a clientes o inversores.
>
> *Por qué:* según la tabla del 9.3, la **baja** fidelidad (b) sirve para el testeo inicial de flujos y la **alta** (c) para la validación final *pixel-perfect*. [[06 - Arquitectura de la información, wireframes y prototipado#9.3 Niveles de fidelidad en prototipos|Ver T6 · 9.3 Fidelidad]]

> [!question] P46 · Ideación en FocusFlow
> ¿Cómo transformó 'FocusFlow' el problema de la procrastinación durante la fase de Idear?
> - a. Combinando salas de estudio colaborativo pasivo, gamificación tipo RPG con evolución de avatar y un temporizador Pomodoro con economía de tokens.
> - b. Implementando un sistema punitivo que bloquea el ordenador del estudiante durante 48 horas seguidas si abandona cualquier sesión de lectura académica.
> - c. Eliminando cualquier elemento visual o social de la pantalla para mostrar únicamente un cronómetro numérico en blanco y negro.
> - d. Sustituyendo el estudio individual por exámenes obligatorios cada diez minutos corregidos manualmente por los desarrolladores.

> [!success]- Respuesta
>
> - a. ✅ Lo social, la gamificación RPG, el avatar y el Pomodoro con tokens.
>
> *Por qué:* son las ideas elegidas para responder a los tres HMW. FocusFlow nace de que bloquear no basta (b) y de que el aislamiento es parte del problema (c). [[03 - Introducción al Design Thinking#6.4 Fase 3 Idear - Generación de soluciones innovadoras|Ver T3 · 6.4 Idear en FocusFlow]]

> [!question] P47 · Color primario frente a secundario
> En la estructura profesional de una paleta de color UI, ¿qué diferencia de uso existe entre el color primario y el color secundario?
> - a. El color primario se utiliza únicamente para los bordes de las tarjetas y el texto secundario, mientras que el color secundario se reserva exclusivamente para el fondo general de la página.
> - b. El color primario indica siempre mensajes de error o peligro de borrado, mientras que el color secundario indica que una transacción bancaria se ha completado con éxito.
> - c. El color primario solo es visible en ordenadores de escritorio y el color secundario aparece automáticamente cuando el usuario gira el teléfono móvil en horizontal.
> - d. El color primario representa la marca y se usa en botones principales y elementos clave, mientras que el secundario complementa al primario y se aplica en botones secundarios y highlights.

> [!success]- Respuesta
>
> - d. ✅ El primario es la marca (botones principales) y el secundario lo complementa (botones secundarios, *highlights*).
>
> *Por qué:* la a describe los **neutros** (bordes, fondos, texto secundario) y la b los **colores de estado** (error y éxito). La c no tiene sentido. [[04 - Diseño de interfaz de usuario - Colores, tipografía y layout#3.2 Creación de paletas de color|Ver T4 · 3.2 Paletas]]

> [!question] P48 · Feedback global
> ¿Qué elementos interactivos y colores se recomiendan en el apartado 6.2 para el feedback global?
> - a. Únicamente texto plano en color negro sin iconos de alerta ni enlaces de navegación rápida.
> - b. Azul oscuro para errores críticos, gris claro para éxito y ausencia total de botones de acción.
> - c. Rojo para errores, verde para éxito, amarillo para advertencias y botones como 'Corregir campos'.
> - d. Parpadeos en color neón cada segundo sin ofrecer información sobre los siguientes pasos a seguir.

> [!success]- Respuesta
>
> - c. ✅ Rojo, verde y amarillo, con botones como «Corregir campos».
>
> *Por qué:* el feedback global también usa alertas con iconos (⚠️) y enlaces a los campos que fallan. Las demás opciones quitan los iconos, cambian el código de colores o no orientan al usuario. [[05 - Patrones de diseño de formularios#6.2 Feedback global (al final del formulario)|Ver T5 · 6.2 Feedback global]]

> [!question] P49 · Qué resuelve la nomenclatura universal
> ¿Qué tres problemas principales resuelve este sistema agnóstico de nomenclatura según la conclusión del tema 10?
> - a. La compilación automática de código HTML a binario nativo sin necesidad de intervención humana directa.
> - b. La eliminación de las pruebas de accesibilidad WCAG en aplicaciones desarrolladas con Flutter o React en cualquier tipo de formulario.
> - c. La traducción automática de todas las etiquetas visibles del formulario a cincuenta idiomas distintos.
> - d. La unificación entre equipos web y móvil, la mantenibilidad a largo plazo y la portabilidad entre frameworks.

> [!success]- Respuesta
>
> - d. ✅ Unificación entre equipos web y móvil, mantenibilidad y portabilidad.
>
> *Por qué:* es la conclusión literal del apartado 10. Una convención de nombres no compila, no traduce y no sustituye a las pruebas. [[05 - Patrones de diseño de formularios#10.1 Convenciones generales multiplataforma|Ver T5 · 10.1 Nomenclatura]]

> [!question] P50 · Error en el mapa de pantallas
> ¿Qué error común suele cometerse al crear un Mapa de pantallas según el temario?
> - a. Conectar mediante flechas las relaciones jerárquicas padre-hijo entre las distintas pantallas del sistema.
> - b. Incluir las ventanas modales y los pop-ups dentro del listado general de vistas de la aplicación.
> - c. Agrupar todas las pantallas por módulos funcionales lógicos como 'Perfil' o 'Configuración' para mantener el orden visual del diagrama general del sistema.
> - d. Olvidar los estados de error (como 'No hay tareas') y omitir las transiciones de retorno (como qué ocurre al pulsar 'Atrás').

> [!success]- Respuesta
>
> - d. ✅ Olvidar los estados de error y las transiciones de «Atrás».
>
> *Por qué:* **trampa**: la a, la b y la c son los tres pasos de **cómo crear** el mapa (listar las vistas con sus modales, conectar con flechas y agrupar por módulos), no errores. [[06 - Arquitectura de la información, wireframes y prototipado#4.1 Mapa de pantallas|Ver T6 · 4.1 Mapa de pantallas]]

> [!question] P51 · Cuándo usar una sola columna
> ¿En qué situaciones se recomienda emplear la estructura de formulario de una sola columna?
> - a. En dispositivos móviles, procesos lineales como login o registro y formularios con menos de 10 campos.
> - b. Únicamente en aplicaciones de escritorio de pantalla ancha donde nunca se acceda desde teléfono móvil.
> - c. En procesos de compra con más de 25 campos que requieren múltiples subsecciones paralelas en pantalla.
> - d. En cuestionarios estadísticos complejos con jerarquías de datos de cinco niveles de profundidad.

> [!success]- Respuesta
>
> - a. ✅ Móvil, procesos lineales y menos de 10 campos.
>
> *Por qué:* los formularios largos con secciones (c) piden un **wizard**, y las jerarquías de datos (d) piden **campos dependientes**. La b va justo al revés, porque la columna única es ideal para el móvil. [[05 - Patrones de diseño de formularios#3.1 Formulario de una sola columna|Ver T5 · 3.1 Una sola columna]]

> [!question] P52 · Iterativo y no lineal
> ¿Qué refleja el carácter 'iterativo y no lineal' del Design Thinking cuando se detecta un fallo al testear un prototipo?
> - a. Que el proyecto debe cancelarse de inmediato y descartarse todo lo aprendido hasta ese momento sin posibilidad de realizar ajustes.
> - b. Que los usuarios entrevistados deben ser sustituidos por robots automatizados para evitar que cambien de opinión durante las pruebas.
> - c. Que el equipo debe continuar obligatoriamente hacia la fase final de programación sin volver atrás para respetar el calendario lineal.
> - d. Que se puede retroceder a fases anteriores como idear o empatizar para corregir el rumbo, ya que ningún prototipo es sagrado.

> [!success]- Respuesta
>
> - d. ✅ Volver a idear o a empatizar, porque ningún prototipo es sagrado.
>
> *Por qué:* el ejemplo del tema es un e-commerce: si no encuentran el botón de compra, se vuelve a idear. La c describe el enfoque tradicional y la a tira todo lo aprendido. [[03 - Introducción al Design Thinking#2.2 Iterativo y no lineal|Ver T3 · 2.2 Iterativo y no lineal]]

> [!question] P53 · Momento del feedback inline
> En el feedback inline, ¿qué diferencia de activación existe entre validaciones simples y validaciones complejas?
> - a. Las validaciones de longitud solo se muestran cuando el usuario cierra la sesión de su cuenta personal.
> - b. Las complejas se ejecutan en cada pulsación de tecla y las simples únicamente al reiniciar el navegador.
> - c. Tanto las simples como las complejas deben esperar siempre a que el usuario envíe el formulario completo.
> - d. Las simples (longitud) se activan durante la escritura y las complejas (disponibilidad) al perder foco.

> [!success]- Respuesta
>
> - d. ✅ Las simples durante la escritura y las complejas al perder el foco.
>
> *Por qué:* es el «momento de activación» del 6.1. La b lo invierte y la a y la c retrasan el feedback. Ojo: la tabla del 6.5 pone el **formato** en *blur*. [[05 - Patrones de diseño de formularios#6.1 Feedback inline (junto al campo)|Ver T5 · 6.1 Feedback inline]]

> [!question] P54 · Colores de un campo con error
> Según la guía de color del punto 6.4, ¿qué combinación cromática se propone para destacar un campo con error?
> - a. Color amarillo pálido sin borde ni fondo diferenciado para no alarmar al usuario ante un fallo.
> - b. Rojo (#DC3545) para texto y borde acompañado de un fondo claro (#FFEBEE) para destacar el campo.
> - c. Color negro sobre fondo gris oscuro para mantener una estética minimalista sin alertas visuales.
> - d. Fondo rojo puro saturado (#FF0000) con texto en verde brillante (#00FF00) para máximo contraste.

> [!success]- Respuesta
>
> - b. ✅ Rojo `#DC3545` para el texto y el borde, con fondo `#FFEBEE`.
>
> *Por qué:* el éxito usa `#28A745` con fondo `#E8F5E9`. La d combina rojo y verde, que hay que evitar por el daltonismo (y el 9.3 desaconseja expresamente `#FF0000` y `#00FF00`). La a no se ve y la c no contrasta. [[05 - Patrones de diseño de formularios#6.4 Color y texto (rojo/verde + mensajes claros)|Ver T5 · 6.4 Color y texto]]

> [!question] P55 · Error accesible para daltónicos
> ¿Qué práctica inclusiva recomienda el tema para comunicar un error en una interfaz sin perjudicar a usuarios con daltonismo o dificultades visuales?
> - a. Combinar texto de color verde brillante sobre un fondo rojo intenso para generar la máxima vibración cromática posible en pantalla.
> - b. Utilizar únicamente un cambio sutil de tonalidad roja en el borde del campo sin añadir ningún texto ni símbolo gráfico adicional en pantalla.
> - c. Mostrar texto de color amarillo pastel sobre un fondo blanco puro, ya que es la combinación con mayor legibilidad universal.
> - d. No depender nunca exclusivamente del color, combinando el color rojo con un icono de advertencia y un texto explicativo como 'Error'.

> [!success]- Respuesta
>
> - d. ✅ Color + icono + texto.
>
> *Por qué:* la a y la c son justo las combinaciones que el tema manda evitar (rojo/verde y amarillo sobre blanco), y la b depende solo del color. [[04 - Diseño de interfaz de usuario - Colores, tipografía y layout#3.3 Contraste y accesibilidad|Ver T4 · 3.3 Contraste y accesibilidad]]

> [!question] P56 · Testeo de la app de fitness
> En el ejemplo de testeo de la app de fitness del tema, ¿qué se descubrió y qué solución se aplicó?
> - a. Se descubrió que los usuarios ignoraban el tutorial inicial, por lo que se sustituyó por un onboarding interactivo.
> - b. Se descubrió que los usuarios preferían un menú oculto sin instrucciones ni ayudas visuales de ningún tipo en pantalla.
> - c. Se descubrió que ningún usuario utilizaba el teléfono móvil para hacer deporte, por lo que se canceló la aplicación.
> - d. Se descubrió que los usuarios leían el tutorial tres veces seguidas, por lo que se amplió con veinte páginas más de texto.

> [!success]- Respuesta
>
> - a. ✅ Ignoraban el tutorial, así que se cambió por un *onboarding* interactivo.
>
> *Por qué:* es el ejemplo de la fase Testear y de la idea de observar lo que **hacen**, no lo que dicen. La d dice justo lo contrario. [[03 - Introducción al Design Thinking#3.5 Testear|Ver T3 · 3.5 Testear]]

> [!question] P57 · Orden natural de llenado
> Dentro del principio de Flujo Lógico, ¿qué secuencia y orden natural de llenado se recomienda seguir?
> - a. Solicitar primero el código postal y la puerta antes de pedir el país o la dirección completa.
> - b. Comenzar por las preferencias opcionales y dejar los datos de identificación para el último paso.
> - c. Alternar de forma aleatoria preguntas personales y técnicas para mantener la atención del usuario.
> - d. Avanzar de lo general a lo específico, pasando de información personal a contacto y preferencias.

> [!success]- Respuesta
>
> - d. ✅ De lo general a lo específico: personales → contacto → preferencias.
>
> *Por qué:* la a es el «salto» que pone el tema como ejemplo de lo que hay que evitar (el código postal antes que la dirección). La b invierte el orden y la c no lo tiene. [[05 - Patrones de diseño de formularios#2.3 Flujo lógico|Ver T5 · 2.3 Flujo lógico]]

> [!question] P58 · Por qué 12 columnas
> Según la tabla de sistemas de rejillas (Grids) del apartado 5.2, ¿por qué se utiliza la rejilla de 12 columnas en el diseño web?
> - a. Porque obliga a que todas las páginas web tengan exactamente 12 bloques de texto independientes dispuestos en una única fila horizontal con scroll lateral.
> - b. Porque es el único sistema de rejilla compatible con los teléfonos móviles de pantalla pequeña, donde siempre se muestran las 12 columnas simultáneamente.
> - c. Porque elimina la necesidad de utilizar márgenes o canalillos (gutters) entre elementos, pegando todas las imágenes entre sí automáticamente.
> - d. Porque ofrece máxima flexibilidad para layouts adaptativos complejos al permitir múltiples combinaciones divisibles, como 4+4+4 o 3+6+3.

> [!success]- Respuesta
>
> - d. ✅ Da la máxima flexibilidad, con combinaciones como 4+4+4 o 3+6+3.
>
> *Por qué:* en móvil se usan **4** columnas, así que la b es falsa. El grid sí define *gutters* (c), y el scroll horizontal (a) es un error. [[04 - Diseño de interfaz de usuario - Colores, tipografía y layout#5.2 Rejillas (grids)|Ver T4 · 5.2 Grids]]

> [!question] P59 · Qué evitar según el checklist final
> ¿Cuál de los siguientes patrones debe evitarse según el checklist de validación final (punto 9.5)?
> - a. Ofrecer alternativas accesibles de audio o correo electrónico para resolver verificaciones CAPTCHA.
> - b. Usar etiquetas div como pseudo-botones, validar solo por color y aplicar timeouts sin aviso previo.
> - c. Cumplir con el estándar WCAG 2.1 nivel AA exigido legalmente en más de cuarenta países.
> - d. Permitir el aumento del tamaño de texto hasta un 200% sin que se rompa el diseño del formulario.

> [!success]- Respuesta
>
> - b. ✅ Los `div` como pseudo-botones, validar solo por color y los *timeouts* sin aviso.
>
> *Por qué:* son los tres «patrones a evitar» del 9.5. **Trampa**: la a y la d son las «mejores prácticas adicionales» del mismo checklist, y la c es su conclusión. Todas salen del mismo apartado, así que hay que fijarse en que la pregunta pide lo que se **evita**. [[05 - Patrones de diseño de formularios#9.5 Checklist de validación final|Ver T5 · 9.5 Checklist final]]

> [!question] P60 · Regla de oro de la navegación global
> ¿Cuál es la 'regla de oro' recomendada en el tema para la navegación Global de una interfaz?
> - a. Incluir al menos quince enlaces directos en la barra superior principal para evitar que el usuario tenga que abrir submenús o secciones internas.
> - b. Ocultar completamente el menú global cuando el usuario accede a una subsección interna para que no pueda volver al inicio.
> - c. Cambiar el orden y los iconos de los elementos del menú global cada vez que el usuario recarga la aplicación.
> - d. Limitar el menú global a un máximo de 5 a 7 ítems aplicando la Ley de Miller, haciéndolo accesible desde cualquier pantalla.

> [!success]- Respuesta
>
> - d. ✅ De 5 a 7 ítems (Miller), accesible desde cualquier pantalla.
>
> *Por qué:* la a rompe la ley de Miller, la b contradice la definición de navegación «global» y la c rompe la consistencia. [[06 - Arquitectura de la información, wireframes y prototipado#3.2 Navegación|Ver T6 · 3.2 Navegación]]

### Test 2 · Tema 2 (Fundamentos UI/UX)

> [!question] T2-P1 · Enfoque de la UI
> ¿Cuál es el enfoque principal del diseño de UI?
> - a. Emociones y satisfacción.
> - b. Funcionalidad del código.
> - c. Elementos visuales como colores y botones.
> - d. Estrategia de negocio.

> [!success]- Respuesta
>
> - c. ✅ Elementos visuales como colores y botones.
>
> *Por qué:* la UI es lo **tangible** (colores, tipografía, botones, iconos). Las emociones y la satisfacción (a) son UX, y el código (b) y el negocio (d) no son el foco de ninguna de las dos. [[02 - Fundamentos del diseño UI - UX#1.1 ¿UI o UX? Diferencias clave|Ver T2 · 1.1 UI o UX]]

> [!question] T2-P2 · Qué representa la UX
> ¿Qué representa principalmente la UX en el diseño?
> - a. La apariencia visual del producto.
> - b. La experiencia y satisfacción del usuario durante el uso.
> - c. El código estructural del sitio web.
> - d. La estrategia de marketing.

> [!success]- Respuesta
>
> - b. ✅ La experiencia y la satisfacción del usuario.
>
> *Por qué:* la UX es lo **intangible**: emociones, eficiencia y satisfacción, el «viaje» del usuario. La apariencia (a) es UI. [[02 - Fundamentos del diseño UI - UX#1.1 ¿UI o UX? Diferencias clave|Ver T2 · 1.1 UI o UX]]

> [!question] T2-P3 · Simplificar y reducir el abandono
> ¿Cuál es una técnica común para hacer un proceso en una app más simple y reducir el abandono?
> - a. Agregar más pasos en el proceso.
> - b. Minimizar pasos y usar progresión visible.
> - c. Quitar la retroalimentación al usuario.
> - d. Hacer las opciones menos visibles.

> [!success]- Respuesta
>
> - b. ✅ Minimizar los pasos y mostrar el progreso («Paso 1 de 3»).
>
> *Por qué:* es el tercer pilar del diseño centrado en tareas: cada paso extra resta un 10 % de conversión. La a, la c y la d empeoran la experiencia. [[02 - Fundamentos del diseño UI - UX#6.2 Los tres pilares del diseño centrado en tareas|Ver T2 · 6.2 Tres pilares]]

> [!question] T2-P4 · Qué mantiene igual la consistencia
> Según el principio de consistencia en UI, ¿qué debe mantenerse igual en toda la interfaz?
> - a. El tamaño de los botones.
> - b. Los colores para acciones similares y la tipografía.
> - c. La ubicación del logo.
> - d. La cantidad de texto en cada pantalla.

> [!success]- Respuesta
>
> - b. ✅ Los colores para acciones similares y la tipografía.
>
> *Por qué:* las reglas de oro de la consistencia son el mismo color para acciones similares (verde = guardar, rojo = eliminar), una tipografía uniforme y los mismos iconos. La a y la c son detalles sueltos y la d no tiene relación. [[02 - Fundamentos del diseño UI - UX#2.1 Consistencia (el déjà vu positivo)|Ver T2 · 2.1 Consistencia]]

> [!question] T2-P5 · Mensaje de éxito
> ¿Qué indica un mensaje de éxito en un formulario?
> - a. Que hay errores que corregir.
> - b. Que la acción se realizó correctamente.
> - c. Que el proceso debe repetirse.
> - d. Que el usuario debe esperar.

> [!success]- Respuesta
>
> - b. ✅ Que la acción se realizó correctamente.
>
> *Por qué:* confirma que todo ha ido bien y suele indicar el siguiente paso («✔ Registro exitoso. Revise su email»). Los errores (a) y la espera (d) tienen sus propios mensajes y estados. [[05 - Patrones de diseño de formularios#6.2 Feedback global (al final del formulario)|Ver T5 · 6.2 Feedback global]]

> [!question] T2-P6 · Regla 80/20
> La «regla 80/20» en diseño se refiere a:
> - a. El 80 % del tiempo dedicado a la estética.
> - b. El 80 % del contenido visible en pantalla.
> - c. El 20 % de funciones que generan el 80 % del uso.
> - d. El porcentaje de usuarios satisfechos.

> [!success]- Respuesta
>
> - c. ✅ El 20 % de las funciones genera el 80 % del uso.
>
> *Por qué:* hay que identificar ese 20 % y hacerlo obvio. Las demás opciones se inventan el significado de los porcentajes. [[02 - Fundamentos del diseño UI - UX#6.2 Los tres pilares del diseño centrado en tareas|Ver T2 · 6.2 Tres pilares]]

> [!question] T2-P7 · Acción con un solo clic
> ¿Cuál es un ejemplo de acción con un solo clic para simplificar procesos?
> - a. Agregar un producto al carrito.
> - b. Buscar en Google.
> - c. Comprar en Amazon con «Compra ahora» en un solo botón.
> - d. Crear una cuenta desde cero.

> [!success]- Respuesta
>
> - c. ✅ El «Comprar ahora» (*1-Click*) de Amazon.
>
> *Por qué:* es el ejemplo literal de los apuntes, en dos sitios: las acciones con un solo clic (6.2) y el *1-Click Order*, que elimina el carrito (3.2). Añadir al carrito (a) sigue obligando a pasar por el checkout. [[02 - Fundamentos del diseño UI - UX#6.2 Los tres pilares del diseño centrado en tareas|Ver T2 · 6.2 Tres pilares]]

> [!question] T2-P8 · Qué es un wireframe
> ¿Qué es un wireframe?
> - a. Un prototipo final visual.
> - b. Un esquema funcional y básico para planear la interfaz.
> - c. El código fuente del sitio.
> - d. Un mapa de calor de clics.

> [!success]- Respuesta
>
> - b. ✅ Un esquema funcional y básico (baja fidelidad).
>
> *Por qué:* muestra la disposición, la jerarquía y la funcionalidad sin detalles visuales. El «final visual» (a) sería un mockup o un prototipo de alta fidelidad, y el mapa de calor (d) es una herramienta de análisis. [[06 - Arquitectura de la información, wireframes y prototipado#5. ¿Qué es un wireframe?|Ver T6 · 5. Qué es un wireframe]]

> [!question] T2-P9 · Testing con usuarios
> ¿Qué significa hacer un «testing con usuarios»?
> - a. Revisar el código en busca de errores.
> - b. Observar cómo los usuarios interactúan con el prototipo para encontrar mejoras.
> - c. Crear todos los diseños en Photoshop.
> - d. Publicar la app y esperar comentarios.

> [!success]- Respuesta
>
> - b. ✅ Observar cómo interactúan los usuarios con el prototipo.
>
> *Por qué:* se validan las suposiciones con usuarios reales, observando lo que **hacen** y no solo lo que dicen. Esperar a publicar (d) es justo lo que se intenta evitar. [[03 - Introducción al Design Thinking#3.5 Testear|Ver T3 · 3.5 Testear]]

> [!question] T2-P10 · Feedback táctil
> ¿Cuál es un ejemplo de feedback táctil en un botón?
> - a. Cambio de color en la pantalla.
> - b. Vibración o respuesta al tocar.
> - c. Cambio de fuente del texto.
> - d. Disminución del tamaño del botón.

> [!success]- Respuesta
>
> - b. ✅ Vibración o respuesta al tocar.
>
> *Por qué:* «táctil» quiere decir que se siente con el tacto: en móvil es la vibración sutil al completar una acción. El cambio de color (a) es feedback **visual**. [[05 - Patrones de diseño de formularios#7.1 Botón que cambia a «Enviando...»|Ver T5 · 7.1 Botón «Enviando…»]]

> [!question] T2-P11 · Lo que no previene errores
> ¿Cuál de estos **no** ayuda a prevenir errores en interfaces?
> - a. Validación en tiempo real.
> - b. Desactivar botones hasta que todo esté correcto.
> - c. Mostrar todos los errores solo después de enviar el formulario.
> - d. Mensajes claros y específicos.

> [!success]- Respuesta
>
> - c. ✅ Mostrar los errores solo después de enviar.
>
> *Por qué:* es el «error común» del principio de prevención. La validación en tiempo real (a) y el botón desactivado (b) son las estrategias del tema, y los mensajes claros (d) ayudan. [[02 - Fundamentos del diseño UI - UX#2.4 Prevención de errores (mejor un «no puedes» que un «ups»)|Ver T2 · 2.4 Prevención de errores]]

> [!question] T2-P12 · Menú siempre visible
> ¿Qué representa un menú que está en la vista principal y no oculto?
> - a. Reconocimiento.
> - b. Recuerdo.
> - c. Relevancia.
> - d. Visibilidad del estado.

> [!success]- Respuesta
>
> - a. ✅ Reconocimiento (antes que recuerdo).
>
> *Por qué:* los menús explícitos permiten **reconocer** las opciones sin tener que **recordar** (b) dónde estaban. La visibilidad del estado (d) se refiere a decir qué está pasando (spinner), no a dejar opciones visibles. [[02 - Fundamentos del diseño UI - UX#2.5 Reconocimiento antes que recuerdo (¿dónde estaba eso? ¡ah, aquí!)|Ver T2 · 2.5 Reconocimiento]]

> [!question] T2-P13 · Abandono en 15 segundos
> Según los datos, ¿qué porcentaje de usuarios abandonan una app si no encuentran lo que buscan en 15 segundos?
> - a. 25 %.
> - b. 40 %.
> - c. 55 %.
> - d. 70 %.

> [!success]- Respuesta
>
> - c. ✅ 55 % (Google).
>
> *Por qué:* es el dato del apartado 6.1. El **70 %** (d) es otra cifra del curso (los proyectos digitales que fallan por no entender al usuario, Tema 3) y es fácil confundirla. [[02 - Fundamentos del diseño UI - UX#6.1 ¿Por qué enfocarse en tareas?|Ver T2 · 6.1 Por qué enfocarse en tareas]]

> [!question] T2-P14 · Error de jerarquía visual
> ¿Cuál es un error común en la jerarquía visual de una interfaz?
> - a. El uso de muchas fuentes diferentes.
> - b. Contraste alto en todos los elementos.
> - c. Mantener un espaciado uniforme.
> - d. Eliminar el ruido visual.

> [!success]- Respuesta
>
> - a. ✅ Usar muchas fuentes diferentes (más de 2–3).
>
> *Por qué:* figura en la lista de errores que rompen la jerarquía. La b se parece a «todo compite por la atención», pero el error que recoge la lista es la **falta** de contraste. La c y la d son buenas prácticas. [[02 - Fundamentos del diseño UI - UX#5.4 Errores comunes que rompen la jerarquía|Ver T2 · 5.4 Errores de jerarquía]]

> [!question] T2-P15 · Interfaz que «se parece» a las anteriores
> En términos de diseño, ¿qué representa una interfaz que «se parece» a las anteriores?
> - a. Innovación radical.
> - b. Consistencia y familiaridad para el usuario.
> - c. Falta de creatividad.
> - d. Mayor complejidad.

> [!success]- Respuesta
>
> - b. ✅ Consistencia y familiaridad.
>
> *Por qué:* es el «déjà vu positivo»: el usuario reconoce patrones y no tiene que aprender de nuevo. Que se parezca a lo conocido no es falta de creatividad (c): el patrón solo se rompe si aporta valor. [[02 - Fundamentos del diseño UI - UX#2.1 Consistencia (el déjà vu positivo)|Ver T2 · 2.1 Consistencia]]

> [!question] T2-P16 · Ejemplo de control y libertad
> ¿Cuál sería un ejemplo correcto de control y libertad del usuario?
> - a. Bloquear todas las opciones para evitar errores.
> - b. Permitir deshacer acciones y mostrar botones de cancelar claramente.
> - c. No ofrecer formas de salir del proceso.
> - d. Limitar la navegación solo a una opción.

> [!success]- Respuesta
>
> - b. ✅ Deshacer y «Cancelar» bien visibles.
>
> *Por qué:* es la «puerta de emergencia»: `Ctrl + Z`, salidas obvias o Gmail recuperando un email en 30 s. La a, la c y la d quitan control al usuario. [[02 - Fundamentos del diseño UI - UX#2.3 Control y libertad del usuario (la puerta de emergencia)|Ver T2 · 2.3 Control y libertad]]

> [!question] T2-P17 · El CTA
> ¿Qué es importante tener en cuenta al diseñar un botón «CTA» (Call To Action)?
> - a. Que tenga colores contrastantes y sea visible para llamar la atención.
> - b. Que sea del mismo color que el fondo.
> - c. Que tenga mucho texto para explicar la acción.
> - d. Que esté en una ubicación poco visible.

> [!success]- Respuesta
>
> - a. ✅ Contraste y visibilidad.
>
> *Por qué:* el CTA es más grande que los botones secundarios, tiene un color de acento con contraste alto y va en una zona clave (al final de la F). La b, la c y la d lo esconden. [[02 - Fundamentos del diseño UI - UX#5.2 Técnicas para dominar la jerarquía visual|Ver T2 · 5.2 Jerarquía visual]]

> [!question] T2-P18 · Diseño centrado en tareas
> ¿Cómo ayuda el diseño centrado en tareas a los usuarios?
> - a. Hace que el proceso sea más largo para verificar tareas.
> - b. Facilita que el usuario vea solo lo que necesita y complete tareas rápidamente.
> - c. Usa muchos pasos y opciones para confundir.
> - d. Oculta las funciones principales.

> [!success]- Respuesta
>
> - b. ✅ Muestra lo necesario y permite completar la tarea rápido.
>
> *Por qué:* se trata de «lo que el usuario necesita hacer», no de lo que tú quieres mostrar (Uber abre con un botón gigante para pedir viaje). La d es justo uno de los errores que «matan la eficiencia». [[02 - Fundamentos del diseño UI - UX#6. Diseño centrado en tareas y objetivos del usuario|Ver T2 · 6. Diseño centrado en tareas]]

> [!question] T2-P19 · Iconos familiares
> ¿Qué papel cumplen los iconos familiares en UI?
> - a. Mejoran la estética sin funcionalidad.
> - b. Ayudan a que el usuario reconozca rápidamente la función.
> - c. Son opcionales y raramente necesarios.
> - d. Confunden a los usuarios nuevos.

> [!success]- Respuesta
>
> - b. ✅ Permiten reconocer la función al instante.
>
> *Por qué:* la consistencia pide iconos familiares (la misma lupa para buscar en toda la app), y los modelos mentales explican por qué funcionan (papelera, carpeta, lupa). [[02 - Fundamentos del diseño UI - UX#2.1 Consistencia (el déjà vu positivo)|Ver T2 · 2.1 Consistencia]]

> [!question] T2-P20 · Reducir la carga de memoria
> ¿Qué técnica puede reducir la carga de la memoria en la interfaz?
> - a. Ocultar las categorías importantes.
> - b. Menús explícitos y jerarquía visual obvia.
> - c. Uso excesivo de colores y tipografías.
> - d. Crear muchos submenús.

> [!success]- Respuesta
>
> - b. ✅ Menús explícitos y jerarquía visual obvia.
>
> *Por qué:* son las dos formas de aplicar «reconocimiento antes que recuerdo». Ocultar (a) y anidar submenús (d) obligan a recordar, y la c rompe la jerarquía. [[02 - Fundamentos del diseño UI - UX#2.5 Reconocimiento antes que recuerdo (¿dónde estaba eso? ¡ah, aquí!)|Ver T2 · 2.5 Reconocimiento]]

> [!question] T2-P21 · Para qué sirve el control y la libertad
> ¿Por qué es importante tener control y libertad del usuario?
> - a. Para limitar acciones y evitar desastres.
> - b. Para darles la posibilidad de deshacer y cancelar errores fácilmente.
> - c. Para evitar que naveguen mucho en la app.
> - d. Para forzar al usuario a seguir el proceso.

> [!success]- Respuesta
>
> - b. ✅ Para poder deshacer y cancelar.
>
> *Por qué:* «todos merecemos una segunda oportunidad»: es habitual equivocarse, sobre todo las primeras veces. Limitar acciones (a) se confunde con la prevención de errores, que es otro principio. [[02 - Fundamentos del diseño UI - UX#2.3 Control y libertad del usuario (la puerta de emergencia)|Ver T2 · 2.3 Control y libertad]]

> [!question] T2-P22 · Arquitectura emocional
> ¿Qué se busca lograr con una arquitectura emocional en diseño digital?
> - a. Conectar con las emociones del usuario para fidelizar.
> - b. Crear una interfaz aburrida y neutra.
> - c. Aumentar el tiempo en la app con animaciones innecesarias.
> - d. Reducir los costos de desarrollo.

> [!success]- Respuesta
>
> - a. ✅ Conectar emocionalmente con el usuario.
>
> *Por qué:* se diseña «no solo para los ojos, sino para el corazón», para que el usuario se sienta capaz y satisfecho. Las microinteracciones sí cuentan, pero las que tienen sentido, no las animaciones innecesarias (c). [[02 - Fundamentos del diseño UI - UX#3. Arquitectura emocional - Diseño centrado en el usuario|Ver T2 · 3. Arquitectura emocional]]

> [!question] T2-P23 · Beneficios de la jerarquía visual
> ¿Qué beneficios trae un diseño con una buena jerarquía visual?
> - a. Confusión y tiempos largos de encuentro con la información.
> - b. Guiar la mirada hacia las funciones más importantes y reducir errores.
> - c. Eliminar la creatividad en el diseño.
> - d. Hacer que todo sea igual de importante sin foco.

> [!success]- Respuesta
>
> - b. ✅ Guiar la mirada y reducir errores.
>
> *Por qué:* la jerarquía visual es el «GPS de la interfaz»: dice dónde mirar primero, segundo y tercero. La d es justo el error de que todo compita por la atención. [[02 - Fundamentos del diseño UI - UX#5.1 ¿Por qué es crucial la jerarquía visual?|Ver T2 · 5.1 Por qué es crucial la jerarquía]]

> [!question] T2-P24 · Visibilidad del estado
> ¿Cuál es un ejemplo de reconocimiento del estado en una interfaz?
> - a. Un botón que cambia de color al ser presionado.
> - b. Menús ocultos siempre visibles.
> - c. Un icono con barra de carga que indica que algo está en proceso.
> - d. Acciones que requieren que el usuario recuerde una ubicación específica.

> [!success]- Respuesta
>
> - c. ✅ Un icono con barra de carga.
>
> *Por qué:* responde a «¿esto sigue vivo?»: spinners y barras de progreso (LinkedIn al subir un archivo). La a es feedback visual, pero no dice que hay un proceso en marcha. La b se contradice a sí misma y la d es lo contrario del reconocimiento. [[02 - Fundamentos del diseño UI - UX#2.2 Visibilidad del estado del sistema (¿esto sigue vivo?)|Ver T2 · 2.2 Visibilidad del estado]]

> [!question] T2-P25 · Fast food frente a gourmet
> En el ejemplo del restaurante, ¿qué representa la diferencia entre un fast food y un restaurante gourmet en UI y UX?
> - a. UI es más importante que UX en ambos casos.
> - b. UI define la presentación, UX la experiencia global y el recuerdo emocional.
> - c. La decoración del lugar para ambos.
> - d. Solo importa la velocidad del servicio.

> [!success]- Respuesta
>
> - b. ✅ La UI es la presentación y la UX, la experiencia global.
>
> *Por qué:* el fast food tiene una UI simple y una UX eficiente; el gourmet, una UI sofisticada y una UX memorable. Los dos funcionan porque optimizan la UI y la UX para su público. La a da prioridad a una sobre la otra, la c solo habla de UI y la d solo de una parte de la UX. [[02 - Fundamentos del diseño UI - UX#1.5 La analogía del restaurante|Ver T2 · 1.5 Analogía del restaurante]]

## Esquema de repaso

| Test | Respuestas |
| --- | --- |
| Test 1 (1–20) | 1 d · 2 a · 3 d · 4 c · 5 d · 6 c · 7 a · 8 d · 9 a · 10 c · 11 c · 12 d · 13 b · 14 d · 15 c · 16 c · 17 d · 18 b · 19 d · 20 a |
| Test 1 (21–40) | 21 d · 22 b · 23 a · 24 a · 25 d · 26 d · 27 d · 28 a · 29 b · 30 b · 31 d · 32 a · 33 b · 34 b · 35 d · 36 a · 37 d · 38 c · 39 a · 40 d |
| Test 1 (41–60) | 41 d · 42 b · 43 c · 44 a · 45 a · 46 a · 47 d · 48 c · 49 d · 50 d · 51 a · 52 d · 53 d · 54 b · 55 d · 56 a · 57 d · 58 d · 59 b · 60 d |
| Test 2 | 1 c · 2 b · 3 b · 4 b · 5 b · 6 c · 7 c · 8 b · 9 b · 10 b · 11 c · 12 a · **13 c (55 %)** · 14 a · 15 b · 16 b · 17 a · 18 b · 19 b · 20 b · 21 b · 22 a · 23 b · 24 c · 25 b |

> [!tip] Patrones de estos tests
> - **Test 1**: la correcta suele ser la opción **más razonable** y la que más se parece a una frase literal de los apuntes. La **d** es la correcta en 26 de las 60 (a 15, b 10, c 9). Las falsas usan absolutos («elimina por completo», «garantiza», «únicamente») o se inventan cosas.
> - **Trampas del Test 1**: opciones que describen **otro concepto del mismo apartado**. Ejemplos: el UX de la analogía (P3), los componentes de navegación y búsqueda (P13), los pasos para crear el mapa de pantallas (P50) o las buenas prácticas del checklist (P59).
> - **Peso por temas**: el **Tema 5 (formularios)** tiene casi un tercio de las preguntas (18 de 60), y muchas citan el número de apartado («punto 9.4», «apartado 6.3»).
> - **Test 2**: la correcta suele ser la **b**, en 15 de las 25 preguntas. Es un patrón de este test; en el examen «refinado» probablemente cambie.
> - Preguntan **cifras y ejemplos concretos** (55 %, 80/20, Amazon, Apple, FocusFlow): repasa la tabla de *Datos y casos reales* de la [[Guia examen DI temas 1-6#9. Chuleta final|chuleta]].

## Guía relacionada

- 🧠 [[Guia examen DI temas 1-6]]: teoría condensada, datos y casos reales.
- ✅ [[Test de repaso DI temas 1-6]]: 60 preguntas propias, 10 por tema.
- ✏️ [[Practicos DI temas 1-6]]: wireframes para dibujar y arreglar.
- 📚 [[DAM/Desarrollo_de_Interfaces/Indice|Índice de Desarrollo de Interfaces]]
