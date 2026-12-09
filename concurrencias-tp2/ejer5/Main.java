class Buffer {

    private int dato;
    private boolean disponible = false;

    public synchronized void put(int valor) throws InterruptedException {
        while (disponible) {
            wait();
        }

        dato = valor;
        disponible = true;

        System.out.println("Productor puso: " + dato);

        notifyAll();
    }

    public synchronized int get() throws InterruptedException {
        while (!disponible) {
            wait();
        }

        int valorObtenido = dato;
        disponible = false;

        System.out.println("Consumidor obtuvo: " + valorObtenido);

        notifyAll();
        return valorObtenido;
    }
}

class Productor extends Thread {

    private final Buffer buffer;

    public Productor(Buffer buffer) {
        this.buffer = buffer;
    }

    @Override
    public void run() {
        try {
            for (int i = 1; i <= 5; i++) {
                buffer.put(i);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}

class Consumidor extends Thread {

    private final Buffer buffer;

    public Consumidor(Buffer buffer) {
        this.buffer = buffer;
    }

    @Override
    public void run() {
        try {
            for (int i = 1; i <= 5; i++) {
                buffer.get();
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}

public class Main {

    public static void main(String[] args) throws InterruptedException {
        Buffer buffer = new Buffer();

        Productor productor = new Productor(buffer);
        Consumidor consumidor = new Consumidor(buffer);

        productor.start();
        consumidor.start();

        productor.join();
        consumidor.join();

        System.out.println("Productor y consumidor finalizaron.");
    }
}

//por que usamos while en vez de if?
//utilizamos while porque después de despertarse un hilo debe volver a comprobar si la condición se cumple. wait() puede provocar despertares espurios y una notificación no garantiza que el recurso siga disponible.