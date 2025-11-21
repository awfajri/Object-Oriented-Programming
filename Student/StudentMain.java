/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Student;

/**
 *
 * @author User
 */
public class StudentMain {
    public static void main(String[]args){
        System.out.println("First object");
        Student std1 = new Student ("Anisa", 21);
        System.out.println("Student name :" + std1.name 
                + " and Student ID: " + std1.id);
        
        System.out.println();
        
        System.out.println("Second object");
        Student std2 = new Student (std1);
        System.out.println("Copy cons used sec object");
        System.out.println("Student Name :" + std2.name 
                + " and Student ID: " + std2.id);
    }
    
}
