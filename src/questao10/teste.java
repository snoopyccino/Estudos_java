package Questao10;

public class TestesProjetos {

    public static void projeto() {

        Projeto p1 = new Projeto();
        System.out.println(p1);

        Projeto p2 = new Projeto("Sistema Web", "30/12/2026", "Em andamento");
        System.out.println(p2);

    }

    public static void colaborador() {

        Colaborador c1 = new Colaborador();
        System.out.println(c1);

        Colaborador c2 = new Colaborador("Fernanda", "Desenvolvedora", "fernanda@email.com");
        System.out.println(c2);

    }

    public static void tarefa() {

        Tarefa t1 = new Tarefa();
        System.out.println(t1);

        Tarefa t2 = new Tarefa("Criar tela de login", "Alta", "Pendente");
        System.out.println(t2);

    }

    public static void main(String[] args) {

        projeto();
        colaborador();
        tarefa();

    }

}