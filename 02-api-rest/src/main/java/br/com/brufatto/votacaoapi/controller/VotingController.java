package br.com.brufatto.votacaoapi.controller;

import br.com.brufatto.votacaoapi.domain.NovaPauta;
import br.com.brufatto.votacaoapi.domain.Pauta;
import br.com.brufatto.votacaoapi.repository.PautaRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class VotingController {

    private final PautaRepository pautaRepository;

    public VotingController(PautaRepository pautaRepository) {
        this.pautaRepository = pautaRepository;
    }

    @GetMapping("/pautas")
    public List<Pauta> listar(){
        return pautaRepository.buscarPautas();
    }

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping("/criarpautas")
    public void criarPauta(@RequestBody NovaPauta tituloPauta){
        pautaRepository.salvar(tituloPauta);
    }
}
