public class Endereco {
    private String logradouro;
    private String bairro;
    private String cidade;
    private String cep;
    private String descricao;

    public Endereco(String logradouro, String bairro, String cidade, String cep, String descricao) {
        this.logradouro = logradouro;
        this.bairro = bairro;
        this.cidade = cidade;
        this.cep = cep;
        this.descricao = descricao;
    }

    public String getLogradouro() { return logradouro; }
    public String getBairro() { return bairro; }
    public String getCidade() { return cidade; }
    public String getCep() { return cep; }
    public String getDescricao() { return descricao; }

    @Override
    public String toString() {
        return logradouro + ", " + bairro + ", " + cidade + " - CEP: " + cep +
               (descricao.isEmpty() ? "" : " (" + descricao + ")");
    }
}
