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
public class RemoveTest {
    public static void main(String[] args) {
        ArrayList<String> arr = new ArrayList<String>();
        arr.add("andrew");
        arr.add("bob");
        arr.add("cella");
        arr.add("denlie");
        arr.add(null);
        arr.add("emely");
        System.out.println(arr);
        
//        arr.remove("denlie");
//        System.out.println(arr);
        
        for (int i=1; i<3; i++){
            System.out.println("elemen yg dihapus adalajh elemen ke- "+i);
            arr.remove(i);
        }
        System.out.println(arr);
            
        
       
//        
//        arr.remove(3);
//        System.out.println(arr);


    }
    
}
