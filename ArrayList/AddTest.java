/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ArrayList;

/**
 *
 * @author User
 */
import java.util.ArrayList;
public class AddTest {
    public static void main(String[] args) {
        ArrayList arr = new ArrayList();
        arr.add("auf");
        arr.add("wahyu");
        arr.add(20);
        arr.add("fajri");
        arr.add(null);
        System.out.println(arr);
        
        ArrayList arr1 = new ArrayList();
        arr1.add("auf");
        arr1.add("wahyu");
        arr1.add("fajri");
        System.out.println(arr1);
        
        arr.addAll(arr1);
        System.out.println(arr);
        
        arr1.addAll(2, arr);
        System.out.println(arr1);
        
    }
    
}
