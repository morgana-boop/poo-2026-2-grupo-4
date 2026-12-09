package alunos;



public abstract class Aluno {
    private String nome;
    private String cpf;
    private int idade;

    // ESTUDO: Construtor da classe abstrata: guarda os dados e valida nome, CPF e idade.
    public Aluno(String nome, String cpf, int idade){
        this.nome = nome;
        this.cpf = cpf;
        this.idade = idade;

        // ESTUDO: Validação de texto: verifica preenchimento ou formato.
        if(nome == null || nome.isBlank()){
            // ESTUDO: Validação: lança exceção para parâmetro ou estado inválido.
            throw new IllegalArgumentException("Nome inválido");
        }

        // ESTUDO: Validação de texto: verifica preenchimento ou formato.
        if (cpf == null || !cpf.matches("[0-9]{11}")){
            // ESTUDO: Validação: lança exceção para parâmetro ou estado inválido.
            throw new IllegalArgumentException("CPF Inválido");
        }

        if (idade < 7){
            // ESTUDO: Validação: lança exceção para parâmetro ou estado inválido.
            throw new IllegalArgumentException("Idade insuficiente");
        }

    }

    // ESTUDO: Getter: devolve o nome sem espaços nas extremidades.
    public String consultarNome() {
        // ESTUDO: Método de String: formata ou extrai parte do texto.
        return this.nome.trim();
    }

    // ESTUDO: Getter: devolve o CPF usado nas buscas.
    public String consultarCpf(){
        return this.cpf; 
    }

    // ESTUDO: Getter: devolve a idade armazenada.
    public int consultarIdade(){
        return this.idade;
    }
    // ESTUDO: Método abstrato: cada subclasse informa seu desconto; base do polimorfismo.
    public abstract double percentualDeDesconto();

    // ESTUDO: Método abstrato: cada categoria informa seu tipo.
    public abstract String consultarTipo();

    // ESTUDO: Método abstrato: cada categoria descreve seu benefício.
    public abstract String descricaoBeneficio();


    // ESTUDO: Encapsulamento: valida e altera o nome.
    public void alterarNome(String nome) {
        // ESTUDO: Validação de texto: verifica preenchimento ou formato.
        if (nome == null || nome.isBlank()) {
            // ESTUDO: Validação: lança exceção para parâmetro ou estado inválido.
            throw new IllegalArgumentException("Nome inválido");
        }
        // ESTUDO: Método de String: formata ou extrai parte do texto.
        this.nome = nome.trim();
    }

    // ESTUDO: Encapsulamento: impede idade inferior a 7 antes da alteração.
    public void alterarIdade(int idade) {
        if (idade < 7) {
            // ESTUDO: Validação: lança exceção para parâmetro ou estado inválido.
            throw new IllegalArgumentException("Idade insuficiente");
        }
        this.idade = idade;
    }

     // ESTUDO: Consulta: verifica se a idade é pelo menos 18.
     public boolean ehMaiorDeIdade() {
        return idade >= 18;
    }

    // ESTUDO: Consulta: verifica se a idade é inferior a 18.
    public boolean ehMenorDeIdade() {
        return idade < 18;
    }

    // ESTUDO: Separa o nome e retorna a primeira palavra.
    public String consultarPrimeiroNome() {
        // ESTUDO: Método de String: formata ou extrai parte do texto.
        String[] partes = nome.trim().split(" ");
        return partes[0];
    }

    // ESTUDO: Separa o nome e retorna a última palavra, se houver.
    public String consultarSobrenome() {
        // ESTUDO: Método de String: formata ou extrai parte do texto.
        String[] partes = nome.trim().split(" ");
        if (partes.length == 1) {
            return "";
        }
        return partes[partes.length - 1];
    }

    // ESTUDO: Transforma o nome em maiúsculas.
    public String consultarNomeEmMaiusculo() {
        // ESTUDO: Método de String: formata ou extrai parte do texto.
        return nome.toUpperCase();
    }

    // ESTUDO: Formata os 11 dígitos do CPF em grupos.
    public String consultarCpfFormatado() {
        // ESTUDO: Método de String: formata ou extrai parte do texto.
        return cpf.substring(0, 3) + "." + cpf.substring(3, 6) + "." + cpf.substring(6, 9) + "-" + cpf.substring(9, 11);
    }

    // ESTUDO: Compara o CPF recebido com o armazenado.
    public boolean cpfConfere(String outroCpf) {
        // ESTUDO: Compara o conteúdo textual.
        return cpf.equals(outroCpf);
    }

    // ESTUDO: Classifica a idade em uma faixa etária.
    public String consultarFaixaEtaria() {
        if (idade < 12) {
            return "Criança";
        }
        if (idade < 18) {
            return "Adolescente";
        }
        if (idade < 60) {
            return "Adulto";
        }
        return "Idoso";
    }

    // ESTUDO: Calcula quantos anos faltam até a idade desejada.
    public int anosParaCompletar(int idadeAlvo) {
        if (idadeAlvo <= idade) {
            return 0;
        }
        return idadeAlvo - idade;
    }

    // ESTUDO: Consulta o desconto definido pela subclasse (polimorfismo).
    public boolean possuiDesconto() {
        // ESTUDO: Polimorfismo: executa percentualDeDesconto() da categoria concreta de Aluno.
        return percentualDeDesconto() > 0;
    }

    // ESTUDO: Converte percentualDeDesconto() em texto percentual.
    public String consultarDescontoEmTexto() {
        // ESTUDO: Polimorfismo: executa percentualDeDesconto() da categoria concreta de Aluno.
        return Math.round(percentualDeDesconto() * 100) + "%";
    }

    // ESTUDO: Valida o valor e aplica o desconto polimórfico.
    public double calcularValorComDesconto(double valor) {
        if (valor < 0) {
            // ESTUDO: Validação: lança exceção para parâmetro ou estado inválido.
            throw new IllegalArgumentException("Valor inválido");
        }
        // ESTUDO: Polimorfismo: executa percentualDeDesconto() da categoria concreta de Aluno.
        return valor * (1.0 - percentualDeDesconto());
    }

    // ESTUDO: Valida o valor e calcula a economia pelo desconto polimórfico.
    public double calcularEconomia(double valor) {
        if (valor < 0) {
            // ESTUDO: Validação: lança exceção para parâmetro ou estado inválido.
            throw new IllegalArgumentException("Valor inválido");
        }
        // ESTUDO: Polimorfismo: executa percentualDeDesconto() da categoria concreta de Aluno.
        return valor * percentualDeDesconto();
    }

    // ESTUDO: Combina primeiro nome, tipo polimórfico e faixa etária.
    public String consultarResumo() {
        // ESTUDO: Polimorfismo: executa consultarTipo() da categoria concreta de Aluno.
        return consultarPrimeiroNome() + " (" + consultarTipo() + ", " + consultarFaixaEtaria() + ")";
    }
    
    // ESTUDO: Monta a descrição do aluno; chama o desconto da subclasse.
    public String descrever() {
        // ESTUDO: Polimorfismo: executa percentualDeDesconto() da categoria concreta de Aluno.
        return getClass().getSimpleName() + " | " + nome + " | CPF: " + cpf + " | Idade: " + idade + " | Desconto: " + Math.round(percentualDeDesconto() * 100) + "%";
    }
}
