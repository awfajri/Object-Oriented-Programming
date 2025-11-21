package sistem_tiket;

// Kelas ini menerapkan Encapsulation
public class Pembeli {
    // Atribut private (Enkapsulasi)
    private String namaPembeli;
    private String nomorHP;

    public Pembeli(String namaPembeli, String nomorHP) {
        this.namaPembeli = namaPembeli;
        this.nomorHP = nomorHP;
    }

    // Getter (Akses publik ke data privat)
    public String getNamaPembeli() {
        return namaPembeli;
    }

    public String getNomorHP() {
        return nomorHP;
    }
}
