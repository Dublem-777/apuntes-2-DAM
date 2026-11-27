public class Main {

    private static final int SINKS = 2;
    private static final int HELPERS = 5;

    public static void main(String[] args) {
        Clock clock = new Clock();
        Kitchen kitchen = new Kitchen(SINKS, clock);
        for (int i = 1; i <= HELPERS; i++) {
            new Thread(new Helper(kitchen), "Pinche " + i).start();
        }
    }

}
