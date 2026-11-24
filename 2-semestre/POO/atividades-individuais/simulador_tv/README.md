# Simulador_tv

**Disciplina:** POO - Programação Orientada a Objetos  
**Semestre:** 2º

## Visão geral
Programa de console em Java que simula o controle de cinco televisões. Cada TV tem estado (ligada ou desligada), canal e volume próprios, controlados de forma independente por um menu.

## Objetivo
Praticar matrizes e métodos estáticos para controlar o estado de vários aparelhos. O projeto usa abordagem procedural, sem classes próprias.

## Funcionalidades
- Escolher uma entre cinco TVs
- Ligar e desligar a TV
- Alterar o canal entre os canais válidos
- Aumentar e diminuir o volume respeitando os limites
- Exibir o status da TV a cada ação

## Regras de negócio
- Todas as TVs começam desligadas, no canal 1 e com volume 0.
- Canais válidos: `1`, `3`, `5`, `7` e `11`.
- Volume entre `0` e `100`.
- Canal e volume só podem ser alterados com a TV ligada.

## Tecnologias e conceitos
- Java
- `int[][]` (cada linha guarda: status, canal e volume)
- Métodos estáticos
- `switch`, `do-while`

## Arquivos
| Arquivo | Descrição |
|---|---|
| [`src/Simulador_tv.java`](./src/Simulador_tv.java) | Menus, matriz de estado e métodos de controle |

## Como rodar

**Requisitos:** JDK 11 ou superior

1. Na raiz do repositório, acesse a pasta do projeto:
   ```bash
   cd 2-semestre/POO/atividades-individuais/simulador_tv
   ```
2. Compile:
   ```bash
   javac -d out src/*.java
   ```
3. Execute:
   ```bash
   java -cp out Simulador_tv
   ```
