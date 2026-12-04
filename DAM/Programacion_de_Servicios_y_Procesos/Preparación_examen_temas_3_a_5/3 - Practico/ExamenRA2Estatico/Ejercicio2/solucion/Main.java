import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;
import java.util.concurrent.Semaphore;
import java.util.concurrent.locks.ReentrantLock;

public class Main {

    private static final int SPOTS = 5;
    private static final int VEHICLES = 30;

    // (1) declara el objeto que deja entrar como mucho a SPOTS vehículos a la vez (por orden de llegada)
    private static final Semaphore entrance = new Semaphore(SPOTS, true);
    // (2) declara el cerrojo que protege las plazas y el contador del día
    private static final ReentrantLock lock = new ReentrantLock();

    // Plazas ocupadas (true = ocupada) y vehículos que han entrado hoy. Solo se tocan con el cerrojo cogido
    private static final boolean[] taken = new boolean[SPOTS];
    private static int enteredToday = 0;

    private static final DateTimeFormatter FORMAT = DateTimeFormatter.ofPattern("HH:mm:ss");
    private static final Random random = new Random();

    // Muestra la hora, el nombre del hilo que lo ejecuta y el mensaje
    private static void log(String message) {
        System.out.printf("[%s] %s: %s%n", LocalTime.now().format(FORMAT), Thread.currentThread().getName(), message);
    }

    // Simula un trabajo: duerme el hilo actual entre min y max milisegundos
    private static void work(int min, int max) throws InterruptedException {
        Thread.sleep(min + random.nextInt(max - min + 1));
    }

    // Busca la primera plaza libre y la marca como ocupada. Se llama con el cerrojo cogido
    private static int takeFreeSpot() {
        for (int i = 0; i < SPOTS; i++) {
            if (!taken[i]) {
                taken[i] = true;
                return i;
            }
        }
        return -1;   // no pasa nunca: el semáforo solo deja entrar si hay plaza
    }

    // Lo que hace cada vehículo: llega, espera plaza, entra, aparca y sale
    private static void park() {
        try {
            log("llega a la entrada del parking");
            // (3) espera a que haya una plaza libre
            entrance.acquire();
            try {
                int spot;
                int total;
                // (4) con el cerrojo cogido: cuenta el vehículo y ocupa una plaza libre
                lock.lock();
                try {
                    enteredToday++;
                    total = enteredToday;
                    spot = takeFreeSpot();
                } finally {
                    lock.unlock();
                }
                log("entra en el parking (vehículos hoy: " + total + ")");
                log("aparca en la plaza " + (spot + 1));
                work(2000, 4000);
                // (5) con el cerrojo cogido: deja la plaza libre
                lock.lock();
                try {
                    taken[spot] = false;
                } finally {
                    lock.unlock();
                }
                log("sale del parking y deja libre la plaza " + (spot + 1));
            } finally {
                // (6) abre la entrada al siguiente que espera, pase lo que pase
                entrance.release();
            }
        } catch (InterruptedException e) {
            log("se cansa de esperar y se va");
        }
    }

    public static void main(String[] args) throws InterruptedException {
        for (int i = 1; i <= VEHICLES; i++) {
            // (7) crea y arranca el hilo "Vehículo i" que ejecute park() y espera de 0 a 2 s hasta el siguiente
            new Thread(Main::park, "Vehículo " + i).start();
            work(0, 2000);
        }
    }

}
