package br.eti.felipe.catsys.test;

import br.eti.felipe.catsys.dao.AlunoDao;
import br.eti.felipe.catsys.dao.Dao;
import br.eti.felipe.catsys.domain.Aluno;
import br.eti.felipe.catsys.ep.AlunoEp;
import jakarta.inject.Inject;
import jakarta.ws.rs.core.Response;
import org.jboss.arquillian.container.test.api.Deployment;
import org.jboss.arquillian.junit5.ArquillianExtension;
import org.jboss.shrinkwrap.api.ShrinkWrap;
import org.jboss.shrinkwrap.api.asset.EmptyAsset;
import org.jboss.shrinkwrap.api.spec.WebArchive;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.junit.jupiter.api.extension.ExtendWith;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@ExtendWith(ArquillianExtension.class)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class AlunoEpTest {

    @Deployment
    public static WebArchive createDeployment() {
        return ShrinkWrap.create(WebArchive.class, "catsys-aluno-test.war")
                .addClasses(Aluno.class, Dao.class, AlunoDao.class, AlunoEp.class)
                .addAsResource("META-INF/persistence.xml", "META-INF/persistence.xml")
                .addAsWebInfResource(EmptyAsset.INSTANCE, "beans.xml");
    }

    @Inject
    private AlunoEp alunoEp;

    @Test
    @Order(1)
    public void testCriarAluno() {
        Aluno novo = new Aluno();
        novo.setNome("Carlos Aluno");
        novo.setMatricula("ALU-123");

        Response response = alunoEp.criar(novo);

        assertEquals(Response.Status.CREATED.getStatusCode(), response.getStatus(), "Deveria retornar 201 Created");

        Aluno criado = (Aluno) response.getEntity();
        assertNotNull(criado.getCodAluno(), "O ID gerado não deveria ser nulo");
        assertEquals("Carlos Aluno", criado.getNome());
    }

    @Test
    @Order(2)
    public void testListarAlunosVazioOuInicial() {
        List<Aluno> alunos = alunoEp.listar();
        assertNotNull(alunos, "A lista não deveria ser nula");
    }

    @Test
    @Order(3)
    public void testCriarAlunoComMatriculaDuplicada() {
        Aluno duplicado = new Aluno();
        duplicado.setNome("Outro Aluno");
        duplicado.setMatricula("ALU-123"); // Mesma matrícula

        Response response = alunoEp.criar(duplicado);

        assertEquals(Response.Status.CONFLICT.getStatusCode(), response.getStatus(), "Deveria retornar 409 Conflict");
    }

    @Test
    @Order(4)
    public void testBuscarPorMatricula() {
        Response response = alunoEp.buscarPorMatricula("ALU-123");

        assertEquals(Response.Status.OK.getStatusCode(), response.getStatus());

        Aluno aluno = (Aluno) response.getEntity();
        assertNotNull(aluno);
        assertEquals("ALU-123", aluno.getMatricula());
        assertEquals("Carlos Aluno", aluno.getNome());
    }

    @Test
    @Order(5)
    public void testAtualizarAluno() {
        Response buscaResp = alunoEp.buscarPorMatricula("ALU-123");

        if (buscaResp.getStatus() == 200) {
            Aluno carlos = (Aluno) buscaResp.getEntity();

            carlos.setNome("Carlos Aluno Atualizado");

            Response updateResp = alunoEp.atualizar(carlos.getCodAluno(), carlos);

            assertEquals(Response.Status.OK.getStatusCode(), updateResp.getStatus());

            Aluno atualizado = (Aluno) updateResp.getEntity();
            assertEquals("Carlos Aluno Atualizado", atualizado.getNome());
        }
    }

    @Test
    @Order(6)
    public void testDeletarAluno() {
        Response buscaResp = alunoEp.buscarPorMatricula("ALU-123");

        if (buscaResp.getStatus() == 200) {
            Aluno carlos = (Aluno) buscaResp.getEntity();

            Response deleteResp = alunoEp.deletar(carlos.getCodAluno());

            assertEquals(Response.Status.NO_CONTENT.getStatusCode(), deleteResp.getStatus(), "Deveria retornar 204 No Content");
        }
    }
}
