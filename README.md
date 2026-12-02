# Sistema de Biblioteca (POO em Java)

Sistema de gerenciamento de biblioteca desenvolvido em Java aplicando encapsulamento, herança, abstração, polimorfismo, coleções, enum e exceções personalizadas, com interface gráfica em Swing.

## Estrutura de Pacotes
- `modelo`: `ItemAcervo` (abstrata), `Livro`, `Revista`, `DVD`, `TipoUsuario`, `Usuario`, `Emprestimo` e `Biblioteca`.
- `excecoes`: `ItemIndisponivelException`, `LimiteDeEmprestimosException`, `NaoEncontradoException` e `OperacaoInvalidaException`.
- `app`: `TelaBiblioteca` (interface gráfica Swing) e `Main`.

## Funcionalidades
- Cadastro e listagem de itens do acervo (Livro, Revista e DVD), cada um com seu prazo de devolução.
- Cadastro e listagem de usuários (Aluno com limite de 3 itens; Professor com limite de 10 itens).
- Empréstimo com validação de disponibilidade, limite do usuário e cálculo automático da data prevista de devolução.
- Devolução de itens e listagem de empréstimos ativos.

## Como Executar
1. Importe o projeto no Eclipse (ou outra IDE Java).
2. Execute a classe `app.Main` como **Java Application**.