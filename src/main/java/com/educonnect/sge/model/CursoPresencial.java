/*
-- -------------------< SISTEMA DE GESTÃO EDUCACIONAL > -----------------------
--
--                      CLASSE CURSO PRESENCIAL
--
-- Data Criacao ...........: 03/12/2025
-- Autor(es) ..............: Amanda Alves Campos
-- RA ....................: 25616101-5
-- Curso .................: Superior de Tecnologia em Análise e Desenvolvimento de Sistemas
-- Disciplina ............: Imersão Profissional: Aplicando Orientação a Objetos
-- Módulo ................: 54-2025
--
-- PROJETO => Sistema de Gestão Educacional (SGE) - EduConnect
--         => Subclasse de Curso para cursos presenciais
--
-- Ultimas Alteracoes
-- 03/12/2025 => Criação da classe CursoPresencial.
-- 03/12/2025 => Adição de método getModalidade() para relatórios. (polimorfismo e laços)
-- --------------------------------------------------------------------------
*/

package com.educonnect.sge.model;

public class CursoPresencial extends Curso {
    
    // Atributo específico
    private String salaDeAula;
    
    // Construtor padrão
    public CursoPresencial() {
        super();
    }
    
    // Construtor com parâmetros
    public CursoPresencial(String nome, String codigo, int cargaHoraria, String salaDeAula) {
        super(nome, codigo, cargaHoraria);
        this.salaDeAula = salaDeAula;
    }
    
    // Getters e Setters
    public String getSalaDeAula() {
        return salaDeAula;
    }
    
    public void setSalaDeAula(String salaDeAula) {
        this.salaDeAula = salaDeAula;
    }
    
    // Sobrescrevendo o método detalharCurso
    @Override
    public String detalharCurso() {
        return super.detalharCurso() + " - Modalidade: Presencial - Sala: " + salaDeAula;
    }
    
    // Sobrescrevendo método para relatório
    @Override
    protected String getModalidade() {
        return "Presencial - Sala: " + salaDeAula;
    }
}