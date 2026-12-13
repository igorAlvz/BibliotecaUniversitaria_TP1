# Requisitos

## 1. Contexto

Sistema que gerencia o acervo de uma biblioteca universitária (livros e exemplares físicos), os membros (alunos, professores e funcionários) e o ciclo de empréstimo, devolução, reserva e multa por atraso.

**Atores:** Membro e Bibliotecário/Administrador.

## 2. Regras de negócio

| Código | Regra | Origem |
|---|---|---|
| RN01 | O prazo padrão de empréstimo é de 14 dias. | Especificação |
| RN02 | A multa por atraso é cobrada por dia corrido. | Especificação |
| RN03 | Um membro pode ter no máximo 3 empréstimos ativos simultâneos. | Especificação |
| RN04 | Um exemplar só pode ser reservado se já estiver emprestado no momento da reserva. | Especificação |

## 3. Requisitos funcionais

| Código | Descrição | Origem | Prioridade |
|---|---|---|---|
| RF01 | O sistema deve permitir consultar os livros do acervo por título, autor ou ISBN. | UC03 | Alta |
| RF02 | O sistema deve permitir ao bibliotecário cadastrar livros (título, autor e ISBN). | Especificação | Alta |
| RF03 | O sistema deve permitir ao bibliotecário cadastrar exemplares (código de patrimônio e estado de conservação), vinculados a um livro. | Especificação | Alta |
| RF04 | O sistema deve permitir ao bibliotecário cadastrar membros (nome, matrícula e tipo: aluno, professor ou funcionário). | Especificação | Alta |
| RF05 | O sistema deve permitir ao membro solicitar o empréstimo de um exemplar. | UC01 | Alta |
| RF06 | O sistema deve permitir ao bibliotecário registrar o empréstimo, definindo a data de retirada e o prazo de devolução de 14 dias (RN01). | UC01, RN01 | Alta |
| RF07 | O sistema deve permitir ao bibliotecário registrar a devolução de um exemplar. | UC02 | Alta |
| RF08 | O sistema deve identificar atraso comparando a data de devolução com o prazo do empréstimo. | UC02 | Alta |
| RF09 | O sistema deve calcular a multa multiplicando os dias corridos de atraso pelo valor diário (RN02). | UC02, RN02 | Alta |
| RF10 | O sistema deve permitir ao bibliotecário aplicar a multa calculada ao membro. | Especificação | Média |
| RF11 | O sistema deve impedir novo empréstimo quando o membro já possuir 3 empréstimos ativos (RN03). | UC01, RN03 | Alta |
| RF12 | O sistema deve permitir consultar os empréstimos ativos de um membro. | RF11 | Média |
| RF13 | O sistema deve permitir ao membro solicitar a reserva de um livro. | UC03 | Média |
| RF14 | O sistema deve permitir a reserva apenas se nenhum exemplar do livro estiver disponível (RN04). | UC03, RN04 | Média |
| RF15 | O sistema deve registrar cada reserva com livro, membro e data da reserva. | UC03 | Média |

## 4. Requisitos não funcionais

| Código | Categoria | Descrição |
|---|---|---|
| RNF01 | Restrição técnica | O sistema deve ser desenvolvido em Java. |
| RNF02 | Restrição técnica | O desenvolvimento deve usar o JDK 21 (LTS). |
| RNF03 | Restrição técnica | O ambiente de desenvolvimento deve ser o IntelliJ IDEA Community Edition. |
| RNF04 | Restrição técnica | A primeira versão deve funcionar como programa standalone. |
| RNF05 | Restrição técnica | A primeira versão deve usar interface de linha de comando (CLI). |
| RNF06 | Usabilidade | O menu CLI deve exibir mensagem clara para entradas inválidas, sem encerrar o programa. |
| RNF07 | Usabilidade | Toda operação deve informar ao usuário se foi concluída ou o motivo da recusa. |
| RNF08 | Desempenho | A consulta ao acervo de teste deve responder em até 1 segundo. |
| RNF09 | Manutenibilidade | O código deve ser organizado em pacotes e classes de responsabilidade única a partir do TP2. |
| RNF10 | Evolução | O projeto deve permitir evolução gradual para aplicação web com persistência, API e autenticação. |

## 5. Mapeamento com a versão anterior do documento

| Antes | Agora | Observação |
|---|---|---|
| RF01 a RF04 | RF01 a RF04 | Detalhados |
| RF05, RF06 | RF05, RF06 | Responsabilidades separadas (membro solicita, bibliotecário registra) |
| RF07 | RF07 | Sem alteração |
| RF08 | RF06, RF08 | Dividido em prazo e atraso |
| RF09 | RF09, RF10 | Cálculo separado de aplicação |
| RF10 | RF11, RF12 | Reescrito de forma verificável |
| RF11, RF12 | RF13, RF14, RF15 | Reescritos |
