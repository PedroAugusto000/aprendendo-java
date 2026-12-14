package app;

import model.Desenvolvedor;
import model.Estagiario;
import model.Funcionario;
import model.Gerente;

public class Main {
    public static void main(String[] args) {

        Funcionario funcionario0 = new Gerente("Jonas Macedo", 7500.00, "RH", 1000.00);
        Funcionario funcionario1 = new Desenvolvedor("Pedro Augusto", 5000.00, 20);
        Funcionario funcionario2 = new Estagiario("Clara Santana");

        Funcionario[] funcionarios = { funcionario0, funcionario1, funcionario2 };

        // Mostrar informações dos funcionários
        double totalFolha = 0.0;

        for(Funcionario f : funcionarios) {
            System.out.println(f);
            totalFolha = totalFolha + f.calcularSalario();
        }

        System.out.println("Pagamento total de todo os funcionários: R$ " + totalFolha);
        System.out.println("Total de funcionários cadastrados: " + Funcionario.getContador());

        Desenvolvedor dev = (Desenvolvedor) funcionario1;
        dev.registrarHoras(40);
        System.out.println("Novo salário do DEV após registro de horas extras: " + dev.calcularSalario());
        dev.registrarHoras(40, 500);
        System.out.println("Novo salário do DEV após registro de horas extras + adicional: " + dev.calcularSalario());

        System.out.println(dev);

    }
}