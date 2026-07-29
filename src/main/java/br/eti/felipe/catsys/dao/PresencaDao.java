package br.eti.felipe.catsys.dao;

import br.eti.felipe.catsys.domain.Aluno;
import br.eti.felipe.catsys.domain.Aula;
import br.eti.felipe.catsys.domain.Presenca;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

import java.time.LocalDate;
import java.util.List;

@ApplicationScoped
public class PresencaDao extends Dao<Presenca> {

    public PresencaDao() {
        super(Presenca.class);
    }

    @Transactional
    public void deletaPresencas(Long codAula) {

        em.createQuery("DELETE FROM Presenca p WHERE p.id.codAula = :codAula")
                .setParameter("codAula", codAula)
                .executeUpdate();
    }

    public List<Presenca> buscaPorAula(Long codAula) {
        return em.createQuery("SELECT a FROM Presenca a WHERE a.id.codAula = :codAula", Presenca.class)
                .setParameter("codAula", codAula)
                .getResultList();
    }
}
