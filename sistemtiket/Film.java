package sistemtiket;

// Class Film mewarisi Event (Inheritance)
public class Film extends Event {
    private String genre;
    
    // Constructor
    public Film(String nama, double harga, int stok, String genre) {
        super(nama, harga, stok);
        this.genre = genre;
    }
    
    // Override method parent (Polymorphism)
    @Override
    public void tampilkanInfo() {
        System.out.println("=== FILM ===");
        System.out.println("Judul: " + nama);
        System.out.println("Genre: " + genre);
        System.out.println("Harga: Rp " + harga);
        System.out.println("Stok: " + stok);
    }
}