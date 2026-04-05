/** Programa para verificar a idade do eleitor e informar se ele tem o direito de votar, se o voto é opcional ou obrigatório, ou se ele não pode votar.
 * O programa utiliza a biblioteca Swing para criar uma interface gráfica onde o usuário pode inserir seu ano de nascimento e clicar em um botão para obter o resultado.
 * O programa calcula a idade do eleitor com base no ano atual e exibe a mensagem correspondente.
 * @RaniMendes
 */
package com.ranimendes.votacao;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;

public class VotacaoSwing {
    private JButton btnClick;
    private JTextField lblAno;
    private JPanel painelResultado;
    private JLabel lblResultado;
    private JLabel lblIdade;
    private JPanel painelMenu;

    public VotacaoSwing() {

        // Obtém o ano atual usando a classe LocalDate
        LocalDate dataAtual = LocalDate.now();

        // Extrai o ano atual do objeto LocalDate
        int anoAtual = dataAtual.getYear();

        // Inicialmente, o painel de resultado está oculto
        painelResultado.setVisible(false);

        // Adiciona um ActionListener ao botão para calcular a idade e determinar o resultado quando o botão for clicado
        btnClick.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                // Exibe o painel de resultado quando o botão for clicado
                painelResultado.setVisible(true);

                // Converte o texto do campo de entrada para um número inteiro representando o ano de nascimento
                int anoNascimento = Integer.parseInt(lblAno.getText());

                // Calcula a idade do eleitor subtraindo o ano de nascimento do ano atual
                int idade = anoAtual - anoNascimento;

                // Exibe a idade calculada no rótulo lblIdade
                lblIdade.setText(String.valueOf(idade));

                // Verifica as condições para determinar se o eleitor pode votar, se o voto é opcional ou obrigatório, ou se ele não pode votar, e exibe a mensagem correspondente no rótulo lblResultado
                if(idade < 16){
                    lblResultado.setText("Não Vota"); // Se a idade for menor que 16, o eleitor não pode votar
                } else if((idade >= 16 && idade < 18) || (idade > 70) ){
                    lblResultado.setText("Voto Opcional"); // Se a idade estiver entre 16 e 18 anos ou for maior que 70 anos, o voto é opcional
                } else{
                    lblResultado.setText("Voto Obrigatório"); // Se a idade for entre 18 e 70 anos, o voto é obrigatório
                }

            }
        });
    }

    public static void main(String[] args) {

        // Cria e exibe a interface gráfica usando o método invokeLater para garantir que a criação da interface ocorra na thread de despacho de eventos do Swing
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                JFrame frame = new JFrame("Votação"); // Cria uma nova janela com o título "Votação"
                frame.setContentPane(new VotacaoSwing().painelMenu); // Define o painel principal da janela como o painelMenu da classe VotacaoSwing
                frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Define a operação de fechamento da janela para encerrar o programa quando a janela for fechada
                frame.setSize(600,500); // Define o tamanho da janela para 600 pixels de largura e 500 pixels de altura
                frame.setLocationRelativeTo(null); // Centraliza a janela na tela
                frame.setVisible(true); // Torna a janela visível para o usuário
            }
        });
    }
}
