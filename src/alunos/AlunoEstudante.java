package alunos;

//subclasse dos alunos estudantes

public class AlunoEstudante extends Aluno{

    // ESTUDO: Construtor da subclasse: chama o construtor de Aluno com super().
    public AlunoEstudante(String nome, String cpf, int idade){
        // ESTUDO: Herança: chama o construtor da superclasse para inicializar os dados comuns.
        super(nome,cpf,idade);
    }

    // ESTUDO: Sobrescrita: define desconto de 20% para Estudante.
    @Override
    public double percentualDeDesconto(){
        return 0.20;
    }

    // ESTUDO: Sobrescrita: identifica a categoria Estudante.
     @Override
    public String consultarTipo(){
        return "Estudante";
    }

    // ESTUDO: Sobrescrita: descreve o benefício de 20% de desconto.
    @Override
    public String descricaoBeneficio(){
        return "Desconto de 20% para estudantes";
    }
}