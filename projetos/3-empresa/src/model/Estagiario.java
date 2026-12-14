package model;

public class Estagiario extends Funcionario {

    public Estagiario(String nome) {
        super(nome);
    }

    @Override
    public double calcularSalario() {
        return salarioBase * 0.7;
    }
}
