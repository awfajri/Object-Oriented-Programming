/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package box;

/**
 *
 * @author User
 */
public class box {
    int length;
    int breadth;
    int height;
    
    public box(int length, int breadth, int height){
        this.length = length;
        this.breadth = breadth;
        this.height = height;
    }
    public void info(){
        System.out.println("Length: " +this.length);
        System.out.println("breadth: " +this.breadth);
        System.out.println("Height: " +this.height);
    }
    
}
