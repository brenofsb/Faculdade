# minhas_favoritas

**Disciplina:** DFE - Desenvolvimento Front-End  
**Semestre:** 2º

## Visão geral
Página estática em HTML que reúne links de sites e conteúdos favoritos do autor (YouTube, Spotify e Crunchyroll), organizados em uma lista numerada com sublistas.

## Objetivo
Praticar links, imagens e listas ordenadas e aninhadas em HTML.

## Funcionalidades
- Exibir título, texto de apresentação e imagem ilustrativa
- Listar sites favoritos com links
- Agrupar conteúdos favoritos de cada site em sublistas

## Tecnologias e conceitos
- HTML5
- Links (`a`), imagens (`img`) e listas (`ol`, `ul`, `li`)

## Arquivos
| Arquivo | Descrição |
|---|---|
| [`src/minhas_favoritas.html`](./src/minhas_favoritas.html) | Página completa (sem CSS) |

## Como rodar

**Requisitos:** navegador web com acesso à internet

1. Na raiz do repositório, acesse a pasta do projeto:
   ```bash
   cd 2-semestre/DFE/atividades-individuais/minhas_favoritas
   ```
2. Abra o arquivo `src/minhas_favoritas.html` no navegador (duplo clique ou arrastando para a janela).

## Limitações conhecidas
- A imagem é carregada de um endereço externo e some se o link sair do ar.
- O `<h3>` está dentro do `<ol>` e as sublistas `<ul>` ficam fora dos `<li>`, o que não é HTML válido.
- A página não tem CSS.
