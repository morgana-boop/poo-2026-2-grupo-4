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

    public AvaliacaoFisica(String horario, int capacidadeMaxima) {
        this(horario, capacidadeMaxima, VALOR_PADRAO_NAO_MATRICULADO);
    }

    public AvaliacaoFisica(String horario, int capacidadeMaxima, double valorNaoMatriculado) {
        this.vagas = new ControleVagas(capacidadeMaxima);
        this.horario = validarHorario(horario);
        this.valorNaoMatriculado = validarValor(valorNaoMatriculado);
        this.codigoTurma = ControleVagas.gerarCodigoTurma();
    }

    // ---------- Validações (única fonte de verdade) ----------

    private static String validarHorario(String horario) {
        if (horario == null || horario.isBlank()) {
            throw new IllegalArgumentException("Horário inválido");
        }
        return horario.trim();
    }

    private static double validarValor(double valor) {
        if (!Double.isFinite(valor) || valor < 0) {
            throw new IllegalArgumentException("Valor da avaliação inválido.");
        }
        return valor;
    }

    // ---------- Vagas (ComTurma) ----------

    @Override
    public int getCodigoTurma() {
        return codigoTurma;
    }

    @Override
    public boolean exigeAtividadeContratada() {
        return false;
    }

    @Override
    public int vagasDisponiveis() {
        return vagas.disponiveis();
    }

    @Override
    public boolean ocuparVaga() {
        return ocuparVagaMatriculado();
    }

    /** Libera uma vaga de aluno matriculado (par simétrico de ocuparVaga). */
    @Override
    public boolean liberarVaga() {
        return cancelarAvaliacaoMatriculado();
    }

    // ---------- Registro de atendimentos ----------

    public boolean registrarAvaliacao(boolean possuiMatriculaAtiva) {
        return possuiMatriculaAtiva ? ocuparVagaMatriculado() : ocuparVagaNaoMatriculado();
    }

    public boolean ocuparVagaMatriculado() {
        if (!vagas.ocupar()) {
            return false;
        }
        atendimentosMatriculados++;
        return true;
    }

    public boolean ocuparVagaNaoMatriculado() {
        if (!vagas.ocupar()) {
            return false;
        }
        atendimentosNaoMatriculados++;
        faturamento += valorNaoMatriculado;
        return true;
    }

    public boolean cancelarAvaliacaoMatriculado() {
        if (atendimentosMatriculados <= 0 || !vagas.liberar()) {
            return false;
        }
        atendimentosMatriculados--;
        return true;
    }

    public boolean cancelarAvaliacaoNaoMatriculado() {
        if (atendimentosNaoMatriculados <= 0 || !vagas.liberar()) {
            return false;
        }
        atendimentosNaoMatriculados--;
        faturamento = Math.max(0.0, faturamento - valorNaoMatriculado);
        return true;
    }

    /** Reinicia o ciclo: vagas, atendimentos e faturamento voltam a zero juntos. */
    public void reiniciarAtendimentos() {
        vagas.zerar();
        atendimentosMatriculados = 0;
        atendimentosNaoMatriculados = 0;
        faturamento = 0.0;
    }

    // ---------- Horário ----------

    public String getHorario() {
        return horario;
    }

    public void alterarHorario(String novoHorario) {
        this.horario = validarHorario(novoHorario);
    }

    public boolean mesmoHorario(AvaliacaoFisica outra) {
        return outra != null && this.horario.equalsIgnoreCase(outra.horario);
    }

    // ---------- Valor / financeiro ----------

    public double getValorNaoMatriculado() {
        return valorNaoMatriculado;
    }

    public void alterarValorNaoMatriculado(double novoValor) {
        this.valorNaoMatriculado = validarValor(novoValor);
    }

    public double getFaturamento() {
        return faturamento;
    }

    // ---------- Consultas ----------

    public int getCapacidadeMaxima() {
        return vagas.getCapacidadeMaxima();
    }

    public int getVagasOcupadas() {
        return vagas.getOcupadas();
    }

    public int getAtendimentosMatriculados() {
        return atendimentosMatriculados;
    }

    public int getAtendimentosNaoMatriculados() {
        return atendimentosNaoMatriculados;
    }

    public double calcularTaxaOcupacao() {
        return vagas.taxaOcupacao();
    }

    @Override
    public String descrever() {
        return String.format(
                "Avaliação Física | Horário: %s | Vagas: %d/%d | Matriculados: Gratuita",
                horario, vagasDisponiveis(), getCapacidadeMaxima());
    }
}