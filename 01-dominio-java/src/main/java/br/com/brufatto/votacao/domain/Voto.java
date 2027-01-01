package br.com.brufatto.votacao.domain;

public record Voto(OpcaoVoto opcaoVoto, long pautaId, long associadoId) {
}
