package br.eti.felipe.catsys.dao;

import br.eti.felipe.catsys.domain.Aluno;
import br.eti.felipe.catsys.domain.Aula;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

import java.time.LocalDate;
import java.util.List;

@ApplicationScoped
public class AulaDao extends Dao<Aula> {

    public AulaDao() {
        super(Aula.class);
    }

    public Aula buscarPorData(Long codTurma, LocalDate dataAula) {
        try {
            return em.createQuery(
                            "SELECT a FROM Aula a WHERE a.codTurma = :codTurma AND a.dataAula = :dataAula",
                            Aula.class)
                    .setParameter("codTurma", codTurma)
                    .setParameter("dataAula", dataAula)
                    .getSingleResult();
        } catch (jakarta.persistence.NoResultException e) {
            return null;
        }
    }
}
