# SistemaCafe

**Disciplina:** LPA - Lógica de Programação  
**Semestre:** 1º

## Visão geral
Sistema de console em Java para gerenciar pedidos de uma cafeteria. O programa registra os itens do cardápio, aplica descontos, oferece doação para a ONG Zero Fome, processa o pagamento e gera um relatório ao final.

## Objetivo
Combinar menus, repetições aninhadas, descontos e formas de pagamento em um único fluxo de atendimento.

## Funcionalidades
- Registrar o nome do cliente
- Montar pedidos com quantidade de cada item
- Aplicar desconto por quantidade de cookies e desconto progressivo sobre o total
- Oferecer doação opcional de 2% para a ONG Zero Fome
- Receber pagamento em Pix, cartão ou dinheiro, com cálculo de troco
- Permitir vários pedidos em sequência
- Exibir relatório final com total arrecadado e média de doação

## Regras de negócio
**Cardápio**

| Opção | Item | Preço |
|---|---|---|
| 1 | Café expresso | R$ 6,00 |
| 2 | Cappuccino | R$ 9,00 |
| 3 | Pão de queijo | R$ 5,00 |
| 4 | Cookie | R$ 12,00 |

**Descontos** (aplicados nesta ordem)
1. A partir do 4º cookie, cada cookie excedente tem R$ 2,00 de desconto.
2. Total acima de R$ 150,00: 10% de desconto.
3. Total entre R$ 50,00 e R$ 150,00: 5% de desconto.

**Doação:** 2% sobre o valor já com desconto, somado ao total do pedido.

## Tecnologias e conceitos
- Java
- `Scanner`
- `switch`, `if/else`, `while` e `do-while`
- `printf` para formatação de valores

## Arquivos
| Arquivo | Descrição |
|---|---|
| [`src/SistemaCafe.java`](./src/SistemaCafe.java) | Programa completo |

## Como rodar

**Requisitos:** JDK 11 ou superior

1. Na raiz do repositório, acesse a pasta do projeto:
   ```bash
   cd 1-semestre/LPA/atividades-individuais/Sistema-cafe
   ```
2. Compile:
   ```bash
   javac -d out src/*.java
   ```
3. Execute:
   ```bash
   java -cp out SistemaCafe
   ```

## Limitações conhecidas
- A "média de doação" divide o total doado pelo número de pedidos (inclusive os sem doação), não pelo número de doações.
- Só a doação usa `printf`; os demais valores são impressos sem limitar as casas decimais.
