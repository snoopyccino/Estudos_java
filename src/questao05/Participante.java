package questao05;

public class Participante {

    private String nome;
    private String email;
    private String empresa;

    public Participante() {}

    public Participante(String nome, String email, String empresa) {
        this.nome = nome;
        setEmail(email);
        this.empresa = empresa;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setEmail(String email) {
        if(email.equals(email.toLowerCase()) && email.contains("@")) {
            this.email = email;
        }
    }

    public void setEmpresa(String empresa) {
        this.empresa = empresa;
    }

    public String getNome() {
        return this.nome;
    }

    public String getEmail() {
        return this.email;
    }

    public String getEmpresa() {
        return this.empresa;
    }

    public String toString() {
        return "Nome: " + nome + " - Email: " + email + " - Empresa: " + empresa;
    }

}