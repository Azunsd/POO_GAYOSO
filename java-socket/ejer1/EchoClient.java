import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class EchoClient {
    public static void main(String[] args) throws IOException {
        try (Socket socket = new Socket("localhost", 8080);
             BufferedReader teclado = new BufferedReader(new InputStreamReader(System.in));
             BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
             PrintWriter out = new PrintWriter(socket.getOutputStream(), true)) {

            System.out.println("Conectado. Escriba un mensaje (CHAO para salir):");
            String mensaje;
            while ((mensaje = teclado.readLine()) != null) {
                out.println(mensaje);
                if ("CHAO".equalsIgnoreCase(mensaje)) {
                    break;
                }
                System.out.println("Servidor: " + in.readLine());
            }
        }
    }
}
