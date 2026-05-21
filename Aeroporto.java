import java.util.Random;

public class Aeroporto {
    
    // FILAS DE ATERRISSAGEM
    private Fila_Aviao filaAterrissagem1 = new Fila_Aviao();
    private Fila_Aviao filaAterrissagem2 = new Fila_Aviao();

    // FILAS DE DECOLAGEM
    private Fila_Aviao filaDecolagem1 = new Fila_Aviao();
    private Fila_Aviao filaDecolagem2 = new Fila_Aviao();
    private Fila_Aviao filaDecolagem3 = new Fila_Aviao();

    // PISTAS
    private Pista pista1 = new Pista(1);
    private Pista pista2 = new Pista(2);
    private Pista pista3 = new Pista(3);

    private int totalTempoAterrissagem = 0;
    private int totalTempoDecolagem = 0;
    private int totalAvioesAterrissagem = 0;
    private int totalAvioesDecolagem = 0;
    private int avioesSemCombustivel = 0;

    // RANDOM
    private Random random = new Random();

    // IDs
    private int idAterrissagem = 101;
    private int idDecolagem = 200;

    // GERAR AVIÕES
    public void gerarAvioes() {

        // AVIÕES DE ATERRISSAGEM
        int quantidadeAterrissagem = random.nextInt(4);

        for (int i = 0; i < quantidadeAterrissagem; i++) {

            int combustivel = random.nextInt(20) + 1;

            Aviao aviao = new Aviao(
                    idAterrissagem,
                    combustivel,
                    0,
                    true
            );

            idAterrissagem += 2;

            // ESCOLHER MENOR FILA
            if (filaAterrissagem1.tamanho()
                    <= filaAterrissagem2.tamanho()) {

                filaAterrissagem1.enfileirar(aviao);

            } else {

                filaAterrissagem2.enfileirar(aviao);
            }
        }

        // AVIÕES DE DECOLAGEM
        int quantidadeDecolagem = random.nextInt(4);

        for (int i = 0; i < quantidadeDecolagem; i++) {

            Aviao aviao = new Aviao(
                    idDecolagem,
                    0,
                    0,
                    false
            );

            idDecolagem += 2;

            // ESCOLHER MENOR FILA
            int f1 = filaDecolagem1.tamanho();
            int f2 = filaDecolagem2.tamanho();
            int f3 = filaDecolagem3.tamanho();

            if (f1 <= f2 && f1 <= f3) {

                filaDecolagem1.enfileirar(aviao);

            } else if (f2 <= f1 && f2 <= f3) {

                filaDecolagem2.enfileirar(aviao);

            } else {

                filaDecolagem3.enfileirar(aviao);
            }
        }
    }
    // REALIZAR POUSOS
    public void realizarPousos() {

        if (!pista1.temAviao()) {

            Aviao aviao = filaAterrissagem1.desenfileirar();

            if (aviao != null) {

                pista1.pousar(aviao);
                totalTempoAterrissagem += aviao.getTempo_espera();
                totalAvioesAterrissagem++;
                if (aviao.getAterrissagem() && aviao.getCombustivel() <= 0) {
                    avioesSemCombustivel++;
                }
                pista1.liberarPista();
            }
        }

        if (!pista2.temAviao()) {

            Aviao aviao = filaAterrissagem2.desenfileirar();

            if (aviao != null) {

                pista2.pousar(aviao);
                pista2.liberarPista();
            }
        }
    }

    // REALIZAR DECOLAGENS
    public void realizarDecolagens() {

    if (!pista3.temAviao()) {

        Aviao aviao = null;

        if (filaDecolagem1.tamanho() > 0) {

            aviao = filaDecolagem1.desenfileirar();

        } else if (filaDecolagem2.tamanho() > 0) {

            aviao = filaDecolagem2.desenfileirar();

        } else if (filaDecolagem3.tamanho() > 0) {

            aviao = filaDecolagem3.desenfileirar();
        }

        if (aviao != null) {
            pista3.decolar(aviao);
            totalTempoDecolagem += aviao.getTempo_espera();
            totalAvioesDecolagem++;

            pista3.liberarPista();
        }
    }
}
    public void aumentarTempoEspera() {

    filaAterrissagem1.aumentarTempoEspera();

    filaAterrissagem2.aumentarTempoEspera();

    filaDecolagem1.aumentarTempoEspera();

    filaDecolagem2.aumentarTempoEspera();

    filaDecolagem3.aumentarTempoEspera();
}
    // REDUZIR COMBUSTÍVEL
    public void reduzirCombustivel() {

        filaAterrissagem1.reduzirCombustivelFila();
        filaAterrissagem2.reduzirCombustivelFila();
    }
    // MOSTRAR STATUS
    public void mostrarStatus() {

        System.out.println("\n===== AEROPORTO =====");

        System.out.println("\nFila Aterrissagem 1:");
        filaAterrissagem1.mostrarFila();

        System.out.println("\nFila Aterrissagem 2:");
        filaAterrissagem2.mostrarFila();

        System.out.println("\nFila Decolagem 1:");
        filaDecolagem1.mostrarFila();

        System.out.println("\nFila Decolagem 2:");
        filaDecolagem2.mostrarFila();

        System.out.println("\nFila Decolagem 3:");
        filaDecolagem3.mostrarFila();
        System.out.println("\nTempo médio de aterrissagem:");

        if (totalAvioesAterrissagem > 0) {
            System.out.println(totalTempoAterrissagem / totalAvioesAterrissagem);
        }
        System.out.println("\nTempo médio de decolagem:");
        if (totalAvioesDecolagem > 0) {
            System.out.println(totalTempoDecolagem /totalAvioesDecolagem);
        }
        System.out.println("\nAviões sem combustível: " + avioesSemCombustivel);
    }

     public void simular(int tempo) {

        for (int i = 1; i <= tempo; i++) {

            System.out.println("\n====================");
            System.out.println("TEMPO " + i);
            System.out.println("====================");

            gerarAvioes();

            aumentarTempoEspera();

            reduzirCombustivel();

            realizarPousos();

            realizarDecolagens();

            mostrarStatus();
        }
    }
}
