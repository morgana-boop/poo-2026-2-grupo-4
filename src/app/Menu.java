package app;

import alunos.*;
import atividades.*;
import core.Academia;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Scanner;
import relatorios.Relatorio;
import turmas.AvaliacaoFisica;
import turmas.ComTurma;

public class Menu {

    private static int proxCodAtividade = 1;

    // ESTUDO: Instancia Scanner para ler a entrada padrão.
    private Scanner scanner = new Scanner(System.in);
    // ESTUDO: Instancia o gerenciador central das regras e listas.
    private Academia academia = new Academia();
    // ESTUDO: Associação: Relatorio recebe a mesma Academia utilizada pelo Menu.
    private Relatorio relatorios = new Relatorio(academia);

    // ESTUDO: Construtor: registra duas avaliações físicas iniciais em Academia.
    public Menu() {
        // ESTUDO: Cria uma AvaliacaoFisica e registra como ComTurma em Academia.
        academia.cadastrarTurma(new AvaliacaoFisica("08:00", 10));
        // ESTUDO: Cria uma AvaliacaoFisica e registra como ComTurma em Academia.
        academia.cadastrarTurma(new AvaliacaoFisica("14:00", 10));
    }

    // ESTUDO: Laço principal: lê a opção e encaminha ao método correspondente.
    public void executar() {
        // ESTUDO: Scanner: configura pt-BR para aceitar decimais com vírgula.
        scanner.useLocale(Locale.forLanguageTag("pt-BR"));
        int opcao = -1;
        while (opcao != 0) {
            // ESTUDO: System.out.println() exibe o conjunto de opções do menu.
            System.out.println("\nMENU ACADEMIA");
            System.out.println("1 - Atividades");
            System.out.println("2 - Alunos");
            System.out.println("3 - Matricular aluno");
            System.out.println("4 - Inscrever em turma");
            System.out.println("5 - Cancelar inscrição");
            System.out.println("6 - Trancar matrícula");
            System.out.println("7 - Relatórios");
            System.out.println("8 - Reativar matrícula");
            System.out.println("0 - Sair");
            // ESTUDO: Scanner: valida o próximo dado antes da leitura, evitando exceção de entrada.
            if (!scanner.hasNextLine())
                break;
            // ESTUDO: Chama Menu.lerInt() para ler/validar a entrada.
            opcao = lerInt("Escolha: ");
            if (opcao == 1)
                // ESTUDO: Chamada interna: executa menuAtividades() da própria classe.
                menuAtividades();
            else if (opcao == 2)
                // ESTUDO: Chamada interna: executa menuAlunos() da própria classe.
                menuAlunos();
            else if (opcao == 3)
                // ESTUDO: Chamada interna: executa matricular() da própria classe.
                matricular();
            else if (opcao == 4)
                // ESTUDO: Chamada interna: executa inscrever() da própria classe.
                inscrever();
            else if (opcao == 5)
                // ESTUDO: Chamada interna: executa cancelarInscricao() da própria classe.
                cancelarInscricao();
            else if (opcao == 6)
                // ESTUDO: Delegação: chama Academia.trancarMatricula().
                System.out.println(academia.trancarMatricula(lerTexto("CPF do aluno: ")));
            else if (opcao == 7)
                // ESTUDO: Chamada interna: executa menuRelatorios() da própria classe.
                menuRelatorios();
            else if (opcao == 8)
                // ESTUDO: Delegação: chama Academia.reativarMatricula().
                System.out.println(academia.reativarMatricula(lerTexto("CPF do aluno: ")));
            else if (opcao == 0)
                System.out.println("Encerrando sistema...");
            else
                System.out.println("Opção inválida!");
        }
        // ESTUDO: Scanner: encerra a leitura ao sair do menu.
        scanner.close();
    }

    // ESTUDO: Entrada: Scanner valida inteiro antes de ler; retorna -1 se inválido.
    private int lerInt(String msg) {
        // ESTUDO: Saída: exibe informação ou mensagem no console.
        System.out.print(msg);
        // ESTUDO: Scanner: valida o próximo dado antes da leitura, evitando exceção de entrada.
        if (!scanner.hasNextInt()) {
            // ESTUDO: Scanner: valida o próximo dado antes da leitura, evitando exceção de entrada.
            if (scanner.hasNextLine())
                // ESTUDO: Scanner.nextLine(): consome o restante da linha.
                scanner.nextLine();
            return -1;
        }
        // ESTUDO: Scanner.nextInt(): lê o inteiro previamente validado.
        int n = scanner.nextInt();
        // ESTUDO: Scanner.nextLine(): consome o restante da linha.
        scanner.nextLine();
        return n;
    }

    // ESTUDO: Entrada: Scanner valida decimal e rejeita NaN e infinito.
    private double lerDouble(String msg) {
        // ESTUDO: Saída: exibe informação ou mensagem no console.
        System.out.print(msg);
        // ESTUDO: Scanner: valida o próximo dado antes da leitura, evitando exceção de entrada.
        if (!scanner.hasNextDouble()) {
            // ESTUDO: Scanner: valida o próximo dado antes da leitura, evitando exceção de entrada.
            if (scanner.hasNextLine())
                // ESTUDO: Scanner.nextLine(): consome o restante da linha.
                scanner.nextLine();
            return -1;
        }
        // ESTUDO: Scanner.nextDouble(): lê o decimal previamente validado.
        double d = scanner.nextDouble();
        // ESTUDO: Scanner.nextLine(): consome o restante da linha.
        scanner.nextLine();
        // ESTUDO: Validação numérica: verifica valores especiais de ponto flutuante.
        if (Double.isNaN(d) || Double.isInfinite(d))
            return -1;
        return d;
    }

    // ESTUDO: Entrada: lê uma linha e remove espaços das extremidades.
    private String lerTexto(String msg) {
        // ESTUDO: Saída: exibe informação ou mensagem no console.
        System.out.print(msg);
        // ESTUDO: Scanner: valida o próximo dado antes da leitura, evitando exceção de entrada.
        if (!scanner.hasNextLine())
            return "";
        // ESTUDO: Scanner.nextLine(): lê o texto; trim() remove espaços externos.
        return scanner.nextLine().trim();
    }

    // ESTUDO: Exibe opções comuns de CRUD e chama lerInt().
    private int submenu(String titulo) {
        // ESTUDO: System.out.println() exibe o conjunto de opções do menu.
        System.out.println("\n" + titulo);
        System.out.println("1 - Cadastrar\n2 - Listar\n3 - Buscar\n4 - Alterar\n5 - Remover\n0 - Voltar");
        // ESTUDO: Chama Menu.lerInt() para ler/validar a entrada.
        return lerInt("Escolha: ");
    }

    // ESTUDO: Despacha cadastro, listagem, busca, alteração e remoção de atividades.
    private void menuAtividades() {
        // ESTUDO: Chama Menu.submenu() para ler/validar a entrada.
        int op = submenu("ATIVIDADES");
        if (op == 1)
            // ESTUDO: Chamada interna: executa cadastrarAtividade() da própria classe.
            cadastrarAtividade();
        else if (op == 2)
            // ESTUDO: Chamada interna: executa listarAtividades() da própria classe.
            listarAtividades();
        else if (op == 3)
            // ESTUDO: Chamada interna: executa buscarAtividade() da própria classe.
            buscarAtividade();
        else if (op == 4)
            // ESTUDO: Chamada interna: executa alterarAtividade() da própria classe.
            alterarAtividade();
        else if (op == 5)
            // ESTUDO: Chamada interna: executa removerAtividade() da própria classe.
            removerAtividade();
        else if (op != 0)
            // ESTUDO: Saída: exibe informação ou mensagem no console.
            System.out.println("Opção inválida!");
    }

    // ESTUDO: Valida dados, cria a subclasse e chama Academia para cadastrar.
    private void cadastrarAtividade() {
        // ESTUDO: Chama Menu.lerInt() para ler/validar a entrada.
        int tipo = lerInt("Tipo (1-Musculação 2-Natação 3-Pilates): ");
        if (tipo < 1 || tipo > 3) {
            // ESTUDO: Saída: exibe informação ou mensagem no console.
            System.out.println("Entrada inválida.");
            return;
        }
        // ESTUDO: Chama Menu.lerTexto() para ler/validar a entrada.
        String nome = lerTexto("Nome: ");
        // ESTUDO: Validação de texto: verifica preenchimento ou formato.
        if (nome.isBlank()) {
            // ESTUDO: Saída: exibe informação ou mensagem no console.
            System.out.println("Entrada inválida.");
            return;
        }
        // ESTUDO: Chama Menu.lerDouble() para ler/validar a entrada.
        double valor = lerDouble("Valor base: ");
        if (valor <= 0) {
            // ESTUDO: Saída: exibe informação ou mensagem no console.
            System.out.println("Entrada inválida.");
            return;
        }
        int cap = 1;
        if (tipo != 1) {
            // ESTUDO: Chama Menu.lerInt() para ler/validar a entrada.
            cap = lerInt("Capacidade da turma: ");
            if (cap < 1) {
                // ESTUDO: Saída: exibe informação ou mensagem no console.
                System.out.println("Entrada inválida.");
                return;
            }
        }

        // ESTUDO: Contador estático: gera o próximo código.
        int cod = proxCodAtividade++;
        if (tipo == 1) {
            // ESTUDO: Instancia uma modalidade concreta de Atividade.
            System.out.println(academia.cadastrarAtividade(new Musculacao(cod, nome, valor)));
        } else if (tipo == 2) {
            // ESTUDO: Instancia uma modalidade concreta de Atividade.
            Natacao n = new Natacao(cod, nome, valor, cap);
            // ESTUDO: Agregação: registra o objeto concreto na lista de Atividade da Academia.
            System.out.println(academia.cadastrarAtividade(n));
            // ESTUDO: Interface: registra a MESMA referência na lista ComTurma da Academia.
            academia.cadastrarTurma(n);
        } else {
            // ESTUDO: Instancia uma modalidade concreta de Atividade.
            Pilates p = new Pilates(cod, nome, valor, cap);
            // ESTUDO: Agregação: registra o objeto concreto na lista de Atividade da Academia.
            System.out.println(academia.cadastrarAtividade(p));
            // ESTUDO: Interface: registra a MESMA referência na lista ComTurma da Academia.
            academia.cadastrarTurma(p);
        }
    }

    // ESTUDO: Percorre as atividades e chama descrever() polimorficamente.
    private void listarAtividades() {
        // ESTUDO: Delegação: chama Academia.getAtividades().
        ArrayList<Atividade> lista = academia.getAtividades();
        // ESTUDO: Consulta a quantidade de elementos ou se a coleção está vazia.
        if (lista.isEmpty())
            // ESTUDO: Saída: exibe informação ou mensagem no console.
            System.out.println("Nenhuma atividade.");
        // ESTUDO: Laço polimórfico: percorre objetos de subclasses pelo tipo Atividade.
        for (Atividade a : lista)
            // ESTUDO: Polimorfismo: Atividade.descrever() usa o preço da modalidade.
            System.out.println(a.descrever());
    }

    // ESTUDO: Lê o código e chama Academia.buscarAtividade().
    private void buscarAtividade() {
        // ESTUDO: Chama Menu.lerInt() para ler/validar a entrada.
        int cod = lerInt("Código: ");
        if (cod < 1) {
            // ESTUDO: Saída: exibe informação ou mensagem no console.
            System.out.println("Entrada inválida.");
            return;
        }
        // ESTUDO: Delegação: chama Academia.buscarAtividade().
        Atividade a = academia.buscarAtividade(cod);
        if (a == null)
            // ESTUDO: Saída: exibe informação ou mensagem no console.
            System.out.println("Atividade não encontrada");
        else
            // ESTUDO: Polimorfismo: Atividade.descrever() usa o preço da modalidade.
            System.out.println(a.descrever());
    }

    // ESTUDO: Valida novos dados e delega a alteração a Academia.
    private void alterarAtividade() {
        // ESTUDO: Chama Menu.lerInt() para ler/validar a entrada.
        int cod = lerInt("Código: ");
        if (cod < 1) {
            // ESTUDO: Saída: exibe informação ou mensagem no console.
            System.out.println("Entrada inválida.");
            return;
        }
        // ESTUDO: Delegação: chama Academia.buscarAtividade().
        if (academia.buscarAtividade(cod) == null) {
            // ESTUDO: Saída: exibe informação ou mensagem no console.
            System.out.println("Atividade não encontrada");
            return;
        }
        // ESTUDO: Chama Menu.lerTexto() para ler/validar a entrada.
        String nome = lerTexto("Novo nome: ");
        // ESTUDO: Validação de texto: verifica preenchimento ou formato.
        if (nome.isBlank()) {
            // ESTUDO: Saída: exibe informação ou mensagem no console.
            System.out.println("Entrada inválida.");
            return;
        }
        // ESTUDO: Chama Menu.lerDouble() para ler/validar a entrada.
        double valor = lerDouble("Novo valor base: ");
        if (valor <= 0) {
            // ESTUDO: Saída: exibe informação ou mensagem no console.
            System.out.println("Entrada inválida.");
            return;
        }
        // ESTUDO: Delegação: chama Academia.alterarAtividade().
        System.out.println(academia.alterarAtividade(cod, nome, valor));
    }

    // ESTUDO: Lê o código e delega a remoção a Academia.
    private void removerAtividade() {
        // ESTUDO: Chama Menu.lerInt() para ler/validar a entrada.
        int cod = lerInt("Código: ");
        if (cod < 1) {
            // ESTUDO: Saída: exibe informação ou mensagem no console.
            System.out.println("Entrada inválida.");
            return;
        }
        // ESTUDO: Delegação: chama Academia.removerAtividade().
        System.out.println(academia.removerAtividade(cod));
    }

    // ESTUDO: Despacha as operações de CRUD de alunos.
    private void menuAlunos() {
        // ESTUDO: Chama Menu.submenu() para ler/validar a entrada.
        int op = submenu("ALUNOS");
        if (op == 1)
            // ESTUDO: Chamada interna: executa cadastrarAluno() da própria classe.
            cadastrarAluno();
        else if (op == 2)
            // ESTUDO: Chamada interna: executa listarAlunos() da própria classe.
            listarAlunos();
        else if (op == 3)
            // ESTUDO: Chamada interna: executa buscarAluno() da própria classe.
            buscarAluno();
        else if (op == 4)
            // ESTUDO: Chamada interna: executa alterarAluno() da própria classe.
            alterarAluno();
        else if (op == 5)
            // ESTUDO: Delegação: chama Academia.removerAluno().
            System.out.println(academia.removerAluno(lerTexto("CPF: ")));
        else if (op != 0)
            // ESTUDO: Saída: exibe informação ou mensagem no console.
            System.out.println("Opção inválida!");
    }

    // ESTUDO: Valida dados, cria a subclasse de Aluno e cadastra em Academia.
    private void cadastrarAluno() {
        // ESTUDO: Chama Menu.lerInt() para ler/validar a entrada.
        int tipo = lerInt("Tipo (1-Regular 2-Estudante 3-Senior): ");
        if (tipo < 1 || tipo > 3) {
            // ESTUDO: Saída: exibe informação ou mensagem no console.
            System.out.println("Entrada inválida.");
            return;
        }
        // ESTUDO: Chama Menu.lerTexto() para ler/validar a entrada.
        String nome = lerTexto("Nome: ");
        // ESTUDO: Validação de texto: verifica preenchimento ou formato.
        if (nome.isBlank()) {
            // ESTUDO: Saída: exibe informação ou mensagem no console.
            System.out.println("Entrada inválida.");
            return;
        }
        // ESTUDO: Chama Menu.lerTexto() para ler/validar a entrada.
        String cpf = lerTexto("CPF (11 dígitos): ");
        // ESTUDO: Validação de texto: verifica preenchimento ou formato.
        if (!cpf.matches("[0-9]{11}")) {
            // ESTUDO: Saída: exibe informação ou mensagem no console.
            System.out.println("Entrada inválida.");
            return;
        }
        // ESTUDO: Chama Menu.lerInt() para ler/validar a entrada.
        int idade = lerInt("Idade: ");
        if (idade < 7) {
            // ESTUDO: Saída: exibe informação ou mensagem no console.
            System.out.println("Entrada inválida.");
            return;
        }

        // ESTUDO: Referência abstrata: poderá apontar para qualquer subclasse de Aluno.
        Aluno a;
        if (tipo == 1)
            // ESTUDO: Instancia uma subclasse concreta; a referência é do tipo Aluno.
            a = new AlunoRegular(nome, cpf, idade);
        else if (tipo == 2)
            // ESTUDO: Instancia uma subclasse concreta; a referência é do tipo Aluno.
            a = new AlunoEstudante(nome, cpf, idade);
        else
            // ESTUDO: Instancia uma subclasse concreta; a referência é do tipo Aluno.
            a = new AlunoSenior(nome, cpf, idade);
        // ESTUDO: Delegação: chama Academia.cadastrarAluno().
        System.out.println(academia.cadastrarAluno(a));
    }

    // ESTUDO: Percorre referências Aluno e chama descrever(), que usa o desconto concreto.
    private void listarAlunos() {
        // ESTUDO: Delegação: chama Academia.getAlunos().
        ArrayList<Aluno> lista = academia.getAlunos();
        // ESTUDO: Consulta a quantidade de elementos ou se a coleção está vazia.
        if (lista.isEmpty())
            // ESTUDO: Saída: exibe informação ou mensagem no console.
            System.out.println("Nenhum aluno.");
        // ESTUDO: Percorre objetos de categorias diferentes pelo tipo abstrato Aluno.
        for (Aluno a : lista)
            // ESTUDO: Aluno.descrever(): chama o desconto da categoria concreta.
            System.out.println(a.descrever());
    }

    // ESTUDO: Lê CPF, busca em Academia e mostra a descrição.
    private void buscarAluno() {
        // ESTUDO: Delegação: chama Academia.buscarAluno().
        Aluno a = academia.buscarAluno(lerTexto("CPF: "));
        if (a == null)
            // ESTUDO: Saída: exibe informação ou mensagem no console.
            System.out.println("Aluno não encontrado");
        else
            // ESTUDO: Aluno.descrever(): chama o desconto da categoria concreta.
            System.out.println(a.descrever());
    }

    // ESTUDO: Lê CPF e novos dados; valida e chama Academia.alterarAluno().
    private void alterarAluno() {
        // ESTUDO: Chama Menu.lerTexto() para ler/validar a entrada.
        String cpf = lerTexto("CPF: ");
        // ESTUDO: Delegação: chama Academia.buscarAluno().
        if (academia.buscarAluno(cpf) == null) {
            // ESTUDO: Saída: exibe informação ou mensagem no console.
            System.out.println("Aluno não encontrado");
            return;
        }
        // ESTUDO: Chama Menu.lerTexto() para ler/validar a entrada.
        String nome = lerTexto("Novo nome: ");
        // ESTUDO: Validação de texto: verifica preenchimento ou formato.
        if (nome.isBlank()) {
            // ESTUDO: Saída: exibe informação ou mensagem no console.
            System.out.println("Entrada inválida.");
            return;
        }
        // ESTUDO: Chama Menu.lerInt() para ler/validar a entrada.
        int idade = lerInt("Nova idade: ");
        if (idade < 7) {
            // ESTUDO: Saída: exibe informação ou mensagem no console.
            System.out.println("Entrada inválida.");
            return;
        }
        // ESTUDO: Delegação: chama Academia.alterarAluno().
        System.out.println(academia.alterarAluno(cpf, nome, idade));
    }

    // ESTUDO: Lê CPF e códigos até 0; delega cada contratação a Academia.matricular().
    private void matricular() {
        // ESTUDO: Chama Menu.lerTexto() para ler/validar a entrada.
        String cpf = lerTexto("CPF do aluno: ");
        // ESTUDO: Delegação: chama Academia.buscarAluno().
        if (academia.buscarAluno(cpf) == null) {
            // ESTUDO: Saída: exibe informação ou mensagem no console.
            System.out.println("Aluno não encontrado");
            return;
        }
        while (true) {
            // ESTUDO: Chamada interna: executa listarAtividades() da própria classe.
            listarAtividades();
            // ESTUDO: Chama Menu.lerInt() para ler/validar a entrada.
            int cod = lerInt("Código da atividade (0 encerra): ");
            if (cod == 0)
                return;
            if (cod < 0) {
                // ESTUDO: Saída: exibe informação ou mensagem no console.
                System.out.println("Entrada inválida.");
                return;
            }
            // ESTUDO: Delegação: chama Academia.matricular().
            System.out.println(academia.matricular(cpf, cod));
        }
    }

    // ESTUDO: Percorre referências ComTurma e chama seus métodos polimorficamente.
    private void listarTurmas() {
        // ESTUDO: Delegação: chama Academia.getTurmas().
        ArrayList<ComTurma> lista = academia.getTurmas();
        // ESTUDO: Consulta a quantidade de elementos ou se a coleção está vazia.
        if (lista.isEmpty())
            // ESTUDO: Saída: exibe informação ou mensagem no console.
            System.out.println("Nenhuma turma.");
        // ESTUDO: Laço polimórfico: percorre implementações distintas usando o tipo ComTurma.
        for (ComTurma turma : lista)
            // ESTUDO: Interface: getCodigoTurma() e descrever() vêm da implementação concreta.
            System.out.println("Turma #" + turma.getCodigoTurma() + " - " + turma.descrever());
    }

    // ESTUDO: Lê CPF e código da turma; chama Academia.inscrever().
    private void inscrever() {
        // ESTUDO: Chama Menu.lerTexto() para ler/validar a entrada.
        String cpf = lerTexto("CPF do aluno: ");
        // ESTUDO: Chamada interna: executa listarTurmas() da própria classe.
        listarTurmas();
        // ESTUDO: Chama Menu.lerInt() para ler/validar a entrada.
        int codigoTurma = lerInt("Código da turma: ");
        if (codigoTurma < 1) {
            // ESTUDO: Saída: exibe informação ou mensagem no console.
            System.out.println("Entrada inválida.");
            return;
        }
        // ESTUDO: Delegação: chama Academia.inscrever().
        System.out.println(academia.inscrever(cpf, codigoTurma));
    }

    // ESTUDO: Lê CPF e código; chama Academia.cancelarInscricao().
    private void cancelarInscricao() {
        // ESTUDO: Chama Menu.lerTexto() para ler/validar a entrada.
        String cpf = lerTexto("CPF do aluno: ");
        // ESTUDO: Chamada interna: executa listarTurmas() da própria classe.
        listarTurmas();
        // ESTUDO: Chama Menu.lerInt() para ler/validar a entrada.
        int codigoTurma = lerInt("Código da turma: ");
        if (codigoTurma < 1) {
            // ESTUDO: Saída: exibe informação ou mensagem no console.
            System.out.println("Entrada inválida.");
            return;
        }
        // ESTUDO: Delegação: chama Academia.cancelarInscricao().
        System.out.println(academia.cancelarInscricao(cpf, codigoTurma));
    }

    // ESTUDO: Lê a opção e chama o método de Relatorio correspondente.
    private void menuRelatorios() {
        // ESTUDO: System.out.println() exibe o conjunto de opções do menu.
        System.out.println("\nRELATÓRIOS");
        System.out.println("1 - Turmas com vagas\n2 - Mensalidade de um aluno\n3 - Alunos por atividade\n4 - Faturamento do mês\n0 - Voltar");
        // ESTUDO: Chama Menu.lerInt() para ler/validar a entrada.
        int op = lerInt("Escolha: ");
        if (op == 1)
            // ESTUDO: Delegação: chama Relatorio.turmasComVagas() para gerar o texto.
            System.out.println(relatorios.turmasComVagas());
        else if (op == 2)
            // ESTUDO: Delegação: chama Relatorio.mensalidadeDoAluno() para gerar o texto.
            System.out.println(relatorios.mensalidadeDoAluno(lerTexto("CPF: ")));
        else if (op == 3)
            // ESTUDO: Delegação: chama Relatorio.alunosPorAtividade() para gerar o texto.
            System.out.println(relatorios.alunosPorAtividade());
        else if (op == 4)
            // ESTUDO: Delegação: chama Relatorio.faturamentoDoMes() para gerar o texto.
            System.out.println(relatorios.faturamentoDoMes());
        else if (op != 0)
            System.out.println("Opção inválida!");
    }
}
