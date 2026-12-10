package matriculas;

import alunos.Aluno;
import java.util.ArrayList;
import java.util.List;

public class GerenciadorMatriculas {
    private List<Matricula> matriculas;

public GerenciadorMatriculas() {
    this.matriculas = new ArrayList<>();
}

public void validarCodigo(int codigo) {
    if(codigo <= 0) {
        throw new IllegalArgumentException("Código Inválido");
    }
}

public Matricula cadastrar(Aluno aluno) {
    if(aluno == null){
        throw new IllegalArgumentException("Aluno Inválido");
    }
    if(buscarPorCpf(aluno.consultarCpf()) != null) {
        throw new IllegalStateException("O aluno já tem matrícula cadastrada");
    }

    Matricula nova = new Matricula(aluno);
    this.matriculas.add(nova);
    return nova;
}

public List<Matricula> listar(){
    return new ArrayList<>(this.matriculas);
}

public List<Matricula> listarAtivas() {
    List<Matricula> ativas = new ArrayList<>();
    for (Matricula m : this.matriculas) {
        if (m != null && m.verificacaoAtiva()) {
            ativas.add(m);
        }
    }
    return ativas;
}

public List<Matricula> listarTrancadas() {
    List<Matricula> trancadas = new ArrayList<>();
    for (Matricula m : this.matriculas) {
        if (m != null && !m.verificacaoAtiva()) {
            trancadas.add(m);
        }
    }
    return trancadas;
}

public int contarMatriculas() {
    return this.matriculas.size();
}

public int contarAtivas() {
    return listarAtivas().size();
}

public Matricula buscarPorCodigo(int codigo) {
    validarCodigo(codigo);
    for (Matricula m : this.matriculas){
    if(m != null && m.getCodigo() == codigo){
        return m;
    }
    }
    return null;
}

public Matricula buscarPorCpf(String cpf) {
    if (cpf == null || cpf.isBlank()) {
        return null;
    }
    String cpfLimpo = cpf.replaceAll("\\D", "");
    for (Matricula m : this.matriculas) {
        if (m != null && m.getAluno() != null && m.getAluno().consultarCpf() != null) {
            String cpfAluno = m.getAluno().consultarCpf().replaceAll("\\D", "");
            if (cpfLimpo.equals(cpfAluno)) {
                return m;
            }
        }
    }
    return null;
}

public boolean possuiMatriculaAtiva(String cpf) {
    if (cpf == null || cpf.isBlank()) {
        return false;
    }
    String cpfLimpo = cpf.replaceAll("\\D", "");
    for (Matricula m : this.matriculas) {
        if (m != null && m.verificacaoAtiva() && m.getAluno() != null && m.getAluno().consultarCpf() != null) {
        String cpfAluno = m.getAluno().consultarCpf().replaceAll("\\D", "");
            if (cpfLimpo.equals(cpfAluno)) {
                return true;
            }
        }
    }
    return false;
}

public boolean alterarStatus(int codigo, boolean ativa) {
    Matricula m = buscarPorCodigo(codigo);
    if(m == null){
        return false;
    }
    if(ativa == true){
        m.reativar();
    }else{
         m.trancar();
    }
    return true;
}

public double calcularReceitaMensalAtiva() {
    double total = 0.0;
    for (Matricula m :this.matriculas) {
        if(m != null && m.verificacaoAtiva()) {
            total += m.calcularMensalidadeComDesconto();
        }
    }
    return  total;
}
public boolean removerPorCodigo(int codigo) {
    Matricula m = buscarPorCodigo(codigo);
    if(m == null || m.verificacaoAtiva()){
        return false;
    }
    return this.matriculas.remove(m);
}
}