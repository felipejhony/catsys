package br.eti.felipe.catsys.test;

import br.eti.felipe.catsys.dao.Dao;
import br.eti.felipe.catsys.dao.ProfessorDao;
import br.eti.felipe.catsys.domain.Professor;
import br.eti.felipe.catsys.ep.ProfessorEp;
import jakarta.inject.Inject;
import jakarta.ws.rs.core.Response;
import org.jboss.arquillian.container.test.api.Deployment;
import org.jboss.arquillian.junit5.ArquillianExtension;
import org.jboss.shrinkwrap.api.ShrinkWrap;
import org.jboss.shrinkwrap.api.asset.EmptyAsset;
import org.jboss.shrinkwrap.api.spec.WebArchive;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(ArquillianExtension.class)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class ProfessorEpTest {

    @Deployment
    public static WebArchive createDeployment() {
        return ShrinkWrap.create(WebArchive.class, "catsys-test.war")
                .addClasses(Professor.class, Dao.class, ProfessorDao.class, ProfessorEp.class)
                .addAsResource("META-INF/persistence.xml", "META-INF/persistence.xml")
                .addAsWebInfResource(EmptyAsset.INSTANCE, "beans.xml");
    }

    @Inject
    private ProfessorEp professorEp;



    @Test
    @Order(1)
    public void testCriarProfessor() {
        Professor novo = new Professor();
        novo.setNome("Ana Catequista");
        novo.setMatricula("MAT-999");
        novo.setSenha("123456");
        novo.setIdade(25);

        Response response = professorEp.criar(novo);

        assertEquals(Response.Status.CREATED.getStatusCode(), response.getStatus(), "Deveria retornar 201 Created");

        Professor criado = (Professor) response.getEntity();
        assertNotNull(criado.getCodProfessor(), "O ID gerado não deveria ser nulo");
        assertEquals("Ana Catequista", criado.getNome());
    }

    @Test
    @Order(2)
    public void testListarProfessores() {
        List<Professor> professores = professorEp.listar();

        assertNotNull(professores, "A lista não deveria ser nula");
    }

    @Test
    @Order(3)
    public void testCriarProfessorComMatriculaDuplicada() {
        Professor duplicado = new Professor();
        duplicado.setNome("Outro Professor");
        duplicado.setMatricula("MAT-999"); // Mesma matrícula
        duplicado.setSenha("abcdef");
        duplicado.setIdade(40);

        Response response = professorEp.criar(duplicado);

        assertEquals(Response.Status.CONFLICT.getStatusCode(), response.getStatus(), "Deveria retornar 409 Conflict");
    }

    @Test
    @Order(4)
    public void testBuscarPorMatricula() {
        Response response = professorEp.buscarPorMatricula("MAT-999");

        assertEquals(Response.Status.OK.getStatusCode(), response.getStatus());

        Professor professor = (Professor) response.getEntity();
        assertNotNull(professor);
        assertEquals("MAT-999", professor.getMatricula());
        assertEquals("Ana Catequista", professor.getNome());
    }

    @Test
    @Order(5)
    public void testAtualizarProfessor() {
        Response buscaResp = professorEp.buscarPorMatricula("MAT-999");

        if (buscaResp.getStatus() == 200) {
            Professor ana = (Professor) buscaResp.getEntity();

            ana.setNome("Ana Paula Atualizada");
            ana.setIdade(26);

            Response updateResp = professorEp.atualizar(ana.getCodProfessor(), ana);

            assertEquals(Response.Status.OK.getStatusCode(), updateResp.getStatus());

            Professor atualizado = (Professor) updateResp.getEntity();
            assertEquals("Ana Paula Atualizada", atualizado.getNome());
            assertEquals(26, atualizado.getIdade());
        }
    }

    @Test
    @Order(6)
    public void testDeletarProfessor() {
        Response buscaResp = professorEp.buscarPorMatricula("MAT-999");

        if (buscaResp.getStatus() == 200) {
            Professor ana = (Professor) buscaResp.getEntity();

            Response deleteResp = professorEp.deletar(ana.getCodProfessor());

            assertEquals(Response.Status.NO_CONTENT.getStatusCode(), deleteResp.getStatus(), "Deveria retornar 204 No Content");
        }
    }

}
