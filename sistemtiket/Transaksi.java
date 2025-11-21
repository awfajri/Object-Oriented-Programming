package sistemtiket;

// Class Transaksi mengimplementasi interface Pembayaran
public class Transaksi implements Pembayaran {
    private Pembeli pembeli;
    private Event event;
    private int jumlah;
    
    // Constructor
    public Transaksi(Pembeli pembeli, Event event, int jumlah) {
        this.pembeli = pembeli;
        this.event = event;
        this.jumlah = jumlah;
    }
    
    // Implementasi method dari interface
    @Override
    public double hitungTotal() {
        return event.getHarga() * jumlah;
    }
    
    // Method untuk tampilkan struk
    public void tampilkanStruk() {
        System.out.println("\n===== STRUK PEMBELIAN =====");
        System.out.println("Pembeli: " + pembeli.getNama());
        System.out.println("No. Telp: " + pembeli.getNoTelp());
        System.out.println("Event: " + event.getNama());
        System.out.println("Jumlah: " + jumlah);
        System.out.println("Total: Rp " + hitungTotal());
        System.out.println("===========================\n");
    }
}
