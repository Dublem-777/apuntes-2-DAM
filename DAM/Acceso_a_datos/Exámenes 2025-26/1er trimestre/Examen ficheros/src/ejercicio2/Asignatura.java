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
