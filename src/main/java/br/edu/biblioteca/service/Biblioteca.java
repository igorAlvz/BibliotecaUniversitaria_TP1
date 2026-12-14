package br.edu.biblioteca.service;

import br.edu.biblioteca.exception.DadosInvalidosException;
import br.edu.biblioteca.exception.EmprestimoNaoEncontradoException;
import br.edu.biblioteca.exception.ExemplarIndisponivelException;
import br.edu.biblioteca.exception.ExemplarNaoEncontradoException;
import br.edu.biblioteca.exception.LimiteEmprestimosException;
import br.edu.biblioteca.exception.LivroNaoEncontradoException;
import br.edu.biblioteca.exception.MembroNaoEncontradoException;
import br.edu.biblioteca.exception.ReservaNaoPermitidaException;
import br.edu.biblioteca.model.Emprestimo;
import br.edu.biblioteca.model.EstadoConservacao;
import br.edu.biblioteca.model.Exemplar;
import br.edu.biblioteca.model.Livro;
import br.edu.biblioteca.model.Membro;
import br.edu.biblioteca.model.Reserva;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Fachada do sistema: concentra as regras de negócio (RN01 a RN04) e guarda os dados
 * em coleções. Livros, membros e exemplares ficam em mapas indexados pela chave natural
 * (ISBN, matrícula, código de patrimônio); empréstimos e reservas, em listas.
 */
public class Biblioteca {
    private final Map<String, Livro> livros = new LinkedHashMap<>();
    private final Map<String, Membro> membros = new LinkedHashMap<>();
    private final Map<String, Exemplar> exemplares = new LinkedHashMap<>();
    private final List<Emprestimo> emprestimos = new ArrayList<>();
    private final List<Reserva> reservas = new ArrayList<>();

    // ---------------- cadastros (RF02, RF03, RF04) ----------------

    public Livro cadastrarLivro(String titulo, String autor, String isbn) throws DadosInvalidosException {
        exigirPreenchido(titulo, "título");
        exigirPreenchido(autor, "autor");
        exigirPreenchido(isbn, "ISBN");
        if (livros.containsKey(isbn)) {
            throw new DadosInvalidosException("Já existe um livro com o ISBN " + isbn + ".");
        }
        Livro livro = new Livro(titulo, autor, isbn);
        livros.put(isbn, livro);
        return livro;
    }

    public Exemplar cadastrarExemplar(String isbn, String codigo, EstadoConservacao estado)
            throws LivroNaoEncontradoException, DadosInvalidosException {
        exigirPreenchido(codigo, "código de patrimônio");
        if (estado == null) {
            throw new DadosInvalidosException("Estado de conservação inválido (use NOVO, BOM, REGULAR ou DANIFICADO).");
        }
        Livro livro = buscarLivro(isbn);
        if (exemplares.containsKey(codigo)) {
            throw new DadosInvalidosException("Já existe um exemplar com o código " + codigo + ".");
        }
        Exemplar exemplar = new Exemplar(codigo, estado, livro);
        livro.adicionarExemplar(exemplar);
        exemplares.put(codigo, exemplar);
        return exemplar;
    }

    public Membro cadastrarMembro(String tipo, String nome, String matricula) throws DadosInvalidosException {
        exigirPreenchido(nome, "nome");
        exigirPreenchido(matricula, "matrícula");
        Membro membro = Membro.criar(tipo, nome, matricula);
        if (membro == null) {
            throw new DadosInvalidosException("Tipo de membro inválido (use aluno, professor ou funcionario).");
        }
        if (membros.containsKey(matricula)) {
            throw new DadosInvalidosException("Já existe um membro com a matrícula " + matricula + ".");
        }
        membros.put(matricula, membro);
        return membro;
    }

    // ---------------- consulta (RF01) ----------------

    /** Busca por título, autor ou ISBN (sem diferenciar maiúsculas); termo vazio lista tudo. */
    public List<Livro> consultarAcervo(String termo) {
        String t = termo == null ? "" : termo.trim().toLowerCase();
        List<Livro> resultado = new ArrayList<>();
        for (Livro l : livros.values()) {
            if (t.isEmpty()
                    || l.getTitulo().toLowerCase().contains(t)
                    || l.getAutor().toLowerCase().contains(t)
                    || l.getIsbn().toLowerCase().contains(t)) {
                resultado.add(l);
            }
        }
        return resultado;
    }

    // ---------------- UC01: realizar empréstimo (RF05, RF06, RF11) ----------------

    public Emprestimo realizarEmprestimo(String matricula, String codigoExemplar, LocalDate data)
            throws MembroNaoEncontradoException, ExemplarNaoEncontradoException,
            ExemplarIndisponivelException, LimiteEmprestimosException {
        Membro membro = buscarMembro(matricula);                       // passo 3 / alt 3a
        Exemplar exemplar = buscarExemplar(codigoExemplar);            // alt 4a
        if (!exemplar.isDisponivel()) {                                // passo 5 / alt 5a
            throw new ExemplarIndisponivelException(codigoExemplar);
        }
        if (contarEmprestimosAtivos(membro) >= membro.getLimiteEmprestimos()) { // passo 6 / alt 6a (RN03)
            throw new LimiteEmprestimosException(membro.getNome(), membro.getLimiteEmprestimos());
        }
        Emprestimo emprestimo = new Emprestimo(exemplar, membro, data); // passo 8 (RN01)
        exemplar.emprestar();
        emprestimos.add(emprestimo);
        return emprestimo;
    }

    // ---------------- UC02: registrar devolução (RF07, RF08, RF09) ----------------

    public Emprestimo registrarDevolucao(String codigoExemplar, LocalDate dataDevolucao)
            throws EmprestimoNaoEncontradoException {
        Emprestimo emprestimo = buscarEmprestimoAtivo(codigoExemplar); // passo 3 / alt 3a
        emprestimo.registrarDevolucao(dataDevolucao);                  // passos 5 e 6 (multa, RN02)
        emprestimo.getExemplar().devolver();                           // passo 7
        return emprestimo;
    }

    // ---------------- UC03: solicitar reserva (RF13, RF14, RF15) ----------------

    public Reserva solicitarReserva(String matricula, String isbn, LocalDate data)
            throws MembroNaoEncontradoException, LivroNaoEncontradoException, ReservaNaoPermitidaException {
        Membro membro = buscarMembro(matricula);
        Livro livro = buscarLivro(isbn);                               // alt 2a
        if (!livro.todosExemplaresEmprestados()) {                     // alt 4a (RN04)
            throw new ReservaNaoPermitidaException(livro.getExemplares().isEmpty()
                    ? "o livro não possui exemplares cadastrados."
                    : "há exemplar disponível, retire-o diretamente.");
        }
        for (Reserva r : reservas) {                                   // alt 5a
            if (r.getLivro() == livro && r.getMembro() == membro) {
                throw new ReservaNaoPermitidaException("o membro já possui reserva para este livro.");
            }
        }
        Reserva reserva = new Reserva(livro, membro, data);
        reservas.add(reserva);
        return reserva;
    }

    // ---------------- consultas auxiliares (RF12) ----------------

    public List<Emprestimo> listarEmprestimosAtivos(String matricula) throws MembroNaoEncontradoException {
        Membro membro = buscarMembro(matricula);
        List<Emprestimo> ativos = new ArrayList<>();
        for (Emprestimo e : emprestimos) {
            if (e.isAtivo() && e.getMembro() == membro) {
                ativos.add(e);
            }
        }
        return ativos;
    }

    public int contarEmprestimosAtivos(Membro membro) {
        int total = 0;
        for (Emprestimo e : emprestimos) {
            if (e.isAtivo() && e.getMembro() == membro) {
                total++;
            }
        }
        return total;
    }

    public Membro buscarMembro(String matricula) throws MembroNaoEncontradoException {
        Membro m = membros.get(matricula == null ? "" : matricula.trim());
        if (m == null) {
            throw new MembroNaoEncontradoException(matricula);
        }
        return m;
    }

    public Livro buscarLivro(String isbn) throws LivroNaoEncontradoException {
        Livro l = livros.get(isbn == null ? "" : isbn.trim());
        if (l == null) {
            throw new LivroNaoEncontradoException(isbn);
        }
        return l;
    }

    public Exemplar buscarExemplar(String codigo) throws ExemplarNaoEncontradoException {
        Exemplar e = exemplares.get(codigo == null ? "" : codigo.trim());
        if (e == null) {
            throw new ExemplarNaoEncontradoException(codigo);
        }
        return e;
    }

    private Emprestimo buscarEmprestimoAtivo(String codigoExemplar) throws EmprestimoNaoEncontradoException {
        for (Emprestimo e : emprestimos) {
            if (e.isAtivo() && e.getExemplar().getCodigoPatrimonio().equals(codigoExemplar == null ? "" : codigoExemplar.trim())) {
                return e;
            }
        }
        throw new EmprestimoNaoEncontradoException(codigoExemplar);
    }

    private void exigirPreenchido(String valor, String campo) throws DadosInvalidosException {
        if (valor == null || valor.trim().isEmpty()) {
            throw new DadosInvalidosException("O campo " + campo + " é obrigatório.");
        }
    }
}
