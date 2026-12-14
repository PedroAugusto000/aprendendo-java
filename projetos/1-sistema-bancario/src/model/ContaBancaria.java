package model;

import exception.ContaDesativadaException;
import exception.SaldoInsuficienteException;

import java.math.BigDecimal;
import java.security.SecureRandom;

public class ContaBancaria {

    protected String numero;
    private Cliente titular;
    private BigDecimal saldo = BigDecimal.ZERO;
    private boolean ativa = true;
    private static int totalContas;

    private static final SecureRandom RANDOM = new SecureRandom();

    public ContaBancaria(Cliente titular, BigDecimal saldo) {
        totalContas++;
        this.numero = geraNumeroConta();
        this.titular = titular;
        this.saldo = saldo;
    }

    // Getters
    public String getNumero() {
        return numero;
    }

    public Cliente getTitular() {
        return titular;
    }

    public BigDecimal getSaldo() {
        return saldo;
    }

    public boolean isAtiva() {
        return ativa;
    }

    public int getTotalContas() {
        return totalContas;
    }

    // Domain methods
    private String geraNumeroConta() {
        return String.format("%09d", RANDOM.nextInt(1_000_000_000));
    }

    public void depositar(BigDecimal quantidade) {
        if(quantidade == null || quantidade.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("O valor a ser depositado deve ser maior que zero.");
        }
        this.saldo = saldo.add(quantidade);
    }

    public void sacar(BigDecimal quantidade) {
        if(quantidade == null || quantidade.compareTo(BigDecimal.ZERO) <= 0) throw new IllegalArgumentException("O valor a ser sacado deve ser maior que zero.");
        if(quantidade.compareTo(saldo) > 0) { throw new SaldoInsuficienteException(); }

        this.saldo = saldo.subtract(quantidade);
    }

    public void transferir(ContaBancaria destino, BigDecimal quantidade) {
        if(!isAtiva() || !destino.isAtiva()) throw new ContaDesativadaException();
        if(quantidade.compareTo(BigDecimal.ZERO) <= 0) throw new IllegalArgumentException("O valor a ser transferido deve ser maior que zero.");
        if(this.numero.equals(destino.getNumero())) throw new RuntimeException("Não é possível realizar transferências para a mesma conta.");

        sacar(quantidade);
        destino.depositar(quantidade);
    }
}
