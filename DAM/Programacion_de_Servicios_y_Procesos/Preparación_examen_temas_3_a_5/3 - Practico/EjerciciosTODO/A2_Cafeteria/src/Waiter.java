// Camarero: prepara varios cafés en la barra
public class Waiter implements Runnable {

    private final CoffeeBar bar;
    private final int coffees;

    public Waiter(CoffeeBar bar, int coffees) {
        this.bar = bar;
        this.coffees = coffees;
    }

    @Override
    public void run() {
        String name = Thread.currentThread().getName();
        try {
            for (int i = 0; i < coffees; i++) {
                bar.makeCoffee(name);
            }
        } catch (InterruptedException e) {
            System.out.println(name + " interrumpido");
        }
    }

}
