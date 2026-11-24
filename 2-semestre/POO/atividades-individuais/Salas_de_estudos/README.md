# Sala_de_estudo

**Disciplina:** POO - Programação Orientada a Objetos  
**Semestre:** 2º

## Visão geral
Aplicação de console em Java para gerenciar salas de estudo de uma instituição. É possível registrar entrada e saída de pessoas, consultar ocupação, ligar o projetor das salas multimídia e cadastrar novas salas. Cada tipo de sala tem regras próprias de entrada.

## Objetivo
Praticar classe abstrata, interface, polimorfismo, exceção personalizada e membros estáticos.

## Funcionalidades
- Registrar entrada e saída de pessoas em uma sala
- Consultar identificação, capacidade, ocupação e vagas livres
- Ligar o projetor das salas multimídia
- Alterar o tempo máximo de permanência (comum a todas as salas)
- Consultar informações gerais (tempo máximo e total de salas criadas)
- Cadastrar novas salas dos três tipos
- Tratar entradas inválidas e operações recusadas sem encerrar o programa

## Regras de negócio
| Tipo de sala | Regra de entrada | Extra |
|---|---|---|
| Silenciosa | Uma pessoa por vez | — |
| Multimídia | Sem restrição além das vagas | Projetor (só liga com alguém na sala e se estiver desligado) |
| Laboratório | Até 3 pessoas por vez | — |

- A capacidade deve ser positiva e a quantidade de entrada ou saída deve ser maior que zero.
- Não é possível entrar além das vagas livres nem sair mais pessoas do que as presentes.
- Tempo máximo de permanência: entre 30 e 180 minutos (padrão: 60).
- Salas criadas ao iniciar: `Silenciosa 1` (2 vagas), `Multimidia 1` (4) e `Laboratorio 1` (4).

## Tecnologias e conceitos
- Java 11 ou superior
- Classe abstrata (`SalaEstudo`) e método abstrato `validEntrar`
- Herança e polimorfismo
- Interface (`ComProjetor`) e `instanceof`
- Exceção verificada personalizada (`OperacaoSalaException`)
- Atributos e métodos `static`
- `ArrayList`

## Arquivos
| Arquivo | Descrição |
|---|---|
| [`src/Main.java`](./src/Main.java) | Menu e fluxo principal |
| [`src/SalaEstudo.java`](./src/SalaEstudo.java) | Classe abstrata com regras comuns |
| [`src/SalaSilenciosa.java`](./src/SalaSilenciosa.java) | Sala com entrada de uma pessoa por vez |
| [`src/SalaMultimidia.java`](./src/SalaMultimidia.java) | Sala com projetor |
| [`src/SalaLaboratorio.java`](./src/SalaLaboratorio.java) | Sala com limite de 3 pessoas por entrada |
| [`src/ComProjetor.java`](./src/ComProjetor.java) | Interface para salas com projetor |
| [`src/OperacaoSalaException.java`](./src/OperacaoSalaException.java) | Exceção para operações recusadas |

## Como rodar

**Requisitos:** JDK 11 ou superior

1. Na raiz do repositório, acesse a pasta do projeto:
   ```bash
   cd 2-semestre/POO/atividades-individuais/sala_de_estudo
   ```
2. Compile:
   ```bash
   javac -d out src/*.java
   ```
3. Execute:
   ```bash
   java -cp out Main
   ```

## Limitações conhecidas
- O tempo máximo é apenas armazenado e consultado; não há controle real do tempo de permanência.
- O projetor não pode ser desligado e continua ligado se a sala esvaziar.
