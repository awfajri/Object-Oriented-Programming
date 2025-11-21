/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pertemuan_9_dosen;

/**
 *
 * @author User
 */
public class BreakLabelExample {
    public static void main(String[] args) {
        for (int i=0; i<3; i++){
            one : {
                two : {
                    three : {
                        System.out.println("i="+i);
                        if (i ==0)
                            break one;
                        if (i == 1)
                            break two;
                        if (i ==2)
                            break three;
                    }
                    System.out.println("after label three");
                }
                System.out.println("after label two");
            }
            System.out.println("after label one");
        }
    }
    
}
