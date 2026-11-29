package questao10;

public class Projeto {

    private String nome;
    private String prazo;
    private String status;

    public Projeto() {}

    public Projeto(String nome, String prazo, String status) {
        this.nome = nome;
        this.prazo = prazo;
        this.status = status;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setPrazo(String prazo) {
        this.prazo = prazo;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getNome() {
        return this.nome;
    }

    public String getPrazo() {
        return this.prazo;
    }

    public String getStatus() {
        return this.status;
    }

    public String toString() {
        return "Nome: " + nome + " - Prazo: " + prazo + " - Status: " + status;
    }

}