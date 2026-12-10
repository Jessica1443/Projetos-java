package atividades.exercicio22;

public class Sobremesa {
    private String nome;
    private double preco;
    private boolean temaCucar;

    public Sobremesa(String nome, double preco, boolean temaCucar) {
        this.nome = nome;
        this.preco = preco;
        this.temaCucar = temaCucar;
    }
    public String getNome() {
        return nome;
    }
    public double getPreco() {
        return preco;
    }
    public boolean isTemaCucar() {
        return temaCucar;
    }

    public void mostrarDetalhes(){
        System.out.println("Nome: " + getNome());
        System.out.println("Preço: " + getPreco() + " euro ");
        System.out.println("TemaCucar: " + temaCucar);
        if(isTemaCucar()){
            System.out.println("Tem açucar: sim");
        }
        else{
            System.out.println("Tem açucar: Não");
        }
        System.out.println("-----------------------");
    }

    

}
