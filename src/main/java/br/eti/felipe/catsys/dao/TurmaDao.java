package br.eti.felipe.catsys.dao;

import br.eti.felipe.catsys.domain.Turma;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class TurmaDao extends Dao<Turma> {

    public TurmaDao() {
        super(Turma.class);
    }

    public Turma buscarPorNome(String nome) {
        try {
            return em.createQuery("SELECT p FROM Turma p WHERE p.nome = :nome", Turma.class)
                    .setParameter("nome", nome)
                    .getSingleResult();
        } catch (Exception e) {
            return null;
        }
    }

}
