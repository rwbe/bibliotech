package main;

import views.TelaPrincipal;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

/**
 * Classe principal para executar o sistema
 * ETAPA 3: Interfaces Swing SEM banco de dados
 * @author Ricardo Willian
 */
public class Main {
    public static void main(String[] args) {
        // Define o look and feel do sistema
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            System.err.println("Erro ao definir look and feel: " + e.getMessage());
        }
        
        // Inicia a aplicação na thread de eventos do Swing
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                System.out.println("===========================================");
                System.out.println("Sistema de Gestao de Biblioteca - ETAPA 3");
                System.out.println("Interfaces Swing (SEM banco de dados)");
                System.out.println("===========================================");
                new TelaPrincipal().setVisible(true);
            }
        });
    }
}
