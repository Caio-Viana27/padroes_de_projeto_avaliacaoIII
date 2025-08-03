package br.ifba.edu.aval.model;

import java.time.Duration;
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

		regra.apurar(boletim);
		return boletim.getTempoDeProvaPosApuracao();
	}	
}
