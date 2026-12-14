package model;

public class Desenvolvedor extends Funcionario{

    private int horasExtras;

    public Desenvolvedor(String nome, double salarioBase, int horasExtras) {
        super(nome, salarioBase, "TI");
        this.horasExtras = horasExtras;
    }

    @Override
    public double calcularSalario() {
        return salarioBase + (horasExtras * 50.0);
    }

    public void registrarHoras(int horas) {
        horasExtras += horas;
    }

    public void registrarHoras(int horas, double adicional) {
        horasExtras += horas;
        salarioBase += adicional;
    }
}
