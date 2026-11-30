import java.util.concurrent.Phaser;

// Phaser del cierre de cocina: anuncia cada fase y termina tras la última
public class KitchenPhaser extends Phaser {

    private final String[] phaseNames;
    private final Clock clock;

    public KitchenPhaser(String[] phaseNames, Clock clock) {
        // Se registra el hilo principal (1) para que ninguna fase se cierre antes de apuntar a todos
        super(1);
        this.phaseNames = phaseNames;
        this.clock = clock;
    }

    // Lo ejecuta el último en llegar a cada fase; si devuelve true, el Phaser termina
    @Override
    protected boolean onAdvance(int phase, int registeredParties) {
        System.out.printf("[%s] === Cierre: fase «%s» terminada (siguen %d) ===\n",
                clock.now(), phaseNames[phase], registeredParties);
        return phase == phaseNames.length - 1 || registeredParties == 0;
    }

}
