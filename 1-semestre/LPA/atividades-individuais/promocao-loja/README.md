# promocao_loja

**Disciplina:** LPA - Lógica de Programação  
**Semestre:** 1º

## Visão geral
Programa de console em Java que simula uma promoção de loja. O usuário informa a categoria do cliente e o programa aplica o desconto sobre uma compra de valor fixo (R$ 300,00).

## Objetivo
Praticar o `switch` com `String` e o cálculo de desconto percentual.

## Funcionalidades
- Ler a categoria do cliente (sem diferenciar maiúsculas de minúsculas)
- Aplicar o desconto correspondente
- Exibir o valor final da compra

## Regras de negócio
| Categoria | Desconto |
|---|---|
| `VIP` | 20% |
| `COMUM` | 10% |
| `NOVO` | 5% |

## Tecnologias e conceitos
- Java
- `Scanner`
- `switch` com `String`
- Operações matemáticas

## Arquivos
| Arquivo | Descrição |
|---|---|
| [`src/promocao_loja.java`](./src/promocao_loja.java) | Programa completo |

## Como rodar

**Requisitos:** JDK 11 ou superior

1. Na raiz do repositório, acesse a pasta do projeto:
   ```bash
   cd 1-semestre/LPA/atividades-individuais/promocao-loja
   ```
2. Compile:
   ```bash
   javac -d out src/*.java
   ```
3. Execute:
   ```bash
   java -cp out promocao_loja
   ```

## Limitações conhecidas
- Falta `break` no caso `COMUM`: o cliente recebe 10% e, em seguida, também os 5% de `NOVO` (cerca de 14,5% no total).
- Categoria inexistente não gera aviso; o valor segue sem desconto.
