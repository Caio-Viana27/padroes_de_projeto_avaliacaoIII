package br.ifba.edu.aval3.chain;

import br.ifba.edu.aval.exception.DNFException;
import br.ifba.edu.aval3.state.Boletim;

import java.time.Duration;
import java.util.List;

public class RegraOrdemDosPrismas extends RegraApuracao {

    public RegraOrdemDosPrismas(RegraApuracao proximaRegra, Validador validador) {
        super(proximaRegra, validador);
    }

    protected void aplicarRegra(Boletim boletim) throws DNFException {
        List<Integer> ordemPrismas = boletim.getOrdemPrismas();

        for(int iCont = 0; iCont < ordemPrismas.size() - 1; iCont++) {
            Duration anterior = boletim.getTempo(ordemPrismas.get(iCont));
            Duration atual = boletim.getTempo(ordemPrismas.get(iCont+1));

            if(anterior != null && atual != null)
                if(anterior.compareTo(atual) > 0)
                    throw new DNFException("Atleta registrou prisma fora da ordem");
        }
    }
}
