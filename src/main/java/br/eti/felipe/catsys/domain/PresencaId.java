package br.eti.felipe.catsys.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class PresencaId implements Serializable {

    @Column
    private Long codAula;

    @Column
    private Long codAluno;

    public PresencaId() {
    }

    public PresencaId(Long codAula, Long codAluno) {
        this.codAula = codAula;
        this.codAluno = codAluno;
    }

    public Long getCodAula() {
        return codAula;
    }

    public void setCodAula(Long codAula) {
        this.codAula = codAula;
    }

    public Long getCodAluno() {
        return codAluno;
    }

    public void setCodAluno(Long codAluno) {
        this.codAluno = codAluno;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        PresencaId that = (PresencaId) o;
        return Objects.equals(codAula, that.codAula) && Objects.equals(codAluno, that.codAluno);
    }

    @Override
    public int hashCode() {
        return Objects.hash(codAula, codAluno);
    }
}
