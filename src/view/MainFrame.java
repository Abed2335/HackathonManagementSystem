package view;

import controller.HackathonController;
import javax.swing.*;
import java.awt.*;
import java.io.IOException;

public class MainFrame extends JFrame {
    private HackathonController controller;
    private JTabbedPane tabbedPane;
    private ViewPanel viewPanel;
    private EditPanel editPanel;
    private ReportPanel reportPanel;
    
    public MainFrame(HackathonController controller) {
        this.controller = controller;
        
        setTitle("National Hackathon Management System");
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setLocationRelativeTo(null);
        
        initComponents();
        
        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent e) {
                closeApplication();
            }
        });
    }
    
    private void initComponents() {
        tabbedPane = new JTabbedPane();
        
        viewPanel = new ViewPanel(controller);
        editPanel = new EditPanel(controller);
        reportPanel = new ReportPanel(controller);
        
        tabbedPane.addTab("View/Search Teams", viewPanel);
        tabbedPane.addTab("Edit Team Scores", editPanel);
        tabbedPane.addTab("Reports & Statistics", reportPanel);
        
        add(tabbedPane, BorderLayout.CENTER);
        
        JPanel bottomPanel = new JPanel();
        JButton closeButton = new JButton("Save Report & Close");
        closeButton.addActionListener(e -> closeApplication());
        bottomPanel.add(closeButton);
        
        add(bottomPanel, BorderLayout.SOUTH);
    }
    
    private void closeApplication() {
        int confirm = JOptionPane.showConfirmDialog(
            this,
            "Do you want to save the report before closing?",
            "Confirm Exit",
            JOptionPane.YES_NO_CANCEL_OPTION
        );
        
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                controller.saveReportToFile("output/FinalReport.txt");
                JOptionPane.showMessageDialog(this, 
                    "Report saved successfully to output/FinalReport.txt");
                System.exit(0);
            } catch (IOException e) {
                JOptionPane.showMessageDialog(this, 
                    "Error saving report: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
            }
        } else if (confirm == JOptionPane.NO_OPTION) {
            System.exit(0);
        }
    }
    
    public void refreshAllPanels() {
        viewPanel.refreshDisplay();
        editPanel.refreshDisplay();
        reportPanel.refreshDisplay();
    }
}
