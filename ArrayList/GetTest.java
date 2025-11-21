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
public class GetTest {
    public static void main(String[] args) {
        ArrayList<String> arr = new ArrayList<String>();
        arr.add("andrew");
        arr.add("bob");
        arr.add("cella");
        arr.add("denlie");
        arr.add(null);
        arr.add("emely");
        System.out.println(arr);
        
        String s= arr.get(1);
        System.out.println("at index 1 number is:"+s);
    }
    
}
