package br.com.brufatto.votacao;

import br.com.brufatto.votacao.domain.Pauta;

import java.util.ArrayList;

public class Main {
    static void main(String[] args) {
        ArrayList<Pauta> m_ListaDePautas = new ArrayList<Pauta>();
        while (true){
            IO.println("Sistema de votação simplificado");
            IO.println("Criando uma pauta");
            Pauta pauta1 = new Pauta(1L,"Reduzir celulas de cirulação");
            m_ListaDePautas.add(pauta1);


        }
    }
}
