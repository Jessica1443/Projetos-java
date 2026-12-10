package atividades.exercicio22;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

public class JanelaRestaurante {
    //metodo que permite desenhar a GUI
    public void criarJanela(){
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
                criarJanelaEntrada();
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

    public void criarJanelaEntrada(){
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
        JButton btnEntrada1 = new JButton("Pão de alho");
        btnEntrada1.setBounds(90, 70, 200, 40);

        //Segunda Entrada
        JButton btnEntrada2 = new JButton("Azeitona");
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
    

    //Criar janela secundaria
        JFrame janelaPratoCarne = new JFrame("PratoCarne");
        janelaEntrada.setSize(400, 300);
        janelaEntrada.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        janelaEntrada.setLayout(null);
        janelaEntrada.setLocationRelativeTo(null);

        //Título
        JLabel títulos = new JLabel("Pratos Disponíveis: ");
        título.setBounds(10, 20, 380, 30);
        título.setHorizontalAlignment(JLabel.CENTER); //Alinha o texto ao centro

        //Primeira Entrada
        JButton btnPratoCarne1 = new JButton("Aranha Frita");
        btnEntrada1.setBounds(90, 20, 200, 40);

        //Segunda Entrada
        JButton btnPratoCarne2 = new JButton("kebab de espíritos de Formingas");
        btnEntrada2.setBounds(90, 120, 200, 40);

        //Botão voltar
        JButton btnVolta = new JButton("Voltar");
        btnVoltar.setBounds(90, 230, 200, 40);

        //Atribuir um evento ao botão
        btnVolta.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e){
                janelaPratoCarne.dispose();
            }
        });

        janelaPratoCarne.add(títulos);
        janelaPratoCarne.add(btnPratoCarne1);
        janelaPratoCarne.add(btnPratoCarne2);
        janelaPratoCarne.add(btnVolta);

        //Mostrar Janela PratoCarne
        janelaPratoCarne.setVisible(true);
    }

}
