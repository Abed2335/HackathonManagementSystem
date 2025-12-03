package view;

import controller.HackathonController;
import model.Team;
import javax.swing.*;
import java.awt.*;

public class EditPanel extends JPanel {
    private HackathonController controller;
    private JTextField teamIdField;
    private JTextField[] scoreFields;
    private JLabel overallScoreLabel;
    private JLabel teamInfoLabel;
    private Team currentTeam;
    private JButton updateButton;
    private JButton removeButton;
    
    public EditPanel(HackathonController controller) {
        this.controller = controller;
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        initComponents();
    }
    
    private void initComponents() {
        // Top panel - Team selection
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topPanel.add(new JLabel("Enter Team ID:"));
        teamIdField = new JTextField(10);
        topPanel.add(teamIdField);
        
        JButton loadButton = new JButton("Load Team");
        loadButton.addActionListener(e -> loadTeam());
        topPanel.add(loadButton);
        
        add(topPanel, BorderLayout.NORTH);
        
        // Center panel - Score editing
        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.setBorder(BorderFactory.createTitledBorder("Edit Team Scores"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;
        
        // Team info label
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        teamInfoLabel = new JLabel("No team loaded");
        teamInfoLabel.setFont(new Font("Arial", Font.BOLD, 14));
        centerPanel.add(teamInfoLabel, gbc);
        
        gbc.gridy++;
        centerPanel.add(Box.createVerticalStrut(10), gbc);
        
        // Score fields
        scoreFields = new JTextField[5];
        gbc.gridwidth = 1;
        
        for (int i = 0; i < scoreFields.length; i++) {
            gbc.gridy++;
            gbc.gridx = 0;
            centerPanel.add(new JLabel("Score " + (i + 1) + " (0-5):"), gbc);
            
            gbc.gridx = 1;
            scoreFields[i] = new JTextField(5);
            scoreFields[i].setEnabled(false);
            centerPanel.add(scoreFields[i], gbc);
        }
        
        // Overall score display
        gbc.gridy++;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        centerPanel.add(Box.createVerticalStrut(15), gbc);
        
        gbc.gridy++;
        overallScoreLabel = new JLabel("Overall Score: N/A");
        overallScoreLabel.setFont(new Font("Arial", Font.BOLD, 16));
        overallScoreLabel.setForeground(new Color(0, 100, 0));
        centerPanel.add(overallScoreLabel, gbc);
        
        add(centerPanel, BorderLayout.CENTER);
        
        // Bottom panel - Action buttons
        JPanel bottomPanel = new JPanel(new FlowLayout());
        
        JButton calculateButton = new JButton("Calculate Score");
        calculateButton.addActionListener(e -> calculateScore());
        bottomPanel.add(calculateButton);
        
        updateButton = new JButton("Update Team");
        updateButton.setEnabled(false);
        updateButton.addActionListener(e -> updateTeam());
        bottomPanel.add(updateButton);
        
        removeButton = new JButton("Remove Team");
        removeButton.setEnabled(false);
        removeButton.setForeground(Color.RED);
        removeButton.addActionListener(e -> removeTeam());
        bottomPanel.add(removeButton);
        
        JButton clearButton = new JButton("Clear");
        clearButton.addActionListener(e -> clearFields());
        bottomPanel.add(clearButton);
        
        add(bottomPanel, BorderLayout.SOUTH);
    }
    
    private void loadTeam() {
        String input = teamIdField.getText().trim();
        
        if (input.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a Team ID");
            return;
        }
        
        try {
            int teamNumber = Integer.parseInt(input);
            Team team = controller.findTeam(teamNumber);
            
            if (team != null) {
                currentTeam = team;
                displayTeamForEditing(team);
            } else {
                JOptionPane.showMessageDialog(this, 
                    "Team with ID " + teamNumber + " not found.",
                    "Not Found", JOptionPane.WARNING_MESSAGE);
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, 
                "Please enter a valid numeric Team ID",
                "Invalid Input", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void displayTeamForEditing(Team team) {
        teamInfoLabel.setText(team.getTeamName() + " - " + team.getCategory());
        
        int[] scores = team.getScoreArray();
        for (int i = 0; i < scoreFields.length; i++) {
            if (i < scores.length) {
                scoreFields[i].setText(String.valueOf(scores[i]));
                scoreFields[i].setEnabled(true);
            } else {
                scoreFields[i].setText("");
                scoreFields[i].setEnabled(false);
            }
        }
        
        overallScoreLabel.setText(String.format("Overall Score: %.2f", team.getOverallScore()));
        updateButton.setEnabled(true);
        removeButton.setEnabled(true);
    }
    
    private void calculateScore() {
        if (currentTeam == null) {
            JOptionPane.showMessageDialog(this, "Please load a team first");
            return;
        }
        
        try {
            int[] newScores = new int[currentTeam.getScoreArray().length];
            
            for (int i = 0; i < newScores.length; i++) {
                String text = scoreFields[i].getText().trim();
                int score = Integer.parseInt(text);
                
                if (score < 0 || score > 5) {
                    JOptionPane.showMessageDialog(this, 
                        "Score " + (i + 1) + " must be between 0 and 5",
                        "Invalid Score", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                newScores[i] = score;
            }
            
            // Temporarily update to calculate new score
            int[] oldScores = currentTeam.getScoreArray().clone();
            currentTeam.setScoreArray(newScores);
            double newOverallScore = currentTeam.getOverallScore();
            currentTeam.setScoreArray(oldScores); // Restore old scores
            
            overallScoreLabel.setText(String.format("Overall Score: %.2f (Preview)", newOverallScore));
            
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, 
                "Please enter valid numbers for all scores",
                "Invalid Input", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void updateTeam() {
        if (currentTeam == null) {
            return;
        }
        
        try {
            int[] newScores = new int[currentTeam.getScoreArray().length];
            
            for (int i = 0; i < newScores.length; i++) {
                String text = scoreFields[i].getText().trim();
                int score = Integer.parseInt(text);
                
                if (score < 0 || score > 5) {
                    JOptionPane.showMessageDialog(this, 
                        "Score " + (i + 1) + " must be between 0 and 5",
                        "Invalid Score", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                newScores[i] = score;
            }
            
            if (controller.updateTeamScores(currentTeam.getTeamNumber(), newScores)) {
                overallScoreLabel.setText(String.format("Overall Score: %.2f", 
                                         currentTeam.getOverallScore()));
                JOptionPane.showMessageDialog(this, "Team updated successfully!");
            }
            
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, 
                "Please enter valid numbers for all scores",
                "Invalid Input", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void removeTeam() {
        if (currentTeam == null) {
            return;
        }
        
        int confirm = JOptionPane.showConfirmDialog(this,
            "Are you sure you want to remove team " + currentTeam.getTeamName() + "?",
            "Confirm Removal",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE);
        
        if (confirm == JOptionPane.YES_OPTION) {
            if (controller.removeTeam(currentTeam.getTeamNumber())) {
                JOptionPane.showMessageDialog(this, "Team removed successfully!");
                clearFields();
            }
        }
    }
    
    private void clearFields() {
        teamIdField.setText("");
        teamInfoLabel.setText("No team loaded");
        overallScoreLabel.setText("Overall Score: N/A");
        
        for (JTextField field : scoreFields) {
            field.setText("");
            field.setEnabled(false);
        }
        
        currentTeam = null;
        updateButton.setEnabled(false);
        removeButton.setEnabled(false);
    }
    
    public void refreshDisplay() {
        clearFields();
    }
}
