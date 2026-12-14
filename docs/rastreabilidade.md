# Relatório de rastreabilidade modelo-código (TP2)

**Aluno:** Igor Thiago Alves Oliveira  
**Disciplina:** GRLADSR1C2-N2-L1  
**Entrega:** TP2

## 1. Classe do diagrama -> implementação

Caminho base: `src/main/java/br/edu/biblioteca/`

| Classe do diagrama | Arquivo | Observações |
|---|---|---|
| Biblioteca | `service/Biblioteca.java` | Fachada com as regras RN01 a RN04. Guarda os dados em Map (livros, membros, exemplares) e List (empréstimos, reservas). |
| Livro | `model/Livro.java` | Atributos privados; lista de exemplares privada com getter somente leitura (composição). |
| Exemplar | `model/Exemplar.java` | Código de patrimônio, estado (enum), referência ao Livro e disponibilidade; emprestar() e devolver(). |
| EstadoConservacao | `model/EstadoConservacao.java` | Enum NOVO, BOM, REGULAR, DANIFICADO. |
| Membro (abstrata) | `model/Membro.java` | Classe abstrata com getTipo() abstrato; prazo e limite sobrescrevíveis; fábrica criar(). |
| Aluno | `model/Aluno.java` | Herda de Membro; implementa getTipo(). |
| Professor | `model/Professor.java` | Herda de Membro; implementa getTipo(). |
| Funcionario | `model/Funcionario.java` | Herda de Membro; implementa getTipo(). |
| Emprestimo | `model/Emprestimo.java` | Calcula o prazo (RN01) no construtor; registrarDevolucao() cria a Multa quando há atraso. |
| Multa | `model/Multa.java` | Dias de atraso e valor por dia (RN02); getValorTotal() em BigDecimal. |
| Reserva | `model/Reserva.java` | Livro, membro e data da reserva. |
| Main (fronteira) | `app/Main.java` | Menu CLI; aparece nos diagramas de sequência como ':Main'. Não contém regras de negócio. |

**Exceções:** BibliotecaException (base) e as subclasses MembroNaoEncontradoException, LivroNaoEncontradoException, ExemplarNaoEncontradoException, ExemplarIndisponivelException, LimiteEmprestimosException, EmprestimoNaoEncontradoException, ReservaNaoPermitidaException e DadosInvalidosException (pacote exception). São exceções verificadas (checked), tratadas no Main com mensagem ao usuário.

## 2. Divergências entre modelo e código

| Nº | Divergência | Decisão |
|---|---|---|
| D1 | O diagrama de classes não tinha Multa; o TP1 só listava cinco entidades. | Multa foi criada como classe, composta por Emprestimo, porque RF09 e RF10 pedem cálculo e aplicação de multa. O diagrama foi atualizado antes do código. |
| D2 | Membro foi modelado como classe concreta com um atributo de tipo. | Passou a ser abstrata, com Aluno, Professor e Funcionario, para aplicar herança e polimorfismo (getTipo). |
| D3 | getPrazoEmprestimoDias() e getLimiteEmprestimos() poderiam variar por tipo de membro. | A especificação dá 14 dias e 3 empréstimos para todos (suposição S4). Os métodos ficaram como pontos de extensão e nenhuma subclasse os sobrescreve ainda. O polimorfismo em uso é getTipo(). |
| D4 | RF10 diz que o bibliotecário aplica a multa. | No TP1 a multa é calculada, registrada no Empréstimo e exibida. Cobrança e pagamento ficam para as etapas com persistência. |
| D5 | Exemplar poderia ter um status derivado do Emprestimo. | Optou-se por um booleano 'disponivel' em Exemplar, mantido por Biblioteca. É mais simples, e a consistência depende de emprestar() e devolver() só serem chamados pelo serviço. |
| D6 | UC03 não previa o que acontece com a reserva quando o exemplar é devolvido. | Não implementado (suposição S7): a reserva é apenas registrada, sem fila nem aviso. |
| D7 | Os requisitos não previam data informada na devolução. | O menu aceita informar a data da devolução (vazio = hoje) para permitir demonstrar o cálculo de multa sem esperar 14 dias. |
| D8 | Biblioteca e as exceções não aparecem como entidades do domínio na especificação. | Biblioteca foi incluída no diagrama como classe de serviço (estereótipo service). As exceções estão no relatório e no código, e não no diagrama, para mantê-lo legível. |
| D9 | O diagrama de classes estava defasado em relação ao código: faltavam a associação Exemplar -> Livro, a agregação Biblioteca -> Exemplar, Livro.contarDisponiveis(), EstadoConservacao.de() e Multa.VALOR_DIA. | O diagrama foi atualizado para refletir o código. Nenhuma regra de negócio mudou. |

## 3. Cenários verificados na execução

| Cenário | Entrada | Resultado |
|---|---|---|
| Empréstimo de exemplar disponível | Aluno 2024001, PAT-001 | Confirmado, prazo de 14 dias |
| Empréstimo de exemplar já emprestado | PAT-001 de novo | Recusado: exemplar emprestado |
| 4º empréstimo do mesmo membro | Ana com 3 ativos | Recusado: limite de 3 (RN03) |
| Membro inexistente | matrícula 999 | Recusado: membro não encontrado |
| Exemplar inexistente | código XXX | Recusado: exemplar não encontrado |
| Devolução no último dia do prazo | 28/12/2026 | Sem multa (suposição S2) |
| Devolução com 3 dias de atraso | 31/12/2026 | Multa de R$ 6,00 (RN02) |
| Devolução sem empréstimo ativo | PAT-003 | Recusado: não há devolução pendente |
| Devolução com data anterior à retirada | 01/01/2020 | Recusado: data inválida |
| Reserva com todos os exemplares emprestados | Livro Clean Code | Reserva confirmada |
| Reserva duplicada | Mesmo membro e livro | Recusada |
| Reserva com exemplar disponível | Effective Java | Recusada (RN04) |
| Entradas inválidas no menu | texto no lugar de número; data mal escrita; estado ou tipo inexistente | Mensagem de erro, programa continua |

## 4. Rubricas e onde cada uma é atendida

| Rubrica | Evidência |
|---|---|
| Diagrama de classes coerente com os casos de uso | Diagrama de classes (seção 1); cada UC tem método correspondente em Biblioteca |
| Divergências registradas e justificadas | Tabela de divergências D1 a D9 |
| Relacionamentos consistentes | Herança (Membro), composição (Livro-Exemplar, Emprestimo-Multa), associação e agregação |
| Sequência para todos os cenários (mínimo 3) | UC01, UC02 e UC03, com os fluxos alternativos |
| Comunicação equivalente a cada sequência | Três diagramas de comunicação, um por caso de uso |
| Encapsulamento e visibilidade | Atributos private, getters, listas expostas como somente leitura |
| Herança e polimorfismo | Membro abstrata com Aluno, Professor e Funcionario; getTipo() polimórfico |
| Tratamento de exceções | Hierarquia BibliotecaException; try/catch no Main; NumberFormatException e DateTimeParseException tratadas |
| Arrays ou coleções | Map e List em Biblioteca e Livro |
| Relatório de rastreabilidade | Tabela classe -> arquivo (seção 1 do relatório) |
| Domínio técnico no vídeo | Vídeo de até 5 min com o programa rodando e o código explicado (link no README) |

## 5. Uso de IA

O professor liberou o uso de IA nesse TP, então eu usei como apoio. Usei ela principalmente pra revisar minhas decisões de design, tirar dúvidas de UML. O que eu fiz por conta própria foi pensar as classes e os relacionamentos, escrever o código, o tratamento de exceções.

Depois que a IA ajudou, eu li o que veio, rodei o programa e testei os cenários da seção 3 pra ver se funcionava. Se algo não batia com o diagrama, eu corrigia e anotava nas divergências.