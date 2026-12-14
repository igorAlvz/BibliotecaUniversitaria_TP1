package br.edu.biblioteca.exception;

/** Exceção base de todas as falhas de regra de negócio do sistema. */
public class BibliotecaException extends Exception {
    public BibliotecaException(String mensagem) {
        super(mensagem);
    }
}
