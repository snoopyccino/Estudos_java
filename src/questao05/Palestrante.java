package questao05;

public class Palestrante {

    private String nome;
    private String areaAtuacao;
    private String titulacao;

    public Palestrante() {}

    public Palestrante(String nome, String areaAtuacao, String titulacao) {
        this.nome = nome;
        this.areaAtuacao = areaAtuacao;
        this.titulacao = titulacao;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setAreaAtuacao(String areaAtuacao) {
        this.areaAtuacao = areaAtuacao;
    }

    public void setTitulacao(String titulacao) {
        this.titulacao = titulacao;
    }

    public String getNome() {
        return this.nome;
    }

    public String getAreaAtuacao() {
        return this.areaAtuacao;
    }

    public String getTitulacao() {
        return this.titulacao;
    }

    public String toString() {
        return "Nome: " + nome + " - Area de atuacao: " + areaAtuacao + " - Titulacao: " + titulacao;
    }

}