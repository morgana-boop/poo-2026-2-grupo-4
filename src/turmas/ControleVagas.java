package turmas;

public class ControleVagas {

    private static int proximoCodigoTurma = 1;

    public static int gerarCodigoTurma() {
        return proximoCodigoTurma++;
    }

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
