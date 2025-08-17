import javax.swing.*; // Componentes swing
import java.awt.*; // Importa o GridLayout

public class exercicio_3 {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Exercício 3"); // Janela principal
        frame.setSize(400,300);  // Tamanho da janela
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Botão de fechar
        frame.setLocationRelativeTo(null); // Centraliza a janela

        JTextArea textArea = new JTextArea(10, 30);
        textArea.setText("O Naruto pode ser um pouco duro as vezes,\n" 
        + "talvez você não saiba disso, mas o Naruto também cresceu sem pai.\n"
        + "Na verdade ele nunca conheceu nenhum de seus pais, e nunca teve nenhum amigo em nossa aldeia.\n"
        + "Mesmo assim eu nunca vi ele chorar, ficar zangado ou se dar por vencido,\n"
        + "ele está sempre disposto a melhorar, ele quer ser respeitado,\n"
        + "é o sonho dele e o Naruto daria a vida por isso sem hesitar.\n" 
        + "Meu palpite é que ele se cansou de chorar e decidiu fazer alguma coisa a respeito!\n");
        textArea.setBackground(Color.LIGHT_GRAY);
        textArea.setFont(new Font("Arial", Font.PLAIN, 12));

        JScrollPane scrollpane = new JScrollPane(textArea);

        frame.add(scrollpane);
        frame.setVisible(true);
    }
}

// O scrollpane é necessário nesse caso, pois ele que adiciona a barra de rolagem a página,
// sem ela o usuário não consiguiria ler o texto por completo