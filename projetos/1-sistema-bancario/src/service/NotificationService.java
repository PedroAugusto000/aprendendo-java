package service;

import java.math.BigDecimal;

public interface NotificationService {
    void dadosCliente(int id, String nome, String cpf, int idade);
    void dadosConta(String numero, String titular, BigDecimal saldo, boolean ativa);
    void saldoDisponível(BigDecimal saldo);
    void quantidadeContasCadastradas(int qntdTotal);
}
