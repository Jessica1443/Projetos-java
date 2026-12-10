package atividades.exercicio22;

public class Encomenda {
    private double total;
    private int quantidadedeProdutos;

    //Construtor
    public Encomenda(){

    }

    public Encomenda(double total, int quantidadedeProdutos) {
        this.total = 0;
        this.quantidadedeProdutos = 0;
    }

    //Getters
    public double getTotal(){
        return total;
    }

    public int getQuantidadeProdutos(){
        return quantidadedeProdutos;
    }


    //Metodo que adiciona um produto
    public void adicionarProduto(double preco, int quantidade){
        if(preco > 0 && quantidade > 0){
            total += preco*quantidade;
            quantidadedeProdutos += quantidade;
        }else{
            System.out.println("Preço ou quantidade Inválidos");
        }
    }

    //etodos que mostra a quantidade de produtos e o total
    public void mostrarResumo(){
       System.out.println("********************* Resumo da Encomenda *********************");
       System.out.println("quantidade de produtos: "+ quantidadedeProdutos);
       System.out.printf("Total a pagar: %.2f euros%n", total );
    }
}
