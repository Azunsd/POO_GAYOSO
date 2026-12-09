public class ProtocolParser {
    public static Command parse(String linea) {
        if (linea == null || linea.trim().isEmpty()) {
            throw new IllegalArgumentException("El comando no puede estar vacío.");
        }

        String texto = linea.trim();
        int espacio = texto.indexOf(' ');
        String nombre = (espacio == -1 ? texto : texto.substring(0, espacio)).toUpperCase();
        String argumento = (espacio == -1 ? "" : texto.substring(espacio + 1).trim());

        switch (nombre) {
            case "CONNECT":
                if (argumento.isEmpty() || argumento.contains(" ")) {
                    throw new IllegalArgumentException("Uso correcto: CONNECT <username>");
                }
                break;
            case "JOIN":
                if (argumento.isEmpty() || argumento.contains(" ")) {
                    throw new IllegalArgumentException("Uso correcto: JOIN <nombre_sala>");
                }
                break;
            case "MSG":
                if (argumento.isEmpty()) {
                    throw new IllegalArgumentException("Uso correcto: MSG <texto>");
                }
                break;
            case "QUIT":
                if (!argumento.isEmpty()) {
                    throw new IllegalArgumentException("QUIT no lleva argumentos.");
                }
                break;
            default:
                throw new IllegalArgumentException("Comando desconocido: " + nombre);
        }
        return new Command(nombre, argumento);
    }
}
