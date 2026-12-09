package app;

public class Main {
    // ESTUDO: Ponto de entrada estático: cria Menu e chama executar().
    public static void main(String[] args) {
        // ESTUDO: Instancia o menu que controla a interação com o usuário.
        Menu menu = new Menu();
        // ESTUDO: Main chama Menu.executar() e inicia o laço de interação.
        menu.executar();
    }
}
