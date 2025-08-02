package br.ifba.edu.aval.model;

public record Categoria(Sexo sexo,  Idade idade, Dificuldade dificuldade) {
	public String toString() {
		return this.sexo().toString() + this.idade().toString() + this.dificuldade().toString();
	}
}
