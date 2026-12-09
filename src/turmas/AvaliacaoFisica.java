package turmas;

public class AvaliacaoFisica implements ComTurma {

    private static final double VALOR_PADRAO_NAO_MATRICULADO = 50.00;

    private final ControleVagas vagas;
    private final int codigoTurma;
    private String horario;
    private double valorNaoMatriculado;

    private int atendimentosMatriculados;
    private int atendimentosNaoMatriculados;
    private double faturamento;

    // ESTUDO: Construtor sobrecarregado: chama o outro construtor com valor padrão.
    public AvaliacaoFisica(String horario, int capacidadeMaxima) {
        // ESTUDO: Sobrecarga: delega a outro construtor da própria classe.
        this(horario, capacidadeMaxima, VALOR_PADRAO_NAO_MATRICULADO);
    }

    // ESTUDO: Construtor: cria ControleVagas (composição), valida dados e gera código de turma.
    public AvaliacaoFisica(String horario, int capacidadeMaxima, double valorNaoMatriculado) {
        // ESTUDO: Composição: AvaliacaoFisica cria seu próprio ControleVagas.
        this.vagas = new ControleVagas(capacidadeMaxima);
        // ESTUDO: Chamada interna: executa validarHorario() da própria classe.
        this.horario = validarHorario(horario);
        // ESTUDO: Chamada interna: executa validarValor() da própria classe.
        this.valorNaoMatriculado = validarValor(valorNaoMatriculado);
        // ESTUDO: Chamada estática: gera um código de turma compartilhado.
        this.codigoTurma = ControleVagas.gerarCodigoTurma();
    }

    // ---------- Validações (única fonte de verdade) ----------

    // ESTUDO: Método estático: rejeita horário nulo ou vazio e normaliza espaços.
    private static String validarHorario(String horario) {
        // ESTUDO: Validação de texto: verifica preenchimento ou formato.
        if (horario == null || horario.isBlank()) {
            // ESTUDO: Validação: lança exceção para parâmetro ou estado inválido.
            throw new IllegalArgumentException("Horário inválido");
        }
        // ESTUDO: Método de String: formata ou extrai parte do texto.
        return horario.trim();
    }

    // ESTUDO: Método estático: rejeita valor negativo ou não finito.
    private static double validarValor(double valor) {
        // ESTUDO: Validação numérica: verifica valores especiais de ponto flutuante.
        if (!Double.isFinite(valor) || valor < 0) {
            // ESTUDO: Validação: lança exceção para parâmetro ou estado inválido.
            throw new IllegalArgumentException("Valor da avaliação inválido.");
        }
        return valor;
    }

    // ---------- Vagas (ComTurma) ----------

    // ESTUDO: Implementação de ComTurma: retorna o código da turma.
    @Override
    public int getCodigoTurma() {
        return codigoTurma;
    }

    // ESTUDO: Sobrescrita do default: avaliação dispensa contratação de modalidade.
    @Override
    public boolean exigeAtividadeContratada() {
        return false;
    }

    // ESTUDO: Implementação de ComTurma: delega a ControleVagas.disponiveis().
    @Override
    public int vagasDisponiveis() {
        // ESTUDO: Delegação à parte ControleVagas: executa disponiveis().
        return vagas.disponiveis();
    }

    // ESTUDO: Implementação de ComTurma: chama ocuparVagaMatriculado().
    @Override
    public boolean ocuparVaga() {
        // ESTUDO: Chamada interna: executa ocuparVagaMatriculado() da própria classe.
        return ocuparVagaMatriculado();
    }

    /** Libera uma vaga de aluno matriculado (par simétrico de ocuparVaga). */
    // ESTUDO: Implementação de ComTurma: chama cancelarAvaliacaoMatriculado().
    @Override
    public boolean liberarVaga() {
        // ESTUDO: Chamada interna: executa cancelarAvaliacaoMatriculado() da própria classe.
        return cancelarAvaliacaoMatriculado();
    }

    // ---------- Registro de atendimentos ----------

    // ESTUDO: Seleciona o atendimento pela condição de matrícula; não é chamado pelo menu.
    public boolean registrarAvaliacao(boolean possuiMatriculaAtiva) {
        // ESTUDO: Chamada interna: executa ocuparVagaMatriculado() da própria classe.
        return possuiMatriculaAtiva ? ocuparVagaMatriculado() : ocuparVagaNaoMatriculado();
    }

    // ESTUDO: Reserva vaga gratuita e incrementa o contador de matriculados.
    public boolean ocuparVagaMatriculado() {
        // ESTUDO: Delegação à parte ControleVagas: executa ocupar().
        if (!vagas.ocupar()) {
            return false;
        }
        atendimentosMatriculados++;
        return true;
    }

    // ESTUDO: Reserva vaga paga e atualiza faturamento próprio; fora do fluxo do menu.
    public boolean ocuparVagaNaoMatriculado() {
        // ESTUDO: Delegação à parte ControleVagas: executa ocupar().
        if (!vagas.ocupar()) {
            return false;
        }
        atendimentosNaoMatriculados++;
        faturamento += valorNaoMatriculado;
        return true;
    }

    // ESTUDO: Libera vaga e decrementa o contador de matriculados.
    public boolean cancelarAvaliacaoMatriculado() {
        // ESTUDO: Delegação à parte ControleVagas: executa liberar().
        if (atendimentosMatriculados <= 0 || !vagas.liberar()) {
            return false;
        }
        atendimentosMatriculados--;
        return true;
    }

    // ESTUDO: Cancela avaliação paga; não é chamada pelo menu.
    public boolean cancelarAvaliacaoNaoMatriculado() {
        // ESTUDO: Delegação à parte ControleVagas: executa liberar().
        if (atendimentosNaoMatriculados <= 0 || !vagas.liberar()) {
            return false;
        }
        atendimentosNaoMatriculados--;
        // ESTUDO: Math.max(): garante que o resultado não seja negativo.
        faturamento = Math.max(0.0, faturamento - valorNaoMatriculado);
        return true;
    }

    /** Reinicia o ciclo: vagas, atendimentos e faturamento voltam a zero juntos. */
    // ESTUDO: Zera vagas, contadores e faturamento da avaliação.
    public void reiniciarAtendimentos() {
        // ESTUDO: Delegação à parte ControleVagas: executa zerar().
        vagas.zerar();
        atendimentosMatriculados = 0;
        atendimentosNaoMatriculados = 0;
        faturamento = 0.0;
    }

    // ---------- Horário ----------

    // ESTUDO: Getter: devolve o horário.
    public String getHorario() {
        return horario;
    }

    // ESTUDO: Encapsulamento: chama validarHorario() antes de alterar.
    public void alterarHorario(String novoHorario) {
        // ESTUDO: Chamada interna: executa validarHorario() da própria classe.
        this.horario = validarHorario(novoHorario);
    }

    // ESTUDO: Compara horários de duas avaliações, ignorando maiúsculas.
    public boolean mesmoHorario(AvaliacaoFisica outra) {
        // ESTUDO: Compara o conteúdo textual.
        return outra != null && this.horario.equalsIgnoreCase(outra.horario);
    }

    // ---------- Valor / financeiro ----------

    // ESTUDO: Getter: devolve o valor definido para não matriculados.
    public double getValorNaoMatriculado() {
        return valorNaoMatriculado;
    }

    // ESTUDO: Encapsulamento: chama validarValor() antes de alterar.
    public void alterarValorNaoMatriculado(double novoValor) {
        // ESTUDO: Chamada interna: executa validarValor() da própria classe.
        this.valorNaoMatriculado = validarValor(novoValor);
    }

    // ESTUDO: Getter: devolve o faturamento próprio da avaliação.
    public double getFaturamento() {
        return faturamento;
    }

    // ---------- Consultas ----------

    // ESTUDO: Getter por delegação: consulta ControleVagas.
    public int getCapacidadeMaxima() {
        // ESTUDO: Delegação à parte ControleVagas: executa getCapacidadeMaxima().
        return vagas.getCapacidadeMaxima();
    }

    // ESTUDO: Getter por delegação: consulta ControleVagas.getOcupadas().
    public int getVagasOcupadas() {
        // ESTUDO: Delegação à parte ControleVagas: executa getOcupadas().
        return vagas.getOcupadas();
    }

    // ESTUDO: Getter: devolve a contagem dos matriculados.
    public int getAtendimentosMatriculados() {
        return atendimentosMatriculados;
    }

    // ESTUDO: Getter: devolve a contagem dos não matriculados.
    public int getAtendimentosNaoMatriculados() {
        return atendimentosNaoMatriculados;
    }

    // ESTUDO: Delega o cálculo percentual a ControleVagas.
    public double calcularTaxaOcupacao() {
        // ESTUDO: Delegação à parte ControleVagas: executa taxaOcupacao().
        return vagas.taxaOcupacao();
    }

    // ESTUDO: Implementação de ComTurma: formata horário, vagas e gratuidade.
    @Override
    public String descrever() {
        // ESTUDO: Método estático: formata o texto com os valores recebidos.
        return String.format(
                "Avaliação Física | Horário: %s | Vagas: %d/%d | Matriculados: Gratuita",
                // ESTUDO: Chamada interna: executa getCapacidadeMaxima() da própria classe.
                horario, vagasDisponiveis(), getCapacidadeMaxima());
    }
}