package br.ifba.edu.aval3.chain;

import br.ifba.edu.aval.exception.DNFException;
import br.ifba.edu.aval.model.Prisma;
import br.ifba.edu.aval3.state.Boletim;

import java.time.Duration;

public class RegraTempoDeProva extends RegraApuracao {

    public RegraTempoDeProva(RegraApuracao proximaRegra, Validador validador) {
        super(proximaRegra, validador);
    }

    protected void aplicarRegra(Boletim boletim) throws DNFException {
        Duration tempoProva = Duration.ZERO;
        tempoProva = boletim.getTempo(Prisma.CHEGADA);

        if (tempoProva == null)
            throw new DNFException("Atleta não registrou chegada");
        
        boletim.setTempoProva(tempoProva);
    }
}
