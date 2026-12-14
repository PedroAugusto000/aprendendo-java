import exception.ContaDesativadaException;
import model.Cliente;
import model.ContaBancaria;
import repository.ContaRepository;
import service.NotificationService;
import service.NotificationServiceImpl;
import validator.ApplicationValidator;

import java.math.BigDecimal;

public class Main {

    public static void main(String[] args) {

        ApplicationValidator validator = new ApplicationValidator();
        ContaRepository contaRepository = new ContaRepository();
        NotificationService notificationService = new NotificationServiceImpl();

        Cliente cliente = cadastrar("Pedro Augusto Moura de Oliveira", "12345678901", 21);
        // Validações: Idade -> Campo (nome + CPF)
        validator.validaIdade(cliente.getIdade());
        validator.validaCampos(cliente.getNome(), cliente.getCpf());

        // Validações: Valida se titular foi cadastrado na conta
        ContaBancaria contaBancaria = new ContaBancaria(cliente, new BigDecimal("1500"));
        validator.validaSeClienteFoiCadastrado(contaBancaria);

        // RF03: Depositar
        if(!contaBancaria.isAtiva()) { throw new ContaDesativadaException(); }
        contaBancaria.depositar(new BigDecimal("500.0"));

        // RF04: Sacar
        if(!contaBancaria.isAtiva()) { throw new ContaDesativadaException(); }
        contaBancaria.sacar(new BigDecimal("1500.0"));

        // RF05: Transferir fundos
        Cliente outroCliente = new Cliente("Joana Ferreira", "98765432109", 34);
        ContaBancaria outraContaBancaria = new ContaBancaria(outroCliente, new BigDecimal("10000"));

        contaRepository.salvar(contaBancaria);
        contaRepository.salvar(outraContaBancaria);
        ContaBancaria destino = contaRepository.findByNumero(outraContaBancaria.getNumero());
        contaBancaria.transferir(destino, new BigDecimal("250"));

        // RF06. Consulta de informações
        notificationService.dadosCliente(cliente.getId(), cliente.getNome(), cliente.getCpf(), cliente.getIdade());
        notificationService.dadosConta(contaBancaria.getNumero(), contaBancaria.getTitular().getNome(), contaBancaria.getSaldo(), contaBancaria.isAtiva());
        notificationService.saldoDisponível(contaBancaria.getSaldo());
        notificationService.quantidadeContasCadastradas(contaBancaria.getTotalContas());
    }

    private static Cliente cadastrar(String nome, String cpf, int idade) {

        return new Cliente(nome, cpf, idade);
    }
}