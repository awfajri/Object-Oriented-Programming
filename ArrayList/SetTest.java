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
public class SetTest {
    public static void main(String[] args) {
        ArrayList arr = new ArrayList();
        arr.add("sasaa");
        arr.add("anisa");
        arr.add(19);
        arr.add("imas");
        arr.add(null);
        System.out.println(arr);
        
        arr.set(4, "Deasy");
        System.out.println(arr);
        
        arr.set(2, "anna");
        System.out.println(arr);
    }
    
}
