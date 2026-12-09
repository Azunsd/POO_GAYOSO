import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.HashSet;
import java.util.Set;

public class ProtocolServer {
    private static final int PUERTO = 8080;
    private static final Set<String> usuarios = new HashSet<>();

    public static void main(String[] args) throws IOException {
        try (ServerSocket server = new ServerSocket(PUERTO)) {
            System.out.println("Servidor de protocolo listo en puerto " + PUERTO);
            while (true) {
                try (Socket socket = server.accept();
                     BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                     PrintWriter out = new PrintWriter(socket.getOutputStream(), true)) {
                    boolean conectado = false;
                    String usuario = null;
                    String linea;
                    boolean salir = false;
                    while (!salir && (linea = in.readLine()) != null) {
                        try {
                            Command comando = ProtocolParser.parse(linea);
                            switch (comando.getNombre()) {
                                case "CONNECT":
                                    usuario = comando.getArgumento();
                                    synchronized (usuarios) {
                                        if (usuarios.contains(usuario)) {
                                            out.println("401 ERROR: usuario ya registrado");
                                        } else {
                                            usuarios.add(usuario);
                                            conectado = true;
                                            out.println("200 OK");
                                        }
                                    }
                                    break;
                                case "JOIN":
                                    out.println("JOINED " + comando.getArgumento());
                                    break;
                                case "MSG":
                                    if (!conectado) out.println("401 ERROR: primero CONNECT");
                                    else out.println("MSG " + usuario + ": " + comando.getArgumento());
                                    break;
                                case "QUIT":
                                    out.println("BYE");
                                    salir = true;
                                    break;
                                default:
                                    out.println("ERROR: comando no válido");
                            }
                        } catch (IllegalArgumentException e) {
                            out.println("ERROR: " + e.getMessage());
                        }
                    }
                    if (usuario != null) {
                        synchronized (usuarios) { usuarios.remove(usuario); }
                    }
                }
            }
        }
    }
}
