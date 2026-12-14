package model;

public class Cliente {

    private int id;
    private String nome;
    private String cpf;
    private int idade;

    private static int totalClientes = 1;

    public Cliente(String nome, String cpf, int idade) {
        this.id = totalClientes++;
        this.nome = nome;
        this.cpf = cpf;
        this.idade = idade;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getCpf() {
        return cpf;
    }

    public int getIdade() {
        return idade;
    }

    public int getTotalClientes() {
        return totalClientes;
    }

    @Override
    public String toString() {
        return "Cliente{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", cpf='" + cpf + '\'' +
                ", idade=" + idade +
                '}';
    }
}
