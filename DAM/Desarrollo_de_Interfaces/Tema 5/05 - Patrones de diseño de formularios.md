---
asignatura: DI
tema: 5
tipo: tema
estado: completo
fecha: 2026-10-08
tags:
  - DAM/tema
  - DAM/di/patrones-formularios
---

# 5 · Patrones de diseño de formularios

> [!info] Asignatura
> [[DAM/Desarrollo_de_Interfaces/Indice|Desarrollo de Interfaces]] · Tema 5 · completo
> Fuente: *Unidad 05. Patrones de diseño de formularios* — Sergi García (actualizado en septiembre de 2025), licencia CC BY-NC-SA. El apartado 11 viene de la ficha resumen (cheat sheet) y el checklist de la unidad.

## Índice del tema

- [[#1. Introducción]] ✅
	- [[#1.1 ¿Por qué optimizar los formularios?]] ✅
	- [[#1.2 Componentes críticos de un formulario efectivo]] ✅
	- [[#1.3 Ejemplo de formulario bien diseñado]] ✅
	- [[#1.4 Errores comunes a evitar]] ✅
- [[#2. Principios generales de diseño de formularios]] ✅
	- [[#2.1 Claridad]] ✅
	- [[#2.2 Brevedad]] ✅
	- [[#2.3 Flujo lógico]] ✅
	- [[#2.4 Retroalimentación (feedback)]] ✅
	- [[#2.5 Accesibilidad]] ✅
	- [[#2.6 Checklist de evaluación]] ✅
- [[#3. Estructuras probadas para optimizar la experiencia de usuario]] ✅
	- [[#3.1 Formulario de una sola columna]] ✅
	- [[#3.2 Formulario dividido por pasos (wizard)]] ✅
	- [[#3.3 Campos dependientes]] ✅
	- [[#3.4 Campos agrupados en bloques]] ✅
	- [[#3.5 Autocompletado y sugerencias]] ✅
	- [[#3.6 Comparativa de patrones]] ✅
- [[#4. Normativa y buenas prácticas de implementación]] ✅
	- [[#4.1 Normas de accesibilidad (WCAG 2.1)]] ✅
	- [[#4.2 Normas de usabilidad]] ✅
	- [[#4.3 Normas de desarrollo web (aplicables a otras tecnologías)]] ✅
- [[#5. Tipos de campos más comunes]] ✅
	- [[#5.1 Campos de entrada básica]] ✅
	- [[#5.2 Componentes de selección]] ✅
	- [[#5.3 Campos especializados]] ✅
	- [[#5.4 Componentes avanzados]] ✅
	- [[#5.5 Consideraciones multiplataforma]] ✅
	- [[#5.6 Arquitectura de implementación]] ✅
- [[#6. Feedback y validación de formularios]] ✅
	- [[#6.1 Feedback inline (junto al campo)]] ✅
	- [[#6.2 Feedback global (al final del formulario)]] ✅
	- [[#6.3 Iconografía]] ✅
	- [[#6.4 Color y texto (rojo/verde + mensajes claros)]] ✅
	- [[#6.5 Validación en tiempo real vs. post-envío]] ✅
	- [[#6.6 Ejemplo de flujo completo]] ✅
- [[#7. Microinteracciones relevantes]] ✅
	- [[#7.1 Botón que cambia a «Enviando...»]] ✅
	- [[#7.2 Mensajes de error animados]] ✅
	- [[#7.3 Progreso de pasos en formularios múltiples]] ✅
	- [[#7.4 Otras microinteracciones clave]] ✅
- [[#8. Diseño mobile-first]] ✅
	- [[#8.1 Formularios de una sola columna]] ✅
	- [[#8.2 Campos grandes y fáciles de tocar]] ✅
	- [[#8.3 Inputs adaptados al tipo de dato]] ✅
	- [[#8.4 Consideraciones adicionales para mobile-first]] ✅
- [[#9. Accesibilidad y formularios inclusivos]] ✅
	- [[#9.1 Etiquetas claras, visibles y permanentes]] ✅
	- [[#9.2 Compatibilidad con lectores de pantalla]] ✅
	- [[#9.3 Contraste visual suficiente]] ✅
	- [[#9.4 Descripciones accesibles]] ✅
	- [[#9.5 Checklist de validación final]] ✅
- [[#10. Propuesta de nomenclatura universal para componentes de UI]] ✅
	- [[#10.1 Convenciones generales multiplataforma]] ✅
- [[#11. Ficha resumen y checklist]] ✅
	- [[#11.1 Principios generales]] ✅
	- [[#11.2 Estructuras comunes]] ✅
	- [[#11.3 Tipos de campos]] ✅
	- [[#11.4 Feedback y validación]] ✅
	- [[#11.5 Microinteracciones útiles]] ✅
	- [[#11.6 Diseño mobile-first]] ✅
	- [[#11.7 Formularios accesibles]] ✅
	- [[#11.8 Nomenclatura universal para componentes]] ✅
	- [[#11.9 Checklist de evaluación]] ✅

---

## 1. Introducción

Los formularios son el mecanismo fundamental para recopilar datos, procesar transacciones y habilitar interacciones en productos digitales. Desde registros simples hasta complejos procesos de pago, su diseño impacta directamente en:

- La **eficiencia**: ¿cuánto tarda el usuario en completarlo?
- La **precisión**: ¿se cometen errores al rellenarlo?
- La **satisfacción**: ¿es una experiencia agradable o frustrante?

### 1.1 ¿Por qué optimizar los formularios?

1. **Impacto en métricas clave**:
	- El **67 %** de los usuarios abandonan formularios mal diseñados.
	- Las mejoras de UX pueden aumentar las conversiones hasta un **30 %**.
2. **Accesibilidad**:
	- El **15 %** de la población mundial tiene discapacidades que afectan a su interacción con formularios (OMS).
3. **Reducción de costes**:
	- Cada error evitado ahorra tiempo de soporte y reprocesamiento.

### 1.2 Componentes críticos de un formulario efectivo

| Elemento | Buena práctica | Ejemplo |
| --- | --- | --- |
| **Campos** | Etiquetas claras y *placeholder* opcional | «Nombre completo» (no solo «Nombre») |
| **Botones** | Acciones primarias visibles (color contrastante) | «Enviar» en azul (`#2563EB`) |
| **Validación** | Mensajes de error en tiempo real | «La contraseña debe tener 8+ caracteres» |
| **Flujo** | Progreso visual (ej.: «Paso 1 de 3») | Barra de progreso horizontal |

### 1.3 Ejemplo de formulario bien diseñado

> [!example] Registro de usuario
> - **Nombre completo**: campo con etiqueta visible.
> - **Correo electrónico**: aviso «Usa un email válido».
> - **Contraseña**: indicador «✅ 8+ caracteres, 1 número».
> - **Botón «Registrarse»** en verde (color de acción).
>
> Características destacadas: etiquetas descriptivas, *placeholder* como ayuda (no como reemplazo de la etiqueta), validación proactiva y botón con color de acción.

### 1.4 Errores comunes a evitar

- ❌ Campos sin etiquetas (solo *placeholders*).
- ❌ Agrupar muchos campos en una sola pantalla.
- ❌ Mensajes de error crípticos («Campo inválido»).

> [!note] Importante
> El mejor formulario es el que el usuario no nota: fluye de manera intuitiva, como una conversación natural.

---

## 2. Principios generales de diseño de formularios

Claves para crear formularios usables, eficientes y accesibles.

### 2.1 Claridad

**Objetivo**: que el usuario entienda qué información debe introducir y cómo.

- **Etiquetas descriptivas**:
	- ❌ «Dirección» → ✅ «Dirección completa (calle, número, ciudad)».
	- Técnica: usar lenguaje simple y ejemplos si hace falta.
- **Agrupación visual**:
	- Campos relacionados bajo un mismo título (ej.: «Datos personales»).
	- Herramienta: contenedores con bordes sutiles o fondos diferenciados.

> [!example] Ejemplo
> **Información de contacto** → Nombre, Email y Teléfono.

### 2.2 Brevedad

Menos es más: cada campo adicional reduce la tasa de finalización.

- **Estrategias**:
	- Eliminar campos opcionales no críticos.
	- Usar desglose progresivo (ej.: mostrar «País» primero y luego «Ciudad» según la selección).
	- Dato: los formularios de 3 campos tienen un **25 %** más de completitud que los de 7 o más (HubSpot).
- **Caso real**: Amazon solo pide email y contraseña en el primer paso del registro.

### 2.3 Flujo lógico

Orden natural de relleno: de lo general a lo específico.

- **Secuencia estándar**: información personal → datos de contacto → preferencias.
- **Evitar saltos**: ❌ pedir el código postal antes que la dirección.
- **Técnicas**: agrupar campos en pestañas o pasos para formularios largos.

> [!example] Ejemplo de flujo
> Nombre → Email → Contraseña → Intereses (opcional).

### 2.4 Retroalimentación (feedback)

Validación inteligente y en tiempo real:

- **Errores**:
	- Mensajes específicos: ❌ «Inválido» → ✅ «El email debe contener @».
	- Ubicación: junto al campo afectado (no solo arriba del formulario).
- **Éxito**:
	- Confirmación visual: ✅ check verde al lado del campo válido.

### 2.5 Accesibilidad

Diseño inclusivo para todos los usuarios:

- **Teclado**: navegación con `Tab` y `Enter`. Prueba: completar el formulario solo con el teclado.
- **Lectores de pantalla**: etiquetas HTML `<label>` asociadas a los campos y *ARIA labels* para elementos complejos.
- **Contraste**: texto frente a fondo ≥ 4.5:1 (verificador online).

### 2.6 Checklist de evaluación

Antes de publicar un formulario, verifica:

- [ ] ¿Cada campo tiene una etiqueta clara?
- [ ] ¿Se eliminaron todos los campos innecesarios?
- [ ] ¿El orden de relleno sigue una lógica natural?
- [ ] ¿Los errores se explican con precisión?
- [ ] ¿Puede completarse solo con teclado?

---

## 3. Estructuras probadas para optimizar la experiencia de usuario

### 3.1 Formulario de una sola columna

- ✅ Sigue el flujo natural de lectura (de arriba abajo).
- ✅ Mejor adaptación a móviles (evita el scroll horizontal).
- ✅ Reduce errores de enfoque visual.

> [!example] Ejemplo en móvil
> Nombre completo → Email → Contraseña → botón «Registrarse».

**Cuándo usarlo**:

- Formularios con menos de 10 campos.
- Dispositivos móviles.
- Procesos lineales (registro, login).

### 3.2 Formulario dividido por pasos (wizard)

- ✅ Reduce la carga cognitiva al dividir tareas complejas.
- ✅ Muestra un progreso claro (ej.: «Paso 2 de 4»).
- ✅ Ideal para formularios con más de 15 campos.

> [!example] Ejemplo
> «Inscripción al curso» con barra al 40 % y **Paso 2: Datos académicos** → Universidad, Carrera y botón «Siguiente».

**Cuándo usarlo**:

- *Checkouts* de compra.
- Registros con múltiples secciones (ej.: CV en portales de empleo).

### 3.3 Campos dependientes

- ✅ Personaliza la experiencia mostrando solo lo relevante.
- ✅ Evita campos innecesarios.

> [!example] Ejemplo
> 1. País: España → 2. Provincia: Madrid (solo aparece si se selecciona España) → 3. Código postal (solo aparece si se elige Madrid).

**Cuándo usarlo**:

- Formularios con opciones jerárquicas (direcciones, categorías).
- Para simplificar formularios largos.

### 3.4 Campos agrupados en bloques

- ✅ Organiza la información por contexto.
- ✅ Facilita el escaneo visual.

> [!example] Ejemplo
> **Datos personales** (Nombre, Edad) · **Dirección** (Calle, Ciudad).

**Cuándo usarlo**:

- Formularios con múltiples temáticas (ej.: perfil de usuario, pedidos).
- Cuando se requiere claridad en secciones complejas.

### 3.5 Autocompletado y sugerencias

- ✅ Acelera el relleno (hasta un **30 %** más rápido).
- ✅ Reduce errores (ej.: en direcciones o búsquedas).

> [!example] Ejemplo
> Al escribir «Madrid» aparecen sugerencias: Madrid (España), Madrid (Colombia).

**Cuándo usarlo**:

- Campos con opciones limitadas (países, ciudades).
- Búsquedas predictivas (ej.: productos en e-commerce).

### 3.6 Comparativa de patrones

| Patrón | Mejor para | Complejidad |
| --- | --- | --- |
| **Una columna** | Móviles, formularios cortos | Baja |
| **Wizard** | Procesos largos o multipaso | Alta |
| **Campos dependientes** | Jerarquías de datos | Media |
| **Bloques** | Organizar información | Baja |
| **Autocompletado** | Opciones predefinidas | Media |

---

## 4. Normativa y buenas prácticas de implementación

### 4.1 Normas de accesibilidad (WCAG 2.1)

- **Etiquetado correcto**: todos los campos (`input`, `select`, `textarea`) deben estar asociados explícitamente a su `label` mediante los atributos `for` e `id`, para que los lectores de pantalla los interpreten bien.
- **Contraste de color**: ratio mínimo de **4.5:1** (AA) para texto normal y **3:1** para texto grande. Se verifica con herramientas como Lighthouse o un *contrast checker*.
- **Información no colorística**: nunca se usará el color como único medio para transmitir información (ej.: errores). Se complementa con iconos, textura o mensajes de texto.
- **Mensajes de error accesibles**: específicos, vinculados al campo con `aria-describedby` y con soluciones claras (ej.: «La contraseña debe tener al menos 8 caracteres» en lugar de «Contraseña inválida»).
- **Navegación por teclado**: todos los componentes interactivos deben ser navegables y operables con el teclado, con un foco visible y claro.

### 4.2 Normas de usabilidad

- **Campo activo destacado**: el campo en foco debe tener un estilo distintivo (borde, sombra suave, grosor aumentado) para que el usuario sepa dónde está.
- **Validaciones inmediatas y no intrusivas**:
	- Las validaciones de formato (ej.: email) se hacen al abandonar el campo (evento `blur`).
	- Los errores se muestran de forma clara pero discreta, sin interrumpir la escritura.
	- Solo se valida en tiempo real cuando es estrictamente necesario (ej.: disponibilidad de usuario).
- **Visibilidad del botón de envío**: el CTA principal permanece siempre visible en el *viewport*, fijo abajo o anclado en la estructura; en formularios largos debe ser accesible sin recorrerlo todo de nuevo.
- **Retroalimentación visual**: todas las acciones (*hover*, clic, envío) tienen *feedback* inmediato; los estados de carga se indican con *spinners* o *skeletons*, nunca dejando al usuario sin respuesta.
- **Diseño responsive**: los formularios y botones se adaptan a distintos tamaños de pantalla, con tamaños mínimos de toque de **44×44 px**.

### 4.3 Normas de desarrollo web (aplicables a otras tecnologías)

Para garantizar formularios accesibles, usables y robustos en cualquier entorno (web, móvil, escritorio o CLI), se siguen estándares y buenas prácticas en tres aspectos:

**Accesibilidad**

- Asociar siempre etiquetas descriptivas a los campos (en web con `<label>`, en móvil con `InputDecoration.labelText`, en CLI con textos guía).
- Evitar instrucciones ambiguas (ej.: «Ingrese datos» → «Nombre completo»).
- Garantizar contraste suficiente (mínimo 4.5:1 para texto normal según WCAG) y no depender solo del color.
- En web, asegurar que el foco del teclado sea visible (`:focus` en CSS); en móvil, permitir la navegación secuencial entre campos (evitar trampas de foco).
- Vincular etiquetas y campos con `for`/`id` y usar `aria-describedby` o `aria-live` para mensajes dinámicos.

**Usabilidad**

- *Feedback* inmediato: validaciones en tiempo real (ej.: formato de email) sin bloquear el envío hasta que se corrija.
- Mensajes específicos (no «Campo inválido», sino «El email debe contener @»).
- Diseño consistente: mismo estilo para campos similares (ej.: mismo *padding* en todos los inputs).
- En móvil, usar teclados adecuados al tipo de dato (numérico para teléfono, email con «@»).
- Botones principales («Enviar») visibles sin scroll excesivo; en CLI, confirmar acciones críticas (ej.: «¿Está seguro? [S/N]»).

**Técnicas**

- **Semántica y estructura**: agrupar campos relacionados visual y lógicamente (en web con `<fieldset>`, en Flutter con `Column` o `InputDecorator`) y priorizar componentes nativos sobre personalizados.
- **Nomenclatura coherente**: nombres descriptivos en variables e IDs (`userEmail` en lugar de `input1`); en formularios multipaso, evitar reiniciar estados accidentalmente.
- **Optimización por entorno**: en móvil, minimizar *pop-ups* que interrumpan el flujo; en CLI, evitar inputs largos sin opción de cancelar.

Ya sea en web, móvil (Flutter, React Native, Android), escritorio o terminal, estas prácticas aseguran formularios inclusivos, eficientes y mantenibles. La clave está en adaptar los principios generales al contexto de cada plataforma.

---

## 5. Tipos de campos más comunes

### 5.1 Campos de entrada básica

**Campos de texto simple**

Los componentes más fundamentales de cualquier interfaz. Su diseño va más allá de permitir escribir:

- **Mecanismos de ayuda**: *placeholders* que desaparecen al escribir, pero también etiquetas persistentes para no perder el contexto.
- **Validación inteligente**: no solo al final, sino durante la escritura (ej.: contador de caracteres restantes).
- **Adaptación contextual**: en móviles, ajustar el teclado según el tipo de dato (email, URL…).
- **Manejo de errores**: mensajes específicos cerca del campo, con iconos reconocibles y sugerencias de corrección.

**Campos de contraseña**

Hay que equilibrar seguridad y usabilidad:

- **Feedback visual**: barras de fortaleza que cambian dinámicamente según la complejidad.
- **Políticas flexibles**: permitir ver la contraseña temporalmente, con controles (ej.: solo mientras se mantiene pulsado un icono).
- **Sugerencias constructivas**: en lugar de solo decir «débil», explicar cómo mejorarla («Intenta añadir símbolos»).
- **Integración con gestores**: opción de generar contraseñas seguras o importarlas de gestores externos.

### 5.2 Componentes de selección

**Checkboxes vs. radio buttons (elección técnica)**

La decisión tiene implicaciones profundas:

- **Modelo mental**: *checkboxes* para opciones independientes (puedes elegir café y té), *radios* para opciones mutuamente excluyentes (solo café o té).
- **Diseño accesible**: agrupación visual clara con *spacing* adecuado, sobre todo en formularios complejos.
- **Estados especiales**: los *checkboxes* pueden tener estado indeterminado (ej.: «seleccionar todos» parcialmente).
- **Patrones móviles**: en pantallas pequeñas a veces se usan *chips* o *switches* como alternativa.

**Menús desplegables**

Parecen simples, pero requieren cuidados especiales:

- **Rendimiento**: para listas de más de 100 ítems, implementar virtualización (renderizar solo lo visible).
- **Búsqueda integrada**: en listas largas, añadir un campo de búsqueda interna.
- **Jerarquía visual**: agrupaciones con encabezados y separadores visuales.
- **Selección múltiple**: cuando se permita, mostrar claramente los ítems seleccionados (número o *chips*).

### 5.3 Campos especializados

**Selectores de fecha**

Más que un simple calendario:

- **Patrones de uso**: selector modal en móvil e *inline* en escritorio según el espacio.
- **Rangos complejos**: periodos con validación cruzada (la fecha de inicio no puede ser posterior a la de fin).
- **Contexto cultural**: adaptar el formato (`dd/mm` vs. `mm/dd`) y los días festivos según la región.
- **Accesos directos**: «Hoy», «Próxima semana» para un uso rápido.

**Subida de archivos (flujo completo)**

Un proceso que va más allá del `input file` básico:

- **Previsualización inteligente**: miniaturas para imágenes, iconos para documentos.
- **Progreso detallado**: porcentaje, velocidad y tiempo estimado.
- **Edición inmediata**: rotar o recortar imágenes antes de subir.
- **Gestión de errores**: tamaño máximo, tipo incorrecto, con opciones para corregir.

### 5.4 Componentes avanzados

**Búsqueda predictiva (arquitectura)**

Cómo implementar un autocompletado efectivo:

- ***Debounce* inteligente**: esperar pausas en la escritura para no saturar.
- **Priorización**: mostrar primero los resultados más relevantes.
- **Búsqueda federada**: combinar resultados de distintas fuentes.
- **Historial contextual**: recordar búsquedas anteriores relacionadas.

**Gestión de tags (interacción compleja)**

Componentes dinámicos que requieren:

- **Creación fluida**: convertir texto en *tags* con coma o `Enter`.
- **Sugerencias**: mostrar opciones existentes al empezar a escribir.
- **Edición directa**: poder modificar *tags* existentes.
- **Límites visuales**: mostrar un contador al alcanzar el máximo.

### 5.5 Consideraciones multiplataforma

**Adaptación responsive (estrategias)**

Cómo se comportan los campos en distintos dispositivos:

- **Reorganización**: de vertical en móvil a horizontal en escritorio cuando sea aplicable.
- **Jerarquía visual**: campos más importantes primero y secundarios en acordeones.
- **Teclados virtuales**: asegurar que no oculten campos críticos en móvil.
- **Gestos**: *swipe* para fechas, *pinch-to-zoom* para imágenes.

**Patrones emergentes (futuro de los formularios)**

Tendencias innovadoras:

- **Voz a texto**: dictado con puntuación automática.
- **Reconocimiento de imágenes**: extraer texto de fotos de documentos.
- **Autocompletado con IA**: sugerir respuestas basadas en el contexto.
- **Validación proactiva**: corregir errores antes de que ocurran.

### 5.6 Arquitectura de implementación

**Gestión de estado**

- **Modelo unidireccional**: actualización centralizada del estado.
- **Validación en capas**: del cliente al servidor.
- **Serialización**: para guardar el estado localmente.
- **Dependencias entre campos**: actualizaciones en cascada.

**Rendimiento (optimizaciones)**

- ***Lazy loading***: cargar componentes solo cuando se necesitan.
- **Memoización**: evitar *rerenders* innecesarios.
- ***Web workers***: procesamiento pesado en segundo plano.
- **Virtualización**: renderizar solo los campos visibles en listas largas.

**Accesibilidad profunda**

- **Navegación por teclado**: tabulación lógica entre campos.
- ***Screen readers***: textos descriptivos para acciones complejas.
- **Modo de alto contraste**: diseños alternativos verificados.
- **Control por voz**: soporte completo para comandos.

---

## 6. Feedback y validación de formularios

Un sistema efectivo de *feedback* debe comunicar claramente el estado de cada campo y del formulario completo, guiando al usuario para corregir errores y confirmando las acciones exitosas.

### 6.1 Feedback inline (junto al campo)

**Propósito**: dar retroalimentación inmediata y contextual mientras el usuario interactúa con el campo.

**Implementación**:

- **Ubicación**: mensajes debajo o al lado del campo afectado.
- **Contenido**:
	- Errores: texto específico (ej.: «El email debe contener @» en lugar de «Campo inválido»).
	- Éxito: confirmación sutil (ej.: «✔ Formato válido») para campos complejos (contraseñas).
- **Diseño**:
	- Color: rojo (`#FF0000` o `#DC3545`) para errores y verde (`#28A745`) para éxito.
	- Jerarquía visual: fuente algo menor que el label, con icono asociado (❌/✅).
- **Momento de activación**:
	- Durante la escritura: validaciones simples (longitud, formato).
	- Al perder el foco (*blur*): validaciones complejas (disponibilidad de usuario).

> [!example] Ejemplo visual
> `Email: user@example.com ✅ Válido` · `Teléfono: 123 ❌ Debe tener 9 dígitos`.

### 6.2 Feedback global (al final del formulario)

**Propósito**: resumir los problemas pendientes antes del envío o confirmar el éxito tras la acción.

**Implementación**:

- **Ubicación**: encima del botón de envío o en una zona destacada.
- **Contenido**:
	- Errores: lista concisa con enlaces a los campos problemáticos (ej.: «• Error en Email (ir al campo)»).
	- Éxito: mensaje de confirmación + siguientes pasos (ej.: «✔ Registro exitoso. Revise su email»).
- **Diseño**:
	- Color: rojo para errores, verde para éxito y amarillo (`#FFC107`) para advertencias.
	- Componentes: alertas con iconos (⚠️ para advertencias) y botones de acción («Corregir campos», «Volver al inicio»).

> [!example] Ejemplo visual
> ⚠️ Hay 3 errores en el formulario: email inválido, contraseña muy corta y fecha requerida → botón «Corregir campos».

### 6.3 Iconografía

**Propósito**: reforzar visualmente el estado del campo sin depender solo del color (importante para el daltonismo).

**Buenas prácticas**:

- **Iconos universales**:
	- ✅/✔️: validación exitosa.
	- ❌/⚠️: error o advertencia.
	- 🔍: búsqueda en progreso.
- **Ubicación**: al final del campo (derecha) o integrado en el borde.
- **Accesibilidad**: texto alternativo (`aria-label`) para lectores de pantalla (ej.: «Error: email inválido»).

### 6.4 Color y texto (rojo/verde + mensajes claros)

**Propuesta de guía de color**:

- **Errores**: rojo (`#DC3545`) para texto/borde y fondo claro (`#FFEBEE`).
- **Éxito**: verde (`#28A745`) + fondo (`#E8F5E9`).
- **Advertencias**: amarillo (`#FFC107`) o naranja (`#FD7E14`).

**Buenas prácticas de los mensajes**:

1. Evitar jerga técnica: ❌ «Error 400: Invalid payload» → ✔️ «Complete todos los campos requeridos».
2. Sugerir soluciones: «La contraseña necesita 8+ caracteres, incluyendo un número».
3. Jerarquía: mensaje principal en negrita y detalles en texto normal.

### 6.5 Validación en tiempo real vs. post-envío

| Tipo | Cuándo usar | Ejemplo |
| --- | --- | --- |
| **Durante la escritura** | Validaciones simples (longitud) | Contador de caracteres restantes |
| **Al perder el foco** | Validaciones complejas (formato) | Verificar el formato de email |
| **Al enviar** | Validaciones de servidor | «Usuario ya registrado» |

### 6.6 Ejemplo de flujo completo

1. El usuario escribe un email incorrecto → al perder el foco: borde rojo + ❌ + «Email inválido».
2. Corrige el campo → borde verde + ✅ + «Formato válido».
3. Envía el formulario con errores → resumen global: «Hay 2 campos sin completar».
4. Éxito → mensaje verde: «¡Registro exitoso! Revise su email para activar la cuenta».

**Conclusión**: un sistema de *feedback* efectivo combina ubicación estratégica (inline + global), señales visuales claras (color + iconos), mensajes accionables y un *timing* adecuado para no interrumpir el flujo. Esto reduce frustraciones, mejora la conversión y asegura datos limpios.

---

## 7. Microinteracciones relevantes

Las microinteracciones son pequeños detalles de diseño que mejoran la experiencia al dar retroalimentación inmediata, guiar acciones y crear sensación de fluidez. En formularios son cruciales para reducir la incertidumbre.

### 7.1 Botón que cambia a «Enviando...»

**Propósito**: comunicar que la acción se registró y el sistema está procesando, evitando múltiples clics y ansiedad.

**Estados del botón**:

- **Normal**: color primario, texto «Enviar».
- **Hover/Focus**: ligero cambio de tonalidad o sombra.
- **Active (clic)**: efecto de profundidad (ej.: sombra interna).
- **Loading**: texto «Enviando…», color desaturado (de `#2563EB` a `#94A3B8`) y *spinner* o barra de progreso.
- **Éxito**: icono de check + «¡Enviado!» y color verde (`#22C55E`).
- **Error**: icono de cruz + «Reintentar» y color rojo (`#EF4444`).

**Animaciones**:

- Transición suave entre estados (300-500 ms).
- *Spinner* de rotación continua (CSS `@keyframes` o Lottie).
- *Feedback* táctil en móviles (vibración sutil al completar).

### 7.2 Mensajes de error animados

**Propósito**: llamar la atención sobre problemas sin ser intrusivos, facilitando la corrección.

**Técnicas avanzadas**:

- **Tipos de animación**:
	- Entrada: deslizamiento desde arriba (`transform: translateY(-10px)`) o efecto *fade-in* (`opacity: 0 → 1`).
	- Salida: encogimiento (`scale(0.95)`) al corregirse.
	- Destello: el borde del campo parpadea en rojo 2-3 veces.
- **Jerarquía visual**:
	- Error leve: sacudida horizontal suave (*shake* de 5 px).
	- Error crítico: vibración más intensa + icono de alerta parpadeante.
- **Integración con el contenido**:
	- Mensajes emergentes cerca del campo con forma de «burbuja».
	- Línea de tiempo: el icono ❌ aparece al instante, el texto se desliza 0.5 s después y el borde se colorea progresivamente.

### 7.3 Progreso de pasos en formularios múltiples

**Propósito**: reducir la carga cognitiva mostrando un avance claro y permitiendo navegación no lineal.

**Diseño efectivo**:

- **Componentes clave**:
	- Barra de progreso lineal (horizontal) o por pasos (círculos numerados).
	- Porcentaje actualizado dinámicamente (ej.: «Paso 2 de 5»).
	- *Feedback* visual: pasos completados con color sólido + ✓, paso actual con color brillante y borde resaltado, y pasos futuros desaturados.
- **Microinteracciones**:
	- Transición entre pasos: el formulario actual se desliza a la izquierda y el nuevo entra desde la derecha.
	- Guardado automático: icono de disco que parpadea al guardar datos parciales.
	- Bloqueo inteligente: los pasos no disponibles se «agitan» al intentar saltarlos.

### 7.4 Otras microinteracciones clave

1. **Carga de campos dependientes**: *skeleton* mientras se cargan las opciones (ej.: países) y transición suave al mostrar los datos.
2. **Confirmación de acciones destructivas**: el botón «Eliminar» se expande para mostrar la confirmación y hay animación de desvanecimiento al borrar.
3. **Autocompletado**: lista de sugerencias con efecto *zoom-in* y efecto de «rebote» en los ítems seleccionados.

**Conclusión**: las microinteracciones bien diseñadas consiguen que los formularios reduzcan la percepción del tiempo de espera, guíen al usuario sin instrucciones textuales, refuercen la marca con movimientos distintivos y prevengan errores con *feedback* inmediato.

---

## 8. Diseño mobile-first

El enfoque *mobile-first* prioriza la experiencia en móviles, donde las limitaciones de espacio y los controles táctiles exigen soluciones específicas. Después se escala a escritorio, no al revés.

### 8.1 Formularios de una sola columna

**¿Por qué?**

- **Pantallas estrechas**: evita el scroll horizontal y mejora la legibilidad.
- **Flujo lineal**: guía al usuario paso a paso sin distracciones.

**Implementación**:

1. **Estructura vertical**: todos los campos apilados verticalmente (`flex-direction: column`) y espaciado generoso entre campos (mínimo 24 px en móvil).
2. **Jerarquía visual**: labels arriba de cada campo (no al lado) y grupos lógicos con separadores (ej.: `<fieldset>` con margen superior de 32 px).
3. **Escalado a escritorio**: en pantallas de más de 768 px, mantener una columna o dividir en 2 solo si los campos son cortos (ej.: nombre + apellido) y hay espacio suficiente (más de 40 px entre columnas).

> [!example] Ejemplo visual
> Nombre, Apellido, Email y Teléfono apilados; en escritorio podría convertirse en 2 columnas (nombre+apellido, email+teléfono).

### 8.2 Campos grandes y fáciles de tocar

**Estándares de tamaño**:

- **Altura mínima**: 48 px para inputs y 56 px para botones (Apple HIG).
- **Área táctil**: mínimo 48×48 px (WCAG).

**Técnicas clave**:

1. **Controles táctiles optimizados**: *padding* interno generoso (16 px) y bordes redondeados (`border-radius: 8-12px`).
2. **Diseño adaptativo**: en móvil, campos al 100 % del ancho; en tablet/escritorio, ancho máximo de 400-500 px por campo.
3. **Feedback visual**: efecto `:active` con cambio de opacidad o sombra y borde resaltado al enfocar (`border-color: brand-primary`).

### 8.3 Inputs adaptados al tipo de dato

| Tipo de input | Optimización móvil | Ejemplo |
| --- | --- | --- |
| `type="email"` | Teclado con «@» y «.com» visible | user@example.com |
| `type="tel"` | Teclado numérico | +34 600 123 456 |
| `type="number"` | Selector de rueda (*spinner*) en iOS/Android | 1 ▲▼ |
| `type="date"` | Selector nativo de fecha | 15/05/2023 |
| `type="search"` | Botón «Buscar» en el teclado virtual | Productos… |

**Implementación avanzada**:

1. **Máscaras de entrada**: teléfonos con autoformato (+34 600 123 456) y tarjetas con grupos de números (4242 4242 4242 4242).
2. **Validación contextual**: email verificando el dominio al perder el foco; contraseñas mostrando los requisitos mientras se escriben.
3. **Componentes especializados**: cámara con `input[type="file"]` y `accept="image/*"`, y GPS con la API de geolocalización.

### 8.4 Consideraciones adicionales para mobile-first

- **Teclados virtuales**:
	- Evitar el zoom automático: `meta viewport` con `maximum-scale=1`.
	- Posicionamiento inteligente: scroll automático para que el campo no quede oculto.
- **Rendimiento**:
	- *Lazy loading*: cargar selectores complejos (ej.: países) solo al interactuar.
	- *Debounce*: en búsquedas, para evitar múltiples llamadas a la API.
- **Accesibilidad en táctil**:
	- *Targets* separados: mínimo 8 px entre campos interactivos.
	- Evitar `:hover`: reemplazarlo por `:active` o gestos táctiles.

**Conclusión**: un formulario *mobile-first* efectivo combina flujo lineal (1 columna) para reducir la carga cognitiva, controles táctiles de tamaño generoso e inputs inteligentes que aprovechan las funcionalidades nativas.

**Beneficios**:

- **Menos abandonos**: un 34 % menos de errores en móvil (NNGroup).
- **Consistencia**: base sólida para escalar a escritorio.
- **Rendimiento**: mejor puntuación en Core Web Vitals.

---

## 9. Accesibilidad y formularios inclusivos

Un formulario verdaderamente accesible garantiza que todos los usuarios, independientemente de sus capacidades o tecnologías de asistencia, puedan completarlo sin barreras. Estos son los pilares esenciales:

### 9.1 Etiquetas claras, visibles y permanentes

**Problema**: el **62 %** de los usuarios con discapacidad visual abandonan formularios con etiquetas mal implementadas (WebAIM 2023).

**Soluciones**:

1. **Etiquetado semántico**:
	- HTML: usar `<label>` asociado al `id` del campo mediante `for`.
	- Móvil: `InputDecoration.labelText` en Flutter o `UILabel` en iOS.
	- Los *placeholders* no son etiquetas: deben ser ejemplos («Ej.: usuario@email.com»), no reemplazar al label.
2. **Visibilidad permanente**: evitar etiquetas que desaparecen al enfocar y mantener un contraste mínimo de 4.5:1 (WCAG AA).
3. **Lenguaje inclusivo**: evitar jerga técnica («Campo obligatorio» → «Requerido») y dar instrucciones específicas («Mínimo 8 caracteres con 1 número»).

### 9.2 Compatibilidad con lectores de pantalla

1. **Estructura semántica**: agrupar campos relacionados con `<fieldset>` y `<legend>` (ej.: «Datos de pago») y usar `role="group"` en frameworks como Flutter o React.
2. **Atributos ARIA esenciales**:
	- `aria-required="true"` para campos obligatorios.
	- `aria-invalid="true"` + `aria-live="polite"` para errores dinámicos.
	- `aria-describedby` para instrucciones extendidas.
3. **Orden de tabulación lógico**: `tabindex="0"` para elementos interactivos y evitar `tabindex="-1"` en campos editables.

### 9.3 Contraste visual suficiente

**Estándares WCAG**:

- Texto normal: 4.5:1 de contraste (AA).
- Texto grande (18 px o más): 3:1 (AA).
- Componentes UI (botones): 3:1 contra los colores adyacentes.

**Técnicas de implementación**:

1. **Herramientas de verificación**: Chrome DevTools (Audits > Accessibility) y plugins como Axe o Wave.
2. **Paletas accesibles**: rojo error `#D32F2F` (no `#FF0000`), verde éxito `#388E3C` (no `#00FF00`) y fondos `#FFFFFF` o `#F5F5F5` (no grises claros).
3. **Estados visibles**: `:focus` con borde de 2 px y color contrastado (`#005FCC`); `:hover` con cambio de opacidad y subrayado.

### 9.4 Descripciones accesibles

**Casos de uso clave**:

- Instrucciones complejas (ej.: requisitos de contraseña).
- Mensajes de error dinámicos.
- Contexto adicional (ej.: «El CVV está en el reverso de tu tarjeta»).

### 9.5 Checklist de validación final

1. **Pruebas con tecnologías de asistencia**: NVDA + Firefox / VoiceOver + Safari, y navegación solo con teclado (`Tab`/`Shift+Tab`).
2. **Patrones comunes a evitar**:
	- ❌ `div` como pseudo-botones.
	- ❌ Validación solo por color.
	- ❌ *Timeouts* automáticos sin aviso.
3. **Mejores prácticas adicionales**: permitir el aumento del texto hasta el 200 % sin romper el layout y ofrecer alternativas a los CAPTCHA (audio/email).

La accesibilidad en formularios no es un «extra», sino la base del diseño inclusivo: cumplirás WCAG 2.1 AA (requisito legal en más de 40 países), ampliarás tu audiencia potencial (el 15 % de la población tiene discapacidades) y mejorarás la UX para todos.

---

## 10. Propuesta de nomenclatura universal para componentes de UI

Este sistema de nombres es agnóstico de tecnología: sirve en HTML, Vue, React, Flutter o desarrollo nativo móvil. Se estructura en tres niveles: elementos básicos, componentes compuestos y utilidades.

### 10.1 Convenciones generales multiplataforma

**Prefijos para tipo de elemento**

| Prefijo | Uso | Ejemplos | Aplicación |
| --- | --- | --- | --- |
| `btn_` | Botones | `btn_primary`, `btn_submit` | HTML, Vue, Flutter, SwiftUI |
| `txt_` | Campos de texto | `txt_email`, `txt_search` | React, Android (Kotlin) |
| `lbl_` | Etiquetas | `lbl_name`, `lbl_terms` | Vue, Flutter (Text) |
| `chk_` | Checkboxes | `chk_remember`, `chk_terms` | HTML, React Native |
| `swt_` | Switches/toggles | `swt_darkmode`, `swt_notify` | iOS (SwiftUI), Flutter |
| `dd_` | Dropdowns | `dd_language`, `dd_country` | Vue, React, Angular |
| `ico_` | Iconos | `ico_search`, `ico_close` | Todas las plataformas |
| `msg_` | Mensajes | `msg_error`, `msg_success` | Web, móvil |

**Estructura de nombres**

- `snake_case` para todo (universalmente compatible).
- Patrón: `[prefijo]_[nombre]_[estado/modificador]` (opcional). Ejemplo: `btn_submit_disabled`.

**Modificadores comunes**

| Sufijo | Propósito |
| --- | --- |
| `_disabled` | Elemento desactivado |
| `_hover` | Estado hover (solo CSS) |
| `_active` | Estado presionado |
| `_error` | Error visible |
| `_small` | Variante de tamaño pequeño |

**Conclusión**: este sistema agnóstico y escalable resuelve la unificación entre equipos web/móvil, la mantenibilidad a largo plazo y la portabilidad entre frameworks.

---

## 11. Ficha resumen y checklist

### 11.1 Principios generales

- **Claridad**: etiquetas explícitas y agrupación visual lógica.
- **Brevedad**: evitar campos innecesarios y usar la progresión.
- **Flujo lógico**: de lo general a lo específico, sin saltos extraños.
- **Feedback**: validación inmediata y contextual.
- **Accesibilidad**: navegación por teclado, buen contraste y compatibilidad con lectores.

### 11.2 Estructuras comunes

- **Una sola columna**: ideal para móvil y formularios breves.
- **Formulario por pasos (wizard)**: útil para procesos largos.
- **Campos dependientes**: solo aparecen si son relevantes.
- **Bloques temáticos**: organización por secciones.
- **Autocompletado**: acelera la entrada y reduce errores.

### 11.3 Tipos de campos

- **Texto**: *placeholder* + label y validación mientras se escribe.
- **Contraseña**: visibilidad temporal, barra de fortaleza y sugerencias.
- **Checkbox/radio**: uso según la relación entre opciones.
- **Dropdowns**: búsqueda interna y virtualización para muchos ítems.
- **Fechas/archivos**: selectores accesibles, vista previa y errores bien gestionados.

### 11.4 Feedback y validación

- **Inline**: mensajes junto al campo, con color + icono.
- **Global**: resumen de errores antes de enviar.
- **Colores**: rojo (`#DC3545`), verde (`#28A745`) y amarillo (`#FFC107`).
- **Iconografía**: ✅ éxito, ❌ error, ⚠ advertencia.

### 11.5 Microinteracciones útiles

- Botón que cambia a «Enviando…» + animaciones.
- Errores con sacudida, *fade-in* o escalado.
- Progreso de pasos visible y animado.
- *Skeletons* al cargar campos dependientes.

### 11.6 Diseño mobile-first

- Una sola columna y *padding* generoso (24 px mínimo).
- Inputs y botones grandes: mínimo 48×48 px.
- Teclado adaptado con `type="email"`, `tel`, `date`…
- Evitar el zoom y hacer scroll automático al enfocar.

### 11.7 Formularios accesibles

- Etiquetas permanentes y asociadas con `<label for="...">`.
- Uso de ARIA: `aria-required`, `aria-invalid`, `aria-describedby`.
- Tabulación lógica con `tabindex`.
- Pruebas con NVDA, VoiceOver y solo con teclado.

### 11.8 Nomenclatura universal para componentes

- **Prefijos**: `btn_`, `txt_`, `lbl_`, `chk_`, `swt_`, `ico_`, `msg_`.
- **Formato**: `prefijo_nombre_estado`. Ejemplos: `btn_submit_disabled`, `txt_password_error`, `ico_check_active`.
- **Estilo**: `snake_case` para máxima compatibilidad.
- **Sufijos comunes**: `_disabled`, `_error`, `_hover`, `_active`, `_small`.

> [!tip] Consejo
> Esta convención es compatible con HTML, React, Vue, Flutter y proyectos nativos.

### 11.9 Checklist de evaluación

Marca ✔️ si está implementado correctamente o ❌ si falta o es mejorable.

**Estructura y flujo**

| Aspecto | Explicación |
| --- | --- |
| **Flujo lógico del formulario** | El orden sigue una secuencia natural (ej.: nombre → email → contraseña). |
| **Diseño en una sola columna** | Se usa una columna vertical, sobre todo en pantallas pequeñas. |
| **Secciones bien agrupadas** | Los campos se organizan en bloques temáticos claros (datos personales, dirección…). |
| **Formulario dividido en pasos si es largo** | Se emplea un wizard para no mostrar demasiados campos de golpe. |

**Tipos de campos y diseño**

| Aspecto | Explicación |
| --- | --- |
| **Campos con etiquetas visibles y claras** | No se depende del *placeholder* como etiqueta; la descripción está siempre visible. |
| **Inputs adaptados al tipo de dato** | Teclado numérico para `tel`, selector de fecha para `date`, etc. |
| **Uso correcto de checkboxes y radios** | *Checkboxes* para selección múltiple y *radios* para una única opción. |
| **Campos dependientes bien implementados** | Se muestran solo cuando la opción anterior lo requiere (ej.: provincias tras país). |

**Feedback y validación**

| Aspecto | Explicación |
| --- | --- |
| **Validación en tiempo real o al salir del campo** | Errores como email inválido se muestran sin enviar el formulario. |
| **Mensajes de error claros y específicos** | En vez de «Campo inválido», se usa «Introduce un email con @». |
| **Resumen de errores al final** | Se muestra una alerta general si hay errores antes de enviar. |
| **Indicadores visuales (color + iconos)** | Se usan colores (rojo/verde) y símbolos (❌/✅) para validar campos. |

**Accesibilidad**

| Aspecto | Explicación |
| --- | --- |
| **Etiquetas semánticas (`<label for="...">`)** | Cada input tiene una etiqueta asociada correctamente. |
| **Uso de atributos ARIA donde es necesario** | `aria-describedby`, `aria-invalid`… para accesibilidad adicional. |
| **Contraste de color suficiente** | El texto es legible sobre el fondo (mínimo 4.5:1). |
| **Navegación por teclado completa** | Todos los campos y botones se recorren con `Tab` y `Enter`. |

**Mobile-first**

| Aspecto | Explicación |
| --- | --- |
| **Inputs grandes y táctiles** | Altura mínima de 48 px, *padding* generoso y fácil de tocar. |
| **Formulario usable sin hacer zoom** | No hay elementos que requieran ampliar o desplazar horizontalmente. |
| **Scroll automático al enfocar** | El campo enfocado no queda oculto bajo el teclado virtual. |

**Nomenclatura UI**

| Aspecto | Explicación |
| --- | --- |
| **Prefijos claros según tipo** | Ej.: `btn_` para botones, `txt_` para texto, `chk_` para checkbox… |
| **snake_case en identificadores** | Los nombres usan guiones bajos y son legibles. |
| **Modificadores coherentes** | Ej.: `_error`, `_disabled`, `_active`, etc. |

> [!tip] Consejo final
> Si encuentras más de 5 aspectos sin marcar, es recomendable revisar el formulario antes de publicarlo.
