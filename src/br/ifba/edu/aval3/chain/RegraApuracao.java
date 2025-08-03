package br.ifba.edu.aval3.chain;

import br.ifba.edu.aval.exception.AtividadeNaoPermitidaException;
import br.ifba.edu.aval.exception.DNFException;
import br.ifba.edu.aval3.state.Boletim;

import java.time.Duration;

public abstract class RegraApuracao {
    protected Validador validador;
    protected RegraApuracao proximaRegra;

    public RegraApuracao(RegraApuracao proximaRegra, Validador validador) {
        this.proximaRegra = proximaRegra;
        this.validador = validador;
    }

    public final void apurar(Boletim boletim) throws DNFException, AtividadeNaoPermitidaException {

        if (this.validador == null) {
            this.aplicarRegra(boletim);
        }
        else if (this.validador.aplicavel(boletim)) {
            this.aplicarRegra(boletim);
        }

        if (proximaRegra == null)
            return;
        this.proximaRegra.apurar(boletim);
    }

    protected abstract void aplicarRegra(Boletim boletim) throws DNFException, AtividadeNaoPermitidaException;
}
