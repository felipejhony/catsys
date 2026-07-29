package br.eti.felipe.catsys.ep;

import br.eti.felipe.catsys.dao.AlunoDao;
import br.eti.felipe.catsys.domain.Aluno;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.ArrayList;
import java.util.List;

@Path("/aluno")
@Produces(MediaType.APPLICATION_JSON)
public class AlunoEp {

    @Inject
    private AlunoDao alunoDao;

    @GET
    public List<Aluno> listar() {

        List<Aluno> list = alunoDao.listarTodos();

        return list;
    }
    @GET
    @Path("/{id}")
    public Response buscarPorId(@PathParam("id") Long id) {
        Aluno aluno = alunoDao.buscarPorId(id);
        if (aluno == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(aluno).build();
    }

    @GET
    @Path("/matricula/{matricula}")
    public Response buscarPorMatricula(@PathParam("matricula") String matricula) {
        Aluno aluno = alunoDao.buscarPorMatricula(matricula);
        if (aluno == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(aluno).build();
    }

    @POST
    public Response criar(Aluno aluno) {
        try {
            Aluno alunoExistente = alunoDao.buscarPorMatricula(aluno.getMatricula());
            if (alunoExistente != null) {
                return Response.status(Response.Status.CONFLICT)
                        .entity("Já existe um aluno cadastrado com esta matrícula.")
                        .build();
            }

            alunoDao.salvar(aluno);
            return Response.status(Response.Status.CREATED).entity(aluno).build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("Erro ao criar aluno: " + e.getMessage())
                    .build();
        }
    }

    @PUT
    @Path("/{id}")
    public Response atualizar(@PathParam("id") Long id, Aluno alunoAtualizado) {
        Aluno alunoExistente = alunoDao.buscarPorId(id);
        if (alunoExistente == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }

        //TODO: atualizar resto dos dados
        alunoExistente.setNome(alunoAtualizado.getNome());
        alunoExistente.setMatricula(alunoAtualizado.getMatricula());

        Aluno atualizado = alunoDao.atualizar(alunoExistente);
        return Response.ok(atualizado).build();
    }

    @DELETE
    @Path("/{id}")
    public Response deletar(@PathParam("id") Long id) {
        Aluno aluno = alunoDao.buscarPorId(id);
        if (aluno == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }

        alunoDao.deletar(id);
        return Response.noContent().build();
    }

    @GET
    @Path("/turma/{codTurma}")
    public Response buscarPorTurma(@PathParam("codTurma") Long codTurma) {
        List<Aluno> alunos = alunoDao.buscarPorTurma(codTurma);
        if (alunos == null) {
            alunos = new ArrayList<>();
        }
        return Response.ok(alunos).build();
    }

}
