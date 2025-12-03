package model;

import java.util.Arrays;

public class CybersecurityTeam extends Team {
    
    public CybersecurityTeam(int teamNumber, String teamName, String universityName, 
                            int[] scores, String state) {
        super(teamNumber, teamName, universityName, "Cybersecurity", scores, state);
    }
    
    @Override
    public double getOverallScore() {
        // Trimmed mean: exclude highest and lowest score, average the rest
        if (scores == null || scores.length < 3) {
            // If less than 3 scores, just calculate simple average
            if (scores == null || scores.length == 0) return 0.0;
            double sum = 0;
            for (int score : scores) {
                sum += score;
            }
            return sum / scores.length;
        }
        
        int[] sortedScores = scores.clone();
        Arrays.sort(sortedScores);
        
        double sum = 0;
        for (int i = 1; i < sortedScores.length - 1; i++) {
            sum += sortedScores[i];
        }
        
        return sum / (sortedScores.length - 2);
    }
}
