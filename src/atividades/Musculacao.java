package atividades;

public class Musculacao extends Atividade {

    private static final double MULTIPLICADOR = 1.0;

    // ESTUDO: Construtor da subclasse: inicializa os atributos herdados via super().
    public Musculacao(int codigo, String nome, double valorBase) {
        // ESTUDO: Herança: chama o construtor da superclasse para inicializar os dados comuns.
        super(codigo, nome, valorBase);
    }

    // ESTUDO: Sobrescrita: retorna valor base multiplicado por 1,0.
    @Override
    public double calcularMensalidade() {
        // ESTUDO: Chamada interna: executa getValorBase() da própria classe.
        return getValorBase() * MULTIPLICADOR;
    }
}
