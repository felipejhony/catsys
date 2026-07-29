package br.eti.felipe.catsys.dao;

import br.eti.felipe.catsys.domain.Aluno;
import br.eti.felipe.catsys.domain.Professor;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

import java.util.List;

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
            return null;
        }
    }

    public List<Aluno> buscarPorTurma(Long codTurma) {
        return em.createQuery("SELECT a FROM Aluno a WHERE a.codTurma = :codTurma", Aluno.class)
                .setParameter("codTurma", codTurma)
                .getResultList();
    }

    @Transactional
    public void tirarAlunosDaTurma(Long codTurma){
        em.createQuery("UPDATE Aluno a SET a.codTurma = null WHERE a.codTurma = :codTurma")
                .setParameter("codTurma", codTurma)
                .executeUpdate();
    }
}
