/*
-- -------------------< SISTEMA DE GESTÃO EDUCACIONAL > -----------------------
--
--                      MAIN CLASS
--
-- Data Criacao ...........: 03/12/2025
-- Autor(es) ..............: Amanda Alves Campos
-- RA ....................: 25616101-5
-- Curso .................: Superior de Tecnologia em Análise e Desenvolvimento de Sistemas
-- Disciplina ............: Imersão Profissional: Aplicando Orientação a Objetos
-- Módulo ................: 54-2025
--
-- PROJETO => Sistema de Gestão Educacional (SGE) - EduConnect
--         => Demonstração da arquitetura em camadas conforme especificado
--
-- Ultimas Alteracoes
-- 02/12/2025 => Criação da classe Main para teste das entidades básicas.
-- 02/12/2025 => Atualização para Fase 1 - classes básicas e testes iniciais. (classes e objetos)
-- 02/12/2025 => Atualização para Fase 2 - implementação de uma nova classe (turma) e associações. (associações e relacionamentos)
-- 03/12/2025 => Atualização para Fase 3 - criação de uma nova classe (avaliação) e métodos para gerenciar avaliações. (encapsulamento)
-- 03/12/2025 => Atualização para Fase 4 - implementação de diferença de cursos (herança e polimorfismo).
-- 03/12/2025 => Atualização para Fase 5 - sistema de autenticação e perfis de usuário (interfaces e abstração).
-- 03/12/2025 => Atualização para Fase 6 - relatórios e estatísticas (polimorfismo e laços).
-- 05/12/2025 => Implementação da arquitetura em camadas para Fase 7.
-- 05/12/2025 => FASE FINAL - Sistema consolidado com menu interativo completo.
-- --------------------------------------------------------------------------
*/
package com.educonnect.sge;

import com.educonnect.sge.model.*;
import com.educonnect.sge.repository.*;
import com.educonnect.sge.service.*;
import com.educonnect.sge.ui.*;

public class Main {
    
    public static void main(String[] args) {
        
        System.out.println("=".repeat(60));
        System.out.println("            SISTEMA DE GESTAO EDUCACIONAL - SGE");
        System.out.println("                       EduConnect");
        System.out.println("=".repeat(60));
        
        // 1. CAMADA REPOSITORY (armazenamento temporário em listas)
        System.out.println("REPOSITORY: Inicializando armazenamento temporario...");
        AlunoRepository alunoRepo = new AlunoRepository();
        ProfessorRepository professorRepo = new ProfessorRepository();
        CursoRepository cursoRepo = new CursoRepository();
        TurmaRepository turmaRepo = new TurmaRepository();
        
        // 2. CAMADA SERVICE (regras de negócio)
        System.out.println("SERVICE: Inicializando regras de negocio...");
        AlunoService alunoService = new AlunoService(alunoRepo);
        RelatorioService relatorioService = new RelatorioService(alunoRepo, professorRepo, cursoRepo);
        
        // 3. DADOS DE EXEMPLO
        System.out.println("MODEL: Criando entidades de exemplo...");
        carregarDados(alunoService, professorRepo, cursoRepo);
        
        // 4. CAMADA UI (menu principal consolidado)
        System.out.println("UI: Iniciando sistema consolidado...");
        System.out.println();
        
        MenuPrincipal menu = new MenuPrincipal(alunoRepo, professorRepo, cursoRepo, turmaRepo, alunoService, relatorioService);
        menu.iniciar();
    }
    
    private static void carregarDados(AlunoService alunoService, 
                                     ProfessorRepository profRepo, 
                                     CursoRepository cursoRepo) {
        
        // Alunos
        Aluno aluno1 = new Aluno("João Silva", "joao", "123", "ALU001", "ADS");
        Aluno aluno2 = new Aluno("Maria Santos", "maria", "456", "ALU002", "Engenharia");
        alunoService.cadastrarAluno(aluno1);
        alunoService.cadastrarAluno(aluno2);
        
        // Professores  
        Professor prof1 = new Professor("Dr. Carlos", "carlos", "prof123", "Programação", "PROF001");
        profRepo.save(prof1);
        
        // Cursos
        Curso curso1 = new Curso("Análise e Desenvolvimento de Sistemas", "ADS001", 2400);
        cursoRepo.save(curso1);
        
        System.out.println("Dados carregados nas camadas");
    }
}
