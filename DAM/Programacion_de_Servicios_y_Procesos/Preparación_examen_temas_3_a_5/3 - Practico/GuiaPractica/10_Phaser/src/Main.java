public class Main {

    public static void main(String[] args) {
        Clock clock = new Clock();
        String[] phaseNames = {"fregar", "secar", "guardar"};
        KitchenPhaser phaser = new KitchenPhaser(phaseNames, clock);

        new Thread(new Helper(phaser, phaseNames, 3, clock), "Pinche 1").start();
        new Thread(new Helper(phaser, phaseNames, 3, clock), "Pinche 2").start();
        // Este solo friega: se da de baja al terminar la primera fase
        new Thread(new Helper(phaser, phaseNames, 1, clock), "Pinche 3").start();

        // El principal ya ha registrado a todos: se quita para no bloquear la fase 0
        phaser.arriveAndDeregister();
    }

}
