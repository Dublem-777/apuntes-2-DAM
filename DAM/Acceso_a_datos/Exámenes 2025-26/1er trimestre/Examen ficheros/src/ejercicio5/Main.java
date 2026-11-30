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