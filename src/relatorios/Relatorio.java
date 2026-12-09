package relatorios;

import alunos.Aluno;
import atividades.Atividade;
import core.Academia;
import java.util.ArrayList;
import matriculas.Matricula;
import turmas.ComTurma;

public class Relatorio {

    private final Academia academia;

    public Relatorio(Academia academia) {
        if (academia == null) {
            throw new IllegalArgumentException("Academia inválida");
        }
        this.academia = academia;
    }

    public String turmasComVagas() {
        ArrayList<ComTurma> turmas = academia.getTurmas();
        StringBuilder sb = new StringBuilder();
        sb.append("=== TURMAS COM VAGAS ===");

        boolean encontrou = false;
        for (ComTurma turma : turmas) {
            if (turma != null && turma.temVagaDisponivel()) {
                sb.append("\n").append(turma.descrever());
                encontrou = true;
            }
        }

        if (!encontrou) {
            return "Nenhuma turma com vagas disponíveis.";
        }

        return sb.toString();
    }

    public String mensalidadeDoAluno(String cpf) {
        if (cpf == null || cpf.isBlank()) {
            return "CPF inválido";
        }

        String cpfLimpo = cpf.trim();
        Aluno aluno = academia.buscarAluno(cpfLimpo);
        if (aluno == null) {
            return "Aluno não encontrado";
        }

        Matricula matricula = academia.buscarMatricula(cpfLimpo);
        if (matricula == null) {
            return "Aluno não matriculado";
        }

        double valorBruto = matricula.calcularMensalidadeBruta();
        double economia = matricula.calcularEconomiaMensal();
        double valorFinal = matricula.calcularMensalidadeComDesconto();
        String status = matricula.verificacaoAtiva() ? "Ativa" : "Trancada";

        return String.format(
                "=== MENSALIDADE DO ALUNO ===%n"
                        + "Aluno: %s | Tipo: %s (%s de desconto)%n"
                        + "Matrícula #%d | Status: %s%n"
                        + "Valor bruto: R$ %.2f%n"
                        + "Desconto aplicado: R$ %.2f%n"
                        + "Mensalidade final: R$ %.2f",
                aluno.consultarNome(),
                aluno.consultarTipo(),
                aluno.consultarDescontoEmTexto(),
                matricula.getCodigo(),
                status,
                valorBruto,
                economia,
                valorFinal);
    }

    public String alunosPorAtividade() {
        ArrayList<Atividade> atividades = academia.getAtividades();
        if (atividades.isEmpty()) {
            return "Nenhuma atividade cadastrada.";
        }

        ArrayList<Matricula> matriculas = academia.getMatriculas();
        StringBuilder sb = new StringBuilder();
        sb.append("=== ALUNOS POR ATIVIDADE ===");

        for (Atividade atividade : atividades) {
            sb.append("\n").append(atividade.descrever());
            boolean temAluno = false;

            for (Matricula matricula : matriculas) {
                if (matricula != null && matricula.verificacaoAtiva() && matricula.possuiAtividade(atividade)) {
                    sb.append("\n  - ").append(matricula.getAluno().descrever());
                    temAluno = true;
                }
            }

            if (!temAluno) {
                sb.append("\n  Nenhum aluno ativo nesta atividade.");
            }
        }

        return sb.toString();
    }

    public String faturamentoDoMes() {
        ArrayList<Matricula> matriculas = academia.getMatriculas();
        double total = 0.0;
        int ativas = 0;

        for (Matricula matricula : matriculas) {
            if (matricula != null && matricula.verificacaoAtiva()) {
                total += matricula.calcularMensalidadeComDesconto();
                ativas++;
            }
        }

        return String.format(
                "=== FATURAMENTO DO MÊS ===%n"
                        + "Matrículas ativas: %d%n"
                        + "Faturamento total: R$ %.2f",
                ativas,
                total);
    }
}
