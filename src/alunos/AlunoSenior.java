package alunos;


public class AlunoSenior extends Aluno{

    public AlunoSenior(String nome, String cpf, int idade){
        super(nome,cpf,idade);
    }

    @Override
    public double percentualDeDesconto(){
        return 0.30;
    }
    
    @Override
    public String consultarTipo(){
        return "Senior";
    }

     @Override
    public String descricaoBeneficio(){
        return "Desconto de 30% para seniors";
    }

    public boolean possuiPrioridade(){
        return consultarIdade() >= 60;
    }
}