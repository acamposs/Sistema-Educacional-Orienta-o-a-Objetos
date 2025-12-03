# Sistema de Gestão Educacional (SGE) - EduConnect

**Desenvolvido por:** Amanda Alves Campos  
**RA:** 25616101-5  
**Curso:** Superior de Tecnologia em Análise e Desenvolvimento de Sistemas  
**Data:** 02 de dezembro de 2025  
**Disciplina:** Imersão Profissional: Aplicando Orientação a Objetos  
**Módulo:** 54-2025  

## Descrição do Projeto

Sistema de Gestão Educacional desenvolvido para a startup EduConnect, implementado em Java com programação orientada a objetos. O sistema permite o gerenciamento completo de:

- Alunos
- Professores  
- Cursos
- Turmas
- Notas
- Relatórios

## Estrutura do Projeto

```
src/
├── main/
│   └── java/
│       └── com/
│           └── educonnect/
│               └── sge/
│                   ├── model/          # Classes de entidade (Aluno, Professor, Curso, etc.)
│                   ├── service/        # Classes de serviço (lógica de negócio)
│                   ├── util/           # Classes utilitárias
│                   └── Main.java       # Classe principal
```

## Fases do Desenvolvimento

O projeto será implementado em fases incrementais:

- [x] **Fase 1: Estruturas básicas e cadastros** ✅
  - Classe Aluno (nome, matrícula, curso)
  - Classe Professor (nome, especialidade, registro) 
  - Classe Curso (nome, código, cargaHoraria)
  - Construtores, getters e setters
  - Instanciação e validação de objetos

- [ ] Fase 2: Relacionamentos e funcionalidades avançadas  
- [ ] Fase 3: Relatórios e persistência
- [ ] Fase 4: Interface e melhorias

## Como Executar

```bash
# Compilar o projeto
javac -d bin src/main/java/com/educonnect/sge/*.java src/main/java/com/educonnect/sge/model/*.java src/main/java/com/educonnect/sge/service/*.java

# Executar o sistema
java -cp bin com.educonnect.sge.Main
```

## Tecnologias

- Java (versão 8+)
- Programação Orientada a Objetos
- Collections Framework
- Tratamento de Exceções