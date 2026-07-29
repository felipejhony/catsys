package br.eti.felipe.catsys.domain;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import java.util.Objects;

@Entity
@Table(name = "PRESENCA")
public class Presenca {

    @EmbeddedId
    private PresencaId id;

    @Column(nullable = false)
    private Boolean presente;

    public PresencaId getId() {
        return id;
    }

    public void setId(PresencaId id) {
        this.id = id;
    }

    public Boolean getPresente() {
        return presente;
    }

    public void setPresente(Boolean presente) {
        this.presente = presente;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Presenca presenca = (Presenca) o;
        return Objects.equals(id, presenca.id) && Objects.equals(presente, presenca.presente);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, presente);
    }
}
