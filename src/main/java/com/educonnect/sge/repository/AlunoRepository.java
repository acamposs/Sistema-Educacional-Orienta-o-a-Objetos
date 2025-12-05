/*
-- -------------------< SISTEMA DE GESTÃO EDUCACIONAL > -----------------------
--
--                      REPOSITORY ALUNO
--
-- Data Criacao ...........: 03/12/2025
-- Autor(es) ..............: Amanda Alves Campos
-- RA ....................: 25616101-5
-- Curso .................: Superior de Tecnologia em Análise e Desenvolvimento de Sistemas
-- Disciplina ............: Imersão Profissional: Aplicando Orientação a Objetos
-- Módulo ................: 54-2025
--
-- PROJETO => Sistema de Gestão Educacional (SGE) - EduConnect
--         => Repository para gerenciamento de dados dos alunos em memória
--
-- Ultimas Alteracoes
-- 03/12/2025 => Criação do AlunoRepository para Fase 7. (arquitetura em camadas)
-- --------------------------------------------------------------------------
*/
package com.educonnect.sge.repository;

import com.educonnect.sge.model.Aluno;
import java.util.*;

/**
 * Repository para gerenciamento de dados dos alunos.
 * Implementa armazenamento em memória com operações CRUD.
 */
public class AlunoRepository implements BaseRepository<Aluno, String> {
    
    private final Map<String, Aluno> alunos;
    private long sequencia;
    
    public AlunoRepository() {
        this.alunos = new HashMap<>();
        this.sequencia = 1;
    }
    
    @Override
    public Aluno save(Aluno aluno) {
        if (aluno.getMatricula() == null || aluno.getMatricula().isEmpty()) {
            aluno.setMatricula(gerarMatricula());
        }
        alunos.put(aluno.getMatricula(), aluno);
        return aluno;
    }
    
    @Override
    public Optional<Aluno> findById(String matricula) {
        return Optional.ofNullable(alunos.get(matricula));
    }
    
    @Override
    public List<Aluno> findAll() {
        return new ArrayList<>(alunos.values());
    }
    
    @Override
    public Aluno update(Aluno aluno) {
        if (aluno.getMatricula() != null && alunos.containsKey(aluno.getMatricula())) {
            alunos.put(aluno.getMatricula(), aluno);
            return aluno;
        }
        throw new RuntimeException("Aluno não encontrado para atualização: " + aluno.getMatricula());
    }
    
    @Override
    public boolean deleteById(String matricula) {
        return alunos.remove(matricula) != null;
    }
    
    @Override
    public boolean existsById(String matricula) {
        return alunos.containsKey(matricula);
    }
    
    @Override
    public long count() {
        return alunos.size();
    }
    
    /**
     * Busca alunos por curso
     * @param curso Nome do curso
     * @return Lista de alunos do curso
     */
    public List<Aluno> findByCurso(String curso) {
        return alunos.values().stream()
                .filter(aluno -> curso.equals(aluno.getCurso()))
                .collect(ArrayList::new, ArrayList::add, ArrayList::addAll);
    }
    
    /**
     * Busca alunos por nome (busca parcial)
     * @param nome Nome ou parte do nome
     * @return Lista de alunos encontrados
     */
    public List<Aluno> findByNomeContaining(String nome) {
        return alunos.values().stream()
                .filter(aluno -> aluno.getNome().toLowerCase().contains(nome.toLowerCase()))
                .collect(ArrayList::new, ArrayList::add, ArrayList::addAll);
    }
    
    /**
     * Busca aluno por login
     * @param login Login do aluno
     * @return Optional do aluno encontrado
     */
    public Optional<Aluno> findByLogin(String login) {
        return alunos.values().stream()
                .filter(aluno -> login.equals(aluno.getLogin()))
                .findFirst();
    }
    
    /**
     * Gera matrícula sequencial
     * @return Nova matrícula
     */
    private String gerarMatricula() {
        return String.format("ALU%04d", sequencia++);
    }
}