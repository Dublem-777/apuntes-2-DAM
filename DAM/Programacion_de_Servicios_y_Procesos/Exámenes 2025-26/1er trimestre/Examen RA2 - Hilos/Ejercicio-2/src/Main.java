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


