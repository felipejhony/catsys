package br.eti.felipe.catsys.dao;

import br.eti.felipe.catsys.domain.Professor;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class ProfessorDao extends Dao<Professor> {

    public ProfessorDao() {
        super(Professor.class);
    }

    public Professor buscarPorMatricula(String matricula) {
        try {
            return em.createQuery("SELECT p FROM Professor p WHERE p.matricula = :matricula", Professor.class)
                    .setParameter("matricula", matricula)
                    .getSingleResult();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

}
