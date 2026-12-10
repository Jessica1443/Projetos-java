package atividades.exercicio22;

public class Mensagem {
     //Variaveis
     private String nome;

     //Passagem de dados - Construtor
     public Mensagem(String nome){
          this.nome = nome;
     }

     
     //Método que cria a mensagem de boas vindas
     public void mensagemDeBoasVindas(){
          System.out.println("Seja Bem vindo " + nome);

     }

     //método que criA A mensagem de boas vindas
  
     public void mostrarDespedida(){
        System.out.println("Obrigada! Volte sempre " + nome);
    }

    public void mostrarErro(){
       System.out.println("Desculpe, ocorreu um erro!");
       System.out.println("Por favor, tente novamente: ");
    }


    //Metodo de negacao de bebidas de criamça
    public void mostrarErroCriancas(){
       System.out.println("meu querido, não tens idade para engerir bebidas alcólicas ");
    }





}