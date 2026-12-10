package atividades;
import java.util.Scanner;

public class Exercicio15 {
    public static void main (String[] args){
        Scanner input = new Scanner (System.in);

        String [] meses = {" janeiro ", " Fevereiro ", " Março ", " Abril ", " Maio ", " Junho ", " Julho ", " Agosto ", " Setembro ", " Outubro ", " Novembro ", " Dezembro "};

        int [] dias = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31}; 
        

        System.out.println(" Introduza um ano: ");
        int ano = input.nextInt();

        Boolean anobissexto = false;

        if((ano % 4 == 0 && ano % 100 != 0) || (ano % 400 == 0)){
            anobissexto = true;
        }

        if(anobissexto){
            dias[1] = 29;

            System.out.println(" O ano " + ano + " É bissexto ");

        } else {
            System.out.println(" O ano " + ano + " Não é bissexto ");
        }


        System.out.println(" \n--- Lista de Meses --- ");

        int i = 0;

        for(String mes : meses){
            System.out.println(" O mes de " + mes  + " tem " + dias[i] + " dias ");

            i++;
        }

        input.close();

    }

}
