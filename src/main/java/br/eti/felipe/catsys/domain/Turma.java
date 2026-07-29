package br.eti.felipe.catsys.domain;

import jakarta.persistence.*;

import java.util.Objects;

@Entity
@Table(name = "TURMA")
public class Turma {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long codTurma;

    @Column(nullable = false)
    private String nome;

    @Column(name = "COD_PROFESSOR", nullable = false)
    private Long codProfessor;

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

    public Long getCodProfessor() {
        return codProfessor;
    }

    public void setCodProfessor(Long codProfessor) {
        this.codProfessor = codProfessor;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Turma turma = (Turma) o;
        return Objects.equals(codTurma, turma.codTurma) && Objects.equals(nome, turma.nome) && Objects.equals(codProfessor, turma.codProfessor);
    }

    @Override
    public int hashCode() {
        return Objects.hash(codTurma, nome, codProfessor);
    }
}
