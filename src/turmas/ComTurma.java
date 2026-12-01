package turmas;

public interface ComTurma {
    int vagasDisponiveis();
    boolean ocuparVaga();
    boolean liberarVaga();
    String descrever();
}
