package questao09;

public class GuiaTuristico {

    private String nome;
    private String idioma;
    private String registro;

    public GuiaTuristico() {}

    public GuiaTuristico(String nome, String idioma, String registro) {
        this.nome = nome;
        this.idioma = idioma;
        this.registro = registro;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setIdioma(String idioma) {
        this.idioma = idioma;
    }

    public void setRegistro(String registro) {
        this.registro = registro;
    }

    public String getNome() {
        return this.nome;
    }

    public String getIdioma() {
        return this.idioma;
    }

    public String getRegistro() {
        return this.registro;
    }

    public String toString() {
        return "Nome: " + nome + " - Idioma: " + idioma + " - Registro: " + registro;
    }

}