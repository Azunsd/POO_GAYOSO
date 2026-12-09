class Contador {

    private int valor = 0;

    public synchronized void incrementar() {
        valor++;
    }

    public int getValor() {
        return valor;
    }
}

class Incrementador extends Thread {

    private final Contador contador;

    public Incrementador(Contador contador) {
        this.contador = contador;
    }

    @Override
    public void run() {
        for (int i = 0; i < 1000; i++) {
            contador.incrementar();
        }
    }
}

public class Main {

    public static void main(String[] args) throws InterruptedException {
        Contador contador = new Contador();
        Incrementador[] hilos = new Incrementador[5];

        for (int i = 0; i < hilos.length; i++) {
            hilos[i] = new Incrementador(contador);
            hilos[i].start();
        }

        for (Incrementador hilo : hilos) {
            hilo.join();
        }

        System.out.println("Valor final del contador: " + contador.getValor());
        System.out.println("Valor esperado: 5000");
    }
}


//Pregunta teórica: ¿por qué es importante sincronizar el método incrementar()?
//Es importante sincronizar el método incrementar() para evitar condiciones de carrera. Sin sincronización, múltiples hilos podrían acceder y modificar el valor del contador al mismo tiempo, lo que podría llevar a resultados incorrectos. La sincronización asegura que solo un hilo pueda ejecutar el método incrementar() a la vez, garantizando la consistencia del valor del contador.