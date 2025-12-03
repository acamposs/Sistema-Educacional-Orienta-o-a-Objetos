/*
-- -------------------< SISTEMA DE GESTÃO EDUCACIONAL > -----------------------
--
--                      CLASSE AVALIACAO
--
-- Data Criacao ...........: 02/12/2025
-- Autor(es) ..............: Amanda Alves Campos
-- RA ....................: 25616101-5
-- Curso .................: Superior de Tecnologia em Análise e Desenvolvimento de Sistemas
-- Disciplina ............: Imersão Profissional: Aplicando Orientação a Objetos
-- Módulo ................: 54-2025
--
-- PROJETO => Sistema de Gestão Educacional (SGE) - EduConnect
--         => Classe para controle de avaliações com encapsulamento
--
-- Ultimas Alteracoes
-- 02/12/2025 => Criação da classe Avaliacao.
-- --------------------------------------------------------------------------
*/

package com.educonnect.sge.model;

public class Avaliacao {
    
    // Atributos privados
    private double nota;
    private String descricao;
    
    // Construtor padrão
    public Avaliacao() {
        this.nota = 0.0;
        this.descricao = "";
    }
    
    // Construtor com parâmetros
    public Avaliacao(String descricao) {
        this.descricao = descricao;
        this.nota = 0.0;
    }
    
    // Getter para nota
    public double getNota() {
        return nota;
    }
    
    // Getter para descrição
    public String getDescricao() {
        return descricao;
    }
    
    // Setter para descrição
    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
    
    // Método para atribuir nota com validação
    public boolean atribuirNota(double valor) {
        if (valor >= 0.0 && valor <= 10.0) {
            this.nota = valor;
            return true;
        }
        return false;
    }
    
    @Override
    public String toString() {
        return "Avaliacao{descricao='" + descricao + "', nota=" + nota + "}";
    }
}