package br.com.brufatto.votacao;

import br.com.brufatto.votacao.domain.OpcaoVoto;
import br.com.brufatto.votacao.domain.Pauta;
import br.com.brufatto.votacao.domain.Voto;
import br.com.brufatto.votacao.exception.PautaNaoEncontradaException;
import br.com.brufatto.votacao.exception.VotoJaRegistradoException;
import br.com.brufatto.votacao.repository.PautaRepository;
import br.com.brufatto.votacao.repository.VotoRepository;
import br.com.brufatto.votacao.service.VotingService;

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
            opcaoSelecionadaMenu = Math.toIntExact(validaEntradaUsuario("O que deseja fazer: ", true));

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
        if (pautaRepository.buscarPautas().isEmpty()){
            IO.println("Não há pautas a serem votadas");
            return;
        }

        IO.println("==Menu de votação==");
        IO.println("Selecione a Pauta que deseja votar:");

        boolean validOption = false;
        long pautaDesejada = 0L;

        while (!validOption){
            listarPautasMenu();
            pautaDesejada = validaEntradaUsuario("Qual deseja votar: ", false);

            if (!pautaRepository.existe(pautaDesejada)){
                IO.println("A pauta escolhida não existe!");
            }else {
                validOption = true;
            }
        }

        validOption = false;
        OpcaoVoto opcaoVoto = null;
        while (!validOption) {
            validOption = true;
            IO.println("Qual opção de voto deseja selecionar: ");
            IO.println("1 - SIM");
            IO.println("2 - NÃO");

            int opcaoSelecionada = Math.toIntExact(validaEntradaUsuario("Opção: ", true));
            switch (opcaoSelecionada) {
                case 1:
                    opcaoVoto = OpcaoVoto.SIM;
                    break;
                case 2:
                    opcaoVoto = OpcaoVoto.NAO;
                    break;
                default:
                    IO.println("Opção invalida");
                    validOption = false;
            }

        }

        Voto pretencaoDeVoto = new Voto(opcaoVoto, pautaDesejada, validaEntradaUsuario("Qual seu numero de associado: ", false));
        try {
            votingService.votar(pretencaoDeVoto);
        } catch (PautaNaoEncontradaException | VotoJaRegistradoException Exception) {
            IO.println(Exception.getMessage());
        }
    }

    private static void criarPautaMenu(){
        IO.println("==Menu de criação de Pauta==");

        String titulo = "";
        while (titulo.isBlank()){
            titulo = IO.readln("Escreva o titulo da Pauta: ");
        }

        pautaRepository.salvar(titulo);
    }

    private static void apurarVotosMenu(){
        if (pautaRepository.buscarPautas().isEmpty()){
            IO.println("Não há pautas a serem apuradas");
            return;
        }

        IO.println("==Menu de apuração de votos==");
        IO.println("Selecione a Pauta que deseja apurar:");

        boolean validOption = false;
        long pautaDesejada = 0L;

        while (!validOption){
            listarPautasMenu();
            pautaDesejada = validaEntradaUsuario("Qual deseja apurar: ", false);

            if (!pautaRepository.existe(pautaDesejada)){
                IO.println("A pauta escolhida não existe!");
            }else {
                validOption = true;
            }
        }

        Map<OpcaoVoto, Integer> resultado = votingService.apurar(pautaDesejada);
        Pauta pauta = pautaRepository.buscarPautaPorId(pautaDesejada);
        IO.println(String.format("Votos referentes à pauta [%s]:\nVotos SIM: [%d] \nVotos NAO: [%d]", pauta.tituloPauta(), resultado.get(OpcaoVoto.SIM), resultado.get(OpcaoVoto.NAO)));

    }

    private static void listarPautasMenu(){
        for (Pauta pauta : pautaRepository.buscarPautas()){
            IO.println(String.format("ID: [%d] | Titulo: [%s]", pauta.pautaId(), pauta.tituloPauta()));
        }
    }

    private static long validaEntradaUsuario(String pergunta, boolean paraMenu){
        boolean entradaValida = false;
        String entradaUsuario = "";

        long retornoValidado = 0;
        while (!entradaValida){
            entradaUsuario = IO.readln(String.format("%s",pergunta));

            try {
                retornoValidado =  Long.parseLong(entradaUsuario.trim());
                if (paraMenu && Integer.MAX_VALUE<retornoValidado){
                    retornoValidado = Integer.MAX_VALUE;
                }
                entradaValida = true;
            }catch (Exception e){
                IO.println("Entrada invalida!");
            }

        }
        return retornoValidado;
    }
}
