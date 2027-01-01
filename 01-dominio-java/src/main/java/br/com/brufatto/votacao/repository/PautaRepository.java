package br.com.brufatto.votacao.repository;

import br.com.brufatto.votacao.domain.Pauta;

import java.util.HashMap;
import java.util.Map;

public class PautaRepository {
    private final Map<Long, Pauta> pautas = new HashMap<>();

    public void salvar(Pauta pauta) { pautas.put(pauta.pautaId(), pauta); }

    public boolean existe(Long id) { return pautas.containsKey(id); }
}