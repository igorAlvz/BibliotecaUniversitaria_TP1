package br.edu.biblioteca.exception;

public class EmprestimoNaoEncontradoException extends BibliotecaException {
    public EmprestimoNaoEncontradoException(String codigoExemplar) {
        super("Não existe devolução pendente para o exemplar " + codigoExemplar + ".");
    }
}
