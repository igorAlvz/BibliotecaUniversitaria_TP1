package br.edu.biblioteca.exception;

/** Lançada para dados de entrada inválidos ou cadastros duplicados. */
public class DadosInvalidosException extends BibliotecaException {
    public DadosInvalidosException(String mensagem) {
        super(mensagem);
    }
}
