package br.ifba.edu.aval3.state;

import br.ifba.edu.aval.exception.AtividadeNaoPermitidaException;

import java.time.Duration;

public abstract class FaseProva {
    public void registrar(FaseBoletim boletim, Integer prismaID, Duration tempo) throws AtividadeNaoPermitidaException {
        throw new AtividadeNaoPermitidaException("Não pode registrar prisma");
    }

    public void registrarAtrasoPartida(FaseBoletim boletim, Long minutoPartidaEfetivo) throws AtividadeNaoPermitidaException {
        boletim.setMinutoPartidaEfetivo(minutoPartidaEfetivo);
    }

    public Long getMinutosAtraso(FaseBoletim boletim) throws AtividadeNaoPermitidaException {
        return boletim.getTempoProvaEfetivo() - boletim.getTempoProvaEstimado();
    }

    public void apresentarPraLargada(FaseBoletim boletim) throws AtividadeNaoPermitidaException {
        throw new AtividadeNaoPermitidaException("Fase não permite se apresentar pra largada.");
    }

    public void registrarLargada(FaseBoletim boletim) throws AtividadeNaoPermitidaException{
        throw new AtividadeNaoPermitidaException("Fase não permite largar.");
    }

    public void registrarChegada(FaseBoletim boletim, Duration tempo) throws AtividadeNaoPermitidaException {
        throw new AtividadeNaoPermitidaException("Fase não permite registro de chegada.");
    }
}
