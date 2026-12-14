package br.edu.biblioteca.model;

/** Estado de conservação de um exemplar físico. */
public enum EstadoConservacao {
    NOVO, BOM, REGULAR, DANIFICADO;

    /** Converte texto digitado pelo usuário; retorna null se não reconhecido. */
    public static EstadoConservacao de(String texto) {
        for (EstadoConservacao e : values()) {
            if (e.name().equalsIgnoreCase(texto.trim())) {
                return e;
            }
        }
        return null;
    }
}
