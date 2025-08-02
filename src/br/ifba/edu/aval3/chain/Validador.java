package br.ifba.edu.aval3.chain;

import br.ifba.edu.aval3.state.Boletim;

public interface Validador {
    boolean aplicavel(Boletim boletim);
}
