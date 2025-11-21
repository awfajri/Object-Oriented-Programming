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

public class IterationTest {
    public static void main(String[] args) {
        ArrayList<String> arr = new ArrayList<String>();
        arr.add("object");
        arr.add("programming");
        arr.add(1, "oreinted");
        
        for(int i = 0; i<arr.size();i++){
            System.out.print(arr.get(i)+ " ");
            
        }
        System.out.println();
        
        for (String str : arr)
            System.out.print(str + " ");
    }
    
}
