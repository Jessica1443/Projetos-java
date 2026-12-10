package atividades;

import java.util.ArrayList;
import java.util.Scanner;

public class Exercicio16_1 {
    public static void main(String[]args){
        Scanner input = new Scanner(System.in);

        ArrayList<String> convidados = new ArrayList<>();

        System.out.println("Insira os nomes dos participantes da festa: ");
        System.out.println("(Insira Sair para terminar o programa)");

        while (true) {
            String nomes = input.nextLine();

            if(nomes.equalsIgnoreCase("Sair")){
                break;
            }
            convidados.add(nomes);
        }

        System.out.println("----- Lista de convidados -----");
        for(String convidado : convidados){
            System.out.println(convidado);

        }

        input.close();

        


    }

}
