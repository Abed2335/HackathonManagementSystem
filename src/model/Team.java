package model;

public abstract class Team {
    protected int teamNumber;
    protected String teamName;
    protected String universityName;
    protected String category;
    protected int[] scores;
    protected String state;
    
    public Team(int teamNumber, String teamName, String universityName, 
                String category, int[] scores, String state) {
        this.teamNumber = teamNumber;
        this.teamName = teamName;
        this.universityName = universityName;
        this.category = category;
        this.scores = scores;
        this.state = state;
    }
    
    // Getters
    public int getTeamNumber() {
        return teamNumber;
    }
    
    public String getTeamName() {
        return teamName;
    }
    
    public String getUniversityName() {
        return universityName;
    }
    
    public String getCategory() {
        return category;
    }
    
    public int[] getScoreArray() {
        return scores;
    }
    
    public String getState() {
        return state;
    }
    
    // Setters
    public void setTeamNumber(int teamNumber) {
        this.teamNumber = teamNumber;
    }
    
    public void setTeamName(String teamName) {
        this.teamName = teamName;
    }
    
    public void setUniversityName(String universityName) {
        this.universityName = universityName;
    }
    
    public void setCategory(String category) {
        this.category = category;
    }
    
    public void setScoreArray(int[] scores) {
        this.scores = scores;
    }
    
    public void setState(String state) {
        this.state = state;
    }
    
    // Abstract method - must be implemented by subclasses
    public abstract double getOverallScore();
    
    public String getInitials() {
        String[] words = teamName.split(" ");
        StringBuilder initials = new StringBuilder();
        for (String word : words) {
            if (word.length() > 0) {
                initials.append(word.charAt(0));
            }
        }
        return initials.toString().toUpperCase();
    }
    
    public String getFullDetails() {
        StringBuilder sb = new StringBuilder();
        sb.append("Team ID ").append(teamNumber).append(", name ").append(teamName)
          .append(" (").append(universityName).append(")\n");
        sb.append(teamName).append(" is competing in the ").append(category)
          .append(" category from ").append(state).append(" and received scores ");
        
        sb.append("[");
        for (int i = 0; i < scores.length; i++) {
            sb.append(scores[i]);
            if (i < scores.length - 1) {
                sb.append(",");
            }
        }
        sb.append("], resulting in an overall score of ");
        sb.append(String.format("%.2f", getOverallScore()));
        
        return sb.toString();
    }
    
    public String getShortDetails() {
        return String.format("TID %d (%s) has an overall score of %.2f", 
                           teamNumber, getInitials(), getOverallScore());
    }
}
