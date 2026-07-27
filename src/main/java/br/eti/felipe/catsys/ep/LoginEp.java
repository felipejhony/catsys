package br.eti.felipe.catsys.ep;


import br.eti.felipe.catsys.dto.LoginDto;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/login")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class LoginEp {

    @POST
    public Response logar(LoginDto loginDto) {

        String matTeste = "12345";
        String sTeste = "senha12345";

        if (matTeste.equals(loginDto.getMatricula()) && sTeste.equals(loginDto.getSenha())) {
            return Response.ok("Login realizado com sucesso para a matrícula: " + loginDto.getMatricula()).build();
        } else {
            return Response.status(Response.Status.UNAUTHORIZED).entity("Matrícula ou senha inválidas").build();
        }
    }

}
