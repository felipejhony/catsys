package br.eti.felipe.catsys.domain;

import jakarta.persistence.*;

import java.util.Objects;

@Entity
@Table(name = "PROFESSOR")
public class Professor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long codProfessor;

    @Column(nullable = false)
    private String nome;

    @Column(unique = true, nullable = false)
    private String matricula;

    @Column(nullable = false)
    private String senha;

    @Column
    private String telefone;

    @Column
    private Integer status;

    private Integer idade;

    public Long getCodProfessor() {
        return codProfessor;
    }

    public void setCodProfessor(Long codProfessor) {
        this.codProfessor = codProfessor;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public Integer getIdade() {
        return idade;
    }

    public void setIdade(Integer idade) {
        this.idade = idade;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Professor professor = (Professor) o;
        return Objects.equals(codProfessor, professor.codProfessor) && Objects.equals(nome, professor.nome) && Objects.equals(matricula, professor.matricula) && Objects.equals(senha, professor.senha) && Objects.equals(telefone, professor.telefone) && Objects.equals(status, professor.status) && Objects.equals(idade, professor.idade);
    }

    @Override
    public int hashCode() {
        return Objects.hash(codProfessor, nome, matricula, senha, telefone, status, idade);
    }
}