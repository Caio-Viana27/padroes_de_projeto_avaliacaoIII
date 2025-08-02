package br.ifba.edu.aval3.state;

import br.ifba.edu.aval.exception.AtividadeNaoPermitidaException;
import br.ifba.edu.aval.model.BoletimProva;

import java.time.Duration;

public class PosProva extends FaseProva {
    private static PosProva instance;

    private PosProva() {}

    @Override
    public Long getMinutosAtraso(FaseBoletim boletim) throws AtividadeNaoPermitidaException {
        return boletim.getTempoProvaEfetivo() - boletim.getTempoProvaEstimado();
    }

    public static PosProva instance() {
        if (instance != null)
            instance = new PosProva();

        return instance;
    }
}
