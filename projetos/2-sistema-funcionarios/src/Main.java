import model.Funcionario;
import model.Gerente;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Funcionario funcionario = new Funcionario("Pedro Augusto", new BigDecimal("4500"), "TI - Dev");
        Funcionario funcionario2 = new Funcionario("Lucas Azeveoo", new BigDecimal("7500"));
        Funcionario funcionario3 = new Funcionario();
        Funcionario funcionario4 = new Gerente("Pedro Gonzalez", new BigDecimal("10000"), new BigDecimal("1200"));
        List<Funcionario> funcionarioList = new ArrayList<>(List.of(funcionario, funcionario2, funcionario3, funcionario4));

        System.out.println();
        System.out.println("========= BLOCO DO CÓDIGO =========");
        funcionarioList.stream().forEach(f -> System.out.println(f));

        // Aplicando aumento de 10%
        funcionario.aplicarAumento(new BigDecimal(10).setScale(2, RoundingMode.HALF_UP));
        System.out.println(funcionario);

        // Bloco try-catch
        try {
            funcionario.setNome("");
        } catch (IllegalArgumentException e) {
            System.out.println("caiu na exceção pae fudeu");
            throw new IllegalArgumentException("Erro ao executar: " + e.getMessage());
        }
    }
}