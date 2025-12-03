/*
-- -------------------< SISTEMA DE GESTÃO EDUCACIONAL > -----------------------
--
--                      CLASSE MENU RELATÓRIOS
--
-- Data Criacao ...........: 03/12/2025
-- Autor(es) ..............: Amanda Alves Campos
-- RA ....................: 25616101-5
-- Curso .................: Superior de Tecnologia em Análise e Desenvolvimento de Sistemas
-- Disciplina ............: Imersão Profissional: Aplicando Orientação a Objetos
-- Módulo ................: 54-2025
--
-- PROJETO => Sistema de Gestão Educacional (SGE) - EduConnect
--         => Menu interativo para geração de relatórios múltiplos em sequência
--
-- Ultimas Alteracoes
-- 03/12/2025 => Criação da classe MenuRelatorios para Fase 6. (polimorfismo e laços)
-- --------------------------------------------------------------------------
*/
package com.educonnect.sge;

import com.educonnect.sge.model.*;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

public class MenuRelatorios {
    
    private Scanner scanner;
    private List<Relatorio> entidades;
    
    public MenuRelatorios() {
        this.scanner = new Scanner(System.in);
        this.entidades = new ArrayList<>();
        inicializarDados();
    }
    
    // Inicializa dados de exemplo para demonstração
    private void inicializarDados() {
        // Criando alunos
        entidades.add(new Aluno("Ana Silva", "ana.silva", "senha123", "2024001", "ADS"));
        entidades.add(new Aluno("Carlos Santos", "carlos.santos", "senha456", "2024002", "Engenharia Civil"));
        
        // Criando professores
        entidades.add(new Professor("Maria Oliveira", "maria.oliveira", "prof123", "Programação", "PROF001"));
        entidades.add(new Professor("João Costa", "joao.costa", "prof456", "Matemática", "PROF002"));
        
        // Criando cursos
        entidades.add(new CursoPresencial("Análise e Desenvolvimento de Sistemas", "ADS001", 2400, "Lab-101"));
        entidades.add(new CursoEAD("Gestão de TI", "GTI001", 1800, "Moodle"));
        entidades.add(new Curso("Engenharia Civil", "ENG001", 3600));
    }

    // Exibe o menu principal de relatórios
    public void exibirMenu() {
        boolean continuar = true;
        
        while (continuar) {
            System.out.println("\n" + "=".repeat(50));
            System.out.println(" MENU DE RELATÓRIOS - SGE EduConnect");
            System.out.println("=".repeat(50));
            System.out.println("1. Relatório de Alunos");
            System.out.println("2. Relatório de Professores");
            System.out.println("3. Relatório de Cursos");
            System.out.println("4. Relatório Geral (Todos)");
            System.out.println("5. Relatório por Tipo Específico");
            System.out.println("6. Demonstração de Polimorfismo");
            System.out.println("0. Sair");
            System.out.println("=".repeat(50));
            System.out.print("Escolha uma opção: ");
            
            int opcao = scanner.nextInt();
            scanner.nextLine(); // Limpar buffer
            
            switch (opcao) {
                case 1:
                    gerarRelatoriosPorTipo(Aluno.class);
                    break;
                case 2:
                    gerarRelatoriosPorTipo(Professor.class);
                    break;
                case 3:
                    gerarRelatoriosPorTipo(Curso.class);
                    break;
                case 4:
                    gerarTodosRelatorios();
                    break;
                case 5:
                    menuTipoEspecifico();
                    break;
                case 6:
                    demonstrarPolimorfismo();
                    break;
                case 0:
                    continuar = false;
                    System.out.println("Saindo do sistema de relatórios...");
                    break;
                default:
                    System.out.println("Opção inválida! Tente novamente.");
            }
            
            if (continuar) {
                System.out.print("\nPressione ENTER para continuar...");
                scanner.nextLine();
            }
        }
    }

    // Gera relatórios de um tipo específico usando polimorfismo
    private void gerarRelatoriosPorTipo(Class<?> tipo) {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("  RELATÓRIOS - " + tipo.getSimpleName().toUpperCase());
        System.out.println("=".repeat(60));
        
        boolean encontrou = false;
        
        // Usando laço for-each para percorrer as entidades
        for (Relatorio entidade : entidades) {
            if (tipo.isInstance(entidade)) {
                System.out.println(entidade.gerarRelatorio());
                System.out.println();
                encontrou = true;
            }
        }
        
        if (!encontrou) {
            System.out.println("Nenhum " + tipo.getSimpleName() + " encontrado.");
        }
    }
    
    // Gera relatórios de todas as entidades
    private void gerarTodosRelatorios() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("           RELATÓRIO GERAL - TODAS AS ENTIDADES");
        System.out.println("=".repeat(60));
        
        // Usando laço tradicional for com contador
        for (int i = 0; i < entidades.size(); i++) {
            System.out.println("Relatório " + (i + 1) + " de " + entidades.size());
            System.out.println(entidades.get(i).gerarRelatorio());
            System.out.println();
        }
    }
    
    // Menu para escolher tipo específico de curso
    private void menuTipoEspecifico() {
        System.out.println("\nEscolha o tipo de relatório:");
        System.out.println("1. Apenas Cursos Presenciais");
        System.out.println("2. Apenas Cursos EAD");
        System.out.println("3. Voltar");
        System.out.print("Opção: ");
        
        int opcao = scanner.nextInt();
        scanner.nextLine();
        
        switch (opcao) {
            case 1:
                gerarRelatoriosPorTipo(CursoPresencial.class);
                break;
            case 2:
                gerarRelatoriosPorTipo(CursoEAD.class);
                break;
            case 3:
                return;
            default:
                System.out.println("Opção inválida!");
        }
    }
    
    // Gera relatórios de todas as entidades
    private void demonstrarPolimorfismo() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("        DEMONSTRAÇÃO DE POLIMORFISMO");
        System.out.println("=".repeat(60));
        System.out.println("Chamando gerarRelatorio() em diferentes tipos de objetos:\n");
        
        // Usando while loop para demonstrar laços
        int contador = 0;
        while (contador < entidades.size()) {
            Relatorio entidade = entidades.get(contador);
            
            System.out.println(">>> Objeto " + (contador + 1) + " - Tipo: " + 
                             entidade.getClass().getSimpleName());
            System.out.println(">>> Chamando gerarRelatorio()...\n");
            
            // Polimorfismo em ação: mesmo método, comportamentos diferentes
            System.out.println(entidade.gerarRelatorio());
            System.out.println("\n" + "-".repeat(40) + "\n");
            
            contador++;
        }
        
        System.out.println("POLIMORFISMO DEMONSTRADO!");
        System.out.println("O método gerarRelatorio() foi chamado para " + contador + 
                         " objetos diferentes,");
        System.out.println("cada um executando sua própria implementação!");
    }
}