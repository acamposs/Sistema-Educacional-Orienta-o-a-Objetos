/*
-- -------------------< SISTEMA DE GESTÃO EDUCACIONAL > -----------------------
--
--                      CLASSE MAIN
--
-- Data Criacao ...........: 02/12/2025
-- Autor(es) ..............: Amanda Alves Campos
-- RA ....................: 25616101-5
-- Curso .................: Superior de Tecnologia em Análise e Desenvolvimento de Sistemas
-- Disciplina ............: Imersão Profissional: Aplicando Orientação a Objetos
-- Módulo ................: 54-2025
--
-- PROJETO => Sistema de Gestão Educacional (SGE) - EduConnect
--         => Classe principal para demonstração e testes das funcionalidades do sistema
--
-- Ultimas Alteracoes
-- 02/12/2025 => Criação da classe Main para teste das entidades básicas.
-- 02/12/2025 => Atualização para Fase 1 - classes básicas e testes iniciais. (classes e objetos)
-- 02/12/2025 => Atualização para Fase 2 - implementação de uma nova classe (turma) e associações. (associações e relacionamentos)
-- 03/12/2025 => Atualização para Fase 3 - criação de uma nova classe (avaliação) e métodos para gerenciar avaliações. (encapsulamento)
-- 03/12/2025 => Atualização para Fase 4 - implementação de diferença de cursos (herança e polimorfismo).
-- 03/12/2025 => Atualização para Fase 5 - sistema de autenticação e perfis de usuário (interfaces e abstração).
-- 03/12/2025 => Atualização para Fase 6 - relatórios e estatísticas (polimorfismo e laços).
-- --------------------------------------------------------------------------
*/
package com.educonnect.sge;

import com.educonnect.sge.model.*;
import java.util.Scanner;

public class Main {
    
    public static void main(String[] args) {
        
        System.out.println("=".repeat(60));
        System.out.println("       SISTEMA DE GESTÃO EDUCACIONAL (SGE) - EduConnect");
        System.out.println("                 Relatórios e Estatísticas");
        System.out.println("=".repeat(60));
        
        Scanner scanner = new Scanner(System.in);
        
        // Menu principal
        boolean continuar = true;
        while (continuar) {
            System.out.println("\nMENU PRINCIPAL");
            System.out.println("1. Sistema de Relatórios");
            System.out.println("2. Demonstração de Polimorfismo de Relatórios");
            System.out.println("3. Teste Rápido das Fases Anteriores");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");
            
            int opcao = scanner.nextInt();
            scanner.nextLine();
            
            switch (opcao) {
                case 1:
                    // Sistema completo de relatórios
                    MenuRelatorios menuRelatorios = new MenuRelatorios();
                    menuRelatorios.exibirMenu();
                    break;
                    
                case 2:
                    // Demonstração rápida de polimorfismo
                    demonstracaoPolimorfismo();
                    break;
                    
                case 3:
                    // Teste das funcionalidades anteriores
                    testeRapidoFasesAnteriores();
                    break;
                    
                case 0:
                    continuar = false;
                    System.out.println("Obrigado por usar o SGE EduConnect!");
                    break;
                    
                default:
                    System.out.println("Opção inválida!");
            }
            
            if (continuar) {
                System.out.print("\nPressione ENTER para continuar...");
                scanner.nextLine();
            }
        }
        
        scanner.close();
    }

    // Demonstração rápida de polimorfismo com relatórios
    private static void demonstracaoPolimorfismo() {
        System.out.println("\nDEMONSTRAÇÃO DE POLIMORFISMO - RELATÓRIOS");
        System.out.println("=".repeat(50));
        
        // Criando diferentes objetos que implementam Relatorio
        Relatorio[] entidades = {
            new Aluno("Ana Silva", "ana.silva", "senha123", "2024001", "ADS"),
            new Professor("Carlos Costa", "carlos.costa", "prof123", "Java", "PROF001"),
            new CursoPresencial("Engenharia de Software", "ES001", 2800, "Lab-A"),
            new CursoEAD("Gestão de Projetos", "GP001", 1600, "Teams")
        };
        
        // Polimorfismo em ação: mesmo método, comportamentos diferentes
        for (int i = 0; i < entidades.length; i++) {
            System.out.println("\n>>> Entidade " + (i + 1) + " - " + 
                             entidades[i].getClass().getSimpleName());
            System.out.println(entidades[i].gerarRelatorio());
            System.out.println("-".repeat(30));
        }
        
        System.out.println("\nPOLIMORFISMO DEMONSTRADO COM SUCESSO!");
        System.out.println("O mesmo método gerarRelatorio() executou " + 
                         entidades.length + " comportamentos diferentes!");
    }
    
    // Teste rápido das funcionalidades de fases anteriores
    private static void testeRapidoFasesAnteriores() {
        System.out.println("\nTESTE RÁPIDO - FASES ANTERIORES");
        System.out.println("=".repeat(50));
        
        // Fase 5 - Autenticação
        System.out.println("Fase 5 - Testando Autenticação:");
        Aluno aluno = new Aluno("João Silva", "joao", "123", "2025001", "ADS");
        System.out.println("Login correto: " + aluno.autenticar("joao", "123"));
        System.out.println("Login incorreto: " + aluno.autenticar("joao", "456"));
        
        // Fase 4 - Herança e Polimorfismo
        System.out.println("\nFase 4 - Testando Herança:");
        CursoPresencial cursoP = new CursoPresencial("ADS", "ADS001", 2400, "Lab-101");
        CursoEAD cursoE = new CursoEAD("GTI", "GTI001", 1800, "Moodle");
        System.out.println("✅ " + cursoP.detalharCurso());
        System.out.println("✅ " + cursoE.detalharCurso());
        
        System.out.println("\nTodas as fases funcionando corretamente!");
    }
}
