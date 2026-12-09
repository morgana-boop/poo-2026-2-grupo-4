package atividades;

import turmas.ComTurma;
import turmas.ControleVagas;

public class Pilates extends Atividade implements ComTurma {
	
	private static final double MULTIPLICADOR = 1.25;

	private final int codigoTurma;
	private final int capacidadeMaxima;
	private int vagasOcupadas;

	public Pilates(int codigo, String nome, double valorBase, int capacidadeMaxima) {
		super(codigo, nome, valorBase); // ALTERADO (Menu): estava passando capacidadeMaxima como valorBase

		if (capacidadeMaxima <= 0) {
			throw new IllegalArgumentException("Capacidade máxima deve ser maior que zero.");
		}

		this.codigoTurma = ControleVagas.gerarCodigoTurma();
		this.capacidadeMaxima = capacidadeMaxima;
		this.vagasOcupadas = 0;
	}

	@Override
	public double calcularMensalidade() {
		return getValorBase() * MULTIPLICADOR;
	}

	@Override
	public int getCodigoTurma() {
		return codigoTurma;
	}

	@Override
	public int vagasDisponiveis() {
		return this.capacidadeMaxima - this.vagasOcupadas;
	}

	@Override
	public boolean ocuparVaga() {
		if (this.vagasOcupadas >= this.capacidadeMaxima) {
			return false;
		}

		this.vagasOcupadas++;

		return true;
	}

	@Override
	public boolean liberarVaga() {
		if (this.vagasOcupadas <= 0) {
			return false;
		}

		this.vagasOcupadas--;

		return true;
	}

    // ALTERADO (Menu): descrever() mostra as vagas na listagem de turmas
    @Override
    public String descrever() {
        return super.descrever() + " | Vagas: " + vagasDisponiveis() + "/" + capacidadeMaxima;
    }
}
