
package matriculas;

import alunos.Aluno;
import atividades.Atividade;
import java.util.ArrayList;
import java.util.List;
import turmas.ComTurma;


public class Matricula {
private static int proximoCodigo  = 1;
private int codigo; 
private Aluno aluno; 
private List<Atividade> atividades;
private boolean ativa;
private List<ComTurma> turmas;

public Matricula(Aluno aluno) {
    if(aluno == null){
        throw new IllegalArgumentException("Aluno inválido");
    }
    this.codigo = proximoCodigo++;
    this.aluno = aluno;
    this.atividades = new ArrayList <>();
    this.ativa = true;
    this.turmas = new ArrayList <>();
}

    private static int proximoCodigo = 1;
    private int codigo;
    private Aluno aluno;
    private List<Atividade> atividades;
    private List<ComTurma> turmas; // FIX
    private boolean ativa;

    public Matricula(Aluno aluno) {
        if (aluno == null) {
            throw new IllegalArgumentException("Aluno inválido");
        }

        this.codigo = proximoCodigo++;
        this.aluno = aluno;
        this.atividades = new ArrayList<>();
        this.turmas = new ArrayList<>(); // FIX
        this.ativa = true;
    }

    public int getCodigo() {
        return codigo;
    }

public List<ComTurma> getTurmas() {
    return  new ArrayList<>(turmas);
}

public boolean possuiAtividade(Atividade atividade){ 
    return atividades.contains(atividade);
}

    public List<Atividade> getAtividades() {
        return new ArrayList<>(atividades);
    }

    // FIX
    public List<ComTurma> getTurmas() {
        return new ArrayList<>(turmas);
    }

    public boolean possuiAtividade(Atividade atividade) {
        return atividades.contains(atividade);
    }

    public void adicionarAtividade(Atividade atividade) {
        if (atividade == null) {
            throw new IllegalArgumentException("Atividade inválida");
        }

        if (!this.ativa) {
            throw new IllegalStateException("Matricula trancada");
        }

        if (!atividades.contains(atividade)) {
            atividades.add(atividade);
        }
    }

    public boolean removerAtividade(Atividade atividade) {
        return atividades.remove(atividade);
    }

public void adicionarTurma(ComTurma turma){
    if(turma == null){
        throw new IllegalArgumentException("Turma Inválida");
    }
    if (!this.ativa){
        throw new IllegalStateException("Matrícula Trancada");
    }
    if(!turmas.contains(turma)){
        turmas.add(turma);
    }
    if(turma instanceof Atividade && !atividades.contains(turma)){
        atividades.add((Atividade)turma);
    }
}
public boolean removerTurma(ComTurma turma){
    if(turma == null){
        return  false;
    }
    boolean removida = turmas.remove(turma);
    if(turma instanceof Atividade){
        atividades.remove(turma);
    }
    return removida;
}
    public void trancar(){
        this.ativa = false;
    }

    public void reativar() {
        this.ativa = true;
    }

    public double calcularMensalidadeBruta() {
        double total = 0.0;

        for (Atividade atividade : atividades) {
            total += atividade.calcularMensalidade();
        }

        return total;
    }

    public double calcularMensalidadeComDesconto() {
        double bruta = calcularMensalidadeBruta();
        double desconto = aluno.percentualDeDesconto();

        return bruta * (1.0 - desconto);
    }

    @Override
    public String toString() {
        return "Matrícula #" + codigo
                + "| Aluno: " + aluno.consultarNome()
                + "| (CPF:" + aluno.consultarCpf() + ")"
                + "| Status:" + (ativa ? "Ativo" : "Trancado")
                + "| Atividades: " + atividades.size();
    }
}
