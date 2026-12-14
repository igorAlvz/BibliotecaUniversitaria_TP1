package br.edu.biblioteca.model;

public enum EstadoConservacao {
    NOVO, BOM, REGULAR, DANIFICADO;

    public static EstadoConservacao de(String texto) {
        for (EstadoConservacao e : values()) {
            if (e.name().equalsIgnoreCase(texto.trim())) {
                return e;
            }
        }
        return null;
    }
}
