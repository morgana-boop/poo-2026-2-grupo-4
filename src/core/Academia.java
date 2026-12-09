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

    // ESTUDO: Agregação: coleção de referências a objetos cadastrados.
    private ArrayList<Aluno> alunos = new ArrayList<>();
    // ESTUDO: Agregação: coleção de referências a objetos cadastrados.
    private ArrayList<Atividade> atividades = new ArrayList<>();
    // ESTUDO: Agregação: coleção de referências a objetos cadastrados.
    private ArrayList<ComTurma> turmas = new ArrayList<>();
    // ESTUDO: Composição: Academia cria e possui seu gerenciador.
    private final GerenciadorMatriculas matriculas = new GerenciadorMatriculas();

    // ESTUDO: Construtor: as listas e o gerenciador já foram inicializados nos atributos.
    public Academia() {
    }

    // ---------- consultas ----------

    // ESTUDO: Getter defensivo: devolve uma cópia da lista de referências Aluno.
    public ArrayList<Aluno> getAlunos() {
        // ESTUDO: Cópia defensiva da lista; mantém as mesmas referências.
        return new ArrayList<>(alunos);
    }

    // ESTUDO: Getter defensivo: devolve uma cópia da lista de referências Atividade.
    public ArrayList<Atividade> getAtividades() {
        // ESTUDO: Cópia defensiva da lista; mantém as mesmas referências.
        return new ArrayList<>(atividades);
    }

    // ESTUDO: Getter defensivo: devolve uma cópia da lista de referências ComTurma.
    public ArrayList<ComTurma> getTurmas() {
        // ESTUDO: Cópia defensiva da lista; mantém as mesmas referências.
        return new ArrayList<>(turmas);
    }

    // ESTUDO: Delega a listagem ao GerenciadorMatriculas e retorna uma cópia.
    public ArrayList<Matricula> getMatriculas() {
        // ESTUDO: Delegação: chama GerenciadorMatriculas.listar().
        return new ArrayList<>(matriculas.listar());
    }

    // ESTUDO: Busca linear por CPF; devolve o Aluno encontrado ou null.
    public Aluno buscarAluno(String cpf) {
        // ESTUDO: Percorre objetos de categorias diferentes pelo tipo abstrato Aluno.
        for (Aluno a : alunos) {
            // ESTUDO: Encapsulamento: chama Aluno.consultarCpf().
            if (a.consultarCpf().equals(cpf)) {
                return a;
            }
        }
        return null;
    }

    // ESTUDO: Busca linear pelo código da Atividade.
    public Atividade buscarAtividade(int codigo) {
        // ESTUDO: Percorre referências Atividade para encontrar o código.
        for (Atividade a : atividades) {
            // ESTUDO: Encapsulamento: chama Atividade.getCodigo().
            if (a.getCodigo() == codigo) {
                return a;
            }
        }
        return null;
    }

    // ESTUDO: Delega a busca pelo CPF ao GerenciadorMatriculas.
    public Matricula buscarMatricula(String cpf) {
        // ESTUDO: Delegação: chama GerenciadorMatriculas.buscarPorCpf().
        return matriculas.buscarPorCpf(cpf);
    }

    // ESTUDO: Busca linear por código; chama getCodigoTurma() pela interface.
    public ComTurma buscarTurma(int codigoTurma) {
        // ESTUDO: Laço polimórfico: percorre implementações distintas usando o tipo ComTurma.
        for (ComTurma turma : turmas) {
            // ESTUDO: Interface: consulta o código de turma da implementação concreta.
            if (turma.getCodigoTurma() == codigoTurma) {
                return turma;
            }
        }
        return null;
    }

    // ---------- cadastros ----------

    // ESTUDO: Valida duplicidade de código, guarda a referência e chama descrever().
    public String cadastrarAtividade(Atividade atividade) {
        // ESTUDO: Chama buscarAtividade() usando o código ou CPF obtido pelo getter.
        if (buscarAtividade(atividade.getCodigo()) != null) {
            return "Atividade já cadastrada";
        }

        // ESTUDO: Adiciona uma referência à coleção.
        atividades.add(atividade); // O menu registra Natação e Pilates também em turmas.

        // ESTUDO: Polimorfismo: descreve a atividade concreta e calcula seu preço.
        return "Atividade cadastrada: " + atividade.descrever();
    }

    // ESTUDO: Valida duplicidade de CPF, guarda a referência e descreve o aluno.
    public String cadastrarAluno(Aluno aluno) {
        // ESTUDO: Chama buscarAluno() usando o código ou CPF obtido pelo getter.
        if (buscarAluno(aluno.consultarCpf()) != null) {
            return "Aluno já cadastrado";
        }

        // ESTUDO: Adiciona uma referência à coleção.
        alunos.add(aluno);
        // ESTUDO: Aluno.descrever(): chama percentualDeDesconto() polimorficamente.
        return "Aluno cadastrado: " + aluno.descrever();
    }

    // ESTUDO: Valida código da turma e guarda a referência ComTurma.
    public String cadastrarTurma(ComTurma turma) {
        // ESTUDO: Interface: consulta o código de turma da implementação concreta.
        if (buscarTurma(turma.getCodigoTurma()) != null) {
            return "Turma já cadastrada";
        }

        // ESTUDO: Adiciona uma referência à coleção.
        turmas.add(turma);
        // ESTUDO: Polimorfismo via ComTurma: obtém a descrição da turma concreta.
        return "Turma cadastrada: " + turma.descrever();
    }

    // ---------- alterar / remover ----------

    // ESTUDO: Busca o aluno e chama seus métodos de alteração validados.
    public String alterarAluno(String cpf, String nome, int idade) {
        // ESTUDO: Chamada interna: executa buscarAluno() da própria classe.
        Aluno a = buscarAluno(cpf);
        if (a == null) {
            return "Aluno não encontrado";
        }

        // ESTUDO: Encapsulamento: chama Aluno.alterarNome().
        a.alterarNome(nome);
        // ESTUDO: Encapsulamento: chama Aluno.alterarIdade().
        a.alterarIdade(idade);

        // ESTUDO: Aluno.descrever(): chama o desconto da categoria concreta.
        return "Aluno alterado: " + a.descrever();
    }

    // ESTUDO: Busca a atividade e chama alterarNome() e alterarValorBase().
    public String alterarAtividade(int codigo, String nome, double valorBase) {
        // ESTUDO: Chamada interna: executa buscarAtividade() da própria classe.
        Atividade at = buscarAtividade(codigo);
        if (at == null) {
            return "Atividade não encontrada";
        }

        // ESTUDO: Encapsulamento: chama Atividade.alterarNome().
        at.alterarNome(nome);
        // ESTUDO: Encapsulamento: chama Atividade.alterarValorBase().
        at.alterarValorBase(valorBase);

        // ESTUDO: Polimorfismo: descreve a atividade concreta e calcula seu preço.
        return "Atividade alterada: " + at.descrever();
    }

    // ESTUDO: Impede remover aluno ativo; exclui matrícula trancada e depois o aluno.
    public String removerAluno(String cpf) {
        // ESTUDO: Chamada interna: executa buscarAluno() da própria classe.
        Aluno a = buscarAluno(cpf);
        if (a == null) {
            return "Aluno não encontrado";
        }

        // ESTUDO: Chamada interna: executa buscarMatricula() da própria classe.
        Matricula m = buscarMatricula(cpf);
        if (m != null) {
            // ALTERADO (Menu): não remove o que está em uso
            // ESTUDO: Consulta Matricula.verificacaoAtiva() para verificar o estado.
            if (m.verificacaoAtiva()) {
                return "Aluno com matrícula ativa. Tranque a matrícula antes de remover";
            }
            // ESTUDO: Getter de Matricula: identifica a matrícula.
            matriculas.removerPorCodigo(m.getCodigo());
        }

        // ESTUDO: Remove a referência da coleção.
        alunos.remove(a);
        return "Aluno removido";
    }

    // ESTUDO: Impede remover atividade em uso e retira a referência das duas listas.
    public String removerAtividade(int codigo) {
        // ESTUDO: Chamada interna: executa buscarAtividade() da própria classe.
        Atividade at = buscarAtividade(codigo);
        if (at == null) {
            return "Atividade não encontrada";
        }

        // Não remove o que está em uso; remove da lista de atividades e
        // da lista de turmas, quando aplicável.
        // ESTUDO: Percorre a coleção de matrículas para consultar ou filtrar.
        for (Matricula m : matriculas.listar()) {
            // ESTUDO: Valida referências a atividade ou turma antes de permitir a remoção.
            if (m.possuiAtividade(at) || m.getTurmas().contains(at)) {
                return "Atividade em uso por matrículas. Não pode ser removida";
            }
        }

        // ESTUDO: Remove a referência da coleção.
        atividades.remove(at);
        // ESTUDO: Remove a referência da coleção.
        turmas.remove(at);

        return "Atividade removida";
    }

    // ---------- matrículas e turmas ----------

    // ESTUDO: Valida aluno, atividade e matrícula; cria matrícula se necessário e contrata a atividade.
    public String matricular(String cpf, int codigoAtividade) {
        // ESTUDO: Chamada interna: executa buscarAluno() da própria classe.
        Aluno aluno = buscarAluno(cpf);
        if (aluno == null) {
            return "Aluno não encontrado";
        }

        // ESTUDO: Chamada interna: executa buscarAtividade() da própria classe.
        Atividade atividade = buscarAtividade(codigoAtividade);
        if (atividade == null) {
            return "Atividade não encontrada";
        }

        // ESTUDO: Chamada interna: executa buscarMatricula() da própria classe.
        Matricula m = buscarMatricula(cpf);
        if (m == null) {
            // ESTUDO: Delegação: chama GerenciadorMatriculas.cadastrar().
            m = matriculas.cadastrar(aluno);
        // ESTUDO: Consulta Matricula.verificacaoAtiva() para verificar o estado.
        } else if (!m.verificacaoAtiva()) {
            return "Aluno com matrícula trancada";
        }

        // ESTUDO: Consulta Matricula para verificar a atividade contratada.
        if (m.possuiAtividade(atividade)) {
            return "Aluno já matriculado nessa atividade";
        }

        // ESTUDO: Matricula registra a atividade contratada, sem reservar vaga.
        m.adicionarAtividade(atividade);
        // ESTUDO: Encapsulamento: chama Atividade.getNome().
        return "Aluno matriculado em " + atividade.getNome();
    }

    // ESTUDO: Busca aluno e turma pelo código e delega a inscreverEmTurma().
    public String inscrever(String cpf, int codigoTurma) {
        // ESTUDO: Chamada interna: executa buscarAluno() da própria classe.
        Aluno aluno = buscarAluno(cpf);
        if (aluno == null) {
            return "Aluno não encontrado";
        }
        // ESTUDO: Chamada interna: executa buscarTurma() da própria classe.
        ComTurma turma = buscarTurma(codigoTurma);
        if (turma == null) {
            return "Turma não encontrada";
        }

        // ESTUDO: Chamada interna: executa inscreverEmTurma() da própria classe.
        return inscreverEmTurma(aluno, turma);
    }

    // ESTUDO: Valida matrícula, duplicidade e contratação; usa ComTurma para reservar vaga.
    public String inscreverEmTurma(Aluno aluno, ComTurma turma) {
        // ESTUDO: Chama buscarAluno() usando o código ou CPF obtido pelo getter.
        if (buscarAluno(aluno.consultarCpf()) == null) {
            return "Aluno não cadastrado";
        }

        // ESTUDO: Consulta a coleção para verificar se contém a referência.
        if (!turmas.contains(turma)) {
            return "Turma não cadastrada";
        }

        // ESTUDO: Chama buscarMatricula() usando o código ou CPF obtido pelo getter.
        Matricula m = buscarMatricula(aluno.consultarCpf());
        if (m == null) {
            return "Aluno não matriculado";
        }
        // ESTUDO: Consulta Matricula.verificacaoAtiva() para verificar o estado.
        if (!m.verificacaoAtiva()) {
            return "Aluno com matrícula trancada";
        }
        // ESTUDO: Consulta a cópia das inscrições da Matricula.
        if (m.getTurmas().contains(turma)) {
            return "Aluno já inscrito nessa turma";
        }
        // ESTUDO: Polimorfismo: consulta a exigência da turma; se true, confere a contratação.
        if (turma.exigeAtividadeContratada() && !m.getAtividades().contains(turma)) {
            return "Aluno não matriculado na atividade correspondente à turma";
        }
        // ESTUDO: Polimorfismo via ComTurma: reserva vaga na implementação concreta.
        if (!turma.ocuparVaga()) {
            return "Turma lotada";
        }

        // ESTUDO: Matricula registra a inscrição na turma já reservada.
        m.adicionarTurma(turma);
        return "Inscrição realizada";
    }

    // ESTUDO: Sobrecarga: busca aluno e turma pelos identificadores e delega à outra assinatura.
    public String cancelarInscricao(String cpf, int codigoTurma) {
        // ESTUDO: Chamada interna: executa buscarAluno() da própria classe.
        Aluno aluno = buscarAluno(cpf);
        if (aluno == null) {
            return "Aluno não encontrado";
        }
        // ESTUDO: Chamada interna: executa buscarTurma() da própria classe.
        ComTurma turma = buscarTurma(codigoTurma);
        if (turma == null) {
            return "Turma não encontrada";
        }

        // ESTUDO: Chamada interna: executa cancelarInscricao() da própria classe.
        return cancelarInscricao(aluno, turma);
    }

    // ESTUDO: Sobrecarga: valida a inscrição, remove a referência e chama ComTurma.liberarVaga().
    public String cancelarInscricao(Aluno aluno, ComTurma turma) {
        // ESTUDO: Chama buscarMatricula() usando o código ou CPF obtido pelo getter.
        Matricula m = buscarMatricula(aluno.consultarCpf());
        if (m == null) {
            return "Aluno não matriculado";
        }
        // ESTUDO: Consulta Matricula.verificacaoAtiva() para verificar o estado.
        if (!m.verificacaoAtiva()) {
            return "Aluno com matrícula trancada";
        }
        // ESTUDO: Consulta a cópia das inscrições da Matricula.
        if (!m.getTurmas().contains(turma)) {
            return "Aluno não inscrito nessa turma";
        }

        // ESTUDO: Matricula retira a inscrição; o contrato da atividade permanece.
        m.removerTurma(turma);
        // ESTUDO: Polimorfismo via ComTurma: devolve vaga na implementação concreta.
        turma.liberarVaga();
        return "Inscrição cancelada";
    }

    // ESTUDO: Valida matrícula ativa e delega a mudança de status ao gerenciador.
    public String trancarMatricula(String cpf) {
        // ESTUDO: Chamada interna: executa buscarMatricula() da própria classe.
        Matricula m = buscarMatricula(cpf);
        if (m == null) {
            return "Aluno não matriculado";
        }
        // ESTUDO: Consulta Matricula.verificacaoAtiva() para verificar o estado.
        if (!m.verificacaoAtiva()) {
            return "Matrícula já trancada";
        }

        // ESTUDO: Getter de Matricula: identifica a matrícula.
        matriculas.alterarStatus(m.getCodigo(), false);
        return "Matrícula trancada";
    }

    // ESTUDO: Valida matrícula trancada e delega reativação; não reserva vagas automaticamente.
    public String reativarMatricula(String cpf) {
        // ESTUDO: Chamada interna: executa buscarMatricula() da própria classe.
        Matricula m = buscarMatricula(cpf);
        if (m == null) {
            return "Aluno não matriculado";
        }
        // ESTUDO: Consulta Matricula.verificacaoAtiva() para verificar o estado.
        if (m.verificacaoAtiva()) {
            return "Matrícula já ativa";
        }
        // ESTUDO: Getter de Matricula: identifica a matrícula.
        matriculas.alterarStatus(m.getCodigo(), true);
        return "Matrícula reativada. Realize novas inscrições nas turmas desejadas";
    }

    // ESTUDO: Delega o cálculo de receita das matrículas ativas ao gerenciador.
    public double calcularFaturamentoMensal() {
        // ESTUDO: Delegação: chama GerenciadorMatriculas.calcularReceitaMensalAtiva().
        return matriculas.calcularReceitaMensalAtiva();
    }

    // ESTUDO: Delega a contagem de matrículas ativas ao gerenciador.
    public int contarMatriculasAtivas() {
        // ESTUDO: Delegação: chama GerenciadorMatriculas.contarAtivas().
        return matriculas.contarAtivas();
    }
}
