package br.edu.biblioteca.model;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/** Registro de um exemplar emprestado a um membro. Ativo enquanto não houver devolução. */
public class Emprestimo {
    private final Exemplar exemplar;
    private final Membro membro;
    private final LocalDate dataRetirada;
    private final LocalDate prazoDevolucao;
    private LocalDate dataDevolucao;
    private Multa multa;

    public Emprestimo(Exemplar exemplar, Membro membro, LocalDate dataRetirada) {
        this.exemplar = exemplar;
        this.membro = membro;
        this.dataRetirada = dataRetirada;
        this.prazoDevolucao = dataRetirada.plusDays(membro.getPrazoEmprestimoDias());
    }

    public boolean isAtivo() { return dataDevolucao == null; }

    /**
     * Encerra o empréstimo. Há multa se a devolução ocorrer depois do prazo;
     * devolver no último dia do prazo não gera multa (suposição S2).
     */
    public void registrarDevolucao(LocalDate data) {
        if (data.isBefore(dataRetirada)) {
            throw new IllegalArgumentException("A data de devolução não pode ser anterior à retirada.");
        }
        this.dataDevolucao = data;
        long dias = Math.max(0, ChronoUnit.DAYS.between(prazoDevolucao, data));
        if (dias > 0) {
            this.multa = new Multa(dias, Multa.VALOR_DIA);
        }
    }

    public boolean temMulta() { return multa != null; }

    public Exemplar getExemplar() { return exemplar; }
    public Membro getMembro() { return membro; }
    public LocalDate getDataRetirada() { return dataRetirada; }
    public LocalDate getPrazoDevolucao() { return prazoDevolucao; }
    public LocalDate getDataDevolucao() { return dataDevolucao; }
    public Multa getMulta() { return multa; }
}
