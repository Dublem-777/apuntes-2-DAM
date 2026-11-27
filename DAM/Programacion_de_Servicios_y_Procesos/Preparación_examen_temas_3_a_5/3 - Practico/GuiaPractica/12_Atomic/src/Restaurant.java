import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.LongAdder;

// Datos compartidos del restaurante sin ningún cerrojo: todo con clases atómicas
public class Restaurant {

    // Contador que se lee a menudo: AtomicInteger
    private final AtomicInteger brokenPlates = new AtomicInteger(0);
    // Suma que se escribe muchísimo y se lee al final: LongAdder
    private final LongAdder tips = new LongAdder();
    // Bandera para que el aviso se dé UNA sola vez
    private final AtomicBoolean managerWarned = new AtomicBoolean(false);
    private final Clock clock;

    public Restaurant(Clock clock) {
        this.clock = clock;
    }

    public void breakPlate(String waiter) {
        // Suma 1 y devuelve el valor NUEVO, todo de una vez (CAS)
        int total = brokenPlates.incrementAndGet();
        System.out.printf("[%s] %s rompe un plato (rotos: %d)\n", clock.now(), waiter, total);
        // Solo el primero que consiga cambiar false → true da el aviso
        if (managerWarned.compareAndSet(false, true)) {
            System.out.printf("[%s] %s avisa al encargado del primer plato roto\n", clock.now(), waiter);
        }
    }

    public void addTip(int euros) {
        tips.add(euros);
    }

    public int getBrokenPlates() {
        return brokenPlates.get();
    }

    public long getTips() {
        return tips.sum();
    }

}
