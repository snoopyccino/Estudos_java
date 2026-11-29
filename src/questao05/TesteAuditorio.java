package questao05;

public class TestesEventos {

    public static void participante() {

        Participante p1 = new Participante();
        System.out.println(p1);

        Participante p2 = new Participante("Joana", "joana@email.com", "Empresa A");
        System.out.println(p2);

    }

    public static void palestra() {

        Palestra p1 = new Palestra();
        System.out.println(p1);

        Palestra p2 = new Palestra("Tecnologia", 60, "Sala 1");
        System.out.println(p2);

    }

    public static void palestrante() {

        Palestrante p1 = new Palestrante();
        System.out.println(p1);

        Palestrante p2 = new Palestrante("Paulo", "Programacao", "Mestre");
        System.out.println(p2);

    }

    public static void main(String[] args) {

        participante();
        palestra();
        palestrante();

    }

}