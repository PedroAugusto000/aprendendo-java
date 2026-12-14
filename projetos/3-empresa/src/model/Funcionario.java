package model;

public abstract class Funcionario {

    private static int contador;
    private final int id;
    private String nome;
    protected double salarioBase;
    String departamento;

    // Bloco estático
    static {
        System.out.println("Sistema de funcionários carregado.");
    }

    {
        contador++;
        id = contador;
        System.out.println("Bloco de instância executado!");
    }

    public Funcionario(String nome, double salarioBase, String departamento) {
        if(nome == null || nome.isBlank()) { throw new IllegalArgumentException("Nome não pode ser nulo."); }
        if(nome.length() > 150) { throw new IllegalArgumentException("Nome não pode ter mais de 150 caracteres"); }
        if(salarioBase < 1) { throw new RuntimeException("Salário base deve ser maior que R$ 1.00"); }
        if(departamento == null ||departamento.isBlank()) { throw new IllegalArgumentException("Departamento não pode ser nulo."); }

        this.nome = nome;
        this.salarioBase = salarioBase;
        this.departamento = departamento;
    }

    public Funcionario(String nome, double salarioBase) {
        this(nome, salarioBase, "Geral");
    }

    public Funcionario(String nome) {
        this(nome, 1500);
    }

    // Getter
    public String getNome() {
        return nome;
    }

    public int getId() {
        return id;
    }

    public static int getContador() {
        return contador;
    }

    // Setter
    public void setNome(String nome) {
        if(nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome não pode ser nulo.");
        }
        this.nome = nome;
    }

    public void setSalarioBase(double salarioBase) {
        if(salarioBase < 1) { throw new RuntimeException("Salário base deve ser maior que R$ 1.00"); }
        this.salarioBase = salarioBase;
    }

    // Domain methods
    public abstract double calcularSalario();

    public String getDescricao() {
        String descricao = String.format(
                """
                ====== INFO FUNCIONARIO ======
                ID: %d
                Nome: %s
                Salário: R$ %.2f
                Departamento: %s
                ==============================
                """, id, nome, calcularSalario(), departamento
        );

        return descricao;
    }

    @Override
    public String toString() {
        return getDescricao();
    }
}
