package tugas_praktikum_11;

/**
 *
 * @awfajri
 */
import java.util.ArrayList;

// Kelas ini bertindak sebagai "otak" atau service
// yang mengelola semua logika bisnis (CRUD)
public class InventarisService {

    // "Database" simulasi kita menggunakan ArrayList untuk menyimpan objek Produk
    private ArrayList<Produk> daftarProduk;
    // Counter untuk membuat ID unik secara otomatis
    private int idCounter;

    // Constructor: Method yang pertama kali dijalankan saat objek InventarisService dibuat
    public InventarisService() {
        this.daftarProduk = new ArrayList<>(); // Inisialisasi ArrayList
        this.idCounter = 1; // Mulai ID dari 1
        
        // Menambahkan data dummy/contoh agar tabel tidak kosong saat aplikasi berjalan
        tambahProduk("Kopi Susu", "Coffee", 18000, 100);
        tambahProduk("Roti Aoka", "Snack", 12000, 50);
    }

    // --- INI ADALAH LOGIKA CRUD ---

    // C - Create: Method untuk menambah produk baru
    public void tambahProduk(String nama, String kategori, int harga, int stok) {
        // Buat objek Produk baru dengan ID yang sudah di-increment
        Produk produkBaru = new Produk(idCounter, nama, kategori, harga, stok);
        this.daftarProduk.add(produkBaru); // Tambahkan objek baru ke ArrayList
        this.idCounter++; // Naikkan counter ID untuk data selanjutnya
    }

    // R - Read: Method untuk mengambil SEMUA data produk
    public ArrayList<Produk> getSemuaProduk() {
        return this.daftarProduk; // Kembalikan seluruh isi ArrayList
    }

    // U - Update: Method untuk mengubah data produk yang ada
    public boolean updateProduk(int id, String namaBaru, String kategoriBaru, int hargaBaru, int stokBaru) {
        Produk produk = cariProduk(id); // Cari produk berdasarkan ID
        if (produk != null) { // Jika produk ditemukan
            // Update nilai-nilai produk tersebut menggunakan setter
            produk.setNamaProduk(namaBaru);
            produk.setKategori(kategoriBaru);
            produk.setHarga(hargaBaru);
            produk.setStok(stokBaru);
            return true; // Kembalikan true (berhasil)
        }
        return false; // Kembalikan false (gagal, produk tidak ditemukan)
    }

    // D - Delete: Method untuk menghapus produk
    public boolean hapusProduk(int id) {
        Produk produk = cariProduk(id); // Cari produk berdasarkan ID
        if (produk != null) { // Jika produk ditemukan
            this.daftarProduk.remove(produk); // Hapus objek dari ArrayList
            return true; // Kembalikan true (berhasil)
        }
        return false; // Kembalikan false (gagal, produk tidak ditemukan)
    }

    // Helper - Fungsi internal untuk mencari satu produk berdasarkan ID
    public Produk cariProduk(int id) {
        for (Produk p : daftarProduk) { // Loop seluruh isi ArrayList
            if (p.getId() == id) { // Jika ID cocok
                return p; // Kembalikan objek Produk yang ditemukan
            }
        }
        return null; // Kembalikan null jika tidak ada yang cocok
    }
}