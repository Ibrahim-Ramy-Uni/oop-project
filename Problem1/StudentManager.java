/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package studentmanagementsystem;

/**
 *
 * @author asscat
 */
public class StudentManager {
    private static int max_students=100;
    private Student[] students;
    private int studentCount;
    public StudentManager(){
        this.students= new Student [max_students];
        this.studentCount=0;
    }
    public boolean addStudent(String studentName, int studentID, int numberOfSubjects){
        if (studentCount>= max_students){
            return false;
        }
        students[studentCount]= new Student(studentName, studentID, numberOfSubjects);
        studentCount++;
        return true;
    }
    public Student findStudentbyID(int studentID){
        for(int i=0; i<studentCount; i++){
            if(students[i].getStudentID()==studentID){
                return students[i];
            }
        }
        return null;
    }
    public boolean setStudentGrades(int studentID, double[] grades){
        Student student= findStudentbyID(studentID);
        if(student==null){
            return false;
        }
        student.setGrades(grades);
        return true;
    }
    public boolean setStudentGrade(int studentID, int index, double grade){
        Student student= findStudentbyID(studentID);
        if(student==null){
            return false;
        }
        student.setGrade(index, grade);
        return true;
    }
    
    public void calculateAllAverages(){
        for(int i=0; i<studentCount; i++){
            students[i].calculateAvg();
        }
    }
    public void displayAllStudents(){
        System.out.println("--- All Students ---");
        for(int i=0; i<studentCount; i++){
            students[i].displayInfo();
            if(i<studentCount-1){
                System.out.println("------------------------------");
            }
        }
    }
    public int getStudentCount(){
        return studentCount;
    }
    public int getMaxStudents(){
        return max_students;
    }
    
}
