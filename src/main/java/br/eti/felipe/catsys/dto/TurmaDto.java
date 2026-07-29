package br.eti.felipe.catsys.dto;

import br.eti.felipe.catsys.domain.Aluno;
import br.eti.felipe.catsys.domain.Turma;

import java.util.List;

public class TurmaDto {

    private Turma turma;
    private List<Aluno> alunos;

    public Turma getTurma() { return turma; }
    public void setTurma(Turma turma) { this.turma = turma; }

    public List<Aluno> getAlunos() { return alunos; }
    public void setAlunos(List<Aluno> alunos) { this.alunos = alunos; }

}
