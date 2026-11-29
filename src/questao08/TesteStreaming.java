package questao08;

public class TesteStreaming {

    public static void assinante() {

        Assinante a1 = new Assinante();
        System.out.println(a1);

        Assinante a2 = new Assinante("Bianca", "bianca@email.com", "Premium");
        System.out.println(a2);

    }

    public static void filme() {

        Filme f1 = new Filme();
        System.out.println(f1);

        Filme f2 = new Filme("Interestelar", 169, "12 anos");
        System.out.println(f2);

    }

    public static void serie() {

        Serie s1 = new Serie();
        System.out.println(s1);

        Serie s2 = new Serie("Dark", 3, "16 anos");
        System.out.println(s2);

    }

    public static void main(String[] args) {

        assinante();
        filme();
        serie();

    }

}
