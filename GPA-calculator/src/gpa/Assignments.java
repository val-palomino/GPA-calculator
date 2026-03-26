package gpa;
public class Assignments {
    private String name;
    private double score;
    private double maxScore;
    private double weight;

    public Assignments(String name, double score, double maxScore, double weight){
        this.name = name;
        this.score = score;
        this.maxScore = maxScore;
        this.weight = weight;
    }
    public String getAssignmentName(){
        return name;
    }
    public double getScore(){
        return score;
    }
    public double getMaxScore(){
        return maxScore;
    }
    public double getWeight(){
        return weight;
    }
    public void setWeight(double weight){
        this.weight = weight;
    }
    public void setName(String name) { 
        this.name = name; 
    }
    public void setScore(double score) { 
        this.score = score; 
    }
    public void setMaxScore(double maxScore) { 
        this.maxScore = maxScore; 
    }
    public double getPercentage(){
        if(maxScore == 0){
            return 0;
        }
        return (score/maxScore) * 100;
    }
}
