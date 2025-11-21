package Regretion;

public class regretion {
        public static void main(String[] args) {
        // Data dari tabel yang sudah Anda buat
        double[] x = {2, 3, 4, 5, 4};
        double[] y = {45, 50, 60, 90, 65};

        // Hasil penjumlahan dari tabel Anda
        double sum_x = 18;
        double sum_y = 310;
        double sum_x2 = 70;
        double sum_y2 = 20450;
        double sum_xy = 1190;
        int n = 5;

        // 1. & 2. Rata-rata
        double x_bar = sum_x / n;
        double y_bar = sum_y / n;
        System.out.printf("Rata-rata x (x̄) = %.2f%n", x_bar);
        System.out.printf("Rata-rata y (ȳ) = %.2f%n%n", y_bar);

        // 3. Koefisien korelasi (r)
        // Hitung pembilang dan penyebut dari rumus korelasi
        double pembilang_r = sum_xy - n * x_bar * y_bar;
        double penyebut_r = Math.sqrt((sum_x2 - n * Math.pow(x_bar, 2)) * (sum_y2 - n * Math.pow(y_bar, 2)));
        double r = pembilang_r / penyebut_r;
        System.out.printf("Koefisien Korelasi (r) = %.4f%n%n", r);

        // 4. Koefisien determinasi (r^2)
        double r_squared = Math.pow(r, 2);
        System.out.printf("Koefisien Determinasi (r²) = %.4f (%.2f%%)%n%n", r_squared, r_squared * 100);

        // 5. Persamaan regresi (y = a + bx)
        // Hitung koefisien b
        double b = (sum_xy - n * x_bar * y_bar) / (sum_x2 - n * Math.pow(x_bar, 2));
        // Hitung koefisien a
        double a = y_bar - b * x_bar;
        System.out.printf("Persamaan Regresi (y = a + bx):%n");
        System.out.printf("y = %.4f + %.4f x%n%n", a, b);

        // 6. Prediksi untuk x = 6
        double predicted_y = a + b * 6;
        System.out.printf("Prediksi keuntungan untuk modal 6 juta adalah: %.2f juta%n", predicted_y);
    }
}
