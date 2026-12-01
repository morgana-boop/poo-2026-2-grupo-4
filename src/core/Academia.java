package core;

import java.util.*;
import atividades.*;
import alunos.*;
import turmas.*;
import matriculas.Matricula;

// ALTERADO (Menu): esta classe só gerencia as listas; não lê nem imprime.
// Os métodos devolvem String (mensagem) que o Menu exibe.
public class Academia {

    private ArrayList<Aluno> alunos = new ArrayList<>();
    private ArrayList<Atividade> atividades = new ArrayList<>();
    private ArrayList<ComTurma> turmas = new ArrayList<>();
    private ArrayList<Matricula> matriculas = new ArrayList<>();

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
        return new ArrayList<>(matriculas);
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
        for (Matricula m : matriculas) {
            if (m.getAluno().consultarCpf().equals(cpf)) {
                return m;
            }
        }
        return null;
    }

    // ---------- cadastros ----------

    public String cadastrarAtividade(Atividade atividade) {
        if (buscarAtividade(atividade.getCodigo()) != null) {
            return "Atividade já cadastrada";
        }

        atividades.add(atividade); // ALTERADO (Menu): sem instanceof; o Menu põe Natação/Pilates também em turmas (cadastrarTurma)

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
        if (turmas.contains(turma)) {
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
            matriculas.remove(m);
        }

        alunos.remove(a);
        return "Aluno removido";
    }

    public String removerAtividade(int codigo) {
        Atividade at = buscarAtividade(codigo);
        if (at == null) {
            return "Atividade não encontrada";
        }

        // ALTERADO (Menu): não remove o que está em uso; sem instanceof (remove das duas listas)
        for (Matricula m : matriculas) {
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
            m = new Matricula(aluno);
            matriculas.add(m);
        } else if (!m.verificacaoAtiva()) {
            return "Aluno com matrícula trancada";
        }

        if (m.possuiAtividade(atividade)) {
            return "Aluno já matriculado nessa atividade";
        }

        m.adicionarAtividade(atividade);
        return "Aluno matriculado em " + atividade.getNome();
    }

    public String inscrever(String cpf, int posicao) {
        Aluno aluno = buscarAluno(cpf);
        if (aluno == null) {
            return "Aluno não encontrado";
        }
        if (posicao < 1 || posicao > turmas.size()) {
            return "Turma não encontrada";
        }

        return inscreverEmTurma(aluno, turmas.get(posicao - 1));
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
        if (!turma.ocuparVaga()) {
            return "Turma lotada";
        }

        m.adicionarTurma(turma);
        return "Inscrição realizada";
    }

    public String cancelarInscricao(String cpf, int posicao) {
        Aluno aluno = buscarAluno(cpf);
        if (aluno == null) {
            return "Aluno não encontrado";
        }
        if (posicao < 1 || posicao > turmas.size()) {
            return "Turma não encontrada";
        }

        return cancelarInscricao(aluno, turmas.get(posicao - 1));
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

        for (ComTurma t : new ArrayList<>(m.getTurmas())) {
            m.removerTurma(t);
            t.liberarVaga();
        }

        m.trancar();
        return "Matrícula trancada";
    }
}
