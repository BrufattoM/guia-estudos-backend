package br.com.brufatto.votacao.exception;

public class PautaNaoEncontradaException extends RuntimeException {
    public PautaNaoEncontradaException(long pautaId) {
        super("Pauta não encontrada: " + pautaId);
    }
}
