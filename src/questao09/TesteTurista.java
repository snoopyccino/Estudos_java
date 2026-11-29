package questao09;

public class TesteTurista {

    public static void cliente() {

        Cliente c1 = new Cliente();
        System.out.println(c1);

        Cliente c2 = new Cliente("Mariana", "12345678900", "71977777777");
        System.out.println(c2);

    }

    public static void pacoteViagem() {

        PacoteViagem p1 = new PacoteViagem();
        System.out.println(p1);

        PacoteViagem p2 = new PacoteViagem("Salvador", 1800.0, 5);
        System.out.println(p2);

    }

    public static void guiaTuristico() {

        GuiaTuristico g1 = new GuiaTuristico();
        System.out.println(g1);

        GuiaTuristico g2 = new GuiaTuristico("Roberto", "Ingles", "GT123");
        System.out.println(g2);

    }

    public static void main(String[] args) {

        cliente();
        pacoteViagem();
        guiaTuristico();

    }

}