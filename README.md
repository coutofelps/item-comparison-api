# Comparação de Itens - API v2

## Problema

API back-end RESTful para comparação de produtos, desenvolvida como teste técnico para desenvolvedor no Mercado Livre.

## Requisitos Funcionais

- **Endpoint de comparação**: retorna detalhes de múltiplos itens lado a lado.
- **Modelo de produto** com atributos base: ID, nome, descrição, preço, tamanho, peso, cor, URL da imagem, avaliação.
- **Especificações especializadas** por categoria (ex.: smartphone inclui bateria, câmera, memória, armazenamento, marca, modelo, SO).
- **Filtragem de campos**: o usuário pode selecionar quais campos comparar, ignorando os demais.

## Requisitos Não Funcionais

- Tratamento de erros com respostas claras.
- Testes automatizados.
- Documentação da API.
- Comentários inline explicando a lógica.
- Persistência simulada (JSON/CSV ou banco em memória como H2/SQLite).

## Stack

Livre escolha de tecnologia/framework back-end.

## Endpoints Planejados

| Método | Rota | Descrição |
|--------|------|-----------|
| `GET` | `/api/products` | Lista todos os produtos |
| `GET` | `/api/products/{id}` | Detalhes de um produto |
| `GET` | `/api/products/compare?ids=1,2,3&fields=name,price,color` | Compara produtos selecionados, filtrando campos |

## Decisões Arquiteturais

_A definir após escolha da stack e início da implementação._
