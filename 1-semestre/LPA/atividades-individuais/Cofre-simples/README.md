# Cofre_Simples

**Disciplina:** LPA - Lógica de Programação  
**Semestre:** 1º

## Visão geral
Programa de console em Java que simula um cofre digital. Primeiro define-se a senha do cofre; depois o programa pede a senha repetidamente até que ela seja digitada corretamente.

## Objetivo
Praticar o laço `while` com condição de parada baseada na entrada do usuário.

## Funcionalidades
- Definir a senha do cofre
- Solicitar a senha em loop
- Exibir mensagem de erro para senha incorreta
- Conceder acesso quando a senha estiver correta

## Tecnologias e conceitos
- Java
- `Scanner`
- `while` e `if`

## Arquivos
| Arquivo | Descrição |
|---|---|
| [`src/Cofre_Simples.java`](./src/Cofre_Simples.java) | Programa completo |

## Como rodar

**Requisitos:** JDK 11 ou superior

1. Na raiz do repositório, acesse a pasta do projeto:
   ```bash
   cd 1-semestre/LPA/atividades-individuais/Cofre-simples
   ```
2. Compile:
   ```bash
   javac -d out src/*.java
   ```
3. Execute:
   ```bash
   java -cp out Cofre_Simples
   ```

## Limitações conhecidas
- A senha é um número inteiro (`int`); texto causa erro de execução.
- Não há limite de tentativas.
