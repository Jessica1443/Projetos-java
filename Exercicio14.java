package atividades;

public class Exercicio14 {
    public static void main(String[]args){
        String [] meses = {"janeiro", "Fevereiro", "Março", "Abril", "Maio", "Junho", "Julho", "Agosto", "Setembro", "Outubro", "Novembro", "Dezembro"};

        int [] dias = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31}; 
        int i = 0;


        for(String mes : meses){
            System.out.println(" O mes de " + mes  + " tem " + dias[i] + " dias ");

            i++;
        }




       


    }

}
