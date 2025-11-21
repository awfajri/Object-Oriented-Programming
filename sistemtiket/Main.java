package sistemtiket;

import java.util.*;

public class Main {
    static ArrayList<Event> daftarEvent = new ArrayList<>();
    static ArrayList<Pembeli> daftarPembeli = new ArrayList<>();
    static Scanner input = new Scanner(System.in);
    
    public static void main(String[] args) {
        // Menambahkan dummy data film
        Film film1 = new Film("The Avengers", 50000, 100, "Action");
        Film film2 = new Film("Inception", 45000, 80, "Sci-Fi");
        Film film3 = new Film("Toy Story 4", 40000, 120, "Animation");
        daftarEvent.add(film1);
        daftarEvent.add(film2);
        daftarEvent.add(film3);

        // Menambahkan dummy data konser
        Konser konser1 = new Konser("Coldplay Concert", 1000000, 500, "Coldplay");
        Konser konser2 = new Konser("Jazz Night", 750000, 200, "Various Artists");
        Konser konser3 = new Konser("K-Pop Festival", 1500000, 1000, "BTS");
        daftarEvent.add(konser1);
        daftarEvent.add(konser2);
        daftarEvent.add(konser3);



        // Menambahkan dummy data pembeli
        Pembeli pembeli1 = new Pembeli("Auf Fajri", "081234567890");
        Pembeli pembeli2 = new Pembeli("Ame dadan", "089876543210");
        Pembeli pembeli3 = new Pembeli("Roma Kuromadun", "087811223344");
        daftarPembeli.add(pembeli1);
        daftarPembeli.add(pembeli2);
        daftarPembeli.add(pembeli3);

        int pilihan;
        
        do {
            System.out.println("\n=== SISTEM PENJUALAN TIKET ===");
            System.out.println("1. Tambah Event");
            System.out.println("2. Tambah Pembeli");
            System.out.println("3. Beli Tiket");
            System.out.println("4. Lihat Daftar Event");
            System.out.println("0. Keluar");
            System.out.print("Pilih: ");
            pilihan = input.nextInt();
            input.nextLine();
            
            // Branching dengan switch
            switch(pilihan) {
                case 1:
                    tambahEvent();
                    break;
                case 2:
                    tambahPembeli();
                    break;
                case 3:
                    beliTiket();
                    break;
                case 4:
                    lihatEvent();
                    break;
                case 0:
                    System.out.println("Terima kasih!");
                    break;
                default:
                    System.out.println("Pilihan tidak valid!");
            }
        } while(pilihan != 0);
    }
    
    // Method untuk tambah event
    static void tambahEvent() {
        System.out.println("\n=== TAMBAH EVENT ===");
        System.out.println("1. Konser");
        System.out.println("2. Film");
        System.out.print("Pilih jenis: ");
        int jenis = input.nextInt();
        input.nextLine();
        
        System.out.print("Nama: ");
        String nama = input.nextLine();
        System.out.print("Harga: ");
        double harga = input.nextDouble();
        System.out.print("Stok: ");
        int stok = input.nextInt();
        input.nextLine();
        
        // Branching dengan if-else
        if(jenis == 1) {
            System.out.print("Nama Artis: ");
            String artis = input.nextLine();
            daftarEvent.add(new Konser(nama, harga, stok, artis));
        } else if(jenis == 2) {
            System.out.print("Genre: ");
            String genre = input.nextLine();
            daftarEvent.add(new Film(nama, harga, stok, genre));
        } else {
            System.out.println("Pilihan tidak valid!");
            return;
        }
        
        System.out.println("Event berhasil ditambahkan!");
    }
    
    // Method untuk tambah pembeli
    static void tambahPembeli() {
        System.out.println("\n=== TAMBAH PEMBELI ===");
        System.out.print("Nama: ");
        String nama = input.nextLine();
        System.out.print("No. Telp: ");
        String noTelp = input.nextLine();
        
        daftarPembeli.add(new Pembeli(nama, noTelp));
        System.out.println("Pembeli berhasil ditambahkan!");
    }
    
    // Method untuk beli tiket
    static void beliTiket() {
        // Validasi data
        if(daftarEvent.isEmpty()) {
            System.out.println("Belum ada event!");
            return;
        }
        if(daftarPembeli.isEmpty()) {
            System.out.println("Belum ada pembeli!");
            return;
        }
        
        System.out.println("\n=== BELI TIKET ===");
        
        // Pilih pembeli
        System.out.println("\nDaftar Pembeli:");
        for(int i = 0; i < daftarPembeli.size(); i++) {
            System.out.println((i+1) + ". " + daftarPembeli.get(i).getNama());
        }
        System.out.print("Pilih pembeli: ");
        int idxPembeli = input.nextInt() - 1;
        
        // Pilih event
        System.out.println("\nDaftar Event:");
        for(int i = 0; i < daftarEvent.size(); i++) {
            System.out.println((i+1) + ". " + daftarEvent.get(i).getNama());
        }
        System.out.print("Pilih event: ");
        int idxEvent = input.nextInt() - 1;
        
        // Input jumlah
        System.out.print("Jumlah tiket: ");
        int jumlah = input.nextInt();
        
        // Validasi stok
        Event eventDipilih = daftarEvent.get(idxEvent);
        if(jumlah > eventDipilih.getStok()) {
            System.out.println("Stok tidak cukup!");
            return;
        }
        
        // Proses transaksi
        Pembeli pembeliDipilih = daftarPembeli.get(idxPembeli);
        Transaksi transaksi = new Transaksi(pembeliDipilih, eventDipilih, jumlah);
        
        // Kurangi stok
        eventDipilih.kurangiStok(jumlah);
        
        // Tampilkan struk
        transaksi.tampilkanStruk();
        System.out.println("Pembelian berhasil!");
    }
    
    // Method untuk lihat event (mendemonstrasikan polymorphism)
    static void lihatEvent() {
        System.out.println("\n=== DAFTAR EVENT ===");
        if(daftarEvent.isEmpty()) {
            System.out.println("Belum ada event.");
            return;
        }
        
        // Polymorphism: method tampilkanInfo() berbeda untuk Konser dan Film
        for(Event e : daftarEvent) {
            e.tampilkanInfo();
            System.out.println();
        }
    }
}