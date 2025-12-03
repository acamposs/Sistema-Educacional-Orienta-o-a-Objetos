/*
-- -------------------< SISTEMA DE GESTÃO EDUCACIONAL > -----------------------
--
--                      CLASSE ADMINISTRADOR
--
-- Data Criacao ...........: 03/12/2025
-- Autor(es) ..............: Amanda Alves Campos
-- RA ....................: 25616101-5
-- Curso .................: Superior de Tecnologia em Análise e Desenvolvimento de Sistemas
-- Disciplina ............: Imersão Profissional: Aplicando Orientação a Objetos
-- Módulo ................: 54-2025
--
-- PROJETO => Sistema de Gestão Educacional (SGE) - EduConnect
--         => Classe que representa um administrador do sistema com permissões especiais
--
-- Ultimas Alteracoes
-- 03/12/2025 => Criação da classe Administrador para Fase 5. (interfaces e abstração)
-- --------------------------------------------------------------------------
*/
package com.educonnect.sge.model;

public class Administrador extends Usuario {
    
    private String nivelAcesso;
    private String departamento;
    
    public Administrador(String nome, String login, String senha, String nivelAcesso, String departamento) {
        super(nome, login, senha);
        this.nivelAcesso = nivelAcesso;
        this.departamento = departamento;
    }
    
    public String getNivelAcesso() {
        return nivelAcesso;
    }
    
    public void setNivelAcesso(String nivelAcesso) {
        this.nivelAcesso = nivelAcesso;
    }
    
    public String getDepartamento() {
        return departamento;
    }
    
    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }
    
    @Override
    public String getTipoUsuario() {
        return "Administrador";
    }
    
    public boolean temPermissaoTotal() {
        return "TOTAL".equals(nivelAcesso);
    }
    
    @Override
    public String toString() {
        return super.toString() + " | Nível: " + nivelAcesso + " | Departamento: " + departamento;
    }
}