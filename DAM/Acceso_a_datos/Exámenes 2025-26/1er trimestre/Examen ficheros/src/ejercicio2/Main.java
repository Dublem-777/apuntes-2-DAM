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