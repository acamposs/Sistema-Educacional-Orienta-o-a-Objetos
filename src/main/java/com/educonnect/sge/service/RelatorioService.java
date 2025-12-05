/*
-- -------------------< SISTEMA DE GESTÃO EDUCACIONAL > -----------------------
--
--                      SERVICE RELATÓRIOS SIMPLIFICADO
--
-- Data Criacao ...........: 03/12/2025
-- Autor(es) ..............: Amanda Alves Campos
-- RA ....................: 25616101-5
-- Curso .................: Superior de Tecnologia em Análise e Desenvolvimento de Sistemas
-- Disciplina ............: Imersão Profissional: Aplicando Orientação a Objetos
-- Módulo ................: 54-2025
--
-- PROJETO => Sistema de Gestão Educacional (SGE) - EduConnect
--         => Service básico para geração de relatórios
--
-- Ultimas Alteracoes
-- 03/12/2025 => Service simplificado para Fase 7. (arquitetura em camadas)
-- --------------------------------------------------------------------------
*/
package com.educonnect.sge.service;

import com.educonnect.sge.model.*;
import com.educonnect.sge.repository.*;
import java.util.List;

/**
 * Service básico para geração de relatórios.
 * Demonstra polimorfismo na camada de serviço.
 */
public class RelatorioService {
    
    private final AlunoRepository alunoRepo;
    private final ProfessorRepository professorRepo;
    private final CursoRepository cursoRepo;
    
    public RelatorioService(AlunoRepository alunoRepo, 
                          ProfessorRepository professorRepo,
                          CursoRepository cursoRepo) {
        this.alunoRepo = alunoRepo;
        this.professorRepo = professorRepo;
        this.cursoRepo = cursoRepo;
    }
    
    /**
     * Gera relatório demonstrando polimorfismo
     */
    public String gerarRelatorioPolimorfismo() {
        StringBuilder relatorio = new StringBuilder();
        
        relatorio.append("=== RELATÓRIO POLIMÓRFICO ===\n");
        relatorio.append("Demonstrando polimorfismo com interface Relatorio:\n\n");
        
        // Polimorfismo: mesmo método gerarRelatorio() para diferentes tipos
        List<Aluno> alunos = alunoRepo.findAll();
        for (Aluno aluno : alunos) {
            relatorio.append("ALUNO:\n");
            relatorio.append(aluno.gerarRelatorio()).append("\n\n");
        }
        
        List<Professor> professores = professorRepo.findAll();
        for (Professor professor : professores) {
            relatorio.append("PROFESSOR:\n");
            relatorio.append(professor.gerarRelatorio()).append("\n\n");
        }
        
        List<Curso> cursos = cursoRepo.findAll();
        for (Curso curso : cursos) {
            relatorio.append("CURSO:\n");
            relatorio.append(curso.gerarRelatorio()).append("\n\n");
        }
        
        return relatorio.toString();
    }
    
    /**
     * Gera estatísticas básicas
     */
    public String gerarEstatisticas() {
        StringBuilder stats = new StringBuilder();
        
        stats.append("=== ESTATÍSTICAS DO SISTEMA ===\n");
        stats.append("Alunos: ").append(alunoRepo.count()).append("\n");
        stats.append("Professores: ").append(professorRepo.count()).append("\n");
        stats.append("Cursos: ").append(cursoRepo.count()).append("\n");
        
        return stats.toString();
    }
}