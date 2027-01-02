package br.com.brufatto.votacao.repository;

import br.com.brufatto.votacao.domain.Pauta;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PautaRepository {
    private final Map<Long, Pauta> pautas = new HashMap<>();

    public void salvar(String pautaTitle) {
        Pauta pauta = new Pauta(pautas.size() + 1L, pautaTitle);
        pautas.put(pauta.pautaId(), pauta);
    }

    public boolean existe(Long id) { return pautas.containsKey(id); }

    public List<Pauta> buscarPautas(){
        return new ArrayList<>(pautas.values());
    }

    public Pauta buscarPautaPorId(long pautaId){
        return pautas.get(pautaId);
    }
}