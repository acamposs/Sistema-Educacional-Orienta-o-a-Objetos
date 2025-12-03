/*
-- -------------------< SISTEMA DE GESTÃO EDUCACIONAL > -----------------------
--
--                      CLASSE ALUNO
--
-- Data Criacao ...........: 02/12/2025
-- Autor(es) ..............: Amanda Alves Campos
-- RA ....................: 25616101-5
-- Curso .................: Superior de Tecnologia em Análise e Desenvolvimento de Sistemas
-- Disciplina ............: Imersão Profissional: Aplicando Orientação a Objetos
-- Módulo ................: 54-2025
--
-- PROJETO => Sistema de Gestão Educacional (SGE) - EduConnect
--         => Entidade representando um aluno no sistema com autenticação
--
-- Ultimas Alteracoes
-- 02/12/2025 => Criação da classe Aluno com atributos básicos.
-- 03/12/2025 => Atualização para herdar de Usuario e implementar Autenticacao. (interfaces e abstração)
-- 03/12/2025 => Implementação da interface Relatorio para geração de relatórios. (polimorfismo e laços)
-- --------------------------------------------------------------------------
*/

package com.educonnect.sge.model;

/**
 * Classe que representa um aluno no sistema SGE.
 * Herda de Usuario e implementa autenticação e relatórios.
 */
public class Aluno extends Usuario implements Relatorio {
    
    // Atributos específicos do aluno
    private String matricula;
    private String curso;
    
    // Construtor
    public Aluno(String nome, String login, String senha, String matricula, String curso) {
        super(nome, login, senha);
        this.matricula = matricula;
        this.curso = curso;
    }
    
    // Getters e Setters específicos
    public String getMatricula() {
        return matricula;
    }
    
    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }
    
    public String getCurso() {
        return curso;
    }
    
    public void setCurso(String curso) {
        this.curso = curso;
    }
    
    // Implementação do método abstrato
    @Override
    public String getTipoUsuario() {
        return "Aluno";
    }
    
    // Implementação da interface Relatorio
    @Override
    public String gerarRelatorio() {
        StringBuilder relatorio = new StringBuilder();
        
        relatorio.append("=======================================\n");
        relatorio.append("        RELATÓRIO DO ALUNO\n");
        relatorio.append("=======================================\n");
        relatorio.append("Nome: ").append(nome).append("\n");
        relatorio.append("Matrícula: ").append(matricula).append("\n");
        relatorio.append("Curso: ").append(curso).append("\n");
        relatorio.append("Login: ").append(login).append("\n");
        relatorio.append("Status: Ativo\n");
        relatorio.append("=======================================");
        
        return relatorio.toString();
    }
    
    @Override
    public String toString() {
        return super.toString() + " | Matrícula: " + matricula + " | Curso: " + curso;
    }
}