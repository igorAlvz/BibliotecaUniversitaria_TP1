package br.edu.biblioteca.model;

import java.time.LocalDate;

/** Reserva de um livro por um membro (suposição S3: a reserva é por livro). */
public class Reserva {
    private final Livro livro;
    private final Membro membro;
    private final LocalDate dataReserva;

    public Reserva(Livro livro, Membro membro, LocalDate dataReserva) {
        this.livro = livro;
        this.membro = membro;
        this.dataReserva = dataReserva;
    }

    public Livro getLivro() { return livro; }
    public Membro getMembro() { return membro; }
    public LocalDate getDataReserva() { return dataReserva; }
}
