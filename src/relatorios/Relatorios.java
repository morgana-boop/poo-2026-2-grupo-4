package relatorios;

import alunos.Aluno;
import atividades.Atividade;
import core.Academia;
import java.util.ArrayList;
import matriculas.Matricula;
import turmas.ComTurma;

// só monta e devolve texto; quem imprime é o Menu
public class Relatorios {

    private final Academia academia;

    public Relatorios(Academia academia) {
        this.academia = academia;
    }

    // a posição exibida é a mesma usada em Academia.inscrever/cancelarInscricao
    public String turmasComVagas() {
        ArrayList<ComTurma> turmas = academia.getTurmas();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < turmas.size(); i++) {
            if (turmas.get(i).vagasDisponiveis() > 0) {
                sb.append(i + 1).append(" - ").append(turmas.get(i).descrever()).append("\n");
            }
        }
        return sb.length() == 0 ? "Nenhuma turma com vagas" : sb.toString().trim();
    }

    public String mensalidadeDoAluno(String cpf) {
        Aluno a = academia.buscarAluno(cpf);
        if (a == null) {
            return "Aluno não encontrado";
        }
        Matricula m = academia.buscarMatricula(cpf);
        if (m == null) {
            return "Aluno não matriculado";
        }
        if (!m.verificacaoAtiva()) {
            return "Matrícula trancada";
        }
        return a.consultarNome() + " | Bruta: R$ " + String.format("%.2f", m.calcularMensalidadeBruta())
                + " | Desconto: " + Math.round(a.percentualDeDesconto() * 100) + "%"
                + " | Total: R$ " + String.format("%.2f", m.calcularMensalidadeComDesconto());
    }

    public String alunosPorAtividade() {
        ArrayList<Atividade> atividades = academia.getAtividades();
        if (atividades.isEmpty()) {
            return "Nenhuma atividade";
        }
        StringBuilder sb = new StringBuilder();
        for (Atividade at : atividades) {
            ArrayList<String> nomes = new ArrayList<>();
            for (Matricula m : academia.getMatriculas()) {
                if (m.verificacaoAtiva() && m.possuiAtividade(at)) {
                    nomes.add(m.getAluno().consultarNome());
                }
            }
            sb.append(at.getNome()).append(" (#").append(at.getCodigo()).append("): ")
                    .append(nomes.size()).append(" aluno(s)");
            if (!nomes.isEmpty()) {
                sb.append(" - ").append(String.join(", ", nomes));
            }
            sb.append("\n");
        }
        return sb.toString().trim();
    }

    public String faturamentoDoMes() {
        double total = 0;
        for (Matricula m : academia.getMatriculas()) {
            if (m.verificacaoAtiva()) {
                total += m.calcularMensalidadeComDesconto();
            }
        }
        return "Faturamento do mês: R$ " + String.format("%.2f", total);
    }
}
