package br.edu.biblioteca.exception;

public class LivroNaoEncontradoException extends BibliotecaException {
    public LivroNaoEncontradoException(String identificador) {
        super("Livro não encontrado: " + identificador);
    }
}
