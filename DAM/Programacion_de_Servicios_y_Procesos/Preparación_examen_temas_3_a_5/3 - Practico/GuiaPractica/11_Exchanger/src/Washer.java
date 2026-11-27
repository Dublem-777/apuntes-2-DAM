import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Exchanger;
import java.util.concurrent.TimeUnit;

// Fregador: llena una bandeja y la cambia por la vacía del secador
public class Washer implements Runnable {

    private final Exchanger<List<Integer>> exchanger;
    private final int traySize;
    private final int trays;
    private final Clock clock;

    public Washer(Exchanger<List<Integer>> exchanger, int traySize, int trays, Clock clock) {
        this.exchanger = exchanger;
        this.traySize = traySize;
        this.trays = trays;
        this.clock = clock;
    }

    @Override
    public void run() {
        List<Integer> tray = new ArrayList<>();
        int plate = 0;
        try {
            for (int t = 0; t < trays; t++) {
                while (tray.size() < traySize) {
                    TimeUnit.MILLISECONDS.sleep(400);
                    plate++;
                    tray.add(plate);
                }
                System.out.printf("[%s] Fregador: bandeja llena %s, la cambio\n", clock.now(), tray);
                // Da la llena y recibe la vacía del secador (espera si el secador aún no ha llegado)
                tray = exchanger.exchange(tray);
            }
        } catch (InterruptedException e) {
            System.out.println("Fregador interrumpido");
        }
    }

}
