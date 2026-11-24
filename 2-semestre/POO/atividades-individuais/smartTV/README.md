# SmartTV

**Disciplina:** POO - Programação Orientada a Objetos  
**Semestre:** 2º

## Visão geral
Aplicação de console em Java que simula o controle de televisões comuns e Smart TVs. O usuário escolhe uma TV no menu principal e controla suas funções em um menu próprio. Há duas Smart TVs (sala e quarto) e uma TV comum (varanda).

## Objetivo
Praticar herança, sobrescrita de métodos, encapsulamento e interação entre objetos.

## Funcionalidades
- Ligar e desligar a TV
- Alterar o canal entre os canais válidos
- Aumentar e diminuir o volume respeitando os limites
- Conectar e desconectar as Smart TVs com login e senha
- Alternar entre os modos TV e streaming
- Alterar login e senha da Smart TV

## Regras de negócio
- Canais válidos: `1`, `3`, `5`, `7` e `11`. Volume entre `0` e `100`.
- Credenciais iniciais das Smart TVs: login `123456` e senha `987654`.
- Ao ligar a Smart TV, o modo volta para TV; ao desligar, ela é desconectada.
- No modo streaming não é possível trocar de canal.
- Login e senha só podem ser alterados com a TV ligada e conectada, e não podem ser vazios.

## Tecnologias e conceitos
- Java 11 ou superior
- Herança (`SmartTv extends TV`) e `@Override`
- Encapsulamento (atributos privados e métodos de consulta)
- Aplicação de console

## Arquivos
| Arquivo | Descrição |
|---|---|
| [`src/Main.java`](./src/Main.java) | Menus e fluxo principal |
| [`src/TV.java`](./src/TV.java) | Funcionalidades de uma TV comum |
| [`src/SmartTv.java`](./src/SmartTv.java) | Funcionalidades adicionais da Smart TV |

## Como rodar

**Requisitos:** JDK 11 ou superior

1. Na raiz do repositório, acesse a pasta do projeto:
   ```bash
   cd 2-semestre/POO/atividades-individuais/smartTV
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
- O `input.close()` no final de `menuTV` fecha a entrada padrão; depois de usar a TV da varanda, escolher outra TV causa erro.
- O modo streaming pode ser ativado mesmo com a Smart TV desconectada.
