package br.edu.biblioteca.exception;

/** Lançada quando a reserva viola a RN04 ou duplica uma reserva existente (UC03, fluxos 4a e 5a). */
public class ReservaNaoPermitidaException extends BibliotecaException {
    public ReservaNaoPermitidaException(String motivo) {
        super("Reserva não permitida: " + motivo);
    }
}
