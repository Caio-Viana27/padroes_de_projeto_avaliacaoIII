package br.ifba.edu.aval3.state;

import br.ifba.edu.aval.exception.AtividadeNaoPermitidaException;
import br.ifba.edu.aval.model.Categoria;

import java.time.Duration;
import java.util.List;

public interface Boletim {
     List<Integer> getOrdemPrismas();
     Categoria getCategoria();
     String cboNumero();
     Duration getTempo(Integer prismaID);
     void setTempoProva(Duration tempoProva);
     Duration getTempoDeProvaPosApuracao();
     void registrar(Integer prismaID, Duration tempo) throws AtividadeNaoPermitidaException;
     void registrarAtrasoPartida(Long minutoPartidaEfetivo) throws AtividadeNaoPermitidaException;
     Long getMinutosAtraso() throws AtividadeNaoPermitidaException;
     void apresentarPraLargada() throws AtividadeNaoPermitidaException;
     void registrarLargada() throws AtividadeNaoPermitidaException;
     void registrarChegada(Duration tempo) throws AtividadeNaoPermitidaException;
}
