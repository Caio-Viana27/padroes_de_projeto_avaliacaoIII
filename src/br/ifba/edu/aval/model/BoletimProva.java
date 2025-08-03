package br.ifba.edu.aval.model;

import java.time.Duration;
import java.util.List;

import br.ifba.edu.aval.exception.AtividadeNaoPermitidaException;
import br.ifba.edu.aval1.prototype.ListaPassagens;
import br.ifba.edu.aval3.state.Boletim;
import br.ifba.edu.aval3.state.FaseBoletim;
import br.ifba.edu.aval3.state.FaseProva;
import br.ifba.edu.aval3.state.PreProva;

public class BoletimProva implements FaseBoletim, Boletim {
	public String cboNumero;
	public ListaPassagens passagens;
	public Long minutoPartidaPrevisto;
	public Long minutoPartidaEfetivo;

	private Duration TempoDeProvaPosApuracao;
	private final Categoria categoria;
	private FaseProva faseProva;
	
	public BoletimProva(String cboNumero, Long minutoPartidaPrevisto, ListaPassagens passagens, Categoria categoria) {
		super();
		this.cboNumero = cboNumero;
		this.passagens = passagens;
		this.minutoPartidaEfetivo = this.minutoPartidaPrevisto = minutoPartidaPrevisto;
		this.categoria = categoria;
		this.faseProva = PreProva.instance();
	}
	

	public List<Integer> getOrdemPrismas() {
		return this.passagens.getOrdemPassagem();
	}

	public Categoria getCategoria() {
		return this.categoria;
	}
	
	public String cboNumero() {
		return this.cboNumero;
	}
	
	@Override
	public String toString() {
		return "BoletimProva [cboNumero=" + cboNumero + ", passagens=" + passagens + "]";
	}	
	
	public Duration getTempo(Integer prismaID) {
		return this.passagens.getTempo(prismaID);
	}

	public void setTempoProva(Duration tempoProva){
		this.TempoDeProvaPosApuracao = tempoProva;
	}

	public Duration getTempoDeProvaPosApuracao() {
		return TempoDeProvaPosApuracao;
	}
	
	public void registrar(Integer prismaID, Duration tempo) throws AtividadeNaoPermitidaException {
		faseProva.registrar(this, prismaID, tempo);
	}

	public void registrarAtrasoPartida(Long minutoPartidaEfetivo) throws AtividadeNaoPermitidaException {
		faseProva.registrarAtrasoPartida(this, minutoPartidaEfetivo);
	}
	
	public Long getMinutosAtraso() throws AtividadeNaoPermitidaException {
		return faseProva.getMinutosAtraso(this);
	}	
	
	public void apresentarPraLargada() throws AtividadeNaoPermitidaException {
		faseProva.apresentarPraLargada(this);
	}
	
	public void registrarLargada() throws AtividadeNaoPermitidaException {
		faseProva.registrarLargada(this);
	}

	public void registrarChegada(Duration tempo) throws AtividadeNaoPermitidaException {
		faseProva.registrarChegada(this, tempo);
	}

	public void registrarPassagem(Integer prismaID, Duration tempo) {
		this.passagens.registrarPassagem(prismaID, tempo);
	}

	public void setFase(FaseProva novaFase) {
		this.faseProva = novaFase;
	}

	public void setMinutoPartidaEfetivo(Long tempo) {
		this.minutoPartidaEfetivo = tempo;
	}

	public Long getTempoProvaEstimado() {
		return minutoPartidaPrevisto;
	}

	public Long getTempoProvaEfetivo() {
		return minutoPartidaEfetivo;
	}
}
