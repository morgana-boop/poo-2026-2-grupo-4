package matriculas;

import alunos.Aluno;
import java.util.ArrayList;
import java.util.List;

public class GerenciadorMatriculas {
    private List<Matricula> matriculas;

// ESTUDO: Construtor: cria a coleção interna de matrículas.
public GerenciadorMatriculas() {
    // ESTUDO: Cria uma lista vazia.
    this.matriculas = new ArrayList<>();
}

// ESTUDO: Validação: rejeita código não positivo.
public void validarCodigo(int codigo) {
    if(codigo <= 0) {
        // ESTUDO: Validação: lança exceção para parâmetro ou estado inválido.
        throw new IllegalArgumentException("Código Inválido");
    }
}

// ESTUDO: Busca duplicidade por CPF, cria Matricula e guarda na lista.
public Matricula cadastrar(Aluno aluno) {
    if(aluno == null){
        // ESTUDO: Validação: lança exceção para parâmetro ou estado inválido.
        throw new IllegalArgumentException("Aluno Inválido");
    }
    // ESTUDO: Encapsulamento: chama Aluno.consultarCpf().
    if(buscarPorCpf(aluno.consultarCpf()) != null) {
        // ESTUDO: Validação: lança exceção para parâmetro ou estado inválido.
        throw new IllegalStateException("O aluno já tem matrícula cadastrada");
    }

    // ESTUDO: Cria a matrícula para o Aluno já existente (associação).
    Matricula nova = new Matricula(aluno);
    // ESTUDO: Adiciona uma referência à coleção.
    this.matriculas.add(nova);
    return nova;
}

// ESTUDO: Devolve uma cópia da lista; os objetos referenciados continuam os mesmos.
public List<Matricula> listar(){
    // ESTUDO: Cópia defensiva da lista; mantém as mesmas referências.
    return new ArrayList<>(this.matriculas);
}

// ESTUDO: Filtra as matrículas cujo método verificacaoAtiva() retorna true.
public List<Matricula> listarAtivas() {
    // ESTUDO: Cria uma lista vazia.
    List<Matricula> ativas = new ArrayList<>();
    // ESTUDO: Percorre a coleção de matrículas para consultar ou filtrar.
    for (Matricula m : this.matriculas) {
        // ESTUDO: Consulta Matricula.verificacaoAtiva() para verificar o estado.
        if (m != null && m.verificacaoAtiva()) {
            // ESTUDO: Adiciona uma referência à coleção.
            ativas.add(m);
        }
    }
    return ativas;
}

// ESTUDO: Filtra matrículas inativas por verificacaoAtiva().
public List<Matricula> listarTrancadas() {
    // ESTUDO: Cria uma lista vazia.
    List<Matricula> trancadas = new ArrayList<>();
    // ESTUDO: Percorre a coleção de matrículas para consultar ou filtrar.
    for (Matricula m : this.matriculas) {
        // ESTUDO: Consulta Matricula.verificacaoAtiva() para verificar o estado.
        if (m != null && !m.verificacaoAtiva()) {
            // ESTUDO: Adiciona uma referência à coleção.
            trancadas.add(m);
        }
    }
    return trancadas;
}

// ESTUDO: Devolve a quantidade total de matrículas.
public int contarMatriculas() {
    // ESTUDO: Consulta a quantidade de elementos ou se a coleção está vazia.
    return this.matriculas.size();
}

// ESTUDO: Chama listarAtivas() e conta seu tamanho.
public int contarAtivas() {
    // ESTUDO: Chamada interna: executa listarAtivas() da própria classe.
    return listarAtivas().size();
}

// ESTUDO: Valida código e percorre a lista até encontrar a matrícula.
public Matricula buscarPorCodigo(int codigo) {
    // ESTUDO: Chamada interna: executa validarCodigo() da própria classe.
    validarCodigo(codigo);
    // ESTUDO: Percorre a coleção de matrículas para consultar ou filtrar.
    for (Matricula m : this.matriculas){
    // ESTUDO: Getter de Matricula: identifica a matrícula.
    if(m != null && m.getCodigo() == codigo){
        return m;
    }
    }
    return null;
}

// ESTUDO: Normaliza os dígitos e compara os CPFs dos alunos das matrículas.
public Matricula buscarPorCpf(String cpf) {
    // ESTUDO: Validação de texto: verifica preenchimento ou formato.
    if (cpf == null || cpf.isBlank()) {
        return null;
    }
    // ESTUDO: Método de String: formata ou extrai parte do texto.
    String cpfLimpo = cpf.replaceAll("\\D", "");
    // ESTUDO: Percorre a coleção de matrículas para consultar ou filtrar.
    for (Matricula m : this.matriculas) {
        // ESTUDO: Acessa o Aluno associado à Matricula.
        if (m != null && m.getAluno() != null && m.getAluno().consultarCpf() != null) {
            // ESTUDO: Acessa o Aluno associado à Matricula.
            String cpfAluno = m.getAluno().consultarCpf().replaceAll("\\D", "");
            // ESTUDO: Compara o conteúdo textual.
            if (cpfLimpo.equals(cpfAluno)) {
                return m;
            }
        }
    }
    return null;
}

// ESTUDO: Verifica se existe matrícula ativa com o CPF informado.
public boolean possuiMatriculaAtiva(String cpf) {
    // ESTUDO: Validação de texto: verifica preenchimento ou formato.
    if (cpf == null || cpf.isBlank()) {
        return false;
    }
    // ESTUDO: Método de String: formata ou extrai parte do texto.
    String cpfLimpo = cpf.replaceAll("\\D", "");
    // ESTUDO: Percorre a coleção de matrículas para consultar ou filtrar.
    for (Matricula m : this.matriculas) {
        // ESTUDO: Consulta Matricula.verificacaoAtiva() para verificar o estado.
        if (m != null && m.verificacaoAtiva() && m.getAluno() != null && m.getAluno().consultarCpf() != null) {
        // ESTUDO: Acessa o Aluno associado à Matricula.
        String cpfAluno = m.getAluno().consultarCpf().replaceAll("\\D", "");
            // ESTUDO: Compara o conteúdo textual.
            if (cpfLimpo.equals(cpfAluno)) {
                return true;
            }
        }
    }
    return false;
}

// ESTUDO: Busca por código e chama Matricula.reativar() ou trancar().
public boolean alterarStatus(int codigo, boolean ativa) {
    // ESTUDO: Chamada interna: executa buscarPorCodigo() da própria classe.
    Matricula m = buscarPorCodigo(codigo);
    if(m == null){
        return false;
    }
    if(ativa == true){
        // ESTUDO: Chama Matricula.reativar(): marca a matrícula como ativa.
        m.reativar();
    }else{
         // ESTUDO: Chama Matricula.trancar(): libera vagas e mantém atividades.
         m.trancar();
    }
    return true;
}

// ESTUDO: Soma calcularMensalidadeComDesconto() das matrículas ativas.
public double calcularReceitaMensalAtiva() {
    double total = 0.0;
    // ESTUDO: Percorre a coleção de matrículas para consultar ou filtrar.
    for (Matricula m :this.matriculas) {
        // ESTUDO: Consulta Matricula.verificacaoAtiva() para verificar o estado.
        if(m != null && m.verificacaoAtiva()) {
            // ESTUDO: Delega à Matricula o cálculo de preço e desconto polimórficos.
            total += m.calcularMensalidadeComDesconto();
        }
    }
    return  total;
}
// ESTUDO: Busca matrícula e só permite removê-la se estiver trancada.
public boolean removerPorCodigo(int codigo) {
    // ESTUDO: Chamada interna: executa buscarPorCodigo() da própria classe.
    Matricula m = buscarPorCodigo(codigo);
    // ESTUDO: Consulta Matricula.verificacaoAtiva() para verificar o estado.
    if(m == null || m.verificacaoAtiva()){
        return false;
    }
    // ESTUDO: Remove a referência da coleção.
    return this.matriculas.remove(m);
}
}