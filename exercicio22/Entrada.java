package atividades.exercicio22;

public class Entrada {
    private String nome;
    private double preco;
    //Construtor com dois parametros
    public Entrada(String nome, double preco){
        this.nome = nome;
        this.preco = preco;
    }
    // Getter Devolve o nome
    public String getNome(){
        return nome;
    }
    // Getter Devolve o preço
    public double getPreco(){
        return preco;
    }


    //Métodos para os detalhes das variáveis
    public void mostrarDetalhes(){
        System.out.println("Nome: " + nome);
        System.out.println("Preço: " + preco);
        System.out.println("-----------------------");
    }

}
