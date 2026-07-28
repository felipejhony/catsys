package br.eti.felipe.catsys.domain;

import jakarta.persistence.*;

@Entity
@Table(name = "TURMA")
public class Turma {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long codTurma;

    @Column(nullable = false)
    private String nome;

    @Column(name = "COD_PROFESSOR", nullable = false)
    private Long professorId;

    public Turma() {
    }

    public Long getCodTurma() {
        return codTurma;
    }

    public void setCodTurma(Long codTurma) {
        this.codTurma = codTurma;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Long getProfessorId() {
        return professorId;
    }

    public void setProfessorId(Long professorId) {
        this.professorId = professorId;
    }
}
