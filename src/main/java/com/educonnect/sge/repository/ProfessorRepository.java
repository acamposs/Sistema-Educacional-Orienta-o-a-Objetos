/*
-- -------------------< SISTEMA DE GESTÃO EDUCACIONAL > -----------------------
--
--                      REPOSITORY PROFESSOR
--
-- Data Criacao ...........: 03/12/2025
-- Autor(es) ..............: Amanda Alves Campos
-- RA ....................: 25616101-5
-- Curso .................: Superior de Tecnologia em Análise e Desenvolvimento de Sistemas
-- Disciplina ............: Imersão Profissional: Aplicando Orientação a Objetos
-- Módulo ................: 54-2025
--
-- PROJETO => Sistema de Gestão Educacional (SGE) - EduConnect
--         => Repository para gerenciamento de dados dos professores em memória
--
-- Ultimas Alteracoes
-- 03/12/2025 => Criação do ProfessorRepository para Fase 7. (arquitetura em camadas)
-- --------------------------------------------------------------------------
*/
package com.educonnect.sge.repository;

import com.educonnect.sge.model.Professor;
import java.util.*;

/**
 * Repository para gerenciamento de dados dos professores.
 * Implementa armazenamento em memória com operações CRUD.
 */
public class ProfessorRepository implements BaseRepository<Professor, String> {
    
    private final Map<String, Professor> professores;
    private long sequencia;
    
    public ProfessorRepository() {
        this.professores = new HashMap<>();
        this.sequencia = 1;
    }
    
    @Override
    public Professor save(Professor professor) {
        if (professor.getRegistro() == null || professor.getRegistro().isEmpty()) {
            professor.setRegistro(gerarRegistro());
        }
        professores.put(professor.getRegistro(), professor);
        return professor;
    }
    
    @Override
    public Optional<Professor> findById(String registro) {
        return Optional.ofNullable(professores.get(registro));
    }
    
    @Override
    public List<Professor> findAll() {
        return new ArrayList<>(professores.values());
    }
    
    @Override
    public Professor update(Professor professor) {
        if (professor.getRegistro() != null && professores.containsKey(professor.getRegistro())) {
            professores.put(professor.getRegistro(), professor);
            return professor;
        }
        throw new RuntimeException("Professor não encontrado para atualização: " + professor.getRegistro());
    }
    
    @Override
    public boolean deleteById(String registro) {
        return professores.remove(registro) != null;
    }
    
    @Override
    public boolean existsById(String registro) {
        return professores.containsKey(registro);
    }
    
    @Override
    public long count() {
        return professores.size();
    }
    
    /**
     * Busca professores por especialidade
     * @param especialidade Especialidade do professor
     * @return Lista de professores da especialidade
     */
    public List<Professor> findByEspecialidade(String especialidade) {
        return professores.values().stream()
                .filter(prof -> especialidade.equals(prof.getEspecialidade()))
                .collect(ArrayList::new, ArrayList::add, ArrayList::addAll);
    }
    
    /**
     * Busca professores por nome (busca parcial)
     * @param nome Nome ou parte do nome
     * @return Lista de professores encontrados
     */
    public List<Professor> findByNomeContaining(String nome) {
        return professores.values().stream()
                .filter(prof -> prof.getNome().toLowerCase().contains(nome.toLowerCase()))
                .collect(ArrayList::new, ArrayList::add, ArrayList::addAll);
    }
    
    /**
     * Busca professor por login
     * @param login Login do professor
     * @return Optional do professor encontrado
     */
    public Optional<Professor> findByLogin(String login) {
        return professores.values().stream()
                .filter(prof -> login.equals(prof.getLogin()))
                .findFirst();
    }
    
    /**
     * Gera registro sequencial
     * @return Novo registro
     */
    private String gerarRegistro() {
        return String.format("PROF%04d", sequencia++);
    }
}