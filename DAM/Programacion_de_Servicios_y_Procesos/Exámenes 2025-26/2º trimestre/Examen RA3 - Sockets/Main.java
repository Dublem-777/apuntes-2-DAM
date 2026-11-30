public class Main {
    static void main() {
        new Thread(new Servidor()).start();

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            System.err.printf("\nError: %s", e.getMessage());
        }

        new Thread(new Cliente()).start();
    }
}