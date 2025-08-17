import javax.swing.*; // Componentes swing
import java.awt.*; // Importa o GridLayout


public class exercicio_2 {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Exercício 2"); // Janela principal
        frame.setSize(350,200);  // Tamanho da janela
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Botão de fechar
        frame.setLocationRelativeTo(null); // Centraliza a janela

        // Abas
        JTabbedPane abas = new JTabbedPane();


        // Configurações
        JLabel labelConfig = new JLabel("Bem-vindo às Configurações");
        JPanel panelConfig = new JPanel();
        panelConfig.add(labelConfig);
        abas.addTab("Configurações", panelConfig); // Faz o painel como aba
    

        //  Perfil
        JPanel panelPerfil = new JPanel();
        panelPerfil.setBackground(Color.BLUE);
        JTextField campoPerfil = new JTextField("Digite o nome", 20);
        campoPerfil.addFocusListener(new java.awt.event.FocusAdapter() { // Place holder
            public void focusGained(java.awt.event.FocusEvent e) { // Quando é clicado
                if (campoPerfil.getText().equals("Digite o nome")) {
                    campoPerfil.setText(""); // Apaga o texto
                }
            }
        });
        panelPerfil.add(campoPerfil);
        abas.addTab("Perfil", panelPerfil);


        // Ajuda
        JTextArea areaAjuda = new JTextArea("Digite suas dúvidas aqui", 4 , 30);
        areaAjuda.addFocusListener(new java.awt.event.FocusAdapter() {
        public void focusGained(java.awt.event.FocusEvent e) {
            if (areaAjuda.getText().equals("Digite suas dúvidas aqui")) {
                areaAjuda.setText("");
            }
        }
    });
        JScrollPane scroolAjuda = new JScrollPane(areaAjuda); // Barra de rolagem
        abas.addTab("Ajuda", scroolAjuda);

        frame.add(abas);
        frame.setVisible(true);
    }
}
