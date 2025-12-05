/*
-- -------------------< SISTEMA DE GESTÃO EDUCACIONAL > -----------------------
--
--                      SERVICE ALUNO SIMPLIFICADO
--
-- Data Criacao ...........: 03/12/2025
-- Autor(es) ..............: Amanda Alves Campos
-- RA ....................: 25616101-5
-- Curso .................: Superior de Tecnologia em Análise e Desenvolvimento de Sistemas
-- Disciplina ............: Imersão Profissional: Aplicando Orientação a Objetos
-- Módulo ................: 54-2025
--
-- PROJETO => Sistema de Gestão Educacional (SGE) - EduConnect
--         => Service básico para regras de negócio dos alunos
--
-- Ultimas Alteracoes
-- 03/12/2025 => Service simplificado para Fase 7. (arquitetura em camadas)
-- --------------------------------------------------------------------------
*/
package com.educonnect.sge.service;

import com.educonnect.sge.model.Aluno;
import com.educonnect.sge.repository.AlunoRepository;
import java.util.List;
import java.util.Optional;

/**
 * Service com regras de negócio básicas para alunos.
 * Camada intermediária entre UI e Repository.
 */
public class AlunoService {
    
    private final AlunoRepository repository;
    
    public AlunoService(AlunoRepository repository) {
        this.repository = repository;
    }
    
    /**
     * Cadastra aluno com validação básica
     */
    public Aluno cadastrarAluno(Aluno aluno) {
        // Regra de negócio: validar dados obrigatórios
        if (aluno.getNome() == null || aluno.getNome().trim().isEmpty()) {
            throw new RuntimeException("Nome é obrigatório");
        }
        
        if (aluno.getCurso() == null || aluno.getCurso().trim().isEmpty()) {
            throw new RuntimeException("Curso é obrigatório");
        }
        
        // Delegar para o repository
        return repository.save(aluno);
    }
    
    /**
     * Lista todos os alunos
     */
    public List<Aluno> listarTodos() {
        return repository.findAll();
    }
    
    /**
     * Busca aluno por matrícula
     */
    public Optional<Aluno> buscarPorMatricula(String matricula) {
        return repository.findById(matricula);
    }
    
    /**
     * Conta total de alunos
     */
    public long contarAlunos() {
        return repository.count();
    }
}