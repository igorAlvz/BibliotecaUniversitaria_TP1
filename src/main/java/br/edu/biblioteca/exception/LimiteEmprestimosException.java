package br.edu.biblioteca.exception;

public class LimiteEmprestimosException extends BibliotecaException {
    public LimiteEmprestimosException(String nome, int limite) {
        super("O membro " + nome + " já possui " + limite + " empréstimos ativos.");
    }
}
