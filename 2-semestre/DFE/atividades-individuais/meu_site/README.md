# meu_site

**Disciplina:** DFE - Desenvolvimento Front-End  
**Semestre:** 2º

## Visão geral
Página pessoal em HTML e CSS com cabeçalho, barra de navegação, imagem de destaque, seção "Sobre mim" com lista de interesses e rodapé com assinatura.

## Objetivo
Criar um site de apresentação pessoal praticando estrutura semântica e estilização com CSS.

## Funcionalidades
- Exibir cabeçalho com título de boas-vindas
- Mostrar barra de navegação com links
- Apresentar imagem de destaque, texto sobre o autor e lista de interesses
- Exibir rodapé com assinatura
- Estilizar a página com CSS externo

## Tecnologias e conceitos
- HTML5 semântico (`header`, `nav`, `article`, `section`, `footer`)
- CSS3 (arquivo externo, `object-fit`, `border-radius`, `:hover`)

## Arquivos
| Arquivo | Descrição |
|---|---|
| [`src/meu_site.html`](./src/meu_site.html) | Estrutura da página |
| [`src/estilo.css`](./src/estilo.css) | Estilos da página |
| [`src/hipopotamo_do_bahia.jpeg`](./src/hipopotamo_do_bahia.jpeg) | Imagem de destaque |

## Como rodar

**Requisitos:** navegador web

1. Na raiz do repositório, acesse a pasta do projeto:
   ```bash
   cd 2-semestre/DFE/atividades-individuais/meu_site
   ```
2. Abra o arquivo `src/meu_site.html` no navegador (duplo clique ou arrastando para a janela).

## Limitações conhecidas
- O HTML referencia `hipopotamo do bahia.jpeg` (com espaços), mas o arquivo se chama `hipopotamo_do_bahia.jpeg`; a imagem só aparece se o nome for igualado.
- Os links da navegação apontam para `#`.
- Há erros de digitação no texto ("Portifólio", "Promação") e `lang="en"` em conteúdo em português.
