package br.eti.felipe.catsys.domain;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.Objects;

@Entity
@Table(name = "AULA")
public class Aula {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column
    private Long codAula;

    @Column
    private LocalDate dataAula;

    @Column
    private Long codTurma;

    public Aula() {
    }

    public Long getCodAula() {
        return codAula;
    }

    public void setCodAula(Long codAula) {
        this.codAula = codAula;
    }

    public LocalDate getDataAula() {
        return dataAula;
    }

    public void setDataAula(LocalDate dataAula) {
        this.dataAula = dataAula;
    }

    public Long getCodTurma() {
        return codTurma;
    }

    public void setCodTurma(Long codTurma) {
        this.codTurma = codTurma;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Aula aula = (Aula) o;
        return Objects.equals(codAula, aula.codAula) && Objects.equals(dataAula, aula.dataAula) && Objects.equals(codTurma, aula.codTurma);
    }

    @Override
    public int hashCode() {
        return Objects.hash(codAula, dataAula, codTurma);
    }
}
