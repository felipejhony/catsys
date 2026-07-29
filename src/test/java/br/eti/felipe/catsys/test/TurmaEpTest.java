package br.eti.felipe.catsys.test;

import br.eti.felipe.catsys.dao.AlunoDao;
import br.eti.felipe.catsys.dao.Dao;
import br.eti.felipe.catsys.dao.ProfessorDao;
import br.eti.felipe.catsys.dao.TurmaDao;
import br.eti.felipe.catsys.domain.Aluno;
import br.eti.felipe.catsys.domain.Professor;
import br.eti.felipe.catsys.domain.Turma;
import br.eti.felipe.catsys.dto.TurmaDto;
import br.eti.felipe.catsys.ep.AlunoEp;
import br.eti.felipe.catsys.ep.ProfessorEp;
import br.eti.felipe.catsys.ep.TurmaEp;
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

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(ArquillianExtension.class)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class TurmaEpTest {

    @Deployment
    public static WebArchive createDeployment() {
        return ShrinkWrap.create(WebArchive.class, "catsys-turma-test.war")
                .addClasses(Turma.class, Aluno.class, Dao.class, TurmaDao.class, AlunoDao.class, TurmaEp.class,
                        AlunoEp.class, Professor.class, ProfessorDao.class, ProfessorEp.class, TurmaDto.class)
                .addAsResource("META-INF/persistence.xml", "META-INF/persistence.xml")
                .addAsWebInfResource(EmptyAsset.INSTANCE, "beans.xml");
    }

    @Inject
    private TurmaEp turmaEp;

    @Inject
    private AlunoEp alunoEp;

    @Inject
    private ProfessorEp professorEp;

    @Test
    @Order(1)
    public void testCriarTurma() {

        Professor novo = new Professor();
        novo.setNome("Ana Catequista");
        novo.setMatricula("MAT-999");
        novo.setSenha("123456");
        novo.setIdade(25);

        Response respProf = professorEp.criar(novo);
        Professor profCriado = (Professor) respProf.getEntity();

        Aluno aluno = new Aluno();
        aluno.setNome("Aluno Teste Turma");
        aluno.setMatricula("MAT-TURMA-01");

        Response respAluno = alunoEp.criar(aluno);
        Aluno alunoCriado = (Aluno) respAluno.getEntity();

        List<Aluno> list = new ArrayList<>();
        list.add(alunoCriado);

        Turma nova = new Turma();
        nova.setNome("Turma de Catequese 2026");
        nova.setCodProfessor(profCriado.getCodProfessor());

        TurmaDto requestDto = new TurmaDto();
        requestDto.setTurma(nova);
        requestDto.setAlunos(list);

        Response response = turmaEp.criar(requestDto);

        assertEquals(Response.Status.CREATED.getStatusCode(), response.getStatus(), "Deveria retornar 201 Created");

        Turma criada = (Turma) response.getEntity();
        assertNotNull(criada.getCodTurma(), "O ID da turma não deveria ser nulo");
        assertEquals("Turma de Catequese 2026", criada.getNome());
    }

    @Test
    @Order(2)
    public void testBuscarAlunosPorTurma() {
        List<Turma> turmas = turmaEp.listar();
        Turma turma = turmas.get(0);

        Response response = alunoEp.buscarPorTurma(turma.getCodTurma());
        assertEquals(Response.Status.OK.getStatusCode(), response.getStatus());

        @SuppressWarnings("unchecked")
        List<Aluno> alunosDaTurma = (List<Aluno>) response.getEntity();
        assertNotNull(alunosDaTurma);
        assertFalse(alunosDaTurma.isEmpty(), "A turma deveria conter o aluno vinculado");
        assertEquals("Aluno Teste Turma", alunosDaTurma.get(0).getNome());
    }

    @Test
    @Order(3)
    public void testAtualizarTurmaComAlunos() {
        Aluno aluno = new Aluno();
        aluno.setNome("Aluno Teste Turma 2");
        aluno.setMatricula("MAT-TURMA-02");
        Response respAluno = alunoEp.criar(aluno);

        assertEquals(Response.Status.CREATED.getStatusCode(), respAluno.getStatus());
        Aluno alunoCriado = (Aluno) respAluno.getEntity();

        List<Turma> turmas = turmaEp.listar();
        assertFalse(turmas.isEmpty());
        Turma turma = turmas.get(0);

        TurmaDto requestDto = new TurmaDto();
        requestDto.setTurma(turma);
        requestDto.setAlunos(List.of(alunoCriado));

        Response response = turmaEp.atualizar(turma.getCodTurma(), requestDto);

        assertEquals(Response.Status.OK.getStatusCode(), response.getStatus());
    }

    @Test
    @Order(4)
    public void testBuscarAlunosPorTurma2() {
        List<Turma> turmas = turmaEp.listar();
        Turma turma = turmas.get(0);

        Response response = alunoEp.buscarPorTurma(turma.getCodTurma());
        assertEquals(Response.Status.OK.getStatusCode(), response.getStatus());

        @SuppressWarnings("unchecked")
        List<Aluno> alunosDaTurma = (List<Aluno>) response.getEntity();
        assertNotNull(alunosDaTurma);
        assertFalse(alunosDaTurma.isEmpty(), "A turma deveria conter o aluno vinculado");
        assertEquals("Aluno Teste Turma 2", alunosDaTurma.get(0).getNome());
    }

    @Test
    @Order(5)
    public void testDeletarTurma() {
        List<Turma> turmas = turmaEp.listar();
        Turma turma = turmas.get(0);

        Response response = turmaEp.deletar(turma.getCodTurma());
        assertEquals(Response.Status.NO_CONTENT.getStatusCode(), response.getStatus(), "Deveria retornar 204 No Content");
    }
}
