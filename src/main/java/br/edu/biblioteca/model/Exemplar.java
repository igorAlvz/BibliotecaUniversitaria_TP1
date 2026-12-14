package br.edu.biblioteca.model;

/** Cópia física de um Livro, identificada pelo código de patrimônio. */
public class Exemplar {
    private final String codigoPatrimonio;
    private final EstadoConservacao estado;
    private final Livro livro;
    private boolean disponivel = true;

    public Exemplar(String codigoPatrimonio, EstadoConservacao estado, Livro livro) {
        this.codigoPatrimonio = codigoPatrimonio;
        this.estado = estado;
        this.livro = livro;
    }

    public String getCodigoPatrimonio() { return codigoPatrimonio; }
    public EstadoConservacao getEstado() { return estado; }
    public Livro getLivro() { return livro; }
    public boolean isDisponivel() { return disponivel; }

    public void emprestar() { disponivel = false; }
    public void devolver() { disponivel = true; }

    @Override
    public String toString() {
        return String.format("%s [%s] - %s", codigoPatrimonio, estado,
                disponivel ? "disponível" : "emprestado");
    }
}
