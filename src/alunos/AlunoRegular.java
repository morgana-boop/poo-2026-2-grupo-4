package alunos;


public class AlunoRegular extends Aluno{

    public AlunoRegular(String nome, String cpf, int idade){
        super(nome,cpf,idade);
    }
   
    @Override
    public double percentualDeDesconto(){
        return 0.0;
    }
    @Override
    public String consultarTipo(){
        return "Regular";
    }

    @Override
    public String descricaoBeneficio(){
        return "Sem desconto";
    }
}