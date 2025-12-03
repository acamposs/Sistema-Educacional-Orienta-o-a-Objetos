/*
-- -------------------< SISTEMA DE GESTÃO EDUCACIONAL > -----------------------
--
--                      INTERFACE AUTENTICACAO
--
-- Data Criacao ...........: 03/12/2025
-- Autor(es) ..............: Amanda Alves Campos
-- RA ....................: 25616101-5
-- Curso .................: Superior de Tecnologia em Análise e Desenvolvimento de Sistemas
-- Disciplina ............: Imersão Profissional: Aplicando Orientação a Objetos
-- Módulo ................: 54-2025
--
-- PROJETO => Sistema de Gestão Educacional (SGE) - EduConnect
--         => Interface para autenticação de diferentes tipos de usuários no sistema
--
-- Ultimas Alteracoes
-- 03/12/2025 => Criação da interface Autenticacao para Fase 5. (interfaces e abstração)
-- --------------------------------------------------------------------------
*/
package com.educonnect.sge.model;


public interface Autenticacao {
    
    boolean autenticar(String login, String senha);
}