package questao06;

public class TesteCarroloja {

    public static void cliente() {

        Cliente c1 = new Cliente();
        System.out.println(c1);

        Cliente c2 = new Cliente("Pedro", "12345678900", "71988888888");
        System.out.println(c2);

    }

    public static void veiculo() {

        Veiculo v1 = new Veiculo();
        System.out.println(v1);

        Veiculo v2 = new Veiculo("Onix", "Chevrolet", 85000.0);
        System.out.println(v2);

    }

    public static void vendedor() {

        Vendedor v1 = new Vendedor();
        System.out.println(v1);

        Vendedor v2 = new Vendedor("Lucas", "V001", 1500.0);
        System.out.println(v2);

    }

    public static void main(String[] args) {

        cliente();
        veiculo();
        vendedor();

    }

}
