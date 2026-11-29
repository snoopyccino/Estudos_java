package questao06;

public class Veiculo {

    private String modelo;
    private String marca;
    private double valor;

    public Veiculo() {}

    public Veiculo(String modelo, String marca, double valor) {
        this.modelo = modelo;
        this.marca = marca;
        setValor(valor);
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public void setValor(double valor) {
        if(valor >= 0) {
            this.valor = valor;
        } else {
            this.valor = 0;
        }
    }

    public String getModelo() {
        return this.modelo;
    }

    public String getMarca() {
        return this.marca;
    }

    public double getValor() {
        return this.valor;
    }

    public String toString() {
        return "Modelo: " + modelo + " - Marca: " + marca + " - Valor: " + valor;
    }

}