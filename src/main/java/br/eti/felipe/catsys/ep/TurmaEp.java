package br.eti.felipe.catsys.ep;

import br.eti.felipe.catsys.dao.AlunoDao;
import br.eti.felipe.catsys.dao.TurmaDao;
import br.eti.felipe.catsys.domain.Aluno;
import br.eti.felipe.catsys.domain.Turma;
import br.eti.felipe.catsys.dto.TurmaDto;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.List;

@Path("/turma")
@Produces(MediaType.APPLICATION_JSON)
public class TurmaEp {

    @Inject
    private TurmaDao turmaDao;

    @Inject
    private AlunoDao alunoDao;

    @GET
    public List<Turma> listar() {

        List<Turma> list = turmaDao.listarTodos();

        return list;
    }

    @GET
    @Path("/{id}")
    public Response buscarPorId(@PathParam("id") Long id) {
        Turma turma = turmaDao.buscarPorId(id);
        if (turma == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(turma).build();
    }

    @POST
    public Response criar(TurmaDto turmaDto) {
        try {
            Turma turma = turmaDto.getTurma();
            Turma turmaExistente = turmaDao.buscarPorNome(turma.getNome());
            if (turmaExistente != null) {
                return Response.status(Response.Status.CONFLICT)
                        .entity("Já existe uma turma cadastrada com este nome.")
                        .build();
            }

            turmaDao.salvar(turma);
            atualizaAlunos(turmaDto.getAlunos(), turma);

            return Response.status(Response.Status.CREATED).entity(turma).build();
        } catch (Exception e) {
            e.printStackTrace();
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("Erro ao criar turma: " + e.getMessage())
                    .build();
        }
    }

    @PUT
    @Path("/{id}")
    public Response atualizar(@PathParam("id") Long id, TurmaDto turmaDto) {
        Turma turmaExistente = turmaDao.buscarPorId(id);
        if (turmaExistente == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }

        Turma turma = turmaDto.getTurma();
        turmaExistente.setNome(turma.getNome());
        turmaExistente.setCodProfessor(turma.getCodProfessor());

        Turma turmaAtualizado = turmaDao.atualizar(turmaExistente);
        atualizaAlunos(turmaDto.getAlunos(), turmaAtualizado);

        return Response.ok(turmaAtualizado).build();
    }

    private void atualizaAlunos(List<Aluno> alunos, Turma turma) {

        if (alunos == null) {
            alunos = List.of();
        } else {
            alunoDao.tirarAlunosDaTurma(turma.getCodTurma());
        }

        for (Aluno alunoDto : alunos) {

            Aluno alunoBanco = alunoDao.buscarPorId(alunoDto.getCodAluno());

            if (alunoBanco != null) {
                alunoBanco.setCodTurma(turma.getCodTurma());
                alunoDao.atualizar(alunoBanco);
            }
        }
    }

    @DELETE
    @Path("/{id}")
    public Response deletar(@PathParam("id") Long id) {

        Turma turma = turmaDao.buscarPorId(id);

        if (turma == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }

        List<Aluno> alunos = alunoDao.buscarPorTurma(id);

        atualizaAlunos(alunos, turma);

        turmaDao.deletar(id);
        return Response.noContent().build();
    }

}
