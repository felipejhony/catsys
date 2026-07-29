package br.eti.felipe.catsys.ep;

import br.eti.felipe.catsys.dao.AulaDao;
import br.eti.felipe.catsys.dao.PresencaDao;
import br.eti.felipe.catsys.domain.Aula;
import br.eti.felipe.catsys.domain.Presenca;
import br.eti.felipe.catsys.dto.AulaDto;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.List;

@Path("/presenca")
@Produces(MediaType.APPLICATION_JSON)
public class PresencaEp {

    @Inject
    private PresencaDao presencaDao;

    @GET
    @Path("/{codAula}")
    public List<Presenca> listar(@PathParam("codAula") Long codAula) {

        List<Presenca> list = presencaDao.buscaPorAula(codAula);

        return list;
    }

}
