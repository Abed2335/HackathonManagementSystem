package util;

import model.*;
import java.io.*;
import java.util.Map;

public class FileHandler {
    
    public static TeamList readTeamsFromCSV(String filename) throws IOException {
        TeamList teamList = new TeamList();
        BufferedReader reader = null;
        
        try {
            reader = new BufferedReader(new FileReader(filename));
            String line;
            
            // Skip header line if it exists
            line = reader.readLine();
            if (line != null && !line.matches("^\\d+.*")) {
                // This was a header, continue to next line
            } else {
                // This was data, process it
                processLine(line, teamList);
            }
            
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }
                processLine(line, teamList);
            }
            
        } catch (FileNotFoundException e) {
            throw new IOException("File not found: " + filename, e);
        } catch (IOException e) {
            throw new IOException("Error reading file: " + filename, e);
        } finally {
            if (reader != null) {
                try {
                    reader.close();
                } catch (IOException e) {
                    System.err.println("Error closing file: " + e.getMessage());
                }
            }
        }
        
        return teamList;
    }
    
    private static void processLine(String line, TeamList teamList) {
        try {
            String[] parts = line.split(",");
            
            if (parts.length < 7) {
                System.err.println("Invalid line format (too few fields): " + line);
                return;
            }
            
            int teamNumber = Integer.parseInt(parts[0].trim());
            String teamName = parts[1].trim();
            String university = parts[2].trim();
            String category = parts[3].trim();
            String state = parts[4].trim();
            
            // Parse scores
            int numScores = parts.length - 5;
            int[] scores = new int[numScores];
            
            for (int i = 0; i < numScores; i++) {
                scores[i] = Integer.parseInt(parts[5 + i].trim());
            }
            
            // Create appropriate team subclass based on category
            Team team = createTeamByCategory(teamNumber, teamName, university, 
                                            category, scores, state);
            
            if (team != null) {
                teamList.addTeam(team);
            }
            
        } catch (NumberFormatException e) {
            System.err.println("Invalid number format in line: " + line);
        } catch (Exception e) {
            System.err.println("Error processing line: " + line + " - " + e.getMessage());
        }
    }
    
    private static Team createTeamByCategory(int teamNumber, String teamName, 
                                            String university, String category, 
                                            int[] scores, String state) {
        String categoryLower = category.toLowerCase();
        
        if (categoryLower.contains("web")) {
            return new WebDevTeam(teamNumber, teamName, university, scores, state);
        } else if (categoryLower.contains("ai") || categoryLower.contains("artificial")) {
            return new AITeam(teamNumber, teamName, university, scores, state);
        } else if (categoryLower.contains("cyber")) {
            return new CybersecurityTeam(teamNumber, teamName, university, scores, state);
        } else if (categoryLower.contains("mobile")) {
            return new MobileAppTeam(teamNumber, teamName, university, scores, state);
        } else {
            // Default to WebDevTeam for unknown categories
            return new WebDevTeam(teamNumber, teamName, university, scores, state);
        }
    }
    
    public static void writeReport(TeamList teamList, String filename) throws IOException {
        PrintWriter writer = null;
        
        try {
            writer = new PrintWriter(new FileWriter(filename));
            
            writer.println("╔════════════════════════════════════════════════════════════════╗");
            writer.println("║         NATIONAL HACKATHON - FINAL COMPETITION REPORT          ║");
            writer.println("╚════════════════════════════════════════════════════════════════╝");
            writer.println();
            
            // Table of all teams
            writer.println(teamList.getTableOfTeams());
            
            // Highest scoring team
            writer.println("==================== TOP PERFORMER ====================\n");
            Team highest = teamList.getHighestScoringTeam();
            if (highest != null) {
                writer.println("The team with the highest score is:");
                writer.println(highest.getFullDetails());
            } else {
                writer.println("No teams found.");
            }
            writer.println();
            
            // Summary statistics
            writer.println("==================== SUMMARY STATISTICS ====================\n");
            writer.println("Total number of teams: " + teamList.getTotalTeams());
            writer.println(String.format("Average overall score: %.2f", 
                                        teamList.getAverageOverallScore()));
            writer.println(String.format("Highest overall score: %.2f", 
                                        teamList.getMaxOverallScore()));
            writer.println(String.format("Lowest overall score: %.2f", 
                                        teamList.getMinOverallScore()));
            writer.println();
            
            // Score frequency distribution
            writer.println("==================== SCORE DISTRIBUTION ====================\n");
            writer.println("Individual Score Frequency (across all criteria):");
            writer.println("Score | Frequency");
            writer.println("------|----------");
            
            Map<Integer, Integer> frequency = teamList.getScoreFrequency();
            for (int i = 0; i <= 5; i++) {
                writer.println(String.format("  %d   |    %d", i, frequency.get(i)));
            }
            writer.println();
            
            // Category distribution
            writer.println("==================== CATEGORY DISTRIBUTION ====================\n");
            Map<String, Integer> categoryDist = teamList.getCategoryDistribution();
            writer.println("Teams per Category:");
            for (Map.Entry<String, Integer> entry : categoryDist.entrySet()) {
                writer.println(entry.getKey() + ": " + entry.getValue() + " teams");
            }
            writer.println();
            
            writer.println("==================== END OF REPORT ====================");
            
        } catch (IOException e) {
            throw new IOException("Error writing report to file: " + filename, e);
        } finally {
            if (writer != null) {
                writer.close();
            }
        }
    }
}
