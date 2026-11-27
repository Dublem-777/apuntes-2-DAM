import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;

// Fregador: friega rápido y deja cada plato en la bandeja
public class Washer implements Runnable {

    private final Tray tray;
    private final int plates;

    public Washer(Tray tray, int plates) {
        this.tray = tray;
        this.plates = plates;
    }

    @Override
    public void run() {
        try {
            for (int plate = 1; plate <= plates; plate++) {
                TimeUnit.MILLISECONDS.sleep(ThreadLocalRandom.current().nextInt(200, 501));
                tray.put(plate);
            }
        } catch (InterruptedException e) {
            System.out.println("Fregador interrumpido");
        }
    }

}
