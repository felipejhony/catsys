package br.eti.felipe.catsys.ep;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/professor")
public class ProfessorEp {

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public String sayHello() {

        return "Hello World do Professor!";
    }


}
