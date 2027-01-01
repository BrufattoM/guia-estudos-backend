package br.com.brufatto.votacao.domain;

public record Voto(long votoId, OpcaoVoto opcaoVoto, long pautaId, long associadoId) {
}
