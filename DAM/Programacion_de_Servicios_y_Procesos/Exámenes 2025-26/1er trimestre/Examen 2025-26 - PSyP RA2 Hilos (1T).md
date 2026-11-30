---
asignatura: PSyP
tema: 3
convocatoria: 2025-26 · 1.er trimestre
tipo: examen
fecha: 2025-12-11
tags:
  - DAM/examen
  - DAM/psyp/hilos
---

# Examen 2025-26 · PSyP · RA2 · Hilos

> [!info] Origen
> [[DAM/Programacion_de_Servicios_y_Procesos/Indice|Programación de Servicios y Procesos]] · Examen real del curso **2025-26** · **1.er trimestre** · RA2
> **Módulo del año pasado:** PSPRO
> **Fecha:** 11/12/2025 (fecha de la foto)
> **Archivos:** `Exámenes 2025-26/1er trimestre/Examen RA2 - Hilos/`

> [!warning] Solución de un compañero, sin corregir
> El código es lo que entregó un compañero del curso pasado, **no** la corrección del profesor: puede tener fallos o estar incompleto. Se guarda tal cual, sin retocar.

## Enunciado

Solo está la **página 2 de 2**, y la cabecera es del curso 2024-2025: falta el principio del ejercicio 1 (alumnos que hacen un test y un profesor que da la salida). El ejercicio 2 es el parking «Baldomero». La solución usa `CountDownLatch`, `CyclicBarrier` y `Semaphore`.

![[examen-2025-26-psyp-ra2-enunciado-1.jpg]]

## Código entregado

### `Ejercicio-1/src/Alumno.java`

```java
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;
import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.CyclicBarrier;

public class Alumno implements Runnable {
    private final int idAlumno;
    private final CountDownLatch alumCount;
    private final CyclicBarrier b1;
    private final CyclicBarrier b2;
    private final LocalTime hora = LocalTime.now();
    private final Random random = new Random();
    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");


    public Alumno(int idAlumno, CountDownLatch alumCount, CyclicBarrier b1, CyclicBarrier b2) {
        this.idAlumno = idAlumno;
        this.alumCount = alumCount;
        this.b1 = b1;
        this.b2 = b2;
    }

    public void realizarTest(int numTest) {
        int timempoAlum = 1000 + random.nextInt(2001);
        try {
            Thread.sleep(timempoAlum);
        } catch (InterruptedException e) {
            System.err.println("Error: Se ha interrrumpido la tarea del hilo.");
        }
        System.out.printf("\n[%s]-Alumno-%2d : Ha terminado el test del tema %d.", hora.format(formatter), idAlumno, numTest);
    }

    @Override
    public void run() {
        try {
            System.out.printf("\n[%s]-Alumno-%2d : Llegando al examen...", hora.format(formatter), idAlumno);
            alumCount.await();

            realizarTest(1);
            b1.await();

            realizarTest(2);
            b2.await();

            realizarTest(3);
            System.out.printf("\n[%s]-Alumno-%2d : Ha terminado el test y se lo ha entregaado al profesor.", hora.format(formatter), idAlumno);
        } catch (InterruptedException | BrokenBarrierException e) {
            System.err.println("Error: Se ha interrrumpido la tarea del hilo.");
        }
    }
}
```

### `Ejercicio-1/src/Main.java`

```java
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.CyclicBarrier;

public class Main {
    private static final int NUM_ALUM = 10;

    static void main() {
        Random random = new Random();
        LocalTime hora = LocalTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");

        CountDownLatch examen = new CountDownLatch(1);
        CyclicBarrier b1 = new CyclicBarrier(NUM_ALUM, () -> {
            System.out.println("\n\n\tComenzando el test del tema 2.");
        });
        CyclicBarrier b2 = new CyclicBarrier(NUM_ALUM, () -> {
            System.out.println("\n\n\tComenzado el test del tema 3.");
        });

        for (int i = 1; i <= NUM_ALUM; i++) {
            new Thread(new Alumno(i, examen, b1, b2)).start();
        }


        try {
            int timepoProf = 2000 + random.nextInt(2001);
            Thread.sleep(timepoProf);
            System.out.printf("\n[%s]-Profesor: Comineza el examen.\n", hora.format(formatter));
            System.out.println("\n\tComineza el test del tema 1.");
            examen.countDown();
        } catch (InterruptedException e) {
            System.err.println("Error: El hilo ha sido interrumpido.");
        }
    }
}
```

### `Ejercicio-2/src/Main.java`

```java
import java.util.Random;

public class Main {
    private static final int NUM_COCHES = 30;

    static void main() {
        Parking parking = new Parking();
        Random random = new Random();

        for (int i = 1; i <= NUM_COCHES; i++) {
            new Thread(new Vehiculo(i, parking)).start();
            try {
                int tiempoLlegada = random.nextInt(2001);
                Thread.sleep(tiempoLlegada);
            } catch (InterruptedException e) {
                System.err.println("Error: El hilo se ha introducido.");
            }
        }
    }
}
```

### `Ejercicio-2/src/Parking.java`

```java
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;
import java.util.concurrent.Semaphore;

public class Parking {
    private static final int NUM_PLAZA = 5;
    private final Semaphore semaforo = new Semaphore(NUM_PLAZA, true);
    private final boolean[] plazasDisp = new boolean[NUM_PLAZA];
    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");
    private final Random random = new Random();
    private int coches = 0;

    public void entrarParking(int idVehiculo) {
        int totalVehiculoParking = 0;
        int plazaAsig = -1;

        try {
            System.out.printf("\n[%s]-Vehiculo-%2d: Llega a la entrada del Parking", LocalTime.now().format(formatter), idVehiculo);

            semaforo.acquire();

            synchronized (this) {
                coches++;
                totalVehiculoParking = coches;

                for (int i = 0; i < NUM_PLAZA; i++) {
                    if (!plazasDisp[i]) {
                        plazasDisp[i] = true;
                        plazaAsig = i + 1;
                    }
                }
            }

            System.out.printf("\n[%s]-Vehiculo-%2d: Entra en el parking. (Vehiculos Totales hoy: %d)", LocalTime.now().format(formatter), idVehiculo, totalVehiculoParking);
            System.out.printf("\n[%s]-Vehiculo-%2d: Aparcando en la plaza Nº%d", LocalTime.now().format(formatter), idVehiculo, plazaAsig);

            int tiempoAparca = 2000 + random.nextInt(2001);
            Thread.sleep(tiempoAparca);

            salirParking(idVehiculo, plazaAsig);

        } catch (InterruptedException e) {
            System.err.println("Error: El hilo ha sido interrumpido.");
        }
    }


    public void salirParking(int idVehiculo, int plaza) {
        synchronized (this) {
            plazasDisp[plaza - 1] = false;
        }

        System.out.printf("\n[%s]-Vehiculo-%2d: Sale del parking plaza Nº%d esta libre.\n", LocalTime.now().format(formatter), idVehiculo, plaza);

        semaforo.release();
    }
}
```

### `Ejercicio-2/src/Vehiculo.java`

```java
public class Vehiculo implements  Runnable{
    private final int idVehiculo;
    private final Parking parking;

    public Vehiculo(int idVehiculo, Parking parking){
        this.idVehiculo = idVehiculo;
        this.parking = parking;
    }

    @Override
    public void run() {
        parking.entrarParking(idVehiculo);
    }
}
```

## Relaciones

- [[03 - Gestión de hilos#3.2 La clase Thread]] · [[03 - Gestión de hilos#3.3 La interfaz Runnable]] · [[03 - Gestión de hilos#3.6 Dormir un hilo]] · [[03 - Gestión de hilos#3.7 Esperar la finalización de un hilo]]
- [[3.E - Ejercicios del Tema 3]]
- Otros exámenes de 2025-26: [[Examen 2025-26 - PSyP RA1 Procesos (1T)]] · [[Examen 2025-26 - PSyP RA3 Sockets (2T)]] · [[Examen 2025-26 - PSyP RA4 API REST (2T)]]
