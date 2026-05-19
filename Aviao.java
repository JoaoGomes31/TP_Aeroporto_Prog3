public class Aviao {
    private int id;
    private int combustivel;
    private int tempo_espera;
    private boolean aterrissagem;
    public Aviao(int id, int combustivel, int tempo_espera, boolean aterrissagem) {
        this.id = id;
        this.combustivel = combustivel;
        this.tempo_espera = tempo_espera;
        this.aterrissagem = aterrissagem;
    }
    // GET ID
    public int getId() {
        return id;
    }

    // SET ID
    public void setId(int id) {
        this.id = id;
    }

    // GET COMBUSTIVEL
    public int getCombustivel() {
        return combustivel;
    }

    // SET COMBUSTIVEL
    public void setCombustivel(int combustivel) {
        this.combustivel = combustivel;
    }

    // GET TEMPO ESPERA
    public int getTempo_espera() {
        return tempo_espera;
    }

    // SET TEMPO ESPERA
    public void setTempo_espera(int tempo_espera) {
        this.tempo_espera = tempo_espera;
    }

    // GET ATERRISSAGEM
    public boolean getAterrissagem() {
        return aterrissagem;
    }

    // SET ATERRISSAGEM
    public void setAterrissagem(boolean aterrissagem) {
        this.aterrissagem = aterrissagem;
    }
}