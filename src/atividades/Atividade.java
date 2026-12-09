package atividades;

public abstract class Atividade {

    private int codigo;
    private String nome;
    private double valorBase;

    // ESTUDO: Construtor da classe abstrata: valida código, nome e valor base.
    protected Atividade(int codigo, String nome, double valorBase) {
	    if (codigo <= 0) {
		    // ESTUDO: Validação: lança exceção para parâmetro ou estado inválido.
		    throw new IllegalArgumentException("Código Inválido");
	    }

	    // ESTUDO: Validação de texto: verifica preenchimento ou formato.
	    if (nome == null || nome.isBlank()) {
		    // ESTUDO: Validação: lança exceção para parâmetro ou estado inválido.
		    throw new IllegalArgumentException("Nome inválido");
	    }

	    // ESTUDO: Validação numérica: verifica valores especiais de ponto flutuante.
	    if (!Double.isFinite(valorBase) || valorBase <= 0) {
		    // ESTUDO: Validação: lança exceção para parâmetro ou estado inválido.
		    throw new IllegalArgumentException("Valor base inválido");
	    }

	    this.codigo = codigo;
	    // ESTUDO: Método de String: formata ou extrai parte do texto.
	    this.nome = nome.trim();
	    this.valorBase = valorBase;
    }

    // ESTUDO: Getter: devolve o identificador da atividade.
    public int getCodigo() {
        return this.codigo;
    }

    // ESTUDO: Getter: devolve o nome da atividade.
    public String getNome() {
        return this.nome;
    }

    // ESTUDO: Getter: permite às subclasses acessar o valor privado sem quebrar encapsulamento.
    public double getValorBase() {
        return valorBase;
    }

    // ESTUDO: Método abstrato: subclasses definem o preço; chamada polimórfica.
    public abstract double calcularMensalidade();

    // ALTERADO (Menu): setters com a mesma validação do construtor, usados em "alterar atividade"
    // ESTUDO: Encapsulamento: valida e altera o nome da atividade.
    public void alterarNome(String nome) {
        // ESTUDO: Validação de texto: verifica preenchimento ou formato.
        if (nome == null || nome.isBlank()) {
            // ESTUDO: Validação: lança exceção para parâmetro ou estado inválido.
            throw new IllegalArgumentException("Nome inválido");
        }
        // ESTUDO: Método de String: formata ou extrai parte do texto.
        this.nome = nome.trim();
    }

    // ESTUDO: Encapsulamento: valida valor positivo e finito antes de alterar.
    public void alterarValorBase(double valorBase) {
        // ESTUDO: Validação numérica: verifica valores especiais de ponto flutuante.
        if (!Double.isFinite(valorBase) || valorBase <= 0) {
            // ESTUDO: Validação: lança exceção para parâmetro ou estado inválido.
            throw new IllegalArgumentException("Valor base inválido");
        }
        this.valorBase = valorBase;
    }

    // ALTERADO (Menu): descrição usada nas listagens (laço polimórfico chama calcularMensalidade)
    // ESTUDO: Monta a descrição e chama calcularMensalidade() da modalidade concreta.
    public String descrever() {
        // ESTUDO: Polimorfismo: chama a implementação da modalidade concreta.
        return getClass().getSimpleName() + " #" + codigo + " - " + nome + " | Mensalidade: R$ " + String.format("%.2f", calcularMensalidade());
    }
}
