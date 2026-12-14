package repository;

import model.ContaBancaria;

import java.util.ArrayList;
import java.util.List;

public class ContaRepository {

    private List<ContaBancaria> contas = new ArrayList<>();

    public void salvar(ContaBancaria cb) {
        contas.add(cb);
    }

    public ContaBancaria findByNumero(String numero) {
        /*
        for(ContaBancaria conta : contas) {
            if(conta.getNumero().equals(numero)) {
                return conta;
            }
        }
        throw new RuntimeException("Conta não encontrada");
         */
        return contas.stream()
                .filter(cb -> cb.getNumero().equals(numero))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Conta não encontrada"));
    }
}
