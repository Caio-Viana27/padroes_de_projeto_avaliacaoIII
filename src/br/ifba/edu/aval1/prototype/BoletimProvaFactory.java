package br.ifba.edu.aval1.prototype;

import java.util.HashMap;
import java.util.Map;

import br.ifba.edu.aval.model.*;
import br.ifba.edu.aval3.state.Boletim;


//Não é um FM mas sim um Prototype Manager
public class BoletimProvaFactory {
	
	private static BoletimProvaFactory boletimProvaFactory;
	
	private Map<String, ListaPassagens> listas;

	public static BoletimProvaFactory instance() {
		if(BoletimProvaFactory.boletimProvaFactory == null)
			BoletimProvaFactory.boletimProvaFactory = new BoletimProvaFactory();
		return BoletimProvaFactory.boletimProvaFactory;
	}
	
	private BoletimProvaFactory() {
		this.listas = new HashMap<String, ListaPassagens>();
	}
	
	public void register(Sexo sexo, Idade idade, Dificuldade dificuldade, ListaPassagens listas) {
		Categoria categoria = new Categoria(sexo, idade, dificuldade);
		this.listas.put(categoria.toString(), listas);
	}
	
	public Boletim getBoletim(String numeroCBO, Sexo sexo, Idade idade, Dificuldade dificuldade, Long minutoPartida) {
		Categoria categoria = new Categoria(sexo, idade, dificuldade);
		ListaPassagens lista = this.listas.get(categoria.toString());

		if(lista == null)
			return null;
		return new BoletimProva(numeroCBO, minutoPartida, (ListaPassagens)lista.clone(), categoria);
	}
	
	

}
