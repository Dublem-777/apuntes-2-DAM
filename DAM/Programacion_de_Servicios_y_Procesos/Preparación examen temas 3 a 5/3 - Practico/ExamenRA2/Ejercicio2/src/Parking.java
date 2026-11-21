import java.util.concurrent.Semaphore;
import java.util.concurrent.locks.ReentrantLock;

// Parking: el semáforo controla CUÁNTOS coches hay dentro; el cerrojo protege QUÉ plazas están ocupadas y el contador
public class Parking {

    private final Semaphore entrance;
    private final ReentrantLock lock = new ReentrantLock();
    private final boolean[] occupied;
    private final Clock clock;
    private int vehiclesToday = 0;

    public Parking(int spots, Clock clock) {
        // Modo justo (true): la barrera de entrada se abre a los coches en el orden en que llegaron
        this.entrance = new Semaphore(spots, true);
        this.occupied = new boolean[spots];
        this.clock = clock;
    }

    // El coche espera en la entrada hasta que haya plaza; devuelve el número de la plaza que le toca (1..N)
    public int enter(String vehicle) throws InterruptedException {
        System.out.printf("[%s] %s llega a la entrada del parking\n", clock.now(), vehicle);
        entrance.acquire();
        lock.lock();
        try {
            vehiclesToday++;
            int spot = takeFreeSpot();
            System.out.printf("[%s] %s entra en el parking (vehículos que han entrado hoy: %d)\n",
                    clock.now(), vehicle, vehiclesToday);
            return spot;
        } finally {
            lock.unlock();
        }
    }

    // El coche deja su plaza y libera un permiso del semáforo: entra el primero que estuviera esperando
    public void leave(String vehicle, int spot) {
        lock.lock();
        try {
            occupied[spot - 1] = false;
            System.out.printf("[%s] %s sale del parking: la plaza %d queda libre\n", clock.now(), vehicle, spot);
        } finally {
            lock.unlock();
        }
        entrance.release();
    }

    // Busca la PRIMERA plaza libre y la ocupa. Solo se llama con el cerrojo cogido
    private int takeFreeSpot() {
        for (int i = 0; i < occupied.length; i++) {
            if (!occupied[i]) {
                occupied[i] = true;
                return i + 1;
            }
        }
        // No debería pasar nunca: el semáforo solo deja entrar si hay alguna plaza libre
        throw new IllegalStateException("No hay plazas libres");
    }

}
