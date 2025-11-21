package sistem_tiket;

// Kelas ini mewarisi Tiket dan mengimplementasikan IHitungBiaya
public class TiketReguler extends Tiket {

    public TiketReguler(String namaEvent, double hargaDasar, int jumlahTiket) {
        super(namaEvent, hargaDasar, jumlahTiket);
    }

    // Implementasi Polymorphism (Overriding): Harga tanpa biaya tambahan
    @Override
    public double hitungTotal() {
        return this.hargaDasar * this.jumlahTiket;
    }
}
