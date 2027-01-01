package br.com.brufatto.votacao;

import br.com.brufatto.votacao.domain.OpcaoVoto;
import br.com.brufatto.votacao.domain.Pauta;
import br.com.brufatto.votacao.domain.Voto;
import br.com.brufatto.votacao.exception.PautaNaoEncontradaException;
import br.com.brufatto.votacao.exception.VotoJaRegistradoException;
import br.com.brufatto.votacao.repository.PautaRepository;
import br.com.brufatto.votacao.repository.VotoRepository;
import br.com.brufatto.votacao.service.VotingService;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Main {
    static PautaRepository pautaRepository = new PautaRepository();
    static VotoRepository votoRepository = new VotoRepository();

    static VotingService votingService = new VotingService(votoRepository, pautaRepository);
    static void main(String[] args) {
        IO.println("Sistema de votação simplificado");
        IO.println("Criando uma pauta");
        Pauta pauta1 = new Pauta(1L,"Reduzir celulas de cirulação");

        pautaRepository.salvar(pauta1);

        Voto voto1 = new Voto(OpcaoVoto.SIM, pauta1.pautaId(), 1L);
        Voto voto2 = new Voto(OpcaoVoto.NAO, pauta1.pautaId(), 2L);
        Voto voto3 = new Voto(OpcaoVoto.NAO, pauta1.pautaId(), 3L);
        Voto voto4 = new Voto(OpcaoVoto.NAO, 2L, 3L);

        tentativaDeVoto(voto1);
        tentativaDeVoto(voto1);
        tentativaDeVoto(voto2);
        tentativaDeVoto(voto3);
        tentativaDeVoto(voto4);

        Map<OpcaoVoto, Integer> resultado = votingService.apurar(pauta1.pautaId());

        IO.println(String.format("Votos referentes à pauta [%s]:\nVotos SIM: [%d] \nVotos NAO: [%d]",pauta1.tituloPauta(), resultado.get(OpcaoVoto.SIM), resultado.get(OpcaoVoto.NAO)));
    }

    private static void tentativaDeVoto(Voto voto){
        try {
            votingService.votar(voto);
        } catch (PautaNaoEncontradaException | VotoJaRegistradoException Exception) {
            IO.println(Exception.getMessage());
        }
    }
}
