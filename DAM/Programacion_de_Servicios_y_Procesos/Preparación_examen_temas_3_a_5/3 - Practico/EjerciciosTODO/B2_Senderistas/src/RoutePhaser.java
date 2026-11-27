import java.util.concurrent.Phaser;

// Phaser de la ruta: anuncia el final de cada etapa y termina tras la última
public class RoutePhaser extends Phaser {

    private final int stages;
    private final Clock clock;

    public RoutePhaser(int stages, Clock clock) {
        super(1);
        this.stages = stages;
        this.clock = clock;
    }

    @Override
    protected boolean onAdvance(int phase, int registeredParties) {
        System.out.printf("[%s] === Etapa %d completada por el grupo (%d senderistas) ===\n",
                clock.now(), phase + 1, registeredParties);
        return phase == stages - 1 || registeredParties == 0;
    }

}
