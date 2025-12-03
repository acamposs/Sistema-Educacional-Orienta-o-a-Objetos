/*
-- -------------------< SISTEMA DE GESTÃO EDUCACIONAL > -----------------------
--
--                      CLASSE ABSTRATA USUARIO
--
-- Data Criacao ...........: 03/12/2025
-- Autor(es) ..............: Amanda Alves Campos
-- RA ....................: 25616101-5
-- Curso .................: Superior de Tecnologia em Análise e Desenvolvimento de Sistemas
-- Disciplina ............: Imersão Profissional: Aplicando Orientação a Objetos
-- Módulo ................: 54-2025
--
-- PROJETO => Sistema de Gestão Educacional (SGE) - EduConnect
--         => Classe abstrata que generaliza atributos comuns entre diferentes tipos de usuários
--
-- Ultimas Alteracoes
-- 03/12/2025 => Criação da classe abstrata Usuario para Fase 5. (interfaces e abstração)
-- --------------------------------------------------------------------------
*/
package com.educonnect.sge.model;

public abstract class Usuario implements Autenticacao {
    
    protected String nome;
    protected String login;
    protected String senha;
    
    public Usuario(String nome, String login, String senha) {
        this.nome = nome;
        this.login = login;
        this.senha = senha;
    }

    public String getNome() {
        return nome;
    }
    
    public void setNome(String nome) {
        this.nome = nome;
    }
    
    public String getLogin() {
        return login;
    }
    
    public void setLogin(String login) {
        this.login = login;
    }
    
    protected String getSenha() {
        return senha;
    }
    
    protected void setSenha(String senha) {
        this.senha = senha;
    }

    @Override
    public boolean autenticar(String login, String senha) {
        return this.login.equals(login) && this.senha.equals(senha);
    }

    public abstract String getTipoUsuario();
    
    @Override
    public String toString() {
        return "Nome: " + nome + " | Login: " + login + " | Tipo: " + getTipoUsuario();
    }
}