package br.edu.biblioteca.exception;

public class MembroNaoEncontradoException extends BibliotecaException {
    public MembroNaoEncontradoException(String identificador) {
        super("Membro não encontrado: " + identificador);
    }
}
