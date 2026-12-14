package br.edu.biblioteca.exception;

/** Lançada quando a entidade buscada não existe no sistema. */
public class ExemplarNaoEncontradoException extends BibliotecaException {
    public ExemplarNaoEncontradoException(String identificador) {
        super("Exemplar não encontrado: " + identificador);
    }
}
