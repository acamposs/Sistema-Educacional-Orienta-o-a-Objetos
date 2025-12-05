/*
-- -------------------< SISTEMA DE GESTÃO EDUCACIONAL > -----------------------
--
--                      REPOSITORY TURMA
--
-- Data Criacao ...........: 03/12/2025
-- Autor(es) ..............: Amanda Alves Campos
-- RA ....................: 25616101-5
-- Curso .................: Superior de Tecnologia em Análise e Desenvolvimento de Sistemas
-- Disciplina ............: Imersão Profissional: Aplicando Orientação a Objetos
-- Módulo ................: 54-2025
--
-- PROJETO => Sistema de Gestão Educacional (SGE) - EduConnect
--         => Repository para gerenciamento de dados das turmas em memória
--
-- Ultimas Alteracoes
-- 03/12/2025 => Criação do TurmaRepository para Fase 7. (arquitetura em camadas)
-- --------------------------------------------------------------------------
*/
package com.educonnect.sge.repository;

import com.educonnect.sge.model.Turma;
import java.util.*;

/**
 * Repository para gerenciamento de dados das turmas.
 * Implementa armazenamento em memória com operações CRUD.
 */
public class TurmaRepository implements BaseRepository<Turma, String> {
    
    private final Map<String, Turma> turmas;
    private long sequencia;
    
    public TurmaRepository() {
        this.turmas = new HashMap<>();
        this.sequencia = 1;
    }
    
    @Override
    public Turma save(Turma turma) {
        if (turma.getCodigo() == null || turma.getCodigo().isEmpty()) {
            turma.setCodigo(gerarCodigo());
        }
        turmas.put(turma.getCodigo(), turma);
        return turma;
    }
    
    @Override
    public Optional<Turma> findById(String codigo) {
        return Optional.ofNullable(turmas.get(codigo));
    }
    
    @Override
    public List<Turma> findAll() {
        return new ArrayList<>(turmas.values());
    }
    
    @Override
    public Turma update(Turma turma) {
        if (turma.getCodigo() != null && turmas.containsKey(turma.getCodigo())) {
            turmas.put(turma.getCodigo(), turma);
            return turma;
        }
        throw new RuntimeException("Turma não encontrada para atualização: " + turma.getCodigo());
    }
    
    @Override
    public boolean deleteById(String codigo) {
        return turmas.remove(codigo) != null;
    }
    
    @Override
    public boolean existsById(String codigo) {
        return turmas.containsKey(codigo);
    }
    
    @Override
    public long count() {
        return turmas.size();
    }
    
    /**
     * Busca turmas por professor
     * @param professorRegistro Registro do professor
     * @return Lista de turmas do professor
     */
    public List<Turma> findByProfessor(String professorRegistro) {
        return turmas.values().stream()
                .filter(turma -> turma.getProfessor() != null && 
                        professorRegistro.equals(turma.getProfessor().getRegistro()))
                .collect(ArrayList::new, ArrayList::add, ArrayList::addAll);
    }
    
    /**
     * Busca turmas por curso
     * @param cursoCodigo Código do curso
     * @return Lista de turmas do curso
     */
    public List<Turma> findByCurso(String cursoCodigo) {
        return turmas.values().stream()
                .filter(turma -> turma.getCurso() != null && 
                        cursoCodigo.equals(turma.getCurso().getCodigo()))
                .collect(ArrayList::new, ArrayList::add, ArrayList::addAll);
    }
    
    /**
     * Busca turmas que contém um aluno específico
     * @param alunoMatricula Matrícula do aluno
     * @return Lista de turmas do aluno
     */
    public List<Turma> findByAluno(String alunoMatricula) {
        return turmas.values().stream()
                .filter(turma -> turma.getListaAlunos().stream()
                        .anyMatch(aluno -> alunoMatricula.equals(aluno.getMatricula())))
                .collect(ArrayList::new, ArrayList::add, ArrayList::addAll);
    }
    
    /**
     * Gera código sequencial para turma
     * @return Novo código
     */
    private String gerarCodigo() {
        return String.format("TUR%04d", sequencia++);
    }
}