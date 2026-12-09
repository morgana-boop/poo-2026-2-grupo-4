package turmas;

public interface ComTurma {

    // ESTUDO: Contrato da interface: cada implementação informa seu código.
    int getCodigoTurma();

    // Turmas de atividades exigem contratação; AvaliacaoFisica sobrescreve a regra.
    // ESTUDO: Método default: exige contratação; AvaliacaoFisica sobrescreve com false.
    default boolean exigeAtividadeContratada() {
        return true;
    }

    // ESTUDO: Contrato: cada implementação calcula quantas vagas estão livres.
    int vagasDisponiveis();

    // ESTUDO: Contrato: a classe concreta tenta reservar uma vaga.
    boolean ocuparVaga();

    // ESTUDO: Contrato: a classe concreta tenta devolver uma vaga.
    boolean liberarVaga();

    // ESTUDO: Contrato: a implementação identifica a turma em texto.
    String descrever();

    // ESTUDO: Método default: chama vagasDisponiveis() polimorficamente.
    default boolean temVagaDisponivel() {
        // ESTUDO: Interface: chama vagasDisponiveis() da implementação concreta.
        return vagasDisponiveis() > 0;
    }

    // ESTUDO: Método default: nega o resultado de temVagaDisponivel().
    default boolean estaLotada() {
        // ESTUDO: Chama o método default temVagaDisponivel().
        return !temVagaDisponivel();
    }

    // ESTUDO: Método default: apresenta a quantidade de vagas livres.
    default String statusVagas() {
        // ESTUDO: Interface: chama vagasDisponiveis() da implementação concreta.
        int livres = vagasDisponiveis();
        if (livres <= 0) {
            return "LOTADA";
        }
        return livres == 1 ? "1 vaga disponível" : livres + " vagas disponíveis";
    }

    // ESTUDO: Método default: tenta reservar várias vagas e desfaz se falhar.
    default boolean ocuparVagas(int quantidade) {
        // ESTUDO: Interface: chama vagasDisponiveis() da implementação concreta.
        if (quantidade <= 0 || vagasDisponiveis() < quantidade) {
            return false;
        }

        for (int i = 0; i < quantidade; i++) {
            // ESTUDO: Interface: chama ocuparVaga() da implementação concreta.
            if (!ocuparVaga()) {
                // ESTUDO: Chama o método default liberarVagas().
                liberarVagas(i);
                return false;
            }
        }
        return true;
    }

    // ESTUDO: Método default: libera até a quantidade pedida e retorna o total.
    default int liberarVagas(int quantidade) {
        int liberadas = 0;
        // ESTUDO: Interface: chama liberarVaga() da implementação concreta.
        while (liberadas < quantidade && liberarVaga()) {
            liberadas++;
        }
        return liberadas;
    }
}
