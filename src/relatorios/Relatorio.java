package relatorios;

import alunos.Aluno;
import atividades.Atividade;
import core.Academia;
import java.util.ArrayList;
import matriculas.Matricula;
import turmas.ComTurma;

public class Relatorio {

    private final Academia academia;

    // ESTUDO: Construtor: recebe Academia existente (associação), sem criar outra.
    public Relatorio(Academia academia) {
        if (academia == null) {
            // ESTUDO: Validação: lança exceção para parâmetro ou estado inválido.
            throw new IllegalArgumentException("Academia inválida");
        }
        // ESTUDO: Associação: relatório compartilha a instância de Academia recebida.
        this.academia = academia;
    }

    // ESTUDO: Percorre ComTurma e mostra somente as turmas com vagas.
    public String turmasComVagas() {
        // ESTUDO: Delegação: chama Academia.getTurmas().
        ArrayList<ComTurma> turmas = academia.getTurmas();
        // ESTUDO: StringBuilder: constrói ou converte o texto do relatório.
        StringBuilder sb = new StringBuilder();
        // ESTUDO: StringBuilder: constrói ou converte o texto do relatório.
        sb.append("=== TURMAS COM VAGAS ===");

        boolean encontrou = false;
        // ESTUDO: Laço polimórfico: percorre implementações distintas usando o tipo ComTurma.
        for (ComTurma turma : turmas) {
            // ESTUDO: Interface: chama o default, que usa vagasDisponiveis() da implementação.
            if (turma != null && turma.temVagaDisponivel()) {
                // ESTUDO: Interface: getCodigoTurma() e descrever() vêm da implementação concreta.
                sb.append("\nTurma #").append(turma.getCodigoTurma()).append(" - ").append(turma.descrever());
                encontrou = true;
            }
        }

        if (!encontrou) {
            return "Nenhuma turma com vagas disponíveis.";
        }

        // ESTUDO: StringBuilder: constrói ou converte o texto do relatório.
        return sb.toString();
    }

    // ESTUDO: Busca aluno e matrícula, chama os cálculos e formata o relatório.
    public String mensalidadeDoAluno(String cpf) {
        // ESTUDO: Validação de texto: verifica preenchimento ou formato.
        if (cpf == null || cpf.isBlank()) {
            return "CPF inválido";
        }

        // ESTUDO: Método de String: formata ou extrai parte do texto.
        String cpfLimpo = cpf.trim();
        // ESTUDO: Delegação: chama Academia.buscarAluno().
        Aluno aluno = academia.buscarAluno(cpfLimpo);
        if (aluno == null) {
            return "Aluno não encontrado";
        }

        // ESTUDO: Delegação: chama Academia.buscarMatricula().
        Matricula matricula = academia.buscarMatricula(cpfLimpo);
        if (matricula == null) {
            return "Aluno não matriculado";
        }

        // ESTUDO: Chama Matricula: soma os preços das atividades.
        double valorBruto = matricula.calcularMensalidadeBruta();
        // ESTUDO: Chama Matricula: calcula a diferença entre bruto e final.
        double economia = matricula.calcularEconomiaMensal();
        // ESTUDO: Delega à Matricula o cálculo de preço e desconto polimórficos.
        double valorFinal = matricula.calcularMensalidadeComDesconto();
        // ESTUDO: Consulta Matricula.verificacaoAtiva() para verificar o estado.
        String status = matricula.verificacaoAtiva() ? "Ativa" : "Trancada";

        // ESTUDO: Método estático: formata o texto com os valores recebidos.
        return String.format(
                "=== MENSALIDADE DO ALUNO ===%n"
                        + "Aluno: %s | Tipo: %s (%s de desconto)%n"
                        + "Matrícula #%d | Status: %s%n"
                        + "Valor bruto: R$ %.2f%n"
                        + "Desconto aplicado: R$ %.2f%n"
                        + "Mensalidade final: R$ %.2f",
                // ESTUDO: Encapsulamento: chama Aluno.consultarNome().
                aluno.consultarNome(),
                // ESTUDO: Polimorfismo: executa consultarTipo() da categoria concreta de Aluno.
                aluno.consultarTipo(),
                // ESTUDO: Encapsulamento: chama Aluno.consultarDescontoEmTexto().
                aluno.consultarDescontoEmTexto(),
                // ESTUDO: Getter de Matricula: identifica a matrícula.
                matricula.getCodigo(),
                status,
                valorBruto,
                economia,
                valorFinal);
    }

    // ESTUDO: Cruza atividades e matrículas ativas para listar os alunos de cada modalidade.
    public String alunosPorAtividade() {
        // ESTUDO: Delegação: chama Academia.getAtividades().
        ArrayList<Atividade> atividades = academia.getAtividades();
        // ESTUDO: Consulta a quantidade de elementos ou se a coleção está vazia.
        if (atividades.isEmpty()) {
            return "Nenhuma atividade cadastrada.";
        }

        // ESTUDO: Delegação: chama Academia.getMatriculas().
        ArrayList<Matricula> matriculas = academia.getMatriculas();
        // ESTUDO: StringBuilder: constrói ou converte o texto do relatório.
        StringBuilder sb = new StringBuilder();
        // ESTUDO: StringBuilder: constrói ou converte o texto do relatório.
        sb.append("=== ALUNOS POR ATIVIDADE ===");

        // ESTUDO: Laço polimórfico: percorre objetos de subclasses pelo tipo Atividade.
        for (Atividade atividade : atividades) {
            // ESTUDO: Polimorfismo: descreve a atividade concreta e calcula seu preço.
            sb.append("\n").append(atividade.descrever());
            boolean temAluno = false;

            // ESTUDO: Percorre a coleção de matrículas para consultar ou filtrar.
            for (Matricula matricula : matriculas) {
                // ESTUDO: Consulta Matricula.verificacaoAtiva() para verificar o estado.
                if (matricula != null && matricula.verificacaoAtiva() && matricula.possuiAtividade(atividade)) {
                    // ESTUDO: Associação Matricula → Aluno: descreve a categoria concreta.
                    sb.append("\n  - ").append(matricula.getAluno().descrever());
                    temAluno = true;
                }
            }

            if (!temAluno) {
                // ESTUDO: StringBuilder: constrói ou converte o texto do relatório.
                sb.append("\n  Nenhum aluno ativo nesta atividade.");
            }
        }

        // ESTUDO: StringBuilder: constrói ou converte o texto do relatório.
        return sb.toString();
    }

    // ESTUDO: Consulta Academia para obter receita e quantidade de matrículas ativas.
    public String faturamentoDoMes() {
        // ESTUDO: Delegação: chama Academia.calcularFaturamentoMensal().
        double total = academia.calcularFaturamentoMensal();
        // ESTUDO: Delegação: chama Academia.contarMatriculasAtivas().
        int ativas = academia.contarMatriculasAtivas();

        // ESTUDO: Método estático: formata o texto com os valores recebidos.
        return String.format(
                "=== FATURAMENTO DO MÊS ===%n"
                        + "Matrículas ativas: %d%n"
                        + "Faturamento total: R$ %.2f",
                ativas,
                total);
    }
}
