package model;

public class Gerente extends Funcionario {

    private double bonus;

    public Gerente(String nome, double salarioBase, String departamento, double bonus) {
        super(nome, salarioBase, departamento);
        this.bonus = bonus;
    }

    @Override
    public double calcularSalario() {
        return salarioBase + bonus;
    }

    @Override
    public String getDescricao() {
        return super.getDescricao() + "Cargo: Gerente\n";    }
}
