---
asignatura: AD
tema: 2
tipo: tema
estado: en curso
fecha: 2026-11-16
tags:
  - DAM/tema
  - DAM/acceso-a-datos/api-rest
  - DAM/acceso-a-datos/spring-boot
---

# 2 · API REST con Spring Boot

> [!info] Asignatura
> [[DAM/Acceso_a_datos/Indice|Acceso a Datos]] · Tema 2

## Índice del tema

- [[#1. Introducción]]
- [[#2. Conceptos previos]]
	- [[#2.1 Definición URI y URL]]
	- [[#2.2 Arquitectura cliente-servidor y HTTP]]
	- [[#2.3 JSON]]
	- [[#2.4 Principios de REST]]
- [[#3. Spring Boot]]
	- [[#3.1 ¿Qué es Spring Boot?]]
	- [[#3.2 Crear el proyecto]]
	- [[#3.3 Estructura del proyecto]]
	- [[#3.4 Ejecutar la aplicación]]
- [[#4. Primer controlador]]
	- [[#4.1 @RestController y @GetMapping]]
	- [[#4.2 Devolver objetos]]
- [[#5. Arquitectura en capas]]
	- [[#5.1 Las capas]]
	- [[#5.2 Inyección de dependencias]]
- [[#6. CRUD de libros en memoria]]
	- [[#6.1 Modelo y DTO]]
	- [[#6.2 Repositorio]]
	- [[#6.3 Servicio]]
	- [[#6.4 Controlador]]
- [[#7. Validación de datos]]
- [[#8. Gestión de errores]]
- [[#9. Probar la API]]
	- [[#9.1 Bruno]]
- [[#10. Buenas prácticas y errores frecuentes]]
- [[#11. Resumen]]
- [[#Esquema]]
- [[#Relaciones]]
- [[#Para repasar]]

---

## 1. Introducción

En este tema damos el primer paso para construir aplicaciones reales: crear un **servicio web** al que otras aplicaciones (una aplicación móvil, una web, un programa de escritorio...) puedan pedir datos y enviar datos a través de la red.

En el módulo de Acceso a Datos vamos a seguir siempre el mismo esquema:

```text
 Cliente (móvil, web, ...)
          │   HTTP + JSON
          ▼
 ┌──────────────────────────┐
 │   API REST (Spring Boot) │   ← esto es lo que programamos
 └──────────────────────────┘
          │
          ▼
 Fuente de datos (memoria, base de datos relacional, objeto-relacional, documental...)
```

La **API REST** será siempre la misma. Lo que iremos cambiando de un tema a otro es **dónde y cómo se guardan los datos**. Por eso, en este tema construimos la API completa con los datos guardados en memoria, y en los temas siguientes sustituiremos la memoria por una base de datos relacional (PostgreSQL), un ORM (JPA/Hibernate), una base de datos documental (MongoDB), una base de datos objeto-relacional (PostgreSQL) y una base de datos orientada a objetos (ObjectDB).

Para ello usaremos **Spring Boot**, el framework de Java más utilizado en las empresas para desarrollar servicios web y APIs.

> [!info] Proyecto del módulo
> A lo largo de todos los temas desarrollaremos una API para la gestión de una **biblioteca** (`library`). En este tema trabajaremos con el recurso `Book` (libro).

**Objetivos del tema:**

- Comprender qué es una API REST y los conceptos básicos del protocolo HTTP.
- Crear un proyecto Spring Boot con Maven.
- Programar controladores REST que respondan a las operaciones GET, POST, PUT y DELETE.
- Organizar la aplicación en capas (controlador, servicio, repositorio).
- Validar los datos de entrada y gestionar los errores de forma centralizada.
- Probar la API con herramientas de cliente HTTP.

---

## 2. Conceptos previos

### 2.1 Definición URI y URL

- `URI` (Uniform Resource Identifier / Identificador de Recurso Uniforme): es el término genérico para cualquier cadena de caracteres que **identifica un recurso** de forma única (ya sea una página web, un documento, una imagen o un libro). Solo indica qué es el recurso.
- `URL` (Uniform Resource Locator / Localizador de Recurso Uniforme): es un tipo específico de URI que, además de identificar el recurso, **indica dónde está y cómo acceder a él** especificando la red y el protocolo de acceso (como `http`, `https` o `ftp`).

Todos los URL son URIs, pero no todos los URIs son URLs. URI es la categoría general, URL es un caso concreto:

```text
          ┌──────────────────────────────────────────┐
          │                  U R I                   │
          │  (Identifica un recurso de forma única)  │
          │                                          │
          │   ┌──────────────────────────────────┐   │
          │   │              U R L               │   │
          │   │  (Identifica + indica dónde está │   │
          │   │     y cómo acceder a él)         │   │
          │   └──────────────────────────────────┘   │
          └──────────────────────────────────────────┘
```

### 2.2 Arquitectura cliente-servidor y HTTP

En una arquitectura cliente-servidor, el cliente envía una petición (_request_) y el servidor devuelve una respuesta (_response_). La comunicación en la web se realiza mediante el protocolo HTTP.

Una petición HTTP está formada por:

- **Método (verbo):** la acción que se quiere realizar (`GET`, `POST`, `PUT`, `DELETE`...).
- **URL:** la dirección del recurso, por ejemplo `http://localhost:8080/api/books/3`.
- **Cabeceras (headers):** información adicional, como el formato de los datos (`Content-Type: application/json`).
- **Cuerpo (body):** los datos que se envían, opcional (por ejemplo, el libro que se quiere crear).

Una respuesta HTTP está formada por:

- **Código de estado:** un número que indica cómo ha ido la petición.
- **Cabeceras.**
- **Cuerpo:** los datos devueltos, opcional.

### 2.3 JSON

**JSON** (_JavaScript Object Notation_) es el formato de intercambio de datos más usado en las APIs. Ya lo conoces del tema de ficheros ([[01 - Ficheros#11.2 Ficheros JSON|Tema 1 → 11.2 Ficheros JSON]]). Un libro en JSON tendría este aspecto:

```json
{
  "id": 1,
  "title": "El Quijote",
  "author": "Miguel de Cervantes",
  "year": 1605
}
```

Una lista de libros se representa con un array:

```json
[
  { "id": 1, "title": "El Quijote", "author": "Miguel de Cervantes", "year": 1605 },
  { "id": 2, "title": "La Regenta", "author": "Leopoldo Alas Clarín", "year": 1885 }
]
```

Spring se encarga automáticamente de **convertir objetos Java a JSON** (serialización) y **JSON a objetos Java** (deserialización), de modo que nosotros trabajaremos siempre con objetos Java.

### 2.4 Principios de REST

**REST** (_Representational State Transfer_) es un estilo de arquitectura para diseñar servicios web. Una API que sigue estos principios se llama **API REST** (o _RESTful_). Sus ideas principales son:

- Todo es un recurso. Un recurso es cualquier entidad que la API gestiona: un libro, un socio, un préstamo. Cada recurso se identifica con una URL.
- Las URLs usan sustantivos en plural, no verbos. La acción la indica el método HTTP, no la URL.
- Las URLs se escriben en minúsculas, y si el nombre tiene varias palabras se separan con guiones: `/api/loan-requests`
- Se usan los métodos HTTP según su significado.
- Sin estado (_stateless_). Cada petición contiene toda la información necesaria, es decir, el servidor no recuerda las peticiones anteriores del cliente.
- Las respuestas usan códigos de estado HTTP para indicar el resultado.

Ejemplo de diseño para el recurso `books`:

| Método | URL | Acción | Éxito |
| --- | --- | --- | --- |
| `GET` | `http://localhost:8080/api/books` | Obtener todos los libros | `200 OK` |
| `GET` | `http://localhost:8080/api/books/{id}` | Obtener un libro | `200 OK` |
| `POST` | `http://localhost:8080/api/books` | Crear un libro | `201 Created` |
| `PUT` | `http://localhost:8080/api/books/{id}` | Modificar un libro | `200 OK` |
| `PATCH` | `http://localhost:8080/api/books/{id}` | Modificar un libro parcialmente | `200 OK` |
| `DELETE` | `http://localhost:8080/api/books/{id}` | Eliminar un libro | `204 No Content` |

`{id}` es un **marcador de posición**: se sustituye por el identificador del recurso. Por ejemplo, `GET /api/books/3` obtiene el libro con `id` 3, y las llaves nunca se escriben en la petición real.

Observa que la URL es la misma para varias operaciones, lo que cambia es el método. Estas cinco operaciones se conocen como **CRUD** (_Create, Read, Update, Delete_).

Los **códigos de estado** más habituales son:

| Código | Significado | Cuándo se usa |
| --- | --- | --- |
| `200 OK` | Todo correcto | Consultas y modificaciones correctas |
| `201 Created` | Recurso creado | Tras un `POST` correcto |
| `204 No Content` | Correcto, sin cuerpo | Tras un `DELETE` correcto |
| `400 Bad Request` | Petición incorrecta | Datos de entrada inválidos |
| `404 Not Found` | No existe | El recurso solicitado no existe |
| `409 Conflict` | Conflicto | Por ejemplo, un dato único repetido |
| `500 Internal Server Error` | Error del servidor | Fallo inesperado en nuestro código |

Los códigos se agrupan por centenas:

- **2xx**: correcto
- **4xx**: error del cliente
- **5xx**: error del servidor.

> [!example] Ejercicios
> [[02.1 - Ejercicios 2 Conceptos previos]] — códigos de estado, corrección de URLs que no son REST y diseño del recurso `members`.

---

## 3. Spring Boot

### 3.1 ¿Qué es Spring Boot?

**Spring Framework** es un conjunto de librerías para desarrollar aplicaciones Java. Su idea central es la **inversión de control**: en lugar de crear nosotros los objetos que necesita la aplicación, es Spring quien los crea, los configura y se los entrega a quien los necesite.

**Spring Boot** simplifica el uso de Spring: configura automáticamente casi todo lo necesario (_autoconfiguración_), incluye un **servidor web embebido** (Tomcat) y permite arrancar la aplicación como un programa Java normal, sin instalar ni configurar un servidor aparte. La última versión estable se puede ver en la documentación oficial [https://docs.spring.io/spring-boot/](https://docs.spring.io/spring-boot/)

### 3.2 Crear el proyecto

Los proyectos Spring Boot se generan con **Spring Initializr** ([https://start.spring.io](https://start.spring.io/)), una web que sirve para cualquier IDE: se rellenan los campos, se pulsa _Generate_ y se descarga un `.zip` con el proyecto, que se descomprime y se abre en el IDE. También está integrado en el asistente de nuevo proyecto de **IntelliJ IDEA** (_File > New > Project > Spring Boot_).

Configuración para este tema:

| Campo | Valor |
| --- | --- |
| Name | library |
| Language | Java |
| Type | Maven |
| Group | `com.example` |
| Artifact | `library` |
| Packaging | Jar |
| Java | 25 |
| Configuration | Properties |

**Group y Artifact**: son dos de los datos con los que Maven identifica un proyecto, junto con la versión.

- **Group** (_groupId_): indica quién es el autor o la organización. Por convención es un dominio de internet escrito al revés y en minúsculas. Una empresa con la web `miempresa.com` usaría `com.miempresa`. Nosotros usaremos el ejemplo estándar:`com.example`, equivalente a `example.com`. Se escribe al revés para evitar choques de nombres, porque un dominio es único en el mundo.
- **Artifact** (_artifactId_): es el nombre del proyecto, en minúsculas y con guiones si tiene varias palabras, como `library` o `mi-biblioteca`.

De ellos sale el nombre del **paquete** de Java: grupo y artefacto unidos, `com.example.library`.

**Dependencias** que se deben añadir:

- **Spring Web**: para crear la API REST (incluye Tomcat y la conversión a JSON). Se encuentra en la categoría `Web`.
- **Validation**: para validar los datos de entrada. Se encuentra en la categoría `I/O`.

### 3.3 Estructura del proyecto

```text
library/
├── pom.xml
└── src/
    ├── main/
    │   ├── java/com/example/library/
    │   │   └── LibraryApplication.java
    │   └── resources/
    │       └── application.properties
    └── test/
        └── java/com/example/library/
            └── LibraryApplicationTests.java
```

- `pom.xml`: fichero de Maven con la configuración del proyecto y sus dependencias.
- `LibraryApplication.java`: clase principal que arranca la aplicación.
- `application.properties`: fichero de configuración (puerto, conexión a bases de datos...). Lo usaremos mucho a partir del siguiente tema.
- `src/test`: pruebas automáticas.

Fragmento relevante del `pom.xml`:

```xml
<parent>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-parent</artifactId>
    <version>4.1.2</version>
    <relativePath/>
</parent>

<properties>
    <java.version>25</java.version>
</properties>

<dependencies>
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-webmvc</artifactId>
    </dependency>
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-validation</artifactId>
    </dependency>
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-webmvc-test</artifactId>
        <scope>test</scope>
    </dependency>
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-validation-test</artifactId>
        <scope>test</scope>
    </dependency>
</dependencies>
```

En Maven, el elemento `<parent>` sirve para indicar que nuestro proyecto hereda la configuración de otro proyecto, denominado proyecto padre.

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

La anotación `@SpringBootApplication` activa la autoconfiguración y hace que Spring busque nuestras clases en este paquete y en todos sus subpaquetes. Por eso todas las clases del proyecto deben estar dentro de `com.example.library` o de sus subpaquetes; si no, Spring no las encontrará.

### 3.4 Ejecutar la aplicación

Se puede ejecutar desde IntelliJ (botón _Run_ en la clase `LibraryApplication`) o desde la terminal, con el _wrapper_ de Maven que incluye el proyecto. El _wrapper_ de Maven es un pequeño programa que va dentro del proyecto y se encarga de descargar y ejecutar Maven, de modo que no hace falta instalarlo en el ordenador.

El comando depende del sistema operativo, y hay que ejecutarlo desde la carpeta del proyecto (la que contiene el `pom.xml`):

| Sistema | Comando |
| --- | --- |
| Linux y macOS | `./mvnw spring-boot:run` |
| Windows (PowerShell) | `.\mvnw.cmd spring-boot:run` |
| Windows (CMD) | `mvnw.cmd spring-boot:run` |

> [!warning] `Permission denied`
> En Linux y macOS, si aparece el error `Permission denied`, se soluciona dando permisos de ejecución al fichero con `chmod +x mvnw`.

En la consola aparecerá algo parecido a:

```text
Tomcat started on port 8080 (http)
Started LibraryApplication in 1.2 seconds
```

El servidor está escuchando en el puerto **8080**. Si queremos cambiarlo, se añade en `application.properties`:

```properties
server.port=8080
```

Para detener la aplicación, se pulsa el botón _Stop_ de IntelliJ o `Ctrl+C` en la terminal.

---

## 4. Primer controlador

### 4.1 @RestController y @GetMapping

Un **controlador** es una clase que recibe las peticiones HTTP y devuelve las respuestas. Se marca con **`@RestController`**. Cada método del controlador se asocia a un verbo y a una URL mediante anotaciones como `@GetMapping`, `@PostMapping`, `@PutMapping`, `@PatchMapping` o `@DeleteMapping`.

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

Al ejecutar la aplicación y abrir en el navegador `http://localhost:8080/hello`, se muestra el texto devuelto.

### 4.2 Devolver objetos

Lo habitual es devolver objetos, que Spring convierte automáticamente a JSON. Para representar datos sencillos usaremos `record`, una clase especial de Java pensada para guardar datos. Un `record` genera automáticamente el constructor, los métodos de acceso (`title()`, `author()`...), `equals`, `hashCode` y `toString`, y sus atributos son inmutables:

```java
package com.example.library.model;

public record Book(Long id, String title, String author, int year) {
}
```

Equivale a escribir una clase con cuatro atributos `final`, un constructor y cuatro getters (con la diferencia de que los métodos se llaman `title()` y no `getTitle()`).

Ejemplo de controlador que devuelve una lista de objetos:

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

Al visitar `http://localhost:8080/test/books` se obtiene:

```json
[{"id":1,"title":"El Quijote","author":"Miguel de Cervantes","year":1605},{"id":2,"title":"La Regenta","author":"Leopoldo Alas Clarín","year":1885}]
```

> [!example] Ejercicios
> [[02.2 - Ejercicios 2 Primeros controladores]] — `InfoController`, los `record` `Member` y `LoanSummary` y tres errores provocados.

---

## 5. Arquitectura en capas

### 5.1 Las capas

Meter toda la lógica en el controlador funciona en un ejemplo pequeño, pero en cuanto la aplicación crece resulta imposible de mantener. Por eso se divide en **capas**, cada una con una única responsabilidad:

```text
 Petición HTTP
      │
      ▼
┌─────────────┐   Recibe la petición, valida, devuelve la respuesta HTTP.
│ Controller  │   No contiene lógica de negocio.
└─────────────┘
      │
      ▼
┌─────────────┐   Contiene la lógica de negocio y las reglas de la aplicación.
│  Service    │
└─────────────┘
      │
      ▼
┌─────────────┐   Accede a los datos (memoria, BD...). Es la ÚNICA capa
│ Repository  │   que sabe dónde y cómo se guardan los datos.
└─────────────┘
```

> [!tip] Idea clave
> Esta separación es la clave del módulo: **en los próximos temas solo cambiaremos la capa `repository`**, y los controladores y servicios seguirán funcionando igual.

Organización de paquetes que usaremos:

```text
com.example.library
├── LibraryApplication.java
├── controller/   → BookController, GlobalExceptionHandler
├── service/      → BookService
├── repository/   → BookRepository
├── model/        → Book
├── dto/          → BookRequest
└── exception/    → BookNotFoundException
```

### 5.2 Inyección de dependencias

El controlador necesita un servicio, y el servicio necesita un repositorio. En lugar de crearlos nosotros con `new`, se los pedimos a Spring. Esto se llama **inyección de dependencias**.

Las clases que Spring debe gestionar se marcan con **`@Component`** o con alguna de sus variantes: **`@Service`** (capa de servicio), **`@Repository`** (capa de acceso a datos) o **`@RestController`** (capa web). A estos objetos gestionados por Spring se les llama **beans**.

> [!note] ¿Qué hace `@Component`?
> Es una etiqueta que le indica a Spring que debe encargarse de esa clase: al arrancar la aplicación, Spring recorre el paquete de la clase `@SpringBootApplication` y todos sus subpaquetes, busca las clases marcadas con `@Component` (o con alguna de sus variantes), crea **un único objeto** de cada una y lo guarda en su contenedor. Cuando otra clase pide ese objeto en su constructor, Spring se lo entrega. Las variantes `@Service`, `@Repository` y `@RestController` hacen lo mismo que `@Component`, pero además indican el papel de la clase en la aplicación. `@Component` se reserva para clases que no encajan en ninguna capa, como una pequeña clase de utilidades. Si una clase no lleva ninguna de estas etiquetas, Spring no la conoce y, al intentar inyectarla, la aplicación falla con el error `No qualifying bean of type ...`.

Para recibir una dependencia, basta con declararla como **parámetro del constructor**. Spring la busca y la entrega.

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

> [!tip] Inyección por constructor
> Esta forma, la **inyección por constructor**, es la recomendada: las dependencias son `final`, la clase nunca queda a medio construir y se puede probar fácilmente.

Por defecto Spring crea **una única instancia** (_singleton_) de cada bean y la comparte en toda la aplicación.

---

## 6. CRUD de libros en memoria

Vamos a construir la API completa del recurso `Book`. Los datos se guardarán en memoria, así que **se perderán al parar la aplicación**; en el siguiente tema resolveremos eso con una base de datos.

### 6.1 Modelo y DTO

El **modelo** representa la entidad tal y como la maneja la aplicación:

```java
package com.example.library.model;

public record Book(Long id, String title, String author, int year) {
}
```

Un **DTO** (_Data Transfer Object_) es un objeto que define **qué datos se envían o se reciben** por la API. Cuando un cliente crea un libro no debe enviar el `id`, porque lo genera el servidor. Por eso usamos un DTO de entrada distinto del modelo:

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

Las anotaciones de validación (`@NotBlank`, `@NotNull`, `@Min`, `@Max`) se explican en el apartado 7.

> [!tip] ¿Por qué usar DTOs?
> Separar el modelo interno de lo que expone la API permite que ambos evolucionen por separado y evita enviar o aceptar campos que no deben ser accesibles (por ejemplo, un `id` o una contraseña). En los temas de bases de datos esta separación será todavía más importante.

### 6.2 Repositorio

El repositorio simula una base de datos con un `Map` en memoria. Como el servidor atiende varias peticiones a la vez (en hilos distintos), usamos `ConcurrentHashMap` y `AtomicLong`, que son seguros en entornos concurrentes.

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

Observa que los métodos (`findAll`, `findById`, `save`, `deleteById`...) tienen **los mismos nombres que usa Spring Data** en los temas siguientes. No es casualidad: cuando cambiemos a una base de datos, el servicio apenas tendrá que modificarse.

El método `findById` devuelve un `Optional<Book>`: un contenedor que puede tener un libro o estar vacío, y que obliga a tratar explícitamente el caso de que el libro no exista en lugar de devolver `null`.

### 6.3 Servicio

El servicio contiene la lógica de la aplicación y decide qué hacer cuando un libro no existe: lanzar una excepción propia.

```java
package com.example.library.exception;

public class BookNotFoundException extends RuntimeException {

    public BookNotFoundException(Long id) {
        super(String.format("No existe ningún libro con id %d",id));
    }
}
```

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

    public List<Book> findAll(String author) {
        List<Book> books = bookRepository.findAll();
        if (author == null) {
            return books;
        } else {
            return books.stream()
                .filter(book -> book.author().equalsIgnoreCase(author))
                .toList();
        }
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

### 6.4 Controlador

El controlador traduce entre el mundo HTTP y el servicio. Anotaciones principales:

| Anotación | Función |
| --- | --- |
| `@RequestMapping("/api/books")` | Prefijo común de todas las URLs de la clase |
| `@GetMapping`, `@PostMapping`, `@PutMapping`, `@PatchMapping`, `@DeleteMapping` | Asocian un método Java a un verbo HTTP |
| `@PathVariable` | Obtiene un valor de la propia URL (`/api/books/{id}`) |
| `@RequestParam` | Obtiene un parámetro de la URL tras la `?` (`/api/books?author=...`) |
| `@RequestBody` | Convierte el JSON del cuerpo de la petición en un objeto Java |
| `@Valid` | Pide que se valide el objeto recibido |
| `@ResponseStatus` | Fija el código de estado de la respuesta |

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

    // GET /api/books  ó  GET /api/books?author=Miguel de Cervantes
    @GetMapping
    public List<Book> findAll(@RequestParam(required = false) String author) {
        return bookService.findAll(author);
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

Detalles importantes:

- Cuando un método devuelve directamente un objeto o una lista, como ocurre en los métodos `findAll`, `findById` y `update`, Spring no necesita que le digamos nada más: responde con `200 OK` y escribe ese objeto o la lista en el cuerpo de la respuesta convertido a JSON. En `update`, por ejemplo, devolvemos el libro ya modificado y el cliente recibe un `200 OK` con ese libro en JSON. Si la lista que se devuelve está vacía, la respuesta sigue siendo `200 OK` y el cuerpo es un array vacío: `[]`. No se devuelve un `404`, porque la colección `/api/books` existe; simplemente no hay ningún libro que cumpla el filtro. El `404` se reserva para cuando se pide un recurso concreto que no existe, como `GET /api/books/99`, que es lo que hace `findById` con `BookNotFoundException`. Cuando necesitamos un código distinto de `200`, hay que indicarlo de forma explícita, como hacemos en `create` (`201 Created`, con `ResponseEntity`) y en `delete` (`204 No Content`, con `@ResponseStatus`).
- `@RequestParam(required = false)` indica que el parámetro es opcional; si no llega, vale `null`. Si no especificamos el atributo `required`, su valor es `true` por defecto, es decir, obligatorio. En este caso, si el cliente no lo envía, Spring Boot devolverá un código de estado de error HTTP `400 Bad Request`.

    Un método del controlador puede recibir tantos `@RequestParam` como necesite: uno por cada parámetro de la URL. En la URL se separan con `&`, y el primero va precedido de `?`, como por ejemplo `GET /api/books?author=Miguel de Cervantes&title=quijote`. Si cada parámetro es opcional (`required = false`), el cliente puede enviar ninguno, uno solo o los dos. Los que no lleguen valen `null`, y el servicio solo aplica los filtros de los parámetros que tienen valor.
- `@PathVariable` permite indicarle a Spring de qué variable de la URL debe extraer el valor. En el ejemplo, `@PathVariable Long id` toma el valor de `{id}` en la URL y lo convierte a `Long`. Puede ser que el nombre de la variable de la URL coincida o no con el parámetro del método. Si no coinciden porque queremos que la variable en Java tenga un nombre diferente (por ejemplo, `bookId`), hay que indicarlo explícitamente dentro de la anotación para que Spring sepa qué buscar en la URL:

    ```java
    @GetMapping("/{id}")
    public Book findById(@PathVariable("id") Long bookId) { ... }
    ```

- `ResponseEntity<T>` permite controlar el código de estado, las cabeceras y el cuerpo de la respuesta. Lo usamos en el método `create` para devolver `201 Created` y la cabecera `Location`, que es la buena práctica en REST.
- Método `create`: este método expone un endpoint HTTP `POST` diseñado para crear un nuevo libro siguiendo las mejores prácticas del estándar RESTful: valida los datos de entrada, delega la creación a la capa de negocio, responde con un código de estado `201 Created`, incluye la cabecera HTTP `Location` con la URL del nuevo recurso y devuelve el objeto creado en el cuerpo de la respuesta:
    - `@PostMapping`: le indica a Spring que este método manejará las peticiones con el verbo HTTP `POST` a la ruta base definida en el controlador (en este caso, `/api/books`).
    - `@Valid @RequestBody BookRequest request`:
        - `@RequestBody`: toma el JSON enviado por el cliente en el cuerpo de la petición HTTP y lo deserializa automáticamente en una instancia del record `BookRequest`.
        - `@Valid`: activa la validación automática de las anotaciones que tenga `BookRequest` (como `@NotNull`, `@NotBlank`, `@Size`, etc.). Si algún campo falla la validación, Spring interrumpe la petición y devuelve automáticamente un estado `400 Bad Request` sin llegar a ejecutar el cuerpo del método.
    - `Book created = bookService.create(request);`: llama a la capa de servicio para persistir el libro en la base de datos. Retorna la entidad o DTO resultante el cual ya contiene el identificador único (`id`) generado automáticamente.
    - Construcción de la URI (`ServletUriComponentsBuilder`):
        - `fromCurrentRequest()`: obtiene la URL base de la petición entrante (ej. `http://localhost:8080/api/books`).
        - `.path("/{id}")`: concatena la plantilla del identificador a la ruta actual (`/api/books/{id}`).
        - `.buildAndExpand(created.id())`: reemplaza el marcador `{id}` por el valor real del ID devuelto por la base de datos (por ejemplo, si el ID es `15`, la ruta pasa a ser `/api/books/15`).
        - `.toUri()`: Transforma esa cadena en un objeto de tipo `java.net.URI`.
    - `return ResponseEntity.created(location).body(created);`:
        - `ResponseEntity.created(location)`: asigna el código de estado HTTP `201 Created` (que confirma que se ha creado un nuevo recurso) y agrega automáticamente la cabecera estándar `Location: http://localhost:8080/api/books/15`.
        - `.body(created)`: incluye el objeto _created_ serializado en JSON dentro del cuerpo de la respuesta devuelta al cliente.

> [!example] Ejercicios
> [[02.3 - Ejercicios 2 CRUD en memoria]] — tabla de capas, filtro por `year`, `GET /api/books/count` y búsqueda por título.

---

## 7. Validación de datos

> [!warning] Nunca te fíes del cliente
> Nunca debemos fiarnos de los datos que envía el cliente. Hay que comprobar que son correctos antes de procesarlos. Spring se apoya en **Bean Validation** (paquete `jakarta.validation`): se declaran las reglas con anotaciones sobre los campos y se activan con `@Valid` en el controlador.

Anotaciones más habituales:

| Anotación | Comprueba que... |
| --- | --- |
| `@NotNull` | El valor no es `null` |
| `@NotBlank` | La cadena no es `null`, ni vacía, ni solo espacios |
| `@Size(min, max)` | La longitud de la cadena está dentro del rango |
| `@Min(valor)` | El número debe ser mayor o igual que el valor indicado |
| `@Max(valor)` | El número debe ser menor o igual que el valor indicado |
| `@Positive` | El número es mayor que cero |
| `@Email` | La cadena tiene formato de correo electrónico |
| `@Pattern(regexp)` | La cadena cumple una expresión regular |

Si un cliente intenta crear un libro con el título vacío:

```http
POST /api/books

{ "title": "", "author": "Miguel de Cervantes", "year": 1605 }
```

Spring rechaza la petición antes de ejecutar el método del controlador, lanzando una excepción `MethodArgumentNotValidException` que se traduce en un `400 Bad Request`. En el siguiente apartado veremos cómo personalizar esa respuesta.

---

## 8. Gestión de errores

Si buscamos un libro que no existe, el servicio lanza `BookNotFoundException`. Sin más, Spring respondería con un `500 Internal Server Error`, lo cual es incorrecto: no es un fallo del servidor, sino que el recurso no existe (`404 Not Found`).

Para traducir excepciones en respuestas HTTP de forma centralizada se usa una clase anotada con `@RestControllerAdvice`, que contiene métodos `@ExceptionHandler`, cuya función principal es interceptar las excepciones (errores de Java) que ocurren durante la ejecución de los controladores HTTP y transformarlas en una respuesta HTTP estructurada y legible para el cliente (con un código de estado HTTP adecuado y un cuerpo JSON personalizado).

Spring dispone del tipo `ProblemDetail`, que representa errores con un formato estándar (RFC 9457).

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

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(BookNotFoundException.class)
    public ProblemDetail handleNotFound(BookNotFoundException ex) {
        ProblemDetail problem = ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, ex.getMessage());
        problem.setTitle("Libro no encontrado");
        return problem;
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ProblemDetail handleValidation(MethodArgumentNotValidException ex) {
        ProblemDetail problem = ProblemDetail.forStatusAndDetail(
                HttpStatus.BAD_REQUEST, "Los datos enviados no son válidos");
        problem.setTitle("Error de validación");
        Map<String, String> errors = new LinkedHashMap<>();
        ex.getBindingResult().getFieldErrors()
                .forEach(error -> errors.put(error.getField(), error.getDefaultMessage()));
        problem.setProperty("errors", errors);
        return problem;
    }
}
```

El mapa `errors` permite construir una colección de errores donde la clave es el nombre del campo y el valor es el mensaje de error correspondiente.

De esta forma, en lugar de devolver únicamente un mensaje genérico indicando que los datos no son válidos, nuestra API REST proporciona información detallada sobre cada campo que debe corregirse.

Respuesta ante `GET /api/books/99`:

```json
{
  "detail": "No existe ningún libro con id 99",
  "instance": "/api/books/99",
  "status": 404,
  "title": "Libro no encontrado"
}
```

Respuesta ante un libro con título vacío, autor vacío y un año anterior a 1000:

```json
{
  "detail": "Los datos enviados no son válidos",
  "instance": "/api/books",
  "status": 400,
  "title": "Error de validación",
  "errors": {
    "author": "El autor es obligatorio",
    "title": "El título es obligatorio",
    "year": "El año no puede ser anterior a 1000"
  }
}
```

> [!tip] Ventajas de este enfoque
> Los controladores y servicios quedan limpios (solo lanzan excepciones) y todas las respuestas de error de la API tienen el mismo formato.

> [!example] Ejercicios
> [[02.4 - Ejercicios 2 Validación y errores]] — `MemberRequest`, manejador de errores, `409 Conflict` y `404 Not Found` para socios.

---

## 9. Probar la API

Con el navegador solo podemos hacer peticiones `GET`. Para probar el resto de operaciones necesitamos un cliente HTTP. Algunas opciones:

- Bruno o Postman: aplicaciones gráficas especializadas en probar APIs. Funcionan en cualquier equipo, con cualquier IDE.
- curl: herramienta de línea de comandos.
- Cliente HTTP de IntelliJ IDEA: las peticiones se escriben en ficheros `.http` dentro del propio proyecto.

Las tres opciones permiten hacer las mismas pruebas.

### 9.1 Bruno

- Descargar e instalar Bruno: entra a la web oficial: `usebruno.com`. Descarga la versión para tu sistema operativo (Windows, Mac o Linux) e instálala. No requiere crear cuenta ni registrarse.
- `Environment` (entorno): es una configuración que permite definir y almacenar un conjunto de variables con valores específicos para un determinado entorno de trabajo (local, desarrollo, pruebas o producción, por ejemplo). Estas variables pueden utilizarse en las peticiones HTTP mediante la sintaxis `{{nombreVariable}}`. Cuando se ejecuta una petición, Bruno sustituye las variables por los valores definidos en el environment activo.

    Su principal ventaja es que permite reutilizar las mismas peticiones en diferentes entornos sin tener que modificar manualmente las URL, los puertos u otros parámetros de configuración. Es especialmente útil cuando trabajas con Spring Boot, porque puedes tener distintos entornos de trabajo: local, desarrollo, pruebas y producción. Puedes mantener exactamente las mismas consultas y cambiar de entorno desde Bruno sin modificar ninguna URL.
- Crea un `Environment` llamado `local` para no tener que escribir [http://localhost:8080](http://localhost:8080/) en cada petición. Crea las siguientes variables:
    - `Name`: baseURL, `Value`: [http://localhost:8080](http://localhost:8080/), `Description`: Entorno de desarrollo local para la API Spring Boot en el puerto 8080.
    - `Name`: id, `Value`: 1, `Description`: Identificador del recurso sobre el que se realiza la petición.
- Crea una `Colección` llamada `api-tests` y guárdala dentro del código del proyecto: _Collection →Advanced options_:
    - `Name`: api-tests
    - `Location`: haz clic en `Browse` y selecciona la carpeta raíz de tu proyecto de Spring Boot.
    - `Folder Name`: puedes dejar api-tests.

    Haz clic en `Create`. Se creará una carpeta llamada `api-tests` dentro de tu proyecto. Si abres IntelliJ, verás esa nueva carpeta en el árbol de archivos con un archivo llamado `opencollection.yml` que es el archivo de configuración principal de la colección que Bruno crea automáticamente para guardar el nombre del proyecto y sus ajustes generales.
- En el desplegable superior derecho, establece el environment a `local`.
- Realiza un `add request` por cada petición. Cada petición se guardará como un archivo `.yml` en la carpeta `api-tests`:

| Nombre de la petición | Método | URL | Cuerpo (JSON) | Resultado |
| --- | --- | --- | --- | --- |
| Obtener libros | GET | `{{baseUrl}}/api/books` | — | Lista vacía |
| Crear libro El Quijote | POST | `{{baseUrl}}/api/books` | `{ "title": "El Quijote", "author": "Miguel de Cervantes", "year": 1605 }` | Creación del libro `201 Created` y cabecera `Location` ([http://localhost:8080/api/books/1](http://localhost:8080/api/books/1)) |
| Crear libro La Galatea | POST | `{{baseUrl}}/api/books` | `{ "title": "La Galatea", "author": "Miguel de Cervantes", "year": 1585 }` | Creación del libro `201 Created` y cabecera `Location` ([http://localhost:8080/api/books/2](http://localhost:8080/api/books/2)) |
| Obtener libros de Miguel de Cervantes | GET | `{{baseUrl}}/api/books?author=Miguel de Cervantes` | — | 2 libros |
| Obtener el libro con el id | GET | `{{baseUrl}}/api/books/{{id}}` | — | Se obtiene El Quijote `200 OK` |
| Obtener el libro con el id=99 | GET | `{{baseUrl}}/api/books/99` | — | `404 Not Found` con el detalle de los errores |
| Modificar el título de id | PUT | `{{baseUrl}}/api/books/{{id}}` | `{ "title": "Don Quijote de la Mancha", "author": "Miguel de Cervantes", "year": 1605 }` | `200 OK` con los datos modificados |
| Borrar el libro con el id | DELETE | `{{baseUrl}}/api/books/{{id}}` | — | `204 No Content` |
| Repetición borrado | DELETE | `{{baseUrl}}/api/books/{{id}}` | — | `404 Not Found` con el detalle de los errores |
| Creación incorrecta | POST | `{{baseUrl}}/api/books` | `{ "title": "", "author": "", "year": 540 }` | `400 Bad Request` con el detalle de los errores. |

> [!warning] `baseURL` ≠ `baseUrl`
> En los apuntes la variable se crea como `baseURL` pero la tabla la usa como `{{baseUrl}}`. Usa **el mismo nombre** en los dos sitios; si no coinciden, Bruno no sustituye la variable.

> [!example] Ejercicios
> [[02.5 - Ejercicios 2 Probar la API]] — recorrido CRUD con Bruno, errores provocados y operaciones idempotentes (colección `api-tests`).

---

## 10. Buenas prácticas y errores frecuentes

- URLs con sustantivos en plural y en minúsculas: `/api/books`, no `/api/getBooks`.
- Usar el método HTTP adecuado y devolver el código de estado correcto.
- Mantener los controladores sin lógica de negocio.
- Usar inyección por constructor.
- Usar DTOs para los datos de entrada y salida.
- Validar siempre los datos de entrada.
- Gestionar los errores en un único sitio con `@RestControllerAdvice`.
- Nombrar el código en inglés (clases, métodos y variables) y mantener los mensajes para el usuario en el idioma de la aplicación.

**Errores frecuentes**

| Error | Causa habitual |
| --- | --- |
| Un controlador no responde (`404` en todas sus URLs) | La clase está fuera del paquete de la clase `@SpringBootApplication`, o falta `@RestController` |
| `Port 8080 was already in use` | Hay otra instancia de la aplicación ejecutándose; hay que detenerla o cambiar el puerto |
| `415 Unsupported Media Type` | Falta la cabecera `Content-Type: application/json` en la petición |
| `400` con el cuerpo vacío o `JSON parse error` | El JSON enviado está mal formado o no coincide con el DTO |
| `No qualifying bean of type ...` | La clase inyectada no está anotada con `@Service`, `@Repository` o `@Component` |
| Los datos desaparecen al reiniciar | Es normal: están en memoria. Se resolverá con una base de datos |
| Errores de compilación con imports `javax.*` | En proyectos modernos los paquetes son `jakarta.*` |

---

## 11. Resumen

- Una API REST expone recursos mediante URLs y los manipula con los verbos HTTP `GET`, `POST`, `PUT` y `DELETE`, devolviendo códigos de estado y datos en JSON.
- Spring Boot permite crear la API de forma rápida: autoconfiguración, servidor embebido y gestión de dependencias con Maven.
- La aplicación se organiza en capas: `controller` (HTTP), `service` (lógica) y `repository` (datos). Spring conecta las capas mediante inyección de dependencias.
- Los DTOs definen los datos que entran y salen de la API. La validación protege la aplicación de datos incorrectos.
- Los errores se gestionan de forma centralizada con `@RestControllerAdvice` y `ProblemDetail`.
- En los siguientes temas solo sustituiremos la capa `repository` para guardar los datos en distintos tipos de bases de datos.

---

## Esquema

### Petición → respuesta

| Operación | Método y URL | Anotaciones del controlador | Éxito | Errores típicos |
| --- | --- | --- | --- | --- |
| Listar (con filtro opcional) | `GET /api/books?author=…` | `@GetMapping` + `@RequestParam(required = false)` | `200 OK` (lista, aunque sea `[]`) | — |
| Obtener uno | `GET /api/books/{id}` | `@GetMapping("/{id}")` + `@PathVariable` | `200 OK` | `404 Not Found` |
| Crear | `POST /api/books` | `@PostMapping` + `@Valid @RequestBody` + `ResponseEntity.created(location)` | `201 Created` + cabecera `Location` | `400 Bad Request` |
| Modificar | `PUT /api/books/{id}` | `@PutMapping("/{id}")` + `@PathVariable` + `@Valid @RequestBody` | `200 OK` | `400` · `404` |
| Eliminar | `DELETE /api/books/{id}` | `@DeleteMapping("/{id}")` + `@ResponseStatus(HttpStatus.NO_CONTENT)` | `204 No Content` | `404 Not Found` |

### Capas y piezas del proyecto

| Pieza | Paquete | Anotación | Responsabilidad |
| --- | --- | --- | --- |
| `BookController` | `controller` | `@RestController` + `@RequestMapping("/api/books")` | Traduce HTTP ↔ servicio. Sin lógica de negocio. |
| `BookService` | `service` | `@Service` | Lógica de negocio; lanza `BookNotFoundException`. |
| `BookRepository` | `repository` | `@Repository` | Única capa que sabe dónde se guardan los datos (`ConcurrentHashMap` + `AtomicLong`). |
| `Book` | `model` | — (`record`) | La entidad tal y como la maneja la aplicación. |
| `BookRequest` | `dto` | — (`record` con `@NotBlank`, `@NotNull`, `@Min`, `@Max`) | Datos que entran por la API (sin `id`). |
| `BookNotFoundException` | `exception` | — (`extends RuntimeException`) | Señala que el recurso no existe. |
| `GlobalExceptionHandler` | `controller` | `@RestControllerAdvice` + `@ExceptionHandler` | Convierte excepciones en `ProblemDetail` (`404`, `400`). |

- **Inyección de dependencias**: las clases anotadas son *beans* (uno solo de cada, *singleton*) y se reciben como parámetro del constructor.
- **Validación**: reglas en el DTO + `@Valid` en el controlador → `MethodArgumentNotValidException` → `400 Bad Request`.

## Relaciones

- Boletín 2 · Conceptos previos: [[02.1 - Ejercicios 2 Conceptos previos]]
- Boletín 2 · Primeros controladores: [[02.2 - Ejercicios 2 Primeros controladores]]
- Boletín 2 · CRUD en memoria: [[02.3 - Ejercicios 2 CRUD en memoria]]
- Boletín 2 · Validación y errores: [[02.4 - Ejercicios 2 Validación y errores]]
- Boletín 2 · Proyecto final del tema: [[02.6 - Ejercicios 2 Proyecto final del tema]]
- Tema anterior (JSON y Jackson): [[01 - Ficheros#11. Ficheros XML y JSON|1 · Ficheros → 11. Ficheros XML y JSON]]
- Normas de paquetes y clases: [[04 - Reglas de nomenclatura en los ejercicios]]
- Excepciones en Java (curso anterior): [[Programación basica/Tema 6/Excepciones|Programación básica → Excepciones]]
- Índice de la asignatura: [[DAM/Acceso_a_datos/Indice|Índice de Acceso a Datos]]

## Para repasar

- [ ] Distinguir URI y URL, y las partes de una petición y de una respuesta HTTP.
- [ ] Diseñar las URLs de un recurso según REST: sustantivos en plural, minúsculas y el verbo en el método.
- [ ] Saber qué código de estado toca en cada caso: `200`, `201`, `204`, `400`, `404`, `409` y `500`.
- [ ] Crear un proyecto con Spring Initializr (Maven, Spring Web y Validation) y arrancarlo con `./mvnw spring-boot:run`.
- [ ] Escribir un controlador con `@RestController` y `@GetMapping` que devuelva un `record` como JSON.
- [ ] Explicar qué hace cada capa (`controller`, `service`, `repository`) y por qué solo cambiará el repositorio.
- [ ] Inyectar dependencias por constructor y saber qué provoca `No qualifying bean of type ...`.
- [ ] Programar el CRUD completo: `@PathVariable`, `@RequestParam`, `@RequestBody`, `ResponseEntity` y `@ResponseStatus`.
- [ ] Devolver `201 Created` con la cabecera `Location` usando `ServletUriComponentsBuilder`.
- [ ] Validar un DTO con Bean Validation y activarlo con `@Valid`.
- [ ] Centralizar los errores con `@RestControllerAdvice`, `@ExceptionHandler` y `ProblemDetail`.
- [ ] Probar la API con Bruno usando un *environment* y una colección guardada en el proyecto.
