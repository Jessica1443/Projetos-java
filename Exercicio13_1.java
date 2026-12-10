package atividades;
import java.util.Scanner;

public class Exercicio13_1 {
    public static void main(String[]args){
        Scanner input = new Scanner(System.in);

        System.out.println("=== Calculadora simples ===");
    
        System.out.println("Introduza o primeiro numero:");
        double num1 = input.nextDouble();

        System.out.println("Introduza o segundo numero:");
        double num2 = input.nextDouble();

        System.out.println("Escolhe a operação(+, -, *, /) : ");
        char operacao = input.next().charAt(0); //devolve o carater que está na posiçãoda string

        double resultado;

        switch (operacao){
            case '+':
                resultado = num1 + num2;
                break;
            case '-':
                resultado = num1 - num2;
                break;
            case '*':
                resultado = num1 * num2;
                break;
            case'/':
               if(num2 != 0){
                resultado = num1 / num2;

               } else {
                System.out.println("Erro: divisão por zero!");
                input.close();
                return ;

               }
               break;
            default:
                System.out.println("Operação inválida!");
                input.close();
                return;
                

        }

        System.out.println("Resultado: " + resultado);

        input.close();


    }

}
