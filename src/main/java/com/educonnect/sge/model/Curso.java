/*
-- -------------------< SISTEMA DE GESTÃO EDUCACIONAL > -----------------------
--
--                      CLASSE CURSO
--
-- Data Criacao ...........: 02/12/2025
-- Autor(es) ..............: Amanda Alves Campos
-- RA ....................: 25616101-5
-- Curso .................: Superior de Tecnologia em Análise e Desenvolvimento de Sistemas
-- Disciplina ............: Imersão Profissional: Aplicando Orientação a Objetos
-- Módulo ................: 54-2025
--
-- PROJETO => Sistema de Gestão Educacional (SGE) - EduConnect
--         => Classe base para diferentes tipos de cursos
--
-- Ultimas Alteracoes
-- 02/12/2025 => Criação da classe Curso com atributos básicos.
-- 03/12/2025 => Adição do método detalharCurso() para Fase 4.
-- 03/12/2025 => Implementação da interface Relatorio para geração de relatórios. (polimorfismo e laços)
-- --------------------------------------------------------------------------
*/

package com.educonnect.sge.model;

/**
 * Classe que representa um curso no sistema SGE.
 * Implementa geração de relatórios.
 */
public class Curso implements Relatorio {
    
    // Atributos
    private String nome;
    private String codigo;
    private int cargaHoraria;
    
    // Construtor padrão
    public Curso() {
    }
    
    // Construtor com parâmetros
    public Curso(String nome, String codigo, int cargaHoraria) {
        this.nome = nome;
        this.codigo = codigo;
        this.cargaHoraria = cargaHoraria;
    }
    
    // Getters e Setters
    public String getNome() {
        return nome;
    }
    
    public void setNome(String nome) {
        this.nome = nome;
    }
    
    public String getCodigo() {
        return codigo;
    }
    
    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }
    
    public int getCargaHoraria() {
        return cargaHoraria;
    }
    
    public void setCargaHoraria(int cargaHoraria) {
        this.cargaHoraria = cargaHoraria;
    }

    // Método para ser sobrescrito pelas subclasses
    public String detalharCurso() {
        return "Curso: " + nome + " (" + codigo + ") - " + cargaHoraria + " horas";
    }
    
    // Implementação da interface Relatorio
    @Override
    public String gerarRelatorio() {
        StringBuilder relatorio = new StringBuilder();
        
        relatorio.append("=======================================\n");
        relatorio.append("        RELATÓRIO DO CURSO\n");
        relatorio.append("=======================================\n");
        relatorio.append("Nome: ").append(nome).append("\n");
        relatorio.append("Código: ").append(codigo).append("\n");
        relatorio.append("Carga Horária: ").append(cargaHoraria).append(" horas\n");
        relatorio.append("Status: Ativo\n");
        relatorio.append("---------------------------------------\n");
        relatorio.append("INFORMAÇÕES GERAIS:\n");
        relatorio.append("• Modalidade: ").append(getModalidade()).append("\n");
        relatorio.append("• Duração: ").append(getDuracao()).append("\n");
        relatorio.append("=======================================");
        
        return relatorio.toString();
    }
    
    // Métodos auxiliares para o relatório
    protected String getModalidade() {
        return "Presencial"; // Padrão, pode ser sobrescrito
    }
    
    protected String getDuracao() {
        int semestres = cargaHoraria / 400; // Aproximação
        return semestres + " semestres";
    }
    
    @Override
    public String toString() {
        return "Curso{nome='" + nome + "', codigo='" + codigo + "', cargaHoraria=" + cargaHoraria + "}";
    }
}