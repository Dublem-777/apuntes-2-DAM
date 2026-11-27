// Friegaplatos que apunta en el contador compartido cada plato que friega
public class Washer implements Runnable {

    private final PlateCounter counter;
    private final int plates;

    public Washer(PlateCounter counter, int plates) {
        this.counter = counter;
        this.plates = plates;
    }

    @Override
    public void run() {
        for (int i = 0; i < plates; i++) {
            counter.add();
        }
    }

}
