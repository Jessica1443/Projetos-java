package atividades.exercicio22;

import java.util.Scanner;

public class Menu {
    //Variaveis
    private int idade;
    //Construtor
    public Menu(int idade){
        this.idade = idade;
    }
    //Método que cria o menu de Adulto
    public void menuAdulto(Scanner input, Mensagem m1, Encomenda enc1, Entrada entrada1, Entrada entrada2, PratoCarne pratoCarne1, PratoCarne pratoCarne2,
     PratoPeixe pratoPeixe1, PratoPeixe pratoPeixe2, Sobremesa sobremesa1, Sobremesa sobremesa2 , Bebida bebida1, Bebida bebida2, Bebida bebida3){
        int opcao;
        int opcaoSair;



        //Definir opção de saída
        if(idade < 18){
            opcaoSair = 5;
        }else{
            opcaoSair = 6;
        }
        do{
            System.out.println("\n========== MENU ===========");
            System.out.println("1- Entradas");
            System.out.println("2- Prato de Carne");
            System.out.println("3- Prato de Peixe");
            System.out.println("4- Sobremesa");

            if(idade >= 18){
                System.out.println("5- Bebidas");
            }

            System.out.println(opcaoSair +" Sair ");
            System.out.println("Escolha uma opção: ");
            opcao = input.nextInt();

            switch (opcao) {
                case 1:
                    mostrarEntrada(entrada1);
                    break;
                case 2:
                    escolherCarne(input, enc1, pratoCarne1, pratoCarne1);
                    break;
                case 3:
                    escolherPeixe(input, enc1, pratoPeixe1, pratoPeixe2);
                    break;
                case 4:
                    mostrarSobremesa(sobremesa1);
                case 5:
                    if(idade >= 18){
                        bebidaEscolhida(input, enc1, bebida1, bebida1, bebida1);
                    }else{
                        m1.mostrarDespedida();
                    }  
                    break;       
                case 6:
                if(idade >= 18){
                    m1.mostrarDespedida();
                }else{
                    m1.mostrarErroCriancas();
                }    
                break;   
                default:
                    m1.mostrarErro();
                    
            }
        }while(opcao != opcaoSair);
    }

    //Metodos genericos
    public void mostrarEntrada(Entrada entrada1){
        System.out.println("--------- Entrada ------------");
        entrada1.mostrarDetalhes();
    }

    //Permite selecionar a carne escolhida pelo user
    public void escolherCarne(Scanner input, Encomenda encomenda, PratoCarne prato1, PratoCarne prato2){
        System.out.println("---> Lista de Carne");
        System.out.println("1- Carne de Aranha Frita");
        System.out.println("2- kebab de espiritos de formigas");

        System.out.println("Escolha uma opção: ");
        int escolha = input.nextInt();

        double preco = 0;

        switch (escolha) {
            case 1:
                prato1.getPreco();
                break;
            case 2: 
                prato2.getPreco();
                break;
            default:
                System.out.println("Prato Inválido");
                return;
        }

        //Pedir quantidade de pratos ao user 
        System.out.println("Quantidade: ");
        int quantidade = input.nextInt();

        encomenda.adicionarProduto(preco, quantidade);
    }

    //Permite selecionar a a entrada escolhida pelo user
    public void escolherEntrada(Scanner input, Encomenda encomenda, Entrada e1, Entrada e2){
        System.out.println("---> Lista de Entrada");
        System.out.println("1- Sopa");
        System.out.println("2- Cesto de pão");

        System.out.println("Escolha uma opção: ");
        int escolhaEntrada = input.nextInt();

        double preco = 0;

        switch (escolhaEntrada) {
            case 1:
                e1.getPreco();
                break;
            case 2: 
                e2.getPreco();
                break;
            default:
                System.out.println("Prato Inválido");
                return;
        }

        //Pedir quantidade de pratos ao user 
        System.out.println("Quantidade: ");
        int quantidade = input.nextInt();

        encomenda.adicionarProduto(preco, quantidade);
    }

    //Permite selecionar a bebida escolhida pelo user
    public void bebidaEscolhida(Scanner input, Encomenda encomenda, Bebida be1, Bebida be2, Bebida be3){

        if(idade < 18){
            System.out.println("Bebidas indisponíveis para menores de 18 anos");
            return;
        }
        
        System.out.println("\n== BEBIDAS ==");
        System.out.println("1- "+ be1.getNome());
        System.out.println("2- "+ be2.getNome());
        System.out.println("2- "+ be3.getNome());
        
        System.out.println("Escolha a bebida: ");
        int escolha = input.nextInt();

        double preco = 0;

        Bebida bebidaEscolhida;
        switch (escolha) {
            case 1: 
                bebidaEscolhida = be1;
                break;
            case 2: 
                bebidaEscolhida = be2;
                break;
            case 3:
                bebidaEscolhida = be3;
                break;
            default:
                System.out.println("Bebida Inválido");
                return;
        }

        if(bebidaEscolhida.isAlcoolica() && idade < 18){
            System.out.println("Bebida não permitida");
            return;
        }

        //Pedir quantidade de pratos ao user 
        System.out.println("Quantidade: ");
        int quantidade = input.nextInt();

        encomenda.adicionarProduto(preco, quantidade);
    }


    //Permite selecionar o peixe escolhida pelo user
    public void escolherPeixe(Scanner input, Encomenda encomenda, PratoPeixe pratoPeixe1, PratoPeixe pratoPeixe2){
        System.out.println("---> Lista de Peixe");
        System.out.println("1- peixe de bacalhau cozido");
        System.out.println("2- saldinha açada");

        System.out.println("Escolha uma opção: ");
        int opcaoPratoPeixe = input.nextInt();

        double preco = 0;

        switch (opcaoPratoPeixe) {
            case 1:
                pratoPeixe1.getPreco();
                break;
            case 2: 
                pratoPeixe2.getPreco();
                break;
            default:
                System.out.println("Prato Inválido");
                return;
        }

        //Pedir quantidade de pratos ao user 
        System.out.println("Quantidade: ");
        int quantidade = input.nextInt();

        encomenda.adicionarProduto(preco, quantidade);
    }

        //Permite selecionar a Sobremesa escolhida pelo user
    public void escolherSobremesa(Scanner input, Encomenda encomenda, Sobremesa sob1, Sobremesa sob2){
        System.out.println("---> Lista de Sobremesa");
        System.out.println("1- Bolo de Chocolate");
        System.out.println("2- Bolo Pudim");

        System.out.println("Escolha uma opção: ");
        int opcaoSobremesa = input.nextInt();

        double preco = 0;

        switch (opcaoSobremesa) {
            case 1:
                sob1.getPreco();
                break;
            case 2: 
                sob2.getPreco();
                break;
            default:
                System.out.println("Prato Inválido");
                return;
        }

        //Pedir quantidade de sobremesa ao user 
        System.out.println("Quantidade: ");
        int quantidade = input.nextInt();

        encomenda.adicionarProduto(preco, quantidade);
    }



    public void mostrarSobremesa(Sobremesa sobremesa1){
        System.out.println("--------- Sobremesa ------------");
    }

    public void mostrarBebida(Bebida bebida1 ){
        System.out.println("--------- Bebida ------------");
        if(bebida1.isAlcoolica() && idade <18){
            bebidaEscolhida(null, null, bebida1, bebida1, bebida1);
            System.out.println("Bebidas indisponiveis para menores de 18 anos");
        } else{
            System.out.println("----- Bebida ------");
             bebida1.mostrarDetalhes();
        }
  
        System.out.println("-- Menu --");
        System.out.println("1 - Entrada");
        System.out.println("2 - Prato Carne");
        System.out.println("3 - Prato Peixe");
        System.out.println("4 - Sobremesa");


    }

    





}
