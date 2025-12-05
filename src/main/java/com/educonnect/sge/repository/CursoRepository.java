/*
-- -------------------< SISTEMA DE GESTÃO EDUCACIONAL > -----------------------
--
--                      REPOSITORY CURSO
--
-- Data Criacao ...........: 03/12/2025
-- Autor(es) ..............: Amanda Alves Campos
-- RA ....................: 25616101-5
-- Curso .................: Superior de Tecnologia em Análise e Desenvolvimento de Sistemas
-- Disciplina ............: Imersão Profissional: Aplicando Orientação a Objetos
-- Módulo ................: 54-2025
--
-- PROJETO => Sistema de Gestão Educacional (SGE) - EduConnect
--         => Repository para gerenciamento de dados dos cursos em memória
--
-- Ultimas Alteracoes
-- 03/12/2025 => Criação do CursoRepository para Fase 7. (arquitetura em camadas)
-- --------------------------------------------------------------------------
*/
package com.educonnect.sge.repository;

import com.educonnect.sge.model.Curso;
import java.util.*;

/**
 * Repository para gerenciamento de dados dos cursos.
 * Implementa armazenamento em memória com operações CRUD.
 */
public class CursoRepository implements BaseRepository<Curso, String> {
    
    private final Map<String, Curso> cursos;
    private long sequencia;
    
    public CursoRepository() {
        this.cursos = new HashMap<>();
        this.sequencia = 1;
    }
    
    @Override
    public Curso save(Curso curso) {
        if (curso.getCodigo() == null || curso.getCodigo().isEmpty()) {
            curso.setCodigo(gerarCodigo());
        }
        cursos.put(curso.getCodigo(), curso);
        return curso;
    }
    
    @Override
    public Optional<Curso> findById(String codigo) {
        return Optional.ofNullable(cursos.get(codigo));
    }
    
    @Override
    public List<Curso> findAll() {
        return new ArrayList<>(cursos.values());
    }
    
    @Override
    public Curso update(Curso curso) {
        if (curso.getCodigo() != null && cursos.containsKey(curso.getCodigo())) {
            cursos.put(curso.getCodigo(), curso);
            return curso;
        }
        throw new RuntimeException("Curso não encontrado para atualização: " + curso.getCodigo());
    }
    
    @Override
    public boolean deleteById(String codigo) {
        return cursos.remove(codigo) != null;
    }
    
    @Override
    public boolean existsById(String codigo) {
        return cursos.containsKey(codigo);
    }
    
    @Override
    public long count() {
        return cursos.size();
    }
    
    /**
     * Busca cursos por nome (busca parcial)
     * @param nome Nome ou parte do nome
     * @return Lista de cursos encontrados
     */
    public List<Curso> findByNomeContaining(String nome) {
        return cursos.values().stream()
                .filter(curso -> curso.getNome().toLowerCase().contains(nome.toLowerCase()))
                .collect(ArrayList::new, ArrayList::add, ArrayList::addAll);
    }
    
    /**
     * Busca cursos por faixa de carga horária
     * @param minHoras Carga horária mínima
     * @param maxHoras Carga horária máxima
     * @return Lista de cursos encontrados
     */
    public List<Curso> findByCargaHorariaBetween(int minHoras, int maxHoras) {
        return cursos.values().stream()
                .filter(curso -> curso.getCargaHoraria() >= minHoras && curso.getCargaHoraria() <= maxHoras)
                .collect(ArrayList::new, ArrayList::add, ArrayList::addAll);
    }
    
    /**
     * Busca cursos por tipo (classe)
     * @param tipo Classe do curso
     * @return Lista de cursos do tipo especificado
     */
    public List<Curso> findByTipo(Class<? extends Curso> tipo) {
        return cursos.values().stream()
                .filter(tipo::isInstance)
                .collect(ArrayList::new, ArrayList::add, ArrayList::addAll);
    }
    
    /**
     * Gera código sequencial
     * @return Novo código
     */
    private String gerarCodigo() {
        return String.format("CUR%04d", sequencia++);
    }
}