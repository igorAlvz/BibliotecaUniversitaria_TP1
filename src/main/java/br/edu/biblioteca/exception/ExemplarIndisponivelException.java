package br.edu.biblioteca.exception;

public class ExemplarIndisponivelException extends BibliotecaException {
    public ExemplarIndisponivelException(String codigoExemplar) {
        super("O exemplar " + codigoExemplar + " está emprestado. Considere solicitar uma reserva do livro.");
    }
}
