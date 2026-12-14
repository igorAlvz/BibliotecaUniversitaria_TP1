# Sistema de Gestão de Biblioteca Universitária

**Aluno:** Igor Thiago Alves Oliveira
**Disciplina:** GRLADSR1C2-N2-L1 | **Entrega:** TP1 | **Data:** 16/11/2026

Projeto de bloco: sistema de biblioteca que evolui de um programa standalone (CLI) para um serviço web com persistência, API e autenticação (Java).

## Estado atual (TP1)

- Levantamento de requisitos e casos de uso (somente análise e modelagem).
- Programa standalone simples em Java, sem orientação a objetos, com menu no terminal (consulta de livros, simulação de empréstimo, prazo e multa).

## Documentação

| Documento | Conteúdo |
|---|---|
| [docs/requisitos.md](docs/requisitos.md) | Requisitos funcionais, não funcionais e regras de negócio |
| [docs/casos-de-uso.md](docs/casos-de-uso.md) | Diagrama UML e especificação dos casos de uso |
| [docs/justificativa-escopo.md](docs/justificativa-escopo.md) | Recorte do TP1, itens adiados e suposições |

## Como executar

Requisitos: JDK 21 (LTS).

Na raiz do repositório, rode:

```bash
javac -d out src/Main.java
java -cp out Main
```

Ou abra o projeto no IntelliJ IDEA e execute a classe `Main`.



## Links

- Vídeo: https://drive.google.com/file/d/1Xn_ewKvqe9NQIS3iPUqORANXwV125NTD/view?usp=sharing
- Diagrama de casos de uso: https://drive.google.com/file/d/1XGS7i7m8h4LMjV531GoT6SQV6g7fvuss/view?usp=sharing
