package br.edu.biblioteca.model;

import java.math.BigDecimal;

/** Multa por atraso, cobrada por dia corrido (RN02). Faz parte do Empréstimo (composição). */
public class Multa {
    public static final BigDecimal VALOR_DIA = new BigDecimal("2.00"); // suposição S1

    private final long diasAtraso;
    private final BigDecimal valorPorDia;

    public Multa(long diasAtraso, BigDecimal valorPorDia) {
        this.diasAtraso = diasAtraso;
        this.valorPorDia = valorPorDia;
    }

    public long getDiasAtraso() { return diasAtraso; }

    public BigDecimal getValorTotal() {
        return valorPorDia.multiply(BigDecimal.valueOf(diasAtraso));
    }
}
