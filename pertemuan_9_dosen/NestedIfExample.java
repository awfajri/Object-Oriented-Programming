/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pertemuan_9_dosen;

/**
 *
 * @author User
 */
public class NestedIfExample {
    public static void main(String[] args) {
        int age = 18;
        int weight=90;
        if(age>=18){
            if (weight>50){
                System.out.println("kamu eligible buat donor darah");
            } else{
                System.out.println("gabisa jir");
            }
        }
    }
    
}
