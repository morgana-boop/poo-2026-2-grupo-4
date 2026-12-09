package atividades;

import turmas.ComTurma;
import turmas.ControleVagas;

public class Pilates extends Atividade implements ComTurma {
	
	private static final double MULTIPLICADOR = 1.25;

	private final int codigoTurma;
	private final int capacidadeMaxima;
	private int vagasOcupadas;

	// ESTUDO: Construtor: chama Atividade via super(), valida capacidade e gera código de turma.
	public Pilates(int codigo, String nome, double valorBase, int capacidadeMaxima) {
		// ESTUDO: Herança: chama o construtor da superclasse para inicializar os dados comuns.
		super(codigo, nome, valorBase); // ALTERADO (Menu): estava passando capacidadeMaxima como valorBase

		if (capacidadeMaxima <= 0) {
			// ESTUDO: Validação: lança exceção para parâmetro ou estado inválido.
			throw new IllegalArgumentException("Capacidade máxima deve ser maior que zero.");
		}

		// ESTUDO: Chamada estática: gera um código de turma compartilhado.
		this.codigoTurma = ControleVagas.gerarCodigoTurma();
		this.capacidadeMaxima = capacidadeMaxima;
		this.vagasOcupadas = 0;
	}

	// ESTUDO: Sobrescrita de Atividade: calcula o preço com multiplicador 1,25.
	@Override
	public double calcularMensalidade() {
		// ESTUDO: Chamada interna: executa getValorBase() da própria classe.
		return getValorBase() * MULTIPLICADOR;
	}

	// ESTUDO: Implementação de ComTurma: devolve o código estável da turma.
	@Override
	public int getCodigoTurma() {
		return codigoTurma;
	}

	// ESTUDO: Implementação de ComTurma: capacidade menos vagas ocupadas.
	@Override
	public int vagasDisponiveis() {
		return this.capacidadeMaxima - this.vagasOcupadas;
	}

	// ESTUDO: Implementação de ComTurma: reserva uma vaga se houver capacidade.
	@Override
	public boolean ocuparVaga() {
		if (this.vagasOcupadas >= this.capacidadeMaxima) {
			return false;
		}

		this.vagasOcupadas++;

		return true;
	}

	// ESTUDO: Implementação de ComTurma: devolve uma vaga se houver ocupação.
	@Override
	public boolean liberarVaga() {
		if (this.vagasOcupadas <= 0) {
			return false;
		}

		this.vagasOcupadas--;

		return true;
	}

    // ALTERADO (Menu): descrever() mostra as vagas na listagem de turmas
    // ESTUDO: Sobrescrita: chama Atividade.descrever() e acrescenta as vagas.
    @Override
    public String descrever() {
        // ESTUDO: Herança: reutiliza Atividade.descrever() e acrescenta informação de vagas.
        return super.descrever() + " | Vagas: " + vagasDisponiveis() + "/" + capacidadeMaxima;
    }
}
