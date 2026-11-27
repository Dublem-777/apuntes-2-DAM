public class Main {

    public static void main(String[] args) throws InterruptedException {
        // Lo compartido se crea UNA vez aquí y se pasa por el constructor
        Clock clock = new Clock();

        Thread[] cooks = {
                new Thread(new Cook("la tortilla", clock), "Cocinero 1"),
                new Thread(new Cook("el gazpacho", clock), "Cocinero 2"),
                new Thread(new Cook("la paella", clock), "Cocinero 3")
        };
        for (Thread cook : cooks) {
            cook.start();
        }

        // El principal espera a que acaben TODOS antes de seguir
        for (Thread cook : cooks) {
            cook.join();
        }
        System.out.printf("[%s] Todos los platos están listos: se abre el comedor\n", clock.now());
    }

}
