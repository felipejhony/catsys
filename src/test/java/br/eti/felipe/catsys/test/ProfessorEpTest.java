package br.eti.felipe.catsys.test;

import br.eti.felipe.catsys.ep.ProfessorEp;
import jakarta.ws.rs.client.Client;
import jakarta.ws.rs.client.ClientBuilder;
import jakarta.ws.rs.core.Response;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ProfessorEpTest {

    @Test
    public void testLogicaDeNegocio() {
        ProfessorEp ep = new ProfessorEp();
        String resultado = ep.sayHello();
        assertEquals("Hello World do Professor!", resultado);
    }

    private Client client;
    private static final String TARGET_URL = "http://localhost:8080/catsys/eps/professor";

    @BeforeEach
    public void setUp() {
        client = ClientBuilder.newClient();
    }

    @AfterEach
    public void tearDown() {
        if (client != null) {
            client.close();
        }
    }

    @Test
    public void testSayHello() {
        // Faz a requisição GET para o endpoint rodando no WildFly
        Response response = client.target(TARGET_URL).request().get();

        // Valida se o status HTTP retornado é 200 (OK)
        assertEquals(200, response.getStatus(), "O status HTTP deve ser 200");

        // Valida se o corpo da resposta é exatamente a string esperada
        String entity = response.readEntity(String.class);
        assertEquals("Hello World do Professor!", entity);
    }

}
