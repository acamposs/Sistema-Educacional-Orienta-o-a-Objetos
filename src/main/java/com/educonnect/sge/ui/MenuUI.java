/*
-- -------------------< SISTEMA DE GESTÃO EDUCACIONAL > -----------------------
--
--                      MENU UI ARQUITETURA
--
-- Data Criacao ...........: 03/12/2025
-- Autor(es) ..............: Amanda Alves Campos
-- RA ....................: 25616101-5
-- Curso .................: Superior de Tecnologia em Análise e Desenvolvimento de Sistemas
-- Disciplina ............: Imersão Profissional: Aplicando Orientação a Objetos
-- Módulo ................: 54-2025
--
-- PROJETO => Sistema de Gestão Educacional (SGE) - EduConnect
--         => Menu focado na demonstração da arquitetura em camadas
--
-- Ultimas Alteracoes
-- 03/12/2025 => Menu simplificado para demonstrar arquitetura. (arquitetura em camadas)
-- --------------------------------------------------------------------------
*/
package com.educonnect.sge.ui;

import com.educonnect.sge.model.Aluno;
import com.educonnect.sge.service.*;
import java.util.List;
import java.util.Scanner;

public class MenuUI {
    
    private final AlunoService alunoService;
    private final RelatorioService relatorioService;
    private final Scanner scanner;
    
    public MenuUI(AlunoService alunoService, RelatorioService relatorioService) {
        this.alunoService = alunoService;
        this.relatorioService = relatorioService;
        this.scanner = new Scanner(System.in);
    }
    
    public void iniciar() {
        boolean continuar = true;
        
        while (continuar) {
            exibirMenu();
            int opcao = lerOpcao();
            
            switch (opcao) {
                case 1:
                    listarAlunos();
                    break;
                case 2:
                    gerarRelatorioPolimorfismo();
                    break;
                case 0:
                    continuar = false;
                    System.out.println("\nObrigado por usar o SGE!");
                    break;
                default:
                    System.out.println("\nOpcao invalida.");
            }
            
            if (continuar) {
                pausar();
            }
        }
    }
    
    private void exibirMenu() {
        System.out.println("\n" + "-".repeat(30));
        System.out.println("     SGE - Menu Principal");
        System.out.println("-".repeat(30));
        System.out.println("1. Listar Alunos");
        System.out.println("2. Relatorios");
        System.out.println("0. Sair");
        System.out.println("-".repeat(30));
    }
    
    private void listarAlunos() {
        System.out.println("\nLISTAGEM DE ALUNOS:");
        System.out.println("-".repeat(30));
        
        List<Aluno> alunos = alunoService.listarTodos();
        
        if (alunos.isEmpty()) {
            System.out.println("Nenhum aluno cadastrado.");
        } else {
            System.out.println("Total: " + alunoService.contarAlunos() + " alunos\n");
            
            for (int i = 0; i < alunos.size(); i++) {
                Aluno aluno = alunos.get(i);
                System.out.println((i + 1) + ". " + aluno.getNome() + 
                                 " (" + aluno.getMatricula() + ") - " + aluno.getCurso());
            }
        }
        
    }
    
    private void gerarRelatorioPolimorfismo() {
        System.out.println("\nRELATORIOS POLIMORFICOS:");
        System.out.println("-".repeat(35));
        
        String relatorio = relatorioService.gerarRelatorioPolimorfismo();
        System.out.println(relatorio);
        
        String estatisticas = relatorioService.gerarEstatisticas();
        System.out.println(estatisticas);
        
    }
    
    private int lerOpcao() {
        System.out.print("Opção: ");
        try {
            int opcao = scanner.nextInt();
            scanner.nextLine();
            return opcao;
        } catch (Exception e) {
            scanner.nextLine();
            return -1;
        }
    }
    
    private void pausar() {
        System.out.print("\nPressione ENTER para continuar...");
        scanner.nextLine();
    }
}