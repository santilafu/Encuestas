public class Consumidor implements Runnable {

    private BufferEncuestas buffer; // Buffer compartido

    public Consumidor(BufferEncuestas buffer) {
        this.buffer = buffer;
    }

    @Override
    public void run() {
        try {
            // Consumirá 10 encuestas (igual que el productor produce)
            for (int i = 0; i < 10; i++) {

                // Sacamos una encuesta del buffer
                Encuestas e = buffer.consumir();

                // Mostramos sus datos
                System.out.println(e.toString());
                System.out.println("Valoración: " + e.valoracion());
                System.out.println("----------------------------------------------");

                // Simulamos tiempo de procesamiento
                Thread.sleep(700);
            }

        } catch (InterruptedException ex) {
            Thread.currentThread().interrupt();
        }
    }
}
