package br.ifba.edu.aval3.state;

import br.ifba.edu.aval.exception.AtividadeNaoPermitidaException;
import br.ifba.edu.aval.model.BoletimProva;
import br.ifba.edu.aval.model.Prisma;

import java.time.Duration;

public class Pista extends FaseProva {
    private static Pista instance;

    private Pista() {}

    public void registrar(FaseBoletim boletim, Integer prismaID, Duration tempo) throws AtividadeNaoPermitidaException {
        boletim.registrarPassagem(prismaID, tempo);
    }

    @Override
    public void registrarLargada(FaseBoletim boletim) throws AtividadeNaoPermitidaException {}

    @Override
    public void registrarChegada(FaseBoletim boletim, Duration tempo) throws AtividadeNaoPermitidaException {
        boletim.setFase(PosProva.instance());
        boletim.registrarPassagem(Prisma.CHEGADA, tempo);
    }

    public static Pista instance() {
        if (instance == null)
            instance = new Pista();

        return instance;
    }
}
