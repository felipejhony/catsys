package br.eti.felipe.catsys.ep;

import br.eti.felipe.catsys.dao.ProfessorDao;
import br.eti.felipe.catsys.domain.Professor;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.List;

@Path("/professor")
@Produces(MediaType.APPLICATION_JSON)
public class ProfessorEp {

    @Inject
    private ProfessorDao professorDao;

    @GET
    public List<Professor> listar() {

        List<Professor> list = professorDao.listarTodos();

        if(list.isEmpty()){
            Professor p1 = new Professor();
            p1.setNome("Kaio Prof");
            p1.setMatricula("12345");
            p1.setSenha("senha12345");
            p1.setIdade(16);
            professorDao.salvar(p1);

            Professor p2 = new Professor();
            p2.setNome("Rod Prof");
            p2.setMatricula("54321");
            p2.setSenha("senha54321");
            p2.setIdade(116);
            professorDao.salvar(p2);

            list = professorDao.listarTodos();
        }

        return list;
    }
    @GET
    @Path("/{id}")
    public Response buscarPorId(@PathParam("id") Long id) {
        Professor professor = professorDao.buscarPorId(id);
        if (professor == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(professor).build();
    }

    @GET
    @Path("/matricula/{matricula}")
    public Response buscarPorMatricula(@PathParam("matricula") String matricula) {
        Professor professor = professorDao.buscarPorMatricula(matricula);
        if (professor == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(professor).build();
    }

    @POST
    public Response criar(Professor professor) {
        try {
            Professor professorExistente = professorDao.buscarPorMatricula(professor.getMatricula());
            if (professorExistente != null) {
                return Response.status(Response.Status.CONFLICT)
                        .entity("Já existe um professor cadastrado com esta matrícula.")
                        .build();
            }

            professorDao.salvar(professor);
            return Response.status(Response.Status.CREATED).entity(professor).build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("Erro ao criar professor: " + e.getMessage())
                    .build();
        }
    }

    @PUT
    @Path("/{id}")
    public Response atualizar(@PathParam("id") Long id, Professor professorAtualizado) {
        Professor professorExistente = professorDao.buscarPorId(id);
        if (professorExistente == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }

        professorExistente.setNome(professorAtualizado.getNome());
        professorExistente.setMatricula(professorAtualizado.getMatricula());
        professorExistente.setSenha(professorAtualizado.getSenha());
        professorExistente.setIdade(professorAtualizado.getIdade());

        Professor atualizado = professorDao.atualizar(professorExistente);
        return Response.ok(atualizado).build();
    }

    @DELETE
    @Path("/{id}")
    public Response deletar(@PathParam("id") Long id) {
        Professor professor = professorDao.buscarPorId(id);
        if (professor == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }

        professorDao.deletar(id);
        return Response.noContent().build();
    }

    @DELETE
    @Path("/limpar-tudo")
    public Response limparTudo() {
        List<Professor> lista = professorDao.listarTodos();
        for (Professor p : lista) {
            professorDao.deletar(p.getCodProfessor());
        }
        return Response.noContent().build();
    }

}
