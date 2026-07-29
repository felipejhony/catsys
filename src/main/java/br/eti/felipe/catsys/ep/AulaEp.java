package br.eti.felipe.catsys.ep;

import br.eti.felipe.catsys.dao.AlunoDao;
import br.eti.felipe.catsys.dao.AulaDao;
import br.eti.felipe.catsys.dao.PresencaDao;
import br.eti.felipe.catsys.domain.*;
import br.eti.felipe.catsys.dto.AulaDto;
import br.eti.felipe.catsys.dto.TurmaDto;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.ArrayList;
import java.util.List;

@Path("/aula")
@Produces(MediaType.APPLICATION_JSON)
public class AulaEp {

    @Inject
    private AulaDao aulaDao;

    @Inject
    private PresencaDao presencaDao;

    @GET
    public List<Aula> listar() {

        List<Aula> list = aulaDao.listarTodos();

        return list;
    }

    @GET
    @Path("/{id}")
    public Response buscarPorId(@PathParam("id") Long id) {
        Aula aula = aulaDao.buscarPorId(id);
        if (aula == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(aula).build();
    }

    @POST
    public Response criar(AulaDto aulaDto) {
        try {
            Aula aula = aulaDto.getAula();
            Aula aulaExistente = aulaDao.buscarPorData(aula.getCodTurma(), aula.getDataAula());
            if (aulaExistente != null) {
                return Response.status(Response.Status.CONFLICT)
                        .entity("Já existe uma aula cadastrada com esta data.")
                        .build();
            }

            aulaDao.salvar(aula);

            salvaPresencas(aulaDto.getPresencas(), aulaDto.getAula());

            return Response.status(Response.Status.CREATED).entity(aula).build();
        } catch (Exception e) {
            e.printStackTrace();
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("Erro ao criar aula: " + e.getMessage())
                    .build();
        }
    }

    @PUT
    @Path("/{id}")
    public Response atualizar(@PathParam("id") Long id, AulaDto aulaDto) {
        Aula aulaExistente = aulaDao.buscarPorId(id);
        if (aulaExistente == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }

        Aula aula = aulaDto.getAula();
        aulaExistente.setDataAula(aula.getDataAula());

        Aula aulaAtualizado = aulaDao.atualizar(aulaExistente);
        salvaPresencas(aulaDto.getPresencas(), aulaDto.getAula());

        return Response.ok(aulaAtualizado).build();
    }

    private void salvaPresencas(List<Presenca> presencas, Aula aula) {

        if (presencas == null) {
            presencas = List.of();
        } else {
            presencaDao.deletaPresencas(aula.getCodAula());
        }

        for (Presenca p : presencas) {
            p.getId().setCodAula(aula.getCodAula());
            presencaDao.salvar(p);
        }
    }

    @DELETE
    @Path("/{id}")
    public Response deletar(@PathParam("id") Long id) {

        Aula aula = aulaDao.buscarPorId(id);

        if (aula == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }

        List<Presenca> presencas = presencaDao.buscaPorAula(id);

        salvaPresencas(presencas, aula);

        aulaDao.deletar(id);
        return Response.noContent().build();
    }

}
