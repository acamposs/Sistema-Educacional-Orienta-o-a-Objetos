/*
-- -------------------< SISTEMA DE GESTÃO EDUCACIONAL > -----------------------
--
--                      CLASSE PROFESSOR
--
-- Data Criacao ...........: 02/12/2025
-- Autor(es) ..............: Amanda Alves Campos
-- RA ....................: 25616101-5
-- Curso .................: Superior de Tecnologia em Análise e Desenvolvimento de Sistemas
-- Disciplina ............: Imersão Profissional: Aplicando Orientação a Objetos
-- Módulo ................: 54-2025
--
-- PROJETO => Sistema de Gestão Educacional (SGE) - EduConnect
--         => Entidade representando um professor no sistema com autenticação
--
-- Ultimas Alteracoes
-- 02/12/2025 => Criação da classe Professor com atributos básicos.
-- 03/12/2025 => Atualização para herdar de Usuario e implementar Autenticacao. (interfaces e abstração)
-- 03/12/2025 => Implementação da interface Relatorio para geração de relatórios. (polimorfismo e laços)
-- --------------------------------------------------------------------------
*/

package com.educonnect.sge.model;

/**
 * Classe que representa um professor no sistema SGE.
 * Herda de Usuario e implementa autenticação e relatórios.
 */
public class Professor extends Usuario implements Relatorio {
    
    // Atributos específicos do professor
    private String especialidade;
    private String registro;
    
    // Construtor
    public Professor(String nome, String login, String senha, String especialidade, String registro) {
        super(nome, login, senha);
        this.especialidade = especialidade;
        this.registro = registro;
    }
    
    // Getters e Setters específicos
    public String getEspecialidade() {
        return especialidade;
    }
    
    public void setEspecialidade(String especialidade) {
        this.especialidade = especialidade;
    }
    
    public String getRegistro() {
        return registro;
    }
    
    public void setRegistro(String registro) {
        this.registro = registro;
    }
    
    // Implementação do método abstrato
    @Override
    public String getTipoUsuario() {
        return "Professor";
    }
    
    // Implementação da interface Relatorio
    @Override
    public String gerarRelatorio() {
        StringBuilder relatorio = new StringBuilder();
        
        relatorio.append("=======================================\n");
        relatorio.append("       RELATÓRIO DO PROFESSOR\n");
        relatorio.append("=======================================\n");
        relatorio.append("Nome: ").append(nome).append("\n");
        relatorio.append("Registro: ").append(registro).append("\n");
        relatorio.append("Especialidade: ").append(especialidade).append("\n");
        relatorio.append("Login: ").append(login).append("\n");
        relatorio.append("Status: Ativo\n");
        relatorio.append("=======================================");
        
        return relatorio.toString();
    }
    
    @Override
    public String toString() {
        return super.toString() + " | Especialidade: " + especialidade + " | Registro: " + registro;
    }
}