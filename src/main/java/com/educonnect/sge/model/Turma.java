/*
-- -------------------< SISTEMA DE GESTÃO EDUCACIONAL > -----------------------
--
--                      CLASSE TURMA
--
-- Data Criacao ...........: 02/12/2025
-- Autor(es) ..............: Amanda Alves Campos
-- RA ....................: 25616101-5
-- Curso .................: Superior de Tecnologia em Análise e Desenvolvimento de Sistemas
-- Disciplina ............: Imersão Profissional: Aplicando Orientação a Objetos
-- Módulo ................: 54-2025
--
-- PROJETO => Sistema de Gestão Educacional (SGE) - EduConnect
--         => Classe para gerenciar turmas com associações entre professores, alunos e cursos
--
-- Ultimas Alteracoes
-- 02/12/2025 => Criação da classe Turma.
-- --------------------------------------------------------------------------
*/

package com.educonnect.sge.model;

import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.Map;
import java.util.Map;

public class Turma {
    
    // Atributos
    private String codigo;
    private Professor professor;
    private Curso curso;
    private List<Aluno> listaAlunos;
    private Map<Aluno, List<Avaliacao>> avaliacoesPorAluno;
    
    // Construtor padrão
    public Turma() {
        this.listaAlunos = new ArrayList<>();
        this.avaliacoesPorAluno = new HashMap<>();
    }
    
    // Construtor com parâmetros
    public Turma(String codigo, Professor professor, Curso curso) {
        this.codigo = codigo;
        this.professor = professor;
        this.curso = curso;
        this.listaAlunos = new ArrayList<>();
        this.avaliacoesPorAluno = new HashMap<>();
    }
    
    // Getters e Setters
    public String getCodigo() {
        return codigo;
    }
    
    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }
    
    public Professor getProfessor() {
        return professor;
    }
    
    public void setProfessor(Professor professor) {
        this.professor = professor;
    }
    
    public Curso getCurso() {
        return curso;
    }
    
    public void setCurso(Curso curso) {
        this.curso = curso;
    }
    
    public List<Aluno> getListaAlunos() {
        return listaAlunos;
    }
    
    // Métodos para gerenciar alunos
    public void adicionarAluno(Aluno aluno) {
        if (!listaAlunos.contains(aluno)) {
            listaAlunos.add(aluno);
            avaliacoesPorAluno.put(aluno, new ArrayList<>());
        }
    }
    
    public void removerAluno(Aluno aluno) {
        listaAlunos.remove(aluno);
        avaliacoesPorAluno.remove(aluno);
    }
    
    public int getQuantidadeAlunos() {
        return listaAlunos.size();
    }
    
    // Métodos para gerenciar avaliações
    public void adicionarAvaliacao(Aluno aluno, Avaliacao avaliacao) {
        if (listaAlunos.contains(aluno)) {
            avaliacoesPorAluno.get(aluno).add(avaliacao);
        }
    }
    
    public List<Avaliacao> getAvaliacoes(Aluno aluno) {
        return avaliacoesPorAluno.getOrDefault(aluno, new ArrayList<>());
    }
    
    public double calcularMediaAluno(Aluno aluno) {
        List<Avaliacao> avaliacoes = getAvaliacoes(aluno);
        if (avaliacoes.isEmpty()) {
            return 0.0;
        }
        double soma = 0.0;
        for (Avaliacao avaliacao : avaliacoes) {
            soma += avaliacao.getNota();
        }
        return soma / avaliacoes.size();
    }
    
    // Método para mostrar resumo da turma
    public String getResumo() {
        return String.format("Turma %s - Professor: %s - Curso: %s - Alunos: %d", 
                           codigo, 
                           professor != null ? professor.getNome() : "Não definido",
                           curso != null ? curso.getNome() : "Não definido",
                           getQuantidadeAlunos());
    }
    
    @Override
    public String toString() {
        return "Turma{codigo='" + codigo + "', professor=" + professor + ", curso=" + curso + ", quantidadeAlunos=" + getQuantidadeAlunos() + "}";
    }
}