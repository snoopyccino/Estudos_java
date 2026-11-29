package questao08;


public class Serie {

    private String titulo;
    private int temporadas;
    private String classificacao;

    public Serie() {}

    public Serie(String titulo, int temporadas, String classificacao) {
        this.titulo = titulo;
        setTemporadas(temporadas);
        this.classificacao = classificacao;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setTemporadas(int temporadas) {
        if(temporadas > 0) {
            this.temporadas = temporadas;
        } else {
            this.temporadas = 0;
        }
    }

    public void setClassificacao(String classificacao) {
        this.classificacao = classificacao;
    }

    public String getTitulo() {
        return this.titulo;
    }

    public int getTemporadas() {
        return this.temporadas;
    }

    public String getClassificacao() {
        return this.classificacao;
    }

    public String toString() {
        return "Titulo: " + titulo + " - Temporadas: " + temporadas + " - Classificacao: " + classificacao;
    }

}