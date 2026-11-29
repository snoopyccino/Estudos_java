package questao07;

public class TesteEmpresa {

    public static void funcionario() {

        Funcionario f1 = new Funcionario();
        System.out.println(f1);

        Funcionario f2 = new Funcionario("Marcos", "F001", 3000.0);
        System.out.println(f2);

    }

    public static void departamento() {

        Departamento d1 = new Departamento();
        System.out.println(d1);

        Departamento d2 = new Departamento("Financeiro", "1234", "Bloco A");
        System.out.println(d2);

    }

    public static void cargo() {

        Cargo c1 = new Cargo();
        System.out.println(c1);

        Cargo c2 = new Cargo("Analista", "Pleno", "Analise de sistemas");
        System.out.println(c2);

    }

    public static void main(String[] args) {

        funcionario();
        departamento();
        cargo();

    }

}
