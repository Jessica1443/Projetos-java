package atividades.exercicio22;

import java.awt.event.ActionListener;
import java.util.Locale;
import java.awt.event.ActionEvent;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

public class JanelaRestaurante {
    //metodo que permite desenhar a GUI
    public void criarJanela(Entrada e1, Entrada e2, PratoCarne pc1, PratoCarne pc2, PratoPeixe pp1, PratoPeixe pp2, Sobremesa sob1, Sobremesa sob2, Bebida be1, Bebida be2, Bebida be3){
       //CRIAR A JANELA
        JFrame janela = new JFrame("Restaurante Java");

        //Definir as Dimensões da janela
        janela.setSize(600, 650);
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        janela.setLayout(null);
        janela.setLocationRelativeTo(null);

        //Criar a mensagem de boas-vindas
        JLabel mensagem = new JLabel("Bem-vindo ao Restaurante Java Jessica!");
        mensagem.setBounds(150, 30, 300, 30);

        //nome
        JLabel lblNome = new JLabel("Nome: ");
        lblNome.setBounds(100, 80, 80, 40);
        JTextField txtNome = new JTextField();
        txtNome.setBounds(170, 85, 250, 30);

        //Idade
        JLabel lblIdade = new JLabel("Idade: ");
        lblIdade.setBounds(100, 120, 80, 30);
        JTextField txtIdade = new JTextField();
        txtIdade.setBounds(170, 130, 250, 30);

        //Botão de validar
        JButton btnValidar = new JButton("Validar");
        btnValidar.setBounds(450, 90, 100, 40);


        //Adicionar texto à janela
        janela.add(mensagem);

        //Criar o botão
        JButton btnEntrada = new JButton("Entrada");
        btnEntrada.setBounds(170, 220, 250, 40 );

        JButton btnPc = new JButton("Prato de Carne");
        btnPc.setBounds(170, 270, 250, 40 );

        JButton btnPp = new JButton("Pratos de Peixe");
        btnPp.setBounds(170, 320, 250, 40 );

        JButton btnSobremesa = new JButton("Sobremesas");
        btnSobremesa.setBounds(170, 370, 250, 40 );

        JButton btnBebidas= new JButton("Bebidas");
        btnBebidas.setBounds(170, 420, 250, 40 );

        JButton btnSair= new JButton("Sair");
        btnSair.setBounds(450, 500, 90, 40 );

        //Desativar os botões do menu
        btnEntrada.setEnabled(false);
        btnPc.setEnabled(false);
        btnPp.setEnabled(false);
        btnSobremesa.setEnabled(false);

        //Esconder o botão Bebidas
        btnBebidas.setVisible(false);



        //Evento do botão sair
        btnSair.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                janela.dispose(); //Fecha o programa
            }
        });

        //Evento do botão Validar
        btnValidar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                //personalizar a mensagem
                mensagem.setText(" Bem-vindo ao Restaurante Java ");

                //Ativar os botões
                btnEntrada.setEnabled(false);
                btnPc.setEnabled(false);
                btnPp.setEnabled(false);
                btnSobremesa.setEnabled(false);

                String v_nome = txtNome.getText();
                if (v_nome.isEmpty()) {
                    JOptionPane.showMessageDialog(janela, 
                                                 "Não pode entrar sem inserir o nome!",
                                                 "Erro",
                                                JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                try{
                    // Obter e converter
                    int v_idade = Integer.parseInt(txtIdade.getText().trim());
                    if(v_idade <0 || v_idade > 120){
                        JOptionPane.showMessageDialog(janela, 
                                                 "a idadade está fora dos parametros.",
                                                 "alerta",
                                                JOptionPane.WARNING_MESSAGE);
                        
                       
                        return;
                    }
                    
                    //personalizar a mensagem
                    mensagem.setText(" Bem-vindo ao Restaurante Java " + v_nome);
    
                    janela.add(mensagem);
    
                    //Ativar os botões
                    btnEntrada.setEnabled(true);
                    btnPc.setEnabled(true);
                    btnPp.setEnabled(true);
                    btnSobremesa.setEnabled(true);

                    //verificar a idade
                    if(v_idade >= 18){
                        btnBebidas.setVisible(true);
                    }else{
                        btnBebidas.setVisible(false);
                    }

                }catch(NumberFormatException erroInteiro){
                    JOptionPane.showMessageDialog(janela,
                                                "Verifica a idade inserida",
                                                "Erro",
                                                JOptionPane.ERROR_MESSAGE
                    );              

                }
            }
        });

        btnEntrada.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                criarJanelaEntrada(e1, e2);
            }
        });

        btnPc.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                criarJanelaPratoCarne(pc1, pc2);
            }
        });

        
        btnPp.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                criarJanelaPratoPeixe(pp1, pp2);
            }
        });

        btnSobremesa.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                criarJanelaSobremesa(sob1, sob2);
            }
        });

        btnBebidas.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                criarJanelaBebida(be1, be2, be3);
            }
        });



        //Adicionar o btn À janela
        janela.add(lblNome);
        janela.add(txtNome);
        janela.add(lblIdade);
        janela.add(txtIdade);
        janela.add(btnValidar);
        janela.add(btnEntrada);
        janela.add(btnPc);
        janela.add(btnPp);
        janela.add(btnSobremesa);
        janela.add(btnSair);
        janela.add(btnBebidas);





        //Mostrar a janela
        janela.setVisible(true);
    }

    public void criarJanelaEntrada(Entrada e1, Entrada e2){
        //Criar janela secundaria
        JFrame janelaEntrada = new JFrame("Entradas");
        janelaEntrada.setSize(400, 400);
        janelaEntrada.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        janelaEntrada.setLayout(null);
        janelaEntrada.setLocationRelativeTo(null);

        //Título
        JLabel título = new JLabel("Entradas Disponíveis: ");
        título.setBounds(10, 20, 380, 30);
        título.setHorizontalAlignment(JLabel.CENTER); //Alinha o texto ao centro

        //Primeira Entrada
        JButton btnEntrada1 = new JButton(e1.getNome() + ": " + 
                String.format(                                    //Formata a String
                    Locale.forLanguageTag("pt-PT"),
                    "%.2f", //Inicio do especificador do formato. 2 casasdecimais
                    e1.getPreco() )//Valor a fomatar
                    + "€" //Simbolo do euro
       );
        
        btnEntrada1.setBounds(90, 70, 200, 40);

        //Segunda Entrada
        JButton btnEntrada2 = new JButton(e2.getNome() + ": " + 
                String.format(                                    //Formata a String
                    Locale.forLanguageTag("pt-PT"),
                    "%.2f", //Inicio do especificador do formato. 2 casasdecimais
                    e2.getPreco() )//Valor a fomatar
                    + "€" //Simbolo do euro
       );
        btnEntrada2.setBounds(90, 120, 200, 40);

        //Botão voltar
        JButton btnVoltar = new JButton("Voltar");
        btnVoltar.setBounds(90, 200, 200, 40);

        //Atribuir um evento ao botão
        btnVoltar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e){
                janelaEntrada.dispose();
            }
        });

        janelaEntrada.add(título);
        janelaEntrada.add(btnEntrada1);
        janelaEntrada.add(btnEntrada2);
        janelaEntrada.add(btnVoltar);

        //Mostrar Janela Entrada
        janelaEntrada.setVisible(true);
    }


    public void criarJanelaPratoCarne(PratoCarne pc1, PratoCarne pc2) {
    //Criar janela secundaria
        JFrame janelaPratoCarne = new JFrame("PratoCarne");
        janelaPratoCarne.setSize(400, 300);
        janelaPratoCarne.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        janelaPratoCarne.setLayout(null);
        janelaPratoCarne.setLocationRelativeTo(null);

        //Título
        JLabel título = new JLabel("Pratos Disponíveis: ");
        título.setBounds(10, 20, 380, 30);
        título.setHorizontalAlignment(JLabel.CENTER); //Alinha o texto ao centro

        //Primeiro prato
        JButton btnPc1 = new JButton(pc1.getNome() + ": " + 
                String.format(                                    //Formata a String
                Locale.forLanguageTag("pt-PT"),
                "%.2f", //Inicio do especificador do formato. 2 casasdecimais
                pc1.getPreco() )//Valor a fomatar
                + "€" //Simbolo do euro
       );
        btnPc1.setBounds(90, 80, 150, 40);

        //Segundo prato
        JButton btnPc2 = new JButton(pc1.getNome() + ": " + 
                String.format(                                    //Formata a String
                    Locale.forLanguageTag("pt-PT"),
                    "%.2f", //Inicio do especificador do formato. 2 casasdecimais
                    pc2.getPreco() )//Valor a fomatar
                    + "€" //Simbolo do euro
       );
        btnPc2.setBounds(90, 130, 150, 40);

        //Botão voltar
        JButton btnVolta = new JButton("Voltar");
        btnVolta.setBounds(90, 200, 150, 40);

        //Atribuir um evento ao botão
        btnVolta.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e){
                janelaPratoCarne.dispose();
            }
        });

        janelaPratoCarne.add(título);
        janelaPratoCarne.add(btnPc1);
        janelaPratoCarne.add(btnPc2);
        janelaPratoCarne.add(btnVolta);

        

        //Mostrar Janela PratoCarne
        janelaPratoCarne.setVisible(true);
    }

    public void criarJanelaPratoPeixe(PratoPeixe pp1, PratoPeixe pp2) {
    //Criar janela secundaria
        JFrame janelaPratoPeixe = new JFrame("PratoPeixes");
        janelaPratoPeixe.setSize(400, 300);
        janelaPratoPeixe.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        janelaPratoPeixe.setLayout(null);
        janelaPratoPeixe.setLocationRelativeTo(null);

        //Título
        JLabel título = new JLabel("Pratos Disponíveis: ");
        título.setBounds(10, 20, 380, 30);
        título.setHorizontalAlignment(JLabel.CENTER); //Alinha o texto ao centro


        //Primeiro prato
        JButton btnPp1 = new JButton(pp1.getNome() + ": " + 
                String.format(                                    //Formata a String
                Locale.forLanguageTag("pt-PT"),
                "%.2f", //Inicio do especificador do formato. 2 casasdecimais
                pp1.getPreco() )//Valor a fomatar
                + "€" //Simbolo do euro
       );
        btnPp1.setBounds(90, 80, 150, 40);

        //Segundo prato
        JButton btnPp2 = new JButton(pp2.getNome() + ": " + 
                String.format(                                    //Formata a String
                    Locale.forLanguageTag("pt-PT"),
                    "%.2f", //Inicio do especificador do formato. 2 casasdecimais
                    pp2.getPreco() )//Valor a fomatar
                    + "€" //Simbolo do euro
       );
        btnPp2.setBounds(90, 130, 150, 40);

        //Botão voltar
        JButton btnVolta = new JButton("Voltar");
        btnVolta.setBounds(90, 200, 150, 40);

        //Atribuir um evento ao botão
        btnVolta.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e){
                janelaPratoPeixe.dispose();
            }
        });

        janelaPratoPeixe.add(título);
        janelaPratoPeixe.add(btnPp1);
        janelaPratoPeixe.add(btnPp2);
        janelaPratoPeixe.add(btnVolta);

        

        //Mostrar Janela PratoCarne
        janelaPratoPeixe.setVisible(true);
    }

    public void criarJanelaSobremesa(Sobremesa sob1, Sobremesa sob2) {
    //Criar janela secundaria
        JFrame janelaSobremesa = new JFrame("Sobremesas");
        janelaSobremesa.setSize(400, 300);
        janelaSobremesa.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        janelaSobremesa.setLayout(null);
        janelaSobremesa.setLocationRelativeTo(null);

        //Título
        JLabel título = new JLabel("Sobremesas Disponíveis: ");
        título.setBounds(10, 20, 380, 30);
        título.setHorizontalAlignment(JLabel.CENTER); //Alinha o texto ao centro


        //Primeira Sobremesa
        JButton btnSob1 = new JButton(sob1.getNome() + ": " + 
                String.format(                                    //Formata a String
                Locale.forLanguageTag("pt-PT"),
                "%.2f", //Inicio do especificador do formato. 2 casasdecimais
                sob1.getPreco() )//Valor a fomatar
                + "€" //Simbolo do euro
       );
        btnSob1.setBounds(90, 80, 150, 40);

        //Segunda Sobremesa
        JButton btnSob2 = new JButton(sob2.getNome() + ": " + 
                String.format(                                    //Formata a String
                    Locale.forLanguageTag("pt-PT"),
                    "%.2f", //Inicio do especificador do formato. 2 casasdecimais
                    sob2.getPreco() )//Valor a fomatar
                    + "€" //Simbolo do euro
       );
        btnSob2.setBounds(90, 130, 150, 40);

        //Botão voltar
        JButton btnVolta = new JButton("Voltar");
        btnVolta.setBounds(90, 200, 150, 40);

        //Atribuir um evento ao botão
        btnVolta.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e){
                janelaSobremesa.dispose();
            }
        });

        janelaSobremesa.add(título);
        janelaSobremesa.add(btnSob1);
        janelaSobremesa.add(btnSob2);
        janelaSobremesa.add(btnVolta);

        

        //Mostrar Janela Sobremesa
        janelaSobremesa.setVisible(true);
    }

    
    public void criarJanelaBebida(Bebida be1, Bebida be2, Bebida be3) {
    //Criar janela secundaria
        JFrame janelaBebidas = new JFrame("Bebidas");
        janelaBebidas.setSize(400, 300);
        janelaBebidas.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        janelaBebidas.setLayout(null);
        janelaBebidas.setLocationRelativeTo(null);

        //Título
        JLabel título = new JLabel("Bebidas Disponíveis: ");
        título.setBounds(10, 20, 380, 30);
        título.setHorizontalAlignment(JLabel.CENTER); //Alinha o texto ao centro


        //Primeira Bebida
        JButton btnBe1 = new JButton(be1.getNome() + ": " + 
                String.format(                                    //Formata a String
                Locale.forLanguageTag("pt-PT"),
                "%.2f", //Inicio do especificador do formato. 2 casasdecimais
                be1.getPreco() )//Valor a fomatar
                + "€" //Simbolo do euro
       );
        btnBe1.setBounds(90, 80, 150, 40);

        //Segunda Bebida
        JButton btnBe2 = new JButton(be2.getNome() + ": " + 
                String.format(                                    //Formata a String
                    Locale.forLanguageTag("pt-PT"),
                    "%.2f", //Inicio do especificador do formato. 2 casasdecimais
                    be2.getPreco() )//Valor a fomatar
                    + "€" //Simbolo do euro
       );
        btnBe2.setBounds(90, 130, 150, 40);

        //Terceira Bebida
        JButton btnBe3 = new JButton(be3.getNome() + ": " + 
                String.format(                                    //Formata a String
                    Locale.forLanguageTag("pt-PT"),
                    "%.2f", //Inicio do especificador do formato. 2 casasdecimais
                    be3.getPreco() )//Valor a fomatar
                    + "€" //Simbolo do euro
       );
        btnBe2.setBounds(90, 130, 150, 40);


        //Botão voltar
        JButton btnVolta = new JButton("Voltar");
        btnVolta.setBounds(90, 200, 150, 40);

        //Atribuir um evento ao botão
        btnVolta.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e){
                janelaBebidas.dispose();
            }
        });

        janelaBebidas.add(título);
        janelaBebidas.add(btnBe1);
        janelaBebidas.add(btnBe2);
        janelaBebidas.add(btnBe3);
        janelaBebidas.add(btnVolta);

        

        //Mostrar Janela Sobremesa
        janelaBebidas.setVisible(true);
    }

}
