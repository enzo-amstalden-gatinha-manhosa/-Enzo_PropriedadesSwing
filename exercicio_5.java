import javax.swing.*; // Componentes swing
import java.awt.*; // Importa o GridLayout
import java.awt.event.*; // Importa o ActionListener

public class exercicio_5 {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Exercício 1"); // Janela principal
        frame.setSize(350,200);  // Tamanho da janela
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Botão de fechar
        frame.setLocationRelativeTo(null); // Centraliza a janela
        frame.setLayout(new GridLayout(5, 2, 10, 10)); // Layout em Grid

        // Botões de opção
        JRadioButton masculino = new JRadioButton("Masculino");
        JRadioButton feminino = new JRadioButton("Feminino");
        
        // Agrupamento dos botões
        ButtonGroup Genero = new ButtonGroup();
        Genero.add(masculino);
        Genero.add(feminino);

        JButton botaoExibir = new JButton("Exibir");

        botaoExibir.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String generoSelecionado = "";
                if (masculino.isSelected()) {
                    generoSelecionado = "Masculino";
                } else if (feminino.isSelected()) {
                    generoSelecionado = "Feminino";
                } else {
                    JOptionPane.showMessageDialog(frame, "Por favor, selecione um gênero.");
                    return;
                }

                JOptionPane.showMessageDialog(frame,
                "Gênero selecionado com sucesso!\nGênero: " + generoSelecionado,
                "Gênero selecionado com sucesso!",
                JOptionPane.INFORMATION_MESSAGE);


            }
        });

        frame.add(masculino);
        frame.add(feminino);
        frame.add(botaoExibir);

        frame.setVisible(true);
        
    }
}