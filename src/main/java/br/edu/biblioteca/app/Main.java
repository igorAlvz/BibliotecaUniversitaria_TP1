package br.edu.biblioteca.app;

import br.edu.biblioteca.exception.BibliotecaException;
import br.edu.biblioteca.model.Emprestimo;
import br.edu.biblioteca.model.EstadoConservacao;
import br.edu.biblioteca.model.Livro;
import br.edu.biblioteca.model.Reserva;
import br.edu.biblioteca.service.Biblioteca;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.Scanner;

/** Interface de linha de comando (RNF05). Só interage com o usuário; as regras ficam em Biblioteca. */
public class Main {
    private static final DateTimeFormatter FORMATO_DATA = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static final Locale PT_BR = Locale.of("pt", "BR");

    private final Biblioteca biblioteca = new Biblioteca();
    private final Scanner entrada = new Scanner(System.in);

    public static void main(String[] args) {
        new Main().executar();
    }

    private void executar() {
        carregarDadosDeTeste();
        try {
            int opcao;
            do {
                exibirMenu();
                opcao = lerOpcao();
                processar(opcao);
            } while (opcao != 0);
        } catch (NoSuchElementException e) {
            System.out.println("\nEntrada encerrada. Saindo...");
        }
    }

    private void exibirMenu() {
        System.out.println("\n=======================================");
        System.out.println("   SISTEMA DE GESTAO DE BIBLIOTECA");
        System.out.println("=======================================");
        System.out.println("1 - Consultar acervo");
        System.out.println("2 - Cadastrar livro");
        System.out.println("3 - Cadastrar exemplar");
        System.out.println("4 - Cadastrar membro");
        System.out.println("5 - Realizar emprestimo");
        System.out.println("6 - Registrar devolucao");
        System.out.println("7 - Solicitar reserva");
        System.out.println("8 - Listar emprestimos ativos de um membro");
        System.out.println("0 - Sair");
    }

    private void processar(int opcao) {
        try {
            switch (opcao) {
                case 1: consultarAcervo(); break;
                case 2: cadastrarLivro(); break;
                case 3: cadastrarExemplar(); break;
                case 4: cadastrarMembro(); break;
                case 5: realizarEmprestimo(); break;
                case 6: registrarDevolucao(); break;
                case 7: solicitarReserva(); break;
                case 8: listarEmprestimos(); break;
                case 0: System.out.println("Ate logo!"); break;
                default: System.out.println("Opcao invalida. Escolha um numero do menu.");
            }
        } catch (BibliotecaException e) {
            System.out.println("Operacao recusada: " + e.getMessage());
        } catch (DateTimeParseException e) {
            System.out.println("Data invalida. Use o formato dd/MM/aaaa.");
        } catch (IllegalArgumentException e) {
            System.out.println("Dados invalidos: " + e.getMessage());
        }
    }

    // ---------------- opções do menu ----------------

    private void consultarAcervo() {
        String termo = ler("Termo de busca (titulo, autor ou ISBN; vazio lista tudo): ");
        List<Livro> resultado = biblioteca.consultarAcervo(termo);
        if (resultado.isEmpty()) {
            System.out.println("Nenhum livro encontrado.");
            return;
        }
        resultado.forEach(l -> System.out.println("- " + l));
    }

    private void cadastrarLivro() throws BibliotecaException {
        Livro l = biblioteca.cadastrarLivro(ler("Titulo: "), ler("Autor: "), ler("ISBN: "));
        System.out.println("Livro cadastrado: " + l.getTitulo());
    }

    private void cadastrarExemplar() throws BibliotecaException {
        String isbn = ler("ISBN do livro: ");
        String codigo = ler("Codigo de patrimonio: ");
        EstadoConservacao estado = EstadoConservacao.de(ler("Estado (NOVO, BOM, REGULAR, DANIFICADO): "));
        System.out.println("Exemplar cadastrado: " + biblioteca.cadastrarExemplar(isbn, codigo, estado));
    }

    private void cadastrarMembro() throws BibliotecaException {
        String tipo = ler("Tipo (aluno, professor ou funcionario): ");
        System.out.println("Membro cadastrado: " + biblioteca.cadastrarMembro(tipo, ler("Nome: "), ler("Matricula: ")));
    }

    private void realizarEmprestimo() throws BibliotecaException {
        String matricula = ler("Matricula do membro: ");
        String codigo = ler("Codigo do exemplar: ");
        Emprestimo e = biblioteca.realizarEmprestimo(matricula, codigo, hoje());
        System.out.println("Emprestimo confirmado. Devolver ate " + e.getPrazoDevolucao().format(FORMATO_DATA) + ".");
    }

    private void registrarDevolucao() throws BibliotecaException {
        String codigo = ler("Codigo do exemplar: ");
        LocalDate data = lerData("Data da devolucao (dd/MM/aaaa, vazio = hoje): ");
        Emprestimo e = biblioteca.registrarDevolucao(codigo, data);
        if (e.temMulta()) {
            BigDecimal valor = e.getMulta().getValorTotal();
            System.out.println(String.format(PT_BR, "Devolucao registrada com %d dia(s) de atraso. Multa: R$ %.2f",
                    e.getMulta().getDiasAtraso(), valor));
        } else {
            System.out.println("Devolucao registrada sem atraso. Nenhuma multa.");
        }
    }

    private void solicitarReserva() throws BibliotecaException {
        String matricula = ler("Matricula do membro: ");
        String isbn = ler("ISBN do livro: ");
        Reserva r = biblioteca.solicitarReserva(matricula, isbn, hoje());
        System.out.println("Reserva confirmada para \"" + r.getLivro().getTitulo() + "\" em "
                + r.getDataReserva().format(FORMATO_DATA) + ".");
    }

    private void listarEmprestimos() throws BibliotecaException {
        List<Emprestimo> ativos = biblioteca.listarEmprestimosAtivos(ler("Matricula do membro: "));
        if (ativos.isEmpty()) {
            System.out.println("Nenhum emprestimo ativo.");
            return;
        }
        for (Emprestimo e : ativos) {
            System.out.println("- " + e.getExemplar().getLivro().getTitulo() + " (" + e.getExemplar().getCodigoPatrimonio()
                    + ") - devolver ate " + e.getPrazoDevolucao().format(FORMATO_DATA));
        }
    }

    // ---------------- leitura segura de entrada ----------------

    private String ler(String mensagem) {
        System.out.print(mensagem);
        return entrada.nextLine().trim();
    }

    private int lerOpcao() {
        String texto = ler("Escolha uma opcao: ");
        try {
            return Integer.parseInt(texto);
        } catch (NumberFormatException e) {
            return -1; // cai em "opcao invalida" sem encerrar o programa
        }
    }

    private LocalDate lerData(String mensagem) {
        String texto = ler(mensagem);
        return texto.isEmpty() ? hoje() : LocalDate.parse(texto, FORMATO_DATA);
    }

    private LocalDate hoje() {
        return LocalDate.now();
    }

    // ---------------- dados de teste (apenas para demonstração) ----------------

    private void carregarDadosDeTeste() {
        try {
            biblioteca.cadastrarLivro("Clean Code", "Robert C. Martin", "978-0132350884");
            biblioteca.cadastrarLivro("Effective Java", "Joshua Bloch", "978-0134685991");
            biblioteca.cadastrarLivro("Engenharia de Software", "Ian Sommerville", "978-8579361081");
            biblioteca.cadastrarExemplar("978-0132350884", "PAT-001", EstadoConservacao.BOM);
            biblioteca.cadastrarExemplar("978-0132350884", "PAT-002", EstadoConservacao.NOVO);
            biblioteca.cadastrarExemplar("978-0134685991", "PAT-003", EstadoConservacao.REGULAR);
            biblioteca.cadastrarExemplar("978-8579361081", "PAT-004", EstadoConservacao.BOM);
            biblioteca.cadastrarMembro("aluno", "Ana Souza", "2024001");
            biblioteca.cadastrarMembro("professor", "Carlos Lima", "P100");
            biblioteca.cadastrarMembro("funcionario", "Marta Reis", "F200");
        } catch (BibliotecaException e) {
            throw new IllegalStateException("Falha ao carregar dados de teste", e);
        }
    }
}
