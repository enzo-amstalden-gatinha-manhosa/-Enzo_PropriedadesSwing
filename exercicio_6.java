import javax.swing.*; // Componentes swing
import java.awt.*; // Importa o GridLayout

public class exercicio_6 {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Exercício 1"); // Janela principal
        frame.setSize(350,200);  // Tamanho da janela
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Botão de fechar
        frame.setLocationRelativeTo(null); // Centraliza a janela

        JPanel painelEsquerdo = new JPanel();
        painelEsquerdo.setBackground(Color.RED);
        painelEsquerdo.add(new JLabel("Painel Esquerdo"));

        JPanel painelDireito = new JPanel();
        painelDireito.setBackground(Color.BLUE);
        painelDireito.add(new JLabel("Painel Direito"));

        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, painelEsquerdo, painelDireito);

        splitPane.setDividerSize(5);

        frame.add(splitPane);
        
        frame.setVisible(true);


        splitPane.setDividerLocation(0.5);
        
    }

}

// O método setDividerLocation vai divir a tela na porcentagem pedida de acordo com o setVisible