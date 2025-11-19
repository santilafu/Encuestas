public class Principal {

    public static void main(String[] args) {

        // Creamos el buffer compartido
        BufferEncuestas buffer = new BufferEncuestas();

        // CREAMOS DOS PRODUCTORES
        Productor p1 = new Productor(buffer);
        Productor p2 = new Productor(buffer);

        // CREAMOS DOS CONSUMIDORES
        Thread c1 = new Thread(new Consumidor(buffer));
        Thread c2 = new Thread(new Consumidor(buffer));

        // ASIGNAMOS PRIORIDAD ALEATORIA (1 a 10)
        p1.setPriority((int)(Math.random() * 10) + 1);
        p2.setPriority((int)(Math.random() * 10) + 1);
        c1.setPriority((int)(Math.random() * 10) + 1);
        c2.setPriority((int)(Math.random() * 10) + 1);

        // INICIAMOS TODOS LOS HILOS
        p1.start();
        p2.start();
        c1.start();
        c2.start();

        // ESPERAMOS A QUE TERMINE TODO
        try {
            p1.join();
            p2.join();
            c1.join();
            c2.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("\n>>> PROGRAMA FINALIZADO <<<");
    }
}
