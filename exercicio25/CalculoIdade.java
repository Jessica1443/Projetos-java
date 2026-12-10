package atividades.exercicio25;

public class CalculoIdade {
    private int anoNascimento;
    private int anoAtual;
    private int idade;

    public CalculoIdade(int anoNascimento, int anoAtual){
        this.anoNascimento = anoNascimento;
        this.anoAtual = anoAtual;
    }

    
    public int calcularIdade(){
        idade = anoNascimento - anoAtual;
        return idade;
    }

    //Get
    public int getAnoNascimento(){
        return anoNascimento;
    }

    public int getAnoAtual(){
        return anoAtual;
    }

    //Set
    public void setAnoNascimento(int anoNascimento){
        this.anoNascimento = anoNascimento;
    }

    public void setAnoAtual(int anoAtual){
        this.anoAtual = anoAtual;
    }
}
