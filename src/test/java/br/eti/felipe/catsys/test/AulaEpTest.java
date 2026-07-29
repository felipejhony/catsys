package br.eti.felipe.catsys.test;

import br.eti.felipe.catsys.dao.*;
import br.eti.felipe.catsys.domain.*;
import br.eti.felipe.catsys.dto.AulaDto;
import br.eti.felipe.catsys.dto.TurmaDto;
import br.eti.felipe.catsys.ep.*;
import jakarta.inject.Inject;
import jakarta.ws.rs.core.Response;
import org.jboss.arquillian.container.test.api.Deployment;
import org.jboss.arquillian.junit5.ArquillianExtension;
import org.jboss.shrinkwrap.api.ShrinkWrap;
import org.jboss.shrinkwrap.api.asset.EmptyAsset;
import org.jboss.shrinkwrap.api.spec.WebArchive;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;


@ExtendWith(ArquillianExtension.class)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class AulaEpTest {
    @Deployment
    public static WebArchive createDeployment() {
        return ShrinkWrap.create(WebArchive.class, "catsys-aula-test.war")
                .addClasses(
                        // Domains
                        Professor.class, Aluno.class, Turma.class, Aula.class, Presenca.class, PresencaId.class,
                        // DTOs
                        TurmaDto.class, AulaDto.class,
                        // DAOs
                        Dao.class, ProfessorDao.class, AlunoDao.class, TurmaDao.class, AulaDao.class, PresencaDao.class,
                        // Endpoints
                        ProfessorEp.class, AlunoEp.class, TurmaEp.class, AulaEp.class, PresencaEp.class
                )
                .addAsResource("META-INF/persistence.xml", "META-INF/persistence.xml")
                .addAsWebInfResource(EmptyAsset.INSTANCE, "beans.xml");
    }

    @Inject
    private ProfessorEp professorEp;

    @Inject
    private AlunoEp alunoEp;

    @Inject
    private TurmaEp turmaEp;

    @Inject
    private AulaEp aulaEp;

    @Inject
    private PresencaEp presencaEp;

    private static Long turmaIdCompartilhada;
    private static Long alunoIdCompartilhado;

    @Test
    @Order(1)
    public void testSetupCenarioBase() {
        Professor prof = new Professor();
        prof.setNome("Prof. Aula Teste");
        prof.setMatricula("MAT-PROF-AULA");
        prof.setSenha("1234");
        prof.setIdade(30);
        Response respProf = professorEp.criar(prof);
        assertEquals(Response.Status.CREATED.getStatusCode(), respProf.getStatus());
        Professor profCriado = (Professor) respProf.getEntity();

        Aluno aluno = new Aluno();
        aluno.setNome("Aluno Presenca Teste");
        aluno.setMatricula("MAT-ALUNO-AULA");
        Response respAluno = alunoEp.criar(aluno);
        assertEquals(Response.Status.CREATED.getStatusCode(), respAluno.getStatus());
        Aluno alunoCriado = (Aluno) respAluno.getEntity();
        alunoIdCompartilhado = alunoCriado.getCodAluno();

        Turma turma = new Turma();
        turma.setNome("Turma de Aula 2026");
        turma.setCodProfessor(profCriado.getCodProfessor());

        TurmaDto turmaDto = new TurmaDto();
        turmaDto.setTurma(turma);
        turmaDto.setAlunos(List.of(alunoCriado));

        Response respTurma = turmaEp.criar(turmaDto);
        assertEquals(Response.Status.CREATED.getStatusCode(), respTurma.getStatus());
        Turma turmaCriada = (Turma) respTurma.getEntity();
        turmaIdCompartilhada = turmaCriada.getCodTurma();

        assertNotNull(turmaIdCompartilhada);
    }

    @Test
    @Order(2)
    public void testCriarAulaComPresenca() {
        assertNotNull(turmaIdCompartilhada, "A turma precisa existir");
        assertNotNull(alunoIdCompartilhado, "O aluno precisa existir");

        Aula aula = new Aula();
        aula.setDataAula(LocalDate.of(2026, 6, 10));
        aula.setCodTurma(turmaIdCompartilhada);

        PresencaId pId = new PresencaId(null, alunoIdCompartilhado);
        Presenca presenca = new Presenca();
        presenca.setId(pId);
        presenca.setPresente(true);

        AulaDto aulaDto = new AulaDto();
        aulaDto.setAula(aula);
        aulaDto.setPresencas(List.of(presenca));

        Response response = aulaEp.criar(aulaDto);
        assertEquals(Response.Status.CREATED.getStatusCode(), response.getStatus(), "Deveria retornar 201 Created");

        Aula criada = (Aula) response.getEntity();
        assertNotNull(criada.getCodAula(), "O ID da aula não deve ser nulo");
    }

    @Test
    @Order(3)
    public void testBuscarPresencasPorAulaEndpoint() {
        List<Aula> aulas = aulaEp.listar();
        assertFalse(aulas.isEmpty());
        Aula aula = aulas.get(0);

        List<Presenca> presencas = presencaEp.listar(aula.getCodAula());

        assertNotNull(presencas);
        assertFalse(presencas.isEmpty(), "A aula deveria possuir registros de presença");
        assertTrue(presencas.get(0).getPresente(), "O aluno deveria estar marcado como presente");
    }

    @Test
    @Order(4)
    public void testDeletarAula() {
        List<Aula> aulas = aulaEp.listar();
        assertFalse(aulas.isEmpty());
        Aula aula = aulas.get(0);

        Response response = aulaEp.deletar(aula.getCodAula());
        assertEquals(Response.Status.NO_CONTENT.getStatusCode(), response.getStatus(), "Deveria retornar 204 No Content");
    }
}
