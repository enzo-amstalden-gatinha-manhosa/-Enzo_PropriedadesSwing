import javax.swing.*;  // Componentes swing
import javax.swing.text.MaskFormatter; // Importa a mascara do campo formatada
import java.awt.*; // Importa o GridLayout
import java.text.ParseException; // Importa o try e o catch

public class exercicio_4 {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Exercício 1"); // Janela principal
        frame.setSize(350,200);  // Tamanho da janela
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Botão de fechar
        frame.setLocationRelativeTo(null); // Centraliza a janela

        JPanel panel = new JPanel(); // Painel 
        panel.setLayout(new FlowLayout(FlowLayout.LEFT, 10, 20));
        
        JLabel label = new JLabel("Data de nascimento:");

        try {
            MaskFormatter mask = new MaskFormatter("##/##/####"); // Máscara no formato de data
            mask.setPlaceholderCharacter('_'); // Espaços vazios como _

            JFormattedTextField campoData = new JFormattedTextField(mask); // Campo de texto usando a mascara
            campoData.setColumns(6); // Largura do campo

            panel.add(label);
            panel.add(campoData);
        } catch (ParseException e) {
            e.printStackTrace();
        }

        frame.add(panel);

        frame.setVisible(true);
    }
}
