package turmas;

class ControleVagas {

    private final int capacidadeMaxima;
    private int ocupadas;

    ControleVagas(int capacidadeMaxima) {
        if (capacidadeMaxima <= 0) {
            throw new IllegalArgumentException("A capacidade máxima deve ser maior que zero.");
        }
        this.capacidadeMaxima = capacidadeMaxima;
    }

    int disponiveis() {
        return capacidadeMaxima - ocupadas;
    }

    boolean ocupar() {
        if (disponiveis() <= 0) {
            return false;
        }
        ocupadas++;
        return true;
    }

    boolean liberar() {
        if (ocupadas <= 0) {
            return false;
        }
        ocupadas--;
        return true;
    }

    void zerar() {
        ocupadas = 0;
    }

    int getCapacidadeMaxima() {
        return capacidadeMaxima;
    }

    int getOcupadas() {
        return ocupadas;
    }

    double taxaOcupacao() {
        return (ocupadas * 100.0) / capacidadeMaxima;
    }
}

public class AvaliacaoFisica implements ComTurma {

    private static final double VALOR_PADRAO_NAO_MATRICULADO = 50.00;

    private final ControleVagas vagas;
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
                "Avaliação Física | Horário: %s | Vagas: %d/%d | Matriculados: Gratuita"
                        + " | Não matriculados: R$ %.2f | Faturamento: R$ %.2f",
                horario, vagasDisponiveis(), getCapacidadeMaxima(),
                valorNaoMatriculado, faturamento);
    }
}