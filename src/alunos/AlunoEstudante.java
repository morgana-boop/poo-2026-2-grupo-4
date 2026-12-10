package alunos;


public class AlunoEstudante extends Aluno{

    public AlunoEstudante(String nome, String cpf, int idade){
        super(nome,cpf,idade);
    }

    @Override
    public double percentualDeDesconto(){
        return 0.20;
    }

     @Override
    public String consultarTipo(){
        return "Estudante";
    }

    @Override
    public String descricaoBeneficio(){
        return "Desconto de 20% para estudantes";
    }
}