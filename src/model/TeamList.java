package model;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class TeamList {
    private ArrayList<Team> teams;
    
    public TeamList() {
        teams = new ArrayList<>();
    }
    
    public void addTeam(Team team) {
        teams.add(team);
    }
    
    public ArrayList<Team> getTeams() {
        return teams;
    }
    
    public Team findTeamByNumber(int teamNumber) {
        for (Team team : teams) {
            if (team.getTeamNumber() == teamNumber) {
                return team;
            }
        }
        return null;
    }
    
    public boolean removeTeam(int teamNumber) {
        Team team = findTeamByNumber(teamNumber);
        if (team != null) {
            teams.remove(team);
            return true;
        }
        return false;
    }
    
    public String getTableOfTeams() {
        StringBuilder sb = new StringBuilder();
        sb.append("==================== ALL TEAMS ====================\n\n");
        
        for (Team team : teams) {
            sb.append(team.getFullDetails()).append("\n\n");
        }
        
        return sb.toString();
    }
    
    public Team getHighestScoringTeam() {
        if (teams.isEmpty()) {
            return null;
        }
        
        Team highest = teams.get(0);
        for (Team team : teams) {
            if (team.getOverallScore() > highest.getOverallScore()) {
                highest = team;
            }
        }
        return highest;
    }
    
    public double getAverageOverallScore() {
        if (teams.isEmpty()) {
            return 0.0;
        }
        
        double sum = 0;
        for (Team team : teams) {
            sum += team.getOverallScore();
        }
        return sum / teams.size();
    }
    
    public double getMinOverallScore() {
        if (teams.isEmpty()) {
            return 0.0;
        }
        
        double min = teams.get(0).getOverallScore();
        for (Team team : teams) {
            if (team.getOverallScore() < min) {
                min = team.getOverallScore();
            }
        }
        return min;
    }
    
    public double getMaxOverallScore() {
        if (teams.isEmpty()) {
            return 0.0;
        }
        
        double max = teams.get(0).getOverallScore();
        for (Team team : teams) {
            if (team.getOverallScore() > max) {
                max = team.getOverallScore();
            }
        }
        return max;
    }
    
    public int getTotalTeams() {
        return teams.size();
    }
    
    public Map<Integer, Integer> getScoreFrequency() {
        Map<Integer, Integer> frequency = new HashMap<>();
        
        // Initialize frequency map for scores 0-5
        for (int i = 0; i <= 5; i++) {
            frequency.put(i, 0);
        }
        
        // Count frequency of each score
        for (Team team : teams) {
            int[] scores = team.getScoreArray();
            for (int score : scores) {
                frequency.put(score, frequency.get(score) + 1);
            }
        }
        
        return frequency;
    }
    
    public Map<String, Integer> getCategoryDistribution() {
        Map<String, Integer> distribution = new HashMap<>();
        
        for (Team team : teams) {
            String category = team.getCategory();
            distribution.put(category, distribution.getOrDefault(category, 0) + 1);
        }
        
        return distribution;
    }
    
    public ArrayList<Team> getTeamsByCategory(String category) {
        ArrayList<Team> filtered = new ArrayList<>();
        for (Team team : teams) {
            if (team.getCategory().equalsIgnoreCase(category)) {
                filtered.add(team);
            }
        }
        return filtered;
    }
    
    public ArrayList<Team> sortTeamsByScore(boolean ascending) {
        ArrayList<Team> sorted = new ArrayList<>(teams);
        
        sorted.sort((t1, t2) -> {
            double diff = t1.getOverallScore() - t2.getOverallScore();
            if (ascending) {
                return Double.compare(diff, 0);
            } else {
                return Double.compare(0, diff);
            }
        });
        
        return sorted;
    }
    
    public ArrayList<Team> sortTeamsByName() {
        ArrayList<Team> sorted = new ArrayList<>(teams);
        sorted.sort((t1, t2) -> t1.getTeamName().compareToIgnoreCase(t2.getTeamName()));
        return sorted;
    }
}
