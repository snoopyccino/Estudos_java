package questao07;

public class Cargo {

    private String titulo;
    private String nivel;
    private String descricao;

    public Cargo() {}

    public Cargo(String titulo, String nivel, String descricao) {
        this.titulo = titulo;
        this.nivel = nivel;
        this.descricao = descricao;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setNivel(String nivel) {
        this.nivel = nivel;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getTitulo() {
        return this.titulo;
    }

    public String getNivel() {
        return this.nivel;
    }

    public String getDescricao() {
        return this.descricao;
    }

    public String toString() {
        return "Titulo: " + titulo + " - Nivel: " + nivel + " - Descricao: " + descricao;
    }

}