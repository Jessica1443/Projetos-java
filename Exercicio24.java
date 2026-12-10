package atividades;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class Exercicio24 {
    public static void main(String[] args) {
        //CRIAR A JANELA
        JFrame janela = new JFrame();

        //Definir as Dimensões da janela
        janela.setSize(600, 400);

        //Definir Título da janela
        janela.setTitle("Restaurante Java");

        //Centrar a janela
        janela.setLocationRelativeTo(null);
        
        //permite ao contentor gerir a posição dos componentes
        janela.setLayout(null);

        //Impedir que a janela seja redimensionada
        janela.setResizable(false);

        //Permite Terminar o programa ao fechar
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        //Criar um texto
        JLabel texto = new JLabel("Bem-vindo ao Restaurante!");

        //Posicionar o texto
        texto.setBounds(50, 10, 200, 30);

        //Adicionar texto à janela
        janela.add(texto);

        //Criar o botão
        JButton btao = new JButton("Entrada");
        btao.setBounds(50, 80, 2, 3 );
        JButton bta = new JButton("Prato de Carne");
        bta.setBounds(50, 80, 2, 3 );
        JButton bto = new JButton("Pratos de Peixe");
        bto.setBounds(50, 80, 2, 3 );
        JButton bti = new JButton("Sobremesas");
        bti.setBounds(50, 80, 2, 3 );
        JButton btn = new JButton("Sair");
        btn.setBounds(50, 80, 2, 3 );

        //Adicionar o btn À janela
        janela.add(btn);
        janela.add(bto);
        janela.add(bti);
        janela.add(btao);





        //Mostrar a janela
        janela.setVisible(true);

    }

}
