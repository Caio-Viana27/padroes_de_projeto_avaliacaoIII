package br.ifba.edu.aval3.chain;

import br.ifba.edu.aval.exception.AtividadeNaoPermitidaException;
import br.ifba.edu.aval.exception.DNFException;
import br.ifba.edu.aval3.state.Boletim;

import java.time.Duration;

public class RegraPenalizacaoAtraso extends RegraApuracao {

    public RegraPenalizacaoAtraso(RegraApuracao proximaRegra, Validador validador) {
        super(proximaRegra, validador);
    }

    protected void aplicarRegra(Boletim boletim) throws DNFException, AtividadeNaoPermitidaException {
        Duration tempoProva = boletim.getTempoDeProvaPosApuracao();
        tempoProva = tempoProva.plus(Duration.ofMinutes(boletim.getMinutosAtraso()));
    }
}
