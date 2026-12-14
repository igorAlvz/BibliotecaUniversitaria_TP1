package br.edu.biblioteca.exception;

public class ReservaNaoPermitidaException extends BibliotecaException {
    public ReservaNaoPermitidaException(String motivo) {
        super("Reserva não permitida: " + motivo);
    }
}
