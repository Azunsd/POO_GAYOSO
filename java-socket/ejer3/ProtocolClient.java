import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class ProtocolClient {
    public static void main(String[] args) throws IOException {
        try (Socket socket = new Socket("localhost", 8080);
             BufferedReader teclado = new BufferedReader(new InputStreamReader(System.in));
             BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
             PrintWriter out = new PrintWriter(socket.getOutputStream(), true)) {
            System.out.println("Ingrese comandos: CONNECT usuario | JOIN sala | MSG texto | QUIT");
            String linea;
            while ((linea = teclado.readLine()) != null) {
                out.println(linea);
                String respuesta = in.readLine();
                System.out.println("Servidor: " + respuesta);
                if ("QUIT".equalsIgnoreCase(linea.trim())) break;
            }
        }
    }
}
