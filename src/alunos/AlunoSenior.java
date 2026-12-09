package alunos;

//classe dos alunos seniors

public class AlunoSenior extends Aluno{

    // ESTUDO: Construtor da subclasse: chama o construtor de Aluno com super().
    public AlunoSenior(String nome, String cpf, int idade){
        // ESTUDO: Herança: chama o construtor da superclasse para inicializar os dados comuns.
        super(nome,cpf,idade);
    }

    // ESTUDO: Sobrescrita: define desconto de 30% para Senior.
    @Override
    public double percentualDeDesconto(){
        return 0.30;
    }
    
    // ESTUDO: Sobrescrita: identifica a categoria Senior.
    @Override
    public String consultarTipo(){
        return "Senior";
    }

    // ESTUDO: Sobrescrita: descreve o benefício de 30% de desconto.
     @Override
    public String descricaoBeneficio(){
        return "Desconto de 30% para seniors";
    }

    // ESTUDO: Consulta: indica prioridade quando a idade é de pelo menos 60 anos.
    public boolean possuiPrioridade(){
        // ESTUDO: Chama o getter consultarIdade() herdado de Aluno.
        return consultarIdade() >= 60;
    }
}