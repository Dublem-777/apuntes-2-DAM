import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.LongAdder;

// Números del servicio que tocan muchos hilos a la vez, sin ningún cerrojo: todo atómico (Tema 6)
public class ServiceStats {

    // Número de comanda: lo piden los 3 cocineros a la vez y no se puede repetir
    private final AtomicInteger orders = new AtomicInteger(0);
    // Copas rotas: se lee en cada mensaje, por eso AtomicInteger y no LongAdder
    private final AtomicInteger brokenGlasses = new AtomicInteger(0);
    // Para que el aviso al encargado se dé UNA sola vez
    private final AtomicBoolean managerWarned = new AtomicBoolean(false);
    // Propinas: se suman muchas veces y solo se leen al cierre → LongAdder
    private final LongAdder tips = new LongAdder();
    private final Clock clock;

    public ServiceStats(Clock clock) {
        this.clock = clock;
    }

    // Suma 1 y devuelve el valor NUEVO en una sola operación (CAS): dos cocineros nunca reciben el mismo número
    public int nextOrder() {
        return orders.incrementAndGet();
    }

    public void breakGlass(String waiter) {
        // Se usa el valor devuelto en el mensaje: un get() aparte podría ver ya la copa de otro camarero
        int total = brokenGlasses.incrementAndGet();
        System.out.printf("[%s] %s rompe una copa (rotas: %d)\n", clock.now(), waiter, total);
        // Comprobar y cambiar van JUNTOS: solo el primero que pase false → true da el aviso
        if (managerWarned.compareAndSet(false, true)) {
            System.out.printf("[%s] %s avisa al encargado de la primera copa rota\n", clock.now(), waiter);
        }
    }

    public void addTip(int euros) {
        tips.add(euros);
    }

    public int getOrders() {
        return orders.get();
    }

    public int getBrokenGlasses() {
        return brokenGlasses.get();
    }

    // sum() junta todas las celdas del LongAdder
    public long getTips() {
        return tips.sum();
    }

}
