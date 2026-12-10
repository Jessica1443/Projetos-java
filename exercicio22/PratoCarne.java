package atividades.exercicio22;

public class PratoCarne {
    private String nome;
    private double preco;
    private String acompanhamento;
    
    public PratoCarne(String nome, double preco, String acompanhamento) {
        this.nome = nome;
        this.preco = preco;
        this.acompanhamento = acompanhamento;
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    public String getAcompanhamento() {
        return acompanhamento;
    }

    public void mostrarDetalhes(){
        System.out.println("Nome: " + nome);
        System.out.println("Preço: " + preco + " euro ");
        System.out.println("Acompanhamento: " + acompanhamento);
        System.out.println("---------------------------------");

    }


}
