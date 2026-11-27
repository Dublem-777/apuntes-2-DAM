import java.util.concurrent.CountDownLatch;

public class Main {

    private static final int COOKS = 3;

    public static void main(String[] args) {
        Clock clock = new Clock();
        // Señal de salida: una sola persona (el jefe) la da
        CountDownLatch startSignal = new CountDownLatch(1);
        // Platos listos: hay que esperar a COOKS cosas
        CountDownLatch dishesReady = new CountDownLatch(COOKS);

        new Thread(new HeadChef(startSignal, dishesReady, clock), "Jefe").start();
        for (int i = 1; i <= COOKS; i++) {
            new Thread(new Cook(startSignal, dishesReady, clock), "Cocinero " + i).start();
        }
    }

}
