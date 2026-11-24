# Media40alunos

**Disciplina:** LPA - Lógica de Programação  
**Semestre:** 1º

## Visão geral
Programa de console em Java que lê três notas de cada um dos 40 alunos, calcula a média, informa a situação do aluno e, ao final, mostra quantos foram aprovados e a média geral da turma.

## Objetivo
Praticar o laço `for` com acumuladores, contadores e classificação por faixa de valores.

## Funcionalidades
- Ler três notas por aluno
- Calcular a média aritmética
- Classificar cada aluno
- Contar os aprovados
- Calcular e exibir a média geral da turma

## Regras de negócio
| Média | Situação exibida pelo programa |
|---|---|
| 6 ou mais | Aprovado |
| Maior que 4 e menor que 6 | Reprovado |
| 4 ou menos | Recuperação |

## Tecnologias e conceitos
- Java
- `Scanner`
- `for`, `if / else if / else`
- Acumuladores e contadores

## Arquivos
| Arquivo | Descrição |
|---|---|
| [`src/Media40alunos.java`](./src/Media40alunos.java) | Programa completo |

## Como rodar

**Requisitos:** JDK 11 ou superior

1. Na raiz do repositório, acesse a pasta do projeto:
   ```bash
   cd 1-semestre/LPA/atividades-individuais/media-de-40-alunos
   ```
2. Compile:
   ```bash
   javac -d out src/*.java
   ```
3. Execute:
   ```bash
   java -cp out Media40alunos
   ```

## Limitações conhecidas
- As faixas de "Recuperação" e "Reprovado" estão invertidas em relação ao uso comum (abaixo de 4 reprovado, entre 4 e 6 recuperação).
- Não há validação do intervalo das notas.
