package atividades;


public class Materias {
    public static void main(String[] args) {
        System.out.println(idade(2024, 1945));
    }

    public static int idade(int anoAtual, int anoNascimento){
        int idade = anoAtual - anoNascimento;

        return idade;
    }
}
