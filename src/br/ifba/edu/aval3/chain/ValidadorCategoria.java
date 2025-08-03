package br.ifba.edu.aval3.chain;

import br.ifba.edu.aval.model.Categoria;
import br.ifba.edu.aval.model.Dificuldade;
import br.ifba.edu.aval.model.Idade;
import br.ifba.edu.aval.model.Sexo;
import br.ifba.edu.aval3.state.Boletim;

public class ValidadorCategoria implements Validador {
    private Sexo sexo;
    private Dificuldade dificuldade;
    private Idade idade;

    public ValidadorCategoria(Sexo sexo, Dificuldade dificuldade, Idade idade) {
        this.sexo = sexo;
        this.dificuldade = dificuldade;
        this.idade = idade;
    }

    @Override
    public boolean aplicavel(Boletim boletim) {
        Categoria cat = boletim.getCategoria();
        return (cat.sexo() == sexo && cat.dificuldade() == dificuldade && cat.idade() == idade);
    }
}
