public class Fila_Aviao {

    private int inicio = 0;
    private int fim = 0;

    private Aviao[] fila = new Aviao[10];

    // ENFILEIRAR
    public void enfileirar(Aviao aviao) {

        if (fim == fila.length) {

            System.out.println("Fila cheia!");
            return;
        }

        fila[fim] = aviao;

        fim++;

        System.out.println(
            "Avião " + aviao.getId() + " entrou na fila"
        );
    }

    // DESENFILEIRAR
    public Aviao desenfileirar() {

        if (inicio == fim) {

            return null;
        }

        Aviao removido = fila[inicio];

        inicio++;

        return removido;
    }
    public void reduzirCombustivelFila() {

    for (int i = inicio; i < fim; i++) {

        fila[i].setCombustivel(
            fila[i].getCombustivel() - 1
        );
    }
}
    public void aumentarTempoEspera() {

        for (int i = inicio; i < fim; i++) {
            fila[i].setTempo_espera(fila[i].getTempo_espera() + 1);
        }
    }
    

    // TAMANHO DA FILA
    public int tamanho() {

        return fim - inicio;
    }
    public void mostrarFila() {

    if (inicio == fim) {

        System.out.println("Fila vazia!");
        return;
    }

    for (int i = inicio; i < fim; i++) {

        System.out.println(
            "ID: " + fila[i].getId() +
            " | Combustível: " +
            fila[i].getCombustivel()
        );
    }
    }
}