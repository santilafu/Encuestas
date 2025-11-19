
public class Encuestas {

    // Array de preguntas.
    // Las respuestas a estas preguntas serán:
    //  1 = De acuerdo.
    //  2 = Más o menos de acuerdo.
    //  3 = En desacuerdo.
    private static String preguntas[] = {
            "Duermo al menos 8 horas",
            "No de despierto en ningún momento durante la noche",
            "Despierto con sensación de haber descansado",
            "Suelo despertar sin dolor de espalda"
    };

    private int numEncuesta;
    private int respuestas[];

    public Encuestas(int[] respuestas, int numEncuesta) {
        super();
        this.respuestas = respuestas;
        this.numEncuesta = numEncuesta;
    }

    public int getNumEncuesta() {
        return numEncuesta;
    }

    public static String[] getPreguntas() {
        return preguntas;
    }

    public static void setPreguntas(String[] preguntas) {
        Encuestas.preguntas = preguntas;
    }

    @Override
    public String toString() {
        return  "--------------------------------------------------------\n" +
                "Encuesta nº " + numEncuesta + "\n" +
                preguntas[0]+": "+transforma(respuestas[0]) + "\n" +
                preguntas[1]+": "+transforma(respuestas[1]) + "\n" +
                preguntas[2]+": "+transforma(respuestas[2]) + "\n" +
                preguntas[3]+": "+transforma(respuestas[3]);
    }

    public String transforma(int respuesta) {
        switch (respuesta) {
            case 1: return "De acuerdo";
            case 2: return "Más o menos de acuerdo";
            default: return "En desacuerdo"; // respuesta 3
        }
    }

    // Valoración sobre la calidad del sueño.
    public String valoracion() {
        int valor = respuestas[0]+respuestas[1]+respuestas[2]+respuestas[3];
        if (valor<=7)
            return "Buena";
        else if (valor<=11)
            return "Regular";
        else
            return "Mala";
    }
}