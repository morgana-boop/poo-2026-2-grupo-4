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
    // ESTUDO: Agregação: guarda referências aos contratos ou inscrições.
    private List<Atividade> atividades;
    private boolean ativa;
    // ESTUDO: Agregação: guarda referências aos contratos ou inscrições.
    private List<ComTurma> turmas;

// ESTUDO: Construtor: associa aluno existente, gera código e cria listas vazias.
public Matricula(Aluno aluno) {
    if(aluno == null) {
        // ESTUDO: Validação: lança exceção para parâmetro ou estado inválido.
        throw new IllegalArgumentException("Aluno inválido ");
    }
    // ESTUDO: Contador estático: gera o próximo código.
    this.codigo = proximoCodigo++;
    // ESTUDO: Associação: guarda a referência ao aluno existente, não cria outro.
    this.aluno = aluno;
    // ESTUDO: Cria uma lista vazia.
    this.atividades = new ArrayList <>();
    this.ativa = true;
    // ESTUDO: Cria uma lista vazia.
    this.turmas = new ArrayList <>();
}

// ESTUDO: Getter: devolve o código da matrícula.
public int getCodigo() {
    return codigo;
}

// ESTUDO: Getter: devolve a referência ao Aluno associado.
public Aluno getAluno() {
    return aluno;
}

// ESTUDO: Consulta: informa se a matrícula está ativa.
public boolean verificacaoAtiva() {
    return ativa;
}

// ESTUDO: Getter defensivo: copia a lista de atividades contratadas.
public List<Atividade> getAtividades() {
    // ESTUDO: Cópia defensiva da lista; mantém as mesmas referências.
    return new ArrayList<>(atividades);
}

// ESTUDO: Getter defensivo: copia a lista de inscrições em turmas.
public List<ComTurma> getTurmas() {
    // ESTUDO: Cópia defensiva da lista; mantém as mesmas referências.
    return  new ArrayList<>(turmas);
}

// ESTUDO: Conta as atividades contratadas.
public int quantidadeAtividades() {
    // ESTUDO: Consulta a quantidade de elementos ou se a coleção está vazia.
    return atividades.size();
}

// ESTUDO: Conta as inscrições em turmas.
public int quantidadeTurmas() {
    // ESTUDO: Consulta a quantidade de elementos ou se a coleção está vazia.
    return turmas.size();
}

// ESTUDO: Verifica se a atividade não nula está na lista contratada.
public boolean possuiAtividade(Atividade atividade){ 
    if(atividade == null) {
        return false;
    }
    // ESTUDO: Consulta a coleção para verificar se contém a referência.
    return atividades.contains(atividade);
}

// ESTUDO: Verifica se a turma não nula está nas inscrições.
public boolean possuiTurmas(ComTurma turma) {
    if (turma == null) {
        return false;
    }
    // ESTUDO: Consulta a coleção para verificar se contém a referência.
    return turmas.contains(turma);
}
// ESTUDO: Valida matrícula ativa e adiciona atividade sem duplicidade.
public void adicionarAtividade(Atividade atividade){
    if(atividade == null){
        // ESTUDO: Validação: lança exceção para parâmetro ou estado inválido.
        throw new IllegalArgumentException("Atividade inválida");
    }
    if(!this.ativa){
        // ESTUDO: Validação: lança exceção para parâmetro ou estado inválido.
        throw new IllegalStateException("Matricula trancada");
    }
    // ESTUDO: Consulta a coleção para verificar se contém a referência.
    if(!atividades.contains(atividade)){
        // ESTUDO: Adiciona uma referência à coleção.
        atividades.add(atividade);
    }
}

// ESTUDO: Retira atividade da lista; não manipula as vagas por si só.
public boolean removerAtividade(Atividade atividade) {
        if(atividade == null) {
            return false;
        }
        // ESTUDO: Remove a referência da coleção.
        return atividades.remove(atividade);
    }

// ESTUDO: Registra a inscrição; a reserva da vaga já é feita em Academia.
public void adicionarTurma(ComTurma turma){
    if(turma == null){
        // ESTUDO: Validação: lança exceção para parâmetro ou estado inválido.
        throw new IllegalArgumentException("Turma Inválida");
    }
    if (!this.ativa){
        // ESTUDO: Validação: lança exceção para parâmetro ou estado inválido.
        throw new IllegalStateException("Matrícula Trancada");
    }
    // ESTUDO: Consulta a coleção para verificar se contém a referência.
    if(!turmas.contains(turma)){
        // ESTUDO: Adiciona uma referência à coleção.
        turmas.add(turma);
    }
}
// ESTUDO: Retira somente a inscrição; Academia libera a vaga no cancelamento.
public boolean removerTurma(ComTurma turma){
    if(turma == null){
        return  false;
    }
    // ESTUDO: Remove a referência da coleção.
    return turmas.remove(turma);
}
    // ESTUDO: Percorre ComTurma, libera as vagas e mantém atividades contratadas.
    public void trancar(){
        if (!ativa) {
            return;
        }
        // ESTUDO: Laço polimórfico: percorre implementações distintas usando o tipo ComTurma.
        for (ComTurma turma : turmas) {
            // ESTUDO: Polimorfismo via ComTurma: devolve vaga na implementação concreta.
            turma.liberarVaga();
        }
        // ESTUDO: Limpa os elementos da coleção.
        turmas.clear();
        this.ativa = false;
    }

    // ESTUDO: Rejeita trancamento repetido e chama trancar().
    public void trancarComValidacao() {
        if(!this.ativa) {
            // ESTUDO: Validação: lança exceção para parâmetro ou estado inválido.
            throw new IllegalStateException("A matrícula já está trancada");
        }
        // ESTUDO: Chamada interna: executa trancar() da própria classe.
        trancar();
    }
    // ESTUDO: Muda o estado para ativo sem reservar novas vagas.
    public void reativar(){
        this.ativa = true;
    }

    // ESTUDO: Rejeita reativação repetida e muda o estado para ativo.
    public void reativarComValidacao() {
        if(this.ativa) {
            // ESTUDO: Validação: lança exceção para parâmetro ou estado inválido.
            throw new IllegalStateException("A matrícula já está ativa");
        }
        this.ativa = true;
    }

// ESTUDO: Soma os preços chamando Atividade.calcularMensalidade() polimorficamente.
public double calcularMensalidadeBruta() {
    double total = 0.0;
    // ESTUDO: Laço polimórfico: percorre objetos de subclasses pelo tipo Atividade.
    for(Atividade atividade : atividades){
        if(atividade != null){
            // ESTUDO: Polimorfismo: Java escolhe calcularMensalidade() da modalidade concreta.
            double valor = atividade.calcularMensalidade();
            if(valor < 0) {
                // ESTUDO: Validação: lança exceção para parâmetro ou estado inválido.
                throw new IllegalStateException("A mensalidade da atividade não pode ser negativa");
            }
            total += valor;
        }
    }
    return total;
}

// ESTUDO: Chama cálculo bruto e obtém percentual polimórfico do Aluno.
public double calcularMensalidadeComDesconto() {
    // ESTUDO: Chamada interna: executa calcularMensalidadeBruta() da própria classe.
    double bruta = calcularMensalidadeBruta();
    // ESTUDO: Polimorfismo: executa percentualDeDesconto() da categoria concreta de Aluno.
    double desconto = aluno.percentualDeDesconto();
    if(desconto < 0.0 || desconto > 1.0) {
        // ESTUDO: Validação: lança exceção para parâmetro ou estado inválido.
        throw new IllegalArgumentException("Percentual de Desconto Inválido: " + desconto);
    }
    double finalComDesconto = bruta * (1.0 - desconto);
    // ESTUDO: Math.max(): garante que o resultado não seja negativo.
    return Math.max(0.0, finalComDesconto);
}

// ESTUDO: Subtrai o valor final com desconto do valor bruto.
public double calcularEconomiaMensal() {
    // ESTUDO: Chamada interna: executa calcularMensalidadeBruta() da própria classe.
    double bruta = calcularMensalidadeBruta();
    // ESTUDO: Chamada interna: executa calcularMensalidadeComDesconto() da própria classe.
    double comDesconto = calcularMensalidadeComDesconto();
    // ESTUDO: Math.max(): garante que o resultado não seja negativo.
    return Math.max(0.0, bruta - comDesconto);
}
// ESTUDO: Sobrescrita de Object: representa a matrícula em texto.
@Override 
public String toString(){
    // ESTUDO: Encapsulamento: chama Aluno.consultarNome().
    return "Matrícula #" + codigo + "| Aluno: " + aluno.consultarNome() + "| (CPF:" + aluno.consultarCpf() + ")" + "| Status:" + (ativa ? "Ativo" : "Trancado") + "| Atividades: " + atividades.size();
}
}