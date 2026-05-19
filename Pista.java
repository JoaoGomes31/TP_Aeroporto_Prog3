public class Pista {
    private int numero;
    private boolean ocupada;
    private Aviao aviaoAtual;
    public Pista(int numero) {

        this.numero = numero;
        this.ocupada = false;
    }
    public boolean temAviao() {
        return aviaoAtual != null;
    }
    public void pousar(Aviao aviao){

    if (!ocupada) {

        ocupada = true;

        aviaoAtual = aviao;

        System.out.println(
            "Avião " + aviao.getId() +
            " pousou na pista " + numero
        );

    } else {

        System.out.println(
            "Pista ocupada, por favor aguarde!"
        );
    }
}
    public void decolar(Aviao aviao){

    if (!ocupada) {

        ocupada = true;

        aviaoAtual = aviao;

        System.out.println(
            "Avião " + aviao.getId() +
            " decolou da pista " + numero
        );

    } else {

        System.out.println(
            "Pista ocupada, por favor aguarde!"
        );
    }
}
    public void liberarPista() {

         ocupada = false;

        aviaoAtual = null;

        System.out.println(
            "Pista " + numero + " liberada"
        );
    }
    public int getNumero() {
        return numero;
    }

    public boolean getOcupada() {
        return ocupada;
    }
}
