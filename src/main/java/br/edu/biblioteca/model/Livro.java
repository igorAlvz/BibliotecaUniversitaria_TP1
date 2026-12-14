package br.edu.biblioteca.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Obra do acervo. Compõe seus exemplares físicos (composição 1 para 0..*). */
public class Livro {
    private final String titulo;
    private final String autor;
    private final String isbn;
    private final List<Exemplar> exemplares = new ArrayList<>();

    public Livro(String titulo, String autor, String isbn) {
        this.titulo = titulo;
        this.autor = autor;
        this.isbn = isbn;
    }

    public String getTitulo() { return titulo; }
    public String getAutor() { return autor; }
    public String getIsbn() { return isbn; }

    /** Visão somente leitura: quem altera a lista é o próprio Livro. */
    public List<Exemplar> getExemplares() {
        return Collections.unmodifiableList(exemplares);
    }

    public void adicionarExemplar(Exemplar exemplar) {
        exemplares.add(exemplar);
    }

    public boolean possuiExemplarDisponivel() {
        return exemplares.stream().anyMatch(Exemplar::isDisponivel);
    }

    /** RN04: só há o que reservar quando existem exemplares e todos estão emprestados. */
    public boolean todosExemplaresEmprestados() {
        return !exemplares.isEmpty() && !possuiExemplarDisponivel();
    }

    public long contarDisponiveis() {
        return exemplares.stream().filter(Exemplar::isDisponivel).count();
    }

    @Override
    public String toString() {
        return String.format("%s - %s (ISBN %s) | exemplares: %d, disponíveis: %d",
                titulo, autor, isbn, exemplares.size(), contarDisponiveis());
    }
}
