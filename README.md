# Sistema de Gestão de Biblioteca Universitária

**Aluno:** Igor Thiago Alves Oliveira
**Disciplina:** GRLADSR1C2-N2-L1 | **Entrega:** TP2

Projeto de bloco: sistema de biblioteca que evolui de um programa standalone (CLI) para um serviço web com persistência, API e autenticação (Java).

## Estado atual (TP2)

- Modelagem em UML: diagrama de classes, três diagramas de sequência e três de comunicação.
- Implementação orientada a objetos com herança, polimorfismo, tratamento de exceções e coleções.
- Relatório de rastreabilidade entre modelo e código.

## Documentação

| Documento                                                    | Conteúdo                                                  |
| ------------------------------------------------------------ | --------------------------------------------------------- |
| [docs/requisitos.md](docs/requisitos.md)                     | Requisitos funcionais, não funcionais e regras de negócio |
| [docs/casos-de-uso.md](docs/casos-de-uso.md)                 | Diagrama e especificação dos casos de uso (TP1)           |
| [docs/justificativa-escopo.md](docs/justificativa-escopo.md) | Recorte, itens adiados e suposições                       |
| [docs/modelagem.md](docs/modelagem.md)                       | Diagrama de classes, sequência e comunicação (TP2)        |
| [docs/rastreabilidade.md](docs/rastreabilidade.md)           | Relatório modelo-código e divergências (TP2)              |

## Estrutura

```
src/main/java/br/edu/biblioteca/
├── app/        Main (menu CLI)
├── model/      Livro, Exemplar, Membro (Aluno, Professor, Funcionario), Emprestimo, Multa, Reserva
├── service/    Biblioteca (regras de negócio)
└── exception/  BibliotecaException e subclasses
```

## Como executar

Requisitos: JDK 21 (LTS). Na raiz do repositório:

```bash
javac -encoding UTF-8 -d out -sourcepath src/main/java src/main/java/br/edu/biblioteca/app/Main.java
java -cp out br.edu.biblioteca.app.Main
```

Ou abra o projeto no IntelliJ IDEA e execute a classe `br.edu.biblioteca.app.Main`.

O programa já inicia com livros, exemplares e membros de teste (matrículas 2024001, P100 e F200; exemplares PAT-001 a PAT-004).

## Links

- Vídeo: https://youtu.be/IB5XWQvMw50?si=yfN8gssDRehpS-f-
