package sistem_tiket;

// Kelas ini adalah kelas abstrak, turunan akan mewarisi properti ini.
public abstract class Tiket implements IHitungBiaya {
    // Atribut dasar yang diwarisi
    protected String namaEvent;
    protected double hargaDasar;
    protected int jumlahTiket;

    public Tiket(String namaEvent, double hargaDasar, int jumlahTiket) {
        this.namaEvent = namaEvent;
        this.hargaDasar = hargaDasar;
        this.jumlahTiket = jumlahTiket;
    }
    
    // Getter dasar
    public String getNamaEvent() {
        return namaEvent;
    }

    // Metode abstrak yang diwajibkan oleh interface IHitungBiaya
    // Kelas turunan wajib memberikan implementasi spesifik
    @Override
    public abstract double hitungTotal();
    
    // Metode untuk menampilkan detail pembelian
    public void tampilDetailTiket(Pembeli p) {
        System.out.println("------------------------------------");
        System.out.println(" DETAIL PEMBELIAN ");
        System.out.println("------------------------------------");
        System.out.println("Pembeli : " + p.getNamaPembeli() + " (" + p.getNomorHP() + ")");
        System.out.println("Event   : " + this.getNamaEvent());
        System.out.println("Harga   : Rp " + String.format("%,.0f", this.hargaDasar));
        System.out.println("Jumlah  : " + this.jumlahTiket + " tiket");
    }
}
