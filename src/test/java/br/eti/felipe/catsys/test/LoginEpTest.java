package br.eti.felipe.catsys.test;

import br.eti.felipe.catsys.dto.LoginDto;
import jakarta.ws.rs.client.Client;
import jakarta.ws.rs.client.ClientBuilder;
import jakarta.ws.rs.client.Entity;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class LoginEpTest {

//    private Client client;
//    private static final String TARGET_URL = "http://localhost:8080/catsys/eps/login";
//
//    @BeforeEach
//    public void setUp() {
//        client = ClientBuilder.newClient();
//    }
//
//    @AfterEach
//    public void tearDown() {
//        if (client != null) {
//            client.close();
//        }
//    }
//
//    @Test
//    public void testLoginSucesso() {
//        LoginDto login = new LoginDto();
//        login.setMatricula("12345");
//        login.setSenha("senha12345");
//
//        Response response = client.target(TARGET_URL)
//                .request(MediaType.APPLICATION_JSON)
//                .post(Entity.entity(login, MediaType.APPLICATION_JSON));
//
//        assertEquals(200, response.getStatus());
//    }
}
