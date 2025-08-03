package br.ifba.edu.aval3.chain;

import br.ifba.edu.aval.exception.DNFException;
import br.ifba.edu.aval.model.Prisma;
import br.ifba.edu.aval3.state.Boletim;

import java.time.Duration;
import java.util.List;

public class RegraRegistrarTodosPrismas extends RegraApuracao {

    public RegraRegistrarTodosPrismas(RegraApuracao proximaRegra, Validador validador) {
        super(proximaRegra, validador);
    }

    protected void aplicarRegra(Boletim boletim) throws DNFException {
        List<Integer> ordemPrismas = boletim.getOrdemPrismas();

        for (int iCont = 0; iCont < ordemPrismas.size() - 1; iCont++) {
            Duration tempo = boletim.getTempo(ordemPrismas.get(iCont));

            if (ordemPrismas.get(iCont) != Prisma.CHEGADA && tempo == null)
                throw new DNFException("Atleta não registrou um dos prismas.");
        }
    }
}
