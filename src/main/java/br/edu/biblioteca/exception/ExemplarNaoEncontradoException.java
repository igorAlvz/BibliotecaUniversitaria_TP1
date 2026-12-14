package br.edu.biblioteca.exception;

public class ExemplarNaoEncontradoException extends BibliotecaException {
    public ExemplarNaoEncontradoException(String identificador) {
        super("Exemplar não encontrado: " + identificador);
    }
}
