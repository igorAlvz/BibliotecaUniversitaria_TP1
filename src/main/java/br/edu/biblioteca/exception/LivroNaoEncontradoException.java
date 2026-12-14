package br.edu.biblioteca.exception;

/** Lançada quando a entidade buscada não existe no sistema. */
public class LivroNaoEncontradoException extends BibliotecaException {
    public LivroNaoEncontradoException(String identificador) {
        super("Livro não encontrado: " + identificador);
    }
}
