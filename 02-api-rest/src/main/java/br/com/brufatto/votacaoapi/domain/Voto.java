package br.com.brufatto.votacaoapi.domain;

public record Voto(OpcaoVoto opcaoVoto, long pautaId, long associadoId) {
}
