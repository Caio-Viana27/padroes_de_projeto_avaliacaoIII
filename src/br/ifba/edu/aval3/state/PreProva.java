package br.ifba.edu.aval3.state;

import br.ifba.edu.aval.exception.AtividadeNaoPermitidaException;

public class PreProva extends FaseProva {
    private static PreProva instance;

    private PreProva() {}

    @Override
    public void registrarAtrasoPartida(FaseBoletim boletim, Long minutoPartidaEfetivo) throws AtividadeNaoPermitidaException {
        throw new AtividadeNaoPermitidaException("Não pode calcular minutos de atraso");
    }

    @Override
    public Long getMinutosAtraso(FaseBoletim boletim) throws AtividadeNaoPermitidaException {
        throw new AtividadeNaoPermitidaException("Não pode calcular minutos de atraso");
    }

    @Override
    public void apresentarPraLargada(FaseBoletim boletim) throws AtividadeNaoPermitidaException {
        boletim.setFase(MomentoLargada.instance());
    }

    public static PreProva instance() {
        if (instance != null)
            instance = new PreProva();

        return instance;
    }
}
