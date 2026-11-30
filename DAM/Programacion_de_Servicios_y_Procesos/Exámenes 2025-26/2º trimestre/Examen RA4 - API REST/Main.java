import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ApiService api = new ApiService();

        System.out.print("Introduce el nombre completo de la casa: ");
        String busqueda = sc.nextLine();

        Thread.ofVirtual().start(() -> {
            try {
                FounderInfo resultado = api.getFounderInfo(busqueda);

                System.out.println("\nResultado");
                System.out.println(resultado);

            } catch (Exception e) {
                System.err.printf("\nError %s", e.getMessage());
            }
        });

        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            System.err.printf("\nError %s", e.getMessage());

        }
    }
}