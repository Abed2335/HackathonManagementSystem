package controller;

import model.*;
import util.FileHandler;
import java.io.IOException;
import java.util.ArrayList;

public class HackathonController {
    private TeamList teamList;
    
    public HackathonController() {
        this.teamList = new TeamList();
    }
    
    public void loadTeamsFromFile(String filename) throws IOException {
        this.teamList = FileHandler.readTeamsFromCSV(filename);
    }
    
    public void saveReportToFile(String filename) throws IOException {
        FileHandler.writeReport(teamList, filename);
    }
    
    public ArrayList<Team> getAllTeams() {
        return teamList.getTeams();
    }
    
    public Team findTeam(int teamNumber) {
        return teamList.findTeamByNumber(teamNumber);
    }
    
    public boolean updateTeamScores(int teamNumber, int[] newScores) {
        Team team = teamList.findTeamByNumber(teamNumber);
        if (team != null) {
            team.setScoreArray(newScores);
            return true;
        }
        return false;
    }
    
    public boolean removeTeam(int teamNumber) {
        return teamList.removeTeam(teamNumber);
    }
    
    public ArrayList<Team> getSortedTeams(String sortBy) {
        switch (sortBy.toLowerCase()) {
            case "score_asc":
                return teamList.sortTeamsByScore(true);
            case "score_desc":
                return teamList.sortTeamsByScore(false);
            case "name":
                return teamList.sortTeamsByName();
            default:
                return teamList.getTeams();
        }
    }
    
    public ArrayList<Team> filterTeamsByCategory(String category) {
        return teamList.getTeamsByCategory(category);
    }
    
    public String getStatisticsSummary() {
        StringBuilder sb = new StringBuilder();
        sb.append("Total Teams: ").append(teamList.getTotalTeams()).append("\n");
        sb.append(String.format("Average Score: %.2f\n", teamList.getAverageOverallScore()));
        sb.append(String.format("Highest Score: %.2f\n", teamList.getMaxOverallScore()));
        sb.append(String.format("Lowest Score: %.2f\n", teamList.getMinOverallScore()));
        return sb.toString();
    }
    
    public Team getTopTeam() {
        return teamList.getHighestScoringTeam();
    }
    
    public int getTeamCount() {
        return teamList.getTotalTeams();
    }
}
