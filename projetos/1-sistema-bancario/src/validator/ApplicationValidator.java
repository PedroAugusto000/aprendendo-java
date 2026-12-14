package validator;

import exception.IdadeNaoPermitidaException;
import model.ContaBancaria;

public class ApplicationValidator {

    public ApplicationValidator() {}

    // === Cliente ===
    public void validaIdade(int idade) {
        if (idade < 18) throw new IdadeNaoPermitidaException(
                "Não é permitido clientes com idade menor que 18 anos"
        );
    }

    public void validaCampos(String nome, String cpf) {
        if(nome == null || nome.isBlank()) throw new IllegalArgumentException("O campo nome é obrigatório.");
        if(cpf == null || cpf.isBlank()) throw new IllegalArgumentException("O campo CPF é obrigatório.");
    }

    // === Conta Bancária ===
    public void validaSeClienteFoiCadastrado(ContaBancaria conta) {
        if(conta.getTitular() == null) {
            throw new IllegalArgumentException("Ao menos um titular da conta deve ser cadastrado.");
        }
    }
}
