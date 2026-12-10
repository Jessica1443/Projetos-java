package atividades;

import java.util.Scanner;

public interface Exercicio21 {
    public static void main(String[] args) {
         Scanner input = new Scanner(System.in);

        //Cria um     objeto da matriz com 10 linhas e 10 colunas
        int matrizDeNumeros[][] = new int[10][10];

        //Preencher a matriz (matrix)
        for(int i = 0; i<10; i++){
            for(int j = 0; j<10; j++){
                System.out.println("Insira um numero: ");
                matrizDeNumeros[i][j] = input.nextInt();
            }
        }

        //Percorrer a matriz inteira
        System.out.println("Matriz original: ");
        for(int i=0; i<10;i++){
            for(int j = 0; j<10; j++){
                System.out.print(matrizDeNumeros[i][j] + "\t");
            }
            System.out.println();
        }

        //Percorrer a matriz na ordem inversa
        System.out.println("Ordem inversa: ");
        for(int i = 9; i>=0; i--){
            for(int j = 9; j >=0; j--){
                System.out.print(matrizDeNumeros[i][j] + "\t");
            }
            System.out.println();
        }

        input.close();
     
    }

}
