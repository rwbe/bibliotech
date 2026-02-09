package main;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

import views.TelaPrincipal;

/**
 * Classe principal para executar o sistema
 * ETAPA 4: Interfaces Swing COM integração com banco de dados
 * @author Ricardo Willian
 */
public class Main {
    public static void main(String[] args) {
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
                System.out.println("Sistema de Gestao de Biblioteca - ETAPA 4");
                System.out.println("Interfaces Swing com banco de dados MySQL");
                System.out.println("===========================================");
                new TelaPrincipal().setVisible(true);
            }
        });
    }
}
