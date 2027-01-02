package br.com.brufatto.votacaoapi.repository;

import br.com.brufatto.votacaoapi.domain.NovaPauta;
import br.com.brufatto.votacaoapi.domain.Pauta;
import org.springframework.stereotype.Repository;

import java.beans.BeanProperty;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
public class PautaRepository {
    private final Map<Long, Pauta> pautas = new HashMap<>();

    public void salvar(NovaPauta novaPauta) {
        Pauta pauta = new Pauta(pautas.size() + 1L, novaPauta.tituloPauta());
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