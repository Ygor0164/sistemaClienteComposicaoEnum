package entities;

public class Cliente {
    private String nome;
    private int cpf;
    private String endereco;

    public Cliente(String nome, String endereco) {
        this.cpf = (int) (Math.random() * 9000) + 1000;
        this.setNome(nome);
        this.setEndereco(endereco);
    }

    @Override
    public String toString() {
        return "Cliente{" +
                "nome='" + nome + '\'' +
                ", cpf=" + cpf +
                ", endereco='" + endereco + '\'' +
                '}';
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public int getCpf() {
        return cpf;
    }
}
