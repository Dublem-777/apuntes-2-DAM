// Acción de la barrera: la ejecuta UNA vez el último hilo en llegar, antes de abrirla
public class RoundAction implements Runnable {

    private final Clock clock;
    private int round = 0;

    public RoundAction(Clock clock) {
        this.clock = clock;
    }

    @Override
    public void run() {
        round++;
        System.out.printf("[%s] === Ronda %d terminada: todas las mesas limpias ===\n", clock.now(), round);
    }

}
