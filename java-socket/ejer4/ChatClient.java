import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class ChatClient {
    public static void main(String[] args) throws IOException {
        try (Socket socket = new Socket("localhost", 8080);
             BufferedReader teclado = new BufferedReader(new InputStreamReader(System.in));
             BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
             PrintWriter out = new PrintWriter(socket.getOutputStream(), true)) {
            Thread receptor = new Thread(() -> {
                try {
                    String respuesta;
                    while ((respuesta = in.readLine()) != null) System.out.println(respuesta);
                } catch (IOException e) {
                    System.out.println("Conexión cerrada.");
                }
            });
            receptor.setDaemon(true);
            receptor.start();

            System.out.println("Comandos: CONNECT usuario | JOIN sala | MSG texto | QUIT");
            String linea;
            while ((linea = teclado.readLine()) != null) {
                out.println(linea);
                if ("QUIT".equalsIgnoreCase(linea.trim())) break;
            }
        }
    }
}
