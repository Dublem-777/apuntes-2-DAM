---
asignatura: PSyP
tema: 
convocatoria: 2025-26 · 2.º trimestre
tipo: examen
fecha: 2026-02-03
tags:
  - DAM/examen
  - DAM/psyp/servicios-en-red
---

# Examen 2025-26 · PSyP · RA4 · API REST

> [!info] Origen
> [[DAM/Programacion_de_Servicios_y_Procesos/Indice|Programación de Servicios y Procesos]] · Examen real del curso **2025-26** · **2.º trimestre** · RA4
> **Módulo del año pasado:** PSPRO
> **Fecha:** hacia el 03/02/2026 (fecha de los archivos)
> **Archivos:** `Exámenes 2025-26/2º trimestre/Examen RA4 - API REST/`

> [!warning] Solución de un compañero, sin corregir
> El código es lo que entregó un compañero del curso pasado, **no** la corrección del profesor: puede tener fallos o estar incompleto. Se guarda tal cual, sin retocar.

## Enunciado

**No hay enunciado**: solo el código. Es un cliente de una API REST con `java.net.http.HttpClient` y Gson.

## Código entregado

### `ApiService.java`

```java
import com.google.gson.Gson;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ApiService {
    private final HttpClient client;
    private final Gson gson;

    public ApiService() {
        this.client = HttpClient.newHttpClient();
        this.gson = new Gson();
    }

    public FounderInfo getFounderInfo(String houseName) throws Exception {
        String urlHouse = "https://www.anapioficeandfire.com/api/houses?name=" + houseName.replace(" ", "%20");
        HttpRequest reqHouse = HttpRequest.newBuilder().uri(URI.create(urlHouse)).build();
        HttpResponse<String> resHouse = client.send(reqHouse, HttpResponse.BodyHandlers.ofString());

        House[] houses = gson.fromJson(resHouse.body(), House[].class);

        if (houses != null && houses.length > 0) {
            House h = houses[0];
            String founderName = "Unknown";

            if (h.founder != null && !h.founder.isEmpty()) {
                try {
                    HttpRequest reqChar = HttpRequest.newBuilder().uri(URI.create(h.founder)).build();
                    HttpResponse<String> resChar = client.send(reqChar, HttpResponse.BodyHandlers.ofString());

                    Characters founder = gson.fromJson(resChar.body(), Characters.class);
                    if (founder.name != null) founderName = founder.name;
                } catch (Exception e) {
                    founderName = "Unknown";
                }
            }
            return new FounderInfo(h.name, founderName);
        } else {
            throw new Exception("No se encontró la casa introducida");
        }
    }
}
```

### `Characters.java`

```java
public class Characters {
    String name;
}
```

### `FounderInfo.java`

```java
public class FounderInfo {
    String houseName;
    String founder;

    public FounderInfo(String houseName, String founder) {
        this.houseName = houseName;
        this.founder = (founder == null || founder.isEmpty()) ? "Unknown" : founder;
    }

    @Override
    public String toString() {
        return String.format("Casa: %s | Fundador: %s", houseName, founder);
    }

}
```

### `House.java`

```java
public class House {
    String name;
    String founder;
}
```

### `Main.java`

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ApiService api = new ApiService();

        System.out.print("Introduce el nombre completo de la casa: ");
        String busqueda = sc.nextLine();

        Thread.ofVirtual().start(() -> {
            try {
                FounderInfo resultado = api.getFounderInfo(busqueda);

                System.out.println("\nResultado");
                System.out.println(resultado);

            } catch (Exception e) {
                System.err.printf("\nError %s", e.getMessage());
            }
        });

        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            System.err.printf("\nError %s", e.getMessage());

        }
    }
}
```

## Relaciones

- Otros exámenes de 2025-26: [[Examen 2025-26 - PSyP RA1 Procesos (1T)]] · [[Examen 2025-26 - PSyP RA2 Hilos (1T)]] · [[Examen 2025-26 - PSyP RA3 Sockets (2T)]]
