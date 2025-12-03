package model;

import java.util.Arrays;

public class AITeam extends Team {
    
    public AITeam(int teamNumber, String teamName, String universityName, 
                  int[] scores, String state) {
        super(teamNumber, teamName, universityName, "Artificial Intelligence", scores, state);
    }
    
    @Override
    public double getOverallScore() {
        // Average of top 3 scores (excluding lowest scores)
        if (scores == null || scores.length == 0) {
            return 0.0;
        }
        
        int[] sortedScores = scores.clone();
        Arrays.sort(sortedScores);
        
        int numTopScores = Math.min(3, scores.length);
        double sum = 0;
        
        for (int i = scores.length - numTopScores; i < scores.length; i++) {
            sum += sortedScores[i];
        }
        
        return sum / numTopScores;
    }
}
