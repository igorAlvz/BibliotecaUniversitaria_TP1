package br.edu.biblioteca.exception;

/** Lançada quando a entidade buscada não existe no sistema. */
public class MembroNaoEncontradoException extends BibliotecaException {
    public MembroNaoEncontradoException(String identificador) {
        super("Membro não encontrado: " + identificador);
    }
}
