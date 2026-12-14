# Modelagem (TP2)

Os diagramas são escritos em PlantUML (código-fonte em [`diagramas/`](diagramas/)) e exportados em PNG (`img/`).

## 1. Diagrama de classes

![Diagrama de classes](img/classes.png)

- **Herança:** `Membro` (abstrata) é especializada por `Aluno`, `Professor` e `Funcionario`.
- **Composição:** `Livro` é composto por `Exemplar`; `Emprestimo` é composto por `Multa`.
- **Associação:** `Emprestimo` liga `Exemplar` e `Membro`; `Reserva` liga `Livro` e `Membro`.
- **Agregação:** `Biblioteca` mantém as coleções de livros, membros, empréstimos e reservas.

## 2. Diagramas de sequência

| Caso de uso | Diagrama |
|---|---|
| UC01 Realizar empréstimo | ![UC01](img/sequencia-uc01-emprestimo.png) |
| UC02 Registrar devolução | ![UC02](img/sequencia-uc02-devolucao.png) |
| UC03 Solicitar reserva | ![UC03](img/sequencia-uc03-reserva.png) |

## 3. Diagramas de comunicação

| Caso de uso | Diagrama |
|---|---|
| UC01 Realizar empréstimo | ![UC01](img/comunicacao-uc01-emprestimo.png) |
| UC02 Registrar devolução | ![UC02](img/comunicacao-uc02-devolucao.png) |
| UC03 Solicitar reserva | ![UC03](img/comunicacao-uc03-reserva.png) |
