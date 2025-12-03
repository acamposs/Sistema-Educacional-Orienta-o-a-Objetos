/*
-- -------------------< SISTEMA DE GESTÃO EDUCACIONAL > -----------------------
--
--                      CLASSE CURSO EAD
--
-- Data Criacao ...........: 03/12/2025
-- Autor(es) ..............: Amanda Alves Campos
-- RA ....................: 25616101-5
-- Curso .................: Superior de Tecnologia em Análise e Desenvolvimento de Sistemas
-- Disciplina ............: Imersão Profissional: Aplicando Orientação a Objetos
-- Módulo ................: 54-2025
--
-- PROJETO => Sistema de Gestão Educacional (SGE) - EduConnect
--         => Subclasse de Curso para cursos EAD
--
-- Ultimas Alteracoes
-- 03/12/2025 => Criação da classe CursoEAD.
-- 03/12/2025 => Adição de método getModalidade() para relatórios. (polimorfismo e laços)
-- --------------------------------------------------------------------------
*/

package com.educonnect.sge.model;

public class CursoEAD extends Curso {
    
    // Atributo específico
    private String plataformaVirtual;
    
    // Construtor padrão
    public CursoEAD() {
        super();
    }
    
    // Construtor com parâmetros
    public CursoEAD(String nome, String codigo, int cargaHoraria, String plataformaVirtual) {
        super(nome, codigo, cargaHoraria);
        this.plataformaVirtual = plataformaVirtual;
    }
    
    // Getters e Setters
    public String getPlataformaVirtual() {
        return plataformaVirtual;
    }
    
    public void setPlataformaVirtual(String plataformaVirtual) {
        this.plataformaVirtual = plataformaVirtual;
    }
    
    // Sobrescrevendo o método detalharCurso
    @Override
    public String detalharCurso() {
        return super.detalharCurso() + " - Modalidade: EAD - Plataforma: " + plataformaVirtual;
    }
    
    // Sobrescrevendo método para relatório
    @Override
    protected String getModalidade() {
        return "EAD - Plataforma: " + plataformaVirtual;
    }
}
