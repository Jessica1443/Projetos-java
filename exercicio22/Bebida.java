package atividades.exercicio22;

public class Bebida {
    private String nome;
    private double preco;
    private boolean alcoolica;
    
    public Bebida(String nome, double preco, boolean alcoolica) {
        this.nome = nome;
        this.preco = preco;
        this.alcoolica = alcoolica;
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    public boolean isAlcoolica() {
        return alcoolica;
    }
    
    
    public void mostrarDetalhes(){
        System.out.println("Nome: " + getNome());
        System.out.println("Preço: " + getPreco() + "euro");
        System.out.println("Alcoolica: " + alcoolica);
        if(isAlcoolica()){
            System.out.println("Tem alcool: sim");
        }
        else{
            System.out.println("Tem acool: Não");
        }
        System.out.println("-----------------------");
    }

    

}
