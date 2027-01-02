package br.com.brufatto.votacaoapi.exception;

public class VotoJaRegistradoException extends RuntimeException {
    public VotoJaRegistradoException(long associadoId, long pautaId) {
        super(String.format("Voto ja registrado id: [%s] na Pauta id: [%s]", associadoId, pautaId));
    }
}
