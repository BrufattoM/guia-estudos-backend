package br.com.brufatto.votacao.service;

import br.com.brufatto.votacao.domain.OpcaoVoto;
import br.com.brufatto.votacao.domain.Voto;
import br.com.brufatto.votacao.exception.PautaNaoEncontradaException;
import br.com.brufatto.votacao.exception.VotoJaRegistradoException;
import br.com.brufatto.votacao.repository.PautaRepository;
import br.com.brufatto.votacao.repository.VotoRepository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class VotingService {
    private final VotoRepository votoRepository;
    private final PautaRepository pautaRepository;

    public VotingService(VotoRepository votoRepository,
                         PautaRepository pautaRepository) {
        this.votoRepository = votoRepository;
        this.pautaRepository = pautaRepository;
    }

    public void votar(Voto voto){
        if (!pautaRepository.existe(voto.pautaId())){
            throw new PautaNaoEncontradaException(voto.pautaId());
        }

        if (votoRepository.jaVotou(voto.pautaId(), voto.associadoId())){
            throw new VotoJaRegistradoException(voto.associadoId(), voto.pautaId());
        }

        votoRepository.salvar(voto);
    }

    public Map<OpcaoVoto, Integer> apurar(long pautaId){
        if (!pautaRepository.existe(pautaId)){
            throw new PautaNaoEncontradaException(pautaId);
        }

        List<Voto> votosDaPauta = votoRepository.buscarPorPauta(pautaId);

        int votosSim = 0, votosNao = 0;

        Map<OpcaoVoto, Integer> resultado = new HashMap<>();

        for (Voto voto : votosDaPauta){
            switch (voto.opcaoVoto()){
                case OpcaoVoto.SIM -> votosSim++;
                case OpcaoVoto.NAO -> votosNao++;
            }
        }
        resultado.put(OpcaoVoto.SIM, votosSim);
        resultado.put(OpcaoVoto.NAO, votosNao);

        return resultado;
    }


}
