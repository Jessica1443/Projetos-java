package atividades.exercicio22;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Scanner input = new Scanner(System.in);

        
        
        // //Pedir o nome
        //  System.out.println("Insira o seu nome: ");
        //  String nome = input.nextLine();
        
        //Pedir idade
        //  System.out.println("Insira a idade: ");
        //  int idade = input.nextInt();
        
        System.out.println();
        
        //Objetos das diversas classes - iNSTANCIAÇão das classes
        //  
        //Chamada dos métodos
        // mensagem1.mensagemDeBoasVindas();
        
        //Apresentar os detalhes
        
        //Testar a class Entrada
        Entrada e1 = new Entrada("sopa", 2.50);
        Entrada e2 = new Entrada("Cesto de Pão", 1.50);
        
        
        PratoCarne pc1 = new PratoCarne("panado", 8.00, "batatafrita");
        PratoCarne pc2 = new PratoCarne("coxa", 10.00, "batata");
        
        PratoPeixe pp1 = new PratoPeixe("bacalhau", 9.00, "bacalhau");
        PratoPeixe pp2 = new PratoPeixe("saldinha", 11.00, "saldinha");
        
        pp1.mostrarDetalhes();
        System.out.println(pc1.getPreco());
        
        Sobremesa sob1 = new Sobremesa("bolo de chocolate", 5.00, true);
        Sobremesa sob2 = new Sobremesa("pudim", 5.00, true);
        
        Bebida be1 = new Bebida("Adamado", 15.00, true);
        Bebida be2 = new Bebida("Selveja", 10.00, true);
        Bebida be3 = new Bebida("Santal", 2.00, false);
        
        //Testar as encomendas
        Encomenda enc1 = new Encomenda(1.5, 2);
        
        //adicionar produto
        enc1.adicionarProduto(be2.getPreco(), 2);
        enc1.adicionarProduto(e1.getPreco(), 2);
        enc1.adicionarProduto(e2.getPreco(), 2);
        enc1.adicionarProduto(pp1.getPreco(), 2);
        enc1.adicionarProduto(sob1.getPreco(), 2);
        
        //Criar aqui a janela - Instanciar 
        JanelaRestaurante jr1 = new JanelaRestaurante();
        jr1.criarJanela(e1, e2, pc1, pc2);

        // enc1.mostrarResumo();

        //Chamada da classe do meu - menu Iterativo
        // menu1.menuAdulto(input, mensagem1, enc1, e1, e2, pc1, pc2, pp1, pp2, sob1, sob2, be1, be2, be3);

        // input.close();
   
    }

}