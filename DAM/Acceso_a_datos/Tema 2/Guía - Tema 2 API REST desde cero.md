---
asignatura: AD
tema: 2
tipo: guia
estado: completo
fecha: 2026-11-25
tags:
  - DAM/guia
  - DAM/acceso-a-datos/api-rest
  - DAM/acceso-a-datos/spring-boot
---

# Guía · Tema 2 · API REST con Spring Boot desde cero

> [!info] Asignatura
> [[DAM/Acceso_a_datos/Indice|Acceso a Datos]] · Tema 2 · Guía de todo el tema, desde cero
> **Apuntes:** [[02 - API Rest con Spring Boot]]
> **Boletines:** [[02.1 - Ejercicios 2 Conceptos previos|02.1]] · [[02.2 - Ejercicios 2 Primeros controladores|02.2]] · [[02.3 - Ejercicios 2 CRUD en memoria|02.3]] · [[02.4 - Ejercicios 2 Validación y errores|02.4]] · [[02.5 - Ejercicios 2 Probar la API|02.5]] · [[02.6 - Ejercicios 2 Proyecto final del tema|02.6]]
> **Proyecto para seguirla:** `/home/dublem/Documentos/Programas_clase/Acceso a datos/MadridMeridaDaniel/Tema2ApiRestConSpringBoot` (un paquete por boletín)

> [!tip] Cómo usar esta guía
> - Está pensada para leerla **en orden**: cada parte se apoya en la anterior y no da nada por sabido.
> - Todas las partes siguen el mismo esquema: **📍 dónde estamos** en el mapa → **qué es** → **🧠 en la biblioteca** (la analogía) → **el código** → **línea a línea** → **✅ compruébalo** → **🔗 fuente**.
> - El código es el **real** de tus proyectos, copiado tal cual. Al lado de cada parte se indica en qué paquete del proyecto `MadridMeridaDaniel` lo tienes funcionando, para que lo abras y lo ejecutes.
> - Solo se usa lo que está en los apuntes y en los boletines del tema.

---

## Índice

- [[#Parte 0 · El mapa general y la analogía]]
- [[#Parte 1 · Lo que hay que saber antes de programar]]
	- [[#1.1 Cliente, servidor y HTTP]]
	- [[#1.2 URI y URL]]
	- [[#1.3 JSON]]
	- [[#1.4 REST - las reglas para diseñar las URLs]]
	- [[#1.5 Los códigos de estado]]
- [[#Parte 2 · Spring Boot - crear y arrancar el proyecto]]
	- [[#2.1 Qué es Spring Boot]]
	- [[#2.2 Crear el proyecto]]
	- [[#2.3 Qué hay dentro del proyecto]]
	- [[#2.4 Arrancar y parar]]
- [[#Parte 3 · El primer controlador]]
	- [[#3.1 Un controlador que devuelve texto]]
	- [[#3.2 Devolver objetos - los record y el JSON]]
- [[#Parte 4 · Las capas y la inyección de dependencias]]
	- [[#4.1 Las tres capas]]
	- [[#4.2 Inyección de dependencias]]
- [[#Parte 5 · El CRUD de libros, archivo a archivo]]
	- [[#5.1 El modelo - Book]]
	- [[#5.2 El DTO - BookRequest]]
	- [[#5.3 El repositorio - BookRepository]]
	- [[#5.4 La excepción - BookNotFoundException]]
	- [[#5.5 El servicio - BookService]]
	- [[#5.6 El controlador - BookController]]
- [[#Parte 6 · Validar los datos]]
- [[#Parte 7 · Gestionar los errores]]
- [[#Parte 8 · Probar la API]]
	- [[#8.1 Bruno]]
	- [[#8.2 Quién responde a cada error]]
	- [[#8.3 Idempotencia]]
- [[#Parte 9 · Todo junto - socios y préstamos]]
- [[#Parte 10 · Errores frecuentes]]
- [[#Chuleta final]]
- [[#Esquema]]
- [[#Relaciones]]
- [[#Para repasar]]

---

## Parte 0 · El mapa general y la analogía

Antes de nada, el dibujo completo. Todo el tema consiste en programar **la caja del medio**:

```text
 Cliente (Bruno, el navegador, una app móvil…)
          │   petición HTTP (+ JSON)
          ▼
 ┌──────────────────────────────────────────────┐
 │  API REST hecha con Spring Boot              │
 │                                              │
 │   Controller  →  Service  →  Repository      │
 │   (HTTP)         (reglas)    (datos)         │
 └──────────────────────────────────────────────┘
          │
          ▼
 Datos: en este tema, un Map en memoria
 (en los temas siguientes, una base de datos)
```

> [!note] 🧠 La analogía de toda la guía: la biblioteca del instituto
> Usaremos **una sola** analogía de principio a fin. Como la aplicación es justo una biblioteca (`library`), es fácil:
>
> | En la API | En la biblioteca |
> | --- | --- |
> | **Cliente** (Bruno, el navegador) | El **alumno** que va a pedir algo |
> | **Petición HTTP** | Lo que el alumno pide en la **ventanilla**: qué quiere hacer y con qué libro |
> | **JSON** | El **idioma común** en el que se escriben los papeles |
> | **Controller** | La **ventanilla**: atiende al alumno, recoge su papel y le da la respuesta. No decide nada. |
> | **Service** | El **bibliotecario** de dentro: conoce las **normas** («no se presta un libro que ya está prestado») y decide. |
> | **Repository** | El **almacén** con las estanterías: guarda y saca los libros. Es el único que sabe dónde está cada uno. |
> | **Model** (`Book`) | La **ficha** de un libro tal como está archivada en el almacén (con su número). |
> | **DTO** (`BookRequest`) | El **impreso** que rellena el alumno para dar de alta un libro (sin número: el número lo pone la biblioteca). |
> | **Validación** | Revisar el impreso **en la ventanilla** antes de pasarlo: si falta el título, se devuelve sin molestar al bibliotecario. |
> | **Excepción** | El bibliotecario dice «**este libro no existe**» y para todo. |
> | **Manejador de errores** | La **oficina de atención** que convierte cada problema en una respuesta clara y siempre con el mismo formato. |
> | **Spring** | El **director**: contrata a todos al abrir, coloca a cada uno en su puesto y le da a cada empleado el compañero que necesita. |
> | **Código de estado** | El **sello** que se pone en la respuesta: ✅ hecho, 🆕 creado, ❌ no existe, ⚠️ impreso mal rellenado… |

> [!tip] Idea clave del módulo
> En los temas siguientes **solo cambiará el almacén** (`Repository`): de un `Map` en memoria a una base de datos. La ventanilla y el bibliotecario seguirán igual. Por eso se separa en capas.

> [!example]- 🔗 Fuente
> [[02 - API Rest con Spring Boot#1. Introducción|1. Introducción]] · [[02 - API Rest con Spring Boot#5.1 Las capas|5.1 Las capas]]

---

## Parte 1 · Lo que hay que saber antes de programar

> [!abstract] 📍 Dónde estamos
> Todavía no hay código. Aquí se aprende **cómo hablan** el cliente y la API, es decir, las flechas del mapa. Boletín: [[02.1 - Ejercicios 2 Conceptos previos]].

### 1.1 Cliente, servidor y HTTP

**Qué es.** El **cliente** envía una **petición** (*request*) y el **servidor** devuelve una **respuesta** (*response*). Las dos viajan con el protocolo **HTTP**.

Una **petición** tiene cuatro partes:

| Parte | Qué es | Ejemplo |
| --- | --- | --- |
| **Método** (verbo) | Qué se quiere hacer | `GET`, `POST`, `PUT`, `DELETE` |
| **URL** | Sobre qué recurso | `http://localhost:8080/api/books/3` |
| **Cabeceras** (*headers*) | Información extra | `Content-Type: application/json` |
| **Cuerpo** (*body*) | Datos que se envían (opcional) | El libro que se quiere crear, en JSON |

Una **respuesta** tiene tres: **código de estado**, **cabeceras** y **cuerpo** (opcional).

> [!note] 🧠 En la biblioteca
> El método es **qué** pides en la ventanilla («quiero consultar», «quiero dar de alta»). La URL es **de qué libro** hablas. Las cabeceras son las indicaciones del sobre («va en español»). El cuerpo es el impreso que entregas. La respuesta vuelve con un **sello** (el código) y, a veces, con un papel (el cuerpo).

### 1.2 URI y URL

- **URI**: cualquier cadena que **identifica** un recurso. Solo dice *qué* es.
- **URL**: un tipo de URI que, además, dice **dónde está y cómo llegar** (protocolo `http`, servidor, puerto…).

Todas las URL son URI, pero no todas las URI son URL.

### 1.3 JSON

**JSON** es el formato en el que viajan los datos. Ya lo usaste en el Tema 1 con Jackson. Un libro:

```json
{ "id": 1, "title": "El Quijote", "author": "Miguel de Cervantes", "year": 1605 }
```

Una lista de libros es un **array** `[ … ]`. Spring convierte solo **objeto Java → JSON** (serializar) y **JSON → objeto Java** (deserializar): tú siempre trabajas con objetos Java.

### 1.4 REST - las reglas para diseñar las URLs

**REST** es un estilo para diseñar APIs. Sus reglas:

1. **Todo es un recurso** (un libro, un socio, un préstamo) y cada uno tiene su URL.
2. Las URLs usan **sustantivos en plural**, nunca verbos: `/api/books`, no `/api/getBooks`. La acción la dice **el método**.
3. **Minúsculas**, y con guiones si hay varias palabras: `/api/loan-requests`.
4. Cada método se usa **para lo que significa**.
5. **Sin estado** (*stateless*): cada petición lleva todo lo necesario; el servidor no se acuerda de las anteriores.
6. El resultado se indica con el **código de estado**.

El diseño del recurso `books`, que es el corazón del tema:

| Método | URL | Acción | Éxito |
| --- | --- | --- | --- |
| `GET` | `/api/books` | Listar todos | `200 OK` |
| `GET` | `/api/books/{id}` | Obtener uno | `200 OK` |
| `POST` | `/api/books` | Crear | `201 Created` |
| `PUT` | `/api/books/{id}` | Modificar entero | `200 OK` |
| `PATCH` | `/api/books/{id}` | Modificar una parte | `200 OK` |
| `DELETE` | `/api/books/{id}` | Borrar | `204 No Content` |

`{id}` es un **hueco**: en la petición real se pone el número (`/api/books/3`), sin llaves. Fíjate en que **la URL se repite** y lo que cambia es el método. Estas operaciones se llaman **CRUD** (*Create, Read, Update, Delete*).

> [!warning] Trampa típica
> `POST /api/books/delete/3` **no** es REST: lleva un verbo en la URL. Lo correcto es `DELETE /api/books/3`.

### 1.5 Los códigos de estado

Se agrupan por centenas: **2xx** = bien · **4xx** = el cliente ha hecho algo mal · **5xx** = ha fallado el servidor.

| Código | Sello en la biblioteca | Cuándo |
| --- | --- | --- |
| `200 OK` | ✅ Hecho | Consultas y modificaciones correctas |
| `201 Created` | 🆕 Dado de alta | Tras un `POST` correcto |
| `204 No Content` | ✅ Hecho, no hay papel que darte | Tras un `DELETE` correcto |
| `400 Bad Request` | ⚠️ Impreso mal rellenado | Datos de entrada inválidos |
| `404 Not Found` | ❌ Ese libro no existe | Se pide un recurso que no está |
| `409 Conflict` | 🚫 Choca con las normas | Por ejemplo, un correo repetido |
| `500 Internal Server Error` | 🔥 Se ha roto algo dentro | Fallo inesperado en **nuestro** código |

> [!question] ✅ Compruébalo
> Pides `GET /api/books?author=Pepe` y no hay ningún libro de Pepe. ¿`404` o `200`?

> [!success]- Respuesta
> `200 OK` con `[]`. La **colección** `/api/books` existe; simplemente el filtro no encuentra nada. El `404` es para cuando pides **un recurso concreto** que no existe (`GET /api/books/99`).

> [!example]- 🔗 Fuente
> [[02 - API Rest con Spring Boot#2.1 Definición URI y URL|2.1 URI y URL]] · [[02 - API Rest con Spring Boot#2.2 Arquitectura cliente-servidor y HTTP|2.2 HTTP]] · [[02 - API Rest con Spring Boot#2.3 JSON|2.3 JSON]] · [[02 - API Rest con Spring Boot#2.4 Principios de REST|2.4 Principios de REST]] · [[01 - Ficheros#11.2 Ficheros JSON|Tema 1 → 11.2 Ficheros JSON]] · Boletín [[02.1 - Ejercicios 2 Conceptos previos]]

---

## Parte 2 · Spring Boot - crear y arrancar el proyecto

> [!abstract] 📍 Dónde estamos
> Vamos a construir **el edificio vacío** de la biblioteca: el proyecto, sin ninguna ventanilla todavía.

### 2.1 Qué es Spring Boot

- **Spring** es un conjunto de librerías de Java. Su idea central es la **inversión de control**: tú no creas los objetos con `new`, **los crea Spring** y se los da a quien los necesita.
- **Spring Boot** hace Spring fácil: se **configura solo** (*autoconfiguración*) y trae **un servidor web dentro** (Tomcat). La aplicación se arranca como un programa Java normal, sin instalar ningún servidor.

> [!note] 🧠 En la biblioteca
> Spring es el **director**. Tú solo describes los puestos de trabajo (las clases). Él contrata a los empleados al abrir, los coloca y les presenta a sus compañeros. Spring **Boot** es un director que, además, trae el edificio montado (Tomcat) y las luces ya encendidas (autoconfiguración).

### 2.2 Crear el proyecto

Se usa **Spring Initializr**: la web `https://start.spring.io` o, en IntelliJ, *File → New → Project → Spring Boot*.

| Campo | Valor | Por qué |
| --- | --- | --- |
| Name / Artifact | `library` | El nombre del proyecto |
| Language | Java | |
| Type | Maven | La herramienta que descarga las librerías y compila |
| Group | `com.example` | Quién lo hace: un dominio escrito al revés |
| Packaging | Jar | |
| Java | 25 | |
| Configuration | Properties | `application.properties` |

**Dependencias:** **Spring Web** (para la API, trae Tomcat y el JSON) y **Validation** (para validar datos).

Del *Group* y el *Artifact* sale el **paquete** de Java: `com.example.library`.

### 2.3 Qué hay dentro del proyecto

```text
library/
├── pom.xml                          ← Maven: versión de Spring Boot y dependencias
└── src/
    ├── main/
    │   ├── java/com/example/library/
    │   │   └── LibraryApplication.java   ← la clase que arranca todo
    │   └── resources/
    │       └── application.properties    ← configuración (puerto…)
    └── test/                             ← pruebas automáticas
```

La clase principal:

```java
package com.example.library;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class LibraryApplication {

    public static void main(String[] args) {
        SpringApplication.run(LibraryApplication.class, args);
    }
}
```

**Línea a línea:**

1. `@SpringBootApplication` hace dos cosas: enciende la **autoconfiguración** y le dice a Spring que **busque tus clases en este paquete y en todos sus subpaquetes**.
2. `SpringApplication.run(...)` arranca Spring y el servidor Tomcat.

> [!warning] Trampa típica
> Una clase **fuera** de `com.example.library` (o de sus subpaquetes) **no la encuentra nadie**: su controlador da `404` en todas sus URLs. En la biblioteca: un empleado que se ha quedado fuera del edificio.
>
> Esto es justo lo que se aprovecha en el proyecto `MadridMeridaDaniel`: cada boletín tiene su propia clase `@SpringBootApplication` en su paquete, y así **cada una solo ve sus clases**.

### 2.4 Arrancar y parar

- **IntelliJ:** botón ▶ *Run* en la clase `LibraryApplication`.
- **Terminal**, desde la carpeta del `pom.xml`: `./mvnw spring-boot:run` (`mvnw` es el *wrapper*: descarga Maven solo, no hay que instalarlo). Si sale `Permission denied`: `chmod +x mvnw`.

Si todo va bien, la consola dice `Tomcat started on port 8080`. El puerto se cambia en `application.properties` con `server.port=8080`. Se para con *Stop* o `Ctrl+C`.

> [!question] ✅ Compruébalo
> Arrancas la aplicación y sale `Port 8080 was already in use`. ¿Qué pasa?

> [!success]- Respuesta
> Ya hay **otra** aplicación (casi siempre tu misma API, arrancada antes) ocupando el puerto 8080. Párala o cambia `server.port`. Solo puede haber un edificio en cada dirección.

> [!example]- 🔗 Fuente
> [[02 - API Rest con Spring Boot#3.1 ¿Qué es Spring Boot?|3.1 ¿Qué es Spring Boot?]] · [[02 - API Rest con Spring Boot#3.2 Crear el proyecto|3.2 Crear el proyecto]] · [[02 - API Rest con Spring Boot#3.3 Estructura del proyecto|3.3 Estructura]] · [[02 - API Rest con Spring Boot#3.4 Ejecutar la aplicación|3.4 Ejecutar]]

---

## Parte 3 · El primer controlador

> [!abstract] 📍 Dónde estamos
> Abrimos **la primera ventanilla**: un `Controller`, todavía sin bibliotecario ni almacén detrás. Boletín: [[02.2 - Ejercicios 2 Primeros controladores]] · paquete `primerosControladores`.

### 3.1 Un controlador que devuelve texto

**Qué es.** Un **controlador** es una clase que **recibe peticiones HTTP y devuelve respuestas**. Se marca con `@RestController`, y cada método se asocia a un verbo y una URL con `@GetMapping`, `@PostMapping`, `@PutMapping`, `@PatchMapping` o `@DeleteMapping`.

> [!note] 🧠 En la biblioteca
> Es una **ventanilla con un cartel**: «aquí se atienden las consultas (`GET`) de `/hello`».

```java
package com.example.library.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/hello")
    public String hello() {
        return "Hola desde Spring Boot";
    }
}
```

**Línea a línea:**

1. `@RestController`: «esta clase es una ventanilla, y lo que devuelvan sus métodos va **directamente** en el cuerpo de la respuesta».
2. `@GetMapping("/hello")`: este método atiende `GET http://localhost:8080/hello`.
3. Lo que hace `return` es lo que recibe el cliente. Ábrelo en el navegador y verás el texto.

### 3.2 Devolver objetos - los record y el JSON

Lo normal es devolver **objetos**, y Spring los convierte solo a JSON. Para los datos se usan **`record`**:

```java
package com.example.library.model;

public record Book(Long id, String title, String author, int year) {
}
```

Un `record` es una clase pensada **solo para guardar datos**. Con esa línea Java ya genera:

- el **constructor** con los 4 datos;
- los **métodos para leerlos**: `title()`, `author()`… (ojo: **sin** `get`);
- `equals`, `hashCode` y `toString`.

Además, sus atributos **no se pueden cambiar** (son inmutables). Si quieres «cambiar» un libro, creas otro.

```java
package com.example.library.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.library.model.Book;

@RestController
public class TestBookController {

    @GetMapping("/test/books")
    public List<Book> books() {
        return List.of(
                new Book(1L, "El Quijote", "Miguel de Cervantes", 1605),
                new Book(2L, "La Regenta", "Leopoldo Alas Clarín", 1885));
    }
}
```

`GET /test/books` devuelve `[{"id":1,"title":"El Quijote",…},{"id":2,…}]`. Nadie ha escrito JSON: **Spring ha traducido** la `List<Book>`.

Un `record` puede llevar **otros objetos dentro** (objetos anidados), y el JSON sale anidado igual. Es el `LoanSummary` del boletín 02.2:

```java
package com.example.library.model;

// Resumen de préstamo: contiene el socio y el libro completos (objetos anidados)
public record LoanSummary(Long id, Member member, Book book, String loanDate) {
}
```

> [!question] ✅ Compruébalo
> Tienes `Book book = new Book(1L, "El Quijote", "Cervantes", 1605);`. ¿Cómo sacas el título: `book.getTitle()` o `book.title()`?

> [!success]- Respuesta
> `book.title()`. Los `record` generan los métodos con el **mismo nombre del campo**, sin `get`.

> [!example]- 🔗 Fuente
> [[02 - API Rest con Spring Boot#4.1 @RestController y @GetMapping|4.1 @RestController y @GetMapping]] · [[02 - API Rest con Spring Boot#4.2 Devolver objetos|4.2 Devolver objetos]] · Boletín [[02.2 - Ejercicios 2 Primeros controladores]]

---

## Parte 4 · Las capas y la inyección de dependencias

> [!abstract] 📍 Dónde estamos
> Antes de construir el CRUD, se decide **cómo se reparte el trabajo** dentro de la biblioteca: quién atiende, quién decide y quién guarda.

### 4.1 Las tres capas

Meterlo todo en el controlador funciona con un ejemplo pequeño, pero luego es imposible de mantener. Por eso cada capa tiene **una única tarea**:

| Capa | Paquete | Anotación | Qué hace | 🧠 En la biblioteca |
| --- | --- | --- | --- | --- |
| **Controller** | `controller` | `@RestController` | Recibe la petición HTTP y devuelve la respuesta. **Sin lógica de negocio.** | La ventanilla |
| **Service** | `service` | `@Service` | Las reglas de la aplicación | El bibliotecario |
| **Repository** | `repository` | `@Repository` | Guarda y saca los datos. **El único** que sabe dónde están. | El almacén |

Además hay tres paquetes de apoyo: `model` (las fichas: `Book`), `dto` (los impresos: `BookRequest`) y `exception` (los avisos de problema: `BookNotFoundException`).

```text
com.example.library
├── LibraryApplication.java
├── controller/   → BookController, GlobalExceptionHandler
├── service/      → BookService
├── repository/   → BookRepository
├── model/        → Book
├── dto/          → BookRequest
└── exception/    → BookNotFoundException
```

Una petición siempre baja y sube por el mismo camino: **Controller → Service → Repository** y vuelta.

### 4.2 Inyección de dependencias

**Qué es.** El controlador necesita un servicio, y el servicio un repositorio. En vez de crearlos tú con `new`, **se los pides a Spring**: eso es la **inyección de dependencias**.

1. Marcas las clases que Spring debe crear: `@Component` o sus variantes `@Service`, `@Repository` y `@RestController`. A esos objetos se les llama **beans**.
2. Al arrancar, Spring recorre el paquete de `@SpringBootApplication`, crea **un único objeto** de cada clase marcada (*singleton*) y lo guarda.
3. Cuando una clase pide otra **como parámetro del constructor**, Spring se la da.

```java
@Service
public class BookService {

    private final BookRepository bookRepository;

    // Spring detecta que necesita un BookRepository y se lo inyecta
    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }
}
```

> [!note] 🧠 En la biblioteca
> El bibliotecario dice en su contrato (el constructor): «para trabajar necesito acceso al almacén». El director (Spring), al abrir por la mañana, le entrega **el** almacén. Solo hay uno, y es el mismo para todos los que lo pidan.

> [!tip] Por qué por constructor
> Es la forma recomendada: el atributo puede ser `final`, la clase nunca queda a medias y se prueba fácilmente.

> [!warning] Trampa típica
> Si la clase que pides **no tiene** `@Service`, `@Repository` o `@Component`, Spring no la conoce y la aplicación no arranca: `No qualifying bean of type ...`. Es como pedir un empleado que el director nunca contrató.

> [!question] ✅ Compruébalo
> ¿En qué capa pondrías la regla «no se puede prestar un libro que ya está prestado»?

> [!success]- Respuesta
> En el **servicio**. Es una norma de la biblioteca (lógica de negocio). El controlador solo atiende y el repositorio solo guarda.

> [!example]- 🔗 Fuente
> [[02 - API Rest con Spring Boot#5.1 Las capas|5.1 Las capas]] · [[02 - API Rest con Spring Boot#5.2 Inyección de dependencias|5.2 Inyección de dependencias]] · Boletín [[02.3 - Ejercicios 2 CRUD en memoria]] (ejercicio 1, tabla de capas)

---

## Parte 5 · El CRUD de libros, archivo a archivo

> [!abstract] 📍 Dónde estamos
> Montamos la biblioteca entera para el recurso `Book`: ficha, impreso, almacén, bibliotecario y ventanilla. Boletín: [[02.3 - Ejercicios 2 CRUD en memoria]] · paquete `crudEnMemoria`.
>
> Orden de construcción: **de abajo arriba**, porque cada archivo usa al anterior: `Book` → `BookRequest` → `BookRepository` → `BookNotFoundException` → `BookService` → `BookController`.

### 5.1 El modelo - Book

**Qué es.** El libro **tal como lo guarda la aplicación**, con su `id`. Ya lo viste en la Parte 3:

```java
package com.example.library.model;

public record Book(Long id, String title, String author, int year) {
}
```

> [!note] 🧠 En la biblioteca
> La **ficha archivada** en el almacén, con su número de registro.

### 5.2 El DTO - BookRequest

**Qué es.** Un **DTO** (*Data Transfer Object*) define **qué datos entran o salen por la API**. Para crear un libro, el cliente **no** debe mandar el `id`: lo pone el servidor. Por eso el dato de entrada es otro `record`, sin `id`:

```java
package com.example.library.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record BookRequest(
        @NotBlank(message = "El título es obligatorio")
        String title,
        @NotBlank(message = "El autor es obligatorio")
        String author,
        @NotNull(message = "El año es obligatorio")
        @Min(value = 1000, message = "El año no puede ser anterior a 1000")
        @Max(value = 2100, message = "El año no puede ser posterior a 2100")
        Integer year
) {
}
```

Las anotaciones (`@NotBlank`…) son las reglas de validación: se explican en la [[#Parte 6 · Validar los datos|Parte 6]]. Por ahora quédate con que `BookRequest` no tiene `id`.

> [!note] 🧠 En la biblioteca
> El **impreso de alta**: el alumno escribe título, autor y año. El número de registro lo pone la biblioteca después.

> [!tip] Por qué separar modelo y DTO
> Así no se aceptan ni se envían campos que no deben tocarse (un `id`, una contraseña…), y cada uno puede cambiar sin romper el otro.

### 5.3 El repositorio - BookRepository

**Qué es.** El **almacén**. Simula una base de datos con un `Map` en memoria.

```java
package com.example.library.repository;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.stereotype.Repository;

import com.example.library.model.Book;

@Repository
public class BookRepository {

    private final Map<Long, Book> books = new ConcurrentHashMap<>();
    private final AtomicLong sequence = new AtomicLong();

    public List<Book> findAll() {
        return books.values().stream()
                .sorted(Comparator.comparing(Book::id))
                .toList();
    }

    /* Retorna un Optional que contiene el libro.
     * Si el libro fuera null, retornaría un Optional vacío.
     */
    public Optional<Book> findById(Long id) {
        return Optional.ofNullable(books.get(id));
    }

    public boolean existsById(Long id) {
        return books.containsKey(id);
    }

    // Número de libros guardados
    public long count() {
        return books.size();
    }

    /* Si el libro no tiene id, se le asigna uno nuevo (alta).
     * Si ya lo tiene, se sustituye el existente (modificación).
     */
    public Book save(Book book) {
        Long id = book.id() != null ? book.id() : sequence.incrementAndGet();
        Book saved = new Book(id, book.title(), book.author(), book.year());
        books.put(id, saved);
        return saved;
    }

    public void deleteById(Long id) {
        books.remove(id);
    }
}
```

**Línea a línea:**

1. `Map<Long, Book> books`: las **estanterías**. La clave es el `id` y el valor, el libro.
2. `ConcurrentHashMap` y `AtomicLong` en vez de `HashMap` y `long`: el servidor atiende **varias peticiones a la vez** (en hilos distintos) y estas dos clases son seguras en esa situación.
3. `sequence`: el **contador de números de registro**. `incrementAndGet()` suma 1 y devuelve el nuevo valor: 1, 2, 3…
4. `findAll()`: todos los libros, **ordenados por `id`** (un `Map` no guarda orden).
5. `findById()` devuelve un **`Optional<Book>`**: una caja que puede tener un libro o estar vacía. Obliga a quien lo usa a pensar en el caso «no existe», en vez de devolver `null`.
6. `save()` sirve para **dos cosas**: si el libro llega **sin `id`**, es un alta y se le da un número nuevo; si llega **con `id`**, se pone encima del que había (modificación).
7. `deleteById()`: lo quita de la estantería.

> [!tip] Los nombres no son casualidad
> `findAll`, `findById`, `existsById`, `save`, `deleteById` son **los mismos nombres que usa Spring Data** en los temas siguientes. Cuando llegue la base de datos, el servicio casi no cambiará.

> [!warning] Los datos viven en memoria
> Al parar la aplicación, el `Map` se borra y el contador vuelve a 0. Es normal en este tema.

### 5.4 La excepción - BookNotFoundException

**Qué es.** Un aviso propio para decir «ese libro no existe». Hereda de `RuntimeException`, así que no hay que declararla con `throws`.

```java
package com.example.library.exception;

public class BookNotFoundException extends RuntimeException {

    public BookNotFoundException(Long id) {
        super(String.format("No existe ningún libro con id %d", id));
    }
}
```

`super(...)` guarda el mensaje, que luego se lee con `getMessage()`.

> [!note] 🧠 En la biblioteca
> El bibliotecario levanta la mano y dice: «**el libro 99 no existe**». Quién se lo cuenta al alumno, y cómo, se decide en la [[#Parte 7 · Gestionar los errores|Parte 7]].

### 5.5 El servicio - BookService

**Qué es.** El **bibliotecario**: usa el almacén y aplica las reglas.

```java
package com.example.library.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.library.dto.BookRequest;
import com.example.library.exception.BookNotFoundException;
import com.example.library.model.Book;
import com.example.library.repository.BookRepository;

@Service
public class BookService {

    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    /* Los dos filtros son opcionales: solo se aplica el que tiene valor.
     * Si no llega ninguno, se devuelven todos los libros.
     */
    public List<Book> findAll(String author, Integer year) {
        return bookRepository.findAll().stream()
                .filter(book -> author == null || book.author().equalsIgnoreCase(author))
                .filter(book -> year == null || book.year() == year)
                .toList();
    }

    public long count() {
        return bookRepository.count();
    }

    // Libros cuyo título contiene el texto, sin distinguir mayúsculas de minúsculas
    public List<Book> searchByTitle(String title) {
        String text = title.toLowerCase();
        return bookRepository.findAll().stream()
                .filter(book -> book.title().toLowerCase().contains(text))
                .toList();
    }

    /* Si el Optional devuelto por el repositorio contiene un libro,
     * lo retorna. Si no, se lanza la excepción.
     */
    public Book findById(Long id) {
        return bookRepository.findById(id)
                .orElseThrow(() -> new BookNotFoundException(id));
    }

    public Book create(BookRequest request) {
        Book book = new Book(null, request.title(), request.author(), request.year());
        return bookRepository.save(book);
    }

    public Book update(Long id, BookRequest request) {
        if (!bookRepository.existsById(id)) {
            throw new BookNotFoundException(id);
        }
        Book book = new Book(id, request.title(), request.author(), request.year());
        return bookRepository.save(book);
    }

    public void delete(Long id) {
        if (!bookRepository.existsById(id)) {
            throw new BookNotFoundException(id);
        }
        bookRepository.deleteById(id);
    }
}
```

**Línea a línea:**

1. El constructor pide el `BookRepository`: inyección de dependencias ([[#4.2 Inyección de dependencias|Parte 4.2]]).
2. `findAll(author, year)`: los dos filtros son **opcionales**. El truco `author == null || …` significa «si no me dan autor, **deja pasar** todos; si me lo dan, compara». En los apuntes solo había `author`; el filtro por `year` y los métodos `count` y `searchByTitle` son los ejercicios 2–4 del boletín 02.3.
3. `findById`: `orElseThrow` abre la caja `Optional`: si hay libro lo devuelve y, si está vacía, **lanza** `BookNotFoundException`.
4. `create`: convierte el **impreso** (`BookRequest`) en **ficha** (`Book`) con `id` `null`, y el repositorio le pone número.
5. `update`: primero comprueba que existe (si no, excepción). Luego crea una ficha **con el mismo `id`** y `save` la pone encima de la antigua.
6. `delete`: igual, comprueba y borra.

> [!question] ✅ Compruébalo
> En `create`, ¿por qué se pasa `null` como `id`?

> [!success]- Respuesta
> Porque así `save` del repositorio sabe que es un **alta** y le asigna un número nuevo con `sequence.incrementAndGet()`. Si llegara con `id`, lo trataría como una modificación.

### 5.6 El controlador - BookController

**Qué es.** La **ventanilla** de los libros: traduce entre HTTP y el servicio.

| Anotación | Qué hace |
| --- | --- |
| `@RequestMapping("/api/books")` | Prefijo común de todas las URLs de la clase |
| `@GetMapping`, `@PostMapping`, `@PutMapping`, `@DeleteMapping` | Asocian cada método a un verbo |
| `@PathVariable` | Saca un valor **de la propia URL**: el `3` de `/api/books/3` |
| `@RequestParam` | Saca un valor **de detrás de la `?`**: `/api/books?author=…` |
| `@RequestBody` | Convierte el **JSON del cuerpo** en un objeto Java |
| `@Valid` | Pide que se valide ese objeto |
| `@ResponseStatus` | Fija el código de la respuesta |

```java
package com.example.library.controller;

import java.net.URI;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.example.library.dto.BookRequest;
import com.example.library.model.Book;
import com.example.library.service.BookService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    // GET /api/books  ó  GET /api/books?author=Miguel de Cervantes&year=1605
    @GetMapping
    public List<Book> findAll(@RequestParam(required = false) String author,
                              @RequestParam(required = false) Integer year) {
        return bookService.findAll(author, year);
    }

    // GET /api/books/count
    @GetMapping("/count")
    public long count() {
        return bookService.count();
    }

    // GET /api/books/search?title=quijote  (el parámetro title es obligatorio)
    @GetMapping("/search")
    public List<Book> searchByTitle(@RequestParam String title) {
        return bookService.searchByTitle(title);
    }

    // GET /api/books/1
    @GetMapping("/{id}")
    public Book findById(@PathVariable Long id) {
        return bookService.findById(id);
    }

    // POST /api/books
    @PostMapping
    public ResponseEntity<Book> create(@Valid @RequestBody BookRequest request) {
        Book created = bookService.create(request);
        // Cabecera Location con la URL del nuevo recurso: /api/books/{id}
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(created.id())
                .toUri();
        return ResponseEntity.created(location).body(created);
    }

    // PUT /api/books/1
    @PutMapping("/{id}")
    public Book update(@PathVariable Long id, @Valid @RequestBody BookRequest request) {
        return bookService.update(id, request);
    }

    // DELETE /api/books/1
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        bookService.delete(id);
    }
}
```

**Línea a línea, método a método:**

1. **`findAll`**: `@RequestParam(required = false)` = parámetro **opcional**; si no llega, vale `null`. Sin `required = false` sería **obligatorio**, y si falta, Spring responde `400` (es lo que pasa con `title` en `/search`). Devolver un objeto o una lista = **`200 OK`** automático, aunque sea `[]`.
2. **`count` y `searchByTitle`**: dos rutas fijas (`/count`, `/search`). Son los ejercicios 3 y 4 del boletín 02.3.
3. **`findById`**: `@PathVariable Long id` coge el `{id}` de la URL y lo convierte a `Long`. Si el libro no existe, el servicio lanza la excepción.
4. **`create`**, la más larga:
   - `@Valid @RequestBody BookRequest request`: Spring convierte el JSON en `BookRequest` y lo **valida antes** de entrar al método.
   - `bookService.create(request)` devuelve el libro ya con `id`.
   - `ServletUriComponentsBuilder` monta la URL del libro nuevo: coge la URL actual (`http://localhost:8080/api/books`), le añade `/{id}` y pone el número real (`/api/books/1`).
   - `ResponseEntity.created(location).body(created)`: responde **`201 Created`**, con la cabecera **`Location`** y el libro en el cuerpo.
5. **`update`**: `@PathVariable` para el `id` y `@Valid @RequestBody` para los datos nuevos. Devuelve el libro modificado → `200 OK`.
6. **`delete`**: no devuelve nada (`void`), y `@ResponseStatus(HttpStatus.NO_CONTENT)` fija el **`204`**.

> [!note] 🧠 En la biblioteca
> La ventanilla nunca decide: recibe el impreso, se lo pasa al bibliotecario y entrega la respuesta con el **sello** correcto. Cuando da de alta un libro, además dice **en qué estante** ha quedado (la cabecera `Location`).

> [!warning] Trampas típicas
> - `ResponseEntity` solo hace falta cuando quieres un código **distinto de `200`** y cabeceras (en `create`). En el resto, basta con devolver el objeto.
> - Si el nombre de la variable no coincide con el de la URL, hay que decirlo: `@PathVariable("id") Long bookId`.
> - En este punto (paquete `crudEnMemoria`), `GET /api/books/99` da **`500`**, no `404`: la excepción salta, pero **nadie la traduce** todavía. Eso se arregla en la Parte 7.

> [!question] ✅ Compruébalo
> ¿Qué diferencia hay entre `/api/books/3` y `/api/books?author=Cervantes`, y qué anotación usa cada una?

> [!success]- Respuesta
> El `3` forma **parte de la ruta** e identifica un recurso concreto: `@PathVariable`. `author=Cervantes` va **detrás de la `?`** y es un filtro: `@RequestParam`.

> [!example]- 🔗 Fuente
> [[02 - API Rest con Spring Boot#6.1 Modelo y DTO|6.1 Modelo y DTO]] · [[02 - API Rest con Spring Boot#6.2 Repositorio|6.2 Repositorio]] · [[02 - API Rest con Spring Boot#6.3 Servicio|6.3 Servicio]] · [[02 - API Rest con Spring Boot#6.4 Controlador|6.4 Controlador]] · Boletín [[02.3 - Ejercicios 2 CRUD en memoria]] · Excepciones en Java: [[Programación basica/Tema 6/Excepciones|Programación básica → Excepciones]]

---

## Parte 6 · Validar los datos

> [!abstract] 📍 Dónde estamos
> En la **ventanilla**, antes de pasarle nada al bibliotecario. Boletín: [[02.4 - Ejercicios 2 Validación y errores]] (ejercicios 1 y 2) · paquete `validacionYErrores`.

**Qué es.** **Nunca te fíes del cliente**: hay que comprobar los datos antes de usarlos. Spring usa **Bean Validation** (paquete `jakarta.validation`) y funciona en dos pasos:

1. **Se declaran las reglas** con anotaciones sobre los campos del DTO.
2. **Se activan** con `@Valid` en el controlador.

Si los datos no cumplen las reglas, Spring **no llega a ejecutar** el método: lanza `MethodArgumentNotValidException` y responde **`400 Bad Request`**.

| Anotación | Comprueba que… |
| --- | --- |
| `@NotNull` | El valor no es `null` |
| `@NotBlank` | La cadena no es `null`, ni vacía, ni solo espacios |
| `@Size(min, max)` | La longitud está dentro del rango |
| `@Min(valor)` / `@Max(valor)` | El número es ≥ / ≤ que el valor |
| `@Positive` | El número es mayor que cero |
| `@Email` | Tiene formato de correo |
| `@Pattern(regexp)` | Cumple una expresión regular |

> [!note] 🧠 En la biblioteca
> El empleado de la ventanilla revisa el impreso **antes de pasarlo**: si falta el título, te lo devuelve con el sello ⚠️ y el bibliotecario ni se entera. Las anotaciones son las **instrucciones impresas en el propio formulario** («campo obligatorio»), y `@Valid` es la orden de **revisarlo**.

El DTO de socios del boletín 02.4:

```java
package com.example.library.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record MemberRequest(
        @NotBlank(message = "El nombre es obligatorio")
        @Size(min = 2, max = 100, message = "El nombre debe tener entre 2 y 100 caracteres")
        String name,
        @NotBlank(message = "El correo electrónico es obligatorio")
        @Email(message = "El correo electrónico no tiene un formato válido")
        String email,
        // Boolean y no boolean: así, si el cliente no lo envía, vale null y @NotNull lo detecta
        @NotNull(message = "Hay que indicar si el socio está activo")
        Boolean active
) {
}
```

**Línea a línea:**

1. Cada regla lleva su `message`: es el texto que verá el cliente.
2. `name` lleva **dos** reglas: obligatorio y longitud. Un nombre vacío las incumple **las dos**.
3. `email` necesita `@NotBlank` **y** `@Email`, porque `@Email` da por bueno un texto vacío.
4. `active` es **`Boolean`** (objeto) y no `boolean` (primitivo). Un `boolean` nunca es `null`: si el cliente no lo manda vale `false` y `@NotNull` no podría detectarlo. Por lo mismo, en `BookRequest` el año es `Integer` y no `int`.

> [!warning] Trampa típica
> Sin `@Valid` en el controlador, las anotaciones **no hacen nada**. Son instrucciones en el impreso que nadie lee.

> [!question] ✅ Compruébalo
> En `BookRequest`, ¿qué pasaría si `year` fuera `int` y el cliente no lo enviara?

> [!success]- Respuesta
> Valdría `0` y `@NotNull` no saltaría (un `int` nunca es `null`). Saltaría `@Min(1000)`, pero con el mensaje equivocado: «no puede ser anterior a 1000» en vez de «el año es obligatorio».

> [!example]- 🔗 Fuente
> [[02 - API Rest con Spring Boot#7. Validación de datos|7. Validación de datos]] · Boletín [[02.4 - Ejercicios 2 Validación y errores]]

---

## Parte 7 · Gestionar los errores

> [!abstract] 📍 Dónde estamos
> Una pieza nueva **al lado** de los controladores, que recoge las excepciones de todas las capas. Boletín: [[02.4 - Ejercicios 2 Validación y errores]] (ejercicios 3–6) · paquete `validacionYErrores`.

**Qué es.** Cuando el servicio lanza `BookNotFoundException` y nadie hace nada, Spring responde **`500`**. Pero no ha fallado el servidor: es que el libro no existe, que es un **`404`**.

Para traducir excepciones en respuestas **en un solo sitio** se usa una clase con:

- **`@RestControllerAdvice`**: «esta clase vigila las excepciones de **todos** los controladores».
- **`@ExceptionHandler(X.class)`** en cada método: «si salta la excepción `X`, ejecuta este método».
- **`ProblemDetail`**: el formato estándar de error de Spring (RFC 9457), con `title`, `status`, `detail` e `instance`.

> [!note] 🧠 En la biblioteca
> La **oficina de atención**. El bibliotecario solo dice «no existe» y sigue trabajando. La oficina convierte cada problema en una respuesta educada, con el sello correcto y **siempre con el mismo formato**. Así la ventanilla y el bibliotecario no se tienen que preocupar de cómo se comunica el problema.

```java
package com.example.library.controller;

import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.example.library.exception.BookNotFoundException;
import com.example.library.exception.DuplicateEmailException;
import com.example.library.exception.MemberNotFoundException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // 404: el libro no existe
    @ExceptionHandler(BookNotFoundException.class)
    public ProblemDetail handleBookNotFound(BookNotFoundException ex) {
        ProblemDetail problem = ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, ex.getMessage());
        problem.setTitle("Libro no encontrado");
        return problem;
    }

    // 404: el socio no existe
    @ExceptionHandler(MemberNotFoundException.class)
    public ProblemDetail handleMemberNotFound(MemberNotFoundException ex) {
        ProblemDetail problem = ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, ex.getMessage());
        problem.setTitle("Socio no encontrado");
        return problem;
    }

    // 409: ya hay otro socio con ese correo
    @ExceptionHandler(DuplicateEmailException.class)
    public ProblemDetail handleDuplicateEmail(DuplicateEmailException ex) {
        ProblemDetail problem = ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, ex.getMessage());
        problem.setTitle("Correo duplicado");
        return problem;
    }

    // 400: los datos enviados no cumplen las reglas de validación
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ProblemDetail handleValidation(MethodArgumentNotValidException ex) {
        ProblemDetail problem = ProblemDetail.forStatusAndDetail(
                HttpStatus.BAD_REQUEST, "Los datos enviados no son válidos");
        problem.setTitle("Error de validación");
        Map<String, String> errors = new LinkedHashMap<>();
        // merge: si el campo ya tenía un mensaje, se une el nuevo separado por "; "
        ex.getBindingResult().getFieldErrors()
                .forEach(error -> errors.merge(
                        error.getField(),
                        error.getDefaultMessage(),
                        (previous, current) -> previous + "; " + current));
        problem.setProperty("errors", errors);
        return problem;
    }
}
```

**Línea a línea:**

1. **Los tres primeros métodos** siguen el mismo molde: crean un `ProblemDetail` con el código (`NOT_FOUND` = 404, `CONFLICT` = 409) y el mensaje de la excepción (`ex.getMessage()`), le ponen un **título en español** y lo devuelven. Spring lo envía como JSON.
2. **`handleValidation`** recoge el `400` de la [[#Parte 6 · Validar los datos|Parte 6]] y añade un mapa **`errors`** con «campo → mensaje»:
   - `ex.getBindingResult().getFieldErrors()`: la lista de reglas que han fallado.
   - En los apuntes se usaba `errors.put(...)`, pero si un campo incumple **dos** reglas (un nombre vacío), el segundo `put` **pisa** al primero.
   - Con **`merge`** (ejercicio 4 del 02.4), si el campo ya tenía mensaje, se **unen** con `"; "`.
3. `LinkedHashMap` en vez de `HashMap`: guarda los campos en el orden en que se añaden.

Respuesta real a `GET /api/books/99`:

```json
{ "detail": "No existe ningún libro con id 99", "instance": "/api/books/99", "status": 404, "title": "Libro no encontrado" }
```

Respuesta real a un socio con `name` vacío y `email` `pepe.com`:

```json
{ "detail": "Los datos enviados no son válidos", "instance": "/api/members", "status": 400, "title": "Error de validación",
  "errors": { "name": "El nombre es obligatorio; El nombre debe tener entre 2 y 100 caracteres",
              "email": "El correo electrónico no tiene un formato válido" } }
```

**El `409` del correo repetido** se comprueba en el **servicio**, porque no es un problema de formato sino una **norma**: hay que mirar en el almacén si ya existe.

```java
    public Member create(MemberRequest request) {
        // No puede haber dos socios con el mismo correo
        if (memberRepository.findByEmail(request.email()).isPresent()) {
            throw new DuplicateEmailException(request.email());
        }
        Member member = new Member(null, request.name(), request.email(), request.active());
        return memberRepository.save(member);
    }
```

> [!tip] La ventaja
> Los controladores y los servicios quedan **limpios**: solo lanzan excepciones. Y todos los errores de la API tienen **el mismo formato**.

> [!question] ✅ Compruébalo
> Un socio con el correo bien escrito pero repetido: ¿`400` o `409`? ¿Quién lo detecta?

> [!success]- Respuesta
> **`409 Conflict`**, detectado por el **servicio**. El impreso está bien rellenado (no es `400`); lo que pasa es que **choca con lo que ya hay** en el almacén.

> [!example]- 🔗 Fuente
> [[02 - API Rest con Spring Boot#8. Gestión de errores|8. Gestión de errores]] · Boletín [[02.4 - Ejercicios 2 Validación y errores]] (ejercicios 3–6)

---

## Parte 8 · Probar la API

> [!abstract] 📍 Dónde estamos
> Ahora somos **el alumno**: usamos un cliente para hacer peticiones a la biblioteca terminada. Boletín: [[02.5 - Ejercicios 2 Probar la API]] · paquete `probarLaApi` + carpeta `api-tests/`.

Con el navegador solo se pueden hacer `GET`. Para el resto hace falta un **cliente HTTP**: **Bruno** o Postman (aplicaciones gráficas), **curl** (terminal) o los ficheros `.http` de IntelliJ. Las tres sirven para lo mismo.

### 8.1 Bruno

- **Environment** (entorno) `local`: un grupo de **variables** que se usan en las peticiones con `{{nombre}}`. Por ejemplo, `baseUrl = http://localhost:8080` e `id = 1`. Así, si cambia el servidor, solo se cambia la variable.
- **Colección** `api-tests`: la carpeta con las peticiones guardadas, **dentro del proyecto**. Bruno crea `opencollection.yml` y un `.yml` por cada petición.
- Antes de enviar: elige el environment `local` en el desplegable de arriba a la derecha.

> [!warning] `baseURL` ≠ `baseUrl`
> El nombre de la variable tiene que ser **idéntico** donde se crea y donde se usa. Si no, Bruno no la sustituye.

> [!note] 🧠 En la biblioteca
> La colección es tu **carpeta de impresos ya rellenados**: en vez de escribir cada vez la petición, sacas el impreso y lo entregas en la ventanilla. El environment es la **dirección de la biblioteca**, escrita una sola vez en la portada.

### 8.2 Quién responde a cada error

No todos los errores los devuelve tu manejador. Algunos ocurren **antes** de llegar al controlador, y los responde **Spring por defecto**. Se distinguen por **el cuerpo**:

| Petición | Código | Quién responde | Por qué |
| --- | --- | --- | --- |
| `GET /api/books/999` | `404` | **Tu manejador** (*Libro no encontrado*) | El servicio no encuentra el libro |
| `POST /api/members` · `{}` | `400` | **Tu manejador** (*Error de validación*) | Fallan las reglas del DTO |
| Correo repetido | `409` | **Tu manejador** (*Correo duplicado*) | Norma del servicio |
| `GET /api/books/abc` | `400` | Spring | `abc` no se puede convertir a `Long` |
| `POST /api/books` · `{"title":` | `400` | Spring | JSON mal formado |
| Cuerpo como texto, no JSON | `415` | Spring | `Content-Type` no es JSON |
| `PATCH /api/books/1` | `405` | Spring | No hay `@PatchMapping` (cabecera `Allow`) |
| `GET /api/libros` | `404` | Spring | La **ruta** no existe |

- **Tu manejador** → `ProblemDetail` con `title` en español.
- **Spring** → cuerpo genérico en inglés: `{"timestamp":…,"status":…,"error":"Bad Request","path":…}`.

> [!warning] Mismo código, causa distinta
> `GET /api/books/999` y `GET /api/libros` dan los dos `404`: en el primero **no existe el libro**; en el segundo **no existe la ventanilla**. Mira el cuerpo, no solo el número.

### 8.3 Idempotencia

Una operación es **idempotente** si, al **repetirla** con los mismos datos, el **estado del servidor** queda igual que si se hubiera hecho una sola vez. Se compara el estado, **no** el código de la respuesta.

| Petición repetida | 1.ª vez | 2.ª vez | ¿Mismo estado? | ¿Idempotente? |
| --- | --- | --- | --- | --- |
| `PUT /api/books/1` (mismos datos) | `200` | `200` | Sí: un libro 1 con esos datos | ✅ |
| `DELETE /api/books/1` | `204` | `404` | Sí: el libro 1 no existe | ✅ |
| `POST /api/books` (mismos datos) | `201` (id 2) | `201` (id 3) | **No**: hay dos libros | ❌ |

> [!note] 🧠 En la biblioteca
> `PUT` es **corregir la ficha** del libro 1: corregirla dos veces con lo mismo la deja igual. `DELETE` es **retirar** el libro 1: la segunda vez te dicen «ya no está», pero el almacén no cambia. `POST` es **dar de alta**: cada impreso entregado es un libro más.

> [!question] ✅ Compruébalo
> ¿Por qué `DELETE` es idempotente si la 2.ª vez da `404`?

> [!success]- Respuesta
> Porque lo que se compara es **el estado del servidor**: tras una o dos veces, el libro 1 no existe. Cambia la respuesta, no el almacén.

> [!example]- 🔗 Fuente
> [[02 - API Rest con Spring Boot#9. Probar la API|9. Probar la API]] · [[02 - API Rest con Spring Boot#9.1 Bruno|9.1 Bruno]] · Boletín [[02.5 - Ejercicios 2 Probar la API]]

---

## Parte 9 · Todo junto - socios y préstamos

> [!abstract] 📍 Dónde estamos
> La biblioteca completa: **tres recursos** (libros, socios y préstamos) con las mismas capas. Boletín: [[02.6 - Ejercicios 2 Proyecto final del tema]] · paquete `proyectoFinal`.

Aquí **no aparece nada nuevo**: es repetir el molde de los libros. Lo que hay que mirar son las **normas** de cada servicio.

**Socios (`/api/members`)** · [[02.6 - Ejercicios 2 Proyecto final del tema#Ejercicio 1: API completa de socios|ejercicio 1]]

- El CRUD de libros aplicado a `Member`, con el filtro opcional `?active=true`.
- La regla nueva: al **modificar** un socio, su **propio** correo no cuenta como repetido. Por eso se compara también el `id`:

```java
        // El correo solo es duplicado si lo tiene OTRO socio: el suyo propio no cuenta
        Optional<Member> sameEmail = memberRepository.findByEmail(request.email());
        if (sameEmail.isPresent() && !sameEmail.get().id().equals(id)) {
            throw new DuplicateEmailException(request.email());
        }
```

**Préstamos (`/api/loans`)** · [[02.6 - Ejercicios 2 Proyecto final del tema#Ejercicio 2: Crear préstamos|ejercicios 2]] y [[02.6 - Ejercicios 2 Proyecto final del tema#Ejercicio 3: API completa de préstamos|3]]

- El modelo `Loan` guarda los **`id`** del socio y del libro (no los objetos) y dos fechas. `returnDate` vale `null` mientras no se devuelva.
- `LoanService` necesita **tres** repositorios, y Spring se los inyecta los tres por el constructor.
- Al crear un préstamo, las normas se comprueban **en orden**, y la primera que falla decide el error:

```java
    // Las reglas se comprueban en este orden; la primera que falla decide el error
    public Loan create(LoanRequest request) {
        // 1. El socio debe existir (404)
        Member member = memberRepository.findById(request.memberId())
                .orElseThrow(() -> new MemberNotFoundException(request.memberId()));
        // 2. El socio debe estar activo (409)
        if (!member.active()) {
            throw new MemberNotActiveException(member.id());
        }
        // 3. El libro debe existir (404)
        if (!bookRepository.existsById(request.bookId())) {
            throw new BookNotFoundException(request.bookId());
        }
        // 4. El libro no debe estar ya prestado (409)
        if (loanRepository.existsByBookIdAndReturnDateIsNull(request.bookId())) {
            throw new BookNotAvailableException(request.bookId());
        }
        // La fecha del préstamo es la de hoy y la de devolución queda vacía
        Loan loan = new Loan(null, request.memberId(), request.bookId(), LocalDate.now(), null);
        return loanRepository.save(loan);
    }
```

- **Devolver** un libro es `POST /api/loans/{id}/return`, **no** `DELETE`: el préstamo no desaparece, se queda como historial con su fecha de devolución. Como un `record` no se puede cambiar, se crea **otro** `Loan` igual pero con `returnDate` a hoy, y `save` lo pone encima.
- Un mismo `@ExceptionHandler` puede atender **varias** excepciones: `@ExceptionHandler({MemberNotActiveException.class, BookNotAvailableException.class, LoanAlreadyReturnedException.class})`, con un parámetro `RuntimeException`, que es el tipo que tienen en común.

> [!note] 🧠 En la biblioteca
> El bibliotecario, antes de prestar, sigue **una lista de comprobación en orden**: ¿existe el socio? ¿tiene el carné activo? ¿existe el libro? ¿está en la estantería? En cuanto algo falla, para y lo dice.

> [!question] ✅ Compruébalo
> Pides un préstamo con un socio **inactivo** y un libro que **no existe**. ¿Qué error sale?

> [!success]- Respuesta
> **`409`** (*el socio no está activo*), porque esa regla (la 2) se comprueba **antes** que la del libro (la 3). La primera que falla decide.

> [!example]- 🔗 Fuente
> Boletín [[02.6 - Ejercicios 2 Proyecto final del tema]] · [[02 - API Rest con Spring Boot#6.3 Servicio|6.3 Servicio]] (el molde que se repite)

---

## Parte 10 · Errores frecuentes

| Lo que ves | Causa habitual | Solución |
| --- | --- | --- |
| `404` en **todas** las URLs de un controlador | La clase está fuera del paquete de `@SpringBootApplication`, o le falta `@RestController` | Muévela dentro o añade la anotación |
| `Port 8080 was already in use` | La aplicación ya está arrancada en otra ventana | Párala o cambia `server.port` |
| `415 Unsupported Media Type` | La petición no lleva `Content-Type: application/json` | En Bruno, elige cuerpo **JSON** |
| `400` con cuerpo genérico o `JSON parse error` | JSON mal formado o que no coincide con el DTO | Revisa comas, comillas y nombres de campos |
| `No qualifying bean of type ...` | A la clase inyectada le falta `@Service`, `@Repository` o `@Component` | Añade la anotación |
| `500` cuando debería ser `404` | La excepción no tiene `@ExceptionHandler` | Añádelo en `GlobalExceptionHandler` |
| Las reglas de validación no hacen nada | Falta `@Valid` en el parámetro del controlador | `@Valid @RequestBody …` |
| Los datos desaparecen al reiniciar | Están en memoria | Es normal; se arregla con una base de datos |
| Imports `javax.*` que no compilan | En los proyectos modernos son `jakarta.*` | Cambia el import |

> [!example]- 🔗 Fuente
> [[02 - API Rest con Spring Boot#10. Buenas prácticas y errores frecuentes|10. Buenas prácticas y errores frecuentes]]

---

## Chuleta final

**El recorrido de una petición** (`POST /api/books` con un libro):

```text
Cliente ──POST + JSON──▶ BookController.create
                           │ @RequestBody: JSON → BookRequest
                           │ @Valid: ¿cumple las reglas? ── no ──▶ 400 (GlobalExceptionHandler)
                           ▼
                         BookService.create: BookRequest → Book (id null)
                           ▼
                         BookRepository.save: le da id y lo guarda en el Map
                           ▼
Cliente ◀──201 + Location + JSON── ResponseEntity.created(location).body(created)
```

**Qué anotación va dónde:**

| Dónde | Anotaciones |
| --- | --- |
| Clase principal | `@SpringBootApplication` |
| Controlador (clase) | `@RestController` · `@RequestMapping("/api/books")` |
| Controlador (métodos) | `@GetMapping` · `@PostMapping` · `@PutMapping` · `@DeleteMapping` · `@ResponseStatus` |
| Controlador (parámetros) | `@PathVariable` · `@RequestParam(required = false)` · `@Valid @RequestBody` |
| Servicio / Repositorio | `@Service` / `@Repository` |
| DTO | `@NotNull` · `@NotBlank` · `@Size` · `@Min` · `@Max` · `@Email` (con `message`) |
| Manejador de errores | `@RestControllerAdvice` · `@ExceptionHandler(X.class)` → `ProblemDetail` |

**Qué código devuelve cada cosa:**

| Situación | Código | Cómo se consigue |
| --- | --- | --- |
| Devolver un objeto o una lista | `200` | Automático |
| Crear | `201` + `Location` | `ResponseEntity.created(location).body(created)` |
| Borrar | `204` | `@ResponseStatus(HttpStatus.NO_CONTENT)` |
| Datos inválidos | `400` | `@Valid` → `MethodArgumentNotValidException` → manejador |
| No existe | `404` | El servicio lanza `XNotFoundException` → manejador |
| Choca con una norma | `409` | El servicio lanza su excepción → manejador |
| Excepción sin manejador | `500` | (Lo que hay que evitar) |

- [ ] Sé dibujar el mapa Cliente → Controller → Service → Repository y decir qué hace cada uno.
- [ ] Sé diseñar las URLs REST de un recurso nuevo y qué código devuelve cada operación.
- [ ] Sé escribir de memoria el `record`, el DTO con validación, el repositorio con `Map`, el servicio y el controlador.
- [ ] Sé devolver `201` con `Location` y `204`.
- [ ] Sé escribir el `GlobalExceptionHandler` con `ProblemDetail` y el mapa `errors` con `merge`.
- [ ] Sé distinguir `400`, `404`, `405`, `409` y `415`, y quién responde a cada uno.
- [ ] Sé explicar por qué `PUT` y `DELETE` son idempotentes y `POST` no.

---

## Esquema

| Parte | Concepto | Pieza clave | Boletín · paquete |
| --- | --- | --- | --- |
| 1 | HTTP, REST, JSON, códigos | Tabla método · URL · código | 02.1 · — |
| 2 | Proyecto Spring Boot | `@SpringBootApplication`, `./mvnw spring-boot:run` | — |
| 3 | Primer controlador | `@RestController`, `@GetMapping`, `record` | 02.2 · `primerosControladores` |
| 4 | Capas e inyección | `@Service`, `@Repository`, constructor | 02.3 · — |
| 5 | CRUD en memoria | `Map` + `AtomicLong`, `Optional`, `ResponseEntity` | 02.3 · `crudEnMemoria` |
| 6 | Validación | Anotaciones en el DTO + `@Valid` | 02.4 · `validacionYErrores` |
| 7 | Errores | `@RestControllerAdvice`, `ProblemDetail`, `merge` | 02.4 · `validacionYErrores` |
| 8 | Pruebas | Bruno, errores de Spring, idempotencia | 02.5 · `probarLaApi` |
| 9 | Proyecto final | Normas en orden en el servicio | 02.6 · `proyectoFinal` |

---

## Relaciones

- Apuntes del tema: [[02 - API Rest con Spring Boot]]
- Boletines: [[02.1 - Ejercicios 2 Conceptos previos]] · [[02.2 - Ejercicios 2 Primeros controladores]] · [[02.3 - Ejercicios 2 CRUD en memoria]] · [[02.4 - Ejercicios 2 Validación y errores]] · [[02.5 - Ejercicios 2 Probar la API]] · [[02.6 - Ejercicios 2 Proyecto final del tema]]
- Tema anterior (JSON y Jackson): [[01 - Ficheros#11. Ficheros XML y JSON|1 · Ficheros → 11. Ficheros XML y JSON]]
- Excepciones en Java: [[Programación basica/Tema 6/Excepciones|Programación básica → Excepciones]]
- Normas de nombres: [[04 - Reglas de nomenclatura en los ejercicios]]
- Índice de la asignatura: [[DAM/Acceso_a_datos/Indice|Índice de Acceso a Datos]]

## Para repasar

- [ ] Explicar con la analogía de la biblioteca qué hace cada capa.
- [ ] Hacer desde cero, sin mirar, el CRUD de libros del paquete `crudEnMemoria`.
- [ ] Añadirle validación y el `GlobalExceptionHandler` (paquete `validacionYErrores`).
- [ ] Repetir el recorrido del boletín 02.5 en Bruno y anotar quién responde a cada error.
- [ ] Hacer el CRUD de socios por tu cuenta y compararlo con el paquete `proyectoFinal`.
