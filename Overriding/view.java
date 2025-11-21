/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Overriding;

/**
 *
 * @author User
 */
public class view{ 
    public static void main(String[]args){
        Employee em = new Employee("Brorondon", 400000);
        Manager mn = new Manager("Haniniif", 500000, "aslab");
        
        System.out.println("Data employee : \n"+em.getDetails());
        em.cetak();
        System.out.println("\nData manager : \n"+mn.getDept());
        em.cetak();
    }
  
 } 
