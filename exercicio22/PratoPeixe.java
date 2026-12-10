package atividades.exercicio22;

public class PratoPeixe {
    private String nome;
    private double preco;
    private String tipoPeixe;
    
    public PratoPeixe(String nome, double preco, String tipoPeixe) {
        this.nome = nome;
        this.preco = preco;
        this.tipoPeixe = tipoPeixe;
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    public String getTipoPeixe() {
        return tipoPeixe;
    }

    public void mostrarDetalhes(){
        System.out.println("Nome: " + nome);
        System.out.println("Preço: " + preco + " euro ");
        System.out.println("TipoPeixe: " + tipoPeixe);
        System.out.println("-----------------------");
    }

    

}
