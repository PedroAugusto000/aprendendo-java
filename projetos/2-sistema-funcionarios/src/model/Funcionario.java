package model;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class Funcionario {

    private String nome;
    private final int matricula;
    private BigDecimal salarioBase;
    protected String departamento;

    private static int contador;

    // Bloco estático
    static {
        System.out.println("Classe Funcionario carregada.");
        contador = 1000;
    }

    // Bloco de inicialização de instância
    {
        contador++;
        matricula = contador;
        System.out.println("Bloco de instância executado.");
    }

    // Construtores
    public Funcionario(String nome, BigDecimal salarioBase, String departamento) {
        setNome(nome);
        setSalarioBase(salarioBase);
        this.departamento = departamento;
    }

    // Departamento padrão "Geral"
    public Funcionario(String nome, BigDecimal salarioBase) {
        this(nome, salarioBase, "Geral");
    }

    public Funcionario() {
        this("Sem nome", BigDecimal.ZERO, null);
    }

    // Domain Methods
    public BigDecimal calcularSalario() {
        return this.salarioBase;
    }

    public BigDecimal aplicarAumento(BigDecimal percentual) {
        BigDecimal fator = percentual.divide(new BigDecimal("100"));
        BigDecimal aumento = salarioBase.multiply(fator).setScale(2, RoundingMode.HALF_UP);
        this.salarioBase = salarioBase.add(aumento);
        return this.salarioBase;
    }
    // Getters
    public String getNome() {
        return nome;
    }

    public int getMatricula() {
        return matricula;
    }

    public BigDecimal getSalarioBase() {
        return salarioBase;
    }

    public String getDepartamento() {
        return departamento;
    }

    public static int getContador() {
        return contador;
    }

    // Setter
    public final void setNome(String nome) {
        if(nome == null || nome.isBlank()) throw new IllegalArgumentException("Nome não pode ser nulo.");
        this.nome = nome;
    }

    public final void setSalarioBase(BigDecimal salarioBase) {
        if(salarioBase.compareTo(BigDecimal.ZERO) < 0) throw new IllegalArgumentException("Salário não pode ser negativo.");
        this.salarioBase = salarioBase;
    }

    // toString
    @Override
    public String toString() {
        String mensagem = String.format(
                """
                Nome: %s
                Matrícula: %s
                Salário: R$%s
                Departamento: %s
                """, nome, matricula, calcularSalario(), departamento
        );
        return mensagem;
    }
}
