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
        IO.println("==Sistema de votação simplificado==");
        int opcaoSelecionadaMenu = 0;
        while (opcaoSelecionadaMenu != 99){
            IO.println("Opções disponíveis no sistema");
            IO.println("[01] Criar Pauta");
            IO.println("[02] Votar em Pauta");
            IO.println("[03] Apurar Votos de uma Pauta");
            IO.println("[99] Sair do sistema");
            opcaoSelecionadaMenu = Integer.parseInt(IO.readln("O que deseja fazer: "));

            switch (opcaoSelecionadaMenu){
                case 1:
                    criarPautaMenu();
                    break;
                case 2:
                    votarEmPautaMenu();
                    break;
                case 3:
                    apurarVotosMenu();
                    break;
                case 99:
                    IO.println("Obrigado por utilizar o sistema!");
                    break;
                default:
                    IO.println("Opção indisponível");

            }
        }
    }

    private static void votarEmPautaMenu(){
        IO.println("==Menu de votação==");
        IO.println("Selecione a Pauta que deseja votar:");

        boolean validOption = false;
        long pautaDesejada = 0L;

        while (!validOption){
            for (Pauta pauta : pautaRepository.buscarPautas()){
                IO.println(String.format("ID: [%d] | Titulo: [%s]", pauta.pautaId(), pauta.tituloPauta()));
            }
            pautaDesejada = Long.parseLong(IO.readln("Qual deseja votar: "));

            if (!pautaRepository.existe(pautaDesejada)){
                IO.println("A pauta escolhida não existe!");
            }else {
                validOption = true;
            }
        }


        validOption = false;
        Voto pretencaoDeVoto = new Voto(OpcaoVoto.SIM, 0L, 0L);
        while (!validOption) {
            validOption = true;
            IO.println("Qual opção de voto deseja selecionar: ");
            IO.println("1 - SIM");
            IO.println("2 - NÃO");

            String opcaoSelecionada = IO.readln("Opção: ");
            switch (Integer.parseInt(opcaoSelecionada)) {
                case 1:
                    pretencaoDeVoto = new Voto(OpcaoVoto.SIM, pautaDesejada, Long.parseLong(IO.readln("Qual seu numero de associado: ")));
                    break;
                case 2:
                    pretencaoDeVoto = new Voto(OpcaoVoto.NAO, pautaDesejada, Long.parseLong(IO.readln("Qual seu numero de associado: ")));
                    break;
                default:
                    IO.println("Opção invalida");
                    validOption = false;
            }

        }

        try {
            votingService.votar(pretencaoDeVoto);
        } catch (PautaNaoEncontradaException | VotoJaRegistradoException Exception) {
            IO.println(Exception.getMessage());
        }
    }

    private static void criarPautaMenu(){
        IO.println("==Menu de criação de Pauta==");
        String titulo = IO.readln("Escreva o titulo da Pauta: ");

        pautaRepository.salvar(titulo);
    }

    private static void apurarVotosMenu(){
        IO.println("==Menu de apuração de votos==");
        IO.println("Selecione a Pauta que deseja apurar:");

        boolean validOption = false;
        long pautaDesejada = 0L;

        while (!validOption){
            for (Pauta pauta : pautaRepository.buscarPautas()){
                IO.println(String.format("ID: [%d] | Titulo: [%s]", pauta.pautaId(), pauta.tituloPauta()));
            }
            pautaDesejada = Long.parseLong(IO.readln("Qual deseja votar: "));

            if (!pautaRepository.existe(pautaDesejada)){
                IO.println("A pauta escolhida não existe!");
            }else {
                validOption = true;
            }
        }

        Map<OpcaoVoto, Integer> resultado = votingService.apurar(pautaDesejada);

        IO.println(String.format("Votos referentes à pauta:\nVotos SIM: [%d] \nVotos NAO: [%d]", resultado.get(OpcaoVoto.SIM), resultado.get(OpcaoVoto.NAO)));

    }
}
