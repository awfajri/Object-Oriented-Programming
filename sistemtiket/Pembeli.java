package sistemtiket;

// Class untuk data pembeli
public class Pembeli {
    // Encapsulation: atribut private
    private String nama;
    private String noTelp;
    
    // Constructor
    public Pembeli(String nama, String noTelp) {
        this.nama = nama;
        this.noTelp = noTelp;
    }
    
    // Getter
    public String getNama() {
        return nama;
    }
    
    public String getNoTelp() {
        return noTelp;
    }
}