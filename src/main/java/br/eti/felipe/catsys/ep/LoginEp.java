package br.eti.felipe.catsys.ep;


import br.eti.felipe.catsys.dao.ProfessorDao;
import br.eti.felipe.catsys.domain.Professor;
import br.eti.felipe.catsys.dto.LoginDto;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.Objects;

@Path("/login")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class LoginEp {

    @Inject
    ProfessorDao professorDao;

    @POST
    public Response logar(LoginDto loginDto) {

        Professor p = professorDao.buscarPorMatricula(loginDto.getMatricula());

        if(p == null)
            return Response.status(Response.Status.UNAUTHORIZED).entity("Matrícula ou senha inválidas").build();

        if (Objects.equals(p.getSenha(), loginDto.getSenha())) {
            return Response.ok("Login realizado com sucesso para a matrícula: " + loginDto.getMatricula()).build();
        } else {
            return Response.status(Response.Status.UNAUTHORIZED).entity("Matrícula ou senha inválidas").build();
        }
    }

}
