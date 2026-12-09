package turmas;

public interface ComTurma {

    int getCodigoTurma();

    // Turmas de atividades exigem contratação; AvaliacaoFisica sobrescreve a regra.
    default boolean exigeAtividadeContratada() {
        return true;
    }

    int vagasDisponiveis();

    boolean ocuparVaga();

    boolean liberarVaga();

    String descrever();

    default boolean temVagaDisponivel() {
        return vagasDisponiveis() > 0;
    }

    default boolean estaLotada() {
        return !temVagaDisponivel();
    }

    default String statusVagas() {
        int livres = vagasDisponiveis();
        if (livres <= 0) {
            return "LOTADA";
        }
        return livres == 1 ? "1 vaga disponível" : livres + " vagas disponíveis";
    }

    default boolean ocuparVagas(int quantidade) {
        if (quantidade <= 0 || vagasDisponiveis() < quantidade) {
            return false;
        }

        for (int i = 0; i < quantidade; i++) {
            if (!ocuparVaga()) {
                liberarVagas(i);
                return false;
            }
        }
        return true;
    }

    default int liberarVagas(int quantidade) {
        int liberadas = 0;
        while (liberadas < quantidade && liberarVaga()) {
            liberadas++;
        }
        return liberadas;
    }
}
