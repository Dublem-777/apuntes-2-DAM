import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;

public class ManejoCliente implements Runnable {
    private final Socket socket;

    public ManejoCliente(Socket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {
        int n, sum;
        List<Integer> nums = new ArrayList<>();

        try (BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

            if ("request".equals(in.readLine())) {
                out.println("ready");
                int cant = Integer.parseInt(in.readLine());
                sum = 0;

                for (int i = 0; i < cant; i++) {
                    n = Integer.parseInt(in.readLine());
                    nums.add(n);
                    sum += n;
                }
                System.out.printf("[Servidor] - Cantidad enviada: %d", cant);
                System.out.printf("\n[Servidor] - Lista enviada: %s", nums);
                System.out.printf("\n[Servidor] - Suma recibida: %s\n", sum);
                out.println(sum);
            }

            if ("bye".equals(in.readLine())) {
                socket.close();
            }
        } catch (Exception e) {
            try {
                socket.close();
            } catch (IOException eo) {
                System.err.printf("\nError: %s", eo.getMessage());
            }
        }
    }
}
