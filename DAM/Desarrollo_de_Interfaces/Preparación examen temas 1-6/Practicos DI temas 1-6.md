---
asignatura: DI
tema: 1-6
tipo: ejercicio
estado: completo
fecha: 2026-11-18
tags:
  - DAM/ejercicio
  - DAM/di/preparacion-examen
  - DAM/di/wireframes
---

# Prácticos · DI temas 1-6

> [!info] Origen
> [[DAM/Desarrollo_de_Interfaces/Indice|Desarrollo de Interfaces]] · Temas 1–6 · problemas del tipo que puede caer en el examen: **dibujar un wireframe**, **arreglar uno mal hecho**, flujos de usuario y contraste.
> Navegación: 🧠 [[Guia examen DI temas 1-6|Guía de examen]] · ✅ [[Test de repaso DI temas 1-6|Test de repaso]]

> [!note] Ejercicios propios
> No hay enunciados oficiales de estos problemas: los he planteado a partir de los apuntes (sobre todo del Tema 6, apartados 5–7, y del Tema 5) y los he resuelto yo. En el examen, los wireframes se dibujan a mano; aquí van en ASCII.

> [!tip] Cómo trabajarlos
> 1. En los ejercicios **con huecos** `____(N)____`, decide qué va en cada hueco antes de abrir la solución.
> 2. En los de **arreglar**, apunta en un papel todos los errores que encuentres, con el principio que incumple cada uno, y compáralos después con la solución.
> 3. Dibújalos también en papel: rectángulos, una X para las imágenes y líneas para el texto. Tardarás unos 5–10 min por pantalla.

**Leyenda del ASCII:** `[X]` imagen o logo · `≡` menú hamburguesa · `(?)` buscar · `[ texto ]` campo · `(( Botón ))` botón primario · `( Botón )` botón secundario · `~~~~` texto *Lorem ipsum* · `( )` radio · `[ ]` checkbox · `(1)` nota al margen.

---

## Índice de ejercicios

- [[#Ejercicio 1 · Completa el wireframe de login (móvil)]]
- [[#Ejercicio 2 · Arregla el formulario de registro]]
- [[#Ejercicio 3 · Dibuja la pantalla de búsqueda de la biblioteca]]
- [[#Ejercicio 4 · Arregla la home de una tienda online]]
- [[#Ejercicio 5 · Flujo de usuario y mapa de pantallas]]
- [[#Ejercicio 6 · Arregla el checkout por pasos]]
- [[#Ejercicio 7 · Contraste WCAG]]
- [[#Ejercicio 8 · Del móvil al escritorio]]

---

## Ejercicio 1 · Completa el wireframe de login (móvil)

> [!question] Enunciado
> Completa el wireframe de baja fidelidad de la pantalla de inicio de sesión de una app móvil. Indica qué va en cada hueco y justifícalo con los apuntes.

```text
+----------------------------------+
| ____(1)____          AppNotas    |
+----------------------------------+
|                                  |
|  Iniciar sesión                  |
|                                  |
|  ____(2)____                     |
|  [ ej.: usuario@email.com    ]   |
|                                  |
|  Contraseña                      |
|  [ ********          ____(3)____]|
|  ____(4)____                     |
|                                  |
|  (( ____(5)____               )) |
|                                  |
|  ____(6)____                     |
|  ¿No tienes cuenta? Regístrate   |
+----------------------------------+
```

> [!success]- Solución
>
> | Hueco | Qué va | Por qué |
> | --- | --- | --- |
> | (1) | `[X]` (espacio reservado para el logo) | El encabezado lleva el logo, pero en un wireframe se dibuja como un recuadro con X, sin el logo real |
> | (2) | La etiqueta **«Correo electrónico»** | Las etiquetas son obligatorias y visibles **encima** del campo; el placeholder solo da un ejemplo |
> | (3) | Un icono de «ojo» para **mostrar la contraseña** | Campo de contraseña: permitir verla temporalmente |
> | (4) | **Zona del mensaje de error** («La contraseña debe tener 8+ caracteres») | Los errores van **junto al campo** y hay que anotar los estados de error |
> | (5) | **«Entrar»** | CTA principal: grande, ancho y bien visible |
> | (6) | Enlace terciario **«¿Has olvidado tu contraseña?»** | Control y libertad: una salida si el usuario no la recuerda |
>
> ```text
> +----------------------------------+
> | [X]                  AppNotas    |
> +----------------------------------+
> |                                  |
> |  Iniciar sesión                  |
> |                                  |
> |  Correo electrónico              |
> |  [ ej.: usuario@email.com    ]   |
> |                                  |
> |  Contraseña                      |
> |  [ ********              (ojo) ] |
> |  ! La contraseña debe tener 8+   |  (1)
> |                                  |
> |  ((          Entrar           )) |  (2)
> |                                  |
> |  ¿Has olvidado tu contraseña?    |
> |  ¿No tienes cuenta? Regístrate   |
> +----------------------------------+
> (1) Error: borde + icono + texto, validado
>     al perder el foco. Se vincula al campo
>     con aria-describedby.
> (2) Entrar: botón de al menos 48 px de alto
>     y ancho completo. Al pulsar: "Entrando..."
>     con spinner y botón desactivado. Si va
>     bien, lleva a Home; si falla, muestra un
>     error global encima del botón.
> ```

> [!note]- 🧠 Por qué funciona
> - **Una columna**: un login es corto (< 10 campos) y lineal; es el patrón ideal para móvil.
> - **Labels encima y permanentes**: en mobile-first los labels van encima, no al lado, y el placeholder es solo un ejemplo.
> - **Jerarquía**: título → campos → **CTA más grande** → enlaces secundarios. El ojo sigue la pantalla de arriba abajo.
> - **Nota de error** con icono + texto, no solo color: es accesibilidad y la heurística 9 de Nielsen.
> - **Notas al margen**: describen la validación (*blur*) y los estados del botón (normal → loading → éxito o error), para que el desarrollador no tenga que suponer nada.
> - **Sin color ni logo real**: el logo es `[X]`; el único «color» permitido sería el de error.
>
> 🔗 [[06 - Arquitectura de la información, wireframes y prototipado#5.3 Errores comunes al hacer wireframes|T6 · 5.3 Errores en wireframes]] · [[05 - Patrones de diseño de formularios#8.1 Formularios de una sola columna|T5 · 8.1 Una sola columna]] · [[05 - Patrones de diseño de formularios#7.1 Botón que cambia a «Enviando...»|T5 · 7.1 Botón «Enviando…»]]

---

## Ejercicio 2 · Arregla el formulario de registro

> [!question] Enunciado
> Este wireframe del registro de una app móvil tiene **al menos 8 errores**. Localízalos, di qué principio incumple cada uno y dibuja la versión corregida.

```text
+----------------------------------------+
| LOGO ROJO A TODO COLOR  [foto real]    |
+----------------------------------------+
| Sección 3                              |
|                                        |
| [ Nombre        ]  [ Apellidos      ]  |
| [ Código postal ]  [ Dirección      ]  |
| [ Email         ]  [ Teléfono       ]  |
| [ Contraseña    ]                      |
|                                        |
|  (campo de email en ROJO, sin texto)   |
|                                        |
|                                (Ok)    |
+----------------------------------------+
```

> [!success]- Solución · errores
>
> | # | Error | Principio que incumple |
> | --- | --- | --- |
> | 1 | **Logo a color y foto real** en el wireframe | Un wireframe va sin color ni imágenes reales (detalles prematuros que sesgan el feedback) |
> | 2 | Título **«Sección 3»** | Etiquetado claro: «Crear cuenta», no un nombre genérico |
> | 3 | **Campos sin etiqueta**: el texto está dentro, como placeholder | Hacen falta labels visibles y permanentes; el placeholder no es una etiqueta |
> | 4 | **Dos columnas en móvil** | Mobile-first: una sola columna |
> | 5 | **Código postal antes que la dirección** | Flujo lógico: de lo general a lo específico, sin saltos |
> | 6 | **Error solo con color** (rojo sin texto) | Nunca usar solo el color: color + icono + mensaje específico junto al campo |
> | 7 | **Botón «Ok» pequeño y escondido** en una esquina | CTA principal visible, grande (≥ 48 px) y con un texto que diga qué hace: «Crear cuenta» |
> | 8 | **Sin salida**: falta «Cancelar» o «Ya tengo cuenta» | Control y libertad del usuario |
> | 9 | **Sin agrupar**: todo mezclado | Agrupar en bloques (proximidad): «Datos personales» / «Acceso» |
> | 10 | **Campos innecesarios** en un registro: dirección y código postal | Brevedad: cada campo extra reduce la tasa de finalización |
> | 11 | **Sin requisitos de contraseña** visibles | Prevención de errores: mostrar los requisitos mientras se escribe |

> [!success]- Solución · wireframe corregido
>
> ```text
> +----------------------------------+
> | [X]                Crear cuenta  |
> +----------------------------------+
> |  DATOS PERSONALES                |
> |  Nombre                          |
> |  [ ej.: Ana                  ]   |
> |  Apellidos                       |
> |  [ ej.: García López         ]   |
> |                                  |
> |  ACCESO                          |
> |  Correo electrónico              |
> |  [ ej.: ana@email.com        ]   |
> |  ! El email debe contener @      |  (1)
> |  Contraseña                      |
> |  [ ********              (ojo) ] |
> |  v 8+ caracteres   x 1 número    |  (2)
> |                                  |
> |  [ ] Acepto los términos         |
> |                                  |
> |  ((       Crear cuenta        )) |  (3)
> |  ¿Ya tienes cuenta? Inicia sesión|
> +----------------------------------+
> (1) Error inline: borde + icono + texto,
>     validado al perder el foco (blur).
> (2) Requisitos en tiempo real mientras
>     se escribe.
> (3) Desactivado hasta que los campos
>     obligatorios sean válidos; luego
>     "Creando..." con spinner.
> ```
>
> El teléfono, la dirección y el código postal se quitan del registro: si hacen falta, se piden más tarde (como hace Duolingo, que pide los datos cuando el usuario ya está enganchado).

> [!note]- 🧠 Por qué funciona
> - **Una columna + bloques** (proximidad): el ojo baja en línea recta y entiende que hay dos grupos.
> - **Brevedad**: los formularios de 3 campos se completan un 25 % más que los de 7 o más.
> - **Labels + placeholder de ejemplo**: el contexto no se pierde al escribir y el lector de pantalla lee la etiqueta.
> - **Error accesible**: color + icono + texto específico, junto al campo y vinculado con `aria-describedby`.
> - **Prevención**: el botón desactivado y los requisitos visibles evitan el error en lugar de avisar después.
> - **Salida**: el enlace «Inicia sesión» da control y libertad.
>
> 🔗 [[05 - Patrones de diseño de formularios#1.4 Errores comunes a evitar|T5 · 1.4 Errores comunes]] · [[05 - Patrones de diseño de formularios#2.2 Brevedad|T5 · 2.2 Brevedad]] · [[05 - Patrones de diseño de formularios#2.3 Flujo lógico|T5 · 2.3 Flujo lógico]] · [[06 - Arquitectura de la información, wireframes y prototipado#6.5 Campos de formulario|T6 · 6.5 Campos de formulario]]

---

## Ejercicio 3 · Dibuja la pantalla de búsqueda de la biblioteca

> [!question] Enunciado
> Los estudiantes de un instituto dicen: «Odio hacer cola para preguntar si un libro está disponible». Dibuja el **wireframe móvil** de la pantalla principal de una app de biblioteca que resuelva el problema. Debe incluir:
> - un buscador por título o autor;
> - filtros («Disponibles ahora», «Por género»);
> - una lista de resultados con el **estado** de cada libro y la acción de reservar;
> - la navegación principal;
> - las notas al margen con el comportamiento y el estado vacío.

> [!success]- Solución
>
> ```text
> +----------------------------------+
> | [X]  Biblioteca IES          ≡   |
> +----------------------------------+
> | [ (?) Buscar título o autor    ] |  (1)
> | ( Disponibles ahora ) ( Género v)|  (2)
> +----------------------------------+
> |  Resultados (12)                 |
> | +------------------------------+ |
> | | [X]  Título del libro        | |
> | |      Autor · Estantería B3   | |
> | |      * Disponible            | |
> | |      ((    Reservar    ))    | |  (3)
> | +------------------------------+ |
> | +------------------------------+ |
> | | [X]  Título del libro…       | |  (4)
> | |      Autor · Estantería A1   | |
> | |      o Reservado hasta 20/11 | |
> | |      (   Avisarme   )        | |  (5)
> | +------------------------------+ |
> |               ...                |
> +----------------------------------+
> |  Inicio | Buscar | Mis préstamos |  (6)
> +----------------------------------+
> (1) Autocompletado al escribir 3 letras.
> (2) Filtros como chips; "Género" abre
>     un desplegable.
> (3) Reservar: abre un modal de confirmación
>     con el plazo de devolución y luego
>     muestra "Reserva hecha".
> (4) Los títulos largos se truncan con "…".
> (5) Si no está disponible: notificación
>     cuando se libere.
> (6) Barra inferior: 3 ítems, icono + texto.
> Estado vacío: "No hay resultados para X"
> + sugerencia de quitar filtros.
> Estado de carga: skeleton de tarjetas.
> ```

> [!note]- 🧠 Por qué funciona
> - **Empatía → solución**: el insight es «ver la disponibilidad sin preguntar», así que el **estado del libro** está en cada tarjeta y no escondido en el detalle (es el ejemplo de la biblioteca del Tema 3).
> - **Búsqueda prominente arriba**: los componentes de la AI (búsqueda + filtros) y la Ley F.
> - **Patrón de tarjetas**: escala bien y se escanea rápido.
> - **Estado con símbolo + texto** (`*` Disponible / `o` Reservado): no depende del color.
> - **Diseño para el peor caso**: el truncado con «…» de los títulos largos y los estados de **vacío** y **carga** anotados.
> - **Navegación global** con pocos ítems (Miller: ≤ 7) e icono + texto.
> - **Reservar en 1–2 toques**: la tarea clave está a 1 clic (dentro de la ley de los 3 clics).
>
> 🔗 [[03 - Introducción al Design Thinking#4.5 Ejemplo aplicado al aula - App para biblioteca de instituto|T3 · 4.5 App para biblioteca]] · [[06 - Arquitectura de la información, wireframes y prototipado#1.4 Ejemplo aplicado - App de biblioteca universitaria|T6 · 1.4 App de biblioteca]] · [[06 - Arquitectura de la información, wireframes y prototipado#6.2 Menú de navegación|T6 · 6.2 Menú de navegación]]

---

## Ejercicio 4 · Arregla la home de una tienda online

> [!question] Enunciado
> Revisa el wireframe web de la home de una tienda. Encuentra **al menos 7 problemas** de jerarquía, arquitectura de la información o usabilidad y propón la versión corregida.

```text
+------------------------------------------------------------+
| Inicio Novedades Hombre Mujer Niños Ofertas Outlet Marcas   |
| Blog Empresa Prensa Otros Más cosas Ayuda    ≡             |
+------------------------------------------------------------+
|  BIENVENIDO   OFERTAS   ENVÍO GRATIS   ¡NUEVO!   COMPRA    |
|  (todo en negrita y del mismo tamaño)                      |
|                                                            |
|  ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~  |
|  ~~~~~~~~~~~~~~~ (texto justificado y gris claro) ~~~~~~~  |
|                                                            |
|  [X][X][X][X][X][X]  (productos pegados, sin separación)   |
|                                                            |
|                                         carrito (en el pie)|
+------------------------------------------------------------+
```

> [!success]- Solución · problemas
>
> | # | Problema | Principio |
> | --- | --- | --- |
> | 1 | **Menú con 15 ítems** | Ley de Miller: 5–7 ítems; ley de Hick: más opciones, decisiones más lentas |
> | 2 | Etiquetas vagas: **«Otros», «Más cosas»** | Etiquetado específico; nada de categorías ambiguas |
> | 3 | **Menú horizontal y ☰ a la vez** | Consistencia: un solo sistema de navegación global |
> | 4 | **Todo en negrita y del mismo tamaño** | Jerarquía visual: si todo compite, nada destaca |
> | 5 | **No hay un CTA claro** | Un CTA principal más grande y con contraste |
> | 6 | **Texto justificado y gris claro** | Alinear a la izquierda; el gris claro sobre blanco no llega a 4.5:1 |
> | 7 | **Productos pegados** | Proximidad y espacio en blanco: separar las tarjetas (≥ 16 px) |
> | 8 | **Carrito en el pie** | Patrón reconocible: carrito **arriba a la derecha** (cambiarlo de sitio «mata conversiones») |
> | 9 | Contenido de empresa (**Blog, Prensa, Empresa**) en el menú principal | Organizar según las tareas del usuario, no según la lógica de la empresa; va al pie |
> | 10 | **Sin buscador** | Componente de búsqueda de la AI: en una tienda, imprescindible |

> [!success]- Solución · wireframe corregido
>
> ```text
> +------------------------------------------------------------+
> | [X] Tienda   Hombre  Mujer  Niños  Ofertas   [ (?) Buscar ] |
> |                                     Mi cuenta   Carrito (2)|
> +------------------------------------------------------------+
> |                                                            |
> |   TÍTULO PRINCIPAL GRANDE (H1)                             |
> |   Subtítulo más pequeño con la propuesta de valor          |
> |   ((   Ver ofertas   ))                                    |  (1)
> |                                                            |
> |   Lo más vendido                                           |
> |   +--------+  +--------+  +--------+  +--------+           |
> |   |  [X]   |  |  [X]   |  |  [X]   |  |  [X]   |           |  (2)
> |   | Nombre |  | Nombre |  | Nombre |  | Nombre |           |
> |   | 00,00€ |  | 00,00€ |  | 00,00€ |  | 00,00€ |           |
> |   |(Añadir)|  |(Añadir)|  |(Añadir)|  |(Añadir)|           |
> |   +--------+  +--------+  +--------+  +--------+           |
> |                                                            |
> +------------------------------------------------------------+
> | Ayuda · Envíos · Empresa · Blog · Prensa · Privacidad · © |
> +------------------------------------------------------------+
> (1) Un único CTA principal, el elemento con más contraste.
> (2) Grid de 12 columnas: 4 tarjetas de 3 columnas, con
>     16-24 px de separación.
> ```

> [!note]- 🧠 Por qué funciona
> - **Navegación global con 4 categorías + buscador**: cumple Miller y Hick, y la búsqueda es uno de los 4 componentes de Rosenfeld y Morville.
> - **El contenido secundario va al pie**: Header–Body–Footer, con el contenido orientado al usuario.
> - **Jerarquía**: H1 de 2–3 veces el tamaño del cuerpo → subtítulo → **un solo** CTA → productos. Es la secuencia de la landing del Tema 2.
> - **Carrito arriba a la derecha**: respeta el modelo mental y el patrón reconocible.
> - **Tarjetas separadas en un grid de 12 columnas**: proximidad, repetición y alineación.
>
> 🔗 [[02 - Fundamentos del diseño UI - UX#5.4 Errores comunes que rompen la jerarquía|T2 · 5.4 Errores de jerarquía]] · [[02 - Fundamentos del diseño UI - UX#2.1 Consistencia (el déjà vu positivo)|T2 · 2.1 Consistencia]] · [[06 - Arquitectura de la información, wireframes y prototipado#3.3 Etiquetado|T6 · 3.3 Etiquetado]] · [[06 - Arquitectura de la información, wireframes y prototipado#3.5 Comparativa - AI buena vs. AI mala|T6 · 3.5 AI buena vs mala]]

---

## Ejercicio 5 · Flujo de usuario y mapa de pantallas

> [!question] Enunciado
> Para la app de biblioteca del ejercicio 3:
> 1. Dibuja el **flujo de usuario** de la tarea «Reservar un libro», con el flujo **ideal**, uno **alternativo** (usuario sin sesión iniciada) y uno **de error** (alguien lo ha reservado justo antes).
> 2. Dibuja el **mapa de pantallas** de la app.
> 3. Explica en una frase la diferencia entre los dos diagramas.

> [!success]- Solución · flujo de usuario
>
> ```text
> FLUJO IDEAL
> [Inicio] -> busca título -> [Resultados] -> toca libro
>   -> [Detalle libro] -> "Reservar" -> {¿Sesión iniciada?}
>        |-- Sí -> (Modal confirmar: plazo de recogida)
>        |           -> "Confirmar" -> [Reserva hecha ✓]
>        |
> FLUJO ALTERNATIVO
>        |-- No -> [Login] -> (vuelve al Detalle con la
>                   reserva preparada) -> Modal confirmar
>
> FLUJO DE ERROR
> (Modal confirmar) -> "Confirmar" -> {¿Sigue libre?}
>        |-- No -> ! "Alguien lo acaba de reservar"
>                   -> ( Avisarme ) / ( Ver otros del autor )
> ```

> [!success]- Solución · mapa de pantallas
>
> ```text
>                       [Inicio / Buscar]
>                /             |              \
>        [Resultados]    [Mis préstamos]    [Perfil]
>             |           /         \           |
>      [Detalle libro]  [Activos] [Historial]  [Ajustes]
>        |        \
> (Modal reservar) [Reserva hecha]
>
> Transversales: [Login] · [Sin resultados] · [Error de red]
> ```

> [!note]- 🧠 Por qué funciona
> - **Diferencia**: el **mapa de pantallas** enseña **todas** las pantallas y sus relaciones (visión estática); el **flujo de usuario** sigue **una tarea** paso a paso con decisiones (visión dinámica).
> - El flujo tiene las **tres variantes** del tema: ideal, alternativo (sin registrar) y de error.
> - El mapa incluye **modales y estados de error o vacío**: olvidarlos es el error típico, igual que dejar pantallas «huérfanas».
> - La tarea clave queda **a 3 toques** desde Inicio (Resultados → Detalle → Reservar).
>
> 🔗 [[06 - Arquitectura de la información, wireframes y prototipado#4.1 Mapa de pantallas|T6 · 4.1 Mapa de pantallas]] · [[06 - Arquitectura de la información, wireframes y prototipado#4.2 Flujo de usuario|T6 · 4.2 Flujo de usuario]] · [[06 - Arquitectura de la información, wireframes y prototipado#4.3 Diferencias clave|T6 · 4.3 Diferencias]]

---

## Ejercicio 6 · Arregla el checkout por pasos

> [!question] Enunciado
> Un checkout de 18 campos se ha dividido en pasos, pero el wireframe del paso de pago tiene problemas. Encuentra **al menos 6** y corrígelo.

```text
+----------------------------------+
|  PAGO                            |
|                                  |
|  [ Número de tarjeta         ]   |
|  [ MM/AA ]  [ CVV ]              |
|  [ Titular                   ]   |
|                                  |
|  (borde rojo en CVV)             |
|                                  |
|  ( Siguiente )                   |
|  (después de pulsar no pasa nada |
|   visible durante 4 segundos)    |
+----------------------------------+
```

> [!success]- Solución · problemas
>
> | # | Problema | Principio |
> | --- | --- | --- |
> | 1 | **No se sabe en qué paso estás** | Un wizard tiene que mostrar el progreso («Paso 3 de 4») |
> | 2 | **No hay «Atrás»** para revisar los pasos anteriores | Control y libertad (no poder editar el carrito antes de pagar es un error común) |
> | 3 | **Campos sin etiqueta** | Labels visibles; el placeholder no basta |
> | 4 | **El error del CVV solo con color** | Color + icono + texto específico |
> | 5 | **El CVV no explica dónde está** | Descripción accesible: «El CVV está en el reverso de tu tarjeta» (`aria-describedby`) |
> | 6 | **4 s sin feedback** tras pulsar | Visibilidad del estado: «Procesando…» con spinner y botón desactivado (evita los pagos dobles) |
> | 7 | El botón final dice «Siguiente» | Hay que decir qué hace: «Pagar 49,90 €» (texto claro en el CTA) |
> | 8 | **Sin máscara ni teclado numérico** en la tarjeta | Inputs adaptados al tipo de dato: teclado numérico y grupos `4242 4242…` |

> [!success]- Solución · wireframe corregido
>
> ```text
> +----------------------------------+
> |  < Atrás          Paso 3 de 4    |
> |  (v)Envío--(v)Datos--(3)Pago--(4)|  (1)
> +----------------------------------+
> |  Número de tarjeta               |
> |  [ 4242 4242 4242 4242       ]   |  (2)
> |  Caducidad        CVV (?)        |
> |  [ MM/AA ]        [ 123 ]        |
> |  ! El CVV tiene 3 dígitos        |  (3)
> |  i Está en el reverso de la      |
> |    tarjeta                       |
> |  Titular de la tarjeta           |
> |  [ Como aparece en la tarjeta ]  |
> |                                  |
> |  ((     Pagar 49,90 €         )) |  (4)
> +----------------------------------+
> (1) Pasos hechos con check, el actual
>     resaltado y los futuros desaturados.
> (2) Teclado numérico + máscara de 4 en 4.
> (3) Error inline: icono + texto, al
>     perder el foco; aria-describedby.
> (4) Al pulsar: "Procesando..." + spinner,
>     botón desactivado; luego éxito o error
>     global con "Reintentar".
> ```

> [!note]- 🧠 Por qué funciona
> - **Wizard bien hecho**: indica el progreso, permite volver atrás y los pasos completados llevan check. Es la microinteracción de progreso del Tema 5.
> - **Visibilidad del estado**: el botón pasa de normal a loading y de ahí a éxito o error, y no se puede pagar dos veces.
> - **Prevención y ayuda**: la máscara, el teclado numérico y la explicación del CVV evitan los errores; cuando aun así hay uno, el mensaje dice cómo arreglarlo.
> - **CTA explícito**: «Pagar 49,90 €» le dice al usuario exactamente qué va a pasar.
>
> 🔗 [[05 - Patrones de diseño de formularios#3.2 Formulario dividido por pasos (wizard)|T5 · 3.2 Wizard]] · [[05 - Patrones de diseño de formularios#7.3 Progreso de pasos en formularios múltiples|T5 · 7.3 Progreso de pasos]] · [[05 - Patrones de diseño de formularios#9.4 Descripciones accesibles|T5 · 9.4 Descripciones accesibles]] · [[02 - Fundamentos del diseño UI - UX#2.3 Control y libertad del usuario (la puerta de emergencia)|T2 · 2.3 Control y libertad]]

---

## Ejercicio 7 · Contraste WCAG

> [!question] Enunciado
> El equipo ha medido estos contrastes en una app de clima. Para cada caso, di si cumple **WCAG AA** y, si no, cómo lo arreglarías.
>
> | Caso | Texto | Fondo | Tamaño | Ratio |
> | --- | --- | --- | --- | --- |
> | A | `#333333` | `#E6F2FF` | 16 px | 5.7:1 |
> | B | `#666666` | `#E6F2FF` | 16 px | 3.8:1 |
> | C | `#666666` | `#E6F2FF` | 24 px (título) | 3.8:1 |
> | D | Icono de botón | Fondo adyacente | — | 2.5:1 |
> | E | Error en rojo, sin icono ni texto | — | — | 5:1 |

> [!success]- Solución
>
> | Caso | ¿Cumple? | Explicación |
> | --- | --- | --- |
> | A | ✅ | Texto normal: 5.7 ≥ 4.5 |
> | B | ❌ | Texto normal: 3.8 < 4.5 → oscurecer el gris a `#555555` o `#5A5A5A` (es la iteración que hace el propio tema) |
> | C | ✅ | Texto grande (≥ 18 px): 3.8 ≥ 3 |
> | D | ❌ | Los componentes de UI necesitan 3:1 frente a lo que tienen al lado → oscurecer el icono o el borde |
> | E | ❌ | El ratio está bien, pero **solo usa el color** para informar → añadir icono ⚠ + texto «Error: …» |

> [!note]- 🧠 Por qué funciona
> - Hay **tres umbrales**: 4.5:1 para el texto normal, 3:1 para el texto grande y 3:1 para los componentes de UI.
> - El caso E es la trampa: **cumplir el ratio no basta** si el color es el único indicador (daltonismo).
> - Se comprueba con WebAIM Contrast Checker o con Stark en Figma.
>
> 🔗 [[04 - Diseño de interfaz de usuario - Colores, tipografía y layout#7.2 Ejemplo práctico - UI de una app de clima|T4 · 7.2 App de clima]] · [[04 - Diseño de interfaz de usuario - Colores, tipografía y layout#3.3 Contraste y accesibilidad|T4 · 3.3 Contraste]] · [[05 - Patrones de diseño de formularios#9.3 Contraste visual suficiente|T5 · 9.3 Contraste]]

---

## Ejercicio 8 · Del móvil al escritorio

> [!question] Enunciado
> Tienes el wireframe **móvil** de un listado de tareas. Siguiendo un enfoque **mobile-first**, dibuja su versión de **escritorio** y explica qué cambia y por qué.

```text
+----------------------------+
| [X] Tareas       (?)   ≡   |
+----------------------------+
| Hoy                        |
| [ ] ~~~~~~~~~~~~~~~        |
| [ ] ~~~~~~~~~~~~           |
| [ ] ~~~~~~~~~~~~~~~~~~     |
|                            |
|                            |
|                       (+)  |
+----------------------------+
| Hoy | Próximas | Proyectos |
+----------------------------+
```

> [!success]- Solución
>
> ```text
> +--------------------------------------------------------------+
> | [X] Tareas                       [ (?) Buscar tareas ]  Perfil|
> +--------------+-----------------------------------------------+
> |  Hoy         |  Hoy                         (( + Nueva ))     |
> |  Próximas    |  +-----------------------+ +-----------------+ |
> |  Proyectos   |  | [ ] ~~~~~~~~~~~~~~~   | | Detalle de la   | |
> |  ----------  |  | [ ] ~~~~~~~~~~~~      | | tarea elegida   | |
> |  Etiquetas   |  | [ ] ~~~~~~~~~~~~~~~~~ | | ~~~~~~~~~~~~~   | |
> |  Archivadas  |  +-----------------------+ +-----------------+ |
> +--------------+-----------------------------------------------+
> ```
>
> | Móvil | Escritorio | Por qué |
> | --- | --- | --- |
> | ☰ + barra inferior | **Sidebar** fija | Hay espacio horizontal: el patrón sidebar + contenido da acceso constante |
> | Icono (?) | **Campo de búsqueda visible** | Hay sitio para mostrarlo completo |
> | FAB (+) abajo a la derecha (el pulgar) | Botón «+ Nueva» arriba, en la zona de la F | En escritorio no se usa el pulgar; el CTA va donde mira el ojo |
> | 1 columna | **2 columnas**: lista + detalle | Grid adaptativo: 1 columna → 2 → más, según el ancho |
> | Solo lo esencial (regla 80/20) | Se añaden «Etiquetas» y «Archivadas» | Lo secundario se muestra cuando cabe |

> [!note]- 🧠 Por qué funciona
> - **Mobile-first**: se diseña primero lo esencial para la pantalla pequeña (☰, FAB, una columna) y luego se **escala** (barra o sidebar, varias columnas).
> - **Responsive**: el mismo contenido se reorganiza según los breakpoints (< 768 px, 768–1024 px, > 1024 px).
> - Los **patrones conocidos** hacen que el usuario no tenga que aprender nada nuevo en cada dispositivo: barra inferior en móvil, sidebar en escritorio.
> - El **orden de lectura** es el mismo en los dos (navegación → título → acción → lista): consistencia.
>
> 🔗 [[04 - Diseño de interfaz de usuario - Colores, tipografía y layout#6.3 Ejemplo de flujo mobile-first|T4 · 6.3 Flujo mobile-first]] · [[04 - Diseño de interfaz de usuario - Colores, tipografía y layout#5.3 Layouts comunes|T4 · 5.3 Layouts comunes]] · [[05 - Patrones de diseño de formularios#5.5 Consideraciones multiplataforma|T5 · 5.5 Multiplataforma]]

---

## Esquema resumen de conceptos clave

| Concepto | Qué buscar en el wireframe | Fallo típico |
| --- | --- | --- |
| Etiquetado | Label visible encima de cada campo; nombres claros | Solo placeholder; «Sección 3», «Otros» |
| Jerarquía | H1 → subtítulo → **un** CTA grande | Todo en negrita y del mismo tamaño |
| Navegación | ≤ 7 ítems, icono + texto, migas de pan si hay más de 3 niveles | Menú de 15 ítems, función clave en ☰ |
| Estados | Error inline (icono + texto), carga, vacío, éxito | Solo borde rojo; nada mientras carga |
| Control | «Atrás», «Cancelar», «Ya tengo cuenta» | Sin salida |
| Mobile-first | 1 columna, 48 px, FAB, barra inferior | 2 columnas en móvil, botones diminutos |
| Fidelidad | Grises, `[X]`, *Lorem ipsum*, notas al margen | Color, logos y fotos reales |

## Guía relacionada

- 🧠 [[Guia examen DI temas 1-6]]: teoría condensada y la lista para arreglar wireframes (apartado 8).
- ✅ [[Test de repaso DI temas 1-6]]: 60 preguntas tipo test.
- 📚 [[DAM/Desarrollo_de_Interfaces/Indice|Índice de Desarrollo de Interfaces]]
