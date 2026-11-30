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