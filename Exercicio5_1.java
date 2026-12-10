package atividades;

import java.util.Scanner;
public class Exercicio5_1 {
    public static void main (String[]args){
        Scanner input = new Scanner(System.in);

        System.out.println("Introduza um numero de 1 a 7:");
        int numero = input.nextInt();

        switch(numero){
            case 1: System.out.println("Segunda-feira"); break;
            case 2: System.out.println("Terça-feira"); break;
            case 3: System.out.println("Quarta-feira"); break;
            case 4: System.out.println("Quinta-feira"); break;
            case 5: System.out.println("Sexta-feira"); break;
            case 6: System.out.println("Sábado"); break;
            case 7: System.out.println("Domingo"); break;
            default: System.out.println("Número inválido. Introduza um número de 1 a 7.");


        }

        input.close();

    }
  
}
