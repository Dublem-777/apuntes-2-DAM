import java.util.concurrent.Phaser;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;

// Pinche que hace las fases del cierre (fregar, secar, guardar); alguno se va antes de terminar
public class Helper implements Runnable {

    private final Phaser phaser;
    private final String[] phaseNames;
    // Número de fases que hace antes de irse a casa
    private final int phasesToDo;
    private final Clock clock;

    public Helper(Phaser phaser, String[] phaseNames, int phasesToDo, Clock clock) {
        this.phaser = phaser;
        this.phaseNames = phaseNames;
        this.phasesToDo = phasesToDo;
        this.clock = clock;
        // Se registra al crearlo (en el hilo principal), antes de que arranque ningún hilo
        phaser.register();
    }

    @Override
    public void run() {
        String name = Thread.currentThread().getName();
        try {
            for (int phase = 0; phase < phasesToDo; phase++) {
                TimeUnit.SECONDS.sleep(ThreadLocalRandom.current().nextInt(1, 3));
                System.out.printf("[%s] %s termina de %s\n", clock.now(), name, phaseNames[phase]);
                if (phase == phasesToDo - 1 && phasesToDo < phaseNames.length) {
                    // Llega a la fase y se da de baja: en las siguientes ya no le esperan
                    System.out.printf("[%s] %s se va a casa\n", clock.now(), name);
                    phaser.arriveAndDeregister();
                } else {
                    phaser.arriveAndAwaitAdvance();
                }
            }
        } catch (InterruptedException e) {
            System.out.printf("[%s] %s interrumpido\n", clock.now(), name);
        }
    }

}
