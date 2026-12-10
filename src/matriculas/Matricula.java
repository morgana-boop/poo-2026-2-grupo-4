package matriculas;

import alunos.Aluno;
import atividades.Atividade;
import java.util.ArrayList;
import java.util.List;
import turmas.ComTurma;

public class Matricula {
    private static int proximoCodigo = 1;
    private int codigo; 
    private Aluno aluno; 
    private List<Atividade> atividades;
    private boolean ativa;
    private List<ComTurma> turmas;

public Matricula(Aluno aluno) {
    if(aluno == null) {
        throw new IllegalArgumentException("Aluno inválido ");
    }
    this.codigo = proximoCodigo++;
    this.aluno = aluno;
    this.atividades = new ArrayList <>();
    this.ativa = true;
    this.turmas = new ArrayList <>();
}

public int getCodigo() {
    return codigo;
}

public Aluno getAluno() {
    return aluno;
}

public boolean verificacaoAtiva() {
    return ativa;
}

public List<Atividade> getAtividades() {
    return new ArrayList<>(atividades);
}

public List<ComTurma> getTurmas() {
    return  new ArrayList<>(turmas);
}

public int quantidadeAtividades() {
    return atividades.size();
}

public int quantidadeTurmas() {
    return turmas.size();
}

public boolean possuiAtividade(Atividade atividade){ 
    if(atividade == null) {
        return false;
    }
    return atividades.contains(atividade);
}

public boolean possuiTurmas(ComTurma turma) {
    if (turma == null) {
        return false;
    }
    return turmas.contains(turma);
}
public void adicionarAtividade(Atividade atividade){
    if(atividade == null){
        throw new IllegalArgumentException("Atividade inválida");
    }
    if(!this.ativa){
        throw new IllegalStateException("Matricula trancada");
    }
    if(!atividades.contains(atividade)){
        atividades.add(atividade);
    }
}

public boolean removerAtividade(Atividade atividade) {
        if(atividade == null) {
            return false;
        }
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
}
public boolean removerTurma(ComTurma turma){
    if(turma == null){
        return  false;
    }
    return turmas.remove(turma);
}
    public void trancar(){
        if (!ativa) {
            return;
        }
        for (ComTurma turma : turmas) {
            turma.liberarVaga();
        }
        turmas.clear();
        this.ativa = false;
    }

    public void trancarComValidacao() {
        if(!this.ativa) {
            throw new IllegalStateException("A matrícula já está trancada");
        }
        trancar();
    }
    public void reativar(){
        this.ativa = true;
    }

    public void reativarComValidacao() {
        if(this.ativa) {
            throw new IllegalStateException("A matrícula já está ativa");
        }
        this.ativa = true;
    }

public double calcularMensalidadeBruta() {
    double total = 0.0;
    for(Atividade atividade : atividades){
        if(atividade != null){
            double valor = atividade.calcularMensalidade();
            if(valor < 0) {
                throw new IllegalStateException("A mensalidade da atividade não pode ser negativa");
            }
            total += valor;
        }
    }
    return total;
}

public double calcularMensalidadeComDesconto() {
    double bruta = calcularMensalidadeBruta();
    double desconto = aluno.percentualDeDesconto();
    if(desconto < 0.0 || desconto > 1.0) {
        throw new IllegalArgumentException("Percentual de Desconto Inválido: " + desconto);
    }
    double finalComDesconto = bruta * (1.0 - desconto);
    return Math.max(0.0, finalComDesconto);
}

public double calcularEconomiaMensal() {
    double bruta = calcularMensalidadeBruta();
    double comDesconto = calcularMensalidadeComDesconto();
    return Math.max(0.0, bruta - comDesconto);
}
@Override 
public String toString(){
    return "Matrícula #" + codigo + "| Aluno: " + aluno.consultarNome() + "| (CPF:" + aluno.consultarCpf() + ")" + "| Status:" + (ativa ? "Ativo" : "Trancado") + "| Atividades: " + atividades.size();
}
}