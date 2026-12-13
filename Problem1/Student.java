/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package studentmanagementsystem;

/**
 *
 * @author asscat
 */
public class Student {
    private String studentName;
    private int studentID;
    private double[] grades;
    
    public Student(String studentName, int studentID, int numberOfSubjects){
        this.studentName=studentName;
        this.studentID=studentID;
        this.grades= new double [numberOfSubjects]; 
    }
    
    public String getStudentName(){
        return studentName;
    }
    public int getStudentID(){
        return studentID;
    }
    public int getNumberOfSubjects(){
        return grades.length;
    }
    public void setGrades(double [] grades){
        for(int i=0; i<grades.length; i++){
            this.grades[i]=grades[i];
        }
    }
    public void setGrade(int index, double grade){
        grades[index]=grade;
    }
    public void setStudentName(String studentName){
        this.studentName=studentName;
    }
    public void setStudentID(int studentID){
        this.studentID=studentID;
    }
    public double calculateAvg(){
        if(grades.length==0){
            return 0.0;
        }
        double sum=0.0;
        for(int i=0; i<grades.length; i++){
            sum+=grades[i];
        }
        return sum/grades.length;
    }
    public char getLetterGrade(){
        double average = calculateAvg();
        if(average>= 90.0){
            return 'A';
        }
        else if(average>= 80.0){
            return 'B';
        }
        else if(average>= 70.0){
            return 'C';
        }
        else if(average>=60.0){
            return 'D';
        }
        else{
            return 'F';
        }
    }
    public void displayInfo(){
      System.out.println("ID: "+ studentID);
      System.out.println("Name: "+ studentName);
      System.out.println("Average:"+ calculateAvg());
      System.out.println("Letter grade: "+ getLetterGrade());
    }
    
}
