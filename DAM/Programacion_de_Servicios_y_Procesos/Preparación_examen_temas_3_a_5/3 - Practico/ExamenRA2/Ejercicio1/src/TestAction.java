// Acción de la barrera: la ejecuta el último alumno en terminar un test, justo antes de que se abra la barrera
public class TestAction implements Runnable {

    private final Clock clock;
    // Número del test que empieza cuando se abre la barrera (el 1 lo da el profesor)
    private int nextTest = 2;

    public TestAction(Clock clock) {
        this.clock = clock;
    }

    @Override
    public void run() {
        System.out.printf("[%s] ===== Todos han terminado: comienza el test del tema %d (lo anuncia %s) =====\n",
                clock.now(), nextTest, Thread.currentThread().getName());
        nextTest++;
    }

}
