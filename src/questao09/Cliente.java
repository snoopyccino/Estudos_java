package questao09;

public class Cliente {

    private String nome;
    private String CPF;
    private String telefone;

    public Cliente() {}

    public Cliente(String nome, String CPF, String telefone) {
        this.nome = nome;
        this.CPF = CPF;
        this.telefone = telefone;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setCPF(String CPF) {
        this.CPF = CPF;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getNome() {
        return this.nome;
    }

    public String getCPF() {
        return this.CPF;
    }

    public String getTelefone() {
        return this.telefone;
    }

    public String toString() {
        return "Nome: " + nome + " - CPF: " + CPF + " - Telefone: " + telefone;
    }

}
