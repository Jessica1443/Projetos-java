package atividades.exercicio25;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //Criamos o objeto
        Scanner input = new Scanner (System.in);

        System.out.println("Insira o ano atual: ");
        int anoAtual = input.nextInt();
        
        System.out.println("Insira o ano de nascimento: ");
        int anoNascimento = input.nextInt();

        //Instanciação
        //Passamos os dados para o construtor
        CalculoIdade davi = new CalculoIdade(anoNascimento, anoAtual);

        //Chamada do Método
        int idade = davi.calcularIdade();
        System.out.println("O davi tem : " + idade + " anos ");

        //Alterar variáveis iniciais
        davi.setAnoNascimento(2000);
        //Chamda do Método
        idade = davi.calcularIdade();

        System.out.println("Nova idade do davi: " + idade);

        input.close();

    }

}
