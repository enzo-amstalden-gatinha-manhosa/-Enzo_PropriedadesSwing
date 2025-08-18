import javax.swing.*; // Componentes swing
import java.awt.*; // Importa o GridLayout
import java.awt.event.ItemEvent;

public class exercicio_7 {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Exercício 1"); // Janela principal
        frame.setSize(350,200);  // Tamanho da janela
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Botão de fechar
        frame.setLocationRelativeTo(null); // Centraliza a janela

        JPanel panel = new JPanel();

        JComboBox<String> comboBox = new JComboBox<>();
		comboBox.addItem("Argentina");
		comboBox.addItem("Brasil");
		comboBox.addItem("Chile");


    comboBox.addItemListener(e -> {
        if(e.getStateChange() == ItemEvent.SELECTED){
			String itemSelecionado = (String) e.getItem();
			System.out.println("Foi selecinado "+itemSelecionado);
        }
    });


        frame.add(comboBox);
        frame.add(panel);


        frame.setVisible(true);
    }
}
