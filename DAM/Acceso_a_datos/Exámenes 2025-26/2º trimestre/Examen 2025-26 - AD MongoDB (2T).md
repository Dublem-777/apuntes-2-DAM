---
asignatura: AD
tema: 
convocatoria: 2025-26 · 2.º trimestre
tipo: examen
fecha: 
tags:
  - DAM/examen
  - DAM/acceso-a-datos/mongodb
---

# Examen 2025-26 · AD · MongoDB

> [!info] Origen
> [[DAM/Acceso_a_datos/Indice|Acceso a Datos]] · Examen real del curso **2025-26** · **2.º trimestre** · sin RA indicado
> **Módulo del año pasado:** ACDAT
> **Fecha:** desconocida (trimestre estimado: MongoDB se da después de ficheros y BD relacionales)
> **Archivos:** `Exámenes 2025-26/2º trimestre/Examen MongoDB/`

> [!warning] Solución de un compañero, sin corregir
> El código es lo que entregó un compañero del curso pasado, **no** la corrección del profesor: puede tener fallos o estar incompleto. Se guarda tal cual, sin retocar.

## Enunciado

**No hay enunciado.** El PDF es la respuesta del compañero al ejercicio 1 (inserción y consultas en la *shell* de Mongo, con capturas) y `Main.java` es el ejercicio 2 (driver de MongoDB desde Java).

![[examen-2025-26-ad-mongodb-ejercicio-1.pdf]]

## Código entregado

### `src/ejercicio2/Main.java`

```java
package ejercicio2;

import com.mongodb.client.*;
import org.bson.Document;
import org.bson.types.ObjectId;

import java.util.Arrays;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

import static com.mongodb.client.model.Filters.eq;
import static com.mongodb.client.model.Updates.inc;

public class Main {
    public static void main(String[] args) {
        new Main().show();
    }

    public void show() {
        Logger mongoLogger = Logger.getLogger("org.mongodb.driver");
        mongoLogger.setLevel(Level.OFF);

        try (MongoClient cliente = MongoClients.create("mongodb://localhost:27017")) {
            MongoDatabase db = cliente.getDatabase("instituto");
            MongoCollection<Document> cAlum = db.getCollection("alumnos-2");
            MongoCollection<Document> cMatricula = db.getCollection("matriculas");

            // Limpieza de coleciones y creacion
            cAlum.drop();
            cMatricula.drop();
            System.out.println("Colecciones creadas.");

            // IDs personalizados
            ObjectId idManolo = new ObjectId();
            ObjectId idEsther = new ObjectId();
            ObjectId idRafael = new ObjectId();
            ObjectId idMiriam = new ObjectId();

            // Datos Alumnos
            List<Document> datosAlum = Arrays.asList(
                    new Document("_id", idManolo)
                            .append("nombre", "Manolo").append("apellido1", "Camacho")
                            .append("apellido2", "Ruiz").append("curso", "1CFGS"),

                    new Document("_id", idEsther)
                            .append("nombre", "Esther").append("apellido1", "Romero")
                            .append("apellido2", "Infante").append("curso", "1CFGS"),

                    new Document("_id", idRafael)
                            .append("nombre", "Rafael").append("apellido1", "Peralta")
                            .append("apellido2", "Ortiz").append("curso", "2CFGS"),

                    new Document("_id", idMiriam)
                            .append("nombre", "Miriam").append("apellido1", "Ruiz")
                            .append("apellido2", "Custodio").append("curso", "2CFGS")
            );

            cAlum.insertMany(datosAlum);

            // Datos Matriculas
            List<Document> datosMatriculas = Arrays.asList(
                    new Document("idAlumno", idManolo).append("asignatura", "PROG").append("nota", 8.0),

                    new Document("idAlumno", idEsther).append("asignatura", "ENT").append("nota", 5.0),

                    new Document("idAlumno", idRafael).append("asignatura", "AD").append("nota", 6.0),
                    new Document("idAlumno", idRafael).append("asignatura", "BD").append("nota", 9.0),

                    new Document("idAlumno", idMiriam).append("asignatura", "ANDROID").append("nota", 9.0),
                    new Document("idAlumno", idMiriam).append("asignatura", "DI").append("nota", 7.0)
            );
            cMatricula.insertMany(datosMatriculas);

            System.out.print("Se han insertado los datos de los alumnos y de las matriculas correctamente.");


            MongoCursor<Document> cursor = cAlum.find(eq("curso", "2CFGS")).iterator();


            try {
                while (cursor.hasNext()) {
                    Document alum = cursor.next();
                    ObjectId idAlum = alum.getObjectId("_id");
                    String nombre = alum.getString("nombre");

                    System.out.printf("\nActualizando notas del alumno: %s", nombre);

                    cMatricula.updateMany(eq("idAlumno", idAlum), inc("nota", 0.5));

                    System.out.printf("\nNotas del alumno \"%s\" han sido actualizadas", nombre);

                }
            } catch (Exception e) {
                System.err.printf("\nError: %s", e.getMessage());
            }


        } catch (Exception e) {
            System.err.printf("\nError: %s", e.getMessage());
        }
    }
}
```

## Relaciones

- Otros exámenes de 2025-26: [[Examen 2025-26 - AD Ficheros (1T)]]
