package view;

import controller.HackathonController;
import model.Team;
import javax.swing.*;
import java.awt.*;

public class ReportPanel extends JPanel {
    private HackathonController controller;
    private JTextArea reportArea;
    
    public ReportPanel(HackathonController controller) {
        this.controller = controller;
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        initComponents();
        generateReport();
    }
    
    private void initComponents() {
        // Top panel with buttons
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        
        JButton refreshButton = new JButton("Refresh Report");
        refreshButton.addActionListener(e -> generateReport());
        topPanel.add(refreshButton);
        
        JButton topTeamButton = new JButton("Show Top Team");
        topTeamButton.addActionListener(e -> showTopTeam());
        topPanel.add(topTeamButton);
        
        JButton statsButton = new JButton("Show Statistics");
        statsButton.addActionListener(e -> showStatistics());
        topPanel.add(statsButton);
        
        add(topPanel, BorderLayout.NORTH);
        
        // Center panel with report
        reportArea = new JTextArea();
        reportArea.setEditable(false);
        reportArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        
        JScrollPane scrollPane = new JScrollPane(reportArea);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Competition Report"));
        add(scrollPane, BorderLayout.CENTER);
    }
    
    private void generateReport() {
        StringBuilder report = new StringBuilder();
        
        report.append("═══════════════════════════════════════════════════════\n");
        report.append("        NATIONAL HACKATHON - COMPETITION REPORT         \n");
        report.append("═══════════════════════════════════════════════════════\n\n");
        
        report.append("SUMMARY STATISTICS\n");
        report.append("───────────────────────────────────────────────────────\n");
        report.append(controller.getStatisticsSummary());
        report.append("\n");
        
        report.append("TOP PERFORMER\n");
        report.append("───────────────────────────────────────────────────────\n");
        Team topTeam = controller.getTopTeam();
        if (topTeam != null) {
            report.append(topTeam.getFullDetails()).append("\n");
        } else {
            report.append("No teams found.\n");
        }
        report.append("\n");
        
        report.append("ALL TEAMS (Sorted by Team ID)\n");
        report.append("───────────────────────────────────────────────────────\n");
        
        for (Team team : controller.getAllTeams()) {
            report.append(team.getShortDetails()).append("\n");
        }
        
        report.append("\n═══════════════════════════════════════════════════════\n");
        report.append("                    END OF REPORT                      \n");
        report.append("═══════════════════════════════════════════════════════\n");
        
        reportArea.setText(report.toString());
        reportArea.setCaretPosition(0);
    }
    
    private void showTopTeam() {
        Team topTeam = controller.getTopTeam();
        
        if (topTeam != null) {
            String message = "🏆 TOP PERFORMER 🏆\n\n" + topTeam.getFullDetails();
            JOptionPane.showMessageDialog(this, message, 
                "Top Scoring Team", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this, "No teams found.");
        }
    }
    
    private void showStatistics() {
        String stats = "📊 COMPETITION STATISTICS 📊\n\n" + 
                      controller.getStatisticsSummary();
        JOptionPane.showMessageDialog(this, stats, 
            "Statistics Summary", JOptionPane.INFORMATION_MESSAGE);
    }
    
    public void refreshDisplay() {
        generateReport();
    }
}
