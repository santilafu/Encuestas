public class Productor extends Thread {

    private BufferEncuestas buffer;  // El buffer compartido
    private int contadorEncuestas = 1; // Número de encuesta que iremos incrementando

    // El constructor recibe el buffer
    public Productor(BufferEncuestas buffer) {
        this.buffer = buffer;
    }

    @Override
    public void run() {
        try {
            // Generamos 10 encuestas por productor
            for (int i = 0; i < 10; i++) {

                int[] respuestas = new int[4];
                for (int j = 0; j < 4; j++) {
                    respuestas[j] = (int)(Math.random() * 3) + 1;
                }

                // Creamos la encuesta
                Encuestas e = new Encuestas(respuestas, contadorEncuestas++);

                // La metemos en el buffer
                buffer.producir(e);

                // Simulamos tiempo de trabajo
                Thread.sleep(500);
            }

        } catch (InterruptedException ex) {
            Thread.currentThread().interrupt();
        }
    }
}

