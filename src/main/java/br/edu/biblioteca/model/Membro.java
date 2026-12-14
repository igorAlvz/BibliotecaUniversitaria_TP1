package br.edu.biblioteca.model;

/**
 * Usuário da biblioteca. Classe abstrata: cada tipo concreto (Aluno, Professor,
 * Funcionario) informa o seu tipo e pode especializar prazo e limite (polimorfismo).
 */
public abstract class Membro {
    public static final int PRAZO_PADRAO_DIAS = 14;   // RN01
    public static final int LIMITE_PADRAO_EMPRESTIMOS = 3; // RN03

    private final String nome;
    private final String matricula;

    protected Membro(String nome, String matricula) {
        this.nome = nome;
        this.matricula = matricula;
    }

    /** Descrição do tipo de membro (cada subclasse implementa a sua). */
    public abstract String getTipo();

    /** Por padrão todos seguem a RN01; subclasses podem sobrescrever. */
    public int getPrazoEmprestimoDias() { return PRAZO_PADRAO_DIAS; }

    /** Por padrão todos seguem a RN03; subclasses podem sobrescrever. */
    public int getLimiteEmprestimos() { return LIMITE_PADRAO_EMPRESTIMOS; }

    public String getNome() { return nome; }
    public String getMatricula() { return matricula; }

    /** Fábrica: cria a subclasse correta a partir do texto do tipo; null se desconhecido. */
    public static Membro criar(String tipo, String nome, String matricula) {
        switch (tipo.trim().toLowerCase()) {
            case "aluno": return new Aluno(nome, matricula);
            case "professor": return new Professor(nome, matricula);
            case "funcionario":
            case "funcionário": return new Funcionario(nome, matricula);
            default: return null;
        }
    }

    @Override
    public String toString() {
        return String.format("%s (%s) - %s", nome, matricula, getTipo());
    }
}
