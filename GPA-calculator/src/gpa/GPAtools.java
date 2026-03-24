package gpa;

import java.util.List;

public class GPAtools {
    public static String percentToLetter(double pct){
        if(pct >=95) return "A+";
        if(pct >=90) return "A";
        if(pct >=85) return "A-";
        if(pct >=80) return "B+";
        if(pct >=75) return "B";
        if(pct >=70) return "B-";
        if(pct >=65) return "C+";
        if(pct >=60) return "C";
        if(pct >=50) return "D";
        return "F";
    }
    public static double percentToGPA(double pct){
        if(pct >=95) return 4.3;
        if(pct >=90) return 4.0;
        if(pct >=85) return 3.7;
        if(pct >=80) return 3.3;
        if(pct >=75) return 3.0;
        if(pct >=70) return 2.7;
        if(pct >=65) return 2.3;
        if(pct >=60) return 2.0;
        if(pct >=50) return 1.0;
        return 0.0;
    }
    public static double calculateOverallGPA(List<Course> courses){
        double totalPoints = 0;
        int totalCredits = 0;
        for (Course c : courses){
            if(!c.getAssignments().isEmpty()){
                totalPoints += c.getGPAPoints() * c.getCredits();
                totalCredits += c.getCredits();
            }
        }
        if (totalCredits == 0) return 0;
        return totalPoints/totalCredits;
    }
    public static String gpaStanding(double gpa){
        if(gpa >= 3.7) return "Excelent";
        if(gpa >= 2.7) return "Good";
        if(gpa >= 2.0) return "Satisfactory";
        if(gpa >= 1.0) return "Unsatisfactory";
        return "Fail";
    }
}
