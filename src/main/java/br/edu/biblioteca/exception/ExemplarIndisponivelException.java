package br.edu.biblioteca.exception;

/** Lançada quando o exemplar já está emprestado (UC01, fluxo 5a). */
public class ExemplarIndisponivelException extends BibliotecaException {
    public ExemplarIndisponivelException(String codigoExemplar) {
        super("O exemplar " + codigoExemplar + " está emprestado. Considere solicitar uma reserva do livro.");
    }
}
