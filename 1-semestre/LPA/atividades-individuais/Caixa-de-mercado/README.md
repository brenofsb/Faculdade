# Caixa_de_mercado

**Disciplina:** LPA - Lógica de Programação  
**Semestre:** 1º

## Visão geral
Programa de console em Java que simula um caixa de mercado. O usuário digita o código de cada produto, o programa informa a categoria, soma o valor e exibe o total da compra ao encerrar.

## Objetivo
Praticar `switch`, condicionais e laço `do-while` com acumulador de valores.

## Funcionalidades
- Registrar produtos por código até o usuário digitar `0`
- Identificar a categoria do produto
- Rejeitar códigos inválidos
- Acumular o valor da compra
- Exibir o total final ou "Compra cancelada" se nada foi registrado

## Regras de negócio
| Código | Categoria | Valor adicionado |
|---|---|---|
| `1`, `2`, `3`, `4` | Alimento perecível | R$ 8,75 |
| `5`, `6` | Vestuário | R$ 69,90 |
| `7` | Higiene pessoal | R$ 4,90 |
| `0` | Encerrar | — |

## Tecnologias e conceitos
- Java 14 ou superior (usa `case 1, 2, 3, 4:`)
- `Scanner`
- `switch`, `if` e `do-while`

## Arquivos
| Arquivo | Descrição |
|---|---|
| [`src/Caixa_de_mercado.java`](./src/Caixa_de_mercado.java) | Programa completo |

## Como rodar

**Requisitos:** JDK 14 ou superior

1. Na raiz do repositório, acesse a pasta do projeto:
   ```bash
   cd 1-semestre/LPA/atividades-individuais/Caixa-de-mercado
   ```
2. Compile:
   ```bash
   javac -d out src/*.java
   ```
3. Execute:
   ```bash
   java -cp out Caixa_de_mercado
   ```

## Limitações conhecidas
- O contador "n° produto" também avança quando o código é inválido, então a numeração pula valores.
- O total é impresso sem formatação de casas decimais.
