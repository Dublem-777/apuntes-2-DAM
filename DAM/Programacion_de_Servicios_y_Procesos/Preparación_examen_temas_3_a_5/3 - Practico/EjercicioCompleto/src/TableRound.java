// Acción de la barrera de los camareros: la ejecuta el último en llegar, una vez por ronda
public class TableRound implements Runnable {

    private final Clock clock;
    private int round = 0;

    public TableRound(Clock clock) {
        this.clock = clock;
    }

    @Override
    public void run() {
        round++;
        System.out.printf("[%s] === Ronda %d de mesas montada ===\n", clock.now(), round);
    }

}
