import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class ClientHandler implements Runnable {
    private final Socket socket;

    public ClientHandler(Socket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {
        try (Socket cliente = socket;
             BufferedReader in = new BufferedReader(new InputStreamReader(cliente.getInputStream()));
             PrintWriter out = new PrintWriter(cliente.getOutputStream(), true)) {

            String linea;
            while ((linea = in.readLine()) != null) {
                if ("SALIR".equalsIgnoreCase(linea.trim())) {
                    break;
                }
                out.println("PROCESADO: " + linea);
            }
        } catch (IOException e) {
            System.err.println("Cliente desconectado: " + e.getMessage());
        }
    }
}
