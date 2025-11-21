/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pertemuan_9_dosen;

/**
 *
 * @author User
 */
public class ReturnExample {
    private int a;
    public ReturnExample(int i){
        a = i;
    }
    public ReturnExample addition(){
        ReturnExample result = new ReturnExample (a + 100);
        
        return result;
    }
    public void display(){
        System.out.println("addition result: "+a);
    }
    
}
