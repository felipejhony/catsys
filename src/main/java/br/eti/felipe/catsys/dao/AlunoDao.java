package br.eti.felipe.catsys.dao;

import br.eti.felipe.catsys.domain.Aluno;
import br.eti.felipe.catsys.domain.Professor;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class AlunoDao extends Dao<Aluno> {

    public AlunoDao() {
        super(Aluno.class);
    }

    public Aluno buscarPorMatricula(String matricula) {
        try {
            return em.createQuery("SELECT p FROM Aluno p WHERE p.matricula = :matricula", Aluno.class)
                    .setParameter("matricula", matricula)
                    .getSingleResult();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

}
