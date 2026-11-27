import java.util.concurrent.Phaser;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;

// Senderista: hace etapas y espera al grupo al final de cada una. Puede retirarse o unirse tarde
public class Hiker implements Runnable {

    private final Phaser route;
    private final int stages;
    // Última etapa que hará (si es menor que stages, se retira al acabarla)
    private final int lastStage;
    // true si se une más tarde: se registra él mismo al arrancar
    private final boolean late;
    private final Clock clock;

    public Hiker(Phaser route, int stages, int lastStage, boolean late, Clock clock) {
        this.route = route;
        this.stages = stages;
        this.lastStage = lastStage;
        this.late = late;
        this.clock = clock;
        if (!late) {
            route.register();
        }
    }

    @Override
    public void run() {
        String name = Thread.currentThread().getName();
        // El que llega tarde se registra ahora: register() devuelve la etapa en curso (negativo si ya acabó)
        int firstStage = late ? route.register() : 0;
        if (firstStage < 0) {
            System.out.printf("[%s] %s llega tarde: la ruta ya ha terminado\n", clock.now(), name);
            return;
        }
        if (late) {
            System.out.printf("[%s] %s se une al grupo en la etapa %d\n", clock.now(), name, firstStage + 1);
        }
        try {
            for (int stage = firstStage; stage < lastStage; stage++) {
                TimeUnit.SECONDS.sleep(ThreadLocalRandom.current().nextInt(1, 3));
                System.out.printf("[%s] %s termina la etapa %d\n", clock.now(), name, stage + 1);
                if (stage == lastStage - 1 && lastStage < stages) {
                    System.out.printf("[%s] %s se retira\n", clock.now(), name);
                    route.arriveAndDeregister();
                } else {
                    route.arriveAndAwaitAdvance();
                }
            }
        } catch (InterruptedException e) {
            System.out.printf("[%s] %s interrumpido\n", clock.now(), name);
        }
    }

}
