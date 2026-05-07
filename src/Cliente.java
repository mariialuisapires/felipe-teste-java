import java.util.ArrayList;
import java.util.List;

public class Cliente {
    private String nome;
    private String cpf;
    private String dataNascimento;
    private List<Endereco> enderecos;

    public Cliente(String nome, String cpf, String dataNascimento) {
        this.nome = nome;
        this.cpf = cpf;
        this.dataNascimento = dataNascimento;
        this.enderecos = new ArrayList<>();
    }

    public String getNome() { return nome; }
    public String getCpf() { return cpf; }
    public String getDataNascimento() { return dataNascimento; }
    public List<Endereco> getEnderecos() { return enderecos; }

    public void adicionarEndereco(Endereco endereco) {
        enderecos.add(endereco);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Nome: ").append(nome)
          .append(" | CPF: ").append(cpf)
          .append(" | Nascimento: ").append(dataNascimento);

        if (enderecos.isEmpty()) {
            sb.append("\n   Endereços: nenhum cadastrado");
        } else {
            sb.append("\n   Endereços:");
            for (int i = 0; i < enderecos.size(); i++) {
                sb.append("\n   ").append(i + 1).append(". ").append(enderecos.get(i));
            }
        }
        return sb.toString();
    }
}
