package exception;

public class ContaDesativadaException extends RuntimeException {
    public ContaDesativadaException() {
        super(
                "Não é possível realizar operações com a conta desativada.");
    }
}
