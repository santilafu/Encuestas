import java.util.LinkedList;
import java.util.Queue;

public class BufferEncuestas {

    private Queue<Encuestas> cola = new LinkedList<>();
    private final int capacidad = 5; // Capacidad máxima del buffer

    // Método para añadir encuestas al buffer
    public synchronized void producir(Encuestas e) throws InterruptedException {
        while (cola.size() == capacidad) {
            wait(); // Espera si el buffer está lleno
        }
        cola.add(e);
        System.out.println("Producida encuesta nº " + e.getNumEncuesta());
        notifyAll(); // Avisamos a los consumidores de que hay algo
    }

    // Método para sacar encuestas del buffer
    public synchronized Encuestas consumir() throws InterruptedException {
        while (cola.isEmpty()) {
            wait(); // Espera si el buffer está vacío
        }
        Encuestas e = cola.poll();
        System.out.println("Consumida encuesta nº " + e.getNumEncuesta());
        notifyAll(); // Avisamos a los productores de que hay hueco
        return e;
    }
}
