package br.ifba.edu.aval;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import br.ifba.edu.aval.exception.AtividadeNaoPermitidaException;
import br.ifba.edu.aval.exception.DNFException;
import br.ifba.edu.aval.model.Apurador;
import br.ifba.edu.aval.model.Dificuldade;
import br.ifba.edu.aval.model.Idade;
import br.ifba.edu.aval.model.Sexo;
import br.ifba.edu.aval3.chain.RegraApuracao;
import br.ifba.edu.aval3.chain.RegraOrdemDosPrismas;
import br.ifba.edu.aval3.chain.RegraPenalizacaoAtraso;
import br.ifba.edu.aval3.chain.RegraRegistrarTodosPrismas;
import br.ifba.edu.aval3.chain.RegraTempoDeProva;
import br.ifba.edu.aval3.chain.RegraTempoMaximoDeProva;
import br.ifba.edu.aval3.chain.Validador;
import br.ifba.edu.aval3.chain.ValidadorCategoria;
import br.ifba.edu.aval3.chain.ValidadorDificuldade;
import br.ifba.edu.aval3.state.Boletim;

public class AppAvaliacao3 extends AppAvaliacaoBase{
	
	private Apurador apurador;
	
	public AppAvaliacao3() {
		this.apurador = new Apurador(Duration.ofMinutes(120), this.construirChain());
	}

	private RegraApuracao construirChain(){
		Validador categoria_H_N_ADULTO = new ValidadorCategoria(Sexo.H, Dificuldade.N, Idade.ADULTO);
		Validador categoria_D_N_INFANTIL = new ValidadorCategoria(Sexo.D, Dificuldade.N, Idade.INFANTIL);

		List<Dificuldade> dificuldades = new ArrayList<>();
		dificuldades.add(Dificuldade.A);
		dificuldades.add(Dificuldade.E);
		Validador validadorDificuldade = new ValidadorDificuldade(dificuldades);

		RegraApuracao regra5 = new RegraPenalizacaoAtraso(null, categoria_H_N_ADULTO);
		RegraApuracao regra4 = new RegraRegistrarTodosPrismas(regra5, categoria_H_N_ADULTO);
		RegraApuracao regra3 = new RegraOrdemDosPrismas(regra4, categoria_H_N_ADULTO);
		RegraApuracao regra2 = new RegraTempoMaximoDeProva(regra3, validadorDificuldade, Duration.ofMinutes(120));

		return new RegraTempoDeProva(regra2, null);
	}
	
	public void aval() {
		System.out.println("* AVALIAÇÃO III **************************");
		this.questao1();
		System.out.println("******************************************");
		this.questao2();
	}

	public void questao1() {
		System.out.println("QUESTÃO 1");
		this.makeBoletinsProva();
		try {
			this.runAtleta4Aval3();
			this.apurarBoletimProva(this.atleta4);
		} catch (AtividadeNaoPermitidaException e) {
			System.err.println("Atividade não permitida na corrida do " + atleta4.cboNumero() + e.getMessage());
		}		
	}
	
	public void questao2() {
		System.out.println("QUESTÃO 2");
		this.makeBoletinsProva();
		System.out.println("**Corrida do Atleta1**");
		try {
			this.runAtleta1Aval1();
			this.apurarBoletimProva(this.atleta1);
		} catch (AtividadeNaoPermitidaException e) {
			System.err.println("Atividade não permitida na corrida do " + atleta1.cboNumero() + ": " + e.getMessage());
		}
		System.out.println("**Corrida do Atleta2**");
		try {
			this.runAtleta2Aval1();
			this.apurarBoletimProva(this.atleta2);
		} catch (AtividadeNaoPermitidaException e) {
			System.err.println("Atividade não permitida na corrida do " + atleta2.cboNumero() + ": " + e.getMessage());
		}
		System.out.println("**Corrida do Atleta3**");
		try {
			this.runAtleta3Aval3();
			this.apurarBoletimProva(this.atleta3);
		} catch (AtividadeNaoPermitidaException e) {
			System.err.println("Atividade não permitida na corrida do " + atleta3.cboNumero() + ": " + e.getMessage());
		}
		System.out.println("******************************************");
		System.out.println("**Corrida do Atleta4**");
		try {
			this.runAtleta4Aval3();
			this.apurarBoletimProva(this.atleta4);
		} catch (AtividadeNaoPermitidaException e) {
			System.err.println("Atividade não permitida na corrida do " + atleta4.cboNumero() + ": " + e.getMessage());
		}
		System.out.println("******************************************");

		System.out.println("**Corrida do Atleta5**");
		try {
			this.runAtleta5Aval3();
			this.apurarBoletimProva(this.atleta5);
		} catch (AtividadeNaoPermitidaException e) {
			System.err.println("Atividade não permitida na corrida do " + atleta5.cboNumero() + ": " + e.getMessage());
		}
		System.out.println("******************************************");
		
		System.out.println("**Corrida do Atleta6**");
		try {
			this.runAtleta6Aval3();
			this.apurarBoletimProva(this.atleta6);
		} catch (AtividadeNaoPermitidaException e) {
			System.err.println("Atividade não permitida na corrida do " + atleta6.cboNumero() + ": " + e.getMessage());
		}
	}

	public void apurarBoletimProva(Boletim boletimProva) {
		System.out.println("*Apurando Atleta (" + boletimProva.cboNumero() + ") ********");
		try {
			System.out.println(apurador.apurar(boletimProva));
			System.out.println("segundos: " + apurador.apurar(boletimProva).toSeconds());
		} catch (DNFException e) {
			System.err.println(boletimProva.cboNumero() + " não concluiu - " + e.getMessage());
		} catch (AtividadeNaoPermitidaException e) {
			System.err.println("Atividade não permitida na corrida do " + boletimProva.cboNumero() + ". Não é permitido apurar: " + e.getMessage());
		}
	}
	
	public static void main(String[] args) {
		new AppAvaliacao3().aval();
	}
}
