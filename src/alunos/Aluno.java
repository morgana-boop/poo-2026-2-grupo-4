package alunos;



public abstract class Aluno {
    private String nome;
    private String cpf;
    private int idade;

    public Aluno(String nome, String cpf, int idade){
        this.nome = nome;
        this.cpf = cpf;
        this.idade = idade;

        if(nome == null || nome.isBlank()){
            throw new IllegalArgumentException("Nome inválido");
        }

        if (cpf == null || !cpf.matches("[0-9]{11}")){
            throw new IllegalArgumentException("CPF Inválido");
        }

        if (idade < 7){
            throw new IllegalArgumentException("Idade insuficiente");
        }

    }

    public String consultarNome() {
        return this.nome.trim();
    }

    public String consultarCpf(){
        return this.cpf; 
    }

    public int consultarIdade(){
        return this.idade;
    }
    public abstract double percentualDeDesconto();

    public abstract String consultarTipo();

    public abstract String descricaoBeneficio();


    public void alterarNome(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome inválido");
        }
        this.nome = nome.trim();
    }

    public void alterarIdade(int idade) {
        if (idade < 7) {
            throw new IllegalArgumentException("Idade insuficiente");
        }
        this.idade = idade;
    }

     public boolean ehMaiorDeIdade() {
        return idade >= 18;
    }

    public boolean ehMenorDeIdade() {
        return idade < 18;
    }

    public String consultarPrimeiroNome() {
        String[] partes = nome.trim().split(" ");
        return partes[0];
    }

    public String consultarSobrenome() {
        String[] partes = nome.trim().split(" ");
        if (partes.length == 1) {
            return "";
        }
        return partes[partes.length - 1];
    }

    public String consultarNomeEmMaiusculo() {
        return nome.toUpperCase();
    }

    public String consultarCpfFormatado() {
        return cpf.substring(0, 3) + "." + cpf.substring(3, 6) + "." + cpf.substring(6, 9) + "-" + cpf.substring(9, 11);
    }

    public boolean cpfConfere(String outroCpf) {
        return cpf.equals(outroCpf);
    }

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

    public int anosParaCompletar(int idadeAlvo) {
        if (idadeAlvo <= idade) {
            return 0;
        }
        return idadeAlvo - idade;
    }

    public boolean possuiDesconto() {
        return percentualDeDesconto() > 0;
    }

    public String consultarDescontoEmTexto() {
        return Math.round(percentualDeDesconto() * 100) + "%";
    }

    public double calcularValorComDesconto(double valor) {
        if (valor < 0) {
            throw new IllegalArgumentException("Valor inválido");
        }
        return valor * (1.0 - percentualDeDesconto());
    }

    public double calcularEconomia(double valor) {
        if (valor < 0) {
            throw new IllegalArgumentException("Valor inválido");
        }
        return valor * percentualDeDesconto();
    }

    public String consultarResumo() {
        return consultarPrimeiroNome() + " (" + consultarTipo() + ", " + consultarFaixaEtaria() + ")";
    }
    
    public String descrever() {
        return getClass().getSimpleName() + " | " + nome + " | CPF: " + cpf + " | Idade: " + idade + " | Desconto: " + Math.round(percentualDeDesconto() * 100) + "%";
    }
}
