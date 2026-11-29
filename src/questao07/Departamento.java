package questao07;

public class Departamento {

    private String nome;
    private String ramal;
    private String localizacao;

    public Departamento() {}

    public Departamento(String nome, String ramal, String localizacao) {
        this.nome = nome;
        this.ramal = ramal;
        this.localizacao = localizacao;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setRamal(String ramal) {
        this.ramal = ramal;
    }

    public void setLocalizacao(String localizacao) {
        this.localizacao = localizacao;
    }

    public String getNome() {
        return this.nome;
    }

    public String getRamal() {
        return this.ramal;
    }

    public String getLocalizacao() {
        return this.localizacao;
    }

    public String toString() {
        return "Nome: " + nome + " - Ramal: " + ramal + " - Localizacao: " + localizacao;
    }

}