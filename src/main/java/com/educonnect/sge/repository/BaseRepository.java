/*
-- -------------------< SISTEMA DE GESTÃO EDUCACIONAL > -----------------------
--
--                      INTERFACE BASE REPOSITORY
--
-- Data Criacao ...........: 03/12/2025
-- Autor(es) ..............: Amanda Alves Campos
-- RA ....................: 25616101-5
-- Curso .................: Superior de Tecnologia em Análise e Desenvolvimento de Sistemas
-- Disciplina ............: Imersão Profissional: Aplicando Orientação a Objetos
-- Módulo ................: 54-2025
--
-- PROJETO => Sistema de Gestão Educacional (SGE) - EduConnect
--         => Interface base para repositórios com operações CRUD
--
-- Ultimas Alteracoes
-- 03/12/2025 => Criação da interface BaseRepository para Fase 7. (arquitetura em camadas)
-- --------------------------------------------------------------------------
*/
package com.educonnect.sge.repository;

import java.util.List;
import java.util.Optional;

/**
 * Interface base para repositórios com operações CRUD genéricas.
 * @param <T> Tipo da entidade
 * @param <ID> Tipo do identificador
 */
public interface BaseRepository<T, ID> {
    
    /**
     * Salva uma entidade
     * @param entity Entidade a ser salva
     * @return Entidade salva
     */
    T save(T entity);
    
    /**
     * Busca uma entidade por ID
     * @param id Identificador da entidade
     * @return Optional da entidade encontrada
     */
    Optional<T> findById(ID id);
    
    /**
     * Busca todas as entidades
     * @return Lista de todas as entidades
     */
    List<T> findAll();
    
    /**
     * Atualiza uma entidade
     * @param entity Entidade a ser atualizada
     * @return Entidade atualizada
     */
    T update(T entity);
    
    /**
     * Remove uma entidade por ID
     * @param id Identificador da entidade
     * @return true se removida com sucesso
     */
    boolean deleteById(ID id);
    
    /**
     * Verifica se uma entidade existe
     * @param id Identificador da entidade
     * @return true se existe
     */
    boolean existsById(ID id);
    
    /**
     * Conta o número total de entidades
     * @return Número total de entidades
     */
    long count();
}