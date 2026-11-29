package questao05;

public class Palestra {

    private String tema;
    private int duracao;
    private String sala;

    public Palestra() {}

    public Palestra(String tema, int duracao, String sala) {
        this.tema = tema;
        this.duracao = duracao;
        this.sala = sala;
    }

    public void setTema(String tema) {
        this.tema = tema;
    }

    public void setDuracao(int duracao) {
        this.duracao = duracao;
    }

    public void setSala(String sala) {
        this.sala = sala;
    }

    public String getTema() {
        return this.tema;
    }

    public int getDuracao() {
        return this.duracao;
    }

    public String getSala() {
        return this.sala;
    }

    public String toString() {
        return "Tema: " + tema + " - Duracao: " + duracao + " - Sala: " + sala;
    }

}