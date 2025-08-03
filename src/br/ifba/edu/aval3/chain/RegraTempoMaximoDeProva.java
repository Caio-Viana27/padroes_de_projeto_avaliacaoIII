package br.ifba.edu.aval3.chain;

import br.ifba.edu.aval.exception.DNFException;
import br.ifba.edu.aval.model.Prisma;
import br.ifba.edu.aval3.state.Boletim;

import java.time.Duration;

public class RegraTempoMaximoDeProva extends RegraApuracao {
    private Duration tempoMaximo;

    public RegraTempoMaximoDeProva(RegraApuracao proximaRegra, Validador validador, Duration tempoMaximo) {
        super(proximaRegra, validador);
        this.tempoMaximo = tempoMaximo;
    }

    protected void aplicarRegra(Boletim boletim) throws DNFException {
        Duration tempoProva = boletim.getTempo(Prisma.CHEGADA);

        if(tempoProva.compareTo(tempoMaximo) > 0)
            throw new DNFException("O atleta finalizou a prova, após o tempo limite");
    }
}
