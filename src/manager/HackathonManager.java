package manager;

import controller.HackathonController;
import view.MainFrame;
import javax.swing.*;
import java.io.IOException;

public class HackathonManager {
    
    public static void main(String[] args) {
        // Set look and feel to system default
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            System.err.println("Could not set look and feel: " + e.getMessage());
        }
        
        // Run GUI on Event Dispatch Thread
        SwingUtilities.invokeLater(() -> {
            try {
                HackathonController controller = new HackathonController();
                
                // Load teams from CSV file
                try {
                    controller.loadTeamsFromFile("data/HackathonTeams.csv");
                    System.out.println("Teams loaded successfully!");
                    System.out.println("Total teams: " + controller.getTeamCount());
                } catch (IOException e) {
                    JOptionPane.showMessageDialog(null,
                        "Error loading teams from file: " + e.getMessage() +
                        "\n\nPlease ensure data/HackathonTeams.csv exists.",
                        "File Error",
                        JOptionPane.ERROR_MESSAGE);
                    System.exit(1);
                }
                
                // Create and show GUI
                MainFrame mainFrame = new MainFrame(controller);
                mainFrame.setVisible(true);
                
                System.out.println("Hackathon Management System started successfully!");
                System.out.println("GUI is now running...");
                
            } catch (Exception e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(null,
                    "Error starting application: " + e.getMessage(),
                    "Application Error",
                    JOptionPane.ERROR_MESSAGE);
                System.exit(1);
            }
        });
    }
}
