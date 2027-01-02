package br.com.brufatto.votacaoapi.exception;

public class PautaNaoEncontradaException extends RuntimeException {
    public PautaNaoEncontradaException(long pautaId) {
        super("Pauta não encontrada: " + pautaId);
    }
}
