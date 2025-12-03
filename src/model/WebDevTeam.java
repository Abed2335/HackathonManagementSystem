package model;

public class WebDevTeam extends Team {
    
    public WebDevTeam(int teamNumber, String teamName, String universityName, 
                      int[] scores, String state) {
        super(teamNumber, teamName, universityName, "Web Development", scores, state);
    }
    
    @Override
    public double getOverallScore() {
        // Weighted average: First score (design) gets 30%, others get equal weight
        if (scores == null || scores.length == 0) {
            return 0.0;
        }
        
        double total = scores[0] * 0.3;
        double remainingWeight = 0.7 / (scores.length - 1);
        
        for (int i = 1; i < scores.length; i++) {
            total += scores[i] * remainingWeight;
        }
        
        return total;
    }
}
