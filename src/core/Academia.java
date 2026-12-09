package core;

import java.util.*;
import atividades.*;
import alunos.*;
import turmas.*;
import matriculas.Matricula;
import matriculas.GerenciadorMatriculas;

// ALTERADO (Menu): esta classe só gerencia as listas; não lê nem imprime.
// Os métodos devolvem String (mensagem) que o Menu exibe.
public class Academia {

    private ArrayList<Aluno> alunos = new ArrayList<>();
    private ArrayList<Atividade> atividades = new ArrayList<>();
    private ArrayList<ComTurma> turmas = new ArrayList<>();
    private final GerenciadorMatriculas matriculas = new GerenciadorMatriculas();

    public Academia() {
    }

    // ---------- consultas ----------

    public ArrayList<Aluno> getAlunos() {
        return new ArrayList<>(alunos);
    }

    public ArrayList<Atividade> getAtividades() {
        return new ArrayList<>(atividades);
    }

    public ArrayList<ComTurma> getTurmas() {
        return new ArrayList<>(turmas);
    }

    public ArrayList<Matricula> getMatriculas() {
        return new ArrayList<>(matriculas.listar());
    }

    public Aluno buscarAluno(String cpf) {
        for (Aluno a : alunos) {
            if (a.consultarCpf().equals(cpf)) {
                return a;
            }
        }
        return null;
    }

    public Atividade buscarAtividade(int codigo) {
        for (Atividade a : atividades) {
            if (a.getCodigo() == codigo) {
                return a;
            }
        }
        return null;
    }

    public Matricula buscarMatricula(String cpf) {
        return matriculas.buscarPorCpf(cpf);
    }

    public ComTurma buscarTurma(int codigoTurma) {
        for (ComTurma turma : turmas) {
            if (turma.getCodigoTurma() == codigoTurma) {
                return turma;
            }
        }
        return null;
    }

    // ---------- cadastros ----------

    public String cadastrarAtividade(Atividade atividade) {
        if (buscarAtividade(atividade.getCodigo()) != null) {
            return "Atividade já cadastrada";
        }

        atividades.add(atividade); // O menu registra Natação e Pilates também em turmas.

        return "Atividade cadastrada: " + atividade.descrever();
    }

    public String cadastrarAluno(Aluno aluno) {
        if (buscarAluno(aluno.consultarCpf()) != null) {
            return "Aluno já cadastrado";
        }

        alunos.add(aluno);
        return "Aluno cadastrado: " + aluno.descrever();
    }

    public String cadastrarTurma(ComTurma turma) {
        if (buscarTurma(turma.getCodigoTurma()) != null) {
            return "Turma já cadastrada";
        }

        turmas.add(turma);
        return "Turma cadastrada: " + turma.descrever();
    }

    // ---------- alterar / remover ----------

    public String alterarAluno(String cpf, String nome, int idade) {
        Aluno a = buscarAluno(cpf);
        if (a == null) {
            return "Aluno não encontrado";
        }

        a.alterarNome(nome);
        a.alterarIdade(idade);

        return "Aluno alterado: " + a.descrever();
    }

    public String alterarAtividade(int codigo, String nome, double valorBase) {
        Atividade at = buscarAtividade(codigo);
        if (at == null) {
            return "Atividade não encontrada";
        }

        at.alterarNome(nome);
        at.alterarValorBase(valorBase);

        return "Atividade alterada: " + at.descrever();
    }

    public String removerAluno(String cpf) {
        Aluno a = buscarAluno(cpf);
        if (a == null) {
            return "Aluno não encontrado";
        }

        Matricula m = buscarMatricula(cpf);
        if (m != null) {
            // ALTERADO (Menu): não remove o que está em uso
            if (m.verificacaoAtiva()) {
                return "Aluno com matrícula ativa. Tranque a matrícula antes de remover";
            }
            matriculas.removerPorCodigo(m.getCodigo());
        }

        alunos.remove(a);
        return "Aluno removido";
    }

    public String removerAtividade(int codigo) {
        Atividade at = buscarAtividade(codigo);
        if (at == null) {
            return "Atividade não encontrada";
        }

        // Não remove o que está em uso; remove da lista de atividades e
        // da lista de turmas, quando aplicável.
        for (Matricula m : matriculas.listar()) {
            if (m.possuiAtividade(at) || m.getTurmas().contains(at)) {
                return "Atividade em uso por matrículas. Não pode ser removida";
            }
        }

        atividades.remove(at);
        turmas.remove(at);

        return "Atividade removida";
    }

    // ---------- matrículas e turmas ----------

    public String matricular(String cpf, int codigoAtividade) {
        Aluno aluno = buscarAluno(cpf);
        if (aluno == null) {
            return "Aluno não encontrado";
        }

        Atividade atividade = buscarAtividade(codigoAtividade);
        if (atividade == null) {
            return "Atividade não encontrada";
        }

        Matricula m = buscarMatricula(cpf);
        if (m == null) {
            m = matriculas.cadastrar(aluno);
        } else if (!m.verificacaoAtiva()) {
            return "Aluno com matrícula trancada";
        }

        if (m.possuiAtividade(atividade)) {
            return "Aluno já matriculado nessa atividade";
        }

        m.adicionarAtividade(atividade);
        return "Aluno matriculado em " + atividade.getNome();
    }

    public String inscrever(String cpf, int codigoTurma) {
        Aluno aluno = buscarAluno(cpf);
        if (aluno == null) {
            return "Aluno não encontrado";
        }
        ComTurma turma = buscarTurma(codigoTurma);
        if (turma == null) {
            return "Turma não encontrada";
        }

        return inscreverEmTurma(aluno, turma);
    }

    public String inscreverEmTurma(Aluno aluno, ComTurma turma) {
        if (buscarAluno(aluno.consultarCpf()) == null) {
            return "Aluno não cadastrado";
        }

        if (!turmas.contains(turma)) {
            return "Turma não cadastrada";
        }

        Matricula m = buscarMatricula(aluno.consultarCpf());
        if (m == null) {
            return "Aluno não matriculado";
        }
        if (!m.verificacaoAtiva()) {
            return "Aluno com matrícula trancada";
        }
        if (m.getTurmas().contains(turma)) {
            return "Aluno já inscrito nessa turma";
        }
        if (turma.exigeAtividadeContratada() && !m.getAtividades().contains(turma)) {
            return "Aluno não matriculado na atividade correspondente à turma";
        }
        if (!turma.ocuparVaga()) {
            return "Turma lotada";
        }

        m.adicionarTurma(turma);
        return "Inscrição realizada";
    }

    public String cancelarInscricao(String cpf, int codigoTurma) {
        Aluno aluno = buscarAluno(cpf);
        if (aluno == null) {
            return "Aluno não encontrado";
        }
        ComTurma turma = buscarTurma(codigoTurma);
        if (turma == null) {
            return "Turma não encontrada";
        }

        return cancelarInscricao(aluno, turma);
    }

    public String cancelarInscricao(Aluno aluno, ComTurma turma) {
        Matricula m = buscarMatricula(aluno.consultarCpf());
        if (m == null) {
            return "Aluno não matriculado";
        }
        if (!m.verificacaoAtiva()) {
            return "Aluno com matrícula trancada";
        }
        if (!m.getTurmas().contains(turma)) {
            return "Aluno não inscrito nessa turma";
        }

        m.removerTurma(turma);
        turma.liberarVaga();
        return "Inscrição cancelada";
    }

    public String trancarMatricula(String cpf) {
        Matricula m = buscarMatricula(cpf);
        if (m == null) {
            return "Aluno não matriculado";
        }
        if (!m.verificacaoAtiva()) {
            return "Matrícula já trancada";
        }

        matriculas.alterarStatus(m.getCodigo(), false);
        return "Matrícula trancada";
    }

    public String reativarMatricula(String cpf) {
        Matricula m = buscarMatricula(cpf);
        if (m == null) {
            return "Aluno não matriculado";
        }
        if (m.verificacaoAtiva()) {
            return "Matrícula já ativa";
        }
        matriculas.alterarStatus(m.getCodigo(), true);
        return "Matrícula reativada. Realize novas inscrições nas turmas desejadas";
    }

    public double calcularFaturamentoMensal() {
        return matriculas.calcularReceitaMensalAtiva();
    }

    public int contarMatriculasAtivas() {
        return matriculas.contarAtivas();
    }
}
