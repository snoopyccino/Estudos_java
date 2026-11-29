package questao07;

public class Funcionario {

    private String nome;
    private String matricula;
    private double salario;

    public Funcionario() {}

    public Funcionario(String nome, String matricula, double salario) {
        this.nome = nome;
        this.matricula = matricula;
        setSalario(salario);
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public void setSalario(double salario) {
        if(salario >= 0) {
            this.salario = salario;
        } else {
            this.salario = 0;
        }
    }

    public String getNome() {
        return this.nome;
    }

    public String getMatricula() {
        return this.matricula;
    }

    public double getSalario() {
        return this.salario;
    }

    public String toString() {
        return "Nome: " + nome + " - Matricula: " + matricula + " - Salario: " + salario;
    }

}