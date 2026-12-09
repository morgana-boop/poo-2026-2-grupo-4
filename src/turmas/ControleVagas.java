package turmas;

public class ControleVagas {

    private static int proximoCodigoTurma = 1;

    // ESTUDO: Método estático: incrementa o contador compartilhado entre todas as turmas.
    public static int gerarCodigoTurma() {
        return proximoCodigoTurma++;
    }

    private final int capacidadeMaxima;
    private int ocupadas;

    // ESTUDO: Construtor: valida capacidade positiva e inicia o controle de vagas.
    ControleVagas(int capacidadeMaxima) {
        if (capacidadeMaxima <= 0) {
            // ESTUDO: Validação: lança exceção para parâmetro ou estado inválido.
            throw new IllegalArgumentException("A capacidade máxima deve ser maior que zero.");
        }
        this.capacidadeMaxima = capacidadeMaxima;
    }

    // ESTUDO: Calcula capacidade menos ocupação.
    int disponiveis() {
        return capacidadeMaxima - ocupadas;
    }

    // ESTUDO: Chama disponiveis() e incrementa a ocupação se houver vaga.
    boolean ocupar() {
        // ESTUDO: Chamada interna: executa disponiveis() da própria classe.
        if (disponiveis() <= 0) {
            return false;
        }
        ocupadas++;
        return true;
    }

    // ESTUDO: Decrementa ocupação se existir uma vaga ocupada.
    boolean liberar() {
        if (ocupadas <= 0) {
            return false;
        }
        ocupadas--;
        return true;
    }

    // ESTUDO: Reinicia a ocupação para zero.
    void zerar() {
        ocupadas = 0;
    }

    // ESTUDO: Getter: devolve a capacidade máxima.
    int getCapacidadeMaxima() {
        return capacidadeMaxima;
    }

    // ESTUDO: Getter: devolve a ocupação atual.
    int getOcupadas() {
        return ocupadas;
    }

    // ESTUDO: Calcula a porcentagem de vagas ocupadas.
    double taxaOcupacao() {
        return (ocupadas * 100.0) / capacidadeMaxima;
    }
}
