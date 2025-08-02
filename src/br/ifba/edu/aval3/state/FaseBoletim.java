package br.ifba.edu.aval3.state;

import java.time.Duration;

public interface FaseBoletim {
    void registrarPassagem(Integer prismaID, Duration tempo);
    void setFase(FaseProva novaFase);
    void setMinutoPartidaEfetivo(Long tempo);
    Long getTempoProvaEstimado();
    Long getTempoProvaEfetivo();
}
