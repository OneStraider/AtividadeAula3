API Biblioteca - Atualizações Implementadas

Alterações e Novos Endpoints Adicionados

1. Implementação do método PUT (Update)
Foram adicionados endpoints para atualização completa de registros:
- PUT /api/livros/{id}
- PUT /api/autores/{id}
Permite atualizar os dados de um livro ou autor existente.
---
2. Buscar livros por autor
Novo endpoint:
- GET /api/livros/autor?autor=NomeDoAutor
Permite filtrar livros pelo nome do autor.
---
3. Listar apenas livros disponíveis
Novo endpoint:
- GET /api/livros/disponiveis
Retorna apenas os livros que estão disponíveis.
---
4. Alterar disponibilidade do livro
Novo endpoint:
- PUT /api/livros/{id}/disponibilidade?disponivel=true
Permite alterar apenas o status de disponibilidade de um livro.
---
5. Tratamento Global de Exceções
Foi adicionada a classe:
- GlobalExceptionHandler
Utilizando @ControllerAdvice para padronizar as respostas de erro da API.
Agora os erros retornam JSON estruturado contendo:
- timestamp
- status
- mensagem de erro
---
