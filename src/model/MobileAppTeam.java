package model;

public class MobileAppTeam extends Team {
    
    public MobileAppTeam(int teamNumber, String teamName, String universityName, 
                        int[] scores, String state) {
        super(teamNumber, teamName, universityName, "Mobile Applications", scores, state);
    }
    
    @Override
    public double getOverallScore() {
        // Weighted: last score (user experience) is worth double
        if (scores == null || scores.length == 0) {
            return 0.0;
        }
        
        double sum = 0;
        double totalWeight = 0;
        
        for (int i = 0; i < scores.length - 1; i++) {
            sum += scores[i];
            totalWeight += 1;
        }
        
        // Last score counts double
        sum += scores[scores.length - 1] * 2;
        totalWeight += 2;
        
        return sum / totalWeight;
    }
}
