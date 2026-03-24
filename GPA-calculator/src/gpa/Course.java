package gpa;

import java.util.ArrayList;
import java.util.List;

public class Course {
    private String Coursename;
    private int credits;
    private List<Assignments> assignments;

    public Course(String name, int credits){
        this.Coursename = name;
        this.credits = credits;
        this.assignments = new ArrayList<>();
    }
    public String getCourseName(){
        return Coursename;
    }
    public void setCourseName(String name){
        this.Coursename = name;
    }
    public int getCredits(){
        return credits;
    }
    public void setCredits(int credits){
        this.credits = credits;
    }
    public List<Assignments> getAssignments(){
        return assignments;
    }
    public void addAssignment(Assignments a){
        assignments.add(a);
    }
    public void removeAssignment(Assignments a){
        assignments.remove(a);
    }
    public double getTotalWeight(){
        double total = 0;
        for(Assignments a : assignments){
            total += a.getWeight();
        }
        return total;
    }
    public double getCourseGrade(){
        double totalWeight = getTotalWeight();
        if (totalWeight == 0){
            return 0;
        }
        double weighted = 0;
        for(Assignments a : assignments){
            weighted += a.getPercentage() * a.getWeight();
        }
        return weighted/totalWeight;
    }
    public String getLetterGrade(){
        return GPAtools.percentToLetter(getCourseGrade());
    }
    public double getGPAPoints(){
        return GPAtools.percentToGPA(getCourseGrade());
    }
}
