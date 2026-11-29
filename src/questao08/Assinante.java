package questao08;

public class Assinante {

    private String nome;
    private String email;
    private String plano;

    public Assinante() {}

    public Assinante(String nome, String email, String plano) {
        this.nome = nome;
        this.email = email;
        this.plano = plano;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPlano(String plano) {
        this.plano = plano;
    }

    public String getNome() {
        return this.nome;
    }

    public String getEmail() {
        return this.email;
    }

    public String getPlano() {
        return this.plano;
    }

    public String toString() {
        return "Nome: " + nome + " - Email: " + email + " - Plano: " + plano;
    }

}