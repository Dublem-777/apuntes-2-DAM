---
asignatura: AD
tema: 1
convocatoria: 2025-26 · 1.er trimestre
tipo: examen
fecha: 2025-12-10
tags:
  - DAM/examen
  - DAM/acceso-a-datos/ficheros
---

# Examen 2025-26 · AD · Ficheros

> [!info] Origen
> [[DAM/Acceso_a_datos/Indice|Acceso a Datos]] · Examen real del curso **2025-26** · **1.er trimestre** · sin RA indicado en el enunciado
> **Módulo del año pasado:** ACDAT
> **Fecha:** 10/12/2025 (fecha de las fotos)
> **Archivos:** `Exámenes 2025-26/1er trimestre/Examen ficheros/`

> [!warning] Solución de un compañero, sin corregir
> El código es lo que entregó un compañero del curso pasado, **no** la corrección del profesor: puede tener fallos o estar incompleto. Se guarda tal cual, sin retocar.

## Enunciado

Las fotos empiezan en el ejercicio 2: **falta la hoja del ejercicio 1**. El ejercicio 3 mezcla ficheros de acceso aleatorio con una función de MySQL (JDBC), y del ejercicio 4 (XML) no hay solución.

![[examen-2025-26-ad-ficheros-enunciado-1.jpeg]]

![[examen-2025-26-ad-ficheros-enunciado-2.jpeg]]

![[examen-2025-26-ad-ficheros-enunciado-3.jpeg]]

## Código entregado

### `src/ejercicio1/Main.java`

```java
package ejercicio1;

import java.io.IOException;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;

public class Main {
    static void main() {
        new Main().show();
    }

    public void show(){
        String directorioActual = System.getProperty("user.dir");
        long tamArchivo;
        String tam;

       try{
           Path carpeta = Paths.get("ExamFiles");
           if(Files.notExists(carpeta)){
               Files.createDirectories(carpeta);
               System.out.printf("\nCarpeta creada en: %s", carpeta.toAbsolutePath());
           }

           Path archivo = Paths.get("ExamFiles", "myInfo.txt");
           if(Files.notExists(archivo)){
               Files.createFile(archivo);
               System.out.printf("\nArchivo creado en: %s", archivo.toAbsolutePath());
           }

           List<String> lineas = new ArrayList<>();
           lineas.add("Yeray Atalaya Martín");
           lineas.add("Directorio Actual: " + directorioActual);
           lineas.add(archivo.toAbsolutePath().toString());

           Files.write(archivo,lineas);

           tamArchivo = Files.size(archivo);
           tam = "Tamaño del archivo: " + tamArchivo;
           lineas.add(tam);

           Files.write(archivo,lineas);

           Path subCarpeta = Paths.get("ExamFiles", "subFolder");
           if(Files.notExists(subCarpeta)){
               Files.createDirectory(subCarpeta);
               System.out.printf("\nSubcarpeta creada en: %s", subCarpeta.toAbsolutePath());
           }

           Path archivoCopia = Paths.get("ExamFiles","subFolder", "myInfoCopy.txt");
           System.out.printf("\nArchivo creado en: %s", archivoCopia.toAbsolutePath());
           Files.copy(archivo,archivoCopia);
           System.out.printf("\nEl archivo \"%s\" se ha copiado en el archivo \"%s\" correctamente.",archivo.getFileName(),archivoCopia.getFileName());

       } catch (IOException e) {
           System.out.printf("\nError E/S: %s", e.getMessage());
       }
    }
}
```

### `src/ejercicio2/AppendableObjectOutputStream.java`

```java
package ejercicio2;

import java.io.*;

public class AppendableObjectOutputStream extends ObjectOutputStream{

    public AppendableObjectOutputStream(OutputStream out) throws IOException {
        super(out);
    }

    @Override
    protected void writeStreamHeader() throws IOException {

    }

}
```

### `src/ejercicio2/Asignatura.java`

```java
package ejercicio2;

import java.io.Serializable;

public class Asignatura implements Serializable {
    private String codigo, nombre;
    private int horasSemanales, horasTotales;
    private double numHorasFaltas;

    public Asignatura(String codigo, String nombre, int horasSemanales, int horasTotales) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.horasSemanales = horasSemanales;
        this.horasTotales = horasTotales;
        this.numHorasFaltas = horasTotales * 0.20;
    }

    @Override
    public String toString() {
        return String.format("Codigo: %-10s | Nombre: %-85s | Horas semanales: %-15d | Horas totales: %-12d | Horas de ausencia(Minimo): %-14.2f", codigo, nombre, horasSemanales , horasTotales, numHorasFaltas);
    }
}
```

### `src/ejercicio2/Main.java`

```java
package ejercicio2;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.*;

public class Main {
    static void main(String[] args) {
        new Main().show();
    }

    public void show() {
        Path archivo = Paths.get("ExamFiles", "Exercise2.dat");

        datosBD(archivo);
        System.out.printf("Lectura del archivo \"%s\"\n", archivo.getFileName());
        leerFichero(archivo);
        anadirAsignatura(archivo);
        System.out.printf("\nLectura del archivo \"%s\"\n", archivo.getFileName());
        leerFichero(archivo);
    }

    private void datosBD(Path archivo) {
        String sql = "SELECT codAsig, nombre, horasSemanales, horasTotales FROM asignatura";

        try (Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/horario", "root", "root");
             Statement stm = conn.createStatement();
             ResultSet result = stm.executeQuery(sql);
             ObjectOutputStream writer = new ObjectOutputStream(Files.newOutputStream(archivo))) {

            while (result.next()) {
                Asignatura asig = new Asignatura(
                        result.getString("codAsig"),
                        result.getString("nombre"),
                        result.getInt("horasSemanales"),
                        result.getInt("horasTotales")
                );
                writer.writeObject(asig);
            }
        } catch (SQLException e) {
            System.out.printf("Error: %s\n", e.getMessage());
        } catch (IOException e) {
            System.out.printf("Error E/S: %s\n", e.getMessage());
        }
    }

    private void anadirAsignatura(Path archivo) {
        Asignatura asigInv = new Asignatura("ASI", "Asignatura Inventada", 5, 100);

        try (FileOutputStream fos = new FileOutputStream(archivo.toFile(), true);
             ObjectOutputStream writer = new AppendableObjectOutputStream(fos)) {

            writer.writeObject(asigInv);
            System.out.println("Asignatura inventada añadida correctamente.");

        } catch (IOException e) {
            System.out.printf("Error E/S: %s\n", e.getMessage());
        }
    }

    public void leerFichero(Path file) {
        Asignatura asig;

        try (ObjectInputStream reader = new ObjectInputStream(new FileInputStream(file.toFile()))) {
            while (true) {
                asig = (Asignatura) reader.readObject();
                System.out.println(asig.toString());
            }
        } catch (EOFException e) {
            System.out.println("Lectura completada.");
        } catch (ClassNotFoundException e) {
            System.err.printf("Clase no encontrada: %s", e.getMessage());
        } catch (FileNotFoundException e) {
            System.err.printf("El fichero no existe: %s%n", e.getMessage());
        } catch (IOException e) {
            System.err.printf("Error de lectura: %s%n", e.getMessage());
        }
    }
}
```

### `src/ejercicio3/Main.java`

```java
package ejercicio3;

import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.*;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    static void main() {
        new Main().show();
    }

    public void show() {
        Path archivo = Paths.get("ExamFiles", "Exercise3.dat");
        String[] diasSemana = {"LUNES", "MARTES", "MIERCOLES", "JUEVES", "VIERNES"};
        String codOe = "DAM", codCurso = "2A";
        int result, idDia;

        String sql = "{? = call asignaturasDia(?,?,?)}";

        try (Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/horario", "root", "root"); RandomAccessFile writer = new RandomAccessFile(archivo.toFile(), "rw"); CallableStatement function = conn.prepareCall(sql)) {

            for (int i = 0; i < diasSemana.length; i++) {
                idDia = i + 1;

                function.registerOutParameter(1, Types.INTEGER);
                function.setString(2, codOe);
                function.setString(3, codCurso);
                function.setString(4, diasSemana[i]);
                function.execute();

                result = function.getInt(1);

                writer.writeInt(idDia);
                writer.writeInt(result);
            }

        } catch (SQLException | IOException e) {
            System.err.printf("\nError-1: %s", e.getMessage());
        }

        leerArchivo(archivo, diasSemana, codCurso, codOe);

    }

    private void leerArchivo(Path archivo, String[] dias, String curso, String oe) {
        Scanner keyboard = new Scanner(System.in);
        int busqueda, cantLeida, idLeido;
        long posicion;
        String diaNombre;

        System.out.print("Introduce un identificador, siendo 1 para el lunes y 5 para el viernes:  ");

        try {
            busqueda = keyboard.nextInt();

            if (busqueda < 1 || busqueda > 5) {
                System.out.println("El identificador debe estar entre 1 y 5.");
            } else {
                posicion = (busqueda - 1) * 8L;

                try (RandomAccessFile raf = new RandomAccessFile(archivo.toFile(), "r")) {
                    raf.seek(posicion);
                    idLeido = raf.readInt();
                    cantLeida = raf.readInt();
                    diaNombre = dias[idLeido - 1];

                    System.out.printf("%s, %s, %s, %d\n", oe, curso, diaNombre, cantLeida);
                } catch (IOException e) {
                    System.err.printf("Error: %s\n", e.getMessage());
                }
            }
        } catch (InputMismatchException e) {
            System.err.println("Error: Debes introducir un número entero.");
        }
    }
}

/*
Funcion de SQL:
CREATE DEFINER=`root`@`localhost` FUNCTION `asignaturasDia`(codOeIn char(3), codCursoIn char(2), diaIn varchar(10)) RETURNS int
    DETERMINISTIC
BEGIN
    DECLARE numAsig INT;

    SELECT count(distinct codAsig) INTO numAsig
    FROM horario h
    JOIN tramoHorario th ON th.codTramo = h.codTramo
    WHERE h.codOe = codOeIn
      AND h.codCurso = codCursoIn
      AND lower(th.dia) = lower(diaIn);

    RETURN numAsig;
END
 */
```

### `src/ejercicio5/Main.java`

```java
package ejercicio5;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.*;

public class Main {
    static void main() {
        new Main().show();
    }

    public void show() {
        Path archivo = Paths.get("ExamFiles", "Exercise5.txt");
        String asig, nombreProf, curso, dia, tramo;
        boolean exit = false;
        String prof = "EPM";
        String diaActual = "";
        String sql = """
                SELECT concat(p.nombre, ' ', p.apellidos) as prof, th.dia, concat(th.horaInicio,'-', th.horafin) as tramo, CONCAT(h.codOe, ' ', h.codCurso) as grupo, a.codAsig
                FROM profesor p
                JOIN reparto r ON p.codProf = r.codProf
                JOIN horario h ON r.codOe = h.codOe AND r.codCurso = h.codCurso AND r.codAsig = h.codAsig
                JOIN tramoHorario th ON h.codTramo = th.codTramo
                JOIN asignatura a ON h.codAsig = a.codAsig
                WHERE p.codProf = ?
                ORDER BY FIELD(th.dia, 'LUNES', 'MARTES', 'MIERCOLES', 'JUEVES', 'VIERNES'), th.horaInicio""";

        try (Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/horario", "root", "root");
             PreparedStatement stm = conn.prepareStatement(sql);
             BufferedWriter writer = Files.newBufferedWriter(archivo)) {

            stm.setString(1, prof);

            try (ResultSet result = stm.executeQuery()) {

                writer.write("Horario del profesor: " + prof + "\n");

                while (result.next()) {
                    exit = true;

                    nombreProf = result.getString("prof");
                    asig = result.getString("codAsig");
                    curso = result.getString("grupo");
                    dia = result.getString("dia");
                    tramo = result.getString("tramo");

                    if (!dia.equals(diaActual)) {
                        diaActual = dia;
                        writer.write("\n" + dia + "\n");
                        writer.write("-------------------------------\n");
                    }
                    writer.write(String.format("%-12s | %s %s\n", tramo, curso, asig));
                }

                if (!exit) {
                    System.out.println("No se ha encontrado el horario de ese profesor");
                } else {
                    System.out.printf("\nHorario generado con éxito en el archivo \"%s\".", archivo.getFileName());
                }
            }

        } catch (SQLException | IOException e) {
            System.out.printf("Error: %s\n", e.getMessage());
        }
    }

}

/*
Me ejecuta pero, la tabla no me sale como tiene que ser, porque no consigo colocarla de manera horizontal.
 */
```

### `ExamFiles/Exercise5.txt`

```java
Horario del profesor: EPM

LUNES
-------------------------------
08:15:00-09:15:00 | DAM 1A PROG
09:15:00-10:15:00 | DAM 1A PROG
10:15:00-11:15:00 | DAM 2A ACDAT
11:45:00-12:45:00 | DAM 2A PROY
12:45:00-13:45:00 | DAM 2A PROY

MARTES
-------------------------------
08:15:00-09:15:00 | DAM 1A PROG
09:15:00-10:15:00 | DAM 1A PROG
10:15:00-11:15:00 | DAM 1A PROG

MIERCOLES
-------------------------------
08:15:00-09:15:00 | DAM 2A ACDAT
09:15:00-10:15:00 | DAM 1A PROG
10:15:00-11:15:00 | DAM 1A PROG
11:45:00-12:45:00 | DAM 1A @BADA

JUEVES
-------------------------------
09:15:00-10:15:00 | DAM 2A ACDAT

VIERNES
-------------------------------
09:15:00-10:15:00 | DAM 1A @BADA
10:15:00-11:15:00 | DAM 1A @BADA
11:45:00-12:45:00 | DAM 1A PROG
12:45:00-13:45:00 | DAM 1A DIG
13:45:00-14:45:00 | DAM 2A ACDAT
```

## Relaciones

- [[01 - Ficheros]] — teoría del Tema 1 (directorios, texto, binarios, objetos, acceso aleatorio y XML).
- [[01.4 - Ejercicios 1 Ficheros binarios de objetos]] · [[01.5 - Ejercicios 1 Ficheros de acceso aleatorio]] · [[01.6 - Ejercicios 1 Ficheros JSON y XML]]
- Otros exámenes de 2025-26: [[Examen 2025-26 - AD MongoDB (2T)]]
