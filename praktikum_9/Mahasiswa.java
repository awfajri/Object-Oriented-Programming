/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package praktikum_9;

/**
 *
 * @author User
 */
public class Mahasiswa {
    private String NIM, Nama, Alamat;

    public Mahasiswa(String NIM, String Nama, String Alamat) {
        this.NIM = NIM;
        this.Nama = Nama;
        this.Alamat = Alamat;
    }

    public Mahasiswa(String Alamat) {
        this.Alamat = Alamat;
    }

    public String getNIM() {
        return NIM;
    }

    public String getNama() {
        return Nama;
    }

    public String getAlamat() {
        return Alamat;
    }
    
    
    
    
    
}
