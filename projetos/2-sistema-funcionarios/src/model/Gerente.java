package model;

import java.math.BigDecimal;

public class Gerente extends Funcionario{

    private BigDecimal bonus;

    public Gerente(String nome, BigDecimal salarioBase, BigDecimal bonus) {
        super(nome, salarioBase, "Gerência");
        this.bonus = bonus;
    }

    @Override
    public BigDecimal calcularSalario() {
        return super.calcularSalario().add(bonus);
    }
}
