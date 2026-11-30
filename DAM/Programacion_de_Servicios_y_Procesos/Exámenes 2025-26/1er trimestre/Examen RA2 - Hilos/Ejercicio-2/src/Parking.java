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
