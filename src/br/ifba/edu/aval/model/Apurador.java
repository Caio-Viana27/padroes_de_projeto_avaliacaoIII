package br.ifba.edu.aval.model;

import java.time.Duration;
import java.util.List;

import br.ifba.edu.aval.exception.AtividadeNaoPermitidaException;
import br.ifba.edu.aval.exception.DNFException;
import br.ifba.edu.aval3.chain.RegraApuracao;
import br.ifba.edu.aval3.state.Boletim;

public class Apurador {

	private RegraApuracao regra;
	private Duration tempoMaximo;
	
	public Apurador(Duration tempoMaximoProva, RegraApuracao regra) {
		this.tempoMaximo = tempoMaximoProva;
		this.regra = regra;
	}
	
	public Duration apurar(Boletim boletim) throws DNFException, AtividadeNaoPermitidaException {
		Duration tempoProva = Duration.ZERO;
    	List<Integer> ordemPrismas = boletim.getOrdemPrismas();
		
    	tempoProva = boletim.getTempo(Prisma.CHEGADA);
    	if(tempoProva == null)
    		throw new DNFException("Atleta não registrou chegada");

		//RegraTempoMaximo
   		if(tempoProva.compareTo(this.tempoMaximo) > 0)
   			throw new DNFException("O atleta finalizou a prova, após o tempo limite");

		//prismas em ordem
    	for(int iCont = 0; iCont < ordemPrismas.size() - 1; iCont++) {
    		Duration anterior = boletim.getTempo(ordemPrismas.get(iCont));
    		Duration atual = boletim.getTempo(ordemPrismas.get(iCont+1));
    		if(anterior != null && atual != null)
    			if(anterior.compareTo(atual) > 0)
    				throw new DNFException("Atleta registrou prisma fora da ordem");
    	}

		//Todos os prismas
       	for(int iCont = 0; iCont < ordemPrismas.size() - 1; iCont++) {
			Duration tempo = boletim.getTempo(ordemPrismas.get(iCont));

			if (ordemPrismas.get(iCont) != Prisma.CHEGADA && tempo == null)
				throw new DNFException("Atleta não registrou um dos prismas.");
		}

		//tempodeAtraso
    	tempoProva = tempoProva.plus(Duration.ofMinutes(boletim.getMinutosAtraso()));
    	//return tempoProva;

		regra.apurar(boletim, tempoMaximo);
		return boletim.getTempoDeProvaPosApuracao();
	}	
}
