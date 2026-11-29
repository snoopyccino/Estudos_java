package questao10;

public class Tarefa {

    private String descricao;
    private String prioridade;
    private String situacao;

    public Tarefa() {}

    public Tarefa(String descricao, String prioridade, String situacao) {
        this.descricao = descricao;
        setPrioridade(prioridade);
        this.situacao = situacao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public void setPrioridade(String prioridade) {
        if(prioridade.equalsIgnoreCase("Baixa") ||
           prioridade.equalsIgnoreCase("Media") ||
           prioridade.equalsIgnoreCase("Média") ||
           prioridade.equalsIgnoreCase("Alta")) {

            this.prioridade = prioridade;

        } else {
            this.prioridade = null;
        }
    }

    public void setSituacao(String situacao) {
        this.situacao = situacao;
    }

    public String getDescricao() {
        return this.descricao;
    }

    public String getPrioridade() {
        return this.prioridade;
    }

    public String getSituacao() {
        return this.situacao;
    }

    public String toString() {
        return "Descricao: " + descricao + " - Prioridade: " + prioridade + " - Situacao: " + situacao;
    }

}
