package matriculas;

import alunos.Aluno;
import java.util.ArrayList;
import java.util.List;

public class GerenciadorMatriculas {
    private List<Matricula> matriculas;

public GerenciadorMatriculas() {
    this.matriculas = new ArrayList<>();
}

public Matricula cadastrar(Aluno aluno) {
    if(aluno == null){
        throw new IllegalArgumentException("Aluno Inválido");
    }

    Matricula nova = new Matricula(aluno);
    this.matriculas.add(nova);
    return nova;
}

public List<Matricula> listar(){
    return new ArrayList<>(this.matriculas);
}

public Matricula buscarPorCodigo(int codigo) {
    for (Matricula m : this.matriculas){
    if(m.getCodigo() == codigo){
        return m;
    }
    }
    return null;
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

public boolean removerPorCodigo(int codigo) {
    Matricula m = buscarPorCodigo(codigo);
    if(m == null){
        return  false;
    }
    this.matriculas.remove(m);
    return true;

}
}