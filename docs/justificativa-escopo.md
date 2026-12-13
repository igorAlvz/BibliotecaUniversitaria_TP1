# Justificativa de escopo (TP1)

## 1. Critério do recorte

O TP1 pede análise e modelagem antes de qualquer ferramenta. Por isso, o foco foi entender o problema (requisitos e casos de uso) e só depois preparar o ambiente e escrever um programa simples. O programa não usa orientação a objetos de propósito: o objetivo é praticar tipos primitivos, operadores e controle de fluxo, que são a base para o TP2.

Os três casos de uso (empréstimo, devolução e reserva) foram escolhidos por cobrirem o ciclo central do domínio e todas as regras de negócio (RN01 a RN04).

## 2. O que está dentro do escopo

- Requisitos funcionais, não funcionais e regras de negócio.
- Diagrama de casos de uso e três casos de uso detalhados.
- Ambiente Java configurado (JDK 21 e IntelliJ IDEA Community Edition).
- Programa CLI com menu: consulta de livros, simulação de empréstimo, prazo de devolução e cálculo de multa.

## 3. O que ficou para as próximas etapas

- Cadastro completo de livros, exemplares e membros.
- Registro real de empréstimos, devoluções e reservas, com controle de exemplares físicos.
- Programação orientada a objetos e organização em pacotes.
- Persistência em banco de dados.
- API, interface web e autenticação.

## 4. Suposições

A especificação deixa pontos em aberto. As decisões abaixo foram tomadas para avançar e devem ser validadas com o professor.

| Nº | Suposição |
|---|---|
| S1 | O valor da multa não foi definido. Usei R$ 2,00 por dia apenas para testes. |
| S2 | Devolver no último dia do prazo não gera multa; a multa conta a partir do dia seguinte ao vencimento. |
| S3 | A reserva é feita por livro (como na entidade Reserva) e só é permitida quando todos os exemplares estão emprestados. |
| S4 | O prazo de 14 dias vale igualmente para alunos, professores e funcionários. |
| S5 | Um membro com multa pendente pode fazer novos empréstimos. |
| S6 | Um membro não pode ter duas reservas ativas para o mesmo livro. |
| S7 | O tratamento da reserva quando o exemplar é devolvido (fila, notificação) fica para etapas futuras. |
| S8 | Bibliotecário e Administrador são tratados como um único papel. |
| S9 | No programa do TP1, os livros ficam no código e os empréstimos são apenas simulados. |

## 5. Regras dadas pela especificação (não são suposições)

Prazo de 14 dias, multa por dia corrido, limite de 3 empréstimos ativos e reserva apenas de exemplar emprestado.

## 6. Uso de IA

A IA foi usada como par de programação para explicar e revisar o código e para revisar os documentos. A solução foi escrita por mim.
