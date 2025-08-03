package br.ifba.edu.aval3.state;

import br.ifba.edu.aval.exception.AtividadeNaoPermitidaException;

public class MomentoLargada extends FaseProva {
    private static MomentoLargada instance;

    private MomentoLargada(){}

    @Override
    public void apresentarPraLargada(FaseBoletim boletim) throws AtividadeNaoPermitidaException {}

    @Override
    public void registrarLargada(FaseBoletim boletim) throws AtividadeNaoPermitidaException {
        boletim.setFase(Pista.instance());
    }

    public static MomentoLargada instance() {
        if (instance == null)
            instance = new MomentoLargada();

        return instance;
    }
}
