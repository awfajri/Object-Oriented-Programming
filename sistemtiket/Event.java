package sistemtiket;

// Class parent untuk Event (untuk inheritance)
public class Event {
    // Encapsulation: atribut protected
    protected String nama;
    protected double harga;
    protected int stok;
    
    // Constructor
    public Event(String nama, double harga, int stok) {
        this.nama = nama;
        this.harga = harga;
        this.stok = stok;
    }
    
    // Getter
    public String getNama() {
        return nama;
    }
    
    public double getHarga() {
        return harga;
    }
    
    public int getStok() {
        return stok;
    }
    
    // Method untuk mengurangi stok
    public void kurangiStok(int jumlah) {
        this.stok -= jumlah;
    }
    
    // Method untuk polymorphism (akan di-override)
    public void tampilkanInfo() {
        System.out.println("Nama Event: " + nama);
        System.out.println("Harga: Rp " + harga);
        System.out.println("Stok: " + stok);
    }
}