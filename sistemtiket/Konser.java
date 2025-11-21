package sistemtiket;

// Class Konser mewarisi Event (Inheritance)
public class Konser extends Event {
    private String artis;
    
    // Constructor
    public Konser(String nama, double harga, int stok, String artis) {
        super(nama, harga, stok); // memanggil constructor parent
        this.artis = artis;
    }
    
    // Override method parent (Polymorphism)
    @Override
    public void tampilkanInfo() {
        System.out.println("=== KONSER ===");
        System.out.println("Nama: " + nama);
        System.out.println("Artis: " + artis);
        System.out.println("Harga: Rp " + harga);
        System.out.println("Stok: " + stok);
    }
}