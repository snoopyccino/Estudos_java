package questao06;


public class Vendedor {

    private String nome;
    private String matricula;
    private double comissao;

    public Vendedor() {}

    public Vendedor(String nome, String matricula, double comissao) {
        this.nome = nome;
        this.matricula = matricula;
        setComissao(comissao);
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public void setComissao(double comissao) {
        if(comissao >= 0) {
            this.comissao = comissao;
        } else {
            this.comissao = 0;
        }
    }

    public String getNome() {
        return this.nome;
    }

    public String getMatricula() {
        return this.matricula;
    }

    public double getComissao() {
        return this.comissao;
    }

    public String toString() {
        return "Nome: " + nome + " - Matricula: " + matricula + " - Comissao: " + comissao;
    }

}