package atividades.exercicio22.graphicTest;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class GraphicTest1 {
    public static void main(String[] args) {
        //CRIAR A JANELA
        JFrame janela = new JFrame();

        //Definir as Dimensões da janela
        janela.setSize(500, 300);

        //Definir Título da janela
        janela.setTitle("A minha primeira janela!");

        //Centrar a janela
        janela.setLocationRelativeTo(null);

        //Impedir que a janela seja redimensionada
        janela.setResizable(false);

        //Permite Terminar o programa ao fechar
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        //Criar um texto
        JLabel texto = new JLabel("testar o texto : )");

        //Posicionar o texto
        texto.setBounds(100, 30, 200, 30);

        //Adicionar texto à janela
        janela.add(texto);

        //Criar o botão
        JButton btn = new JButton("Clica aqui");
        btn.setBounds(50, 80, 2, 3 );

        //Adicionar o btn À janela
        janela.add(btn);





        //Mostrar a janela
        janela.setVisible(true);

    
    }

}
