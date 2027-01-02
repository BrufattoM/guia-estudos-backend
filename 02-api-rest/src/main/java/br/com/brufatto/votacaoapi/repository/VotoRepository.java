package br.com.brufatto.votacaoapi.repository;

import br.com.brufatto.votacaoapi.domain.Voto;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class VotoRepository {
    private record VotoKey(Long pautaId, Long associadoId) {}

    private final Map<VotoKey, Voto> votos = new HashMap<>();

    public void salvar(Voto voto){
        VotoKey voteKey = new VotoKey(voto.pautaId(), voto.associadoId());
        votos.put(voteKey, voto);
    }

    public boolean jaVotou(long pautaId, long associadoId){return votos.containsKey(new VotoKey(pautaId, associadoId));}

    public List<Voto> buscarPorPauta(Long pautaId) {
        List<Voto> votosDaPauta = new ArrayList<>();

        for (Voto voto : votos.values()) {
            if (pautaId.equals(voto.pautaId())){
                votosDaPauta.add(voto);
            }
        }
        return votosDaPauta;
    }

}
