package alunos;

//subclasse dos alunos regulares

public class AlunoRegular extends Aluno{

    // ESTUDO: Construtor da subclasse: chama o construtor de Aluno com super().
    public AlunoRegular(String nome, String cpf, int idade){
        // ESTUDO: Herança: chama o construtor da superclasse para inicializar os dados comuns.
        super(nome,cpf,idade);
    }
   
    // ESTUDO: Sobrescrita: define desconto de 0% para Regular.
    @Override
    public double percentualDeDesconto(){
        return 0.0;
    }
    // ESTUDO: Sobrescrita: identifica a categoria Regular.
    @Override
    public String consultarTipo(){
        return "Regular";
    }

    // ESTUDO: Sobrescrita: descreve o benefício de 0% de desconto.
    @Override
    public String descricaoBeneficio(){
        return "Sem desconto";
    }
}