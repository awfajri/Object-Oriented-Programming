Selamat pagi/siang/sore, Bapak/Ibu dosen dan teman-teman.

Pada kesempatan ini, saya akan mempresentasikan hasil mini-proyek saya, yaitu sebuah **Sistem Penjualan Tiket** yang dibuat dengan menerapkan konsep-konsep dasar Pemrograman Berorientasi Objek (OOP) yang telah kita pelajari.

---

### **1. Struktur Program (Gambaran Umum)**

Program ini saya pecah menjadi beberapa _file_ atau kelas yang saling bekerja sama. Tujuannya adalah agar kode lebih rapi, terstruktur, dan setiap bagian memiliki tanggung jawabnya masing-masing.

- **`SistemTiketAksi.java`**: Ini adalah kelas utama yang menjalankan seluruh program.
- **`IHitungBiaya.java`**: Ini adalah _interface_ yang menjadi 'kontrak' untuk perhitungan biaya.
- **`Tiket.java`**: Ini adalah kelas dasar abstrak untuk semua jenis tiket.
- **`TiketReguler.java` dan `TiketVIP.java`**: Ini adalah kelas turunan yang merupakan jenis-jenis tiket yang dapat dibeli.
- **`Pembeli.java`**: Ini adalah kelas untuk menyimpan data pembeli.

---

### **2. Implementasi Konsep OOP**

**A. Class dan Object**

- **Class** adalah cetak biru program saya. Misalnya, `Pembeli.java` adalah _class_ yang mendefinisikan apa saja atribut yang dimiliki seorang pembeli.
- **Object** adalah wujud nyatanya. Di kelas `SistemTiketAksi.java`, ketika pengguna memasukkan nama dan nomor HP, program akan membuat objek `dataPembeli` dengan kode `new Pembeli(nama, noHP)`. Ini artinya, saya menciptakan sebuah instance baru dari kelas `Pembeli`.

**B. Encapsulation (Enkapsulasi)**

- **Penerapan:** Konsep ini saya terapkan di kelas `Pembeli.java`.
- **Penjelasan:** Saya mendeklarasikan atribut seperti `namaPembeli` dan `nomorHP` sebagai `private`. Tujuannya adalah agar data ini tidak bisa diubah sembarangan dari luar kelas. Untuk mengaksesnya, saya menyediakan metode `public`, yaitu `getNamaPembeli()` dan `getNomorHP()`, yang bertindak sebagai 'pintu gerbang' yang aman.

**C. Interface**

- **Penerapan:** Saya membuat _interface_ bernama `IHitungBiaya.java`.
- **Penjelasan:** _Interface_ ini adalah kontrak yang hanya berisi deklarasi metode `hitungTotal()`. Saya tidak memberikan implementasi di sini, karena tujuannya hanya untuk 'berjanji' bahwa setiap kelas tiket yang mengimplementasikan _interface_ ini wajib memiliki metode untuk menghitung total biaya, meskipun cara perhitungannya bisa berbeda.

**D. Inheritance (Pewarisan)**

- **Penerapan:** Saya membuat kelas `TiketReguler.java` dan `TiketVIP.java` yang keduanya **mewarisi** (`extends`) dari kelas dasar `Tiket.java`.
- **Penjelasan:** Dengan pewarisan, kelas `TiketReguler` dan `TiketVIP` secara otomatis memiliki atribut yang sama dari kelas induknya, seperti `namaEvent` dan `jumlahTiket`. Ini menghindari duplikasi kode dan membuat program lebih efisien.

**E. Polymorphism (Polimorfisme)**

- **Penerapan:** Konsep ini terlihat pada metode `hitungTotal()`.
- **Penjelasan:** Meskipun kedua kelas (`TiketReguler` dan `TiketVIP`) memiliki metode dengan nama yang sama, implementasinya berbeda. `TiketReguler` menghitung total biaya dasar, sedangkan `TiketVIP` menambahkan biaya premium 15%. Pada kelas `SistemTiketAksi.java`, program secara cerdas menentukan metode `hitungTotal()` mana yang harus dipanggil, bergantung pada jenis tiket yang dipilih pengguna.

**F. Input dan Branching**

- **Penerapan:** Terlihat di kelas `SistemTiketAksi.java`.
- **Penjelasan:** Saya menggunakan `Scanner` untuk meminta masukan dari pengguna. Kemudian, saya menggunakan logika `if/else` untuk membuat percabangan. Program akan mengambil tindakan yang berbeda (misalnya, membuat objek `TiketReguler` atau `TiketVIP`) tergantung pada pilihan yang diinputkan oleh pengguna.

---

Dengan menerapkan konsep-konsep ini, program **Sistem Penjualan Tiket** menjadi lebih terstruktur, mudah dikembangkan, dan mencerminkan praktik terbaik dalam Pemrograman Berorientasi Objek.

Terima kasih.
