package br.ifba.edu.aval3.chain;

import java.util.List;

import br.ifba.edu.aval.model.Categoria;
import br.ifba.edu.aval.model.Dificuldade;
import br.ifba.edu.aval.model.Idade;
import br.ifba.edu.aval.model.Sexo;
import br.ifba.edu.aval3.state.Boletim;

public class ValidadorDificuldade implements Validador {
    private List<Dificuldade> dificuldades;

    public ValidadorDificuldade(List<Dificuldade> dificuldades) {
        this.dificuldades = dificuldades;
    }

    @Override
    public boolean aplicavel(Boletim boletim) {
        Dificuldade dificuldadeBoletim = boletim.getCategoria().dificuldade();
        for(Dificuldade dificuldade : dificuldades){
            if(dificuldadeBoletim == dificuldade){
                return true;
            }
        }
        return false;
    }
}
