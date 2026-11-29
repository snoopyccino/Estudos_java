package questao10;

public class Colaborador {

    private String nome;
    private String cargo;
    private String email;

    public Colaborador() {}

    public Colaborador(String nome, String cargo, String email) {
        this.nome = nome;
        this.cargo = cargo;
        this.email = email;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getNome() {
        return this.nome;
    }

    public String getCargo() {
        return this.cargo;
    }

    public String getEmail() {
        return this.email;
    }

    public String toString() {
        return "Nome: " + nome + " - Cargo: " + cargo + " - Email: " + email;
    }

}