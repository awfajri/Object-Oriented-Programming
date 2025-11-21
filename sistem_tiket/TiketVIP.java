package sistem_tiket;

// Kelas ini mewarisi Tiket dan mengimplementasikan IHitungBiaya
public class TiketVIP extends Tiket {
    private static final double BIAYA_PREMIUM = 0.15; // 15%

    public TiketVIP(String namaEvent, double hargaDasar, int jumlahTiket) {
        super(namaEvent, hargaDasar, jumlahTiket);
    }

    // Implementasi Polymorphism (Overriding): Harga ditambah premium 15%
    @Override
    public double hitungTotal() {
        double hargaPremium = this.hargaDasar * (1 + BIAYA_PREMIUM);
        return hargaPremium * this.jumlahTiket;
    }
}
