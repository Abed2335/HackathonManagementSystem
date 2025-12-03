package view;

import controller.HackathonController;
import model.Team;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class ViewPanel extends JPanel {
    private HackathonController controller;
    private JTable teamTable;
    private DefaultTableModel tableModel;
    private JTextField searchField;
    private JComboBox<String> sortComboBox;
    private JComboBox<String> categoryFilterBox;
    private JTextArea detailsArea;
    
    public ViewPanel(HackathonController controller) {
        this.controller = controller;
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        initComponents();
        loadTeamData();
    }
    
    private void initComponents() {
        // Top panel with search and filters
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        
        topPanel.add(new JLabel("Search by Team ID:"));
        searchField = new JTextField(10);
        topPanel.add(searchField);
        
        JButton searchButton = new JButton("Search");
        searchButton.addActionListener(e -> searchTeam());
        topPanel.add(searchButton);
        
        topPanel.add(Box.createHorizontalStrut(20));
        
        topPanel.add(new JLabel("Sort by:"));
        sortComboBox = new JComboBox<>(new String[]{
            "Default", "Score (Highest)", "Score (Lowest)", "Name"
        });
        sortComboBox.addActionListener(e -> applySorting());
        topPanel.add(sortComboBox);
        
        topPanel.add(Box.createHorizontalStrut(20));
        
        topPanel.add(new JLabel("Filter by Category:"));
        categoryFilterBox = new JComboBox<>(new String[]{
            "All Categories", "Web Development", "Artificial Intelligence", 
            "Cybersecurity", "Mobile Applications"
        });
        categoryFilterBox.addActionListener(e -> applyFilter());
        topPanel.add(categoryFilterBox);
        
        add(topPanel, BorderLayout.NORTH);
        
        // Center panel with table
        String[] columns = {"Team ID", "Team Name", "University", "Category", "Overall Score"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        teamTable = new JTable(tableModel);
        teamTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                showTeamDetails();
            }
        });
        
        JScrollPane scrollPane = new JScrollPane(teamTable);
        add(scrollPane, BorderLayout.CENTER);
        
        // Bottom panel with details
        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.setBorder(BorderFactory.createTitledBorder("Team Details"));
        
        detailsArea = new JTextArea(5, 50);
        detailsArea.setEditable(false);
        detailsArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane detailsScroll = new JScrollPane(detailsArea);
        bottomPanel.add(detailsScroll, BorderLayout.CENTER);
        
        add(bottomPanel, BorderLayout.SOUTH);
    }
    
    private void loadTeamData() {
        tableModel.setRowCount(0);
        ArrayList<Team> teams = controller.getAllTeams();
        
        for (Team team : teams) {
            Object[] row = {
                team.getTeamNumber(),
                team.getTeamName(),
                team.getUniversityName(),
                team.getCategory(),
                String.format("%.2f", team.getOverallScore())
            };
            tableModel.addRow(row);
        }
    }
    
    private void searchTeam() {
        String input = searchField.getText().trim();
        
        if (input.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a Team ID");
            return;
        }
        
        try {
            int teamNumber = Integer.parseInt(input);
            Team team = controller.findTeam(teamNumber);
            
            if (team != null) {
                detailsArea.setText(team.getFullDetails());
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
    
    private void applySorting() {
        String selected = (String) sortComboBox.getSelectedItem();
        ArrayList<Team> teams;
        
        switch (selected) {
            case "Score (Highest)":
                teams = controller.getSortedTeams("score_desc");
                break;
            case "Score (Lowest)":
                teams = controller.getSortedTeams("score_asc");
                break;
            case "Name":
                teams = controller.getSortedTeams("name");
                break;
            default:
                teams = controller.getAllTeams();
        }
        
        displayTeams(teams);
    }
    
    private void applyFilter() {
        String selected = (String) categoryFilterBox.getSelectedItem();
        ArrayList<Team> teams;
        
        if (selected.equals("All Categories")) {
            teams = controller.getAllTeams();
        } else {
            teams = controller.filterTeamsByCategory(selected);
        }
        
        displayTeams(teams);
    }
    
    private void displayTeams(ArrayList<Team> teams) {
        tableModel.setRowCount(0);
        
        for (Team team : teams) {
            Object[] row = {
                team.getTeamNumber(),
                team.getTeamName(),
                team.getUniversityName(),
                team.getCategory(),
                String.format("%.2f", team.getOverallScore())
            };
            tableModel.addRow(row);
        }
    }
    
    private void showTeamDetails() {
        int selectedRow = teamTable.getSelectedRow();
        if (selectedRow >= 0) {
            int teamNumber = (Integer) tableModel.getValueAt(selectedRow, 0);
            Team team = controller.findTeam(teamNumber);
            
            if (team != null) {
                detailsArea.setText(team.getFullDetails());
            }
        }
    }
    
    public void refreshDisplay() {
        loadTeamData();
        detailsArea.setText("");
    }
}
