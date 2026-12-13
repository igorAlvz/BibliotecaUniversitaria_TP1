# Casos de uso

## 1. Diagrama

![Diagrama de casos de uso](img/diagrama-casos-de-uso.png)

> Exportar a imagem com fundo branco e salvar em `docs/img/diagrama-casos-de-uso.png`.

**Atores:** Membro; Bibliotecário/Administrador.

**Pontos a ajustar no diagrama:**

- Usar os mesmos nomes deste documento: *Realizar empréstimo*, *Registrar devolução*, *Solicitar reserva*.
- *Registrar devolução* `<<include>>` *Calcular multa* (ou `<<extend>>`, se a multa só ocorrer com atraso).
- *Solicitar reserva* `<<include>>` *Consultar acervo*.
- *Realizar empréstimo* `<<include>>` *Verificar limite de empréstimos*.
- O Membro não interage com *Registrar devolução*: ele entrega o exemplar fisicamente ao bibliotecário.

## UC01: Realizar empréstimo

| Campo | Descrição |
|---|---|
| Ator principal | Bibliotecário/Administrador |
| Ator secundário | Membro (solicita o empréstimo presencialmente) |
| Objetivo | Registrar o empréstimo de um exemplar disponível a um membro. |
| Pré-condições | Bibliotecário identificado no sistema. |
| Pós-condições (sucesso) | Empréstimo registrado com data de retirada e prazo de 14 dias; exemplar passa a "emprestado". |

**Fluxo principal**

1. O membro solicita o empréstimo de um exemplar ao bibliotecário.
2. O bibliotecário informa a matrícula do membro.
3. O sistema localiza o membro.
4. O bibliotecário informa o código de patrimônio do exemplar.
5. O sistema verifica que o exemplar está disponível.
6. O sistema verifica que o membro possui menos de 3 empréstimos ativos.
7. O bibliotecário confirma o empréstimo.
8. O sistema registra a data de retirada e define o prazo de devolução em 14 dias.
9. O sistema exibe a confirmação com o prazo de devolução.

**Fluxos alternativos**

- **3a. Membro não cadastrado:** o sistema informa "Membro não encontrado" e retorna ao passo 2. O bibliotecário pode encerrar o caso de uso.
- **4a. Exemplar não encontrado:** o sistema informa "Exemplar não encontrado" e retorna ao passo 4.
- **5a. Exemplar indisponível:** o sistema informa que o exemplar está emprestado e encerra o caso de uso. O membro pode solicitar reserva do livro (UC03).
- **6a. Limite de empréstimos atingido:** o sistema informa que o membro já possui 3 empréstimos ativos e encerra o caso de uso.

## UC02: Registrar devolução

| Campo | Descrição |
|---|---|
| Ator principal | Bibliotecário/Administrador |
| Ator secundário | Membro (entrega o exemplar) |
| Objetivo | Registrar a devolução de um exemplar e apurar eventual multa por atraso. |
| Pré-condições | Bibliotecário identificado no sistema. |
| Pós-condições (sucesso) | Empréstimo encerrado; exemplar volta a "disponível"; multa calculada, se houver atraso. |

**Fluxo principal**

1. O membro entrega o exemplar ao bibliotecário.
2. O bibliotecário informa o código de patrimônio do exemplar.
3. O sistema localiza o empréstimo ativo correspondente.
4. O bibliotecário confirma a devolução.
5. O sistema registra a data de devolução e compara com o prazo.
6. O sistema verifica que não há atraso.
7. O sistema encerra o empréstimo e marca o exemplar como disponível.
8. O sistema exibe a confirmação da devolução.

**Fluxos alternativos**

- **3a. Sem empréstimo ativo:** o sistema informa que não há devolução pendente para o exemplar e encerra o caso de uso.
- **6a. Devolução com atraso:** o sistema calcula os dias corridos de atraso e o valor da multa e exibe o valor ao bibliotecário. O bibliotecário aplica a multa ao membro e o fluxo retorna ao passo 7.

## UC03: Solicitar reserva

| Campo | Descrição |
|---|---|
| Ator principal | Membro |
| Objetivo | Reservar um livro cujos exemplares estão todos emprestados. |
| Pré-condições | Membro identificado no sistema. |
| Pós-condições (sucesso) | Reserva registrada com livro, membro e data. |

**Fluxo principal**

1. O membro consulta o acervo (RF01).
2. O membro seleciona o livro desejado.
3. O sistema verifica a situação dos exemplares do livro.
4. O sistema constata que todos os exemplares estão emprestados.
5. O membro solicita a reserva.
6. O sistema registra a reserva com a data da solicitação.
7. O sistema exibe a confirmação da reserva.

**Fluxos alternativos**

- **2a. Livro não cadastrado:** o sistema informa que o livro não foi localizado e retorna ao passo 1.
- **4a. Há exemplar disponível:** o sistema informa que a reserva não é necessária e indica que o exemplar pode ser retirado. Encerra o caso de uso.
- **5a. Membro já possui reserva para o livro:** o sistema informa a reserva existente e encerra o caso de uso.
- **1a. Membro não identificado:** o sistema solicita a matrícula; se não for encontrada, informa o erro e encerra o caso de uso.
