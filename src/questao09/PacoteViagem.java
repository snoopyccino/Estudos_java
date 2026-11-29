package questao09;

public class PacoteViagem {

    private String destino;
    private double valor;
    private int duracao;

    public PacoteViagem() {}

    public PacoteViagem(String destino, double valor, int duracao) {
        this.destino = destino;
        setValor(valor);
        setDuracao(duracao);
    }

    public void setDestino(String destino) {
        this.destino = destino;
    }

    public void setValor(double valor) {
        if(valor > 0) {
            this.valor = valor;
        } else {
            this.valor = 0;
        }
    }

    public void setDuracao(int duracao) {
        if(duracao > 0) {
            this.duracao = duracao;
        } else {
            this.duracao = 0;
        }
    }

    public String getDestino() {
        return this.destino;
    }

    public double getValor() {
        return this.valor;
    }

    public int getDuracao() {
        return this.duracao;
    }

    public String toString() {
        return "Destino: " + destino + " - Valor: " + valor + " - Duracao: " + duracao;
    }

}