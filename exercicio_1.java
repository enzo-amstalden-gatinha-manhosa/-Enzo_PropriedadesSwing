import javax.swing.*; // Componentes swing
import java.awt.event.ActionEvent;
import java.awt.*; // Importa o GridLayout
import java.awt.event.ActionListener;

public class exercicio_1 {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Exercício 1"); // Janela principal
        frame.setSize(350,200);  // Tamanho da janela
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Botão de fechar
        frame.setLocationRelativeTo(null); // Centraliza a janela
        
        JPanel panel = new JPanel();
        panel.setBackground(Color.GREEN); // Cor do painel
        panel.setBorder(BorderFactory.createTitledBorder("Painel de Controle")); // Borda com o título do painel

        JButton botao = new JButton("Clique Aqui"); // Texto no botão
        botao.setBackground(Color.YELLOW); // Cor de fundo amarela
        botao.setPreferredSize(new Dimension(120, 40)); // Tamanho do botão

        botao.addActionListener(new ActionListener() {
             public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(frame,
                            "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣀⣠⣤⣾⡶⣶⣤⣷⣶⣤⣄⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀\r\n" + //
                                                                "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣠⣴⣾⣿⣿⣿⣿⣯⣓⣿⣿⣿⣧⣿⣸⣿⡟⠶⢢⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀\r\n" + //
                                                                "⠀⠀⠀⠀⠀⠀⠀⠀⢀⣠⣾⣿⣿⣿⣟⠙⣿⣿⣿⣿⣿⣿⣿⠿⣿⣿⣟⣿⣿⣾⣿⣿⣤⡀⠀⠀⠀⠀⠀⠀⠀⠀\r\n" + //
                                                                "⠀⠀⠀⠀⠀⠀⣠⣶⣿⣿⣿⣿⣿⣿⣿⡷⣾⣷⣿⣿⣻⣿⣿⡞⣿⣽⣷⣿⡟⣿⣿⣯⣹⣿⣤⠀⠀⠀⠀⠀⠀⠀\r\n" + //
                                                                "⠀⠀⠀⠀⠀⣾⣿⣿⣿⠿⠛⠛⠉⠙⠛⠛⠞⠿⠟⢿⣿⠿⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣮⣥⣇⠀⠀⠀⠀⠀⠀\r\n" + //
                                                                "⠀⠀⠀⢀⣼⣿⣿⡟⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠉⠙⠿⣿⣿⡹⣿⠿⣿⣧⠀⠀⠀⠀⠀\r\n" + //
                                                                "⠀⠀⢠⣾⣿⣿⠋⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠙⢟⣻⣿⣶⣾⣿⣳⠀⠀⠀⠀\r\n" + //
                                                                "⠀⠀⣼⣿⣿⡷⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣿⡿⣿⣿⡆⠀⠀⠀\r\n" + //
                                                                "⠀⠀⣿⣿⣿⣇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⣿⣿⣿⣿⣿⠀⠀⠀\r\n" + //
                                                                "⠀⠀⣿⣿⡟⠀⠀⣠⣀⣀⣀⣀⣀⣀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣀⣀⣀⣀⣠⣤⣀⠀⠀⠹⣿⣿⣿⣿⣿⣿⡇⠀⠀\r\n" + //
                                                                "⠀⠀⢹⡟⠀⢀⠞⠋⠉⠉⢉⣛⣿⣿⣿⣦⠀⠀⠀⠀⠀⣰⣿⣿⡿⠟⠛⠛⠙⠻⢧⠀⠀⠘⢿⣿⣿⣿⣿⡄⠀⠀\r\n" + //
                                                                "⠀⠀⢸⣇⠀⠈⠀⢠⣴⡿⣿⣿⡿⢿⣿⠇⠀⠀⠀⠀⣰⣿⣿⡿⣿⣷⣶⢶⣦⣀⢀⣷⠀⠀⠀⣿⣿⣿⣿⠀⠀⠀\r\n" + //
                                                                "⢠⠤⣼⣿⠀⠀⠐⠛⠋⠀⠈⠉⠁⠀⠀⠀⠀⠀⠀⢰⡟⠁⠉⠁⠈⠛⠁⠈⠿⣿⠛⢛⡀⠀⠀⣿⣿⣿⣿⣀⠀⠀\r\n" + //
                                                                "⣿⡷⠄⢻⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⡇⠀⠀⠀⠀⠂⠒⠒⠂⠀⠀⠀⠃⠀⠀⣿⣿⠟⢉⣴⣿⡆\r\n" + //
                                                                "⡇⠁⠀⣸⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠙⡄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢘⣧⡴⠁⠸⣿⡇\r\n" + //
                                                                "⢻⠀⠀⢹⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣀⡀⠀⢀⣀⠀⠈⡆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⡽⠈⠃⠀⠀⣀⡇\r\n" + //
                                                                "⠘⡄⠀⢸⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠚⠛⠛⠿⢿⠛⠻⠿⠟⠀⠀⠀⠀⠀⠀⠀⠀⣠⡞⠀⢸⠃⠀⠀⠀⢀⡟⠀\r\n" + //
                                                                "⠀⠱⡀⠘⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⡴⣵⠁⠀⢈⡞⠂⢀⡼⠋⠀⠀\r\n" + //
                                                                "⠀⠀⠈⠙⡇⠀⠀⠀⠀⠀⠀⠀⠀⢀⣀⣤⣤⣤⣤⣤⣤⣀⡀⠀⢀⣄⠀⠀⢀⡼⠛⠁⠀⠀⣸⢲⠚⠁⠀⠀⠀⠀\r\n" + //
                                                                "⠀⠀⠀⠀⡇⠀⠀⠀⡄⠀⠀⠠⠾⠿⣏⣁⣀⣈⣀⣈⣉⣍⣿⣿⡿⠅⠀⢀⡾⠁⠀⠀⡀⠀⠀⢸⠀⠀⠀⠀⠀⠀\r\n" + //
                                                                "⠀⠀⠀⠀⡇⠀⠀⠀⠸⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣼⠃⠀⠀⠀⡇⠀⠀⢿⠀⠀⠀⠀⠀⠀\r\n" + //
                                                                "⠀⠀⠀⠀⠹⡀⠀⠀⠀⢣⠀⠀⠀⠀⠀⠀⠐⠒⠂⠀⠀⠀⠀⠀⠀⠀⣼⠇⠀⠀⠀⢰⡇⠀⠄⢸⠀⠀⠀⠀⠀⠀\r\n" + //
                                                                "⠀⠀⠀⠀⠀⠳⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣼⠏⠀⠀⠀⢠⡿⠀⢸⠀⢸⣄⠀⠀⠀⠀⠀\r\n" + //
                                                                "⠀⠀⠀⠀⠀⠀⣸⠦⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⡸⠋⠀⠀⠀⣠⣿⡥⠂⠈⠀⠘⣷⣵⣄⠀⠀⠀\r\n" + //
                                                                "⠀⠀⠀⢀⠤⣾⣿⡆⠈⢶⣄⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⠀⣀⣤⣶⣿⠟⠋⠀⠀⠀⠀⠀⣿⣿⡿⢦⠀⠀",
                            "SIUUUUUUUUUUUUU",
                            JOptionPane.INFORMATION_MESSAGE);
             }
        });
        panel.add(botao); // Adicionando o bptão ao painel
        frame.add(panel); // Adicionando o painel ao frame
        frame.setVisible(true); // Exibe a janela
    }
}