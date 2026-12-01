package app;

import alunos.*;
import atividades.*;
import core.Academia;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Scanner;
import relatorios.Relatorios;
import turmas.AvaliacaoFisica;
import turmas.ComTurma;

public class Menu {

    private static int proxCodAtividade = 1; // contador static: código das atividades

    private Scanner scanner = new Scanner(System.in);
    private Academia academia = new Academia();
    private Relatorios relatorios = new Relatorios(academia);

    public Menu() {
        academia.cadastrarTurma(new AvaliacaoFisica("08:00", 10));
        academia.cadastrarTurma(new AvaliacaoFisica("14:00", 10));
    }

    public void executar() {
        scanner.useLocale(Locale.forLanguageTag("pt-BR"));
        int opcao = -1;
        while (opcao != 0) {
            System.out.println("\nMENU ACADEMIA");
            System.out.println("1 - Atividades");
            System.out.println("2 - Alunos");
            System.out.println("3 - Matricular aluno");
            System.out.println("4 - Inscrever em turma");
            System.out.println("5 - Cancelar inscrição");
            System.out.println("6 - Trancar matrícula");
            System.out.println("7 - Relatórios");
            System.out.println("0 - Sair");
            if (!scanner.hasNextLine())
                break;
            opcao = lerInt("Escolha: ");
            if (opcao == 1)
                menuAtividades();
            else if (opcao == 2)
                menuAlunos();
            else if (opcao == 3)
                matricular();
            else if (opcao == 4)
                inscrever();
            else if (opcao == 5)
                cancelarInscricao();
            else if (opcao == 6)
                System.out.println(academia.trancarMatricula(lerTexto("CPF do aluno: ")));
            else if (opcao == 7)
                menuRelatorios();
            else if (opcao == 0)
                System.out.println("Encerrando sistema...");
            else
                System.out.println("Opção inválida!");
        }
        scanner.close();
    }

    // ---------- leitura (entrada inválida devolve -1) ----------

    private int lerInt(String msg) {
        System.out.print(msg);
        if (!scanner.hasNextInt()) {
            if (scanner.hasNextLine())
                scanner.nextLine();
            return -1;
        }
        int n = scanner.nextInt();
        scanner.nextLine();
        return n;
    }

    private double lerDouble(String msg) {
        System.out.print(msg);
        if (!scanner.hasNextDouble()) {
            if (scanner.hasNextLine())
                scanner.nextLine();
            return -1;
        }
        double d = scanner.nextDouble();
        scanner.nextLine();
        if (Double.isNaN(d) || Double.isInfinite(d))
            return -1;
        return d;
    }

    private String lerTexto(String msg) {
        System.out.print(msg);
        if (!scanner.hasNextLine())
            return "";
        return scanner.nextLine().trim();
    }

    private int submenu(String titulo) {
        System.out.println("\n" + titulo);
        System.out.println("1 - Cadastrar\n2 - Listar\n3 - Buscar\n4 - Alterar\n5 - Remover\n0 - Voltar");
        return lerInt("Escolha: ");
    }

    // ---------- atividades ----------

    private void menuAtividades() {
        int op = submenu("ATIVIDADES");
        if (op == 1)
            cadastrarAtividade();
        else if (op == 2)
            listarAtividades();
        else if (op == 3)
            buscarAtividade();
        else if (op == 4)
            alterarAtividade();
        else if (op == 5)
            removerAtividade();
        else if (op != 0)
            System.out.println("Opção inválida!");
    }

    private void cadastrarAtividade() {
        int tipo = lerInt("Tipo (1-Musculação 2-Natação 3-Pilates): ");
        if (tipo < 1 || tipo > 3) {
            System.out.println("Entrada inválida.");
            return;
        }
        String nome = lerTexto("Nome: ");
        if (nome.isBlank()) {
            System.out.println("Entrada inválida.");
            return;
        }
        double valor = lerDouble("Valor base: ");
        if (valor <= 0) {
            System.out.println("Entrada inválida.");
            return;
        }
        int cap = 1;
        if (tipo != 1) {
            cap = lerInt("Capacidade da turma: ");
            if (cap < 1) {
                System.out.println("Entrada inválida.");
                return;
            }
        }

        int cod = proxCodAtividade++;
        if (tipo == 1) {
            System.out.println(academia.cadastrarAtividade(new Musculacao(cod, nome, valor)));
        } else if (tipo == 2) {
            Natacao n = new Natacao(cod, nome, valor, cap);
            System.out.println(academia.cadastrarAtividade(n));
            academia.cadastrarTurma(n); // mesmo objeto nas duas listas
        } else {
            Pilates p = new Pilates(cod, nome, valor, cap);
            System.out.println(academia.cadastrarAtividade(p));
            academia.cadastrarTurma(p);
        }
    }

    private void listarAtividades() {
        ArrayList<Atividade> lista = academia.getAtividades();
        if (lista.isEmpty())
            System.out.println("Nenhuma atividade.");
        for (Atividade a : lista)
            System.out.println(a.descrever());
    }

    private void buscarAtividade() {
        int cod = lerInt("Código: ");
        if (cod < 1) {
            System.out.println("Entrada inválida.");
            return;
        }
        Atividade a = academia.buscarAtividade(cod);
        if (a == null)
            System.out.println("Atividade não encontrada");
        else
            System.out.println(a.descrever());
    }

    private void alterarAtividade() {
        int cod = lerInt("Código: ");
        if (cod < 1) {
            System.out.println("Entrada inválida.");
            return;
        }
        if (academia.buscarAtividade(cod) == null) {
            System.out.println("Atividade não encontrada");
            return;
        }
        String nome = lerTexto("Novo nome: ");
        if (nome.isBlank()) {
            System.out.println("Entrada inválida.");
            return;
        }
        double valor = lerDouble("Novo valor base: ");
        if (valor <= 0) {
            System.out.println("Entrada inválida.");
            return;
        }
        System.out.println(academia.alterarAtividade(cod, nome, valor));
    }

    private void removerAtividade() {
        int cod = lerInt("Código: ");
        if (cod < 1) {
            System.out.println("Entrada inválida.");
            return;
        }
        System.out.println(academia.removerAtividade(cod));
    }

    // ---------- alunos ----------

    private void menuAlunos() {
        int op = submenu("ALUNOS");
        if (op == 1)
            cadastrarAluno();
        else if (op == 2)
            listarAlunos();
        else if (op == 3)
            buscarAluno();
        else if (op == 4)
            alterarAluno();
        else if (op == 5)
            System.out.println(academia.removerAluno(lerTexto("CPF: ")));
        else if (op != 0)
            System.out.println("Opção inválida!");
    }

    private void cadastrarAluno() {
        int tipo = lerInt("Tipo (1-Regular 2-Estudante 3-Senior): ");
        if (tipo < 1 || tipo > 3) {
            System.out.println("Entrada inválida.");
            return;
        }
        String nome = lerTexto("Nome: ");
        if (nome.isBlank()) {
            System.out.println("Entrada inválida.");
            return;
        }
        String cpf = lerTexto("CPF (11 dígitos): ");
        if (!cpf.matches("[0-9]{11}")) {
            System.out.println("Entrada inválida.");
            return;
        }
        int idade = lerInt("Idade: ");
        if (idade < 7) {
            System.out.println("Entrada inválida.");
            return;
        }

        Aluno a;
        if (tipo == 1)
            a = new AlunoRegular(nome, cpf, idade);
        else if (tipo == 2)
            a = new AlunoEstudante(nome, cpf, idade);
        else
            a = new AlunoSenior(nome, cpf, idade);
        System.out.println(academia.cadastrarAluno(a));
    }

    private void listarAlunos() {
        ArrayList<Aluno> lista = academia.getAlunos();
        if (lista.isEmpty())
            System.out.println("Nenhum aluno.");
        for (Aluno a : lista)
            System.out.println(a.descrever());
    }

    private void buscarAluno() {
        Aluno a = academia.buscarAluno(lerTexto("CPF: "));
        if (a == null)
            System.out.println("Aluno não encontrado");
        else
            System.out.println(a.descrever());
    }

    private void alterarAluno() {
        String cpf = lerTexto("CPF: ");
        if (academia.buscarAluno(cpf) == null) {
            System.out.println("Aluno não encontrado");
            return;
        }
        String nome = lerTexto("Novo nome: ");
        if (nome.isBlank()) {
            System.out.println("Entrada inválida.");
            return;
        }
        int idade = lerInt("Nova idade: ");
        if (idade < 7) {
            System.out.println("Entrada inválida.");
            return;
        }
        System.out.println(academia.alterarAluno(cpf, nome, idade));
    }

    // ---------- matrículas e turmas ----------

    private void matricular() {
        String cpf = lerTexto("CPF do aluno: ");
        if (academia.buscarAluno(cpf) == null) {
            System.out.println("Aluno não encontrado");
            return;
        }
        while (true) {
            listarAtividades();
            int cod = lerInt("Código da atividade (0 encerra): ");
            if (cod == 0)
                return;
            if (cod < 0) {
                System.out.println("Entrada inválida.");
                return;
            }
            System.out.println(academia.matricular(cpf, cod));
        }
    }

    private void listarTurmas() {
        ArrayList<ComTurma> lista = academia.getTurmas();
        if (lista.isEmpty())
            System.out.println("Nenhuma turma.");
        for (int i = 0; i < lista.size(); i++)
            System.out.println((i + 1) + " - " + lista.get(i).descrever());
    }

    private void inscrever() {
        String cpf = lerTexto("CPF do aluno: ");
        listarTurmas();
        int pos = lerInt("Posição da turma: ");
        if (pos < 1) {
            System.out.println("Entrada inválida.");
            return;
        }
        System.out.println(academia.inscrever(cpf, pos));
    }

    private void cancelarInscricao() {
        String cpf = lerTexto("CPF do aluno: ");
        listarTurmas();
        int pos = lerInt("Posição da turma: ");
        if (pos < 1) {
            System.out.println("Entrada inválida.");
            return;
        }
        System.out.println(academia.cancelarInscricao(cpf, pos));
    }

    // ---------- relatórios ----------

    private void menuRelatorios() {
        System.out.println("\nRELATÓRIOS");
        System.out.println("1 - Turmas com vagas\n2 - Mensalidade de um aluno\n3 - Alunos por atividade\n4 - Faturamento do mês\n0 - Voltar");
        int op = lerInt("Escolha: ");
        if (op == 1)
            System.out.println(relatorios.turmasComVagas());
        else if (op == 2)
            System.out.println(relatorios.mensalidadeDoAluno(lerTexto("CPF: ")));
        else if (op == 3)
            System.out.println(relatorios.alunosPorAtividade());
        else if (op == 4)
            System.out.println(relatorios.faturamentoDoMes());
        else if (op != 0)
            System.out.println("Opção inválida!");
    }
}
