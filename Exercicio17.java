package atividades;

public class Exercicio17 {
    public static void main(String[]args){
        int valor[] = {2, 0, 3, 9};
        valor[valor[2]] = valor[valor[1]];

        for (int i: valor){
            System.out.print(i);
        }
    }

}
