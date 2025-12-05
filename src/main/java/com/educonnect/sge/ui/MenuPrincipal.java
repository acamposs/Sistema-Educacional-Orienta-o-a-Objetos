/*
-- -------------------< SISTEMA DE GESTÃO EDUCACIONAL > -----------------------
--
--                      MENU PRINCIPAL CONSOLIDADO
--
-- Data Criacao ...........: 05/12/2025
-- Autor(es) ..............: Amanda Alves Campos
-- RA ....................: 25616101-5
-- Curso .................: Superior de Tecnologia em Análise e Desenvolvimento de Sistemas
-- Disciplina ............: Imersão Profissional: Aplicando Orientação a Objetos
-- Módulo ................: 54-2025
--
-- PROJETO => Sistema de Gestão Educacional (SGE) - EduConnect
--         => Menu principal consolidado para FASE FINAL
--
-- Ultimas Alteracoes
-- 05/12/2025 => Criação do menu principal consolidado para fase final.
-- --------------------------------------------------------------------------
*/

package com.educonnect.sge.ui;

import com.educonnect.sge.model.*;
import com.educonnect.sge.repository.*;
import com.educonnect.sge.service.*;
import java.util.List;
import java.util.Scanner;

/**
 * Menu principal consolidado do Sistema SGE EduConnect
 * Integra todas as funcionalidades desenvolvidas nas 7 fases
 */
public class MenuPrincipal {
    
    // Repositórios
    private final AlunoRepository alunoRepo;
    private final ProfessorRepository professorRepo;
    private final CursoRepository cursoRepo;
    private final TurmaRepository turmaRepo;
    
    // Services
    private final AlunoService alunoService;
    private final RelatorioService relatorioService;
    
    private final Scanner scanner;
    
    public MenuPrincipal(AlunoRepository alunoRepo, ProfessorRepository professorRepo, 
                        CursoRepository cursoRepo, TurmaRepository turmaRepo,
                        AlunoService alunoService, RelatorioService relatorioService) {
        this.alunoRepo = alunoRepo;
        this.professorRepo = professorRepo;
        this.cursoRepo = cursoRepo;
        this.turmaRepo = turmaRepo;
        this.alunoService = alunoService;
        this.relatorioService = relatorioService;
        this.scanner = new Scanner(System.in);
    }
    
    public void iniciar() {
        boolean continuar = true;
        
        while (continuar) {
            exibirMenuPrincipal();
            int opcao = lerOpcao();
            
            switch (opcao) {
                case 1:
                    menuCadastros();
                    break;
                case 2:
                    menuTurmas();
                    break;
                case 3:
                    menuAvaliacoes();
                    break;
                case 4:
                    menuRelatorios();
                    break;
                case 5:
                    testarSistema();
                    break;
                case 0:
                    continuar = false;
                    System.out.println("\nSistema encerrado. Obrigado por usar o SGE EduConnect!");
                    break;
                default:
                    System.out.println("\nOpcao invalida!");
            }
            
            if (continuar) {
                pausar();
            }
        }
    }
    
    private void exibirMenuPrincipal() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("      SGE - Sistema de Gestao Educacional");
        System.out.println("                   EduConnect");
        System.out.println("=".repeat(50));
        System.out.println("1. Cadastros (Alunos, Professores, Cursos)");
        System.out.println("2. Gerenciar Turmas");
        System.out.println("3. Avaliacoes");
        System.out.println("4. Relatorios Gerais");
        System.out.println("5. Testar Sistema");
        System.out.println("0. Sair");
        System.out.println("=".repeat(50));
    }
    
    private void menuCadastros() {
        boolean voltar = false;
        
        while (!voltar) {
            System.out.println("\n" + "-".repeat(30));
            System.out.println("         CADASTROS");
            System.out.println("-".repeat(30));
            System.out.println("1. Cadastrar Aluno");
            System.out.println("2. Cadastrar Professor");
            System.out.println("3. Cadastrar Curso");
            System.out.println("4. Listar Alunos");
            System.out.println("5. Listar Professores");
            System.out.println("6. Listar Cursos");
            System.out.println("0. Voltar");
            System.out.println("-".repeat(30));
            
            int opcao = lerOpcao();
            
            switch (opcao) {
                case 1:
                    cadastrarAluno();
                    break;
                case 2:
                    cadastrarProfessor();
                    break;
                case 3:
                    cadastrarCurso();
                    break;
                case 4:
                    listarAlunos();
                    break;
                case 5:
                    listarProfessores();
                    break;
                case 6:
                    listarCursos();
                    break;
                case 0:
                    voltar = true;
                    break;
                default:
                    System.out.println("Opcao invalida!");
            }
            
            if (!voltar) pausar();
        }
    }
    
    private void cadastrarAluno() {
        System.out.println("\n--- CADASTRAR ALUNO ---");
        try {
            System.out.print("Nome: ");
            String nome = scanner.nextLine();
            
            System.out.print("Login: ");
            String login = scanner.nextLine();
            
            System.out.print("Senha: ");
            String senha = scanner.nextLine();
            
            System.out.print("Matricula: ");
            String matricula = scanner.nextLine();
            
            System.out.print("Curso: ");
            String curso = scanner.nextLine();
            
            // Validações básicas
            if (nome.trim().isEmpty() || login.trim().isEmpty() || 
                senha.trim().isEmpty() || matricula.trim().isEmpty()) {
                System.out.println("Erro: Todos os campos sao obrigatorios!");
                return;
            }
            
            Aluno aluno = new Aluno(nome, login, senha, matricula, curso);
            alunoService.cadastrarAluno(aluno);
            
            System.out.println("Aluno cadastrado com sucesso!");
            
        } catch (Exception e) {
            System.out.println("Erro ao cadastrar aluno: " + e.getMessage());
        }
    }
    
    private void cadastrarProfessor() {
        System.out.println("\n--- CADASTRAR PROFESSOR ---");
        try {
            System.out.print("Nome: ");
            String nome = scanner.nextLine();
            
            System.out.print("Login: ");
            String login = scanner.nextLine();
            
            System.out.print("Senha: ");
            String senha = scanner.nextLine();
            
            System.out.print("Especialidade: ");
            String especialidade = scanner.nextLine();
            
            System.out.print("Registro: ");
            String registro = scanner.nextLine();
            
            // Validações básicas
            if (nome.trim().isEmpty() || login.trim().isEmpty() || 
                senha.trim().isEmpty() || especialidade.trim().isEmpty()) {
                System.out.println("Erro: Todos os campos sao obrigatorios!");
                return;
            }
            
            Professor professor = new Professor(nome, login, senha, especialidade, registro);
            professorRepo.save(professor);
            
            System.out.println("Professor cadastrado com sucesso!");
            
        } catch (Exception e) {
            System.out.println("Erro ao cadastrar professor: " + e.getMessage());
        }
    }
    
    private void cadastrarCurso() {
        System.out.println("\n--- CADASTRAR CURSO ---");
        try {
            System.out.print("Nome do curso: ");
            String nome = scanner.nextLine();
            
            System.out.print("Codigo: ");
            String codigo = scanner.nextLine();
            
            System.out.print("Carga horaria: ");
            int cargaHoraria = Integer.parseInt(scanner.nextLine());
            
            System.out.println("Tipo de curso:");
            System.out.println("1. Presencial");
            System.out.println("2. EAD");
            System.out.print("Opcao: ");
            int tipo = lerOpcao();
            
            Curso curso;
            if (tipo == 1) {
                System.out.print("Sala de aula: ");
                String sala = scanner.nextLine();
                curso = new CursoPresencial(nome, codigo, cargaHoraria, sala);
            } else if (tipo == 2) {
                System.out.print("Plataforma virtual: ");
                String plataforma = scanner.nextLine();
                curso = new CursoEAD(nome, codigo, cargaHoraria, plataforma);
            } else {
                curso = new Curso(nome, codigo, cargaHoraria);
            }
            
            cursoRepo.save(curso);
            System.out.println("Curso cadastrado com sucesso!");
            
        } catch (NumberFormatException e) {
            System.out.println("Erro: Carga horaria deve ser um numero!");
        } catch (Exception e) {
            System.out.println("Erro ao cadastrar curso: " + e.getMessage());
        }
    }
    
    private void listarAlunos() {
        System.out.println("\n--- LISTA DE ALUNOS ---");
        List<Aluno> alunos = alunoService.listarTodos();
        
        if (alunos.isEmpty()) {
            System.out.println("Nenhum aluno cadastrado.");
        } else {
            System.out.println("Total: " + alunos.size() + " alunos\n");
            for (int i = 0; i < alunos.size(); i++) {
                Aluno aluno = alunos.get(i);
                System.out.println((i + 1) + ". " + aluno.getNome() + 
                                 " - Matricula: " + aluno.getMatricula() + 
                                 " - Curso: " + aluno.getCurso());
            }
        }
    }
    
    private void listarProfessores() {
        System.out.println("\n--- LISTA DE PROFESSORES ---");
        List<Professor> professores = professorRepo.findAll();
        
        if (professores.isEmpty()) {
            System.out.println("Nenhum professor cadastrado.");
        } else {
            System.out.println("Total: " + professores.size() + " professores\n");
            for (int i = 0; i < professores.size(); i++) {
                Professor prof = professores.get(i);
                System.out.println((i + 1) + ". " + prof.getNome() + 
                                 " - Especialidade: " + prof.getEspecialidade() + 
                                 " - Registro: " + prof.getRegistro());
            }
        }
    }
    
    private void listarCursos() {
        System.out.println("\n--- LISTA DE CURSOS ---");
        List<Curso> cursos = cursoRepo.findAll();
        
        if (cursos.isEmpty()) {
            System.out.println("Nenhum curso cadastrado.");
        } else {
            System.out.println("Total: " + cursos.size() + " cursos\n");
            for (int i = 0; i < cursos.size(); i++) {
                Curso curso = cursos.get(i);
                System.out.println((i + 1) + ". " + curso.detalharCurso());
            }
        }
    }
    
    private void menuTurmas() {
        boolean voltar = false;
        
        while (!voltar) {
            System.out.println("\n" + "-".repeat(30));
            System.out.println("      GERENCIAR TURMAS");
            System.out.println("-".repeat(30));
            System.out.println("1. Criar Turma");
            System.out.println("2. Adicionar Aluno a Turma");
            System.out.println("3. Remover Aluno de Turma");
            System.out.println("4. Listar Turmas");
            System.out.println("5. Detalhes da Turma");
            System.out.println("0. Voltar");
            System.out.println("-".repeat(30));
            
            int opcao = lerOpcao();
            
            switch (opcao) {
                case 1:
                    criarTurma();
                    break;
                case 2:
                    adicionarAlunoTurma();
                    break;
                case 3:
                    removerAlunoTurma();
                    break;
                case 4:
                    listarTurmas();
                    break;
                case 5:
                    detalhesTurma();
                    break;
                case 0:
                    voltar = true;
                    break;
                default:
                    System.out.println("Opcao invalida!");
            }
            
            if (!voltar) pausar();
        }
    }
    
    private void menuAvaliacoes() {
        boolean voltar = false;
        
        while (!voltar) {
            System.out.println("\n" + "-".repeat(30));
            System.out.println("       AVALIACOES");
            System.out.println("-".repeat(30));
            System.out.println("1. Registrar Avaliacao");
            System.out.println("2. Atualizar Nota");
            System.out.println("3. Listar Avaliacoes de Aluno");
            System.out.println("4. Calcular Media do Aluno");
            System.out.println("5. Relatorio de Notas por Turma");
            System.out.println("0. Voltar");
            System.out.println("-".repeat(30));
            
            int opcao = lerOpcao();
            
            switch (opcao) {
                case 1:
                    registrarAvaliacao();
                    break;
                case 2:
                    atualizarNota();
                    break;
                case 3:
                    listarAvaliacoesAluno();
                    break;
                case 4:
                    calcularMediaAluno();
                    break;
                case 5:
                    relatorioNotasTurma();
                    break;
                case 0:
                    voltar = true;
                    break;
                default:
                    System.out.println("Opcao invalida!");
            }
            
            if (!voltar) pausar();
        }
    }
    
    private void menuRelatorios() {
        boolean voltar = false;
        
        while (!voltar) {
            System.out.println("\n" + "-".repeat(30));
            System.out.println("      RELATORIOS GERAIS");
            System.out.println("-".repeat(30));
            System.out.println("1. Relatorio Polimorfico");
            System.out.println("2. Estatisticas Gerais");
            System.out.println("3. Relatorio de Alunos");
            System.out.println("4. Relatorio de Professores");
            System.out.println("5. Relatorio de Cursos");
            System.out.println("6. Relatorio de Turmas");
            System.out.println("0. Voltar");
            System.out.println("-".repeat(30));
            
            int opcao = lerOpcao();
            
            switch (opcao) {
                case 1:
                    String relatorios = relatorioService.gerarRelatorioPolimorfismo();
                    System.out.println(relatorios);
                    break;
                case 2:
                    String estatisticas = relatorioService.gerarEstatisticas();
                    System.out.println(estatisticas);
                    break;
                case 3:
                    relatorioAlunos();
                    break;
                case 4:
                    relatorioProfessores();
                    break;
                case 5:
                    relatorioCursos();
                    break;
                case 6:
                    relatorioTurmas();
                    break;
                case 0:
                    voltar = true;
                    break;
                default:
                    System.out.println("Opcao invalida!");
            }
            
            if (!voltar) pausar();
        }
    }
    
    private void testarSistema() {
        System.out.println("\n--- TESTE DE SISTEMA ---");
        System.out.println("Executando testes completos...");
        System.out.println();
        
        int testesPassaram = 0;
        int testesTotais = 0;
        
        // Teste 1: Cadastro de aluno
        testesTotais++;
        try {
            Aluno testeAluno = new Aluno("Teste Usuario", "teste", "123", "TEST001", "Sistemas");
            alunoService.cadastrarAluno(testeAluno);
            System.out.println("✓ Teste 1 - Cadastro de aluno: PASSOU");
            testesPassaram++;
        } catch (Exception e) {
            System.out.println("✗ Teste 1 - Cadastro de aluno: FALHOU - " + e.getMessage());
        }
        
        // Teste 2: Autenticação válida
        testesTotais++;
        try {
            Aluno aluno = new Aluno("Auth Test", "auth", "senha123", "AUTH001", "Test");
            boolean auth = aluno.autenticar("auth", "senha123");
            if (auth) {
                System.out.println("✓ Teste 2 - Autenticacao valida: PASSOU");
                testesPassaram++;
            } else {
                System.out.println("✗ Teste 2 - Autenticacao valida: FALHOU");
            }
        } catch (Exception e) {
            System.out.println("✗ Teste 2 - Autenticacao valida: FALHOU - " + e.getMessage());
        }
        
        // Teste 3: Autenticação inválida
        testesTotais++;
        try {
            Aluno aluno = new Aluno("Auth Test", "auth", "senha123", "AUTH001", "Test");
            boolean auth = aluno.autenticar("auth", "senhaErrada");
            if (!auth) {
                System.out.println("✓ Teste 3 - Autenticacao invalida: PASSOU");
                testesPassaram++;
            } else {
                System.out.println("✗ Teste 3 - Autenticacao invalida: FALHOU");
            }
        } catch (Exception e) {
            System.out.println("✗ Teste 3 - Autenticacao invalida: FALHOU - " + e.getMessage());
        }
        
        // Teste 4: Validação de nota
        testesTotais++;
        try {
            Avaliacao avaliacao = new Avaliacao("Teste de nota");
            boolean notaValida = avaliacao.atribuirNota(8.5);
            boolean notaInvalida = !avaliacao.atribuirNota(11.0);
            
            if (notaValida && notaInvalida) {
                System.out.println("✓ Teste 4 - Validacao de nota: PASSOU");
                testesPassaram++;
            } else {
                System.out.println("✗ Teste 4 - Validacao de nota: FALHOU");
            }
        } catch (Exception e) {
            System.out.println("✗ Teste 4 - Validacao de nota: FALHOU - " + e.getMessage());
        }
        
        // Teste 5: Polimorfismo em relatórios
        testesTotais++;
        try {
            Aluno aluno = new Aluno("Relatorio Test", "rel", "123", "REL001", "Test");
            Professor prof = new Professor("Prof Test", "prof", "123", "Testes", "PROF001");
            Curso curso = new Curso("Curso Test", "CUR001", 120);
            
            String relAluno = aluno.gerarRelatorio();
            String relProf = prof.gerarRelatorio();
            String relCurso = curso.gerarRelatorio();
            
            if (relAluno != null && relProf != null && relCurso != null &&
                !relAluno.equals(relProf) && !relProf.equals(relCurso)) {
                System.out.println("✓ Teste 5 - Polimorfismo relatorios: PASSOU");
                testesPassaram++;
            } else {
                System.out.println("✗ Teste 5 - Polimorfismo relatorios: FALHOU");
            }
        } catch (Exception e) {
            System.out.println("✗ Teste 5 - Polimorfismo relatorios: FALHOU - " + e.getMessage());
        }
        
        // Teste 6: Herança de cursos
        testesTotais++;
        try {
            CursoPresencial presencial = new CursoPresencial("Presencial", "PRE001", 80, "Sala 101");
            CursoEAD ead = new CursoEAD("EAD", "EAD001", 60, "Moodle");
            
            String detPresencial = presencial.detalharCurso();
            String detEAD = ead.detalharCurso();
            
            if (detPresencial.contains("Presencial") && detEAD.contains("EAD") &&
                detPresencial.contains("Sala") && detEAD.contains("Plataforma")) {
                System.out.println("✓ Teste 6 - Heranca de cursos: PASSOU");
                testesPassaram++;
            } else {
                System.out.println("✗ Teste 6 - Heranca de cursos: FALHOU");
            }
        } catch (Exception e) {
            System.out.println("✗ Teste 6 - Heranca de cursos: FALHOU - " + e.getMessage());
        }
        
        // Teste 7: Associações em turma
        testesTotais++;
        try {
            Professor prof = new Professor("Prof Turma", "profturma", "123", "Ensino", "PT001");
            Curso curso = new Curso("Curso Turma", "CT001", 100);
            Turma turma = new Turma("TURMA001", prof, curso);
            
            Aluno aluno1 = new Aluno("Aluno 1", "al1", "123", "AL001", "Teste");
            Aluno aluno2 = new Aluno("Aluno 2", "al2", "123", "AL002", "Teste");
            
            turma.adicionarAluno(aluno1);
            turma.adicionarAluno(aluno2);
            
            if (turma.getQuantidadeAlunos() == 2) {
                turma.removerAluno(aluno1);
                if (turma.getQuantidadeAlunos() == 1) {
                    System.out.println("✓ Teste 7 - Associacoes turma: PASSOU");
                    testesPassaram++;
                } else {
                    System.out.println("✗ Teste 7 - Associacoes turma: FALHOU (remocao)");
                }
            } else {
                System.out.println("✗ Teste 7 - Associacoes turma: FALHOU (adicao)");
            }
        } catch (Exception e) {
            System.out.println("✗ Teste 7 - Associacoes turma: FALHOU - " + e.getMessage());
        }
        
        System.out.println();
        System.out.println("=".repeat(40));
        System.out.println("RESULTADO DOS TESTES:");
        System.out.println("Passou: " + testesPassaram + "/" + testesTotais);
        System.out.println("Percentual: " + String.format("%.1f", (testesPassaram * 100.0 / testesTotais)) + "%");
        
        if (testesPassaram == testesTotais) {
            System.out.println("STATUS: TODOS OS TESTES PASSARAM!");
        } else if (testesPassaram >= testesTotais * 0.7) {
            System.out.println("STATUS: MAIORIA DOS TESTES PASSOU");
        } else {
            System.out.println("STATUS: VARIOS TESTES FALHARAM");
        }
        System.out.println("=".repeat(40));
    }
    
    private int lerOpcao() {
        System.out.print("Opcao: ");
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
    
    private void criarTurma() {
        System.out.println("\n--- CRIAR TURMA ---");
        try {
            System.out.print("Codigo da turma: ");
            String codigo = scanner.nextLine();
            
            // Listar professores disponíveis
            List<Professor> professores = professorRepo.findAll();
            if (professores.isEmpty()) {
                System.out.println("Erro: Nenhum professor cadastrado!");
                return;
            }
            
            System.out.println("\nProfessores disponiveis:");
            for (int i = 0; i < professores.size(); i++) {
                Professor prof = professores.get(i);
                System.out.println((i + 1) + ". " + prof.getNome() + " - " + prof.getEspecialidade());
            }
            
            System.out.print("Escolha o professor (numero): ");
            int profIndex = lerOpcao() - 1;
            
            if (profIndex < 0 || profIndex >= professores.size()) {
                System.out.println("Erro: Professor invalido!");
                return;
            }
            
            // Listar cursos disponíveis
            List<Curso> cursos = cursoRepo.findAll();
            if (cursos.isEmpty()) {
                System.out.println("Erro: Nenhum curso cadastrado!");
                return;
            }
            
            System.out.println("\nCursos disponiveis:");
            for (int i = 0; i < cursos.size(); i++) {
                Curso curso = cursos.get(i);
                System.out.println((i + 1) + ". " + curso.getNome() + " - " + curso.getCodigo());
            }
            
            System.out.print("Escolha o curso (numero): ");
            int cursoIndex = lerOpcao() - 1;
            
            if (cursoIndex < 0 || cursoIndex >= cursos.size()) {
                System.out.println("Erro: Curso invalido!");
                return;
            }
            
            Turma turma = new Turma(codigo, professores.get(profIndex), cursos.get(cursoIndex));
            turmaRepo.save(turma);
            
            System.out.println("Turma criada com sucesso!");
            
        } catch (Exception e) {
            System.out.println("Erro ao criar turma: " + e.getMessage());
        }
    }
    
    private void adicionarAlunoTurma() {
        System.out.println("\n--- ADICIONAR ALUNO A TURMA ---");
        
        List<Turma> turmas = turmaRepo.findAll();
        if (turmas.isEmpty()) {
            System.out.println("Erro: Nenhuma turma cadastrada!");
            return;
        }
        
        List<Aluno> alunos = alunoService.listarTodos();
        if (alunos.isEmpty()) {
            System.out.println("Erro: Nenhum aluno cadastrado!");
            return;
        }
        
        // Listar turmas
        System.out.println("\nTurmas disponiveis:");
        for (int i = 0; i < turmas.size(); i++) {
            Turma turma = turmas.get(i);
            System.out.println((i + 1) + ". " + turma.getResumo());
        }
        
        System.out.print("Escolha a turma (numero): ");
        int turmaIndex = lerOpcao() - 1;
        
        if (turmaIndex < 0 || turmaIndex >= turmas.size()) {
            System.out.println("Erro: Turma invalida!");
            return;
        }
        
        // Listar alunos
        System.out.println("\nAlunos disponiveis:");
        for (int i = 0; i < alunos.size(); i++) {
            Aluno aluno = alunos.get(i);
            System.out.println((i + 1) + ". " + aluno.getNome() + " - " + aluno.getMatricula());
        }
        
        System.out.print("Escolha o aluno (numero): ");
        int alunoIndex = lerOpcao() - 1;
        
        if (alunoIndex < 0 || alunoIndex >= alunos.size()) {
            System.out.println("Erro: Aluno invalido!");
            return;
        }
        
        Turma turma = turmas.get(turmaIndex);
        Aluno aluno = alunos.get(alunoIndex);
        
        turma.adicionarAluno(aluno);
        System.out.println("Aluno adicionado à turma com sucesso!");
    }
    
    private void removerAlunoTurma() {
        System.out.println("\n--- REMOVER ALUNO DE TURMA ---");
        
        List<Turma> turmas = turmaRepo.findAll();
        if (turmas.isEmpty()) {
            System.out.println("Erro: Nenhuma turma cadastrada!");
            return;
        }
        
        // Listar turmas
        System.out.println("\nTurmas disponiveis:");
        for (int i = 0; i < turmas.size(); i++) {
            Turma turma = turmas.get(i);
            System.out.println((i + 1) + ". " + turma.getResumo());
        }
        
        System.out.print("Escolha a turma (numero): ");
        int turmaIndex = lerOpcao() - 1;
        
        if (turmaIndex < 0 || turmaIndex >= turmas.size()) {
            System.out.println("Erro: Turma invalida!");
            return;
        }
        
        Turma turma = turmas.get(turmaIndex);
        List<Aluno> alunosTurma = turma.getListaAlunos();
        
        if (alunosTurma.isEmpty()) {
            System.out.println("Esta turma nao possui alunos!");
            return;
        }
        
        // Listar alunos da turma
        System.out.println("\nAlunos na turma:");
        for (int i = 0; i < alunosTurma.size(); i++) {
            Aluno aluno = alunosTurma.get(i);
            System.out.println((i + 1) + ". " + aluno.getNome() + " - " + aluno.getMatricula());
        }
        
        System.out.print("Escolha o aluno para remover (numero): ");
        int alunoIndex = lerOpcao() - 1;
        
        if (alunoIndex < 0 || alunoIndex >= alunosTurma.size()) {
            System.out.println("Erro: Aluno invalido!");
            return;
        }
        
        Aluno aluno = alunosTurma.get(alunoIndex);
        turma.removerAluno(aluno);
        System.out.println("Aluno removido da turma com sucesso!");
    }
    
    private void listarTurmas() {
        System.out.println("\n--- LISTA DE TURMAS ---");
        List<Turma> turmas = turmaRepo.findAll();
        
        if (turmas.isEmpty()) {
            System.out.println("Nenhuma turma cadastrada.");
        } else {
            System.out.println("Total: " + turmas.size() + " turmas\n");
            for (int i = 0; i < turmas.size(); i++) {
                Turma turma = turmas.get(i);
                System.out.println((i + 1) + ". " + turma.getResumo());
            }
        }
    }
    
    private void detalhesTurma() {
        System.out.println("\n--- DETALHES DA TURMA ---");
        
        List<Turma> turmas = turmaRepo.findAll();
        if (turmas.isEmpty()) {
            System.out.println("Erro: Nenhuma turma cadastrada!");
            return;
        }
        
        // Listar turmas
        System.out.println("\nTurmas disponiveis:");
        for (int i = 0; i < turmas.size(); i++) {
            Turma turma = turmas.get(i);
            System.out.println((i + 1) + ". " + turma.getResumo());
        }
        
        System.out.print("Escolha a turma (numero): ");
        int turmaIndex = lerOpcao() - 1;
        
        if (turmaIndex < 0 || turmaIndex >= turmas.size()) {
            System.out.println("Erro: Turma invalida!");
            return;
        }
        
        Turma turma = turmas.get(turmaIndex);
        
        System.out.println("\n--- DETALHES ---");
        System.out.println("Codigo: " + turma.getCodigo());
        System.out.println("Professor: " + (turma.getProfessor() != null ? turma.getProfessor().getNome() : "Nao definido"));
        System.out.println("Curso: " + (turma.getCurso() != null ? turma.getCurso().getNome() : "Nao definido"));
        System.out.println("Quantidade de alunos: " + turma.getQuantidadeAlunos());
        
        List<Aluno> alunos = turma.getListaAlunos();
        if (!alunos.isEmpty()) {
            System.out.println("\nAlunos matriculados:");
            for (int i = 0; i < alunos.size(); i++) {
                Aluno aluno = alunos.get(i);
                System.out.println("  " + (i + 1) + ". " + aluno.getNome() + " - " + aluno.getMatricula());
            }
        }
    }
    
    private void registrarAvaliacao() {
        System.out.println("\n--- REGISTRAR AVALIACAO ---");
        
        List<Turma> turmas = turmaRepo.findAll();
        if (turmas.isEmpty()) {
            System.out.println("Erro: Nenhuma turma cadastrada!");
            return;
        }
        
        // Listar turmas
        System.out.println("\nTurmas disponiveis:");
        for (int i = 0; i < turmas.size(); i++) {
            Turma turma = turmas.get(i);
            System.out.println((i + 1) + ". " + turma.getResumo());
        }
        
        System.out.print("Escolha a turma (numero): ");
        int turmaIndex = lerOpcao() - 1;
        
        if (turmaIndex < 0 || turmaIndex >= turmas.size()) {
            System.out.println("Erro: Turma invalida!");
            return;
        }
        
        Turma turma = turmas.get(turmaIndex);
        List<Aluno> alunos = turma.getListaAlunos();
        
        if (alunos.isEmpty()) {
            System.out.println("Esta turma nao possui alunos!");
            return;
        }
        
        // Listar alunos da turma
        System.out.println("\nAlunos na turma:");
        for (int i = 0; i < alunos.size(); i++) {
            Aluno aluno = alunos.get(i);
            System.out.println((i + 1) + ". " + aluno.getNome() + " - " + aluno.getMatricula());
        }
        
        System.out.print("Escolha o aluno (numero): ");
        int alunoIndex = lerOpcao() - 1;
        
        if (alunoIndex < 0 || alunoIndex >= alunos.size()) {
            System.out.println("Erro: Aluno invalido!");
            return;
        }
        
        Aluno aluno = alunos.get(alunoIndex);
        
        try {
            System.out.print("Descricao da avaliacao: ");
            String descricao = scanner.nextLine();
            
            System.out.print("Nota (0-10): ");
            double nota = Double.parseDouble(scanner.nextLine());
            
            Avaliacao avaliacao = new Avaliacao(descricao);
            if (avaliacao.atribuirNota(nota)) {
                turma.adicionarAvaliacao(aluno, avaliacao);
                System.out.println("Avaliacao registrada com sucesso!");
            } else {
                System.out.println("Erro: Nota deve estar entre 0 e 10!");
            }
            
        } catch (NumberFormatException e) {
            System.out.println("Erro: Nota deve ser um numero valido!");
        } catch (Exception e) {
            System.out.println("Erro ao registrar avaliacao: " + e.getMessage());
        }
    }
    
    private void atualizarNota() {
        System.out.println("\n--- ATUALIZAR NOTA ---");
        
        // Encontrar aluno e suas avaliações (implementação simplificada)
        List<Aluno> alunos = alunoService.listarTodos();
        if (alunos.isEmpty()) {
            System.out.println("Erro: Nenhum aluno cadastrado!");
            return;
        }
        
        System.out.println("\nAlunos disponiveis:");
        for (int i = 0; i < alunos.size(); i++) {
            Aluno aluno = alunos.get(i);
            System.out.println((i + 1) + ". " + aluno.getNome() + " - " + aluno.getMatricula());
        }
        
        System.out.print("Escolha o aluno (numero): ");
        int alunoIndex = lerOpcao() - 1;
        
        if (alunoIndex < 0 || alunoIndex >= alunos.size()) {
            System.out.println("Erro: Aluno invalido!");
            return;
        }
        
        System.out.println("Funcionalidade de atualizacao de nota em desenvolvimento...");
        System.out.println("(Necessario melhorar a estrutura de dados para busca de avaliacoes)");
    }
    
    private void listarAvaliacoesAluno() {
        System.out.println("\n--- AVALIACOES DO ALUNO ---");
        
        List<Turma> turmas = turmaRepo.findAll();
        if (turmas.isEmpty()) {
            System.out.println("Erro: Nenhuma turma cadastrada!");
            return;
        }
        
        // Listar turmas
        System.out.println("\nTurmas disponiveis:");
        for (int i = 0; i < turmas.size(); i++) {
            Turma turma = turmas.get(i);
            System.out.println((i + 1) + ". " + turma.getResumo());
        }
        
        System.out.print("Escolha a turma (numero): ");
        int turmaIndex = lerOpcao() - 1;
        
        if (turmaIndex < 0 || turmaIndex >= turmas.size()) {
            System.out.println("Erro: Turma invalida!");
            return;
        }
        
        Turma turma = turmas.get(turmaIndex);
        List<Aluno> alunos = turma.getListaAlunos();
        
        if (alunos.isEmpty()) {
            System.out.println("Esta turma nao possui alunos!");
            return;
        }
        
        // Listar alunos da turma
        System.out.println("\nAlunos na turma:");
        for (int i = 0; i < alunos.size(); i++) {
            Aluno aluno = alunos.get(i);
            System.out.println((i + 1) + ". " + aluno.getNome() + " - " + aluno.getMatricula());
        }
        
        System.out.print("Escolha o aluno (numero): ");
        int alunoIndex = lerOpcao() - 1;
        
        if (alunoIndex < 0 || alunoIndex >= alunos.size()) {
            System.out.println("Erro: Aluno invalido!");
            return;
        }
        
        Aluno aluno = alunos.get(alunoIndex);
        List<Avaliacao> avaliacoes = turma.getAvaliacoes(aluno);
        
        if (avaliacoes.isEmpty()) {
            System.out.println("Este aluno nao possui avaliacoes!");
        } else {
            System.out.println("\nAvaliacoes de " + aluno.getNome() + ":");
            for (int i = 0; i < avaliacoes.size(); i++) {
                Avaliacao av = avaliacoes.get(i);
                System.out.println((i + 1) + ". " + av.getDescricao() + " - Nota: " + av.getNota());
            }
        }
    }
    
    private void calcularMediaAluno() {
        System.out.println("\n--- MEDIA DO ALUNO ---");
        
        List<Turma> turmas = turmaRepo.findAll();
        if (turmas.isEmpty()) {
            System.out.println("Erro: Nenhuma turma cadastrada!");
            return;
        }
        
        // Listar turmas
        System.out.println("\nTurmas disponiveis:");
        for (int i = 0; i < turmas.size(); i++) {
            Turma turma = turmas.get(i);
            System.out.println((i + 1) + ". " + turma.getResumo());
        }
        
        System.out.print("Escolha a turma (numero): ");
        int turmaIndex = lerOpcao() - 1;
        
        if (turmaIndex < 0 || turmaIndex >= turmas.size()) {
            System.out.println("Erro: Turma invalida!");
            return;
        }
        
        Turma turma = turmas.get(turmaIndex);
        List<Aluno> alunos = turma.getListaAlunos();
        
        if (alunos.isEmpty()) {
            System.out.println("Esta turma nao possui alunos!");
            return;
        }
        
        // Listar alunos da turma
        System.out.println("\nAlunos na turma:");
        for (int i = 0; i < alunos.size(); i++) {
            Aluno aluno = alunos.get(i);
            System.out.println((i + 1) + ". " + aluno.getNome() + " - " + aluno.getMatricula());
        }
        
        System.out.print("Escolha o aluno (numero): ");
        int alunoIndex = lerOpcao() - 1;
        
        if (alunoIndex < 0 || alunoIndex >= alunos.size()) {
            System.out.println("Erro: Aluno invalido!");
            return;
        }
        
        Aluno aluno = alunos.get(alunoIndex);
        double media = turma.calcularMediaAluno(aluno);
        
        System.out.println("\nMedia de " + aluno.getNome() + ": " + String.format("%.2f", media));
        
        if (media >= 7.0) {
            System.out.println("Status: APROVADO");
        } else if (media >= 5.0) {
            System.out.println("Status: RECUPERACAO");
        } else {
            System.out.println("Status: REPROVADO");
        }
    }
    
    private void relatorioNotasTurma() {
        System.out.println("\n--- RELATORIO DE NOTAS POR TURMA ---");
        
        List<Turma> turmas = turmaRepo.findAll();
        if (turmas.isEmpty()) {
            System.out.println("Erro: Nenhuma turma cadastrada!");
            return;
        }
        
        // Listar turmas
        System.out.println("\nTurmas disponiveis:");
        for (int i = 0; i < turmas.size(); i++) {
            Turma turma = turmas.get(i);
            System.out.println((i + 1) + ". " + turma.getResumo());
        }
        
        System.out.print("Escolha a turma (numero): ");
        int turmaIndex = lerOpcao() - 1;
        
        if (turmaIndex < 0 || turmaIndex >= turmas.size()) {
            System.out.println("Erro: Turma invalida!");
            return;
        }
        
        Turma turma = turmas.get(turmaIndex);
        List<Aluno> alunos = turma.getListaAlunos();
        
        System.out.println("\n--- RELATORIO DE NOTAS ---");
        System.out.println("Turma: " + turma.getCodigo());
        System.out.println("Professor: " + (turma.getProfessor() != null ? turma.getProfessor().getNome() : "Nao definido"));
        System.out.println("Curso: " + (turma.getCurso() != null ? turma.getCurso().getNome() : "Nao definido"));
        System.out.println("-".repeat(50));
        
        if (alunos.isEmpty()) {
            System.out.println("Esta turma nao possui alunos!");
        } else {
            for (Aluno aluno : alunos) {
                double media = turma.calcularMediaAluno(aluno);
                List<Avaliacao> avaliacoes = turma.getAvaliacoes(aluno);
                
                System.out.println("\nAluno: " + aluno.getNome() + " (" + aluno.getMatricula() + ")");
                System.out.println("Avaliacoes: " + avaliacoes.size());
                System.out.println("Media: " + String.format("%.2f", media));
                
                String status;
                if (media >= 7.0) {
                    status = "APROVADO";
                } else if (media >= 5.0) {
                    status = "RECUPERACAO";
                } else {
                    status = "REPROVADO";
                }
                System.out.println("Status: " + status);
            }
        }
    }
    
    private void relatorioAlunos() {
        System.out.println("\n--- RELATORIO DETALHADO DE ALUNOS ---");
        List<Aluno> alunos = alunoService.listarTodos();
        
        if (alunos.isEmpty()) {
            System.out.println("Nenhum aluno cadastrado.");
        } else {
            System.out.println("Total de alunos: " + alunos.size());
            System.out.println("-".repeat(50));
            
            for (Aluno aluno : alunos) {
                System.out.println(aluno.gerarRelatorio());
                System.out.println("-".repeat(30));
            }
        }
    }
    
    private void relatorioProfessores() {
        System.out.println("\n--- RELATORIO DETALHADO DE PROFESSORES ---");
        List<Professor> professores = professorRepo.findAll();
        
        if (professores.isEmpty()) {
            System.out.println("Nenhum professor cadastrado.");
        } else {
            System.out.println("Total de professores: " + professores.size());
            System.out.println("-".repeat(50));
            
            for (Professor professor : professores) {
                System.out.println(professor.gerarRelatorio());
                System.out.println("-".repeat(30));
            }
        }
    }
    
    private void relatorioCursos() {
        System.out.println("\n--- RELATORIO DETALHADO DE CURSOS ---");
        List<Curso> cursos = cursoRepo.findAll();
        
        if (cursos.isEmpty()) {
            System.out.println("Nenhum curso cadastrado.");
        } else {
            System.out.println("Total de cursos: " + cursos.size());
            System.out.println("-".repeat(50));
            
            for (Curso curso : cursos) {
                System.out.println(curso.gerarRelatorio());
                System.out.println("Detalhes: " + curso.detalharCurso());
                System.out.println("-".repeat(30));
            }
        }
    }
    
    private void relatorioTurmas() {
        System.out.println("\n--- RELATORIO DETALHADO DE TURMAS ---");
        List<Turma> turmas = turmaRepo.findAll();
        
        if (turmas.isEmpty()) {
            System.out.println("Nenhuma turma cadastrada.");
        } else {
            System.out.println("Total de turmas: " + turmas.size());
            System.out.println("-".repeat(50));
            
            for (Turma turma : turmas) {
                System.out.println("Codigo: " + turma.getCodigo());
                System.out.println("Professor: " + (turma.getProfessor() != null ? turma.getProfessor().getNome() : "Nao definido"));
                System.out.println("Curso: " + (turma.getCurso() != null ? turma.getCurso().getNome() : "Nao definido"));
                System.out.println("Alunos matriculados: " + turma.getQuantidadeAlunos());
                
                if (turma.getQuantidadeAlunos() > 0) {
                    System.out.println("Lista de alunos:");
                    for (Aluno aluno : turma.getListaAlunos()) {
                        double media = turma.calcularMediaAluno(aluno);
                        System.out.println("  - " + aluno.getNome() + " (Media: " + String.format("%.2f", media) + ")");
                    }
                }
                System.out.println("-".repeat(30));
            }
        }
    }
    
    private void pausar() {
        System.out.print("\nPressione ENTER para continuar...");
        scanner.nextLine();
    }
}