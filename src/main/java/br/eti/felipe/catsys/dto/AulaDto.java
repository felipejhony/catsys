package br.eti.felipe.catsys.dto;

import br.eti.felipe.catsys.domain.Aluno;
import br.eti.felipe.catsys.domain.Aula;
import br.eti.felipe.catsys.domain.Presenca;
import br.eti.felipe.catsys.domain.Turma;

import java.util.List;

public class AulaDto {

    private Aula aula;
    private List<Presenca> presencas;

    public Aula getAula() {
        return aula;
    }

    public void setAula(Aula aula) {
        this.aula = aula;
    }

    public List<Presenca> getPresencas() {
        return presencas;
    }

    public void setPresencas(List<Presenca> presencas) {
        this.presencas = presencas;
    }
}
