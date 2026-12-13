/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package studentmanagementsystem;

import java.util.Scanner;

/**
 *
 * @author asscat
 */
public class StudentManagementSystem {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       Scanner in= new Scanner(System.in);
       StudentManager manager= new StudentManager();
       int choice=-1;
       while(choice != 0){
           System.out.println("=========== Student Grade Management ===========");
            System.out.println("1.Add new student");
            System.out.println("2.Enter grades for a student");
            System.out.println("3.Calculate averages for all students");
            System.out.println("4.Display all students");
            System.out.println("5.Search for a student by ID");
            System.out.println("0.Exit");
            System.out.print("Choose an option: ");
            choice=in.nextInt();
            in.nextLine();
            switch (choice){
                case 1: 
                    System.out.print("Enter Student ID: ");
                    int id=in.nextInt();
                    in.nextLine();
                    System.out.print("Enter Student Name: ");
                    String name= in.nextLine();
                    System.out.print("Enter number of subjects: ");
                    int subjects=in.nextInt();
                    in.nextLine();
                    if(manager.addStudent(name, id, subjects)){
                        System.out.println("Student added successfully!");
                    }
                    else{
                        System.out.println("Could not add student.");
                    }
                    break;
                case 2: 
                    System.out.print("Enter student ID to add grades: ");
                    int gradeID= in.nextInt();
                    in.nextLine();
                    Student student = manager.findStudentbyID(gradeID);
                    if(student==null){
                        System.out.println("Student not found.");
                    }
                    else{
                        int count= student.getNumberOfSubjects();
                        double[] grades= new double [count];
                        for (int i=0; i<count; i++){
                            System.out.print("Enter grade for subject " + (i+1)+": ");
                            grades[i]=in.nextDouble();
                        }
                        in.nextLine();
                        if(manager.setStudentGrades(gradeID, grades)){
                            System.out.println("Grades saved successfully!");
                        }
                        else{
                            System.out.println("Could not save grades.");
                        }
                    }
                    break;
                case 3: 
                    manager.calculateAllAverages();
                    System.out.println("Averages calculated for all students!");
                    break;
                case 4: 
                    manager.displayAllStudents();
                    break;
                case 5: 
                    System.out.print("Enter student ID to search: ");
                    int searchID=in.nextInt();
                    in.nextLine();
                    Student found= manager.findStudentbyID(searchID);
                    if (found!=null){
                        System.out.println("Student found: ");
                        found.displayInfo();
                    }
                    else{
                        System.out.println("Student not found.");
                    }
                    break;
                case 0: 
                    System.out.println("Exiting program... Goodbye!");
                    break;
                    
                default:
                    System.out.println("Invalid Option.");
                    break;
            }
            System.out.println("-----------------");
       }
       
    }
    
}
