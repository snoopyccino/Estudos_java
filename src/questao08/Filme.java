package questao08;

public class Filme {

    private String titulo;
    private int duracao;
    private String classificacao;

    public Filme() {}

    public Filme(String titulo, int duracao, String classificacao) {
        this.titulo = titulo;
        this.duracao = duracao;
        this.classificacao = classificacao;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setDuracao(int duracao) {
        this.duracao = duracao;
    }

    public void setClassificacao(String classificacao) {
        this.classificacao = classificacao;
    }

    public String getTitulo() {
        return this.titulo;
    }

    public int getDuracao() {
        return this.duracao;
    }

    public String getClassificacao() {
        return this.classificacao;
    }

    public String toString() {
        return "Titulo: " + titulo + " - Duracao: " + duracao + " - Classificacao: " + classificacao;
    }

}