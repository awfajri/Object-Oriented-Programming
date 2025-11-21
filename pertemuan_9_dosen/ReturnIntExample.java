/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pertemuan_9_dosen;

/**
 *
 * @author User
 */
public class ReturnIntExample {
    public int CompareNum()
    {
        int x = 3;
        int y = 8;
        System.out.println("x = " + x + "\ny + " + y);
        if(x>y)
            return x;
        else
            return y;
    }
    
    public static void main(String[] args) {
        ReturnIntExample obj = new ReturnIntExample();
        int result = obj.CompareNum(); 
        System.out.println("The Greater num among x and y is: "+ result);
    }
    
}
