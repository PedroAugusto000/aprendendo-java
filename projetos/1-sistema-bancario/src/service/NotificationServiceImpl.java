package service;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class NotificationServiceImpl implements NotificationService {

    @Override
    public void dadosCliente(int id, String nome, String cpf, int idade) {

        String mensagem = String.format("""
            ===== DADOS DO CLIENTE =====
            ID: %d
            Cliente: %s
            CPF: %s
            Idade: %d
            ============================
            """, id, nome, cpf, idade);

        System.out.println(mensagem);
    }

    @Override
    public void dadosConta(String numero, String titular, BigDecimal saldo, boolean ativa) {

        String mensagem = String.format("""
            ===== EXTRATO BANCÁRIO =====
            Número: %s
            Titular: %s
            Saldo: %s
            Conta ativa: %s
            ============================
            """, numero, titular, saldo.setScale(2, RoundingMode.HALF_UP), ativa ? "Sim" : "Não"
        );

        System.out.println(mensagem);
    }

    @Override
    public void saldoDisponível(BigDecimal saldo) {
        String mensagem = String.format("""
                ===== SALDO DA CONTA =====
                Saldo disponível: R$%s
                ==========================
                """, saldo.setScale(2, RoundingMode.HALF_UP)
        );

        System.out.println(mensagem);
    }

    @Override
    public void quantidadeContasCadastradas(int qntdTotal) {
        String mensagem = String.format("""
                ===== QUANTIDADE CONTAS CADASTRADAS =====
                Total: %d
                ==========================
                """, qntdTotal
        );
        System.out.println(mensagem);
    }
}
