package br.edu.biblioteca.exception;

/** Lançada quando não há empréstimo ativo para o exemplar informado (UC02, fluxo 3a). */
public class EmprestimoNaoEncontradoException extends BibliotecaException {
    public EmprestimoNaoEncontradoException(String codigoExemplar) {
        super("Não existe devolução pendente para o exemplar " + codigoExemplar + ".");
    }
}
