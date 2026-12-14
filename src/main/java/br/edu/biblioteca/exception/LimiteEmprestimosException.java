package br.edu.biblioteca.exception;

/** Lançada quando o membro já atingiu o limite de empréstimos ativos (UC01, fluxo 6a, RN03). */
public class LimiteEmprestimosException extends BibliotecaException {
    public LimiteEmprestimosException(String nome, int limite) {
        super("O membro " + nome + " já possui " + limite + " empréstimos ativos.");
    }
}
